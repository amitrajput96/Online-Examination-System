import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;
class Main extends JPanel 
{
	JButton b1,b2,b3;
	Main()
	{
		setLayout(null);
		Font f1=new Font("Cambria",Font.BOLD,28);
	   setFont(f1);
		SwingConstants sc=new SwingConstants(){};
        ImageIcon i= new ImageIcon("m17.png");
		
         b1=new JButton("ADMIN",i); 
         b1.setBounds(400,260,300,90);
		 b1.setFont(f1);
         b1.setHorizontalTextPosition(sc.CENTER);
         b1.setForeground(Color.white);
         b1.setOpaque(false);
         b1.setContentAreaFilled(false);
         b1.setBorderPainted(false);
         add(b1);
		 
		 ImageIcon i2= new ImageIcon("m17.png"); 
         b2=new JButton("USER",i2); 
         b2.setBounds(400,330,300,90);
		 b2.setFont(f1);
         b2.setHorizontalTextPosition(sc.CENTER);
         b2.setForeground(Color.white);
         b2.setOpaque(false);
         b2.setContentAreaFilled(false);
         b2.setBorderPainted(false);
         add(b2);
		 
		 ImageIcon i3= new ImageIcon("m17.png"); 
         b3=new JButton("Exit",i3); 
         b3.setBounds(50,580,200,80);
		 b3.setFont(f1);
         b3.setHorizontalTextPosition(sc.CENTER);
         b3.setForeground(Color.white);
         b3.setOpaque(false);
         b3.setContentAreaFilled(false);
         b3.setBorderPainted(false);
         add(b3);
		
}
public void paintComponent(Graphics g)
    {
	ImageIcon m=new ImageIcon("lg.jpg");
	Image i=m.getImage();
	g.drawImage(i,0,0,this);
	
	ImageIcon m2=new ImageIcon("am.png");
	Image i2=m2.getImage();
	g.drawImage(i2,495,120,this);
	
    }
}
