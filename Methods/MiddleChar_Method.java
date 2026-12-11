import javax.swing.*;
class Middle
{
	public void middle_char(String A)
	{
	int len=0,mid=0,mid2=0;
	char m,n,o;
	len=A.length();
	
	if(len%2==0)
	{
	mid=(len/2)-1;
	mid2=mid+1;
	n=A.charAt(mid);
	o=A.charAt(mid2);
	System.out.print(n);
	System.out.print(o);
	}
	else
	{
	mid=(len/2);
	m=A.charAt(mid);
	System.out.println(m);
	}
}
}

public class MiddleChar_Method
{
	public static void main(String args[])
	{
	Middle B=new Middle();
	String P=JOptionPane.showInputDialog("enter string");
	B.middle_char(P);
	}
}