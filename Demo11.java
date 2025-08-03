class Demo
{
public static void main(String [] ar)
{
String s1="ramji";
char x[]=s1.toCharArray();
int i=0;
int j=s1.length()-1;
for(i=0;i<j;i++)
{
	char t=x[i];
	x[i]=x[j];
	x[j]=t;
	j--;
}
for(char b:x)
System.out.print(b);
}
}