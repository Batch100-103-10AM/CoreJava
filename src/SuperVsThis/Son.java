package SuperVsThis;

public class Son extends Father {

	
	Son()
	{
		System.out.println("Hai I am Default Constructor");
		System.out.println("In Constructor , K value is :  " +super.K);
		super.running();
	}
	
	void Queen()
	{
		super.running();
		System.out.println("Hai I am Non-Static Method - Queen");
		System.out.println("In Method , K value is :  " +super.K);
	}
	
	public static void main(String[] args) {
		Son V = new Son();
		System.out.println("------------------------------------------------------------");
		V.Queen();

	}

}
