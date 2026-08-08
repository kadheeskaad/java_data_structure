import java.util.*;
class Node
{
	int data;
	Node left;
	Node right;

	Node(int x) 
	{
		data=x;
		left=null;
		right=null;		
	}	
}

class Binary_Search_Tree
{
	Node root;

	void insert(int x)

	{
		root=insertn(root,x);
	}
	
	Node insertn(Node root,int x)
	{
		if(root==null)
		{
			return new Node(x);
		}
		
		if(x<root.data)
		{
			root.left=insertn(root.left,x);
		}
		else if(x>root.data)
		{
			root.right=insertn(root.right,x);
		}
		
		return root;
	}



	void display(Node root)
	{
		if(root!=null)
		{
			display(root.left);
			System.out.print(root.data+" ");
			display(root.right);
		}
	}

	static Node search(Node root,int k)
	{
		if(root==null||root.data==k)		
		{
			return root;
		}
		
		if(k<root.data)
			return search(root.left,k);
		else
			return search(root.right,k);
	}

	static Node BST_Min(Node root)
	{
		if(root==null)
			return null;
		while(root.left!=null)
		{
			root=root.left;
			return root;
		}
	}

	public static void main(String args[])
	{
		Binary_Search_Tree bst=new Binary_Search_Tree();
		bst.insert(30);
		bst.insert(50);
		bst.insert(60);
		bst.insert(40);
		bst.insert(90);
		bst.insert(70);
		bst.display(bst.root);
		System.out.println();
		Scanner scn=new Scanner(System.in);
		int k=scn.nextInt();
		
		Node result=search(bst.root,k);
		if(result!=null)
			System.out.println("Element found : "+ result.data);
		else
			System.out.println("Element not found!");

		Node min = BST_Min(bst.root);
		if(min != null)
			System.out.println("Minimum value in the BST: " + min.data);
		else
			System.out.println("Tree is empty!");
	}
}