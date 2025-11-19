package OOPS;
//This Keyword
class This1
{
	void get()
	{
		System.out.println("get");
	}
	void get1()
	{
		this.get();
		System.out.println("get1");
	}
	void get2()
	{
		this.get1();
		System.out.println("get2");
	}
}

public class Get{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		This1 T1 = new This1();
		T1.get2();

	}

}

