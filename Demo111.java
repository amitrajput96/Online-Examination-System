 import java.util.*;
class A implements Comparable
{
	int id;
	public int compareTo(Object o)
	{
		
	}	
}

class Demo111
{
public static void main(String []ss)
{
TreeSet t=new TreeSet(new A());
t.add(25);
t.add(55);
t.add(28);
t.add(251);
t.add(27);
// System.out.println(A.c);
System.out.println(t);
}
}