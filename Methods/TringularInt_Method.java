import javax.swing.*;
class Check
{
	public void ch_tringular(int num)
	{

	int i=1,sum=0,ans=0;
	for(i=1;;i++)
	{
	sum=sum+i;
	if(sum==num)
	{
	ans=1;
	break;
	}
	if(i>num)
	{
	ans=0;
	break;
	}
	}
	if(ans==1)
	{
	System.out.println("True");
	}
	else
	{
	System.out.println("False");
	}

	}
}
public class TringularInt_Method
{
	public static void main(String args[])
	{
	int inp;
	inp=Integer.parseInt(JOptionPane.showInputDialog("enter number to check the tringularity"));
	Check P=new Check();
	P.ch_tringular(inp);
	}
}