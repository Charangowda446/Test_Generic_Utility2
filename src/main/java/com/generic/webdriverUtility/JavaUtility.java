package com.generic.webdriverUtility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtility {
	
	public int getRandomNumber() {
		
		Random random = new Random();
		int randomInt = random.nextInt();
		return randomInt;
		
	}
	
	public String getSystemDate() {
		
		Date dateObj = new Date();
		SimpleDateFormat sd = new SimpleDateFormat("yyyy-MM-dd");
		String date = sd.format(dateObj);
		return date;
	
	}
	
	public String getRequiredDate(int days) {
		
		SimpleDateFormat sd = new SimpleDateFormat("YYYY-MM-dd");
		Calendar cal = sd.getCalendar();
		cal.add(Calendar.DAY_OF_MONTH, days);
		String reqDate = sd.format(cal.getTime());
		return reqDate;
		
	}
	
}
