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
class BinaryTree
{
	Node root;

	void inorder(Node node)
	{
		if(node!=null)
		{
			inorder(node.left);
			System.out.print(node.data+" ");
			inorder(node.right);
		}
	}

	public static void main(String args[])
	{
		BinaryTree tree=new BinaryTree1();
		tree.root=new Node(20);
		tree.root.left=new Node(30);
		tree.root.right=new Node(50);
		tree.inorder(tree.root);
	}
}