package com.loops.starpatterns;

public class Arrows {

	public static void main(String[] args) {
		
		int n = 5;
		int star = 0;
		for(int row = 1;row <=n; row++) {
			if(row <=3)
			{
				star++;
			}
			else {
				star--;
			}
		for(int i = 1;i <=star;i++)
		{
			System.out.print("");
		}
		System.out.println();
		}
	}

}
