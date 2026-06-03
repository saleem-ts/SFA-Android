
package com.product.sfa.fieldservice.servicejob.servicejobdetail;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetAccessoriesServicesKeys;
import static com.product.sfa.utils.volley.Constants.GetAccessoriesServicesPHP;
import static com.product.sfa.utils.volley.Constants.GetAccessoriesServicesTag;
import static com.product.sfa.utils.volley.Constants.GetJobInventoryServicesKeys;
import static com.product.sfa.utils.volley.Constants.GetJobInventoryServicesPHP;
import static com.product.sfa.utils.volley.Constants.GetJobInventoryServicesTag;
import static com.product.sfa.utils.volley.Constants.GetServiceApprovalDetailStatusPHP;
import static com.product.sfa.utils.volley.Constants.GetServiceApprovalDetailStatusTag;
import static com.product.sfa.utils.volley.Constants.GetServiceApprovalStatusTag;
import static com.product.sfa.utils.volley.Constants.GetServiceJobPreviousDetailKeys;
import static com.product.sfa.utils.volley.Constants.GetServiceJobPreviousDetailPHP;
import static com.product.sfa.utils.volley.Constants.GetServiceJobPreviousDetailTag;
import static com.product.sfa.utils.volley.Constants.GetServiceRequestsResolvedKeys;
import static com.product.sfa.utils.volley.Constants.GetServiceRequestsResolvedPHP;
import static com.product.sfa.utils.volley.Constants.GetServiceRequestsResolvedTag;
import static com.product.sfa.utils.volley.Constants.GetchecklistServicejobKeys;
import static com.product.sfa.utils.volley.Constants.GetchecklistServicejobPhp;
import static com.product.sfa.utils.volley.Constants.GetchecklistServicejobTag;
import static com.product.sfa.utils.volley.Constants.InsServiceJobKeys;
import static com.product.sfa.utils.volley.Constants.InsServiceJobPHP;
import static com.product.sfa.utils.volley.Constants.InsServiceJobTag;
import static com.product.sfa.utils.volley.Constants.InsServiceRequestTag;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.content.FileProvider;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.Manifest;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.BroadcastReceiver;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.provider.Settings;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.karumi.dexter.Dexter;
import com.karumi.dexter.MultiplePermissionsReport;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.multi.MultiplePermissionsListener;
import com.product.sfa.BuildConfig;
import com.product.sfa.R;
import com.product.sfa.ServiceJobSummaryListener;
import com.product.sfa.customer.customeroperation.salesjob.ApprovalStatusList;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartReasonFragment.ReasonModel;
import com.product.sfa.fieldservice.assettracking.assettrackingdetail.CaptureImageAssetTrackingDetailAdapter;
import com.product.sfa.fieldservice.servicejob.InvoiceServiceChargeTableAdapter;
import com.product.sfa.fieldservice.servicejob.InvoiceSummaryServiceJobActivity;
import com.product.sfa.fieldservice.servicejob.ServiceJobHeaderActivity;
import com.product.sfa.fieldservice.servicejob.ServiceJobSummaryCommentDialogFragment;

import com.product.sfa.fieldservice.servicejob.itemparts.ApprovalStatusServiceJobTableAdapter;
import com.product.sfa.fieldservice.servicejob.itemparts.SalesTransactionDetailServiceJobTableAdapter;
import com.product.sfa.fieldservice.servicejob.itemparts.SalesTransactionHeaderServiceJobTableAdapter;
import com.product.sfa.fieldservice.servicejob.itemparts.ServiceJobItemPartsActivity;
import com.product.sfa.fieldservice.servicejob.previousinspection.PreviousInspectionActivity;
import com.product.sfa.fieldservice.servicejob.requiredparts.RequiredPartsActivity;

import com.product.sfa.fieldservice.servicejob.serviceJobKpi.CheckListServiceActivity;
import com.product.sfa.fieldservice.servicejob.servicecharge.ServiceChargeAddActivity;
import com.product.sfa.fieldservice.servicejob.servicecharge.ServiceChargeArrayList;
import com.product.sfa.fieldservice.servicejob.servicecharge.ServiceChargeTempTableAdapter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandising.coolertracking.CaptureImageArrayList;
import com.product.sfa.merchandising.coolertracking.CheckBoxArrayList;
import com.product.sfa.merchandising.coolertracking.RadioButtonArrayList;
import com.product.sfa.merchandising.coolertracking.SpinnerArrayList;
import com.product.sfa.merchandising.helper.ShowImageDialogFragment;
import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;
import com.product.sfa.merchandisingothers.customerrequest.CustomerRequestImageListener;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;

import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderServiceJobTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LocationTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewRequiredPartsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.RequiredPartsDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ServiceJobHeaderNewTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ServiceJobHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ServiceJobImageNewTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ServiceJobTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ServiceJobDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ServiceJobImageTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CaptureImageSurveyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CustomerSurveyDetailsTableAdapter;

import com.product.sfa.utils.sqlite.model.LocationDBModel;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerSurveyDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerSurveyDetailsDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ImageDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class ServiceJobDetailActivity extends AppCompact implements ServiceJobSummaryListener,CustomAlertDialog.OnAlertButtonClickListeners,CustomerRequestImageServiceListener, ActionTypeListener, CustomVolleyRequest.OnCustomVolleyRequestCallBack , CustomerRequestImageListener {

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
    RelativeLayout rlPrevServiceCompleted,rlServiceChargeDetail,rlServiceRefresh;
    BroadcastReceiver broadcastReceiver;
    private ArrayList<ImageDataModel> service_img_list = new ArrayList<>();
    CardView cvPreviousInspection;
    int previous =0,inspection=0,flag=0;

    private ArrayList<ServiceRequestDetailDataModel> service_job_list = new ArrayList<>();
    private ArrayList<ServiceRequestDetailDataModel> tools = new ArrayList<>();
    private ArrayList<ServiceRequestDetailDataModel> inv_list = new ArrayList<>();

    // private List<CaptureImageMerchandisingArrayList> captureImageMerchandisingArrayListList;


    private ServiceRequestDetailAdapter addServiceRequestImageAdapter;
    RelativeLayout rl_back, rlArrowSgoListing, rlRepeatOrder, rlRequiredParts, rlArrow,rlRefresh;
    TextView tvActivityTitle,tvAssetserial, tvServiceRequestNo, tvCreatedDate,tvReqPartsCount, tvAssetLaunch, tvComplaintTitle, tvComment, tvCurrentStatus, tvRepeatOrder, tvUpdate, tvResolve;
    CardView cvDd, cvNtb, cvTemperature, cvConsumedParts, cvRequiredParts,cvToolsReq,cvInventoryReq,cvJobchecklist;

    EditText etNtb, etTemperature,etRemarkAT;
    RecyclerView.LayoutManager layoutManager;
    RecyclerView.LayoutManager layoutManagerImg;
    TextView tvConsumedItemCount,tvNoImage,tvStatusText,tvCurrentStatusServiceCharge,tvServiceStatusTxt;
    TextView tvComplaintType,tvExpecteDate,tvserviceinstruct,tvsericeinstruction_label,tvServiceCount;

    ImageView ivRepeatOrder, ivCheckList,ivExpandArrow, iv_planogram,iv_tools,iv_completed;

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
    String pKeyApproval = "0",pKeyApprovalService="0";
    int consumedParts=0, requiredParts=0;
    Calendar calendar = Calendar.getInstance();
    SimpleDateFormat dateFormat = new SimpleDateFormat("dd MMM yyyy", Locale.getDefault());
    String todayDate = dateFormat.format(calendar.getTime());
    LanguageManager languageManager;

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

    private void setSpinnerReason() {
        try {

            spReasonList.clear();
            spReasonList = new ArrayList<>();
            ArrayList<ReasonModel> location = ReasonTableAdapter.getAllReason("FS");
            if (isPage.equals("edit")) {
                SpinnerDataModel dataModel = new SpinnerDataModel();
                dataModel.setId(workingStatusId);
                dataModel.setName(workingStatusName);
                spReasonList.add(dataModel);
            } else {
                SpinnerDataModel dataModel = new SpinnerDataModel();
                dataModel.setId("0");
                dataModel.setName(getResources().getString(R.string.working_status));
                spReasonList.add(dataModel);
            }
            for (int i = 0; i < location.size(); i++) {
                SpinnerDataModel data = new SpinnerDataModel();
                data.setId(location.get(i).getId());
                if(languageManager.getLang().equals("en"))
                    data.setName(location.get(i).getReason());
                else
                    data.setName(location.get(i).getArabicReason());
                spReasonList.add(data);
            }

            spReasonAdapter = new com.product.sfa.utils.spinner.SpinnerAdapter(ServiceJobDetailActivity.this, spReasonList);
            reason.setAdapter(spReasonAdapter);
        }
        catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
        }

    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            setContentView(R.layout.activity_service_job_detail);
            SalesTransactionHeaderServiceJobTableAdapter.init(this);
            SalesTransactionDetailServiceJobTableAdapter.init(this);
            RequiredPartsDetailTableAdapter.init(this);
            ServiceJobTableAdapter.init(this);
            ServiceJobImageTableAdapter.init(this);
            ServiceJobDetailTableAdapter.init(this);
            ServiceJobHeaderNewTableAdapter.init(this);
            ServiceJobImageNewTableAdapter.init(this);
            NewRequiredPartsTableAdapter.init(this);
            ReasonTableAdapter.init(this);
            CaptureImageSurveyTableAdapter.init(this);
            CustomerSurveyDetailsTableAdapter.init(this);
            CustomerVisitStatusTableAdapter.init(this);
            LocationTableAdapter.init(this);
            ReasonTableAdapter.init(this);
            ServiceChargeTempTableAdapter.init(this);
            InvoiceHeaderServiceJobTableAdapter.init(this);
            InvoiceServiceChargeTableAdapter.init(this);

            //SalesTransactionDetailTableAdapter.init(this);
            getIntentValues();
            cast();
            initImageRecyclerView();
            initValuesToViews();

            loadHeaderImage();
            loadData();
            getSurveyUpdateData();
            getItemData();
            getDetailData();
            toolsRequired();
            getInventory();
            getCheckListData();
            //initItemsRecylerView();


//            if (ServiceJobTableAdapter.IsSurveyData(transaction_id,customerID,req_id)) {
//                AEflag = "edit";
//                HeaderID = ServiceJobTableAdapter.getSurveyHeaderID(transaction_id,req_id,customerID);
//            } else {
//                AEflag = "add";
//            }
//
//            loadData();
//            getSurveyUpdateData();


            listners();
            //setSpinnerCat();
            setSpinnerReason();
        }
        catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
        }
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

    private void getApprovalStatus() {
        try {
            SimpleDateFormat dateFormat = new SimpleDateFormat("ddMMyyyy_hhmmss_SSS", Locale.US);
            Calendar toCalendar = Calendar.getInstance();
            String date = dateFormat.format(toCalendar.getTime());
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.GetServiceApprovalStatusPHP)
                        .setKeys(Constants.GetServiceApprovalStatusKeys)
                        .setValues(new String[]{req_id, LoginSharedPref.getUsrId(), customerID, StartEndDayProcessSharedPref.getUdpId(), jobId})
                        .setTag(GetServiceApprovalStatusTag)
                        .setListener(this)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok), "", "", "");
            }
        }
        catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        try {
            consumedParts=0;
            requiredParts=0;
//        IntentFilter filter = new IntentFilter("take_action");
//        registerReceiver(00, filter);

            if (ServiceJobTableAdapter.IsSurveyData(transaction_id, customerID, req_id)) {
                AEflag = "edit";
                HeaderID = ServiceJobTableAdapter.getSurveyHeaderID(transaction_id, req_id, customerID);
            } else {
                AEflag = "add";
            }


            pKey = SalesTransactionHeaderServiceJobTableAdapter.getSingleIdServiceJob(transaction_id, customerID);
            int countService = ServiceChargeTempTableAdapter.getRowCount();
            String isApprovalCalled="N";
            if ((Integer.parseInt(pKey) > 0)) {
                int count = SalesTransactionDetailServiceJobTableAdapter.getRowCount();
                consumedParts = count;
                tvConsumedItemCount.setText(count + " "+getResources().getString(R.string.items_selected));

                if (isPage.equals("edit")) {
                    if(!isApproval.equals("")) {
                        getApprovalStatus();
                        isApprovalCalled="Y";
                    }
                    else {
                        isApprovalCalled="N";
                    }
                }
                else {
                    isApprovalCalled="N";
                }

            } else {
                tvConsumedItemCount.setText("0 "+ getResources().getString(R.string.items_selected));
                isApprovalCalled="N";
            }

            pKeyApproval = SalesTransactionHeaderServiceJobTableAdapter.getSingleIdServiceJobApproval(transaction_id, "Y");
            pKeyApprovalService = ServiceChargeTempTableAdapter.getSingleIdServiceApproval(transaction_id, "Y");
            if (Integer.parseInt(pKeyApproval) > 0 || Integer.parseInt(pKeyApprovalService)>0) {
                tvUpdate.setEnabled(false);
                tvUpdate.setAlpha(0.5f);
                tvResolve.setEnabled(false);
                tvResolve.setAlpha(0.5f);
                getApprovalStatus();
                isApprovalCalled="Y";
            } else {
                tvUpdate.setEnabled(true);
                tvUpdate.setAlpha(1.0f);
                tvResolve.setEnabled(true);
                tvResolve.setAlpha(1.0f);
                if(Integer.parseInt(pKeyApproval) > 0) {
                    if (tvCurrentStatus.getText().toString().contains("Pending") || tvCurrentStatus.getText().toString().contains("Rejected")) {
                        tvCurrentStatus.setText("");
                    }
                }
                else if(Integer.parseInt(pKeyApprovalService) > 0) {
                    if (tvCurrentStatusServiceCharge.getText().toString().contains("Pending") || tvCurrentStatusServiceCharge.getText().toString().contains("Rejected")) {
                        tvCurrentStatusServiceCharge.setText("");
                    }
                }

                isApprovalCalled="N";

            }


            if(countService>0){
                tvServiceCount.setText(countService + " "+getResources().getString(R.string.charges_selected));
                if (isPage.equals("edit")) {
                    if(!isApproval.equals("")) {
                        if(isApprovalCalled.equals("N")) {
                            getApprovalStatus();
                        }
                    }
                }
            }
            else {
                tvServiceCount.setText("0 "+ getResources().getString(R.string.charges_selected));
            }
            if (tvCurrentStatus.getText().toString().contains("Action") || tvCurrentStatusServiceCharge.getText().toString().contains("Action")){
                getApprovalStatusData();
            }
            String pKeyReqParts = RequiredPartsDetailTableAdapter.getSingleIdServiceJob(transaction_id);
            if (Integer.parseInt(pKeyReqParts) > 0) {
                int countReq = RequiredPartsDetailTableAdapter.getRowCount();
                 requiredParts = countReq;
                tvReqPartsCount.setText(countReq + " "+getResources().getString(R.string.items_selected));
            } else {
                tvReqPartsCount.setText("0 "+ getResources().getString(R.string.items_selected));
            }
            int countNew = SalesTransactionDetailServiceJobTableAdapter.getRowCountWithDiscount();
            if (countNew <= 0) {
                tvCurrentStatus.setText("");
            }
            if(countService<=0){
                tvCurrentStatusServiceCharge.setText("");
            }
            if(tvCurrentStatus.getText().toString().equals("")){
                tvStatusText.setVisibility(View.GONE);
                rlRefresh.setVisibility(View.GONE);
            }
            else {
                tvStatusText.setVisibility(View.VISIBLE);
                rlRefresh.setVisibility(View.VISIBLE);
            }
            if(tvCurrentStatusServiceCharge.getText().toString().equals("")){
                tvServiceStatusTxt.setVisibility(View.GONE);
                rlServiceRefresh.setVisibility(View.GONE);
            }
            else {
                tvServiceStatusTxt.setVisibility(View.VISIBLE);
                rlServiceRefresh.setVisibility(View.VISIBLE);
            }

        }
        catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
        }



    }

    @Override
    protected void onPause() {
        super.onPause();
       // unregisterReceiver(broadcastReceiver);
    }

    private void loadData() {
       try {
            clearListFromAdapter();
            ArrayList<ImageDataModel> list = ServiceJobImageTableAdapter.getListOfImage(customerID, transaction_id, req_id);
            for (int i = 0; i < list.size(); i++) {
                ByteArrayInputStream imageStream = new ByteArrayInputStream(list.get(i).getImage());
                Bitmap bitmapImage = BitmapFactory.decodeStream(imageStream);
                CaptureImageAssetTrackingArrayList model = new CaptureImageAssetTrackingArrayList();
                model.setImage(bitmapImage);
                imgList.add(model);
            }
            Bitmap icon = BitmapFactory.decodeResource(getApplicationContext().getResources(),
                    R.drawable.addimage);
            CaptureImageAssetTrackingArrayList model = new CaptureImageAssetTrackingArrayList();
            model.setImage(icon);
            imgList.add(model);

            captureImageAssetTrackingDetailAdapter.notifyDataSetChanged();
        }
        catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
        }
    }
    private void loadHeaderImage() {
        try {
            clearListHeaderFromAdapter();
            if (!(imgs.equals("") || imgs == null)) {
                String[] imageUrlArray = imgs.split(",");
                for (int i = 0; i < imageUrlArray.length; i++) {
                    CaptureImageAssetTrackingArrayList model = new CaptureImageAssetTrackingArrayList();
                    model.setImageUrl(imageUrlArray[i]);
                    headerImgList.add(model);
                }
                headerImageAdapter.notifyDataSetChanged();
            }
        }
        catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
        }
    }
    private void clearListFromAdapter() {
        if (captureImageAssetTrackingDetailAdapter != null) {
            imgList.clear();
            captureImageAssetTrackingDetailAdapter.notifyDataSetChanged();
        }
    }
    private void clearListHeaderFromAdapter() {
        if (headerImageAdapter != null) {
            headerImgList.clear();
            headerImageAdapter.notifyDataSetChanged();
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
            ivCheckList = findViewById(R.id.iv_cheklist);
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
            rlServiceChargeDetail = findViewById(R.id.rel_service_count_new);
            spReasonList = new ArrayList<>();
            reason = findViewById(R.id.sp_working_status);
            tvConsumedItemCount = findViewById(R.id.tv_unassigned_listing);
            tvServiceStatusTxt = findViewById(R.id.tv_status_service);
            tvCurrentStatusServiceCharge = findViewById(R.id.tv_current_service_status);
            rlServiceRefresh = findViewById(R.id.rl_service_refresh);
            tvServiceCount = findViewById(R.id.tv_service_count);
            if (logFile == null)
                logFile = new LogFile(this);

            spinnerWorkingStatus = findViewById(R.id.sp_working_status);
            spinnerWorkingStatusList = new ArrayList<>();
            progressBar = new ProgressBar(this);
            rvAttachImages = findViewById(R.id.rv_attch_img);
            // rvImages = findViewById(R.id.rv_images);
            layoutManager = new GridLayoutManager(this, 4);
            ///layoutManagerImg = new GridLayoutManager(this, 4);
            rvAttachImages.setLayoutManager(layoutManager);
            //  rvImages.setLayoutManager(layoutManagerImg);
            rvAttachImages.setAdapter(captureImageAssetTrackingDetailAdapter);
            //  rvImages.setAdapter(captureImageAssetTrackingDetailAdapter);
            captureImageAssetTrackingDetailAdapter = new CaptureImageAssetTrackingDetailAdapter(imgList, this, imgs);
            rvAttachImages.setAdapter(captureImageAssetTrackingDetailAdapter);
//        rvImages.setAdapter(captureImageAssetTrackingDetailAdapter);
            cvToolsReq=findViewById(R.id.cv_tools_req);
            cvInventoryReq=findViewById(R.id.cv_req_inventory);
            cvJobchecklist=findViewById(R.id.cv_job_checklist);
            iv_tools=findViewById(R.id.iv_tools);
            iv_completed=findViewById(R.id.iv_completed);
            languageManager = new LanguageManager(this);
        }
        catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
        }


    }

    private void getSurveyUpdateData() {
        try {
            service_list.clear();
            service_list.addAll(ServiceJobDetailTableAdapter.getSurveyQuestions(customerID, asst_id));
            for (int i = 0; i < service_list.size(); i++) {
                switch (service_list.get(i).getTypeID()) {
                    case "TB":
                    case "NTB":
                    case "D":
                    case "MTB": {
                        if (AEflag.equals("edit")) {
                            ArrayList<CustomerSurveyDetailsDataModel> ansModel = new ArrayList<>();
                            ansModel.addAll(ServiceJobDetailTableAdapter.getSurveyDetailsData(transaction_id, service_list.get(i).getQsm_ID(), asst_id));
                            if (ansModel.size() > 0) {
                                service_list.get(i).setStrText(ansModel.get(0).getAnswervalue());
                                service_list.get(i).setStrComment(ansModel.get(0).getRemark());
                            }
                        }
                    }
                    break;
                    case "CB": {
                        ArrayList<ServiceRequestDetailDataModel> list = new ArrayList<>();
                        list.addAll(ServiceJobDetailTableAdapter.getSurveyAnswer(service_list.get(i).getQsm_ID(), asst_id, customerID));
                        ArrayList<CheckBoxArrayList> checkBoxArrayLists = new ArrayList<>();
                        List<String> elementList = new ArrayList<String>();
                        if (AEflag.equals("edit")) {
                            String csv = ServiceJobDetailTableAdapter.getSurveyDetailsData(transaction_id,
                                    service_list.get(i).getQsm_ID(), asst_id).get(0).getAnswer_ID();
                            elementList = Arrays.asList(csv.split(","));
                        }
//
                        for (int j = 0; j < list.size(); j++) {
                            CheckBoxArrayList model = new CheckBoxArrayList();
                            model.setId(list.get(j).getaID());
                            model.setName(list.get(j).getAnswer());
                            model.setName(list.get(j).getAnswer_Arabic());
                            model.setSelect(false);
                            if (AEflag.equals("edit")) {
                                if (elementList.contains(list.get(j).getaID())) {
                                    model.setSelect(true);
                                } else {
                                    model.setSelect(false);
                                }
                            } else {
                                model.setSelect(false);
                            }
                            checkBoxArrayLists.add(model);

                        }
                        service_list.get(i).setCheckBoxArrayLists(checkBoxArrayLists);


                        if (AEflag.equals("edit")) {
                            service_list.get(i).setStrComment(ServiceJobDetailTableAdapter.getSurveyDetailsData(transaction_id, service_list.get(i).getQsm_ID(), asst_id)
                                    .get(0).getRemark());
                        }


                    }
                    break;
                    case "RB": {
                        ArrayList<ServiceRequestDetailDataModel> list = new ArrayList<>();
                        list.addAll(ServiceJobDetailTableAdapter.getSurveyAnswer(service_list.get(i).getQsm_ID(), asst_id, customerID));
                        ArrayList<RadioButtonArrayList> radioButtonArrayLists = new ArrayList<>();
                        for (int j = 0; j < list.size(); j++) {
                            RadioButtonArrayList model = new RadioButtonArrayList();
                            model.setId(list.get(j).getaID());
                            model.setName(list.get(j).getAnswer());
                            if (AEflag.equals("edit")) {
                                if (list.get(j).getaID().equals(ServiceJobDetailTableAdapter.getSurveyDetailsData(transaction_id, service_list.get(i).getQsm_ID(), asst_id)
                                        .get(0).getAnswer_ID())) {
                                    model.setSelect(true);
                                } else {
                                    model.setSelect(false);
                                }
                            } else {
                                model.setSelect(false);
                            }

                            radioButtonArrayLists.add(model);


                        }
                        service_list.get(i).setRadioButtonArrayLists(radioButtonArrayLists);
                        service_list.get(i).setStrComment(ServiceJobDetailTableAdapter.getSurveyDetailsData(transaction_id, service_list.get(i).getQsm_ID(), asst_id)
                                .get(0).getRemark());


                    }
                    break;

                    case "I": {
                        ArrayList<CaptureImageArrayList> captureImageArrayLists = new ArrayList<>();
                        Bitmap icon = BitmapFactory.decodeResource(getApplication().getResources(),
                                R.drawable.addimage);
                        CaptureImageArrayList cmodel = new CaptureImageArrayList();
                        cmodel.setImage(icon);
                        captureImageArrayLists.add(cmodel);
                        if (AEflag.equals("edit")) {
                            //CaptureImageSurveyTableAdapter.getImgData(transaction_id,  customerSurveyList.get(i).getQsm_ID());
                            for (int j = 0; j < CaptureImageSurveyTableAdapter.getImgData(transaction_id,
                                    service_list.get(i).getQsm_ID(), asst_id).size(); j++) {
                                Bitmap bm = BitmapFactory.decodeByteArray(CaptureImageSurveyTableAdapter.getImgData(transaction_id,
                                        service_list.get(i).getQsm_ID(), asst_id).get(j).getImage(), 0, CaptureImageSurveyTableAdapter.getImgData(transaction_id,
                                        service_list.get(i).getQsm_ID(), asst_id).get(j).getImage().length);

                                CaptureImageArrayList cmodeldata = new CaptureImageArrayList();
                                cmodeldata.setImage(bm);
                                captureImageArrayLists.add(cmodeldata);


                            }
                        }
                        service_list.get(i).setCaptureImageArrayLists(captureImageArrayLists);
                        if (AEflag.equals("edit")) {
                            service_list.get(i).setStrComment(CustomerSurveyDetailsTableAdapter.getSurveyDetailsData(transaction_id, service_list.get(i).getQsm_ID(), asst_id)
                                    .get(0).getRemark());
                        }


                    }
                    break;

                    case "DD": {
                        ArrayList<ServiceRequestDetailDataModel> list = new ArrayList<>();
                        list.addAll(ServiceJobDetailTableAdapter.getSurveyAnswer(service_list.get(i).getQsm_ID(), asst_id, customerID));
                        ArrayList<SpinnerArrayList> spinnerArrayLists = new ArrayList<>();
                        for (int j = -1; j < list.size(); j++) {
                            SpinnerArrayList model = new SpinnerArrayList();
                            if (j == -1) {
                                model.setId("0");
                                model.setName(getString(R.string.Select));
                                if (AEflag.equals("edit")) {
                                    if (ServiceJobDetailTableAdapter.getSurveyDetailsData(transaction_id, service_list.get(i).getQsm_ID(), asst_id)
                                            .get(0).getAnswer_ID().length() == 0) {
                                        model.setSelected(true);
                                    } else {
                                        model.setSelected(false);
                                    }
                                } else {
                                    model.setSelected(true);
                                }


                            } else {
                                model.setId(list.get(j).getaID());
                                model.setName(list.get(j).getAnswer());
                                if (AEflag.equals("edit")) {
                                    if (list.get(j).getaID().equals(ServiceJobDetailTableAdapter.getSurveyDetailsData(transaction_id, service_list.get(i).getQsm_ID(), asst_id)
                                            .get(0).getAnswer_ID())) {
                                        model.setSelected(true);
                                    } else {
                                        model.setSelected(false);
                                    }
                                } else {
                                    model.setSelected(false);
                                }


                            }
                            spinnerArrayLists.add(model);
                        }
                        service_list.get(i).setSpinnerArrayLists(spinnerArrayLists);
                        service_list.get(i).setStrComment(ServiceJobDetailTableAdapter.getSurveyDetailsData(transaction_id, service_list.get(i).getQsm_ID(), asst_id)
                                .get(0).getRemark());

                    }
                    break;
                    default:
                        break;


                }
            }
        }
        catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
        }

    }


    public Boolean validating() {

        for (int i = 0; i < service_list.size(); i++) {

            switch (service_list.get(i).getTypeID()) {
                case "TB":
                case "NTB":
                case "D":
                case "MTB":
                    if (service_list.get(i).getMandQuestion().equals("Y") && service_list.get(i).getStrText() == null) {

                        showAlertDialog(getString(R.string.alert), getString(R.string.Please_Enter_Value_in) + " " + service_list.get(i).getQuestion(), getString(R.string.ok), "", "alert", "");


                        return false;

                    } else {
                        if (service_list.get(i).getStrText().length() == 0) {

                            showAlertDialog(getString(R.string.alert), getString(R.string.Please_Enter_Value_in) + " " + service_list.get(i).getQuestion(), getString(R.string.ok), "", "alert", "");

                            return false;

                        }
                        //return true;
                    }
                    break;
                case "CB":
                    if (service_list.get(i).getMandQuestion().equals("Y") && GetAnswerValueCB(service_list.get(i).getCheckBoxArrayLists()).length() == 0) {

                        showAlertDialog(getString(R.string.alert), getString(R.string.Please_Enter_Value_in) + " " + service_list.get(i).getQuestion(), getString(R.string.ok), "", "alert", "");

                        return false;
                    } else {
                        //return true;
                    }
                    break;
                case "RB":
                    if (service_list.get(i).getMandQuestion().equals("Y") && GetAnswerValueRB(service_list.get(i).getRadioButtonArrayLists()).length() == 0) {

                        showAlertDialog(getString(R.string.alert), getString(R.string.Please_Enter_Value_in) + " " + service_list.get(i).getQuestion(), getString(R.string.ok), "", "alert", "");

                        return false;
                    } else {
                        //return true;
                    }
                    break;

                case "I":
                    if (service_list.get(i).getMandQuestion().equals("Y") && service_list.get(i).getCaptureImageArrayLists().size() <= 1) {

                        showAlertDialog(getString(R.string.alert), getString(R.string.Please_Select_Image_in) + " " + service_list.get(i).getQuestion(), getString(R.string.ok), "", "alert", "");


                        return false;
                    } else {
                        //return true;
                    }
                    break;
                case "DD":
                    if (service_list.get(i).getMandQuestion().equals("Y") && GetAnswerValueDD(service_list.get(i).getSpinnerArrayLists()).length() == 0) {

                        showAlertDialog(getString(R.string.alert), getString(R.string.Please_Enter_Value_in) + " " + service_list.get(i).getQuestion(), getString(R.string.ok), "", "alert", "");


                        return false;
                    } else {
                        //return true;
                    }
                    break;

                default:
                    return true;

            }
        }

        return true;
    }


    private String GetAnswerValueCB(ArrayList<CheckBoxArrayList> checkBoxArrayLists) {
        String strvalue = "";
        for (int i = 0; i < checkBoxArrayLists.size(); i++) {
            if (checkBoxArrayLists.get(i).getSelect()) {
                if (strvalue.length() == 0) {
                    strvalue = strvalue + checkBoxArrayLists.get(i).getName();
                } else {
                    strvalue = strvalue + "," + checkBoxArrayLists.get(i).getName();
                }
            }
        }

        return strvalue;
    }

    private String GetAnswerValueCBID(ArrayList<CheckBoxArrayList> checkBoxArrayLists) {
        String strvalue = "";
        for (int i = 0; i < checkBoxArrayLists.size(); i++) {
            if (checkBoxArrayLists.get(i).getSelect()) {
                if (strvalue.length() == 0) {
                    strvalue = strvalue + checkBoxArrayLists.get(i).getId();
                } else {
                    strvalue = strvalue + "," + checkBoxArrayLists.get(i).getId();
                }
            }
        }

        return strvalue;
    }

    private String GetAnswerValueRB(ArrayList<RadioButtonArrayList> radioButtonArrayLists) {
        //String strvalue="";
        for (int i = 0; i < radioButtonArrayLists.size(); i++) {
            if (radioButtonArrayLists.get(i).getSelect()) {
                return radioButtonArrayLists.get(i).getName();
            }
        }

        return "";
    }

    private String GetAnswerValueRBID(ArrayList<RadioButtonArrayList> radioButtonArrayLists) {
        //String strvalue="";
        for (int i = 0; i < radioButtonArrayLists.size(); i++) {
            if (radioButtonArrayLists.get(i).getSelect()) {
                return radioButtonArrayLists.get(i).getId();
            }
        }

        return "";
    }

    private String GetAnswerValueDD(ArrayList<SpinnerArrayList> spinnerArrayLists) {
        //String strvalue="";
        //for default value -restrict
        // for (int i = 0; i < spinnerArrayLists.size(); i++) {
        for (int i = 1; i < spinnerArrayLists.size(); i++) {

            if (spinnerArrayLists.get(i).getSelected()) {
                return spinnerArrayLists.get(i).getName();
            }
        }

        return "";
    }

    private String GetAnswerValueDDID(ArrayList<SpinnerArrayList> spinnerArrayLists) {
        //String strvalue="";
        for (int i = 0; i < spinnerArrayLists.size(); i++) {

            if (spinnerArrayLists.get(i).getSelected()) {
                return spinnerArrayLists.get(i).getId();
            }
        }

        return "";
    }


//
private void customAlert(String desc) {
    new CustomAlertDialog.Builder()
            .with(this)
            .setTitle(getString(R.string.alert))
            .setDescription(desc)
            .setPositiveButtonText(getString(R.string.ok))
            .isCancelable(true)
            .setListener(ServiceJobDetailActivity.this)
            .setTag("Mandatory")
            .show();
}


    private boolean checkIdDataFilled() {

        int requestType = reason.getSelectedItemPosition();
        String reqTypeID = spReasonList.get(requestType).getId();



        if (reqTypeID.equals("0")) {
            customAlert(getResources().getString(R.string.please_select_working_status));
            return false;
        }
        else {
            return true;
        }
    }

    @Override
    public void onBackPressed() {
        try {
            //super.onBackPressed();
            String pKeyConfirm = SalesTransactionHeaderServiceJobTableAdapter.getSingleIdServiceJobApproval(transaction_id, "N");
            if (Integer.parseInt(pKeyConfirm) > 0) {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_Exit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "exit", "");
            } else {
                SalesTransactionDetailServiceJobTableAdapter.deletetrxndetail();
                SalesTransactionHeaderServiceJobTableAdapter.deletetrxndetail();
                ServiceChargeTempTableAdapter.deleteServiceChargedetail();
                finish();
            }
            //String pKeyReqParts = RequiredPartsDetailTableAdapter.getSingleIdServiceJob(transaction_id);
            RequiredPartsDetailTableAdapter.deleteRequiredParts(req_id);
            ServiceJobTableAdapter.deleteOneRecord(transaction_id, customerID, String.valueOf(HeaderID));
            ServiceJobImageTableAdapter.deleteOneRecord(transaction_id, customerID, req_id);
        }
        catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
        }

    }

    public void getDetailData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + GetServiceJobPreviousDetailPHP)
                    .setListener(this)
                    .setKeys(GetServiceJobPreviousDetailKeys)
                    .setValues(new String[]{req_id})
                    .setTag(GetServiceJobPreviousDetailTag)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
        }
    }


    private void listners() {
        try {

//        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() {
//            @Override
//            public void onReceive(Context arg0, Intent intent) {
//                String action = intent.getAction();
//                if (action.equals("take_action")) {
//
//                   activity.finishAll();
//
//                }
//            }
//        };

            rl_back.setOnClickListener(view -> {
                String pKeyConfirm = SalesTransactionHeaderServiceJobTableAdapter.getSingleIdServiceJobApproval(transaction_id, "N");
                if (Integer.parseInt(pKeyConfirm) > 0) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_Exit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "exit", "");
                } else {
                    SalesTransactionDetailServiceJobTableAdapter.deletetrxndetail();
                    SalesTransactionHeaderServiceJobTableAdapter.deletetrxndetail();
                    ServiceChargeTempTableAdapter.deleteServiceChargedetail();
                    finish();
                }
                RequiredPartsDetailTableAdapter.deleteRequiredParts(req_id);
                ServiceJobTableAdapter.deleteOneRecord(transaction_id, customerID, String.valueOf(HeaderID));
                ServiceJobImageTableAdapter.deleteOneRecord(transaction_id, customerID, req_id);

            });
            tvResolve.setOnClickListener(view -> {
                if (checkIdDataFilled()) {
                    new CustomAlertDialog.Builder()
                            .with(this)
                            .setTitle("")
                            .setDescription(getString(R.string.Do_you_want_to_save))
                            .setPositiveButtonText(getString(R.string.yes))
                            .setNegativeButtonText(getString(R.string.no))
                            .isCancelable(true)
                            .setTag("save")
                            .setListener(this)
                            .show();
                }


            });

            tvUpdate.setOnClickListener(view -> {
//            if (checkIdDataFilled()) {
//                new CustomAlertDialog.Builder()
//                        .with(this)
//                        .setTitle("")
//                        .setDescription(getString(R.string.Do_you_want_to_save))
//                        .setPositiveButtonText(getString(R.string.yes))
//                        .setNegativeButtonText(getString(R.string.no))
//                        .isCancelable(true)
//                        .setTag("saveAT")
//                        .setListener(this)
//                        .show();
//            }
                SaveDataActionTaken();


            });
            rlArrow.setOnClickListener(view -> {

                Intent intent = new Intent(ServiceJobDetailActivity.this, RequiredPartsActivity.class);
                intent.putExtra("customer_id", customerID);
                intent.putExtra("req_id", req_id);
                intent.putExtra("transaction_id", transaction_id);
                startActivity(intent);
            });

            rlArrowSgoListing.setOnClickListener(view -> {

                if (tvCurrentStatus.getText().toString().contains("Action")) {
                    int count = SalesTransactionDetailServiceJobTableAdapter.getRowCountWithDiscount();
                    int serviceChargeCount = ServiceChargeTempTableAdapter.getRowCount();

                    Intent intent = new Intent(ServiceJobDetailActivity.this, ServiceJobItemPartsActivity.class);
                    intent.putExtra("customer_id", customerID);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("req_id", req_id);
                    intent.putExtra("job_id", jobId);
                    if (count > 0 || serviceChargeCount > 0) {
                        intent.putExtra("isPage", "Approval");
                    } else {
                        intent.putExtra("isPage", "normal");
                    }

                    startActivity(intent);
                } else if (tvCurrentStatus.getText().toString().equals("Rejected")) {
                    int count = SalesTransactionDetailServiceJobTableAdapter.getRowCountWithDiscount();
                    int serviceChargeCount = ServiceChargeTempTableAdapter.getRowCount();
                    Intent intent = new Intent(ServiceJobDetailActivity.this, ServiceJobItemPartsActivity.class);
                    intent.putExtra("customer_id", customerID);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("req_id", req_id);
                    intent.putExtra("job_id", jobId);
                    if (count > 0 || serviceChargeCount > 0) {
                        intent.putExtra("isPage", "Rejected");
                    } else {
                        intent.putExtra("isPage", "normal");
                    }
                    //intent.putExtra("isPage", "Rejected");
                    startActivity(intent);
                }
                else if(tvCurrentStatus.getText().toString().contains("Pending")) {
                    Intent intent = new Intent(ServiceJobDetailActivity.this, ServiceJobItemPartsActivity.class);
                    intent.putExtra("customer_id", customerID);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("req_id", req_id);
                    intent.putExtra("isPage", "Pending");
                    intent.putExtra("job_id", jobId);
                    startActivity(intent);
                }
                else {
                    Intent intent = new Intent(ServiceJobDetailActivity.this, ServiceJobItemPartsActivity.class);
                    intent.putExtra("customer_id", customerID);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("req_id", req_id);
                    intent.putExtra("isPage", "normal");
                    intent.putExtra("job_id", jobId);
                    startActivity(intent);
                }
            });
            rlServiceChargeDetail.setOnClickListener(v -> {
                if (tvCurrentStatusServiceCharge.getText().toString().contains("Action")) {
                    int serviceChargeCount = ServiceChargeTempTableAdapter.getRowCount();
                    Intent intent = new Intent(ServiceJobDetailActivity.this, ServiceChargeAddActivity.class);
                    intent.putExtra("req_id", req_id);
                    intent.putExtra("customer_id", customerID);
                    intent.putExtra("status","S");
                    //intent.putExtra("approvalStatus","normal");
                    intent.putExtra("fromPage","header");
                    if (serviceChargeCount > 0) {
                        intent.putExtra("approvalStatus", "Approval");
                    } else {
                        intent.putExtra("approvalStatus", "normal");
                    }
                    intent.putExtra("job_id",jobId);
                    startActivity(intent);
                }
                else if(tvCurrentStatusServiceCharge.getText().toString().contains("Pending")) {
                    Intent intent = new Intent(ServiceJobDetailActivity.this, ServiceChargeAddActivity.class);
                    intent.putExtra("req_id", req_id);
                    intent.putExtra("customer_id", customerID);
                    intent.putExtra("status","S");
                    intent.putExtra("approvalStatus","Pending");
                    intent.putExtra("fromPage","header");
                    intent.putExtra("job_id",jobId);
                    startActivity(intent);
                }
                else {
                    Intent intent = new Intent(ServiceJobDetailActivity.this, ServiceChargeAddActivity.class);
                    intent.putExtra("req_id", req_id);
                    intent.putExtra("customer_id", customerID);
                    intent.putExtra("status","S");
                    intent.putExtra("approvalStatus","normal");
                    intent.putExtra("fromPage","header");
                    intent.putExtra("job_id",jobId);
                    startActivity(intent);
                }

            });


            rdReplacement.setOnClickListener(v -> {
                if (rdReplacement.isChecked()) {
                    rdRepair.setChecked(false);
                    selectedValue = "Replacement";
                }
            });


            rdRepair.setOnClickListener(v -> {
                if (rdRepair.isChecked()) {
                    rdReplacement.setChecked(false);
                    selectedValue = "Repair";
                }
            });

            rdUnderWarranty.setOnClickListener(v -> {
                if (rdUnderWarranty.isChecked()) {
                    rdExpired.setChecked(false);
                    selectedValueWaranty = "Under Warranty";
                }
            });
            rdExpired.setOnClickListener(v -> {
                if (rdExpired.isChecked()) {
                    rdUnderWarranty.setChecked(false);
                    selectedValueWaranty = "Expired";
                }
            });
            rlRefresh.setOnClickListener(v -> {
                // pKeyApproval = SalesTransactionHeaderServiceJobTableAdapter.getSingleIdServiceJobApproval(transaction_id);
                if (Integer.parseInt(pKeyApproval)>0 || Integer.parseInt(pKeyApprovalService) > 0) {
                    getApprovalStatus();
                }
            });
            rlServiceRefresh.setOnClickListener(v -> {
                // pKeyApproval = SalesTransactionHeaderServiceJobTableAdapter.getSingleIdServiceJobApproval(transaction_id);
                if (Integer.parseInt(pKeyApproval)>0 || Integer.parseInt(pKeyApprovalService) > 0) {
                    getApprovalStatus();
                }
            });

            cvPreviousInspection.setOnClickListener(view -> {
                if (inspection==1){
                Intent intent = new Intent(ServiceJobDetailActivity.this, PreviousInspectionActivity.class);
                intent.putExtra("req_id", req_id);
                startActivity(intent);}
                else{
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.no_previous_inspection_data), getResources().getString(R.string.ok), "", "", "");

                }

            });
            cvToolsReq.setOnClickListener(view -> {
                if(tools.size()>0){
                    Intent intent = new Intent(ServiceJobDetailActivity.this,ToolsRequiredActivity.class);
                    intent.putExtra("req_id", req_id);
                    intent.putExtra("job_id", jobId);
                    startActivity(intent);
                }
            });
            cvInventoryReq.setOnClickListener(view -> {
                if(inv_list.size()>0) {
                    Intent intent = new Intent(ServiceJobDetailActivity.this, InventoryRequiredActivity.class);
                    intent.putExtra("req_id", req_id);
                    intent.putExtra("job_id", jobId);
                    startActivity(intent);
                }
            });
            cvJobchecklist.setOnClickListener(view -> {
                if(flag==1) {
                    Intent intent = new Intent(ServiceJobDetailActivity.this, CheckListServiceActivity.class);
//                    intent.putExtra("req_id", req_id);
                    intent.putExtra("job_id", jobId);
                    startActivity(intent);
                }
            });



            rlPrevServiceCompleted.setOnClickListener(v -> {
                if (previous==1){
                Intent intent = new Intent(ServiceJobDetailActivity.this, PreviousServicesHeaderActivity.class);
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

        }
        catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
        }

    }

    private void SaveDataActionTaken() {
        try {
            actual_end_time=DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM);
            if (AEflag.equals("edit")) {
                ServiceJobTableAdapter.deleteOneRecord(transaction_id, customerID, String.valueOf(HeaderID));
                ServiceJobImageTableAdapter.deleteOneRecord(transaction_id, customerID, req_id);
            }
            if (imgList.size() > 0) {
                int pos = imgList.size() - 1;
                imgList.remove(pos);
            }
            if(schedule_date != null && schedule_date.equals(todayDate)){
                Shflag = "Y";
            }else{
                Shflag = "N";
            }

            ServiceRequestDetailDataModel model = new ServiceRequestDetailDataModel();
            model.setTransaction_id(transaction_id);
            model.setCus_ID(customerID);
            model.setAsset_Name(asset);
            model.setComplaint_title(complaint);
            model.setReq_ID(req_ID);
            model.setRequestNumber(id);
            model.setRemark(etNtb.getText().toString().trim());
            model.setSelectedValue(selectedValue);
            model.setSelectedWarranty(selectedValueWaranty);
            model.setStatus("Action Taken");
            model.setRemarkAt(etRemarkAT.getText().toString().trim());
            model.setActionType("");
            model.setActualStartTime(actual_start_time);
            model.setActualEndTime(actual_end_time);
            model.setWorkingStatus(spReasonList.get(reason.getSelectedItemPosition()).getName());
            model.setSchedule_flag(Shflag);
            int pkey = ServiceJobTableAdapter.insertAllCustomerRequest(model);

            ServiceJobHeaderTableAdapter.updateStatus(req_id, "Action Taken");
            for (int j = 0; j < imgList.size(); j++) {
                CaptureImageAssetTrackingArrayList modelimg = new CaptureImageAssetTrackingArrayList();
                modelimg.setHeadId(String.valueOf(pkey));
                modelimg.setTransaction_id(transaction_id);
                modelimg.setReqId(req_id);
                modelimg.setCusID(customerID);
                ByteArrayOutputStream stream = new ByteArrayOutputStream();
                imgList.get(j).getImage().compress(Bitmap.CompressFormat.JPEG, 100, stream);
                byte[] byteArray = stream.toByteArray();
                modelimg.setImages(byteArray);

                int pKeyImage = ServiceJobImageTableAdapter.insertAllCaptureImage(modelimg);
                Log.d("ima", String.valueOf(pKeyImage));
            }
            ActionTypeReasonFragment confirmDialog = new ActionTypeReasonFragment();
            Bundle bundle = new Bundle();
            bundle.putString("amount", "0.00");
            bundle.putString("customer_id", customerID);
            bundle.putString("transaction_id", transaction_id);
            bundle.putString("req_id", req_id);
            bundle.putString("isPage", "Approval");
            bundle.putString("serviceType", selectedValue);
            bundle.putString("warranty", selectedValueWaranty);
            bundle.putString("asset_name", asset);
            bundle.putString("asset_name", asset_name);
            bundle.putString("asset_serial_no", assetSerialNo);
            bundle.putString("complaint_name", complaint);
            bundle.putString("remark", remark);
            bundle.putString("remarkAT", etRemarkAT.getText().toString().trim());
            bundle.putString("remark_service",etNtb.getText().toString().trim());
            bundle.putString("img", imgs);
            bundle.putString("reqNumber", id);
            bundle.putString("asset_id", asst_id);
            bundle.putString("asset_code", assetCode);
            bundle.putString("date", date);
            bundle.putString("job_id", jobId);
            bundle.putString("IsApproval", tvCurrentStatus.getText().toString());
            bundle.putString("workingStatusId", spReasonList.get(reason.getSelectedItemPosition()).getId());
            bundle.putString("workingStatusName", spReasonList.get(reason.getSelectedItemPosition()).getName());
            confirmDialog.setArguments(bundle);
            FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
            confirmDialog.show(transaction, "New_Dialog_Fragment");
//        Intent intent = new Intent(ServiceJobDetailActivity.this, TakeActionActivity.class);
//        intent.putExtra("customer_id", customerID);
//        intent.putExtra("transaction_id", transaction_id);
//        intent.putExtra("req_id", req_id);
//        intent.putExtra("isPage", "Approval");
//        intent.putExtra("serviceType", selectedValue);
//        intent.putExtra("warranty", selectedValueWaranty);
//        intent.putExtra("asset_name", asset);
//        intent.putExtra("complaint_name", complaint);
//        intent.putExtra("remark", remark);
//        intent.putExtra("img", imgs);
//        intent.putExtra("reqNumber", id);
//        intent.putExtra("asset_id", asst_id);
//        intent.putExtra("asset_code", assetCode);
//        intent.putExtra("date", date);
//        intent.putExtra("job_id", jobId);
//        intent.putExtra("workingStatusId", spReasonList.get(reason.getSelectedItemPosition()).getId());
//        intent.putExtra("workingStatusName", spReasonList.get(reason.getSelectedItemPosition()).getName());
//        startActivity(intent);
//        finish();
        }
        catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
        }

    }

    private void resolve() {
        try {
            if (AEflag.equals("edit")) {
                ServiceJobTableAdapter.deleteOneRecord(transaction_id, customerID, String.valueOf(HeaderID));
                ServiceJobImageTableAdapter.deleteOneRecord(transaction_id, customerID, req_id);
            }
            int pos = imgList.size() - 1;
            imgList.remove(pos);

            if(schedule_date.equals(todayDate)){
                 Shflag = "Y";
            }else{
                Shflag = "N";
            }
            ServiceRequestDetailDataModel model = new ServiceRequestDetailDataModel();
            model.setTransaction_id(transaction_id);
            model.setCus_ID(customerID);
            model.setAsset_Name(asset);
            model.setComplaint_title(complaint);
            model.setReq_ID(req_ID);
            model.setRequestNumber(id);
            model.setRemark(etNtb.getText().toString().trim());
            model.setSelectedValue(selectedValue);
            model.setSelectedWarranty(selectedValueWaranty);
            model.setStatus("Resolved");
            model.setRemarkAt(etRemarkAT.getText().toString().trim());
            model.setActionType("");
            model.setWorkingStatus(spReasonList.get(reason.getSelectedItemPosition()).getName());
            model.setSchedule_flag(Shflag);
            int pkey = ServiceJobTableAdapter.insertAllCustomerRequest(model);

            ServiceJobHeaderTableAdapter.updateStatus(req_ID, "Resolved");
            for (int j = 0; j < imgList.size(); j++) {
                CaptureImageAssetTrackingArrayList modelimg = new CaptureImageAssetTrackingArrayList();
                modelimg.setHeadId(String.valueOf(pkey));
                modelimg.setTransaction_id(transaction_id);
                modelimg.setReqId(req_id);
                modelimg.setCusID(customerID);
                ByteArrayOutputStream stream = new ByteArrayOutputStream();
                imgList.get(j).getImage().compress(Bitmap.CompressFormat.JPEG, 100, stream);
                byte[] byteArray = stream.toByteArray();
                modelimg.setImages(byteArray);
                ServiceJobImageTableAdapter.insertAllCaptureImage(modelimg);
            }
//////
            ArrayList<SalesDetailDataModel> modelNew = new ArrayList<>();
            required_parts_list = RequiredPartsDetailTableAdapter.getRequiredPartsDataInvoice(transaction_id, customerID, req_id);
            for (int i = 0; i < required_parts_list.size(); i++) {

                SalesDetailDataModel list1 = new SalesDetailDataModel();
                list1.setCld_itm_id(required_parts_list.get(i).getCld_itm_id());
                list1.setH_uom_qty(required_parts_list.get(i).getH_uom_qty());
                list1.setH_uom_id(required_parts_list.get(i).getH_uom_id());
                list1.setH_uom_name("");
                list1.setReq_id(req_id);
//                list1.setCld_clr_id(String.valueOf(pkeyNew));
                list1.setRemarks(required_parts_list.get(i).getRemarks());
                list1.setTransactionId(transaction_id);
                list1.setCusId(customerID);
                list1.setJobId(jobId);
                modelNew.add(list1);
            }

            NewRequiredPartsTableAdapter.insertAllSalesDetails(modelNew);

            ///////
            String pKeyCount = SalesTransactionHeaderServiceJobTableAdapter.getSingleIdServiceJob(transaction_id, customerID);
            //
            String pKeyCount2 = ServiceChargeTempTableAdapter.isDataExist(customerID);//ServiceChargeTempTableAdapter
            int pKey2 = 0;

            String invseq= RouteTableAdapter.GetNextInvSequence();
            String invoiceNumber = "INV_"+ LoginSharedPref.getRouteCode()+"_"+invseq;
            //
            if (Integer.parseInt(pKeyCount) == 0 && Integer.parseInt(pKeyCount2)>0)
            {
                LocationDBModel geoData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());
                SalesHeaderDataModel chmodel = new SalesHeaderDataModel();
                chmodel.setTransactionID(transaction_id);
                chmodel.setCusId(customerID);
                chmodel.setUsrId(LoginSharedPref.getUsrId());
                chmodel.setGeoCode(geoData.getLatLong());
                chmodel.setGeoName(geoData.getAddress());
                chmodel.setJobId(jobId);
                chmodel.setRemarks("");
                chmodel.setSignature(null);
                chmodel.setSaleNumber(invoiceNumber);

                CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                if (status.isConnected() != null) {
                    chmodel.setMode(Variables.ONLINE);
                } else {
                    chmodel.setMode(Variables.OFFLINE);
                }

                pKey2 = InvoiceHeaderServiceJobTableAdapter.insertServiceJobInvoiceHeader(chmodel);
                RouteTableAdapter.UpdateInvSequence();

                ArrayList<ServiceChargeArrayList> service_charge_details = new ArrayList<>();
                ArrayList<ServiceChargeArrayList> model1 = new ArrayList<>();

                service_charge_details.addAll(ServiceChargeTempTableAdapter.getAllServiceData());

                for (int i = 0; i < service_charge_details.size(); i++) {
                    ServiceChargeArrayList list = new ServiceChargeArrayList();
                    list.setpKey(String.valueOf(pKey2)); // insertion id
                    list.setPrice(service_charge_details.get(i).getPrice());
                    list.setServiceId(service_charge_details.get(i).getServiceId());
                    list.setServiceName(service_charge_details.get(i).getServiceName());
                    list.setReqId(jobId);

                    model1.add(list);
                }
                InvoiceServiceChargeTableAdapter.insertAllServiceData(model1);

                ServiceJobSummaryCommentDialogFragment confirmDialog = new ServiceJobSummaryCommentDialogFragment();
                Bundle bundle = new Bundle();
                bundle.putString("amount", "0.00");
                bundle.putString("isImageSet", "N");
                bundle.putString("isPage", isPage);
                bundle.putString("payment_type", " ");
                bundle.putString("Status_type", "Resolved");
                confirmDialog.setArguments(bundle);
                FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
                confirmDialog.show(transaction, "New_Dialog_Fragment");
            }

//            if (Integer.parseInt(pKeyCount) > 0 || Integer.parseInt(pKeyCount2)>0)//InvoiceHeaderServiceJobTableAdapter,InvoiceServiceChargeTableAdapter
            else if (Integer.parseInt(pKeyCount) > 0)//InvoiceHeaderServiceJobTableAdapter,InvoiceServiceChargeTableAdapter
            {
                Log.d("edit",etNtb.getText().toString());
                Intent intent = new Intent(ServiceJobDetailActivity.this, InvoiceSummaryServiceJobActivity.class);
                intent.putExtra("customer_id", customerID);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("req_id", req_id);
                intent.putExtra("isPage", "Approval");
                intent.putExtra("serviceType", selectedValue);
                intent.putExtra("warranty", selectedValueWaranty);
                intent.putExtra("asset_name", asset);
                intent.putExtra("complaint_name", complaint);
                intent.putExtra("remark", remark);
                intent.putExtra("remark_service", etNtb.getText().toString().trim());
                intent.putExtra("remarkAT", etRemarkAT.getText().toString().trim());
                intent.putExtra("img", imgs);
                intent.putExtra("reqNumber", id);
                intent.putExtra("asset_id", asst_id);
                intent.putExtra("asset_code", assetCode);
                intent.putExtra("date", date);
                intent.putExtra("job_id", jobId);
                intent.putExtra("actionType", "");
                intent.putExtra("IsApproval", tvCurrentStatus.getText().toString());
                intent.putExtra("asset_serial_no",assetSerialNo);
                intent.putExtra("schedule_date",schedule_date);
                intent.putExtra("workingStatusId", spReasonList.get(reason.getSelectedItemPosition()).getId());
                intent.putExtra("workingStatusName", spReasonList.get(reason.getSelectedItemPosition()).getName());

                startActivity(intent);
                finish();
            }
            else {
                ServiceJobSummaryCommentDialogFragment confirmDialog = new ServiceJobSummaryCommentDialogFragment();
                Bundle bundle = new Bundle();
                bundle.putString("amount", "0.00");
                bundle.putString("isImageSet", "N");
                bundle.putString("isPage", isPage);
                bundle.putString("payment_type", " ");
                bundle.putString("Status_type", "Resolved");
                confirmDialog.setArguments(bundle);
                FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
                confirmDialog.show(transaction, "New_Dialog_Fragment");

              //  saveConfirmedData();
            }
        }
        catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
        }

        }


    private void getItemData() {

        SimpleDateFormat dateFormat = new SimpleDateFormat("dd MMM yyyy", Locale.US);
        Calendar fromCalendar = Calendar.getInstance();
        fromCalendar.set(Calendar.DAY_OF_MONTH,1);

        Calendar toCalendar = Calendar.getInstance();
        String StartDate = "",EndDate="";

        SimpleDateFormat inputFormat = new SimpleDateFormat("dd MMM yyyy", Locale.US);
        SimpleDateFormat outputFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
        try {
            Date date = inputFormat.parse(dateFormat.format(fromCalendar.getTime()).toString());
            Date date1 = inputFormat.parse(dateFormat.format(toCalendar.getTime()).toString());
            String formattedDate = outputFormat.format(date);
            String formattedDate1 = outputFormat.format(date1);
            StartDate = formattedDate;
            EndDate = formattedDate1;
        } catch (ParseException e) {
            e.printStackTrace();
        }
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + GetServiceRequestsResolvedPHP)
                    .setTag(GetServiceRequestsResolvedTag)
                    .setListener(this)
                    .setKeys(GetServiceRequestsResolvedKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(), "", assetSerialNo, StartDate, EndDate,customerID})
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", "", null);
        }
    }

    private void saveConfirmedData() {
            try {

//                int pos = imgList.size() - 1;
//                imgList.remove(pos);
                actual_end_time=DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM);

                ServiceRequestDetailDataModel model2 = new ServiceRequestDetailDataModel();
                model2.setTransaction_id(transaction_id);
                model2.setCus_ID(customerID);
                model2.setAsset_Name(asset);
                model2.setComplaint_title(complaint);
                model2.setReq_ID(req_ID);
                model2.setRequestNumber(id);
                model2.setRemark(etNtb.getText().toString().trim());
                model2.setSelectedValue(selectedValue);
                model2.setSelectedWarranty(selectedValueWaranty);
                model2.setWorkingStatus(spReasonList.get(reason.getSelectedItemPosition()).getName());
                model2.setStatus("Resolved");
                model2.setRemarkAt(etRemarkAT.getText().toString().trim());
                model2.setActionType("");
                model2.setJobId(jobId);
                model2.setActualStartTime(actual_start_time);
                model2.setActualEndTime(actual_end_time);
                int pkey =  ServiceJobHeaderNewTableAdapter.insertAllServiceJobData(model2);
                ServiceJobTableAdapter.deleteOneRecord(transaction_id,customerID,req_id);


//                ServiceJobHeaderTableAdapter.updateStatus(req_id, "Resolved");
                service_img_list = ServiceJobImageTableAdapter.getListOfImage(customerID, transaction_id, req_id);
                for (int j = 0; j < service_img_list.size(); j++) {
                    CaptureImageAssetTrackingArrayList modelimg = new CaptureImageAssetTrackingArrayList();
                    modelimg.setHeadId(String.valueOf(pkey));
                    modelimg.setTransaction_id(transaction_id);
                    modelimg.setReqId(req_id);
                    modelimg.setCusID(customerID);
//                    ByteArrayOutputStream stream = new ByteArrayOutputStream();
//                    service_img_list.get(j).getImage().compress(Bitmap.CompressFormat.JPEG, 100, stream);
//                    byte[] byteArray = stream.toByteArray();
                    modelimg.setImages(service_img_list.get(j).getImage());
                    modelimg.setJobId(jobId);
                    ServiceJobImageNewTableAdapter.insertAllServiceJobImage(modelimg);
                }
                service_img_list = ServiceJobImageTableAdapter.getListOfImage(customerID, transaction_id, req_id);
                for (int j = 0; j < service_img_list.size(); j++) {
                    CaptureImageAssetTrackingArrayList modelimg = new CaptureImageAssetTrackingArrayList();
                    modelimg.setHeadId(String.valueOf(pkey));
                    modelimg.setTransaction_id(transaction_id);
                    modelimg.setReqId(req_id);
                    modelimg.setCusID(customerID);
                    modelimg.setJobId(jobId);
//                    ByteArrayOutputStream stream = new ByteArrayOutputStream();
//                    service_img_list.get(j).getImage().compress(Bitmap.CompressFormat.JPEG, 100, stream);
//                    byte[] byteArray = stream.toByteArray();
                    modelimg.setImages(service_img_list.get(j).getImage());
                    ServiceJobImageNewTableAdapter.insertAllServiceJobImage(modelimg);
                }
                ServiceJobImageTableAdapter.deleteRecord();
//                ServiceJobHeaderTableAdapter.updateStatus(req_id, "Resolved");
                finish();
            }
            catch (Exception e) {
                showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
            }
    }
//    }


    private void setImageData() {
        service_list.clear();
        String[] img = {imgs};

        for (int i = 0; i < img.length; i++) {
            ServiceRequestDetailDataModel list = new ServiceRequestDetailDataModel();
            list.setImg(img[i]);
            service_list.add(list);
        }
    }

    private void initValuesToViews() {
        try {
            tvActivityTitle.setText(getResources().getString(R.string.service_job));
           // tvAssetLaunch.setText(assetCode + "-" + asset);
            tvAssetLaunch.setText(asset);
            tvAssetserial.setText(assetSerialNo);
            tvComplaintTitle.setText(complaint);
            tvComplaintType.setText(complaint_type);
            tvComment.setText(remark);
            tvExpecteDate.setText(expData);
            tvServiceRequestNo.setText(id);
            tvCreatedDate.setText(date);
            rdReplacement.setChecked(false);
            rdRepair.setChecked(false);
            rdUnderWarranty.setChecked(false);
            rdExpired.setChecked(false);
            tvserviceinstruct.setText(service_instruction);
            if (service_instruction != null && !service_instruction.isEmpty()) {
                // If service_instruction is not null or empty, enable the textView
               tvserviceinstruct.setEnabled(true);
               tvserviceinstruct.setVisibility(View.VISIBLE);
               tvsericeinstruction_label.setVisibility(View.VISIBLE);
            } else {
                // If service_instruction is null or empty, disable the textView

            }


            if (!(imgs.equals("") || imgs == null)) {
                tvNoImage.setVisibility(View.GONE);
               rvImagesHeader.setVisibility(View.VISIBLE);
            } else {
                tvNoImage.setVisibility(View.VISIBLE);
                rvImagesHeader.setVisibility(View.GONE);
            }
            if (isPage.equals("edit")) {
                if (serviceType.equals("Replacement")) {
                    rdReplacement.setChecked(true);
                    selectedValue = "Replacement";
                    rdRepair.setChecked(false);

                } else if(serviceType.equals("Repair")) {
                    rdRepair.setChecked(true);
                    selectedValue = "Repair";
                    rdReplacement.setChecked(false);
                }
                if (warranty.equals("Under Warranty")) {
                    rdUnderWarranty.setChecked(true);
                    selectedValueWaranty = "Under Warranty";
                    rdExpired.setChecked(false);
                } else if (warranty.equals("Expired")) {
                    rdExpired.setChecked(true);
                    selectedValueWaranty = "Expired";
                    rdUnderWarranty.setChecked(false);
                }
                etRemarkAT.setText(remarkAt);
                etNtb.setText(remarkService);

            }
        }
        catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
        }

    }


    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("save")) {
            resolve();
        }
        else if(String.valueOf(tag).equals("exit")){
            SalesTransactionDetailServiceJobTableAdapter.deletetrxndetail();
            SalesTransactionHeaderServiceJobTableAdapter.deletetrxndetail();
            ServiceChargeTempTableAdapter.deleteServiceChargedetail();
            Intent intent = new Intent(getApplicationContext(), ServiceJobHeaderActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            intent.putExtra("EXIT", true);
            intent.putExtra("customer_id", customerID);
            intent.putExtra("transaction_id", transaction_id);
            startActivity(intent);
        }
//      
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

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
        try {
            switch (String.valueOf(tag)) {

                case GetServiceJobPreviousDetailTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        inspection = 0;
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }

                    } else {
                        try {
                            String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetServiceJobPreviousDetailJson,
                                    Constants.JSON_ARRAY_RESULT);
                            for (String[] re : res) {
                                String JobHeaderJson = "{\"JobHeader\":" + re[11] + "}";

                                String[][] resNew = CustomVolleyRequest.returnResponse(JobHeaderJson, Constants.GetServiceJobDetailJson,
                                        Constants.JSON_ARRAY_JOB);
                                if (resNew.length > 0) {
                                    inspection = 1;
                                }
                            }


                            if (progressBar.isShowing() && !isFinishing()) {
                                progressBar.dismiss();
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            if (logFile != null) {
                                logFile.generateHeadLineLog(Constants.GetServiceJobPreviousDetailPHP);
                                logFile.generateKeyValueLog("response", response);
                                logFile.generateKeyValueLog("exception", e.toString());
                            }

                        }


                    }
                }
                    break;
                case GetServiceRequestsResolvedTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar.isShowing()&& !isFinishing()) {
                            progressBar.dismiss();
                        }
                       previous=0;

                    } else {
                        try {
                            String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetServiceRequestsResolvedJson,
                                    Constants.JSON_ARRAY_RESULT);
                            if (res.length > 0) {
                                previous = 1;
                            }
                            progressBar.dismiss();
                        }catch (Exception e) {
                            e.printStackTrace();
                            if (logFile != null) {
                                logFile.generateHeadLineLog(Constants.GetServiceRequestsResolvedPHP);
                                logFile.generateKeyValueLog("response", response);
                                logFile.generateKeyValueLog("exception", e.toString());
                            }

                        }
                    }
                }
                    break;
                case InsServiceRequestTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar.isShowing()&& !isFinishing()) {
                            progressBar.dismiss();
                        }

                        showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                                getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.InsServiceRequestPHP, null);
                    } else {
                        try {
                            if (progressBar.isShowing() && !isFinishing()) {
                                progressBar.dismiss();
                            }
                            String res[][] = CustomVolleyRequest.returnResponse(response, Constants.InsServiceRequestJson, Constants.JSON_ARRAY_RESULT);
                            if (res.length > 0) {
                                if (res[0][1].contains("Success")) {
                                    Toast.makeText(getApplicationContext(), getResources().getString(R.string.service_request_inserted), Toast.LENGTH_SHORT).show();

                                } else {
                                    showAlertDialog(res[0][1], res[0][2], getResources().getString(R.string.ok), "", "", null);
                                }
                            }
                        }catch (Exception e) {
                            e.printStackTrace();
                            if (logFile != null) {
                                logFile.generateHeadLineLog(Constants.InsServiceRequestPHP);
                                logFile.generateKeyValueLog("response", response);
                                logFile.generateKeyValueLog("exception", e.toString());
                            }

                        }
                    }
                }
                break;
                case GetServiceApprovalStatusTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar.isShowing()&& !isFinishing()) {
                            progressBar.dismiss();
                        }
                        if(tvCurrentStatus.getText().toString().equals("")){
                            tvStatusText.setVisibility(View.GONE);
                            rlRefresh.setVisibility(View.GONE);
                        }
                        else {
                            tvStatusText.setVisibility(View.VISIBLE);
                            rlRefresh.setVisibility(View.VISIBLE);
                            tvCurrentStatus.setVisibility(View.VISIBLE);
                            tvCurrentStatus.setText(getResources().getString(R.string.Pending_Approval));
                        }
                        if(tvCurrentStatusServiceCharge.getText().toString().equals("")){
                            tvServiceStatusTxt.setVisibility(View.GONE);
                            rlServiceRefresh.setVisibility(View.GONE);
                        }
                        else {
                            tvServiceStatusTxt.setVisibility(View.VISIBLE);
                            rlServiceRefresh.setVisibility(View.VISIBLE);
                            tvCurrentStatusServiceCharge.setVisibility(View.VISIBLE);
                            tvCurrentStatusServiceCharge.setText(getResources().getString(R.string.Pending_Approval));
                        }



//                    showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
//                            getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.InsServiceRequestPHP, null);
                    } else {
                        try {
                            if (progressBar.isShowing() && !isFinishing()) {
                                progressBar.dismiss();
                            }
                            String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetServiceApprovalStatusJson, Constants.JSON_ARRAY_RESULT);
                            if (res.length > 0) {
                                String flag = "N";


                                if (res[0][0].contains("A")) {
                                    String headId = "0";
                                    if(!(res[0][1].equals("") || res[0][0] == null)){
                                        headId = res[0][1];
                                    }
                                    int countService = ServiceChargeTempTableAdapter.getRowCount();
                                        int count = SalesTransactionDetailServiceJobTableAdapter.getRowCountWithDiscount();
                                        if(count>0){
                                            tvCurrentStatus.setVisibility(View.VISIBLE);
                                            tvCurrentStatus.setText(getResources().getString(R.string.action_taken));
                                            SalesTransactionHeaderServiceJobTableAdapter.updateApprovalStatus(headId);
                                        }
                                        else {
                                            tvCurrentStatus.setVisibility(View.VISIBLE);
                                            tvCurrentStatus.setText("");
                                        }
                                    if(countService>0){
                                        tvCurrentStatusServiceCharge.setVisibility(View.VISIBLE);
                                        tvCurrentStatusServiceCharge.setText(getResources().getString(R.string.action_taken));
                                    }
                                    else {
                                        tvCurrentStatusServiceCharge.setVisibility(View.VISIBLE);
                                        tvCurrentStatusServiceCharge.setText("");
                                    }

                                    tvUpdate.setEnabled(true);
                                    tvUpdate.setAlpha(1.0f);
                                    tvResolve.setEnabled(true);
                                    tvResolve.setAlpha(1.0f);

                                    getApprovalStatusData();

                                } else if (res[0][0].contains("R")) {
                                    tvCurrentStatus.setVisibility(View.VISIBLE);
                                    tvCurrentStatus.setText(getResources().getString(R.string.rej));
                                    tvCurrentStatusServiceCharge.setVisibility(View.VISIBLE);
                                    tvCurrentStatusServiceCharge.setText(getResources().getString(R.string.rej));
                                    tvUpdate.setEnabled(false);
                                    tvUpdate.setAlpha(0.5f);
                                    tvResolve.setEnabled(false);
                                    tvResolve.setAlpha(0.5f);
                                } else {
                                    int countService = ServiceChargeTempTableAdapter.getRowCount();
                                        int count = SalesTransactionDetailServiceJobTableAdapter.getRowCountWithDiscount();
                                        if (count > 0) {
                                            tvCurrentStatus.setVisibility(View.VISIBLE);
                                            tvCurrentStatus.setText(getResources().getString(R.string.Pending_Approval));
                                        }
                                        else {
                                            tvCurrentStatus.setVisibility(View.GONE);
                                            tvCurrentStatus.setText("");
                                        }
                                    if(countService>0){
                                        tvCurrentStatusServiceCharge.setVisibility(View.VISIBLE);
                                        tvCurrentStatusServiceCharge.setText(getResources().getString(R.string.Pending_Approval));
                                    }
                                    else {
                                        tvCurrentStatusServiceCharge.setVisibility(View.GONE);
                                        tvCurrentStatusServiceCharge.setText("");
                                    }


                                    // showAlertDialog(res[0][1], res[0][2], getResources().getString(R.string.ok), "", "", null);
                                }
                                if (tvCurrentStatus.getText().toString().equals("")) {
                                    tvStatusText.setVisibility(View.GONE);
                                    rlRefresh.setVisibility(View.GONE);
                                } else {
                                    tvStatusText.setVisibility(View.VISIBLE);
                                    rlRefresh.setVisibility(View.VISIBLE);
                                }
                                if (tvCurrentStatusServiceCharge.getText().toString().equals("")) {
                                    tvServiceStatusTxt.setVisibility(View.GONE);
                                    rlServiceRefresh.setVisibility(View.GONE);
                                } else {
                                    tvServiceStatusTxt.setVisibility(View.VISIBLE);
                                    rlServiceRefresh.setVisibility(View.VISIBLE);
                                }
                            }
                        }catch (Exception e) {
                            e.printStackTrace();
                            if (logFile != null) {
                                logFile.generateHeadLineLog(Constants.GetServiceApprovalStatusPHP);
                                logFile.generateKeyValueLog("response", response);
                                logFile.generateKeyValueLog("exception", e.toString());
                            }

                        }

                    }
                }
                break;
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
                case GetServiceApprovalDetailStatusTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        progressBar.dismiss();
                        //  getCustomerData();
                        //getApprovalDetailsData();
                    } else {
                        String isRejected="";
                        String isRejectedService="";
                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetServiceApprovalDetailStatusJson, Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {
                            ArrayList<ApprovalStatusList> approvalList = new ArrayList<>();
                            for (int i = 0; i < res.length; i++) {
                                ApprovalStatusList model = new ApprovalStatusList();
                                model.setReqId(req_id);
                                model.setItemId(res[i][2]);
                                model.setStatus(res[i][3]);
                                model.setRemark(res[i][4]);
                                model.setJobId(jobId);
                                model.setTransType(res[i][0]);
                                approvalList.add(model);
                                if(res[i][0].equals("FSCharge")){
                                    ServiceChargeTempTableAdapter.updateStatus(req_id,res[i][2],res[i][3],res[i][4]);
                                }
                            }
                            ApprovalStatusServiceJobTableAdapter.insertAllApprovalData(approvalList);

                            for (int i = 0; i < res.length; i++) {
                                if(res[i][3].equals("R")){
                                  isRejected="Y";
                                  break;
                                }

                            }

                            if (isRejected.contains("Y")) {
                                int countRej = ServiceChargeTempTableAdapter.getRowCountRejected();
                                if(countRej>0) {
                                    tvUpdate.setEnabled(false);
                                    tvUpdate.setAlpha(0.5f);
                                    tvResolve.setEnabled(false);
                                    tvResolve.setAlpha(0.5f);
                                }
                                else {
                                    tvUpdate.setEnabled(true);
                                    tvUpdate.setAlpha(1.0f);
                                    tvResolve.setEnabled(true);
                                    tvResolve.setAlpha(1.0f);
                                }

                            } else {
//
                                tvUpdate.setEnabled(true);
                                tvUpdate.setAlpha(1.0f);
                                tvResolve.setEnabled(true);
                                tvResolve.setAlpha(1.0f);
                            }
                            progressBar.dismiss();


                        } else {
                            if (logFile != null) {
                                logFile.generateHeadLineLog(Constants.DeliveryApprovalStatusTag);
                                logFile.generateKeyValueLog("Response", response);

                            }
                            if (progressBar != null && progressBar.isShowing()) {
                                progressBar.dismiss();
                            }
                        }


                    }
                }
                break;
            }
        }
        catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == GetServiceJobPreviousDetailTag) {
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", GetServiceJobPreviousDetailTag,"");
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.GetServiceJobPreviousDetailPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
        }
        else if(tag==GetServiceRequestsResolvedTag){
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", GetServiceRequestsResolvedTag,"");
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.GetServiceRequestsResolvedPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
        }
        else if(tag==InsServiceRequestTag){
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", InsServiceRequestTag,"");
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.InsServiceRequestPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
        }
        else if(tag==GetServiceApprovalStatusTag){
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", GetServiceApprovalStatusTag,"");
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.GetServiceApprovalStatusPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
        }
    }

    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {

    }
    private void getApprovalStatusData() {
        try {
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                if (!progressBar.isShowing()) {
                    progressBar.setCancelable(false);
                    progressBar.show();
                }
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + GetServiceApprovalDetailStatusPHP)
                        .setTag(GetServiceApprovalDetailStatusTag)
                        .setKeys(Constants.GetServiceApprovalDetailStatusKeys)
                        .setValues(new String[]{req_id,LoginSharedPref.getUsrId(),customerID,
                                StartEndDayProcessSharedPref.getUdpId(),jobId})
                        .setListener(this)
                        .setLogfile(true)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok), "", Constants.GetServiceApprovalDetailStatusTag,"");
                //  getcustomerdata();

            }
        }
        catch (Exception e) {
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }
    }

    private String getJsonData() {
        ArrayList<ServiceRequestDetailDataModel> list = new ArrayList<>();
        for (int i = 0; i < service_list.size(); i++) {
            ServiceRequestDetailDataModel model = service_list.get(i);
            if (model.getReq_ID().equals(Boolean.TRUE)) {
                list.add(model);
            }
        }

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < list.size(); i++) {
            obj = new JSONObject();
            try {
                if (list.get(i).getReq_ID().equals(Boolean.TRUE)) {
                    obj.put("question", "");
                    obj.put("answer", "");
                    obj.put("remarks", "");
                    obj.put("type", "");
                    obj.put("sqm_ID", "");

                }

            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        return String.valueOf(jsonArray);

    }

    public void saveData() {
        try {
            String createdDate = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM);
            String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {

                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(MyApplication.URL + InsServiceJobPHP)
                        .setTag(InsServiceJobTag)
                        .setListener(this)
                        .setKeys(InsServiceJobKeys)
                        .setValues(new String[]{getResources().getString(R.string.datakey), customerID, LoginSharedPref.getUsrId(), StartEndDayProcessSharedPref.getUdpId(), req_ID, "2", createdDate, ""})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();

            } else {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            }

            finish();
        }
        catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
        }
        }




    private void AskPermission() {
        Dexter.withContext(this)
                .withPermissions(Manifest.permission.CAMERA, Manifest.permission.READ_MEDIA_IMAGES)
                .withListener(new MultiplePermissionsListener() {
                    @Override
                    public void onPermissionsChecked(MultiplePermissionsReport report) {
                        if (report.areAllPermissionsGranted()) {
                            showImagePickerOptions();
                        }
                        if (report.isAnyPermissionPermanentlyDenied()) {
                            //  showSettingsDialog();
                            openSettings();
                        }
                    }

                    @Override
                    public void onPermissionRationaleShouldBeShown(List<PermissionRequest> permissions,
                                                                   PermissionToken token) {
                        token.continuePermissionRequest();
                    }
                }).check();
    }

    private void showImagePickerOptions() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(getString(R.string.Choose));
        String[] options = {getString(R.string.Camera), getString(R.string.Gallery)};
        builder.setItems(options, (dialog, selection) -> {

            switch (selection) {
                case 0:
                    takeCameraImage();
                    break;
                case 1:
                    chooseImageFromGallery();
                    break;
            }
        });
        AlertDialog dialog = builder.create();
        dialog.show();
    }

    private void takeCameraImage() {
        Dexter.withContext(this)
                .withPermissions(Manifest.permission.CAMERA, Manifest.permission.READ_MEDIA_IMAGES)
                .withListener(new MultiplePermissionsListener() {
                    @Override
                    public void onPermissionsChecked(MultiplePermissionsReport report) {
                        if (report.areAllPermissionsGranted()) {
                            //  fileName = System.currentTimeMillis() + ".jpg";
//                            Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
//                            //  takePictureIntent.putExtra(MediaStore.EXTRA_OUTPUT, getCacheImagePath(fileName));
//                            if (takePictureIntent.resolveActivity(getPackageManager()) != null) {
//                                startActivityForResult(takePictureIntent, 101);
//                            }
                            dispatchTakePictureIntent();
                        }
                    }

                    @Override
                    public void onPermissionRationaleShouldBeShown(List<PermissionRequest> permissions,
                                                                   PermissionToken token) {
                        token.continuePermissionRequest();
                    }
                }).check();
    }

    private void chooseImageFromGallery() {
        Dexter.withContext(this)
                .withPermissions(Manifest.permission.CAMERA, Manifest.permission.READ_MEDIA_IMAGES)
                .withListener(new MultiplePermissionsListener() {
                    @Override
                    public void onPermissionsChecked(MultiplePermissionsReport report) {
                        if (report.areAllPermissionsGranted()) {
                            Intent pickPhoto = new Intent(Intent.ACTION_PICK,
                                    MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                            startActivityForResult(pickPhoto, 102);
                        }
                    }

                    @Override
                    public void onPermissionRationaleShouldBeShown(List<PermissionRequest> permissions,
                                                                   PermissionToken token) {
                        token.continuePermissionRequest();
                    }
                }).check();

    }

    private void setResultCancelled() {
        Intent intent = new Intent();
        setResult(Activity.RESULT_CANCELED, intent);
    }

    private void openSettings() {
        Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
        Uri uri = Uri.fromParts("package", getPackageName(), null);
        intent.setData(uri);
        startActivityForResult(intent, 101);
    }


    private void dispatchTakePictureIntent() {
        Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        // Ensure that there's a camera activity to handle the intent
        if (takePictureIntent.resolveActivity(getPackageManager()) != null) {
            // Create the File where the photo should go
            File photoFile = null;
            try {
                photoFile = createImageFile();
            } catch (IOException ex) {
                // Error occurred while creating the File
                Loggable.d("Image Capture exception:", "" + ex);
            }
            // Continue only if the File was successfully created
            if (photoFile != null) {
                Uri photoURI = FileProvider.getUriForFile(this,
                        BuildConfig.APPLICATION_ID + ".fileprovider",
                        photoFile);
                takePictureIntent.putExtra(MediaStore.EXTRA_OUTPUT, photoURI);
                startActivityForResult(takePictureIntent, 101);
            }
        }
    }

    private File createImageFile() throws IOException {
        // Create an image file name
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        // String imageFileName = "JPEG_" + timeStamp + "_";
        String imageFileName = "JPEG_";
        File storageDir = getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        File image = File.createTempFile(
                imageFileName,  /* prefix */
                ".jpg",         /* suffix */
                storageDir      /* directory */
        );

        // Save a file: path for use with ACTION_VIEW intents
        currentPhotoPath = image.getAbsolutePath();
        return image;
    }

    public static Bitmap rotateImage(Bitmap source, float angle) {
        Matrix matrix = new Matrix();
        matrix.postRotate(angle);
        return Bitmap.createBitmap(source, 0, 0, source.getWidth(), source.getHeight(),
                matrix, true);
    }

    public Bitmap getResizedBitmap(Bitmap image, int maxSize) {
        int width = image.getWidth();
        int height = image.getHeight();

        float bitmapRatio = (float) width / (float) height;
        if (bitmapRatio > 1) {
            width = maxSize;
            height = (int) (width / bitmapRatio);
        } else {
            height = maxSize;
            width = (int) (height * bitmapRatio);
        }
        return Bitmap.createScaledBitmap(image, width, height, true);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        switch (requestCode) {

            case 101:
                if (resultCode == RESULT_OK) {
                    File imgFile = new File(currentPhotoPath);
                    if (imgFile.exists()) {
                        int pos = imgList.size() - 1;
                        imgList.remove(pos);
                        Bitmap myBitmap = BitmapFactory.decodeFile(imgFile.getAbsolutePath());
                        myBitmap = getResizedBitmap(myBitmap, 1024);
                        ExifInterface ei = null;
                        try {
                            ei = new ExifInterface(imgFile.getAbsolutePath());
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                        int orientation = ei.getAttributeInt(ExifInterface.TAG_ORIENTATION,
                                ExifInterface.ORIENTATION_UNDEFINED);

                        Bitmap rotatedBitmap = null;
                        switch(orientation) {

                            case ExifInterface.ORIENTATION_ROTATE_90:
                                rotatedBitmap = rotateImage(myBitmap, 90);
                                break;

                            case ExifInterface.ORIENTATION_ROTATE_180:
                                rotatedBitmap = rotateImage(myBitmap, 180);
                                break;

                            case ExifInterface.ORIENTATION_ROTATE_270:
                                rotatedBitmap = rotateImage(myBitmap, 270);
                                break;

                            case ExifInterface.ORIENTATION_NORMAL:
                            default:
                                rotatedBitmap = myBitmap;
                        }
//                                myBitmap = rotateImage(myBitmap, 90);
                        CaptureImageAssetTrackingArrayList model = new CaptureImageAssetTrackingArrayList();
//                                model.setImage(myBitmap);
                        model.setImage(rotatedBitmap);
                        imgList.add(model);

                            Bitmap icon = BitmapFactory.decodeResource(getApplicationContext().getResources(),
                                    R.drawable.addimage);
                        CaptureImageAssetTrackingArrayList model1 = new CaptureImageAssetTrackingArrayList();
                            model1.setImage(icon);
                            imgList.add(model1);
                            //tvSubmit.setVisibility(View.VISIBLE);

                        captureImageAssetTrackingDetailAdapter.notifyDataSetChanged();
                    }
                } else {
                    setResultCancelled();
                }
                break;
            case 102:
                if (resultCode == RESULT_OK) {
                    Uri imageUri = data.getData();
                    try {
                        int pos = imgList.size() - 1;
                        imgList.remove(pos);
                        Bitmap bitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(),
                                imageUri);
                        bitmap = getResizedBitmap(bitmap, 1024);
//                        bitmap = rotateImage(bitmap, 90);
                        //        captureImageMerchandisingArrayListList.remove(captureImageMerchandisingArrayListList.size() - 1);
                        CaptureImageAssetTrackingArrayList model = new CaptureImageAssetTrackingArrayList();
                        model.setImage(bitmap);
                        imgList.add(model);

                            Bitmap icon = BitmapFactory.decodeResource(getApplicationContext().getResources(),
                                    R.drawable.addimage);
                        CaptureImageAssetTrackingArrayList model1 = new CaptureImageAssetTrackingArrayList();
                            model1.setImage(icon);
                            imgList.add(model1);


                        captureImageAssetTrackingDetailAdapter.notifyDataSetChanged();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                } else {
                    setResultCancelled();
                }
                break;
            default:
                setResultCancelled();
        }
    }


    @Override
    public void captureImage() {
        AskPermission();
    }

    @Override
    public void showImage(int pos) {
        try {
            ShowImageDialogFragment showImageDialogFragment = new ShowImageDialogFragment();
            Bundle bundle = new Bundle();
            CaptureImageAssetTrackingArrayList list = imgList.get(pos);
            Bitmap imageBitmap = list.getImage();
            ByteArrayOutputStream stream = new ByteArrayOutputStream();
            imageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
            byte[] byteArray = stream.toByteArray();
            bundle.putByteArray("image", byteArray);
            showImageDialogFragment.setArguments(bundle);
            showImageDialogFragment.show(getSupportFragmentManager(), "showImage");
        }
        catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
        }
    }

    @Override
    public void deleteImage(int pos) {
        try {
//        imgList.remove(pos);
//       // btnSubmit.setVisibility(View.VISIBLE);
//        captureImageAssetTrackingDetailAdapter.notifyDataSetChanged();
            imgList.remove(pos);
            captureImageAssetTrackingDetailAdapter.notifyDataSetChanged();
        }
        catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
        }
    }


    @Override
    public void finishAll() {
        finish();
    }

    @Override
    public void cancelData() {
        try {
            Bitmap icon = BitmapFactory.decodeResource(getApplicationContext().getResources(),
                    R.drawable.addimage);
            CaptureImageAssetTrackingArrayList model = new CaptureImageAssetTrackingArrayList();
            model.setImage(icon);
            imgList.add(model);
        }
        catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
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

    @Override
    public void SaveDataCash(String payType, String subTotal) {

    }

    @Override
    public void SaveDataConfirm(String Comment, String amount, Bitmap img, Bitmap imgReceipt, String PaymentType,String Status_type,String actionType) {
        try {
//            checkLocationPermission();
//            setLocationListener();
            LocationDBModel geoData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());
            if(!progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            int pKey = 0;
            int OrderID = 0;
            SalesHeaderDataModel chmodel = new SalesHeaderDataModel();
//
//            ByteArrayOutputStream stream = new ByteArrayOutputStream();
//            img.compress(Bitmap.CompressFormat.JPEG, 100, stream);
//            byte[] byteArray = stream.toByteArray();
//            img = null;
//            String encoded = Base64.encodeToString(byteArray, Base64.DEFAULT);
//            chmodel.setSignature(encoded);




            actual_end_time=DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM);

            ServiceRequestDetailDataModel model2 = new ServiceRequestDetailDataModel();
            model2.setTransaction_id(transaction_id);
            model2.setCus_ID(customerID);
            model2.setAsset_Name(asset);
            model2.setComplaint_title(complaint);
            model2.setReq_ID(req_ID);
            model2.setRequestNumber(id);
            model2.setRemark(etNtb.getText().toString().trim());
            model2.setSelectedValue(selectedValue);
            model2.setSelectedWarranty(selectedValueWaranty);
            model2.setWorkingStatus(spReasonList.get(reason.getSelectedItemPosition()).getName());
            model2.setStatus(Status_type);
            model2.setRemarkAt(etRemarkAT.getText().toString().trim());
            model2.setActionType(actionType);
            model2.setJobId(jobId);
            model2.setActualStartTime(LoginSharedPref.getStartTime());
            model2.setActualEndTime(actual_end_time);
            ByteArrayOutputStream stream = new ByteArrayOutputStream();
            img.compress(Bitmap.CompressFormat.JPEG, 100, stream);
            byte[] byteArray = stream.toByteArray();
            img = null;
            String encoded = Base64.encodeToString(byteArray, Base64.DEFAULT);
            model2.setSignature(encoded);
            int pkey =  ServiceJobHeaderNewTableAdapter.insertAllServiceJobData(model2);
            ServiceJobTableAdapter.deleteOneRecord(transaction_id,customerID,req_id);


//            ServiceJobHeaderTableAdapter.updateStatus(req_id, "Resolved");
            service_img_list = ServiceJobImageTableAdapter.getListOfImage(customerID, transaction_id, req_id);
            for (int j = 0; j < service_img_list.size(); j++) {
                CaptureImageAssetTrackingArrayList modelimg = new CaptureImageAssetTrackingArrayList();
                modelimg.setHeadId(String.valueOf(pkey));
                modelimg.setTransaction_id(transaction_id);
                modelimg.setReqId(req_id);
                modelimg.setCusID(customerID);
//                    ByteArrayOutputStream stream = new ByteArrayOutputStream();
//                    service_img_list.get(j).getImage().compress(Bitmap.CompressFormat.JPEG, 100, stream);
//                    byte[] byteArray = stream.toByteArray();
                modelimg.setImages(service_img_list.get(j).getImage());
                modelimg.setJobId(jobId);
                ServiceJobImageNewTableAdapter.insertAllServiceJobImage(modelimg);
            }
            service_img_list = ServiceJobImageTableAdapter.getListOfImage(customerID, transaction_id, req_id);
            for (int j = 0; j < service_img_list.size(); j++) {
                CaptureImageAssetTrackingArrayList modelimg = new CaptureImageAssetTrackingArrayList();
                modelimg.setHeadId(String.valueOf(pkey));
                modelimg.setTransaction_id(transaction_id);
                modelimg.setReqId(req_id);
                modelimg.setCusID(customerID);
                modelimg.setJobId(jobId);
//                    ByteArrayOutputStream stream = new ByteArrayOutputStream();
//                    service_img_list.get(j).getImage().compress(Bitmap.CompressFormat.JPEG, 100, stream);
//                    byte[] byteArray = stream.toByteArray();
                modelimg.setImages(service_img_list.get(j).getImage());
                ServiceJobImageNewTableAdapter.insertAllServiceJobImage(modelimg);
            }
            ServiceJobImageTableAdapter.deleteRecord();
//            ServiceJobHeaderTableAdapter.updateStatus(req_id, Status_type);
        //    finish();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }

            Intent intent = new Intent(getApplicationContext(), ServiceJobHeaderActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
            intent.putExtra("EXIT", true);
            intent.putExtra("customer_id", customerID);
            intent.putExtra("transaction_id", transaction_id);
            startActivity(intent);
            finish();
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
}
