package com.product.sfa.utils.datetime;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

import static com.product.sfa.utils.datetime.DateTimeModel.HH_MM_A_1;

/**
 * Created by Ecosoft Solutions on 11,July,2019
 **/
public class DateTimeUtils {

    public static String getCurrentTime() {
        SimpleDateFormat sdf = new SimpleDateFormat(HH_MM_A_1, Locale.getDefault());
        return sdf.format(new Date());
    }

    public static String getCurrentDateTimeFromFormat(String format) {
        SimpleDateFormat sdf = new SimpleDateFormat(format, Locale.US);
        return sdf.format(new Date());
    }
    public static Date convertStringToDate(String format,String StrDate) {
        SimpleDateFormat sdf = new SimpleDateFormat(format, Locale.getDefault());
        Date date = null;
        try {
            date = sdf.parse(StrDate);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return date;

    }

    public static String convertDateToString(String format,Date date) {
        SimpleDateFormat dateFormat = new SimpleDateFormat(format, Locale.getDefault());
        return dateFormat.format(date);
    }

    /**
     * Pass the {@link DateTimeModel} object with values
     *
     * @param model {@link DateTimeModel}
     */
    public static String parseTwoDateFormats(DateTimeModel model) {
        if (model == null) {
            throw new IllegalStateException("model class must not be null");
        }
        if (model.getValue() == null) {
            throw new IllegalStateException("dateTime must not be null");
        }
        if (model.getFromFormat() == null) {
            throw new IllegalStateException("fromFormat must not be null");
        }
        if (model.getToFormat() == null) {
            throw new IllegalStateException("toFormat must not be null");
        }
        String dateAndTime = "";
        try {
            SimpleDateFormat format = new SimpleDateFormat(model.getFromFormat(), Locale.US);
            Date date = format.parse(model.getValue());
            SimpleDateFormat fmttime = new SimpleDateFormat(model.getToFormat(), Locale.US);
            if (date != null) {
                dateAndTime = fmttime.format(date);
            }
        } catch (ParseException e) {
            dateAndTime = "";
        }
        return dateAndTime;
    }
    public static String parseTwoDifferentDateFormats(DateTimeModel model) {
        if (model == null) {
            throw new IllegalStateException("model class must not be null");
        }
        if (model.getValue() == null) {
            throw new IllegalStateException("dateTime must not be null");
        }
        if (model.getToFormat() == null) {
            throw new IllegalStateException("toFormat must not be null");
        }

        String dateAndTime = "";
        String[] possibleFormats = {DateTimeModel.DD_MM_YYYY,DateTimeModel.DD_MMM_YYYY_1};

        for (String formatStr : possibleFormats) {
            try {
                SimpleDateFormat format = new SimpleDateFormat(formatStr, Locale.US);
                Date date = format.parse(model.getValue());
                SimpleDateFormat fmttime = new SimpleDateFormat(model.getToFormat(), Locale.US);
                if (date != null) {
                    dateAndTime = fmttime.format(date);
                    break; // Exit loop if parsing is successful
                }
            } catch (ParseException e) {
                // Continue to the next format
            }
        }

        if (dateAndTime.isEmpty()) {
            throw new IllegalStateException("Failed to parse date with provided formats");
        }

        return dateAndTime;
    }


}
