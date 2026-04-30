package a9_blocks;

public class Blocks004 {
	static int age;
	double salary;
	/* static block or SIB */
	static {
		age = 30;
	}
	/* non-static block or IIB */
	{
		salary = 45000.32;
	}
	public static void main(String[] args) {
		System.out.println("main() Starts..");
		System.out.println("age: " + Blocks004.age);
		System.out.println("---------------------------------");
		Blocks004 b1 = new Blocks004();
		System.out.println("salary: " + b1.salary);
		System.out.println("main() ends..");
	}

}


/*
 * static int age = 25;
	double salary = 15000.57;

	void print() {
		System.out.println("age: " + age);
		System.out.println("salary: " + salary);
	}
	public static void main(String[] args) {
		System.out.println("main() Starts..");
		Blocks8 b1 = new Blocks8();
		b1.print();//
		b1.salary=45000.32;
		b1.print();//
		System.out.println("main() ends..");
	}
	
	static {
		age=35;
	}
*/
