package com.egen.hsms.common.utill.common;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.Locale;

public class DateUtility {
	private static transient SimpleDateFormat date_Format_YYYY_MM_DD = new SimpleDateFormat("YYYY-MM-dd");
	private static transient SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH);

	public static LocalDate convertToLocalDateViaDate(Date dateToConvert) {
		return new java.sql.Date(dateToConvert.getTime()).toLocalDate();
	}

	public static Date getDate(LocalDate localDate) {
		return Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
	}

	public static Date getDateOrNullElse(String dateString) {
		if (dateString == null) {
			return null;
		}
		return Date.from(LocalDate.parse(dateString)
				.atStartOfDay(ZoneId.systemDefault()).toInstant());
	}
	
	public static LocalDate getDate(Date date) {
		return Instant.ofEpochMilli(date.getTime()).atZone(ZoneId.systemDefault()).toLocalDate();
	}

	public static Date plusDays(LocalDate localDate, int daysToAdd) {
		localDate = localDate.plusDays(daysToAdd);
		return Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
	}

	public static Date minusDays(LocalDate localDate, int daysToSubtract) {
		localDate = localDate.minusDays(daysToSubtract);
		return Date.from(localDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
	}

	public static String getDateAsFormat(Date date) {
		if (date == null)
			return "";
		return date_Format_YYYY_MM_DD.format(date);
	}

	public static boolean isBefore(Date start, Date end) {
		if (start == null || end == null)
			return false;
		LocalDate s = DateUtility.getDate(start);
		LocalDate e = DateUtility.getDate(end);

		return s.isBefore(e);
	}

	public static boolean isAfter(Date start, Date end) {
		if (start == null || end == null)
			return false;
		LocalDate s = DateUtility.getDate(start);
		LocalDate e = DateUtility.getDate(end);

		return s.isAfter(e);
	}

	public static boolean isEqual(Date start, Date end) {
		if (start == null || end == null)
			return false;
		LocalDate s = DateUtility.getDate(start);
		LocalDate e = DateUtility.getDate(end);

		return s.isEqual(e);
	}

	/**
	 * Returns today's date as java.util.Date object
	 *
	 * @return today's date as java.util.Date object
	 */
	public static Date today() {
		return new Date();
	}

	/**
	 * Returns today's date as yyyy-MM-dd format
	 *
	 * @return today's date as yyyy-MM-dd format
	 */
	public static String todayStr() {
		return date_Format_YYYY_MM_DD.format(today());
	}

	/**
	 * Returns the formatted String date for the passed java.util.Date object
	 *
	 * @param date
	 * @return
	 */
	public static String formattedDate(Date date) {
		return date != null ? date_Format_YYYY_MM_DD.format(date) : todayStr();
	}
	
	public static Date getDateByPattern(String dateString, String pattern) {
		try {
			SimpleDateFormat dateFormat = new SimpleDateFormat(pattern);
			return dateFormat.parse(dateString);
		} catch(ParseException pe) {
			return null;
		}
	}
	
	
}
