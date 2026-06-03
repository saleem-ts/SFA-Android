package com.product.sfa.merchandising.DisputeRequest.DisputeRequestCompleted.DisputeRequestCompletedDetail;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;

import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;

import com.product.sfa.merchandising.DisputeRequest.DisputeRequestCompleted.DisputeRequestCompletedDetailInvoice.DisReqCompleteDetailInvoiceActivity;

import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.listeners.ImageCapturingCallBackListener;

import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.CompletedDisputeReqDetailDataPHP;
import static com.product.sfa.utils.volley.Constants.CompletedDisputeReqDetailDataTag;
import static com.product.sfa.utils.volley.Constants.GetOpenCNRTag;

public class DisputeRequestCompletedDetailActivity extends AppCompact implements ImageCapturingCallBackListener, CustomVolleyRequest.OnCustomVolleyRequestCallBack,
        CustomAlertDialog.OnAlertButtonClickListeners {
    View ablView;
    RelativeLayout rl_back,rlImageAttach;
    TextView tvTitle,tvRange,tvRangeCount,tvimage, tvOutInv,tvReqNumber,tvReqStatus,tvAmountDisplay,tvOtherInfo,tvDisputetype,tvresponsetitle,tvRemarktitle,tvRemark,tvResponceBackend,tvOutstandingInv,tvNodata;
    RecyclerView rvDisputeCompleted;
    CardView cvOutstandingInvo,cvresponce;

//    String RequestID;

    ProgressBar progressBar;
    LinearLayoutManager layoutManager;
    private LogFile logFile;

    String RequestID,RequestNumber,OtherInfo,customer_id,Amount,Remark,Image,Type,ResponseRemark,Status,frompage,CreatedDate;


    private ArrayList<CaptureImageAssetTrackingArrayList> itemList = new ArrayList<>();
    private ArrayList<CaptureImageAssetTrackingArrayList> ImageList = new ArrayList<>();
    private DisReqDetailCompletedImageAdapter disReqDetailCompletedImageAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            setContentView(R.layout.activity_dispute_request_completed_detail);
            getIntentValues();
            cast();
            iniRecyclerview();
            initValuesToViews();
            getItemData();
            listners();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void getIntentValues() {
        if (getIntent().hasExtra("RequestNumber")) {

            RequestNumber = getIntent().getStringExtra("RequestNumber");
            RequestID = getIntent().getStringExtra("RequestID");
            OtherInfo = getIntent().getStringExtra("OtherInfo");
            Remark = getIntent().getStringExtra("Remark");
            Image = getIntent().getStringExtra("Image");
            customer_id = getIntent().getStringExtra("customer_id");
            Amount = getIntent().getStringExtra("Amount");
            Type = getIntent().getStringExtra("Type");
            Status = getIntent().getStringExtra("Status");
            ResponseRemark = getIntent().getStringExtra("ResponseRemark");
            CreatedDate = getIntent().getStringExtra("CreatedDate");
            frompage = getIntent().getStringExtra("frompage");
        }
        else {
            throw new RuntimeException(getResources().getString(R.string.No_ID_has_been_send_via_intent));
        }
    }
    private void initValuesToViews() {
        try {
            tvTitle.setText(getResources().getString(R.string.dispute_request));
            tvReqNumber.setText(RequestNumber);
            tvOtherInfo.setText(OtherInfo);
            tvDisputetype.setText(Type);
            tvRemark.setText(Remark);
            tvAmountDisplay.setText(Amount);
            tvResponceBackend.setText(ResponseRemark);
            tvReqStatus.setText(Status);
            if (Image.equals("") || Image.equals(null)) {
                rlImageAttach.setVisibility(View.GONE);
            } else {
                rlImageAttach.setVisibility(View.VISIBLE);

                loadData();
            }
//        loadData();

            if (Status.equals("A")) {
                tvReqStatus.setText(getResources().getString(R.string.Approved));
                tvReqStatus.setTextColor(Color.parseColor("#58A753"));

            } else if (Status.equals("R")) {
                tvReqStatus.setText(getResources().getString(R.string.rejected));
                tvReqStatus.setTextColor(Color.parseColor("#FF0000"));

            } else if (Status.equals("P")) {
                tvReqStatus.setText("");

            }
            if (ResponseRemark.equals("")) {
                cvresponce.setVisibility(View.GONE);
                tvresponsetitle.setVisibility(View.GONE);
            }

            if (Remark.equals("")) {
                tvRemark.setVisibility(View.GONE);
                tvRemarktitle.setVisibility(View.GONE);

            }
            if (Type.equals("OSI")) {
                tvDisputetype.setText(getResources().getString(R.string.Outstanding_invoice));
            } else if (Type.equals("OTH")) {
                tvDisputetype.setText(getResources().getString(R.string.others));
            }
            if (Type.equals("OTH")) {
                cvOutstandingInvo.setVisibility(View.GONE);
                tvOutInv.setVisibility(View.GONE);

            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }



    }
    private void listners() {
        try {

            rl_back.setOnClickListener(view -> {
                finish();
            });
            cvOutstandingInvo.setOnClickListener(view -> {
                Intent intent = new Intent(DisputeRequestCompletedDetailActivity.this, DisReqCompleteDetailInvoiceActivity.class);
                intent.putExtra("RequestID", RequestID);
                startActivity(intent);
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void loadData() {
        try {

            String[] image = Image.split(",");
            for (String imageJob : image) {
                CaptureImageAssetTrackingArrayList model = new CaptureImageAssetTrackingArrayList();
                model.setImageUrl(imageJob);
                ImageList.add(model);
            }


            disReqDetailCompletedImageAdapter.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void cast() {
        try {
            ablView = findViewById(R.id.abl_DisputeRequest);
            tvTitle = ablView.findViewById(R.id.tv_activity_title);
            rl_back = ablView.findViewById(R.id.rl_back);

            progressBar = new ProgressBar(this);
            tvNodata = findViewById(R.id.tv_action_taken_images_nodata);
            rvDisputeCompleted = findViewById(R.id.rv_competitor);
            tvDisputetype = findViewById(R.id.tv_dispute_showing);
            tvOutstandingInv = findViewById(R.id.tv_sp_compitetor_data);
            tvOutInv = findViewById(R.id.tv_outstanding_invoice);
            tvOtherInfo = findViewById(R.id.tv_info_display);
            tvRemark = findViewById(R.id.tv_remark);
            tvRemarktitle = findViewById(R.id.tv_space);
            cvresponce = findViewById(R.id.cv_response_from_back);
            tvresponsetitle = findViewById(R.id.tv_title_esponse_from_back);
            tvResponceBackend = findViewById(R.id.tv_response_from_back);
            tvAmountDisplay = findViewById(R.id.tv_amount_display);
            tvReqNumber = findViewById(R.id.tv_request_number);
            tvReqStatus = findViewById(R.id.tv_request_status);
            cvOutstandingInvo = findViewById(R.id.cv_outstanding_invoice);
            tvimage = findViewById(R.id.tv_attach_image);
            rlImageAttach = findViewById(R.id.rl_attached_image);
            if (logFile == null)
                logFile = new LogFile(this);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void iniRecyclerview(){
        try {
            layoutManager = new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false);
            rvDisputeCompleted.setLayoutManager(layoutManager);
            disReqDetailCompletedImageAdapter = new DisReqDetailCompletedImageAdapter(ImageList, this);
            rvDisputeCompleted.setAdapter(disReqDetailCompletedImageAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }
    private void getItemData() {

        try {
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
//                progressBar.setCancelable(false);
//                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + CompletedDisputeReqDetailDataPHP)
                        .setKeys(Constants.CompletedDisputeReqDetailDataRequestKeys)
                        .setValues(new String[]{RequestID})
                        .setTag(CompletedDisputeReqDetailDataTag)
                        .setListener(this)
                        .setLogfile(true)
                        .start();
            } else {
                showAlertDialog("", getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok), "", "");
            }
        }
        catch (Exception ex) {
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



    @Override
    public void captureImage() {

    }

    @Override
    public void showImage(int pos) {

    }

    @Override
    public void deleteImage(int pos) {

    }

    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {

    }
    private void setConsumedCount(int count) {
        tvOutstandingInv.setText(count + " "+getResources().getString(R.string.invoices));
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            switch (String.valueOf(tag)) {
                case CompletedDisputeReqDetailDataTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        setConsumedCount(itemList.size());
//                        if (progressBar.isShowing()) {
//                            progressBar.dismiss();
//                        }
                        itemList.clear();

                    } else {
                        try {
                            String[][] res = CustomVolleyRequest.returnResponse(response, Constants.CompletedDisputeReqDetailDataJson, Constants.JSON_ARRAY_RESULT);

                            itemList.clear();

                            for (int i = 0; i < res.length; i++) {

                                CaptureImageAssetTrackingArrayList model = new CaptureImageAssetTrackingArrayList();

                                itemList.add(model);


                            }
                            setConsumedCount(itemList.size());
                        } catch (Exception e) {
                            e.printStackTrace();
                            if (logFile != null) {
                                logFile.generateHeadLineLog(Constants.CompletedDisputeReqDetailDataPHP);
                                logFile.generateKeyValueLog("response", response);
                                logFile.generateKeyValueLog("exception", e.toString());
                            }

                        }

                    }
                }
                break;

            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }


    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == CompletedDisputeReqDetailDataTag) {
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.CompletedDisputeReqDetailDataPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), CompletedDisputeReqDetailDataTag);
        }
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
//    //load image to recyclerView
//    private void recyclerViewLoadData() {
//
//        ArrayList<ImageDataModel> list = ImageTableAdapter.getListOfImage("before", "1");
//        for (int i = 0; i < list.size(); i++) {
//            ByteArrayInputStream imageStream = new ByteArrayInputStream(list.get(i).getImage());
//            Bitmap bitmapImage = BitmapFactory.decodeStream(imageStream);
//            CaptureImageMerchandisingArrayList model = new CaptureImageMerchandisingArrayList();
//            model.setImage(bitmapImage);
//            itemList.add(model);
//        }
//        if (FromPage.equals("customerOperation")) {
//            Bitmap icon = BitmapFactory.decodeResource(getApplicationContext().getResources(),
//                    R.drawable.addimage);
//            CaptureImageMerchandisingArrayList model = new CaptureImageMerchandisingArrayList();
//            model.setImage(icon);
//            itemList.add(model);
//        }
//
//
//        disReqDetailCompletedImageAdapter.notifyDataSetChanged();
//    }

}