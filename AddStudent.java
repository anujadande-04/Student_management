
package studentmanagement;

import java.awt.*;
import javax.swing.*;
import java.util.*;
import java.awt.event.*;
import com.toedter.calendar.JDateChooser;

public class AddStudent extends JFrame implements ActionListener
{
   // Random ran = new Random();
    //int number = ran.nextInt(999999);
   
    JTextField tfname, tffname, tfphone, tfaadhar, tfemail, tfoccupation, tfaddress,tfenrollment;
   
     JComboBox Department;
    JDateChooser dcdob;
    JComboBox year; 
     JComboBox Genderr;
     
   //   JLabel lblstudId;
    
    JButton add, back;
    
    AddStudent()
 {
        getContentPane().setBackground(Color.PINK);
        setLayout(null);
        
        JLabel heading = new JLabel("ADD STUDENTS DETAILS");
        heading.setBounds(320, 30, 500, 50);
        heading.setFont(new Font("SAN_SERIF", Font.BOLD, 25));
        add(heading);
        
        JLabel labelname = new JLabel("Name");
        labelname.setBounds(50, 150, 150, 30);
        labelname.setFont(new Font("serif", Font.PLAIN, 20));
        add(labelname);
        
        tfname = new JTextField();
        tfname.setBounds(200, 150, 150, 30);
        add(tfname);
        
        JLabel labelfname = new JLabel("Father's Name");
        labelfname.setBounds(400, 150, 150, 30);
        labelfname.setFont(new Font("serif", Font.PLAIN, 20));
        add(labelfname);
        
        tffname = new JTextField();
        tffname.setBounds(600, 150, 150, 30);
        add(tffname);
        
        JLabel labeldob = new JLabel("Date of Birth");
        labeldob.setBounds(50, 200, 150, 30);
        labeldob.setFont(new Font("serif", Font.PLAIN, 20));
        add(labeldob);
        
        dcdob = new JDateChooser();
        dcdob.setBounds(200, 200, 150, 30);
        add(dcdob);
        
        JLabel labelfoccupation = new JLabel("Fathers Occupation");
        labelfoccupation.setBounds(400, 200, 150, 30);
        labelfoccupation.setFont(new Font("serif", Font.PLAIN, 20));
        add(labelfoccupation);
        
         tfoccupation = new JTextField();
         tfoccupation.setBounds(600, 200, 150, 30);
        add( tfoccupation);
        
        JLabel labeladdress = new JLabel("Address");
        labeladdress.setBounds(50, 250, 150, 30);
        labeladdress.setFont(new Font("serif", Font.PLAIN, 20));
        add(labeladdress);
        
        tfaddress = new JTextField();
        tfaddress.setBounds(200, 250, 150, 30);
        add(tfaddress);
        
        JLabel labelphone = new JLabel("Phone No.");
        labelphone.setBounds(400, 250, 150, 30);
        labelphone.setFont(new Font("serif", Font.PLAIN, 20));
        add(labelphone);
        
        tfphone = new JTextField();
        tfphone.setBounds(600, 250, 150, 30);
        add(tfphone);
        
        JLabel labelemail = new JLabel("Email");
        labelemail.setBounds(50, 300, 150, 30);
        labelemail.setFont(new Font("serif", Font.PLAIN, 20));
        add( labelemail);
        
        tfemail = new JTextField();
        tfemail.setBounds(200, 300, 150, 30);
        add(tfemail);
        
        JLabel labeleyear = new JLabel("Year of addmission");
        labeleyear.setBounds(400, 300, 150, 30);
        labeleyear.setFont(new Font("serif", Font.PLAIN, 20));
        add(labeleyear);
        
        String yearss[] = {"Select year", "First year", "Second year", "Third Year"};
        year = new JComboBox(yearss);
        year.setBackground(Color.WHITE);
        year.setBounds(600, 300, 150, 30);
        add(year);
        
        JLabel labelgender = new JLabel("Gender");
        labelgender.setBounds(50, 350, 150, 30);
        labelgender.setFont(new Font("serif", Font.PLAIN, 20));
        add(labelgender);
        
        String Genders [] = {"Male", "Female"};
        Genderr = new JComboBox(Genders);
        Genderr.setBackground(Color.WHITE);
        Genderr.setBounds(200, 350, 150, 30);
        add(Genderr);
        
        JLabel labelaadhar = new JLabel("Aadhar Number");
        labelaadhar.setBounds(400, 350, 150, 30);
        labelaadhar.setFont(new Font("serif", Font.PLAIN, 20));
        add(labelaadhar);
        
          tfaadhar= new JTextField();
        tfaadhar.setBounds(600, 350, 150, 30);
        add(tfaadhar);
        
       
        
       /* JLabel lblstudId = new JLabel("Student id");
        lblstudId.setBounds(50, 400, 150, 30);
        lblstudId.setFont(new Font("serif", Font.PLAIN, 20));
        add(lblstudId);
        
        lblstudId = new JLabel(" "+ number);
        lblstudId.setBounds(200, 400, 150, 30);
        lblstudId.setFont(new Font("serif", Font.PLAIN, 20));
       add(lblstudId); */
       
       JLabel labeldepartment = new JLabel("Department");
        labeldepartment.setBounds(50, 400, 150, 30);
       labeldepartment.setFont(new Font("serif", Font.PLAIN, 20));
        add(labeldepartment);
        
        String depts[] = { "Select Dept..","CSE", "IT","AI","DATA SCINCE","E&TC"};
        Department = new JComboBox(depts);
        Department.setBackground(Color.WHITE);
        Department.setBounds(200, 400, 150, 30);
        add(Department);
        
        JLabel labelenrollment = new JLabel("Enrollment Number");
        labelenrollment.setBounds(400, 400, 150, 30);
        labelenrollment.setFont(new Font("serif", Font.PLAIN, 20));
        add(labelenrollment);
        
          tfenrollment= new JTextField();
        tfenrollment.setBounds(600, 400, 150, 30);
        add(tfenrollment);
      
       
        
        add = new JButton("Add Details");
        add.setBounds(250, 550, 150, 40);
        add.addActionListener(this);
        add.setBackground(Color.BLACK);
        add.setForeground(Color.WHITE);
        add(add);
        
        back = new JButton("Back");
        back.setBounds(450, 550, 150, 40);
        back.addActionListener(this);
        back.setBackground(Color.BLACK);
        back.setForeground(Color.WHITE);
        add(back);
        
        setSize(900, 700);
        setLocation(300, 50);
        setVisible(true);
        
    }
    
    public void actionPerformed(ActionEvent ae) 
{
       if (ae.getSource() == add) {
           String name = tfname.getText();
           String fname = tffname.getText();
           String dob = ((JTextField) dcdob.getDateEditor().getUiComponent()).getText();
           String foccupation = tfoccupation.getText();
           String address = tfaddress.getText();
           String phone = tfphone.getText();
           String email = tfemail.getText();
           String years = (String) year.getSelectedItem();
           String gender = (String) Genderr.getSelectedItem();
           String adhar = tfaadhar.getText();
            String dept = (String)  Department.getSelectedItem();
           String enrollment = tfenrollment.getText();
         // String studentid = lblstudId.getText();
           
           try
      {
               Conn conn = new Conn();
               String query = "insert into studds values('"+name+"', '"+fname+"', '"+dob+"', '"+foccupation+"', '"+address+"', '"+phone+"', '"+email+"', '"+years+"', '"+gender+"', '"+adhar+"','"+dept+"','"+enrollment+"')";
               conn.s.executeUpdate(query);
               JOptionPane.showMessageDialog(null, "Details added successfully");
               setVisible(false);
               new Home();
           }
      catch(Exception e)
           {
               e.printStackTrace();
           }
           
       } 
     else 
      {
           setVisible(false);
           new Home();
       }
    }
    
    public static void main(String[] args) 
   {
        new AddStudent();
    }       
}
