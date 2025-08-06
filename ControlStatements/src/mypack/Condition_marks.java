package mypack;

import java.util.Scanner;



public class Condition_marks {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int marks = sc.nextInt();

		
		if(marks>=30 && marks<=40) {
			System.out.println("PASS");
		}
		
		else if(marks>40 && marks<=60) {
			System.out.println("Average");
		}
		
		else if(marks>60 && marks<=100) {
			System.out.println("Excellent");
		}
		
		else {
			System.out.println("FAIL");
		}
		
	

	}

}
