package OOPS;
class z
{
	static void get()
	{
		System.out.println("get");
	}
}
class x extends z
{
	static void get()
	{
		System.out.println("get1");
	}
}
public class Static_Overriding {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//B sc=new B();//no need obj in static method overriding.
		z.get();
		x.get();

	}

}
