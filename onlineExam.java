import java.awt.*;
import java.sql.*;
import javax.swing.*;
import java.awt.event.*;
import javax.swing.table.*;
class FDemo extends JFrame implements ActionListener,ItemListener
{
	Container cn=getContentPane();
	CardLayout cd=new CardLayout(); 	
	
		User r;
		Home h;
		Login l;
		Regis s;
		Menu m;
		Main a;
		MCourses man;
		ACourses d;
		ECourses c;
		MUser mu;
		UserD ud;
        Result p;
		RResult cp;
		CResult cr;
		UWellcome w;
		SSoftwaves ss;
		Verification v;
		UserD2 ud2;
		UserD3 ud3;
		SResult sr;
		WResult wr;
		Help help;
		
	  JTabbedPane tb1;
      New n;
      View v1;
      Update u;
      Remove r1;
	  Timer time;	
	
         static int id = 0;
         static int q = 0;
		 static int marks = 0;
		 static int limit = 0;
		 static int T = 0;
		 static int eachmarks;
		 static int sec = 0;
         static int min = 0;
         static boolean v11 = false;
		 
	Font f2=new Font("Arial",Font.BOLD,29);
	FDemo()
	{
	
	    setTitle("Online Examination System");
	    setLayout(cd);
		h=new Home();
		r=new User();
		l=new Login();
		s=new Regis();
		m=new Menu();
		a=new Main();
		mu=new MUser();
		ud=new UserD();
		man=new MCourses();
		d=new ACourses();
		c=new ECourses();
		p=new Result();
		cp=new RResult();
		cr=new CResult();
		w=new UWellcome();
		ss=new SSoftwaves();
		v=new Verification();
		ud2=new UserD2();
		ud3=new UserD3();
		sr=new SResult();
		wr=new WResult();
		help=new Help();
		
		tb1=new JTabbedPane();
		n=new New();
		v1=new View();
		u=new Update();
		r1=new Remove();
		
		c.add("New",n);
		c.add("View",v1);
		c.add("Update",u);
		c.add("Remove",r1);
		
	   add("Home",h);		
	   add("User",r);
	   add("Login",l);
	   add("Regis",s);		
	   add("Menu",m);		
	   add("Main",a);		
	   add("MUser",mu);		
	   add("UserD",ud);		
	   add("MCourses",man);		
	   add("ACourses",d);		
	   add("ECourses",c);		
	   add("Result",p);		
	   add("RResult",cp);		
	   add("CResult",cr);		
	   add("UWellcome",w);		
	   add("SSoftwaves",ss);		
	   add("Verification",v);		
	   add("UserD2",ud2);		
	   add("UserD3",ud3);		
	   add("SResult",sr);		
	   add("WResult",wr);
       add("Help",help);	
	   
	 Font f1=new Font("Arial",Font.BOLD,30);
	 setFont(f1);

      help.b1.addActionListener(this);
	  h.b2.addActionListener(this);//help button
	  h.b1.addActionListener(this);
	  a.b1.addActionListener(this);
	  a.b2.addActionListener(this);
	  a.b3.addActionListener(this);
	  l.b2.addActionListener(this);
	  l.b1.addActionListener(this);
	  r.b1.addActionListener(this);
	  r.b2.addActionListener(this);
	  r.b3.addActionListener(this);
      r.b4.addActionListener(this);//user reset button
	  m.b1.addActionListener(this);
	  m.b2.addActionListener(this);
	  m.b4.addActionListener(this);
	  m.b5.addActionListener(this);
	  m.b6.addActionListener(this);
	  m.b3.addActionListener(this);
	  s.b1.addActionListener(this);
	  s.b3.addActionListener(this);
	  man.b2.addActionListener(this);
	  man.b3.addActionListener(this);
	  man.b1.addActionListener(this);
	  man.b4.addActionListener(this);
	  d.b1.addActionListener(this);
	  d.b2.addActionListener(this);
	  c.b1.addActionListener(this);
	  c.b2.addActionListener(this);
	  mu.b2.addActionListener(this);
	  mu.b1.addActionListener(this);
	  ud.b1.addActionListener(this);
	  ud.b2.addActionListener(this);
	  cp.b2.addActionListener(this);
	  cp.b1.addActionListener(this);
	  cr.b1.addActionListener(this);
	  p.b1.addActionListener(this);
	  w.b4.addActionListener(this);
	  w.b2.addActionListener(this);
	 // w.b8.addActionListener(this);
	  w.b3.addActionListener(this);
	  w.b1.addActionListener(this);
	  v.b1.addActionListener(this);
	  v.b2.addActionListener(this);
	  v.b3.addActionListener(this);
	  v.b4.addActionListener(this);
	  ud2.b2.addActionListener(this);
	  ud3.b2.addActionListener(this);
	  ud3.b1.addActionListener(this);
	  ss.b2.addActionListener(this);
	  ss.b3.addActionListener(this);
	  ss.b4.addActionListener(this);
	  sr.b1.addActionListener(this);
	  sr.b2.addActionListener(this);
	  wr.b1.addActionListener(this);
	  c.n.b1.addActionListener(this);
	  c.r1.b1.addActionListener(this);
	  c.u.b1.addActionListener(this);
	  c.v1.ch1.addItemListener(this);
	  c.u.ch1.addItemListener(this);
	  c.r1.ch1.addItemListener(this);
	  
    }
	
	public void  itemStateChanged(ItemEvent e)
	{
		String s1=c.v1.ch1.getSelectedItem();
          String course=c.l9.getText();
			 try
            {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/online","root","root");
            Statement st=con.createStatement();
			String q="select * from	"+course+" where Question_id='"+s1+"'";
			
            ResultSet rs=st.executeQuery(q);
        if(rs.next())
        {
		     c.v1.tx1.setText(""+rs.getString(2));
		    c.v1.tx2.setText(""+rs.getString(3));
		    c.v1.tx3.setText(""+rs.getString(4));
		    c.v1.tx4.setText(""+rs.getString(5));
		    c.v1.tx5.setText(""+rs.getString(6));
		    c.v1.l5.setText(""+rs.getString(7));
        }
		c.ch1.removeAll();
			}
	       catch(Exception e1)
	       {
		   System.out.println(e1);
	      } 
		  String s2=c.u.ch1.getSelectedItem();
			 try
            {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/online","root","root");
            Statement st=con.createStatement();
			String q="select * from	"+course+" where Question_id='"+s2+"'";
			
            ResultSet rs=st.executeQuery(q);
        if(rs.next())
        {
		    c.u.tx1.setText(""+rs.getString(2));
		    c.u.tx2.setText(""+rs.getString(3));
		    c.u.tx3.setText(""+rs.getString(4));
		    c.u.tx4.setText(""+rs.getString(5));
		    c.u.tx5.setText(""+rs.getString(6));
        }
			}
	       catch(Exception e1)
	       {
		   System.out.println(e1);
	       }
		  String s3=c.r1.ch1.getSelectedItem();
			 try
            {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/online","root","root");
            Statement st=con.createStatement();
			String q="select * from	"+course+" where Question_id='"+s3+"'";
			
            ResultSet rs=st.executeQuery(q);
        if(rs.next())
        {
		    c.r1.tx1.setText(""+rs.getString(2));
		    c.r1.tx2.setText(""+rs.getString(3));
		    c.r1.tx3.setText(""+rs.getString(4));
		    c.r1.tx4.setText(""+rs.getString(5));
		    c.r1.tx5.setText(""+rs.getString(6));
		    c.r1.l5.setText(""+rs.getString(7));
        }
			}
	       catch(Exception e1)
	       {
		   System.out.println(e1);
	      } 
	}
   public void actionPerformed(ActionEvent e)
   {
	   if(e.getSource()==h.b2)
	   {
		  cd.show(cn,"Help");
	   }
	    if(e.getSource()==h.b1)
		 {
			 cd.show(cn,"Main");
		 }
		 if(e.getSource()==a.b1)
		 {
			 cd.show(cn,"Login");
		 }  
		 if(e.getSource()==a.b2)
		 {
			 cd.show(cn,"User");
		 }
		 if(e.getSource()==c.b2)
		 {
			  int y=JOptionPane.showConfirmDialog(c.b2,"Save Successfully","confirmation",JOptionPane.YES_NO_CANCEL_OPTION,JOptionPane.PLAIN_MESSAGE);
			 if(y==0)
			 cd.show(cn,"MCourses");
		 }	 
		 if(e.getSource()==a.b3 || e.getSource() == help.b1)
		 {
			 cd.show(cn,"Home");
		 }
		 if(e.getSource()==l.b2||e.getSource()==r.b2)
		 {
			 cd.show(cn,"Main");
		 }
		 if(e.getSource()==m.b3)
		 {
			 int y=JOptionPane.showConfirmDialog(w.b3,"Are you really want to logout?","confirmation",JOptionPane.YES_NO_CANCEL_OPTION,JOptionPane.PLAIN_MESSAGE);
			 if(y==0)
			 cd.show(cn,"Main");
		 }
		 if(e.getSource()==r.b3)
		 {
			 cd.show(cn,"Regis");
			 
		 }
		 if(e.getSource()==cp.b2)
		 {
			 cd.show(cn,"Menu");
			 
		 }
		 if(e.getSource()==ud3.b2||e.getSource()==wr.b1)
		 {
			 cd.show(cn,"UWellcome");
			 
		 }
		 if(e.getSource()==m.b1)
		 {
			 cd.show(cn,"MCourses");
			 man.ch1.removeAll();
		 try
		 {
			 Class.forName("com.mysql.cj.jdbc.Driver");
             Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/online","root","root");
              Statement st=con.createStatement();
			  String q="select * from Course";
        ResultSet rs=st.executeQuery(q);
		
            man.ch1.add("Select Course");
        while(rs.next())
        {
            man.ch1.add(rs.getString(1));
        }
       }
      catch(Exception e1)
	  {
		  System.out.println(e1);
	  }
}
		 
		 if(e.getSource()==s.b3)
		 {
			 cd.show(cn,"User");
			 
		 } 
		 if(e.getSource()==man.b2||e.getSource()==mu.b2||e.getSource()==m.b2||e.getSource()==v.b2||e.getSource()==ud2.b2)
		 {
			 cd.show(cn,"Menu");
			 
		 }
		 if(e.getSource()==man.b1)
		 {
			 cd.show(cn,"ACourses");
			 
		 }
		  if(e.getSource()==r.b4)
		 {
			 r.tx1.setText("");
			 r.tx2.setText("");
			 
		 }
//MCourses  MCourses  MCourses  MCourses  MCourses  MCourses  MCourses  MCourses  MCourses  MCourses  MCourses  MCourses  MCourses  MCourses  MCourses  MCourses  MCourses  
		 if(e.getSource()==man.b4)
		 {
			 String s1=man.ch1.getSelectedItem();
			 c.l9.setText(s1);
			 c.tx1.setText(s1);
			 
			try
           {
			Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/online","root","root");
            Statement st=con.createStatement();
			String q="select * from "+s1+" ";
            ResultSet rs=st.executeQuery(q);
		    c.v1.ch1.removeAll();
		    c.u.ch1.removeAll();
		    c.r1.ch1.removeAll();
        while(rs.next())
		{
            c.v1.ch1.add(rs.getString(1));
            c.u.ch1.add(rs.getString(1));
            c.r1.ch1.add(rs.getString(1));
        }
		cd.show(cn,"ECourses");
	   }
      catch(Exception e1)
	  {
		  System.out.println(e1);
	  }
} 

		 if(e.getSource()==d.b1)
		 {
			 String s1=d.tx1.getText();
			 String s3=d.tx2.getText();
			 s3=s3+""+d.tx3.getText();
			 s3=s3+""+d.tx4.getText();
			 String s2=d.ch1.getSelectedItem();
		 try
            {
            Class.forName("com.mysql.cj.jdbc.Driver");
             Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/online","root","root");
              Statement st=con.createStatement();
             st.executeUpdate("insert into Course values('"+s1+"','"+s3+"','"+s2+"')");
			 man.ch1.add(s1);
			 JOptionPane.showMessageDialog(null,"succcessfully  ADD");
             con.close();	
	        }
     catch(Exception e1)
	  {
		System.out.println(e1);
	   }
	   
	   	 String course=d.tx1.getText();
		 try
            {
            Class.forName("com.mysql.cj.jdbc.Driver");
             Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/online","root","root");
              Statement st=con.createStatement();
             st.executeUpdate("create table "+course+"(Question_id varchar(10), Question_name varchar(5000),option_1 varchar(500),option_2 varchar(500),option_3 varchar(500),option_4 varchar(500),Answer varchar(30),Course_name  varchar(100),Marks varchar(30), Time varchar(30))");
			 man.ch1.add(s1);
             con.close();	
	        }
     catch(Exception e1)
	  {
		System.out.println(e1);
	  }
}	 
		
		 if(e.getSource()==d.b2)
		 {
			 cd.show(cn,"MCourses");
			 
		 }
		 
		 if(e.getSource()==c.b1)
		 {
			 cd.show(cn,"MCourses");
			 
		 }
		 
         if(e.getSource()==m.b4)
		 {
		  mu.ch1.removeAll();
			 cd.show(cn,"MUser");
			 v.ch1.removeAll();
		 try
		 {
			 Class.forName("com.mysql.cj.jdbc.Driver");
             Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/online","root","root");
              Statement st=con.createStatement();
			  String q="select * from regis";
        ResultSet rs=st.executeQuery(q);
		       mu.ch1.add("Select");
        while(rs.next())
        {
            mu.ch1.add(rs.getString(1));
        }
	}
      catch(Exception e1)
	  {
		  System.out.println(e1);
	  }
}
//USer  USer  USer  USer  USer  USer  USer  USer  USer  USer  USer  USer  USer  USer  USer  USer  USer  USer  USer  
		 if(e.getSource()==mu.b1||e.getSource()==p.b1)
		 {
			 String s1=mu.ch1.getSelectedItem();
			 try
            {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/online","root","root");
            Statement st=con.createStatement();
			String q="select * from	regis where USERNAME='"+s1+"'";
			
            ResultSet rs=st.executeQuery(q);
        if(rs.next())
        {
			 cd.show(cn,"UserD");
			 // String s11
		    ud.tx1.setText(""+rs.getString(1));
		    ud.tx2.setText(""+rs.getString(2));
		    ud.tx3.setText(""+rs.getString(3));
		    ud.tx5.setText(""+rs.getString(6));
		    ud.tx6.setText(""+rs.getString(7));
		    ud.tx7.setText(""+rs.getString(8));
		    ud.tx8.setText(""+rs.getString(9));
		    ud.l12.setText(""+rs.getString(4));
		    ud.l13.setText(""+rs.getString(11));
		    // ud.ch1.setSelectedItem(""+rs.getString(4));
        }
	}
	       catch(Exception e1)
	       {
		   System.out.println(e1);
	      }  
}
		 
	if(e.getSource()==ud.b1)
	{
		
	String s1=ud.tx1.getText();
	int Countrow=p.model.getRowCount();
	  try
	  {
			
Class.forName("com.mysql.cj.jdbc.Driver");
Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/online?usessl=false","root","root");
Statement st=con.createStatement();
String s11="select * from Result where Id='"+s1+"'";
ResultSet rs=st.executeQuery(s11);
//int rowCount=model.getRowCount();

while(rs.next())
		{
	          String ID=rs.getString("id");
			String Course=rs.getString("Course_name");
			String Time=rs.getString("Time");
			String TotalQ=rs.getString("totalQ");
			String AttemptQ=rs.getString("attemptQ");
			String CorrectQ=rs.getString("correctQ");
			String WorngQ=rs.getString("wrongans");
			String Marks=rs.getString("Marks");
			String Totalm=rs.getString("total_marka");
			String Per=rs.getString("parcentage");
			
			Object  data[]={ID,Course,TotalQ,AttemptQ,CorrectQ,WorngQ,Totalm,Marks,Per,Time};
			p.model.addRow(data);
			
		}
		
			for(int i=(Countrow-1);i>0;i--)
			{
				p.model.removeRow(i);
			}
			 cd.show(cn,"Result");
		    con.close();
      }
 	catch(Exception e12)
		{
			System.out.println(e12);
		}		
		
}
	
			 if(e.getSource()==m.b2)
			 {
			 cp.ch1.removeAll();
		 try
		 {
			 Class.forName("com.mysql.cj.jdbc.Driver");
             Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/online","root","root");
             Statement st=con.createStatement();
			 String q="select * from Course";
             ResultSet rs=st.executeQuery(q);
             cp.ch1.add("Select Course");
           while(rs.next())
           {
			 cd.show(cn,"RResult");
             cp.ch1.add(rs.getString(1));
          }
	       }
      catch(Exception e1)
	  {
		  System.out.println(e1);
	  }		 
}
	  
     if(e.getSource()==cr.b1)
		 {
		cd.show(cn,"RResult"); 
		 }
		 
        if(e.getSource()==cp.b1)
		 {
		     String s1=cp.ch1.getSelectedItem();
			 cr.l3.setText(s1);
      	int Countrow=p.model.getRowCount();
	  try
	  {
Class.forName("com.mysql.cj.jdbc.Driver");
Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/online?usessl=false","root","root");
Statement st=con.createStatement();
String s11="select * from Result where course_name='"+s1+"'";
ResultSet rs=st.executeQuery(s11);
//int rowCount=model.getRowCount();

while(rs.next())
		{
			 cd.show(cn,"CResult");
			String ID=rs.getString("id");
			String Course=rs.getString("Course_name");
			String Time=rs.getString("Time");
			String TotalQ=rs.getString("totalQ");
			String AttemptQ=rs.getString("attemptQ");
			String CorrectQ=rs.getString("correctQ");
			String WorngQ=rs.getString("wrongans");
			String Marks=rs.getString("Marks");
			String Totalm=rs.getString("total_marka");
			String Per=rs.getString("parcentage");
			
			Object  data[]={ID,Course,TotalQ,AttemptQ,CorrectQ,WorngQ,Totalm,Marks,Per,Time};
			cr.model.addRow(data);
		}
		
			for(int i=(Countrow-1);i>0;i--)
			{
				cr.model.removeRow(i);
			}
		con.close();
}
 	catch(Exception e12)
		{
			System.out.println(e12);
		}		
}

		 if(e.getSource()==ud.b2)
		 {
			 cd.show(cn,"MUser");
		 
		 }
		 
//User Verify  User Verify  User Verify  User Verify  User Verify  User Verify  User Verify  User Verify  User Verify  User Verify  User Verify  User Verify  User Verify  User Verify  User Verify  User Verify  User Verify  User Verify  
		 if(e.getSource()==r.b1)
		 {
			 String s1=r.tx1.getText();
			 String s2=r.tx2.getText();
			 String s3="true";
			  try
            {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/online","root","root");
            Statement st=con.createStatement();
			String q="select * from regis where USERNAME='"+s1+"'and UPASS='"+s2+"'";
            ResultSet rs=st.executeQuery(q);
			if(rs.next())
			{
               if(s3.equals(rs.getString(10)))
			   {
			     cd.show(cn,"UWellcome");
				 w.l2.setText(s1);
			     // sid=rs.getString(1);
		       	// sname=rs.getString(4);
			   }
			  else
				 JOptionPane.showMessageDialog(null,"Varification Required"); 			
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
			 w.ch1.removeAll();
		 try
		 {
			 Class.forName("com.mysql.cj.jdbc.Driver");
             Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/online","root","root");
              Statement st=con.createStatement();
			  String q="select * from Course";
              ResultSet rs=st.executeQuery(q);
			  w.ch1.add("Select Course");
        while(rs.next())
        {
            w.ch1.add(rs.getString(1));
        }
		
	}
      catch(Exception e1)
	  {
		  System.out.println(e1);
	  }
}

	if(e.getSource()==w.b4)
		 {
			 String s1=w.ch1.getSelectedItem();
			 
		 }
		 
		if(e.getSource()==w.b3)
		 {
			 int y=JOptionPane.showConfirmDialog(w.b3,"Are you really want to logout?","confirmation",JOptionPane.YES_NO_CANCEL_OPTION,JOptionPane.PLAIN_MESSAGE);
			 if(y==0)
			 cd.show(cn,"User");
			 
		 }
		 
		if(e.getSource()==m.b5)
		 {
			 cd.show(cn,"Verification");
		 try
		 {
			 Class.forName("com.mysql.cj.jdbc.Driver");
             Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/online","root","root");
              Statement st=con.createStatement();
			  String q="select * from regis";
        ResultSet rs=st.executeQuery(q);
			 v.ch1.removeAll();
        while(rs.next())
        {
			
            v.ch1.add(rs.getString(1));
        }
		
	}
      catch(Exception e1)
	  {
		  System.out.println(e1);
	  }
	
}  
//regis regis regis regis regis regis regis regis regis regis regis regis regis regis regis regis regis regis regis regis regis regis regis regis regis regis 
		 if(e.getSource()==s.b1)
		 {
			 String uid="";
			 try
            {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/online","root","root");
            Statement st=con.createStatement();
			String q="Select * from	regis ORDER BY U_ID DESC LIMIT 1";
            ResultSet rs=st.executeQuery(q);
        if(rs.next())
        {
			uid=rs.getString(11);
		}
		}
      catch(Exception e1)
	  {
		  System.out.println(e1);
	  }
			 
		   int id=Integer.parseInt(uid);
		    id++;
            // System.out.println(id);  			
			 String s1=s.tx1.getText();
			 String s2=s.tx2.getText();
			 String s3=s.tx3.getText();
			 s3=s3+" "+s.tx4.getText();
			 String s4=s.tx5.getText();
			 String s5=s.tx6.getText();
			 String s6=s.tx7.getText();
			 String s7=s.tx8.getText();
			 String t1=(String)s.ch1.getSelectedItem();
			 t1=t1+" "+(String)s.ch2.getSelectedItem();
			 t1=t1+" "+(String)s.ch3.getSelectedItem();
			 String s11="";
         if(s.cb1.isSelected())
		 {
			 s11=s.cb1.getLabel();
		 }			 
		 if(s.cb2.isSelected())
		 {
			 s11=s.cb2.getLabel();
		 }			 
		 if(s.cb3.isSelected())
		 {
			 s11=s.cb3.getLabel();
			 
		 }	
				 try
				{
				Class.forName("com.mysql.cj.jdbc.Driver");
				 Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/online","root","root");
				  Statement st=con.createStatement();
				 st.executeUpdate("insert into regis values('"+s1+"','"+s2+"','"+s3+"','"+t1+"','"+s11+"','"+s4+"','"+s5+"','"+s6+"','"+s7+"','false','"+id+"')");
				 con.close();	
				}
			catch(Exception e1)
		  {
			System.out.println(e1);
		   }
    
			 JOptionPane.showMessageDialog(null,"You have registered succcessfully");
			 s.tx1.setText("");
			 s.tx2.setText("");
			 s.tx3.setText("");
			 s.tx4.setText("");
			 s.tx5.setText("");
			 s.tx6.setText("");
			 s.tx7.setText("");
			 s.tx8.setText("");
  		
}
		
	if(e.getSource()==l.b1)
	{
			 String s1=l.tx1.getText();
			 String s2=l.tx2.getText();
			  try
            {
            Class.forName("com.mysql.cj.jdbc.Driver");
             Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/online","root","root");
              Statement st=con.createStatement();
			  String q="select * from Admin where Uname='"+s1+"'and Upass='"+s2+"'";
             ResultSet rs=st.executeQuery(q);
			 if(rs.next())
			 cd.show(cn,"Menu");
		
			 else
			 {
			 JOptionPane.showMessageDialog(null,"increact username and pass");
             con.close();	
		  l.tx1.setText("");
		  l.tx2.setText("");
			 }
	        }
	       catch(Exception e1)
	       {
		   System.out.println(e1);
	      }
}

	 if(e.getSource()==m.b6)
	 {
		 String s1=JOptionPane.showInputDialog("New Password");
			  try
            {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/online","root","root");
            Statement st=con.createStatement();
			String q="Update Admin set Upass='"+s1+"'";
			  
            st.executeUpdate(q);
             con.close();	
	        }
	       catch(Exception e1)
	       {
		   System.out.println(e1);
	      }
}

	 //verification  UserD2 UserD2 UserD2 UserD2 verificatiodn  verification  verification  verification  verification  verification  verification  verification  verification  verification  verification  verification  verification  verification  verification  verification  
	 if(e.getSource()==v.b1)
	 {
		 String s1=v.ch1.getSelectedItem();

		    try
            {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/online","root","root");
            Statement st=con.createStatement();
			String q="select * from	regis where USERNAME='"+s1+"'";
			
            ResultSet rs=st.executeQuery(q);
        if(rs.next())
        {
			 cd.show(cn,"UserD2");
		    ud2.tx1.setText(""+rs.getString(1));
		    ud2.tx2.setText(""+rs.getString(2));
		    ud2.tx3.setText(""+rs.getString(3));
		    ud2.tx5.setText(""+rs.getString(6));
		    ud2.tx6.setText(""+rs.getString(7));
		    ud2.tx7.setText(""+rs.getString(8));
		    ud2.tx8.setText(""+rs.getString(9));
		    ud2.l12.setText(""+rs.getString(4));
		    ud2.l13.setText(""+rs.getString(11));
        }
			}
	       catch(Exception e1)
	       {
		   System.out.println(e1);
	      } 
}

	 //verification  verificatiodn  verification  verification  verification  verification  verification  verification  verification  verification  verification  verification  verification  verification  verification  verification  verification  
		 if(e.getSource()==v.b3)
	 {
		 String s1=v.ch1.getSelectedItem();
			  try
            {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/online","root","root");
            Statement st=con.createStatement();
			String q="Delete from regis where USERNAME='"+s1+"'";
            st.executeUpdate(q);
			v.ch1.removeAll();
			JOptionPane.showMessageDialog(v.b3,"Delete Successfully");
             con.close();	
	        }
	       catch(Exception e1)
	       {
		   System.out.println(e1);
	      }
}
//verify   verify   verify   verify   verify   verify   verify   verify   verify   verify   verify   verify   verify   verify   verify   
	 if(e.getSource()==v.b4)
	 {
		String s1=v.ch1.getSelectedItem();
		String s2="true";
		try
		{
			
Class.forName("com.mysql.cj.jdbc.Driver");
Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/online?usessl=false","root","root");
Statement st=con.createStatement();
String s11="update regis set verification='"+s2+"' where USERNAME='"+s1+"'";
st.executeUpdate(s11);
    JOptionPane.showMessageDialog(null,"Varified");
		con.close();
	}
		catch(Exception e12)
		{
			System.out.println(e12);
		}			
}

	 if(e.getSource()==man.b3)
	 {
		 String s1=man.ch1.getSelectedItem();
			  try
            {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/online","root","root");
            Statement st=con.createStatement();
			String q="Delete from Course where COURSE='"+s1+"'";
            st.executeUpdate(q);
			JOptionPane.showMessageDialog(v.b3,"Delete Successfully");
		    man.ch1.remove(s1);
             con.close();	
	        }
	       catch(Exception e1)
	       {
		   System.out.println(e1);
	      }
		  try
            {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/online","root","root");
            Statement st=con.createStatement();
			String q="Drop table "+s1+" ";
            st.executeUpdate(q);
            con.close();	
	        }
	       catch(Exception e1)
	       {
		   System.out.println(e1);
	      }
}

	 if(e.getSource()==w.b1)
	 {
		 String s1=r.tx1.getText();
		 String s2="";
			try
            {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/online","root","root");
            Statement st=con.createStatement();
			String q="select * from	regis where USERNAME='"+s1+"'";
			
            ResultSet rs=st.executeQuery(q);
        if(rs.next())
        {
			 cd.show(cn,"UserD3");
		    ud3.tx1.setText(""+rs.getString(1));
		    ud3.tx2.setText(""+rs.getString(2));
		    ud3.tx3.setText(""+rs.getString(3));
		    ud3.tx5.setText(""+rs.getString(6));
		    ud3.tx6.setText(""+rs.getString(7));
		    ud3.tx7.setText(""+rs.getString(8));
		    ud3.tx8.setText(""+rs.getString(9));
		    ud3.l13.setText(""+rs.getString(11));
        }
			}
	       catch(Exception e1)
	       {
		   System.out.println(e1);
	      } 
		  // String[] arr=s2.split(" ",5);
			// ud3.ch2.setSelectedItem(arr[0]);
			// ud3.ch1.setSelectedItem(arr[1]);
			// ud3.ch3.setSelectedItem(arr[2]);
}
    	 
	if(e.getSource()==c.n.b1)
		{
			String s1=c.n.tx1.getText();
			String s2=c.n.tx2.getText();
			String s3=c.n.tx3.getText(); 
			String s4=c.n.tx4.getText();
			String s5=c.n.tx5.getText();
			String s6=c.n.tx6.getText();
			String s7=c.n.ch1.getSelectedItem();
			String s8="";
			String s9="";
			String s10="";
		     // String s8=man.ch1.getSelectedItem();
				String course=c.l9.getText(); 
				 
				 try
				{
				Class.forName("com.mysql.cj.jdbc.Driver");
				 Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/online","root","root");
				 Statement st=con.createStatement();
				 st.executeUpdate("insert into "+course+" values('"+s6+"','"+s1+"','"+s2+"','"+s3+"','"+s4+"','"+s5+"','"+s7+"','"+s8+"','"+s9+"','"+s10+"')");
				 con.close();	
				}
			catch(Exception e1)
		  {
			System.out.println(e1);
		   }
    
			 JOptionPane.showMessageDialog(null,"Saved succcessfully");
			 c.n.tx1.setText("");
			 c.n.tx2.setText("");
			 c.n.tx3.setText("");
			 c.n.tx4.setText("");
			 c.n.tx5.setText("");
			 c.n.tx6.setText("");
			 String course11=c.l9.getText();
			try
           {
			 Class.forName("com.mysql.cj.jdbc.Driver");
             Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/online","root","root");
              Statement st=con.createStatement();
			  String q="select * from "+course11+" ";
        ResultSet rs=st.executeQuery(q);
		c.u.ch1.removeAll();
		c.v1.ch1.removeAll();
        while(rs.next())
        {
            c.v1.ch1.add(rs.getString(1));
            c.u.ch1.add(rs.getString(1));
            c.r1.ch1.add(rs.getString(1));
        }
		   }
		catch(Exception e1)
		  {
			System.out.println(e1);
		   }
 }
		 
	  if(e.getSource()==c.u.b1)
	  {
		  String s6=c.u.ch1.getSelectedItem();
		  String s7=c.u.ch2.getSelectedItem();
		  String s1=c.u.tx1.getText();
		  String s2=c.u.tx2.getText();
		  String s3=c.u.tx3.getText();
		  String s4=c.u.tx4.getText();
		  String s5=c.u.tx5.getText();
		  String s8="";
		  String s9="";
		  String s10="";
		  String course=c.l9.getText();
		  
		  
		    try
            {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/online","root","root");
            Statement st=con.createStatement();
			String q="update "+course+" set Question_name='"+s1+"', option_1='"+s2+"',option_2='"+s3+"',option_3='"+s4+"',option_4='"+s5+"',Answer='"+s7+"' where Question_id='"+s6+"'";
            st.executeUpdate(q);			
			

             con.close();
           JOptionPane.showMessageDialog(null,"Update succcessfully");	
		   c.u.tx1.setText(" ");
		   c.u.tx2.setText(" ");
		   c.u.tx3.setText(" ");
		   c.u.tx4.setText(" ");
		   c.u.tx5.setText(" ");
	        }
	       catch(Exception e1)
	       {
		   System.out.println(e1);
	      }
}
	  
             if(e.getSource()==c.r1.b1)
			 {
		 String s1=c.r1.ch1.getSelectedItem();
		 String course=c.l9.getText();
			  try
            {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/online","root","root");
            Statement st=con.createStatement();
			String q="Delete from "+course+" where Question_id='"+s1+"'";
            st.executeUpdate(q);
			JOptionPane.showMessageDialog(null,"Remove Successfully");
		    c.r1.ch1.remove(s1);
             con.close();	
	        }
	       catch(Exception e1)
	       {
		   System.out.println(e1);
	      }
}
	
      if(e.getSource()==ud3.b1)
	  {
		  String id=ud3.l13.getText();
		 String s1=ud3.tx1.getText();
			 String s2=ud3.tx2.getText();
			 String s3=ud3.tx3.getText();
			 s3=s3+" "+ud3.tx4.getText();
			 String s4=ud3.tx5.getText();
			 String s5=ud3.tx6.getText();
			 String s6=ud3.tx7.getText();
			 String s7=ud3.tx8.getText();
			 String t1=(String)ud3.ch1.getSelectedItem();
			 t1=t1+" "+(String)ud3.ch2.getSelectedItem();
			 t1=t1+" "+(String)ud3.ch3.getSelectedItem();
			 String s11="";
         if(ud3.cb1.isSelected())
		 {
			 s11=ud3.cb1.getLabel();
		 }		
		 
		 if(ud3.cb2.isSelected())
		 {
			 s11=ud3.cb2.getLabel();
		 }	
		 
		 if(ud3.cb3.isSelected())
		 {
			 s11=ud3.cb3.getLabel();
			 
		 }
		    try
            {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/online","root","root");
            Statement st=con.createStatement();
			String q="update regis set USERNAME='"+s1+"',UPASS='"+s2+"',NAME='"+s3+"',DOB='"+t1+"',GENDER='"+s11+"',MOBILE='"+s4+"',EMAIL='"+s5+"',COLLEGE='"+s6+"',ADDRESS='"+s7+"',verification='true' where U_ID='"+id+"'";
			
            st.executeUpdate(q);
             con.close();
           JOptionPane.showMessageDialog(null,"Update succcessfully");	
		   c.u.tx1.setText(" ");
		   c.u.tx2.setText(" ");
		   c.u.tx3.setText(" ");
		   c.u.tx4.setText(" ");
		   c.u.tx5.setText(" ");
	        }
	       catch(Exception e1)
	       {
		   System.out.println(e1);
	      }
}

	  if(e.getSource()==sr.b2)
	  {
		  
			 cd.show(cn,"UWellcome");
	  }
//Swt Exam Swt Exam Swt Exam Swt Exam Swt Exam Swt Exam Swt Exam Swt Exam Swt Exam Swt Exam Swt Exam Swt Exam Swt Exam Swt Exam 
    if(e.getSource()==w.b4)
    {
		ss.b.clearSelection();
    	ss.cb1.setSelected(false);
    	ss.cb2.setSelected(false);
    	ss.cb3.setSelected(false);
    	ss.cb4.setSelected(false);
		ss.l13.setText("0");
		ss.Total=1;
		ss.Remain=0;
	    String s11="";
		String qid="";
		// String uid=st.ui.getText();
	   // String uname=st.un.getText();
	   int x=0;
	    q=1;
	    String s1=w.ch1.getSelectedItem();
			try
             {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/online?useSSL=TRUE","root","root");
			Statement st=con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_UPDATABLE);
			String q1="select * from "+s1+" ";
			ResultSet rs=st.executeQuery(q1);
			 if(rs.absolute(q))
			 {
		     ss.tx1.setText(rs.getString(2));
		     ss.tx2.setText(rs.getString(3));
		     ss.tx3.setText(rs.getString(4));
		     ss.tx4.setText(rs.getString(5));
		     ss.tx5.setText(rs.getString(6));
			 ss.l9.setText(rs.getString(1));
			 ss.l10.setText(w.l2.getText());
			 }
			while(rs.next())
			{
				 ss.Total++;
				limit++;
			}
			 T=ss.Total;
			 
			 cd.show(cn,"SSoftwaves");
			 ss.l2.setText(s1);
			 ss.l3.setText(""+ss.Total);
			 }
       catch(Exception e1)
		{
			System.out.println(e1);
		}
			 
    try
	 {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/online","root","root");
		Statement st=con.createStatement();
		String q1="select * from Course where COURSE='"+s1+"'";
		ResultSet rs=st.executeQuery(q1);
		if(rs.next())
		{
		  s11=rs.getString(2);
		  String []arr=s11.split(":",3);
		  x=Integer.parseInt(arr[1]); 
          // System.out.println("timer ka time "+arr[1]);		  
		}
	}
		catch(Exception e12)
		{
			System.out.println(e12);
		}
//Timer  Timer  Timer  Timer  Timer  Timer  Timer  Timer  Timer  Timer  Timer  Timer  Timer  Timer  Timer  Timer  Timer  Timer  Timer  Timer  Timer  Timer  Timer  
	
	final int Etime=x;	
	time=new Timer (1000,new ActionListener()
	{
	public void actionPerformed(ActionEvent e)
	{
		ss.tx6.setText(String.valueOf(""+sec));
		ss.tx7.setText(String.valueOf("0"+min));
		ss.tx9.setText("00");
		if(sec==60)
		{
			sec = 0;
			min++;
			if(min==Etime)
			   {
			time.stop();
			
			// submit
		String s1=w.ch1.getSelectedItem();
			
		 String s2=ss.tx6.getText();
		 s2=s2+":"+ss.tx7.getText();
		 s2=s2+":"+ss.tx9.getText();
		 String s3=""+T;
		 eachmarks=0;
		 
		String s4=ss.l9.getText();
		String s5=ss.l10.getText();
		String Q=ss.tx1.getText();
	 int aq1=Integer.parseInt(ss.l13.getText());	
				
		
	 String Ans="";	
	
          if(ss.cb1.isSelected()) Ans=ss.cb1.getText();

          else if(ss.cb2.isSelected())   Ans=ss.cb2.getText();

          else if(ss.cb3.isSelected())   Ans=ss.cb3.getText();

          else if(ss.cb4.isSelected())   Ans=ss.cb4.getText();
		  try
	    	{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/online","root","root");
			Statement st=con.createStatement();
			String q2="select * from "+s1+" where Question_name='"+Q+"' and Answer='"+Ans+"'";
			ResultSet rs=st.executeQuery(q2);
			if(rs.next())
			{
				marks=marks+1;
			}
            System.out.println(Ans);
            System.out.println(ss.Q);
			System.out.println(marks);
			 
			con.close();
		}
		catch(Exception e1)
		{
			System.out.println(e1);
		}
		
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/online","root","root");
			Statement st=con.createStatement();
			String q1="select * from Course where COURSE='"+s1+"'";
			
			ResultSet rs=st.executeQuery(q1);
			if(rs.next())
			{
			  eachmarks=Integer.parseInt(rs.getString(3));
			  // System.out.println(eachmarks);
			}
		sr.s2.setText(s1);
		sr.s3.setText(s2);
		sr.s4.setText(s3);
		sr.s5.setText(ss.l13.getText());
		sr.s6.setText(""+marks);
		sr.s7.setText(""+(aq1-marks));
		sr.s8.setText(""+(eachmarks*marks));
		sr.s9.setText(""+(eachmarks*marks));
		sr.s10.setText(""+(((marks*eachmarks)*100)/(eachmarks*T))+"%");
		sr.s11.setText(s4);
	     sr.s12.setText(s5);	 
			// con.close();
		}
		catch(Exception e1)
		{
			System.out.println(e1);
		}
	
			//endsubmitcode
			
			
			cd.show(cn,"SResult");
			sec=0;
			min=0;
			}
		}
		sec++;
	}
	});
	
	time.start();
    
	}	   
//Swt Exam Swt Exam Swt Exam Swt Exam Swt Exam Swt Exam Swt Exam Swt Exam Swt Exam Swt Exam Swt Exam Swt Exam Swt Exam Swt Exam  Swt Exam  Swt Exam  Swt Exam 

		  if(e.getSource()==ss.b2 &&q<=limit)
		  {
			  if(q<=limit)q++;
	          else 
			  {
				System.out.println("not a question");
			  }
		          ss.l11.setText(""+q);
			  // System.out.println(q);
			  String s1=w.ch1.getSelectedItem();
			  String Q=ss.tx1.getText();//ANS ANS ANS ANS ANS ANS ANS ANS ANS ANS ANS 
			  String Ans="";	
	
          if(ss.cb1.isSelected())           Ans=ss.cb1.getText();

          else if(ss.cb2.isSelected())      Ans=ss.cb2.getText();

          else if(ss.cb3.isSelected())      Ans=ss.cb3.getText();

          else if(ss.cb4.isSelected())      Ans=ss.cb4.getText();
		try
	    	{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/online","root","root");
			Statement st=con.createStatement();
			String q1="select * from "+s1+" where Question_name='"+Q+"' and Answer='"+Ans+"'";
			ResultSet rs=st.executeQuery(q1);
			if(rs.next())
			{
				marks=marks+1;
			}
            System.out.println(Ans);
            System.out.println(ss.Q);
			System.out.println(marks);
			 
			con.close();
		}
		catch(Exception e1)
		{
			System.out.println(e1);
		}
			
			try
             {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/online?useSSL=TRUE","root","root");
			Statement st=con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_UPDATABLE);
			String q1="select * from "+s1+" ";
			ResultSet rs=st.executeQuery(q1);
			 if(rs.absolute(q))
			 {
		     ss.tx1.setText(rs.getString(2));
		     ss.tx2.setText(rs.getString(3));
		     ss.tx3.setText(rs.getString(4));
		     ss.tx4.setText(rs.getString(5));
		     ss.tx5.setText(rs.getString(6));
			 ss.l9.setText(rs.getString(1));
			 ss.l10.setText(w.l2.getText());
			 
			 }
			 
			 }
       catch(Exception e1)
		{
			System.out.println(e1);
		}	
    ss.b.clearSelection();
	ss.cb1.setSelected(false);
	ss.cb2.setSelected(false);
	ss.cb3.setSelected(false);
	ss.cb4.setSelected(false);		
		  
	  }	if(e.getSource()==ss.b3)
		  {
			  if(q>1)q--;
	        else System.out.println("not a question");
		      ss.l11.setText(""+q);
			  System.out.println(q);
			  String s1=w.ch1.getSelectedItem();
			try
             {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/online?useSSL=TRUE","root","root");
			Statement st=con.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE,ResultSet.CONCUR_UPDATABLE);
			String q1="select * from "+s1+" ";
			ResultSet rs=st.executeQuery(q1);
			 if(rs.absolute(q))
			 {
		     ss.tx1.setText(rs.getString(2));
		     ss.tx2.setText(rs.getString(3));
		     ss.tx3.setText(rs.getString(4));
		     ss.tx4.setText(rs.getString(5));
		     ss.tx5.setText(rs.getString(6));
			 ss.l9.setText(rs.getString(1));
			 ss.l10.setText(w.l2.getText());
			 
			 }
			 
			 }
       catch(Exception e1)
		{
			System.out.println(e1);
		}			 
	  }
	  
//save Result  save Result  save Result  save Result  save Result  save Result  save Result  save Result  save Result  save Result  save Result  save Result  save Result  save Result  save Result  save Result  
 if(e.getSource()==sr.b1)
 {
	 JOptionPane.showMessageDialog(null,"Thank you\n Your result saved succcessfully ");
	 
		String s1=sr.s12.getText();
		String s2=sr.s2.getText();
		String s3=sr.s3.getText();
		String s4=sr.s4.getText();
		String s5=sr.s5.getText();
		String s6=sr.s6.getText();
		String s7=sr.s7.getText();
		String s8=sr.s8.getText();
		String s9=sr.s9.getText();
		String s10=sr.s10.getText();
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/online","root","root");
			Statement st=con.createStatement();
			st.executeUpdate("insert into Result values('"+s1+"','"+s2+"','"+s3+"','"+s4+"','"+s5+"','"+s6+"','"+s7+"','"+s8+"','"+s9+"','"+s10+"')");
		 
			
				System.out.println("save");
				// card.show(cont,"student");
	        cd.show(cn,"UWellcome");

			con.close();
					
		}
		
		catch(Exception e11)
		{
			System.out.println(e11);
		}
	}
	
	
//WResult button
// if(e.getSource()==w.b8)
// {
	//cd.show(cn,"WResult");
// }
 if(e.getSource()==w.b2)
	{
	  String s123=sr.s12.getText();
	  int Countrow=wr.model.getRowCount();
	  try
	  {
			
Class.forName("com.mysql.cj.jdbc.Driver");
Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/online","root","root");
Statement st=con.createStatement();
String s11="select * from Result where Id='"+s123+"'";
ResultSet rs=st.executeQuery(s11);

while(rs.next())
		{
			String ID=rs.getString("id");
			String Course=rs.getString("Course_name");
			String Time=rs.getString("Time");
			String TotalQ=rs.getString("totalQ");
			String AttemptQ=rs.getString("attemptQ");
			String CorrectQ=rs.getString("correctQ");
			String WorngQ=rs.getString("wrongans");
			String Marks=rs.getString("Marks");
			String Totalm=rs.getString("total_marka");
			String Per=rs.getString("parcentage");
			
		    cd.show(cn,"WResult");
			Object  data[]={ID,Course,TotalQ,AttemptQ,CorrectQ,WorngQ,Totalm,Marks,Per,Time};
			wr.model.addRow(data);
}
			for(int i=(Countrow-1);i>0;i--)
			{
				wr.model.removeRow(i);
			}
		con.close();
       }
 	catch(Exception e12)
		{
			System.out.println(e12);
		}		
		
}
//submit succcessfully  submit succcessfully  submit succcessfully  submit succcessfully  submit succcessfully  submit succcessfully  submit succcessfully  submit succcessfully  submit succcessfully  submit succcessfully  submit succcessfully  submit succcessfully  submit succcessfully  submit succcessfully  submit succcessfully  
	if(e.getSource()==ss.b4)
	{
		String s1=w.ch1.getSelectedItem();
		String Q=ss.tx1.getText();
		String s2=ss.tx6.getText();
		 s2=s2+":"+ss.tx7.getText();
		 s2=s2+":"+ss.tx9.getText();
		 String s3=""+T;
		 String s4=ss.l9.getText();
		String s5=ss.l10.getText();
		int aq1=Integer.parseInt(ss.l13.getText());
		String Ans="";
		sec=0;
		min=0;
		eachmarks=0;
		 
          if(ss.cb1.isSelected())  Ans=ss.cb1.getText();

          else if(ss.cb2.isSelected()) Ans=ss.cb2.getText();

          else if(ss.cb3.isSelected())Ans=ss.cb3.getText();

          else if(ss.cb4.isSelected())Ans=ss.cb4.getText();
			   
	     try
	    	{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/online","root","root");
			Statement st=con.createStatement();
			String q2="select * from "+s1+" where Question_name='"+Q+"' and Answer='"+Ans+"'";
			ResultSet rs=st.executeQuery(q2);
			if(rs.next())
			{
				marks=marks+1;
			}
			 
            System.out.println(Ans);
            System.out.println(Q);
			System.out.println(marks);
			 
			con.close();
		}
		catch(Exception e1)
		{
			System.out.println(e1);
		}
		
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/online","root","root");
			Statement st=con.createStatement();
			String q1="select * from Course where COURSE='"+s1+"'";
			ResultSet rs=st.executeQuery(q1);
			if(rs.next())
			{
			  eachmarks=Integer.parseInt(rs.getString(3));
               			
			}
			
		sr.s2.setText(s1);
		sr.s3.setText(s2);
		sr.s4.setText(s3);
		sr.s5.setText(ss.l13.getText());
		sr.s6.setText(""+marks);
		sr.s7.setText(""+(aq1-marks));
		sr.s8.setText(""+(eachmarks*marks));
		sr.s9.setText(""+(eachmarks*marks));
		sr.s10.setText(""+(((marks*eachmarks)*100)/(eachmarks*T))+"%");
		sr.s11.setText(s4);
	     sr.s12.setText(s5);	
			con.close();
		}
		catch(Exception e1)
		{
			System.out.println(e1);
		}
		time.stop();
		cd.show(cn,"SResult");
		
	 }
    }	 
 }
 
class onlineExam
{
  public static void main(String []ar)
  {
    FDemo f=new FDemo();
    f.setVisible(true);
    f.setSize(1200,750);
    f.setLocation(150,20);
    //f.setBounds(10,10,1510,800);
  }
}

