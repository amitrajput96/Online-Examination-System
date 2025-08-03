// anagram
#include<stdio.h>
#include<stdbool.h>
bool show(char x[],char y[],int n1 ,int n2)
{
	if(n1!=n2)return false;
int a[26]={0};
	int b[26]={0};
	for(int i=0;i<n1;i++)
	{
		a[x[i]-97]+=1;
		b[y[i]-97]+=1;
		printf("%d\n",a[i]);
		printf("%d\n",b[i]);
	}
	for(int i=0;i<n1;i++)
	{
		if(a[i]!=b[i])return false;
		
	}
	return true;
}
void main()
{
	char x[]="mar";
	char y[]="ram";
	if(show(x,y,5,5))
	{
	  printf("is anagram");
	}
	else
	{	
	  printf("is not anagram");
}
}