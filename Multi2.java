package examples;

class Demo1 extends Thread
{
	char i ;
	public void run()
	{ try
		{
			for(i = 'A'; i<='Z';i++)
			{
			    System.out.println(i);
				Thread.sleep(2000);
			}
		}
		catch(Exception e){	}
	}
	
}
public class Multi2 {

	public static void main(String[] args) {
		
		Demo1 dobj1 =new Demo1();
		
		dobj1.start();

	}

}
