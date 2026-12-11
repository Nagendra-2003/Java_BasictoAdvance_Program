import javax.swing.*;
class Employee
{
	private int id;
	private String firstName;
	private String lastName;
	private int salary;
	private int total_sal;
	
	public Employee(int i,String fn,String ln,int sal)
	{
	id=i;
	firstName=fn;
	lastName=ln;
	salary=sal;
	}
	public int getId()
	{
	return id;
	}
	public String getFirstName()
	{
	return firstName;
	}
	public String getLastName()
	{
	return lastName;
	}
	public int getSalary()
	{
	return salary;
	}
	public void setSalary(int s)
	{
	salary=s;
	}
	public int getAnnualSalary()
	{
	total_sal=salary*12;
	return total_sal;
	}
	public void display()
	{
	System.out.println("sal is :"+salary);
	}
	
}
public class Company
{
	public static void main(String args[])
	{
	Employee A=new Employee(123,"Ram","Singh",10000);
	int sal_ans,id_ans,total_sal_ans;
	String f,l,comp_name;
	id_ans=A.getId();
	f=A.getFirstName();
	l=A.getLastName();
	comp_name=f.concat(" ").concat(l);	
	sal_ans=A.getSalary();
	
	total_sal_ans=A.getAnnualSalary();
	A.setSalary(20000);
	System.out.println("Id is :"+id_ans);
	System.out.println("First name is :"+f);
	System.out.println("Last name is :"+l);
	System.out.println("Full name is :"+comp_name);
	System.out.println("Old salary is :"+sal_ans);
	System.out.println("New Monthly salary is :"+sal_ans);
	A.display();
	System.out.println("Toatl salary of a complete year"+total_sal_ans);
	}
}