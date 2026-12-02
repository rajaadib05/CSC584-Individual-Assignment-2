package com.profile;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Creates JDBC connections to the StudentProfilesDB Java DB (Derby) database
 * that was created in NetBeans (Services > Databases > Java DB).
 *
 * >>> Change the constants below if your database name, user or password differ. <<<
 */
public class DBConnection {

    private static final String DB_URL = "jdbc:derby://localhost:1527/StudentProfilesDB";
    private static final String DB_USER = "app";
    private static final String DB_PASSWORD = "app";

    private DBConnection() {
    }

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("org.apache.derby.jdbc.ClientDriver");
        } catch (ClassNotFoundException e) {
            throw new SQLException(
                    "Java DB driver not found. In NetBeans: right-click the project > Properties > "
                    + "Libraries > Add Library > Java DB Driver.", e);
        }
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }
}
