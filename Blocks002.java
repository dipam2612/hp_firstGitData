package a9_blocks;

public class Blocks002 {
	/* non-static block or IIB */
	{
		System.out.println("running non-static-block1 of class Blocks3..");
	}

	public static void main(String[] args) {
		System.out.println("main() Starts");
		Blocks002 b1 = new Blocks002();
		System.out.println("---------------------------------");
		Blocks002 b2 = new Blocks002();
		System.out.println("main() ends");
	}

}


/*
//Global Variable ---> Static and non-static global variable

	// blocks---> static and non-static block
	
	// method or function ---> can have static or non-static method with local variables
	//method overloading ---->static and non-static ---> reverseNum(),  reverseNum(int num)
									//palindromeNum(),  palindromeNum(int num)

	public static void main(String[] args) {
		
	}
*/

/*static{
//static block --> if we need to provide any information before main() dn we use this block
}

{
// non static block --> If we want to provide any information before object creation dn we use this
}*/