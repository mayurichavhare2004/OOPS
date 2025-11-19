package OOPS;

class test4{
	int n;
	String name;
	float d;
	String addr;
	
	void get(int n,String name,float d, String addr) {
		this.n=n;
		this.name=name;
		this.d=d;
		this.addr=addr;
	}
	void display() {
		System.out.println(n+" "+name+" "+d+" "+addr);
	}
}
public class Copy {

	public static void main(String[] args) {
		
		test4 t1=new test4();
		t1.get(202,"Mayuri",1.8f,"pune");
		t1.display();
	}

}