package oopexamples;

import java.util.Scanner;

public class Main_07 {

	public static void main(String[] args) {
		//from end user
		Scanner scanner=new Scanner(System.in);
		int id=scanner.nextInt();//customerId
		int points=scanner.nextInt();//points
		int points1=scanner.nextInt();//points for methos1
		int points2=scanner.nextInt();//points for method3;
		
		
		//obj for permium customer
		PremimumClass pc=new PremimumClass(id,points);
		System.out.println(pc.computereward1(points1));
		System.out.println(pc.computereward2());
		System.out.println(pc.computereward3(points2));
		System.out.println(pc.getCustomerId());
		System.out.println(pc.getPoints());
		scanner.close();
	}

}
