package com.matrix;

public class SpiralMatrix02 {
		public static void main(String[] args) {
			// TODO Auto-generated method stub
	       display(5);
		}
	    public static void display(int n)
	    {
	    	int arr[][] = new int[n][n];
	    	int i=0;
	    	int j=0;
	    	char dir='r';
	    	int num=0;
	    	while(num<n*n)
	    	{
	    		switch(dir)
	    		{
	    		case 'r':
	    			arr[i][j]=++num;
	    			j++;
	    			if(i+j==n-1)
	    			{
	    				dir='d';
	    			}
	    			break;
	    		case 'd':
	    			arr[i][j]=++num;
	    			i++;
	    			if(i-j==0)
	    				dir='l';
	    			break;
	    		case 'l':
	    			arr[i][j]=++num;
	    			j--;
	    			if(i+j==n-1)
	    				dir='u';
	    			break;
	    		case 'u':
	    			arr[i][j]=++num;
	    			i--;
	    			if(i-j==1)
	    				dir='r';
	    			break;
	    		}
	    	
	    	}
	    	for(int p=0;p<n;p++)
	    	{
	    		for(int q=0;q<n;q++)
	    		{
	    			System.out.print(arr[p][q]+"       ");
	    		}
	    		System.out.println();
	    	}
	    }
	

}
