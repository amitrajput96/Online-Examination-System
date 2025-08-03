import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
class ACourses extends JPanel //implements ActionListener
{
JButton b1,b2,b3,b4;
Choice ch1;
JLabel l1,l2;
JTextField tx1,tx2,tx3,tx4;

ACourses()
{
	 setLayout(null);
	 Font f1=new Font("Arial",Font.BOLD,15);
	 setFont(f1);
	 
	 Font f2=new Font("Cambria",Font.BOLD,23);
	 setFont(f2);
	 
	 Font f3=new Font("Britannic Bold",Font.BOLD,32);
	 setFont(f3);
	 
     l1=new JLabel("ADD COURSES");
	 l1.setForeground(Color.red);
	 l1.setBounds(450,10,300,100);
	 l1.setFont(f3);
     add(l1); 
	 
	 l2=new JLabel("EACH MARK");
	 l2.setForeground(Color.white);
     l2.setBounds(250,430,200,80); 
	 l2.setFont(f2);
     add(l2);
	 
    ch1 =new Choice();
    ch1.add("10");ch1.add("1");ch1.add("2");ch1.add("3");ch1.add("4");ch1.add("5");ch1.add("6");ch1.add("6");ch1.add("8");
	ch1.add("9");ch1.add("10");	
	ch1.setBounds(520,460,70,80);
	ch1.setFont(f1);
	ch1.setForeground(Color.black);
	add(ch1);	
	
	tx1=new JTextField(20);
	tx1.setBounds(400,330,310,40);
	tx1.setForeground(Color.black);
	tx1.setFont(f1);
	add(tx1);
	
	 tx2=new JTextField(20);
	tx2.setBounds(420,400,60,35);
	tx2.setForeground(Color.gray);
	tx2.setFont(f1);
	add(tx2);
	
	tx3=new JTextField(20);
	tx3.setBounds(520,400,70,35);
	tx3.setForeground(Color.gray);
	tx3.setFont(f1);
	add(tx3);
	
	tx4=new JTextField(20);
	tx4.setBounds(620,400,70,35);
	tx4.setForeground(Color.gray);
	tx4.setFont(f1);
	add(tx4);
	
SwingConstants sc=new SwingConstants(){};
ImageIcon i= new ImageIcon("m5.png"); 
b1=new JButton("ADD NEW",i); 
b1.setBounds(460,505,200,80);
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
}
public void paintComponent(Graphics g)
{
	ImageIcon m=new ImageIcon("lg.jpg");
	Image i=m.getImage();
	g.drawImage(i,0,0,this);
	
	ImageIcon m1=new ImageIcon("pn4.png");
	Image i1=m1.getImage();
	g.drawImage(i1,460,110,this);
}

}