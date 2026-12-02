package com.profile;

import java.io.IOException;
import java.net.URLEncoder;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * Controller (MVC).
 *
 *  POST  action=add      -> validate, insert into DB, redirect to profile.jsp
 *  POST  action=update   -> validate, update DB, redirect to profile.jsp
 *  POST  action=delete   -> delete from DB, redirect to the list
 *  GET   action=list     -> (default) search / filter and show viewProfiles.jsp
 *  GET   action=view     -> show one saved profile (profile.jsp)
 *  GET   action=edit     -> show the edit form (editProfile.jsp)
 */
@WebServlet(name = "ProfileServlet", urlPatterns = {"/ProfileServlet"})
public class ProfileServlet extends HttpServlet {

    private static final Pattern EMAIL =
            Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    private static final Pattern STUDENT_ID = Pattern.compile("^[A-Za-z0-9]+$");

    private final ProfileDAO dao = new ProfileDAO();

    // =====================================================================
    //  GET  - retrieve data
    // =====================================================================
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");
        if (action == null) {
            action = "list";
        }

        try {
            switch (action) {
                case "view":
                    showProfile(request, response);
                    break;
                case "edit":
                    showEditForm(request, response);
                    break;
                default:
                    listProfiles(request, response);
            }
        } catch (SQLException e) {
            showError(request, response, e);
        }
    }

    // =====================================================================
    //  POST - receive form data
    // =====================================================================
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");
        String action = request.getParameter("action");
        if (action == null) {
            action = "add";   // the original Assignment 1 form had no action field
        }

        try {
            switch (action) {
                case "update":
                    updateProfile(request, response);
                    break;
                case "delete":
                    deleteProfile(request, response);
                    break;
                default:
                    addProfile(request, response);
            }
        } catch (SQLException e) {
            showError(request, response, e);
        }
    }

    // ---------------------------------------------------------------------
    //  Actions
    // ---------------------------------------------------------------------
    private void addProfile(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {

        ProfileBean p = readBean(request);
        List<String> errors = validate(p);
        if (errors.isEmpty() && dao.exists(p.getStudentID())) {
            errors.add("Student ID " + p.getStudentID() + " already has a profile. "
                     + "Use Edit on that profile to change it.");
        }

        if (!errors.isEmpty()) {
            request.setAttribute("errors", errors);
            request.setAttribute("profile", p);          // keep what the user typed
            request.getRequestDispatcher("index.jsp").forward(request, response);
            return;
        }

        dao.insert(p);
        // Redirect-after-POST: refreshing the page will not insert the record again
        redirectToProfile(request, response, p.getStudentID(), "added");
    }

    private void updateProfile(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {

        ProfileBean p = readBean(request);
        List<String> errors = validate(p);

        if (!errors.isEmpty()) {
            request.setAttribute("errors", errors);
            request.setAttribute("profile", p);
            request.getRequestDispatcher("editProfile.jsp").forward(request, response);
            return;
        }

        if (dao.update(p)) {
            redirectToProfile(request, response, p.getStudentID(), "updated");
        } else {
            response.sendRedirect(request.getContextPath() + "/ProfileServlet?msg=notfound");
        }
    }

    private void deleteProfile(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, IOException {

        String id = trim(request.getParameter("studentID"));
        boolean deleted = !id.isEmpty() && dao.delete(id);
        response.sendRedirect(request.getContextPath()
                + "/ProfileServlet?msg=" + (deleted ? "deleted" : "notfound"));
    }

    private void showProfile(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {

        ProfileBean p = dao.findById(trim(request.getParameter("id")));
        if (p == null) {
            response.sendRedirect(request.getContextPath() + "/ProfileServlet?msg=notfound");
            return;
        }
        request.setAttribute("profile", p);
        request.getRequestDispatcher("profile.jsp").forward(request, response);
    }

    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {

        ProfileBean p = dao.findById(trim(request.getParameter("id")));
        if (p == null) {
            response.sendRedirect(request.getContextPath() + "/ProfileServlet?msg=notfound");
            return;
        }
        request.setAttribute("profile", p);
        request.getRequestDispatcher("editProfile.jsp").forward(request, response);
    }

    /** Lists all profiles, or only those matching the search / filter inputs. */
    private void listProfiles(HttpServletRequest request, HttpServletResponse response)
            throws SQLException, ServletException, IOException {

        String q = trim(request.getParameter("q"));
        String searchBy = trim(request.getParameter("searchBy"));
        String programme = trim(request.getParameter("programme"));
        String hobby = trim(request.getParameter("hobby"));

        request.setAttribute("profiles", dao.search(q, searchBy, programme, hobby));
        request.setAttribute("programmes", dao.findDistinctProgrammes());
        request.setAttribute("totalCount", dao.count());
        request.setAttribute("isFiltered",
                !q.isEmpty() || !programme.isEmpty() || !hobby.isEmpty());
        request.setAttribute("loaded", Boolean.TRUE);

        request.getRequestDispatcher("viewProfiles.jsp").forward(request, response);
    }

    // ---------------------------------------------------------------------
    //  Helpers
    // ---------------------------------------------------------------------
    /** Builds a ProfileBean from the submitted form fields. */
    private ProfileBean readBean(HttpServletRequest request) {
        ProfileBean p = new ProfileBean();
        p.setStudentID(trim(request.getParameter("studentID")));
        p.setName(trim(request.getParameter("name")));
        p.setProgramme(trim(request.getParameter("programme")));
        p.setEmail(trim(request.getParameter("email")));
        p.setHobbies(trim(request.getParameter("hobbies")));
        p.setIntroduction(trim(request.getParameter("introduction")));
        return p;
    }

    /** Server-side validation (the HTML form only checks on the browser side). */
    private List<String> validate(ProfileBean p) {
        List<String> errors = new ArrayList<>();

        if (p.getStudentID().isEmpty()) {
            errors.add("Student ID is required.");
        } else if (!STUDENT_ID.matcher(p.getStudentID()).matches()) {
            errors.add("Student ID may only contain letters and numbers.");
        } else if (p.getStudentID().length() > 20) {
            errors.add("Student ID must be 20 characters or fewer.");
        }

        if (p.getName().isEmpty()) {
            errors.add("Full name is required.");
        } else if (p.getName().length() > 100) {
            errors.add("Full name must be 100 characters or fewer.");
        }

        if (p.getProgramme().isEmpty()) {
            errors.add("Programme is required.");
        } else if (p.getProgramme().length() > 100) {
            errors.add("Programme must be 100 characters or fewer.");
        }

        if (p.getEmail().isEmpty()) {
            errors.add("Email address is required.");
        } else if (p.getEmail().length() > 100 || !EMAIL.matcher(p.getEmail()).matches()) {
            errors.add("Enter a valid email address, for example name@student.uitm.edu.my.");
        }

        if (p.getHobbies().isEmpty()) {
            errors.add("Hobbies are required.");
        } else if (p.getHobbies().length() > 255) {
            errors.add("Hobbies must be 255 characters or fewer.");
        }

        if (p.getIntroduction().isEmpty()) {
            errors.add("Self-introduction is required.");
        } else if (p.getIntroduction().length() > 500) {
            errors.add("Self-introduction must be 500 characters or fewer.");
        }
        return errors;
    }

    private void redirectToProfile(HttpServletRequest request, HttpServletResponse response,
                                   String id, String msg) throws IOException {
        response.sendRedirect(request.getContextPath() + "/ProfileServlet?action=view&id="
                + URLEncoder.encode(id, "UTF-8") + "&msg=" + msg);
    }

    private void showError(HttpServletRequest request, HttpServletResponse response, SQLException e)
            throws ServletException, IOException {
        log("Database error", e);
        request.setAttribute("errorMessage", e.getMessage());
        request.getRequestDispatcher("error.jsp").forward(request, response);
    }

    private static String trim(String s) {
        return s == null ? "" : s.trim();
    }
}
