import javax.swing.*;
public class Happy_Character
{
	public static void main(String args[])
	{
	String A=JOptionPane.showInputDialog("enter string");
	int i;
	char M[]=A.toCharArray();
	for(i=0;i<M.length;i++)
	{
		if(i==0)
		{
			if(M[i]==M[i+1])
			{
			System.out.println("happy character is :"+M[i]);
			i=i+1;
			}
		
		}
		if(i==(M.length-1))
		{
			if(M[i]==M[i-1])
			{
			System.out.println("happy character is :"+M[i]);
			i=i+1;
			}
		break;
		}
		if(i>0 && i<(M.length-1))
		{
		if(M[i]==M[i+1] || M[i]==M[i-1])
		{
			System.out.println("Happy charater is : "+M[i]);
			i=i+1;
		}
		}
	}
	System.out.println("String is :"+A);
}
}