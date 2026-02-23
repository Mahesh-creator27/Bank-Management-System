package bank.management.system;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;





public class PinChange extends  JFrame implements ActionListener 
        
{
    
    JTextField pin,repin;
    JButton change,back;
    String pinnumber;
     
    PinChange(String pinnumber)                     
    {
        this.pinnumber = pinnumber;
    
        //Logic for Frame.
        setLayout(null);
        setSize(900,900);
        setLocation(300,0);
        setVisible(true);
        
        //Logic for Image on frame.
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/atm.jpg"));
        Image i2 = i1.getImage().getScaledInstance(900,900,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(0,0,900,900);
        add(image);
        
        //Logic for label-1.
        JLabel text = new JLabel("Change Your Pin");
        text.setForeground(Color.WHITE);
        text.setFont(new Font("raleway",Font.BOLD,16));
        text.setBounds(250,280,500,35);
        image.add(text);
        
        //Logic for label-2.
        JLabel pintext=new JLabel("New Pin");
        pintext.setForeground(Color.WHITE);
        pintext.setFont(new Font("raleway",Font.BOLD,16));
        pintext.setBounds(165,320,180,25);
        image.add(pintext);
        
        //Logic for TextField-1.
        pin = new JTextField();
        pin.setFont(new Font ("raleway",Font.BOLD,25));
        pin.setBounds(330,320,180,25);
        image.add(pin);              
        
        //Logic for label-3.
        JLabel repintext = new JLabel("Re-Enter New Pin");
        repintext.setForeground(Color.WHITE);
        repintext.setFont(new Font("raleway",Font.BOLD,16));
        repintext.setBounds(165,360,180,25);
        image.add(repintext);
        
        //Logic for TextField-2.
        repin =new JTextField();
        repin.setFont(new Font("raleway",Font.BOLD,16));
        repin.setBounds(330,360,180,25);
        image.add(repin); 
        
        //Logic for JButton-1.
        change = new JButton("CHANGE");
        change.setBounds(355,485,150,30);
        change.addActionListener(this);
        image.add(change);
        
        //Logic for JButton-2.
        back = new JButton("BACK");
        back.setBounds(355,520,150,30);
        back.addActionListener(this);
        image.add(back);
                                                   
        
    }
    public void actionPerformed(ActionEvent ae)
    {
        if(ae.getSource()== change)
        {
            try
            {
                String npin = pin.getText();
                String rpin = repin.getText();
                
                if(! npin.equals(rpin))
                {
                    JOptionPane.showMessageDialog(null,"Enter pin does not match");
                    return;
                }
                if(npin.equals(""))
                {
                    JOptionPane.showMessageDialog(null,"Please enter new Pin");
                    return;
                }
                if(rpin.equals(""))
                {
                    JOptionPane.showMessageDialog(null,"Please re-enter new PIN");
                    return;
                } 
                Conn conn = new Conn();
                String query1="update bank set pin ='"+rpin+"'where pin='"+pinnumber+"' ";
                String query2="update login set pin ='"+rpin+"'where pin='"+pinnumber+"' ";
                String query3="update signupthree set pin ='"+rpin+"'where pin='"+pinnumber+"' ";
                
                conn.s.executeUpdate(query1);
                conn.s.executeUpdate(query2);
                conn.s.executeUpdate(query3);
                
                JOptionPane.showMessageDialog(null,"Pin Change Successfully");
                
                setVisible(false);
                new Transactions(rpin).setVisible(true);               

            }
            catch(Exception e)
            {
                 System.out.println(e);
            }

        }
        else
        {
            setVisible(false);
            new Transactions(pinnumber).setVisible(true);
            
        }
    
    }
    public static void main(String args[])
    {
       new PinChange("").setVisible(true);
        
    }
}
