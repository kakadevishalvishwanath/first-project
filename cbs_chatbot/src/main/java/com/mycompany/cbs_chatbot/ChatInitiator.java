/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cbs_chatbot;

import com.mycompany.cbs_chatbot.Preprocessor;
import java.util.ArrayList;

/**
 *
 * @author Soham
 */
public class ChatInitiator 
{
   public static ArrayList completedata = null;
   public String getChatAnswer(String query)
   {
        Preprocessor pr = new Preprocessor();
        String result1 = pr.getSpecialSymbolRemoved(query);
        String result2 = pr.getStopWordRemoved(result1);
        String result3 = pr.getStemmedWord(result2);
        System.out.println("Preprocessor Query : "+result3);
            
        String queryanswer = "";
        int bigtermweight = 0;
        if(result3.length()>10)
        {
        try
        {
            for (int i = 0; i < completedata.size(); i++) 
            {
                ArrayList row = (ArrayList) completedata.get(i);
                String sr_no = (String) row.get(0); 
                String question = (String) row.get(1); 
                String answer = (String) row.get(2);
                int term_weight = getTermWeight(question,result3);
                if(term_weight > bigtermweight)
                {
                    bigtermweight = term_weight;
                    queryanswer = answer;
                }
            }
        }
        catch(Exception ex)
        {
            System.out.println("Exception In Class ChatInitiator in method getChatAnswer() : "+ex);
        }
        }
        if(bigtermweight == 0)
        {
            queryanswer ="Sorry I am Not Able To Help You";
        }
        return queryanswer;
   }
    
   public int getTermWeight(String question, String query)
   {
        int count = 0;
        String query_words[] = query.split(" ");
        String question_words[] = question.split(" ");
        for (int i = 0; i < query_words.length; i++) 
        {
            String single_query_words = query_words[i];
            single_query_words = single_query_words.trim();
            for (int j = 0; j < question_words.length; j++) 
            {
                String single_question_words = question_words[j];
                single_question_words = single_question_words.trim();
                if(single_query_words.equals(single_question_words))
                    count ++;
            } 
       }
        return count;
   }
}
