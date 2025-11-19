package examples;
class F
{
	void get()
	{
		System.out.println("GET");
	}
	
}
class G extends F
{
	void get()
	{
		super.get();
		System.out.println("SHOW");
	}
}

public class Super_Method {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		G sc=new G();
		sc.get();

	}

}
