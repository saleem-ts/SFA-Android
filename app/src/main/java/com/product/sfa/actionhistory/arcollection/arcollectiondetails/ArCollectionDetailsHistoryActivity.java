package com.product.sfa.actionhistory.arcollection.arcollectiondetails;

import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentTransaction;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.Base64;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.BluetoothDevicesListActivity;
import com.product.sfa.DataSynchronizing;
import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.PdfCreatorActivity;
import com.product.sfa.Print;
import com.product.sfa.PrintMIP480;
import com.product.sfa.PrintMIP480forMIPOnly;
import com.product.sfa.R;
import com.product.sfa.actionhistory.arcollection.AHArCollectionListener;
import com.product.sfa.actionhistory.salesjob.AHvoidApprovalFragment;
import com.product.sfa.actionhistory.salesjob.AHvoidApprovalFragmentNew;
import com.product.sfa.actionhistory.salesjob.salesjobdetail.ShowImageDialogFragment2;
import com.product.sfa.customer.customeroperation.startexitprocess.VoidDialogFragment;
import com.product.sfa.customer.customeroperation.startexitprocess.VoidListener;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandising.helper.ShowImageDialogFragment;
import com.product.sfa.merchandisingothers.customerrequest.closedRequest.ClosedGeneralRequestAdapter;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.print.Rp4Printer;
import com.product.sfa.utils.sqlite.adapter.ARCollectionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ARCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BadStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ImageNewRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvoiceHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutBadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.OrderARInvoiceImageAndPdfTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ARCollectionTableMasterAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PrinterTableAdapter;
import com.product.sfa.utils.sqlite.model.ARCollectionDetailDataModel;
import com.product.sfa.utils.sqlite.model.ArCollectionMasterModel;
import com.product.sfa.utils.sqlite.model.BadStockDataModel;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.CustomerVisitStatusDataModel;
import com.product.sfa.utils.sqlite.model.LoadHeaderDataModel;
import com.product.sfa.utils.sqlite.model.PrinterDataModel;
import com.product.sfa.utils.sqlite.model.StockDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ImageDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.InsAHVoidDataKeys;
import static com.product.sfa.utils.volley.Constants.InsAHVoidPHP;
import static com.product.sfa.utils.volley.Constants.InsAHVoidTag;
import static com.product.sfa.utils.volley.Constants.voidARKeys;
import static com.product.sfa.utils.volley.Constants.voidARTag;

public class ArCollectionDetailsHistoryActivity extends AppCompact implements AHArCollectionListener, VoidListener,CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack , PrintMIP480.PrintCallBack,Rp4Printer.Rp4PrinterCallBack{

    private ArrayList<ARCollectionDetailDataModel> item_list = new ArrayList<>();
//    ReceiptImageViewAdapter receiptImageViewAdapter;

    private RecyclerView rvItems,rvReceiptImage;
    ImageView ivBack,ivMenu,ivSignImg,ivImageReceipt1,ivImageReceipt2;
    Button btnAlphabet;
    RelativeLayout rl_title,rlBack,rlViewFile,rlTransCurrency;
    String pKey,key1="",pass1="",pos,key="",pass="",uploadStatus,ArCollectionID,customerId,cusName,cusCode,transactionId,dateTime,chequeNo,chequeDate,bankName,paymentMode,collectedAmount,totalCollectedAmt,comment = "",voidFlag,cus_name_arabic,page,Baseamt,selectedCurrency="";
    String  PayModeSubType,createdDate;
    TextView tvActivityTitle, tvId,tvCusCode, tvName, tvPhone, tvDate, tvTime,tvTotalCollectionAmt,tvTotalCollectionAmtCurrency,tvMode,tvBankName,tvChequeNoVal,tvChequeDateVal,tvDivide1,tvDivider2,
            tvBank, tvChequeNo,tvChequeDate,tvVoidFlag,tvActive,tvComment,tvNoData,tvPreviewImage,
            tvPayModeSubType,tvcurrencyType,tvtransamount;
    TextView tvImgCash;
    View albView;
    RelativeLayout rlPdf;
    CardView cvPdf;
    ProgressBar progressBar;
    LanguageManager languageManager;
    String  pKeyGR = "0", pKeyBR = "0";
    private ArrayList<PrinterDataModel> printerlist = new ArrayList<>();

    private ArrayList<ArCollectionMasterModel> masterListWithAllStatus = new ArrayList<>();
    private static ArCollectionDetailsHistoryActivity activity;

    private ArCollectionDetailsHistoryAdapter ar_collection_ItemsAdapter;

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            ARCollectionDetailTableAdapter.init(this);
            ARCollectionHeaderTableAdapter.init(this);
            ARCollectionTableMasterAdapter.init(this);
            OrderARInvoiceImageAndPdfTableAdapter.init(this);
            LoadOutHeaderTableAdapter.init(this);
            LoadOutBadHeaderTableAdapter.init(this);
            LoadHeaderTableAdapter.init(this);
            StockTableAdapter.init(this);
            BadStockTableAdapter.init(this);
            CustomerVisitStatusTableAdapter.init(this);
            CustomerTableAdapter.init(this);
            PrinterTableAdapter.init(this);
            InvoiceHeaderTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_ar_collection_details_history);
            cast();
            getIntentValues();
            initValuesToViews();
            initCustomerRecyclerView();
            getcustomerdata();
            listener();
            if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }
    private void getIntentValues() {
        if (getIntent().hasExtra("pKey")) {
            pKey = getIntent().getStringExtra("pKey");
            customerId = getIntent().getStringExtra("customer_id");
            cusName = getIntent().getStringExtra("cus_name");
            cus_name_arabic = getIntent().getStringExtra("cus_name_arabic");
            cusCode = getIntent().getStringExtra("cus_code");
            voidFlag = getIntent().getStringExtra("voidFlag");
            transactionId = getIntent().getStringExtra("transaction_id");
            dateTime = getIntent().getStringExtra("datetime");
            paymentMode = getIntent().getStringExtra("mode");
            bankName = getIntent().getStringExtra("bankname");
            chequeNo = getIntent().getStringExtra("chequeno");
            chequeDate = getIntent().getStringExtra("chequedate");
            collectedAmount = getIntent().getStringExtra("collectedamount");
            comment = getIntent().getStringExtra("comment");
            uploadStatus = getIntent().getStringExtra("uploadStatus");
            ArCollectionID = getIntent().getStringExtra("ArCollectionID");
            PayModeSubType = getIntent().getStringExtra("SubType");
            pos = getIntent().getStringExtra("pos");
            page = getIntent().getStringExtra("page");
            createdDate = getIntent().getStringExtra("createdDate");
            Baseamt = getIntent().getStringExtra("baseAmount");
            selectedCurrency = getIntent().getStringExtra("selectedCurrency");


        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        pKey = savedInstanceState.getString("pKey");
        customerId = savedInstanceState.getString("customer_id");
        cusName = savedInstanceState.getString("cus_name");
        cus_name_arabic = savedInstanceState.getString("cus_name_arabic");
        voidFlag = savedInstanceState.getString("voidFlag");
        cusCode = savedInstanceState.getString("cus_code");
        transactionId = savedInstanceState.getString("transaction_id");
        dateTime = savedInstanceState.getString("datetime");
        paymentMode = savedInstanceState.getString("mode");
        bankName = savedInstanceState.getString("bankname");
        chequeNo = savedInstanceState.getString("chequeno");
        chequeDate = savedInstanceState.getString("chequedate");
        collectedAmount = savedInstanceState.getString("collectedamount");
        comment = savedInstanceState.getString("comment");
        uploadStatus = savedInstanceState.getString("uploadStatus");
        ArCollectionID = savedInstanceState.getString("ArCollectionID");
        PayModeSubType = savedInstanceState.getString("SubType");
        pos = savedInstanceState.getString("pos");
        page = savedInstanceState.getString("page");
        createdDate = savedInstanceState.getString("createdDate");


    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("pKey", pKey);
        outState.putString("customer_id", customerId);
        outState.putString("cus_name", cusName);
        outState.putString("cus_name_arabic", cus_name_arabic);
        outState.putString("voidFlag", voidFlag);
        outState.putString("cus_code", cusCode);
        outState.putString("transaction_id", transactionId);
        outState.putString("datetime", dateTime);
        outState.putString("mode", paymentMode);
        outState.putString("bankname", bankName);
        outState.putString("chequeno", chequeNo);
        outState.putString("chequedate", chequeDate);
        outState.putString("collectedamount", collectedAmount);
        outState.putString("comment", comment);
        outState.putString("uploadStatus", uploadStatus);
        outState.putString("ArCollectionID", ArCollectionID);
        outState.putString("SubType", PayModeSubType);
        outState.putString("pos", pos);
        outState.putString("page", page);
        outState.putString("createdDate", createdDate);


    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void getcustomerdata() {
        try{
            ArrayList<ARCollectionDetailDataModel> arList = new ArrayList<>();
            arList.addAll(ARCollectionDetailTableAdapter.getAllArCollectionDetailData(pKey));

            for (int i = 0; i < arList.size(); i++) {
                if(Double.parseDouble(arList.get(i).getAllocatedAmt()) != 0.00) {
                    ARCollectionDetailDataModel model = new ARCollectionDetailDataModel();
    //            model.setItm_name(CustomerItemsTableAdapter.getSingleItemName(customerId, arList.get(i).getItem_id()));
                    model.setInvNumber(arList.get(i).getInvNumber());
                    model.setInvDate(arList.get(i).getInvDate());
                    model.setInvAmt(arList.get(i).getInvAmt());
                    model.setAllocatedAmt(arList.get(i).getAllocatedAmt());
    //                model.setBalanceAmt(ARCollectionTableMasterAdapter.getBalanceAmt(arList.get(i).getInvId()));
                    model.setBalanceAmt(arList.get(i).getBalanceAmt());
                    item_list.add(model);
                }
    ////                for (int j = 0; j < arList.size(); j++) {
    ////                    double amt = Double.parseDouble(arList.get(j).getAllocatedAmt());
    ////                    if (amt != 0.0) {
    //                        item_list.add(model);
    ////                    } else {
    ////                    }
    //            if(Double.parseDouble(arList.get(i).getAllocatedAmt()) != 0.00)
    //            {
    //                item_list.add(arList.get(i));
    //            }
            }
            tvBankName.setText(" : " + bankName);
            tvChequeNoVal.setText(" : " + chequeNo);
            tvPayModeSubType.setText(" : " + PayModeSubType);
            DateTimeModel model4 = new DateTimeModel();
            model4.setValue(chequeDate);
            model4.setFromFormat(DateTimeModel.YYYYMMDD);
            model4.setToFormat(DateTimeModel.DDMMMYYYY);
            tvChequeDateVal.setText(DateTimeUtils.parseTwoDateFormats(model4));
    //        tvChequeDateVal.setText(" : " + chequeDate);
            Loggable.d("singledate"," " + chequeDate);
            tvTime.setVisibility(View.VISIBLE);
            if(languageManager.getLang().equals("en")){
            tvName.setText(cusName);}
            else{
            tvName.setText(cus_name_arabic);}
            tvCusCode.setText(cusCode);
            if(voidFlag.equals("0")){
                tvActive.setText(getResources().getString(R.string.Active));
                tvActive.setTextColor(Color.parseColor("#33C81B"));
            }
            else {
                tvActive.setText(getResources().getString(R.string.Void));
                tvActive.setTextColor(Color.parseColor("#F7350A"));
            }
            tvPhone.setText(ArCollectionID);
            totalCollectedAmt = String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double. parseDouble(collectedAmount));
            Loggable.d("date"," " +totalCollectedAmt);
            if(Baseamt.equals("0"))
                tvTotalCollectionAmt.setText("  " + collectedAmount);
            else
            tvTotalCollectionAmt.setText("  " + Baseamt);
            tvTotalCollectionAmtCurrency.setText(" : "+StartEndDayProcessSharedPref.getCurrency());
            DateTimeModel model2 = new DateTimeModel();
            model2.setValue(dateTime);
            model2.setFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS);
            model2.setToFormat(DateTimeModel.DDMMMYYYY);
            tvDate.setText(DateTimeUtils.parseTwoDateFormats(model2));
            DateTimeModel model3 = new DateTimeModel();
            model3.setValue(dateTime);
            model3.setFromFormat(DateTimeModel.YYYY_MM_DD_HH_MM_SS_SSS);
            model3.setToFormat(DateTimeModel.HH_MM);
            tvTime.setText(DateTimeUtils.parseTwoDateFormats(model3));
            if (paymentMode.equals("C"))
            {

                tvMode.setText(getResources().getString(R.string.cashh));
                if (PayModeSubType.equals("OP")){
    //                tvImgCash.setVisibility(View.VISIBLE);
                    tvBank.setVisibility(View.GONE);
                    tvChequeNo.setVisibility(View.GONE);
                    tvChequeDate.setVisibility(View.GONE);
                    tvBankName.setVisibility(View.GONE);
                    tvChequeDateVal.setVisibility(View.GONE);
                    tvChequeNoVal.setVisibility(View.GONE);
    //                tvPreviewImage.setVisibility(View.GONE);
                    tvPayModeSubType.setVisibility(View.VISIBLE);
                }
                else if (PayModeSubType.equals("HC")){
    //                tvImgCash.setVisibility(View.GONE);
                tvBank.setVisibility(View.GONE);
                tvChequeNo.setVisibility(View.GONE);
                tvChequeDate.setVisibility(View.GONE);
                tvBankName.setVisibility(View.GONE);
                tvChequeDateVal.setVisibility(View.GONE);
                tvChequeNoVal.setVisibility(View.GONE);
    //            tvPreviewImage.setVisibility(View.GONE);
                tvPayModeSubType.setVisibility(View.VISIBLE);}
                else{
    //                tvImgCash.setVisibility(View.VISIBLE);
                    tvBank.setVisibility(View.GONE);
                    tvChequeNo.setVisibility(View.GONE);
                    tvChequeDate.setVisibility(View.GONE);
                    tvBankName.setVisibility(View.GONE);
                    tvChequeDateVal.setVisibility(View.GONE);
                    tvChequeNoVal.setVisibility(View.GONE);
    //                tvPreviewImage.setVisibility(View.GONE);
                    tvPayModeSubType.setVisibility(View.VISIBLE);
                }


            }
            else
            {
                tvMode.setText(getResources().getString(R.string.chequee));
                tvBank.setVisibility(View.VISIBLE);
                tvChequeNo.setVisibility(View.VISIBLE);
                tvChequeDate.setVisibility(View.VISIBLE);
                tvBankName.setVisibility(View.VISIBLE);
                tvChequeDateVal.setVisibility(View.VISIBLE);
                tvChequeNoVal.setVisibility(View.VISIBLE);
    //            tvPreviewImage.setVisibility(View.VISIBLE);
    //            tvImgCash.setVisibility(View.GONE);
                tvPayModeSubType.setVisibility(View.GONE);
            }

            ar_collection_ItemsAdapter.notifyDataSetChanged();
            if(item_list.size()>0){
                tvNoData.setVisibility(View.GONE);
            }
            else {
                tvNoData.setVisibility(View.VISIBLE);
            }
            if ("".equals(selectedCurrency)) {
                rlTransCurrency.setVisibility(View.GONE);
            }
            else
            {
                tvcurrencyType.setText(selectedCurrency);
                tvtransamount.setText(collectedAmount);

            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        ivMenu = albView.findViewById(R.id.iv_menu);
        tvName = findViewById(R.id.tv_customer_name_fully_container);
        tvCusCode = findViewById(R.id.tv_cus_code_fully_container);
        tvPhone = findViewById(R.id.tv_customer_id_fully_container);
        tvDate = findViewById(R.id.tv_customer_date_fully_container);
        tvTime = findViewById(R.id.tv_customer_time_fully_container);
        tvTotalCollectionAmt = findViewById(R.id.tv_total_ar_amount_ar_collection_details_history);
        tvTotalCollectionAmtCurrency = findViewById(R.id.tv_total_ar_amount_base);
        tvMode = findViewById(R.id.tv_mode_value_ar_collection_details_history);
        tvBankName = findViewById(R.id.tv_bank_name_ar_collection_details_history);
        tvNoData = findViewById(R.id.tv_nodata_ar_collection_detail_history);
        tvChequeNoVal = findViewById(R.id.tv_cheque_no_ar_collection_details_history);
        tvChequeDateVal = findViewById(R.id.tv_check_date_value_ar_collection_details_history);
        tvChequeNo = findViewById(R.id.tv_cheque_ar_collection_details_history);
        tvChequeDate = findViewById(R.id.tv_check_date_ar_collection_details_history);
        tvBank = findViewById(R.id.tv_bank_ar_collection_details_history);
        tvComment = findViewById(R.id.tv_remarks_ar_collection_details_history);
        tvVoidFlag = findViewById(R.id.tv_void_loadin_history_adapter);
        tvActive = findViewById(R.id.tv_Active_loadin_history_adapter);
//        tvPreviewImage = findViewById(R.id.tv_prev_img_ar_collection_details_history);
//        tvImgCash = findViewById(R.id.tv_prev_img_cashs_ar_collection_details_history);
        tvPayModeSubType = findViewById(R.id.tv_mode_sub_type_ar_collection_details_history);
        rl_title = albView.findViewById(R.id.rl_title);
//        rlPdf = albView.findViewById(R.id.rl_pdf);
//        cvPdf = albView.findViewById(R.id.cv_pdf);
        new DismissKeyboard(this, findViewById(R.id.rl_ar_collection_details_history));
        progressBar = new ProgressBar(this);
        progressBar.setCancelable(false);
        languageManager = new LanguageManager(this);
        ivSignImg=findViewById(R.id.iv_imageGallery);
        ivImageReceipt1=findViewById(R.id.iv_receipt_img1);
        ivImageReceipt2=findViewById(R.id.iv_receipt_img2);
        rlViewFile=findViewById(R.id.rl_view_file);
        rlTransCurrency=findViewById(R.id.rl_trans_currency);
        tvcurrencyType=findViewById(R.id.tv_trans_currency_Type);
        tvtransamount=findViewById(R.id.tv_trans_currency_amount_value);
    }

    private void initValuesToViews() {
        if(page.equals("arKpi")){
            tvActivityTitle.setText(getResources().getString(R.string.AR_collection));
            ivMenu.setVisibility(View.INVISIBLE);
            tvComment.setMaxLines(1);
            tvComment.setEllipsize(TextUtils.TruncateAt.END);
            if(comment == null){
                tvComment.setText(getResources().getString(R.string.No_comments));
            }else{
                if(comment.equals("") ){
                    tvComment.setText(getResources().getString(R.string.No_comments));
                }else{
                    tvComment.setText(comment);
                }
            }
        }else if(page.equals("arAh")) {
            tvActivityTitle.setText(getResources().getString(R.string.AH_AR_Collection));
            ivMenu.setVisibility(View.VISIBLE);
            tvComment.setMaxLines(1);
            tvComment.setEllipsize(TextUtils.TruncateAt.END);
            if(comment == null){
                tvComment.setText(getResources().getString(R.string.No_comments));
            }else{
                if(comment.equals("") ){
                    tvComment.setText(getResources().getString(R.string.No_comments));
                }else{
                    tvComment.setText(comment);
                }
                if (voidFlag.equals("0")) {
                    ivMenu.setVisibility(View.VISIBLE);
                } else {
                    ivMenu.setVisibility(View.INVISIBLE);
                }
              }

            String signImage = ARCollectionHeaderTableAdapter.getSignatureImage(Integer.parseInt(pKey));
            try {
                Bitmap decodedBitmap = decodeBase64ToBitmap(signImage);

                if (decodedBitmap != null) {
                    ivSignImg.setImageBitmap(decodedBitmap);
                } else {
//                    Log.e("BitmapDecode", "Decoding failed: Bitmap is null");
//                    ivSignImg.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.image));
                    ivSignImg.setVisibility(View.GONE);


                }
            } catch (Exception e) {
                Log.e("BitmapDecode", "Decoding failed: " + e.getMessage());
            }
            if(paymentMode.equals("CASH")||paymentMode.equals("C")){
                byte[] ImgReceipt1 = ARCollectionHeaderTableAdapter.getImageReceipt(Integer.parseInt(pKey));
                byte[] ImgReceipt2 = ARCollectionHeaderTableAdapter.getImageReceipt2(Integer.parseInt(pKey));

                try {
                    Bitmap receipt1 = BitmapFactory.decodeByteArray(ImgReceipt1, 0, ImgReceipt1.length);
                    Bitmap receipt2 = BitmapFactory.decodeByteArray(ImgReceipt2, 0, ImgReceipt2.length);

                    if (receipt1 != null) {
                        ivImageReceipt1.setImageBitmap(receipt1);
                    } else {
//                        Log.e("BitmapDecode", "Decoding failed: Bitmap is null");
//                        ivImageReceipt1.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.image));
                        ivImageReceipt1.setVisibility(View.GONE);

                    }
                    if (receipt2 != null) {
                        ivImageReceipt2.setImageBitmap(receipt2);
                    } else {
//                        Log.e("BitmapDecode", "Decoding failed: Bitmap is null");
//                        ivImageReceipt2.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.image));
                        ivImageReceipt2.setVisibility(View.GONE);


                    }
                } catch (Exception e) {
                    Log.e("BitmapDecode", "Decoding failed: " + e.getMessage());
                }

            }
            else{
                byte[] ChequeReceipt1 = ARCollectionHeaderTableAdapter.getChequeImage1(Integer.parseInt(pKey));
                byte[] ChequeReceipt2 = ARCollectionHeaderTableAdapter.getChequeImage2(Integer.parseInt(pKey));
                try {
                    Bitmap cheque1 = BitmapFactory.decodeByteArray(ChequeReceipt1, 0, ChequeReceipt1.length);
                    Bitmap cheque2 = BitmapFactory.decodeByteArray(ChequeReceipt2, 0, ChequeReceipt2.length);

                    if (cheque1 != null) {
                        ivImageReceipt1.setImageBitmap(cheque1);
                    } else {
//                        Log.e("BitmapDecode", "Decoding failed: Bitmap is null");
//                        ivImageReceipt1.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.image));
                        ivImageReceipt1.setVisibility(View.GONE);

                    }
                    if (cheque2 != null) {
                        ivImageReceipt2.setImageBitmap(cheque2);
                    } else {
//                        Log.e("BitmapDecode", "Decoding failed: Bitmap is null");
//                        ivImageReceipt2.setImageDrawable(ContextCompat.getDrawable(this, R.drawable.image));
                        ivImageReceipt2.setVisibility(View.GONE);


                    }
                } catch (Exception e) {
                    Log.e("BitmapDecode", "Decoding failed: " + e.getMessage());
                }

            }
        }
    }



    private void initCustomerRecyclerView() {
        rvItems = findViewById(R.id.rv_items_ar_collection_details_history);
        setCustomerLayoutManager();
        ar_collection_ItemsAdapter = new ArCollectionDetailsHistoryAdapter(this, item_list);
        rvItems.setAdapter(ar_collection_ItemsAdapter);

//        rvReceiptImage = findViewById(R.id.rv_receipt_image);
//        rvReceiptImage.setLayoutManager(new GridLayoutManager(this,4));
//        receiptImageViewAdapter = new ReceiptImageViewAdapter(this, item_list);
//        rvReceiptImage.setAdapter(receiptImageViewAdapter);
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
        item_list.clear();
        ar_collection_ItemsAdapter.notifyDataSetChanged();
    }

    private void listener() {
        try{
            rlBack.setOnClickListener(view -> {
                finish();
            });
            tvComment.setOnClickListener(v -> {
                if (tvComment.getMaxLines() == 1){
                    tvComment.setMaxLines(Integer.MAX_VALUE);
                }
                else {
                    tvComment.setMaxLines(1);
                    tvComment.setEllipsize(TextUtils.TruncateAt.END);
                }

            });
            rlViewFile.setOnClickListener(v -> {
                byte[] attachment = OrderARInvoiceImageAndPdfTableAdapter.getAttachment(Integer.parseInt(pKey));
                if (attachment != null) {
                    ShowImageDialogFragment showImageDialogFragment = new ShowImageDialogFragment();
                    Bundle bundle = new Bundle();
                    bundle.putByteArray("image", attachment);
                    showImageDialogFragment.setArguments(bundle);
                    showImageDialogFragment.show(getSupportFragmentManager(), "showImage");
                } else {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Image_not_found),
                            getResources().getString(R.string.ok), "", "", "");
                }

            });
            tvComment.setOnClickListener(v -> {
                if (tvComment.getMaxLines() == 1){
                    tvComment.setMaxLines(Integer.MAX_VALUE);
                }
                else {
                    tvComment.setMaxLines(1);
                    tvComment.setEllipsize(TextUtils.TruncateAt.END);
                }

            });

            ivMenu.setOnClickListener(v -> {
                PopupMenu menuObject = new PopupMenu(this, v);
                CustomerDataModel cusData = CustomerTableAdapter.getSingleCustomerType(customerId);
                if (LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
                    if (cusData.getRcs_VoidEnable().equals("Y")){

                        if (voidFlag.equals("0")) {
                            pKeyGR = LoadOutHeaderTableAdapter.getStatus();
                            pKeyBR = LoadOutBadHeaderTableAdapter.getStatus();
                            ArrayList<BadStockDataModel> BadStockList = new ArrayList<>();
                            BadStockList = BadStockTableAdapter.getAllItems();
                            ArrayList<StockDataModel> StockList = new ArrayList<>();
                            //StockList = StockTableAdapter.getAllItems();
                            StockList = StockTableAdapter.getAllItemstock();
                            ArrayList<LoadHeaderDataModel> LoadList = new ArrayList<>();
                            LoadList = LoadHeaderTableAdapter.getAllLoadHeaderData();
                            //if (Integer.parseInt(pKeyGR) > 0 && Integer.parseInt(pKeyBR) > 0) {
                            if (Integer.parseInt(pKeyGR) > 0 || Integer.parseInt(pKeyBR) > 0) {
                                menuObject.inflate(R.menu.my_options_void_menu);
                            } else if (((Integer.parseInt(pKeyGR) > 0 || StockList.size() <= 0) && (Integer.parseInt(pKeyBR) > 0 || BadStockList.size() <= 0))) {

                                if (StartEndDayProcessSharedPref.getAppProcessComplete()) {
                                    menuObject.inflate(R.menu.my_options_void_menu);
                                } else {
                                    menuObject.inflate(R.menu.my_options_void_pdf);
                                    MenuItem menuItem = menuObject.getMenu().findItem(R.id.delete);
                                    SpannableString spanString = new SpannableString(menuItem.getTitle());
                                    spanString.setSpan(new ForegroundColorSpan(Color.parseColor("#F7350A")), 0, spanString.length(), 0);
                                    menuItem.setTitle(spanString);
                                }
                            } else {
                                menuObject.inflate(R.menu.my_options_void_pdf);
                                MenuItem menuItem = menuObject.getMenu().findItem(R.id.delete);
                                SpannableString spanString = new SpannableString(menuItem.getTitle());
                                spanString.setSpan(new ForegroundColorSpan(Color.parseColor("#F7350A")), 0, spanString.length(), 0);
                                menuItem.setTitle(spanString);
                            }
    //                    if(StartEndDayProcessSharedPref.getAppProcessComplete()){
    //                        menuObject.inflate(R.menu.my_options_void_menu);
    //                    }else {
    //                        menuObject.inflate(R.menu.my_options_void_pdf);
    //                    }
                        }
                }else{
                        menuObject.inflate(R.menu.my_options_void_menu);
                    }
                }else {
                    if (cusData.getRcs_VoidEnable().equals("Y"))
                    {

                        if (voidFlag.equals("0")) {
                            pKeyGR = LoadOutHeaderTableAdapter.getStatus();
                            pKeyBR = LoadOutBadHeaderTableAdapter.getStatus();
                            ArrayList<BadStockDataModel> BadStockList = new ArrayList<>();
                            BadStockList = BadStockTableAdapter.getAllItems();
                            ArrayList<StockDataModel> StockList = new ArrayList<>();
                            //StockList = StockTableAdapter.getAllItems();
                            StockList = StockTableAdapter.getAllItemstock();
                            ArrayList<LoadHeaderDataModel> LoadList = new ArrayList<>();
                            LoadList = LoadHeaderTableAdapter.getAllLoadHeaderData();
                            //if (Integer.parseInt(pKeyGR) > 0 && Integer.parseInt(pKeyBR) > 0) {
                            if (Integer.parseInt(pKeyGR) > 0 || Integer.parseInt(pKeyBR) > 0) {
                                menuObject.inflate(R.menu.print_menu);
                            }

    //                        else if (((Integer.parseInt(pKeyGR) > 0 || StockList.size() <= 0) && (Integer.parseInt(pKeyBR) > 0 || BadStockList.size() <= 0))) {

                            else if (StartEndDayProcessSharedPref.getAppProcessComplete()) {
                                    menuObject.inflate(R.menu.print_menu);
                            }
    //                            else {
    //                                menuObject.inflate(R.menu.my_options_menu_print_sales);
    //                                MenuItem menuItem = menuObject.getMenu().findItem(R.id.delete);
    //                                SpannableString spanString = new SpannableString(menuItem.getTitle());
    //                                spanString.setSpan(new ForegroundColorSpan(Color.parseColor("#F7350A")), 0, spanString.length(), 0);
    //                                menuItem.setTitle(spanString);
    //                            }
    //                        }
                            else {
                                menuObject.inflate(R.menu.my_options_menu_print_sales);
                                MenuItem menuItem = menuObject.getMenu().findItem(R.id.delete);
                                SpannableString spanString = new SpannableString(menuItem.getTitle());
                                spanString.setSpan(new ForegroundColorSpan(Color.parseColor("#F7350A")), 0, spanString.length(), 0);
                                menuItem.setTitle(spanString);
                            }
    //                    if(StartEndDayProcessSharedPref.getAppProcessComplete()){
    //                        menuObject.inflate(R.menu.print_menu);
    //                    }else {
    //                        menuObject.inflate(R.menu.my_options_menu_print_sales);
    //                    }
                        }
                }else{
                        menuObject.inflate(R.menu.print_menu);
                    }
                }

                // Hide the document_upload menu item
                MenuItem documentUploadItem = menuObject.getMenu().findItem(R.id.document_upload);
                documentUploadItem.setVisible(false);  // Hide the menu item

                menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                    @Override
                    public boolean onMenuItemClick(MenuItem item) {
                        switch ((item.getItemId())) {
                            case R.id.pdf:
                                if(LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
                                    Intent intent = new Intent(ArCollectionDetailsHistoryActivity.this, PdfCreatorActivity.class);
                                    intent.putExtra("pkey", String.valueOf(pKey));
                                    intent.putExtra("custid", customerId);
                                    intent.putExtra("pageFlag", "ar");
                                    startActivity(intent);
                                }
                                else{
                                    printerlist.clear();
                                    printerlist.addAll(PrinterTableAdapter.getPrinterDetails("RP"));
                                    if (printerlist.size() == 1) {
                                        String dupl_status = ARCollectionHeaderTableAdapter.getDuplicateStatus( String.valueOf(pKey));
                                        if (printerlist.get(0).getPrinterModel().equals("6824")) {
                                            progressBar.setCancelable(false);
                                            progressBar.setTitle("");
                                            progressBar.setDescription(getResources().getString(R.string.Printing_AR_Collection));
                                            progressBar.show();
                                            PrintMIP480 print = new PrintMIP480(ArCollectionDetailsHistoryActivity.this,  String.valueOf(pKey),  customerId, ArCollectionDetailsHistoryActivity.activity, dupl_status, printerlist.get(0).getMacID(), "ARReport",printerlist.get(0).getPrinterModel());
                                            print.printData();
                                        }
                                        else if (printerlist.get(0).getPrinterModel().equals("MIP")) {
                                            progressBar.setCancelable(false);
                                            progressBar.setTitle("");
                                            progressBar.setDescription(getResources().getString(R.string.Printing_AR_Collection));
                                            progressBar.show();
                                            PrintMIP480forMIPOnly print = new PrintMIP480forMIPOnly(ArCollectionDetailsHistoryActivity.this,  String.valueOf(pKey),  customerId, ArCollectionDetailsHistoryActivity.activity, dupl_status, printerlist.get(0).getMacID(), "ARReport",printerlist.get(0).getPrinterModel());
                                            print.printData();
                                        }
                                        else if (printerlist.get(0).getPrinterModel().equals("RP4")) {
                                            progressBar.setCancelable(false);
                                            progressBar.setTitle("");
                                            progressBar.setDescription(getResources().getString(R.string.Printing_AR_Collection));
                                            progressBar.show();
                                            String macAdd = printerlist.get(0).getMacID();
                                            String path = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + "/SFA/Print/RP4.pdf";
                                            Rp4Printer printer = new Rp4Printer(ArCollectionDetailsHistoryActivity.this, path, macAdd, "ar", String.valueOf(pKey), customerId, dupl_status);
                                            printer.print();
                                        }
                                    } else {
                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_RP_Added),
                                                getResources().getString(R.string.ok), "", "", null);

                                    }
                                }
                                return true;
                            case R.id.delete:
                                ArrayList<CustomerVisitStatusDataModel> onGoingTransaction_list = new ArrayList<>();
                                onGoingTransaction_list = CustomerVisitStatusTableAdapter.getOnGoingTransaction();
                                if(onGoingTransaction_list.size() > 0){
                                    showAlertDialog(getString(R.string.alert), CustomerTableAdapter.getSingleCustomerShortName(onGoingTransaction_list.get(0).getCusID()) + " - " + getResources().getString(R.string.is_in_progress),
                                            getResources().getString(R.string.ok), "", "", "");
                                }
                                else {
                                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                                        registerReceiver(broadcast_reciever, new IntentFilter("arCollectionAH"),Context.RECEIVER_NOT_EXPORTED);
                                    } else {
                                        registerReceiver(broadcast_reciever, new IntentFilter("arCollectionAH"));

//                                            registerReceiver(broadcast_reciever, new IntentFilter("salesAH"));
                                    }
//                                    registerReceiver(broadcast_reciever, new IntentFilter("arCollectionAH"));
                                    CheckNetworkStatus status = new CheckNetworkStatus(ArCollectionDetailsHistoryActivity.this);
                                    if (status.isConnected() != null) {
                                        DataSynchronizing dataSynchronizing = new DataSynchronizing(ArCollectionDetailsHistoryActivity.this, "arCollectionAH", ArCollectionDetailsHistoryActivity.activity);
                                        dataSynchronizing.callAllOfflineData();


                                    } else {
                                        Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

                                    }
                                    return true;
                                }
                        }
                        return true;
                    }
                });
                menuObject.show();
            });


    //        ivMenu.setOnClickListener(v -> {
    //           // cvPdf.setVisibility(View.VISIBLE);
    //
    //            PopupMenu menuObject = new PopupMenu(this,v);
    //            if (voidFlag.equals("0")){
    //                menuObject.inflate(R.menu.my_options_menu);
    //            }else{
    //                menuObject.inflate(R.menu.my_options_void_menu);
    //            }
    //            menuObject.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
    //                @Override
    //                public boolean onMenuItemClick(MenuItem item) {
    //                    switch ((item.getItemId())) {
    //                        case R.id.pdf:
    //                            if(LoginSharedPref.getEnablePrinterCusTransactionMode().equals("pdf")) {
    //                                Intent intent = new Intent(ArCollectionDetailsHistoryActivity.this, PdfCreatorActivity.class);
    //                                intent.putExtra("pkey", String.valueOf(pKey));
    //                                intent.putExtra("custid", customerId);
    //                                intent.putExtra("pageFlag", "ar");
    //                                startActivity(intent);
    //                            }
    //                            else{
    //                                //Printer
    //                            }
    //                            return true;
    //                        case R.id.delete:
    //                            ArrayList<CustomerVisitStatusDataModel> onGoingTransaction_list = new ArrayList<>();
    //                            onGoingTransaction_list = CustomerVisitStatusTableAdapter.getOnGoingTransaction();
    //                            if(onGoingTransaction_list.size() > 0){
    //                                showAlertDialog(getString(R.string.alert), CustomerTableAdapter.getSingleCustomerShortName(onGoingTransaction_list.get(0).getCusID()) + " - " + getResources().getString(R.string.is_in_progress),
    //                                        getResources().getString(R.string.ok), "", "", "");
    //                            }
    //                            else {
    //                                registerReceiver(broadcast_reciever, new IntentFilter("arCollectionAH"));
    //                                CheckNetworkStatus status = new CheckNetworkStatus(ArCollectionDetailsHistoryActivity.this);
    //                                if (status.isConnected() != null) {
    //                                    DataSynchronizing dataSynchronizing = new DataSynchronizing(ArCollectionDetailsHistoryActivity.this, "arCollectionAH", ArCollectionDetailsHistoryActivity.activity);
    //                                    dataSynchronizing.callAllOfflineData();
    //
    //
    //                                } else {
    //                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
    //                                            getResources().getString(R.string.ok), "", "", "");
    //                                }
    //                                return true;
    //                            }
    //                    }
    //                    return true;
    //                }
    //            });
    //            menuObject.show();
    //        });
    //        cvPdf.setOnClickListener(v -> {
    //            cvPdf.setVisibility(View.GONE);
    //            Intent intent = new Intent(ArCollectionDetailsHistoryActivity.this, PdfCreatorActivity.class);
    //            intent.putExtra("pkey",String.valueOf(pKey));
    //            intent.putExtra("custid",customerId);
    //            intent.putExtra("pageFlag","ar");
    //            startActivity(intent);
    //        });
            ivImageReceipt1.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if(paymentMode.equals("CASH")||paymentMode.equals("C")) {
                        byte[] byteArray = ARCollectionHeaderTableAdapter.getImageReceipt(Integer.parseInt(pKey));
                        if (byteArray != null) {
                            ShowImageDialogFragment showImageDialogFragment = new ShowImageDialogFragment();
                            Bundle bundle = new Bundle();
                            bundle.putByteArray("image", byteArray);
                            showImageDialogFragment.setArguments(bundle);
                            showImageDialogFragment.show(getSupportFragmentManager(), "showImage");
                        } else {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Image_not_found),
                                    getResources().getString(R.string.ok), "", "", "");
                        }
                    }
                    else{
                        byte[] byteArray = ARCollectionHeaderTableAdapter.getChequeImage1(Integer.parseInt(pKey));
                        if (byteArray != null) {
                            ShowImageDialogFragment showImageDialogFragment = new ShowImageDialogFragment();
                            Bundle bundle = new Bundle();
                            bundle.putByteArray("image", byteArray);
                            showImageDialogFragment.setArguments(bundle);
                            showImageDialogFragment.show(getSupportFragmentManager(), "showImage");
                        } else {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Image_not_found),
                                    getResources().getString(R.string.ok), "", "", "");
                        }

                    }

                }
            });
            ivImageReceipt2.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if(paymentMode.equals("CASH")||paymentMode.equals("C")) {
                        byte[] byteArray = ARCollectionHeaderTableAdapter.getImageReceipt2(Integer.parseInt(pKey));
                        if (byteArray != null) {
                            ShowImageDialogFragment showImageDialogFragment = new ShowImageDialogFragment();
                            Bundle bundle = new Bundle();
                            bundle.putByteArray("image", byteArray);
                            showImageDialogFragment.setArguments(bundle);
                            showImageDialogFragment.show(getSupportFragmentManager(), "showImage");
                        } else {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Image_not_found),
                                    getResources().getString(R.string.ok), "", "", "");
                        }
                    }
                    else{
                        byte[] byteArray = ARCollectionHeaderTableAdapter.getChequeImage2(Integer.parseInt(pKey));
                        if (byteArray != null) {
                            ShowImageDialogFragment showImageDialogFragment = new ShowImageDialogFragment();
                            Bundle bundle = new Bundle();
                            bundle.putByteArray("image", byteArray);
                            showImageDialogFragment.setArguments(bundle);
                            showImageDialogFragment.show(getSupportFragmentManager(), "showImage");
                        } else {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Image_not_found),
                                    getResources().getString(R.string.ok), "", "", "");
                        }

                    }

                }
            });
            ivSignImg.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                        String sign= ARCollectionHeaderTableAdapter.getSignatureImage(Integer.parseInt(pKey));
                        if (sign != null) {
                            ShowImageDialogFragment2 showImageDialogFragment = new ShowImageDialogFragment2();
                            Bundle bundle = new Bundle();
                            bundle.putString("image", sign);
                            showImageDialogFragment.setArguments(bundle);
                            showImageDialogFragment.show(getSupportFragmentManager(), "showImage");
                        } else {
                            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Image_not_found),
                                    getResources().getString(R.string.ok), "", "", "");
                        }


                }
            });
    //        tvPreviewImage.setOnClickListener(new View.OnClickListener() {
    //            @Override
    //            public void onClick(View v) {
    //                byte[] byteArray = ARCollectionHeaderTableAdapter.getSingleImage(Integer.parseInt(pKey));
    //                if(byteArray != null){
    //                    ShowImageDialogFragment showImageDialogFragment = new ShowImageDialogFragment();
    //                    Bundle bundle = new Bundle();
    //                    bundle.putByteArray("image", byteArray);
    //                    showImageDialogFragment.setArguments(bundle);
    //                    showImageDialogFragment.show(getSupportFragmentManager(), "showImage");
    //                }else{
    //                    showAlertDialog("", getResources().getString(R.string.Image_not_found),
    //                            getResources().getString(R.string.ok), "", "", "");
    //                }
    //
    //            }
    //        });
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    BroadcastReceiver broadcast_reciever = new BroadcastReceiver() {
        @Override
        public void onReceive(Context arg0, Intent intent) {
            try {
                String action = intent.getAction();
                if (action.equals("arCollectionAH")) {
                    unregisterReceiver(broadcast_reciever);
                  //  int count = ARCollectionHeaderTableAdapter.getCountWithConditionForLast(createdDate,customerId);
                    int count=0;
                    //String isexists= InvoiceHeaderTableAdapter.isdataexistwithcustomer(customerId);
                    if (count == 0) {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_delete_this_transaction),
                                getResources().getString(R.string.yes), getResources().getString(R.string.no), "delete", "");
                    }
//                    else {
                      //  if(isexists.equals("1")) {
//                            showAlertDialog("", getResources().getString(R.string.You_can_delete_only_latest_transaction_for_this_customer),
//                                    getResources().getString(R.string.ok), "", "", "");
                      //  }
                      //  else
                      //  {
                      //      showAlertDialog("", getResources().getString(R.string.Do_you_want_to_delete_this_transaction),
                      //              getResources().getString(R.string.yes), getResources().getString(R.string.no), "delete", "");
                       // }
//                    }

                }

            }
            catch(Exception ex)
            {

            }

        }
    };
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
                .show();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

        if (String.valueOf(tag).equals("delete")) {
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                CustomerDataModel cusData = CustomerTableAdapter.getSingleCustomerType(customerId);
                if(cusData.getCus_enforce_void().equals("Y")) {
                    if(LoginSharedPref.getrot_OverrideOnline().equals("Y")){
                        sendahvoidApprovalPhp(Integer.parseInt(pos));
                    }else {
                        VoidDialogFragment voidDialog = new VoidDialogFragment();
                        Bundle bundle = new Bundle();
                        bundle.putString("customer_id", customerId);
                        bundle.putString("feature_name", "Void");
                        bundle.putString("index", pos);
                        voidDialog.setArguments(bundle);
                        voidDialog.show(getSupportFragmentManager(), "Void");
                        return;
                    }

                }
                else {
                    callVoidPhp(0);
                }
            } else {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

            }
        }
    }


    private void sendahvoidApprovalPhp(int indx) {


        try{
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                if (!(isFinishing()) && !progressBar.isShowing()) {
                    progressBar.setCancelable(false);
                    progressBar.show();
                }
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + InsAHVoidPHP)
                        .setTag(InsAHVoidTag)
                        .setKeys(InsAHVoidDataKeys)
                        .setValues(new String[]{ArCollectionID,StartEndDayProcessSharedPref.getUdpId(),"AR",LoginSharedPref.getUsrId(),customerId,LoginSharedPref.getRotCompanyCode()})
                        .setListener(this)
                        .setLogfile(true)
                        .setSupplementary(indx)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok), "", InsAHVoidTag,"");
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public void callVoidPhp(int i) {
        try{
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.voidARPHP)
                    .setKeys(voidARKeys)
                    .setValues(new String[]{
                            LoginSharedPref.getUsrId(),
                            StartEndDayProcessSharedPref.getUdpId(),
                            ArCollectionID,"","",
                            getString(R.string.datakey)
                    })
                    .setTag(voidARTag)
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case voidARTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    showAlertDialog(getResources().getString(R.string.alert), response,
                            getResources().getString(R.string.ok), "", "", "");
                } else {

                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.voidARJson,
                            Constants.JSON_ARRAY_RESULT);

                    if (Integer.parseInt(res[0][0]) > 0) {
//                        ARCollectionTableMasterAdapter.getUpdateInvoiceAmt(String.valueOf(pKey));
//                        ARCollectionHeaderTableAdapter.updatevoidflagAH(Integer.parseInt(pKey));
                        voidFlag = "1";
                        tvActive.setText(getResources().getString(R.string.Void));
                        tvActive.setTextColor(Color.parseColor("#F7350A"));
                        voidInLocalDBAr(String.valueOf(pKey));

                        Intent intent = new Intent("voidARBM");
                        intent.putExtra("pos", pos);
                        LocalBroadcastManager.getInstance(this).sendBroadcast(intent);
                        finish();


                    } else {
                        showAlertDialog(res[0][1], res[0][2],
                                getResources().getString(R.string.ok), "", "", "");
                    }
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                }
            }
            break;
            case Constants.InsAHVoidTag: {
                int sup = (int) supplementary;
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                            getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.InsAHVoidTag, null);
                } else {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.InsAHVoidJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        if (res[0][1].contains("Success")) {
                            //int sup = (int) supplementary;
                            //invoiceListAdapter.notifyItemChanged(sup);
//                            AHvoidApprovalFragment newDialogFragment = new AHvoidApprovalFragment();
                            AHvoidApprovalFragmentNew newDialogFragment = new AHvoidApprovalFragmentNew();
                            Bundle bundle1 = new Bundle();
                            bundle1.putString("cusId",customerId);
                            bundle1.putString("TrnNumber",ArCollectionID);
                            bundle1.putString("index",String.valueOf(sup));
                            newDialogFragment.setArguments(bundle1);
                            FragmentTransaction transaction =this.getSupportFragmentManager().beginTransaction();
                            newDialogFragment.show(transaction, "New_Dialog_Fragment");

                        } else {
                            showAlertDialog(res[0][1], res[0][2], getResources().getString(R.string.ok), "", "", null);
                        }
                    }
                }

            }
            break;
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }
        switch (String.valueOf(tag)) {
            case voidARTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage,
                        getResources().getString(R.string.ok), "", "", "");
            }
            break;
            case InsAHVoidTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage,
                        getResources().getString(R.string.ok), "", "", "");
            }
            break;
        }
    }

    public void voidInLocalDBAr(String headid){
//        ArrayList<ARCollectionDetailDataModel> arList = new ArrayList<>(ARCollectionDetailTableAdapter.getAllArCollectionDetailData(headid));
//        ArrayList<ArCollectionMasterModel> masterList = new ArrayList<>( ARCollectionTableMasterAdapter.getARMasterData(arList.get(0).getCusID()));
//        for (int i = 0; i < masterList.size(); i++) {
//            for (int j = 0; j < arList.size(); j++) {
//                if (masterList.get(i).getInvId().equals(arList.get(j).getInvId())) {
//                    Double masterBal = Double.parseDouble(masterList.get(i).getInvBalance());
//                    Double detailBal = Double.parseDouble(arList.get(i).getAllocatedAmt());
//                    Double revertedBal = masterBal + detailBal;
//                    masterList.get(i).setInvBalance(String.format(Locale.US,"%"+StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(String.valueOf(revertedBal))));
//                    long row = ARCollectionTableMasterAdapter.revertBalanceOfInvoices(masterList.get(i).getInvId(), masterList.get(i).getInvBalance(),detailBal,"PaymentMode");
//
//                }
//                String amount=ARCollectionHeaderTableAdapter.getCollectedCashAmount(Integer.parseInt(headid));
//                CustomerDataModel cusData = CustomerTableAdapter.getSingleCustomerType(arList.get(0).getCusID());
//                double usedcreditlimit=Double.parseDouble(cusData.getRcs_UsedCreditLimit());
//                double finalamount=usedcreditlimit+Double.parseDouble(amount);
//                CustomerTableAdapter.updateUsedCreditLimit(arList.get(0).getCusID(), String.valueOf(finalamount));
//                ARCollectionHeaderTableAdapter.updatevoidflag(Integer.parseInt(headid),key,pass);
//            }
//        }
        try{
            ArrayList<ARCollectionDetailDataModel> arList = new ArrayList<>(ARCollectionDetailTableAdapter.getAllArCollectionDetailData(headid));
            String PaymentMode=ARCollectionHeaderTableAdapter.getPaymentModeFormCollectionHeader(Integer.parseInt(headid));
            masterListWithAllStatus.clear();
            masterListWithAllStatus = ARCollectionTableMasterAdapter.getARMasterDataWithAllStatus(arList.get(0).getCusID());
            for (int i = 0; i < masterListWithAllStatus.size(); i++) {
                for (int j = 0; j < arList.size(); j++) {
                    if (masterListWithAllStatus.get(i).getInvId().equals(arList.get(j).getInvId())) {
                        Loggable.d("Match Found, Master: " + masterListWithAllStatus.get(i).getInvId() + "Pos: " + i + "DetailTb: " + arList.get(j).getInvId() + " Pos:" + j);
                        Double masterBal = 0.00;
                        masterBal = Double.parseDouble(masterListWithAllStatus.get(i).getInvBalance());
    //                        if(masterListWithAllStatus.get(i).getStatus().equals("1"))
    //                        {
    //                            masterBal url= Double.parseDouble(masterListWithAllStatus.get(i).getInvBalance());
    //                        }
    //                        else {

                        //                       }
                        Double detailBal = Double.parseDouble(arList.get(j).getAllocatedAmt());
                        Double revertedBal = 0.00;
                        if (masterListWithAllStatus.get(i).getStatus().equals("1"))
                        {
                            revertedBal = masterBal;
                        }
                        else {
                            revertedBal = masterBal + detailBal;
                        }
                        masterListWithAllStatus.get(i).setInvBalance(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(String.valueOf(revertedBal))));
                        //long row = ARCollectionTableMasterAdapter.revertBalanceOfInvoices(masterListWithAllStatus.get(i).getInvId(), masterListWithAllStatus.get(i).getInvBalance());
                        //long row = ARCollectionTableMasterAdapter.revertBalanceOfInvoices(masterListWithAllStatus.get(i).getInvId(), String.valueOf(revertedBal), detailBal,PaymentMode);
                        long row = ARCollectionTableMasterAdapter.revertBalanceOfInvoices(masterListWithAllStatus.get(i).getInvNumber(), String.valueOf(revertedBal), detailBal,PaymentMode);

                        Loggable.d("Reverted master row pKey: " + masterListWithAllStatus.get(i).getpKey() + ", no.of row updated: " + row);
                    }
                }
            }

            String amount=ARCollectionHeaderTableAdapter.getCollectedCashAmount(Integer.parseInt(headid));
            CustomerDataModel cusData = CustomerTableAdapter.getSingleCustomerType(arList.get(0).getCusID());
            double usedcreditlimit=Double.parseDouble(cusData.getRcs_UsedCreditLimit());
            double finalamount=usedcreditlimit+Double.parseDouble(amount);
            CustomerTableAdapter.updateUsedCreditLimit(arList.get(0).getCusID(), String.valueOf(finalamount));
            ARCollectionHeaderTableAdapter.updatevoidflag(Integer.parseInt(headid),key,pass);
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    @Override
    public void viewPdfArCollection(int Pos, String arNo) {

    }

    @Override
    public void delete(int pos) {
//        ArrayList<CustomerVisitStatusDataModel> onGoingTransaction_list = new ArrayList<>();
//        onGoingTransaction_list = CustomerVisitStatusTableAdapter.getOnGoingTransaction();
//        if (onGoingTransaction_list.size() > 0) {
//            new CustomAlertDialog.Builder()
//                    .with(this)
//                    .setTitle(getResources().getString(R.string.alert))
//                    .setDescription(CustomerTableAdapter.getSingleCustomerShortName(onGoingTransaction_list.get(0).getCusID()) + " - " + getResources().getString(R.string.is_in_progress))
//                    .setPositiveButtonText(getResources().getString(R.string.ok))
//                    .setTag("")
//                    .setListener(this)
//                    .isCancelable(false)
//                    .show();
//        }else {
//
//            //int count = ARCollectionHeaderTableAdapter.getCountWithCondition(String.valueOf(ARHeaderArrayList.get(pos).getpKey()),
//            //        ARHeaderArrayList.get(pos).getCusID());
//            //if (count == 0) {
//            int countlast = ARCollectionHeaderTableAdapter.getCountWithConditionForLast(String.valueOf(dateTime),
//                    customerId);
//            if (countlast == 0) {
//                if (uploadStatus.equals("1")) {
//                    showAlertDialog("", getResources().getString(R.string.Do_you_want_to_delete_this_transaction),
//                            getResources().getString(R.string.yes), getResources().getString(R.string.no), "delete", String.valueOf(pos));
//                } else {
//                    showAlertDialog("", getResources().getString(R.string.The_AR_transaction_not_found_please_check_whether_the_AR_is_synced_or_not),
//                            getResources().getString(R.string.ok), "", "", "");
//                }
//            }
//            else
//            {
//                showAlertDialog("", getResources().getString(R.string.You_can_delete_only_latest_transaction_for_this_customer),
//                        getResources().getString(R.string.ok), "", "", "");
//            }
//            //} else {
//            //    showAlertDialog("", getResources().getString(R.string.You_can_delete_only_latest_transaction_for_this_customer),
//            //            getResources().getString(R.string.ok), "", "", "");
//            //}
//        }
    }

    @Override
    public void callVoidPhpNew(int pos, String key, String pass) {
        try{
            key1=key;
            pass1=pass;
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.voidARPHP)
                    .setKeys(voidARKeys)
                    .setValues(new String[]{
                            LoginSharedPref.getUsrId(),
                            StartEndDayProcessSharedPref.getUdpId(),
                            ArCollectionID,key1,pass1,
                            getString(R.string.datakey)
                    })
                    .setTag(voidARTag)
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    @Override
    public void callback(String salno, String index) {
        voidFlag = "1";
        tvActive.setText(getResources().getString(R.string.Void));
        tvActive.setTextColor(Color.parseColor("#F7350A"));
        voidInLocalDBAr(String.valueOf(pKey));

        Intent intent = new Intent("voidARBM");
        intent.putExtra("pos", index);
        LocalBroadcastManager.getInstance(this).sendBroadcast(intent);
        finish();
    }

    @Override
    public void OnSuccessPrinting(String msg) {
        runOnUiThread(new Runnable(){
            @Override
            public void run(){
                if(progressBar.isShowing()){
                    progressBar.dismiss();
                }

                showAlertDialog(getResources().getString(R.string.alert),msg, getResources().getString(R.string.ok),
                        "", "","");
            }
        });

    }

    @Override
    public void OnErrorPrinting(String msg, String id, String cusid) {
        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }

//                showAlertDialog(getResources().getString(R.string.alert), msg, getResources().getString(R.string.ok),
//                        "", "", "");
                Intent intent = new Intent(ArCollectionDetailsHistoryActivity.this, BluetoothDevicesListActivity.class);
                intent.putExtra("Print", "ARReport");
                intent.putExtra("printcustid", cusid);
                intent.putExtra("printpkey", id);
                startActivity(intent);
            }
        });
    }

    @Override
    public void OnErrorPrinting(String msg) {
        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }

                showAlertDialog(getResources().getString(R.string.alert), msg, getResources().getString(R.string.ok),
                        "", "", "");
            }
        });
    }
    private Bitmap decodeBase64ToBitmap(String base64ImageData) {
        byte[] decodedBytes = Base64.decode(base64ImageData, Base64.DEFAULT);
        return BitmapFactory.decodeByteArray(decodedBytes, 0, decodedBytes.length);
    }
}