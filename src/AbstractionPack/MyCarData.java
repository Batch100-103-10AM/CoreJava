package AbstractionPack;

public class MyCarData extends CarData{   //discussion at 6PM after buying the car

	public static void main(String[] args) {
		MyCarData M = new MyCarData();
		M.tyres();
		M.carname();
		M.fuel();
		M.color();

	}

	
	void carname() {
		System.out.println("My Car name is BREZZA");
	}

	
	void fuel() {
		System.out.println("Fuel Used for My Car is Petrol");
		
	}

	
	void color() {
		System.out.println("My Car Color is Red and Black");
	}

}
