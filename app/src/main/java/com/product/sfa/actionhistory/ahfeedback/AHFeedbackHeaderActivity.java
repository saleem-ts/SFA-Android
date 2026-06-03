package com.product.sfa.actionhistory.ahfeedback;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.view.animation.Animation;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetFeedbackHeaderKeys;
import static com.product.sfa.utils.volley.Constants.GetFeedbackHeaderTag;

public class AHFeedbackHeaderActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack,CustomAlertDialog.OnAlertButtonClickListeners {
    View inventView;
    RelativeLayout rlback,rlReason;
    ImageView ivReason;
    TextView tvTitle,tvNodata,tvcount;
    private ArrayList<ActionHistoryDataModel> ah_list = new ArrayList<>();
    private AHFeedbackHeaderAdapter ahFeedbackHeaderAdapter;
    CardView cvgeneralfeedback,cvproductfeedback;
    RecyclerView rvFeedbackItems;
    Animation fadeInAnimation;
    String cusID,transaction_id,fromPage;
    private Handler handler = new Handler();
    private Runnable refreshRunnable;
    private final int REFRESH_INTERVAL = 5000;
    private Spinner spinnerFeedbackType;
    ArrayList<SpinnerDataModel> spinnerfblist;
    SpinnerAdapter spinnerFbAdapter;
    LanguageManager languageManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_ahfeedback_header);
            getIntentValues();
            cast();
            initValuesToViews();
            getItemData();
            setSpinnerSubCat();
            initItemsRecylerView();
            listner();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    protected void onResume() {
        getItemData();
        setSpinnerSubCat();
        super.onResume();
    }

    private void getItemData() {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            String customerId,cseID;

            if(fromPage.equals("ah")){
                customerId=cusID;
                cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);
            }else{
                customerId="";
                cseID="";
            }
            if (status.isConnected() != null) {
    //                progressBar.setCancelable(false);
    //                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.GetFeedbackHeaderPHP)
                        .setKeys(GetFeedbackHeaderKeys)
                        .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(), LoginSharedPref.getRouteId(),customerId,cseID})
                        .setTag(GetFeedbackHeaderTag)
                        .setListener(this)
                        .setLogfile(true)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert),  getResources().getString(R.string.alert),  getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok), "", "");
            }
        }catch(Exception ex) {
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
    private void listner() {
        try{
            rlback.setOnClickListener(view -> {
                finish();

            });
            spinnerFeedbackType.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                    String Filter  = spinnerfblist.get(position).getName();
                    if (Filter.equals("All")){
                        Log.d("Spinner", "All selected, reloading full data");

                        getItemData();
                        ahFeedbackHeaderAdapter.updateList(ah_list);

                    }
                    else
                        spinnerFilter(spinnerfblist.get(spinnerFeedbackType.getSelectedItemPosition()).getName());
    //                spinnerFilter1(spinnerAreaList.get(spinnerAreaType.getSelectedItemPosition()).getId());
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


    }

    private void spinnerFilter(String astId) {
        ArrayList<ActionHistoryDataModel> list = new ArrayList<>();
        for (int i = 0; i < ah_list.size(); i++) {
            ActionHistoryDataModel model = ah_list.get(i);
            if (astId.equals(model.getCfb_FeedBack_Type())) {
                list.add(model);
            }
        }
        ahFeedbackHeaderAdapter.updateList(list);
    }
    private void setSpinnerSubCat() {
        String[] sections = {getResources().getString(R.string.All), getResources().getString(R.string.General), getResources().getString(R.string.Product)};
        spinnerfblist.clear();
        for (int i = 0; i < 3; i++) {
            SpinnerDataModel model = new SpinnerDataModel();
            model.setName(sections[i]);
            model.setId(String.valueOf(i));
            spinnerfblist.add(model);
        }
        spinnerFbAdapter = new SpinnerAdapter(AHFeedbackHeaderActivity.this, spinnerfblist);
        spinnerFeedbackType.setAdapter(spinnerFbAdapter);
    }

    private void initItemsRecylerView() {
        rvFeedbackItems = findViewById(R.id.rv_items_feedback);
        setCustomerLayoutManager();
        ahFeedbackHeaderAdapter = new AHFeedbackHeaderAdapter(this, ah_list);
        rvFeedbackItems.setAdapter(ahFeedbackHeaderAdapter);
    }


    private void setCustomerLayoutManager() {
        rvFeedbackItems.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );

    }

    private void initValuesToViews() {

        tvTitle.setText(R.string.AH_Feedback);
    }

    private void cast() {
        inventView = findViewById(R.id.ab_competitorActivity);
        rlback = inventView.findViewById(R.id.rl_back);
        tvTitle = inventView.findViewById(R.id.tv_activity_title);
//        spinnerCat = findViewById(R.id.sp_categories);
        spinnerFeedbackType = findViewById(R.id.sp_sub_categories);
        spinnerfblist = new ArrayList<>();
//        spinnerSubCatList = new ArrayList<>();
//        progressBar = new ProgressBar(this);
        languageManager = new LanguageManager(this);

    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            cusID = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            fromPage = getIntent().getStringExtra("fromPage");
        }
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case GetFeedbackHeaderTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
//                        if (progressBar.isShowing()) {
//                            progressBar.dismiss();
//                        }
                    ah_list.clear();
                    ahFeedbackHeaderAdapter.notifyDataSetChanged();
                } else {

//                    tvcount.setVisibility(View.VISIBLE);

                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetFeedbackHeaderJson, Constants.JSON_ARRAY_RESULT);

                    ah_list.clear();

                    for (int i = 0; i < res.length; i++) {

                        ActionHistoryDataModel model = new ActionHistoryDataModel();
                        model.setCfb_ID(res[i][0]);
                        model.setCfb_Number(res[i][1]);
                        model.setCus_ID(res[i][3]);
                        if (languageManager.getLang().equals("en")) {
                            model.setCfb_FeedBack_Type(res[i][2]);
                        }else{
                            model.setCfb_FeedBack_Type(res[i][8]);
                        }
                        model.setCus_Code(res[i][4]);
                        if (languageManager.getLang().equals("en")) {
                            model.setCus_Name(res[i][5]);
                        }else{
                            model.setCus_Name(res[i][7]);

                        }
                        model.setDate(res[i][6]);
                        ah_list.add(model);
                    }
                    ahFeedbackHeaderAdapter.notifyDataSetChanged();

//                        progressBar.dismiss();
                }
            }
            break;

        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}