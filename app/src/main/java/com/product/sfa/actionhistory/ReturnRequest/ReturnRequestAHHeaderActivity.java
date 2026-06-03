package com.product.sfa.actionhistory.ReturnRequest;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.webkit.URLUtil;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.LanguageFragment;
import com.product.sfa.R;
import com.product.sfa.actionhistory.ReturnRequest.RRDetail.AHReturnRequestBatchSerialTableAdapter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.ReturnRequestHeaderDataModel;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetReturnPDFTag;
import static com.product.sfa.utils.volley.Constants.GetReturnRequestDetailTag;
import static com.product.sfa.utils.volley.Constants.GetReturnRequestPHP;
import static com.product.sfa.utils.volley.Constants.GetReturnRequestTag;
import static com.product.sfa.utils.volley.Constants.GetScheduleRtnDataPHP;
import static com.product.sfa.utils.volley.Constants.GetScheduleRtnDataTag;
import static com.product.sfa.utils.volley.Constants.SelectOrderPDFPHP;
import static com.product.sfa.utils.volley.Constants.SelectOrderPDFTag;

public class ReturnRequestAHHeaderActivity extends AppCompatActivity implements ReturnRequestAHListener1,CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack {
    View albView;
    CardView cvWithInvoice,cvWithOutInvoice;
    RecyclerView rvReturnReqList;
    TextView tvCount,tvNoData,tvActivityTitle;
    ImageView ivBack,ivMenu;
    ProgressBar progressBar;
LanguageManager languageManager;
    RelativeLayout rlBack;
    private ReturnRequestAhAdapter returnRequestAhAdapter;
    private ArrayList<ReturnRequestAHDatamodel> retRqList = new ArrayList<>();
    String customer_id,fromPage,transaction_id;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            CustomerVisitStatusTableAdapter.init(this);
            AHReturnRequestBatchSerialTableAdapter.init(this);
            setContentView(R.layout.activity_return_request_ahheader);
            AHReturnRequestBatchSerialTableAdapter.deleteTempTable();
            cast();
            getIntentValues();
            listeners();
            intentValuesToView();
            initRecyclerView();
            getItemData();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            fromPage = getIntent().getStringExtra("fromPage");
            transaction_id= getIntent().getStringExtra("transaction_id");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }

    private void getItemData() {
//        String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);
//        Log.d("cseID",cseID);
//        Log.d("customer_id",customer_id);
//        Log.d("udp_id",StartEndDayProcessSharedPref.getUdpId());
        try{
            String customerId,cseID;
            if(fromPage.equals("ah")){
                customerId = customer_id;
                cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);
            }   else {
                customerId = "";
                cseID = "";
            }
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(MyApplication.URLNEW + GetReturnRequestPHP)
                        .setTag(GetReturnRequestTag)
                        .setListener(this)
                        .setKeys(Constants.GetReturnRequestKeys)
                        .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),customerId,cseID })
                        .setLogfile(true)
                        .start();

            } else {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            }

            returnRequestAhAdapter.notifyDataSetChanged();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void initRecyclerView() {
        rvReturnReqList=findViewById(R.id.rv_return_requests);
        setCustomerLayoutManager();
        returnRequestAhAdapter = new ReturnRequestAhAdapter(this, retRqList);
        rvReturnReqList.setAdapter(returnRequestAhAdapter);
    }

    private void setCustomerLayoutManager() {
        rvReturnReqList.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }


    private void intentValuesToView() {
        tvActivityTitle.setText(R.string.Return_Requests_New);
    }

    private void listeners() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
    }

    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);

        tvCount=findViewById(R.id.tv_request_count);
        tvNoData=findViewById(R.id.tv_nodata_return_retuest);
        progressBar = new ProgressBar(this);
        languageManager = new LanguageManager(this);
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case GetReturnRequestTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    tvNoData.setVisibility(View.VISIBLE);
                    tvCount.setText("0");

                } else {

                    tvNoData.setVisibility(View.GONE);
                    retRqList.clear();
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetReturnRequestJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {
                        ReturnRequestAHDatamodel model = new ReturnRequestAHDatamodel();
                        model.setInvoiceNumber(res[i][0]);
                        model.setRequestNumber(res[i][1]);
                        model.setDate(res[i][2]);
                        model.setCus_ID(res[i][3]);
                        model.setRequest_ID(res[i][4]);
                        model.setInv_ID(res[i][5]);
                        model.setCus_Code(res[i][7]);
                        model.setReturnType(res[i][6]);
                        model.setReturnTypeAr(res[i][17]);
                        model.setInvoiceType(res[i][18]);
                        model.setReturnBatchSetting(res[i][19]);


                        if (languageManager.getLang().equals("en")) {
                            model.setCus_Name(res[i][8]);

                        }else {
                            model.setCus_Name(res[i][16]);

                        }

                            model.setSubTotal(res[i][9]);
                        model.setVat(res[i][10]);
                        model.setTotal(res[i][11]);
                        model.setSignature(res[i][12]);
                        model.setAttachment(res[i][13]);
                        model.setRemark(res[i][14]);
                        model.setTime(res[i][15]);


                        retRqList.add(model);
                    }
//                    if (retRqList.size()==0)
//                        tvNoData.setVisibility(View.VISIBLE);

                    tvCount.setText(String.valueOf(retRqList.size()));
                    returnRequestAhAdapter.notifyDataSetChanged();
                    progressBar.dismiss();
                }
            }
            break;
            case GetReturnPDFTag: {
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
                        String pdfUrl = resultObject.getString("PDFRTNurl");

                        if (URLUtil.isValidUrl(pdfUrl)) {
                            try {
                                Intent intent = new Intent(Intent.ACTION_VIEW);
                                intent.setDataAndType(Uri.parse(pdfUrl), "application/pdf");
                                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                                startActivity(intent);
                            } catch (ActivityNotFoundException e) {
                                Toast.makeText(this, getResources().getString(R.string.No_PDF_viewer_found), Toast.LENGTH_SHORT).show();
                            }
                        } else {
                            Toast.makeText(this, getResources().getString(R.string.Invalid_URL_format), Toast.LENGTH_SHORT).show();
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
//                    if (progressBar.isShowing()) {
//                        progressBar.dismiss();
//                    }
                }
            }
            break;
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }

    @Override
    public void viewPdf(int pos,String reqNo) {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {

                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.GetReturnPDFPHP)
                        .setTag(GetReturnPDFTag)
                        .setListener(this)
                        .setKeys(Constants.GetReturnPDFRequestKeys)
                        .setValues(new String[]{reqNo})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();

            } else {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            }
        }catch(Exception ex) {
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
                .setListener(this)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .isCancelable(false)
                .show();
    }
}