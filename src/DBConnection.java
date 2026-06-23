import java.sql.Connection;
import java.sql.DriverManager;
import javax.swing.JOptionPane;

public class DBConnection {

   public static Connection getConnection(){
       Connection con = null;
       try{
           con = DriverManager.getConnection("jdbc:mysql://localhost:3306/librarydb","root","bukc@54321");
       }catch(Exception e){
         JOptionPane.showMessageDialog(null, e.toString());
         e.printStackTrace();
        }
       return con;
   } 
}
