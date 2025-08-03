import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class serverdemo8 extends HttpServlet
{
public void doGet(HttpServletResponse response ,HttpServletRequest request)throws ServletException ,IOException
{
PrintWriter out=response.getWriter();
String s1=request.getParameter("u1");
String s2=request.getParameter("u2");
String s3=request.getParameter("u3");
String s4=request.getParameter("u4");

out.println("<html>");
out.println("<body>");
out.println("<h1> name "+s1+" </h1>");
out.println("<h1> pass "+s2+" </h1>");
out.println("<h1 con "+s3+" </h1>");
out.println("<h1> mob "+s4+" </h1>");
out.println("</body>");
out.println("</html>");
out.close();
}
}
