package employemanagementsyatem;
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class LoginPage extends JFrame implements ActionListener {
    
//    set textfields global scope
    JTextField tfusername, tfpassword;
    
    LoginPage() {
        
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        
//        for inserting username , password, 
        JLabel lusername = new JLabel("Username:");
        lusername.setBounds(40, 20, 100, 30);
        add(lusername);
        
        
        tfusername = new JTextField();
        tfusername.setBounds(150, 20,150, 30);
        add(tfusername);
        
        JLabel lpassword = new JLabel("Password:");
        lpassword.setBounds(40, 70, 100, 30);
        add(lpassword);
        
        tfpassword = new JTextField();
        tfpassword.setBounds(150, 70, 150, 30);
        add(tfpassword);
        

//        add button
        JButton login =new JButton("LOGIN");
        login.setBounds(150, 140, 150, 30);
        login.setBackground(Color.BLACK);
        login.setForeground(Color.WHITE);
        login.addActionListener(this);
        add(login);
        
          
//          to add thw image
        ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/second.jpg"));
//        scaling of an image
        Image i2 = i1.getImage().getScaledInstance(200, 200,Image.SCALE_DEFAULT);
        ImageIcon i3 = new ImageIcon(i2);
        JLabel image = new JLabel(i3);
        image.setBounds(350, 0, 200, 200);
        add(image);

        setSize(600, 300);
        setLocation(450, 200);
        setVisible(true);
}
    
 public void actionPerformed(ActionEvent e) {
     try {
         String username = tfusername.getText();
         String password = tfpassword.getText();
         
        Connectionjdbc c = new Connectionjdbc();
        String query = "select * from login where username='" + username +
               "' and password='" + password + "'";

         
         ResultSet rs = c.s.executeQuery(query);
         if (rs.next()) {
             setVisible(false);
             new Home();
         } else {
             JOptionPane.showMessageDialog(null, "Invalid username or password");
             setVisible(false);
         }
         
     } catch(Exception ae) {
            ae.printStackTrace();
     }
 }

public static void main(String args[]) {
    
    new LoginPage();
    
}
}