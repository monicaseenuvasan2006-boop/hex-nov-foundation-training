package com.utility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    static Connection con;

    public static Connection dbConnect(){
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            IO.println("Driver loaded...");
        } catch (ClassNotFoundException e) {
            IO.println("Driver issue " + e.getMessage());
        }

        try {
            con = DriverManager.getConnection(
                    "JDBC:mysql://localhost:3306/mydb",
                    "root",
                    "root");
            IO.println("Connection established at loc: " + con);
        } catch (Exception e) {
            IO.println("Connection issue " + e.getMessage());
        }
        return con;
    }

    public static void dbClose(){
        try {
            if (!con.isClosed()) {
                con.close();
                IO.println("Db Connection closed..");
            }
        } catch (SQLException e) {
            IO.println("DB close issue " + e.getMessage());
        }
    }
    void main(){
        DBConnection.dbConnect();

        DBConnection.dbClose();
    }
}

/*so for every db fetch there is 5steps
1. Load driver        Class.forName(...)
2. Open connection    DriverManager.getConnection(url, user, password)  → Connection
3. Create statement   con.prepareStatement(sql)                         → PreparedStatement
4. Execute            executeQuery()  → ResultSet    /  executeUpdate() → int
5. Read & close       while(rs.next()) {...}  then close
 */
