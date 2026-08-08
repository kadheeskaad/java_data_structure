import java.util.*;

public class queue_arr
{
	int front=0,rear=-1;
	int max=5;
	int Queue[]=new int[max];

	public void Enqueue(int val)
	{
		if(rear+1==max)
			return;
		else
		{
			Queue[rear+1]=val;
			rear=rear+1;
		}
	}

	public void Dequeue()
	{
		if(rear==-1)
		{
			return;
		}
		else
		{
			for(int i=0;i<rear;i++)
			{
				Queue[i]=Queue[i+1];
			}
			Queue[rear]=-1;
			rear=rear-1;
		}
	}

	void display()
	{
		for(int i=0;i<=rear;i++)
		{
			System.out.println(Queue[i]+" ");
		}
		System.out.println("");
	}

	public static void main(String args[])
	{
		queue_arr Que=new queue_arr();
		Que.Enqueue(10);
		Que.Enqueue(20);
		Que.Enqueue(30);
		Que.Enqueue(40);
		Que.Enqueue(45);
		Que.Enqueue(50);
		Que.display();
		Que.Dequeue();
		Que.display();

	}
}