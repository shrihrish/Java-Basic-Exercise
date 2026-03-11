package streams;

import java.time.LocalDate;
import java.time.Period;
import java.time.temporal.ChronoUnit;
import java.util.Calendar;
import java.util.Date;
import java.util.Scanner;
import java.util.stream.Stream;
import java.text.SimpleDateFormat;
import java.time.*;


public class CalculateDays {
	
	static int	findDifferences(String startdate,String enddate) throws Exception{
		int workingdays;
		System.out.println("Enter the start date : ");
		

		SimpleDateFormat s1 = new SimpleDateFormat("dd-M-yyyy");
		//SimpleDateFormat s2 =  new SimpleDateFormat("dd-M-yyyy HH:mm:ss");
		
		Calendar fromdate  =  Calendar.getInstance();
		startdate.setTime(s1.parse(fromdate));
		Calendar enddate = Calendar.getInstance();
		enddate.setTime(s1.parse(enddate));
		
		while(!startdate.after(enddate)) {
			int day =  startdate.get(Calendar.DAY_OF_WEEK);
			System.out.println(day);
			if((day != Calendar.SATURDAY   )&& (day!= Calendar.SUNDAY)) {
				workingdays++;
			}
			startdate.add(Calendar.DATE, 1);
		}
		return workingdays;
	}


		//Readable startdate = LocalDate.of(2024, 07, 19);
		
		//LocalDate enddate = LocalDate.of(2025, 02, 28) ;
		
		//Period gap =  Period.between(enddate, startdate);
		
		//System.out.println();
	
	

	public static void main(String[] args) throws Exception {
		
		
		
		//String startdate  ="01-01-2018 00:00:00";
		//String enddate = "31-12-2018 23:59:59";
	
		findDifferences("01-01-2018","31-12-2018");
		
	}

	}


