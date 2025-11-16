package taxi_booking_system;

public class Customer {
	private int customerId;
	private char pickup;
	private char drop;
	private int pickupTime;
	
	Customer(int id,char pickup,char drop, int pTime){
		this.customerId=id;
		this.pickup=pickup;
		this.drop=drop;
		this.pickupTime=pickupTime;
	}
	
	public int getCustomerId() {
		return customerId;
	}
	
	public char pickup() {
		return pickup;
	}
	
	public char drop() {
		return drop;
	}
	
	public int pickupTime() {
		return pickupTime;
	}
	
	
}
