package OOPS;
class test_a  //parent
{
	void get()
	{
		System.out.println("set");
	}
}
class test_b extends test_a //child
{
	void get()
	{
		System.out.println("set");
	}
}
public class Over_riding {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		test_b st=new test_b();
		st.get();
		st.get();

	}

}
