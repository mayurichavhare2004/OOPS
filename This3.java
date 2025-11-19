package OOPS;
import java.util.Scanner;
class Method
{
	void get()
	{
		System.out.println("Deposite");
	}
	void display()
	{
		System.out.println("Withrough");
	}
}
public class This3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Method b1 =new Method();
		Scanner Sc=new Scanner(System.in);
		System.out.println("deposit OR withrough");
        System.out.println("Enter choice");
		int ch=Sc.nextInt();
		switch(ch)
		{
		case 1: b1.get();
        break;
        case 2:b1.display();
        break;
        default:System.out.println("invalid ");
		
		}
	}
}
