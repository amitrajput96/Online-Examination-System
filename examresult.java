import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

class examresult extends JPanel
{
	JTextArea ta;
	JLabel course,Time,tq,aq,ca,wa,marks,totalmarks,percentage,un,ui;
	JButton b1,b2,b3;
	JRadioButton rb1,rb2,rb3,rb4;
	Icon ib1=new ImageIcon("button.PNG");
	Font f2=new Font("Times New Roman",Font.BOLD,25);
	Font f3=new Font("Times New Roman",Font.BOLD,20);
	
	examresult()
	{
		setLayout(null);
 SwingConstants sc=new SwingConstants(){};	
b1=new JButton("DISCARD",ib1);
b1.setFont(f3);
b1.setHorizontalTextPosition(sc.CENTER);
b1.setForeground(Color.black);
b1.setOpaque(false);
b1.setContentAreaFilled(false);
b1.setBorderPainted(false);
b1.setSize(200,90);
b1.setLocation(50,840);
add(b1);
b2 =new JButton("SAVE",ib1);
b2.setFont(f3);
b2.setHorizontalTextPosition(sc.CENTER);
b2.setForeground(Color.black);
b2.setOpaque(false);
b2.setContentAreaFilled(false);
b2.setBorderPainted(false);
b2.setSize(200,90);
b2.setLocation(1540,840);
add(b2);

ui =new JLabel ("ID:  ");
ui.setSize(250,30);
ui.setFont(f3);
ui.setForeground(Color.red);
ui.setLocation(70,80);
add(ui);

un =new JLabel ("UN:  ");
un.setSize(250,30);
un.setFont(f3);
un.setForeground(Color.red);
un.setLocation(70,40);
add(un);
	
course=new JLabel("");  
course.setSize(200,50);
course.setFont(f2);
course.setForeground(Color.green);
course.setLocation(900,210);
add(course );

Time =new JLabel("");  
Time.setSize(200,50);
Time.setFont(f3);
Time.setForeground(Color.green);
Time.setLocation(900,270);
add(Time);	

tq=new JLabel("");  
tq.setSize(200,50);
tq.setFont(f3);
tq.setForeground(Color.green);
tq.setLocation(900,330);
add(tq);	

aq=new JLabel("");  
aq.setSize(200,50);
aq.setFont(f3);
aq.setForeground(Color.green);
aq.setLocation(900,390);
add(aq);	

ca=new JLabel("");  
ca.setSize(200,50);
ca.setFont(f3);
ca.setForeground(Color.green);
ca.setLocation(900,450);
add(ca);	

wa=new JLabel("");  
wa.setSize(200,50);
wa.setFont(f3);
wa.setForeground(Color.green);
wa.setLocation(900,510);
add(wa);	

marks=new JLabel("");  
marks.setSize(200,50);
marks.setFont(f3);
marks.setForeground(Color.green);
marks.setLocation(900,570);
add(marks);	

totalmarks=new JLabel("");  
totalmarks.setSize(200,50);
totalmarks.setFont(f3);
totalmarks.setForeground(Color.green);
totalmarks.setLocation(900,630);
add(totalmarks );	

percentage=new JLabel("");  
percentage.setSize(200,50);
percentage.setFont(f3);
percentage.setForeground(Color.green);
percentage.setLocation(900,690);
add(percentage);	

	}
	Font f1=new Font("Times New Roman",Font.BOLD,60);
 public void paintComponent(Graphics g){
		ImageIcon i=new ImageIcon("black.PNG");
		ImageIcon i2=new ImageIcon("results.PNG");
		ImageIcon i3=new ImageIcon("result3.PNG");
		Image im=i.getImage();
		Image im2=i2.getImage();
		Image im3=i3.getImage();
		g.drawImage(im,0,0,this);
		g.drawImage(im2,250,40,this);
		g.drawImage(im3,1380,500,this);
		g.setFont(f1);
	    g.setColor(Color.white);
	    g.drawString("RESULT",450,100);
		g.setFont(f2);
	    g.drawString("Course Name",420,250);
	    g.drawString("Time Taken",420,310);
	    g.drawString("Total Question",420,370);
	    g.drawString("Attampted Question",420,430);
	    g.drawString("Correct Answer",420,490);
	    g.drawString("Wrong Answer",420,550);
	    g.drawString("Marks Obtained",420,610);
	    g.drawString("Total Marks",420,670);
	    g.drawString("Percentage",420,730);

	 }		
}