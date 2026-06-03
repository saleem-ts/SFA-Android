package com.product.sfa.merchandisingothers.feedback.ProductFeedback;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;


import com.product.sfa.R;
import com.product.sfa.merchandisingothers.feedback.FeedbackDataModel;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.ListProductFeedbackKeys;
import static com.product.sfa.utils.volley.Constants.ListProductFeedbackTag;


public class ProductFeedbackItemListingActivity extends AppCompact implements ProductFeedbackClickListener,CustomVolleyRequest.OnCustomVolleyRequestCallBack{
    View inventView;
    RelativeLayout rlback,rlReason;
    ImageView ivReason;
    TextView tvTitle,tvNodata,tvcount;
    CardView cvSearch;
    ImageView ivClear;
     EditText etSearch;
     RecyclerView rvItems;
     RelativeLayout rlFilter;
     String cusID,trans_id;
     LanguageManager languageManager;
     ProgressBar progressBar;
    private ArrayList<FeedbackDataModel> feed_list = new ArrayList<>();
    private ProductFeedbackItemListingAdapter productFeedbackItemListingAdapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_product_feedback_item_listing);
        getIntentValues();
        cast();
        initValuesToViews();
        initItemsRecylerView();
        listner();
        getItemdata();
    }

    private void getItemdata() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.ListProductFeedbackPHP)
                    .setKeys(ListProductFeedbackKeys)
                    .setValues(new String[]{cusID})
                    .setTag(ListProductFeedbackTag)
                    .setListener(this)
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

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {


            cusID = getIntent().getStringExtra("customer_id");
            trans_id = getIntent().getStringExtra("transaction_id");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }

    private void cast() {
        inventView = findViewById(R.id.abl_customer_selection);
        rlback = inventView.findViewById(R.id.rl_back);
        tvTitle = inventView.findViewById(R.id.tv_activity_title);
        etSearch = findViewById(R.id.et_dcd_search);
        ivClear = findViewById(R.id.iv_clear_search_dcd);
        rlFilter = findViewById(R.id.filter);
        languageManager = new LanguageManager(this);
        progressBar=new ProgressBar(this);
    }

    private void initValuesToViews() {
        tvTitle.setText(getResources().getString(R.string.product_feedback));
    }

    private void initItemsRecylerView() {
        rvItems = findViewById(R.id.rv_items_feedback);
        setCustomerLayoutManager();
        productFeedbackItemListingAdapter = new ProductFeedbackItemListingAdapter(this, feed_list,cusID);
        rvItems.setAdapter(productFeedbackItemListingAdapter);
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

    private void listner() {
        rlback.setOnClickListener(view -> {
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
                    productFeedbackItemListingAdapter.updateList(filter(editable.toString().trim()));
                } else {
                    ivClear.setVisibility(View.INVISIBLE);
                    productFeedbackItemListingAdapter.updateList(feed_list);
                }
            }

        });
        ivClear.setOnClickListener(view -> {
            etSearch.setText("");
        });
    }

    public ArrayList<FeedbackDataModel> filter(String searchKey) {
        ArrayList<FeedbackDataModel> list = new ArrayList<>();
        try {
            for (int i = 0; i < feed_list.size(); i++) {
                FeedbackDataModel model = feed_list.get(i);
                if (model.getPrd_Code().toLowerCase().contains(searchKey) || model.getPrd_Name().toLowerCase().contains(searchKey)) {
                    list.add(model);
                }
            }
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }
        return list;
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case ListProductFeedbackTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                    feed_list.clear();
                    productFeedbackItemListingAdapter.notifyDataSetChanged();
                } else {

//                    tvArCount.setVisibility(View.VISIBLE);

                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.ListProductFeedbackJson, Constants.JSON_ARRAY_RESULT);

                    feed_list.clear();

                    for (int i = 0; i < res.length; i++) {

                        FeedbackDataModel model = new FeedbackDataModel();
                        model.setPrd_ID(res[i][0]);
                        model.setPrd_Code(res[i][1]);
                        if(languageManager.getLang().equals("en")){
                            model.setPrd_Name(res[i][2]);
                            model.setCat_Name(res[i][8]);
                            model.setSct_Name(res[i][9]);
                            model.setBrd_Name(res[i][10]);
                            model.setProductType(res[i][7]);
                        }
                        else{
                            model.setPrd_Name(res[i][11]);
                            model.setCat_Name(res[i][13]);
                            model.setSct_Name(res[i][14]);
                            model.setBrd_Name(res[i][15]);
                            model.setProductType(res[i][12]);

                        }
                        model.setIs_CEOItem(res[i][3]);

                            feed_list.add(model);
                    }
                    productFeedbackItemListingAdapter.notifyDataSetChanged();
//                    tvArCount.setText(String.valueOf(requestList.size()));
                        progressBar.dismiss();
                }
            }
            break;

        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }

    @Override
    public void onclick(int pos) {
        Intent intent = new Intent(ProductFeedbackItemListingActivity.this, ProductFeedbackActivity.class);

        intent.putExtra("customer_id", cusID);
        intent.putExtra("transaction_id", trans_id);
        intent.putExtra("prdcode", feed_list.get(pos).getPrd_Code());
        intent.putExtra("prdid", feed_list.get(pos).getPrd_ID());
        intent.putExtra("prd_name", feed_list.get(pos).getPrd_Name());
        intent.putExtra("prd_cat", feed_list.get(pos).getCat_Name());
        intent.putExtra("prd_subcat", feed_list.get(pos).getSct_Name());
        intent.putExtra("prd_brand", feed_list.get(pos).getBrd_Name());
        startActivity(intent);
        finish();
    }
}