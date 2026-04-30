package java8Feature;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.util.Date;

public class LocalDateAPI {

    public static void main(String[] args) {

        Date date = new Date();    // old way to get current date and time

        System.out.println(date);

        //current date and time in old way is not thread safe nd also it is mutable, so we can use LocalDate class which is immutable and thread safe

        LocalDate  today = LocalDate.now();   // new way to get current date
        System.out.println(today);

        // LocalDate class provides various methods to manipulate date, such as plusDays(), minusDays(), plusMonths(), minusMonths(), plusYears(), minusYears() etc.

        // problem statement: find the date after 10 days from today
        LocalDate futureDate = today.plusDays(10);
        System.out.println("Date after 10 days: " + futureDate);

        //.of() method is used to create a date object with specific date
        LocalDate specificDate = LocalDate.of(2022, 10, 5);
        System.out.println("Specific Date: " + specificDate);

        // Date operations
        LocalDate pastDate = today.minusDays(5);
        System.out.println("Date before 5 days: " + pastDate);
        // LocalDate class also provides methods to compare dates, such as isBefore(), isAfter(), isEqual() etc.

        if(today.isAfter(specificDate)) {
            System.out.println("Today is after specific date");
        } else {
            System.out.println("Today is before specific date");
        }

        // Age calculation
        LocalDate bornDate = LocalDate.of(2004, 10, 8);
        LocalDate persentDate = LocalDate.now();
        Period age = Period.between(bornDate,persentDate);
        System.out.println("Age: " + age.getYears() + " years, " + age.getMonths() + " months, " + age.getDays() + " days");

    }
}
