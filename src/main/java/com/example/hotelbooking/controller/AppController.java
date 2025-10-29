package com.example.hotelbooking.controller;

import com.example.hotelbooking.data.DemoData;
import com.example.hotelbooking.model.Hotel;
import com.example.hotelbooking.model.Room;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Controller
public class AppController {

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
        Hotel hotel = DemoData.getHotelById(room.getHotelId());

        model.addAttribute("room", room);
        model.addAttribute("hotel", hotel);
        return "room-details";
    }
}
