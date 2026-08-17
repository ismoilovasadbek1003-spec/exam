package uz.pdp.task3;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class Main {
    public static void main(String[] args) throws ParseException {

        LocalTime startLocalTime = LocalTime.of(9,30);
        LocalTime endLocalTime = LocalTime.of(14,15);
        Duration between = Duration.between(startLocalTime, endLocalTime);
        System.out.println(between);



        String s = "17.08.2026";

        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd.MM.yyyy");
        Date format = simpleDateFormat.parse(s);
        System.out.println(format);

        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern(s);
        LocalDate localDate = LocalDate.parse(s,dateTimeFormatter);
        System.out.println(localDate);


    }
}
