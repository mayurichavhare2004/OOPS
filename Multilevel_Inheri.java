package OOPS;
class M
{
	void show()
	{
		System.out.println("show");
	}
}
class C1 extends M
{
	void show1()
	{
		System.out.println("show1");
	}
}
class C2 extends C1
{
	void show2()
	{
		System.out.println("show2");
	}
}

public class Multilevel_Inheri {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		C2 c = new C2();
		c.show();
		c.show1();
		c.show2();

	}

}
