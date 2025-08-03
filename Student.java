import javax.swing.*;
 import java.awt.*;
 import java.awt.event.*;
 import java.sql.*;

class Student extends JPanel implements ItemListener
{
	JButton b1,b2,b3,b4,b5;
	JLabel ui,un,instruction;
	static Font f2=new Font("Times New Roman",Font.BOLD,20);
	Font f3=new Font("Times New Roman",Font.BOLD,30);
	Font f1=new Font("Times New Roman",Font.BOLD,60);
	
	Icon ib0=new ImageIcon("back.PNG");
	Icon ib1=new ImageIcon("button.PNG");
boolean m=false;	
static String s1[]={};
static JComboBox li1=new JComboBox(s1);;
static JComboBox bind()
	{
li1.setSize(350,50);
li1.setFont(f2);
li1.setLocation(700,550);
return li1;
	}
	Icon ib2=new ImageIcon("start.PNG");
	Student()
	{  
    setLayout(null);
	SwingConstants sc=new SwingConstants(){};
ui =new JLabel ("ID:  ");
ui.setSize(250,40);
ui.setFont(f3);
ui.setForeground(Color.red);
ui.setLocation(70,100);
add(ui);

un =new JLabel (" ");
un.setSize(300,80);
un.setFont(f1);
un.setForeground(Color.white);
un.setLocation(900,80);
add(un);
	
b1=new JButton("EDIT DETAILS",ib1);
b1.setFont(f2);
b1.setHorizontalTextPosition(sc.CENTER);
b1.setForeground(Color.black);
b1.setOpaque(false);
b1.setContentAreaFilled(false);
b1.setBorderPainted(false);
b1.setSize(180,90);
b1.setLocation(350,280);
add(b1);
b2 =new JButton("RESULTS",ib1);
b2.setFont(f2);
b2.setHorizontalTextPosition(sc.CENTER);
b2.setForeground(Color.black);
b2.setOpaque(false);
b2.setContentAreaFilled(false);
b2.setBorderPainted(false);
b2.setSize(180,90);
b2.setLocation(900,280);
add(b2);
b3 =new JButton("LOG OUT",ib1);
b3.setFont(f2);
b3.setHorizontalTextPosition(sc.CENTER);
b3.setForeground(Color.black);
b3.setOpaque(false);
b3.setContentAreaFilled(false);
b3.setBorderPainted(false);
b3.setSize(180,90);
b3.setLocation(1450,280);
add(b3);
b4=new JButton(ib0);
b4.setSize(90,100);
b4.setOpaque(false);
b4.setContentAreaFilled(false);
b4.setBorderPainted(false);
b4.setLocation(80,830);


b5=new JButton(ib2);
b5.setOpaque(false);
b5.setContentAreaFilled(false);
b5.setBorderPainted(false);
b5.setSize(100,100);
b5.setLocation(1080,540);
add(b5);

instruction =new JLabel();  
instruction.setSize(600,400);
instruction.setFont(f3);
instruction.setForeground(Color.green);
instruction.setLocation(20,550);
add(instruction);

add(bind());
li1.addItemListener(this);
}

public void itemStateChanged(ItemEvent e)
  {
   	  String course=(String)li1.getSelectedItem();
	  int row=0;
	//  System.out.println(course);
	
	   try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/myproject?useSSL=TRUE","root","root");
			Statement st=con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_UPDATABLE);
			String q1="select * from "+course+" ";
			ResultSet rs=st.executeQuery(q1);
			while(rs.next())
			{
			row++;	
			}
			System.out.println(row);
			
		}
		catch(Exception e14)
		{
			System.out.println(e14);
		}	  
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/myproject?useSSL=TRUE","root","root");
			Statement st=con.createStatement();
			String q1="select * from Courses where Course_name='"+course+"'";
			ResultSet rs=st.executeQuery(q1);
			while(rs.next())
			{
			  	 instruction.setText("<html><body>1.Total Question:   "+row+" <br>2.Each Question Mark:   "+rs.getString(3)+"<br>3.Negative Marking:   Yes<br> 4.Time:   "+rs.getString(2)+"    <br>5.After Finsh Time Exam Will Be Submitted. </body></html>");
			  	 m=true;
			  	 
			}
		}
	catch(Exception e14)
		{
			System.out.println(e14);
		}	  
  }
  
	ImageIcon i=new ImageIcon("black.PNG");
	ImageIcon i2=new ImageIcon("editstudent.PNG");
	ImageIcon i3=new ImageIcon("certification.PNG");
	ImageIcon i4=new ImageIcon("logout.PNG");  
	ImageIcon i5=new ImageIcon("instruction.PNG");  
	
	public void paintComponent(Graphics g){
    Image im=i.getImage();
    Image im2=i2.getImage();
    g.drawImage(im,0,0,this);
    g.drawImage(im2,150,230,this);
	Image im3=i3.getImage();
    g.drawImage(im3,700,240,this);
	Image im4=i4.getImage();
    g.drawImage(im4,1250,240,this);
	if(m){
	Image im5=i5.getImage();
    g.drawImage(im5,120,540,this);
	}
	g.setFont(f1);
	g.setColor(Color.white);
	g.drawString("WELCOME",500,140);
	
}
} 


//"<html><body>1.Total Question:     <br>2.Each Question Mark:     <br>3.Negative Marking:Yes<br> 4.Time:    <br>5.After Finsh Time Exam Will Be Submitted. </body></html>"