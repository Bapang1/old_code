package com.LinkedList;

public class LinkedListImp {
	private Node first = null;
	private int count =0;
	
	public void add(Object ele) {
		if(first==null) {
			first= new Node(ele);
			count++;
			return;
		}
		Node current = first;
		while(current.next!=null) current = current.next;
		
		current.next = new Node(ele);
		count++;
	}
	
	public Object get(int index) {
		if(index<=-1 || index>=size()) throw new IndexOutOfBoundsException();
		Node current = first;
		for(int i=1;i<=index;i++) current = current.next;
		
		return current.element;
	}
	
	public int size() {
		return count;
	}
	
	public void remove(int index) {
		if(index<=-1 || index>=size()) throw new IndexOutOfBoundsException();
		if(index==0) {
			first =first.next;
			count--;
			return;
		}
		Node current = first;
		for(int i=1;i<index;i++) {
			current = current.next;
		}
		current.next = current.next.next;
		count--;
	}
	
	public void reverse() {
		Node previous = null,current = first,next=null;
		while(current!=null) {
			next=current.next;
			current.next = previous;
			previous = current;
			current=next;
		}
		first=previous;
	}
}
