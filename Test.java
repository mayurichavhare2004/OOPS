package OOPS;
//hierarchical
class A11
{
	void get()
	{
		System.out.println("show");
	}
}
class A12 extends A11
{
	void display(int a)
	{
		System.out.println("A = " + a);
	}
}
class A13 extends A11
{
	void add(int a,int b)
	{
		int c= a+b;
		System.out.println("Addittion is = " + c);
	}
}
class A14 extends A11
{
	void mul(int x,int y)
	{
		int z = x * y;
		System.out.println("Multiplication is = " + z);
	}
}

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		A12 a1 = new A12();
		a1.display(5);
		a1.get();
		A13 a2 = new A13();
		a2.add(3, 4);
		a2.get();
		A14 a3 = new A14();
		a3.mul(2, 3);
		a3.get();

	}

}