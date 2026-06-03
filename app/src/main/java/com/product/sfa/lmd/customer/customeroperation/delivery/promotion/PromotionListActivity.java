package com.product.sfa.lmd.customer.customeroperation.delivery.promotion;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.util.Base64;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.PdfCreatorActivity;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.collection.collectiondetail.CollectionDetailActivity;
import com.product.sfa.customer.customeroperation.collection.collectiondetail.CollectionSummaryActivity;
import com.product.sfa.customer.customeroperation.collection.collectiondetail.OrderRequestConfirmationActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.dynamic.NewSalesJobDynamicActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.invoicesummary.InvoiceSummaryActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDeliveryActivity;
import com.product.sfa.lmd.customer.customeroperation.delivery.promotion.promotionreview.PromotionReviewActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.sqlite.adapter.AssignmentQtyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LineItemDiscTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewCollectionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PromotionDetailSlabRangeSLTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PromotionDetailSlabRangeTableAdapter;
import com.product.sfa.utils.sqlite.adapter.QualificationQtyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesOrderDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesOrderHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SlabRangeTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CusOrderAmtTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PrinterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromoAssignmentTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromoQualificationTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromoRangeTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromotionTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteTableAdapter;
import com.product.sfa.utils.sqlite.model.CollectionHeaderDataModel;
import com.product.sfa.utils.sqlite.model.CollectionReqDetailsDataModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.PrinterDataModel;
import com.product.sfa.utils.sqlite.model.PromoAssignmentDataModel;
import com.product.sfa.utils.sqlite.model.PromoQualificationDataModel;
import com.product.sfa.utils.sqlite.model.PromoRangeDataModel;
import com.product.sfa.utils.sqlite.model.SalesOrderDetailsDataModel;
import com.product.sfa.utils.sqlite.model.SalesOrderHeaderDataModel;
import com.product.sfa.promotion.PromotionListDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Locale;

public class PromotionListActivity extends AppCompact implements PromotionListListener,CustomAlertDialog.OnAlertButtonClickListeners {

    private ArrayList<PromotionListDataModel> pomotionList = new ArrayList<>();
    private ArrayList<PromotionListDataModel> pomotionListNew = new ArrayList<>();
    private ArrayList<PromoQualificationDataModel> PromoQualList = new ArrayList<>();
    private ArrayList<PromoAssignmentDataModel> PromoAssignList = new ArrayList<>();
    private ArrayList<PromoRangeDataModel> PromoRangeList = new ArrayList<>();

    private RecyclerView rvPromotionList;
    Button cvContinue;
    RelativeLayout rl_title,rlBack;
    TextView tvNoData,tvActivityTitle;
    ImageView ivBack;
    View albView;
    String Type,pKey,customer_id,header_id,isPage,routeType,comments, transaction_id,is_order_promo,payment_type,salID,headIdRecent,orderNumber;
    private PromotinListAdapter promotinListAdapter;
    private ArrayList<SalesOrderDetailsDataModel> item_list = new ArrayList<>();
    private ArrayList<SalesOrderHeaderDataModel> item_header_list = new ArrayList<>();
    private ArrayList<PrinterDataModel> printerlist = new ArrayList<>();
    String[] prmDescription = {"Free Good Promotion","Amount Off Line Item","Percent Off Line Item"};
    String[] prmDate = {"21 Feb 2021 to 24 Feb 2021","21 Feb 2021 to 24 Feb 2021","21 Feb 2021 to 24 Feb 2021"};
    String[] prmId = {"PR10021","PR10021","PR10021"};
    CustomerDataModel cusData;
    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            header_id = getIntent().getStringExtra("header_id");
            isPage = getIntent().getStringExtra("isPage");
            routeType = getIntent().getStringExtra("routeType");
            comments = getIntent().getStringExtra("comments");
            transaction_id = getIntent().getStringExtra("transaction_id");
            payment_type = getIntent().getStringExtra("payment_type");
            Type = getIntent().getStringExtra("Type");
            pKey = getIntent().getStringExtra("pKey");
            if (isPage.equals("recentSales") || isPage.equals("orderDelivery")) {
                salID = getIntent().getStringExtra("salID");
                headIdRecent = getIntent().getStringExtra("headIdRecent");
            }
            is_order_promo ="N";

            if(routeType.equals("OR")) {
                is_order_promo = getIntent().getStringExtra("is_order_promo");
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
        routeType = savedInstanceState.getString("routeType");
        comments = savedInstanceState.getString("comments");
        transaction_id = savedInstanceState.getString("transaction_id");
        payment_type = savedInstanceState.getString("payment_type");
        if (isPage.equals("recentSales") || isPage.equals("orderDelivery")) {
            salID = savedInstanceState.getString("salID");
            headIdRecent = savedInstanceState.getString("headIdRecent");
        }
        is_order_promo = "N";
        if(routeType.equals("OR")) {
            is_order_promo = savedInstanceState.getString("is_order_promo");
        }

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("transaction_id", header_id);
        outState.putString("isPage", isPage);
        outState.putString("routeType", routeType);
        outState.putString("comments", comments);
        outState.putString("transaction_id", transaction_id);
        outState.putString("payment_type", payment_type);
        outState.putString("is_order_promo", "N");
        if (isPage.equals("recentSales") || isPage.equals("orderDelivery")) {
            outState.putString("salID", salID);
            outState.putString("headIdRecent", headIdRecent);
        }
        if(routeType.equals("OR")) {
            outState.putString("is_order_promo", is_order_promo);
        }

    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            PromotionTableAdapter.init(this);
            PrinterTableAdapter.init(this);
            CustomerTableAdapter.init(this);
            RouteTableAdapter.init(this);
            PromoQualificationTableAdapter.init(this);
            PromoAssignmentTableAdapter.init(this);
            PromoRangeTableAdapter.init(this);
            SalesOrderHeaderTableAdapter.init(this);
            SalesOrderDetailTableAdapter.init(this);
            NewCollectionHeaderTableAdapter.init(this);
            NewCollectionDetailTableAdapter.init(this);
            CusOrderAmtTableAdapter.init(this);
            SalesTransactionDetailTableAdapter.init(this);
            AssignmentQtyTableAdapter.init(this);
            QualificationQtyTableAdapter.init(this);
            LineItemDiscTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            SlabRangeTableAdapter.init(this);
            PromotionDetailSlabRangeSLTableAdapter.init(this);
            PromotionDetailSlabRangeTableAdapter.init(this);
            setContentView(R.layout.activity_promtion_list);
            getIntentValues();
            cast();
            initValuesToViews();
            initCustomerRecyclerView();
            getcustomerdata();
            listeners();

            if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
            //if(pomotionList.size()==0){
            //    ISPromotionthere();
            //}
            IntentFilter filter = new IntentFilter("order");
            registerReceiver(broadcast_reciever, filter);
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

    private void ISPromotionthere() {
    if(routeType.equals("OR") && is_order_promo.equals("N")) {
        registerReceiver(broadcast_reciever, new IntentFilter("order"));
        Intent intent = new Intent(PromotionListActivity.this, OrderRequestConfirmationActivity.class);
        intent.putExtra("customer_id", customer_id);
        intent.putExtra("pKey", pKey);
        intent.putExtra("isPage", isPage);
        intent.putExtra("Type", Type);
        intent.putExtra("transaction_id", transaction_id);
        intent.putExtra("collectionNumber", "");
        intent.putExtra("collectionNumber", "");
        intent.putExtra("expecteddate", "");
        if (isPage.equals("edit")) {
            intent.putExtra("remarks", comments);
        }
        intent.putExtra("List", "");
        startActivity(intent);
//        startActivityForResult(intent,1);
//        ConfirmDialogFragment confirmDialog = new ConfirmDialogFragment();
//        Bundle bundle = new Bundle();
//        bundle.putString("isPage", isPage);
//        bundle.putString("pKey", pKey);
//        if (isPage.equals("edit")) {
//            //Log.d("rem", comments);
//            bundle.putString("remarks", comments);
//        }
//        bundle.putString("List", "");
//        confirmDialog.setArguments(bundle);
//        confirmDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
    }
        else
    {
        if(pomotionList.size()>0)
        {
            Intent intent = new Intent(PromotionListActivity.this, PromotionReviewActivity.class);
            intent.putExtra("customer_id", customer_id);
            intent.putExtra("header_id", header_id);
            intent.putExtra("isPage", isPage);
            intent.putExtra("comments", comments);
            intent.putExtra("routeType", routeType);
            intent.putExtra("transaction_id", transaction_id);
            intent.putExtra("is_order_promo", is_order_promo);
            intent.putExtra("payment_type", payment_type);
            intent.putExtra("salID", salID);
            intent.putExtra("headIdRecent", headIdRecent);
            intent.putExtra("pKey", pKey);
            intent.putExtra("Type", Type);
            startActivity(intent);
            finish();
        }
        else {

            if (routeType.equals("OR")) {
                registerReceiver(broadcast_reciever, new IntentFilter("order"));
                Intent intent = new Intent(PromotionListActivity.this, OrderRequestConfirmationActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("pKey", pKey);
                intent.putExtra("Type", Type);
                intent.putExtra("isPage", isPage);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("collectionNumber", "");
                intent.putExtra("expecteddate", "");

                if (isPage.equals("edit")) {
                    intent.putExtra("remarks", comments);
                }
                intent.putExtra("List", "");
                startActivity(intent);
//                startActivityForResult(intent,1);
//                ConfirmDialogFragment confirmDialog = new ConfirmDialogFragment();
//                Bundle bundle = new Bundle();
//                bundle.putString("isPage", isPage);
//                bundle.putString("pKey", pKey);
//                if (isPage.equals("edit")) {
//                    //Log.d("rem", comments);
//                    bundle.putString("remarks", comments);
//                }
//                bundle.putString("List", "");
//                confirmDialog.setArguments(bundle);
//                confirmDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
            } else {
                if(isPage.equals("orderDelivery")) {
                    Intent intent = new Intent(PromotionListActivity.this, InvoiceSummaryActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("payment_type", payment_type);
                    intent.putExtra("isPage", isPage);
                    intent.putExtra("salID", salID);
                    intent.putExtra("headIdRecent", headIdRecent);
                    startActivity(intent);
                    finish();
                }
                else {
                    Intent intent = new Intent(PromotionListActivity.this, NewSalesJobDynamicActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("payment_type", payment_type);
                    intent.putExtra("isPage", isPage);
                    intent.putExtra("salID", salID);
                    intent.putExtra("headIdRecent", headIdRecent);
                    startActivity(intent);
                    Toast.makeText(this, getResources().getString(R.string.Sales_Request_added_successfully), Toast.LENGTH_SHORT).show();
                    finish();
                }
            }
        }
    }
    }
    private void getcustomerdata() {
        try {

            pomotionList.clear();
            if (routeType.equals("OR") && is_order_promo.equals("N")) {
            } else {
                pomotionList.addAll(PromotionTableAdapter.GetAllPromotions(customer_id));
                for (int i = 0; i < pomotionList.size(); i++) {
                    String prmID = pomotionList.get(i).getPrmId();
                    String promoQual = pomotionList.get(i).getPromoQualID();
                    String promoAssign = pomotionList.get(i).getPromoAssignID();
                    PromoQualList.clear();
                    if (routeType.equals("OR")) {
                        PromoQualList.addAll(PromoQualificationTableAdapter.GetAllQualificationItemOrder(customer_id, promoQual));
                    } else {
                        PromoQualList.addAll(PromoQualificationTableAdapter.GetAllQualificationItemSales(customer_id, promoQual));
                    }
                    pomotionList.get(i).setPromoQualification(PromoQualList);
                    PromoAssignList.clear();
                    if (routeType.equals("OR")) {
                        PromoAssignList.addAll(PromoAssignmentTableAdapter.GetAllAssignmentItemOrder(customer_id, promoQual));
                    } else {
                        PromoQualList.addAll(PromoQualificationTableAdapter.GetAllQualificationItemSales(customer_id, promoQual));
                    }
                    pomotionList.get(i).setPromoAssignment(PromoAssignList);
                    PromoRangeList.clear();
                    PromoRangeList.addAll(PromoRangeTableAdapter.GetRangeValue(prmID));
                    pomotionList.get(i).setPromoRange(PromoRangeList);

                }
            }
            promotinListAdapter.notifyDataSetChanged();
        /*
        for (int i = 0; i < prmDescription.length; i++) {
            PromotionListDataModel model = new PromotionListDataModel();
            model.setPrmDescription(prmDescription[i]);
            model.setPrmId(prmId[i]);
            model.setPrmDate(prmDate[i]);

            pomotionList.add(model);

        }

         */


            if (pomotionList.size() > 0) {
                tvNoData.setVisibility(View.GONE);
            } else {
                tvNoData.setVisibility(View.VISIBLE);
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
            rl_title = albView.findViewById(R.id.rl_title);
            tvNoData = findViewById(R.id.tv_nodata_promotion_list);
            cvContinue = findViewById(R.id.cv_continue_promotion_list);
            rvPromotionList = findViewById(R.id.rv_promotion_list);
            new DismissKeyboard(this, findViewById(R.id.rl_promotion_list));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void initValuesToViews() {
        tvActivityTitle.setText(getResources().getString(R.string.Eligible_Promotions));
    }

    private void initCustomerRecyclerView() {
        try {
            rvPromotionList.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
            promotinListAdapter = new PromotinListAdapter(this, pomotionList);
            rvPromotionList.setAdapter(promotinListAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }
    private void clearData() {
        pomotionList.clear();
        promotinListAdapter.notifyDataSetChanged();
    }

    @Override
    public void onBackPressed() {
        try {
            if (routeType.equals("OR")) {
                Intent intent = new Intent(PromotionListActivity.this, CollectionDetailActivity.class);
                intent.putExtra("customer_id", customer_id);
                intent.putExtra("header_id", header_id);
                intent.putExtra("transaction_id", transaction_id);
                intent.putExtra("payment_type", payment_type);
                isPage = "newedit";
                intent.putExtra("isPage", isPage);
                intent.putExtra("remarks", comments);
                intent.putExtra("Type", Type);
                intent.putExtra("pKey", pKey);

                startActivity(intent);
                finish();
            } else if (routeType.equals("SL")) {
                if (isPage.equals("orderDelivery")) {
                    Intent intent = new Intent(PromotionListActivity.this, SalesDeliveryActivity.class);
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
                } else {
                    Intent intent = new Intent(PromotionListActivity.this, SalesActivity.class);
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
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

        private void listeners() {
        try {
            rlBack.setOnClickListener(view -> {
                if (routeType.equals("OR")) {
                    Intent intent = new Intent(PromotionListActivity.this, CollectionDetailActivity.class);
                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("transaction_id", header_id);

                    isPage = "newedit";
                    intent.putExtra("isPage", isPage);
                    intent.putExtra("remarks", comments);
                    intent.putExtra("payment_type", payment_type);
                    intent.putExtra("pKey", pKey);
                    startActivity(intent);
                    finish();
                } else if (routeType.equals("SL")) {
                    if (isPage.equals("orderDelivery")) {
                        Intent intent = new Intent(PromotionListActivity.this, SalesDeliveryActivity.class);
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
                    } else {
                        Intent intent = new Intent(PromotionListActivity.this, SalesActivity.class);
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
            });

            cvContinue.setOnClickListener(v -> {


                if (routeType.equals("OR") && is_order_promo.equals("N")) {
//            registerReceiver(broadcast_reciever, new IntentFilter("order"));
//            Intent intent = new Intent(PromotionListActivity.this, OrderRequestConfirmationActivity.class);
//            intent.putExtra("customer_id", customer_id);
//            intent.putExtra("pKey", pKey);
//            intent.putExtra("isPage", isPage);
//            intent.putExtra("Type", Type);
//            intent.putExtra("transaction_id", transaction_id);
//            intent.putExtra("collectionNumber", "");
//            intent.putExtra("expecteddate", "");
//            intent.putExtra("paymentType", payment_type);
//
//            if (isPage.equals("edit")) {
//                intent.putExtra("remarks", comments);
//            }
//            intent.putExtra("List", "");
//            startActivity(intent);

                    Intent intent = new Intent(PromotionListActivity.this, CollectionSummaryActivity.class);

                    intent.putExtra("customer_id", customer_id);
                    intent.putExtra("pKey", pKey);
                    intent.putExtra("isPage", isPage);
                    intent.putExtra("Type", "O");
                    intent.putExtra("header_id", header_id);
                    intent.putExtra("payment_type", payment_type);
                    intent.putExtra("transaction_id", transaction_id);
                    intent.putExtra("collectionNumber", "");
                    if (isPage.equals("edit")) {
                        intent.putExtra("remarks", comments);
                    }
                    intent.putExtra("List", "0");
                    startActivity(intent);
                    finish();
                } else {
                    if (pomotionList.size() > 0) {
                        Intent intent = new Intent(PromotionListActivity.this, PromotionReviewActivity.class);
                        intent.putExtra("customer_id", customer_id);
                        intent.putExtra("header_id", header_id);
                        intent.putExtra("isPage", isPage);
                        intent.putExtra("comments", comments);
                        intent.putExtra("routeType", routeType);
                        intent.putExtra("transaction_id", transaction_id);
                        intent.putExtra("is_order_promo", is_order_promo);
                        intent.putExtra("payment_type", payment_type);
                        intent.putExtra("salID", salID);
                        intent.putExtra("headIdRecent", headIdRecent);
                        intent.putExtra("pKey", pKey);
                        intent.putExtra("Type", Type);
                        startActivity(intent);
                        finish();
                    } else {

                        if (routeType.equals("OR")) {
//                registerReceiver(broadcast_reciever, new IntentFilter("order"));
//
//                Intent intent = new Intent(PromotionListActivity.this, OrderRequestConfirmationActivity.class);
//                intent.putExtra("customer_id", customer_id);
//                intent.putExtra("pKey", pKey);
//                intent.putExtra("isPage", isPage);
//                intent.putExtra("Type", Type);
//                intent.putExtra("transaction_id", transaction_id);
//                intent.putExtra("collectionNumber", "");
//                intent.putExtra("expecteddate", "");
//                intent.putExtra("paymentType", payment_type);
//
//                if (isPage.equals("edit")) {
//                    intent.putExtra("remarks", comments);
//                }
//                intent.putExtra("List", "");
//                startActivity(intent);
                            Intent intent = new Intent(PromotionListActivity.this, CollectionSummaryActivity.class);

                            intent.putExtra("customer_id", customer_id);
                            intent.putExtra("pKey", pKey);
                            intent.putExtra("isPage", isPage);
                            intent.putExtra("Type", "O");
                            intent.putExtra("header_id", header_id);
                            intent.putExtra("payment_type", payment_type);
                            intent.putExtra("transaction_id", transaction_id);
                            intent.putExtra("collectionNumber", "");
                            if (isPage.equals("edit")) {
                                intent.putExtra("remarks", comments);
                            }
                            intent.putExtra("List", "0");
                            startActivity(intent);
                            finish();
                        } else {
                            if (isPage.equals("orderDelivery")) {
                                Intent intent = new Intent(PromotionListActivity.this, InvoiceSummaryActivity.class);
                                intent.putExtra("customer_id", customer_id);
                                intent.putExtra("transaction_id", transaction_id);
                                intent.putExtra("payment_type", payment_type);
                                intent.putExtra("isPage", isPage);
                                intent.putExtra("salID", salID);
                                intent.putExtra("headIdRecent", headIdRecent);
                                startActivity(intent);
                                finish();
                            } else {
                                Intent intent = new Intent(PromotionListActivity.this, NewSalesJobDynamicActivity.class);
                                intent.putExtra("customer_id", customer_id);
                                intent.putExtra("transaction_id", transaction_id);
                                intent.putExtra("payment_type", payment_type);
                                intent.putExtra("isPage", isPage);
                                intent.putExtra("salID", salID);
                                intent.putExtra("headIdRecent", headIdRecent);
                                startActivity(intent);
                                Toast.makeText(this, getResources().getString(R.string.Sales_Request_added_successfully), Toast.LENGTH_SHORT).show();
                                finish();
                            }
                        }
                    }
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

    @Override
    public void PlusPressed(int pos) {

    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        try {
            if (requestCode == 1) {
                if (resultCode == RESULT_OK) {
//                try {
                    String Comment, isPage, date, pKey, reasonId, itemId, grdId, line_Number;
                    String Index;
                    Comment = data.getStringExtra("Comment");
                    isPage = data.getStringExtra("isPage");
                    date = data.getStringExtra("date");
                    pKey = data.getStringExtra("pKey");
                    Bitmap signatureBitmap = null;
                    byte[] byteArray = data.getByteArrayExtra("signature");
                    if (byteArray != null) {
                        signatureBitmap = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
                        // Now you have the signature bitmap to use in this activity
                        // Do whatever you want with the signatureBitmap
                    } else {

                    }

                    saveToDb(Comment, isPage, date, pKey, signatureBitmap);
//                }
//                catch (Exception e){
//                    showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
//                }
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

    BroadcastReceiver broadcast_reciever = new BroadcastReceiver() {
        @Override
        public void onReceive(Context arg0, Intent intent) {
            String action = intent.getAction();
            if (action.equals("order")) {
                try {
                    String Comment, isPage, date, pKey, transactionId, collectionNumber1, customerId;
                    String Index;
                    Comment = intent.getStringExtra("Comment");
                    isPage = intent.getStringExtra("isPage");
                    date = intent.getStringExtra("date");
                    pKey = intent.getStringExtra("pKey");

                    Bitmap signatureBitmap = null;
                    byte[] byteArray = intent.getByteArrayExtra("signature");
                    if (byteArray != null) {
                        signatureBitmap = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
                        // Now you have the signature bitmap to use in this activity
                        // Do whatever you want with the signatureBitmap
                    } else {

                    }
                    saveToDb(Comment, isPage, date, pKey, signatureBitmap);
                }
                catch (Exception ex) {
                    StackTraceElement element = ex.getStackTrace()[0];
                    String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                    String fullMessage = String.valueOf(ex) + "\n" + location;
                    showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
                }

//                saveToDb(Comment, isPage, date,signatureBitmap,transactionId,collectionNumber1,customerId);
            }

        }
    };

    private void saveToDb(String Comment, String isPage, String date,String pkey,Bitmap img){
        try {
            int pKey = 0;
            SalesOrderHeaderTableAdapter.updateDeliveryDate(Long.parseLong(header_id), date);
            SalesOrderHeaderTableAdapter.updateRemarks(Long.parseLong(header_id), Comment);
            item_header_list = SalesOrderHeaderTableAdapter.getAllSalesOrderHeaderData(header_id);
            CustomerDataModel cusData;
            cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
            String CustomerpaymentType = cusData.getRcs_CusType();
            String TotalOrderAmount = "";
            String paytype = "";
            String Orderupdatestatus = "N";
            String draftcollectionnumber = "";
            String draftamt = "0.00";
            String ordertype = "";
            if (isPage.equals("draft")) {
                draftcollectionnumber = NewCollectionHeaderTableAdapter.getCollectionNumber(Integer.parseInt(pkey));
                draftamt = NewCollectionHeaderTableAdapter.getCollectionQuotationamt(Integer.parseInt(pkey));

            }
            CollectionHeaderDataModel chmodel = new CollectionHeaderDataModel();
            for (int i = 0; i < item_header_list.size(); i++) {
                chmodel.setTransaction_id(item_header_list.get(i).getTransaction_id());
                if (isPage.equals("draft")) {
                    chmodel.setClr_collection_number(draftcollectionnumber);
                    if (NewCollectionHeaderTableAdapter.Dataexist(Integer.parseInt(pkey))) {
                        Orderupdatestatus = "Y";
                    }
                    NewCollectionHeaderTableAdapter.deleteCollection(Integer.parseInt(pkey));

                } else {
                    chmodel.setClr_collection_number(item_header_list.get(i).getClr_collection_number());
                }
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
//            chmodel.setVat(item_header_list.get(i).getVat());
                chmodel.setVat(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(item_header_list.get(i).getVat())));
//            chmodel.setSubTotal(item_header_list.get(i).getSubTotal());
                chmodel.setSubTotal(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(item_header_list.get(i).getSubTotal())));
//            chmodel.setTotalAmount(item_header_list.get(i).getTotalAmount());
                chmodel.setTotalAmount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(item_header_list.get(i).getTotalAmount())));
                TotalOrderAmount = item_header_list.get(i).getTotalAmount();
                chmodel.setPayment_type(item_header_list.get(i).getPayment_type());
                paytype = item_header_list.get(i).getPayment_type();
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
                chmodel.setLpoNumber("");
                chmodel.setOrder_update_status(Orderupdatestatus);
                chmodel.setMustSellId(LoginSharedPref.getMustSellId());
                ordertype = item_header_list.get(i).getType();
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
            NewCollectionHeaderTableAdapter.Remove(pkey);

            if (isPage.equals("draft")) {

            } else {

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
                    list.setType("OR");
                    list.setPiecePrice(item_list.get(i).getL_uom_price());
                    list.setCaseQty(item_list.get(i).getH_uom_qty());
                    list.setPieceQty(item_list.get(i).getL_uom_qty());
                    list.setLineTotal(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(item_list.get(i).getLineTotal())));
//                list.setLineTotal(item_list.get(i).getLineTotal());
                    list.setOdd_TotalQty(item_list.get(i).getOdd_TotalQty());
                    list.setVatPercent(item_list.get(i).getVatPercent());
                    list.setDiscount(0.00);
                    list.setSelectedHigherUom(item_list.get(i).getH_uom_id());
                    list.setSelectedLowerUom(item_list.get(i).getL_uom_id());
                    list.setStdCasePiece(RouteItemsSelUOMTableAdapter.getUomPrice(item_list.get(i).getCld_itm_id(), item_list.get(i).getH_uom_id()));
                    list.setStdPiecePrice(RouteItemsSelUOMTableAdapter.getUomPrice(item_list.get(i).getCld_itm_id(), item_list.get(i).getL_uom_id()));
                    list.setSellingCasePrice(RouteItemsSelUOMTableAdapter.getSellingPriceNew(item_list.get(i).getCld_itm_id(), item_list.get(i).getH_uom_id(), customer_id, payment_type));
                    list.setSellingPiecePrice(RouteItemsSelUOMTableAdapter.getSellingPriceNew(item_list.get(i).getCld_itm_id(), item_list.get(i).getL_uom_id(), customer_id, payment_type));
                    list.setHigherUpc(item_list.get(i).getH_uom_upc());
                    list.setLowerUpc(item_list.get(i).getL_uom_upc());
                    list.setHigherSpclPriceId(item_list.get(i).getHigherSpclPriceId());
                    list.setLowerSpclPriceId(item_list.get(i).getLowerSpclPriceId());
                    model.add(list);
                }


                NewCollectionDetailTableAdapter.insertAllNewCollectionReqDetails(model);

//            if(cusData.getRcs_CusType().equals("CR"))
//            {
//                CustomerTableAdapter.updateUsedOrderCreditAmt(customer_id,TotalOrderAmount);
//            }
                if (paytype.equals("CR")) {
                    if (ordertype.equals("D")) {
                        CusOrderAmtTableAdapter.updateQuotationAmount(customer_id, Double.parseDouble(TotalOrderAmount));
                    } else {
                        CusOrderAmtTableAdapter.updateOrderAmount(customer_id, Double.parseDouble(TotalOrderAmount));
                    }
                }

                SalesOrderHeaderTableAdapter.deletetrxnhdr();
                SalesOrderDetailTableAdapter.deletetrxndetail();
                AssignmentQtyTableAdapter.deletetempAssignmentData();
                LineItemDiscTableAdapter.deletePromoRangeData();
                //Toast.makeText(this, "Order Request added successfully", Toast.LENGTH_SHORT).show();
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
                    //finish();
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
    public void SaveData(String Comment, String isPage, String date, String pkey) {
//CollectionHeaderDataModel chmodel = new CollectionHeaderDataModel();
        //chmodel.setOrd_coll_remarks(Comment);
        //chmodel.setExpectedDate(date);
        try {
            int pKey = 0;
            SalesOrderHeaderTableAdapter.updateDeliveryDate(Long.parseLong(header_id), date);
            SalesOrderHeaderTableAdapter.updateRemarks(Long.parseLong(header_id), Comment);
            item_header_list = SalesOrderHeaderTableAdapter.getAllSalesOrderHeaderData(header_id);
            CustomerDataModel cusData;
            cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
            String CustomerpaymentType = cusData.getRcs_CusType();
            String TotalOrderAmount = "";
            String paytype = "";
            String Orderupdatestatus = "N";
            String draftcollectionnumber = "";
            String draftamt = "0.00";
            String ordertype = "";
            if (isPage.equals("draft")) {
                draftcollectionnumber = NewCollectionHeaderTableAdapter.getCollectionNumber(Integer.parseInt(pkey));
                draftamt = NewCollectionHeaderTableAdapter.getCollectionQuotationamt(Integer.parseInt(pkey));

            }
            CollectionHeaderDataModel chmodel = new CollectionHeaderDataModel();
            for (int i = 0; i < item_header_list.size(); i++) {
                chmodel.setTransaction_id(item_header_list.get(i).getTransaction_id());
                if (isPage.equals("draft")) {
                    chmodel.setClr_collection_number(draftcollectionnumber);
                    if (NewCollectionHeaderTableAdapter.Dataexist(Integer.parseInt(pkey))) {
                        Orderupdatestatus = "Y";
                    }
                    NewCollectionHeaderTableAdapter.deleteCollection(Integer.parseInt(pkey));

                } else {
                    chmodel.setClr_collection_number(item_header_list.get(i).getClr_collection_number());
                }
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
//            chmodel.setVat(item_header_list.get(i).getVat());
                chmodel.setVat(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(item_header_list.get(i).getVat())));
//            chmodel.setSubTotal(item_header_list.get(i).getSubTotal());
//            chmodel.setTotalAmount(item_header_list.get(i).getTotalAmount());
                chmodel.setSubTotal(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(item_header_list.get(i).getSubTotal())));
                chmodel.setTotalAmount(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(item_header_list.get(i).getTotalAmount())));
                TotalOrderAmount = item_header_list.get(i).getTotalAmount();
                chmodel.setPayment_type(item_header_list.get(i).getPayment_type());
                paytype = item_header_list.get(i).getPayment_type();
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
                chmodel.setLpoNumber("");
                chmodel.setOrder_update_status(Orderupdatestatus);
                chmodel.setMustSellId(LoginSharedPref.getMustSellId());
                ordertype = item_header_list.get(i).getType();

            }
            pKey = NewCollectionHeaderTableAdapter.insertNewCollectionHeader(chmodel);
            NewCollectionHeaderTableAdapter.Remove(pkey);

            if (isPage.equals("draft")) {

            } else {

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
                    list.setType("OR");
                    list.setPiecePrice(item_list.get(i).getL_uom_price());
                    list.setCaseQty(item_list.get(i).getH_uom_qty());
                    list.setPieceQty(item_list.get(i).getL_uom_qty());
//                list.setLineTotal(item_list.get(i).getLineTotal());
                    list.setLineTotal(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(item_list.get(i).getLineTotal())));
                    list.setOdd_TotalQty(item_list.get(i).getOdd_TotalQty());
                    list.setVatPercent(item_list.get(i).getVatPercent());
                    list.setDiscount(0.00);
                    list.setSelectedHigherUom(item_list.get(i).getH_uom_id());
                    list.setSelectedLowerUom(item_list.get(i).getL_uom_id());
                    list.setStdCasePiece(RouteItemsSelUOMTableAdapter.getUomPrice(item_list.get(i).getCld_itm_id(), item_list.get(i).getH_uom_id()));
                    list.setStdPiecePrice(RouteItemsSelUOMTableAdapter.getUomPrice(item_list.get(i).getCld_itm_id(), item_list.get(i).getL_uom_id()));
                    list.setSellingCasePrice(RouteItemsSelUOMTableAdapter.getSellingPriceNew(item_list.get(i).getCld_itm_id(), item_list.get(i).getH_uom_id(), customer_id, payment_type));
                    list.setSellingPiecePrice(RouteItemsSelUOMTableAdapter.getSellingPriceNew(item_list.get(i).getCld_itm_id(), item_list.get(i).getL_uom_id(), customer_id, payment_type));
                    list.setHigherUpc(item_list.get(i).getH_uom_upc());
                    list.setLowerUpc(item_list.get(i).getL_uom_upc());
                    list.setHigherSpclPriceId(item_list.get(i).getHigherSpclPriceId());
                    list.setLowerSpclPriceId(item_list.get(i).getLowerSpclPriceId());
                    model.add(list);
                }


                NewCollectionDetailTableAdapter.insertAllNewCollectionReqDetails(model);

//            if(cusData.getRcs_CusType().equals("CR"))
//            {
//                CustomerTableAdapter.updateUsedOrderCreditAmt(customer_id,TotalOrderAmount);
//            }
                if (paytype.equals("CR")) {
                    if (ordertype.equals("D")) {
                        CusOrderAmtTableAdapter.updateQuotationAmount(customer_id, Double.parseDouble(TotalOrderAmount));
                    } else {
                        CusOrderAmtTableAdapter.updateOrderAmount(customer_id, Double.parseDouble(TotalOrderAmount));
                    }
                }

                SalesOrderHeaderTableAdapter.deletetrxnhdr();
                SalesOrderDetailTableAdapter.deletetrxndetail();
                AssignmentQtyTableAdapter.deletetempAssignmentData();
                LineItemDiscTableAdapter.deletePromoRangeData();
                //Toast.makeText(this, "Order Request added successfully", Toast.LENGTH_SHORT).show();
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
                    //finish();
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
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try {
            if (String.valueOf(tag).equals("share")) {
                if (LoginSharedPref.getEnablePrinterInvMode().equals("pdf")) {
                    String[] sup = (String[]) supplementaryValues;
                    Intent intent = new Intent(PromotionListActivity.this, PdfCreatorActivity.class);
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
            if (String.valueOf(tag).equals("norpprinter")) {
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

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("share")) {
            Toast.makeText(this, getResources().getString(R.string.Order_Request_added_successfully), Toast.LENGTH_SHORT).show();
            finish();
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
}