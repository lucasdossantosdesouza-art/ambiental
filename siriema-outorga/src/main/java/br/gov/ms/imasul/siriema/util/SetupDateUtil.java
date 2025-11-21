package br.gov.ms.imasul.siriema.util;

import java.util.Calendar;
import java.util.Date;

public class SetupDateUtil {

    public static Date transformDateSetupHoursMinutesSeconds(Date date, int hours, int minutes, int seconds) {
        try {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(date.getTime());
            calendar.set(Calendar.HOUR_OF_DAY, hours);
            calendar.set(Calendar.MINUTE, minutes);
            calendar.set(Calendar.SECOND, seconds);
            calendar.set(Calendar.MILLISECOND, 000);
            return calendar.getTime();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return date;
    }
}
