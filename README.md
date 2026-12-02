# CSC584 Individual Assignment 2 – Profile Management System

| | |
|---|---|
| **Student Name** | RAJA ADIB MUHAIMIN BIN RAJA ZAMERI|
| **Student ID** | 2026117503 |
| **Course** | CSC584 |

## Project Description

An upgrade of the Assignment 1 Profile Application into a **Profile Management System**.
Student profiles are now stored in a **Java DB (Derby) database** through **JDBC** instead of being shown once and forgotten.
Users can add, view, search, filter, edit and delete profiles.

The project follows the **MVC** pattern:

| Component | Role | File(s) |
|---|---|---|
| Model | JavaBean + data access | `ProfileBean.java`, `ProfileDAO.java`, `DBConnection.java` |
| View | JSP pages | `index.jsp`, `profile.jsp`, `viewProfiles.jsp`, `editProfile.jsp`, `error.jsp` |
| Controller | Servlet | `ProfileServlet.java` |

**Technologies:** HTML forms, Java Servlet, JavaBean, JDBC, JSP + JSTL, Java DB (Derby), CSS, a little JavaScript.

## Implemented Features

**Core requirements**
- [x] Database `StudentProfilesDB` with table `Profile` (`database.sql`)
- [x] `ProfileBean` JavaBean (private attributes, constructors, getters and setters)
- [x] Servlet receives the form via HTTP **POST**, builds a `ProfileBean`, saves it with JDBC and retrieves data when needed
- [x] `profile.jsp` shows the profile right after it is saved
- [x] `viewProfiles.jsp` lists every profile (switchable **table** and **card** layouts)

**Additional features (all four options implemented)**
- [x] **Option A – Search:** by Student ID, by Name, or both
- [x] **Option B – Edit:** update any detail except the Student ID (the primary key)
- [x] **Option C – Delete:** with a confirmation prompt
- [x] **Option D – Filter:** by Programme (drop-down built from the database) and by Hobby; search and filters can be combined

**Extras**
- Server-side validation (required fields, email format, length limits) with friendly error messages; entered values are kept when there is an error
- Duplicate Student ID detection
- Redirect-after-POST, so refreshing the page never inserts a record twice
- `PreparedStatement` everywhere (protects against SQL injection) and `<c:out>` everywhere (protects against XSS)
- Consistent responsive layout and styling across all pages (`css/style.css`)
- Friendly error page when the database cannot be reached

## Project Structure

```
CSC584-Individual-Assignment-2
├── database.sql
├── README.md
├── src/java/com/profile
│   ├── ProfileBean.java
│   ├── DBConnection.java
│   ├── ProfileDAO.java
│   └── ProfileServlet.java
├── web
│   ├── index.jsp            (add-profile form)
│   ├── profile.jsp          (shows one saved profile)
│   ├── viewProfiles.jsp     (list + search + filter + delete)
│   ├── editProfile.jsp      (edit form)
│   ├── error.jsp
│   ├── css/style.css
│   ├── js/app.js
│   └── WEB-INF
│       ├── includes/        (shared header, footer and form)
│       └── lib/             (optional: extra JDBC driver jars)
└── screenshots
```

## How to Run (NetBeans 8.2 + GlassFish 4.1.1 + Java DB)

1. **Start Java DB:** NetBeans → *Services* tab → *Databases* → *Java DB* → right-click → **Start Server**.
2. **Create the database** (first time only): right-click *Java DB* → **Create Database…**
   - Database Name: `StudentProfilesDB`
   - User Name: `app`
   - Password: `app`
3. **Create the table:** right-click the new `jdbc:derby://localhost:1527/StudentProfilesDB` connection → **Connect**,
   then right-click it → **Execute Command…**, paste the contents of `database.sql` and click *Run SQL*.
   It creates the `Profile` table and three sample records.
4. **Add the Java DB driver:** right-click the project → *Properties* → *Libraries* → *Add Library…* → **Java DB Driver**
   (make sure *Package* is ticked so it is bundled with the web app).
5. **Check the connection settings** at the top of `src/java/com/profile/DBConnection.java`
   (default: `jdbc:derby://localhost:1527/StudentProfilesDB`, user `app`, password `app`).
6. Make sure GlassFish is the selected server, then **Run** the project.
7. Open: `http://localhost:8080/CSC584-Individual-Assignment-2/`

## Screenshots

> Add your own screenshots to the `screenshots/` folder and update the file names below.

| Page | Screenshot |
|---|---|
| Add profile form | <img width="1897" height="867" alt="image" src="https://github.com/user-attachments/assets/e57af15c-f6a3-4eb9-a0ef-ae90c1bcc26b" /> |
| Saved profile | <img width="1920" height="1080" alt="image" src="https://github.com/user-attachments/assets/b2d618ea-660d-4586-aa15-7f99d186a331" /> |
| All profiles – table | <img width="1920" height="1080" alt="image" src="https://github.com/user-attachments/assets/0df5c318-06ab-4c23-96f1-a82c92c4ec42" /> |
| All profiles – cards | <img width="1920" height="1080" alt="image" src="https://github.com/user-attachments/assets/bbcd8ec7-a364-4982-97a7-a56606c0ae69" /> |
| Search and filter | <img width="1321" height="262" alt="image" src="https://github.com/user-attachments/assets/581f15f8-e954-4ad9-95a2-a8d8deda8e56" /> |
| Edit profile | <img width="1900" height="865" alt="image" src="https://github.com/user-attachments/assets/e356520c-40d5-44b8-998d-2bf1f3bb7167" /> |
| Delete confirmation | <img width="1427" height="256" alt="image" src="https://github.com/user-attachments/assets/880da628-ce59-440f-a30b-4ecab7751985" /> |
