import javax.swing.*;
import java.awt.*;
import java.sql.*;
import javax.swing.table.*;
class Result extends JPanel
{
	JLabel l,l2,l3;
	JButton b1;
	DefaultTableModel model;
	
Result()
{
    setLayout(null);
    Font f2=new Font("Arial",Font.BOLD,17);
	setFont(f2);
	
	Font f3=new Font("Britannic Bold",Font.BOLD,35);
	setFont(f3);

    Color c=new Color(114,149,196);
    l=new JLabel("RESULT");
    l.setBounds(500,05,230,40);
	l.setFont(f3);
	l.setForeground(Color.red);
	add(l);
	
	l2=new JLabel("Username :");
    l2.setBounds(470,30,100,40);
	l2.setFont(f2);
	l2.setForeground(Color.white);
	add(l2);
	
	l3=new JLabel();
    l3.setBounds(520,30,100,40);
	l3.setFont(f2);
	l3.setForeground(Color.white);
	add(l3);
String column[]={"S.NO","course","Total Q","Attempted Q","Correct Q","Wrong Q","Total Mark","Mark Obtained","Parcentage","time Taken"};
model=new DefaultTableModel();
model.setColumnIdentifiers(column);
model.addRow(column);
JTable t=new JTable(model);
t.setBounds(40,60,400,400);
t.setBackground(Color.black);
t.setForeground(Color.cyan);
JScrollPane j=new JScrollPane(t);
j.setSize(900,570);
j.setLocation(60,90);
add(j);

         SwingConstants sc=new SwingConstants(){};
         ImageIcon i= new ImageIcon("m5.png");
         b1=new JButton("BACK",i); 
         b1.setBounds(950,580,200,80);
         b1.setHorizontalTextPosition(sc.CENTER);
         b1.setForeground(Color.gray);
         b1.setOpaque(false);
         b1.setFont(f2);
         b1.setContentAreaFilled(false);
         b1.setBorderPainted(false);
         add(b1);

   }
public void paintComponent(Graphics g)
{
	ImageIcon m=new ImageIcon("lg.jpg");
	Image i=m.getImage();
	g.drawImage(i,0,0,this);
}
}