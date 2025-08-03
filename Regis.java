import javax.swing.*;
import java.awt.*;
import java.sql.*;
class Regis extends JPanel
{
JTextField tx1,tx2,tx3,tx4,tx5,tx6,tx7,tx8;
	JButton b1,b2,b3;
   JRadioButton	cb1,cb2,cb3;
	JLabel l,l1,l2,l3,l4,l5,l6,l7,l8,l9;
	Choice ch1,ch2,ch3;
	
	Regis()
    {
    setLayout(null);
    Font f3=new Font("Britannic Bold",Font.BOLD,35);
	setFont(f3);
	
	Font f2=new Font("Cambria",Font.BOLD,17);
	setFont(f2);
	
	Color c=new Color(55,73,102);
	l=new JLabel("REGISTRATION FROM");
    l.setBounds(400,15,400,40);
	l.setFont(f3);
	l.setForeground(Color.red);
	add(l);
	
	l1=new JLabel("USERNAME");
    l1.setBounds(150,100,100,32);
	l1.setFont(f2);
	l1.setForeground(Color.white);
	add(l1);
	
	tx1=new JTextField(20);
	tx1.setBounds(360,100,200,29);
	tx1.setForeground(Color.white);
	tx1.setBackground(c);
	tx1.setFont(f2);
	add(tx1);
	
	l2=new JLabel("PASSWORD");
    l2.setBounds(600,100,100,32);
	l2.setFont(f2);
	l2.setForeground(Color.white);
	add(l2);
	
	tx2=new JTextField(20);
	tx2.setBounds(710,100,200,29);
	tx2.setForeground(Color.white);
	tx2.setBackground(c);
	tx2.setFont(f2);
	add(tx2);
	
	l4=new JLabel("NAME");
    l4.setBounds(150,160,100,32);
	l4.setFont(f2);
	l4.setForeground(Color.white);
	add(l4);
	
	tx3=new JTextField(20);
	tx3.setBounds(360,160,100,29);
	tx3.setForeground(Color.white);
	tx3.setBackground(c);
	tx3.setFont(f2);
	add(tx3);
	
	tx4=new JTextField(20);
	tx4.setBounds(500,160,110,29);
	tx4.setForeground(Color.white);
	tx4.setBackground(c);
	tx4.setFont(f2);
	add(tx4);
	
	l5=new JLabel("MOBILE NO.");
    l5.setBounds(150,220,100,32);
	l5.setFont(f2);
	l5.setForeground(Color.white);
	add(l5);
	
	tx5=new JTextField(20);
	tx5.setBounds(360,220,220,29);
	tx5.setForeground(Color.white);
	tx5.setBackground(c);
	tx5.setFont(f2);
	add(tx5);
	
	l6=new JLabel("GENDER");
    l6.setBounds(150,280,100,32);
	l6.setFont(f2);
	l6.setForeground(Color.white);
	add(l6);
	
	
	cb1=new JRadioButton("MALE",true);
	cb1.setBounds(360,280,80,29);
	cb1.setBackground(c);
	cb1.setForeground(Color.white);
	add(cb1);
	
	cb2=new JRadioButton("FEMALE",false);
	cb2.setBackground(c);
	cb2.setBounds(470,280,80,29);
	cb2.setForeground(Color.white);
	add(cb2);
	
	cb3=new JRadioButton("OTHER",false);
	cb3.setBounds(580,280,80,29);
	cb3.setForeground(Color.white);
	cb3.setBackground(c);
	add(cb3);
     
	 l7=new JLabel("E-MAIL");
    l7.setBounds(150,340,100,32);
	l7.setFont(f2);
	l7.setForeground(Color.white);
	add(l7);
	
	tx6=new JTextField(20);
	tx6.setBounds(360,340,220,29);
	tx6.setForeground(Color.white);
	tx6.setFont(f2);
	tx6.setBackground(c);
	add(tx6);
	
	l8=new JLabel("D.O.B");
    l8.setBounds(150,400,100,32);
	l8.setFont(f2);
	l8.setForeground(Color.white);
	add(l8);
	
	ch1 =new Choice();
	ch1.add("Months");ch1.add("JANURAY");ch1.add("FEBUARY");ch1.add("MARCH");ch1.add("APRIL");
	ch1.add("MAY");	ch1.add("JUN");	ch1.add("JULY");ch1.add("AUGUST");ch1.add("SEPTEMBER");ch1.add("OCTOBER");ch1.add("NOVEMBER");ch1.add("DECEMBER");
	ch1.setBounds(360,400,90,29);
	ch1.setForeground(Color.white);
	ch1.setBackground(c);
	add(ch1);
	
	 ch2 =new Choice();
	ch2.add("Day");ch2.add("1");ch2.add("2");ch2.add("3");ch2.add("4");ch2.add("5");ch2.add("6");ch2.add("7");ch2.add("8");ch2.add("9");ch2.add("10");ch2.add("11");ch2.add("12");ch2.add("13");ch2.add("14");ch2.add("15");ch2.add("16");ch2.add("17");ch2.add("18");ch2.add("19");ch2.add("20");
	ch2.setBounds(460,400,80,29);
	ch2.setBackground(c);
	ch2.setForeground(Color.white);
	add(ch2);
	
	ch3 =new Choice();
	ch3.add("year");ch3.add("2000");ch3.add("2001");ch3.add("2002");ch3.add("2003");;ch3.add("2004");;ch3.add("2005");;ch3.add("2006");
	ch3.setBounds(560,400,80,29);
	ch3.setForeground(Color.white);
	ch3.setBackground(c);
	add(ch3);
	
	 l8=new JLabel("COLLEGE");
    l8.setBounds(150,460,100,32);
	l8.setFont(f2);
	l8.setForeground(Color.white);
	add(l8);
	tx7=new JTextField(20);
	tx7.setBounds(360,460,220,29);
	tx7.setForeground(Color.white);
	tx7.setBackground(c);
	tx7.setFont(f2);
	add(tx7); 
	
	l9=new JLabel("ADDRESS");
    l9.setBounds(150,520,100,32);
	l9.setFont(f2);
	l9.setForeground(Color.white);
	add(l9);
	
	tx8=new JTextField(20);
	tx8.setBounds(360,520,250,43);
	tx8.setForeground(Color.white);
	tx8.setFont(f2);
	tx8.setBackground(c);
	add(tx8);
	
	// add(b2);
       SwingConstants sc=new SwingConstants(){};
        ImageIcon i= new ImageIcon("m5.png");
        b1=new JButton("SUBMIT",i); 
         b1.setBounds(690,610,200,60);
         b1.setHorizontalTextPosition(sc.CENTER);
         b1.setForeground(Color.black);
         b1.setOpaque(false);
		 b1.setFont(f2);
         b1.setContentAreaFilled(false);
         b1.setBorderPainted(false);
         add(b1);
		 
         ImageIcon i2= new ImageIcon("m111.png");
         b2=new JButton("RESET",i2); 
         b2.setBounds(920,600,200,70);
         b2.setHorizontalTextPosition(sc.CENTER);
         b2.setForeground(Color.black);
         b2.setOpaque(false);
		 b2.setFont(f2);
         b2.setContentAreaFilled(false);
         b2.setBorderPainted(false);
         add(b2);
		 
         ImageIcon i3= new ImageIcon("m111.png");
         b3=new JButton("BACK",i3); 
         b3.setBounds(10,610,200,70);
         b3.setHorizontalTextPosition(sc.CENTER);
         b3.setForeground(Color.black);
         b3.setOpaque(false);
		 b3.setFont(f2);
         b3.setContentAreaFilled(false);
         b3.setBorderPainted(false);
         add(b3);
}
public void paintComponent(Graphics g)
 {
		
	ImageIcon m=new ImageIcon("lg.jpg");
	Image i=m.getImage();
	g.drawImage(i,0,0,this);
	
	ImageIcon m1=new ImageIcon("REGI.png");
	Image i2=m1.getImage();
	g.drawImage(i2,670,150,this);	
	
   	
 }
}