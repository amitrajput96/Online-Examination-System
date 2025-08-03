import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
import java.sql.*;
class AR extends JFrame implements ActionListener
{
	Home h;
	Home2 h2;
	Adminh adh;
	ADD add;
	View ve;
	Update upd;
	Remove re;
	Resultsub1 rsub;
	Result rs;
	Allresult alr;
	UAllresult ualr;
	users us;
	user2 u2;
	Manage1 mn1;
	Manage2 mn2;
	Student st;
	studentdetails st1;
	Regis r;
	Login lg;
	LoginA lga;
	exam ex;
	examresult exr;
	valid vl;
	admincheak cheak;
	CardLayout card;
	Container cont;
	char[] pass;
	static int id=0;
	static int q;
	static int sec=0;
	static int extraT=0;
	static int eachmarks;
	//static String Ans="";
	
static 	int min=0;
	Timer time;
	
	AR(){
		setTitle("Online-Examination");
		card=new CardLayout();
		cont=getContentPane();
		setLayout(card);
		h=new Home();
		
        add("home",h);
		h2=new Home2();
        add("home2",h2);
     
        adh=new Adminh();
        add("adminh",adh);
		
		ex=new exam();
		add("exam",ex);
		
		exr=new examresult();
		add("examresult",exr);
		
		us=new users();
        add("users",us);
		
		u2=new user2();
        add("user2",u2);
		
		mn1=new Manage1();
        add("manage1",mn1);
		
		mn2=new Manage2();
        add("manage2",mn2);
     
        st=new Student();
        add("student",st);
		
		st1=new studentdetails();
        add("studentdetails",st1);
		
		rsub=new Resultsub1();
        add("resultsub",rsub);
		
		rs=new Result();
        add("result",rs);
		
		alr=new Allresult();
        add("allresult",alr);
        
		ualr=new UAllresult();
        add("uallresult",ualr);
		
        r=new Regis();
        add("regis",r);
      
        lg=new Login();
        add("login",lg);
		
		add=new ADD();
		add("add",add);

        lga=new LoginA();
		add("LoginA",lga);	
		
		vl=new valid();
		add("valid",vl);

        cheak=new admincheak();
        add("cheak",cheak);		
		
		h.b2.addActionListener(this);
		h2.b1.addActionListener(this);
		lga.b2.addActionListener(this);
		h2.b2.addActionListener(this);
		h2.b3.addActionListener(this);
		lg.b2.addActionListener(this);
		lg.b3.addActionListener(this);
		lg.b1.addActionListener(this);
		r.b2.addActionListener(this);
		lga.b1.addActionListener(this);
		adh.b1.addActionListener(this);
		adh.b2.addActionListener(this);
		adh.b3.addActionListener(this);
		adh.b4.addActionListener(this);
		adh.b6.addActionListener(this);
		mn1.b1.addActionListener(this);
		us.b2.addActionListener(this);
		u2.b2.addActionListener(this);
		rsub.b2.addActionListener(this);
		st.b2.addActionListener(this);
		st.b1.addActionListener(this);
		st.b5.addActionListener(this);
		st.b3.addActionListener(this);
		adh.b7.addActionListener(this);
		mn1.b4.addActionListener(this);
		mn2.b1.addActionListener(this);
		rsub.b1.addActionListener(this);
		us.b1.addActionListener(this);
		u2.b1.addActionListener(this);
		rs.b1.addActionListener(this);
		alr.b1.addActionListener(this);
		mn1.b3.addActionListener(this);
		mn1.b1.addActionListener(this);
		add.b2.addActionListener(this);
		ex.b3.addActionListener(this);
		ex.b2.addActionListener(this);
		ex.b1.addActionListener(this);
		exr.b1.addActionListener(this);
		exr.b2.addActionListener(this);
		st1.b1.addActionListener(this);
		st1.b2.addActionListener(this);
		ualr.b1.addActionListener(this);
		r.b1.addActionListener(this);
		r.b3.addActionListener(this);
		add.b1.addActionListener(this);
		mn2.b2.addActionListener(this);
		mn1.b2.addActionListener(this);
		mn1.b.addActionListener(this);
		adh.b5.addActionListener(this);
		vl.b1.addActionListener(this);
		vl.b4.addActionListener(this);
		vl.b2.addActionListener(this);
		vl.b3.addActionListener(this);
		cheak.b2.addActionListener(this);	
}

		
public void actionPerformed(ActionEvent e){
	
	// userdetailfor validation
	
	if(e.getSource()==vl.b3)
	{
		String s1=(String)vl.li1.getSelectedItem();
		String s2="";
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/myproject?useSSL=TRUE","root","root");
			Statement st=con.createStatement();
			String q1="select * from register where user_name='"+s1+"'";
			ResultSet rs=st.executeQuery(q1);
			if(rs.next())
			{
			  cheak.ui.setText(rs.getString(1));
			  cheak.tx1.setText(rs.getString(4));//name
	         cheak.tx3.setText(rs.getString(6));//college name
		     cheak.tx4.setText(rs.getString(5));//email
	         cheak.tx5.setText(rs.getString(7));//contact
		      cheak.ta.setText(rs.getString(8));//add	
		      cheak.tx8.setText(rs.getString(10));
			  cheak.tx7.setText(rs.getString(9));
			   card.show(cont,"cheak");
			   System.out.println("hkhk");
			}
			cheak.tx6.setText(s1);
			con.close();
			
		}
	catch(Exception e14)
		{
			System.out.println(e14);
		}	
		
	}
	
	//validation
	
	if(e.getSource()==adh.b5||e.getSource()==cheak.b2)
	{
		String s1="false";
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/myproject?useSSL=false","root","root");
			Statement st=con.createStatement();
			String q1="select * from register where varification='"+s1+"'";
			ResultSet rs=st.executeQuery(q1);
			vl.li1.removeAllItems();
			while(rs.next())
			{
			    vl.bind();	
				vl.li1.addItem(rs.getString(2));
               			
			}
			card.show(cont,"valid");
			con.close();

			
			
		}
		catch(Exception e3)
		{
			System.out.println(e3);
		}
		
		
	}
	//validation 2
	if(e.getSource()==vl.b1)
	{
		String s1=(String)vl.li1.getSelectedItem();
		String s2="true";
		try{
			
Class.forName("com.mysql.cj.jdbc.Driver");
Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/myproject?usessl=false","root","root");
Statement st=con.createStatement();
String s11="update register set varification='"+s2+"' where user_name='"+s1+"'";
st.executeUpdate(s11);
        
    JOptionPane.showMessageDialog(null,"Varified");
	
		
		con.close();
			

		}
		catch(Exception e12)
		{
			System.out.println(e12);
		}	
		
	}
	
	if(e.getSource()==vl.b2)
	{
		String s1=(String)vl.li1.getSelectedItem();
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/myproject?useSSL=false","root","root");
			Statement st=con.createStatement();
			String q1="delete from register where user_name='"+s1+"'";
			st.executeUpdate(q1);
            JOptionPane.showMessageDialog(null,"Deleted");
			con.close();
		}
		catch(Exception e3)
		{
			System.out.println(e3);
		}
	}
	
	if(e.getSource()==h.b2)
	{
		card.show(cont,"home2");
	}
	if(e.getSource()==st.b3)
	{
		int a=JOptionPane.showConfirmDialog(st.b3,"Are you really want to logout?","confirmation",JOptionPane.YES_NO_CANCEL_OPTION,JOptionPane.PLAIN_MESSAGE);
		if(a==0)
		card.show(cont,"login");
	}
	if(e.getSource()==h2.b1)
	{
		card.show(cont,"LoginA");
	}
	if(e.getSource()==lga.b2||e.getSource()==lg.b2)
	{
		card.show(cont,"home2");
	}
	if(e.getSource()==h2.b2||e.getSource()==r.b2)
	{
		card.show(cont,"login");
	}
	if(e.getSource()==lg.b3)
	{
		card.show(cont,"regis");
	}
	if(e.getSource()==adh.b6)
	{
		JPasswordField cp1=new JPasswordField();
		 int a=JOptionPane.showConfirmDialog(adh.b6,"Are you want to Change Password?","confirmation",JOptionPane.YES_NO_OPTION,JOptionPane.WARNING_MESSAGE);
        if(a==0){
    int b=JOptionPane.showConfirmDialog(adh.b6,cp1,"Enter Password",JOptionPane.OK_CANCEL_OPTION,JOptionPane.PLAIN_MESSAGE);
	if(b==0){
    pass=cp1.getPassword();	
	String s1="admin1455";
	String password=new String(pass);
	System.out.println(password);
try{
			
Class.forName("com.mysql.cj.jdbc.Driver");
Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/myproject?usessl=false","root","root");
Statement st=con.createStatement();
String s11="update admin set password='"+password+"' where admin_id='"+s1+"'";
st.executeUpdate(s11);
        
    JOptionPane.showMessageDialog(st1.b2,"Data Updated"	);
	
		
		con.close();
			

		}
		catch(Exception e12)
		{
			System.out.println(e12);
		}	
		}
		}		
		
	}
	
	if(e.getSource()==lg.b1)
	{
		String s1=lg.tx2.getText();
		String s2=lg.tx1.getText();
		String sid="";
		String sname="";
		String s3="true";
		try
		{
			
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/myproject?useSSL=TRUE","root","root");
			Statement st=con.createStatement();
			String q1="select * from register where user_name='"+s1+"'and password='"+s2+"'";
			ResultSet rs=st.executeQuery(q1);
			if(rs.next())
			{
			
               if(s3.equals(rs.getString(11))){
				 card.show(cont,"student");
			     sid=rs.getString(1);
		       	sname=rs.getString(4);
			   }
			  else
				 JOptionPane.showMessageDialog(lga.b1,"Varification Required"); 			
			}
			else
			{
				JOptionPane.showMessageDialog(lga.b1,"incorrect id password");
			}
		}
		catch(Exception e13)
		{
			System.out.println(e13);
		}
		
		lg.tx2.setText("Enter UserName");
		lg.tx2.setForeground(Color.gray);
		
		lg.tx1.setText("Enter Password");
		lg.tx1.setForeground(Color.gray);
		
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/myproject?useSSL=false","root","root");
			Statement state=con.createStatement();
			String q1="select * from Courses";
			ResultSet rs=state.executeQuery(q1);
			st.li1.removeAllItems();
			st.li1.addItem("Course Name");
			while(rs.next())
			{
			     st.bind();	
				st.li1.addItem(rs.getString(1));
               			
			}
			con.close();	
		}
		catch(Exception e3)
		{
			System.out.println(e3);
		}
         st.ui.setText(sid);
         st.un.setText(sname);
	}
	if(e.getSource()==r.b1)
	{
	    String s1=r.tx7.getText();
		String s2=r.tp2.getText();
		String sid="";
		String sname="";
		String s3="true";
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/myproject?useSSL=TRUE","root","root");
			Statement st=con.createStatement();
			String q1="select * from register where user_name='"+s1+"'and password='"+s2+"'";
			ResultSet rs=st.executeQuery(q1);
			if(rs.next())
			{
			  if(s3.equals(rs.getString(11)))
			  {
				 card.show(cont,"student");
			     sid=rs.getString(1);
		       	sname=rs.getString(4);
			  }
			  else
				 JOptionPane.showMessageDialog(lga.b1,"Varification Required"); 
			}
			else
			{
				JOptionPane.showMessageDialog(lga.b1,"incorrect id password");
			}
		}
		catch(Exception e13)
		{
			System.out.println(e13);
		}
         st.ui.setText(sid);
         st.un.setText(sname);		
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/myproject?useSSL=false","root","root");
			Statement state=con.createStatement();
			String q1="select * from Courses";
			ResultSet rs=state.executeQuery(q1);
			st.li1.removeAllItems();
			st.li1.addItem("Course Name");
			while(rs.next())
			{
			     st.bind();	
				st.li1.addItem(rs.getString(1));
               			
			}
			con.close();
			
			
		}
		catch(Exception e3)
		{
			System.out.println(e3);
		}
	}
	if(e.getSource()==st1.b1||e.getSource()==ualr.b1)
	{
		card.show(cont,"student");
	}
	
	//save result
	
	if(e.getSource()==exr.b2)
	{
		String s1=exr.ui.getText();
		String s2=exr.un.getText();
		String s3=exr.course.getText();
		String s4=exr.Time.getText();
		String s5=exr.tq.getText();
		String s6=exr.aq.getText();
		String s7=exr.ca.getText();
		String s8=exr.wa.getText();
		String s9=exr.marks.getText();
		String s10=exr.totalmarks.getText();
		String s11=exr.percentage.getText();
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/myproject?useSSL=false","root","root");
			Statement st=con.createStatement();
			st.executeUpdate("insert into result values('"+s2+"','"+s1+"','"+s3+"','"+s4+"','"+s5+"','"+s6+"','"+s7+"','"+s8+"','"+s9+"','"+s10+"','"+s11+"')");
		
			
				System.out.println("save");
				card.show(cont,"student");

			con.close();
					
		}
		
		catch(Exception e11)
		{
			System.out.println(e11);
		}
		
		
	}
	
	if(e.getSource()==st.b1)
	{
		String s1=st.ui.getText();
		String s2="";
	
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/myproject?useSSL=TRUE","root","root");
			Statement st=con.createStatement();
			String q1="select * from register where user_id='"+s1+"'";
			ResultSet rs=st.executeQuery(q1);
			if(rs.next())
			{
			  
			  st1.tx1.setText(rs.getString(4));//name
	         st1.tx3.setText(rs.getString(6));//college name
		     st1.tx4.setText(rs.getString(5));//email
	         st1.tx5.setText(rs.getString(7));//contact
		      st1.ta.setText(rs.getString(8));//add	
		      s2=rs.getString(9);
		      st1.tx6.setText(rs.getString(2));
              card.show(cont,"studentdetails");
			}
			else
			{
				JOptionPane.showMessageDialog(lga.b1,"incorrect id password");
			}
			st1.ui.setText(s1);
			String[] arr=s2.split(" ",5);
			st1.ch2.setSelectedItem(arr[0]);
			st1.ch1.setSelectedItem(arr[1]);
			st1.ch3.setSelectedItem(arr[2]);
		}
	catch(Exception e14)
		{
			System.out.println(e14);
		}	
		
			
        
	}
if(e.getSource()==adh.b1||e.getSource()==mn1.b)
	{
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/myproject?useSSL=false","root","root");
			Statement st=con.createStatement();
			String q1="select * from Courses";
			ResultSet rs=st.executeQuery(q1);
			mn1.li1.removeAllItems();
			while(rs.next())
			{
			     mn1.bind();	
				mn1.li1.addItem(rs.getString(1));
               			
			}
	     	card.show(cont,"manage1");
			con.close();
			
			
		}
		catch(Exception e3)
		{
			System.out.println(e3);
		}
	}
	if(e.getSource()==mn1.b1||e.getSource()==mn2.b2)
	{
		String s1=(String)mn1.li1.getSelectedItem();//corse name
		mn2.l5.setText(""+s1);
		card.show(cont,"manage2");
		String s2=mn2.l5.getText();
		ve.li1.removeAllItems();
		upd.li1.removeAllItems();
		re.li1.removeAllItems();
		String str="";
		
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/myproject?useSSL=false","root","root");
			Statement st=con.createStatement();
			String q1="select * from "+s2+" ";
			ResultSet rs=st.executeQuery(q1);
			
			while(rs.next())
			{	
		        
				ve.bind();
				ve.li1.addItem(rs.getString(1));
				upd.bind();
				upd.li1.addItem(rs.getString(1));
				re.bind();
				re.li1.addItem(rs.getString(1));
				
               			
			}
			con.close();
			
			
		}
		catch(Exception e3)
		{
			System.out.println(e3);
		}
		
		try
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/myproject?useSSL=false","root","root");
		Statement st=con.createStatement();
		String q1="select * from Courses where Course_name='"+s1+"'";
		ResultSet rs=st.executeQuery(q1);
		if(rs.next())
		{
			
		  str=rs.getString(2);
		  String[] arr=str.split(":",3);
		  int t=Integer.parseInt(arr[1]);
		  mn2.tx2.setText("00");
          mn2.tx3.setText("0"+t); 
          mn2.tx4.setText("00"); 
          mn2.ch1.setSelectedItem(rs.getString(3));	  
		}
		 mn2.tx1.setText(s1);
	}
		catch(Exception e12)
		{
			System.out.println(e12);
		}
		
		

	}
	if(e.getSource()==mn1.b4||e.getSource()==rsub.b1||e.getSource()==us.b1||e.getSource()==vl.b4)
	{
		mn1.li1.removeAllItems();
		card.show(cont,"adminh");
	}
	//combobox
	
	if(e.getSource()==adh.b2||e.getSource()==rs.b1)
	{
		
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/myproject?useSSL=false","root","root");
			Statement st=con.createStatement();
			String q1="select * from Courses";
			ResultSet rs=st.executeQuery(q1);
			rsub.li1.removeAllItems();
			while(rs.next())
			{
			     rsub.bind();	
				rsub.li1.addItem(rs.getString(1));
               			
			}
	     	card.show(cont,"resultsub");
			con.close();

			
		}
		catch(Exception e3)
		{
			System.out.println(e3);
		}
		
	}
	if(e.getSource()==rsub.b2) //result subject admin
	{
	 card.show(cont,"result");
	 
	 String s1=(String)rsub.li1.getSelectedItem();
	  int rowCount=rs.model.getRowCount();
	  try{
			
Class.forName("com.mysql.cj.jdbc.Driver");
Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/myproject?usessl=false","root","root");
Statement st=con.createStatement();
String s11="select *from result where Course_name='"+s1+"'";
ResultSet rs1=st.executeQuery(s11);
//int rowCount=model.getRowCount();

while(rs1.next())
		{
			String UI=rs1.getString("user_id");
			String UN=rs1.getString("user_name");
			String TQ=rs1.getString("total_question");
			String AQ=rs1.getString("attampt_question");
			String Ca=rs1.getString("correct_ans");
			String Marks=rs1.getString("Marks");
			String Tmarks=rs1.getString("total_marks");
			String Per=rs1.getString("percentage");
			
			Object  data[]={UI,UN,TQ,AQ,Ca,Tmarks,Marks,Per};
			rs.model.addRow(data);
			
		}
		   for(int i=(rowCount-1);i>0;i--)
			{
				rs.model.removeRow(i);
			}
		con.close();
}
 	catch(Exception e12)
		{
			System.out.println(e12);
		}		
		
	}
	if(e.getSource()==mn1.b3)
	{
		card.show(cont,"add");
	}
	//combobox 
	
	if(e.getSource()==adh.b4||e.getSource()==u2.b1)
	{
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/myproject?useSSL=false","root","root");
			Statement st=con.createStatement();
			String q1="select * from register";
			ResultSet rs=st.executeQuery(q1);
			us.li1.removeAllItems();
			while(rs.next())
			{
			     us.bind();	
				us.li1.addItem(rs.getString(2));
               			
			}
	     	card.show(cont,"users");
			con.close();

			
			
		}
		catch(Exception e3)
		{
			System.out.println(e3);
		}
		
	}
	
	//results
	
	if(e.getSource()==us.b2||e.getSource()==alr.b1)
	{
		
		String s1=(String)us.li1.getSelectedItem();
		String s2="";
	
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/myproject?useSSL=TRUE","root","root");
			Statement st=con.createStatement();
			String q1="select * from register where user_name='"+s1+"'";
			ResultSet rs=st.executeQuery(q1);
			if(rs.next())
			{
			  u2.ui.setText(rs.getString(1));
			  u2.tx1.setText(rs.getString(4));//name
	         u2.tx3.setText(rs.getString(6));//college name
		     u2.tx4.setText(rs.getString(5));//email
	         u2.tx5.setText(rs.getString(7));//contact
		      u2.ta.setText(rs.getString(8));//add	
		      u2.tx8.setText(rs.getString(10));
			  u2.tx7.setText(rs.getString(9));
              card.show(cont,"user2");
			}
			u2.tx6.setText(s1);
			con.close();
		}
	catch(Exception e14)
		{
			System.out.println(e14);
		}
	}
	if(e.getSource()==u2.b2)
	{
		card.show(cont,"allresult");
		
		String s1=u2.ui.getText();
	  int rowCount=alr.model.getRowCount();
	  try{
			
Class.forName("com.mysql.cj.jdbc.Driver");
Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/myproject?usessl=false","root","root");
Statement st=con.createStatement();
String s11="select *from result where user_id='"+s1+"'";
ResultSet rs=st.executeQuery(s11);
//int rowCount=model.getRowCount();

while(rs.next())
		{
			String UI=rs.getString("user_id");
			String CO=rs.getString("Course_name");
			String Time=rs.getString("Time");
			String TQ=rs.getString("total_question");
			String AQ=rs.getString("attampt_question");
			String Ca=rs.getString("correct_ans");
			String Marks=rs.getString("Marks");
			String Tmarks=rs.getString("total_marks");
			String Per=rs.getString("percentage");
			
			Object  data[]={UI,CO,TQ,AQ,Ca,Tmarks,Marks,Per,Time};
			alr.model.addRow(data);
			
		}
		   for(int i=(rowCount-1);i>0;i--)
			{
				alr.model.removeRow(i);
			}
		con.close();
}
 	catch(Exception e12)
		{
			System.out.println(e12);
		}		
		
	}
	//results
	if(e.getSource()==st.b2)
	{
		card.show(cont,"uallresult");
	  String s1=st.ui.getText();
	  int rowCount=ualr.model.getRowCount();
	  try{
			
Class.forName("com.mysql.cj.jdbc.Driver");
Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/myproject?usessl=false","root","root");
Statement st=con.createStatement();
String s11="select *from result where user_id='"+s1+"'";
ResultSet rs=st.executeQuery(s11);
//int rowCount=model.getRowCount();

while(rs.next())
		{
			String UI=rs.getString("user_id");
			String CO=rs.getString("Course_name");
			String Time=rs.getString("Time");
			String TQ=rs.getString("total_question");
			String AQ=rs.getString("attampt_question");
			String Ca=rs.getString("correct_ans");
			String Wa=rs.getString("wrong_ans");
			String Marks=rs.getString("Marks");
			String Tmarks=rs.getString("total_marks");
			String Per=rs.getString("percentage");
			
			Object  data[]={UI,CO,TQ,AQ,Ca,Wa,Tmarks,Marks,Per,Time};
			ualr.model.addRow(data);
			
		}
		
			for(int i=(rowCount-1);i>0;i--)
			{
				ualr.model.removeRow(i);
			}
		con.close();
}
 	catch(Exception e12)
		{
			System.out.println(e12);
		}		
		
	}
	
	//update userdetail
	
	if(e.getSource()==st1.b2)
	{
		String s0=st.ui.getText();
		String s1=st1.tx1.getText();//name
		String s2=st1.tx3.getText();//college name
		String s3=st1.tx4.getText();//email
		String s4=st1.tx5.getText();//contact
		String s5=st1.tx6.getText();//username
		String s7=st1.ta.getText();//add	
		String s8="";//category
        if(st1.rb1.isSelected())
		s8=st1.rb1.getLabel();
        if(st1.rb2.isSelected())
		s8=st1.rb2.getLabel();
        if(st1.rb3.isSelected())
		s8=st1.rb3.getLabel();
	    String s9=(String)st1.ch2.getSelectedItem();//dob//date
		s9=s9+" "+st1.ch1.getSelectedItem();//month
		s9=s9+" "+st1.ch3.getSelectedItem();//year

try{
			
Class.forName("com.mysql.cj.jdbc.Driver");
Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/myproject?usessl=false","root","root");
Statement st=con.createStatement();
String s11="update register set student_name='"+s1+"', email_id='"+s3+"',college='"+s2+"',mobile_no='"+s4+"',address='"+s7+"',dob='"+s9+"',category='"+s8+"',user_name='"+s5+"' where user_id='"+s0+"'";
st.executeUpdate(s11);
        
    JOptionPane.showMessageDialog(st1.b2,"Data Updated"	);
	
		
		con.close();
		st1.tx1.setText("");//name
		st1.tx3.setText("");//college name
		st1.tx4.setText("");//email
		st1.tx5.setText("");//contact
	    st1.tx6.setText("");//username
		st1.ta.setText("");//add	
		

		}
		catch(Exception e12)
		{
			System.out.println(e12);
		}		
	}
	if(e.getSource()==st.b5||e.getSource()==exr.b1)//start exam
	{
		st.instruction.setText("");
    	ex.bg1.clearSelection();
    	ex.rb1.setSelected(false);
    	ex.rb2.setSelected(false);
    	ex.rb3.setSelected(false);
    	ex.rb4.setSelected(false);
		ex.l2.setText("0");
		ex.Total=1;
		ex.Remain=0;
		 q=1;
		int t=0;
		String str="";
		String s1=(String)st.li1.getSelectedItem();
		String qid="";
		String uid=st.ui.getText();
	   String uname=st.un.getText();
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/myproject?useSSL=TRUE","root","root");
			Statement st=con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_UPDATABLE);
			String q1="select * from "+s1+" ";
			ResultSet rs=st.executeQuery(q1);
			 if(rs.absolute(q))
			 {
				 
		     ex.question.setText(rs.getString(2));
		     ex.tx1.setText(rs.getString(3));
		     ex.tx2.setText(rs.getString(4));
		     ex.tx3.setText(rs.getString(5));
		     ex.tx4.setText(rs.getString(6));
			 ex.qid.setText(rs.getString(1));
			 
			 }
			 while(rs.next())
				 ex.Total++;
			 
			
			extraT=ex.Total; 
				 
		}
		card.show(cont,"exam");
		ex.cn.setText(s1);
		ex.qno.setText(""+q);
		ex.l3.setText(""+ex.Total);
		ex.ui.setText(uid);
		ex.un.setText(uname);
		ex.vari=true;
		
   try
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/myproject?useSSL=false","root","root");
		Statement st=con.createStatement();
		String q1="select * from Courses where Course_name='"+s1+"'";
		ResultSet rs=st.executeQuery(q1);
		if(rs.next())
		{
		  str=rs.getString(2);
		  String[] arr=str.split(":",3);
		  t=Integer.parseInt(arr[1]);      			
		}
	}
		catch(Exception e12)
		{
			System.out.println(e12);
		}
	final int examtime=t;	
	time =new Timer (1000,new ActionListener(){
	public void actionPerformed(ActionEvent e)
	{
		ex.ss.setText(String.valueOf("0"+sec));
		ex.mm.setText(String.valueOf("0"+min));
		ex.hh.setText("00");
		if(sec==60)
		{
			sec=0;
			min++;
			if(min==examtime)
			   {
			time.stop();
			
			//submit
			
		String s1=(String)st.li1.getSelectedItem();
		String Ans=ex.question.getText();
		String s2=ex.hh.getText();
		 s2=s2+":"+ex.mm.getText();
		 s2=s2+":"+ex.ss.getText();
		 String s3=""+extraT;
		 eachmarks=0;
		String s4=ex.ui.getText();
		String s5=ex.un.getText();
	 int aq1=Integer.parseInt(ex.l2.getText());	
		
		
	 String userAns="";	
	
          if(ex.rb1.isSelected()){
           userAns=ex.rb1.getText();
              }

          else if(ex.rb2.isSelected()){
           userAns=ex.rb2.getText();
              }

          else if(ex.rb3.isSelected()){
            userAns=ex.rb3.getText();
               }

          else if(ex.rb4.isSelected()){
             userAns=ex.rb4.getText();
               }
			   
	     try
	    	{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/myproject?useSSL=false","root","root");
			Statement st=con.createStatement();
			String q2="select * from "+s1+" where Question_name='"+Ans+"' and Answer='"+userAns+"'";
			ResultSet rs=st.executeQuery(q2);
			if(rs.next())
			{
				ex.mark=ex.mark+1;
			}
		
			 
            System.out.println(userAns);
            System.out.println(ex.Ans);
			System.out.println(ex.mark);
			 
			con.close();
		}
		catch(Exception e1)
		{
			System.out.println(e1);
		}
		
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/myproject?useSSL=false","root","root");
			Statement st=con.createStatement();
			String q1="select * from Courses where Course_name='"+s1+"'";
			ResultSet rs=st.executeQuery(q1);
			if(rs.next())
			{
			  eachmarks=Integer.parseInt(rs.getString(3));
			}
		exr.course.setText(s1);
		exr.Time.setText(s2);
		exr.tq.setText(s3);
		exr.aq.setText(ex.l2.getText());
		exr.ca.setText(""+ex.mark);
		exr.wa.setText(""+(aq1-ex.mark));
		exr.marks.setText(""+(eachmarks*ex.mark));
		exr.totalmarks.setText(""+(eachmarks*extraT));
		exr.percentage.setText(""+(((ex.mark*eachmarks)*100)/(eachmarks*extraT))+"%");
		exr.ui.setText(s4);
		exr.un.setText(s5);	 
			con.close();
		}
		catch(Exception e1)
		{
			System.out.println(e1);
		}
	
			//endsubmitcode
			
			
			card.show(cont,"examresult");
			sec=0;
			min=0;
			}
		}
		sec++;
	}
	});
	
	time.start();
    
	}
	
	if(e.getSource()==ex.b2)// next exam
	{
	  ex.vari=true;
	//ex.bg1.setSelected(ex.bg1.getSelection(),false);
	if(q<10) q++;
	
    else System.out.println("not");
	
		String s1=(String)st.li1.getSelectedItem();
		ex.qno.setText(""+q);
		//marks
		String Ans=ex.question.getText();
	
		String userAns="";	
	
          if(ex.rb1.isSelected()){
           userAns=ex.rb1.getText();
              }

          else if(ex.rb2.isSelected()){
           userAns=ex.rb2.getText();
              }

          else if(ex.rb3.isSelected()){
            userAns=ex.rb3.getText();
               }

          else if(ex.rb4.isSelected()){
             userAns=ex.rb4.getText();
               }
			   
	     try
	    	{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/myproject?useSSL=false","root","root");
			Statement st=con.createStatement();
			String q1="select * from "+s1+" where Question_name='"+Ans+"' and Answer='"+userAns+"'";
			ResultSet rs=st.executeQuery(q1);
			if(rs.next())
			{
				ex.mark=ex.mark+1;
			}
		
			 
            System.out.println(userAns);
            System.out.println(ex.Ans);
			System.out.println(ex.mark);
			 
			con.close();
		}
		catch(Exception e1)
		{
			System.out.println(e1);
		}
		
		
		//end
		
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/myproject?useSSL=TRUE","root","root");
			Statement st=con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_UPDATABLE);
			String q1="select * from "+s1+" ";
			ResultSet rs=st.executeQuery(q1);
			 if(rs.absolute(q))
			 {
		     ex.question.setText(rs.getString(2));
		     ex.tx1.setText(rs.getString(3));
		     ex.tx2.setText(rs.getString(4));
		     ex.tx3.setText(rs.getString(5));
		     ex.tx4.setText(rs.getString(6));
		     ex.qid.setText(rs.getString(1));
		     
			 }
			 	
			
			
			 //System.out.println(ex.Ans);
			
	 ex.bg1.clearSelection();
	ex.rb1.setSelected(false);
	ex.rb2.setSelected(false);
	ex.rb3.setSelected(false);
	ex.rb4.setSelected(false);
			 
		}
		catch(Exception e13)
		{
			System.out.println(e13);
		}	
		
		
		
	}
	
	if(e.getSource()==ex.b1) //previous exam
	{
		if(q>1)
	    q--;
	     else System.out.println("not");
		 ex.qno.setText(""+q);
		String s1=(String)st.li1.getSelectedItem();
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/myproject?useSSL=TRUE","root","root");
			Statement st=con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_UPDATABLE);
			String q1="select * from "+s1+" ";
			ResultSet rs=st.executeQuery(q1);
			 if(rs.absolute(q))
			 {
		     ex.question.setText(rs.getString(2));
		     ex.tx1.setText(rs.getString(3));
		     ex.tx2.setText(rs.getString(4));
		     ex.tx3.setText(rs.getString(5));
		     ex.tx4.setText(rs.getString(6));
			 ex.qid.setText(rs.getString(1));
			 }
		}
		catch(Exception e13)
		{
			System.out.println(e13);
		}	
	}
	
	if(e.getSource()==h2.b3)
	{
		card.show(cont,"home");
	}
	
	if(e.getSource()==adh.b3)
	{
		int a=JOptionPane.showConfirmDialog(adh.b3,"Are you really want to logout?","confirmation",JOptionPane.YES_NO_CANCEL_OPTION,JOptionPane.PLAIN_MESSAGE);
		if(a==0)
		card.show(cont,"LoginA");
	}
	if(e.getSource()==mn2.b1||e.getSource()==add.b2)
	{
		card.show(cont,"manage1");
	}
	if(e.getSource()==ex.b3)//submit
	{
		sec=0;
		min=0;
		eachmarks=0;
		// marks 
		
		String s1=(String)st.li1.getSelectedItem();
		String Ans=ex.question.getText();
		String s2=ex.hh.getText();
		 s2=s2+":"+ex.mm.getText();
		 s2=s2+":"+ex.ss.getText();
		 String s3=""+extraT;
		 String s4=ex.ui.getText();
		String s5=ex.un.getText();
		 
		 int aq1=Integer.parseInt(ex.l2.getText());
			  String userAns="";
		
		
          			  
	
          if(ex.rb1.isSelected()){
           userAns=ex.rb1.getText();
              }

          else if(ex.rb2.isSelected()){
           userAns=ex.rb2.getText();
              }

          else if(ex.rb3.isSelected()){
            userAns=ex.rb3.getText();
               }

          else if(ex.rb4.isSelected()){
             userAns=ex.rb4.getText();
               }
			   
	     try
	    	{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/myproject?useSSL=false","root","root");
			Statement st=con.createStatement();
			String q2="select * from "+s1+" where Question_name='"+Ans+"' and Answer='"+userAns+"'";
			ResultSet rs=st.executeQuery(q2);
			if(rs.next())
			{
				ex.mark=ex.mark+1;
			}
		
			 
            System.out.println(userAns);
            System.out.println(ex.Ans);
			System.out.println(ex.mark);
			 
			con.close();
		}
		catch(Exception e1)
		{
			System.out.println(e1);
		}
		
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/myproject?useSSL=false","root","root");
			Statement st=con.createStatement();
			String q1="select * from Courses where Course_name='"+s1+"'";
			ResultSet rs=st.executeQuery(q1);
			if(rs.next())
			{
			  eachmarks=Integer.parseInt(rs.getString(3));
               			
			}
			
		exr.course.setText(s1);
		exr.Time.setText(s2);
		exr.tq.setText(s3);
		exr.aq.setText(ex.l2.getText());
		exr.ca.setText(""+ex.mark);
		exr.wa.setText(""+(aq1-ex.mark));
		exr.marks.setText(""+(eachmarks*ex.mark));
		exr.totalmarks.setText(""+(eachmarks*extraT));
		exr.percentage.setText(""+(((ex.mark*eachmarks)*100)/(eachmarks*extraT))+"%");
		exr.ui.setText(s4);
		exr.un.setText(s5);
			 
			con.close();
		}
		catch(Exception e1)
		{
			System.out.println(e1);
		}
		//end marks 
		
		time.stop();
		card.show(cont,"examresult");
		
	}
	if(e.getSource()==r.b3)//resgister insert
	{
		String sid="";
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/myproject?useSSL=false","root","root");
			Statement st=con.createStatement();
			String q1="select * from register Order by user_id DESC";
			ResultSet rs=st.executeQuery(q1);
			if(rs.next())
			{
			 sid=rs.getString(1);
			 }
		}
		catch(Exception e15)
		{
			System.out.println(e15);
		}	
			 
		int id=Integer.parseInt(sid);
		id++;
		sid=""+id;
		String s1=r.tx1.getText();//name
		s1=s1+" "+r.tx2.getText();//name
		String s2=r.tx3.getText();//college name
		String s3=r.tx4.getText();//email
		String s4=r.tx5.getText();//contact
		String s5=r.tx6.getText();//username
		String s6=r.tp1.getText();//password
		String s7=r.ta.getText();//add	
		String s8="";//category
        if(r.rb1.isSelected())
		s8=r.rb1.getLabel();
        if(r.rb2.isSelected())
		s8=r.rb2.getLabel();
        if(r.rb3.isSelected())
		s8=r.rb3.getLabel();
	    String s9=(String)r.ch2.getSelectedItem();//dob//date
		s9=s9+" "+r.ch1.getSelectedItem();//month
		s9=s9+" "+r.ch3.getSelectedItem();//year
		String s10="false";
        		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/myproject?useSSL=false","root","root");
			Statement st=con.createStatement();
			st.executeUpdate("insert into register values('"+sid+"','"+s5+"','"+s6+"','"+s1+"','"+s3+"','"+s2+"','"+s4+"','"+s7+"','"+s9+"','"+s8+"','"+s10+"')");
		
			
				System.out.println("Register");

			con.close();
		r.tx1.setText("");//name
		r.tx2.setText("");//name
		r.tx3.setText("");//college name
		r.tx4.setText("");//email
		r.tx5.setText("");//contact
	    r.tx6.setText("");//username
		r.tp1.setText("");//password
		r.ta.setText("");//add	
        r.ui.setText("ID="+sid);			
		}
		
		catch(Exception e11)
		{
			System.out.println(e11);
		}
		
	}
	
	// delete course
	if(e.getSource()==mn1.b2)
	{
	String s1=(String)mn1.li1.getSelectedItem();
	
	try{
			
Class.forName("com.mysql.cj.jdbc.Driver");
Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/myproject?usessl=false","root","root");
Statement st=con.createStatement();
String s11="delete from Courses where Course_name='"+s1+"'";
st.executeUpdate(s11);
	
		con.close();
		
		}
		catch(Exception e12)
		{
			System.out.println(e12);
		}			
	
    try{
			
Class.forName("com.mysql.cj.jdbc.Driver");
Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/myproject?usessl=false","root","root");
Statement st=con.createStatement();
String s11="drop table "+s1+" ";
st.executeUpdate(s11);

JOptionPane.showMessageDialog(mn1.b2,"Course Deleted"	);
	
		con.close();
		
		}
		catch(Exception e12)
		{
			System.out.println(e12);
		}			
	}
	
	if(e.getSource()==lga.b1)//admin login
	{
		String s1=lga.tx2.getText();
		String s2=lga.tx1.getText();
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/myproject?useSSL=false","root","root");
			Statement st=con.createStatement();
			String q1="select * from admin where admin_id='"+s1+"'and password='"+s2+"'";
			ResultSet rs=st.executeQuery(q1);
			if(rs.next())
			{
			card.show(cont,"adminh");	
			}
			else
			{
				JOptionPane.showMessageDialog(null,"incorrect id password");
			}
			con.close();
		}
		catch(Exception e1)
		{
			System.out.println(e1);
		}
		
		lga.tx2.setText("Enter AdminName");
		lga.tx2.setForeground(Color.gray);
		
		lga.tx1.setText("Enter Password");
		lga.tx1.setForeground(Color.gray);
		
	}
	// add course
	if(e.getSource()==add.b1)
	{
		String s1=add.tx1.getText();
		String s2=add.tx2.getText();
		s2=s2+":"+add.tx3.getText();
		s2=s2+":"+add.tx4.getText();
		String s3=(String)add.ch1.getSelectedItem();
		
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/myproject?useSSL=false","root","root");
			Statement st=con.createStatement();
			String q1="insert into Courses values('"+s1+"','"+s2+"','"+s3+"')";
			st.executeUpdate(q1);
			con.close();
		}
		catch(Exception e2)
		{
			System.out.println(e2);
		}
		
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/myproject?useSSL=false","root","root");
			Statement st=con.createStatement();
			String q1="create table "+s1+"(Question_id VarChar(10), Question_name VarChar(500),option_1 VarChar(500),option_2 VarChar(500),option_3 VarChar(500),option_4 VarChar(500),Answer VarChar(30),Course_name  VarChar(100),Marks VarChar(30), Time VarChar(30))";
			st.executeUpdate(q1);
	     	JOptionPane.showMessageDialog(add.b1,"Course Added");
			con.close();
			mn1.li1.addItem(s1);
			add.tx1.setText("");
	        add.tx2.setText("");
	    	add.tx3.setText("");
            add.tx4.setText("");
		}
	
		catch(Exception e1)
		{
			System.out.println(e1);
		}
		
	}
	
}
}
class Home extends JPanel 
{
	JButton b1,b2;
	Home()
	{   
	setLayout(null);
	Font f1=new Font("Calibri",Font.BOLD,80);   
    Font f2=new Font("Calibri",Font.BOLD,30);   	
        setFont(f1);
		Icon ib1=new ImageIcon("help.PNG");
		Icon ib2=new ImageIcon("next.PNG");
		b1=new JButton(ib1);
		b1.setOpaque(false);
		b1.setContentAreaFilled(false);
		b1.setBorderPainted(false);
		b1.setBounds(80,450,200,90);
		b1.setFont(f2);
		b1.setBackground(Color.blue);
		add(b1);
		b2=new JButton(ib2);
		b2.setOpaque(false);
		b2.setContentAreaFilled(false);
		b2.setBorderPainted(false);
		b2.setBounds(540,450,200,90);
		b2.setFont(f2);
		b2.setBackground(Color.blue);
		add(b2);
		
	}
	ImageIcon i=new ImageIcon("homepage.JPG");
	public void paintComponent(Graphics g){
    Image im=i.getImage();
    g.drawImage(im,0,0,this);
	g.setColor(Color.black);
	g.drawString("  Online  Exam",120,320);
}
} 

class Home2 extends JPanel 
{
	Icon ib1=new ImageIcon("back.PNG");
	JButton b1,b2,b3;
	Home2()
	{   
	setLayout(null);
	Font f1=new Font("Comic Sans MS",Font.BOLD,30);   
        setFont(f1);
		b1=new JButton("ADMIN");
		b1.setBounds(690,500,380,65);
		b1.setFont(f1);
		b1.setBackground(Color.blue);
		b1.setForeground(Color.white);
		add(b1);
		b2=new JButton("USER");
		b2.setBounds(690,600,380,65);
		b2.setFont(f1);
		b2.setBackground(Color.blue);
		b2.setForeground(Color.white);
		add(b2);
		b3 =new JButton(ib1);
        b3.setSize(90,100);
        b3.setOpaque(false);
        b3.setContentAreaFilled(false);
        b3.setBorderPainted(false);
        b3.setLocation(100,800);
        add(b3);
		
	}
	ImageIcon i=new ImageIcon("homepage2.JPG");
	ImageIcon i2=new ImageIcon("lock1.PNG");
	
	public void paintComponent(Graphics g){
    Image im=i.getImage();
    Image im2=i2.getImage();
    g.drawImage(im,0,0,this);
    g.drawImage(im2,750,140,this);
	g.setColor(Color.black);
	
}
} 
class Regis extends JPanel implements ItemListener
 {   
     JList l1;
	 JButton b1,b2,b3;
	 JTextArea ta;
	 JLabel ui;
     String ss[]={"10th","12th","ug","pg"};
     JComboBox ch1,ch2,ch3,ch4;
     JRadioButton rb1,rb2,rb3;
	 ButtonGroup bg1;
     JPasswordField tp1,tp2;
	 JTextField tx1,tx2,tx3,tx4,tx5,tx6,tx7,tx8,tx9,tx10,tx11,tx12,tx13,tx14,tx15;
	 Font f1 =new Font("Comic Sans MS",Font.BOLD,17);
	 Font f2 =new Font("Algerian",Font.BOLD,30);
	 Color c6=new Color (177,14,173);
Regis()
{
	
	setLayout(null);
	Icon ib1=new ImageIcon("back.PNG");
	Icon ib2=new ImageIcon("login12.PNG");
	Icon ib3=new ImageIcon("register11.PNG");
	setFont(f1);
	//setTitle("  Registration form     ");
ui =new JLabel ("ID:  ");
ui.setSize(250,40);
ui.setFont(f1);
ui.setLocation(70,150);
add(ui);
	
JLabel sn =new JLabel ("STUDENT NAME:");
sn.setSize(250,40);
sn.setFont(f1);
sn.setLocation(70,200);
add(sn);
		
JLabel sr =new JLabel("COLLEGE NAME:");
sr.setSize(250,40);
sr.setFont(f1);
sr.setLocation(70,330);
add(sr); 

JLabel ei =new JLabel ("EMAIL ID:");
ei.setSize(200,40);
ei.setFont(f1);
ei.setLocation(550,200);
add(ei);

JLabel mn =new JLabel ("MOBILE NO:");
mn.setSize(250,40);
mn.setFont(f1);
mn.setLocation(550,330);
add(mn);

JLabel ad =new JLabel ("ADDRESS:");
ad.setSize(250,30);
ad.setFont(f1);
ad.setLocation(70,440);
add(ad);

tx1=new JTextField(10);
tx1.setSize(150,40);
tx1.setOpaque(false);
tx1.setFont(f1);
tx1.setLocation(80,250);
add(tx1);

tx2 =new JTextField(10);
tx2.setSize(150,40);
tx2.setOpaque(false);
tx2.setFont(f1);
tx2.setLocation(260,250);
add(tx2);

tx3 =new JTextField(15);
tx3.setSize(400,40);
tx3.setOpaque(false);
tx3.setFont(f1);
tx3.setLocation(80,380);
add(tx3);

tx4 =new JTextField(15);
tx4.setSize(320,40);
tx4.setFont(f1);
tx4.setOpaque(false);
tx4.setLocation(560,250);
add(tx4);

tx5 =new JTextField(15);
tx5.setSize(320,40);
tx5.setFont(f1);
tx5.setOpaque(false);
tx5.setLocation(560,380);
add(tx5);

tx6 =new JTextField(15);
tx6.setSize(200,40);
tx6.setFont(f1);
tx6.setOpaque(false);
tx6.setLocation(750,570);
add(tx6);

tx7 =new JTextField(15);
tx7.setSize(250,30);
tx7.setOpaque(false);
tx7.setFont(f1);
tx7.setLocation(1030,260);
add(tx7);
tp2 =new JPasswordField(15);
tp2.setSize(250,30);
tp2.setOpaque(false);
tp2.setFont(f1);
tp2.setLocation(1030,360);
add(tp2);
tp1 =new JPasswordField(15);
tp1.setSize(200,40);
tp1.setOpaque(false);
tp1.setFont(f1);
tp1.setLocation(750,650);
add(tp1);

ta =new JTextArea();
ta.setSize(800,80);
ta.setOpaque(false);
ta.setFont(f1);
ta.setLocation(80,480);
add(ta);

JLabel db =new JLabel ("BIRTH DATE:");
db.setSize(150,30);
db.setFont(f1);
db.setLocation(70,570);
add(db);

JLabel cs =new JLabel ("USERNAME");
cs.setSize(150,30);
cs.setFont(f1);
cs.setLocation(600,570);
add(cs);

JLabel p =new JLabel ("PASSWORD");
p.setSize(150,40);
p.setFont(f1);
p.setLocation(600,650);
add(p);

JLabel cst =new JLabel ("CATAGORY:");
cst.setSize(150,30);
cst.setFont(f1);
cst.setLocation(70,710);
add(cst);
String ss1[]={"Month","Jan","feb","March","April","May","June","July","August","Sep","Oct","Nov","Dec"};
String ss2[]={"Date","1","2","3","4","5","6","7","8","9","10","11","12","13","14","15","16","17","18","19","20","21","22","23","24","25","26","27","28","29","30","31"};
String ss3[]={"Year","1996","1997","1998","1999","2000","2001","2002","2003","2004","2005","2006","2007","2008","2009","2010","2011","2012","2013","2014","2015","2016","2017","2018","2019","2020","2021","2022"};
ch1 =new JComboBox(ss1);
ch1.setSize(140,40);
ch1.setFont(f1);
ch1.setLocation(250,620);
add(ch1);
ch2 =new JComboBox (ss2);

ch2.setSize(140,40);
ch2.setFont(f1);
ch2.setLocation(80,620);
add(ch2);
ch3 =new JComboBox (ss3);
ch3.setSize(140,40);
ch3.setFont(f1);
ch3.setLocation(400,620);
add(ch3);


bg1=new ButtonGroup();

rb1=new JRadioButton("MALE");
rb1.setFont(f1);
rb1.setSelectedIcon(ib3);
rb1.setContentAreaFilled(false);
rb1.setBounds(220,700,110,50);
bg1.add(rb1);
add(rb1);

rb2=new JRadioButton("FEMALE");
rb2.setFont(f1);
rb2.setContentAreaFilled(false);
rb2.setBounds(340,700,110,50);
bg1.add(rb2);
add(rb2);

rb3=new JRadioButton("OTHER");
rb3.setFont(f1);
rb3.setContentAreaFilled(false);
rb3.setBounds(460,700,110,50);
bg1.add(rb3);
add(rb3);

Color c1=new Color (119,119,119);
b1 =new JButton(ib2);
b1.setOpaque(false);
b1.setContentAreaFilled(false);
b1.setBorderPainted(false);
b1.setSize(250,100);
b1.setLocation(1030,420);
add(b1);

b3 =new JButton(ib3);
b3.setSize(200,85);
b3.setOpaque(false);
b3.setContentAreaFilled(false);
b3.setBorderPainted(false);
b3.setLocation(750,800);
add(b3);
b2 =new JButton(ib1);
b2.setSize(90,100);
b2.setOpaque(false);
b2.setContentAreaFilled(false);
b2.setBorderPainted(false);
b2.setLocation(100,850);
add(b2);
}
public void itemStateChanged(ItemEvent e12)
{
	
} 
ImageIcon i=new ImageIcon("homepage2.JPG");
ImageIcon i2=new ImageIcon("register.PNG");
public void paintComponent (Graphics g)
{
	Image im=i.getImage();
	Image im2=i2.getImage();
	Font f1 =new Font("Bauhaus93",Font.BOLD,20);
	 //Font f2 =new Font("Algerian",Font.BOLD,30);
	Font f2=new Font("Times New Roman",Font.BOLD,40);   
    g.drawImage(im,0,0,this);
    g.drawImage(im2,1200,480,this);
	g.setFont(f2);
	g.setColor(Color.black);
	Color c5=new Color (0,0,149);
	g.setColor(c5);
	g.setFont(f2);
	g.drawString(" SOFTWAVE TECHNOLOGY ",520,80);
	
	g.drawLine(0,100,1400,100);
	g.drawLine(1000,100,1000,900);
	g.setFont(f1);
    g.setColor(c6);
    g.fillRect(380,100,240,40);
	g.setColor(Color.white);
	g.drawString("REGISTRATION FORM",400,130);
	g.setColor(Color.blue);
    g.fillRect(1100,100,200,40);
	g.setColor(Color.black);
g.drawString("USER LOGIN",1120,130);	
g.drawString("User Name:",1030,250);		
g.drawString("Password",1030,350);	
g.drawString(" * If You Agree So Click On Register",70,780);
}

 }
class Login extends JPanel implements KeyListener
{
	JButton b1,b2,b3;
	JPasswordField tx1;
	JTextField tx2;
	Login()
	{   
	setLayout(null);
	     Icon ib1=new ImageIcon("back.PNG");
	     Icon ib2=new ImageIcon("login11.PNG");
	     Icon ib3=new ImageIcon("login.PNG");
		 
	    Font f1=new Font("Comic Sans MS",Font.BOLD,30);   
        setFont(f1);
		tx1=new JPasswordField("Enter Password",20);
		tx1.setBounds(690,600,380,65);
		tx1.setFont(f1);
		tx1.setBackground(Color.blue);
		tx1.setForeground(Color.gray);
		tx1.setEchoChar((char)0);
		add(tx1);
		tx1.addKeyListener(this);
		
		tx2=new JTextField("Enter UserName",20);
		tx2.setBounds(690,500,380,65);
		tx2.setFont(f1);
		tx2.setBackground(Color.blue);
		tx2.setForeground(Color.gray);
		add(tx2);
		tx2.addKeyListener(this);
		b1=new JButton(ib2);
		b1.setOpaque(false);
		b1.setContentAreaFilled(false);
		b1.setBorderPainted(false);
		b1.setBounds(780,720,200,70);
		add(b1);
		b2=new JButton(ib1);
		b2.setOpaque(false);
		b2.setContentAreaFilled(false);
		b2.setBorderPainted(false);
		b2.setBounds(100,820,90,90);
		add(b2);
		b3=new JButton(ib3);
		b3.setBounds(920,830,90,100);
		b3.setOpaque(false);
		b3.setContentAreaFilled(false);
		b3.setBorderPainted(false);
		add(b3);
	}
	public void keyReleased(KeyEvent e1)
	{
		if(tx2.isFocusOwner())
		{
		String s1=tx2.getText().trim();
		if(s1.equals(""))
		{
			tx2.setText("Enter UserName");
			tx2.setForeground(Color.gray);
		}	
	}
	
	if(tx1.isFocusOwner())
	{
	     String s1=tx1.getText().trim();
		if(s1.equals(""))
		{
			tx1.setText("Enter Password");
			tx1.setForeground(Color.gray);
			tx1.setEchoChar((char)0);
		}	
	}
	
	}
	public void keyPressed(KeyEvent e2)
	{
		if(tx2.isFocusOwner())
		{
		String s1=tx2.getText();
		if(s1.equals("Enter UserName"))
		{
			tx2.setText("");
			tx2.setForeground(Color.black);
		}
	}
	
	if(tx1.isFocusOwner())
		{
		String s1=tx1.getText();
		if(s1.equals("Enter Password"))
		{
			tx1.setEchoChar('*');
			tx1.setText("");
			tx1.setForeground(Color.black);
		}
	}
	
	}
	public void keyTyped(KeyEvent e3){}
	
	ImageIcon i=new ImageIcon("homepage2.JPG");
	ImageIcon i2=new ImageIcon("user.PNG");
	
	public void paintComponent(Graphics g){
    Image im=i.getImage();
	 Font f2=new Font("Times New Roman",Font.BOLD,40);   
    Image im2=i2.getImage();
    g.drawImage(im,0,0,this);
    g.drawImage(im2,750,200,this);
	g.setFont(f2);
	g.setColor(Color.black);
	g.drawString("USER LOGIN",740,130);
	g.drawString("Registration",640,880);
}
}
class LoginA extends JPanel implements KeyListener
{
	JButton b1,b2;
	JPasswordField tx1;
	JTextField tx2;
	LoginA()
	{   
	setLayout(null);
	    Icon ib1=new ImageIcon("back.PNG");
		 Icon ib2=new ImageIcon("login11.PNG");
	    Font f1=new Font("Comic Sans MS",Font.BOLD,30);   
        setFont(f1);
		tx1=new JPasswordField("Enter Password",20);
		tx1.setBounds(690,600,380,65);
		tx1.setFont(f1);
		tx1.setBackground(Color.blue);
		tx1.setForeground(Color.gray);
		tx1.setEchoChar((char)0);
		add(tx1);
		tx1.addKeyListener(this);
		tx2=new JTextField("Enter AdminName",20);
		tx2.setBounds(690,500,380,65);
		tx2.setFont(f1);
		tx2.setBackground(Color.blue);
		tx2.setForeground(Color.gray);
		add(tx2);
		tx2.addKeyListener(this);
		b1=new JButton(ib2);
		b1.setOpaque(false);
		b1.setContentAreaFilled(false);
		b1.setBorderPainted(false);
		b1.setBounds(780,750,200,70);
		add(b1);
		b2=new JButton(ib1);
		b2.setOpaque(false);
		b2.setContentAreaFilled(false);
		b2.setBorderPainted(false);
		b2.setBounds(100,820,90,90);
		add(b2);
	}
	public void keyReleased(KeyEvent e1)
	{
	if(tx2.isFocusOwner())
	{
	     String s1=tx2.getText().trim();
		if(s1.equals(""))
		{
			tx2.setText("Enter AdminName");
			tx2.setForeground(Color.gray);
		}	
	}
	
	if(tx1.isFocusOwner())
	{
	     String s1=tx1.getText().trim();
		if(s1.equals(""))
		{
			tx1.setText("Enter Password");
			tx1.setForeground(Color.gray);
			tx1.setEchoChar((char)0);
		}	
	}
	
	}
	public void keyPressed(KeyEvent e2)
	{
		if(tx2.isFocusOwner())
		{
		String s1=tx2.getText();
		if(s1.equals("Enter AdminName"))
		{
			tx2.setText("");
			tx2.setForeground(Color.black);
		}
	}
	
	if(tx1.isFocusOwner())
		{
		String s1=tx1.getText();
		if(s1.equals("Enter Password"))
		{
			tx1.setEchoChar('*');
			tx1.setText("");
			tx1.setForeground(Color.black);
		}
	}
	
	}
	public void keyTyped(KeyEvent e3){}
	
	ImageIcon i=new ImageIcon("homepage2.JPG");
	ImageIcon i2=new ImageIcon("admin.PNG");
	
	public void paintComponent(Graphics g){
    Image im=i.getImage();
	 Font f2=new Font("Times New Roman",Font.BOLD,40);   
    Image im2=i2.getImage();
    g.drawImage(im,0,0,this);
    g.drawImage(im2,720,200,this);
	g.setFont(f2);
	g.setColor(Color.black);
	g.drawString("ADMIN LOGIN",720,130);
	
}	
} 

class ADD extends JPanel
{
	JButton b1,b2;
	JComboBox ch1;
	JTextField tx1,tx2,tx3,tx4;
	Font f2=new Font("Times New Roman",Font.BOLD,20);
	Icon ib1=new ImageIcon("button.PNG");
	Icon ib2=new ImageIcon("back.PNG");
	ADD()
	{   
	setLayout(null);
	SwingConstants sc=new SwingConstants(){};	
 b1=new JButton("<html><body>ADD<br>COURSE</body></html>",ib1);
b1.setFont(f2);
b1.setHorizontalTextPosition(sc.CENTER);
b1.setForeground(Color.black);
b1.setOpaque(false);
b1.setContentAreaFilled(false);
b1.setBorderPainted(false);
b1.setSize(200,90);
b1.setLocation(750,700);
add(b1);

b2=new JButton(ib2);
b2.setSize(90,100);
b2.setOpaque(false);
b2.setContentAreaFilled(false);
b2.setBorderPainted(false);
b2.setLocation(100,830);
add(b2);

tx1=new JTextField(20);
tx1.setSize(450,50);
tx1.setFont(f2);
tx1.setLocation(620,400);
add(tx1);

tx2 =new JTextField(10);
tx2.setSize(60,40);
tx2.setFont(f1);
tx2.setLocation(720,500);
add(tx2);

tx3 =new JTextField(15);
tx3.setSize(60,40);
tx3.setFont(f1);
tx3.setLocation(820,500);
add(tx3);

tx4 =new JTextField(15);
tx4.setSize(60,40);
tx4.setFont(f1);
tx4.setLocation(920,500);
add(tx4);

String s1[]={"1","2","3","4","5"};
ch1 =new JComboBox(s1);
ch1.setSize(60,50);
ch1.setFont(f2);
ch1.setLocation(820,600);
add(ch1);

	}
	Font f1=new Font("Times New Roman",Font.BOLD,40);
	ImageIcon i=new ImageIcon("black.PNG");
	ImageIcon i2=new ImageIcon("addc.PNG");
	public void paintComponent(Graphics g){
    Image im=i.getImage();
    g.drawImage(im,0,0,this);
	 Image im2=i2.getImage();
    g.drawImage(im2,720,140,this);
	g.setFont(f1);
	g.setColor(Color.white);
	g.drawString("ADD COURSE",700,80);
	}	
}

class ppp
{
	public static void main(String...dfdf){
		AR f=new AR();	
		f.setVisible(true);
		f.setBounds(50,20,1800,1000);
		f.setResizable(true);
		f.setDefaultCloseOperation(f.EXIT_ON_CLOSE);
	}
}
 
 