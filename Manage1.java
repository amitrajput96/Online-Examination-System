 import javax.swing.*;
 import java.awt.*;
 import java.awt.event.*;
 import java.sql.*;
class Manage1 extends JPanel 
{
	JButton b,b1,b2,b3,b4;
	JComboBox ch1;
	static Font f2=new Font("Times New Roman",Font.BOLD,20);
	Icon ib1=new ImageIcon("button.PNG");
	Icon ib2=new ImageIcon("back.PNG");
static String s1[]={};
static JComboBox li1=new JComboBox(s1);;
static JComboBox bind()
	{
li1.setSize(350,80);
li1.setFont(f2);
li1.setEditable(false);
li1.setLocation(700,480);
return li1;
	}
	Manage1()
	{   
	setLayout(null);
	SwingConstants sc=new SwingConstants(){};	
b=new JButton("REFRESH",ib1);
b.setFont(f2);
b.setHorizontalTextPosition(sc.CENTER);
b.setForeground(Color.black);
b.setOpaque(false);
b.setContentAreaFilled(false);
b.setBorderPainted(false);
b.setSize(200,90);
b.setLocation(1500,800);
add(b);
b1=new JButton("EDIT",ib1);
b1.setFont(f2);
b1.setHorizontalTextPosition(sc.CENTER);
b1.setForeground(Color.black);
b1.setOpaque(false);
b1.setContentAreaFilled(false);
b1.setBorderPainted(false);
b1.setSize(200,90);
b1.setLocation(880,600);
add(b1);
b2 =new JButton("DELETE",ib1);
b2.setFont(f2);
b2.setHorizontalTextPosition(sc.CENTER);
b2.setForeground(Color.black);
b2.setOpaque(false);
b2.setContentAreaFilled(false);
b2.setBorderPainted(false);
b2.setSize(200,90);
b2.setLocation(680,600);
add(b2);
b3=new JButton("<html><body> ADD <br>COURSES</body></html>",ib1);
b3.setFont(f2);
b3.setHorizontalTextPosition(sc.CENTER);
b3.setForeground(Color.black);
b3.setOpaque(false);
b3.setContentAreaFilled(false);
b3.setBorderPainted(false);
b3.setSize(200,90);
b3.setLocation(1120,480);
add(b3);
b4 =new JButton(ib2);
b4.setSize(90,100);
b4.setOpaque(false);
b4.setContentAreaFilled(false);
b4.setBorderPainted(false);
b4.setLocation(100,830);
add(b4);

add(bind());

	}
	Font f1=new Font("Times New Roman",Font.BOLD,40);
	ImageIcon i=new ImageIcon("black.PNG");
	ImageIcon i2=new ImageIcon("manage1.PNG");
	public void paintComponent(Graphics g){
    Image im=i.getImage();
    g.drawImage(im,0,0,this);
	 Image im2=i2.getImage();
    g.drawImage(im2,720,100,this);
	g.setFont(f1);
	g.setColor(Color.white);
	g.drawString("MANAGE COURSES",650,70);
	}
}

class Manage2 extends JPanel implements ActionListener,ItemListener
{
	JTabbedPane tb1;
	ANew an;
	View ve;
	Update upd;
	Remove re;
	JButton b1,b2;
	JLabel l1,l2,l3,l4,l5;
	JComboBox ch1;
	JTextField tx1,tx2,tx3,tx4;
	 Font f1 =new Font("Comic Sans MS",Font.BOLD,17);
	 Font f2=new Font("Times New Roman",Font.BOLD,60);
	Icon ib0=new ImageIcon("back.PNG");
	Icon ib1=new ImageIcon("add.PNG");
	Icon ib2=new ImageIcon("remove.PNG");
	Icon ib3=new ImageIcon("view.JPEG");
	Icon ib4=new ImageIcon("update.PNG");
	Icon ib5=new ImageIcon("button.PNG");
	Manage2()
	{
		setLayout(null);
SwingConstants sc=new SwingConstants(){};	
b1 =new JButton(ib0);
b1.setSize(90,100);
b1.setOpaque(false);
b1.setContentAreaFilled(false);
b1.setBorderPainted(false);
b1.setLocation(80,830);
add(b1);

b2 =new JButton("SAVE",ib5);
b2.setFont(f1);
b2.setHorizontalTextPosition(sc.CENTER);
b2.setForeground(Color.black);
b2.setOpaque(false);
b2.setContentAreaFilled(false);
b2.setBorderPainted(false);
b2.setSize(200,90);
b2.setLocation(1550,750);
add(b2);
	
JLabel l1 =new JLabel ("Course  Name");  
l1.setSize(250,40);
l1.setFont(f1);
l1.setLocation(1500,300);
add(l1);

JLabel l2 =new JLabel ("Time");
l2.setSize(250,40);
l2.setFont(f1);
l2.setLocation(1530,450);
add(l2);

JLabel l3 =new JLabel ("Each Mark");
l3.setSize(200,40);
l3.setFont(f1);
l3.setLocation(1450,600);
add(l3);

JLabel l4 =new JLabel ("Total Questions    :    10");
l4.setSize(250,40);
l4.setFont(f1);
l4.setLocation(1450,650);
add(l4);

l5 =new JLabel ("hh");//course name
l5.setSize(300,80);
l5.setFont(f2);
l5.setForeground(Color.white);
l5.setLocation(900,20);
add(l5);

tx1=new JTextField(30);
tx1.setSize(250,40);
tx1.setFont(f1);
tx1.setOpaque(false);
tx1.setLocation(1450,350);
add(tx1);

tx2 =new JTextField(10);
tx2.setSize(40,40);
tx2.setOpaque(false);
tx2.setFont(f1);
tx2.setLocation(1480,500);
add(tx2);

tx3 =new JTextField(15);
tx3.setSize(40,40);
tx3.setOpaque(false);
tx3.setFont(f1);
tx3.setLocation(1560,500);
add(tx3);

tx4 =new JTextField(15);
tx4.setSize(40,40);
tx4.setOpaque(false);
tx4.setFont(f1);
tx4.setLocation(1640,500);
add(tx4);

tx1.setForeground(Color.white);
tx2.setForeground(Color.white);
tx3.setForeground(Color.white);
tx4.setForeground(Color.white);
l1.setForeground(Color.white);
l2.setForeground(Color.white);
l3.setForeground(Color.white);
l4.setForeground(Color.white);
l5.setForeground(Color.white);

String s1[]={"1","2","3","4","5"};
ch1 =new JComboBox(s1);
ch1.setSize(80,40);
ch1.setFont(f1);
ch1.setLocation(1580,600);
add(ch1);

	
		 tb1=new JTabbedPane();
		 an=new ANew();
		 ve=new View();
		 upd=new Update();
		 re=new Remove();
		 
		 tb1.addTab("New",ib1,an);
		tb1.addTab("View",ib3,ve);
		tb1.addTab("Update",ib4,upd);
		tb1.addTab("Remove",ib2,re);
		tb1.setSize(1200,650);
		tb1.setLocation(100,150);
		add (tb1);	
		an.b1.addActionListener(this);
		upd.b1.addActionListener(this);
		re.b1.addActionListener(this);
		ve.li1.addItemListener(this);
		upd.li1.addItemListener(this);
		re.li1.addItemListener(this);
	}
	public void actionPerformed(ActionEvent e)
  {
	if(e.getSource()==an.b1)
		
	{
	    String course=l5.getText();
		String s1=an.tx5.getText();//q id
		String s2=an.ta1.getText();//q name
		String s3=an.tx1.getText();//o 1
		String s4=an.tx2.getText();//o 2
		String s5=an.tx3.getText();//o 3
		String s6=an.tx4.getText();//o 4
		String s7=(String)an.ans.getSelectedItem();//o 4
		String s8=l5.getText();
		String s9="";
		String s10="";
        		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/myproject?useSSL=false","root","root");
			Statement st=con.createStatement();
			st.executeUpdate("insert into "+course+" values('"+s1+"','"+s2+"','"+s3+"','"+s4+"','"+s5+"','"+s6+"','"+s7+"','"+s8+"','"+s9+"','"+s10+"')");
		    
			
				JOptionPane.showMessageDialog(null,"Question Added"	);
				ve.li1.addItem(s1);

			con.close();
		an.tx1.setText("");
		an.tx2.setText("");
		an.tx3.setText("");
		an.tx4.setText("");
		an.tx5.setText("");
	    an.ta1.setText("");
	    
		
		}
		catch(Exception e11)
		{
			System.out.println(e11);
		}
	}
	if(e.getSource()==upd.b1)
	{
		String course=l5.getText();
		String s1=(String)upd.li1.getSelectedItem();//q id
		String s2=upd.ta1.getText();//q name
		String s3=upd.tx1.getText();//o 1
		String s4=upd.tx2.getText();//o 2
		String s5=upd.tx3.getText();//o 3
		String s6=upd.tx4.getText();//o 4
		String s7=(String)upd.ans.getSelectedItem();//o 4
try{
			
Class.forName("com.mysql.cj.jdbc.Driver");
Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/myproject?usessl=false","root","root");
Statement st=con.createStatement();
String s11="update "+course+" set Question_name='"+s2+"', option_1='"+s3+"',option_2='"+s4+"',option_3='"+s5+"',option_4='"+s6+"',Answer='"+s7+"' where Question_id='"+s1+"'";
st.executeUpdate(s11);
        
    JOptionPane.showMessageDialog(upd.b1,"Question Updated"	);
	
		
		con.close();
		upd.tx1.setText("");
		upd.tx2.setText("");
		upd.tx3.setText("");
		upd.tx4.setText("");
		upd.ans.setSelectedItem("");
		upd.ta1.setText("");	

		}
		catch(Exception e12)
		{
			System.out.println(e12);
		}		
	}
	if(e.getSource()==re.b1)
	{
    String course=l5.getText();
    String s1=(String)re.li1.getSelectedItem();		

    try{
			
Class.forName("com.mysql.cj.jdbc.Driver");
Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/myproject?usessl=false","root","root");
Statement st=con.createStatement();
String s11="delete from "+course+" where Question_id='"+s1+"'";
st.executeUpdate(s11);

    JOptionPane.showMessageDialog(null,"data Deleted"	);
	
		con.close();
		
		}
		catch(Exception e12)
		{
			System.out.println(e12);
		}		
	}

  }	
  public void itemStateChanged(ItemEvent e)
  {
	if(e.getSource()==ve.li1)
	{
		String course=l5.getText();
		String s1=(String)ve.li1.getSelectedItem();
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/myproject?useSSL=TRUE","root","root");
			Statement st=con.createStatement();
			String q1="select * from "+course+" where Question_id='"+s1+"'";
			ResultSet rs=st.executeQuery(q1);
			while(rs.next())
			{
			  	 ve.ta1.setText(rs.getString(2));
			  	 ve.tx1.setText(rs.getString(3));
			  	 ve.tx2.setText(rs.getString(4));
			  	 ve.tx3.setText(rs.getString(5));
			  	 ve.tx4.setText(rs.getString(6));
			  	 ve.ans.setText(rs.getString(7));
 
			}
		}
	catch(Exception e14)
		{
			System.out.println(e14);
		}	
		
	}  
	
	if(e.getSource()==upd.li1)
	{
		String course=l5.getText();
		String s1=(String)upd.li1.getSelectedItem();
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/myproject?useSSL=TRUE","root","root");
			Statement st=con.createStatement();
			String q1="select * from "+course+" where Question_id='"+s1+"'";
			ResultSet rs=st.executeQuery(q1);
			while(rs.next())
			{
			  	 upd.ta1.setText(rs.getString(2));
			  	 upd.tx1.setText(rs.getString(3));
			  	 upd.tx2.setText(rs.getString(4));
			  	 upd.tx3.setText(rs.getString(5));
			  	 upd.tx4.setText(rs.getString(6));
			  	 upd.ans.setSelectedItem(rs.getString(7));
				 
			}
		}
	catch(Exception e14)
		{
			System.out.println(e14);
		}	
		
	}  
	
	if(e.getSource()==re.li1)
	{
		String course=l5.getText();
		String s1=(String)re.li1.getSelectedItem();
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/myproject?useSSL=TRUE","root","root");
			Statement st=con.createStatement();
			String q1="select * from "+course+" where Question_id='"+s1+"'";
			ResultSet rs=st.executeQuery(q1);
			while(rs.next())
			{
			  	
				 re.ta1.setText(rs.getString(2));
			  	 re.tx1.setText(rs.getString(3));
			  	 re.tx2.setText(rs.getString(4));
			  	 re.tx3.setText(rs.getString(5));
			  	 re.tx4.setText(rs.getString(6));
			  	 re.tx5.setText(rs.getString(7));
 
			}
		}
	catch(Exception e14)
		{
			System.out.println(e14);
		}	
		
	}  
	
  }
	ImageIcon i=new ImageIcon("black.PNG");
	public void paintComponent(Graphics g){
    Image im=i.getImage();
    g.drawImage(im,0,0,this);
	g.setFont(f2);
    g.setColor(Color.white);
	g.drawString("COURSE:",600,80);
	}
}
class ANew extends JPanel 
{
	JTextArea ta1;
	JTextField tx1,tx2,tx3,tx4,tx5;
	JComboBox ans;
	JLabel qid,qs,op1,op2,op3,op4,an;
	JButton b1;
	Icon ib1=new ImageIcon("button1.PNG");
	Font f1=new Font("Times New Roman",Font.BOLD,20);
	ANew()
	{
		setLayout(null);
SwingConstants sc=new SwingConstants(){};	
b1=new JButton("SAVE",ib1);
b1.setFont(f1);
b1.setHorizontalTextPosition(sc.CENTER);
b1.setForeground(Color.black);
b1.setOpaque(false);
b1.setContentAreaFilled(false);
b1.setBorderPainted(false);
b1.setSize(150,70);
b1.setLocation(900,390);
add(b1);

String s1[]={"Option 1","Option 2","Option 3","Option 4"};
ans=new JComboBox(s1);
ans.setSize(200,35);
ans.setFont(f1);
ans.setLocation(250,530);
add(ans);
		ta1=new JTextArea();
		ta1.setBounds(250,90,800,180);
		ta1.setBackground(Color.black);
		ta1.setFont(f1);
		add(ta1);
tx1=new JTextField(10);
tx1.setSize(500,30);
tx1.setFont(f1);
tx1.setOpaque(false);
tx1.setLocation(250,310);
add(tx1);

tx2 =new JTextField(10);
tx2.setSize(500,30);
tx2.setFont(f1);
tx2.setOpaque(false);
tx2.setLocation(250,370);
add(tx2);

tx3 =new JTextField(15);
tx3.setSize(500,30);
tx3.setFont(f1);
tx3.setOpaque(false);
tx3.setLocation(250,430);
add(tx3);

tx4 =new JTextField(15);
tx4.setSize(500,30);
tx4.setFont(f1);
tx4.setOpaque(false);
tx4.setLocation(250,490);
add(tx4);

tx5 =new JTextField(15); //q id
tx5.setSize(200,40);
tx5.setFont(f1);
tx5.setOpaque(false);
tx5.setLocation(250,20);
add(tx5);

qid=new JLabel ("Question ID:");
qid.setSize(200,30);
//qid.setFont(f1);
qid.setLocation(30,30);
add(qid);

		
qs =new JLabel("Question statement:");
qs.setSize(200,30);
//qs.setFont(f1);
qs.setLocation(30,90);
add(qs); 

op1=new JLabel ("Option 1:");
op1.setSize(200,30);
//op1.setFont(f1);
op1.setLocation(30,310);
add(op1);

op2=new JLabel ("Option 2:");
op2.setSize(200,30);
//op2.setFont(f1);
op2.setLocation(30,370);
add(op2);

op3=new JLabel ("Option 3:");
op3.setSize(200,30);
//op3.setFont(f1);
op3.setLocation(30,430);
add(op3);

op4=new JLabel ("Option 4:");
op4.setSize(200,30);
//op4.setFont(f1);
op4.setLocation(30,490);
add(op4);

an=new JLabel ("Correct option:");
an.setSize(200,30);
//an.setFont(f1);
an.setLocation(30,530);
add(an);
//b1.addActionListener(this);

tx1.setForeground(Color.white);
tx2.setForeground(Color.white);
tx3.setForeground(Color.white);
tx4.setForeground(Color.white);
tx5.setForeground(Color.red);
ta1.setForeground(Color.white);
op1.setForeground(Color.white);
op2.setForeground(Color.white);
op3.setForeground(Color.white);
op4.setForeground(Color.white);
an.setForeground(Color.white);
qs.setForeground(Color.white);
qid.setForeground(Color.red);

}
  

	    public void paintComponent(Graphics g){
		ImageIcon i=new ImageIcon("blueback.JPG");
		Image im=i.getImage();
		g.drawImage(im,0,0,this);
	 }	
}
class View extends JPanel
{
JTextArea ta1;
	JTextField tx1,tx2,tx3,tx4;
	//JComboBox ch1;
	JLabel qid,qs,op1,op2,op3,op4,an,ans;
	static Font f1=new Font("Times New Roman",Font.BOLD,20);
static String s1[]={};
static JComboBox li1=new JComboBox(s1);;
static JComboBox bind()
	{
li1.setSize(150,40);
li1.setFont(f1);
li1.setLocation(250,20);
return li1;
	}
View()
	{
		setLayout(null);
		
		


add(bind());
		ta1=new JTextArea();
		ta1.setBounds(250,90,800,180);
		ta1.setBackground(Color.black);
		ta1.setFont(f1);
		add(ta1);
tx1=new JTextField(10);
tx1.setSize(500,30);
tx1.setFont(f1);
tx1.setOpaque(false);
tx1.setLocation(250,310);
add(tx1);

tx2 =new JTextField(10);
tx2.setSize(500,30);
tx2.setFont(f1);
tx2.setOpaque(false);
tx2.setLocation(250,370);
add(tx2);

tx3 =new JTextField(15);
tx3.setSize(500,30);
tx3.setFont(f1);
tx3.setOpaque(false);
tx3.setLocation(250,430);
add(tx3);

tx4 =new JTextField(15);
tx4.setSize(500,30);
tx4.setFont(f1);
tx4.setOpaque(false);
tx4.setLocation(250,490);
add(tx4);

qid=new JLabel ("Question ID:");
qid.setSize(200,30);
//qid.setFont(f1);
qid.setLocation(30,30);
add(qid);
		
qs =new JLabel("Question statement:");
qs.setSize(200,30);
//qs.setFont(f1);
qs.setLocation(30,90);
add(qs); 

op1=new JLabel ("Option 1:");
op1.setSize(200,30);
//op1.setFont(f1);
op1.setLocation(30,310);
add(op1);

op2=new JLabel ("Option 2:");
op2.setSize(200,30);
//op2.setFont(f1);
op2.setLocation(30,370);
add(op2);

op3=new JLabel ("Option 3:");
op3.setSize(200,30);
//op3.setFont(f1);
op3.setLocation(30,430);
add(op3);

op4=new JLabel ("Option 4:");
op4.setSize(200,30);
//op4.setFont(f1);
op4.setLocation(30,490);
add(op4);

an=new JLabel ("Correct option:");
an.setSize(200,30);
//an.setFont(f1);
an.setLocation(30,530);
add(an);

ans=new JLabel ("");
ans.setSize(200,30);
//an.setFont(f1);
ans.setLocation(250,530);
add(ans);

tx1.setForeground(Color.white);
tx2.setForeground(Color.white);
tx3.setForeground(Color.white);
tx4.setForeground(Color.white);
ta1.setForeground(Color.white);
op1.setForeground(Color.white);
op2.setForeground(Color.white);
op3.setForeground(Color.white);
op4.setForeground(Color.white);
an.setForeground(Color.white);
qs.setForeground(Color.white);
qid.setForeground(Color.red);
ans.setForeground(Color.red);

	}
	    public void paintComponent(Graphics g){
		ImageIcon i=new ImageIcon("blueback.JPG");
		Image im=i.getImage();
		g.drawImage(im,0,0,this);
	 }		
}
class Update extends JPanel
{
	JTextArea ta1;
	JTextField tx1,tx2,tx3,tx4,tx5;
	JComboBox ch1,ans;
	JLabel qid,qs,op1,op2,op3,op4,an;
	JButton b1;
	Icon ib1=new ImageIcon("button1.PNG");
static Font f1=new Font("Times New Roman",Font.BOLD,20);
static String s1[]={};
static JComboBox li1=new JComboBox(s1);;
static JComboBox bind()
	{
li1.setSize(150,40);
li1.setFont(f1);
li1.setLocation(250,20);
return li1;
	}
Update()
	{
		setLayout(null);
		
SwingConstants sc=new SwingConstants(){};	
b1=new JButton("UPDATE",ib1);
b1.setFont(f1);
b1.setHorizontalTextPosition(sc.CENTER);
b1.setForeground(Color.black);
b1.setOpaque(false);
b1.setContentAreaFilled(false);
b1.setBorderPainted(false);
b1.setSize(150,70);
b1.setLocation(900,390);
add(b1);
	
add(bind());
String s11[]={"Option 1","Option 2","Option 3","Option 4"};
ans=new JComboBox(s11);
ans.setSize(200,35);
ans.setFont(f1);
ans.setLocation(250,530);
add(ans);
		ta1=new JTextArea();
		ta1.setBounds(250,90,800,180);
		ta1.setBackground(Color.black);
		ta1.setFont(f1);
		add(ta1);
tx1=new JTextField(10);
tx1.setSize(500,30);
tx1.setFont(f1);
tx1.setOpaque(false);
tx1.setLocation(250,310);
add(tx1);

tx2 =new JTextField(10);
tx2.setSize(500,30);
tx2.setFont(f1);
tx2.setOpaque(false);
tx2.setLocation(250,370);
add(tx2);

tx3 =new JTextField(15);
tx3.setSize(500,30);
tx3.setFont(f1);
tx3.setOpaque(false);
tx3.setLocation(250,430);
add(tx3);

tx4 =new JTextField(15);
tx4.setSize(500,30);
tx4.setFont(f1);
tx4.setOpaque(false);
tx4.setLocation(250,490);
add(tx4);

tx5 =new JTextField(15);
tx5.setSize(200,30);
tx5.setFont(f1);
tx5.setOpaque(false);
tx5.setLocation(250,490);
//add(tx5);

qid=new JLabel ("Question ID:");
qid.setSize(200,30);
//qid.setFont(f1);
qid.setLocation(30,30);
add(qid);
		
qs =new JLabel("Question statement:");
qs.setSize(200,30);
//qs.setFont(f1);
qs.setLocation(30,90);
add(qs); 

op1=new JLabel ("Option 1:");
op1.setSize(200,30);
//op1.setFont(f1);
op1.setLocation(30,310);
add(op1);

op2=new JLabel ("Option 2:");
op2.setSize(200,30);
//op2.setFont(f1);
op2.setLocation(30,370);
add(op2);

op3=new JLabel ("Option 3:");
op3.setSize(200,30);
//op3.setFont(f1);
op3.setLocation(30,430);
add(op3);

op4=new JLabel ("Option 4:");
op4.setSize(200,30);
//op4.setFont(f1);
op4.setLocation(30,490);
add(op4);

an=new JLabel ("Correct option:");
an.setSize(200,30);
//an.setFont(f1);
an.setLocation(30,530);
add(an);

tx1.setForeground(Color.white);
tx2.setForeground(Color.white);
tx3.setForeground(Color.white);
tx4.setForeground(Color.white);
ta1.setForeground(Color.white);
op1.setForeground(Color.white);
op2.setForeground(Color.white);
op3.setForeground(Color.white);
op4.setForeground(Color.white);
an.setForeground(Color.white);
qs.setForeground(Color.white);
qid.setForeground(Color.red);

	}
	    public void paintComponent(Graphics g){
		ImageIcon i=new ImageIcon("blueback.JPG");
		Image im=i.getImage();
		g.drawImage(im,0,0,this);
	 }	
}
class Remove extends JPanel
{
JTextArea ta1;
	JTextField tx1,tx2,tx3,tx4,tx5;
	JComboBox ch1;
	JLabel qid,qs,op1,op2,op3,op4,an;
	JButton b1;
	Icon ib1=new ImageIcon("button1.PNG");
static Font f1=new Font("Times New Roman",Font.BOLD,20);
static String s1[]={};
static JComboBox li1=new JComboBox(s1);;
static JComboBox bind()
	{
li1.setSize(150,40);
li1.setFont(f1);
li1.setLocation(250,20);
return li1;
}
Remove()
	{
		setLayout(null);
		
		
SwingConstants sc=new SwingConstants(){};	
b1=new JButton("REMOVE",ib1);
b1.setFont(f1);
b1.setHorizontalTextPosition(sc.CENTER);
b1.setForeground(Color.black);
b1.setOpaque(false);
b1.setContentAreaFilled(false);
b1.setBorderPainted(false);
b1.setSize(150,70);
b1.setLocation(900,390);
add(b1);
		
add(bind());

		ta1=new JTextArea();
		ta1.setBounds(250,90,800,180);
		ta1.setBackground(Color.black);
		ta1.setFont(f1);
		add(ta1);
tx1=new JTextField(10);
tx1.setSize(500,30);
tx1.setFont(f1);
tx1.setOpaque(false);
tx1.setLocation(250,310);
add(tx1);

tx2 =new JTextField(10);
tx2.setSize(500,30);
tx2.setFont(f1);
tx2.setOpaque(false);
tx2.setLocation(250,370);
add(tx2);

tx3 =new JTextField(15);
tx3.setSize(500,30);
tx3.setFont(f1);
tx3.setOpaque(false);
tx3.setLocation(250,430);
add(tx3);

tx4 =new JTextField(15);
tx4.setSize(500,30);
tx4.setFont(f1);
tx4.setOpaque(false);
tx4.setLocation(250,490);
add(tx4);

tx5 =new JTextField(15);
tx5.setSize(200,30);
tx5.setFont(f1);
tx5.setOpaque(false);
tx5.setLocation(250,530);
add(tx5);

qid=new JLabel ("Question ID:");
qid.setSize(200,30);
//qid.setFont(f1);
qid.setLocation(30,30);
add(qid);
		
qs =new JLabel("Question statement:");
qs.setSize(200,30);
//qs.setFont(f1);
qs.setLocation(30,90);
add(qs); 

op1=new JLabel ("Option 1:");
op1.setSize(200,30);
//op1.setFont(f1);
op1.setLocation(30,310);
add(op1);

op2=new JLabel ("Option 2:");
op2.setSize(200,30);
//op2.setFont(f1);
op2.setLocation(30,370);
add(op2);

op3=new JLabel ("Option 3:");
op3.setSize(200,30);
//op3.setFont(f1);
op3.setLocation(30,430);
add(op3);

op4=new JLabel ("Option 4:");
op4.setSize(200,30);
//op4.setFont(f1);
op4.setLocation(30,490);
add(op4);

an=new JLabel ("Correct option:");
an.setSize(200,30);
//an.setFont(f1);
an.setLocation(30,530);
add(an);

tx1.setForeground(Color.white);
tx2.setForeground(Color.white);
tx3.setForeground(Color.white);
tx4.setForeground(Color.white);
tx5.setForeground(Color.white);
ta1.setForeground(Color.white);
op1.setForeground(Color.white);
op2.setForeground(Color.white);
op3.setForeground(Color.white);
op4.setForeground(Color.white);
an.setForeground(Color.white);
qs.setForeground(Color.white);
qid.setForeground(Color.red);

	}
	    public void paintComponent(Graphics g){
		ImageIcon i=new ImageIcon("blueback.JPG");
		Image im=i.getImage();
		g.drawImage(im,0,0,this);
	 }		
}
