package newpackage;
import java.sql.*;
import java.util.*;
public class UpdateStudent {
    static  Connection con;
    public UpdateStudent(){
        
        Scanner sc = new Scanner(System.in);
        String ch;
      
        int id;
        System.out.println("Enter the id of the Student that u want to update the details of  ");
        id = sc.nextInt();
          con = Database.DatabaseConnect();
        try {
            PreparedStatement ps = con.prepareStatement("update studenttable set address = 'dhn' where id=?");
            ps.setInt(1,id);
            ps.executeUpdate();
            // displaying the table after updation
             System.out.println("Here is the table after update");
            new DisplayStudent();
        } catch (Exception e) {
            System.out.println("Couldn't Update");
           
        }

    }
}
