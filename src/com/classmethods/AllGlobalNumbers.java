package com.classmethods;

public class AllGlobalNumbers {
	static int value=3;
	int num=45;
	void run() {
		System.out.println("non static run method");
	}
	static void execute() {
		System.out.println("static execite method");
	}
	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
		int num=3;
		System.out.println("local value n="+num);
		System.out.println("=============");
		System.out.println("Global static value ="+AllGlobalNumbers.value);
		execute();
		System.out.println("=============");
		
//		Object creation
		AllGlobalNumbers object=new AllGlobalNumbers();
		object.run();
		System.out.println("non static num"+object.num);
		
		
		
		
		
		

	}

}
