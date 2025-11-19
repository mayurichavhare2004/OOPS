package OOPS;
class task
{
	int num=12;
}

public class Sum_Square_Cube {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		task t1=new task();
		int sum=0;
		for(int i=1;i<=t1.num;i++)
		sum = sum+i;
		System.out.println("Sum="+sum);
		task t2=new task();
		task square = new task();
		int sq=t2.num*t2.num;
		System.out.println("Square="+sq);
		task t3=new task();
		task cube = new task();
		int cu=t3.num*t3.num*t3.num;
		System.out.println("Cube="+cu);
		
		
		}

	}
