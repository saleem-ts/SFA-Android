package com.product.sfa.customer.customeroperation.salesjob.selectinvoice.Promotion;

import android.content.Intent;
import android.os.Bundle;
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
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.invoicesummary.InvoiceSummaryActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.PDApprovalStatusTableAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDeliveryActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.AssignmentQtyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.DeliveryStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FGValueTempTableAdapter;
import com.product.sfa.utils.sqlite.adapter.FreeGoodTempBatchAdapter;
import com.product.sfa.utils.sqlite.adapter.FreeGoodTempPromoTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceDetailTableAdapter;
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
import com.product.sfa.utils.sqlite.adapter.master.merchandising.ProductUomTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.PrinterDataModel;
import com.product.sfa.utils.sqlite.model.RecentSalesHomeModel;
import com.product.sfa.utils.sqlite.model.SalesOrderDetailsDataModel;
import com.product.sfa.utils.sqlite.model.SalesOrderHeaderDataModel;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;


public class PromotionReviewFgDelActivity extends AppCompact implements  CustomVolleyRequest.OnCustomVolleyRequestCallBack,CustomAlertDialog.OnAlertButtonClickListeners,PromotionReviewListener,ApprovalListener {
    private static final DecimalFormat df = new DecimalFormat("0.00");
    private ArrayList<SalesDetailDataModel> pomotionReview = new ArrayList<>();
    String Prm_Value="0.00";
    private RecyclerView rvPromotionList;
    CustomerDataModel cusData;
    Button customer_promotion;
    Button cvContinue;
    String FGValueFlag="0",PD,order_Number;
    String FGValuePromotion="0";
    long headerkey;
    RelativeLayout rl_title,rlBack;
    int higheruom=1;
    int totalAssignment=0;
    ConstraintLayout promoheading,gridheading;
    TextView tv_promo_amount,tvmaxAllowedtotalQtyinpcs,tv_promo_bal_new,tvvaluepromotionbalance,tvvaluepromotionbalance_value_only,tvmaxAllowedtotalQtyinpcsnew,tvvanstkid,tvPerceValue,tvPerceValueAmt,tvDiscperc,tvDiscamt,maxcs,maxpc,maxallowedqty,tvNoData, tvActivityTitle, tvPromotionDecr, tvPromotionId,tvPromotionId_no, tvMaxAllowedCsQty, tvMaxAllowedPcQty,tvpriceassqty;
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
    private PromotionReviewFgDelAdapter promotionReviewFgDelAdapter;
    private ArrayList<PrinterDataModel> printerlist = new ArrayList<>();

    String[] itemName = {"Stork Toffifee 400g", "Stork Toffifee 400g"};
    String[] upc = {"10", "10"};
    String[] soldCsQty = {"2", ""};
    String[] pcQty = {"6", ""};
    String[] assCaseQty = {"1", "0"};
    String[] assPieceQty = {"2", "4"};
    String customer_id, header_id, isPage, comments,routeType, transaction_id, is_order_promo,salID,headIdRecent;
    String priceFlag= "",maxAllowedQtyFlag = "",payment_type,total_Fg;
    LanguageManager languageManager;

    private void getIntentValues() {
        Bundle bundle = getIntent().getExtras();
        Log.d("INTENT_DEBUG", "Extras = " + bundle);
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            payment_type = getIntent().getStringExtra("payment_type");
            isPage = getIntent().getStringExtra("isPage");
            salID = getIntent().getStringExtra("salID");
            headIdRecent = getIntent().getStringExtra("headIdRecent");
            PD = getIntent().getStringExtra("PD");
            order_Number = getIntent().getStringExtra("order_Number");
            headerkey = getIntent().getLongExtra("headerkey",0L);
            if (isPage.equals("recentSales") || isPage.equals("orderDelivery")) {
                salID = getIntent().getStringExtra("salID");
                headIdRecent = getIntent().getStringExtra("headIdRecent");
            }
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
        order_Number = savedInstanceState.getString("order_Number");
        if (isPage.equals("recentSales") || isPage.equals("orderDelivery")) {
            salID = savedInstanceState.getString("salID");
            headIdRecent = savedInstanceState.getString("headIdRecent");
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
        outState.putString("order_Number", order_Number);
        if (isPage.equals("recentSales") || isPage.equals("orderDelivery")) {
            outState.putString("salID", salID);
            outState.putString("headIdRecent", headIdRecent);
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            StockTableAdapter.init(this);
            TemporarySalesRequestTableAdapter.init(this);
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
            super.onCreate(savedInstanceState);

            setContentView(R.layout.activity_promotion_review2);
            getIntentValues();
            cast();
            initValuesToViews();
            total_Fg= RecentOrderDeliveryDetailTableAdapter.DelFgQty(salID);
            initCustomerRecyclerView();


            listeners();
            if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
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
        getmasterdata();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Unregister the receiver when not needed anymore
        //unregisterReceiver(broadcast_reciever);
    }


    private String[] getQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0","0","0"};
        try {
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
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

        return returnArray;
    }
    private String[] getQtyDistributionDb(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0","0","0"};
        try {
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
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

        return returnArray;
    }

    private String[] getLQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0","0","0"};
        try {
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
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

        return returnArray;
    }
    private String[] getLQtyDistributionDb(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0","0","0"};
        try {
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
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

        return returnArray;
    }



    private void getmasterdata() {
        //try
        {

            pomotionReview.clear();
            ArrayList<RecentSalesHomeModel> list = new ArrayList<>();
            list = SalesTransactionDetailTableAdapter.getOrderDeliverySalesItemsFilterAssignment(salID);//headIdRecent
            for (int i = 0; i < list.size(); i++) {
                SalesDetailDataModel model = new SalesDetailDataModel();
                model.setItmId(list.get(i).getCld_itm_id());
                model.setSpec(RouteItemsTableAdapter.getSpec(list.get(i).getCld_itm_id()));
                model.setItm_code(list.get(i).getItm_code());
                if (languageManager.getLang().equals("en")) {
                    model.setItm_name(list.get(i).getItm_name());
                } else {
                    model.setItm_name(list.get(i).getArabicName());
                }

                if (list.get(i).getStockquantity().equals("0")) {
                    model.setCaseQty("0");
                    model.setPieceQty("0");
                } else {
//                    if (RouteItemsTableAdapter.getSpec(list.get(i).getCld_itm_id()).equals("Y") || RouteItemsTableAdapter.getSpec(list.get(i).getCld_itm_id()).equals("S")) {
                        int itemExist = TemporarySalesRequestTableAdapter.IsItemExistsInDbBatch(list.get(i).getCld_itm_id(), list.get(i).getTransType());


                        if (itemExist > 0) {

                            model.setCaseQty(TemporarySalesRequestTableAdapter.getHUomQty(list.get(i).getCld_itm_id(), list.get(i).getTransType()));
                            model.setPieceQty(TemporarySalesRequestTableAdapter.getLUomQty(list.get(i).getCld_itm_id(), list.get(i).getTransType()));
                        } else {
                            model.setCaseQty("0");
                            model.setPieceQty("0");
                        }

//                    }
//                    else {
//
//                        int itemExist = TemporarySalesRequestTableAdapter.IsItemExistsInDb(list.get(i).getCld_itm_id());
//
//                        if (itemExist > 0) {
//                            model.setCaseQty(TemporarySalesRequestTableAdapter.getHUomQty(list.get(i).getCld_itm_id(), list.get(i).getTransType()));
//                            model.setPieceQty(TemporarySalesRequestTableAdapter.getLUomQty(list.get(i).getCld_itm_id(), list.get(i).getTransType()));
//                        }
//                        else {
//                            int qty = Integer.parseInt(list.get(i).getStockquantity()) - SalesTransactionDetailTableAdapter.getTotalQtyByItemId(list.get(i).getCld_itm_id());
//
//                            String hupc = RouteItemsSelUOMTableAdapter.getUPC(list.get(i).getCld_itm_id(), list.get(i).getH_uom_id());
//                            String lupc = RouteItemsSelUOMTableAdapter.getUPC(list.get(i).getCld_itm_id(), list.get(i).getL_uom_id());
//                            String hQty = list.get(i).getOrdhqty();
//                            String lQty = list.get(i).getOrdhqty();
//
//                             int tot = Integer.parseInt(hupc) * Integer.parseInt(hQty) +
//                                     Integer.parseInt(lupc) * Integer.parseInt(lQty);
//                            if(qty>tot) {
//                                model.setCaseQty(list.get(i).getOrdhqty());
//                                model.setPieceQty(list.get(i).getOrdlqty());
//                            }
//                            else {
//                                ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
//                                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(
//                                        list.get(i).getCld_itm_id()));
//
//                                String hUomId = list.get(i).getH_uom_id();
//                                String lUomId = list.get(i).getL_uom_id();
//// Remove unwanted UOMs
//                                Iterator<SpinnerDataModelUOM> iterator = uomList.iterator();
//
//                                while (iterator.hasNext()) {
//                                    SpinnerDataModelUOM uom = iterator.next();
//
//                                    if (!uom.getUomID().equalsIgnoreCase(hUomId)
//                                            && !uom.getUomID().equalsIgnoreCase(lUomId)) {
//                                        iterator.remove(); // removes safely
//                                    }
//                                }
//                                String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(tot));
//                                int higheruomqty = Integer.parseInt(returnArrayH[1]);
//                                String HigherUOMname = returnArrayH[3];
//
//                                String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
//                                int hloweruomqty = Integer.parseInt(returnArrayL[1]);
//                                String LowerUOMname = returnArrayL[3];
//
//
//                                model.setCaseQty(String.valueOf(higheruomqty));
//                                model.setPieceQty(String.valueOf(hloweruomqty));
//
//                            }
//
//                        }
//                    }
                }
                model.setCsdelive(list.get(i).getOrdhqty());
                model.setPcdelive(list.get(i).getOrdlqty());
//                if (list.get(i).getSpec().equals("Y") || model.getSpec().equals("S")) {
                    model.setAssignHqty("0");
                    model.setAssignLqty("0");
//                } else {
//                    model.setAssignHqty(list.get(i).getOrdhqty());
//                    model.setAssignLqty(list.get(i).getOrdlqty());
//                }
                totalAssignment = Integer.parseInt(list.get(i).getOrdhqty()) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(list.get(i).getCld_itm_id(), list.get(i).getH_uom_id()))
                        + Integer.parseInt(list.get(i).getOrdlqty()) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(list.get(i).getCld_itm_id(), list.get(i).getL_uom_id()));
                String ordType = list.get(i).getTransType();
                if ("FG".equals(ordType)) {
                    model.setTrans_type("FG");
                } else {
                    model.setTrans_type("SL");
                }
                model.setCasePrice(list.get(i).getCasePrice());//RouteItemsSelUOMTableAdapter.getUomPrice(list.get(i).getCld_itm_id(), list.get(i).getH_uom_id()));
                model.setPiecePrice(list.get(i).getPiecePrice());//RouteItemsSelUOMTableAdapter.getUomPrice(list.get(i).getCld_itm_id(), list.get(i).getL_uom_id()));

                model.setUpc(list.get(i).getUpc());
                String enabled = list.get(i).getIsVat();

                model.setIsVatEnabled(enabled);
                int upc = 1;
                model.setWeighingItem(list.get(i).getWeighingItem());
                model.setStockqty(list.get(i).getStockquantity());

                {
                    int qty = Integer.parseInt(list.get(i).getStockquantity()) - SalesTransactionDetailTableAdapter.getTotalQtyByItemId(list.get(i).getCld_itm_id());
//                int saleqty = Integer.parseInt(InvoiceDetailTableAdapter.GetFinalQty(list.get(i).getCld_itm_id(), "'FC','FG'"));
//                qty = qty - saleqty;

                    ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                    uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(list.get(i).getCld_itm_id()));

                    String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(qty));
                    int higheruomqty = Integer.parseInt(returnArrayH[1]);
                    String HigherUOMname = returnArrayH[3];

                    String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
                    int hloweruomqty = Integer.parseInt(returnArrayL[1]);
                    String LowerUOMname = returnArrayL[3];


                    model.setCaseVanStock(String.valueOf(higheruomqty));
                    model.setPieceVanStock(String.valueOf(hloweruomqty));
                    model.setHuomname(HigherUOMname);
                    model.setLuomname(LowerUOMname);
                    model.setApprovalReasonId("0");
                    model.setTotalpcs(String.valueOf(qty));
                }

                model.setCld_itm_id(list.get(i).getCld_itm_id());
                model.setCatID(list.get(i).getCatID());
                model.setSubCatID(list.get(i).getSubCatId());
                model.setPrd_image(list.get(i).getPrd_image());
                model.setSortOrder(Integer.parseInt("0"));
                model.setPriceChangeStatus("");
                model.setSelectedHigherUom(list.get(i).getH_uom_id());
                model.setSelectedLowerUom(list.get(i).getL_uom_id());
                model.setHigherUpc(RouteItemsSelUOMTableAdapter.getUPC(list.get(i).getCld_itm_id(), list.get(i).getH_uom_id()));
                model.setLowerUpc(RouteItemsSelUOMTableAdapter.getUPC(list.get(i).getCld_itm_id(), list.get(i).getL_uom_id()));
                model.setVatPercent(list.get(i).getVatPercent());

                double subtotalnew = (Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice())) +
                        (Double.parseDouble(model.getPieceQty()) * Double.parseDouble(model.getPiecePrice()));
                model.setSubtotal_od(String.valueOf(subtotalnew));
                Double discamtnew = (Double.parseDouble(model.getSubtotal_od()) * Double.parseDouble(list.get(i).getDiscperc()));
                model.setDiscount_od(String.valueOf(discamtnew));
                Double d = Double.parseDouble(list.get(i).getSubtotal_od()) + Double.parseDouble(list.get(i).getDiscount_od());
                model.setSubtotal_od(d.toString());
                model.setVatamount_od(list.get(i).getVatamount_od());
                model.setIs_mus_sell_item("N");
                model.setIs_promotion(list.get(i).getIs_promotion());
                if (PDApprovalStatusTableAdapter.getApprovalStatus(list.get(i).getCld_itm_id()).equals("")) {
                    model.setPartialDeliveryApprovalStatus("");
                } else {
                    model.setPartialDeliveryApprovalStatus(PDApprovalStatusTableAdapter.getApprovalStatus(list.get(i).getCld_itm_id()));
                }
                model.setApprovalReasonId(list.get(i).getRsn_id());
                model.setIsPartialDelivery("N");
                model.setIndex(i);
                model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(list.get(i).getCld_itm_id()));

                pomotionReview.add(model);
                confirm(model.getCaseQty(), model.getPieceQty(), i, "0");
            }
//            for (int i = 0; i < list.size(); i++) {
//                SalesDetailDataModel model = new SalesDetailDataModel();
//                model.setItmId(list.get(i).getCld_itm_id());
//                model.setSpec(RouteItemsTableAdapter.getSpec(list.get(i).getCld_itm_id()));
//                model.setItm_code(list.get(i).getItm_code());
//                if (languageManager.getLang().equals("en")) {
//                    model.setItm_name(list.get(i).getItm_name());
//                } else {
//                    model.setItm_name(list.get(i).getArabicName());
//                }
//
//                if (list.get(i).getStockquantity().equals("0")) {
//                    model.setCaseQty("0");
//                    model.setPieceQty("0");
//                } else {
//                    if (RouteItemsTableAdapter.getSpec(list.get(i).getCld_itm_id()).equals("Y") || RouteItemsTableAdapter.getSpec(list.get(i).getCld_itm_id()).equals("S")) {
//                        int itemExist = TemporarySalesRequestTableAdapter.IsItemExistsInDbBatch(list.get(i).getCld_itm_id(), list.get(i).getTransType());
//
//
//                        if (itemExist > 0) {
//
//                            model.setCaseQty(TemporarySalesRequestTableAdapter.getHUomQty(list.get(i).getCld_itm_id(), list.get(i).getTransType()));
//                            model.setPieceQty(TemporarySalesRequestTableAdapter.getLUomQty(list.get(i).getCld_itm_id(), list.get(i).getTransType()));
//                        } else {
//                            model.setCaseQty("0");
//                            model.setPieceQty("0");
//                        }
//
//                    } else {
//
//                        int itemExist = TemporarySalesRequestTableAdapter.IsItemExistsInDb(list.get(i).getCld_itm_id());
//
//                        if (itemExist > 0) {
//                            model.setCaseQty(TemporarySalesRequestTableAdapter.getHUomQty(list.get(i).getCld_itm_id(), list.get(i).getTransType()));
//                            model.setPieceQty(TemporarySalesRequestTableAdapter.getLUomQty(list.get(i).getCld_itm_id(), list.get(i).getTransType()));
//                        } else {
//                            model.setCaseQty("0");
//                            model.setPieceQty("0");
////                            model.setCaseQty(list.get(i).getSale_h_uom_qty());
////                            model.setPieceQty(list.get(i).getSale_l_uom_qty());
//                        }
//                    }
//
//                }
//                model.setCsdelive(list.get(i).getOrdhqty());
//                model.setPcdelive(list.get(i).getOrdlqty());
//                String ordType = list.get(i).getTransType();
//                if ("FG".equals(ordType)) {
//                    model.setTrans_type("FG");
//                } else {
//                    model.setTrans_type("SL");
//                }
//                model.setCasePrice(list.get(i).getCasePrice());//RouteItemsSelUOMTableAdapter.getUomPrice(list.get(i).getCld_itm_id(), list.get(i).getH_uom_id()));
//                model.setPiecePrice(list.get(i).getPiecePrice());//RouteItemsSelUOMTableAdapter.getUomPrice(list.get(i).getCld_itm_id(), list.get(i).getL_uom_id()));
//
//                model.setUpc(list.get(i).getUpc());
//                String enabled = list.get(i).getIsVat();
//
//                model.setIsVatEnabled(enabled);
//                int upc = 1;
//                model.setWeighingItem(list.get(i).getWeighingItem());
//                model.setStockqty(list.get(i).getStockquantity());
//
//                if (list.get(i).getWeighingItem().equals("Y")) {
//                    double qty = Double.parseDouble(list.get(i).getStockquantity());
//                    double saleqty = Double.parseDouble(InvoiceDetailTableAdapter.GetFinalQty(list.get(i).getCld_itm_id(), "'FC','FG'"));
//                    qty = qty - saleqty;
//
//                    ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
//                    uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(list.get(i).getCld_itm_id()));
//
//                    String[] returnArrayH = getQtyDistributionDb(uomList, String.valueOf(qty));
//                    double higheruomqty = Double.parseDouble(returnArrayH[1]);
//                    String HigherUOMname = returnArrayH[3];
//
//                    String[] returnArrayL = getLQtyDistributionDb(uomList, returnArrayH[2]);
//                    double hloweruomqty = Double.parseDouble(returnArrayL[1]);
//                    String LowerUOMname = returnArrayL[3];
//
//
//                    model.setCaseVanStock(String.valueOf(higheruomqty));
//                    model.setPieceVanStock(String.valueOf(hloweruomqty));
//                    model.setHuomname(HigherUOMname);
//                    model.setLuomname(LowerUOMname);
//                    model.setApprovalReasonId("0");
//                    model.setTotalpcs(String.valueOf(qty));
//                } else {
//                    int qty = Integer.parseInt(list.get(i).getStockquantity());
//                    int saleqty = Integer.parseInt(InvoiceDetailTableAdapter.GetFinalQty(list.get(i).getCld_itm_id(), "'FC','FG'"));
//                    qty = qty - saleqty;
//
//                    ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
//                    uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(list.get(i).getCld_itm_id()));
//
//                    String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(qty));
//                    int higheruomqty = Integer.parseInt(returnArrayH[1]);
//                    String HigherUOMname = returnArrayH[3];
//
//                    String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
//                    int hloweruomqty = Integer.parseInt(returnArrayL[1]);
//                    String LowerUOMname = returnArrayL[3];
//
//
//                    model.setCaseVanStock(String.valueOf(higheruomqty));
//                    model.setPieceVanStock(String.valueOf(hloweruomqty));
//                    model.setHuomname(HigherUOMname);
//                    model.setLuomname(LowerUOMname);
//                    model.setApprovalReasonId("0");
//                    model.setTotalpcs(String.valueOf(qty));
//                }
//
//                model.setCld_itm_id(list.get(i).getCld_itm_id());
//                model.setCatID(list.get(i).getCatID());
//                model.setSubCatID(list.get(i).getSubCatId());
//                model.setPrd_image(list.get(i).getPrd_image());
//                model.setSortOrder(Integer.parseInt("0"));
//                model.setPriceChangeStatus("");
//                model.setSelectedHigherUom(list.get(i).getH_uom_id());
//                model.setSelectedLowerUom(list.get(i).getL_uom_id());
//                model.setHigherUpc(RouteItemsSelUOMTableAdapter.getUPC(list.get(i).getCld_itm_id(), list.get(i).getH_uom_id()));
//                model.setLowerUpc(RouteItemsSelUOMTableAdapter.getUPC(list.get(i).getCld_itm_id(), list.get(i).getL_uom_id()));
//                model.setVatPercent(list.get(i).getVatPercent());
//
//                double subtotalnew = (Double.parseDouble(model.getCaseQty()) * Double.parseDouble(model.getCasePrice())) +
//                        (Double.parseDouble(model.getPieceQty()) * Double.parseDouble(model.getPiecePrice()));
//                model.setSubtotal_od(String.valueOf(subtotalnew));
//                Double discamtnew = (Double.parseDouble(model.getSubtotal_od()) * Double.parseDouble(list.get(i).getDiscperc()));
//                model.setDiscount_od(String.valueOf(discamtnew));
//                Double d = Double.parseDouble(list.get(i).getSubtotal_od()) + Double.parseDouble(list.get(i).getDiscount_od());
//                model.setSubtotal_od(d.toString());
//                model.setVatamount_od(list.get(i).getVatamount_od());
//                model.setIs_mus_sell_item("N");
//                model.setIs_promotion(list.get(i).getIs_promotion());
//                if (PDApprovalStatusTableAdapter.getApprovalStatus(list.get(i).getCld_itm_id()).equals("")) {
//                    model.setPartialDeliveryApprovalStatus("");
//                } else {
//                    model.setPartialDeliveryApprovalStatus(PDApprovalStatusTableAdapter.getApprovalStatus(list.get(i).getCld_itm_id()));
//                }
//                model.setApprovalReasonId(list.get(i).getRsn_id());
//                model.setIsPartialDelivery("N");
//                model.setIndex(i);
//                pomotionReview.add(model);
//            }
            if (promotionReviewFgDelAdapter == null) {
                promotionReviewFgDelAdapter = new PromotionReviewFgDelAdapter(this, pomotionReview, isPage);
                rvPromotionList.setAdapter(promotionReviewFgDelAdapter);
            } else {
                promotionReviewFgDelAdapter.notifyDataSetChanged();
            }
         //   promotionReviewFgDelAdapter.notifyDataSetChanged();

            maxallowedqty.setText(getResources().getString(R.string.max_allowed_qty) + " " + String.valueOf(totalAssignment));
        }
//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
//        }

    }


    private void cast() {
        try {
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


            cvContinue = findViewById(R.id.cv_continue_promotion_review);
            rvPromotionList = findViewById(R.id.rv_promotion_review);
            maxallowedqty = findViewById(R.id.maxAllowedQty);

            new DismissKeyboard(this, findViewById(R.id.rl_promotion_review));
            languageManager = new LanguageManager(this);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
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
                .isCancelable(false)
                .show();
    }

    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.Applied_Promotions));
    }

    private void initCustomerRecyclerView() {
        try {
            rvPromotionList.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
            promotionReviewFgDelAdapter = new PromotionReviewFgDelAdapter(this, pomotionReview, isPage);
            rvPromotionList.setAdapter(promotionReviewFgDelAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void clearData() {
        pomotionReview.clear();
        promotionReviewFgDelAdapter.notifyDataSetChanged();
    }

    @Override
    public void onBackPressed() {
        SalesTransactionDetailTableAdapter.deletetrxndetail();
        TemporarySalesRequestTableAdapter.deleteFGSalesRequestTable();
        Intent intent = new Intent(PromotionReviewFgDelActivity.this, SalesDeliveryActivity.class);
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
    }



    private void listeners() {
        try {
            rlBack.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    SalesTransactionDetailTableAdapter.deletetrxndetail();
                    TemporarySalesRequestTableAdapter.deleteFGSalesRequestTable();
                    Intent intent = new Intent(PromotionReviewFgDelActivity.this, SalesDeliveryActivity.class);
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
                }
            });
            cvContinue.setOnClickListener(view -> {
                String totSelected =TemporarySalesRequestTableAdapter.DelFgQty();
                String Status = CustomerTableAdapter.getPartialFG_DelStatus(customer_id);
                Log.d("statusFD",Status);
                if (Status.equals("Y")){
                    int tot = Integer.parseInt(total_Fg);
                    int balance = tot - Integer.parseInt(totSelected);
                    DeliveryStatusTableAdapter.updateFgQty(salID ,String.valueOf(balance));
                    cvContinue();
                }
               else if (Status.equals("N")&&total_Fg.equals(totSelected)){
                    DeliveryStatusTableAdapter.updateFgQty(salID ,String.valueOf("0"));
                cvContinue();
               }
                else if (Status.equals("N") && !total_Fg.equals(totSelected))
                    showAlertDialog(getResources().getString(R.string.alert), "Order quantity cannot be modified. Please ensure the delivery quantity matches the ordered quantity to continue.", getResources().getString(R.string.ok), "", "");

            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }


    public void cvContinue()
    {
        try {
            if (Integer.parseInt(String.valueOf(headerkey)) > 0) {
                pomotionReview.clear();
                pomotionReview = TemporarySalesRequestTableAdapter.getNewCollectionDetailsToSubmitForfG();//customer_id, payment_type);
                ArrayList<SalesDetailDataModel> model = new ArrayList<>();
//
                for (int i = 0; i < pomotionReview.size(); i++) {
                    if (!((pomotionReview.get(i).getCaseQty().equals("0")) & (pomotionReview.get(i).getPieceQty().equals("0")))) {
                        SalesDetailDataModel list = new SalesDetailDataModel();
                        list.setCld_clr_id(String.valueOf(headerkey));
                        list.setCld_itm_id(pomotionReview.get(i).getCld_itm_id());
                        list.setTransactionType(pomotionReview.get(i).getTrans_type());//SL for sales
                        list.setH_uom_price(pomotionReview.get(i).getCasePrice());
                        list.setL_uom_price(pomotionReview.get(i).getPiecePrice());
                        list.setH_uom_qty(pomotionReview.get(i).getCaseQty());
                        list.setL_uom_qty(pomotionReview.get(i).getPieceQty());
                        list.setH_uom_ord_qty(pomotionReview.get(i).getL_uom_ord_qty());
                        list.setL_uom_ord_qty(pomotionReview.get(i).getL_uom_ord_qty());
                        list.setH_uom_id(pomotionReview.get(i).getSelectedHigherUom());
                        list.setL_uom_id(pomotionReview.get(i).getSelectedLowerUom());
                        list.setH_uom_upc(pomotionReview.get(i).getHigherUpc());
                        list.setL_uom_upc(pomotionReview.get(i).getLowerUpc());
                        list.setElgretcaseQty("0");
                        list.setElgretpieceQty("0");
                        list.setLineTotal("0");
                        list.setOdd_TotalQty(pomotionReview.get(i).getOdd_TotalQty());
                        list.setDiscount_od(pomotionReview.get(i).getDiscount_od());
                        list.setDiscount(pomotionReview.get(i).getDiscount_od());
                        list.setRet_Invoice_No("0");
                        list.setHigherSpclPriceId("0");
                        list.setLowerSpclPriceId("0");

                        list.setRsn_id(pomotionReview.get(i).getApprovalReasonId());
                        String enabled = CustomerTableAdapter.getVatEnabled(customer_id);
                        if (enabled.equals("Y")) {
                            list.setVatPercent(pomotionReview.get(i).getVatPercent());
                        } else {
                            list.setVatPercent("0.00");
                        }
                        list.setWeighingItem(pomotionReview.get(i).getWeighingItem());
                        list.setUpc(pomotionReview.get(i).getUpc());
                        model.add(list);
                    }
                }

                if (isPage.equals("orderDelivery")) {
                    SalesTransactionDetailTableAdapter.insertAllSalesDeliveryDetails(model);
                } else {
                    SalesTransactionDetailTableAdapter.insertAllSalesDetails(model);
                }


                Intent intent = new Intent(PromotionReviewFgDelActivity.this, InvoiceSummaryActivity.class);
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
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }


    }
    public void RecalculateSalesOrder()
    {
        try {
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



    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("share")) {
            Toast.makeText(this, getResources().getString(R.string.Order_Request_added_successfully), Toast.LENGTH_SHORT).show();
            finish();
        }
        if (String.valueOf(tag).equals("fgexemption")) {
            //return true;
        }
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }




    public boolean hasDecimal(double value) {
        return value % 1 != 0;
    }

//    @Override
//    public void PlusPressed(int pos) {
//        try {
//            int totq = 0;
//            double value = 0.00;
//            for (int i = 0; i < pomotionReview.size(); i++) {
//                int csQty = Integer.parseInt(pomotionReview.get(i).getAssignHqty());
//                int pcQty = Integer.parseInt(pomotionReview.get(i).getAssignLqty());
//                int huomupc = Integer.parseInt(pomotionReview.get(i).getHigherUpc());
//                int luomupc = Integer.parseInt(pomotionReview.get(i).getLowerUpc());
//                totq = totq + (csQty * huomupc + pcQty * luomupc);
//                //   value=value+Double.parseDouble(pomotionReview.get(i).getAssignHqty())*Double.parseDouble(pomotionReview.get(i).getCaseprice())+Double.parseDouble(pomotionReview.get(i).getAssPieceQty())*Double.parseDouble(pomotionReview.get(i).getPieceprice());
//
//            }
////        try {
//
//
//            int bal = Integer.parseInt(tvmaxAllowedtotalQtyinpcs.getText().toString()) - totq;
//            tvMaxAllowQty.setText(String.valueOf(bal));
//
//            tvmaxAllowedtotalQtyinpcsnew.setText(getResources().getString(R.string.Bal) + ": " + bal + "  (" + totq + "/" + String.valueOf(tvmaxAllowedtotalQtyinpcs.getText().toString()) + " " + RouteItemsSelUOMTableAdapter.getMinUomcode(pomotionReview.get(pos).getItm_code()) + " " + getResources().getString(R.string.selected_new) + ")");
//        }
//        catch (Exception ex) {
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
//        }
//    }
@Override
public void PlusPressed(int pos) {
    try {
//        pomotionReview.get(pos).setCaseQty(hQty);
//        pomotionReview.get(pos).setPieceQty(lQty);
//        pomotionReview.get(pos).setApprovalReasonId(reasonId);
        //promotionReviewFgDelAdapter.notifyItemChanged(pos);


        int itemExist = TemporarySalesRequestTableAdapter.IsItemExistsInDbBatch(pomotionReview.get(pos).getCld_itm_id(), pomotionReview.get(pos).getTrans_type());
        ArrayList<SalesDetailDataModel> model = new ArrayList<>();
        if (itemExist > 0) {
            SalesDetailDataModel list = new SalesDetailDataModel();
            list.setCld_itm_id(pomotionReview.get(pos).getCld_itm_id());
            list.setH_uom_price(pomotionReview.get(pos).getCasePrice());
            list.setL_uom_price(pomotionReview.get(pos).getPiecePrice());
            list.setH_uom_qty(pomotionReview.get(pos).getCaseQty());
            list.setL_uom_qty(pomotionReview.get(pos).getPieceQty());
            list.setH_uom_ord_qty(pomotionReview.get(pos).getCsdelive());
            list.setL_uom_ord_qty(pomotionReview.get(pos).getPcdelive());
            list.setH_uom_id(pomotionReview.get(pos).getSelectedHigherUom());
            list.setL_uom_id(pomotionReview.get(pos).getSelectedLowerUom());
            list.setH_uom_upc(pomotionReview.get(pos).getHigherUpc());
            list.setL_uom_upc(pomotionReview.get(pos).getLowerUpc());
            list.setLineTotal(pomotionReview.get(pos).getLineTotal());

            if (pomotionReview.get(pos).getWeighingItem().equals("Y")) {
                double tot = Double.parseDouble(pomotionReview.get(pos).getHigherUpc()) * Double.parseDouble(pomotionReview.get(pos).getCaseQty()) +
                        Double.parseDouble(pomotionReview.get(pos).getLowerUpc()) * Double.parseDouble(pomotionReview.get(pos).getPieceQty());
                list.setOdd_TotalQty(String.valueOf(tot));
            } else {
                int tot = Integer.parseInt(pomotionReview.get(pos).getHigherUpc()) * Integer.parseInt(pomotionReview.get(pos).getCaseQty()) +
                        Integer.parseInt(pomotionReview.get(pos).getLowerUpc()) * Integer.parseInt(pomotionReview.get(pos).getPieceQty());
                list.setOdd_TotalQty(String.valueOf(tot));
            }
            list.setCatID(pomotionReview.get(pos).getCatID());
            list.setSubCatID(pomotionReview.get(pos).getSubCatID());
            list.setDiscount(pomotionReview.get(pos).getDiscount_od());
            list.setDiscount_od(pomotionReview.get(pos).getDiscount_od());
            if (pomotionReview.get(pos).getTrans_type().equals("FG"))
                list.setTransactionType("FG");
            else
                list.setTransactionType("SL");
            list.setTrans_type(pomotionReview.get(pos).getTrans_type());
            list.setApprovalReasonId(pomotionReview.get(pos).getApprovalReasonId());
            list.setIsVatEnabled(pomotionReview.get(pos).getIsVatEnabled());
            if (pomotionReview.get(pos).getIsVatEnabled().equals("Y")) {
                list.setVatPercent(pomotionReview.get(pos).getVatPercent());
            } else {
                list.setVatPercent("0.00");
            }
            list.setIs_mus_sell_item(pomotionReview.get(pos).getIs_mus_sell_item());
            list.setUpc(pomotionReview.get(pos).getUpc());
            list.setWeighingItem(pomotionReview.get(pos).getWeighingItem());
            model.add(list);
            TemporarySalesRequestTableAdapter.insertAllTempSalesRequestDelivery(model);
        }
//        else if(Integer.parseInt(sales_details.get(pos).getCaseQty())>0 || Integer.parseInt(sales_details.get(pos).getPieceQty())>0) {
        else if ((!pomotionReview.get(pos).getWeighingItem().equalsIgnoreCase("Y") &&
                (Integer.parseInt(pomotionReview.get(pos).getCaseQty()) > 0 || Integer.parseInt(pomotionReview.get(pos).getPieceQty()) > 0)) || (pomotionReview.get(pos).getWeighingItem().equalsIgnoreCase("Y")
                && (Double.parseDouble(pomotionReview.get(pos).getCaseQty()) > 0
                || Double.parseDouble(pomotionReview.get(pos).getPieceQty()) > 0))) {
            SalesDetailDataModel list = new SalesDetailDataModel();
            list.setCld_itm_id(pomotionReview.get(pos).getCld_itm_id());
            list.setH_uom_price(pomotionReview.get(pos).getCasePrice());
            list.setL_uom_price(pomotionReview.get(pos).getPiecePrice());
            list.setH_uom_qty(pomotionReview.get(pos).getCaseQty());
            list.setL_uom_qty(pomotionReview.get(pos).getPieceQty());
            list.setH_uom_ord_qty(pomotionReview.get(pos).getCsdelive());
            list.setL_uom_ord_qty(pomotionReview.get(pos).getPcdelive());
            list.setH_uom_id(pomotionReview.get(pos).getSelectedHigherUom());
            list.setL_uom_id(pomotionReview.get(pos).getSelectedLowerUom());
            list.setH_uom_upc(pomotionReview.get(pos).getHigherUpc());
            list.setL_uom_upc(pomotionReview.get(pos).getLowerUpc());
            list.setLineTotal(pomotionReview.get(pos).getLineTotal());
            if (pomotionReview.get(pos).getWeighingItem().equals("Y")) {
                double tot = Double.parseDouble(pomotionReview.get(pos).getHigherUpc()) * Double.parseDouble(pomotionReview.get(pos).getCaseQty()) +
                        Double.parseDouble(pomotionReview.get(pos).getLowerUpc()) * Double.parseDouble(pomotionReview.get(pos).getPieceQty());
                list.setOdd_TotalQty(String.valueOf(tot));
            } else {
                int tot = Integer.parseInt(pomotionReview.get(pos).getHigherUpc()) * Integer.parseInt(pomotionReview.get(pos).getCaseQty()) +
                        Integer.parseInt(pomotionReview.get(pos).getLowerUpc()) * Integer.parseInt(pomotionReview.get(pos).getPieceQty());
                list.setOdd_TotalQty(String.valueOf(tot));
            }


            list.setCatID(pomotionReview.get(pos).getCatID());
            list.setSubCatID(pomotionReview.get(pos).getSubCatID());
            // list.setDiscount("0.00");
            list.setDiscount(pomotionReview.get(pos).getDiscount_od());
            list.setDiscount_od(pomotionReview.get(pos).getDiscount_od());
            if (pomotionReview.get(pos).getTrans_type().equals("FG"))
                list.setTransactionType("FG");
            else
                list.setTransactionType("SL");
            list.setTrans_type(pomotionReview.get(pos).getTrans_type());
            list.setIsVatEnabled(pomotionReview.get(pos).getIsVatEnabled());
            list.setApprovalReasonId(pomotionReview.get(pos).getApprovalReasonId());
            if (pomotionReview.get(pos).getIsVatEnabled().equals("Y")) {
                list.setVatPercent(pomotionReview.get(pos).getVatPercent());
            } else {
                list.setVatPercent("0.00");
            }

            list.setUpc(pomotionReview.get(pos).getUpc());
            list.setIs_mus_sell_item(pomotionReview.get(pos).getIs_mus_sell_item());
            list.setWeighingItem(pomotionReview.get(pos).getWeighingItem());

            model.add(list);
            TemporarySalesRequestTableAdapter.insertAllTempSalesRequestDelivery(model);

//        }
//        if (isPage.equals("orderDelivery")) {
//            priceCalculation_OD();
//        } else {
//            priceCalculation();
//        }
//        setButton();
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
    public void confirm(String hQty, String lQty, int pos,String reasonId) {
        try {
            pomotionReview.get(pos).setCaseQty(hQty);
            pomotionReview.get(pos).setPieceQty(lQty);
            pomotionReview.get(pos).setApprovalReasonId(reasonId);
            //promotionReviewFgDelAdapter.notifyItemChanged(pos);


            int itemExist = TemporarySalesRequestTableAdapter.IsItemExistsInDbBatch(pomotionReview.get(pos).getCld_itm_id(), pomotionReview.get(pos).getTrans_type());
            ArrayList<SalesDetailDataModel> model = new ArrayList<>();
            if (itemExist > 0) {
                SalesDetailDataModel list = new SalesDetailDataModel();
                list.setCld_itm_id(pomotionReview.get(pos).getCld_itm_id());
                list.setH_uom_price(pomotionReview.get(pos).getCasePrice());
                list.setL_uom_price(pomotionReview.get(pos).getPiecePrice());
                list.setH_uom_qty(pomotionReview.get(pos).getCaseQty());
                list.setL_uom_qty(pomotionReview.get(pos).getPieceQty());
                list.setH_uom_ord_qty(pomotionReview.get(pos).getCsdelive());
                list.setL_uom_ord_qty(pomotionReview.get(pos).getPcdelive());
                list.setH_uom_id(pomotionReview.get(pos).getSelectedHigherUom());
                list.setL_uom_id(pomotionReview.get(pos).getSelectedLowerUom());
                list.setH_uom_upc(pomotionReview.get(pos).getHigherUpc());
                list.setL_uom_upc(pomotionReview.get(pos).getLowerUpc());
                list.setLineTotal(pomotionReview.get(pos).getLineTotal());

                if (pomotionReview.get(pos).getWeighingItem().equals("Y")) {
                    double tot = Double.parseDouble(pomotionReview.get(pos).getHigherUpc()) * Double.parseDouble(hQty) +
                            Double.parseDouble(pomotionReview.get(pos).getLowerUpc()) * Double.parseDouble(lQty);
                    list.setOdd_TotalQty(String.valueOf(tot));
                } else {
                    int tot = Integer.parseInt(pomotionReview.get(pos).getHigherUpc()) * Integer.parseInt(hQty) +
                            Integer.parseInt(pomotionReview.get(pos).getLowerUpc()) * Integer.parseInt(lQty);
                    list.setOdd_TotalQty(String.valueOf(tot));
                }
                list.setCatID(pomotionReview.get(pos).getCatID());
                list.setSubCatID(pomotionReview.get(pos).getSubCatID());
                list.setDiscount(pomotionReview.get(pos).getDiscount_od());
                list.setDiscount_od(pomotionReview.get(pos).getDiscount_od());
                if (pomotionReview.get(pos).getTrans_type().equals("FG"))
                    list.setTransactionType("FG");
                else
                    list.setTransactionType("SL");
                list.setTrans_type(pomotionReview.get(pos).getTrans_type());
                list.setApprovalReasonId(pomotionReview.get(pos).getApprovalReasonId());
                list.setIsVatEnabled(pomotionReview.get(pos).getIsVatEnabled());
                if (pomotionReview.get(pos).getIsVatEnabled().equals("Y")) {
                    list.setVatPercent(pomotionReview.get(pos).getVatPercent());
                } else {
                    list.setVatPercent("0.00");
                }
                list.setIs_mus_sell_item(pomotionReview.get(pos).getIs_mus_sell_item());
                list.setUpc(pomotionReview.get(pos).getUpc());
                list.setWeighingItem(pomotionReview.get(pos).getWeighingItem());
                model.add(list);
                TemporarySalesRequestTableAdapter.insertAllTempSalesRequestDelivery(model);
            }
//        else if(Integer.parseInt(sales_details.get(pos).getCaseQty())>0 || Integer.parseInt(sales_details.get(pos).getPieceQty())>0) {
            else if ((!pomotionReview.get(pos).getWeighingItem().equalsIgnoreCase("Y") &&
                    (Integer.parseInt(pomotionReview.get(pos).getCaseQty()) > 0 || Integer.parseInt(pomotionReview.get(pos).getPieceQty()) > 0)) || (pomotionReview.get(pos).getWeighingItem().equalsIgnoreCase("Y")
                    && (Double.parseDouble(pomotionReview.get(pos).getCaseQty()) > 0
                    || Double.parseDouble(pomotionReview.get(pos).getPieceQty()) > 0))) {
                SalesDetailDataModel list = new SalesDetailDataModel();
                list.setCld_itm_id(pomotionReview.get(pos).getCld_itm_id());
                list.setH_uom_price(pomotionReview.get(pos).getCasePrice());
                list.setL_uom_price(pomotionReview.get(pos).getPiecePrice());
                list.setH_uom_qty(pomotionReview.get(pos).getCaseQty());
                list.setL_uom_qty(pomotionReview.get(pos).getPieceQty());
                list.setH_uom_ord_qty(pomotionReview.get(pos).getCsdelive());
                list.setL_uom_ord_qty(pomotionReview.get(pos).getPcdelive());
                list.setH_uom_id(pomotionReview.get(pos).getSelectedHigherUom());
                list.setL_uom_id(pomotionReview.get(pos).getSelectedLowerUom());
                list.setH_uom_upc(pomotionReview.get(pos).getHigherUpc());
                list.setL_uom_upc(pomotionReview.get(pos).getLowerUpc());
                list.setLineTotal(pomotionReview.get(pos).getLineTotal());
                if (pomotionReview.get(pos).getWeighingItem().equals("Y")) {
                    double tot = Double.parseDouble(pomotionReview.get(pos).getHigherUpc()) * Double.parseDouble(hQty) +
                            Double.parseDouble(pomotionReview.get(pos).getLowerUpc()) * Double.parseDouble(lQty);
                    list.setOdd_TotalQty(String.valueOf(tot));
                } else {
                    int tot = Integer.parseInt(pomotionReview.get(pos).getHigherUpc()) * Integer.parseInt(hQty) +
                            Integer.parseInt(pomotionReview.get(pos).getLowerUpc()) * Integer.parseInt(lQty);
                    list.setOdd_TotalQty(String.valueOf(tot));
                }

                list.setCatID(pomotionReview.get(pos).getCatID());
                list.setSubCatID(pomotionReview.get(pos).getSubCatID());
                // list.setDiscount("0.00");
                list.setDiscount(pomotionReview.get(pos).getDiscount_od());
                list.setDiscount_od(pomotionReview.get(pos).getDiscount_od());
                if (pomotionReview.get(pos).getTrans_type().equals("FG"))
                    list.setTransactionType("FG");
                else
                    list.setTransactionType("SL");
                list.setTrans_type(pomotionReview.get(pos).getTrans_type());
                list.setIsVatEnabled(pomotionReview.get(pos).getIsVatEnabled());
                list.setApprovalReasonId(pomotionReview.get(pos).getApprovalReasonId());
                if (pomotionReview.get(pos).getIsVatEnabled().equals("Y")) {
                    list.setVatPercent(pomotionReview.get(pos).getVatPercent());
                } else {
                    list.setVatPercent("0.00");
                }

                list.setUpc(pomotionReview.get(pos).getUpc());
                list.setIs_mus_sell_item(pomotionReview.get(pos).getIs_mus_sell_item());
                list.setWeighingItem(pomotionReview.get(pos).getWeighingItem());

                model.add(list);
                TemporarySalesRequestTableAdapter.insertAllTempSalesRequestDelivery(model);

//        }
//        if (isPage.equals("orderDelivery")) {
//            priceCalculation_OD();
//        } else {
//            priceCalculation();
//        }
//        setButton();
            }
            promotionReviewFgDelAdapter.notifyItemChanged(pos);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }
    public void confirmFG(String hQty, String lQty, int pos,String reasonId) {
        try {
            pomotionReview.get(pos).setCaseQty(hQty);
            pomotionReview.get(pos).setPieceQty(lQty);
            pomotionReview.get(pos).setApprovalReasonId(reasonId);
            int itemExist = TemporarySalesRequestTableAdapter.IsItemExistsInDbBatch(pomotionReview.get(pos).getCld_itm_id(), pomotionReview.get(pos).getTrans_type());
            ArrayList<SalesDetailDataModel> model = new ArrayList<>();
            if (itemExist > 0) {
                SalesDetailDataModel list = new SalesDetailDataModel();
                list.setCld_itm_id(pomotionReview.get(pos).getCld_itm_id());
                list.setH_uom_price(pomotionReview.get(pos).getCasePrice());
                list.setL_uom_price(pomotionReview.get(pos).getPiecePrice());
                list.setH_uom_qty(pomotionReview.get(pos).getCaseQty());
                list.setL_uom_qty(pomotionReview.get(pos).getPieceQty());
                list.setH_uom_ord_qty(pomotionReview.get(pos).getCsdelive());
                list.setL_uom_ord_qty(pomotionReview.get(pos).getPcdelive());
                list.setH_uom_id(pomotionReview.get(pos).getSelectedHigherUom());
                list.setL_uom_id(pomotionReview.get(pos).getSelectedLowerUom());
                list.setH_uom_upc(pomotionReview.get(pos).getHigherUpc());
                list.setL_uom_upc(pomotionReview.get(pos).getLowerUpc());
                list.setLineTotal(pomotionReview.get(pos).getLineTotal());

                if (pomotionReview.get(pos).getWeighingItem().equals("Y")) {
                    double tot = Double.parseDouble(pomotionReview.get(pos).getHigherUpc()) * Double.parseDouble(hQty) +
                            Double.parseDouble(pomotionReview.get(pos).getLowerUpc()) * Double.parseDouble(lQty);
                    list.setOdd_TotalQty(String.valueOf(tot));
                } else {
                    int tot = Integer.parseInt(pomotionReview.get(pos).getHigherUpc()) * Integer.parseInt(hQty) +
                            Integer.parseInt(pomotionReview.get(pos).getLowerUpc()) * Integer.parseInt(lQty);
                    list.setOdd_TotalQty(String.valueOf(tot));
                }
                list.setCatID(pomotionReview.get(pos).getCatID());
                list.setSubCatID(pomotionReview.get(pos).getSubCatID());
                list.setDiscount(pomotionReview.get(pos).getDiscount_od());
                list.setDiscount_od(pomotionReview.get(pos).getDiscount_od());
                if (pomotionReview.get(pos).getTrans_type().equals("FG"))
                    list.setTransactionType("FG");
                else
                    list.setTransactionType("SL");
                list.setTrans_type(pomotionReview.get(pos).getTrans_type());
                list.setApprovalReasonId(pomotionReview.get(pos).getApprovalReasonId());
                list.setIsVatEnabled(pomotionReview.get(pos).getIsVatEnabled());
                if (pomotionReview.get(pos).getIsVatEnabled().equals("Y")) {
                    list.setVatPercent(pomotionReview.get(pos).getVatPercent());
                } else {
                    list.setVatPercent("0.00");
                }
                list.setIs_mus_sell_item(pomotionReview.get(pos).getIs_mus_sell_item());
                list.setUpc(pomotionReview.get(pos).getUpc());
                list.setWeighingItem(pomotionReview.get(pos).getWeighingItem());
                model.add(list);
                TemporarySalesRequestTableAdapter.insertAllTempSalesRequestDelivery(model);
            }
//        else if(Integer.parseInt(sales_details.get(pos).getCaseQty())>0 || Integer.parseInt(sales_details.get(pos).getPieceQty())>0) {
            else if ((!pomotionReview.get(pos).getWeighingItem().equalsIgnoreCase("Y") &&
                    (Integer.parseInt(pomotionReview.get(pos).getCaseQty()) > 0 || Integer.parseInt(pomotionReview.get(pos).getPieceQty()) > 0)) || (pomotionReview.get(pos).getWeighingItem().equalsIgnoreCase("Y")
                    && (Double.parseDouble(pomotionReview.get(pos).getCaseQty()) > 0
                    || Double.parseDouble(pomotionReview.get(pos).getPieceQty()) > 0))) {
                SalesDetailDataModel list = new SalesDetailDataModel();
                list.setCld_itm_id(pomotionReview.get(pos).getCld_itm_id());
                list.setH_uom_price(pomotionReview.get(pos).getCasePrice());
                list.setL_uom_price(pomotionReview.get(pos).getPiecePrice());
                list.setH_uom_qty(pomotionReview.get(pos).getCaseQty());
                list.setL_uom_qty(pomotionReview.get(pos).getPieceQty());
                list.setH_uom_ord_qty(pomotionReview.get(pos).getCsdelive());
                list.setL_uom_ord_qty(pomotionReview.get(pos).getPcdelive());
                list.setH_uom_id(pomotionReview.get(pos).getSelectedHigherUom());
                list.setL_uom_id(pomotionReview.get(pos).getSelectedLowerUom());
                list.setH_uom_upc(pomotionReview.get(pos).getHigherUpc());
                list.setL_uom_upc(pomotionReview.get(pos).getLowerUpc());
                list.setLineTotal(pomotionReview.get(pos).getLineTotal());
                if (pomotionReview.get(pos).getWeighingItem().equals("Y")) {
                    double tot = Double.parseDouble(pomotionReview.get(pos).getHigherUpc()) * Double.parseDouble(hQty) +
                            Double.parseDouble(pomotionReview.get(pos).getLowerUpc()) * Double.parseDouble(lQty);
                    list.setOdd_TotalQty(String.valueOf(tot));
                } else {
                    int tot = Integer.parseInt(pomotionReview.get(pos).getHigherUpc()) * Integer.parseInt(hQty) +
                            Integer.parseInt(pomotionReview.get(pos).getLowerUpc()) * Integer.parseInt(lQty);
                    list.setOdd_TotalQty(String.valueOf(tot));
                }

                list.setCatID(pomotionReview.get(pos).getCatID());
                list.setSubCatID(pomotionReview.get(pos).getSubCatID());
                // list.setDiscount("0.00");
                list.setDiscount(pomotionReview.get(pos).getDiscount_od());
                list.setDiscount_od(pomotionReview.get(pos).getDiscount_od());
                if (pomotionReview.get(pos).getTrans_type().equals("FG"))
                    list.setTransactionType("FG");
                else
                    list.setTransactionType("SL");
                list.setTrans_type(pomotionReview.get(pos).getTrans_type());
                list.setIsVatEnabled(pomotionReview.get(pos).getIsVatEnabled());
                list.setApprovalReasonId(pomotionReview.get(pos).getApprovalReasonId());
                if (pomotionReview.get(pos).getIsVatEnabled().equals("Y")) {
                    list.setVatPercent(pomotionReview.get(pos).getVatPercent());
                } else {
                    list.setVatPercent("0.00");
                }

                list.setUpc(pomotionReview.get(pos).getUpc());
                list.setIs_mus_sell_item(pomotionReview.get(pos).getIs_mus_sell_item());
                list.setWeighingItem(pomotionReview.get(pos).getWeighingItem());

                model.add(list);
                TemporarySalesRequestTableAdapter.insertAllTempSalesRequestDelivery(model);

//        }
//        if (isPage.equals("orderDelivery")) {
//            priceCalculation_OD();
//        } else {
//            priceCalculation();
//        }
//        setButton();
            }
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
        try {
            if (requestCode == 1) {
                if (resultCode == RESULT_OK) {

                    String Huom, HuomVal, Luom, LuomVal, reasonId, calType, HQty, LQty;
                    String Index;
                    Huom = data.getStringExtra("Huom");
                    HuomVal = data.getStringExtra("HuomVal");
                    Luom = data.getStringExtra("Luom");
                    LuomVal = data.getStringExtra("LuomVal");
                    Index = data.getStringExtra("Index");
                    reasonId = data.getStringExtra("reason");
                    calType = data.getStringExtra("calType");
                    if (HuomVal.equals("")) {
                        HQty = "0";
                    } else {
                        HQty = HuomVal;
                    }

                    if (LuomVal.equals("")) {
                        LQty = "0";
                    } else {
                        LQty = LuomVal;
                    }

                    batchConfirm1(HQty, LQty, Integer.parseInt(Index), reasonId, Huom, Luom, calType);
//                }
//                catch (Exception e){
//                    showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
//                }
                }
            } else {
                if (resultCode == RESULT_OK) {
                    //  try {

                    String Huom, HuomVal, Luom, LuomVal, reasonId, calType;
                    String Index;
                    Huom = data.getStringExtra("Huom");
                    HuomVal = data.getStringExtra("HuomVal");
                    Luom = data.getStringExtra("Luom");
                    LuomVal = data.getStringExtra("LuomVal");
                    Index = data.getStringExtra("Index");
                    reasonId = data.getStringExtra("reason");
                    calType = data.getStringExtra("calType");
                    batchConfirm(HuomVal, LuomVal, Integer.parseInt(Index), reasonId, Huom, Luom, calType);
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

    public void batchConfirm1(String hQty, String lQty, int pos,String reasonId,String hUom,String lUom,String calType) {
        try {

            ArrayList<SalesDetailDataModel> model = new ArrayList<>();
            SalesDetailDataModel list = new SalesDetailDataModel();
            list.setCld_itm_id(pomotionReview.get(pos).getCld_itm_id());
            list.setH_uom_price(pomotionReview.get(pos).getCasePrice());
            list.setL_uom_price(pomotionReview.get(pos).getPiecePrice());
            list.setH_uom_qty(hQty);
            list.setL_uom_qty(lQty);
            list.setH_uom_ord_qty(pomotionReview.get(pos).getCsdelive());
            list.setL_uom_ord_qty(pomotionReview.get(pos).getPcdelive());
            if (!reasonId.equals("0")) {
                list.setH_uom_id(pomotionReview.get(pos).getSelectedHigherUom());
                list.setL_uom_id(pomotionReview.get(pos).getSelectedLowerUom());
            } else {
                list.setH_uom_id(hUom);
                list.setL_uom_id(lUom);
            }
            list.setH_uom_upc(pomotionReview.get(pos).getHigherUpc());
            list.setL_uom_upc(pomotionReview.get(pos).getLowerUpc());
            list.setLineTotal(pomotionReview.get(pos).getLineTotal());
            if (pomotionReview.get(pos).getWeighingItem().equals("Y")) {
                double tot = Double.parseDouble(pomotionReview.get(pos).getHigherUpc()) * Double.parseDouble(hQty) +
                        Double.parseDouble(pomotionReview.get(pos).getLowerUpc()) * Double.parseDouble(lQty);
                list.setOdd_TotalQty(String.valueOf(tot));
            } else {
                int tot = Integer.parseInt(pomotionReview.get(pos).getHigherUpc()) * Integer.parseInt(hQty) +
                        Integer.parseInt(pomotionReview.get(pos).getLowerUpc()) * Integer.parseInt(lQty);
                list.setOdd_TotalQty(String.valueOf(tot));
            }

            list.setCatID(pomotionReview.get(pos).getCatID());
            list.setSubCatID(pomotionReview.get(pos).getSubCatID());
            list.setDiscount(pomotionReview.get(pos).getDiscount_od());
            list.setDiscount_od(pomotionReview.get(pos).getDiscount_od());
            if (pomotionReview.get(pos).getTrans_type().equals("FG"))
                list.setTransactionType("FG");
            else
                list.setTransactionType("SL");
            list.setIsVatEnabled(pomotionReview.get(pos).getIsVatEnabled());
            list.setApprovalReasonId(reasonId);
            if (pomotionReview.get(pos).getIsVatEnabled().equals("Y")) {
                list.setVatPercent(pomotionReview.get(pos).getVatPercent());
            } else {
                list.setVatPercent("0.00");
            }

            list.setUpc(pomotionReview.get(pos).getUpc());
            list.setIs_mus_sell_item(pomotionReview.get(pos).getIs_mus_sell_item());
            list.setTrans_type("FG");
            list.setWeighingItem(pomotionReview.get(pos).getWeighingItem());
            model.add(list);
            TemporarySalesRequestTableAdapter.insertAllTempSalesRequestDelivery(model);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    public void batchConfirm(String hQty, String lQty, int pos,String reasonId,String hUom,String lUom,String calType) {
        try {

            int itemExist = TemporarySalesRequestTableAdapter.IsItemExistsInDbBatch(pomotionReview.get(pos).getCld_itm_id(), pomotionReview.get(pos).getTrans_type());
            ArrayList<SalesDetailDataModel> model = new ArrayList<>();
            if (itemExist > 0) {
                SalesDetailDataModel list = new SalesDetailDataModel();
                list.setCld_itm_id(pomotionReview.get(pos).getCld_itm_id());
                list.setH_uom_price(pomotionReview.get(pos).getCasePrice());
                list.setL_uom_price(pomotionReview.get(pos).getPiecePrice());
                list.setH_uom_qty(hQty);
                list.setL_uom_qty(lQty);
                list.setH_uom_ord_qty(pomotionReview.get(pos).getCsdelive());
                list.setL_uom_ord_qty(pomotionReview.get(pos).getPcdelive());
                list.setTrans_type(calType);

                if (!reasonId.equals("0")) {
                    list.setH_uom_id(pomotionReview.get(pos).getSelectedHigherUom());
                    list.setL_uom_id(pomotionReview.get(pos).getSelectedLowerUom());
                } else {
                    list.setH_uom_id(hUom);
                    list.setL_uom_id(lUom);
                }
                list.setH_uom_upc(pomotionReview.get(pos).getHigherUpc());
                list.setL_uom_upc(pomotionReview.get(pos).getLowerUpc());
                list.setLineTotal(pomotionReview.get(pos).getLineTotal());
                if (pomotionReview.get(pos).getWeighingItem().equals("Y")) {
                    double tot = Double.parseDouble(pomotionReview.get(pos).getHigherUpc()) * Double.parseDouble(hQty) +
                            Double.parseDouble(pomotionReview.get(pos).getLowerUpc()) * Double.parseDouble(lQty);
                    list.setOdd_TotalQty(String.valueOf(tot));
                } else {
                    int tot = Integer.parseInt(pomotionReview.get(pos).getHigherUpc()) * Integer.parseInt(hQty) +
                            Integer.parseInt(pomotionReview.get(pos).getLowerUpc()) * Integer.parseInt(lQty);
                    list.setOdd_TotalQty(String.valueOf(tot));
                }

                list.setCatID(pomotionReview.get(pos).getCatID());
                list.setSubCatID(pomotionReview.get(pos).getSubCatID());
                // list.setDiscount("0.00");
                list.setDiscount(pomotionReview.get(pos).getDiscount_od());
                list.setDiscount_od(pomotionReview.get(pos).getDiscount_od());
                if (pomotionReview.get(pos).getTrans_type().equals("FG"))
                    list.setTransactionType("FG");
                else
                    list.setTransactionType("SL");
                list.setApprovalReasonId(reasonId);
                list.setIsVatEnabled(pomotionReview.get(pos).getIsVatEnabled());
                if (pomotionReview.get(pos).getIsVatEnabled().equals("Y")) {
                    list.setVatPercent(pomotionReview.get(pos).getVatPercent());
                } else {
                    list.setVatPercent("0.00");
                }
                list.setIs_mus_sell_item(pomotionReview.get(pos).getIs_mus_sell_item());
                list.setUpc(pomotionReview.get(pos).getUpc());
                list.setWeighingItem(pomotionReview.get(pos).getWeighingItem());
                model.add(list);
                TemporarySalesRequestTableAdapter.insertAllTempSalesRequestDelivery(model);
            } else if (RouteItemsTableAdapter.getSpec(pomotionReview.get(pos).getCld_itm_id()).equals("Y") || RouteItemsTableAdapter.getSpec(pomotionReview.get(pos).getCld_itm_id()).equals("S")) {
                SalesDetailDataModel list = new SalesDetailDataModel();
                list.setCld_itm_id(pomotionReview.get(pos).getCld_itm_id());
                list.setH_uom_price(pomotionReview.get(pos).getCasePrice());
                list.setL_uom_price(pomotionReview.get(pos).getPiecePrice());
                list.setH_uom_qty(hQty);
                list.setL_uom_qty(lQty);
                list.setH_uom_ord_qty(pomotionReview.get(pos).getCsdelive());
                list.setL_uom_ord_qty(pomotionReview.get(pos).getPcdelive());
                list.setTrans_type(calType);
                if (!reasonId.equals("0")) {
                    list.setH_uom_id(pomotionReview.get(pos).getSelectedHigherUom());
                    list.setL_uom_id(pomotionReview.get(pos).getSelectedLowerUom());
                } else {
                    list.setH_uom_id(hUom);
                    list.setL_uom_id(lUom);
                }
                list.setH_uom_upc(pomotionReview.get(pos).getHigherUpc());
                list.setL_uom_upc(pomotionReview.get(pos).getLowerUpc());
                list.setLineTotal(pomotionReview.get(pos).getLineTotal());
                if (pomotionReview.get(pos).getWeighingItem().equals("Y")) {
                    double tot = Double.parseDouble(pomotionReview.get(pos).getHigherUpc()) * Double.parseDouble(hQty) +
                            Double.parseDouble(pomotionReview.get(pos).getLowerUpc()) * Double.parseDouble(lQty);
                    list.setOdd_TotalQty(String.valueOf(tot));
                } else {
                    int tot = Integer.parseInt(pomotionReview.get(pos).getHigherUpc()) * Integer.parseInt(hQty) +
                            Integer.parseInt(pomotionReview.get(pos).getLowerUpc()) * Integer.parseInt(lQty);
                    list.setOdd_TotalQty(String.valueOf(tot));
                }

                list.setCatID(pomotionReview.get(pos).getCatID());
                list.setSubCatID(pomotionReview.get(pos).getSubCatID());
                // list.setDiscount("0.00");
                list.setDiscount(pomotionReview.get(pos).getDiscount_od());
                list.setDiscount_od(pomotionReview.get(pos).getDiscount_od());
                if (pomotionReview.get(pos).getTrans_type().equals("FG"))
                    list.setTransactionType("FG");
                else
                    list.setTransactionType("SL");
                list.setIsVatEnabled(pomotionReview.get(pos).getIsVatEnabled());
                list.setApprovalReasonId(reasonId);
                if (pomotionReview.get(pos).getIsVatEnabled().equals("Y")) {
                    list.setVatPercent(pomotionReview.get(pos).getVatPercent());
                } else {
                    list.setVatPercent("0.00");
                }

                list.setUpc(pomotionReview.get(pos).getUpc());
                list.setIs_mus_sell_item(pomotionReview.get(pos).getIs_mus_sell_item());
                list.setWeighingItem(pomotionReview.get(pos).getWeighingItem());
                model.add(list);
                TemporarySalesRequestTableAdapter.insertAllTempSalesRequestDelivery(model);

            }
            else if ((!pomotionReview.get(pos).getWeighingItem().equalsIgnoreCase("Y") &&
                    (Integer.parseInt(pomotionReview.get(pos).getCaseQty()) > 0 || Integer.parseInt(pomotionReview.get(pos).getPieceQty()) > 0)) || (pomotionReview.get(pos).getWeighingItem().equalsIgnoreCase("Y")
                    && (Double.parseDouble(pomotionReview.get(pos).getCaseQty()) > 0
                    || Double.parseDouble(pomotionReview.get(pos).getPieceQty()) > 0))) {
                SalesDetailDataModel list = new SalesDetailDataModel();
                list.setCld_itm_id(pomotionReview.get(pos).getCld_itm_id());
                list.setH_uom_price(pomotionReview.get(pos).getCasePrice());
                list.setL_uom_price(pomotionReview.get(pos).getPiecePrice());
                list.setH_uom_qty(hQty);
                list.setL_uom_qty(lQty);
                list.setH_uom_ord_qty(pomotionReview.get(pos).getCsdelive());
                list.setL_uom_ord_qty(pomotionReview.get(pos).getPcdelive());
                if (!reasonId.equals("0")) {
                    list.setH_uom_id(pomotionReview.get(pos).getSelectedHigherUom());
                    list.setL_uom_id(pomotionReview.get(pos).getSelectedLowerUom());
                } else {
                    list.setH_uom_id(hUom);
                    list.setL_uom_id(lUom);
                }
                list.setH_uom_upc(pomotionReview.get(pos).getHigherUpc());
                list.setL_uom_upc(pomotionReview.get(pos).getLowerUpc());
                list.setLineTotal(pomotionReview.get(pos).getLineTotal());
                list.setOdd_TotalQty(pomotionReview.get(pos).getOdd_TotalQty());
                list.setCatID(pomotionReview.get(pos).getCatID());
                list.setSubCatID(pomotionReview.get(pos).getSubCatID());
                // list.setDiscount("0.00");
                list.setDiscount(pomotionReview.get(pos).getDiscount_od());
                list.setDiscount_od(pomotionReview.get(pos).getDiscount_od());
                if (pomotionReview.get(pos).getTrans_type().equals("FG"))
                    list.setTransactionType("FG");
                else
                    list.setTransactionType("SL");
                list.setIsVatEnabled(pomotionReview.get(pos).getIsVatEnabled());
                list.setTrans_type(calType);
                list.setApprovalReasonId(reasonId);
                if (pomotionReview.get(pos).getIsVatEnabled().equals("Y")) {
                    list.setVatPercent(pomotionReview.get(pos).getVatPercent());
                } else {
                    list.setVatPercent("0.00");
                }

                list.setUpc(pomotionReview.get(pos).getUpc());
                list.setIs_mus_sell_item(pomotionReview.get(pos).getIs_mus_sell_item());
                list.setWeighingItem(pomotionReview.get(pos).getWeighingItem());
                model.add(list);
                TemporarySalesRequestTableAdapter.insertAllTempSalesRequestDelivery(model);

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
    public void ApprovalData(int pos) {
        try {
            OrderDeliveryApprovalFragment batchDialogFragment = new OrderDeliveryApprovalFragment();
            Bundle bundle = new Bundle();
            bundle.putString("prdName", pomotionReview.get(pos).getItm_name());
            bundle.putString("prdCode", pomotionReview.get(pos).getItm_code());
            bundle.putString("prdId", pomotionReview.get(pos).getCld_itm_id());
            bundle.putInt("pos", pos);
            bundle.putString("ordHUom", RouteItemsSelUOMTableAdapter.getUomName(pomotionReview.get(pos).getCld_itm_id(), pomotionReview.get(pos).getSelectedHigherUom()));
            bundle.putString("ordLUom", RouteItemsSelUOMTableAdapter.getUomName(pomotionReview.get(pos).getCld_itm_id(), pomotionReview.get(pos).getSelectedLowerUom()));
            bundle.putString("ordHQty", pomotionReview.get(pos).getCsdelive());
            bundle.putString("ordLQty", pomotionReview.get(pos).getPcdelive());
            bundle.putString("reasonId", pomotionReview.get(pos).getApprovalReasonId());
            bundle.putString("HigherUpc", pomotionReview.get(pos).getHigherUpc());
            bundle.putString("LowerUpc", pomotionReview.get(pos).getLowerUpc());
            bundle.putString("totalPcs", pomotionReview.get(pos).getTotalpcs());
            bundle.putString("caseQty", pomotionReview.get(pos).getCaseQty());
            bundle.putString("pieceQty", pomotionReview.get(pos).getPieceQty());
            bundle.putString("weighing_item", pomotionReview.get(pos).getWeighingItem());

            batchDialogFragment.setArguments(bundle);
            batchDialogFragment.show(getSupportFragmentManager(), "batch");
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }


}