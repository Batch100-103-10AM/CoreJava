package MethodOverriding;

public class Maheshbabu extends Krishna{

	public static void main(String[] args) {
		Maheshbabu M = new Maheshbabu();
		M.myname();
	}
	
	void myname()
	{
		System.out.println("Hai I am myname Methood in Mahesh Babu Class");
		super.myname();
	}
	
}
