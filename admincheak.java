import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
class admincheak extends JPanel 
{
	  JList l1;
	 JButton b2;
	 JLabel ui,tx1,tx2,tx3,tx4,tx5,tx6,tx7,tx8,ta;
	 Font f1 =new Font("Comic Sans MS",Font.BOLD,20);
	 Font f2 =new Font("Algerian",Font.BOLD,30);
	 Color c6=new Color (177,14,173);
admincheak()
{
	
	setLayout(null);
	//Icon ib1=new ImageIcon("back.PNG");
	Icon ib2=new ImageIcon("button.PNG");
	setFont(f1);
ui =new JLabel ("ID:  ");
ui.setSize(250,40);
ui.setFont(f1);
ui.setLocation(70,150);
add(ui);
	
JLabel sn =new JLabel ("STUDENT NAME:");
sn.setSize(250,40);
sn.setFont(f1);
sn.setLocation(70,200);
add(sn);
		
JLabel sr =new JLabel("COLLEGE NAME:");
sr.setSize(250,40);
sr.setFont(f1);
sr.setLocation(70,330);
add(sr); 

JLabel ei =new JLabel ("EMAIL ID:");
ei.setSize(200,40);
ei.setFont(f1);
ei.setLocation(550,200);
add(ei);

JLabel mn =new JLabel ("MOBILE NO:");
mn.setSize(250,40);
mn.setFont(f1);
mn.setLocation(550,330);
add(mn);

JLabel ad =new JLabel ("ADDRESS:");
ad.setSize(250,30);
ad.setFont(f1);
ad.setLocation(70,440);
add(ad);

tx1=new JLabel("");
tx1.setSize(300,40);
tx1.setOpaque(false);
tx1.setFont(f1);
tx1.setLocation(80,250);
add(tx1);


tx3 =new JLabel("");
tx3.setSize(400,40);
tx3.setOpaque(false);
tx3.setFont(f1);
tx3.setLocation(80,380);
add(tx3);

tx4 =new JLabel("");
tx4.setSize(320,40);
tx4.setFont(f1);
tx4.setOpaque(false);
tx4.setLocation(560,250);
add(tx4);

tx5 =new JLabel("");
tx5.setSize(320,40);
tx5.setFont(f1);
tx5.setOpaque(false);
tx5.setLocation(560,380);
add(tx5);

tx6 =new JLabel("");
tx6.setSize(200,40);
tx6.setFont(f1);
tx6.setOpaque(false);
tx6.setLocation(700,570);
add(tx6);

tx7 =new JLabel("");
tx7.setSize(250,50);
tx7.setFont(f1);
tx7.setOpaque(false);
tx7.setLocation(80,620);;
add(tx7);

tx8 =new JLabel("");
tx8.setBounds(220,700,110,50);
tx8.setFont(f1);
tx8.setOpaque(false);
add(tx8);

ta =new JLabel("");
ta.setSize(800,80);
ta.setOpaque(false);
ta.setFont(f1);
ta.setLocation(80,480);
add(ta);

JLabel db =new JLabel ("BIRTH DATE:");
db.setSize(150,30);
db.setFont(f1);
db.setLocation(70,570);
add(db);

JLabel cs =new JLabel ("USERNAME");
cs.setSize(150,30);
cs.setFont(f1);
cs.setLocation(550,570);
add(cs);


JLabel cst =new JLabel ("CATAGORY:");
cst.setSize(150,30);
cst.setFont(f1);
cst.setLocation(70,710);
add(cst);


SwingConstants sc=new SwingConstants(){};
b2 =new JButton("OK",ib2);
b2.setFont(f1);
b2.setHorizontalTextPosition(sc.CENTER);
b2.setForeground(Color.black);
b2.setOpaque(false);
b2.setContentAreaFilled(false);
b2.setBorderPainted(false);
b2.setSize(250,95);
b2.setLocation(1500,830);
add(b2);

}
ImageIcon i=new ImageIcon("black.PNG");
ImageIcon i2=new ImageIcon("manage1.PNG");
public void paintComponent (Graphics g)
{
	Image im=i.getImage();
	Image im2=i2.getImage();
	Font f1 =new Font("Bauhaus93",Font.BOLD,20);
	 //Font f2 =new Font("Algerian",Font.BOLD,30);
	Font f2=new Font("Times New Roman",Font.BOLD,40);   
    g.drawImage(im,0,0,this);
    g.drawImage(im2,1200,200,this);
	g.setFont(f2);
	g.setColor(Color.black);
	Color c5=new Color (0,0,149);
	g.setColor(c5);
	g.setFont(f2);
	g.drawString(" USER DETAILS FOR VARIFICATION ",400,80);
	
}
}