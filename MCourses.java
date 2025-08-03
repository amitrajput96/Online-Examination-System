import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
class MCourses extends JPanel //implements ActionListener
{
JButton b1,b2,b3,b4;
Choice ch1;
JLabel l1;
MCourses()
{
	setLayout(null);
	Font f1=new Font("Arial",Font.BOLD,17);
	 setFont(f1);
	 
	 Font f2=new Font("Cambria",Font.BOLD,25);
	 setFont(f2);
	 
	 Font f3=new Font("Britannic Bold",Font.BOLD,32);
	 setFont(f3);
	 
     l1=new JLabel("MANAGE COURSES");
	 l1.setForeground(Color.red);
	 l1.setBounds(380,20,300,100);
	 l1.setFont(f3);
     add(l1);	
	 
    ch1 =new Choice();
	ch1.setBounds(350,350,300,150);
	ch1.setFont(f3);
	ch1.setForeground(Color.black);
	add(ch1);
	
SwingConstants sc=new SwingConstants(){};
ImageIcon i= new ImageIcon("m5.png"); 
b1=new JButton("ADD NEW",i); 
b1.setBounds(680,340,200,80);
b1.setHorizontalTextPosition(sc.CENTER);
b1.setFont(f1);
b1.setForeground(Color.black);
b1.setOpaque(false);
b1.setContentAreaFilled(false);
b1.setBorderPainted(false);
add(b1);

ImageIcon i2= new ImageIcon("m5.png"); 
b2=new JButton("BACK",i2); 
b2.setFont(f1);
b2.setBounds(50,580,200,80);
b2.setHorizontalTextPosition(sc.CENTER);
b2.setForeground(Color.black);
b2.setOpaque(false);
b2.setContentAreaFilled(false);
b2.setBorderPainted(false);
add(b2);

ImageIcon i3= new ImageIcon("m5.png"); 
b3=new JButton("DELETE",i3); 
b3.setFont(f1);
b3.setBounds(330,400,197,90);
b3.setHorizontalTextPosition(sc.CENTER);
b3.setForeground(Color.black);
b3.setOpaque(false);
b3.setContentAreaFilled(false);
b3.setBorderPainted(false);
add(b3);

ImageIcon i4= new ImageIcon("m5.png"); 
b4=new JButton("EDIT COURSE",i4); 
b4.setFont(f1);
b4.setBounds(490,400,197,90);
b4.setHorizontalTextPosition(sc.CENTER);
b4.setForeground(Color.black);
b4.setOpaque(false);
b4.setContentAreaFilled(false);
b4.setBorderPainted(false);
add(b4);
}
public void paintComponent(Graphics g)
{
	ImageIcon m=new ImageIcon("lg.jpg");
	Image i=m.getImage();
	g.drawImage(i,0,0,this);
	
	ImageIcon m1=new ImageIcon("pn2.png");
	Image i1=m1.getImage();
	g.drawImage(i1,400,140,this);
}
}