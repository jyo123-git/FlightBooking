package flightbooking.conf.in;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import flightbooking.dao.in.BookingDAO;
import flightbooking.dao.in.CustomerDAO;
import flightbooking.dao.in.FlightDAO;
import flightbooking.service.in.BookingService;
import flightbooking.service.in.CustomerService;
import flightbooking.service.in.FlightService;

@Configuration
public class AppConfig {
 
    @Bean
    public FlightDAO flightDAO() {
        return new FlightDAO();
    }
 
    @Bean
    public CustomerDAO customerDAO() {
        return new CustomerDAO();
    }
 
    @Bean
    public BookingDAO bookingDAO() {
        return new BookingDAO();
    }
 
    @Bean
    public FlightService flightService() {
        FlightService service = new FlightService();
        service.setFlightDAO(flightDAO());
        return service;
    }
 
    @Bean
    public CustomerService customerService() {
        CustomerService service = new CustomerService();
        service.setCustomerDAO(customerDAO());
        return service;
    }
 
    @Bean
    public BookingService bookingService() {
        BookingService service = new BookingService();
        service.setBookingDAO(bookingDAO());
        return service;
    }
}
 