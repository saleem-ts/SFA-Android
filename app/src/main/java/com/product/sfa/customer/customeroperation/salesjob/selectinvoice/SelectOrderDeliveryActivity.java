package com.product.sfa.customer.customeroperation.salesjob.selectinvoice;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDeliveryActivity;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;

import com.product.sfa.utils.sqlite.adapter.AssignmentQtyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BadStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LineItemDiscTableAdapter;

import com.product.sfa.utils.sqlite.adapter.QualificationQtyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ARCollectionTableMasterAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CusOrderAmtTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RecentOrderDeliveryDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RecentOrderDeliveryHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteTableAdapter;

import com.product.sfa.utils.sqlite.model.ArCollectionMasterModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.RecentSalesHomeModel;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;

public class SelectOrderDeliveryActivity extends AppCompact implements OrderDeliveryListener, CustomAlertDialogOld.OnAlertButtonClickListeners {

    private ArrayList<RecentSalesHomeModel> recent_list = new ArrayList<>();

    private RecyclerView rvSelectInvoiceList;
    ImageView ivBack;
    TextView tvActivityTitle,tvNodata;
    RelativeLayout rl_title,rlBack;
    View albView;
    String customeId,transactionId,payment_type,order_payment_type,saltrxnidnew;
    private LogFile logFile;
    private SelectOrderDeliveryAdapter selectOrderDeliveryAdapter;
    CustomerDataModel cusData;
    LanguageManager languageManager;
    Integer posNew=0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            SalesTransactionHeaderTableAdapter.init(this);
            SalesTransactionDetailTableAdapter.init(this);
            InvoiceHeaderTableAdapter.init(this);
            InvoiceDetailTableAdapter.init(this);
            ARCollectionTableMasterAdapter.init(this);
            CustomerTableAdapter.init(this);
            RouteTableAdapter.init(this);
            StockTableAdapter.init(this);
            BadStockTableAdapter.init(this);
            AssignmentQtyTableAdapter.init(this);
            LineItemDiscTableAdapter.init(this);
            QualificationQtyTableAdapter.init(this);
            CusOrderAmtTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            RecentOrderDeliveryHeaderTableAdapter.init(this);
            RecentOrderDeliveryDetailTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_select_order_delivery);
            getIntentValues();
            cast();
            initValuesToViews();
            initCustomerRecyclerView();
            getcustomerdata();
            listeners();
            if (logFile == null) {
                logFile = new LogFile(SelectOrderDeliveryActivity.this);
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
    public void onBackPressed() {
        finish();
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customeId = getIntent().getStringExtra("customer_id");
            transactionId = getIntent().getStringExtra("transaction_id");
            payment_type = getIntent().getStringExtra("payment_type");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        customeId  = savedInstanceState.getString("customer_id");
        transactionId = savedInstanceState.getString("transaction_id");
        payment_type =savedInstanceState.getString("payment_type");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id",  customeId );
        outState.putString("transaction_id",transactionId);
        outState.putString("payment_type",payment_type);
    }
    private void getcustomerdata() {

//        invoiceList.clear();
//        for (int i = 0; i < invoiceNumber.length; i++) {
//            SalesJobHomeDataModel model = new SalesJobHomeDataModel();
//            model.setInvoiceNumber(invoiceNumber[i]);
//            model.setInvoiceDate(invoiceDate[i]);
//            model.setInvoiceTime(invoiceTime[i]);
//            model.setInvoiceAmount(invoiceAmount[i]);
//
//            invoiceList.add(model);
//
//        }
//        selectInvoiceAdapter.notifyDataSetChanged();
        try {
            recent_list.addAll(RecentOrderDeliveryHeaderTableAdapter.getAllOrderDeliveryHeaderData(customeId));
            //recent_list.addAll(InvoiceHeaderTableAdapter.getAllRecentSalesHeaderData(customeId));
            if (recent_list.size() <= 0) {
                tvNodata.setVisibility(View.VISIBLE);
            } else {
                tvNodata.setVisibility(View.GONE);
            }
            selectOrderDeliveryAdapter.notifyDataSetChanged();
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
            albView = findViewById(R.id.abl_title);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            rl_title = albView.findViewById(R.id.rl_title);
            rvSelectInvoiceList = findViewById(R.id.rv_invoice_list_select_invoice);
            tvNodata = findViewById(R.id.tv_nodata_Cus_item_list);
            languageManager = new LanguageManager(this);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void initValuesToViews() {
        tvActivityTitle.setText(getText(R.string.select_delivery));
    }

    private void initCustomerRecyclerView() {
        try {
            rvSelectInvoiceList.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
            selectOrderDeliveryAdapter = new SelectOrderDeliveryAdapter(this, recent_list, getSupportFragmentManager());
            rvSelectInvoiceList.setAdapter(selectOrderDeliveryAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void listeners() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
    }


    private void deleteSalesTableNew(int pos,String saltrxnid) {
        try {
            SalesHeaderDataModel chmodel = new SalesHeaderDataModel();
            SalesTransactionHeaderTableAdapter.deletetrxnhdr();
            SalesTransactionDetailTableAdapter.deletetrxndetail();
            AssignmentQtyTableAdapter.deletetempAssignmentData();
            LineItemDiscTableAdapter.deletePromoRangeData();
            QualificationQtyTableAdapter.deletetempAssignmentData();
            try {


                if (InvoiceHeaderTableAdapter.isdataexist().equals("1")) {
                    String lastseq = InvoiceHeaderTableAdapter.getlastsequencenumber();
                    if (!lastseq.equals("0")) {
                        RouteTableAdapter.UpdateInvSequencewithlatestdata(Integer.parseInt(lastseq));
                    }

                    //val inputString = "ORD_BRSH01_000029"
                    //val lastSixDigits = inputString.takeLast(6)
                    SalesHeaderEntryNew(pos, saltrxnid);
                } else {
                    SalesHeaderEntryNew(pos, saltrxnid);
                }
            } catch (Exception ex) {
                SalesHeaderEntryNew(pos, saltrxnid);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void SalesHeaderEntryNew(int pos,String saltrxnid) {

        try {


            long pKey = 0;
            SalesHeaderDataModel chmodel = new SalesHeaderDataModel();
            chmodel.setTransactionID(transactionId);
            chmodel.setCusId(customeId);
            chmodel.setUsrId(LoginSharedPref.getUsrId());
            chmodel.setScheduledRequestNumber("0");
            chmodel.setRetType("");
//        if ((isPage.equals("edit"))){

//        }
            pKey = SalesTransactionHeaderTableAdapter.insertNewSalesHeader(chmodel);
            //String orderNumber = CustomerTableAdapter.getSingleCustomerShortName(customeId)
            //      + "-" + DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM) + "-" + pKey;
            ////SalesTransactionHeaderTableAdapter.updateSalesNumber(pKey, orderNumber);

            String invseq = RouteTableAdapter.GetNextInvSequence();
            String invoiceNumber = "INV_" + LoginSharedPref.getRouteCode() + "_" + invseq;
            cusData = CustomerTableAdapter.getSingleCustomerType(customeId);
            String altinvoiceNumber = "";
            if (cusData.getIsaltinvreq().equals("Y")) {
                String altinvseq = RouteTableAdapter.GetNextAltInvSequence();
                String altinvyear = RouteTableAdapter.GetAltInvYear();
                altinvoiceNumber = altinvyear + "" + LoginSharedPref.getAltRotCode() + "" + altinvseq;
            } else {
                altinvoiceNumber = "";
            }
            SalesTransactionHeaderTableAdapter.updateSalesNumber(pKey, invoiceNumber, altinvoiceNumber);

            String OrdID="0";
            String Paymenttype="CR";
            String Grandtotal="0.00";
            String DocumentType=CustomerTableAdapter.getDeliveryNoteInvoiceType(customeId);
            ArrayList<RecentSalesHomeModel> Deliveryheader = RecentOrderDeliveryHeaderTableAdapter.getAllOrderDeliveryHeaderDataByID(saltrxnid);
            for (int i = 0; i < Deliveryheader.size(); i++) {

                chmodel.setSaleNumber(invoiceNumber);
                chmodel.setTotalSalesAmt(Double.parseDouble(Deliveryheader.get(i).getSubtotal_od()));
                chmodel.setPayment_type(Deliveryheader.get(i).getOrd_paymode());
                Paymenttype=Deliveryheader.get(i).getOrd_paymode();
                chmodel.setTotalSalesVatAmt(Double.parseDouble(Deliveryheader.get(i).getVatamount_od()));
                Double subSalesTotal = Double.parseDouble(Deliveryheader.get(i).getSubtotal_od());
                Double subSalesTotalWithDisc = Double.parseDouble(Deliveryheader.get(i).getSubtotal_od());
                Double SalesVatTotal = Double.parseDouble(Deliveryheader.get(i).getVatamount_od());


                chmodel.setTotalGoodReturnAmt(0.00);
                chmodel.setTotalGoodReturnVatAmt(0.00);
                Double subGrTotal = 0.00;
                Double GrVatTotal = 0.00;

                chmodel.setTotalBadReturnAmt(0.00);
                chmodel.setTotalBadReturnVatAmt(0.00);
                if (Deliveryheader.get(i).getSubtotal_od().equals("CS")) {
                    chmodel.setTotalPaidAmt(Double.parseDouble(Deliveryheader.get(i).getGrandtotal()));
                } else {
                    chmodel.setTotalPaidAmt(0.00);
                }
                Double subBrTotal = 0.00;
                Double BrVatTotal = 0.00;

                Double SubTotal = subSalesTotalWithDisc + subGrTotal + subBrTotal;
                Double vat = SalesVatTotal + GrVatTotal + BrVatTotal;
                chmodel.setTotalInvoiceAmt(Double.parseDouble(Deliveryheader.get(i).getGrandtotal()));
                Grandtotal=Deliveryheader.get(i).getGrandtotal();
                //invamt1 = item_header_list.get(i).getTotalInvoiceAmt();
                chmodel.setVat(vat);
                chmodel.setSubTotal(SubTotal);
                chmodel.setOrd_ID(Deliveryheader.get(i).getSalID());
                OrdID = Deliveryheader.get(i).getSalID();

                chmodel.setKey("");
                chmodel.setPass("");
                chmodel.setOverridetype("");
                chmodel.setCreditlimitkey("");
                chmodel.setCreditlimitpass("");
                chmodel.setAltinvnumber(altinvoiceNumber);
                chmodel.setMust_sell_transId("0");
                chmodel.setFgseperate("N");
                chmodel.setRemarks("");
                chmodel.setLPO_NUMBER(Deliveryheader.get(i).getLpo_number());
                chmodel.setDelNoteInvoiceType(DocumentType);
                chmodel.setPch_ID("");
                chmodel.setMsa_id("");
                chmodel.setOoa_ID("");
                chmodel.setDocumentTypeChangeApprovalID("");
                chmodel.setPdApprovalID("");
                chmodel.setPaymentTermsChangeApprovalID("");
            }

            pKey = InvoiceHeaderTableAdapter.insertInvoiceHeader(chmodel);
            RouteTableAdapter.UpdateInvSequence();
            DateFormat df = new SimpleDateFormat("EEE, d MMM yyyy, HH:mm", Locale.US);
            String date = df.format(Calendar.getInstance().getTime());
            logFile.generateHeadLineLog("Invoice sequence number updation creation    Time: " + date);
            logFile.generateValueLog("inv seq updated");
            cusData = CustomerTableAdapter.getSingleCustomerType(customeId);
            if (cusData.getIsaltinvreq().equals("Y")) {
                RouteTableAdapter.UpdateAltInvSequence();
                DateFormat df1 = new SimpleDateFormat("EEE, d MMM yyyy, HH:mm", Locale.US);
                String date1 = df1.format(Calendar.getInstance().getTime());
                logFile.generateHeadLineLog("AlternateInvoice sequence number updation creation    Time: " + date1);
                logFile.generateValueLog("alt inv seq updated");
            }
            if (pKey > 0) {
                ArrayList<RecentSalesHomeModel> item_list = new ArrayList<>();
                item_list = RecentOrderDeliveryDetailTableAdapter.getRecentSalesItemsNew(saltrxnid);//headIdRecent
                ArrayList<SalesDetailDataModel> model = new ArrayList<>();
                for (int i = 0; i < item_list.size(); i++) {
                    //     SalesDetailDataModel model = new SalesDetailDataModel ();
                    SalesDetailDataModel list = new SalesDetailDataModel();
                    list.setCld_clr_id(String.valueOf(pKey));
                    list.setCld_itm_id(item_list.get(i).getCld_itm_id());
                    list.setCasePrice(item_list.get(i).getCasePrice());
//                    list.setTransactionType(item_list.get(i).getTransType());
                    list.setTransactionType("SL");
                    list.setPiecePrice(item_list.get(i).getPiecePrice());
                    list.setCaseQty(item_list.get(i).getCaseQty());
                    list.setPieceQty(item_list.get(i).getPieceQty());
                    list.setSelectedHigherUom(item_list.get(i).getSale_h_uom_id());
                    list.setSelectedLowerUom(item_list.get(i).getSale_l_uom_id());
                    list.setHigherUpc("0");
                    list.setLowerUpc("0");
                    list.setElgretcaseQty("0");
                    list.setElgretpieceQty("0");
                    list.setLineTotal(item_list.get(i).getSubtotal_od());
                    list.setVat_amt(item_list.get(i).getVatamount_od());

                    list.setOdd_TotalQty(item_list.get(i).getOdd_TotalQty());
                    list.setVatPercent(item_list.get(i).getVatPercent());
                    //list.setUpc(item_list.get(i).getUpc());
                    list.setSal_id(OrdID);
                    list.setSpa_prm_id("0");
                    list.setRsn_id("0");
                    list.setRet_Invoice_No("0");
                    list.setDiscount(item_list.get(i).getDiscount_od());
                    list.setPrd_SecurityDepositAmount("0");
                    //list.setVat_amt(item_list.get(i).getVat_amt());
                    list.setRetType("0");
                    list.setWeighing_item(item_list.get(i).getWeighingItem());

//                ByteArrayOutputStream stream= new ByteArrayOutputStream();
//                chequeImageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
//                byte[] byteArrayImg = stream.toByteArray();
//                            chequeImageBitmap = null;
//                            String encodedImg = Base64.encodeToString(byteArrayImg, Base64.DEFAULT);
//                String imgBase64 = Base64.encodeToString(item_list.get(0).getItem_img(), Base64.DEFAULT);
//                byte[] byteArrayImg = base64ToByteArray(imgBase64);//imageData
//                list.setItem_img(byteArrayImg);

                    list.setItem_img(null);

                    list.setStdCasePiece(RouteItemsSelUOMTableAdapter.getUomPrice(item_list.get(i).getCld_itm_id(), item_list.get(i).getSale_h_uom_id()));
                    list.setStdPiecePrice(RouteItemsSelUOMTableAdapter.getUomPrice(item_list.get(i).getCld_itm_id(), item_list.get(i).getSale_l_uom_id()));
                    list.setSellingCasePrice(RouteItemsSelUOMTableAdapter.getSellingPriceNew(item_list.get(i).getCld_itm_id(), item_list.get(i).getSale_h_uom_id(), customeId, payment_type));
                    list.setSellingPiecePrice(RouteItemsSelUOMTableAdapter.getSellingPriceNew(item_list.get(i).getCld_itm_id(), item_list.get(i).getSale_l_uom_id(), customeId, payment_type));
                    list.sethUomreturnPrice(RouteItemsSelUOMTableAdapter.getUomReturnPrice(item_list.get(i).getCld_itm_id(), item_list.get(i).getSale_h_uom_id(), customeId, payment_type));
                    list.setlUomreturnPrice(RouteItemsSelUOMTableAdapter.getUomReturnPrice(item_list.get(i).getCld_itm_id(), item_list.get(i).getSale_l_uom_id(), customeId, payment_type));
                    model.add(list);
                }
                InvoiceDetailTableAdapter.insertAllSalesDetails(model);
                if (Paymenttype.equals("CR")) {

                    ArCollectionMasterModel armodel = new ArCollectionMasterModel();
                    Double Bal =  Double.parseDouble(Grandtotal);
                    Double allocated = 0.0;
                    armodel.setCusID(customeId);
                    armodel.setInvBalance(String.valueOf(Bal));
                    armodel.setInvTotalAmt(String.valueOf(Grandtotal));
                    armodel.setPdcAmount("0.00");
                    armodel.setInvNumber(saltrxnid);
                    armodel.setInvId(transactionId + pKey);
                    armodel.setDate(DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_3));
                    ARCollectionTableMasterAdapter.insertArCollectionDataByTransaction(armodel);
                }

                if (Integer.parseInt(OrdID) > 0) {
                    Double Orderamount = 0.0;
                    Orderamount=Double.parseDouble(RecentOrderDeliveryHeaderTableAdapter.getOrderTotalAmount(customeId,String.valueOf(OrdID)));
                    //Orderamount = invamt1;
                    if (Orderamount > 0) {
                        CusOrderAmtTableAdapter.updateOrderAmount(customeId, -Orderamount);
                    }
                    RecentOrderDeliveryHeaderTableAdapter.updateIsDelivered(String.valueOf(OrdID), "Y");
                    String Deliverystatus = "";

                    Deliverystatus = "FD";

                    RecentOrderDeliveryHeaderTableAdapter.updateNotDeliveredtoDelivered(String.valueOf(OrdID), Deliverystatus);
                }
                SalesTransactionHeaderTableAdapter.deletetrxnhdr();
                SalesTransactionDetailTableAdapter.deletetrxndetail();
            }

            finish();

        }
        catch (Exception ex)
        {
            DateFormat df1 = new SimpleDateFormat("EEE, d MMM yyyy, HH:mm", Locale.US);
            String date1 = df1.format(Calendar.getInstance().getTime());
            logFile.generateHeadLineLog("Error delivery invoice convertion: " + date1);
            logFile.generateValueLog(ex.getLocalizedMessage());

            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
//
    }



    @Override
    public void intentPage(int pos) {
       // deleteSalesTable();
        Intent intent = new Intent(SelectOrderDeliveryActivity.this, SalesDeliveryActivity.class);
        intent.putExtra("customer_id", customeId);
        intent.putExtra("salID", recent_list.get(pos).getSalID());
        intent.putExtra("order_Number", recent_list.get(pos).getSalTxnId());
        intent.putExtra("headIdRecent", String.valueOf(recent_list.get(pos).getpKey()));
        intent.putExtra("isPage","orderDelivery");
        intent.putExtra("transaction_id", transactionId);
        intent.putExtra("payment_type", String.valueOf(recent_list.get(pos).getOrd_paymode()));
        intent.putExtra("exp_del_date", String.valueOf(recent_list.get(pos).getExpDelSate()));
        Log.d("payment_type", String.valueOf(recent_list.get(pos).getOrd_paymode()));
        startActivity(intent);
        finish();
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



    @Override
    public void Createinvoice(int pos, String saltrxid) {
        try {

            saltrxnidnew = saltrxid;
            posNew = pos;
            String lponumber = RecentOrderDeliveryHeaderTableAdapter.getLponumber(saltrxid);
            if (checkStockExits(saltrxnidnew)) {
                deleteSalesTableNew(posNew, saltrxnidnew);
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
    public void cancelorder() {

    }

    @Override
    public void convertOrderType(String type,String approvalID) {

    }

    @Override
    public void selectcashType(String approvalID) {

    }

    @Override
    public void convertDelNote(String approvalID) {

    }

    private Boolean checkStockExits(String id) {
        ArrayList<RecentSalesHomeModel> item_list = new ArrayList<>();
        item_list   = RecentOrderDeliveryDetailTableAdapter.getRecentSalesItemsNewWithvanstock(id);
        for (int i = 0; i < item_list.size(); i++) {
            if (Double.parseDouble(item_list.get(i).getOdd_TotalQty())>Double.parseDouble(item_list.get(i).getStockquantity()))
            {
                return false;
            }
        }
        return true;
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try {
            if (String.valueOf(tag).equals("proceed")) {
                if (checkStockExits(saltrxnidnew)) {
                    deleteSalesTableNew(posNew, saltrxnidnew);
                } else {
                    showAlertDialog(getResources().getString(R.string.Alert), getResources().getString(R.string.No_sufficient_van_stock), getResources().getString(R.string.ok), "", null);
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
        try {
            if (String.valueOf(tag).equals("proceedA")) {
                if (checkStockExits(saltrxnidnew)) {
                    deleteSalesTableNew(posNew, saltrxnidnew);
                } else {
                    showAlertDialog(getResources().getString(R.string.Alert), getResources().getString(R.string.No_sufficient_van_stock), "", getResources().getString(R.string.ok), null);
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
}