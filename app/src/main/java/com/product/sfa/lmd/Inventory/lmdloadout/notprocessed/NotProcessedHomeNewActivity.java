package com.product.sfa.lmd.Inventory.lmdloadout.notprocessed;

import static com.product.sfa.utils.volley.Constants.SelNPPHP;
import static com.product.sfa.utils.volley.Constants.SelNPTag;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customtoast.CustomToast;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class NotProcessedHomeNewActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners {

    private ArrayList<LoadOutNPArrayList> customer_list = new ArrayList<>();
    private NotProcessedHomeNewAdapter not_processes_adapter;
    private RecyclerView rvCustomer;
    private LogFile logFile;
    ImageView ivBack, ivSearch, ivClear;
    TextView tvActivityTitle,tvNoData;
    EditText etSearch;
    RelativeLayout rl_title,rlBack;
    View albView;
    private String intentFlag, empID,loadOutType,driverID;
    public ProgressBar progressBar;
    LanguageManager languageManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_not_processed_home_new);

            cast();
            initValuesToViews();
            getIntentValues();
            initCustomerRecyclerView();

            //        fontSizeAssign(screenTextSize);
            listeners();
            if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }
    public void onBackPressed() {
        finish();
    }
    @Override
    protected void onResume() {
        super.onResume();
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                clearData();
                callForNotProcessedCustomerListPhp();
            } else {
                showAlertDialog(getString(R.string.alert), getString(R.string.No_internet_connection),
                        getString(R.string.try_again), getString(R.string.Discard), "", null);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        intentFlag = savedInstanceState.getString("intentFlag");
        empID = savedInstanceState.getString("empID");
        loadOutType = savedInstanceState.getString("loadOutType");
        driverID = savedInstanceState.getString("driverID");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("intentFlag", intentFlag);
        outState.putString("empID", empID);
        outState.putString("loadOutType", loadOutType);
        outState.putString("driverID", driverID);

    }

    private void getIntentValues() {
        try{
            if (getIntent().hasExtra("intentFlag")) {
                intentFlag = getIntent().getStringExtra("intentFlag");
                empID = getIntent().getStringExtra("empID");
                loadOutType = getIntent().getStringExtra("loadOutType");
                if (loadOutType.equals("V")) {
                    driverID = getIntent().getStringExtra("driverID");
                } else {
                    driverID = "";
                }

            } else {
                throw new RuntimeException("No intentFlag has been send via intent");
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }



    private void cast() {
        try{
            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            rlBack = albView.findViewById(R.id.rl_back);
            ivSearch = albView.findViewById(R.id.iv_search_not_processed_home);
            etSearch = findViewById(R.id.tv_search_not_processed_home);
            ivClear = findViewById(R.id.iv_clear_not_processed_home);
            tvNoData = findViewById(R.id.tv_nodata_not_processed_loadout);

            languageManager = new LanguageManager(this);
            progressBar = new ProgressBar(this);
            if (logFile == null)
                logFile = new LogFile(this);
            new DismissKeyboard(this, findViewById(R.id.rl_not_processed_home));
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }


    private void initValuesToViews() {

        tvActivityTitle.setText(R.string.LOnot_processed);
    }


    private void initCustomerRecyclerView() {
        try{
            rvCustomer = findViewById(R.id.rv_customers_not_processed_home);
            setCustomerLayoutManager();
            not_processes_adapter = new NotProcessedHomeNewAdapter(this, customer_list);
            rvCustomer.setAdapter(not_processes_adapter);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }


    private void setCustomerLayoutManager() {
        rvCustomer.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    private void clearData() {
        customer_list.clear();
        not_processes_adapter.notifyDataSetChanged();
    }

    private void listeners() {
        try{
            rlBack.setOnClickListener(view -> {
                finish();
                // showAlertDialog("", "Do you want to exit?", "YES", "NO", "Exit", null);
            });
            etSearch.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                }

                @Override
                public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                    if (etSearch.getText().length() > 0) {
                        ivClear.setVisibility(View.VISIBLE);
                    } else {
                        ivClear.setVisibility(View.INVISIBLE);
                    }
                }

                @Override
                public void afterTextChanged(Editable editable) {
                    if (etSearch.getText().length() > 0) {
                        ivClear.setVisibility(View.VISIBLE);
                        not_processes_adapter.updateList(filter(editable.toString().toLowerCase()));

                    } else {
                        ivClear.setVisibility(View.INVISIBLE);
                        not_processes_adapter.updateList(filter(editable.toString().toLowerCase()));
                    }
                }

            });
            ivClear.setOnClickListener(view -> {
                etSearch.setText("");
            });
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void callForNotProcessedCustomerListPhp() {
        try{
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW +SelNPPHP)
                    .setTag(SelNPTag)
                    .setListener(this)
                    .setKeys(Constants.SelNPRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getUsrId(),LoginSharedPref.getRouteId()})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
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

    private void customToastCall(String msg, Boolean isError, int time) {
        new CustomToast.Builder()
                .with(this)
                .isError(isError)
                .setDescription(msg)
                .setGravity(Gravity.CENTER)
                .setDuration(time)
                .show();
    }
    public ArrayList<LoadOutNPArrayList> filter(String searchKey) {
        ArrayList<LoadOutNPArrayList> list = new ArrayList<>();
        for (int i = 0; i < customer_list.size(); i++) {
            LoadOutNPArrayList model = customer_list.get(i);
            if (model.getDispatchNumber().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }



    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try{
            switch (String.valueOf(tag)) {
                case SelNPTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        tvNoData.setVisibility(View.VISIBLE);

                    }
                    else {
                        tvNoData.setVisibility(View.GONE);
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.SelNPJson, Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {
                            customer_list.clear();
                            for (int i = 0; i < res.length; i++) {
                                LoadOutNPArrayList model = new LoadOutNPArrayList();
//                            model.setDisPatchRefId(res[i][0]);
//                            model.setDate(res[i][1]);
//                            model.setCustomerCode(res[i][2]);
//                            model.setCustomerName(res[i][3]);
//                            model.setDsp_id(res[i][4]);
//                            model.setOrd_ID(res[i][5]);
//                            model.setReadyToLoadOut(res[i][6]);
//                            model.setCustomerId(res[i][7]);
//                            model.setEmpID(empID);

                                model.setDispatchNumber(res[i][0]);
                                model.setDate(res[i][1]);
                                model.setCus_Code(res[i][2]);
                                model.setCus_Name(res[i][3]);
                                model.setDsp_ID(res[i][4]);
                                model.setOrd_ID(res[i][5]);
                                model.setReadyToLoadOut(res[i][6]);
                                model.setCus_ID(res[i][7]);
                                model.setOrderID(res[i][8]);
                                model.setStatus(res[i][9]);
                                model.setCus_NameArabic(res[i][10]);
                                model.setDeliveryType(res[i][11]);
                                model.setDsp_ord_ID(res[i][12]);
                                model.setEmpID(empID);
                                customer_list.add(model);
                            }
//                        tvCount.setText(String.valueOf(del_list.size()));
                            not_processes_adapter.notifyDataSetChanged();
                        }
                    }
                    break;
                }
            }

        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }
}