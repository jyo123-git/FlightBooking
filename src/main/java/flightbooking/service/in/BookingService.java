package flightbooking.service.in;

import java.util.List;

import flightbooking.dao.in.BookingDAO;
import flightbooking.entity.in.Booking;

public class BookingService {

	private BookingDAO bookingDAO;

	public void setBookingDAO(BookingDAO bookingDAO) {
		this.bookingDAO = bookingDAO;
	}
	
	public void addBooking(Booking booking) {
		bookingDAO.addBooking(booking);
	}
	
	public List<Booking> getAllBookings(){
		return bookingDAO.getAllBookings();
	}
	
	public void cancelBooking(int id) {
		bookingDAO.cancelBooking(id);
	}
}
