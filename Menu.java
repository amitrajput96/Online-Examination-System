import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;
class Menu extends JPanel //implements ActionListener
{
JButton b1,b2,b3,b4,b5,b6;
JLabel l1;

Menu()
{
	Font f1=new Font("Arial",Font.BOLD,15);
	 setFont(f1);	
	 Font f2=new Font("Britannic Bold",Font.BOLD,30);
	 setFont(f2);
	 
	 l1=new JLabel("ADMIN PANEL");
	 l1.setForeground(Color.red);
     l1.setBounds(450,10,200,90);
	 l1.setFont(f2);
	 add(l1);
	 
setLayout(null);
SwingConstants sc=new SwingConstants(){};
ImageIcon i= new ImageIcon("m5.png");
b1=new JButton("MANAGE",i); 
b1.setFont(f1);
b1.setBounds(240,200,200,90);
b1.setHorizontalTextPosition(sc.CENTER);
b1.setForeground(Color.black);
b1.setOpaque(false);
b1.setContentAreaFilled(false);
b1.setBorderPainted(false);
add(b1);

ImageIcon i2= new ImageIcon("m5.png"); 
b2=new JButton("RESULT",i2); 
b2.setFont(f1);
b2.setBounds(550,200,205,90);
b2.setHorizontalTextPosition(sc.CENTER);
b2.setForeground(Color.black);
b2.setOpaque(false);
b2.setContentAreaFilled(false);
b2.setBorderPainted(false);
add(b2);

ImageIcon i3= new ImageIcon("m5.png");
b3=new JButton("LOGOUT",i3); 
b3.setFont(f1);
b3.setBounds(885,200,197,90);
b3.setHorizontalTextPosition(sc.CENTER);
b3.setForeground(Color.black);
b3.setOpaque(false);
b3.setContentAreaFilled(false);
b3.setBorderPainted(false);
add(b3);

ImageIcon i4= new ImageIcon("m5.png");
b4=new JButton("USER",i4); 
b4.setFont(f1);
b4.setBounds(250,450,200,90);
b4.setHorizontalTextPosition(sc.CENTER);
b4.setForeground(Color.black);
b4.setOpaque(false);
b4.setContentAreaFilled(false);
b4.setBorderPainted(false);
add(b4);

ImageIcon i5= new ImageIcon("m6.png"); 
b5=new JButton("VEREFICATION",i5); 
b5.setFont(f1);
b5.setBounds(570,450,200,90);
b5.setHorizontalTextPosition(sc.CENTER);
b5.setForeground(Color.black);
b5.setOpaque(false);
b5.setContentAreaFilled(false);
b5.setBorderPainted(false);
add(b5);

ImageIcon i6= new ImageIcon("m6.png"); 
b6=new JButton("CHANGE PASS",i6); 
b6.setFont(f1);
b6.setBounds(900,450,200,90);
b6.setHorizontalTextPosition(sc.CENTER);
b6.setForeground(Color.black);
b6.setOpaque(false);
b6.setContentAreaFilled(false);
b6.setBorderPainted(false);
add(b6);
}


public void paintComponent(Graphics g)
{
	super.paintComponent(g);
	ImageIcon m=new ImageIcon("lg.jpg");
	Image i=m.getImage();
	g.drawImage(i,0,0,this);
	
	ImageIcon m1=new ImageIcon("pro.png");
	Image i1=m1.getImage();
	g.drawImage(i1,100,180,this);
	
	ImageIcon m2=new ImageIcon("pn.png");
	Image i2=m2.getImage();
	g.drawImage(i2,420,180,this);
	
	ImageIcon m3=new ImageIcon("logout.png");
	Image i3=m3.getImage();
	g.drawImage(i3,740,165,this);
	
	ImageIcon m4=new ImageIcon("User1.png");
	Image i4=m4.getImage();
	g.drawImage(i4,86,400,this);
	
    ImageIcon m5=new ImageIcon("verified.png");
	Image i5=m5.getImage();
	g.drawImage(i5,440,400,this);
	
    ImageIcon m6=new ImageIcon("u1.png");
	Image i6=m6.getImage();
	g.drawImage(i6,760,406,this);
}
}