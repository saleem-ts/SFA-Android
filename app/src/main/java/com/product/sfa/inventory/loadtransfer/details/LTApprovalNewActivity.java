package com.product.sfa.inventory.loadtransfer.details;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetLodTransReqApprovalHeaderStatusPHP;
import static com.product.sfa.utils.volley.Constants.GetLodTransReqApprovalHeaderStatusTag;
import static com.product.sfa.utils.volley.Constants.GetLodtransRequestApprovalStatusPHP;
import static com.product.sfa.utils.volley.Constants.GetLodtransRequestApprovalStatusTag;
import static com.product.sfa.utils.volley.Constants.GetPostLodtransSignandRemarkPHP;
import static com.product.sfa.utils.volley.Constants.GetPostLodtransSignandRemarkTag;
import static com.product.sfa.utils.volley.Constants.InsVanStockTag;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.util.Base64;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.ApprovalStatusList;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.ApprovalListener;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadtransfer.ItemApprovalStatusTableAdapter;
import com.product.sfa.inventory.loadtransfer.LoadTransferListener;
import com.product.sfa.inventory.loadtransfer.batch.BadReturnBatch.LoadTransferBRBatchDataModel;
import com.product.sfa.inventory.loadtransfer.batch.BadReturnBatch.LoadTransferBRBatchTableAdapter;
import com.product.sfa.inventory.loadtransfer.batch.LoadTransferBatchDataModel;
import com.product.sfa.inventory.loadtransfer.batch.LoadTransferBatchTableAdapter;
import com.product.sfa.inventory.loadtransfer.details.goodNew.LoadTransferGDConfirmNewFragment;
import com.product.sfa.inventory.vanstock.goodstock.VanGoodStockArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.BadStockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BadStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutBadDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutBadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteTableAdapter;
import com.product.sfa.utils.sqlite.model.LoadOutBadDetailsDataModel;
import com.product.sfa.utils.sqlite.model.LoadOutDetailsDataModel;
import com.product.sfa.utils.sqlite.model.PreviousReturnDetailsDataModel;
import com.product.sfa.utils.sqlite.model.StockDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;

public class LTApprovalNewActivity extends AppCompatActivity implements LoadTransferListener,LoadTransferGDConfirmFragmentListener,CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack, ApprovalListener {
    private RecyclerView rvItems;
    private ArrayList<StockDataModel> vanStock_list = new ArrayList<>();
    int totalItemsCount=0,approvedItemsCount=0,rejectedItemsCount=0;
    ImageView ivBack;
    TextView tv_status,tvActivityTitle,tvTotalAmount,tvSubTotalAmt,tvVatAmt,tvInvoiceNo;
    TextView tv_total_items_count,tv_approved_count,tv_rejected_count,tvTransferDate,tvTransferNumber;
    Button btnProceed;
    View footerWidget;

    String cusId,transactionId,payment_type,isPage,PageName,Subtotal,Vat,Total,transId,retType,type,transactionNo,createdDate;

    RelativeLayout rl_title,rlBack,rl_refresh;
    View albView;

    String comment1,headerid;
    Bitmap SignImageBitmap;
    int x=0;
    private ArrayList<VanGoodStockArrayList> itemList = new ArrayList<>();
    String[] itemName = {"Shirt","Shirt","Shirt","Shirt","Shirt","Shirt","Shirt","Shirt"};
    String[] orderType = {"G","B","B","G","G","B","B","G"};
    String[] invoiceNo = {"123456123456","123456123456","123456123456","123456123456","123456123456","123456123456","123456123456","123456123456"};
    String[] reason = {"ECS","EXP","EXP","EXP","EXP","EXP","EXP","EXP"};
    String[] caseQty = {"1","1","1","1","1","1","1","1"};
    String[] pieceQty = {"1","1","1","1","1","1","1","1"};
    String[] amount = {"120.00","120.00","120.00","120.00","120.00","120.00","120.00","120.00"};
    ProgressBar progressBar;
    private LogFile logFile;
    LanguageManager languageManager;
    String headerId;
    private LTApprovalNewAdapter approvalAdapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            TempLoadTransferTableAdapter.init(this);
            ItemApprovalStatusTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            BadStockTableAdapter.init(this);
            LoadOutBadHeaderTableAdapter.init(this);
            LoadOutBadDetailsTableAdapter.init(this);
            StockTableAdapter.init(this);
            LoadOutHeaderTableAdapter.init(this);
            LoadOutDetailsTableAdapter.init(this);
            RouteTableAdapter.init(this);
            StockBatchTableAdapter.init(this);
            BadStockBatchTableAdapter.init(this);
            LoadTransferBRBatchTableAdapter.init(this);
            LoadTransferBatchTableAdapter.init(this);
            setContentView(R.layout.activity_approval_load_transfer);
            getIntentValues();
            cast();
            initValuesToViews();
            initCustomerRecyclerView();
            getConfirmData();
            listeners();

//        tvSubTotalAmt.setText(Subtotal);
//        tvVatAmt.setText(Vat);
//        tvTotalAmount.setText(Total);
//
//        tvSubTotalAmt.setText("-" + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(Subtotal)) + " ");
//        tvVatAmt.setText("" + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(Vat)) + " ");
//        tvTotalAmount.setText(StartEndDayProcessSharedPref.getCurrency() + " -"  + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(Total)) + " ");
            btnProceed.setVisibility(View.GONE);
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e),getResources().getString(R.string.ok), "", "");

        }
    }

    public void getConfirmData() {
//        try {
            ArrayList<VanGoodStockArrayList> list = new ArrayList<>();
            list.clear();
            itemList.clear();
            list = TempLoadTransferTableAdapter.getConfirmData(String.valueOf(transId));
            for (int i = 0; i < list.size(); i++) {
                VanGoodStockArrayList model = new VanGoodStockArrayList();
                if (languageManager.getLang().equals("en")) {
                    model.setItemName(RouteItemsTableAdapter.getSingleItemName(list.get(i).getItem_id()));
                } else {
                    model.setItemName(RouteItemsTableAdapter.getSingleArabicItemName(list.get(i).getItem_id()));
                }
                model.setArabicItemName(RouteItemsTableAdapter.getSingleArabicItemName(list.get(i).getItem_id()));
                model.setItem_id(list.get(i).getItem_id());
                model.setItemCode(RouteItemsTableAdapter.getSingleItemCode(list.get(i).getItem_id()));
                model.setSpec(RouteItemsTableAdapter.getSpecValue(list.get(i).getItem_id()));
                model.setCatId(list.get(i).getCatId());
                model.setSubCatId(list.get(i).getSubCatId());

                model.setCurntStkUomH(list.get(i).getCurntStkUomH());
                model.setCurntStkQtyH(list.get(i).getCurntStkQtyH());
                model.setBalVanUomH(list.get(i).getBalVanUomH());
                model.setBalVanHQty(list.get(i).getBalVanHQty());

                model.setCurntStkUomL(list.get(i).getCurntStkUomL());
                model.setCurntStkQtyL(list.get(i).getCurntStkQtyL());
                model.setBalVanUomL(list.get(i).getBalVanUomL());
                model.setBalVanLQty(list.get(i).getBalVanLQty());

                model.setOffloadUomH(list.get(i).getOffloadUomH());
                model.setOffloadUomL(list.get(i).getOffloadUomL());
                model.setOffloadHQty(list.get(i).getOffloadHQty());
                model.setOffloadLQty(list.get(i).getOffloadLQty());
                model.setWeighingItem(list.get(i).getWeighingItem());


                model.setIndex(String.valueOf(i));
//            if(x==0){
                model.setApproval_status("");
//            }
//            else
                {
                    if (ItemApprovalStatusTableAdapter.IsItemExistsInDbSales(list.get(i).getItem_id()) > 0) {
                        String priceChangeStatus = ItemApprovalStatusTableAdapter.getApprovalStatus(list.get(i).getItem_id());
                        if (priceChangeStatus.equals("0") || priceChangeStatus.equals("")) {
                            model.setApproval_status("");
                        } else {
                            model.setApproval_status(priceChangeStatus);
                            if (priceChangeStatus.equals("R")) {
                                model.setBalVanLQty(list.get(i).getCurntStkQtyL());
                                model.setBalVanHQty(list.get(i).getCurntStkQtyH());
                                model.setBalVanUomH(list.get(i).getCurntStkUomH());
                                model.setBalVanUomL(list.get(i).getCurntStkUomL());
                                model.setOffloadHQty("0");
                                model.setOffloadLQty("0");
                            }
                        }
                    }
                }
                itemList.add(model);

//                tv_approved_count.setText(String.valueOf(approvedItemsCount));
//                tv_rejected_count.setText(String.valueOf(rejectedItemsCount));
            }
            tv_total_items_count.setText(String.valueOf(list.size()));
            approvalAdapter.notifyDataSetChanged();
//        }
//        catch (Exception e){
//            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e),getResources().getString(R.string.ok), "", "");
//
//        }
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("transId")) {

            isPage = getIntent().getStringExtra("isPage");
            type = getIntent().getStringExtra("type");
            transId = getIntent().getStringExtra("transId");
            transactionNo = getIntent().getStringExtra("transactionNo");
            createdDate = getIntent().getStringExtra("createdDate");
        } else {
            throw new RuntimeException("No transId has been send via intent");
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        cusId = savedInstanceState.getString("customer_id");
        transactionId = savedInstanceState.getString("transaction_id");
        payment_type = savedInstanceState.getString("payment_type");
        isPage = savedInstanceState.getString("isPage");
        type = savedInstanceState.getString("type");
        PageName = savedInstanceState.getString("PageName");
        Subtotal = savedInstanceState.getString("Subtotal");
        Vat = savedInstanceState.getString("Vat");
        Total = savedInstanceState.getString("Total");
        transId = savedInstanceState.getString("transId");
        retType = savedInstanceState.getString("retType");


    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", cusId);
        outState.putString("transaction_id", transactionId);
        outState.putString("payment_type", payment_type);
        outState.putString("isPage", isPage);
        outState.putString("type", type);

        outState.putString("PageName", PageName);
        outState.putString("Subtotal", Subtotal);
        outState.putString("Vat", Vat);
        outState.putString("Total", Total);
        outState.putString("transId", transId);
        outState.putString("retType", retType);

    }

    private void initCustomerRecyclerView() {
//        try {
            rvItems = findViewById(R.id.rv_items_load_transfer);
            setCustomerLayoutManager();
            approvalAdapter = new LTApprovalNewAdapter(this, itemList, isPage);
            rvItems.setAdapter(approvalAdapter);
//        }
//        catch (Exception e){
//            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e),getResources().getString(R.string.ok), "", "");
//
//        }


    }

    private void listeners(){
//        try {

            rlBack.setOnClickListener(view -> {

                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.do_u_want_to_cancel_this_transfer), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back");
            });

            rl_refresh.setOnClickListener(view -> {
                getApprovalStatus();
            });
            btnProceed.setOnClickListener(view -> {
                if (!isData()) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.there_is_no_transfer_quantity), getResources().getString(R.string.ok), "", "");
                } else {

                    if (LoginSharedPref.getEnableLoadtransferSign().equals("Y")) {
                        LoadTransferGDConfirmNewFragment confirmDialog = new LoadTransferGDConfirmNewFragment();
                        confirmDialog.show(getSupportFragmentManager(), "StartDayFailAlert");
                    } else {
                        progressBar.setCancelable(false);
                        progressBar.show();
                        setUpdate("", null);
//                        insertLoadOutCall("", null);

                    }
                }
            });
//        }
//        catch (Exception e){
//            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e),getResources().getString(R.string.ok), "", "");
//
//        }


    }



    private void setUpdate(String comment, Bitmap img) {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {

            progressBar.setCancelable(false);
            if (!progressBar.isShowing()) {
                progressBar.show();
            }


            String sign = "", commnt = "";
            if (LoginSharedPref.getEnableLoadtransferSign().equals("Y")) {
                ByteArrayOutputStream stream = new ByteArrayOutputStream();
                img.compress(Bitmap.CompressFormat.JPEG, 100, stream);
                byte[] byteArray2 = stream.toByteArray();
                String encoded2 = Base64.encodeToString(byteArray2, Base64.DEFAULT);
                sign = encoded2;
                commnt = comment;
                SignImageBitmap = img;
                comment1 = comment;
            }else {
                sign = "";
                commnt = "";
            }
            String userID = LoginSharedPref.getUsrId();

            new CustomVolleyRequest.Builder()
                    .with(getApplicationContext())
                    .setUrl(URLNEW + GetPostLodtransSignandRemarkPHP)
                    .setTag(GetPostLodtransSignandRemarkTag)
                    .setKeys(Constants.GetPostLodtransSignandRemarkKeys)
                    .setValues(new String[]{transId, LoginSharedPref.getUsrId(),sign,commnt})
                    .setListener(this)
                    .setLogfile(true)
                    //.setSupplementary(i)
                    .start();
        } else {
            //showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
            //        getResources().getString(R.string.ok), "", Constants.UserListTag);
        }
    }

    public void insertLoadOutCall(String comment, Bitmap img) {
        try {

            String Type = "";
            if (type.equals("Bad")) {
                Type = "BD";
                headerId = "LTB-" + DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS);


            } else {
                Type = "GD";
                headerId = "LTG-" + DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS);

            }

            String sign = "", commnt = "";
            if (LoginSharedPref.getEnableLoadtransferSign().equals("Y")) {
                if (img != null) {
                    ByteArrayOutputStream stream = new ByteArrayOutputStream();
                    img.compress(Bitmap.CompressFormat.JPEG, 100, stream);
                    byte[] byteArray2 = stream.toByteArray();
//        img = null;
                    String encoded2 = Base64.encodeToString(byteArray2, Base64.DEFAULT);
                    sign = encoded2;
                    SignImageBitmap = img;

                }
                commnt = comment;
                comment1 = comment;
            } else {
                sign = "";
                commnt = "";
            }
            String userID = LoginSharedPref.getUsrId();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.InsLoadTransferGoodPHP)
                    .setTag(Constants.InsLoadTransferGoodTag)
                    .setKeys(Constants.InsLoadTransferGoodRequestKeys)
                    .setValues(new String[]{userID, StartEndDayProcessSharedPref.getUdpId(), LoginSharedPref.getRouteId(), Type, getLoadTransferGoodItemsJson(), sign, commnt, headerId, getItemBatchInfo(), getString(R.string.datakey), LoginSharedPref.getRotCompanyCode(),headerid})
                    .setListener(this)
                    .setLogfile(true)
                    .setExcludePrinting("lth_Signature")
                    .start();
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e),getResources().getString(R.string.ok), "", "");

        }


    }

    private String getItemBatchInfo() {
        JSONArray jsonArray = new JSONArray();//null;
        try {
            if(type.equals("Bad")) {
                ArrayList<LoadTransferBatchDataModel> data = LoadTransferBRBatchTableAdapter.getAllBatchDataForUpload();


                JSONObject obj;
                jsonArray = new JSONArray();
                for (int i = 0; i < data.size(); i++) {
                    obj = new JSONObject();
                    try {

                        obj.put("ltb_prd_ID", data.get(i).getItem_id());
                        obj.put("ltb_BatchNum", data.get(i).getBatch_no());
                        obj.put("ltb_BatchQty", data.get(i).getAdj_qty());
//                    obj.put("LoadInQty", data.get(i).getLiQty());
//                    obj.put("prdID", data.get(i).getItemId());
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    jsonArray.put(obj);
                    // }
                    //return String.valueOf(jsonArray);
                }



            }
            else
            {
                ArrayList<LoadTransferBatchDataModel> data = LoadTransferBatchTableAdapter.getAllBatchDataForUpload();


                JSONObject obj;
                jsonArray = new JSONArray();
                for (int i = 0; i < data.size(); i++) {
                    obj = new JSONObject();
                    try {

                        obj.put("ltb_prd_ID", data.get(i).getItem_id());
                        obj.put("ltb_BatchNum", data.get(i).getBatch_no());
                        obj.put("ltb_BatchQty", data.get(i).getAdj_qty());
//                    obj.put("LoadInQty", data.get(i).getLiQty());
//                    obj.put("prdID", data.get(i).getItemId());
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    jsonArray.put(obj);
                    // }
                    //return String.valueOf(jsonArray);
                }


            }
        } catch (Exception e) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "", "");
        }

        return String.valueOf(jsonArray);
    }

    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
                .show();
    }


    private String getLoadTransferGoodItemsJson() {

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < itemList.size(); i++) {
            obj = new JSONObject();
            try {
                if (itemList.get(i).getApproval_status().equals("A")) {
                    obj.put("ltd_prd_ID", itemList.get(i).getItem_id());
                    obj.put("ltd_CurrentStockHQty", itemList.get(i).getCurntStkQtyH());
                    obj.put("ltd_CurrentStockLQty", itemList.get(i).getCurntStkQtyL());
                    obj.put("ltd_CurrentStockHUOM", itemList.get(i).getCurntStkUomH());
                    obj.put("ltd_CurrentStockLUOM", itemList.get(i).getCurntStkUomL());
                    obj.put("ltd_BalanceHQty", itemList.get(i).getBalVanHQty());
                    obj.put("ltd_BalanceLQty", itemList.get(i).getBalVanLQty());
                    obj.put("ltd_BalanceHUOM", itemList.get(i).getBalVanUomH());
                    obj.put("ltd_BalanceLUOM", itemList.get(i).getBalVanUomL());
                    obj.put("ltd_OffloadHQty", itemList.get(i).getOffloadHQty());
                    obj.put("ltd_OffloadLQty", itemList.get(i).getOffloadLQty());
                    obj.put("ltd_OffloadHUOM", itemList.get(i).getOffloadUomH());
                    obj.put("ltd_OffloadLUOM", itemList.get(i).getOffloadUomL());
                    obj.put("HigherPrice", RouteItemsSelUOMTableAdapter.getUOMPrice(itemList.get(i).getItem_id(),itemList.get(i).getOffloadUomH()));
                    obj.put("LowerPrice", RouteItemsSelUOMTableAdapter.getUOMPrice(itemList.get(i).getItem_id(),itemList.get(i).getOffloadUomL()));
                }

            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        Loggable.d("LoadTransferGoodItemsJson: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);

    }

    public void saveToDB(){
        try {
            boolean shouldFinish = false;
            android.database.sqlite.SQLiteDatabase dbOuter = com.product.sfa.utils.sqlite.DatabaseHelper.getInstance(getApplicationContext()).getWritableDatabase();
            dbOuter.beginTransaction();
            try
            {
            int stkupdate = 0;
            for (int i = 0; i < itemList.size(); i++) {
                if (!itemList.get(i).getOffloadHQty().equals("0") || !itemList.get(i).getOffloadLQty().equals("0")) {
                    if (itemList.get(i).getWeighingItem().equals("Y")) {
                        double offloadqty = (Double.parseDouble(itemList.get(i).getOffloadHQty()) *
                                Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpcLoad(dbOuter,itemList.get(i).getItem_id(), itemList.get(i).getOffloadUomH()))) +
                                (Double.parseDouble(itemList.get(i).getOffloadLQty()) *
                                        Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpcLoad(dbOuter,itemList.get(i).getItem_id(), itemList.get(i).getOffloadUomL())));
                        StockTableAdapter.updateoffloadqty(dbOuter,Integer.parseInt(itemList.get(i).getItem_id()), offloadqty);
                        StockTableAdapter.updateStockQty(dbOuter,Integer.parseInt(itemList.get(i).getItem_id()), offloadqty);
                    } else {
                        int offloadqty = (Integer.parseInt(itemList.get(i).getOffloadHQty()) *
                                Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpcLoad(dbOuter,itemList.get(i).getItem_id(), itemList.get(i).getOffloadUomH()))) +
                                (Integer.parseInt(itemList.get(i).getOffloadLQty()) *
                                        Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpcLoad(dbOuter,itemList.get(i).getItem_id(), itemList.get(i).getOffloadUomL())));
                        StockTableAdapter.updateoffloadqty(dbOuter,Integer.parseInt(itemList.get(i).getItem_id()), offloadqty);
                        StockTableAdapter.updateStockQty(dbOuter,Integer.parseInt(itemList.get(i).getItem_id()), offloadqty);
                    }
                    ArrayList<LoadTransferBatchDataModel> model = LoadTransferBatchTableAdapter.getAllBatchDataLoad(dbOuter,itemList.get(i).getItem_id());
                    for (int j = 0; j < model.size(); j++) {
                        StockBatchTableAdapter.update_Batch_qty(dbOuter,model.get(j).getItem_id(), model.get(j).getVan_stk_qty(), model.get(j).getBatch_no());
//                    StockBatchTableAdapter.update_Batch_qty((model.get(j).getItem_id()), model.get(j).getSys_qty(),model.get(j).getBatch_no());
                    }
                    stkupdate = 1;

                }
            }
            if (stkupdate == 1) {
//            String headerId = "LTG-" + DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS);
                String sig = "", comm = "";
                if (LoginSharedPref.getEnableLoadtransferSign().equals("Y")) {

//                ByteArrayOutputStream stream = new ByteArrayOutputStream();
//                SignImageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
//                byte[] byteArray2 = stream.toByteArray();
//                SignImageBitmap = null;
//                String encoded2 = Base64.encodeToString(byteArray2, Base64.DEFAULT);
//                sig=encoded2;
//                comm=comment1;
                    sig = null;
                    comm = "";

                } else {
                    sig = null;
                    comm = "";
                }
                int pkey = LoadOutHeaderTableAdapter.insertAllLoadOutHeaderDetails(dbOuter,"N", "LT", headerId, sig, comm);
                if (pkey > 0) {
                    ArrayList<LoadOutDetailsDataModel> Dmodel = new ArrayList<>();
                    for (int i = 0; i < itemList.size(); i++) {
                        if (!itemList.get(i).getOffloadHQty().equals("0") || !itemList.get(i).getOffloadLQty().equals("0")) {
                            LoadOutDetailsDataModel list = new LoadOutDetailsDataModel();
                            list.setLoad_out_header_id(String.valueOf((pkey)));
                            list.setItem_id(itemList.get(i).getItem_id());
                            list.setCurr_stk_case_qty(itemList.get(i).getCurntStkQtyH());
                            list.setCurr_stk_case_uom(itemList.get(i).getCurntStkUomH());
                            list.setCurr_stk_piece_qty(itemList.get(i).getCurntStkQtyL());
                            list.setCurr_stk_piece_uom(itemList.get(i).getCurntStkUomL());
                            list.setAdj_case_qty("0");
                            list.setAdj_case_uom("0");
                            list.setAdj_piece_qty("0");
                            list.setAdj_piece_uom("0");
                            list.setOffload_case_qty(itemList.get(i).getOffloadHQty());
                            list.setOffload_case_uom(itemList.get(i).getOffloadUomH());
                            list.setOffload_piece_qty(itemList.get(i).getOffloadLQty());
                            list.setOffload_piece_uom(itemList.get(i).getOffloadUomL());
                            list.setEnd_Stk_case_qty("0");
                            list.setEnd_Stk_case_uom("0");
                            list.setEnd_Stk_piece_qty("0");
                            list.setEnd_Stk_piece_uom("0");
                            list.setBal_stk_case_qty(itemList.get(i).getBalVanHQty());
                            list.setBal_stk_case_uom(itemList.get(i).getBalVanUomH());
                            list.setBal_stk_piece_qty(itemList.get(i).getBalVanLQty());
                            list.setBal_stk_piece_uom(itemList.get(i).getBalVanUomL());
                            Dmodel.add(list);
                        }

                    }

                    int id1 = LoadOutDetailsTableAdapter.insertAllLoadOutItemDetails(dbOuter,Dmodel);
                    ArrayList<LoadTransferBatchDataModel> model = LoadTransferBatchTableAdapter.getAllBatchDataLoad(dbOuter);
                    LoadTransferDetailBatchTableAdapter.insertAllDetailsData(dbOuter,model, pkey);

                }
//                CheckNetworkStatus statusnew = new CheckNetworkStatus(this);
//                if (statusnew.isConnected() != null) {
//                    insertVanStockPhp();
//                }

            }
                dbOuter.setTransactionSuccessful();
                shouldFinish = true;
            }
            catch (Exception e) {
                e.printStackTrace();
                if (logFile != null) {
                    logFile.generateHeadLineLog("Transaction failed: " + e.getLocalizedMessage());
                }
            } finally {
                if (dbOuter.inTransaction()) {
                    dbOuter.endTransaction();
                }
            }

            if (shouldFinish) {
                CheckNetworkStatus statusnew = new CheckNetworkStatus(this);
                if (statusnew.isConnected() != null) {
                    insertVanStockPhp();
                }
            }else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.try_again), getResources().getString(R.string.ok), "", "","");
            }

        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e),getResources().getString(R.string.ok), "", "");

        }

    }

    public void saveToDBBad(){
        try {
            boolean shouldFinish = false;
            android.database.sqlite.SQLiteDatabase dbOuter = com.product.sfa.utils.sqlite.DatabaseHelper.getInstance(getApplicationContext()).getWritableDatabase();
            dbOuter.beginTransaction();
            try
            {
            int stkupdate = 0;
            for (int i = 0; i < itemList.size(); i++) {
                if (!itemList.get(i).getOffloadHQty().equals("0") || !itemList.get(i).getOffloadLQty().equals("0")) {
                    if (itemList.get(i).getWeighingItem().equals("Y")) {

                        double offloadqty = (Double.parseDouble(itemList.get(i).getOffloadHQty()) *
                                Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpcLoad(dbOuter,itemList.get(i).getItem_id(), itemList.get(i).getOffloadUomH()))) +
                                (Double.parseDouble(itemList.get(i).getOffloadLQty()) *
                                        Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpcLoad(dbOuter,itemList.get(i).getItem_id(), itemList.get(i).getOffloadUomL())));
                        BadStockTableAdapter.updateoffloadqty(dbOuter,Integer.parseInt(itemList.get(i).getItem_id()), offloadqty);
                        BadStockTableAdapter.updateStockQty(dbOuter,Integer.parseInt(itemList.get(i).getItem_id()), offloadqty);
                    }
                    else{
                        int offloadqty = (Integer.parseInt(itemList.get(i).getOffloadHQty()) *
                                Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpcLoad(dbOuter,itemList.get(i).getItem_id(), itemList.get(i).getOffloadUomH()))) +
                                (Integer.parseInt(itemList.get(i).getOffloadLQty()) *
                                        Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpcLoad(dbOuter,itemList.get(i).getItem_id(), itemList.get(i).getOffloadUomL())));
                        BadStockTableAdapter.updateoffloadqty(dbOuter,Integer.parseInt(itemList.get(i).getItem_id()), offloadqty);
                        BadStockTableAdapter.updateStockQty(dbOuter,Integer.parseInt(itemList.get(i).getItem_id()), offloadqty);
                    }
                    ArrayList<LoadTransferBRBatchDataModel> model = LoadTransferBRBatchTableAdapter.getAllBatchDataLoad(dbOuter,itemList.get(i).getItem_id());
                    for (int j = 0; j < model.size(); j++) {
                        BadStockBatchTableAdapter.update_Batch_qty(dbOuter,(model.get(j).getItem_id()), model.get(j).getVan_stk_qty(), model.get(j).getBatch_no());
                    }
                    stkupdate = 1;
                }
            }
            if (stkupdate == 1) {
//            String headerId = "LTB-" + DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS);
                String sig = "", comm = "";
                if (LoginSharedPref.getEnableLoadtransferSign().equals("Y")) {
//                ByteArrayOutputStream stream = new ByteArrayOutputStream();
//                SignImageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
//                byte[] byteArray2 = stream.toByteArray();
//                SignImageBitmap = null;
//                String encoded2 = Base64.encodeToString(byteArray2, Base64.DEFAULT);
//                sig=encoded2;
//                comm=comment1;
                    sig = null;
                    comm = "";

                } else {
                    sig = null;
                    comm = "";
                }
                int pkey = LoadOutBadHeaderTableAdapter.insertAllLoadOutBadHeaderDetails(dbOuter,"N", "LT", headerId, sig, comm);
                if (pkey > 0) {
                    ArrayList<LoadOutBadDetailsDataModel> Dmodel = new ArrayList<>();
                    for (int i = 0; i < itemList.size(); i++) {
                        if (!itemList.get(i).getOffloadHQty().equals("0") || !itemList.get(i).getOffloadLQty().equals("0")) {
                            LoadOutBadDetailsDataModel list = new LoadOutBadDetailsDataModel();
                            list.setLoad_out_header_id(String.valueOf(pkey));
                            list.setItem_id(itemList.get(i).getItem_id());

                            list.setCurr_stk_case_qty(itemList.get(i).getCurntStkQtyH());
                            list.setCurr_stk_case_uom(itemList.get(i).getCurntStkUomH());
                            list.setCurr_stk_piece_qty(itemList.get(i).getCurntStkQtyL());
                            list.setCurr_stk_piece_uom(itemList.get(i).getCurntStkUomL());

                            list.setAdj_case_qty("0");
                            list.setAdj_case_uom("0");
                            list.setAdj_piece_qty("0");
                            list.setAdj_piece_uom("0");

                            list.setOffload_case_qty(itemList.get(i).getOffloadHQty());
                            list.setOffload_case_uom(itemList.get(i).getOffloadUomH());
                            list.setOffload_piece_qty(itemList.get(i).getOffloadLQty());
                            list.setOffload_piece_uom(itemList.get(i).getOffloadUomL());

                            list.setBal_stk_case_qty(itemList.get(i).getBalVanHQty());
                            list.setBal_stk_case_uom(itemList.get(i).getBalVanUomH());
                            list.setBal_stk_piece_qty(itemList.get(i).getBalVanLQty());
                            list.setBal_stk_piece_uom(itemList.get(i).getBalVanUomL());

                            Dmodel.add(list);
                        }

                    }

                    int id1 = LoadOutBadDetailsTableAdapter.insertAllLoadOutBadItemDetails(dbOuter,Dmodel);
                    ArrayList<LoadTransferBRBatchDataModel> model = LoadTransferBRBatchTableAdapter.getAllBatchDataLoad(dbOuter);
                    LoadTransferBRDetailBatchTableTempAdapter.insertAllDetailsData(dbOuter,model, pkey);

                }
//                CheckNetworkStatus statusnew = new CheckNetworkStatus(this);
//                if (statusnew.isConnected() != null) {
//                    insertVanStockPhp();
//                }
            }
                dbOuter.setTransactionSuccessful();
                shouldFinish = true;
            }
            catch (Exception e) {
                e.printStackTrace();
                if (logFile != null) {
                    logFile.generateHeadLineLog("Transaction failed: " + e.getLocalizedMessage());
                }
            } finally {
                if (dbOuter.inTransaction()) {
                    dbOuter.endTransaction();
                }
            }
            if (shouldFinish) {
                CheckNetworkStatus statusnew = new CheckNetworkStatus(this);
                if (statusnew.isConnected() != null) {
                    insertVanStockPhp();
                }
            }else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.try_again), getResources().getString(R.string.ok), "", "","");
            }

        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e),getResources().getString(R.string.ok), "", "");

        }
    }

    public void insertVanStockPhp() {



        progressBar.setCancelable(false);
        progressBar.setTitle(getResources().getString(R.string.Please_wait));
        progressBar.setDescription(getResources().getString(R.string.Sync_VanStock));

        if (!progressBar.isShowing()) {
            progressBar.show();
        }

        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URL + Constants.InsVanStockPHP)
                .setTag(InsVanStockTag)
                .setKeys(Constants.InsVanStockRequestKeys)
                .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(), getVanStockItemsJson(), LoginSharedPref.getRouteId(), getString(R.string.datakey),getVanStockBatchJson(),LoginSharedPref.getRotCompanyCode()})
                .setListener(this)
                .setLogfile(true)
                .start();


    }

    private String getVanStockBatchJson() {
        String type;
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        HashSet<String> uniqueBatches = new HashSet<>(); // To store unique batch codes

        for (int i = 0; i < vanStock_list.size(); i++) {
            type = vanStock_list.get(i).getItemType();
            ArrayList<BatchArrayList> vanStockList = StockBatchTableAdapter.getAllItemsGRBR(type);

            for (int j = 0; j < vanStockList.size(); j++) {
                BatchArrayList batch = vanStockList.get(j);
                String uniqueKey = batch.getBatch_Code() + batch.getBatch_Date() + batch.getItemId() + batch.getLiQty();

                // Only add the batch if it hasn't been added before
                if (!uniqueBatches.contains(uniqueKey)) {
                    uniqueBatches.add(uniqueKey);
                    obj = new JSONObject();
                    try {
                        obj.put("vsb_Code", batch.getBatch_Code());
                        obj.put("vsb_Qty", batch.getLiQty());
                        obj.put("vsb_prd_ID", batch.getItemId());
                        obj.put("vsb_Date", batch.getBatch_Date());
                        obj.put("baseUom", batch.getBatch_Uom());
                        obj.put("vsn_Type", batch.getType());
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    jsonArray.put(obj);
                }
            }
        }

        Loggable.d("LoadInBatchJson: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);
    }
    private String getVanStockItemsJson() {

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        vanStock_list= StockTableAdapter.getAllItemsGRBR();
        for (int i = 0; i < vanStock_list.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("vsn_prd_ID", vanStock_list.get(i).getItem_id());
                obj.put("vsn_Qty", vanStock_list.get(i).getQuantity());
                obj.put("vsn_Type", vanStock_list.get(i).getItemType());
            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        Loggable.d("LoadInJson: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);

    }

    @Override
    public void onBackPressed() {
        TempLoadTransferTableAdapter.deleteStockItemsData();
        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.do_u_want_to_cancel_this_approval), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back");

    }

    private void getApprovalStatus() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
//            if (!progressBar.isShowing()) {
//                progressBar.setCancelable(false);
//                progressBar.show();
//            }
            progressBar.setCancelable(false);
            if (!progressBar.isShowing()) {
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(getApplicationContext())
                    .setUrl(URLNEW + GetLodTransReqApprovalHeaderStatusPHP)
                    .setTag(GetLodTransReqApprovalHeaderStatusTag)
                    .setKeys(Constants.GetLodTransReqApprovalHeaderStatusKeys)
                    .setValues(new String[]{transId, LoginSharedPref.getUsrId()})
                    .setListener(this)
                    .setLogfile(true)
                    //.setSupplementary(i)
                    .start();
        } else {
            //showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
            //        getResources().getString(R.string.ok), "", Constants.UserListTag);
        }
    }

    private void getApprovalItemLevelStatus() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
//            if (!progressBar.isShowing()) {
//                progressBar.setCancelable(false);
//                progressBar.show();
//            }
            progressBar.setCancelable(false);
            if (!progressBar.isShowing()) {
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(getApplicationContext())
                    .setUrl(URLNEW + GetLodtransRequestApprovalStatusPHP)
                    .setTag(GetLodtransRequestApprovalStatusTag)
                    .setKeys(Constants.GetLodtransRequestApprovalStatusRequestKeys)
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

    private void setCustomerLayoutManager() {
        rvItems.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }
    private void initValuesToViews() {



        tvActivityTitle.setText(getResources().getString(R.string.load_transfer_approval));
        tvTransferNumber.setText(transactionNo);
        tvTransferDate.setText(createdDate);



    }
    private void cast() {
//        try {

            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            tvSubTotalAmt = findViewById(R.id.tv_sub_total_val_return_detail);
            tvVatAmt = findViewById(R.id.tv_vat_val_return_detail);
            tvTotalAmount = findViewById(R.id.tv_total_val_return_detail);
//            btnProceed = findViewById(R.id.btn_proceed_return_detail);
            rl_title = albView.findViewById(R.id.rl_title);
//            rl_refresh = findViewById(R.id.rl_refresh);
//            tv_status = findViewById(R.id.tv_pending_approval);
            tvInvoiceNo = findViewById(R.id.tv_delno_return);
        tv_rejected_count = findViewById(R.id.tv_rejected_count);
        tv_approved_count = findViewById(R.id.tv_approved_count);
        tv_total_items_count = findViewById(R.id.tv_total_items_count);
        tvTransferNumber = findViewById(R.id.tvTransferNumber);
        tvTransferDate = findViewById(R.id.tvTransferDate);

        footerWidget = findViewById(R.id.footerLayout);
        btnProceed = footerWidget.findViewById(R.id.btn_done_loadreq_details);
        rl_refresh = footerWidget.findViewById(R.id.rl_refresh);
        tv_status = footerWidget.findViewById(R.id.tv_pending_approval);

//        tv_item_count = findViewById(R.id.tv_item_count);
            languageManager = new LanguageManager(this);
            progressBar = new ProgressBar(this);
            logFile = new LogFile(this);
            new DismissKeyboard(this, findViewById(R.id.rl_loadin_dashboard));
//        }catch (Exception e){
//                showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
//            }

    }


    public void priceCalculation() {

        double subTotalNew = 0.0;
        double vatNew = 0.00;


        for (int i = 0; i < itemList.size(); i++) {

//            double lineTotal = (Integer.parseInt(itemList.get(i).getCaseQty()) *
//                    Float.parseFloat(itemList.get(i).getCasePrice()) + Integer.parseInt(itemList.get(i).getPieceQty()) *
//                    Float.parseFloat(itemList.get(i).getPiecePrice()));
//            subTotalNew = subTotalNew + lineTotal;
//            String enabled = CustomerTableAdapter.getVatEnabled(cusId);
//            if (enabled.equals("Y")) {
//                double vat = (Double.parseDouble(itemList.get(i).getVatPercentage()) / 100) * lineTotal;
//                vatNew = vatNew + vat;
//            }

        }


        double subTotalNewR = 0.0;
        double vatNewR = 0.00;


        for (int i = 0; i < itemList.size(); i++) {
//            if (itemList.get(i).getApprovalStatus().equals("R")) {
//                double lineTotal = (Integer.parseInt(itemList.get(i).getCaseQty()) *
//                        Float.parseFloat(itemList.get(i).getCasePrice()) + Integer.parseInt(itemList.get(i).getPieceQty()) *
//                        Float.parseFloat(itemList.get(i).getPiecePrice()));
//                subTotalNewR = subTotalNewR + lineTotal;
//                String enabled = CustomerTableAdapter.getVatEnabled(cusId);
//                if (enabled.equals("Y")) {
//                    double vat = (Double.parseDouble(itemList.get(i).getVatPercentage()) / 100) * lineTotal;
//                    vatNewR = vatNewR + vat;
//                }
//            }

        }

        double subTotal = subTotalNew - subTotalNewR;
        double vat = vatNew - vatNewR;


        tvSubTotalAmt.setText("-" + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal) + " ");
        tvVatAmt.setText("-" + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vat) + " ");
        tvTotalAmount.setText(StartEndDayProcessSharedPref.getCurrency() + " -" + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal + vat) + " ");

    }
    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
            try{
            if (tag == GetLodTransReqApprovalHeaderStatusTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()&& !isFinishing()) {
                        progressBar.dismiss();
                    }
                } else {

                    try {
                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetLodTransReqApprovalHeaderStatusJson, Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {
//                    if(res[0][0].equals("P")){
//                        tv_status.setText("Pending");
//                    }
//                    else {
                            if (res[0][1].equals("A")) {
                                btnProceed.setVisibility(View.INVISIBLE);
                                tv_status.setText(getResources().getString(R.string.action_taken));
                                tv_status.setTextColor(getResources().getColor(R.color.green_approval));
                                getApprovalItemLevelStatus();
                                rl_refresh.setVisibility(View.GONE);
                            } else {
                                tv_status.setText(getResources().getString(R.string.pending));
                                tv_status.setTextColor(getResources().getColor(R.color.red2));
                                btnProceed.setVisibility(View.INVISIBLE);

                            }
                            headerid=res[0][2];
//                    }


                        }
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("Load transfer request approval status php call : " + Constants.GetLodTransReqApprovalHeaderStatusPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }

                }
            }
            else if (tag == GetLodtransRequestApprovalStatusTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    progressBar.dismiss();
                    getConfirmData();
                } else {
                    try {
                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetLodtransRequestApprovalStatusJson, Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {

                            ArrayList<ApprovalStatusList> approvalList = new ArrayList<>();
                            for (int i = 0; i < res.length; i++) {
                                ApprovalStatusList model = new ApprovalStatusList();
                                model.setStatus(res[i][0]);
                                model.setItemId(res[i][1]);
                                model.setReasonId(res[i][2]);
                                //  model.setInvoiceNo(res[i][3]);
                                if(res[i][0].equals("R")){
                                    rejectedItemsCount=rejectedItemsCount+1;
                                } else if (res[i][0].equals("A")) {
                                    approvedItemsCount=approvedItemsCount+1;
                                }

                                approvalList.add(model);

                            }
                            totalItemsCount=approvalList.size();

//                            tv_total_items_count.setText(String.valueOf(totalItemsCount));
                            tv_approved_count.setText(String.valueOf(approvedItemsCount));
                            tv_rejected_count.setText(String.valueOf(rejectedItemsCount));

                            ItemApprovalStatusTableAdapter.insertAllApprovalData(approvalList);
                            RouteTableAdapter.UpdateTransferSequence();
                            progressBar.dismiss();
//                    getItemdata();
                            btnProceed.setText(getString(R.string.Proceed));
                            btnProceed.setVisibility(View.VISIBLE);

                        } else {

                            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                                progressBar.dismiss();
                            }
                        }
                        x++;
                        getConfirmData();
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("Load transfer request approval status php : " + Constants.GetLodtransRequestApprovalStatusPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }

                }
            }
            else if (tag == InsVanStockTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()&& !isFinishing()) {
                        progressBar.dismiss();
                    }
                    showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                            getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.InsLoadInTag);
                } else {
                    try {
                        if (progressBar.isShowing()&& !isFinishing()) {
                            progressBar.dismiss();
                        }
                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.InsVanStockJson, Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {
                            Loggable.d(res[0][1]);

                            finish();


                        } else {
                            showAlertDialog(res[0][1], res[0][2], getResources().getString(R.string.ok), "", "");
                        }
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("vanstock insertion php" + Constants.InsVanStockPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }

            }
            else if (tag == Constants.GetPostLodtransSignandRemarkTag) {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    // showAlertDialog("Alert", "Incorrect username or password", "OK", "", "login");
                    if (progressBar.isShowing()&& !isFinishing()) {
                        progressBar.dismiss();
                    }
                } else {
                    try {
                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetPostLodtransSignandRemarkJson,
                                Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {
                            if (res[0][1].contains("Success")) {

//                                if (type.equals("Good"))
//                                    saveToDB();
//                                else
//                                    saveToDBBad();

                                //  startActivity(intent);

                                insertLoadOutCall("", null);
//                           this.finish();
                            } else {
                                showAlertDialog(res[0][0], res[0][1],
                                        "OK", "", "priceChangeApproval");
                            }

                        }
                        progressBar.dismiss();
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("Load transfer Sign and remark upload php :" + Constants.GetPostLodtransSignandRemarkPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }


                }
            }
            else if(tag == Constants.InsLoadTransferGoodTag){
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()&& !isFinishing()) {
                        progressBar.dismiss();
                    }

                    showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                            getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.InsLoadTransferGoodTag);
                } else {
                    try {
                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.InsLoadTransferGoodJson, Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {
                            if (progressBar.isShowing() && !isFinishing()) {
                                progressBar.dismiss();
                            }
                            if (res[0][1].contains("Success")) {

//                                finish();
                                if (type.equals("Good"))
                                    saveToDB();
                                else
                                    saveToDBBad();

                            } else {

                                showAlertDialog(res[0][1], res[0][2], getResources().getString(R.string.ok), "", "");
                            }
                        }

                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("Load transfer good return insertion php : " + Constants.InsLoadTransferGoodPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
            }
            } catch (Exception ex) {
                ex.printStackTrace();
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
            }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if(tag == GetLodTransReqApprovalHeaderStatusTag) {
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.GetReturnApprovalStatusPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
        }
        else if(tag == GetLodtransRequestApprovalStatusTag){
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.GetReturnApprovalItemStatusPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
        }
        else if(tag == InsVanStockTag){
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.InsVanStockPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
        }
        else if(tag == GetPostLodtransSignandRemarkTag){
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.GetPostLodtransSignandRemarkPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
        }
        else if(tag == Constants.InsLoadTransferGoodTag){
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.InsLoadTransferGoodPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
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
        if (String.valueOf(tag).equals("back")) {

            this.finish();

        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void ApprovalData(int pos) {

//        itemList.get(pos).setCaseQty("0");
//        itemList.get(pos).setPieceQty("0");
//        itemList.get(pos).setCasePrice("0.0");
//        itemList.get(pos).setPiecePrice("0.0");
//        itemList.get(pos).setVatPercentage("0.0");
//        returnDetailAdapter.notifyDataSetChanged();
//        priceCalculation();
//        ReturnApprovalFragment batchDialogFragment = new ReturnApprovalFragment();
//        Bundle bundle = new Bundle();
//        bundle.putString("prdName", itemList.get(pos).getItemName());
//        bundle.putString("prdId", itemList.get(pos).getItemId());
//        bundle.putInt("pos", pos);
//        bundle.putString("ordHUom", itemList.get(pos).getH_uom_name());
//        bundle.putString("ordLUom", itemList.get(pos).getH_uom_name());
//        bundle.putString("ordHQty", itemList.get(pos).getCaseQty());
//        bundle.putString("ordLQty", itemList.get(pos).getPieceQty());
//        batchDialogFragment.setArguments(bundle);
//        batchDialogFragment.show(getSupportFragmentManager(), "batch");
    }

    @Override
    public void confirm(String hQty, String lQty, int pos,String reasonId) {
//        itemList.get(pos).setCaseQty(hQty);
//        itemList.get(pos).setPieceQty(lQty);
//        returnDetailAdapter.notifyDataSetChanged();
//
//        for (int i = 0; i < itemList.size(); i++) {
//            if ((Integer.parseInt(itemList.get(i).getCaseQty()) > 0) || (Integer.parseInt(itemList.get(i).getPieceQty()) > 0)) {
//                btnProceed.setText(getString(R.string.Proceed));
//                btnProceed.setVisibility(View.VISIBLE);
//                break;
//            } else {
//                btnProceed.setVisibility(View.GONE);
//
//            }
//        }

    }
    public Boolean isData() {
        for (int i = 0; i < itemList.size(); i++) {
            if (itemList.get(i).getApproval_status().equals("A")){
                if (!(itemList.get(i).getOffloadHQty().equals("0")) || !(itemList.get(i).getOffloadLQty().equals("0"))) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public void OpenPopup(int pos, int index) {

    }

    @Override
    public void Confirm(String offloadUomH, String offloadUomL, String offloadHQty, String offloadLQty, String ExpVanStkUomH, String ExpVanStkUomL, String ExpVanStkHQty, String ExpVanStkLQty, int pos, int index) {

    }

    @Override
    public void LoadTransferGDConfirm(String comment, Bitmap img) {
        progressBar.setCancelable(false);
        progressBar.show();
        setUpdate(comment,img);
//        insertLoadOutCall(comment,img);
    }
}