package examples;
class test3{
	String n;
	float f;
	String addr;
	int id;
	
	void get(String name,int i,String ad,float f1) {
		n=name;
		f=f1;
		id=i;
		addr=ad;
	}
	void display() {
		System.out.println(n+" "+id+" "+addr+" "+f);
	}
}

public class Cons3 {
	public static void main(String[] args) {
		test3 t=new test3();
		t.get("Mayuri",2,"pune",1.7f);
		t.display();
	}
}