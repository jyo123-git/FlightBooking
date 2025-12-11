package flightbooking.service.in;

import java.util.List;

import flightbooking.dao.in.FlightDAO;
import flightbooking.entity.in.Flight;

public class FlightService {

	private FlightDAO flightDAO;
	
	public void setFlightDAO(FlightDAO flightDAO) {
		this.flightDAO=flightDAO;
		
	}
	
	public void addFlight(Flight flight) {
		flightDAO.addFlight(flight);
	}
	
	public List<Flight> getAllFlights(){
		return flightDAO.getAllFlights();
	}
	
	public Flight findFlightById(int id) {
		
		return flightDAO.findById(id);
	}
	
	public List<Flight> findFlightByName(String name){
		return flightDAO.findByName(name);
	}
	
	public List<Flight> findFlightBySource(String source){
		return flightDAO.findBySource(source);
	}
}
