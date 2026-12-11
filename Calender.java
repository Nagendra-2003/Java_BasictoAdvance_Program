import javax.swing.*;
public class Calender
{
	
	public static void main(String args[])
	{
	int rem=0,ans=0,count=0,p=0,R=0,line=0,W=0,ans1=0;
	int year=Integer.parseInt(JOptionPane.showInputDialog("Enter year"));
	int month=Integer.parseInt(JOptionPane.showInputDialog("Enter month"));
	int date=Integer.parseInt(JOptionPane.showInputDialog("Enter Date"));
	int day=Integer.parseInt(JOptionPane.showInputDialog("Enter Week Day in Integer form"));
	int ch_Month=Integer.parseInt(JOptionPane.showInputDialog("Enter month which calender wants to print"));

	
	int Arr[]={31,28,31,30,31,30,31,31,30,31,30,31};
	if(year%4!=0)
	{
	outer:
	for(int i=(month-1);i<(ch_Month-1);i++)
	{
		
		for(int j=date;j<=Arr[i];j++)
		{
		count++;
		if((i==ch_Month-1) && j==Arr[i])
		{
		break outer;
	  	}
		}
		date=1;
	}
	System.out.println("Count is :"+count);
	rem=count%7;
	ans1=rem+day;
	if(ans1>=7)
	{
	ans=ans1%7;
	}
	else
	{
	ans=ans1;
	}
	p=0;
	R=0;
	System.out.println("    ***Calendar of Non Leap Year of "+year+"***     ");
	System.out.println("S"+"\t"+"M"+"\t"+"T"+"\t"+"W"+"\t"+"T"+"\t"+"F"+"\t"+"S"+"\n");
	for(int k=1;k<=Arr[ch_Month-1];k++)	
	{
	if(ans!=p && R==0)
	{
	System.out.print("\t");
	line++;
	p++;
	}
	if(ans==p || R==1)
	{
	if(W==0)
	{
	k=1;
	W++;
	}
	System.out.print(k+"\t");
	R=1;
	line++;
	p++;
	}
	if(line==7)
	{
	System.out.print("\n");
	line=0;
	}
	}
	}
	

	int Arr2[]={31,29,31,30,31,30,31,31,30,31,30,31};
	if(year%4==0)
	{
	outer:
	for(int i=(month-1);i<(ch_Month-1);i++)
	{
		
		for(int j=date;j<=Arr2[i];j++)
		{
		count++;
		if((i==ch_Month-1) && j==Arr2[i])
		{
		break outer;
	  	}
		}
		date=1;
	}
	System.out.println("Count is :"+count);
	rem=count%7;
	ans1=rem+day;
	if(ans1>=7)
	{
	ans=ans1%7;
	}
	else
	{
	ans=ans1;
	}
	p=0;
	R=0;
	System.out.println("     ***Calendar of Leap Year of "+year+"****   ");
	System.out.println("S"+"\t"+"M"+"\t"+"T"+"\t"+"W"+"\t"+"T"+"\t"+"F"+"\t"+"S"+"\n");
	for(int k=1;k<=Arr2[ch_Month-1];k++)	
	{
	if(ans!=p && R==0)
	{
	System.out.print("\t");
	line++;
	p++;
	}
	if(ans==p || R==1)
	{
	if(W==0)
	{
	k=1;
	W++;
	}
	System.out.print(k+"\t");
	R=1;
	line++;
	p++;
	}
	if(line==7)
	{
	System.out.print("\n");
	line=0;
	}
	}

	
}
}
}
	