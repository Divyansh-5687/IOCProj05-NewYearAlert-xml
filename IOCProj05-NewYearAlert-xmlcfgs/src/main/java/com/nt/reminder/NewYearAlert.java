package com.nt.reminder;

import com.nt.service.YearService;

public class NewYearAlert {
    private YearService yearService;
    
    
	public void setYearService(YearService yearService) {
		this.yearService = yearService;
	}
	
	public void CheckMonthEnd() {
		String month=yearService.getMonth();
		if(month.equalsIgnoreCase("january")) {
			System.out.println("Happy New Year");
		}
		else if(month.equalsIgnoreCase("December")) {
			System.out.println("Get Ready Of the New Year!");
		}
		else {
			System.out.println("Regular Month!");
		}
	}
    
    
}
