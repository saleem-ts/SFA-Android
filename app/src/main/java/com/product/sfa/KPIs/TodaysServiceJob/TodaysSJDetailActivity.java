package com.product.sfa.KPIs.TodaysServiceJob;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.BroadcastReceiver;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.actionhistory.FieldServiceActionHistory.Allservicejob.PreviousInspection.AHServiceJobPreviousInspectionActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.fieldservice.assettracking.assettrackingdetail.CaptureImageAssetTrackingDetailAdapter;
import com.product.sfa.fieldservice.servicejob.itemparts.SalesTransactionDetailServiceJobTableAdapter;
import com.product.sfa.fieldservice.servicejob.itemparts.SalesTransactionHeaderServiceJobTableAdapter;
import com.product.sfa.fieldservice.servicejob.previousinspection.PreviousInspectionActivity;
import com.product.sfa.fieldservice.servicejob.serviceJobKpi.CheckListServiceActivity;
import com.product.sfa.fieldservice.servicejob.servicejobdetail.CustomerRequestImageServiceListener;
import com.product.sfa.fieldservice.servicejob.servicejobdetail.InventoryRequiredActivity;
import com.product.sfa.fieldservice.servicejob.servicejobdetail.PreviousServicesHeaderActivity;
import com.product.sfa.fieldservice.servicejob.servicejobdetail.ServiceJobDetailActivity;
import com.product.sfa.fieldservice.servicejob.servicejobdetail.ServiceJobImageAdapter;
import com.product.sfa.fieldservice.servicejob.servicejobdetail.ServiceRequestDetailAdapter;
import com.product.sfa.fieldservice.servicejob.servicejobdetail.ServiceRequestDetailDataModel;
import com.product.sfa.fieldservice.servicejob.servicejobdetail.ShowImageServiceDialogFragment;
import com.product.sfa.fieldservice.servicejob.servicejobdetail.ToolsRequiredActivity;
import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.RequiredPartsDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ServiceJobTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ServiceJobImageTableAdapter;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerSurveyDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ImageDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetAccessoriesServicesKeys;
import static com.product.sfa.utils.volley.Constants.GetAccessoriesServicesPHP;
import static com.product.sfa.utils.volley.Constants.GetAccessoriesServicesTag;
import static com.product.sfa.utils.volley.Constants.GetJobInventoryServicesKeys;
import static com.product.sfa.utils.volley.Constants.GetJobInventoryServicesPHP;
import static com.product.sfa.utils.volley.Constants.GetJobInventoryServicesTag;
import static com.product.sfa.utils.volley.Constants.GetServiceJobPreviousDetailTag;
import static com.product.sfa.utils.volley.Constants.GetchecklistServicejobKeys;
import static com.product.sfa.utils.volley.Constants.GetchecklistServicejobPhp;
import static com.product.sfa.utils.volley.Constants.GetchecklistServicejobTag;


public class TodaysSJDetailActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomerRequestImageServiceListener {
    RecyclerView rvImagesHeader, rvAttachImages;
    View inventView;
    private ArrayList<ServiceRequestDetailDataModel> service_list = new ArrayList<>();
    private ArrayList<CustomerSurveyDataModel> question_list = new ArrayList<>();
    private ArrayList<CaptureImageAssetTrackingArrayList> imgList = new ArrayList<>();
    private ArrayList<CaptureImageAssetTrackingArrayList> headerImgList = new ArrayList<>();
    private ArrayList<SalesDetailDataModel> required_parts_list = new ArrayList<>();
    private CaptureImageAssetTrackingDetailAdapter captureImageAssetTrackingDetailAdapter;
    private ServiceJobImageAdapter headerImageAdapter;
    private LogFile logFile;
    RelativeLayout rlPrevServiceCompleted;
    BroadcastReceiver broadcastReceiver;
    private ArrayList<ImageDataModel> service_img_list = new ArrayList<>();
    CardView cvPreviousInspection,cvJobchecklist;
    int previous =0,inspection=0,flag=0;

    private ArrayList<ServiceRequestDetailDataModel> service_job_list = new ArrayList<>();
    private ArrayList<ServiceRequestDetailDataModel> tools = new ArrayList<>();
    private ArrayList<ServiceRequestDetailDataModel> inv_list = new ArrayList<>();

    // private List<CaptureImageMerchandisingArrayList> captureImageMerchandisingArrayListList;


    private ServiceRequestDetailAdapter addServiceRequestImageAdapter;
    RelativeLayout rl_back, rlArrowSgoListing, rlRepeatOrder, rlRequiredParts, rlArrow,rlRefresh;
    TextView tvActivityTitle,tvAssetserial, tvServiceRequestNo, tvCreatedDate,tvReqPartsCount, tvAssetLaunch, tvComplaintTitle, tvComment, tvCurrentStatus, tvRepeatOrder, tvUpdate, tvResolve;
    CardView cvDd, cvNtb, cvTemperature, cvConsumedParts, cvRequiredParts,cvToolsReq,cvInventoryReq;

    EditText etNtb, etTemperature,etRemarkAT;
    RecyclerView.LayoutManager layoutManager;
    RecyclerView.LayoutManager layoutManagerImg;
    TextView tvConsumedItemCount,tvNoImage,tvStatusText;
    TextView tvComplaintType,tvExpecteDate,tvserviceinstruct,tvsericeinstruction_label;

    ImageView ivRepeatOrder, ivExpandArrow, iv_planogram,iv_tools,iv_completed,ivCheckList;

    RadioButton rdReplacement, rdRepair, rdUnderWarranty, rdExpired;

    private Spinner spinnerWorkingStatus;
    ArrayList<SpinnerDataModel> spinnerWorkingStatusList;
    SpinnerAdapter SpinnerWorkingStatusAdapter;
    String Shflag,expData,asset, complaint, remark, date, id, imgs,workingStatusId,workingStatusName, customerID, transaction_id, req_ID, asst_id, req_id,assetCode,isPage="",AEflag="",serviceType="",
            warranty="",jobId,jobNumber,remarkAt,remarkService,isApproval="",assetSerialNo,complaint_type,actual_start_time,actual_end_time,service_instruction,schedule_date,asset_name;
    int HeaderID = 0;
    ProgressBar progressBar;
    String currentPhotoPath = "",note;
    private ArrayList<SpinnerDataModel> spReasonList;
    SpinnerAdapter spReasonAdapter;
    Spinner reason;
    String pKey = "0";
    String selectedValue="", selectedValueWaranty="";
    String pKeyApproval = "0";
    int consumedParts=0, requiredParts=0;
    Calendar calendar = Calendar.getInstance();
    SimpleDateFormat dateFormat = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault());
    String todayDate = dateFormat.format(calendar.getTime());
    LanguageManager languageManager;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_todays_sjdetail);
        getIntentValues();
        cast();
        initImageRecyclerView();
        initValuesToViews();
        toolsRequired();
        getInventory();
        getCheckListData();
        listener();

    }

    private void listener() {
        rl_back.setOnClickListener(view -> {

            finish();

        });
        cvToolsReq.setOnClickListener(view -> {
            if(tools.size()>0){
                Intent intent = new Intent(TodaysSJDetailActivity.this, ToolsRequiredActivity.class);
                intent.putExtra("req_id", req_id);
                intent.putExtra("job_id", jobId);
                startActivity(intent);
            }
        });
        cvInventoryReq.setOnClickListener(view -> {
            if(inv_list.size()>0) {
                Intent intent = new Intent(TodaysSJDetailActivity.this, InventoryRequiredActivity.class);
                intent.putExtra("req_id", req_id);
                intent.putExtra("job_id", jobId);
                startActivity(intent);
            }
        });
        rlPrevServiceCompleted.setOnClickListener(v -> {
            if (previous==1){
                Intent intent = new Intent(TodaysSJDetailActivity.this, PreviousServicesHeaderActivity.class);
                intent.putExtra("customer_id",customerID);
                intent.putExtra("asset_type",asset);
                intent.putExtra("asset_id",asst_id);
                intent.putExtra("serial_number",assetSerialNo);
                intent.putExtra("cus_id",customerID);
                startActivity(intent);
            }
            else{
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.no_previous_inspection_data), getResources().getString(R.string.ok), "", "", "");

            }
        });
//        cvPreviousInspection.setOnClickListener(view -> {
//            if (inspection==1){
//                Intent intent = new Intent(TodaysSJDetailActivity.this, PreviousInspectionActivity.class);
//                intent.putExtra("req_id", req_id);
//                startActivity(intent);}
//            else{
//                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.no_previous_inspection_data), getResources().getString(R.string.ok), "", "", "");
//
//            }
//
//        });
        cvPreviousInspection.setOnClickListener(view -> {
            Intent intent = new Intent(TodaysSJDetailActivity.this, AHServiceJobPreviousInspectionActivity.class);
            intent.putExtra("req_id", req_id);
            startActivity(intent);
        });
        cvJobchecklist.setOnClickListener(view -> {
            if(flag==1) {
                Intent intent = new Intent(TodaysSJDetailActivity.this, CheckListServiceActivity.class);
//                    intent.putExtra("req_id", req_id);
                intent.putExtra("job_id", jobId);
                startActivity(intent);
            }
        });
    }
    private void initImageRecyclerView() {
        try {

            layoutManagerImg = new GridLayoutManager(this, 4);
            rvImagesHeader.setLayoutManager(layoutManagerImg);
            rvImagesHeader.setAdapter(headerImageAdapter);
            headerImageAdapter = new ServiceJobImageAdapter(headerImgList, this, imgs);
            rvImagesHeader.setAdapter(headerImageAdapter);
        }
        catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.service_job));
        tvAssetLaunch.setText(asset);
        tvAssetserial.setText(assetSerialNo);
        tvComplaintTitle.setText(complaint);
        tvComplaintType.setText(complaint_type);
        tvComment.setText(remark);
        tvExpecteDate.setText(expData);
        tvServiceRequestNo.setText(id);
        tvCreatedDate.setText(date);

        if (!(imgs.equals("") || imgs == null)) {
            tvNoImage.setVisibility(View.GONE);
            rvImagesHeader.setVisibility(View.VISIBLE);
        } else {
            tvNoImage.setVisibility(View.VISIBLE);
            rvImagesHeader.setVisibility(View.GONE);
        }
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("asset_name")) {
            asset = getIntent().getStringExtra("asset_name");
            asset_name = getIntent().getStringExtra("asset_name");
            complaint = getIntent().getStringExtra("complaint_name");
            remark = getIntent().getStringExtra("remark");
            date = getIntent().getStringExtra("date");
            id = getIntent().getStringExtra("reqNumber");
            imgs = getIntent().getStringExtra("img");
            customerID = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            req_ID = getIntent().getStringExtra("req_id");
            asst_id = getIntent().getStringExtra("asset_id");
            req_id = getIntent().getStringExtra("req_id");
            assetCode = getIntent().getStringExtra("asset_code");
            isPage = getIntent().getStringExtra("isPage");
            jobId = getIntent().getStringExtra("job_id");
            jobNumber = getIntent().getStringExtra("job_number");
            assetSerialNo = getIntent().getStringExtra("asset_serial_no");
            complaint_type = getIntent().getStringExtra("complaint_type");
            actual_start_time = getIntent().getStringExtra("actual_start_time");
            expData = getIntent().getStringExtra("expData");
            service_instruction= getIntent().getStringExtra("service_instruction");
            schedule_date= getIntent().getStringExtra("schedule_date");


            if(isPage.equals("edit")){
                warranty = getIntent().getStringExtra("warranty");
                serviceType = getIntent().getStringExtra("serviceType");
                workingStatusId = getIntent().getStringExtra("workingStatusId");
                workingStatusName = getIntent().getStringExtra("workingStatusName");
                remarkAt = getIntent().getStringExtra("remarkAT");
                remarkService = getIntent().getStringExtra("remark_service");
                isApproval = getIntent().getStringExtra("IsApproval");
            }

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }
    private void cast() {
        try {

            inventView = findViewById(R.id.abl_customer_selection);
            rl_back = inventView.findViewById(R.id.rl_back);
            tvActivityTitle = inventView.findViewById(R.id.tv_activity_title);
            tvsericeinstruction_label=findViewById(R.id.tv_service_instruction);
            tvserviceinstruct=findViewById(R.id.tv_service_instruction_details);
            tvServiceRequestNo = findViewById(R.id.tv_service_request_no);
            tvCreatedDate = findViewById(R.id.tv_created_date);
            // tvAssetLaunch = findViewById(R.id.tv_product_launch_customer_activity);
            tvAssetLaunch = findViewById(R.id.tv_assetname);
            tvComplaintTitle = findViewById(R.id.tv_complaint_title);
            tvExpecteDate = findViewById(R.id.tv_service_request_ExpDetails);
            tvComplaintType = findViewById(R.id.tv_service_job_complaint_type_desc);
            tvComment = findViewById(R.id.tv_comments);
            cvDd = findViewById(R.id.cv_dd);
            rdReplacement = findViewById(R.id.rd_replacement);
            rdRepair = findViewById(R.id.rd_repair);
            cvNtb = findViewById(R.id.cv_ntb);
            etNtb = findViewById(R.id.et_ntb);
            rvImagesHeader = findViewById(R.id.rv_images_header);
            rdUnderWarranty = findViewById(R.id.rd_under_Warranty);
            rdExpired = findViewById(R.id.rd_Expired);
            cvTemperature = findViewById(R.id.cv_temperature);
            etTemperature = findViewById(R.id.et_temperature);
            cvConsumedParts = findViewById(R.id.cv_consumed_parts);
            rlArrowSgoListing = findViewById(R.id.rel_arrow_sgo_listing);
            tvCurrentStatus = findViewById(R.id.tv_current_invoice_status);
            rlRepeatOrder = findViewById(R.id.rl_repeat_order);
            ivRepeatOrder = findViewById(R.id.iv_repeat_orders_order_details);
            tvRepeatOrder = findViewById(R.id.tv_repeat_orders_order_details);
            cvRequiredParts = findViewById(R.id.cv_required_parts);
            rlRequiredParts = findViewById(R.id.rl_required_parts);
            rlArrow = findViewById(R.id.rel_arrow);
            ivExpandArrow = findViewById(R.id.iv_expand_arrow);
            tvUpdate = findViewById(R.id.tv_draft_load_request_details);
            tvResolve = findViewById(R.id.tv_submit_load_request_details);
            tvReqPartsCount = findViewById(R.id.tv_required_parts);
            etRemarkAT = findViewById(R.id.et_remark_take_action);
            tvStatusText = findViewById(R.id.tv_status);
            tvNoImage = findViewById(R.id.tv_no_image);
            tvAssetserial = findViewById(R.id.tv_asset_serial);
            rlRefresh = findViewById(R.id.rl_repeat_order);
            iv_planogram = findViewById(R.id.iv_planogram);
            cvPreviousInspection = findViewById(R.id.cv_view_previous_inspection);
            rlPrevServiceCompleted = findViewById(R.id.rel_previous_service_completed);
            spReasonList = new ArrayList<>();
            reason = findViewById(R.id.sp_working_status);
            tvConsumedItemCount = findViewById(R.id.tv_unassigned_listing);
            if (logFile == null)
                logFile = new LogFile(this);

            spinnerWorkingStatus = findViewById(R.id.sp_working_status);
            spinnerWorkingStatusList = new ArrayList<>();
            progressBar = new ProgressBar(this);
            rvAttachImages = findViewById(R.id.rv_attch_img);
            layoutManager = new GridLayoutManager(this, 4);

            cvToolsReq=findViewById(R.id.cv_tools_req);
            cvInventoryReq=findViewById(R.id.cv_req_inventory);
        cvJobchecklist=findViewById(R.id.cv_job_checklist);

        iv_tools=findViewById(R.id.iv_tools);
            iv_completed=findViewById(R.id.iv_completed);
        ivCheckList = findViewById(R.id.iv_cheklist);

        languageManager = new LanguageManager(this);
        }
        catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
        }
    }
    public void toolsRequired(){
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + GetAccessoriesServicesPHP)
                    .setListener(this)
                    .setKeys(GetAccessoriesServicesKeys)
                    .setValues(new String[]{jobId})
                    .setTag(GetAccessoriesServicesTag)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
        }
    }
    public void getInventory() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + GetJobInventoryServicesPHP)
                    .setListener(this)
                    .setKeys(GetJobInventoryServicesKeys)
                    .setValues(new String[]{jobId})
                    .setTag(GetJobInventoryServicesTag)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
        }
    }
    private void getCheckListData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + GetchecklistServicejobPhp)
                    .setListener(this)
                    .setKeys(GetchecklistServicejobKeys)
                    .setValues(new String[]{jobId})
                    .setTag(GetchecklistServicejobTag)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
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
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            switch (String.valueOf(tag)) {
                case GetAccessoriesServicesTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
                            progressBar.dismiss();
                        }
                    } else {
                        try {
                            if (progressBar.isShowing() && !isFinishing()) {
                                progressBar.dismiss();
                            }

                            String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetAccessoriesServicesJson, Constants.JSON_ARRAY_RESULT);
                            for (int i = 0; i < res.length; i++) {
                                ServiceRequestDetailDataModel model = new ServiceRequestDetailDataModel();
                                model.setToolcode(res[i][2]);
                                if(languageManager.getLang().equals("en"))
                                    model.setToolname(res[i][3]);
                                else
                                    model.setToolname(res[i][6]);
                                model.setToolId(res[i][1]);
                                tools.add(model);
                            }
                            if(tools.size()>0){
                                iv_tools.setVisibility(View.VISIBLE);
                            }
                            progressBar.dismiss();
                        }catch (Exception e) {
                            e.printStackTrace();
                            if (logFile != null) {
                                logFile.generateHeadLineLog(Constants.GetAccessoriesServicesPHP);
                                logFile.generateKeyValueLog("response", response);
                                logFile.generateKeyValueLog("exception", e.toString());
                            }

                        }
                        break;
                    }

                }
                    break;
                case GetJobInventoryServicesTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
                            progressBar.dismiss();
                        }
                    } else {
                        if (progressBar.isShowing()&& !isFinishing()) {
                            progressBar.dismiss();
                        }
                        try {
                            String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetJobInventoryServicesJson, Constants.JSON_ARRAY_RESULT);

                            for (int i = 0; i < res.length; i++) {
                                ServiceRequestDetailDataModel model = new ServiceRequestDetailDataModel();
                                model.setInv_Id(res[i][1]);
                                model.setInv_prdCode(res[i][3]);
                                model.setInv_PrdName(res[i][2]);
                                model.setInv_qty(res[i][6]);
                                model.setInv_Uom(res[i][5]);
                                inv_list.add(model);

                            }
                            if(inv_list.size()>0){
                                iv_completed.setVisibility(View.VISIBLE);
                            }
                            progressBar.dismiss();
                        }catch (Exception e) {
                            e.printStackTrace();
                            if (logFile != null) {
                                logFile.generateHeadLineLog(Constants.GetJobInventoryServicesPHP);
                                logFile.generateKeyValueLog("response", response);
                                logFile.generateKeyValueLog("exception", e.toString());
                            }

                        }
                        break;
                    }

                }
                    break;
                case GetchecklistServicejobTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
                            progressBar.dismiss();
                        }
                    } else {
                        if (progressBar.isShowing()&& !isFinishing()) {
                            progressBar.dismiss();
                        }
                        try {
                            String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetchecklistServicejobJson, Constants.JSON_ARRAY_RESULT);
                            if(res.length>0){
                                ivCheckList.setVisibility(View.VISIBLE);
                                flag=1;
                            }
                            progressBar.dismiss();
                        }catch (Exception e) {
                            e.printStackTrace();
                            if (logFile != null) {
                                logFile.generateHeadLineLog(Constants.GetJobInventoryServicesPHP);
                                logFile.generateKeyValueLog("response", response);
                                logFile.generateKeyValueLog("exception", e.toString());
                            }

                        }
                        break;
                    }

                }


            }
        }
        catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == GetAccessoriesServicesTag) {
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", GetAccessoriesServicesTag,"");
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.GetAccessoriesServicesPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
        }
        if (tag == GetJobInventoryServicesTag) {
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", GetJobInventoryServicesTag,"");
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.GetJobInventoryServicesPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
        }
        if (tag == GetchecklistServicejobTag) {
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", GetchecklistServicejobTag,"");
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.GetchecklistServicejobPhp);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
        }
    }

    @Override
    public void showImageService(int pos) {
        try {
            ShowImageServiceDialogFragment showImageDialogFragment = new ShowImageServiceDialogFragment();
            Bundle bundle = new Bundle();
            CaptureImageAssetTrackingArrayList list = headerImgList.get(pos);
            bundle.putString("image", list.getImageUrl());
            showImageDialogFragment.setArguments(bundle);
            showImageDialogFragment.show(getSupportFragmentManager(), "showImage");
        }
        catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
        }

    }
}