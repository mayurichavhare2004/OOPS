package OOPS;
class Over
{
	void get()
	{
		System.out.println("Addition");
	}
	void set()
	{
		System.out.println("substraction");
	}
	void display()
	{
		System.out.println("multipication");
	}
	 }
class Over_2 extends Over
    {
	void get()
	{
		System.out.println("Addition");
	}
	void set()
	{
		System.out.println("substraction");
	}
	void display()
	{
		System.out.println("multipication");
	}
}
public class Method_Overriding {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Over_2 sc =new Over_2();
		sc.get();
		sc.set();
		sc.display();
		

	}

}
