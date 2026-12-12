package newpackage;
import java.sql.*;
import java.util.Scanner;

public class InsertStudent {
    public InsertStudent(){
        String choice = null;
        Scanner sc = new Scanner(System.in);
       int id,age;
       String name,address,course;
       do{
        //accepting the details of the student from user
       System.out.println("Insert the details of the students here");
       System.out.println("ID of the Student:");
       id =sc.nextInt();
       sc.nextLine();
       System.out.println("Name of the Student:");
       name = sc.nextLine();
       System.out.println("Age of the Student");
       age = sc.nextInt();
        sc.nextLine();
       System.out.println("Course of the Student");
       course = sc.nextLine();
       System.out.println("Address of the Student");
       address = sc.nextLine();
        try {
            
       Connection con = Database.DatabaseConnect();
       String sql = "insert into studenttable values("+id+",'"+name+"',"+age+",'"+course+"','"+address+"')";
       Statement st = con.createStatement();
       int row;
       row =st.executeUpdate(sql);
       if(row>0){
        System.out.println("Successfully inserted the details of the student");
       }
        //display the table
        System.out.println("Do you want to add more students Info?");
        choice = sc.nextLine();
       
       }
       catch (SQLException e) {

        System.out.println("Problem :"+e.getMessage());
       }



       }while("Yes".equalsIgnoreCase(choice));
        
    }
    
}
