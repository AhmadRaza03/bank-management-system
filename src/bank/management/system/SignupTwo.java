package bank.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class SignupTwo extends JFrame implements ActionListener {
    JTextField pan, adhar;
    JButton next;
    JRadioButton syes, sno, eyes, eno;
    JComboBox religion, category, occupation, education, income;
    String formno;
    
    SignupTwo(String formno){
        this.formno = formno ;
        setLayout(null);
        setTitle("NEW ACCOUNT APPLICATION FORM - PAGE 2 ");
        
        JLabel additionalDetails = new JLabel("Page 2: Additional Details");
        additionalDetails.setFont(new Font("Raleway", Font.BOLD,22));
        additionalDetails.setBounds(290,80,400,30);
        add(additionalDetails);

        JLabel Religion = new JLabel("Religion:");
        Religion.setFont(new Font("Raleway", Font.BOLD,20));
        Religion.setBounds(100,140,100,30);
        add(Religion);
        
        String valReligion[] = {"Muslim", "Hindu", "Christian", "Sikh", "Other"}; 
        religion = new JComboBox(valReligion);
        religion.setBounds(300,140,400,30);
        religion.setBackground(Color.WHITE);
        add(religion);
        
        JLabel Category = new JLabel("Category:");
        Category.setFont(new Font("Raleway", Font.BOLD,20));
        Category.setBounds(100,190,200,30);
        add(Category);
        
        String valCategory[] = {"General", "ST", "SC", "OBC", "Other"};
        category = new JComboBox(valCategory);
        category.setBounds(300,190,400,30);
        category.setBackground(Color.WHITE);
        add(category);

        JLabel Income = new JLabel("Income:");
        Income.setFont(new Font("Raleway", Font.BOLD,20));
        Income.setBounds(100,240,200,30);
        add(Income);
        
        String incomeCategory[] = {"Null", "< 1,50,000", "< 2,50,000", "< 5,00,000", "Upto 10,00,000"};
        income = new JComboBox(incomeCategory);
        income.setBounds(300,240,400,30);
        income.setBackground(Color.WHITE);
        add(income);
        
        JLabel Educational = new JLabel("Educational");
        Educational.setFont(new Font("Raleway", Font.BOLD,20));
        Educational.setBounds(100,290,200,30);
        add(Educational);
        
        JLabel Qualification = new JLabel("Qualification:");
        Qualification.setFont(new Font("Raleway", Font.BOLD,20));
        Qualification.setBounds(100,315,200,30);
        add(Qualification);
        
        String educationalValues[] = {"None-Gratuate", "Graduate", "Post-Graduate", "Doctrate", "Other"};
        education = new JComboBox(educationalValues);
        education.setBounds(300,315,400,30);
        education.setBackground(Color.WHITE);
        add(education);


        JLabel Occupation = new JLabel("Occupation:");
        Occupation.setFont(new Font("Raleway", Font.BOLD,20));
        Occupation.setBounds(100,390,200,30);
        add(Occupation);
        
        String occupationValues[] = {"Salaried", "Self-Employed", "Business", "Student", "Retired", "Other"};
        occupation = new JComboBox(occupationValues);
        occupation.setBounds(300,390,400,30);
        occupation.setBackground(Color.WHITE);
        add(occupation);
        
        JLabel PAN = new JLabel("PAN Number:");
        PAN.setFont(new Font("Raleway", Font.BOLD,20));
        PAN.setBounds(100,440,200,30);
        add(PAN);

        pan = new JTextField();
        pan.setFont(new Font("Raleway", Font.BOLD, 14));
        pan.setBounds(300,440,400,30);
        add(pan);

        JLabel Aadhar = new JLabel("Aadhar Number:");
        Aadhar.setFont(new Font("Raleway", Font.BOLD,20));
        Aadhar.setBounds(100,490,200,30);
        add(Aadhar);

        adhar = new JTextField();
        adhar.setFont(new Font("Raleway", Font.BOLD, 14));
        adhar.setBounds(300,490,400,30);
        add(adhar);

        JLabel SeniorCitizen = new JLabel("Senior Citizen:");
        SeniorCitizen.setFont(new Font("Raleway", Font.BOLD,20));
        SeniorCitizen.setBounds(100,540,200,30);
        add(SeniorCitizen);
        
        syes = new JRadioButton("Yes");
        syes.setBounds(300,540,100,30);
        syes.setBackground(Color.WHITE);
        add(syes);

        sno = new JRadioButton("No");
        sno.setBounds(450,540,100,30);
        sno.setBackground(Color.WHITE);
        add(sno);
        
        ButtonGroup seniorGroup = new ButtonGroup();
        seniorGroup.add(syes);
        seniorGroup.add(sno);

        JLabel exisitingAccount = new JLabel("Exisiting Account:");
        exisitingAccount.setFont(new Font("Raleway", Font.BOLD,20));
        exisitingAccount.setBounds(100,590,200,30);
        add(exisitingAccount);
        
        eyes = new JRadioButton("Yes");
        eyes.setBounds(300,590,100,30);
        eyes.setBackground(Color.WHITE);
        add(eyes);

        eno = new JRadioButton("No");
        eno.setBounds(450,590,100,30);
        eno.setBackground(Color.WHITE);
        add(eno);
        
        ButtonGroup exisitingGroup = new ButtonGroup();
        exisitingGroup.add(eyes);
        exisitingGroup.add(eno);

        next = new JButton("Next");
        next.setBackground(Color.BLACK);
        next.setForeground(Color.WHITE);
        next.setFont(new Font("Raleway",Font.BOLD, 14));
        next.setBounds(620,660,80,30);
        next.addActionListener(this);
        add(next);
        
        getContentPane().setBackground(Color.WHITE);
        
        setSize(850,800);
        setLocation(350,10);
        setVisible(true);
    }
    
    public void actionPerformed(ActionEvent ae){
        String Religion = (String)religion.getSelectedItem();
        String Category = (String)category.getSelectedItem();
        String Income = (String)income.getSelectedItem();
        String Education = (String)education.getSelectedItem();
        String Occupation = (String)occupation.getSelectedItem();
        String SeniorCitizen = null;
        if(syes.isSelected()){
            SeniorCitizen = "Yes";
        }else if(sno.isSelected()){
            SeniorCitizen = "No";
        }
        String exisitingAccount = null;
        if(eyes.isSelected()){
            exisitingAccount = "Yes";
        }else if(eno.isSelected()){
            exisitingAccount = "No";
        }
        String Pan = pan.getText();
        String Aadhar = adhar.getText();
        
        try{
            if(pan.equals("")){
                JOptionPane.showMessageDialog(null, "Pan number is Required");
            }else{
                Conn c = new Conn();
                String query = "insert into signuptwo values('"+formno+"', '"+Religion+"', '"+Category+"', '"+Income+"', '"+Education+"', '"+Occupation+"', '"+Pan+"', '"+Aadhar+"', '"+SeniorCitizen+"', '"+exisitingAccount+"')";
                c.s.executeUpdate(query);
                
                //signupThree object
                setVisible(false);
                new SignupThree(formno).setVisible(true);
            }


        }catch (Exception e){
            System.out.println(e);
        }
        
       
    }

    public static void main(String args[]) {
        new SignupTwo("");
    }
}

