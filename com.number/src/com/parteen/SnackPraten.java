package com.parteen;

public class SnackPraten {
	public static void main(String [] agrs) {
		int num=5;
		int key=1;
		for(int i=1;i<=num;i++) {
			if(i==2 || i==4) key+=4;
			for(int j=1;j<=num;j++) {
				if(i==2 || i==4) {
				System.out.print(key + "\t");
				key--;
				}
				else {
					System.out.print(key+"\t");
					key++;
				}
			}
			if(i==2 || i==4)key+=6;
			System.out.println();
			System.out.println();
		}
	}

}
