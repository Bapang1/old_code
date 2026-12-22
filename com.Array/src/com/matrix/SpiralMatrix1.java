package com.matrix;

public class SpiralMatrix1 {
	
	public static void toSpiral(int[][]a){
		int size=a.length;
		int r=0,c=-1;
		char dir='r';
		for(int i=1;i<=size*size;i++) {
			if(dir=='r') {
				//c++;
				System.out.print(a[r][++c]+"\n");
				if(r+c==size-1) dir='d';
				
			}			
			else if(dir=='d') {
				 //r++;
			 System.out.print(a[++r][c]+"\n");
				if(r==c) dir='l';
				
			 }
						
			else if(dir=='l') {
				//c--;
				System.out.print(a[r][--c]);
				if(r+c==size-1) dir='u';
				
			}
						
			else if(dir=='u') { 
				//r--;
				System.out.print(a[--r][c]);
						if(r-c==1) dir='r';
						
			}
			System.out.println();
		}
	}

	public static void main(String[] args) {
		int [][] a= {{1,2,3,4,5},{6,7,8,9,10},{11,12,13,14,15},{16,17,18,19,20},{21,22,23,24,25}};
		toSpiral(a);

	}

}
