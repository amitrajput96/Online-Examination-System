interface inter
{
public static final double x=3.14;
}

class Area implements inter{
double r=2;
double a= x* r* r; // calling PI variable from Math interface

void getArea() {
System.out.println("Area is : " + a);
}

public static void main(String[] args) {
Area a = new Area();
a.getArea();
}
}