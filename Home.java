import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
class Home extends JPanel 
{
	JButton b1 ,b2;
	JLabel l;
	Home()
	{
		
		setLayout(null);
		Font f1=new Font("Algerian",Font.BOLD,23);
	    setFont(f1);
		Font f2=new Font("Arial",Font.BOLD,50);
	    setFont(f2);
		
		l=new JLabel("ONLINE EXAMINATION SYSTEM");
		l.setBounds(200,350,1000,50);
		l.setFont(f2);
		l.setForeground(Color.green);
		add(l);
		
		SwingConstants sc=new SwingConstants(){};
        ImageIcon i= new ImageIcon("m17.png"); //regis
        b1=new JButton("START",i); 
        b1.setFont(f1);
		b1.setBounds(920,580,200,80);
        b1.setHorizontalTextPosition(sc.CENTER);
        b1.setForeground(Color.white);
        b1.setOpaque(false);
        b1.setContentAreaFilled(false);
        b1.setBorderPainted(false);
        add(b1);
		
        ImageIcon i2= new ImageIcon("m17.png"); //regis
        b2=new JButton("HELP",i2); 
        b2.setFont(f1);
        b2.setHorizontalTextPosition(sc.CENTER);
        b2.setForeground(Color.white);
        b2.setBounds(50,580,200,80);
        b2.setOpaque(false);
        b2.setContentAreaFilled(false);
        b2.setBorderPainted(false);
		b2.setBackground(Color.cyan);
		add(b2);
 }
  public void paintComponent(Graphics g)
	{
		 ImageIcon m2=new ImageIcon("lg.jpg");
		 Image i=m2.getImage();
		 g.drawImage(i,0,0,this);
		
		
	     ImageIcon m1=new ImageIcon("exam1.png");
		 Image i2=m1.getImage();
		 g.drawImage(i2,450,50,this);
		 
    }
}