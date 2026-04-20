import java.lang.*;
import java.awt.Color;
import java.awt.Image;
import java.awt.Container;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class Payment extends JFrame {
    
          Container c;
          JLabel what, j, p1, p2, p3, p4, p5, p6, p7, p8, p9 ;
          Font f;
          JButton b1, b2, b3, b4, b5, b6, b7;
          ImageIcon img1, img2, img3, img4, img5, img6,img7;
          Cursor cursor;
          
    Payment(){
    
           c = this.getContentPane();
           c.setLayout(null);
           c.setBackground(Color.white);
           
        
              
           f = new Font("F", Font.CENTER_BASELINE , 15);  
                          
           what = new JLabel();
           what.setText("Please Select Payment Method");
           what.setBounds(250, 0, 250, 50);
           what.setFont(f);
           c.add(what);
           
           
           img1 = new ImageIcon(getClass().getResource("Image/card.png"));
           img2 = new ImageIcon(getClass().getResource("Image/roket.png"));
           img3 = new ImageIcon(getClass().getResource("Image/rsz_bkash.png"));
        
           
          
           cursor = new Cursor(Cursor.HAND_CURSOR);
           
            b1 = new JButton(img1);
            b1.setCursor(cursor);
            b1.setBounds(50, 70, 120, 120);
            c.add(b1);
            b1.setBackground(Color.white);
            
            b2 = new JButton(img2);
            b2.setCursor(cursor);
            b2.setBounds(350, 70, 120, 120);
            c.add(b2);
            b2.setBackground(Color.white);
            
            b3 = new JButton(img3);
            b3.setCursor(cursor);
            b3.setBounds(620, 70, 120, 120);
            c.add(b3);
            b3.setBackground(Color.white);
            

            
            b6 = new JButton();
            b6.setCursor(cursor);
            b6.setText("⮜Go back");
            b6.setBounds(25, 450, 100, 30);
            c.add(b6);
            b6.setBackground(Color.CYAN);
            
            b7 = new JButton();
            b7.setCursor(cursor);
            b7.setText("Log out");
            b7.setBounds(670, 5, 100, 30);
            c.add(b7);
            b7.setBackground(Color.cyan);
            
            p1 = new JLabel();
            p1.setText("Credit/Debit Card");
            p1.setFont(f);
            c.add(p1);
            p1.setBounds(50, 175 , 150, 50);
            
            p2 = new JLabel();
            p2.setText("Rocket");
            p2.setFont(f);
            c.add(p2);
            p2.setBounds(380, 175 , 200, 50);
               
           
            
            p5 = new JLabel();
            p5.setText("bKash");
            p5.setFont(f);
            c.add(p5);
            p5.setBounds(660, 175, 300, 50);
            
            
            
            img7 = new ImageIcon(getClass().getResource("Image/980x620Background2.png"));
               j = new JLabel(img7);
               j.setBounds(0, 0, 800, 620);
               c.add(j);
            
            
            b1.addActionListener(new ActionListener(){
                   
               @Override
               public void actionPerformed(ActionEvent e){
                   
                      dispose();
                         card frame = new card();
                         frame.setVisible(true);
                      
               }
               });
            
             b2.addActionListener(new ActionListener(){
                   
               @Override
               public void actionPerformed(ActionEvent e){
                   
                      dispose();
                       Roket frame = new Roket();
                       frame.setVisible(true);
                      
               }
               });
             
             b3.addActionListener(new ActionListener(){
                   
               @Override
               public void actionPerformed(ActionEvent e){
                   
                      dispose();
                     Bkash frame = new Bkash();
                     frame.setVisible(true);
                      
               }
               });
             
             
             
             
             b6.addActionListener(new ActionListener(){
                   
               @Override
               public void actionPerformed(ActionEvent e){
                   
                      dispose();
                     Frame frame = new Frame();
                     frame.setVisible(true);
                      
               }
               });
             
             b7.addActionListener(new ActionListener(){
                   
               @Override
               public void actionPerformed(ActionEvent e){
                   
                      dispose();
                     Frame frame = new Frame();
                     frame.setVisible(true);
                      
               }
               });
           
       this.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
       this.setBounds(250, 70, 800, 534);
       this.setTitle("Payment");
       this.setResizable(false);
    
    
    
    
    }
    
   public static void main(String args[]){
    
        Payment f = new Payment();
        f.setVisible(true);
    }
}
   