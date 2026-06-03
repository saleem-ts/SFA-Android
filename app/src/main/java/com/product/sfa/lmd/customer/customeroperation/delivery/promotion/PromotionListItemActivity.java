package com.product.sfa.lmd.customer.customeroperation.delivery.promotion;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.adapter.AssignmentQtyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LineItemDiscTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewCollectionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.NewCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.QualificationQtyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesOrderDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesOrderHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionDetailTableAdapter;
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

import java.util.ArrayList;
import java.util.Locale;

public class PromotionListItemActivity extends AppCompatActivity implements PromotionListListener, CustomAlertDialog.OnAlertButtonClickListeners {

    private ArrayList<PromotionListDataModel> pomotionList = new ArrayList<>();
    private ArrayList<PromotionListDataModel> pomotionListNew = new ArrayList<>();
    private ArrayList<PromoQualificationDataModel> PromoQualList = new ArrayList<>();
    private ArrayList<PromoAssignmentDataModel> PromoAssignList = new ArrayList<>();
    private ArrayList<PromoRangeDataModel> PromoRangeList = new ArrayList<>();

    private RecyclerView rvPromotionList;

    RelativeLayout rl_title,rlBack;
    TextView tvNoData,tvActivityTitle,tvpromotioncount,tvprd_code,tvdesc;
    ImageView ivBack;
    View albView;
    String prd_code,customer_id,header_id,isPage,routeType,comments,trans_id,is_order_promo,payment_type,salID,headIdRecent,prd_id,promotion_count;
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
            prd_id = getIntent().getStringExtra("prd_id");
            prd_code = getIntent().getStringExtra("prd_code");
            promotion_count = getIntent().getStringExtra("promotion_count");

        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customer_id = savedInstanceState.getString("customer_id");

        prd_code = savedInstanceState.getString("prd_code");
        prd_id = savedInstanceState.getString("prd_id");
        promotion_count = savedInstanceState.getString("promotion_count");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);

        outState.putString("prd_id", prd_id);
        outState.putString("prd_code", prd_code);
        outState.putString("promotion_count", promotion_count);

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
            setContentView(R.layout.activity_promotion_list_item);
            getIntentValues();
            cast();
            initValuesToViews();
            initCustomerRecyclerView();
            tvprd_code.setText(prd_code);
            tvpromotioncount.setText(promotion_count);
            getcustomerdata();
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


    private void getcustomerdata() {
        try {

            pomotionList.clear();

            pomotionList.addAll(PromotionTableAdapter.GetAllPromotionsWithqualificationitemexist(customer_id, prd_id));
            for (int i = 0; i < pomotionList.size(); i++) {
                String prmID = pomotionList.get(i).getPrmId();
                String promoQual = pomotionList.get(i).getPromoQualID();
                String promoAssign = pomotionList.get(i).getPromoAssignID();
                PromoQualList.clear();

                PromoQualList.addAll(PromoQualificationTableAdapter.GetAllQualificationItemAll(customer_id, promoQual));

                pomotionList.get(i).setPromoQualification(PromoQualList);
                PromoAssignList.clear();
                PromoAssignList.addAll(PromoAssignmentTableAdapter.GetAllAssignmentItemAll(customer_id, promoQual));
                pomotionList.get(i).setPromoAssignment(PromoAssignList);
                PromoRangeList.clear();
                PromoRangeList.addAll(PromoRangeTableAdapter.GetRangeValue(prmID));
                pomotionList.get(i).setPromoRange(PromoRangeList);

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
            tvprd_code = findViewById(R.id.tv_item_Code_item_list_activity);
            tvdesc = findViewById(R.id.tv_item_name_item_list_activity);
            tvpromotioncount = findViewById(R.id.tv_eligable_count_item_list_activity);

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
        finish();
//        if(routeType.equals("OR")) {
//            Intent intent = new Intent(PromotionListItemActivity.this, CollectionDetailActivity.class);
//            intent.putExtra("customer_id", customer_id);
//            intent.putExtra("transaction_id", header_id);
//            intent.putExtra("payment_type", payment_type);
//            isPage = "newedit";
//            intent.putExtra("isPage", isPage);
//            intent.putExtra("remarks", comments);
//
//            startActivity(intent);
//            finish();
//        }
//        else if(routeType.equals("SL"))
//        {
//            Intent intent = new Intent(PromotionListItemActivity.this, SalesActivity.class);
//            intent.putExtra("customer_id", customer_id);
//            //intent.putExtra("transaction_id", header_id);
//            intent.putExtra("transaction_id", trans_id);
//            intent.putExtra("payment_type", payment_type);
//            //intent.putExtra("trans_id", trans_id);
//            //isPage = "newedit";
//            intent.putExtra("isPage", isPage);
//            //intent.putExtra("remarks", comments);
//
//
//
//            startActivity(intent);
//            finish();
//        }
    }

    private void listeners() {
        try {
            rlBack.setOnClickListener(view -> {
//            if(routeType.equals("OR")) {
//                Intent intent = new Intent(PromotionListItemActivity.this, CollectionDetailActivity.class);
//                intent.putExtra("customer_id", customer_id);
//                intent.putExtra("transaction_id", header_id);
//
//                isPage = "newedit";
//                intent.putExtra("isPage", isPage);
//                intent.putExtra("remarks", comments);
//                intent.putExtra("payment_type", payment_type);
//                startActivity(intent);
//                finish();
//            }
//            else if(routeType.equals("SL"))
//            {
//                Intent intent = new Intent(PromotionListItemActivity.this, SalesActivity.class);
//                intent.putExtra("customer_id", customer_id);
//                //intent.putExtra("transaction_id", header_id);
//                intent.putExtra("transaction_id", trans_id);
//                intent.putExtra("payment_type", payment_type);
//                //intent.putExtra("trans_id", trans_id);
//                //isPage = "newedit";
//                intent.putExtra("isPage", isPage);
//                //intent.putExtra("remarks", comments);
//
//
//
//                startActivity(intent);
//                finish();
//            }
                finish();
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

    @Override
    public void SaveData(String Comment, String isPage, String date,String pkey) {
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
            CollectionHeaderDataModel chmodel = new CollectionHeaderDataModel();
            for (int i = 0; i < item_header_list.size(); i++) {
                chmodel.setTransaction_id(item_header_list.get(i).getTransaction_id());
                chmodel.setClr_collection_number(item_header_list.get(i).getClr_collection_number());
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
//            chmodel.setSubTotal(item_header_list.get(i).getSubTotal());
//            chmodel.setTotalAmount(item_header_list.get(i).getTotalAmount());
                chmodel.setVat(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(item_header_list.get(i).getVat())));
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
                chmodel.setLpoNumber("");
                chmodel.setMustSellId(LoginSharedPref.getMustSellId());

            }
            pKey = NewCollectionHeaderTableAdapter.insertNewCollectionHeader(chmodel);
            RouteTableAdapter.UpdateOrdSequence();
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
                    list.setSellingCasePrice(RouteItemsSelUOMTableAdapter.getSellingPrice(item_list.get(i).getCld_itm_id(), item_list.get(i).getH_uom_id()));
                    list.setSellingPiecePrice(RouteItemsSelUOMTableAdapter.getSellingPrice(item_list.get(i).getCld_itm_id(), item_list.get(i).getL_uom_id()));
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
                    CusOrderAmtTableAdapter.updateOrderAmount(customer_id, Double.parseDouble(TotalOrderAmount));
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
                            .setDescription("Order created successfully... Do you want to Print?")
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
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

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