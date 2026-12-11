import javax.swing.*;
public class String1
{
	public static void main(String args[])
	{
	String M=JOptionPane.showInputDialog("enter string ");
	System.out.println(M.length());
	int i=0,j=0,k=0;
	char Q[]=M.toCharArray();
	char A[]=new char[Q.length];
	char B[]=new char[Q.length];
	
	for(i=0;i<Q.length;i++)
	{
	if(Q[i]=='a' || Q[i]=='e' || Q[i]=='i' || Q[i]=='o' || Q[i]=='u')
	{
	
	        A[j]=Q[i];
	        j++;
		
	
	}
	else if(Q[i]!=32)
	{
	
	B[k]=Q[i];
	k++;
	}
	}
	String E=String.valueOf(A);
	String F=String.valueOf(B);
	System.out.println(E);
	System.out.println(F);
	System.out.println(E.concat(String.valueOf(" ")).concat(F));
}
}