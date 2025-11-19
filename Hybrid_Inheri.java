package OOPS;
class A
{ 
	//hybrid inheritance
	void get()
	{
		System.out.println("Grandfather");
	}
}
class B extends A
{
	void set()
	{
		System.out.println("Father");
	}
}
class C extends B
{
	void show()
	{
		System.out.println("child1");
	}
}
class D extends B
{
	public char[] a;

	void display()
	{
		System.out.println("child2");
	}
}

public class Hybrid_Inheri {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		C sc=new C();
		sc.get();
		sc.set();
		sc.show();
		D sc1=new D();
		sc1.get();
		sc1.set();
		sc1.display();


		

	}

}
