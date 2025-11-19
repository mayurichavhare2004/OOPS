package examples;
class test5 //parent , super , base.
{
	void get()
	{
		System.out.println("get");
	}
}
	class test6 extends test5 //child , sub , derived.
	{
		void show()
		{
			System.out.println("set");
		}
}

public class Test8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		test6 st = new test6();
		st.get();
		st.show();

	}

}


