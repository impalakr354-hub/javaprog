package com.javabasics;

public class IfandIfelse {
	
	public static void main(String[] args) {
		
       int money = 120;
       if(money >= 100) {
    	   System.out.println("watch movie have fun");
       }
       
       int drivingAge = 1;
       
       if(drivingAge >= 18 && drivingAge <= 62) {
    	   System.out.println("Eligible for driving license");
    	   
       } else {
    	   
    	   System.out.println("Not eligible for license");
       }
       
       int number = 16;
    		   
    		   if(number >= 22 && number <=32) {
    			   System.out.println("Number in range");
    			   
    		   }else {
    			   System.out.println("Number not in range");
    		   }
	}

}
