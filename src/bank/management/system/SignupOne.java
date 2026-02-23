
package bank.management.system;
import java.awt.*;
import javax.swing.*;
import java.util.*;
import com.toedter.calendar.JDateChooser;
import java.awt.event.*;

public class SignupOne  extends JFrame implements ActionListener
{
    long random;
    JTextField nameTextField,fnameTextField,dobTextField,emailTextField,adressTextField,cityTextField,stateTextField,pinTextField;
    JRadioButton male,female,other, married,unmarried;
    JButton next; 
    JDateChooser dateChooser;
    
    SignupOne()
    {
                        
        //Logic for frame creation.
        setLayout(null);
        setSize(750,700);
        setVisible(true);
        setLocation(450,1);
        getContentPane().setBackground(Color.WHITE);
        
        //Logic for Label-1.
        Random ran=new Random();
        long random=Math.abs((ran.nextLong()%9000L)+1000L);    
        
        JLabel formno = new JLabel("APPLICATION FORM NO."+random);
        formno.setFont(new Font("Raleway",Font.BOLD,38));
        formno.setBounds(90,20,600,40);
        add(formno);
         
        //Logic for Label-2.
        JLabel personaldetails = new JLabel("Page 1-PERSONAL DETAILS");
        personaldetails.setFont(new Font("Raleway",Font.BOLD,18));
        personaldetails.setBounds(250,50,600,40);
        add(personaldetails);
        
        //Logic for Label-3.
        JLabel name = new JLabel("NAME:");
        name.setFont(new Font("Raleway",Font.BOLD,15));
        name.setBounds(80,100,100,40);
        add(name);          
        //Logic for TextField-3.
        nameTextField = new JTextField();
        nameTextField.setFont(new Font("Raleway",Font.BOLD,15));
        nameTextField.setBounds(300,100,400,30);
        add(nameTextField);
        
                    
        //Logic for Label-4.
        JLabel fname = new JLabel("FATHER'S NAME:");
        fname.setFont(new Font("Raleway",Font.BOLD,15));
        fname.setBounds(80,150,200,40);
        add(fname);        
        //Logic for TextField-4.
        fnameTextField = new JTextField();
        fnameTextField.setFont(new Font("Raleway",Font.BOLD,15));
        fnameTextField.setBounds(300,150,400,30);
        add(fnameTextField);
        
        //Logic for Label-5.
        JLabel dob = new JLabel("DATE OF BIRTH:");
        dob.setFont(new Font("Raleway",Font.BOLD,15));
        dob.setBounds(80,200,200,40);
        add(dob);        
        //Logic for TextField-5.
        dateChooser = new JDateChooser();
        dateChooser.setFont(new Font("Arial",Font.BOLD,15));
        dateChooser.setForeground(new Color(105,105,105));
        dateChooser.setBounds(300,200,400,40);
        add(dateChooser);        
        
        //Logic for Label-6.
        JLabel gender = new JLabel("GENDER:");
        gender.setFont(new Font("Raleway",Font.BOLD,15));
        gender.setBounds(80,250,200,40);
        add(gender);
        //LOgic for RadioButtons for genders-6.
        male = new JRadioButton("Male");
        male.setBounds(300,250,60,30);
        male.setBackground(Color.WHITE);
        add(male);
        female = new JRadioButton("Female");
        female.setBounds(450,250,120,30);
        female.setBackground(Color.WHITE);
        add(female);      
        ButtonGroup gendergroup = new ButtonGroup();
        gendergroup.add(male);
        gendergroup.add(female);
        
        //Logic for Label-7.
        JLabel email = new JLabel("EMAIL ADDRESS:");
        email.setFont(new Font("Raleway",Font.BOLD,15));
        email.setBounds(80,300,200,40);
        add(email);
        //Logic for TextField-7.
        emailTextField = new JTextField();
        emailTextField.setFont(new Font("Raleway",Font.BOLD,15));
        emailTextField.setBounds(300,300,400,30);
        add(emailTextField);
        
        //Logic for Label-8.
        JLabel marital = new JLabel("MARITAL STATUS:");
        marital.setFont(new Font("Raleway",Font.BOLD,15));
        marital.setBounds(80,350,200,40);
        add(marital);
        //LOgic for RadioButtons for marital status-8.
        married = new JRadioButton("Married");
        married.setBounds(300,350,120,30);
        married.setBackground(Color.WHITE);
        add(married);
        unmarried = new JRadioButton("Unmarried");
        unmarried.setBounds(450,350,120,30);
        unmarried.setBackground(Color.WHITE);
        add(unmarried); 
        other = new JRadioButton("Other");
        other.setBounds(600,350,120,30);
        other.setBackground(Color.WHITE);
        add(other);         
        ButtonGroup maritalgroup = new ButtonGroup();
        maritalgroup.add(married);
        maritalgroup.add(unmarried);
        maritalgroup.add(other);
        
        //Logic for Label-9.
        JLabel adress = new JLabel("ADRESS:");
        adress.setFont(new Font("Raleway",Font.BOLD,15));
        adress.setBounds(80,400,200,40);
        add(adress);
        //Logic for TextField-9.
        adressTextField = new JTextField();
        adressTextField.setFont(new Font("Raleway",Font.BOLD,15));
        adressTextField.setBounds(300,400,400,30);
        add(adressTextField);
        
        //Logic for Label-10.
        JLabel city = new JLabel("CITY:");
        city.setFont(new Font("Raleway",Font.BOLD,15));
        city.setBounds(80,450,200,40);
        add(city);
        //Logic for TextField-10.
        cityTextField = new JTextField();
        cityTextField.setFont(new Font("Raleway",Font.BOLD,15));
        cityTextField.setBounds(300,450,400,30);
        add(cityTextField);
        
        //Logic for Label-11.
        JLabel state = new JLabel("STATE:");
        state.setFont(new Font("Raleway",Font.BOLD,15));
        state.setBounds(80,500,200,40);
        add(state);
        //Logic for TextField-10.
        stateTextField = new JTextField();
        stateTextField.setFont(new Font("Raleway",Font.BOLD,15));
        stateTextField.setBounds(300,500,400,30);
        add(stateTextField);
        
        //Logic for Label-12.
        JLabel pincode = new JLabel("PINCODE:");
        pincode.setFont(new Font("Raleway",Font.BOLD,15));
        pincode.setBounds(80,550,200,40);
        add(pincode);
        //Logic for TextField-12.
        pinTextField = new JTextField();
        pinTextField.setFont(new Font("Raleway",Font.BOLD,15));
        pinTextField.setBounds(300,550,400,30);
        add(pinTextField);
        
        //LOgic for Next Button.
        next = new JButton("NEXT");
        next.setBounds(600,600,100,30);
        next.setForeground(Color.BLACK);
        next.setBackground(Color.WHITE);
        next.setFont(new Font("Raleway",Font.BOLD,14));
        next.addActionListener(this);
        add(next);
        
        
    }
    public void actionPerformed(ActionEvent ae)
    {
        //All are TextField and we want input data of them.
        String formno = ""+random;
        String name = nameTextField.getText();
        String fname = fnameTextField.getText();
        String adress = adressTextField.getText();
        String city = cityTextField.getText();
        String state = stateTextField.getText();
        String pin = pinTextField.getText();
        String email = emailTextField.getText();
        
        //Special TextField which contain jar file.
        String dob = ((JTextField) dateChooser.getDateEditor().getUiComponent()).getText();
        
        //All are RadioButtons we want to fixed ther condition here.
        String gender = null;
        if (male.isSelected())
        {
            gender = "Male";
        }
        else if(female.isSelected())
        {
            gender = "Female";
            
        }
        String marital = null;
        if(married.isSelected())
        {
            marital="Married";
        }
        else if(unmarried.isSelected())
        {
            marital="Unmarried";
        }
        else if(other.isSelected())
        {
            marital="Other";
        }
         
        
        //Exception handling part with validation dialog box.
        try
        {
            if(name.equals(""))
            {
                JOptionPane.showMessageDialog(null,"Name is Required");
            }
            else
            {
                Conn c = new Conn();
                String query = "insert into signup values('"+formno+"','"+name+"','"+fname+"','"+dob+"','"+gender+"','"+email+"','"+marital+"','"+adress+"','"+city+"','"+state+"','"+pin+"')";
                c.s.executeUpdate(query);
                
                // To open page of SignupTwo and passing same value from one page to another page.
                
               setVisible(false);
               new SignupTwo(formno).setVisible(true);
            }
            
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    
        
    }

    public static void main(String args[]) 
    {
       new SignupOne();
   
    }
}
