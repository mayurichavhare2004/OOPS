package examples;

class Test4
{
	Test4()
	{
		this(3);
		System.out.println("First");
	}
	Test4(int a)
	{
		this("abc");
		System.out.println("Second");
	}
	Test4(String A)
	{
		this(1.2f);
		System.out.println("Third");
	}
	Test4(float b)
	{
		this(1,2);
		System.out.println("Fourth");
	}
	Test4(int x,int y)
	{
		System.out.println("Fifth");
	}
}

public class Cons6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Test4 T1 = new Test4();

	}

}