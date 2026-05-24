package Encapsualtion;

public class ATMData {
	
	private int atmpin;
	private String username;
	private int amount;
	
	
	public void setPin(int userpin)  //8812
	{
		atmpin = userpin;   //userpin(8812) stores into atmpin
	}
	
	public int getPin()
	{
		return atmpin;
	}
	
	
	

}
