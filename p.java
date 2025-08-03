import java.util.*;
class Demo
{
	public static void main(String[]agfa)
	{
		int x[]={10, 9, 8,5, 2, 30,40,50,1, 1, 2};
		PriorityQueue<Integer> q=new PriorityQueue<>();
   for(int i:x)
   {
	q.offer(i);
   }
   int j=0;
   for(int i:x)
   {
	   if(i!=x[j++])break;
   }
   if(j==x.length)System.out.println("is  a minheap");
   else System.out.println("is Not a minheap");
  }
}