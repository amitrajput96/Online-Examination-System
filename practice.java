import java.util.concurrent.*;
import java.util.*;
class practice
{
	public static void main(String ar[]) throws InterruptedException
	{
		// PriorityBlockingQueue a=new 
	    LinkedBlockingDeque q=new LinkedBlockingDeque();
		q.add(10);
		q.add(20);
		q.add(30);
		q.add(40);
		int n=q.size();
		
		System.out.println(n);
		}
}