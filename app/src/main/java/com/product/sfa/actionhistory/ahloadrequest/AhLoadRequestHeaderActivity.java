
package com.product.sfa.actionhistory.ahloadrequest;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.inventory.loadRequest.LoadRequestHeaderDataModel;
import com.product.sfa.inventory.loadRequest.ViewPdfListener;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.sqlite.adapter.LoadOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadRequestHeaderTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.SelectLoadReqPDFPHP;
import static com.product.sfa.utils.volley.Constants.SelectLoadReqPDFTag;

public class AhLoadRequestHeaderActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners,
        CustomVolleyRequest.OnCustomVolleyRequestCallBack, ViewPdfListener {

    private ArrayList<LoadRequestHeaderDataModel> loadList = new ArrayList<>();
    private AhLoadRequestHeaderAdapter ahLoadRequestHeaderAdapter;
    private RecyclerView rvLoadHeaderList;

    ImageView ivBack, ivSearch, ivClear;
    TextView tvActivityTitle, tvNoData;
    EditText etSearch;
    public ProgressBar progressBar;
    RelativeLayout rl_title,rlBack;
    View albView;
    private LogFile logFile;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            LoadOutHeaderTableAdapter.init(this);
            LoadRequestHeaderTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_load_in_home_action_history);
            cast();
            initValuesToViews();
            initCustomerRecyclerView();
            getLdHeaderData();
            listeners();
            if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

//    private void getLdHeaderData() {
//
//        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
//        if (status.isConnected() != null) {
//            progressBar.setCancelable(false);
//            progressBar.show();
//            new CustomVolleyRequest.Builder()
//                    .with(this)
//                    .setUrl(URL + AhLoadRequestHeaderPHP)
//                    .setListener(this)
//                    .setKeys(AhLoadRequestHeaderRequestKeys)
//                    .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),getString(R.string.datakey)})
//                    .setTag(AhLoadRequestHeaderTag)
//                    .start();
//        } else {
//            showAlertDialog(getResources().getString(R.string.alert),getResources().getString(R.string.No_internet_connection),
//                    getResources().getString(R.string.ok),"","",null);
//        }
//
//    }

    private void getLdHeaderData() {
        try{
            loadList.clear();
            ArrayList<LoadRequestHeaderDataModel> list = new ArrayList<>();
            list.addAll(LoadRequestHeaderTableAdapter.getAllLoadRequestHeaderHistoryData("c"));
            for (int i = 0; i < list.size(); i++) {
                LoadRequestHeaderDataModel model = new LoadRequestHeaderDataModel();
                model.setId(list.get(i).getId());
                model.setHeaderid(list.get(i).getHeaderid());
                model.setDate(list.get(i).getDate());
                model.setTime(list.get(i).getTime());
                model.setStatus(list.get(i).getStatus());
                loadList.add(model);
            }
            ahLoadRequestHeaderAdapter.notifyDataSetChanged();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        ivSearch = albView.findViewById(R.id.iv_search_loadin_home_history);
        etSearch = findViewById(R.id.tv_search_loadin_home_history);
        ivClear = findViewById(R.id.iv_clear_loadin_home_history);
        tvNoData = findViewById(R.id.tv_nodata_load_in_home_history);
        rl_title = albView.findViewById(R.id.rl_title);
        rlBack = albView.findViewById(R.id.rl_back);
        progressBar = new ProgressBar(this);
        new DismissKeyboard(this, findViewById(R.id.rl_loadin_home_history));
    }


    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.AH_Load_Request));
    }

    private void initCustomerRecyclerView() {
        rvLoadHeaderList = findViewById(R.id.rv_customers_loadin_home_history);
        setCustomerLayoutManager();
        ahLoadRequestHeaderAdapter = new AhLoadRequestHeaderAdapter(this, loadList);
        rvLoadHeaderList.setAdapter(ahLoadRequestHeaderAdapter);
    }


    private void setCustomerLayoutManager() {
        rvLoadHeaderList.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    private void clearData() {
        loadList.clear();
        ahLoadRequestHeaderAdapter.notifyDataSetChanged();
    }

    private void listeners() {
        try{
            rlBack.setOnClickListener(view -> {
                finish();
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
                        ahLoadRequestHeaderAdapter.updateList(filter(editable.toString().toLowerCase()));
                    } else {
                        ahLoadRequestHeaderAdapter.updateList(loadList);
                        ivClear.setVisibility(View.INVISIBLE);

                    }
                }

            });
            ivClear.setOnClickListener(view -> {
                etSearch.setText("");
            });
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    public ArrayList<LoadRequestHeaderDataModel> filter(String searchKey) {
        ArrayList<LoadRequestHeaderDataModel> list = new ArrayList<>();
        for (int i = 0; i < loadList.size(); i++) {
            LoadRequestHeaderDataModel model = loadList.get(i);
            if (model.getHeaderid().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }
    private void showAlertDialog (String title, String description, String postiveBtn, String negtiveBtn, String tag,Object supplementaryValues){

        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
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
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (String.valueOf(tag).equals(Constants.AhLoadRequestHeaderTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if (logFile != null) {
                    logFile.generateHeadLineLog(Constants.AhLoadRequestHeaderPHP);
                    logFile.generateKeyValueLog("Response", response);
                }
                tvNoData.setVisibility(View.VISIBLE);
            } else {
                tvNoData.setVisibility(View.GONE);
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.AhLoadRequestHeaderJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    clearData();
                    for (int i = 0; i < res.length; i++) {
                        LoadRequestHeaderDataModel model = new LoadRequestHeaderDataModel();
                        model.setLrhId(res[i][0]);
                        model.setHeaderid(res[i][1]);
                        model.setDate(res[i][2]);
                        model.setTime(res[i][3]);
                        model.setFlag(res[i][4]);
                        loadList.add(model);
                    }
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    ahLoadRequestHeaderAdapter.notifyDataSetChanged();
                } else {
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.AhLoadRequestHeaderPHP);
                        logFile.generateKeyValueLog("Response", response);

                    }
                }
            }
        }
        else if(String.valueOf(tag).equals(Constants.SelectLoadReqPDFTag)) {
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
                            Toast.makeText(this, getResources().getString(R.string.No_PDF_viewer_found), Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        Toast.makeText(this, getResources().getString(R.string.not_approved_request), Toast.LENGTH_SHORT).show();
                    }
                } catch (JSONException e) {
                    e.printStackTrace();
                }
//                    if (progressBar.isShowing()) {
//                        progressBar.dismiss();
//                    }
            }
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case SelectLoadReqPDFTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage,
                        getResources().getString(R.string.ok), "", "", "");
            }
        }
    }

    @Override
    public void viewPdf(int pos) {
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
    }
}