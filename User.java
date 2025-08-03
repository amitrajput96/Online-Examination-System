import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
class User extends JPanel implements KeyListener 
{
    JTextField tx1;
	JPasswordField tx2;
	JLabel l,up,l1,l2;
	JButton b1,b2,b3,b4;
    User()
     {
	setLayout(null);
	Font f1=new Font("Arial",Font.BOLD,19);
	setFont(f1);
	Font f2=new Font("Arial",Font.BOLD,24);
	setFont(f2);
	
	Font f3=new Font("Britannic Bold",Font.BOLD,35);
	setFont(f3);
	
	l2=new JLabel("USER LOGIN");
	l2.setSize(350,100);
	l2.setFont(f3);
	l2.setLocation(482,10);
	l2.setForeground(Color.red);
	add(l2);
	
	
	/*
	l=new JLabel("ENTER NAME");
	l.setSize(300,70);
	l.setFont(f1);
	l.setLocation(200,250);
	l.setForeground(Color.white);
	add(l);
	*/
	
	tx1=new JTextField("ENTER NAME",10);
	tx1.setSize(220,40);
	tx1.setLocation(460,250);
	tx1.setFont(f1);
    tx1.addKeyListener(this);
	tx1.setForeground(Color.gray);
	add(tx1);
	
	/*
	up=new JLabel("ENTER PASSWORD");
	up.setSize(300,70);
	up.setFont(f1);
	up.setForeground(Color.white);
	up.setLocation(200,300);
	add(up);
	*/
	
	tx2=new JPasswordField("ENTER PASSWORD",10);
	tx2.setSize(220,40);
	tx2.setLocation(460,300);
	tx2.setEchoChar((char)0);
	tx2.setForeground(Color.gray);
	tx2.setFont(f1);
	tx2.addKeyListener(this);
	add(tx2);
	
	SwingConstants sc=new SwingConstants(){};
    ImageIcon i= new ImageIcon("m5.png"); //reg

b1=new JButton("LOGIN",i); 
b1.setBounds(430,340,200,80);
b1.setHorizontalTextPosition(sc.CENTER);
b1.setFont(f1);
b1.setForeground(Color.black);
b1.setOpaque(false);
b1.setContentAreaFilled(false);
b1.setBorderPainted(false);
add(b1);

         ImageIcon i4= new ImageIcon("m5.png");//regis
         b4=new JButton("RESET",i4); 
         b4.setBounds(560,340,200,80);
         b4.setHorizontalTextPosition(sc.CENTER);
         b4.setForeground(Color.black);
         b4.setOpaque(false);
		 b4.setFont(f1);
         b4.setContentAreaFilled(false);
         b4.setBorderPainted(false);
         add(b4);

ImageIcon i2= new ImageIcon("m5.png"); //regis
b2=new JButton("Back",i2); 
b2.setFont(f1);
b2.setBounds(50,580,200,80);
b2.setHorizontalTextPosition(sc.CENTER);
b2.setForeground(Color.black);
b2.setOpaque(false);
b2.setContentAreaFilled(false);
b2.setBorderPainted(false);
add(b2);

ImageIcon i3= new ImageIcon("m5.png"); //regis
b3=new JButton("REGIS",i3); 
b3.setFont(f1);
b3.setBounds(570,400,205,90);
b3.setHorizontalTextPosition(sc.CENTER);
b3.setForeground(Color.black);
b3.setOpaque(false);
b3.setContentAreaFilled(false);
b3.setBorderPainted(false);
add(b3);

l1=new JLabel("New User :");
    l1.setBounds(460,400,205,90);
	l1.setForeground(Color.white);
	l1.setFont(f2);
	add(l1);
}
public void paintComponent(Graphics g)
{
	ImageIcon m=new ImageIcon("lg.jpg");
	Image i=m.getImage();
	g.drawImage(i,0,0,this);	
	// ImageIcon m2=new ImageIcon("p1.png");
	// Image i2=m2.getImage();
	// g.drawImage(i2,0,554,this);
	ImageIcon m3=new ImageIcon("profile.png");
	Image i3=m3.getImage();
	g.drawImage(i3,510,100,this);
 }
public void keyReleased(KeyEvent e)
{
	if(tx1.isFocusOwner())
	{
	String s1=tx1.getText().trim();
	if(s1.equals(""))
	{
		tx1.setText("ENTER NAME");
		tx1.setForeground(Color.gray);
	}
	}
	
	if(tx2.isFocusOwner())
	{
	String s1=tx2.getText();
	if(s1.equals(""))
	{	
		tx2.setText("ENTER PASSWORD");
		tx2.setForeground(Color.gray);
		tx2.setEchoChar((char)0);
	}
	}
}
public void keyPressed(KeyEvent e)
{
	
	if(tx1.isFocusOwner())
	{
 String s1=tx1.getText();
 if(s1.equals("ENTER NAME"))
 {
	tx1.setText(""); 
	tx1.setForeground(Color.black);
 
 }
	}
		
	if(tx2.isFocusOwner())
	{
 String s1=tx2.getText();
 if(s1.equals("ENTER PASSWORD"))
 {
	tx2.setText(""); 
	tx2.setForeground(Color.black);
    tx2.setEchoChar('*');
 }
	}

}
public void keyTyped(KeyEvent e)
{
}
}