package examples;
class Ram {
	void one()
	{
		System.out.println("one");
	}
	void one(int n)
	{
		System.out.println("two");
	}
	void one(String n1)
	{
		System.out.println("three");
	}
	void one(Float n2)
	{
		System.out.println("four");
	}
	void one(Double n3)
	{
		System.out.println("five");
	}
	
	
}

public class Overloading {
//method_Overloading
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Ram Sc=new Ram();
		Sc.one();
		Sc.one(2);
		Sc.one("abc");
		Sc.one(3.17f);
		Sc.one(12.677);


	}
}
