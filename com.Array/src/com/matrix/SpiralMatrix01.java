package com.matrix;

public class SpiralMatrix01 {
	public static int[][] spirl(int len){
		int[][]b = new int[len][len];

        for (int i = 0; i < len; i++) {
            for (int j = 0; j < len; j++) {
                int min = i < j ? i : j;
                min = min < len - i ? min : len - i - 1;
                min = min < len - j ? min : len - j - 1;
                b[i][j] = min + 1;
            }
        }
        return b;
	}
	    public static void main(String[] args) {
	    	int[][]a=spirl(6);
	        for (int[]t:a) {
	            for (int n:t) {
	                System.out.print(n+"\t");
	            }
	            System.out.println();
	            System.out.println();
	        }
	    }
	

}
