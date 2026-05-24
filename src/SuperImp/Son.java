package SuperImp;

public class Son extends Father {

	Son()
	{	
		System.out.println("Hai I am Default Constructor in Son Class");
	}
		
	Son(String J)
	{
		//super();
		this();
		System.out.println("Hai I am One Parameterized Constructor");
	}
	
	public static void main(String[] args) {
		new Son("Data");
		
	}

}
