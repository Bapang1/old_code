package com.LinkedList;

public class TestDriver {
	public static void main(String[] args) {
		LinkedListImp li = new LinkedListImp();
		li.add("Bapan");
		li.add("Riya");
		li.add("Eva");
		for(int i=0;i<li.size();i++) {
			System.out.println(li.get(i));
		}
		System.out.println("--------------------------");
		li.reverse();
		for(int i=0;i<li.size();i++) {
			System.out.println(li.get(i));
		}
		System.out.println("-------------------------");
		li.remove(0);
		for(int i=0;i<li.size();i++) {
			System.out.println(li.get(i));
		}	
	}

}
