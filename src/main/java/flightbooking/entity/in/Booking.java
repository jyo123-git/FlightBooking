package flightbooking.entity.in;

public class Booking {

	private int id;
	private Customer customer;
	private Flight flight;
	public Booking(int id, Customer customer, Flight flight) {
		super();
		this.id = id;
		this.customer = customer;
		this.flight = flight;
	}
	public int getId() {
		return id;
	}
	public Customer getCustomer() {
		return customer;
	}
	public Flight getFlight() {
		return flight;
	}
	@Override
	public String toString() {
		return "Booking [id=" + id + ", customer=" + customer + ", flight=" + flight + "]";
	}


}
