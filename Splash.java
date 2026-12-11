
package studentmanagement;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class Splash extends JFrame implements ActionListener
{
    Splash()
    {
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        JLabel heading = new JLabel("COLLAGE STUDENT MANAGMENT SYSTEM....");
        heading.setBounds(80, 30, 1000, 50);
        heading.setFont(new Font("serif", Font.PLAIN, 40));
        heading.setForeground(Color.BLACK);
        add(heading);
        
        ImageIcon il = new ImageIcon(ClassLoader.getSystemResource("icons/front.jpg"));
        Image i2 = il.getImage().getScaledInstance(1100, 700, Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(50, 100, 1050, 500);
        add(image);
        
       /* JButton clickhere = new JButton("CLICK HERE TO CONTINUE");
clickhere.setBounds(300, 300, 500, 250);
clickhere.setFont(new Font("Calibri",Font.BOLD,40));
clickhere.setForeground(Color.black);
clickhere.setContentAreaFilled(false); // Set content area to be transparent
clickhere.setBorderPainted(false); // Remove button border
clickhere.addActionListener(this);
image.add(clickhere);*/
       
       
        JButton clickhere = new JButton("CLICK HERE TO CONTINUE");
        clickhere.setBounds(400, 400, 300, 70);
        clickhere.setBackground(Color.BLACK);
        clickhere.setForeground(Color.WHITE);
        clickhere.addActionListener(this);
        image.add(clickhere);
        
       
        setSize(1170, 650);
        setLocation(200, 50);
        setVisible(true);
        
 
    }
    
    public void actionPerformed(ActionEvent ae)
    {
        setVisible(false);
        new Login();
    }
        
    public static void main(String args[])
    {
      new Splash();
    
    }
}
