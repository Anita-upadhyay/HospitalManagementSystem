package Hms;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;
public class patient {

 private Connection conn; 
  private Scanner scanner;
   public patient(Connection conn, Scanner scanner)
   {
	   this.conn = conn;
	   this.scanner = scanner;
	   
   } 
   public void addPatient()
   {
	   System.out.println("Enter the name of patient");
	   String name = scanner.next(); 
	   System.out.println("enter the age of the patient");
	   int age = scanner.nextInt();
	   System.out.println("enter the Gender");
	   String gender = scanner.next();
	   System.out.println("enter the pid");
	    int pid = scanner.nextInt(); 
	    try {
	    	String query= "insert into patient(Pid ,Name, Gender,Age) values(?,?,?,?)";
	    	 PreparedStatement ps = conn.prepareStatement(query); 
	    	   ps.setInt(1, pid);
	    	   ps.setString(2,name);
	    	    ps.setString(3,gender);
	    	    ps.setInt(4,age); 
	    	    int row = ps.executeUpdate();
	    	    if(row>0)
	    	    {
	    	    	System.out.println("patient added successfully");
	    	    }
	    	    else {
	    	    	System.out.println("failed try agian");
	    	    } 
	    	    
	    }
	     catch(SQLException sq)
	    {
	    	 sq.printStackTrace();
	    } 
   }
	     
	    public void viewPatient()
	    {  
	    	 String query = "Select * from patient";
	    	   try
	    	   {
	    		   PreparedStatement Ps = conn.prepareStatement(query);
	    		   ResultSet resultset = Ps.executeQuery(); 
	    		   System.out.println("+--------+-------------+--------+-------+");
	    		   System.out.println("|  Pid   |  NAME       |  AGE   | GENDER|");
	    		   System.out.println("+--------+-------------+--------+-------+");
	    		   while(resultset.next())
	    		   {  int id = resultset.getInt("pid");
	    		       String Name = resultset.getString("Name");
	    		       int  Age =   resultset.getInt("Age");
	    			   String Gender=resultset.getString("Gender");
	    			   System.out.printf("|%-8s|%-13s|%-8s|%-7s|\n",id ,Name,Age,Gender);
	    			   System.out.println("+--------+-------------+--------+-------+");
	    			   
	    		   }    
	    	   } 
	    	   catch(SQLException e)
	    	   {
	    		   e.printStackTrace();
	    	   } 
	    }
	    	
	    	  boolean getPatientbyid(int id)
	    	   {
	    		   String query =" select * from patient where Pid =?";
	    		   try {
	    		   PreparedStatement pt = conn.prepareStatement(query);
	    		    pt.setInt(1, id); 
	    		    ResultSet resultset = pt.executeQuery();
	    		     if(resultset.next())
	    		     {
	    		    	 return true;
	    		     } 
	    		     else
	    		     {
	    		    	 return false;
	    		     }  
	    		   }
	    		     catch(SQLException e)
	    		     {
	    		    	  e.printStackTrace();
	    		    	   return false;
	    		     }
	    		     
	    	
	    		    
	    		   }
	    		    
	    	   
	    
}
    
   
 
