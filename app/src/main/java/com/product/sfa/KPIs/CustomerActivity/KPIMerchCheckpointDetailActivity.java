package com.product.sfa.KPIs.CustomerActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.KPIs.CustomerRequests.KPIReqResImageAdapter;
import com.product.sfa.R;
import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;
import com.squareup.picasso.Picasso;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetKPIMerchCompletedCustomerDetailActivityKeys;
import static com.product.sfa.utils.volley.Constants.GetKPIMerchCompletedCustomerDetailActivityTag;
import static com.product.sfa.utils.volley.Constants.GetKPIMerchOpenCustomerDetailActivityKeys;
import static com.product.sfa.utils.volley.Constants.GetKPIMerchOpenCustomerDetailActivityTag;

public class KPIMerchCheckpointDetailActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack,CustomAlertDialog.OnAlertButtonClickListeners{
    View inventView;
    TextView tvActivityTitle, tvCompleted, tvPending, tvDesc, tvType, tvDueDate, tvTaskName,etRemark;
    ImageView ivPlanogarm;
    RelativeLayout rl_back;
    private KPIReqResImageAdapter imageAdapter;
    private ArrayList<CaptureImageAssetTrackingArrayList> responseimage = new ArrayList<>();
    String  fromPage,  taskId,cad_id;
    RecyclerView rv_imageTaken;
    String ref_image;

    private ArrayList<CaptureImageAssetTrackingArrayList> chkList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_kpimerch_checkpoint_detail);
        getIntentValues();
        cast();
        initRecyclerView();
        initValuesToViews();
        listner();
        if (fromPage.equals("Open")) {
            getOpenCustomerActivityDetails();
        }
        if (fromPage.equals("Completed")) {
            getCompletedCustomerActivityDetails();
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage,getResources().getString(R.string.ok), "", "", "");
        }
    }
    private void getIntentValues() {
        if (getIntent().hasExtra("fromPage")) {
            fromPage = getIntent().getStringExtra("fromPage");
            taskId = getIntent().getStringExtra("taskId");
            ref_image=getIntent().getStringExtra("ref_image");
            cad_id=getIntent().getStringExtra("cad_id");


        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        fromPage = savedInstanceState.getString("fromPage");
        taskId = savedInstanceState.getString("taskId");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("fromPage", fromPage);
        outState.putString("taskId", taskId);
    }
    private void listner() {
        rl_back.setOnClickListener(view -> {
            finish();
        });
    }
    private void initRecyclerView() {
        try{
        LinearLayoutManager linearLayoutManager;
        linearLayoutManager = new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL,
                false);
        rv_imageTaken.setLayoutManager(linearLayoutManager);
        imageAdapter = new KPIReqResImageAdapter(responseimage,this);
        rv_imageTaken.setAdapter(imageAdapter);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage,getResources().getString(R.string.ok), "", "", "");
        }
    }
    private void initValuesToViews(){
        tvActivityTitle.setText(getResources().getString(R.string.check_point_details));
    }

    private void cast() {
        inventView = findViewById(R.id.rl_customer_activity_adapter);
        tvActivityTitle = inventView.findViewById(R.id.tv_activity_title);
        rl_back = inventView.findViewById(R.id.rl_back);
        tvCompleted = findViewById(R.id.tv_completed_customer_activity);
        tvPending = findViewById(R.id.tv_Pending_customer_activity);
        tvDesc = findViewById(R.id.tv_Desc_customer_activity);
        tvType = findViewById(R.id.tv_type_customer_activity);
        tvDueDate = findViewById(R.id.tv_due_date_customer_activity);
        ivPlanogarm = findViewById(R.id.iv_image_planogram);
        etRemark = findViewById(R.id.et_notes_capture);
        tvTaskName = findViewById(R.id.tv_make_space_customer_activity);
        rv_imageTaken = findViewById(R.id.rv_image_customer_activity);
        tvPending = findViewById(R.id.tv_Pending_customer_activity);

    }
    private void getOpenCustomerActivityDetails() {
        try{
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.GetKPIMerchOpenCustomerDetailActivityPHP)
                    .setTag(GetKPIMerchOpenCustomerDetailActivityTag)
                    .setListener(this)
                    .setKeys(GetKPIMerchOpenCustomerDetailActivityKeys)
                    .setValues(new String[]{taskId})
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
            showAlertDialog(getResources().getString(R.string.alert), fullMessage,getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void getCompletedCustomerActivityDetails() {
        try{
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.GetKPIMerchCompletedCustomerDetailActivityPHP)
                    .setTag(GetKPIMerchCompletedCustomerDetailActivityTag)
                    .setListener(this)
                    .setKeys(GetKPIMerchCompletedCustomerDetailActivityKeys)
                    .setValues(new String[]{taskId})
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
            showAlertDialog(getResources().getString(R.string.alert), fullMessage,getResources().getString(R.string.ok), "", "", "");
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
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
       try{
        switch (String.valueOf(tag)) {
            case GetKPIMerchOpenCustomerDetailActivityTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                } else {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetKPIMerchOpenCustomerDetailActivityJson, Constants.JSON_ARRAY_RESULT);

                    for (int i = 0; i < res.length; i++) {
                      if(res[i][0].equals(cad_id)) {
                            tvDesc.setText(res[i][3]);
                            tvTaskName.setText(res[i][2]);
                            tvType.setText(res[i][4]);
                            tvDueDate.setText(res[i][5]);
                            etRemark.setText(res[i][8]);

                            Picasso.get().load(ref_image).into(ivPlanogarm);
                            if (!(res[0][7].equals(""))) {
                                responseimage.clear();
                                if (res.length > 0) {
                                    String[] imageUrlJob = res[0][7].split(",");
                                    for (String imageJob : imageUrlJob) {
                                        CaptureImageAssetTrackingArrayList model = new CaptureImageAssetTrackingArrayList();
                                        model.setImageUrl(imageJob.trim());
                                        responseimage.add(model);
                                    }
                                    imageAdapter.notifyDataSetChanged();
                                }
                            }

                        }

                    }
                }
            }
            break;
            case GetKPIMerchCompletedCustomerDetailActivityTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {

                } else {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetKPIMerchCompletedCustomerDetailActivityJson, Constants.JSON_ARRAY_RESULT);


                    for (int i = 0; i < res.length; i++) {
                       if(res[i][0].equals(cad_id)) {

                            tvDesc.setText(res[i][3]);
                            tvTaskName.setText(res[i][2]);
                            tvType.setText(res[i][4]);
                            tvDueDate.setText(res[i][5]);
                            etRemark.setText(res[i][8]);
                            tvCompleted.setVisibility(View.VISIBLE);
                            Picasso.get().load(ref_image).into(ivPlanogarm);
                            if (!(res[0][7].equals(""))) {
                                responseimage.clear();
                                if (res.length > 0) {
                                    String[] imageUrlJob = res[0][7].split(",");
                                    for (String imageJob : imageUrlJob) {
                                        CaptureImageAssetTrackingArrayList model = new CaptureImageAssetTrackingArrayList();
                                        model.setImageUrl(imageJob.trim());
                                        responseimage.add(model);
                                    }
                                    imageAdapter.notifyDataSetChanged();
                                }
                            }

                        }
                    }
                }
            }
            break;

        }
       } catch (Exception ex) {
           ex.printStackTrace();
           StackTraceElement element = ex.getStackTrace()[0];
           String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
           String fullMessage = String.valueOf(ex) + "\n" + location;
           showAlertDialog(getResources().getString(R.string.alert), fullMessage,getResources().getString(R.string.ok), "", "", "");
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