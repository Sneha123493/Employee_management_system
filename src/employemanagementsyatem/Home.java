package employemanagementsyatem;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Home extends JFrame implements ActionListener{
    
    JButton view, add, update, delete;
    
    Home() {
        setLayout(null);
        
         ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/home.jpg"));
//          scaling of an image
          Image i2 = i1.getImage().getScaledInstance(1200, 630, Image.SCALE_DEFAULT);
//          convert back to image icon because i wnnt to pass the image inside the jlabel
          ImageIcon i3 = new ImageIcon(i2);
          JLabel image = new JLabel(i3);
          image.setBounds(0, 0, 1120, 630);
          add(image);
          
          JLabel heading = new JLabel("Employee Management System");
          heading.setBounds(620, 20, 400, 40);
          heading.setFont(new Font("serif", Font.BOLD, 25));
          image.add(heading);
          
           add = new JButton("Add Employee");
          add.setBounds(650, 80, 150, 40);
          add.addActionListener(this);
          image.add(add);
          
            view = new JButton("View Employees");
          view.setBounds(820, 80, 150, 40);
           view.addActionListener(this);
          image.add(view);
          
             update = new JButton("Update Employee");
          update.setBounds(650, 140, 150, 40);
           update.addActionListener(this);
          image.add(update);
          
           delete = new JButton("Delete Employee");
          delete.setBounds(820, 140, 150, 40);
           delete.addActionListener(this);
          image.add(delete);
          
          setSize(1120, 650);
          setLocation(250, 100);
          setVisible(true);
    }
    
  @Override
public void actionPerformed(ActionEvent e) {

    if (e.getSource() == add) {
        setVisible(false);
        new AddEmployee();

    } else if (e.getSource() == view) {
        // new ViewEmployee();
        setVisible(false);
        new ViewEmployee();
        
    } else if (e.getSource() == update) {
        // new UpdateEmployee();
        setVisible(false);
        new ViewEmployee();
    } else if (e.getSource() == delete) {
        // new DeleteEmployee();
        setVisible(false);
        new RemoveEmployee();
        
    }
}

    
public static void main(String args[]) {
    new Home();
}

//    @Override
//    public void actionPerformed(ActionEvent e) {
//        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
//    }


    
}


