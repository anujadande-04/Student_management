
package studentmanagement;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class UpdateStudent extends JFrame implements ActionListener
{
    JTextField tfname, tffname, tfphone, tfaadhar, tfemail, tfoccupation, tfaddress,tfenrollment,year,Genderr,Department;
   
    JButton add, back;
    String enrollment;
    
    UpdateStudent(String enrollment)
 {
        this.enrollment = enrollment;
        getContentPane().setBackground(Color.PINK);
        setLayout(null);
        
        JLabel heading = new JLabel("Update Student Detail");
        heading.setBounds(320, 30, 500, 50);
        heading.setFont(new Font("SAN_SERIF", Font.BOLD, 25));
        add(heading);
        
        JLabel labelname = new JLabel("Name");
        labelname.setBounds(50, 150, 150, 30);
        labelname.setFont(new Font("serif", Font.PLAIN, 20));
        add(labelname);
        
        JLabel lblname = new JLabel();
        lblname.setBounds(200, 150, 150, 30);
        add(lblname);
        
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
        
        JLabel lbldob = new JLabel();
        lbldob.setBounds(200, 200, 150, 30);
        add(lbldob);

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
        
        JLabel labelphone = new JLabel("Phone");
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
        
        JLabel labeleyear = new JLabel("Year of Addmission");
        labeleyear.setBounds(400, 300, 150, 30);
        labeleyear.setFont(new Font("serif", Font.PLAIN, 20));
        add(labeleyear);
        
        year = new JTextField();
        year.setBounds(600, 300, 150, 30);
        add(year);
        
        JLabel labelgender = new JLabel("Gender");
        labelgender.setBounds(50, 400, 150, 30);
        labelgender.setFont(new Font("serif", Font.PLAIN, 20));
        add(labelgender);
        
        Genderr = new JTextField();
        Genderr.setBounds(200, 400, 150, 30);
        add(Genderr);
        
        JLabel labelaadhar = new JLabel("Aadhar Number");
        labelaadhar.setBounds(400, 350, 150, 30);
        labelaadhar.setFont(new Font("serif", Font.PLAIN, 20));
        add(labelaadhar);
        
         tfaadhar= new JTextField();
        tfaadhar.setBounds(600, 350, 150, 30);
        add(tfaadhar);
        
        
        JLabel labeldepartment = new JLabel("Department");
        labeldepartment.setBounds(50, 350, 150, 30);
        labeldepartment.setFont(new Font("serif", Font.PLAIN, 20));
        add(labeldepartment);
        
        Department = new JTextField();
       Department.setBounds(200, 350, 150, 30);
        add(Department);
         
        JLabel labelenrollment = new JLabel("Enrollment Number");
        labelenrollment.setBounds(400, 400, 150, 30);
        labelenrollment.setFont(new Font("serif", Font.PLAIN, 20));
        add(labelenrollment);
        
             JLabel lblenroll= new JLabel();
          lblenroll.setBounds(600, 400, 150, 30);
          add(lblenroll);
        
        try {
            Conn c = new Conn();
            String query = "select * from studds where enrollment = '"+enrollment+"'";
            ResultSet rs = c.s.executeQuery(query);
            while(rs.next()) 
             {
                lblname.setText(rs.getString("name"));
                lblenroll.setText(rs.getString("enrollment"));
                tffname.setText(rs.getString("fname"));
                
                lbldob.setText(rs.getString("dob"));
                
                tfaddress.setText(rs.getString("address"));
                tfoccupation.setText(rs.getString("foccupation"));
                tfphone.setText(rs.getString("phone"));
                tfemail.setText(rs.getString("email"));
                year.setText(rs.getString("years"));
                tfaadhar.setText(rs.getString("adhar"));
                //tfenrollment.setText(rs.getString("enrollment"));
                Genderr .setText(rs.getString("gender"));
                Department.setText(rs.getString("dept"));
            }
            
        }catch (Exception e) {
            e.printStackTrace();
        }
        
        add = new JButton("Update Details");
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
       if (ae.getSource() == add)
       {
           String fname = tffname.getText();
           String foccupation = tfoccupation.getText();
           String address = tfaddress.getText();
           String phone = tfphone.getText();
           String email = tfemail.getText();
           String years = year.getText();
           String gender =  Genderr.getText();
           String dept = Department.getText();
           try{
               Conn conn = new Conn();
               String query = "update studds set fname = '"+fname+"',foccupation= '"+foccupation+"', address = '"+address+"', phone = '"+phone+"', email = '"+email+"', years = '"+years+"', gender = '"+gender+"' where enrollment = '"+enrollment+"'";
               conn.s.executeUpdate(query);
               JOptionPane.showMessageDialog(null, "Details updated successfully");
               setVisible(false);
               new Home();
           }catch(Exception e) {
               e.printStackTrace();
           }
           
       } else {
           setVisible(false);
           new Home();
       }
    }
    
    public static void main(String[] args) {
        new UpdateStudent("");
    }
}
