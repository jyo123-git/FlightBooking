package flightbooking.main.in;

import java.time.LocalDateTime;
import java.util.Scanner;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import flightbooking.conf.in.AppConfig;
import flightbooking.entity.in.Booking;
import flightbooking.entity.in.Customer;
import flightbooking.entity.in.Flight;
import flightbooking.service.in.BookingService;
import flightbooking.service.in.CustomerService;
import flightbooking.service.in.FlightService;

public class Main {

	public static void main(String[] args) {
		ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

		FlightService flightService = context.getBean(FlightService.class);
		CustomerService customerService = context.getBean(CustomerService.class);
		BookingService bookingService = context.getBean(BookingService.class);

		// Add sample flights
		flightService.addFlight(new Flight(1, "Air India", "Delhi",
				LocalDateTime.now(), LocalDateTime.now().plusHours(2)));
		flightService.addFlight(new Flight(2, "Indigo", "Mumbai",
				LocalDateTime.now(), LocalDateTime.now().plusHours(3)));
		flightService.addFlight(new Flight(3, "SpiceJet", "Bangalore",
				LocalDateTime.now(), LocalDateTime.now().plusHours(4)));

		Scanner sc = new Scanner(System.in);
		boolean running = true;
		int bookingIdCounter = 100;

		while (running) {
			System.out.println("\n========= Flight Booking System =========");
			System.out.println("1. Show All Flights");
			System.out.println("2. Book a Flight");
			System.out.println("3. Show All Bookings");
			System.out.println("4. Cancel Booking");
			System.out.println("5. Exit");
			System.out.println("6. Search Flights");
			System.out.print("Enter your choice: ");
			int choice = sc.nextInt();
			sc.nextLine(); // consume newline

			switch (choice) {
			case 1:
				System.out.println("\nAvailable Flights:");
				flightService.getAllFlights().forEach(System.out::println);
				break;

			case 2:
				System.out.print("Enter Customer ID: ");
				int cid = sc.nextInt();
				sc.nextLine();
				System.out.print("Enter Customer Name: ");
				String cname = sc.nextLine();
				System.out.print("Enter Customer Age: ");
				int cage = sc.nextInt();

				Customer customer = customerService.findCustomerById(cid);
				if (customer == null) {
					customer = new Customer(cid, cname, cage);
					customerService.addCustomer(customer);
				}

				System.out.println("\nSelect Flight by ID:");
				flightService.getAllFlights().forEach(System.out::println);
				int fid = sc.nextInt();

				Flight flight = flightService.findFlightById(fid);
				if (flight != null) {
					Booking booking = new Booking(++bookingIdCounter, customer, flight);
					bookingService.addBooking(booking);
					System.out.println("Booking successful! " + booking);
				} else {
					System.out.println("Invalid Flight ID!");
				}
				break;

			case 3:
				System.out.println("\nAll Bookings:");
				bookingService.getAllBookings().forEach(System.out::println);
				break;

			case 4:
				System.out.print("Enter Booking ID to cancel: ");
				int bid = sc.nextInt();
				bookingService.cancelBooking(bid);
				System.out.println("Booking cancelled if ID existed.");
				break;

			case 5:
				running = false;
				System.out.println("Exiting system... Thank you!");
				break;

			case 6:
				System.out.println("\nSearch by:");
				System.out.println("1. Flight ID");
				System.out.println("2. Flight Name");
				System.out.println("3. Flight Source");
				System.out.print("Enter choice: ");
				int searchChoice = sc.nextInt();
				sc.nextLine();

				switch (searchChoice) {
				case 1:
					System.out.print("Enter Flight ID: ");
					int sid = sc.nextInt();
					Flight f1 = flightService.findFlightById(sid);
					System.out.println(f1 != null ? f1 : "No flight found!");
					break;
				case 2:
					System.out.print("Enter Flight Name: ");
					String sname = sc.nextLine();
					flightService.findFlightByName(sname)
					.forEach(System.out::println);
					break;
				case 3:
					System.out.print("Enter Flight Source: ");
					String ssource = sc.nextLine();
					flightService.findFlightBySource(ssource)
					.forEach(System.out::println);
					break;
				default:
					System.out.println("Invalid search option!");
				}
				break;

			default:
				System.out.println("Invalid choice, try again.");
			}
		}

		sc.close();
	}

}

