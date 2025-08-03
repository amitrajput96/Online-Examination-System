import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
class SResult extends JPanel //implements ActionListener
{
JButton b1,b2,b3,b4;
 JLabel l1,l2,l3,l4,l5,l6,l7,l8,l9,l10,l11;
 JLabel s1,s2,s3,s4,s5,s6,s7,s8,s9,s10,s11,s12;
SResult()
{
	setLayout(null);
	Font f1=new Font("Arial",Font.BOLD,17);
	 setFont(f1);
	 
	 Font f2=new Font("Cambria",Font.BOLD,20);
	 setFont(f2);
	 
	 Font f3=new Font("Cambria",Font.BOLD,32);
	 setFont(f3);
	 
     l1=new JLabel("RESULT");
	 l1.setForeground(Color.white);
	 l1.setBounds(420,6,300,100); 
	 l1.setFont(f3);
     add(l1);
	 
   	 l2=new JLabel("Course name   :");
	 l2.setForeground(Color.white);
	 l2.setBounds(160,90,200,70);
	 l2.setFont(f2);
     add(l2);
	 
	 s2=new JLabel();
	 s2.setForeground(Color.white);
	 s2.setBounds(400,90,200,70);
	 s2.setFont(f2);
     add(s2);
	 
	 l3=new JLabel("Time Taken  :");
	 l3.setForeground(Color.white);
	 l3.setBounds(160,140,200,70);
	 l3.setFont(f2);
     add(l3);
	 
	 s3=new JLabel();
	 s3.setForeground(Color.white);
	 s3.setBounds(400,140,200,70);
	 s3.setFont(f2);
     add(s3);
	 
	 l4=new JLabel("Total Question :");
	 l4.setForeground(Color.white);
	 l4.setBounds(160,190,200,70);
	 l4.setFont(f2);
     add(l4);
	 
	 s4=new JLabel();
	 s4.setForeground(Color.white);
	 s4.setBounds(400,190,200,70);
	 s4.setFont(f2);
     add(s4);
	 
	 l5=new JLabel("Attempted Questions :");
	 l5.setForeground(Color.white);
	 l5.setBounds(160,240,250,70);
	 l5.setFont(f2);
     add(l5);
	 
	 s5=new JLabel();
	 s5.setForeground(Color.white);
	 s5.setBounds(400,240,250,70);
	 s5.setFont(f2);
     add(s5);
	 
	 l6=new JLabel("Correct Questions :");
	 l6.setForeground(Color.white);
	 l6.setBounds(160,290,250,70);
	 l6.setFont(f2);
     add(l6);
	 
	 s6=new JLabel();
	 s6.setForeground(Color.white);
	 s6.setBounds(400,290,250,70);
	 s6.setFont(f2);
     add(s6);
	 
	 l7=new JLabel("Worng Questions :");
	 l7.setForeground(Color.white);
	 l7.setBounds(160,340,250,70);
	 l7.setFont(f2);
     add(l7);
	 
	 s7=new JLabel();
	 s7.setForeground(Color.white);
	 s7.setBounds(400,340,250,70);
	 s7.setFont(f2);
     add(s7);
	 
	 l8=new JLabel("Marks Obtained:");
	 l8.setForeground(Color.white);
	 l8.setBounds(160,390,250,70);
	 l8.setFont(f2);
     add(l8);
	 
	 s8=new JLabel();
	 s8.setForeground(Color.white);
	 s8.setBounds(400,390,250,70);
	 s8.setFont(f2);
     add(s8);
	 
	 l9=new JLabel("Total Marks :");
	 l9.setForeground(Color.white);
	 l9.setBounds(160,440,250,70);
	 l9.setFont(f2);
     add(l9);
	 
	 s9=new JLabel();
	 s9.setForeground(Color.white);
	 s9.setBounds(400,440,250,70);
	 s9.setFont(f2);
     add(s9);
	 
	 l10=new JLabel("Parcentage :");
	 l10.setForeground(Color.white);
	 l10.setBounds(160,490,250,70);
	 l10.setFont(f2);
     add(l10); 
	 
	 s10=new JLabel();
	 s10.setForeground(Color.white);
	 s10.setBounds(400,490,250,70);
	 s10.setFont(f2);
     add(s10);
	 
	 s11=new JLabel();
	 s11.setForeground(Color.red);
	 s11.setBounds(70,60,100,70);
	 s11.setFont(f2);
     add(s11);
	 
	 s12=new JLabel();
	 s12.setForeground(Color.red);
	 s12.setBounds(70,1,50,70);
	 s12.setFont(f2);
     add(s12);
	 
	 SwingConstants sc=new SwingConstants(){};
	 ImageIcon i5= new ImageIcon("m17.png");
         b1=new JButton(" SAVE ",i5); 
         b1.setBounds(700,560,150,70);
         b1.setHorizontalTextPosition(sc.CENTER);
         b1.setForeground(Color.black);
         b1.setOpaque(false);
		 b1.setFont(f1);
         b1.setContentAreaFilled(false);
         b1.setBorderPainted(false);
         add(b1);
		 
        ImageIcon i4= new ImageIcon("m17.png");
         b2=new JButton(" DISCARD ",i4); 
         b2.setBounds(980,540,150,70);
         b2.setHorizontalTextPosition(sc.CENTER);
         b2.setForeground(Color.black);
         b2.setOpaque(false);
		 b2.setFont(f1);
         b2.setContentAreaFilled(false);
         b2.setBorderPainted(false);
         add(b2);
}
public void paintComponent(Graphics g)
{
	ImageIcon m=new ImageIcon("lg.jpg");
	Image i=m.getImage();
	g.drawImage(i,0,0,this);
	
	ImageIcon m1=new ImageIcon("pq.jpg");
	Image i1=m1.getImage();
	g.drawImage(i1,120,90,this);
	
	ImageIcon m2=new ImageIcon("w2.png");
	Image i2=m2.getImage();
	g.drawImage(i2,590,200,this);
}
}
