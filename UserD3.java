import javax.swing.*;
import java.awt.*;
import java.sql.*;
class UserD3 extends JPanel
{
    JTextField tx1,tx2,tx3,tx4,tx5,tx6,tx7,tx8,tx9;
	JButton b1,b2,b3;
	JLabel l,l1,l2,l3,l4,l5,l6,l7,l8,l9,l10,l11,l13;
    JRadioButton cb1,cb2,cb3;
	Choice ch1,ch2,ch3;
	
	UserD3()
    {
    setLayout(null);
    Font f3=new Font("Britannic Bold",Font.BOLD,30);
	setFont(f3);
	
	Font f2=new Font("Cambria",Font.BOLD,19);
	setFont(f2);
	
	Color c=new Color(55,73,102);
	l=new JLabel("USER DETAILS");
    l.setBounds(400,5,230,40);
	l.setFont(f3);
	l.setForeground(Color.red);
	add(l);
	
	l10=new JLabel("REG NO.");
    l10.setBounds(200,70,100,32);
	l10.setFont(f2); 
	l10.setForeground(Color.white);
	add(l10);
	
	l13=new JLabel();
    l13.setBounds(350,70,100,32);
	l13.setFont(f3);
	l13.setForeground(Color.red);
	add(l13);
	
	l11=new JLabel("REG DATE:");
    l11.setBounds(600,70,100,32);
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
    l2.setBounds(580,110,130,32);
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
    l7.setBounds(250,350,100,32);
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
    l8.setBounds(250,410,100,32);
	l8.setFont(f2);
	l8.setForeground(Color.white);
	add(l8);
	
	ch1 =new Choice();
	ch1.add("Date");ch1.add("1");ch1.add("2");ch1.add("3");ch1.add("4");ch1.add("5");ch1.add("6");ch1.add("7");ch1.add("8");ch1.add("9");ch1.add("10");ch1.add("11");ch1.add("12");ch1.add("13");ch1.add("14");ch1.add("15");ch1.add("16");ch1.add("17");ch1.add("18");ch1.add("19");ch1.add("20");ch1.add("21");ch1.add("22");ch1.add("23");ch1.add("24");
	ch1.add("25");ch1.add("26");ch1.add("27");ch1.add("28");ch1.add("29");ch1.add("30");ch1.add("31");
	ch1.setBounds(360,410,90,29);
	ch1.setForeground(Color.white);
	ch1.setBackground(c);
	add(ch1);
	
	 ch2=new Choice();
	 ch2.add("Months");ch2.add("1");ch2.add("2");ch2.add("3");ch2.add("4");ch2.add("5");ch2.add("6");ch2.add("7");ch2.add("8");ch2.add("9");ch2.add("10");ch2.add("11");ch2.add("12");
	 ch2.setBounds(460,410,80,29);
	 ch2.setBackground(c);
	 ch2.setForeground(Color.white);
	 add(ch2);
	
	ch3 =new Choice();
	ch3.add("Year");ch3.add("2000");ch3.add("2001");ch3.add("2002");ch3.add("2003");;ch3.add("2004");;ch3.add("2005");ch3.add("2006");ch3.add("2007");ch3.add("2008");ch3.add("2009");ch3.add("2010");;ch3.add("2011");;ch3.add("2012");
	ch3.setBounds(560,410,80,29);
	ch3.setForeground(Color.white);
	ch3.setBackground(c);
	add(ch3);
	
	l8=new JLabel("COLLEGE");
    l8.setBounds(250,470,100,32);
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
    l9.setBounds(250,530,100,32);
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
         b1=new JButton("SUBMIT",i); 
         b1.setBounds(840,550,150,70);
         b1.setHorizontalTextPosition(sc.CENTER);
         b1.setForeground(Color.black);
         b1.setOpaque(false);
		 b1.setFont(f2);
         b1.setContentAreaFilled(false);
         b1.setBorderPainted(false);
         add(b1);
		 
         ImageIcon i2= new ImageIcon("m111.png");
         b2=new JButton("BACK",i2); 
         b2.setBounds(10,557,400,100);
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
	ImageIcon m1=new ImageIcon("id.png");
	Image i2=m1.getImage();
	g.drawImage(i2,750,170,this);	
}
}