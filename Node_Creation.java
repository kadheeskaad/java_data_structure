import java.util.*;

public class list
{
    static Node Head = null;

    public static void main(String args[])
    {
        listCreate();  
        display();     
    }

    static void listCreate()
    {
        int noNodes;
        String studName = "hicet";
        Node newNode, temp = null;
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the number of nodes:");
        noNodes = scn.nextInt();

        for (int i = 0; i < noNodes; i++)
        {
            newNode = new Node((i + 1) * 10, studName, null);
            if (Head == null)
            {
                Head = newNode;
                temp = Head;
            }
            else
            {
                temp.next = newNode;
                temp = newNode;
            }
        }
    }

    static void display()
    {
        Node temp = Head;
        if (temp == null)
        {
            System.out.println("The list is empty.");
            return;
        }

        System.out.println("Linked List contents:");
        while (temp != null)
        {
            System.out.println("Data: " + temp.data + ", Name: " + temp.Name);
            temp = temp.next;
        }
    }
}

class Node
{
    int data;
    String Name;
    Node next;

    Node(int data, String Name, Node next)
    {
        this.data = data;
        this.Name = Name;
        this.next = next;
    }
}
