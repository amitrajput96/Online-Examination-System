class Demo
{
public static void main(String []args)
{
	int i=0,j=1;
	int k=0;
	int x[]={7,10,4,3,20,15};
		for(i=0;i<6;i++)
		{
		for(j=i+1;j<6;j++)
		{
			if(x[i]>x[j])
			{
				int t=x[i];
				x[i]=x[j];
				x[j]=t;
			}
		}
		}
		while(k<6){
System.out.println(x[k]);
k++;
}
}
}