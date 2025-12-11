package flightbooking.entity.in;

import java.time.LocalDateTime;

public class Flight {

	private int id;
	private String name;
	private String source;
	private LocalDateTime dispatchTime;
	private LocalDateTime destinationTime;
	public Flight(int id, String name, String source, LocalDateTime dispatchTime, LocalDateTime destinationTime) {
		super();
		this.id = id;
		this.name = name;
		this.source = source;
		this.dispatchTime = dispatchTime;
		this.destinationTime = destinationTime;
	}
	public int getId() {
		return id;
	}
	public String getName() {
		return name;
	}
	public String getSource() {
		return source;
	}
	public LocalDateTime getDispatchTime() {
		return dispatchTime;
	}
	public LocalDateTime getDestinationTime() {
		return destinationTime;
	}
	@Override
	public String toString() {
		return "Flight [id=" + id + ", name=" + name + ", source=" + source + ", dispatchTime=" + dispatchTime
				+ ", destinationTime=" + destinationTime + "]";
	}
	
	
}
