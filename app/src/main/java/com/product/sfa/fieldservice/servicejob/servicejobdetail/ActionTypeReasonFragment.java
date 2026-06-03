package com.product.sfa.fieldservice.servicejob.servicejobdetail;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;

import androidx.fragment.app.FragmentTransaction;

import android.util.Base64;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.Spinner;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.ServiceJobSummaryListener;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartReasonFragment.ReasonModel;
import com.product.sfa.fieldservice.servicejob.InvoiceServiceChargeTableAdapter;
import com.product.sfa.fieldservice.servicejob.InvoiceSummaryServiceJobActivity;
import com.product.sfa.fieldservice.servicejob.ServiceJobSummaryCommentDialogFragment;
import com.product.sfa.fieldservice.servicejob.itemparts.SalesTransactionHeaderServiceJobTableAdapter;
import com.product.sfa.fieldservice.servicejob.servicecharge.ServiceChargeArrayList;
import com.product.sfa.fieldservice.servicejob.servicecharge.ServiceChargeTempTableAdapter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandisingothers.customerActivity.CaptureImageAssetTrackingArrayList;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customtoast.CustomToast;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;

import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderServiceJobTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LocationTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewRequiredPartsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.RequiredPartsDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ServiceJobHeaderNewTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ServiceJobHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ServiceJobImageNewTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ServiceJobImageTableAdapter;

import com.product.sfa.utils.sqlite.model.LocationDBModel;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ImageDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;

import javax.annotation.Nullable;

public class ActionTypeReasonFragment extends DialogFragmentChild implements ServiceJobSummaryListener,CustomAlertDialog.OnAlertButtonClickListeners {
    Button btnCancel, btnConfirm;
    View view;
    Spinner spActionType;
    SpinnerAdapter spActionTypeAdapter;
    ArrayList<SpinnerDataModel> spActionTypeList;
    Context mContext;
    ProgressBar progressBar;
    TextView tv_label_no_transaction_reason;
    ActionTypeListener listener;
    String Type,reasonType, message, transaction_count, customer_name, isSch,customer_arabic;
    String jobId,customer_id,transaction_id,reqId, isPage="",serviceType,warranty,asset,complaint,remark,remarkAt,
            date,id,imgs,asst_id,assetCode,workingStatusId,workingStatusName,remarkService,isApproval,asset_name,asset_serial_no;
    private ArrayList<ImageDataModel> service_img_list = new ArrayList<>();
    int selectedReasonPos = -1;
    LanguageManager languageManager;
    private LogFile logFile;
    private ArrayList<SalesDetailDataModel> required_parts_list = new ArrayList<>();

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        languageManager = new LanguageManager(mContext);
    }

    public void onStart() {
        super.onStart();
        listener = (ActionTypeListener) mContext;
        Dialog dialog = getDialog();
        if (dialog != null) {
            Window window = dialog.getWindow();
            if (window != null) {
                window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            }
        }
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
//        ARCollectionHeaderTableAdapter.init(mContext);
//        NewPreviousReturnHeaderTableAdapter.init(mContext);
        NewCollectionHeaderTableAdapter.init(mContext);
        SalesTransactionHeaderServiceJobTableAdapter.init(mContext);
        LocationTableAdapter.init(mContext);
        NewRequiredPartsTableAdapter.init(mContext);
        RequiredPartsDetailTableAdapter.init(mContext);
        ServiceJobHeaderNewTableAdapter.init(mContext);
        ServiceJobHeaderTableAdapter.init(mContext);
        ServiceJobImageNewTableAdapter.init(mContext);
        ServiceJobImageTableAdapter.init(mContext);

        CustomerVisitStatusTableAdapter.init(mContext);
        Bundle bundle = getArguments();
        if (bundle != null) {
            reasonType = bundle.getString("reasonType");
            customer_id = bundle.getString("customer_id");
            transaction_id = bundle.getString("transaction_id");
            reqId = bundle.getString("req_id");
            isPage = bundle.getString("isPage");
            serviceType = bundle.getString("serviceType");
            warranty = bundle.getString("warranty");
            asset = bundle.getString("asset_name");
            asset_name = bundle.getString("asset_name");
            asset_serial_no = bundle.getString("asset_serial_no");
            complaint = bundle.getString("complaint_name");
            remark = bundle.getString("remark");
            date = bundle.getString("date");
            id = bundle.getString("reqNumber");
            imgs = bundle.getString("img");
            asst_id = bundle.getString("asset_id");
            assetCode = bundle.getString("asset_code");
            workingStatusId = bundle.getString("workingStatusId");
            workingStatusName = bundle.getString("workingStatusName");
            jobId = bundle.getString("job_id");
            remarkAt = bundle.getString("remarkAT");
            remarkService = bundle.getString("remark_service");
            isApproval = bundle.getString("IsApproval");
        }
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("transaction_id", transaction_id);
        outState.putString("req_id", reqId);
        outState.putString("isPage", isPage);
        outState.putString("serviceType", serviceType);
        outState.putString("warranty", warranty);
        outState.putString("asset_name", asset);
        outState.putString("asset_name", asset_name);
        outState.putString("asset_serial_no", asset_serial_no);
        outState.putString("complaint_name", complaint);
        outState.putString("remark", remark);
        outState.putString("date", date);
        outState.putString("reqNumber", id);
        outState.putString("img", imgs);
        outState.putString("asset_id", asst_id);
        outState.putString("asset_code", assetCode);
        outState.putString("workingStatusId", workingStatusId);
        outState.putString("workingStatusName", workingStatusName);
        outState.putString("job_id", jobId);
        outState.putString("remarkAT", remarkAt);
        outState.putString("remark_service", remarkService);
        outState.putString("IsApproval", isApproval);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment

        view = inflater.inflate(R.layout.fragment_action_type_reason, container, false);
        ReasonTableAdapter.init(mContext);
        spActionTypeList = new ArrayList<>();
        spActionType = view.findViewById(R.id.sp_no_transaction_reason_fragment);
        btnCancel = view.findViewById(R.id.btn_cancel_no_transaction_reason_fragment);
        btnConfirm = view.findViewById(R.id.btn_confirm_no_transaction_reason_fragment);
        tv_label_no_transaction_reason = view.findViewById(R.id.tv_label_no_transaction_reason);
        if (logFile == null)
            logFile = new LogFile(mContext);
        progressBar = new ProgressBar(getActivity());
       // tv_label_no_transaction_reason.setText(message);


        btnCancel.setOnClickListener(v -> {
            listener.cancelData();
            dismiss();
        });
        btnConfirm.setOnClickListener(v -> {

            if(spActionTypeList.get(spActionType.getSelectedItemPosition()).getId().equals("0")){
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_action_type), getResources().getString(R.string.ok), "", "exit","");
            }
            else {
                String pKeyCount = SalesTransactionHeaderServiceJobTableAdapter.getSingleIdServiceJob(transaction_id, customer_id);

                String pKeyCount2 = ServiceChargeTempTableAdapter.isDataExist(customer_id);
                int pKey2 = 0;

                String invseq= RouteTableAdapter.GetNextInvSequence();
                String invoiceNumber = "INV_"+ LoginSharedPref.getRouteCode()+"_"+invseq;

                if (Integer.parseInt(pKeyCount) == 0 && Integer.parseInt(pKeyCount2)>0)
                {
                    LocationDBModel geoData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());
                    SalesHeaderDataModel chmodel = new SalesHeaderDataModel();
                    chmodel.setTransactionID(transaction_id);
                    chmodel.setCusId(customer_id);
                    chmodel.setUsrId(LoginSharedPref.getUsrId());
                    chmodel.setGeoCode(geoData.getLatLong());
                    chmodel.setGeoName(geoData.getAddress());
                    chmodel.setJobId(jobId);
                    chmodel.setRemarks("");
                    chmodel.setSignature(null);
                    chmodel.setSaleNumber(invoiceNumber);

                    CheckNetworkStatus status = new CheckNetworkStatus(getContext());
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
                    confirmDialog.setArguments(bundle);
                    FragmentTransaction transaction = getChildFragmentManager().beginTransaction();
                    confirmDialog.show(transaction, "New_Dialog_Fragment");
                }

                else if (Integer.parseInt(pKeyCount) > 0) {
                    Intent intent = new Intent(getContext(), InvoiceSummaryServiceJobActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("req_id", reqId);
                    intent.putExtra("isPage", "takeAction");
                    intent.putExtra("serviceType", serviceType);
                    intent.putExtra("warranty", warranty);
                    intent.putExtra("asset_name", asset);
                    intent.putExtra("asset_name", asset_name);
                    intent.putExtra("asset_serial_no", asset_serial_no);
                    intent.putExtra("complaint_name", complaint);
                    intent.putExtra("remark", remark);
                    intent.putExtra("img", imgs);
                    intent.putExtra("reqNumber", id);
                    intent.putExtra("asset_id", asst_id);
                    intent.putExtra("asset_code", assetCode);
                    intent.putExtra("date", date);
                    intent.putExtra("job_id", jobId);
                    intent.putExtra("workingStatusId", workingStatusId);
                    intent.putExtra("workingStatusName", workingStatusName);
                    intent.putExtra("remarkAT", remarkAt);
                    intent.putExtra("remark_service", remarkService);
                    intent.putExtra("IsApproval", isApproval);
                    intent.putExtra("actionType", spActionTypeList.get(spActionType.getSelectedItemPosition()).getId());
                    startActivity(intent);
                    dismiss();
                }
                else {
//                    saveConfirmedData();

                    ServiceJobSummaryCommentDialogFragment confirmDialog = new ServiceJobSummaryCommentDialogFragment();
                    Bundle bundle = new Bundle();
                    bundle.putString("amount", "0.00");
                    bundle.putString("isImageSet", "N");
                    bundle.putString("isPage", isPage);
                    bundle.putString("payment_type", " ");
                    bundle.putString("Status_type", " Action Taken");
                    bundle.putString("actionType", spActionTypeList.get(spActionType.getSelectedItemPosition()).getId());
                    confirmDialog.setArguments(bundle);
                    FragmentTransaction transaction = getChildFragmentManager().beginTransaction();
                    confirmDialog.show(transaction, "New_Dialog_Fragment");

                }
            }
//            if (reasonType.equals("S")) {
//                notScheduleStarting();
//            } else if (reasonType.equals("M") || reasonType.equals("B") || reasonType.equals("G")) {
//                manualStarting();
//            }
//            else if(reasonType.equals("LR")){
//                LoadinRejection();
//            }
        });

        spActionType.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedReasonPos = position;
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

        setSpinnerCategory();

        return view;
    }



    private void setSpinnerCategory() {
//        ArrayList<ReasonModel> sections = ReasonTableAdapter.getAllReason(Type);
//        for (int i = 0; i < sections.size(); i++) {
//            SpinnerDataModel model = new SpinnerDataModel();
//            if(languageManager.getLang().equals("en")) {
//                model.setName(sections.get(i).getReason());
//            }else if(languageManager.getLang().equals("ar")){
//                model.setName(sections.get(i).getArabicReason());
//            }
//            model.setId(sections.get(i).getId());
//            spActionTypeList.add(model);
//        }
//        spActionTypeAdapter = new SpinnerAdapter(getContext(), spActionTypeList);
//        spActionType.setAdapter(spActionTypeAdapter);

        spActionTypeList.clear();
        spActionTypeList = new ArrayList<>();
        ArrayList<ReasonModel> location = ReasonTableAdapter.getAllReason("AT");

        SpinnerDataModel dataModel = new SpinnerDataModel();
        dataModel.setId("0");
        dataModel.setName(getResources().getString(R.string.select_action_type));
        spActionTypeList.add(dataModel);

        for (int i = 0; i < location.size(); i++) {
            SpinnerDataModel data = new SpinnerDataModel();
            data.setId(location.get(i).getId());
            data.setName(location.get(i).getReason());
            spActionTypeList.add(data);
        }

        spActionTypeAdapter = new com.product.sfa.utils.spinner.SpinnerAdapter(getContext(), spActionTypeList);
        spActionType.setAdapter(spActionTypeAdapter);
    }
    private void saveConfirmedData() {
        try {

//                int pos = imgList.size() - 1;
//                imgList.remove(pos);

            ServiceRequestDetailDataModel model2 = new ServiceRequestDetailDataModel();
            model2.setTransaction_id(transaction_id);
            model2.setCus_ID(customer_id);
            model2.setAsset_Name(asset);
            model2.setComplaint_title(complaint);
            model2.setReq_ID(reqId);
            model2.setRequestNumber(id);
            model2.setRemark(remarkService);
            model2.setSelectedValue(serviceType);
            model2.setSelectedWarranty(warranty);
            model2.setWorkingStatus(workingStatusName);
            model2.setStatus("Action Taken");
            model2.setRemarkAt(remarkAt);
            model2.setJobId(jobId);
            model2.setActionType(spActionTypeList.get(spActionType.getSelectedItemPosition()).getId());
            String   actual_end_time=DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM);
            model2.setActualStartTime(LoginSharedPref.getStartTime());
            model2.setActualEndTime(actual_end_time);
            int pkey =  ServiceJobHeaderNewTableAdapter.insertAllServiceJobData(model2);

            ArrayList<SalesDetailDataModel> model = new ArrayList<>();
            required_parts_list = RequiredPartsDetailTableAdapter.getRequiredPartsDataInvoice(transaction_id,customer_id,reqId);
            for (int i = 0; i < required_parts_list.size(); i++) {

                SalesDetailDataModel list = new SalesDetailDataModel();
                list.setCld_itm_id(required_parts_list.get(i).getCld_itm_id());
                list.setH_uom_qty(required_parts_list.get(i).getH_uom_qty());
                list.setH_uom_id(required_parts_list.get(i).getH_uom_id());
                list.setCld_clr_id(String.valueOf(pkey));
                list.setH_uom_name("");
                list.setReq_id(reqId);
                list.setRemarks(required_parts_list.get(i).getRemarks());
                list.setTransactionId(transaction_id);
                list.setCusId(customer_id);
                list.setJobId(jobId);
                model.add(list);
            }

            NewRequiredPartsTableAdapter.insertAllSalesDetails(model);
            RequiredPartsDetailTableAdapter.deleteRecord();

            if (logFile != null) {
                logFile.generateHeadLineLog("Invoice data");

                logFile.generateKeyValueLog("CustomerID", customer_id);
                logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
                logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
                logFile.generateKeyValueLog("Status", "success");

                String head = "\n\t" + "ItemId"  + "   " + "CaseQty";
                logFile.generateValueLog(head);
                for (int i = 0; i < required_parts_list.size(); i++) {
                    if ((!(required_parts_list.get(i).getH_uom_qty().equals("0")))) {
                        String value = " " + required_parts_list.get(i).getCld_itm_id() +
                                required_parts_list.get(i).getH_uom_qty();
                        logFile.generateValueLog(value);
                    }
                }
            }
            //ServiceJobTableAdapter.deleteOneRecord(transaction_id,customer_id,reqId);

//            ServiceJobHeaderTableAdapter.updateStatus(req_ID, "Resolved");
            service_img_list = ServiceJobImageTableAdapter.getListOfImage(customer_id, transaction_id, reqId);
            for (int j = 0; j < service_img_list.size(); j++) {
                CaptureImageAssetTrackingArrayList modelimg = new CaptureImageAssetTrackingArrayList();
                modelimg.setHeadId(String.valueOf(pkey));
                modelimg.setTransaction_id(transaction_id);
                modelimg.setReqId(reqId);
                modelimg.setCusID(customer_id);
                modelimg.setImages(service_img_list.get(j).getImage());
                modelimg.setJobId(jobId);
                ServiceJobImageNewTableAdapter.insertAllServiceJobImage(modelimg);
            }

            ServiceJobHeaderTableAdapter.updateStatus(reqId, "Action Taken");
            listener.finishAll();
           dismiss();
        }
        catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
        }
    }




    private void customToastCall(String msg, Boolean isError, int time) {
        new CustomToast.Builder()
                .with(getActivity())
                .isError(isError)
                .setDescription(msg)
                .setGravity(Gravity.CENTER)
                .setDuration(time)
                .show();
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(mContext)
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
    public void SaveDataCash(String payType, String subTotal) {

    }

    @Override
    public void SaveDataConfirm(String Comment, String amount, Bitmap img, Bitmap imgReceipt, String PaymentType,String Status_type,String actionType) {
        try {
//            checkLocationPermission();
//            setLocationListener();
            LocationDBModel geoData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());

//            progressBar.setCancelable(false);
//            progressBar.show();
            int pKey = 0;
            int OrderID = 0;
            SalesHeaderDataModel chmodel = new SalesHeaderDataModel();

            ByteArrayOutputStream stream = new ByteArrayOutputStream();
            img.compress(Bitmap.CompressFormat.JPEG, 100, stream);
            byte[] byteArray = stream.toByteArray();
            img = null;
            String encoded = Base64.encodeToString(byteArray, Base64.DEFAULT);
            chmodel.setSignature(encoded);




            ServiceRequestDetailDataModel model2 = new ServiceRequestDetailDataModel();
            model2.setTransaction_id(transaction_id);
            model2.setCus_ID(customer_id);
            model2.setAsset_Name(asset);
            model2.setComplaint_title(complaint);
            model2.setReq_ID(reqId);
            model2.setRequestNumber(id);
            model2.setRemark(remarkService);
            model2.setSelectedValue(serviceType);
            model2.setSelectedWarranty(warranty);
            model2.setWorkingStatus(workingStatusName);
            model2.setStatus(Status_type);
            model2.setRemarkAt(remarkAt);
            model2.setJobId(jobId);
            model2.setActionType(actionType);
            String   actual_end_time=DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM);
            model2.setActualStartTime(LoginSharedPref.getStartTime());
            model2.setActualEndTime(actual_end_time);
            int pkey =  ServiceJobHeaderNewTableAdapter.insertAllServiceJobData(model2);

            ArrayList<SalesDetailDataModel> model = new ArrayList<>();
            required_parts_list = RequiredPartsDetailTableAdapter.getRequiredPartsDataInvoice(transaction_id,customer_id,reqId);
            for (int i = 0; i < required_parts_list.size(); i++) {

                SalesDetailDataModel list = new SalesDetailDataModel();
                list.setCld_itm_id(required_parts_list.get(i).getCld_itm_id());
                list.setH_uom_qty(required_parts_list.get(i).getH_uom_qty());
                list.setH_uom_id(required_parts_list.get(i).getH_uom_id());
                list.setCld_clr_id(String.valueOf(pkey));
                list.setH_uom_name("");
                list.setReq_id(reqId);
                list.setRemarks(required_parts_list.get(i).getRemarks());
                list.setTransactionId(transaction_id);
                list.setCusId(customer_id);
                list.setJobId(jobId);
                model.add(list);
            }

            NewRequiredPartsTableAdapter.insertAllSalesDetails(model);
            RequiredPartsDetailTableAdapter.deleteRecord();

            if (logFile != null) {
                logFile.generateHeadLineLog("Invoice data");

                logFile.generateKeyValueLog("CustomerID", customer_id);
                logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
                logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
                logFile.generateKeyValueLog("Status", "success");

                String head = "\n\t" + "ItemId"  + "   " + "CaseQty";
                logFile.generateValueLog(head);
                for (int i = 0; i < required_parts_list.size(); i++) {
                    if ((!(required_parts_list.get(i).getH_uom_qty().equals("0")))) {
                        String value = " " + required_parts_list.get(i).getCld_itm_id() +
                                required_parts_list.get(i).getH_uom_qty();
                        logFile.generateValueLog(value);
                    }
                }
            }
            //ServiceJobTableAdapter.deleteOneRecord(transaction_id,customer_id,reqId);

//            ServiceJobHeaderTableAdapter.updateStatus(req_ID, "Resolved");
            service_img_list = ServiceJobImageTableAdapter.getListOfImage(customer_id, transaction_id, reqId);
            for (int j = 0; j < service_img_list.size(); j++) {
                CaptureImageAssetTrackingArrayList modelimg = new CaptureImageAssetTrackingArrayList();
                modelimg.setHeadId(String.valueOf(pkey));
                modelimg.setTransaction_id(transaction_id);
                modelimg.setReqId(reqId);
                modelimg.setCusID(customer_id);
                modelimg.setImages(service_img_list.get(j).getImage());
                modelimg.setJobId(jobId);
                ServiceJobImageNewTableAdapter.insertAllServiceJobImage(modelimg);
            }

            ServiceJobHeaderTableAdapter.updateStatus(reqId, "Action Taken");
            listener.finishAll();
            dismiss();


        }
        catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
        }
    }

}