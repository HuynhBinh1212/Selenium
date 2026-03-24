package helpers;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class DateUtils {

	private static final Calendar calendar;
	private static final SimpleDateFormat dateFormat;

	static {
		calendar = Calendar.getInstance();
		dateFormat = new SimpleDateFormat();
	}

	public static Date getTime(Date date, Integer hour, Integer minute, Integer second) {
		calendar.setTime(date);

		if (!CheckUtil.isNullOrEmpty(hour)) {
			calendar.set(Calendar.HOUR_OF_DAY, hour);
		}
		if (!CheckUtil.isNullOrEmpty(minute)) {
			calendar.set(Calendar.MINUTE, minute);
		}
		if (!CheckUtil.isNullOrEmpty(second)) {
			calendar.set(Calendar.SECOND, second);
			calendar.set(Calendar.MILLISECOND, 0);
		}

		return calendar.getTime();
	}

	public static Date getSystemTime() {
		Calendar c;

		c = Calendar.getInstance();

		return getTime(c.getTime(), null, null, null);
	}

	public static String format(Date date, String format) {
		dateFormat.applyPattern(format);

		return dateFormat.format(date);
	}

	public static Date parse(String date, String format) {
		Date result;
		DateFormat formatter;

		result = null;
		formatter = new SimpleDateFormat(format);

		try {
			result = formatter.parse(date);
		} catch (ParseException ignored) {
		}

		return result;
	}
	public static String formatDate(Date date, String format) {
		dateFormat.applyPattern(format);

		return dateFormat.format(date);
	}

}
