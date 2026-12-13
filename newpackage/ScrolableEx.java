package newpackage;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;


public class ScrolableEx {
    Connection con ;
    public ScrolableEx(){
        con = Database.DatabaseConnect();
        try {
            Statement st = con.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE,ResultSet.CONCUR_UPDATABLE);
            String qry = "select id,name,age,course,address from studenttable where course='BCA'";
            ResultSet rs = st.executeQuery(qry);
            while(rs.next()){
                String course = rs.getString(4);
                course = "sixSem";
                rs.updateString(4, course);
                rs.updateRow();
                new DisplayStudent();
                System.out.println("Corse details has been changed");
                new DisplayStudent();
            }
        } catch (Exception e) {
            Logger.getLogger(ScrolableEx.class.getName()).log(Level.SEVERE, null,e);
        }
    }
    
}
