package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice;


import androidx.cardview.widget.CardView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.Manifest;
import android.annotation.TargetApi;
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
import android.text.TextWatcher;
import android.util.Base64;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupMenu;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.karumi.dexter.Dexter;
import com.karumi.dexter.MultiplePermissionsReport;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.multi.MultiplePermissionsListener;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.ApprovalStatusList;
import com.product.sfa.customer.customeroperation.salesjob.BadReturnHomeDynamic.BadReturnHomeDynamicActivity;
import com.product.sfa.customer.customeroperation.salesjob.GoodReturnHomeDynamic.GoodReturnHomeDynamicActivity;
import com.product.sfa.customer.customeroperation.salesjob.ReturnItemFilter.ReturnItemFilterActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.BatchArrayListInvoice;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.dynamic.NewSalesJobDynamicActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.ReturnSelectBatch.ResReturnApprovalListener;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.ReturnSelectBatch.ResReturnSelectBatchActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.ReturnSelectBatch.RestrictedReturnApprovalFragment;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.invoicelisting.RestrictedReturnInvoiceListingActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.restrictedbatch.RestrictedReturnBatchActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.restrictedserial.RestrictedReturnSerialActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.returnpromotionbatch.ReturnPromotionBatchActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesitemlist.BatchErrorSalesFragment;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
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

import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.BadStockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BuyBackReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BuyBackTempReturnBatchSerialTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FOCTempBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LocationTableAdapter;
import com.product.sfa.utils.sqlite.adapter.RRTempInvoiceBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnBatchDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempBuyBackReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempOpenReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempRestrictedReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempRestrictedReturnTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempReturnDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RestrictedReturnBatchDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReturnItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SalesPromoAssignItemsTableAdapter;

import com.product.sfa.utils.sqlite.model.LocationDBModel;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;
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
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayInputStream;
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
import static com.product.sfa.utils.volley.Constants.GetPlanogramDetailsTag;
import static com.product.sfa.utils.volley.Constants.GetResReturnApprovalBatchStatusPHP;
import static com.product.sfa.utils.volley.Constants.GetResReturnApprovalBatchStatusTag;
import static com.product.sfa.utils.volley.Constants.GetReturnApprovalBatchStatusPHP;
import static com.product.sfa.utils.volley.Constants.GetReturnApprovalBatchStatusTag;
import static com.product.sfa.utils.volley.Constants.PostResReturnRequestBatchitemeditApprovalTag;
import static com.product.sfa.utils.volley.Constants.PostReturnRequestApprovalTag;

//Restricted return

public class ReturnActivity extends AppCompact implements ReturnListener, CustomAlertDialogOld.OnAlertButtonClickListeners, NewPreviousReturnListener, GoogleApiClient.ConnectionCallbacks,
        GoogleApiClient.OnConnectionFailedListener,  CustomVolleyRequest.OnCustomVolleyRequestCallBack, ResReturnApprovalListener {

    private static ReturnActivity Activity;
    public ProgressBar progressBar;
    public CustomTextWatcher textWatcher;
    SalesHeaderDataModel salesHeaderDataModel = new SalesHeaderDataModel();
    ImageView csPlusIv, csMinusIv, pcPlusIv, pcMinusIV,batchPlusIv,batchMinusIv;;
    SpinnerAdapter itemAdapter, deliveryNoteAdapter, reasonAdapter;
    Context mContext;
    String subtotalnew="0.00",vatnew="0.00",totalamtnew="0.00";
    CardView cvSelectItem, cvDelNote,cvBatch;
    String pKey = "0", flag = "0",spec = "",weighingItem ="", inv_date,delNoteId, delNoteName,payment_type,retType,batchCode="",batchDate="",batchUom="",batchUomId="0",slbSalId="0",salId="0",invDate ="",batchElgQty = "0";
    ImageView ivBack, ivBarcode,ivAddReceipt,ivmenu;
    TextView tvRet_batch_uom_id,tvElg_batch_uom_id,tvElg_H_uom_id, tvElg_L_uom_id, tvRet_H_uom_id, tvRet_L_uom_id, tvRet_H_uom_price, tvRet_L_uom_price,tvTotalElgQty;
    TextView tvElg_batch_uom,tvElg_H_uom, tvElg_L_uom,tvRetBatchUom, tvRet_H_uom, tvRet_L_uom, tvPrm_Id, tvDisc, tvItemName, tvActivityTitle, tvBatchElgQty,tvCsElgQty, tvPcElgQty, tvTotalAmt, tvSubTotal, tvVat, tvHeaderTotalAmount, tvSubTotalAmt, tvVatAmt;
    Button btnAddItem, btnProceed,btnAddBatch,btnAddSerial;
    TextView tvSelectItem, tvDelNo, tvReturnReason, tvDelNoteName,tvSelectBatch,tvTotalAmountLabel,tvTotalAmountDivider,tvBaseUom;
    EditText etCsRtnQty, etPcRtnQty,etBatchQtyReturn;
    LinearLayout liViewAllItems,llAddReceipt,libatchReturn,liTotalElgQty;
    String PageName = "";
    String customer_id, transaction_id;
    private ArrayList<BatchArrayListInvoice> batchList2 = new ArrayList<>();

    String item_name = "",item_code = "", item_id = "0", Oty_id, oty_name;
    BroadcastReceiver broadcast_reciever, broadcast_reciever_retpromo,broadcast_receiver_invoice_data,broadcast_reciever_retBatch,broadcast_reciever_addreturnbatch;
    RelativeLayout rl_title,rlNobatchElg,rlBatchElgLayout,rlLowerSection;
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
    String[] itemName = {"Shirt", "Shirt", "Shirt"};
    String[] orderType = {"G", "B", "B"};
    String[] invoiceNo = {"123456123456", "123456123456", "123456123456"};
    String[] reason = {"ECS", "EXP", "EXP"};
    String[] caseQty = {"1", "1", "1"};
    String[] pieceQty = {"1", "1", "1"};
    String[] amount = {"120.00", "120.00", "120.00"};
    private Spinner itemSpinner, deliveryNoteSpinner, reasonSpinner;
    //private ArrayList<ReworkArrayList> item_list = new ArrayList<>();
    private ArrayList<SalesDetailDataModel> sales_details = new ArrayList<>();
    private ArrayList<ReturnPromoDetailDataModel> return_promo_details = new ArrayList<>();
    private ArrayList<ReturnArrayList> itemList = new ArrayList<>();
    private ArrayList<ReturnArrayList> itemListBuyBack = new ArrayList<>();
    private ArrayList<BatchArrayListInvoice> vanStockBatchList = new ArrayList<>();
    private ArrayList<ReturnArrayList> vanStockBatchList1 = new ArrayList<>();
    private RecyclerView rvItems;
    private ArrayList<SpinnerDataModel> itemListSp, deliveryNoteList, reasonList, orderList;
    private FusedLocationProviderClient client;
    private LogFile logFile;
    private RestrictedReturnAdapter returnAdapter;

    String stvSubTotalAmt,stvVatAmt,stvHeaderTotalAmount;

    String currentPhotoPath = "";
    private final int GALLERY = 1;
    private final int CAMERA = 2;
    private Boolean isImageSet;
    Bitmap chequeImageBitmap;
    int position;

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
        this.unregisterReceiver(broadcast_receiver_invoice_data);
        this.unregisterReceiver(broadcast_reciever_retpromo);
        this.unregisterReceiver(broadcast_reciever_retBatch);
        this.unregisterReceiver(broadcast_reciever_addreturnbatch);
    }

    @Override
    public void onBackPressed() {
        if (liViewAllItems.getVisibility() == View.VISIBLE) {
            //finish();
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.do_u_want_to_exit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back");
        } else {
            rlhide.setVisibility(View.VISIBLE);
            liViewAllItems.setVisibility(View.VISIBLE);
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        try{
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {

                this.registerReceiver(broadcast_reciever, new IntentFilter("rework"),Context.RECEIVER_NOT_EXPORTED);
                this.registerReceiver(broadcast_reciever, new IntentFilter("rework_del_note"),Context.RECEIVER_NOT_EXPORTED);
                this.registerReceiver(broadcast_reciever_retpromo, new IntentFilter("ret"),Context.RECEIVER_NOT_EXPORTED);
                this.registerReceiver(broadcast_receiver_invoice_data, new IntentFilter("invoice_level_data"),Context.RECEIVER_NOT_EXPORTED);
                this.registerReceiver(broadcast_reciever_retBatch, new IntentFilter("return_batch"),Context.RECEIVER_NOT_EXPORTED);
                this.registerReceiver(broadcast_reciever_addreturnbatch, new IntentFilter("add_return_batch"),Context.RECEIVER_NOT_EXPORTED);
            } else {
                this.registerReceiver(broadcast_reciever, new IntentFilter("rework"));
                this.registerReceiver(broadcast_reciever, new IntentFilter("rework_del_note"));
                this.registerReceiver(broadcast_reciever_retpromo, new IntentFilter("ret"));
                this.registerReceiver(broadcast_receiver_invoice_data, new IntentFilter("invoice_level_data"));
                this.registerReceiver(broadcast_reciever_retBatch, new IntentFilter("return_batch"));
                this.registerReceiver(broadcast_reciever_addreturnbatch, new IntentFilter("add_return_batch"));
            }


            getItemdata();
        } catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
        }

    }


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            //CustomerOrderTypeTableAdapter.init(this);
            ReasonTableAdapter.init(this);
            LocationTableAdapter.init(this);
            SalesTransactionHeaderTableAdapter.init(this);
            SalesTransactionDetailTableAdapter.init(this);
            InvoiceDetailTableAdapter.init(this);
            CustomerItemsTableAdapter.init(this);
            ReturnItemsTableAdapter.init(this);
            CustomerTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            SalesPromoAssignItemsTableAdapter.init(this);
            TempReturnDetailTableAdapter.init(this);
            InvoiceHeaderTableAdapter.init(this);
            ItemsUOMTableAdapter.init(this);
            RestrictedReturnBatchDataTableAdapter.init(this);
            TempRestrictedReturnBatchTableAdapter.init(this);
            TempBuyBackReturnBatchTableAdapter.init(this);
            BuyBackReturnBatchTableAdapter.init(this);
            TempRestrictedReturnTableAdapter.init(this);
            RRTempInvoiceBatchTableAdapter.init(this);
            BuyBackTempReturnBatchSerialTableAdapter.init(this);
            ReturnBatchDataTableAdapter.init(this);
            CustomerVisitStatusTableAdapter.init(this);
            TempReturnDetailTableAdapter.deletetrxndetail();
            BuyBackTempReturnBatchSerialTableAdapter.deletetrxndetail();
            super.onCreate(savedInstanceState);
            //setContentView(R.layout.activity_return);


            setContentView(R.layout.activity_return1);

            cast();

            getIntentValues();
            initCustomerRecyclerView();

            if (String.valueOf(PageName).equals("GR")) {
                pKey = SalesTransactionHeaderTableAdapter.getSingleGRReturnId(transaction_id);
            } else {
                pKey = SalesTransactionHeaderTableAdapter.getSingleBRReturnId(transaction_id);
            }

            if (Integer.parseInt(pKey) > 0) {
                getItemdataNew();
            }

            listeners();
            initValuesToViews();
            //setSpinnerItem();
            //setSpinnerDeliveryNote();
            setSpinnerReasonCode();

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

//        if((LoginSharedPref.getRotRestrictedReturnApproval().contains("GR") && PageName.equals("GR"))
//                || (LoginSharedPref.getRotRestrictedReturnApproval().contains("BR") && PageName.equals("BR"))) {
//            btnProceed.setText(getResources().getString(R.string.send_for_approval));
//        }
//        else
//        {
//            btnProceed.setText(getResources().getString(R.string.proceed));
//        }
            String returnApproval = "";
            String bApprovalString = "";

            boolean hasRestrictedReturn = (LoginSharedPref.getRotRestrictedReturnApproval().contains("GR") && PageName.equals("GR")) ||
                    (LoginSharedPref.getRotRestrictedReturnApproval().contains("BR") && PageName.equals("BR"));

            boolean hasBatchEdit = (LoginSharedPref.getRotEnablebatchitemeditApproval().contains("GR") && PageName.equals("GR")) ||
                    (LoginSharedPref.getRotEnablebatchitemeditApproval().contains("BR") && PageName.equals("BR"));

            if (hasRestrictedReturn) {
                returnApproval = "R";
            }
            if (hasBatchEdit) {
                bApprovalString = "B";
            }
            int manualCount = TempRestrictedReturnBatchTableAdapter.IsManualaBtchExists(PageName,"M");

            if(returnApproval.equals("R") || (bApprovalString.equals("B") && manualCount >0)){
                btnProceed.setText(getResources().getString(R.string.send_for_approval));
            }
            else
            {
                btnProceed.setText(getResources().getString(R.string.proceed));
            }
        } catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
        }


    }
    private double safeParseDouble(String value) {
        if (value != null && !value.trim().isEmpty()) {
            try {
                return Double.parseDouble(value.trim());
            } catch (NumberFormatException e) {
                e.printStackTrace();
                return 0.0;
            }
        } else {
            return 0.0;
        }
    }
    private String[] getQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0","0","0"};
        if (Integer.parseInt(totalQty) != 0) {
            int total = Integer.parseInt(totalQty);
            for (int i = 0; i < uomList.size(); i++) {
                if (total / Integer.parseInt(uomList.get(i).getUpc()) != 0) {
                    returnArray[0] = uomList.get(i).getUomID();
                    returnArray[3] = uomList.get(i).getUomName();
                    returnArray[4] = uomList.get(i).getUpc();
                    returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
                    returnArray[2] = String.valueOf(total % Integer.parseInt(uomList.get(i).getUpc()));
                    break;
                } else {
                    if (total == 0) {
//                        returnArray[0] = uomList.get(i).getUomID();
//                        returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
//                        returnArray[2] = "0";
                        // break;
                    }
                }
            }
        }

        return returnArray;
    }

    private String[] getLQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0","0","0"};
        if (Integer.parseInt(totalQty) != 0) {
            int total = Integer.parseInt(totalQty);
            for (int i = 0; i < uomList.size(); i++) {
                if (total % Integer.parseInt(uomList.get(i).getUpc()) == 0 ) {
                    returnArray[0] = uomList.get(i).getUomID();
                    returnArray[3] = uomList.get(i).getUomName();
                    returnArray[4] = uomList.get(i).getUpc();
                    returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
                    returnArray[2] = String.valueOf(total % Integer.parseInt(uomList.get(i).getUpc()));
                    break;
                } else {
                    if (total == 0) {
//                        returnArray[0] = uomList.get(i).getUomID();
//                        returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
//                        returnArray[2] = "0";
                        // break;
                    }
                }
            }
        }

        return returnArray;
    }

    private String[] getQtyDistributionDb(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0","0","0"};
        if (Double.parseDouble(totalQty) != 0) {
            double total = Double.parseDouble(totalQty);
            for (int i = 0; i < uomList.size(); i++) {
                if (total / Double.parseDouble(uomList.get(i).getUpc()) != 0) {
                    returnArray[0] = uomList.get(i).getUomID();
                    returnArray[3] = uomList.get(i).getUomName();
                    returnArray[4] = uomList.get(i).getUpc();
                    returnArray[1] = String.valueOf(total / Double.parseDouble(uomList.get(i).getUpc()));
                    returnArray[2] = String.valueOf(total % Double.parseDouble(uomList.get(i).getUpc()));
                    break;
                } else {
                    if (total == 0) {
//                        returnArray[0] = uomList.get(i).getUomID();
//                        returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
//                        returnArray[2] = "0";
                        // break;
                    }
                }
            }
        }

        return returnArray;
    }

    private String[] getLQtyDistributionDb(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0","0","0"};
        if (Double.parseDouble(totalQty) != 0) {
            double total = Double.parseDouble(totalQty);
            for (int i = 0; i < uomList.size(); i++) {
                if (total % Double.parseDouble(uomList.get(i).getUpc()) == 0 ) {
                    returnArray[0] = uomList.get(i).getUomID();
                    returnArray[3] = uomList.get(i).getUomName();
                    returnArray[4] = uomList.get(i).getUpc();
                    returnArray[1] = String.valueOf(total / Double.parseDouble(uomList.get(i).getUpc()));
                    returnArray[2] = String.valueOf(total % Double.parseDouble(uomList.get(i).getUpc()));
                    break;
                } else {
                    if (total == 0) {
//                        returnArray[0] = uomList.get(i).getUomID();
//                        returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
//                        returnArray[2] = "0";
                        // break;
                    }
                }
            }
        }

        return returnArray;
    }


    private void getItemdataNew() {
        Log.d("pkey", pKey);
        ArrayList<SalesDetailDataModel> list = new ArrayList<>();
        String PageNameNew = "";
        if (PageName.equals("GR")) {
            PageNameNew = "'GR','BBFGR'";
        } else {
            PageNameNew = "'BR','BBFBR'";
        }
        itemList.clear();
        list = SalesTransactionDetailTableAdapter.getResDetailsReturn(pKey, PageNameNew);
        for (int i = 0; i < list.size(); i++) {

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
            Log.d("case", list.get(i).getH_uom_qty());
            model.setPieceQty(list.get(i).getL_uom_qty());
            model.setInvoiceNo(list.get(i).getRet_Invoice_No());
            model.setRsn_id(list.get(i).getRsn_id());
            //model.setMode(list.get(i).getMode());
            model.setMode("Offline");
            model.setCasePrice(list.get(i).getH_uom_price());
            model.setPiecePrice(list.get(i).getL_uom_price());
            model.setDisc(list.get(i).getDisc());
            // model.setH_uom_name(list.get(i).getH_uom_name());
            // model.setL_uom_name(list.get(i).getL_uom_name());

            model.setH_uom_name(ItemsUOMTableAdapter.getSingleUomName(list.get(i).getH_uom_id()));
            model.setL_uom_name(ItemsUOMTableAdapter.getSingleUomName(list.get(i).getL_uom_id()));
            if (list.get(i).getH_uom_id() == null || list.get(i).getH_uom_id().equals("null")) {
                model.setH_uom_id("0");
            }else {
                model.setH_uom_id(list.get(i).getH_uom_id());
            }
            if (list.get(i).getL_uom_id() == null || list.get(i).getL_uom_id().equals("null")) {
                model.setL_uom_id("0");
            }else {
                model.setL_uom_id(list.get(i).getL_uom_id());
            }
//            model.setH_uom_id(list.get(i).getH_uom_id());
//            model.setL_uom_id(list.get(i).getL_uom_id());
            model.setH_uom_upc(list.get(i).getH_uom_upc());
            model.setL_uom_upc(list.get(i).getL_uom_upc());
            model.setPrn_trn_id(list.get(i).getPrm_trn_id());
            model.setPrm_id(list.get(i).getPrm_id());
            model.setSpec(list.get(i).getSpec());
            model.setWeighing_item(list.get(i).getWeighing_item());
            model.setItem_img(list.get(i).getItem_img());
            model.setTransTypenew(list.get(i).getTransTypenew());
            model.setTransactionType(list.get(i).getTransactionType());
            model.setEcaseInvqty(list.get(i).getEcaseInvqty());
            model.setEpieceInvqty(list.get(i).getEpieceInvqty());
            model.setElgInvHuom(list.get(i).getElgInvHuom());
            model.setElgInvLUom(list.get(i).getElgInvLUom());
            if (list.get(i).getElgretcaseQty() == null || list.get(i).getElgretcaseQty().equals("null")) {
                model.setEcaseqty("0");
                model.setElgHUom("0");
            }else {
                model.setEcaseqty(list.get(i).getElgretcaseQty());
                model.setElgHUom(list.get(i).getElgHUom());
            }
            if (list.get(i).getElgretpieceQty() == null || list.get(i).getElgretpieceQty().equals("null")) {
                model.setEpieceqty("0");
                model.setElgLUom("0");
            }else {
                model.setEpieceqty(list.get(i).getElgretpieceQty());
                model.setElgLUom(list.get(i).getElgLUom());
            }
            model.setDiscount(list.get(i).getDiscount());
            model.setTotalQty(list.get(i).getTotalpcs());
            model.setSal_id(list.get(i).getSal_id());
            model.setApprovalStatus(list.get(i).getApprovalStatus());
            model.setApprovalReasonId(list.get(i).getApprovalReasonId());
            model.setInvoice_item(list.get(i).getInvoice_item());
            //Double subTotal = Double.parseDouble(list.get(i).getCaseQty()) * Double.parseDouble(list.get(i).getCasePrice()) +
            //        Double.parseDouble(list.get(i).getPieceQty()) * Double.parseDouble(list.get(i).getPiecePrice());
            //String SubTot = String.format("%.2f", subTotal);
            Double subTotal = (Double.parseDouble(list.get(i).getH_uom_qty()) * Double.parseDouble(list.get(i).getH_uom_price()) +
                    Double.parseDouble(list.get(i).getL_uom_qty()) * Double.parseDouble(list.get(i).getL_uom_price()))
                    - Double.parseDouble(list.get(i).getDiscount());
            String SubTot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);
            model.setAmount(SubTot);
            String enabled = CustomerTableAdapter.getVatEnabled(customer_id);
            if (enabled.equals("Y")) {
                model.setIsVatEnabled("Y");
            } else {
                model.setIsVatEnabled("N");
            }
            model.setConfirmFlag(list.get(i).getConfirmFlag());
            model.setConfirmFlagN(list.get(i).getConfirmFlagN());
            //model.setVatPercentage(CustomerItemsTableAdapter.getSingleVatPercent(customer_id, list.get(i).getCld_itm_id()));
            model.setVatPercentage(RouteItemsTableAdapter.getvatpercentage(customer_id, list.get(i).getCld_itm_id()));
            itemList.add(model);

        }
        TempRestrictedReturnTableAdapter.insertBuyReturnDetail(itemList,PageName);

        returnAdapter.notifyDataSetChanged();
        priceCalculation(1);

    }

    private void getItemdata() {
        ArrayList<ReturnArrayList> list = new ArrayList<>();
        itemList.clear();
        ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
        list = TempRestrictedReturnTableAdapter.getSalesDetailsReturnNew();
        for (int i = 0; i < list.size(); i++) {
            String HUomId,LUomId;
            ReturnArrayList model = new ReturnArrayList();
            //model.setItm_name(CustomerItemsTableAdapter.getSingleItemName(customer_id, list.get(i).getCld_itm_id()));
            model.setTransType(list.get(i).getTransactionType());
            if (languageManager.getLang().equals("en")) {
                model.setItemName(RouteItemsTableAdapter.getSingleItemName(list.get(i).getItemId()));
                model.setReason(ReasonTableAdapter.getSingleReasonName(list.get(i).getRsn_id()));
            } else {
                model.setArabicName(RouteItemsTableAdapter.getSingleArabicItemName(list.get(i).getItemId()));
                model.setReason(ReasonTableAdapter.getSingleArabicReasonName(list.get(i).getRsn_id()));
            }
            model.setConfirmFlag(list.get(i).getConfirmFlag());
            model.setConfirmFlagN(list.get(i).getConfirmFlagN());
            model.setCaseQty(list.get(i).getCaseQty());
            model.setPieceQty(list.get(i).getPieceQty());
            model.setH_uom_name(ItemsUOMTableAdapter.getSingleUomName(list.get(i).getH_uom_id()));
            model.setL_uom_name(ItemsUOMTableAdapter.getSingleUomName(list.get(i).getL_uom_id()));
            model.setH_uom_id(list.get(i).getH_uom_id());
            model.setL_uom_id(list.get(i).getL_uom_id());
            Double subTotal = (Double.parseDouble(list.get(i).getCaseQty()) * Double.parseDouble(list.get(i).getCasePrice()) +
                    Double.parseDouble(list.get(i).getPieceQty()) * Double.parseDouble(list.get(i).getPiecePrice()))
                    - Double.parseDouble(list.get(i).getDiscount());
            String SubTot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);
            model.setAmount(SubTot);
            int Huomupc = Integer.parseInt(ReturnItemsTableAdapter.getHUomUPC(list.get(i).getInvoiceNo(), list.get(i).getItemId()));
            int Luomupc = Integer.parseInt(ReturnItemsTableAdapter.getLUomUPC(list.get(i).getInvoiceNo(), list.get(i).getItemId()));
            model.setH_uom_upc(String.valueOf(Huomupc));
            model.setL_uom_upc(String.valueOf(Luomupc));
            model.setCasePrice(list.get(i).getCasePrice());
            model.setPiecePrice(list.get(i).getPiecePrice());
//            }
            model.setTotalQty(list.get(i).getTotalQty());
            model.setItemId(list.get(i).getItemId());
            model.setInvoiceNo(list.get(i).getInvoiceNo());
            model.setSal_id(list.get(i).getSal_id());
            //model.setMode(list.get(i).getMode());
            model.setMode("Offline");
//            model.setCasePrice(list.get(i).getCasePrice());
//            model.setPiecePrice(list.get(i).getPiecePrice());
            model.setPrn_trn_id(list.get(i).getPrn_trn_id());
            model.setPrm_id(list.get(i).getPrm_id());
            model.setSpec(list.get(i).getSpec());
            model.setWeighing_item(list.get(i).getWeighing_item());
            model.setItem_img(list.get(i).getItem_img());
            model.setEcaseqty(list.get(i).getEcaseqty());
            model.setEpieceqty(list.get(i).getEpieceqty());
            model.setElgHUom(list.get(i).getElgHUom());
            model.setElgLUom(list.get(i).getElgLUom());
            model.setRsn_id(list.get(i).getRsn_id());
            model.setTransactionType(list.get(i).getTransactionType());
            model.setTransTypenew(list.get(i).getTransTypenew());
            model.setDiscount(list.get(i).getDiscount());
            model.setDisc(list.get(i).getDisc());
            String enabled = CustomerTableAdapter.getVatEnabled(customer_id);
            if (enabled.equals("Y")) {
                model.setIsVatEnabled("Y");
            } else {
                model.setIsVatEnabled("N");
            }
            model.setOrdId(list.get(i).getInvoiceNo());
            model.setApprovalStatus(list.get(i).getApprovalStatus());
            model.setApprovalReasonId(list.get(i).getApprovalReasonId());
            model.setInvoice_item(list.get(i).getInvoice_item());
            model.setEcaseInvqty(list.get(i).getEcaseInvqty());
            model.setEpieceInvqty(list.get(i).getEpieceInvqty());
            model.setElgInvHuom(list.get(i).getElgInvHuom());
            model.setElgInvLUom(list.get(i).getElgInvLUom());
            model.setVatPercentage(RouteItemsTableAdapter.getvatpercentage(customer_id, list.get(i).getItemId()));
            itemList.add(model);

        }

        returnAdapter.notifyDataSetChanged();
        priceCalculation(1);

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
        outState.putString("retType", retType);
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            payment_type = getIntent().getStringExtra("payment_type");
            PageName = getIntent().getStringExtra("PageName");
            retType = getIntent().getStringExtra("retType");
        } else {
            throw new RuntimeException("No Page Name has been send via intent");
        }

    }

    private void cast() {

        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        ivmenu = albView.findViewById(R.id.iv_menu);
        ivmenu.setVisibility(View.VISIBLE);
        ivAddReceipt = findViewById(R.id.iv_add_receipt_ar_collection);
        llAddReceipt=findViewById(R.id.li_add_receipt);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        ivBarcode = findViewById(R.id.iv_barcode_return);
        tvBatchElgQty = findViewById(R.id.tv_batch_elgqty_value_return);
        tvCsElgQty = findViewById(R.id.tv_cs_elgqty_value_return);
        tvPcElgQty = findViewById(R.id.tv_pc_elgqty_value_return);
        tvSubTotalAmt = findViewById(R.id.tv_sub_total_val_return);
        rlhide = findViewById(R.id.rl_layout_hide);
        tvVatAmt = findViewById(R.id.tv_vat_val_return);
        tvPrm_Id = findViewById(R.id.tv_prm_id);
        tvHeaderTotalAmount = findViewById(R.id.tv_total_val_return_detail);
        etCsRtnQty = findViewById(R.id.et_cs_rtnqty_value_return);
        etPcRtnQty = findViewById(R.id.et_pc_rtnqty_value_return);
        tvDisc = findViewById(R.id.tv_disc);
        btnAddItem = findViewById(R.id.btn_add_item_return);
        btnAddBatch = findViewById(R.id.btn_add_item_batch_return);
        btnAddSerial = findViewById(R.id.btn_add_item_serial_return);
        btnProceed = findViewById(R.id.btn_proceed_return);
        liViewAllItems = (LinearLayout) findViewById(R.id.li_expanded_return);
        cvSelectItem = findViewById(R.id.cv_spinner1);
        cvDelNote = findViewById(R.id.cv_del_note_return);
        cvBatch = findViewById(R.id.cv_batch);
        tvSelectItem = findViewById(R.id.sp_select_item_return);
        tvReturnReason = findViewById(R.id.tv_return_reason_return);
        tvDelNo = findViewById(R.id.tv_del_no_return);
//        deliveryNoteSpinner = findViewById(R.id.sp_delivery_note_return);
        reasonSpinner = findViewById(R.id.sp_reason_code_return);
        rl_title = albView.findViewById(R.id.rl_title);
        itemListSp = new ArrayList<>();
        deliveryNoteList = new ArrayList<>();
        reasonList = new ArrayList<>();
        tvItemName = findViewById(R.id.sp_select_item_return);
        tvDelNoteName = findViewById(R.id.tv_del_note_name_return);
        tvSelectBatch = findViewById(R.id.sp_select_batch_return);
        tvTotalAmt = findViewById(R.id.tv_total_return);
        tvTotalAmountLabel = findViewById(R.id.tv_label_total_return);
        tvTotalAmountDivider = findViewById(R.id.tv_label_ttl_return);
        rlNobatchElg = findViewById(R.id.rl_elg_qty_return);
        libatchReturn = findViewById(R.id.lin_batch_qty);
        rlLowerSection = findViewById(R.id.ll_return_qty2);
        liTotalElgQty = findViewById(R.id.li_elg_total_return);
        tvBaseUom = findViewById(R.id.tv_elg_uom_elg_name);
        tvTotalElgQty = findViewById(R.id.tv_elg_qty_uomId);
        progressBar = new ProgressBar(this);
        languageManager = new LanguageManager(this);
        if (logFile == null)
            logFile = new LogFile(this);
        tvElg_batch_uom = findViewById(R.id.tv_batch_uom_elg_name);
        tvElg_H_uom = findViewById(R.id.tv_H_uom_elg_name);
        tvElg_L_uom = findViewById(R.id.tv_L_uom_elg_name);
        tvRet_batch_uom_id = findViewById(R.id.tv_H_uom_ret_qty_uom_id_batch);
        tvElg_batch_uom_id = findViewById(R.id.tv_batch_uom_elg_qty_uomId);
        tvElg_H_uom_id = findViewById(R.id.tv_H_uom_elg_qty_uomId);
        tvElg_L_uom_id = findViewById(R.id.tv_L_uom_elg_qty_uom_id);
        tvRet_H_uom_id = findViewById(R.id.tv_H_uom_ret_qty_uom_id);
        tvRet_L_uom_id = findViewById(R.id.tv_L_uom_ret_qty_uom_id);
        tvRet_H_uom = findViewById(R.id.tv_H_uom_ret_name);
        tvRet_L_uom = findViewById(R.id.tv_L_uom_ret_name);
        tvRet_H_uom_price = findViewById(R.id.tv_H_uom_elg_price);
        tvRet_L_uom_price = findViewById(R.id.tv_L_uom_elg_qty_uom_price);
        tvRetBatchUom = findViewById(R.id.tv_H_uom_ret_name_batch);



        etCsReturn = findViewById(R.id.et_cs_rtnqty_value_return);
        etDzReturn = findViewById(R.id.et_pc_rtnqty_value_return);

        csPlusIv = findViewById(R.id.iv_plus_case_return_activity);
        csMinusIv = findViewById(R.id.iv_minus_case_return_activity);
        pcPlusIv = findViewById(R.id.iv_plus2_case_return_activity);
        pcMinusIV = findViewById(R.id.iv_minus2_case_return_activity);

        etBatchQtyReturn = findViewById(R.id.et_cs_rtnqty_value_batch_return);
        batchPlusIv = findViewById(R.id.iv_plus_case_return_batch_activity);
        batchMinusIv = findViewById(R.id.iv_minus_case_return_batch_activity);
        rlBatchElgLayout = findViewById(R.id.rl_batch_elg_qty_return);
        rlLowerSection = findViewById(R.id.ll_return_qty2);

        tvPc = findViewById(R.id.tv_pc_return_activity);

        new DismissKeyboard(this, findViewById(R.id.rl_return_activity));
        cvBatch.setVisibility(View.GONE);

    }

    private void initValuesToViews() {
        if (String.valueOf(PageName).equals("GR")) {
            tvActivityTitle.setText(getText(R.string.good_return));
            String value = (LoginSharedPref.getGrImage());
//            String[] GrStatus = value.split("\\s*,\\s*");
            if (value.contains("RS")) {
                llAddReceipt.setVisibility(View.VISIBLE);
            } else {
                llAddReceipt.setVisibility(View.GONE);
            }
        } else {
            tvActivityTitle.setText(R.string.Bad_Return);
            if (LoginSharedPref.getRot_RestrictedRtnImg().equals("Y")) {
                llAddReceipt.setVisibility(View.VISIBLE);
            } else if (LoginSharedPref.getRot_RestrictedRtnImg().equals("N")) {
                llAddReceipt.setVisibility(View.GONE);
            }
        }
        etCsRtnQty.setEnabled(false);
        etPcRtnQty.setEnabled(false);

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

        reasonList.clear();
        ArrayList<SpinnerDataModel> list = ReasonTableAdapter.getAllReasonNew(languageManager.getLang(),PageName);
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

        reasonAdapter = new SpinnerAdapter(ReturnActivity.this, reasonList);
        reasonSpinner.setAdapter(reasonAdapter);
    }

    private void initCustomerRecyclerView() {

        rvItems = findViewById(R.id.rv_items_return);
        setCustomerLayoutManager();
        returnAdapter = new RestrictedReturnAdapter(this, itemList,customer_id,PageName,PageName);
        rvItems.setAdapter(returnAdapter);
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

        return number.matches("^(?:(?:\\-{1})?\\d+(?:\\.{1}\\d+)?)$") || number.equals(".");
    }
    private double toDouble(String val) {
        if (val == null || val.isEmpty() || val.trim().equals(".") || val.trim().equals("-") || val.trim().equals("-.")) {
            return 0.0;
        }
        try {
            return Double.parseDouble(val.trim().replace(",", ""));
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }
    private void listeners() {
        try{

            ivmenu.setOnClickListener(v -> {

                item_id = "0";
                item_name = getString(R.string.select_item);
                tvItemName.setText(item_name);
                batchCode = getString(R.string.select_batch);;
                spec ="";
                weighingItem ="";
                batchElgQty ="0";
                batchUom="";
                batchUomId="0";
                slbSalId="0";
                salId="0";
                invDate="";
                if(spec.equals("")){
                    cvBatch.setVisibility(View.GONE);
                }
                tvSelectBatch.setText(batchCode);
                reasonSpinner.setSelection(0);
                tvDelNoteName.setText(getText(R.string.select_delivery_note));
                priceCalculation(0);
                etCsRtnQty.clearFocus();
                tvCsElgQty.setText("0");
                tvPcElgQty.setText("0");

                etCsRtnQty.setText("0");

                etPcRtnQty.setText("0");
                tvElg_H_uom.setText("");
                tvElg_L_uom.setText("");
                tvRet_H_uom.setText("");
                tvRet_L_uom.setText("");
                tvRet_H_uom_id.setText("");
                tvRet_L_uom_id.setText("");
                tvElg_H_uom_id.setText("");
                tvElg_L_uom_id.setText("");

                PopupMenu menuObject = new PopupMenu(this, v);
                menuObject.inflate(R.menu.invoice_list);
                menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                    @Override
                    public boolean onMenuItemClick(MenuItem item) {
                        switch (item.getItemId()) {
                            case R.id.invoice:
                                Intent intent = new Intent(ReturnActivity.this, RestrictedReturnInvoiceListingActivity.class);
                                intent.putExtra("cust_id",customer_id);
                                intent.putExtra("PageName",PageName);
                                intent.putExtra("retType",retType);
                                startActivity(intent);
                                return true;
                        }
                        return false;
                    }
                });
                menuObject.show();
            });

            ivAddReceipt.setOnClickListener(v -> {
                // showPictureDialog(isImageSet)
                AskPermission();
            });
            cvSelectItem.setOnClickListener(view -> {
                Intent intent = new Intent(ReturnActivity.this, ReturnItemFilterActivity.class);
                intent.putExtra("customer_id",customer_id);
                intent.putExtra("PageName",PageName);
                intent.putExtra("retType",retType);
                intent.putExtra("isPage", "return_batch");
                intent.putExtra("oty_id", "");
                if(payment_type.equals("CR")) {
                    intent.putExtra("payment_type", "CR");
                }
                else {
                    intent.putExtra("payment_type", "CS");
                }


                startActivityForResult(intent,3);

//            startActivity(intent);

//            SelectItemFragment itemFragment = new SelectItemFragment();
//            itemFragment.setCancelable(true);
//            Bundle bundle = new Bundle();
//            bundle.putString("customer_id", customer_id);
//            bundle.putString("isPage", "rework");
//            bundle.putString("oty_id", "");
//            itemFragment.setArguments(bundle);
//            itemFragment.show(getSupportFragmentManager(), "itemFragment");
//            etPcRtnQty.clearFocus();
//            etCsRtnQty.clearFocus();

            });
            cvBatch.setOnClickListener(view -> {
                Intent intent = new Intent(ReturnActivity.this, ResReturnSelectBatchActivity.class);
                intent.putExtra("PageName",PageName);
                intent.putExtra("isPage", "return_batch");
                intent.putExtra("ItemId", item_id);
                intent.putExtra("ItemName", item_name);
                intent.putExtra("ItemCode", item_code);
                intent.putExtra("PageName", PageName);
                intent.putExtra("spec", spec);
                intent.putExtra("weighingItem", weighingItem);
                intent.putExtra("page", "returnHome");
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("retType", retType);
                startActivity(intent);

            });
            cvDelNote.setOnClickListener(view -> {
                if (Integer.parseInt(item_id) > 0) {
                    DelNoteFragment delNoteFragment = new DelNoteFragment();
                    delNoteFragment.setCancelable(true);
                    Bundle bundle = new Bundle();
                    bundle.putString("customer_id", customer_id);
                    bundle.putString("isPage", "rework_del_note");
                    bundle.putString("itemId", item_id);
                    bundle.putString("spec", spec);
                    bundle.putString("weighingItem", weighingItem);
                    bundle.putString("batchCode", batchCode);
                    delNoteFragment.setArguments(bundle);
                    delNoteFragment.show(getSupportFragmentManager(), "delNoteFragment");
                    etPcRtnQty.clearFocus();
                    etCsRtnQty.clearFocus();
                }

            });

            batchPlusIv.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {

                        if (etBatchQtyReturn.getText().length() > 0) {
                            if(weighingItem.equals("Y")) {
                                String qtyStr = etBatchQtyReturn.getText().toString().trim();
                                String balQtyStr = tvBatchElgQty.getText().toString().trim();
                                String uomId = tvElg_batch_uom_id.getText().toString().trim();

                                double currentQty = 0.0;
                                double balanceQty = 0.0;

                                try {
                                    if (!qtyStr.isEmpty() && !qtyStr.equals(".")) {
                                        currentQty = Double.parseDouble(qtyStr);
                                    }

                                    if (!balQtyStr.isEmpty() && !balQtyStr.equals(".")) {
                                        balanceQty = Double.parseDouble(balQtyStr);
                                    }

                                } catch (NumberFormatException e) {
                                    currentQty = 0.0;
                                    balanceQty = 0.0;
                                }

//                                String qtyStr = etBatchQtyReturn.getText().toString().trim();
//                                String balQtyStr = tvBatchElgQty.getText().toString().trim();
//                                String uomId = tvElg_batch_uom_id.getText().toString().trim();
//
//                                double currentQty = qtyStr.isEmpty() ? 0.0 : Double.parseDouble(qtyStr);
//                                double balanceQty = Double.parseDouble(balQtyStr);

                                double uomUpc = Double.parseDouble(
                                        RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_id, uomId)
                                );

                                int decimalCount = Integer.parseInt(
                                        StartEndDayProcessSharedPref.getDecimalcount()
                                );

                                if (currentQty + uomUpc <= balanceQty) {
                                    currentQty += uomUpc;
                                } else {
                                    double remaining = balanceQty - currentQty;
                                    if (remaining > 0) {
                                        currentQty += remaining;
                                    } else {
                                        currentQty = balanceQty;
                                    }
                                }

                                String formatted = String.format(
                                        Locale.US, "%." + decimalCount + "f", currentQty
                                );

                                etBatchQtyReturn.setText(formatted);
                                etBatchQtyReturn.setSelection(formatted.length());
                            }else {
                                int val = Integer.parseInt(etBatchQtyReturn.getText().toString());
                                if (val + 1 <= Integer.parseInt(tvBatchElgQty.getText().toString()) && Integer.parseInt(delNoteId) > 0) {
                                    val = val + 1;
                                    etBatchQtyReturn.setText(String.valueOf(val));
                                    etBatchQtyReturn.setSelection(etBatchQtyReturn.getText().length());
                                }
                            }

                        } else {
                            etBatchQtyReturn.setText("0");

                        }

                    }
                }
            });
            batchMinusIv.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {

                        if (etBatchQtyReturn.getText().length() > 0) {
                            if (weighingItem.equals("Y")) {
                                String qtyStr = etBatchQtyReturn.getText().toString().trim();

                                double currentQty = 0.0;

                                if (!qtyStr.isEmpty() && !qtyStr.equals(".")) {
                                    try {
                                        currentQty = Double.parseDouble(qtyStr);
                                    } catch (NumberFormatException e) {
                                        currentQty = 0.0;
                                    }
                                }

                                String uomId = tvElg_H_uom_id.getText().toString().trim();

                                double uomUpc = Double.parseDouble(
                                        RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_id, uomId)
                                );

                                int decimalCount = Integer.parseInt(
                                        StartEndDayProcessSharedPref.getDecimalcount()
                                );

                                if (currentQty > 0) {
                                    if (currentQty - uomUpc >= 0) {
                                        currentQty -= uomUpc;
                                    } else {
                                        currentQty = 0;
                                    }

                                    String formatted = String.format(
                                            Locale.US, "%." + decimalCount + "f", currentQty
                                    );

                                    etBatchQtyReturn.setText(formatted);
                                    etBatchQtyReturn.setSelection(formatted.length());
                                }
                            }else {
                                if (Integer.parseInt(etBatchQtyReturn.getText().toString().trim()) != 0) {
                                    int val = Integer.parseInt(etBatchQtyReturn.getText().toString());
                                    val = val - 1;
                                    etBatchQtyReturn.setText(String.valueOf(val));
                                    etBatchQtyReturn.setSelection(etBatchQtyReturn.getText().length());

                                }
                            }
                        } else {
                            etBatchQtyReturn.setText("");
                        }
                    }
                }
            });

            etBatchQtyReturn.addTextChangedListener(new TextWatcher() {

                private boolean isEditing;

                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {}

                @TargetApi(Build.VERSION_CODES.N)
                @Override
                public void afterTextChanged(Editable s) {

                    if (isEditing) return;
                    isEditing = true;

                    String input = s.toString();

                    if (weighingItem.equals("N")) {
                        // ❌ NO DECIMAL ALLOWED

                        // Remove decimal if user types it
                        if (input.contains(".")) {
                            input = input.substring(0, input.indexOf("."));
                            etBatchQtyReturn.setText(input);
                            etBatchQtyReturn.setSelection(input.length());
                            isEditing = false;
                            return;
                        }

                        // Remove leading zero
                        if (input.startsWith("0") && input.length() > 1) {
                            input = input.replaceFirst("^0+", "");
                            etBatchQtyReturn.setText(input);
                            etBatchQtyReturn.setSelection(input.length());
                        }

                        if (!input.isEmpty()) {
                            int entered = Integer.parseInt(input);
                            int maxQty = Integer.parseInt(tvBatchElgQty.getText().toString());

                            if (entered > maxQty) {
                                etBatchQtyReturn.setText(String.valueOf(maxQty));
                                etBatchQtyReturn.setSelection(String.valueOf(maxQty).length());
                            }
                        }

                    } else {
                        // ✅ DECIMAL ALLOWED (WEIGHING = Y)

                        // Allow "." and "0."
                        if (input.equals(".") || input.equals("0.")) {
                            isEditing = false;
                            return;
                        }

                        // Prevent multiple decimals
                        if (input.chars().filter(c -> c == '.').count() > 1) {
                            etBatchQtyReturn.setText(input.substring(0, input.length() - 1));
                            etBatchQtyReturn.setSelection(etBatchQtyReturn.getText().length());
                            isEditing = false;
                            return;
                        }

                        try {
                            double entered = Double.parseDouble(input);
                            double maxQty = Double.parseDouble(tvBatchElgQty.getText().toString());

                            if (entered > maxQty) {
                                etBatchQtyReturn.setText(String.valueOf(maxQty));
                                etBatchQtyReturn.setSelection(String.valueOf(maxQty).length());
                            }
                        } catch (NumberFormatException ignored) {}
                    }

                    isEditing = false;
                }
            });
            csPlusIv.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {

                        if (etCsRtnQty.getText().length() > 0) {
                            if(weighingItem.equals("Y")) {
                                String qtyStr = etCsRtnQty.getText().toString().trim();
                                String balPicQty = tvCsElgQty.getText().toString().trim();
                                String uomId = tvElg_H_uom_id.getText().toString().trim();

//                            double val = Double.parseDouble(etCsRtnQty.getText().toString());
//                            if (val + 1 <= Double.parseDouble(tvCsElgQty.getText().toString()) && Integer.parseInt(delNoteId) > 0) {
//                                val = val + 1;
//                                etCsRtnQty.setText(String.valueOf(val));
//                                etCsRtnQty.setSelection(etCsRtnQty.getText().length());
//                            }
                                double currentQty = 0.0;
                                if (!qtyStr.isEmpty()) {
                                    currentQty = toDouble(qtyStr);
                                }

                                double balanceQty = Double.parseDouble(balPicQty);
                                double uomUpc = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_id, uomId));
                                int decimalCount = Integer.parseInt(StartEndDayProcessSharedPref.getDecimalcount());

                                // If full UOM can be added
                                if (currentQty + uomUpc <= balanceQty) {
                                    currentQty += uomUpc;
                                } else {
                                    // Add only remaining part if > 0
                                    double remaining = balanceQty - currentQty;
                                    if (remaining > 0) {
                                        currentQty += remaining;
                                    } else {
                                        currentQty = balanceQty; // Clamp to max
                                    }
                                }

                                String formattedQty = String.format(Locale.US, "%." + decimalCount + "f", currentQty);
                                etCsRtnQty.setText(formattedQty);
                                etCsRtnQty.setSelection(formattedQty.length());
                            }else {
                                int val = Integer.parseInt(etCsRtnQty.getText().toString());
                                if (val + 1 <= Integer.parseInt(tvCsElgQty.getText().toString()) && Integer.parseInt(delNoteId) > 0) {
                                    val = val + 1;
                                    etCsRtnQty.setText(String.valueOf(val));
                                    etCsRtnQty.setSelection(etCsRtnQty.getText().length());
                                }
                            }

                        } else {
                            etCsRtnQty.setText("0");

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
                                double currentQty = toDouble(etCsRtnQty.getText().toString().trim());
                                String uomId = tvElg_H_uom_id.getText().toString().trim();
                                double uomUpc = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_id, uomId));
                                int decimalCount = Integer.parseInt(StartEndDayProcessSharedPref.getDecimalcount());

                                if (currentQty > 0) {
                                    if (currentQty - uomUpc >= 0) {
                                        currentQty -= uomUpc;
                                    } else {
                                        // If subtracting uomUpc goes below 0, just set to 0
                                        currentQty = 0;
                                    }

                                    String formattedQty = String.format(Locale.US, "%." + decimalCount + "f", currentQty);
                                    etCsRtnQty.setText(formattedQty);
                                    etCsRtnQty.setSelection(formattedQty.length());
                                }

                            }else {
                                if (Integer.parseInt(etCsRtnQty.getText().toString().trim()) != 0) {
                                    int val = Integer.parseInt(etCsRtnQty.getText().toString());
                                    val = val - 1;
                                    etCsRtnQty.setText(String.valueOf(val));
                                    etCsRtnQty.setSelection(etCsRtnQty.getText().length());

                                }
                            }
                        } else {
                            etCsRtnQty.setText("");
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

                    String input = s.toString();

                    if(weighingItem.equals("N")) {
                        // Remove leading zeroes if there are additional digits
                        if (input.startsWith("0") && input.length() > 1) {
                            etCsRtnQty.setText(input.replaceFirst("^0+", ""));
                            etCsRtnQty.setSelection(etCsRtnQty.getText().length()); // Move cursor to end
                        }
                        if (input.contains(".")) {
                            // Remove decimal and warn
                            etCsRtnQty.setText(input.replace(".", ""));
                            etCsRtnQty.setSelection(etCsRtnQty.getText().length());
//                        Toast.makeText(etCsRtnQty.getContext(), "Decimal quantities are not allowed for non-weighing items.", Toast.LENGTH_SHORT).show();
                        } else if (!isNumberValid(input)) {
                            etCsRtnQty.setText("0");
                        } else {

                            if (!(etCsRtnQty.getText().toString().equals(""))) {
                                if (!(Integer.parseInt(etCsRtnQty.getText().toString()) <= Integer.parseInt(tvCsElgQty.getText().toString()))) {
                                    etCsRtnQty.setText(tvCsElgQty.getText().toString());
                                    etCsRtnQty.setSelection(etCsRtnQty.getText().length());
                                }

                            }
                        }
                        if (!(etCsRtnQty.getText().toString().equals("")) && !(etPcRtnQty.getText().toString().equals(""))) {
                            String caseprice, pieceprice;

                            caseprice = tvRet_H_uom_price.getText().toString(); //RouteItemsTableAdapter.getItemCasePrice(customer_id, item_id);
                            pieceprice = tvRet_L_uom_price.getText().toString();// RouteItemsTableAdapter.getItemPiecePrice(customer_id, item_id);

                            Double subTotal = 0.0;
                            try {


                                subTotal = Double.parseDouble(etCsRtnQty.getText().toString()) * Double.parseDouble(caseprice) +
                                        Double.parseDouble(etPcRtnQty.getText().toString()) * Double.parseDouble(pieceprice);
                            } catch (Exception ex) {
                                subTotal = 0.0;
                            }
                            String SubTot = String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);
                            tvTotalAmt.setText(" " + SubTot);


                        }
                    }else {
                        String csText = etCsRtnQty.getText().toString().trim();

                        if (!csText.isEmpty() && !csText.equals(".")) {

                            double enteredQty = toDouble(csText);
                            double hQty = toDouble(tvCsElgQty.getText().toString());

                            if (enteredQty > hQty) {
                                etCsRtnQty.setText(tvCsElgQty.getText().toString());
                                etCsRtnQty.setSelection(etCsRtnQty.getText().length());
                            }
                        }
//                    if (input.startsWith("0") && input.length() > 1) {
//                        etCsRtnQty.setText(input.replaceFirst("^0+", ""));
//                        etCsRtnQty.setSelection(etCsRtnQty.getText().length()); // Move cursor to end
//                    }
//                        double hQty = toDouble(tvCsElgQty.getText().toString());
//
//                        if (!(etCsRtnQty.getText().toString().equals(""))) {
//                            if (!(Double.parseDouble(etCsRtnQty.getText().toString()) <= hQty)) {
//                                etCsRtnQty.setText(tvCsElgQty.getText().toString());
//                                etCsRtnQty.setSelection(etCsRtnQty.getText().length());
//                            }
//
//                        }
                        if (!(etCsRtnQty.getText().toString().equals("")) && !(etPcRtnQty.getText().toString().equals(""))) {
                            String caseprice, pieceprice;

                            caseprice = tvRet_H_uom_price.getText().toString(); //RouteItemsTableAdapter.getItemCasePrice(customer_id, item_id);
                            pieceprice = tvRet_L_uom_price.getText().toString();// RouteItemsTableAdapter.getItemPiecePrice(customer_id, item_id);

                            Double subTotal = 0.0;
                            try {
                                double h1Qty = toDouble(etCsRtnQty.getText().toString());
                                double l1Qty = toDouble(etPcRtnQty.getText().toString());

                                subTotal = h1Qty * Double.parseDouble(caseprice) +
                                        l1Qty * Double.parseDouble(pieceprice);
                            } catch (Exception ex) {
                                subTotal = 0.0;
                            }
                            String SubTot = String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);
                            tvTotalAmt.setText(" " + SubTot);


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
                    String input = s.toString();

                    if(weighingItem.equals("N")) {
                        // Remove leading zeroes if there are additional digits
                        if (input.startsWith("0") && input.length() > 1) {
                            etPcRtnQty.setText(input.replaceFirst("^0+", ""));
                            etPcRtnQty.setSelection(etPcRtnQty.getText().length()); // Move cursor to end
                        }
                        if (input.contains(".")) {
                            // Remove decimal and warn
                            etPcRtnQty.setText(input.replace(".", ""));
                            etPcRtnQty.setSelection(etPcRtnQty.getText().length());
//                        Toast.makeText(etCsRtnQty.getContext(), "Decimal quantities are not allowed for non-weighing items.", Toast.LENGTH_SHORT).show();
                        } else if (!isNumberValid(input)) {
                            etPcRtnQty.setText("0");
                        } else {
                            if (!(etPcRtnQty.getText().toString().equals(""))) {
                                if (!(Integer.parseInt(etPcRtnQty.getText().toString()) <= Integer.parseInt(tvPcElgQty.getText().toString()))) {
                                    etPcRtnQty.setText(tvPcElgQty.getText().toString());
                                    etPcRtnQty.setSelection(etPcRtnQty.getText().length());
                                }

                            }
                        }

                        if (!(etCsRtnQty.getText().toString().equals("")) && !(etPcRtnQty.getText().toString().equals(""))) {

                            String caseprice, pieceprice;
                            //ReturnItemsTableAdapter.getHUomPrice(deliveryNoteList.get(position).getName(), item_id);

                            caseprice = tvRet_H_uom_price.getText().toString(); //RouteItemsTableAdapter.getItemCasePrice(customer_id, item_id);
                            pieceprice = tvRet_L_uom_price.getText().toString();// RouteItemsTableAdapter.getItemPiecePrice(customer_id, item_id);

                            Double subTotal = 0.0;
                            try {


                                subTotal = Double.parseDouble(etCsRtnQty.getText().toString()) * Double.parseDouble(caseprice) +
                                        Double.parseDouble(etPcRtnQty.getText().toString()) * Double.parseDouble(pieceprice);
                            } catch (Exception ex) {
                                subTotal = 0.0;
                            }
                            String SubTot = String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);
                            tvTotalAmt.setText(" " + SubTot);

                        }
                    }else {
                        String pcText = etPcRtnQty.getText().toString().trim();

                        if (!pcText.isEmpty() && !pcText.equals(".")) {

                            double enteredQty = toDouble(pcText);
                            double lQty = toDouble(tvPcElgQty.getText().toString());

                            if (enteredQty > lQty) {
                                etPcRtnQty.setText(tvPcElgQty.getText().toString());
                                etPcRtnQty.setSelection(etPcRtnQty.getText().length());
                            }
                        }
//                        if (input.startsWith("0") && input.length() > 1) {
//                            etPcRtnQty.setText(input.replaceFirst("^0+", ""));
//                            etPcRtnQty.setSelection(etPcRtnQty.getText().length()); // Move cursor to end
//                        }
//                        if (!(etPcRtnQty.getText().toString().equals(""))) {
//                            if (!(Double.parseDouble(etPcRtnQty.getText().toString()) <= Double.parseDouble(tvPcElgQty.getText().toString()))) {
//                                etPcRtnQty.setText(tvPcElgQty.getText().toString());
//                                etPcRtnQty.setSelection(etPcRtnQty.getText().length());
//                            }
//
//                        }

                        if (!(etCsRtnQty.getText().toString().equals("")) && !(etPcRtnQty.getText().toString().equals(""))) {

                            String caseprice, pieceprice;
                            //ReturnItemsTableAdapter.getHUomPrice(deliveryNoteList.get(position).getName(), item_id);

                            caseprice = tvRet_H_uom_price.getText().toString(); //RouteItemsTableAdapter.getItemCasePrice(customer_id, item_id);
                            pieceprice = tvRet_L_uom_price.getText().toString();// RouteItemsTableAdapter.getItemPiecePrice(customer_id, item_id);

                            Double subTotal = 0.0;
                            try {


                                subTotal = Double.parseDouble(etCsRtnQty.getText().toString()) * Double.parseDouble(caseprice) +
                                        Double.parseDouble(etPcRtnQty.getText().toString()) * Double.parseDouble(pieceprice);
                            } catch (Exception ex) {
                                subTotal = 0.0;
                            }
                            String SubTot = String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);
                            tvTotalAmt.setText(" " + SubTot);

                        }
                    }
                }
            });

            pcPlusIv.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {
                        if (etPcRtnQty.getText().length() > 0) {
                            if(weighingItem.equals("Y")) {
                                String qtyStr = etPcRtnQty.getText().toString().trim();
                                String balPicQty = tvPcElgQty.getText().toString().trim();
                                String uomId = tvElg_L_uom_id.getText().toString().trim();
                                double currentQty = 0.0;
                                if (!qtyStr.isEmpty()) {
                                    currentQty = Double.parseDouble(qtyStr);
                                }

                                double balanceQty = Double.parseDouble(balPicQty);
                                double uomUpc = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_id, uomId));
                                int decimalCount = Integer.parseInt(StartEndDayProcessSharedPref.getDecimalcount());

                                // If full UOM can be added
                                if (currentQty + uomUpc <= balanceQty) {
                                    currentQty += uomUpc;
                                } else {
                                    // Add only remaining part if > 0
                                    double remaining = balanceQty - currentQty;
                                    if (remaining > 0) {
                                        currentQty += remaining;
                                    } else {
                                        currentQty = balanceQty; // Clamp to max
                                    }
                                }

                                String formattedQty = String.format(Locale.US, "%." + decimalCount + "f", currentQty);
                                etPcRtnQty.setText(formattedQty);
                                etPcRtnQty.setSelection(formattedQty.length());
                            }else {
                                int val = Integer.parseInt(etPcRtnQty.getText().toString());
                                if (val + 1 <= Integer.parseInt(tvPcElgQty.getText().toString()) && Integer.parseInt(delNoteId) > 0) {
                                    val = val + 1;
                                    etPcRtnQty.setText(String.valueOf(val));
                                    etPcRtnQty.setSelection(etPcRtnQty.getText().length());
                                }
                            }

                        } else {
                            etPcRtnQty.setText("0");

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
                                double currentQty = Double.parseDouble(etPcRtnQty.getText().toString().trim());
                                String uomId = tvElg_L_uom_id.getText().toString().trim();
                                double uomUpc = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_id, uomId));
                                int decimalCount = Integer.parseInt(StartEndDayProcessSharedPref.getDecimalcount());

                                if (currentQty > 0) {
                                    if (currentQty - uomUpc >= 0) {
                                        currentQty -= uomUpc;
                                    } else {
                                        // If subtracting uomUpc goes below 0, just set to 0
                                        currentQty = 0;
                                    }

                                    String formattedQty = String.format(Locale.US, "%." + decimalCount + "f", currentQty);
                                    etPcRtnQty.setText(formattedQty);
                                    etPcRtnQty.setSelection(formattedQty.length());
                                }

                            }else {
                                if (Integer.parseInt(etPcRtnQty.getText().toString().trim()) != 0) {
                                    int val = Integer.parseInt(etPcRtnQty.getText().toString());
                                    val = val - 1;
                                    etPcRtnQty.setText(String.valueOf(val));
                                    etPcRtnQty.setSelection(etPcRtnQty.getText().length());

                                }
                            }
                        } else {
                            etPcRtnQty.setText("");
                        }
                    }
                }
            });
            btnProceed.setOnClickListener(view -> {
                if (itemList.size() > 0) {
                    if(!isRejectedData()){
                        showAlertDialog("", getResources().getString(R.string.Do_you_wish_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "proceed");
                    }else {
                        showAlertDialog("", getResources().getString(R.string.Some_items_in_the_list_have_been_rejected_You_cannot_continue), getResources().getString(R.string.ok), "","");
                    }

                } else {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Add_some_items), getResources().getString(R.string.ok), "", "alert");
                }
            });


            btnAddItem.setOnClickListener(v -> {

                if (validating()) {
                    String enabledItemRepeatInvoice = CustomerTableAdapter.getResRetnInvoice(customer_id);

                    if (isItemInvoiceExists(item_id, tvDelNoteName.getText().toString()) && enabledItemRepeatInvoice.equals("Y")) {
                        // Show the alert since the item is already added against another invoice
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Item_already_added_against_one_invoice), getResources().getString(R.string.ok), "", "alert");

                    } else {

                        //if (!isExists(item_id, deliveryNoteList.get(deliveryNoteSpinner.getSelectedItemPosition()).getId())) {
                        if (!isBatchNonExists(item_id, tvDelNoteName.getText().toString(),spec)) {
                            String SalID = ReturnItemsTableAdapter.getSalID(tvDelNoteName.getText().toString());
                            //String SalID = ReturnItemsTableAdapter.getSalID(delNoteName);
                            int exist = SalesPromoAssignItemsTableAdapter.exitsSalID(SalID, tvPrm_Id.getText().toString().trim());


                            double EcsQtyold = toDouble(tvCsElgQty.getText().toString().trim());

                            double batchQtyoldupc =  Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_id, batchUomId));

                            double EcsQtyoldupc = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_id, tvElg_H_uom_id.getText().toString()));
                            double EpcQtyoldupc = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_id, tvElg_L_uom_id.getText().toString()));
                            double EpcQtyold = Double.parseDouble(tvPcElgQty.getText().toString().trim());
                            double EQtyold = (EcsQtyold * EcsQtyoldupc) + (EpcQtyold * EpcQtyoldupc);

//                    int EcsQty = Integer.parseInt(etCsRtnQty.getText().toString().trim());
//                    int EpcQty = Integer.parseInt(etPcRtnQty.getText().toString().trim());

                            double ebatchQty = 0;

                            if (etBatchQtyReturn.getText().toString().trim().equals("")) {
                                ebatchQty = 0;
                            } else {
                                ebatchQty = toDouble(etBatchQtyReturn.getText().toString().trim());
                            }

                            double EcsQty = 0;
                            if (etCsRtnQty.getText().toString().trim().equals("")) {
                                EcsQty = 0;
                            } else {
                                EcsQty = toDouble(etCsRtnQty.getText().toString().trim());
                            }

                            double EpcQty = 0;
                            if (etPcRtnQty.getText().toString().trim().equals("")) {
                                EpcQty = 0;
                            } else {
                                EpcQty = toDouble(etPcRtnQty.getText().toString().trim());
                            }

                            double EQty = 0;
                            if(spec.equals("Y"))
                                EQty =  ebatchQty * batchQtyoldupc;
                            else
                                EQty = (EcsQty * EcsQtyoldupc) + (EpcQty * EpcQtyoldupc);

//                        double EQty = (EcsQty * EcsQtyoldupc) + (EpcQty * EpcQtyoldupc);
                            double qty = 0;
                            double offlineqty = 0;
                            double newEQty = 0;
                            double qualqty = 0;

                            try {
                                String Weighing = SalesPromoAssignItemsTableAdapter.getWeighingFlag(SalID, tvPrm_Id.getText().toString().trim(), customer_id);
                                qty = SalesPromoAssignItemsTableAdapter.GetDataNewDb(SalID, tvPrm_Id.getText().toString().trim(), customer_id);
                                offlineqty = InvoiceHeaderTableAdapter.GetDataNewDb(SalID, tvPrm_Id.getText().toString().trim(), customer_id);
                                qty = qty - offlineqty;
                                qualqty = SalesPromoAssignItemsTableAdapter.GetQualQtyDb(SalID, tvPrm_Id.getText().toString().trim(), customer_id);

                                if (qualqty > 0) {
                                    Double tmpqty = qty / qualqty;
                                    Double d1 = EQty * tmpqty;
                                    newEQty = d1.intValue();
                                } else {
                                    newEQty = 0;
                                }
                            } catch (Exception ex) {

                            }


                            if (Integer.parseInt(pKey) > 0) {
                                flag = "1";
                            }
                            if (etCsRtnQty.getText().toString().trim().equals("")) {
                                etCsRtnQty.setText("0");
                            }
                            if (etPcRtnQty.getText().toString().trim().equals("")) {
                                etPcRtnQty.setText("0");
                            }
                            if (validating()) {
                                String modetype = "";

                                ReturnArrayList rwModel = new ReturnArrayList();
                                //rwModel.setOrderType(orderList.get(orderTypeSpinner.getSelectedItemPosition()).getName());
                                rwModel.setItemName(item_name);
                                rwModel.setPrn_trn_id(SalID + "0" + tvPrm_Id.getText().toString().trim());
                                rwModel.setPrm_id(tvPrm_Id.getText().toString().trim());
                                rwModel.setInvoiceNo(tvDelNoteName.getText().toString());
                                rwModel.setReason(reasonList.get(reasonSpinner.getSelectedItemPosition()).getName());
                                if(spec.equals("Y")) {
                                    rwModel.setTotalQty(String.valueOf(etBatchQtyReturn.getText().toString().trim()));
                                }else {
                                    double tot = Double.parseDouble(etCsRtnQty.getText().toString().trim()) + Double.parseDouble(etPcRtnQty.getText().toString().trim());
                                    rwModel.setTotalQty(String.valueOf(tot));
                                }
//                            rwModel.setCaseQty(etCsRtnQty.getText().toString().trim());
//                            rwModel.setPieceQty(etPcRtnQty.getText().toString().trim());
                                rwModel.setSal_id(delNoteId);
                                rwModel.setSpa_prm_id(tvPrm_Id.getText().toString().trim());
                                rwModel.setRsn_id(reasonList.get(reasonSpinner.getSelectedItemPosition()).getId());
//                            rwModel.setCasePrice(ReturnItemsTableAdapter.getHUomPrice(tvDelNoteName.getText().toString(), item_id));
//                            rwModel.setPiecePrice(ReturnItemsTableAdapter.getLUomPrice(tvDelNoteName.getText().toString(), item_id));
//                            rwModel.setEcaseqty(tvCsElgQty.getText().toString().trim());
//                            rwModel.setEpieceqty(tvPcElgQty.getText().toString().trim());
                            rwModel.setEcaseInvqty(ReturnItemsTableAdapter.getRetHUomQty(tvDelNoteName.getText().toString(), item_id));
                            rwModel.setEpieceInvqty(ReturnItemsTableAdapter.getRetLUomQty(tvDelNoteName.getText().toString(), item_id));
                                rwModel.setElgHUom(ReturnItemsTableAdapter.getHUomID(tvDelNoteName.getText().toString(), item_id));
                                rwModel.setElgLUom(ReturnItemsTableAdapter.getLUomID(tvDelNoteName.getText().toString(), item_id));
//                            rwModel.setH_uom_id(tvRet_H_uom_id.getText().toString().trim());
//                            rwModel.setL_uom_id(tvRet_L_uom_id.getText().toString().trim());
//                            rwModel.setH_uom_name(tvRet_H_uom.getText().toString().trim());
//                            rwModel.setL_uom_name(tvRet_L_uom.getText().toString().trim());
                                int Huomupc1 = Integer.parseInt(ReturnItemsTableAdapter.getHUomUPC(tvDelNoteName.getText().toString(), item_id));
                                int Luomupc1 = Integer.parseInt(ReturnItemsTableAdapter.getLUomUPC(tvDelNoteName.getText().toString(), item_id));
                                rwModel.setH_uom_upc(String.valueOf(Huomupc1));
                                rwModel.setL_uom_upc(String.valueOf(Luomupc1));
                                if (!(chequeImageBitmap == null)) {
                                    ByteArrayOutputStream stream = new ByteArrayOutputStream();
                                    chequeImageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
                                    byte[] byteArrayImg = stream.toByteArray();
//                            chequeImageBitmap = null;
//                            String encodedImg = Base64.encodeToString(byteArrayImg, Base64.DEFAULT);
                                    rwModel.setItem_img(byteArrayImg);
                                } else {
                                    rwModel.setItem_img(null);
                                }
//                                rwModel.setItem_img(prvModel.getItem_img());
                                String vatEnabled = CustomerTableAdapter.getVatEnabled(customer_id);
                                if (vatEnabled.equals("")) {
                                    rwModel.setIsVatEnabled("Y");
                                } else {
                                    rwModel.setIsVatEnabled(vatEnabled);
                                }
                                //rwModel.setVatPercentage(CustomerItemsTableAdapter.getSingleVatPercent(customer_id, prvModel.getCld_itm_id()));
                                rwModel.setVatPercentage(RouteItemsTableAdapter.getvatpercentage(customer_id, item_id));
//                            Log.d("CaseQty", rwModel.getCaseQty().toString());
//                            Log.d("PieceQty", rwModel.getPieceQty().toString());
//                            Log.d("CasePrice", rwModel.getCasePrice().toString());
//                            Log.d("PiecePrice", rwModel.getPiecePrice().toString());
                                modetype = ReturnItemsTableAdapter.
                                        getModeType(tvDelNoteName.getText().toString(), item_id);
                                if (modetype.equals("online")) {
//                                rwModel.setOrdId(ReturnItemsTableAdapter.
//                                        getOrderID(delNoteId, item_id));
                                    rwModel.setMode("online");
                                    rwModel.setDln_delivery_no(
                                            tvDelNoteName.getText().toString());
                                } else {
                                    rwModel.setSal_id("0");
                                    rwModel.setMode("offline");
                                    rwModel.setDln_delivery_no(
                                            tvDelNoteName.getText().toString());

                                }
//                            double tot = (Huomupc1 * Double.parseDouble(etCsRtnQty.getText().toString().trim())) +
//                                    (Luomupc1 * Double.parseDouble(etPcRtnQty.getText().toString().trim()));
//                            Double Disc = tot * Double.parseDouble(tvDisc.getText().toString().trim());
//                            rwModel.setDiscount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Disc));
//                            Double subTotal = Double.parseDouble(etCsRtnQty.getText().toString().trim()) * Double.parseDouble(ReturnItemsTableAdapter.getHUomPrice(tvDelNoteName.getText().toString(), item_id)) +
//                                    Double.parseDouble(etPcRtnQty.getText().toString().trim()) * Double.parseDouble(ReturnItemsTableAdapter.getLUomPrice(tvDelNoteName.getText().toString(), item_id))
//                                    - Disc;
//                            String SubTot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);
//                            rwModel.setAmount(SubTot);
//                            rwModel.setDisc("0");
//                            rwModel.setDiscount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Disc));
                                rwModel.setTransTypenew(PageName);
                                rwModel.setItemId(item_id);
                                rwModel.setSpec(spec);
                                rwModel.setWeighing_item(weighingItem);
                                rwModel.setOrdId(ReturnItemsTableAdapter.getOrderID(delNoteId, item_id));
                                if (String.valueOf(PageName).toString().trim().equals("GR")) {
                                    rwModel.setTransactionType("GR");
                                }
                                else {
                                    rwModel.setTransactionType("BR");
                                }



                                int retHTempQty = 0, retLTempQty = 0 ,OldHQty = 0, OldLQty = 0, retHQty =0 ,retLQty =0 ,intFinalCaseQty = 0, intFinalPieceQty = 0;
                                int totalTempQty = 0, batchTotalQty = 0, totalAllQty = 0;
                                int totalElgQty = 0;
                                int higherQty = 0, lowerQty = 0;
                                String elgHUomId = "0", elgLUomId = "0";
                                int elgHUppc = 0, elgLUppc = 0;

                                double retHTempQtyDb = 0, retLTempQtyDb = 0 ,OldHQtyDb = 0, OldLQtyDb = 0, retHQtyDb =0 ,retLQtyDb =0 ,intFinalCaseQtyDb = 0, intFinalPieceQtyDb = 0;
                                double totalTempQtyDb = 0, batchTotalQtyDb = 0, totalAllQtyDb = 0;
                                double totalElgQtyDb = 0;
                                double higherQtyDb = 0, lowerQtyDb = 0;
                                String elgHUomIdDb = "0", elgLUomIdDb = "0";
                                double elgHUppcDb = 0, elgLUppcDb = 0;

                                if(spec.equals("N")){
                                    rwModel.setEcaseqty(tvCsElgQty.getText().toString().trim());
                                    rwModel.setEpieceqty(tvPcElgQty.getText().toString().trim());
                                    rwModel.setCaseQty(etCsRtnQty.getText().toString().trim());
                                    rwModel.setPieceQty(etPcRtnQty.getText().toString().trim());
                                    rwModel.setH_uom_id(tvRet_H_uom_id.getText().toString().trim());
                                    rwModel.setL_uom_id(tvRet_L_uom_id.getText().toString().trim());
                                    rwModel.setH_uom_name(tvRet_H_uom.getText().toString().trim());
                                    rwModel.setL_uom_name(tvRet_L_uom.getText().toString().trim());
                                    rwModel.setConfirmFlag("N");
                                    rwModel.setCasePrice(ReturnItemsTableAdapter.getHUomPrice(tvDelNoteName.getText().toString(), item_id));
                                    rwModel.setPiecePrice(ReturnItemsTableAdapter.getLUomPrice(tvDelNoteName.getText().toString(), item_id));
                                    double tot = (Huomupc1 * Double.parseDouble(etCsRtnQty.getText().toString().trim())) +
                                            (Luomupc1 * Double.parseDouble(etPcRtnQty.getText().toString().trim()));
                                    Double Disc = tot * Double.parseDouble(tvDisc.getText().toString().trim());
                                    String pieceQty = "0";
                                    rwModel.setDiscount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Disc));
                                    Double subTotal = Double.parseDouble(etCsRtnQty.getText().toString().trim()) * Double.parseDouble(ReturnItemsTableAdapter.getHUomPrice(tvDelNoteName.getText().toString(), item_id)) +
                                            Double.parseDouble(etPcRtnQty.getText().toString().trim()) * Double.parseDouble(ReturnItemsTableAdapter.getLUomPrice(tvDelNoteName.getText().toString(), item_id))
                                            - Disc;
                                    String SubTot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);
                                    rwModel.setAmount(SubTot);
                                    rwModel.setDiscount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Disc));
                                }else {

                                    if(weighingItem.equals("N")) {

                                        OldHQty = Integer.parseInt(InvoiceDetailTableAdapter.GetTransgetHUomQty(delNoteName, item_id));
                                        OldLQty = Integer.parseInt(InvoiceDetailTableAdapter.GetTransgetLUomQty(delNoteName, item_id));


                                        retHQty = Integer.parseInt(SalesTransactionDetailTableAdapter.GetHRetUomQty(item_id, delNoteName));
                                        retLQty = Integer.parseInt(SalesTransactionDetailTableAdapter.GetLRetUomQty(item_id, delNoteName));

                                        higherQty = Integer.parseInt(ReturnItemsTableAdapter.getRetHUomQty(tvDelNoteName.getText().toString(), item_id));
                                        lowerQty = Integer.parseInt(ReturnItemsTableAdapter.getRetLUomQty(tvDelNoteName.getText().toString(), item_id));

                                        elgHUomId = ReturnItemsTableAdapter.getHUomID(tvDelNoteName.getText().toString(), item_id);
                                        elgLUomId = ReturnItemsTableAdapter.getLUomID(tvDelNoteName.getText().toString(), item_id);


                                        elgHUppc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_id, elgHUomId));
                                        elgLUppc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_id, elgLUomId));

                                        totalElgQty = (higherQty * elgHUppc) + (lowerQty * elgLUppc);

                                        retHTempQty = Integer.parseInt(TempRestrictedReturnTableAdapter.GetHRetUomQtyNew(item_id, tvDelNoteName.getText().toString()));
                                        retLTempQty = Integer.parseInt(TempRestrictedReturnTableAdapter.GetLRetUomQtyNew(item_id, tvDelNoteName.getText().toString()));

                                        String retTempHUomId = TempRestrictedReturnTableAdapter.getUomHIDFromCode(item_id, tvDelNoteName.getText().toString());
                                        String retTempLUomId = TempRestrictedReturnTableAdapter.getLUomIDFromCode(item_id, tvDelNoteName.getText().toString());

                                        int retHUppc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_id, retTempHUomId));
                                        int retLUppc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_id, retTempLUomId));

                                        totalTempQty = (retHTempQty * retHUppc) + (retLTempQty * retLUppc);

                                        int batchUomUPc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_id, batchUomId));
                                        int enteredQty = Integer.parseInt(etBatchQtyReturn.getText().toString().trim());
                                        batchTotalQty = enteredQty * batchUomUPc;

                                        totalAllQty = totalTempQty + batchTotalQty;

                                        intFinalCaseQty = higherQty - OldHQty - retHQty;
                                        intFinalPieceQty = lowerQty - OldLQty - retLQty;

                                        rwModel.setEcaseqty(String.valueOf(intFinalCaseQty));
                                        rwModel.setEpieceqty(String.valueOf(intFinalPieceQty));

                                        ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();

                                        uomList.clear();
                                        uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(item_id));

                                        String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(totalAllQty));
                                        int higheruomqty = Integer.parseInt(returnArrayH[1]);
                                        String VanHigherUOMname = returnArrayH[3];
                                        String VanHigherUOMId = returnArrayH[0];

                                        String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
                                        int hloweruomqty = Integer.parseInt(returnArrayL[1]);
                                        String VanLowerUOMname = returnArrayL[3];
                                        String VanLowerUOMId = returnArrayL[0];

                                        String HuomName = ReturnItemsTableAdapter.getHUom(delNoteName, item_id);
                                        String LuomName = ReturnItemsTableAdapter.getLUom(delNoteName, item_id);
                                        String HuomID = ReturnItemsTableAdapter.getHUomID(delNoteName, item_id);
                                        String LuomID = ReturnItemsTableAdapter.getLUomID(delNoteName, item_id);

                                        if (totalAllQty == totalElgQty) {
                                            rwModel.setCaseQty(String.valueOf(higherQty));
                                            rwModel.setPieceQty(String.valueOf(lowerQty));
                                            rwModel.setH_uom_id(HuomID);
                                            rwModel.setL_uom_id(LuomID);
                                            rwModel.setH_uom_name(HuomName);
                                            rwModel.setL_uom_name(LuomName);
                                            rwModel.setConfirmFlag("N");
                                            rwModel.setCasePrice(ReturnItemsTableAdapter.getHUomPrice(tvDelNoteName.getText().toString(), item_id));
                                            rwModel.setPiecePrice(ReturnItemsTableAdapter.getLUomPrice(tvDelNoteName.getText().toString(), item_id));
                                            int tot = (elgHUppc * higherQty) +
                                                    (elgLUppc * lowerQty);
                                            Double Disc = tot * Double.parseDouble(tvDisc.getText().toString().trim());
                                            rwModel.setDiscount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Disc));
                                            Double subTotal = toDouble(etCsRtnQty.getText().toString().trim()) * Double.parseDouble(ReturnItemsTableAdapter.getHUomPrice(tvDelNoteName.getText().toString(), item_id)) +
                                                    toDouble(etPcRtnQty.getText().toString().trim()) * Double.parseDouble(ReturnItemsTableAdapter.getLUomPrice(tvDelNoteName.getText().toString(), item_id))
                                                    - Disc;
                                            String SubTot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);
                                            rwModel.setAmount(SubTot);
                                            rwModel.setDiscount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Disc));
                                        } else {

                                            if (elgHUomId.equals(VanHigherUOMId) && elgLUomId.equals(VanLowerUOMId)) {

                                                rwModel.setCaseQty(String.valueOf(higheruomqty));
                                                rwModel.setPieceQty(String.valueOf(hloweruomqty));
                                                rwModel.setH_uom_id(elgHUomId);
                                                rwModel.setL_uom_id(elgLUomId);
                                                rwModel.setH_uom_name(HuomName);
                                                rwModel.setL_uom_name(LuomName);
                                                rwModel.setCasePrice(ReturnItemsTableAdapter.getHUomPrice(tvDelNoteName.getText().toString(), item_id));
                                                rwModel.setPiecePrice(ReturnItemsTableAdapter.getLUomPrice(tvDelNoteName.getText().toString(), item_id));
                                                int Huomupc = Integer.parseInt(ReturnItemsTableAdapter.getHUomUPC(tvDelNoteName.getText().toString(), item_id));
                                                int Luomupc = Integer.parseInt(ReturnItemsTableAdapter.getLUomUPC(tvDelNoteName.getText().toString(), item_id));
                                                double piecedisc = 0.0;
                                                piecedisc = Double.parseDouble(tvDisc.getText().toString().trim());
                                                int tot = (Huomupc * higheruomqty) +
                                                        (Luomupc * hloweruomqty);
                                                Double Disc = tot * piecedisc;
                                                rwModel.setDiscount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Disc));
                                                Double subTotal = (Double.parseDouble(String.valueOf(higheruomqty)) * Double.parseDouble(ReturnItemsTableAdapter.getHUomPrice(tvDelNoteName.getText().toString(), item_id)) +
                                                        Double.parseDouble(String.valueOf(hloweruomqty)) * Double.parseDouble(ReturnItemsTableAdapter.getLUomPrice(tvDelNoteName.getText().toString(), item_id)))
                                                        - Disc;
                                                String SubTot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);
                                                rwModel.setAmount(SubTot);


                                                if (((higheruomqty <= higherQty) && (hloweruomqty <= lowerQty)) && ((Integer.parseInt(VanHigherUOMId) == Integer.parseInt(elgHUomId)) || (Integer.parseInt(VanLowerUOMId) == Integer.parseInt(elgLUomId)))) {
                                                    rwModel.setConfirmFlag("N");
                                                } else {
                                                    rwModel.setConfirmFlag("Y");
                                                }

                                            } else if (!elgHUomId.equals(VanHigherUOMId) && elgLUomId.equals(VanHigherUOMId)) {
                                                if ((VanLowerUOMId.contains(elgHUomId) || VanLowerUOMId.contains("0")) && (VanLowerUOMId.contains(elgLUomId) || VanLowerUOMId.contains("0"))) {
                                                    rwModel.setCaseQty("0");
                                                    rwModel.setPieceQty(String.valueOf(higheruomqty));
                                                    rwModel.setH_uom_name("");
                                                    rwModel.setL_uom_name(ItemsUOMTableAdapter.getSingleUomName(VanHigherUOMId));
                                                    rwModel.setH_uom_id("0");
                                                    rwModel.setL_uom_id(VanHigherUOMId);
                                                    int Huomupc = Integer.parseInt(ReturnItemsTableAdapter.getHUomUPC(tvDelNoteName.getText().toString(), item_id));
                                                    int Luomupc = Integer.parseInt(ReturnItemsTableAdapter.getLUomUPC(tvDelNoteName.getText().toString(), item_id));
                                                    double piecedisc = 0.0;
                                                    piecedisc = Double.parseDouble(tvDisc.getText().toString().trim());
                                                    int tot = (Huomupc * 0) +
                                                            (Luomupc * higheruomqty);
                                                    Double Disc = tot * piecedisc;
                                                    rwModel.setDiscount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Disc));
                                                    Double subTotal = (Double.parseDouble(String.valueOf(0)) * Double.parseDouble(ReturnItemsTableAdapter.getHUomPrice(tvDelNoteName.getText().toString(), item_id)) +
                                                            Double.parseDouble(String.valueOf(higheruomqty)) * Double.parseDouble(ReturnItemsTableAdapter.getLUomPrice(tvDelNoteName.getText().toString(), item_id)))
                                                            - Disc;
                                                    String SubTot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);
                                                    rwModel.setAmount(SubTot);

                                                    if (((0 <= higherQty) && (higheruomqty <= lowerQty)) && ((Integer.parseInt(VanHigherUOMId) == Integer.parseInt(elgHUomId)) || (Integer.parseInt(VanHigherUOMId) == Integer.parseInt(elgLUomId)))) {
                                                        rwModel.setConfirmFlag("N");
                                                    } else {
                                                        rwModel.setConfirmFlag("Y");
                                                    }
                                                    rwModel.setCasePrice(ReturnItemsTableAdapter.getHUomPrice(tvDelNoteName.getText().toString(), item_id));
                                                    rwModel.setPiecePrice(ReturnItemsTableAdapter.getLUomPrice(tvDelNoteName.getText().toString(), item_id));

                                                } else {

                                                    rwModel.setCaseQty(String.valueOf(higheruomqty));
                                                    rwModel.setPieceQty(String.valueOf(hloweruomqty));
                                                    rwModel.setH_uom_name(ItemsUOMTableAdapter.getSingleUomName(VanHigherUOMId));
                                                    rwModel.setL_uom_name(ItemsUOMTableAdapter.getSingleUomName(VanLowerUOMId));
                                                    rwModel.setH_uom_id(VanHigherUOMId);
                                                    rwModel.setL_uom_id(VanLowerUOMId);
                                                    rwModel.setCasePrice(ReturnItemsTableAdapter.getLUomPrice(tvDelNoteName.getText().toString(), item_id));
                                                    rwModel.setPiecePrice(RouteItemsSelUOMTableAdapter.getUomReturnPrice(item_id, VanLowerUOMId, customer_id, payment_type));


                                                    int Huomupc = Integer.parseInt(ReturnItemsTableAdapter.getHUomUPC(tvDelNoteName.getText().toString(), item_id));
                                                    int Luomupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_id, VanLowerUOMId));
                                                    double piecedisc = 0.0;
                                                    piecedisc = Double.parseDouble(tvDisc.getText().toString().trim());
                                                    int tot = (Huomupc * higheruomqty) +
                                                            (Luomupc * hloweruomqty);
                                                    Double Disc = tot * piecedisc;
                                                    rwModel.setDiscount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Disc));
                                                    Double subTotal = (Double.parseDouble(String.valueOf(higheruomqty)) * Double.parseDouble(ReturnItemsTableAdapter.getLUomPrice(tvDelNoteName.getText().toString(), item_id)) +
                                                            Double.parseDouble(String.valueOf(hloweruomqty)) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomReturnPrice(item_id, VanLowerUOMId, customer_id, payment_type)))
                                                            - Disc;
                                                    String SubTot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);
                                                    rwModel.setAmount(SubTot);
                                                    if (((higheruomqty <= higherQty) && (hloweruomqty <= lowerQty)) && ((Integer.parseInt(VanHigherUOMId) == Integer.parseInt(elgHUomId)) && (Integer.parseInt(VanLowerUOMId) == Integer.parseInt(elgLUomId)))) {
                                                        rwModel.setConfirmFlag("N");
                                                    } else {
                                                        rwModel.setConfirmFlag("Y");
                                                    }
                                                }

                                            } else if (elgHUomId.equals(VanLowerUOMId) && !elgLUomId.equals(VanLowerUOMId)) {

                                                if ((VanHigherUOMId.contains(elgHUomId) || VanHigherUOMId.contains("0")) && (VanHigherUOMId.contains(elgLUomId) || VanHigherUOMId.contains("0"))) {
                                                    rwModel.setCaseQty(String.valueOf(hloweruomqty));
                                                    rwModel.setPieceQty("0");
                                                    rwModel.setH_uom_name(ItemsUOMTableAdapter.getSingleUomName(VanLowerUOMId));
                                                    rwModel.setL_uom_name("");
                                                    rwModel.setH_uom_id(VanLowerUOMId);
                                                    rwModel.setL_uom_id("0");
                                                    rwModel.setCasePrice(ReturnItemsTableAdapter.getHUomPrice(tvDelNoteName.getText().toString(), item_id));
                                                    rwModel.setPiecePrice(ReturnItemsTableAdapter.getLUomPrice(tvDelNoteName.getText().toString(), item_id));

                                                    int Huomupc = Integer.parseInt(ReturnItemsTableAdapter.getHUomUPC(tvDelNoteName.getText().toString(), item_id));
                                                    int Luomupc = Integer.parseInt(ReturnItemsTableAdapter.getLUomUPC(tvDelNoteName.getText().toString(), item_id));
                                                    double piecedisc = 0.0;
                                                    piecedisc = Double.parseDouble(tvDisc.getText().toString().trim());
                                                    int tot = (Huomupc * hloweruomqty) +
                                                            (Luomupc * 0);
                                                    Double Disc = tot * piecedisc;
                                                    rwModel.setDiscount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Disc));
                                                    Double subTotal = (Double.parseDouble(String.valueOf(hloweruomqty)) * Double.parseDouble(ReturnItemsTableAdapter.getHUomPrice(tvDelNoteName.getText().toString(), item_id)) +
                                                            Double.parseDouble(String.valueOf(0)) * Double.parseDouble(ReturnItemsTableAdapter.getLUomPrice(tvDelNoteName.getText().toString(), item_id)))
                                                            - Disc;
                                                    String SubTot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);
                                                    rwModel.setAmount(SubTot);
                                                    if (((hloweruomqty <= higherQty) && (0 <= lowerQty)) && ((Integer.parseInt(VanLowerUOMId) == Integer.parseInt(elgHUomId)) || (Integer.parseInt(VanLowerUOMId) == Integer.parseInt(elgLUomId)))) {
                                                        rwModel.setConfirmFlag("N");
                                                    } else {
                                                        rwModel.setConfirmFlag("Y");
                                                    }
                                                } else {

                                                    rwModel.setCaseQty(String.valueOf(higheruomqty));
                                                    rwModel.setPieceQty(String.valueOf(hloweruomqty));
                                                    rwModel.setH_uom_name(ItemsUOMTableAdapter.getSingleUomName(VanHigherUOMId));
                                                    rwModel.setL_uom_name(ItemsUOMTableAdapter.getSingleUomName(VanLowerUOMId));
                                                    rwModel.setH_uom_id(VanHigherUOMId);
                                                    rwModel.setL_uom_id(VanLowerUOMId);
                                                    rwModel.setCasePrice(RouteItemsSelUOMTableAdapter.getUomReturnPrice(item_id, VanHigherUOMId, customer_id, payment_type));
                                                    rwModel.setPiecePrice(ReturnItemsTableAdapter.getHUomPrice(tvDelNoteName.getText().toString(), item_id));

                                                    int Huomupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_id, VanHigherUOMId));
                                                    int Luomupc = Integer.parseInt(ReturnItemsTableAdapter.getLUomUPC(tvDelNoteName.getText().toString(), item_id));
                                                    double piecedisc = 0.0;
                                                    piecedisc = Double.parseDouble(tvDisc.getText().toString().trim());
                                                    int tot = (Huomupc * higheruomqty) +
                                                            (Luomupc * hloweruomqty);
                                                    Double Disc = tot * piecedisc;
                                                    rwModel.setDiscount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Disc));
                                                    Double subTotal = (Double.parseDouble(String.valueOf(higheruomqty)) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomReturnPrice(item_id, VanHigherUOMId, customer_id, payment_type)) +
                                                            Double.parseDouble(String.valueOf(hloweruomqty)) * Double.parseDouble(ReturnItemsTableAdapter.getHUomPrice(tvDelNoteName.getText().toString(), item_id)))
                                                            - Disc;
                                                    String SubTot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);
                                                    rwModel.setAmount(SubTot);
                                                    if (((higheruomqty <= higherQty) && (hloweruomqty <= lowerQty)) && ((Integer.parseInt(VanHigherUOMId) == Integer.parseInt(elgHUomId)) && (Integer.parseInt(VanLowerUOMId) == Integer.parseInt(elgLUomId)))) {
                                                        rwModel.setConfirmFlag("N");
                                                    } else {
                                                        rwModel.setConfirmFlag("Y");
                                                    }
                                                }

                                            } else if (elgHUomId.equals(VanHigherUOMId) && !elgLUomId.equals(VanLowerUOMId)) {

                                                rwModel.setCaseQty(String.valueOf(higheruomqty));
                                                rwModel.setPieceQty(String.valueOf(hloweruomqty));
                                                rwModel.setH_uom_name(ItemsUOMTableAdapter.getSingleUomName(VanHigherUOMId));
                                                rwModel.setL_uom_name(ItemsUOMTableAdapter.getSingleUomName(VanLowerUOMId));
                                                rwModel.setH_uom_id(VanHigherUOMId);
                                                rwModel.setL_uom_id(VanLowerUOMId);
                                                rwModel.setCasePrice(ReturnItemsTableAdapter.getHUomPrice(tvDelNoteName.getText().toString(), item_id));
                                                rwModel.setPiecePrice(RouteItemsSelUOMTableAdapter.getUomReturnPrice(item_id, VanLowerUOMId, customer_id, payment_type));


                                                int Huomupc = Integer.parseInt(ReturnItemsTableAdapter.getHUomUPC(tvDelNoteName.getText().toString(), item_id));
                                                int Luomupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_id, VanLowerUOMId));
                                                double piecedisc = 0.0;
                                                piecedisc = Double.parseDouble(tvDisc.getText().toString().trim());
                                                int tot = (Huomupc * higheruomqty) +
                                                        (Luomupc * hloweruomqty);
                                                Double Disc = tot * piecedisc;
                                                rwModel.setDiscount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Disc));
                                                Double subTotal = (Double.parseDouble(String.valueOf(higheruomqty)) * Double.parseDouble(ReturnItemsTableAdapter.getHUomPrice(tvDelNoteName.getText().toString(), item_id)) +
                                                        Double.parseDouble(String.valueOf(hloweruomqty)) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomReturnPrice(item_id, VanLowerUOMId, customer_id, payment_type)))
                                                        - Disc;
                                                String SubTot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);
                                                rwModel.setAmount(SubTot);
                                                if (((higheruomqty <= higherQty) && (hloweruomqty <= lowerQty)) && ((Integer.parseInt(VanHigherUOMId) == Integer.parseInt(elgHUomId)) && ((Integer.parseInt(VanLowerUOMId) == Integer.parseInt(elgLUomId)) || (Integer.parseInt(VanLowerUOMId) == 0)))) {
                                                    rwModel.setConfirmFlag("N");
                                                } else {
                                                    rwModel.setConfirmFlag("Y");
                                                }
                                            } else if (!elgHUomId.equals(VanHigherUOMId) && elgLUomId.equals(VanLowerUOMId)) {

                                                rwModel.setCaseQty(String.valueOf(higheruomqty));
                                                rwModel.setPieceQty(String.valueOf(hloweruomqty));
                                                rwModel.setH_uom_name(ItemsUOMTableAdapter.getSingleUomName(VanHigherUOMId));
                                                rwModel.setL_uom_name(ItemsUOMTableAdapter.getSingleUomName(VanLowerUOMId));
                                                rwModel.setH_uom_id(VanHigherUOMId);
                                                rwModel.setL_uom_id(VanLowerUOMId);
                                                rwModel.setCasePrice(RouteItemsSelUOMTableAdapter.getUomReturnPrice(item_id, VanHigherUOMId, customer_id, payment_type));
                                                rwModel.setPiecePrice(ReturnItemsTableAdapter.getLUomPrice(tvDelNoteName.getText().toString(), item_id));

                                                int Huomupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_id, VanHigherUOMId));
                                                int Luomupc = Integer.parseInt(ReturnItemsTableAdapter.getLUomUPC(tvDelNoteName.getText().toString(), item_id));
                                                double piecedisc = 0.0;
                                                piecedisc = Double.parseDouble(tvDisc.getText().toString().trim());
                                                int tot = (Huomupc * higheruomqty) +
                                                        (Luomupc * hloweruomqty);
                                                Double Disc = tot * piecedisc;
                                                rwModel.setDiscount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Disc));
                                                Double subTotal = (Double.parseDouble(String.valueOf(higheruomqty)) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomReturnPrice(item_id, VanHigherUOMId, customer_id, payment_type)) +
                                                        Double.parseDouble(String.valueOf(hloweruomqty)) * Double.parseDouble(ReturnItemsTableAdapter.getLUomPrice(tvDelNoteName.getText().toString(), item_id)))
                                                        - Disc;
                                                String SubTot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);
                                                rwModel.setAmount(SubTot);
                                                if (((higheruomqty <= higherQty) && (hloweruomqty <= lowerQty)) && (((Integer.parseInt(VanHigherUOMId) == Integer.parseInt(elgHUomId)) || (Integer.parseInt(VanHigherUOMId) == 0)) && (Integer.parseInt(VanLowerUOMId) == Integer.parseInt(elgLUomId)))) {
                                                    rwModel.setConfirmFlag("N");
                                                } else {
                                                    rwModel.setConfirmFlag("Y");
                                                }
                                            } else if (!elgHUomId.equals(VanHigherUOMId) && !elgLUomId.equals(VanLowerUOMId)) {

                                                rwModel.setCaseQty(String.valueOf(higheruomqty));
                                                rwModel.setPieceQty(String.valueOf(hloweruomqty));
                                                rwModel.setH_uom_name(ItemsUOMTableAdapter.getSingleUomName(VanHigherUOMId));
                                                rwModel.setL_uom_name(ItemsUOMTableAdapter.getSingleUomName(VanLowerUOMId));
                                                rwModel.setH_uom_id(VanHigherUOMId);
                                                rwModel.setL_uom_id(VanLowerUOMId);
                                                rwModel.setCasePrice(RouteItemsSelUOMTableAdapter.getUomReturnPrice(item_id, VanHigherUOMId, customer_id, payment_type));
                                                rwModel.setPiecePrice(RouteItemsSelUOMTableAdapter.getUomReturnPrice(item_id, VanLowerUOMId, customer_id, payment_type));

                                                int Huomupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_id, VanHigherUOMId));
                                                int Luomupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_id, VanLowerUOMId));
                                                double piecedisc = 0.0;
                                                piecedisc = Double.parseDouble(tvDisc.getText().toString().trim());
                                                int tot = (Huomupc * higheruomqty) +
                                                        (Luomupc * hloweruomqty);
                                                Double Disc = tot * piecedisc;
                                                rwModel.setDiscount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Disc));
                                                Double subTotal = (Double.parseDouble(String.valueOf(higheruomqty)) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomReturnPrice(item_id, VanHigherUOMId, customer_id, payment_type)) +
                                                        Double.parseDouble(String.valueOf(hloweruomqty)) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomReturnPrice(item_id, VanLowerUOMId, customer_id, payment_type)))
                                                        - Disc;
                                                String SubTot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);
                                                rwModel.setAmount(SubTot);
                                                if (((higheruomqty <= higherQty) && (hloweruomqty <= lowerQty)) && ((Integer.parseInt(VanHigherUOMId) == Integer.parseInt(elgHUomId)) && (Integer.parseInt(VanLowerUOMId) == Integer.parseInt(elgLUomId)))) {
                                                    rwModel.setConfirmFlag("N");
                                                } else {
                                                    rwModel.setConfirmFlag("Y");
                                                }
                                            }

                                        }
                                    }else {
                                        OldHQtyDb = Double.parseDouble(InvoiceDetailTableAdapter.GetTransgetHUomQty(delNoteName, item_id));
                                        OldLQtyDb = Double.parseDouble(InvoiceDetailTableAdapter.GetTransgetLUomQty(delNoteName, item_id));



                                        retHQtyDb = Double.parseDouble(SalesTransactionDetailTableAdapter.GetHRetUomQty(item_id, delNoteName));
                                        retLQtyDb = Double.parseDouble(SalesTransactionDetailTableAdapter.GetLRetUomQty(item_id, delNoteName));

                                        higherQtyDb = Double.parseDouble(ReturnItemsTableAdapter.getRetHUomQty(tvDelNoteName.getText().toString(), item_id));
                                        lowerQtyDb = Double.parseDouble(ReturnItemsTableAdapter.getRetLUomQty(tvDelNoteName.getText().toString(), item_id));

                                        elgHUomIdDb = ReturnItemsTableAdapter.getHUomID(tvDelNoteName.getText().toString(), item_id);
                                        elgLUomIdDb = ReturnItemsTableAdapter.getLUomID(tvDelNoteName.getText().toString(), item_id);


                                        elgHUppcDb = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_id, elgHUomIdDb));
                                        elgLUppcDb = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_id, elgLUomIdDb));

                                        totalElgQtyDb = (higherQtyDb * elgHUppcDb) + (lowerQtyDb * elgLUppcDb);

                                        retHTempQtyDb = Double.parseDouble(TempRestrictedReturnTableAdapter.GetHRetUomQtyNew(item_id, tvDelNoteName.getText().toString()));
                                        retLTempQtyDb = Double.parseDouble(TempRestrictedReturnTableAdapter.GetLRetUomQtyNew(item_id, tvDelNoteName.getText().toString()));

                                        String retTempHUomIdDb = TempRestrictedReturnTableAdapter.getUomHIDFromCode(item_id, tvDelNoteName.getText().toString());
                                        String retTempLUomIdDb = TempRestrictedReturnTableAdapter.getLUomIDFromCode(item_id, tvDelNoteName.getText().toString());

                                        double retHUppcDb = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_id, retTempHUomIdDb));
                                        double retLUppcDb = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_id, retTempLUomIdDb));

                                        totalTempQtyDb = (retHTempQtyDb * retHUppcDb) + (retLTempQtyDb * retLUppcDb);

                                        double batchUomUPc = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_id, batchUomId));
                                        double enteredQty = toDouble(etBatchQtyReturn.getText().toString().trim());
                                        batchTotalQtyDb = enteredQty * batchUomUPc;

                                        totalAllQtyDb = totalTempQtyDb + batchTotalQtyDb;

                                        intFinalCaseQtyDb = higherQtyDb - OldHQtyDb - retHQtyDb;
                                        intFinalPieceQtyDb = lowerQtyDb - OldLQtyDb - retLQtyDb;

                                        rwModel.setEcaseqty(String.valueOf(intFinalCaseQtyDb));
                                        rwModel.setEpieceqty(String.valueOf(intFinalPieceQtyDb));
//
                                        ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();

                                        uomList.clear();
                                        uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(item_id));

                                        String[] returnArrayH = getQtyDistributionDb(uomList, String.valueOf(totalAllQtyDb));
                                        double higheruomqty = Double.parseDouble(returnArrayH[1]);
                                        String VanHigherUOMname = returnArrayH[3];
                                        String VanHigherUOMId = returnArrayH[0];

                                        String[] returnArrayL = getLQtyDistributionDb(uomList, returnArrayH[2]);
                                        double hloweruomqty = Double.parseDouble(returnArrayL[1]);
                                        String VanLowerUOMname = returnArrayL[3];
                                        String VanLowerUOMId = returnArrayL[0];

                                        String HuomName = ReturnItemsTableAdapter.getHUom(delNoteName, item_id);
                                        String LuomName = ReturnItemsTableAdapter.getLUom(delNoteName, item_id);
                                        String HuomID = ReturnItemsTableAdapter.getHUomID(delNoteName, item_id);
                                        String LuomID = ReturnItemsTableAdapter.getLUomID(delNoteName, item_id);

//                                    if (totalAllQtyDb == totalElgQtyDb) {
                                        rwModel.setCaseQty(String.valueOf(higheruomqty));
                                        rwModel.setPieceQty("0");
                                        rwModel.setH_uom_id(HuomID);
                                        rwModel.setL_uom_id("0");
                                        rwModel.setH_uom_name(HuomName);
                                        rwModel.setL_uom_name("");
                                        rwModel.setCasePrice(ReturnItemsTableAdapter.getHUomPrice(tvDelNoteName.getText().toString(), item_id));
                                        rwModel.setPiecePrice(ReturnItemsTableAdapter.getLUomPrice(tvDelNoteName.getText().toString(), item_id));
                                        double caseQty = Double.parseDouble(TempRestrictedReturnTableAdapter.getCaseQtyKg(item_id, tvDelNoteName.getText().toString(), PageName, "S"));

                                        double tot = (elgHUppcDb * (caseQty + toDouble(etBatchQtyReturn.getText().toString()))) +
                                                (elgLUppcDb * 0);
                                        Double Disc = tot * Double.parseDouble(tvDisc.getText().toString().trim());
                                        rwModel.setDiscount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Disc));
                                        Double subTotal = (caseQty + toDouble(etBatchQtyReturn.getText().toString())) * Double.parseDouble(ReturnItemsTableAdapter.getHUomPrice(tvDelNoteName.getText().toString(), item_id)) +
                                                Double.parseDouble(etPcRtnQty.getText().toString().trim()) * Double.parseDouble(ReturnItemsTableAdapter.getLUomPrice(tvDelNoteName.getText().toString(), item_id))
                                                - Disc;
                                        String SubTot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);
                                        rwModel.setAmount(SubTot);
                                        rwModel.setDiscount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Disc));
                                        if (((higheruomqty <= higherQtyDb)) && ((Integer.parseInt(VanHigherUOMId) == Integer.parseInt(elgHUomIdDb)))) {
                                            rwModel.setConfirmFlag("N");
                                        } else {
                                            rwModel.setConfirmFlag("Y");
                                        }

                                    }
                                }



                                int itmIdM = TempRestrictedReturnTableAdapter.IsItemExits(item_id,tvDelNoteName.getText().toString(),PageName,"M");

                                if(itmIdM == 0) {
                                    int itmId = TempRestrictedReturnTableAdapter.IsItemExits(item_id, tvDelNoteName.getText().toString(), PageName, "S");
                                    if (itmId == 0) {
                                        TempRestrictedReturnTableAdapter.insertReturnDetail(rwModel, PageName, "S");
                                    } else {
                                        String prnTrnId = SalID + "0" + tvPrm_Id.getText().toString().trim();
                                        if(weighingItem.equals("Y")) {
//                                        double batchQty = TempRestrictedReturnTableAdapter.getTotQtyDb(item_id, tvDelNoteName.getText().toString(), PageName, "S");
                                            double caseQty = Double.parseDouble(TempRestrictedReturnTableAdapter.getCaseQtyKg(item_id, tvDelNoteName.getText().toString(), PageName, "S"));

                                            double totalQty = caseQty + toDouble(etBatchQtyReturn.getText().toString().trim());
//                                        TempRestrictedReturnTableAdapter.updateNewBatchQty(item_id, String.valueOf(totalQty), tvDelNoteName.getText().toString(), PageName, prnTrnId, tvPrm_Id.getText().toString().trim(), "S");
                                            TempRestrictedReturnTableAdapter.updateQtyWithFlag(item_id,String.valueOf(totalQty),"0",tvElg_H_uom_id.getText().toString(),"0",rwModel.getCasePrice(),rwModel.getPiecePrice(),rwModel.getDiscount(),rwModel.getAmount(),rwModel.getConfirmFlag(),tvDelNoteName.getText().toString(),PageName,prnTrnId,tvPrm_Id.getText().toString().trim(),"S");
                                        }else {
//                                        int batchQty = TempRestrictedReturnTableAdapter.getTotQty(item_id, tvDelNoteName.getText().toString(), PageName, "S");
//                                        int totalQty = batchQty + Integer.parseInt(etCsRtnQty.getText().toString().trim());
//                                        TempRestrictedReturnTableAdapter.updateNewBatchQty(item_id, String.valueOf(totalQty), tvDelNoteName.getText().toString(), PageName, prnTrnId, tvPrm_Id.getText().toString().trim(), "S");
                                            int batchQty = TempRestrictedReturnTableAdapter.getTotQty(item_id,tvDelNoteName.getText().toString(),PageName,"S");
                                            int totalQty = batchQty + Integer.parseInt(etCsRtnQty.getText().toString().trim());
                                            TempRestrictedReturnTableAdapter.updateQtyWithFlag(item_id,rwModel.getCaseQty(),rwModel.getPieceQty(),rwModel.getH_uom_id(),rwModel.getL_uom_id(),rwModel.getCasePrice(),rwModel.getPiecePrice(),rwModel.getDiscount(),rwModel.getAmount(),rwModel.getConfirmFlag(),tvDelNoteName.getText().toString(),PageName,prnTrnId,tvPrm_Id.getText().toString().trim(),"S");
                                        }

                                    }
                                    if (spec.equals("Y")) {
                                        int existPrmId = SalesPromoAssignItemsTableAdapter.exitsSalID(SalID, tvPrm_Id.getText().toString().trim());
                                        String prmId = "0";
                                        int promomid = 0;
                                        if(existPrmId !=0){
                                            promomid = Integer.parseInt(tvPrm_Id.getText().toString().trim());
                                            prmId = SalID + "0" + String.valueOf(promomid);
                                        }else {
                                            prmId = "0";
                                        }
                                        String salId = RestrictedReturnBatchDataTableAdapter.getSalId(tvDelNoteName.getText().toString(), item_id, batchCode);
                                        int isBatchCode = TempRestrictedReturnBatchTableAdapter.IsItemExits(item_id, tvDelNoteName.getText().toString(), batchCode);
                                        if (isBatchCode == 0) {
                                            TempRestrictedReturnBatchTableAdapter.insertReturnBatchDataSales(item_id, batchCode, batchDate, etBatchQtyReturn.getText().toString().trim(), batchElgQty, batchUomId, customer_id, tvDelNoteName.getText().toString(), PageName, salId, delNoteId, "N",prmId,String.valueOf(promomid),weighingItem);
                                        } else {
                                            if ((weighingItem.equals("Y"))) {
                                                double batchQty = TempRestrictedReturnBatchTableAdapter.getBatchQtyDb(item_id, tvDelNoteName.getText().toString(), batchCode);
                                                double totalQty = batchQty + toDouble(etBatchQtyReturn.getText().toString().trim());
                                                TempRestrictedReturnBatchTableAdapter.updateBatchQty(item_id, String.valueOf(totalQty), tvDelNoteName.getText().toString(), batchCode);
                                            }else {
                                                int batchQty = TempRestrictedReturnBatchTableAdapter.getBatchQty(item_id, tvDelNoteName.getText().toString(), batchCode);
                                                int totalQty = batchQty + Integer.parseInt(etBatchQtyReturn.getText().toString().trim());
                                                TempRestrictedReturnBatchTableAdapter.updateBatchQty(item_id, String.valueOf(totalQty), tvDelNoteName.getText().toString(), batchCode);
                                            }
                                        }

                                        TempRestrictedReturnBatchTableAdapter.updateBatchFlag("Y", item_id, tvDelNoteName.getText().toString(), "Y", batchCode);
                                    }
                                    getItemdata();



                                    String approvalString = "";
                                    String batchApprovalString = "";

                                    boolean hasRestrictedReturn = (LoginSharedPref.getRotRestrictedReturnApproval().contains("GR") && PageName.equals("GR")) ||
                                            (LoginSharedPref.getRotRestrictedReturnApproval().contains("BR") && PageName.equals("BR"));
                                    boolean hasBatchEdit = (LoginSharedPref.getRotEnablebatchitemeditApproval().contains("GR") && PageName.equals("GR")) ||
                                            (LoginSharedPref.getRotEnablebatchitemeditApproval().contains("BR") && PageName.equals("BR"));

                                    if (hasRestrictedReturn) {
                                        approvalString = "R";
                                    }
                                    if (hasBatchEdit) {
                                        batchApprovalString = "B";
                                    }
                                    int manualCount = TempRestrictedReturnBatchTableAdapter.IsManualaBtchExists(PageName,"M");
                                    int manualApprovalStatus = TempRestrictedReturnBatchTableAdapter.getNullOrEmptyApprovalStatusCount("M","Y",PageName);

                                    int returnCount = TempRestrictedReturnTableAdapter.IsExists();
                                    int getNullOrEmptyApprovalStatusCount = TempRestrictedReturnTableAdapter.getNullOrEmptyApprovalStatusCount(PageName);
                                    int normalApprovalStatus = TempRestrictedReturnBatchTableAdapter.getNullOrEmptyApprovalNormalCountSerial("N",tvDelNoteName.getText().toString(),PageName);

                                    if(spec.equals("N")) {
                                        if ((approvalString.equals("R") && returnCount > 0 && getNullOrEmptyApprovalStatusCount > 0) || batchApprovalString.equals("B") && manualCount > 0 && manualApprovalStatus > 0) {
                                            btnProceed.setText(getResources().getString(R.string.send_for_approval));
                                        } else {
                                            btnProceed.setText(getResources().getString(R.string.proceed));
                                        }
                                    }else {
                                        if ((approvalString.equals("R") && returnCount > 0 && normalApprovalStatus > 0) || batchApprovalString.equals("B") && manualCount > 0 && manualApprovalStatus > 0) {
                                            btnProceed.setText(getResources().getString(R.string.send_for_approval));
                                        } else {
                                            btnProceed.setText(getResources().getString(R.string.proceed));
                                        }
                                    }
//                                if((spec.equals("Y") && rwModel.getConfirmFlag().equals("N"))){
                                    if (exist != 0 && newEQty > 0) {
                                        String value = String.valueOf((int) newEQty);
                                        Intent intent = new Intent(ReturnActivity.this, ReturnPromotionActivity.class);
                                        intent.putExtra("customer_id", customer_id);
                                        intent.putExtra("transaction_id", transaction_id);
                                        intent.putExtra("sal_id", SalID);
                                        intent.putExtra("newEQty", value);
                                        intent.putExtra("prm_id", tvPrm_Id.getText().toString().trim());
                                        intent.putExtra("item_id", item_id);
                                        intent.putExtra("weighingItem", weighingItem);
                                        intent.putExtra("inv_no", tvDelNoteName.getText().toString());
                                        intent.putExtra("rsnid", reasonList.get(reasonSpinner.getSelectedItemPosition()).getId());
                                        intent.putExtra("rsn", reasonList.get(reasonSpinner.getSelectedItemPosition()).getName());
                                        if (PageName.equals("GR")) {
                                            intent.putExtra("PageName", "GR");
                                        } else {
                                            intent.putExtra("PageName", "BR");
                                        }
                                        startActivity(intent);
                                        //finish();
                                    }

                                    item_id = "0";
                                    item_name = getString(R.string.select_item);
                                    tvItemName.setText(item_name);
                                    batchCode = getString(R.string.select_batch);;
                                    spec ="";
                                    weighingItem ="";
                                    batchElgQty ="0";
                                    batchUom="";
                                    batchUomId="0";
                                    slbSalId="0";
                                    salId="0";
                                    invDate="";
                                    if(spec.equals("")){
                                        cvBatch.setVisibility(View.GONE);
                                        rlBatchElgLayout.setVisibility(View.INVISIBLE);
                                        libatchReturn.setVisibility(View.INVISIBLE);
                                        liTotalElgQty.setVisibility(View.GONE);
                                    }
                                    tvSelectBatch.setText(batchCode);
                                    reasonSpinner.setSelection(0);
                                    tvDelNoteName.setText(getText(R.string.select_delivery_note));
                                    priceCalculation(0);
                                    etCsRtnQty.clearFocus();
                                    tvCsElgQty.setText("0");
                                    tvPcElgQty.setText("0");

                                    etCsRtnQty.setText("");
                                    etBatchQtyReturn.setText("");

                                    etPcRtnQty.setText("");
                                    tvElg_batch_uom_id.setText("");
                                    tvElg_batch_uom.setText("");
                                    tvRetBatchUom.setText("");
                                    tvRet_batch_uom_id.setText("");
                                    tvElg_H_uom.setText("");
                                    tvElg_L_uom.setText("");
                                    tvRet_H_uom.setText("");
                                    tvRet_L_uom.setText("");
                                    tvRet_H_uom_id.setText("");
                                    tvRet_L_uom_id.setText("");
                                    tvElg_H_uom_id.setText("");
                                    tvElg_L_uom_id.setText("");
                                    removeExistingImage();
                                    // tvTotalAmt.setText("0.00");
                                    tvTotalAmt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble("0")));

                                    delNoteId = "0";
                                    delNoteName = "";
                                    inv_date = "";
                                    etCsRtnQty.setEnabled(false);
                                    etCsRtnQty.setAlpha(1.0f);
                                    etPcRtnQty.setEnabled(false);
                                    etPcRtnQty.setAlpha(1.0f);
                                    tvPcElgQty.setAlpha(1.0f);
                                    rlLowerSection.setAlpha(1.0f);
                                    rlNobatchElg.setAlpha(1.0f);

                                    etPcRtnQty.setVisibility(View.VISIBLE);
                                    tvPcElgQty.setVisibility(View.VISIBLE);
                                    tvElg_L_uom.setVisibility(View.VISIBLE);
                                    rlLowerSection.setVisibility(View.VISIBLE);
                                    tvTotalAmountDivider.setVisibility(View.VISIBLE);
                                    rlNobatchElg.setVisibility(View.VISIBLE);
                                    tvTotalAmt.setVisibility(View.VISIBLE);
                                    tvTotalAmountLabel.setVisibility(View.VISIBLE);
                                }else {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Already_add_this_item), getResources().getString(R.string.ok), "", "alert");
                                }
                            } else {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Already_add_this_item), getResources().getString(R.string.ok), "", "alert");

                            }
                        }


                        else {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Already_add_this_item), getResources().getString(R.string.ok), "", "alert");

                        }
                    }
                }


            });
            btnAddBatch.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (validating()) {
                        String enabledItemRepeatInvoice = CustomerTableAdapter.getResRetnInvoice(customer_id);

                        if (isItemInvoiceExists(item_id, tvDelNoteName.getText().toString()) && enabledItemRepeatInvoice.equals("Y")) {
                            // Show the alert since the item is already added against another invoice
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Item_already_added_against_one_invoice), getResources().getString(R.string.ok), "", "alert");

                        } else {

                            if (!isExists(item_id, tvDelNoteName.getText().toString())) {
                                if (Integer.parseInt(pKey) > 0) {
                                    flag = "1";
                                }
                                if (Integer.parseInt(pKey) > 0) {
                                    flag = "1";
                                }
                                if (etCsRtnQty.getText().toString().trim().equals("")) {
                                    etCsRtnQty.setText("0");
                                }
                                if (etPcRtnQty.getText().toString().trim().equals("") || etPcRtnQty.getText().toString().trim().isEmpty()) {
                                    etPcRtnQty.setText("0");
                                }
                                Double totdiscamt = 0.0;
                                if (!isExists(item_id, tvDelNoteName.getText().toString())) {

                                    RestrictedReturnBatchDataTableAdapter.update_Total_qty("0", item_id, tvDelNoteName.getText().toString());

                                    String imagePath = null;
                                    if (chequeImageBitmap != null) {
                                        imagePath = saveImageToFile(chequeImageBitmap);
                                    }
                                    Intent intent = new Intent(ReturnActivity.this, RestrictedReturnBatchActivity.class);
                                    if (imagePath != null) {
                                        intent.putExtra("imageFilePath", imagePath);
                                    } else {
                                        intent.putExtra("imageFilePath", "");
                                    }
                                    intent.putExtra("ItemId", item_id);
                                    intent.putExtra("delNoteId", delNoteId);
//                          intent.putExtra("ItemCode", model.getItemCode());
                                    intent.putExtra("ItemName", item_name);
                                    intent.putExtra("retType", retType);
                                    intent.putExtra("delNumber", tvDelNoteName.getText().toString());
                                    intent.putExtra("prmId", tvPrm_Id.getText().toString().trim());
                                    intent.putExtra("Disc", tvDisc.getText().toString().trim());
                                    int Huomupc = Integer.parseInt(ReturnItemsTableAdapter.getHUomUPC(tvDelNoteName.getText().toString(), item_id));
                                    int Luomupc = Integer.parseInt(ReturnItemsTableAdapter.getLUomUPC(tvDelNoteName.getText().toString(), item_id));
                                    if (etPcRtnQty.getText().length() > 0) {
                                        intent.putExtra("reqLQty", etPcRtnQty.getText().toString().trim());
                                        intent.putExtra("reqLuomId", tvRet_L_uom_id.getText().toString().trim());
                                        intent.putExtra("reqLuomName", tvRet_L_uom.getText().toString().trim());
                                        intent.putExtra("reqLuomUpc", String.valueOf(Luomupc));
                                    } else {
                                        intent.putExtra("reqLQty", "0");
                                        intent.putExtra("reqLuomId", "0");
                                        intent.putExtra("reqLuomName", "");
                                        intent.putExtra("reqLuomUpc", "0");
                                    }

                                    intent.putExtra("pieceElgQty", tvPcElgQty.getText().toString().trim());
                                    intent.putExtra("caseElgQty", tvCsElgQty.getText().toString().trim());
                                    intent.putExtra("reqHuom", tvRet_H_uom_id.getText().toString().trim());
                                    intent.putExtra("reqHuomName", tvRet_H_uom.getText().toString().trim());
                                    intent.putExtra("reqHuomUPC", String.valueOf(Huomupc));
                                    intent.putExtra("reqLuomUPC", String.valueOf(Luomupc));
                                    intent.putExtra("reqHQty", etCsRtnQty.getText().toString().trim());
                                    intent.putExtra("customer_id", customer_id);
                                    intent.putExtra("payment_type", payment_type);
                                    intent.putExtra("reasonName", reasonList.get(reasonSpinner.getSelectedItemPosition()).getName());
                                    intent.putExtra("reasonId", reasonList.get(reasonSpinner.getSelectedItemPosition()).getId());
                                    intent.putExtra("higherReturnPrice", ReturnItemsTableAdapter.getHUomPrice(tvDelNoteName.getText().toString(), item_id));
                                    intent.putExtra("lowerReturnPrice", ReturnItemsTableAdapter.getLUomPrice(tvDelNoteName.getText().toString(), item_id));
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

                }
            });

            btnAddSerial.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (validating()) {
                        String enabledItemRepeatInvoice = CustomerTableAdapter.getResRetnInvoice(customer_id);

                        if (isItemInvoiceExists(item_id, tvDelNoteName.getText().toString()) && enabledItemRepeatInvoice.equals("Y")) {
                            // Show the alert since the item is already added against another invoice
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Item_already_added_against_one_invoice), getResources().getString(R.string.ok), "", "alert");

                        } else {

                            if (!isExists(item_id, tvDelNoteName.getText().toString())) {
                                if (Integer.parseInt(pKey) > 0) {
                                    flag = "1";
                                }
                                if (Integer.parseInt(pKey) > 0) {
                                    flag = "1";
                                }
                                if (etCsRtnQty.getText().toString().trim().equals("")) {
                                    etCsRtnQty.setText("0");
                                }
                                if (etPcRtnQty.getText().toString().trim().equals("") || etPcRtnQty.getText().toString().trim().isEmpty()) {
                                    etPcRtnQty.setText("0");
                                }
                                Double totdiscamt = 0.0;
                                if (!isExists(item_id, tvDelNoteName.getText().toString())) {

                                    RestrictedReturnBatchDataTableAdapter.update_Total_qty("0", item_id, tvDelNoteName.getText().toString());

                                    String imagePath = null;
                                    if (chequeImageBitmap != null) {
                                        imagePath = saveImageToFile(chequeImageBitmap);
                                    }
                                    Intent intent = new Intent(ReturnActivity.this, RestrictedReturnSerialActivity.class);
                                    if (imagePath != null) {
                                        intent.putExtra("imageFilePath", imagePath);
                                    } else {
                                        intent.putExtra("imageFilePath", "");
                                    }
                                    intent.putExtra("ItemId", item_id);
                                    intent.putExtra("delNoteId", delNoteId);
//                          intent.putExtra("ItemCode", model.getItemCode());
                                    intent.putExtra("ItemName", item_name);
                                    intent.putExtra("retType", retType);
                                    intent.putExtra("delNumber", tvDelNoteName.getText().toString());
                                    intent.putExtra("prmId", tvPrm_Id.getText().toString().trim());
                                    intent.putExtra("Disc", tvDisc.getText().toString().trim());
                                    int Huomupc = Integer.parseInt(ReturnItemsTableAdapter.getHUomUPC(tvDelNoteName.getText().toString(), item_id));
                                    int Luomupc = Integer.parseInt(ReturnItemsTableAdapter.getLUomUPC(tvDelNoteName.getText().toString(), item_id));
                                    String LowerRtnQty = etPcRtnQty.getText().toString().trim();
                                    if (Integer.parseInt(LowerRtnQty)> 0) {
                                        intent.putExtra("reqLQty", etPcRtnQty.getText().toString().trim());
                                        intent.putExtra("reqLuomId", tvRet_L_uom_id.getText().toString().trim());
                                        intent.putExtra("reqLuomName", tvRet_L_uom.getText().toString().trim());
                                        intent.putExtra("reqLuomUpc", String.valueOf(Luomupc));
                                    } else {
                                        intent.putExtra("reqLQty", "0");
                                        intent.putExtra("reqLuomId", "0");
                                        intent.putExtra("reqLuomName", "");
                                        intent.putExtra("reqLuomUpc", "0");
                                    }

                                    intent.putExtra("pieceElgQty", tvPcElgQty.getText().toString().trim());
                                    intent.putExtra("caseElgQty", tvCsElgQty.getText().toString().trim());
                                    intent.putExtra("reqHuom", tvRet_H_uom_id.getText().toString().trim());
                                    intent.putExtra("reqHuomName", tvRet_H_uom.getText().toString().trim());
                                    intent.putExtra("reqHuomUPC", String.valueOf(Huomupc));
                                    intent.putExtra("reqLuomUPC", String.valueOf(Luomupc));
                                    intent.putExtra("reqHQty", etCsRtnQty.getText().toString().trim());
                                    intent.putExtra("customer_id", customer_id);
                                    intent.putExtra("payment_type", payment_type);
                                    int existPrmId = SalesPromoAssignItemsTableAdapter.exitsSalID(delNoteId, tvPrm_Id.getText().toString().trim());
                                    String prn_trn_Id = "0";
                                    if(existPrmId !=0){
                                        String prm = tvPrm_Id.getText().toString().trim();
                                        prn_trn_Id = delNoteId + "0" + prm;
                                    }else {
                                        prn_trn_Id = "0";
                                    }
                                    intent.putExtra("reasonName", reasonList.get(reasonSpinner.getSelectedItemPosition()).getName());
                                    intent.putExtra("reasonId", reasonList.get(reasonSpinner.getSelectedItemPosition()).getId());
                                    intent.putExtra("higherReturnPrice", ReturnItemsTableAdapter.getHUomPrice(tvDelNoteName.getText().toString(), item_id));
                                    intent.putExtra("lowerReturnPrice", ReturnItemsTableAdapter.getLUomPrice(tvDelNoteName.getText().toString(), item_id));
                                    intent.putExtra("page", "returnHome");
                                    intent.putExtra("PageName", PageName);
                                    intent.putExtra("prn_trn_Id", prn_trn_Id);
                                    intent.putExtra("spec", spec);
                                    intent.putExtra("weighingItem", weighingItem);
                                    startActivityForResult(intent, 4);
                                }
                            } else {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Already_add_this_item), getResources().getString(R.string.ok), "", "alert");

                            }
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
                            tvDelNoteName.setText(getText(R.string.select_delivery_note));
                            priceCalculation(0);
                            etCsRtnQty.clearFocus();

                            tvCsElgQty.setText("0");
                            tvPcElgQty.setText("0");

                            etCsRtnQty.setText("0");

                            etPcRtnQty.setText("0");
                            tvElg_H_uom.setText("");
                            tvElg_L_uom.setText("");
                            tvRet_H_uom.setText("");
                            tvRet_L_uom.setText("");
                            tvRet_H_uom_id.setText("");
                            tvRet_L_uom_id.setText("");
                            tvElg_H_uom_id.setText("");
                            tvElg_L_uom_id.setText("");
                            delNoteId = "0";
                            delNoteName = "";
                            inv_date="";
                            etCsRtnQty.setEnabled(false);
                            etPcRtnQty.setEnabled(false);
//                        setSpinnerDeliveryNote(item_id);
                        }
                    }
                    if (action.equals("rework_del_note")) {
                        delNoteId = intent.getStringExtra("del_id");
                        //  inv_date = intent.getStringExtra("inv_date");

                        delNoteName = intent.getStringExtra("del_note_name");
                        spec = intent.getStringExtra("spec");
                        weighingItem = intent.getStringExtra("weighingItem");
                        if(spec.equals("Y")){
                            batchElgQty = intent.getStringExtra("elgQty");
                            batchUom = intent.getStringExtra("uom");
                            batchUomId = intent.getStringExtra("batchUomId");
                            slbSalId = intent.getStringExtra("slbSalId");
                            invDate = intent.getStringExtra("invDate");
                            batchCode = intent.getStringExtra("batchCode");
                            batchDate = intent.getStringExtra("batchDate");
                        }

                        tvDelNoteName.setText(delNoteName);

//                    try {


                        if(spec.equals("Y")){
                            String type = "";
                            if (String.valueOf(PageName).toString().trim().equals("GR")) {
                                type = "BR";
                            } else {
                                type = "GR";
                            }
                            if(weighingItem.equals("Y")) {

                                double OldHQty = 0, OldLQty = 0, retHQty = 0, retLQty = 0, newCQty = 0, newPQty = 0, retHTempQty = 0, retLTempQty = 0, newQty = 0, intupc = 0, intFinalQty = 0, intFinalCaseQty = 0, intFinalPieceQty = 0;
                                String oldHUomId = "0",oldLUomId ="0", retHUomId = "0", retLUomId = "0" ,retTempHUomId = "0",retTempLUomId = "0", newCHUomId = "0" , newCLUomId = "0";
                                double totalOldQty = 0,totalRetQty = 0,totalTempQty = 0 ,newTotalQty = 0,totalElgQty = 0;

                                OldHQty = Double.parseDouble(InvoiceDetailTableAdapter.GetTransgetHUomQty(delNoteName, item_id));
                                OldLQty = Double.parseDouble(InvoiceDetailTableAdapter.GetTransgetLUomQty(delNoteName, item_id));
                                oldHUomId = InvoiceDetailTableAdapter.getUomHIDFromCode(item_id,delNoteName);
                                oldLUomId = InvoiceDetailTableAdapter.getLUomIDFromCode(item_id,delNoteName);

                                totalOldQty = (OldHQty * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_id, oldHUomId))) + (OldLQty * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_id, oldLUomId)));


                                retHQty = Double.parseDouble(SalesTransactionDetailTableAdapter.GetHRetUomQty(item_id, delNoteName));
                                retLQty = Double.parseDouble(SalesTransactionDetailTableAdapter.GetLRetUomQty(item_id, delNoteName));
                                retHUomId = SalesTransactionDetailTableAdapter.getUomHIDFromCode(item_id,delNoteName);
                                retLUomId = SalesTransactionDetailTableAdapter.getLUomIDFromCode(item_id,delNoteName);

                                totalRetQty = (retHQty * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_id, retHUomId))) + (retLQty * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_id, retLUomId)));


                                retHTempQty = Double.parseDouble(TempRestrictedReturnTableAdapter.GetHRetUomQty(item_id, delNoteName, "S"));
                                retLTempQty = Double.parseDouble(TempRestrictedReturnTableAdapter.GetLRetUomQty(item_id, delNoteName, "S"));
                                retTempHUomId = TempRestrictedReturnTableAdapter.getUomHIDFromCode(item_id,delNoteName);
                                retTempLUomId = TempRestrictedReturnTableAdapter.getLUomIDFromCode(item_id,delNoteName);

                                totalTempQty = (retHTempQty * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_id, retTempHUomId))) + (retLTempQty * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_id, retTempLUomId)));


                                newCQty = Double.parseDouble(ReturnItemsTableAdapter.getRetHUomQty(delNoteName, item_id));
                                newPQty = Double.parseDouble(ReturnItemsTableAdapter.getRetLUomQty(delNoteName, item_id));
                                newCHUomId = ReturnItemsTableAdapter.getHUomID(delNoteName, item_id);
                                newCLUomId = ReturnItemsTableAdapter.getLUomID(delNoteName, item_id);

                                newTotalQty = (newCQty * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_id, newCHUomId))) + (newPQty * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_id, newCLUomId))) ;



//                                intFinalCaseQty = newCQty - retHTempQty - retHQty - OldHQty;
//                                intFinalPieceQty = newPQty - retLTempQty - retLQty - OldLQty;
//                                intFinalCaseQty = newTotalQty - totalOldQty;

//                                if(intFinalCaseQty <= 0 && intFinalPieceQty <= 0){
//                                if(intFinalCaseQty <= 0){
//                                    tvCsElgQty.setText("0");
//                                    tvElg_H_uom.setText("");
//                                    tvRet_H_uom.setText("");
//                                    tvRet_H_uom_id.setText("");
//                                    tvElg_H_uom_id.setText("");
//                                }else {
//                                    tvCsElgQty.setText(batchElgQty);
//                                    tvElg_H_uom.setText(batchUom);
//                                    tvRet_H_uom.setText(batchUom);
//                                    tvRet_H_uom_id.setText(batchUomId);
//                                    tvElg_H_uom_id.setText(batchUomId);
//                                }
                                totalElgQty = newTotalQty - totalTempQty;
                                intFinalCaseQty = newCQty - OldHQty - retHQty;
                                intFinalPieceQty = newPQty - OldLQty - retLQty;


                                String HuomName = "", LuomName = "", HuomID = "0", LuomID = "0";


                                HuomName = ReturnItemsTableAdapter.getHUom(delNoteName, item_id);
                                LuomName = ReturnItemsTableAdapter.getLUom(delNoteName, item_id);
                                HuomID = ReturnItemsTableAdapter.getHUomID(delNoteName, item_id);
                                LuomID = ReturnItemsTableAdapter.getLUomID(delNoteName, item_id);

                                rlNobatchElg.setVisibility(View.INVISIBLE);
                                rlBatchElgLayout.setVisibility(View.VISIBLE);
                                libatchReturn.setVisibility(View.VISIBLE);
                                liTotalElgQty.setVisibility(View.VISIBLE);

                                if(Integer.parseInt(retTempHUomId) > 0 || Integer.parseInt(retTempLUomId) > 0){
                                    ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();

                                    uomList.clear();
                                    uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(item_id));

                                    String[] returnArrayH = getQtyDistributionDb(uomList, String.valueOf(totalElgQty));
                                    double higheruomqty = Double.parseDouble(returnArrayH[1]);
                                    String VanHigherUOMname = returnArrayH[3];
                                    String VanHigherUOMId = returnArrayH[0];

                                    String[] returnArrayL = getLQtyDistributionDb(uomList, returnArrayH[2]);
                                    double hloweruomqty = Double.parseDouble(returnArrayL[1]);
                                    String VanLowerUOMname = returnArrayL[3];
                                    String VanLowerUOMId = returnArrayL[0];

//                                    tvTotalElgQty.setText(String.valueOf(totalElgQty));
                                    tvTotalElgQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalElgQty));
                                    String baseuomId = RouteItemsTableAdapter.getBaseUom(item_id);
                                    tvBaseUom.setText(ItemsUOMTableAdapter.getSingleUomName(baseuomId));
                                    tvElg_H_uom.setText(VanHigherUOMname);
                                    tvElg_H_uom.setText(VanHigherUOMname);
                                    tvElg_L_uom.setText(VanLowerUOMname);
//                                    tvCsElgQty.setText(String.valueOf(higheruomqty));
                                    tvCsElgQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", higheruomqty));

                                    tvPcElgQty.setText(String.valueOf(hloweruomqty));
                                    tvElg_H_uom_id.setText(VanHigherUOMId);
                                    tvElg_L_uom_id.setText(VanLowerUOMId);
                                    tvRet_H_uom_id.setText(VanHigherUOMId);
                                    tvRet_L_uom_id.setText(VanLowerUOMId);

                                }else {
                                    tvCsElgQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", intFinalCaseQty));
//                                    tvCsElgQty.setText(String.valueOf(intFinalCaseQty));
                                    tvPcElgQty.setText(String.valueOf(intFinalPieceQty));
                                    tvElg_H_uom.setText(HuomName);
                                    tvElg_L_uom.setText(LuomName);
                                    tvRet_H_uom.setText(HuomName);
                                    tvRet_L_uom.setText(LuomName);
                                    tvRet_H_uom_id.setText(HuomID);
                                    tvRet_L_uom_id.setText(LuomID);
                                    tvElg_H_uom_id.setText(HuomID);
                                    tvElg_L_uom_id.setText(LuomID);
//                                    tvTotalElgQty.setText(String.valueOf(totalElgQty));
                                    tvTotalElgQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalElgQty));

                                    String baseuomId = RouteItemsTableAdapter.getBaseUom(item_id);
                                    tvBaseUom.setText(ItemsUOMTableAdapter.getSingleUomName(baseuomId));

                                }
                                tvBatchElgQty.setText(batchElgQty);
                                tvElg_batch_uom.setText(batchUom);
                                tvRetBatchUom.setText(batchUom);
                                tvElg_batch_uom_id.setText(batchUomId);
                                tvRet_batch_uom_id.setText(batchUomId);

                                tvPcElgQty.setText("0");
                                tvPcElgQty.setAlpha(0.5f);
                            }else {
                                int OldHQty = 0, OldLQty = 0, retHQty = 0, retLQty = 0, newCQty = 0, newPQty = 0, retHTempQty = 0, retLTempQty = 0, newQty = 0, intupc = 0, intFinalQty = 0, intFinalCaseQty = 0, intFinalPieceQty = 0;
                                String oldHUomId = "0",oldLUomId ="0", retHUomId = "0", retLUomId = "0" ,retTempHUomId = "0",retTempLUomId = "0", newCHUomId = "0" , newCLUomId = "0";
                                int totalOldQty = 0,totalRetQty = 0,totalTempQty = 0 ,newTotalQty = 0,totalElgQty = 0;

                                OldHQty = Integer.parseInt(InvoiceDetailTableAdapter.GetTransgetHUomQty(delNoteName, item_id));
                                OldLQty = Integer.parseInt(InvoiceDetailTableAdapter.GetTransgetLUomQty(delNoteName, item_id));
                                oldHUomId = InvoiceDetailTableAdapter.getUomHIDFromCode(item_id,delNoteName);
                                oldLUomId = InvoiceDetailTableAdapter.getLUomIDFromCode(item_id,delNoteName);

                                totalOldQty = (OldHQty * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_id, oldHUomId))) + (OldLQty * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_id, oldLUomId)));


                                retHQty = Integer.parseInt(SalesTransactionDetailTableAdapter.GetHRetUomQty(item_id, delNoteName));
                                retLQty = Integer.parseInt(SalesTransactionDetailTableAdapter.GetLRetUomQty(item_id, delNoteName));
                                retHUomId = SalesTransactionDetailTableAdapter.getUomHIDFromCode(item_id,delNoteName);
                                retLUomId = SalesTransactionDetailTableAdapter.getLUomIDFromCode(item_id,delNoteName);

                                totalRetQty = (retHQty * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_id, retHUomId))) + (retLQty * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_id, retLUomId)));


                                retHTempQty = Integer.parseInt(TempRestrictedReturnTableAdapter.GetHRetUomQty(item_id, delNoteName, "S"));
                                retLTempQty = Integer.parseInt(TempRestrictedReturnTableAdapter.GetLRetUomQty(item_id, delNoteName, "S"));
                                retTempHUomId = TempRestrictedReturnTableAdapter.getUomHIDFromCode(item_id,delNoteName);
                                retTempLUomId = TempRestrictedReturnTableAdapter.getLUomIDFromCode(item_id,delNoteName);

                                totalTempQty = (retHTempQty * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_id, retTempHUomId))) + (retLTempQty * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_id, retTempLUomId)));


                                newCQty = Integer.parseInt(ReturnItemsTableAdapter.getRetHUomQty(delNoteName, item_id));
                                newPQty = Integer.parseInt(ReturnItemsTableAdapter.getRetLUomQty(delNoteName, item_id));
                                newCHUomId = ReturnItemsTableAdapter.getHUomID(delNoteName, item_id);
                                newCLUomId = ReturnItemsTableAdapter.getLUomID(delNoteName, item_id);

                                newTotalQty = (newCQty * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_id, newCHUomId))) + (newPQty * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_id, newCLUomId))) ;

//                                intFinalCaseQty = newCQty - retHTempQty - retHQty - OldHQty;
//                                intFinalPieceQty = newPQty - retLTempQty - retLQty - OldLQty;
//                                if(intFinalCaseQty <= 0 && intFinalPieceQty <= 0){
//                                intFinalCaseQty = newTotalQty - totalOldQty;

                                totalElgQty = newTotalQty - totalTempQty;


                                intFinalCaseQty = newCQty - OldHQty - retHQty;
                                intFinalPieceQty = newPQty - OldLQty - retLQty;


                                String HuomName = "", LuomName = "", HuomID = "0", LuomID = "0";


                                HuomName = ReturnItemsTableAdapter.getHUom(delNoteName, item_id);
                                LuomName = ReturnItemsTableAdapter.getLUom(delNoteName, item_id);
                                HuomID = ReturnItemsTableAdapter.getHUomID(delNoteName, item_id);
                                LuomID = ReturnItemsTableAdapter.getLUomID(delNoteName, item_id);

                                rlNobatchElg.setVisibility(View.INVISIBLE);
                                rlBatchElgLayout.setVisibility(View.VISIBLE);
                                libatchReturn.setVisibility(View.VISIBLE);
                                liTotalElgQty.setVisibility(View.VISIBLE);

                                if(Integer.parseInt(retTempHUomId) > 0 || Integer.parseInt(retTempLUomId) > 0){
                                    ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();

                                    uomList.clear();
                                    uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(item_id));

                                    String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(totalElgQty));
                                    int higheruomqty = Integer.parseInt(returnArrayH[1]);
                                    String VanHigherUOMname = returnArrayH[3];
                                    String VanHigherUOMId = returnArrayH[0];

                                    String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
                                    int hloweruomqty = Integer.parseInt(returnArrayL[1]);
                                    String VanLowerUOMname = returnArrayL[3];
                                    String VanLowerUOMId = returnArrayL[0];

                                    tvTotalElgQty.setText(String.valueOf(totalElgQty));
                                    String baseuomId = RouteItemsTableAdapter.getBaseUom(item_id);
                                    tvBaseUom.setText(ItemsUOMTableAdapter.getSingleUomName(baseuomId));
                                    tvElg_H_uom.setText(VanHigherUOMname);
                                    tvElg_H_uom.setText(VanHigherUOMname);
                                    tvElg_L_uom.setText(VanLowerUOMname);
                                    tvCsElgQty.setText(String.valueOf(higheruomqty));
                                    tvPcElgQty.setText(String.valueOf(hloweruomqty));
                                    tvElg_H_uom_id.setText(VanHigherUOMId);
                                    tvElg_L_uom_id.setText(VanLowerUOMId);
                                    tvRet_H_uom_id.setText(VanHigherUOMId);
                                    tvRet_L_uom_id.setText(VanLowerUOMId);

                                }else {
                                    tvCsElgQty.setText(String.valueOf(intFinalCaseQty));
                                    tvPcElgQty.setText(String.valueOf(intFinalPieceQty));
                                    tvElg_H_uom.setText(HuomName);
                                    tvElg_L_uom.setText(LuomName);
                                    tvRet_H_uom.setText(HuomName);
                                    tvRet_L_uom.setText(LuomName);
                                    tvRet_H_uom_id.setText(HuomID);
                                    tvRet_L_uom_id.setText(LuomID);
                                    tvElg_H_uom_id.setText(HuomID);
                                    tvElg_L_uom_id.setText(LuomID);
                                    tvTotalElgQty.setText(String.valueOf(totalElgQty));
                                    String baseuomId = RouteItemsTableAdapter.getBaseUom(item_id);
                                    tvBaseUom.setText(ItemsUOMTableAdapter.getSingleUomName(baseuomId));

                                }
                                tvBatchElgQty.setText(batchElgQty);
                                tvElg_batch_uom.setText(batchUom);
                                tvRetBatchUom.setText(batchUom);
                                tvElg_batch_uom_id.setText(batchUomId);
                                tvRet_batch_uom_id.setText(batchUomId);
                            }

                            ArrayList<BatchArrayListInvoice> batchlist;
                            batchlist = ReturnBatchDataTableAdapter.getAllSerialData(item_id, delNoteName, "S", customer_id,"N");
                            for (int j = 0; j < batchlist.size(); j++) {
                                RestrictedReturnBatchDataTableAdapter.updateStatus("Y", batchlist.get(j).getBatch_Code(), batchlist.get(j).getRequestNumber(), batchlist.get(j).getItemId(), "S");
                                RRTempInvoiceBatchTableAdapter.updateStatus("Y", batchlist.get(j).getBatch_Code(), batchlist.get(j).getRequestNumber(), batchlist.get(j).getItemId(), "S");
                            }


                            //tvCsElgQty.setText(ReturnItemsTableAdapter.getFinalQty(deliveryNoteList.get(position).getName(), item_id));
                            //tvPcElgQty.setText(ReturnItemsTableAdapter.getFinalPieceQty(deliveryNoteList.get(position).getName(), item_id));

                            //tvCsElgQty.setText(ReturnItemsTableAdapter.getHUomQty(deliveryNoteList.get(position).getName(), item_id));
                            //tvPcElgQty.setText(ReturnItemsTableAdapter.getLUomQty(deliveryNoteList.get(position).getName(), item_id));
//                            tvCsElgQty.setText(batchElgQty);
//                            tvPcElgQty.setText("0");
//                            tvPcElgQty.setAlpha(0.5f);


                            String HuomName = "", LuomName = "", HuomID = "0", LuomID = "0";

                            HuomName = ReturnItemsTableAdapter.getHUom(delNoteName, item_id);
                            LuomName = ReturnItemsTableAdapter.getLUom(delNoteName, item_id);
                            HuomID = ReturnItemsTableAdapter.getHUomID(delNoteName, item_id);
                            LuomID = ReturnItemsTableAdapter.getLUomID(delNoteName, item_id);
//                            tvElg_H_uom.setText(batchUom);
//                            tvElg_L_uom.setText("");
//                            tvElg_L_uom.setAlpha(0.5f);
//                            tvRet_H_uom.setText(batchUom);
                            tvRet_L_uom.setText("");
                            tvRet_L_uom.setAlpha(0.5f);
//                            tvRet_H_uom_id.setText(batchUomId);
                            tvRet_L_uom_id.setText("");
//                            tvElg_H_uom_id.setText(batchUomId);
//                            tvElg_L_uom_id.setText("");
//                            tvElg_L_uom_id.setAlpha(0.5f);

                            tvRet_H_uom_price.setText(ReturnItemsTableAdapter.getHUomPrice(delNoteName, item_id));
                            tvRet_L_uom_price.setText(ReturnItemsTableAdapter.getLUomPrice(delNoteName, item_id));


                            double piecedisc = 0.0;
                            piecedisc = Double.parseDouble(ReturnItemsTableAdapter.getPieceDisc(delNoteName, item_id));
                            tvDisc.setText(String.valueOf(piecedisc));
                            int prmid = 0;
                            prmid = ReturnItemsTableAdapter.getprm_id(delNoteName, item_id);
                            tvPrm_Id.setText(String.valueOf(prmid));


                            if(weighingItem.equals("Y"))
                                etBatchQtyReturn.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", 0.0));
                            else
                                etBatchQtyReturn.setText("0");
                            //tvPcElgQty.setText(ReturnItemsTableAdapter.getFinalPieceQty(deliveryNoteList.get(position).getId(), item_id));

                            etCsRtnQty.setEnabled(true);
                            etPcRtnQty.setEnabled(false);
                            etCsRtnQty.setText("0");
                            //tvPcElgQty.setText(ReturnItemsTableAdapter.getFinalPieceQty(deliveryNoteList.get(position).getId(), item_id));

                            etPcRtnQty.setText("0");
                            etPcRtnQty.setEnabled(false);
                            etPcRtnQty.setAlpha(0.5f);

                            etPcRtnQty.setVisibility(View.INVISIBLE);
                            rlLowerSection.setVisibility(View.INVISIBLE);
                            tvTotalAmountDivider.setVisibility(View.INVISIBLE);
                            tvTotalAmt.setVisibility(View.INVISIBLE);
                            tvTotalAmountLabel.setVisibility(View.INVISIBLE);

                            if(tvPcElgQty.getText().toString().trim().equals("") || tvPcElgQty.getText().toString().trim().equals("0")){
                                tvRet_L_uom.setAlpha(0.5f);
                                tvPcElgQty.setAlpha(0.5f);
                                tvElg_L_uom.setAlpha(0.5f);
                                tvRet_L_uom.setText("0");
                            }else {
                                tvRet_L_uom.setAlpha(1.0f);
                                tvPcElgQty.setAlpha(1.0f);
                                tvElg_L_uom.setAlpha(1.0f);
                            }
                        }else {

                            String type = "";
                            if (String.valueOf(PageName).toString().trim().equals("GR")) {
                                type = "BR";
                            } else {
                                type = "GR";
                            }
                            if(weighingItem.equals("Y")) {
                                double OldHQty = 0, OldLQty = 0, retHQty = 0, retLQty = 0, newCQty = 0, newPQty = 0, newQty = 0, intupc = 0, intFinalQty = 0, intFinalCaseQty = 0, intFinalPieceQty = 0;

                                OldHQty = Double.parseDouble(InvoiceDetailTableAdapter.GetTransgetHUomQty(delNoteName, item_id));
                                OldLQty = Double.parseDouble(InvoiceDetailTableAdapter.GetTransgetLUomQty(delNoteName, item_id));

                                retHQty = Double.parseDouble(SalesTransactionDetailTableAdapter.GetHRetUomQty(item_id, delNoteName));
                                retLQty = Double.parseDouble(SalesTransactionDetailTableAdapter.GetLRetUomQty(item_id, delNoteName));

                                newCQty = Double.parseDouble(ReturnItemsTableAdapter.getRetHUomQty(delNoteName, item_id));
                                newPQty = Double.parseDouble(ReturnItemsTableAdapter.getRetLUomQty(delNoteName, item_id));
                                //intupc = Integer.parseInt(RouteItemsTableAdapter.getPrdUpc(item_id));
                                //newQty = (newCQty * intupc) + newPQty;
                                //intFinalQty = newQty - OldQty;
//                        intFinalCaseQty = newCQty - OldHQty;
//                        intFinalPieceQty = newPQty - OldLQty;

//                                intFinalCaseQty = newCQty - retHQty - OldHQty;
//                                intFinalPieceQty = newPQty - retLQty - OldLQty;
                                intFinalCaseQty = newCQty - OldHQty - retHQty;
                                intFinalPieceQty = newPQty - OldLQty - retLQty;
                                tvCsElgQty.setText(String.valueOf(intFinalCaseQty));
                                tvPcElgQty.setText(String.valueOf(intFinalPieceQty));
                            }else {
                                int OldHQty = 0, OldLQty = 0, retHQty = 0, retLQty = 0, newCQty = 0, newPQty = 0, newQty = 0, intupc = 0, intFinalQty = 0, intFinalCaseQty = 0, intFinalPieceQty = 0;

                                OldHQty = Integer.parseInt(InvoiceDetailTableAdapter.GetTransgetHUomQty(delNoteName, item_id));
                                OldLQty = Integer.parseInt(InvoiceDetailTableAdapter.GetTransgetLUomQty(delNoteName, item_id));

                                retHQty = Integer.parseInt(SalesTransactionDetailTableAdapter.GetHRetUomQty(item_id, delNoteName));
                                retLQty = Integer.parseInt(SalesTransactionDetailTableAdapter.GetLRetUomQty(item_id, delNoteName));

                                newCQty = Integer.parseInt(ReturnItemsTableAdapter.getRetHUomQty(delNoteName, item_id));
                                newPQty = Integer.parseInt(ReturnItemsTableAdapter.getRetLUomQty(delNoteName, item_id));
                                //intupc = Integer.parseInt(RouteItemsTableAdapter.getPrdUpc(item_id));
                                //newQty = (newCQty * intupc) + newPQty;
                                //intFinalQty = newQty - OldQty;
//                        intFinalCaseQty = newCQty - OldHQty;
//                        intFinalPieceQty = newPQty - OldLQty;

//                                intFinalCaseQty = newCQty - retHQty - OldHQty;
//                                intFinalPieceQty = newPQty - retLQty - OldLQty;
                                intFinalCaseQty = newCQty - OldHQty - retHQty;
                                intFinalPieceQty = newPQty - OldLQty - retLQty;
                                tvCsElgQty.setText(String.valueOf(intFinalCaseQty));
                                tvPcElgQty.setText(String.valueOf(intFinalPieceQty));
                            }

                            ArrayList<BatchArrayListInvoice> batchlist;
                            batchlist = ReturnBatchDataTableAdapter.getAllSerialData(item_id, delNoteName, "S", customer_id,"N");
                            for (int j = 0; j < batchlist.size(); j++) {
                                RestrictedReturnBatchDataTableAdapter.updateStatus("Y", batchlist.get(j).getBatch_Code(), batchlist.get(j).getRequestNumber(), batchlist.get(j).getItemId(), "S");
                                RRTempInvoiceBatchTableAdapter.updateStatus("Y", batchlist.get(j).getBatch_Code(), batchlist.get(j).getRequestNumber(), batchlist.get(j).getItemId(), "S");
                            }


                            //tvCsElgQty.setText(ReturnItemsTableAdapter.getFinalQty(deliveryNoteList.get(position).getName(), item_id));
                            //tvPcElgQty.setText(ReturnItemsTableAdapter.getFinalPieceQty(deliveryNoteList.get(position).getName(), item_id));

                            //tvCsElgQty.setText(ReturnItemsTableAdapter.getHUomQty(deliveryNoteList.get(position).getName(), item_id));
                            //tvPcElgQty.setText(ReturnItemsTableAdapter.getLUomQty(deliveryNoteList.get(position).getName(), item_id));
//                            tvCsElgQty.setText(String.valueOf(intFinalCaseQty));
//                            tvPcElgQty.setText(String.valueOf(intFinalPieceQty));


                            String HuomName = "", LuomName = "", HuomID = "0", LuomID = "0";

                            HuomName = ReturnItemsTableAdapter.getHUom(delNoteName, item_id);
                            LuomName = ReturnItemsTableAdapter.getLUom(delNoteName, item_id);
                            HuomID = ReturnItemsTableAdapter.getHUomID(delNoteName, item_id);
                            LuomID = ReturnItemsTableAdapter.getLUomID(delNoteName, item_id);
                            tvElg_H_uom.setText(HuomName);
                            tvElg_L_uom.setText(LuomName);
                            tvRet_H_uom.setText(HuomName);
                            tvRet_L_uom.setText(LuomName);
                            tvRet_H_uom_id.setText(HuomID);
                            tvRet_L_uom_id.setText(LuomID);
                            tvElg_H_uom_id.setText(HuomID);
                            tvElg_L_uom_id.setText(LuomID);

                            tvRet_H_uom_price.setText(ReturnItemsTableAdapter.getHUomPrice(delNoteName, item_id));
                            tvRet_L_uom_price.setText(ReturnItemsTableAdapter.getLUomPrice(delNoteName, item_id));


                            double piecedisc = 0.0;
                            piecedisc = Double.parseDouble(ReturnItemsTableAdapter.getPieceDisc(delNoteName, item_id));
                            tvDisc.setText(String.valueOf(piecedisc));
                            int prmid = 0;
                            prmid = ReturnItemsTableAdapter.getprm_id(delNoteName, item_id);
                            tvPrm_Id.setText(String.valueOf(prmid));

                            rlNobatchElg.setVisibility(View.VISIBLE);
                            rlBatchElgLayout.setVisibility(View.INVISIBLE);
                            libatchReturn.setVisibility(View.INVISIBLE);
                            liTotalElgQty.setVisibility(View.GONE);
                            tvTotalAmountDivider.setVisibility(View.VISIBLE);
                            tvTotalAmt.setVisibility(View.VISIBLE);
                            tvTotalAmountLabel.setVisibility(View.VISIBLE);
                            etPcRtnQty.setVisibility(View.VISIBLE);
                            tvPcElgQty.setVisibility(View.VISIBLE);
                            tvElg_L_uom.setVisibility(View.VISIBLE);
                            etCsRtnQty.setEnabled(true);
                            double LowerQty = 0.0;
                            try {
                                LowerQty = toDouble(tvPcElgQty.getText().toString().replace(",", ""));
                            } catch (NumberFormatException e) {
                                LowerQty = 0.0;
                            }
                                if (LowerQty == 0.0) {
                                    etPcRtnQty.setEnabled(false);
                                    rlLowerSection.setEnabled(false);
                                    pcPlusIv.setEnabled(false);
                                    pcMinusIV.setEnabled(false);
                                    etPcRtnQty.setAlpha(0.5f);
                                    tvRet_L_uom.setAlpha(0.5f);
                                    tvPcElgQty.setAlpha(0.5f);
                                    tvElg_L_uom.setAlpha(0.5f);
                                    rlLowerSection.setAlpha(0.5f);
                                    tvRet_L_uom.setText("");
                                    rlLowerSection.setVisibility(View.VISIBLE);
                                } else {
                                    etPcRtnQty.setEnabled(true);
                                    rlLowerSection.setEnabled(true);
                                    pcPlusIv.setEnabled(true);
                                    pcMinusIV.setEnabled(true);
                                    etPcRtnQty.setAlpha(1.0f);
                                    tvRet_L_uom.setAlpha(1.0f);
                                    tvPcElgQty.setAlpha(1.0f);
                                    tvElg_L_uom.setAlpha(1.0f);
                                    rlLowerSection.setAlpha(1.0f);
                                    rlLowerSection.setVisibility(View.VISIBLE);
                                }
                            etCsRtnQty.setText("0");
                            //tvPcElgQty.setText(ReturnItemsTableAdapter.getFinalPieceQty(deliveryNoteList.get(position).getId(), item_id));

                            etPcRtnQty.setText("0");
                        }
//                    } catch (Exception ex) {
//                        tvCsElgQty.setText("0");
//                        tvPcElgQty.setText("0");
//
//                        etCsRtnQty.setText("0");
//
//                        etPcRtnQty.setText("0");
//                        tvElg_H_uom.setText("");
//                        tvElg_L_uom.setText("");
//                        tvRet_H_uom.setText("");
//                        tvRet_L_uom.setText("");
//                        tvRet_H_uom_id.setText("");
//                        tvRet_L_uom_id.setText("");
//                        tvElg_H_uom_id.setText("");
//                        tvElg_L_uom_id.setText("");
//                    }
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
                        itemListBuyBack.clear();
                        for (int i = 0; i < return_promo_details.size(); i++) {
//                        SalesDetailDataModel prvModel = new SalesDetailDataModel();
//                        prvModel.setCld_itm_id(return_promo_details.get(i).getCld_itm_id());
//                        prvModel.setOrdId(inv_no);
//                        prvModel.setMode("online");
//                        prvModel.setSalNumber(
//                                inv_no);
//                        prvModel.setRsn_id(rsnid);
//                        prvModel.setSal_id(return_promo_details.get(i).getSal_id());
//                        prvModel.setSpa_prm_id(return_promo_details.get(i).getSpa_prm_id());
//                        prvModel.setPrm_id(return_promo_details.get(i).getPrm_id());
//                        prvModel.setSpec(return_promo_details.get(i).getSpec());
//                        prvModel.setCasePrice("0");
//                        prvModel.setPrm_trn_id(prn_trn_id);
//                        prvModel.setPiecePrice("0");
//                        prvModel.setEcaseqty("0");
//                        prvModel.setEpieceqty("0");
//                        prvModel.setCaseQty(return_promo_details.get(i).getRcaseqty());
//                        prvModel.setPieceQty(return_promo_details.get(i).getRpieceqty());
//                        prvModel.setH_uom_id(return_promo_details.get(i).getH_uom_id());
//                        prvModel.setL_uom_id(return_promo_details.get(i).getL_uom_id());
//                        prvModel.setH_uom_name(ItemsUOMTableAdapter.getSingleUomName(return_promo_details.get(i).getH_uom_id()));
//                        prvModel.setL_uom_name(ItemsUOMTableAdapter.getSingleUomName(return_promo_details.get(i).getL_uom_id()));
//                        prvModel.setH_uom_upc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(return_promo_details.get(i).getCld_itm_id(), return_promo_details.get(i).getH_uom_id()));
//                        prvModel.setL_uom_upc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(return_promo_details.get(i).getCld_itm_id(), return_promo_details.get(i).getL_uom_id()));
//                        prvModel.setUpc(RouteItemsTableAdapter.getPrdUpc(return_promo_details.get(i).getCld_itm_id()));
//                        int upc = Integer.parseInt(RouteItemsTableAdapter.getPrdUpc(return_promo_details.get(i).getCld_itm_id()));
//                        int tot = upc * Integer.parseInt(return_promo_details.get(i).getRcaseqty()) + Integer.parseInt(return_promo_details.get(i).getRpieceqty());
//                        Double Disc = 0.0;
//                        prvModel.setDiscount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Disc));
//                        Double linetotal = 0.0;
//                        String LineTot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", linetotal);
//                        prvModel.setLineTotal(LineTot);
//                        prvModel.setIsVatEnabled("N");
//                        prvModel.setVatPercent("0");
//                        prvModel.setOrdId(return_promo_details.get(i).getOrdId());
//                        prvModel.setTransTypenew("BBF"+PageName);
//                        sales_details.add(prvModel);

                            ReturnArrayList rwModel = new ReturnArrayList();
                            //rwModel.setOrderType(orderList.get(orderTypeSpinner.getSelectedItemPosition()).getName());
                            rwModel.setItemName(return_promo_details.get(i).getCld_itm_name());
                            rwModel.setInvoiceNo(inv_no);
                            rwModel.setReason(rsn);
                            rwModel.setRsn_id(rsnid);
                            rwModel.setPrm_id(return_promo_details.get(i).getPrm_id());
                            rwModel.setSal_id(return_promo_details.get(i).getSal_id());
                            rwModel.setSpa_prm_id(return_promo_details.get(i).getSpa_prm_id());
                            rwModel.setPrn_trn_id(prn_trn_id);
                            rwModel.setCaseQty(return_promo_details.get(i).getRcaseqty());
                            rwModel.setPieceQty(return_promo_details.get(i).getRpieceqty());
                            rwModel.setTotalQty(return_promo_details.get(i).getTotalQty());
                            rwModel.setH_uom_id(return_promo_details.get(i).getH_uom_id());
                            rwModel.setL_uom_id(return_promo_details.get(i).getL_uom_id());
                            rwModel.setItemId(return_promo_details.get(i).getCld_itm_id());
                            rwModel.setSpec(return_promo_details.get(i).getSpec());
                            rwModel.setWeighing_item(return_promo_details.get(i).getWeighing_item());
                            rwModel.setH_uom_upc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(return_promo_details.get(i).getCld_itm_id(), return_promo_details.get(i).getH_uom_id()));
                            rwModel.setL_uom_upc(RouteItemsSelUOMTableAdapter.getUomPrdUpc(return_promo_details.get(i).getCld_itm_id(), return_promo_details.get(i).getL_uom_id()));
                            rwModel.setH_uom_name(ItemsUOMTableAdapter.getSingleUomName(return_promo_details.get(i).getH_uom_id()));
                            rwModel.setL_uom_name(ItemsUOMTableAdapter.getSingleUomName(return_promo_details.get(i).getL_uom_id()));
                            rwModel.setEcaseInvqty("0");
                            rwModel.setEcaseqty("0");
                            rwModel.setEpieceqty("0");
                            rwModel.setEpieceInvqty("0");
                            rwModel.setElgHUom("0");
                            rwModel.setElgLUom("0");
                            rwModel.setCasePrice("0");
                            rwModel.setPiecePrice("0");
                            rwModel.setIsVatEnabled("N");
                            rwModel.setVatPercentage("0");
                            rwModel.setMode("Online");
                            rwModel.setDln_delivery_no(return_promo_details.get(i).getInv_no());
                            Double subTotal = 0.0;
                            String SubTot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);
                            rwModel.setAmount(SubTot);
                            Double Disc1 = 0.0;
                            rwModel.setDiscount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Disc1));
                            rwModel.setOrdId(return_promo_details.get(i).getOrdId());
                            rwModel.setTransTypenew("BBF"+PageName);
                            rwModel.setTransactionType("BBF");
                            rwModel.setDisc("0");
                            rwModel.setConfirmFlagN("N");
                            rwModel.setConfirmFlag("N");
//                        itemList.add(rwModel);
                            itemListBuyBack.add(rwModel);


//                        returnAdapter.notifyDataSetChanged();

                        }

                        for (int k = 0; k < itemListBuyBack.size(); k++) {
                            int itmId = 0;
                            if (PageName.equals("GR")) {
                                itmId = TempRestrictedReturnTableAdapter.IsItemBuyBackExits(itemListBuyBack.get(k).getItemId(), itemListBuyBack.get(k).getInvoiceNo(), "BBFGR","S");
                            } else {
                                itmId = TempRestrictedReturnTableAdapter.IsItemBuyBackExits(itemListBuyBack.get(k).getItemId(), itemListBuyBack.get(k).getInvoiceNo(), "BBFBR","S");
                            }

                            if (itmId == 0) {
                                TempRestrictedReturnTableAdapter.insertReturnDetail(itemListBuyBack.get(k), PageName,"S");
                            } else {
                                if (PageName.equals("GR")) {
                                    if(itemListBuyBack.get(k).getWeighing_item().equals("N")) {
                                        int caseQty = TempRestrictedReturnTableAdapter.getCaseQty(itemListBuyBack.get(k).getItemId(), itemListBuyBack.get(k).getInvoiceNo(), "BBFGR", "S");
                                        int piecyQty = TempRestrictedReturnTableAdapter.getPieceQty(itemListBuyBack.get(k).getItemId(), itemListBuyBack.get(k).getInvoiceNo(), "BBFGR", "S");
                                        int totalCQty = caseQty + Integer.parseInt(itemListBuyBack.get(k).getCaseQty());
                                        int totalPQty = piecyQty + Integer.parseInt(itemListBuyBack.get(k).getPieceQty());
                                        TempRestrictedReturnTableAdapter.updateQtyNew(itemListBuyBack.get(k).getItemId(), String.valueOf(totalCQty), String.valueOf(totalPQty), itemListBuyBack.get(k).getInvoiceNo(), "BBFGR", "S");
                                    }else {
                                        double caseQty = TempRestrictedReturnTableAdapter.getCaseQtyDb(itemListBuyBack.get(k).getItemId(), itemListBuyBack.get(k).getInvoiceNo(), "BBFGR", "S");
                                        double piecyQty = TempRestrictedReturnTableAdapter.getPieceQtyDb(itemListBuyBack.get(k).getItemId(), itemListBuyBack.get(k).getInvoiceNo(), "BBFGR", "S");
                                        double totalCQty = caseQty + Double.parseDouble(itemListBuyBack.get(k).getCaseQty());
                                        double totalPQty = piecyQty + Double.parseDouble(itemListBuyBack.get(k).getPieceQty());
                                        TempRestrictedReturnTableAdapter.updateQtyNew(itemListBuyBack.get(k).getItemId(), String.valueOf(totalCQty), String.valueOf(totalPQty), itemListBuyBack.get(k).getInvoiceNo(), "BBFGR", "S");
                                    }
                                }else {
                                    if(itemListBuyBack.get(k).getWeighing_item().equals("N")) {
                                        int caseQty = TempRestrictedReturnTableAdapter.getCaseQty(itemListBuyBack.get(k).getItemId(), itemListBuyBack.get(k).getInvoiceNo(), "BBFBR", "S");
                                        int piecyQty = TempRestrictedReturnTableAdapter.getPieceQty(itemListBuyBack.get(k).getItemId(), itemListBuyBack.get(k).getInvoiceNo(), "BBFBR", "S");
                                        int totalCQty = caseQty + Integer.parseInt(itemListBuyBack.get(k).getCaseQty());
                                        int totalPQty = piecyQty + Integer.parseInt(itemListBuyBack.get(k).getPieceQty());
                                        TempRestrictedReturnTableAdapter.updateQtyNew(itemListBuyBack.get(k).getItemId(), String.valueOf(totalCQty), String.valueOf(totalPQty), itemListBuyBack.get(k).getInvoiceNo(), "BBFBR", "S");
                                    }else {
                                        double caseQty = TempRestrictedReturnTableAdapter.getCaseQtyDb(itemListBuyBack.get(k).getItemId(), itemListBuyBack.get(k).getInvoiceNo(), "BBFBR", "S");
                                        double piecyQty = TempRestrictedReturnTableAdapter.getPieceQtyDb(itemListBuyBack.get(k).getItemId(), itemListBuyBack.get(k).getInvoiceNo(), "BBFBR", "S");
                                        double totalCQty = caseQty + Double.parseDouble(itemListBuyBack.get(k).getCaseQty());
                                        double totalPQty = piecyQty + Double.parseDouble(itemListBuyBack.get(k).getPieceQty());
                                        TempRestrictedReturnTableAdapter.updateQtyNew(itemListBuyBack.get(k).getItemId(), String.valueOf(totalCQty), String.valueOf(totalPQty), itemListBuyBack.get(k).getInvoiceNo(), "BBFBR", "S");
                                    }
                                }
                            }
//                        TempRestrictedReturnTableAdapter.insertBuyReturnDetail(itemListBuyBack, PageName);

                            if (PageName.equals("GR")) {
                                batchList2.clear();
                                batchList2 = BuyBackTempReturnBatchSerialTableAdapter.getAllBatchBuyData(itemListBuyBack.get(k).getItemId(), itemListBuyBack.get(k).getInvoiceNo(), itemListBuyBack.get(k).getSpec(), "BBFGR");
                            }else {
                                batchList2.clear();
                                batchList2 = BuyBackTempReturnBatchSerialTableAdapter.getAllBatchBuyData(itemListBuyBack.get(k).getItemId(), itemListBuyBack.get(k).getInvoiceNo(), itemListBuyBack.get(k).getSpec(), "BBFBR");
                            }
                            for (int j = 0; j < batchList2.size(); j++) {
                                int batchBad = TempBuyBackReturnBatchTableAdapter.IsBatchExists(batchList2.get(j).getItemId(), batchList2.get(j).getBatch_Code(), batchList2.get(j).getSpec(), batchList2.get(j).getInvoiceNumber());
                                if (batchBad == 0) {
                                    TempBuyBackReturnBatchTableAdapter.insertAllResBatchData(batchList2.get(j));
                                }else {
                                    if(batchList2.get(k).getWeighingItem().equals("N")) {
                                        int batchQty = TempBuyBackReturnBatchTableAdapter.getBatchQty(batchList2.get(j).getItemId(), batchList2.get(j).getBatch_Code(), batchList2.get(j).getSpec(), batchList2.get(j).getInvoiceNumber());
                                        int totalQty = batchQty + Integer.parseInt(batchList2.get(j).getBatchQty());
                                        TempBuyBackReturnBatchTableAdapter.updateBatchQtyOp(batchList2.get(j).getItemId(), String.valueOf(totalQty), batchList2.get(j).getBatch_Code(), batchList2.get(j).getSpec(), batchList2.get(j).getInvoiceNumber());
                                    }else {
                                        double batchQty = TempBuyBackReturnBatchTableAdapter.getBatchQtyD(batchList2.get(j).getItemId(), batchList2.get(j).getBatch_Code(), batchList2.get(j).getSpec(), batchList2.get(j).getInvoiceNumber());
                                        double totalQty = batchQty + Double.parseDouble(batchList2.get(j).getBatchQty());
                                        TempBuyBackReturnBatchTableAdapter.updateBatchQtyOp(batchList2.get(j).getItemId(), String.valueOf(totalQty), batchList2.get(j).getBatch_Code(), batchList2.get(j).getSpec(), batchList2.get(j).getInvoiceNumber());
                                    }
                                }
                            }
                        }

                        getItemdata();
                        TempReturnDetailTableAdapter.deletetrxndetail();
                        BuyBackTempReturnBatchSerialTableAdapter.deletetrxndetail();


                    }

                }
            };

            broadcast_reciever_retBatch = new BroadcastReceiver() {
                @Override
                public void onReceive(Context arg0, Intent intent) {
                    String action = intent.getAction();
                    if (action.equals("return_batch")) {
                        if (!batchCode.equals(intent.getStringExtra("batchCode"))) {
                            item_id = intent.getStringExtra("ItemId");
                            item_name = intent.getStringExtra("ItemName");
                            item_code = intent.getStringExtra("prdCode");
                            batchCode = intent.getStringExtra("batchCode");
                            spec = intent.getStringExtra("spec");
                            weighingItem = intent.getStringExtra("weighingItem");
                            batchElgQty = intent.getStringExtra("elgQty");
                            batchUom = intent.getStringExtra("uom");
                            batchUomId = intent.getStringExtra("batchUomId");
                            tvSelectBatch.setText(batchCode);
                            tvItemName.setText(item_code +" - "+item_name);
                            reasonSpinner.setSelection(0);
                            if(spec.equals("Y")){
                                cvBatch.setVisibility(View.VISIBLE);
                                tvDelNoteName.setText(getText(R.string.select_delivery_note));
                                btnAddBatch.setVisibility(View.GONE);
                                btnAddSerial.setVisibility(View.GONE);
                                btnAddItem.setVisibility(View.VISIBLE);
                                tvTotalAmountDivider.setVisibility(View.INVISIBLE);
                                tvTotalAmt.setVisibility(View.INVISIBLE);
                                tvTotalAmountLabel.setVisibility(View.INVISIBLE);
                            }else {
                                tvDelNoteName.setText(getText(R.string.select_delivery_note));
                                cvBatch.setVisibility(View.GONE);
                                btnAddSerial.setVisibility(View.VISIBLE);
                                btnAddItem.setVisibility(View.GONE);
                                btnAddBatch.setVisibility(View.GONE);
                                tvTotalAmountDivider.setVisibility(View.VISIBLE);
                                tvTotalAmt.setVisibility(View.VISIBLE);
                                tvTotalAmountLabel.setVisibility(View.VISIBLE);
                            }
                            priceCalculation(0);
                            etCsRtnQty.clearFocus();

                            tvCsElgQty.setText("0");
                            tvPcElgQty.setText("0");
                            tvPcElgQty.setEnabled(false);
                            etPcRtnQty.setEnabled(false);

                            etCsRtnQty.setText("0");

                            etPcRtnQty.setText("0");
                            tvElg_H_uom.setText("");
                            tvElg_L_uom.setText("");
                            tvRet_H_uom.setText("");
                            tvRet_L_uom.setText("");
                            tvRet_H_uom_id.setText("");
                            tvRet_L_uom_id.setText("");
                            tvElg_H_uom_id.setText("");
                            tvElg_L_uom_id.setText("");
                            delNoteId = "0";
                            delNoteName = "";
                            inv_date = "";
                            etCsRtnQty.setEnabled(false);
                            etPcRtnQty.setEnabled(false);
                        }
                    }



                }

            };

            broadcast_reciever_addreturnbatch = new BroadcastReceiver() {
                @Override
                public void onReceive(Context arg0, Intent intent) {
                    String action = intent.getAction();
                    if (action.equals("add_return_batch")) {
                        item_id = "0";
                        item_code = "";
                        item_name = getString(R.string.select_item);
                        tvItemName.setText(item_name);
                        batchCode = getString(R.string.select_batch);
                        tvSelectBatch.setText(batchCode);
                        delNoteId = "0";
                        delNoteName = "";
                        tvDelNoteName.setText(getText(R.string.select_delivery_note));
                        spec ="";
                        weighingItem ="";
                        batchElgQty ="0";
                        batchUom="";
                        batchUomId="0";
                        slbSalId="0";
                        salId="0";
                        getItemdata();
                        String approvalString = "";
                        String batchApprovalString = "";

                        boolean hasRestrictedReturn = (LoginSharedPref.getRotRestrictedReturnApproval().contains("GR") && PageName.equals("GR")) ||
                                (LoginSharedPref.getRotRestrictedReturnApproval().contains("BR") && PageName.equals("BR"));
                        boolean hasBatchEdit = (LoginSharedPref.getRotEnablebatchitemeditApproval().contains("GR") && PageName.equals("GR")) ||
                                (LoginSharedPref.getRotEnablebatchitemeditApproval().contains("BR") && PageName.equals("BR"));

                        if (hasRestrictedReturn) {
                            approvalString = "R";
                        }
                        if (hasBatchEdit) {
                            batchApprovalString = "B";
                        }
                        int manualCount = TempRestrictedReturnBatchTableAdapter.IsManualaBtchExists(PageName, "M");
                        int manualApprovalStatus = TempRestrictedReturnBatchTableAdapter.getNullOrEmptyApprovalStatusCount("M", "Y", PageName);

                        int returnCount = TempRestrictedReturnTableAdapter.IsExists();
                        int getNullOrEmptyApprovalStatusCount = TempRestrictedReturnTableAdapter.getNullOrEmptyApprovalStatusCount(PageName);

                        if ((approvalString.equals("R") && returnCount > 0 && getNullOrEmptyApprovalStatusCount > 0) || batchApprovalString.equals("B") && manualCount > 0 && manualApprovalStatus > 0) {
                            btnProceed.setText(getResources().getString(R.string.send_for_approval));
                        } else {
                            btnProceed.setText(getResources().getString(R.string.proceed));
                        }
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

            broadcast_receiver_invoice_data = new BroadcastReceiver() {
                @Override
                public void onReceive(Context arg0, Intent intent) {
                    String action = intent.getAction();
                    if (action.equals("invoice_level_data")) {
                        item_id = "0";
                        item_name = getString(R.string.select_item);
                        tvItemName.setText(item_name);
                        delNoteId = "0";
                        delNoteName = "";
                        tvDelNoteName.setText(getResources().getString(R.string.select_delivery_note));
                        spec ="";
                        weighingItem ="";
//                    getItemWiseData();
                        getItemdata();
                    }
                }
            };
        } catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
        }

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
    public Boolean isRejectedData() {
        int flag = 1; // Assume no rejected data
        try {
            for (int i = 0; i < itemList.size(); i++) {
                String status = itemList.get(i).getApprovalStatus();
                if ("R".equals(status)) {
                    flag = 0; // Found a rejected item
                    break;    // No need to check further
                }
            }
        } catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "");
        }

        return flag == 0; // true if rejected data found
    }
    @Override
    public void PopUp(int pos) {
        if(!(itemList.get(pos).getItem_img()==null)) {
            BadReturnImageFragment creditDialog = new BadReturnImageFragment();
            Bundle bundle = new Bundle();
            bundle.putByteArray("img", itemList.get(pos).getItem_img());
            bundle.putString("itemId", itemList.get(pos).getItemId());
            creditDialog.setArguments(bundle);
            creditDialog.show(getSupportFragmentManager(), "ImageDialog");
            return;
        }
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


    private String getCalculatedBatchNew() {

        String result = "";

        try {
            for (int i = 0; i < itemList.size(); i++) {

                if (itemList.get(i).getSpec().equals("Y")
                        && itemList.get(i).getWeighing_item().equals("N") && itemList.get(i).getInvoice_item().equals("S")) {

                    int OldHQty = Integer.parseInt(
                            InvoiceDetailTableAdapter.GetgetHUomQtSum(
                                    itemList.get(i).getInvoiceNo(),
                                    itemList.get(i).getItemId()
                            )
                    );

                    int OldLQty = Integer.parseInt(
                            InvoiceDetailTableAdapter.GetgetLUomQtySum(
                                    itemList.get(i).getInvoiceNo(),
                                    itemList.get(i).getItemId()
                            )
                    );

                    if (itemList.get(i).getConfirmFlagN().equals("N") && (((OldHQty < Integer.parseInt(itemList.get(i).getEcaseInvqty())) || (Integer.parseInt(itemList.get(i).getCaseQty()) == 0) || (Integer.parseInt(itemList.get(i).getEcaseInvqty()) == 0)) && ((OldLQty < Integer.parseInt(itemList.get(i).getEpieceInvqty())) || (Integer.parseInt(itemList.get(i).getPieceQty()) == 0) || (Integer.parseInt(itemList.get(i).getEpieceInvqty()) == 0)) )) {

                    } else {

                        TempRestrictedReturnTableAdapter.updateFlag(
                                itemList.get(i).getItemId(),
                                "Y",
                                itemList.get(i).getInvoiceNo(),
                                PageName,
                                "S"
                        );

                        String pair = itemList.get(i).getItemId()
                                + "|" + itemList.get(i).getInvoiceNo();

                        if (result.isEmpty()) {
                            result = pair;
                        } else {
                            result = result + "," + pair;
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return result.isEmpty() ? "Y" : result;
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("proceed")) {
            if (itemList.size() > 0) {

                if (!getCalculatedBatchNew().equals("Y")) {
                    ResReturnInvoiceErrorFragment undoDialogFragment = new ResReturnInvoiceErrorFragment();
                    Bundle bundle = new Bundle();
                    bundle.putString("isPage", "Return");
                    bundle.putString("itemInvoice", getCalculatedBatchNew());
                    bundle.putString("isIssue", "finalQtyIssue");
                    undoDialogFragment.setArguments(bundle);
                    undoDialogFragment.show(getSupportFragmentManager(), "undo");
                }
                else {

                    String flag = "N";
                    ArrayList<BatchArrayListInvoice> model;
                    model = TempRestrictedReturnBatchTableAdapter.getAllBatchDataWithFlag(customer_id, PageName, "N");
                    for (int i = 0; i < model.size(); i++) {
                        boolean allApprovedN = TempRestrictedReturnBatchTableAdapter.isAllApprovalStatusEmptyOrNull(model.get(i).getItemId(), model.get(i).getInvoiceNumber(), model.get(i).getSpec(), customer_id, PageName, "N");
                        if (allApprovedN) {
                            flag = "Y";
                            break;
                        } else {
                            flag = "N";
                        }

                    }

                    String flagBuyBack = "N";
                    ArrayList<BatchArrayListInvoice> model1;
                    model1 = TempBuyBackReturnBatchTableAdapter.getAllBatchDataWithFlag("N");
                    for (int i = 0; i < model1.size(); i++) {
                        boolean allApprovedN = TempBuyBackReturnBatchTableAdapter.isAllApprovalStatusEmptyOrNull(model1.get(i).getItemId(), model1.get(i).getInvoiceNumber(), model1.get(i).getSpec(), PageName, "N");
                        if (allApprovedN) {
                            flagBuyBack = "Y";
                            break;
                        } else {
                            flagBuyBack = "N";
                        }

                    }

                    String approvalString = "";
                    String batchApprovalString = "";

                    boolean hasRestrictedReturn = (LoginSharedPref.getRotRestrictedReturnApproval().contains("GR") && PageName.equals("GR")) ||
                            (LoginSharedPref.getRotRestrictedReturnApproval().contains("BR") && PageName.equals("BR"));

                    boolean hasBatchEdit = (LoginSharedPref.getRotEnablebatchitemeditApproval().contains("GR") && PageName.equals("GR")) ||
                            (LoginSharedPref.getRotEnablebatchitemeditApproval().contains("BR") && PageName.equals("BR"));

                    if (hasRestrictedReturn) {
                        approvalString = "R";
                    }
                    if (hasBatchEdit) {
                        batchApprovalString = "B";
                    }
                    int manualCount = TempRestrictedReturnBatchTableAdapter.IsManualaBtchExists(PageName, "M");
                    int manualApprovalStatus = TempRestrictedReturnBatchTableAdapter.getNullOrEmptyApprovalStatusCount("M", "Y", PageName);

                    int returnCount = TempRestrictedReturnTableAdapter.IsExists();
                    int getNullOrEmptyApprovalStatusCount = TempRestrictedReturnTableAdapter.getNullOrEmptyApprovalStatusCount(PageName);


                    if ((approvalString.equals("R") && returnCount > 0 && (getNullOrEmptyApprovalStatusCount > 0 || (flag.equals("Y") || flagBuyBack.equals("Y")))) || (batchApprovalString.equals("B") && manualCount > 0 && manualApprovalStatus > 0)) {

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

                        }
                    } else {

                        saveData();
                    }
                }
            }
        }
        if (String.valueOf(tag).equals("back")) {
            TempRestrictedReturnTableAdapter.deleteByPageName(PageName);
            RRTempInvoiceBatchTableAdapter.deleteTempTableBatch();
            if(pKey.equals("0")) {
                TempRestrictedReturnBatchTableAdapter.deleteByPageName(PageName);
                TempBuyBackReturnBatchTableAdapter.deleteByPageName(PageName);
            }

            if (PageName.equals("GR")) {
                SalesTransactionHeaderTableAdapter.updateResGrReturnApprovalId("");

                Intent intent = new Intent(ReturnActivity.this, GoodReturnHomeDynamicActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("payment_type", payment_type);
                intent.putExtra("isPage", "salesNew");
                startActivity(intent);
                finish();
            }
            else{
                SalesTransactionHeaderTableAdapter.updateResReturnBrApprovalId("");

                Intent intent = new Intent(ReturnActivity.this, BadReturnHomeDynamicActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("payment_type", payment_type);
                intent.putExtra("isPage", "salesNew");
                startActivity(intent);
                finish();
            }
        }
        else if(String.valueOf(tag).equals("invoiceClick")) {
            Intent intent = new Intent(ReturnActivity.this, RestrictedReturnInvNewActivity.class);
            intent.putExtra("customer_id", customer_id);
            intent.putExtra("transaction_id", transaction_id);
            intent.putExtra("payment_type", payment_type);
            intent.putExtra("PageName", PageName);
            intent.putExtra("retType", "RE");
            startActivity(intent);
            finish();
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
            if (value.contains("RS") && gr.contains("RE")) {
                if (chequeImageBitmap == null) {
                    showAlertDialog("Alert", "Image is Mandatory", "Ok", "", "alert");
                    return false;
                }

            }

        }

        else if (PageName.equals("BR")) {
            String value1 = (LoginSharedPref.getGrImage());
            String br = (LoginSharedPref.getBRImage_Mandatory());
            if (value1.contains("RS") && br.contains("RE")) {
                if (chequeImageBitmap == null) {
                    showAlertDialog("Alert", "Image is Mandatory", "Ok", "", "alert");
                    return false;
                }

            }

        }
        //String upc = RouteItemsTableAdapter.getPrdUpc(item_id);
        //int  totQty = (Integer.parseInt(tvCsElgQty.getText().toString()) * Integer.parseInt(upc)) +  Integer.parseInt(tvPcElgQty.getText().toString());
        //int totPcQty = totQty - Integer.parseInt(etCsRtnQty.getText().toString()) * Integer.parseInt(upc);
        //Log.d("totqty",String.valueOf(totPcQty));

        double csQty = 0.0;
        double pcQty = 0.0;
        double batchQty = 0.0;

        try {
            csQty = toDouble(etCsRtnQty.getText().toString().replace(",", ""));
            pcQty = toDouble(etPcRtnQty.getText().toString().replace(",", ""));
            batchQty = toDouble(etBatchQtyReturn.getText().toString().replace(",", ""));
        } catch (NumberFormatException e) {
            csQty = 0.0;
            pcQty = 0.0;
        }
        if (item_id.equals("0")) {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Select_item), getResources().getString(R.string.ok), "", "alert");
            return false;
            //} else if (deliveryNoteList.get(deliveryNoteSpinner.getSelectedItemPosition()).getId().equals("0")) {
        } else if (tvDelNoteName.getText().toString().equals(getResources().getString(R.string.select_delivery_note))) {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Select_delivery_note), getResources().getString(R.string.ok), "", "alert");
            return false;
        } else if (reasonList.get(reasonSpinner.getSelectedItemPosition()).getId().equals("0")) {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Select_reason), getResources().getString(R.string.ok), "", "alert");
            return false;
        }else if ((spec.equals("N") || spec.equals("S")) && etCsRtnQty.getText().toString().equals("") && etPcRtnQty.getText().toString().equals("")) {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Enter_return_case_piece_quantity), getResources().getString(R.string.ok), "", "alert");
            return false;
        } else if ((spec.equals("N") || spec.equals("S")) &&etCsRtnQty.getText().toString().equals("0") && etPcRtnQty.getText().toString().equals("0")) {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Return_case_piece_quantity_should_be_greater_than_zero), getResources().getString(R.string.ok), "", "alert");
            return false;
        }else if ((spec.equals("N") || spec.equals("S")) && csQty == 0.0 && pcQty == 0.0) {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Return_case_piece_quantity_should_be_greater_than_zero), getResources().getString(R.string.ok), "", "alert");
            return false;
        }
//        else if (Integer.parseInt(etCsRtnQty.getText().toString()) > Integer.parseInt(tvCsElgQty.getText().toString())) {
//            showAlertDialog("Alert", "Return case quantity should not be greater than eligible case quantity", "OK", "", "alert");
//            return false;
//        }
        else if (toDouble(etCsRtnQty.getText().toString()) > toDouble(tvCsElgQty.getText().toString())) {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_Hihgher_Uom_qty_is_greater_than_Eligibile_Hihgher_Uom_qty), getResources().getString(R.string.ok), "", "alert");
            return false;
        } else if (toDouble(etPcRtnQty.getText().toString()) > toDouble(tvPcElgQty.getText().toString())) {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_Lower_Uom_qty_is_greater_than_Eligibile_Lower_Uom_qty), getResources().getString(R.string.ok), "", "alert");
            return false;
        } else if (spec.equals("Y") && etBatchQtyReturn.getText().toString().equals("") ) {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Enter_return_batch_quantity), getResources().getString(R.string.ok), "", "alert");
            return false;
        } else if (spec.equals("Y") && etBatchQtyReturn.getText().toString().equals("0")) {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Return_batch_quantity_should_be_greater_than_zero), getResources().getString(R.string.ok), "", "alert");
            return false;
        } else if (spec.equals("Y") && toDouble(etBatchQtyReturn.getText().toString()) > toDouble(tvBatchElgQty.getText().toString())) {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Entered_batch_qty_is_greater_than_Eligibile_batch_qty), getResources().getString(R.string.ok), "", "alert");
            return false;
        }else if (spec.equals("Y") && batchQty == 0.0) {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Return_batch_quantity_should_be_greater_than_zero), getResources().getString(R.string.ok), "", "alert");
            return false;
        }
        else {
            return true;
        }

    }

    public Boolean isExists(String itms_id, String sal_id) {
        for (int i = 0; i < itemList.size(); i++) {
//            if (previousReturnDetailsDataModels.get(i).getDln_id().equals(dln_id) &&
//                    previousReturnDetailsDataModels.get(i).getItem_id().equals(itms_id))
//            if ( //sales_details.get(i).getSalNumber().equals(sal_id) &&
//                    sales_details.get(i).getCld_itm_id().equals(itms_id)) {
//                return true;
//            }
            if (itemList.get(i).getInvoiceNo().equals(sal_id) &&
                    itemList.get(i).getItemId().equals(itms_id)
                    &&
                    itemList.get(i).getTransTypenew().equals(PageName)) {
                return true;
            }
        }

        return false;
    }
    public Boolean isBatchNonExists(String itms_id, String sal_id,String spec) {
        for (int i = 0; i < itemList.size(); i++) {
//            if (previousReturnDetailsDataModels.get(i).getDln_id().equals(dln_id) &&
//                    previousReturnDetailsDataModels.get(i).getItem_id().equals(itms_id))
//            if ( //sales_details.get(i).getSalNumber().equals(sal_id) &&
//                    sales_details.get(i).getCld_itm_id().equals(itms_id)) {
//                return true;
//            }
//            if (sales_details.get(i).getSalNumber().equals(sal_id) &&
//                    sales_details.get(i).getCld_itm_id().equals(itms_id)
//                &&
//                sales_details.get(i).getTransTypenew().equals(PageName)) {
//                return true;
//            }

            if(spec.equals("Y")){
                return false;
            }else {
                if (itemList.get(i).getInvoiceNo().equals(sal_id) &&
                        itemList.get(i).getItemId().equals(itms_id) &&
                        itemList.get(i).getTransTypenew().equals(PageName)) {
                    return true;
                }
            }
        }

        return false;
    }
    public Boolean isItemInvoiceExists(String itms_id, String sal_id) {
        for (int i = 0; i < itemList.size(); i++) {
            // Check if the item exists in the sales_details
            if (itemList.get(i).getItemId().equals(itms_id)) {
                // If the item exists but the sal_id does not match, return true
                if (!itemList.get(i).getInvoiceNo().equals(sal_id)) {
                    return true;
                }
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
//        sales_details.clear();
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
        GoogleApiClient googleApiClient = new GoogleApiClient.Builder(ReturnActivity.this)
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
                        client = LocationServices.getFusedLocationProviderClient(ReturnActivity.this);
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
                                    ReturnActivity.this, 1000);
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

    private void saveData() {
        try{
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
                    SalesTransactionHeaderTableAdapter.updateGoodReturnAmount(headerkey, Double.parseDouble(stvSubTotalAmt.trim()));
                    SalesTransactionHeaderTableAdapter.updateGoodReturnVatAmount(headerkey, vat);
                } else {
                    SalesTransactionHeaderTableAdapter.updateBadReturnAmount(headerkey, Double.parseDouble(stvSubTotalAmt.trim()));
                    SalesTransactionHeaderTableAdapter.updateBadReturnVatAmount(headerkey, vat);
                }
                //SalesTransactionHeaderTableAdapter.updateInvoiceAmount(headerkey,-tot);
                //SalesTransactionHeaderTableAdapter.updateBadReturnVatAmount(headerkey,-vat);
                if (headerkey > 0) {
                    ArrayList<SalesDetailDataModel> chmodel = new ArrayList<>();
                    Double totdiscnew = 0.0;
                    for (int i = 0; i < itemList.size(); i++) {
                        if (!((itemList.get(i).getCaseQty().equals("0")) & (itemList.get(i).getPieceQty().equals("0")))) {
                            SalesDetailDataModel list = new SalesDetailDataModel();
                            list.setCld_clr_id(String.valueOf(headerkey));

                            //totdiscnew=totdiscnew+Double.parseDouble(sales_details.get(i).getDiscount());
                            list.setCld_itm_id(itemList.get(i).getItemId());
                            list.setRsn_id(itemList.get(i).getRsn_id());
                            list.setRet_Invoice_No(itemList.get(i).getInvoiceNo());
                            list.setH_uom_price(itemList.get(i).getCasePrice());
                            if (itemList.get(i).getPrn_trn_id() == null || itemList.get(i).getPrn_trn_id().equals("null")) {
                                list.setPrm_trn_id("");
                            } else {
                                list.setPrm_trn_id(itemList.get(i).getPrn_trn_id());
                            }
//                        TempRestrictedReturnBatchTableAdapter.updateBatchFlag("Y", itemList.get(i).getItemId(), itemList.get(i).getInvoiceNo(), itemList.get(i).getSpec());

                            if (String.valueOf(PageName).toString().trim().equals("GR")) {
                                if (itemList.get(i).getCasePrice().equals("0")) {
                                    list.setTransactionType("BBFGR");
                                } else {
                                    list.setTransactionType("GR");

                                }
                            } else {
                                if (itemList.get(i).getCasePrice().equals("0")) {
                                    list.setTransactionType("BBFBR");
                                } else {

                                    list.setTransactionType("BR");
                                }
                            }
                            list.setRetType("RE");
                            list.setTransTypenew(itemList.get(i).getTransTypenew());
                            list.setL_uom_price(itemList.get(i).getPiecePrice());
                            list.setH_uom_qty(itemList.get(i).getCaseQty());
                            list.setL_uom_qty(itemList.get(i).getPieceQty());
                            list.setH_uom_upc(itemList.get(i).getH_uom_upc());
                            list.setL_uom_upc(itemList.get(i).getL_uom_upc());
                            list.setH_uom_id(itemList.get(i).getH_uom_id());
                            list.setL_uom_id(itemList.get(i).getL_uom_id());

                            list.setSal_id(itemList.get(i).getSal_id());
                            list.setSpa_prm_id(itemList.get(i).getPrm_id());
                            list.setApprovalStatus(itemList.get(i).getApprovalStatus());
                            list.setApprovalReasonId(itemList.get(i).getApprovalReasonId());
                            list.setElgretcaseQty(itemList.get(i).getEcaseqty());
                            list.setEcaseInvqty(itemList.get(i).getEcaseInvqty());
                            list.setElgretpieceQty(itemList.get(i).getEpieceqty());
                            list.setEpieceInvqty(itemList.get(i).getEpieceInvqty());
                            list.setElgInvHuom(itemList.get(i).getElgInvHuom());
                            list.setElgHUom(itemList.get(i).getElgHUom());
                            list.setElgLUom(itemList.get(i).getElgLUom());
                            list.setElgInvLUom(itemList.get(i).getElgInvLUom());
                            list.setLineTotal(itemList.get(i).getAmount());
                            list.setConfirmFlag(itemList.get(i).getConfirmFlag());
                            list.setConfirmFlagN(itemList.get(i).getConfirmFlagN());
                            list.setInvoice_item(itemList.get(i).getInvoice_item());
                            if(itemList.get(i).getWeighing_item().equals("N")){
                                int oddTotalQty = Integer.parseInt(itemList.get(i).getCaseQty()) * Integer.parseInt(itemList.get(i).getH_uom_upc()) + (Integer.parseInt(itemList.get(i).getPieceQty()) * Integer.parseInt(itemList.get(i).getL_uom_upc()));
                                list.setOdd_TotalQty(String.valueOf(oddTotalQty));
                            } else{
                                double oddTotalQty = Double.parseDouble(itemList.get(i).getCaseQty()) * Double.parseDouble(itemList.get(i).getH_uom_upc()) + (Double.parseDouble(itemList.get(i).getPieceQty()) * Double.parseDouble(itemList.get(i).getL_uom_upc()));
                                list.setOdd_TotalQty(String.valueOf(oddTotalQty));
                            }
                            //list.setVatPercent(CustomerItemsTableAdapter.getSingleVatPercent(customer_id, sales_details.get(i).getCld_itm_id()));
                            list.setVatPercent(RouteItemsTableAdapter.getvatpercentage(customer_id, itemList.get(i).getItemId()));
//                        list.setUpc(sales_details.get(i).getUpc());
                            list.setSpec(itemList.get(i).getSpec());
                            list.setWeighing_item(itemList.get(i).getWeighing_item());
                            list.setTotalpcs(itemList.get(i).getTotalQty());
                            list.setDiscount("-" + itemList.get(i).getDiscount());
                            //totdiscnew=totdiscnew+Double.parseDouble(sales_details.get(i).getDiscount());
                            if (!(itemList.get(i).getItem_img() == null)) {

                                list.setItem_img(itemList.get(i).getItem_img());
                            } else {
                                list.setItem_img(null);
                            }
                            chmodel.add(list);
                        }
                        ArrayList<BatchArrayListInvoice> batchlist;
                        ArrayList<BatchArrayListInvoice> batchlist1;
                        batchlist1 = TempBuyBackReturnBatchTableAdapter.getAllSerialData(itemList.get(i).getItemId(), itemList.get(i).getInvoiceNo(), "S", PageName);
                        for (int k = 0; k < batchlist1.size(); k++) {
                            BuyBackReturnBatchTableAdapter.updateStatus("Y", batchlist1.get(k).getBatch_Code(), batchlist1.get(k).getRequestNumber(), batchlist1.get(k).getItemId(), "S");

                        }
                    }
                    SalesTransactionDetailTableAdapter.insertAllResReturnDetails(chmodel);


                    if (logFile != null) {
                        logFile.generateHeadLineLog("Good Return data");
                        logFile.generateKeyValueLog("CustomerID", customer_id);
                        logFile.generateKeyValueLog("TransactionID", transaction_id);
//                    logFile.generateKeyValueLog("Remark", remark);
                        logFile.generateKeyValueLog("Subtotal", tvSubTotalAmt.getText().toString().trim());
                        logFile.generateKeyValueLog("Vat", tvVatAmt.getText().toString().trim());
                        logFile.generateKeyValueLog("Total", stvHeaderTotalAmount.trim());
                        logFile.generateKeyValueLog("GeoCode", geoData.getLatLong());
                        logFile.generateKeyValueLog("GeoName", geoData.getAddress());
                        logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
                        logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
                        logFile.generateKeyValueLog("Status", "success");

                        String head = "\n\t" + "ItemId" + "\t" + "salId" + "\t" + "ReasonID" + "\t"
                                + "casePrice" + "\t" + "piecePrice" + "\t" + "EQty" + "\t" + "RQty";
                        logFile.generateValueLog(head);
                        for (int i = 0; i < itemList.size(); i++) {
                            String value = " " + itemList.get(i).getItemId() + "\t      " +
                                    itemList.get(i).getSal_id() + "\t         " +
                                    itemList.get(i).getRsn_id() + "\t          " +
                                    itemList.get(i).getCasePrice() + "\t        " +
                                    itemList.get(i).getPiecePrice();
//                                    itemList.get(i).getRcaseqty() + "\t         " +
//                                    itemList.get(i).getRpieceqty();
                            logFile.generateValueLog(value);
                        }

                    }
                    TempRestrictedReturnTableAdapter.deleteTempTable();

//                sales_details.clear();
//                itemList.clear();
//                returnAdapter.notifyDataSetChanged();
//                Toast.makeText(this, getResources().getString(R.string.Successfully_added), Toast.LENGTH_SHORT).show();

                    Intent intent = new Intent(ReturnActivity.this, NewSalesJobDynamicActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("payment_type", payment_type);
                    intent.putExtra("isPage", "salesNew");
                    startActivity(intent);
                    this.finish();


                }
            } else {

                if (PageName != null && PageName.trim().equals("GR")){
                    SalesTransactionHeaderTableAdapter.updateGoodReturnAmountNew(0.0);
                    SalesTransactionHeaderTableAdapter.updateGoodReturnVatAmountNew(0.0);
                } else {
                    SalesTransactionHeaderTableAdapter.updateBadReturnAmountNew(0.0);
                    SalesTransactionHeaderTableAdapter.updateBadReturnVatAmountNew(0.0);
                }
                SalesTransactionDetailTableAdapter.deletetrxndetailwithType(PageName);
//                sales_details.clear();
                itemList.clear();
                Intent intent = new Intent(ReturnActivity.this, NewSalesJobDynamicActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("payment_type", payment_type);
                intent.putExtra("isPage", "salesNew");

                startActivity(intent);
                this.finish();
            }
        } catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
        }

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
                    Toast.makeText(ReturnActivity.this, getResources().getString(R.string.Image_Added), Toast.LENGTH_SHORT).show();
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
                    Toast.makeText(ReturnActivity.this, getResources().getString(R.string.Failed_ar), Toast.LENGTH_SHORT).show();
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
            // saveImage(thumbnail);
            Toast.makeText(ReturnActivity.this, getResources().getString(R.string.Image_Added), Toast.LENGTH_SHORT).show();
        }else if (requestCode == 3) {
            if (resultCode == RESULT_OK) {
//                String count= data.getStringExtra("InvCount");
                item_id = data.getStringExtra("ItemCode");
                item_code = data.getStringExtra("prdCode");
                item_name = data.getStringExtra("ItemName");
                tvItemName.setText(item_code +" - "+item_name);
                spec = data.getStringExtra("spec");
                weighingItem = data.getStringExtra("weighingItem");
                reasonSpinner.setSelection(0);
                if(spec.equals("Y")){

                    cvBatch.setVisibility(View.VISIBLE);
                    tvTotalAmountDivider.setVisibility(View.INVISIBLE);
                    tvTotalAmt.setVisibility(View.INVISIBLE);
                    tvTotalAmountLabel.setVisibility(View.INVISIBLE);
                }else {
                    tvDelNoteName.setText(getText(R.string.select_delivery_note));
                    cvBatch.setVisibility(View.GONE);
                    tvTotalAmountDivider.setVisibility(View.VISIBLE);
                    tvTotalAmt.setVisibility(View.VISIBLE);
                    tvTotalAmountLabel.setVisibility(View.VISIBLE);
                }
                priceCalculation(0);
                etCsRtnQty.clearFocus();

                tvCsElgQty.setText("0");
                tvPcElgQty.setText("0");

                etCsRtnQty.setText("0");

                etPcRtnQty.setText("0");
                tvElg_H_uom.setText("");
                tvElg_L_uom.setText("");
                tvRet_H_uom.setText("");
                tvRet_L_uom.setText("");
                tvRet_H_uom_id.setText("");
                tvRet_L_uom_id.setText("");
                tvElg_H_uom_id.setText("");
                tvElg_L_uom_id.setText("");
                delNoteId = "0";
                delNoteName = "";
                inv_date="";
                etCsRtnQty.setEnabled(false);
                etPcRtnQty.setEnabled(false);

//                if(spec.equals("Y")){
//                    btnAddBatch.setVisibility(View.VISIBLE);
//                    btnAddItem.setVisibility(View.GONE);
//                    btnAddSerial.setVisibility(View.GONE);
//                }else
                if(spec.equals("S")){
                    btnAddSerial.setVisibility(View.VISIBLE);
                    btnAddItem.setVisibility(View.GONE);
                    btnAddBatch.setVisibility(View.GONE);
                }else {
                    btnAddBatch.setVisibility(View.GONE);
                    btnAddSerial.setVisibility(View.GONE);
                    btnAddItem.setVisibility(View.VISIBLE);
                }
//                        setSpinnerDeliveryNote(item_id);
            }
        }else if (requestCode == 4) {
            if(resultCode == RESULT_OK) {
                try {
                    Bitmap receiptImageBitmap = null;
                    String reasonName,delNumber,lowerReturnPrice,Huom, HuomVal, Luom, LuomVal, customerId, paymentType, itemName, spec, prdId, delHUomName, delLUomName,reqHuomUPC,reqLuomUpc,higherReturnPrice,weighing;
                    String Index, reasonId,caseElgQty,pieceElgQty,prmId,Disc,DelNoteId;
                    Huom = data.getStringExtra("Huom");
                    HuomVal = data.getStringExtra("HuomVal");
                    Luom = data.getStringExtra("Luom");
                    LuomVal = data.getStringExtra("LuomVal");
                    customerId = data.getStringExtra("customer_id");
                    paymentType = data.getStringExtra("payment_type");
                    itemName = data.getStringExtra("ItemName");
                    spec = data.getStringExtra("spec");
                    weighing = data.getStringExtra("weighingItem");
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
                    delNumber = data.getStringExtra("delNumber");
                    caseElgQty = data.getStringExtra("caseElgQty");
                    pieceElgQty = data.getStringExtra("pieceElgQty");
                    prmId = data.getStringExtra("prmId");
                    Disc = data.getStringExtra("Disc");
                    DelNoteId = data.getStringExtra("delNoteId");
                    byte[] byteArray1 = data.getByteArrayExtra("receiptImage");
                    if (byteArray1 != null) {
                        receiptImageBitmap = BitmapFactory.decodeByteArray(byteArray1, 0, byteArray1.length);
                    }else {

                    }
//                    confirmDetailData(prdId,delNumber,DelNoteId,prmId,Disc,spec,receiptImageBitmap, Huom, Luom, delHUomName, delLUomName, HuomVal, LuomVal,caseElgQty,pieceElgQty, reasonId,reasonName,reqHuomUPC,reqLuomUpc,higherReturnPrice,lowerReturnPrice,customerId,paymentType,itemName);
                    returnSerialData(prdId,delNumber,DelNoteId,prmId,Disc,spec,receiptImageBitmap, Huom, Luom, delHUomName, delLUomName, HuomVal, LuomVal,caseElgQty,pieceElgQty, reasonId,reasonName,customerId,itemName,weighing);
                }
                catch (Exception e){
                    showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
                }
            }
        }else if (requestCode == 5) {
            if(resultCode == RESULT_OK) {
                try {
                    getItemdata();

                }
                catch (Exception e){
                    showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
                }
            }
        }
    }

    private void returnSerialData(String prd_ID,String delNumber,String DelNoteId,String prmId,String disc,String spec,Bitmap imgReceipt, String HUom, String LUom, String HUomName, String LUomName, String HQty, String LQty,String caseElgQty,String pieceElgQty, String reasonId,String reasonName,String customerId,String itemName,String weighing) {
        String SalID = ReturnItemsTableAdapter.getSalID(delNumber);
        int exist = SalesPromoAssignItemsTableAdapter.exitsSalID(SalID, tvPrm_Id.getText().toString().trim());

        double EcsQtyoldupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_id, tvElg_H_uom_id.getText().toString()));
        double EpcQtyoldupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_id, tvElg_L_uom_id.getText().toString()));
        double EpcQtyold = Integer.parseInt(tvPcElgQty.getText().toString().trim());

        double EcsQty = 0;
        if ( etCsRtnQty.getText().toString().trim().equals("")){
            EcsQty = 0;
        }else{
            EcsQty =   Double.parseDouble(etCsRtnQty.getText().toString().trim());}

        double EpcQty = 0;
        if ( etPcRtnQty.getText().toString().trim().equals("")){
            EpcQty = 0;
        }else{
            EpcQty = Double.parseDouble(etPcRtnQty.getText().toString().trim());
        }
        double EQty = (EcsQty * EcsQtyoldupc) + (EpcQty * EpcQtyoldupc);
        double qty =0;
        double offlineqty=0;
        double newEQty = 0;
        double qualqty=0;


        try {
            qty = SalesPromoAssignItemsTableAdapter.GetDataNewDb(SalID, tvPrm_Id.getText().toString().trim(), customer_id);
            offlineqty = InvoiceHeaderTableAdapter.GetDataNewDb(SalID, tvPrm_Id.getText().toString().trim(), customer_id);
            qty = qty - offlineqty;
            qualqty = SalesPromoAssignItemsTableAdapter.GetQualQtyDb(SalID, tvPrm_Id.getText().toString().trim(), customer_id);

            if (qualqty > 0) {
                Double tmpqty = qty / qualqty;
                Double d1 = EQty * tmpqty;
                newEQty = d1.intValue();
            } else {
                newEQty = 0;
            }
        } catch (Exception ex) {

        }
        if (Integer.parseInt(pKey) > 0) {
            flag = "1";
        }

        ReturnArrayList rwModel = new ReturnArrayList();
        //rwModel.setOrderType(orderList.get(orderTypeSpinner.getSelectedItemPosition()).getName());
        rwModel.setItemName(itemName);
        rwModel.setPrn_trn_id(SalID + "0" + prmId);
        rwModel.setPrm_id(prmId);
        rwModel.setDln_delivery_no(delNumber);
        rwModel.setReason(reasonName);
        int totalQty = Integer.parseInt(HQty) + Integer.parseInt(LQty);
        rwModel.setTotalQty(String.valueOf(totalQty));
//        rwModel.setEcaseqty(caseElgQty);
//        rwModel.setEpieceqty(pieceElgQty);
        rwModel.setEcaseInvqty(ReturnItemsTableAdapter.getRetHUomQty(delNumber, prd_ID));
        rwModel.setEcaseqty(ReturnItemsTableAdapter.getRetHUomQty(delNumber, prd_ID));
        rwModel.setEpieceqty(ReturnItemsTableAdapter.getRetLUomQty(delNumber, prd_ID));
        rwModel.setEpieceInvqty(ReturnItemsTableAdapter.getRetLUomQty(delNumber, prd_ID));
        rwModel.setElgHUom(ReturnItemsTableAdapter.getHUomID(delNumber, prd_ID));
        rwModel.setElgLUom(ReturnItemsTableAdapter.getLUomID(delNumber, prd_ID));
        rwModel.setCaseQty(HQty);
        rwModel.setPieceQty(LQty);
        rwModel.setH_uom_id(HUom);
        rwModel.setL_uom_id(LUom);
        rwModel.setH_uom_name(HUomName);
        rwModel.setL_uom_name(LUomName);
        rwModel.setSal_id(delNoteId);
        rwModel.setSpa_prm_id(prmId);
        rwModel.setRsn_id(reasonId);
        rwModel.setItemId(prd_ID);
        rwModel.setTransTypenew(PageName);
        rwModel.setCasePrice(ReturnItemsTableAdapter.getHUomPrice(delNumber, prd_ID));
        rwModel.setPiecePrice(ReturnItemsTableAdapter.getLUomPrice(delNumber, prd_ID));
        int Huomupc1 = Integer.parseInt(ReturnItemsTableAdapter.getHUomUPC(delNumber, prd_ID));
        int Luomupc1 = Integer.parseInt(ReturnItemsTableAdapter.getLUomUPC(delNumber, prd_ID));
        rwModel.setH_uom_upc(String.valueOf(Huomupc1));
        rwModel.setL_uom_upc(String.valueOf(Luomupc1));
        if (imgReceipt == null) {
            rwModel.setItem_img(null);
        } else {

            ByteArrayOutputStream streamReceipt = new ByteArrayOutputStream();
            imgReceipt.compress(Bitmap.CompressFormat.JPEG, 100, streamReceipt);
            byte[] byteArrayReceipt = streamReceipt.toByteArray();
            imgReceipt = null;
//                 String encodedReceipt = Base64.encodeToString(byteArrayReceipt, Base64.DEFAULT);
            rwModel.setItem_img(byteArrayReceipt);
        }
        String vatEnabled = CustomerTableAdapter.getVatEnabled(customer_id);
        if (vatEnabled.equals("")) {
            rwModel.setIsVatEnabled("Y");
        } else {
            rwModel.setIsVatEnabled(vatEnabled);
        }
        //rwModel.setVatPercentage(CustomerItemsTableAdapter.getSingleVatPercent(customer_id, prvModel.getCld_itm_id()));
        rwModel.setVatPercentage(RouteItemsTableAdapter.getvatpercentage(customer_id, item_id));
        String modetype = "";

        modetype = ReturnItemsTableAdapter.
                getModeType(delNumber, prd_ID);
        if (modetype.equals("online")) {
            rwModel.setMode("online");
        } else {
            rwModel.setSal_id("0");
            rwModel.setMode("offline");
        }
        int tot = (Huomupc1 * Integer.parseInt(HQty)) +
                (Luomupc1 * Integer.parseInt(LQty));
        Double Disc = tot * Double.parseDouble(disc);
        rwModel.setDisc(disc);
        rwModel.setDiscount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Disc));
        Double subTotal = Double.parseDouble(HQty) * Double.parseDouble(ReturnItemsTableAdapter.getHUomPrice(delNumber, prd_ID)) +
                Double.parseDouble(LQty) * Double.parseDouble(ReturnItemsTableAdapter.getLUomPrice(delNumber, prd_ID))
                - Disc;
        String SubTot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal);
        rwModel.setAmount(SubTot);
        rwModel.setDiscount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Disc));
        rwModel.setTransTypenew(PageName);
        rwModel.setItemId(item_id);
        rwModel.setSpec(spec);
        rwModel.setApprovalStatus(spec);
        rwModel.setWeighing_item(weighing);
        rwModel.setConfirmFlagN("N");
        rwModel.setConfirmFlag("N");
        rwModel.setOrdId(ReturnItemsTableAdapter.getOrderID(delNoteId, prd_ID));
        if (String.valueOf(PageName).toString().trim().equals("GR")) {
            rwModel.setTransactionType("GR");
        } else {
            rwModel.setTransactionType("BR");
        }
        int itmIdM = TempRestrictedReturnTableAdapter.IsItemExits(prd_ID, delNumber, PageName, "M");

        if (itmIdM == 0) {
            int itmId = TempRestrictedReturnTableAdapter.IsItemExits(prd_ID, delNumber, PageName, "S");
            if (itmId == 0) {
                TempRestrictedReturnTableAdapter.insertReturnDetail(rwModel, PageName, "S");
            }
            getItemdata();

            String approvalString = "";
            String batchApprovalString = "";

            boolean hasRestrictedReturn = (LoginSharedPref.getRotRestrictedReturnApproval().contains("GR") && PageName.equals("GR")) ||
                    (LoginSharedPref.getRotRestrictedReturnApproval().contains("BR") && PageName.equals("BR"));
            boolean hasBatchEdit = (LoginSharedPref.getRotEnablebatchitemeditApproval().contains("GR") && PageName.equals("GR")) ||
                    (LoginSharedPref.getRotEnablebatchitemeditApproval().contains("BR") && PageName.equals("BR"));

            if (hasRestrictedReturn) {
                approvalString = "R";
            }
            if (hasBatchEdit) {
                batchApprovalString = "B";
            }
            int manualCount = TempRestrictedReturnBatchTableAdapter.IsManualaBtchExists(PageName,"M");
            int manualApprovalStatus = TempRestrictedReturnBatchTableAdapter.getNullOrEmptyApprovalStatusCount("M","Y",PageName);

            int returnCount = TempRestrictedReturnTableAdapter.IsExists();
            int getNullOrEmptyApprovalStatusCount = TempRestrictedReturnTableAdapter.getNullOrEmptyApprovalStatusCount(PageName);
            int normalApprovalStatus = TempRestrictedReturnBatchTableAdapter.getNullOrEmptyApprovalNormalCountSerial("N",delNumber,PageName);

            if(spec.equals("N")) {
                if ((approvalString.equals("R") && returnCount > 0 && getNullOrEmptyApprovalStatusCount > 0) || batchApprovalString.equals("B") && manualCount > 0 && manualApprovalStatus > 0) {
                    btnProceed.setText(getResources().getString(R.string.send_for_approval));
                } else {
                    btnProceed.setText(getResources().getString(R.string.proceed));
                }
            }else {
                if ((approvalString.equals("R") && returnCount > 0 && normalApprovalStatus > 0) || batchApprovalString.equals("B") && manualCount > 0 && manualApprovalStatus > 0) {
                    btnProceed.setText(getResources().getString(R.string.send_for_approval));
                } else {
                    btnProceed.setText(getResources().getString(R.string.proceed));
                }
            }

            if (exist != 0 && newEQty > 0) {
                Intent intent = new Intent(ReturnActivity.this, ReturnPromotionActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("sal_id", SalID);
                int qty1 = 0;

                try {
                    qty1 = (int) newEQty;
                } catch (NumberFormatException e) {
                    qty1 = 0;
                }

                intent.putExtra("newEQty", String.valueOf(qty1));
//                intent.putExtra("newEQty", String.valueOf(newEQty));
                intent.putExtra("prm_id", tvPrm_Id.getText().toString().trim());
                intent.putExtra("item_id", item_id);
                intent.putExtra("inv_no", tvDelNoteName.getText().toString());
                intent.putExtra("rsnid", reasonList.get(reasonSpinner.getSelectedItemPosition()).getId());
                intent.putExtra("rsn", reasonList.get(reasonSpinner.getSelectedItemPosition()).getName());
                if (PageName.equals("GR")) {
                    intent.putExtra("PageName", "GR");
                } else {
                    intent.putExtra("PageName", "BR");
                }
                startActivity(intent);
                //finish();
            }

            item_id = "0";
            item_code = "";
            item_name = getString(R.string.select_item);
            tvItemName.setText(item_name);
            reasonSpinner.setSelection(0);
            tvDelNoteName.setText(getText(R.string.select_delivery_note));
            priceCalculation(0);
            etCsRtnQty.clearFocus();
            tvCsElgQty.setText("0");
            tvPcElgQty.setText("0");

            etCsRtnQty.setText("");

            etPcRtnQty.setText("");
            tvElg_H_uom.setText("");
            tvElg_L_uom.setText("");
            tvRet_H_uom.setText("");
            tvRet_L_uom.setText("");
            tvRet_H_uom_id.setText("");
            tvRet_L_uom_id.setText("");
            tvElg_H_uom_id.setText("");
            tvElg_L_uom_id.setText("");

            removeExistingImage();

            // tvTotalAmt.setText("0.00");
            tvTotalAmt.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble("0")));

            delNoteId = "0";
            delNoteName = "";
            inv_date = "";
            spec = "";
            weighingItem = "";
            etCsRtnQty.setEnabled(false);
            etPcRtnQty.setEnabled(false);

        }else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Already_add_this_item), getResources().getString(R.string.ok), "", "alert");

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
                list = SalesTransactionDetailTableAdapter.getSalesDetailsReturn(pKey, PageNameNew);
                for (int i = 0; i < list.size(); i++) {

                    double lineTotal = (Double.parseDouble(list.get(i).getH_uom_qty()) *
                            Float.parseFloat(list.get(i).getH_uom_price()) + Double.parseDouble(list.get(i).getL_uom_qty()) *
                            Float.parseFloat(list.get(i).getL_uom_price())) - Float.parseFloat(list.get(i).getDiscount());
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
        } else {

            String casePrice = "0.00", piecePrice = "0.00";
            String HQty = "0", LQty = "0";
            for (int i = 0; i < itemList.size(); i++) {

                if (itemList.get(i).getCaseQty() == null || itemList.get(i).getCaseQty().isEmpty()) {
                    HQty = "0";
                    casePrice = "0.00";
                }else {
                    HQty = itemList.get(i).getCaseQty();
                    casePrice = itemList.get(i).getCasePrice();

                }

                if (itemList.get(i).getPieceQty() == null || itemList.get(i).getPieceQty().isEmpty()) {
                    LQty = "0";
                    piecePrice = "0.00";
                }else {
                    LQty = itemList.get(i).getPieceQty();
                    piecePrice = itemList.get(i).getPiecePrice();

                }

                double lineTotal = ((Double.parseDouble(HQty) *
                        Float.parseFloat(casePrice) + Double.parseDouble(LQty) *
                        Float.parseFloat(piecePrice)) - Float.parseFloat(itemList.get(i).getDiscount()));
                subTotal = subTotal + lineTotal;
                if (itemList.get(i).getIsVatEnabled().equals("Y")) {
                    double vat = (Double.parseDouble(itemList.get(i).getVatPercentage()) / 100) * lineTotal;
                    vatPercent = vatPercent + vat;
                }
            }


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
            for (int i = 0; i < itemList.size(); i++) {
                double lineTotal = ((Double.parseDouble(itemList.get(i).getCaseQty()) *
                        Float.parseFloat(itemList.get(i).getCasePrice()) + Double.parseDouble(itemList.get(i).getPieceQty()) *
                        Float.parseFloat(itemList.get(i).getPiecePrice())) - Float.parseFloat(itemList.get(i).getDiscount()));
                subTot = subTot + lineTotal;
                if (itemList.get(i).getIsVatEnabled().equals("Y")) {
                    double vat = (Double.parseDouble(itemList.get(i).getVatPercentage()) / 100) * lineTotal;
                    vatLast = vatLast + vat;
                }
            }


            tvSubTotalAmt.setText("-" + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTot) + " ");
            stvSubTotalAmt=("-" + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTot) + " ");
            tvVatAmt.setText("-" + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vatLast) + " ");
            stvVatAmt=("-" + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vatLast) + " ");
            tvHeaderTotalAmount.setText(StartEndDayProcessSharedPref.getCurrency() + " -" + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTot + vatLast) + " ");
            stvHeaderTotalAmount=(StartEndDayProcessSharedPref.getCurrency() + " -" + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTot + vatLast) + " ");

        }
    }

    @Override
    public void TextChange(int pos, int index, String val) {

        //priceCalculation();
        //nwPeviousReturnAdapter.notifyItemChanged(pos);
    }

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
//            sales_details.remove(pos);
            itemList.remove(pos);

            getItemdata();



        } catch (Exception ex) {


        }
        //       returnAdapter.notifyDataSetChanged();
//        returnAdapter.notifyItemRemoved(pos);
//        returnAdapter.notifyItemRangeChanged(pos, itemList.size());
        priceCalculation(0);

        String approvalString = "";
        String batchApprovalString = "";

        boolean hasRestrictedReturn = (LoginSharedPref.getRotRestrictedReturnApproval().contains("GR") && PageName.equals("GR")) ||
                (LoginSharedPref.getRotRestrictedReturnApproval().contains("BR") && PageName.equals("BR"));
        boolean hasBatchEdit = (LoginSharedPref.getRotEnablebatchitemeditApproval().contains("GR") && PageName.equals("GR")) ||
                (LoginSharedPref.getRotEnablebatchitemeditApproval().contains("BR") && PageName.equals("BR"));

        if (hasRestrictedReturn) {
            approvalString = "R";
        }
        if (hasBatchEdit) {
            batchApprovalString = "B";
        }
        int manualCount = TempRestrictedReturnBatchTableAdapter.IsManualaBtchExists(PageName,"M");
        int manualApprovalStatus = TempRestrictedReturnBatchTableAdapter.getNullOrEmptyApprovalStatusCount("M","Y",PageName);

        int returnCount = TempRestrictedReturnTableAdapter.IsExists();
        int getNullOrEmptyApprovalStatusCount = TempRestrictedReturnTableAdapter.getNullOrEmptyApprovalStatusCount(PageName);

        if((approvalString.equals("R") && returnCount > 0 && getNullOrEmptyApprovalStatusCount > 0 )|| batchApprovalString.equals("B") && manualCount > 0 && manualApprovalStatus > 0){
            btnProceed.setText(getResources().getString(R.string.send_for_approval));
        }
        else
        {
            btnProceed.setText(getResources().getString(R.string.proceed));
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
    private void openSettings() {
        Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
        Uri uri = Uri.fromParts("package", getPackageName(), null);
        intent.setData(uri);
        startActivityForResult(intent, 101);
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
    public void AddData(String invno) {
        String s = invno;
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {

            if (tag == PostResReturnRequestBatchitemeditApprovalTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    progressBar.dismiss();

                }
                else {
                    try {
                        progressBar.dismiss();
                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.PostResReturnRequestBatchitemeditApprovalJson, Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {
                            if (res[0][1].contains("Success")) {
//                                save();

                                RestrictedReturnApprovalFragment restrictedReturnApprovalFragment = new RestrictedReturnApprovalFragment();
                                Bundle bundle = new Bundle();
                                bundle.putString("customer_id", customer_id);
                                bundle.putString("transaction_id", transaction_id);
                                bundle.putString("payment_type", payment_type);
                                bundle.putString("retType", retType);
                                bundle.putString("isPage", "salesNew");
                                bundle.putString("PageName", String.valueOf(PageName));
                                bundle.putString("Subtotal", String.valueOf(subtotalnew));
                                bundle.putString("Vat", String.valueOf(vatnew));
                                bundle.putString("Total", String.valueOf(totalamtnew));
                                bundle.putString("transId", res[0][2]);
                                restrictedReturnApprovalFragment.setArguments(bundle);
                                restrictedReturnApprovalFragment.show(getSupportFragmentManager(), "resRequestApprovalFragment");
                                return;
                            } else {
                                showAlertDialog(getResources().getString(R.string.alert), res[0][1],
                                        "OK", "", "returnApproval");
                            }

                        } else {

                        }
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.PostReturnRequestBatchitemeditApprovalPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
            }
            else if (tag == GetResReturnApprovalBatchStatusTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    progressBar.dismiss();
                    getItemdata();
                } else {
                    try {
                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetResReturnApprovalBatchStatusJson, Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {

                            ArrayList<ApprovalStatusList> approvalList = new ArrayList<>();
                            for (int i = 0; i < res.length; i++) {
                                ApprovalStatusList model = new ApprovalStatusList();
                                model.setStatus(res[i][0]);
                                model.setItemId(res[i][1]);
                                model.setReasonId(res[i][2]);
                                model.setInvoiceNo(res[i][3]);
                                model.setBatch_Code(res[i][4]);
                                model.setAddNewBatchFlag(res[i][5]);
                                model.setTransType(res[i][6]);
                                model.setSpec(res[i][7]);
//                            if (retType.equals("OP")) {
//                                SalesTransactionDetailTableAdapter.updateQtyWithReason(res[i][1], res[i][0], res[i][2], PageName, retType);
//                            } else if (retType.equals("RE")) {
                                if(res[i][5].equals("M")){
                                    TempRestrictedReturnBatchTableAdapter.updateQtyWithReasonInvoice(res[i][4],res[i][1], res[i][3],res[i][7], res[i][0], res[i][2], PageName, retType,"M");
                                }else if (res[i][5].equals("N")){
                                    if(res[i][6].equals("BBFGR") || res[i][6].equals("BBFBR")){
                                        TempBuyBackReturnBatchTableAdapter.updateQtyWithReasonInvoice(res[i][4], res[i][1], res[i][3], res[i][7],res[i][0], res[i][2], PageName, res[i][6], "N");
                                    }else {
                                        TempRestrictedReturnBatchTableAdapter.updateQtyWithReasonInvoice(res[i][4], res[i][1], res[i][3],res[i][7], res[i][0], res[i][2], PageName, retType, "N");
                                    }
                                }else {
                                    if(res[i][6].equals("BBFGR") || res[i][6].equals("BBFBR")) {
                                        TempRestrictedReturnTableAdapter.updateStatusWithReasonInvoice(res[i][1], res[i][3], res[i][0], res[i][2], PageName, res[i][6]);
                                    }else {
                                        TempRestrictedReturnTableAdapter.updateStatusWithReasonInvoice(res[i][1], res[i][3], res[i][0], res[i][2], PageName, retType);
                                    }
                                }
//                            }

//                            RouteTableAdapter.UpdateOpnRetSequence();
                                approvalList.add(model);
                                if (String.valueOf(PageName).equals("GR")) {
                                    LoginSharedPref.setIsapprovedReturnGr("Y");
                                } else if (String.valueOf(PageName).equals("BR")) {
                                    LoginSharedPref.setIsapprovedReturnBr("Y");

                                }
                            }
                            progressBar.dismiss();
                            getItemdata();
                            btnProceed.setText(getString(R.string.proceed));
                            btnProceed.setVisibility(View.VISIBLE);

                        } else {

                            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                                progressBar.dismiss();
                            }
                        }
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.GetReturnApprovalBatchStatusPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                    getItemdata();


                }
            }
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == PostResReturnRequestBatchitemeditApprovalTag) {
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.PostResReturnRequestBatchitemeditApprovalPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), PostResReturnRequestBatchitemeditApprovalTag);
        }else if(tag == GetResReturnApprovalBatchStatusTag){
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog(GetResReturnApprovalBatchStatusPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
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

    @Override
    public void resReturnApproval(String transId) {
        getApprovalItemLevelStatus(transId);
    }

    @Override
    public void resReturnError() {
        Intent intent = new Intent(ReturnActivity.this, RestrictedReturnInvNewActivity.class);
        intent.putExtra("customer_id", customer_id);
        intent.putExtra("transaction_id", transaction_id);
        intent.putExtra("payment_type", payment_type);
        intent.putExtra("PageName", PageName);
        intent.putExtra("retType", "RE");
        startActivity(intent);
        finish();
    }
    private void getApprovalItemLevelStatus(String transId) {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            if (!progressBar.isShowing()) {
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(getApplicationContext())
                    .setUrl(URLNEW + GetResReturnApprovalBatchStatusPHP)
                    .setTag(GetResReturnApprovalBatchStatusTag)
                    .setKeys(Constants.GetResReturnApprovalBatchStatusKeys)
                    .setValues(new String[]{transId,LoginSharedPref.getUsrId()})
                    .setListener(this)
                    .setLogfile(true)
                    //.setSupplementary(i)
                    .start();
        } else {
            //showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
            //        getResources().getString(R.string.ok), "", Constants.UserListTag);
        }
    }

    private void sendReturnDataForApproval() {
        try {
            String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);
            String approvalString = "";

            boolean hasRestrictedReturn = (LoginSharedPref.getRotRestrictedReturnApproval().contains("GR") && PageName.equals("GR")) ||
                    (LoginSharedPref.getRotRestrictedReturnApproval().contains("BR") && PageName.equals("BR"));

            boolean hasBatchEdit = (LoginSharedPref.getRotEnablebatchitemeditApproval().contains("GR") && PageName.equals("GR")) ||
                    (LoginSharedPref.getRotEnablebatchitemeditApproval().contains("BR") && PageName.equals("BR"));

            if (hasRestrictedReturn) {
                approvalString += "R";
            }

            if (hasBatchEdit) {
                if (!approvalString.isEmpty()) {
                    approvalString += ",";
                }
                approvalString += "B";
            }

            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                if (!(isFinishing()) && !progressBar.isShowing()) {
                    progressBar.setCancelable(false);
                    progressBar.show();
                }
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.PostResReturnRequestBatchitemeditApprovalPHP)
                        .setTag(PostResReturnRequestBatchitemeditApprovalTag)
                        .setKeys(Constants.PostResReturnRequestBatchitemeditApprovalKeys)
                        .setValues(new String[]{"0",approvalString,LoginSharedPref.getUsrId(),StartEndDayProcessSharedPref.getUdpId(), LoginSharedPref.getRouteId(),PageName,customer_id,"","P",getItemBatchJson(),LoginSharedPref.getRotCompanyCode(),cseID})
                        .setListener(this)
                        .setLogfile(true)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok), "", Constants.UserListTag);
            }
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
        }
    }

    private String getItemBatchJson() {
        String approvalString = "";

        boolean hasRestrictedReturn = (LoginSharedPref.getRotRestrictedReturnApproval().contains("GR") && PageName.equals("GR")) ||
                (LoginSharedPref.getRotRestrictedReturnApproval().contains("BR") && PageName.equals("BR"));

        boolean hasBatchEdit = (LoginSharedPref.getRotEnablebatchitemeditApproval().contains("GR") && PageName.equals("GR")) ||
                (LoginSharedPref.getRotEnablebatchitemeditApproval().contains("BR") && PageName.equals("BR"));

        if (hasRestrictedReturn) {
            approvalString += "R";
        }

        if (hasBatchEdit) {
            if (!approvalString.isEmpty()) {
                approvalString += ",";
            }
            approvalString += "B";
        }

        String RTApprovalString = "";
        String BTApprovalString = "";

        boolean RestrictedReturnAp = LoginSharedPref.getRotRestrictedReturnApproval().contains("GR") ||
                LoginSharedPref.getRotRestrictedReturnApproval().contains("BR");

        boolean BatchEditAP = LoginSharedPref.getRotEnablebatchitemeditApproval().contains("GR") ||
                LoginSharedPref.getRotEnablebatchitemeditApproval().contains("BR");

        if (RestrictedReturnAp) {
            RTApprovalString = "R";
        }
        if (BatchEditAP) {
            BTApprovalString = "B";
        }
        int manualCount = TempRestrictedReturnBatchTableAdapter.IsManualaBtchExists(PageName,"M");

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        if(RTApprovalString.equals("R") && BTApprovalString.equals("B")) {
            vanStockBatchList1 = TempRestrictedReturnTableAdapter.getSalesDetailsReturnNewApp();
        }else if(RTApprovalString.equals("R") && BTApprovalString.equals("")) {
            vanStockBatchList1 = TempRestrictedReturnTableAdapter.getSalesDetailsReturnNewApp();
        }else if(RTApprovalString.equals("") && BTApprovalString.equals("B")) {
            if(manualCount >0){
                vanStockBatchList1 = TempRestrictedReturnTableAdapter.getManualDetailsReturn(PageName);
            }
        }
        for (int i = 0; i < vanStockBatchList1.size(); i++) {
            obj = new JSONObject();
            try {
                Double total = (Double.parseDouble(vanStockBatchList1.get(i).getCaseQty()) * Double.parseDouble(vanStockBatchList1.get(i).getCasePrice()) +
                        (Double.parseDouble(vanStockBatchList1.get(i).getPieceQty()) * Double.parseDouble(vanStockBatchList1.get(i).getPiecePrice())));
//                Double vat1 = (Double.parseDouble(vanStockBatchList1.get(i).getVatPercentage()) / 100) * total;

                String vatStr = vanStockBatchList1.get(i).getVatPercentage();

                double vatPercent = 0.0;

                if (vatStr != null && !vatStr.trim().isEmpty()) {
                    vatPercent = Double.parseDouble(vatStr);
                }

                Double vat1 = (vatPercent / 100) * total;
                String VatTot = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vat1);

                DateTimeModel model2 = new DateTimeModel();
                model2.setValue(vanStockBatchList1.get(i).getBatch_Date());
                model2.setFromFormat(DateTimeModel.DDMMMYYYY);
                model2.setToFormat(DateTimeModel.YYYYMMDD);
                String date = DateTimeUtils.parseTwoDateFormats(model2);
                obj.put("ItemId", vanStockBatchList1.get(i).getItemId());
                obj.put("HigherUOM", vanStockBatchList1.get(i).getH_uom_id());
                obj.put("HigherQty", vanStockBatchList1.get(i).getCaseQty());
                obj.put("LowerUOM", vanStockBatchList1.get(i).getL_uom_id());
                obj.put("LowerQty", vanStockBatchList1.get(i).getPieceQty());
                obj.put("invId",  vanStockBatchList1.get(i).getSal_id());
                obj.put("batchno", vanStockBatchList1.get(i).getBatch_Code());
                obj.put("Expirydate", date);
                obj.put("BatchQty", vanStockBatchList1.get(i).getBatchQty());
                obj.put("Type", approvalString);
                obj.put("Batchtype", vanStockBatchList1.get(i).getAddNewBatchFlag());
                obj.put("radVAT", VatTot);
                obj.put("radGrandTotal", vanStockBatchList1.get(i).getAmount());
                obj.put("ReasonId", vanStockBatchList1.get(i).getRsn_id());
                obj.put("TransType", vanStockBatchList1.get(i).getTransTypenew());
            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        Loggable.d("LoadInJson: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);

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
                }
            }
            if (runOneTimePiece) {
                strText = s.toString().trim();
                if (Integer.parseInt(strText) < Integer.parseInt(tvPcElgQty.getText().toString())) {
                    itemList.get(position).setPieceQty(strText);
                } else {
                    etPcRtnQty.setText("0");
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
}