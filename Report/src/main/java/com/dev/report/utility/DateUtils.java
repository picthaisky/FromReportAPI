package com.dev.report.utility;

import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;

public class DateUtils {
    public DateUtils() {
    }

    public static String toEng(Date date) {
        return getDate((Date)date, (String)"EN", (String)null, (String)null);
    }

    public static String toEngMedium(Date date) {
        return getDate((Date)date, (String)"EN", (String)null, "M");
    }

    public static String toEngMedium(String date) {
        return getDate((Date)getDate((String)date, (Integer)null, (Integer)null, "EN"), (String)"EN", (String)null, "M");
    }

    public static String toEngFull(Date date) {
        return getDate((Date)date, (String)"EN", (String)null, "F");
    }

    public static String toEngFull(String date) {
        return getDate((Date)getDate((String)date, (Integer)null, (Integer)null, "EN"), (String)"EN", (String)null, "F");
    }

    public static Date toEng(String date) {
        return getDate((String)date, (Integer)null, (Integer)null, "EN");
    }

    public static Date toEng(String date, int hour, int minute) {
        return getDate(date, hour, minute, "EN");
    }

    public static String toEng(Date date, String pattern) {
        return getDate((Date)date, (String)"EN", (String)pattern, (String)null);
    }

    public static String toThai(Date date) {
        return getDate((Date)date, (String)"TH", (String)null, (String)null);
    }

    public static String toThaiMedium(Date date) {
        return getDate((Date)date, (String)"TH", (String)null, "M");
    }

    public static String toThaiMedium(String date) {
        return getDate((Date)getDate((String)date, (Integer)null, (Integer)null, "EN"), (String)"TH", (String)null, "M");
    }

    public static String toThaiFull(Date date) {
        return getDate((Date)date, (String)"TH", (String)null, "F");
    }

    public static String toThaiFull(String date) {
        return getDate((Date)getDate((String)date, (Integer)null, (Integer)null, "EN"), (String)"TH", (String)null, "F");
    }

    public static Date toThai(String date) {
        return getDate((String)date, (Integer)null, (Integer)null, "TH");
    }

    public static Date toThai(String date, int hour, int minute) {
        return getDate(date, hour, minute, "TH");
    }

    public static String toThai(Date date, String pattern) {
        return getDate((Date)date, (String)"TH", (String)pattern, (String)null);
    }

    public static Timestamp toTimestamp(Date date) {
        return new Timestamp(date.getTime());
    }

    public static java.sql.Date toSqlDate(Date date) {
        return new java.sql.Date(date.getTime());
    }

    public static int getYearThai(Date date) {
        try {
            Calendar calendar = GregorianCalendar.getInstance();
            calendar.setTime(date);
            int thisYear = calendar.get(1);
            if (thisYear < 2300) {
                thisYear += 543;
                calendar.set(1, thisYear);
            }

            return calendar.get(1);
        } catch (Exception var3) {
            throw var3;
        }
    }

    public static int getYearEng(Date date) {
        try {
            Calendar calendar = GregorianCalendar.getInstance();
            calendar.setTime(date);
            int thisYear = calendar.get(1);
            if (thisYear > 2300) {
                thisYear -= 543;
                calendar.set(1, thisYear);
            }

            return calendar.get(1);
        } catch (Exception var3) {
            throw var3;
        }
    }

    public static int getMonth(Date date) {
        try {
            Calendar calendar = GregorianCalendar.getInstance();
            calendar.setTime(date);
            return calendar.get(2);
        } catch (Exception var2) {
            throw var2;
        }
    }

    public static int getDay(Date date) {
        try {
            Calendar calendar = GregorianCalendar.getInstance();
            calendar.setTime(date);
            return calendar.get(5);
        } catch (Exception var2) {
            throw var2;
        }
    }

    public static Timestamp getTimestamp() {
        return toTimestamp(new Date());
    }

    public static java.sql.Date getSqlDate() {
        return toSqlDate(new Date());
    }

    public static int getHour(Date date) {
        try {
            Calendar calendar = GregorianCalendar.getInstance();
            calendar.setTime(date);
            return calendar.get(11);
        } catch (Exception var2) {
            throw var2;
        }
    }

    public static int getMinute(Date date) {
        try {
            Calendar calendar = GregorianCalendar.getInstance();
            calendar.setTime(date);
            return calendar.get(12);
        } catch (Exception var2) {
            throw var2;
        }
    }

    private static String getDate(Date date, String chronology, String pattern, String format) {
        String result = null;

        try {
            date = date == null ? new Date() : date;
            Calendar calend = Calendar.getInstance();
            calend.setTime(date);
            int year = calend.get(1);
            int day = calend.get(7) - 1;
            if (chronology != null && chronology.equalsIgnoreCase("TH")) {
                year = year < 2300 ? year + 543 : year;
            } else {
                year = year > 2300 ? year - 543 : year;
            }

            calend.set(1, year);
            String[] dayArr;
            if (format != null && format.equalsIgnoreCase("M")) {
                if (chronology != null && chronology.equalsIgnoreCase("TH")) {
                    dayArr = new String[]{"ม.ค.", "ก.พ.", "มี.ค.", "เม.ย.", "พ.ค.", "มิ.ย.", "ก.ค.", "ส.ค.", "ก.ย.", "ต.ค.", "พ.ย.", "ธ.ค."};
                    result = getDay(date) + " " + dayArr[getMonth(date)] + " " + getYearThai(date);
                } else {
                    dayArr = new String[]{"JAN", "FEB", "MAR", "APR", "MAY", "JUN", "JUL", "AUG", "SEP", "OCT", "NOV", "DEC"};
                    result = getDay(date) + " " + dayArr[getMonth(date)] + " " + getYearEng(date);
                }
            } else if (format != null && format.equalsIgnoreCase("F")) {
                String[] monthArr;
                if (chronology != null && chronology.equalsIgnoreCase("TH")) {
                    dayArr = new String[]{"อาทิตย์", "จันทร์", "อังคาร", "พุธ", "พฤหัสบดี", "ศุกร์", "เสาร์"};
                    monthArr = new String[]{"มกราคม", "กุมภาพันธ์", "มีนาคม", "เมษายน", "พฤษภาคม", "มิถุนายน", "กรกฎาคม", "สิงหาคม", "กันยายน", "ตุลาคม", "พฤศจิกายน", "ธันวาคม"};
                    result = "วัน" + dayArr[day] + "ที่ " + getDay(date) + " " + monthArr[getMonth(date)] + " พ.ศ. " + getYearThai(date);
                } else {
                    dayArr = new String[]{"Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"};
                    monthArr = new String[]{"January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"};
                    result = dayArr[day] + " " + getDay(date) + " " + monthArr[getMonth(date)] + " " + getYearEng(date);
                }
            } else {
                pattern = pattern == null ? "dd/MM/yyyy" : pattern;
                SimpleDateFormat sdf = new SimpleDateFormat(pattern);
                result = sdf.format(calend.getTime().getTime());
            }

            return result;
        } catch (Exception var10) {
            throw var10;
        }
    }

    private static Date getDate(String date, Integer hour, Integer minute, String chronology) {
        new Date();

        try {
            date = date != null && !date.equals("") ? date : getDate((Date)(new Date()), (String)chronology, (String)null, (String)null);
            String[] dateArr = date.trim().split("/");
            int day = Integer.parseInt(dateArr[0]);
            int months = Integer.parseInt(dateArr[1]);
            int year = Integer.parseInt(dateArr[2]);
            if (chronology.equalsIgnoreCase("TH")) {
                year = year < 2300 ? year + 543 : year;
            } else {
                year = year > 2300 ? year - 543 : year;
            }

            Calendar calend = Calendar.getInstance(Locale.US);
            calend.set(1, year);
            calend.set(2, months - 1);
            calend.set(5, day);
            calend.set(11, hour == null ? 0 : hour);
            calend.set(12, minute == null ? 0 : minute);
            Date result = new Date(calend.getTime().getTime());
            return result;
        } catch (Exception var10) {
            throw var10;
        }
    }
}
