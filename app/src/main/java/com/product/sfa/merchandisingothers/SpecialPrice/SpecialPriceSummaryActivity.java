package com.product.sfa.merchandisingothers.SpecialPrice;

import android.app.DatePickerDialog;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.SpecialPricerRequestTableAdapter;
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

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.InsSpecialPriceRequestKeys;
import static com.product.sfa.utils.volley.Constants.InsSpecialPriceRequestPHP;
import static com.product.sfa.utils.volley.Constants.InsSpecialPriceRequestTag;

public class SpecialPriceSummaryActivity extends AppCompact implements DatePickerDialog.OnDateSetListener,
        CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners  {

    RecyclerView rvItems ;

    ImageView ivBack;
    TextView tvActivityTitle;
    Button btnProceed;

    RelativeLayout rladdnew,rlBack,rlclear;
    RecyclerView rvRequest;
    View albView;
    CardView cv_start_date, cv_end_date;
    String StartDate ="",EndDate ="";
    int datePickerFlag = 0;
    TextView tv_start_date,tv_end_date,tvCount;
    Button btn_proceed;
    ItemSummaryAdapter itemSummaryAdapter;
    String customer_id,transaction_id,fromPage,payment_mode;

    Boolean fromdate=false,todate=false;
    Boolean isfromdateset=false,istodateset=false;
    LanguageManager languageManager;

    String fromDateString="";
    String toDateString="";

    ProgressBar progressBar;
    private ArrayList<SpecialPriceDataModel> itemList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        SpecialPricerRequestTableAdapter.init(this);
        setContentView(R.layout.activity_special_price_summary);
        cast();
        getIntentValues();
        initValuesToViews();
        initCustomerRecyclerView();

        listeners();

    }

    @Override
    public void onResume() {
        super.onResume();
        getOrderRequestDetail();
        tvCount.setText(String.valueOf(SpecialPricerRequestTableAdapter.getCount()));
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            fromPage= getIntent().getStringExtra("fromPage");

        } else {
            throw new RuntimeException("No customerId has been send via intent");
        }
    }


    private void initCustomerRecyclerView() {
        rvItems = findViewById(R.id.rv_new_open_request_header);
        setCustomerLayoutManager();
        itemSummaryAdapter = new ItemSummaryAdapter(this, itemList);
        rvItems.setAdapter(itemSummaryAdapter);
    }
    private void setCustomerLayoutManager() {
        rvItems.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    private void cast() {
        albView = findViewById(R.id.abl_title);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        rvItems = albView.findViewById(R.id.rv_new_open_request_header);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);

        cv_end_date = findViewById(R.id.cv_end_date);
        cv_start_date = findViewById(R.id.cv_start_date);
        tv_start_date = findViewById(R.id.tv_start_date_invoice_header);
        tv_end_date = findViewById(R.id.tv_end_date);
        btnProceed = findViewById(R.id.btn_proceed);
        tvCount = findViewById(R.id.tv_open_request_count);
        languageManager = new LanguageManager(this);
        progressBar = new ProgressBar(this);
    }

    private void initValuesToViews() {
        tvActivityTitle.setText(String.format((String) getText(R.string.spcl_price_request_summary)));
        Calendar calendar = Calendar.getInstance();

        // Set current date to tv_start_date if it's empty
      //  if (tv_start_date.getText().equals("From Date") ) {
            SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault());
            String currentDate = sdf.format(calendar.getTime());
            tv_start_date.setText(currentDate);
            fromDateString = tv_start_date.getText().toString();
            isfromdateset = true;
        //}
    }

    private void listeners() {
        rlBack.setOnClickListener(view -> finish());

        cv_start_date.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                fromdate = true;
                showDatePickerDialog();
//                showDatePicker(tv_start_date, "start");
//                StartDate = String.valueOf(tv_start_date.getText());

            }
        });

        cv_end_date.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if(isfromdateset) {

                    todate=true;
                    showDatePickerDialog();
                }else{
                    showAlertDialog("", getResources().getString(R.string.please_select_from_date), getResources().getString(R.string.ok), "", "");

                }

//                if (tv_start_date.getText().equals("dd-mm-yyyy")) {
//                    Toast.makeText(SpecialPriceSummaryActivity.this, getString(R.string.Select_start_date), Toast.LENGTH_SHORT).show();
//                } else {
//                    showDatePicker(tv_end_date, "end");
//                    EndDate = String.valueOf(tv_end_date.getText());
//
//                    // getItemData();
//                }

            }
        });


        btnProceed.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Parse the dates from the TextViews
                fromDateString = tv_start_date.getText().toString();
                toDateString = tv_end_date.getText().toString();


                if (fromDateString.equals("From Date") || fromDateString.equals("") || toDateString.equals("To Date")|| toDateString.equals(""))
                    showAlertDialog("", getResources().getString(R.string.Please_select_start_and_end_date), getResources().getString(R.string.Ok), "", "");
                else
                {

                SimpleDateFormat dateFormat = new SimpleDateFormat("dd MMM yyyy", Locale.ENGLISH); // Use the date format you expect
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
               // showAlertDialog("", getResources().getString(R.string.Do_you_wish_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "proceed");
            }




        });

    }





    public void getOrderRequestDetail() {
        itemList.clear();


        ArrayList<SpecialPriceDataModel> list = new ArrayList<>();
        list = SpecialPricerRequestTableAdapter.getAllItems();
        for (int i = 0; i < list.size(); i++) {
            SpecialPriceDataModel model = new SpecialPriceDataModel();
            if (languageManager.getLang().equals("en")) {
                model.setItm_name(RouteItemsTableAdapter.getSingleItemName(list.get(i).getPrd_id()));
            } else {
                model.setItm_name(RouteItemsTableAdapter.getSingleArabicItemName(list.get(i).getPrd_id()));
            }
            model.setPrd_code(RouteItemsTableAdapter.getprdcode(list.get(i).getPrd_id()));
            model.setHprice(list.get(i).getHprice());
        //    model.setLprice(list.get(i).getLprice());
            model.setPrd_id(list.get(i).getPrd_id());
//            model.setCatID(list.get(i).getCatID());
//            model.setSubCatID(list.get(i).getSubCatID());
            model.setHuom(list.get(i).getHuom());
          //  model.setLuom(list.get(i).getLuom());

            itemList.add(model);
        }
        itemSummaryAdapter.notifyDataSetChanged();

       // tvTotalItemCount.setText(String.valueOf(loadRequestDetailDataModels.size()));
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("proceed")) {
            upload();


        }

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {

        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
                .show();
    }


    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {


        if (String.valueOf(tag).equals(Constants.InsSpecialPriceRequestTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }

                showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                        getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.InsSpecialPriceRequestTag, null);
            } else {

                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.InsSpecialPriceRequestJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    if (res[0][0].equals("1")){
                        TransactionIdDataModel model  = new TransactionIdDataModel();
                        model.setTransactionId(transaction_id);
                        model.setType("SPR");
                        TransactionIDTableAdapter.insertTransaction(model);
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        finish();
                    }
                }
            }
        }



    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

        if (String.valueOf(tag).equals(Constants.InsSpecialPriceRequestTag)) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
        }
    }


    private void upload() {

        String cseId;
        String cseIdValue = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);
        if (cseIdValue == null || cseIdValue.equals("")) {
            cseId = "0";
        } else {
            cseId = cseIdValue;
        }

        progressBar.setCancelable(false);
        progressBar.show();
        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URLNEW + InsSpecialPriceRequestPHP)
                .setTag(InsSpecialPriceRequestTag)
                .setListener(this)
                .setKeys(InsSpecialPriceRequestKeys)
                .setValues(new String[]{ fromDateString,toDateString,customer_id,LoginSharedPref.getUsrId(), cseId,
                        LoginSharedPref.getRouteId(),getItemsJson(),LoginSharedPref.getRotCompanyCode()
                })
                .setSupplementary(null)
                .setLogfile(true)
                .start();
    }

    private String getItemsJson() {
        JSONObject obj;
        JSONArray jsonArray1 = new JSONArray();
        ArrayList<SpecialPriceDataModel> list = new ArrayList<>();
        list = SpecialPricerRequestTableAdapter.getAllItemsForJson();

        for (int i = 0; i < list.size(); i++) {
            obj = new JSONObject();
            try {
                //spd_prd_ID", "spd_UOM" , "spd_Price" , "spd_reason", "spd_remarks


                obj.put("spd_prd_ID", list.get(i).getPrd_id());
                obj.put("spd_UOM", list.get(i).getHuom());
                obj.put("spd_Price", list.get(i).getHprice());
                obj.put("spd_reason", list.get(i).getRsn_id());
                obj.put("spd_remarks", list.get(i).getRemark());
            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray1.put(obj);
        }

        return String.valueOf(jsonArray1);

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
                SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault());
                Calendar fromDate = Calendar.getInstance();
                fromDate.setTime(sdf.parse(tv_start_date.getText().toString()));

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
        SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault());
        String formattedDate = sdf.format(selectedDate.getTime());

        if (todate) {
            // Check if "From Date" is already set
            if (isfromdateset) {
                try {
                    // Parse the "From Date" from the TextView
                    Calendar fromDate = Calendar.getInstance();
                    fromDate.setTime(sdf.parse(tv_start_date.getText().toString()));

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
                        tv_end_date.setText(R.string.To_Date);
                        istodateset = false;
                        return; // Exit without setting the date
                    }
                } catch (ParseException e) {
                    e.printStackTrace();
                }
            }

            // Set "To Date" to the TextView
            tv_end_date.setText(formattedDate);
            istodateset = true;
        } else if (fromdate) {
            // Set "From Date" to the TextView
            tv_start_date.setText(formattedDate);
            isfromdateset = true;
            if (languageManager.getLang().equals("ar")) {
                changeLanguage("ar");
            }
            // Clear "To Date" since it may no longer be valid
            tv_end_date.setText(R.string.To_Date);
            istodateset = false;
        }
        if (languageManager.getLang().equals("ar")) {
            changeLanguage("ar");
        }
        // Reset the flags
        todate = false;
        fromdate = false;
    }
}