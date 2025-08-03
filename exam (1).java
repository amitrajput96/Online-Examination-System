import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

class exam extends JPanel implements ItemListener
{
	JLabel l1,l2,l3,l4,cn,un,ui,hh,mm,ss,qno,qid,rq,aq;
	ButtonGroup bg1;
	JButton b1,b2,b3;
	JTextArea question;
	JTextField tx1,tx2,tx3,tx4;
	JRadioButton rb1,rb2,rb3,rb4;
	Icon ib1=new ImageIcon("previous.PNG");
	Icon ib2=new ImageIcon("next1.PNG");
	Icon ib3=new ImageIcon("submit.PNG");
	Timer time;
	int min=0;
	int sec=0;
  static int mark=0;
  static int Total=1; 
  static int Remain=0;
  static String Ans="";
 static  boolean vari=false;
	
	Font f1 =new Font("Comic Sans MS",Font.BOLD,18);
	Font f2 =new Font("Comic Sans MS",Font.BOLD,60);
	Font f3 =new Font("Comic Sans MS",Font.BOLD,25);
	exam()
	{
		setLayout(null);

ui =new JLabel ("ID:  ");
ui.setSize(250,30);
ui.setFont(f3);
ui.setForeground(Color.red);
ui.setLocation(70,80);
add(ui);

un =new JLabel ("UN:  ");
un.setSize(250,30);
un.setFont(f3);
un.setForeground(Color.red);
un.setLocation(70,40);
add(un);

cn =new JLabel ("hh");//course name
cn.setSize(300,80);
cn.setFont(f2);
cn.setForeground(Color.white);
cn.setLocation(900,20);
add(cn);

b1 =new JButton(ib1);
b1.setSize(150,70);
b1.setOpaque(false);
b1.setContentAreaFilled(true);
b1.setBorderPainted(false);
b1.setLocation(400,700);
add(b1);

b2 =new JButton(ib2);
b2.setSize(60,70);
b2.setOpaque(false);
b2.setContentAreaFilled(true);
b2.setBorderPainted(false);
b2.setLocation(700,700);
add(b2);

b3 =new JButton(ib3);
b3.setSize(150,60);
b3.setOpaque(false);
b3.setContentAreaFilled(false);
b3.setBorderPainted(false);
b3.setLocation(1450,400);
add(b3);
		
question=new JTextArea();
question.setSize(800,150);
question.setFont(f1);
question.setEditable(false);
question.setLocation(200,180);
add(question);

tx1=new JTextField(400);
tx1.setSize(700,30);
tx1.setFont(f1);
tx1.setEditable(false);
tx1.setOpaque(false);
tx1.setLocation(200,350);
add(tx1);

tx2 =new JTextField(10);
tx2.setSize(700,30);
tx2.setFont(f1);
tx2.setEditable(false);
tx2.setOpaque(false);
tx2.setLocation(200,410);
add(tx2);

tx3 =new JTextField(15);
tx3.setSize(700,30);
tx3.setFont(f1);
tx3.setEditable(false);
tx3.setOpaque(false);
tx3.setLocation(200,470);
add(tx3);

tx4 =new JTextField(15);
tx4.setSize(700,30);
tx4.setFont(f1);
tx4.setEditable(false);
tx4.setOpaque(false);
tx4.setLocation(200,530);
add(tx4);

bg1=new ButtonGroup();

rb1=new JRadioButton("option 1");
rb1.setFont(f1);
rb1.setSelectedIcon(ib3);
rb1.setContentAreaFilled(true);
rb1.setBounds(160,600,100,50);
bg1.add(rb1);
add(rb1);

rb2=new JRadioButton("option 2");
rb2.setFont(f1);
rb2.setContentAreaFilled(true);
rb2.setBounds(310,600,100,50);
bg1.add(rb2);
add(rb2);

rb3=new JRadioButton("option 3");
rb3.setFont(f1);
rb3.setContentAreaFilled(true);
rb3.setBounds(460,600,100,50);
bg1.add(rb3);
add(rb3);

rb4=new JRadioButton("option 4");
rb4.setFont(f1);
rb4.setContentAreaFilled(true);
rb4.setBounds(610,600,100,50);
bg1.add(rb4);
add(rb4);

JLabel l1 =new JLabel ("Qn: ");  
l1.setSize(40,40);
l1.setFont(f1);
l1.setLocation(120,170);
add(l1);

qid=new JLabel ("q");
qid.setSize(50,40);
qid.setFont(f1);
qid.setLocation(120,220);
qid.setForeground(Color.red);
add(qid);

qno =new JLabel ("");  //q no.
qno.setSize(20,40);
qno.setFont(f1);
qno.setLocation(180,170);
add(qno);

aq =new JLabel ("Attampted Question:");
aq.setSize(200,40);
aq.setFont(f1);
aq.setLocation(130,850);
add(aq);

l2 =new JLabel ("");
l2.setSize(50,40);
l2.setFont(f1);
l2.setLocation(350,850);
add(l2);

rq =new JLabel ("Remaining Question:");
rq.setSize(200,40);
rq.setFont(f1);
rq.setLocation(500,850);
add(rq);

l3 =new JLabel ("");
l3.setSize(200,40);
l3.setFont(f1);
l3.setLocation(720,850);
add(l3);

JLabel l4 =new JLabel ("TIME:");
l4.setSize(100,40);
l4.setFont(f3);
l4.setLocation(1400,60);
add(l4);

hh=new JLabel ("");
hh.setSize(50,40);
hh.setFont(f1);
hh.setLocation(1400,160);
add(hh);

mm=new JLabel ("");
mm.setSize(50,40);
mm.setFont(f1);
mm.setLocation(1500,160);
add(mm);

ss=new JLabel ("");
ss.setSize(50,40);
ss.setFont(f1);
ss.setLocation(1600,160);
add(ss);
//timer

//color


tx1.setForeground(Color.white);
tx2.setForeground(Color.white);
tx3.setForeground(Color.white);
tx4.setForeground(Color.white);
l1.setForeground(Color.white);
l2.setForeground(Color.white);
l3.setForeground(Color.white);
rq.setForeground(Color.white);
qno.setForeground(Color.white);
l3.setForeground(Color.white);
aq.setForeground(Color.white);
l4.setForeground(Color.green);
hh.setForeground(Color.green);
ss.setForeground(Color.green);
mm.setForeground(Color.green);


//	time.start();
rb1.addItemListener(this);
rb2.addItemListener(this);
rb3.addItemListener(this);
rb4.addItemListener(this);
}

public void cheak1()
{
	
if(rb1.isSelected()){
l3.setText(""+ --Total);
l2.setText(""+ ++Remain);

}

else if(rb2.isSelected()){
l3.setText(""+ --Total);
l2.setText(""+ ++Remain);
}

else if(rb3.isSelected()){
l3.setText(""+ --Total);
l2.setText(""+ ++Remain);
}

else if(rb4.isSelected()){
l3.setText(""+ --Total);
l2.setText(""+ ++Remain);
}
}

public void itemStateChanged(ItemEvent e){
 
		  cheak1();
		  //vari=false;

 }
 public void paintComponent(Graphics g){
		ImageIcon i=new ImageIcon("black.PNG");
		ImageIcon i2=new ImageIcon("blueback1.JPG");
		Image im=i.getImage();
		Image im2=i2.getImage();
		g.drawImage(im,0,0,this);
		g.drawImage(im2,100,120,this);
		g.setFont(f2);
	    g.setColor(Color.white);
	    g.drawString("COURSE:",600,80);
	 }		
}