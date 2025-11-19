package OOPS;
class Cons_Overloading {
    String name;
    int age;

   
    Cons_Overloading() {
        name = "mayuri";
        age = 21;
    }

    
    Cons_Overloading(String n) {
        name = "priya";
        age = 18;  
    }

    
    Cons_Overloading(String n, int a) {
        name = "Shreya";
        age = 26;
    }

    void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }

    // main method to test
    public static void main(String[] args) {
    	Cons_Overloading s1 = new Cons_Overloading();              
    	Cons_Overloading s2 = new Cons_Overloading("mayuri");     
    	Cons_Overloading s3 = new Cons_Overloading("Shreya", 26); 

        s1.display();
        s2.display();
        s3.display();
    
		
	}
}
