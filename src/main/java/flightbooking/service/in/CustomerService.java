package flightbooking.service.in;

import flightbooking.dao.in.CustomerDAO;
import flightbooking.entity.in.Customer;

public class CustomerService {

	private CustomerDAO customerDAO;

	public void setCustomerDAO(CustomerDAO customerDAO) {
		this.customerDAO = customerDAO;
	}
	
	public void addCustomer(Customer c) {
		customerDAO.addCustomer(c);
	}
	
	public Customer findCustomerById(int id) {
		return customerDAO.findById(id);
	}
}
