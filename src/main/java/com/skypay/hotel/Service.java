package com.skypay.hotel;

import java.util.*;

public class Service {

    private ArrayList<Room> rooms = new ArrayList<>();
    private ArrayList<User> users = new ArrayList<>();
    private ArrayList<Booking> bookings = new ArrayList<>();

    public void setRoom(int roomNumber, RoomType roomType, int roomPricePerNight) {
        Room room = findRoom(roomNumber);
        if (room == null) {
            rooms.add(new Room(roomNumber, roomType, roomPricePerNight));
        } else {
            room.update(roomType, roomPricePerNight);
        }
    }

    public void setUser(int userId, int balance) {
        if (findUser(userId) == null) {
            users.add(new User(userId, balance));
        }
    }

    public void bookRoom(int userId, int roomNumber, Date checkIn, Date checkOut) {
        if (!checkIn.before(checkOut)) {
            throw new IllegalArgumentException("Invalid dates");
        }

        User user = findUser(userId);
        Room room = findRoom(roomNumber);

        if (user == null || room == null) {
            throw new IllegalArgumentException("User or Room not found");
        }

        for (Booking b : room.getBookings()) {
            if (b.overlaps(checkIn, checkOut)) {
                throw new IllegalStateException("Room already booked");
            }
        }

        long nights = (checkOut.getTime() - checkIn.getTime()) / (1000 * 60 * 60 * 24);
        int totalPrice = (int) nights * room.getPricePerNight();

        user.debit(totalPrice);

        Booking booking = new Booking(user, room, checkIn, checkOut, totalPrice);
        room.getBookings().add(booking);
        bookings.add(booking);
    }

    public void printAll() {
        System.out.println("---- BOOKINGS ----");
        ListIterator<Booking> it = bookings.listIterator(bookings.size());
        while (it.hasPrevious()) {
            System.out.println(it.previous());
        }
    }

    public void printAllUsers() {
        System.out.println("---- USERS ----");
        ListIterator<User> it = users.listIterator(users.size());
        while (it.hasPrevious()) {
            System.out.println(it.previous());
        }
    }

    private User findUser(int id) {
        return users.stream().filter(u -> u.getId() == id).findFirst().orElse(null);
    }

    private Room findRoom(int number) {
        return rooms.stream().filter(r -> r.getRoomNumber() == number).findFirst().orElse(null);
    }
}
