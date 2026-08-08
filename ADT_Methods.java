import java.util.*;

public class ADT_Methods {
    static Node Head = null;

    public static void main(String args[]) 
	{
        	listCreate();
        	display();

        	insert();
         		System.out.println("\nAfter insertion:");
        	display();
	
        	delete();
          		System.out.println("\nAfter deletion:");
		display();
	
		//isEmpty();
		//display();
	
		//makeEmpty();
		//display();
        
		int x=findPos();
			System.out,println(x);
		display();
    }

    static void listCreate() {
        int noNodes;
        Node newNode, temp = null;
        Scanner scn = new Scanner(System.in);
        System.out.print("Enter the number of nodes: ");
        noNodes = scn.nextInt();

        for (int i = 0; i < noNodes; i++) {
            newNode = new Node((i + 1) * 10, null, null); 
            if (Head == null) {
                Head = newNode;
                temp = Head;
            } else {
                temp.next = newNode;
                temp = newNode;
            }
        }
    }

    static void display() {
        Node temp = Head;
        if (temp == null) {
            return;
        }

        System.out.print("Linked list: ");
        while (temp != null) {
            System.out.print(temp.data);
            if (temp.next != null)
                System.out.print(" -> ");
            temp = temp.next;
        }
        System.out.println();
    }

    static void insert() {
        Scanner sc = new Scanner(System.in);
        int choice = sc.nextInt();

        Node newNode = new Node(100, "hicet", null);

        switch (choice) {
            case 1: 
                newNode.next = Head;
                Head = newNode;
                break;

            case 2: 
		Node temp=null;
                System.out.print("Enter position : ");
                int pos = sc.nextInt();
		int i=1;
		for(temp=Head;i<pos-1;temp=temp.next,i++);
                newNode.next=temp.next;
		temp.next=newNode;
		break;
            case 3:
                for(temp=Head;temp.next!=null;temp=temp.next);
	        temp.next=newNode;
	        break;

            
        }
    }
	 static void delete(){
		Node cur=null,prev=null;
		int switchVar;
		Scanner sc=new Scanner(System.in);
                System.out.println("enter the deleted choice");
		switchVar=sc.nextInt();
		switch (switchVar){
		 case 1:
			cur=Head;
			Head=Head.next;
		//	cur=null;
			break;
                
		case 2:	
			cur=prev=Head;
			System.out.println("enter the deleted location:");
			int pos=sc.nextInt();
			for(int i=1;i<pos;i++){
				prev=cur;
				cur=cur.next;
			}	
			prev.next=cur.next;	
			break;
		case 3:
			for(cur=Head;cur.next!=null;){
			prev=cur;
			cur=cur.next;
			}
			prev.next=null;
			break;
	       }
          }

	static boolean isEmpty()
	{
		if(Head == null)
			return true;
		else
			return false;
	}

	static void makeEmpty()
	{
		Head = null;
	}

	static int findPos()
	{
		Node temp=null;
		int val;
		int pos;
		System.out.println("Enter the value:");
		Scanner sc=new Scanner(System.in);
		val=sc.nextInt();
		for(temp=Head,pos=0;temp!=null;temp=temp.next,pos++)
		{
			if(temp.data==val)
				return pos;
		}
		return pos;
	}
}

class Node {
    int data;
    String Name;
    Node next;

    Node(int data, String Name, Node next) {
        this.data = data;
        this.Name = Name;
        this.next = next;
    }
}