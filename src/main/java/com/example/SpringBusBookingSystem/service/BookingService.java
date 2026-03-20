package com.example.SpringBusBookingSystem.service;

import com.example.SpringBusBookingSystem.entity.Booking;
import com.example.SpringBusBookingSystem.entity.Bus;
import com.example.SpringBusBookingSystem.entity.Passenger;
import com.example.SpringBusBookingSystem.entity.User;
import com.example.SpringBusBookingSystem.entity.enums.BookingStatus;
import com.example.SpringBusBookingSystem.exceptions.InvalidException;
import com.example.SpringBusBookingSystem.exceptions.ResourceNotFoundException;
import com.example.SpringBusBookingSystem.repository.BookingRepository;
import com.example.SpringBusBookingSystem.repository.BusRepository;
import com.example.SpringBusBookingSystem.repository.PassengerRepository;
import com.example.SpringBusBookingSystem.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BookingService {
    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BusRepository busRepository;
    @Autowired
    private PassengerRepository passengerRepository;

    @Transactional
    public String createBooking(Booking booking) {

        Bus bus = busRepository.findById(booking.getBus().getId())
                .orElseThrow(() -> new RuntimeException("Bus not found"));

        System.out.println("Booking: " + booking);
        System.out.println("Bus: " + booking.getBus());

        int requestedSeats = booking.getPassengers().size();


        if (bus.getAvailableSeats() < requestedSeats) {
            throw new RuntimeException("Seats not available. Only " + bus.getAvailableSeats() + " seats left.");
        }

        booking.setBus(bus);

        bus.setAvailableSeats(bus.getAvailableSeats() - requestedSeats);

        //get user from spring security context
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        booking.setUser(user);

        //calculate fare
        Double totalFare = bus.getFare() * requestedSeats;
        booking.setTotalFare(totalFare);

        booking.setStatus(BookingStatus.CONFIRMED);

        //since passenger is the owning entity
        booking.getPassengers().forEach(p -> p.setBooking(booking));

        Booking savedBooking = bookingRepository.save(booking);

        return "Booking with id: " + savedBooking.getId()
                + " for date: " + savedBooking.getBooking_date()
                + " done successfully";
    }

    public List<Booking> getAllBookings(){
        return bookingRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Booking> getAllBookingsOfCurrentUser(){  //Long userId
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Long userId = user.getId();


        return bookingRepository.findByUser(user);
    }

    public Booking getBookingById(Long bookingId) {
        return bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with id: " + bookingId));
    }

    @Transactional
    public String cancelBooking(Long bookingId){
        Booking booking =bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with id: " + bookingId));

        if (booking.getStatus() == BookingStatus.CANCELLED) {
            throw new InvalidException("Booking already cancelled");
        }

        //restore seats
        Bus bus = booking.getBus();
        int seats = booking.getPassengers().size();
        bus.setAvailableSeats(bus.getAvailableSeats() + seats);

        booking.getPassengers().clear(); //this triggers orphan removal

        booking.setStatus(BookingStatus.CANCELLED);

        return "Booking cancelled for id: " + bookingId;
    }

    @Transactional
    public String cancelBookingOfPassenger(Long bookingId, Long passengerId){
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with id: " + bookingId));

        Passenger cancelPassenger = booking.getPassengers()
                .stream()
                .filter(passenger -> passenger.getId().equals(passengerId))
                .findFirst().orElseThrow(() -> new ResourceNotFoundException("Passenger not found with id: " + passengerId));

        Bus bus = booking.getBus();
        bus.setAvailableSeats(bus.getAvailableSeats()+1);

        booking.getPassengers().remove(cancelPassenger);

        return "Booking cancelled for passenger: " + cancelPassenger.getName();
    }
}
