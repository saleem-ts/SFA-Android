package com.product.sfa.customer.customeroperation.collection.collectiondetail;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;

import android.Manifest;
import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.github.gcacace.signaturepad.views.SignaturePad;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;

import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.PdfCreatorActivity;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.arcollection.arcollectiondetail.viewArcollectiondetails.ArCollectionArrayList;

import com.product.sfa.customer.customeroperation.filter.FilterByCategoryAdapter;
import com.product.sfa.customer.customeroperation.filter.FilterByCategoryArrayList;
import com.product.sfa.customer.customeroperation.filter.FilterBySubCategoryArrayList;

import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.promotion.PromotionListDataModel;
import com.product.sfa.promotion.promotionreview.PromotionReviewDataModel;
import com.product.sfa.promotion.promotionreview.PromotionReviewListener;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.ItemDataModel;
import com.product.sfa.utils.spinner.ItemUOMDataModel;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;

import com.product.sfa.utils.sqlite.adapter.AssignmentQtyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FGValueTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FGValueTempTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FilterDataModel;
import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LineItemDiscTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LocationTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewCollectionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.OrderARInvoiceImageAndPdfTableAdapter;
import com.product.sfa.utils.sqlite.adapter.OrderRequestImageAndPdfTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PriceChangeTempTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PromotionDetailAssignmentTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PromotionDetailQualificationTableAdapter;
import com.product.sfa.utils.sqlite.adapter.QualificationQtyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesOrderDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesOrderHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TemporaryOrderRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ARCollectionTableMasterAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CollectionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CusOrderAmtTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerOrderTypeTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PrinterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromoAssignmentTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromoQualificationTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromoRangeTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromotionTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RecentOrderDeliveryDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RecentOrderDeliveryHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RecentOrdersTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SuggestedOrderReqTableAdapter;

import com.product.sfa.utils.sqlite.model.ArCollectionMasterModel;
import com.product.sfa.utils.sqlite.model.AssignmentQtyDataModel;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.CollectionHeaderDataModel;
import com.product.sfa.utils.sqlite.model.CollectionReqDetailsDataModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.FGValueDataModel;
import com.product.sfa.utils.sqlite.model.LineItemDiscDataModel;
import com.product.sfa.utils.sqlite.model.PrinterDataModel;
import com.product.sfa.utils.sqlite.model.PromoAssignmentDataModel;
import com.product.sfa.utils.sqlite.model.PromoQualificationDataModel;
import com.product.sfa.utils.sqlite.model.PromoRangeDataModel;
import com.product.sfa.utils.sqlite.model.QualificationQtyDataModel;
import com.product.sfa.utils.sqlite.model.SalesOrderDetailsDataModel;
import com.product.sfa.utils.sqlite.model.SalesOrderHeaderDataModel;
import com.product.sfa.utils.sqlite.model.SubCategoryDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.io.ByteArrayOutputStream;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;

import java.util.Date;
import java.util.Locale;

public class CollectionSummaryActivity extends AppCompact implements PromotionReviewListener, CustomAlertDialogOld.OnAlertButtonClickListeners {

    private ArrayList<SalesOrderDetailsDataModel> item_list = new ArrayList<>();
    private ArrayList<ItemUOMDataModel> ItemUOM = new ArrayList<>();
    private ArrayList<ItemDataModel> Item = new ArrayList<>();
    private ArrayList<AssignmentQtyDataModel> Assign_list_temp = new ArrayList<>();

    Double d=0.000;
    Double DiscNew=0.0;
    private static final DecimalFormat df = new DecimalFormat("0.00");
    private ArrayList<PromotionReviewDataModel> pomotionReview = new ArrayList<>();
    private ArrayList<PromotionListDataModel> pomotionList = new ArrayList<>();
    private ArrayList<FGValueDataModel> FGValue_list = new ArrayList<>();
    private ArrayList<PromoQualificationDataModel> PromoQualList = new ArrayList<>();
    private ArrayList<PromoAssignmentDataModel> PromoAssignList = new ArrayList<>();
    private ArrayList<PromoRangeDataModel> PromoRangeList = new ArrayList<>();
    private ArrayList<AssignmentQtyDataModel> AssgnQtyArray = new ArrayList<>();
    private ArrayList<QualificationQtyDataModel> QualQtyArray = new ArrayList<>();
    private ArrayList<LineItemDiscDataModel> LineItemArray = new ArrayList<>();
    private ArrayList<QualificationQtyDataModel> Qual_list = new ArrayList<>();
    private ArrayList<AssignmentQtyDataModel> Assign_list = new ArrayList<>();
    private ArrayList<LineItemDiscDataModel> LineItem_list = new ArrayList<>();
    private ArrayList<SalesDetailDataModel> Salesitem_list = new ArrayList<>();
    private ArrayList<SalesOrderDetailsDataModel> item_list_new = new ArrayList<>();
    private ArrayList<SalesOrderHeaderDataModel> item_header_list = new ArrayList<>();
    private ArrayList<CollectionReqDetailsDataModel> collection_details = new ArrayList<>();
    private final ArrayList<ArCollectionArrayList> item_list_AR = new ArrayList<>();
    private final ArrayList<ArCollectionArrayList> item_list_ARWithAllStatus = new ArrayList<>();
    private RecyclerView rvItems;
    private ArrayList<SpinnerDataModel> orderTypeList, itemList;
    ImageView ivBack, ivSearch, ivClear,ivFilter,ivDot,ivMenu;
    Button btnProceed,btnEdit;
    RelativeLayout rl_title,rlFilterCollection,rlPdf,rlBack;
    CardView cvPdf;
    EditText etSearch;
    View filter_layout;
    DrawerLayout dl_filter;

    String imageCalled = "";
    String remarks,List,pKey,Type,header_id;
    SignaturePad signaturePad;

    TextView vatDisc,tot,tvActivityTitle,tvSubTotal,tvVat,tvexpecteddeldate,tvTotalAmount,tvLineTotal,tvNoData,tvCurrency,tvTotalAmountValue;
    View albView;
    private CollectionDetailAdapter collection_ItemsAdapter;
    private CollectionSummaryAdapter collection_draftItemsAdapter;
    public ProgressBar progressBar;
    String customer_id, expecteddate,transaction_id, isPage, collectionNumber = "", comments = "",headId,orderId,ordNumber,headIdRecent,payment_type;
    String clrID,typee,approval_header_id,ooa_id;
    Handler handler = new Handler();
    private FusedLocationProviderClient client;
    private LogFile logFile;
    CustomerDataModel cusData;
    RecyclerView rvFilterByCategory;

    private ArrayList<ArCollectionMasterModel> masterList = new ArrayList<>();
    private ArrayList<ArCollectionMasterModel> masterListWithAllStatus = new ArrayList<>();
    String stvSubTotal,stvVat,stvTotalAmountValue;

    private Spinner categorySpinner, subCatSpinner;
    SpinnerAdapter categoryAdapter, subCatAdapter;
    private ArrayList<SpinnerDataModel> categoryList;
    private ArrayList<SpinnerDataModel> subCatList;
    LanguageManager languageManager;
    private ArrayList<FilterByCategoryArrayList> filterByCategoryArrayLists;
    private ArrayList<CategoryDataModel> cat_list = new ArrayList<>();
    private ArrayList<FilterBySubCategoryArrayList> filterBySubCategoryArrayLists;
    private ArrayList<SubCategoryDataModel> subCat_list = new ArrayList<>();
    private FilterByCategoryAdapter filterByCategoryAdapter;

    private static CollectionDetailDraftActivity activity;
    private ArrayList<PrinterDataModel> printerlist = new ArrayList<>();

    //pagination
    LinearLayoutManager layoutManager;
    LinearLayoutManager layoutManager1;
    String progressFlag = "0";
    String stopFunctionCall = "0";
    int i = 1;
    int called =0;
    String orderNumber;

    @RequiresApi(api = Build.VERSION_CODES.O)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            CustomerOrderTypeTableAdapter.init(this);
            PrinterTableAdapter.init(this);
            CustomerItemsTableAdapter.init(this);
            CusOrderAmtTableAdapter.init(this);
            SuggestedOrderReqTableAdapter.init(this);
            ARCollectionTableMasterAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            PriceChangeTempTableAdapter.init(this);
            PromotionDetailAssignmentTableAdapter.init(this);
            PromotionTableAdapter.init(this);
            PromoQualificationTableAdapter.init(this);
            PromoAssignmentTableAdapter.init(this);
            PromoRangeTableAdapter.init(this);
            AssignmentQtyTableAdapter.init(this);
            QualificationQtyTableAdapter.init(this);
            LineItemDiscTableAdapter.init(this);
            PromotionDetailQualificationTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            NewCollectionHeaderTableAdapter.init(this);
            NewCollectionDetailTableAdapter.init(this);
            RecentOrderDeliveryHeaderTableAdapter.init(this);
            RecentOrderDeliveryDetailTableAdapter.init(this);
            SalesOrderHeaderTableAdapter.init(this);
            SalesOrderDetailTableAdapter.init(this);
            CollectionDetailTableAdapter.init(this);
            CollectionHeaderTableAdapter.init(this);
            LocationTableAdapter.init(this);
            CustomerTableAdapter.init(this);
            CategoryTableAdapter.init(this);
            SubCategoryTableAdapter.init(this);
            RecentOrdersTableAdapter.init(this);
            FilterTableAdapter.init(this);
            TemporaryOrderRequestTableAdapter.init(this);
            SalesTransactionDetailTableAdapter.init(this);
            SalesTransactionHeaderTableAdapter.init(this);
            RouteTableAdapter.init(this);
            OrderARInvoiceImageAndPdfTableAdapter.init(this);
            OrderRequestImageAndPdfTableAdapter.init(this);
            FGValueTempTableAdapter.init(this);
            FGValueTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_PAN);
            setContentView(R.layout.activity_collection_summary);
            getIntentValues();
            cast();

            initValuesToViews();
            initCustomerRecyclerView();
            setCategorySpinner();

//        getcustomerdata(1,"normal");
            //getCustomerARDataFromDB(customer_id);
            listener();


            getPromotiondata();
            getcustomerdata();
            client = LocationServices.getFusedLocationProviderClient(this);
            if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                registerReceiver(broadcast_reciever, new IntentFilter("order"),Context.RECEIVER_NOT_EXPORTED);

            } else {
                registerReceiver(broadcast_reciever, new IntentFilter("order"));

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
    protected void onDestroy() {
        super.onDestroy();
        // Unregister the receiver when not needed anymore
        unregisterReceiver(broadcast_reciever);
    }


    private void getcustomerdata(){
        try {

            orderfg();
            SalesOrderDetailTableAdapter.deleteRejectedItem();
            DiscNew = 0.0;
            ArrayList<SalesOrderDetailsDataModel> list = new ArrayList<>();
            list = SalesOrderDetailTableAdapter.getdetaildata(String.valueOf(transaction_id));
            for (int i = 0; i < list.size(); i++) {
                CollectionReqDetailsDataModel model = new CollectionReqDetailsDataModel();
                if (languageManager.getLang().equals("en")) {
                    model.setItm_name(list.get(i).getItm_name());
                } else {
                    model.setItm_name(list.get(i).getPrdNameArabic());
                }
                model.setPrdCode(list.get(i).getPrdCode());
                model.setOdd_TransType(list.get(i).getType());
                model.setCaseQty(safe(list.get(i).getH_uom_qty()));
                model.setPieceQty(safe(list.get(i).getL_uom_qty()));
                model.setCld_itm_id(list.get(i).getCld_itm_id());
                //model.setIsVatEnabled(list.get(i).getIsVatEnabled());
                model.setCatId(list.get(i).getCatId());
                model.setDiscount(list.get(i).getDiscount());
                model.setVatPercent(list.get(i).getVatPercent());
                DiscNew = DiscNew + list.get(i).getDiscount();
                model.setSubCatID(list.get(i).getSubCatId());
                model.setSelectedHigherUom(list.get(i).getH_uom_id());
                model.setSelectedLowerUom(list.get(i).getL_uom_id());
                model.setCasePrice(safe(list.get(i).getH_uom_price()));
                model.setPiecePrice(safe(list.get(i).getL_uom_price()));
                model.setLowerUpc(list.get(i).getH_uom_upc());
                model.setHigherUpc(list.get(i).getL_uom_upc());
                model.setHigherUpc(list.get(i).getL_uom_upc());
                //model.setItmImage(list.get(i).getPrdImage());
                model.setIndex(i);
                collection_details.add(model);

            }
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            collection_draftItemsAdapter.notifyDataSetChanged();

            priceCalculation();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }
    private String safe(String value) {
        return (value == null || value.trim().isEmpty()) ? "0" : value;
    }

    private void orderfg()
    {
        try {
            RecalculateSalesOrder();
            RecalculateSalesOrderForPromInvoice();

            /////////////////////////////
            //QualificationDetails start
            ArrayList<QualificationQtyDataModel> Qualmodel = new ArrayList<>();
            Qual_list.clear();
            Qual_list = QualificationQtyTableAdapter.getAllQualDetails();
            for (int i = 0; i < Qual_list.size(); i++) {
                QualificationQtyDataModel Quallist = new QualificationQtyDataModel();
                Quallist.setCld_clr_id(String.valueOf(pKey));
                Quallist.setPrm_ID(Qual_list.get(i).getPrm_ID());
                Quallist.setItm_ID(Qual_list.get(i).getItm_ID());
                Quallist.setTotQty(Qual_list.get(i).getTotQty());
                Quallist.setCsQty(Qual_list.get(i).getCsQty());
                Quallist.setPcQty(Qual_list.get(i).getPcQty());
                Qualmodel.add(Quallist);
            }
            if (Qual_list.size() > 0) {
                PromotionDetailQualificationTableAdapter.insertAllQualificationItems(Qualmodel);
            }
            //QualificationDetails end

            //AssignmentDetails FG start
            ArrayList<AssignmentQtyDataModel> Assignmodel = new ArrayList<>();
            Assign_list.clear();
            Assign_list = AssignmentQtyTableAdapter.getAllAssignDetails();
            for (int i = 0; i < Assign_list.size(); i++) {
                AssignmentQtyDataModel Assignlist = new AssignmentQtyDataModel();
                Assignlist.setCld_clr_id(String.valueOf(pKey));
                Assignlist.setPrm_ID(Assign_list.get(i).getPrm_ID());
                Assignlist.setItm_ID(Assign_list.get(i).getItm_ID());
                Assignlist.setTotQty(Assign_list.get(i).getTotQty());
                Assignlist.setCsQty(Assign_list.get(i).getCsQty());
                Assignlist.setPcQty(Assign_list.get(i).getPcQty());
                Assignlist.setPrm_Type(Assign_list.get(i).getPrm_Type());
                Assignlist.setDisc_value(Assign_list.get(i).getDisc_value());
                Assignlist.setDisc_amt(Assign_list.get(i).getDisc_amt());
                Assignmodel.add(Assignlist);
            }
            if (Assign_list.size() > 0) {
                PromotionDetailAssignmentTableAdapter.insertAllPromotionDetailAssignmentItems(Assignmodel);
            }
            //AssignmentDetails FG End

            //AssignmentDetails Lineitem start
            ArrayList<AssignmentQtyDataModel> lineitemmodel = new ArrayList<>();
            LineItem_list.clear();
            LineItem_list = LineItemDiscTableAdapter.getAllAssignDetails();
            for (int i = 0; i < LineItem_list.size(); i++) {
                AssignmentQtyDataModel Assignlist = new AssignmentQtyDataModel();
                Assignlist.setCld_clr_id(String.valueOf(pKey));
                Assignlist.setPrm_ID(LineItem_list.get(i).getPrm_ID());
                Assignlist.setItm_ID(LineItem_list.get(i).getItm_ID());
                Assignlist.setTotQty(LineItem_list.get(i).getTotQty());
                Assignlist.setCsQty(LineItem_list.get(i).getCsQty());
                Assignlist.setPcQty(LineItem_list.get(i).getPcQty());
                Assignlist.setPrm_Type(LineItem_list.get(i).getPrm_Type());
                Assignlist.setDisc_value(String.valueOf(LineItem_list.get(i).getDiscvalue()));
                Assignlist.setDisc_amt(String.valueOf(LineItem_list.get(i).getDisc()));
                lineitemmodel.add(Assignlist);
            }
            if (LineItem_list.size() > 0) {
                PromotionDetailAssignmentTableAdapter.insertAllPromotionDetailAssignmentItems(lineitemmodel);
            }

            //FGValue
            ArrayList<FGValueDataModel> FGValuemodel = new ArrayList<>();
            FGValue_list.clear();
            FGValue_list = FGValueTempTableAdapter.getAllAssignDetails();
            for (int i = 0; i < FGValue_list.size(); i++) {
                FGValueDataModel FgValuelist = new FGValueDataModel();
                FgValuelist.setSal_ID(String.valueOf(pKey));
                FgValuelist.setPrm_ID(FGValue_list.get(i).getPrm_ID());
                FgValuelist.setCus_ID(FGValue_list.get(i).getCus_ID());
                FgValuelist.setTotal_value(FGValue_list.get(i).getTotal_value());
                FgValuelist.setRemaining_value(FGValue_list.get(i).getRemaining_value());
                FGValuemodel.add(FgValuelist);
            }
            if (FGValue_list.size() > 0) {
                FGValueTableAdapter.insertLineItemDisc(FGValuemodel);
            }
            //    FGValueTempTableAdapter.deletePromoRangeData();


            ArrayList<SalesOrderDetailsDataModel> model = new ArrayList<>();
            AssgnQtyArray.clear();
            AssgnQtyArray = AssignmentQtyTableAdapter.getPromotionItemsQty();
            for (int i = 0; i < AssgnQtyArray.size(); i++) {
                SalesOrderDetailsDataModel list = new SalesOrderDetailsDataModel();
                list.setCld_clr_id(transaction_id);
                list.setCld_itm_id(AssgnQtyArray.get(i).getItm_ID());
                list.setCasePrice("0");
                list.setType("FG");

                list.setPiecePrice("0");

                list.setLineTotal("0");
                list.setOdd_TotalQty(AssgnQtyArray.get(i).getTotQty());
                list.setVatPercent("0");
                list.setDiscount(0.0);
                list.setCatId("1");
                list.setSubCatId("1");
                list.setH_uom_qty(String.valueOf(AssgnQtyArray.get(i).getCsQty()));
                list.setL_uom_qty(String.valueOf(AssgnQtyArray.get(i).getPcQty()));
                list.setH_uom_upc(String.valueOf(AssgnQtyArray.get(i).getHuomupc()));
                list.setL_uom_upc(String.valueOf(AssgnQtyArray.get(i).getLuomupc()));
                list.setH_uom_id(String.valueOf(AssgnQtyArray.get(i).getHuomid()));
                list.setL_uom_id(String.valueOf(AssgnQtyArray.get(i).getLuomid()));
                list.setStdCasePiece(RouteItemsSelUOMTableAdapter.getUomPrice(AssgnQtyArray.get(i).getItm_ID(), AssgnQtyArray.get(i).getHuomid()));
                list.setStdPiecePrice(RouteItemsSelUOMTableAdapter.getUomPrice(AssgnQtyArray.get(i).getItm_ID(), AssgnQtyArray.get(i).getLuomid()));
                list.setSellingCasePrice("0");
                list.setSellingPiecePrice("0");
                list.setH_uom_price("0.00");
                list.setL_uom_price("0.00");
                //list.setUpc(String.valueOf(upc));
                model.add(list);

            }
            SalesOrderDetailTableAdapter.insertAllNewCollectionReqDetails(model);
            Assign_list_temp.clear();
            Assign_list_temp = AssignmentQtyTableAdapter.getPromotionItemsQtyNew();
            for (int j = 0; j < Assign_list_temp.size(); j++) {

                //ArrayList<SalesDetailDataModel> datatemp=SalesTransactionDetailTableAdapter.getfgqtybyitemid(Assign_list_temp.get(i).getItm_ID());
                //for (int a = 0; a < datatemp.size(); a++) {
                int prmqty = Integer.parseInt(Assign_list_temp.get(j).getTotQty());
                String loweruomid = RouteItemsSelUOMTableAdapter.getMinUpcIdNew(Assign_list_temp.get(j).getItm_ID());
                // SalesTransactionDetailTableAdapter.updateQtyWithprmdatanew(Assign_list_temp.get(j).getItm_ID(), "FG", prmqty, loweruomid);
                SalesOrderDetailTableAdapter.updateQtyWithprmdatanew(Assign_list_temp.get(j).getItm_ID(), "FG", prmqty, loweruomid);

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
    protected void onResume() {
        super.onResume();
//        progressBar.setCancelable(false);
//        progressBar.show();
        //getEditSalesOrderDetailsData();
//        if (called==0) {
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                // loadItemMasterData();
                //filteredData();
            }
        }, 1);

//        }
    }
    @Override
    public void onBackPressed() {
        FilterTableAdapter.clearAllFiltersForPage("collection");
        SalesOrderDetailTableAdapter.deletetrxndetail();
        Intent intent = new Intent(CollectionSummaryActivity.this, CollectionDetailActivity.class);
        intent.putExtra("customer_id", customer_id);
        intent.putExtra("header_id", header_id);
        intent.putExtra("transaction_id", transaction_id);
//            intent.putExtra("transaction_id", header_id);
        intent.putExtra("payment_type", payment_type);
//        isPage = "newedit";
        intent.putExtra("isPage", isPage);
        intent.putExtra("remarks", comments);
        intent.putExtra("Type", Type);
        intent.putExtra("pKey", pKey);
        if (isPage.equals("recent")) {
            intent.putExtra("ordNumber",ordNumber);
        } else {
            intent.putExtra("orderNumber",orderNumber);
        }

        startActivity(intent);
        finish();
    }

    BroadcastReceiver broadcast_reciever = new BroadcastReceiver() {
        @Override
        public void onReceive(Context arg0, Intent intent) {
            String action = intent.getAction();
            if (action.equals("order")) {
                finish();
//                String Comment, isPage, date, pKey,transactionId,collectionNumber1,customerId;
//                String Index;
//                Comment = intent.getStringExtra("Comment");
//                isPage = intent.getStringExtra("isPage");
//                date = intent.getStringExtra("date");
//                pKey = intent.getStringExtra("pKey");
//                transactionId = intent.getStringExtra("transaction_id");
//                collectionNumber1 = intent.getStringExtra("collectionNumber");
//                customerId = intent.getStringExtra("customer_id");
////                called = 1;
//                Bitmap signatureBitmap = null;
//                byte[] byteArray = intent.getByteArrayExtra("signature");
//                if (byteArray != null) {
//                    signatureBitmap = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
//                    // Now you have the signature bitmap to use in this activity
//                    // Do whatever you want with the signatureBitmap
//                }else {
//
//                }
//                saveToDb(Comment, isPage, date, pKey,signatureBitmap);

//                saveToDb(Comment, isPage, date,signatureBitmap,transactionId,collectionNumber1,customerId);
            }

        }
    };

    private void getIntentValues() {
        if (getIntent().hasExtra("isPage")) {
            isPage = getIntent().getStringExtra("isPage");
            pKey = getIntent().getStringExtra("pKey");
            List = getIntent().getStringExtra("transaction_id");
            remarks = getIntent().getStringExtra("remarks");
            customer_id = getIntent().getStringExtra("customer_id");
            Type = getIntent().getStringExtra("Type");
            transaction_id = getIntent().getStringExtra("transaction_id");
            payment_type = getIntent().getStringExtra("payment_type");
            header_id = getIntent().getStringExtra("header_id");
            orderNumber = getIntent().getStringExtra("orderNumber");
            ordNumber = getIntent().getStringExtra("ordNumber");
            approval_header_id = getIntent().getStringExtra("approval_header_id");
        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        isPage = savedInstanceState.getString("isPage");
        pKey = savedInstanceState.getString("pKey");
        List = savedInstanceState.getString("List");
        remarks = savedInstanceState.getString("remarks");
        customer_id = savedInstanceState.getString("customer_id");
        payment_type = savedInstanceState.getString("payment_type");
        Type = savedInstanceState.getString("Type");
        transaction_id = savedInstanceState.getString("transaction_id");
        header_id = savedInstanceState.getString("header_id");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("isPage", isPage);
        outState.putString("pKey", pKey);
        outState.putString("List", List);
        outState.putString("remarks", remarks);
        outState.putString("Type", Type);
        outState.putString("payment_type", payment_type);
        outState.putString("transaction_id", transaction_id);
        outState.putString("header_id", header_id);
    }
    private void priceCalculation() {
        try {
            double subTotal = 0.00;
            double vatPercent = 0.00;
            ArrayList<SalesOrderDetailsDataModel> list = new ArrayList<>();
//        list = TemporaryOrderRequestTableAdapter.getNewCollectionDetails();
//        if(list.size()>0) {
//            for (int i = 0; i < list.size(); i++) {
//                double lineTotal = 0.00;
//                try {
//                    lineTotal = (Double.parseDouble(list.get(i).getH_uom_qty()) * Double.parseDouble(list.get(i).getH_uom_price())) +
//                            (Double.parseDouble(list.get(i).getL_uom_qty()) * Double.parseDouble(list.get(i).getL_uom_price()))
//                    -list.get(i).getDiscount();
//                } catch (Exception ex) {
//
//                }
//                subTotal = subTotal + lineTotal;
//                if (list.get(i).getIsVatEnabled().equals("Y")) {
//                    double vat = 0.00;
//                    try {
//                        vat = (Double.parseDouble(list.get(i).getVatPercent()) / 100) * lineTotal;
//                    } catch (Exception ex) {
//
//                    }
//                    vatPercent = vatPercent + vat;
//                }
//            }
//        }
//        else {
            for (int i = 0; i < collection_details.size(); i++) {
                double lineTotal = 0.00;
                double discnew1 = 0.00;
                try {


                    //lineTotal = ((Double.parseDouble(collection_details.get(i).getCaseQty()) * Double.parseDouble(collection_details.get(i).getCasePrice())) +
                    //        (Double.parseDouble(collection_details.get(i).getPieceQty()) *
                    //                Double.parseDouble(collection_details.get(i).getPiecePrice())
                    //        ))-collection_details.get(i).getDiscount();

                    lineTotal = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",
                            (Double.parseDouble(collection_details.get(i).getCaseQty()) * Double.parseDouble(collection_details.get(i).getCasePrice())) +
                                    (Double.parseDouble(collection_details.get(i).getPieceQty()) * Double.parseDouble(collection_details.get(i).getPiecePrice()))));

                    discnew1 = collection_details.get(i).getDiscount();
                } catch (Exception ex) {

                }
                //double lineTotal = 0.00;

                subTotal = subTotal + lineTotal;
                //if (collection_details.get(i).getIsVatEnabled().equals("Y")) {
                double vat = 0.00;
                try {


                    //vat = (Double.parseDouble(collection_details.get(i).getVatPercent()) / 100) * lineTotal;
                    vat = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",
                            (Double.parseDouble(collection_details.get(i).getVatPercent()) / 100) * (lineTotal - discnew1)));

                } catch (Exception ex) {

                }


                vatPercent = vatPercent + vat;
                //}
//            Double tot = Double.parseDouble(collection_details.get(i).getCaseQty()) * Double.parseDouble(collection_details.get(i).getCasePrice());
            }
//
//        }


            if (isPage.equals("freeSample")) {
                tvSubTotal.setText("0.00");
                stvSubTotal = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal) + " ");
                tvVat.setText("0.00");
                stvVat = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vatPercent) + " ");
                tvTotalAmount.setText("0.00");
                tot.setText("0.00");
                String s = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (subTotal - DiscNew) + vatPercent);
                d = Double.parseDouble(s);
                vatDisc.setText("0.00");
                tvTotalAmountValue.setText("0.00");
                stvTotalAmountValue = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (subTotal - DiscNew) + vatPercent) + " ");

            } else {
                tvSubTotal.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal) + " ");
                stvSubTotal = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal) + " ");
//        tvSubTotal.setText(newVal);
                tvVat.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vatPercent) + " ");
                stvVat = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vatPercent) + " ");
                tvTotalAmount.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (subTotal - DiscNew) + vatPercent) + " ");
                tot.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (subTotal - DiscNew) + vatPercent) + " ");
                String s = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (subTotal - DiscNew) + vatPercent);
                d = Double.parseDouble(s);
                vatDisc.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", DiscNew) + " ");
                // stvTotalAmount=(StartEndDayProcessSharedPref.getCurrency()+" "+String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", subTotal + vatPercent) + " ");
                tvTotalAmountValue.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (subTotal - DiscNew) + vatPercent) + " ");
                stvTotalAmountValue = (String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (subTotal - DiscNew) + vatPercent) + " ");

            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    private void cast() {
        try {
            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            ivMenu = albView.findViewById(R.id.iv_menu);
            ivSearch = findViewById(R.id.iv_search);
            etSearch = findViewById(R.id.tv_search);
            ivClear = findViewById(R.id.iv_clear);
            btnProceed = findViewById(R.id.btn_proceed_collection_detail);
            btnEdit = findViewById(R.id.btn_Quotation_collection_detail);
            vatDisc = findViewById(R.id.tv_vat_disc_collection_Detail);

            tvexpecteddeldate = findViewById(R.id.tv_exp_date_value);
            tot = findViewById(R.id.tv_tot_val_collection_Detail);
            ivFilter = findViewById(R.id.iv_filter_collection_detail);
            ivDot = findViewById(R.id.iv_greendot_collection_detail);
            rl_title = albView.findViewById(R.id.rl_title);

            tvSubTotal = findViewById(R.id.tv_sub_total_val_collection_detail);
            tvLineTotal = findViewById(R.id.tv_line_total);
            tvVat = findViewById(R.id.tv_vat_val_collection_Detail);
            tvTotalAmount = findViewById(R.id.tv_total_val_collection_detail);
            tvTotalAmountValue = findViewById(R.id.tv_total_value_collection_detail);
            tvNoData = findViewById(R.id.tv_nodata_collection_detail);
            rlFilterCollection = findViewById(R.id.rl_filter_collection_detail);
            orderTypeList = new ArrayList<>();
            itemList = new ArrayList<>();
            progressBar = new ProgressBar(this);
            filterBySubCategoryArrayLists = new ArrayList<>();
            filterByCategoryArrayLists = new ArrayList<>();
            new DismissKeyboard(this, findViewById(R.id.const_collection_details));
            if (logFile == null)
                logFile = new LogFile(this);
            categorySpinner = findViewById(R.id.sp_categories);
            subCatSpinner = findViewById(R.id.sp_sub_categories);
            languageManager = new LanguageManager(this);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1) {
            if (resultCode == RESULT_OK) {
                finish();
            }
        }

    }



    private void setCategorySpinner() {
        try {
            categoryList = new ArrayList<>();
            ArrayList<CategoryDataModel> cateList = CategoryTableAdapter.getAllCategoryItems();
            SpinnerDataModel dataModel = new SpinnerDataModel();
            dataModel.setId("0");
            dataModel.setName(getResources().getString(R.string.all_category));
            categoryList.add(dataModel);
            for (int i = 0; i < cateList.size(); i++) {
                SpinnerDataModel data = new SpinnerDataModel();
                data.setId(cateList.get(i).getId());
                if (languageManager.getLang().equals("en")) {
                    data.setName(cateList.get(i).getName());
                } else if (languageManager.getLang().equals("ar")) {
                    data.setName(cateList.get(i).getCatArabicName());
                }
                categoryList.add(data);
            }

            categoryAdapter = new SpinnerAdapter(CollectionSummaryActivity.this, categoryList);
            categorySpinner.setAdapter(categoryAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    private void setsubCatSpinner() {
        try {
            subCatList = new ArrayList<>();
            ArrayList<SubCategoryDataModel> subCateList = SubCategoryTableAdapter.getAllSubCatWithCatID(categoryList.get(categorySpinner.getSelectedItemPosition()).getId());
            SpinnerDataModel dataModel = new SpinnerDataModel();
            dataModel.setId("0");
            dataModel.setName(getResources().getString(R.string.all_Subcategory));
            subCatList.add(dataModel);
            for (int i = 0; i < subCateList.size(); i++) {
                SpinnerDataModel data = new SpinnerDataModel();
                data.setId(subCateList.get(i).getId());
                if (languageManager.getLang().equals("en")) {
                    data.setName(subCateList.get(i).getName());
                } else if (languageManager.getLang().equals("ar")) {
                    data.setName(subCateList.get(i).getSubArabicName());
                }
                subCatList.add(data);
            }

            subCatAdapter = new SpinnerAdapter(CollectionSummaryActivity.this, subCatList);
            subCatSpinner.setAdapter(subCatAdapter);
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


            if (isPage.equals("addNew") || isPage.equals("edit") || isPage.equals("newedit") || isPage.equals("recent") || isPage.equals("suggestedOrder")) {
                tvActivityTitle.setText(getResources().getString(R.string.Order_Request));
                btnProceed.setVisibility(View.VISIBLE);
                // btnEdit.setVisibility(View.VISIBLE);
            } else if (isPage.equals("newCollection")) {
                tvActivityTitle.setText(getResources().getString(R.string.Order_Request));
                ivFilter.setEnabled(false);
                btnProceed.setVisibility(View.GONE);
                //   btnEdit.setVisibility(View.GONE);

            } else if (isPage.equals("draft")) {
                tvActivityTitle.setText(getResources().getString(R.string.Order_Request_Summary));
                //  ivFilter.setEnabled(false);
                btnProceed.setVisibility(View.VISIBLE);
                //  btnEdit.setVisibility(View.GONE);

            } else if (isPage.equals("freeSample")) {
                tvActivityTitle.setText(getResources().getString(R.string.free_sample_order));
                btnProceed.setVisibility(View.VISIBLE);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
        //filter
//        setFilterByCategoryAdapterLayoutManager();
//        dl_filter.setDrawerLockMode(DrawerLayout.LOCK_MODE_LOCKED_CLOSED);
//        setFilterByCategoryAdapterLayoutManager();
//        dl_filter.setDrawerLockMode(DrawerLayout.LOCK_MODE_LOCKED_CLOSED);



    }

//    private void setFilterByCategoryAdapterLayoutManager() {
//        LinearLayoutManager layoutManager = new LinearLayoutManager(getApplicationContext(), LinearLayoutManager.VERTICAL, false);
//        rvFilterByCategory.setLayoutManager(layoutManager);
//        filterByCategoryAdapter = new FilterByCategoryAdapter(this, filterByCategoryArrayLists, filterBySubCategoryArrayLists);
//        rvFilterByCategory.setAdapter(filterByCategoryAdapter);
//    }


    private void initCustomerRecyclerView() {
        try {
            rvItems = findViewById(R.id.rv_items);
            SimpleItemAnimator itemAnimator = (SimpleItemAnimator) rvItems.getItemAnimator();
            itemAnimator.setSupportsChangeAnimations(false);

            layoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
            rvItems.setLayoutManager(layoutManager);
            //rvItems.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
            collection_draftItemsAdapter = new CollectionSummaryAdapter(this, collection_details, isPage);
//        collection_ItemsAdapter = new CollectionDetailAdapter(collection_details, isPage);
            rvItems.setAdapter(collection_draftItemsAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }


    private void clearData() {
        collection_details.clear();
        collection_ItemsAdapter.notifyDataSetChanged();
        //  setCategorySpinner();
    }
    private void clearDataAR() {
        item_list_AR.clear();
    }



    public void RecalculateSalesOrder()
    {
        try{
        item_list.clear();
        item_list = SalesOrderDetailTableAdapter.getSalesOrderDetails(String.valueOf(header_id));
        Double vat = 0.0;
        Double subtotal = 0.0;

        Double total = 0.0;
        df.setRoundingMode(RoundingMode.UP);
        for (int i = 0; i < item_list.size(); i++) {
            Double dis = LineItemDiscTableAdapter.GetLineItemDisc(item_list.get(i).getCld_itm_id());
            SalesOrderDetailTableAdapter.updateDiscount(dis, item_list.get(i).getCld_itm_id());
            String strsubtotal = "0.0";
            String strvat = "0.0";
            //strsubtotal = df.format(Double.parseDouble(item_list.get(i).getLineTotal()) - dis);
            strsubtotal = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(item_list.get(i).getLineTotal()) - dis);
            //strvat=df.format((Double.parseDouble(strsubtotal)*Double.parseDouble(item_list.get(i).getVatPercent()))/100);
            strvat = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(strsubtotal) * Double.parseDouble(item_list.get(i).getVatPercent())) / 100);
            vat = vat + Double.parseDouble(strvat);
            subtotal = subtotal + Double.parseDouble(strsubtotal);
        }
        total = subtotal + vat;
        SalesOrderHeaderTableAdapter.updateHeaderAmount(vat, subtotal, total);
    }
    catch (Exception ex) {
        StackTraceElement element = ex.getStackTrace()[0];
        String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
        String fullMessage = String.valueOf(ex) + "\n" + location;
        showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
    }

    }

    public void RecalculateSalesDetails()
    {
        try {
            Salesitem_list.clear();
            Salesitem_list = SalesTransactionDetailTableAdapter.getSalesDetails("SL");
            Double vat = 0.00;
            Double subtotal = 0.00;

            Double total = 0.00;
            df.setRoundingMode(RoundingMode.UP);
            for (int i = 0; i < Salesitem_list.size(); i++) {
                Double dis = LineItemDiscTableAdapter.GetLineItemDisc(Salesitem_list.get(i).getCld_itm_id());
                SalesTransactionDetailTableAdapter.updateDiscount(dis, Salesitem_list.get(i).getCld_itm_id());
                String strsubtotal = "0.00";
                String strvat = "0.00";
                //strsubtotal = df.format(Double.parseDouble(Salesitem_list.get(i).getLineTotal()) - dis);
                strsubtotal = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(Salesitem_list.get(i).getLineTotal()) - dis);
                //strvat=df.format((Double.parseDouble(strsubtotal)*Double.parseDouble(Salesitem_list.get(i).getVatPercent()))/100);
                strvat = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(strsubtotal) * Double.parseDouble(Salesitem_list.get(i).getVatPercent())) / 100);
                vat = vat + Double.parseDouble(strvat);
                subtotal = subtotal + Double.parseDouble(strsubtotal);
            }
            total = subtotal + vat;
            SalesTransactionHeaderTableAdapter.updateHeaderAmount(vat, subtotal, total);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    public void RecalculateSalesOrderForPromInvoice()
    {
        try {
            item_list.clear();
            item_list = SalesOrderDetailTableAdapter.getSalesOrderDetails(String.valueOf(header_id));
            Double vat = 0.0;
            Double subtotal = 0.0;

            Double total = 0.0;
            df.setRoundingMode(RoundingMode.UP);
            Double Tot = 0.0;

            String promoid = LineItemDiscTableAdapter.GetPromotionID("0");
            String QualItem = "";
            if (promoid != "0") {
                String promoQual = "";
                for (int j = 0; j < pomotionList.size(); j++) {
                    if (pomotionList.get(j).getPrmId().equals(promoid)) {
                        promoQual = pomotionList.get(j).getPromoQualID();
                    }
                }
                PromoQualList.clear();
                PromoQualList.addAll(PromoQualificationTableAdapter.GetAllQualificationItem(promoQual));
            }
            for (int i = 0; i < item_list.size(); i++) {

                for (int j = 0; j < PromoQualList.size(); j++) {
                    if (PromoQualList.get(j).getQld_prd_ID().equals(item_list.get(i).getCld_itm_id())) {
//                    Tot=Tot+Double.parseDouble(df.format(Double.parseDouble(item_list.get(i).getLineTotal()) -
//                            item_list.get(i).getDiscount()));
                        Tot = Tot + Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(item_list.get(i).getLineTotal()) -
                                item_list.get(i).getDiscount()));


                    }
                }

            }
            for (int i = 0; i < item_list.size(); i++) {

                String strsubtotal = "0.0";
                String strvat = "0.0";


                Double invDisc = LineItemDiscTableAdapter.GetLineItemDisc("0");
                Double dis = LineItemDiscTableAdapter.GetLineItemDisc(item_list.get(i).getCld_itm_id());
                //strsubtotal = df.format(Double.parseDouble(item_list.get(i).getLineTotal()) -
                //        item_list.get(i).getDiscount());
                strsubtotal = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(item_list.get(i).getLineTotal()) -
                        item_list.get(i).getDiscount());

                Double dsubtotal = Double.parseDouble(strsubtotal);
                String strnewdisc = "0.00";
                for (int j = 0; j < PromoQualList.size(); j++) {
                    if (PromoQualList.get(j).getQld_prd_ID().equals(item_list.get(i).getCld_itm_id())) {
                        //strnewdisc = df.format((dsubtotal / Tot) * invDisc);
                        strnewdisc = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (dsubtotal / Tot) * invDisc);
                    }
                }
                Double newdis = Double.parseDouble(strnewdisc);
                //String strsubtotalnew = df.format(Double.parseDouble(item_list.get(i).getLineTotal()) -
                //        (newdis+dis));
                String strsubtotalnew = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(item_list.get(i).getLineTotal()) -
                        (newdis + dis));
                SalesOrderDetailTableAdapter.updateDiscount(newdis + dis, item_list.get(i).getCld_itm_id());
                //strvat=df.format((Double.parseDouble(strsubtotalnew)*Double.parseDouble(item_list.get(i).getVatPercent()))/100);
                strvat = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble(strsubtotalnew) * Double.parseDouble(item_list.get(i).getVatPercent())) / 100);
                vat = vat + Double.parseDouble(strvat);
                subtotal = subtotal + Double.parseDouble(strsubtotalnew);
            }
            total = subtotal + vat;
            SalesOrderHeaderTableAdapter.updateHeaderAmount(vat, subtotal, total);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    public void RecalculateSalesDetailsForPromInvoice()
    {
        Salesitem_list.clear();
        Salesitem_list = SalesTransactionDetailTableAdapter.getSalesDetails("SL");
        Double vat=0.0;
        Double subtotal=0.0;

        Double total=0.0;
        df.setRoundingMode(RoundingMode.UP);
        Double Tot=0.0;

        String promoid=LineItemDiscTableAdapter.GetPromotionID("0");
        String QualItem="";
        if(promoid!="0")
        {
            String promoQual="";
            for (int j = 0; j < pomotionList.size(); j++)
            {
                if(pomotionList.get(j).getPrmId().equals(promoid))
                {
                    promoQual=pomotionList.get(j).getPromoQualID();
                }
            }
            PromoQualList.clear();
            PromoQualList.addAll(PromoQualificationTableAdapter.GetAllQualificationItem(promoQual));
        }
        for (int i = 0; i < Salesitem_list.size(); i++) {

            for (int j = 0; j < PromoQualList.size(); j++) {
                if(PromoQualList.get(j).getQld_prd_ID().equals(Salesitem_list.get(i).getCld_itm_id()))
                {
                    //Tot=Tot+Double.parseDouble(df.format(Double.parseDouble(Salesitem_list.get(i).getLineTotal()) -
                    //        Double.parseDouble( Salesitem_list.get(i).getDiscount())));
                    Tot=Tot+Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",Double.parseDouble(Salesitem_list.get(i).getLineTotal()) -
                            Double.parseDouble( Salesitem_list.get(i).getDiscount())));
                }
            }

        }
        for (int i = 0; i < Salesitem_list.size(); i++) {

            String strsubtotal="0.0";
            String strvat="0.0";



            Double invDisc=LineItemDiscTableAdapter.GetLineItemDisc("0");
            if(invDisc>0) {
                Double dis = LineItemDiscTableAdapter.GetLineItemDisc(Salesitem_list.get(i).getCld_itm_id());
                //strsubtotal = df.format(Double.parseDouble(Salesitem_list.get(i).getLineTotal()) -
                //        Double.parseDouble(Salesitem_list.get(i).getDiscount()));
                strsubtotal = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",Double.parseDouble(Salesitem_list.get(i).getLineTotal()) -
                        Double.parseDouble(Salesitem_list.get(i).getDiscount()));
                Double dsubtotal = Double.parseDouble(strsubtotal);
                String strnewdisc = "0.00";
                for (int j = 0; j < PromoQualList.size(); j++) {
                    if (PromoQualList.get(j).getQld_prd_ID().equals(Salesitem_list.get(i).getCld_itm_id())) {
                        //strnewdisc = df.format((dsubtotal / Tot) * invDisc);
                        strnewdisc = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",(dsubtotal / Tot) * invDisc);
                    }
                }
                Double newdis = Double.parseDouble(strnewdisc);
                //String strsubtotalnew = df.format(Double.parseDouble(Salesitem_list.get(i).getLineTotal()) -
                //        (newdis + dis));
                String strsubtotalnew = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",Double.parseDouble(Salesitem_list.get(i).getLineTotal()) -
                        (newdis + dis));
                SalesTransactionDetailTableAdapter.updateDiscount(newdis + dis, Salesitem_list.get(i).getCld_itm_id());
                //strvat = df.format((Double.parseDouble(strsubtotalnew) * Double.parseDouble(Salesitem_list.get(i).getVatPercent())) / 100);
                strvat = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",(Double.parseDouble(strsubtotalnew) * Double.parseDouble(Salesitem_list.get(i).getVatPercent())) / 100);

                vat = vat + Double.parseDouble(strvat);
                subtotal = subtotal + Double.parseDouble(strsubtotalnew);
            }
        }
        if(subtotal>0) {
            total = subtotal + vat;
            SalesTransactionHeaderTableAdapter.updateHeaderAmount(vat, subtotal, total);
        }
    }

    @RequiresApi(api = Build.VERSION_CODES.O)
    private void saveToDb(String Comment, String isPage, String date, String pkey, Bitmap img){
        //CollectionHeaderDataModel chmodel = new CollectionHeaderDataModel();
        //chmodel.setOrd_coll_remarks(Comment);
        //chmodel.setExpectedDate(date);
        String Orderupdatestatus="N";

//            RecalculateSalesOrder();
//            RecalculateSalesOrderForPromInvoice();
        String draftcollectionnumber ="";
        String draftamt ="0.00";
        String ordertype ="";
        if(isPage.equals("draft")) {
            draftcollectionnumber = NewCollectionHeaderTableAdapter.getCollectionNumber(Integer.parseInt(pkey));
            draftamt = NewCollectionHeaderTableAdapter.getCollectionQuotationamt(Integer.parseInt(pkey));

        }
        int pKey = 0;
        SalesOrderHeaderTableAdapter.updateDeliveryDate(Long.parseLong(header_id), date);
        SalesOrderHeaderTableAdapter.updateRemarks(Long.parseLong(header_id), Comment);
        item_header_list = SalesOrderHeaderTableAdapter.getAllSalesOrderHeaderData(header_id);
        cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
        String CustomerpaymentType=cusData.getRcs_CusType();
        String TotalOrderAmount="",paytype="";
        CollectionHeaderDataModel chmodel = new CollectionHeaderDataModel();
        String orderdeliveryheaderid="";
        for (int i = 0; i < item_header_list.size(); i++) {
            chmodel.setTransaction_id(item_header_list.get(i).getTransaction_id());
            //chmodel.setClr_collection_number(item_header_list.get(i).getClr_collection_number());
            if(isPage.equals("draft")) {
                chmodel.setClr_collection_number(draftcollectionnumber);
                if(NewCollectionHeaderTableAdapter.Dataexist(Integer.parseInt(pkey)))
                {
                    Orderupdatestatus="Y";
                }
                NewCollectionHeaderTableAdapter.deleteCollection(Integer.parseInt(pkey));

            }
            else
            {
                chmodel.setClr_collection_number(item_header_list.get(i).getClr_collection_number());
            }
            orderdeliveryheaderid=item_header_list.get(i).getClr_collection_number();
            chmodel.setCus_id(item_header_list.get(i).getCus_id());
            chmodel.setOty_id(item_header_list.get(i).getOty_id());
            chmodel.setOrd_room_no(item_header_list.get(i).getOrd_room_no());
            chmodel.setOrd_coll_remarks(item_header_list.get(i).getOrd_coll_remarks());
            chmodel.setClr_id(item_header_list.get(i).getClr_id());
            chmodel.setRot_ID(item_header_list.get(i).getRot_ID());
            chmodel.setExpectedDate(item_header_list.get(i).getExpectedDate());
            chmodel.setUser_id(item_header_list.get(i).getUser_id());
            chmodel.setVoidFlag(item_header_list.get(i).getVoidFlag());
            chmodel.setMode(item_header_list.get(i).getMode());
            chmodel.setGeoCode(item_header_list.get(i).getGeoCode());
            chmodel.setGeoName(item_header_list.get(i).getGeoName());
            chmodel.setVat(item_header_list.get(i).getVat());
            chmodel.setSubTotal(item_header_list.get(i).getSubTotal());
            chmodel.setTotalAmount(item_header_list.get(i).getTotalAmount());
            chmodel.setPayment_type(item_header_list.get(i).getPayment_type());
            TotalOrderAmount=item_header_list.get(i).getTotalAmount();
            paytype=item_header_list.get(i).getPayment_type();
            chmodel.setCreate_date_time(DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
            chmodel.setCollection_date(DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_1));
            chmodel.setCollection_time(DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_2));
            chmodel.setUpdate_status("N");
            chmodel.setCreate_date(DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            chmodel.setCreated_by(LoginSharedPref.getUsrId());
            chmodel.setKey(item_header_list.get(i).getKey());
            chmodel.setPass(item_header_list.get(i).getPass());
            chmodel.setCreditlimitkey(item_header_list.get(i).getCreditlimitkey());
            chmodel.setCreditlimitpass(item_header_list.get(i).getCreditlimitpass());
            chmodel.setOverridetype(item_header_list.get(i).getOverridetype());
            chmodel.setStatus("Y");
            chmodel.setType(item_header_list.get(i).getType());
            chmodel.setLpoNumber("");
            chmodel.setOrder_update_status(Orderupdatestatus);
            chmodel.setMustSellId(LoginSharedPref.getMustSellId());
            chmodel.setOoa_id(item_header_list.get(i).getOoa_id());
            chmodel.setPch_ID(item_header_list.get(i).getPch_ID());
            chmodel.setMsa_id(item_header_list.get(i).getMsa_id());
            ordertype=item_header_list.get(i).getType();
            if (img != null) {
                // Bitmap img is not null, perform operations here
                ByteArrayOutputStream stream = new ByteArrayOutputStream();
                img.compress(Bitmap.CompressFormat.JPEG, 100, stream);
                byte[] byteArray2 = stream.toByteArray();
                img = null;
                if(byteArray2.length > 0) {
                    String encoded2 = Base64.encodeToString(byteArray2, Base64.DEFAULT);
                    chmodel.setSignature(encoded2);
                }else{
                    chmodel.setSignature("");
                }

            } else {
                chmodel.setSignature("");
            }

        }

        pKey = NewCollectionHeaderTableAdapter.insertNewCollectionHeader(chmodel);
        if(cusData.getEnable_instant_delivery().equals("Y") && LoginSharedPref.getRouteType().equals("OD")) {
            RecentOrderDeliveryHeaderTableAdapter.insertNewCollectionHeader(chmodel);
        }
        if(isPage.equals("draft")) {

        }
        else {

            RouteTableAdapter.UpdateOrdSequence();
        }
        if (pKey > 0) {
            NewCollectionHeaderTableAdapter.Remove(pkey);
            ArrayList<CollectionReqDetailsDataModel> model = new ArrayList<>();
            long headerkey = SalesOrderHeaderTableAdapter.GetSalesHeaderID(header_id);
            item_list.clear();
            item_list = SalesOrderDetailTableAdapter.getSalesOrderDetails(String.valueOf(header_id));
            for (int i = 0; i < item_list.size(); i++) {
                //     SalesDetailDataModel model = new SalesDetailDataModel ();
                CollectionReqDetailsDataModel list = new CollectionReqDetailsDataModel();
                list.setCld_clr_id(String.valueOf(pKey));
                list.setCld_itm_id(item_list.get(i).getCld_itm_id());
                list.setCasePrice(item_list.get(i).getH_uom_price());
                list.setType(item_list.get(i).getType());
                list.setPiecePrice(item_list.get(i).getL_uom_price());
                list.setCaseQty(item_list.get(i).getH_uom_qty());
                list.setPieceQty(item_list.get(i).getL_uom_qty());
                list.setHigherUpc(item_list.get(i).getH_uom_upc());
                list.setLowerUpc(item_list.get(i).getL_uom_upc());
                list.setSelectedHigherUom(item_list.get(i).getH_uom_id());
                list.setSelectedLowerUom(item_list.get(i).getL_uom_id());
                list.setLineTotal(item_list.get(i).getLineTotal());
                //Double dis=LineItemDiscTableAdapter.GetLineItemDisc(item_list.get(i).getCld_itm_id());
                list.setDiscount(item_list.get(i).getDiscount());
                list.setOdd_TotalQty(item_list.get(i).getOdd_TotalQty());
                list.setVatPercent(item_list.get(i).getVatPercent());
                Double tot = Double.parseDouble(item_list.get(i).getLineTotal());
                Double discamt =0.00;
                discamt = item_list.get(i).getDiscount();
                tot=tot-discamt;
                Double vatper = Double.parseDouble(item_list.get(i).getVatPercent());
                Double vat = tot * vatper / 100;
                list.setVat_amt(Double.parseDouble(String.format(Locale.US, "%.2f", vat)));
                list.setUpc(item_list.get(i).getUpc());
                list.setStdCasePiece(RouteItemsSelUOMTableAdapter.getUomPrice(item_list.get(i).getCld_itm_id(), item_list.get(i).getH_uom_id()));
                list.setStdPiecePrice(RouteItemsSelUOMTableAdapter.getUomPrice(item_list.get(i).getCld_itm_id(), item_list.get(i).getL_uom_id()));
                list.setSellingCasePrice(item_list.get(i).getH_uom_price());
                list.setSellingPiecePrice(item_list.get(i).getL_uom_price());
                list.setHigherSpclPriceId(item_list.get(i).getHigherSpclPriceId());
                list.setLowerSpclPriceId(item_list.get(i).getLowerSpclPriceId());
                model.add(list);
            }

            //AssignmentQtyTableAdapter.GetCaseQty(pomotionList.get(i).getPrmId(),pomotionList.get(i).getPromoAssignID(),ItmCode);
//                AssgnQtyArray.clear();
//                AssgnQtyArray = AssignmentQtyTableAdapter.getPromotionItemsQty();
//                for (int i = 0; i < AssgnQtyArray.size(); i++) {
//                    CollectionReqDetailsDataModel list = new CollectionReqDetailsDataModel();
//                    list.setCld_clr_id(String.valueOf(pKey));
//                    list.setCld_itm_id(AssgnQtyArray.get(i).getItm_ID());
//                    list.setCasePrice("0");
//                    list.setType("FG");
//                    list.setPiecePrice("0");
//
//                    list.setLineTotal("0");
//                    list.setOdd_TotalQty(AssgnQtyArray.get(i).getTotQty());
//                    list.setVatPercent("0");
//                    list.setDiscount(0.0);
//
//                    list.setCaseQty(String.valueOf(AssgnQtyArray.get(i).getCsQty()));
//                    list.setPieceQty(String.valueOf(AssgnQtyArray.get(i).getPcQty()));
//                    list.setHigherUpc(String.valueOf(AssgnQtyArray.get(i).getHuomupc()));
//                    list.setLowerUpc(String.valueOf(AssgnQtyArray.get(i).getLuomupc()));
//                    list.setSelectedHigherUom(String.valueOf(AssgnQtyArray.get(i).getHuomid()));
//                    list.setSelectedLowerUom(String.valueOf(AssgnQtyArray.get(i).getLuomid()));
//                    list.setStdCasePiece(RouteItemsSelUOMTableAdapter.getUomPrice(AssgnQtyArray.get(i).getItm_ID(), AssgnQtyArray.get(i).getHuomid()));
//                    list.setStdPiecePrice(RouteItemsSelUOMTableAdapter.getUomPrice(AssgnQtyArray.get(i).getItm_ID(), AssgnQtyArray.get(i).getLuomid()));
//                    list.setSellingCasePrice("0");
//                    list.setSellingPiecePrice("0");
//                    //list.setUpc(String.valueOf(upc));
//                    model.add(list);
//                }

            /////////////////////////////
            //QualificationDetails start
            ArrayList<QualificationQtyDataModel> Qualmodel = new ArrayList<>();
            Qual_list.clear();
            Qual_list = QualificationQtyTableAdapter.getAllQualDetails();
            for (int i = 0; i < Qual_list.size(); i++) {
                QualificationQtyDataModel Quallist = new QualificationQtyDataModel();
                Quallist.setCld_clr_id(String.valueOf(pKey));
                Quallist.setPrm_ID(Qual_list.get(i).getPrm_ID());
                Quallist.setItm_ID(Qual_list.get(i).getItm_ID());
                Quallist.setTotQty(Qual_list.get(i).getTotQty());
                Quallist.setCsQty(Qual_list.get(i).getCsQty());
                Quallist.setPcQty(Qual_list.get(i).getPcQty());
                Qualmodel.add(Quallist);
            }
            if( Qual_list.size()>0) {
                PromotionDetailQualificationTableAdapter.insertAllQualificationItems(Qualmodel);
            }
            //QualificationDetails end

            //AssignmentDetails FG start
            ArrayList<AssignmentQtyDataModel> Assignmodel = new ArrayList<>();
            Assign_list.clear();
            Assign_list = AssignmentQtyTableAdapter.getAllAssignDetails();
            for (int i = 0; i < Assign_list.size(); i++) {
                AssignmentQtyDataModel Assignlist = new AssignmentQtyDataModel();
                Assignlist.setCld_clr_id(String.valueOf(pKey));
                Assignlist.setPrm_ID(Assign_list.get(i).getPrm_ID());
                Assignlist.setItm_ID(Assign_list.get(i).getItm_ID());
                Assignlist.setTotQty(Assign_list.get(i).getTotQty());
                Assignlist.setCsQty(Assign_list.get(i).getCsQty());
                Assignlist.setPcQty(Assign_list.get(i).getPcQty());
                Assignlist.setPrm_Type(Assign_list.get(i).getPrm_Type());
                Assignlist.setDisc_value(Assign_list.get(i).getDisc_value());
                Assignlist.setDisc_amt(Assign_list.get(i).getDisc_amt());
                Assignmodel.add(Assignlist);
            }
            if( Assign_list.size()>0) {
                PromotionDetailAssignmentTableAdapter.insertAllPromotionDetailAssignmentItems(Assignmodel);
            }
            //AssignmentDetails FG End

            //AssignmentDetails Lineitem start
            ArrayList<AssignmentQtyDataModel> lineitemmodel = new ArrayList<>();
            LineItem_list.clear();
            LineItem_list = LineItemDiscTableAdapter.getAllAssignDetails();
            for (int i = 0; i < LineItem_list.size(); i++) {
                AssignmentQtyDataModel Assignlist = new AssignmentQtyDataModel();
                Assignlist.setCld_clr_id(String.valueOf(pKey));
                Assignlist.setPrm_ID(LineItem_list.get(i).getPrm_ID());
                Assignlist.setItm_ID(LineItem_list.get(i).getItm_ID());
                Assignlist.setTotQty(LineItem_list.get(i).getTotQty());
                Assignlist.setCsQty(LineItem_list.get(i).getCsQty());
                Assignlist.setPcQty(LineItem_list.get(i).getPcQty());
                Assignlist.setPrm_Type(LineItem_list.get(i).getPrm_Type());
                Assignlist.setDisc_value(String.valueOf(LineItem_list.get(i).getDiscvalue()));
                Assignlist.setDisc_amt(String.valueOf(LineItem_list.get(i).getDisc()));
                lineitemmodel.add(Assignlist);
            }
            if( LineItem_list.size()>0) {
                PromotionDetailAssignmentTableAdapter.insertAllPromotionDetailAssignmentItems(lineitemmodel);
            }
            //AssignmentDetails Lineitem End



            //FGValue
            ArrayList<FGValueDataModel> FGValuemodel = new ArrayList<>();
            FGValue_list.clear();
            FGValue_list = FGValueTempTableAdapter.getAllAssignDetails();
            for (int i = 0; i < FGValue_list.size(); i++) {
                FGValueDataModel FgValuelist = new FGValueDataModel();
                FgValuelist.setSal_ID(String.valueOf(pKey));
                FgValuelist.setPrm_ID(FGValue_list.get(i).getPrm_ID());
                FgValuelist.setCus_ID(FGValue_list.get(i).getCus_ID());
                FgValuelist.setTotal_value(FGValue_list.get(i).getTotal_value());
                FgValuelist.setRemaining_value(FGValue_list.get(i).getRemaining_value());
                FGValuemodel.add(FgValuelist);
            }
            if (FGValue_list.size() > 0) {
                FGValueTableAdapter.insertLineItemDisc(FGValuemodel);
            }
          //  FGValueTempTableAdapter.deletePromoRangeData();


            NewCollectionDetailTableAdapter.insertAllNewCollectionReqDetails(model);
            if(cusData.getEnable_instant_delivery().equals("Y") && LoginSharedPref.getRouteType().equals("OD")) {

                RecentOrderDeliveryDetailTableAdapter.insertAllNewCollectionReqDetails(model, orderdeliveryheaderid);
            }

//                if(cusData.getRcs_CusType().equals("CR"))
//                {
//                    CustomerTableAdapter.updateUsedOrderCreditAmt(customer_id,TotalOrderAmount);
//                }

            if(paytype.equals("CR"))
            {
                if(ordertype.equals("D")) {

                    CusOrderAmtTableAdapter.updateQuotationAmount(customer_id, Double.parseDouble(TotalOrderAmount)-Double.parseDouble(draftamt));
                }
                else {
                    CusOrderAmtTableAdapter.updateOrderAmount(customer_id, Double.parseDouble(TotalOrderAmount));
                    if(isPage.equals("draft")) {
                        CusOrderAmtTableAdapter.updateQuotationAmountReduce(customer_id, Double.parseDouble(draftamt));
                    }
                }
            }

            SalesOrderHeaderTableAdapter.deletetrxnhdr();
            SalesOrderDetailTableAdapter.deletetrxndetail();
            AssignmentQtyTableAdapter.deletetempAssignmentData();
            LineItemDiscTableAdapter.deletePromoRangeData();
            QualificationQtyTableAdapter.deletetempAssignmentData();


            // Toast.makeText(this, "Order Request added successfully", Toast.LENGTH_SHORT).show();
            if(LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")){
                new CustomAlertDialogOld.Builder()
                        .with(this)
                        .setTitle(getResources().getString(R.string.alert))
                        // .setDescription(getResources().getString(R.string.Do_you_want_to_share))
                        .setDescription(getResources().getString(R.string.Order_created_successfully_Do_you_want_to_share))
                        .setPositiveButtonText(getResources().getString(R.string.yes))
                        .setNegativeButtonText(getResources().getString(R.string.no))
                        .setTag("share")
                        .setSupplementValues(new String[]{String.valueOf(pKey), customer_id})
                        .setListener(this)
                        .isCancelable(false)
                        .show();
            }
            else{
                new CustomAlertDialogOld.Builder()
                        .with(this)
                        .setTitle(getResources().getString(R.string.alert))
                        // .setDescription(getResources().getString(R.string.Do_you_want_to_share))
                        .setDescription(getResources().getString(R.string.Order_created_successfully_Do_you_want_to_Print))
                        .setPositiveButtonText(getResources().getString(R.string.yes))
                        .setNegativeButtonText(getResources().getString(R.string.no))
                        .setTag("share")
                        .setSupplementValues(new String[]{String.valueOf(pKey), customer_id})
                        .setListener(this)
                        .isCancelable(false)
                        .show();
            }

            //finish();
        }


    }

    @Override
    public void PlusPressed(int pos) {

    }

    @RequiresApi(api = Build.VERSION_CODES.O)
    @Override
    public void SaveData(String Comment, String isPage, String date,String pkey) {
        try {
            //CollectionHeaderDataModel chmodel = new CollectionHeaderDataModel();
            //chmodel.setOrd_coll_remarks(Comment);
            //chmodel.setExpectedDate(date);
            String Orderupdatestatus = "N";

            RecalculateSalesOrder();
            RecalculateSalesOrderForPromInvoice();
            String draftcollectionnumber = "";
            String draftamt = "0.00";
            String ordertype = "";
            if (isPage.equals("draft")) {
                draftcollectionnumber = NewCollectionHeaderTableAdapter.getCollectionNumber(Integer.parseInt(pkey));
                draftamt = NewCollectionHeaderTableAdapter.getCollectionQuotationamt(Integer.parseInt(pkey));

            }
            int pKey = 0;
            SalesOrderHeaderTableAdapter.updateDeliveryDate(Long.parseLong(header_id), date);
            SalesOrderHeaderTableAdapter.updateRemarks(Long.parseLong(header_id), Comment);
            item_header_list = SalesOrderHeaderTableAdapter.getAllSalesOrderHeaderData(header_id);
            cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
            String CustomerpaymentType = cusData.getRcs_CusType();
            String TotalOrderAmount = "", paytype = "";
            CollectionHeaderDataModel chmodel = new CollectionHeaderDataModel();
            String orderdeliveryheaderid = "";
            for (int i = 0; i < item_header_list.size(); i++) {
                chmodel.setTransaction_id(item_header_list.get(i).getTransaction_id());
                //chmodel.setClr_collection_number(item_header_list.get(i).getClr_collection_number());
                if (isPage.equals("draft")) {
                    chmodel.setClr_collection_number(draftcollectionnumber);
                    if (NewCollectionHeaderTableAdapter.Dataexist(Integer.parseInt(pkey))) {
                        Orderupdatestatus = "Y";
                    }
                    NewCollectionHeaderTableAdapter.deleteCollection(Integer.parseInt(pkey));

                } else {
                    chmodel.setClr_collection_number(item_header_list.get(i).getClr_collection_number());
                }
                orderdeliveryheaderid = item_header_list.get(i).getClr_collection_number();
                chmodel.setCus_id(item_header_list.get(i).getCus_id());
                chmodel.setOty_id(item_header_list.get(i).getOty_id());
                chmodel.setOrd_room_no(item_header_list.get(i).getOrd_room_no());
                chmodel.setOrd_coll_remarks(item_header_list.get(i).getOrd_coll_remarks());
                chmodel.setClr_id(item_header_list.get(i).getClr_id());
                chmodel.setRot_ID(item_header_list.get(i).getRot_ID());
                chmodel.setExpectedDate(item_header_list.get(i).getExpectedDate());
                chmodel.setUser_id(item_header_list.get(i).getUser_id());
                chmodel.setVoidFlag(item_header_list.get(i).getVoidFlag());
                chmodel.setMode(item_header_list.get(i).getMode());
                chmodel.setGeoCode(item_header_list.get(i).getGeoCode());
                chmodel.setGeoName(item_header_list.get(i).getGeoName());
//                chmodel.setVat(item_header_list.get(i).getVat());
                chmodel.setVat(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(item_header_list.get(i).getVat())));
//                chmodel.setSubTotal(item_header_list.get(i).getSubTotal());
//                chmodel.setTotalAmount(item_header_list.get(i).getTotalAmount());
                chmodel.setSubTotal(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(item_header_list.get(i).getSubTotal())));
                chmodel.setTotalAmount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(item_header_list.get(i).getTotalAmount())));
                chmodel.setPayment_type(item_header_list.get(i).getPayment_type());
                TotalOrderAmount = item_header_list.get(i).getTotalAmount();
                paytype = item_header_list.get(i).getPayment_type();
                chmodel.setCreate_date_time(DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
                chmodel.setCollection_date(DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_1));
                chmodel.setCollection_time(DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_2));
                chmodel.setUpdate_status("N");
                chmodel.setCreate_date(DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
                chmodel.setCreated_by(LoginSharedPref.getUsrId());
                chmodel.setKey(item_header_list.get(i).getKey());
                chmodel.setPass(item_header_list.get(i).getPass());
                chmodel.setCreditlimitkey(item_header_list.get(i).getCreditlimitkey());
                chmodel.setCreditlimitpass(item_header_list.get(i).getCreditlimitpass());
                chmodel.setOverridetype(item_header_list.get(i).getOverridetype());
                chmodel.setStatus("Y");
                chmodel.setType(item_header_list.get(i).getType());
                chmodel.setLpoNumber("");
                chmodel.setOrder_update_status(Orderupdatestatus);
                chmodel.setMustSellId(LoginSharedPref.getMustSellId());
                chmodel.setOoa_id(item_header_list.get(i).getOoa_id());
                ordertype = item_header_list.get(i).getType();
                chmodel.setPch_ID(item_header_list.get(i).getPch_ID());
                chmodel.setMsa_id(item_header_list.get(i).getMsa_id());

            }
            pKey = NewCollectionHeaderTableAdapter.insertNewCollectionHeader(chmodel);
            if (cusData.getEnable_instant_delivery().equals("Y") && LoginSharedPref.getRouteType().equals("OD")) {

                RecentOrderDeliveryHeaderTableAdapter.insertNewCollectionHeader(chmodel);
            }
            if (isPage.equals("draft")) {

            } else {

                RouteTableAdapter.UpdateOrdSequence();
            }
            if (pKey > 0) {
                NewCollectionHeaderTableAdapter.Remove(pkey);
                ArrayList<CollectionReqDetailsDataModel> model = new ArrayList<>();
                long headerkey = SalesOrderHeaderTableAdapter.GetSalesHeaderID(header_id);
                item_list.clear();
                item_list = SalesOrderDetailTableAdapter.getSalesOrderDetails(String.valueOf(header_id));
                for (int i = 0; i < item_list.size(); i++) {
                    //     SalesDetailDataModel model = new SalesDetailDataModel ();
                    CollectionReqDetailsDataModel list = new CollectionReqDetailsDataModel();
                    list.setCld_clr_id(String.valueOf(pKey));
                    list.setCld_itm_id(item_list.get(i).getCld_itm_id());
                    list.setCasePrice(item_list.get(i).getH_uom_price());
                    if (isPage.equals("freeSample")) {
                        list.setType("FG");
                    } else {
                        list.setType("OR");
                    }
                    list.setPiecePrice(item_list.get(i).getL_uom_price());
                    list.setCaseQty(item_list.get(i).getH_uom_qty());
                    list.setPieceQty(item_list.get(i).getL_uom_qty());
                    list.setHigherUpc(item_list.get(i).getH_uom_upc());
                    list.setLowerUpc(item_list.get(i).getL_uom_upc());
                    list.setSelectedHigherUom(item_list.get(i).getH_uom_id());
                    list.setSelectedLowerUom(item_list.get(i).getL_uom_id());
//                    list.setLineTotal(item_list.get(i).getLineTotal());
                    list.setLineTotal(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(item_list.get(i).getLineTotal())));
                    //Double dis=LineItemDiscTableAdapter.GetLineItemDisc(item_list.get(i).getCld_itm_id());
                    list.setDiscount(item_list.get(i).getDiscount());
                    Double tot = Double.parseDouble(item_list.get(i).getLineTotal());
                    Double discamt = 0.00;
                    discamt = item_list.get(i).getDiscount();
                    tot = tot - discamt;
                    Double vatper = Double.parseDouble(item_list.get(i).getVatPercent());
                    Double vat = tot * vatper / 100;
                    list.setVat_amt(Double.parseDouble(String.format(Locale.US, "%.2f", vat)));

                    list.setOdd_TotalQty(item_list.get(i).getOdd_TotalQty());
                    list.setVatPercent(item_list.get(i).getVatPercent());
                    list.setUpc(item_list.get(i).getUpc());
                    list.setStdCasePiece(RouteItemsSelUOMTableAdapter.getUomPrice(item_list.get(i).getCld_itm_id(), item_list.get(i).getH_uom_id()));
                    list.setStdPiecePrice(RouteItemsSelUOMTableAdapter.getUomPrice(item_list.get(i).getCld_itm_id(), item_list.get(i).getL_uom_id()));
                    list.setSellingCasePrice(item_list.get(i).getH_uom_price());
                    list.setSellingPiecePrice(item_list.get(i).getL_uom_price());
                    model.add(list);
                }

                //AssignmentQtyTableAdapter.GetCaseQty(pomotionList.get(i).getPrmId(),pomotionList.get(i).getPromoAssignID(),ItmCode);
                AssgnQtyArray.clear();
                AssgnQtyArray = AssignmentQtyTableAdapter.getPromotionItemsQty();
                for (int i = 0; i < AssgnQtyArray.size(); i++) {
                    CollectionReqDetailsDataModel list = new CollectionReqDetailsDataModel();
                    list.setCld_clr_id(String.valueOf(pKey));
                    list.setCld_itm_id(AssgnQtyArray.get(i).getItm_ID());
                    list.setCasePrice("0");
                    list.setType("FG");
                    list.setPiecePrice("0");

                    list.setLineTotal("0");
                    list.setOdd_TotalQty(AssgnQtyArray.get(i).getTotQty());
                    list.setVatPercent("0");
                    list.setDiscount(0.0);

                    list.setCaseQty(String.valueOf(AssgnQtyArray.get(i).getCsQty()));
                    list.setPieceQty(String.valueOf(AssgnQtyArray.get(i).getPcQty()));
                    list.setHigherUpc(String.valueOf(AssgnQtyArray.get(i).getHuomupc()));
                    list.setLowerUpc(String.valueOf(AssgnQtyArray.get(i).getLuomupc()));
                    list.setSelectedHigherUom(String.valueOf(AssgnQtyArray.get(i).getHuomid()));
                    list.setSelectedLowerUom(String.valueOf(AssgnQtyArray.get(i).getLuomid()));
                    list.setStdCasePiece(RouteItemsSelUOMTableAdapter.getUomPrice(AssgnQtyArray.get(i).getItm_ID(), AssgnQtyArray.get(i).getHuomid()));
                    list.setStdPiecePrice(RouteItemsSelUOMTableAdapter.getUomPrice(AssgnQtyArray.get(i).getItm_ID(), AssgnQtyArray.get(i).getLuomid()));
                    list.setSellingCasePrice("0");
                    list.setSellingPiecePrice("0");
                    //list.setUpc(String.valueOf(upc));
                    model.add(list);
                }

                /////////////////////////////
                //QualificationDetails start
                ArrayList<QualificationQtyDataModel> Qualmodel = new ArrayList<>();
                Qual_list.clear();
                Qual_list = QualificationQtyTableAdapter.getAllQualDetails();
                for (int i = 0; i < Qual_list.size(); i++) {
                    QualificationQtyDataModel Quallist = new QualificationQtyDataModel();
                    Quallist.setCld_clr_id(String.valueOf(pKey));
                    Quallist.setPrm_ID(Qual_list.get(i).getPrm_ID());
                    Quallist.setItm_ID(Qual_list.get(i).getItm_ID());
                    Quallist.setTotQty(Qual_list.get(i).getTotQty());
                    Quallist.setCsQty(Qual_list.get(i).getCsQty());
                    Quallist.setPcQty(Qual_list.get(i).getPcQty());
                    Qualmodel.add(Quallist);
                }
                if (Qual_list.size() > 0) {
                    PromotionDetailQualificationTableAdapter.insertAllQualificationItems(Qualmodel);
                }
                //QualificationDetails end

                //AssignmentDetails FG start
                ArrayList<AssignmentQtyDataModel> Assignmodel = new ArrayList<>();
                Assign_list.clear();
                Assign_list = AssignmentQtyTableAdapter.getAllAssignDetails();
                for (int i = 0; i < Assign_list.size(); i++) {
                    AssignmentQtyDataModel Assignlist = new AssignmentQtyDataModel();
                    Assignlist.setCld_clr_id(String.valueOf(pKey));
                    Assignlist.setPrm_ID(Assign_list.get(i).getPrm_ID());
                    Assignlist.setItm_ID(Assign_list.get(i).getItm_ID());
                    Assignlist.setTotQty(Assign_list.get(i).getTotQty());
                    Assignlist.setCsQty(Assign_list.get(i).getCsQty());
                    Assignlist.setPcQty(Assign_list.get(i).getPcQty());
                    Assignlist.setPrm_Type(Assign_list.get(i).getPrm_Type());
                    Assignlist.setDisc_value(Assign_list.get(i).getDisc_value());
                    Assignlist.setDisc_amt(Assign_list.get(i).getDisc_amt());
                    Assignmodel.add(Assignlist);
                }
                if (Assign_list.size() > 0) {
                    PromotionDetailAssignmentTableAdapter.insertAllPromotionDetailAssignmentItems(Assignmodel);
                }
                //AssignmentDetails FG End

                //AssignmentDetails Lineitem start
                ArrayList<AssignmentQtyDataModel> lineitemmodel = new ArrayList<>();
                LineItem_list.clear();
                LineItem_list = LineItemDiscTableAdapter.getAllAssignDetails();
                for (int i = 0; i < LineItem_list.size(); i++) {
                    AssignmentQtyDataModel Assignlist = new AssignmentQtyDataModel();
                    Assignlist.setCld_clr_id(String.valueOf(pKey));
                    Assignlist.setPrm_ID(LineItem_list.get(i).getPrm_ID());
                    Assignlist.setItm_ID(LineItem_list.get(i).getItm_ID());
                    Assignlist.setTotQty(LineItem_list.get(i).getTotQty());
                    Assignlist.setCsQty(LineItem_list.get(i).getCsQty());
                    Assignlist.setPcQty(LineItem_list.get(i).getPcQty());
                    Assignlist.setPrm_Type(LineItem_list.get(i).getPrm_Type());
                    Assignlist.setDisc_value(String.valueOf(LineItem_list.get(i).getDiscvalue()));
                    Assignlist.setDisc_amt(String.valueOf(LineItem_list.get(i).getDisc()));
                    lineitemmodel.add(Assignlist);
                }
                if (LineItem_list.size() > 0) {
                    PromotionDetailAssignmentTableAdapter.insertAllPromotionDetailAssignmentItems(lineitemmodel);
                }
                //AssignmentDetails Lineitem End


                //FGValue
                ArrayList<FGValueDataModel> FGValuemodel = new ArrayList<>();
                FGValue_list.clear();
                FGValue_list = FGValueTempTableAdapter.getAllAssignDetails();
                for (int i = 0; i < FGValue_list.size(); i++) {
                    FGValueDataModel FgValuelist = new FGValueDataModel();
                    FgValuelist.setSal_ID(String.valueOf(pKey));
                    FgValuelist.setPrm_ID(FGValue_list.get(i).getPrm_ID());
                    FgValuelist.setCus_ID(FGValue_list.get(i).getCus_ID());
                    FgValuelist.setTotal_value(FGValue_list.get(i).getTotal_value());
                    FgValuelist.setRemaining_value(FGValue_list.get(i).getRemaining_value());
                    FGValuemodel.add(FgValuelist);
                }
                if (FGValue_list.size() > 0) {
                    FGValueTableAdapter.insertLineItemDisc(FGValuemodel);
                }
                //     FGValueTempTableAdapter.deletePromoRangeData();


                NewCollectionDetailTableAdapter.insertAllNewCollectionReqDetails(model);
                if (cusData.getEnable_instant_delivery().equals("Y") && LoginSharedPref.getRouteType().equals("OD")) {
                    RecentOrderDeliveryDetailTableAdapter.insertAllNewCollectionReqDetails(model, orderdeliveryheaderid);
                }
//                if(cusData.getRcs_CusType().equals("CR"))
//                {
//                    CustomerTableAdapter.updateUsedOrderCreditAmt(customer_id,TotalOrderAmount);
//                }

                if (paytype.equals("CR")) {
                    if (ordertype.equals("D")) {

                        CusOrderAmtTableAdapter.updateQuotationAmount(customer_id, Double.parseDouble(TotalOrderAmount) - Double.parseDouble(draftamt));
                    } else {
                        CusOrderAmtTableAdapter.updateOrderAmount(customer_id, Double.parseDouble(TotalOrderAmount));
                    }
                }

                SalesOrderHeaderTableAdapter.deletetrxnhdr();
                SalesOrderDetailTableAdapter.deletetrxndetail();
                AssignmentQtyTableAdapter.deletetempAssignmentData();
                LineItemDiscTableAdapter.deletePromoRangeData();
                QualificationQtyTableAdapter.deletetempAssignmentData();


                // Toast.makeText(this, "Order Request added successfully", Toast.LENGTH_SHORT).show();
                if (LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
                    new CustomAlertDialogOld.Builder()
                            .with(this)
                            .setTitle(getResources().getString(R.string.alert))
                            // .setDescription(getResources().getString(R.string.Do_you_want_to_share))
                            .setDescription(getResources().getString(R.string.Order_created_successfully_Do_you_want_to_share))
                            .setPositiveButtonText(getResources().getString(R.string.yes))
                            .setNegativeButtonText(getResources().getString(R.string.no))
                            .setTag("share")
                            .setSupplementValues(new String[]{String.valueOf(pKey), customer_id})
                            .setListener(this)
                            .isCancelable(false)
                            .show();
                } else {
                    new CustomAlertDialogOld.Builder()
                            .with(this)
                            .setTitle(getResources().getString(R.string.alert))
                            // .setDescription(getResources().getString(R.string.Do_you_want_to_share))
                            .setDescription(getResources().getString(R.string.Order_created_successfully_Do_you_want_to_Print))
                            .setPositiveButtonText(getResources().getString(R.string.yes))
                            .setNegativeButtonText(getResources().getString(R.string.no))
                            .setTag("share")
                            .setSupplementValues(new String[]{String.valueOf(pKey), customer_id})
                            .setListener(this)
                            .isCancelable(false)
                            .show();
                }

                //finish();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }




    @RequiresApi(api = Build.VERSION_CODES.O)
    private void listener() {

        rlBack.setOnClickListener(view -> {
            SalesOrderDetailTableAdapter.deletetrxndetail();
            Intent intent = new Intent(CollectionSummaryActivity.this, CollectionDetailActivity.class);
            intent.putExtra("customer_id", customer_id);
            intent.putExtra("header_id", header_id);
            intent.putExtra("transaction_id", transaction_id);
//            intent.putExtra("transaction_id", header_id);
            intent.putExtra("payment_type", payment_type);
//            isPage = "newedit";
            intent.putExtra("isPage", isPage);
            intent.putExtra("remarks", comments);
            intent.putExtra("Type", Type);
            intent.putExtra("pKey", pKey);
            if (isPage.equals("recent")) {
                intent.putExtra("ordNumber",ordNumber);
            } else {
                intent.putExtra("orderNumber",orderNumber);
            }

            startActivity(intent);
            finish();
        });

        btnProceed.setOnClickListener(view -> {
            cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);

            Double Total=d;//Double.parseDouble(tot.getText().toString());
            Double minvalue=Double.parseDouble(cusData.getOrderMinValue());
            if(minvalue > Total && !isPage.equals("freeSample")) {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Minimum_Order_value_doesnot_achived)+ " ("+cusData.getOrderMinValue()+")", getResources().getString(R.string.ok), "", "");

            }
            else {

//                CustomerDataModel cusData = CustomerTableAdapter.getOrderData(customer_id);
//                if (cusData.getRcs_IsRemarkOrderReq().equals("N") && cusData.getEnableOrderSign().equals("N") && cusData.getRCS_IsAttachmentsOrder().equals("N")) {
//                    saveDataToArCollectionHeaderTable();
//                    String tomorrowDate = "";
//                    if (LoginSharedPref.getWeekendDays().equals("") || LoginSharedPref.getWeekendDays().equals("0")) {
//                        Calendar tomorrowCalendar = Calendar.getInstance();
//                        tomorrowCalendar.add(Calendar.DAY_OF_MONTH, 1);
//                        int year = tomorrowCalendar.get(Calendar.YEAR);
//                        int month = tomorrowCalendar.get(Calendar.MONTH);
//                        int dayOfMonth = tomorrowCalendar.get(Calendar.DAY_OF_MONTH);
//
//                        // Set tomorrow's date on the TextView
//                        tomorrowDate = dayOfMonth + "/" + (month + 1) + "/" + year;
////                        tvSelectDate.setText(tomorrowDate);
//                    } else {
//                        dateIs();
//                    }
//
//                    saveToDbOrder("","",isPage,tomorrowDate,pKey,null);
//
//                } else {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                    registerReceiver(broadcast_reciever, new IntentFilter("order"),Context.RECEIVER_NOT_EXPORTED);

                } else {
                    registerReceiver(broadcast_reciever, new IntentFilter("order"));

                }


                // Intent intent = new Intent(PromotionReviewActivity.this, OrderRequestConfirmationActivity.class);
                    Intent intent = new Intent(CollectionSummaryActivity.this, OrderRequestConfirmationActivity.class);

                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("pKey", pKey);
                    intent.putExtra("isPage", isPage);
                    intent.putExtra("Type", Type);
                    intent.putExtra("header_id", header_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("collectionNumber", "");
                    intent.putExtra("expecteddate", "");
                    intent.putExtra("paymentType", payment_type);
                    intent.putExtra("approval_header_id", approval_header_id);

                    if (isPage.equals("edit")) {
                        intent.putExtra("remarks", comments);
                    }
                    intent.putExtra("List", "0");
//                            startActivityForResult(intent,1);

                    ((CollectionSummaryActivity) this).startActivityForResult(intent, 1);
//                }
            }
        });

        btnEdit.setOnClickListener(view -> {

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
                collection_draftItemsAdapter.updateList(filter(editable.toString().toLowerCase()));
                if (etSearch.getText().length() > 0) {
                    ivClear.setVisibility(View.VISIBLE);
                } else {
                    ivClear.setVisibility(View.INVISIBLE);
                }
            }

        });
        ivClear.setOnClickListener(view -> {
            etSearch.setText("");
        });




        categorySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                setsubCatSpinner();

                if(!categoryList.get(position).getId().equals(0))
                    spinnerFilter(categoryList.get(position).getId(), "");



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

    private void spinnerFilter(String catId, String subCatId) {
        ArrayList<CollectionReqDetailsDataModel> list = new ArrayList<>();
        for (int i = 0; i < collection_details.size(); i++) {
            CollectionReqDetailsDataModel model = collection_details.get(i);
            if (catId.equals("0") && (subCatId.equals("") || subCatId.equals("0"))) {
                list.add(model);
            }else if(!(catId.equals("0")) && (subCatId.equals("") || subCatId.equals("0"))){
                if (catId.equals(model.getCatId())) {
                    list.add(model);
                }
            } else if (!(catId.equals("") && (subCatId.equals("") || subCatId.equals("0")))) {
                if (catId.equals(model.getCatId()) && subCatId.equals(model.getSubCatID())) {
                    list.add(model);
                }
            }
        }
        collection_draftItemsAdapter.updateList(list);
        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }


        if (list.size() == 0) {
            tvNoData.setVisibility(View.VISIBLE);
        } else {
            tvNoData.setVisibility(View.GONE);
        }
    }
    public ArrayList<CollectionReqDetailsDataModel> filter(String searchKey) {
        ArrayList<CollectionReqDetailsDataModel> list = new ArrayList<>();
        for (int i = 0; i < collection_details.size(); i++) {
            CollectionReqDetailsDataModel model = collection_details.get(i);
            if (model.getPrdCode().toLowerCase().contains(searchKey) || model.getItm_name().toLowerCase().contains(searchKey)){ // || model.getPrd_nameArabic().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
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

    private void getCustomerDataAR() {
        try {
            clearDataAR();
            for (int i = 0; i < masterList.size(); i++) {
                ArCollectionArrayList model = new ArCollectionArrayList();
                model.setInvoiceID(masterList.get(i).getInvId());
                model.setInvoiceNo(masterList.get(i).getInvNumber());
                model.setInvAmount(masterList.get(i).getInvTotalAmt());
                model.setBalAmount(masterList.get(i).getInvBalance());
                model.setPdcamount(masterList.get(i).getPdcAmount());
                model.setAllocatedAmount("0");
                model.setDate(masterList.get(i).getDate());
                item_list_AR.add(model);
            }

            item_list_ARWithAllStatus.clear();
            for (int i = 0; i < masterListWithAllStatus.size(); i++) {
                ArCollectionArrayList model = new ArCollectionArrayList();
                model.setInvoiceID(masterListWithAllStatus.get(i).getInvId());
                model.setInvoiceNo(masterListWithAllStatus.get(i).getInvNumber());
                model.setInvAmount(masterListWithAllStatus.get(i).getInvTotalAmt());
                model.setBalAmount(masterListWithAllStatus.get(i).getInvBalance());
                model.setPdcamount(masterListWithAllStatus.get(i).getPdcAmount());
                model.setAllocatedAmount("0");
                model.setDate(masterListWithAllStatus.get(i).getDate());
                item_list_ARWithAllStatus.add(model);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }
    private void getCustomerARDataFromDB(String cusID) {
        masterList.clear();
        masterList = ARCollectionTableMasterAdapter.getARMasterData(cusID);
        masterListWithAllStatus.clear();
        masterListWithAllStatus = ARCollectionTableMasterAdapter.getARMasterDataWithAllStatus(cusID);
        getCustomerDataAR();
        if (masterList.isEmpty()) {
            //customAlertDialog("", "No Collection Data available for this customer", "OK", "", null, "Nodata");
        }
    }


    @TargetApi(Build.VERSION_CODES.O)
    @RequiresApi(api = Build.VERSION_CODES.O)
    private boolean CheckDueDays(long credilitlimitdays) {

        boolean exceeded = false;
        //String sDate1="31/12/1998";
        SimpleDateFormat formatter1 = new SimpleDateFormat("dd/MM/yyyy",Locale.US);
        //Date date1=formatter1.parse(sDate1);
        if (item_list_AR.size() > 0) {
            Date dt;
            String invdate;
            for (int i = 0; i < item_list_AR.size(); i++) {
                invdate = item_list_AR.get(i).getDate();
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yy", Locale.US);
                LocalDate InvDate = LocalDate.parse(invdate, formatter);

                Date c = Calendar.getInstance().getTime();
                SimpleDateFormat df = new SimpleDateFormat("dd MMM yy", Locale.US);
                String curdate = df.format(c);
                LocalDate DateNow = LocalDate.parse(curdate, formatter);
                Period period = Period.between(InvDate, DateNow);
                int diff = period.getDays();
                if (credilitlimitdays < diff) {
                    exceeded = true;
                }
                String s = "";


            }
            //String strTotal = String.format("%.2f", total);
            return exceeded;
        } else {
            return exceeded;
        }
    }

    private double getTotalBalance() {
        if (item_list_AR.size() > 0) {
            double total = 0.0;
            for (int i = 0; i < item_list_AR.size(); i++) {
                total = Double.parseDouble(item_list_AR.get(i).getBalAmount()) + total;
            }
            String strTotal = String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", total);
            return Double.parseDouble(strTotal);
        } else {
            return 0;
        }
    }
    private double getTotalBalancepdc() {
        if (item_list_ARWithAllStatus.size() > 0) {
            double total = 0.0;
            for (int i = 0; i < item_list_ARWithAllStatus.size(); i++) {
                total =  Double.parseDouble(item_list_ARWithAllStatus.get(i).getPdcamount()) + total;
            }
            String strTotal = String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", total);
            return Double.parseDouble(strTotal);
        } else {
            return 0;
        }
    }
    private double getTotalOrderAmt() {

        double total = 0.000;
        // total= Double.parseDouble(RecentOrderDeliveryHeaderTableAdapter.getTotalAmount(customer_id));
        total= CusOrderAmtTableAdapter.getTotalOrderAmount(customer_id);

        String strTotal = String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", total);
        return Double.parseDouble(strTotal);

    }



    private void filteredData() {

        if (FilterTableAdapter.getAllFiltersForPage("collection", getString(R.string.flt_type_cat)).size() > 0 ||
                FilterTableAdapter.getAllFiltersForPage("collection", getString(R.string.flt_type_subcat)).size() > 0) {
            ArrayList<CollectionReqDetailsDataModel> list = new ArrayList<>();
//                list.clear();
            for (int i = 0; i < collection_details.size(); i++) {
                CollectionReqDetailsDataModel model = collection_details.get(i);
                if (isCategoryExists(model.getCatId()) && isSubCategoryExists(model.getSubCatID())) {
                    list.add(model);
                }
            }
            collection_ItemsAdapter.updateList(list);
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if (list.size() == 0) {
                tvNoData.setVisibility(View.VISIBLE);
            } else {
                tvNoData.setVisibility(View.GONE);
            }
            ivDot.setVisibility(View.VISIBLE);
        }
        else {
            collection_ItemsAdapter.updateList(collection_details);
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if(collection_details.size() == 0){
                tvNoData.setVisibility(View.VISIBLE);
            }else{
                tvNoData.setVisibility(View.GONE);
            }
            ivDot.setVisibility(View.INVISIBLE);

        }

    }

    private Boolean isCategoryExists(String catID) {

        ArrayList<FilterDataModel> filterCatData = FilterTableAdapter.getAllFiltersForPage("collection", getString(R.string.flt_type_cat));
        for (int i = 0; i < filterCatData.size(); i++) {
            if (filterCatData.get(i).getFltID().equals(catID)) {
                return true;
            }
        }
        return false;
    }

    private Boolean isSubCategoryExists(String subCatID) {
        ArrayList<FilterDataModel> filterSubCatData = FilterTableAdapter.getAllFiltersForPage("collection", getString(R.string.flt_type_subcat));
        for (int i = 0; i < filterSubCatData.size(); i++) {
            if (filterSubCatData.get(i).getFltID().equals(subCatID)) {
                return true;
            }
        }
        return false;
    }


    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try {
            if (String.valueOf(tag).equals("norpprinter")) {
                finish();
            }


            if (String.valueOf(tag).equals("share")) {

                if (LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
                    String[] sup = (String[]) supplementaryValues;
                    Intent intent = new Intent(CollectionSummaryActivity.this, PdfCreatorActivity.class);
                    intent.putExtra("pkey", sup[0]);
                    intent.putExtra("custid", sup[1]);
                    intent.putExtra("pageFlag", "orderRequest");
                    startActivity(intent);
                    Toast.makeText(this, getResources().getString(R.string.Order_Request_added_successfully), Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    printerlist.clear();
                    printerlist.addAll(PrinterTableAdapter.getPrinterDetails("RP"));
                    if (printerlist.size() == 1) {
//                    String dupl_status = ARCollectionHeaderTableAdapter.getDuplicateStatus( String.valueOf(APHeaderArrayList.get(Pos).getpKey()));
//                    if (printerlist.get(0).getPrinterModel().equals("6824")) {
//                        progressBar.setCancelable(false);
//                        progressBar.setTitle("");
//                        progressBar.setDescription("Printing Advance Collection...");
//                        progressBar.show();
//                        Print print = new Print(col.this,  String.valueOf(APHeaderArrayList.get(Pos).getpKey()),  APHeaderArrayList.get(Pos).getCusID(), AdvPaymentHomeHistoryActivity.activity, dupl_status, printerlist.get(0).getMacID(), "ARReport");
//                        print.printData();
//                    } else if (printerlist.get(0).getPrinterModel().equals("RP4")) {
//                        progressBar.setCancelable(false);
//                        progressBar.setTitle("");
//                        progressBar.setDescription("Printing Advance Collection...");
//                        progressBar.show();
//                        String macAdd = printerlist.get(0).getMacID();
//                        String path = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + "/SFA/Print/RP4.pdf";
//                        Rp4Printer printer = new Rp4Printer(AdvPaymentHomeHistoryActivity.this, path, macAdd, "ar", String.valueOf(APHeaderArrayList.get(Pos).getpKey()), APHeaderArrayList.get(Pos).getCusID(), dupl_status);
//                        printer.print();
//                    }
                        finish();
                    } else {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_RP_Added),
                                getResources().getString(R.string.ok), "", "norpprinter");

                    }

                }
            } else if (String.valueOf(tag).equals("success")) {

                finish();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }


        //            else
//            {
//                if (LoginSharedPref.getEnablePrinterInvMode().equals("pdf")) {
//                    String[] sup = (String[]) supplementaryValues;
//                    Intent intent = new Intent(CollectionSummaryActivity.this, PdfCreatorActivity.class);
//                    intent.putExtra("pkey", sup[0]);
//                    intent.putExtra("custid", sup[1]);
//                    intent.putExtra("pageFlag", "orderRequest");
//                    startActivity(intent);
//                    Toast.makeText(this, getResources().getString(R.string.Order_Request_added_successfully), Toast.LENGTH_SHORT).show();
//                    finish();
//                }
//                else{
//                    printerlist.clear();
//                    printerlist.addAll(PrinterTableAdapter.getPrinterDetails("RP"));
//                    if (printerlist.size() == 1) {
////                    String dupl_status = ARCollectionHeaderTableAdapter.getDuplicateStatus( String.valueOf(APHeaderArrayList.get(Pos).getpKey()));
////                    if (printerlist.get(0).getPrinterModel().equals("6824")) {
////                        progressBar.setCancelable(false);
////                        progressBar.setTitle("");
////                        progressBar.setDescription("Printing Advance Collection...");
////                        progressBar.show();
////                        Print print = new Print(col.this,  String.valueOf(APHeaderArrayList.get(Pos).getpKey()),  APHeaderArrayList.get(Pos).getCusID(), AdvPaymentHomeHistoryActivity.activity, dupl_status, printerlist.get(0).getMacID(), "ARReport");
////                        print.printData();
////                    } else if (printerlist.get(0).getPrinterModel().equals("RP4")) {
////                        progressBar.setCancelable(false);
////                        progressBar.setTitle("");
////                        progressBar.setDescription("Printing Advance Collection...");
////                        progressBar.show();
////                        String macAdd = printerlist.get(0).getMacID();
////                        String path = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + "/SFA/Print/RP4.pdf";
////                        Rp4Printer printer = new Rp4Printer(AdvPaymentHomeHistoryActivity.this, path, macAdd, "ar", String.valueOf(APHeaderArrayList.get(Pos).getpKey()), APHeaderArrayList.get(Pos).getCusID(), dupl_status);
////                        printer.print();
////                    }
//                        finish();
//                    } else {
//                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_RP_Added),
//                                getResources().getString(R.string.ok), "", "norpprinter");
//
//                    }
//
//
//                }
//            }

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("share")) {
            Toast.makeText(this, getResources().getString(R.string.Order_Request_added_successfully), Toast.LENGTH_SHORT).show();
            finish();
        }
    }

    private void getPromotiondata() {
        try {

            pomotionList.clear();

            pomotionList.addAll(PromotionTableAdapter.GetAllPromotions(customer_id));
            for (int i = 0; i < pomotionList.size(); i++) {
                String prmID = pomotionList.get(i).getPrmId();
                String promoQual = pomotionList.get(i).getPromoQualID();
                String promoAssign = pomotionList.get(i).getPromoAssignID();
                PromoQualList.clear();
//                if(routeType.equals("OR")) {
                PromoQualList.addAll(PromoQualificationTableAdapter.GetAllQualificationItemOrder(customer_id, promoQual));
//                }
//                else
//                {
//                    PromoQualList.addAll(PromoQualificationTableAdapter.GetAllQualificationItemSales(customer_id,promoQual));
//                }
                pomotionList.get(i).setPromoQualification(PromoQualList);
                PromoAssignList.clear();
//                if(routeType.equals("OR")) {
                PromoAssignList.addAll(PromoAssignmentTableAdapter.GetAllAssignmentItemOrder(customer_id, promoQual));
//                }
//                else
//                {
//                    PromoQualList.addAll(PromoQualificationTableAdapter.GetAllQualificationItemSales(customer_id,promoQual));
//                }
                pomotionList.get(i).setPromoAssignment(PromoAssignList);
                PromoRangeList.clear();
                PromoRangeList.addAll(PromoRangeTableAdapter.GetRangeValue(prmID));
                pomotionList.get(i).setPromoRange(PromoRangeList);

            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }


    }
    private void saveDataToArCollectionHeaderTable() {
        CollectionHeaderDataModel data = new CollectionHeaderDataModel();
        data.setAttachImagePo("");
        data.setOtherAttachImage("");
        data.setAttachType("order");


        String ordNumber;
        ordNumber = SalesOrderHeaderTableAdapter.getOrderNumber();
        OrderARInvoiceImageAndPdfTableAdapter.insertNewCollectionHeader(data, ordNumber);

        long pKey = OrderRequestImageAndPdfTableAdapter.insertNewCollectionHeader(data,ordNumber,transaction_id);
    }
    @RequiresApi(api = Build.VERSION_CODES.O)
    private void saveToDbOrder(String Comment, String lpoNumber, String isPage, String date, String pkey, Bitmap img){
        int pKey = 0;
        SalesOrderHeaderTableAdapter.updateDeliveryDate(Long.parseLong(header_id), date);
        SalesOrderHeaderTableAdapter.updateRemarks(Long.parseLong(header_id), Comment);
        SalesOrderHeaderTableAdapter.updateLpo(Long.parseLong(header_id), lpoNumber);
        item_header_list = SalesOrderHeaderTableAdapter.getAllSalesOrderHeaderData(header_id);
        CustomerDataModel cusData;
        cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
        String CustomerpaymentType=cusData.getRcs_CusType();
        String TotalOrderAmount="";
        String paytype="";
        String Orderupdatestatus="N";
        String draftcollectionnumber ="";
        String draftamt ="0.00";
        String ordertype ="";
        String orderdeliveryheaderid="";
        if(isPage.equals("draft")) {
            draftcollectionnumber = NewCollectionHeaderTableAdapter.getCollectionNumber(Integer.parseInt(pkey));
            draftamt = NewCollectionHeaderTableAdapter.getCollectionQuotationamt(Integer.parseInt(pkey));

        }
        CollectionHeaderDataModel chmodel = new CollectionHeaderDataModel();
        for (int i = 0; i < item_header_list.size(); i++) {
            chmodel.setTransaction_id(item_header_list.get(i).getTransaction_id());
            if(isPage.equals("draft")) {
                chmodel.setClr_collection_number(draftcollectionnumber);
                if(NewCollectionHeaderTableAdapter.Dataexist(Integer.parseInt(pkey)))
                {
                    Orderupdatestatus="Y";
                }
                NewCollectionHeaderTableAdapter.deleteCollection(Integer.parseInt(pkey));

            }
            else
            {
                chmodel.setClr_collection_number(item_header_list.get(i).getClr_collection_number());
            }
            orderdeliveryheaderid=item_header_list.get(i).getClr_collection_number();
            //chmodel.setClr_collection_number(item_header_list.get(i).getClr_collection_number());
            chmodel.setCus_id(item_header_list.get(i).getCus_id());
            chmodel.setOty_id(item_header_list.get(i).getOty_id());
            chmodel.setOrd_room_no(item_header_list.get(i).getOrd_room_no());
            chmodel.setOrd_coll_remarks(item_header_list.get(i).getOrd_coll_remarks());
            chmodel.setClr_id(item_header_list.get(i).getClr_id());
            chmodel.setRot_ID(item_header_list.get(i).getRot_ID());
            chmodel.setExpectedDate(item_header_list.get(i).getExpectedDate());
            chmodel.setUser_id(item_header_list.get(i).getUser_id());
            chmodel.setVoidFlag(item_header_list.get(i).getVoidFlag());
            chmodel.setMode(item_header_list.get(i).getMode());
            chmodel.setGeoCode(item_header_list.get(i).getGeoCode());
            chmodel.setGeoName(item_header_list.get(i).getGeoName());
            chmodel.setLpoNumber(item_header_list.get(i).getLpoNumber());
//            chmodel.setVat(item_header_list.get(i).getVat());
            chmodel.setVat(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(item_header_list.get(i).getVat())));
//            chmodel.setSubTotal(item_header_list.get(i).getSubTotal());
            chmodel.setSubTotal(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(item_header_list.get(i).getSubTotal())));
//            chmodel.setTotalAmount(item_header_list.get(i).getTotalAmount());
            chmodel.setTotalAmount(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(item_header_list.get(i).getTotalAmount())));
            TotalOrderAmount=item_header_list.get(i).getTotalAmount();
            chmodel.setPayment_type(item_header_list.get(i).getPayment_type());
            paytype=item_header_list.get(i).getPayment_type();
            chmodel.setCreate_date_time(DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS));
            chmodel.setCollection_date(DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_1));
            chmodel.setCollection_time(DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_2));
            chmodel.setUpdate_status("N");
            chmodel.setCreate_date(DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS));
            chmodel.setCreated_by(LoginSharedPref.getUsrId());
            chmodel.setStatus("Y");
            chmodel.setKey(item_header_list.get(i).getKey());
            chmodel.setPass(item_header_list.get(i).getPass());
            chmodel.setOverridetype(item_header_list.get(i).getOverridetype());
            chmodel.setCreditlimitkey(item_header_list.get(i).getCreditlimitkey());
            chmodel.setCreditlimitpass(item_header_list.get(i).getCreditlimitpass());
            chmodel.setCreditlimitpass(item_header_list.get(i).getCreditlimitpass());
            chmodel.setType(item_header_list.get(i).getType());
            chmodel.setOoa_id(item_header_list.get(i).getOoa_id());
            chmodel.setMsa_id(item_header_list.get(i).getMsa_id());
            chmodel.setPch_ID(item_header_list.get(i).getPch_ID());
            chmodel.setOrder_update_status(Orderupdatestatus);
            ordertype=item_header_list.get(i).getType();
            chmodel.setMustSellId(LoginSharedPref.getMustSellId());
            if (img != null) {
                // Bitmap img is not null, perform operations here
                ByteArrayOutputStream stream = new ByteArrayOutputStream();
                img.compress(Bitmap.CompressFormat.JPEG, 100, stream);
                byte[] byteArray2 = stream.toByteArray();
                img = null;
                if(byteArray2.length > 0) {
                    String encoded2 = Base64.encodeToString(byteArray2, Base64.DEFAULT);
                    chmodel.setSignature(encoded2);
                }else{
                    chmodel.setSignature("");
                }

            } else {
                chmodel.setSignature("");
            }


        }
        pKey = NewCollectionHeaderTableAdapter.insertNewCollectionHeader(chmodel);
        String s=cusData.getEnable_instant_delivery().toString();
        if(cusData.getEnable_instant_delivery().toString().equals("Y") && LoginSharedPref.getRouteType().toString().equals("OD")) {
            RecentOrderDeliveryHeaderTableAdapter.insertNewCollectionHeader(chmodel);
        }
        // RecentOrderDeliveryHeaderTableAdapter.in
        NewCollectionHeaderTableAdapter.Remove(pkey);

        if(isPage.equals("draft")) {

        }
        else {

            RouteTableAdapter.UpdateOrdSequence();
        }
        if (pKey > 0) {
            ArrayList<CollectionReqDetailsDataModel> model = new ArrayList<>();
            long headerkey = SalesOrderHeaderTableAdapter.GetSalesHeaderID(header_id);
            item_list.clear();
            item_list = SalesOrderDetailTableAdapter.getSalesOrderDetails(String.valueOf(header_id));
            for (int i = 0; i < item_list.size(); i++) {
                //     SalesDetailDataModel model = new SalesDetailDataModel ();
                CollectionReqDetailsDataModel list = new CollectionReqDetailsDataModel();
                list.setCld_clr_id(String.valueOf(pKey));
                list.setCld_itm_id(item_list.get(i).getCld_itm_id());
                list.setCasePrice(item_list.get(i).getH_uom_price());
                if(isPage.equals("freeSample")){
                    list.setType("FG");}
                else
                    {
//                        list.setType("OR");
                        list.setType(item_list.get(i).getType());
                    }
                list.setPiecePrice(item_list.get(i).getL_uom_price());
                list.setCaseQty(item_list.get(i).getH_uom_qty());
                list.setPieceQty(item_list.get(i).getL_uom_qty());
                list.setLineTotal(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(item_list.get(i).getLineTotal())));
//                list.setLineTotal(item_list.get(i).getLineTotal());
                list.setOdd_TotalQty(item_list.get(i).getOdd_TotalQty());
                list.setVatPercent(item_list.get(i).getVatPercent());
                list.setDiscount(item_list.get(i).getDiscount());
                Double tot = Double.parseDouble(item_list.get(i).getLineTotal());
                Double discamt =0.00;
                discamt = item_list.get(i).getDiscount();
                tot=tot-discamt;
                Double vatper = Double.parseDouble(item_list.get(i).getVatPercent());
                Double vat = tot * vatper / 100;
                list.setVat_amt(Double.parseDouble(String.format(Locale.US, "%.2f", vat)));
                list.setSelectedHigherUom(item_list.get(i).getH_uom_id());
                list.setSelectedLowerUom(item_list.get(i).getL_uom_id());
                list.setStdCasePiece(RouteItemsSelUOMTableAdapter.getUomPrice(item_list.get(i).getCld_itm_id(), item_list.get(i).getH_uom_id()));
                list.setStdPiecePrice(RouteItemsSelUOMTableAdapter.getUomPrice(item_list.get(i).getCld_itm_id(), item_list.get(i).getL_uom_id()));
                list.setSellingCasePrice(RouteItemsSelUOMTableAdapter.getSellingPriceNew(item_list.get(i).getCld_itm_id(),item_list.get(i).getH_uom_id(), customer_id, payment_type));
                list.setSellingPiecePrice(RouteItemsSelUOMTableAdapter.getSellingPriceNew(item_list.get(i).getCld_itm_id(),item_list.get(i).getL_uom_id(), customer_id, payment_type));
                list.setHigherUpc(item_list.get(i).getH_uom_upc());
                list.setLowerUpc(item_list.get(i).getL_uom_upc());
                list.setHigherSpclPriceId(item_list.get(i).getHigherSpclPriceId());
                list.setLowerSpclPriceId(item_list.get(i).getLowerSpclPriceId());
                model.add(list);
            }


            NewCollectionDetailTableAdapter.insertAllNewCollectionReqDetails(model);
            if(cusData.getEnable_instant_delivery().equals("Y") && LoginSharedPref.getRouteType().equals("OD")) {
                RecentOrderDeliveryDetailTableAdapter.insertAllNewCollectionReqDetails(model, orderdeliveryheaderid);
            }



//            if(cusData.getRcs_CusType().equals("CR"))
//            {
//                CustomerTableAdapter.updateUsedOrderCreditAmt(customer_id,TotalOrderAmount);
//            }
            if(paytype.equals("CR"))
            {
                if(ordertype.equals("D")) {
                    CusOrderAmtTableAdapter.updateQuotationAmount(customer_id, Double.parseDouble(TotalOrderAmount));
                }
                else {
                    CusOrderAmtTableAdapter.updateOrderAmount(customer_id, Double.parseDouble(TotalOrderAmount));
                }
            }

            SalesOrderHeaderTableAdapter.deletetrxnhdr();
            SalesOrderDetailTableAdapter.deletetrxndetail();
            AssignmentQtyTableAdapter.deletetempAssignmentData();
            LineItemDiscTableAdapter.deletePromoRangeData();
//            Toast.makeText(this, "Order Request added successfully", Toast.LENGTH_SHORT).show();


            new CustomAlertDialogOld.Builder()
                    .with(this)
                    .setTitle(getResources().getString(R.string.alert))
                    // .setDescription(getResources().getString(R.string.Do_you_want_to_share))
                    .setDescription(getResources().getString(R.string.Order_created_successfully))
                    .setPositiveButtonText(getResources().getString(R.string.Ok))
                    .setTag("success")
                    .setSupplementValues(new String[]{String.valueOf(pKey), customer_id})
                    .setListener(this)
                    .isCancelable(false)
                    .show();


        }
    }
    private void dateIs() {
        // Get tomorrow's date
        Calendar tomorrowCalendar = Calendar.getInstance();
        tomorrowCalendar.add(Calendar.DAY_OF_MONTH, 1);

        // Check if tomorrow's date is a weekend
        if (isWeekend(tomorrowCalendar)) {
            // If tomorrow is a weekend, find the next available weekday
            while (isWeekend(tomorrowCalendar)) {
                tomorrowCalendar.add(Calendar.DAY_OF_MONTH, 1);
            }
        }

        // Get the date components
        int year = tomorrowCalendar.get(Calendar.YEAR);
        int month = tomorrowCalendar.get(Calendar.MONTH);
        int dayOfMonth = tomorrowCalendar.get(Calendar.DAY_OF_MONTH);

        // Set the non-weekend date on the TextView
        String tomorrowDate = dayOfMonth + "/" + (month + 1) + "/" + year;
    }
    // Function to check if a given date is a weekend
    private boolean isWeekend(Calendar calendar) {
        String weekendDays = LoginSharedPref.getWeekendDays();
        int dayOfWeek = calendar.get(Calendar.DAY_OF_WEEK);
        switch (dayOfWeek) {
            case Calendar.SUNDAY:
                return weekendDays.contains("Sun");
            case Calendar.MONDAY:
                return weekendDays.contains("Mon");
            case Calendar.TUESDAY:
                return weekendDays.contains("Tue");
            case Calendar.WEDNESDAY:
                return weekendDays.contains("Wed");
            case Calendar.THURSDAY:
                return weekendDays.contains("Thu");
            case Calendar.FRIDAY:
                return weekendDays.contains("Fri");
            case Calendar.SATURDAY:
                return weekendDays.contains("Sat");
            default:
                return false;
        }
    }



}