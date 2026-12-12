package newpackage;
import java.util.*;
import java.sql.*;
class SelectOperation {
    public static void main(String[] args) throws SQLException {
        Database.DatabaseConnect();
        int choice;
        Scanner sc = new Scanner(System.in);
        System.out.println("Choose the operation below to be performed");
        System.out.println("1.Insert Students Details");
        System.out.println("2.Update Students Details ");
        System.out.println("3.Delete Students Details");
        System.out.println("4.Display Students Details");
        System.out.println("5.ScrolableUpdate");
        System.out.println("6.ScrolableInsert");
        System.out.println("Enter your choice");
        choice = sc.nextInt();
        switch (choice) {
            case 1:
            //   System.out.println("New student here");
                new InsertStudent();

                 break;
                 case 2:
                // System.out.println("Update Student here");
                new UpdateStudent();
                
                break;
                 case 3:
                // System.out.println("Delete student");
                new DeleteStudent();
                
                break;
                 case 4:
            //   System.out.println("Display students details");
                 new DisplayStudent();
                
                break;
                 case 5:
                System.out.println("");
                
                break;
                 case 6:
                System.out.println("");
                
                break;
        
            default:
                System.out.println("Entered Wrong choice");
                break;
        }

    }

    
}