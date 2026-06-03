package com.product.sfa.inventory.loadRequest.LoadRequestNew;


import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.SelectLoadReqPDFPHP;
import static com.product.sfa.utils.volley.Constants.SelectLoadReqPDFTag;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.inventory.loadRequest.LoadRequestHeaderDataModel;
import com.product.sfa.inventory.loadRequest.loadrequestdetail.loadRequestDetailNew.NewLoadRequestDetailActivity;
import com.product.sfa.inventory.loadRequest.previouslr.PreviousLoadRequestHeaderActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.sqlite.adapter.LoadRequestHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempLoadRequestDetailTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class LoadRequestNewActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners, ViewPdfListener,CustomVolleyRequest.OnCustomVolleyRequestCallBack{

    private ArrayList<LoadRequestHeaderDataModel> loadList = new ArrayList<>();
    private RecyclerView rvLoadRequest;
    ImageView ivBack;
    TextView tvActivityTitle;
    RelativeLayout rl_title,relAddNew,relPrevious,relSuggested,rlBack;
    View albView;
    Animation fadeInAnimation;
    private LogFile logFile;

    private LoadRequestAdapter loadRequestAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        super.onCreate(savedInstanceState);
        LoadRequestHeaderTableAdapter.init(this);
        TempLoadRequestDetailTableAdapter.init(this);
        setContentView(R.layout.activity_load_request_new);
        cast();
        initValuesToViews();
        initCustomerRecyclerView();
        listeners();
        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
//        relAddNew.setEnabled(true);
        getCustomerData();

        int count = LoadRequestHeaderTableAdapter.getDraftCount("d");
        if(count> 0){
            relAddNew.setAlpha(0.5f);
            relSuggested.setAlpha(0.5f);
            relPrevious.setAlpha(0.5f);
            relAddNew.setEnabled(false);
            relSuggested.setEnabled(false);
            relPrevious.setEnabled(false);
        }else {
            relAddNew.setAlpha(1.0f);
            relPrevious.setAlpha(1.0f);
            relSuggested.setAlpha(1.0f);
            relAddNew.setEnabled(true);
            relPrevious.setEnabled(true);
            relSuggested.setEnabled(true);

        }
    }

    @Override
    public void onBackPressed() {
        finish();
    }


    private void cast() {
        try{
        albView = findViewById(R.id.abl_title);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        rl_title = albView.findViewById(R.id.rl_title);
        relAddNew = findViewById(R.id.rl_add_load_request);
        relSuggested = findViewById(R.id.rl_suggested_load_request);
        relPrevious = findViewById(R.id.rl_previous_load_request);
        rvLoadRequest = findViewById(R.id.rv_new_load_request);
        fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
        if (logFile == null)
            logFile = new LogFile(this);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void getCustomerData() {
        loadList.clear();
        ArrayList<LoadRequestHeaderDataModel> list = new ArrayList<>();
        list.addAll(LoadRequestHeaderTableAdapter.getAllLoadRequestHeaderData());
        for (int i = 0; i < list.size(); i++) {
            LoadRequestHeaderDataModel model = new LoadRequestHeaderDataModel();
            model.setId(list.get(i).getId());
            model.setHeaderid(list.get(i).getHeaderid());
            model.setDate(list.get(i).getDate());
            model.setTime(list.get(i).getTime());
            model.setStatus(list.get(i).getStatus());
            loadList.add(model);
        }
        loadRequestAdapter.notifyDataSetChanged();


    }

    private void initValuesToViews() {
        try{
        tvActivityTitle.setText(getText(R.string.load_request));
        if (LoginSharedPref.getEnableSuggestedLODReq().equals("N"))
            relSuggested.setVisibility(View.VISIBLE);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void initCustomerRecyclerView() {
        try{
        rvLoadRequest = findViewById(R.id.rv_new_load_request);
        setCustomerLayoutManager();
        loadRequestAdapter = new LoadRequestAdapter(this, loadList);
        rvLoadRequest.setAdapter(loadRequestAdapter);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void setCustomerLayoutManager() {
        rvLoadRequest.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    private void listeners() {
        try{
        rlBack.setOnClickListener(view -> {
            finish();
        });

        relAddNew.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                relAddNew.startAnimation(fadeInAnimation);

                int count = LoadRequestHeaderTableAdapter.getDraftCount("d");
//                Toast.makeText(LoadRequestActivity.this,String.valueOf(count),Toast.LENGTH_SHORT).show();
                if(count == 0){
                    relAddNew.setEnabled(false);
                    TempLoadRequestDetailTableAdapter.deleteTempLoadReqTable();
//                    Intent intent = new Intent(LoadRequestActivity.this, LoadRequestDetailActivity.class);
                    Intent intent = new Intent(LoadRequestNewActivity.this, NewLoadRequestDetailActivity.class);
                    intent.putExtra("isPage", "addNew");
                    intent.putExtra("id","0");
                    intent.putExtra("HeaderId","");
                    startActivity(intent);
                }
                else {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Already_have_a_draft),
                            getResources().getString(R.string.ok), null, "additem", null);
                }

            }
        });


        relSuggested.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                relSuggested.startAnimation(fadeInAnimation);

                int count = LoadRequestHeaderTableAdapter.getDraftCount("d");
//                Toast.makeText(LoadRequestActivity.this,String.valueOf(count),Toast.LENGTH_SHORT).show();
                if(count == 0){
                    TempLoadRequestDetailTableAdapter.deleteTempLoadReqTable();
                    relAddNew.setEnabled(false);
                    Intent intent = new Intent(LoadRequestNewActivity.this, NewLoadRequestDetailActivity.class);

//                    Intent intent = new Intent(LoadRequestActivity.this, LoadRequestDetailActivity.class);
                    intent.putExtra("isPage", "suggested");
                    intent.putExtra("id","0");
                    intent.putExtra("HeaderId","");
                    startActivity(intent);
                }
                else {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Already_have_a_draft),
                            getResources().getString(R.string.ok), null, "additem", null);
                }

            }
        });

        relPrevious.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                relPrevious.startAnimation(fadeInAnimation);

                int count = LoadRequestHeaderTableAdapter.getDraftCount("d");
                if(count == 0) {
                    TempLoadRequestDetailTableAdapter.deleteTempLoadReqTable();
                    Intent intent = new Intent(LoadRequestNewActivity.this, PreviousLoadRequestHeaderActivity.class);
                    intent.putExtra("isPage", "recent");
                    intent.putExtra("id", "0");
                    startActivity(intent);
                }
                else {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Already_have_a_draft),
                            getResources().getString(R.string.ok), null, "", null);
                }
            }
        });
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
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
    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void viewPdf(int pos) {
        try{
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + SelectLoadReqPDFPHP)
                    .setTag(SelectLoadReqPDFTag)
                    .setListener(this)
                    .setKeys(Constants.SelectLoadReqPDFKeys)
                    .setValues(new String[]{loadList.get(pos).getHeaderid()})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {

        try{
        switch (String.valueOf(tag)) {
            case SelectLoadReqPDFTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
//                    if (progressBar.isShowing()) {
//                        progressBar.dismiss();
//                    }
                } else {
                    String res = response;
                    try {
                        JSONObject jsonObject = new JSONObject(res);
                        // Extract values from the JSON
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        JSONObject resultObject = resultArray.getJSONObject(0); // Assuming there's only one PDF URL
                        String pdfUrl = resultObject.getString("PDFurl");
                        String status = resultObject.getString("Status");

//                        if (URLUtil.isValidUrl(pdfUrl)) {
                        if (status.equals("success")) {
                            try {
                                Intent intent = new Intent(Intent.ACTION_VIEW);
                                intent.setDataAndType(Uri.parse(pdfUrl), "application/pdf");
                                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                                startActivity(intent);
                            } catch (ActivityNotFoundException e) {
                                Toast.makeText(this, "No PDF viewer found", Toast.LENGTH_SHORT).show();
                            }
                        } else {
                            Toast.makeText(this, "This is not approved request", Toast.LENGTH_SHORT).show();
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.SelectLoadReqPDFPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
//                    if (progressBar.isShowing()) {
//                        progressBar.dismiss();
//                    }
                }
            }
            break;
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case SelectLoadReqPDFTag: {
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.SelectLoadReqPDFPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                showAlertDialog(getResources().getString(R.string.alert), errorMessage,
                        getResources().getString(R.string.ok), "", "", "");
            }
        }
    }
}