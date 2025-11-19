package examples;

class test8{
	test8(){
		System.out.println("test8");
	}
	test8(double a){
		System.out.println(a+"test8");
	}
	
}

class test9 extends test8{
	test9(int n){
		super(0.1);
		System.out.println("test9"+n);
	}
	
}

class test10 extends test9{
	test10(String c){
		super(5);
		System.out.println("name : "+c);
	}
}
class test11 extends test10{
	test11(){
		super("mayuri");
		System.out.println("Test11");
	}
}
public class Super_Constructor {

	public static void main(String[] args) {
		
		test11 d=new test11();
		
	}

}
