package oopexamples;

public class Main_parent {

	public static void main(String[] args) {
		Parent p1=new Parent();//paret
		p1.methodOne();
		//p1.methodTwo
		Child c1=new Child();//both
		c1.methodOne();
		c1.methodTwo();
		
		Parent p2=new Child();//parent
		p2.methodOne();
		//p2.methodTwo();
		
		//Child c2=new Parent();
		//c2.methodOne();			//no
		//c2.methodTwo();
		
	}

}
