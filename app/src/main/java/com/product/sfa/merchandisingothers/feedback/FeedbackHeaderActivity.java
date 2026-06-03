package com.product.sfa.merchandisingothers.feedback;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.view.animation.Animation;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;


import com.product.sfa.R;
import com.product.sfa.merchandisingothers.feedback.ProductFeedback.ProductFeedbackItemListingActivity;
import com.product.sfa.merchandisingothers.feedback.generalFeedback.GeneralFeedbackActivity;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.ListCusFeedbackKeys;
import static com.product.sfa.utils.volley.Constants.ListCusFeedbackTag;


public class FeedbackHeaderActivity extends AppCompact implements CustomVolleyRequest.OnCustomVolleyRequestCallBack {
    View inventView;
    RelativeLayout rlback,rlReason;
    ImageView ivReason;
    TextView tvTitle,tvNodata,tvcount;
    private ArrayList<FeedbackDataModel> feed_list = new ArrayList<>();
    private FeedbackHeaderAdapter feedbackHeaderAdapter;
    CardView cvgeneralfeedback,cvproductfeedback;
    RecyclerView rvFeedbackItems;
    Animation fadeInAnimation;
    String cusID,trans_id,fromPage;
    private Handler handler = new Handler();
    private Runnable refreshRunnable;
    private final int REFRESH_INTERVAL = 5000;
    LanguageManager languageManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_feedback_header);
        getIntentValues();
        cast();
        initValuesToViews();
        initItemsRecylerView();
        listner();
        startAutoRefresh();

    }

        private void startAutoRefresh() {
            refreshRunnable = new Runnable() {
                @Override
                public void run() {
                    getItemData();
                    handler.postDelayed(this, REFRESH_INTERVAL);  // Schedule next refresh
                }
            };
            handler.post(refreshRunnable);
        }


    @Override
    protected void onResume() {
        getItemData();
        super.onResume();
    }

    private void getItemData() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
//                progressBar.setCancelable(false);
//                progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.ListCusFeedbackPHP)
                    .setKeys(ListCusFeedbackKeys)
                    .setValues(new String[]{cusID})
                    .setTag(ListCusFeedbackTag)
                    .setListener(this)
                    .setLogfile(true)
                    .setLogfile(true)
                    .setFullResponsePrint(false)
                    .start();
        } else {
            showAlertDialog("", getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", "");
        }

    }

    private void showAlertDialog(String s, String alert, String no_internet_connection, String ok, String s1, String s2) {
    }

    private void listner() {
        rlback.setOnClickListener(view -> {
//            Intent intent = new Intent(FeedbackHeaderActivity.this, CustomerOperationsActivity.class);  // Replace TargetActivity.class with your desired activity
//            intent.putExtra("customer_id", cusID);
//            startActivity(intent);
            finish();

         });
        cvgeneralfeedback.setOnClickListener(view -> {
//            cvgeneralfeedback.startAnimation(fadeInAnimation);


            Intent intent = new Intent(FeedbackHeaderActivity.this, GeneralFeedbackActivity.class);
//            intent.putExtra("FromPage", "customerOperation");
            intent.putExtra("customer_id", cusID);
            intent.putExtra("transaction_id", trans_id);
//            intent.putExtra("transaction_id", transaction_id);
//            intent.putExtra("pid_pih_ID", pid_pih_ID);

            startActivity(intent);
        });
        cvproductfeedback.setOnClickListener(view -> {
//            cvproductfeedback.startAnimation(fadeInAnimation);


            Intent intent = new Intent(FeedbackHeaderActivity.this, ProductFeedbackItemListingActivity.class);
//            intent.putExtra("FromPage", "customerOperation");
            intent.putExtra("customer_id", cusID);
            intent.putExtra("transaction_id", trans_id);

//            intent.putExtra("transaction_id", transaction_id);
//            intent.putExtra("pid_pih_ID", pid_pih_ID);

            startActivity(intent);

        });


    }

    private void initItemsRecylerView() {
        rvFeedbackItems = findViewById(R.id.rv_items_feedback);
        setCustomerLayoutManager();
        feedbackHeaderAdapter = new FeedbackHeaderAdapter(this, feed_list);
        rvFeedbackItems.setAdapter(feedbackHeaderAdapter);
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

        tvTitle.setText(R.string.feedback);
    }

    private void cast() {
        inventView = findViewById(R.id.ab_competitorActivity);
        rlback = inventView.findViewById(R.id.rl_back);
        tvTitle = inventView.findViewById(R.id.tv_activity_title);
        tvcount = findViewById(R.id.tv_feedback_count);
        tvNodata = findViewById(R.id.tv_nodata_feedback);
        cvgeneralfeedback = findViewById(R.id.cv_general_feedback);
        cvproductfeedback = findViewById(R.id.cv_product_feedback);
        languageManager=new LanguageManager(this);
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            cusID = getIntent().getStringExtra("customer_id");
            trans_id = getIntent().getStringExtra("transaction_id");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case ListCusFeedbackTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
//                        if (progressBar.isShowing()) {
//                            progressBar.dismiss();
//                        }
                    feed_list.clear();
                    tvcount.setText("0");
                    tvNodata.setVisibility(View.VISIBLE);
                    feedbackHeaderAdapter.notifyDataSetChanged();
                } else {

                    tvcount.setVisibility(View.VISIBLE);
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.ListCusFeedbackJson, Constants.JSON_ARRAY_RESULT);
                    feed_list.clear();
                    for (int i = 0; i < res.length; i++) {

                        FeedbackDataModel model = new FeedbackDataModel();
                        model.setCfb_ID(res[i][0]);
                        model.setCfb_Number(res[i][1]);
                        model.setCfb_FeedBack_Type(res[i][2]);
                        model.setCreatedDate(res[i][3]);
                        model.setMsg_rcd(res[i][4]);
                        if(languageManager.getLang().equals("en")){
                            model.setUsr_Name(res[i][5]);
                        }else {
                            model.setUsr_Name(res[i][6]);
                        }
                        feed_list.add(model);
                    }
                    feedbackHeaderAdapter.notifyDataSetChanged();
                    tvNodata.setVisibility(View.GONE);
                    tvcount.setText(String.valueOf(feed_list.size()));
//                        progressBar.dismiss();
                }
            }
            break;

        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }
}