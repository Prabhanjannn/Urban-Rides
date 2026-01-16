package com.MySpringProject.BlaBlaCar.service;

import com.MySpringProject.BlaBlaCar.dto.BookingRequestDTO;
import com.MySpringProject.BlaBlaCar.dto.BookingResponseDTO;
import com.MySpringProject.BlaBlaCar.entity.Booking;
import com.MySpringProject.BlaBlaCar.entity.Ride;
import com.MySpringProject.BlaBlaCar.entity.User;
import com.MySpringProject.BlaBlaCar.repository.BookingRepository;
import com.MySpringProject.BlaBlaCar.repository.RideRepository;
import com.MySpringProject.BlaBlaCar.repository.UserRepository;
import com.MySpringProject.BlaBlaCar.enums.BookingStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final RideRepository rideRepository;
    private final UserRepository userRepository;

    public BookingService(BookingRepository bookingRepository,
                          RideRepository rideRepository,
                          UserRepository userRepository) {
        this.bookingRepository = bookingRepository;
        this.rideRepository = rideRepository;
        this.userRepository = userRepository;
    }

    // ================= CREATE BOOKING =================
    public BookingResponseDTO createBooking(BookingRequestDTO dto) {

        Ride ride = rideRepository.findById(dto.getRideId())
                .orElseThrow(() -> new RuntimeException("Ride not found"));

        User passenger = userRepository.findById(dto.getPassengerId())
                .orElseThrow(() -> new RuntimeException("Passenger not found"));

        if (!passenger.getRole().name().equals("PASSENGER")) {
            throw new RuntimeException("Only passengers can book rides");
        }

        // Prevent duplicate booking
        if (bookingRepository.existsByRideIdAndPassengerId(dto.getRideId(), dto.getPassengerId())) {
            throw new IllegalStateException("You already booked this ride");
        }

        Booking booking = new Booking();
        booking.setRide(ride);
        booking.setPassenger(passenger);
        booking.setStatus(BookingStatus.PENDING);

        return mapToResponse(bookingRepository.save(booking));
    }

    // ================= CONFIRM BOOKING =================
    public void confirmBooking(Long bookingId, Long driverId) {

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        Ride ride = booking.getRide();

        // Driver ownership check
        if (!ride.getDriver().getId().equals(driverId)) {
            throw new RuntimeException("You are not allowed to confirm this booking");
        }

        if (booking.getStatus() != BookingStatus.PENDING) {
            throw new RuntimeException("Booking already processed");
        }

        if (ride.getAvailableSeats() <= 0) {
            throw new RuntimeException("No seats available");
        }

        // Confirm booking & reduce seat
        booking.setStatus(BookingStatus.CONFIRMED);
        ride.setAvailableSeats(ride.getAvailableSeats() - 1);

        bookingRepository.save(booking);
        rideRepository.save(ride);
    }

    // ================= REJECT BOOKING =================
    public void rejectBooking(Long bookingId, Long driverId) {

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        if (!booking.getRide().getDriver().getId().equals(driverId)) {
            throw new RuntimeException("You are not allowed to reject this booking");
        }

        if (booking.getStatus() != BookingStatus.PENDING) {
            throw new RuntimeException("Booking already processed");
        }

        booking.setStatus(BookingStatus.REJECTED);
        bookingRepository.save(booking);
    }

    // ================= DRIVER VIEW =================
    public List<BookingResponseDTO> getBookingsForRideByDriver(Long rideId, Long driverId) {

        Ride ride = rideRepository.findById(rideId)
                .orElseThrow(() -> new RuntimeException("Ride not found"));

        if (!ride.getDriver().getId().equals(driverId)) {
            throw new RuntimeException("You are not allowed to view this ride");
        }

        return bookingRepository.findByRideId(rideId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // ================= PASSENGER VIEW =================
    public List<BookingResponseDTO> getBookingsByPassenger(Long passengerId) {
        return bookingRepository.findByPassengerId(passengerId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // ================= ADMIN VIEW =================
    public List<BookingResponseDTO> getAllBookings() {
        return bookingRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public BookingResponseDTO getBookingById(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Booking not found"));
        return mapToResponse(booking);
    }

    public void deleteBooking(Long id) {
        if (!bookingRepository.existsById(id)) {
            throw new RuntimeException("Booking not found");
        }
        bookingRepository.deleteById(id);
    }

    public void deleteAllBookings() {
        bookingRepository.deleteAll();
    }

    private BookingResponseDTO mapToResponse(Booking booking) {
        BookingResponseDTO dto = new BookingResponseDTO();

        dto.setId(booking.getId());
        dto.setRideId(booking.getRide().getId());
        dto.setOrigin(booking.getRide().getOrigin());
        dto.setDestination(booking.getRide().getDestination());
        dto.setPassengerId(booking.getPassenger().getId());
        dto.setPassengerName(booking.getPassenger().getName());
        dto.setStatus(booking.getStatus());
        dto.setDepartureTime(booking.getRide().getDepartureTime());

        User driver = booking.getRide().getDriver();
        dto.setDriverName(driver.getName());

        if (driver.getDriverProfile() != null) {
            dto.setCarDetails(driver.getDriverProfile().getCarDetails());
            dto.setDriverPhoneNumber(
                driver.getDriverProfile().getPhoneNumber()
            );
        } else {
            dto.setCarDetails("—");
            dto.setDriverPhoneNumber("—");
        }

        return dto;
    }
}