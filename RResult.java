import	 java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;
class RResult extends JPanel
{
	JButton b1,b2;
	JLabel l1,l2;
	Choice ch1;
    	
	RResult()
	{ 	
	    setLayout(null);
	    Color c=new Color(55,73,102);
		Font f1=new Font("Arial",Font.BOLD,21);
	    setFont(f1);
		
	    Font f2=new Font("Britannic Bold",Font.BOLD,31);
	    setFont(f2);

	    l2=new JLabel(" COURSE");
	    l2.setForeground(Color.red);
        l2.setBounds(450,20,200,90);
	    l2.setFont(f2);
	    add(l2);
		
       l1=new JLabel("Available Course :");
	   l1.setForeground(Color.white);
	   l1.setFont(f1);
       l1.setBounds(100,245,200,100);
       add(l1);	 
	   
	  ch1 =new Choice();
	  ch1.setBounds(300,280,200,200);
	  ch1.setForeground(Color.black);
	  ch1.setFont(f1);
	  add(ch1);
	  
	     SwingConstants sc=new SwingConstants(){};
         ImageIcon i= new ImageIcon("m17.png");
         b1=new JButton("Search",i); 
         b1.setBounds(590,250,150,90);
         b1.setHorizontalTextPosition(sc.CENTER);
         b1.setForeground(Color.white);
         b1.setOpaque(false);
		 b1.setFont(f1);
         b1.setContentAreaFilled(false);
         b1.setBorderPainted(false);
         add(b1);
		 
		 ImageIcon i2= new ImageIcon("m17.png");
         b2=new JButton("Back",i2); 
         b2.setBounds(50,580,200,80);
         b2.setHorizontalTextPosition(sc.CENTER);
         b2.setForeground(Color.white);
         b2.setOpaque(false);
		 b2.setFont(f1);
         b2.setContentAreaFilled(false);
         b2.setBorderPainted(false);
         add(b2);
	}
  public void paintComponent(Graphics g)
    {
	ImageIcon m=new ImageIcon("lg.jpg");
	Image i=m.getImage();
	g.drawImage(i,0,0,this);
	}
}