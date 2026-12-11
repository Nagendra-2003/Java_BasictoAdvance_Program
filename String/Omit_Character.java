import javax.swing.*;
public class Omit_Character
{
	public static void main(String args[])
	{
	StringBuffer A=new StringBuffer(JOptionPane.showInputDialog("enter first string"));
	StringBuffer B=new StringBuffer(JOptionPane.showInputDialog("enter second string"));
	int p=A.length();
	p=p-1;
	int q=B.length();
	q=q-1;
	char D=A.charAt(p);
	char K=B.charAt(0);
	if(D==K)
	{
	A.deleteCharAt(p);
	}
	A.append(B);
	System.out.println(A);
}
}

	
	