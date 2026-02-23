
package bank.management.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class Withdrawl extends JFrame implements ActionListener
{
    JTextField amount;
    JButton Withdrawl,back;
    String pinnumber;
    
    Withdrawl(String pinnumber)
    {
        this.pinnumber = pinnumber;
        //Logic for frame setting
        setLayout(null);
        setSize(900,900);
        setLocation(300,-200);
        setVisible(true);
        
        //Logic for image setting.
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900,900,Image.SCALE_DEFAULT);
        ImageIcon i3= new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0,0,900,900);
        add(image);
        
        //Logic for label-1.
        JLabel text =  new JLabel("Enter the amount you want to deposit");
        text.setForeground(Color.WHITE);
        text.setFont(new Font ("System ",Font.BOLD,16));
        text.setBounds(170,300,400,20);
        image.add(text);
        
        //Logic for textfield-1.
        amount = new JTextField();
        amount.setFont(new Font ("raleway",Font.BOLD,22));
        amount.setBounds(170,350,320,20);
        image.add(amount);
        
        //Logic for textfield-2.
        Withdrawl = new JButton("Withdrawl");
        Withdrawl.setBounds(355,485,150,30);
        Withdrawl.addActionListener(this);
        image.add(Withdrawl);
        
        //Logic for JButton-1.
        back = new JButton("Back");
        back.setBounds(355,520,150,30);
        back.addActionListener(this);
        image.add(back);
        
        
        
    }
    
    public void actionPerformed(ActionEvent ae)
    {
        if(ae.getSource()== Withdrawl)
        {
            String number = amount.getText();
            Date date = new Date();
            if(number.equals(""))
            {
                JOptionPane.showMessageDialog(null,"Please enter the amount you want to deposit");
            }
            else
            {
                try
                {
                    Conn conn = new Conn();
                    String query = "insert into bank values('"+pinnumber+"', '"+date+"','Withdrwal','"+number+"')";
                    conn.s.executeUpdate(query);
                    JOptionPane.showMessageDialog(null,"Rs "+number+"Withdrawl Succesfully");
                    setVisible(false);
                    new Transactions(pinnumber).setVisible( true);
                                                                      
                }
                catch(Exception e)
                {
                    System.out.println(e);
                    
                }
                
                
                
            }
        }
        else if (ae.getSource()==back)
        {
            setVisible(false);
            new Transactions(pinnumber).setVisible(true);
            
            
        }
    }

    public static void main(String args[]) 
    {
        new Withdrawl("");

    }
}
