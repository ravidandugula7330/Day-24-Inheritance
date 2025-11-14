package oopexamples;

public class PremimumClass extends Customer {	
	public PremimumClass(int id,int points) {
		super.setCustomerId(id);
		super.setPoints(points);
	}
	public int computereward1(int points) {
		int result =points*3;
		return Math.min(1000,result);
	}
	public int computereward2() {
		return 20;
	}
	public int computereward3(int points) {
		int result =points*3+20;
		return Math.min(1000,result);
	}
}
