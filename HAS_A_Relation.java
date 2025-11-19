package OOPS;
//Aggregation
class Test22
{
	void get()
	{
		System.out.println("Get");
	}
	void set()
	{
		System.out.println("Set");
	}
}
class Test23
{ 
	Test22 sc1=new Test22();
	void display()
	{
		System.out.println("Display");
	}
}

public class HAS_A_Relation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Test23 sc = new Test23();
		sc.display();
		sc.sc1.get();
		sc.sc1.set();
		

	}

}
