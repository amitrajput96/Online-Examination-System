 import javax.swing.*;
 import java.awt.*;
 import java.awt.event.*;
class Adminh extends JPanel 
{
	JButton b1,b2,b3,b4,b5,b6,b7;
	Font f2=new Font("Times New Roman",Font.BOLD,15);
	Icon ib1=new ImageIcon("button.PNG");
	Icon ib2=new ImageIcon("back.PNG");
	Adminh()
	{  
    setLayout(null);
	SwingConstants sc=new SwingConstants(){};	
b1=new JButton("<html><body>MANAGE<br>COURSES</body></html>",ib1);
b1.setFont(f2);
b1.setHorizontalTextPosition(sc.CENTER);
b1.setForeground(Color.black);
b1.setOpaque(false);
b1.setContentAreaFilled(false);
b1.setBorderPainted(false);
b1.setSize(200,90);
b1.setLocation(350,280);
add(b1);
b2 =new JButton("RESULTS",ib1);
b2.setFont(f2);
b2.setHorizontalTextPosition(sc.CENTER);
b2.setForeground(Color.black);
b2.setOpaque(false);
b2.setContentAreaFilled(false);
b2.setBorderPainted(false);
b2.setSize(200,90);
b2.setLocation(900,280);
add(b2);
b3 =new JButton("LOG OUT",ib1);
b3.setFont(f2);
b3.setHorizontalTextPosition(sc.CENTER);
b3.setForeground(Color.black);
b3.setOpaque(false);
b3.setContentAreaFilled(false);
b3.setBorderPainted(false);
b3.setSize(200,90);
b3.setLocation(1450,280);
add(b3);
b4=new JButton("USERS",ib1);
b4.setFont(f2);
b4.setHorizontalTextPosition(sc.CENTER);
b4.setForeground(Color.black);
b4.setOpaque(false);
b4.setContentAreaFilled(false);
b4.setBorderPainted(false);
b4.setSize(200,90);
b4.setLocation(350,650);
add(b4);
b5 =new JButton("VERFICATION",ib1);
b5.setFont(f2);
b5.setHorizontalTextPosition(sc.CENTER);
b5.setForeground(Color.black);
b5.setOpaque(false);
b5.setContentAreaFilled(false);
b5.setBorderPainted(false);
b5.setSize(200,90);
b5.setLocation(900,650);
add(b5);
b6=new JButton("<html><body>CHANGE<br>PASSWORD</body></html>",ib1);
b6.setFont(f2);
b6.setHorizontalTextPosition(sc.CENTER);
b6.setForeground(Color.black);
b6.setOpaque(false);
b6.setContentAreaFilled(false);
b6.setBorderPainted(false);
b6.setSize(200,90);
b6.setLocation(1450,650);
add(b6);
b7 =new JButton(ib2); 
b7.setSize(90,100);
b7.setOpaque(false);
b7.setContentAreaFilled(false);
b7.setBorderPainted(false);
b7.setLocation(80,840);
 
	}
	ImageIcon i=new ImageIcon("black.PNG");
	ImageIcon i2=new ImageIcon("manage.PNG");
	ImageIcon i3=new ImageIcon("users.PNG");
	ImageIcon i4=new ImageIcon("certification.PNG");
	ImageIcon i5=new ImageIcon("valid.PNG");
	ImageIcon i6=new ImageIcon("logout.PNG");
	ImageIcon i7=new ImageIcon("password.PNG");
	Font f1=new Font("Times New Roman",Font.BOLD,80);  
	
	public void paintComponent(Graphics g){
    Image im=i.getImage();
    Image im2=i2.getImage();
    g.drawImage(im,0,0,this);
    g.drawImage(im2,150,240,this);
	Image im3=i3.getImage();
    g.drawImage(im3,130,600,this);
	Image im4=i4.getImage();
    g.drawImage(im4,700,240,this);
	Image im5=i5.getImage();
    g.drawImage(im5,700,640,this);
	Image im6=i6.getImage();
    g.drawImage(im6,1250,240,this);
	Image im7=i7.getImage();
    g.drawImage(im7,1250,600,this);
	g.setFont(f1);
	g.setColor(Color.white);
	g.drawString("ADMIN    PANEL",500,140);
	
}
} 