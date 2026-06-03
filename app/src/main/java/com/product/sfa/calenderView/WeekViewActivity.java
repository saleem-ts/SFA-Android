package com.product.sfa.calenderView;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.TargetApi;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.HomeActivity;
import com.product.sfa.R;
import com.product.sfa.customer.customerlist.CustomerListActivity;
import com.product.sfa.customer.customeroperation.Dynamic.CustomerOperationDynamicActivity;
import com.product.sfa.fieldservice.servicejob.ServiceJobDataModel;
import com.product.sfa.fieldservice.servicejob.servicejobdetail.ServiceJobDetailActivity;
import com.product.sfa.lmd.customer.customeroperation.CusOperationsDynamicActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ServiceJobHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.CustomerVisitStatusDataModel;
import com.prolificinteractive.materialcalendarview.CalendarDay;
import com.prolificinteractive.materialcalendarview.CalendarMode;
import com.prolificinteractive.materialcalendarview.MaterialCalendarView;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;

public class WeekViewActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners {

    private RelativeLayout calendarContainer;
    private int hourHeight = 120; // Each hour = 120 pixels
    List<Rect> eventRects = new ArrayList<>();
    private ArrayList<ServiceJobDataModel> service_list = new ArrayList<>();
    private ArrayList<ServiceJobDataModel> dates = new ArrayList<>();
    String customer_id,transaction_id,Date;
    ScrollView scrollView;
    String cus_id;
    private final ArrayList<CustomerDataModel> customer_list = new ArrayList<>();
    ImageView ivBack;
    RelativeLayout rl_title, rlBack,rl_calender;
    TextView tvActivityTitle;
    View albView;
    private ArrayList<CustomerVisitStatusDataModel> onGoingTransaction_list = new ArrayList<>();
    MaterialCalendarView calendarView;
    private View currentTimeLineView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ServiceJobHeaderTableAdapter.init(this);
        super.onCreate(savedInstanceState);
        try {
            setContentView(R.layout.activity_week_view);
            cast();
            initValuesToViews();
            getIntentValues();
            getItemDatafromDots();
            addTimeBlocks();
            calendarView.state().edit()
                    .setCalendarDisplayMode(CalendarMode.WEEKS)  // 👈 this sets week mode
                    .commit();

            calendarView.post(() -> {
                CalendarDay today = CalendarDay.today();

                // 👇 Double check: set today, highlight, and force redraw
                calendarView.setSelectedDate(today);
                calendarView.setCurrentDate(today);
                calendarView.invalidateDecorators();

                // Also trigger DB update and draw events for today
                String formattedToday = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Calendar.getInstance().getTime());
                Date = formattedToday;
                getItemDatafromDB(formattedToday);
            });
            calendarContainer.post(() -> {
                Log.d("DEBUG_DIM", "Container height=" + calendarContainer.getHeight());
            });
            drawCurrentTimeLine();
            scrollView.post(() -> {
                int hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY);
                int minute = Calendar.getInstance().get(Calendar.MINUTE);
                double currentTime = hour + (minute / 60.0);
                int scrollToY = (int) (currentTime * hourHeight);

                scrollView.scrollTo(0, scrollToY);

                // ✅ Delay this just slightly to ensure it's drawn after layout
                scrollView.postDelayed(this::drawCurrentTimeLine, 100);
            });
            listeners();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }


    private void cast() {
        try {
            calendarContainer = findViewById(R.id.calendar_container);

            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            rl_title = albView.findViewById(R.id.rl_title);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            scrollView = findViewById(R.id.scrollView);
            calendarView = findViewById(R.id.calendarView);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }
    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.serviceJob_calender));}
    private void listeners() {
        try {
            rlBack.setOnClickListener(view -> {
                finish();
            });
            calendarView.setOnDateChangedListener((widget, date, selected) -> {

                java.util.Calendar calendar = java.util.Calendar.getInstance();
                calendar.set(date.getYear(), date.getMonth(), date.getDay()); // Month is 0-based

                // Format to yyyy-MM-dd
                java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault());
                String formattedDate = sdf.format(calendar.getTime());
                Date = formattedDate;
                getItemDatafromDB(formattedDate);
                Toast.makeText(this, "Selected date: " + formattedDate, Toast.LENGTH_SHORT).show();
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void removeOnlyEventBlocks() {
        try {
            for (int i = calendarContainer.getChildCount() - 1; i >= 0; i--) {
                View child = calendarContainer.getChildAt(i);
                Object tag = child.getTag();
                if ("EVENT_BLOCK".equals(tag)) {
                    calendarContainer.removeViewAt(i);
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void drawCurrentTimeLine() {
        try {
            if (currentTimeLineView != null) {
                calendarContainer.removeView(currentTimeLineView);
            }

            Calendar now = Calendar.getInstance();
            int topMargin = (int) ((now.get(Calendar.HOUR_OF_DAY)
                    + now.get(Calendar.MINUTE) / 60.0) * hourHeight);
            Log.d("DEBUG_LINE", "Drawing line at topMargin=" + topMargin);

            View timeLine = new View(this);
            timeLine.setBackgroundColor(Color.RED);
            timeLine.setTag("CURRENT_TIME_LINE");

            RelativeLayout.LayoutParams lp = new RelativeLayout.LayoutParams(
                    RelativeLayout.LayoutParams.MATCH_PARENT,
                    8); // thickness
            lp.topMargin = topMargin;
            lp.leftMargin = 0;

            calendarContainer.addView(timeLine, lp);
            timeLine.bringToFront();
            currentTimeLineView = timeLine;
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }



    private void getIntentValues() {

        if (getIntent().hasExtra("cus_id")) {

            cus_id = getIntent().getStringExtra("cus_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }


    @TargetApi(Build.VERSION_CODES.O)
    private void getItemDatafromDots() {
        try {

            dates.clear(); // This is your list of ServiceJobDataModel with date set
            ArrayList<ServiceJobDataModel> list = ServiceJobHeaderTableAdapter.getAllJobHeaderDataCalender();

            HashSet<CalendarDay> eventDates = new HashSet<>();
            SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault());

            for (ServiceJobDataModel job : list) {
                DateTimeModel model2 = new DateTimeModel();
                model2.setValue(job.getEstimateStartTime());
                model2.setFromFormat(DateTimeModel.DD_MM_YY_HH_MM_3);
                model2.setToFormat(DateTimeModel.DD_MMM_YYYY_HH_MM);

                String dateStr = DateTimeUtils.parseTwoDateFormats(model2);
                int separatorIndex = dateStr.indexOf("|");
                String dateOnly = dateStr.substring(0, separatorIndex).trim(); // "17 Jun 2025"

                try {
                    java.util.Date date = sdf.parse(dateOnly);
                    Calendar calendar = Calendar.getInstance();
                    calendar.setTime(date);
                    CalendarDay day = CalendarDay.from(calendar);
                    eventDates.add(day);
                } catch (ParseException e) {
                    e.printStackTrace();
                }
            }

            // Apply decorator to calendar
            MaterialCalendarView calendarView = findViewById(R.id.calendarView);
            calendarView.addDecorator(new EventDecorator(Color.RED, eventDates));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }



    @TargetApi(Build.VERSION_CODES.O)
    private void getItemDatafromDB(String selectedDate) {
        try {
            removeOnlyEventBlocks();  // ✅ Only removes event blocks
            // calendarContainer.removeAllViews();  // ❗ Remove all views including old events
            eventRects.clear();                  // ❗ Clear overlap tracking
            addTimeBlocks();
            calendarContainer.post(() -> {
                Log.d("DEBUG_DIM", "Container height=" + calendarContainer.getHeight());
            });
            drawCurrentTimeLine();

            service_list.clear();
            ArrayList<ServiceJobDataModel> list = ServiceJobHeaderTableAdapter.getAllJobHeaderDataCalender(customer_id, selectedDate);
            for (int i = 0; i < list.size(); i++) {

                DateTimeModel model2 = new DateTimeModel();
                model2.setValue(list.get(i).getEstimateStartTime());
                Log.d("getEstimateStartTime", list.get(i).getEstimateStartTime());
                model2.setFromFormat(DateTimeModel.DD_MM_YY_HH_MM_3);
                model2.setToFormat(DateTimeModel.DD_MMM_YYYY_HH_MM);
                String date = DateTimeUtils.parseTwoDateFormats(model2);
                int separatorIndex = date.indexOf("|");
                String date1 = date.substring(0, separatorIndex).trim();
                String time = date.substring(separatorIndex + 1).trim();

                String[] durationParts = list.get(i).getExpDuration().split("hrs|mins");
                int hours = Integer.parseInt(durationParts[0].trim());
                int minutes = Integer.parseInt(durationParts[1].trim());

                // Parse the start time
                LocalTime startTime = LocalTime.parse(time);

                // Calculate the end time
                LocalTime endTime = startTime.plusHours(hours).plusMinutes(minutes);
                double endTimeDecimal = endTime.getHour() + endTime.getMinute() / 60.0;
                double startTimeDecimal = startTime.getHour() + startTime.getMinute() / 60.0;
                addEvent(list.get(i).getJobNumber(), list.get(i).getAssetSerialNo() + " - " + list.get(i).getAssetName(), startTimeDecimal, endTimeDecimal); // 5 PM to 7:30 PM


            }
            drawCurrentTimeLine();  // ✅ Call after events
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }


    private void addTimeBlocks() {
        try {
            int screenWidth = Resources.getSystem().getDisplayMetrics().widthPixels;
            int timeColumnWidth = (int) getResources().getDimension(R.dimen.time_label_width); // e.g., 120dp
            int leftPadding = (int) getResources().getDimension(R.dimen._5sdp);
            int lineStartX = timeColumnWidth + leftPadding;

            for (int i = 0; i < 24; i++) {
                final int hourIndex = i;

                // ---------- Time Label ----------
                TextView timeLabel = new TextView(this);
                timeLabel.setText(String.format(Locale.getDefault(), "%02d:00 %s",
                        (i % 12 == 0) ? 12 : i % 12,
                        (i < 12) ? "AM" : "PM"));
                timeLabel.setTextColor(Color.GRAY);
                timeLabel.setTextSize(14);

                // Rough vertical center for now
                RelativeLayout.LayoutParams labelParams = new RelativeLayout.LayoutParams(
                        ViewGroup.LayoutParams.WRAP_CONTENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT
                );
                labelParams.topMargin = i * hourHeight + (hourHeight / 2);
                labelParams.leftMargin = leftPadding;
                timeLabel.setLayoutParams(labelParams);
                calendarContainer.addView(timeLabel);

                // Adjust label vertically after layout
                timeLabel.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() {
                    @Override
                    public boolean onPreDraw() {
                        timeLabel.getViewTreeObserver().removeOnPreDrawListener(this);
                        int trueTop = hourIndex * hourHeight + (hourHeight / 2) - (timeLabel.getHeight() / 2);
                        RelativeLayout.LayoutParams updatedParams = (RelativeLayout.LayoutParams) timeLabel.getLayoutParams();
                        updatedParams.topMargin = trueTop;
                        timeLabel.setLayoutParams(updatedParams);
                        return true;
                    }
                });

                // ---------- Full Hour Line ----------
                View hourLine = new View(this);
                hourLine.setBackgroundColor(Color.LTGRAY);
                RelativeLayout.LayoutParams hourLineParams = new RelativeLayout.LayoutParams(
                        screenWidth, 1
                );
                hourLineParams.topMargin = i * hourHeight;
                calendarContainer.addView(hourLine, hourLineParams);

                // ---------- 30-Minute Line ----------
                View halfHourLine = new View(this);
                halfHourLine.setBackgroundColor(Color.parseColor("#CCCCCC")); // Lighter gray
                RelativeLayout.LayoutParams halfLineParams = new RelativeLayout.LayoutParams(
                        screenWidth - lineStartX, 1
                );
                halfLineParams.leftMargin = lineStartX;
                halfLineParams.topMargin = i * hourHeight + hourHeight / 2;
                calendarContainer.addView(halfHourLine, halfLineParams);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }




    private void addEvent(String title, String desc, double startHour, double endHour) {
        try {
            double duration = endHour - startHour;
            int top = (int) (startHour * hourHeight);
            int height = (int) (duration * hourHeight);

            int leftPadding = (int) getResources().getDimension(R.dimen._5sdp);
            int rightPadding = (int) getResources().getDimension(R.dimen._5sdp);
            //int gapBetweenTimeAndEvent = (int) getResources().getDimension(R.dimen._2sdp);

            // Width of the entire screen
            int screenWidth = Resources.getSystem().getDisplayMetrics().widthPixels;

            // Width of the time label column
            int timeColumnWidth = (int) getResources().getDimension(R.dimen.time_label_width); // you should define this

            // Calculate event's left and width
            int eventLeft = leftPadding + timeColumnWidth + 0;
            int eventWidth = screenWidth - eventLeft - rightPadding;

            // Create the layout
            LinearLayout eventLayout = new LinearLayout(this);
            eventLayout.setOrientation(LinearLayout.VERTICAL);
            eventLayout.setBackgroundColor(Color.parseColor("#99AADD"));
            eventLayout.setPadding(16, 16, 16, 16);
            eventLayout.setTag("EVENT_BLOCK");
            RelativeLayout.LayoutParams eventParams = new RelativeLayout.LayoutParams(
                    eventWidth,
                    height
            );
            eventParams.leftMargin = 210;
            eventParams.topMargin = top;
            eventParams.rightMargin = 16;
            eventLayout.setLayoutParams(eventParams);

            TextView titleView = new TextView(this);
            titleView.setText(title);
            titleView.setTextSize(15);
            titleView.setTypeface(Typeface.DEFAULT_BOLD);
            titleView.setTextColor(Color.WHITE);

            TextView descView = new TextView(this);
            descView.setText(desc);
            descView.setTextColor(Color.WHITE);

            eventLayout.addView(titleView);
            eventLayout.addView(descView);

            eventLayout.setOnClickListener(v -> {
                Toast.makeText(this, getResources().getString(R.string.Clicked) + title + "\n" + desc, Toast.LENGTH_SHORT).show();
                ArrayList<ServiceJobDataModel> list = ServiceJobHeaderTableAdapter.getJobCalender(title);

                if (list != null && !list.isEmpty()) {
                    ServiceJobDataModel model = list.get(0);
                    model.getCus_ID();
                    customer_list.addAll(CustomerTableAdapter.getAllJourneyCustomersForCalender(model.getCus_ID()));

                    if (cus_id.equals("0")) {
                        if (LoginSharedPref.getRouteType().equals("DO")) {
                            Intent intent = new Intent(this, CusOperationsDynamicActivity.class);
                            intent.putExtra("customer_id", model.getCus_ID());
                            intent.putExtra("customer_code", customer_list.get(0).getCus_Code());
                            intent.putExtra("customer_name", customer_list.get(0).getCus_Name());
                            intent.putExtra("customer_arabic", customer_list.get(0).getCusNameArabic());
                            intent.putExtra("transaction_count", customer_list.get(0).getTransaction_count());
                            intent.putExtra("transaction_id", transaction_id);
                            startActivity(intent);
                        } else {
                            Intent intent = new Intent(this, CustomerOperationDynamicActivity.class);
                            intent.putExtra("customer_id", model.getCus_ID());
                            intent.putExtra("customer_code", customer_list.get(0).getCus_Code());
                            intent.putExtra("customer_name", customer_list.get(0).getCus_Name());
                            intent.putExtra("customer_arabic", customer_list.get(0).getCusNameArabic());
                            intent.putExtra("transaction_count", customer_list.get(0).getTransaction_count());
                            intent.putExtra("transaction_id", transaction_id);
                            startActivity(intent);
                        }
                    } else {
                        if (cus_id.equals(model.getCus_ID())) {

                            if (LoginSharedPref.getRouteType().equals("DO")) {
                                Intent intent = new Intent(this, CusOperationsDynamicActivity.class);
                                intent.putExtra("customer_id", model.getCus_ID());
                                intent.putExtra("customer_code", customer_list.get(0).getCus_Code());
                                intent.putExtra("customer_name", customer_list.get(0).getCus_Name());
                                intent.putExtra("customer_arabic", customer_list.get(0).getCusNameArabic());
                                intent.putExtra("transaction_count", customer_list.get(0).getTransaction_count());
                                intent.putExtra("transaction_id", transaction_id);
                                startActivity(intent);

                            } else {
                                Intent intent = new Intent(this, CustomerOperationDynamicActivity.class);
                                intent.putExtra("customer_id", model.getCus_ID());
                                intent.putExtra("customer_code", customer_list.get(0).getCus_Code());
                                intent.putExtra("customer_name", customer_list.get(0).getCus_Name());
                                intent.putExtra("customer_arabic", customer_list.get(0).getCusNameArabic());
                                intent.putExtra("transaction_count", customer_list.get(0).getTransaction_count());
                                intent.putExtra("transaction_id", transaction_id);
                                startActivity(intent);
                            }

                        } else {
                            new CustomAlertDialog.Builder()
                                    .with(this)
                                    .setTitle(this.getResources().getString(R.string.alert))
                                    .setDescription("cus_name" + " - " + this.getResources().getString(R.string.is_in_progress))
                                    .setPositiveButtonText(this.getResources().getString(R.string.ok))
                                    .setTag("")
                                    .setListener(this)
                                    .isCancelable(false)
                                    .show();
                        }
                    }

                }
            });


            calendarContainer.addView(eventLayout);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }


    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}
