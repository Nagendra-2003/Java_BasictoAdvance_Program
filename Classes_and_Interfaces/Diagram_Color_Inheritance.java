class Shape
{
	private String color;
	private Boolean filled;
	
	public Shape()
	{
	color="green";
	filled=true;
	}
	public Shape(String col,boolean fill)
	{
	color=col;
	filled=fill;
	}
	public String getColor()
	{
	return color;
	}
	public void setColor(String col)
	{
	color=col;
	}
	public Boolean isFilled()
	{
	return filled;
	}
	public void setFilled(Boolean fill)
	{
	filled=fill;
	}
	public void display()
	{
	System.out.println("color is : "+color);
	System.out.println("It is completely filled true of false :  "+filled);
	}
}
class Circle extends Shape
{
	private double radius=1.0;
	private double ans1,ans2;
	public Circle()
	{
	radius=1.0;
	ans1=3.14*radius*radius;
	}
	public Circle(double ra,String col,boolean fill)
	{
	super(col,fill);
	radius=ra;
	ans1=3.14*radius*radius;
	}
	public double getRadius()
	{
	return radius;
	}
	public void setRadius(double ra)
	{
	radius=ra;
	}
	public double getArea()
	{
		ans1=3.14*radius*radius;
		return ans1;
	}
	public double getPerimeter()
	{
	ans2=2*3.14*radius;
	return ans2;
	}
	public void display()
	{
	ans1=getArea();
	ans2=getPerimeter();
	super.display();
	System.out.println("Area of Circle is :"+ans1);
	System.out.println("parimeter of circle is :"+ans2);
	}
}
class Rectangle extends Shape
{
	private  double width;
	private double length;
	private double ans1,ans2;
	public Rectangle(double wid,double len)
	{
	width=wid;
	length=len;
	}
	public Rectangle()
	{
	width=1.0;
	length=1.0;
	ans1=length*width;
	ans2=2*(length+width);
	}
	public Rectangle(double wid,double len,String col,boolean fill)
	{
	width=wid;
	length=len;
	super(col,fill);
	ans1=length*width;
	ans2=2*(length+width);

	}
	public double getWidth()
	{
	return width;
	}
	public double getLength()	
	{
	return length;
	}
	public void setWidth(double wid)
	{
	width=wid;
	}
	public void setLength(double len)
	{
	length=len;
	}
	public double getArea()
	{
	
	return ans1;
	}
	public double getPerimeter()
	{
	
	return ans2;
	}
	public void display()
	{
	super.display();
	System.out.println("Area of Rectangle is :"+ans1);
	System.out.println("parimeter of Rectangle is : "+ans2);
	}
}
class Square extends Rectangle
{
	private double side;
	public Square()
	{
	side=1.0;
	}
	public Square(double si,double wid,double len,String col,boolean fill)
	{
	super(wid,len,col,fill);
	side=si;
	}
	public double getSide()
	{
	return side;
	}
	public void display()
	{
	super.display();
	System.out.println("Area of Square is : "+(side*side));	
	}
}
public class Diagram_Color_Inheritance
{
	public static void main(String args[])
	{
	Square A=new Square(10,15,18,"Yellow",true);
	A.display();
	System.out.println("-----------------------------------------------------------------------------");
	Rectangle B=new Rectangle(10.15,20.10,"Green",true);
	B.display();
	System.out.println("-----------------------------------------------------------------------------");

	Circle C=new Circle(7.14,"Blue",false);
	C.setRadius(20.23);
	C.display();
	}
}
	
	