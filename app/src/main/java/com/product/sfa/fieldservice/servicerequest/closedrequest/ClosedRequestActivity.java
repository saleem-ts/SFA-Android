package com.product.sfa.fieldservice.servicerequest.closedrequest;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.TargetApi;
import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.DatePicker;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.ResolvedAssetTypeTableAdapter;

import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetAssetSerialNumForResolvedKeys;
import static com.product.sfa.utils.volley.Constants.GetAssetSerialNumForResolvedPHP;
import static com.product.sfa.utils.volley.Constants.GetAssetSerialNumForResolvedTag;
import static com.product.sfa.utils.volley.Constants.GetAssetTypeForResolvedKeys;
import static com.product.sfa.utils.volley.Constants.GetAssetTypeForResolvedPHP;
import static com.product.sfa.utils.volley.Constants.GetAssetTypeForResolvedTag;
import static com.product.sfa.utils.volley.Constants.GetCNRDetailTag;
import static com.product.sfa.utils.volley.Constants.GetPreviousCNRTag;
import static com.product.sfa.utils.volley.Constants.GetServiceRequestsResolvedKeys;
import static com.product.sfa.utils.volley.Constants.GetServiceRequestsResolvedPHP;
import static com.product.sfa.utils.volley.Constants.GetServiceRequestsResolvedTag;
import static java.util.Calendar.DAY_OF_MONTH;
import static java.util.Calendar.MONTH;
import static java.util.Calendar.YEAR;
import static java.util.Calendar.getInstance;

public class ClosedRequestActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners,
        CustomVolleyRequest.OnCustomVolleyRequestCallBack,DatePickerDialog.OnDateSetListener {
    View ablCustomerSelection;
    RecyclerView rvItem;
    RelativeLayout rlBack;
    TextView tvTitle, tv_start_date_invoice_header, tv_end_date;
    ImageView ivClear, ivMenu;

    String[] itemName = {"Divella Farfelle Pasta 500g offer Pack", "Divella Farfelle Pasta 500g offer Pack2", "Divella Farfelle Pasta 500g offer Pack3", "Divella Farfelle Pasta 500g offer Pack3"};
    String[] itemCode = {"IC35826", "IC35827", "IC35828", "IC35829"};
    ProgressBar progressBar;
    private LogFile logFile;

    String assetTypeId, assetSerialNumber;

    private ArrayList<ClosedRequestModel> itemList = new ArrayList<>();
    private ArrayList<ClosedRequestModel> itemListSerial = new ArrayList<>();

    private ClosedRequestAdapter closedRequestAdapter;
    private Spinner spinnerAreaType, spinnerSerialNumber;

    ArrayList<SpinnerDataModel> spinnerAreaList;
    ArrayList<SpinnerDataModel> spinnerSerialList;
    SpinnerAdapter spinnerAreaAdapter, spinnerSerialAdapter;
    CardView cv_start_date, cv_end_date, cv_btn_add_retail_price;
    String formattedDate;
    int datePickerFlag = 0;
    String StartDate ="",EndDate ="",customer_id;
    TextView tvNodata;
    String selectedAssetTypeId;

    @TargetApi(Build.VERSION_CODES.O)
    @RequiresApi(api = Build.VERSION_CODES.O)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ResolvedAssetTypeTableAdapter.init(this);
        setContentView(R.layout.activity_closed_request);
        getIntentValues();
        cast();
        LocalDate currentDate = LocalDate.now();
        LocalDate startDate = currentDate.minusDays(30);
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd", Locale.US);

        StartDate = startDate.format(dateFormatter);
        EndDate = currentDate.format(dateFormatter);

// Set today's date as the initial value for startDateTv and endDateTv
        DateTimeFormatter displayFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy", Locale.US);
        String startDateText = startDate.format(displayFormatter);

        tv_start_date_invoice_header.setText(startDateText);
        tv_end_date.setText(startDateText);
        initItemsRecyclerView();

        initValuesToViews();
        getItemData("","");

        assetType();
        listeners();
       assetSerialNumber("Asset serial number");


    }
    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }
    private void initValuesToViews() {
        tvTitle.setText(getResources().getString(R.string.resolved_service_request));
        ivMenu.setVisibility(View.INVISIBLE);
        tvNodata.setVisibility(View.VISIBLE);

        SimpleDateFormat dateFormat = new SimpleDateFormat("dd MMM yyyy", Locale.US);
        Calendar fromCalendar = Calendar.getInstance();
        fromCalendar.set(Calendar.DAY_OF_MONTH,1);
        tv_start_date_invoice_header.setText(dateFormat.format(fromCalendar.getTime()));

        Calendar toCalendar = Calendar.getInstance();
        tv_end_date.setText(dateFormat.format(toCalendar.getTime()));
    }

    private void cast() {
        ablCustomerSelection = findViewById(R.id.abl_customer_selection);
        rlBack = ablCustomerSelection.findViewById(R.id.rl_back);
        tvTitle = ablCustomerSelection.findViewById(R.id.tv_activity_title);
        ivClear = findViewById(R.id.iv_clear);
        ivMenu = findViewById(R.id.iv_menu);
        rvItem = findViewById(R.id.rv_items);
        spinnerAreaType = findViewById(R.id.sp_active_assets);
        spinnerSerialNumber = findViewById(R.id.sp_assets_type);
        cv_end_date = findViewById(R.id.cv_end_date);
        cv_start_date = findViewById(R.id.cv_start_date);
        tv_start_date_invoice_header = findViewById(R.id.tv_start_date_invoice_header);
        tv_end_date = findViewById(R.id.tv_end_date);
        tvNodata = findViewById(R.id.tv_no_data);
        cv_btn_add_retail_price = findViewById(R.id.cv_btn_add_retail_price);
        progressBar = new ProgressBar(this);
        spinnerAreaList = new ArrayList<>();
        spinnerSerialList = new ArrayList<>();
        logFile = new LogFile(this);
    }

    private void initItemsRecyclerView() {
        rvItem = findViewById(R.id.rv_items);
        setCustomerLayoutManager();
        closedRequestAdapter = new ClosedRequestAdapter(this, itemListSerial);
        rvItem.setAdapter(closedRequestAdapter);
    }

    private void setCustomerLayoutManager() {
        rvItem.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    private void getItemData(String assetTypeId, String assetSerialNumber) {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + GetServiceRequestsResolvedPHP)
                    .setTag(GetServiceRequestsResolvedTag)
                    .setListener(this)
                    .setKeys(GetServiceRequestsResolvedKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(), assetTypeId, assetSerialNumber, StartDate, EndDate,customer_id})
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", "", null);
        }
    }

    private void assetTypePhp() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + GetAssetTypeForResolvedPHP)
                    .setTag(GetAssetTypeForResolvedTag)
                    .setListener(this)
                    .setKeys(GetAssetTypeForResolvedKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId()})
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", "", null);
        }


    }

    private void assetSerialNumber(String assetTypeId) {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + GetAssetSerialNumForResolvedPHP)
                    .setTag(GetAssetSerialNumForResolvedTag)
                    .setListener(this)
                    .setKeys(GetAssetSerialNumForResolvedKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(), assetTypeId})
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", "", null);
        }
    }

    private void assetType() {

        spinnerAreaList = new ArrayList<>();
        ArrayList<ClosedRequestModel> typeList = ResolvedAssetTypeTableAdapter.getAllAssetTypes();
        SpinnerDataModel dataModel = new SpinnerDataModel();
        dataModel.setId("0");
        dataModel.setName(getResources().getString(R.string.asset_type));
        spinnerAreaList.add(dataModel);
        for (int i = 0; i < typeList.size(); i++) {
            SpinnerDataModel data = new SpinnerDataModel();
            data.setId(typeList.get(i).getAsset_typeId());
            data.setName(typeList.get(i).getAsset_typeName());
            spinnerAreaList.add(data);
        }

        spinnerAreaAdapter = new SpinnerAdapter(ClosedRequestActivity.this, spinnerAreaList);
        spinnerAreaType.setAdapter(spinnerAreaAdapter);
    }


    private void assetSerialNumberSpinner(ArrayList<ClosedRequestModel> itemList) {
        spinnerSerialList = new ArrayList<>();
        SpinnerDataModel dataModel = new SpinnerDataModel();
        dataModel.setId("0");
        dataModel.setName(getResources().getString(R.string.asset_serial_number));
        spinnerSerialList.add(dataModel);
        for (int i = 0; i < itemList.size(); i++) {
            SpinnerDataModel data = new SpinnerDataModel();
            data.setId(itemList.get(i).getAsset_SerialId());
            data.setName(itemList.get(i).getAsset_SerialCode());
            spinnerSerialList.add(data);
        }

        spinnerSerialAdapter = new SpinnerAdapter(ClosedRequestActivity.this, spinnerSerialList);
        spinnerSerialNumber.setAdapter(spinnerSerialAdapter);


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
                .isCancelable(true)
                .show();
    }

    private void spinnerFilter(String catId, String subCatId) {
        ArrayList<ClosedRequestModel> list = new ArrayList<>();
        for (int i = 0; i < itemListSerial.size(); i++) {
            ClosedRequestModel model = itemListSerial.get(i);
            if (catId.equals("0") && (subCatId.equals("") || subCatId.equals("0"))) {
                list.add(model);
            } else if (!(catId.equals("0")) && (subCatId.equals("") || subCatId.equals("0"))) {
                if (catId.equals(model.getAssetName())) {
                    list.add(model);
                }
            }
            else if (!(subCatId.equals("0")) && (catId.equals("") || catId.equals("0"))) {
                if (subCatId.equals(model.getAst_id())) {
                    list.add(model);
                }
            }

            else if (!(catId.equals("") && (subCatId.equals("") || subCatId.equals("0")))) {
                if (catId.equals(model.getAsset_typeId()) && subCatId.equals(model.getAst_id())) {
                    list.add(model);
                }
            }
        }
        closedRequestAdapter.updateList(list);
        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }
    }

    private void listeners() {
        rlBack.setOnClickListener(view -> finish());

        spinnerAreaType.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (position == 0) {
                    selectedAssetTypeId= "";
                }
                else {
                    selectedAssetTypeId = spinnerAreaList.get(position).getId();
                    assetSerialNumber(selectedAssetTypeId);
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
        spinnerSerialNumber.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
//                if (position > 0) {
                // Get the selected asset type ID
                if (position == 0) {
                    assetSerialNumber="";
                }
                else{
                    assetSerialNumber = spinnerSerialList.get(position).getName();
                }


                // Call the method to handle asset type selection
//                assetSerialNumber( selectedAssetTypeId);
//                }
//                else{
//
//                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

//
//        spinnerSerialNumber.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
//            @Override
//            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
//                spinnerFilter(spinnerAreaList.get(spinnerAreaType.getSelectedItemPosition()).getId(), spinnerSerialList.get(position).getId());
//            }
//
//            @Override
//            public void onNothingSelected(AdapterView<?> parent) {
//
//            }
//        });

        cv_start_date.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                showDatePicker(tv_start_date_invoice_header, "start");
                StartDate=String.valueOf(tv_start_date_invoice_header.getText());

            }
        });

        cv_end_date.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                if (tv_start_date_invoice_header.getText().equals("dd-mm-yyyy")) {
                    Toast.makeText(ClosedRequestActivity.this, getString(R.string.Select_start_date), Toast.LENGTH_SHORT).show();
                } else {
                    showDatePicker(tv_end_date, "end");
                    EndDate=String.valueOf(tv_end_date.getText());

                    // getItemData();
                }

            }
        });
        cv_btn_add_retail_price.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                tvNodata.setVisibility(View.GONE);
                    getItemData(selectedAssetTypeId, assetSerialNumber);
                }
        });
    }
    private void showDatePicker(final TextView textView, String flag) {

        Calendar c = getInstance();
        final int mYear; //c.get(YEAR);
        final int mMonth; //c.get(MONTH);
        final int mDay;//c.get(DAY_OF_MONTH);
        // if (isEdit && !textView.getText().equals(R.string.dd_mm_yyyy)) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DateTimeModel.DD_MMM_YYYY_2, Locale.US);
        try {
            java.util.Date date = simpleDateFormat.parse(textView.getText().toString());
            c.setTime(date);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        // }


        mYear = c.get(YEAR);
        mMonth = c.get(MONTH);
        mDay = c.get(DAY_OF_MONTH);

        DatePickerDialog dialog = new DatePickerDialog(this,
                AlertDialog.THEME_HOLO_LIGHT,
                (view, year, monthOfYear, dayOfMonth) -> {
//                    if (languageManager.getLang().equals("ar")) {
//                        changeLanguage("ar");
//                    }
                    String dateTime = String.format(Locale.US, "%d-%02d-%02d",
                            year, (monthOfYear + 1), dayOfMonth);
                    DateTimeModel model = new DateTimeModel();
                    model.setValue(dateTime);
                    model.setFromFormat(DateTimeModel.YYYY_MM_DD);
                    model.setToFormat(DateTimeModel.DD_MMM_YYYY_2);
                    String parsedDate = DateTimeUtils.parseTwoDateFormats(model);
                    textView.setText(parsedDate);
                    if (textView.getId() == R.id.tv_start_date_invoice_header) {
                        StartDate = parsedDate;SimpleDateFormat inputFormat = new SimpleDateFormat("dd MMM yyyy", Locale.US);
                        SimpleDateFormat outputFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
                        try {
                            Date date = inputFormat.parse(StartDate);
                            String formattedDate = outputFormat.format(date);
                            StartDate = formattedDate;
                        } catch (ParseException e) {
                            e.printStackTrace();
                        }
                    } else if (textView.getId() == R.id.tv_end_date) {
                        EndDate = parsedDate;
                        SimpleDateFormat inputFormat = new SimpleDateFormat("dd MMM yyyy", Locale.US);
                        SimpleDateFormat outputFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
                        try {
                            Date date = inputFormat.parse(EndDate);
                            String formattedDate = outputFormat.format(date);
                            EndDate = formattedDate;
                        } catch (ParseException e) {
                            e.printStackTrace();
                        }
                    }

//                    // Perform getItemData() if both StartDate and EndDate are selected
//                    if (!StartDate.isEmpty() && !EndDate.isEmpty()) {
//                        getItemData(assetTypeId, assetSerialNumber);
//                    }

                }, mYear, mMonth, mDay);
        if (flag.equals("end")) {
            SimpleDateFormat format = new SimpleDateFormat(DateTimeModel.DD_MMM_YYYY_2, Locale.US);
            Date date;
            try {
                date = format.parse(tv_start_date_invoice_header.getText().toString());
                long c2 = date.getTime();
                dialog.getDatePicker().setMinDate(c2);
            } catch (ParseException e) {
                e.printStackTrace();
            }

        }

        dialog.setOnCancelListener(new DialogInterface.OnCancelListener() {
            @Override
            public void onCancel(DialogInterface dialogInterface) {

            }
        });
        dialog.show();

    }



    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        // Handle positive button click if needed
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {
        // Handle negative button click if needed
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case GetAssetTypeForResolvedTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()&& !isFinishing()) {
                        progressBar.dismiss();
                    }
                    itemList.clear();
//                    assetType();
                } else {
                    try {
                        itemList.clear();
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetAssetTypeForResolvedJson,
                                Constants.JSON_ARRAY_RESULT);
                        for (int i = 0; i < res.length; i++) {
                            ClosedRequestModel model = new ClosedRequestModel();
                            model.setAsset_typeId(res[i][0]);
                            assetTypeId = (res[i][0]);
                            model.setAsset_typeCode(res[i][1]);
                            model.setAsset_typeName(res[i][2]);
                            itemList.add(model);
                        }

//                    assetType();
//                    assetSerialNumber(assetTypeId);
                        closedRequestAdapter.notifyDataSetChanged();
                        progressBar.dismiss();
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.GetAssetTypeForResolvedPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
            }
            break;

            case GetAssetSerialNumForResolvedTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()&& !isFinishing()) {
                        progressBar.dismiss();
                    }
                    assetSerialNumberSpinner(itemList);
                } else {
                    try {
                        itemList.clear();
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetAssetSerialNumForResolvedJson,
                                Constants.JSON_ARRAY_RESULT);
                        for (int i = 0; i < res.length; i++) {
                            ClosedRequestModel model = new ClosedRequestModel();
                            model.setAsset_SerialId(res[i][0]);
                            assetSerialNumber = (res[i][1]);
                            model.setAsset_SerialCode(res[i][1]);
                            model.setAsset_SerialName(res[i][2]);
                            itemList.add(model);
                        }

                        assetSerialNumberSpinner(itemList);
                        //  getItemData(assetTypeId, assetSerialNumber);
                        closedRequestAdapter.notifyDataSetChanged();
                        progressBar.dismiss();
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.GetAssetSerialNumForResolvedPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
            }
            break;

            case GetServiceRequestsResolvedTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()&& !isFinishing()) {
                        progressBar.dismiss();
                    }
                    itemListSerial.clear();
                    tvNodata.setVisibility(View.VISIBLE);
                    closedRequestAdapter.notifyDataSetChanged();

                } else {
                    try {
                        tvNodata.setVisibility(View.GONE);
                        itemListSerial.clear();
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetServiceRequestsResolvedJson,
                                Constants.JSON_ARRAY_RESULT);
                        for (int i = 0; i < res.length; i++) {
                            ClosedRequestModel model = new ClosedRequestModel();
                            ClosedRequestModel model1 = new ClosedRequestModel();
                            model.setDate(res[i][9]);
                            model.setAssetCode(res[i][2]);
                            model.setAsset_typeName(res[i][12]);
                            model1.setAsset_typeName(res[i][12]);
                            model1.setAsset_typeCode(res[i][21]);
                            model.setAsset_typeCode(res[i][21]);
                            model.setAssetName(res[i][1]);
                            model.setAst_id(res[i][0]);
                            model.setStatus(res[i][8]);
                            model.setReqCode(res[i][11]);
                            model.setAsset_typeId(res[i][19]);
                            model1.setAsset_typeId(res[i][19]);
                            model.setRequestId(res[i][22]);
                            model.setSerialNum(res[i][23]);
                            model.setComplaintType(res[i][24]);
                            model.setCreatedDate(res[i][9]);
                            model.setCreatedTime(res[i][18]);
                            model.setClosedDate(res[i][25]);
                            model.setCloseTime(res[i][26]);
                            itemListSerial.add(model);
                            itemList.add(model1);
                            ResolvedAssetTypeTableAdapter.insertResolvedAssets(model1);

                        }
                        closedRequestAdapter.notifyDataSetChanged();
                        progressBar.dismiss();
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.GetServiceRequestsResolvedPHP);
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
        // Handle error if needed
        if (tag == GetAssetTypeForResolvedTag) {
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.GetAssetTypeForResolvedPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetPreviousCNRTag);
        }
        if (tag == GetAssetSerialNumForResolvedTag) {
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.GetAssetSerialNumForResolvedPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetPreviousCNRTag);
        }

        if (tag == GetServiceRequestsResolvedTag) {
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.GetServiceRequestsResolvedPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetPreviousCNRTag);
        }

    }

    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {
        // Handle pointer capture if needed
    }

    @Override
    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {

        DateTimeModel dateModel = new DateTimeModel();
        dateModel.setValue(dayOfMonth + "-" + (month + 1) + "-" + year);
        dateModel.setFromFormat("dd-MM-yyyy");
        dateModel.setToFormat("dd MMM yyyy");
        String fromDate = DateTimeUtils.parseTwoDateFormats(dateModel);
        if (datePickerFlag == 1) {
            tv_start_date_invoice_header.setText(fromDate);
        } else if (datePickerFlag == 2) {
            tv_end_date.setText(fromDate);
        }

    }
}
