
package com.mycompany.cbs_chatbot;

import java.util.ArrayList;


public class Cbs_chatbot {

    public static void main(String[] args) {
        
        Preprocessor pr = new Preprocessor();
        ArrayList completedata = new ChatDBOperation().getChatDataFromAWS();
        for (int i = 0; i < completedata.size(); i++) 
        {
            ArrayList row = (ArrayList) completedata.get(i);
            String question = (String) row.get(1);
            String result1 = pr.getSpecialSymbolRemoved(question);
            String result2 = pr.getStopWordRemoved(result1);
            String result3 = pr.getStemmedWord(result2);
            row.set(1, result3);
        }
        ChatInitiator.completedata=completedata;
                
        
        
        
        
        
        
        
        
        StudentName sn = new StudentName();
        sn.setVisible(true);
        sn.setSize(400,350);
        sn.setLocation(550, 150);
    }
}
