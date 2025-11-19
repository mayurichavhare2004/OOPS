package examples;
class Mayuri{
static void show()
{
System.out.println("One");
}
static void show(int n)
{
	System.out.println("Two");
}
static void show(String n)
{
	System.out.println("three");
}
static void show(Float n)
{
	System.out.println("Four");
}
static void show(Double c)
{
	System.out.println("five");
 }
static void show(char r)
{
	System.out.println("six");
 }
  }
public class Demo4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Mayuri.show();
		Mayuri.show(56);
		Mayuri.show("ABC");
		Mayuri.show(3.14f);
		Mayuri.show(44.655);
		Mayuri.show('n');

		}
}
