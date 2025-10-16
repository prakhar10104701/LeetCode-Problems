package com.prep.leetcode;

public class AddTwoNumbersInLinkList {
	  public static void main(String args[]) {
		  int[] arr1 = {2, 4, 3};
	      int[] arr2 = {5, 6, 4};
	        
	      ListNode l1 = buildList(arr1);
	        ListNode l2 = buildList(arr2);
	        
	        ListNode result = addTwoNumbers(l1, l2);

	        System.out.print("Output: ");
	        printList(result);
		  
	  }
	  
	  public static void printList(ListNode head) {
	        while (head != null) {
	            System.out.print(head.val);
	            if (head.next != null) System.out.print(" -> ");
	            head = head.next;
	        }
	        System.out.println();
	    }
	  
	  public static ListNode addTwoNumbers(ListNode l1, ListNode l2) {
		  ListNode dummyHead = new ListNode(0);
	      ListNode p = l1, q = l2, curr = dummyHead;
	      int carry = 0;
	      while (p != null || q != null) {
	    	  int x = (p != null) ? p.val : 0;
	          int y = (q != null) ? q.val : 0;
	          
	          int sum = carry + x + y;
	          
	          carry = sum / 10;  
	          curr.next = new ListNode(sum % 10);
	          curr = curr.next;
	          
	          if (p != null) p = p.next;
	          if (q != null) q = q.next;
	          
	          if (carry > 0) {
	              curr.next = new ListNode(carry);
	          }
	          
	      }
		  return dummyHead.next;
		  
	  }
	  
	  public static ListNode buildList(int[] arr) {
	        ListNode dummy = new ListNode(0);
	        ListNode curr = dummy;
	        for (int num : arr) {
	            curr.next = new ListNode(num);
	            curr = curr.next;
	        }
	        return dummy.next;
	    }
	  
	  
}
