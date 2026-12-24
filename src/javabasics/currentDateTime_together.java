package datetime;
import java.time.*;
import java.time.format.*;
public class currentDateTime_together {

	public static void main(String[] args) {
		LocalDateTime datetime=LocalDateTime.now();
		
		DateTimeFormatter f=DateTimeFormatter.ofPattern("dd/MM/yyyy hh:mm:ss a");
		
		System.out.println(datetime.format(f));
        System.out.println(21+40);
	}

}
