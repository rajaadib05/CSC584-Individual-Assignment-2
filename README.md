CSC584 Individual Assignment 2 – Profile Management System
Student Name	YOUR NAME HERE
Student ID	YOUR STUDENT ID HERE
Course	CSC584
Project Description
An upgrade of the Assignment 1 Profile Application into a Profile Management System. Student profiles are now stored in a Java DB (Derby) database through JDBC instead of being shown once and forgotten. Users can add, view, search, filter, edit and delete profiles.

The project follows the MVC pattern:

Component	Role	File(s)
Model	JavaBean + data access	ProfileBean.java, ProfileDAO.java, DBConnection.java
View	JSP pages	index.jsp, profile.jsp, viewProfiles.jsp, editProfile.jsp, error.jsp
Controller	Servlet	ProfileServlet.java
Technologies: HTML forms, Java Servlet, JavaBean, JDBC, JSP + JSTL, Java DB (Derby), CSS, a little JavaScript.

Implemented Features
Core requirements

Database StudentProfilesDB with table Profile (database.sql)
ProfileBean JavaBean (private attributes, constructors, getters and setters)
Servlet receives the form via HTTP POST, builds a ProfileBean, saves it with JDBC and retrieves data when needed
profile.jsp shows the profile right after it is saved
viewProfiles.jsp lists every profile (switchable table and card layouts)
Additional features (all four options implemented)

Option A – Search: by Student ID, by Name, or both
Option B – Edit: update any detail except the Student ID (the primary key)
Option C – Delete: with a confirmation prompt
Option D – Filter: by Programme (drop-down built from the database) and by Hobby; search and filters can be combined
Extras

Server-side validation (required fields, email format, length limits) with friendly error messages; entered values are kept when there is an error
Duplicate Student ID detection
Redirect-after-POST, so refreshing the page never inserts a record twice
PreparedStatement everywhere (protects against SQL injection) and <c:out> everywhere (protects against XSS)
Consistent responsive layout and styling across all pages (css/style.css)
Friendly error page when the database cannot be reached
Project Structure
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
Copy
How to Run (NetBeans 8.2 + GlassFish 4.1.1 + Java DB)
Start Java DB: NetBeans → Services tab → Databases → Java DB → right-click → Start Server.
Create the database (first time only): right-click Java DB → Create Database…
Database Name: StudentProfilesDB
User Name: app
Password: app
Create the table: right-click the new jdbc:derby://localhost:1527/StudentProfilesDB connection → Connect, then right-click it → Execute Command…, paste the contents of database.sql and click Run SQL. It creates the Profile table and three sample records.
Add the Java DB driver: right-click the project → Properties → Libraries → Add Library… → Java DB Driver (make sure Package is ticked so it is bundled with the web app).
Check the connection settings at the top of src/java/com/profile/DBConnection.java (default: jdbc:derby://localhost:1527/StudentProfilesDB, user app, password app).
Make sure GlassFish is the selected server, then Run the project.
Open: http://localhost:8080/CSC584-Individual-Assignment-2/
Screenshots
Add your own screenshots to the screenshots/ folder and update the file names below.

Page	Screenshot
Add profile form	Add profile
Saved profile (profile.jsp)	Profile
All profiles – table	Table
All profiles – cards	Cards
Search and filter	Search
Edit profile	Edit
Delete confirmation	Delete
<img width="1920" height="1080" alt="image" src="https://github.com/user-attachments/assets/bdfbd50e-d0e9-49f5-bae6-da9beb14c1cc" />
