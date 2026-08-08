import java.util.*;

class Node 
{
    int data;
    Node prev, next;

    	public Node(int data) 
	{
        	this.data = data;
        	this.prev = null;
        	this.next = null;
    	}
}	

public class DoublyLinkedList 	
{
    	static Node head = null;

    	public static void main(String[] args) 
	{
        	DoublyLinkedList dll = new DoublyLinkedList();
        	Scanner sc = new Scanner(System.in);

        	dll.create(); 

        	dll.insertAtBeginning(5);
        	dll.insertAtEnd(50);
        	dll.insertAtPosition(25, 3);
        	dll.display();

        	dll.deleteAtBeginning();
        	dll.deleteAtEnd();
        	dll.deleteAtPosition(2);
        	dll.display();
    	}

    	void create() 	
	{
        	Scanner sc = new Scanner(System.in);
        	System.out.print("Enter number of nodes to create: ");
        	int n = sc.nextInt();

        	for (int i = 0; i < n; i++) 
		{
            		System.out.print("Enter data for node " + (i + 1) + ": ");
            		int data = sc.nextInt();
            		insertAtEnd(data);
        	}
    	}

    	void insertAtBeginning(int x) 	
	{
        	Node temp = new Node(x);
        	if (head == null) 
		{
            		head = temp;
        		} else {
            		temp.next = head;
            		head.prev = temp;
            		head = temp;
        	}
    	}

    	void insertAtEnd(int x) 	
	{
        	Node temp = new Node(x);
        	if (head == null) 	
		{
            		head = temp;
            		return;
        	}
        	Node last = head;
        	while (last.next != null)
            		last = last.next;
        	last.next = temp;
        	temp.prev = last;
    	}

    	void insertAtPosition(int x, int pos) 
	{
        	if (pos == 1) 
		{
            		insertAtBeginning(x);
            		return;
        	}

        	Node temp = new Node(x);
        	Node current = head;
        	int count = 1;

        	while (count < pos - 1 && current != null) 	
		{
            		current = current.next;
            		count++;
        	}

        	if (current == null) 	
		{
            		System.out.println("Invalid position!");
            		return;
        	}
	
        	temp.next = current.next;
    
    	temp.prev = current;
        	if (current.next != null)
            current.next.prev = temp;
        current.next = temp;
    }

    void deleteAtBeginning() {
        if (head == null) {
            System.out.println("List is empty!");
            return;
        }
        head = head.next;
        if (head != null)
            head.prev = null;
    }

    void deleteAtEnd() {
        if (head == null) {
            System.out.println("List is empty!");
            return;
        }
        if (head.next == null) {
            head = null;
            return;
        }

        Node last = head;
        while (last.next != null)
            last = last.next;

        last.prev.next = null;
    }

    void deleteAtPosition(int pos) {
        if (head == null) {
            System.out.println("List is empty!");
            return;
        }
        if (pos == 1) {
            deleteAtBeginning();
            return;
        }

        Node current = head;
        int count = 1;

        while (count < pos && current != null) {
            current = current.next;
            count++;
        }

        if (current == null) {
            System.out.println("Invalid position!");
            return;
        }

        if (current.next != null)
            current.next.prev = current.prev;
        if (current.prev != null)
            current.prev.next = current.next;
    }

    void display() {
        Node temp = head;
        System.out.print("List: ");
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }
}
