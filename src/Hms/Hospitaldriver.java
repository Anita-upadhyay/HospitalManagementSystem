package Hms;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Hospitaldriver {
	 private static final  String url= "jdbc:mysql://localhost:3306/hospital";
	 private  static final  String name="root";
	 private static final  String password ="Mysql@123";
	 
	 
	 
	  public static void main(String[] a)
	  {  
		   Scanner scanner = new Scanner(System.in);
		  try {
		    Connection con = DriverManager.getConnection(url,name,password); 
		    patient p = new patient(con,scanner);
		    Doctor d = new  Doctor(con);   
		    while(true)
		    {
		    	System.out.println("HOSPITAL MANAGEMENT SYSTEM"); 
		    	 System.out.println("1.ADD PATIENT");
		    	  System.out.println("2. VIEW PATEINT");
		    	    System.out.println("3.VIEW DOCTOR");
		    	    System.out.println("4.Book appointment");
		    	    System.out.println("5. exit"); 
		    	    System.out.println("ENTER THE CHOICE");
		    	     int choice ; 
		    	      choice= scanner.nextInt();
		    	     switch(choice)
		    	     {
		    	     case 1:  
		    	    	 p.addPatient();  
		    	    	  break;
		    	     case 2:
		    	    	 p.viewPatient();
		    	    	  break;
		    	     case 3:
		    	    	  d.viewdr();  
		    	    	   break;
		    	    	  
		    	     case 4:
		    	    	    bookAppointment(p, d, con, scanner); 
		    	    	    System.out.println(" \n"); 
		    	    	     break;
		   
		    	     case 5:
		    	    	   return; 
		    	    	    
		    	    	default:
		    	    		System.out.println("enter the valid choice");
		    	     }
		    	    
		    	
		    }
		    
		  }
		  catch(Exception e)
		  {
			    e.printStackTrace();  
		  } 
		
	  } 
	  
	  public static  void bookAppointment(patient p , Doctor d,Connection conn, Scanner scanner) 
	  { 
		   System.out.println("enter the patient id");
		    int pid = scanner.nextInt();
		    System.out.println("enter the dr id");
		     int did = scanner.nextInt();
		     System.out.println("DATE(yyyy-mm-dd");
		      String date = scanner.next(); 
		        if(p.getPatientbyid(pid) && d.viewdrbyid(did)) 
		        {
		           if(checkdrAvailable(did,date, conn)) 
		           {  
		        	  String appointquery = "insert into hmanagement(pid,Did,appointment) values(?,?,?)";
		        	  try {
		        	  PreparedStatement  ps = conn.prepareStatement(appointquery);
		        	    ps.setInt(1, pid);
		        	    ps.setInt(2, did);
		        	    ps.setString(3, date); 
		        	    int row = ps.executeUpdate();
		        	    if(row>0)
		        	    {
		        	    	System.out.println("Appointment book");
		        	    }
		        	    else
		        	    {
		        	    	System.out.println("failed to boook");
		        	    }
		            
		           
		           }
		        	  
		            catch(SQLException e)
		            {
		            	e.printStackTrace();
		            } 
		        }    
		           else 
		             {
		        	   System.out.println("doctor is not avialable");
		            }  
		        }
		        
		        else 
		        {
		        	System.out.print("pateint or may be doctor is not available ");
		        } 
	  }       
		        
		public  static  boolean  checkdrAvailable(int did,String date,Connection conn)
		     {
		    	  String query ="Select count(*) hmanagement where Did =? and appointment=?"; 
		    	    try { 
		    	    	PreparedStatement pt = conn.prepareStatement(query); 
		    	    	 pt.setInt(1, did);
		    	    	 pt.setString(2, date);
		    	    	 ResultSet rs = pt.executeQuery(); 
		    	    	 if(rs.next())
		    	    	 {
		    	    		 int count = rs.getInt(1);
		    	    		 if(count==0)
		    	    		 {
		    	    			 return true;
		    	    		 } 
		    	    		 else {
		    	    			 return false;
		    	    		 } 
		    	        }  
		    	    }
		    	    catch(Exception e)
		    	    {
		    	    	e.printStackTrace();
		    	    } 
		    	 return false;
		     }
	  }
	 

   