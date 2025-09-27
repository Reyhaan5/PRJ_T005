//STEP 1. Import required packages
import java.sql.*;
class DBConnectTest {
   // JDBC driver name and database URL
   static final String JDBC_DRIVER = "com.mysql.jdbc.Driver";  
   // IP address = 127.0.0.1
   static final String DB_URL = "jdbc:mysql://localhost"; // without database 
   //  Database credentials 
   static final String USER = "root";
   static final String PASS = "root";  // not secure
   public static void main(String[] args) {
   Connection conn = null;  // Connection is an abstract
   try{
      //STEP 2: Register JDBC driver - Loading the driver into the RAM
      Class.forName(JDBC_DRIVER); //"com.mysql.jdbc.Driver");
     
      System.out.println("MySQL Driver Loaded Successfully ....");
       //STEP 3: Open a connection
      // Establish the connection
      conn = DriverManager.getConnection(DB_URL, USER, PASS);
      System.out.println("Connection established successfully..."); 
   }

   catch(ClassNotFoundException ce){
      //Handle errors for JDBC
      System.out.println("Driver NAme Incorrect");
      ce.printStackTrace();
   }   
   catch(SQLException se){
      //Handle errors for JDBC
      se.printStackTrace();
   }catch(Exception e){
      //Handle errors for Class.forName and other exceptions
      e.printStackTrace();
   }finally{
      //finally block used to close resources
         try {
         if(conn!=null) // Connection was established
         {
            conn.close(); 
         }
         }
         catch(SQLException se){
         se.printStackTrace();
         }
      }//end finally
   System.out.println("End of Program");
}//end main
}//end JDBCDemo