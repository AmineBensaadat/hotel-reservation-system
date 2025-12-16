package com.skypay.hotel;

import java.util.Calendar;
import java.util.Date;

public class Main {

    public static void main(String[] args) {

        Service service = new Service();

        service.setRoom(1, RoomType.STANDARD, 1000);
        service.setRoom(2, RoomType.JUNIOR, 2000);
        service.setRoom(3, RoomType.SUITE, 3000);

        service.setUser(1, 5000);
        service.setUser(2, 10000);

        try {
            service.bookRoom(1, 2, date(2026, 6, 30), date(2026, 7, 7));
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        try {
            service.bookRoom(1, 1, date(2026, 7, 7), date(2026, 7, 8));
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        try {
            service.bookRoom(2, 3, date(2026, 7, 7), date(2026, 7, 8));
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        service.setRoom(1, RoomType.SUITE, 10000);

        service.printAll();
        service.printAllUsers();
    }

    private static Date date(int year, int month, int day) {
        Calendar c = Calendar.getInstance();
        c.set(year, month - 1, day, 0, 0, 0);
        c.set(Calendar.MILLISECOND, 0);
        return c.getTime();
    }
}
