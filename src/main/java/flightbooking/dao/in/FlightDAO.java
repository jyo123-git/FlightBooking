package flightbooking.dao.in;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import flightbooking.entity.in.Flight;

public class FlightDAO {

	private List<Flight> flights=new ArrayList<Flight>();
	
	public void addFlight(Flight flight) {
		flights.add(flight);
	}
	
	public List<Flight> getAllFlights(){
		return flights;
	}
	
	public Flight findById(int id) {
		
		return flights.stream().filter(f -> f.getId()==id).findFirst().orElse(null);
	}
	
	public List<Flight> findByName(String name){
		return flights.stream().filter(f -> f.getName().equalsIgnoreCase(name))
				.collect(Collectors.toList());
	}
	
	public List<Flight> findBySource(String source){
		return flights.stream().filter(f -> f.getSource().equalsIgnoreCase(source))
				.collect(Collectors.toList());
	}
	
}
