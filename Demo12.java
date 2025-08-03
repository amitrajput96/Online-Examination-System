class A
{
int x,y;
static A b;
void get(int a,int b)
{
	x=a;
	y=b;
}

private A(){}
static A getIns()
{
if(b==null)
{
	b=new A();
}
return b;	
}
void s()
{
	System.out.println(x);
	System.out.println(y);
}
}
class Demo1j2
{
public static void main(String []as)
{
A a=A.getIns();
A a2=A.getIns();
a.get(10,20);
a.s();
a2.s();
}
}