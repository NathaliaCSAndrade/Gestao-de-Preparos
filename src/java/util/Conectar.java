
package util;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.DriverManager;
        
public class Conectar {
    public static Connection getConexao() throws ClassNotFoundException, SQLException{
        Class.forName("com.mysql.jdbc.Driver");
        Connection conect = DriverManager.getConnection("jdbc:mysql://localhost:3306/Restaurante","root", "");
        return conect;
    }
}
