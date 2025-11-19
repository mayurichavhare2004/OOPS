package OOPS;
class kotakBank{
	//hierarchical
	void main() 
	{
		System.out.println("Main Branch");
	}
}
class branch1 extends kotakBank{
	
	void branch1() 
	{
		
		System.out.println("Branch 1");
	}
}
class branch2 extends kotakBank{
	
	void branch2()
	{
		System.out.println("Branch 2");
	}
}

public class Hierar2 {

	public static void main(String[] args) {
		
		branch1 b= new branch1();
        b.main();
        b.branch1();
		branch2 b2= new branch2();
		b2.main();
		b2.branch2();
	
		}

}
