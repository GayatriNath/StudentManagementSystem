package newpackage;
import java.sql.*;
import java.util.*;
public class DeleteStudent {
    Connection con = Database.DatabaseConnect();
    public DeleteStudent(){
        Scanner sc = new Scanner(System.in);
        int id;
        try {
            Statement st = con.createStatement();
            System.out.println("Enter the id of the student u want to remove");
            id = sc.nextInt();
            int row = st.executeUpdate("delete from studenttable where id = '"+id +"'");
            if(row>0){
                // System.out.println("Details removed");
                System.out.println("Table after removing the details of id =  "+id);
                new DisplayStudent();
            }else{
                System.out.println("There is no student with the id:"+id);

            }

        } catch (Exception e) {
          System.out.println("Error");
        }


    }
    
}
