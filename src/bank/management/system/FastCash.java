package bank.management.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.Date;

public class FastCash extends JFrame implements ActionListener
{
    
    JButton deposit,ministatement,withdrawl,fastcash,balanceenquiry,pinchange,exit;
    String pinnumber;
    
    FastCash(String pinnumber)
    {
        this.pinnumber=pinnumber;
        //Logic for Frame setting.
        setLayout(null);
        setSize(900,900);
        setLocation(300,-200);
        setUndecorated(true);
        setVisible(true);
        
        ImageIcon i1=new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900,900,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0,0,900,900);
        add(image);
        
        //Logic for label-1.
        JLabel text = new JLabel("SELECT WITHDRAWL AMOUNT");
        text.setBounds(215,300,700,35);
        text.setForeground(Color.WHITE);
        text.setFont(new Font("Raleway",Font.BOLD,16));
        image.add(text); 
        
        //Logic for Button-1.
        deposit = new JButton("RS 100");
        deposit.setBounds(170,415,150,30);
        deposit.addActionListener(this);
        image.add(deposit);
        
        //Logic for Button-2.
        withdrawl = new JButton("RS 500");
        withdrawl.setBounds(355,415,150,30);
        withdrawl.addActionListener(this);
        image.add(withdrawl);
        
        //Logic for Button-3.
        fastcash = new JButton("RS 1000");
        fastcash.setBounds(170,450,150,30);
        fastcash.addActionListener(this);
        image.add(fastcash);
        
        //Logic for Button-4.
        ministatement = new JButton("RS 2000");
        ministatement.setBounds(355,450,150,30);
        ministatement.addActionListener(this);
        image.add(ministatement);
        
        //Logic for Button-5.
        pinchange = new JButton("RS 5000");
        pinchange.setBounds(170,485,150,30);
        pinchange.addActionListener(this);
        image.add(pinchange);
        
        //Logiv for Button-6.
        balanceenquiry = new JButton("RS 10000");
        balanceenquiry.setBounds(355,485,150,30);
        balanceenquiry.addActionListener(this);
        image.add(balanceenquiry);
        
        //Logic for Button-7.
        exit = new JButton("BACK");
        exit.setBounds(355,520,150,30);
        exit.addActionListener(this);
        image.add(exit);
        
        
         
        
        
    }
    public void actionPerformed(ActionEvent ae)
    {
        if (ae.getSource()== exit)
        {
             setVisible(false);
             new Transactions(pinnumber).setVisible(true);
                         
        }
        else if (ae.getSource()==deposit)
        {
            setVisible(false);
            new Deposit(pinnumber).setVisible(true);
            
        }
        else 
        {
            String amount = ((JButton)ae.getSource()).getText().substring(3);
            Conn c = new Conn();
            try
            {
                ResultSet rs = c.s.executeQuery("select * from bank where pin = '"+pinnumber+"'");
                int balance = 0;
                while(rs.next())
                {
                    if(rs.getString("type").equals("Deposit"))
                    {
                        balance += Integer.parseInt(rs.getString("amount"));
                        
                    }
                    else
                    {
                        balance -= Integer.parseInt(rs.getString("amount"));
                    }
                    
                }
                if(ae.getSource()!= exit && balance < Integer.parseInt(amount))
                {
                    JOptionPane.showMessageDialog(null,"Insuffucient Balance");
                    return;
                    
                }
                Date date = new Date();
                String query = "insert into bank values('"+pinnumber+"','"+date+"','withdrawl','"+amount+"')";
                c.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null,"Rs"+amount+"Debited Successfully");
                
                setVisible (false);
                new Transactions(pinnumber).setVisible(true);                
                 
                               
            }catch(Exception e)
            {
                System.out.println(e);
            }
            
                  
        }
    }
    
  public static void main(String args[]) 
  {
       new FastCash("");
  }
}
