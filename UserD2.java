import javax.swing.*;
import java.awt.*;
import java.sql.*;
class UserD2 extends JPanel
{
    JTextField tx1,tx2,tx3,tx4,tx5,tx6,tx7,tx8,tx9;
	JButton b1,b2,b3;
	Checkbox cb1,cb2,cb3;
	JLabel l,l1,l2,l3,l4,l5,l6,l7,l8,l9,l10,l11,l12,l13;
	CheckboxGroup cbg1,cbg2;
	Choice ch1,ch2,ch3;
	
	UserD2()
    {
    setLayout(null);
    Font f3=new Font("Britannic Bold",Font.BOLD,23);
	setFont(f3);
	
	Font f2=new Font("Cambria",Font.BOLD,17);
	setFont(f2);
	
	Color c=new Color(55,73,102);
	l=new JLabel("USER DETAILS");
    l.setBounds(400,5,230,40);
	l.setFont(f3);
	l.setForeground(Color.RED);
	add(l);
	
	l13=new JLabel();
    l13.setBounds(350,70,100,32);
	l13.setFont(f3);
	l13.setForeground(Color.white);
	add(l13);
	
	l12=new JLabel();
	l12.setBounds(360,410,300,29);
	l12.setFont(f2);
	l12.setForeground(Color.white);
	add(l12);
	
	l10=new JLabel("REG NO.");
    l10.setBounds(200,70,100,32);
	l10.setFont(f2);
	l10.setForeground(Color.white);
	add(l10);
	
	l11=new JLabel("REG DATE:");
    l11.setBounds(500,70,100,32);
	l11.setFont(f2);
	l11.setForeground(Color.white);
	add(l11);
	
	l1=new JLabel("USERNAME");
    l1.setBounds(200,110,100,32);
	l1.setFont(f2);
	l1.setForeground(Color.white);
	add(l1);
	
	tx1=new JTextField(20);
	tx1.setBounds(360,110,200,29);
	tx1.setForeground(Color.white);
	tx1.setBackground(c);
	tx1.setFont(f2);
	add(tx1);
	
	l2=new JLabel("PASSWORD");
    l2.setBounds(600,110,100,32);
	l2.setFont(f2);
	l2.setForeground(Color.white);
	add(l2);
	
	tx2=new JTextField(20);
	tx2.setBounds(710,110,200,29);
	tx2.setForeground(Color.white);
	tx2.setBackground(c);
	tx2.setFont(f2);
	add(tx2);
	
	l4=new JLabel("NAME");
    l4.setBounds(200,170,100,32);
	l4.setFont(f2);
	l4.setForeground(Color.white);
	add(l4);
	
	tx3=new JTextField(20);
	tx3.setBounds(360,170,100,29);
	tx3.setForeground(Color.white);
	tx3.setBackground(c);
	tx3.setFont(f2);
	add(tx3);
	
	tx4=new JTextField(20);
	tx4.setBounds(500,170,110,29);
	tx4.setForeground(Color.white);
	tx4.setBackground(c);
	tx4.setFont(f2);
	add(tx4);
	
	l5=new JLabel("MOBILE NO.");
    l5.setBounds(200,230,100,32);
	l5.setFont(f2);
	l5.setForeground(Color.white);
	add(l5);
	
	tx5=new JTextField(20);
	tx5.setBounds(360,230,220,29);
	tx5.setForeground(Color.white);
	tx5.setBackground(c);
	tx5.setFont(f2);
	add(tx5);
	
	l6=new JLabel("GENDER");
    l6.setBounds(200,290,100,32);
	l6.setFont(f2);
	l6.setForeground(Color.white);
	add(l6);
	
	cbg1=new CheckboxGroup();
	cbg2=new CheckboxGroup();
	cb1=new Checkbox("MALE",true,cbg1);
	cb1.setBounds(360,290,80,29);
	cb1.setBackground(c);
	cb1.setForeground(Color.white);
	add(cb1);
	
	cb2=new Checkbox("FEMALE",true,cbg1);
	cb2.setBackground(c);
	cb2.setBounds(470,290,80,29);
	cb2.setForeground(Color.white);
	add(cb2);
	
	cb3=new Checkbox("OTHER",false,cbg1);
	cb3.setBounds(580,290,80,29);
	cb3.setForeground(Color.white);
	cb3.setBackground(c);
	add(cb3);
     
	 l7=new JLabel("E-MAIL");
    l7.setBounds(200,350,100,32);
	l7.setFont(f2);
	l7.setForeground(Color.white);
	add(l7);
	
	tx6=new JTextField(20);
	tx6.setBounds(360,350,220,29);
	tx6.setForeground(Color.white);
	tx6.setFont(f2);
	tx6.setBackground(c);
	add(tx6);
	
	l8=new JLabel("D.O.B");
    l8.setBounds(200,410,100,32);
	l8.setFont(f2);
	l8.setForeground(Color.white);
	add(l8);
	
	 l8=new JLabel("COLLEGE");
    l8.setBounds(200,470,100,32);
	l8.setFont(f2);
	l8.setForeground(Color.white);
	add(l8);
	
	tx7=new JTextField(20);
	tx7.setBounds(360,470,220,29);
	tx7.setForeground(Color.white);
	tx7.setBackground(c);
	tx7.setFont(f2);
	add(tx7); 
	
	l9=new JLabel("ADDRESS");
    l9.setBounds(200,530,100,32);
	l9.setFont(f2);
	l9.setForeground(Color.white);
	add(l9);
	
	tx8=new JTextField(20);
	tx8.setBounds(360,530,250,50);
	tx8.setForeground(Color.white);
	tx8.setFont(f2);
	tx8.setBackground(c);
	add(tx8);
	
        SwingConstants sc=new SwingConstants(){};
        ImageIcon i= new ImageIcon("m5.png");
         b1=new JButton("RESULT",i); 
         b1.setBounds(840,540,150,70);
         b1.setHorizontalTextPosition(sc.CENTER);
         b1.setForeground(Color.black);
         b1.setOpaque(false);
		 b1.setFont(f2);
         b1.setContentAreaFilled(false);
         b1.setBorderPainted(false);
         add(b1);
		 
        ImageIcon i2= new ImageIcon("m111.png");
         b2=new JButton("BACK",i2); 
         b2.setBounds(0,600,400,100);
         b2.setHorizontalTextPosition(sc.CENTER);
         b2.setForeground(Color.black);
         b2.setOpaque(false);
		 b2.setFont(f2);
         b2.setContentAreaFilled(false);
         b2.setBorderPainted(false);
         add(b2);
}
public void paintComponent(Graphics g)
 {
	ImageIcon m=new ImageIcon("lg.jpg");
	Image i=m.getImage();
	g.drawImage(i,0,0,this);
	
	ImageIcon m1=new ImageIcon("a1111.png");
	Image i2=m1.getImage();
	g.drawImage(i2,750,170,this);
 }
}