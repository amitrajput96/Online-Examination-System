import javax.swing.*;
import java.awt.*;
import java.sql.*;
import javax.swing.table.*;
class CResult extends JPanel
{
	JLabel l,l2,l3;
	DefaultTableModel model;
	JButton b1;
	
CResult()
{
    setLayout(null);
    Font f3=new Font("Arial",Font.BOLD,23);
	setFont(f3);
	
	Font f2=new Font("Arial",Font.BOLD,20);
	setFont(f2);
	
    Color c=new Color(114,149,196);
    l=new JLabel("COURSE RESULT");
    l.setBounds(380,10,230,40);
	l.setFont(f3);
	l.setForeground(Color.white);
	add(l);
	
	l2=new JLabel("Course Name :");
    l2.setBounds(340,50,200,40);
	l2.setFont(f2);
	l2.setForeground(Color.white);
	add(l2);
	
	l3=new JLabel();
    l3.setBounds(500,50,200,40);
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
         b1.setForeground(Color.black);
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