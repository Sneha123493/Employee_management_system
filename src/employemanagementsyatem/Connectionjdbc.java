package employemanagementsyatem;

import java.sql.*;

public class Connectionjdbc {
    //    create an interface
    Connection c;
    Statement s;
    
    public Connectionjdbc() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            c = DriverManager.getConnection("jdbc:mysql:///employeemanagementsystems", "root", "271174");
            s = c.createStatement();
            
        } catch(Exception e) {
            e.printStackTrace();
        }
    }
}
