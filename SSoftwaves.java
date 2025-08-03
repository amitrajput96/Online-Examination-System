import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
class SSoftwaves extends JPanel implements ItemListener
{
	JTextField tx2,tx3,tx4,tx5,tx6,tx7,tx8,tx9;
	JTextArea tx1;
	JButton b1,b2,b3,b4;
	ButtonGroup b;
	JRadioButton cb1,cb2,cb3,cb4;
	JLabel l0,l,l1,l2,l3,l4,l5,l6,l7,l8,l9,l10,l11,l12,l13,l14,l15,l16;
	Choice ch1,ch2,ch3;
	
    int min=0;
	int sec=0;
    //static int mark=0;
    static int Total=1; 
    static int Remain=0;
    static String Q="";
  
  SSoftwaves()
	{
		setLayout(null);
		Color c=new Color(55,73,102);
		Font f1=new Font("Arial",Font.BOLD,18);
	    setFont(f1);
	 
	 Font f2=new Font("Cambria",Font.BOLD,23);
	 setFont(f2);
	 
	 Font f3=new Font("Cambria",Font.BOLD,27);
	 setFont(f3);
	 
	 l5=new JLabel("Question");
	 l5.setForeground(Color.white);
	 l5.setBounds(60,115,200,100);
	 l5.setFont(f1);
     add(l5); 
	 
	 l9=new JLabel();
	 l9.setForeground(Color.red);
	 l9.setBounds(40,20,200,100);
	 l9.setFont(f2);
     add(l9);  
	 
	 l10=new JLabel();
	 l10.setForeground(Color.red);
	 l10.setBounds(40,0,100,100);
	 l10.setFont(f2);
     add(l10); 	
	 
	 l11=new JLabel();
	 l11.setForeground(Color.red);
	 l11.setBounds(60,70,30,100);
	 l11.setFont(f2);
     add(l11); 
	 
	 l1=new JLabel("COURSES NAME :");
	 l1.setForeground(Color.white);
	 l1.setBounds(360,3,200,100);
	 l1.setFont(f2);
     add(l1);
	 
	 l2=new JLabel();
	 l2.setForeground(Color.white);
	 l2.setBounds(550,3,200,100);
	 l2.setFont(f2);
     add(l2);	
	 
    tx1=new JTextArea(" ");
	tx1.setBounds(200,120,500,140);
	tx1.setForeground(Color.white);
	tx1.setBackground(c);
	tx1.setFont(f2);
	add(tx1);
	
	 l0=new JLabel("Option 1");
	 l0.setForeground(Color.white);
	 l0.setBounds(60,280,200,80);
	 l0.setFont(f1);
     add(l0);
	 
    tx2=new JTextField(20);
   	tx2.setBounds(200,300,290,30);
	tx2.setForeground(Color.white);
	tx2.setBackground(c);
	tx2.setFont(f1);
	add(tx2);
	 
	 l4=new JLabel("Option 2");
	 l4.setForeground(Color.white);
	 l4.setBounds(60,340,200,80);
	 l4.setFont(f1);
     add(l4);
	 
	tx3=new JTextField(20);
	tx3.setBounds(200,360,290,30);
	tx3.setForeground(Color.white);
	tx3.setBackground(c);
	tx3.setFont(f1);
	add(tx3);
	
	 l16=new JLabel("Option 3");
	 l16.setForeground(Color.white);
	 l16.setBounds(60,391,200,80);
	 l16.setFont(f1);
     add(l16);
	 
	 l3=new JLabel("");
	 l3.setForeground(Color.white);
	 l3.setBounds(60,50,200,80);
	 l3.setFont(f1);
     add(l3);
	 
	tx4=new JTextField(20);
	tx4.setBounds(200,410,290,30);
	tx4.setForeground(Color.white);
	tx4.setBackground(c);
	tx4.setFont(f1);
	add(tx4);
	
	 l4=new JLabel("Option 4");
	 l4.setForeground(Color.white);
	 l4.setBounds(60,440,200,80);
	 l4.setFont(f1);
     add(l4);
	 
	tx5=new JTextField(20);
	tx5.setBounds(200,460,290,30);
	tx5.setForeground(Color.white);
	tx5.setBackground(c);
	tx5.setFont(f1);
	add(tx5);
	
	 l4=new JLabel("Select Option:");
	 l4.setForeground(Color.white);
	 l4.setBounds(60,500,150,80);
	 l4.setFont(f1);
     add(l4);
	 
    b=new ButtonGroup();
	cb1=new JRadioButton("1");
	cb1.setBounds(210,530,50,29);
    cb1.setContentAreaFilled(true);
	cb1.setBackground(c);
	cb1.setForeground(Color.white);
    b.add(cb1);
	add(cb1);
	
	cb2=new JRadioButton("2");
    cb2.setContentAreaFilled(true);
	cb2.setBounds(310,530,50,29);
	cb2.setBackground(c);
	cb2.setForeground(Color.white);
    b.add(cb2);
	add(cb2);
	
	cb3=new JRadioButton("3");
	cb3.setBounds(410,530,50,29);
	cb3.setForeground(Color.white);
    cb3.setContentAreaFilled(true);
	cb3.setBackground(c);
    b.add(cb3);
	add(cb3);
	
	cb4=new JRadioButton("4");
	cb4.setBounds(510,530,50,29);
	cb4.setForeground(Color.white);
    cb4.setContentAreaFilled(true);
	cb4.setBackground(c);
    b.add(cb4);
	add(cb4);
	
	
	  l6=new JLabel("Time");
      l6.setForeground(Color.white);
	  l6.setBounds(967,265,100,100);
	  l6.setFont(f3);
      add(l6);
	  
	tx6=new JTextField(20);
	tx6.setBounds(920,350,40,40);
	tx6.setForeground(Color.white);
	tx6.setBackground(c);
	tx6.setFont(f2);
	add(tx6);
	
	l7=new JLabel(" :");
    l7.setForeground(Color.white);
	l7.setBounds(970,350,40,40);
	l7.setFont(f2);
    add(l7);
	  
	tx7=new JTextField(20);
	tx7.setBounds(990,350,40,40);
	tx7.setForeground(Color.white);
	tx7.setBackground(c);
	tx7.setFont(f2);
	add(tx7);
	
	  l8=new JLabel(" :");
      l8.setForeground(Color.white);
	  l8.setBounds(1035,350,40,40);
	  l8.setFont(f2);
      add(l8);	
	  
	  tx9=new JTextField(20);
	  tx9.setBounds(1060,350,40,40);
	  tx9.setForeground(Color.white);
	  tx9.setBackground(c);
	  tx9.setFont(f2);
	  add(tx9);
	
     l12=new JLabel ("Attampted Question:");
     l12.setForeground(Color.white);
     l12.setBounds(200,575,200,40);
     l12.setFont(f1);
     add(l12);

     l13=new JLabel (" ");
     l13.setForeground(Color.white);
     l13.setBounds(400,575,40,40);
     l13.setFont(f1);
     add(l13);

    l14=new JLabel ("Remaining Question:");
    l14.setForeground(Color.white);
    l14.setBounds(530,575,200,40);
    l14.setFont(f1);
    add(l14);

    l15=new JLabel (" ");
    l15.setForeground(Color.white);
    l15.setFont(f1);
    l15.setBounds(750,575,40,40);
    add(l15);

	     SwingConstants sc=new SwingConstants(){};
	     ImageIcon i= new ImageIcon("m111.png");
	 
		 
		 ImageIcon i2= new ImageIcon("11111.png");
         b2=new JButton(" ",i2); 
         b2.setBounds(650,455,150,70);
         b2.setHorizontalTextPosition(sc.CENTER);
         b2.setForeground(Color.black);
         b2.setOpaque(false);
		 b2.setFont(f1);
         b2.setContentAreaFilled(false);
         b2.setBorderPainted(false);
         add(b2);
		 
		 ImageIcon i3= new ImageIcon("111111.png");
         b3=new JButton(" ",i3); 
         b3.setBounds(500,460,150,70);
         b3.setHorizontalTextPosition(sc.CENTER);
         b3.setForeground(Color.black);
         b3.setOpaque(false);
		 b3.setFont(f1);
         b3.setContentAreaFilled(false);
         b3.setBorderPainted(false);
         add(b3); 
		 
		 ImageIcon i4= new ImageIcon("w1.png");
         b4=new JButton(" ",i4); 
         b4.setBounds(915,450,150,70);
         b4.setHorizontalTextPosition(sc.CENTER);
         b4.setForeground(Color.black);
         b4.setOpaque(false);
		 b4.setFont(f1);
         b4.setContentAreaFilled(false);
         b4.setBorderPainted(false);
         add(b4);
		
		cb1.addItemListener(this);
		cb2.addItemListener(this);
		cb3.addItemListener(this);
		cb4.addItemListener(this);
	}
public void search()
{
	
if(cb1.isSelected())
{
l15.setText(""+ --Total);
l13.setText(""+ ++Remain);

}

else if(cb2.isSelected())
{
l15.setText(""+ --Total);
l13.setText(""+ ++Remain);
}

else if(cb3.isSelected())
{
l15.setText(""+ --Total);
l13.setText(""+ ++Remain);
}

else if(cb4.isSelected())
{
l15.setText(""+ --Total);
l13.setText(""+ ++Remain);
}
}

public void itemStateChanged(ItemEvent e)
{
		  search();
		  //vari=false;

 }
	public void paintComponent(Graphics g)
	{
	ImageIcon m=new ImageIcon("lg.jpg");
	Image i=m.getImage();
	g.drawImage(i,0,0,this);
	}
}