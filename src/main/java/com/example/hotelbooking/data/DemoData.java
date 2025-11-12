package com.example.hotelbooking.data;

import com.example.hotelbooking.model.Hotel;
import com.example.hotelbooking.model.Room;

import java.util.ArrayList;
import java.util.List;

public class DemoData {
    private static List<Hotel> hotels = new ArrayList<>();
    private static List<Room> rooms = new ArrayList<>();

    static {
        // Kreiranje hotela
        hotels.add(new Hotel(1L, "Hotel Evropa", "Vladislava Skarića 5", 5, "Sarajevo"));
        hotels.add(new Hotel(2L, "Hotel Bristol", "Fra Filipa Lastrića 2", 4, "Sarajevo"));
        hotels.add(new Hotel(3L, "Hotel Hills", "Butmirska cesta 18", 4, "Sarajevo"));

        // Kreiranje soba za Hotel Evropa (ID=1)
        rooms.add(new Room(1L, "101", "Jednokrevetna", 80.0, 1, 1L));
        rooms.add(new Room(2L, "102", "Dvokrevetna", 120.0, 2, 1L));
        rooms.add(new Room(3L, "201", "Apartman", 200.0, 4, 1L));

        // Kreiranje soba za Hotel Bristol (ID=2)
        rooms.add(new Room(4L, "105", "Jednokrevetna", 70.0, 1, 2L));
        rooms.add(new Room(5L, "205", "Dvokrevetna", 110.0, 2, 2L));

        // Kreiranje soba za Hotel Hills (ID=3)
        rooms.add(new Room(6L, "301", "Apartman", 180.0, 3, 3L));
        rooms.add(new Room(7L, "302", "Dvokrevetna", 100.0, 2, 3L));
    }

    public static List<Hotel> getAllHotels() {
        return hotels;
    }

    public static List<Room> getAllRooms() {
        return rooms;
    }

    public static Hotel getHotelById(Long id) {
        return hotels.stream()
                .filter(hotel -> hotel.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public static Room getRoomById(Long id) {
        return rooms.stream()
                .filter(room -> room.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public static List<Room> getRoomsByHotelId(Long hotelId) {
        List<Room> hotelRooms = new ArrayList<>();
        for (Room room : rooms) {
            if (room.getHotelId().equals(hotelId)) {
                hotelRooms.add(room);
            }
        }
        return hotelRooms;
    }
}
