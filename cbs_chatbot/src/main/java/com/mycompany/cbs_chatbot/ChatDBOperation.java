/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cbs_chatbot;

import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

/**
 *
 * @author harsh
 */
public class ChatDBOperation 
{
     public ArrayList getChatDataFromAWS()
    {
        ArrayList completedata = new ArrayList();
        try 
        {
            Statement st = new db_Driver().getdbStatement();
            String query ="select *from collage_data";
            ResultSet rs = st.executeQuery(query);
            while(rs.next())
            {
                String sr_no=rs.getString(1);
                String question=rs.getString(2);
                String answer=rs.getString(3);
                
                ArrayList row = new ArrayList();
                row.add(sr_no);
                row.add(question);
                row.add(answer);
                completedata.add(row);
                
            }
        }
        catch (Exception e)
        {
            System.out.println("Exception at Class ChatDBOperation in function getChatDataFromAWS() "+e);
        }
        return completedata;
    }
}
