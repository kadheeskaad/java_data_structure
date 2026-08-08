import java.util.*;

public class Insertion {
    static Node Head = null;

    public static void main(String args[]) {
        listCreate();
        display();
        insert();
        display();
    }

    static void listCreate() {
        int noNodes;
        Node newNode, temp = null;
        Scanner scn = new Scanner(System.in);
        System.out.print("Enter the number of nodes: ");
        noNodes = scn.nextInt();

        for (int i = 0; i < noNodes; i++) {
            newNode = new Node((i + 1) * 10, null, null); // sample data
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
            System.out.println("The list is empty.");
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
                int pos = sc.nextInt();

                if (pos == 1) {
                    newNode.next = Head;
                    Head = newNode;
                    break;
                }

                Node temp = Head;
                int i = 1;
                while (temp != null && i < pos - 1) {
                    temp = temp.next;
                    i++;
                }

                if (temp == null) {
                    System.out.println("Position out of bounds!");
                } else {
                    newNode.next = temp.next;
                    temp.next = newNode;
                }
                break;

            case 3:
                if (Head == null) {
                    Head = newNode;
                } else {
                    Node end = Head;
                    while (end.next != null) {
                        end = end.next;
                    }
                    end.next = newNode;
                }
                break;

            
        }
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