package com.profile;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Data access object - all JDBC code lives here.
 * Every method uses PreparedStatement (safe from SQL injection)
 * and try-with-resources (connections are always closed).
 */
public class ProfileDAO {

    // ---------- CREATE ----------
    public void insert(ProfileBean p) throws SQLException {
        String sql = "INSERT INTO Profile (studentID, name, programme, email, hobbies, introduction) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getStudentID());
            ps.setString(2, p.getName());
            ps.setString(3, p.getProgramme());
            ps.setString(4, p.getEmail());
            ps.setString(5, p.getHobbies());
            ps.setString(6, p.getIntroduction());
            ps.executeUpdate();
        }
    }

    // ---------- READ ----------
    public ProfileBean findById(String studentID) throws SQLException {
        String sql = "SELECT * FROM Profile WHERE studentID = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, studentID);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? mapRow(rs) : null;
            }
        }
    }

    public boolean exists(String studentID) throws SQLException {
        return findById(studentID) != null;
    }

    public List<ProfileBean> findAll() throws SQLException {
        return search(null, null, null, null);
    }

    public int count() throws SQLException {
        String sql = "SELECT COUNT(*) FROM Profile";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            return rs.next() ? rs.getInt(1) : 0;
        }
    }

    /**
     * Combined Search (Option A) + Filter (Option D).
     * Every argument is optional - blank/null means "do not filter on this".
     *
     * @param keyword   text typed in the search box
     * @param searchBy  "id", "name" or anything else for "id OR name"
     * @param programme exact programme to filter on
     * @param hobby     text that must appear in the hobbies column
     */
    public List<ProfileBean> search(String keyword, String searchBy,
                                    String programme, String hobby) throws SQLException {
        StringBuilder sql = new StringBuilder("SELECT * FROM Profile WHERE 1=1");
        List<String> params = new ArrayList<>();

        if (notBlank(keyword)) {
            String like = "%" + escapeLike(keyword.trim()).toUpperCase() + "%";
            if ("id".equals(searchBy)) {
                sql.append(" AND UPPER(studentID) LIKE ? ESCAPE '!'");
                params.add(like);
            } else if ("name".equals(searchBy)) {
                sql.append(" AND UPPER(name) LIKE ? ESCAPE '!'");
                params.add(like);
            } else {
                sql.append(" AND (UPPER(studentID) LIKE ? ESCAPE '!' OR UPPER(name) LIKE ? ESCAPE '!')");
                params.add(like);
                params.add(like);
            }
        }
        if (notBlank(programme)) {
            sql.append(" AND programme = ?");
            params.add(programme.trim());
        }
        if (notBlank(hobby)) {
            sql.append(" AND UPPER(hobbies) LIKE ? ESCAPE '!'");
            params.add("%" + escapeLike(hobby.trim()).toUpperCase() + "%");
        }
        sql.append(" ORDER BY name ASC");

        List<ProfileBean> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql.toString())) {
            for (int i = 0; i < params.size(); i++) {
                ps.setString(i + 1, params.get(i));
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        }
        return list;
    }

    /** Distinct programmes, used to fill the filter drop-down. */
    public List<String> findDistinctProgrammes() throws SQLException {
        String sql = "SELECT DISTINCT programme FROM Profile ORDER BY programme";
        List<String> list = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(rs.getString(1));
            }
        }
        return list;
    }

    // ---------- UPDATE ----------
    /** @return true if a row was updated, false if the studentID does not exist */
    public boolean update(ProfileBean p) throws SQLException {
        String sql = "UPDATE Profile SET name = ?, programme = ?, email = ?, hobbies = ?, "
                   + "introduction = ? WHERE studentID = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, p.getName());
            ps.setString(2, p.getProgramme());
            ps.setString(3, p.getEmail());
            ps.setString(4, p.getHobbies());
            ps.setString(5, p.getIntroduction());
            ps.setString(6, p.getStudentID());
            return ps.executeUpdate() > 0;
        }
    }

    // ---------- DELETE ----------
    /** @return true if a row was deleted */
    public boolean delete(String studentID) throws SQLException {
        String sql = "DELETE FROM Profile WHERE studentID = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, studentID);
            return ps.executeUpdate() > 0;
        }
    }

    // ---------- helpers ----------
    private ProfileBean mapRow(ResultSet rs) throws SQLException {
        ProfileBean p = new ProfileBean();
        p.setStudentID(rs.getString("studentID"));
        p.setName(rs.getString("name"));
        p.setProgramme(rs.getString("programme"));
        p.setEmail(rs.getString("email"));
        p.setHobbies(rs.getString("hobbies"));
        p.setIntroduction(rs.getString("introduction"));
        return p;
    }

    private static boolean notBlank(String s) {
        return s != null && !s.trim().isEmpty();
    }

    /** Make % and _ typed by the user match literally instead of acting as wildcards. */
    private static String escapeLike(String s) {
        return s.replace("!", "!!").replace("%", "!%").replace("_", "!_");
    }
}
