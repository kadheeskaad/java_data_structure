import java.util.*;

class node
{
	int data;
	node next;
	public node(int data,node next)
	{
		this.data=data;
		this.next=next;
	}
}

public class List_Creation
{
	public static void main(String args[])
	{
		node x1=new node(10,null);
		node x2=new node(20,null);
		node x3=new node(30,null);
		node x4=new node(40,null);
		node x5=new node(50,null);

		System.out.println(x1.data+"--->"+x1.next);
		System.out.println(x2.data+"--->"+x2.next);
		System.out.println(x3.data+"--->"+x3.next);
		System.out.println(x4.data+"--->"+x4.next);
		System.out.println(x5.data+"--->"+x5.next);

		node head=null;
		head=x1;
		x1.next=x2;
		x2.next=x3;
		x3.next=x4;
		x4.next=x5;

		for(node temp=head ; temp!=null ; temp=temp.next)
		{
			System.out.println(temp.data+"--->"+temp.next);
		}
		System.out.println();
	}
}