package com.skypay.hotel;

import java.util.Date;

public class Booking {

    private int userId;
    private int roomNumber;
    private RoomType roomType;
    private int pricePerNight;
    private Date checkIn;
    private Date checkOut;
    private int totalPrice;

    public Booking(User user, Room room, Date checkIn, Date checkOut, int totalPrice) {
        this.userId = user.getId();
        this.roomNumber = room.getRoomNumber();
        this.roomType = room.getType();
        this.pricePerNight = room.getPricePerNight();
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.totalPrice = totalPrice;
    }

    public boolean overlaps(Date in, Date out) {
        return !(checkOut.compareTo(in) <= 0 || checkIn.compareTo(out) >= 0);
    }

    @Override
    public String toString() {
        return "Booking{userId=" + userId +
                ", roomNumber=" + roomNumber +
                ", roomType=" + roomType +
                ", pricePerNight=" + pricePerNight +
                ", checkIn=" + checkIn +
                ", checkOut=" + checkOut +
                ", totalPrice=" + totalPrice + "}";
    }
}
