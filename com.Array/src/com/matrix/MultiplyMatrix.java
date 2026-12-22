package com.matrix;

public class MultiplyMatrix {

	public static int[][] multy(int[][]a,int[][]b){
		
		int len=a.length;
		int[][]c= new int[len][len];
		for (int i = 0; i <len; i++) {
			for (int j = 0; j <len; j++) {
				for (int k = 0; k <len; k++) {
					c[i][j]+=a[i][k]*b[k][j];
				}
			}
		}
		return c;
	}
	public static void main(String [] args) {
		int [][]a= {{1,2,3},{2,1,3},{3,1,2}};
		int[][]b= {{4,5,6},{5,4,6},{6,5,4}};
		int[][]c=multy(a,b);
		for(int[]t:c) {
			for(int n:t) {
				System.out.print(n+"\t");
			}
			System.out.println();
			System.out.println();
		}
	}
}
