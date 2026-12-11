import javax.swing.*;
public class Substring_Palan
{
	public static void main(String args[])
	{
	String A=JOptionPane.showInputDialog("enter strin");
	int i,j,p,q,len=0,max=0,m=1,flag;
	String C=null;
	len=A.length();
	for(i=0;i<len;i++)
	{
		for(j=i+1;j<len;j++)
		{
		flag=1;
		String B=A.substring(i,j);
		int len2=B.length();
		for(p=0,q=(len2-1);p<=len2/2;p++,q--)
		{
		char x=B.charAt(p);
		char y=B.charAt(q);
		if(x!=y)
		{
		flag=0;
		break;
		}
		
		}
		if(flag==1)
		{
			if(m==1)
			{
			max=len2;
			m++;
			C=B;
			}
			else if(len2>max)
			{
			max=len2;
			C=B;
			}
		}
		}
}
System.out.println(C);
}
}		