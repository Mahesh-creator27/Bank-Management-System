
package bank.management.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class SignupThree extends JFrame implements ActionListener {
    
    JRadioButton savingaccount,fixdepositaccount,currentaccount,recurringaccount; 
    JCheckBox c1,c2,c3,c4,c5,c6,c7;
    JButton submit,cancel;
    String formno;
     
    
    SignupThree( String formno)
    {
        this.formno = formno;
        
        //Logic for frame creation.
        setLayout(null);
        setSize(850,900);
        setVisible(true);
        setLocation(350,-50);
        getContentPane().setBackground(Color.WHITE);
        
        //Logic for label-*.
        JLabel  accountdetails = new JLabel("Page 3: Account Details");
        accountdetails.setFont(new Font ("Raleway",Font.BOLD,22));
        accountdetails.setBounds(280,40,400,40);
        add(accountdetails);
        
        //Logic for label-*.
        JLabel accountType = new JLabel("Account Type:");
        accountType.setFont(new Font ("Raleway",Font.BOLD,22));
        accountType.setBounds(100,140,200,30);
        add(accountType);
        
        //LOgic for RadioButtons-1.
        savingaccount = new JRadioButton("SAVING ACCOUNT");
        savingaccount.setBounds(100,180,250,20);
        savingaccount.setBackground(Color.WHITE);
        add(savingaccount);
        
        //LOgic for RadioButtons-2.
        fixdepositaccount = new JRadioButton("FIXED DEPOSIT ACCOUNT");
        fixdepositaccount.setBounds(350,180,250,20);
        fixdepositaccount.setBackground(Color.WHITE);
        add(fixdepositaccount);
        
        //LOgic for RadioButtons-3.
        currentaccount = new JRadioButton("CURRENT ACCOUNT");
        currentaccount.setBounds(100,220,250,20);
        currentaccount.setBackground(Color.WHITE);
        add(currentaccount);        
        
        //LOgic for RadioButtons-4.
        recurringaccount = new JRadioButton("RECCURING DEPOSIT ACCOUNT");
        recurringaccount.setBounds(350,220,250,20);
        recurringaccount.setBackground(Color.WHITE);
        add(recurringaccount);
        
        //Logic for Buttongroup.
        
        ButtonGroup groupaccount = new ButtonGroup();
        groupaccount.add(savingaccount);
        groupaccount.add(fixdepositaccount);
        groupaccount.add(currentaccount);
        groupaccount.add(recurringaccount);
        
        //Logic for label-3.
        JLabel card = new JLabel("Card Number");
        card.setFont(new Font("RALEWAY",Font.BOLD,22));
        card.setBounds(100,300,200,30);
        add(card);
        
        //Logic for label-4.
        JLabel number = new JLabel("xxxx-xxxx-xxxx-4184");
        number.setFont(new Font("RALEWAY",Font.BOLD,22));
        number.setBounds(350,300,300,30);
        add(number);
        
        //Logic for label-5.
        JLabel carddetail = new JLabel("Your 16 digit card number");
        carddetail.setFont(new Font("RALEWAY",Font.BOLD,12));
        carddetail.setBounds(100,340,200,20);
        add(carddetail);
        
        //Logic for label-6.
        JLabel pin = new JLabel("PIN:");
        pin.setFont(new Font("RALEWAY",Font.BOLD,22));
        pin.setBounds(100,370,200,30);
        add(pin);
        
        //Logic for label-7.
        JLabel pnumber = new JLabel("xxxx");
        pnumber.setFont(new Font("RALEWAY",Font.BOLD,22));
        pnumber.setBounds(350,370,300,30);
        add(pnumber);
        
         //Logic for label-8.
        JLabel pindetails = new JLabel("Your 16 digit card number");
        pindetails.setFont(new Font("RALEWAY",Font.BOLD,12));
        pindetails.setBounds(100,400 ,200,20);
        add(pindetails);
        
        //Logic for checkbox-1.
        c1 = new JCheckBox("ATM CARD");
        c1.setBackground(Color.WHITE);
        c1.setFont(new Font("RALEWAY",Font.BOLD,16));
        c1.setBounds(100,450,200,30);
        add(c1);
        
          //Logic for checkbox-2.
        c2 = new JCheckBox("Internet Banking");
        c2.setBackground(Color.WHITE);
        c2.setFont(new Font("RALEWAY",Font.BOLD,16));
        c2.setBounds(350,450,200,30);
        add(c2);
        
          //Logic for checkbox-3.
        c3 = new JCheckBox("Mobile Banking");
        c3.setBackground(Color.WHITE);
        c3.setFont(new Font("RALEWAY",Font.BOLD,16));
        c3.setBounds(100,500,200,30);
        add(c3);
        
          //Logic for checkbox-4.
        c4 = new JCheckBox("Email and SMS Alerts");
        c4.setBackground(Color.WHITE);
        c4.setFont(new Font("RALEWAY",Font.BOLD,16));
        c4.setBounds(350,500,200,30);
        add(c4);
        
          //Logic for checkbox-5.
        c5 = new JCheckBox("Cheque Book");
        c5.setBackground(Color.WHITE);
        c5.setFont(new Font("RALEWAY",Font.BOLD,16));
        c5.setBounds(100,550,200,30);
        add(c5);
        
          //Logic for checkbox-6.
        c6 = new JCheckBox("E-Statement");
        c6.setBackground(Color.WHITE);
        c6.setFont(new Font("RALEWAY",Font.BOLD,16));
        c6.setBounds(350,550,200,30);
        add(c6);
        
          //Logic for checkbox-7.
        c7 = new JCheckBox("I here by declare that above entered details are correct to the best of my knowledge.");
        c7.setBackground(Color.WHITE);
        c7.setFont(new Font("RALEWAY",Font.BOLD,12));
        c7.setBounds(100,600,600,30);
        add(c7);
        
        // Logic for Button-1.
        submit = new JButton("Submit");
        submit.setBackground(Color.WHITE);
        submit.setForeground(Color.BLACK);
        submit.setFont(new Font("Raleway",Font.BOLD,14));
        submit.setBounds(250,650,100,30);
        submit.addActionListener(this);
        add(submit);
        
        
        //Logic for Button-2.
        cancel= new JButton("Cancel");
        cancel.setBackground(Color.WHITE);
        cancel.setForeground(Color.BLACK);
        cancel.setFont(new Font("Raleway",Font.BOLD,14));
        cancel.setBounds(420,650,100,30);
        cancel.addActionListener(this);
        add(cancel);
          
        
        getContentPane().setBackground(Color.WHITE);
        
        
    }
    public void actionPerformed(ActionEvent ae)
    {
        if(ae.getSource()==submit)
        {
            String accountType = null;
            if(savingaccount.isSelected())
            {
                accountType="Saving Account";
            }
            else if (fixdepositaccount.isSelected())
            {
                accountType="Fixed Deposit Account";
            }
            else if(currentaccount.isSelected())
            {
                accountType="Current Account";
                
            }
            else if(recurringaccount.isSelected())
            {
                accountType="Reccuring Deposit Account";
            }
            
            Random random= new Random();
            String cardnumber= ""+Math.abs((random.nextLong()%9000000000L) +504093600000000L);
            String pinnumber = ""+Math.abs((random.nextLong()%9000L)+1000L);
            String facility = "";
            if(c1.isSelected()) 
            {
                facility = facility + "ATM CARD";
            }
            else if(c2.isSelected())
            {
                facility = facility + "Internet Banking";
            }
            else if(c3.isSelected())
            {
                facility = facility+ "Mobile Banking";
            }
            else if (c4.isSelected())
            {
                facility = facility + "Emails and Sms Alerts";
            }
            else if (c4.isSelected())
            {
                facility = facility +"Cheque Book";
            }
            else if (c5.isSelected())
            {
                facility = facility + "E-Statement";
            }
            
            //Logic for exception handling.
            try
            {
                if(accountType.equals(""))
                {
                    JOptionPane.showMessageDialog(null,"Account Type  is Required");
                    
                }
                else
                {
                    Conn conn = new Conn();
                    String query1 =" insert into signupthree values('"+formno+"','"+accountType+"','"+cardnumber+"','"+pinnumber+"','"+facility+"')";
                    String query2 =" insert into login values('"+formno+"','"+cardnumber+"','"+pinnumber+"')";
                    conn.s.executeUpdate(query1);
                    conn.s.executeUpdate(query2);
                    JOptionPane.showMessageDialog(null,"Card Number"+cardnumber+"\n Pin: "+pinnumber);
                    
                    //Logic to jump on deposit window.
                    setVisible (false);
                    new Deposit(pinnumber).setVisible(false);
                    
                    
                }
            } 
            catch(Exception e)
            {
                System.out.println(e);                                
            }                                   
        }
        else if(ae.getSource()==cancel)
        {
            setVisible(false);
            new Login().setVisible(true);             
        }
    }

    public static void main(String args[])
    {
        new SignupThree("");
    }
}
