
package bank.management.system;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
    
public class SignupTwo  extends JFrame implements ActionListener
{
    JTextField pan,aadhar;
    JRadioButton syes,sno,eyes,eno;
    JButton next; 
    JComboBox religion,category,income,education,occupation;
    String formno;
    
    SignupTwo(String formno)
    {
        this.formno=formno;
                                
        //Logic for frame creation.
        setLayout(null);
        setSize(750,700);
        setVisible(true);
        setLocation(450,1);
        getContentPane().setBackground(Color.WHITE);
        
        //Logic for Title-1.  
        setTitle("NEW ACCOUTN APPLICATION FORM - PAGE 2");
        
        //Logic for Label-2.
        JLabel additionaldetails = new JLabel("Page 1-ADDITIONAL DETAILS");
        additionaldetails.setFont(new Font("Raleway",Font.BOLD,18));
        additionaldetails.setBounds(250,50,600,40);
        add(additionaldetails);
        
        //Logic for Label-3.
        JLabel name = new JLabel("RELIGION:");
        name.setFont(new Font("Raleway",Font.BOLD,15));
        name.setBounds(80,100,100,40);
        add(name);          
        //Logic for JComboBox-3.
        String valReligion[]={"Hindu","Muslim","Sikh","Christian","Other"};
        religion = new JComboBox(valReligion);
        religion.setBounds(300,100,400,30);
        add(religion);
        
                    
        //Logic for Label-4.
        JLabel fname = new JLabel("CATEGORY:");
        fname.setFont(new Font("Raleway",Font.BOLD,15));
        fname.setBounds(80,150,200,40);
        add(fname);        
        //Logic for JComboBox-4.
        String valCategory[]={"GENERAL","OBC","SC","ST","OTHER"};
        category = new JComboBox(valCategory);
        category.setBounds(300,150,400,30);
        add(category);                 
        
        //Logic for Label-5.
        JLabel dob = new JLabel("INCOME:");
        dob.setFont(new Font("Raleway",Font.BOLD,15));
        dob.setBounds(80,200,200,40);
        add(dob);        
        
        //Logic for JComboBox-5.
        String valIncome[]={"NULL","<1,50,000","<2,50,000","<5,00,000","UPTO 10,00,000"};
        income = new JComboBox(valIncome);
        income.setBounds(300,200,400,40);
        add(income);        
         
        //Logic for Label-6.
        JLabel gender = new JLabel("EDUCATIONAL");
        gender.setFont(new Font("Raleway",Font.BOLD,15));
        gender.setBounds(80,270,200,40);
        add(gender);               
        //Logic for Label-6/a
        JLabel email = new JLabel("QUALIFICATION:");
        email.setFont(new Font("Raleway",Font.BOLD,15));
        email.setBounds(80,300,200,40);
        add(email);
        //Logic for JComboBox-6.
        String valEducation[]={"Non-graduate","Graduate","Post Graduate","Doctrate","Others"};
        education = new JComboBox(valEducation);
        education.setBounds(300,300,400,40);
        add(education);                            
            
        
        //Logic for Label-8.
        JLabel marital = new JLabel("OCCUPATION:");
        marital.setFont(new Font("Raleway",Font.BOLD,15));
        marital.setBounds(80,350,200,40);
        add(marital);
        //Logic for JComboBox-8.
        String valOccupation[]={"Salaried","Self-Employed","Bussiness","Student","Retierd","Ohters"};
        occupation = new JComboBox(valOccupation);
        occupation.setBounds(300,350,400,40);
        add(occupation);    
        //------------------------------------------------------------------------------------------------
        
        //Logic for Label-9.
        JLabel adress = new JLabel("PAN NUMBER:");
        adress.setFont(new Font("Raleway",Font.BOLD,15));
        adress.setBounds(80,400,200,40);
        add(adress);
        //Logic for TextField-9.
        pan = new JTextField();
        pan.setFont(new Font("Raleway",Font.BOLD,15));
        pan.setBounds(300,400,400,30);
        add(pan);
        
        //Logic for Label-10.
        JLabel city = new JLabel("AADHAR NUMBER:");
        city.setFont(new Font("Raleway",Font.BOLD,15));
        city.setBounds(80,450,200,40);
        add(city);
        //Logic for TextField-10.
        aadhar = new JTextField();
        aadhar.setFont(new Font("Raleway",Font.BOLD,15));
        aadhar.setBounds(300,450,400,30);
        add(aadhar);
        
        //Logic for Label-11.
        JLabel seniorcitizen = new JLabel("SENIOR CITIZEN:");
        seniorcitizen.setFont(new Font("Raleway",Font.BOLD,15));
        seniorcitizen.setBounds(80,500,200,40);
        add(seniorcitizen);
        //LOgic for RadioButtons for Senior citizen status-11.
        syes = new JRadioButton("YES");
        syes.setBounds(300,500,120,30);
        syes.setBackground(Color.WHITE);
        add(syes);
        
        sno = new JRadioButton("NO");
        sno.setBounds(450,500,120,30);
        sno.setBackground(Color.WHITE);
        add(sno ); 
                
        ButtonGroup maritalgroup = new ButtonGroup();
        maritalgroup.add(syes);
        maritalgroup.add(sno);                      
                
        //Logic for Label-12.
        JLabel existingaccount = new JLabel("EXISTING ACCOUNT:");
        existingaccount.setFont(new Font("Raleway",Font.BOLD,15));
        existingaccount.setBounds(80,550,200,40);
        add(existingaccount);
        //LOgic for RadioButtons for Senior citizen status-12.
        eyes = new JRadioButton("YES");
        eyes.setBounds(300,550,200,40);
        eyes.setBackground(Color.WHITE);
        add(eyes);
        
        eno = new JRadioButton("NO");
        eno.setBounds(450,550,200,40);
        eno.setBackground(Color.WHITE);
        add(eno ); 
                
        ButtonGroup emaritalgroup = new ButtonGroup();
        emaritalgroup.add(eyes);
        emaritalgroup.add(eno);                      
                              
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
        //All are JComboBox.
        String sreligion = (String)religion.getSelectedItem();
        String scategory = (String)category.getSelectedItem();
        String sincome = (String)income.getSelectedItem();
        String seducation = (String)education.getSelectedItem();
        String soccupation = (String)occupation.getSelectedItem();
                       
        //All are RadioButtons we want to fixed their condition here.
        //Choise-1 of radio buttons.
        String seniorcitizen = null;
        if (syes.isSelected())
        {
            seniorcitizen = "YES";
        }
        else if(sno.isSelected())
        {
            seniorcitizen = "NO";
            
        }
        //Choise-2 of radio buttons.
        String existingaccount  = null;
        if(eyes.isSelected())
        {
            existingaccount="YES";
        }
        else if(eno.isSelected())
        {
            existingaccount="NO";
        }
        
        //All are TextField.
        String span = pan.getText();
        String saadhar = aadhar.getText();
               
        
        //Exception handling part with validation dialog box.
        try
        {            
                Conn c = new Conn();
                String query = "insert into signuptwo values('"+formno+"','"+sreligion+"','"+scategory+"','"+sincome+"','"+seducation+"','"+soccupation+"','"+span+"','"+saadhar+"','"+seniorcitizen+"','"+existingaccount+"')";
                c.s.executeUpdate(query);
                
                //create object for signupthree. 
                setVisible(false);
                new SignupThree(formno).setVisible(true);
                
                        
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    
        
    }

    public static void main(String args[]) 
    {
       new SignupTwo("");
   
    }
}
