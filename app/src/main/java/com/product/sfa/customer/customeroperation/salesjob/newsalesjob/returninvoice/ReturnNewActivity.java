package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice;

import androidx.cardview.widget.CardView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.Manifest;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.IntentSender;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.provider.MediaStore;
import android.provider.Settings;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.LocationSettingsResult;
import com.google.android.gms.location.LocationSettingsStatusCodes;
import com.google.android.gms.tasks.OnSuccessListener;
import com.karumi.dexter.Dexter;
import com.karumi.dexter.MultiplePermissionsReport;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.multi.MultiplePermissionsListener;
import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;

import com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail.ViewCapturedImageActivity;
import com.product.sfa.customer.customeroperation.salesjob.BadReturnHomeDynamic.BadReturnHomeDynamicActivity;
import com.product.sfa.customer.customeroperation.salesjob.GoodReturnHomeDynamic.GoodReturnHomeDynamicActivity;
import com.product.sfa.customer.customeroperation.salesjob.ReturnItemFilter.OpenReturnItemFilterActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.BatchArrayListInvoice;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.dynamic.NewSalesJobDynamicActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.NewPreviousReturnListener;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.ReturnActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.ReturnListener;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.openreturnbatch.OpenReturnBatchActivity;

import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.openreturnserial.OpenReturnSerialActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.PriceChangeListener;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.PriceChangeSalesActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.PriceChangeSalesApprovalFragment;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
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
import com.product.sfa.utils.sqlite.adapter.PriceChangeTempTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnBatchDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnPriceChangeTempTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempOpenReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempReturnDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempReturnListTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReturnItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SalesPromoAssignItemsTableAdapter;

import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.LocationDBModel;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URLEncoder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import javax.annotation.Nullable;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetPostReturnPriceUpdateKeys;
import static com.product.sfa.utils.volley.Constants.GetPostReturnPriceUpdatePhp;
import static com.product.sfa.utils.volley.Constants.GetPostReturnPriceUpdateTag;
import static com.product.sfa.utils.volley.Constants.PostPriceUpdateDataKeys;
import static com.product.sfa.utils.volley.Constants.PostPriceUpdatePHP;
import static com.product.sfa.utils.volley.Constants.PostPriceUpdateTag;
import static com.product.sfa.utils.volley.Constants.PostReturnRequestApprovalTag;

 // open return
public class ReturnNewActivity  extends AppCompact implements ReturnListener, CustomAlertDialogOld.OnAlertButtonClickListeners, NewPreviousReturnListener, GoogleApiClient.ConnectionCallbacks,
        GoogleApiClient.OnConnectionFailedListener,  CustomVolleyRequest.OnCustomVolleyRequestCallBack , PriceChangeReturnListener {

    private static ReturnActivity Activity;
    public ProgressBar progressBar;
    public ReturnActivity.CustomTextWatcher textWatcher;
    SalesHeaderDataModel salesHeaderDataModel = new SalesHeaderDataModel();
    ImageView csPlusIv, csMinusIv, pcPlusIv, pcMinusIV;
    SpinnerAdapter itemAdapter, deliveryNoteAdapter, reasonAdapter,higherUomAdapter,lowerUomAdapter;
    //    SpinnerAdapterUOM higherUomAdapter,lowerUomAdapter;
    Context mContext;
    CardView cvSelectItem, cvDelNote;
    String pKey = "0", flag = "0", inv_date,delNoteId, delNoteName,payment_type,selectedUomId ="0",selectedUpc="0";
    ImageView ivBack, ivBarcode,ivAddReceipt;
    TextView tvElg_H_uom_id, tvElg_L_uom_id, tvRet_H_uom_id, tvRet_L_uom_id, tvRet_H_uom_price, tvRet_L_uom_price;
    TextView tvElg_H_uom, tvElg_L_uom, tvRet_H_uom, tvRet_L_uom, tvPrm_Id, tvDisc, tvItemName, tvActivityTitle, tvCsElgQty, tvPcElgQty, tvTotalAmt, tvSubTotal, tvVat, tvHeaderTotalAmount, tvSubTotalAmt, tvVatAmt;
    Button btnAddItem, btnProceed,btnAddBatch,btnAddSerial,btnPricechangeApproval;
    TextView tvSelectItem, tvDelNo, tvReturnReason, tvDelNoteName;
    EditText etCsRtnQty, etPcRtnQty;
    LinearLayout liViewAllItems,llAddReceipt;
    String PageName = "";
    String customer_id, transaction_id,retType;
    String item_name = "", item_id = "0",spec = "", Oty_id, oty_name,weighingItem = "";
    String subtotalnew="0.00",vatnew="0.00",totalamtnew="0.00";
    BroadcastReceiver broadcast_reciever, broadcast_reciever_retpromo;
    RelativeLayout rl_title;
    View albView;
    RelativeLayout rlhide, rlBack;
    Boolean runOneTimeCase = false;
    Boolean runOneTimePiece = false;
    LanguageManager languageManager;
    boolean runOneTime = false;
    boolean isEditing = false;
    Spinner spCs, spDz;
    EditText etCsReturn, etDzReturn;
    TextView tvPc;
    String itemCode,itemName= "";
    public String GRPriceChangeReturn_ApprovalId,BRPriceChangeReturn_ApprovalId;
//    String[] itemName = {"Shirt", "Shirt", "Shirt"};
//    String[] orderType = {"G", "B", "B"};
//    String[] invoiceNo = {"123456123456", "123456123456", "123456123456"};
//    String[] reason = {"ECS", "EXP", "EXP"};
//    String[] caseQty = {"1", "1", "1"};
//    String[] pieceQty = {"1", "1", "1"};
//    String[] amount = {"120.00", "120.00", "120.00"};
    private Spinner itemSpinner, deliveryNoteSpinner, reasonSpinner,higherUomSpinner,lowerUomSpinner;
    //private ArrayList<ReworkArrayList> item_list = new ArrayList<>();
    private ArrayList<SalesDetailDataModel> sales_details = new ArrayList<>();
    private ArrayList<ReturnPromoDetailDataModel> return_promo_details = new ArrayList<>();
    private ArrayList<ReturnArrayList> itemList = new ArrayList<>();
     private ArrayList<BatchArrayListInvoice> vanStockBatchList = new ArrayList<>();
     private RecyclerView rvItems;
    private ArrayList<SpinnerDataModel> itemListSp, deliveryNoteList, reasonList, orderList,higherUomList,lowerUomList;
    //    private ArrayList<SpinnerDataModelUOM> higherUomList,lowerUomList;
    private FusedLocationProviderClient client;
    private LogFile logFile;
    private ReturnNewAdapter returnAdapter;
     String HuomId,HuomPrice,LuomId,Luomprice,UpdatedHuomPrice,UpdatedLuomprice,IsHuomChange,IsLuomChange;

    String currentPhotoPath = "";
    private final int GALLERY = 1;
    private final int CAMERA = 2;
    private Boolean isImageSet;
    Bitmap chequeImageBitmap;

    String stvSubTotalAmt,stvVatAmt,stvHeaderTotalAmount,reasonId,reasonName;
     String caseprice1, pieceprice1;
     TextView tvHuom,tvHuomPrice,tvLuom,tvLuomPrice,tvLuomSep,tvHuomSep;
     LinearLayout llPriceChange;
     RelativeLayout rlPricechange;

/*
    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
    }
*/

    @Override
    public void onPause() {
        super.onPause();
        this.unregisterReceiver(broadcast_reciever);
        //this.unregisterReceiver(broadcast_reciever_retpromo);

    }


    @Override
    protected void onDestroy() {
        super.onDestroy();
        this.unregisterReceiver(broadcast_reciever_retpromo);
    }

    @Override
    public void onBackPressed() {
        try {
            if (liViewAllItems.getVisibility() == View.VISIBLE) {
                //finish();
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.do_u_want_to_exit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back");
            } else {
                rlhide.setVisibility(View.VISIBLE);
                liViewAllItems.setVisibility(View.VISIBLE);
            }

            TempOpenReturnBatchTableAdapter.deleteByBatchFlag("N", PageName);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    @Override
    public void onResume() {
        super.onResume();

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            this.registerReceiver(broadcast_reciever, new IntentFilter("rework"),Context.RECEIVER_NOT_EXPORTED);
            this.registerReceiver(broadcast_reciever, new IntentFilter("ItemDismiss"),Context.RECEIVER_NOT_EXPORTED);
            this.registerReceiver(broadcast_reciever, new IntentFilter("rework_del_note"),Context.RECEIVER_NOT_EXPORTED);
            this.registerReceiver(broadcast_reciever_retpromo, new IntentFilter("ret"),Context.RECEIVER_NOT_EXPORTED);

        } else {
            this.registerReceiver(broadcast_reciever, new IntentFilter("rework"));
            this.registerReceiver(broadcast_reciever, new IntentFilter("ItemDismiss"));
            this.registerReceiver(broadcast_reciever, new IntentFilter("rework_del_note"));
            this.registerReceiver(broadcast_reciever_retpromo, new IntentFilter("ret"));

        }

    }


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        ReasonTableAdapter.init(this);
        LocationTableAdapter.init(this);
        SalesTransactionHeaderTableAdapter.init(this);
        SalesTransactionDetailTableAdapter.init(this);
        CustomerItemsTableAdapter.init(this);
        ReturnItemsTableAdapter.init(this);
        CustomerTableAdapter.init(this);
        RouteItemsTableAdapter.init(this);
        RouteItemsSelUOMTableAdapter.init(this);
        SalesPromoAssignItemsTableAdapter.init(this);
        TempReturnDetailTableAdapter.init(this);
        ItemsUOMTableAdapter.init(this);
        RouteTableAdapter.init(this);
        TempReturnDetailTableAdapter.deletetrxndetail();
        TempOpenReturnBatchTableAdapter.init(this);
        ReturnBatchDataTableAdapter.init(this);
        ReturnPriceChangeTempTableAdapter.init(this);
        TempReturnListTableAdapter.init(this);
        ReturnPriceChangeTempTableAdapter.deletePriceChangeTable();
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_return_new);

        cast();
        getIntentValues();
        initCustomerRecyclerView();
        if (logFile == null)
            logFile = new LogFile(this);
        if (String.valueOf(PageName).equals("GR")) {
            pKey = SalesTransactionHeaderTableAdapter.getSingleGRReturnId(transaction_id);
        } else {
            pKey = SalesTransactionHeaderTableAdapter.getSingleBRReturnId(transaction_id);
        }

        if (Integer.parseInt(pKey) > 0) {
            getItemdata();
        }
        listeners();
        initValuesToViews();
        //setSpinnerItem();
        //setSpinnerDeliveryNote();
        setSpinnerReasonCode();
//        setHigherUomSpinner();
//        setLowerUomSpinner();


        client = LocationServices.getFusedLocationProviderClient(this);

        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }

        if (!(Integer.parseInt(pKey) > 0)) {
            tvSubTotalAmt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble("0")));
            stvSubTotalAmt=(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble("0")));
//            tvSubTotalAmt.setText("0.00");
            tvVatAmt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble("0")));
            stvVatAmt=(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble("0")));
            tvCsElgQty.setText("0");
            tvPcElgQty.setText("0");
            tvHeaderTotalAmount.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble("0")));
            stvHeaderTotalAmount=(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble("0")));
            tvTotalAmt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble("0")));
        }

        if((LoginSharedPref.getRotOpenReturnApproval().contains("GR") && PageName.equals("GR"))
            || (LoginSharedPref.getRotOpenReturnApproval().contains("BR") && PageName.equals("BR"))) {
            btnProceed.setText(getResources().getString(R.string.send_for_approval));
        }
        else
        {
            btnProceed.setText(getResources().getString(R.string.proceed));
        }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }
     private void setHigherUomSpinner() {
        try {
            higherUomList.clear();
            ArrayList<SpinnerDataModel> list = RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpcPAYTYPEForNormalNewReturn(item_id, customer_id, payment_type);

            for (SpinnerDataModel item : list) {
                SpinnerDataModel model = new SpinnerDataModel();
                model.setName(item.getName());
                model.setId(item.getId());
                model.setUpc(item.getUpc());
                model.setReturnPrice(item.getReturnPrice());
                model.setSplPriceId(item.getSplPriceId());
                higherUomList.add(model);
            }

            boolean hasItems = !higherUomList.isEmpty();

            etCsRtnQty.setEnabled(hasItems);
            csMinusIv.setEnabled(hasItems);
            csPlusIv.setEnabled(hasItems);

            higherUomAdapter = new SpinnerAdapter(ReturnNewActivity.this, higherUomList);
            higherUomSpinner.setAdapter(higherUomAdapter);

            if (hasItems) {
                higherUomSpinner.setSelection(0); // Safely select first item
                setViewsVisibility(View.VISIBLE, tvHuom, tvHuomPrice, tvHuomSep);
                tvHuom.setText(higherUomList.get(0).getName());
                tvHuomPrice.setText(higherUomList.get(0).getReturnPrice());
            }

            setLowerUomSpinner();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
     }
     private void setLowerUomSpinner() {
        try {
            lowerUomList.clear();
            ArrayList<SpinnerDataModel> list = RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpcPAYTYPEForNormalNewReturn(item_id, customer_id, payment_type);
            ArrayList<SpinnerDataModel> filteredList = filterUomData(list, selectedUpc);

            for (SpinnerDataModel item : filteredList) {
                SpinnerDataModel model = new SpinnerDataModel();
                model.setName(item.getName());
                model.setId(item.getId());
                model.setUpc(item.getUpc());
                model.setReturnPrice(item.getReturnPrice());
                model.setSplPriceId(item.getSplPriceId());
                lowerUomList.add(model);
            }

            boolean hasItems = !lowerUomList.isEmpty();

            etPcRtnQty.setEnabled(hasItems);
            pcMinusIV.setEnabled(hasItems);
            pcPlusIv.setEnabled(hasItems);

            if (!hasItems) etPcRtnQty.setText("");

            tvLuom.setVisibility(hasItems ? View.VISIBLE : View.GONE);
            tvLuomPrice.setVisibility(hasItems ? View.VISIBLE : View.GONE);
            tvLuomSep.setVisibility(hasItems ? View.VISIBLE : View.GONE);

            lowerUomAdapter = new SpinnerAdapter(ReturnNewActivity.this, lowerUomList);
            lowerUomSpinner.setAdapter(lowerUomAdapter);

            if (hasItems) {
                lowerUomSpinner.setSelection(0); // Safe selection
                tvLuom.setText(lowerUomList.get(0).getName());
                tvLuomPrice.setText(lowerUomList.get(0).getReturnPrice());
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
     }

    public ArrayList<SpinnerDataModel> filterUomData(ArrayList<SpinnerDataModel> list,String selectedUpc){

        ArrayList<SpinnerDataModel> uomList = new ArrayList<>();
        try {
            for (int i = 0; i < list.size(); i++) {
                if (Integer.parseInt(list.get(i).getUpc()) <= Integer.parseInt(selectedUpc)) {
                    if (selectedUomId.equals(list.get(i).getId())) {

                    } else {
                        uomList.add(list.get(i));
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
        return uomList;
    }
    private void getItemdata() {
        try {
            Log.d("pkey", pKey);
            ArrayList<SalesDetailDataModel> list = new ArrayList<>();
            String PageNameNew = "";
            if (PageName.equals("GR")) {
                PageNameNew = "'GR','BBFGR'";
            } else {
                PageNameNew = "'BR','BBFBR'";
            }

            list = SalesTransactionDetailTableAdapter.getSalesDetailsOpenReturn(pKey, PageNameNew);
            for (int i = 0; i < list.size(); i++) {
                SalesDetailDataModel prvModel = new SalesDetailDataModel();
                prvModel.setCld_itm_id(list.get(i).getCld_itm_id());

                //if (list.get(i).getMode().equals("online")) {
                //    prvModel.setOrdId(list.get(i).getRet_Invoice_No());
                //    prvModel.setMode(list.get(i).getMode());
                //    prvModel.setSalNumber(
                //            list.get(i).getRet_Invoice_No());
                //} else {
                prvModel.setSalId("0");
                prvModel.setMode("Offline");
                prvModel.setSalNumber(
                        list.get(i).getRet_Invoice_No());

                //}
                prvModel.setRsn_id(list.get(i).getRsn_id());
                prvModel.setPrm_trn_id(list.get(i).getPrm_trn_id());
                prvModel.setPrm_id(list.get(i).getPrm_id());
                prvModel.setCasePrice(list.get(i).getH_uom_price());
                prvModel.setPiecePrice(list.get(i).getL_uom_price());

                prvModel.setEcaseqty("0");
                prvModel.setEpieceqty("0");
                prvModel.setCaseQty(list.get(i).getH_uom_qty());
                prvModel.setPieceQty(list.get(i).getL_uom_qty());
                prvModel.setUpc(list.get(i).getUpc());
                prvModel.setSpec(list.get(i).getSpec());
                prvModel.setWeighing_item(list.get(i).getWeighing_item());


                prvModel.setH_uom_id(list.get(i).getH_uom_id());
                prvModel.setL_uom_id(list.get(i).getL_uom_id());
                prvModel.setH_uom_name(ItemsUOMTableAdapter.getSingleUomName(list.get(i).getH_uom_id()));
                prvModel.setL_uom_name(ItemsUOMTableAdapter.getSingleUomName(list.get(i).getL_uom_id()));

                prvModel.setItem_img(list.get(i).getItem_img());

                // prvModel.setH_uom_name(list.get(i).getH_uom_name());
                // prvModel.setL_uom_name(list.get(i).getL_uom_name());
                prvModel.setH_uom_upc(list.get(i).getH_uom_upc());
                prvModel.setL_uom_upc(list.get(i).getL_uom_upc());


                Double subTotal = (Double.parseDouble(list.get(i).getH_uom_qty()) * Double.parseDouble(list.get(i).getH_uom_price()) +
                        Double.parseDouble(list.get(i).getL_uom_qty()) * Double.parseDouble(list.get(i).getL_uom_price()))
                        - Double.parseDouble(list.get(i).getDiscount());
                String SubTot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);
                prvModel.setLineTotal(SubTot);
                prvModel.setDiscount(list.get(i).getDiscount());
                String enabled = CustomerTableAdapter.getVatEnabled(customer_id);
                if (enabled.equals("")) {
                    prvModel.setIsVatEnabled("Y");
                } else {
                    prvModel.setIsVatEnabled(enabled);
                }
                //prvModel.setVatPercent(CustomerItemsTableAdapter.getSingleVatPercent(customer_id, list.get(i).getCld_itm_id()));
                prvModel.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, list.get(i).getCld_itm_id()));
                prvModel.setOrdId(list.get(i).getRet_Invoice_No());
                prvModel.setHigherSpclPriceId(list.get(i).getHigherSpclPriceId());
                prvModel.setLowerSpclPriceId(list.get(i).getLowerSpclPriceId());
                prvModel.setRetType("OP");
                sales_details.add(prvModel);

                ReturnArrayList model = new ReturnArrayList();
                //model.setItm_name(CustomerItemsTableAdapter.getSingleItemName(customer_id, list.get(i).getCld_itm_id()));
                model.setTransType(list.get(i).getTransactionType());
                if (languageManager.getLang().equals("en")) {
                    model.setItemName(RouteItemsTableAdapter.getSingleItemName(list.get(i).getCld_itm_id()));
                    model.setReason(ReasonTableAdapter.getSingleReasonName(list.get(i).getRsn_id()));
                } else {
                    model.setArabicName(RouteItemsTableAdapter.getSingleArabicItemName(list.get(i).getCld_itm_id()));
                    model.setReason(ReasonTableAdapter.getSingleArabicReasonName(list.get(i).getRsn_id()));
                }


                model.setCaseQty(list.get(i).getH_uom_qty());
                model.setItemId(list.get(i).getCld_itm_id());
                model.setSpec(list.get(i).getSpec());
                model.setWeighing_item(list.get(i).getWeighing_item());
                Log.d("case", list.get(i).getH_uom_qty());
                model.setPieceQty(list.get(i).getL_uom_qty());
                model.setInvoiceNo(list.get(i).getRet_Invoice_No());
                //model.setMode(list.get(i).getMode());
                model.setMode("Offline");
                model.setCasePrice(list.get(i).getH_uom_price());
                model.setPiecePrice(list.get(i).getL_uom_price());
                // model.setH_uom_name(list.get(i).getH_uom_name());
                // model.setL_uom_name(list.get(i).getL_uom_name());

                model.setH_uom_name(ItemsUOMTableAdapter.getSingleUomName(list.get(i).getH_uom_id()));
                model.setL_uom_name(ItemsUOMTableAdapter.getSingleUomName(list.get(i).getL_uom_id()));

                model.setH_uom_id(list.get(i).getH_uom_id());
                model.setL_uom_id(list.get(i).getL_uom_id());
                model.setH_uom_upc(list.get(i).getH_uom_upc());
                model.setL_uom_upc(list.get(i).getL_uom_upc());
                model.setPrn_trn_id(list.get(i).getPrm_trn_id());
                model.setPrm_id(list.get(i).getPrm_id());
                model.setItem_img(list.get(i).getItem_img());
                model.setHigherSpclPriceId(list.get(i).getHigherSpclPriceId());
                model.setLowerSpclPriceId(list.get(i).getLowerSpclPriceId());

                //Double subTotal = Double.parseDouble(list.get(i).getCaseQty()) * Double.parseDouble(list.get(i).getCasePrice()) +
                //        Double.parseDouble(list.get(i).getPieceQty()) * Double.parseDouble(list.get(i).getPiecePrice());
                //String SubTot = String.format("%.2f", subTotal);
                model.setAmount(SubTot);

                if (enabled.equals("")) {
                    model.setIsVatEnabled("Y");
                } else {
                    model.setIsVatEnabled(enabled);
                }
                //model.setVatPercentage(CustomerItemsTableAdapter.getSingleVatPercent(customer_id, list.get(i).getCld_itm_id()));
                model.setVatPercentage(RouteItemsTableAdapter.getvatpercentage(customer_id, list.get(i).getCld_itm_id()));
                itemList.add(model);

            }

            returnAdapter.notifyDataSetChanged();
            priceCalculation(1);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }


    private void fontSizeAssign(float i) {
        tvActivityTitle.setTextSize(i + 2);

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("transaction_id", transaction_id);
        outState.putString("payment_type", payment_type);
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            payment_type = getIntent().getStringExtra("payment_type");
            PageName = getIntent().getStringExtra("PageName");
            retType = getIntent().getStringExtra("retType");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    private void cast() {
        try {

            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            ivAddReceipt = findViewById(R.id.iv_add_receipt_ar_collection);
            llAddReceipt = findViewById(R.id.li_add_receipt);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            ivBarcode = findViewById(R.id.iv_barcode_return);
            tvCsElgQty = findViewById(R.id.tv_cs_elgqty_value_return);
            tvPcElgQty = findViewById(R.id.tv_pc_elgqty_value_return);
            tvTotalAmt = findViewById(R.id.tv_total_return);
            tvSubTotalAmt = findViewById(R.id.tv_sub_total_val_return);
            rlhide = findViewById(R.id.rl_layout_hide);
            tvVatAmt = findViewById(R.id.tv_vat_val_return);
            tvPrm_Id = findViewById(R.id.tv_prm_id);
            tvHeaderTotalAmount = findViewById(R.id.tv_total_val_return_detail);
            etCsRtnQty = findViewById(R.id.et_cs_rtnqty_value_return);
            etPcRtnQty = findViewById(R.id.et_pc_rtnqty_value_return);
            tvDisc = findViewById(R.id.tv_disc);
            btnAddItem = findViewById(R.id.btn_add_item_return);
            btnProceed = findViewById(R.id.btn_proceed_return);
            btnAddBatch = findViewById(R.id.btn_add_item_batch_return);
            btnAddSerial = findViewById(R.id.btn_add_item_serial_return);
            liViewAllItems = (LinearLayout) findViewById(R.id.li_expanded_return);
            cvSelectItem = findViewById(R.id.cv_spinner1);
            cvDelNote = findViewById(R.id.cv_del_note_return);
            tvSelectItem = findViewById(R.id.sp_select_item_return);
            tvReturnReason = findViewById(R.id.tv_return_reason_return);
            tvDelNo = findViewById(R.id.tv_del_no_return);
            reasonSpinner = findViewById(R.id.sp_reason_code_return);
            higherUomSpinner = findViewById(R.id.sp_H_uom);
            lowerUomSpinner = findViewById(R.id.sp_L_uom);
            rl_title = albView.findViewById(R.id.rl_title);
            itemListSp = new ArrayList<>();
            deliveryNoteList = new ArrayList<>();
            reasonList = new ArrayList<>();
            higherUomList = new ArrayList<>();
            lowerUomList = new ArrayList<>();
            tvItemName = findViewById(R.id.sp_select_item_return);
            tvDelNoteName = findViewById(R.id.tv_del_note_name_return);
            progressBar = new ProgressBar(this);
            languageManager = new LanguageManager(this);

            tvElg_H_uom = findViewById(R.id.tv_H_uom_elg_name);
            tvElg_L_uom = findViewById(R.id.tv_L_uom_elg_name);
            tvElg_H_uom_id = findViewById(R.id.tv_H_uom_elg_qty_uomId);
            tvElg_L_uom_id = findViewById(R.id.tv_L_uom_elg_qty_uom_id);

            tvRet_H_uom_id = findViewById(R.id.tv_H_uom_ret_qty_uom_id);
            tvRet_L_uom_id = findViewById(R.id.tv_L_uom_ret_qty_uom_id);
            tvRet_H_uom = findViewById(R.id.tv_H_uom_ret_name);
            tvRet_L_uom = findViewById(R.id.tv_L_uom_ret_name);
            tvRet_H_uom_price = findViewById(R.id.tv_H_uom_elg_price);
            tvRet_L_uom_price = findViewById(R.id.tv_L_uom_elg_qty_uom_price);


//        etCsReturn = findViewById(R.id.et_cs_rtnqty_value_return);
//        etDzReturn = findViewById(R.id.et_pc_rtnqty_value_return);

            csPlusIv = findViewById(R.id.iv_plus_case_return_activity);
            csMinusIv = findViewById(R.id.iv_minus_case_return_activity);
            pcPlusIv = findViewById(R.id.iv_plus2_case_return_activity);
            pcMinusIV = findViewById(R.id.iv_minus2_case_return_activity);

            tvPc = findViewById(R.id.tv_pc_return_activity);
            tvHuom = findViewById(R.id.tv_labeluom_cs_display);
            tvHuomSep = findViewById(R.id.tv_cclabel_ttl_return);
            tvHuomPrice = findViewById(R.id.tv_valueprice_cs_display);
            tvLuom = findViewById(R.id.tv_labeluom_pc_display);
            tvLuomPrice = findViewById(R.id.tv_valueprice_pc_display);
            tvLuomSep = findViewById(R.id.tv_pclabel_ttl_return);
            llPriceChange = findViewById(R.id.ll_pricechange);
            btnPricechangeApproval = findViewById(R.id.btn_pricechange_returnapproval);
            rlPricechange = findViewById(R.id.rl_calculated_values_and_price_change);


            new DismissKeyboard(this, findViewById(R.id.rl_return_activity));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void initValuesToViews() {
        try {
            if (String.valueOf(PageName).equals("GR")) {
                tvActivityTitle.setText(getText(R.string.good_return));
                btnProceed.setVisibility(View.VISIBLE);
                String value = LoginSharedPref.getGrImage();
                if (value.contains("OP")) {
                    llAddReceipt.setVisibility(View.VISIBLE);
                } else {
                    llAddReceipt.setVisibility(View.GONE);
                }
            } else {
                tvActivityTitle.setText(getText(R.string.bad_return));
                if (LoginSharedPref.getRot_OpnRtnImg().equals("Y")) {
                    llAddReceipt.setVisibility(View.VISIBLE);

                } else if (LoginSharedPref.getRot_OpnRtnImg().equals("N")) {
                    llAddReceipt.setVisibility(View.GONE);
                }
            }
            etCsRtnQty.setEnabled(false);
            etPcRtnQty.setEnabled(false);
            String isPriceChange = CustomerTableAdapter.getIsPriceChange(customer_id);
            if (("R").equals(isPriceChange) || ("YorR").equals(isPriceChange)) {
                rlPricechange.setVisibility(View.VISIBLE);
            } else {
                rlPricechange.setVisibility(View.GONE);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }


//    private void setSpinnerDeliveryNote(String itmID) {
//        deliveryNoteList.clear();
//        ArrayList<SpinnerDataModel> list = ReturnItemsTableAdapter.getDeliveryNumber(customer_id, itmID);
//        SpinnerDataModel model = new SpinnerDataModel();
//        model.setName(getResources().getString(R.string.select_delivery_note));
//        model.setId("0");
//        deliveryNoteList.add(model);
//        for (int i = 0; i < list.size(); i++) {
//            SpinnerDataModel model1 = new SpinnerDataModel();
//            model1.setName(list.get(i).getName());
//            model1.setId(list.get(i).getId());
//            deliveryNoteList.add(model1);
//
//        }
//        deliveryNoteAdapter = new SpinnerAdapter(ReturnActivity.this, deliveryNoteList);
//        deliveryNoteSpinner.setAdapter(deliveryNoteAdapter);
//    }

    private void setSpinnerReasonCode() {
        try {

            reasonList.clear();
            ArrayList<SpinnerDataModel> list = ReasonTableAdapter.getAllReasonNew(languageManager.getLang(), PageName);
            SpinnerDataModel model = new SpinnerDataModel();
            model.setName(getResources().getString(R.string.select_return_reason));
            model.setId("0");
            reasonList.add(model);
            for (int i = 0; i < list.size(); i++) {
                SpinnerDataModel model1 = new SpinnerDataModel();
                model1.setName(list.get(i).getName());
                model1.setId(list.get(i).getId());
                reasonList.add(model1);
            }

            reasonAdapter = new SpinnerAdapter(ReturnNewActivity.this, reasonList);
            reasonSpinner.setAdapter(reasonAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void initCustomerRecyclerView() {
        try {

            rvItems = findViewById(R.id.rv_items_return);
            setCustomerLayoutManager();
            returnAdapter = new ReturnNewAdapter(this, itemList, customer_id, payment_type, PageName);
            rvItems.setAdapter(returnAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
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


    private void clearData() {
        itemList.clear();
        returnAdapter.notifyDataSetChanged();
    }

     public boolean isNumberValid(String number) {
         return number.matches("^(?:(?:\\-{1})?\\d*(?:\\.{1}\\d+)?)$") || number.equals(".");
     }
    private void listeners() {
        try {
            ivAddReceipt.setOnClickListener(v -> {
                // showPictureDialog(isImageSet)
                AskPermission();
            });
            cvSelectItem.setOnClickListener(view -> {
                Intent intent = new Intent(this, OpenReturnItemFilterActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("pageName", PageName);
                startActivityForResult(intent, 3);

            });


            csPlusIv.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {

                        if (etCsRtnQty.getText().length() > 0) {
                            if (weighingItem.equals("Y")) {
                                double val = safeParseDouble(etCsRtnQty.getText().toString());
                                if (Double.parseDouble(item_id) > 0) {
                                    val = val + 1;
                                    etCsRtnQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", val));
                                    etCsRtnQty.setSelection(etCsRtnQty.getText().length());
                                }
                            } else {
                                int val = Integer.parseInt(etCsRtnQty.getText().toString());
                                if (Integer.parseInt(item_id) > 0) {
                                    val = val + 1;
                                    etCsRtnQty.setText(String.valueOf(val));
                                    etCsRtnQty.setSelection(etCsRtnQty.getText().length());
                                }

                            }
                        } else {
                            etCsRtnQty.setText("0");
                            resetHUomPriceColorsAndTexts();

                        }

                    }
                }
            });
            csMinusIv.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {

                        if (etCsRtnQty.getText().length() > 0) {
                            if (weighingItem.equals("Y")) {
                                if (safeParseDouble(etCsRtnQty.getText().toString().trim()) != 0) {
                                    double val = safeParseDouble(etCsRtnQty.getText().toString());
                                    val = val - 1;
                                    etCsRtnQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", val));
                                    etCsRtnQty.setSelection(etCsRtnQty.getText().length());

                                }
                            } else {
                                if (Integer.parseInt(etCsRtnQty.getText().toString().trim()) != 0) {
                                    int val = Integer.parseInt(etCsRtnQty.getText().toString());
                                    val = val - 1;
                                    etCsRtnQty.setText(String.valueOf(val));
                                    etCsRtnQty.setSelection(etCsRtnQty.getText().length());

                                }
                            }
                        } else {
                            etCsRtnQty.setText("0");
                            resetHUomPriceColorsAndTexts();
                        }
                    }
                }
            });

            pcPlusIv.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {

                        if (etPcRtnQty.getText().length() > 0) {
                            if (weighingItem.equals("Y")) {
                                double val = Double.parseDouble(etPcRtnQty.getText().toString());
                                if (Double.parseDouble(item_id) > 0) {
                                    val = val + 1;
                                    etPcRtnQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", val));
                                    etPcRtnQty.setSelection(etPcRtnQty.getText().length());
                                }
                            } else {
                                int val = Integer.parseInt(etPcRtnQty.getText().toString());
                                if (Integer.parseInt(item_id) > 0) {
                                    val = val + 1;
                                    etPcRtnQty.setText(String.valueOf(val));
                                    etPcRtnQty.setSelection(etPcRtnQty.getText().length());
                                }
                            }

                        } else {
                            etPcRtnQty.setText("0");
                            resetLUomPriceColorsAndTexts();

                        }
                    }
                }
            });

            pcMinusIV.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {

                        if (etPcRtnQty.getText().length() > 0) {
                            if (weighingItem.equals("Y")) {
                                if (Double.parseDouble(etPcRtnQty.getText().toString().trim()) != 0) {
                                    double val = Double.parseDouble(etPcRtnQty.getText().toString());
                                    val = val - 1;
                                    etPcRtnQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", val));
                                    etPcRtnQty.setSelection(etPcRtnQty.getText().length());
                                }
                            } else {
                                if (Integer.parseInt(etPcRtnQty.getText().toString().trim()) != 0) {
                                    int val = Integer.parseInt(etPcRtnQty.getText().toString());
                                    val = val - 1;
                                    etPcRtnQty.setText(String.valueOf(val));
                                    etPcRtnQty.setSelection(etPcRtnQty.getText().length());
                                }
                            }
                        } else {
                            etPcRtnQty.setText("0");
                            resetLUomPriceColorsAndTexts();
                        }
                    }
                }
            });
            etCsRtnQty.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {

                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {

                }

                @Override
                public void afterTextChanged(Editable s) {
//                if (!(etCsRtnQty.getText().toString().equals(""))) {
////                    if (!(Integer.parseInt(etCsRtnQty.getText().toString()) <= Integer.parseInt(tvCsElgQty.getText().toString()))) {
//                        etCsRtnQty.setText(tvCsElgQty.getText().toString());
//                        etCsRtnQty.setSelection(etCsRtnQty.getText().length());
////                    }
//
//                }
                    if (weighingItem.equals("Y")) {
                        String input = s.toString();

                        if (input.isEmpty()) {
                            etCsRtnQty.removeTextChangedListener(this);
                            etCsRtnQty.setText("0");
                            resetHUomPriceColorsAndTexts();
                            etCsRtnQty.setSelection(etCsRtnQty.getText().length());
                            etCsRtnQty.addTextChangedListener(this);
                            return;
                        }

                        // ✅ Remove leading zeros except for numbers like "0.x"
                        if (input.startsWith("0") && input.length() > 1 && !input.startsWith("0.")) {
                            etCsRtnQty.removeTextChangedListener(this);
                            etCsRtnQty.setText(input.replaceFirst("^0+", ""));
                            etCsRtnQty.setSelection(etCsRtnQty.getText().length());
                            etCsRtnQty.addTextChangedListener(this);
                            return;
                        }

                        // ✅ Limit number of decimal digits while typing
                        int decimalCount = Integer.parseInt(StartEndDayProcessSharedPref.getDecimalcount());
                        if (input.contains(".")) {
                            int index = input.indexOf(".");
                            if (input.length() - index - 1 > decimalCount) {
                                etCsRtnQty.removeTextChangedListener(this);
                                etCsRtnQty.setText(input.substring(0, index + decimalCount + 1));
                                etCsRtnQty.setSelection(etCsRtnQty.getText().length());
                                etCsRtnQty.addTextChangedListener(this);
                                return;
                            }
                        }
                        if (!item_id.equals("0")) {
                            if (etPcRtnQty.getText().toString().trim().isEmpty() || etPcRtnQty.getText().toString().equals("")) {
                                etPcRtnQty.setText("0");
                                resetLUomPriceColorsAndTexts();
                            }
                            if (!(etCsRtnQty.getText().toString().equals("")) || !(etPcRtnQty.getText().toString().equals(""))) {
                                String caseprice, pieceprice, pcQty, csQty;

                                if (lowerUomList.size() > 0) {
                                    pieceprice = lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getReturnPrice();// RouteItemsTableAdapter.getItemPiecePrice(customer_id, item_id);
                                    pieceprice1 = lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getReturnPrice();// RouteItemsTableAdapter.getItemPiecePrice(customer_id, item_id);
                                } else {
                                    pieceprice = "0";
                                }
                                caseprice = higherUomList.get(higherUomSpinner.getSelectedItemPosition()).getReturnPrice(); //RouteItemsTableAdapter.getItemCasePrice(customer_id, item_id);
                                caseprice1 = higherUomList.get(higherUomSpinner.getSelectedItemPosition()).getReturnPrice(); //RouteItemsTableAdapter.getItemCasePrice(customer_id, item_id);

                                Double subTotal = 0.0;
                                if (etPcRtnQty.getText().toString().equals("")) {
                                    pcQty = "0";
                                } else {
                                    pcQty = etPcRtnQty.getText().toString();
                                }
                                if (etCsRtnQty.getText().toString().equals("")) {
                                    csQty = "0";
                                } else {
                                    csQty = etCsRtnQty.getText().toString();
                                }
                                String lUomId = "", itemId = item_id;
                                String hUomId = higherUomList.get(higherUomSpinner.getSelectedItemPosition()).getId();
                                if (lowerUomList.size() > 0) {
                                    lUomId = lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getId();
                                }


                                if (ReturnPriceChangeTempTableAdapter.IsUomExist(itemId, hUomId) > 0) {
                                    String hPrice = ReturnPriceChangeTempTableAdapter.getUpdatedSellingPrice(itemId, hUomId);
                                    if (Integer.parseInt(csQty) > 0) {
                                        caseprice = hPrice;
                                    }
                                }
                                if (ReturnPriceChangeTempTableAdapter.IsUomExist(itemId, lUomId) > 0) {
                                    String lPrice = ReturnPriceChangeTempTableAdapter.getUpdatedSellingPrice(itemId, lUomId);
                                    if (Integer.parseInt(pcQty) > 0) {
                                        pieceprice = lPrice;
                                    }
                                }
                                try {


                                    subTotal = Double.parseDouble(csQty) * Double.parseDouble(caseprice) +
                                            Double.parseDouble(pcQty) * Double.parseDouble(pieceprice);
                                } catch (Exception ex) {
                                    subTotal = 0.0;
                                }
                                String SubTot = String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);
                                tvTotalAmt.setText(" " + SubTot);
                            } else

                                tvTotalAmt.setText("0");

                        }
                    } else {
                        String input = s.toString();

                        if (input.isEmpty()) {
                            etCsRtnQty.removeTextChangedListener(this);
                            etCsRtnQty.setText("0");
                            resetHUomPriceColorsAndTexts();
                            etCsRtnQty.setSelection(etCsRtnQty.getText().length());
                            etCsRtnQty.addTextChangedListener(this);
                            return;
                        }
                        if (input.startsWith("0") && input.length() > 1) {
                            etCsRtnQty.removeTextChangedListener(this);
                            etCsRtnQty.setText(input.replaceFirst("^0+", ""));
                            etCsRtnQty.setSelection(etCsRtnQty.getText().length());
                            etCsRtnQty.addTextChangedListener(this);
                        }
                        if (input.contains(".")) {
                            // Remove decimal and warn
                            etCsRtnQty.setText(input.replace(".", ""));
                            etCsRtnQty.setSelection(etCsRtnQty.getText().length());
//                        Toast.makeText(etCsRtnQty.getContext(), "Decimal quantities are not allowed for non-weighing items.", Toast.LENGTH_SHORT).show();
                        } else if (!isNumberValid(input)) {
                            etCsRtnQty.setText("0");
                            resetLUomPriceColorsAndTexts();
                        } else {
                            if (!item_id.equals("0")) {
                                if (etPcRtnQty.getText().toString().trim().isEmpty() || etPcRtnQty.getText().toString().equals("")) {
                                    etPcRtnQty.setText("0");
                                    resetLUomPriceColorsAndTexts();
                                }
                                if (!(etCsRtnQty.getText().toString().equals("")) || !(etPcRtnQty.getText().toString().equals(""))) {
                                    String caseprice, pieceprice, pcQty, csQty;

                                    if (lowerUomList.size() > 0) {
                                        pieceprice = lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getReturnPrice();// RouteItemsTableAdapter.getItemPiecePrice(customer_id, item_id);
                                        pieceprice1 = lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getReturnPrice();// RouteItemsTableAdapter.getItemPiecePrice(customer_id, item_id);
                                    } else {
                                        pieceprice = "0";
                                    }
                                    caseprice = higherUomList.get(higherUomSpinner.getSelectedItemPosition()).getReturnPrice(); //RouteItemsTableAdapter.getItemCasePrice(customer_id, item_id);
                                    caseprice1 = higherUomList.get(higherUomSpinner.getSelectedItemPosition()).getReturnPrice(); //RouteItemsTableAdapter.getItemCasePrice(customer_id, item_id);

                                    Double subTotal = 0.0;
                                    if (etPcRtnQty.getText().toString().equals("")) {
                                        pcQty = "0";
                                    } else {
                                        pcQty = etPcRtnQty.getText().toString();
                                    }
                                    if (etCsRtnQty.getText().toString().equals("")) {
                                        csQty = "0";
                                    } else {
                                        csQty = etCsRtnQty.getText().toString();
                                    }
                                    String lUomId = "", itemId = item_id;
                                    String hUomId = higherUomList.get(higherUomSpinner.getSelectedItemPosition()).getId();
                                    if (lowerUomList.size() > 0) {
                                        lUomId = lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getId();
                                    }


                                    if (ReturnPriceChangeTempTableAdapter.IsUomExist(itemId, hUomId) > 0) {
                                        String hPrice = ReturnPriceChangeTempTableAdapter.getUpdatedSellingPrice(itemId, hUomId);
                                        if (Integer.parseInt(csQty) > 0) {
                                            caseprice = hPrice;
                                        }
                                    }
                                    if (ReturnPriceChangeTempTableAdapter.IsUomExist(itemId, lUomId) > 0) {
                                        String lPrice = ReturnPriceChangeTempTableAdapter.getUpdatedSellingPrice(itemId, lUomId);
                                        if (Integer.parseInt(pcQty) > 0) {
                                            pieceprice = lPrice;
                                        }
                                    }
                                    try {


                                        subTotal = Double.parseDouble(csQty) * Double.parseDouble(caseprice) +
                                                Double.parseDouble(pcQty) * Double.parseDouble(pieceprice);
                                    } catch (Exception ex) {
                                        subTotal = 0.0;
                                    }
                                    String SubTot = String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);
                                    tvTotalAmt.setText(" " + SubTot);
                                } else

                                    tvTotalAmt.setText("0");

                            }
                        }
                    }
                }
            });


            etPcRtnQty.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {

                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {

                }

                @Override
                public void afterTextChanged(Editable s) {
//                if (!(etPcRtnQty.getText().toString().equals(""))) {
////                    if (!(Integer.parseInt(etPcRtnQty.getText().toString()) <= Integer.parseInt(tvPcElgQty.getText().toString()))) {
//                        etPcRtnQty.setText(tvPcElgQty.getText().toString());
//                        etPcRtnQty.setSelection(etPcRtnQty.getText().length());
////                    }
//
//                }
                    if (weighingItem.equals("Y")) {

                        String input = s.toString();
                        if (input.isEmpty()) {
                            etPcRtnQty.removeTextChangedListener(this);
                            etPcRtnQty.setText("0");
                            resetLUomPriceColorsAndTexts();
                            etPcRtnQty.setSelection(etPcRtnQty.getText().length());
                            etPcRtnQty.addTextChangedListener(this);
                            return;
                        }
                        if (input.startsWith("0") && input.length() > 1) {
                            etPcRtnQty.removeTextChangedListener(this);
                            etPcRtnQty.setText(input.replaceFirst("^0+", ""));
                            etPcRtnQty.setSelection(etPcRtnQty.getText().length());
                            etPcRtnQty.addTextChangedListener(this);
                        }

                        if (!item_id.equals("0")) {
                            if (!(etCsRtnQty.getText().toString().equals("")) || !(etPcRtnQty.getText().toString().equals(""))) {
                                String caseprice, pieceprice, csQty, pcQty;
                                //ReturnItemsTableAdapter.getHUomPrice(deliveryNoteList.get(position).getName(), item_id);
                                if (lowerUomList.size() > 0) {
                                    pieceprice = lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getReturnPrice();// RouteItemsTableAdapter.getItemPiecePrice(customer_id, item_id);
                                    pieceprice1 = lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getReturnPrice();// RouteItemsTableAdapter.getItemPiecePrice(customer_id, item_id);
                                } else {
                                    pieceprice = "0";
                                }
                                caseprice = higherUomList.get(higherUomSpinner.getSelectedItemPosition()).getReturnPrice(); //RouteItemsTableAdapter.getItemCasePrice(customer_id, item_id);
                                caseprice1 = higherUomList.get(higherUomSpinner.getSelectedItemPosition()).getReturnPrice(); //RouteItemsTableAdapter.getItemCasePrice(customer_id, item_id);

                                if (etCsRtnQty.getText().toString().equals("")) {
                                    csQty = "0";
                                } else {
                                    csQty = etCsRtnQty.getText().toString();
                                }
                                if (etPcRtnQty.getText().toString().equals("")) {
                                    pcQty = "0";
                                } else {
                                    pcQty = etPcRtnQty.getText().toString();
                                }
                                String lUomId = "", itemId = item_id;
                                String hUomId = higherUomList.get(higherUomSpinner.getSelectedItemPosition()).getId();
                                if (lowerUomList.size() > 0) {
                                    lUomId = lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getId();
                                }


                                if (ReturnPriceChangeTempTableAdapter.IsUomExist(itemId, hUomId) > 0) {
                                    String hPrice = ReturnPriceChangeTempTableAdapter.getUpdatedSellingPrice(itemId, hUomId);
                                    if (Integer.parseInt(csQty) > 0) {
                                        caseprice = hPrice;
                                    }
                                }
                                if (ReturnPriceChangeTempTableAdapter.IsUomExist(itemId, lUomId) > 0) {
                                    String lPrice = ReturnPriceChangeTempTableAdapter.getUpdatedSellingPrice(itemId, lUomId);
                                    if (Integer.parseInt(pcQty) > 0) {
                                        pieceprice = lPrice;
                                    }
                                }
                                Double subTotal = 0.0;
                                try {


                                    subTotal = Double.parseDouble(csQty) * Double.parseDouble(caseprice) +
                                            Double.parseDouble(pcQty) * Double.parseDouble(pieceprice);
                                } catch (Exception ex) {
                                    subTotal = 0.0;
                                }
                                String SubTot = String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);
                                tvTotalAmt.setText(" " + SubTot);
                            } else

                                tvTotalAmt.setText("0");
                        }
                    } else {
                        String input = s.toString();
                        if (input.isEmpty()) {
                            etPcRtnQty.removeTextChangedListener(this);
                            etPcRtnQty.setText("0");
                            resetLUomPriceColorsAndTexts();
                            etPcRtnQty.setSelection(etPcRtnQty.getText().length());
                            etPcRtnQty.addTextChangedListener(this);
                            return;
                        }
                        if (input.startsWith("0") && input.length() > 1) {
                            etPcRtnQty.removeTextChangedListener(this);
                            etPcRtnQty.setText(input.replaceFirst("^0+", ""));
                            etPcRtnQty.setSelection(etPcRtnQty.getText().length());
                            etPcRtnQty.addTextChangedListener(this);
                        }

                        if (input.contains(".")) {
                            // Remove decimal and warn
                            etPcRtnQty.setText(input.replace(".", ""));
                            etPcRtnQty.setSelection(etPcRtnQty.getText().length());
//                        Toast.makeText(etCsRtnQty.getContext(), "Decimal quantities are not allowed for non-weighing items.", Toast.LENGTH_SHORT).show();
                        } else if (!isNumberValid(input)) {
                            etPcRtnQty.setText("0");
                            resetLUomPriceColorsAndTexts();
                        } else {
                            if (!item_id.equals("0")) {
                                if (!(etCsRtnQty.getText().toString().equals("")) || !(etPcRtnQty.getText().toString().equals(""))) {
                                    String caseprice, pieceprice, csQty, pcQty;
                                    //ReturnItemsTableAdapter.getHUomPrice(deliveryNoteList.get(position).getName(), item_id);
                                    if (lowerUomList.size() > 0) {
                                        pieceprice = lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getReturnPrice();// RouteItemsTableAdapter.getItemPiecePrice(customer_id, item_id);
                                        pieceprice1 = lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getReturnPrice();// RouteItemsTableAdapter.getItemPiecePrice(customer_id, item_id);
                                    } else {
                                        pieceprice = "0";
                                    }
                                    caseprice = higherUomList.get(higherUomSpinner.getSelectedItemPosition()).getReturnPrice(); //RouteItemsTableAdapter.getItemCasePrice(customer_id, item_id);
                                    caseprice1 = higherUomList.get(higherUomSpinner.getSelectedItemPosition()).getReturnPrice(); //RouteItemsTableAdapter.getItemCasePrice(customer_id, item_id);

                                    if (etCsRtnQty.getText().toString().equals("")) {
                                        csQty = "0";
                                    } else {
                                        csQty = etCsRtnQty.getText().toString();
                                    }
                                    if (etPcRtnQty.getText().toString().equals("")) {
                                        pcQty = "0";
                                    } else {
                                        pcQty = etPcRtnQty.getText().toString();
                                    }
                                    String lUomId = "", itemId = item_id;
                                    String hUomId = higherUomList.get(higherUomSpinner.getSelectedItemPosition()).getId();
                                    if (lowerUomList.size() > 0) {
                                        lUomId = lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getId();
                                    }


                                    if (ReturnPriceChangeTempTableAdapter.IsUomExist(itemId, hUomId) > 0) {
                                        String hPrice = ReturnPriceChangeTempTableAdapter.getUpdatedSellingPrice(itemId, hUomId);
                                        if (Integer.parseInt(csQty) > 0) {
                                            caseprice = hPrice;
                                        }
                                    }
                                    if (ReturnPriceChangeTempTableAdapter.IsUomExist(itemId, lUomId) > 0) {
                                        String lPrice = ReturnPriceChangeTempTableAdapter.getUpdatedSellingPrice(itemId, lUomId);
                                        if (Integer.parseInt(pcQty) > 0) {
                                            pieceprice = lPrice;
                                        }
                                    }
                                    Double subTotal = 0.0;
                                    try {


                                        subTotal = Double.parseDouble(csQty) * Double.parseDouble(caseprice) +
                                                Double.parseDouble(pcQty) * Double.parseDouble(pieceprice);
                                    } catch (Exception ex) {
                                        subTotal = 0.0;
                                    }
                                    String SubTot = String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);
                                    tvTotalAmt.setText(" " + SubTot);
                                } else

                                    tvTotalAmt.setText("0");
                            }
                        }
                    }
                }
            });
            btnProceed.setOnClickListener(view -> {
                if (itemList.size() > 0) {
                    showAlertDialog("", getResources().getString(R.string.Do_you_wish_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "proceed");

                } else {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Add_some_items), getResources().getString(R.string.ok), "", "alert");
                }
            });

            btnAddItem.setOnClickListener(v -> {


                if (!item_id.equals("0")) {
                    if (validating()) {

                        //if (!isExists(item_id, deliveryNoteList.get(deliveryNoteSpinner.getSelectedItemPosition()).getId())) {
                        if (!isExists2(item_id)) {
                            String SalID = ReturnItemsTableAdapter.getSalID(tvDelNoteName.getText().toString());
                            //String SalID = ReturnItemsTableAdapter.getSalID(delNoteName);


                            if (Integer.parseInt(pKey) > 0) {
                                flag = "1";
                            }
                            if (etCsRtnQty.getText().toString().trim().equals("")) {
                                etCsRtnQty.setText("0");
                                resetHUomPriceColorsAndTexts();
                            }
                            if (etPcRtnQty.getText().toString().trim().equals("")) {
                                etPcRtnQty.setText("0");
                                resetLUomPriceColorsAndTexts();
                            }
                            double csQty = 0.0;
                            double pcQty = 0.0;

                            try {
                                csQty = Double.parseDouble(etCsRtnQty.getText().toString().trim().isEmpty() ? "0" : etCsRtnQty.getText().toString().trim());
                                pcQty = Double.parseDouble(etPcRtnQty.getText().toString().trim().isEmpty() ? "0" : etPcRtnQty.getText().toString().trim());
                            } catch (NumberFormatException e) {
                                csQty = 0.0;
                                pcQty = 0.0;
                            }

                            String higherPrice = higherUomList.get(higherUomSpinner.getSelectedItemPosition()).getReturnPrice();
                            String lowerPrice = "0";
                            if (lowerUomList.size() > 0)
                                lowerPrice = RouteItemsSelUOMTableAdapter.getUomReturnPrice(item_id, lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getId(), customer_id, payment_type);
                            else
                                lowerPrice = "0";

                            double priceH = 0.0;
                            double priceL = 0.0;

                            try {
                                priceH = Double.parseDouble(higherPrice.trim());
                            } catch (Exception ignored) {
                            }
                            try {
                                priceL = Double.parseDouble(lowerPrice.trim());
                            } catch (Exception ignored) {
                            }

                            if (validating()) {

                                Double totdiscamt = 0.0;
                                int Luomupc;
                                Double linetotal;
                                //if (!isExists(item_id, deliveryNoteList.get(deliveryNoteSpinner.getSelectedItemPosition()).getId())) {
                                if (!isExists2(item_id)) {
                                    if (reasonList.get(reasonSpinner.getSelectedItemPosition()).getId().equals("0") && etCsRtnQty.getText().toString().trim().equals("0") && etPcRtnQty.getText().toString().trim().equals("0")) {
                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Please_select_reason_qty), getResources().getString(R.string.ok), "", "alert");
                                    } else if (reasonList.get(reasonSpinner.getSelectedItemPosition()).getId().equals("0")) {
                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_return_reason), getResources().getString(R.string.ok), "", "alert");
                                    } else if (csQty == 0.0 && pcQty == 0.0) {
                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Please_select_qty), getResources().getString(R.string.ok), "", "alert");
                                    } else if (csQty > 0 && priceH == 0.0) {
                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.price_is_zero), getResources().getString(R.string.ok), "", "alert");
                                    } else if (pcQty > 0 && priceL == 0.0) {
                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.price_is_zero), getResources().getString(R.string.ok), "", "alert");
                                    } else {
                                        SalesDetailDataModel prvModel = new SalesDetailDataModel();
                                        prvModel.setCld_itm_id(item_id);


                                        if (!(chequeImageBitmap == null)) {
                                            ByteArrayOutputStream stream = new ByteArrayOutputStream();
                                            chequeImageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
                                            byte[] byteArrayImg = stream.toByteArray();
//                            chequeImageBitmap = null;
//                            String encodedImg = Base64.encodeToString(byteArrayImg, Base64.DEFAULT);
                                            prvModel.setItem_img(byteArrayImg);
                                        } else {
                                            prvModel.setItem_img(null);
                                        }

                                        String modetype = "";
                                        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                                        if (status.isConnected() != null) {
                                            prvModel.setMode(Variables.ONLINE);
                                            prvModel.setOrdId("0");
                                            prvModel.setSalNumber("0");

                                        } else {
                                            prvModel.setMode(Variables.OFFLINE);
                                            prvModel.setSalId("0");
                                            prvModel.setSalNumber("0");
                                        }


                                        prvModel.setRsn_id(reasonList.get(reasonSpinner.getSelectedItemPosition()).getId());


                                        //m                                prvModel.setCasePrice(RouteItemsSelUOMTableAdapter.getUomReturnPrice(item_id, higherUomList.get(higherUomSpinner.getSelectedItemPosition()).getId(), customer_id, payment_type));
                                        prvModel.setUpdatedHuomPrice(tvHuomPrice.getText().toString().trim());
                                        prvModel.setUpdatedLuomPrice(tvLuomPrice.getText().toString().trim());
                                        prvModel.setH_uom_id(higherUomList.get(higherUomSpinner.getSelectedItemPosition()).getId());

                                        double caseprice = 0.0, pieceprice = 0.0;
                                        caseprice = Double.parseDouble(higherUomList.get(higherUomSpinner.getSelectedItemPosition()).getReturnPrice());

                                        // ✅ Updated logic to check from return price table first
                                        if (lowerUomList.size() > 0) {
                                            prvModel.setL_uom_id(lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getId());
                                            pieceprice = Double.parseDouble(lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getReturnPrice());
                                        } else {
                                            prvModel.setL_uom_id("0");
                                            pieceprice = 0.0;
                                        }

                                        String itemId = item_id;
                                        String hUomId = prvModel.getH_uom_id();
                                        String lUomId = prvModel.getL_uom_id();

                                        if (ReturnPriceChangeTempTableAdapter.IsUomExist(itemId, hUomId) > 0) {
                                            String hPrice = ReturnPriceChangeTempTableAdapter.getUpdatedSellingPrice(itemId, hUomId);
                                            String specialPriceId = ReturnPriceChangeTempTableAdapter.getSpecialPriceId(itemId, hUomId);
                                            prvModel.setCasePrice(hPrice != null ? hPrice : "0");
                                            caseprice = Double.parseDouble(hPrice);
                                            prvModel.setHuomChange("Y");
                                            prvModel.setHigherSpclPriceId(specialPriceId);
                                        } else {
                                            prvModel.setCasePrice(higherUomList.get(higherUomSpinner.getSelectedItemPosition()).getReturnPrice());
                                            prvModel.setHuomChange("N");
                                            if (higherUomList.size() > 0)
                                                prvModel.setHigherSpclPriceId(higherUomList.get(higherUomSpinner.getSelectedItemPosition()).getSplPriceId());
                                            else
                                                prvModel.setHigherSpclPriceId("0");

                                        }

                                        if (ReturnPriceChangeTempTableAdapter.IsUomExist(itemId, lUomId) > 0) {
                                            String lPrice = ReturnPriceChangeTempTableAdapter.getUpdatedSellingPrice(itemId, lUomId);
                                            String specialPriceId = ReturnPriceChangeTempTableAdapter.getSpecialPriceId(itemId, lUomId);
                                            prvModel.setPiecePrice(lPrice != null ? lPrice : "0");
                                            pieceprice = Double.parseDouble(lPrice);
                                            prvModel.setLuomChange("Y");
                                            prvModel.setLowerSpclPriceId(specialPriceId);
                                        } else {
                                            if (lowerUomList.size() > 0) {
                                                prvModel.setPiecePrice(lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getReturnPrice());
                                                prvModel.setLowerSpclPriceId(lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getSplPriceId());
                                            } else {
                                                prvModel.setPiecePrice("0");
                                                prvModel.setLowerSpclPriceId("0");
                                            }

                                            prvModel.setLuomChange("N");
                                        }


                                        //                                if(Double.parseDouble(prvModel.getCasePrice())!=Double.parseDouble(prvModel.getUpdatedHuomPrice())&&Double.parseDouble(prvModel.getUpdatedHuomPrice())!=0){
//                                    caseprice=Double.parseDouble(prvModel.getUpdatedHuomPrice());
//                                    prvModel.setHuomChange("Y");
//                                }
//                                else {
//                                    caseprice = Double.parseDouble(prvModel.getCasePrice());
//                                    prvModel.setHuomChange("N");
//                                }
//
//                                if(Double.parseDouble(prvModel.getPiecePrice())!=Double.parseDouble(prvModel.getUpdatedLuomPrice())&&Double.parseDouble(prvModel.getUpdatedLuomPrice())!=0){
//
//                                    pieceprice=Double.parseDouble(prvModel.getUpdatedLuomPrice());
//                                    prvModel.setLuomChange("Y");
//                                }
//                                else {
//                                    pieceprice = Double.parseDouble(prvModel.getPiecePrice());
//                                    prvModel.setLuomChange("N");
//                                }

                                        if (lowerUomList.size() > 0) {
//                                prvModel.setPiecePrice(lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getReturnPrice());
//m                                    prvModel.setPiecePrice(RouteItemsSelUOMTableAdapter.getUomReturnPrice(item_id, lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getId(), customer_id, payment_type));
                                            prvModel.setPieceQty(etPcRtnQty.getText().toString().trim());
                                            prvModel.setL_uom_id(lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getId());
                                            prvModel.setL_uom_name(lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getName());
                                            Luomupc = Integer.parseInt(lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getUpc());
                                            prvModel.setL_uom_upc(lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getUpc());
                                            prvModel.setLowerSpclPriceId(lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getSplPriceId());
//                                linetotal = (Double.parseDouble(etCsRtnQty.getText().toString().trim()) * Double.parseDouble(higherUomList.get(higherUomSpinner.getSelectedItemPosition()).getReturnPrice()) +
//                                        Double.parseDouble(etPcRtnQty.getText().toString().trim()) * Double.parseDouble(lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getReturnPrice()));
////m                                    linetotal = (Double.parseDouble(etCsRtnQty.getText().toString().trim()) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomReturnPrice(item_id, higherUomList.get(higherUomSpinner.getSelectedItemPosition()).getId(), customer_id, payment_type)) +
//m                                            Double.parseDouble(etPcRtnQty.getText().toString().trim()) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomReturnPrice(item_id, lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getId(), customer_id, payment_type)));
                                            linetotal = (Double.parseDouble(etCsRtnQty.getText().toString().trim()) * caseprice +
                                                    Double.parseDouble(etPcRtnQty.getText().toString().trim()) * pieceprice);

                                        } else {
                                            prvModel.setPiecePrice("0");
                                            prvModel.setPieceQty("0");
                                            prvModel.setL_uom_id("0");
                                            prvModel.setL_uom_name("-");
                                            Luomupc = 0;
                                            prvModel.setL_uom_upc("0");
                                            prvModel.setLowerSpclPriceId("0");
//                                    linetotal = (Double.parseDouble(etCsRtnQty.getText().toString().trim()) * Double.parseDouble(higherUomList.get(higherUomSpinner.getSelectedItemPosition()).getReturnPrice()));
                                            linetotal = (Double.parseDouble(etCsRtnQty.getText().toString().trim()) * caseprice);
                                        }

                                        ;
                                        //Log.d("case",RouteItemsTableAdapter.getItemCasePrice(customer_id, item_id));
                                        //Log.d("piece",RouteItemsTableAdapter.getItemPiecePrice(customer_id, item_id));
//                    prvModel.setUpc(CustomerItemsTableAdapter.getItemUPC(customer_id, item_id));
                                        prvModel.setEcaseqty("0");
                                        prvModel.setEpieceqty("0");
                                        prvModel.setCaseQty(etCsRtnQty.getText().toString().trim());


                                        prvModel.setH_uom_name(higherUomList.get(higherUomSpinner.getSelectedItemPosition()).getName());


                                        int Huomupc = Integer.parseInt(higherUomList.get(higherUomSpinner.getSelectedItemPosition()).getUpc());

                                        prvModel.setH_uom_upc(higherUomList.get(higherUomSpinner.getSelectedItemPosition()).getUpc());

                                        prvModel.setSal_id("");
                                        prvModel.setSpa_prm_id(tvPrm_Id.getText().toString().trim());
                                        //prvModel.setH_uom_id(ReturnItemsTableAdapter.getHUomID(deliveryNoteList.get(deliveryNoteSpinner.getSelectedItemPosition()).getName(), item_id));
                                        //prvModel.setL_uom_id(ReturnItemsTableAdapter.getLUomID(deliveryNoteList.get(deliveryNoteSpinner.getSelectedItemPosition()).getName(), item_id));
                                        prvModel.setUpc(RouteItemsTableAdapter.getPrdUpc(item_id));
                                        //int upc=Integer.parseInt(RouteItemsTableAdapter.getPrdUpc(item_id));
//                                int tot = (Huomupc * Integer.parseInt(etCsRtnQty.getText().toString().trim())) +
//                                        (Luomupc * Integer.parseInt(etPcRtnQty.getText().toString().trim()));
//                            Double Disc = tot * Double.parseDouble(tvDisc.getText().toString().trim());
                                        prvModel.setDiscount("0");

                                        String LineTot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", linetotal);
                                        prvModel.setLineTotal(LineTot);
                                        prvModel.setPrm_trn_id("0");
                                        prvModel.setPrm_id("0");
                                        String enabled = CustomerTableAdapter.getVatEnabled(customer_id);
                                        if (enabled.equals("")) {
                                            prvModel.setIsVatEnabled("Y");
                                        } else {
                                            prvModel.setIsVatEnabled(enabled);
                                        }

                                        //prvModel.setVatPercent(CustomerItemsTableAdapter.getSingleVatPercent(customer_id, item_id));
                                        prvModel.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, item_id));
                                        prvModel.setOrdId("0");
                                        prvModel.setSpec(spec);
                                        prvModel.setWeighing_item(weighingItem);
                                        sales_details.add(prvModel);

                                        ReturnArrayList rwModel = new ReturnArrayList();
                                        //rwModel.setOrderType(orderList.get(orderTypeSpinner.getSelectedItemPosition()).getName());
//                            rwModel.setItemName(item_name);
                                        rwModel.setItemName(item_name);
                                        rwModel.setPrn_trn_id("0");
                                        rwModel.setPrm_id("0");
                                        rwModel.setInvoiceNo("0");
                                        rwModel.setReason(reasonList.get(reasonSpinner.getSelectedItemPosition()).getName());
                                        rwModel.setCaseQty(etCsRtnQty.getText().toString().trim());
                                        rwModel.setPieceQty(etPcRtnQty.getText().toString().trim());
                                        rwModel.setUpdatedHuomPrice(tvHuomPrice.getText().toString().trim());
                                        rwModel.setUpdatedLuomPrice(tvLuomPrice.getText().toString().trim());
                                        rwModel.setSal_id("");
                                        rwModel.setSpa_prm_id("0");
                                        rwModel.setCasePrice(prvModel.getCasePrice());
                                        rwModel.setPiecePrice(prvModel.getPiecePrice());
                                        rwModel.setH_uom_id(prvModel.getH_uom_id());
                                        rwModel.setL_uom_id(prvModel.getL_uom_id());
                                        rwModel.setH_uom_name(prvModel.getH_uom_name());
                                        rwModel.setL_uom_name(prvModel.getL_uom_name());
                                        rwModel.setH_uom_upc(prvModel.getH_uom_upc());
                                        rwModel.setL_uom_upc(prvModel.getL_uom_upc());
                                        rwModel.setHigherSpclPriceId(prvModel.getHigherSpclPriceId());
                                        rwModel.setLowerSpclPriceId(prvModel.getLowerSpclPriceId());

                                        rwModel.setItem_img(prvModel.getItem_img());

                                        String vatEnabled = CustomerTableAdapter.getVatEnabled(customer_id);
                                        if (enabled.equals("")) {
                                            rwModel.setIsVatEnabled("Y");
                                        } else {
                                            rwModel.setIsVatEnabled(enabled);
                                        }
                                        //rwModel.setVatPercentage(CustomerItemsTableAdapter.getSingleVatPercent(customer_id, prvModel.getCld_itm_id()));
                                        rwModel.setVatPercentage(RouteItemsTableAdapter.getvatpercentage(customer_id, prvModel.getCld_itm_id()));
                                        Log.d("CaseQty", prvModel.getCaseQty().toString());
                                        Log.d("PieceQty", prvModel.getPieceQty().toString());
                                        Log.d("CasePrice", prvModel.getCasePrice().toString());
                                        Log.d("PiecePrice", prvModel.getPiecePrice().toString());

                                        rwModel.setMode(prvModel.getMode());

                                        rwModel.setDln_delivery_no(prvModel.getSalNumber());

                                        double actualcaseprice = 0.0, actualpieceprice = 0.0;
                                        actualcaseprice = Double.parseDouble(higherUomList.get(higherUomSpinner.getSelectedItemPosition()).getReturnPrice());
                                        if (lowerUomList.size() > 0)
                                            actualpieceprice = Double.parseDouble(lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getReturnPrice());
                                        else
                                            actualpieceprice = 0.0;


                                        Double hprice = 0.00, lprice = 0.00;
                                        if (ReturnPriceChangeTempTableAdapter.IsUomExist(itemId, hUomId) > 0) {
                                            String hPrice = ReturnPriceChangeTempTableAdapter.getUpdatedSellingPrice(itemId, hUomId);
                                            rwModel.setCasePrice(hPrice != null ? hPrice : "0");
                                            hprice = Double.parseDouble(hPrice);
                                            rwModel.setHuomChange("Y");
                                        } else {
                                            rwModel.setCasePrice(higherUomList.get(higherUomSpinner.getSelectedItemPosition()).getReturnPrice());
                                            rwModel.setHuomChange("N");
                                            hprice = Double.parseDouble(rwModel.getCasePrice());
                                        }

                                        if (ReturnPriceChangeTempTableAdapter.IsUomExist(itemId, lUomId) > 0) {
                                            String lPrice = ReturnPriceChangeTempTableAdapter.getUpdatedSellingPrice(itemId, lUomId);
                                            rwModel.setPiecePrice(lPrice != null ? lPrice : "0");
                                            lprice = Double.parseDouble(lPrice);
                                            rwModel.setLuomChange("Y");
                                        } else {
                                            if (lowerUomList.size() > 0)
                                                rwModel.setPiecePrice(lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getReturnPrice());
                                            else
                                                rwModel.setPiecePrice("0");

                                            rwModel.setLuomChange("N");
                                            lprice = Double.parseDouble(rwModel.getPiecePrice());
                                        }


//                                double updatedHuomPrice1 = safeParseDouble(rwModel.getUpdatedHuomPrice());
//                                double originalHuomPrice1 = safeParseDouble(prvModel.getCasePrice());
//
//                                if (originalHuomPrice1 != updatedHuomPrice1 && updatedHuomPrice1 != 0) {
//                                    hprice = updatedHuomPrice1;
//                                    rwModel.setHuomChange("Y");
//                                } else {
//                                    hprice = originalHuomPrice1;
//                                    rwModel.setHuomChange("N");
//                                }
//
//                                double updatedLuomPrice1 = safeParseDouble(rwModel.getUpdatedLuomPrice());
//                                double originalLuomPrice1 = safeParseDouble(prvModel.getPiecePrice());
//
//                                if (originalLuomPrice1 != updatedLuomPrice1 && updatedLuomPrice1 != 0) {
//                                    lprice = updatedLuomPrice1;
//                                    rwModel.setLuomChange("Y");
//                                } else {
//                                    lprice = originalLuomPrice1;
//                                    rwModel.setLuomChange("N");
//                                }

                                        Double subTotal = Double.parseDouble(prvModel.getCaseQty()) * hprice +
                                                Double.parseDouble(prvModel.getPieceQty()) * lprice
                                                - Double.parseDouble(prvModel.getDiscount());

//                                Double subTotal = Double.parseDouble(prvModel.getCaseQty()) * Double.parseDouble(prvModel.getCasePrice()) +
//                                        Double.parseDouble(prvModel.getPieceQty()) * Double.parseDouble(prvModel.getPiecePrice())
//                                        - Double.parseDouble(prvModel.getDiscount());
                                        String SubTot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);
                                        rwModel.setAmount(SubTot);
                                        rwModel.setDiscount("0");
                                        rwModel.setItemId(item_id);
                                        rwModel.setSpec(spec);
                                        rwModel.setWeighing_item(weighingItem);
                                        Double ActualsubTotal = Double.parseDouble(prvModel.getCaseQty()) * actualcaseprice +
                                                Double.parseDouble(prvModel.getPieceQty()) * actualpieceprice
                                                - Double.parseDouble(prvModel.getDiscount());

                                        String ActualSubTot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", ActualsubTotal);

                                        rwModel.setTotAmt_NoPriceChange(ActualSubTot);
                                        rwModel.setPageName(PageName);

                                        itemList.add(rwModel);
                                        TempReturnListTableAdapter.insertReturnDetail(rwModel);
                                        loadReturnItemsForListing();

//                                returnAdapter.notifyDataSetChanged();


                                        item_id = "0";
//                            item_name = getString(R.string.select_item);
//                            tvItemName.setText(item_name);
                                        itemName = getString(R.string.select_item);
                                        tvItemName.setText(itemName);
                                        reasonSpinner.setSelection(0);
                                        priceCalculation(0);

                                        etCsRtnQty.clearFocus();

                                        etCsRtnQty.setText("");

                                        etPcRtnQty.setText("");

                                        setViewsVisibility(View.INVISIBLE, tvLuom, tvLuomPrice, tvLuomSep);

                                        setViewsVisibility(View.INVISIBLE, tvHuom, tvHuomPrice, tvHuomSep);

                                        tvHuomPrice.setTextColor(this.getResources().getColor(R.color.grey_three));
                                        tvHuom.setTextColor(this.getResources().getColor(R.color.grey_three));
                                        tvLuomPrice.setTextColor(this.getResources().getColor(R.color.grey_three));
                                        tvLuom.setTextColor(this.getResources().getColor(R.color.grey_three));

                                        removeExistingImage();

                                        // tvTotalAmt.setText("0.000");
                                        tvTotalAmt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble("0")));

//                                setHigherUomSpinner();
                                        inv_date = "";
                                        etCsRtnQty.setEnabled(false);
                                        etPcRtnQty.setEnabled(false);
                                    }
                                } else {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Already_add_this_item), getResources().getString(R.string.ok), "", "alert");

                                }
                            }

                        } else {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Already_add_this_item), getResources().getString(R.string.ok), "", "alert");

                        }

                    }
                } else {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Please_add_an_item), getResources().getString(R.string.ok), "", "alert");
                }


            });
            btnAddBatch.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    double csQty = 0.0;
                    double pcQty = 0.0;
                    try {
                        csQty = Double.parseDouble(etCsRtnQty.getText().toString().trim().isEmpty() ? "0" : etCsRtnQty.getText().toString().trim());
                        pcQty = Double.parseDouble(etPcRtnQty.getText().toString().trim().isEmpty() ? "0" : etPcRtnQty.getText().toString().trim());
                    } catch (NumberFormatException e) {
                        csQty = 0.0;
                        pcQty = 0.0;
                    }

                    String higherPrice = higherUomList.get(higherUomSpinner.getSelectedItemPosition()).getReturnPrice();
                    String lowerPrice = "0";
                    if (lowerUomList.size() > 0)
                        lowerPrice = RouteItemsSelUOMTableAdapter.getUomReturnPrice(item_id, lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getId(), customer_id, payment_type);
                    else
                        lowerPrice = "0";

                    double priceH = 0.0;
                    double priceL = 0.0;

                    try {
                        priceH = Double.parseDouble(higherPrice.trim());
                    } catch (Exception ignored) {
                    }
                    try {
                        priceL = Double.parseDouble(lowerPrice.trim());
                    } catch (Exception ignored) {
                    }
                    if (validating()) {
                        if (!isExists2(item_id)) {
                            if (Integer.parseInt(pKey) > 0) {
                                flag = "1";
                            }
                            if (reasonList.get(reasonSpinner.getSelectedItemPosition()).getId().equals("0") && etCsRtnQty.getText().toString().trim().equals("0") && etPcRtnQty.getText().toString().trim().equals("0")) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Please_select_reason_qty), getResources().getString(R.string.ok), "", "alert");
                            } else if (reasonList.get(reasonSpinner.getSelectedItemPosition()).getId().equals("0")) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_return_reason), getResources().getString(R.string.ok), "", "alert");
                            } else if (csQty == 0.0 && pcQty == 0.0) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Please_select_qty), getResources().getString(R.string.ok), "", "alert");
                            } else if (csQty > 0 && priceH == 0.0) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.price_is_zero), getResources().getString(R.string.ok), "", "alert");
                            } else if (pcQty > 0 && priceL == 0.0) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.price_is_zero), getResources().getString(R.string.ok), "", "alert");
                            } else {
                                TempOpenReturnBatchTableAdapter.deleteByItemId(item_id, PageName, spec);

                                String imagePath = null;
                                if (chequeImageBitmap != null) {
                                    imagePath = saveImageToFile(chequeImageBitmap);
                                }
                                Intent intent = new Intent(ReturnNewActivity.this, OpenReturnBatchActivity.class);
                                if (imagePath != null) {
                                    intent.putExtra("imageFilePath", imagePath);
                                } else {
                                    intent.putExtra("imageFilePath", "");
                                }
                                intent.putExtra("ItemId", item_id);
//                        intent.putExtra("ItemCode", model.getItemCode());
                                intent.putExtra("ItemName", item_name);
                                intent.putExtra("retType", retType);
                                if (csQty > 0) {
                                    intent.putExtra("reqHuom", higherUomList.get(higherUomSpinner.getSelectedItemPosition()).getId());
                                    intent.putExtra("reqHuomName", higherUomList.get(higherUomSpinner.getSelectedItemPosition()).getName());
                                    intent.putExtra("reqHuomUPC", higherUomList.get(higherUomSpinner.getSelectedItemPosition()).getUpc());
                                    intent.putExtra("reqHQty", etCsRtnQty.getText().toString().trim());
                                    intent.putExtra("higherReturnPrice", higherUomList.get(higherUomSpinner.getSelectedItemPosition()).getReturnPrice());
                                } else {
                                    intent.putExtra("reqHuom", "0");
                                    intent.putExtra("reqHuomName", "");
                                    intent.putExtra("reqHuomUPC", "0");
                                    intent.putExtra("reqHQty", "0");
                                    intent.putExtra("higherReturnPrice", "0");
                                }
                                if (lowerUomList.size() > 0) {
                                    if (pcQty > 0) {
                                        intent.putExtra("reqLuomId", lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getId());
                                        intent.putExtra("reqLuomName", lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getName());
                                        intent.putExtra("reqLuomUpc", lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getUpc());
                                        intent.putExtra("reqLQty", etPcRtnQty.getText().toString().trim());
                                        intent.putExtra("lowerReturnPrice", lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getReturnPrice());
                                    } else {
                                        intent.putExtra("reqLuomId", "0");
                                        intent.putExtra("reqLuomName", "");
                                        intent.putExtra("reqLuomUpc", "0");
                                        intent.putExtra("reqLQty", "0");
                                        intent.putExtra("lowerReturnPrice", "0");
                                    }


                                } else {
                                    intent.putExtra("reqLuomId", "0");
                                    intent.putExtra("reqLuomName", "");
                                    intent.putExtra("reqLuomUpc", "0");
                                    intent.putExtra("reqLQty", "0");
                                    intent.putExtra("lowerReturnPrice", "0");
                                }
                                intent.putExtra("customer_id", customer_id);
                                intent.putExtra("payment_type", payment_type);
                                intent.putExtra("reasonName", reasonList.get(reasonSpinner.getSelectedItemPosition()).getName());
                                intent.putExtra("reasonId", reasonList.get(reasonSpinner.getSelectedItemPosition()).getId());
                                intent.putExtra("page", "returnHome");
                                intent.putExtra("PageName", PageName);
                                intent.putExtra("spec", spec);
                                intent.putExtra("weighingItem", weighingItem);
                                startActivityForResult(intent, 4);
                            }
                        } else {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Already_add_this_item), getResources().getString(R.string.ok), "", "alert");

                        }
                    }

                }
            });

            btnAddSerial.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    double csQty = 0.0;
                    double pcQty = 0.0;
                    try {
                        csQty = Double.parseDouble(etCsRtnQty.getText().toString().trim().isEmpty() ? "0" : etCsRtnQty.getText().toString().trim());
                        pcQty = Double.parseDouble(etPcRtnQty.getText().toString().trim().isEmpty() ? "0" : etPcRtnQty.getText().toString().trim());
                    } catch (NumberFormatException e) {
                        csQty = 0.0;
                        pcQty = 0.0;
                    }

                    String higherPrice = higherUomList.get(higherUomSpinner.getSelectedItemPosition()).getReturnPrice();
                    String lowerPrice = "0";
                    if (lowerUomList.size() > 0)
                        lowerPrice = RouteItemsSelUOMTableAdapter.getUomReturnPrice(item_id, lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getId(), customer_id, payment_type);
                    else
                        lowerPrice = "0";

                    double priceH = 0.0;
                    double priceL = 0.0;

                    try {
                        priceH = Double.parseDouble(higherPrice.trim());
                    } catch (Exception ignored) {
                    }
                    try {
                        priceL = Double.parseDouble(lowerPrice.trim());
                    } catch (Exception ignored) {
                    }
                    if (validating()) {
                        if (!isExists2(item_id)) {
                            if (Integer.parseInt(pKey) > 0) {
                                flag = "1";
                            }
                            if (reasonList.get(reasonSpinner.getSelectedItemPosition()).getId().equals("0") && etCsRtnQty.getText().toString().trim().equals("0") && etPcRtnQty.getText().toString().trim().equals("0")) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Please_select_reason_qty), getResources().getString(R.string.ok), "", "alert");
                            } else if (reasonList.get(reasonSpinner.getSelectedItemPosition()).getId().equals("0")) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_reason), getResources().getString(R.string.ok), "", "alert");
                            } else if (etCsRtnQty.getText().toString().trim().equals("0") && etPcRtnQty.getText().toString().trim().equals("0")) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Please_select_qty), getResources().getString(R.string.ok), "", "alert");
                            } else if (csQty > 0 && priceH == 0.0) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.price_is_zero), getResources().getString(R.string.ok), "", "alert");
                            } else if (pcQty > 0 && priceL == 0.0) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.price_is_zero), getResources().getString(R.string.ok), "", "alert");
                            } else {
                                TempOpenReturnBatchTableAdapter.deleteByItemId(item_id, PageName, spec);

                                String imagePath = null;
                                if (chequeImageBitmap != null) {
                                    imagePath = saveImageToFile(chequeImageBitmap);
                                }
                                Intent intent = new Intent(ReturnNewActivity.this, OpenReturnSerialActivity.class);
                                if (imagePath != null) {
                                    intent.putExtra("imageFilePath", imagePath);
                                } else {
                                    intent.putExtra("imageFilePath", "");
                                }
                                intent.putExtra("ItemId", item_id);
//                        intent.putExtra("ItemCode", model.getItemCode());
                                intent.putExtra("ItemName", item_name);
                                intent.putExtra("retType", retType);
                                if (csQty > 0) {
                                    intent.putExtra("reqHuom", higherUomList.get(higherUomSpinner.getSelectedItemPosition()).getId());
                                    intent.putExtra("reqHuomName", higherUomList.get(higherUomSpinner.getSelectedItemPosition()).getName());
                                    intent.putExtra("reqHuomUPC", higherUomList.get(higherUomSpinner.getSelectedItemPosition()).getUpc());
                                    intent.putExtra("reqHQty", etCsRtnQty.getText().toString().trim());
                                    intent.putExtra("higherReturnPrice", higherUomList.get(higherUomSpinner.getSelectedItemPosition()).getReturnPrice());
                                } else {
                                    intent.putExtra("reqHuom", "0");
                                    intent.putExtra("reqHuomName", "");
                                    intent.putExtra("reqHuomUPC", "0");
                                    intent.putExtra("reqHQty", "0");
                                    intent.putExtra("higherReturnPrice", "0");
                                }
                                if (lowerUomList.size() > 0) {
                                    if (pcQty > 0) {
                                        intent.putExtra("reqLuomId", lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getId());
                                        intent.putExtra("reqLuomName", lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getName());
                                        intent.putExtra("reqLuomUpc", lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getUpc());
                                        intent.putExtra("reqLQty", etPcRtnQty.getText().toString().trim());
                                        intent.putExtra("lowerReturnPrice", lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getReturnPrice());
                                    } else {
                                        intent.putExtra("reqLuomId", "0");
                                        intent.putExtra("reqLuomName", "");
                                        intent.putExtra("reqLuomUpc", "0");
                                        intent.putExtra("reqLQty", "0");
                                        intent.putExtra("lowerReturnPrice", "0");
                                    }


                                } else {
                                    intent.putExtra("reqLuomId", "0");
                                    intent.putExtra("reqLuomName", "");
                                    intent.putExtra("reqLuomUpc", "0");
                                    intent.putExtra("reqLQty", "0");
                                    intent.putExtra("lowerReturnPrice", "0");
                                }
                                intent.putExtra("reqHQty", etCsRtnQty.getText().toString().trim());
                                intent.putExtra("customer_id", customer_id);
                                intent.putExtra("payment_type", payment_type);
                                intent.putExtra("reasonName", reasonList.get(reasonSpinner.getSelectedItemPosition()).getName());
                                intent.putExtra("reasonId", reasonList.get(reasonSpinner.getSelectedItemPosition()).getId());
                                intent.putExtra("page", "returnHome");
                                intent.putExtra("PageName", PageName);
                                intent.putExtra("spec", spec);
                                intent.putExtra("weighingItem", weighingItem);
                                startActivityForResult(intent, 4);
                            }
                        } else {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Already_add_this_item), getResources().getString(R.string.ok), "", "alert");

                        }
                    }

                }
            });

            reasonSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    tvReturnReason.setVisibility(View.GONE);
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
            higherUomSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    selectedUomId = higherUomList.get(higherUomSpinner.getSelectedItemPosition()).getId();
                    selectedUpc = higherUomList.get(higherUomSpinner.getSelectedItemPosition()).getUpc();
                    etCsRtnQty.setText("0");
                    if (higherUomList.size() > 0) {
                        setViewsVisibility(View.VISIBLE, tvHuom, tvHuomPrice, tvHuomSep);

                        tvHuom.setText(higherUomList.get(higherUomSpinner.getSelectedItemPosition()).getName());
                        tvHuomPrice.setText(higherUomList.get(higherUomSpinner.getSelectedItemPosition()).getReturnPrice());
                    }
                    setLowerUomSpinner();
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });
            lowerUomSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                    etPcRtnQty.setText("0");
                    resetLUomPriceColorsAndTexts();
                    if (lowerUomList.size() > 0) {
                        tvLuom.setText(lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getName());
                        tvLuomPrice.setText(lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getReturnPrice());
                    }
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });


            broadcast_reciever = new BroadcastReceiver() {
                @Override
                public void onReceive(Context arg0, Intent intent) {
                    String action = intent.getAction();
                    if (action.equals("rework")) {
                        if (!item_id.equals(intent.getStringExtra("item_id"))) {
                            item_id = intent.getStringExtra("item_id");
                            item_name = intent.getStringExtra("item_name");
                            tvItemName.setText(item_name);
                            reasonSpinner.setSelection(0);
                            higherUomSpinner.setSelection(0);
                            lowerUomSpinner.setSelection(0);
                            setHigherUomSpinner();
//                        setLowerUomSpinner();
                            priceCalculation(0);

                            tvRet_H_uom.setText("");
                            tvRet_L_uom.setText("");
                            tvRet_H_uom_id.setText("");
                            tvRet_L_uom_id.setText("");
                            tvElg_H_uom_id.setText("");
                            tvElg_L_uom_id.setText("");
                            delNoteId = "0";
                            delNoteName = "";
                            inv_date = "";
                            etCsRtnQty.setEnabled(true);
                            etPcRtnQty.setEnabled(true);
                            if (progressBar != null && progressBar.isShowing()) {
                                progressBar.dismiss();
                            }


//
//                        setSpinnerDeliveryNote(item_id);
                        }
                    }
                    if (action.equals("ItemDismiss")) {
                        if (progressBar != null && progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                    }
                    if (progressBar != null && progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                }
            };
            broadcast_reciever_retpromo = new BroadcastReceiver() {
                @Override
                public void onReceive(Context arg0, Intent intent) {
                    String action = intent.getAction();
                    if (action.equals("ret")) {

                        String inv_no = intent.getStringExtra("inv_no");
                        String prn_trn_id = intent.getStringExtra("prn_trn_id");
                        String rsnid = intent.getStringExtra("rsnid");
                        String rsn = intent.getStringExtra("rsn");
                        return_promo_details.clear();
                        return_promo_details = TempReturnDetailTableAdapter.getReturnPromoDetails();
                        for (int i = 0; i < return_promo_details.size(); i++) {
                            SalesDetailDataModel prvModel = new SalesDetailDataModel();
                            prvModel.setCld_itm_id(return_promo_details.get(i).getCld_itm_id());
                            prvModel.setOrdId(inv_no);
                            prvModel.setMode("online");
                            prvModel.setSalNumber(
                                    inv_no);
                            prvModel.setRsn_id(rsnid);
                            prvModel.setSal_id(return_promo_details.get(i).getSal_id());
                            prvModel.setSpa_prm_id(return_promo_details.get(i).getSpa_prm_id());
                            prvModel.setPrm_id(return_promo_details.get(i).getPrm_id());
                            prvModel.setCasePrice("0");
                            prvModel.setPrm_trn_id(prn_trn_id);
                            prvModel.setPiecePrice("0");
                            prvModel.setEcaseqty("0");
                            prvModel.setEpieceqty("0");
                            prvModel.setCaseQty(return_promo_details.get(i).getRcaseqty());
                            prvModel.setPieceQty(return_promo_details.get(i).getRpieceqty());
                            prvModel.setH_uom_id(return_promo_details.get(i).getH_uom_id());
                            prvModel.setL_uom_id(return_promo_details.get(i).getL_uom_id());
                            prvModel.setH_uom_name(ItemsUOMTableAdapter.getSingleUomName(return_promo_details.get(i).getH_uom_id()));
                            prvModel.setL_uom_name(ItemsUOMTableAdapter.getSingleUomName(return_promo_details.get(i).getL_uom_id()));
                            prvModel.setH_uom_upc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(return_promo_details.get(i).getCld_itm_id(), return_promo_details.get(i).getH_uom_id()));
                            prvModel.setL_uom_upc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(return_promo_details.get(i).getCld_itm_id(), return_promo_details.get(i).getL_uom_id()));
                            prvModel.setUpc(RouteItemsTableAdapter.getPrdUpc(return_promo_details.get(i).getCld_itm_id()));
                            int upc = Integer.parseInt(RouteItemsTableAdapter.getPrdUpc(return_promo_details.get(i).getCld_itm_id()));
                            int tot = upc * Integer.parseInt(return_promo_details.get(i).getRcaseqty()) + Integer.parseInt(return_promo_details.get(i).getRpieceqty());
                            Double Disc = 0.0;
                            prvModel.setDiscount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Disc));
                            Double linetotal = 0.0;
                            String LineTot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", linetotal);
                            prvModel.setLineTotal(LineTot);
                            prvModel.setIsVatEnabled("N");
                            prvModel.setVatPercent("0");
                            prvModel.setOrdId(return_promo_details.get(i).getOrdId());
                            sales_details.add(prvModel);

                            ReturnArrayList rwModel = new ReturnArrayList();
                            //rwModel.setOrderType(orderList.get(orderTypeSpinner.getSelectedItemPosition()).getName());
                            rwModel.setItemName(return_promo_details.get(i).getCld_itm_name());
                            rwModel.setInvoiceNo(inv_no);
                            rwModel.setReason(rsn);
                            rwModel.setPrm_id(return_promo_details.get(i).getPrm_id());
                            rwModel.setSal_id(return_promo_details.get(i).getSal_id());
                            rwModel.setSpa_prm_id(return_promo_details.get(i).getSpa_prm_id());
                            rwModel.setPrn_trn_id(prn_trn_id);
                            rwModel.setCaseQty(return_promo_details.get(i).getRcaseqty());
                            rwModel.setPieceQty(return_promo_details.get(i).getRpieceqty());
                            rwModel.setH_uom_id(return_promo_details.get(i).getH_uom_id());
                            rwModel.setL_uom_id(return_promo_details.get(i).getL_uom_id());
                            rwModel.setItemId(return_promo_details.get(i).getCld_itm_id());
                            rwModel.setH_uom_upc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(return_promo_details.get(i).getCld_itm_id(), return_promo_details.get(i).getH_uom_id()));
                            rwModel.setL_uom_upc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(return_promo_details.get(i).getCld_itm_id(), return_promo_details.get(i).getL_uom_id()));
                            rwModel.setH_uom_name(ItemsUOMTableAdapter.getSingleUomName(return_promo_details.get(i).getH_uom_id()));
                            rwModel.setL_uom_name(ItemsUOMTableAdapter.getSingleUomName(return_promo_details.get(i).getL_uom_id()));

                            rwModel.setCasePrice("0");
                            rwModel.setPiecePrice("0");
                            rwModel.setIsVatEnabled("N");
                            rwModel.setVatPercentage("0");
                            rwModel.setMode("Online");
                            rwModel.setDln_delivery_no(return_promo_details.get(i).getInv_no());
                            Double subTotal = 0.0;
                            String SubTot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);
                            rwModel.setAmount(SubTot);
                            rwModel.setPageName(PageName);
//                        Double subTotal_withoutPricechange = Double.parseDouble(prvModel.getCaseQty()) * originalHuomPrice1 +
//                                Double.parseDouble(prvModel.getPieceQty()) * originalHuomPrice1
//                                - Double.parseDouble(prvModel.getDiscount());
//                        String subTotal_withoutPriceChange = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal_withoutPricechange);
//                        rwModel.setTotAmt_NoPriceChange(subTotal_withoutPriceChange);
//

                            TempReturnListTableAdapter.insertReturnDetail(rwModel);
                            itemList.add(rwModel);
                            loadReturnItemsForListing();

//                        returnAdapter.notifyDataSetChanged();
                        }
                        TempReturnDetailTableAdapter.deletetrxndetail();


                    }

                }
            };


            rlBack.setOnClickListener(view -> {

                if (liViewAllItems.getVisibility() == View.VISIBLE) {
                    //finish();
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_Exit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back");

                } else {
                    rlhide.setVisibility(View.VISIBLE);
                    liViewAllItems.setVisibility(View.VISIBLE);
                }

            });


            liViewAllItems.setOnClickListener(v -> {
            /*
            Intent intent = new Intent(NewPreviousReturnActivity.this, PreviousReturnDetailActivity.class);
            //intent.putExtra("customer_id", customer_id);
            //intent.putExtra("transaction_id", transaction_id);
            intent.putExtra("PageNameNew", PageName );
            startActivity(intent);*/
                rlhide.setVisibility(View.GONE);
                liViewAllItems.setVisibility(View.GONE);
            });


            llPriceChange.setOnClickListener(v -> {
                if (higherUomList == null || higherUomList.isEmpty() || reasonList == null || reasonList.isEmpty()) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_items), getResources().getString(R.string.ok), "", "alert");
                    return;
                }
                // Get quantities
                String caseQtyStr = etCsRtnQty.getText().toString().trim();
                String pieceQtyStr = etPcRtnQty.getText().toString().trim();

                if (caseQtyStr.isEmpty()) caseQtyStr = "0";
                if (pieceQtyStr.isEmpty()) pieceQtyStr = "0";

                double caseQty = 0;
                double pieceQty = 0;

                try {
                    caseQty = Double.parseDouble(caseQtyStr);
                    pieceQty = Double.parseDouble(pieceQtyStr);
                } catch (NumberFormatException e) {
                    e.printStackTrace();
                    showAlertDialog(getResources().getString(R.string.alert),
                            getResources().getString(R.string.invalid_quantity),
                            getResources().getString(R.string.ok), "", "alert");
                    return;
                }

                // Check if at least one quantity is greater than 0
                if (caseQty <= 0 && pieceQty <= 0) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Please_select_qty), getResources().getString(R.string.ok), "", "alert");
                    return;
                }


                Intent intent = new Intent(this, PriceChangeReturnActivity.class);
                intent.putExtra("itemId", item_id);
                intent.putExtra("itemCode", itemCode);
                intent.putExtra("item_image", "");
                intent.putExtra("itemName", item_name);
                intent.putExtra("cusId", customer_id);
                intent.putExtra("payType", payment_type);
                intent.putExtra("higherPrice", higherUomList.get(higherUomSpinner.getSelectedItemPosition()).getReturnPrice());
                intent.putExtra("fromPage", "sales");
                intent.putExtra("isApproved", "");
                intent.putExtra("caseQty", caseQtyStr);
                intent.putExtra("pieceQty", pieceQtyStr);
                intent.putExtra("higherUom", higherUomList.get(higherUomSpinner.getSelectedItemPosition()).getId());
                if (lowerUomList.size() > 0) {
                    intent.putExtra("lowerPrice", lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getReturnPrice());
                    intent.putExtra("lowerUom", lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getId());

                }
                intent.putExtra("reasonName", reasonList.get(reasonSpinner.getSelectedItemPosition()).getName());
                intent.putExtra("reasonId", reasonList.get(reasonSpinner.getSelectedItemPosition()).getId());

                startActivityForResult(intent, 6);

            });

            btnPricechangeApproval.setOnClickListener(view -> {
                if (itemList.size() > 0) {
                    sendPriceChangeApprovalPhp();
                } else {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Add_some_items), getResources().getString(R.string.ok), "", "alert");
                }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

     public Boolean isExists2(String itms_id) {
         for (int i = 0; i < itemList.size(); i++) {
//            if (previousReturnDetailsDataModels.get(i).getDln_id().equals(dln_id) &&
//                    previousReturnDetailsDataModels.get(i).getItem_id().equals(itms_id))
//            if ( //sales_details.get(i).getSalNumber().equals(sal_id) &&
//                    sales_details.get(i).getCld_itm_id().equals(itms_id)) {
//                return true;
//            }
             if (itemList.get(i).getItemId().equals(itms_id)) {
                 return true;
             }
         }

         return false;
     }
     private String saveImageToFile(Bitmap bitmap) {
         File storageDir = getExternalFilesDir(Environment.DIRECTORY_PICTURES);
         File imageFile = new File(storageDir, "cheque_image.jpg");

         try (FileOutputStream out = new FileOutputStream(imageFile)) {
             bitmap.compress(Bitmap.CompressFormat.JPEG, 100, out);
             out.flush();
         } catch (IOException e) {
             e.printStackTrace();
             return null;
         }

         return imageFile.getAbsolutePath();
     }


    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try {
            if (String.valueOf(tag).equals("proceed")) {
                if ((LoginSharedPref.getRotOpenReturnApproval().contains("GR") && PageName.equals("GR"))
                        || (LoginSharedPref.getRotOpenReturnApproval().contains("BR") && PageName.equals("BR"))) {
                    Double subtotamt = -Double.parseDouble(stvSubTotalAmt.trim());
                    Double subtotal = subtotamt;
                    Double vat = Double.parseDouble(stvVatAmt.trim());
                    Double tot = subtotal + vat;


                    CheckNetworkStatus status2 = new CheckNetworkStatus(getApplicationContext());
                    if (status2.isConnected() != null) {
                        subtotalnew = String.valueOf(subtotal);
                        vatnew = String.valueOf(vat);
                        totalamtnew = String.valueOf(tot);
                        sendReturnDataForApproval();

                    } else {

                    }

                } else {
                    save();
                }
// Intent intent = new Intent(ReturnNewActivity.this, ReturnApprovelActivity.class);
//                startActivity(intent);
//                finish();
//               save();
            }
            if (String.valueOf(tag).equals("back")) {
                if (PageName.equals("GR")) {
                    Intent intent = new Intent(ReturnNewActivity.this, GoodReturnHomeDynamicActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("payment_type", payment_type);
                    intent.putExtra("isPage", "salesNew");
                    startActivity(intent);
                    finish();
                } else {
                    Intent intent = new Intent(ReturnNewActivity.this, BadReturnHomeDynamicActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("payment_type", payment_type);
                    intent.putExtra("isPage", "salesNew");
                    startActivity(intent);
                    finish();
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
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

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

    public void deleteRecord(int pos) {
        //itemList.remove(pos);
        //sales_details.remove(pos);
        //returnAdapter.notifyDataSetChanged();
    }

    public Boolean validating() {
        if (PageName.equals("GR")) {

            String value = (LoginSharedPref.getGrImage());
            String gr = (LoginSharedPref.getGRImage_Mandatory());
//            if (value.contains("OP") && gr.contains("OP")) {
            if (gr.contains("OP")) {

                if (chequeImageBitmap == null) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Image_is_Mandatory), getResources().getString(R.string.ok), "", "alert");
                    return false;
                }

            }
//            else
//            {
//                return true;
//            }

        }
        else if (PageName.equals("BR")) {
            String value1 = (LoginSharedPref.getGrImage());
            String br = (LoginSharedPref.getBRImage_Mandatory());
//            if (value1.contains("OP") && br.contains("OP")) {
            if (br.contains("OP")) {

                if (chequeImageBitmap == null) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Image_is_Mandatory), getResources().getString(R.string.ok), "", "alert");
                    return false;

                }

            }
//            else
//            {
//                return true;
//            }
        }

        if (item_id.equals("0")) {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Select_item), getResources().getString(R.string.ok), "", "alert");
            return false;
        }
        else if (reasonList.get(reasonSpinner.getSelectedItemPosition()).getId().equals("0")) {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Select_reason), getResources().getString(R.string.ok), "", "alert");
            return false;
        } else if (etCsRtnQty.getText().toString().equals("") && etPcRtnQty.getText().toString().equals("")) {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Enter_return_case_piece_quantity), getResources().getString(R.string.ok), "", "alert");
            return false;
        } else if (etCsRtnQty.getText().toString().equals("0") && etPcRtnQty.getText().toString().equals("0")) {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Return_case_piece_quantity_should_be_greater_than_zero), getResources().getString(R.string.ok), "", "alert");
            return false;
        }
        else {
            return true;
        }
    }

    public Boolean isExists(String itms_id) {
        for (int i = 0; i < sales_details.size(); i++) {
//            if (previousReturnDetailsDataModels.get(i).getDln_id().equals(dln_id) &&
//                    previousReturnDetailsDataModels.get(i).getItem_id().equals(itms_id))
//            if ( //sales_details.get(i).getSalNumber().equals(sal_id) &&
//                    sales_details.get(i).getCld_itm_id().equals(itms_id)) {
//                return true;
//            }
            if (sales_details.get(i).getCld_itm_id().equals(itms_id)) {
                return true;
            }
        }

        return false;
    }


    public int rPendingData() {
        if (itemList.size() == 0) {
            return 0;
        } else {
            return 1;
        }
    }

    public void rClearList() {

        itemList.clear();
        returnAdapter.notifyDataSetChanged();
        sales_details.clear();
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
        builder.setMessage("We need the " + permissionName.toUpperCase() + " permission. Please permit the permission through "
                + "Settings screen.\n\nSelect Permissions -> Enable permission");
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
        GoogleApiClient googleApiClient = new GoogleApiClient.Builder(ReturnNewActivity.this)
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
                final Status status = result.getStatus();
//                final LocationSettingsStates state = result.getLocationSettingsStates();

                switch (status.getStatusCode()) {
                    case LocationSettingsStatusCodes.SUCCESS:
                        client = LocationServices.getFusedLocationProviderClient(ReturnNewActivity.this);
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
                                    ReturnNewActivity.this, 1000);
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
        } catch (Exception e) {
            e.printStackTrace();

        }
    }

    //    @Override
    public void save()
    {
        try {

            if (itemList.size() > 0) {

                SalesTransactionDetailTableAdapter.deletetrxndetailwithType(PageName);
                SalesTransactionDetailTableAdapter.deletetrxndetailwithType("BBF" + PageName);
                checkLocationPermission();
                setLocationListener();
                LocationDBModel geoData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());

                //progressBar.show();
                long pKey = 0;

                SalesHeaderDataModel model = new SalesHeaderDataModel();
                model.setTransactionID(transaction_id);
                model.setCusId(customer_id);
                //model.setOty_id(orderList.get(orderTypeSpinner.getSelectedItemPosition()).getId());
                model.setType(String.valueOf(PageName).toString().trim());

                model.setGeoCode(geoData.getLatLong());
                model.setGeoName(geoData.getAddress());
//        model.setRemarks(remark);
                Double subtotamt = -Double.parseDouble(stvSubTotalAmt.trim());
                model.setSubTotal(subtotamt);
                model.setVat(Double.parseDouble(stvVatAmt.trim()));
                // String s=tvTotalAmt.getText().toString().trim();
                Double subtotal = subtotamt;
                Double vat = Double.parseDouble(stvVatAmt.trim());
                Double tot = subtotal + vat;
                model.setTotalReturnAmt(tot);
                model.setPayment_type(payment_type);
                model.setScheduledRequestNumber("0");
                model.setRetType(retType);
                model.setDelNoteInvoiceType("INV");


                //model.setTotalSalesAmt(0.0);
                CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                if (status.isConnected() != null) {
                    model.setMode(Variables.ONLINE);
                } else {
                    model.setMode(Variables.OFFLINE);
                }
                pKey = SalesTransactionHeaderTableAdapter.insertNewSalesHeader(model);

                long headerkey = 0;
                headerkey = SalesTransactionHeaderTableAdapter.GetSalesHeaderID(String.valueOf(pKey));
                if (String.valueOf(PageName).toString().trim().equals("GR")) {
                    SalesTransactionHeaderTableAdapter.updateGRPricechangeApprovalHeaderId(GRPriceChangeReturn_ApprovalId);
                    SalesTransactionHeaderTableAdapter.updateGoodReturnAmount(headerkey, Double.parseDouble(stvSubTotalAmt.trim()));
                    SalesTransactionHeaderTableAdapter.updateGoodReturnVatAmount(headerkey, vat);
                } else {
                    SalesTransactionHeaderTableAdapter.updateBRPricechangeApprovalHeaderId(BRPriceChangeReturn_ApprovalId);
                    SalesTransactionHeaderTableAdapter.updateBadReturnAmount(headerkey, Double.parseDouble(stvSubTotalAmt.trim()));
                    SalesTransactionHeaderTableAdapter.updateBadReturnVatAmount(headerkey, vat);
                }
                //SalesTransactionHeaderTableAdapter.updateInvoiceAmount(headerkey,-tot);
                //SalesTransactionHeaderTableAdapter.updateBadReturnVatAmount(headerkey,-vat);
                if (headerkey > 0) {
                    ArrayList<SalesDetailDataModel> chmodel = new ArrayList<>();
                    Double totdiscnew = 0.0;
                    for (int i = 0; i < sales_details.size(); i++) {
                        if (!((sales_details.get(i).getCaseQty().equals("0")) & (sales_details.get(i).getPieceQty().equals("0")))) {
                            SalesDetailDataModel list = new SalesDetailDataModel();
                            list.setCld_clr_id(String.valueOf(headerkey));
                            list.setCld_itm_id(sales_details.get(i).getCld_itm_id());
                            list.setRsn_id(sales_details.get(i).getRsn_id());
                            list.setRet_Invoice_No("0");

                            if (sales_details.get(i).getPrm_trn_id() == null || sales_details.get(i).getPrm_trn_id().equals("null")) {
                                list.setPrm_trn_id("");
                            } else {
                                list.setPrm_trn_id("0");
                            }

                            TempOpenReturnBatchTableAdapter.updateBatchFlag("Y", sales_details.get(i).getCld_itm_id(), PageName, sales_details.get(i).getSpec());

                            if (String.valueOf(PageName).trim().equals("GR")) {
//                            if (sales_details.get(i).getCasePrice().equals("0")) {
//                                list.setTransactionType("BBFGR");
//                            } else {
                                list.setTransactionType("GR");
//                            }
                            } else {
//                            if (sales_details.get(i).getCasePrice().equals("0")) {
//                                list.setTransactionType("BBFBR");
//                            } else {
                                list.setTransactionType("BR");
//                            }
                            }

                            // ✅ Updated logic to check from return price table first
                            String itemId = sales_details.get(i).getCld_itm_id();
                            String hUomId = sales_details.get(i).getH_uom_id();
                            String lUomId = sales_details.get(i).getL_uom_id();

                            if (ReturnPriceChangeTempTableAdapter.IsUomExist(itemId, hUomId) > 0) {
                                String hPrice = ReturnPriceChangeTempTableAdapter.getUpdatedSellingPrice(itemId, hUomId);
                                list.setH_uom_price(hPrice != null ? hPrice : "0");
                            } else {
                                list.setH_uom_price(sales_details.get(i).getCasePrice());
                            }

                            if (ReturnPriceChangeTempTableAdapter.IsUomExist(itemId, lUomId) > 0) {
                                String lPrice = ReturnPriceChangeTempTableAdapter.getUpdatedSellingPrice(itemId, lUomId);
                                list.setL_uom_price(lPrice != null ? lPrice : "0");
                            } else {
                                list.setL_uom_price(sales_details.get(i).getPiecePrice());
                            }

                            list.setH_uom_qty(sales_details.get(i).getCaseQty());
                            list.setL_uom_qty(sales_details.get(i).getPieceQty());
                            list.setH_uom_upc(sales_details.get(i).getH_uom_upc());
                            list.setL_uom_upc(sales_details.get(i).getL_uom_upc());
                            list.setH_uom_id(hUomId);
                            list.setL_uom_id(lUomId);
                            list.setSld_L_Price(sales_details.get(i).getSld_L_Price());
                            list.setSld_H_Price(sales_details.get(i).getSld_H_Price());
                            list.setSld_selling_H(sales_details.get(i).getSld_selling_H());
                            list.setSld_L_Price(sales_details.get(i).getSld_selling_L());
                            list.setSal_id("0");
                            list.setSpa_prm_id("0");
                            list.setElgretcaseQty("0");
                            list.setElgretpieceQty("0");
                            list.setLineTotal(sales_details.get(i).getLineTotal());
                            list.setHigherSpclPriceId(sales_details.get(i).getHigherSpclPriceId());
                            list.setLowerSpclPriceId(sales_details.get(i).getLowerSpclPriceId());

                            if (sales_details.get(i).getWeighing_item().equals("N")) {
                                int oddTotalQty = Integer.parseInt(sales_details.get(i).getCaseQty()) * Integer.parseInt(sales_details.get(i).getH_uom_upc())
                                        + Integer.parseInt(sales_details.get(i).getPieceQty()) * Integer.parseInt(sales_details.get(i).getL_uom_upc());
                                list.setOdd_TotalQty(String.valueOf(oddTotalQty));
                            } else {
                                double oddTotalQty = Double.parseDouble(sales_details.get(i).getCaseQty()) * Double.parseDouble(sales_details.get(i).getH_uom_upc())
                                        + Double.parseDouble(sales_details.get(i).getPieceQty()) * Double.parseDouble(sales_details.get(i).getL_uom_upc());
//                            list.setOdd_TotalQty(String.valueOf(oddTotalQty));
                                list.setOdd_TotalQty((String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", oddTotalQty)));


                            }

                            list.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, itemId));
                            list.setUpc(sales_details.get(i).getUpc());
                            list.setDiscount("0");
                            list.setRetType(retType);
                            list.setSpec(sales_details.get(i).getSpec());
                            list.setWeighing_item(sales_details.get(i).getWeighing_item());

                            if (sales_details.get(i).getItem_img() != null) {
                                list.setItem_img(sales_details.get(i).getItem_img());
                            } else {
                                list.setItem_img(null);
                            }

                            chmodel.add(list);
                        }
                    }

                    SalesTransactionDetailTableAdapter.insertAllSalesDetails(chmodel);

                    if (logFile != null) {
                        logFile.generateHeadLineLog("Good Return data");
                        logFile.generateKeyValueLog("CustomerID", customer_id);
                        logFile.generateKeyValueLog("TransactionID", transaction_id);
//                    logFile.generateKeyValueLog("Remark", remark);
//                    logFile.generateKeyValueLog("Subtotal", tvSubTotal.getText().toString().trim());
//                    logFile.generateKeyValueLog("Vat", tvVat.getText().toString().trim());
                        logFile.generateKeyValueLog("Total", stvHeaderTotalAmount.trim());
                        logFile.generateKeyValueLog("GeoCode", geoData.getLatLong());
                        logFile.generateKeyValueLog("GeoName", geoData.getAddress());
                        logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
                        logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
                        logFile.generateKeyValueLog("Status", "success");

                        String head = "\n\t" + "ItemId" + "\t" + "salId" + "\t" + "ReasonID" + "\t"
                                + "casePrice" + "\t" + "piecePrice" + "\t" + "EQty" + "\t" + "RQty";
                        logFile.generateValueLog(head);
                        for (int i = 0; i < sales_details.size(); i++) {
                            String value = " " + sales_details.get(i).getCld_itm_id() + "\t      " +
                                    sales_details.get(i).getSalId() + "\t         " +
                                    sales_details.get(i).getRsn_id() + "\t          " +
                                    sales_details.get(i).getCasePrice() + "\t        " +
                                    sales_details.get(i).getPiecePrice() + "\t        " +
                                    sales_details.get(i).getRcaseqty() + "\t         " +
                                    sales_details.get(i).getRpieceqty();
                            logFile.generateValueLog(value);
                        }

                    }

//                sales_details.clear();
//                itemList.clear();
//                returnAdapter.notifyDataSetChanged();

                    if ((LoginSharedPref.getRotOpenReturnApproval().contains("GR") && PageName.equals("GR"))
                            || (LoginSharedPref.getRotOpenReturnApproval().contains("BR") && PageName.equals("BR"))) {


                    } else {
                        Toast.makeText(this, getResources().getString(R.string.Successfully_added), Toast.LENGTH_SHORT).show();
                        // intent = new Intent(ReturnNewActivity.this, NewSalesJobActivity.class);
                        Intent intent = new Intent(ReturnNewActivity.this, NewSalesJobDynamicActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("transaction_id", transaction_id);
                        intent.putExtra("payment_type", payment_type);
                        intent.putExtra("isPage", "salesNew");
                        startActivity(intent);
                        this.finish();
                    }


                }
            } else {

                if (String.valueOf(PageName).equals("GR")) {
                    SalesTransactionHeaderTableAdapter.updateGoodReturnAmountNew(0.0);
                    SalesTransactionHeaderTableAdapter.updateGoodReturnVatAmountNew(0.0);
                } else {
                    SalesTransactionHeaderTableAdapter.updateBadReturnAmountNew(0.0);
                    SalesTransactionHeaderTableAdapter.updateBadReturnVatAmountNew(0.0);
                }
                SalesTransactionDetailTableAdapter.deletetrxndetailwithType(PageName);
                sales_details.clear();
                itemList.clear();
                // Intent intent = new Intent(ReturnNewActivity.this, NewSalesJobActivity.class);
                Intent intent = new Intent(ReturnNewActivity.this, NewSalesJobDynamicActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("payment_type", payment_type);
                intent.putExtra("isPage", "salesNew");

                startActivity(intent);
                this.finish();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }


    private void sendReturnDataForApproval() {
        try {
            String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);

            String uniqueId = "OPN_"+ LoginSharedPref.getRouteCode()+"_"+ RouteTableAdapter.GetOpnRetSequence();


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
                        .setValues(new String[]{"0",LoginSharedPref.getUsrId(),"P", getApprovalItemsJson(),StartEndDayProcessSharedPref.getUdpId(), LoginSharedPref.getRouteId(),"",PageName,"WOI",customer_id,getItemBatchJson(),LoginSharedPref.getRotCompanyCode(),cseID})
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
         try {
             vanStockBatchList = TempOpenReturnBatchTableAdapter.getAllBatchItems();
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
                 } catch (JSONException e) {
                     e.printStackTrace();
                 }
                 jsonArray.put(obj);
             }
             Loggable.d("LoadInJson: ", String.valueOf(jsonArray));
         }
         catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
         return String.valueOf(jsonArray);

     }
     private String getApprovalItemsJson() {
         JSONObject obj;
         JSONArray jsonArray1 = new JSONArray();
         try {
             Double subtotamt = Double.parseDouble(stvSubTotalAmt.trim());
             Double subtotal = subtotamt;
             Double vat = Double.parseDouble(stvVatAmt.trim());
             Double tot = subtotal + vat;

             for (int i = 0; i < sales_details.size(); i++) {
                 obj = new JSONObject();
                 try {
                     String itemId = sales_details.get(i).getCld_itm_id();
                     String hUomId = sales_details.get(i).getH_uom_id();
                     String lUomId = sales_details.get(i).getL_uom_id();

                     // ✅ Use updated price if exists, else fallback to default price
                     String hPriceStr = ReturnPriceChangeTempTableAdapter.IsUomExist(itemId, hUomId) > 0
                             ? ReturnPriceChangeTempTableAdapter.getSellingPrice(itemId, hUomId)
                             : sales_details.get(i).getCasePrice();

                     String lPriceStr = ReturnPriceChangeTempTableAdapter.IsUomExist(itemId, lUomId) > 0
                             ? ReturnPriceChangeTempTableAdapter.getSellingPrice(itemId, lUomId)
                             : sales_details.get(i).getPiecePrice();

                     double hPrice = Double.parseDouble(hPriceStr != null ? hPriceStr : "0");
                     double lPrice = Double.parseDouble(lPriceStr != null ? lPriceStr : "0");

                     double caseQty = Double.parseDouble(sales_details.get(i).getCaseQty());
                     double pieceQty = Double.parseDouble(sales_details.get(i).getPieceQty());

                     double total = (caseQty * hPrice) + (pieceQty * lPrice);
                     double vat1 = (Double.parseDouble(sales_details.get(i).getVatPercent()) / 100) * total;

                     String VatTot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vat1);

                     obj.put("ItemId", itemId);
                     obj.put("HigherUOM", hUomId);
                     obj.put("HigherQty", sales_details.get(i).getCaseQty());
                     obj.put("LowerUOM", lUomId);
                     obj.put("LowerQty", sales_details.get(i).getPieceQty());
                     obj.put("ReasonId", sales_details.get(i).getRsn_id());
                     obj.put("invid", "0");
                     obj.put("Type", "");
                     obj.put("rad_VAT", VatTot);
                     obj.put("rad_GrandTotal", sales_details.get(i).getLineTotal());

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

         return String.valueOf(jsonArray1);
     }



//     private String getApprovalItemsJson() {
//        JSONObject obj;
//        JSONArray jsonArray1 = new JSONArray();
//        Double subtotamt = Double.parseDouble(stvSubTotalAmt.trim());
//        Double subtotal = subtotamt;
//        Double vat = Double.parseDouble(stvVatAmt.trim());
//        Double tot = subtotal + vat;
//        for (int i = 0; i < sales_details.size(); i++) {
//
//            obj = new JSONObject();
//            try {
//
//                Double total = (Double.parseDouble(sales_details.get(i).getCaseQty()) * Double.parseDouble(sales_details.get(i).getCasePrice()) +
//                        (Double.parseDouble(sales_details.get(i).getPieceQty()) * Double.parseDouble(sales_details.get(i).getPiecePrice())));
//                Double vat1 = (Double.parseDouble(sales_details.get(i).getVatPercent()) / 100) * total;
//                String VatTot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vat1);
//
//                obj.put("ItemId", sales_details.get(i).getCld_itm_id());
//                obj.put("HigherUOM", sales_details.get(i).getH_uom_id());
//                obj.put("HigherQty", sales_details.get(i).getCaseQty());
//                obj.put("LowerUOM", sales_details.get(i).getL_uom_id());
//                obj.put("LowerQty", sales_details.get(i).getPieceQty());
//                obj.put("ReasonId", sales_details.get(i).getRsn_id());
//                obj.put("invid","0");
//                obj.put("Type",  "");
//                obj.put("rad_VAT", VatTot);
//                obj.put("rad_GrandTotal",sales_details.get(i).getLineTotal());
//            } catch (JSONException e) {
//                e.printStackTrace();
//            }
//            jsonArray1.put(obj);
//        }
//
//        return String.valueOf(jsonArray1);
//
//    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {

            if (tag == PostReturnRequestApprovalTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    //masterdatanotification( String.valueOf(supplementary));
                    progressBar.dismiss();

                } else {
                    try {
                        progressBar.dismiss();
                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.PostReturnRequestApprovalJson, Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {
                            if (res[0][1].contains("Success")) {
                                //saveApprovalData();
                                //ScheduledReturnTableAdapter.update_statusNew(returnNumber);
//                            showAlertDialog("Alert", res[0][1],
//                                    "OK", "","returnApprovalsubmit" );
                                //finish();
                                save();

                                Intent intent = new Intent(ReturnNewActivity.this, ReturnApprovelActivity.class);
                                intent.putExtra("customer_id", customer_id);
                                intent.putExtra("transaction_id", transaction_id);
                                intent.putExtra("payment_type", payment_type);
                                intent.putExtra("retType", retType);
                                intent.putExtra("isPage", "salesNew");
                                intent.putExtra("PageName", String.valueOf(PageName));
                                intent.putExtra("Subtotal", String.valueOf(subtotalnew));
                                intent.putExtra("Vat", String.valueOf(vatnew));
                                intent.putExtra("Total", String.valueOf(totalamtnew));
                                intent.putExtra("transId", res[0][2]);
                                startActivity(intent);
                                finish();
                            } else {
                                showAlertDialog(getResources().getString(R.string.alert), res[0][1],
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
//            if (tag == GetReturnApprovalStatusDetailTag) {
//                if (response.contains(Constants.JSON_NO_DATA)) {
//                    progressBar.dismiss();
//                    //getcustomerdata();
//                    getApprovalData();
//                } else {
//
//                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetReturnApprovalStatusDetailJson, Constants.JSON_ARRAY_RESULT);
//                    if (res.length > 0) {
//
//                        ArrayList<ApprovalStatusList> approvalList = new ArrayList<>();
//                        for (int i = 0; i < res.length; i++) {
//                            ApprovalStatusList model = new ApprovalStatusList();
//                            model.setStatus(res[i][0]);
//                            model.setRemark(res[i][1]);
//                            model.setItemId(res[i][2]);
//                            model.setDspId(returnNumber);
//                            approvalList.add(model);
//                        }
//                        //A   ReturnApprovalStatusTableAdapter.insertAllApprovalData(approvalList);
//                        progressBar.dismiss();
//                        getApprovalData();
//
//
//                    }
//                    else {
//
//                        if (progressBar != null && progressBar.isShowing()) {
//                            progressBar.dismiss();
//                        }
//                    }
//                    getApprovalData();
//
//                }
//            }
        if (tag == Constants.GetPostReturnPriceUpdateTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                // showAlertDialog("Alert", "Incorrect username or password", "OK", "", "login");
                if (progressBar.isShowing()&& !isFinishing()) {
                    progressBar.dismiss();
                }
            } else {
                try {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetPostReturnPriceUpdateJson,
                            Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        if (res[0][1].contains("success")) {
//                            saveApprovalData();
//                            btnSendForApproval.setVisibility(View.GONE);
//                            btnProceed.setVisibility(View.GONE);
//                            rlRefresh.setVisibility(View.VISIBLE);
//                            isApproved = "P";
//                            initCustomerRecyclerView();
                            PriceChangeReturnApprovalFragment newDialogFragment = new PriceChangeReturnApprovalFragment();
                            Bundle bundle1 = new Bundle();
                            bundle1.putString("cusId", customer_id);
                            bundle1.putString("priceChangeId", res[0][2]);
                            newDialogFragment.setArguments(bundle1);
                            FragmentTransaction transaction = this.getSupportFragmentManager().beginTransaction();
                            newDialogFragment.show(transaction, "New_Dialog_Fragment");

                        } else {
                            showAlertDialog(res[0][0], res[0][1],
                                    getResources().getString(R.string.ok), "", "priceChangeApproval");
                        }

                    }
                    if (progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }
                }catch (Exception e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.GetPostReturnPriceUpdatePhp);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());
                    }
                }
            }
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


     public void priceCalculation(int pageload) {
        double subTotal = 0;
        double vatPercent = 0.00;
        double subTotalNew = 0;
        double vatNew = 0.00;
        if (Integer.parseInt(pKey) > 0) {
            if(pageload==1) {

                subTotalNew = 0;
                vatNew = 0.00;
                ArrayList<SalesDetailDataModel> list = new ArrayList<>();
                String PageNameNew = "";
                if (PageName.equals("GR")) {
                    PageNameNew = "'GR','BBFGR'";
                } else {
                    PageNameNew = "'BR','BBFBR'";
                }
                list = SalesTransactionDetailTableAdapter.getSalesDetailsOpenReturn(pKey, PageNameNew);
                for (int i = 0; i < list.size(); i++) {

                    double lineTotal = (Double.parseDouble(list.get(i).getH_uom_qty()) *
                            Float.parseFloat(list.get(i).getH_uom_price()) + Double.parseDouble(list.get(i).getL_uom_qty()) *
                            Float.parseFloat(list.get(i).getL_uom_price()));
                    subTotalNew = subTotalNew + lineTotal;
                    String enabled = CustomerTableAdapter.getVatEnabled(customer_id);
                    if (enabled.equals("Y")) {
                        double vat = (Double.parseDouble(list.get(i).getVatPercent()) / 100) * lineTotal;
                        vatNew = vatNew + vat;
                    }
//                if(list.get(i).getIsVatEnabled().equals("Y")) {
//
//                }

                }


                tvSubTotalAmt.setText("-" + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotalNew) + " ");
                stvSubTotalAmt = ("-" + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotalNew) + " ");
                tvVatAmt.setText("-" + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vatNew) + " ");
                stvVatAmt = ("-" + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vatNew) + " ");
                tvHeaderTotalAmount.setText(StartEndDayProcessSharedPref.getCurrency() + " -" + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotalNew + vatNew) + " ");
                stvHeaderTotalAmount = (StartEndDayProcessSharedPref.getCurrency() + " -" + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotalNew + vatNew) + " ");
            }
        }
        else {

            for (int i = 0; i < sales_details.size(); i++) {
                SalesDetailDataModel model = sales_details.get(i);

                double caseQty = safeParseDouble(model.getCaseQty());
                double pieceQty = safeParseDouble(model.getPieceQty());
                double discount = safeParseDouble(model.getDiscount());

                String itemId = model.getCld_itm_id();
                String hUomId = model.getH_uom_id();
                String lUomId = model.getL_uom_id();

                // --- Case Price (HUOM)
                double casePrice;
                if ("Y".equalsIgnoreCase(model.getHuomChange())) {
                    if (ReturnPriceChangeTempTableAdapter.IsUomExist(itemId, hUomId) > 0) {
                        casePrice = safeParseDouble(ReturnPriceChangeTempTableAdapter.getUpdatedSellingPrice(itemId, hUomId));
                    } else {
                        casePrice = safeParseDouble(model.getCasePrice()); // fallback
                    }
                } else {
                    casePrice = safeParseDouble(model.getCasePrice());
                }

                // --- Piece Price (LUOM)
                double piecePrice;
                if ("Y".equalsIgnoreCase(model.getLuomChange())) {
                    if (ReturnPriceChangeTempTableAdapter.IsUomExist(itemId, lUomId) > 0) {
                        piecePrice = safeParseDouble(ReturnPriceChangeTempTableAdapter.getUpdatedSellingPrice(itemId, lUomId));
                    } else {
                        piecePrice = safeParseDouble(model.getPiecePrice()); // fallback
                    }
                } else {
                    piecePrice = safeParseDouble(model.getPiecePrice());
                }

                // --- Line Total
                double lineTotal = (caseQty * casePrice) + (pieceQty * piecePrice) - discount;
                subTotal += lineTotal;

                // --- VAT
                if ("Y".equalsIgnoreCase(model.getIsVatEnabled())) {
                    double vatRate = safeParseDouble(model.getVatPercent());
                    vatPercent += (vatRate / 100.0) * lineTotal;
                }
            }

//            for (int i = 0; i < sales_details.size(); i++) {
//
//
//                double lineTotal = ((Integer.parseInt(sales_details.get(i).getCaseQty()) *
//                        Float.parseFloat(sales_details.get(i).getCasePrice()) + Integer.parseInt(sales_details.get(i).getPieceQty()) *
//                        Float.parseFloat(sales_details.get(i).getPiecePrice())) - Float.parseFloat(sales_details.get(i).getDiscount()));
//                subTotal = subTotal + lineTotal;
//                if (sales_details.get(i).getIsVatEnabled().equals("Y")) {
//                    double vat = (Double.parseDouble(sales_details.get(i).getVatPercent()) / 100) * lineTotal;
//                    vatPercent = vatPercent + vat;
//                }
//            }
//

            tvSubTotalAmt.setText("-" + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal) + " ");
            stvSubTotalAmt=("-" + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal) + " ");
            tvVatAmt.setText("-" + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vatPercent) + " ");
            stvVatAmt=("-" + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vatPercent) + " ");
            tvHeaderTotalAmount.setText(StartEndDayProcessSharedPref.getCurrency() + " -" + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal + vatPercent) + " ");
            stvHeaderTotalAmount=(StartEndDayProcessSharedPref.getCurrency() + " -" + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal + vatPercent) + " ");

        }
        if (flag.equals("1")) {

                double subTot = subTotalNew;
                double vatLast = vatNew;
                for (int i = 0; i < sales_details.size(); i++) {
                    double lineTotal = ((Double.parseDouble(sales_details.get(i).getCaseQty()) *
                            Float.parseFloat(sales_details.get(i).getCasePrice()) + Double.parseDouble(sales_details.get(i).getPieceQty()) *
                            Float.parseFloat(sales_details.get(i).getPiecePrice())) - Float.parseFloat(sales_details.get(i).getDiscount()));
                    subTot = subTot + lineTotal;
                    if (sales_details.get(i).getIsVatEnabled().equals("Y")) {
                        double vat = (Double.parseDouble(sales_details.get(i).getVatPercent()) / 100) * lineTotal;
                        vatLast = vatLast + vat;
                    }
                }


                tvSubTotalAmt.setText("-" + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTot) + " ");
                stvSubTotalAmt = ("-" + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTot) + " ");
                tvVatAmt.setText("-" + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vatLast) + " ");
                stvVatAmt = ("-" + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vatLast) + " ");
                tvHeaderTotalAmount.setText(StartEndDayProcessSharedPref.getCurrency() + " -" + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTot + vatLast) + " ");
                stvHeaderTotalAmount = (StartEndDayProcessSharedPref.getCurrency() + " -" + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTot + vatLast) + " ");

        }
    }
    private File createImageFile() throws IOException {
        // Create an image file name
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String imageFileName = "JPEG_" + timeStamp + "_";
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
    private void dispatchTakePictureIntent() {
        Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        takePictureIntent.putExtra(MediaStore.EXTRA_SCREEN_ORIENTATION, ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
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
//                Uri photoURI = FileProvider.getUriForFile(this,
//                        "com.example.android.fileprovider",
//                        photoFile);
                Uri photoURI = FileProvider.getUriForFile(this,
                        "com.product.sfa.fileprovider",
                        photoFile);

                takePictureIntent.putExtra(MediaStore.EXTRA_OUTPUT, photoURI);

                startActivityForResult(takePictureIntent, CAMERA);
            }
        }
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


    public static Bitmap rotateImage(Bitmap source, float angle) {
        Matrix matrix = new Matrix();
        matrix.postRotate(angle);
        return Bitmap.createBitmap(source, 0, 0, source.getWidth(), source.getHeight(),
                matrix, true);
    }


    public void onActivityResult(int requestCode, int resultCode, Intent data) {

        super.onActivityResult(requestCode, resultCode, data);
        if (resultCode == RESULT_CANCELED) {
            return;
        }
        if (requestCode == GALLERY) {
            if (data != null) {
                Uri contentURI = data.getData();
                try {
                    Bitmap bitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(), contentURI);
                    bitmap = getResizedBitmap(bitmap, 1024);
//                    bitmap = rotateImage(bitmap, 90);
                    // String path = saveImage(bitmap);
                    Toast.makeText(ReturnNewActivity.this, getResources().getString(R.string.Image_Added), Toast.LENGTH_SHORT).show();
//                    if(rBtnOnlinePay.isChecked() || rBtnPos.isChecked()){
                        ivAddReceipt.setImageBitmap(bitmap);
//                    }
//                    else {
//                        ivChequePic.setImageBitmap(bitmap);
//                    }
                    chequeImageBitmap = bitmap;
                    isImageSet = true;

                } catch (IOException e) {
                    e.printStackTrace();
                    Toast.makeText(ReturnNewActivity.this, getResources().getString(R.string.Failed_ar), Toast.LENGTH_SHORT).show();
                }
            }
        } else if (requestCode == CAMERA) {
//            Bitmap thumbnail = (Bitmap) data.getExtras().get("data");
//            ivChequePic.setImageBitmap(thumbnail);
//            chequeImageBitmap = thumbnail;
//            isImageSet = true;
            File imgFile = new File(currentPhotoPath);
            if (imgFile.exists()) {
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
//                myBitmap = rotateImage(myBitmap, 90);
//                ivChequePic.setImageBitmap(myBitmap);
//                chequeImageBitmap = myBitmap;
//                if(rBtnOnlinePay.isChecked() || rBtnPos.isChecked()){
                    ivAddReceipt.setImageBitmap(rotatedBitmap);
//                }
//                else {
//                    ivChequePic.setImageBitmap(rotatedBitmap);
//                }
                chequeImageBitmap = rotatedBitmap;
                isImageSet = true;
            }
            Toast.makeText(ReturnNewActivity.this, getResources().getString(R.string.Image_Added), Toast.LENGTH_SHORT).show();
        } else if (requestCode == 201 && resultCode == 2) {
            removeExistingImage();
        }
        else if (requestCode == 3) {
            if (resultCode == RESULT_OK) {
//                String count= data.getStringExtra("InvCount");
                item_id= data.getStringExtra("ItemCode");
                item_name= data.getStringExtra("ItemName");
                spec= data.getStringExtra("spec");
                weighingItem= data.getStringExtra("weighingItem");
                etPcRtnQty.clearFocus();
                etCsRtnQty.clearFocus();
                tvItemName.setText(item_name);
                reasonSpinner.setSelection(0);
                higherUomSpinner.setSelection(0);
                lowerUomSpinner.setSelection(0);
                setHigherUomSpinner();
//                        setLowerUomSpinner();
                priceCalculation(0);

                tvRet_H_uom.setText("");
                tvRet_L_uom.setText("");
                tvRet_H_uom_id.setText("");
                tvRet_L_uom_id.setText("");
                tvElg_H_uom_id.setText("");
                tvElg_L_uom_id.setText("");
                delNoteId = "0";
                delNoteName = "";
                inv_date = "";
                etCsRtnQty.setEnabled(true);
                etPcRtnQty.setEnabled(true);

                if(spec.equals("Y")){
                    btnAddBatch.setVisibility(View.VISIBLE);
                    btnAddItem.setVisibility(View.GONE);
                    btnAddSerial.setVisibility(View.GONE);
                }else if(spec.equals("S")){
                    btnAddSerial.setVisibility(View.VISIBLE);
                    btnAddItem.setVisibility(View.GONE);
                    btnAddBatch.setVisibility(View.GONE);
                }else {
                    btnAddBatch.setVisibility(View.GONE);
                    btnAddItem.setVisibility(View.VISIBLE);
                    btnAddSerial.setVisibility(View.GONE);
                }

                if (progressBar != null && progressBar.isShowing()){
                    progressBar.dismiss();
                }

//                JsonObject= data.getStringExtra("JsonObject");
//                tvCount.setText(count + " Invoices Selected");
//                InvoiceCount = count;
            }
        }
        else if (requestCode == 4) {
            if(resultCode == RESULT_OK) {
//                try {
                    Bitmap receiptImageBitmap = null;
                    String reasonName,Huom, HuomVal, Luom, LuomVal, customerId, paymentType, itemName, spec, prdId, delHUomName, delLUomName,reqHuomUPC,reqLuomUpc,higherReturnPrice,lowerReturnPrice,WeighingItem;
                    String Index, reasonId;
                    Huom = data.getStringExtra("Huom");
                    HuomVal = data.getStringExtra("HuomVal");
                    Luom = data.getStringExtra("Luom");
                    LuomVal = data.getStringExtra("LuomVal");
                    customerId = data.getStringExtra("customer_id");
                    paymentType = data.getStringExtra("payment_type");
                    itemName = data.getStringExtra("ItemName");
                    spec = data.getStringExtra("spec");
                    WeighingItem = data.getStringExtra("weighingItem");
                    prdId = data.getStringExtra("PrdId");
//                    Index = data.getStringExtra("Index");
                    delHUomName = data.getStringExtra("DelHUomName");
                    delLUomName = data.getStringExtra("DelLUomName");
                    reasonId = data.getStringExtra("reasonId");
                    reasonName = data.getStringExtra("reasonName");
                    reqLuomUpc = data.getStringExtra("reqLuomUpc");
                    reqHuomUPC = data.getStringExtra("reqHuomUPC");
                    higherReturnPrice = data.getStringExtra("higherReturnPrice");
                    lowerReturnPrice = data.getStringExtra("lowerReturnPrice");
                    byte[] byteArray1 = data.getByteArrayExtra("receiptImage");
                    if (byteArray1 != null) {
                        receiptImageBitmap = BitmapFactory.decodeByteArray(byteArray1, 0, byteArray1.length);
                    }else {

                    }
                    confirmDetailData(prdId,spec,receiptImageBitmap, Huom, Luom, delHUomName, delLUomName, HuomVal, LuomVal, reasonId,reasonName,reqHuomUPC,reqLuomUpc,higherReturnPrice,lowerReturnPrice,customerId,paymentType,itemName,WeighingItem);
//                }
//                catch (Exception e){
////                    showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "");
//                    showAlertDialog(getResources().getString(R.string.alert), "1233", getResources().getString(R.string.ok), "", "");
//                }
            }
        }
        else if (requestCode == 6) {
            if (resultCode == RESULT_OK) {
                IsHuomChange= data.getStringExtra("IsHuomChange");
                IsLuomChange= data.getStringExtra("IsLuomChange");
                LuomId= data.getStringExtra("Luom");
                HuomId= data.getStringExtra("Huom");
                HuomPrice= data.getStringExtra("Huomprice");
                Luomprice= data.getStringExtra("Luomprice");
                UpdatedHuomPrice= data.getStringExtra("UpdatedHuomPrice");
                UpdatedLuomprice= data.getStringExtra("UpdatedLuomprice");
                reasonId= data.getStringExtra("reasonId");
                etPcRtnQty.clearFocus();
                etCsRtnQty.clearFocus();
                tvItemName.setText(item_name);
//                reasonSpinner.setSelection(Integer.parseInt(reasonId));

                if (!item_id.equals("0"))
                {
                    if (etPcRtnQty.getText().toString().trim().isEmpty() || etPcRtnQty.getText().toString().equals("")) {
                        etPcRtnQty.setText("0");
                        resetLUomPriceColorsAndTexts();
                    }
                    if (!(etCsRtnQty.getText().toString().equals("")) || !(etPcRtnQty.getText().toString().equals(""))) {
                        String caseprice, pieceprice, pcQty, csQty;

                        if (lowerUomList.size() > 0) {
                            if(IsLuomChange.equals("Y"))
                                pieceprice=UpdatedLuomprice;
                            else
                                pieceprice = lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getReturnPrice();// RouteItemsTableAdapter.getItemPiecePrice(customer_id, item_id);
                             } else {
                            pieceprice = "0";
                        }
                        if(IsHuomChange.equals("Y"))
                            caseprice=UpdatedHuomPrice;
                        else
                            caseprice = higherUomList.get(higherUomSpinner.getSelectedItemPosition()).getReturnPrice(); //RouteItemsTableAdapter.getItemCasePrice(customer_id, item_id);

                        Double subTotal = 0.0;
                        if (etPcRtnQty.getText().toString().equals("")) {
                            pcQty = "0";
                        } else {
                            pcQty = etPcRtnQty.getText().toString();
                        }
                        if (etCsRtnQty.getText().toString().equals("")) {
                            csQty = "0";
                        } else {
                            csQty = etCsRtnQty.getText().toString();
                        }
                        if(IsHuomChange.equals("Y")) {
                            if(Integer.parseInt(csQty)>0) {
                                tvHuomPrice.setText(UpdatedHuomPrice);
                                tvHuomPrice.setTextColor(this.getResources().getColor(R.color.red_three));
                                tvHuom.setTextColor(this.getResources().getColor(R.color.red_three));
                            }
                            else
                                tvHuomPrice.setText(higherUomList.get(higherUomSpinner.getSelectedItemPosition()).getReturnPrice());
                        }
                        else{
                            tvHuomPrice.setText(higherUomList.get(higherUomSpinner.getSelectedItemPosition()).getReturnPrice());
                        }
                        if(IsLuomChange.equals("Y")) {
                            if(Integer.parseInt(pcQty)>0) {
                                tvLuomPrice.setText(UpdatedLuomprice);
                                tvLuomPrice.setTextColor(this.getResources().getColor(R.color.red_three));
                                tvLuom.setTextColor(this.getResources().getColor(R.color.red_three));
                            }
                            else{
                                if(lowerUomList.size()>0)
                                    tvLuomPrice.setText(lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getReturnPrice());
                            }
                        }
                        else{
                            if(lowerUomList.size()>0)
                                tvLuomPrice.setText(lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getReturnPrice());
                        }

                        try {


                            subTotal = Double.parseDouble(csQty) * Double.parseDouble(caseprice) +
                                    Double.parseDouble(pcQty) * Double.parseDouble(pieceprice);
                        } catch (Exception ex) {
                            subTotal = 0.0;
                        }
                        String SubTot = String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);
                        tvTotalAmt.setText(" " + SubTot);
                    }
                    else

                        tvTotalAmt.setText("0");

                }



                if (progressBar != null && progressBar.isShowing()){
                    progressBar.dismiss();
                }

            }
        }
    }
     private void confirmDetailData(String prd_ID,String spec,Bitmap imgReceipt, String LoadInHUom, String LoadInLUom, String LoadInHUomName, String LoadInLUomName, String LoadInHQty, String LoadInLQty, String reasonId,String reasonName,String reqHuomUPC,String reqLuomUpc,String higherReturnPrice,String lowerReturnPrice,String customer_id,String payment_type,String itemName,String WeighingItem) {


//         try {

         if (Integer.parseInt(pKey) > 0) {
             flag = "1";
         }

         Double totdiscamt = 0.0;
         int Luomupc;
         Double linetotal;

         SalesDetailDataModel prvModel = new SalesDetailDataModel();
         prvModel.setCld_itm_id(prd_ID);

         if (imgReceipt == null) {
             prvModel.setItem_img(null);
         } else {

             ByteArrayOutputStream streamReceipt = new ByteArrayOutputStream();
             imgReceipt.compress(Bitmap.CompressFormat.JPEG, 100, streamReceipt);
             byte[] byteArrayReceipt = streamReceipt.toByteArray();
             imgReceipt = null;
//                 String encodedReceipt = Base64.encodeToString(byteArrayReceipt, Base64.DEFAULT);
             prvModel.setItem_img(byteArrayReceipt);
         }

         String modetype = "";
         CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
         if (status.isConnected() != null) {
             prvModel.setMode(Variables.ONLINE);
             prvModel.setOrdId("0");
             prvModel.setSalNumber("0");

         } else {
             prvModel.setMode(Variables.OFFLINE);
             prvModel.setSalId("0");
             prvModel.setSalNumber("0");
         }


         prvModel.setRsn_id(reasonId);

//m                            prvModel.setCasePrice(higherUomList.get(higherUomSpinner.getSelectedItemPosition()).getReturnPrice());

         prvModel.setCasePrice(RouteItemsSelUOMTableAdapter.getUomReturnPrice(prd_ID, LoadInHUom, customer_id, payment_type));
         double caseprice=0.0,pieceprice=0.0;
         if (lowerUomList.size() > 0) {
             prvModel.setPiecePrice(lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getReturnPrice());
             prvModel.setLowerSpclPriceId(lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getSplPriceId());
             pieceprice = Double.parseDouble(lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getReturnPrice());
         } else {
             prvModel.setPiecePrice("0");
             prvModel.setLowerSpclPriceId("0");
             pieceprice = 0;
         }
         caseprice= Double.parseDouble(higherUomList.get(higherUomSpinner.getSelectedItemPosition()).getReturnPrice());
         prvModel.setUpdatedHuomPrice(tvHuomPrice.getText().toString().trim());
         prvModel.setUpdatedLuomPrice(tvLuomPrice.getText().toString().trim());
         prvModel.setH_uom_id(LoadInHUom);
         prvModel.setL_uom_id(LoadInLUom);

         // ✅ Updated logic to check from return price table first
                                if(lowerUomList.size()>0)
                                    prvModel.setL_uom_id(lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getId());
                                else
                                    prvModel.setL_uom_id("0");

                                String itemId = prd_ID;
                                String hUomId = prvModel.getH_uom_id();
                                String lUomId = prvModel.getL_uom_id();

                                if (ReturnPriceChangeTempTableAdapter.IsUomExist(itemId, hUomId) > 0) {
                                    String hPrice = ReturnPriceChangeTempTableAdapter.getUpdatedSellingPrice(itemId, hUomId);
                                    String SpecialPriceId = ReturnPriceChangeTempTableAdapter.getSpecialPriceId(itemId, hUomId);
                                   prvModel.setCasePrice(hPrice != null ? hPrice : "0");
                                   caseprice=Double.parseDouble(hPrice);
                                    prvModel.setHuomChange("Y");
                                    prvModel.setHigherSpclPriceId(SpecialPriceId);
                                } else {
                                    prvModel.setCasePrice(higherUomList.get(higherUomSpinner.getSelectedItemPosition()).getReturnPrice());
                                    prvModel.setHuomChange("N");
                                    if (higherUomList.size() > 0)
                                        prvModel.setHigherSpclPriceId(higherUomList.get(higherUomSpinner.getSelectedItemPosition()).getSplPriceId());
                                    else
                                        prvModel.setHigherSpclPriceId("0");

                                }

                                if (ReturnPriceChangeTempTableAdapter.IsUomExist(itemId, lUomId) > 0) {
                                    String lPrice = ReturnPriceChangeTempTableAdapter.getUpdatedSellingPrice(itemId, lUomId);
                                    String SpecialPriceId = ReturnPriceChangeTempTableAdapter.getSpecialPriceId(itemId, lUomId);
                                    prvModel.setPiecePrice(lPrice != null ? lPrice : "0");
                                    pieceprice=Double.parseDouble(lPrice);
                                    prvModel.setLuomChange("Y");
                                    prvModel.setLowerSpclPriceId(SpecialPriceId);
                                } else {
                                    if (lowerUomList.size() > 0) {
                                        prvModel.setPiecePrice(lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getReturnPrice());
                                        prvModel.setLowerSpclPriceId(lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getSplPriceId());
                                    } else {
                                        prvModel.setPiecePrice("0");
                                        prvModel.setLowerSpclPriceId("0");
                                    }
                                    prvModel.setLuomChange("N");

                                }



//
//         double updatedHuomPrice = safeParseDouble(prvModel.getUpdatedHuomPrice());
//         double originalHuomPrice = safeParseDouble(prvModel.getCasePrice());
//
//         if (originalHuomPrice != updatedHuomPrice && updatedHuomPrice != 0) {
//             caseprice = updatedHuomPrice;
//             prvModel.setHuomChange("Y");
//         } else {
//             pieceprice = originalHuomPrice;
//             prvModel.setHuomChange("N");
//         }
//
//         double updatedLuomPrice = safeParseDouble(prvModel.getUpdatedLuomPrice());
//         double originalLuomPrice = safeParseDouble(prvModel.getPiecePrice());
//
//         if (originalLuomPrice != updatedLuomPrice && updatedLuomPrice != 0) {
//             pieceprice = updatedLuomPrice;
//             prvModel.setLuomChange("Y");
//         } else {
//             pieceprice = originalLuomPrice;
//             prvModel.setLuomChange("N");
//         }

         if(!LoadInLUom.equals("0")){
//m                                prvModel.setPiecePrice(lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getReturnPrice());
//                 prvModel.setPiecePrice(RouteItemsSelUOMTableAdapter.getUomReturnPrice(prd_ID,LoadInLUom, customer_id,payment_type));
                 prvModel.setPieceQty(LoadInLQty);
//                 prvModel.setL_uom_name(LoadInLUomName);
                 prvModel.setL_uom_name(RouteItemsSelUOMTableAdapter.getUomName(item_id,LoadInLUom));
                 Luomupc = Integer.parseInt(reqLuomUpc);
                 prvModel.setL_uom_upc(reqLuomUpc);
//m                                linetotal = (Double.parseDouble(etCsRtnQty.getText().toString().trim()) * Double.parseDouble(higherUomList.get(higherUomSpinner.getSelectedItemPosition()).getReturnPrice()) +
//m                                        Double.parseDouble(etPcRtnQty.getText().toString().trim()) * Double.parseDouble(lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getReturnPrice()));
                 linetotal = (Double.parseDouble(LoadInHQty) *caseprice +
                         Double.parseDouble(LoadInLQty) * pieceprice);
             }
             else {
                 prvModel.setPiecePrice("0");
                 prvModel.setPieceQty("0");
                 prvModel.setL_uom_id("0");
                 prvModel.setL_uom_name("-");
                 Luomupc = 0;
                 prvModel.setL_uom_upc("0");
//                 linetotal = (Double.parseDouble(LoadInHQty) * Double.parseDouble(higherReturnPrice));
                 linetotal = (Double.parseDouble(LoadInHQty) *caseprice );
             }

             ;
             //Log.d("case",RouteItemsTableAdapter.getItemCasePrice(customer_id, item_id));
             //Log.d("piece",RouteItemsTableAdapter.getItemPiecePrice(customer_id, item_id));
//                    prvModel.setUpc(CustomerItemsTableAdapter.getItemUPC(customer_id, item_id));
             prvModel.setEcaseqty("0");
             prvModel.setEpieceqty("0");
             prvModel.setCaseQty(LoadInHQty);



//             prvModel.setH_uom_name(LoadInHUomName);
             prvModel.setH_uom_name(RouteItemsSelUOMTableAdapter.getUomName(item_id,LoadInHUom));
             int Huomupc = Integer.parseInt(reqHuomUPC);
             prvModel.setH_uom_upc(reqHuomUPC);

             prvModel.setSal_id("");
             prvModel.setSpa_prm_id(tvPrm_Id.getText().toString().trim());
             //prvModel.setH_uom_id(ReturnItemsTableAdapter.getHUomID(deliveryNoteList.get(deliveryNoteSpinner.getSelectedItemPosition()).getName(), item_id));
             //prvModel.setL_uom_id(ReturnItemsTableAdapter.getLUomID(deliveryNoteList.get(deliveryNoteSpinner.getSelectedItemPosition()).getName(), item_id));
             prvModel.setUpc(RouteItemsTableAdapter.getPrdUpc(prd_ID));
             //int upc=Integer.parseInt(RouteItemsTableAdapter.getPrdUpc(item_id));
//             int tot = (Huomupc * Integer.parseInt(LoadInHQty)) +
//                     (Luomupc * Integer.parseInt(LoadInLQty));
//                            Double Disc = tot * Double.parseDouble(tvDisc.getText().toString().trim());
             prvModel.setDiscount("0");

             String LineTot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", linetotal);
             prvModel.setLineTotal(LineTot);
             prvModel.setPrm_trn_id("0");
             prvModel.setPrm_id("0");
             String enabled = CustomerTableAdapter.getVatEnabled(customer_id);
             if (enabled.equals("")) {
                 prvModel.setIsVatEnabled("Y");
             } else {
                 prvModel.setIsVatEnabled(enabled);
             }

             //prvModel.setVatPercent(CustomerItemsTableAdapter.getSingleVatPercent(customer_id, item_id));
             prvModel.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, prd_ID));
             prvModel.setOrdId("0");
             prvModel.setSpec(spec);
             prvModel.setWeighing_item(WeighingItem);
             sales_details.add(prvModel);

             ReturnArrayList rwModel = new ReturnArrayList();
             //rwModel.setOrderType(orderList.get(orderTypeSpinner.getSelectedItemPosition()).getName());
//                            rwModel.setItemName(item_name);
             rwModel.setItemName(itemName);
             rwModel.setItemId(prd_ID);
             rwModel.setPrn_trn_id("0");
             rwModel.setPrm_id("0");
             rwModel.setInvoiceNo("0");
             rwModel.setReason(reasonName);
             rwModel.setCaseQty(LoadInHQty);
             rwModel.setPieceQty(LoadInLQty);
             rwModel.setSal_id("");
             rwModel.setSpa_prm_id("0");
             rwModel.setCasePrice(prvModel.getCasePrice());
             rwModel.setPiecePrice(prvModel.getPiecePrice());
             rwModel.setH_uom_id(prvModel.getH_uom_id());
             rwModel.setL_uom_id(prvModel.getL_uom_id());
             rwModel.setH_uom_name(prvModel.getH_uom_name());
             rwModel.setL_uom_name(prvModel.getL_uom_name());
             rwModel.setH_uom_upc(prvModel.getH_uom_upc());
             rwModel.setL_uom_upc(prvModel.getL_uom_upc());

             rwModel.setItem_img(prvModel.getItem_img());
             rwModel.setSpec(spec);
             rwModel.setWeighing_item(WeighingItem);

             String vatEnabled = CustomerTableAdapter.getVatEnabled(customer_id);
             if (enabled.equals("")) {
                 rwModel.setIsVatEnabled("Y");
             } else {
                 rwModel.setIsVatEnabled(enabled);
             }
             //rwModel.setVatPercentage(CustomerItemsTableAdapter.getSingleVatPercent(customer_id, prvModel.getCld_itm_id()));
             rwModel.setVatPercentage(RouteItemsTableAdapter.getvatpercentage(customer_id, prvModel.getCld_itm_id()));
             Log.d("CaseQty", prvModel.getCaseQty().toString());
             Log.d("PieceQty", prvModel.getPieceQty().toString());
             Log.d("CasePrice", prvModel.getCasePrice().toString());
             Log.d("PiecePrice", prvModel.getPiecePrice().toString());

             rwModel.setMode(prvModel.getMode());
             rwModel.setDln_delivery_no(prvModel.getSalNumber());
         rwModel.setUpdatedHuomPrice(UpdatedHuomPrice);
         rwModel.setUpdatedLuomPrice(UpdatedLuomprice);
         double actualcaseprice=0.0,actualpieceprice=0.0;
         actualcaseprice= Double.parseDouble(higherUomList.get(higherUomSpinner.getSelectedItemPosition()).getReturnPrice());
         if (lowerUomList.size() > 0)
         actualpieceprice=Double.parseDouble(lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getReturnPrice());
         else
             actualpieceprice = 0.0;

         Double hprice=0.00,lprice=0.00;


         if (ReturnPriceChangeTempTableAdapter.IsUomExist(itemId, hUomId) > 0) {
             String hPrice = ReturnPriceChangeTempTableAdapter.getUpdatedSellingPrice(itemId, hUomId);
             rwModel.setCasePrice(hPrice != null ? hPrice : "0");
             hprice=Double.parseDouble(hPrice);
             rwModel.setHuomChange("Y");
         } else {
             rwModel.setCasePrice(higherUomList.get(higherUomSpinner.getSelectedItemPosition()).getReturnPrice());
             rwModel.setHuomChange("N");
             hprice=Double.parseDouble(rwModel.getCasePrice());
         }

         if (ReturnPriceChangeTempTableAdapter.IsUomExist(itemId, lUomId) > 0) {
             String lPrice = ReturnPriceChangeTempTableAdapter.getUpdatedSellingPrice(itemId, lUomId);
             rwModel.setPiecePrice(lPrice != null ? lPrice : "0");
             lprice=Double.parseDouble(lPrice);
             rwModel.setLuomChange("Y");
         } else {
             if (lowerUomList.size() > 0) {
                 rwModel.setPiecePrice(lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getReturnPrice());
                 rwModel.setLuomChange("N");
                 lprice = Double.parseDouble(rwModel.getPiecePrice());
             }
             else {
                 rwModel.setPiecePrice("0");
                 rwModel.setLuomChange("N");
                 lprice = Double.parseDouble(rwModel.getPiecePrice());
             }
         }


         Double subTotal = Double.parseDouble(prvModel.getCaseQty()) * hprice +
                 Double.parseDouble(prvModel.getPieceQty()) * lprice
                 - Double.parseDouble(prvModel.getDiscount());
//             Double subTotal = Double.parseDouble(prvModel.getCaseQty()) * Double.parseDouble(prvModel.getCasePrice()) +
//                     Double.parseDouble(prvModel.getPieceQty()) * Double.parseDouble(prvModel.getPiecePrice())
//                     - Double.parseDouble(prvModel.getDiscount());
             String SubTot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);

                 rwModel.setAmount(SubTot);
             rwModel.setDiscount("0");
         Double actualsubTotal = Double.parseDouble(prvModel.getCaseQty()) * actualcaseprice +
                 Double.parseDouble(prvModel.getPieceQty()) * actualpieceprice
                 - Double.parseDouble(prvModel.getDiscount());
         String actualSubTot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", actualsubTotal);

         rwModel.setTotAmt_NoPriceChange(actualSubTot);
         rwModel.setPageName(PageName);
         rwModel.setHigherSpclPriceId(prvModel.getHigherSpclPriceId());
         rwModel.setLowerSpclPriceId(prvModel.getLowerSpclPriceId());

             itemList.add(rwModel);
         TempReturnListTableAdapter.insertReturnDetail(rwModel);
         loadReturnItemsForListing();
//         returnAdapter.notifyDataSetChanged();


             item_id = "0";
//                            item_name = getString(R.string.select_item);
//                            tvItemName.setText(item_name);
             itemName = getString(R.string.select_item);
             tvItemName.setText(itemName);
             reasonSpinner.setSelection(0);
             priceCalculation(0);

             etCsRtnQty.clearFocus();

             etCsRtnQty.setText("");

             etPcRtnQty.setText("");
         setViewsVisibility(View.INVISIBLE, tvLuom, tvLuomPrice, tvLuomSep);
         setViewsVisibility(View.INVISIBLE, tvHuom, tvHuomPrice, tvHuomSep);
         tvHuomPrice.setTextColor(this.getResources().getColor(R.color.grey_three));
         tvHuom.setTextColor(this.getResources().getColor(R.color.grey_three));
         tvLuomPrice.setTextColor(this.getResources().getColor(R.color.grey_three));
         tvLuom.setTextColor(this.getResources().getColor(R.color.grey_three));

         removeExistingImage();

             // tvTotalAmt.setText("0.000");
             tvTotalAmt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble("0")));

             setHigherUomSpinner();
             inv_date="";
             etCsRtnQty.setEnabled(false);
             etPcRtnQty.setEnabled(false);
//         }
//         catch (Exception e){
//             showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "");
//         }

     }

     private void openSettings() {
        Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
        Uri uri = Uri.fromParts("package", getPackageName(), null);
        intent.setData(uri);
        startActivityForResult(intent, 101);
    }
    private void takeCameraImage() {
        Dexter.withActivity(this)
                .withPermissions(Manifest.permission.CAMERA, Manifest.permission.READ_MEDIA_IMAGES)
                .withListener(new MultiplePermissionsListener() {
                    @Override
                    public void onPermissionsChecked(MultiplePermissionsReport report) {
                        if (report.areAllPermissionsGranted()) {
//                            Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
//                            if (takePictureIntent.resolveActivity(getPackageManager()) != null) {
//                                startActivityForResult(takePictureIntent, 101);
//                            }
                            dispatchTakePictureIntent();
                        }
                    }

                    @Override
                    public void onPermissionRationaleShouldBeShown(List<PermissionRequest> permissions, PermissionToken token) {
                        token.continuePermissionRequest();
                    }
                }).check();
    }
    private void removeExistingImage() {
//        if(rBtnOnlinePay.isChecked() || rBtnPos.isChecked()){
            ivAddReceipt.setImageResource(R.drawable.addimage);
//        }
//        else {
//            ivChequePic.setImageResource(R.drawable.addimage);
//        }
        chequeImageBitmap = null;
        isImageSet = false;

    }
    private void viewSelectedImage() {
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        chequeImageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
        byte[] byteArray = stream.toByteArray();
        Intent intent = new Intent(this, ViewCapturedImageActivity.class);
        //intent.putExtra("image", byteArray);
        intent.putExtra("intentFlag", "after");
//
//        if(rBtnOnlinePay.isChecked() || rBtnPos.isChecked()){
            ivAddReceipt.buildDrawingCache();
            Bitmap bitmap = ivAddReceipt.getDrawingCache();
            intent.putExtra("BitmapImage", bitmap);
//        }
//        else {
//            ivChequePic.buildDrawingCache();
//            Bitmap bitmap = ivChequePic.getDrawingCache();
//            intent.putExtra("BitmapImage", bitmap);
//        }


        startActivityForResult(intent, 201);
    }

    private void AskPermission() {
        Dexter.withContext(this)
                .withPermissions(Manifest.permission.CAMERA, Manifest.permission.READ_MEDIA_IMAGES)
                .withListener(new MultiplePermissionsListener() {
                    @Override
                    public void onPermissionsChecked(MultiplePermissionsReport report) {
                        if (report.areAllPermissionsGranted()) {
                            takeCameraImage();
                        }
                        if (report.isAnyPermissionPermanentlyDenied()) {
                            openSettings();
                        }
                    }

                    @Override
                    public void onPermissionRationaleShouldBeShown(List<PermissionRequest> permissions, PermissionToken token) {
                        token.continuePermissionRequest();
                    }
                }).check();
    }

    @Override
    public void TextChange(int pos, int index, String val) {

        //priceCalculation();
        //nwPeviousReturnAdapter.notifyItemChanged(pos);
    }

    @RequiresApi(api = Build.VERSION_CODES.N)
    @Override
    public void cancel(int pos, String prntrnid, int type) {
        String pKey2 = SalesTransactionDetailTableAdapter.getSingleGRReturnId(pKey, PageName);
        pKey = "0";

        try {
            //sales_details.remove(pos);
            //Toast.makeText(this, prntrnid.toString(), Toast.LENGTH_SHORT).show();
            //sales_details.removeIf(prm_trn_id ->  (prm_trn_id.equals(prntrnid.toString())));

//            int k=sales_details.size();
//            int a[];
//            String s1="";
//            for(int i=k-1;i>=0;i--)
//            {
//                if(sales_details.get(i).getPrm_trn_id().equals(prntrnid.toString()))
//                {
//                    if(s1.equals("")) {
//                        s1 = String.valueOf(i);
//                    }
//                    else
//                    {
//                        s1=s1+","+String.valueOf(i);
//                    }
//                    //sales_details.remove(i);
//                }
//            }
//
//            String[] namesList = s1.split(",");
//            for(String name : namesList){
//                sales_details.remove(Integer.parseInt(name));
//            }
            sales_details.remove(pos);


        } catch (Exception ex) {


        }
        //       returnAdapter.notifyDataSetChanged();
//        returnAdapter.notifyItemRemoved(pos);
//        returnAdapter.notifyItemRangeChanged(pos, itemList.size());
        priceCalculation(0);
    }

    @Override
    public void PopUp(int pos) {
        if(!(sales_details.get(pos).getItem_img()==null)) {
            BadReturnImageFragment creditDialog = new BadReturnImageFragment();
            Bundle bundle = new Bundle();
            bundle.putByteArray("img", sales_details.get(pos).getItem_img());
            bundle.putString("itemId", sales_details.get(pos).getCld_itm_id());
            creditDialog.setArguments(bundle);
            creditDialog.show(getSupportFragmentManager(), "ImageDialog");
            return;
        }
    }

    @Override
    public void AddData(String invno) {
        String s = invno;
    }

     @Override
     public void finishPriceChange() {

     }

     @Override
     public void returnsave(String ApprovalId) {
         if (String.valueOf(PageName).equals("GR")) {

             GRPriceChangeReturn_ApprovalId = ApprovalId;
         }else{
             BRPriceChangeReturn_ApprovalId = ApprovalId;
         }
        loadReturnItemsForListing();
        btnPricechangeApproval.setVisibility(View.GONE);
        btnProceed.setVisibility(View.VISIBLE);
         if((LoginSharedPref.getRotOpenReturnApproval().contains("GR") && PageName.equals("GR"))
                 || (LoginSharedPref.getRotOpenReturnApproval().contains("BR") && PageName.equals("BR"))) {
             btnProceed.setText(getResources().getString(R.string.send_for_approval));
         }
         else
         {
             btnProceed.setText(getResources().getString(R.string.proceed));
         }

     }


     public class CustomTextWatcher implements TextWatcher {

        long delay = 1000;
        long last_text_edit_time = 0;
        String strText = "";
        Handler handler = new Handler();
        private int position;
        private int listPosition;
        private Runnable input_finish_checker = new Runnable() {
            public void run() {
                if (System.currentTimeMillis() > (last_text_edit_time + delay - 1000)) {
                    //      listener.TextChange(position, listPosition, strText);
                    runOneTimeCase = false;
                    runOneTimePiece = false;
                }
            }
        };

        public void updatePosition(int position, int listPosition) {
            this.position = position;
            this.listPosition = listPosition;

        }

        @Override
        public void afterTextChanged(Editable s) {
            if (runOneTimeCase) {
                strText = s.toString().trim();
                if (Integer.parseInt(strText) < Integer.parseInt(tvCsElgQty.getText().toString())) {
                    itemList.get(position).setCaseQty(strText);
                    etCsRtnQty.setText(strText);
                } else {
                    etCsRtnQty.setText("0");
                    resetHUomPriceColorsAndTexts();
                }
            }
            if (runOneTimePiece) {
                strText = s.toString().trim();
                if (Integer.parseInt(strText) < Integer.parseInt(tvPcElgQty.getText().toString())) {
                    itemList.get(position).setPieceQty(strText);
                } else {
                    etPcRtnQty.setText("0");
                    resetLUomPriceColorsAndTexts();
                }
                //   notifyItemChanged(position);
                //  last_text_edit_time = System.currentTimeMillis();

                //  handler.postDelayed(input_finish_checker, delay);

            }

        }

        @Override
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        @Override
        public void onTextChanged(CharSequence s, int start, int before, int count) {
            handler.removeCallbacks(input_finish_checker);
//            handler.removeCallbacks(null);
        }

    }
     private void loadReturnItemsForListing() {
         itemList.clear();
         ArrayList<ReturnArrayList> dbData = TempReturnListTableAdapter.selectReturnDetails(PageName);

         boolean huomLuomChanged = false; // 👈 Flag to track condition

         for (int i = 0; i < dbData.size(); i++) {
             ReturnArrayList item = dbData.get(i);

             if (!TextUtils.isEmpty(item.getCaseQty()) && !item.getCaseQty().equals("0") ||
                     !TextUtils.isEmpty(item.getPieceQty()) && !item.getPieceQty().equals("0")) {

                 ReturnArrayList model = new ReturnArrayList();

                 model.setItemId(item.getItemId());
                 model.setItemName(item.getItemName());
                 model.setReason(item.getReason());
                 model.setCaseQty(item.getCaseQty());
                 model.setPieceQty(item.getPieceQty());
                 model.setCasePrice(item.getCasePrice());
                 model.setPiecePrice(item.getPiecePrice());
                 model.setH_uom_id(item.getH_uom_id());
                 model.setL_uom_id(item.getL_uom_id());
                 model.setH_uom_name(item.getH_uom_name());
                 model.setL_uom_name(item.getL_uom_name());
                 model.setH_uom_upc(item.getH_uom_upc());
                 model.setL_uom_upc(item.getL_uom_upc());
                 model.setItem_img(item.getItem_img());
                 model.setIsVatEnabled(item.getIsVatEnabled());
                 model.setVatPercentage(item.getVatPercentage());
                 model.setMode(item.getMode());
                 model.setDln_delivery_no(item.getDln_delivery_no());
                 model.setAmount(item.getAmount());
                 model.setDiscount(item.getDiscount());
                 model.setSpec(item.getSpec());
                 model.setHuomChange(item.getHuomChange());
                 model.setLuomChange(item.getLuomChange());
                 model.setUpdatedHuomPrice(item.getUpdatedHuomPrice());
                 model.setUpdatedLuomPrice(item.getUpdatedLuomPrice());
                 model.setIs_Approved(item.getIs_Approved());
                 model.setTotAmt_NoPriceChange(item.getTotAmt_NoPriceChange());
                 model.setWeighing_item(item.getWeighing_item());
                 model.setHigherSpclPriceId(item.getHigherSpclPriceId());
                 model.setLowerSpclPriceId(item.getLowerSpclPriceId());

                 // ✅ Check the condition here
                 if ("Y".equalsIgnoreCase(item.getHuomChange()) || "Y".equalsIgnoreCase(item.getLuomChange())) {
                     huomLuomChanged = true;
                 }

                 // VAT calculation
                 try {
                     double total = Double.parseDouble(item.getAmount());
                     double discount = Double.parseDouble(item.getDiscount());
                     double net = total - discount;
                     double vatPercent = Double.parseDouble(item.getVatPercentage());
                     double vatAmt = net * vatPercent / 100;
                     // model.setVatAmount(String.format(Locale.US, "%.2f", vatAmt));
                 } catch (Exception e) {
                     // model.setVatAmount("0.00");
                 }

                 itemList.add(model);
             }
         }
         priceCalculation(0);
         returnAdapter.notifyDataSetChanged();

         Log.d("ReturnModelList", "Loaded " + itemList.size() + " items");

         // ✅ Perform your activity-level check here
         if (huomLuomChanged) {
            btnProceed.setVisibility(View.INVISIBLE);
             if(languageManager.getLang().equals("en")) {
                 btnPricechangeApproval.setVisibility(View.VISIBLE);
             }else if(languageManager.getLang().equals("ar")){
                 btnPricechangeApproval.setVisibility(View.VISIBLE);
             }
         }
     }

     private void setViewsVisibility(int visibility, View... views) {
         for (View v : views) {
             if (v != null) v.setVisibility(visibility);
         }
     }
     private int safeParseInt(String val) {
         return (int) safeParseDouble(val);
     }
     private double safeParseDouble(String val) {
         if (val == null || val.isEmpty() || val.trim().equals(".") || val.trim().equals("-") || val.trim().equals("-.")) {
             return 0.0;
         }
         try {
             return Double.parseDouble(val.trim().replace(",", ""));
         } catch (NumberFormatException e) {
             return 0.0;
         }
     }
     private void sendPriceChangeApprovalPhp() {
        String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);

         CheckNetworkStatus status = new CheckNetworkStatus(this);
         if (status.isConnected() != null) {
             if (!(isFinishing()) && !progressBar.isShowing()) {
                 progressBar.setCancelable(false);
                 progressBar.show();
             }
             new CustomVolleyRequest.Builder()
                     .with(this)
                     .setUrl(URLNEW + GetPostReturnPriceUpdatePhp)
                     .setTag(GetPostReturnPriceUpdateTag)
                     .setKeys(GetPostReturnPriceUpdateKeys)
                     .setValues(new String[]{LoginSharedPref.getRouteId(), customer_id, StartEndDayProcessSharedPref.getUdpId(), LoginSharedPref.getUsrId(), "",LoginSharedPref.getRotCompanyCode(), getPriceChangeApprovalJson(),cseID})
                     .setListener(this)
                     .setLogfile(true)
                     .start();
         } else {
             showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                     getResources().getString(R.string.ok), "", PostPriceUpdateTag);
         }
     }


     private String getPriceChangeApprovalJson() {
         //{ItemId , HigherUOM, HigherQty , stdHprice, chngdHprice ,LowerUOM, LowerQty ,stdLprice,chngdLprice,ReasonId}
        //(ItemId,HigherUOM,HigherQty,stdHprice,chngdHprice,LowerUOM,LowerQty,stdLpricechngdLprice,ReasonId)
         // ArrayList<SpinnerDataModelUOM> data = PriceChangeTempTableAdapter.getPriceChangeDataForApproval();
         String hLimit = "", lLimit = "";
         JSONObject obj;
         JSONArray jsonArray1 = new JSONArray();
         ArrayList<ReturnArrayList> list = new ArrayList<>();
         list = TempReturnListTableAdapter.selectReturnDetails();
         for (int i = 0; i < list.size(); i++) {

             if (Double.parseDouble(list.get(i).getCaseQty()) > 0 || Double.parseDouble(list.get(i).getPieceQty()) > 0) {
                 obj = new JSONObject();
                 try {
                     hLimit = RouteItemsTableAdapter.getPrdHigherPercent(list.get(i).getItemId());
                     lLimit = RouteItemsTableAdapter.getPrdLowerPercent(list.get(i).getItemId());

                     if (ReturnPriceChangeTempTableAdapter.IsItemExistsInDbpricechange(list.get(i).getItemId()) > 0) {
                         String changedHigherprice, changedLowerPrice = "";
                         String stdHprice = ReturnPriceChangeTempTableAdapter.getSellingPrice(list.get(i).getItemId(), list.get(i).getH_uom_id());
                         String chngdHprice = ReturnPriceChangeTempTableAdapter.getNewPrice(list.get(i).getItemId(), list.get(i).getH_uom_id());
                         String stdLprice = ReturnPriceChangeTempTableAdapter.getSellingPrice(list.get(i).getItemId(), list.get(i).getL_uom_id());
                         String chngdLprice = ReturnPriceChangeTempTableAdapter.getNewPrice(list.get(i).getItemId(), list.get(i).getL_uom_id());
                         if (stdHprice.equals(chngdHprice) || Double.parseDouble(list.get(i).getCaseQty()) <= 0) {
                             changedHigherprice = "";
                         } else {
                             changedHigherprice = chngdHprice;
                         }
                         if (stdLprice.equals(chngdLprice) || Double.parseDouble(list.get(i).getPieceQty()) <= 0) {
                             changedLowerPrice = "";
                         } else {
                             changedLowerPrice = chngdLprice;
                         }
                         obj.put("ItemId", list.get(i).getItemId());
                         obj.put("HigherUOM", list.get(i).getH_uom_id());
                         obj.put("HigherQty", list.get(i).getCaseQty());
                         obj.put("stdHprice", stdHprice);
                         obj.put("chngdHprice", changedHigherprice);
                         obj.put("LowerUOM", list.get(i).getL_uom_id());
                         obj.put("LowerQty", list.get(i).getPieceQty());
                         obj.put("stdLprice", stdLprice);
                         obj.put("chngdLprice", changedLowerPrice);
                         obj.put("ReasonId", "");
                         obj.put("Flag", "Y");
                         obj.put("HigherLimitPercent", hLimit);
                         obj.put("LowerLimtPercent", lLimit);
                     } else {
                         obj.put("ItemId", list.get(i).getItemId());
                         obj.put("HigherUOM", list.get(i).getH_uom_id());
                         obj.put("HigherQty", list.get(i).getCaseQty());
                         obj.put("stdHprice", list.get(i).getCasePrice());
                         obj.put("chngdHprice", "");
                         obj.put("LowerUOM", list.get(i).getL_uom_id());
                         obj.put("LowerQty", list.get(i).getPieceQty());
                         obj.put("stdLprice", list.get(i).getPiecePrice());
                         obj.put("chngdLprice", "");
                         obj.put("ReasonId", "");
                         obj.put("Flag", "N");
                         obj.put("HigherLimitPercent", hLimit);
                         obj.put("LowerLimtPercent", lLimit);
                     }


                 } catch (JSONException e) {
                     e.printStackTrace();
                 }
                 jsonArray1.put(obj);
             }
         }

         return String.valueOf(jsonArray1);
//
     }
     private void resetHUomPriceColorsAndTexts() {
         tvHuomPrice.setTextColor(this.getResources().getColor(R.color.grey_three));
         tvHuom.setTextColor(this.getResources().getColor(R.color.grey_three));

         tvHuom.setText(higherUomList.get(higherUomSpinner.getSelectedItemPosition()).getName());
         tvHuomPrice.setText(higherUomList.get(higherUomSpinner.getSelectedItemPosition()).getReturnPrice());
     }

     private void resetLUomPriceColorsAndTexts() {
         tvLuomPrice.setTextColor(this.getResources().getColor(R.color.grey_three));
         tvLuom.setTextColor(this.getResources().getColor(R.color.grey_three));

         if(lowerUomList.size()>0) {
             tvLuom.setText(lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getName());
             tvLuomPrice.setText(lowerUomList.get(lowerUomSpinner.getSelectedItemPosition()).getReturnPrice());
         }
    }
 }