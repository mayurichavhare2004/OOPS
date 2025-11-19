package examples;
class Demo extends Thread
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
public class Multi1 {

	public static void main(String[] args) {
		
		Demo dobj =new Demo();
		
		dobj.start();

	}

}
