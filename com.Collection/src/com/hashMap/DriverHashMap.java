package com.hashMap;

public class DriverHashMap {
	  public static void main(String[] args) {
	        MyHashMap<String, Integer> map = new MyHashMap<>();
	        map.put("one", 1);
	        map.put("two", 2);
	        map.put("three", 3);

	        System.out.println("Value for key 'one': " + map.get("one"));
	        System.out.println("Value for key 'two': " + map.get("two"));
	        System.out.println("Value for key 'three': " + map.get("three"));

	        map.remove("two");
	        System.out.println("Value for key 'two' after removal: " + map.get("two"));

	        System.out.println("Size of map: " + map.size());
	        System.out.println("Is map empty? " + map.isEmpty());
	    }


}
