interface First
{
	double PI=3.14;
	int X=10;
	public void show();
}
interface Second extends First
{
	double PI=3.1420;
	double G=9.8;
}
class Values implements First,Second
{
	public void show()
	{
	System.out.println("value of First PI is :"+First.PI);
	System.out.println("value of  Second PI is :"+Second.PI);

	System.out.println("value of X is :"+X);
	System.out.println("value of G is :"+G);
	}
}
 public class ConstantVar_In_Interface
{
	public static void main(String args[])
	{
	Values A=new Values();
	A.show();
	}
} 