package examples;
class Test12 {
	void get()
	{
		System.out.println("Red");
	}
	void get(int n)
	{
		System.out.println("Pink");
	}
	void get(String n1)
	{
		System.out.println("Black");
	}
	void get(Float n2)
	{
		System.out.println("Purple");
	}
	void get(Double n3)
	{
		System.out.println("Blue");
	}
	
	
}

public class Test10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Test12 Sc=new Test12();
		Sc.get();
		Sc.get(2);
		Sc.get("abc");
		Sc.get(3.17f);
		Sc.get(12.677);


	}
}
