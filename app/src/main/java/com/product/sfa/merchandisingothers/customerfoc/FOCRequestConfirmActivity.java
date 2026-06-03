package com.product.sfa.merchandisingothers.customerfoc;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.app.DatePickerDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.ItemListDataModel;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TemporaryCustomerFocDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.TransactionIDTableAdapter;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.TransactionIdDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import static com.product.sfa.utils.volley.Constants.PostCustomerFOCApprovalKeys;
import static com.product.sfa.utils.volley.Constants.PostCustomerFOCApprovalPHP;
import static com.product.sfa.utils.volley.Constants.PostCustomerFOCApprovalTag;

public class FOCRequestConfirmActivity extends AppCompact implements DatePickerDialog.OnDateSetListener, CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack{

    RelativeLayout cvToDate,cvFromDate;
    TextView tvToDate,tvFromDate;
    EditText etComments;
    Button btnProceed;
    ProgressBar progressBar;
    String customer_id,transaction_id,fromPage;
    RelativeLayout rlDate, rlBack,rlRemarks;
    TextView tvActivityTitle;
    View albView;
    Boolean fromdate=false,todate=false;
    Boolean isfromdateset=false,istodateset=false;
    LanguageManager languageManager;
    private ArrayList<CustomerFocDatamodel> item_list_new = new ArrayList<>();
    private LogFile logFile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_focrequest_confirm);
        getIntentValues();
        cast();
        initValuesToViews();
        listener();
    }
    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            fromPage = getIntent().getStringExtra("fromPage");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }
    @Override
    public void onBackPressed() {
        finish();


    }

    @Override
    protected void onDestroy() {
        Dialog dialog = new Dialog(this);
        super.onDestroy();
        if (dialog != null) {
            dialog.dismiss();
        }
    }


    private void cast() {
        albView = findViewById(R.id.ab_order);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        rlBack = albView.findViewById(R.id.rl_back);
        cvFromDate = findViewById(R.id.cv_from_date);
        cvToDate = findViewById(R.id.cv_to_date);
        tvFromDate = findViewById(R.id.tv_select_from_date);
        tvToDate = findViewById(R.id.tv_select_to_date);
        etComments = findViewById(R.id.et_remark);
        rlDate = findViewById(R.id.rl_date);
        rlRemarks = findViewById(R.id.rl_remarks);
        btnProceed = findViewById(R.id.btn_proceed_collection_detail);
        languageManager = new LanguageManager(this);
        progressBar = new ProgressBar(this);
        if (logFile == null)
            logFile = new LogFile(this);

    }
    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.foc_request));
    }
    private void listener() {
        rlBack.setOnClickListener(view -> {
          finish();
        });
        btnProceed.setOnClickListener(view -> {
            if (!isfromdateset || !istodateset)
                showAlertDialog("", getResources().getString(R.string.please_select_from_to_date), getResources().getString(R.string.ok), "", "");
            else {
                // Parse the dates from the TextViews
                String fromDateString = tvFromDate.getText().toString();
                String toDateString = tvToDate.getText().toString();

                SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy", Locale.ENGLISH); // Use the date format you expect
                try {
                    Date fromDate = dateFormat.parse(fromDateString);
                    Date toDate = dateFormat.parse(toDateString);

                    // Compare dates
                    if (toDate != null && fromDate != null && toDate.before(fromDate)) {
                        showAlertDialog("", getResources().getString(R.string.to_date_should_be_greater), getResources().getString(R.string.ok), "", "");
                    } else {
                            showAlertDialog("", getResources().getString(R.string.Do_you_want_to_proceed), getResources().getString(R.string.yes), getResources().getString(R.string.no), "proceed");

                    }
                } catch (ParseException e) {
                    e.printStackTrace();
                    showAlertDialog("", getResources().getString(R.string.invalid_date_format), getResources().getString(R.string.ok), "", "");
                }
            }


        });
        cvToDate.setOnClickListener(v -> {
            if(isfromdateset) {

            todate=true;
            showDatePickerDialog();
        }else{
            showAlertDialog("", getResources().getString(R.string.please_select_from_date), getResources().getString(R.string.ok), "", "");

        }
        });
        cvFromDate.setOnClickListener(v -> {
                fromdate = true;
                showDatePickerDialog();

        });
    }
    private void showDatePickerDialog() {
        changeLanguage("en");

        // Get today's date
        Calendar calendar = Calendar.getInstance();

        // Max selectable date (2 months from today)
        Calendar maxCalendar = Calendar.getInstance();
        maxCalendar.add(Calendar.MONTH, 2);

        DatePickerDialog datePickerDialog;

        if (todate && isfromdateset) {
            try {
                // Get the already selected "From Date"
                SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
                Calendar fromDate = Calendar.getInstance();
                fromDate.setTime(sdf.parse(tvFromDate.getText().toString()));

                // Set min date for "To Date" as the selected "From Date"
                calendar.setTime(fromDate.getTime());
            } catch (ParseException e) {
                e.printStackTrace();
            }
        }

        datePickerDialog = new DatePickerDialog(
                this,
                this,
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
        );

        // Set min and max dates
        datePickerDialog.getDatePicker().setMinDate(calendar.getTimeInMillis());
        datePickerDialog.getDatePicker().setMaxDate(maxCalendar.getTimeInMillis());

        datePickerDialog.setOnCancelListener(dialog -> {
            if (languageManager.getLang().equals("ar")) {
                changeLanguage("ar");
            }
        });

        datePickerDialog.setCancelable(false);
        datePickerDialog.show();
    }


    private void changeLanguage(String langCode) {
        Locale locale = new Locale(langCode);
        Locale.setDefault(locale);
        Resources resources = this.getResources();
        Configuration configuration = resources.getConfiguration();
        configuration.locale = locale;
        configuration.setLayoutDirection(locale);
        resources.updateConfiguration(configuration, resources.getDisplayMetrics());
    }


    @Override
    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
        // Get the selected date
        Calendar selectedDate = Calendar.getInstance();
        selectedDate.set(year, month, dayOfMonth);

        // Check if the selected date is today and not a weekend
        Calendar today = Calendar.getInstance();

            // Set the next available weekday as the selected date
            setSelectedDate(selectedDate);

    }
    private void setSelectedDate(Calendar selectedDate) {
        // Format the selected date
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
        String formattedDate = sdf.format(selectedDate.getTime());

        if (todate) {
            // Check if "From Date" is already set
            if (isfromdateset) {
                try {
                    // Parse the "From Date" from the TextView
                    Calendar fromDate = Calendar.getInstance();
                    fromDate.setTime(sdf.parse(tvFromDate.getText().toString()));

                    // Compare "To Date" with "From Date"
                    if (selectedDate.compareTo(fromDate) <= 0) {
                        // Show alert if "To Date" is not greater
                        showAlertDialog(
                                "",
                                getResources().getString(R.string.to_date_must_be_after_from_date),
                                getResources().getString(R.string.ok),
                                "",
                                ""
                        );
                        if (languageManager.getLang().equals("ar")) {
                            changeLanguage("ar");
                        }
                        tvToDate.setText(R.string.To_Date);
                        istodateset = false;
                        return; // Exit without setting the date
                    }
                } catch (ParseException e) {
                    e.printStackTrace();
                }
            }

            // Set "To Date" to the TextView
            tvToDate.setText(formattedDate);
            istodateset = true;
        } else if (fromdate) {
            // Set "From Date" to the TextView
            tvFromDate.setText(formattedDate);
            isfromdateset = true;
            if (languageManager.getLang().equals("ar")) {
                changeLanguage("ar");
            }
            // Clear "To Date" since it may no longer be valid
            tvToDate.setText(R.string.To_Date);
            istodateset = false;
        }

        // Reset the flags
        todate = false;
        fromdate = false;
        if (languageManager.getLang().equals("ar")) {
            changeLanguage("ar");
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
    private void getInscustomerfoc() {
        String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);


        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + PostCustomerFOCApprovalPHP)
                    .setTag(PostCustomerFOCApprovalTag)
                    .setListener(this)
                    .setKeys(PostCustomerFOCApprovalKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),customer_id, (String) tvFromDate.getText(), (String) tvToDate.getText(),LoginSharedPref.getUsrId(), String.valueOf(etComments.getText()),Detaildata(),LoginSharedPref.getRotCompanyCode(),StartEndDayProcessSharedPref.getUdpId(),cseID})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }


    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("proceed")) {
            getInscustomerfoc();
        }


    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case PostCustomerFOCApprovalTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()&& !isFinishing()) {
                        progressBar.dismiss();
                    }

                } else {
                    try {
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.PostCustomerFOCApprovalJson,
                                Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {
                            if (res[0][1].contains("Success")) {
                                TemporaryCustomerFocDetailsTableAdapter.deleteTempOrderRequestTable();
                                TransactionIdDataModel model = new TransactionIdDataModel();
                                model.setTransactionId(transaction_id);
                                model.setType("CFOC");
                                TransactionIDTableAdapter.insertTransaction(model);
                                if (progressBar.isShowing() && !isFinishing()) {
                                    progressBar.dismiss();
                                }

                                Intent intent = new Intent();

                                setResult(RESULT_OK, intent);
                                finish();

                            } else {
                                showAlertDialog("", getResources().getString(R.string.Foc_Request_add_failed), getResources().getString(R.string.yes), "", "Exit");
                            }
                        }



                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.PostCustomerFOCApprovalPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
                }

            break;
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == Constants.PostCustomerFOCApprovalTag) {
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.PostCustomerFOCApprovalPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
        }
    }
    private String Detaildata() {
        item_list_new = TemporaryCustomerFocDetailsTableAdapter.getNewCollectionDetailsToSave();//customer_id, payment_type);

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < item_list_new.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("prdID", item_list_new.get(i).getCld_itm_id());
                obj.put("HUOM", item_list_new.get(i).getSelectedHigherUom());
                obj.put("HQty", item_list_new.get(i).getCaseQty());
                obj.put("LUOM", item_list_new.get(i).getSelectedLowerUom());
                obj.put("LQty", item_list_new.get(i).getPieceQty());
                obj.put("totalqty", item_list_new.get(i).getOdd_TotalQty());


            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        Loggable.d("json: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);

    }
}