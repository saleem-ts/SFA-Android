package com.product.sfa.actionhistory.FieldServiceActionHistory.AHServiceRequest.AHServiceRequestDetail;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.actionhistory.FieldServiceActionHistory.AHServiceRequest.ServiceRequestDataModel;
import com.product.sfa.fieldservice.servicerequest.servicerequestdetail.ServiceRequestAssignedAdapter;
import com.product.sfa.fieldservice.servicerequest.servicerequestdetail.ServiceRequestDetailAdapter;
import com.product.sfa.fieldservice.servicerequest.servicerequestdetail.TroubleshootAdapter;
import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.ServiceRequestHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerComplaintsTypeTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ServiceRequestMasterTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;
import com.squareup.picasso.Picasso;

import java.io.ByteArrayInputStream;
import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetAHSelectServiceRequestDetailPHP;
import static com.product.sfa.utils.volley.Constants.GetAHSelectServiceRequestDetailRequestKeys;
import static com.product.sfa.utils.volley.Constants.GetAHSelectServiceRequestDetailTag;
import static com.product.sfa.utils.volley.Constants.GetServiceRequestHeaderAHKeys;
import static com.product.sfa.utils.volley.Constants.GetServiceRequestHeaderAHPHP;
import static com.product.sfa.utils.volley.Constants.GetServiceRequestHeaderAHTag;
import static com.product.sfa.utils.volley.Constants.GetServiceRequestsDetailKeys;
import static com.product.sfa.utils.volley.Constants.GetServiceRequestsDetailPHP;
import static com.product.sfa.utils.volley.Constants.GetServiceRequestsDetailTag;
import static com.product.sfa.utils.volley.Constants.GetServiceTroubleShootsKeys;
import static com.product.sfa.utils.volley.Constants.GetServiceTroubleShootsTag;

public class AHServiceRequestDetailActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack {
    RelativeLayout rlAddServiceDetail,rlTroubleshoot,rlBack,rlTroubleshootPointsServiceRequest, rl_assigned;
    TextView tvActivityTitle, tvServiceRequestDate,tvServiceRequestItem,tvAssetType,
            tvServiceRequestStatus,tvServiceRequestComplaint,tvServiceRequestComplaintDesc,
            tvServiceRequestComment,tvServiceRequestCommentDesc,tvServiceRequestImages,tvRespondedDate,tv_nodata,tvSerialNo,tvComplaintType,
     tvTroubleshootHead,tvServiceRequestTroubleshootPoint1,tvServiceRequestTroubleshootPoint2,
            tvServiceRequestTroubleshootPoint3,tvServiceRequestTroubleshootPoint4,
            tvServiceRequestTroubleshootPoint5, tvAssignedRoute, tvAssignedDate;
   LinearLayout llStatus,llLinDivider;
   RecyclerView rvServiceRequestImages,rvTroubleShoot,rvAssigned;
   ImageView ivNotification1, ivNotification2, ivNotification3, ivNotification4, ivNotification5;
    View ablCustomerSelection,view3;
    private AHServiceRequestDetailAdapter serviceRequestDetailAdapter;
    LinearLayoutManager layoutManager;
    private ArrayList<CaptureImageAssetTrackingArrayList> serviceRequestDetailModel = new ArrayList<>();
    private ArrayList<CaptureImageAssetTrackingArrayList> troubleShootData = new ArrayList<>();
    private ArrayList<CaptureImageAssetTrackingArrayList> assignedData = new ArrayList<>();
    public ProgressBar progressBar;
    LanguageManager languageManager;


    int[] img={R.drawable.sales};
    String troubleshoot_id, asset_type, date, complaint,comment, ServiceRequestTroubleshootPoint1,
            AssignedRoute, AssignedDate,status,DateTime, seqNo,assetCode,compId,remark,serialNum,complaintType,assettype,ServiceReqId;
    String[] trnidsplit;
    ArrayList<CaptureImageAssetTrackingArrayList> addedRequestData;
    TroubleshootAdapter troubleshootAdapter;
    ServiceRequestAssignedAdapter serviceRequestAssignedAdapter;

    private boolean isLoopExecuted = false;

    String image = "";
    String mode = "";



    private void getIntentValues() {
        if (getIntent().hasExtra("troubleshoot_id")) {
            troubleshoot_id = getIntent().getStringExtra("troubleshoot_id");
            trnidsplit= troubleshoot_id.split(",");
            status = getIntent().getStringExtra("status");
            AssignedRoute = getIntent().getStringExtra("AssignedRoute");
            AssignedDate = getIntent().getStringExtra("AssignedDate");
            DateTime = getIntent().getStringExtra("DateTime");
            seqNo = getIntent().getStringExtra("seqNo");
            assetCode = getIntent().getStringExtra("assetCode");
            compId = getIntent().getStringExtra("compId");
            remark = getIntent().getStringExtra("remark");
            serialNum = getIntent().getStringExtra("serialNum");
            complaintType = getIntent().getStringExtra("complaintType");
            assettype = getIntent().getStringExtra("assettype");
            ServiceReqId = getIntent().getStringExtra("ServiceReqId");
        } else {
            throw new RuntimeException("No troubleshoot_id has been send via intent");
        }

    }



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            CustomerComplaintsTypeTableAdapter.init(this);
            ServiceRequestHeaderTableAdapter.init(this);
            ServiceRequestMasterTableAdapter.init(this);
            setContentView(R.layout.activity_a_h_service_request_detail);
            getIntentValues();
            cast();
            initValuesToViews();
            initRecyclerView();
            getServiceReqData();
            listener();
    //        getRespondedAssignedData();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }
    private void cast(){
    ablCustomerSelection = findViewById(R.id.abl_customer_selection);
    rlBack = findViewById(R.id.rl_back);
    tvActivityTitle = findViewById(R.id.tv_activity_title);
    rlAddServiceDetail = findViewById(R.id.rl_add_service_detail);
    rlTroubleshoot = findViewById(R.id.rl_troubleshoot);
    tvSerialNo=findViewById(R.id.tv_service_request_serial_no);
    tvComplaintType=findViewById(R.id.tv_service_request_complaint_type_desc);
    tvAssetType = findViewById(R.id.tv_service_asset_type_desc);
    tvServiceRequestDate = findViewById(R.id.tv_service_request_date);
    tvServiceRequestItem = findViewById(R.id.tv_service_request_item);
    tvServiceRequestStatus = findViewById(R.id.tv_service_request_status);
    tvServiceRequestComplaint = findViewById(R.id.tv_service_request_complaint);
    tvServiceRequestComplaintDesc = findViewById(R.id.tv_service_request_complaint_title_desc);
    tvServiceRequestComment = findViewById(R.id.tv_service_request_comments);
    tvServiceRequestCommentDesc = findViewById(R.id.tv_service_request_comments_desc);
    tvServiceRequestImages = findViewById(R.id.tv_service_request_images);
    tvTroubleshootHead = findViewById(R.id.tv_troubleshoot_head);
    tvServiceRequestTroubleshootPoint1 = findViewById(R.id.tv_service_request_troubleshoot_point1);
    tvServiceRequestTroubleshootPoint2 = findViewById(R.id.tv_service_request_troubleshoot_point2);
    tvRespondedDate = findViewById(R.id.tv_responded_date);
        tv_nodata = findViewById(R.id.tv_nodata);
    tvServiceRequestTroubleshootPoint3 = findViewById(R.id.tv_service_request_troubleshoot_point3);
    tvServiceRequestTroubleshootPoint4 = findViewById(R.id.tv_service_request_troubleshoot_point4);
    tvServiceRequestTroubleshootPoint5 = findViewById(R.id.tv_service_request_troubleshoot_point5);
    rlTroubleshootPointsServiceRequest = findViewById(R.id.rl_troubleshoot_points_service_request);
        rl_assigned = findViewById(R.id.rl_assigned);
    tvAssignedRoute = findViewById(R.id.tv_service_request_assigned_point1);
    tvAssignedRoute = findViewById(R.id.tv_service_request_assignedpoint2);
    llStatus = findViewById(R.id.ll_status);
    llLinDivider = findViewById(R.id.ll_lin_divider);
    rvServiceRequestImages = findViewById(R.id.rv_service_request_images);
        ivNotification1 = findViewById(R.id.iv_notification1);
        ivNotification2 = findViewById(R.id.iv_notification2);
        ivNotification3 = findViewById(R.id.iv_notification3);
        ivNotification4 = findViewById(R.id.iv_notification4);
        ivNotification5= findViewById(R.id.iv_notification5);
        view3= findViewById(R.id.view3);
        progressBar = new ProgressBar(this);
        languageManager = new LanguageManager(this);

    }
    private void listener() {
        rlBack.setOnClickListener(view -> {
            finish();
        });

    }
    private void initValuesToViews(){
        tvActivityTitle.setText(R.string.AH_Service_Request_detail);
        tvServiceRequestDate.setText(DateTime);
//        tvServiceRequestStatus.setText(status);
        tvServiceRequestItem.setText(assetCode);
        tvServiceRequestTroubleshootPoint1.setText(ServiceRequestTroubleshootPoint1);
        tvSerialNo.setText(assetCode);
        tvComplaintType.setText(compId);
        tvAssetType.setText(assettype);
        if(status.equals("OP")){
            tvServiceRequestStatus.setText(R.string.open);
        }
        else if(status.equals("RS")){
            tvServiceRequestStatus.setText(R.string.Resolved);
        }
        else if(status.equals("AS")){
            tvServiceRequestStatus.setText(R.string.assigned);
        }
        else if(status.equals("AT")){
            tvServiceRequestStatus.setText(R.string.Action_Taken);
        }

//        image = ServiceRequestHeaderTableAdapter.getHeaderId(seqNo);
//        if(image.length() > 0){
//            temImageData();
//        }else {
//            masterImgData();
//        }

        if(status.equals("Assigned")){
            mode = "AS";
        }else if(status.equals("Responded")){
            mode = "RP";
        }

//        addedRequestData = new ArrayList<>();
//        addedRequestData.addAll(ServiceRequestHeaderTableAdapter.getSingleActivityData(seqNo));
        tvServiceRequestCommentDesc.setText(remark);
        if (languageManager.getLang().equals("en")) {

            tvServiceRequestComplaintDesc.setText(CustomerComplaintsTypeTableAdapter.getSingleComplaintName(compId));
        }else{
            tvServiceRequestComplaintDesc.setText(CustomerComplaintsTypeTableAdapter.getSingleComplaintNameAr(compId));

        }
//        if(status.equals("Created")){
//            llLinDivider.setVisibility(View.GONE);
//            rlTroubleshoot.setVisibility(View.GONE);
//        }else if(status.equals("Responded")){
//            llLinDivider.setVisibility(View.VISIBLE);
//            rlTroubleshoot.setVisibility(View.VISIBLE);
//        }

//        if (status.equals("Assigned")){
//            rl_assigned.setVisibility(View.VISIBLE);
//            tvAssignedRoute.setText(AssignedRoute);
//            tvAssignedDate.setText(AssignedDate);
//            rlTroubleshoot.setVisibility(View.VISIBLE);
//        }
//        else{
//            rl_assigned.setVisibility(View.GONE);
//        }

    }
    private void initRecyclerView() {
        layoutManager = new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false);
       rvServiceRequestImages.setLayoutManager(layoutManager);
        serviceRequestDetailAdapter = new AHServiceRequestDetailAdapter(serviceRequestDetailModel, this);
        rvServiceRequestImages.setAdapter(serviceRequestDetailAdapter);

        rvTroubleShoot = findViewById(R.id.rv_troubleshoot);
        rvTroubleShoot.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        troubleshootAdapter = new TroubleshootAdapter(this, troubleShootData);
        rvTroubleShoot.setAdapter(troubleshootAdapter);

        rvAssigned = findViewById(R.id.rv_assigned);
        rvAssigned.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        serviceRequestAssignedAdapter = new ServiceRequestAssignedAdapter(this, assignedData);
        rvAssigned.setAdapter(serviceRequestAssignedAdapter);

    }

    private void temImageData() {

            ArrayList<CaptureImageAssetTrackingArrayList> imgData = ServiceRequestHeaderTableAdapter.getImgData(seqNo);
                 for (int i = 0; i < imgData.size(); i++) {
                     if (imgData.get(i).getImages() != null) {
                         tv_nodata.setVisibility(View.GONE);
                         ByteArrayInputStream imageStream = new ByteArrayInputStream(imgData.get(i).getImages());
                         Bitmap bitmapImage = BitmapFactory.decodeStream(imageStream);
                         CaptureImageAssetTrackingArrayList model12 = new CaptureImageAssetTrackingArrayList();
                         model12.setImage(bitmapImage);
                         model12.setImageUrl("");
                         serviceRequestDetailModel.add(model12);
                     }else {
                         tv_nodata.setVisibility(View.VISIBLE);
                     }
                 }
                 serviceRequestDetailAdapter.notifyDataSetChanged();

    }

    private void masterImgData() {

        ArrayList<CaptureImageAssetTrackingArrayList> imgData = ServiceRequestMasterTableAdapter.getImgData(seqNo);
        for (int i = 0; i < imgData.size(); i++) {
            if (!imgData.get(i).getImageUrl().equals("")) {
                tv_nodata.setVisibility(View.GONE);

                CaptureImageAssetTrackingArrayList model12 = new CaptureImageAssetTrackingArrayList();
                model12.setImage(null);
                model12.setImageUrl(imgData.get(i).getImageUrl());

                serviceRequestDetailModel.add(model12);
            }else {
                tv_nodata.setVisibility(View.VISIBLE);

            }
        }
        serviceRequestDetailAdapter.notifyDataSetChanged();

    }
    private void getServiceReqData() {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {

                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(MyApplication.URLNEW + GetAHSelectServiceRequestDetailPHP)
                        .setTag(GetAHSelectServiceRequestDetailTag)
                        .setListener(this)
                        .setKeys(GetAHSelectServiceRequestDetailRequestKeys)
                        .setValues(new String[]{ServiceReqId})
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
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    public void getTroubleShootdata() {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {

                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl("https://uom-sfa.dev-ts.online/WS/Service/GetServiceTroubleShoots")
                        .setTag(GetServiceTroubleShootsTag)
                        .setListener(this)
                        .setKeys(GetServiceTroubleShootsKeys)
                        .setValues(new String[]{})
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
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    public void getRespondedAssignedData() {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {

                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + GetServiceRequestsDetailPHP)
                        .setListener(this)
                        .setKeys(GetServiceRequestsDetailKeys)
                        .setValues(new String[]{seqNo,mode})
                        .setTag(GetServiceRequestsDetailTag)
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
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }


    public void getItemData() {
        try{
            serviceRequestDetailModel.clear(); // Clear the model first
            ArrayList<CaptureImageAssetTrackingArrayList> list = new ArrayList<>(); // Declare the list outside the loop

            // Assuming trnidsplit is an array of troubleShootId values (e.g., {"1", "2"})
            for (String troubleShootId : trnidsplit) {
                list.addAll(ServiceRequestHeaderTableAdapter.getTroubleShootHeaderData(troubleShootId));
            }

            // Process the data as needed
            for (int i = 0; i < list.size(); i++) {
                CaptureImageAssetTrackingArrayList model = list.get(i);
                asset_type = model.getAsset_type();
                complaint = model.getComplaint();
                date = model.getDate();
                comment = model.getComments();

                // Do something with the data, e.g., add it to your serviceRequestDetailModel
                serviceRequestDetailModel.add(model);
            }

            serviceRequestDetailAdapter.notifyDataSetChanged();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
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
        switch (String.valueOf(tag)) {
            case GetServiceRequestsDetailTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    llLinDivider.setVisibility(View.GONE);
                    rlTroubleshoot.setVisibility(View.GONE);
                    rl_assigned.setVisibility(View.GONE);

                } else {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetServiceRequestsDetailJson,
                            Constants.JSON_ARRAY_RESULT);
                    if ((res[0][0]).equals("") && (res[0][2]).equals("")) {
                        llLinDivider.setVisibility(View.GONE);
                        rlTroubleshoot.setVisibility(View.GONE);
                        rl_assigned.setVisibility(View.GONE);
                    }
                    else if (!(res[0][0]).equals("") && (res[0][2]).equals("")) {
                        llLinDivider.setVisibility(View.VISIBLE);
                        rlTroubleshoot.setVisibility(View.VISIBLE);
                        rl_assigned.setVisibility(View.GONE);
                    }else if ((res[0][0]).equals("") && !(res[0][2]).equals("")) {
                        llLinDivider.setVisibility(View.GONE);
                        rlTroubleshoot.setVisibility(View.GONE);
                        rl_assigned.setVisibility(View.VISIBLE);
                    }
                    else if (!(res[0][0]).equals("") && !(res[0][2]).equals("")) {
                        llLinDivider.setVisibility(View.VISIBLE);
                        rlTroubleshoot.setVisibility(View.VISIBLE);
                        rl_assigned.setVisibility(View.VISIBLE);
                    }

                    if (!isLoopExecuted) {
                        troubleShootData.clear();
                        if (res.length > 0) {
                            String[] troubleshootNames = res[0][5].split(",");
                            tvRespondedDate.setText(res[0][0]);
                            for (String troubleshootName : troubleshootNames) {
                                CaptureImageAssetTrackingArrayList model = new CaptureImageAssetTrackingArrayList();
                                model.setTroubleshootName(troubleshootName.trim());
                                troubleShootData.add(model);
                            }
                            troubleshootAdapter.notifyDataSetChanged();

                            isLoopExecuted = true;
                        }
                    }

                    assignedData.clear();
                    if (res.length > 0) {
                        for (int i = 0; i < res.length; i++) {
                            CaptureImageAssetTrackingArrayList model = new CaptureImageAssetTrackingArrayList();
                            model.setAssignedDate(res[i][3]);
                            model.setAssignedRouteCode(res[i][1]);
                            if (languageManager.getLang().equals("en")) {
                                model.setAssignedRouteName(res[i][2]);}
                            else{
                                model.setAssignedRouteName(res[i][6]);
                               }
                            model.setAssignedToDate(res[i][4]);

                            assignedData.add(model);
                        }
                        serviceRequestAssignedAdapter.notifyDataSetChanged();
                    }
                }
            }
            break;
            case GetAHSelectServiceRequestDetailTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
//                    tvnodata.setVisibility(View.VISIBLE);
//                    serviceRequestAdapter.notifyDataSetChanged();

                } else {

//                    tvnodata.setVisibility(View.GONE);
//                    credList.clear();
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetAHSelectServiceRequestDetailJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {
//                        ServiceRequestDataModel model = new ServiceRequestDataModel();
//                        model.setServiceReqID(res[i][0]);
//                        model.setSnr_Code(res[i][1]);
//                        model.setAst_ID(res[i][2]);
//                        model.setAst_Code(res[i][3]);
//                        model.setAst_Name(res[i][4]);
//                        model.setAtm_ID(res[i][5]);
//                        model.setAtm_Code(res[i][6]);
//                        model.setAtm_Name(res[i][7]);
//                        model.setCreatedDate(res[i][8]);
//                        model.setStatus(res[i][9]);
                        tvComplaintType.setText(res[i][10]);
                        tvServiceRequestComplaintDesc.setText(res[i][2]);
                        tvServiceRequestCommentDesc.setText(res[i][3]);
//                        if (!res[i][12].equals("")) {
//                            Picasso.get().load(String.valueOf(res[i][1])).into(ivImageReciept);
//                            //  ivImageReciept.setImageBitmap(bitmap);
//                        }
                        String[] imageUrlJob = res[i][12].split(",");

                        for (String imageJob : imageUrlJob) {
                            CaptureImageAssetTrackingArrayList model = new CaptureImageAssetTrackingArrayList();
                            model.setImageUrl(imageJob.trim());
                            serviceRequestDetailModel.add(model);
                        }



//                        credList.add(model);
                    }
//                    serviceRequestAdapter.notifyDataSetChanged();
//                    tvServicereqCount.setText(String.valueOf(credList.size()));
                    progressBar.dismiss();
                }
            }
            break;

        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch ((String) tag) {
            case GetServiceRequestsDetailTag: {
                llLinDivider.setVisibility(View.GONE);
                rlTroubleshoot.setVisibility(View.GONE);
                rl_assigned.setVisibility(View.GONE);
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "");
//                progressBar.dismiss();
            }
        }
    }

    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {

    }
}