import javax.swing.*;
 import java.awt.*;
 import java.awt.event.*;
 import java.sql.*;
import javax.swing.table.*;

class UAllresult extends JPanel 
{
	JLabel l1;
	JButton b1,b2;
	JTable j1;
	JScrollPane jsp;
	DefaultTableModel model;
	Icon ib0=new ImageIcon("back.PNG");
	String s1[]={"S No","Course Name","total Quest.","Attamted Ques","Correct Answer","Wrong Answer","Total Marks","Obtained Marks","Percentage","Time Taken"};
	Font f=new Font("",Font.BOLD,30);
	 UAllresult()
	 {
		setLayout(null);
		 l1=new JLabel("RESULT");
		add(l1);
		l1.setFont(f);
		l1.setForeground(Color.white);
		l1.setBounds(700,40,200,40);

b1 =new JButton(ib0);
b1.setSize(90,100);
b1.setOpaque(false);
b1.setContentAreaFilled(false);
b1.setBorderPainted(false);
b1.setLocation(80,830);
add(b1);
		
		model =new DefaultTableModel();
		model.setColumnIdentifiers(s1);
		model.addRow(s1);
		j1=new JTable(model);
		jsp=new JScrollPane(j1);
		jsp.setBounds(150,120,1500,700);
		j1.setBackground(Color.black);
		
		j1.setBounds(150,120,1500,700);
		j1.setBackground(Color.cyan);
		//j1.setEditable(false);
		//j1.setFont(f);
		j1.setBounds(150,120,1500,700);
	  //jsp=new JScrollPane(j1);
		add(jsp);
		
		
	
	}
	 public void paintComponent(Graphics g){
		ImageIcon i=new ImageIcon("black.PNG");
		Image im=i.getImage();
		g.drawImage(im,0,0,this);
	 }
}
