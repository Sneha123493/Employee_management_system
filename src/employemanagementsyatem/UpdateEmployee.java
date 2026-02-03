package employemanagementsyatem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class UpdateEmployee extends JFrame implements ActionListener{
// it generates random number
//    Random ran = new Random();
//    int number = ran.nextInt(999999);
    
    JTextField tfeducation, tffname, tfaddress, tfphone, tfaadhar, tfemail, tfsalary, tfdesignation;
    
     JLabel lbelemId;
     JButton add, back;
     String empId;
    
    UpdateEmployee(String empId) {
        this.empId = empId;
        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
        JLabel heading = new JLabel("Update Employee Detail");
        heading.setBounds(320, 30, 500, 50);
        heading.setFont(new Font("serif",Font.BOLD,25));
        add(heading);
        
//        Employee details:

        JLabel lbelname = new JLabel("Name:");
        lbelname.setBounds(50, 150, 150, 30);
        lbelname.setFont(new Font("serif", Font.PLAIN, 20));
        add(lbelname);
        
        
        JLabel lblname = new JLabel();
        lblname.setBounds(200, 150, 150, 30);
        add(lblname);
       
        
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
         JLabel lbldob = new JLabel();
         lbldob.setBounds(200, 200, 150, 30);
         add(lbldob);
                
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
        
        tfeducation = new JTextField();
//        tfeducation.setBackground(Color.WHITE);
        tfeducation.setBounds(600, 300, 150, 30);
        add(tfeducation);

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
        
        
        JLabel lblaadhar = new JLabel();
        lblaadhar.setBounds(600, 350, 150, 30);
        add(lblaadhar);
        
//        Employee ID:
        JLabel lbelemID = new JLabel("Employee ID:");
        lbelemID.setBounds(50, 400, 150, 30);
        lbelemID.setFont(new Font("serif", Font.PLAIN, 20));
        add(lbelemID);
        
        lbelemId = new JLabel("");
        lbelemId.setBounds(200, 400, 150, 30);
        lbelemId.setFont(new Font("serif", Font.PLAIN, 20));
        add(lbelemId);
        
        try {
         Connectionjdbc c = new Connectionjdbc();
         String query = "select * from employee where empId = '" +empId+"'";
         ResultSet rs = c.s.executeQuery(query);
         while(rs.next()) {
             lblname.setText(rs.getString("name"));
             tffname.setText(rs.getString("fname"));
             lbldob.setText(rs.getString("dob"));
             tfaddress.setText(rs.getString("address"));
             tfsalary.setText(rs.getString("salary"));
             tfphone.setText(rs.getString("phone"));
             tfemail.setText(rs.getString("email"));
             tfeducation.setText(rs.getString("education"));
             lblaadhar.setText(rs.getString("aadhar"));
             lbelemId.setText(rs.getString("empId"));
             tfdesignation.setText(rs.getString("designation"));
         }
         
        } catch(Exception e) {
            e.printStackTrace();
        }
        
        
        
        
        
//        Add button at bottom :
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
        setLocation(300 , 500);
        setVisible(true);
    }
    
        public void actionPerformed(ActionEvent ae) {
            if(ae.getSource() == add) {
//             these all values might updated
              String name = tffname.getText();
              String fname = tffname.getText();              
//              String dob = ((JTextField) dcdob.getDateEditor().getUiComponent()).getText();
              String salary = tfsalary.getText();
              String address = tfaddress.getText();
              String phone = tfphone.getText();
              String email = tfemail.getText();
              String education = tfeducation.getText();
              String designation = tfdesignation.getText();
//              String aadhar = tfaadhar.getText();
//              String empId = lbelemId.getText();
              
              
//add database here 
//we have to add it into try catch block because database is the outer data 
              try {
                  Connectionjdbc conn = new Connectionjdbc();
//                  write query here
                  String query = " update  employee set fname =  '"+fname+"',salary = '"+salary+"',address = '"+address+"',phone = '"+phone+"',email = '"+email+"',education ='"+education+"',designation = '"+designation+"' where empId = '"+empId+"'";
                  conn.s.executeUpdate(query);
                  JOptionPane.showMessageDialog(null, "Details updated successfully!");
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
        
        new UpdateEmployee("");
    }

//    @Override
//    public void actionPerformed(ActionEvent e) {
//        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
//    }
    
}
