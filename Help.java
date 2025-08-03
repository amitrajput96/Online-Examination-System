import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
class Help extends JPanel 
{
	JLabel l,l1,l2,l3,l4,l5,l6,l7;
	JButton b1;
	Help()
	{
		
		setLayout(null);
		Font f1=new Font("Algerian",Font.BOLD,23);
	    setFont(f1);
		
		Font f2=new Font("Britannic Bold",Font.BOLD,35);
	    setFont(f2);
	
	    l=new JLabel("Help Disk");
	    l.setSize(350,100);
	    l.setFont(f2);
	    l.setLocation(482,10);
	    l.setForeground(Color.red);
	    add(l);

		
		SwingConstants sc=new SwingConstants(){};
		ImageIcon i= new ImageIcon("m17.png"); 
        b1=new JButton("Next",i); 
        b1.setFont(f1);
		b1.setBounds(920,580,200,80);
        b1.setHorizontalTextPosition(sc.CENTER);
        b1.setForeground(Color.white);
        b1.setOpaque(false);
        b1.setContentAreaFilled(false);
        b1.setBorderPainted(false);
        add(b1);
		
		l1=new JLabel("* Choose a quiet and comfortable location for taking the exam.");
		l1.setBounds(100,150,1000,50);
		l1.setFont(f1);
		l1.setForeground(Color.orange);
		add(l1);
		
		l2=new JLabel("* Use a stable internet connection to avoid disconnections.");
		l2.setBounds(100,200,1000,50);
		l2.setFont(f1);
		l2.setForeground(Color.orange);
		add(l2);
		
		l3=new JLabel("* Familiarize yourself with the exam interface and layout beforehand.");
		l3.setBounds(100,250,1000,50);
		l3.setFont(f1);
		l3.setForeground(Color.orange);
		add(l3);
		
		l4=new JLabel("* Read each question carefully and make sure you understand what's being asked.");
		l4.setBounds(100,300,1000,50);
		l4.setFont(f1);
		l4.setForeground(Color.orange);
		add(l4);
		
		l5=new JLabel("* Manage your time effectively to complete the exam within the allotted time frame.");
		l5.setBounds(100,350,1000,50);
		l5.setFont(f1);
		l5.setForeground(Color.orange);
		add(l5);
		
		l6=new JLabel("* Double-check your answers before submitting the exam");
		l6.setBounds(100,400,1000,50);
		l6.setFont(f1);
		l6.setForeground(Color.orange);
		add(l6);
		
		l7=new JLabel("* PLEASE FOLLOW PROPER INSTRUCTIONS");
		l7.setBounds(100,450,1000,50);
		l7.setFont(f1);
		l7.setForeground(Color.orange);
		add(l7);
		
		
	}
	public void paintComponent(Graphics g)
	{
		 ImageIcon m2=new ImageIcon("lg.jpg");
		 Image i=m2.getImage();
		 g.drawImage(i,0,0,this);

    }
 }