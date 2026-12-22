package com.LinkedList;

public class Node {
	Object element;
	Node next;
	Node(Object e){
		this.element=e;
		this.next=null;
	}
	Node(Object e,Node n){
		this(e);
		next=n;
	}

}
