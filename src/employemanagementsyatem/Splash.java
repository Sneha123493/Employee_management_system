
package employemanagementsyatem;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

//        we have to impliment actionlistner here for click event
public class Splash extends JFrame implements ActionListener {
     
//    default constructor
    Splash() {
//        to get access of all - add components to the functions
          getContentPane().setBackground(Color.WHITE);
          
//          to set own layout
          setLayout(null);
          
//        for writting
          JLabel heading = new JLabel("EMPLOYEE MANAGEMENT SYSTEM");
          heading.setBounds(80, 30, 1200, 60);
          
//          to change the font
          heading.setFont(new Font("serif",Font.PLAIN, 60));
          heading.setForeground(Color.BLACK);
          add(heading);

//          to add thw image
          ImageIcon i1 = new ImageIcon(ClassLoader.getSystemResource("icons/front.jpg"));
//          scaling of an image
          Image i2 = i1.getImage().getScaledInstance(1100, 700, Image.SCALE_DEFAULT);
//          convert back to image icon because i wnnt to pass the image inside the jlabel
          ImageIcon i3 = new ImageIcon(i2);
          JLabel image = new JLabel(i3);
          image.setBounds(50, 100, 1050, 500);
          add(image);
          
          
//          add button
          JButton clickhere = new JButton("CLICK HERE TO CONTINUE");
          clickhere.setBounds(400, 400, 300, 70);
          clickhere.setBackground(Color.BLACK);
          clickhere.setForeground(Color.WHITE);
//          we have to add click event here.
          clickhere.addActionListener(this);
          image.add(clickhere);
          
//        set the size of the frame
          setSize(1170 , 650);
          
//          set location
          setLocation(200, 50);
          
//          to set visibility
          setVisible(true);
          
          ///to set infinite while loop
           while(true){
               heading.setVisible(false);
               
//               to stop the code of execution
               try {
                   Thread.sleep(600);
               } 
               catch(Exception e) {
                   
               }
               
               heading.setVisible(true);
               try {
                   Thread.sleep(600);
               } catch (Exception e){
                   
       }
    }
  }
//    interface containts unimplimented abstract method overrides here
//    method name , signature must be same always.
      public void actionPerformed(ActionEvent e) {
//       close the current class
        setVisible(false);
        new LoginPage();
    }
    
    public static void main(String args[]) {
        
        
//       object
        new Splash();
    }
}
