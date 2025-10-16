package Practice;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ResultSorting {
    static String eid="";

    public static void main(String[] args) throws ParseException {
        //String contestSchedule="31/10/2022 06:00 PM";
        eid="abc";
        test(eid);
        Seats seats=new Seats("F","B");

        Car car=new Car("Red",seats);
        Seats seat = car.getSeat();
        seat.setS1("G");
        System.out.println(seat.getS1());
        System.out.println(car.getSeat().getS1());
        /*String contestSchedule="31/10/2022 06:00 PM GMT+5:30";
        SimpleDateFormat formatter=new SimpleDateFormat("dd/MM/yyyy hh:mm aa z");
        Date contestDateFormatted= null;
        try {
            contestDateFormatted = formatter.parse(contestSchedule);
            System.out.println(contestDateFormatted);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        String formatted = new SimpleDateFormat("dd/MM/yyyy hh:mm aa")
                .format(contestDateFormatted);
        System.out.println(formatted);


        System.out.println("Current DateTime: " + new Date());*/



        /*SimpleDateFormat formatter2=new SimpleDateFormat("dd/MM/yyyy hh:mm aa");
        String formattedDate = formatter2.format(contestDateFormatted);
        System.out.println(formattedDate);*/
        /*DateFormat gmtFormat = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss.SSS");
        TimeZone gmtTime = TimeZone.getTimeZone("GMT");
        gmtFormat.setTimeZone(gmtTime);
        String format = gmtFormat.format(contestDateFormatted);
        System.out.println("Current DateTime in GMT : " + format);*/

        /*ZonedDateTime gmTime = LocalDateTime.parse(formattedDate, DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss.SSS")).atZone(ZoneId.of("GMT"));
        System.out.println(gmTime);
        LocalDateTime localTime = gmTime.withZoneSameInstant(ZoneId.systemDefault()).toLocalDateTime();
        System.out.println(localTime);

        Date date = Date.from(localTime.atZone(ZoneId.systemDefault()).toInstant());
        System.out.println(date);
*/



    }


    static void  test(String eid)
    {
        System.out.println(eid);
    }
}
