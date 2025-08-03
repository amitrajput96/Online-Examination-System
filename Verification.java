import	 java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;
class Verification extends JPanel 
{
	JButton b1,b2,b3,b4;
	JLabel l1,l2;
	Choice ch1;
	
	Verification() 
	{
	setLayout(null);
	Color c=new Color(55,73,102);
		Font f1=new Font("Arial",Font.BOLD,21);
	    setFont(f1);
		
	    Font f2=new Font("Britannic Bold",Font.BOLD,31);
	    setFont(f2);
		
	    l2=new JLabel(" Verification");
	    l2.setForeground(Color.red);
        l2.setBounds(450,20,200,90);
	    l2.setFont(f2);
	    add(l2);
		
	  ch1=new Choice();
	  ch1.setBounds(350,230,300,70);
	  ch1.setForeground(Color.black);
	  ch1.setFont(f1);
	  add(ch1);
	  
       l1=new JLabel("User Verification");
	   l1.setForeground(Color.white);
	   l1.setFont(f1);
       l1.setBounds(100,200,200,100);
      add(l1);	 
	  
	     SwingConstants sc=new SwingConstants(){};
         ImageIcon i= new ImageIcon("m111.png");
         b1=new JButton("Search",i); 
         b1.setBounds(680,200,150,90);
         b1.setHorizontalTextPosition(sc.CENTER);
         b1.setForeground(Color.black);
         b1.setOpaque(false);
		 b1.setFont(f1);
         b1.setContentAreaFilled(false);
         b1.setBorderPainted(false);
         add(b1);
		 
		 ImageIcon i2= new ImageIcon("m111.png");
         b2=new JButton("BACK",i2); 
         b2.setBounds(50,580,200,80);
         b2.setHorizontalTextPosition(sc.CENTER);
         b2.setForeground(Color.black);
         b2.setOpaque(false);
		 b2.setFont(f1);
         b2.setContentAreaFilled(false);
         b2.setBorderPainted(false);
         add(b2);
		 
	     ImageIcon i3= new ImageIcon("m111.png");
         b3=new JButton("Delete",i3); 
         b3.setBounds(350,300,150,100);
         b3.setHorizontalTextPosition(sc.CENTER);
         b3.setForeground(Color.black);
         b3.setOpaque(false);
		 b3.setFont(f1);
         b3.setContentAreaFilled(false);
         b3.setBorderPainted(false);
         add(b3);
		 
		 ImageIcon i4= new ImageIcon("m111.png");
         b4=new JButton("Verifiy",i3); 
         b4.setBounds(520,300,150,100);
         b4.setHorizontalTextPosition(sc.CENTER);
         b4.setForeground(Color.black);
         b4.setOpaque(false);
		 b4.setFont(f1);
         b4.setContentAreaFilled(false);
         b4.setBorderPainted(false);
         add(b4);
	}
	
 public void paintComponent(Graphics g)
   {
	ImageIcon m=new ImageIcon("lg.jpg");
	Image i=m.getImage();
	g.drawImage(i,0,0,this);
	}
}