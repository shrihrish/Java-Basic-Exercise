package streams;
import java.time.*;

import java.time.LocalDate;

public class AddingDaysToCurrentDate {

	public static void main(String[] args) {
		LocalDate date = LocalDate.of(2024, 01, 24);
		LocalDate d = date.plusDays(100);
		System.out.println(d);

	}

}
