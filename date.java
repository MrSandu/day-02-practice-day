import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class date {
    public static void main(String[] args){
     LocalDate today = LocalDate.now();
     LocalTime currenTime = LocalTime.now();
     String monthName = today.format(DateTimeFormatter.ofPattern("MMMM"));
       DateTimeFormatter format12 = DateTimeFormatter.ofPattern("hh:mm:ss ");
        

    
        DateTimeFormatter format24 = DateTimeFormatter.ofPattern("HH:mm:ss");

      System.out.println(today);
       System.out.println(monthName); 
    System.out.println(currenTime);
    System.out.println("12-Hour Format: " + currenTime.format(format12));
    
        System.out.println("24-Hour Format: " + currenTime.format(format24));
}
     
}
