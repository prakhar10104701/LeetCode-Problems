package com.prep.tree;

public class BinaryTree {
	TreeNode root;
	
	public void insert(int value) {
		root = insertRec(root,value);
	}

	private TreeNode insertRec(TreeNode root, int value) {
		if(root == null) {
			root = new TreeNode(value);
			return root;
		}
		if(value < root.value) {
			root.left = insertRec(root.left, value);
		}else if(value > root.value) {
			root.right = insertRec(root.right, value);
		}
		return root;
	}
	
	public void inorder() {
		//inorder means first left -> root -> right 
		inorderRec(root);
		System.out.println();
	}

	private void inorderRec(TreeNode root) {
		if(root!=null) {
			inorderRec(root.left);
			System.out.println(root.value + " ");
			inorderRec(root.right);
		}
	}
	
	public void preorder() {
		//preorder means first root -> left -> right 
        preorderRec(root);
        System.out.println();
    }
	
	private void preorderRec(TreeNode root) {
        if (root != null) {
            System.out.print(root.value + " ");
            preorderRec(root.left);
            preorderRec(root.right);
        }
    }
	
	public void postorder() {
        postorderRec(root);
        System.out.println();
    }

    private void postorderRec(TreeNode root) {
    	//post order means first root -> left -> right 
        if (root != null) {
            postorderRec(root.left);
            postorderRec(root.right);
            System.out.print(root.value + " ");
        }
    }
    
    public boolean search(int value) {
    	return searchRec(root, value);
    }

	private boolean searchRec(TreeNode root, int value) {
		if(root == null) {
			return false;
		}
		if(root.value == value) {
			return true;
		}
		
		return value < root.value ? searchRec(root.left,value):searchRec(root.right, value) ;
	}
}
