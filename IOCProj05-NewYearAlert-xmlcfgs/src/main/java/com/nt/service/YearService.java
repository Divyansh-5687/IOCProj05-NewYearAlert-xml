package com.nt.service;

import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.Locale;

public class YearService {

    public String getMonth() {
        // Get current month name
        return LocalDate.now().getMonth()
                .getDisplayName(TextStyle.FULL, Locale.ENGLISH);
    }
}

