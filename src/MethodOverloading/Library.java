package MethodOverloading;

public class Library {
	
	 void mybookname()
	 {
		System.out.println("My Book Name is POWER SYSTEMS - JB Gupta");
	 }

	public static void main(String[] args) {
		Library L = new Library();
		
		L.mybookname(223, "CL WADWA");

	}
	
	 void mybookname(String h)
	 {
		System.out.println("My Book Name is Basic Electrical - " +h);
	 }
	 
	 void mybookname(int k)
	 {
		System.out.println("My Book Name is NagoorKhani and Cost of My book is : " +k);
	 }
	 
	 void mybookname(int a, String j)
	 {
		System.out.println("Pages My Book Contains : " +a +" , My Book Name is : " +j);
	 }
	 
	 
	 
	 

}
