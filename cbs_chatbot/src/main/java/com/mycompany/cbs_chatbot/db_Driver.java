
package com.mycompany.cbs_chatbot;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;


public class db_Driver 
{
   
 
    public Statement getdbStatement()
    {
       Statement st =null;
        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver").newInstance();
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/chatbot_system", "root", "root");
             st = con.createStatement();
        
        }
        catch(Exception ex)
        {
            System.out.println("Exception at class db_Driver in function statement"+ex);

        }
                    return st;
    }
   
  
}
