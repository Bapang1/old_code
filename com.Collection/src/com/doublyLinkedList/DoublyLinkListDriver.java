package com.doublyLinkedList;

public class DoublyLinkListDriver {
	 public static void main(String[] args) {
	        MyDoublyLinkedList dll = new MyDoublyLinkedList();

	        dll.addLast(1);
	        dll.addLast(2);
	        dll.addLast(3);
	        System.out.print("Forward: ");
	        dll.displayForward();

	        System.out.print("Backward: ");
	        dll.displayBackward();

	        dll.addFirst(0);
	        System.out.print("After adding 0 at the beginning, Forward: ");
	        dll.displayForward();

	        dll.remove(3);
	        System.out.print("After removing 2, Forward: ");
	        dll.displayForward();

	        System.out.println("Is list empty? " + dll.isEmpty());
	        System.out.println("Size of list: " + dll.size());
	    }

}
