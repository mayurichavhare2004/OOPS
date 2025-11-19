package examples;


class D
{
	int a=10;
}
class E extends D
{
	void get()
	{
		int a=20;
		System.out.println(a);
		System.out.println(super.a);
		
	}
}
public class Sup_VAR {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		E sc = new E();
		sc.get();
		

	}

}