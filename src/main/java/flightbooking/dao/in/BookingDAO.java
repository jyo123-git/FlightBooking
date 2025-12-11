package flightbooking.dao.in;

import java.util.ArrayList;
import java.util.List;

import flightbooking.entity.in.Booking;

public class BookingDAO {

	private List<Booking> bookings=new ArrayList<Booking>();

	public void addBooking(Booking booking) {
		bookings.add(booking);
	}
	
	public List<Booking> getAllBookings(){
		return bookings;
	}
	
	public void cancelBooking(int id) {
		bookings.removeIf(b -> b.getId() == id);
	}
}
