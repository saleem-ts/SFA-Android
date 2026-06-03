package com.product.sfa.customer.customeroperation.salesjob;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetReturnApprovalItemStatusPHP;
import static com.product.sfa.utils.volley.Constants.GetReturnApprovalItemStatusTag;
import static com.product.sfa.utils.volley.Constants.PostReturnRequestApprovalTag;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.Manifest;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.LocationSettingsResult;
import com.google.android.gms.location.LocationSettingsStatusCodes;
import com.google.android.gms.tasks.OnSuccessListener;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.BatchArrayListInvoice;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.NewPreviousReturnListener;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.customer.customeroperation.startexitprocess.VoidDialogFragment;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LocationServices.SingleRunTimePermissionHandler;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;

import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LocationTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PendingReturnDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PendingReturnTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnApprovalStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnBatchDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempOpenReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempScheduledReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ScheduledReturnBatchSerialDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ScheduledReturnDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ScheduledReturnTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;

import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.LocationDBModel;
import com.product.sfa.utils.sqlite.model.PreviousReturnDetailsDataModel;
import com.product.sfa.utils.sqlite.model.PreviousReturnHeaderDataModel;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;

import javax.annotation.Nullable;

//Schedule return

public class ReturnDetailActivity extends AppCompact implements NormalReturnFragment.ReturnDetailsFragmentListener,ReturnListner,CustomAlertDialogOld.OnAlertButtonClickListeners, NewPreviousReturnListener, GoogleApiClient.ConnectionCallbacks,
        GoogleApiClient.OnConnectionFailedListener ,  CustomVolleyRequest.OnCustomVolleyRequestCallBack {

        RelativeLayout rl_Back,rlClear;
    RecyclerView rvReturn;
    EditText etSearch;
    TextView tvActivityTittle, tvReturnNumber, tvDate, tvInvoiceNumber,tv_return_id,tv_date,tvNoData;
    View inventView;
    Context mContext;
    private ArrayList<ReturnDataModel> return_List = new ArrayList<>();
    private ArrayList<BatchArrayListInvoice> vanStockBatchList = new ArrayList<>();
    private ReturnDetailAdapter return_Adapter;
    ImageView ivMenu;
    Button btn_confirm;
    String Status,ScheduleReturnApprovalHeaderId;
    private FusedLocationProviderClient client;

    String[] itemCode = {"4305787","4305788"};
    String[] itemName = {"Solvent cement joint pipes","cooked Prawns"};
    String[] ret_qty = {"00.0","00.0"};
    String[] req_qty = {"2.00","3.00"};
    Spinner sp_categories, sp_sub_categories;
    private ArrayList<SpinnerDataModel> spinnerCatList, spinnerSubCatList;
    SpinnerAdapter spinnerCatAdapter, spinnerSubCatAdapter;
    String returnNumber,isType,transactionId,customer_id,invoiceId,invoiceDate,requestId,isPage,payment_type,approvalTransId;
    String PageName = "";
    public ProgressBar progressBar;
    private LogFile logFile;
    LanguageManager languageManager;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            PendingReturnTableAdapter.init(this);
            RouteTableAdapter.init(this);
            SalesTransactionHeaderTableAdapter.init(this);
            SalesTransactionDetailTableAdapter.init(this);
            PendingReturnDetailTableAdapter.init(this);
            ScheduledReturnTableAdapter.init(this);
            CustomerTableAdapter.init(this);
            LocationTableAdapter.init(this);
            CategoryTableAdapter.init(this);
            SubCategoryTableAdapter.init(this);
            ItemsUOMTableAdapter.init(this);
            ReturnApprovalStatusTableAdapter.init(this);
            ScheduledReturnDetailTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            ReasonTableAdapter.init(this);
            ReturnBatchDataTableAdapter.init(this);
            ScheduledReturnBatchSerialDataTableAdapter.init(this);
            TempScheduledReturnBatchTableAdapter.init(this);
            TempScheduledReturnBatchTableAdapter.deleteTempTableBatch();
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_return_detail_new);
            getIntentValues();
            cast();
            initValuesToViews();
            lisners();
            initItemsRecyclerView();
            if (isPage.equals("approved") || isPage.equals("pending")) {
                btn_confirm.setEnabled(false);
                btn_confirm.setVisibility(View.GONE);
                ivMenu.setVisibility(View.VISIBLE);
            } else {
                btn_confirm.setEnabled(true);
                btn_confirm.setVisibility(View.VISIBLE);
                ivMenu.setVisibility(View.GONE);
                if (isPage.equals("rejected")) {
                    ivMenu.setVisibility(View.VISIBLE);
                }
//            if(isPage.equals("rejected")) {
//                ivMenu.setVisibility(View.VISIBLE);
//            }
            }
            if (isPage.equals("pending") || isPage.equals("approved") || isPage.equals("rejected")) {

                getApprovalStatus();

            } else {

                getRequestHeaderData();
            }


//        if(isExcessData())
//        {
//            btn_confirm.setText("Send for approval");
//        }
//        else
//        {
//            btn_confirm.setText("Confirm");
//        }

            client = LocationServices.getFusedLocationProviderClient(this);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    @Override
    public void onBackPressed() {
        try {
            if (isPage.equals("pending") || isPage.equals("approved")) {
                finish();
            } else {
                ReturnBatchDataTableAdapter.deleteTempTable(returnNumber);
                finish();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("return_number")) {
            returnNumber = getIntent().getStringExtra("return_number");
            isType = getIntent().getStringExtra("isType");
            transactionId = getIntent().getStringExtra("transactionId");
            customer_id = getIntent().getStringExtra("customerId");
            invoiceId = getIntent().getStringExtra("invoiceId");
            invoiceDate = getIntent().getStringExtra("invoiceDate");
            requestId = getIntent().getStringExtra("requestId");
            isPage = getIntent().getStringExtra("isPage");
            payment_type = getIntent().getStringExtra("payment_type");
            PageName = getIntent().getStringExtra("PageName");
            approvalTransId = getIntent().getStringExtra("approvalTransId");
            ScheduleReturnApprovalHeaderId = getIntent().getStringExtra("scheduleret_approvalheader_id");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_intentFlag_intent));
        }

    }
    private void cast() {
        try {
            inventView = findViewById(R.id.rl_return_details);
            rl_Back = inventView.findViewById(R.id.rl_back);
            tvActivityTittle = inventView.findViewById(R.id.tv_activity_title);
            ivMenu = inventView.findViewById(R.id.iv_menu);
            etSearch = findViewById(R.id.et_search);
            rlClear = findViewById(R.id.rl_clear);
            tvNoData = findViewById(R.id.tv_nodata_loadin_details);
            tvInvoiceNumber = findViewById(R.id.tv_return_invoice_number);
            tvDate = findViewById(R.id.tv_trans_type_load_in_details_adapter);
            btn_confirm = findViewById(R.id.btn_confirm_loadin);
            sp_categories = findViewById(R.id.sp_categories);
            sp_sub_categories = findViewById(R.id.sp_sub_categories);
            sp_sub_categories = findViewById(R.id.sp_sub_categories);
            tv_return_id = findViewById(R.id.tv_return_id);
            tv_date = findViewById(R.id.tv_date);
            spinnerCatList = new ArrayList<>();
            spinnerSubCatList = new ArrayList<>();
            progressBar = new ProgressBar(this);
            languageManager = new LanguageManager(this);
            if (logFile == null)
                logFile = new LogFile(this);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    private void initValuesToViews() {
        try{
            tvActivityTittle.setText(getResources().getString(R.string.Return_detail));
            ivMenu.setVisibility(View.VISIBLE);
            tv_return_id.setText(returnNumber);
            if (invoiceId.equals("") || invoiceId.equals("0")) {
                tvInvoiceNumber.setText(getResources().getString(R.string.Without_invoice));
            } else {

                tvInvoiceNumber.setText(getResources().getString(R.string.With_invoice) + ": " + invoiceId);
            }

            tv_date.setText(invoiceDate);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialogOld.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
                .show();
    }
    public Boolean isNoExcessData() {
        int flag = 0;
        for (int i = 0; i < return_List.size(); i++) {
            try {
                if (return_List.get(i).getApprovalStatus().equals("R")) {
                    if (return_List.get(i).getExcessQty().equals("0") || return_List.get(i).getExcessQty().contains("0.000")) {
                        flag = 1;
                    } else {
                        flag = 0;
                        break;
                    }
                } else {
                    flag = 1;
                }
            }
            catch (Exception e){
                showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "");
            }
        }
        if(flag == 1){
            return true;
        }
        else {
            return false;
        }
    }

    public Boolean isItemsFullyAdjustedForall() {
        int flag = 0;
        try {
            for (int i = 0; i < return_List.size(); i++) {
                // if(Double.parseDouble(deliveryDetailList.get(i).getFinHQty()) > 0){

                if (((return_List.get(i).getRet_h_qty().equals("0")) || (return_List.get(i).getRet_h_qty().equals("0.0")) || (return_List.get(i).getRet_h_qty().equals("0.00")) || (return_List.get(i).getRet_h_qty().equals("0.000")))) {
                    flag = 1;
                } else {
                    flag = 0;
                    break;
                }

            }
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "");
        }
        if(flag == 1){
            return true;
        }
        else {
            return false;
        }
    }

    public Boolean isItemswithzeroqty() {
        int flag = 0;
        try {
            for (int i = 0; i < return_List.size(); i++) {
                // if(Double.parseDouble(deliveryDetailList.get(i).getFinHQty()) > 0){

                if (((return_List.get(i).getRet_h_qty().equals("0")) &&  (return_List.get(i).getRet_l_qty().equals("0")))) {
                    flag = 0;
                } else {
                    flag = 1;
                    break;
                }

            }
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "");
        }
        if(flag == 1){
            return true;
        }
        else {
            return false;
        }
    }

    private void sendReturnDataForApproval() {
        try {
            String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transactionId);

            String uniqueId = "SCH_"+ LoginSharedPref.getRouteCode()+"_"+ DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_HH_MM_A_24);

            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                if (!(isFinishing()) && !progressBar.isShowing()) {
                    progressBar.setCancelable(false);
                    progressBar.show();
                }
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.PostReturnRequestApprovalPHP)
                        .setTag(PostReturnRequestApprovalTag)
                        .setKeys(Constants.PostReturnRequestApprovalKeys)
                        .setValues(new String[]{requestId, LoginSharedPref.getUsrId(),"P",getApprovalItemsJson(), StartEndDayProcessSharedPref.getUdpId(), LoginSharedPref.getRouteId(),"",PageName,"WOI",customer_id,getItemBatchJson(),LoginSharedPref.getRotCompanyCode(),cseID})
                        .setListener(this)
                        .setLogfile(true)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok), "", Constants.UserListTag);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private String getItemBatchJson() {

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        vanStockBatchList= TempScheduledReturnBatchTableAdapter.getAllBatchItems();
        for (int i = 0; i < vanStockBatchList.size(); i++) {
            obj = new JSONObject();
            try {
                DateTimeModel model2 = new DateTimeModel();
                model2.setValue(vanStockBatchList.get(i).getBatch_Date());
                model2.setFromFormat(DateTimeModel.DDMMMYYYY);
                model2.setToFormat(DateTimeModel.YYYYMMDD);
                String date = DateTimeUtils.parseTwoDateFormats(model2);
                obj.put("PrdID", vanStockBatchList.get(i).getItemId());
                obj.put("BatchNum", vanStockBatchList.get(i).getBatch_Code());
                obj.put("BatchExpiry", date);
                obj.put("BatchQty", vanStockBatchList.get(i).getBatchQty());
            } catch (Exception ex) {
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
            }
            jsonArray.put(obj);
        }
        Loggable.d("LoadInJson: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);

    }

//    private String getApprovalItemsJson() {
//        JSONObject obj;
//        JSONArray jsonArray1 = new JSONArray();
//        for (int i = 0; i < return_List.size(); i++) {
//            obj = new JSONObject();
//            try {
//                obj.put("ItemId", return_List.get(i).getItemId());
//                obj.put("HigherUOM", return_List.get(i).getRet_h_uom_id());
//                obj.put("HigherQty", return_List.get(i).getRet_h_qty());
//                obj.put("LowerUOM", return_List.get(i).getRet_l_uom_id());
//                obj.put("LowerQty", return_List.get(i).getRet_l_qty());
//                obj.put("ReasonId", return_List.get(i).getReasonId());
//                obj.put("invid", "0");
//                obj.put("rad_VAT", return_List.get(i).getReasonId());
////                obj.put("rad_GrandTotal", return_List.get(i).getT());
//            } catch (JSONException e) {
//                e.printStackTrace();
//            }
//            jsonArray1.put(obj);
//        }
//
//        return String.valueOf(jsonArray1);
//
//    }
    private String getApprovalItemsJson() {
    JSONObject obj;
    JSONArray jsonArray1 = new JSONArray();
    double vatNew = 0.00;
    double subtotal = 0.00;
    try {

        for (int i = 0; i < return_List.size(); i++) {
            double linetotal = 0.00;
            if (!((return_List.get(i).getRet_h_qty().equals("0")) & (return_List.get(i).getRet_l_qty().equals("0")))) {
                String lower = RouteItemsSelUOMTableAdapter.getUomReturnPrice(return_List.get(i).getItemId(), return_List.get(i).getRet_l_uom_id(), customer_id, payment_type);
                String higher = RouteItemsSelUOMTableAdapter.getUomReturnPrice(return_List.get(i).getItemId(), return_List.get(i).getRet_h_uom_id(), customer_id, payment_type);
                linetotal = (Double.parseDouble(return_List.get(i).getRet_h_qty()) * Double.parseDouble(higher)
                        + (Double.parseDouble(return_List.get(i).getRet_l_qty()) * Double.parseDouble(lower)));
                subtotal += linetotal;

                String enabled = CustomerTableAdapter.getVatEnabled(customer_id);
                if (enabled.equals("Y")) {
                    double vat = (Double.parseDouble(return_List.get(i).getVatPercentage()) / 100) * linetotal;
                    vatNew += vat;
                }
            }

            obj = new JSONObject();
            try {
                obj.put("ItemId", return_List.get(i).getItemId());
                obj.put("HigherUOM", return_List.get(i).getRet_h_uom_id());
                obj.put("HigherQty", return_List.get(i).getRet_h_qty());
                obj.put("LowerUOM", return_List.get(i).getRet_l_uom_id());
                obj.put("LowerQty", return_List.get(i).getRet_l_qty());
                obj.put("ReasonId", return_List.get(i).getReasonId());
                obj.put("invid", "0");
                obj.put("Type", "");
                obj.put("rad_VAT", vatNew);
                obj.put("rad_GrandTotal", subtotal);
            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray1.put(obj);
        }
    }
    catch (Exception ex) {
        StackTraceElement element = ex.getStackTrace()[0];
        String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
        String fullMessage = String.valueOf(ex) + "\n" + location;
        showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
    }

    return jsonArray1.toString();
}


    private void spinnerFilter(String catId, String subCatId) {
        try {
            ArrayList<ReturnDataModel> list = new ArrayList<>();
            for (int i = 0; i < return_List.size(); i++) {
                ReturnDataModel model = return_List.get(i);
                if (catId.equals("0") && (subCatId.equals("") || subCatId.equals("0"))) {
                    list.add(model);
                } else if (!(catId.equals("0")) && (subCatId.equals("") || subCatId.equals("0"))) {
                    if (catId.equals(model.getCatId())) {
                        list.add(model);
                    }
                } else if (catId.equals("0") && !subCatId.equals("0")) {
                    if (subCatId.equals(model.getSubCatId())) {
                        list.add(model);
                    }
                } else if (!(catId.equals("0") && subCatId.equals("0"))) {
                    if (catId.equals(model.getCatId()) && subCatId.equals(model.getSubCatId())) {
                        list.add(model);
                    }
                }
            }
            return_Adapter.updateList(list);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    public Boolean validating() {
        return true;
    }

    private void lisners() {
        try {
            rl_Back.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (isPage.equals("pending") || isPage.equals("approved")) {
                        finish();
                    } else {
                        ReturnBatchDataTableAdapter.deleteTempTable(returnNumber);
                        finish();
                    }
                }
            });
            ivMenu.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    PopupMenu menuObject = new PopupMenu(getApplicationContext(), v);
                    menuObject.inflate(R.menu.menu_cancel);
                    menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                        @Override
                        public boolean onMenuItemClick(MenuItem item) {
                            showAlertDialog(getString(R.string.alert), getResources().getString(R.string.return_has_been_rejected_successfully), getString(R.string.ok), "", "delete");

                            PendingReturnTableAdapter.deleteRejectedReturn(returnNumber);
                            PendingReturnDetailTableAdapter.deleteRejectedReturn(returnNumber);

                            ScheduledReturnTableAdapter.updateRetStatusbyRequestno(returnNumber, "N");
                            return true;
                        }
                    });
                    menuObject.show();
                }
            });

            btn_confirm.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    if (isExcessData() && isPage.equals("rejected")) {

                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.cannot_continue_with_excess_qty), getResources().getString(R.string.ok), "", "");

                    } else {

                        if (isItemswithzeroqty()) {


//                if (isItemsFullyAdjustedForall()) {
//                    showAlertDialog("","all items are fully adjusted", getString(R.string.ok), "", "");
//                } else {
//                    if (isPage.equals("approved")) {
//                        if (isNoExcessData()) {
//                            showAlertDialog("", getString(R.string.Do_you_wish_to_continue), getString(R.string.yes), getString(R.string.no), "proceed");
//                        } else {
//                            showAlertDialog("", "Excess qty is not allowed", getString(R.string.ok), "", "zeroDelivery");
//                        }
//                    } else {
                            if (isPage.equals("approved")) {
                                showAlertDialog("", getString(R.string.Do_you_wish_to_continue), getString(R.string.yes), getString(R.string.no), "proceed");
                            } else {

                                try {

                                    if (PendingReturnTableAdapter.IsReturn_numberExistsInDb(returnNumber) != 0) {
                                        PendingReturnTableAdapter.deleteRejectedReturn(returnNumber);
                                        PendingReturnDetailTableAdapter.deleteRejectedReturn(returnNumber);
                                    }
                                } catch (Exception ex) {

                                }
                                if (isExcessData()) {
                                    CheckNetworkStatus status2 = new CheckNetworkStatus(getApplicationContext());
                                    if (status2.isConnected() != null) {
                                        sendReturnDataForApproval();

                                    } else {

                                        CustomerDataModel cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
                                        if (cusData.getCus_enforce_void().equals("Y")) {
                                            VoidDialogFragment voidDialog = new VoidDialogFragment();
                                            Bundle bundle = new Bundle();
                                            bundle.putString("customer_id", customer_id);
                                            bundle.putString("feature_name", "PartialDelivery");
                                            bundle.putString("index", String.valueOf(0));
                                            voidDialog.setArguments(bundle);
                                            voidDialog.show(getSupportFragmentManager(), "Void");
                                            return;

                                        }
                                    }

                                } else {
                                    showAlertDialog("", getString(R.string.Do_you_wish_to_continue), getString(R.string.yes), getString(R.string.no), "proceed");
                                }
                            }
                        } else {
                            showAlertDialog(getString(R.string.alert), getString(R.string.Please_proceed_with_anyqty), getString(R.string.ok), "", "");
                        }
                        //   }


//                        ReturnCommentDialogFragment confirmDialog = new ReturnCommentDialogFragment();
//                        confirmDialog.show(getSupportFragmentManager(), "loadIn");

                        //  }

                    }
                }
            });

            sp_categories.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    //setSpinnerSubCategory();

                    spinnerFilter(spinnerCatList.get(position).getId(), spinnerSubCatList.get(sp_sub_categories.getSelectedItemPosition()).getId());
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
            sp_sub_categories.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    spinnerFilter(spinnerCatList.get(sp_categories.getSelectedItemPosition()).getId(), spinnerSubCatList.get(position).getId());
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
            etSearch.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                }

                @Override
                public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                    if (etSearch.getText().length() > 0) {
                        rlClear.setVisibility(View.VISIBLE);
                    } else {
                        rlClear.setVisibility(View.INVISIBLE);
                    }
                }

                @Override
                public void afterTextChanged(Editable editable) {


                    if (etSearch.getText().length() > 0) {
                        return_Adapter.updateList(filter(editable.toString().toLowerCase()));
                        tvNoData.setVisibility(View.GONE);
                        rlClear.setVisibility(View.VISIBLE);
                    } else {
                        return_Adapter.updateList(return_List);
                        rlClear.setVisibility(View.INVISIBLE);

                    }
                }

            });
            rlClear.setOnClickListener(view -> {
                etSearch.setText("");
                tvNoData.setVisibility(View.GONE);
//            tvCountLoadInCompleted.setText(String.valueOf(loadinCompletedList.size()));

            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }
    public ArrayList<ReturnDataModel> filter(String searchKey) {
        ArrayList<ReturnDataModel> list = new ArrayList<>();
        for (int i = 0; i < return_List.size(); i++) {
            ReturnDataModel model = return_List.get(i);
            if ((model.getItemCode().toLowerCase().contains(searchKey))||(model.getItemName().toLowerCase().contains(searchKey) )){
                list.add(model);
            }
        }
        if (searchKey.equals("")) {
            tvNoData.setVisibility(View.GONE);

            return return_List;

        } else {
            if (list.size() > 0) {
                tvNoData.setVisibility(View.GONE);
            } else {
                tvNoData.setVisibility(View.VISIBLE);
            }
        }
        return list;
    }


//    public Boolean isExcessData() {
//        try {
//            for (int i = 0; i < return_List.size(); i++) {
////                if (!((return_List.get(i).getExcessQty().equals("0")) || return_List.get(i).getExcessQty().equals("0.000"))) {
////                    return true;
////                }
//                if(Integer.parseInt(return_List.get(i).getReq_h_qty())-Integer.parseInt(return_List.get(i).getRet_h_qty())<0)
//                {
//                    return true;
//                }
//                if(Integer.parseInt(return_List.get(i).getReq_l_qty())-Integer.parseInt(return_List.get(i).getRet_l_qty())<0)
//                {
//                    return true;
//                }
////            if (deliveryDetailList.get(i).getQtychanged().equals("1")) {
////                return true;
////            }
//            }
//        }
//        catch (Exception e){
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
//        }
//        return false;
//    }

    public Boolean isExcessData() {
        try {
            for (int i = 0; i < return_List.size(); i++) {
                if (!(return_List.get(i).getExcessQty().equals("0"))) {
                    return true;
                }

            }
        }catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
        return false;
    }



    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        try {
            if (requestCode == 1) {
                if (resultCode == RESULT_OK) {
                    try {

                        String Huom, HuomVal, Luom, LuomVal, AdjHuom, AdjHuomVal, AdjLuom, AdjLuomVal, prdId, delHUomName, delLUomName;
                        String Index, reasonId;
                        Huom = data.getStringExtra("Huom");
                        HuomVal = data.getStringExtra("HuomVal");
                        Luom = data.getStringExtra("Luom");
                        LuomVal = data.getStringExtra("LuomVal");
                        AdjHuom = data.getStringExtra("AdjHuom");
                        AdjHuomVal = data.getStringExtra("AdjHuomVal");
                        AdjLuom = data.getStringExtra("AdjLuom");
                        AdjLuomVal = data.getStringExtra("AdjLuomVal");
                        prdId = data.getStringExtra("PrdId");
                        Index = data.getStringExtra("Index");
                        delHUomName = data.getStringExtra("DelHUomName");
                        delLUomName = data.getStringExtra("DelLUomName");
                        reasonId = data.getStringExtra("reasonId");
                        confirmDetailData(prdId, AdjHuom, AdjLuom, AdjHuomVal, AdjLuomVal, Huom, Luom, delHUomName, delLUomName, HuomVal, LuomVal, Integer.parseInt(Index), Integer.parseInt(Index), reasonId);
                    } catch (Exception e) {
                        showAlertDialog(getString(R.string.alert), String.valueOf(e), getString(R.string.ok), "", "");
                    }
                    //   confirmData(adjh, String adjLUom, String adjHQty, String adjLQty, String LoadInHUom, String LoadInLUom, String LoadInHQty, String LoadInLQty, int pos, int index) {
                    //  confirmData(Huom,Luom,HuomVal,LuomVal,AdjHuom,AdjLuom,AdjHuomVal,AdjLuomVal,Integer.parseInt(Index),Integer.parseInt(Index));
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void confirmDetailData(String prd_ID, String adjHUom, String adjLUom, String adjHQty, String adjLQty, String LoadInHUom, String LoadInLUom, String LoadInHUomName, String LoadInLUomName, String LoadInHQty, String LoadInLQty, int pos, int index, String reasonId) {



        try {
            return_List.get(index).setAdj_h_uom_name(ItemsUOMTableAdapter.getUomNameFromID(adjHUom));
            return_List.get(index).setAdj_h_uom_id(adjHUom);
            return_List.get(index).setAdj_l_uom_name(adjLUom);
            return_List.get(index).setAdj_l_uom_id(ItemsUOMTableAdapter.getUomNameFromID(adjLUom));

            return_List.get(index).setAdj_h_qty(adjHQty);
            return_List.get(index).setAdj_l_qty(adjLQty);
            return_List.get(index).setAdj_l_uom_upc(adjLQty);
            return_List.get(index).setRet_h_uom_id(LoadInHUom);
            return_List.get(index).setRet_l_uom_id(LoadInLUom);
            return_List.get(index).setRet_h_qty(LoadInHQty);
            return_List.get(index).setRet_l_qty(LoadInLQty);
            return_List.get(index).setReasonId(reasonId);
            return_List.get(index).setRet_h_uom_name(ItemsUOMTableAdapter.getUomNameFromID(LoadInHUom) + " ");
            return_List.get(index).setRet_l_uom_name(ItemsUOMTableAdapter.getUomNameFromID(LoadInLUom) + " ");

            String batchUomUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(prd_ID, LoadInHUom);
            String batchUomLUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(prd_ID, LoadInLUom);

            String batchUomReqHUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(prd_ID, return_List.get(index).getReq_h_uom_id());
            String batchUomReqLUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(prd_ID, return_List.get(index).getReq_l_uom_id());

            if(return_List.get(index).getWeighing_item().equals("Y")) {

                double totalRtnQty = (Double.parseDouble(return_List.get(index).getRet_h_qty()) * Double.parseDouble(batchUomUpc)) + (Double.parseDouble(return_List.get(index).getRet_l_qty()) * Double.parseDouble(batchUomLUpc));
                double totalReqQty = (Double.parseDouble(return_List.get(index).getReq_h_qty()) * Double.parseDouble(batchUomReqHUpc)) + (Double.parseDouble(return_List.get(index).getReq_l_qty()) * Double.parseDouble(batchUomReqLUpc));
                double excessQty = totalRtnQty - totalReqQty;
                if (totalRtnQty > totalReqQty)
                    return_List.get(index).setExcessQty(String.valueOf(excessQty));
                else
                    return_List.get(index).setExcessQty("0");
            }
            else{
                int totalRtnQty = (Integer.parseInt(return_List.get(index).getRet_h_qty()) * Integer.parseInt(batchUomUpc)) + (Integer.parseInt(return_List.get(index).getRet_l_qty()) * Integer.parseInt(batchUomLUpc));
                int totalReqQty = (Integer.parseInt(return_List.get(index).getReq_h_qty()) * Integer.parseInt(batchUomReqHUpc)) + (Integer.parseInt(return_List.get(index).getReq_l_qty()) * Integer.parseInt(batchUomReqLUpc));
                int excessQty = totalRtnQty - totalReqQty;
                if (totalRtnQty > totalReqQty)
                    return_List.get(index).setExcessQty(String.valueOf(excessQty));
                else
                    return_List.get(index).setExcessQty("0");
            }
            return_Adapter.notifyDataSetChanged();
            return_Adapter.notifyItemChanged(index);

            if(isExcessData())
            {
                btn_confirm.setText(R.string.send_for_approval);
            }
            else
            {
                btn_confirm.setText(R.string.confirm);
            }




//            return_List.get(index).setReasonId(reasonId);
//            String batchUomUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(prd_ID, LoadInHUom);
//            String batchUomLUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(prd_ID, LoadInLUom);
//
//            String batchUomReqHUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(prd_ID, return_List.get(index).getReq_h_uom_id());
//            String batchUomReqLUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(prd_ID, return_List.get(index).getReq_l_uom_id());
//            int totalRtnQty = (Integer.parseInt(return_List.get(index).getRet_h_qty()) * Integer.parseInt(batchUomUpc)) + (Integer.parseInt(return_List.get(index).getRet_l_qty()) * Integer.parseInt(batchUomLUpc));
//            int totalReqQty = (Integer.parseInt(return_List.get(index).getReq_h_qty()) * Integer.parseInt(batchUomReqHUpc)) + (Integer.parseInt(return_List.get(index).getReq_l_qty()) * Integer.parseInt(batchUomReqLUpc));
//            int excessQty = totalRtnQty - totalReqQty;
//            return_Adapter.notifyDataSetChanged();
//
//            if (!isPage.equals("approved")) {
////                if (return_List.get(index).getWeighing_item().contains("N")) {
////                if (excessQty > 0) {
////                    btn_confirm.setText("Send for approval");
////                } else {
////                    btn_confirm.setText(getResources().getString(R.string.confirm));
////                }
//                if(isExcessData())
//                {
//                    btn_confirm.setText("Send for approval");
//                }
//                else
//                {
//                    btn_confirm.setText("Confirm");
//                }
////                } else {
////                    if (Double.parseDouble(LoadInHQty) > Double.parseDouble(return_List.get(index).getReq_h_qty())) {
////                        btn_confirm.setText("Send for approval");
////                    } else {
////                        btn_confirm.setText(getResources().getString(R.string.confirm));
////                    }
////                }
//            } else {
//                btn_confirm.setText(getResources().getString(R.string.confirm));
//            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }


    private void getRequestHeaderData() {
        try {
            return_List.clear();
            spinnerCatList.clear();
            spinnerSubCatList.clear();
            ArrayList<ReturnDataModel> list = ScheduledReturnDetailTableAdapter.getAllReturnDetails(returnNumber, customer_id);
            for (int i = 0; i < list.size(); i++) {
                ReturnDataModel model = new ReturnDataModel();
                model.setItemId(list.get(i).getItemId());
                if(languageManager.getLang().equals("en")) {
                    model.setItemName(RouteItemsTableAdapter.getSingleItemName(list.get(i).getItemId()));
                }
                else {
                    model.setItemName(RouteItemsTableAdapter.getSingleArabicItemName(list.get(i).getItemId()));
                }
                model.setItemDesc(RouteItemsTableAdapter.getSingleItemDesc(list.get(i).getItemId()));
                model.setItemCode(RouteItemsTableAdapter.getSingleItemCode(list.get(i).getItemId()));
                model.setReq_h_qty(list.get(i).getReq_h_qty());
                model.setReq_h_uom_id(list.get(i).getReq_h_uom_id());
                model.setRet_id(list.get(i).getRet_id());
                String hUomUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(list.get(i).getItemId(), list.get(i).getReq_h_uom_id());
                String lUomUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(list.get(i).getItemId(), list.get(i).getReq_l_uom_id());
                model.setReq_h_uom_name(ItemsUOMTableAdapter.getUomNameFromID(list.get(i).getReq_h_uom_id()));
                model.setReq_l_uom_name(ItemsUOMTableAdapter.getUomNameFromID(list.get(i).getReq_l_uom_id()));
                model.setReq_h_uom_upc(hUomUpc);
                model.setReq_l_uom_upc(lUomUpc);
                model.setRet_l_uom_upc(lUomUpc);
                model.setRet_h_uom_upc(hUomUpc);
//                model.setReq_l_uom_id(ItemsUOMTableAdapter.getUomNameFromID(list.get(i).getReq_l_uom_id()));
                model.setReq_l_uom_id(list.get(i).getReq_l_uom_id());
                model.setReq_l_uom(list.get(i).getReq_l_uom());
                model.setRet_h_qty("0");
                model.setExcessQty("0");
                model.setRet_h_uom_id(list.get(i).getReq_h_uom_id());
                model.setRet_h_uom_name(ItemsUOMTableAdapter.getUomNameFromID(list.get(i).getReq_h_uom_id()));
                model.setRet_l_uom_name(ItemsUOMTableAdapter.getUomNameFromID(list.get(i).getReq_l_uom_id()));
                model.setReq_l_qty(list.get(i).getReq_l_qty());
                model.setSpec(list.get(i).getSpec());
                model.setRet_l_qty("0");
//                model.setRet_l_uom_id(ItemsUOMTableAdapter.getUomNameFromID(list.get(i).getReq_l_uom_id()));
                model.setRet_l_uom_id(list.get(i).getReq_l_uom_id());
                model.setAdj_h_qty("0");
                model.setAdj_h_uom_id("0");
                model.setAdj_h_uom_name("-");
                model.setAdj_l_uom_name("-");
                model.setAdj_l_qty("0");
                model.setAdj_l_uom_id("0");
                model.setAdj_h_uom_upc("0");
                model.setAdj_l_uom_upc("0");
                model.setReasonId("0");
                model.setSal_id(list.get(i).getSal_id());
                model.setTransType(list.get(i).getTransType());
                model.setType(PageName);
                model.setRequestNumber(returnNumber);
                model.setInvoiceNumber(invoiceId);
                model.setVatPercentage(RouteItemsTableAdapter.getvatpercentage(customer_id, list.get(i).getItemId()));
                model.setIndex(String.valueOf(i));
                model.setWeighing_item(RouteItemsTableAdapter.getWeighingItem(list.get(i).getItemId()));
                return_List.add(model);
                SpinnerDataModel data1 = new SpinnerDataModel();
                data1.setId((list.get(i).getCatId()));
                data1.setName(CategoryTableAdapter.getCatNameFromID(list.get(i).getCatId()));
                spinnerCatList.add(data1);
                SpinnerDataModel data2 = new SpinnerDataModel();
                data2.setId((list.get(i).getSubCatId()));
                data2.setName(SubCategoryTableAdapter.getSingleSubCategoryName(list.get(i).getSubCatId(), list.get(i).getCatId()));
                spinnerSubCatList.add(data2);
            }

            return_Adapter.notifyDataSetChanged();
            setSpinnerCategory();
            setSpinnerSubCategory();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }


//    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
//        new CustomAlertDialog.Builder()
//                .with(this)
//                .setTitle(title)
//                .setDescription(description)
//                .setPositiveButtonText(postiveBtn)
//                .setNegativeButtonText(negtiveBtn)
//                .setTag(tag)
//                .setListener(this)
//                .isCancelable(true)
//                .show();
//    }

    private void setSpinnerCategory() {
        try {
            HashSet<SpinnerDataModel> set2 = new HashSet<>(spinnerCatList);
            ArrayList<SpinnerDataModel> newList2 = new ArrayList<>(set2);
            spinnerCatList.clear();
            spinnerCatList.addAll(newList2);
            SpinnerDataModel dataModel2 = new SpinnerDataModel();
            dataModel2.setId("0");
            dataModel2.setName(getResources().getString(R.string.all_category));
            spinnerCatList.add(0, dataModel2);
            spinnerCatAdapter = new SpinnerAdapter(ReturnDetailActivity.this, spinnerCatList);
            sp_categories.setAdapter(spinnerCatAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }


    }

    private void setSpinnerSubCategory() {
        try {
            HashSet<SpinnerDataModel> set2 = new HashSet<>(spinnerSubCatList);
            ArrayList<SpinnerDataModel> newList2 = new ArrayList<>(set2);
            spinnerSubCatList.clear();
            spinnerSubCatList.addAll(newList2);
            SpinnerDataModel dataModel2 = new SpinnerDataModel();
            dataModel2.setId("0");
            dataModel2.setName(getResources().getString(R.string.all_Subcategory));
            spinnerSubCatList.add(0, dataModel2);
            spinnerSubCatAdapter = new SpinnerAdapter(ReturnDetailActivity.this, spinnerSubCatList);
            sp_sub_categories.setAdapter(spinnerSubCatAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void initItemsRecyclerView() {
        try {
            rvReturn = findViewById(R.id.rv_return_deatils);
            setCustomerLayoutManager();
            return_Adapter = new ReturnDetailAdapter(this, return_List, isPage, PageName, customer_id, invoiceId, requestId);
            rvReturn.setAdapter(return_Adapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }
    private void setCustomerLayoutManager() {
        rvReturn.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }


    @Override
    public void OpenPopup(int pos,int index) {
        try {
            FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
            Fragment prev = getSupportFragmentManager().findFragmentByTag("loadIn");
            if (prev != null) {
                ft.remove(prev);
            }
            ft.addToBackStack(null);
            NormalReturnFragment dialogFragment = new NormalReturnFragment();
            Bundle bundle = new Bundle();
            bundle.putString("prd_Name", return_List.get(index).getItemName());
            bundle.putString("prd_ID", return_List.get(index).getItemId());
            bundle.putString("prd_Code", return_List.get(index).getItemCode());
            bundle.putString("req_qty", return_List.get(index).getReq_h_qty());
            bundle.putString("ret_qty", return_List.get(index).getRet_h_qty());
            bundle.putString("reqLQty", return_List.get(index).getReq_l_qty());
            bundle.putString("retLQty", return_List.get(index).getRet_l_qty());
            bundle.putString("reqHUomId", return_List.get(index).getReq_h_uom_id());
            bundle.putString("reqLUomId", return_List.get(index).getReq_l_uom_id());
            bundle.putString("reqLUom", return_List.get(index).getReq_l_uom_name());
            bundle.putString("uom", return_List.get(index).getReq_h_uom_name());
            bundle.putString("reasonId", return_List.get(index).getReasonId());
            bundle.putByteArray("itemImg", return_List.get(index).getItem_img());
            bundle.putString("invoiceId", invoiceId);
            bundle.putString("PageName", PageName);
            bundle.putString("pos", String.valueOf(pos));
            bundle.putString("weighingItem", return_List.get(index).getWeighing_item());

            dialogFragment.setArguments(bundle);
            dialogFragment.show(getSupportFragmentManager(), "serialDispatch");
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    @Override
    public void deleteDelivery(int pos, String delNo) {

    }

    @Override
    public void ApprovalData(int pos) {
//        ReturnApprovalFragment batchDialogFragment = new ReturnApprovalFragment();
//        Bundle bundle = new Bundle();
//        bundle.putString("prdName", return_List.get(pos).getItemName());
//        bundle.putString("prdId", return_List.get(pos).getItemId());
//        bundle.putInt("pos", pos);
//        bundle.putString("ordHUom", return_List.get(pos).getReq_h_uom_name());
//        bundle.putString("ordLUom", return_List.get(pos).getReq_l_uom_name());
//        bundle.putString("ordHQty", return_List.get(pos).getRet_h_qty());
//        bundle.putString("ordLQty", return_List.get(pos).getRet_l_qty());
//        batchDialogFragment.setArguments(bundle);
//        batchDialogFragment.show(getSupportFragmentManager(), "batch");
    }

    @Override
    public void confirm(String hQty, String lQty, int pos) {
//        return_List.get(pos).setRet_h_qty(hQty);
//        return_List.get(pos).setRet_l_qty(lQty);
//        return_Adapter.notifyDataSetChanged();

    }


    @Override
    public void OpenPopup(int pos) {

    }

    @Override
    public void confirm(String prd_ID, String adjHUom, String adjLUom, String adjHQty, String adjLQty, String LoadInHUom, String LoadInLUom, String LoadInHUomName, String LoadInLUomName, String LoadInHQty, String LoadInLQty, int pos, int index, String reasonId) {

    }

    @Override
    public void confirm1(String prd_ID,String finQty, int pos, String finLQty,byte[] byteArray,String reasonId) {
//        int high= Integer.parseInt(return_List.get(pos).getReq_h_qty());
//        int low= Integer.parseInt(return_List.get(pos).getReq_l_qty());
//        int excess1 = 0;
//        int excess2 = 0;
//        if (high < Integer.parseInt(finQty)){
//             excess1 = Integer.parseInt(finQty)-high;
//        }
//        if (low<=Integer.parseInt(finQty)){
//            excess2 = Integer.parseInt(finLQty)-low;
//        }
//        if(!invoiceId.equals("") || invoiceId.equals("0")) {
//            return_List.get(pos).setExcessQty("0");
//        }else {
//            if (excess1 > 0 || excess2 > 0) {
//                return_List.get(pos).setExcessQty("1");
//            } else {
//                return_List.get(pos).setExcessQty("0");
//            }
//        }
        try {
            return_List.get(pos).setRet_h_qty(finQty);
            return_List.get(pos).setRet_l_qty(finLQty);
            return_List.get(pos).setItem_img(byteArray);
            return_List.get(pos).setReasonId(reasonId);

            String batchUomUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(prd_ID, return_List.get(pos).getRet_h_uom_id());
            String batchUomLUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(prd_ID, return_List.get(pos).getRet_l_uom_id());

            String batchUomReqHUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(prd_ID, return_List.get(pos).getReq_h_uom_id());
            String batchUomReqLUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(prd_ID, return_List.get(pos).getReq_l_uom_id());

            if (return_List.get(pos).getWeighing_item().equals("Y")) {

                double totalRtnQty = (Double.parseDouble(return_List.get(pos).getRet_h_qty()) * Double.parseDouble(batchUomUpc)) + (Double.parseDouble(return_List.get(pos).getRet_l_qty()) * Double.parseDouble(batchUomLUpc));
                double totalReqQty = (Double.parseDouble(return_List.get(pos).getReq_h_qty()) * Double.parseDouble(batchUomReqHUpc)) + (Double.parseDouble(return_List.get(pos).getReq_l_qty()) * Double.parseDouble(batchUomReqLUpc));
                double excessQty = totalRtnQty - totalReqQty;
                if (totalRtnQty > totalReqQty)
                    return_List.get(pos).setExcessQty(String.valueOf(excessQty));
                else
                    return_List.get(pos).setExcessQty("0");
            } else {
                int totalRtnQty = (Integer.parseInt(return_List.get(pos).getRet_h_qty()) * Integer.parseInt(batchUomUpc)) + (Integer.parseInt(return_List.get(pos).getRet_l_qty()) * Integer.parseInt(batchUomLUpc));
                int totalReqQty = (Integer.parseInt(return_List.get(pos).getReq_h_qty()) * Integer.parseInt(batchUomReqHUpc)) + (Integer.parseInt(return_List.get(pos).getReq_l_qty()) * Integer.parseInt(batchUomReqLUpc));
                int excessQty = totalRtnQty - totalReqQty;
                if (totalRtnQty > totalReqQty)
                    return_List.get(pos).setExcessQty(String.valueOf(excessQty));
                else
                    return_List.get(pos).setExcessQty("0");
            }

            return_Adapter.notifyDataSetChanged();

            if (isExcessData()) {
                btn_confirm.setText(R.string.send_for_approval);
            } else {
                btn_confirm.setText(R.string.confirm);
            }

//        return_List.get(pos).setRet_h_qty(finQty);
//        return_List.get(pos).setRet_l_qty(finLQty);
//        return_List.get(pos).setItem_img(byteArray);
//        return_List.get(pos).setReasonId(reasonId);
//
//
//        String batchUomReqHUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(prd_ID, return_List.get(pos).getReq_h_uom_id());
//        String batchUomReqLUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(prd_ID, return_List.get(pos).getReq_l_uom_id());
//        int totalRtnQty = (Integer.parseInt(return_List.get(pos).getRet_h_qty()) * Integer.parseInt(batchUomReqHUpc)) + (Integer.parseInt(return_List.get(pos).getRet_l_qty()) * Integer.parseInt(batchUomReqLUpc));
//        int totalReqQty = (Integer.parseInt(return_List.get(pos).getReq_h_qty()) * Integer.parseInt(batchUomReqHUpc)) + (Integer.parseInt(return_List.get(pos).getReq_l_qty()) * Integer.parseInt(batchUomReqLUpc));
//        int excessQty = totalRtnQty - totalReqQty;
//        return_Adapter.notifyDataSetChanged();
//
//
//
//        if (!isPage.equals("approved")) {
//            if (excessQty > 0) {
//                btn_confirm.setText("Send for approval");
//            } else {
//                btn_confirm.setText(getResources().getString(R.string.confirm));
//            }
//
//        } else {
//            btn_confirm.setText(getResources().getString(R.string.confirm));
//        }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }


    public void save() {

//        if (isExcessData()) {
//            CustomerDataModel cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
//            CheckNetworkStatus status2 = new CheckNetworkStatus(getApplicationContext());
//            if (status2.isConnected() != null) {
//                sendReturnDataForApproval();
//            }
//        }
        try {

            boolean continuecheck = true;
            if (return_List.size() > 0) {

                long headerkey = 0;
                headerkey = SalesTransactionHeaderTableAdapter.GetHeaderIDNew();
                for (int i = 0; i < return_List.size(); i++) {
                    if (!((return_List.get(i).getRet_h_qty().equals("0")) & (return_List.get(i).getRet_l_qty().equals("0")))) {
                        if (SalesTransactionDetailTableAdapter.checkscheduleretwithoutinvoice(String.valueOf(headerkey), return_List.get(i).getItemId(), PageName) != 0) {
                            int len = 0;
                            try {


                                len = return_List.get(i).getInvoiceNumber().toString().length();
                            } catch (Exception ex) {
                                len = 0;
                            }

                            if (len == 0) {
                                continuecheck = false;
                                break;
                            }
                        }
                    }
                }

                if (continuecheck) {

                    long pKey = 0;


                    SalesHeaderDataModel model = new SalesHeaderDataModel();
                    model.setTransactionID(transactionId);
                    model.setCusId(customer_id);
                    model.setType(String.valueOf(isPage).toString().trim());
                    //model.setReturnNumber(returnNumber);
                    //model.setRequestId(requestId);
                    //model.setInv_InvoiceID(invoiceId);


                    checkLocationPermission();
                    setLocationListener();
                    LocationDBModel geoData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());


                    Double subtotal = 0.0;
                    double vatNew = 0.00;
                    for (int i = 0; i < return_List.size(); i++) {
                        if (!((return_List.get(i).getRet_h_qty().equals("0")) & (return_List.get(i).getRet_l_qty().equals("0")))) {
                            String lower = RouteItemsSelUOMTableAdapter.getUomReturnPrice(return_List.get(i).getItemId(), return_List.get(i).getRet_l_uom_id(), customer_id, payment_type);
                            String higher = RouteItemsSelUOMTableAdapter.getUomReturnPrice(return_List.get(i).getItemId(), return_List.get(i).getRet_h_uom_id(), customer_id, payment_type);
                            Double linetotal = (Double.parseDouble(return_List.get(i).getRet_h_qty().toString()) * Double.parseDouble(higher)
                                    + (Double.parseDouble(return_List.get(i).getRet_l_qty().toString()) * (Double.parseDouble(lower))));
                            subtotal = subtotal + linetotal;
                            String enabled = CustomerTableAdapter.getVatEnabled(customer_id);
                            if (enabled.equals("Y")) {
                                double vat = (Double.parseDouble(return_List.get(i).getVatPercentage()) / 100) * linetotal;
                                vatNew = vatNew + vat;
                            }
                        }
                    }
                    Double subtotamt = -subtotal;
                    Double vatTotamt = -vatNew;
                    model.setSubTotal(subtotamt);
                    model.setVat(Double.parseDouble("0.00"));
                    // String s=tvTotalAmt.getText().toString().trim();
                    subtotal = subtotamt;
                    Double vat = Double.parseDouble("0.00");
                    Double tot = subtotal + vat;
                    model.setTotalReturnAmt(tot);
                    model.setPayment_type(payment_type);
                    //model.setTotalSalesAmt(0.0);
                    CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                    if (status.isConnected() != null) {
                        model.setMode(Variables.ONLINE);
                    } else {
                        model.setMode(Variables.OFFLINE);
                    }
                    model.setGeoCode(geoData.getLatLong());
                    model.setGeoName(geoData.getAddress());
                    model.setRetType("SC");
                    model.setDelNoteInvoiceType("INV");

                    pKey = SalesTransactionHeaderTableAdapter.insertNewSalesHeader(model);

                    ScheduledReturnTableAdapter.updateStatus("Y");
                    if (isPage.equals("approved")) {
                        PendingReturnTableAdapter.updateActionDoneStatus(returnNumber, "Y");
                        if (String.valueOf(PageName).toString().trim().equals("GR")) {
                            SalesTransactionHeaderTableAdapter.updateSceduleReturnApprovalId(ScheduleReturnApprovalHeaderId);
                        }
                        else{
                            SalesTransactionHeaderTableAdapter.updateBRSceduleReturnApprovalId(ScheduleReturnApprovalHeaderId);

                        }
                    }

                    if (String.valueOf(PageName).toString().trim().equals("GR")) {
                        // String ret = SalesTransactionHeaderTableAdapter.GoodReturnAmount();
                        SalesTransactionHeaderTableAdapter.updateGoodReturnAmountforScheduled("GR", headerkey, subtotal);
                        SalesTransactionHeaderTableAdapter.updateGoodReturnVatAmount(headerkey, vatTotamt);
                        SalesTransactionHeaderTableAdapter.updateScheduleReturnNumber(headerkey, requestId);
                    } else {
                        SalesTransactionHeaderTableAdapter.updateBadReturnAmountforScheduled("BR", headerkey, subtotal);
                        SalesTransactionHeaderTableAdapter.updateBadReturnVatAmount(headerkey, vatTotamt);
                        SalesTransactionHeaderTableAdapter.updateScheduleReturnNumber(headerkey, requestId);
                    }


                    ArrayList<SalesDetailDataModel> chmodel = new ArrayList<>();
                    Double totdiscnew = 0.0;

                    for (int i = 0; i < return_List.size(); i++) {
                        if (!(return_List.get(i).getRet_h_qty().equals("0")) || !(return_List.get(i).getRet_l_qty().equals("0"))) {
                            SalesDetailDataModel list = new SalesDetailDataModel();
                            list.setCld_clr_id(String.valueOf(headerkey));
                            list.setCld_itm_id(return_List.get(i).getItemId());
                            if (isPage.equals("approved")) {
                                list.setRet_Invoice_No("0");
                            } else {
                                list.setRet_Invoice_No(return_List.get(i).getInvoiceNumber());
                            }
                            //list.setH_uom_price(return_List.get(i).getRet_h_qty());
                            list.setH_uom_price(RouteItemsSelUOMTableAdapter.getUomReturnPrice(return_List.get(i).getItemId(), return_List.get(i).getRet_h_uom_id(), customer_id, payment_type));
                            list.setH_uom_qty(return_List.get(i).getRet_h_qty());
                            list.setH_uom_upc(return_List.get(i).getRet_h_uom_upc());
                            list.setL_uom_upc(return_List.get(i).getRet_l_uom_upc());
                            list.setL_uom_qty(return_List.get(i).getRet_l_qty());
                            list.setL_uom_price(RouteItemsSelUOMTableAdapter.getUomReturnPrice(return_List.get(i).getItemId(), return_List.get(i).getRet_l_uom_id(), customer_id, payment_type));

                            Double linetotal = (Double.parseDouble(return_List.get(i).getRet_h_qty().toString()) *
                                    Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomReturnPrice(return_List.get(i).getItemId(), return_List.get(i).getRet_h_uom_id(), customer_id, payment_type)))
                                    + (Double.parseDouble(return_List.get(i).getRet_l_qty().toString()) *
                                    Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomReturnPrice(return_List.get(i).getItemId(), return_List.get(i).getRet_l_uom_id(), customer_id, payment_type)));

                            list.setLineTotal(String.valueOf(linetotal));

                            if (return_List.get(i).getTrasaction_ID() == null || return_List.get(i).getTrasaction_ID().equals("null")) {
                                list.setPrm_trn_id("0");
                            } else {
                                list.setPrm_trn_id("0");
                            }
                            list.setTransactionType(PageName);
                            list.setH_uom_id(return_List.get(i).getRet_h_uom_id());
                            if (isPage.equals("approved")) {
                                //list.setL_uom_id(ItemsUOMTableAdapter.getUomIDFromName(return_List.get(i).getReq_l_uom_id()));
                                list.setL_uom_id(return_List.get(i).getReq_l_uom_id());
                            } else {
                                list.setL_uom_id(return_List.get(i).getRet_l_uom_id());
                            }
                            list.setSld_L_Price("0.00");
                            list.setSld_H_Price("0.00");
                            list.setSld_selling_H("0.00");
                            list.setSld_selling_L("0.00");
                            list.setSld_L_Price("0.00");

                            list.setSal_id(return_List.get(i).getSal_id());
                            list.setSpa_prm_id("0");


                            list.setElgretcaseQty("0");
                            list.setElgretpieceQty("0");
                            list.setDiscount("0.00");
                            vat = 0.00;
                            list.setVatPercent(String.valueOf(vat));
                            list.setWeighing_item(return_List.get(i).getWeighing_item());
                            if (return_List.get(i).getWeighing_item().equals("Y")) {
                                list.setOdd_TotalQty(String.valueOf(Double.parseDouble(return_List.get(i).getRet_h_qty()) * Double.parseDouble(return_List.get(i).getRet_h_uom_upc()) + Double.parseDouble(return_List.get(i).getRet_l_qty()) * Double.parseDouble(return_List.get(i).getRet_l_uom_upc())));
                            } else {
                                list.setOdd_TotalQty(String.valueOf(Integer.parseInt(return_List.get(i).getRet_h_qty()) * Integer.parseInt(return_List.get(i).getRet_h_uom_upc()) + Integer.parseInt(return_List.get(i).getRet_l_qty()) * Integer.parseInt(return_List.get(i).getRet_l_uom_upc())));

                            }
                            list.setRetType("SC");
                            list.setReq_id(requestId);

                            list.setItem_img(return_List.get(i).getItem_img());
                            list.setApprovalStatus(return_List.get(i).getApprovalStatus());
                            list.setRsn_id(return_List.get(i).getReasonId());

                            //totdiscnew=totdiscnew+Double.parseDouble(sales_details.get(i).getDiscount());
                            chmodel.add(list);
                        }
                    }

                    SalesTransactionDetailTableAdapter.insertAllSalesDetailsScheduleReturnDetail(chmodel);


                    UpdateToDb(returnNumber, "Y");
                    finish();
                } else {
                    showAlertDialog(getString(R.string.alert), getResources().getString(R.string.item_with_multiple_entry_not_allowed), getString(R.string.ok), "", "");

                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }


    }
    public void UpdateToDb(String req_id,String flag){
        try {
            ScheduledReturnTableAdapter.updateStatus(flag, req_id);
            finish();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void getApprovalStatus() {
        try {
            if (isPage.equals("approved")) {
                CheckNetworkStatus status = new CheckNetworkStatus(this);
                if (status.isConnected() != null) {
                    if (!progressBar.isShowing()) {
                        progressBar.setCancelable(false);
                        progressBar.show();
                    }
                    new CustomVolleyRequest.Builder()
                            .with(this)
                            .setUrl(URLNEW + GetReturnApprovalItemStatusPHP)
                            .setTag(GetReturnApprovalItemStatusTag)
                            .setKeys(Constants.GetReturnApprovalItemStatusKeys)
                            .setValues(new String[]{approvalTransId, LoginSharedPref.getUsrId()})
                            .setListener(this)
                            .setLogfile(true)
                            .start();
                } else {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                            getResources().getString(R.string.ok), "", Constants.UserListTag);
                    getApprovalData();
                    //  getcustomerdata();

                }
            } else {
                getApprovalData();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {

    }


    @Override
    public void TextChange(int pos, int index, String val) {

    }

    @Override
    public void cancel(int pos, String prmtrnid, int type) {

    }

    @Override
    public void PopUp(int pos) {

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
            if (String.valueOf(tag).equals("proceed")) {
                try {

                    try {

                        if (PendingReturnTableAdapter.IsReturn_numberExistsInDb(returnNumber) != 0) {
                            PendingReturnTableAdapter.deleteRejectedReturn(returnNumber);
                            PendingReturnDetailTableAdapter.deleteRejectedReturn(returnNumber);
                        }
                    } catch (Exception ex) {

                    }
                    save();
                }
                catch (Exception ex) {
                    StackTraceElement element = ex.getStackTrace()[0];
                    String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                    String fullMessage = String.valueOf(ex) + "\n" + location;
                    showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
                }
            }
            else if (String.valueOf(tag).equals("delete")) {

                finish();

            }
        if (String.valueOf(tag).equals("returnApprovalsubmit")) {
            finish();
        }

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            if (tag == "returnApprovalsubmit") {
                finish();
            }
            if (tag == PostReturnRequestApprovalTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    //masterdatanotification( String.valueOf(supplementary));
                    if (progressBar.isShowing()&& !isFinishing()) {
                        progressBar.dismiss();
                    }
                } else {
                    try {
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.PostReturnRequestApprovalJson, Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {
                            if (res[0][1].contains("Success")) {
                                saveApprovalData(res[0][2]);
                                ScheduledReturnTableAdapter.update_statusNew(returnNumber);
                                showAlertDialog(getResources().getString(R.string.Pending_Approval), getResources().getString(R.string.Return_sent_for_approval_Kindly_check_approval_tab_for_aproval_status),
                                        getResources().getString(R.string.ok), "", "returnApprovalsubmit");
                                //finish();
                            } else {
                                showAlertDialog(res[0][0], res[0][1],
                                        getResources().getString(R.string.ok), "", "returnApproval");
                            }

                        } else {
                        }
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.PostReturnRequestApprovalPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }


            }
            if (tag == GetReturnApprovalItemStatusTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()&& !isFinishing()) {
                        progressBar.dismiss();
                    }
                    //getcustomerdata();
                    getApprovalData();
                } else {
                    try {
                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetReturnApprovalItemStatusJson, Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {

                            ArrayList<ApprovalStatusList> approvalList = new ArrayList<>();
                            for (int i = 0; i < res.length; i++) {
                                ApprovalStatusList model = new ApprovalStatusList();
                                model.setStatus(res[i][0]);
//                            model.setRemark(res[i][1]);
                                model.setItemId(res[i][1]);
                                model.setReasonId(res[i][2]);
                                model.setDspId(returnNumber);
                                PendingReturnDetailTableAdapter.updateQtyWithReason(res[i][1], res[i][0], res[i][2], returnNumber);

                                approvalList.add(model);
                                if (String.valueOf(PageName).toString().trim().equals("GR")) {
                                    LoginSharedPref.setIsapprovedReturnGr("Y");
                                } else if (String.valueOf(PageName).equals("BR")) {
                                    LoginSharedPref.setIsapprovedReturnBr("Y");

                                }


                            }
                            if (progressBar.isShowing() && !isFinishing()) {
                                progressBar.dismiss();
                            }
                            getApprovalData();

                            btn_confirm.setEnabled(true);
                            btn_confirm.setVisibility(View.VISIBLE);
                            ivMenu.setVisibility(View.GONE);

                        } else {

                            if (progressBar != null && progressBar.isShowing()) {
                                progressBar.dismiss();
                            }
                        }
                        getApprovalData();
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.GetReturnApprovalItemStatusPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }

                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == PostReturnRequestApprovalTag) {
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.PostReturnRequestApprovalPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), PostReturnRequestApprovalTag);
        }
        else if (tag == GetReturnApprovalItemStatusTag) {
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.GetReturnApprovalItemStatusPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetReturnApprovalItemStatusTag);
        }
    }

    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialogOld.Builder()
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

    private void getApprovalData() {
        try {
            return_List.clear();
            spinnerCatList.clear();
            spinnerSubCatList.clear();
            ArrayList<ReturnDataModel> list = PendingReturnDetailTableAdapter.getAllReturnDetails(returnNumber, customer_id);
            for (int i = 0; i < list.size(); i++) {
                ReturnDataModel model = new ReturnDataModel();
                model.setItemId(list.get(i).getItemId());
                if (languageManager.getLang().equals("en")) {
                    model.setItemName(RouteItemsTableAdapter.getSingleItemName(list.get(i).getItemId()));
                } else {
                    model.setItemName(RouteItemsTableAdapter.getSingleArabicItemName(list.get(i).getItemId()));
                }
                model.setItemDesc(RouteItemsTableAdapter.getSingleItemDesc(list.get(i).getItemId()));
                model.setItemCode(RouteItemsTableAdapter.getSingleItemCode(list.get(i).getItemId()));
                model.setReq_h_qty(list.get(i).getReq_h_qty());
                model.setReq_h_uom_id(list.get(i).getReq_h_uom_id());
                model.setRet_id(list.get(i).getRet_id());
                String hUomUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(list.get(i).getItemId(), list.get(i).getReq_h_uom_id());
                String retHUomUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(list.get(i).getItemId(), list.get(i).getRet_h_uom_id());
                String lUomUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(list.get(i).getItemId(), list.get(i).getReq_l_uom_id());
                String adhHUomUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(list.get(i).getItemId(), list.get(i).getAdj_h_uom_id());
                model.setReq_h_uom_name(ItemsUOMTableAdapter.getUomNameFromID(list.get(i).getReq_h_uom_id()));
                model.setReq_l_uom_name(ItemsUOMTableAdapter.getUomNameFromID(list.get(i).getReq_l_uom_id()));
                model.setReq_h_uom_upc(hUomUpc);
                model.setReq_l_uom_upc(lUomUpc);
                model.setRet_l_uom_upc(lUomUpc);
                model.setRet_h_uom_upc(retHUomUpc);
                model.setReq_l_qty(list.get(i).getReq_l_qty());
                model.setReq_l_uom_id(list.get(i).getReq_l_uom_id());
                model.setRet_h_qty(list.get(i).getRet_h_qty());
                model.setRet_h_uom_id(list.get(i).getRet_h_uom_id());
                model.setRet_h_uom_name(ItemsUOMTableAdapter.getUomNameFromID(list.get(i).getRet_h_uom_id()));
                model.setRet_l_uom_name(ItemsUOMTableAdapter.getUomNameFromID(list.get(i).getReq_l_uom_id()));
                model.setSpec(list.get(i).getSpec());
                model.setCatId(RouteItemsTableAdapter.getCatIdByPrdId(list.get(i).getItemId()));
                model.setSubCatId(RouteItemsTableAdapter.getSubCatIdByPrdId(list.get(i).getItemId()));
                model.setRet_l_qty(list.get(i).getRet_l_qty());
                model.setRet_l_uom_id(list.get(i).getReq_l_uom_id());
                model.setAdj_h_qty(list.get(i).getAdj_h_qty());
                model.setAdj_h_uom_id(list.get(i).getAdj_h_uom_id());
                model.setAdj_h_uom_name(ItemsUOMTableAdapter.getUomNameFromID(list.get(i).getReq_h_uom_id()));
                model.setAdj_l_uom_name("-");
                model.setAdj_l_qty("0");
                model.setAdj_l_uom_id("0");
                model.setAdj_h_uom_upc(adhHUomUpc);
                model.setAdj_l_uom_upc("0");
                model.setWeighing_item(RouteItemsTableAdapter.getWeighingItem(list.get(i).getItemId()));

//                model.setWeighing_item(list.get(i).getWeighing_item());
                model.setRequestNumber(returnNumber);
                model.setInvoiceNumber(invoiceId);
                model.setReasonName(ReasonTableAdapter.getSingleReasonName(list.get(i).getReasonId()));
                model.setReasonId(list.get(i).getReasonId());
                model.setVatPercentage(RouteItemsTableAdapter.getvatpercentage(customer_id, list.get(i).getItemId()));
                model.setSpec(list.get(i).getSpec());
                model.setIndex(String.valueOf(i));
                model.setApprovalRemark("");
                model.setApprovalStatus(list.get(i).getApprovalStatus());
                model.setExcessQty(list.get(i).getExcessQty());
                model.setSal_id(list.get(i).getSal_id());
                model.setTransType(list.get(i).getTransType());
//                model.setWeighing_item(list.get(i).getWeighing_item());
                return_List.add(model);
                SpinnerDataModel data1 = new SpinnerDataModel();
                data1.setId((return_List.get(i).getCatId()));
                data1.setName(CategoryTableAdapter.getCatNameFromID(return_List.get(i).getCatId()));
                spinnerCatList.add(data1);
                SpinnerDataModel data2 = new SpinnerDataModel();
                data2.setId((return_List.get(i).getSubCatId()));
                data2.setName(SubCategoryTableAdapter.getSingleSubCategoryName(return_List.get(i).getSubCatId(), return_List.get(i).getCatId()));
                spinnerSubCatList.add(data2);
            }

            return_Adapter.notifyDataSetChanged();
            setSpinnerCategory();
            setSpinnerSubCategory();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }



    private void checkLocationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager
                    .PERMISSION_GRANTED) {
                if (SingleRunTimePermissionHandler.neverAskAgainSelected(this, Manifest.permission.ACCESS_FINE_LOCATION)) {
                    displayNeverAskAgainDialog("location");
                } else {
                    ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                            Variables.FINE_LOCATION_PERMISSION_REQUEST_CODE);
                }

            } else {
                checkGPSService();
            }
        } else {
            checkGPSService();
        }
    }

    private void displayNeverAskAgainDialog(String permissionName) {

        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(mContext);
        builder.setMessage(getString(R.string.we_need_the) + permissionName.toUpperCase() + R.string.permission_please_permit_the_permission_through
                + R.string.permissionInstructions);
        builder.setCancelable(false);
        builder.setPositiveButton(getResources().getString(R.string.Permit_Manually), new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
                Intent intent = new Intent();
                intent.setAction(android.provider.Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
                Uri uri = Uri.fromParts("package", mContext.getPackageName(), null);
                intent.setData(uri);
                startActivity(intent);
            }
        });
        builder.setNegativeButton(getResources().getString(R.string.cancel), null);
        builder.show();
    }

    private void checkGPSService() {
        GoogleApiClient googleApiClient = new GoogleApiClient.Builder(ReturnDetailActivity.this)
                .addApi(LocationServices.API)
                .addConnectionCallbacks(this)
                .addOnConnectionFailedListener(this).build();
        googleApiClient.connect();

        LocationRequest locationRequest = LocationRequest.create();
        locationRequest.setPriority(LocationRequest.PRIORITY_HIGH_ACCURACY);
        locationRequest.setInterval(5 * 1000);
        locationRequest.setFastestInterval(2 * 1000);
        LocationSettingsRequest.Builder builder = new LocationSettingsRequest.Builder()
                .addLocationRequest(locationRequest);

        //**************************
        builder.setAlwaysShow(true); //this is the key ingredient
        //**************************

        PendingResult<LocationSettingsResult> result =
                LocationServices.SettingsApi.checkLocationSettings(googleApiClient, builder.build());
        result.setResultCallback(new ResultCallback<LocationSettingsResult>() {
            @Override
            public void onResult(@NonNull LocationSettingsResult result) {
                final com.google.android.gms.common.api.Status status = result.getStatus();
//                final LocationSettingsStates state = result.getLocationSettingsStates();

                switch (status.getStatusCode()) {
                    case LocationSettingsStatusCodes.SUCCESS:
                        client = LocationServices.getFusedLocationProviderClient(ReturnDetailActivity.this);
                        setLocationListener();
//                        listener.SaveData(etComments.getText().toString().trim(),amount,signaturePad.getSignatureBitmap());
//                        dismiss();
                        break;
                    case LocationSettingsStatusCodes.RESOLUTION_REQUIRED:

                        // Location settings are not satisfied. But could be fixed by showing the user
                        // a dialog.

                        try {
                            // Show the dialog by calling startResolutionForResult(),
                            // and check the result in onActivityResult().
                            status.startResolutionForResult(
                                    ReturnDetailActivity.this, 1000);
                        } catch (IntentSender.SendIntentException e) {
                            // Ignore the error.

                        }


                        break;


                    case LocationSettingsStatusCodes.SETTINGS_CHANGE_UNAVAILABLE:

                        break;
                }
            }
        });
    }


    @Override
    public void onConnected(@Nullable Bundle bundle) {
        Loggable.d("Start - Location Service", "onConnected");
    }

    @Override
    public void onConnectionSuspended(int i) {
        Loggable.d("Start - Location Service", "onConnectionSuspended i :" + i);

    }

    @Override
    public void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
        Loggable.d("Start - Location Service", "onConnectionFailed connectionResult :" + connectionResult.getErrorMessage());

    }

    private void setLocationListener() {

        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            // TODO: Consider calling
            //    ActivityCompat#requestPermissions
            // here to request the missing permissions, and then overriding
            //   public void onRequestPermissionsResult(int requestCode, String[] permissions,
            //                                          int[] grantResults)
            // to handle the case where the user grants the permission. See the documentation
            // for ActivityCompat#requestPermissions for more details.
            return;
        }
        client.getLastLocation().addOnSuccessListener(this, new OnSuccessListener<Location>() {
            @Override
            public void onSuccess(Location location) {
                if (location != null) {
                    double lat = location.getLatitude();
                    double longi = location.getLongitude();
                    String msg = "New Latitude: " + lat + "New Longitude: " + longi;
                    Loggable.d(msg);

                    LocationDBModel data = new LocationDBModel();
                    data.setUsrID(LoginSharedPref.getUsrId());
                    data.setLocacuracy("" + location.getAccuracy());
                    data.setLatitude("" + location.getLatitude());
                    data.setLongitude("" + location.getLongitude());
                    data.setGeoCode("" + location.getLatitude() + "," + location.getLongitude());
                    if (LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId()).getLatitude() == null) {
                        LocationTableAdapter.insertGeoCode(data);
                    } else {
                        LocationTableAdapter.updateGeoCode(data);
                    }
                    fetchAddress(lat, longi,String.valueOf(location.getAccuracy()));
                }
            }
        });
    }

    private void fetchAddress(double latitude, double longitude,String locaccuracy) {
        String msg = "New Latitude: " + latitude + "New Longitude: " + longitude;
        Loggable.d(msg);
        Geocoder geocoder;
        List<Address> addresses;
        geocoder = new Geocoder(this, Locale.getDefault());
        //  Toast r = Toast.makeText(this, msg, Toast.LENGTH_LONG);
        // r.show();
        try {
            addresses = geocoder.getFromLocation(latitude, longitude, 1); // Here 1 represent max location result to returned, by documents it recommended 1 to 5
            String address = ((addresses.get(0).getAddressLine(0) == null) ? "" : addresses.get(0).getAddressLine(0)); // If any additional address line present than only, check with max available address lines by getMaxAddressLineIndex()
            String city = addresses.get(0).getLocality();
            String state = addresses.get(0).getAdminArea();
            String country = addresses.get(0).getCountryName();
            String postalCode = addresses.get(0).getPostalCode();
            String knownName = addresses.get(0).getFeatureName();
            String subLocality = addresses.get(0).getSubLocality();
            String locality = addresses.get(0).getLocality();
            String fullAddress = "" + knownName + ", " + subLocality + ", " + locality + ", " + city + ", " + state + ", " + country + ", " + postalCode;
            Loggable.d("locationservice", "knownName : " + knownName
                    + "\n address : " + URLEncoder.encode(address, "UTF-8")
                    + "\n city : " + city
                    + "\n state : " + state
                    + "\n country : " + country
                    + "\n postalCode : " + postalCode);
            LocationDBModel data = new LocationDBModel();
            data.setUsrID(LoginSharedPref.getUsrId());
            data.setAddress(fullAddress);
            data.setLocacuracy(locaccuracy);
            LocationTableAdapter.updateGeoLocation(data);
        } catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void saveApprovalData(String approvedTransId) {
        try {
            PreviousReturnHeaderDataModel model = new PreviousReturnHeaderDataModel();
            model.setTransaction_id(transactionId);
            model.setCus_id(customer_id);
            model.setType(PageName);
            LocationDBModel geoData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());
            model.setGeo_code(geoData.getLatLong());
            model.setGeo_name(geoData.getAddress());
            Double subtotamt = -Double.parseDouble("0");
          //  model.setSubTotalRtn(subtotamt);
            model.setReturn_number(returnNumber);
//            model.setReturnType();
            model.setInvoiceId(invoiceId);
            model.setRtnId(requestId);
           // model.setVatRtn(0.00);
            Double subtotal = subtotamt;
            Double vat = Double.parseDouble("0");
            model.setTotal_AmountRtn(0.00);
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                model.setMode(Variables.ONLINE);
            } else {
                model.setMode(Variables.OFFLINE);
            }

            int pkey = PendingReturnTableAdapter.insertNewPreviousReturnHeader(model,approvedTransId);

            String returnNum = "";

            String rtnSeq = RouteTableAdapter.GetNextRtnSequence();
//            returnNum = "SC_" + LoginSharedPref.getRouteCode() + "_" + rtnSeq;
//            PendingReturnTableAdapter.updateReturnNumber(pkey, returnNum);
            RouteTableAdapter.UpdateRtnSequence();
            ScheduledReturnTableAdapter.update_status(returnNumber, "P", customer_id);
            if (pkey > 0) {
                ArrayList<PreviousReturnDetailsDataModel> chmodel = new ArrayList<>();
                Double totdiscnew = 0.0;
                for (int i = 0; i < return_List.size(); i++) {
                    if (!((return_List.get(i).getRet_h_qty().equals("0")) & (return_List.get(i).getRet_l_qty().equals("0")))) {
                        PreviousReturnDetailsDataModel list = new PreviousReturnDetailsDataModel();
                        list.setHead_id(String.valueOf(pkey));
                        list.setItem_id(return_List.get(i).getItemId());
                        list.setRsn_id(return_List.get(i).getReasonId());
                        list.setDln_delivery_no("");
                        list.setDld_h_price("");
                        list.setSpec(return_List.get(i).getSpec());
                        list.setPrm_trn_id("");
                        list.setDld_l_price("");
                        list.setDld_h_qty(return_List.get(i).getRet_h_qty());
                        list.setDld_l_qty(return_List.get(i).getRet_l_qty());
                        list.setAdj_h_qty(return_List.get(i).getAdj_h_qty());
                        list.setReqHQTy(return_List.get(i).getReq_h_qty());
                        list.setReqHuomid(return_List.get(i).getReq_h_uom_id());
                        list.setAdj_h_uom_id(return_List.get(i).getAdj_h_uom_id());
                        list.setAdj_h_upc("");
                        list.setH_uom_upc(return_List.get(i).getRet_h_uom_upc());
                        list.setL_uom_upc(return_List.get(i).getRet_l_uom_upc());
                        list.setDld_h_uom_id(return_List.get(i).getRet_h_uom_id());
                        list.setDld_l_uom_id(return_List.get(i).getReq_l_uom());

                        list.setDln_id(returnNumber);
                        list.setPrm_id("");

                        list.setEcaseqty(return_List.get(i).getReq_h_qty());
                        list.setEpieceqty(return_List.get(i).getReq_l_qty());
                        list.setLineTotal("");
                        list.setVatPercent("");
                        list.setVatamt("");
                        list.setOdd_totalQty("");
                        list.setUpc("");
                        list.setDiscount("");
                        list.setInvoiceId(invoiceId);
                        list.setReturnNumber(returnNumber);
                        list.setSpec(return_List.get(i).getSpec());
                        list.setCusId(customer_id);
                        list.setRet_id(return_List.get(i).getRet_id());
                        list.setSal_id(return_List.get(i).getSal_id());
                        list.setExcessQty(return_List.get(i).getExcessQty());
                        list.setWeighing_item(return_List.get(i).getWeighing_item());
                        chmodel.add(list);
                    }
                }
                PendingReturnDetailTableAdapter.insertAllPreviousReturnDetails(chmodel);


                }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }


    }