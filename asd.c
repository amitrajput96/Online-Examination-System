#include<stdio.h>
void sum(int a[],int b[],int x[],int m1,int m2);
	void show(int x[],int n)
	{
		if(n<2)return;
		int m1=n/2;
		int m2= n-m1;
		int a[m1];
		int b[m2];
		for(int i=0;i<m1;i++)
			a[i]=x[i];
		
     	for(int j=0;j<m2;j++)
            b[j]=x[m1+j];
		show(a,m1);
		show(b,m2);
		sum(a,b,x,m1,m2);
	}
void sum(int a[],int b[],int x[],int m1,int m2)
{
	int i,j,k;
		for(i=j=k=0;k<m1+m2;)
		{
			if(i==m1)
				x[k++]=b[j++];
			else if(j==m2)
				x[k++]=a[i++];
			  else if(a[i]<b[j])
			  x[k++]=a[i++];
		  else 
			  x[k++]=b[j++];
			  
			
		}
}
void main()
{
int x[]={56,10,4,13,23,45,67,8,90,122,-1000};	

	show(x,11);
	
	for(int i=0;i<11;;i++)
	{
		printf("%d\n",x[i]);
	}
}