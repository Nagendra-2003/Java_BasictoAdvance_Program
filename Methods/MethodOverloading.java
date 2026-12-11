class Book
{
private String title;
private String author;
private int price;
public void setData(String ti,String au,int p)
{
	title=ti;
	author=au;
	price=p;
}
public void setData(String ti,String au)
{
	title=ti;
	author=au;
	price=0;
}
public void setData(int p,String au,String ti)
{
	price=p;
	author=au;
	title=ti;
}
public void setData(int p)
{
	price=p;
	author="Null";
	title="Null";
}
public void setData(String p)
{
	price=00;
	author="Not Defined";
	title=p;
}

public void display()
{
	System.out.println(author);
	System.out.println(title);

	System.out.println(price);
	
}
}
public class MethodOverloading
{
public static void main(String args[])
{
	Book P=new Book();
	Book Q=new Book();
	Book R=new Book();
	Book S=new Book();
	Book T=new Book();

	P.setData("A","X",100);
	Q.setData("B","Y");
	R.setData(200,"Z","C");
	S.setData(999);
	T.setData("D");
	P.display();
	Q.display();
	R.display();
	S.display();
	T.display();
}
}