package com.pluralsight;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

public class App {
    public static void main(String[] args) {
        ZonedDateTime today = ZonedDateTime.now();

        DateTimeFormatter formatter1 = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        String formattedDate1 = today.format(formatter1);
        System.out.println("Today is: " + formattedDate1);

        DateTimeFormatter formatter2 = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        String formattedDate2 = today.format(formatter2);
        System.out.println("Today is: " + formattedDate2);

        DateTimeFormatter formatter3 = DateTimeFormatter.ofPattern("EEEE dd, yyyy");
        String formattedDate3 = today.format(formatter3);
        System.out.println("Today is: " + formattedDate3);

        DateTimeFormatter formatter4 = DateTimeFormatter.ofPattern("EEEE,MMM dd, yyyy  HH:mm").withZone(ZoneId.of("GMT"));
        String formattedDate4 = today.format(formatter4);
        System.out.println("Today is: " + formattedDate4);



    }
}
