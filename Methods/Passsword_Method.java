import javax.swing.*;
class Pass
{
	public void ch_pass(String A)
	{
	int len=0,count=0;
	len=A.length();
	if(len>=10)
	{
		char B[]=A.toCharArray();
		for(int i=0;i<B.length;i++)
		{
		if((B[i]>=65 && B[i]<=90) || (B[i]>=97 && B[i]<=122) || (B[i]>=48 && B[i]<=57))
		{
			 if(B[i]>=48 && B[i]<=57)
			 {
				count++;
			}
		}
		}
	if(count>=2)
	{
	System.out.println("Valid Password");
	}
	else
	{
	System.out.println("Add Some More Digit in Password");
	}
	}
	else
	{
	System.out.println("Invalid Password");
	}
	}
}
public class Passsword_Method
{
	public static void main(String args[])
	{
	String E=JOptionPane.showInputDialog("enter String");
	Pass X=new Pass();
	X.ch_pass(E);
	}
}