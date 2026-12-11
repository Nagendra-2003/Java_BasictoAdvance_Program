public class NonRepeatingChar
{
	public static void main(String args[])
	{
	String A=JOPtionPane.showInputDialog("enter string");
	int i,j,flag;
	for(i=0;i<A.length();i++)
	{
		char B=A.charAt(i);
		flag=1;
		for(j=i+1;j<A.length();j++)
		{
			char C=charAt(j);
			if(B==C)
			{
			flag=0;
			break;
			}
		}
	if(flag==1)
	{
	System.out.println(B);
	break;
	}
	}
}
}	