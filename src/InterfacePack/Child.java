package InterfacePack;

public class Child implements Interface1, Interface2, Interface3{

	public static void main(String[] args) {
		Child C = new Child();
		C.m1();
		C.m2();
		C.m3();
	
		System.out.println(R);

	}

	
	public void m1() {
		System.out.println("Hai I am M1 Method from Interface1 implemented in Concrete Class");
		
	}


	public void m2() {
		System.out.println("Hai I am M2 Method from Interface2 implemented in Concrete Class");
		
		
	}


	@Override
	public void m3() {
		System.out.println("Hai I am M3 Method from Interface3 implemented in Concrete Class");
		
		
	}

}
