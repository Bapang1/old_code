package com.matrix;

public class SpiralMatrix {
	
	public static int[][] toSpiral(int size){
		int [][] a= new int[size][size];
		int r=0,c=-1;
		char dir='r';
		for(int i=1;i<=size*size;i++) {
			switch(dir) {
			
			case 'r' : c++;
						a[r][c]=i;
						if(r+c==size-1) dir='d';
						break;
						
			case 'd' : r++;
						a[r][c]=i;
						if(r==c) dir='l';
						break;
						
			case 'l' : c--;
						a[r][c]=i;
						if(r+c==size-1) dir='u';
						break;
						
			case 'u' : r--;
						a[r][c]=i;
						if(r-c==1) dir='r';
						break;
			}
		}
		return a;
	}

	public static void main(String[] args) {
		int [][] a= toSpiral(5);
		/*for(int []t:a) {
			for(int n:t) {
				System.out.print(n+"\t");
			}
			System.out.println();
			System.out.println();
		}*/
		
		for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                System.out.print(a[i][j] + "\t");
            }
            System.out.println();
            System.out.println();
        }
		

	}

}
