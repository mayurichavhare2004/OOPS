package OOPS;
//multilevel 
class test7
{
	test7()
	{
		System.out.println("get");
	}
}
class test8 extends test7
{
	test8()
	{
		System.out.println("set");
	}
}
class test9 extends test8
{
	test9()
	{
		System.out.println("met");
	}
}


public class Inheri {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		test9 sc=new test9();
		
		}

}
