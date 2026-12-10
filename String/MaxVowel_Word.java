import javax.swing.*;
public class MaxVowel_Word
{
	public static void main(String args[])
	{
	int count=0,max=0,j=0,i=0,p=1;
	String Q=JOptionPane.showInputDialog("enter a string");
	String A="";
	
	Q=Q.toLowerCase();
	char M[]=Q.toCharArray();
	char N[]=new char[M.length];
	for(i=0;i<M.length;i++)
	{
		if(M[i]=='a' || M[i]=='e' || M[i]=='i' || M[i]=='o' || M[i]=='u')
		{
		count++;
		}
		if(M[i]==' ' && p==1)
		{
			max=count;
			count=0;
			p++;
			A=String.valueOf(N);
			j=0;
		
		}
		
		if(M[i]==' ')
		{
			if(count>max)
			{
				max=count;
				count=0;
				A=String.valueOf(N);
				j=0;
			}
		count=0;
		j=0;
		}
		if(M[i]!=' ')
		{
		N[j]=M[i];
		j++;
		}
	}
	System.out.println("Maximum vowel count :"+max);
	System.out.println(A);
	}
}
				
			