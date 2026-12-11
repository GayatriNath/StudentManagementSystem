package newpackage;
import java.sql.*;
public class Database{
    public static Connection DatabaseConnect(){
    Connection con = null;
    try{
    Class.forName("oracle.jdbc.OracleDriver");
        con = DriverManager.getConnection("jdbc:oracle:thin:@//MUSTANG50/xe","jmc","jmc");
        
    }catch(ClassNotFoundException e){
        
        System.out.println("Oracle JDBC driver not found");
    }catch(SQLException ex){
        System.out.println("Database Connection failed");

    }
    return con;
}
}