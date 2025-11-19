package OOPS;
class A1
{
	void get()
	{
		System.out.println("getting input");
	}
}
class B1 extends A1
{
	void set()
	{
		System.out.println("setting ");
	}
}
class C3 extends A1
{
	void show()
	{
		System.out.println("showing");
	}

} 
		
	class D1 extends A1
{
	void display()
	{
		System.out.println("display");
	}
}

public class Hierarchical {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		B1 b=new B1();
		b.set();
		b.get();
		C3 c =new C3();
		c.show();
		c.get();
		D1 d = new D1();
		d.display();
		d.get();
		
			
	}

}
