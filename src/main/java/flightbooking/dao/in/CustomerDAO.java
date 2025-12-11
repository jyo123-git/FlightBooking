package flightbooking.dao.in;

import java.util.ArrayList;
import java.util.List;

import flightbooking.entity.in.Customer;

public class CustomerDAO {

	private List<Customer> customers=new ArrayList<Customer>();

	public void addCustomer(Customer c) {
		customers.add(c);
	}
	
	public Customer findById(int id) {
		return customers.stream().filter(c -> c.getId() == id)
				.findFirst().orElse(null);
	}
}
