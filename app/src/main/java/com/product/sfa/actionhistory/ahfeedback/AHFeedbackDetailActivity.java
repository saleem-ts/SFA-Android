package com.product.sfa.actionhistory.ahfeedback;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.android.volley.RequestQueue;
import com.product.sfa.R;
import com.product.sfa.merchandisingothers.feedback.FeedbackDataModel;
import com.product.sfa.merchandisingothers.feedback.FeedbackDetailAdapter;
import com.product.sfa.merchandisingothers.feedback.ProductFeedback.ImageDisplayAdapterNew;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.ListFeedbackMessageKeys;
import static com.product.sfa.utils.volley.Constants.ListFeedbackMessageTag;
import static com.product.sfa.utils.volley.Constants.SelFeedbackHeaderImagesTag;
import static com.product.sfa.utils.volley.Constants.SelectFeedbackHeaderImagesTag;
import static com.product.sfa.utils.volley.Constants.SelectFeedbackHeaderdetailTag;
import static com.product.sfa.utils.volley.Constants.SelectFeedbackMessagedetailKeys;
import static com.product.sfa.utils.volley.Constants.SelectFeedbackMessagedetailTag;
import static com.product.sfa.utils.volley.Constants.selFeedbackHeaderTag;

public class AHFeedbackDetailActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack  {
    View inventView,productdetail,productview;
    TextView tvTitle,tvDate,tvName,tvremarksdate,tvMobilenumber,tvSelectfile,tvNatureoffeedback,tvsatff_behavior,tvRemarks,tvstatus,tvfeedbacktype,tv_attachDocument;
    RecyclerView rvImagesItem,rvChat;
    ImageView ivAttach,ivLpoAttachment,ivFile,ivfileclose;
    EditText etMessage;
    String name;
    CardView cvMark_resolve,cvsend_reply,cvLpoAttachment,cvAttach;
    RelativeLayout rlback;
    TextView tvitemcode,tvitemname,tvitemcat,tvitemsubcat,tvitembrand;
    RecyclerView.LayoutManager layoutManager;
    private ArrayList<FeedbackDataModel> feed_list = new ArrayList<>();
    private ArrayList<FeedbackDataModel> image_list = new ArrayList<>();
    private ArrayList<FeedbackDataModel> chat_list = new ArrayList<>();
    private ImageDisplayAdapterNew imgdisplayadapter;
    private FeedbackDetailAdapter feedbackDetailAdapter;
    String Images="",cfb_id,fedback_type,encoded,cfb_number;
    ProgressBar progressBar;
    LanguageManager languageManager;
    Uri uriPdfFile;
    private RequestQueue rQueue;
    String pdfUrl = "";
    String pdfName = "";
    String nature_of_feedback;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_ahfeedback_detail);
            getIntentvalues();
            cast();
            initvaluetoview();
            listener();
            initImageRecyclerView();
            getFeedbackImageData();
            getFeedbackdetaildata();
            initItemRecyclerView();
            getchatData();
            NestedScrollView nestedScrollView = findViewById(R.id.nest_id);
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private void getchatData() {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
    //                progressBar.setCancelable(false);
    //                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.SelectFeedbackMessagedetailPhp)
                        .setKeys(SelectFeedbackMessagedetailKeys)
                        .setValues(new String[]{cfb_id})
                        .setTag(SelectFeedbackMessagedetailTag)
                        .setListener(this)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
    //        } else {
    //            showAlertDialog("", "Alert", "No internet connection",
    //                    "Ok", "", "");
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private void initItemRecyclerView() {
        rvChat = findViewById(R.id.rv_chat_items);
        setCustomerLayoutManager();
        feedbackDetailAdapter = new FeedbackDetailAdapter(this, chat_list,pdfUrl);
        rvChat.setAdapter(feedbackDetailAdapter);


    }

    private void setCustomerLayoutManager() {
        rvChat.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    private void getFeedbackdetaildata() {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl( URLNEW + Constants.SelectFeedbackHeaderdetailPhp)
                        .setKeys(Constants.SelectFeedbackHeaderdetailKeys)
                        .setValues(new String[]{cfb_id})
                        .setTag(SelectFeedbackHeaderdetailTag)
                        .setListener(this)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private void getFeedbackImageData() {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl( URLNEW + Constants.SelectFeedbackHeaderImagesPhp)
                        .setKeys(Constants.SelectFeedbackHeaderImagesKeys)
                        .setValues(new String[]{cfb_id})
                        .setTag(SelectFeedbackHeaderImagesTag)
                        .setListener(this)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private void initImageRecyclerView() {
        rvImagesItem = findViewById(R.id.rv_item_images);
        layoutManager = new GridLayoutManager(this, 2);
        rvImagesItem.setLayoutManager(layoutManager);
        rvImagesItem.setAdapter(imgdisplayadapter);
        image_list = new ArrayList<>();
        imgdisplayadapter = new ImageDisplayAdapterNew(this,image_list);
        rvImagesItem.setAdapter(imgdisplayadapter);
    }

    private void listener() {
        rlback.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
              finish();
            }
        });
    }

    private void initvaluetoview() {
        if(fedback_type.equals("Product"))
        {
            productview.setVisibility(View.VISIBLE);
        }
        else
        {
            productview.setVisibility(View.GONE);
        }
    }

    private void cast() {
        inventView = findViewById(R.id.abl_customer_selection);
        rlback = inventView.findViewById(R.id.rl_back);
        tvTitle = inventView.findViewById(R.id.tv_activity_title);
        productview = findViewById(R.id.product_details_con);
        tvitemcode = productview.findViewById(R.id.tv_item_code);
        tvitemname = productview.findViewById(R.id.tv_item_name);
        tvitemcat = productview.findViewById(R.id.tv_item_category);
        tvitemsubcat = productview.findViewById(R.id.tv_item_sub_category);
        tvitembrand = productview.findViewById(R.id.tv_brand);
        productdetail = findViewById(R.id.product_details);
        tvremarksdate= findViewById(R.id.tv_date_remarks);
        tvDate = productdetail.findViewById(R.id.tv_date);
        tvName = productdetail.findViewById(R.id.tv_cus_name);
        tvMobilenumber =productdetail. findViewById(R.id.tv_mobile);
        tvNatureoffeedback =productdetail. findViewById(R.id.tv_natureof_feedback);
        tvsatff_behavior =productdetail. findViewById(R.id.tv_staff_behaviour);
        tvstatus =productdetail. findViewById(R.id.tv_status);
        tvRemarks = findViewById(R.id.tv_remarks);
        tv_attachDocument = findViewById(R.id.tv_attachDocument);
        ivAttach = findViewById(R.id.iv_attach_pdf);
        ivFile = findViewById(R.id.iv_file);
        ivfileclose = findViewById(R.id.iv_file1);
        cvMark_resolve = findViewById(R.id.cv_mark_as_read);
        cvsend_reply = findViewById(R.id.cv_send_reply);
        cvLpoAttachment = findViewById(R.id.LpoAttachment);
        cvAttach = findViewById(R.id.cv_attach);
        ivLpoAttachment = findViewById(R.id.iv_img_capture);
        tvSelectfile = findViewById(R.id.tv_attachDocument_new);
        etMessage = findViewById(R.id.et_dcd_search);
        NestedScrollView nestedScrollView = findViewById(R.id.nest_id);
        Handler handler = new Handler();

        progressBar = new ProgressBar(this);
        languageManager=new LanguageManager(this);

    }

    private void getIntentvalues() {
        if (getIntent().hasExtra("cfb_ID")) {


            cfb_id = getIntent().getStringExtra("cfb_ID");
            fedback_type = getIntent().getStringExtra("fedback_type");
            cfb_number = getIntent().getStringExtra("cfb_number");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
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
            case SelectFeedbackHeaderImagesTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    image_list.clear();
//                    imgdisplayadapter.notifyDataSetChanged();
                } else {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.SelectFeedbackHeaderImagesJson, Constants.JSON_ARRAY_RESULT);
                    tvRemarks.setText(res[0][1]);


                    // Clear the list and add new image data
                    image_list.clear();
                    String[] Images = res[0][2].split(",");

                    if (Images.length == 0 || res[0][2].isEmpty()) {
                        rvImagesItem.setVisibility(View.GONE); // Hide RecyclerView if no images
                    } else {
                        rvImagesItem.setVisibility(View.VISIBLE); // Show RecyclerView if images exist

                        for (String imageJob : Images) {
                            FeedbackDataModel model = new FeedbackDataModel();
                            model.setHeaderImage(imageJob.trim()); // Make sure this is the correct setter
                            image_list.add(model);
                        }
                        Log.d("ImageLoad", "Images response: " + res[0][2]);

                        imgdisplayadapter.notifyDataSetChanged();
                    }

                    // Dismiss progress bar after updating images
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                }
            }
            break;


            case SelectFeedbackHeaderdetailTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
//                    statusList.clear();
//                    serviceJobKpiAdapter.notifyDataSetChanged();
                } else {

//                    tvRangeCount.setVisibility(View.VISIBLE);

                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.SelectFeedbackHeaderdetailJson, Constants.JSON_ARRAY_RESULT);
                    tvDate.setText(res[0][0]);
                    tvremarksdate.setText(res[0][0]);
                    tvstatus.setText(res[0][1]);
                    tvMobilenumber.setText(res[0][2]);
                    tvsatff_behavior.setText(res[0][3]);
                    nature_of_feedback = res[0][3];
                    tvName.setText(res[0][4]);
                    tvTitle.setText(res[0][4]);
                    tvitemcode.setText(res[0][6]);
                    if (languageManager.getLang().equals("en")) {
                        tvitemname.setText(res[0][7]);
                        tvitemcat.setText(res[0][8]);
                        tvitemsubcat.setText(res[0][10]);
                        tvitembrand.setText(res[0][9]);
                    } else {
                        tvitemname.setText(res[0][11]);
                        tvitemcat.setText(res[0][12]);
                        tvitemsubcat.setText(res[0][13]);
                        tvitembrand.setText(res[0][14]);
                    }
                    progressBar.dismiss();
                }
            }
            break;
            case SelectFeedbackMessagedetailTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    chat_list.clear();
//                    tvRangeCount.setVisibility(View.VISIBLE);
                    feedbackDetailAdapter.notifyDataSetChanged();
                } else {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.SelectFeedbackMessagedetailJson, Constants.JSON_ARRAY_RESULT);

                    chat_list.clear();


                    for (int i = 0; i < res.length; i++) {

                        FeedbackDataModel model = new FeedbackDataModel();
                        model.setFdm_ID(res[i][0]);
                        model.setFdm_Message(res[i][1]);
                        model.setFdm_Attachments(res[i][2]);
                        if (languageManager.getLang().equals("en")) {
                            model.setUsr_Name(res[i][3]);
                        } else {
                            model.setUsr_Name(res[i][7]);
                        }
                        model.setMsg_createddate(res[i][4]);
                        model.setMsg_type(res[i][5]);
                        model.setMode(res[i][6]);
                        chat_list.add(model);
                    }
                    feedbackDetailAdapter.notifyDataSetChanged();
////                    NestedScrollView nestedScrollView = findViewById(R.id.nest_id);


                }
            }


            break;
        }

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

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
}