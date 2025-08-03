import java.awt.*;
import java.sql.*;
import javax.swing.*;
import java.awt.event.*;
class UWellcome extends JPanel implements ItemListener
{
JButton b1,b2,b3,b4,b5,b6,b8;
JLabel l1,l2,l3,l4,l5,l6,l7,l8,l9; 
Choice ch1;

UWellcome()
{
	 Font f1=new Font("Arial",Font.BOLD,16);
	 setFont(f1);
	 
	 Font f3=new Font("Cambria",Font.BOLD,19);
	 setFont(f3);
	 
	 Font f2=new Font("Cambria",Font.BOLD,29);
	 setFont(f2);
	 
	 l1=new JLabel("Wellcome :");
	 l1.setForeground(Color.white);
     l1.setBounds(380,10,200,90);
	 l1.setFont(f2);
	 add(l1); 
	 
	 l2=new JLabel();
     l2.setBounds(550,10,200,90);
	 l2.setForeground(Color.white);
	 l2.setFont(f2);
	 add(l2); 
	
setLayout(null);
SwingConstants sc=new SwingConstants(){};
ImageIcon i= new ImageIcon("m5.png"); 
b1=new JButton("EDIT DETAILS ",i); 
b1.setFont(f1);
b1.setBounds(220,180,200,90);
b1.setHorizontalTextPosition(sc.CENTER);
b1.setForeground(Color.black);
b1.setOpaque(false);
b1.setContentAreaFilled(false);
b1.setBorderPainted(false);
add(b1);

ImageIcon i2= new ImageIcon("m5.png"); 
b2=new JButton("RESULT",i2); 
b2.setFont(f1);
b2.setBounds(550,180,205,90);
b2.setHorizontalTextPosition(sc.CENTER);
b2.setForeground(Color.black);
b2.setOpaque(false);
b2.setContentAreaFilled(false);
b2.setBorderPainted(false);
add(b2);

ImageIcon i3= new ImageIcon("m5.png"); 
b3=new JButton("LOGOUT",i3); 
b3.setFont(f1);
b3.setBounds(890,185,197,90);
b3.setHorizontalTextPosition(sc.CENTER);
b3.setForeground(Color.black);
b3.setOpaque(false);
b3.setContentAreaFilled(false);
b3.setBorderPainted(false);
add(b3);

     l3=new JLabel("SELECT COURSES");
	 l3.setForeground(Color.white);
	 l3.setFont(f1);
     l3.setBounds(180,350,180,100);
     add(l3);
	 
	 l4=new JLabel();
	 l4.setForeground(Color.red);
	 l4.setFont(f2);
     l4.setBounds(200,440,300,40);
     add(l4);
	 
	 l5=new JLabel();
	 l5.setForeground(Color.red);
	 l5.setFont(f3);
     l5.setBounds(130,460,500,70);
     add(l5);	
	 
	 l6=new JLabel();
	 l6.setForeground(Color.red);
	 l6.setFont(f3);
     l6.setBounds(130,500,300,70);
     add(l6);	
	 
	 l7=new JLabel();
	 l7.setForeground(Color.red);
	 l7.setFont(f3);
     l7.setBounds(130,540,500,70);
     add(l7);
	 
	 l8=new JLabel();
	 l8.setForeground(Color.red);
	 l8.setFont(f3);
     l8.setBounds(130,590,300,70);
     add(l8);	
	 
	 l9=new JLabel();
	 l9.setForeground(Color.red);
	 l9.setFont(f3);
     l9.setBounds(130,630,500,70);
     add(l9);	
	 
    ch1 =new Choice();
	ch1.add("select");
	ch1.setBounds(410,380,220,220);
	ch1.setForeground(Color.black);
	ch1.setFont(f2);
	add(ch1);
	
	    ImageIcon i4= new ImageIcon("m5.png");
        b4=new JButton("START",i4); 
         b4.setBounds(660,350,150,90);
         b4.setHorizontalTextPosition(sc.CENTER);
         b4.setForeground(Color.black);
         b4.setOpaque(false);
		 b4.setFont(f1);
         b4.setContentAreaFilled(false);
         b4.setBorderPainted(false);
         add(b4);
		 ch1.addItemListener(this);
}

 public void paintComponent(Graphics g)
 {
	super.paintComponent(g);
	ImageIcon m=new ImageIcon("lg.jpg");
	Image i=m.getImage();
	g.drawImage(i,0,0,this);
	
	ImageIcon m1=new ImageIcon("pro.png");
	Image i1=m1.getImage();
	g.drawImage(i1,100,160,this);
	
	ImageIcon m2=new ImageIcon("pn.png");
	Image i2=m2.getImage();
	g.drawImage(i2,420,160,this);
	
	ImageIcon m3=new ImageIcon("logout.png");
	Image i3=m3.getImage();
	g.drawImage(i3,740,140,this);
 }
public void itemStateChanged(ItemEvent e)
{
	 Font f2=new Font("Cambria",Font.BOLD,22);
	 setFont(f2);
	 
	 Font f1=new Font("Cambria",Font.BOLD,18);
	 setFont(f1);
	 
	String s1=ch1.getSelectedItem();
	{
	 int countr=0;
	
	   try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/online?useSSL=TRUE","root","root");
			Statement st=con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_UPDATABLE);
			String q1="select * from "+s1+" ";
			ResultSet rs=st.executeQuery(q1);
			while(rs.next())
			{
			countr++;	
			}
		}
		catch(Exception e14)
		{
			System.out.println(e14);
		}	  
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/online?useSSL=TRUE","root","root");
			Statement st=con.createStatement();
			String q1="select * from Course where COURSE='"+s1+"'";
			ResultSet rs=st.executeQuery(q1);
			while(rs.next())
			{
				 l4.setText("INSTRUCTION");
			  	 l5.setText("1.Total Question in Exam: " +countr);
				 l6.setText("2.Each Question Marks:   "+rs.getString(3));
				 l7.setText("3.Not A Negative Marking for any Question");
				 l8.setText("4.Time:   "+rs.getString(2));
				 l9.setText("5.After Finsh Time Exam Will Be Submitted.");
			  	 
			}
		}
	catch(Exception e14)
		{
			System.out.println(e14);
		}	  
  }
}
}
  