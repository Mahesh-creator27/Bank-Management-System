
package bank.management.system;
import javax.swing.*;
import java.util.*;
import java.awt.*;
import java.sql.*;

public class MiniStatement extends JFrame 
{

    MiniStatement(String pinnumber)
    {
        //Logic for frame.
        setLayout(null);
        setTitle("Mini Statement");  
        setSize (400,600);
        setLocation(20,20);
        getContentPane().setBackground(Color.WHITE);
        setVisible(true);
        
        //Logic for Label-1.
        JLabel mini = new JLabel();    
        mini.setBounds(20,140,400,200);
        add(mini);
        
        
        //Logic for Label-2.
        JLabel bank = new JLabel("Indian Bank");
        bank.setBounds(150,20,100,20);
        add(bank);
        
        //Logic for label-3.
        JLabel card = new JLabel();
        card.setBounds(20,80,300,20);              
        add(card);
        
        //Logic for label-4.
        JLabel balance = new JLabel();
        balance.setBounds(20,400,300,20);
        add(balance);
        
        try
        {
            Conn conn = new Conn();
            ResultSet rs = conn.s.executeQuery("select *  from login where pin = '"+pinnumber+"' ");
            while(rs.next())
            {
                card.setText("Card Number : "+rs.getString("cardnumber").substring(0,4)+"xxxxxxxx"+rs.getString("cardnumber").substring(12));
            }
        }
        catch(Exception e)
        {
            System.out.println(e);
            
        }
        
        try
        {
            Conn conn = new Conn();
            int bal = 0;
            ResultSet rs = conn.s.executeQuery("select * from bank where pin ='"+pinnumber+"'");
            while(rs.next())
            {
                mini.setText(mini.getText()+ "<html> " + rs.getString("date")+ "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;" + rs.getString("type")+ "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;" +rs.getString("amount")+"<br><br><html>");
                
                  if(rs.getString("type").equals("Deposit"))
                    {
                        bal += Integer.parseInt(rs.getString("amount"));
                        
                    }
                    else
                    {
                        bal -= Integer.parseInt(rs.getString("amount"));
                    }
            }
            balance.setText("your current account balance is Rs " + bal);
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
          
        
        
    }
            
            
    public static void main(String args[]) 
    {
        new MiniStatement("");
   
    }
}
