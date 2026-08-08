import java.util.*;
class Stack
{
	int top;
	int maxsize;
	int stack[];

	public Stack(int size)
	{
		top=-1;
		maxsize=size;
		stack=new int[maxsize];
	}
	
	public void push(int x)
	{
		if(isFull())
			System.out.println("Overflow");
		else
		{
			top=top+1;
			stack[top]=x;
		}
	}

	public void pop()
	{
		if(isEmpty())
			System.out.println("Underflow");
		else
		{
			System.out.println(stack[top]+" popped");
			top=top-1;
		}
	}

	public boolean isEmpty()
	{
		if(top==1)
			return true;
		else
			return false;
	}

	public boolean isFull()
	{
		if(top==maxsize-1)
			return true;
		else
			return false;
	}
	
	public void display()
	{
		int i=0;
		if(isEmpty())
			System.out.println("String is EMPTY!");
		else
		{
			for(i=0;i<=top;i++)
			{
				System.out.println(stack[i]);
			}
		}
	}
		
	public static void main(String args[])
	{
		int size=5;
		Stack S=new Stack(size);
		S.push(2);
		S.push(4);
		S.push(6);
		S.push(8);
		S.push(10);
		S.push(12);
		S.display();
	}
}