package Hms;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Doctor { 
	private Connection conn ;
	Doctor(Connection conn )
	{
		this.conn = conn;
	
		
	} 
  public void viewdr()
  {
	  String query ="select * from Doctor";
	   try {
		   PreparedStatement pt = conn.prepareStatement(query);
		   ResultSet resultset = pt.executeQuery();
		   System.out.println("+--------+-------------+--------+");
		   System.out.println("|  Did   |  NAME       | Degree |");
		   System.out.println("+--------+-------------+--------+");
		   while(resultset.next()) 
		   {  int id = resultset.getInt("Did");
		       String Name = resultset.getString("Name");
		       String Degree =   resultset.getString("Degree");
		       System.out.printf("|%-8s|%-13s|%-8s|%n", id, Name, Degree);

			   System.out.println("+--------+-------------+--------+");		   
	   } 
	   }
	   catch(SQLException e)
	   {  e.printStackTrace();
		   
	   }
  } 
  
      public boolean viewdrbyid(int id )
      {  String query = "select * from Doctor where Did=?";
        try {
        	
           PreparedStatement ps = conn.prepareStatement(query); 
              ps.setInt(1,id);
           ResultSet rs = ps.executeQuery(); 
            
            if(rs.next())
            {
               return true;
            } 
            else
            {   return false;
            	}
    	  
        }
        catch(Exception e)
        {  e.printStackTrace();
        	
        }
    	 
    	  return false;
    	  
      }
}
