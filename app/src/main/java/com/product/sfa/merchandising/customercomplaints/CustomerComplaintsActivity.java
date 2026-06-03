package com.product.sfa.merchandising.customercomplaints;

import static com.product.sfa.utils.MyApplication.URL;
import static java.util.Calendar.YEAR;

import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.hbb20.CountryCodePicker;
import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandising.adapters.ProductComplaintListAdapter;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;

import com.product.sfa.utils.sqlite.adapter.master.CustomerItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.ComplaintsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CustomerGenComplaintsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CustomerProdComplaintsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.ImageCaptureProductSpecComplaintTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.ProductComplaintTempImageTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerItemDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ComplaintsDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerGeneralComplaintDBModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerProdComplaintsDBModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ImageDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ProductComplaintTempImageModels;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;


import org.checkerframework.checker.nullness.qual.NonNull;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;

import javax.annotation.Nullable;

public class CustomerComplaintsActivity extends AppCompact implements Serializable,
        CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack, ProductComplaintListener {

    ConstraintLayout evGeneral, evProduct;
    private ArrayList<CustomerProdComplaintsDBModel> product_list = new ArrayList<>();
    private LinearLayoutManager linearLayoutManager;
    private CountryCodePicker ccp;
    private ProductComplaintListAdapter productAdapter;
    CardView btnSubmit;
    private ConstraintLayout clProComplaint;
    CardView btnProductAdd;
    String customer_id = "", transaction_id;
    TextView tvCount, tvSubmit;
    RelativeLayout rlBack;

    Spinner ddCompliantNatureGeneral;
    ArrayList<SpinnerDataModel> generalComplaintsList;
    SpinnerAdapter generalComplaintsAdapter;

    Spinner ddCompliantNatureProduct;
    ArrayList<SpinnerDataModel> productComplaintsList;
    SpinnerAdapter productComplaintsAdapter;

    Spinner spinnerPrdList;
    ArrayList<SpinnerDataModel> productList;
    SpinnerAdapter productListAdapter;

    CardView cvProduct, cvProductList;
    ImageView ivBackBtn, dateImg;
    private TextView tvActivityTitle;
    RecyclerView rvProductComplaints;
    TextView dateText;
    EditText etCusName, etCusMob, etGenRemarks, etPrdBatchCode, etProdRemarks;
    public ProgressBar progressBar;
    Long currentComplaintID;
    long blankRowID;
    ArrayList<CustomerGeneralComplaintDBModel> editData;
    Boolean isEdit;
    String fromPage;
    LinearLayout llBottomBtn;
    TextView tvSpinnerData;
    private LogFile logFile;

    LanguageManager languageManager;

    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_customer_complaint);
        try {

            CustomerGenComplaintsTableAdapter.init(this);
            CustomerProdComplaintsTableAdapter.init(this);
            CustomerItemsTableAdapter.init(this);
            ComplaintsTableAdapter.init(this);
            ImageCaptureProductSpecComplaintTableAdapter.init(this);
            ProductComplaintTempImageTableAdapter.init(this);

            new DismissKeyboard(this, findViewById(R.id.const_customer_complaint));
            getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_PAN);
            getIntentValues();
            cast();
            initValuesToViews();
            setSpinnerComplaintGeneral();
            setSpinnerComplaintProduct();
            setSpinnerProductList();
            //   setExpandViewProduct();
            //     setSpinnerProductList();
            initProductComplaintRecyclerView();
            //  getProductData();
            clickListeners();

            if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    @Override
    protected void onResume() {
        super.onResume();
        try {
            if (fromPage.equals("customerOperation")) {
                LocalBroadcastManager.getInstance(this).registerReceiver(BrdCstReceiver,
                        new IntentFilter("prdSpec"));
            }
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


    @Override
    protected void onDestroy() {
        try {
            if (fromPage.equals("customerOperation")) {
                LocalBroadcastManager.getInstance(this).unregisterReceiver(BrdCstReceiver);
            }
            super.onDestroy();

            ProductComplaintTempImageTableAdapter.deleteAllRecord();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    @Override
    public void onBackPressed() {
        try {
            if (fromPage.equals("ah") || fromPage.equals("ahHome") || fromPage.equals("kpi")) {
                finish();
            } else {

                new CustomAlertDialog.Builder()
                        .with(CustomerComplaintsActivity.this)
                        .setTitle("")
                        .setDescription(getResources().getString(R.string.Do_you_want_to_exit))
                        .setPositiveButtonText(getResources().getString(R.string.yes))
                        .setNegativeButtonText(getResources().getString(R.string.no))
                        .isCancelable(true)
                        .setListener(CustomerComplaintsActivity.this)
                        .setTag("back")
                        .show();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void clickListeners() {
        try {

            rlBack.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    if (fromPage.equals("ah") || fromPage.equals("ahHome") || fromPage.equals("kpi")) {
                        finish();
                    } else {
                        new CustomAlertDialog.Builder()
                                .with(CustomerComplaintsActivity.this)
                                .setTitle("")
                                .setDescription(getResources().getString(R.string.Do_you_want_to_exit))
                                .setPositiveButtonText(getResources().getString(R.string.yes))
                                .setNegativeButtonText(getResources().getString(R.string.no))
                                .isCancelable(true)
                                .setListener(CustomerComplaintsActivity.this)
                                .setTag("back")
                                .show();
                    }
                }
            });
//        tvActivityTitle.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                if(fromPage.equals("ah")){
//                    finish();
//                }else {
//                    new CustomAlertDialog.Builder()
//                            .with(CustomerComplaintsActivity.this)
//                            .setTitle("")
//                            .setDescription(getResources().getString(R.string.Do_you_want_to_exit))
//                            .setPositiveButtonText(getResources().getString(R.string.yes))
//                            .setNegativeButtonText(getResources().getString(R.string.no))
//                            .isCancelable(true)
//                            .setListener(CustomerComplaintsActivity.this)
//                            .setTag("back")
//                            .show();
//                }
//            }
//        });
            dateImg.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    showDatePicker(dateText);
                }
            });

            dateText.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    showDatePicker(dateText);
                }
            });

            btnSubmit.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    //   CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
//                if (status.isConnected() != null) {
//                    // insertCustomerGeneralComplaints();
//                   // insertToGeneralComplaintDB();
//                } else {
//                    if (checkGeneralComplaintEntries()) {
//                        // insertCustomerGeneralComplaints();
//                        insertToGeneralComplaintDB();
//                    }
//                }


                    if (checkGeneralComplaintEntries()) {
                        new CustomAlertDialog.Builder()
                                .with(CustomerComplaintsActivity.this)
                                .setTitle("")
                                .setDescription(getResources().getString(R.string.Do_you_want_to_proceed))
                                .setPositiveButtonText(getResources().getString(R.string.yes))
                                .setNegativeButtonText(getResources().getString(R.string.no))
                                .isCancelable(true)
                                .setListener(CustomerComplaintsActivity.this)
                                .setTag("submit")
                                .show();

                    }
                }
            });

            btnProductAdd.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    Intent intent = new Intent(CustomerComplaintsActivity.this, ComplaintProductListActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("fromPage", fromPage);
                    startActivity(intent);
                }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        transaction_id = savedInstanceState.getString("transaction_id");
        blankRowID = savedInstanceState.getLong("BlankRowID");
        isEdit = savedInstanceState.getBoolean("isEdit");
        fromPage = savedInstanceState.getString("fromPage");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("transaction_id", transaction_id);
        outState.putLong("BlankRowID", blankRowID);
        outState.putBoolean("isEdit", isEdit);
        outState.putString("fromPage", fromPage);
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            fromPage = getIntent().getStringExtra("fromPage");
            isEdit = getIntent().getBooleanExtra("isEdit", false);
            blankRowID = getIntent().getLongExtra("BlankRowID", 0);
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }

    private void cast() {
        try {
            View abView = findViewById(R.id.ab_customer_complaint);
            ivBackBtn = abView.findViewById(R.id.iv_back);
            rlBack = abView.findViewById(R.id.rl_back);
            tvActivityTitle = abView.findViewById(R.id.tv_activity_title);
            dateText = findViewById(R.id.et_ps_production_date);
            dateImg = findViewById(R.id.iv_product_date_sel);
            btnSubmit = findViewById(R.id.cv_submit_cust_compllaint);
            etCusName = findViewById(R.id.et_customer_name);
            etCusMob = findViewById(R.id.et_customer_phone);
            etGenRemarks = findViewById(R.id.et_cc_remarks);
            btnProductAdd = findViewById(R.id.cv_addprt);
            etPrdBatchCode = findViewById(R.id.et_ps_batch_code);
            spinnerPrdList = findViewById(R.id.sp_cc_item_name);
            evGeneral = findViewById(R.id.ev_general_complaints);
            evProduct = findViewById(R.id.ev_product);
            tvSubmit = findViewById(R.id.tv_btn_name);
            llBottomBtn = findViewById(R.id.ll_bottom_buttom_cust_complaint);
            tvSpinnerData = findViewById(R.id.tv_spinnerData);

            ddCompliantNatureGeneral = findViewById(R.id.dd_complaint_nature);
            ccp = findViewById(R.id.cc_picker);
            rvProductComplaints = findViewById(R.id.rv_product_compliant_list);
            ddCompliantNatureProduct = findViewById(R.id.dd_ps_complaint_nature);
            generalComplaintsList = new ArrayList<>();
            productComplaintsList = new ArrayList<>();
            productList = new ArrayList<>();
            progressBar = new ProgressBar(this);
            etProdRemarks = findViewById(R.id.et_product_remarks);
            tvCount = findViewById(R.id.tv_product_spec_count);

            languageManager = new LanguageManager(this);
            if (logFile == null)
                logFile = new LogFile(this);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void clearProductComplaintData() {
        dateText.setText("");
        etPrdBatchCode.setText("");
        ddCompliantNatureProduct.setSelection(0);
        spinnerPrdList.setSelection(0);
        etProdRemarks.setText("");


    }


    private void initValuesToViews() {
        try {
            if (fromPage.equals("ah") || fromPage.equals("ahHome")) {
                tvActivityTitle.setText(getResources().getString(R.string.AH_Customer_Complaints));
                llBottomBtn.setVisibility(View.GONE);
                etCusName.setFocusable(false);
                etCusMob.setFocusable(false);
                tvSpinnerData.setVisibility(View.VISIBLE);
                ddCompliantNatureGeneral.setVisibility(View.GONE);
                etGenRemarks.setFocusable(false);
                ccp.setCcpClickable(false);

            } else if (fromPage.equals("kpi")) {
                tvActivityTitle.setText(getResources().getString(R.string.KPI_Customer_Complaints));
                llBottomBtn.setVisibility(View.GONE);
                etCusName.setFocusable(false);
                etCusMob.setFocusable(false);
                tvSpinnerData.setVisibility(View.VISIBLE);
                ddCompliantNatureGeneral.setVisibility(View.GONE);
                etGenRemarks.setFocusable(false);
                ccp.setCcpClickable(false);

            } else {
                tvActivityTitle.setText(getResources().getString(R.string.customer_Complaints));
                tvSubmit.setText(getResources().getString(R.string.submit));
                tvSpinnerData.setVisibility(View.GONE);
            }


            if (isEdit) {
                tvSubmit.setText(getResources().getString(R.string.update));
                editData = new ArrayList<>();
                editData.addAll(CustomerGenComplaintsTableAdapter.getSingleUserData(String.valueOf(blankRowID), transaction_id));
                etCusName.setText(editData.get(0).getGenComp_Cus_Name());
                etCusMob.setText(editData.get(0).getGenComp_Cus_Mob());
                etGenRemarks.setText(editData.get(0).getGenComp_Desc());
                //  product_list.addAll(CustomerProdComplaintsTableAdapter.getSingleUserData(editData.get(0).getID()));

                ArrayList<CustomerProdComplaintsDBModel> list = CustomerProdComplaintsTableAdapter.getSingleUserData(editData.get(0).getID());
                for (int i = 0; i < list.size(); i++) {
                    CustomerProdComplaintsDBModel model = new CustomerProdComplaintsDBModel();
                    model.setID(list.get(i).getID());
                    model.setpComp_PrdName(list.get(i).getpComp_PrdName());
                    model.setpComp_PrdDate(list.get(i).getpComp_PrdDate());
                    model.setpComp_Batch_Code(list.get(i).getpComp_Batch_Code());
                    model.setpComp_Comp_Name(list.get(i).getpComp_Comp_Name());
                    model.setpComp_Desc(list.get(i).getpComp_Desc());
                    model.setpComp_PrdID(list.get(i).getpComp_PrdID());
                    model.setpComp_Comp_ID(list.get(i).getpComp_Comp_ID());
                    model.setSct_code(list.get(i).getSct_code());
                    model.setBrd_Name(list.get(i).getBrd_Name());
                    model.setCat_Name(list.get(i).getCat_Name());
                    model.setSct_Name(list.get(i).getSct_Name());

                    ArrayList<ProductComplaintTempImageModels> list2 = ImageCaptureProductSpecComplaintTableAdapter.getListOfBitmapImage(String.valueOf(list.get(i).getID()));
                    for (int k = 0; k < list2.size(); k++) {
                        ProductComplaintTempImageModels model3 = new ProductComplaintTempImageModels();
                        model3.setPrd_id(list.get(i).getpComp_PrdID());
                        model3.setImage(list2.get(k).getImage());
                        ProductComplaintTempImageTableAdapter.insertAllCaptureImage(model3);
                    }


                    product_list.add(model);

                }
            }

            tvCount.setText("(" + product_list.size() + ")");
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void insertToProductComplaintDB() {
        try {
            CustomerProdComplaintsTableAdapter.deleteRows(String.valueOf(blankRowID));
            ImageCaptureProductSpecComplaintTableAdapter.deleteOneRecord(String.valueOf(blankRowID));
            for (int i = 0; i < product_list.size(); i++) {
                String cusID = customer_id;
                String userID = LoginSharedPref.getUsrId();
                String dphID = StartEndDayProcessSharedPref.getUdpId();
                String batchCode = product_list.get(i).getpComp_Batch_Code();
                String prdID = product_list.get(i).getpComp_PrdID();
                String prdName = product_list.get(i).getpComp_PrdName();
                String prdDate = product_list.get(i).getpComp_PrdDate();
                String cusMobile = (etCusMob.getText().toString().trim());
                String productComplaint = product_list.get(i).getpComp_Comp_Name();
                String productComplaintId = product_list.get(i).getpComp_Comp_ID();
                String cusName = (etCusName.getText().toString().trim());
                String desc = (product_list.get(i).getpComp_Desc());

                CustomerProdComplaintsDBModel newData = new CustomerProdComplaintsDBModel();
                newData.setpComp_Cus_ID(cusID);
                newData.setGenCompID((int) blankRowID);
                newData.setTransactionID(transaction_id);
                newData.setpComp_Usr_ID(userID);
                newData.setpComp_Dph_ID(dphID);
                newData.setpComp_Batch_Code(batchCode);
                newData.setpComp_PrdID(prdID);
                newData.setpComp_PrdName(prdName);
                newData.setpComp_PrdDate(prdDate);
                newData.setpComp_Cus_Mob(cusMobile);
                newData.setpComp_Comp_ID(productComplaintId);
                newData.setpComp_Comp_Name(productComplaint);
                newData.setpComp_Cus_Name(cusName);
                newData.setpComp_Desc(desc);
                newData.setSct_code(product_list.get(i).getSct_code());
                newData.setSct_Name(product_list.get(i).getSct_Name());
                newData.setCat_Name(product_list.get(i).getCat_Name());
                newData.setBrd_Name(product_list.get(i).getBrd_Name());

                long pkey = CustomerProdComplaintsTableAdapter.insertSingleProductComplaint(newData);

                //  List<CaptureImageMerchandisingArrayList> captureImagePrdSpecList = product_list.get(i).getImgArrayList();
                ArrayList<Bitmap> captureImagePrdSpecList = product_list.get(i).getImageBitmap();

                ArrayList<ProductComplaintTempImageModels> list = ProductComplaintTempImageTableAdapter.getListOfImage(prdID);

                for (int k = 0; k < list.size(); k++) {
                    ImageDataModel model = new ImageDataModel();
                    model.setPheadID(String.valueOf(pkey));
                    model.setCheadID(String.valueOf(blankRowID));
                    model.setCusId(customer_id);
//                ByteArrayOutputStream stream = new ByteArrayOutputStream();
//           //     captureImagePrdSpecList.get(i).getImage().compress(Bitmap.CompressFormat.JPEG, 100, stream);
//                product_list.get(i).getImageBitmap().get(k).compress(Bitmap.CompressFormat.JPEG, 100, stream);
//                byte[] byteArray = stream.toByteArray();
                    model.setImage(list.get(k).getImage());
                    ImageCaptureProductSpecComplaintTableAdapter.insertAllCaptureImage(model);
                }


            }
            ProductComplaintTempImageTableAdapter.deleteAllRecord();

            Toast.makeText(this, getResources().getString(R.string.Product_Complaint_Added),
                    Toast.LENGTH_SHORT).show();
            finish();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }


//        int prdSpinnerPos = spinnerPrdList.getSelectedItemPosition();
//        String prdID = productList.get(prdSpinnerPos).getId();
//        String prdName = productList.get(prdSpinnerPos).getName();

//        String prdDate = (dateText.getText().toString().trim());
//        String cusMobile = (etCusMob.getText().toString().trim());
//        int productComplaintPos = ddCompliantNatureProduct.getSelectedItemPosition();
//        String productComplaint = productComplaintsList.get(productComplaintPos).getName();
//        String productComplaintId = productComplaintsList.get(productComplaintPos).getId();


        //getProductData();

        //  clearProductComplaintData();
//        Boolean res = dbInstance.insertValuesIntoPrdCompTable(cusID, cusName, cusMobile, userID, dphID, productComplaintId, productComplaint, prdID, prdDate, batchCode, "", false);
//
//        if (res == true) {
//            Loggable.d("Prod Comp value inserted");
//        } else {
//            Loggable.d("Prod Comp value insertion failed");
//        }

    }

    private void insertToGeneralComplaintDB() {
        try {
            String cusID = customer_id;
            String userID = LoginSharedPref.getUsrId();
            String dphID = StartEndDayProcessSharedPref.getUdpId();
            String cusMobile = (etCusMob.getText().toString().trim());
            int generalComplaintPos = ddCompliantNatureGeneral.getSelectedItemPosition();
            String generalComplaint = generalComplaintsList.get(generalComplaintPos).getName();

            String generalComplaintId = generalComplaintsList.get(generalComplaintPos).getId();

            String desc = (etGenRemarks.getText().toString().trim());

            String cusName = (etCusName.getText().toString().trim());

            CustomerGeneralComplaintDBModel newData = new CustomerGeneralComplaintDBModel();
            newData.setID(String.valueOf(blankRowID));
            newData.setGenComp_Cus_ID(cusID);
            newData.setTransactionID(transaction_id);
            newData.setGenComp_Cus_Name(cusName);
            newData.setGenComp_Usr_ID(userID);
            newData.setGenComp_Dph_ID(dphID);
            newData.setGenComp_Cus_Mob(cusMobile);
            newData.setStatusGenComp("N");
            newData.setGenComp_Comp_ID(generalComplaintId);
            newData.setGenComp_Comp_Name(generalComplaint);
            newData.setGenComp_Desc(desc);
            Loggable.d(getResources().getString(R.string.CusName_Gen_Insert) + cusName);
            long id = CustomerGenComplaintsTableAdapter.updSingleGeneralComplaintWithID(newData);
            Toast.makeText(this, getResources().getString(R.string.Customer_complaint_successfully_inserted),
                    Toast.LENGTH_SHORT).show();

            insertToProductComplaintDB();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }


//        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
//        if (status.isConnected() != null) {
//            progressBar.show();
//            insertCustomerGeneralComplaints(blankRowID);
//        } else {
//            Loggable.d("Network not available");
//            Toast.makeText(this, "Network not available",
//                    Toast.LENGTH_SHORT).show();
//        }

//        Boolean res = dbInstance.insertValueIntoGenCompTable(cusID, cusName, cusMobile, userID, dphID, generalComplaintId, generalComplaint, desc, false);
//
//        if (res == true) {
//            Loggable.d("Gen Comp value inserted");
//        } else {
//            Loggable.d("Gen Comp value insertion failed");
//        }
    }


    private void insertCustomerGeneralComplaints(long dbID) {
        try {

            String cusID = customer_id;
            String userID = LoginSharedPref.getUsrId();
            String dphID = StartEndDayProcessSharedPref.getUdpId();
            String cusMobile = String.valueOf(etCusMob.getText());
            int generalComplaintPos = ddCompliantNatureGeneral.getSelectedItemPosition();
            String generalComplaint = generalComplaintsList.get(generalComplaintPos).getName();
            String generalComplaintId = generalComplaintsList.get(generalComplaintPos).getId();
            String desc = String.valueOf(etGenRemarks.getText());
            String[] inputValues = new String[]{cusID, userID, dphID, generalComplaint, cusMobile, generalComplaintId, desc, getString(R.string.datakey), LoginSharedPref.getRotCompanyCode()};

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.insGeneralComplaintPHP)
                    .setKeys(Constants.insGenCompKeys)
                    .setValues(inputValues)
                    .setTag(Constants.insGenCompTag)
                    .setListener(this)
                    .setSupplementary(dbID)
                    .start();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    private Boolean checkGeneralComplaintEntries() {
        int selected = ddCompliantNatureGeneral.getSelectedItemPosition();
        String id = generalComplaintsList.get(selected).getId();

        if (String.valueOf(etCusName.getText()).length() == 0) {
            customAlert(getResources().getString(R.string.Enter_Customer_name));
            return false;
        } else if (String.valueOf(etCusMob.getText()).length() == 0) {
            customAlert(getResources().getString(R.string.Enter_Customer_mobile));

            return false;
        }else if(product_list.size() == 0){
             if (id.equals("0")) {
                 customAlert(getResources().getString(R.string.Select_General_Complaint_type));

                return false;
            } else if (String.valueOf(etGenRemarks.getText()).length() == 0) {
                 customAlert(getResources().getString(R.string.Enter_Remarks));

                return false;
            }
        } else {
            Loggable.d(getResources().getString(R.string.All_Filled));
            return true;
        }
       return  true;
    }

    private Boolean checkProductComplaintEntries() {

        int selectedProduct = spinnerPrdList.getSelectedItemPosition();
        String Productid = productList.get(selectedProduct).getId();
        int selected = ddCompliantNatureProduct.getSelectedItemPosition();
        String id = productComplaintsList.get(selected).getId();

        if (String.valueOf(etCusName.getText()).length() == 0) {
            customAlert(getResources().getString(R.string.Enter_Customer_name));

            return false;
        } else if (String.valueOf(etCusMob.getText()).length() == 0) {
            customAlert(getResources().getString(R.string.Enter_Customer_mobile));

            return false;
        } else if (Productid.equals("0")) {
            customAlert(getResources().getString(R.string.Select_Item_Name));

            return false;
        } else if (String.valueOf(dateText.getText()).length() == 0) {
            customAlert(getResources().getString(R.string.Enter_product_date));

            return false;
        } else if (etPrdBatchCode.getText().toString().isEmpty()) {
            customAlert(getResources().getString(R.string.Enter_Batch_code));

            return false;
        } else if (id.equals("0")) {
            customAlert(getResources().getString(R.string.Select_Product_Complaint_type));
            return false;
        } else if (etProdRemarks.getText().toString().isEmpty()) {
            customAlert(getResources().getString(R.string.Enter_product_remarks));
            return false;
        } else {
            Loggable.d(getResources().getString(R.string.All_Filled));
            return true;
        }
    }

    private void insertCustomerProductComplaints() {
        try {

            ArrayList<CustomerProdComplaintsDBModel> dataFromDB = CustomerProdComplaintsTableAdapter.getAllUserData(String.valueOf(blankRowID));
            if (dataFromDB.size() > 0) {
                // for (int i = 0; i < dataFromDB.size(); i++) {

                String cusID = dataFromDB.get(dataFromDB.size() - 1).getpComp_Cus_ID();
                String userID = LoginSharedPref.getUsrId();
                String dphID = dataFromDB.get(dataFromDB.size() - 1).getpComp_Dph_ID();
                String batchCode = dataFromDB.get(dataFromDB.size() - 1).getpComp_Batch_Code();
                // Change when master of products is done
                String prdID = dataFromDB.get(dataFromDB.size() - 1).getpComp_PrdID();
                String prdDate = dataFromDB.get(dataFromDB.size() - 1).getpComp_PrdDate();
                String cusMobile = dataFromDB.get(dataFromDB.size() - 1).getpComp_Cus_Mob();
                //  int productComplaintPos = ddCompliantNatureProduct.getSelectedItemPosition();
                String productComplaint = dataFromDB.get(dataFromDB.size() - 1).getpComp_Comp_Name();
                String productComplaintId = dataFromDB.get(dataFromDB.size() - 1).getpComp_Comp_ID();
                Loggable.d("genCompId: " + productComplaintId);
                Loggable.d("generalComplaint : " + productComplaint);
                String desc = "";

                String suppData = String.valueOf(dataFromDB.get(dataFromDB.size() - 1).getID());

                String[] inputValues = new String[]{cusID, userID, dphID, prdID, prdDate, batchCode, productComplaint, cusMobile, productComplaintId, desc, getString(R.string.datakey), LoginSharedPref.getRotCompanyCode()};
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + Constants.insProductComplaintPHP)
                        .setKeys(Constants.insProdCompKeys)
                        .setValues(inputValues)
                        .setListener(this)
                        .setTag(Constants.insProdCompTag)
                        .setSupplementary(suppData)
                        .start();
                // }
            } else {
                Toast.makeText(this, getResources().getString(R.string.Product_Complaint_successfully_inserted),
                        Toast.LENGTH_SHORT).show();
                progressBar.dismiss();
                finish();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    // Php return handler
    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values,
                                             Object tag, Object supplementary, String url) {
        try {

            if (tag.equals(Constants.insGenCompTag)) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    Loggable.d(getResources().getString(R.string.No_data_available));
                    Toast.makeText(this, getResources().getString(R.string.No_data_available),
                            Toast.LENGTH_SHORT).show();
                } else {
                    try {
                        if (response.contains("Success")) {
                            Loggable.d(getResources().getString(R.string.General_Complaint_successfully_inserted));
                            int updStatus = CustomerGenComplaintsTableAdapter.updateGeneralComplaintsStatus(Variables.DATA_IN_PHP_STATUS, String.valueOf(supplementary));
                            insertCustomerProductComplaints();
                            if (updStatus > 0) {
                                Loggable.d(getResources().getString(R.string.Gen_Complaint_DB) + supplementary + getResources().getString(R.string.updated));
                            } else {
                                Loggable.d(getResources().getString(R.string.Issue_with_Gen_Complaint_DB) + ", id = " + supplementary + getResources().getString(R.string.update));
                            }
                            Toast.makeText(this, getResources().getString(R.string.General_Complaint_successfully_inserted),
                                    Toast.LENGTH_SHORT).show();
                        } else {
                            Loggable.d(getResources().getString(R.string.General_Complaint_insertion_failed));
                            Toast.makeText(this, getResources().getString(R.string.General_Complaint_insertion_failed),
                                    Toast.LENGTH_SHORT).show();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.insGeneralComplaintPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }

            } else if (tag.equals(Constants.insProdCompTag)) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    Loggable.d(getResources().getString(R.string.No_data_available));
                    Toast.makeText(this, getResources().getString(R.string.No_data_available),
                            Toast.LENGTH_SHORT).show();
                } else {
                    try {
                        if (response.contains("Success")) {
                            Loggable.d(getResources().getString(R.string.Product_Complaint_successfully_inserted));
                            int updStatus = CustomerProdComplaintsTableAdapter.updateProductComplaintsStatus(String.valueOf(supplementary));
                            insertCustomerProductComplaints();
                            if (updStatus > 0) {
                                Loggable.d(getResources().getString(R.string.Product_Complaint_DB) + supplementary + getResources().getString(R.string.updated));
                            } else {
                                Loggable.d(getResources().getString(R.string.Issue_with_Product_Complaint_DB_id) + supplementary + getResources().getString(R.string.update));
                            }


                        } else {
                            Loggable.d(getResources().getString(R.string.Product_Complaint_insertion_failed));
                            Toast.makeText(this, getResources().getString(R.string.Product_Complaint_insertion_failed),
                                    Toast.LENGTH_SHORT).show();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.insProductComplaintPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
//            int pendingCount = CustomerProdComplaintsTableAdapter.getCustomerProductComplaintTableCount(String.valueOf(blankRowID));
//            if (pendingCount == 0) {
//                progressBar.dismiss();
//                finish();
//            } else {
//                insertCustomerProductComplaints();
//            }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    // php error return handler
    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values,
                                           Object tag, Object supplementary, String url) {
        if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
            progressBar.dismiss();
        }
        if (tag == Constants.insGenCompTag) {
            Loggable.d(getResources().getString(R.string.The_error_in_the_request_was) + errorMessage + Constants.insGeneralComplaintPHP);
            Toast.makeText(this, getResources().getString(R.string.The_error_in_the_request_was) + errorMessage + ", " + Constants.insGeneralComplaintPHP,
                    Toast.LENGTH_SHORT).show();
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.insGeneralComplaintPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            insertCustomerProductComplaints();
        } else if (tag.equals(Constants.insProdCompTag)) {
            Loggable.d(getResources().getString(R.string.The_error_in_the_request_was) + errorMessage + Constants.insProductComplaintPHP);
            Toast.makeText(this, getResources().getString(R.string.The_error_in_the_request_was) + errorMessage + ", " + Constants.insProductComplaintPHP,
                    Toast.LENGTH_SHORT).show();
            int pendingCount = CustomerProdComplaintsTableAdapter.getCustomerProductComplaintTableCount(customer_id);
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.insProductComplaintPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            if (pendingCount == 0) {
                progressBar.dismiss();
                finish();
            } else {

                insertCustomerProductComplaints();
            }
        }
    }


    private void showDatePicker(final TextView textView) {
        Calendar c = Calendar.getInstance();
        final int mYear = c.get(YEAR);
        final int mMonth = c.get(Calendar.MONTH);
        final int mDay = c.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog dialog = new DatePickerDialog(this,
                AlertDialog.THEME_HOLO_LIGHT,
                (view, year, monthOfYear, dayOfMonth) -> {
                    String dateTime = String.format(Locale.ENGLISH, "%d-%02d-%02d",
                            year, (monthOfYear + 1), dayOfMonth);
                    DateTimeModel model = new DateTimeModel();
                    model.setValue(dateTime);
                    model.setFromFormat(DateTimeModel.YYYY_MM_DD);
                    model.setToFormat(DateTimeModel.DD_MMM_YYYY_2);
                    String parsedDate = DateTimeUtils.parseTwoDateFormats(model);
                    textView.setText(parsedDate);
                }, mYear, mMonth, mDay);

//        SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy", Locale.ENGLISH);
//        Date date;
//        try {
//            date = format.parse(dateTime);
//
//            date.getTime();
//        } catch (ParseException e) {
//            dateTime = "";
//        }

//        dialog.getDatePicker().setMinDate(c2.getTimeInMillis() - 1000);
//        dialog.getDatePicker().setMaxDate();

        dialog.show();
    }


    private void setSpinnerComplaintGeneral() {
        try {
            int pos = 0;
            ArrayList<ComplaintsDataModel> data = ComplaintsTableAdapter.getComplaintByType("G");
            for (int i = -1; i < data.size(); i++) {
                SpinnerDataModel model = new SpinnerDataModel();
                if (i == -1) {
                    model.setName(getResources().getString(R.string.Select_Complaint));
                    model.setId("0");
                } else {
                    if (languageManager.getLang().equals("en")) {
                        model.setName(data.get(i).getCmnName());
                    } else {
                        model.setName(data.get(i).getCmnNameArabic());
                    }
                    model.setId(data.get(i).getCmnID());
                    if (isEdit) {
                        if (data.get(i).getCmnID().equals(editData.get(0).gComp_Comp_ID)) {
                            pos = i + 1;
                        }
                    }
                }
                generalComplaintsList.add(model);
            }
            generalComplaintsAdapter = new SpinnerAdapter(CustomerComplaintsActivity.this, generalComplaintsList);
            ddCompliantNatureGeneral.setAdapter(generalComplaintsAdapter);
            ddCompliantNatureGeneral.setSelection(pos);
            tvSpinnerData.setText(generalComplaintsList.get(pos).getName());
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void setSpinnerProductList() {
        try {

            ArrayList<CustomerItemDataModel> prodData = CustomerItemsTableAdapter.getAllCustomerProducts(customer_id);
            Log.d("test", "setSpinnerProductList: " + prodData.size());
            for (int i = -1; i < prodData.size(); i++) {
                SpinnerDataModel model = new SpinnerDataModel();
                if (i == -1) {
                    model.setName(getResources().getString(R.string.Select_Product));
                    model.setId("0");
                } else {
                    model.setName(prodData.get(i).getItm_name());
                    model.setId(prodData.get(i).getPrd_id());
                }

                productList.add(model);
            }
            productListAdapter = new SpinnerAdapter(CustomerComplaintsActivity.this, productList);
            spinnerPrdList.setAdapter(productListAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void setSpinnerComplaintProduct() {
        try {
            ArrayList<ComplaintsDataModel> data = ComplaintsTableAdapter.getComplaintByType("P");
            for (int i = -1; i < data.size(); i++) {
                SpinnerDataModel model = new SpinnerDataModel();
                if (i == -1) {
                    model.setName(getResources().getString(R.string.Select_Complaint));
                    model.setId("0");
                } else {
                    model.setName(data.get(i).getCmnName());
                    model.setId(data.get(i).getCmnID());
                }
                productComplaintsList.add(model);
            }
            productComplaintsAdapter = new SpinnerAdapter(CustomerComplaintsActivity.this, productComplaintsList);
            ddCompliantNatureProduct.setAdapter(productComplaintsAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void initProductComplaintRecyclerView() {
        try {
            setCustomerLayoutManager();
            productAdapter = new ProductComplaintListAdapter(CustomerComplaintsActivity.this, product_list, fromPage);
            rvProductComplaints.setAdapter(productAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
        //fetchCustomerProductComplaints();
    }

    private void setCustomerLayoutManager() {
        linearLayoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL,
                false);
        rvProductComplaints.setLayoutManager(linearLayoutManager);
    }

    private void getProductData() {
        clearProducList();
        ArrayList<CustomerProdComplaintsDBModel> userDataList = CustomerProdComplaintsTableAdapter.getAllUserData(String.valueOf(blankRowID));
        if (userDataList.size() > 0) {
            cvProductList.setVisibility(View.VISIBLE);
        }
        for (int i = 0; i < userDataList.size(); i++) {
            CustomerProdComplaintsDBModel model = new CustomerProdComplaintsDBModel();
            // model.setit(userDataList.get(i).getpComp_Cus_Name());
            Loggable.d(getResources().getString(R.string.ProductID) + userDataList.get(i).getpComp_PrdID());
            model.setpComp_Comp_Name(userDataList.get(i).getpComp_Cus_Name());
            // Change when product master is done
            model.setpComp_PrdName(userDataList.get(i).getpComp_PrdName());
            model.setpComp_Comp_Name(userDataList.get(i).getpComp_Comp_Name());
            model.setpComp_PrdID(userDataList.get(i).getpComp_PrdID());
            product_list.add(model);
        }

        productAdapter.notifyDataSetChanged();
    }

    private void clearProducList() {
        if (productAdapter != null) {
            product_list.clear();
            productAdapter.notifyDataSetChanged();
        }
    }


    private void customAlert(String desc) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(getResources().getString(R.string.alert))
                .setDescription(desc)
                .setPositiveButtonText(getResources().getString(R.string.ok))
                .isCancelable(true)
                .setListener(CustomerComplaintsActivity.this)
                .setTag("Mandatory")
                .show();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try {
            if (tag.equals("Mandatory")) {

            } else if (String.valueOf(tag).equals("back")) {
                finish();

            } else if (String.valueOf(tag).equals("submit")) {

                insertToGeneralComplaintDB();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    private BroadcastReceiver BrdCstReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            try {
                CustomerProdComplaintsDBModel model = new CustomerProdComplaintsDBModel();
                model.setpComp_PrdName(intent.getStringExtra("prdName"));
                model.setSct_code(intent.getStringExtra("sctCode"));
                model.setBrd_Name(intent.getStringExtra("brdName"));
                model.setCat_Name(intent.getStringExtra("catName"));
                model.setSct_Name(intent.getStringExtra("sctName"));
                model.setpComp_PrdID(intent.getStringExtra("prdID"));
                model.setpComp_PrdDate(intent.getStringExtra("date"));
                model.setpComp_Batch_Code(intent.getStringExtra("batchCode"));
                model.setpComp_Comp_ID(intent.getStringExtra("complaintsID"));
                model.setpComp_Comp_Name(intent.getStringExtra("complaintName"));
                model.setpComp_Desc(intent.getStringExtra("remark"));
                //  model.setImgArrayList((ArrayList<CaptureImageMerchandisingArrayList>) intent.getSerializableExtra("image"));
                model.setImageBitmap((ArrayList<Bitmap>) intent.getSerializableExtra("image"));
                int pos = intent.getIntExtra("pos", -1);
                if (pos != -1) {
                    product_list.set(pos, model);
                } else if (!isProductIdExits(intent.getStringExtra("prdID"))) {

                    product_list.add(model);
                } else {
                    //   Toast.makeText(CustomerComplaintsActivity.this,"Product already added",Toast.LENGTH_SHORT).show();
                }

                productAdapter.notifyDataSetChanged();
                tvCount.setText("(" + product_list.size() + ")");
            }
            catch (Exception ex) {
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
            }

        }
    };

    private Boolean isProductIdExits(String prdId) {
        for (int i = 0; i < product_list.size(); i++) {
            if (product_list.get(i).getpComp_PrdID().equals(prdId)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void delete(int pos) {
        try {
            product_list.remove(pos);
            productAdapter.notifyDataSetChanged();
            tvCount.setText("(" + product_list.size() + ")");
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }
}
