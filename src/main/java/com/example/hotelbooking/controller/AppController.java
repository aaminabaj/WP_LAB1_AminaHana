package com.example.hotelbooking.controller;

import com.example.hotelbooking.data.DemoData;
import com.example.hotelbooking.model.Booking;
import com.example.hotelbooking.model.Hotel;
import com.example.hotelbooking.model.Room;
import com.example.hotelbooking.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class AppController {

    @Autowired
    private BookingRepository bookingRepository;

    @GetMapping("/")
    public String home() {
        return "redirect:/hotels";
    }

    // GET ruta 1: Prikazuje sve hotele
    @GetMapping("/hotels")
    public String getAllHotels(Model model) {
        List<Hotel> hotels = DemoData.getAllHotels();
        model.addAttribute("hotels", hotels);
        return "hotels";
    }

    // GET ruta 2: Prikazuje sve sobe
    @GetMapping("/rooms")
    public String getAllRooms(Model model) {
        List<Room> rooms = DemoData.getAllRooms();
        List<Hotel> hotels = DemoData.getAllHotels();
        model.addAttribute("rooms", rooms);
        model.addAttribute("hotels", hotels);
        return "rooms";
    }

    // GET ruta 3: Prikazuje detalje sobe po ID-u
    @GetMapping("/room/{id}")
    public String getRoomById(@PathVariable Long id, Model model) {
        Room room = DemoData.getRoomById(id);
        if (room != null) {
            Hotel hotel = DemoData.getHotelById(room.getHotelId());
            model.addAttribute("room", room);
            model.addAttribute("hotel", hotel);
        }
        return "room-details";
    }

    @GetMapping("/bookings")
    public String getAllBookings(Model model) {
        List<Booking> bookings = bookingRepository.findAll();
        List<Room> rooms = DemoData.getAllRooms();
        List<Hotel> hotels = DemoData.getAllHotels();
        model.addAttribute("bookings", bookings);
        model.addAttribute("rooms", rooms);
        model.addAttribute("hotels", hotels);
        return "bookings";
    }

    @GetMapping("/booking/new")
    public String showAddBookingForm(Model model) {
        List<Room> rooms = DemoData.getAllRooms();
        List<Hotel> hotels = DemoData.getAllHotels();
        model.addAttribute("booking", new Booking());
        model.addAttribute("rooms", rooms);
        model.addAttribute("hotels", hotels);
        return "booking-form";
    }

    @PostMapping("/booking/save")
    public String saveBooking(@ModelAttribute Booking booking) {
        bookingRepository.save(booking);
        return "redirect:/bookings";
    }

    @GetMapping("/booking/edit/{id}")
    public String showEditBookingForm(@PathVariable Long id, Model model) {
        Booking booking = bookingRepository.findById(id).orElse(null);
        List<Room> rooms = DemoData.getAllRooms();
        List<Hotel> hotels = DemoData.getAllHotels();
        model.addAttribute("booking", booking);
        model.addAttribute("rooms", rooms);
        model.addAttribute("hotels", hotels);
        return "booking-form";
    }

    @PostMapping("/booking/update/{id}")
    public String updateBooking(@PathVariable Long id, @ModelAttribute Booking booking) {
        booking.setId(id);
        bookingRepository.save(booking);
        return "redirect:/bookings";
    }

    @GetMapping("/booking/delete/{id}")
    public String deleteBooking(@PathVariable Long id) {
        bookingRepository.deleteById(id);
        return "redirect:/bookings";
    }
}
