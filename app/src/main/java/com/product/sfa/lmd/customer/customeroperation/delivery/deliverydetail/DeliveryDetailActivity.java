
package com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail;


import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;

import android.Manifest;
import android.annotation.TargetApi;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.PopupMenu;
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
import com.product.sfa.ManualDownload;
import com.product.sfa.PdfCreatorActivity;
import com.product.sfa.R;
import com.product.sfa.SelectCashTypeFragment;
import com.product.sfa.customer.customeroperation.salesjob.ApprovalStatusList;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.ChangeOrderTypeDialog;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.DeliveryBatch.DeliveryBatchActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.OrderTypeChangeApprovalFragment;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDeliveryActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.customer.customeroperation.salesjob.selectinvoice.OrderDeliveryListener;
import com.product.sfa.fieldservice.servicejob.itemparts.ApprovalListener;
import com.product.sfa.fieldservice.servicejob.itemparts.ApprovalPendingMsgFragment;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.LoadInBatchTableAdapter;
import com.product.sfa.inventory.loadin.loadindetails.LoadInSerialTableAdapter;
import com.product.sfa.inventory.loadin.serial.SerialBatchDataModel;
import com.product.sfa.inventory.loadin.serial.SerialTableAdapter;
import com.product.sfa.lmd.Inventory.loadin.loadinDetail.DeliveryDetailTableAdapter;
import com.product.sfa.lmd.Inventory.loadin.loadinDetail.DeliveryHeaderTableAdapter;
import com.product.sfa.lmd.customer.customeroperation.delivery.DeliveryNoBatchFragment;
import com.product.sfa.lmd.customer.customeroperation.delivery.promotion.promotionreview.PromotionReviewActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LocationServices.SingleRunTimePermissionHandler;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.AssignmentQtyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LineItemDiscTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LocationTableAdapter;
import com.product.sfa.utils.sqlite.adapter.QualificationQtyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PHPMasterDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromoAssignmentTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromoQualificationTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromoRangeTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromotionTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RecentOrderDeliveryHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.DeliveryHeaderDataModel;
import com.product.sfa.utils.sqlite.model.LocationDBModel;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.ConstantsNew;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import net.cachapa.expandablelayout.ExpandableLayout;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.DeliveryApprovalStatusPHP;
import static com.product.sfa.utils.volley.Constants.DeliveryApprovalStatusTag;
import static com.product.sfa.utils.volley.Constants.PostPartialDeliveryTag;
import static com.product.sfa.utils.volley.ConstantsNew.InsCashOrderApprovalJson;
import static com.product.sfa.utils.volley.ConstantsNew.InsCashOrderApprovalKeys;
import static com.product.sfa.utils.volley.ConstantsNew.InsCashOrderApprovalPHP;
import static com.product.sfa.utils.volley.ConstantsNew.InsCashOrderApprovalTag;
import static com.product.sfa.utils.volley.ConstantsNew.InsDocTypeChangeApprovalJson;
import static com.product.sfa.utils.volley.ConstantsNew.InsDocTypeChangeApprovalKeys;
import static com.product.sfa.utils.volley.ConstantsNew.InsDocTypeChangeApprovalPHP;
import static com.product.sfa.utils.volley.ConstantsNew.InsDocTypeChangeApprovalTag;
import static com.product.sfa.utils.volley.ConstantsNew.OrderDelCancelApprovalPHP;
import static com.product.sfa.utils.volley.ConstantsNew.SelDelPromoAssignmentPHP;
import static com.product.sfa.utils.volley.ConstantsNew.SelDelPromoAssignmentRequestKeys;
import static com.product.sfa.utils.volley.ConstantsNew.SelDelPromoAssignmentTag;
import static com.product.sfa.utils.volley.ConstantsNew.SelDelPromoQualificationPHP;
import static com.product.sfa.utils.volley.ConstantsNew.SelDelPromoQualificationRequestKeys;
import static com.product.sfa.utils.volley.ConstantsNew.SelDelPromoQualificationTag;
import static com.product.sfa.utils.volley.ConstantsNew.SelDelPromoRangePHP;
import static com.product.sfa.utils.volley.ConstantsNew.SelDelPromoRangeRequestKeys;
import static com.product.sfa.utils.volley.ConstantsNew.SelDelPromoRangeTag;
import static com.product.sfa.utils.volley.ConstantsNew.SelDelPromotionsPHP;
import static com.product.sfa.utils.volley.ConstantsNew.SelDelPromotionsRequestKeys;
import static com.product.sfa.utils.volley.ConstantsNew.SelDelPromotionsTag;

public class DeliveryDetailActivity extends AppCompact implements CustomVolleyRequest.OnCustomVolleyRequestCallBack,ConfirmFragmentListener, DeliveryNoBatchFragment.DeliveryDetailsFragmentListener,DeliveryOvverrideListener,
        CustomAlertDialog.OnAlertButtonClickListeners, DeliveryDetailAdapter.DeliveryItemsDetailsAdapter, ManualDownload.ManualDownloadComplete, DeliveryNDSelectReasonFragment.DeliveryNDSelectReasonFragmentListener, GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener, ApprovalListener,BatchErrorListener {

    private ArrayList<DeliveryDetailNewDataModel> deliveryDetailList = new ArrayList<>();
    private RecyclerView rvItems;
    private ExpandableLayout expandableLayout;
    private Spinner itemSpinner;
    DeliveryNoBatchFragment dialogFragment;
    SpinnerAdapter itemAdapter;
    private ArrayList<SpinnerDataModel> itemList;
    private static DeliveryDetailActivity activity;
    ImageView ivBack, ivSearch, ivClear, ivFilter, ivDot, ivMenu,ivMenu_pd_aprroval_delete;
    Button btnProceed;
    RelativeLayout rl_title, rlBack;
    EditText etSearch;
    View albView;
    TextView tvActivityTitle, tvItem, tvLoQty, tvAdjQty, tvFinalQty, tvSubTotal, tvSubTotalVal, tvVat, tvVatVal, tvTotal, tvTotalVal,
            tvRemark, tv_dispatchId, tvNoData, tv_paytype, tvIsPickUp;
    String sSubTotalVal, sVatVal, sTotalVal, departmentId, salId, deliveryNoteInvoiceCusSetting = "";
    String reasonId = "";
    String isPickUpOrder, invoice_status = "", dspOrdId = "";
    RelativeLayout rl_filter;
    CustomerDataModel cusData;
    public ProgressBar progressBar;
    private DeliveryDetailAdapter delivery_itemsAdapter;
    private FusedLocationProviderClient client;
    String customer_id, type, invoiceNo = "", oty_id, dlnId, dsp_id = "", transaction_id, isPage, sub_total = "", vat = "", total = "", head_id = "", deliveryNumber = "", deliveryNumberLoadIn = "";
    String comments = "", deliveryType = "", deliveryTypeName = "", isPartial = "";
    String payment_type, lpoNumber, isBatch = "";
    String isPrice = "", isBackSerial = "";
    private LogFile logFile;
    String approval,TransID,TransID2;
    String  documentTypeChangeApprovalID="",paymentTermsChangeApprovalID="";
    String pdApprovalID="";



    private static String FilterFlag = "delivery";
    String isCountPhpCalled = "N";
    LanguageManager languageManager;
    private Spinner categorySpinner, subCatSpinner;
    SpinnerAdapter categoryAdapter, subCatAdapter;
    private ArrayList<SpinnerDataModel> categoryList;
    private ArrayList<SpinnerDataModel> subCatList;
    BroadcastReceiver broadcast_reciever, broadcast_reciever2, broadcast_reciever3;
    String deliveryNoteInvType = "";
    int header;
    long headerkey1 = 0;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
        // NewDeliveryHeaderTableAdapter.init(this);
        //NewDeliveryDetailTableAdapter.init(this);
        DeliveryHeaderTableAdapter.init(this);
        CustomerTableAdapter.init(this);
        DeliveryDetailTableAdapter.init(this);
        LocationTableAdapter.init(this);
        CustomerItemsTableAdapter.init(this);
        CategoryTableAdapter.init(this);
        SubCategoryTableAdapter.init(this);
        FilterTableAdapter.init(this);
        RouteItemsTableAdapter.init(this);
        RouteItemsSelUOMTableAdapter.init(this);
        SalesTransactionDeliveryHeaderTableAdapter.init(this);
        SalesTransactionDeliveryDetailTableAdapter.init(this);
        SalesTransactionDetailTableAdapter.init(this);
        PHPMasterDataTableAdapter.init(this);
        RouteTableAdapter.init(this);
        AssignmentQtyTableAdapter.init(this);
        LineItemDiscTableAdapter.init(this);
        QualificationQtyTableAdapter.init(this);
        CategoryTableAdapter.init(this);
        SubCategoryTableAdapter.init(this);
        DeliveryBatchTableAdapter.init(this);
        DeliverySerialTableAdapter.init(this);
        LoadInBatchTableAdapter.init(this);
        SerialTableAdapter.init(this);
        ApprovalStatusTableAdapter.init(this);
        PriceChangeTableAdapter.init(this);
        PartialDeliveryApprovalHeaderTableAdapter.init(this);
        PartialDeliveryApprovalDetailTableAdapter.init(this);
        PriceChangeDeliveryTempTableAdapter.init(this);
        ItemsUOMTableAdapter.init(this);
        LoadInSerialTableAdapter.init(this);
        super.onCreate(savedInstanceState);
        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_PAN);
        setContentView(R.layout.activity_delivery_detail_new);
        getIntentValues();


        cast();
        // callCountPhp(dlnId, dsp_id);

        initValuesToViews();
        initCustomerRecyclerView();
        if (isPage.equals("Approval") || isPage.equals("Pending")) {
            getApprovalStatus();
        }

        //setCategorySpinner();
        //getItemdata();
//        getcustomerdata();
        listener();
        checkLocationPermission();
        client = LocationServices.getFusedLocationProviderClient(this);
        setLocationListener();
        //setSpinnerCategory();
        // fontSizeAssign(screenTextSize);
        if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
        }
        catch (Exception e) {
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
//        filteredData();
//       if (!(isBatch.equals("Y"))) {
//            getcustomerdata();
//        }else {
//           isBatch = "N";
//       }
        try {

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            this.registerReceiver(broadcast_reciever, new IntentFilter("backClick"),Context.RECEIVER_NOT_EXPORTED);
            this.registerReceiver(broadcast_reciever2, new IntentFilter("backPriceClick"),Context.RECEIVER_NOT_EXPORTED);
            this.registerReceiver(broadcast_reciever3, new IntentFilter("backSerialClick"),Context.RECEIVER_NOT_EXPORTED);

        } else {
            this.registerReceiver(broadcast_reciever, new IntentFilter("backClick"));
            this.registerReceiver(broadcast_reciever2, new IntentFilter("backPriceClick"));
            this.registerReceiver(broadcast_reciever3, new IntentFilter("backSerialClick"));

        }

            broadcast_reciever = new BroadcastReceiver() {
                @Override
                public void onReceive(Context arg0, Intent intent) {

                    String action = intent.getAction();
                    if (action.equals("backClick")) {
                        isBatch = intent.getStringExtra("isBatch");


                    }
                }
            };

            broadcast_reciever2 = new BroadcastReceiver() {
                @Override
                public void onReceive(Context arg0, Intent intent) {

                    String action = intent.getAction();
                    if (action.equals("backPriceClick")) {
                        isPrice = intent.getStringExtra("isPrice");

                    }
                }
            };
            broadcast_reciever3 = new BroadcastReceiver() {
                @Override
                public void onReceive(Context arg0, Intent intent) {

                    String action = intent.getAction();
                    if (action.equals("backSerialClick")) {
                        isBackSerial = intent.getStringExtra("isBack");
                        // unregisterReceiver(broadcast_reciever3);

                    }
                }
            };


        if (isBatch.equals("Y")) {
            isBatch = "N";
        } else if (isPrice.equals("Y")) {
            getPriceChangeData();
        } else if (isBackSerial.equals("Y")) {

        } else {
            getcustomerdata();
        }
        }
        catch (Exception e) {
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
        }
    }

    private void cast() {
        try {
            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            rlBack = albView.findViewById(R.id.rl_back);
            ivSearch = findViewById(R.id.iv_search);
            ivFilter = findViewById(R.id.iv_filter_delivery_detail);
            ivDot = findViewById(R.id.iv_greendot_delivery_detail);
            etSearch = findViewById(R.id.tv_search);
            btnProceed = findViewById(R.id.btn_proceed_delivery_detail);
            tvTotalVal = findViewById(R.id.tv_total_val_delivery);
            tvTotal = findViewById(R.id.tv_total_delivery);
            ivClear = findViewById(R.id.iv_clear);
            tvItem = findViewById(R.id.tv_item);
            tvLoQty = findViewById(R.id.lo_qty);
            tvAdjQty = findViewById(R.id.adj_qty);
            tvFinalQty = findViewById(R.id.fin_qty);
            rl_filter = findViewById(R.id.rl_filter_delivery_detail);
            tvSubTotal = findViewById(R.id.tv_sub_total_delivery);
            tvSubTotalVal = findViewById(R.id.tv_sub_total_val_delivery);
            tvVat = findViewById(R.id.tv_vat_delivery);

            tvNoData = findViewById(R.id.tv_nodata_delivery_detail);
            tvVatVal = findViewById(R.id.tv_vat_val_delivery);
            rl_title = albView.findViewById(R.id.rl_back);
            itemSpinner = findViewById(R.id.sp_completed_items);
            tvRemark = findViewById(R.id.tv_remarks_delivery_details);
            tvIsPickUp = findViewById(R.id.tv_pickup_order);
            categorySpinner = findViewById(R.id.sp_categories);
            subCatSpinner = findViewById(R.id.sp_sub_categories);
            ivMenu = albView.findViewById(R.id.iv_menu);

            ivMenu_pd_aprroval_delete = albView.findViewById(R.id.iv_menu_approval_delete);
            tv_paytype = findViewById(R.id.tv_paytype);
            tv_dispatchId = findViewById(R.id.tv_disp_number);

            languageManager = new LanguageManager(this);
            categoryList = new ArrayList<>();
            subCatList = new ArrayList<>();
            progressBar = new ProgressBar(this);
            itemList = new ArrayList<>();
            if (logFile == null)
                logFile = new LogFile(this);
            new DismissKeyboard(this, findViewById(R.id.rl_delivery_details));
        } catch (Exception e) {
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
        }
//        /


    }


    private void initValuesToViews() {
        try {
            tv_paytype.setText(payment_type);
            tv_dispatchId.setText(dlnId);
            deliveryNoteInvoiceCusSetting = CustomerTableAdapter.getDeliveryNoteInvoiceType(customer_id);

            if (deliveryNoteInvoiceCusSetting != null && !deliveryNoteInvoiceCusSetting.trim().isEmpty()) {

                deliveryNoteInvType = deliveryNoteInvoiceCusSetting;

                DeliveryHeaderTableAdapter.updateDelnoteInvoiceType(
                        dsp_id, deliveryNoteInvoiceCusSetting, customer_id);
            }
            tvActivityTitle.setText(getString(R.string.Delivery) + " - " + deliveryNumber);
            if (isPage.equals("dispatch")) {
                //  tvTotalVal.setPadding(0, 0, 500, 0);

                    btnProceed.setVisibility(View.VISIBLE);
                    ivMenu.setVisibility(View.VISIBLE);
//
                ivMenu_pd_aprroval_delete.setVisibility(View.GONE);
            }
            else if (isPage.equals("Approval")) {

                    btnProceed.setVisibility(View.VISIBLE);
                    ivMenu.setVisibility(View.GONE);
                    ivMenu_pd_aprroval_delete.setVisibility(View.VISIBLE);

            }
            else if (isPage.equals("dispatchEdit")) {

                    btnProceed.setVisibility(View.VISIBLE);
                    ivMenu.setVisibility(View.VISIBLE);
                    ivMenu_pd_aprroval_delete.setVisibility(View.GONE);

            }
            else if (isPage.equals("Pending")) {
                btnProceed.setVisibility(View.GONE);
                ivMenu.setVisibility(View.GONE);
                ivMenu_pd_aprroval_delete.setVisibility(View.GONE);
            } else {
                ivFilter.setEnabled(false);
                btnProceed.setVisibility(View.INVISIBLE);
                ivMenu.setVisibility(View.INVISIBLE);
                ivMenu_pd_aprroval_delete.setVisibility(View.GONE);

            }
            tvRemark.setMaxLines(1);
            tvRemark.setEllipsize(TextUtils.TruncateAt.END);
//        if (comments.length() == 0) {
//            tvRemark.setText("No Comments");
//        } else {
//            tvRemark.setText(comments);
//        }
        } catch (Exception e) {
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
        }

    }

    private void getPriceChangeData() {
        try {
        for (int i = 0; i < deliveryDetailList.size(); i++) {
            if (PriceChangeDeliveryTempTableAdapter.IsItemExistsInDb(deliveryDetailList.get(i).getItem_id(), dsp_id) > 0) {
                if (Double.parseDouble(PriceChangeDeliveryTempTableAdapter.getNewPrice(deliveryDetailList.get(i).getItem_id(), deliveryDetailList.get(i).getLineNumber(), deliveryDetailList.get(i).getFinHUom(), dsp_id, deliveryDetailList.get(i).getTrans_type())) > 0) {
                    deliveryDetailList.get(i).setFinHUomPrice(PriceChangeDeliveryTempTableAdapter.getNewPrice(deliveryDetailList.get(i).getItem_id(), deliveryDetailList.get(i).getLineNumber(), deliveryDetailList.get(i).getFinHUom(), dsp_id, deliveryDetailList.get(i).getTrans_type()));
                    deliveryDetailList.get(i).setPriceUpdateHFlag("1");
                } else {
                    deliveryDetailList.get(i).setFinHUomPrice(deliveryDetailList.get(i).getFinHUomPrice());
                    deliveryDetailList.get(i).setPriceUpdateHFlag("0");
                }
                if (!deliveryDetailList.get(i).getFinLUom().equals("0")) {
                    if (Double.parseDouble(PriceChangeDeliveryTempTableAdapter.getNewPrice(deliveryDetailList.get(i).getItem_id(), deliveryDetailList.get(i).getLineNumber(), deliveryDetailList.get(i).getFinLUom(), dsp_id, deliveryDetailList.get(i).getTrans_type())) > 0) {
                        deliveryDetailList.get(i).setFinLUomPrice(PriceChangeDeliveryTempTableAdapter.getNewPrice(deliveryDetailList.get(i).getItem_id(), deliveryDetailList.get(i).getLineNumber(), deliveryDetailList.get(i).getFinLUom(), dsp_id, deliveryDetailList.get(i).getTrans_type()));
                        deliveryDetailList.get(i).setPriceUpdateLFlag("1");
                    } else {
                        deliveryDetailList.get(i).setFinLUomPrice(deliveryDetailList.get(i).getFinLUomPrice());
                        deliveryDetailList.get(i).setPriceUpdateLFlag("0");
                    }
                }

                deliveryDetailList.get(i).setPriceUpdateFlag("1");
            } else {
                deliveryDetailList.get(i).setFinHUomPrice(deliveryDetailList.get(i).getFinHUomPrice());
                deliveryDetailList.get(i).setFinLUomPrice(deliveryDetailList.get(i).getFinLUomPrice());
                deliveryDetailList.get(i).setPriceUpdateFlag("0");
                deliveryDetailList.get(i).setPriceUpdateHFlag("0");
                deliveryDetailList.get(i).setPriceUpdateLFlag("0");
            }

        }
        delivery_itemsAdapter.updateList(deliveryDetailList);
        isPrice = "N";
        priceCalculationNew();
        }
        catch (Exception e) {
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
        }

    }


    @Override
    protected void onDestroy() {
        super.onDestroy();
        FilterTableAdapter.clearAllFiltersForPage(FilterFlag);
    }

    @Override
    public void onBackPressed() {
        if (isPage.equals("dispatch") || isPage.equals("dispatchEdit")) {
            if (isDataChanged()) {
                showAlertDialog(getString(R.string.alert), getString(R.string.Do_you_want_to_discard_changes), getString(R.string.yes), getString(R.string.no), "back");
            } else {
                showAlertDialog(getString(R.string.alert), getString(R.string.Do_you_want_to_exit), getString(R.string.yes), getString(R.string.no), "back");
            }
        } else {
            finish();
        }
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("dsp_id")) {
            isPage = getIntent().getStringExtra("isPage");
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            //oty_id = getIntent().getStringExtra("oty_id");
            deliveryNumber = getIntent().getStringExtra("deliveryNumber");
            deliveryNumberLoadIn = getIntent().getStringExtra("deliveryNumberLoadIn");
            dlnId = getIntent().getStringExtra("dlnId");
            payment_type = getIntent().getStringExtra("payment_type");
            dsp_id = getIntent().getStringExtra("dsp_id");
            departmentId = getIntent().getStringExtra("departmentId");
            lpoNumber = getIntent().getStringExtra("lpoNumber");
            isPickUpOrder = getIntent().getStringExtra("isPickUpOrder");
            type = getIntent().getStringExtra("type");
//            if (isPage.equals("dispatch")) {
            deliveryType = getIntent().getStringExtra("deliveryType");
            deliveryTypeName = getIntent().getStringExtra("deliveryTypeName");
            invoice_status = getIntent().getStringExtra("invoice_status");
            dspOrdId = getIntent().getStringExtra("dsp_ord_id");
            salId = getIntent().getStringExtra("sal_id");

//            } else {
            head_id = getIntent().getStringExtra("head_id");
            sub_total = getIntent().getStringExtra("sub_total");
            vat = getIntent().getStringExtra("vat");
            total = getIntent().getStringExtra("total");
            comments = getIntent().getStringExtra("comments");
            invoiceNo = getIntent().getStringExtra("invoice_no");

//            }

        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        //oty_id = savedInstanceState.getString("oty_id");
        dsp_id = savedInstanceState.getString("dsp_id");
        head_id = savedInstanceState.getString("head_id");
        transaction_id = savedInstanceState.getString("transaction_id");
        sub_total = savedInstanceState.getString("sub_total");
        vat = savedInstanceState.getString("vat");
        total = savedInstanceState.getString("total");
        comments = savedInstanceState.getString("comments");
        deliveryType = savedInstanceState.getString("deliveryType");
        deliveryTypeName = savedInstanceState.getString("deliveryTypeName");
        payment_type = savedInstanceState.getString("payment_type");
        departmentId = savedInstanceState.getString("departmentId");
        isPickUpOrder = savedInstanceState.getString("isPickUpOrder");
        lpoNumber = savedInstanceState.getString("lpoNumber");
        type = savedInstanceState.getString("type");
        deliveryNumberLoadIn = savedInstanceState.getString("deliveryNumberLoadIn");
        dlnId = savedInstanceState.getString("dlnId");
        invoice_status = savedInstanceState.getString("invoice_status");
        dspOrdId = savedInstanceState.getString("dsp_ord_id");
        salId = savedInstanceState.getString("sal_id");
        invoiceNo = savedInstanceState.getString("invoice_no");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        //outState.putString("oty_id", oty_id);
        outState.putString("dsp_id", dsp_id);
        outState.putString("head_id", head_id);
        outState.putString("transaction_id", transaction_id);
        outState.putString("sub_total", sub_total);
        outState.putString("vat", vat);
        outState.putString("total", total);
        outState.putString("comments", comments);
        outState.putString("deliveryType", deliveryType);
        outState.putString("deliveryTypeName", deliveryTypeName);
        outState.putString("payment_type", payment_type);
        outState.putString("departmentId", departmentId);
        outState.putString("isPickUpOrder", isPickUpOrder);
        outState.putString("lpoNumber", lpoNumber);
        outState.putString("type", type);
        outState.putString("deliveryNumberLoadIn", deliveryNumberLoadIn);
        outState.putString("dlnId", dlnId);
        outState.putString("invoice_status", invoice_status);
        outState.putString("dsp_ord_id", dspOrdId);
        outState.putString("sal_id", salId);
        outState.putString("invoice_no", invoiceNo);

    }


    private void getEditSalesOrderDetailsData() {
        try {
        deliveryDetailList.clear();
        categoryList.clear();
        subCatList.clear();
        ArrayList<SalesDetailDataModel> list = new ArrayList<>();
        list = SalesTransactionDeliveryDetailTableAdapter.getAllSalesDetailsNew(String.valueOf(transaction_id));
        for (int i = 0; i < list.size(); i++) {

            DeliveryDetailNewDataModel model = new DeliveryDetailNewDataModel();
//                tvActivityTitle.setText(getString(R.string.Deliverys) + list.get(i).getDeliverynumber());
            tvActivityTitle.setText(getString(R.string.Delivery) + "  " + list.get(i).getDeliveryNumberLoadIn());
            //model.setItm_name(CustomerItemsTableAdapter.getSingleItemName(customer_id, list.get(i).getCld_itm_id()));
            if (languageManager.getLang().equals("en")) {
                model.setItm_name(RouteItemsTableAdapter.getSingleItemName(list.get(i).getCld_itm_id()));
            } else {
                model.setItm_name(RouteItemsTableAdapter.getSingleArabicItemName(list.get(i).getCld_itm_id()));
            }
            dsp_id = list.get(i).getDsp_id();
            deliveryNumber = list.get(i).getDeliverynumber();
            deliveryNumberLoadIn = list.get(i).getDeliveryNumberLoadIn();
            deliveryType = list.get(i).getDeliveyType();
            deliveryTypeName = list.get(i).getDsp_DeliveryType();


            model.setItemCode(list.get(i).getItm_code());
            model.setQtychanged(list.get(i).getQtychanged());
            model.setItem_id(list.get(i).getCld_itm_id());
            model.setItemDesc(list.get(i).getItemDesc());
            model.setLineNumber(list.get(i).getLineNumber());
//            model.setPrd_nameArabic(RouteItemsTableAdapter.getSingleArabicItemName(list.get(i).getCld_itm_id()));
            //model.setPrdCode(RouteItemsTableAdapter.getSingleItemCode(list.get(i).getCld_itm_id()));
            model.setFinHQty(list.get(i).getCaseQty());
            model.setFinLQty(list.get(i).getPieceQty());

            //model.setUpc(list.get(i).getUpc());
            model.setItem_id(list.get(i).getCld_itm_id());
            model.setEnableDeliveryHold(list.get(i).getEnableDeliveryHold());
            String enabled = CustomerTableAdapter.getVatEnabled(customer_id);
            if (enabled.equals("")) {
                model.setIsVatEnabled("Y");
            } else {
                model.setIsVatEnabled(enabled);
            }
//            model.setCat_id(list.get(i).getCatID());
            model.setVatPercent(list.get(i).getVatPercent());
            model.setVatAmount("0");
            //model.setVatPercent(ItemsTableAdapter.getvatpercentage(customer_id,list.get(i).getCld_itm_id()));
            model.setSortOrder(Integer.parseInt("0"));
            //model.setCatId(list.get(i).getCatId());
//            model.setSub_id(list.get(i).getSubCatID());
            //model.setUom(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(list.get(i).getCld_itm_id()));

            model.setLiHUom(list.get(i).getLiHuom());
            model.setLiLUom(list.get(i).getLiLUom());
            model.setLiHQty(list.get(i).getLo_qty());
            model.setLiLQty(list.get(i).getLo_pc_qty());
            model.setAdjHUom(list.get(i).getAdjHUom());
            model.setAdjLUom(list.get(i).getAdjLUom());
            model.setAdjHQty(list.get(i).getAdj_qty());
            model.setAdjLQty(list.get(i).getAdj_pc_qty());
            model.setLiHUomName(RouteItemsSelUOMTableAdapter.getUomName(list.get(i).getCld_itm_id(), list.get(i).getLiHuom()));
            model.setLiHUomUpc(RouteItemsSelUOMTableAdapter.getUPC(list.get(i).getCld_itm_id(), list.get(i).getLiHuom()));
            model.setLiLUomName(RouteItemsSelUOMTableAdapter.getUomName(list.get(i).getCld_itm_id(), list.get(i).getLiLUom()));
            model.setLiLUomUpc(RouteItemsSelUOMTableAdapter.getUPC(list.get(i).getCld_itm_id(), list.get(i).getLiLUom()));


            model.setAdjHUomName(RouteItemsSelUOMTableAdapter.getUomName(list.get(i).getCld_itm_id(), list.get(i).getAdjHUom()));
            model.setAdjHUomUpc(RouteItemsSelUOMTableAdapter.getUPC(list.get(i).getCld_itm_id(), list.get(i).getAdjHUom()));
            model.setAdjLUomName(RouteItemsSelUOMTableAdapter.getUomName(list.get(i).getCld_itm_id(), list.get(i).getAdjLUom()));
            model.setAdjLUomUpc(RouteItemsSelUOMTableAdapter.getUPC(list.get(i).getCld_itm_id(), list.get(i).getAdjLUom()));


            model.setFinHUomName(RouteItemsSelUOMTableAdapter.getUomName(list.get(i).getCld_itm_id(), list.get(i).getHUom()));
            model.setFinLUomName(RouteItemsSelUOMTableAdapter.getUomName(list.get(i).getCld_itm_id(), list.get(i).getLUom()));
            model.setTrans_type(list.get(i).getTransactionType());

            if (PriceChangeDeliveryTempTableAdapter.IsItemExistsInDb(list.get(i).getCld_itm_id(), dsp_id) > 0) {
                if (Double.parseDouble(PriceChangeDeliveryTempTableAdapter.getNewPrice(list.get(i).getCld_itm_id(), list.get(i).getLineNumber(), list.get(i).getHUom(), dsp_id, list.get(i).getTransactionType())) > 0) {
                    model.setFinHUomPrice(PriceChangeDeliveryTempTableAdapter.getNewPrice(list.get(i).getCld_itm_id(), list.get(i).getLineNumber(), list.get(i).getHUom(), dsp_id, list.get(i).getTransactionType()));
                    model.setPriceUpdateHFlag("1");
                } else {
//                        model.setFinHUomPrice(RouteItemsSelUOMTableAdapter.getUomPrice(list.get(i).getCld_itm_id(), list.get(i).getHUom()));

                    model.setFinHUomPrice(list.get(i).getCasePrice());
                    model.setPriceUpdateHFlag("0");
                }
                if (Double.parseDouble(PriceChangeDeliveryTempTableAdapter.getNewPrice(list.get(i).getCld_itm_id(), list.get(i).getLineNumber(), list.get(i).getLUom(), dsp_id, list.get(i).getTransactionType())) > 0) {
                    model.setFinLUomPrice(PriceChangeDeliveryTempTableAdapter.getNewPrice(list.get(i).getCld_itm_id(), list.get(i).getLineNumber(), list.get(i).getLUom(), dsp_id, list.get(i).getTransactionType()));
                    model.setPriceUpdateLFlag("1");
                } else {
                    model.setFinLUomPrice(list.get(i).getCasePrice());
                    model.setPriceUpdateLFlag("0");
                }
                //  model.setFinLUomPrice("0.00");
                model.setPriceUpdateFlag("1");
            } else {
//                    model.setFinHUomPrice(RouteItemsSelUOMTableAdapter.getUomPrice(list.get(i).getCld_itm_id(), list.get(i).getHUom()));
                model.setFinHUomPrice(list.get(i).getCasePrice());
                model.setFinLUomPrice(list.get(i).getPiecePrice());
                model.setPriceUpdateFlag("0");
                model.setPriceUpdateHFlag("0");
                model.setPriceUpdateLFlag("0");
            }
            model.setCaseprice(list.get(i).getItemPrice());
            model.setPieceprice(list.get(i).getPiecePrice());

            model.setFinHUom(list.get(i).getHUom());
            model.setFinLUom(list.get(i).getLUom());
//                model.setFinHUomPrice(list.get(i).getCasePrice());
//                model.setFinLUomPrice(list.get(i).getPiecePrice());
            model.setFinHUomUpc(RouteItemsSelUOMTableAdapter.getUPC(list.get(i).getCld_itm_id(), list.get(i).getHUom()));
            model.setFinLUomUpc(RouteItemsSelUOMTableAdapter.getUPC(list.get(i).getCld_itm_id(), list.get(i).getLUom()));
            model.setCat_id(list.get(i).getCatID());
            model.setSub_id(list.get(i).getSubCatID());
            model.setTrans_type(list.get(i).getTransactionType());
            model.setWeighing_item(list.get(i).getWeighing_item());
            model.setIndex(i);
            model.setSpec(list.get(i).getSpec());
            model.setLineNumber(list.get(i).getLineNumber());
            model.setWeighing_item(list.get(i).getWeighing_item());
            model.setReasonId(list.get(i).getReasonId());
            model.setDsp_ID(list.get(i).getDsp_id());
            model.setDisc_amt(list.get(i).getDisc_amt());
            model.setDisc_percentage(list.get(i).getDisc_percentage());
            model.setLoseInTransit(list.get(i).getLoseInTransit());
            model.setReasonCode(list.get(i).getReasonCode());
            model.setIsDeliveryHold(RouteItemsTableAdapter.getDeliveryHold(list.get(i).getCld_itm_id()));
            model.setItemPrice(list.get(i).getItemPrice());
            model.setIs_promo(list.get(i).getIs_promotion());
            model.setReasonId("");

            deliveryDetailList.add(model);
            SpinnerDataModel data1 = new SpinnerDataModel();
            data1.setId((list.get(i).getCatID()));
            data1.setName(CategoryTableAdapter.getCatNameFromID(list.get(i).getCatID()));
            categoryList.add(data1);
            SpinnerDataModel data2 = new SpinnerDataModel();
            data2.setId((list.get(i).getSubCatID()));
            data2.setName(SubCategoryTableAdapter.getSingleSubCategoryName(list.get(i).getSubCatID(), list.get(i).getCatID()));
            subCatList.add(data2);

        }
        priceCalculationNew();
        setCategorySpinner();
        setsubCatSpinner();
        if (deliveryDetailList.size() == 0) {
            btnProceed.setVisibility(View.INVISIBLE);
        } else {
            btnProceed.setVisibility(View.VISIBLE);
        }
        int isallqty = 0;
        for (int i = 0; i < deliveryDetailList.size(); i++) {

            if (!deliveryDetailList.get(i).getLiHQty().equals("0") || !deliveryDetailList.get(i).getLiLQty().equals("0")) {
                isallqty = 1;
                break;
            }
        }
        if (isallqty == 0) {
            btnProceed.setVisibility(View.INVISIBLE);
        } else {
            btnProceed.setVisibility(View.VISIBLE);
        }
        //cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
        delivery_itemsAdapter.updateList(deliveryDetailList);
        }
        catch (Exception e) {
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
        }

        // priceCalculation();
        // delivery_itemsAdapter.notifyDataSetChanged();
//        }
    }

    private void getApprovalDetailsData() {
        try {
        deliveryDetailList.clear();
        categoryList.clear();
        subCatList.clear();
        ArrayList<SalesDetailDataModel> list = new ArrayList<>();


        list = PartialDeliveryApprovalDetailTableAdapter.getAllSalesDetailsNew(String.valueOf(transaction_id), dsp_id);
        for (int i = 0; i < list.size(); i++) {
            DeliveryDetailNewDataModel model = new DeliveryDetailNewDataModel();

//            tvActivityTitle.setText(getString(R. string.Deliverys) + list.get(i).getDeliverynumber());
            tvActivityTitle.setText(getString(R.string.Delivery) + "   " + list.get(i).getDeliveryNumberLoadIn());
            //model.setItm_name(CustomerItemsTableAdapter.getSingleItemName(customer_id, list.get(i).getCld_itm_id()));
            if (languageManager.getLang().equals("en")) {
                model.setItm_name(RouteItemsTableAdapter.getSingleItemName(list.get(i).getCld_itm_id()));
            } else {
                model.setItm_name(RouteItemsTableAdapter.getSingleArabicItemName(list.get(i).getCld_itm_id()));
            }
            dsp_id = list.get(i).getDsp_id();
            deliveryNumber = list.get(i).getDeliverynumber();
            deliveryNumberLoadIn = list.get(i).getDeliveryNumberLoadIn();
            deliveryType = list.get(i).getDeliveyType();
            deliveryTypeName = list.get(i).getDsp_DeliveryType();


            model.setItemCode(list.get(i).getItm_code());
            model.setItemDesc(list.get(i).getItemDesc());
            model.setQtychanged(list.get(i).getQtychanged());
            model.setItem_id(list.get(i).getCld_itm_id());
            model.setDisc_percentage(list.get(i).getDisc_percentage());
            model.setDisc_amt(list.get(i).getDisc_amt());
            model.setReasonId("");
            model.setIsDeliveryHold(RouteItemsTableAdapter.getDeliveryHold(list.get(i).getCld_itm_id()));
            model.setLiHQty(list.get(i).getLo_qty());
            model.setFinHQty(list.get(i).getCaseQty());
            model.setAdjHQty(list.get(i).getAdj_qty());

            model.setFinLQty(list.get(i).getPieceQty());

            //model.setUpc(list.get(i).getUpc());
            model.setItem_id(list.get(i).getCld_itm_id());
            model.setEnableDeliveryHold(list.get(i).getEnableDeliveryHold());
            String enabled = CustomerTableAdapter.getVatEnabled(customer_id);
            if (enabled.equals("")) {
                model.setIsVatEnabled("Y");
            } else {
                model.setIsVatEnabled(enabled);
            }
//            model.setCat_id(list.get(i).getCatID());
            model.setVatPercent(list.get(i).getVatPercent());
            model.setVatAmount("0");
            //model.setVatPercent(ItemsTableAdapter.getvatpercentage(customer_id,list.get(i).getCld_itm_id()));
            model.setSortOrder(Integer.parseInt("0"));
            //model.setCatId(list.get(i).getCatId());
//            model.setSub_id(list.get(i).getSubCatID());
            //model.setUom(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(list.get(i).getCld_itm_id()));

            model.setLiHUom(list.get(i).getLiHuom());
            model.setLiLUom(list.get(i).getLiLUom());

            model.setLiLQty(list.get(i).getLo_pc_qty());
            model.setAdjHUom(list.get(i).getAdjHUom());
            model.setAdjLUom(list.get(i).getAdjLUom());
            model.setAdjLQty(list.get(i).getAdj_pc_qty());

            model.setLiHUomName(RouteItemsSelUOMTableAdapter.getUomName(list.get(i).getCld_itm_id(), list.get(i).getLiHuom()));
            model.setLiHUomUpc(RouteItemsSelUOMTableAdapter.getUPC(list.get(i).getCld_itm_id(), list.get(i).getLiHuom()));
            model.setLiLUomName(RouteItemsSelUOMTableAdapter.getUomName(list.get(i).getCld_itm_id(), list.get(i).getLiLUom()));
            model.setLiLUomUpc(RouteItemsSelUOMTableAdapter.getUPC(list.get(i).getCld_itm_id(), list.get(i).getLiLUom()));


            model.setAdjHUomName(RouteItemsSelUOMTableAdapter.getUomName(list.get(i).getCld_itm_id(), list.get(i).getAdjHUom()));
            model.setAdjHUomUpc(RouteItemsSelUOMTableAdapter.getUPC(list.get(i).getCld_itm_id(), list.get(i).getAdjHUom()));
            model.setAdjLUomName(RouteItemsSelUOMTableAdapter.getUomName(list.get(i).getCld_itm_id(), list.get(i).getAdjLUom()));
            model.setAdjLUomUpc(RouteItemsSelUOMTableAdapter.getUPC(list.get(i).getCld_itm_id(), list.get(i).getAdjLUom()));


            model.setFinHUomName(RouteItemsSelUOMTableAdapter.getUomName(list.get(i).getCld_itm_id(), list.get(i).getHUom()));
            model.setFinLUomName(RouteItemsSelUOMTableAdapter.getUomName(list.get(i).getCld_itm_id(), list.get(i).getLUom()));

            model.setFinHUom(list.get(i).getHUom());
            model.setFinLUom(list.get(i).getLUom());
            model.setLineNumber(list.get(i).getLineNumber());
            model.setTrans_type(list.get(i).getTransactionType());
            if (PriceChangeDeliveryTempTableAdapter.IsItemExistsInDb(list.get(i).getCld_itm_id(), dsp_id) > 0) {
                if (Double.parseDouble(PriceChangeDeliveryTempTableAdapter.getNewPrice(list.get(i).getCld_itm_id(), list.get(i).getLineNumber(), list.get(i).getHUom(), dsp_id, list.get(i).getTransactionType())) > 0) {
                    model.setFinHUomPrice(PriceChangeDeliveryTempTableAdapter.getNewPrice(list.get(i).getCld_itm_id(), list.get(i).getLineNumber(), list.get(i).getHUom(), dsp_id, list.get(i).getTransactionType()));
                } else {
//                    model.setFinHUomPrice(list.get(i).getCasePrice());
                    model.setFinHUomPrice(list.get(i).getItemPrice());
                }
                model.setFinLUomPrice("0.00");
                model.setPriceUpdateFlag("1");
            } else {
//                model.setFinHUomPrice(list.get(i).getCasePrice());
                model.setFinHUomPrice(list.get(i).getItemPrice());
                model.setFinLUomPrice(list.get(i).getPiecePrice());
                model.setPriceUpdateFlag(list.get(i).getPriceUpdateFlag());
            }
            model.setCaseprice(list.get(i).getItemPrice());
            model.setPieceprice(list.get(i).getPiecePrice());
            model.setFinHUomUpc(RouteItemsSelUOMTableAdapter.getUPC(list.get(i).getCld_itm_id(), list.get(i).getHUom()));
            model.setFinLUomUpc(RouteItemsSelUOMTableAdapter.getUPC(list.get(i).getCld_itm_id(), list.get(i).getLUom()));
            model.setCat_id(list.get(i).getCatID());
            model.setSub_id(list.get(i).getSubCatID());
            model.setTrans_type(list.get(i).getTransactionType());
            model.setIndex(i);
            model.setWeighing_item(list.get(i).getWeighingItem());
            model.setSpec(list.get(i).getSpec());
            model.setDsp_ID(dsp_id);
            model.setLineNumber(list.get(i).getLineNumber());
            model.setLoseInTransit(list.get(i).getLoseInTransit());
            model.setReasonCode(list.get(i).getReasonCode());
            model.setApprovalRemark(ApprovalStatusTableAdapter.getRemark(dsp_id, list.get(i).getCld_itm_id()));
            model.setApprovalStatus(ApprovalStatusTableAdapter.getApprovalStatus(dsp_id, list.get(i).getCld_itm_id()));
            model.setItemPrice(list.get(i).getItemPrice());
            model.setIs_promo(list.get(i).getIs_promotion());
            model.setPriceUpdateHFlag("0");
            model.setPriceUpdateLFlag("0");
            deliveryDetailList.add(model);
            SpinnerDataModel data1 = new SpinnerDataModel();
            data1.setId((list.get(i).getCatID()));
            data1.setName(CategoryTableAdapter.getCatNameFromID(list.get(i).getCatID()));
            categoryList.add(data1);
            SpinnerDataModel data2 = new SpinnerDataModel();
            data2.setId((list.get(i).getSubCatID()));
            data2.setName(SubCategoryTableAdapter.getSingleSubCategoryName(list.get(i).getSubCatID(), list.get(i).getCatID()));
            subCatList.add(data2);
        }
        delivery_itemsAdapter.updateList(deliveryDetailList);
        //delivery_itemsAdapter.notifyDataSetChanged();
        priceCalculationNew();
        setCategorySpinner();
        setsubCatSpinner();
        if (deliveryDetailList.size() == 0) {
            btnProceed.setVisibility(View.INVISIBLE);
        } else {
            if (isPage.equals("Pending")) {
                btnProceed.setVisibility(View.INVISIBLE);
            } else {
                btnProceed.setVisibility(View.VISIBLE);
            }
        }
//
        if (deliveryDetailList.size() > 0) {
            tvNoData.setVisibility(View.GONE);
        } else {
            tvNoData.setVisibility(View.VISIBLE);
        }
        }
        catch (Exception e) {
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
        }
        //cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);


    }

    private void getApprovalStatus() {
        try {
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                if (!progressBar.isShowing()) {
                    progressBar.setCancelable(false);
                    progressBar.show();
                }
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + DeliveryApprovalStatusPHP)
                        .setTag(DeliveryApprovalStatusTag)
                        .setKeys(Constants.DeliveryApprovalStatusKeys)
                        .setValues(new String[]{dsp_id})
                        .setListener(this)
                        .setLogfile(true)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok), "", Constants.DeliveryApprovalStatusTag);
                getApprovalDetailsData();
                //  getcustomerdata();

            }
        } catch (Exception e) {
            showAlertDialog(getString(R.string.alert), String.valueOf(e), getString(R.string.ok), "", "");
        }
    }


    private void getcustomerdata() {
        try {
            Log.d("dsp_id",dsp_id);
        deliveryDetailList.clear();
        categoryList.clear();
        subCatList.clear();
        if (isPage.equals("dispatch") || isPage.equals("TCApproval")) {
            ArrayList<DeliveryDetailNewDataModel> list = DeliveryDetailTableAdapter.getAllDeliverDetails(dsp_id);
            for (int i = 0; i < list.size(); i++) {

                String hUomName = RouteItemsSelUOMTableAdapter.getUomName(list.get(i).getItem_id(), list.get(i).getFinal_h_uom());
                String lUomName = RouteItemsSelUOMTableAdapter.getUomName(list.get(i).getItem_id(), list.get(i).getFinal_l_uom());
                String huomUpc = RouteItemsSelUOMTableAdapter.getUPC(list.get(i).getItem_id(), list.get(i).getFinal_h_uom());
                String luomUpc = RouteItemsSelUOMTableAdapter.getUPC(list.get(i).getItem_id(), list.get(i).getFinal_l_uom());
                DeliveryDetailNewDataModel model = new DeliveryDetailNewDataModel();
                model.setItemCode(list.get(i).getItemCode());
                model.setQtychanged(list.get(i).getQtychanged());
                model.setItem_id(list.get(i).getItem_id());
                if (languageManager.getLang().equals("en")) {
                    model.setItm_name(list.get(i).getItm_name());
                } else {
                    model.setItm_name(list.get(i).getItmNameArabic());
                }
                model.setCaseprice(list.get(i).getCaseprice());
                model.setPieceprice(list.get(i).getPieceprice());
//                    model.setCaseprice(RouteItemsSelUOMTableAdapter.getUomPrice(list.get(i).getItem_id(), list.get(i).getFinal_h_uom()));
//                    model.setPieceprice(RouteItemsSelUOMTableAdapter.getUomPrice(list.get(i).getItem_id(), list.get(i).getFinal_l_uom()));
                model.setSortOrder(list.get(i).getSortOrder());
                model.setItemPrice(list.get(i).getItemPrice());
                model.setDsp_ID(list.get(i).getDsp_ID());
                model.setItemDesc(list.get(i).getItemDesc());
                model.setLiHUom(list.get(i).getFinal_h_uom());
                model.setLiLUom(list.get(i).getFinal_l_uom());
                // String isDecimalLiQty = "";
                // isDecimalLiQty = ItemsUOMTableAdapter.getUomIsDecimal(list.get(i).getFinal_h_uom());

//                    if (list.get(i).getWeighing_item().equals("Y")) {
////                        if (isDecimalLiQty.equals("Y")) {
////                            model.setLiHQty(String.format("%.3f", Double.parseDouble(list.get(i).getFinal_qty())));
////                            model.setFinHQty(String.format("%.3f", Double.parseDouble(list.get(i).getFinal_qty())));
////                        } else {
//                            model.setLiHQty(list.get(i).getFinal_qty());
//                            model.setFinHQty(list.get(i).getFinal_qty());
////                        }
//                    } else {
                model.setLiHQty(list.get(i).getFinal_qty());
                model.setFinHQty(list.get(i).getFinal_qty());
//                    }
                model.setLiLQty(list.get(i).getFinal_qty_Piece());
                model.setCat_id(list.get(i).getCat_id());
                model.setSub_id(list.get(i).getSub_id());
                model.setAdjHQty("0");
                model.setAdjLQty("0");
                model.setLiHUomName(hUomName);
                model.setLiHUomUpc(huomUpc);
                model.setLiLUomName(lUomName);
                model.setLiLUomUpc(luomUpc);
                model.setAdjHUomName(hUomName);
                model.setAdjHUomUpc(huomUpc);
                model.setAdjLUomName(lUomName);
                model.setAdjLUomUpc(luomUpc);
//                    model.setLiHUomName(RouteItemsSelUOMTableAdapter.getUomName(list.get(i).getItem_id(), list.get(i).getFinal_h_uom()));
//                    model.setLiHUomUpc(RouteItemsSelUOMTableAdapter.getUPC(list.get(i).getItem_id(), list.get(i).getFinal_h_uom()));
//                    model.setLiLUomName(RouteItemsSelUOMTableAdapter.getUomName(list.get(i).getItem_id(), list.get(i).getFinal_l_uom()));
//                    model.setLiLUomUpc(RouteItemsSelUOMTableAdapter.getUPC(list.get(i).getItem_id(), list.get(i).getFinal_l_uom()));
//                    model.setAdjHUomName(RouteItemsSelUOMTableAdapter.getUomName(list.get(i).getItem_id(), list.get(i).getFinal_h_uom()));
//                    model.setAdjHUomUpc(RouteItemsSelUOMTableAdapter.getUPC(list.get(i).getItem_id(), list.get(i).getFinal_h_uom()));
//                    model.setAdjLUomName(RouteItemsSelUOMTableAdapter.getUomName(list.get(i).getItem_id(), list.get(i).getFinal_l_uom()));
//                    model.setAdjLUomUpc(RouteItemsSelUOMTableAdapter.getUPC(list.get(i).getItem_id(), list.get(i).getFinal_l_uom()));
                model.setAdjHUom(list.get(i).getFinal_h_uom());
                model.setAdjLUom(list.get(i).getFinal_l_uom());

                model.setFinLQty(list.get(i).getFinal_qty_Piece());
                model.setFinHUomName(hUomName);
                model.setFinHUomUpc(huomUpc);
                model.setFinLUomName(lUomName);
                model.setFinLUomUpc(luomUpc);
                model.setFinHUom(list.get(i).getFinal_h_uom());
                model.setFinLUom(list.get(i).getFinal_l_uom());
                model.setLineNumber(list.get(i).getLineNumber());
                if (PriceChangeDeliveryTempTableAdapter.IsItemExistsInDb(list.get(i).getItem_id(), dsp_id) > 0) {
                    if (Double.parseDouble(PriceChangeDeliveryTempTableAdapter.getNewPrice(list.get(i).getItem_id(), list.get(i).getLineNumber(), list.get(i).getFinal_h_uom(), dsp_id, list.get(i).getTrans_type())) > 0) {
                        model.setFinHUomPrice(PriceChangeDeliveryTempTableAdapter.getNewPrice(list.get(i).getItem_id(), list.get(i).getLineNumber(), list.get(i).getFinal_h_uom(), dsp_id, list.get(i).getTrans_type()));
                    } else {
                        model.setFinHUomPrice(list.get(i).getItemPrice());
                    }
                    model.setFinLUomPrice("0.00");
                    model.setPriceUpdateFlag("1");
                } else {
                    // model.setFinHUomPrice(list.get(i).getItemPrice());
                    model.setFinHUomPrice(list.get(i).getCaseprice());
                    model.setFinLUomPrice(list.get(i).getPieceprice());
                    model.setPriceUpdateFlag("0");
                }
                model.setDisc_amt(list.get(i).getDisc_amt());
                // model.setDisc_percentage(list.get(i).getDisc_percentage());
                // model.setDisc_percentage("0");
                model.setReqQty(list.get(i).getReqQty());
                model.setCollected(list.get(i).getCollected());
                model.setPrevDelivered(list.get(i).getPrevDelivered());
                model.setEnableDeliveryHold(list.get(i).getEnableDeliveryHold());
                model.setLineNumber(list.get(i).getLineNumber());
                if (list.get(i).getIsVatEnabled().equals("")) {
                    model.setIsVatEnabled("Y");
                } else {
                    model.setIsVatEnabled(list.get(i).getIsVatEnabled());
                }
                if (list.get(i).getVatPercent() == null || list.get(i).getVatPercent().equals("")) {
                    model.setVatPercent("0");
                } else {
                    model.setVatPercent(list.get(i).getVatPercent());
                }
                model.setIndex(i);
                model.setTrans_type(list.get(i).getTrans_type());

                model.setVatAmount("0");
                model.setSpec(list.get(i).getSpec());
                model.setWeighing_item(list.get(i).getWeighing_item());
                model.setReasonId("0");
                model.setReasonCode("0");
                model.setLoseInTransit("N");
                // model.setCaseprice(RouteItemsSelUOMTableAdapter.getUomPrice(list.get(i).getItem_id(), list.get(i).getFinal_h_uom()));
                model.setIsDeliveryHold(list.get(i).getEnableDeliveryHold());
                model.setItemPrice(list.get(i).getItemPrice());
                model.setIs_promo(list.get(i).getIs_promo());
                model.setPriceUpdateHFlag("0");
                model.setPriceUpdateLFlag("0");
                double discPercent = Double.parseDouble(list.get(i).getDisc_percentage()) * 100;
                model.setDisc_percentage(String.valueOf(discPercent));

                deliveryDetailList.add(model);
                SpinnerDataModel data1 = new SpinnerDataModel();
                data1.setId((list.get(i).getCat_id()));
//                    data1.setName(CategoryTableAdapter.getCatNameFromID(list.get(i).getCat_id()));
                data1.setName(list.get(i).getCatName());
                categoryList.add(data1);
                SpinnerDataModel data2 = new SpinnerDataModel();
                data2.setId((list.get(i).getSub_id()));
//                   data2.setName(SubCategoryTableAdapter.getSingleSubCategoryName(list.get(i).getSub_id(), list.get(i).getCat_id()));
                data2.setName(list.get(i).getSubCatName());
                subCatList.add(data2);
                Collections.sort(deliveryDetailList, new Comparator<DeliveryDetailNewDataModel>() {
                    @Override
                    public int compare(DeliveryDetailNewDataModel lhs, DeliveryDetailNewDataModel rhs) {
                        return lhs.getSortOrder() - rhs.getSortOrder();
                    }
                });
//                    if (list.get(i).getSpec().equals("Y")) {
                //if (DeliveryBatchTableAdapter.IsItemExits(list.get(i).getItem_id(), list.get(i).getLineNumber(), dsp_id) <= 0) {

                ArrayList<BatchArrayList> batchArray = new ArrayList<>();

                ArrayList<BatchArrayList> model1 = LoadInBatchTableAdapter.getAllBatchDataforAllItemLmd(dsp_id, list.get(i).getItem_id(), list.get(i).getSpec(), list.get(i).getTrans_type());

                for (int j = 0; j < model1.size(); j++) {
                    BatchArrayList data = new BatchArrayList();
                    data.setDspSerialId(model1.get(j).getDspSerialId());
                    data.setDspDetailId(model1.get(j).getDspDetailId());
                    data.setItemId(model1.get(j).getItemId());
                    data.setBatch_Code(model1.get(j).getBatch_Code());
                    data.setBatch_Date(model1.get(j).getBatch_Date());
                    data.setBatch_Uom(model1.get(j).getBatch_Uom());
                    data.setSysQty(model1.get(j).getLiQty());
                    data.setAdjQty("0");
                    data.setLiQty(model1.get(j).getLiQty());
                    data.setDspId(dsp_id);
                    data.setLineNumber(list.get(i).getLineNumber());
                    data.setTransType(list.get(i).getTrans_type());
                    batchArray.add(data); //saving data into arraylist
                }
                if (batchArray.size() > 0) {
                    if (list.get(i).getSpec().equals("Y")) {
                        DeliveryBatchTableAdapter.insertAllBatchData(batchArray);
                    } else {
                        DeliverySerialTableAdapter.insertAllSerialData(batchArray);
                    }
                }
//                    }
                //}
//                    else if (list.get(i).getSpec().equals("S")) {
//                        //if (DeliverySerialTableAdapter.IsItemExits(list.get(i).getItem_id(), list.get(i).getLineNumber(), dsp_id) <= 0) {
//                        ArrayList<BatchArrayList> batchArraySerial = new ArrayList<>();
//                        ArrayList<SerialBatchDataModel> model2 = LoadInSerialTableAdapter.getAllSerialData(list.get(i).getItem_id(), dsp_id);
//                        for (int j = 0; j < model2.size(); j++) {
//                            if (Integer.parseInt(model2.get(j).getLiQty()) > 0) {
//                                BatchArrayList data = new BatchArrayList();
//                                data.setDspSerialId(model2.get(j).getDspSerialId());
//                                data.setDspDetailId(model2.get(j).getDspDetailId());
//                                data.setItemId(model2.get(j).getItemId());
//                                data.setBatch_Code(model2.get(j).getBatchCode());
//                                data.setBatch_Date(model2.get(j).getBatchDate());
//                                data.setLiQty(model2.get(j).getLiQty());
//                                data.setAdjQty("0");
//                                data.setLih_id(dsp_id);
//                                data.setLineNumber(list.get(i).getLineNumber());
//                                batchArraySerial.add(data);
//                            }
//
//                        }
//                        DeliverySerialTableAdapter.insertAllSerialData(batchArraySerial);
//                    }
                //}


            }
            delivery_itemsAdapter.notifyDataSetChanged();
            // delivery_itemsAdapter.updateList(deliveryDetailList);
            priceCalculationNew();
            setCategorySpinner();
            setsubCatSpinner();
            if (deliveryDetailList.size() == 0) {
                btnProceed.setVisibility(View.INVISIBLE);
            } else {
                btnProceed.setVisibility(View.VISIBLE);
            }
            int isallqty = 0;
            for (int i = 0; i < deliveryDetailList.size(); i++) {

                if (!deliveryDetailList.get(i).getLiHQty().equals("0") || !deliveryDetailList.get(i).getLiLQty().equals("0")) {
                    isallqty = 1;
                    break;
                }
            }
            if (isallqty == 0) {
                btnProceed.setVisibility(View.INVISIBLE);
            } else {
                btnProceed.setVisibility(View.VISIBLE);
            }
            //cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);

        }
//        else if(isPage.equals("Approval")){
//            getApprovalDetailsData();
//            //getApprovalStatus();
//
//        }
        else if (isPage.equals("dispatchEdit")) {
            getEditSalesOrderDetailsData();
        } else if (isPage.equals("Approval")) {
            getApprovalDetailsData();
        }
        }
        catch (Exception e) {
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
        }
    }

    public Boolean isDataChanged() {
        for (int i = 0; i < deliveryDetailList.size(); i++) {
            if (!((deliveryDetailList.get(i).getAdjHQty().equals("0")) || (deliveryDetailList.get(i).getAdjHQty().equals("0.0")) || (deliveryDetailList.get(i).getAdjHQty().equals("0.00")) || (deliveryDetailList.get(i).getAdjHQty().equals("0.000")))) {
                return true;
            }
        }
        return false;
    }

    public Boolean isDataChange() {
        int changeFlag = 0;
        for (int i = 0; i < deliveryDetailList.size(); i++) {
            if (Double.parseDouble(deliveryDetailList.get(i).getAdjHQty()) > 0 || Double.parseDouble(deliveryDetailList.get(i).getAdjLQty()) > 0) {
                // if (!((deliveryDetailList.get(i).getAdjHQty().equals("0")) || (deliveryDetailList.get(i).getAdjHQty().equals("0.0")) || (deliveryDetailList.get(i).getAdjHQty().equals("0.00")) || (deliveryDetailList.get(i).getAdjHQty().equals("0.000")))) {
                //return true;
                changeFlag = 1;
                break;
            } else {
                changeFlag = 0;
            }
        }
        if (changeFlag == 1) {
            return true;
        } else {
            return false;
        }
    }

    public Boolean isFullyDelivered() {
        int flag = 0;
        for (int i = 0; i < deliveryDetailList.size(); i++) {
            if (deliveryDetailList.get(i).getApprovalStatus().equals("R")) {
                if (((deliveryDetailList.get(i).getAdjHQty().equals("0")) || (deliveryDetailList.get(i).getAdjHQty().equals("0.0")) || (deliveryDetailList.get(i).getAdjHQty().equals("0.00")) || (deliveryDetailList.get(i).getAdjHQty().equals("0.000")))) {
                    flag = 1;
                } else {
                    flag = 0;
                    break;
                }
            } else {
                flag = 1;
            }
        }
        if (flag == 1) {
            return true;
        } else {
            return false;
        }
    }

    public Boolean isFullyDeliveredData() {
        int flag = 0;
        for (int i = 0; i < deliveryDetailList.size(); i++) {
            if (deliveryDetailList.get(i).getApprovalStatus().equals("R")) {
                if (!(Double.parseDouble(deliveryDetailList.get(i).getAdjHQty()) > 0 || Double.parseDouble(deliveryDetailList.get(i).getAdjLQty()) > 0)) {
                    flag = 1;
                } else if (!(Double.parseDouble(deliveryDetailList.get(i).getFinHQty()) > 0 || Double.parseDouble(deliveryDetailList.get(i).getFinLQty()) > 0)) {
                    flag = 1;
                }
//
                else {
                    flag = 0;
                    break;
                }
            } else {
                flag = 1;
            }
        }
        if (flag == 1) {
            return true;
        } else {
            return false;
        }
    }

    public Boolean isItemsFullyAdjusted() {
        int flag = 0;
        for (int i = 0; i < deliveryDetailList.size(); i++) {
            if (deliveryDetailList.get(i).getApprovalStatus().equals("R")) {
                if (!(Double.parseDouble(deliveryDetailList.get(i).getFinHQty()) > 0 || Double.parseDouble(deliveryDetailList.get(i).getFinLQty()) > 0)) {
                    flag = 1;
                }
//                if (((deliveryDetailList.get(i).getFinHQty().equals("0")) || (deliveryDetailList.get(i).getFinHQty().equals("0.0"))|| (deliveryDetailList.get(i).getFinHQty().equals("0.00"))|| (deliveryDetailList.get(i).getFinHQty().equals("0.000")))) {
//                    flag = 1;
//                }
                else {
                    flag = 0;
                    break;
                }
            } else {
                flag = 0;
                break;
            }
        }
        if (flag == 1) {
            return true;
        } else {
            return false;
        }
    }


    public Boolean isItemsFullyAdjustedForall() {
        int flag = 0;
        for (int i = 0; i < deliveryDetailList.size(); i++) {
            if (!(Double.parseDouble(deliveryDetailList.get(i).getFinHQty()) > 0 || Double.parseDouble(deliveryDetailList.get(i).getFinLQty()) > 0)) {
                //if (((deliveryDetailList.get(i).getFinHQty().equals("0")) || (deliveryDetailList.get(i).getFinHQty().equals("0.0"))|| (deliveryDetailList.get(i).getFinHQty().equals("0.00"))|| (deliveryDetailList.get(i).getFinHQty().equals("0.000")))) {
                flag = 1;
            } else {
                flag = 0;
                break;
            }

        }
        if (flag == 1) {
            return true;
        } else {
            return false;
        }
    }

    public Boolean isZeroDelivered() {
        int flag = 0;
        for (int i = 0; i < deliveryDetailList.size(); i++) {
            if (deliveryDetailList.get(i).getApprovalStatus().equals("R")) {
                if (((deliveryDetailList.get(i).getFinHQty().equals("0")) && (deliveryDetailList.get(i).getFinLQty().equals("0")))) {
                    flag = 1;
                } else {
                    flag = 0;
                    break;
                }
            } else {
                flag = 1;
            }
        }
        if (flag == 1) {
            return true;
        } else {
            return false;
        }

    }


    private void initCustomerRecyclerView() {
        rvItems = findViewById(R.id.rv_items);
        SimpleItemAnimator itemAnimator = (SimpleItemAnimator) rvItems.getItemAnimator();
        itemAnimator.setSupportsChangeAnimations(false);
        setCustomerLayoutManager();
        delivery_itemsAdapter = new DeliveryDetailAdapter(this, deliveryDetailList, isPage, reasonId);
        rvItems.setAdapter(delivery_itemsAdapter);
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
        deliveryDetailList.clear();
        delivery_itemsAdapter.notifyDataSetChanged();
    }


    @TargetApi(Build.VERSION_CODES.R)
    private void listener() {
        try {

        ivMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String delStatus = DeliveryHeaderTableAdapter.getDeliveryStatus(dsp_id);
                if (delStatus.equals("ND")) {
                    PopupMenu menuObject = new PopupMenu(DeliveryDetailActivity.this, v);
                    menuObject.inflate(R.menu.menu_price_only);
                    ////
                    MenuItem doc = menuObject.getMenu().findItem(R.id.changeOrder_type);
                    MenuItem doc2 = menuObject.getMenu().findItem(R.id.changeDelnoteInv);

                    if (invoice_status.equals("post_invoice")) {
                        if(deliveryNoteInvType.equals("DNS") && payment_type.equals("CR")){ //restricts to proceed as cash when DNS is enable
                            doc.setVisible(false);

                        }
                        else{
                            doc.setVisible(true);
                            if (payment_type != null  & payment_type.equals("CR"))
                                doc.setTitle(getResources().getString(R.string.proceed_as_cash_order));
                            else if(payment_type != null && Set.of("CS", "HC", "POS", "CH").contains(payment_type))
                                doc.setTitle(getResources().getString(R.string.proceed_as_credit_order));
                        }
                        if(deliveryNoteInvType.equals("INV") && Set.of("CS", "HC", "POS", "CH").contains(payment_type)){ //restricts to proceed as DNS when payment type is cash
                            doc2.setVisible(false);
                        }
                        else{
                            doc2.setVisible(true);
                            if (deliveryNoteInvType.equals("DNS"))
                                doc2.setTitle(getResources().getString(R.string.proceed_as_invoice));
                            else
                                doc2.setTitle(getResources().getString(R.string.proceed_as_delivery_note));
                        }

                    } else {
                        doc.setVisible(false);
                        doc2.setVisible(false);
                    }







                    /////

                    menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                        @Override
                        public boolean onMenuItemClick(MenuItem item) {

                            switch ((item.getItemId())) {
                                case R.id.print:
                                    Intent intent = new Intent(DeliveryDetailActivity.this, PriceUpdateActivity.class);
                                    intent.putExtra("customer_id", customer_id);
                                    intent.putExtra("transaction_id", transaction_id);
                                    intent.putExtra("isPage", "delivery");
                                    intent.putExtra("dsp_id", dsp_id);
                                    intent.putExtra("dlnId", dlnId);
                                    startActivityForResult(intent, 2);

                                    return true;
                                case R.id.changeOrder_type:
                                    checkOrderTypeDataAcceptable();
                                    return true;
                                case R.id.changeDelnoteInv:
                                    checkDelNoteInvDataAcceptable();
                                    return true;
                            }
                            return true;


                        }
                    });
                    menuObject.show();
                }
                else {
                    PopupMenu menuObject = new PopupMenu(DeliveryDetailActivity.this, v);
                    menuObject.inflate(R.menu.menu_price_update);

                    MenuItem doc = menuObject.getMenu().findItem(R.id.changeOrder_type);
                    MenuItem doc2 = menuObject.getMenu().findItem(R.id.changeDelnoteInv);

                    if (invoice_status.equals("post_invoice")) {
                        if(deliveryNoteInvType.equals("DNS") && payment_type.equals("CR")){ //restricts to proceed as cash when DNS is enable
                            doc.setVisible(false);

                        }
                        else{
                            doc.setVisible(true);
                            if (payment_type != null  & payment_type.equals("CR"))
                                doc.setTitle(getResources().getString(R.string.proceed_as_cash_order));
                            else if(payment_type != null && Set.of("CS", "HC", "POS", "CH").contains(payment_type))
                                doc.setTitle(getResources().getString(R.string.proceed_as_credit_order));
                        }
                        if(deliveryNoteInvType.equals("INV") && Set.of("CS", "HC", "POS", "CH").contains(payment_type)){ //restricts to proceed as DNS when payment type is cash
                            doc2.setVisible(false);
                        }
                        else{
                            doc2.setVisible(true);
                            if (deliveryNoteInvType.equals("DNS"))
                                doc2.setTitle(getResources().getString(R.string.proceed_as_invoice));
                            else
                                doc2.setTitle(getResources().getString(R.string.proceed_as_delivery_note));
                        }

                    } else {
                        doc.setVisible(false);
                        doc2.setVisible(false);
                    }
                    ///
                    menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                        @Override
                        public boolean onMenuItemClick(MenuItem item) {

                            switch ((item.getItemId())) {
                                case R.id.print:
                                    Intent intent = new Intent(DeliveryDetailActivity.this, PriceUpdateActivity.class);
                                    intent.putExtra("customer_id", customer_id);
                                    intent.putExtra("transaction_id", transaction_id);
                                    intent.putExtra("isPage", "delivery");
                                    intent.putExtra("dsp_id", dsp_id);
                                    intent.putExtra("dlnId", dlnId);
                                    startActivityForResult(intent, 2);

                                    return true;
                                case R.id.markasnd:
                                    FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
                                    Fragment prev = getSupportFragmentManager().findFragmentByTag("delivery");
                                    if (prev != null) {
                                        ft.remove(prev);
                                    }
                                    ft.addToBackStack(null);
                                    DeliveryNDSelectReasonFragment reasonDialogFragment = new DeliveryNDSelectReasonFragment();
                                    Bundle bundle = new Bundle();
                                    String rsnid = DeliveryHeaderTableAdapter.getndreasonid(dsp_id);
                                    bundle.putString("dsp_id", dsp_id);
                                    bundle.putString("reasonId", rsnid);// item_list.get(pos).getUserReason());
                                    bundle.putString("reasonIdNew", rsnid);// item_list.get(pos).getUserReasonNew());
                                    reasonDialogFragment.setArguments(bundle);
                                    reasonDialogFragment.show(getSupportFragmentManager(), "showImage");
                                    return true;
                                case R.id.changeOrder_type:
                                    checkOrderTypeDataAcceptable();
                                    return true;
                                case R.id.changeDelnoteInv:
                                    checkDelNoteInvDataAcceptable();
                                    return true;
//                                    case R.id.viewSalesPerson:
//                                        FragmentTransaction sp = getSupportFragmentManager().beginTransaction();
//                                        Fragment prevSp = getSupportFragmentManager().findFragmentByTag("salePerson");
//                                        if (prevSp != null) {
//                                            sp.remove(prevSp);
//                                        }
//                                        sp.addToBackStack(null);
//                                        ViewSalesPersonFragment viewSalesFragment = new ViewSalesPersonFragment();
//                                        Bundle bundleSp = new Bundle();
//                                        bundleSp.putString("dln_id", dlnId);
//                                        viewSalesFragment.setArguments(bundleSp);
//                                        viewSalesFragment.show(getSupportFragmentManager(), "salesPersonDetail");
//                                        return true;
                            }
                            return true;


                        }
                    });
                    menuObject.show();
                }
            }
        });
        ivMenu_pd_aprroval_delete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                PopupMenu menuObject = new PopupMenu(DeliveryDetailActivity.this, v);
                menuObject.inflate(R.menu.menu_delete);
                menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                    @Override
                    public boolean onMenuItemClick(MenuItem item) {
                        String cld_clr_id = PartialDeliveryApprovalHeaderTableAdapter.getcld_clr_id(dsp_id);
                        PartialDeliveryApprovalHeaderTableAdapter.deletePartialDelivery(dsp_id);
                        PartialDeliveryApprovalDetailTableAdapter.deleteCollection(Integer.parseInt(cld_clr_id));
                        String delStatus = DeliveryHeaderTableAdapter.getDeliveryStatus(dsp_id);
                        if (delStatus.equals("PD")) {
                            DeliveryHeaderTableAdapter.updateIsUpdate(dsp_id, "N", "ND", "Y");
                        } else {
                            DeliveryHeaderTableAdapter.updateIsUpdate(dsp_id, "N", "NP", "N");
                        }

                        showAlertDialog(getString(R.string.alert), getString(R.string.this_order_rejected), getString(R.string.ok), "", "delete");
//


                        return true;
                    }
                });
                menuObject.show();
            }
        });

        rlBack.setOnClickListener(view -> {
            if (isPage.equals("dispatch") || isPage.equals("dispatchEdit")) {
                if (isDataChanged()) {
                    showAlertDialog(getString(R.string.alert), getString(R.string.Do_you_want_to_discard_changes), getString(R.string.yes), getString(R.string.no), "back");
                } else {
                    showAlertDialog(getString(R.string.alert), getString(R.string.Do_you_want_to_exit), getString(R.string.yes), getString(R.string.no), "back");
                }
            } else {
                finish();
            }

        });
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                if (etSearch.getText().length() > 0) {
                    ivClear.setVisibility(View.VISIBLE);
                } else {
                    ivClear.setVisibility(View.INVISIBLE);
                }
            }

            @Override
            public void afterTextChanged(Editable editable) {

                if (etSearch.getText().length() > 0) {
                    ivClear.setVisibility(View.VISIBLE);
                    delivery_itemsAdapter.updateList(filter(editable.toString().toLowerCase()));
                } else {
                    ivClear.setVisibility(View.INVISIBLE);
                    delivery_itemsAdapter.updateList(deliveryDetailList);
                }
            }

        });
        ivClear.setOnClickListener(view -> {
            etSearch.setText("");
        });
        btnProceed.setOnClickListener(v -> {
                try {

            if (Double.parseDouble(sTotalVal) > 0) {
                if (isPage.equals("Approval")) {
                    if (isFullyDeliveredData()) {
                        if (isItemsFullyAdjusted()) {
                            showAlertDialog(getResources().getString(R.string.alert), getString(R.string.Please_cancel_this_order) +
                                            " ",
                                    getResources().getString(R.string.Continue), getResources().getString(R.string.Cancel), "Rejectedpditems");
                        }
                        else {
                            if (deliveryNoteInvType.equals("DNS") && (payment_type != null &&
                                    Set.of("CS", "HC", "POS", "CH").contains(payment_type)) && invoice_status.equals("post_invoice")) {
                                LmdChangeOrderTypeDialog newDialogFragment = new LmdChangeOrderTypeDialog();
                                Bundle bundle1 = new Bundle();
                                bundle1.putString("cusID", customer_id);
                                bundle1.putString("transaction_id", transaction_id);

                                bundle1.putString("type", "deliverynote");
                                bundle1.putString("payment_type", payment_type);
                                bundle1.putString("dspOrdId", dspOrdId);
                                newDialogFragment.setArguments(bundle1);
                                newDialogFragment.show(getSupportFragmentManager(), "New_Dialog_Fragment");
                                return;
                            }
                            else{
                                showAlertDialog(getResources().getString(R.string.alert), getString(R.string.Do_you_wish_to_continue), getString(R.string.yes), getString(R.string.no), "proceed");
                            }
                        }
                    } else {
                        showAlertDialog(getResources().getString(R.string.alert), getString(R.string.only_zero_or_fully_delivery), getString(R.string.ok), "", "zeroDelivery");
                    }
                } else {
                    if (invoice_status.equals("pre_invoice")) {
                        showAlertDialog(getResources().getString(R.string.alert), getString(R.string.Do_you_wish_to_continue), getString(R.string.yes), getString(R.string.no), "proceed");
                    }
                    else {
                        if (isDataChange()) {
                            //if (!(isPage.equals("dispatchEdit"))) {
                            if (ApprovalStatusTableAdapter.getApprovalStatusCount(dsp_id).equals("0")) {
                                CustomerDataModel cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
                                CheckNetworkStatus status2 = new CheckNetworkStatus(this);
                                if (status2.isConnected() != null) {
                                    if (isItemsFullyAdjustedForall()) {
                                        showAlertDialog(getResources().getString(R.string.alert), getString(R.string.all_items_are_fuuly_adjusted), getString(R.string.ok), "", "");
                                    } else {
                                        sendPartialDeliveryApproval();
                                    }
                                } else {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                                            getResources().getString(R.string.ok), "", "");
//
                                }
                            } else {
                                if (deliveryNoteInvType.equals("DNS") && (payment_type != null &&
                                        Set.of("CS", "HC", "POS", "CH").contains(payment_type)) && invoice_status.equals("post_invoice")) {
                                    LmdChangeOrderTypeDialog newDialogFragment = new LmdChangeOrderTypeDialog();
                                    Bundle bundle1 = new Bundle();
                                    bundle1.putString("cusID", customer_id);
                                    bundle1.putString("transaction_id", transaction_id);

                                    bundle1.putString("type", "deliverynote");
                                    bundle1.putString("payment_type", payment_type);
                                    bundle1.putString("dspOrdId", dspOrdId);
                                    newDialogFragment.setArguments(bundle1);
                                    newDialogFragment.show(getSupportFragmentManager(), "New_Dialog_Fragment");
                                    return;
                                }
                                else{
                                    showAlertDialog(getResources().getString(R.string.alert), getString(R.string.Do_you_wish_to_continue), getString(R.string.yes), getString(R.string.no), "proceed");
                                }
//                                showAlertDialog("", getString(R.string.Do_you_wish_to_continue), getString(R.string.yes), getString(R.string.no), "proceed");
                            }

                        } else {
                            if (deliveryNoteInvType.equals("DNS") && (payment_type != null &&
                                    Set.of("CS", "HC", "POS", "CH").contains(payment_type))  && invoice_status.equals("post_invoice")) {
                                LmdChangeOrderTypeDialog newDialogFragment = new LmdChangeOrderTypeDialog();
                                Bundle bundle1 = new Bundle();
                                bundle1.putString("cusID", customer_id);
                                bundle1.putString("transaction_id", transaction_id);
                                bundle1.putString("type", "deliverynote");
                                bundle1.putString("payment_type", payment_type);
                                bundle1.putString("dspOrdId", dspOrdId);
                                newDialogFragment.setArguments(bundle1);
                                newDialogFragment.show(getSupportFragmentManager(), "New_Dialog_Fragment");
                                return;
                            }
                            else{
                                showAlertDialog(getResources().getString(R.string.alert), getString(R.string.Do_you_wish_to_continue), getString(R.string.yes), getString(R.string.no), "proceed");
                            }
//                            showAlertDialog("", getString(R.string.Do_you_wish_to_continue), getString(R.string.yes), getString(R.string.no), "proceed");
                        }
                    }
                }
//                                } else {
//                                    BatchErrorDeliveryFragment undoDialogFragment = new BatchErrorDeliveryFragment();
//                                    Bundle bundle = new Bundle();
//                                    bundle.putString("isPage", "delivery");
//                                    bundle.putString("itemId", getCalculatedBatchNew());
//                                    bundle.putString("isIssue", "finalQtyIssue");
//                                    undoDialogFragment.setArguments(bundle);
//                                    undoDialogFragment.show(getSupportFragmentManager(), "undo");
//                                }
//                            } else {
//                                BatchErrorDeliveryFragment undoDialogFragment = new BatchErrorDeliveryFragment();
//                                Bundle bundle = new Bundle();
//                                bundle.putString("isPage", "delivery");
//                                bundle.putString("itemId", getCalculatedBatch());
//                                bundle.putString("isIssue", "SysQtyIssue");
//                                undoDialogFragment.setArguments(bundle);
//                                undoDialogFragment.show(getSupportFragmentManager(), "undo");
//                            }
//                        }
//                        else {
//                            showAlertDialog("Alert", getString(R.string.td_item_not_adjusted), "OK", "", "");
//                        }
            } else {
                new CustomAlertDialog.Builder()
                        .with(this)
                        .setTitle(getString(R.string.alert))
                        .setDescription(getResources().getString(R.string.zero_value_invoice))
                        .setPositiveButtonText(getResources().getString(R.string.ok))
                        .setNegativeButtonText("")
                        .isCancelable(false)
                        .setListener(this)
                        .setTag("back")
                        .show();
            }

                } catch (Exception e) {
                    showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
                }


        });
        tvRemark.setOnClickListener(v -> {
            if (tvRemark.getMaxLines() == 1) {
                tvRemark.setMaxLines(Integer.MAX_VALUE);
            } else {
                tvRemark.setMaxLines(1);
                tvRemark.setEllipsize(TextUtils.TruncateAt.END);
            }

        });
        categorySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                // setsubCatSpinner();

                spinnerFilter(categoryList.get(position).getId(), subCatList.get(subCatSpinner.getSelectedItemPosition()).getId());
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
        subCatSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                spinnerFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(position).getId());
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
        }
        catch (Exception e) {
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
        }

    }

    private void proceedAfterCashCheck() {
        if (Double.parseDouble(sTotalVal) > 0) {
//                        if (isSaleAndTradeDealItem()){
//                            if (getCalculatedBatch().equals("Y")) {
//                                if (getCalculatedBatchNew().equals("Y")) {
            if (isPage.equals("Approval")) {
                if (isFullyDeliveredData()) {
                    if (isItemsFullyAdjusted()) {
                        showAlertDialog(getResources().getString(R.string.alert), getString(R.string.Please_cancel_this_order) +
                                        " ",
                                getResources().getString(R.string.Continue), getResources().getString(R.string.Cancel), "Rejectedpditems");
                    } else {
                        showAlertDialog(getResources().getString(R.string.alert), getString(R.string.Do_you_wish_to_continue), getString(R.string.yes), getString(R.string.no), "proceed");
                    }
                } else {
                    showAlertDialog(getResources().getString(R.string.alert), getString(R.string.only_zero_or_fully_delivery), getString(R.string.ok), "", "zeroDelivery");
                }
            } else {
                if (invoice_status.equals("pre_invoice")) {
                    showAlertDialog(getResources().getString(R.string.alert), getString(R.string.Do_you_wish_to_continue), getString(R.string.yes), getString(R.string.no), "proceed");
                } else {
                    if (isDataChange()) {
                        //if (!(isPage.equals("dispatchEdit"))) {
                        if (ApprovalStatusTableAdapter.getApprovalStatusCount(dsp_id).equals("0")) {
                            CustomerDataModel cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
                            CheckNetworkStatus status2 = new CheckNetworkStatus(this);
                            if (status2.isConnected() != null) {
                                if (isItemsFullyAdjustedForall()) {
                                    showAlertDialog(getResources().getString(R.string.alert), getString(R.string.all_items_are_fuuly_adjusted), getString(R.string.ok), "", "");
                                } else {
                                    sendPartialDeliveryApproval();
                                }
                            } else {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                                        getResources().getString(R.string.ok), "", "");
//
                            }
                        } else {
                            showAlertDialog(getResources().getString(R.string.alert), getString(R.string.Do_you_wish_to_continue), getString(R.string.yes), getString(R.string.no), "proceed");
                        }

                    } else {
                        showAlertDialog(getResources().getString(R.string.alert), getString(R.string.Do_you_wish_to_continue), getString(R.string.yes), getString(R.string.no), "proceed");
                    }
                }
            }
//                                } else {
//                                    BatchErrorDeliveryFragment undoDialogFragment = new BatchErrorDeliveryFragment();
//                                    Bundle bundle = new Bundle();
//                                    bundle.putString("isPage", "delivery");
//                                    bundle.putString("itemId", getCalculatedBatchNew());
//                                    bundle.putString("isIssue", "finalQtyIssue");
//                                    undoDialogFragment.setArguments(bundle);
//                                    undoDialogFragment.show(getSupportFragmentManager(), "undo");
//                                }
//                            } else {
//                                BatchErrorDeliveryFragment undoDialogFragment = new BatchErrorDeliveryFragment();
//                                Bundle bundle = new Bundle();
//                                bundle.putString("isPage", "delivery");
//                                bundle.putString("itemId", getCalculatedBatch());
//                                bundle.putString("isIssue", "SysQtyIssue");
//                                undoDialogFragment.setArguments(bundle);
//                                undoDialogFragment.show(getSupportFragmentManager(), "undo");
//                            }
//                        }
//                        else {
//                            showAlertDialog("Alert", getString(R.string.td_item_not_adjusted), "OK", "", "");
//                        }
        } else {
            new CustomAlertDialog.Builder()
                    .with(this)
                    .setTitle(getString(R.string.alert))
                    .setDescription(getResources().getString(R.string.zero_value_invoice))
                    .setPositiveButtonText(getResources().getString(R.string.ok))
                    .setNegativeButtonText("")
                    .isCancelable(false)
                    .setListener(this)
                    .setTag("back")
                    .show();
        }

    }

    private Boolean isSaleAndTradeDealItem() {

        String isDetailFlag = "N";
//        for(int i=0;i<deliveryDetailList.size();i++) {
//            if (deliveryDetailList.get(i).getTrans_type().equals("SL")) {
//                if (!isTDItemExist(deliveryDetailList.get(i).getItem_id(), deliveryDetailList.get(i).getLineNumber())) {
//                    isDetailFlag = "N";
//                    break;
//                } else {
//                    isDetailFlag = "Y";
//                }
//            } else {
//                isDetailFlag = "Y";
//            }
//        }
        for (int i = 0; i < deliveryDetailList.size(); i++) {
            if (deliveryDetailList.get(i).getTrans_type().equals("SL")) {
                if (!isTDItemExist(deliveryDetailList.get(i).getItem_id(), deliveryDetailList.get(i).getLineNumber())) {
                    if (Double.parseDouble(deliveryDetailList.get(i).getAdjHQty()) > 0 || Double.parseDouble(deliveryDetailList.get(i).getAdjLQty()) > 0) {
                        isDetailFlag = "N";
                        break;
                    } else {
                        isDetailFlag = "Y";
                    }
                } else {
                    isDetailFlag = "Y";
                }
            } else {
                isDetailFlag = "Y";
            }
        }
        if (isDetailFlag.equals("Y")) {
            return true;
        } else {
            return false;
        }
    }

    private String getCalculatedBatch() {

        String itemId = "";
        int continueFlag = 0;
//        try {
        for (int i = 0; i < deliveryDetailList.size(); i++) {
            double upcDb = Double.parseDouble(String.format("%.3f", Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(deliveryDetailList.get(i).getItem_id(), deliveryDetailList.get(i).getLiHUom()))));
            if (deliveryDetailList.get(i).getSpec().equals("Y")) {
                Double total = 0.00;
                ArrayList<BatchArrayList> model = DeliveryBatchTableAdapter.getAllBatchData(deliveryDetailList.get(i).getItem_id(), dsp_id, deliveryDetailList.get(i).getTrans_type());
                for (int j = 0; j < model.size(); j++) {
                    total = total + Double.parseDouble(String.format("%.3f", Double.parseDouble(model.get(j).getSysQty())));

                }
                if ((Double.parseDouble(String.format("%.3f", Double.parseDouble(deliveryDetailList.get(i).getLiHQty()) * upcDb))) == Double.parseDouble(String.format("%.3f", total))) {
                    continueFlag = 1;
                } else {
                    continueFlag = 0;
                    if (itemId.equals("")) {
                        itemId = deliveryDetailList.get(i).getItem_id();
                    } else {
                        itemId = itemId + "," + deliveryDetailList.get(i).getItem_id();
                    }
//                        break;
                }
            } else if (deliveryDetailList.get(i).getSpec().equals("S")) {
                ArrayList<SerialBatchDataModel> list = DeliverySerialTableAdapter.getAllSerialData(deliveryDetailList.get(i).getItem_id(), dsp_id);
                if (Double.parseDouble(deliveryDetailList.get(i).getLiHQty()) == Double.parseDouble(String.valueOf(list.size()))) {
                    continueFlag = 1;
                } else {
                    continueFlag = 0;
                    if (itemId.equals("")) {
                        itemId = deliveryDetailList.get(i).getItem_id();
                    } else {
                        itemId = itemId + "," + deliveryDetailList.get(i).getItem_id();
                    }
                }
            } else if (deliveryDetailList.get(i).getSpec().equals("N")) {
                continueFlag = 1;
            }
        }
//        }
//        catch (Exception e){
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
//        }
//        if(continueFlag==1){
//            return "Y";
//        }
//        else {
//            return itemId;
//        }
        if (itemId.equals("")) {
            return "Y";
        } else {
            return itemId;
        }
    }

    private String getCalculatedBatchNew() {

        String itemId = "";
        int continueFlag = 0;
//        try {
        for (int i = 0; i < deliveryDetailList.size(); i++) {
            if ((deliveryDetailList.get(i).getSpec().equals("Y"))) {
                double upcDb = Double.parseDouble(String.format("%.3f", Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(deliveryDetailList.get(i).getItem_id(), deliveryDetailList.get(i).getLiHUom()))));
                Double total = 0.00;
                ArrayList<BatchArrayList> model = DeliveryBatchTableAdapter.getAllBatchData(deliveryDetailList.get(i).getItem_id(), dsp_id, deliveryDetailList.get(i).getTrans_type());
                for (int j = 0; j < model.size(); j++) {
                    total = total + Double.parseDouble(String.format("%.3f", Double.parseDouble(model.get(j).getLiQty())));

                }
                if ((Double.parseDouble(String.format("%.3f", Double.parseDouble(deliveryDetailList.get(i).getFinHQty()) * upcDb))) == Double.parseDouble(String.format("%.3f", total))) {
                    continueFlag = 1;

                } else {
                    continueFlag = 0;
                    if (itemId.equals("")) {
                        itemId = deliveryDetailList.get(i).getItem_id();
                    } else {
                        itemId = itemId + "," + deliveryDetailList.get(i).getItem_id();
                    }
                }

            } else if ((deliveryDetailList.get(i).getSpec().equals("S"))) {
                double upcDb = Double.parseDouble(String.format("%.3f", Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(deliveryDetailList.get(i).getItem_id(), deliveryDetailList.get(i).getLiHUom()))));
                Double total = 0.00;
                ArrayList<SerialBatchDataModel> list = DeliverySerialTableAdapter.getAllSerialData(deliveryDetailList.get(i).getItem_id(), dsp_id);
                for (int j = 0; j < list.size(); j++) {
                    total = total + Double.parseDouble(String.format("%.3f", Double.parseDouble(list.get(j).getLiQty())));

                }
                if ((Double.parseDouble(String.format("%.3f", Double.parseDouble(deliveryDetailList.get(i).getFinHQty()) * upcDb))) == Double.parseDouble(String.format("%.3f", total))) {
                    continueFlag = 1;

                } else {
                    continueFlag = 0;
                    if (itemId.equals("")) {
                        itemId = deliveryDetailList.get(i).getItem_id();
                    } else {
                        itemId = itemId + "," + deliveryDetailList.get(i).getItem_id();
                    }
                }

            } else if (deliveryDetailList.get(i).getSpec().equals("N")) {
                continueFlag = 1;
            }
        }
//        }
//        catch (Exception e){
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
//        }
//        if(continueFlag==1){
//            return "Y";
//        }
//        else {
//            return itemId;
//        }
        if (itemId.equals("")) {
            return "Y";
        } else {
            return itemId;
        }
    }

    private void sendPartialDeliveryApproval() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            if (!(isFinishing()) && !progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.PostPartialDeliveryPHP)
                    .setTag(Constants.PostPartialDeliveryTag)
                    .setKeys(Constants.PostPartialDeliveryKeys)
                    .setValues(new String[]{getDeliveryItemsJson(), getDeliveryBatchJson(), dspOrdId, "PD", LoginSharedPref.getUsrId(), sTotalVal, LoginSharedPref.getRotCompanyCode(), dsp_id})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", Constants.PostPartialDeliveryTag);
        }
    }

    private String getDeliveryItemsJson() {
        JSONObject obj;
        JSONArray jsonArray1 = new JSONArray();
        for (int i = 0; i < deliveryDetailList.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("ItemId", deliveryDetailList.get(i).getItem_id());
                obj.put("HigherUOM", deliveryDetailList.get(i).getFinHUom());
                obj.put("HigherQty", deliveryDetailList.get(i).getFinHQty());
                obj.put("LowerUOM", deliveryDetailList.get(i).getFinLUom());
                obj.put("LowerQty", deliveryDetailList.get(i).getFinLQty());
                obj.put("ReasonId", deliveryDetailList.get(i).getReasonId());
                obj.put("TransType", deliveryDetailList.get(i).getTrans_type());
            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray1.put(obj);
        }

        return String.valueOf(jsonArray1);

    }

    private String getDeliveryBatchJson() {
        JSONObject obj;
        JSONArray jsonArray1 = new JSONArray();
        ArrayList<BatchArrayList> data = DeliveryBatchTableAdapter.getAllBatchDataForInvoice(dsp_id);
        ArrayList<BatchArrayList> dataSerial = DeliverySerialTableAdapter.getAllSerialUploadData(dsp_id);
        data.addAll(dataSerial);
        for (int i = 0; i < data.size(); i++) {
            if (Double.parseDouble(data.get(i).getLiQty()) > 0) {
                obj = new JSONObject();
                try {
                    obj.put("PrdID", data.get(i).getItemId());
                    obj.put("BatchNum", data.get(i).getBatch_Code());
                    obj.put("BatchExpiry", data.get(i).getBatch_Date());
                    obj.put("BatchQty", data.get(i).getLiQty());
                    obj.put("TransType", data.get(i).getTransType());
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                jsonArray1.put(obj);
            }
        }

        return String.valueOf(jsonArray1);


    }

    private void setCategorySpinner() {

        try {
        HashSet<SpinnerDataModel> set2 = new HashSet<>(categoryList);
        ArrayList<SpinnerDataModel> newList2 = new ArrayList<>(set2);
        categoryList.clear();
        categoryList.addAll(newList2);
        SpinnerDataModel dataModel2 = new SpinnerDataModel();
        dataModel2.setId("0");
        dataModel2.setName(getResources().getString(R.string.all_category));
        categoryList.add(0, dataModel2);
        categoryAdapter = new SpinnerAdapter(DeliveryDetailActivity.this, categoryList);

        categorySpinner.setAdapter(categoryAdapter);
        }
        catch (Exception e) {
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
        }

    }

    private void setsubCatSpinner() {

        try {
        HashSet<SpinnerDataModel> set2 = new HashSet<>(subCatList);
        ArrayList<SpinnerDataModel> newList2 = new ArrayList<>(set2);
        subCatList.clear();
        subCatList.addAll(newList2);
        SpinnerDataModel dataModel2 = new SpinnerDataModel();
        dataModel2.setId("0");
        dataModel2.setName(getResources().getString(R.string.all_Subcategory));
        subCatList.add(0, dataModel2);
        subCatAdapter = new SpinnerAdapter(DeliveryDetailActivity.this, subCatList);
        subCatSpinner.setAdapter(subCatAdapter);
        }
        catch (Exception e) {
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
        }
    }

    private void spinnerFilter(String catId, String subCatId) {
        try {
        ArrayList<DeliveryDetailNewDataModel> list = new ArrayList<>();
        for (int i = 0; i < deliveryDetailList.size(); i++) {
            DeliveryDetailNewDataModel model = deliveryDetailList.get(i);
            if (catId.equals("0") && (subCatId.equals("") || subCatId.equals("0"))) {
                list.add(model);
            } else if (!(catId.equals("0")) && (subCatId.equals("") || subCatId.equals("0"))) {
                if (catId.equals(model.getCat_id())) {
                    list.add(model);
                }
            } else if (catId.equals("0") && !subCatId.equals("0")) {
                if (subCatId.equals(model.getSub_id())) {
                    list.add(model);
                }
            } else if (!(catId.equals("0") && subCatId.equals("0"))) {
                if (catId.equals(model.getCat_id()) && subCatId.equals(model.getSub_id())) {
                    list.add(model);
                }
            }

        }
        delivery_itemsAdapter.updateList(list);
        if (list.size() == 0) {
            tvNoData.setVisibility(View.VISIBLE);
        } else {
            tvNoData.setVisibility(View.GONE);
        }
        }
        catch (Exception e) {
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
        }
    }

    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try {
        if (String.valueOf(tag).equals("back")) {
            finish();
        } else if (String.valueOf(tag).equals("delete")) {

            finish();

        } else if (String.valueOf(tag).equals("proceed")) {

            saveTempData();

        } else if (String.valueOf(tag).equals("share")) {
            String[] sup = (String[]) supplementaryValues;

            Intent intent = new Intent(DeliveryDetailActivity.this, PdfCreatorActivity.class);
            intent.putExtra("pkey", sup[0]);
            intent.putExtra("custid", sup[1]);
            intent.putExtra("pageFlag", "deliveryNote");
            startActivity(intent);
            finish();
        } else if (String.valueOf(tag).equals("Rejectedpditems")) {
            String cld_clr_id = PartialDeliveryApprovalHeaderTableAdapter.getcld_clr_id(dsp_id);
            PartialDeliveryApprovalHeaderTableAdapter.deletePartialDelivery(dsp_id);
            PartialDeliveryApprovalDetailTableAdapter.deleteCollection(Integer.parseInt(cld_clr_id));
            String delStatus = DeliveryHeaderTableAdapter.getDeliveryStatus(dsp_id);
            if (delStatus.equals("PD")) {
                DeliveryHeaderTableAdapter.updateIsUpdate(dsp_id, "N", "ND", "Y");
            } else {
                DeliveryHeaderTableAdapter.updateIsUpdate(dsp_id, "N", "NP", "N");
            }

            showAlertDialog(getString(R.string.alert), getResources().getString(R.string.this_order_rejected), getString(R.string.ok), "", "");
            Intent intent = new Intent(DeliveryDetailActivity.this, DeliveryBatchActivity.class);
            intent.putExtra("customer_id", customer_id);
            intent.putExtra("transaction_id", transaction_id);
            startActivity(intent);
            finish();
        } else if (String.valueOf(tag).equals("download")) {
            getDeliveryDetailData();
        } else if (String.valueOf(tag).equals("countNoInternet")) {
            finish();
        } else if (String.valueOf(tag).equals("cash_invoice_confirm")) {
            proceedAfterCashCheck();
        }
        }
        catch (Exception e) {
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("back")) {

        } else if (String.valueOf(tag).equals("proceed")) {

        } else if (String.valueOf(tag).equals("share")) {
            Toast.makeText(this, getString(R.string.Delivery_added_successfully), Toast.LENGTH_SHORT).show();
            finish();
        } else if (String.valueOf(tag).equals("Rejectedpditems")) {

        } else if (String.valueOf(tag).equals("download")) {
            finish();
        } else if (String.valueOf(tag).equals("cash_invoice_confirm")) {
        }
    }

    public void confirmFragment() {
        finish();
    }

    @Override
    public void convertDelNote(String approvalID) {
        documentTypeChangeApprovalID=approvalID;
        if(deliveryNoteInvType.equals("DNS")) {
            DeliveryHeaderTableAdapter.updateDelnoteInvoiceType(dsp_id, "INV", customer_id);
            deliveryNoteInvType="INV";
        }
        else if(deliveryNoteInvType.equals("INV")){
            DeliveryHeaderTableAdapter.updateDelnoteInvoiceType(dsp_id, "DNS", customer_id);
            deliveryNoteInvType="DNS";
        }
        saveTempData();
    }

    @Override
    public void selectcashType(String approvalID) {

        paymentTermsChangeApprovalID=approvalID;

        LmdSelectCashTypeFragment menuDialog = new LmdSelectCashTypeFragment();
        Bundle bundle1 = new Bundle();

        bundle1.putString("customer_id",customer_id);
        bundle1.putString("transaction_id",transaction_id);
        bundle1.putString("paymentTermsChangeApprovalID",paymentTermsChangeApprovalID);
        menuDialog.setArguments(bundle1);
        menuDialog.show(getSupportFragmentManager(), "MenuAlert");
    }


    @Override
    public void convertOrderType(String paymentType,String approvalID) {
//        DeliveryHeaderTableAdapter.updatePaymentType(dsp_id, paymentType, customer_id);
        paymentTermsChangeApprovalID=approvalID;
        payment_type=paymentType;
        saveTempData();

    }

    private void getDeliveryDetailData() {
        try {
        for (int i = 0; i < Variables.getManualDownloadDataTags().length; i++) {
            PHPMasterDataTableAdapter.updateTagOfMasterTable(Variables.getManualDownloadDataTags()[i], "N");
        }

        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            ManualDownload manual = new ManualDownload(DeliveryDetailActivity.this, "delivery", activity);
            manual.checkThenInsertMasterPHPTagsToDB();

        } else {
            new CustomAlertDialog.Builder()
                    .with(this)
                    .setTitle(getString(R.string.alert))
                    .setDescription(getResources().getString(R.string.No_internet_connection))
                    .setPositiveButtonText(getResources().getString(R.string.ok))
                    .setNegativeButtonText("")
                    .isCancelable(false)
                    .setListener(this)
                    .setTag("countNoInternet")
                    .show();
//                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
//                        getResources().getString(R.string.ok), "", "");
        }
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "countNoInternet");

        }
    }


    public void SaveData(String Comment, String amount, Bitmap img) {
        try {
        checkLocationPermission();
        setLocationListener();

        LocationDBModel geoData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());
        DeliveryHeaderDataModel model = new DeliveryHeaderDataModel();
        model.setTransaction_id(transaction_id);
        model.setCus_id(customer_id);
        model.setDsp_id(dsp_id);
        model.setDlnID(dlnId);
        model.setDeliveryNumberLoadIn(deliveryNumberLoadIn);
        //model.setLpoNumber(lpoNumber);
        model.setRemark(Comment);
//
        model.setSub_Total(sSubTotalVal.trim());
        model.setVat(sVatVal.trim());
        model.setTotal_amount(sTotalVal.trim());
//        model.setReceive_amount(tvTotalVal.getText().toString().trim());
        model.setReceive_amount(amount);
        model.setIsPartiallyDelivered(isDataChangedModel());
        model.setDeliveryStatus(deliveryStatusCheck());
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        img.compress(Bitmap.CompressFormat.JPEG, 90, stream);
        byte[] byteArray = stream.toByteArray();
        img.recycle();
        model.setSignature(byteArray);
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            model.setCreation_mode(Variables.ONLINE);
        } else {
            model.setCreation_mode(Variables.OFFLINE);
        }
        model.setGeoCode(geoData.getLatLong());
        model.setGeoCodeName(geoData.getAddress());
        model.setDeliveyType(deliveryTypeName);
        model.setDsp_DeliveryType(deliveryType);
          model.setPaymentType(payment_type);
        // model.setDepartmentId(departmentId);
        // model.setIsPickupOrder(isPickUpOrder);
        int pkey = NewDeliveryHeaderTableAdapter.insertNewDeliveryHeader(model);

        //String orderNumber = CustomerTableAdapter.getSingleCustomerShortName(customer_id) + "-" +
        //        DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM) + "-DL-" + pkey;
        String invseq = RouteTableAdapter.GetNextInvSequence();
        // String delseq = RouteTableAdapter.GetNextDelSequence();
        String invoiceNumber = "INV_" + LoginSharedPref.getRouteCode() + "_" + invseq;
        // String delNumber = "DEL_" + LoginSharedPref.getRouteCode() + "_" + delseq;
        // NewDeliveryHeaderTableAdapter.updateDeliveryOrderID(pkey, delNumber, invoiceNumber);
        NewDeliveryHeaderTableAdapter.updateDeliveryOrderID(pkey, invoiceNumber);

        if (pkey > 0) {
            DeliveryHeaderTableAdapter.updateIsUpdateStatus(dsp_id, "Y");
            DeliveryHeaderTableAdapter.updateDeliveryStatus(dsp_id, deliveryStatusCheck());
            ArrayList<DeliveryDetailNewDataModel> Dmodel = new ArrayList<>();
            for (int i = 0; i < deliveryDetailList.size(); i++) {
                DeliveryDetailNewDataModel list = new DeliveryDetailNewDataModel();
                list.setHead_id(String.valueOf(pkey));
                list.setItem_id(deliveryDetailList.get(i).getItem_id());
                list.setLo_qty(deliveryDetailList.get(i).getLiHQty());
                list.setLo_qty_Piece(deliveryDetailList.get(i).getLiLQty());
                list.setAdj_qty(deliveryDetailList.get(i).getAdj_qty());
                list.setAdj_qty_Piece(deliveryDetailList.get(i).getAdj_qty_Piece());
                list.setFinal_qty(deliveryDetailList.get(i).getFinal_qty());
                list.setFinal_qty_Piece(deliveryDetailList.get(i).getFinal_qty_Piece());
                //list.setPrice(deliveryDetailList.get(i).getPrice());
                list.setCaseprice(deliveryDetailList.get(i).getCaseprice());
                list.setPieceprice(deliveryDetailList.get(i).getPieceprice());
                //list.setReqQty(deliveryDetailList.get(i).getReqQty());
                list.setCollected(deliveryDetailList.get(i).getCollected());
                list.setItem_upc(deliveryDetailList.get(i).getItem_upc());
                list.setLineTotal(deliveryDetailList.get(i).getLineTotal());
                list.setVatAmount(deliveryDetailList.get(i).getVatAmount());
                list.setDsp_ID(dsp_id);
                list.setH_uom(deliveryDetailList.get(i).getFinHUom());
                list.setL_uom(deliveryDetailList.get(i).getFinLUom());
                list.setCusId(customer_id);
                list.setPayment_type(payment_type);
                //list.setUom(CustomerItemsTableAdapter.getUom(customer_id, deliveryDetailList.get(i).getItem_id()));
                list.setWeighing_item(deliveryDetailList.get(i).getWeighing_item());
                list.setLineNumber(deliveryDetailList.get(i).getLineNumber());
                list.setSpec(deliveryDetailList.get(i).getSpec());

//
                Dmodel.add(list);
            }


            NewDeliveryDetailTableAdapter.insertAllDeliveryDetails(Dmodel);
            if (logFile != null) {
                logFile.generateHeadLineLog("Delivery data");
                logFile.generateKeyValueLog("OrderNumber", invoiceNumber);
                logFile.generateKeyValueLog("CustomerID", customer_id);
                logFile.generateKeyValueLog("TransactionID", transaction_id);
                logFile.generateKeyValueLog("OrderTypeID", oty_id);
                logFile.generateKeyValueLog("DspID", dsp_id);
                logFile.generateKeyValueLog("DeliveryType", deliveryTypeName);
                logFile.generateKeyValueLog("Remark", Comment);
//
                logFile.generateKeyValueLog("Subtotal", sSubTotalVal.trim());
                logFile.generateKeyValueLog("Vat", sVatVal.trim());
                logFile.generateKeyValueLog("Total", sTotalVal.trim());
                logFile.generateKeyValueLog("ReceivedAmount", amount);
                logFile.generateKeyValueLog("GeoCode", geoData.getLatLong());
                logFile.generateKeyValueLog("GeoName", geoData.getAddress());
                logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
                logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
                logFile.generateKeyValueLog("Status", "success");

                String head = "\n\t" + "ItemId" + "\t" + "FinalCaseQty" + "\t" + "FinalPieceQty" + "\t" + "AdjCaseQty" + "\t" + "AdjPieceQty" +
                        "\t" + "CasePrice" + "\t" + "PiecePrice";
                logFile.generateValueLog(head);
                for (int i = 0; i < deliveryDetailList.size(); i++) {
                    String value = deliveryDetailList.get(i).getItem_id() + "\t    " +
                            deliveryDetailList.get(i).getFinal_qty() + "\t     " + deliveryDetailList.get(i).getFinal_qty_Piece() +
                            "\t     " + deliveryDetailList.get(i).getAdj_qty() + "\t     " + deliveryDetailList.get(i).getAdj_qty_Piece()
                            + "\t    " + deliveryDetailList.get(i).getCaseprice() + "\t    " + deliveryDetailList.get(i).getPieceprice();
                    logFile.generateValueLog(value);
                }
            }
            cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
//
            new CustomAlertDialog.Builder()
                    .with(this)
                    .setTitle("")
                    .setDescription(getString(R.string.Do_you_want_to_share))
                    .setPositiveButtonText(getString(R.string.yes))
                    .setNegativeButtonText(getString(R.string.no))
                    .setTag("share")
                    .setSupplementValues(new String[]{String.valueOf(pkey), customer_id})
                    .setListener(this)
                    .isCancelable(false)
                    .show();

        }
        }
        catch (Exception e) {
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
        }


    }

    //
    public ArrayList<DeliveryDetailNewDataModel> filter(String searchKey) {
        ArrayList<DeliveryDetailNewDataModel> list = new ArrayList<>();
        for (int i = 0; i < deliveryDetailList.size(); i++) {
            DeliveryDetailNewDataModel model = deliveryDetailList.get(i);
            if (model.getItm_name().toLowerCase().contains(searchKey) || model.getItemCode().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }

    public void priceCalculation() {
        if (isPage.equals("dispatch")) {
            //if (deliveryType.equals("NR")) {
            double subTotal = 0.00;
            double vatPercent = 0.00;
            for (int i = 0; i < deliveryDetailList.size(); i++) {
                double lineTotal = (Integer.parseInt(deliveryDetailList.get(i).getFinal_qty()) *
                        Float.parseFloat(deliveryDetailList.get(i).getCaseprice()) + Integer.parseInt(deliveryDetailList.get(i).getFinal_qty_Piece()) *
                        Float.parseFloat(deliveryDetailList.get(i).getPieceprice()));
                subTotal = subTotal + lineTotal;
                // if (deliveryDetailList.get(i).getIsVatEnabled().equals("Y")) {
                double vat = (Double.parseDouble(deliveryDetailList.get(i).getVatPercent()) / 100) * lineTotal;
                vatPercent = vatPercent + vat;
                // }

            }
            tvSubTotalVal.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal) + " ");
            tvVatVal.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vatPercent) + " ");
            tvTotalVal.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal + vatPercent) + " ");

            sSubTotalVal = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (subTotal)) + " ");
            sVatVal = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vatPercent) + " ");
            sTotalVal = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal + vatPercent) + " ");

            //  tvCurrency.setText(StartEndDayProcessSharedPref.getCurrency());
        } else {
//            tvSubTotalVal.setText(sub_total + " ");
//            tvVatVal.setText(vat + " ");
//            tvTotalVal.setText(total + " ");

            tvSubTotalVal.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", sub_total) + " ");
            tvVatVal.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vat) + " ");
            tvTotalVal.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", total) + " ");

            sSubTotalVal = sub_total;
            sVatVal = vat;
            sTotalVal = total;


        }

    }


    public void priceCalculationNew() {
        try {
        if (isPage.equals("dispatch") || isPage.equals("dispatchEdit") || isPage.equals("TCApproval") || isPage.equals("Approval") || isPage.equals("Pending") || isPage.equals("batch")) {
            //if (deliveryType.equals("NR")) {
            double subTotal = 0.00;
            double vatPercent = 0.00;
            double lineTotal;
            double discamt = 0.00;
            double discperc = 0.00;
            for (int i = 0; i < deliveryDetailList.size(); i++) {
                //if (deliveryDetailList.get(i).getEnableDeliveryHold().equals("N")) {
//                    if (deliveryDetailList.get(i).getWeighing_item().equals("Y")) {
//                        lineTotal = (Double.parseDouble(deliveryDetailList.get(i).getFinHQty()) *
//                                Double.parseDouble(deliveryDetailList.get(i).getFinHUomPrice()) + Double.parseDouble(deliveryDetailList.get(i).getFinLQty()) *
//                                Double.parseDouble(deliveryDetailList.get(i).getFinLUomPrice()));
//                        discamt = lineTotal * Double.parseDouble(deliveryDetailList.get(i).getDisc_percentage()) / 100.00;
//                    } else {
                lineTotal = (Double.parseDouble(deliveryDetailList.get(i).getFinHQty()) *
                        Double.parseDouble(deliveryDetailList.get(i).getFinHUomPrice()) + Double.parseDouble(deliveryDetailList.get(i).getFinLQty()) *
                        Double.parseDouble(deliveryDetailList.get(i).getFinLUomPrice()));
                discamt = lineTotal * Double.parseDouble(deliveryDetailList.get(i).getDisc_percentage()) / 100.00;
//                    }
                subTotal = subTotal + lineTotal - discamt;
                //if (deliveryDetailList.get(i).getIsVatEnabled().equals("Y")) {
                double vat = (Double.parseDouble(deliveryDetailList.get(i).getVatPercent()) / 100) * (lineTotal - discamt);
                vatPercent = vatPercent + vat;
                //}
                //}

            }
            tvSubTotalVal.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal) + " ");
            tvVatVal.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vatPercent) + " ");
            tvTotalVal.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal + vatPercent) + " ");

            sSubTotalVal = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal) + " ");
            sVatVal = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vatPercent) + " ");
            sTotalVal = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal + vatPercent) + " ");


            //tvCurrency.setText(StartEndDayProcessSharedPref.getCurrency());

        } else {
            tvSubTotalVal.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(sub_total)) + " ");
            tvVatVal.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(vat)) + " ");
            tvTotalVal.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(total)) + " ");

            sSubTotalVal = sub_total;
            sVatVal = vat;
            sTotalVal = total;
        }
        }
        catch (Exception e) {
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
        }

    }


    public String isDataChangedModel() {
        String flag = "N";

        for (int i = 0; i < deliveryDetailList.size(); i++) {
            if (!deliveryDetailList.get(i).getAdjHQty().equals("0") || !deliveryDetailList.get(i).getAdjLQty().equals("0")) {
//                deliveryDetailList.get(i).setIs_partially_delivered("Y");
                flag = "Y";
            }
        }
        return flag;

    }

    public String deliveryStatusCheck() {
        String flag = "FD";

        for (int i = 0; i < deliveryDetailList.size(); i++) {
            if (!deliveryDetailList.get(i).getAdjHQty().equals("0") || !deliveryDetailList.get(i).getAdjLQty().equals("0")) {
//                deliveryDetailList.get(i).setIs_partially_delivered("Y");
                flag = "PD";
            }
        }
        return flag;

    }

    // TODO:: Location Functions Starts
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

        androidx.appcompat.app.AlertDialog.Builder builder = new androidx.appcompat.app.AlertDialog.Builder(this);
        builder.setMessage("We need the " + permissionName.toUpperCase() + " permission. Please permit the permission through "
                + "Settings screen.\n\nSelect Permissions -> Enable permission");
        builder.setCancelable(false);
        builder.setPositiveButton(getString(R.string.Permit_Manually), new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                dialog.dismiss();
                Intent intent = new Intent();
                intent.setAction(android.provider.Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
                Uri uri = Uri.fromParts("package", getPackageName(), null);
                intent.setData(uri);
                startActivity(intent);
            }
        });
        builder.setNegativeButton(getResources().getString(R.string.cancel), null);
        builder.show();
    }

    // TODO:: Calling this Function will update the location to db
    private void setLocationListener() {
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
                    data.setLatitude("" + location.getLatitude());
                    data.setLongitude("" + location.getLongitude());
                    data.setGeoCode("" + location.getLatitude() + "," + location.getLongitude());
                    if (LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId()).getLatitude() == null) {
                        LocationTableAdapter.insertGeoCode(data);
                    } else {
                        LocationTableAdapter.updateGeoCode(data);
                    }
                    fetchAddress(lat, longi);
                }
            }
        });
    }

    private void fetchAddress(double latitude, double longitude) {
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
            LocationTableAdapter.updateGeoLocation(data);
        } catch (Exception e) {
            e.printStackTrace();

        }
    }

    private void checkGPSService() {
        GoogleApiClient googleApiClient = new GoogleApiClient.Builder(DeliveryDetailActivity.this)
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
                        setLocationListener();
                        break;
                    case LocationSettingsStatusCodes.RESOLUTION_REQUIRED:

                        // Location settings are not satisfied. But could be fixed by showing the user
                        // a dialog.
                        try {
                            // Show the dialog by calling startResolutionForResult(),
                            // and check the result in onActivityResult().
                            status.startResolutionForResult(
                                    DeliveryDetailActivity.this, 1000);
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
        Loggable.d("Location Service", "onConnected");
    }

    @Override
    public void onConnectionSuspended(int i) {
        Loggable.d("Location Service", "onConnectionSuspended i :" + i);
    }

    @Override
    public void onConnectionFailed(@NonNull ConnectionResult connectionResult) {
        Loggable.d("Location Service", "onConnectionFailed connectionResult :" + connectionResult.getErrorMessage());
    }

    @Override
    public void OpenPopup(int pos, int index) {
//        try {
//
//            FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
//            Fragment prev = getSupportFragmentManager().findFragmentByTag("delivery");
//            if (prev != null) {
//                ft.remove(prev);
//            }
//            ft.addToBackStack(null);
//            dialogFragment = new DeliveryDetailFragment();
//            Bundle bundle = new Bundle();
//            bundle.putString("prd_ID", deliveryDetailList.get(index).getItem_id());
//            bundle.putString("prd_Name", deliveryDetailList.get(index).getItm_name());
//            bundle.putString("prd_Code", deliveryDetailList.get(index).getItemCode());
//            bundle.putString("LiHQty", deliveryDetailList.get(index).getLiHQty());
//            bundle.putString("LiLQty", deliveryDetailList.get(index).getLiLQty());
//            bundle.putString("LiHUomName", deliveryDetailList.get(index).getLiHUomName());
//            bundle.putString("LiLUomName", deliveryDetailList.get(index).getLiLUomName());
//            bundle.putString("LiHUom", deliveryDetailList.get(index).getLiHUom());
//            bundle.putString("LiLUom", deliveryDetailList.get(index).getLiLUom());
//            bundle.putString("LiHUomUpc", deliveryDetailList.get(index).getLiHUomUpc());
//            bundle.putString("LiLUomUpc", deliveryDetailList.get(index).getLiLUomUpc());
//
//
//            bundle.putString("FinHQty", deliveryDetailList.get(index).getAdjHQty());
//            bundle.putString("FinLQty", deliveryDetailList.get(index).getAdjLQty());
//            bundle.putString("FinHUomName", deliveryDetailList.get(index).getAdjHUomName());
//            bundle.putString("FinLUomName", deliveryDetailList.get(index).getAdjLUomName());
//            bundle.putString("FinHUom", deliveryDetailList.get(index).getAdjHUom());
//            bundle.putString("FinLUom", deliveryDetailList.get(index).getAdjLUom());
//            bundle.putString("FinHUomUpc", deliveryDetailList.get(index).getFinHUomUpc());
//            bundle.putString("FinLUomUpc", deliveryDetailList.get(index).getAdjHUomUpc());
//
//            bundle.putString("AdjHQty", deliveryDetailList.get(index).getFinHQty());
//            bundle.putString("AdjLQty", deliveryDetailList.get(index).getFinLQty());
//            bundle.putString("AdjHUomName", deliveryDetailList.get(index).getFinHUomName());
//            bundle.putString("AdjLUomName", deliveryDetailList.get(index).getFinLUomName());
//            bundle.putString("AdjHUom", deliveryDetailList.get(index).getFinHUom());
//            bundle.putString("AdjLUom", deliveryDetailList.get(index).getFinLUom());
//            bundle.putString("AdjHUomUpc", deliveryDetailList.get(index).getFinHUomUpc());
//            bundle.putString("AdjLUomUpc", deliveryDetailList.get(index).getFinLUomUpc());
//
//
////
//            bundle.putString("WeighingItem", deliveryDetailList.get(index).getWeighing_item());
//
//
//            bundle.putString("reasonId", deliveryDetailList.get(index).getReasonId());
//
//            bundle.putString("index", String.valueOf(index));
//            bundle.putString("pos", String.valueOf(pos));
//            dialogFragment.setArguments(bundle);
//            dialogFragment.show(getSupportFragmentManager(), "delivery");
//        }
//        catch (Exception e) {
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
//        }

    }

    @Override
    public void OpenBatchDetail(int pos, int index) {
//        try{
        // String isDetailFlag="N";
//            if(deliveryDetailList.get(index).getTrans_type().equals("SL")){
//                if(!isTDItemExist(deliveryDetailList.get(index).getItem_id(),deliveryDetailList.get(index).getLineNumber())){
//                    isDetailFlag="N";
//
//                    showAlertDialog("Alert", getString(R.string.td_item_not_adjusted), "OK", "", "");
//                }
//                else {
//                    isDetailFlag = "Y";
//                }
//            }
//            else {
//                isDetailFlag = "Y";
//            }
//            if(isDetailFlag.equals("Y")) {
        if (isPage.equals("dispatchEdit")) {
            if (ApprovalStatusTableAdapter.getApprovalStatusCount(deliveryDetailList.get(index).getDsp_ID()).equals("0")) {
                if (isPage.equals("Approval")) {
                    if (deliveryDetailList.get(index).getApprovalStatus().equals("R")) {
                        if (deliveryDetailList.get(index).getSpec().equals("Y")) {
                            Intent intent = new Intent(this, DeliveryEditActivity.class);
                            intent.putExtra("ItemId", deliveryDetailList.get(index).getItem_id());
                            intent.putExtra("ItemCode", deliveryDetailList.get(index).getItemCode());
                            intent.putExtra("ItemName", deliveryDetailList.get(index).getItm_name());
                            intent.putExtra("ItemDesc", deliveryDetailList.get(index).getItemDesc());
                            intent.putExtra("Type", deliveryDetailList.get(index).getSpec());
                            intent.putExtra("Index", String.valueOf(index));
                            intent.putExtra("dspId", deliveryDetailList.get(index).getDsp_ID());
                            intent.putExtra("weighingItem", deliveryDetailList.get(index).getWeighing_item());
                            intent.putExtra("sysHuomName", deliveryDetailList.get(index).getLiHUomName());
                            intent.putExtra("sysHuomId", deliveryDetailList.get(index).getLiHUom());
                            intent.putExtra("sysHQty", deliveryDetailList.get(index).getLiHQty());
                            intent.putExtra("sysLuom", deliveryDetailList.get(index).getLiLUomName());
                            intent.putExtra("sysLQty", deliveryDetailList.get(index).getLiLQty());
                            intent.putExtra("isPage", isPage);
                            intent.putExtra("ApprovalStatus", deliveryDetailList.get(index).getApprovalStatus());
                            intent.putExtra("lineNumber", deliveryDetailList.get(index).getLineNumber());
                            intent.putExtra("reasonId", deliveryDetailList.get(index).getReasonId());
                            intent.putExtra("sysLuomId", deliveryDetailList.get(index).getLiLUom());
                            intent.putExtra("transType", deliveryDetailList.get(index).getTrans_type());
                            intent.putExtra("higherPrice", deliveryDetailList.get(index).getCaseprice());
                            intent.putExtra("lowerPrice", deliveryDetailList.get(index).getPieceprice());

                            //intent.putExtra("status",model.getStatus());
                            ((DeliveryDetailActivity) this).startActivityForResult(intent, 1);
                        } else if (deliveryDetailList.get(index).getSpec().equals("N")) {
                            //if (model.getEnableDeliveryHold().equals("N")) {
                            openSerialData(pos, index);
                            //}
                        } else {
                            Intent intent = new Intent(this, SerialDispatchActivity.class);
                            intent.putExtra("ItemCode", deliveryDetailList.get(index).getItemCode());
                            intent.putExtra("ItemName", deliveryDetailList.get(index).getItm_name());
                            intent.putExtra("itemId", deliveryDetailList.get(index).getItem_id());
                            intent.putExtra("sysHigherQty", deliveryDetailList.get(index).getLiHQty());
                            intent.putExtra("sysLowerQty", deliveryDetailList.get(index).getLiLQty());
                            intent.putExtra("sysLowerUom", deliveryDetailList.get(index).getLiLUom());
                            intent.putExtra("sysLowerUomName", deliveryDetailList.get(index).getLiLUomName());
                            intent.putExtra("sysHigherUom", deliveryDetailList.get(index).getLiHUom());
                            intent.putExtra("sysHigherUomName", deliveryDetailList.get(index).getLiHUomName());
                            intent.putExtra("Index", String.valueOf(deliveryDetailList.get(index).getIndex()));
                            intent.putExtra("dspId", deliveryDetailList.get(index).getDsp_ID());
                            intent.putExtra("isPage", isPage);
                            intent.putExtra("ApprovalStatus", deliveryDetailList.get(index).getApprovalStatus());
                            intent.putExtra("lineNumber", deliveryDetailList.get(index).getLineNumber());
                            intent.putExtra("reasonId", deliveryDetailList.get(index).getReasonId());
                            intent.putExtra("transType", deliveryDetailList.get(index).getTrans_type());
                            intent.putExtra("higherPrice", deliveryDetailList.get(index).getCaseprice());
                            intent.putExtra("lowerPrice", deliveryDetailList.get(index).getPieceprice());


                            ((DeliveryDetailActivity) this).startActivityForResult(intent, 1);

                        }
                    }

                } else if (PartialDeliveryApprovalHeaderTableAdapter.IsItemExistsInDbDelivery(deliveryDetailList.get(index).getDsp_ID()) > 0) {

                } else {
                    if (deliveryDetailList.get(index).getSpec().equals("Y")) {
                        Intent intent = new Intent(this, DeliveryEditActivity.class);
                        intent.putExtra("ItemId", deliveryDetailList.get(index).getItem_id());
                        intent.putExtra("ItemCode", deliveryDetailList.get(index).getItemCode());
                        intent.putExtra("ItemName", deliveryDetailList.get(index).getItm_name());
                        intent.putExtra("ItemDesc", deliveryDetailList.get(index).getItemDesc());
                        intent.putExtra("Type", deliveryDetailList.get(index).getSpec());
                        intent.putExtra("Index", String.valueOf(index));
                        intent.putExtra("dspId", deliveryDetailList.get(index).getDsp_ID());
                        intent.putExtra("weighingItem", deliveryDetailList.get(index).getWeighing_item());
                        intent.putExtra("sysHuomName", deliveryDetailList.get(index).getLiHUomName());
                        intent.putExtra("sysHuomId", deliveryDetailList.get(index).getLiHUom());
                        intent.putExtra("sysHQty", deliveryDetailList.get(index).getLiHQty());
                        intent.putExtra("sysLuom", deliveryDetailList.get(index).getLiLUomName());
                        intent.putExtra("sysLQty", deliveryDetailList.get(index).getLiLQty());
                        intent.putExtra("isPage", isPage);
                        intent.putExtra("ApprovalStatus", deliveryDetailList.get(index).getApprovalStatus());
                        intent.putExtra("lineNumber", deliveryDetailList.get(index).getLineNumber());
                        intent.putExtra("reasonId", deliveryDetailList.get(index).getReasonId());
                        intent.putExtra("sysLuomId", deliveryDetailList.get(index).getLiLUom());
                        intent.putExtra("transType", deliveryDetailList.get(index).getTrans_type());
                        intent.putExtra("higherPrice", deliveryDetailList.get(index).getCaseprice());
                        intent.putExtra("lowerPrice", deliveryDetailList.get(index).getPieceprice());

                        //intent.putExtra("status",model.getStatus());
                        ((DeliveryDetailActivity) this).startActivityForResult(intent, 1);
                    } else if (deliveryDetailList.get(index).getSpec().equals("N")) {
                        //if (model.getEnableDeliveryHold().equals("N")) {
                        openSerialData(pos, index);
                        //}
                    } else {
                        Intent intent = new Intent(this, SerialDispatchActivity.class);
                        intent.putExtra("ItemCode", deliveryDetailList.get(index).getItemCode());
                        intent.putExtra("ItemName", deliveryDetailList.get(index).getItm_name());
                        intent.putExtra("itemId", deliveryDetailList.get(index).getItem_id());
                        intent.putExtra("sysHigherQty", deliveryDetailList.get(index).getLiHQty());
                        intent.putExtra("sysLowerQty", deliveryDetailList.get(index).getLiLQty());
                        intent.putExtra("sysLowerUom", deliveryDetailList.get(index).getLiLUom());
                        intent.putExtra("sysLowerUomName", deliveryDetailList.get(index).getLiLUomName());
                        intent.putExtra("sysHigherUom", deliveryDetailList.get(index).getLiHUom());
                        intent.putExtra("sysHigherUomName", deliveryDetailList.get(index).getLiHUomName());
                        intent.putExtra("Index", String.valueOf(index));
                        intent.putExtra("dspId", deliveryDetailList.get(index).getDsp_ID());
                        intent.putExtra("isPage", isPage);
                        intent.putExtra("ApprovalStatus", deliveryDetailList.get(index).getApprovalStatus());
                        intent.putExtra("lineNumber", deliveryDetailList.get(index).getLineNumber());
                        intent.putExtra("reasonId", deliveryDetailList.get(index).getReasonId());
                        intent.putExtra("transType", deliveryDetailList.get(index).getTrans_type());
                        intent.putExtra("higherPrice", deliveryDetailList.get(index).getCaseprice());
                        intent.putExtra("lowerPrice", deliveryDetailList.get(index).getPieceprice());

                        ((DeliveryDetailActivity) this).startActivityForResult(intent, 1);

                    }
                }
            }
        } else {
            if (isPage.equals("Approval")) {
                if (deliveryDetailList.get(index).getApprovalStatus().equals("R")) {
                    if (deliveryDetailList.get(index).getSpec().equals("Y")) {
                        Intent intent = new Intent(this, DeliveryEditActivity.class);
                        intent.putExtra("ItemId", deliveryDetailList.get(index).getItem_id());
                        intent.putExtra("ItemCode", deliveryDetailList.get(index).getItemCode());
                        intent.putExtra("ItemName", deliveryDetailList.get(index).getItm_name());
                        intent.putExtra("ItemDesc", deliveryDetailList.get(index).getItemDesc());
                        intent.putExtra("Type", deliveryDetailList.get(index).getSpec());
                        intent.putExtra("Index", String.valueOf(index));
                        intent.putExtra("dspId", deliveryDetailList.get(index).getDsp_ID());
                        intent.putExtra("weighingItem", deliveryDetailList.get(index).getWeighing_item());
                        intent.putExtra("sysHuomName", deliveryDetailList.get(index).getLiHUomName());
                        intent.putExtra("sysHuomId", deliveryDetailList.get(index).getLiHUom());
                        intent.putExtra("sysHQty", deliveryDetailList.get(index).getLiHQty());
                        intent.putExtra("sysLuom", deliveryDetailList.get(index).getLiLUomName());
                        intent.putExtra("sysLQty", deliveryDetailList.get(index).getLiLQty());
                        intent.putExtra("isPage", isPage);
                        intent.putExtra("ApprovalStatus", deliveryDetailList.get(index).getApprovalStatus());
                        intent.putExtra("lineNumber", deliveryDetailList.get(index).getLineNumber());
                        intent.putExtra("reasonId", deliveryDetailList.get(index).getReasonId());
                        intent.putExtra("sysLuomId", deliveryDetailList.get(index).getLiLUom());
                        intent.putExtra("transType", deliveryDetailList.get(index).getTrans_type());
                        intent.putExtra("higherPrice", deliveryDetailList.get(index).getCaseprice());
                        intent.putExtra("lowerPrice", deliveryDetailList.get(index).getPieceprice());

                        //intent.putExtra("status",model.getStatus());
                        ((DeliveryDetailActivity) this).startActivityForResult(intent, 1);
                    } else if (deliveryDetailList.get(index).getSpec().equals("N")) {
                        //if (model.getEnableDeliveryHold().equals("N")) {
                        openSerialData(pos, index);
                        //}
                    } else {
                        Intent intent = new Intent(this, SerialDispatchActivity.class);
                        intent.putExtra("ItemCode", deliveryDetailList.get(index).getItemCode());
                        intent.putExtra("ItemName", deliveryDetailList.get(index).getItm_name());
                        intent.putExtra("itemId", deliveryDetailList.get(index).getItem_id());
                        intent.putExtra("sysHigherQty", deliveryDetailList.get(index).getLiHQty());
                        intent.putExtra("sysLowerQty", deliveryDetailList.get(index).getLiLQty());
                        intent.putExtra("sysLowerUom", deliveryDetailList.get(index).getLiLUom());
                        intent.putExtra("sysLowerUomName", deliveryDetailList.get(index).getLiLUomName());
                        intent.putExtra("sysLowerUomName", deliveryDetailList.get(index).getLiLUomName());
                        intent.putExtra("sysHigherUom", deliveryDetailList.get(index).getLiHUom());
                        intent.putExtra("sysHigherUomName", deliveryDetailList.get(index).getLiHUomName());
                        intent.putExtra("Index", String.valueOf(index));
                        intent.putExtra("dspId", deliveryDetailList.get(index).getDsp_ID());
                        intent.putExtra("isPage", isPage);
                        intent.putExtra("ApprovalStatus", deliveryDetailList.get(index).getApprovalStatus());
                        intent.putExtra("lineNumber", deliveryDetailList.get(index).getLineNumber());
                        intent.putExtra("reasonId", deliveryDetailList.get(index).getReasonId());
                        intent.putExtra("transType", deliveryDetailList.get(index).getTrans_type());
                        intent.putExtra("higherPrice", deliveryDetailList.get(index).getCaseprice());
                        intent.putExtra("lowerPrice", deliveryDetailList.get(index).getPieceprice());

                        ((DeliveryDetailActivity) this).startActivityForResult(intent, 1);

                    }
                }

            } else if (PartialDeliveryApprovalHeaderTableAdapter.IsItemExistsInDbDelivery(deliveryDetailList.get(index).getDsp_ID()) > 0) {

            } else {
                if (deliveryDetailList.get(index).getSpec().equals("Y")) {
                    Intent intent = new Intent(this, DeliveryEditActivity.class);
                    intent.putExtra("ItemId", deliveryDetailList.get(index).getItem_id());
                    intent.putExtra("ItemCode", deliveryDetailList.get(index).getItemCode());
                    intent.putExtra("ItemName", deliveryDetailList.get(index).getItm_name());
                    intent.putExtra("ItemDesc", deliveryDetailList.get(index).getItemDesc());
                    intent.putExtra("Type", deliveryDetailList.get(index).getSpec());
                    intent.putExtra("Index", String.valueOf(index));
                    intent.putExtra("dspId", deliveryDetailList.get(index).getDsp_ID());
                    intent.putExtra("weighingItem", deliveryDetailList.get(index).getWeighing_item());
                    intent.putExtra("sysHuomName", deliveryDetailList.get(index).getLiHUomName());
                    intent.putExtra("sysHuomId", deliveryDetailList.get(index).getLiHUom());
                    intent.putExtra("sysHQty", deliveryDetailList.get(index).getLiHQty());
                    intent.putExtra("sysLuom", deliveryDetailList.get(index).getLiLUomName());
                    intent.putExtra("sysLuomId", deliveryDetailList.get(index).getLiLUom());
                    intent.putExtra("sysLQty", deliveryDetailList.get(index).getLiLQty());
                    intent.putExtra("isPage", isPage);
                    intent.putExtra("ApprovalStatus", deliveryDetailList.get(index).getApprovalStatus());
                    intent.putExtra("lineNumber", deliveryDetailList.get(index).getLineNumber());
                    intent.putExtra("reasonId", deliveryDetailList.get(index).getReasonId());
                    intent.putExtra("sysLuomId", deliveryDetailList.get(index).getLiLUom());
                    intent.putExtra("transType", deliveryDetailList.get(index).getTrans_type());
                    intent.putExtra("higherPrice", deliveryDetailList.get(index).getCaseprice());
                    intent.putExtra("lowerPrice", deliveryDetailList.get(index).getPieceprice());

                    //intent.putExtra("status",model.getStatus());
                    ((DeliveryDetailActivity) this).startActivityForResult(intent, 1);
                } else if (deliveryDetailList.get(index).getSpec().equals("N")) {
                    //if (model.getEnableDeliveryHold().equals("N")) {
                    openSerialData(pos, index);
                    // listenernew.OpenPopup(position, model.getIndex());
                    //}
                } else {
                    Intent intent = new Intent(this, SerialDispatchActivity.class);
                    intent.putExtra("ItemCode", deliveryDetailList.get(index).getItemCode());
                    intent.putExtra("ItemName", deliveryDetailList.get(index).getItm_name());
                    intent.putExtra("itemId", deliveryDetailList.get(index).getItem_id());
                    intent.putExtra("sysHigherQty", deliveryDetailList.get(index).getLiHQty());
                    intent.putExtra("sysLowerQty", deliveryDetailList.get(index).getLiLQty());
                    intent.putExtra("sysLowerUom", deliveryDetailList.get(index).getLiLUom());
                    intent.putExtra("sysLowerUomName", deliveryDetailList.get(index).getLiLUomName());
                    intent.putExtra("sysHigherUom", deliveryDetailList.get(index).getLiHUom());
                    intent.putExtra("sysHigherUomName", deliveryDetailList.get(index).getLiHUomName());
                    intent.putExtra("Index", String.valueOf(index));
                    intent.putExtra("dspId", deliveryDetailList.get(index).getDsp_ID());
                    intent.putExtra("isPage", isPage);
                    intent.putExtra("ApprovalStatus", deliveryDetailList.get(index).getApprovalStatus());
                    intent.putExtra("lineNumber", deliveryDetailList.get(index).getLineNumber());
                    intent.putExtra("reasonId", deliveryDetailList.get(index).getReasonId());
                    intent.putExtra("transType", deliveryDetailList.get(index).getTrans_type());
                    intent.putExtra("higherPrice", deliveryDetailList.get(index).getCaseprice());
                    intent.putExtra("lowerPrice", deliveryDetailList.get(index).getPieceprice());

                    ((DeliveryDetailActivity) this).startActivityForResult(intent, 1);

                }
            }
        }
//            }
//        }
//        catch (Exception e){
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
//        }
    }

    private void openSerialData(int pos, int index) {
//        try {

//            FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
//            Fragment prev = getSupportFragmentManager().findFragmentByTag("delivery");
//            if (prev != null) {
//                ft.remove(prev);
//            }
//            ft.addToBackStack(null);
//            dialogFragment = new DeliveryDetailFragment();
//            Bundle bundle = new Bundle();
//            bundle.putString("prd_ID", deliveryDetailList.get(index).getItem_id());
//            bundle.putString("prd_Name", deliveryDetailList.get(index).getItm_name());
//            bundle.putString("prd_Code", deliveryDetailList.get(index).getItemCode());
//            bundle.putString("LiHQty", deliveryDetailList.get(index).getLiHQty());
//            bundle.putString("LiLQty", deliveryDetailList.get(index).getLiLQty());
//            bundle.putString("LiHUomName", deliveryDetailList.get(index).getLiHUomName());
//            bundle.putString("LiLUomName", deliveryDetailList.get(index).getLiLUomName());
//            bundle.putString("LiHUom", deliveryDetailList.get(index).getLiHUom());
//            bundle.putString("LiLUom", deliveryDetailList.get(index).getLiLUom());
//            bundle.putString("LiHUomUpc", deliveryDetailList.get(index).getLiHUomUpc());
//            bundle.putString("LiLUomUpc", deliveryDetailList.get(index).getLiLUomUpc());
//
//
//            bundle.putString("FinHQty", deliveryDetailList.get(index).getAdjHQty());
//            bundle.putString("FinLQty", deliveryDetailList.get(index).getAdjLQty());
//            bundle.putString("FinHUomName", deliveryDetailList.get(index).getAdjHUomName());
//            bundle.putString("FinLUomName", deliveryDetailList.get(index).getAdjLUomName());
//            bundle.putString("FinHUom", deliveryDetailList.get(index).getAdjHUom());
//            bundle.putString("FinLUom", deliveryDetailList.get(index).getAdjLUom());
//            bundle.putString("FinHUomUpc", deliveryDetailList.get(index).getFinHUomUpc());
//            bundle.putString("FinLUomUpc", deliveryDetailList.get(index).getAdjHUomUpc());
//
//            bundle.putString("AdjHQty", deliveryDetailList.get(index).getFinHQty());
//            bundle.putString("AdjLQty", deliveryDetailList.get(index).getFinLQty());
//            bundle.putString("AdjHUomName", deliveryDetailList.get(index).getFinHUomName());
//            bundle.putString("AdjLUomName", deliveryDetailList.get(index).getFinLUomName());
//            bundle.putString("AdjHUom", deliveryDetailList.get(index).getFinHUom());
//            bundle.putString("AdjLUom", deliveryDetailList.get(index).getFinLUom());
//            bundle.putString("AdjHUomUpc", deliveryDetailList.get(index).getFinHUomUpc());
//            bundle.putString("AdjLUomUpc", deliveryDetailList.get(index).getFinLUomUpc());
//
//
////
//            bundle.putString("WeighingItem", deliveryDetailList.get(index).getWeighing_item());
//
//
//            bundle.putString("reasonId", deliveryDetailList.get(index).getReasonId());
//
//            bundle.putString("index", String.valueOf(index));
//            bundle.putString("pos", String.valueOf(pos));
//            dialogFragment.setArguments(bundle);
//            dialogFragment.show(getSupportFragmentManager(), "delivery");
        FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
        Fragment prev = getSupportFragmentManager().findFragmentByTag("delivery");
        if (prev != null) {
            ft.remove(prev);
        }
        ft.addToBackStack(null);
        dialogFragment = new DeliveryNoBatchFragment();
        Bundle bundle = new Bundle();
        bundle.putString("itemId", deliveryDetailList.get(index).getItem_id());
        bundle.putString("itemCode", deliveryDetailList.get(index).getItemCode());
        bundle.putString("itemName", deliveryDetailList.get(index).getItm_name());
        bundle.putString("sysStkHUom", deliveryDetailList.get(index).getLiHUom());
        bundle.putString("sysStkHQty", deliveryDetailList.get(index).getLiHQty());
        bundle.putString("sysStkLUom", deliveryDetailList.get(index).getLiLUom());
        bundle.putString("sysStkLQty", deliveryDetailList.get(index).getLiLQty());

        bundle.putString("s1HUom", deliveryDetailList.get(index).getAdjHUom());
        bundle.putString("s1LUom", deliveryDetailList.get(index).getAdjLUom());
        bundle.putString("s1HQty", deliveryDetailList.get(index).getAdjHQty());
        bundle.putString("s1LQty", deliveryDetailList.get(index).getAdjLQty());

        bundle.putString("s2HUom", deliveryDetailList.get(index).getFinHUom());
        bundle.putString("s2LUom", deliveryDetailList.get(index).getFinLUom());
        bundle.putString("s2HQty", deliveryDetailList.get(index).getFinHQty());
        bundle.putString("s2LQty", deliveryDetailList.get(index).getFinLQty());

        bundle.putString("index", String.valueOf(index));
        bundle.putString("weighing_item", deliveryDetailList.get(index).getWeighing_item());
        bundle.putString("pos", String.valueOf(pos));
        bundle.putString("isExcessQty", "N");
        bundle.putString("reasonId", deliveryDetailList.get(index).getReasonId());
        bundle.putString("higherPrice", deliveryDetailList.get(index).getCaseprice());
        bundle.putString("lowerPrice", deliveryDetailList.get(index).getPieceprice());
        // bundle.putString("isExcessQty", LoginSharedPref.getRotLoadOutExcess());
        dialogFragment.setArguments(bundle);
        dialogFragment.show(getSupportFragmentManager(), "delivery");
//        }
//        catch (Exception e) {
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
//        }
    }

    private boolean isTDItemExist(String itemId, String lineNumber) {
        String flag = "Y";
        for (int i = 0; i < deliveryDetailList.size(); i++) {
            if (!deliveryDetailList.get(i).getLineNumber().equals(lineNumber)) {
                if (deliveryDetailList.get(i).getItem_id().equals(itemId) && deliveryDetailList.get(i).getTrans_type().equals("TD")) {
                    if (Double.parseDouble(deliveryDetailList.get(i).getFinHQty()) == 0 && Double.parseDouble(deliveryDetailList.get(i).getFinLQty()) == 0) {
                        flag = "Y";
                    } else {
                        flag = "N";
                        break;
                    }
                } else {
                    flag = "Y";
                }
            } else {
                flag = "Y";
            }
        }
        if (flag.equals("Y")) {
            return true;
        } else {
            return false;
        }
    }


    @Override
    public void confirm(String prd_ID, String adjHUom, String adjLUom, String adjHQty, String adjLQty, String LoadInHUom, String LoadInLUom, String LoadInHUomName, String LoadInLUomName, String LoadInHQty, String LoadInLQty, int pos, int index, String reasonId, String hPrice, String lPrice) {

        confirmDetailData(prd_ID, adjHUom, adjLUom, adjHQty, adjLQty, LoadInHUom, LoadInLUom, LoadInHUomName, LoadInLUomName, LoadInHQty, LoadInLQty, pos, index, reasonId, hPrice, lPrice);
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1) {
            if (resultCode == RESULT_OK) {

                String Huom, HuomVal, Luom, LuomVal, AdjHuom, AdjHuomVal, AdjLuom, AdjLuomVal, prdId, delHUomName, delLUomName;
                String Index, hPrice, lPrice;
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
                hPrice = data.getStringExtra("higherPrice");
                lPrice = data.getStringExtra("lowerPrice");
                isBatch = "Y";
                confirmDetailData(prdId, AdjHuom, AdjLuom, AdjHuomVal, AdjLuomVal, Huom, Luom, delHUomName, delLUomName, HuomVal, LuomVal, Integer.parseInt(Index), Integer.parseInt(Index), reasonId, hPrice, lPrice);

                //   confirmData(adjh, String adjLUom, String adjHQty, String adjLQty, String LoadInHUom, String LoadInLUom, String LoadInHQty, String LoadInLQty, int pos, int index) {
                //  confirmData(Huom,Luom,HuomVal,LuomVal,AdjHuom,AdjLuom,AdjHuomVal,AdjLuomVal,Integer.parseInt(Index),Integer.parseInt(Index));
            }
        } else if (requestCode == 2) {
            if (resultCode == RESULT_OK) {
                isPrice = data.getStringExtra("isPrice");
            }
        }
    }

    private void confirmDetailData(String prd_ID, String adjHUom, String adjLUom, String adjHQty, String adjLQty,
                                   String LoadInHUom, String LoadInLUom, String LoadInHUomName, String LoadInLUomName,
                                   String LoadInHQty, String LoadInLQty, int pos, int index, String reasonId, String hPrice, String lPrice) {
//        try{
//        int adjHigherQty=0,adjLowerQty=0;
//        adjHigherQty = Math.abs(Integer.parseInt(deliveryDetailList.get(index).getLiHQty())- Integer.parseInt(LoadInHQty));
//        adjLowerQty = Math.abs(Integer.parseInt(deliveryDetailList.get(index).getLiLQty())- Integer.parseInt(LoadInLQty));
        //   deliveryDetailList.get(index).setAdjHUom(adjHUom);
        deliveryDetailList.get(index).setAdjHUom(adjHUom);
        deliveryDetailList.get(index).setAdjHUomName(RouteItemsSelUOMTableAdapter.getUomName(prd_ID, adjHUom));
        deliveryDetailList.get(index).setAdjLUomName(RouteItemsSelUOMTableAdapter.getUomName(prd_ID, adjLUom));
        deliveryDetailList.get(index).setAdjLUom(adjLUom);
        //deliveryDetailList.get(index).setAdjHQty(adjHQty);
        deliveryDetailList.get(index).setAdjHQty(String.valueOf(adjHQty));
        //  deliveryDetailList.get(index).setAdjLQty(adjLQty);
        deliveryDetailList.get(index).setAdjLQty(String.valueOf(adjLQty));
        deliveryDetailList.get(index).setFinHUom(LoadInHUom);
        deliveryDetailList.get(index).setFinLUom(LoadInLUom);
        deliveryDetailList.get(index).setFinHUomPrice(hPrice);
        deliveryDetailList.get(index).setFinLUomPrice(lPrice);
        deliveryDetailList.get(index).setFinHQty(String.valueOf(LoadInHQty));
        deliveryDetailList.get(index).setFinLQty(String.valueOf(LoadInLQty));
//

        deliveryDetailList.get(index).setFinHUomName(LoadInHUomName + " ");
        deliveryDetailList.get(index).setFinLUomName(LoadInLUomName + " ");
        deliveryDetailList.get(index).setReasonId(reasonId);


//

        delivery_itemsAdapter.notifyDataSetChanged();
        if (!isPage.equals("Approval")) {
            if (invoice_status.equals("pre_invoice")) {
                btnProceed.setText(getResources().getString(R.string.proceed));
            } else {
                for (int i = 0; i < deliveryDetailList.size(); i++) {
                    if (Double.parseDouble(deliveryDetailList.get(i).getAdjHQty()) > 0 || Double.parseDouble(deliveryDetailList.get(i).getAdjLQty()) > 0) {
                        btnProceed.setText(getString(R.string.send_approval));
                        break;
                    } else {
                        btnProceed.setText(getResources().getString(R.string.proceed));
                    }
                }
            }
        }
        priceCalculationNew();
//        }
//        catch (Exception e){
////            Log.d("Error Message", String.valueOf(e));
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
//
//        }

    }

    @Override
    public void saveTempData() {
        //try
        {
        checkLocationPermission();
        setLocationListener();
        LocationDBModel geoData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());
        SalesHeaderDataModel model = new SalesHeaderDataModel();
        model.setTransactionID(transaction_id);
        model.setCusId(customer_id);
        model.setDspId(dsp_id);
        //model.setOty_id(oty_id);
        //model.setRemark(Comment);
        // model.setSubTotal(Double.parseDouble(tvSubTotalVal.getText().toString().trim()));
        model.setSubTotal(Double.parseDouble(sSubTotalVal.trim()));
        //model.setVat(Double.parseDouble(tvVatVal.getText().toString().trim()));
        model.setVat(Double.parseDouble(sVatVal.trim()));
        //model.setTotalInvoiceAmt(Double.parseDouble(tvTotalVal.getText().toString().trim()));
        model.setTotalInvoiceAmt(Double.parseDouble(sTotalVal.trim()));
//        model.setReceive_amount(tvTotalVal.getText().toString().trim());
        //model.setReceive_amount(amount);
        model.setIsPartiallyDelivered(isDataChangedModel());
        model.setDeliveryStatus(deliveryStatusCheck());
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        //img.compress(Bitmap.CompressFormat.JPEG, 90, stream);
        //byte[] byteArray = stream.toByteArray();
        //img.recycle();
        //model.setSignature(byteArray);
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            model.setMode(Variables.ONLINE);
        } else {
            model.setMode(Variables.OFFLINE);
        }
        model.setGeoCode(geoData.getLatLong());
        model.setGeoName(geoData.getAddress());
        model.setDeliveyType(deliveryTypeName);
        model.setDsp_DeliveryType(deliveryType);
        model.setDelverynumber(deliveryNumber);
        model.setDeliveryNumberLoadIn(deliveryNumberLoadIn);
        model.setDlnId(dlnId);
        model.setType(type);
        model.setPayment_type(payment_type);
        model.setDsp_ord_id(dspOrdId);
        model.setSalId(salId);
        model.setDelNoteInvoiceType(deliveryNoteInvType);
        model.setDocumentTypeChangeApprovalID(documentTypeChangeApprovalID);
        model.setPaymentTermsChangeApprovalID(paymentTermsChangeApprovalID);
        model.setPdApprovalID(pdApprovalID);

        long pkey = SalesTransactionDeliveryHeaderTableAdapter.insertNewSalesHeader(model);
            long headerkey = 0;
            headerkey = SalesTransactionDeliveryHeaderTableAdapter.GetSalesHeaderID(transaction_id);
            headerkey1 = headerkey;
            header = (int) SalesTransactionDeliveryHeaderTableAdapter.GetSalesHeaderID(transaction_id);

        String invseq = RouteTableAdapter.GetNextInvSequence();
        String invoiceNumber = "INV_" + LoginSharedPref.getRouteCode() + "_" + invseq;
        SalesTransactionDeliveryHeaderTableAdapter.updateDeliveryOrderID(pkey, invoiceNumber);
        String pdPromotion ="N";
        if (pkey > 0) {

            //DeliveryHeaderTableAdapter.updateIsUpdateStatus(dsp_id, "Y");
            SalesTransactionDeliveryHeaderTableAdapter.updateIsUpdateStatus(dsp_id, "Y");
            if (isPage.equals("Approval")) {
                PartialDeliveryApprovalHeaderTableAdapter.updateDeliveryStatus(dsp_id, "AT");
            }
            SalesTransactionDeliveryDetailTableAdapter.deletetrxndetail();
            ArrayList<SalesDetailDataModel> Dmodel = new ArrayList<>();
            for (int i = 0; i < deliveryDetailList.size(); i++) {
//                            if (deliveryDetailList.get(i).getTrans_type().equals("FG")) {
//                            continue;
//                            }
                //DeliveryDetailsDataModel list = new DeliveryDetailsDataModel();
                SalesDetailDataModel list = new SalesDetailDataModel();
                list.setCld_clr_id(String.valueOf(pkey));
                list.setCld_itm_id(deliveryDetailList.get(i).getItem_id());
                list.setTransactionType(deliveryDetailList.get(i).getTrans_type());
                list.setLo_qty(deliveryDetailList.get(i).getLiHQty());
                list.setLo_pc_qty(deliveryDetailList.get(i).getLiLQty());
                list.setLiHuom(deliveryDetailList.get(i).getLiHUom());
                list.setLiLUom(deliveryDetailList.get(i).getLiLUom());
                list.setAdj_qty(deliveryDetailList.get(i).getAdjHQty());
                list.setAdj_pc_qty(deliveryDetailList.get(i).getAdjLQty());
                list.setAdjHUom(deliveryDetailList.get(i).getAdjHUom());
                list.setAdjLUom(deliveryDetailList.get(i).getAdjLUom());
                list.setCaseQty(deliveryDetailList.get(i).getFinHQty());
                list.setPieceQty(deliveryDetailList.get(i).getFinLQty());
                list.setH_uom_id(deliveryDetailList.get(i).getFinHUom());
                list.setL_uom_id(deliveryDetailList.get(i).getFinLUom());
                list.setReasonId(deliveryDetailList.get(i).getReasonId());
                //int upc = Integer.parseInt(deliveryDetailList.get(i).getItem_upc());

                Double totqty = (Double.parseDouble(deliveryDetailList.get(i).getFinHQty()) * (Double.parseDouble(deliveryDetailList.get(i).getFinHUomUpc()))) +
                        (Double.parseDouble(deliveryDetailList.get(i).getFinLQty()) * (Double.parseDouble(deliveryDetailList.get(i).getFinLUomUpc())));
                list.setOdd_TotalQty(String.valueOf(totqty));

                //list.setPrice(deliveryDetailList.get(i).getPrice());
                list.setCasePrice(deliveryDetailList.get(i).getFinHUomPrice());
                list.setPiecePrice(deliveryDetailList.get(i).getFinLUomPrice());
                //list.setReqQty(deliveryDetailList.get(i).getReqQty());
                list.setCollected(deliveryDetailList.get(i).getCollected());
                list.setUpc(deliveryDetailList.get(i).getItem_upc());
                Double linetotal = 0.0;
                Double discamt = 0.0;

                linetotal = (Double.parseDouble(deliveryDetailList.get(i).getFinHQty()) * (Double.parseDouble(deliveryDetailList.get(i).getFinHUomPrice()))) +
                        (Double.parseDouble(deliveryDetailList.get(i).getFinLQty()) * (Double.parseDouble(deliveryDetailList.get(i).getFinLUomPrice())));
                discamt = linetotal * Double.parseDouble(deliveryDetailList.get(i).getDisc_percentage()) / 100.00;


                list.setLineTotal(String.valueOf(linetotal));
                list.setVatAmt(deliveryDetailList.get(i).getVatAmount());
                list.setVatPercent(deliveryDetailList.get(i).getVatPercent());
                list.setDsp_id(dsp_id);
                list.setWeighing_item(deliveryDetailList.get(i).getWeighing_item());
                list.setSpec(deliveryDetailList.get(i).getSpec());
                list.setLineNumber(deliveryDetailList.get(i).getLineNumber());
                list.setPriceUpdateFlag(deliveryDetailList.get(i).getPriceUpdateFlag());
                list.setItemPrice(deliveryDetailList.get(i).getFinHUomPrice());
                list.setDisc_amt(String.valueOf(discamt));
                list.setDisc_percentage(deliveryDetailList.get(i).getDisc_percentage());
                list.setLoseInTransit(deliveryDetailList.get(i).getLoseInTransit());
                list.setReasonCode(deliveryDetailList.get(i).getReasonCode());
                list.setIs_promotion(deliveryDetailList.get(i).getIs_promo());

                    if ((Double.parseDouble(deliveryDetailList.get(i).getAdjHQty()) > 0 || Double.parseDouble(deliveryDetailList.get(i).getAdjLQty()) > 0) && deliveryDetailList.get(i).getIs_promo().equals("Y")) {
                        pdPromotion="Y";
                    }
                Dmodel.add(list);
            }


            //NewDeliveryDetailTableAdapter.insertAllDeliveryDetails(Dmodel);
            SalesTransactionDeliveryDetailTableAdapter.insertAllSalesDetails(Dmodel);








            if (logFile != null) {
                logFile.generateHeadLineLog("Delivery data");
//                        logFile.generateKeyValueLog("OrderNumber", invoiceNumber);
                logFile.generateKeyValueLog("CustomerID", customer_id);
                logFile.generateKeyValueLog("TransactionID", transaction_id);
                logFile.generateKeyValueLog("OrderTypeID", oty_id);
                logFile.generateKeyValueLog("DspID", dsp_id);
                logFile.generateKeyValueLog("DeliveryType", deliveryTypeName);
                //logFile.generateKeyValueLog("Remark", Comment);
//                        logFile.generateKeyValueLog("Subtotal", tvSubTotalVal.getText().toString().trim());
//                        logFile.generateKeyValueLog("Vat", tvVatVal.getText().toString().trim());
//                        logFile.generateKeyValueLog("Total", tvTotalVal.getText().toString().trim());
                logFile.generateKeyValueLog("Subtotal", sSubTotalVal.trim());
                logFile.generateKeyValueLog("Vat", sVatVal.trim());
                logFile.generateKeyValueLog("Total", sTotalVal.trim());
                //logFile.generateKeyValueLog("ReceivedAmount", amount);
                logFile.generateKeyValueLog("GeoCode", geoData.getLatLong());
                logFile.generateKeyValueLog("GeoName", geoData.getAddress());
                logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
                logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
                logFile.generateKeyValueLog("Status", "success");

                String head = "\n\t" + "ItemId" + "\t" + "FinalCaseQty" + "\t" + "FinalPieceQty" + "\t" + "AdjCaseQty" + "\t" + "AdjPieceQty" +
                        "\t" + "CasePrice" + "\t" + "PiecePrice";
                logFile.generateValueLog(head);
                for (int i = 0; i < deliveryDetailList.size(); i++) {
                    String value = deliveryDetailList.get(i).getItem_id() + "\t    " +
                            deliveryDetailList.get(i).getFinal_qty() + "\t     " + deliveryDetailList.get(i).getFinal_qty_Piece() +
                            "\t     " + deliveryDetailList.get(i).getAdj_qty() + "\t     " + deliveryDetailList.get(i).getAdj_qty_Piece()
                            + "\t    " + deliveryDetailList.get(i).getCaseprice() + "\t    " + deliveryDetailList.get(i).getPieceprice();
                    logFile.generateValueLog(value);
                }
            }
            if(pdPromotion.equals("Y")) {

                CheckNetworkStatus status2 = new CheckNetworkStatus(this);
                if (status2.isConnected() != null) {
                    delPromotion();
//                    DelPromoQualificationTag();
//                    DelPromoAssignmentTag();
//                    DelPromoRangeTag();

                } else {
//                    if (CustomerTableAdapter.getRCS_ENABLE_OFFLINE_FG_QTY(customer_id).contains("PDFG")){
//                        PartialDeliveryPromotionInternetCheckFragment creditDialog = new PartialDeliveryPromotionInternetCheckFragment();
//                        Bundle bundle = new Bundle();
//                        bundle.putString("customer_id", customer_id);
//                        bundle.putString("transaction_id", transaction_id);
//                        bundle.putString("payment_type", payment_type);
//                        bundle.putString("isPage", isPage);
//                        bundle.putString("salID", salID);
//                        bundle.putString("headIdRecent", headIdRecent);
//                        bundle.putLong("headerkey", (headerkey));
//                        creditDialog.setArguments(bundle);
//                        creditDialog.show(getSupportFragmentManager(), "CreditLimitAmt");
//                        return;
//                    }
                }
            }
else
            {
                Intent intent = new Intent(DeliveryDetailActivity.this, DeliveryPromotionActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("header_id", String.valueOf(pkey));
                intent.putExtra("trans_id", transaction_id);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("dsp_id", dsp_id);
                intent.putExtra("isPage", isPage);
                intent.putExtra("routeType", "SL");
                intent.putExtra("qtychange", "0");
                intent.putExtra("deliveryNumber", deliveryNumber);
                intent.putExtra("deliveryType", deliveryType);
                intent.putExtra("deliveryTypeName", deliveryTypeName);
                intent.putExtra("deliveryNumberLoadIn", deliveryNumberLoadIn);
                intent.putExtra("payment_type", payment_type);
                intent.putExtra("isPickUpOrder", isPickUpOrder);
                intent.putExtra("isPickUpOrder", isPickUpOrder);
                intent.putExtra("departmentId", departmentId);
                intent.putExtra("lpoNumber", lpoNumber);
                intent.putExtra("deliveryNumberLoadIn", deliveryNumberLoadIn);
                intent.putExtra("dlnId", dlnId);
                intent.putExtra("type", type);
                intent.putExtra("invoice_status", invoice_status);
                intent.putExtra("dsp_ord_id", dspOrdId);
                startActivity(intent);
                //finish();
//                }
            }
        }
        }
//        catch (Exception e) {
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
//        }


    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        //try
        {
            if (tag == PostPartialDeliveryTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    //masterdatanotification( String.valueOf(supplementary));
                    progressBar.dismiss();

                } else {
                    progressBar.dismiss();
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.PostPartialDeliveryJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        if (Integer.parseInt(res[0][0]) > 0) {
                            saveApprovalData();
                            ApprovalPendingMsgFragment newDialogFragment = new ApprovalPendingMsgFragment();
                            FragmentTransaction transaction = getSupportFragmentManager().beginTransaction();
                            newDialogFragment.show(transaction, "New_Dialog_Fragment");
                        } else {
                            showAlertDialog(getResources().getString(R.string.alert), res[0][1],
                                    getResources().getString(R.string.ok), "", "deliveryApproval");
                        }

                    } else {

                    }
                }


            }
            if (tag == DeliveryApprovalStatusTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    progressBar.dismiss();
                    //getcustomerdata();
                    getApprovalDetailsData();
                } else {

                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.DeliveryApprovalStatusJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        ArrayList<ApprovalStatusList> approvalList = new ArrayList<>();
                        for (int i = 0; i < res.length; i++) {
                            pdApprovalID=res[i][6];
                            ApprovalStatusList model = new ApprovalStatusList();
                            model.setStatus(res[i][0]);
                            model.setRemark(res[i][2]);
                            model.setItemId(res[i][5]);
                            model.setReasonCode(res[i][1]);
                            model.setDspId(dsp_id);
                            approvalList.add(model);
                        }
                        ApprovalStatusTableAdapter.insertAllApprovalData(approvalList);
//                    SalesTransactionDetailTableAdapter.updateLossInTransitStatus(approvalList);
                        PartialDeliveryApprovalDetailTableAdapter.updateLossInTransitStatus(approvalList);
                        progressBar.dismiss();
                        getApprovalDetailsData();


                    } else {
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.DeliveryApprovalStatusTag);
                            logFile.generateKeyValueLog("Response", response);

                        }
                        if (progressBar != null && progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        // getcustomerdata();
                    }
                    getApprovalDetailsData();

                }
            }
            else if (tag == InsCashOrderApprovalTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    progressBar.dismiss();
                } else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, InsCashOrderApprovalJson,
                                Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {
                            if (res[0][1].contains("Success")) {
                                TransID2 = res[0][2];
                                LmdOrderTypeChangeApprovalFragment newDialogFragment = new LmdOrderTypeChangeApprovalFragment();
                                Bundle bundle1 = new Bundle();
                                bundle1.putString("TransID", TransID2);
                                bundle1.putString("type", "ordertype");
                                bundle1.putString("payment_type", payment_type);
                                newDialogFragment.setArguments(bundle1);
                                newDialogFragment.show(getSupportFragmentManager(), "New_Dialog_Fragment");

                            } else {
                                showAlertDialog(res[0][0], res[0][1],
                                        "OK", "", "");
                            }

                        }
                        progressBar.dismiss();
                    } catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(OrderDelCancelApprovalPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }

                }
            }
            else if (tag == InsDocTypeChangeApprovalTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    progressBar.dismiss();
                } else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, InsDocTypeChangeApprovalJson,
                                Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {
                            if (res[0][1].contains("Success")) {
                                TransID2 = res[0][2];

                                LmdOrderTypeChangeApprovalFragment newDialogFragment = new LmdOrderTypeChangeApprovalFragment();
                                Bundle bundle1 = new Bundle();
                                bundle1.putString("TransID2", TransID2);
                                bundle1.putString("type", "deliverynote");
                                bundle1.putString("payment_type", payment_type);

                                newDialogFragment.setArguments(bundle1);
                                newDialogFragment.show(getSupportFragmentManager(), "New_Dialog_Fragment");

                            } else {
                                showAlertDialog(res[0][0], res[0][1],
                                        "OK", "", "");
                            }

                        }
                        progressBar.dismiss();
                    } catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(OrderDelCancelApprovalPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }

                }
            }
            else if (tag == SelDelPromotionsTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PromotionTableAdapter.deletePromotionData();
                    if (progressBar != null && progressBar.isShowing()) {
                        progressBar.setCancelable(true);
                        progressBar.dismiss();
                    }
                } else {
                    PromotionTableAdapter.deletePromotionData();
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        PromotionTableAdapter.insertData(String.valueOf(resultArray));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    if (progressBar != null && progressBar.isShowing()) {
                        progressBar.setCancelable(true);
                        progressBar.dismiss();
                    }
                    DelPromoQualificationTag();
                }
            }
            else if (tag == SelDelPromoQualificationTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PromoQualificationTableAdapter.deletePromoQualificationData();
                    if (progressBar != null && progressBar.isShowing()) {
                        progressBar.setCancelable(true);
                        progressBar.dismiss();
                    }
                } else {
                    PromoQualificationTableAdapter.deletePromoQualificationData();
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        PromoQualificationTableAdapter.insertData(String.valueOf(resultArray));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    if (progressBar != null && progressBar.isShowing()) {
                        progressBar.setCancelable(true);
                        progressBar.dismiss();
                    }
                    DelPromoAssignmentTag();
                }
            }
            else if (tag == SelDelPromoAssignmentTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PromoAssignmentTableAdapter.deletePromoAssignmentData();
                    if (progressBar != null && progressBar.isShowing()) {
                        progressBar.setCancelable(true);
                        progressBar.dismiss();
                    }
                } else {
                    PromoAssignmentTableAdapter.deletePromoAssignmentData();
                    try {
                        JSONObject jsonObject = new JSONObject(response);
                        JSONArray resultArray = jsonObject.getJSONArray("result");
                        PromoAssignmentTableAdapter.insertData(String.valueOf(resultArray));

                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    if (progressBar != null && progressBar.isShowing()) {
                        progressBar.setCancelable(true);
                        progressBar.dismiss();
                    }
                    DelPromoRangeTag();
                }
            }
            else if (tag == SelDelPromoRangeTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    PromoRangeTableAdapter.deletePromoRangeData();
                    if (progressBar != null && progressBar.isShowing()) {
                        progressBar.setCancelable(true);
                        progressBar.dismiss();
                    }
                } else {
                    PromoRangeTableAdapter.deletePromoRangeData();
                    PromoRangeTableAdapter.insertAllPromoRange(
                            CustomVolleyRequest.returnResponse(
                                    response,
                                    Constants.PromoRangeJson,
                                    Constants.JSON_ARRAY_RESULT
                            )
                    );
                    if (progressBar != null && progressBar.isShowing()) {
                        progressBar.setCancelable(true);
                        progressBar.dismiss();
                    }
                    Intent intent = new Intent(this, PromotionReviewActivity.class);

                    intent.putExtra("routeType", "LDL");
                    intent.putExtra("payment_type", payment_type);
                    intent.putExtra("salID", dsp_id);
//                    intent.putExtra("headIdRecent", headIdRecent);
                    intent.putExtra("headerkey", headerkey1);
                    intent.putExtra("is_order_promo", "N");
                    intent.putExtra("pKey", String.valueOf(header));
                    intent.putExtra("Type", "LDL");

                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("header_id", String.valueOf(header));
                    intent.putExtra("trans_id", transaction_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("dsp_id", dsp_id);
                    intent.putExtra("isPage", isPage);
                    intent.putExtra("qtychange", "0");
                    intent.putExtra("deliveryNumber", deliveryNumber);
                    intent.putExtra("deliveryType", deliveryType);
                    intent.putExtra("deliveryTypeName", deliveryTypeName);
                    intent.putExtra("deliveryNumberLoadIn", deliveryNumberLoadIn);
                    intent.putExtra("payment_type", payment_type);
                    intent.putExtra("isPickUpOrder", isPickUpOrder);
                    intent.putExtra("isPickUpOrder", isPickUpOrder);
                    intent.putExtra("departmentId", departmentId);
                    intent.putExtra("lpoNumber", lpoNumber);
                    intent.putExtra("deliveryNumberLoadIn", deliveryNumberLoadIn);
                    intent.putExtra("dlnId", dlnId);
                    intent.putExtra("type", type);
                    intent.putExtra("invoice_status", invoice_status);
                    intent.putExtra("dsp_ord_id", dspOrdId);





                    // intent.putExtra("order_Number", order_Number);
//                            startActivity(intent);
//                            finish();
                    Log.d("INTENT_DEBUG", "headerkey before intent = " + headerkey1);
                    startActivity(intent);
                    finish();
                }
            }
        }
//        catch (Exception e) {
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
//        }
//            else if (tag == Constants.DeliveryItemCountTag) {
//                if (response.contains(Constants.JSON_NO_DATA)) {
//                    //showAlertDialog("Alert", "Incorrect username or password", "OK", "", "login");
//                    progressBar.dismiss();
//                } else {
//
//                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.DeliveryItemCountJson,
//                            Constants.JSON_ARRAY_RESULT);
//                    if (res.length > 0) {
//                        try{
//
//                            if (!res[0][1].equals("")) {
//                                isPickUpOrder = res[0][1];
//                                if (res[0][1].equals("Y")) {
//                                    tvIsPickUp.setVisibility(View.VISIBLE);
//                                } else {
//                                    tvIsPickUp.setVisibility(View.GONE);
//                                }
//                                DeliveryHeaderTableAdapter.updatePickupOrderStatus(dsp_id, res[0][1]);
//                            }
//                            int delCount = DeliveryDetailTableAdapter.getDeliveryItemCount(String.valueOf(supplementary));
//                            if (!(delCount == Integer.parseInt(res[0][0]))) {
//                                new CustomAlertDialog.Builder()
//                                        .with(this)
//                                        .setTitle(getString(R.string.alert))
//                                        .setDescription("There is mismatch in number of items in this delivery,kindly download again")
//                                        .setPositiveButtonText("Download")
//                                        .setNegativeButtonText("cancel")
//                                        .isCancelable(false)
//                                        .setListener(this)
//                                        .setTag("download")
//                                        .show();
//                                //showAlertDialog("Alert", "there is mismatch in no of item,kindly download again", "Download", "cancel", "download");
//                            }
//                        }
//                        catch (Exception e){
//                            showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
//                        }
//                    }
//
//
//
//                    progressBar.dismiss();
//
//                }
//            }
//        }
//        catch (Exception e) {
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
//        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
//        if (tag == Constants.DeliveryItemCountTag) {
//            if (progressBar.isShowing()) {
//                progressBar.dismiss();
//            }
//            new CustomAlertDialog.Builder()
//                    .with(this)
//                    .setTitle(getString(R.string.alert))
//                    .setDescription(errorMessage.toString())
//                    .setPositiveButtonText("ok")
//                    .setNegativeButtonText("")
//                    .isCancelable(false)
//                    .setListener(this)
//                    .setTag("countNoInternet")
//                    .show();
//            //  showAlertDialog("", errorMessage.toString(), getString(R.string.ok), "", "");
//        }
        if (tag == DeliveryApprovalStatusTag) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage.toString(), getString(R.string.ok), "", "");
        } else if (tag == Constants.PostPartialDeliveryTag) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage.toString(), getString(R.string.ok), "", "");
        }
        if (tag == InsCashOrderApprovalTag) {

            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( InsCashOrderApprovalPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage,
                    getResources().getString(R.string.ok), "", InsCashOrderApprovalTag);
        }
        if (tag == InsDocTypeChangeApprovalTag) {

            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( InsDocTypeChangeApprovalPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage,
                    getResources().getString(R.string.ok), "", InsDocTypeChangeApprovalTag);
        }


    }

    public void changeOrderTypeApprovalPhpCall() {
        try {
            String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);
            if (cseID.length() == 0) {
                cseID = "0";
            }
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                if (!progressBar.isShowing()) {
                    progressBar.setCancelable(false);
                    progressBar.show();
                }
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + InsCashOrderApprovalPHP)
                        .setTag(InsCashOrderApprovalTag)
                        .setKeys(InsCashOrderApprovalKeys)
                        .setValues(new String[]{dspOrdId, customer_id, LoginSharedPref.getRouteId(), LoginSharedPref.getUsrId(),
                                StartEndDayProcessSharedPref.getUdpId(), cseID, LoginSharedPref.getRotCompanyCode()})
                        .setListener(this)
                        .setLogfile(true)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok), "", InsCashOrderApprovalTag);
            }
        } catch (Exception ex) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(ex), getResources().getString(R.string.ok), "", "");
        }
    }
    private void deliveryNoteApprovalPhpCall() {
        try {
            String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);
            if (cseID.length() == 0) {
                cseID = "0";
            }
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                if (progressBar.isShowing()) {
                    progressBar.setCancelable(false);
                    progressBar.show();
                }
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + InsDocTypeChangeApprovalPHP)
                        .setTag(InsDocTypeChangeApprovalTag)
                        .setKeys(InsDocTypeChangeApprovalKeys)
                        .setValues(new String[]{dspOrdId, customer_id, LoginSharedPref.getRouteId(), LoginSharedPref.getUsrId(),
                                StartEndDayProcessSharedPref.getUdpId(), cseID, LoginSharedPref.getRotCompanyCode()})
                        .setListener(this)
                        .setLogfile(true)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok), "", InsDocTypeChangeApprovalTag);
            }
        }
        catch (Exception ex) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(ex), getResources().getString(R.string.ok), "", "");
        }
    }


    public void saveApprovalData() {
        try {

        checkLocationPermission();
        setLocationListener();
        LocationDBModel geoData = LocationTableAdapter.getLocationData(LoginSharedPref.getUsrId());
        SalesHeaderDataModel model = new SalesHeaderDataModel();
        model.setTransactionID(transaction_id);
        model.setCusId(customer_id);
        model.setDspId(dsp_id);
        model.setUsrId(LoginSharedPref.getUsrId());
        // Double dSubTotal = Double.parseDouble(sSubTotalVal);
        model.setSubTotal(Double.parseDouble(sSubTotalVal.trim()));
        model.setVat(Double.parseDouble(sVatVal.trim()));
        model.setTotalInvoiceAmt(Double.parseDouble(sTotalVal.trim()));
        model.setIsPartiallyDelivered(isDataChangedModel());
        model.setDeliveryStatus(deliveryStatusCheck());
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            model.setMode(Variables.ONLINE);
        } else {
            model.setMode(Variables.OFFLINE);
        }
        model.setGeoCode(geoData.getLatLong());
        model.setGeoName(geoData.getAddress());
        model.setDeliveyType(deliveryTypeName);
        model.setDsp_DeliveryType(deliveryType);
        model.setDelverynumber(deliveryNumber);
        model.setDeliveryNumberLoadIn(deliveryNumberLoadIn);
        model.setDlnId(dlnId);
        model.setSalId(salId);
        model.setDsp_ord_id(dspOrdId);
        model.setPayment_type(payment_type);
        //   model.setDepartmentId(departmentId);
        ////  model.setLpoNumber(lpoNumber);
        // model.setIsPickupOrders(isPickUpOrder);
        model.setType(type);

        long pkey = PartialDeliveryApprovalHeaderTableAdapter.insertNewSalesHeader(model);
        String invseq = RouteTableAdapter.GetNextInvSequence();
        //   String delseq = RouteTableAdapter.GetNextDelSequence();
        //  String delNumber = "DEL_" + LoginSharedPref.getRouteCode() + "_" + delseq;
        String invoiceNumber = "INV_" + LoginSharedPref.getRouteCode() + "_" + invseq;


        PartialDeliveryApprovalHeaderTableAdapter.updateDeliveryOrderID(pkey, invoiceNumber);

        if (pkey > 0) {
            PartialDeliveryApprovalHeaderTableAdapter.updateIsUpdateStatus(dsp_id, "Y");
            PartialDeliveryApprovalDetailTableAdapter.deletetrxndetailwithDSPID(dsp_id);
            DeliveryHeaderTableAdapter.updateIsUpdateStatus(dsp_id, "Y");
            DeliveryHeaderTableAdapter.updateDeliveryStatus(dsp_id, deliveryStatusCheck());
            ArrayList<SalesDetailDataModel> Dmodel = new ArrayList<>();
            for (int i = 0; i < deliveryDetailList.size(); i++) {
//
                SalesDetailDataModel list = new SalesDetailDataModel();
                list.setCld_clr_id(String.valueOf(pkey));
                list.setCld_itm_id(deliveryDetailList.get(i).getItem_id());
                list.setTransactionType(deliveryDetailList.get(i).getTrans_type());
                list.setLo_qty(deliveryDetailList.get(i).getLiHQty());
                list.setLo_pc_qty(deliveryDetailList.get(i).getLiLQty());
                list.setLiHuom(deliveryDetailList.get(i).getLiHUom());
                list.setLiLUom(deliveryDetailList.get(i).getLiLUom());
                list.setAdj_qty(deliveryDetailList.get(i).getAdjHQty());
                list.setAdj_pc_qty(deliveryDetailList.get(i).getAdjLQty());
                list.setAdjHUom(deliveryDetailList.get(i).getAdjHUom());
                list.setAdjLUom(deliveryDetailList.get(i).getAdjLUom());
                list.setCaseQty(deliveryDetailList.get(i).getFinHQty());
                list.setPieceQty(deliveryDetailList.get(i).getFinLQty());
                list.setH_uom_id(deliveryDetailList.get(i).getFinHUom());
                list.setL_uom_id(deliveryDetailList.get(i).getFinLUom());
                list.setReasonId(deliveryDetailList.get(i).getReasonId());
                //int upc = Integer.parseInt(deliveryDetailList.get(i).getItem_upc());
                int totqty = 0;
                double totqtyDb = 0;
                if (deliveryDetailList.get(i).getWeighing_item().equals("Y")) {
                    totqtyDb = (Double.parseDouble(deliveryDetailList.get(i).getFinHQty()) * (Double.parseDouble(deliveryDetailList.get(i).getFinHUomUpc()))) +
                            (Double.parseDouble(deliveryDetailList.get(i).getFinLQty()) * (Double.parseDouble(deliveryDetailList.get(i).getFinLUomUpc())));
                    list.setOdd_TotalQty(String.valueOf(totqtyDb));
                } else {
                    totqty = (Integer.parseInt(deliveryDetailList.get(i).getFinHQty()) * (Integer.parseInt(deliveryDetailList.get(i).getFinHUomUpc()))) +
                            (Integer.parseInt(deliveryDetailList.get(i).getFinLQty()) * (Integer.parseInt(deliveryDetailList.get(i).getFinLUomUpc())));
                    list.setOdd_TotalQty(String.valueOf(totqty));
                }

                //list.setPrice(deliveryDetailList.get(i).getPrice());
                list.setCasePrice(deliveryDetailList.get(i).getFinHUomPrice());
                list.setPiecePrice(deliveryDetailList.get(i).getFinLUomPrice());
                //list.setReqQty(deliveryDetailList.get(i).getReqQty());
                list.setCollected(deliveryDetailList.get(i).getCollected());
                list.setUpc(deliveryDetailList.get(i).getItem_upc());
                Double linetotal = 0.0;
                Double discamt = 0.0;
                linetotal = (Double.parseDouble(deliveryDetailList.get(i).getFinHQty()) * (Double.parseDouble(deliveryDetailList.get(i).getFinHUomPrice()))) +
                        (Double.parseDouble(deliveryDetailList.get(i).getFinLQty()) * (Double.parseDouble(deliveryDetailList.get(i).getFinLUomPrice())));
                discamt = linetotal * Double.parseDouble(deliveryDetailList.get(i).getDisc_percentage()) / 100.00;

                list.setLineTotal(String.valueOf(linetotal));
                list.setVatAmt(deliveryDetailList.get(i).getVatAmount());
                list.setVatPercent(deliveryDetailList.get(i).getVatPercent());
                list.setDsp_id(dsp_id);
                list.setWeighingItem(deliveryDetailList.get(i).getWeighing_item());
                list.setSpec(deliveryDetailList.get(i).getSpec());
                list.setLineNumber(deliveryDetailList.get(i).getLineNumber());
                list.setPriceUpdateFlag(deliveryDetailList.get(i).getPriceUpdateFlag());
                list.setItemPrice(deliveryDetailList.get(i).getFinHUomPrice());
                list.setDisc_amt(String.valueOf(discamt));
                list.setDisc_percentage(deliveryDetailList.get(i).getDisc_percentage());
                list.setLoseInTransit(deliveryDetailList.get(i).getLoseInTransit());
                list.setReasonCode(deliveryDetailList.get(i).getReasonCode());
                list.setIs_promotion(deliveryDetailList.get(i).getIs_promo());
                Dmodel.add(list);
            }

            //NewDeliveryDetailTableAdapter.insertAllDeliveryDetails(Dmodel);
            PartialDeliveryApprovalDetailTableAdapter.insertPDApprovalDetails(Dmodel);
            if (logFile != null) {
                logFile.generateHeadLineLog("Delivery data");
//                        logFile.generateKeyValueLog("OrderNumber", invoiceNumber);
                logFile.generateKeyValueLog("CustomerID", customer_id);
                logFile.generateKeyValueLog("TransactionID", transaction_id);
                logFile.generateKeyValueLog("OrderTypeID", oty_id);
                logFile.generateKeyValueLog("DspID", dsp_id);
                logFile.generateKeyValueLog("DeliveryType", deliveryTypeName);
                //logFile.generateKeyValueLog("Remark", Comment);
//                        logFile.generateKeyValueLog("Subtotal", tvSubTotalVal.getText().toString().trim());
//                        logFile.generateKeyValueLog("Vat", tvVatVal.getText().toString().trim());
//                        logFile.generateKeyValueLog("Total", tvTotalVal.getText().toString().trim());
                logFile.generateKeyValueLog("Subtotal", sSubTotalVal.trim());
                logFile.generateKeyValueLog("Vat", sVatVal.trim());
                logFile.generateKeyValueLog("Total", sTotalVal.trim());
                //logFile.generateKeyValueLog("ReceivedAmount", amount);
                logFile.generateKeyValueLog("GeoCode", geoData.getLatLong());
                logFile.generateKeyValueLog("GeoName", geoData.getAddress());
                logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
                logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
                logFile.generateKeyValueLog("Status", "success");

                String head = "\n\t" + "ItemId" + "\t" + "FinalCaseQty" + "\t" + "FinalPieceQty" + "\t" + "AdjCaseQty" + "\t" + "AdjPieceQty" +
                        "\t" + "CasePrice" + "\t" + "PiecePrice";
                logFile.generateValueLog(head);
                for (int i = 0; i < deliveryDetailList.size(); i++) {
                    String value = deliveryDetailList.get(i).getItem_id() + "\t    " +
                            deliveryDetailList.get(i).getFinal_qty() + "\t     " + deliveryDetailList.get(i).getFinal_qty_Piece() +
                            "\t     " + deliveryDetailList.get(i).getAdj_qty() + "\t     " + deliveryDetailList.get(i).getAdj_qty_Piece()
                            + "\t    " + deliveryDetailList.get(i).getCaseprice() + "\t    " + deliveryDetailList.get(i).getPieceprice();
                    logFile.generateValueLog(value);
                }
            }
        }
        }
        catch (Exception e) {
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
        }


    }

    @Override
    public void Confirm(String Reason) {
        DeliveryHeaderTableAdapter.updateNDStatusandReason(dsp_id, Reason, "Y");
        finish();
    }

    @Override
    public void batchConfirm() {
        finish();
    }


    public void callCountPhp(String dlnId, String dspId) {
//        try {
//            CheckNetworkStatus status = new CheckNetworkStatus(this);
//            if (status.isConnected() != null) {
//                if (!progressBar.isShowing()) {
//                    progressBar.setCancelable(false);
//                    progressBar.show();
//                }
//                new CustomVolleyRequest.Builder()
//                        .with(this)
//                        .setUrl(UAT_URL + Constants.DeliveryItemCountPHP)
//                        .setTag(Constants.DeliveryItemCountTag)
//                        .setKeys(Constants.DeliveryItemCountKeys)
//                        .setValues(new String[]{dlnId})
//                        .setListener(this)
//                        .setSupplementary(dspId)
//                        .setLogfile(true)
//                        .start();
//                isCountPhpCalled="Y";
//            } else {
//                new CustomAlertDialog.Builder()
//                        .with(this)
//                        .setTitle(getString(R.string.alert))
//                        .setDescription(getResources().getString(R.string.No_internet_connection))
//                        .setPositiveButtonText(getResources().getString(R.string.ok))
//                        .setNegativeButtonText("")
//                        .isCancelable(false)
//                        .setListener(this)
//                        .setTag("countNoInternet")
//                        .show();
////                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
////                        getResources().getString(R.string.ok), "", Constants.UserListTag);
//                //finish();
//            }
//        }
//        catch (Exception e){
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "countNoInternet");
//        }
    }

    @Override
    public void finished(String page) {
        finish();
    }

    @Override
    public void deliveryApproval() {
        LoginSharedPref.setDeliveryTab("0");
        finish();
    }

    public void checkOrderTypeDataAcceptable() {
        if (Double.parseDouble(sTotalVal) > 0) {
            if (isPage.equals("Approval")) {
                if (isFullyDeliveredData()) {
                    if (isItemsFullyAdjusted()) {
                        showAlertDialog(getResources().getString(R.string.alert), getString(R.string.Please_cancel_this_order) +
                                        " ",
                                getResources().getString(R.string.Continue), getResources().getString(R.string.Cancel), "Rejectedpditems");
                    } else {
                        changeOrderTypeApprovalPhpCall();

//                        showAlertDialog("", getString(R.string.Do_you_wish_to_continue), getString(R.string.yes), getString(R.string.no), "proceed");
                    }
                } else {
                    showAlertDialog(getResources().getString(R.string.alert), getString(R.string.only_zero_or_fully_delivery), getString(R.string.ok), "", "zeroDelivery");
                }
            } else {
                if (invoice_status.equals("pre_invoice")) {
//                    showAlertDialog("", getString(R.string.Do_you_wish_to_continue), getString(R.string.yes), getString(R.string.no), "proceed");
                } else {
                    if (isDataChange()) {
                        //if (!(isPage.equals("dispatchEdit"))) {
                        if (ApprovalStatusTableAdapter.getApprovalStatusCount(dsp_id).equals("0")) {
                            CustomerDataModel cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
                            CheckNetworkStatus status2 = new CheckNetworkStatus(this);
                            if (status2.isConnected() != null) {
                                if (isItemsFullyAdjustedForall()) {
                                    showAlertDialog(getResources().getString(R.string.alert), getString(R.string.all_items_are_fuuly_adjusted), getString(R.string.ok), "", "");
                                } else {
                                    sendPartialDeliveryApproval();
                                }
                            } else {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                                        getResources().getString(R.string.ok), "", "");
//
                            }
                        } else {
                            changeOrderTypeApprovalPhpCall();
//                            showAlertDialog("", getString(R.string.Do_you_wish_to_continue), getString(R.string.yes), getString(R.string.no), "proceed");
                        }

                    } else {
                        changeOrderTypeApprovalPhpCall();

//                        showAlertDialog("", getString(R.string.Do_you_wish_to_continue), getString(R.string.yes), getString(R.string.no), "proceed");
                    }
                }
            }

        } else {
            new CustomAlertDialog.Builder()
                    .with(this)
                    .setTitle(getString(R.string.alert))
                    .setDescription(getResources().getString(R.string.zero_value_invoice))
                    .setPositiveButtonText(getResources().getString(R.string.ok))
                    .setNegativeButtonText("")
                    .isCancelable(false)
                    .setListener(this)
                    .setTag("back")
                    .show();
        }

    }
    public void checkDelNoteInvDataAcceptable() {
        if (Double.parseDouble(sTotalVal) > 0) {
            if (isPage.equals("Approval")) {
                if (isFullyDeliveredData()) {
                    if (isItemsFullyAdjusted()) {
                        showAlertDialog(getResources().getString(R.string.alert), getString(R.string.Please_cancel_this_order) +
                                        " ",
                                getResources().getString(R.string.Continue), getResources().getString(R.string.Cancel), "Rejectedpditems");
                    } else {
                        deliveryNoteApprovalPhpCall();

//                        showAlertDialog("", getString(R.string.Do_you_wish_to_continue), getString(R.string.yes), getString(R.string.no), "proceed");
                    }
                } else {
                    showAlertDialog(getResources().getString(R.string.alert), getString(R.string.only_zero_or_fully_delivery), getString(R.string.ok), "", "zeroDelivery");
                }
            } else {
                if (invoice_status.equals("pre_invoice")) {
//                    showAlertDialog("", getString(R.string.Do_you_wish_to_continue), getString(R.string.yes), getString(R.string.no), "proceed");
                } else {
                    if (isDataChange()) {
                        if (ApprovalStatusTableAdapter.getApprovalStatusCount(dsp_id).equals("0")) {
                            CustomerDataModel cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
                            CheckNetworkStatus status2 = new CheckNetworkStatus(this);
                            if (status2.isConnected() != null) {
                                if (isItemsFullyAdjustedForall()) {
                                    showAlertDialog(getResources().getString(R.string.alert), getString(R.string.all_items_are_fuuly_adjusted), getString(R.string.ok), "", "");
                                } else {
                                    sendPartialDeliveryApproval();
                                }
                            } else {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                                        getResources().getString(R.string.ok), "", "");
//
                            }
                        } else {
                            deliveryNoteApprovalPhpCall();
//                            showAlertDialog("", getString(R.string.Do_you_wish_to_continue), getString(R.string.yes), getString(R.string.no), "proceed");
                        }

                    } else {
                        deliveryNoteApprovalPhpCall();

//                        showAlertDialog("", getString(R.string.Do_you_wish_to_continue), getString(R.string.yes), getString(R.string.no), "proceed");
                    }
                }
            }

        } else {
            new CustomAlertDialog.Builder()
                    .with(this)
                    .setTitle(getString(R.string.alert))
                    .setDescription(getResources().getString(R.string.zero_value_invoice))
                    .setPositiveButtonText(getResources().getString(R.string.ok))
                    .setNegativeButtonText("")
                    .isCancelable(false)
                    .setListener(this)
                    .setTag("back")
                    .show();
        }

    }

    private void delPromotion() {
        try {

            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {

                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + SelDelPromotionsPHP)
                        .setListener(this)
                        .setKeys(SelDelPromotionsRequestKeys)
                        .setValues(new String[]{
                                dspOrdId
                        })
                        .setTag(SelDelPromotionsTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok), "", ConstantsNew.SelDelPromotionsTag);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }



    }

    private void DelPromoQualificationTag() {
        try {
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {

                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + SelDelPromoQualificationPHP)
                        .setListener(this)
                        .setKeys(SelDelPromoQualificationRequestKeys)
                        .setValues(new String[]{
                                dspOrdId
                        })
                        .setTag(SelDelPromoQualificationTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok), "", ConstantsNew.SelDelPromoQualificationTag);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }
    private void DelPromoAssignmentTag() {
        try {

            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                if (!progressBar.isShowing()) {
                    progressBar.setCancelable(false);
                    progressBar.show();
                }
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + SelDelPromoAssignmentPHP)
                        .setListener(this)
                        .setKeys(SelDelPromoAssignmentRequestKeys)
                        .setValues(new String[]{
                                dspOrdId
                        })
                        .setTag(SelDelPromoAssignmentTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok), "", ConstantsNew.SelDelPromoQualificationTag);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }



    }
    private void DelPromoRangeTag() {
        try {
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {

                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + SelDelPromoRangePHP)
                        .setListener(this)
                        .setKeys(SelDelPromoRangeRequestKeys)
                        .setValues(new String[]{
                                dspOrdId
                        })
                        .setTag(SelDelPromoRangeTag)
                        .setLogfile(true)
                        .setFullResponsePrint(false)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok), "", ConstantsNew.SelDelPromoQualificationTag);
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


