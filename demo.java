import java.util.*;
class demo{
	public static void main(String...dd){
		PriorityQueue<Integer> p=new PriorityQueue<>((a,b)->b-a);
		p.offer(1);
		p.offer(2);
		p.offer(3);
		p.offer(4);
		p.offer(50);
		System.out.println(p);
		PriorityQueue<Integer> p2=new PriorityQueue<>();
		try{
		while(true){
			
			p2.offer(p.remove());
		}
		}catch(Exception e){}
		
		System.out.println(p2);
	}import java.util.*;
class demo{
	public static void main(String...dd){
		PriorityQueue<Integer> p=new PriorityQueue<>((a,b)->b-a);
		p.offer(1);
		p.offer(2);
		p.offer(3);
		p.offer(4);
		p.offer(50);
		System.out.println(p);
		PriorityQueue<Integer> p2=new PriorityQueue<>();
		try{
		while(true){
			
			p2.offer(p.remove());
		}
		}catch(Exception e){}
		
		System.out.println(p2);
	}
}
}