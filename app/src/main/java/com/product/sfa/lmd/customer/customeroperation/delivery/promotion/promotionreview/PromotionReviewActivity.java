package com.product.sfa.lmd.customer.customeroperation.delivery.promotion.promotionreview;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.SelRestrictedPromoCheckTag;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.PdfCreatorActivity;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.collection.collectiondetail.CollectionDetailActivity;
import com.product.sfa.customer.customeroperation.collection.collectiondetail.CollectionSummaryActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.invoicesummary.InvoiceSummaryActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.invoicesummary.RestrictedPromotionInternetCheckListener;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.invoicesummary.RestrictedPromotionListener;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDeliveryActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.SalesBatchTableAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesbatch.TemporarySalesBatchTableAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.salesitemlist.BatchErrorSalesFragment;
import com.product.sfa.customer.customeroperation.startexitprocess.RestrictedPromotionInternetCheckFragment;
import com.product.sfa.customer.customeroperation.startexitprocess.RestrictedPromtionCheckFragment;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.lmd.Inventory.loadin.loadinDetail.DeliveryDetailTableAdapter;
import com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail.DeliveryDetailActivity;
import com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail.DeliveryDetailNewDataModel;
import com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail.DeliveryPromotionActivity;
import com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail.SalesTransactionDeliveryDetailTableAdapter;
import com.product.sfa.promotion.PromotionListDataModel;
import com.product.sfa.lmd.customer.customeroperation.delivery.promotion.promotiondetails.PromotionDetailsActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.AssignmentQtyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.DeliveryStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FGValueTempTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FreeGoodTempBatchAdapter;
import com.product.sfa.utils.sqlite.adapter.FreeGoodTempPromoTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LineItemDiscTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewCollectionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.OrderRequestImageAndPdfTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PromotionDetailAssignmentTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PromotionDetailQualificationTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PromotionDetailSlabRangeSLTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PromotionDetailSlabRangeTableAdapter;
import com.product.sfa.utils.sqlite.adapter.QualificationQtyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesOrderDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesOrderHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SlabRangeTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TemporarySalesRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CusOrderAmtTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PrinterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromoAssignmentTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromoQualificationTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromoRangeTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromotionTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RecentOrderDeliveryDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteTableAdapter;
import com.product.sfa.utils.sqlite.model.AssignmentQtyDataModel;
import com.product.sfa.utils.sqlite.model.CollectionHeaderDataModel;
import com.product.sfa.utils.sqlite.model.CollectionReqDetailsDataModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.FGValueDataModel;
import com.product.sfa.utils.sqlite.model.ItemsHigherLowerUOMDataModel;
import com.product.sfa.utils.sqlite.model.LineItemDiscDataModel;
import com.product.sfa.utils.sqlite.model.PrinterDataModel;
import com.product.sfa.utils.sqlite.model.PromoAssignmentDataModel;
import com.product.sfa.utils.sqlite.model.PromoQualificationDataModel;
import com.product.sfa.utils.sqlite.model.PromoRangeDataModel;
import com.product.sfa.utils.sqlite.model.QualificationQtyDataModel;
import com.product.sfa.utils.sqlite.model.SalesOrderDetailsDataModel;
import com.product.sfa.utils.sqlite.model.SalesOrderHeaderDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Locale;

public class PromotionReviewActivity extends AppCompact implements RestrictedPromotionListener, RestrictedPromotionInternetCheckListener, CustomVolleyRequest.OnCustomVolleyRequestCallBack, PromotionReviewListener,CustomAlertDialog.OnAlertButtonClickListeners {
    private static final DecimalFormat df = new DecimalFormat("0.00");
    private ArrayList<PromotionReviewDataModel> pomotionReview = new ArrayList<>();
    private ArrayList<PromotionListDataModel> pomotionList = new ArrayList<>();
    private ArrayList<PromoQualificationDataModel> PromoQualList = new ArrayList<>();
    private ArrayList<PromoAssignmentDataModel> PromoAssignList = new ArrayList<>();
    private ArrayList<PromoRangeDataModel> PromoRangeList = new ArrayList<>();
    private ArrayList<AssignmentQtyDataModel> AssgnQtyArray = new ArrayList<>();
    private ArrayList<QualificationQtyDataModel> QualQtyArray = new ArrayList<>();
    private ArrayList<LineItemDiscDataModel> LineItemArray = new ArrayList<>();
    private ArrayList<FGValueDataModel> FGValueArray = new ArrayList<>();
    private ArrayList<QualificationQtyDataModel> Qual_list = new ArrayList<>();
    private ArrayList<AssignmentQtyDataModel> Assign_list = new ArrayList<>();
    private ArrayList<LineItemDiscDataModel> LineItem_list = new ArrayList<>();
    private ArrayList<BatchArrayList> batchList2 = new ArrayList<>();
    private ArrayList<AssignmentQtyDataModel> Assign_list_temp = new ArrayList<>();

    String Prm_Value="0.00";
    private RecyclerView rvPromotionList;
    CustomerDataModel cusData;
    Button customer_promotion;
    Button cvContinue;
    String FGValueFlag="0";
    String FGValuePromotion="0";
    RelativeLayout rl_title,rlBack,rlPromotionRecalculation;
    int higheruom=1;
    ConstraintLayout promoheading,gridheading;
    TextView tv_promo_amount,tvmaxAllowedtotalQtyinpcs,tv_promo_bal_new,tvvaluepromotionbalance,tvvaluepromotionbalance_value_only,tvmaxAllowedtotalQtyinpcsnew,tvvanstkid,tvPerceValue,tvPerceValueAmt,tvDiscperc,tvDiscamt,maxcs,maxpc,maxallowedqty,tvNoData,tvPromotionRecalculation, tvActivityTitle, tvPromotionDecr, tvPromotionId,tvPromotionId_no, tvMaxAllowedCsQty, tvMaxAllowedPcQty,tvpriceassqty;
    String total ;
    TextView tv_promo_amount_value_only,tvPromotionenddate, tvPromotionstartdate, tvPromotiondesc, tvPromotiionarbdesc, tvPromotionprtid,tvMaxAllowQty;
    ImageView ivBack;
    boolean fgexempetion=false;
    View albView;
    int LastSuccesspageno=-1;
    int FirstSuccesspageno=-1;
    int Pageno = 0;
    String promotype,pKey,Type;
    private ArrayList<SalesOrderDetailsDataModel> item_list = new ArrayList<>();
    private ArrayList<SalesDetailDataModel> Salesitem_list = new ArrayList<>();
    private ArrayList<SalesOrderHeaderDataModel> item_header_list = new ArrayList<>();
    private PromotionReviewAdapter promotionReviewAdapter;
    private ArrayList<PrinterDataModel> printerlist = new ArrayList<>();
    private LogFile logFile;
   String TotPdRecalculate ="0";
   String Selected ="0";


    String[] upc = {"10", "10"};
    String customer_id, header_id, isPage, comments,routeType, transaction_id, is_order_promo,salID,headIdRecent,order_Number;
    String priceFlag= "",maxAllowedQtyFlag = "",payment_type;
    LanguageManager languageManager;
    String orderNumber,ordNumber;
    String dsp_id,trans_id,sal_id,prm_id,inv_no,rsnid,rsn,newEQty,dspOrderId;
    String deliveryNumber,deliveryType,dlnId,type,deliveryTypeName,qtychange, invoice_status,departmentId,isPickUpOrder,lpoNumber,deliveryNumberLoadIn;
    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            header_id = getIntent().getStringExtra("header_id");
            isPage = getIntent().getStringExtra("isPage");
            comments = getIntent().getStringExtra("comments");
            routeType = getIntent().getStringExtra("routeType");
            transaction_id = getIntent().getStringExtra("transaction_id");
            is_order_promo = getIntent().getStringExtra("is_order_promo");
            payment_type = getIntent().getStringExtra("payment_type");
            pKey = getIntent().getStringExtra("pKey");
            Type = getIntent().getStringExtra("Type");
            orderNumber = getIntent().getStringExtra("orderNumber");
            ordNumber = getIntent().getStringExtra("ordNumber");

            salID = getIntent().getStringExtra("salID");
            if (isPage.equals("recentSales") || isPage.equals("orderDelivery")) {
                salID = getIntent().getStringExtra("salID");
                headIdRecent = getIntent().getStringExtra("headIdRecent");
                order_Number = getIntent().getStringExtra("order_Number");
            }




                customer_id = getIntent().getStringExtra("customer_id");
                transaction_id = getIntent().getStringExtra("transaction_id");
                header_id = getIntent().getStringExtra("header_id");
                isPage = getIntent().getStringExtra("isPage");
                trans_id = getIntent().getStringExtra("trans_id");
                routeType = getIntent().getStringExtra("routeType");
                dsp_id = getIntent().getStringExtra("dsp_id");
                deliveryNumber = getIntent().getStringExtra("deliveryNumber");
                deliveryType = getIntent().getStringExtra("deliveryType");
                deliveryTypeName = getIntent().getStringExtra("deliveryTypeName");
                qtychange = getIntent().getStringExtra("qtychange");
                payment_type = getIntent().getStringExtra("payment_type");
                departmentId = getIntent().getStringExtra("departmentId");
                isPickUpOrder = getIntent().getStringExtra("isPickUpOrder");
                deliveryNumberLoadIn = getIntent().getStringExtra("deliveryNumberLoadIn");
                dlnId = getIntent().getStringExtra("dlnId");
                type = getIntent().getStringExtra("type");
                invoice_status = getIntent().getStringExtra("invoice_status");
                dspOrderId = getIntent().getStringExtra("dsp_ord_id");




            } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");
        header_id = savedInstanceState.getString("header_id");
        isPage = savedInstanceState.getString("isPage");
        comments = savedInstanceState.getString("comments");
        routeType = savedInstanceState.getString("routeType");
        transaction_id = savedInstanceState.getString("transaction_id");
        is_order_promo = savedInstanceState.getString("is_order_promo");
        payment_type = savedInstanceState.getString("payment_type");
        Type = savedInstanceState.getString("Type");
        pKey = savedInstanceState.getString("pKey");
        salID = savedInstanceState.getString("salID");
        if (isPage.equals("recentSales") || isPage.equals("orderDelivery")) {
            salID = savedInstanceState.getString("salID");
            headIdRecent = savedInstanceState.getString("headIdRecent");
            order_Number = savedInstanceState.getString("order_Number");
        }

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("header_id", header_id);
        outState.putString("isPage", isPage);
        outState.putString("header_id", comments);
        outState.putString("routeType", routeType);
        outState.putString("transaction_id", transaction_id);
        outState.putString("is_order_promo", is_order_promo);
        outState.putString("payment_type", payment_type);
        outState.putString("Type", Type);
        outState.putString("pKey", pKey);
        outState.putString("salID", salID);
        if (isPage.equals("recentSales") || isPage.equals("orderDelivery")) {
            outState.putString("salID", salID);
            outState.putString("headIdRecent", headIdRecent);
            outState.putString("order_Number", order_Number);
        }

        outState.putString("customer_id", customer_id);
        outState.putString("transaction_id", transaction_id);
        outState.putString("isPage", isPage);
        outState.putString("trans_id", trans_id);
        outState.putString("header_id",header_id );
        outState.putString("routeType", routeType);
        outState.putString("dsp_id", dsp_id);
        outState.putString("deliveryNumber", deliveryNumber);
        outState.putString("deliveryType", deliveryType);
        outState.putString("deliveryTypeName", deliveryTypeName);
        outState.putString("qtychange", qtychange);
        outState.putString("payment_type", payment_type);
        outState.putString("departmentId", departmentId);
        outState.putString("isPickUpOrder", isPickUpOrder);
        outState.putString("deliveryNumberLoadIn", deliveryNumberLoadIn);
        outState.putString("dlnId", dlnId);
        outState.putString("type", type);
        outState.putString("invoice_status", invoice_status);
        outState.putString("dsp_ord_id", dspOrderId);

    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
//        try
        {
            StockTableAdapter.init(this);
            PromotionTableAdapter.init(this);
            PrinterTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            CustomerTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            PromoQualificationTableAdapter.init(this);
            PromoAssignmentTableAdapter.init(this);
            PromoRangeTableAdapter.init(this);
            SalesOrderHeaderTableAdapter.init(this);
            SalesOrderDetailTableAdapter.init(this);
            NewCollectionHeaderTableAdapter.init(this);
            RouteTableAdapter.init(this);
            NewCollectionDetailTableAdapter.init(this);
            CusOrderAmtTableAdapter.init(this);
            SalesTransactionDeliveryDetailTableAdapter.init(this);
            SalesTransactionDetailTableAdapter.init(this);
            AssignmentQtyTableAdapter.init(this);
            QualificationQtyTableAdapter.init(this);
            LineItemDiscTableAdapter.init(this);
            PromotionDetailAssignmentTableAdapter.init(this);
            PromotionDetailQualificationTableAdapter.init(this);
            OrderRequestImageAndPdfTableAdapter.init(this);
            SlabRangeTableAdapter.init(this);
            PromotionDetailSlabRangeSLTableAdapter.init(this);
            PromotionDetailSlabRangeTableAdapter.init(this);
            SalesTransactionHeaderTableAdapter.init(this);
            FreeGoodTempPromoTableAdapter.init(this);
            FreeGoodTempBatchAdapter.init(this);
            FGValueTempTableAdapter.init(this);
            SalesBatchTableAdapter.init(this);
            RecentOrderDeliveryDetailTableAdapter.init(this);
            DeliveryStatusTableAdapter.init(this);
            TemporarySalesBatchTableAdapter.init(this);
            TemporarySalesRequestTableAdapter.init(this);
            super.onCreate(savedInstanceState);

            setContentView(R.layout.activity_promotion_review1);

            FreeGoodTempBatchAdapter.deleteBatchTable();
            FreeGoodTempPromoTableAdapter.deleteBatchTable();
            getIntentValues();
            cast();
            initValuesToViews();
            initCustomerRecyclerView();
            if (LoginSharedPref.getRouteType().equals("DL"))
            total = RecentOrderDeliveryDetailTableAdapter.DelFgQty(salID);
            getmasterdata();
            getPromotiondata(1);
            if (tvNoData.getVisibility() == View.VISIBLE) {
                // tvNoData is visible
                rlPromotionRecalculation.setVisibility(View.GONE);
            }

            listeners();
            if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        }
//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
//        }

    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Unregister the receiver when not needed anymore
        //unregisterReceiver(broadcast_reciever);
    }


    private String[] getQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0","0","0"};
        try
        {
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
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line8 " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

        return returnArray;
    }
    private String[] getQtyDistributionDb(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0","0","0"};
        try
        {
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
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line9 " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

        return returnArray;
    }

    private String[] getLQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0","0","0"};
        try
        {
            if (Integer.parseInt(totalQty) != 0) {
                int total = Integer.parseInt(totalQty);
                for (int i = 0; i < uomList.size(); i++) {
                    if (total % Integer.parseInt(uomList.get(i).getUpc()) == 0) {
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
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line10 " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

        return returnArray;
    }
    private String[] getLQtyDistributionDb(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0","0","0"};
        try
        {
            if (Double.parseDouble(totalQty) != 0) {
                double total = Double.parseDouble(totalQty);
                for (int i = 0; i < uomList.size(); i++) {
                    if (total % Double.parseDouble(uomList.get(i).getUpc()) == 0) {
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
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line11 " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

        return returnArray;
    }



    private void getmasterdata() {
//        try
        {
            clearData();
            pomotionList.clear();
            pomotionList.addAll(PromotionTableAdapter.GetAllPromotions(customer_id));
            for (int i = 0; i < pomotionList.size(); i++) {

                // ArrayList<PromotionListDataModel> list = new ArrayList<>();
                String prmID = pomotionList.get(i).getPrmId();
                String promoQual = pomotionList.get(i).getPromoQualID();
                String promoAssign = pomotionList.get(i).getPromoAssignID();
                PromoQualList.clear();
                if (routeType.equals("OR")) {
                    PromoQualList.addAll(PromoQualificationTableAdapter.GetAllQualificationItemOrder(customer_id, promoQual));
                } else if (routeType.equals("DL")||routeType.equals("LDL")) {
                    PromoQualList.addAll(PromoQualificationTableAdapter.GetAllQualificationItemDelivery(customer_id, promoQual));
                } else {
                    PromoQualList.addAll(PromoQualificationTableAdapter.GetAllQualificationItemSales(customer_id, promoQual));
                }
                ArrayList<PromoQualificationDataModel> PromoQualArray = new ArrayList<>();
                for (int l = 0; l < PromoQualList.size(); l++) {
                    PromoQualificationDataModel model = new PromoQualificationDataModel();
                    model.setQlh_ID(PromoQualList.get(l).getQlh_ID());
                    model.setQld_prd_ID(PromoQualList.get(l).getQld_prd_ID());
                    PromoQualArray.add(model);

                }
                pomotionList.get(i).setPromoQualification(PromoQualArray);

                PromoAssignList.clear();
                if (routeType.equals("OR")) {
                    PromoAssignList.addAll(PromoAssignmentTableAdapter.GetAllAssignmentItemOrder(customer_id, promoAssign));
                } else if (routeType.equals("DL")||routeType.equals("LDL")) {
                    PromoAssignList.addAll(PromoAssignmentTableAdapter.GetAllAssignmentItemDelivery(customer_id, promoAssign));
                } else {
                    PromoAssignList.addAll(PromoAssignmentTableAdapter.GetAllAssignmentItemSales(customer_id, promoAssign));
                }
                ArrayList<PromoAssignmentDataModel> PromoAssignArray = new ArrayList<>();
                for (int k = 0; k < PromoAssignList.size(); k++) {
                    PromoAssignmentDataModel model = new PromoAssignmentDataModel();
                    model.setAsh_ID(PromoAssignList.get(k).getAsh_ID());
                    model.setAsd_ash_ID(PromoAssignList.get(k).getAsd_ash_ID());
                    PromoAssignArray.add(model);

                }
                pomotionList.get(i).setPromoAssignment(PromoAssignArray);

                PromoRangeList.clear();
                PromoRangeList.addAll(PromoRangeTableAdapter.GetRangeValue(prmID));
                ArrayList<PromoRangeDataModel> PromoRangeArray = new ArrayList<>();
                for (int j = 0; j < PromoRangeList.size(); j++) {
                    PromoRangeDataModel model = new PromoRangeDataModel();
                    model.setPrm_ID(PromoRangeList.get(j).getPrm_ID());
                    model.setPrr_ID(PromoRangeList.get(j).getPrr_ID());
                    model.setPrr_Value(PromoRangeList.get(j).getPrr_Value());
                    model.setPrr_MinValue(PromoRangeList.get(j).getPrr_MinValue());
                    model.setPrr_MaxValue(PromoRangeList.get(j).getPrr_MaxValue());
                    PromoRangeArray.add(model);

                }

                pomotionList.get(i).setPromoRange(PromoRangeArray);
            }
        }
//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
//        }

    }

    private void getPromotiondata(int number) {        //number 0 for previous and 1 for next
//        try
        {


            for (int i = 0; i < pomotionList.size(); i++) {         //promotion start

                //tvpriceassqty.setText("Ass. Qty");

                if (Integer.parseInt(pomotionList.get(i).getKeyID()) == Pageno) {   // page no checking start

                    if (String.valueOf(pomotionList.get(i).getPrt_value()).equals("FG") && String.valueOf(pomotionList.get(i).getPrm_Eligibility()).equals("Q")) {

                        tv_promo_amount.setVisibility(View.INVISIBLE);
                        tvvaluepromotionbalance.setVisibility(View.INVISIBLE);

                        tvmaxAllowedtotalQtyinpcsnew.setVisibility(View.VISIBLE);

                        // FG start
                        //tvpriceassqty.setText("Ass. Qty");
                        //promotype="FG";
                        int TotalQualified = 0;
                        int TotalPromoQty = 0;
                        int free_qty = 0;
                        int unitpercase = 0;
                        QualQtyArray.clear();
                        for (int j = 0; j < pomotionList.get(i).getPromoQualification().size(); j++) {
                            String weighingItem = RouteItemsTableAdapter.getWeighingItem(pomotionList.get(i).getPromoQualification().get(j).getQld_prd_ID());
                            if (routeType.equals("OR")) {
                                if (weighingItem.equals("N")) {
                                    ArrayList<SalesOrderDetailsDataModel> data = SalesOrderDetailTableAdapter.getNewCollectionDetailsItem(header_id, pomotionList.get(i).getPromoQualification().get(j).getQld_prd_ID());

                                    for (int k = 0; k < data.size(); k++) {
                                        //unitpercase=Integer.parseInt(data.get(i).getUpc());
                                        TotalQualified = TotalQualified + Integer.parseInt(data.get(k).getOdd_TotalQty());
                                        if (Double.parseDouble(data.get(k).getOdd_TotalQty()) > 0) {


                                            QualificationQtyDataModel model = new QualificationQtyDataModel();
                                            model.setPrm_ID(pomotionList.get(i).getPrmId());
                                            model.setQual_ID(pomotionList.get(i).getPromoQualID());
                                            model.setItm_ID(data.get(k).getCld_itm_id());
                                            model.setTotQty(data.get(k).getOdd_TotalQty());
                                            model.setSelectedHigherUom(data.get(k).getH_uom_id());
                                            model.setSelectedLowerUom(data.get(k).getL_uom_id());
//                                        model.setCsQty(data.get(k).getH_uom_qty());
//                                        model.setPcQty(data.get(k).getL_uom_qty());
                                            model.setCsQty(data.get(k).getCaseQty());
                                            model.setPcQty(data.get(k).getPieceQty());
                                            QualQtyArray.add(model);

                                        }
                                    }
                                }
                            }
                            else if (routeType.equals("SL")) {
                                if (weighingItem.equals("N")) {
                                    ArrayList<SalesDetailDataModel> data = SalesTransactionDetailTableAdapter.getSalesDetailsItem(pomotionList.get(i).getPromoQualification().get(j).getQld_prd_ID(), "SL");
                                    for (int k = 0; k < data.size(); k++) {
                                        //unitpercase=Integer.parseInt(data.get(i).getUpc());
                                        TotalQualified = TotalQualified + Integer.parseInt(data.get(k).getOdd_TotalQty());
                                        if (Double.parseDouble(data.get(k).getOdd_TotalQty()) > 0) {
                                            QualificationQtyDataModel model = new QualificationQtyDataModel();
                                            model.setPrm_ID(pomotionList.get(i).getPrmId());
                                            model.setQual_ID(pomotionList.get(i).getPromoQualID());
                                            model.setItm_ID(data.get(k).getCld_itm_id());
                                            model.setTotQty(data.get(k).getOdd_TotalQty());
                                            model.setSelectedHigherUom(data.get(k).getH_uom_id());
                                            model.setSelectedLowerUom(data.get(k).getL_uom_id());
                                            model.setCsQty(data.get(k).getH_uom_qty());
                                            model.setPcQty(data.get(k).getL_uom_qty());
                                            QualQtyArray.add(model);

                                        }
                                    }
                                }
                            }
                            else  if (routeType.equals("DL")){
                                if (weighingItem.equals("N")) {
                                    ArrayList<SalesDetailDataModel> data = SalesTransactionDetailTableAdapter.getSalesDetailsItem(pomotionList.get(i).getPromoQualification().get(j).getQld_prd_ID(), "SL");
                                    for (int k = 0; k < data.size(); k++) {
                                        //unitpercase=Integer.parseInt(data.get(i).getUpc());

                                        int  DelQty= Integer.parseInt(data.get(k).getH_uom_qty())*Integer.parseInt(data.get(k).getH_uom_upc()) +Integer.parseInt(data.get(k).getL_uom_qty())*Integer.parseInt(data.get(k).getL_uom_upc()) ;
                                        TotalQualified = TotalQualified + DelQty;
                                        if (Double.parseDouble(data.get(k).getOdd_TotalQty()) > 0) {
                                            QualificationQtyDataModel model = new QualificationQtyDataModel();
                                            model.setPrm_ID(pomotionList.get(i).getPrmId());
                                            model.setQual_ID(pomotionList.get(i).getPromoQualID());
                                            model.setItm_ID(data.get(k).getCld_itm_id());
                                            model.setTotQty(data.get(k).getOdd_TotalQty());
                                            model.setSelectedHigherUom(data.get(k).getH_uom_id());
                                            model.setSelectedLowerUom(data.get(k).getL_uom_id());
                                            model.setCsQty(data.get(k).getH_uom_qty());
                                            model.setPcQty(data.get(k).getL_uom_qty());
                                            QualQtyArray.add(model);

                                        }
                                    }
                                }
                            }
                            else{

                                if (weighingItem.equals("N")) {
                                    ArrayList<SalesDetailDataModel> data = SalesTransactionDeliveryDetailTableAdapter.getSalesDetailsItem(pomotionList.get(i).getPromoQualification().get(j).getQld_prd_ID(), "OR");
                                    for (int k = 0; k < data.size(); k++) {
                                        //unitpercase=Integer.parseInt(data.get(i).getUpc());
                                        int  DelQty=0;
                                                if(routeType.equals("LDL"))
                                                     DelQty= Integer.parseInt(data.get(k).getH_uom_qty())*Integer.parseInt(RouteItemsSelUOMTableAdapter.getUpc(data.get(k).getCld_itm_id(),data.get(k).getH_uom_id())) +Integer.parseInt(data.get(k).getL_uom_qty())*Integer.parseInt(RouteItemsSelUOMTableAdapter.getUpc(data.get(k).getCld_itm_id(),data.get(k).getH_uom_id())) ;
                                                else
                                                    DelQty=Integer.parseInt(data.get(k).getH_uom_qty())*Integer.parseInt(data.get(k).getH_uom_upc()) +Integer.parseInt(data.get(k).getL_uom_qty())*Integer.parseInt(data.get(k).getL_uom_upc()) ;
                                        TotalQualified = TotalQualified + DelQty;
                                        if (Double.parseDouble(data.get(k).getOdd_TotalQty()) > 0) {
                                            QualificationQtyDataModel model = new QualificationQtyDataModel();
                                            model.setPrm_ID(pomotionList.get(i).getPrmId());
                                            model.setQual_ID(pomotionList.get(i).getPromoQualID());
                                            model.setItm_ID(data.get(k).getCld_itm_id());
                                            model.setTotQty(data.get(k).getOdd_TotalQty());
                                            model.setSelectedHigherUom(data.get(k).getH_uom_id());
                                            model.setSelectedLowerUom(data.get(k).getL_uom_id());
                                            model.setCsQty(data.get(k).getH_uom_qty());
                                            model.setPcQty(data.get(k).getL_uom_qty());
                                            QualQtyArray.add(model);

                                        }
                                    }
                                }
                            }

                        }

                        int MaxFreeAllowed = 0;
                        if (TotalQualified > 0) {
                            for (int l = 0; l < pomotionList.get(i).getPromoRange().size(); l++) {
                                int range_hi = pomotionList.get(i).getPromoRange().get(l).getPrr_MaxValue();
                                int range_low = pomotionList.get(i).getPromoRange().get(l).getPrr_MinValue();
                                if (Integer.parseInt(pomotionList.get(i).getPrmRepeatRange()) == 0) {

                                    Double newData = new Double(pomotionList.get(i).getPromoRange().get(l).getPrr_Value());
                                    // convert into int
                                    int value = newData.intValue();
                                    if ((TotalQualified >= range_low) &&
                                            (TotalQualified <= range_hi)) {
                                        TotalPromoQty = TotalPromoQty + value;
                                        //Slab value
                                        SlabRangeTableAdapter.deleteData(pomotionList.get(i).getPrmId());
                                        SlabRangeTableAdapter.insertAllQualificationItems(pomotionList.get(i).getPrmId(), String.valueOf(range_low), String.valueOf(range_hi));

                                    }
                                } else {
                                    Double newData = new Double(pomotionList.get(i).getPromoRange().get(l).getPrr_Value());
                                    int value = newData.intValue();
                                    TotalPromoQty = (TotalQualified / range_low) *
                                            value;
                                }
                            }
                        }
                        if (TotalPromoQty > 0) {
                            if (FirstSuccesspageno == -1) {
                                FirstSuccesspageno = Pageno;
                            }
                            MaxFreeAllowed += TotalPromoQty;
                            TotPdRecalculate = String.valueOf(MaxFreeAllowed);
                            LastSuccesspageno = Pageno;
                        }
                        int higheruom = 1;
                        int loweruom = 1;
                        if (MaxFreeAllowed == 0) {
                            if (number == 0) {
                                Pageno = Pageno - 1;
                                getPromotiondata(0);
                                break;
                            } else {
                                Pageno = Pageno + 1;
                            }
                            if (Pageno == pomotionList.size()) {
                                Pageno = LastSuccesspageno;

                                if (FirstSuccesspageno >= 0) {
                                    tvNoData.setVisibility(View.GONE);
                                    promoheading.setVisibility(View.VISIBLE);
                                    gridheading.setVisibility(View.VISIBLE);
                                } else {
                                    tvNoData.setVisibility(View.VISIBLE);
                                    promoheading.setVisibility(View.GONE);
                                    gridheading.setVisibility(View.GONE);
                                }
                                if (FirstSuccesspageno >= 0) {

                                    if (routeType.equals("OR")) {
                                        //registerReceiver(broadcast_reciever, new IntentFilter("order"));
                                        //Intent intent = new Intent(PromotionReviewActivity.this, OrderRequestConfirmationActivity.class);
                                        Intent intent = new Intent(PromotionReviewActivity.this, CollectionSummaryActivity.class);

                                        intent.putExtra("customer_id", customer_id);
                                        intent.putExtra("pKey", pKey);
                                        intent.putExtra("isPage", isPage);
                                        intent.putExtra("Type", Type);
                                        intent.putExtra("header_id", header_id);
                                        intent.putExtra("payment_type", payment_type);
                                        intent.putExtra("transaction_id", transaction_id);
                                        intent.putExtra("collectionNumber", "");
                                        if (isPage.equals("edit")) {
                                            intent.putExtra("remarks", comments);
                                        }
                                        if (isPage.equals("recent")) {
                                            intent.putExtra("ordNumber",ordNumber);
                                        } else {
                                            intent.putExtra("orderNumber",orderNumber);
                                        }
                                        intent.putExtra("List", "0");
                                        startActivity(intent);
                                        finish();
//                                    startActivityForResult(intent,1);

//                                    ConfirmDialogFragment confirmDialog = new ConfirmDialogFragment();
//                                    Bundle bundle = new Bundle();
//                                    bundle.putString("isPage", isPage);
//                                    bundle.putString("pKey", pKey);
//                                    if (isPage.equals("edit")) {
//                                        //Log.d("rem", comments);
//                                        bundle.putString("remarks", comments);
//                                    }
//                                    bundle.putString("List", "0");
//                                    confirmDialog.setArguments(bundle);
//                                    confirmDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
                                    }
//                                    else if(routeType.equals("LDL")){
//
//                                        int pKey = Integer.parseInt(SalesTransactionDeliveryDetailTableAdapter.getTransctionkey());
//                                        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
//                                        ArrayList<ItemsHigherLowerUOMDataModel> higheruomlist = new ArrayList<>();
//                                        ArrayList<ItemsHigherLowerUOMDataModel> loweruomlist = new ArrayList<>();
//                                        AssgnQtyArray.clear();
//                                        AssgnQtyArray = AssignmentQtyTableAdapter.getPromotionItemsQty();
//                                        for (int p = 0; p < AssgnQtyArray.size(); p++) {
//                                            SalesDetailDataModel list = new SalesDetailDataModel();
//                                            list.setCld_clr_id(String.valueOf(pKey));
//                                            list.setCld_itm_id(AssgnQtyArray.get(p).getItm_ID());
//                                            list.setSpec(RouteItemsTableAdapter.getSpec(AssgnQtyArray.get(p).getItm_ID()));
//                                            list.setCasePrice("0");
//                                            list.setTransactionType("FG");
//                                            list.setPiecePrice("0");
//
//
//                                            list.setLineTotal("0");
//                                            list.setOdd_TotalQty(AssgnQtyArray.get(p).getTotQty());
//                                            list.setVatPercent("0");
//                                            //list.setDiscount(0.0);
//                                            list.setElgretpieceQty("0");
//                                            list.setElgretcaseQty("0");
//                                            list.setRet_Invoice_No("0");
//                                            list.setRsn_id("");
//
//                                            list.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(AssgnQtyArray.get(p).getItm_ID()));
//                                            list.setSelectedHigherUom("0");
//                                            list.setSelectedLowerUom("0");
//                                            //list.setCasePrice("0.00");
//                                            //list.setPiecePrice("0.00");
//                                            list.setLowerUpc("0");
//                                            list.setHigherUpc("0");
//
////                                        higheruomlist=RouteItemsSelUOMTableAdapter.getHigherUom(AssgnQtyArray.get(p).getItm_ID(),Integer.parseInt(AssgnQtyArray.get(p).getTotQty()));
////                                        String HigherUOMname=higheruomlist.get(0).getUomName();
////                                        higheruom=Integer.parseInt(higheruomlist.get(0).getUpc());
////                                        loweruomlist=RouteItemsSelUOMTableAdapter.getLowerUom(AssgnQtyArray.get(p).getItm_ID(),Integer.parseInt(AssgnQtyArray.get(p).getTotQty()));
////                                        int upc=1;// Integer.parseInt(RouteItemsTableAdapter.getPrdUpc(AssgnQtyArray.get(p).getItm_ID()));
////                                        String LowerUOMname=loweruomlist.get(0).getUomName();
////                                        loweruom=Integer.parseInt(loweruomlist.get(0).getUpc());
//
//
//                                            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
//                                            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(AssgnQtyArray.get(p).getItm_ID()));
//
//                                            String[] returnArrayH = getQtyDistribution(uomList, AssgnQtyArray.get(p).getTotQty());
//                                            int higheruomqty = Integer.parseInt(returnArrayH[1]);
//                                            String HigherUOMname = returnArrayH[3];
//                                            higheruom = Integer.parseInt(returnArrayH[4]);
//
//                                            String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
//                                            int hloweruomqty = Integer.parseInt(returnArrayL[1]);
//                                            String LowerUOMname = returnArrayL[3];
//                                            loweruom = Integer.parseInt(returnArrayL[4]);
//
//
//                                            int csQty = Integer.parseInt(AssgnQtyArray.get(p).getTotQty()) / higheruom;
//                                            int pcQty = 0;
//                                            try {
//                                                pcQty = Integer.parseInt(AssgnQtyArray.get(p).getTotQty()) / loweruom;
//                                            } catch (Exception ex) {
//                                                pcQty = 0;
//                                            }
//
//                                            list.setCaseQty(String.valueOf(csQty));
//                                            list.setPieceQty(String.valueOf(pcQty));
//                                            list.setUpc(String.valueOf(upc));
//
//
//                                            list.setH_uom_qty(String.valueOf(AssgnQtyArray.get(p).getCsQty()));
//                                            list.setL_uom_qty(String.valueOf(AssgnQtyArray.get(p).getPcQty()));
//                                            list.setH_uom_upc(String.valueOf(AssgnQtyArray.get(p).getHuomupc()));
//                                            list.setL_uom_upc(String.valueOf(AssgnQtyArray.get(p).getLuomupc()));
//                                            list.setH_uom_id(String.valueOf(AssgnQtyArray.get(p).getHuomid()));
//                                            list.setL_uom_id(String.valueOf(AssgnQtyArray.get(p).getLuomid()));
//                                            //list.setH_uom_price("0.00");
//                                            //list.setL_uom_price("0.00");
//
//                                            list.setCasePrice(RouteItemsSelUOMTableAdapter.getUomPrice(AssgnQtyArray.get(p).getItm_ID(), AssgnQtyArray.get(p).getHuomid()));
//                                            list.setPiecePrice(RouteItemsSelUOMTableAdapter.getUomPrice(AssgnQtyArray.get(p).getItm_ID(), AssgnQtyArray.get(p).getLuomid()));
//
//
//                                            list.setH_uom_price(RouteItemsSelUOMTableAdapter.getUomPrice(AssgnQtyArray.get(p).getItm_ID(), AssgnQtyArray.get(p).getHuomid()));
//                                            list.setL_uom_price(RouteItemsSelUOMTableAdapter.getUomPrice(AssgnQtyArray.get(p).getItm_ID(), AssgnQtyArray.get(p).getLuomid()));
//
//                                            model.add(list);
//                                        }
//                                        SalesTransactionDeliveryDetailTableAdapter.insertAllSalesDetails(model);
//
//                                        RecalculateSalesDetails();
//                                        RecalculateSalesDetailsForPromInvoice();
//
//
//                                        {
//                                            Assign_list_temp.clear();
//                                            Assign_list_temp = AssignmentQtyTableAdapter.getPromotionItemsQtyByPrmid();
//                                            for (int k = 0; k < Assign_list_temp.size(); k++) {
//                                                int totalQtyInPieces = Integer.parseInt(Assign_list_temp.get(k).getTotQty());
//                                                String loweruomid = RouteItemsSelUOMTableAdapter.getMinUpcIdNew(Assign_list_temp.get(k).getItm_ID());
//                                                AssignmentQtyTableAdapter.updateqty(Assign_list_temp.get(k).getItm_ID(), Assign_list_temp.get(k).getPrm_ID(), totalQtyInPieces, loweruomid);
//                                            }
//                                            Assign_list_temp.clear();
//                                            Assign_list_temp = AssignmentQtyTableAdapter.getPromotionItemsQtyNew();
////                                            for (int j = 0; j < Assign_list_temp.size(); j++) {
////
////                                                //ArrayList<SalesDetailDataModel> datatemp=SalesTransactionDetailTableAdapter.getfgqtybyitemid(Assign_list_temp.get(i).getItm_ID());
////                                                //for (int a = 0; a < datatemp.size(); a++) {
////                                                int prmqty = Integer.parseInt(Assign_list_temp.get(j).getTotQty());
////                                                String loweruomid = RouteItemsSelUOMTableAdapter.getMinUpcIdNew(Assign_list_temp.get(j).getItm_ID());
////                                                SalesTransactionDetailTableAdapter.updateQtyWithprmdatanew(Assign_list_temp.get(j).getItm_ID(), "FG", prmqty, loweruomid);
////                                            }
//                                            Intent intent = new Intent(PromotionReviewActivity.this, DeliveryPromotionActivity.class);
//                                            intent.putExtra("customer_id", customer_id);
//                                            intent.putExtra("trans_id", transaction_id);
//                                            intent.putExtra("transaction_id", transaction_id);
//                                            intent.putExtra("payment_type", payment_type);
//                                            intent.putExtra("isPage", isPage);
//                                            intent.putExtra("dsp_id", salID);
//                                            intent.putExtra("headIdRecent", headIdRecent);
//                                            intent.putExtra("order_Number", order_Number);
//                                            startActivity(intent);
//                                            Toast.makeText(this, getResources().getString(R.string.Sales_Request_added_successfully), Toast.LENGTH_SHORT).show();
//                                            finish();
//                                        }
//                                    }
                                    else {

                                        int pKey = Integer.parseInt(SalesTransactionDeliveryDetailTableAdapter.getTransctionkey());
                                        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
                                        ArrayList<ItemsHigherLowerUOMDataModel> higheruomlist = new ArrayList<>();
                                        ArrayList<ItemsHigherLowerUOMDataModel> loweruomlist = new ArrayList<>();
                                        AssgnQtyArray.clear();
                                        AssgnQtyArray = AssignmentQtyTableAdapter.getPromotionItemsQty();
                                        for (int p = 0; p < AssgnQtyArray.size(); p++) {
                                            SalesDetailDataModel list = new SalesDetailDataModel();
                                            list.setCld_clr_id(String.valueOf(pKey));
                                            list.setCld_itm_id(AssgnQtyArray.get(p).getItm_ID());
                                            list.setSpec(RouteItemsTableAdapter.getSpec(AssgnQtyArray.get(p).getItm_ID()));
                                            list.setCasePrice("0");
                                            list.setTransactionType("FG");
                                            list.setPiecePrice("0");


                                            list.setLineTotal("0");
                                            list.setOdd_TotalQty(AssgnQtyArray.get(p).getTotQty());
                                            list.setVatPercent("0");
                                            //list.setDiscount(0.0);
                                            list.setElgretpieceQty("0");
                                            list.setElgretcaseQty("0");
                                            list.setRet_Invoice_No("0");
                                            list.setRsn_id("");

                                            list.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(AssgnQtyArray.get(p).getItm_ID()));
                                            list.setSelectedHigherUom("0");
                                            list.setSelectedLowerUom("0");
                                            //list.setCasePrice("0.00");
                                            //list.setPiecePrice("0.00");
                                            list.setLowerUpc("0");
                                            list.setHigherUpc("0");

//                                        higheruomlist=RouteItemsSelUOMTableAdapter.getHigherUom(AssgnQtyArray.get(p).getItm_ID(),Integer.parseInt(AssgnQtyArray.get(p).getTotQty()));
//                                        String HigherUOMname=higheruomlist.get(0).getUomName();
//                                        higheruom=Integer.parseInt(higheruomlist.get(0).getUpc());
//                                        loweruomlist=RouteItemsSelUOMTableAdapter.getLowerUom(AssgnQtyArray.get(p).getItm_ID(),Integer.parseInt(AssgnQtyArray.get(p).getTotQty()));
//                                        int upc=1;// Integer.parseInt(RouteItemsTableAdapter.getPrdUpc(AssgnQtyArray.get(p).getItm_ID()));
//                                        String LowerUOMname=loweruomlist.get(0).getUomName();
//                                        loweruom=Integer.parseInt(loweruomlist.get(0).getUpc());


                                            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                                            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(AssgnQtyArray.get(p).getItm_ID()));

                                            String[] returnArrayH = getQtyDistribution(uomList, AssgnQtyArray.get(p).getTotQty());
                                            int higheruomqty = Integer.parseInt(returnArrayH[1]);
                                            String HigherUOMname = returnArrayH[3];
                                            higheruom = Integer.parseInt(returnArrayH[4]);

                                            String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
                                            int hloweruomqty = Integer.parseInt(returnArrayL[1]);
                                            String LowerUOMname = returnArrayL[3];
                                            loweruom = Integer.parseInt(returnArrayL[4]);


                                            int csQty = Integer.parseInt(AssgnQtyArray.get(p).getTotQty()) / higheruom;
                                            int pcQty = 0;
                                            try {
                                                pcQty = Integer.parseInt(AssgnQtyArray.get(p).getTotQty()) / loweruom;
                                            } catch (Exception ex) {
                                                pcQty = 0;
                                            }

                                            list.setCaseQty(String.valueOf(csQty));
                                            list.setPieceQty(String.valueOf(pcQty));
                                            list.setUpc(String.valueOf(upc));


                                            list.setH_uom_qty(String.valueOf(AssgnQtyArray.get(p).getCsQty()));
                                            list.setL_uom_qty(String.valueOf(AssgnQtyArray.get(p).getPcQty()));
                                            list.setH_uom_upc(String.valueOf(AssgnQtyArray.get(p).getHuomupc()));
                                            list.setL_uom_upc(String.valueOf(AssgnQtyArray.get(p).getLuomupc()));
                                            list.setH_uom_id(String.valueOf(AssgnQtyArray.get(p).getHuomid()));
                                            list.setL_uom_id(String.valueOf(AssgnQtyArray.get(p).getLuomid()));
                                            //list.setH_uom_price("0.00");
                                            //list.setL_uom_price("0.00");

                                            list.setCasePrice(RouteItemsSelUOMTableAdapter.getUomPrice(AssgnQtyArray.get(p).getItm_ID(), AssgnQtyArray.get(p).getHuomid()));
                                            list.setPiecePrice(RouteItemsSelUOMTableAdapter.getUomPrice(AssgnQtyArray.get(p).getItm_ID(), AssgnQtyArray.get(p).getLuomid()));


                                            list.setH_uom_price(RouteItemsSelUOMTableAdapter.getUomPrice(AssgnQtyArray.get(p).getItm_ID(), AssgnQtyArray.get(p).getHuomid()));
                                            list.setL_uom_price(RouteItemsSelUOMTableAdapter.getUomPrice(AssgnQtyArray.get(p).getItm_ID(), AssgnQtyArray.get(p).getLuomid()));

                                            model.add(list);
                                        }
                                        SalesTransactionDeliveryDetailTableAdapter.insertAllSalesDetails(model);

                                        RecalculateSalesDetails();
                                        RecalculateSalesDetailsForPromInvoice();

                                        if (isPage.equals("orderDelivery")) {
                                            Intent intent = new Intent(PromotionReviewActivity.this, InvoiceSummaryActivity.class);
                                            intent.putExtra("customer_id", customer_id);
                                            intent.putExtra("transaction_id", transaction_id);
                                            intent.putExtra("payment_type", payment_type);
                                            intent.putExtra("isPage", isPage);
                                            intent.putExtra("salID", salID);
                                            intent.putExtra("headIdRecent", headIdRecent);
                                            intent.putExtra("order_Number", order_Number);
                                            startActivity(intent);
                                            finish();
                                        }
                                        else {
                                            Assign_list_temp.clear();
                                            Assign_list_temp = AssignmentQtyTableAdapter.getPromotionItemsQtyByPrmid();
                                            for (int k = 0; k < Assign_list_temp.size(); k++) {
                                                int totalQtyInPieces = Integer.parseInt(Assign_list_temp.get(k).getTotQty());
                                                String loweruomid = RouteItemsSelUOMTableAdapter.getMinUpcIdNew(Assign_list_temp.get(k).getItm_ID());
                                                AssignmentQtyTableAdapter.updateqty(Assign_list_temp.get(k).getItm_ID(), Assign_list_temp.get(k).getPrm_ID(), totalQtyInPieces, loweruomid);
                                            }
                                            Assign_list_temp.clear();
                                            Assign_list_temp = AssignmentQtyTableAdapter.getPromotionItemsQtyNew();
                                            for (int j = 0; j < Assign_list_temp.size(); j++) {

                                                //ArrayList<SalesDetailDataModel> datatemp=SalesTransactionDetailTableAdapter.getfgqtybyitemid(Assign_list_temp.get(i).getItm_ID());
                                                //for (int a = 0; a < datatemp.size(); a++) {
                                                int prmqty = Integer.parseInt(Assign_list_temp.get(j).getTotQty());
                                                String loweruomid = RouteItemsSelUOMTableAdapter.getMinUpcIdNew(Assign_list_temp.get(j).getItm_ID());
                                                SalesTransactionDetailTableAdapter.updateQtyWithprmdatanew(Assign_list_temp.get(j).getItm_ID(), "FG", prmqty, loweruomid);
                                            }
                                            Intent intent = new Intent(PromotionReviewActivity.this, DeliveryPromotionActivity.class);
                                            intent.putExtra("customer_id", customer_id);
                                            intent.putExtra("trans_id", transaction_id);
                                            intent.putExtra("transaction_id", transaction_id);
                                            intent.putExtra("payment_type", payment_type);
                                            intent.putExtra("isPage", isPage);
                                            intent.putExtra("dsp_id", salID);
                                            intent.putExtra("headIdRecent", headIdRecent);
                                            intent.putExtra("order_Number", order_Number);


                                            intent.putExtra("headIdRecent", headIdRecent);
                                            intent.putExtra("order_Number", order_Number);
                                            intent.putExtra("customer_id", customer_id);
                                            intent.putExtra("header_id", header_id);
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
                                            intent.putExtra("dsp_ord_id", dspOrderId);


                                            startActivity(intent);
                                            Toast.makeText(this, getResources().getString(R.string.Sales_Request_added_successfully), Toast.LENGTH_SHORT).show();
                                            finish();
                                        }
                                    }
                                }

                            }
                        } else
                        {
                            tvpriceassqty.setText(getResources().getString(R.string.ass_qty));
                            priceFlag = "Ass. Qty";
                            tvvanstkid.setText(getResources().getString(R.string.van_stock));
                            promotype = "FG";
                            if (languageManager.getLang().equals("en")) {
                                tvPromotionDecr.setText(pomotionList.get(i).getPrmDescription());
                            } else {
                                tvPromotionDecr.setText(pomotionList.get(i).getPrm_arabic_name());
                            }
                            tvPromotionId.setText(pomotionList.get(i).getPrmNumber());
                            tvPromotionId_no.setText(pomotionList.get(i).getPrmId());
                            tvPromotionstartdate.setText(pomotionList.get(i).getPrmStartDate());
                            tvPromotionenddate.setText(pomotionList.get(i).getPrmEndDate());
                            tvPromotiondesc.setText(pomotionList.get(i).getPrmDescription());
                            tvPromotiionarbdesc.setText(pomotionList.get(i).getPrm_arabic_name());
                            tvPromotionprtid.setText(pomotionList.get(i).getPrm_prt_id());
                            customer_promotion.setBackgroundResource(R.drawable.fg);
                            pomotionReview.clear();
                            ArrayList<ItemsHigherLowerUOMDataModel> higheruomlist = new ArrayList<>();
                            ArrayList<ItemsHigherLowerUOMDataModel> loweruomlist = new ArrayList<>();
                            ArrayList<ItemsHigherLowerUOMDataModel> Vanhigheruomlist = new ArrayList<>();
                            ArrayList<ItemsHigherLowerUOMDataModel> Vanloweruomlist = new ArrayList<>();
                            String ItmCode = "",ItmCode1 = "";
                            for (int j = 0; j < pomotionList.get(i).getPromoAssignment().size(); j++) {
                                //unitpercase=Integer.parseInt(data.get(i).getUpc());
                                PromotionReviewDataModel model = new PromotionReviewDataModel();
                                //String ItmCode = "";
                                if (String.valueOf(pomotionList.get(i).getPrm_Eligibility()).equals("V") ||String.valueOf(pomotionList.get(i).getPrm_Eligibility()).equals("Q") ||String.valueOf(pomotionList.get(i).getPrt_value()).equals("PLI-Q") || String.valueOf(pomotionList.get(i).getPrt_value()).equals("ALI-Q")){
                                    if (RouteItemsTableAdapter.getWeighingItem(pomotionList.get(i).getPromoAssignment().get(j).getAsd_ash_ID()).equals("N")){
                                        ItmCode1 = pomotionList.get(i).getPromoAssignment().get(j).getAsd_ash_ID();
                                    }
                                }
                                else
                                ItmCode1 = pomotionList.get(i).getPromoAssignment().get(j).getAsd_ash_ID();
                                ItmCode = pomotionList.get(i).getPromoAssignment().get(j).getAsd_ash_ID();
                                if (RouteItemsTableAdapter.getWeighingItem(ItmCode).equals("N")) {
                                    int upc = 1;//Integer.parseInt(RouteItemsTableAdapter.getPrdUpc(ItmCode));
                                    if (languageManager.getLang().equals("en")) {
                                        model.setItemName(RouteItemsTableAdapter.getSingleItemName(ItmCode));
                                    } else {
                                        model.setItemName(RouteItemsTableAdapter.getSingleArabicItemName(ItmCode));
                                    }

                                    model.setPrd_code(RouteItemsTableAdapter.getSingleItemCode(ItmCode));
                                    model.setSpec(RouteItemsTableAdapter.getSpec(ItmCode));
                                    model.setItemCode(ItmCode);
                                    model.setUpc(String.valueOf(upc));
                                    model.setPromotionType("FG");
                                    unitpercase = 1;//Integer.parseInt(RouteItemsTableAdapter.getPrdUpc(ItmCode));
                                    //model.setSoldCsQty(soldCsQty[i]);
                                    //model.setPcQty(pcQty[i]);
                                    //model.setAssCaseQty(assCaseQty[i]);
                                    //model.setAssPieceQty(assPieceQty[i]);

                                    int TotQty = 0;
                                    int csQty = 0;
                                    int pcQty = 0;
                                    String HigherUOMname = "Cs";
                                    String LowerUOMname = "Pc";
                                    if (routeType.equals("OR")) {
                                        TotQty = Integer.parseInt(SalesOrderDetailTableAdapter.GetFinalQty(ItmCode));
                                        csQty = Integer.parseInt(SalesOrderDetailTableAdapter.GetHUomQty(ItmCode));
                                        pcQty = Integer.parseInt(SalesOrderDetailTableAdapter.GetLUomQty(ItmCode));
                                        HigherUOMname = SalesOrderDetailTableAdapter.GetHUomName(ItmCode);
                                        LowerUOMname = SalesOrderDetailTableAdapter.GetLUomName(ItmCode, HigherUOMname);

                                    } else {

                                        TotQty = Integer.parseInt(SalesTransactionDetailTableAdapter.GetFinalQty(ItmCode, "'SL'"));
                                        csQty = Integer.parseInt(SalesTransactionDetailTableAdapter.GetHUomQty(ItmCode));
                                        pcQty = Integer.parseInt(SalesTransactionDetailTableAdapter.GetLUomQty(ItmCode));
                                        HigherUOMname = SalesTransactionDetailTableAdapter.GetHUomName(ItmCode);
                                        LowerUOMname = SalesTransactionDetailTableAdapter.GetLUomName(ItmCode, HigherUOMname);
                                    }

                                    model.setSoldtotQty(String.valueOf(TotQty));
                                    model.setSoldCsQty(String.valueOf(csQty));
                                    model.setPcQty(String.valueOf(pcQty));
                                    if (HigherUOMname.equals(LowerUOMname)) {
                                        LowerUOMname = "";
                                        model.setPcQty("");
                                    }

                                    model.setCs(HigherUOMname);
                                    model.setPc(LowerUOMname);
                                    int balcQty = 0;
                                    int balpQty = 0;

                                    int vanstkqty = Integer.parseInt(StockTableAdapter.getFinalQty(ItmCode));
                                    int saleqty = Integer.parseInt(SalesTransactionDetailTableAdapter.GetFinalQty(ItmCode, "'SL','FC'"));
                                    int totalFgQty = AssignmentQtyTableAdapter.getTotalQtyByItemId(ItmCode);
                                    int fgqty = Integer.parseInt(AssignmentQtyTableAdapter.GetFinalQty(ItmCode, pomotionList.get(i).getPromoAssignID()));

                                    vanstkqty = vanstkqty - saleqty - totalFgQty;
                                    if (routeType.equals("LDL")){
                                        ArrayList<DeliveryDetailNewDataModel> list = DeliveryDetailTableAdapter.getAllDeliverDetailsFGData(salID);
                                        for (int k = 0; k < list.size(); k++) {
                                            if (list.get(k).getItem_id().equals(ItmCode)) {
                                                String huomUpc = RouteItemsSelUOMTableAdapter.getUPC(list.get(k).getItem_id(), list.get(k).getFinal_h_uom());
                                                String luomUpc = RouteItemsSelUOMTableAdapter.getUPC(list.get(k).getItem_id(), list.get(k).getFinal_l_uom());
                                                String LiHQty = (list.get(k).getFinal_qty());
                                                String LILQty = (list.get(k).getFinal_qty_Piece());
                                                vanstkqty = Integer.parseInt(LiHQty) * Integer.parseInt(huomUpc) + Integer.parseInt(LILQty) * Integer.parseInt(luomUpc);
                                            }
                                        }
                                    }

                                    ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                                    uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(ItmCode));

                                    String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(vanstkqty));
                                    int higheruomqty = Integer.parseInt(returnArrayH[1]);
                                    String VanHigherUOMname = returnArrayH[3];
                                    higheruom = Integer.parseInt(returnArrayH[4]);

                                    String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
                                    int hloweruomqty = Integer.parseInt(returnArrayL[1]);
                                    String VanLowerUOMname = returnArrayL[3];
                                    loweruom = Integer.parseInt(returnArrayL[4]);


                                    model.setVan_stk_total(String.valueOf(vanstkqty));
                                    model.setVanstkhuomname(VanHigherUOMname);
                                    model.setVanstkluomname(VanLowerUOMname);


                                    model.setVanStkcsqty(String.valueOf(higheruomqty));
                                    model.setVanStkpcqty(String.valueOf(hloweruomqty));

                                    String cs = AssignmentQtyTableAdapter.GetCaseQty(pomotionList.get(i).getPrmId(), pomotionList.get(i).getPromoAssignID(), ItmCode);
                                    String pc = AssignmentQtyTableAdapter.GetPieceQty(pomotionList.get(i).getPrmId(), pomotionList.get(i).getPromoAssignID(), ItmCode);
                                    model.setAssCaseQty(cs);
                                    model.setAssPieceQty(pc);

                                    if (cs.equals("0") && pc.equals("0")) {
                                        model.setSelectedHigherUom("0");
                                        model.setSelectedLowerUom("0");
                                        model.setLowerUpc("0");
                                        model.setHigherUpc("0");
                                    } else {
                                        String csuom = AssignmentQtyTableAdapter.GetCaseQtyUom(pomotionList.get(i).getPrmId(), pomotionList.get(i).getPromoAssignID(), ItmCode);
                                        String pcuom = AssignmentQtyTableAdapter.GetPieceQtyUom(pomotionList.get(i).getPrmId(), pomotionList.get(i).getPromoAssignID(), ItmCode);
                                        model.setSelectedHigherUom(csuom);
                                        model.setSelectedLowerUom(pcuom);
                                        String csuomupc = RouteItemsSelUOMTableAdapter.getUPC(ItmCode, csuom);
                                        String pcuomupc = RouteItemsSelUOMTableAdapter.getUPC(ItmCode, pcuom);

                                        model.setLowerUpc(pcuomupc);
                                        model.setHigherUpc(csuomupc);
                                    }
                                    model.setSelectedHigherUom("-1");
                                    model.setSelectedLowerUom("-1");
                                    model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(ItmCode));

                                    //list.setCasePrice("0.00");
                                    //list.setPiecePrice("0.00");


                                    //model.setCs("Cs");
                                    //model.setPc("Pc");
                                    model.setTvdisc("");
                                    model.setDisc("");
                                    model.setCsplus("1");
                                    model.setCsminus("1");
                                    model.setPcplus("1");
                                    model.setPcminus("1");
                                    model.setIndex(String.valueOf(j));
                                    model.setCaseprice("0.00");
                                    model.setPieceprice("0.00");

                                    model.setEnteredtotal("Ass. Total Qty:");
                                    model.setEnteredtotalQty("0");
                                    //String s=tvmaxAllowedtotalQtyinpcs.getText().toString();
                                    model.setTotalpieceqty(String.valueOf(MaxFreeAllowed));
                                    model.setPrm_Eligibility(pomotionList.get(i).getPrm_Eligibility());
                                    maxallowedqty.setVisibility(View.VISIBLE);
                                    maxcs.setVisibility(View.VISIBLE);
                                    maxpc.setVisibility(View.VISIBLE);
                                    maxallowedqty.setText(getResources().getString(R.string.max_allowed_qty) + " " + String.valueOf(MaxFreeAllowed));
                                    maxAllowedQtyFlag = "Max Allowed Qty";

                                    //      model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(pomotionList.get(i).getPrmId()));

                                    tvMaxAllowedCsQty.setVisibility(View.VISIBLE);
                                    tvMaxAllowedPcQty.setVisibility(View.VISIBLE);
                                    pomotionReview.add(model);
                                }

                            }

//

                            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(ItmCode));


                            String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(MaxFreeAllowed));
                            int higheruomqty = Integer.parseInt(returnArrayH[1]);
                            String HigherUOMname = returnArrayH[3];
                            higheruom = Integer.parseInt(returnArrayH[4]);

                            String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
                            int hloweruomqty = Integer.parseInt(returnArrayL[1]);
                            String LowerUOMname = returnArrayL[3];
                            loweruom = Integer.parseInt(returnArrayL[4]);


                            maxcs.setText(" ");
                            maxpc.setText(" ");
                            tvMaxAllowedCsQty.setText(" ");
                            tvMaxAllowedPcQty.setText(" ");
                            tvmaxAllowedtotalQtyinpcs.setText(String.valueOf(MaxFreeAllowed));
                            tvmaxAllowedtotalQtyinpcs.setVisibility(View.GONE);
                            tvMaxAllowQty.setText(String.valueOf(MaxFreeAllowed));
                            tvmaxAllowedtotalQtyinpcsnew.setText(getResources().getString(R.string.Bal) + " : " + String.valueOf(MaxFreeAllowed) + " " + "  (" + "0" + "/" + String.valueOf(MaxFreeAllowed) + " " + RouteItemsSelUOMTableAdapter.getMinUomcode(ItmCode1) + " " + getResources().getString(R.string.selected_new) + ")");


                            tvvaluepromotionbalance.setText(getResources().getString(R.string.Bal) + " : " + String.valueOf(0.00));
                            tvPromotionRecalculation.setText(getResources().getString(R.string.delivery_quantity_has_changed_promotion_items_have_been_recalculated_accordingly) +" " +total+" "  +RouteItemsSelUOMTableAdapter.getMinUomcode(ItmCode1));

                            tv_promo_bal_new.setText(String.valueOf(0.00));
                            tvvaluepromotionbalance_value_only.setText("0.00");
                            rvPromotionList.setVisibility(View.VISIBLE);
                            gridheading.setVisibility(View.VISIBLE);
                            tvDiscperc.setVisibility(View.GONE);
                            tvDiscamt.setVisibility(View.GONE);
                            tvPerceValueAmt.setVisibility(View.GONE);
                            tvPerceValue.setVisibility(View.GONE);
                            initCustomerRecyclerView();
                            promotionReviewAdapter.notifyDataSetChanged();

                            if (pomotionReview.size() > 0) {
                                tvNoData.setVisibility(View.GONE);
                            } else {
                                tvNoData.setVisibility(View.VISIBLE);
                            }
                            break;
                        }

                    }  //FG -Q end
                    if (String.valueOf(pomotionList.get(i).getPrt_value()).equals("FG") && String.valueOf(pomotionList.get(i).getPrm_Eligibility()).equals("V")) {

                        tv_promo_amount.setVisibility(View.VISIBLE);
                        tvvaluepromotionbalance.setVisibility(View.VISIBLE);


                        // FG start
                        //tvpriceassqty.setText("Ass. Qty");
                        //promotype="FG";


                        //POI  start
                        //promotype="PLI";
                        //tvpriceassqty.setText("Price");
                        double TotalQualified_Value = 0.0;
                        double TotalLineitemAmt_Value = 0.0;
                        double TotalPromoAmt_Value = 0.0;
                        int free_qty_value = 0;
                        int unitpercase_value = 0;
                        if (pomotionList.get(i).getPrm_ItemType().equals("A")) {


                            if (routeType.equals("OR")) {
                                ArrayList<SalesOrderDetailsDataModel> data = SalesOrderDetailTableAdapter.getNewCollectionDetailsAllItem(header_id);
                                for (int k = 0; k < data.size(); k++) {
                                    //unitpercase=Integer.parseInt(data.get(i).getUpc());
                                    String weighingItem = RouteItemsTableAdapter.getWeighingItem(data.get(k).getCld_itm_id());
                                    if (weighingItem.equals("N")) {
                                        TotalQualified_Value = TotalQualified_Value + Double.parseDouble(data.get(k).getOdd_TotalQty());
                                        Double linedisc = LineItemDiscTableAdapter.GetLineItemDisc(data.get(k).getCld_itm_id());
                                        TotalLineitemAmt_Value = TotalLineitemAmt_Value + Double.parseDouble(data.get(k).getLineTotal()) - linedisc;
                                    }
                                }

                            } else {
                                ArrayList<SalesDetailDataModel> data = SalesTransactionDetailTableAdapter.getSalesDetailsItemAll("SL");
                                for (int k = 0; k < data.size(); k++) {
                                    //unitpercase=Integer.parseInt(data.get(i).getUpc());
                                    String weighingItem = RouteItemsTableAdapter.getWeighingItem(data.get(k).getCld_itm_id());
                                    if (weighingItem.equals("N")) {
                                        TotalQualified_Value = TotalQualified_Value + Double.parseDouble(data.get(k).getOdd_TotalQty());
                                        Double linedisc = LineItemDiscTableAdapter.GetLineItemDisc(data.get(k).getCld_itm_id());
                                        TotalLineitemAmt_Value = TotalLineitemAmt_Value + Double.parseDouble(data.get(k).getLineTotal()) - linedisc;
                                    }
                                }
                            }
                        } else {

                            for (int j = 0; j < pomotionList.get(i).getPromoQualification().size(); j++) {
                                if (routeType.equals("OR")) {
                                    ArrayList<SalesOrderDetailsDataModel> data = SalesOrderDetailTableAdapter.getNewCollectionDetailsItem(header_id, pomotionList.get(i).getPromoQualification().get(j).getQld_prd_ID());
                                    for (int k = 0; k < data.size(); k++) {
                                        //unitpercase=Integer.parseInt(data.get(i).getUpc());
                                        String weighingItem = RouteItemsTableAdapter.getWeighingItem(data.get(k).getCld_itm_id());
                                        if (weighingItem.equals("N")) {
                                            TotalQualified_Value = TotalQualified_Value + Double.parseDouble(data.get(k).getOdd_TotalQty());
                                            Double linedisc = LineItemDiscTableAdapter.GetLineItemDisc(data.get(k).getCld_itm_id());
                                            TotalLineitemAmt_Value = TotalLineitemAmt_Value + Double.parseDouble(data.get(k).getLineTotal()) - linedisc;
                                        }
                                    }
                                } else {
                                    ArrayList<SalesDetailDataModel> data = SalesTransactionDetailTableAdapter.getSalesDetailsItem(pomotionList.get(i).getPromoQualification().get(j).getQld_prd_ID(), "SL");
                                    for (int k = 0; k < data.size(); k++) {
                                        //unitpercase=Integer.parseInt(data.get(i).getUpc());
                                        String weighingItem = RouteItemsTableAdapter.getWeighingItem(data.get(k).getCld_itm_id());
                                        if (weighingItem.equals("N")) {
                                            TotalQualified_Value = TotalQualified_Value + Double.parseDouble(data.get(k).getOdd_TotalQty());
                                            Double linedisc = LineItemDiscTableAdapter.GetLineItemDisc(data.get(k).getCld_itm_id());
                                            TotalLineitemAmt_Value = TotalLineitemAmt_Value + Double.parseDouble(data.get(k).getLineTotal()) - linedisc;
                                        }
                                    }

                                }

                            }

                        }
                        int MaxFreeAllowed = 0;
                        if (TotalLineitemAmt_Value > 0) {
                            for (int l = 0; l < pomotionList.get(i).getPromoRange().size(); l++) {
                                int range_hi = pomotionList.get(i).getPromoRange().get(l).getPrr_MaxValue();
                                int range_low = pomotionList.get(i).getPromoRange().get(l).getPrr_MinValue();
                                if (Integer.parseInt(pomotionList.get(i).getPrmRepeatRange()) == 0) {
                                    Double newData = new Double(pomotionList.get(i).getPromoRange().get(l).getPrr_Value());
                                    int int_TotalLineitemAmt_Value = 0;
                                    //int_TotalLineitemAmt_Value=Integer.parseInt(String.valueOf(TotalLineitemAmt_Value));
                                    int_TotalLineitemAmt_Value = (int) Double.parseDouble(String.valueOf(TotalLineitemAmt_Value));
                                    if (1 == 1)  // qualification on qty
                                    {

                                        // convert into int
                                        //int value = newData.intValue();
                                        if ((int_TotalLineitemAmt_Value >= range_low) &&
                                                (int_TotalLineitemAmt_Value <= range_hi)) {
                                            TotalPromoAmt_Value = TotalPromoAmt_Value + newData;
                                        }
                                    } else   // qualification on amt
                                    {
                                        if ((int_TotalLineitemAmt_Value >= range_low) &&
                                                (int_TotalLineitemAmt_Value <= range_hi)) {
                                            TotalPromoAmt_Value += newData;
                                            ////Added By Hrishi on 31May2018
                                        }
                                    }
                                } else {
                                    Double newData = new Double(pomotionList.get(i).getPromoRange().get(l).getPrr_Value());
                                    int int_TotalLineitemAmt_Value = 0;
                                    //int_TotalLineitemAmt_Value=Integer.parseInt(String.valueOf(TotalLineitemAmt_Value));
                                    int_TotalLineitemAmt_Value = (int) Double.parseDouble(String.valueOf(TotalLineitemAmt_Value));

                                    if (1 == 1)  // qualification on qty
                                    {

                                        int value = newData.intValue();
                                        TotalPromoAmt_Value = (int_TotalLineitemAmt_Value / range_low) *
                                                newData;
                                    } else  // qualification on amt
                                    {
                                        TotalPromoAmt_Value = (int_TotalLineitemAmt_Value / range_low) *
                                                newData;
                                    }
                                }
                            }
                        }
                        double AppliedPromoAmount_value = TotalPromoAmt_Value;


                        int higheruom = 1;
                        int loweruom = 1;
                        if (AppliedPromoAmount_value > 0) {
                            if (FirstSuccesspageno == -1) {
                                FirstSuccesspageno = Pageno;
                            }
                            //MaxFreeAllowed += TotalPromoQty;
                            LastSuccesspageno = Pageno;
                        }

                        if (AppliedPromoAmount_value == 0) {
                            if (number == 0) {
                                Pageno = Pageno - 1;
                                getPromotiondata(0);
                            } else {
                                Pageno = Pageno + 1;
                            }

                            if (Pageno == pomotionList.size()) {
                                Pageno = LastSuccesspageno;
                                if (FirstSuccesspageno >= 0) {
                                    tvNoData.setVisibility(View.GONE);
                                    promoheading.setVisibility(View.VISIBLE);
                                    gridheading.setVisibility(View.VISIBLE);
                                } else {
                                    tvNoData.setVisibility(View.VISIBLE);
                                    promoheading.setVisibility(View.GONE);
                                    gridheading.setVisibility(View.GONE);
                                }
                                if (FirstSuccesspageno >= 0) {
                                    if (routeType.equals("OR")) {
                                        //registerReceiver(broadcast_reciever, new IntentFilter("order"));
                                        //Intent intent = new Intent(PromotionReviewActivity.this, OrderRequestConfirmationActivity.class);
                                        Intent intent = new Intent(PromotionReviewActivity.this, CollectionSummaryActivity.class);

                                        intent.putExtra("customer_id", customer_id);
                                        intent.putExtra("pKey", pKey);
                                        intent.putExtra("isPage", isPage);
                                        intent.putExtra("Type", Type);
                                        intent.putExtra("header_id", header_id);
                                        intent.putExtra("payment_type", payment_type);
                                        intent.putExtra("transaction_id", transaction_id);
                                        intent.putExtra("collectionNumber", "");
                                        intent.putExtra("expecteddate", "");

                                        if (isPage.equals("edit")) {
                                            intent.putExtra("remarks", comments);
                                        }
                                        if (isPage.equals("recent")) {
                                            intent.putExtra("ordNumber",ordNumber);
                                        } else {
                                            intent.putExtra("orderNumber",orderNumber);
                                        }
                                        intent.putExtra("List", "0");
//                                    startActivityForResult(intent,1);

                                        startActivity(intent);
                                        finish();
//                                    ConfirmDialogFragment confirmDialog = new ConfirmDialogFragment();
//                                    Bundle bundle = new Bundle();
//                                    bundle.putString("isPage", isPage);
//                                    bundle.putString("pKey", pKey);
//                                    if (isPage.equals("edit")) {
//                                        //Log.d("rem", comments);
//                                        bundle.putString("remarks", comments);
//                                    }
//                                    bundle.putString("List", "0");
//                                    confirmDialog.setArguments(bundle);
//                                    confirmDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
                                    } else {

                                        int pKey = Integer.parseInt(SalesTransactionDetailTableAdapter.getTransctionkey());
                                        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
                                        AssgnQtyArray.clear();
                                        AssgnQtyArray = AssignmentQtyTableAdapter.getPromotionItemsQty();
                                        for (int p = 0; p < AssgnQtyArray.size(); p++) {
                                            SalesDetailDataModel list = new SalesDetailDataModel();
                                            list.setCld_clr_id(String.valueOf(pKey));
                                            list.setCld_itm_id(AssgnQtyArray.get(p).getItm_ID());
                                            list.setSpec(RouteItemsTableAdapter.getSpec(AssgnQtyArray.get(p).getItm_ID()));
                                            list.setCasePrice("0");
                                            list.setTransactionType("FG");
                                            list.setPiecePrice("0");

                                            list.setLineTotal("0");
                                            list.setOdd_TotalQty(AssgnQtyArray.get(p).getTotQty());
                                            list.setVatPercent("0");
                                            //list.setDiscount(0.0);
                                            list.setElgretpieceQty("0");
                                            list.setElgretcaseQty("0");
                                            list.setRet_Invoice_No("0");
                                            list.setRsn_id("");
                                            int upc = 1;//Integer.parseInt(RouteItemsTableAdapter.getPrdUpc(AssgnQtyArray.get(p).getItm_ID()));
                                            double csQty = Double.parseDouble(AssgnQtyArray.get(p).getTotQty()) / upc;
                                            double pcQty = Double.parseDouble(AssgnQtyArray.get(p).getTotQty()) % upc;
                                            list.setCaseQty(String.valueOf(csQty));
                                            list.setPieceQty(String.valueOf(pcQty));
                                            list.setUpc(String.valueOf(upc));

                                            list.setH_uom_qty(String.valueOf(AssgnQtyArray.get(p).getCsQty()));
                                            list.setL_uom_qty(String.valueOf(AssgnQtyArray.get(p).getPcQty()));
                                            list.setH_uom_upc(String.valueOf(AssgnQtyArray.get(p).getHuomupc()));
                                            list.setL_uom_upc(String.valueOf(AssgnQtyArray.get(p).getLuomupc()));
                                            list.setH_uom_id(String.valueOf(AssgnQtyArray.get(p).getHuomid()));
                                            list.setL_uom_id(String.valueOf(AssgnQtyArray.get(p).getLuomid()));
                                            // list.setH_uom_price("0.00");
                                            // list.setL_uom_price("0.00");

                                            list.setCasePrice(RouteItemsSelUOMTableAdapter.getUomPrice(AssgnQtyArray.get(p).getItm_ID(), AssgnQtyArray.get(p).getHuomid()));
                                            list.setPiecePrice(RouteItemsSelUOMTableAdapter.getUomPrice(AssgnQtyArray.get(p).getItm_ID(), AssgnQtyArray.get(p).getLuomid()));


                                            list.setH_uom_price(RouteItemsSelUOMTableAdapter.getUomPrice(AssgnQtyArray.get(p).getItm_ID(), AssgnQtyArray.get(p).getHuomid()));
                                            list.setL_uom_price(RouteItemsSelUOMTableAdapter.getUomPrice(AssgnQtyArray.get(p).getItm_ID(), AssgnQtyArray.get(p).getLuomid()));


                                            model.add(list);
                                        }
                                        SalesTransactionDeliveryDetailTableAdapter.insertAllSalesDetails(model);

                                        RecalculateSalesDetails();
                                        RecalculateSalesDetailsForPromInvoice();

                                        if (isPage.equals("orderDelivery")) {
                                            Intent intent = new Intent(PromotionReviewActivity.this, InvoiceSummaryActivity.class);
                                            intent.putExtra("customer_id", customer_id);
                                            intent.putExtra("transaction_id", transaction_id);
                                            intent.putExtra("payment_type", payment_type);
                                            intent.putExtra("isPage", isPage);
                                            intent.putExtra("salID", salID);
                                            intent.putExtra("headIdRecent", headIdRecent);
                                            intent.putExtra("order_Number", order_Number);
                                            startActivity(intent);
                                            finish();
                                        } else {
                                            Assign_list_temp.clear();
                                            Assign_list_temp = AssignmentQtyTableAdapter.getPromotionItemsQtyByPrmid();
                                            for (int k = 0; k < Assign_list_temp.size(); k++) {
                                                int totalQtyInPieces = Integer.parseInt(Assign_list_temp.get(k).getTotQty());
                                                String loweruomid = RouteItemsSelUOMTableAdapter.getMinUpcIdNew(Assign_list_temp.get(k).getItm_ID());
                                                AssignmentQtyTableAdapter.updateqty(Assign_list_temp.get(k).getItm_ID(), Assign_list_temp.get(k).getPrm_ID(), totalQtyInPieces, loweruomid);
                                            }
                                            Assign_list_temp.clear();
                                            Assign_list_temp = AssignmentQtyTableAdapter.getPromotionItemsQtyNew();
                                            for (int j = 0; j < Assign_list_temp.size(); j++) {

//                                                //ArrayList<SalesDetailDataModel> datatemp=SalesTransactionDetailTableAdapter.getfgqtybyitemid(Assign_list_temp.get(i).getItm_ID());
//                                                //for (int a = 0; a < datatemp.size(); a++) {
//                                                int prmqty = Integer.parseInt(Assign_list_temp.get(j).getTotQty());
//                                                String loweruomid = RouteItemsSelUOMTableAdapter.getMinUpcIdNew(Assign_list_temp.get(j).getItm_ID());
//                                                SalesTransactionDetailTableAdapter.updateQtyWithprmdatanew(Assign_list_temp.get(j).getItm_ID(), "FG", prmqty, loweruomid);
                                            }
                                            Intent intent = new Intent(PromotionReviewActivity.this, DeliveryPromotionActivity.class);
                                            intent.putExtra("customer_id", customer_id);
                                            intent.putExtra("trans_id", transaction_id);
                                            intent.putExtra("transaction_id", transaction_id);
                                            intent.putExtra("payment_type", payment_type);
                                            intent.putExtra("isPage", isPage);
                                            intent.putExtra("dsp_id", salID);
                                            intent.putExtra("headIdRecent", headIdRecent);
                                            intent.putExtra("order_Number", order_Number);

                                            intent.putExtra("headIdRecent", headIdRecent);
                                            intent.putExtra("order_Number", order_Number);
                                            intent.putExtra("customer_id", customer_id);
                                            intent.putExtra("header_id", header_id);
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
                                            intent.putExtra("dsp_ord_id", dspOrderId);

                                            startActivity(intent);
                                            Toast.makeText(this, getResources().getString(R.string.Sales_Request_added_successfully), Toast.LENGTH_SHORT).show();
                                            finish();
                                        }
                                    }
                                }
                            }
                        } else {
                            Double disc = 0.0;

                            if (String.valueOf(pomotionList.get(i).getPrm_ApplicableOn()).equals("POI")) {
                                disc = (TotalLineitemAmt_Value * AppliedPromoAmount_value) / 100;
                                tvDiscperc.setText(getResources().getString(R.string.disc_percent));
                                //tvDiscamt.setText(format(Locale.US,"%,.2f", AppliedPromoAmount));
                                tvDiscamt.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", AppliedPromoAmount_value));
                            } else {
                                //disc=((csQty * (case_price - AppliedPromoAmount)) +
                                //        (pcQty * (piece_price - AppliedPromoAmount)));
                                disc = AppliedPromoAmount_value;
                                tvDiscperc.setText(getResources().getString(R.string.Disc_Amt));
                                //tvDiscamt.setText(format(Locale.US,"%,.2f", disc));
                                tvDiscamt.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", disc));

                            }
                            Double invAmt = 0.0;
                            for (int m = 0; m < pomotionList.get(i).getPromoQualification().size(); m++) {
                                if (routeType.equals("OR")) {
                                    ArrayList<SalesOrderDetailsDataModel> data = SalesOrderDetailTableAdapter.getNewCollectionDetailsItem(header_id, pomotionList.get(i).getPromoQualification().get(m).getQld_prd_ID());
                                    //ArrayList<SalesOrderDetailsDataModel> data = SalesOrderDetailTableAdapter.getNewCollectionDetailsAllItem(header_id);

                                    for (int k = 0; k < data.size(); k++) {
                                        //unitpercase=Integer.parseInt(data.get(i).getUpc());
                                        String weighingItem = RouteItemsTableAdapter.getWeighingItem(data.get(k).getCld_itm_id());
                                        if (weighingItem.equals("N")) {
                                            TotalQualified_Value = TotalQualified_Value + Double.parseDouble(data.get(k).getOdd_TotalQty());
                                            Double linedisc = LineItemDiscTableAdapter.GetLineItemDisc(data.get(k).getCld_itm_id());
                                            invAmt = invAmt + Double.parseDouble(data.get(k).getLineTotal()) - linedisc;
                                        }
                                    }
                                } else {
                                    ArrayList<SalesDetailDataModel> data = SalesTransactionDetailTableAdapter.getSalesDetailsItem(pomotionList.get(i).getPromoQualification().get(m).getQld_prd_ID(), "SL");
                                    for (int k = 0; k < data.size(); k++) {
                                        //unitpercase=Integer.parseInt(data.get(i).getUpc());
                                        String weighingItem = RouteItemsTableAdapter.getWeighingItem(data.get(k).getCld_itm_id());
                                        if (weighingItem.equals("N")) {
                                            TotalQualified_Value = TotalQualified_Value + Double.parseDouble(data.get(k).getOdd_TotalQty());
                                            Double linedisc = LineItemDiscTableAdapter.GetLineItemDisc(data.get(k).getCld_itm_id());
                                            invAmt = invAmt + Double.parseDouble(data.get(k).getLineTotal()) - linedisc;
                                        }
                                    }
                                }
                            }

                            tv_promo_amount.setText(getResources().getString(R.string.promotion_value) + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", disc));

                            tv_promo_amount_value_only.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", disc));

                            double bal = Double.parseDouble(tv_promo_amount_value_only.getText().toString());
                            tvvaluepromotionbalance.setText(getResources().getString(R.string.Bal) + " : " + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", bal));
                            tvvaluepromotionbalance_value_only.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", bal));
                            tv_promo_bal_new.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", bal));


                            tvpriceassqty.setText(getResources().getString(R.string.ass_qty));
                            priceFlag = "Ass. Qty";
                            tvvanstkid.setText(getResources().getString(R.string.van_stock));
                            promotype = "FG";
                            if (languageManager.getLang().equals("en")) {
                                tvPromotionDecr.setText(pomotionList.get(i).getPrmDescription());
                            } else {
                                tvPromotionDecr.setText(pomotionList.get(i).getPrm_arabic_name());
                            }
                            tvPromotionId.setText(pomotionList.get(i).getPrmNumber());
                            tvPromotionId_no.setText(pomotionList.get(i).getPrmId());
                            tvPromotionstartdate.setText(pomotionList.get(i).getPrmStartDate());
                            tvPromotionenddate.setText(pomotionList.get(i).getPrmEndDate());
                            tvPromotiondesc.setText(pomotionList.get(i).getPrmDescription());
                            tvPromotiionarbdesc.setText(pomotionList.get(i).getPrm_arabic_name());
                            tvPromotionprtid.setText(pomotionList.get(i).getPrm_prt_id());
                            customer_promotion.setBackgroundResource(R.drawable.fg);
                            pomotionReview.clear();
                            ArrayList<ItemsHigherLowerUOMDataModel> higheruomlist = new ArrayList<>();
                            ArrayList<ItemsHigherLowerUOMDataModel> loweruomlist = new ArrayList<>();
                            ArrayList<ItemsHigherLowerUOMDataModel> Vanhigheruomlist = new ArrayList<>();
                            ArrayList<ItemsHigherLowerUOMDataModel> Vanloweruomlist = new ArrayList<>();
                            String ItmCode = "";
                            for (int j = 0; j < pomotionList.get(i).getPromoAssignment().size(); j++) {


                                //unitpercase=Integer.parseInt(data.get(i).getUpc());
                                PromotionReviewDataModel model = new PromotionReviewDataModel();
                                //String ItmCode = "";
                                ItmCode = pomotionList.get(i).getPromoAssignment().get(j).getAsd_ash_ID();
                                if (RouteItemsTableAdapter.getWeighingItem(ItmCode).equals("N")) {
                                    int upc = 1;//Integer.parseInt(RouteItemsTableAdapter.getPrdUpc(ItmCode));
                                    if (languageManager.getLang().equals("en")) {
                                        model.setItemName(RouteItemsTableAdapter.getSingleItemName(ItmCode));
                                    } else {
                                        model.setItemName(RouteItemsTableAdapter.getSingleArabicItemName(ItmCode));
                                    }

                                    model.setPrd_code(RouteItemsTableAdapter.getSingleItemCode(ItmCode));
                                    model.setSpec(RouteItemsTableAdapter.getSpec(ItmCode));
                                    model.setItemCode(ItmCode);
                                    model.setUpc(String.valueOf(upc));
                                    model.setPromotionType("FG");

                                    int TotQty = 0;
                                    int csQty = 0;
                                    int pcQty = 0;
                                    String HigherUOMname = "Cs";
                                    String LowerUOMname = "Pc";
                                    if (routeType.equals("OR")) {
                                        TotQty = Integer.parseInt(SalesOrderDetailTableAdapter.GetFinalQty(ItmCode));
                                        csQty = Integer.parseInt(SalesOrderDetailTableAdapter.GetHUomQty(ItmCode));
                                        pcQty = Integer.parseInt(SalesOrderDetailTableAdapter.GetLUomQty(ItmCode));
                                        HigherUOMname = SalesOrderDetailTableAdapter.GetHUomName(ItmCode);
                                        LowerUOMname = SalesOrderDetailTableAdapter.GetLUomName(ItmCode, HigherUOMname);

                                    } else {

                                        TotQty = Integer.parseInt(SalesTransactionDetailTableAdapter.GetFinalQty(ItmCode, "'SL'"));
                                        csQty = Integer.parseInt(SalesTransactionDetailTableAdapter.GetHUomQty(ItmCode));
                                        pcQty = Integer.parseInt(SalesTransactionDetailTableAdapter.GetLUomQty(ItmCode));
                                        HigherUOMname = SalesTransactionDetailTableAdapter.GetHUomName(ItmCode);
                                        LowerUOMname = SalesTransactionDetailTableAdapter.GetLUomName(ItmCode, HigherUOMname);
                                    }


                                    model.setSoldtotQty(String.valueOf(TotQty));
                                    model.setSoldCsQty(String.valueOf(csQty));
                                    model.setPcQty(String.valueOf(pcQty));
                                    if (HigherUOMname.equals(LowerUOMname)) {
                                        LowerUOMname = "";
                                        model.setPcQty("");
                                    }

                                    model.setCs(HigherUOMname);
                                    model.setPc(LowerUOMname);
                                    int balcQty = 0;
                                    int balpQty = 0;

                                    int vanstkqty = Integer.parseInt(StockTableAdapter.getFinalQty(ItmCode));
                                    int saleqty = Integer.parseInt(SalesTransactionDetailTableAdapter.GetFinalQty(ItmCode, "'SL','FC'"));
                                    int totalFgQty = AssignmentQtyTableAdapter.getTotalQtyByItemId(ItmCode);

                                    int fgqty = Integer.parseInt(AssignmentQtyTableAdapter.GetFinalQty(ItmCode, pomotionList.get(i).getPromoAssignID()));

                                    vanstkqty = vanstkqty - saleqty - totalFgQty;
                                    if (routeType.equals("LDL")){
                                        ArrayList<DeliveryDetailNewDataModel> list = DeliveryDetailTableAdapter.getAllDeliverDetailsFGData(salID);
                                        for (int k = 0; k < list.size(); k++) {
                                            if (list.get(k).getItem_id().equals(ItmCode)) {
                                                String huomUpc = RouteItemsSelUOMTableAdapter.getUPC(list.get(k).getItem_id(), list.get(k).getFinal_h_uom());
                                                String luomUpc = RouteItemsSelUOMTableAdapter.getUPC(list.get(k).getItem_id(), list.get(k).getFinal_l_uom());
                                                String LiHQty = (list.get(k).getFinal_qty());
                                                String LILQty = (list.get(k).getFinal_qty_Piece());
                                                vanstkqty = Integer.parseInt(LiHQty) * Integer.parseInt(huomUpc) + Integer.parseInt(LILQty) * Integer.parseInt(luomUpc);
                                            }
                                        }
                                    }

                                    ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                                    uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(ItmCode));

                                    String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(vanstkqty));
                                    int higheruomqty = Integer.parseInt(returnArrayH[1]);
                                    String VanHigherUOMname = returnArrayH[3];
                                    higheruom = Integer.parseInt(returnArrayH[4]);

                                    String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
                                    int hloweruomqty = Integer.parseInt(returnArrayL[1]);
                                    String VanLowerUOMname = returnArrayL[3];
                                    loweruom = Integer.parseInt(returnArrayL[4]);


                                    model.setVan_stk_total(String.valueOf(vanstkqty));
                                    model.setVanstkhuomname(VanHigherUOMname);
                                    model.setVanstkluomname(VanLowerUOMname);


                                    model.setVanStkcsqty(String.valueOf(higheruomqty));
                                    model.setVanStkpcqty(String.valueOf(hloweruomqty));


                                    String cs = AssignmentQtyTableAdapter.GetCaseQty(pomotionList.get(i).getPrmId(), pomotionList.get(i).getPromoAssignID(), ItmCode);
                                    String pc = AssignmentQtyTableAdapter.GetPieceQty(pomotionList.get(i).getPrmId(), pomotionList.get(i).getPromoAssignID(), ItmCode);
                                    model.setAssCaseQty(cs);
                                    model.setAssPieceQty(pc);
                                    model.setSelectedHigherUom("-1");
                                    model.setSelectedLowerUom("-1");
                                    model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(ItmCode));
                                    if (cs.equals("0") && pc.equals("0")) {
                                        model.setSelectedHigherUom("0");
                                        model.setSelectedLowerUom("0");
                                        model.setLowerUpc("0");
                                        model.setHigherUpc("0");
                                    } else {
                                        String csuom = AssignmentQtyTableAdapter.GetCaseQtyUom(pomotionList.get(i).getPrmId(), pomotionList.get(i).getPromoAssignID(), ItmCode);
                                        String pcuom = AssignmentQtyTableAdapter.GetPieceQtyUom(pomotionList.get(i).getPrmId(), pomotionList.get(i).getPromoAssignID(), ItmCode);
                                        model.setSelectedHigherUom(csuom);
                                        model.setSelectedLowerUom(pcuom);
                                        String csuomupc = RouteItemsSelUOMTableAdapter.getUPC(ItmCode, csuom);
                                        String pcuomupc = RouteItemsSelUOMTableAdapter.getUPC(ItmCode, pcuom);

                                        model.setLowerUpc(pcuomupc);
                                        model.setHigherUpc(csuomupc);
                                    }

                                    model.setTvdisc("");
                                    model.setDisc("");
                                    model.setCsplus("1");
                                    model.setCsminus("1");
                                    model.setPcplus("1");
                                    model.setPcminus("1");
                                    model.setIndex(String.valueOf(j));


                                    model.setCaseprice(RouteItemsSelUOMTableAdapter.getPriceNew(ItmCode, customer_id, RouteItemsSelUOMTableAdapter.getHUom(ItmCode)));
                                    model.setPieceprice(RouteItemsSelUOMTableAdapter.getPriceNew(ItmCode, customer_id, RouteItemsSelUOMTableAdapter.getLUom(ItmCode)));


                                    model.setEnteredtotal("Ass. Total Qty:");
                                    model.setEnteredtotalQty("0");
                                    model.setTotalpieceqty(String.valueOf(MaxFreeAllowed));
                                    model.setPrm_Eligibility(pomotionList.get(i).getPrm_Eligibility());
                                    maxallowedqty.setVisibility(View.INVISIBLE);
                                    maxcs.setVisibility(View.INVISIBLE);
                                    maxpc.setVisibility(View.INVISIBLE);
                                    maxallowedqty.setText(getResources().getString(R.string.max_allowed_qty) + " " + String.valueOf(MaxFreeAllowed));
                                    maxAllowedQtyFlag = "Max Allowed Qty";

                                    tvMaxAllowedCsQty.setVisibility(View.INVISIBLE);
                                    tvMaxAllowedPcQty.setVisibility(View.INVISIBLE);
                                    pomotionReview.add(model);
                                }
                            }

//                        ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
//                        uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(ItmCode));
//                        String WeighingItem=RouteItemsTableAdapter.getWeighingItem(ItmCode);
//
//                        if(WeighingItem.equals("Y")) {
//                            String[] returnArrayH = getQtyDistributionDb(uomList, String.valueOf(MaxFreeAllowed));
//                            double higheruomqty = Double.parseDouble(returnArrayH[1]);
//                            String HigherUOMname = returnArrayH[3];
//                            higheruom = Integer.parseInt(returnArrayH[4]);
//
//                            String[] returnArrayL = getLQtyDistributionDb(uomList, returnArrayH[2]);
//                            double hloweruomqty = Double.parseDouble(returnArrayL[1]);
//                            String LowerUOMname = returnArrayL[3];
//                            loweruom = Integer.parseInt(returnArrayL[4]);
//                        }
//                        else{
                            String qtyStr = String.valueOf((int) Math.floor((MaxFreeAllowed)));

//                        String[] returnArrayH = getQtyDistribution(uomList, qtyStr);
//                        double higheruomqty = Double.parseDouble(returnArrayH[1]);
//                        String HigherUOMname = returnArrayH[3];
//                        higheruom = Integer.parseInt(returnArrayH[4]);
//
//                        String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
//                        double hloweruomqty = Double.parseDouble(returnArrayL[1]);
//                        String LowerUOMname = returnArrayL[3];
//                        loweruom = Integer.parseInt(returnArrayL[4]);
//                        }


                            //maxcs.setText(HigherUOMname +" :");
                            //maxpc.setText(LowerUOMname +" :");
                            //tvMaxAllowedCsQty.setText(String.valueOf(higheruomqty));
                            //tvMaxAllowedPcQty.setText(String.valueOf(hloweruomqty));
                            maxcs.setText(" ");
                            maxpc.setText(" ");
                            tvMaxAllowedCsQty.setText(" ");
                            tvMaxAllowedPcQty.setText(" ");
                            if (MaxFreeAllowed == 0)
                                tvmaxAllowedtotalQtyinpcs.setVisibility(View.GONE);
                            tvmaxAllowedtotalQtyinpcs.setText(String.valueOf(MaxFreeAllowed));
                            tvMaxAllowQty.setText(String.valueOf(MaxFreeAllowed));
                            tvmaxAllowedtotalQtyinpcsnew.setText(getResources().getString(R.string.Bal) + " : " + String.valueOf(MaxFreeAllowed) + " " + "  (" + "0" + "/" + String.valueOf(MaxFreeAllowed) + " " + RouteItemsSelUOMTableAdapter.getMinUomcode(ItmCode) + " " + getResources().getString(R.string.selected_new) + ")");
                            tvPromotionRecalculation.setText(getResources().getString(R.string.delivery_quantity_has_changed_promotion_items_have_been_recalculated_accordingly) +" " + total +" " +RouteItemsSelUOMTableAdapter.getMinUomcode(ItmCode));


                            rvPromotionList.setVisibility(View.VISIBLE);
                            gridheading.setVisibility(View.VISIBLE);
                            tvDiscperc.setVisibility(View.GONE);
                            tvDiscamt.setVisibility(View.GONE);
                            tvPerceValueAmt.setVisibility(View.GONE);
                            tvPerceValue.setVisibility(View.GONE);

                            tvmaxAllowedtotalQtyinpcsnew.setVisibility(View.INVISIBLE);

                            initCustomerRecyclerView();
                            promotionReviewAdapter.notifyDataSetChanged();

                            if (pomotionReview.size() > 0) {
                                tvNoData.setVisibility(View.GONE);
                            } else {
                                tvNoData.setVisibility(View.VISIBLE);
                            }
                            break;
                        }

                    }  //FG -V end
                    if (String.valueOf(pomotionList.get(i).getPrt_value()).equals("PLI-Q") || String.valueOf(pomotionList.get(i).getPrt_value()).equals("ALI-Q")) {
                        tv_promo_amount.setVisibility(View.INVISIBLE);
                        tvvaluepromotionbalance.setVisibility(View.INVISIBLE);
                        tvmaxAllowedtotalQtyinpcsnew.setVisibility(View.VISIBLE);

                        //PLI-Q  start
                        //promotype="PLI";
                        //tvpriceassqty.setText("Price");
                        int TotalQualified = 0;
                        double TotalLineitemAmt = 0.0;
                        double TotalPromoAmt = 0.0;
                        int free_qty = 0;
                        int unitpercase = 0;
                        for (int j = 0; j < pomotionList.get(i).getPromoQualification().size(); j++) {

                            String weighingItem = RouteItemsTableAdapter.getWeighingItem(pomotionList.get(i).getPromoQualification().get(j).getQld_prd_ID());

                            if (routeType.equals("OR")) {
                                if (weighingItem.equals("N")) {
                                    ArrayList<SalesOrderDetailsDataModel> data = SalesOrderDetailTableAdapter.getNewCollectionDetailsItem(header_id, pomotionList.get(i).getPromoQualification().get(j).getQld_prd_ID());
                                    for (int k = 0; k < data.size(); k++) {
                                        //unitpercase=Integer.parseInt(data.get(i).getUpc());
                                        TotalQualified = TotalQualified + Integer.parseInt(data.get(k).getOdd_TotalQty());
                                        TotalLineitemAmt = TotalLineitemAmt + Double.parseDouble(data.get(k).getLineTotal());
                                    }
                                }
                            } else {
                                if (weighingItem.equals("N")) {
                                    ArrayList<SalesDetailDataModel> data = SalesTransactionDetailTableAdapter.getSalesDetailsItem(pomotionList.get(i).getPromoQualification().get(j).getQld_prd_ID(), "SL");
                                    for (int k = 0; k < data.size(); k++) {
                                        //unitpercase=Integer.parseInt(data.get(i).getUpc());
                                        TotalQualified = TotalQualified + Integer.parseInt(data.get(k).getOdd_TotalQty());
                                        TotalLineitemAmt = TotalLineitemAmt + Double.parseDouble(data.get(k).getLineTotal());
                                    }
                                }
                            }

                        }
                        if (TotalQualified > 0) {
                            for (int l = 0; l < pomotionList.get(i).getPromoRange().size(); l++) {
                                int range_hi = pomotionList.get(i).getPromoRange().get(l).getPrr_MaxValue();
                                int range_low = pomotionList.get(i).getPromoRange().get(l).getPrr_MinValue();
                                if (Integer.parseInt(pomotionList.get(i).getPrmRepeatRange()) == 0) {
                                    Double newData = new Double(pomotionList.get(i).getPromoRange().get(l).getPrr_Value());
                                    if (1 == 1)  // qualification on qty
                                    {

                                        // convert into int
                                        //int value = newData.intValue();
                                        if ((TotalQualified >= range_low) &&
                                                (TotalQualified <= range_hi)) {
                                            TotalPromoAmt = TotalPromoAmt + newData;
                                        }
                                    } else   // qualification on amt
                                    {
                                        if ((TotalLineitemAmt >= range_low) &&
                                                (TotalLineitemAmt <= range_hi)) {
                                            TotalPromoAmt += newData;
                                            ////Added By Hrishi on 31May2018
                                        }
                                    }
                                } else {
                                    Double newData = new Double(pomotionList.get(i).getPromoRange().get(l).getPrr_Value());
                                    if (1 == 1)  // qualification on qty
                                    {

                                        int value = newData.intValue();
                                        TotalPromoAmt = //(TotalQualified / range_low) *
                                                newData;
                                    } else  // qualification on amt
                                    {
                                        TotalPromoAmt = //(TotalLineitemAmt / range_low) *
                                                newData;
                                    }
                                }
                            }
                        }
                        double AppliedPromoAmount = TotalPromoAmt;

                        if (AppliedPromoAmount > 0) {
                            if (FirstSuccesspageno == -1) {
                                FirstSuccesspageno = Pageno;
                            }
                            LastSuccesspageno = Pageno;
                        }

                        if (AppliedPromoAmount == 0) {
                            if (number == 0) {
                                Pageno = Pageno - 1;
                                getPromotiondata(0);
                            } else {
                                Pageno = Pageno + 1;
                            }
                            if (Pageno == pomotionList.size()) {
                                Pageno = LastSuccesspageno;
                                if (FirstSuccesspageno >= 0) {
                                    tvNoData.setVisibility(View.GONE);
                                    promoheading.setVisibility(View.VISIBLE);
                                    gridheading.setVisibility(View.VISIBLE);
                                } else {
                                    tvNoData.setVisibility(View.VISIBLE);
                                    promoheading.setVisibility(View.GONE);
                                    gridheading.setVisibility(View.GONE);
                                }
                                if (FirstSuccesspageno >= 0) {
                                    if (routeType.equals("OR")) {
                                        //registerReceiver(broadcast_reciever, new IntentFilter("order"));
                                        //Intent intent = new Intent(PromotionReviewActivity.this, OrderRequestConfirmationActivity.class);
                                        Intent intent = new Intent(PromotionReviewActivity.this, CollectionSummaryActivity.class);

                                        intent.putExtra("customer_id", customer_id);
                                        intent.putExtra("pKey", pKey);
                                        intent.putExtra("isPage", isPage);
                                        intent.putExtra("Type", Type);
                                        intent.putExtra("header_id", header_id);
                                        intent.putExtra("payment_type", payment_type);
                                        intent.putExtra("transaction_id", transaction_id);
                                        intent.putExtra("collectionNumber", "");
                                        if (isPage.equals("edit")) {
                                            intent.putExtra("remarks", comments);
                                        }
                                        if (isPage.equals("recent")) {
                                            intent.putExtra("ordNumber",ordNumber);
                                        } else {
                                            intent.putExtra("orderNumber",orderNumber);
                                        }
                                        intent.putExtra("List", "0");
//                                    startActivityForResult(intent,1);

                                        startActivity(intent);
                                        finish();

//                                    ConfirmDialogFragment confirmDialog = new ConfirmDialogFragment();
//                                    Bundle bundle = new Bundle();
//                                    bundle.putString("isPage", isPage);
//                                    bundle.putString("pKey", pKey);
//                                    if (isPage.equals("edit")) {
//                                        //Log.d("rem", comments);
//                                        bundle.putString("remarks", comments);
//                                    }
//                                    bundle.putString("List", "0");
//                                    confirmDialog.setArguments(bundle);
//                                    confirmDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
                                    }
                                    else {

                                        int pKey = Integer.parseInt(SalesTransactionDetailTableAdapter.getTransctionkey());
                                        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
                                        AssgnQtyArray.clear();
                                        AssgnQtyArray = AssignmentQtyTableAdapter.getPromotionItemsQty();
                                        for (int p = 0; p < AssgnQtyArray.size(); p++) {
                                            SalesDetailDataModel list = new SalesDetailDataModel();
                                            list.setCld_clr_id(String.valueOf(pKey));
                                            list.setCld_itm_id(AssgnQtyArray.get(p).getItm_ID());
                                            list.setSpec(RouteItemsTableAdapter.getSpec(AssgnQtyArray.get(p).getItm_ID()));
                                            list.setCasePrice("0");
                                            list.setTransactionType("FG");
                                            list.setPiecePrice("0");

                                            list.setLineTotal("0");
                                            list.setOdd_TotalQty(AssgnQtyArray.get(p).getTotQty());
                                            list.setVatPercent("0");
                                            //list.setDiscount(0.0);
                                            list.setElgretpieceQty("0");
                                            list.setElgretcaseQty("0");
                                            list.setRet_Invoice_No("0");
                                            list.setRsn_id("");
                                            int upc = 1;// Integer.parseInt(RouteItemsTableAdapter.getPrdUpc(AssgnQtyArray.get(p).getItm_ID()));
                                            int csQty = Integer.parseInt(AssgnQtyArray.get(p).getTotQty()) / upc;
                                            int pcQty = Integer.parseInt(AssgnQtyArray.get(p).getTotQty()) % upc;
                                            list.setCaseQty(String.valueOf(csQty));
                                            list.setPieceQty(String.valueOf(pcQty));
                                            list.setUpc(String.valueOf(upc));


                                            list.setH_uom_qty(String.valueOf(AssgnQtyArray.get(p).getCsQty()));
                                            list.setL_uom_qty(String.valueOf(AssgnQtyArray.get(p).getPcQty()));
                                            list.setH_uom_upc(String.valueOf(AssgnQtyArray.get(p).getHuomupc()));
                                            list.setL_uom_upc(String.valueOf(AssgnQtyArray.get(p).getLuomupc()));
                                            list.setH_uom_id(String.valueOf(AssgnQtyArray.get(p).getHuomid()));
                                            list.setL_uom_id(String.valueOf(AssgnQtyArray.get(p).getLuomid()));
                                            //list.setH_uom_price("0.00");
                                            //list.setL_uom_price("0.00");

                                            list.setCasePrice(RouteItemsSelUOMTableAdapter.getUomPrice(AssgnQtyArray.get(p).getItm_ID(), AssgnQtyArray.get(p).getHuomid()));
                                            list.setPiecePrice(RouteItemsSelUOMTableAdapter.getUomPrice(AssgnQtyArray.get(p).getItm_ID(), AssgnQtyArray.get(p).getLuomid()));


                                            list.setH_uom_price(RouteItemsSelUOMTableAdapter.getUomPrice(AssgnQtyArray.get(p).getItm_ID(), AssgnQtyArray.get(p).getHuomid()));
                                            list.setL_uom_price(RouteItemsSelUOMTableAdapter.getUomPrice(AssgnQtyArray.get(p).getItm_ID(), AssgnQtyArray.get(p).getLuomid()));

                                            model.add(list);
                                        }
                                        SalesTransactionDeliveryDetailTableAdapter.insertAllSalesDetails(model);

                                        RecalculateSalesDetails();
                                        RecalculateSalesDetailsForPromInvoice();
                                        if (isPage.equals("orderDelivery")) {
                                            Intent intent = new Intent(PromotionReviewActivity.this, InvoiceSummaryActivity.class);
                                            intent.putExtra("customer_id", customer_id);
                                            intent.putExtra("transaction_id", transaction_id);
                                            intent.putExtra("payment_type", payment_type);
                                            intent.putExtra("isPage", isPage);
                                            intent.putExtra("salID", salID);
                                            intent.putExtra("headIdRecent", headIdRecent);
                                            intent.putExtra("order_Number", order_Number);
                                            startActivity(intent);
                                            finish();
                                        } else {
                                            Assign_list_temp.clear();
                                            Assign_list_temp = AssignmentQtyTableAdapter.getPromotionItemsQtyByPrmid();
                                            for (int k = 0; k < Assign_list_temp.size(); k++) {
                                                int totalQtyInPieces = Integer.parseInt(Assign_list_temp.get(k).getTotQty());
                                                String loweruomid = RouteItemsSelUOMTableAdapter.getMinUpcIdNew(Assign_list_temp.get(k).getItm_ID());
                                                AssignmentQtyTableAdapter.updateqty(Assign_list_temp.get(k).getItm_ID(), Assign_list_temp.get(k).getPrm_ID(), totalQtyInPieces, loweruomid);
                                            }
                                            Assign_list_temp.clear();
                                            Assign_list_temp = AssignmentQtyTableAdapter.getPromotionItemsQtyNew();
                                            for (int j = 0; j < Assign_list_temp.size(); j++) {

                                                //ArrayList<SalesDetailDataModel> datatemp=SalesTransactionDetailTableAdapter.getfgqtybyitemid(Assign_list_temp.get(i).getItm_ID());
                                                //for (int a = 0; a < datatemp.size(); a++) {
//                                                int prmqty = Integer.parseInt(Assign_list_temp.get(j).getTotQty());
//                                                String loweruomid = RouteItemsSelUOMTableAdapter.getMinUpcIdNew(Assign_list_temp.get(j).getItm_ID());
//                                                SalesTransactionDetailTableAdapter.updateQtyWithprmdatanew(Assign_list_temp.get(j).getItm_ID(), "FG", prmqty, loweruomid);
                                            }
                                            Intent intent = new Intent(PromotionReviewActivity.this, DeliveryPromotionActivity.class);
                                            intent.putExtra("customer_id", customer_id);
                                            intent.putExtra("trans_id", transaction_id);
                                            intent.putExtra("transaction_id", transaction_id);
                                            intent.putExtra("payment_type", payment_type);
                                            intent.putExtra("isPage", isPage);
                                            intent.putExtra("dsp_id", salID);
                                            intent.putExtra("headIdRecent", headIdRecent);
                                            intent.putExtra("order_Number", order_Number);
                                            intent.putExtra("pKey", pKey);


                                            intent.putExtra("headIdRecent", headIdRecent);
                                            intent.putExtra("order_Number", order_Number);
                                            intent.putExtra("customer_id", customer_id);
                                            intent.putExtra("header_id", header_id);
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
                                            intent.putExtra("dsp_ord_id", dspOrderId);

                                            startActivity(intent);
                                            Toast.makeText(this, getResources().getString(R.string.Sales_Request_added_successfully), Toast.LENGTH_SHORT).show();
                                            finish();
                                        }
                                    }
                                }
                            }
                        } else {
                            int higheruom = 1;
                            int loweruom = 1;
                            promotype = "PLI-Q";
                            tvpriceassqty.setText(getResources().getString(R.string.Price));
                            priceFlag = "Price";
                            tvvanstkid.setText("");

                            if (pomotionList.get(i).getPrm_prt_id().equals("6")) {
                                //holder.customer_alphabet.setBackgroundColor(cContext.getResources().getColor(R.color.green_one));
                                customer_promotion.setBackgroundResource(R.drawable.plq);

                            }
                            if (pomotionList.get(i).getPrm_prt_id().equals("7")) {
                                //holder.customer_alphabet.setBackgroundColor(cContext.getResources().getColor(R.color.green_one));
                                customer_promotion.setBackgroundResource(R.drawable.alq);
                            }
                            if (languageManager.getLang().equals("en")) {
                                tvPromotionDecr.setText(pomotionList.get(i).getPrmDescription());
                            } else {
                                tvPromotionDecr.setText(pomotionList.get(i).getPrm_arabic_name());
                            }
                            tvPromotionId.setText(pomotionList.get(i).getPrmNumber());
                            tvPromotionId_no.setText(pomotionList.get(i).getPrmId());
                            tvPromotionstartdate.setText(pomotionList.get(i).getPrmStartDate());
                            tvPromotionenddate.setText(pomotionList.get(i).getPrmEndDate());
                            tvPromotionDecr.setText(pomotionList.get(i).getPrmDescription());
                            tvPromotiionarbdesc.setText(pomotionList.get(i).getPrm_arabic_name());
                            tvPromotionprtid.setText(pomotionList.get(i).getPrm_prt_id());
                            pomotionReview.clear();
                            ArrayList<ItemsHigherLowerUOMDataModel> higheruomlist = new ArrayList<>();
                            ArrayList<ItemsHigherLowerUOMDataModel> loweruomlist = new ArrayList<>();
                            ArrayList<ItemsHigherLowerUOMDataModel> Vanhigheruomlist = new ArrayList<>();
                            ArrayList<ItemsHigherLowerUOMDataModel> Vanloweruomlist = new ArrayList<>();
                            //for (int j = 0; j < pomotionList.get(i).getPromoAssignment().size(); j++) {
                            for (int j = 0; j < pomotionList.get(i).getPromoQualification().size(); j++) {

                                //unitpercase=Integer.parseInt(data.get(i).getUpc());
                                PromotionReviewDataModel model = new PromotionReviewDataModel();
                                String ItmCode = "";
                                //ItmCode = pomotionList.get(i).getPromoAssignment().get(j).getAsd_ash_ID();
                                ItmCode = pomotionList.get(i).getPromoQualification().get(j).getQld_prd_ID();
                                if (RouteItemsTableAdapter.getWeighingItem(ItmCode).equals("N")) {


                                    //model.setItemCode(ItmCode);
                                    model.setItemCode(ItmCode);
                                    model.setSpec(RouteItemsTableAdapter.getSpec(ItmCode));
                                    model.setPromotionType("PLI-Q");
                                    model.setPrd_code(RouteItemsTableAdapter.getSingleItemCode(ItmCode));
                                    //double case_price= Double.parseDouble(RouteItemsTableAdapter.getItemCasePrice(customer_id,ItmCode));
                                    //double piece_price= Double.parseDouble(RouteItemsTableAdapter.getItemPiecePrice(customer_id,ItmCode));
                                    int upc = 1;//Integer.parseInt(RouteItemsTableAdapter.getPrdUpc(ItmCode));
                                    if (languageManager.getLang().equals("en")) {
                                        model.setItemName(RouteItemsTableAdapter.getSingleItemName(ItmCode));
                                    } else {
                                        model.setItemName(RouteItemsTableAdapter.getSingleArabicItemName(ItmCode));
                                    }
                                    model.setUpc(String.valueOf(upc));
                                    unitpercase = 1;// Integer.parseInt(RouteItemsTableAdapter.getPrdUpc(ItmCode));
                                    //model.setSoldCsQty(soldCsQty[i]);
                                    //model.setPcQty(pcQty[i]);
                                    //model.setAssCaseQty(assCaseQty[i]);
                                    //model.setAssPieceQty(assPieceQty[i]);
                                    int TotQty = 0;
                                    if (routeType.equals("OR")) {
                                        TotQty = Integer.parseInt(SalesOrderDetailTableAdapter.GetFinalQty(ItmCode));
                                    } else {
                                        TotQty = Integer.parseInt(SalesTransactionDetailTableAdapter.GetFinalQty(ItmCode, "'SL'"));
                                    }
                                    int csQty = TotQty / unitpercase;
                                    int pcQty = TotQty % unitpercase;
                                    model.setSoldCsQty(String.valueOf(csQty));
                                    model.setPcQty(String.valueOf(pcQty));
//                            int balcQty=0;
//                            int balpQty= 0;
//
//                            int vanstkqty = Integer.parseInt(StockTableAdapter.getFinalQty(ItmCode));
//                            balcQty = vanstkqty / upc;
//
//                            balpQty = vanstkqty % upc;
//
//                            model.setVanStkcsqty(String.valueOf(balcQty));
//                            model.setVanStkpcqty(String.valueOf(balpQty));
                                    double lineitemamt = 0.0;
                                    if (routeType.equals("OR")) {
                                        lineitemamt = SalesOrderDetailTableAdapter.GetLineItemAmt(ItmCode);
                                    } else {
                                        lineitemamt = SalesTransactionDetailTableAdapter.GetLineItemAmt(ItmCode, "SL");
                                    }

                                    //model.setAssCaseQty(String.valueOf(lineitemamt));
                                    model.setAssCaseQty(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", lineitemamt));

                                    double disc = 0.0;
                                    if (String.valueOf(pomotionList.get(i).getPrt_value()).equals("PLI-Q")) {
                                        disc = (lineitemamt * AppliedPromoAmount) / 100;
                                        tvDiscperc.setText(getResources().getString(R.string.disc_percent));
                                        //tvDiscamt.setText(format(Locale.US,"%,.2f", AppliedPromoAmount));
                                        tvDiscamt.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", AppliedPromoAmount));
                                    } else {
                                        //disc=((csQty * (case_price - AppliedPromoAmount)) +
                                        //        (pcQty * (piece_price - AppliedPromoAmount)));
                                        //disc=  TotQty*AppliedPromoAmount;
                                        disc = AppliedPromoAmount;
                                        tvDiscperc.setText(getResources().getString(R.string.Disc_Amt));
                                        //tvDiscamt.setText(format(Locale.US,"%,.2f", disc));
                                        tvDiscamt.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", disc));

                                    }
                                    double newlineitemamt = 0.0;
                                    if (lineitemamt > 0) {
                                        newlineitemamt = lineitemamt - disc;
                                    }
                                    //model.setAssPieceQty(String.valueOf(newlineitemamt));
                                    model.setAssPieceQty(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", newlineitemamt));
                                    //model.setDisc(format(Locale.US,"%,.2f", lineitemamt-newlineitemamt));
                                    model.setDisc(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", lineitemamt - newlineitemamt));
                                    model.setTvdisc(getResources().getString(R.string.Discc));
                                    //model.setDisc("");
                                    tvpriceassqty.setText(getResources().getString(R.string.Price));
                                    priceFlag = "Price";
                                    tvvanstkid.setText("");
                                    model.setCs(getResources().getString(R.string.Old));
                                    model.setPc(getResources().getString(R.string.New));
                                    model.setCsplus("0");
                                    model.setCsminus("0");
                                    model.setPcplus("0");
                                    model.setPcminus("0");


                                    model.setEnteredtotal("");
                                    model.setEnteredtotalQty("");

                                    maxallowedqty.setVisibility(View.GONE);
                                    maxcs.setVisibility(View.GONE);
                                    maxpc.setVisibility(View.GONE);
                                    tvMaxAllowedCsQty.setVisibility(View.GONE);
                                    tvMaxAllowedPcQty.setVisibility(View.GONE);
                                    // model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(pomotionList.get(i).getPrmId()));
                                    model.setSelectedHigherUom("-1");
                                    model.setSelectedLowerUom("-1");

                                    maxallowedqty.setText(getResources().getString(R.string.max_allowed_qty));
                                    maxAllowedQtyFlag = "Max Allowed Qty";
                                    maxcs.setText(getResources().getString(R.string.Old));
                                    maxpc.setText(getResources().getString(R.string.New));


                                    //int TotQty =0;
                                    //int csQty= 0;
                                    //int pcQty= 0;
                                    String HigherUOMname = "Cs";
                                    String LowerUOMname = "Pc";
                                    if (routeType.equals("OR")) {
                                        TotQty = Integer.parseInt(SalesOrderDetailTableAdapter.GetFinalQty(ItmCode));
                                        csQty = Integer.parseInt(SalesOrderDetailTableAdapter.GetHUomQty(ItmCode));
                                        pcQty = Integer.parseInt(SalesOrderDetailTableAdapter.GetLUomQty(ItmCode));
                                        HigherUOMname = SalesOrderDetailTableAdapter.GetHUomName(ItmCode);
                                        LowerUOMname = SalesOrderDetailTableAdapter.GetLUomName(ItmCode, HigherUOMname);

                                    } else {
                                        TotQty = Integer.parseInt(SalesTransactionDetailTableAdapter.GetFinalQty(ItmCode, "'SL'"));
                                        csQty = Integer.parseInt(SalesTransactionDetailTableAdapter.GetHUomQty(ItmCode));
                                        pcQty = Integer.parseInt(SalesTransactionDetailTableAdapter.GetLUomQty(ItmCode));
                                        HigherUOMname = SalesTransactionDetailTableAdapter.GetHUomName(ItmCode);
                                        LowerUOMname = SalesTransactionDetailTableAdapter.GetLUomName(ItmCode, HigherUOMname);
                                    }

                                    model.setSoldtotQty(String.valueOf(TotQty));
                                    model.setSoldCsQty(String.valueOf(csQty));
                                    model.setPcQty(String.valueOf(pcQty));
                                    if (HigherUOMname.equals(LowerUOMname)) {
                                        LowerUOMname = "";
                                        model.setPcQty("");
                                    }

                                    model.setCs(HigherUOMname);
                                    model.setPc(LowerUOMname);
                                    int balcQty = 0;
                                    int balpQty = 0;

                                    int vanstkqty = Integer.parseInt(StockTableAdapter.getFinalQty(ItmCode));
                                    int saleqty = Integer.parseInt(SalesTransactionDetailTableAdapter.GetFinalQty(ItmCode, "'SL','FC'"));
                                    int totalFgQty = AssignmentQtyTableAdapter.getTotalQtyByItemId(ItmCode);
                                    vanstkqty = vanstkqty - saleqty - totalFgQty;
                                    if (routeType.equals("LDL")){
                                        ArrayList<DeliveryDetailNewDataModel> list = DeliveryDetailTableAdapter.getAllDeliverDetailsFGData(salID);
                                        for (int k = 0; k < list.size(); k++) {
                                            if (list.get(k).getItem_id().equals(ItmCode)) {
                                                String huomUpc = RouteItemsSelUOMTableAdapter.getUPC(list.get(k).getItem_id(), list.get(k).getFinal_h_uom());
                                                String luomUpc = RouteItemsSelUOMTableAdapter.getUPC(list.get(k).getItem_id(), list.get(k).getFinal_l_uom());
                                                String LiHQty = (list.get(k).getFinal_qty());
                                                String LILQty = (list.get(k).getFinal_qty_Piece());
                                                vanstkqty = Integer.parseInt(LiHQty) * Integer.parseInt(huomUpc) + Integer.parseInt(LILQty) * Integer.parseInt(luomUpc);
                                            }
                                        }
                                    }
                                    //balcQty = vanstkqty / upc;

                                    //balpQty = vanstkqty % upc;

//                            Vanhigheruomlist = RouteItemsSelUOMTableAdapter.getHigherUom(ItmCode, vanstkqty);
//                            String VanHigherUOMname = Vanhigheruomlist.get(0).getUomName();
//                            higheruom = Integer.parseInt(Vanhigheruomlist.get(0).getUpc());
//                            int higheruomqty = Integer.parseInt(Vanhigheruomlist.get(0).getReminder());
//                            Vanloweruomlist = RouteItemsSelUOMTableAdapter.getLowerUom(ItmCode, vanstkqty-Integer.parseInt(Vanhigheruomlist.get(0).getUsedtotqty()));
//                            String VanLowerUOMname = Vanloweruomlist.get(0).getUomName();
//                            loweruom = Integer.parseInt(Vanloweruomlist.get(0).getUpc());
//                            int hloweruomqty = Integer.parseInt(Vanloweruomlist.get(0).getUsedtotqty());


                                    ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                                    uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(ItmCode));

                                    String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(vanstkqty));
                                    int higheruomqty = Integer.parseInt(returnArrayH[1]);
                                    String VanHigherUOMname = returnArrayH[3];
                                    higheruom = Integer.parseInt(returnArrayH[4]);

                                    String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
                                    int hloweruomqty = Integer.parseInt(returnArrayL[1]);
                                    String VanLowerUOMname = returnArrayL[3];
                                    loweruom = Integer.parseInt(returnArrayL[4]);

                                    model.setVan_stk_total(String.valueOf(vanstkqty));
                                    model.setVanstkhuomname(VanHigherUOMname);
                                    model.setVanstkluomname(VanLowerUOMname);


                                    model.setVanStkcsqty(String.valueOf(higheruomqty));
                                    model.setVanStkpcqty(String.valueOf(hloweruomqty));


                                    model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(ItmCode));
                                    model.setSelectedHigherUom("0");
                                    model.setSelectedLowerUom("0");
                                    //list.setCasePrice("0.00");
                                    //list.setPiecePrice("0.00");
                                    model.setLowerUpc("0");
                                    model.setHigherUpc("0");
                                    model.setIndex(String.valueOf(j));
                                    model.setPieceprice("0.00");
                                    model.setCaseprice("0.00");
                                    tvmaxAllowedtotalQtyinpcsnew.setText("");
                                    tvvaluepromotionbalance.setText("");
                                    tv_promo_bal_new.setText("");
                                    if (lineitemamt > 0) {
                                        pomotionReview.add(model);
                                    }
                                }


                            }

                            tvMaxAllowedCsQty.setText("0");
                            tvMaxAllowedPcQty.setText("0");
                            tvPerceValueAmt.setVisibility(View.GONE);
                            tvPerceValue.setVisibility(View.GONE);
                            rvPromotionList.setVisibility(View.VISIBLE);
                            gridheading.setVisibility(View.VISIBLE);
                            tvDiscperc.setVisibility(View.VISIBLE);
                            tvDiscamt.setVisibility(View.VISIBLE);
                            promotionReviewAdapter.notifyDataSetChanged();

                            if (pomotionReview.size() > 0) {
                                tvNoData.setVisibility(View.GONE);
                            } else {
                                tvNoData.setVisibility(View.VISIBLE);
                            }
                            break;
                        }

                    } //PLI-Q  end

                    if (String.valueOf(pomotionList.get(i).getPrt_value()).equals("PLI") || String.valueOf(pomotionList.get(i).getPrt_value()).equals("ALI")) {
                        tvmaxAllowedtotalQtyinpcsnew.setVisibility(View.VISIBLE);
                        tv_promo_amount.setVisibility(View.INVISIBLE);
                        tvvaluepromotionbalance.setVisibility(View.INVISIBLE);


                        //PLI  start
                        //promotype="PLI"; PLI
                        //tvpriceassqty.setText("Price");
                        int TotalQualified = 0;
                        double TotalLineitemAmt = 0.0;
                        double TotalPromoAmt = 0.0;
                        int free_qty = 0;
                        int unitpercase = 0;
                        for (int j = 0; j < pomotionList.get(i).getPromoQualification().size(); j++) {

                            if (routeType.equals("OR")) {
                                ArrayList<SalesOrderDetailsDataModel> data = SalesOrderDetailTableAdapter.getNewCollectionDetailsItem(header_id, pomotionList.get(i).getPromoQualification().get(j).getQld_prd_ID());
                                for (int k = 0; k < data.size(); k++) {
                                    //unitpercase=Integer.parseInt(data.get(i).getUpc());
//                                TotalQualified = TotalQualified + Integer.parseInt(data.get(k).getOdd_TotalQty());
                                    TotalLineitemAmt = TotalLineitemAmt + Double.parseDouble(data.get(k).getLineTotal());
                                }
                            } else {
                                ArrayList<SalesDetailDataModel> data = SalesTransactionDetailTableAdapter.getSalesDetailsItem(pomotionList.get(i).getPromoQualification().get(j).getQld_prd_ID(), "SL");
                                for (int k = 0; k < data.size(); k++) {
                                    //unitpercase=Integer.parseInt(data.get(i).getUpc());
//                                TotalQualified = TotalQualified + Integer.parseInt(data.get(k).getOdd_TotalQty());
                                    TotalLineitemAmt = TotalLineitemAmt + Double.parseDouble(data.get(k).getLineTotal());
                                }
                            }

                        }
                        if (TotalLineitemAmt > 0) {
                            for (int l = 0; l < pomotionList.get(i).getPromoRange().size(); l++) {
                                int range_hi = pomotionList.get(i).getPromoRange().get(l).getPrr_MaxValue();
                                int range_low = pomotionList.get(i).getPromoRange().get(l).getPrr_MinValue();
                                if (Integer.parseInt(pomotionList.get(i).getPrmRepeatRange()) == 0) {
                                    Double newData = new Double(pomotionList.get(i).getPromoRange().get(l).getPrr_Value());
                                    if (1 == 1)  // qualification on amt
                                    {

                                        if ((TotalLineitemAmt >= range_low) &&
                                                (TotalLineitemAmt <= range_hi)) {
                                            TotalPromoAmt += newData;
                                            ////Added By Hrishi on 31May2018
                                        }

                                    } else   // qualification on qty
                                    {
                                        // convert into int
                                        //int value = newData.intValue();
                                        if ((TotalQualified >= range_low) &&
                                                (TotalQualified <= range_hi)) {
                                            TotalPromoAmt = TotalPromoAmt + newData;
                                        }
                                    }
                                } else {
                                    Double newData = new Double(pomotionList.get(i).getPromoRange().get(l).getPrr_Value());
                                    if (1 == 1)  // qualification on amt
                                    {
                                        TotalPromoAmt = //(TotalLineitemAmt / range_low) *
                                                newData;


                                    } else  // qualification on  qty
                                    {
                                        int value = newData.intValue();
                                        TotalPromoAmt = //(TotalQualified / range_low) *
                                                newData;
                                    }
                                }
                            }
                        }
                        double AppliedPromoAmount = TotalPromoAmt;

                        if (AppliedPromoAmount > 0) {
                            if (FirstSuccesspageno == -1) {
                                FirstSuccesspageno = Pageno;
                            }
                            LastSuccesspageno = Pageno;
                        }

                        if (AppliedPromoAmount == 0) {
                            if (number == 0) {
                                Pageno = Pageno - 1;
                                getPromotiondata(0);
                            } else {
                                Pageno = Pageno + 1;
                            }
                            if (Pageno == pomotionList.size()) {
                                Pageno = LastSuccesspageno;
                                if (FirstSuccesspageno >= 0) {
                                    tvNoData.setVisibility(View.GONE);
                                    promoheading.setVisibility(View.VISIBLE);
                                    gridheading.setVisibility(View.VISIBLE);
                                } else {
                                    tvNoData.setVisibility(View.VISIBLE);
                                    promoheading.setVisibility(View.GONE);
                                    gridheading.setVisibility(View.GONE);
                                }
                                if (FirstSuccesspageno >= 0) {
                                    if (routeType.equals("OR")) {
                                        //Intent intent = new Intent(PromotionReviewActivity.this, OrderRequestConfirmationActivity.class);
                                        Intent intent = new Intent(PromotionReviewActivity.this, CollectionSummaryActivity.class);

                                        intent.putExtra("customer_id", customer_id);
                                        intent.putExtra("pKey", pKey);
                                        intent.putExtra("isPage", isPage);
                                        intent.putExtra("Type", Type);
                                        intent.putExtra("header_id", header_id);
                                        intent.putExtra("payment_type", payment_type);
                                        intent.putExtra("transaction_id", transaction_id);
                                        intent.putExtra("collectionNumber", "");
                                        intent.putExtra("expecteddate", "");

                                        if (isPage.equals("edit")) {
                                            intent.putExtra("remarks", comments);
                                        }
                                        if (isPage.equals("recent")) {
                                            intent.putExtra("ordNumber",ordNumber);
                                        } else {
                                            intent.putExtra("orderNumber",orderNumber);
                                        }
                                        intent.putExtra("List", "0");
//                                    startActivityForResult(intent,1);

                                        startActivity(intent);
                                        finish();
//                                    ConfirmDialogFragment confirmDialog = new ConfirmDialogFragment();
//                                    Bundle bundle = new Bundle();
//                                    bundle.putString("isPage", isPage);
//                                    bundle.putString("pKey", pKey);
//                                    if (isPage.equals("edit")) {
//                                        //Log.d("rem", comments);
//                                        bundle.putString("remarks", comments);
//                                    }
//                                    bundle.putString("List", "0");
//                                    confirmDialog.setArguments(bundle);
//                                    confirmDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
                                    } else {

                                        int pKey = Integer.parseInt(SalesTransactionDetailTableAdapter.getTransctionkey());
                                        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
                                        AssgnQtyArray.clear();
                                        AssgnQtyArray = AssignmentQtyTableAdapter.getPromotionItemsQty();
                                        for (int p = 0; p < AssgnQtyArray.size(); p++) {
                                            SalesDetailDataModel list = new SalesDetailDataModel();
                                            list.setCld_clr_id(String.valueOf(pKey));
                                            list.setCld_itm_id(AssgnQtyArray.get(p).getItm_ID());
                                            list.setCasePrice("0");
                                            list.setTransactionType("FG");
                                            list.setPiecePrice("0");

                                            list.setLineTotal("0");
                                            list.setOdd_TotalQty(AssgnQtyArray.get(p).getTotQty());
                                            list.setVatPercent("0");
                                            //list.setDiscount(0.0);
                                            list.setElgretpieceQty("0");
                                            list.setElgretcaseQty("0");
                                            list.setRet_Invoice_No("0");
                                            list.setRsn_id("");
                                            // Integer.parseInt(RouteItemsTableAdapter.getPrdUpc(AssgnQtyArray.get(p).getItm_ID()));


                                            if (AssgnQtyArray.get(p).getWeighingItem().equals("Y")) {
                                                double upc = 1.0;
                                                double csQty = Double.parseDouble(AssgnQtyArray.get(p).getTotQty()) / upc;
                                                double pcQty = Double.parseDouble(AssgnQtyArray.get(p).getTotQty()) % upc;
                                                list.setCaseQty(String.valueOf(csQty));
                                                list.setPieceQty(String.valueOf(pcQty));

                                                list.setH_uom_qty(String.valueOf(AssgnQtyArray.get(p).getCsQty()));
                                                list.setL_uom_qty(String.valueOf(AssgnQtyArray.get(p).getPcQty()));
                                            } else {
                                                int upc = 1;
                                                int csQty = Integer.parseInt(AssgnQtyArray.get(p).getTotQty()) / upc;
                                                int pcQty = Integer.parseInt(AssgnQtyArray.get(p).getTotQty()) % upc;
                                                list.setCaseQty(String.valueOf(csQty));
                                                list.setPieceQty(String.valueOf(pcQty));

                                                list.setH_uom_qty(String.valueOf(AssgnQtyArray.get(p).getCsQty()));
                                                list.setL_uom_qty(String.valueOf(AssgnQtyArray.get(p).getPcQty()));
                                            }
                                            list.setUpc(String.valueOf(upc));
                                            list.setH_uom_upc(String.valueOf(AssgnQtyArray.get(p).getHuomupc()));
                                            list.setL_uom_upc(String.valueOf(AssgnQtyArray.get(p).getLuomupc()));
                                            list.setH_uom_id(String.valueOf(AssgnQtyArray.get(p).getHuomid()));
                                            list.setL_uom_id(String.valueOf(AssgnQtyArray.get(p).getLuomid()));
                                            //  list.setH_uom_price("0.00");
                                            //  list.setL_uom_price("0.00");

                                            list.setCasePrice(RouteItemsSelUOMTableAdapter.getUomPrice(AssgnQtyArray.get(p).getItm_ID(), AssgnQtyArray.get(p).getHuomid()));
                                            list.setPiecePrice(RouteItemsSelUOMTableAdapter.getUomPrice(AssgnQtyArray.get(p).getItm_ID(), AssgnQtyArray.get(p).getLuomid()));


                                            list.setH_uom_price(RouteItemsSelUOMTableAdapter.getUomPrice(AssgnQtyArray.get(p).getItm_ID(), AssgnQtyArray.get(p).getHuomid()));
                                            list.setL_uom_price(RouteItemsSelUOMTableAdapter.getUomPrice(AssgnQtyArray.get(p).getItm_ID(), AssgnQtyArray.get(p).getLuomid()));

                                            model.add(list);
                                        }
                                        SalesTransactionDeliveryDetailTableAdapter.insertAllSalesDetails(model);

                                        RecalculateSalesDetails();
                                        RecalculateSalesDetailsForPromInvoice();
                                        if (isPage.equals("orderDelivery")) {
                                            Intent intent = new Intent(PromotionReviewActivity.this, InvoiceSummaryActivity.class);
                                            intent.putExtra("customer_id", customer_id);
                                            intent.putExtra("transaction_id", transaction_id);
                                            intent.putExtra("payment_type", payment_type);
                                            intent.putExtra("isPage", isPage);
                                            intent.putExtra("salID", salID);
                                            intent.putExtra("headIdRecent", headIdRecent);
                                            intent.putExtra("order_Number", order_Number);
                                            startActivity(intent);
                                            finish();
                                        } else {
                                            Assign_list_temp.clear();
                                            Assign_list_temp = AssignmentQtyTableAdapter.getPromotionItemsQtyByPrmid();
                                            for (int k = 0; k < Assign_list_temp.size(); k++) {
                                                int totalQtyInPieces = Integer.parseInt(Assign_list_temp.get(k).getTotQty());
                                                String loweruomid = RouteItemsSelUOMTableAdapter.getMinUpcIdNew(Assign_list_temp.get(k).getItm_ID());
                                                AssignmentQtyTableAdapter.updateqty(Assign_list_temp.get(k).getItm_ID(), Assign_list_temp.get(k).getPrm_ID(), totalQtyInPieces, loweruomid);
                                            }
                                            Assign_list_temp.clear();
                                            Assign_list_temp = AssignmentQtyTableAdapter.getPromotionItemsQtyNew();
                                            for (int j = 0; j < Assign_list_temp.size(); j++) {

                                                //ArrayList<SalesDetailDataModel> datatemp=SalesTransactionDetailTableAdapter.getfgqtybyitemid(Assign_list_temp.get(i).getItm_ID());
                                                //for (int a = 0; a < datatemp.size(); a++) {
                                                int prmqty = Integer.parseInt(Assign_list_temp.get(j).getTotQty());
                                                String loweruomid = RouteItemsSelUOMTableAdapter.getMinUpcIdNew(Assign_list_temp.get(j).getItm_ID());
                                                SalesTransactionDetailTableAdapter.updateQtyWithprmdatanew(Assign_list_temp.get(j).getItm_ID(), "FG", prmqty, loweruomid);
                                            }
                                            Intent intent = new Intent(PromotionReviewActivity.this, DeliveryPromotionActivity.class);
                                            intent.putExtra("customer_id", customer_id);
                                            intent.putExtra("trans_id", transaction_id);
                                            intent.putExtra("transaction_id", transaction_id);
                                            intent.putExtra("payment_type", payment_type);
                                            intent.putExtra("isPage", isPage);
                                            intent.putExtra("dsp_id", salID);
                                            intent.putExtra("headIdRecent", headIdRecent);
                                            intent.putExtra("order_Number", order_Number);


                                            intent.putExtra("headIdRecent", headIdRecent);
                                            intent.putExtra("order_Number", order_Number);
                                            intent.putExtra("customer_id", customer_id);
                                            intent.putExtra("header_id", header_id);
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
                                            intent.putExtra("dsp_ord_id", dspOrderId);

                                            startActivity(intent);
                                            Toast.makeText(this, getResources().getString(R.string.Sales_Request_added_successfully), Toast.LENGTH_SHORT).show();
                                            finish();
                                        }

                                    }
                                }
                            }
                        } else {
                            int higheruom = 1;
                            int loweruom = 1;
                            promotype = "PLI";
                            tvpriceassqty.setText(getResources().getString(R.string.Price));
                            priceFlag = "Price";
                            tvvanstkid.setText("");

                            if (pomotionList.get(i).getPrm_prt_id().equals("2")) {
                                //holder.customer_alphabet.setBackgroundColor(cContext.getResources().getColor(R.color.green_one));
                                customer_promotion.setBackgroundResource(R.drawable.pl);

                            }
                            if (pomotionList.get(i).getPrm_prt_id().equals("3")) {
                                //holder.customer_alphabet.setBackgroundColor(cContext.getResources().getColor(R.color.green_one));
                                customer_promotion.setBackgroundResource(R.drawable.al);
                            }
                            if (languageManager.getLang().equals("en")) {
                                tvPromotionDecr.setText(pomotionList.get(i).getPrmDescription());
                            } else {
                                tvPromotionDecr.setText(pomotionList.get(i).getPrm_arabic_name());
                            }
                            tvPromotionId.setText(pomotionList.get(i).getPrmNumber());
                            tvPromotionId_no.setText(pomotionList.get(i).getPrmId());
                            tvPromotionstartdate.setText(pomotionList.get(i).getPrmStartDate());
                            tvPromotionenddate.setText(pomotionList.get(i).getPrmEndDate());
                            tvPromotionDecr.setText(pomotionList.get(i).getPrmDescription());
                            tvPromotiionarbdesc.setText(pomotionList.get(i).getPrm_arabic_name());
                            tvPromotionprtid.setText(pomotionList.get(i).getPrm_prt_id());
                            pomotionReview.clear();
                            ArrayList<ItemsHigherLowerUOMDataModel> higheruomlist = new ArrayList<>();
                            ArrayList<ItemsHigherLowerUOMDataModel> loweruomlist = new ArrayList<>();
                            ArrayList<ItemsHigherLowerUOMDataModel> Vanhigheruomlist = new ArrayList<>();
                            ArrayList<ItemsHigherLowerUOMDataModel> Vanloweruomlist = new ArrayList<>();
                            //for (int j = 0; j < pomotionList.get(i).getPromoAssignment().size(); j++) {
                            for (int j = 0; j < pomotionList.get(i).getPromoQualification().size(); j++) {
                                //unitpercase=Integer.parseInt(data.get(i).getUpc());
                                PromotionReviewDataModel model = new PromotionReviewDataModel();
                                String ItmCode = "";
                                //ItmCode = pomotionList.get(i).getPromoAssignment().get(j).getAsd_ash_ID();
                                ItmCode = pomotionList.get(i).getPromoQualification().get(j).getQld_prd_ID();
                                model.setItemCode(ItmCode);
                                model.setPrd_code(RouteItemsTableAdapter.getSingleItemCode(ItmCode));
                                model.setSpec(RouteItemsTableAdapter.getSpec(ItmCode));
                                model.setPromotionType("PLI");
                                //double case_price= Double.parseDouble(RouteItemsTableAdapter.getItemCasePrice(customer_id,ItmCode));
                                //double piece_price= Double.parseDouble(RouteItemsTableAdapter.getItemPiecePrice(customer_id,ItmCode));
                                int upc = 1;//Integer.parseInt(RouteItemsTableAdapter.getPrdUpc(ItmCode));
                                if (languageManager.getLang().equals("en")) {
                                    model.setItemName(RouteItemsTableAdapter.getSingleItemName(ItmCode));
                                } else {
                                    model.setItemName(RouteItemsTableAdapter.getSingleArabicItemName(ItmCode));
                                }
                                model.setUpc(String.valueOf(upc));
                                unitpercase = 1;// Integer.parseInt(RouteItemsTableAdapter.getPrdUpc(ItmCode));
                                //model.setSoldCsQty(soldCsQty[i]);
                                //model.setPcQty(pcQty[i]);
                                //model.setAssCaseQty(assCaseQty[i]);
                                //model.setAssPieceQty(assPieceQty[i]);
                                String weighingItem = RouteItemsTableAdapter.getWeighingItem(ItmCode);
                                if (weighingItem.equals("Y")) {
                                    double TotQty = 0.0;
                                    if (routeType.equals("OR")) {
                                        TotQty = Double.parseDouble(SalesOrderDetailTableAdapter.GetFinalQty(ItmCode));
                                    } else {
                                        TotQty = Double.parseDouble(SalesTransactionDetailTableAdapter.GetFinalQty(ItmCode, "'SL'"));
                                    }
                                    double csQty = TotQty / unitpercase;
                                    double pcQty = TotQty % unitpercase;
                                    model.setSoldCsQty(String.valueOf(csQty));
                                    model.setPcQty(String.valueOf(pcQty));
                                } else {
                                    int TotQty = 0;
                                    if (routeType.equals("OR")) {
                                        TotQty = Integer.parseInt(SalesOrderDetailTableAdapter.GetFinalQty(ItmCode));
                                    } else {
                                        TotQty = Integer.parseInt(SalesTransactionDetailTableAdapter.GetFinalQty(ItmCode, "'SL'"));
                                    }
                                    int csQty = TotQty / unitpercase;
                                    int pcQty = TotQty % unitpercase;
                                    model.setSoldCsQty(String.valueOf(csQty));
                                    model.setPcQty(String.valueOf(pcQty));
                                }
//                            int balcQty=0;
//                            int balpQty= 0;
//
//                            int vanstkqty = Integer.parseInt(StockTableAdapter.getFinalQty(ItmCode));
//                            balcQty = vanstkqty / upc;
//
//                            balpQty = vanstkqty % upc;
//
//                            model.setVanStkcsqty(String.valueOf(balcQty));
//                            model.setVanStkpcqty(String.valueOf(balpQty));
                                double lineitemamt = 0.0;
                                if (routeType.equals("OR")) {
                                    lineitemamt = SalesOrderDetailTableAdapter.GetLineItemAmt(ItmCode);
                                } else {
                                    lineitemamt = SalesTransactionDetailTableAdapter.GetLineItemAmt(ItmCode, "SL");
                                }

                                //  model.setAssCaseQty(String.valueOf(lineitemamt));
                                model.setAssCaseQty(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", lineitemamt));
                                double disc = 0.0;
                                if (String.valueOf(pomotionList.get(i).getPrt_value()).equals("PLI")) {
                                    disc = (lineitemamt * AppliedPromoAmount) / 100;
                                    tvDiscperc.setText(getResources().getString(R.string.disc_percent));
                                    //tvDiscamt.setText(format(Locale.US,"%,.2f", AppliedPromoAmount));
                                    tvDiscamt.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", AppliedPromoAmount));

                                } else {
                                    //disc=((csQty * (case_price - AppliedPromoAmount)) +
                                    //        (pcQty * (piece_price - AppliedPromoAmount)));
                                    //disc=  TotQty*AppliedPromoAmount;
                                    disc = AppliedPromoAmount;
                                    tvDiscperc.setText(getResources().getString(R.string.Disc_Amt));
                                    //tvDiscamt.setText(format(Locale.US,"%,.2f", disc));
                                    tvDiscamt.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", disc));

                                }
                                double newlineitemamt = 0.0;
                                if (lineitemamt > 0) {
                                    newlineitemamt = lineitemamt - disc;
                                }
                                //model.setAssPieceQty(String.valueOf(newlineitemamt));
                                model.setAssPieceQty(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", newlineitemamt));
                                // model.setDisc(format(Locale.US,"%,.2f", lineitemamt-newlineitemamt));
                                model.setDisc(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", lineitemamt - newlineitemamt));
                                model.setTvdisc(getResources().getString(R.string.Discc));
                                //model.setDisc("");
                                tvpriceassqty.setText(getResources().getString(R.string.Price));
                                priceFlag = "Price";
                                tvvanstkid.setText("");
                                model.setCs(getResources().getString(R.string.Old));
                                model.setPc(getResources().getString(R.string.New));
                                model.setCsplus("0");
                                model.setCsminus("0");
                                model.setPcplus("0");
                                model.setPcminus("0");


                                maxallowedqty.setVisibility(View.GONE);
                                maxcs.setVisibility(View.GONE);
                                maxpc.setVisibility(View.GONE);
                                tvMaxAllowedCsQty.setVisibility(View.GONE);
                                tvMaxAllowedPcQty.setVisibility(View.GONE);
                                // model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(pomotionList.get(i).getPrmId()));
                                model.setSelectedHigherUom("-1");
                                model.setSelectedLowerUom("-1");

                                maxallowedqty.setText(getResources().getString(R.string.max_allowed_qty));
                                maxAllowedQtyFlag = "Max Allowed Qty";
                                maxcs.setText(getResources().getString(R.string.Old));
                                maxpc.setText(getResources().getString(R.string.New));


                                model.setEnteredtotal("");
                                model.setEnteredtotalQty("");

                                if (weighingItem.equals("Y")) {
                                    double TotQty = 0;
                                    double csQty = 0;
                                    double pcQty = 0;
                                    String HigherUOMname = "Cs";
                                    String LowerUOMname = "Pc";
                                    if (routeType.equals("OR")) {
                                        TotQty = Double.parseDouble(SalesOrderDetailTableAdapter.GetFinalQty(ItmCode));
                                        csQty = Double.parseDouble(SalesOrderDetailTableAdapter.GetHUomQty(ItmCode));
                                        pcQty = Double.parseDouble(SalesOrderDetailTableAdapter.GetLUomQty(ItmCode));
                                        HigherUOMname = SalesOrderDetailTableAdapter.GetHUomName(ItmCode);
                                        LowerUOMname = SalesOrderDetailTableAdapter.GetLUomName(ItmCode, HigherUOMname);

                                    } else {
                                        TotQty = Double.parseDouble(SalesTransactionDetailTableAdapter.GetFinalQty(ItmCode, "'SL'"));
                                        csQty = Double.parseDouble(SalesTransactionDetailTableAdapter.GetHUomQty(ItmCode));
                                        pcQty = Double.parseDouble(SalesTransactionDetailTableAdapter.GetLUomQty(ItmCode));
                                        HigherUOMname = SalesTransactionDetailTableAdapter.GetHUomName(ItmCode);
                                        LowerUOMname = SalesTransactionDetailTableAdapter.GetLUomName(ItmCode, HigherUOMname);
                                    }

                                    model.setSoldtotQty(String.valueOf(TotQty));
                                    model.setSoldCsQty(String.valueOf(csQty));
                                    model.setPcQty(String.valueOf(pcQty));
                                    if (HigherUOMname.equals(LowerUOMname)) {
                                        LowerUOMname = "";
                                        model.setPcQty("");
                                    }

                                    model.setCs(HigherUOMname);
                                    model.setPc(LowerUOMname);
                                    int balcQty = 0;
                                    int balpQty = 0;

                                    double vanstkqty = Double.parseDouble(StockTableAdapter.getFinalQty(ItmCode));
                                    double saleqty = Double.parseDouble(SalesTransactionDetailTableAdapter.GetFinalQty(ItmCode, "'SL','FC'"));
                                    int totalFgQty = AssignmentQtyTableAdapter.getTotalQtyByItemId(ItmCode);
                                    vanstkqty = vanstkqty - saleqty - totalFgQty;
                                    if (routeType.equals("LDL")){
                                        ArrayList<DeliveryDetailNewDataModel> list = DeliveryDetailTableAdapter.getAllDeliverDetailsFGData(salID);
                                        for (int k = 0; k < list.size(); k++) {
                                            if (list.get(k).getItem_id().equals(ItmCode)) {
                                                String huomUpc = RouteItemsSelUOMTableAdapter.getUPC(list.get(k).getItem_id(), list.get(k).getFinal_h_uom());
                                                String luomUpc = RouteItemsSelUOMTableAdapter.getUPC(list.get(k).getItem_id(), list.get(k).getFinal_l_uom());
                                                String LiHQty = (list.get(k).getFinal_qty());
                                                String LILQty = (list.get(k).getFinal_qty_Piece());
                                                vanstkqty = Integer.parseInt(LiHQty) * Integer.parseInt(huomUpc) + Integer.parseInt(LILQty) * Integer.parseInt(luomUpc);
                                            }
                                        }
                                    }
                                    //balcQty = vanstkqty / upc;

                                    //balpQty = vanstkqty % upc;


                                    ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                                    uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(ItmCode));

                                    String[] returnArrayH = getQtyDistributionDb(uomList, String.valueOf(vanstkqty));
                                    double higheruomqty = Double.parseDouble(returnArrayH[1]);
                                    String VanHigherUOMname = returnArrayH[3];
//                                higheruom=Integer.parseInt(returnArrayH[4]);

                                    String[] returnArrayL = getLQtyDistributionDb(uomList, returnArrayH[2]);
                                    double hloweruomqty = Double.parseDouble(returnArrayL[1]);
                                    String VanLowerUOMname = returnArrayL[3];
//                                loweruom=Integer.parseInt(returnArrayL[4]);


                                    model.setVan_stk_total(String.valueOf(vanstkqty));
                                    model.setVanstkhuomname(VanHigherUOMname);
                                    model.setVanstkluomname(VanLowerUOMname);


                                    model.setVanStkcsqty(String.valueOf(higheruomqty));
                                    model.setVanStkpcqty(String.valueOf(hloweruomqty));
                                } else {
                                    int TotQty = 0;
                                    int csQty = 0;
                                    int pcQty = 0;
                                    String HigherUOMname = "Cs";
                                    String LowerUOMname = "Pc";
                                    if (routeType.equals("OR")) {
                                        TotQty = Integer.parseInt(SalesOrderDetailTableAdapter.GetFinalQty(ItmCode));
                                        csQty = Integer.parseInt(SalesOrderDetailTableAdapter.GetHUomQty(ItmCode));
                                        pcQty = Integer.parseInt(SalesOrderDetailTableAdapter.GetLUomQty(ItmCode));
                                        HigherUOMname = SalesOrderDetailTableAdapter.GetHUomName(ItmCode);
                                        LowerUOMname = SalesOrderDetailTableAdapter.GetLUomName(ItmCode, HigherUOMname);

                                    } else {
                                        TotQty = Integer.parseInt(SalesTransactionDetailTableAdapter.GetFinalQty(ItmCode, "'SL'"));
                                        csQty = Integer.parseInt(SalesTransactionDetailTableAdapter.GetHUomQty(ItmCode));
                                        pcQty = Integer.parseInt(SalesTransactionDetailTableAdapter.GetLUomQty(ItmCode));
                                        HigherUOMname = SalesTransactionDetailTableAdapter.GetHUomName(ItmCode);
                                        LowerUOMname = SalesTransactionDetailTableAdapter.GetLUomName(ItmCode, HigherUOMname);
                                    }

                                    model.setSoldtotQty(String.valueOf(TotQty));
                                    model.setSoldCsQty(String.valueOf(csQty));
                                    model.setPcQty(String.valueOf(pcQty));
                                    if (HigherUOMname.equals(LowerUOMname)) {
                                        LowerUOMname = "";
                                        model.setPcQty("");
                                    }

                                    model.setCs(HigherUOMname);
                                    model.setPc(LowerUOMname);
                                    int balcQty = 0;
                                    int balpQty = 0;

                                    int vanstkqty = Integer.parseInt(StockTableAdapter.getFinalQty(ItmCode));
                                    int saleqty = Integer.parseInt(SalesTransactionDetailTableAdapter.GetFinalQty(ItmCode, "'SL','FC'"));
                                    int totalFgQty = AssignmentQtyTableAdapter.getTotalQtyByItemId(ItmCode);
                                    vanstkqty = vanstkqty - saleqty -totalFgQty;

                                    if (routeType.equals("LDL")){
                                        ArrayList<DeliveryDetailNewDataModel> list = DeliveryDetailTableAdapter.getAllDeliverDetailsFGData(salID);
                                        for (int k = 0; k < list.size(); k++) {
                                            if (list.get(k).getItem_id().equals(ItmCode)) {
                                                String huomUpc = RouteItemsSelUOMTableAdapter.getUPC(list.get(k).getItem_id(), list.get(k).getFinal_h_uom());
                                                String luomUpc = RouteItemsSelUOMTableAdapter.getUPC(list.get(k).getItem_id(), list.get(k).getFinal_l_uom());
                                                String LiHQty = (list.get(k).getFinal_qty());
                                                String LILQty = (list.get(k).getFinal_qty_Piece());
                                                vanstkqty = Integer.parseInt(LiHQty) * Integer.parseInt(huomUpc) + Integer.parseInt(LILQty) * Integer.parseInt(luomUpc);
                                            }
                                        }
                                    }
                                    //balcQty = vanstkqty / upc;

                                    //balpQty = vanstkqty % upc;

//                            Vanhigheruomlist = RouteItemsSelUOMTableAdapter.getHigherUom(ItmCode, vanstkqty);
//                            String VanHigherUOMname = Vanhigheruomlist.get(0).getUomName();
//                            higheruom = Integer.parseInt(Vanhigheruomlist.get(0).getUpc());
//                            int higheruomqty = Integer.parseInt(Vanhigheruomlist.get(0).getReminder());
//                            Vanloweruomlist = RouteItemsSelUOMTableAdapter.getLowerUom(ItmCode, vanstkqty-Integer.parseInt(Vanhigheruomlist.get(0).getUsedtotqty()));
//                            String VanLowerUOMname = Vanloweruomlist.get(0).getUomName();
//                            loweruom = Integer.parseInt(Vanloweruomlist.get(0).getUpc());
//                            int hloweruomqty = Integer.parseInt(Vanloweruomlist.get(0).getUsedtotqty());


                                    ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                                    uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(ItmCode));

                                    String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(vanstkqty));
                                    int higheruomqty = Integer.parseInt(returnArrayH[1]);
                                    String VanHigherUOMname = returnArrayH[3];
                                    higheruom = Integer.parseInt(returnArrayH[4]);

                                    String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
                                    int hloweruomqty = Integer.parseInt(returnArrayL[1]);
                                    String VanLowerUOMname = returnArrayL[3];
                                    loweruom = Integer.parseInt(returnArrayL[4]);


                                    model.setVan_stk_total(String.valueOf(vanstkqty));
                                    model.setVanstkhuomname(VanHigherUOMname);
                                    model.setVanstkluomname(VanLowerUOMname);


                                    model.setVanStkcsqty(String.valueOf(higheruomqty));
                                    model.setVanStkpcqty(String.valueOf(hloweruomqty));
                                }


                                model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(ItmCode));
                                model.setSelectedHigherUom("0");
                                model.setSelectedLowerUom("0");
                                //list.setCasePrice("0.00");
                                //list.setPiecePrice("0.00");
                                model.setLowerUpc("0");
                                model.setHigherUpc("0");
                                model.setIndex(String.valueOf(j));
                                model.setCaseprice("0.00");
                                model.setPieceprice("0.00");
                                tvmaxAllowedtotalQtyinpcsnew.setText("");
                                tvvaluepromotionbalance.setText("");
                                tv_promo_bal_new.setText("");
                                if (lineitemamt > 0) {
                                    pomotionReview.add(model);
                                }
                            }

                            tvMaxAllowedCsQty.setText("0");
                            tvMaxAllowedPcQty.setText("0");
                            tvPerceValueAmt.setVisibility(View.GONE);
                            tvPerceValue.setVisibility(View.GONE);
                            rvPromotionList.setVisibility(View.VISIBLE);
                            gridheading.setVisibility(View.VISIBLE);
                            tvDiscperc.setVisibility(View.VISIBLE);
                            tvDiscamt.setVisibility(View.VISIBLE);
                            promotionReviewAdapter.notifyDataSetChanged();

                            if (pomotionReview.size() > 0) {
                                tvNoData.setVisibility(View.GONE);
                            } else {
                                tvNoData.setVisibility(View.VISIBLE);
                            }
                            break;
                        }

                    } //PLI  end

                    if (String.valueOf(pomotionList.get(i).getPrt_value()).equals("POI") || String.valueOf(pomotionList.get(i).getPrt_value()).equals("AOI")) {
                        tvmaxAllowedtotalQtyinpcsnew.setVisibility(View.VISIBLE);
                        tv_promo_amount.setVisibility(View.INVISIBLE);
                        tvvaluepromotionbalance.setVisibility(View.INVISIBLE);


                        //POI  start
                        //promotype="PLI";
                        //tvpriceassqty.setText("Price");
                        int TotalQualified = 0;
                        double TotalLineitemAmt = 0.0;
                        double TotalPromoAmt = 0.0;
                        int free_qty = 0;
                        int unitpercase = 0;
                        if (pomotionList.get(i).getPrm_ItemType().equals("A")) {

                            if (routeType.equals("OR")) {
                                ArrayList<SalesOrderDetailsDataModel> data = SalesOrderDetailTableAdapter.getNewCollectionDetailsAllItem(header_id);
                                for (int k = 0; k < data.size(); k++) {
                                    //unitpercase=Integer.parseInt(data.get(i).getUpc());
//                                TotalQualified = TotalQualified + Integer.parseInt(data.get(k).getOdd_TotalQty());
                                    Double linedisc = LineItemDiscTableAdapter.GetLineItemDisc(data.get(k).getCld_itm_id());
                                    TotalLineitemAmt = TotalLineitemAmt + Double.parseDouble(data.get(k).getLineTotal()) - linedisc;
                                }

                            } else {
                                ArrayList<SalesDetailDataModel> data = SalesTransactionDetailTableAdapter.getSalesDetailsItemAll("SL");
                                for (int k = 0; k < data.size(); k++) {
                                    //unitpercase=Integer.parseInt(data.get(i).getUpc());
//                                TotalQualified = TotalQualified + Integer.parseInt(data.get(k).getOdd_TotalQty());
                                    Double linedisc = LineItemDiscTableAdapter.GetLineItemDisc(data.get(k).getCld_itm_id());
                                    TotalLineitemAmt = TotalLineitemAmt + Double.parseDouble(data.get(k).getLineTotal()) - linedisc;
                                }
                            }
                        } else {

                            for (int j = 0; j < pomotionList.get(i).getPromoQualification().size(); j++) {
                                if (routeType.equals("OR")) {
                                    ArrayList<SalesOrderDetailsDataModel> data = SalesOrderDetailTableAdapter.getNewCollectionDetailsItem(header_id, pomotionList.get(i).getPromoQualification().get(j).getQld_prd_ID());
                                    for (int k = 0; k < data.size(); k++) {
                                        //unitpercase=Integer.parseInt(data.get(i).getUpc());
//                                    TotalQualified = TotalQualified + Integer.parseInt(data.get(k).getOdd_TotalQty());
                                        Double linedisc = LineItemDiscTableAdapter.GetLineItemDisc(data.get(k).getCld_itm_id());
                                        TotalLineitemAmt = TotalLineitemAmt + Double.parseDouble(data.get(k).getLineTotal()) - linedisc;
                                    }
                                } else {
                                    ArrayList<SalesDetailDataModel> data = SalesTransactionDetailTableAdapter.getSalesDetailsItem(pomotionList.get(i).getPromoQualification().get(j).getQld_prd_ID(), "SL");
                                    for (int k = 0; k < data.size(); k++) {
                                        //unitpercase=Integer.parseInt(data.get(i).getUpc());
//                                    TotalQualified = TotalQualified + Integer.parseInt(data.get(k).getOdd_TotalQty());
                                        Double linedisc = LineItemDiscTableAdapter.GetLineItemDisc(data.get(k).getCld_itm_id());
                                        TotalLineitemAmt = TotalLineitemAmt + Double.parseDouble(data.get(k).getLineTotal()) - linedisc;
                                    }

                                }

                            }


                        }
                        if (TotalLineitemAmt > 0) {
                            for (int l = 0; l < pomotionList.get(i).getPromoRange().size(); l++) {
                                int range_hi = pomotionList.get(i).getPromoRange().get(l).getPrr_MaxValue();
                                int range_low = pomotionList.get(i).getPromoRange().get(l).getPrr_MinValue();
                                if (Integer.parseInt(pomotionList.get(i).getPrmRepeatRange()) == 0) {
                                    Double newData = new Double(pomotionList.get(i).getPromoRange().get(l).getPrr_Value());
                                    if (1 == 1)  // qualification on qty
                                    {

                                        // convert into int
                                        //int value = newData.intValue();
                                        if ((TotalLineitemAmt >= range_low) &&
                                                (TotalLineitemAmt <= range_hi)) {
                                            TotalPromoAmt = TotalPromoAmt + newData;
                                        }
                                    } else   // qualification on amt
                                    {
                                        if ((TotalLineitemAmt >= range_low) &&
                                                (TotalLineitemAmt <= range_hi)) {
                                            TotalPromoAmt += newData;
                                            ////Added By Hrishi on 31May2018
                                        }
                                    }
                                } else {
                                    Double newData = new Double(pomotionList.get(i).getPromoRange().get(l).getPrr_Value());
                                    if (1 == 1)  // qualification on qty
                                    {

                                        int value = newData.intValue();
                                        TotalPromoAmt = (TotalLineitemAmt / range_low) *
                                                newData;
                                    } else  // qualification on amt
                                    {
                                        TotalPromoAmt = (TotalLineitemAmt / range_low) *
                                                newData;
                                    }
                                }
                            }
                        }
                        double AppliedPromoAmount = TotalPromoAmt;

                        if (AppliedPromoAmount > 0) {
                            if (FirstSuccesspageno == -1) {
                                FirstSuccesspageno = Pageno;
                            }
                            LastSuccesspageno = Pageno;
                        }

                        if (AppliedPromoAmount == 0) {
                            if (number == 0) {
                                Pageno = Pageno - 1;
                                getPromotiondata(0);
                            } else {
                                Pageno = Pageno + 1;
                            }

                            if (Pageno == pomotionList.size()) {
                                Pageno = LastSuccesspageno;
                                if (FirstSuccesspageno >= 0) {
                                    tvNoData.setVisibility(View.GONE);
                                    promoheading.setVisibility(View.VISIBLE);
                                    gridheading.setVisibility(View.VISIBLE);
                                } else {
                                    tvNoData.setVisibility(View.VISIBLE);
                                    promoheading.setVisibility(View.GONE);
                                    gridheading.setVisibility(View.GONE);
                                }
                                if (FirstSuccesspageno >= 0) {
                                    if (routeType.equals("OR")) {
                                        //registerReceiver(broadcast_reciever, new IntentFilter("order"));
                                        //Intent intent = new Intent(PromotionReviewActivity.this, OrderRequestConfirmationActivity.class);
                                        Intent intent = new Intent(PromotionReviewActivity.this, CollectionSummaryActivity.class);

                                        intent.putExtra("customer_id", customer_id);
                                        intent.putExtra("pKey", pKey);
                                        intent.putExtra("isPage", isPage);
                                        intent.putExtra("Type", Type);
                                        intent.putExtra("header_id", header_id);
                                        intent.putExtra("payment_type", payment_type);
                                        intent.putExtra("transaction_id", transaction_id);
                                        intent.putExtra("collectionNumber", "");
                                        intent.putExtra("expecteddate", "");

                                        if (isPage.equals("edit")) {
                                            intent.putExtra("remarks", comments);
                                        }
                                        if (isPage.equals("recent")) {
                                            intent.putExtra("ordNumber",ordNumber);
                                        } else {
                                            intent.putExtra("orderNumber",orderNumber);
                                        }
                                        intent.putExtra("List", "0");
//                                    startActivityForResult(intent,1);

                                        startActivity(intent);
                                        finish();
//                                    ConfirmDialogFragment confirmDialog = new ConfirmDialogFragment();
//                                    Bundle bundle = new Bundle();
//                                    bundle.putString("isPage", isPage);
//                                    bundle.putString("pKey", pKey);
//                                    if (isPage.equals("edit")) {
//                                        //Log.d("rem", comments);
//                                        bundle.putString("remarks", comments);
//                                    }
//                                    bundle.putString("List", "0");
//                                    confirmDialog.setArguments(bundle);
//                                    confirmDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
                                    } else {

                                        int pKey = Integer.parseInt(SalesTransactionDetailTableAdapter.getTransctionkey());
                                        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
                                        AssgnQtyArray.clear();
                                        AssgnQtyArray = AssignmentQtyTableAdapter.getPromotionItemsQty();
                                        for (int p = 0; p < AssgnQtyArray.size(); p++) {
                                            SalesDetailDataModel list = new SalesDetailDataModel();
                                            list.setCld_clr_id(String.valueOf(pKey));
                                            list.setCld_itm_id(AssgnQtyArray.get(p).getItm_ID());
                                            list.setSpec(RouteItemsTableAdapter.getSpec(AssgnQtyArray.get(p).getItm_ID()));
                                            list.setCasePrice("0");
                                            list.setTransactionType("FG");
                                            list.setPiecePrice("0");

                                            list.setLineTotal("0");
                                            list.setOdd_TotalQty(AssgnQtyArray.get(p).getTotQty());
                                            list.setVatPercent("0");
                                            //list.setDiscount(0.0);
                                            list.setElgretpieceQty("0");
                                            list.setElgretcaseQty("0");
                                            list.setRet_Invoice_No("0");
                                            list.setRsn_id("");
                                            int upc = 1;//Integer.parseInt(RouteItemsTableAdapter.getPrdUpc(AssgnQtyArray.get(p).getItm_ID()));
                                            int csQty = Integer.parseInt(AssgnQtyArray.get(p).getTotQty()) / upc;
                                            int pcQty = Integer.parseInt(AssgnQtyArray.get(p).getTotQty()) % upc;
                                            list.setCaseQty(String.valueOf(csQty));
                                            list.setPieceQty(String.valueOf(pcQty));
                                            list.setUpc(String.valueOf(upc));

                                            list.setH_uom_qty(String.valueOf(AssgnQtyArray.get(p).getCsQty()));
                                            list.setL_uom_qty(String.valueOf(AssgnQtyArray.get(p).getPcQty()));
                                            list.setH_uom_upc(String.valueOf(AssgnQtyArray.get(p).getHuomupc()));
                                            list.setL_uom_upc(String.valueOf(AssgnQtyArray.get(p).getLuomupc()));
                                            list.setH_uom_id(String.valueOf(AssgnQtyArray.get(p).getHuomid()));
                                            list.setL_uom_id(String.valueOf(AssgnQtyArray.get(p).getLuomid()));
                                            // list.setH_uom_price("0.00");
                                            // list.setL_uom_price("0.00");

                                            list.setCasePrice(RouteItemsSelUOMTableAdapter.getUomPrice(AssgnQtyArray.get(p).getItm_ID(), AssgnQtyArray.get(p).getHuomid()));
                                            list.setPiecePrice(RouteItemsSelUOMTableAdapter.getUomPrice(AssgnQtyArray.get(p).getItm_ID(), AssgnQtyArray.get(p).getLuomid()));


                                            list.setH_uom_price(RouteItemsSelUOMTableAdapter.getUomPrice(AssgnQtyArray.get(p).getItm_ID(), AssgnQtyArray.get(p).getHuomid()));
                                            list.setL_uom_price(RouteItemsSelUOMTableAdapter.getUomPrice(AssgnQtyArray.get(p).getItm_ID(), AssgnQtyArray.get(p).getLuomid()));


                                            model.add(list);
                                        }
                                        SalesTransactionDeliveryDetailTableAdapter.insertAllSalesDetails(model);

                                        RecalculateSalesDetails();
                                        RecalculateSalesDetailsForPromInvoice();

                                        if (isPage.equals("orderDelivery")) {
                                            Intent intent = new Intent(PromotionReviewActivity.this, InvoiceSummaryActivity.class);
                                            intent.putExtra("customer_id", customer_id);
                                            intent.putExtra("transaction_id", transaction_id);
                                            intent.putExtra("payment_type", payment_type);
                                            intent.putExtra("isPage", isPage);
                                            intent.putExtra("salID", salID);
                                            intent.putExtra("headIdRecent", headIdRecent);
                                            intent.putExtra("order_Number", order_Number);
                                            startActivity(intent);
                                            finish();
                                        } else {
                                            Assign_list_temp.clear();
                                            Assign_list_temp = AssignmentQtyTableAdapter.getPromotionItemsQtyByPrmid();
                                            for (int k = 0; k < Assign_list_temp.size(); k++) {
                                                int totalQtyInPieces = Integer.parseInt(Assign_list_temp.get(k).getTotQty());
                                                String loweruomid = RouteItemsSelUOMTableAdapter.getMinUpcIdNew(Assign_list_temp.get(k).getItm_ID());
                                                AssignmentQtyTableAdapter.updateqty(Assign_list_temp.get(k).getItm_ID(), Assign_list_temp.get(k).getPrm_ID(), totalQtyInPieces, loweruomid);
                                            }
                                            Assign_list_temp.clear();
                                            Assign_list_temp = AssignmentQtyTableAdapter.getPromotionItemsQtyNew();
                                            for (int j = 0; j < Assign_list_temp.size(); j++) {

                                                //ArrayList<SalesDetailDataModel> datatemp=SalesTransactionDetailTableAdapter.getfgqtybyitemid(Assign_list_temp.get(i).getItm_ID());
                                                //for (int a = 0; a < datatemp.size(); a++) {
                                                int prmqty = Integer.parseInt(Assign_list_temp.get(j).getTotQty());
                                                String loweruomid = RouteItemsSelUOMTableAdapter.getMinUpcIdNew(Assign_list_temp.get(j).getItm_ID());
                                                SalesTransactionDetailTableAdapter.updateQtyWithprmdatanew(Assign_list_temp.get(j).getItm_ID(), "FG", prmqty, loweruomid);
                                            }
                                            Intent intent = new Intent(PromotionReviewActivity.this, DeliveryPromotionActivity.class);
                                            intent.putExtra("customer_id", customer_id);
                                            intent.putExtra("trans_id", transaction_id);
                                            intent.putExtra("transaction_id", transaction_id);
                                            intent.putExtra("payment_type", payment_type);
                                            intent.putExtra("isPage", isPage);
                                            intent.putExtra("dsp_id", salID);
                                            intent.putExtra("headIdRecent", headIdRecent);
                                            intent.putExtra("order_Number", order_Number);


                                            intent.putExtra("headIdRecent", headIdRecent);
                                            intent.putExtra("order_Number", order_Number);
                                            intent.putExtra("customer_id", customer_id);
                                            intent.putExtra("header_id", header_id);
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
                                            intent.putExtra("dsp_ord_id", dspOrderId);

                                            startActivity(intent);
                                            Toast.makeText(this, getResources().getString(R.string.Sales_Request_added_successfully), Toast.LENGTH_SHORT).show();
                                            finish();
                                        }
                                    }
                                }
                            }
                        } else {
                            promotype = "POI";
                            tvpriceassqty.setText(getResources().getString(R.string.Price));
                            priceFlag = "Price";
                            tvvanstkid.setText("");
                            if (pomotionList.get(i).getPrm_prt_id().equals("4")) {
                                //holder.customer_alphabet.setBackgroundColor(cContext.getResources().getColor(R.color.green_one));
                                customer_promotion.setBackgroundResource(R.drawable.pl1);
                            }
                            if (pomotionList.get(i).getPrm_prt_id().equals("5")) {
                                //holder.customer_alphabet.setBackgroundColor(cContext.getResources().getColor(R.color.green_one));
                                customer_promotion.setBackgroundResource(R.drawable.al1);
                            }
                            if (languageManager.getLang().equals("en")) {
                                tvPromotionDecr.setText(pomotionList.get(i).getPrmDescription());
                            } else {
                                tvPromotionDecr.setText(pomotionList.get(i).getPrm_arabic_name());
                            }
                            tvPromotionId.setText(pomotionList.get(i).getPrmNumber());
                            tvPromotionId_no.setText(pomotionList.get(i).getPrmId());
                            tvPromotionstartdate.setText(pomotionList.get(i).getPrmStartDate());
                            tvPromotionenddate.setText(pomotionList.get(i).getPrmEndDate());
                            tvPromotionDecr.setText(pomotionList.get(i).getPrmDescription());
                            tvPromotiionarbdesc.setText(pomotionList.get(i).getPrm_arabic_name());
                            tvPromotionprtid.setText(pomotionList.get(i).getPrm_prt_id());
                            Double disc = 0.0;
                            if (String.valueOf(pomotionList.get(i).getPrt_value()).equals("POI")) {
                                disc = (TotalLineitemAmt * AppliedPromoAmount) / 100;
                                tvDiscperc.setText(getResources().getString(R.string.disc_percent));
                                //tvDiscamt.setText(format(Locale.US,"%,.2f", AppliedPromoAmount));
                                tvDiscamt.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", AppliedPromoAmount));
                            } else {
                                //disc=((csQty * (case_price - AppliedPromoAmount)) +
                                //        (pcQty * (piece_price - AppliedPromoAmount)));
                                disc = AppliedPromoAmount;
                                tvDiscperc.setText(getResources().getString(R.string.Disc_Amt));
                                //tvDiscamt.setText(format(Locale.US,"%,.2f", disc));
                                tvDiscamt.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", disc));

                            }

                            Double invAmt = 0.0;
                            if (pomotionList.get(i).getPrm_ItemType().equals("A")) {
                                if (routeType.equals("OR")) {
                                    ArrayList<SalesOrderDetailsDataModel> data = SalesOrderDetailTableAdapter.getNewCollectionDetailsAllItem(header_id);
                                    for (int k = 0; k < data.size(); k++) {
                                        //unitpercase=Integer.parseInt(data.get(i).getUpc());
//                                    TotalQualified = TotalQualified + Integer.parseInt(data.get(k).getOdd_TotalQty());
                                        Double linedisc = LineItemDiscTableAdapter.GetLineItemDisc(data.get(k).getCld_itm_id());
                                        invAmt = invAmt + Double.parseDouble(data.get(k).getLineTotal()) - linedisc;
                                    }

                                } else {
                                    ArrayList<SalesDetailDataModel> data = SalesTransactionDetailTableAdapter.getSalesDetailsItemAll("SL");
                                    for (int k = 0; k < data.size(); k++) {
                                        //unitpercase=Integer.parseInt(data.get(i).getUpc());
//                                    TotalQualified = TotalQualified + Integer.parseInt(data.get(k).getOdd_TotalQty());
                                        Double linedisc = LineItemDiscTableAdapter.GetLineItemDisc(data.get(k).getCld_itm_id());
                                        invAmt = invAmt + Double.parseDouble(data.get(k).getLineTotal()) - linedisc;
                                    }
                                }
                            } else {
                                for (int m = 0; m < pomotionList.get(i).getPromoQualification().size(); m++) {
                                    if (routeType.equals("OR")) {
                                        ArrayList<SalesOrderDetailsDataModel> data = SalesOrderDetailTableAdapter.getNewCollectionDetailsItem(header_id, pomotionList.get(i).getPromoQualification().get(m).getQld_prd_ID());
                                        //ArrayList<SalesOrderDetailsDataModel> data = SalesOrderDetailTableAdapter.getNewCollectionDetailsAllItem(header_id);

                                        for (int k = 0; k < data.size(); k++) {
                                            //unitpercase=Integer.parseInt(data.get(i).getUpc());
//                                        TotalQualified = TotalQualified + Integer.parseInt(data.get(k).getOdd_TotalQty());
                                            Double linedisc = LineItemDiscTableAdapter.GetLineItemDisc(data.get(k).getCld_itm_id());
                                            invAmt = invAmt + Double.parseDouble(data.get(k).getLineTotal()) - linedisc;
                                        }
                                    } else {
                                        ArrayList<SalesDetailDataModel> data = SalesTransactionDetailTableAdapter.getSalesDetailsItem(pomotionList.get(i).getPromoQualification().get(m).getQld_prd_ID(), "SL");
                                        for (int k = 0; k < data.size(); k++) {
                                            //unitpercase=Integer.parseInt(data.get(i).getUpc());
//                                        TotalQualified = TotalQualified + Integer.parseInt(data.get(k).getOdd_TotalQty());
                                            Double linedisc = LineItemDiscTableAdapter.GetLineItemDisc(data.get(k).getCld_itm_id());
                                            invAmt = invAmt + Double.parseDouble(data.get(k).getLineTotal()) - linedisc;
                                        }
                                    }
                                }


                            }

//                        Double invAmt = 0.0;
//                        for (int m = 0; m < pomotionList.get(i).getPromoQualification().size(); m++) {
//                            if(routeType.equals("OR")) {
//                                ArrayList<SalesOrderDetailsDataModel> data = SalesOrderDetailTableAdapter.getNewCollectionDetailsItem(header_id, pomotionList.get(i).getPromoQualification().get(m).getQld_prd_ID());
//                                //ArrayList<SalesOrderDetailsDataModel> data = SalesOrderDetailTableAdapter.getNewCollectionDetailsAllItem(header_id);
//
//                                for (int k = 0; k < data.size(); k++) {
//                                    //unitpercase=Integer.parseInt(data.get(i).getUpc());
//                                    TotalQualified = TotalQualified + Integer.parseInt(data.get(k).getOdd_TotalQty());
//                                    Double linedisc = LineItemDiscTableAdapter.GetLineItemDisc(data.get(k).getCld_itm_id());
//                                    invAmt = invAmt + Double.parseDouble(data.get(k).getLineTotal()) - linedisc;
//                                }
//                            }
//                            else {
//                                ArrayList<SalesDetailDataModel> data = SalesTransactionDetailTableAdapter.getSalesDetailsItem(pomotionList.get(i).getPromoQualification().get(m).getQld_prd_ID(), "SL");
//                                for (int k = 0; k < data.size(); k++) {
//                                    //unitpercase=Integer.parseInt(data.get(i).getUpc());
//                                    TotalQualified = TotalQualified + Integer.parseInt(data.get(k).getOdd_TotalQty());
//                                    Double linedisc = LineItemDiscTableAdapter.GetLineItemDisc(data.get(k).getCld_itm_id());
//                                    invAmt = invAmt + Double.parseDouble(data.get(k).getLineTotal()) - linedisc;
//                                }
//                            }
//                        }
                            maxallowedqty.setVisibility(View.VISIBLE);
                            maxallowedqty.setText("");//getResources().getString(R.string.Invoice_Amount));
                            maxAllowedQtyFlag = "Invoice Amount";
                            maxcs.setVisibility(View.VISIBLE);
                            maxpc.setVisibility(View.VISIBLE);
                            maxcs.setText(getResources().getString(R.string.Old));
                            maxpc.setText(getResources().getString(R.string.New));
                            if (String.valueOf(pomotionList.get(i).getPrt_value()).equals("POI")) {
                                tvPerceValueAmt.setVisibility(View.VISIBLE);
                                tvPerceValue.setVisibility(View.VISIBLE);
                                //tvPerceValueAmt.setText(format(Locale.US,"%,.2f", (disc)));
                                tvPerceValueAmt.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", disc));
                            } else {
                                tvPerceValueAmt.setVisibility(View.GONE);
                                tvPerceValue.setVisibility(View.GONE);
                            }


                            tvmaxAllowedtotalQtyinpcsnew.setText("");
                            tvvaluepromotionbalance.setText("");
                            tv_promo_bal_new.setText("");
                            tvMaxAllowedCsQty.setVisibility(View.VISIBLE);
                            tvMaxAllowedPcQty.setVisibility(View.VISIBLE);
                            //tvMaxAllowedCsQty.setText(format(Locale.US,"%.2f", invAmt));
                            tvMaxAllowedCsQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", invAmt));
                            //tvMaxAllowedPcQty.setText(format(Locale.US,"%.2f", (invAmt-disc)));
                            tvMaxAllowedPcQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (invAmt - disc)));
                            rvPromotionList.setVisibility(View.GONE);
                            gridheading.setVisibility(View.GONE);
                            tvDiscperc.setVisibility(View.VISIBLE);
                            tvDiscamt.setVisibility(View.VISIBLE);
                            promotionReviewAdapter.notifyDataSetChanged();

                            //if (pomotionReview.size() > 0) {
                            //    tvNoData.setVisibility(View.GONE);
                            //} else {
                            //    tvNoData.setVisibility(View.VISIBLE);
                            //}
                            break;
                        }

                    } //POI  end

                }  //page no checking end
            }// //promotion end
        }
//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
//        }

    }

    private void cast() {
//        try
        {
            albView = findViewById(R.id.abl_title);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            rl_title = albView.findViewById(R.id.rl_title);
            tvNoData = findViewById(R.id.tv_nodata_promotion_review);
            tvPromotionDecr = findViewById(R.id.tv_prm_description_promotion_review);
            tvvanstkid = findViewById(R.id.tv_vanstkid);
            tvPromotionId = findViewById(R.id.tv_prm_id_promotion_review);
            tvPromotionId_no = findViewById(R.id.tv_prm_id_code_promotion_review);
            tvPromotionstartdate = findViewById(R.id.tv_prm_start_date_promotion_review);
            tvPromotionenddate = findViewById(R.id.tv_prm_end_date_promotion_review);
            tvPromotiondesc = findViewById(R.id.tv_prm_desc_promotion_review);
            tvPromotiionarbdesc = findViewById(R.id.tv_prm_arb_desc_promotion_review);
            tvPromotionprtid = findViewById(R.id.tv_prm_prt_id_promotion_review);
            tvMaxAllowQty = findViewById(R.id.maxAllowedQTY);


            tvMaxAllowedCsQty = findViewById(R.id.tv_cs_qty_promotion_review);
            tvMaxAllowedPcQty = findViewById(R.id.tv_pc_qty_promotion_review);
            cvContinue = findViewById(R.id.cv_continue_promotion_review);
            rvPromotionList = findViewById(R.id.rv_promotion_review);
            promoheading = findViewById(R.id.const_promotion);
            gridheading = findViewById(R.id.cl_layout);
            customer_promotion = findViewById(R.id.btn_customer_icon_profile);
            tvpriceassqty = findViewById(R.id.tv_price_ass_qty);
            maxallowedqty = findViewById(R.id.maxAllowedQty);
            maxcs = findViewById(R.id.tv_cs_promotion_review);
            maxpc = findViewById(R.id.tv_pc_promotion_review);
            tvDiscperc = findViewById(R.id.Percentage);
            tvDiscamt = findViewById(R.id.DiscValue);
            tvPerceValue = findViewById(R.id.PercentageValue);
            tvPerceValueAmt = findViewById(R.id.PercentageValueAmt);
            tvmaxAllowedtotalQtyinpcs = findViewById(R.id.maxAllowedtotalQtyinpcs);
            tvmaxAllowedtotalQtyinpcsnew = findViewById(R.id.maxAllowedtotalQtyinpcsnew);
            tvvaluepromotionbalance = findViewById(R.id.valuepromotionbalance);
            tvvaluepromotionbalance_value_only = findViewById(R.id.valuepromotionbalance_value_only);
            tv_promo_bal_new = findViewById(R.id.valuepromotionbalance_value_only);
            tv_promo_amount = findViewById(R.id.tv_promo_amount);
            tv_promo_amount_value_only = findViewById(R.id.tv_promo_amount_value_only);
            tvPromotionRecalculation = findViewById(R.id.tvPromotionRecalculation);
            rlPromotionRecalculation = findViewById(R.id.rlPromotionRecalculation);
            if (logFile == null)
                logFile = new LogFile(this);


            new DismissKeyboard(this, findViewById(R.id.rl_promotion_review));
            languageManager = new LanguageManager(this);
        }
//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
//        }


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

    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.Applied_Promotions));
        if (LoginSharedPref.getRouteType().equals("DL"))
            rlPromotionRecalculation.setVisibility(View.VISIBLE);
        else
            rlPromotionRecalculation.setVisibility(View.GONE);
    }

    private void initCustomerRecyclerView() {
//        try
        {
            rvPromotionList.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
            promotionReviewAdapter = new PromotionReviewAdapter(pomotionList, this, pomotionReview, routeType, tvmaxAllowedtotalQtyinpcs.getText().toString(), customer_id, tvPromotionId_no.getText().toString(),salID);
            rvPromotionList.setAdapter(promotionReviewAdapter);
        }
//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line12 " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
//        }
    }

    private void clearData() {
        pomotionReview.clear();
        promotionReviewAdapter.notifyDataSetChanged();
    }

    @Override
    public void onBackPressed() {
        //Toast.makeText(this, String.valueOf(Pageno), Toast.LENGTH_SHORT).show();
        try {
            if (Pageno == 0 || Pageno == FirstSuccesspageno) {
//            Intent intent = new Intent(PromotionReviewActivity.this, PromotionListActivity.class);
//            intent.putExtra("customer_id", customer_id);
//            if(routeType.equals("OR")) {
//                intent.putExtra("header_id", header_id);
//            }
//            else
//            {
//                intent.putExtra("header_id", transaction_id);
//
//            }
//            intent.putExtra("transaction_id", transaction_id);
//            intent.putExtra("isPage", isPage);
//            intent.putExtra("comments", comments);
//            intent.putExtra("routeType", routeType);
//            intent.putExtra("is_order_promo", is_order_promo);
//            intent.putExtra("payment_type", payment_type);
//            intent.putExtra("Type", Type);
//            startActivity(intent);
//            finish();

                if (routeType.equals("OR")) {
                    Intent intent = new Intent(PromotionReviewActivity.this, CollectionDetailActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", header_id);

                    isPage = "newedit";
                    intent.putExtra("isPage", isPage);
                    intent.putExtra("remarks", comments);
                    intent.putExtra("payment_type", payment_type);
                    intent.putExtra("pKey", pKey);
                    startActivity(intent);
                    finish();
                } else {
                    if (isPage.equals("orderDelivery")) {
                        SalesTransactionDetailTableAdapter.deletetrxndetail();
                        TemporarySalesRequestTableAdapter.deleteFGSalesRequestTable();
                        Intent intent = new Intent(PromotionReviewActivity.this, SalesDeliveryActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        //intent.putExtra("transaction_id", header_id);
                        intent.putExtra("transaction_id", transaction_id);
                        intent.putExtra("payment_type", payment_type);
                        intent.putExtra("salID", salID);
                        intent.putExtra("order_Number", order_Number);
                        //intent.putExtra("transaction_id", transaction_id);
                        //isPage = "newedit";
                        intent.putExtra("isPage", isPage);
                        //intent.putExtra("remarks", comments);


                        startActivity(intent);
                        finish();
                    } else {

                        if (!SalesTransactionDetailTableAdapter.getitemexist("FG")) {
                            SalesBatchTableAdapter.resetFGdata("S", "FG");
                        }


                        Intent intent = new Intent(PromotionReviewActivity.this, SalesActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        //intent.putExtra("transaction_id", header_id);
                        intent.putExtra("transaction_id", transaction_id);
                        intent.putExtra("payment_type", payment_type);
                        //intent.putExtra("transaction_id", transaction_id);
                        //isPage = "newedit";
                        intent.putExtra("isPage", isPage);
                        //intent.putExtra("remarks", comments);


                        startActivity(intent);
                        finish();
                    }
                }


            } else {
                Pageno = Pageno - 1;
                getPromotiondata(0);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line13 " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private String createPromoDetailJson(String value,String prm_id) {
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        try
        {
            for (int i = 0; i < 1; i++) {
                obj = new JSONObject();
                try {
                    obj.put("Value", value);
                    obj.put("prm_ID", prm_id);

                } catch (JSONException e) {
                    e.printStackTrace();
                }

                jsonArray.put(obj);
                Log.d("obj", String.valueOf(obj));
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line14 " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

        return String.valueOf(jsonArray);
    }

    private void PromotionValueCheckingPHP(String prmid,String cusid,String value) {
//        try
        {

            String csh_id="0";
            csh_id=CustomerTableAdapter.getcsh_ID(cusid);
            Prm_Value=value;//"300";//value

            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.SelRestrictedPromoCheckPHP)
                        .setTag(SelRestrictedPromoCheckTag)
                        .setKeys(Constants.SelRestrictedPromoCheckRequestKeys)
                        .setValues(new String[]{cusid,csh_id,createPromoDetailJson(Prm_Value,prmid)})//value"751"
                        .setListener(this)
                        .setLogfile(true)
                        .start();
            } else {
                //showAlertDialog(getResources().getString(R.string.alert),getResources().getString(R.string.For_Restricted_Promotion_Internet_should_be_there), getResources().getString(R.string.ok), "", "Restricted_Internet");
                RestrictedPromotionInternetCheckFragment creditDialog = new RestrictedPromotionInternetCheckFragment();
                Bundle bundle = new Bundle();
                bundle.putString("customer_id", customer_id);
                bundle.putString("prm_id", prmid);
                bundle.putString("Pageno", String.valueOf(Pageno));

                creditDialog.setArguments(bundle);
                creditDialog.show(getSupportFragmentManager(), "CreditLimitAmt");
                return;
            }
        }
//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
//        }
    }


    private void proceeddata() {
//        try
        {
            if (Pageno == -1)
            {
                if (routeType.equals("OR"))
                {

                    //registerReceiver(broadcast_reciever, new IntentFilter("order"));

                    //Intent intent = new Intent(PromotionReviewActivity.this, OrderRequestConfirmationActivity.class);
                    Intent intent = new Intent(PromotionReviewActivity.this, CollectionSummaryActivity.class);

                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("pKey", pKey);
                    intent.putExtra("isPage", isPage);
                    intent.putExtra("Type", Type);
                    intent.putExtra("header_id", header_id);
                    intent.putExtra("payment_type", payment_type);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("collectionNumber", "");
                    intent.putExtra("expecteddate", "");

                    if (isPage.equals("edit")) {
                        intent.putExtra("remarks", comments);
                    }
                    intent.putExtra("List", "0");
                    if (isPage.equals("recent")) {
                        intent.putExtra("ordNumber",ordNumber);
                    } else {
                        intent.putExtra("orderNumber",orderNumber);
                    }
//                startActivityForResult(intent,1);

                    startActivity(intent);
                    finish();
//                ConfirmDialogFragment confirmDialog = new ConfirmDialogFragment();
//                Bundle bundle = new Bundle();
//                bundle.putString("isPage", isPage);
//                bundle.putString("pKey", pKey);
//                if (isPage.equals("edit")) {
//                    //Log.d("rem", comments);
//                    bundle.putString("remarks", comments);
//
//                }
//                bundle.putString("List", "0");
//                confirmDialog.setArguments(bundle);
//                confirmDialog.show(getSupportFragmentManager(), "StartDayFailAlert");


                }
                else if(routeType.equals("LDL")){
                    {
                        Intent intent = new Intent(this, DeliveryPromotionActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("header_id", String.valueOf(pKey));
                        intent.putExtra("trans_id", transaction_id);
                        intent.putExtra("transaction_id", transaction_id);
                        intent.putExtra("dsp_id", salID);
                        intent.putExtra("isPage", isPage);
                        intent.putExtra("routeType", "SL");
                        intent.putExtra("qtychange", "0");
//                        intent.putExtra("deliveryNumber", deliveryNumber);
//                        intent.putExtra("deliveryType", deliveryType);
//                        intent.putExtra("deliveryTypeName", deliveryTypeName);
//                        intent.putExtra("deliveryNumberLoadIn", deliveryNumberLoadIn);
                        intent.putExtra("payment_type", payment_type);
//                        intent.putExtra("isPickUpOrder", isPickUpOrder);
//                        intent.putExtra("isPickUpOrder", isPickUpOrder);
//                        intent.putExtra("departmentId", departmentId);
//                        intent.putExtra("lpoNumber", lpoNumber);
//                        intent.putExtra("deliveryNumberLoadIn", deliveryNumberLoadIn);
//                        intent.putExtra("dlnId", dlnId);
//                        intent.putExtra("type", type);
//                        intent.putExtra("invoice_status", invoice_status);
//                        intent.putExtra("dsp_ord_id", dspOrdId);


                        intent.putExtra("headIdRecent", headIdRecent);
                        intent.putExtra("order_Number", order_Number);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("header_id", header_id);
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
                        intent.putExtra("dsp_ord_id", dspOrderId);

                        startActivity(intent);
                        //finish();
//                }
                    }
                }
                else
                    {
                    /*
                    int pKey=Integer.parseInt(SalesTransactionDetailTableAdapter.getTransctionkey());
                    ArrayList<SalesDetailDataModel> model = new ArrayList<>();
                    AssgnQtyArray.clear();
                    AssgnQtyArray = AssignmentQtyTableAdapter.getPromotionItemsQty();
                    for (int p = 0; p < AssgnQtyArray.size(); p++) {
                        SalesDetailDataModel list = new SalesDetailDataModel();
                        list.setCld_clr_id(String.valueOf(pKey));
                        list.setCld_itm_id(AssgnQtyArray.get(p).getItm_ID());
                        list.setCasePrice("0");
                        list.setTransactionType("FC");
                        list.setPiecePrice("0");

                        list.setLineTotal("0");
                        list.setOdd_TotalQty(AssgnQtyArray.get(p).getTotQty());
                        list.setVatPercent("0");
                        //list.setDiscount(0.0);
                        list.setElgretpieceQty("0");
                        list.setElgretcaseQty("0");
                        list.setRet_Invoice_No("0");
                        list.setRsn_id("");
                        int upc= Integer.parseInt(RouteItemsTableAdapter.getPrdUpc(AssgnQtyArray.get(p).getItm_ID()));
                        int csQty= Integer.parseInt(AssgnQtyArray.get(p).getTotQty())/upc;
                        int pcQty= Integer.parseInt(AssgnQtyArray.get(p).getTotQty())%upc;
                        list.setCaseQty(String.valueOf(csQty));
                        list.setPieceQty(String.valueOf(pcQty));
                        list.setUpc(String.valueOf(upc));
                        model.add(list);
                    }
                    SalesTransactionDetailTableAdapter.insertAllSalesDetails(model);
                     */

                    RecalculateSalesDetails();
                    RecalculateSalesDetailsForPromInvoice();
                    if (isPage.equals("orderDelivery")) {
                        Intent intent = new Intent(PromotionReviewActivity.this, InvoiceSummaryActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("transaction_id", transaction_id);
                        intent.putExtra("payment_type", payment_type);
                        intent.putExtra("isPage", isPage);
                        intent.putExtra("salID", salID);
                        intent.putExtra("headIdRecent", headIdRecent);
                        intent.putExtra("order_Number", order_Number);
                        startActivity(intent);
                        finish();
                    }
                    else {
                        Assign_list_temp.clear();
                        Assign_list_temp = AssignmentQtyTableAdapter.getPromotionItemsQtyByPrmid();
                        for (int k = 0; k < Assign_list_temp.size(); k++) {
                            int totalQtyInPieces = Integer.parseInt(Assign_list_temp.get(k).getTotQty());
                            String loweruomid = RouteItemsSelUOMTableAdapter.getMinUpcIdNew(Assign_list_temp.get(k).getItm_ID());
                            AssignmentQtyTableAdapter.updateqty(Assign_list_temp.get(k).getItm_ID(), Assign_list_temp.get(k).getPrm_ID(), totalQtyInPieces, loweruomid);
                        }
                        Assign_list_temp.clear();
                        Assign_list_temp = AssignmentQtyTableAdapter.getPromotionItemsQtyNew();
                        for (int j = 0; j < Assign_list_temp.size(); j++) {

                            //ArrayList<SalesDetailDataModel> datatemp=SalesTransactionDetailTableAdapter.getfgqtybyitemid(Assign_list_temp.get(i).getItm_ID());
                            //for (int a = 0; a < datatemp.size(); a++) {
                            int prmqty = Integer.parseInt(Assign_list_temp.get(j).getTotQty());
                            String loweruomid = RouteItemsSelUOMTableAdapter.getMinUpcIdNew(Assign_list_temp.get(j).getItm_ID());
                            SalesTransactionDetailTableAdapter.updateQtyWithprmdatanew(Assign_list_temp.get(j).getItm_ID(), "FG", prmqty, loweruomid);
                        }
                        Intent intent = new Intent(PromotionReviewActivity.this, DeliveryPromotionActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("trans_id", transaction_id);
                        intent.putExtra("transaction_id", transaction_id);
                        intent.putExtra("payment_type", payment_type);
                        intent.putExtra("isPage", isPage);
                        intent.putExtra("dsp_id", salID);

                        intent.putExtra("headIdRecent", headIdRecent);
                        intent.putExtra("order_Number", order_Number);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("header_id", header_id);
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
                        intent.putExtra("dsp_ord_id", dspOrderId);

                        startActivity(intent);
                        Toast.makeText(this, getResources().getString(R.string.Sales_Request_added_successfully), Toast.LENGTH_SHORT).show();
                        finish();
                    }

                }
            }
            else {
                if (pomotionList.size() - 1 != Pageno) {
                    if (Validate()) {// || pomotionList.get(Pageno).getPrm_Eligibility().equals("V")) {
                        batchList2.clear();
                        batchList2 = FreeGoodTempPromoTableAdapter.getAllBatchDataNewPromo(tvPromotionId_no.getText().toString());
                        for (int k = 0; k < batchList2.size(); k++) {

                            int batch = FreeGoodTempBatchAdapter.IsBatchExists(batchList2.get(k).getItemId(), batchList2.get(k).getBatch_Code());
                            int IsBatchPrmId = FreeGoodTempBatchAdapter.IsBatchExistsPromoId(batchList2.get(k).getItemId(), batchList2.get(k).getBatch_Code(),tvPromotionId_no.getText().toString());
                            int promoBatchExist = 0;

                            if (batch == 0) {
                                // Insert batch allocation for this item
                                FreeGoodTempBatchAdapter.insertAllBatchData1(batchList2.get(k),tvPromotionId_no.getText().toString());
                            } else {
                                if((batch > 0) && (IsBatchPrmId >0)){
                                    promoBatchExist = FreeGoodTempBatchAdapter.deleteBatchRecord(batchList2.get(k).getItemId(),tvPromotionId_no.getText().toString(), batchList2.get(k).getBatch_Code());
                                    if(promoBatchExist > 0){
                                        FreeGoodTempBatchAdapter.insertAllBatchData1(batchList2.get(k),tvPromotionId_no.getText().toString());
                                    }
                                }else {
                                    int batchQty = Integer.parseInt(FreeGoodTempBatchAdapter.getLiQty(batchList2.get(k).getBatch_Code(), batchList2.get(k).getItemId(), batchList2.get(k).getDspSerialId()));
                                    int totalQty = batchQty + Integer.parseInt(batchList2.get(k).getLiQty());
                                    FreeGoodTempBatchAdapter.updateBatchQty(batchList2.get(k).getItemId(), String.valueOf(totalQty), batchList2.get(k).getBatch_Code(), batchList2.get(k).getDspSerialId());
                                }
                            }
                        }
                        if (ValidateStock()) {
                            if (priceFlag.equals("Price"))
                            //if (tvpriceassqty.getText().toString().equals(priceFlag))
                            //if(promotype.equals("PLI"))
                            {
                                if (pomotionList.get(Pageno).getPrm_isrestricted().equals("Y")) {
                                    CheckNetworkStatus status2 = new CheckNetworkStatus(getApplicationContext());
                                    if (status2.isConnected() != null) {
                                        String strdisc = "0.0";
                                        double disc = 0.0;
                                        try {

                                            for (int i = 0; i < pomotionReview.size(); i++) {
                                                disc = disc + Double.parseDouble(pomotionReview.get(i).getAssCaseQty()) - Double.parseDouble(pomotionReview.get(i).getAssPieceQty());
                                            }
                                            strdisc = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", disc);

                                            // allowedtot = Integer.parseInt(tvmaxAllowedtotalQtyinpcs.getText().toString());
                                        } catch (Exception ex) {

                                        }
                                        if (maxAllowedQtyFlag.equals("Invoice Amount")) {
                                            double disc1 = Double.parseDouble(tvMaxAllowedCsQty.getText().toString()) - Double.parseDouble(tvMaxAllowedPcQty.getText().toString());
                                            strdisc = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", disc1);

                                        }
                                        PromotionValueCheckingPHP(pomotionList.get(Pageno).getPrmId(), customer_id, strdisc);
                                        return;
                                    } else {

                                    }
                                } else {


                                    LineItemArray.clear();
                                    LineItemDiscTableAdapter.deleteData(pomotionList.get(Pageno).getPrmId());
                                    df.setRoundingMode(RoundingMode.UP);
                                    //  if (maxallowedqty.getText().toString().equals("Invoice Amount")) {
                                    //if (maxallowedqty.getText().toString().equals(maxAllowedQtyFlag)) {
                                    if (maxAllowedQtyFlag.equals("Invoice Amount")) {

                                        LineItemDiscDataModel model = new LineItemDiscDataModel();
                                        model.setPrm_ID(pomotionList.get(Pageno).getPrmId());
                                        model.setPrm_Type(pomotionList.get(Pageno).getPrt_value());
                                        model.setItm_ID("0");
                                        model.setDiscvalue(0.00);
                                        model.setCsQty("0");
                                        model.setPcQty("0");
                                        model.setTotQty("0");
                                        model.setOld_value(Double.parseDouble(tvMaxAllowedCsQty.getText().toString()));
                                        model.setNew_value(Double.parseDouble(tvMaxAllowedPcQty.getText().toString()));
                                        double disc = Double.parseDouble(tvMaxAllowedCsQty.getText().toString()) - Double.parseDouble(tvMaxAllowedPcQty.getText().toString());
                                        //String strdisc = df.format(disc);
                                        String strdisc = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", disc);

                                        double discnew = Double.parseDouble(strdisc);
                                        model.setDisc(discnew);
                                        LineItemArray.add(model);

                                        LineItemDiscTableAdapter.insertLineItemDisc(LineItemArray);
                                    } else {

                                        for (int i = 0; i < pomotionReview.size(); i++) {
                                            LineItemDiscDataModel model = new LineItemDiscDataModel();
                                            model.setDiscvalue(0.00);
                                            model.setPrm_ID(pomotionList.get(Pageno).getPrmId());
                                            model.setPrm_Type(pomotionList.get(Pageno).getPrt_value());
                                            model.setItm_ID(pomotionReview.get(i).getItemCode());
                                            model.setCsQty(pomotionReview.get(i).getSoldCsQty());
                                            model.setPcQty(pomotionReview.get(i).getPcQty());
                                            int upc = 1;//Integer.parseInt(RouteItemsTableAdapter.getPrdUpc(pomotionReview.get(i).getItemCode()));
                                            //int tot=(upc* Integer.parseInt(pomotionReview.get(i).getSoldCsQty()))+Integer.parseInt(pomotionReview.get(i).getPcQty());
                                            //model.setTotQty(String.valueOf(tot));
                                            model.setTotQty(pomotionReview.get(i).getSoldtotQty());
                                            model.setOld_value(Double.parseDouble(pomotionReview.get(i).getAssCaseQty()));
                                            model.setNew_value(Double.parseDouble(pomotionReview.get(i).getAssPieceQty()));
                                            double disc = Double.parseDouble(pomotionReview.get(i).getAssCaseQty()) - Double.parseDouble(pomotionReview.get(i).getAssPieceQty());
//                                        String strdisc = df.format(disc);
                                            //String strdisc = format(Locale.US,"%,.2f", disc);
                                            String strdisc = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", disc);

                                            double discnew = Double.parseDouble(strdisc);
                                            model.setDisc(discnew);
                                            LineItemArray.add(model);
                                        }
                                        LineItemDiscTableAdapter.insertLineItemDisc(LineItemArray);
                                    }

                                }
                            } else {

                                if (pomotionList.get(Pageno).getPrm_isrestricted().equals("Y")) {
                                    CheckNetworkStatus status2 = new CheckNetworkStatus(getApplicationContext());
                                    if (status2.isConnected() != null) {

                                        int allowedtot = 0;
                                        int totq = 0;
                                        double value = 0.0;
                                        try {

                                            for (int i = 0; i < pomotionReview.size(); i++) {
                                                int csQty = Integer.parseInt(pomotionReview.get(i).getAssCaseQty());
                                                int pcQty = Integer.parseInt(pomotionReview.get(i).getAssPieceQty());
                                                int huomupc = Integer.parseInt(pomotionReview.get(i).getHigherUpc());
                                                int luomupc = Integer.parseInt(pomotionReview.get(i).getLowerUpc());
                                                totq = totq + (csQty * huomupc + pcQty * luomupc);
                                                //value = value + Double.parseDouble(pomotionReview.get(i).getAssCaseQty()) * Double.parseDouble(pomotionReview.get(i).getCaseprice()) + Double.parseDouble(pomotionReview.get(i).getAssPieceQty()) * Double.parseDouble(pomotionReview.get(i).getPieceprice());

                                            }


                                            allowedtot = totq;//Integer.parseInt(tvmaxAllowedtotalQtyinpcs.getText().toString());
                                        } catch (Exception ex) {

                                        }

                                        PromotionValueCheckingPHP(pomotionList.get(Pageno).getPrmId(), customer_id, String.valueOf(allowedtot));
                                        return;
                                    } else {

                                    }
                                } else {
                                    QualificationQtyTableAdapter.deleteData(pomotionList.get(Pageno).getPrmId());
                                    QualificationQtyTableAdapter.insertAllQualificationItems(QualQtyArray);
                                    AssgnQtyArray.clear();
                                    AssignmentQtyTableAdapter.deleteData(pomotionList.get(Pageno).getPrmId());
                                    for (int i = 0; i < pomotionReview.size(); i++) {
                                        AssignmentQtyDataModel model = new AssignmentQtyDataModel();
                                        model.setPrm_ID(pomotionList.get(Pageno).getPrmId());
                                        model.setAssign_ID(pomotionList.get(Pageno).getPromoAssignID());
                                        model.setItm_ID(pomotionReview.get(i).getItemCode());
                                        model.setCsQty(pomotionReview.get(i).getAssCaseQty());
                                        model.setPcQty(pomotionReview.get(i).getAssPieceQty());
                                        model.setHuomid(pomotionReview.get(i).getSelectedHigherUom());
                                        model.setLuomid(pomotionReview.get(i).getSelectedLowerUom());
                                        model.setHuomupc(pomotionReview.get(i).getHigherUpc());
                                        model.setLuomupc(pomotionReview.get(i).getLowerUpc());

                                        //int upc =1;// Integer.parseInt(RouteItemsTableAdapter.getPrdUpc(pomotionReview.get(i).getItemCode()));
                                        int csQty = Integer.parseInt(pomotionReview.get(i).getAssCaseQty());
                                        int pcQty = Integer.parseInt(pomotionReview.get(i).getAssPieceQty());
                                        int huomupc = Integer.parseInt(pomotionReview.get(i).getHigherUpc());
                                        int luomupc = Integer.parseInt(pomotionReview.get(i).getLowerUpc());
                                        int tot = (csQty * huomupc) + (pcQty * luomupc);

                                        model.setTotQty(String.valueOf(tot));
                                        model.setDisc_value("0.00");
                                        model.setDisc_amt("0.00");
                                        model.setPrm_Type(pomotionList.get(Pageno).getPrt_value());
                                        if (tot > 0) {
                                            AssgnQtyArray.add(model);
                                        }
                                    }
                                    AssignmentQtyTableAdapter.insertAllAssignmentItems(AssgnQtyArray);

                                    if (routeType.equals("OR"))
                                    {
                                        ArrayList<CollectionReqDetailsDataModel> model = new ArrayList<>();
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
                                        NewCollectionDetailTableAdapter.insertAllNewCollectionReqDetails(model);

                                    }
                                    else
                                    {
                                        int pKey = Integer.parseInt(SalesTransactionDeliveryDetailTableAdapter.getTransctionkey());
                                        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
                                        AssgnQtyArray.clear();
                                        AssgnQtyArray = AssignmentQtyTableAdapter.getPromotionItemsQty();
                                        for (int p = 0; p < AssgnQtyArray.size(); p++) {
                                            SalesDetailDataModel list = new SalesDetailDataModel();
                                            ArrayList<DeliveryDetailNewDataModel> list1 = DeliveryDetailTableAdapter.getAllDeliverDetailsFGDataItem(salID,AssgnQtyArray.get(p).getItm_ID());
                                           // for (int k = 0; k < list.size(); k++) {
                                                list.setLo_qty(list1.get(0).getFinal_qty());
                                                list.setLo_pc_qty(list1.get(0).getFinal_qty_Piece());
                                                list.setLiHuom(list1.get(0).getFinal_h_uom());
                                                list.setLiLUom(list1.get(0).getFinal_l_uom());


                                                    list.setCld_clr_id(String.valueOf(pKey));
                                            list.setCld_itm_id(AssgnQtyArray.get(p).getItm_ID());
                                            list.setSpec(RouteItemsTableAdapter.getSpec(AssgnQtyArray.get(p).getItm_ID()));
                                            //list.setCasePrice("0");
                                            list.setTransactionType("FG");
                                            //list.setPiecePrice("0");

                                            list.setLineTotal("0");
                                            list.setOdd_TotalQty(AssgnQtyArray.get(p).getTotQty());
                                            list.setVatPercent("0");
                                            //list.setDiscount(0.0);
                                            list.setElgretpieceQty("0");
                                            list.setElgretcaseQty("0");
                                            list.setRet_Invoice_No("0");
                                            list.setRsn_id("");
//                                    int upc = 1;//Integer.parseInt(RouteItemsTableAdapter.getPrdUpc(AssgnQtyArray.get(p).getItm_ID()));
//                                    int csQty = Integer.parseInt(AssgnQtyArray.get(p).getTotQty()) / upc;
//                                    int pcQty = Integer.parseInt(AssgnQtyArray.get(p).getTotQty()) % upc;
                                            list.setH_uom_qty(String.valueOf(AssgnQtyArray.get(p).getCsQty()));
                                            list.setCaseQty(String.valueOf(AssgnQtyArray.get(p).getCsQty()));
                                            list.setL_uom_qty(String.valueOf(AssgnQtyArray.get(p).getPcQty()));
                                            list.setPieceQty(String.valueOf(AssgnQtyArray.get(p).getPcQty()));
                                            list.setH_uom_upc(String.valueOf(AssgnQtyArray.get(p).getHuomupc()));
                                            list.setL_uom_upc(String.valueOf(AssgnQtyArray.get(p).getLuomupc()));
                                            list.setH_uom_id(String.valueOf(AssgnQtyArray.get(p).getHuomid()));
                                            list.setL_uom_id(String.valueOf(AssgnQtyArray.get(p).getLuomid()));
//                                             list.setLiHuom(String.valueOf(AssgnQtyArray.get(p).getHuomid()));
//                                            list.setLiLUom(String.valueOf(AssgnQtyArray.get(p).getLuomid()));
                                            //list.setCasePrice("0.00");
                                            //list.setPiecePrice("0.00");
                                            //list.setH_uom_price("0.00");
                                            //list.setL_uom_price("0.00");

                                            list.setCasePrice(RouteItemsSelUOMTableAdapter.getUomPrice(AssgnQtyArray.get(p).getItm_ID(), AssgnQtyArray.get(p).getHuomid()));
                                            list.setPiecePrice(RouteItemsSelUOMTableAdapter.getUomPrice(AssgnQtyArray.get(p).getItm_ID(), AssgnQtyArray.get(p).getLuomid()));


                                            list.setH_uom_price(RouteItemsSelUOMTableAdapter.getUomPrice(AssgnQtyArray.get(p).getItm_ID(), AssgnQtyArray.get(p).getHuomid()));
                                            list.setL_uom_price(RouteItemsSelUOMTableAdapter.getUomPrice(AssgnQtyArray.get(p).getItm_ID(), AssgnQtyArray.get(p).getLuomid()));

                                            list.setDisc_amt("0");
                                            list.setDisc_percentage("0");
                                            list.setWeighing_item(AssgnQtyArray.get(p).getWeighingItem());
                                            //list.setUpc(String.valueOf(upc));
                                            model.add(list);
                                        }
                                        SalesTransactionDeliveryDetailTableAdapter.insertAllSalesDetails(model);

                                    }


                                }
                            }
                            Pageno = Pageno + 1;
                            getPromotiondata(1);

                        } else {
                            //showAlertDialog("Alert", "insufficient Stock Qty", "OK", "", "alert");
                        }
                    } else {
                        //Toast.makeText(this, "Qty Assigned incorrectly", Toast.LENGTH_SHORT).show();
                        if (fgexempetion == true) {
                            //fgexempetion=false;
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.FG_exemption_allowed), getResources().getString(R.string.ok), "", "fgexemption");
                        } else {
                            if(routeType.equals("DL")){
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Qty_Assigned_incorrectly_Delivery), getResources().getString(R.string.ok), "", "alert");
                            } else
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Qty_Assigned_incorrectly), getResources().getString(R.string.ok), "", "alert");
                        }
                    }
                }
                else {
                    if (Validate()) {// || pomotionList.get(Pageno).getPrm_Eligibility().equals("V")) {
                        batchList2.clear();
                        batchList2 = FreeGoodTempPromoTableAdapter.getAllBatchDataNewPromo(tvPromotionId_no.getText().toString());
                        for (int k = 0; k < batchList2.size(); k++) {

                            int batch = FreeGoodTempBatchAdapter.IsBatchExists(batchList2.get(k).getItemId(), batchList2.get(k).getBatch_Code());
                            int IsBatchPrmId = FreeGoodTempBatchAdapter.IsBatchExistsPromoId(batchList2.get(k).getItemId(), batchList2.get(k).getBatch_Code(),tvPromotionId_no.getText().toString());
                            int promoBatchExist = 0;

                            if (batch == 0) {
                                // Insert batch allocation for this item
                                FreeGoodTempBatchAdapter.insertAllBatchData1(batchList2.get(k),tvPromotionId_no.getText().toString());
                            } else {
                                if((batch > 0) && (IsBatchPrmId >0)){
                                    promoBatchExist = FreeGoodTempBatchAdapter.deleteBatchRecord(batchList2.get(k).getItemId(),tvPromotionId_no.getText().toString(), batchList2.get(k).getBatch_Code());
                                    if(promoBatchExist > 0){
                                        FreeGoodTempBatchAdapter.insertAllBatchData1(batchList2.get(k),tvPromotionId_no.getText().toString());
                                    }
                                }else {
                                    int batchQty = Integer.parseInt(FreeGoodTempBatchAdapter.getLiQty(batchList2.get(k).getBatch_Code(), batchList2.get(k).getItemId(), batchList2.get(k).getDspSerialId()));
                                    int totalQty = batchQty + Integer.parseInt(batchList2.get(k).getLiQty());
                                    FreeGoodTempBatchAdapter.updateBatchQty(batchList2.get(k).getItemId(), String.valueOf(totalQty), batchList2.get(k).getBatch_Code(), batchList2.get(k).getDspSerialId());
                                }
                            }
                        }
                        if (ValidateStock()) {
                            if (priceFlag.equals("Price"))
                            //if (tvpriceassqty.getText().toString().equals(priceFlag))
                            //if(promotype.equals("PLI"))
                            {

                                if (pomotionList.get(Pageno).getPrm_isrestricted().equals("Y")) {
                                    CheckNetworkStatus status2 = new CheckNetworkStatus(getApplicationContext());
                                    if (status2.isConnected() != null) {
                                        String strdisc = "0.0";
                                        double disc = 0.0;
                                        try {

                                            for (int i = 0; i < pomotionReview.size(); i++) {
                                                disc = disc + Double.parseDouble(pomotionReview.get(i).getAssCaseQty()) - Double.parseDouble(pomotionReview.get(i).getAssPieceQty());
                                            }
                                            strdisc = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", disc);

                                            // allowedtot = Integer.parseInt(tvmaxAllowedtotalQtyinpcs.getText().toString());
                                        } catch (Exception ex) {

                                        }
                                        if (maxAllowedQtyFlag.equals("Invoice Amount")) {
                                            double disc1 = Double.parseDouble(tvMaxAllowedCsQty.getText().toString()) - Double.parseDouble(tvMaxAllowedPcQty.getText().toString());
                                            strdisc = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", disc1);

                                        }
                                        PromotionValueCheckingPHP(pomotionList.get(Pageno).getPrmId(), customer_id, strdisc);
                                        return;
                                    } else {

                                    }
                                } else {
                                    LineItemArray.clear();
                                    LineItemDiscTableAdapter.deleteData(pomotionList.get(Pageno).getPrmId());
                                    df.setRoundingMode(RoundingMode.UP);
                                    //if (maxallowedqty.getText().toString().equals("Invoice Amount")) {
                                    // if (maxallowedqty.getText().toString().equals(maxAllowedQtyFlag)) {
                                    if (maxAllowedQtyFlag.equals("Invoice Amount")) {

//                                        maxallowedqty.setText("");
                                        LineItemDiscDataModel model = new LineItemDiscDataModel();
                                        model.setPrm_ID(pomotionList.get(Pageno).getPrmId());
                                        model.setItm_ID("0");
                                        model.setDiscvalue(0.00);
                                        model.setCsQty("0");
                                        model.setPcQty("0");
                                        model.setTotQty("0");
                                        model.setPrm_Type(pomotionList.get(Pageno).getPrt_value());
                                        model.setOld_value(Double.parseDouble(tvMaxAllowedCsQty.getText().toString()));
                                        model.setNew_value(Double.parseDouble(tvMaxAllowedPcQty.getText().toString()));
                                        double disc = Double.parseDouble(tvMaxAllowedCsQty.getText().toString()) - Double.parseDouble(tvMaxAllowedPcQty.getText().toString());
                                        //String strdisc = df.format(disc);
                                        String strdisc = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", disc);

                                        double discnew = Double.parseDouble(strdisc);
                                        model.setDisc(discnew);
                                        LineItemArray.add(model);

                                        LineItemDiscTableAdapter.insertLineItemDisc(LineItemArray);
                                    } else {

                                        for (int i = 0; i < pomotionReview.size(); i++) {
                                            LineItemDiscDataModel model = new LineItemDiscDataModel();
                                            model.setPrm_ID(pomotionList.get(Pageno).getPrmId());

                                            model.setDiscvalue(0.00);


                                            model.setPrm_Type(pomotionList.get(Pageno).getPrt_value());
                                            model.setItm_ID(pomotionReview.get(i).getItemCode());
                                            model.setCsQty(pomotionReview.get(i).getSoldCsQty());
                                            //if(pomotionReview.get(i).getPcQty().equals(""))
                                            //{
                                            //    model.setPcQty("0");
                                            //}
                                            //model.setPcQty(pomotionReview.get(i).getPcQty());
                                            int upc = 1;//Integer.parseInt(RouteItemsTableAdapter.getPrdUpc(pomotionReview.get(i).getItemCode()));
                                            //int tot=(upc* Integer.parseInt(pomotionReview.get(i).getSoldCsQty()))+Integer.parseInt(pomotionReview.get(i).getPcQty());
                                            model.setTotQty(String.valueOf(pomotionReview.get(i).getSoldtotQty()));
                                            model.setOld_value(Double.parseDouble(pomotionReview.get(i).getAssCaseQty()));
                                            model.setNew_value(Double.parseDouble(pomotionReview.get(i).getAssPieceQty()));
                                            double disc = Double.parseDouble(pomotionReview.get(i).getAssCaseQty()) - Double.parseDouble(pomotionReview.get(i).getAssPieceQty());
                                            //String strdisc = df.format(disc);
                                            String strdisc = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", disc);

                                            double discnew = Double.parseDouble(strdisc);
                                            model.setDisc(discnew);
                                            LineItemArray.add(model);
                                        }
                                        LineItemDiscTableAdapter.insertLineItemDisc(LineItemArray);
                                    }
                                }

                            } else {
                                if (pomotionList.get(Pageno).getPrm_isrestricted().equals("Y")) {
                                    CheckNetworkStatus status2 = new CheckNetworkStatus(getApplicationContext());
                                    if (status2.isConnected() != null) {

                                        int allowedtot = 0;
                                        int totq = 0;
                                        try {

                                            for (int i = 0; i < pomotionReview.size(); i++) {
                                                int csQty = Integer.parseInt(pomotionReview.get(i).getAssCaseQty());
                                                int pcQty = Integer.parseInt(pomotionReview.get(i).getAssPieceQty());
                                                int huomupc = Integer.parseInt(pomotionReview.get(i).getHigherUpc());
                                                int luomupc = Integer.parseInt(pomotionReview.get(i).getLowerUpc());
                                                totq = totq + (csQty * huomupc + pcQty * luomupc);
                                                //value = value + Double.parseDouble(pomotionReview.get(i).getAssCaseQty()) * Double.parseDouble(pomotionReview.get(i).getCaseprice()) + Double.parseDouble(pomotionReview.get(i).getAssPieceQty()) * Double.parseDouble(pomotionReview.get(i).getPieceprice());

                                            }


                                            allowedtot = totq;
                                            // allowedtot = Integer.parseInt(tvmaxAllowedtotalQtyinpcs.getText().toString());
                                        } catch (Exception ex) {

                                        }
                                        PromotionValueCheckingPHP(pomotionList.get(Pageno).getPrmId(), customer_id, String.valueOf(allowedtot));
                                        return;//this line
                                    } else {

                                    }
                                } else {
                                    QualificationQtyTableAdapter.deleteData(pomotionList.get(Pageno).getPrmId());
                                    QualificationQtyTableAdapter.insertAllQualificationItems(QualQtyArray);
                                    AssgnQtyArray.clear();
                                    AssignmentQtyTableAdapter.deleteData(pomotionList.get(Pageno).getPrmId());
                                    for (int i = 0; i < pomotionReview.size(); i++) {
                                        AssignmentQtyDataModel model = new AssignmentQtyDataModel();
                                        model.setPrm_ID(pomotionList.get(Pageno).getPrmId());
                                        model.setAssign_ID(pomotionList.get(Pageno).getPromoAssignID());
                                        model.setItm_ID(pomotionReview.get(i).getItemCode());
                                        model.setCsQty(pomotionReview.get(i).getAssCaseQty());
                                        model.setPcQty(pomotionReview.get(i).getAssPieceQty());

                                        model.setHuomid(pomotionReview.get(i).getSelectedHigherUom());
                                        model.setLuomid(pomotionReview.get(i).getSelectedLowerUom());
                                        model.setHuomupc(pomotionReview.get(i).getHigherUpc());
                                        model.setLuomupc(pomotionReview.get(i).getLowerUpc());

                                        //int upc =1;// Integer.parseInt(RouteItemsTableAdapter.getPrdUpc(pomotionReview.get(i).getItemCode()));
                                        int csQty = Integer.parseInt(pomotionReview.get(i).getAssCaseQty());
                                        int pcQty = Integer.parseInt(pomotionReview.get(i).getAssPieceQty());
                                        int huomupc = Integer.parseInt(pomotionReview.get(i).getHigherUpc());
                                        int luomupc = Integer.parseInt(pomotionReview.get(i).getLowerUpc());
                                        int tot = (csQty * huomupc) + (pcQty * luomupc);
                                        model.setTotQty(String.valueOf(tot));
                                        model.setDisc_value("0.00");
                                        model.setDisc_amt("0.00");
                                        model.setPrm_Type(pomotionList.get(Pageno).getPrt_value());
                                        if (tot > 0) {
                                            AssgnQtyArray.add(model);
                                        }

                                    }
                                    AssignmentQtyTableAdapter.insertAllAssignmentItems(AssgnQtyArray);
                                }
                            }
                            //AssignmentQtyTableAdapter.insertAllAssignmentItems(AssgnQtyArray);
                            if (routeType.equals("OR")) {
                                //registerReceiver(broadcast_reciever, new IntentFilter("order"));
                                //Intent intent = new Intent(PromotionReviewActivity.this, OrderRequestConfirmationActivity.class);
                                Intent intent = new Intent(PromotionReviewActivity.this, CollectionSummaryActivity.class);

                                intent.putExtra("customer_id", customer_id);
                                intent.putExtra("pKey", pKey);
                                intent.putExtra("isPage", isPage);
                                intent.putExtra("Type", Type);
                                intent.putExtra("header_id", header_id);
                                intent.putExtra("payment_type", payment_type);
                                intent.putExtra("transaction_id", transaction_id);
                                intent.putExtra("collectionNumber", "");
                                intent.putExtra("expecteddate", "");

                                if (isPage.equals("edit")) {
                                    intent.putExtra("remarks", comments);
                                }
                                intent.putExtra("List", "0");
                                if (isPage.equals("recent")) {
                                    intent.putExtra("ordNumber",ordNumber);
                                } else {
                                    intent.putExtra("orderNumber",orderNumber);
                                }
//                            startActivityForResult(intent,1);

                                startActivity(intent);
                                finish();
//                            ConfirmDialogFragment confirmDialog = new ConfirmDialogFragment();
//                            Bundle bundle = new Bundle();
//                            bundle.putString("isPage", isPage);
//                            bundle.putString("pKey", pKey);
//                            if (isPage.equals("edit")) {
//                                //Log.d("rem", comments);
//                                bundle.putString("remarks", comments);
//                            }
//                            bundle.putString("List", "0");
//                            confirmDialog.setArguments(bundle);
//                            confirmDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
                            } else {

                                int pKey = Integer.parseInt(SalesTransactionDetailTableAdapter.getTransctionkey());
                                ArrayList<SalesDetailDataModel> model = new ArrayList<>();
                                AssgnQtyArray.clear();
                                AssgnQtyArray = AssignmentQtyTableAdapter.getPromotionItemsQty();
                                for (int p = 0; p < AssgnQtyArray.size(); p++) {
                                    SalesDetailDataModel list = new SalesDetailDataModel();
                                    list.setCld_clr_id(String.valueOf(pKey));
                                    list.setCld_itm_id(AssgnQtyArray.get(p).getItm_ID());
                                    list.setSpec(RouteItemsTableAdapter.getSpec(AssgnQtyArray.get(p).getItm_ID()));
                                    //list.setCasePrice("0");
                                    list.setTransactionType("FG");
                                    //list.setPiecePrice("0");

                                    list.setLineTotal("0");
                                    list.setOdd_TotalQty(AssgnQtyArray.get(p).getTotQty());
                                    list.setVatPercent("0");
                                    //list.setDiscount(0.0);
                                    list.setElgretpieceQty("0");
                                    list.setElgretcaseQty("0");
                                    list.setRet_Invoice_No("0");
                                    list.setRsn_id("");
//                                    int upc = 1;//Integer.parseInt(RouteItemsTableAdapter.getPrdUpc(AssgnQtyArray.get(p).getItm_ID()));
//                                    int csQty = Integer.parseInt(AssgnQtyArray.get(p).getTotQty()) / upc;
//                                    int pcQty = Integer.parseInt(AssgnQtyArray.get(p).getTotQty()) % upc;
                                    list.setH_uom_qty(String.valueOf(AssgnQtyArray.get(p).getCsQty()));
                                    list.setL_uom_qty(String.valueOf(AssgnQtyArray.get(p).getPcQty()));
                                    list.setH_uom_upc(String.valueOf(AssgnQtyArray.get(p).getHuomupc()));
                                    list.setL_uom_upc(String.valueOf(AssgnQtyArray.get(p).getLuomupc()));
                                    list.setH_uom_id(String.valueOf(AssgnQtyArray.get(p).getHuomid()));
                                    list.setL_uom_id(String.valueOf(AssgnQtyArray.get(p).getLuomid()));
                                    //list.setCasePrice("0.00");
                                    //list.setPiecePrice("0.00");
                                    //list.setH_uom_price("0.00");
                                    //list.setL_uom_price("0.00");

                                    list.setCasePrice(RouteItemsSelUOMTableAdapter.getUomPrice(AssgnQtyArray.get(p).getItm_ID(), AssgnQtyArray.get(p).getHuomid()));
                                    list.setPiecePrice(RouteItemsSelUOMTableAdapter.getUomPrice(AssgnQtyArray.get(p).getItm_ID(), AssgnQtyArray.get(p).getLuomid()));


                                    list.setH_uom_price(RouteItemsSelUOMTableAdapter.getUomPrice(AssgnQtyArray.get(p).getItm_ID(), AssgnQtyArray.get(p).getHuomid()));
                                    list.setL_uom_price(RouteItemsSelUOMTableAdapter.getUomPrice(AssgnQtyArray.get(p).getItm_ID(), AssgnQtyArray.get(p).getLuomid()));

                                    //list.setUpc(String.valueOf(upc));
                                    model.add(list);
                                }
                                SalesTransactionDeliveryDetailTableAdapter.insertAllSalesDetails(model);

                                RecalculateSalesDetails();
                                RecalculateSalesDetailsForPromInvoice();
                                if (isPage.equals("orderDelivery")) {
                                    Intent intent = new Intent(PromotionReviewActivity.this, InvoiceSummaryActivity.class);
                                    intent.putExtra("customer_id", customer_id);
                                    intent.putExtra("transaction_id", transaction_id);
                                    intent.putExtra("payment_type", payment_type);
                                    intent.putExtra("isPage", isPage);
                                    intent.putExtra("salID", salID);
                                    intent.putExtra("headIdRecent", headIdRecent);
                                    intent.putExtra("order_Number", order_Number);
                                    startActivity(intent);
                                    finish();
                                } else {
                                    Assign_list_temp.clear();
                                    Assign_list_temp = AssignmentQtyTableAdapter.getPromotionItemsQtyByPrmid();
                                    for (int k = 0; k < Assign_list_temp.size(); k++) {
                                        int totalQtyInPieces = Integer.parseInt(Assign_list_temp.get(k).getTotQty());
                                        String loweruomid = RouteItemsSelUOMTableAdapter.getMinUpcIdNew(Assign_list_temp.get(k).getItm_ID());
                                        AssignmentQtyTableAdapter.updateqty(Assign_list_temp.get(k).getItm_ID(), Assign_list_temp.get(k).getPrm_ID(), totalQtyInPieces, loweruomid);
                                    }
                                    Assign_list_temp.clear();
                                    Assign_list_temp = AssignmentQtyTableAdapter.getPromotionItemsQtyNew();
                                    for (int j = 0; j < Assign_list_temp.size(); j++) {

                                        //ArrayList<SalesDetailDataModel> datatemp=SalesTransactionDetailTableAdapter.getfgqtybyitemid(Assign_list_temp.get(i).getItm_ID());
                                        //for (int a = 0; a < datatemp.size(); a++) {
                                        int prmqty = Integer.parseInt(Assign_list_temp.get(j).getTotQty());
                                        String loweruomid = RouteItemsSelUOMTableAdapter.getMinUpcIdNew(Assign_list_temp.get(j).getItm_ID());
                                        SalesTransactionDetailTableAdapter.updateQtyWithprmdatanew(Assign_list_temp.get(j).getItm_ID(), "FG", prmqty, loweruomid);
                                    }
                                    Intent intent = new Intent(PromotionReviewActivity.this, DeliveryPromotionActivity.class);
                                    intent.putExtra("customer_id", customer_id);
                                    intent.putExtra("trans_id", transaction_id);
                                    intent.putExtra("transaction_id", transaction_id);
                                    intent.putExtra("payment_type", payment_type);
                                    intent.putExtra("isPage", isPage);
                                    intent.putExtra("dsp_id", salID);
                                    intent.putExtra("headIdRecent", headIdRecent);
                                    intent.putExtra("order_Number", order_Number);


                                    intent.putExtra("headIdRecent", headIdRecent);
                                    intent.putExtra("order_Number", order_Number);
                                    intent.putExtra("customer_id", customer_id);
                                    intent.putExtra("header_id", header_id);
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
                                    intent.putExtra("dsp_ord_id", dspOrderId);

                                    startActivity(intent);
                                    Toast.makeText(this, getResources().getString(R.string.Sales_Request_added_successfully), Toast.LENGTH_SHORT).show();
                                    finish();
                                }


                            }
                        } else {
                            // showAlertDialog("Alert", "insufficient Stock Qty", "OK", "", "alert");
                        }
                    }
                    else {
                        //Toast.makeText(this, "Qty Assigned incorrectly", Toast.LENGTH_SHORT).show();
                        if (fgexempetion == true) {
                            //fgexempetion=false;
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.FG_exemption_allowed), getResources().getString(R.string.ok), "", "fgexemption");
                        } else {
                            if(routeType.equals("DL")) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Qty_Assigned_incorrectly_Delivery), getResources().getString(R.string.ok), "", "alert");
                            }
                           else
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Qty_Assigned_incorrectly), getResources().getString(R.string.ok), "", "alert");
                        }
                    }
                }
            }
        }
//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
//        }
    }

    private void listeners() {
//        try
        {
            rlBack.setOnClickListener(view -> {
                //Toast.makeText(this, String.valueOf(Pageno), Toast.LENGTH_SHORT).show();
                if (Pageno == 0 || Pageno == FirstSuccesspageno) {
//                Intent intent = new Intent(PromotionReviewActivity.this, PromotionListActivity.class);
//                intent.putExtra("customer_id", customer_id);
//                if(routeType.equals("OR")) {
//                    intent.putExtra("header_id", header_id);
//                }
//                else
//                {
//                    intent.putExtra("header_id", transaction_id);
//                }
//                intent.putExtra("transaction_id", transaction_id);
//                intent.putExtra("isPage", isPage);
//                intent.putExtra("comments", comments);
//                intent.putExtra("routeType", routeType);
//                intent.putExtra("is_order_promo", is_order_promo);
//                intent.putExtra("payment_type", payment_type);
//                intent.putExtra("Type", Type);
//                startActivity(intent);
////                finish();
//                    if (routeType.equals("OR")) {
//                        Intent intent = new Intent(PromotionReviewActivity.this, CollectionDetailActivity.class);
//                        intent.putExtra("customer_id", customer_id);
//                        intent.putExtra("transaction_id", transaction_id);
//
//                        isPage = "newedit";
//                        intent.putExtra("isPage", isPage);
//                        intent.putExtra("remarks", comments);
//                        intent.putExtra("payment_type", payment_type);
//                        intent.putExtra("pKey", pKey);
//                        startActivity(intent);
//                        finish();
//                    } else {
//                        if (isPage.equals("orderDelivery")) {
//                            SalesTransactionDetailTableAdapter.deletetrxndetail();
//                            TemporarySalesRequestTableAdapter.deleteFGSalesRequestTable();
                            Intent intent = new Intent(PromotionReviewActivity.this, DeliveryDetailActivity.class);
                            intent.putExtra("customer_id", customer_id);
                            //intent.putExtra("transaction_id", header_id);
                            intent.putExtra("transaction_id", transaction_id);
                            intent.putExtra("payment_type", payment_type);
                            intent.putExtra("salID", salID);
                            intent.putExtra("order_Number", order_Number);
                            //intent.putExtra("transaction_id", transaction_id);
                            //isPage = "newedit";
                            intent.putExtra("isPage", isPage);
                            //intent.putExtra("remarks", comments);


                            startActivity(intent);
                            finish();
//                        } else {
//
//
//                            if (!SalesTransactionDetailTableAdapter.getitemexist("FG")) {
//                                SalesBatchTableAdapter.resetFGdata("S", "FG");
//                            }
//
//
//                            Intent intent = new Intent(PromotionReviewActivity.this, SalesActivity.class);
//                            intent.putExtra("customer_id", customer_id);
//                            //intent.putExtra("transaction_id", header_id);
//                            intent.putExtra("transaction_id", transaction_id);
//                            intent.putExtra("payment_type", payment_type);
//                            //intent.putExtra("transaction_id", transaction_id);
//                            //isPage = "newedit";
//                            intent.putExtra("isPage", isPage);
//                            //intent.putExtra("remarks", comments);
//
//
//                            startActivity(intent);
//                            finish();
//                        }
//                    }


                } else {
                    Pageno = Pageno - 1;
                    getPromotiondata(0);
                }
            });
            cvContinue.setOnClickListener(view -> {
                double N = 0.00;
                FGValueFlag = "0";
                FGValuePromotion = "0";
                if (LoginSharedPref.getRouteType().equals("DL")){
                //String totSelected =TemporarySalesRequestTableAdapter.DelFgQty();
                double balance = Double.parseDouble(TotPdRecalculate)-Double.parseDouble(Selected);
                DeliveryStatusTableAdapter.updateFgQty(salID,String.valueOf(balance));}
                if (Pageno == -1) {
                    proceeddata();
                }
                else {
                    if (!getCalculatedBatchNew().equals("Y") &&( !routeType.equals("OR"))&&( !routeType.equals("LDL"))){//||!routeType.equals("DL"))){//Arya
                        BatchErrorSalesFragment undoDialogFragment = new BatchErrorSalesFragment();
                        Bundle bundle = new Bundle();
                        bundle.putString("isPage", "promo");
                        bundle.putString("itemId", getCalculatedBatchNew());
                        bundle.putString("isIssue", "finalQtyIssue");
                        undoDialogFragment.setArguments(bundle);
                        undoDialogFragment.show(getSupportFragmentManager(), "undo");
                    } else {
                        if (pomotionList.get(Pageno).getPrm_isrestricted().equals("N")) {
                            cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
                            try {
                                FGValueTempTableAdapter.deleteData(pomotionList.get(Pageno).getPrmId());
                                if (pomotionList.get(Pageno).getPrm_Eligibility().equals("V")) {
                                    FGValuePromotion = "1";
                                    double d = Double.parseDouble(tvvaluepromotionbalance_value_only.getText().toString());
                                    double balvalue = Double.parseDouble(tv_promo_amount_value_only.getText().toString()) - d;
                                    N = Double.parseDouble(tv_promo_bal_new.getText().toString());


                                    FGValueDataModel model = new FGValueDataModel();
                                    model.setPrm_ID(pomotionList.get(Pageno).getPrmId());
                                    model.setCus_ID(customer_id);
                                    model.setSal_ID("0");
                                    model.setTotal_value(tv_promo_amount_value_only.getText().toString());
                                    model.setRemaining_value(tv_promo_bal_new.getText().toString());
                                    FGValueArray.add(model);
                                    FGValueTempTableAdapter.insertLineItemDisc(FGValueArray);
                                }
                            } catch (Exception ex) {

                            }
                            if (N >= 0.00) {
                                //Toast.makeText(this, String.valueOf(Pageno), Toast.LENGTH_SHORT).show();
                                int pcQty = 0;
                                int chk = 0;
                                int fgvaluechk = 0;
                                for (int i = 0; i < pomotionReview.size(); i++) {

                                    try {


                                        float fgvalue = Float.parseFloat(pomotionReview.get(i).getPieceprice());
                                        if (N >= fgvalue && pomotionList.get(Pageno).getPrm_Eligibility().equals("V")) {
                                            fgvaluechk = 1;
                                            FGValueFlag = "1";
                                            break;
                                        }
                                    } catch (Exception ex) {
                                        fgvaluechk = 0;
                                    }
                                }
                                if (fgvaluechk == 0 || cusData.getFg_exemption().equals("Y")) {
                                    for (int i = 0; i < pomotionReview.size(); i++) {
                                        float value = Float.parseFloat(pomotionReview.get(i).getAssPieceQty());

                                        if (value < 0) {
                                            chk = 1;
                                            break;
                                        }
                                    }
                                    if (chk == 0 || cusData.getFg_exemption().equals("Y")) {
                                        proceeddata();
//                                        batchList2.clear();
//                                        batchList2 = FreeGoodTempPromoTableAdapter.getAllBatchDataNew();
//                                        for (int k = 0; k < batchList2.size(); k++) {
//
//                                            int batch = FreeGoodTempBatchAdapter.IsBatchExists(batchList2.get(k).getItemId(), batchList2.get(k).getBatch_Code());
//                                            if (batch == 0) {
//                                                // Insert batch allocation for this item
//                                                FreeGoodTempBatchAdapter.insertAllBatchData(batchList2.get(k));
//                                            } else {
//                                                int batchQty = Integer.parseInt(FreeGoodTempBatchAdapter.getLiQty(batchList2.get(k).getBatch_Code(), batchList2.get(k).getItemId(), batchList2.get(k).getDspSerialId()));
//                                                int totalQty = batchQty + Integer.parseInt(batchList2.get(k).getLiQty());
//                                                FreeGoodTempBatchAdapter.updateBatchQty(batchList2.get(k).getItemId(), String.valueOf(totalQty), batchList2.get(k).getBatch_Code(), batchList2.get(k).getDspSerialId());
//                                            }
//                                        }
                                    } else {
                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.you_cannot_proceed_further_please_check_with_suoervisor),
                                                getResources().getString(R.string.ok), "", "");
                                    }
                                } else {
                                    if(routeType.equals("DL")) {
                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Qty_Assigned_incorrectly_Delivery), getResources().getString(R.string.ok), "", "alert");
                                    }
                                    else
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Qty_Assigned_incorrectly), getResources().getString(R.string.ok), "", "alert");
                                }
                            } else {
                                if(routeType.equals("DL")) {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Qty_Assigned_incorrectly_Delivery), getResources().getString(R.string.ok), "", "alert");
                                }
                                else
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Qty_Assigned_incorrectly), getResources().getString(R.string.ok), "", "alert");

                            }
                        } else {
                            CheckNetworkStatus status = new CheckNetworkStatus(this);
                            if (status.isConnected() != null) {
                                cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
                                try {
                                    FGValueTempTableAdapter.deleteData(pomotionList.get(Pageno).getPrmId());
                                    if (pomotionList.get(Pageno).getPrm_Eligibility().equals("V")) {
                                        FGValuePromotion = "1";
                                        double d = Double.parseDouble(tvvaluepromotionbalance_value_only.getText().toString());
                                        double balvalue = Double.parseDouble(tv_promo_amount_value_only.getText().toString()) - d;
                                        N = Double.parseDouble(tv_promo_bal_new.getText().toString());


                                        FGValueDataModel model = new FGValueDataModel();
                                        model.setPrm_ID(pomotionList.get(Pageno).getPrmId());
                                        model.setCus_ID(customer_id);
                                        model.setSal_ID("0");
                                        model.setTotal_value(tv_promo_amount_value_only.getText().toString());
                                        model.setRemaining_value(tv_promo_bal_new.getText().toString());
                                        FGValueArray.add(model);
                                        FGValueTempTableAdapter.insertLineItemDisc(FGValueArray);
                                    }
                                } catch (Exception ex) {

                                }
                                if (N >= 0.00) {
                                    //Toast.makeText(this, String.valueOf(Pageno), Toast.LENGTH_SHORT).show();
                                    int pcQty = 0;
                                    int chk = 0;
                                    int fgvaluechk = 0;
                                    for (int i = 0; i < pomotionReview.size(); i++) {

                                        try {


                                            float fgvalue = Float.parseFloat(pomotionReview.get(i).getPieceprice());
                                            if (N >= fgvalue && pomotionList.get(Pageno).getPrm_Eligibility().equals("V")) {
                                                fgvaluechk = 1;
                                                FGValueFlag = "1";
                                                break;
                                            }
                                        } catch (Exception ex) {
                                            fgvaluechk = 0;
                                        }
                                    }
                                    if (fgvaluechk == 0 || cusData.getFg_exemption().equals("Y")) {
                                        for (int i = 0; i < pomotionReview.size(); i++) {
                                            float value = Float.parseFloat(pomotionReview.get(i).getAssPieceQty());

                                            if (value < 0) {
                                                chk = 1;
                                                break;
                                            }
                                        }
                                        if (chk == 0 || cusData.getFg_exemption().equals("Y")) {
                                            proceeddata();
//                                            batchList2.clear();
//                                            batchList2 = FreeGoodTempPromoTableAdapter.getAllBatchDataNew();
//                                            for (int k = 0; k < batchList2.size(); k++) {
//
//                                                int batch = FreeGoodTempBatchAdapter.IsBatchExists(batchList2.get(k).getItemId(), batchList2.get(k).getBatch_Code());
//                                                if (batch == 0) {
//                                                    // Insert batch allocation for this item
//                                                    FreeGoodTempBatchAdapter.insertAllBatchData(batchList2.get(k));
//                                                } else {
//                                                    int batchQty = Integer.parseInt(FreeGoodTempBatchAdapter.getLiQty(batchList2.get(k).getBatch_Code(), batchList2.get(k).getItemId(), batchList2.get(k).getDspSerialId()));
//                                                    int totalQty = batchQty + Integer.parseInt(batchList2.get(k).getLiQty());
//                                                    FreeGoodTempBatchAdapter.updateBatchQty(batchList2.get(k).getItemId(), String.valueOf(totalQty), batchList2.get(k).getBatch_Code(), batchList2.get(k).getDspSerialId());
//                                                }
//                                            }
                                        } else {
                                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.you_cannot_proceed_further_please_check_with_suoervisor),
                                                    getResources().getString(R.string.ok), "", "");
                                        }
                                    } else {
                                        if(routeType.equals("DL")) {
                                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Qty_Assigned_incorrectly_Delivery), getResources().getString(R.string.ok), "", "alert");
                                        }
                                        else
                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Qty_Assigned_incorrectly), getResources().getString(R.string.ok), "", "alert");
                                    }
                                } else {
                                    if(routeType.equals("DL")) {
                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Qty_Assigned_incorrectly_Delivery), getResources().getString(R.string.ok), "", "alert");
                                    }
                                    else
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Qty_Assigned_incorrectly), getResources().getString(R.string.ok), "", "alert");

                                }
                            } else {
                                //showAlertDialog(getResources().getString(R.string.alert),getResources().getString(R.string.For_Restricted_Promotion_Internet_should_be_there), getResources().getString(R.string.ok), "", "Restricted_Internet");
                                RestrictedPromotionInternetCheckFragment creditDialog = new RestrictedPromotionInternetCheckFragment();
                                Bundle bundle = new Bundle();
                                bundle.putString("customer_id", customer_id);
                                bundle.putString("prm_id", pomotionList.get(Pageno).getPrmId());
                                bundle.putString("Pageno", String.valueOf(Pageno));

                                creditDialog.setArguments(bundle);
                                creditDialog.show(getSupportFragmentManager(), "CreditLimitAmt");
                                return;
                            }
                        }
                    }
                }


            });
            promoheading.setOnClickListener(view -> {
                //Toast.makeText(this, String.valueOf(Pageno), Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(PromotionReviewActivity.this, PromotionDetailsActivity.class);
//            String s1= tvPromotionId_no.getText().toString();
//            String s2=tvPromotionId.getText().toString();
//            String s3=tvPromotionstartdate.getText().toString();
//            String s4=tvPromotionenddate.getText().toString();
//            String s5= tvPromotiondesc.getText().toString();
//            String s6=tvPromotiionarbdesc.getText().toString();
//            String s7= tvPromotionprtid.getText().toString();

                intent.putExtra("prm_id", tvPromotionId_no.getText().toString());
                intent.putExtra("prm_number", tvPromotionId.getText().toString());
                intent.putExtra("prm_start_date", tvPromotionstartdate.getText().toString());
                intent.putExtra("prm_end_date", tvPromotionenddate.getText().toString());
                intent.putExtra("prm_desc", tvPromotiondesc.getText().toString());
                intent.putExtra("prm_arabic_name", tvPromotiionarbdesc.getText().toString());
                intent.putExtra("prm_prt_id", tvPromotionprtid.getText().toString());
                startActivity(intent);


            });
        }
//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
//        }
    }


    private boolean FGValue() {

        for (int i = 0; i < pomotionReview.size(); i++) {

            float value = Float.parseFloat(pomotionReview.get(i).getPieceprice());

        }
        if(cusData.getFg_exemption().equals("Y"))
        {
            return true;
        }
        else
        {
            return  false;
        }


    }
    private boolean FGExemption() {
        CustomerDataModel cusData;
        cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
        if(cusData.getFg_exemption().equals("Y"))
        {
            return true;
        }
        else
        {
            return  false;
        }


    }
    private boolean Validate()
    {
        int tot=0;
        int upc=0;



        cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
        if(priceFlag.equals("Price"))
        //if(tvpriceassqty.getText().toString().equals(priceFlag))
        //if(promotype.equals("PLI"))
        {
            return true;
        }

        if(FGValuePromotion.equals("0")) {

            for (int i = 0; i < pomotionReview.size(); i++) {

                //upc = Integer.parseInt(RouteItemsTableAdapter.getPrdUpc(pomotionReview.get(i).getItemCode()));
                int csQty = Integer.parseInt(pomotionReview.get(i).getAssCaseQty());
                int pcQty = Integer.parseInt(pomotionReview.get(i).getAssPieceQty());
                int huomupc = Integer.parseInt(pomotionReview.get(i).getHigherUpc());
                int luomupc = Integer.parseInt(pomotionReview.get(i).getLowerUpc());
                tot = tot + (csQty * huomupc) + (pcQty * luomupc);
            }
            int allowedtot = 0;
            try {


                allowedtot = Integer.parseInt(tvmaxAllowedtotalQtyinpcs.getText().toString());
            } catch (Exception ex) {

            }

            if (tot == allowedtot) {
                return true;
            }
            if ((cusData.getFg_exemption().equals("Y")  && tot<allowedtot) && fgexempetion == false) {
                fgexempetion = true;
                //showAlertDialog(getResources().getString(R.string.alert),getResources().getString(R.string.FG_exemption_allowed), getResources().getString(R.string.ok), "", "fgexemption");

                return false;
            } else {
                if (fgexempetion == true) {
                    return true;
                } else {
                    return false;
                }
            }
        }
        else
        {

            if ((cusData.getFg_exemption().equals("Y") && FGValueFlag.equals("1")) && fgexempetion == false) {
                fgexempetion = true;
                //showAlertDialog(getResources().getString(R.string.alert),getResources().getString(R.string.FG_exemption_allowed), getResources().getString(R.string.ok), "", "fgexemption");

                return false;
            } else {
                if (fgexempetion == true) {
                    return true;
                } else {
                    //return false;
                    return true;
                }
            }
        }
    }

    private boolean ValidateStock()
    {

        //cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
        if(routeType.equals("SL")) {
            if(priceFlag.equals("Price"))
            //if(tvpriceassqty.getText().toString().equals(priceFlag))
            {
                return true;
            }
            int upc = 0;

            int StockExceed = 0;

            for (int i = 0; i < pomotionReview.size(); i++) {

                upc = Integer.parseInt(RouteItemsTableAdapter.getPrdUpc(pomotionReview.get(i).getItemCode()));
                int csQty = Integer.parseInt(pomotionReview.get(i).getAssCaseQty());
                int pcQty = Integer.parseInt(pomotionReview.get(i).getAssPieceQty());
                int csupc = Integer.parseInt(pomotionReview.get(i).getHigherUpc());
                int pcupc = Integer.parseInt(pomotionReview.get(i).getLowerUpc());

                int itemTot = (csQty * csupc) + (pcQty*pcupc);

                //int stockqty = Integer.parseInt(StockTableAdapter.getFinalQty(pomotionReview.get(i).getItemCode()));
                int stockqty=Integer.parseInt(pomotionReview.get(i).getVan_stk_total());
                int saleqty =0;// Integer.parseInt(SalesTransactionDetailTableAdapter.GetFinalQty(pomotionReview.get(i).getItemCode(), "SL,FC"));
                if (stockqty < (itemTot + saleqty)) {

                    StockExceed = 1;
                    int totalavailstock = stockqty - saleqty ;
                    //int StockcaseQty = (stockqty - saleqty) / upc;
                    //int StockpieceQty = (stockqty - saleqty) % upc;
                    String itemdescr = RouteItemsTableAdapter.getSingleItemName(pomotionReview.get(i).getItemCode());
                    //showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Stock_Qty_for) + itemdescr + getResources().getString(R.string.is_case) +
                    //        String.valueOf(StockcaseQty) + getResources().getString(R.string.Piece) + String.valueOf(StockpieceQty) + "", getResources().getString(R.string.ok), "", "alert");
                    showAlertDialog(getResources().getString(R.string.alert),
                            getResources().getString(R.string.Stock_Qty_for) +" "+ itemdescr + " is "+String.valueOf(totalavailstock) + " pcs", getResources().getString(R.string.ok), "", "alert");

                    break;
                }

            }
            if (StockExceed == 0) {
                return true;
            }

            return false;
        }
        else
        {
            return true;
        }

    }

    @Override
    public void PlusPressed(int pos) {
        try
        {

            int totq = 0;
            double value = 0.00;
            for (int i = 0; i < pomotionReview.size(); i++) {
                int csQty = Integer.parseInt(pomotionReview.get(i).getAssCaseQty());
                int pcQty = Integer.parseInt(pomotionReview.get(i).getAssPieceQty());
                int huomupc = Integer.parseInt(pomotionReview.get(i).getHigherUpc());
                int luomupc = Integer.parseInt(pomotionReview.get(i).getLowerUpc());
                totq = totq + (csQty * huomupc + pcQty * luomupc);
                value = value + Double.parseDouble(pomotionReview.get(i).getAssCaseQty()) * Double.parseDouble(pomotionReview.get(i).getCaseprice()) + Double.parseDouble(pomotionReview.get(i).getAssPieceQty()) * Double.parseDouble(pomotionReview.get(i).getPieceprice());

            }
            try {


                int bal = Integer.parseInt(tvmaxAllowedtotalQtyinpcs.getText().toString()) - totq;
                tvMaxAllowQty.setText(String.valueOf(bal));

                tvmaxAllowedtotalQtyinpcsnew.setText(getResources().getString(R.string.Bal) + ": " + bal + "  (" + totq + "/" + String.valueOf(tvmaxAllowedtotalQtyinpcs.getText().toString()) + " " + RouteItemsSelUOMTableAdapter.getMinUomcode(pomotionReview.get(pos).getItemCode()) + " " + getResources().getString(R.string.selected_new) + ")");
                Selected = String.valueOf(totq);
            } catch (Exception ex) {

            }
            try {
                tvvaluepromotionbalance_value_only.setText("" + value + "");
                double balvalue = Double.parseDouble(tv_promo_amount_value_only.getText().toString()) - value;
                tvvaluepromotionbalance.setText(getResources().getString(R.string.Bal) + " : " + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", balvalue));
                tv_promo_bal_new.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", balvalue));

            } catch (Exception ex) {

            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line15 " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    public void RecalculateSalesOrder()
    {
        try
        {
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
            String location = "At: " + element.getFileName() + " (Line16 " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    public void RecalculateSalesDetails()
    {
        try
        {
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
            String location = "At: " + element.getFileName() + " (Line17 " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    public void RecalculateSalesOrderForPromInvoice()
    {
        try
        {
            item_list.clear();
            item_list = SalesOrderDetailTableAdapter.getSalesOrderDetails(String.valueOf(header_id));
            Double vat = 0.0;
            Double subtotal = 0.0;

            Double total = 0.0;
            df.setRoundingMode(RoundingMode.UP);
            Double Tot = 0.0;
            Double TotAll = 0.0;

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
                TotAll = TotAll + Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(Salesitem_list.get(i).getLineTotal()) -
                        Double.parseDouble(Salesitem_list.get(i).getDiscount())));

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
                String prmid = LineItemDiscTableAdapter.GetPromotionIDNew("0");
                Double dis = LineItemDiscTableAdapter.GetLineItemDisc(item_list.get(i).getCld_itm_id());
                //strsubtotal = df.format(Double.parseDouble(item_list.get(i).getLineTotal()) -
                //        item_list.get(i).getDiscount());
                strsubtotal = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(item_list.get(i).getLineTotal()) -
                        item_list.get(i).getDiscount());

                Double dsubtotal = Double.parseDouble(strsubtotal);
                String strnewdisc = "0.00";
                String item_type = PromotionTableAdapter.GetPrm_item_type(prmid);
                if (item_type.equals("Q")) {
                    for (int j = 0; j < PromoQualList.size(); j++) {
                        if (PromoQualList.get(j).getQld_prd_ID().equals(item_list.get(i).getCld_itm_id())) {
                            //strnewdisc = df.format((dsubtotal / Tot) * invDisc);
                            strnewdisc = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (dsubtotal / Tot) * invDisc);
                        }
                    }
                } else {
                    for (int j = 0; j < item_list.size(); j++) {
                        strnewdisc = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (dsubtotal / TotAll) * invDisc);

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
            String location = "At: " + element.getFileName() + " (Line18 " + element.getLineNumber() + ")";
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
        Double TotAll=0.0;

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
            TotAll=TotAll+Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",Double.parseDouble(Salesitem_list.get(i).getLineTotal()) -
                    Double.parseDouble( Salesitem_list.get(i).getDiscount())));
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
            String prmid=LineItemDiscTableAdapter.GetPromotionIDNew("0");
            if(invDisc>0) {
                Double dis = LineItemDiscTableAdapter.GetLineItemDisc(Salesitem_list.get(i).getCld_itm_id());
                //strsubtotal = df.format(Double.parseDouble(Salesitem_list.get(i).getLineTotal()) -
                //        Double.parseDouble(Salesitem_list.get(i).getDiscount()));
                strsubtotal = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",Double.parseDouble(Salesitem_list.get(i).getLineTotal()) -
                        Double.parseDouble(Salesitem_list.get(i).getDiscount()));
                Double dsubtotal = Double.parseDouble(strsubtotal);
                String strnewdisc = "0.00";

                String item_type=PromotionTableAdapter.GetPrm_item_type(prmid);
                if(item_type.equals("Q")) {
                    for (int j = 0; j < PromoQualList.size(); j++) {
                        if (PromoQualList.get(j).getQld_prd_ID().equals(Salesitem_list.get(i).getCld_itm_id())) {
                            //strnewdisc = df.format((dsubtotal / Tot) * invDisc);
                            strnewdisc = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (dsubtotal / Tot) * invDisc);
                        }
                    }
                }
                else {
                    for (int j = 0; j < Salesitem_list.size(); j++) {
                        //strnewdisc = df.format((dsubtotal / Tot) * invDisc);
                        strnewdisc = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (dsubtotal / TotAll) * invDisc);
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

    /*
    BroadcastReceiver broadcast_reciever = new BroadcastReceiver() {
        @Override
        public void onReceive(Context arg0, Intent intent) {
            String action = intent.getAction();
            if (action.equals("order")) {
                String Comment, isPage, date, pKey,transactionId,collectionNumber1,customerId;
                String Index;
                Comment = intent.getStringExtra("Comment");
                isPage = intent.getStringExtra("isPage");
                date = intent.getStringExtra("date");
                pKey = intent.getStringExtra("pKey");
                transactionId = intent.getStringExtra("transaction_id");
                collectionNumber1 = intent.getStringExtra("collectionNumber");
                customerId = intent.getStringExtra("customer_id");
//                called = 1;
                Bitmap signatureBitmap = null;
                byte[] byteArray = intent.getByteArrayExtra("signature");
                if (byteArray != null) {
                    signatureBitmap = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
                    // Now you have the signature bitmap to use in this activity
                    // Do whatever you want with the signatureBitmap
                }else {

                }
                saveToDb(Comment, isPage, date, pKey,signatureBitmap);

//                saveToDb(Comment, isPage, date,signatureBitmap,transactionId,collectionNumber1,customerId);
            }

        }
    };

     */


//    public void onActivityResult(int requestCode, int resultCode, Intent data) {
//        super.onActivityResult(requestCode, resultCode, data);
//        if (requestCode == 1) {
//            if(resultCode == RESULT_OK) {
//                try {
//                    String Comment, isPage, date, pKey;
//                    Comment = data.getStringExtra("Comment");
//                    isPage = data.getStringExtra("isPage");
//                    date = data.getStringExtra("date");
//                    pKey = data.getStringExtra("pKey");
//                    Bitmap signatureBitmap = null;
//                    byte[] byteArray = data.getByteArrayExtra("signature");
//                    if (byteArray != null) {
//                        signatureBitmap = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
//                        // Now you have the signature bitmap to use in this activity
//                        // Do whatever you want with the signatureBitmap
//                    }else {
//
//                    }
//
//                    saveToDb(Comment, isPage, date, pKey,signatureBitmap);
//                }
//                catch (Exception e){
//                    showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
//                }
//            }
//        }
//    }

    private void saveToDb(String Comment, String isPage, String date,String pkey,Bitmap img){
        //CollectionHeaderDataModel chmodel = new CollectionHeaderDataModel();
        //chmodel.setOrd_coll_remarks(Comment);
        //chmodel.setExpectedDate(date);
        String Orderupdatestatus="N";
        if(routeType.equals("OR")) {
            RecalculateSalesOrder();
            RecalculateSalesOrderForPromInvoice();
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
                chmodel.setVat(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(item_header_list.get(i).getVat())));
//                chmodel.setSubTotal(item_header_list.get(i).getSubTotal());
//                chmodel.setTotalAmount(item_header_list.get(i).getTotalAmount());
                chmodel.setSubTotal(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(item_header_list.get(i).getSubTotal())));
                chmodel.setTotalAmount(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(item_header_list.get(i).getTotalAmount())));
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
                ordertype=item_header_list.get(i).getType();
                if (img != null) {
                    // Bitmap img is not null, perform operations here
                    ByteArrayOutputStream stream = new ByteArrayOutputStream();
                    img.compress(Bitmap.CompressFormat.JPEG, 100, stream);
                    byte[] byteArray2 = stream.toByteArray();
                    img = null;
                    String encoded2 = Base64.encodeToString(byteArray2, Base64.DEFAULT);
                    chmodel.setSignature(encoded2);

                } else {
                    chmodel.setSignature("");
                }

            }

            pKey = NewCollectionHeaderTableAdapter.insertNewCollectionHeader(chmodel);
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
                    list.setType("OR");
                    list.setPiecePrice(item_list.get(i).getL_uom_price());
                    list.setCaseQty(item_list.get(i).getH_uom_qty());
                    list.setPieceQty(item_list.get(i).getL_uom_qty());
                    list.setHigherUpc(item_list.get(i).getH_uom_upc());
                    list.setLowerUpc(item_list.get(i).getL_uom_upc());
                    list.setSelectedHigherUom(item_list.get(i).getH_uom_id());
                    list.setSelectedLowerUom(item_list.get(i).getL_uom_id());
//                    list.setLineTotal(item_list.get(i).getLineTotal());
                    list.setLineTotal(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(item_list.get(i).getLineTotal())));

                    //Double dis=LineItemDiscTableAdapter.GetLineItemDisc(item_list.get(i).getCld_itm_id());
                    list.setDiscount(item_list.get(i).getDiscount());
                    list.setOdd_TotalQty(item_list.get(i).getOdd_TotalQty());
                    list.setVatPercent(item_list.get(i).getVatPercent());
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



                NewCollectionDetailTableAdapter.insertAllNewCollectionReqDetails(model);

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
                    new CustomAlertDialog.Builder()
                            .with(this)
                            .setTitle("")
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
                    new CustomAlertDialog.Builder()
                            .with(this)
                            .setTitle("")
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

    }
    @Override
    public void SaveData(String Comment, String isPage, String date,String pkey) {
        //CollectionHeaderDataModel chmodel = new CollectionHeaderDataModel();
        //chmodel.setOrd_coll_remarks(Comment);
        //chmodel.setExpectedDate(date);
        try {
            String Orderupdatestatus = "N";
            if (routeType.equals("OR")) {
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
                    ordertype = item_header_list.get(i).getType();

                }
                pKey = NewCollectionHeaderTableAdapter.insertNewCollectionHeader(chmodel);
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
                        list.setType("OR");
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
                        list.setOdd_TotalQty(item_list.get(i).getOdd_TotalQty());
                        list.setVatPercent(item_list.get(i).getVatPercent());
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


                    NewCollectionDetailTableAdapter.insertAllNewCollectionReqDetails(model);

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
                        new CustomAlertDialog.Builder()
                                .with(this)
                                .setTitle("")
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
                        new CustomAlertDialog.Builder()
                                .with(this)
                                .setTitle("")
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
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line19 " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }


    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try {
            if (String.valueOf(tag).equals("norpprinter")) {
                finish();
            }
            if (String.valueOf(tag).equals("share")) {
                if (routeType.equals("OR")) {
                    if (LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
                        String[] sup = (String[]) supplementaryValues;
                        Intent intent = new Intent(PromotionReviewActivity.this, PdfCreatorActivity.class);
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
                } else {
                    if (LoginSharedPref.getEnablePrinterInvMode().equals("pdf")) {
                        String[] sup = (String[]) supplementaryValues;
                        Intent intent = new Intent(PromotionReviewActivity.this, PdfCreatorActivity.class);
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
                }
            }
            if (String.valueOf(tag).equals("fgexemption")) {
                //return true;

                ///////////////////////////////////////////////////////////////
                proceeddata();
                fgexempetion = false;
                ///////////////////////////////////////////////////////////////

            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line8 " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {
        try
        {
            if (String.valueOf(tag).equals("share")) {
                Toast.makeText(this, getResources().getString(R.string.Order_Request_added_successfully), Toast.LENGTH_SHORT).show();
                finish();
            }
            if (String.valueOf(tag).equals("fgexemption")) {
                //return true;
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line21 " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        try
        {
            if (requestCode == 1) {
                if (resultCode == RESULT_OK) {
//                try {


                    String Huom, HuomVal, Luom, LuomVal, PrdID;
                    String Index, position;
                    Huom = data.getStringExtra("Huom");
                    HuomVal = data.getStringExtra("HuomVal");
                    Luom = data.getStringExtra("Luom");
                    LuomVal = data.getStringExtra("LuomVal");
                    PrdID = data.getStringExtra("PrdId");
                    Index = data.getStringExtra("Index");
                    position = data.getStringExtra("position");
                    confirmData(Huom, Luom, HuomVal, LuomVal, PrdID, Integer.parseInt(position), Integer.parseInt(position), Integer.parseInt(position));
//                } catch (Exception e) {
//                    showAlertDialog("Alert 2", String.valueOf(e), "OK", "", "");
//                }
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line20 " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void confirmData(String LoadInHUom, String LoadInLUom, String LoadInHQty, String LoadInLQty,String PrdID, int pos, int index,int position) {

        try
        {
            pomotionReview.get(index).setAssCaseQty(LoadInHQty);
            pomotionReview.get(index).setAssPieceQty(LoadInLQty);
            pomotionReview.get(index).setSelectedHigherUom(LoadInHUom);
            pomotionReview.get(index).setSelectedLowerUom(LoadInLUom);
            pomotionReview.get(index).setHigherUpc(RouteItemsSelUOMTableAdapter.getUPC(PrdID, LoadInHUom));
            pomotionReview.get(index).setLowerUpc(RouteItemsSelUOMTableAdapter.getUPC(PrdID, LoadInLUom));

            promotionReviewAdapter.notifyDataSetChanged();

            int totq = 0;
            double value = 0.00;
            for (int i = 0; i < pomotionReview.size(); i++) {
                int csQty = Integer.parseInt(pomotionReview.get(i).getAssCaseQty());
                int pcQty = Integer.parseInt(pomotionReview.get(i).getAssPieceQty());
                int huomupc = Integer.parseInt(pomotionReview.get(i).getHigherUpc());
                int luomupc = Integer.parseInt(pomotionReview.get(i).getLowerUpc());
                // int huomupc = Integer.parseInt(pomotionReview.get(i).getUpc());
                //int luomupc = Integer.parseInt(pomotionReview.get(i).getLowerUpc());
                totq = totq + (csQty * huomupc + pcQty * luomupc);
                value = value + Double.parseDouble(pomotionReview.get(i).getAssCaseQty()) * Double.parseDouble(pomotionReview.get(i).getPieceprice());

            }
            String tvmax = String.valueOf(tvmaxAllowedtotalQtyinpcs.getText());
            int bal = Integer.parseInt(tvmaxAllowedtotalQtyinpcs.getText().toString()) - totq;
            tvMaxAllowQty.setText(String.valueOf(bal));

            tvmaxAllowedtotalQtyinpcsnew.setText(getResources().getString(R.string.Bal) + ": " + bal + "  (" + totq + "/" + String.valueOf(tvmaxAllowedtotalQtyinpcs.getText().toString()) + " " + RouteItemsSelUOMTableAdapter.getMinUomcode(pomotionReview.get(pos).getItemCode()) + " " + getResources().getString(R.string.selected_new) + ")");
            double balvalue = Double.parseDouble(tv_promo_amount_value_only.getText().toString()) - value;
            tvvaluepromotionbalance.setText(getResources().getString(R.string.Bal) + " : " + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", balvalue));
            tvvaluepromotionbalance_value_only.setText("" + balvalue + "");
            tv_promo_bal_new.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", balvalue));
            Selected = String.valueOf(totq);
            initCustomerRecyclerView();
            PlusPressed(position);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line23 " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try
        {
            if (tag == SelRestrictedPromoCheckTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    // if (response.contains("Success")) {
                    // progressBar.dismiss();
                    showAlertDialog("Alert", response, "OK", "", "");

                    //return;
                    //showAlertDialog(getResources().getString(R.string.alert),getResources().getString(R.string.For_Restricted_Promotion_Internet_should_be_there), getResources().getString(R.string.ok), "", "Restricted_Promotion");

                } else {
                    try {
                        //   progressBar.dismiss();
                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.SelRestrictedPromoCheckJson, Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {

                            try {
                                String promoJson = "{\"result\":" + res[0] + "}";
                                String[][] resNew = CustomVolleyRequest.returnResponse(promoJson, Constants.SelRestrictedPromoCheckJson,
                                        Constants.JSON_ARRAY_BATCH);
                                for (int j = 0; j < res.length; j++) {
                                    //BatchArrayList model1 = new BatchArrayList();
                                    //model1.setDspSerialId(resNew[j][9]);
                                    // model1.setDspDetailId(resNew[j][1]);
                                    String prm_ID_new = res[j][0].toString();
                                    String Value_new = res[j][1].toString();
                                    Double val_new = Double.parseDouble(Value_new);
                                    int totq = 0;
                                    double value = 0.00;
                                    Double prm_val_new = 0.0;
                                    if (priceFlag.equals("Price")) {
                                        if (maxAllowedQtyFlag.equals("Invoice Amount")) {

                                            value = Double.parseDouble(tvMaxAllowedCsQty.getText().toString()) - Double.parseDouble(tvMaxAllowedPcQty.getText().toString());

                                        } else {
                                            for (int i = 0; i < pomotionReview.size(); i++) {
                                                value = value + Double.parseDouble(pomotionReview.get(i).getDisc());
                                            }
                                        }
                                        prm_val_new = value;
                                    } else {

                                        //Double prm_val_new = Double.parseDouble(Prm_Value);

                                        for (int i = 0; i < pomotionReview.size(); i++) {
                                            int csQty = Integer.parseInt(pomotionReview.get(i).getAssCaseQty());
                                            int pcQty = Integer.parseInt(pomotionReview.get(i).getAssPieceQty());
                                            int huomupc = Integer.parseInt(pomotionReview.get(i).getHigherUpc());
                                            int luomupc = Integer.parseInt(pomotionReview.get(i).getLowerUpc());
                                            totq = totq + (csQty * huomupc + pcQty * luomupc);
                                            value = value + Double.parseDouble(pomotionReview.get(i).getAssCaseQty()) * Double.parseDouble(pomotionReview.get(i).getCaseprice()) + Double.parseDouble(pomotionReview.get(i).getAssPieceQty()) * Double.parseDouble(pomotionReview.get(i).getPieceprice());

                                        }
                                        prm_val_new = Double.parseDouble(String.valueOf(totq));
                                    }


                                    //   Double prm_val_new = 0.00;
                                    //   Double val_new = 0.00;


//                          if (hasDecimal(val_new)) {
//                              // decimal exists
//                          }
//                          if (!hasDecimal(val_new)) {
//                              // no decimal
//                          }
                                    //val_new=100.0;
                                    if (prm_val_new > val_new) {
                                        RestrictedPromtionCheckFragment creditDialog = new RestrictedPromtionCheckFragment();
                                        Bundle bundle = new Bundle();
                                        bundle.putString("prm_ID", prm_ID_new);
                                        bundle.putString("customer_id", customer_id);
                                        bundle.putString("enter_value", String.valueOf(prm_val_new));
                                        bundle.putString("avail_value", String.valueOf(val_new));
                                        bundle.putString("Pageno", String.valueOf(Pageno));

                                        creditDialog.setArguments(bundle);
                                        creditDialog.show(getSupportFragmentManager(), "CreditLimitAmt");
                                        return;
                                    } else
                                    {

//                            String prm_ID_new=res[0][0].toString();
//                            String rpd_csh_ID_new=res[0][1].toString();
//                            String rpd_cus_ID_new=res[0][2].toString();
//                            String Value_new=res[0][3].toString();

                                        if (priceFlag.equals("Price")) {
                                            LineItemArray.clear();
                                            LineItemDiscTableAdapter.deleteData(pomotionList.get(Pageno).getPrmId());
                                            df.setRoundingMode(RoundingMode.UP);
                                            //  if (maxallowedqty.getText().toString().equals("Invoice Amount")) {
                                            //if (maxallowedqty.getText().toString().equals(maxAllowedQtyFlag)) {
                                            if (maxAllowedQtyFlag.equals("Invoice Amount")) {

                                                LineItemDiscDataModel model = new LineItemDiscDataModel();
                                                model.setPrm_ID(pomotionList.get(Pageno).getPrmId());
                                                model.setPrm_Type(pomotionList.get(Pageno).getPrt_value());
                                                model.setItm_ID("0");
                                                model.setDiscvalue(0.00);
                                                model.setCsQty("0");
                                                model.setPcQty("0");
                                                model.setTotQty("0");
                                                model.setOld_value(Double.parseDouble(tvMaxAllowedCsQty.getText().toString()));
                                                model.setNew_value(Double.parseDouble(tvMaxAllowedPcQty.getText().toString()));
                                                double disc = Double.parseDouble(tvMaxAllowedCsQty.getText().toString()) - Double.parseDouble(tvMaxAllowedPcQty.getText().toString());
                                                //String strdisc = df.format(disc);
                                                String strdisc = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", disc);

                                                double discnew = Double.parseDouble(strdisc);
                                                model.setDisc(discnew);
                                                LineItemArray.add(model);

                                                LineItemDiscTableAdapter.insertLineItemDisc(LineItemArray);
                                            } else {

                                                for (int i = 0; i < pomotionReview.size(); i++) {
                                                    LineItemDiscDataModel model = new LineItemDiscDataModel();
                                                    model.setDiscvalue(0.00);
                                                    model.setPrm_ID(pomotionList.get(Pageno).getPrmId());
                                                    model.setPrm_Type(pomotionList.get(Pageno).getPrt_value());
                                                    model.setItm_ID(pomotionReview.get(i).getItemCode());
                                                    model.setCsQty(pomotionReview.get(i).getSoldCsQty());
                                                    model.setPcQty(pomotionReview.get(i).getPcQty());
                                                    int upc = 1;//Integer.parseInt(RouteItemsTableAdapter.getPrdUpc(pomotionReview.get(i).getItemCode()));
                                                    //int tot=(upc* Integer.parseInt(pomotionReview.get(i).getSoldCsQty()))+Integer.parseInt(pomotionReview.get(i).getPcQty());
                                                    //model.setTotQty(String.valueOf(tot));
                                                    model.setTotQty(pomotionReview.get(i).getSoldtotQty());
                                                    model.setOld_value(Double.parseDouble(pomotionReview.get(i).getAssCaseQty()));
                                                    model.setNew_value(Double.parseDouble(pomotionReview.get(i).getAssPieceQty()));
                                                    double disc = Double.parseDouble(pomotionReview.get(i).getAssCaseQty()) - Double.parseDouble(pomotionReview.get(i).getAssPieceQty());
//                                        String strdisc = df.format(disc);
                                                    //String strdisc = format(Locale.US,"%,.2f", disc);
                                                    String strdisc = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", disc);

                                                    double discnew = Double.parseDouble(strdisc);
                                                    model.setDisc(discnew);
                                                    LineItemArray.add(model);
                                                }
                                                LineItemDiscTableAdapter.insertLineItemDisc(LineItemArray);
                                            }
                                        } else {
                                            QualificationQtyTableAdapter.deleteData(pomotionList.get(Pageno).getPrmId());
                                            QualificationQtyTableAdapter.insertAllQualificationItems(QualQtyArray);
                                            AssgnQtyArray.clear();
                                            AssignmentQtyTableAdapter.deleteData(pomotionList.get(Pageno).getPrmId());
                                            for (int i = 0; i < pomotionReview.size(); i++) {
                                                AssignmentQtyDataModel model = new AssignmentQtyDataModel();
                                                model.setPrm_ID(pomotionList.get(Pageno).getPrmId());
                                                model.setAssign_ID(pomotionList.get(Pageno).getPromoAssignID());
                                                model.setItm_ID(pomotionReview.get(i).getItemCode());
                                                model.setCsQty(pomotionReview.get(i).getAssCaseQty());
                                                model.setPcQty(pomotionReview.get(i).getAssPieceQty());
                                                model.setHuomid(pomotionReview.get(i).getSelectedHigherUom());
                                                model.setLuomid(pomotionReview.get(i).getSelectedLowerUom());
                                                model.setHuomupc(pomotionReview.get(i).getHigherUpc());
                                                model.setLuomupc(pomotionReview.get(i).getLowerUpc());
                                                model.setDisc_value("0.00");
                                                model.setDisc_amt("0.00");
                                                model.setPrm_Type(pomotionList.get(Pageno).getPrt_value());
                                                int tot = 0;
                                                try {


                                                    //int upc =1;// Integer.parseInt(RouteItemsTableAdapter.getPrdUpc(pomotionReview.get(i).getItemCode()));
                                                    int csQty = Integer.parseInt(pomotionReview.get(i).getAssCaseQty());
                                                    int pcQty = Integer.parseInt(pomotionReview.get(i).getAssPieceQty());
                                                    int huomupc = Integer.parseInt(pomotionReview.get(i).getHigherUpc());
                                                    int luomupc = Integer.parseInt(pomotionReview.get(i).getLowerUpc());
                                                    tot = (csQty * huomupc) + (pcQty * luomupc);

                                                    model.setTotQty(String.valueOf(tot));
                                                } catch (Exception ex) {
                                                    model.setTotQty("0");
                                                }
                                                if (tot > 0) {
                                                    AssgnQtyArray.add(model);
                                                }
                                                if (priceFlag.equals("Price")) {
                                                    if (maxAllowedQtyFlag.equals("Invoice Amount")) {
                                                        AssgnQtyArray.add(model);
                                                    } else {
                                                        AssgnQtyArray.add(model);
                                                    }
                                                }
                                            }
                                            AssignmentQtyTableAdapter.insertAllAssignmentItems(AssgnQtyArray);

                                        }
                                        if (routeType.equals("OR"))
                                        {
                                            if (pomotionList.size() - 1 != Pageno) {
                                                Pageno = Pageno + 1;
                                                getPromotiondata(1);
                                            }
                                            else {
                                                //registerReceiver(broadcast_reciever, new IntentFilter("order"));
                                                //Intent intent = new Intent(PromotionReviewActivity.this, OrderRequestConfirmationActivity.class);
                                                Intent intent = new Intent(PromotionReviewActivity.this, CollectionSummaryActivity.class);

                                                intent.putExtra("customer_id", customer_id);
                                                intent.putExtra("pKey", pKey);
                                                intent.putExtra("isPage", isPage);
                                                intent.putExtra("Type", Type);
                                                intent.putExtra("header_id", header_id);
                                                intent.putExtra("payment_type", payment_type);
                                                intent.putExtra("transaction_id", transaction_id);
                                                intent.putExtra("collectionNumber", "");
                                                intent.putExtra("expecteddate", "");

                                                if (isPage.equals("edit")) {
                                                    intent.putExtra("remarks", comments);
                                                }
                                                intent.putExtra("List", "0");
                                                if (isPage.equals("recent")) {
                                                    intent.putExtra("ordNumber", ordNumber);
                                                } else {
                                                    intent.putExtra("orderNumber", orderNumber);
                                                }
//                            startActivityForResult(intent,1);

                                                startActivity(intent);
                                                finish();
//                            ConfirmDialogFragment confirmDialog = new ConfirmDialogFragment();
//                            Bundle bundle = new Bundle();
//                            bundle.putString("isPage", isPage);
//                            bundle.putString("pKey", pKey);
//                            if (isPage.equals("edit")) {
//                                //Log.d("rem", comments);
//                                bundle.putString("remarks", comments);
//                            }
//                            bundle.putString("List", "0");
//                            confirmDialog.setArguments(bundle);
//                            confirmDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
                                            }
                                        } else {

                                            if (pomotionList.size() - 1 != Pageno) {
                                                Pageno = Pageno + 1;
                                                getPromotiondata(1);
                                            }
                                            else {

                                                int pKey = Integer.parseInt(SalesTransactionDetailTableAdapter.getTransctionkey());
                                                ArrayList<SalesDetailDataModel> model = new ArrayList<>();
                                                AssgnQtyArray.clear();
                                                AssgnQtyArray = AssignmentQtyTableAdapter.getPromotionItemsQty();
                                                for (int p = 0; p < AssgnQtyArray.size(); p++) {
                                                    SalesDetailDataModel list = new SalesDetailDataModel();
                                                    list.setCld_clr_id(String.valueOf(pKey));
                                                    list.setCld_itm_id(AssgnQtyArray.get(p).getItm_ID());
                                                    list.setSpec(RouteItemsTableAdapter.getSpec(AssgnQtyArray.get(p).getItm_ID()));
                                                    //list.setCasePrice("0");
                                                    list.setTransactionType("FG");
                                                    //list.setPiecePrice("0");

                                                    list.setLineTotal("0");
                                                    list.setOdd_TotalQty(AssgnQtyArray.get(p).getTotQty());
                                                    list.setVatPercent("0");
                                                    //list.setDiscount(0.0);
                                                    list.setElgretpieceQty("0");
                                                    list.setElgretcaseQty("0");
                                                    list.setRet_Invoice_No("0");
                                                    list.setRsn_id("");
//                                    int upc = 1;//Integer.parseInt(RouteItemsTableAdapter.getPrdUpc(AssgnQtyArray.get(p).getItm_ID()));
//                                    int csQty = Integer.parseInt(AssgnQtyArray.get(p).getTotQty()) / upc;
//                                    int pcQty = Integer.parseInt(AssgnQtyArray.get(p).getTotQty()) % upc;
                                                    list.setH_uom_qty(String.valueOf(AssgnQtyArray.get(p).getCsQty()));
                                                    list.setL_uom_qty(String.valueOf(AssgnQtyArray.get(p).getPcQty()));
                                                    list.setH_uom_upc(String.valueOf(AssgnQtyArray.get(p).getHuomupc()));
                                                    list.setL_uom_upc(String.valueOf(AssgnQtyArray.get(p).getLuomupc()));
                                                    list.setH_uom_id(String.valueOf(AssgnQtyArray.get(p).getHuomid()));
                                                    list.setL_uom_id(String.valueOf(AssgnQtyArray.get(p).getLuomid()));
                                                    //list.setCasePrice("0.00");
                                                    //list.setPiecePrice("0.00");
                                                    //list.setH_uom_price("0.00");
                                                    //list.setL_uom_price("0.00");

                                                    list.setCasePrice(RouteItemsSelUOMTableAdapter.getUomPrice(AssgnQtyArray.get(p).getItm_ID(), AssgnQtyArray.get(p).getHuomid()));
                                                    list.setPiecePrice(RouteItemsSelUOMTableAdapter.getUomPrice(AssgnQtyArray.get(p).getItm_ID(), AssgnQtyArray.get(p).getLuomid()));


                                                    list.setH_uom_price(RouteItemsSelUOMTableAdapter.getUomPrice(AssgnQtyArray.get(p).getItm_ID(), AssgnQtyArray.get(p).getHuomid()));
                                                    list.setL_uom_price(RouteItemsSelUOMTableAdapter.getUomPrice(AssgnQtyArray.get(p).getItm_ID(), AssgnQtyArray.get(p).getLuomid()));

                                                    //list.setUpc(String.valueOf(upc));
                                                    model.add(list);
                                                }
                                                SalesTransactionDeliveryDetailTableAdapter.insertAllSalesDetails(model);

                                                RecalculateSalesDetails();
                                                RecalculateSalesDetailsForPromInvoice();
                                                if (isPage.equals("orderDelivery")) {
                                                    Intent intent = new Intent(PromotionReviewActivity.this, InvoiceSummaryActivity.class);
                                                    intent.putExtra("customer_id", customer_id);
                                                    intent.putExtra("transaction_id", transaction_id);
                                                    intent.putExtra("payment_type", payment_type);
                                                    intent.putExtra("isPage", isPage);
                                                    intent.putExtra("salID", salID);
                                                    intent.putExtra("headIdRecent", headIdRecent);
                                                    intent.putExtra("order_Number", order_Number);
                                                    startActivity(intent);
                                                    finish();
                                                } else {
                                                    Assign_list_temp.clear();
                                                    Assign_list_temp = AssignmentQtyTableAdapter.getPromotionItemsQtyByPrmid();
                                                    for (int k = 0; k < Assign_list_temp.size(); k++) {
                                                        int totalQtyInPieces = Integer.parseInt(Assign_list_temp.get(k).getTotQty());
                                                        String loweruomid = RouteItemsSelUOMTableAdapter.getMinUpcIdNew(Assign_list_temp.get(k).getItm_ID());
                                                        AssignmentQtyTableAdapter.updateqty(Assign_list_temp.get(k).getItm_ID(), Assign_list_temp.get(k).getPrm_ID(), totalQtyInPieces, loweruomid);
                                                    }
                                                    Assign_list_temp.clear();
                                                    Assign_list_temp = AssignmentQtyTableAdapter.getPromotionItemsQtyNew();
                                                    for (int m = 0; m < Assign_list_temp.size(); m++) {

                                                        //ArrayList<SalesDetailDataModel> datatemp=SalesTransactionDetailTableAdapter.getfgqtybyitemid(Assign_list_temp.get(i).getItm_ID());
                                                        //for (int a = 0; a < datatemp.size(); a++) {
                                                        int prmqty = Integer.parseInt(Assign_list_temp.get(m).getTotQty());
                                                        String loweruomid = RouteItemsSelUOMTableAdapter.getMinUpcIdNew(Assign_list_temp.get(m).getItm_ID());
                                                        SalesTransactionDetailTableAdapter.updateQtyWithprmdatanew(Assign_list_temp.get(m).getItm_ID(), "FG", prmqty, loweruomid);
                                                    }
                                                    Intent intent = new Intent(PromotionReviewActivity.this, DeliveryPromotionActivity.class);
                                                    intent.putExtra("customer_id", customer_id);
                                                    intent.putExtra("trans_id", transaction_id);
                                                    intent.putExtra("transaction_id", transaction_id);
                                                    intent.putExtra("payment_type", payment_type);
                                                    intent.putExtra("isPage", isPage);
                                                    intent.putExtra("dsp_id", salID);
                                                    intent.putExtra("headIdRecent", headIdRecent);
                                                    intent.putExtra("orderNumber", order_Number);


                                                    intent.putExtra("headIdRecent", headIdRecent);
                                                    intent.putExtra("order_Number", order_Number);
                                                    intent.putExtra("customer_id", customer_id);
                                                    intent.putExtra("header_id", header_id);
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
                                                    intent.putExtra("dsp_ord_id", dspOrderId);

                                                    startActivity(intent);
                                                    Toast.makeText(this, getResources().getString(R.string.Sales_Request_added_successfully), Toast.LENGTH_SHORT).show();
                                                    finish();
                                                }
                                            }


                                        }
                                    }
                                }


                            } catch (Exception ex) {

                            }


                        } else {
                            showAlertDialog("Alert", response, "OK", "", "");
                            //return;
                        }
                    } catch (Exception e) {
                        e.printStackTrace();


                    }
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line24 " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
     if (tag == SelRestrictedPromoCheckTag) {
            showAlertDialog(getResources().getString(R.string.alert), errorMessage,
                    getResources().getString(R.string.ok),"", Constants.SelRestrictedPromoCheckTag);


        }
    }



    @Override
    public void SendRestrictedPromotion(String pageNo) {
        try
        {
            Pageno = Integer.parseInt(pageNo);
            if (pomotionList.size() - 1 != Pageno) {
                Pageno = Pageno + 1;
                getPromotiondata(1);
            } else {
                if (routeType.equals("OR")) {
                    Intent intent = new Intent(PromotionReviewActivity.this, CollectionSummaryActivity.class);

                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("pKey", pKey);
                    intent.putExtra("isPage", isPage);
                    intent.putExtra("Type", Type);
                    intent.putExtra("header_id", header_id);
                    intent.putExtra("payment_type", payment_type);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("collectionNumber", "");
                    intent.putExtra("expecteddate", "");

                    if (isPage.equals("edit")) {
                        intent.putExtra("remarks", comments);
                    }
                    intent.putExtra("List", "0");
                    if (isPage.equals("recent")) {
                        intent.putExtra("ordNumber",ordNumber);
                    } else {
                        intent.putExtra("orderNumber",orderNumber);
                    }
//                            startActivityForResult(intent,1);

                    startActivity(intent);
                    finish();
                }
                else {
                    Assign_list_temp.clear();
                    Assign_list_temp = AssignmentQtyTableAdapter.getPromotionItemsQtyByPrmid();
                    for (int k = 0; k < Assign_list_temp.size(); k++) {
                        int totalQtyInPieces = Integer.parseInt(Assign_list_temp.get(k).getTotQty());
                        String loweruomid = RouteItemsSelUOMTableAdapter.getMinUpcIdNew(Assign_list_temp.get(k).getItm_ID());
                        AssignmentQtyTableAdapter.updateqty(Assign_list_temp.get(k).getItm_ID(), Assign_list_temp.get(k).getPrm_ID(), totalQtyInPieces, loweruomid);
                    }
                    Assign_list_temp.clear();
                    Assign_list_temp = AssignmentQtyTableAdapter.getPromotionItemsQtyNew();
                    for (int j = 0; j < Assign_list_temp.size(); j++) {

                        //ArrayList<SalesDetailDataModel> datatemp=SalesTransactionDetailTableAdapter.getfgqtybyitemid(Assign_list_temp.get(i).getItm_ID());
                        //for (int a = 0; a < datatemp.size(); a++) {
                        int prmqty = Integer.parseInt(Assign_list_temp.get(j).getTotQty());
                        String loweruomid = RouteItemsSelUOMTableAdapter.getMinUpcIdNew(Assign_list_temp.get(j).getItm_ID());
                        SalesTransactionDetailTableAdapter.updateQtyWithprmdatanew(Assign_list_temp.get(j).getItm_ID(), "FG", prmqty, loweruomid);
                    }
                    Intent intent = new Intent(PromotionReviewActivity.this, DeliveryPromotionActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("trans_id", transaction_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("payment_type", payment_type);
                    intent.putExtra("isPage", isPage);
                    intent.putExtra("salID", salID);
                    intent.putExtra("headIdRecent", headIdRecent);
                    intent.putExtra("order_Number", order_Number);

                    intent.putExtra("headIdRecent", headIdRecent);
                    intent.putExtra("order_Number", order_Number);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("header_id", header_id);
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
                    intent.putExtra("dsp_ord_id", dspOrderId);

                    startActivity(intent);
                    Toast.makeText(this, getResources().getString(R.string.Sales_Request_added_successfully), Toast.LENGTH_SHORT).show();
                    finish();


                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line25 " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }

    @Override
    public void SendRestrictedPromotionIntenret(String pageNo) {
        try
        {
            Pageno = Integer.parseInt(pageNo);
            Pageno = Pageno + 1;
            proceeddata();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line26 " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }
    public boolean hasDecimal(double value) {
        return value % 1 != 0;
    }
    private String  getCalculatedBatchNew() {
        String itemId="";
        try
        {
            for (int i = 0; i < pomotionReview.size(); i++) {
                if (!pomotionReview.get(i).getPromotionType().equals("PLI")){
                if ((pomotionReview.get(i).getSpec().equals("Y")) && (Integer.parseInt(pomotionReview.get(i).getAssCaseQty()) >0 || Integer.parseInt(pomotionReview.get(i).getAssPieceQty()) >0)) {
                    double batchTotal = 0.00;
                    double hUpc=0.00,lUpc=0.00;
                    hUpc= Double.parseDouble((pomotionReview.get(i).getHigherUpc()));
                    lUpc= Double.parseDouble((pomotionReview.get(i).getLowerUpc()));
                    double salesTotal = (Double.parseDouble(pomotionReview.get(i).getAssCaseQty())*hUpc)
                            +(Double.parseDouble(pomotionReview.get(i).getAssPieceQty())*lUpc);
                    ArrayList<BatchArrayList> model = FreeGoodTempPromoTableAdapter.getAllBatchData(pomotionReview.get(i).getItemCode());

                    for (int j = 0; j < model.size(); j++) {
                        batchTotal = batchTotal + Double.parseDouble(model.get(j).getLiQty());

                    }
                    if (salesTotal == batchTotal) {

                    } else {
                        if (itemId.equals("")) {
                            itemId = pomotionReview.get(i).getItemCode();
                        } else {
                            itemId = itemId + "," + pomotionReview.get(i).getItemCode();
                        }
                        if (logFile != null) {
                            logFile.generateHeadLineLog("FG Promotion Item Level Qty And Batch Qty Mismatch");
                            logFile.generateKeyValueLog("Item code", pomotionReview.get(i).getPrd_code());
                            logFile.generateKeyValueLog("Item Total", String.valueOf(salesTotal));
                            logFile.generateKeyValueLog("Batch Total", String.valueOf(batchTotal));

                        }
                    }

                }
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line27 " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
        if(itemId.equals("")){
            return "Y";
        }
        else {
            return itemId;
        }

    }
}