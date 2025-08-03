import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;
class ECourses extends JPanel 
{
   JButton b1,b2,b3;
   JTabbedPane tb1;
   Choice ch1;
   JTextField tx1,tx2,tx3,tx4;
   JLabel l1,l2,l3,l4,l5,l6,l7,l8,l9;
   New n;
   View v1;
   Update u;
   Remove r1;
   
         Icon i=new ImageIcon("t1.PNG");
         Icon i2=new ImageIcon("t4.PNG");
         Icon i3=new ImageIcon("t5.PNG");
         Icon i4=new ImageIcon("t3.PNG");
		 
	ECourses()
	{
		setLayout(null);
		Color c=new Color(55,73,102);
		Font f1=new Font("Arial",Font.BOLD,15);
	    setFont(f1);
		
	    Font f2=new Font("Britannic Bold",Font.BOLD,23);
	    setFont(f2);
		
	    Font f3=new Font("Cambria",Font.BOLD,27);
	    setFont(f3);
		
	    n=new New();
	    tb1=new JTabbedPane();
		v1=new View();
		u=new Update();
		r1=new Remove();
		
		tb1.addTab("New",i,n);
		tb1.addTab("View",i2,v1);
		tb1.addTab("Update",i3,u);
		tb1.addTab("Remove",i4,r1);
		tb1.setBounds(50,85,800,500);
		add(tb1);

	 l1=new JLabel("COURSES : ");
     l1.setForeground(Color.red);
	 l1.setBounds(380,5,150,100);
	 l1.setFont(f2);
     add(l1);
	 
	 l9=new JLabel();
     l9.setForeground(Color.white);
	 l9.setBounds(500,5,300,100);
	 l9.setFont(f2);
     add(l9);
	 
     l2=new JLabel("HIDE");
     l2.setForeground(Color.white);
	 l2.setBounds(970,150,100,100);
	 l2.setFont(f2);
     add(l2); 
	 
      l3=new JLabel("Course Name");
      l3.setForeground(Color.white);
	  l3.setBounds(940,190,200,100);
	  l3.setFont(f2);
      add(l3); 
	  
	tx1=new JTextField(20);
	tx1.setBounds(910,265,200,40);
	tx1.setForeground(Color.white);
	tx1.setBackground(c);
	tx1.setFont(f2);
	add(tx1);
	
	  l4=new JLabel("Time");
      l4.setForeground(Color.white);
	  l4.setBounds(967,283,100,100);
	  l4.setFont(f2);
      add(l4);
	  
	tx2=new JTextField("",20);
	tx2.setBounds(920,350,40,40);
	tx2.setForeground(Color.white);
	tx2.setBackground(c);
	tx2.setFont(f2);
	add(tx2);
	
	  l5=new JLabel(" :");
      l5.setForeground(Color.white);
	  l5.setBounds(970,350,40,40);
	  l5.setFont(f2);
      add(l5);
	  
	tx3=new JTextField("",20);
	tx3.setBounds(990,350,40,40);
	tx3.setForeground(Color.white);
	tx3.setBackground(c);
	tx3.setFont(f2);
	add(tx3);
	
	  l6=new JLabel(" :");
      l6.setForeground(Color.white);
	  l6.setBounds(1035,350,40,40);
	  l6.setFont(f2);
      add(l6);	
	  
	  l7=new JLabel("Each Mark");
      l7.setForeground(Color.white);
	  l7.setBounds(910,410,130,40);
	  l7.setFont(f2);
      add(l7);
	  
	ch1 =new Choice();
	ch1.add("Marks");ch1.add("1");ch1.add("2");ch1.add("3");ch1.add("4");ch1.add("5");ch1.add("6");ch1.add("7");ch1.add("8");ch1.setBounds(1050,420,60,170);
	ch1.setForeground(Color.black);
	ch1.setFont(f1);
	add(ch1);
	
	  l8=new JLabel("Total Questions :");
      l8.setForeground(Color.white);
	  l8.setBounds(890,420,200,100);
	  l8.setFont(f2);
      add(l8);
	
	tx4=new JTextField("00",20);
	tx4.setBounds(1060,350,40,40);
	tx4.setForeground(Color.white);
	tx4.setBackground(c);
	tx4.setFont(f2);
	add(tx4);
	
	  SwingConstants sc=new SwingConstants(){};
	  ImageIcon i= new ImageIcon("m111.png");
        b1=new JButton("BACK",i); 
         b1.setBounds(50,600,150,50);
         b1.setHorizontalTextPosition(sc.CENTER);
         b1.setForeground(Color.black);
         b1.setOpaque(false);
		 b1.setFont(f1);
         b1.setContentAreaFilled(false);
         b1.setBorderPainted(false);
         add(b1);
		 
		 ImageIcon i2= new ImageIcon("m111.png");
         b2=new JButton("SAVE",i2); 
         b2.setBounds(910,470,150,100);
         b2.setHorizontalTextPosition(sc.CENTER);
         b2.setForeground(Color.black);
         b2.setOpaque(false);
		 b2.setFont(f1);
         b2.setContentAreaFilled(false);
         b2.setBorderPainted(false);
         add(b2);
	}
		// if(e.getSource()==n.b1)
		// {
			// String s1=n.tx1.getText();
			// String s2=n.tx2.getText();
			// String s3=n.tx3.getText(); 
			// String s4=n.tx4.getText();
			// String s5=n.tx5.getText();
			// String s6=n.tx6.getText();
			// String s7=n.ch1.getSelectedItem();
		    // String s8=man.ch1.getSelectedItem();
				 
				 // try
				// {
				// Class.forName("com.mysql.cj.jdbc.Driver");
				 // Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/online","root","root");
				 // Statement st=con.createStatement();
				 // st.executeUpdate("insert into java values('"+s6+"','"+s1+"','"+s2+"','"+s3+"','"+s4+"','"+s5+"','"+s7+"')");
				 // con.close();	
				// }
			// catch(Exception e1)
		  // {
			// System.out.println(e1);
		   // }
    
			 // JOptionPane.showMessageDialog(null,"Saved succcessfully");
			 // n.tx1.setText("");
			 // n.tx2.setText("");
			 // n.tx3.setText("");
			 // n.tx4.setText("");
			 // n.tx5.setText("");
			 // n.tx6.setText("");
		
  		 // }
			// try
           // {
			 // Class.forName("com.mysql.cj.jdbc.Driver");
             // Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/online","root","root");
              // Statement st=con.createStatement();
			  // String q="select * from java";
        // ResultSet rs=st.executeQuery(q);
        // while(rs.next())
        // {
            // v.ch1.add(rs.getString(1));
            // u.ch1.add(rs.getString(1));
            // r1.ch1.add(rs.getString(1));
        // }
		
	// }
      // catch(Exception e1)
	  // {
		  // System.out.println(e1);
	  // }
	  // if(e.getSource()==u.b1)
	  // {
		  // removeAll();
		  // String s1=u.tx1.getText();
		  // String s2=u.tx2.getText();
		  // String s3=u.tx3.getText();
		  // String s4=u.tx4.getText();
		  // String s5=u.tx5.getText();
		  
		    // try
            // {
            // Class.forName("com.mysql.cj.jdbc.Driver");
            // Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/online","root","root");
            // Statement st=con.createStatement();
			// String q="Update java set Question='"+s1+"',option1='"+s2+"',option2='"+s3+"',option3='"+s4+"',option4='"+s5+"'";
			  
            // st.executeUpdate(q);
             // con.close();
           // JOptionPane.showMessageDialog(null,"Update succcessfully");	
		   // u.tx1.setText(" ");
		   // u.tx2.setText(" ");
		   // u.tx3.setText(" ");
		   // u.tx4.setText(" ");
		   // u.tx5.setText(" ");
	        // }
	       // catch(Exception e1)
	       // {
		   // System.out.println(e1);
	      // }
	  // }


	public void paintComponent(Graphics g)
    {
	ImageIcon m=new ImageIcon("lg.jpg");
	Image i=m.getImage();
	g.drawImage(i,0,0,this);
	}
}
class  New extends JPanel
{
	JTextField tx2,tx3,tx4,tx5,tx6,tx7,tx8;
	JTextArea tx1;
	JButton b1,b2,b3;
	Checkbox cb1,cb2,cb3;
	JLabel l,l1,l2,l3,l4,l5,l6,l7,l8,l9;
	CheckboxGroup cbg1,cbg2;
	Choice ch1,ch2,ch3;
	
	New()
	{
	 setLayout(null);
	 Color c=new Color(55,73,102);
	 Font f1=new Font("Arial",Font.BOLD,17);
	 setFont(f1);
	 
	 Font f2=new Font("Cambria",Font.BOLD,25);
	 setFont(f2);
	 
	 Font f3=new Font("Cambria",Font.BOLD,32);
	 setFont(f3);
	 
     l1=new JLabel("Question ID :");
	 l1.setForeground(Color.white);
	 l1.setBounds(7,1,150,80);
	 l1.setFont(f1);
	 add(l1);	
	 
	tx6=new JTextField(20);
	tx6.setBounds(185,70,500,140);
	tx6.setBounds(185,16,120,27);
	tx6.setForeground(Color.white);
	tx6.setBackground(c);
	tx6.setFont(f1);
	add(tx6);
	
     l2=new JLabel("Question Satamenet:");
	 l2.setForeground(Color.white);
	 l2.setBounds(7,40,200,80);
	 l2.setFont(f1);
     add(l2);	 
	 
    tx1=new JTextArea(" ");
	tx1.setBounds(185,70,500,140);
	tx1.setForeground(Color.black);
	tx1.setBackground(Color.white);
	tx1.setFont(f2);
	add(tx1);
	
	 l3=new JLabel("Option 1");
	 l3.setForeground(Color.white);
	 l3.setBounds(25,200,200,80);
	 l3.setFont(f1);
     add(l3);
	 
	tx2=new JTextField(20);
	tx2.setBounds(185,225,290,25);
	tx2.setForeground(Color.white);
	tx2.setBackground(c);
	tx2.setFont(f1);
	add(tx2);
	 
	 l4=new JLabel("Option 2");
	 l4.setForeground(Color.white);
	 l4.setBounds(25,240,200,80);
	 l4.setFont(f1);
     add(l4);
	 
	tx3=new JTextField(20);
	tx3.setBounds(185,270,290,25);
	tx3.setForeground(Color.white);
	tx3.setBackground(c);
	tx3.setFont(f1);
	add(tx3);
	
	 l3=new JLabel("Option 3");
	 l3.setForeground(Color.white);
	 l3.setBounds(25,280,200,80);
	 l3.setFont(f1);
     add(l3);
	 
	tx4=new JTextField(20);
	tx4.setBounds(185,305,290,25);
	tx4.setForeground(Color.white);
	tx4.setBackground(c);
	tx4.setFont(f1);
	add(tx4);
	
	 l4=new JLabel("Option 4");
	 l4.setForeground(Color.white);
	 l4.setBounds(25,320,200,80);
	 l4.setFont(f1);
     add(l4);
	 
	tx5=new JTextField(20);
	tx5.setBounds(185,345,290,25);
	tx5.setForeground(Color.white);
	tx5.setBackground(c);
	tx5.setFont(f1);
	add(tx5);
	
	 l4=new JLabel("Correct Option :");
	 l4.setForeground(Color.white);
	 l4.setBounds(7,380,200,80);
	 l4.setFont(f1);
     add(l4);
	 
	ch1 =new Choice();
	ch1.add("1");ch1.add("2");ch1.add("3");ch1.add("4");     	
	ch1.setBounds(180,401,130,80);
	ch1.setForeground(Color.black);
	ch1.setFont(f1);
	add(ch1);
	
	    SwingConstants sc=new SwingConstants(){};
        ImageIcon i= new ImageIcon("m111.png");
        b1=new JButton("SAVE",i); 
         b1.setBounds(520,290,150,50);
         b1.setHorizontalTextPosition(sc.CENTER);
         b1.setForeground(Color.black);
         b1.setOpaque(false);
		 b1.setFont(f1);
         b1.setContentAreaFilled(false);
         b1.setBorderPainted(false);
         add(b1);
}
	public void paintComponent(Graphics g)
    {
	ImageIcon m=new ImageIcon("abc.jpg");
	Image i=m.getImage();
	g.drawImage(i,0,0,this);
	}
	
}
class  View extends JPanel
{
	JTextField tx2,tx3,tx4,tx5,tx6,tx7,tx8;
	JTextArea tx1;
	JButton b1,b2,b3;
	Checkbox cb1,cb2,cb3;
	JLabel l,l1,l2,l3,l4,l5,l6,l7,l8,l9;
	CheckboxGroup cbg1,cbg2;
	Choice ch1,ch2,ch3;
	
	View()
	{
	setLayout(null);
	Color c=new Color(55,73,102);
	Font f1=new Font("Arial",Font.BOLD,17);
	 setFont(f1);
	 
	 Font f2=new Font("Cambria",Font.BOLD,25);
	 setFont(f2);
	 
	 Font f3=new Font("Cambria",Font.BOLD,32);
	 setFont(f3);
	 
     l1=new JLabel("Question ID :");
	 l1.setForeground(Color.white);
	 l1.setBounds(7,1,150,80);
	 l1.setFont(f1);
     add(l1);	
	 
	
	ch1 =new Choice();
	ch1.setBounds(185,11,120,80);
	ch1.setFont(f1);
	ch1.setForeground(Color.black);
	add(ch1);
	
     l2=new JLabel("Question Satamenet:");
	 l2.setForeground(Color.white);
	 l2.setBounds(7,40,200,80);
	 l2.setFont(f1);
     add(l2);	
	 
    tx1=new JTextArea(" ");
	tx1.setBounds(185,70,500,140);
	tx1.setForeground(Color.black);
	tx1.setBackground(Color.white);
	tx1.setFont(f2);
	add(tx1);
	
	 l3=new JLabel("Option 1");
	 l3.setForeground(Color.white);
	 l3.setBounds(25,200,200,80);
	 l3.setFont(f1);
     add(l3);
	 
	tx2=new JTextField(20);
	tx2.setBounds(185,225,200,25);
	tx2.setForeground(Color.white);
	tx2.setBackground(c);
	tx2.setFont(f1);
	 add(tx2);
	 
	 l4=new JLabel("Option 2");
	 l4.setForeground(Color.white);
	 l4.setBounds(25,240,200,80);
	 l4.setFont(f1);
     add(l4);
	 
	tx3=new JTextField(20);
	tx3.setBounds(185,270,200,25);
	tx3.setForeground(Color.white);
	tx3.setBackground(c);
	tx3.setFont(f1);
	add(tx3);
	
	 l3=new JLabel("Option 3");
	 l3.setForeground(Color.white);
	 l3.setBounds(25,280,200,80);
	 l3.setFont(f1);
     add(l3);
	 
	tx4=new JTextField(20);
	tx4.setBounds(185,305,200,25);
	tx4.setForeground(Color.white);
	tx4.setBackground(c);
	tx4.setFont(f1);
	add(tx4);
	
	 l4=new JLabel("Option 4");
	 l4.setForeground(Color.white);
	 l4.setBounds(25,320,200,80);
	 l4.setFont(f1);
     add(l4);
	 
	tx5=new JTextField(20);
	tx5.setBounds(185,345,200,25);
	tx5.setForeground(Color.white);
	tx5.setBackground(c);
	tx5.setFont(f1);
	add(tx5);
	
	 l4=new JLabel(" Correct Option :");
	 l4.setForeground(Color.white);
	 l4.setBounds(25,380,200,80);
	 l4.setFont(f1);
     add(l4); 
	 
	 l5=new JLabel();
	 l5.setForeground(Color.white);
	 l5.setBounds(200,380,200,80);
	 l5.setFont(f2);
     add(l5);
}

public void paintComponent(Graphics g)
   {
	ImageIcon m=new ImageIcon("abc.jpg");
	Image i=m.getImage();
	g.drawImage(i,0,0,this);
	}
}

class  Update extends JPanel
{
	JTextField tx2,tx3,tx4,tx5,tx6,tx7,tx8;
	JTextArea tx1;
	JButton b1,b2,b3;
	Checkbox cb1,cb2,cb3;
	JLabel l,l1,l2,l3,l4,l5,l6,l7,l8,l9;
	CheckboxGroup cbg1,cbg2;
	Choice ch1,ch2,ch3;
	
	Update()
	{
	 setLayout(null);
	 Color c=new Color(55,73,102);
     Font f1=new Font("Arial",Font.BOLD,17);
	 setFont(f1);
	 
	 Font f2=new Font("Cambria",Font.BOLD,25);
	 setFont(f2);
	 
	 Font f3=new Font("Cambria",Font.BOLD,32);
	 setFont(f3);
	 
     l1=new JLabel("Question ID :");
	 l1.setForeground(Color.white);
	 l1.setBounds(7,1,150,80);
	 l1.setFont(f1);
     add(l1);	
	 
	ch1 =new Choice();
	ch1.setBounds(185,11,120,80);
	ch1.setFont(f1);
	ch1.setForeground(Color.black);
	add(ch1);
	
     l2=new JLabel("Question Satamenet:");
	 l2.setForeground(Color.white);
	 l2.setBounds(7,40,200,80);
	 l2.setFont(f1);
     add(l2);	
	 
    tx1=new JTextArea(" ");
	tx1.setBounds(185,70,500,140);
	tx1.setForeground(Color.black);
	tx1.setBackground(Color.white);
	tx1.setFont(f2);
	add(tx1);
	
	 l3=new JLabel("Option 1");
	 l3.setForeground(Color.white);
	 l3.setBounds(25,200,200,80);
	 l3.setFont(f1);
     add(l3);
	 
	tx2=new JTextField(20);
	tx2.setBounds(185,225,200,25);
	tx2.setForeground(Color.white);
	tx2.setBackground(c);
	tx2.setFont(f1);
	add(tx2);
	 
	 l4=new JLabel("Option 2");
	 l4.setForeground(Color.white);
	 l4.setBounds(25,240,200,80);
	 l4.setFont(f1);
     add(l4);
	 
	tx3=new JTextField(20);
	tx3.setBounds(185,270,200,25);
	tx3.setForeground(Color.white);
	tx3.setBackground(c);
	tx3.setFont(f1);
	add(tx3);
	
	 l3=new JLabel("Option 3");
	 l3.setForeground(Color.white);
	 l3.setBounds(25,280,200,80);
	 l3.setFont(f1);
     add(l3);
	 
	tx4=new JTextField(20);
	tx4.setBounds(185,305,200,25);
	tx4.setForeground(Color.white);
	tx4.setBackground(c);
	tx4.setFont(f1);
	add(tx4);
	
	 l4=new JLabel("Option 4");
	 l4.setForeground(Color.white);
	 l4.setBounds(25,320,200,80);
	 l4.setFont(f1);
     add(l4);
	 
	tx5=new JTextField(20);
	tx5.setBounds(185,345,200,25);
	tx5.setForeground(Color.white);
	tx5.setBackground(c);
	tx5.setFont(f1);
	add(tx5);
	
	 l4=new JLabel(" Correct Option :");
	 l4.setForeground(Color.white);
	 l4.setBounds(25,380,200,80);
	 l4.setFont(f1);
     add(l4);
	 
	ch2=new Choice();
	ch2.add("1");ch2.add("2");ch2.add("3");ch2.add("4");     	
	ch2.setBounds(220,401,130,80);
	ch2.setForeground(Color.black);
	ch2.setFont(f1);
	add(ch2);
	
	    SwingConstants sc=new SwingConstants(){};
        ImageIcon i= new ImageIcon("m111.png");
         b1=new JButton("UPDATE",i); 
         b1.setBounds(520,290,150,50);
         b1.setHorizontalTextPosition(sc.CENTER);
         b1.setForeground(Color.black);
         b1.setOpaque(false);
		 b1.setFont(f1);
         b1.setContentAreaFilled(false);
         b1.setBorderPainted(false);
         add(b1);
	}
public void paintComponent(Graphics g)
   {
	ImageIcon m=new ImageIcon("abc.jpg");
	Image i=m.getImage();
	g.drawImage(i,0,0,this);
	}
}

class  Remove extends JPanel
{
	JTextField tx2,tx3,tx4,tx5,tx6,tx7,tx8;
	JTextArea tx1;
	JButton b1,b2,b3;
	Checkbox cb1,cb2,cb3;
	JLabel l,l1,l2,l3,l4,l5,l6,l7,l8,l9;
	CheckboxGroup cbg1,cbg2;
	Choice ch1,ch2,ch3;
	Remove()
	{
	setLayout(null);
	Color c=new Color(55,73,102);
	Font f1=new Font("Arial",Font.BOLD,17);
	 setFont(f1);
	 
	 Font f2=new Font("Cambria",Font.BOLD,25);
	 setFont(f2);
	 
	 Font f3=new Font("Cambria",Font.BOLD,32);
	 setFont(f3);
	 
     l1=new JLabel("Question ID :");
	 l1.setForeground(Color.white);
	 l1.setBounds(7,1,150,80);
	 l1.setFont(f1);
     add(l1);	
	 
	ch1 =new Choice();
	ch1.setBounds(185,17,120,80);
	ch1.setFont(f1);
	ch1.setForeground(Color.black);
	add(ch1);
	
     l2=new JLabel("Question Satamenet:");
	 l2.setForeground(Color.white);
	 l2.setBounds(7,40,200,80);
	 l2.setFont(f1);
     add(l2);
	 
    tx1=new JTextArea(" ");
	tx1.setBounds(185,70,500,140);
	tx1.setForeground(Color.black);
	tx1.setBackground(Color.white);
	tx1.setFont(f2);
	add(tx1);
	
	 l3=new JLabel("Option 1");
	 l3.setForeground(Color.white);
	 l3.setBounds(25,200,200,80);
	 l3.setFont(f1);
     add(l3);
	 
	tx2=new JTextField(20);
	tx2.setBounds(185,225,290,25);
	tx2.setForeground(Color.white);
	tx2.setBackground(c);
	tx2.setFont(f1);
	add(tx2);
	 
	 l4=new JLabel("Option 2");
	 l4.setForeground(Color.white);
	 l4.setBounds(25,240,200,80);
	 l4.setFont(f1);
     add(l4);
	 
	tx3=new JTextField(20);
	tx3.setBounds(185,270,290,25);
	tx3.setForeground(Color.white);
	tx3.setBackground(c);
	tx3.setFont(f1);
	add(tx3);
	
	 l3=new JLabel("Option 3");
	 l3.setForeground(Color.white);
	 l3.setBounds(25,280,200,80);
	 l3.setFont(f1);
     add(l3);
	 
	tx4=new JTextField(20);
	tx4.setBounds(185,305,290,25);
	tx4.setForeground(Color.white);
	tx4.setBackground(c);
	tx4.setFont(f1);
	add(tx4);
	
	 l4=new JLabel("Option 4");
	 l4.setForeground(Color.white);
	 l4.setBounds(25,320,200,80);
	 l4.setFont(f1);
     add(l4);
	 
	tx5=new JTextField(20);
	tx5.setBounds(185,345,290,25);
	tx5.setForeground(Color.white);
	tx5.setBackground(c);
	tx5.setFont(f1);
	add(tx5);
	
	 l4=new JLabel(" Correct Option :");
	 l4.setForeground(Color.white);
	 l4.setBounds(25,380,200,80);
	 l4.setFont(f1);
     add(l4);
	 
	 l5=new JLabel(" ");
	 l5.setForeground(Color.white);
	 l5.setBounds(200,380,200,80);
	 l5.setFont(f2);
     add(l5);
	 
	    SwingConstants sc=new SwingConstants(){};
        ImageIcon i= new ImageIcon("m111.png");
         b1=new JButton("REMOVE",i); 
         b1.setBounds(520,290,150,50);
         b1.setHorizontalTextPosition(sc.CENTER);
         b1.setForeground(Color.black);
		 b1.setFont(f1);
         b1.setOpaque(false);
         b1.setContentAreaFilled(false);
         b1.setBorderPainted(false);
         add(b1);
}
public void paintComponent(Graphics g)
   {
	ImageIcon m=new ImageIcon("abc.jpg");
	Image i=m.getImage();
	g.drawImage(i,0,0,this);
	}
}