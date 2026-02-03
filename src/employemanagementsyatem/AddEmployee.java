package employemanagementsyatem;

import javax.swing.*;
import java.awt.*;
import com.toedter.calendar.JDateChooser;
import java.util.*;
import java.awt.event.*;

public class AddEmployee extends JFrame implements ActionListener{
// it generates random number
    Random ran = new Random();
    int number = ran.nextInt(999999);
    
    JTextField tfname, tffname, tfaddress, tfphone, tfaadhar, tfemail, tfsalary, tfdesignation;
    JDateChooser dcdob;
    JComboBox cbeducation;
     JLabel lbelemId;
     JButton add, back;
    
    AddEmployee() {
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        JLabel heading = new JLabel("Add Employee Detail");
        heading.setBounds(320, 30, 500, 50);
        heading.setFont(new Font("serif",Font.BOLD,25));
        add(heading);
        
//        Employee details:

        JLabel lbelname = new JLabel("Name:");
        lbelname.setBounds(50, 150, 150, 30);
        lbelname.setFont(new Font("serif", Font.PLAIN, 20));
        add(lbelname);
        
        
        tfname = new JTextField();
        tfname.setBounds(200, 150, 150, 30);
        add(tfname);
        
        
        JLabel lbelfname = new JLabel("Father's Name:");
        lbelfname.setBounds(400, 150, 150, 30);
        lbelfname.setFont(new Font("serif", Font.PLAIN, 20));
        add(lbelfname);
        
        
        tffname = new JTextField();
        tffname.setBounds(600, 150, 150, 30);
        add(tffname);
        
        
         JLabel lbeldob = new JLabel("DOB:");
        lbeldob.setBounds(50, 200, 150, 30);
        lbeldob.setFont(new Font("serif", Font.PLAIN, 20));
        add(lbeldob);
        
//        create the object of jdate calendar:
         dcdob = new JDateChooser();
         dcdob.setBounds(200, 200, 150, 30);
         add(dcdob);
                
//         salary
        JLabel lbelsalary = new JLabel("Salary:");
        lbelsalary.setBounds(400, 200, 150, 30);
        lbelsalary.setFont(new Font("serif", Font.PLAIN, 20));
        add(lbelsalary);
        
        tfsalary = new JTextField();
        tfsalary.setBounds(600, 200, 150, 30);
        add(tfsalary);
        
//        Employee Address
        JLabel lbeladdress = new JLabel("Address:");
        lbeladdress.setBounds(50, 250, 150, 30);
        lbeladdress.setFont(new Font("serif", Font.PLAIN, 20));
        add(lbeladdress);
        
        tfaddress = new JTextField();
        tfaddress.setBounds(200, 250, 150, 30);
        add(tfaddress);

        
//        Employee Phone number:
        JLabel lbelphone = new JLabel("Phone:");
        lbelphone.setBounds(400, 250, 150, 30);
        lbelphone.setFont(new Font("serif", Font.PLAIN, 20));
        add(lbelphone);
        
        
        tfphone = new JTextField();
        tfphone.setBounds(600, 250, 150, 30);
        add(tfphone);
        
        
//        Empolyee Email:
        JLabel lbelemail = new JLabel("Email:");
        lbelemail.setBounds(50, 300, 150, 30);
        lbelemail.setFont(new Font("serif", Font.PLAIN, 20));
        add(lbelemail);
        
        
        tfemail = new JTextField();
        tfemail.setBounds(200, 300, 150, 30);
        add(tfemail);

//        Education
        JLabel lbeleducation = new JLabel("Highest Education:");
        lbeleducation.setBounds(400, 300, 150, 30);
        lbeleducation.setFont(new Font("serif", Font.PLAIN, 20));
        add(lbeleducation);
        
        String courses[] = {"BE", "ME", "MTech", "BCA", "BSC","B.COM", "MBA", "BA", "MA", "BBA", "BSC"};
        cbeducation = new JComboBox(courses);
        cbeducation.setBackground(Color.WHITE);
        cbeducation.setBounds(600, 300, 150, 30);
        add(cbeducation);

//        Employee Designation

        JLabel lbeldesignation = new JLabel("Designation:");
        lbeldesignation.setBounds(50, 350, 150, 30);
        lbeldesignation.setFont(new Font("serif", Font.PLAIN, 20));
        add(lbeldesignation);
        
        tfdesignation = new JTextField();
        tfdesignation.setBounds(200, 350, 150, 30);
        add(tfdesignation);

        
//        Employee Aadhar number:
        JLabel lbelaadhar = new JLabel("Aadhar Number:");
        lbelaadhar.setBounds(400, 350, 150, 30);
        lbelaadhar.setFont(new Font("serif", Font.PLAIN, 20));
        add(lbelaadhar);
        
        
        tfaadhar = new JTextField();
        tfaadhar.setBounds(600, 350, 150, 30);
        add(tfaadhar);
        
//        Employee ID:
        JLabel lbelemID = new JLabel("Employee ID:");
        lbelemID.setBounds(50, 400, 150, 30);
        lbelemID.setFont(new Font("serif", Font.PLAIN, 20));
        add(lbelemID);
        
        lbelemId = new JLabel("" + number);
        lbelemId.setBounds(200, 400, 150, 30);
        lbelemId.setFont(new Font("serif", Font.PLAIN, 20));
        add(lbelemId);
        
        
//        Add button at bottom :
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
        setLocation(300 , 500);
        setVisible(true);
    }
    
        public void actionPerformed(ActionEvent ae) {
            if(ae.getSource() == add) {
              String name = tfname.getText();
              String fname = tffname.getText();              
              String dob = ((JTextField) dcdob.getDateEditor().getUiComponent()).getText();
              String salary = tfsalary.getText();
              String address = tfaddress.getText();
              String phone = tfphone.getText();
              String email = tfemail.getText();
              String education = (String) cbeducation.getSelectedItem();
              String designation = tfdesignation.getText();
              String aadhar = tfaadhar.getText();
              String empId = lbelemId.getText();
              
              
//add database here 
//we have to add it into try catch block because database is the outer data 
              try {
                  Connectionjdbc conn = new Connectionjdbc();
//                  write query here
                  String query = " insert into employee values('"+name+"', '"+fname+"','"+dob+"','"+salary+"','"+address+"','"+phone+"','"+email+"','"+education+"','"+designation+"','"+aadhar+"','"+empId+"')";
                  conn.s.executeUpdate(query);
                  JOptionPane.showMessageDialog(null, "Details added successfully!");
                  setVisible(false);
                  new Home();
                  
              } catch(Exception e) {
                  e.printStackTrace();
              }

            } else {
                setVisible(false);
                new Home();
            }
        } 
    
    public static void main(String args[]) {
        
        new AddEmployee();
    }

//    @Override
//    public void actionPerformed(ActionEvent e) {
//        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
//    }
    
}
