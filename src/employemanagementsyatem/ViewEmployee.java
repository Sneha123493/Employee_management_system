package employemanagementsyatem;

import java.awt.*;
import javax.swing.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;
import java.awt.event.*;

public class ViewEmployee extends JFrame implements ActionListener{

    JTable table;
//    Dropdown with the help of choice
    Choice cemployeeId;
    JButton search, print, update, back;
    
    
    ViewEmployee() {

        getContentPane().setBackground(Color.WHITE);
        setLayout(null);
        
//        Display Label
        JLabel searchlbl = new JLabel("Search by Employee id");
        searchlbl.setBounds(20, 20, 150, 20);
        add(searchlbl);
        
        cemployeeId = new Choice();
        cemployeeId.setBounds(180, 20, 150, 20);
        add(cemployeeId);
//to add employee id into table
          try {
            Connectionjdbc c = new Connectionjdbc();
            ResultSet rs = c.s.executeQuery("select * from employee");
            
            while(rs.next()) {
                cemployeeId.add(rs.getString("empId"));          
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        table = new JTable();

        try {
            Connectionjdbc c = new Connectionjdbc();
            ResultSet rs = c.s.executeQuery("select * from employee");
            table.setModel(DbUtils.resultSetToTableModel(rs));

            while(rs.next()) {
                cemployeeId.add(rs.getString("empId"));
                
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        
        
        JScrollPane jsp = new JScrollPane(table);
        jsp.setBounds(0, 100, 900, 600);
        add(jsp);
      
        search = new JButton("Search");
        search.setBounds(20, 70, 80, 20);
        search.addActionListener(this);
        add(search);
        
        print = new JButton("Print");
        print.setBounds(120, 70, 80, 20);
        print.addActionListener(this);
        add(print);
        
        update = new JButton("Update");
        update.setBounds(220, 70, 80, 20);
        update.addActionListener(this);
        add(update);
        
        
        back = new JButton("Back");
        back.setBounds(320, 70, 80, 20);
        back.addActionListener(this);
        add(back);
        
        
        setSize(900, 700);
        setLocation(300, 100);
        setVisible(true);
    }
 
 @Override
    public void actionPerformed(ActionEvent e) {
        
        if(e.getSource() == search) {
//            write query here
         String query = "select * from employee where empId = '"+cemployeeId.getSelectedItem()+"'";
         try {
             Connectionjdbc c = new Connectionjdbc();
             ResultSet rs = c.s.executeQuery(query);
             table.setModel(DbUtils.resultSetToTableModel(rs));
         } catch(Exception ae) {
             ae.printStackTrace();
         }
         
        } else if(e.getSource() == print) {
            try{
               table.print();
            }catch(Exception ae) {
                ae.printStackTrace();
            }
            
        }else if(e.getSource() == update) {
            setVisible(false);
            new UpdateEmployee(cemployeeId.getSelectedItem());
        }else {
            setVisible(false);
            new Home();
        }
    }
    
    
    public static void main(String args[]) {
        new ViewEmployee();
    }

//    @Override
//    public void actionPerformed(ActionEvent e) {
//        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
//    }
}

