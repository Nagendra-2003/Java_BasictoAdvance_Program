import javax.swing.*;
public class PQ_balancedString
{
	public static void main(String args[])
	{
		String A=JOptionPane.showInputDialog("enter string ");
		char M[]=A.toCharArray();
		int i,flag=0;
		for(i=0;i<M.length;i++)
		{
		if(M[i]=='p')
		{
			if(M[i+1]=='q')
			{
			flag=0;
			}
			else
			{
			flag=1;
			break;
			}
		}
		}
		if(flag==0)
		{
		System.out.println("String is PQ Balanced");
		}
		else
		{
		System.out.println("String is  not PQ Balanced");
		}
	}
}
			