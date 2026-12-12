package newpackage;
import java.sql.*;
public class DisplayStudent {
    public DisplayStudent(){
        Connection con = Database.DatabaseConnect();
    try {
        Statement st = con.createStatement();
        String qry  = "select * from studenttable";
        ResultSet rs = st.executeQuery(qry);
        System.out.println("ID\t\t"+"Name\t\t"+"Age\t\t"+"Course\t\t"+"Address");
        while (rs.next()) {
            int id = rs.getInt(1);
            String name = rs.getString(2);
            int age = rs.getInt(3);
            String course = rs.getString(4);
            String address = rs.getString(5);
            System.out.println(id+"\t\t"+name+"\t"+age+"\t\t"+course+"\t\t"+address);
            
        }
    } catch (Exception e) {
        System.out.println("No data found");
    }
    }
    
}
