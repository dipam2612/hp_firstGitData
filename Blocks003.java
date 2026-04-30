package a9_blocks;

public class Blocks003 {
	/* static block or SIB */
	static {
		System.out.println("running static-block-1 of class Blocks2..");
	}
	/* non-static block or IIB */
	{
		System.out.println("running non-static-block-1 of class Blocks4..");
	}

	public static void main(String[] args) {
		System.out.println("main() Starts");
		Blocks003 b1 = new Blocks003();
		System.out.println("---------------------------------");
		Blocks003 b2 = new Blocks003();
		System.out.println("main() ends");
	}

	/* static block or SIB */
	static {
		System.out.println("running static-block-2 of class Blocks2..");
	}
	/* non-static block or IIB */
	{
		System.out.println("running non-static-block-2 of class Blocks4..");
	}

}
