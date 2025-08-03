#include<stdio.h>

void main()
{
	
	char x[]="aaaAAbbBBBBbbbCCCCccccddddeee";
	int i=0;
	int a[26]={0};
	while(x[i]!='\0')
	{
		a[x[i]-97]++;
		a[x[i]-65]++;
		i++;
	}
	for(int i=0;i<26;i++)
	{
		if(a[i]!=0)
		{
			printf("%c  => %d\n",i+97,a[i]);
		}
	}
	
}