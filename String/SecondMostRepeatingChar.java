import javax.swing.*;
public class SecondMostRepeatingChar
{
	public static void main(String args[])
	{
		String A=JOptionPane.showInputDialog("enter a string");
		int i,j,count=0,max=0,second_max=0,p=0,k=0;
		char M[]=A.toCharArray();
		for(i=0;i<M.length;i++)
		{
			count=0;
			for(j=i+1;j<M.length;j++)
			{
			if(M[i]==M[j])
			{
				count++;
				
			}
			}

			if(i==0)
			{
			max=count;
			}
			else if(count>max)
			{
			second_max=max;
			max=count;
			k=p;
			p=i;
			
			}
			else if(count>second_max)
			{
			second_max=count;
			k=i;
			}
		}
	System.out.println("Most Repeating charater   "+M[p] +" \t No of times : "+(max+1));
	System.out.println("Second Most Repeating    "+M[k]+" \t No of times : "+(second_max+1));
}
}