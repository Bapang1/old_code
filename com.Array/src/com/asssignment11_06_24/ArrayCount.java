package com.asssignment11_06_24;

public class ArrayCount {

    public static int countElements(int[] arr, int x) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] >= x) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int[] n = {2, 6, 0};
        int x = -1;
        for(int i=-1;i<=n.length;i++) {
        	++x;

        int result = countElements(n, x);
        if(result==x){
        System.out.println("Number of elements in the array equal to " + x + " is: " + result);
        break;
        }
        else {
        	 System.out.println("Number of elements in the array not equal to " + x + " is: " + result);
        }
        }
    }
	
//	public static void main(String[] args) {
//		int []a= {2,6,0};
//		int x=0;
//		while(x>=0) {
//			int i=0;
//			int count=0;
//			while(i<a.length) {
//				if(a[i]>=x) {
//					count++;
//				}
//				i++;
//			}
//			if(count==x)
//			System.out.println(x);
//			x++;
//		}
//	}
}
