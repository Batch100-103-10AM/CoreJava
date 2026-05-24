package SuperVsThis1;

public class Son extends Father {

	Son()
	{	
		super();
		System.out.println("Hai I am Default Constructor in Son Class");
		// super();  ////Constructor call must be the first statement in a constructor
	}
		
	void Queen()
	{
		//super();  //Constructor call must be the first statement in a constructor
	}
	
	public static void main(String[] args) {
		new Son();
		
	}

}
