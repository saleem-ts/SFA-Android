package com.product.sfa.inventory.coupons.copuonReturn;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.inventory.coupons.CouponRedeemDataModel;
import com.product.sfa.inventory.coupons.CouponsActivity;
import com.product.sfa.inventory.coupons.couponCollection.CouponCollectionDataModel;
import com.product.sfa.inventory.coupons.couponCollection.ItemMappingArrayList;
import com.product.sfa.inventory.coupons.couponCollection.SerialArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;

import com.product.sfa.utils.sqlite.adapter.BookDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CouponItemMappingTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CouponReturnTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CouponVanStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CouponVanStockTempTableAdapter;

import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.model.StockDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Arrays;

import static com.product.sfa.utils.MyApplication.URLNEW;

import static com.product.sfa.utils.volley.Constants.GetConfirmReturnCouponCollectionKeys;
import static com.product.sfa.utils.volley.Constants.GetConfirmReturnCouponCollectionTag;

public class CouponReturnActivity extends AppCompact implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{
    ImageView ivBack;
    RelativeLayout rlTitle, rlBack;
    TextView tvActivityTitle, tvNoData;
    View albView;
    Button btnConfirm;
    public ProgressBar progressBar;
    private static final int REQUEST_CODE_COUPON_DETAIL = 1;
//    private ArrayList<CouponRedeemDataModel> item_list = new ArrayList<>();
    private CouponReturnAdapter couponReturnAdapter;
    private RecyclerView rvItems;
    LanguageManager languageManager;
    Animation fadeInAnimation;
    private ArrayList<StockDataModel>item_list=new ArrayList<>();
    private ArrayList<StockDataModel>StockList=new ArrayList<>();
    private ArrayList<CouponCollectionDataModel> coupon_list = new ArrayList<>();

    private String cphId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        super.onCreate(savedInstanceState);
        CouponVanStockTableAdapter.init(this);
        CouponItemMappingTableAdapter.init(this);
        BookDetailsTableAdapter.init(this);
        CouponVanStockTempTableAdapter.init(this);
        CouponReturnTableAdapter.init(this);
        CouponVanStockTempTableAdapter.init(this);
        setContentView(R.layout.activity_coupon_return);
        cast();
        initCouponReturnRecyclerView();
        listener();
        initValuesToViews();
        clearData();
        setCouponInHandData();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }


    @Override
    protected void onResume() {
        super.onResume();

    }
    @Override
    public void onBackPressed() {
//        Intent intent = new Intent(CouponReturnActivity.this, CouponsActivity.class);
//        startActivity(intent);
        finish();    }

    private void setCouponInHandData() {
        try{
        item_list.clear();
        StockList= CouponVanStockTableAdapter.getAllItemStockForReturn2();
        if(StockList.size()==0)
            btnConfirm.setVisibility(View.INVISIBLE);
        for (int i = 0; i < StockList.size(); i++) {
            StockDataModel list = new StockDataModel();
            list.setItem_id(StockList.get(i).getItem_id());
            list.setQuantity(StockList.get(i).getQuantity());
            list.setAdj_qty(StockList.get(i).getAdj_qty());
            list.setRet_qty(StockList.get(i).getQuantity());
            list.setOffloadqty(StockList.get(i).getOffloadqty());
            if(languageManager.getLang().equals("en"))
                list.setItemName(StockList.get(i).getItemName());
            else
                list.setItemName(StockList.get(i).getItemNameAR());
            list.setItemImg(RouteItemsTableAdapter.getSingleArabicItemName(StockList.get(i).getItem_id()));
            item_list.add(list);
        }
        couponReturnAdapter.notifyDataSetChanged();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }


    private void initValuesToViews() {
        tvActivityTitle.setText(getString(R.string.coupon_return));
    }

    private void listener() {
        try{
        rlBack.setOnClickListener(view -> {
//            Intent intent = new Intent(CouponReturnActivity.this, CouponsActivity.class);
//            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
//            startActivity(intent);
            finish();
        });
        btnConfirm.setOnClickListener(view -> {


                showAlertDialog("", getResources().getString(R.string.Do_you_want_to_complete_coupon_return), getResources().getString(R.string.yes), getResources().getString(R.string.no), "Confirm", null);

        });
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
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

    private void initCouponReturnRecyclerView() {
        rvItems = findViewById(R.id.rv_items);
        setCustomerLayoutManager();
        couponReturnAdapter = new CouponReturnAdapter(this, item_list,cphId);
        rvItems.setAdapter(couponReturnAdapter);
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

    public void insertCouponCall() {

        try {
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();

                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.GetSelectConfirmReturnCouponCollectionPHP)
                        .setTag(GetConfirmReturnCouponCollectionTag)
                        .setKeys(GetConfirmReturnCouponCollectionKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(), getCouponItemsJson(), getCouponItemsSerialJson(), LoginSharedPref.getUsrId(), LoginSharedPref.getRotCompanyCode()})
                        .setListener(this)
                        .setLogfile(true)
                        .setFullResponsePrint(true)
                        .setExcludePrinting("")
                        .start();
            }


        }
        catch (Exception ex)
        {
            showAlertDialog(getResources().getString(R.string.alert), ex.getLocalizedMessage(), getResources().getString(R.string.ok), null,null, null);

        }
    }
    private String getCouponItemsJson() {

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < item_list.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("cpm_ID", item_list.get(i).getItem_id());
                obj.put("HigherQty", item_list.get(i).getQuantity());
                obj.put("AdjHigherQty", item_list.get(i).getAdj_qty());
                obj.put("FinalHigherQty", item_list.get(i).getRet_qty());
                obj.put("OffloadQty", item_list.get(i).getOffloadqty());
            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        Loggable.d("LoadInJson: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);

    }

    private String getCouponItemsSerialJson() {
        JSONArray jsonArray = new JSONArray();//null;
        try {

            ArrayList<CouponCollectionDataModel> dataSerial = CouponVanStockTempTableAdapter.getAllVanStock();


            JSONObject obj;
            jsonArray = new JSONArray();
            for (int i = 0; i < dataSerial.size(); i++) {
                obj = new JSONObject();
                try {
                    obj.put("cpm_ID", dataSerial.get(i).getCpm_ID());
                    obj.put("cpb_ID", dataSerial.get(i).getCpb_ID());
                    obj.put("IsChecked", dataSerial.get(i).getIs_checked());
                } catch (JSONException e) {
                    e.printStackTrace();
                }
                jsonArray.put(obj);
                // }
                //return String.valueOf(jsonArray);
            }
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }


        return String.valueOf(jsonArray);
    }

    private void cast() {
        try{
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        tvNoData = findViewById(R.id.tv_nodata_loadin_details);
        btnConfirm = findViewById(R.id.btn_confirm_loadin_details);
        rlTitle = albView.findViewById(R.id.rl_title);
        fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
        progressBar = new ProgressBar(this);
        languageManager = new LanguageManager(this);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
       try{
        switch (String.valueOf(tag)) {
//            case GetConfirmReturnCouponCollectionTag: {
//                Log.d("VolleyResponse", response);
//                if (response.contains(Constants.JSON_NO_DATA)) {
//                    if (progressBar.isShowing()) {
//                        progressBar.dismiss();
//                    }
//                } else {
//                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetConfirmReturnCouponCollectionJson, Constants.JSON_ARRAY_RESULT);
//                    Log.d("ParsedResponse", Arrays.deepToString(res));
//                    if (res.length > 0) {
//                        try {
//                            clearData();
//                            ArrayList<CouponCollectionDataModel> item_list1 = new ArrayList<>();
//                            for (String[] re : res) {
//                                Log.d("LoopCheck", "Processing item: " + Arrays.toString(re));
//                                CouponCollectionDataModel model = new CouponCollectionDataModel();
//                                model.setCph_ID(cphId);   //headerid
//                                model.setCpd_ID(re[0]);   // detail serial id
//                                model.setCpd_Cph_ID(re[1]);  //headerid
//                                model.setCpd_Cpm_ID(re[2]);  //couponid
//                                model.setCpm_Code(re[3]);
//                                model.setCpm_Name(re[4]);
//                                model.setCpd_HigherQty(re[5]);
//                                model.setCpd_AdjHigherQty(re[6]);
//                                model.setCpd_FinalHigherQty(re[7]);
//                                model.setStatus(re[8]);
//                                item_list.add(model);
//                                item_list1.add(model);
//                                processBatchJson(re[9], re[2]);
//                            }
//                            couponReturnAdapter.notifyDataSetChanged();
//
//                            CouponMasterTableAdapter.insertCouponMasterDetails(item_list1);
//
//                            for (String[] re : res) {
//                                processCouponItemMappingJson(re[10], re[2],cphId);
//                            }
//                        } catch (Exception e) {
//                            Log.e("Error", "Exception in processing response: " + e.getMessage());
//                        }
//                    } else {
//                        Log.d("LoopCheck", "No data found in res array");
//                    }
//                    if (progressBar.isShowing()) {
//                        progressBar.dismiss();
//                    }
//                }
//                break;
//            }
            case GetConfirmReturnCouponCollectionTag: {
                Log.d("VolleyResponse", response);
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                } else {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetConfirmReturnCouponCollectionJson, Constants.JSON_ARRAY_RESULT);
                    Log.d("ParsedResponse", Arrays.deepToString(res));
                    if (res.length > 0) {
                        try {
                            if (res[0][1].contains("Success")) {
                                ArrayList<StockDataModel> Smodel = new ArrayList<>();
                                for (StockDataModel item : item_list) {
                                    StockDataModel list = new StockDataModel();
                                    list.setItem_id(item.getItem_id());
                                    list.setQuantity(item.getQuantity());
                                    list.setAdj_qty(item.getAdj_qty());
                                    list.setRet_qty(item.getRet_qty());
                                    list.setOffloadqty(item.getOffloadqty());
                                    Smodel.add(list);
                                    CouponVanStockTableAdapter.updateVanStockQty(Integer.parseInt(item.getRet_qty()),item.getItem_id());
                                }
                                CouponReturnTableAdapter.insertCouponMasterDetails(Smodel);
//                                CouponVanStockTableAdapter.udatevanstocktozero();
                                coupon_list.clear();
                                coupon_list = CouponVanStockTempTableAdapter.getAllVanStockSerial();
                                for (int k = 0; k < coupon_list.size(); k++) {
                                    BookDetailsTableAdapter.updateBookCheckedStatusUpdate(coupon_list.get(k).getCpb_ID(), coupon_list.get(k).getIs_checked(),coupon_list.get(k).getAdjChecked(),coupon_list.get(k).getOffloadChecked());
                                }


//                                ArrayList<CouponCollectionHeaderModel> headerModelList = new ArrayList<>();
//                                //for (CouponCollectionDataModel item : item_list) {
//                                CouponCollectionHeaderModel headerModel = new CouponCollectionHeaderModel();
//                                headerModel.setCph_ID(cphId);
//                                headerModel.setCph_Number(cphNumber);
//                                headerModel.setCph_rot_ID(LoginSharedPref.getRouteId());
//                                headerModel.setDate(date);
//                                headerModel.setTime(time);
//                                headerModel.setStatus(status);
//                                headerModelList.add(headerModel);
//                                //}
//                                CouponCollectionHeaderTableAdapter.insertAllCouponCollectionHeaderDetails(headerModelList);

//                                ArrayList<CouponCollectionDetailModel> detailModelList = new ArrayList<>();
//                                for (StockDataModel item : item_list) {
//                                    CouponCollectionDetailModel detailModel = new CouponCollectionDetailModel();
//                                    detailModel.setCph_ID(item.getCph_ID());
//                                    detailModel.setCpd_ID(item.getCpd_ID());
//                                    detailModel.setCpd_Cph_ID(item.getCpd_Cph_ID());
//                                    detailModel.setCpd_Cpm_ID(item.getCpd_Cpm_ID());
//                                    detailModel.setCpm_Code(item.getCpm_Code());
//                                    detailModel.setCpm_Name(item.getCpm_Name());
//                                    detailModel.setCpd_HigherQty(item.getCpd_HigherQty());
//                                    detailModel.setCpd_AdjHigherQty(item.getCpd_AdjHigherQty());
//                                    detailModel.setCpd_FinalHigherQty(item.getCpd_FinalHigherQty());
//                                    detailModel.setStatus(item.getStatus());
//                                    detailModelList.add(detailModel);
//                                }
//                                CouponCollectionDetailTableAdapter.insertAllCouponCollectionDetails(detailModelList);

                                Toast.makeText(this, getResources().getString(R.string.Coupon_Return_has_been_done_successfully), Toast.LENGTH_SHORT).show();
                                finish();
                            }
                        } catch (Exception e) {
                            Log.e("Error", "Exception in confirming coupon collection: " + e.getMessage());
                        }
                    }
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                }
                break;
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
    private void processBatchJson(String batchJsonString,String couponid) {
        try {
            String batchJson = "{\"BookDetail\":" + batchJsonString + "}";
            Log.d("BatchJson", batchJson);
            ArrayList<SerialArrayList> serialArray = new ArrayList<>();
            String[][] resNew = CustomVolleyRequest.returnResponse(batchJson, Constants.GetSelectCouponCollectionBookJson, Constants.JSON_ARRAY_SERIAL);
            for (String[] res : resNew) {
                SerialArrayList model = new SerialArrayList();
                model.setCpb_ID(res[0]);    //bookid
                model.setCpb_Cph_ID(res[1]);  //headerid
                model.setCpb_Cpd_ID(res[2]);  //detail id
                model.setCpb_Cpm_ID(couponid);
                model.setCpb_BookNumber(res[3]);
                model.setStatus(res[4]);
                model.setIsChecked(res[5]);
                serialArray.add(model);
            }
            BookDetailsTableAdapter.insertAllSerial(serialArray);
        } catch (Exception e) {
            Log.e("Error", "Batch JSON Processing Exception: " + e.getMessage());
        }
    }


    private void processCouponItemMappingJson(String CouponItemMappingJsonString,String Couponid,String cph_id) {
        try {
            String batchJson = "{\"ItemDetail\":" + CouponItemMappingJsonString + "}";
            Log.d("ItemDetail", CouponItemMappingJsonString);
            ArrayList<ItemMappingArrayList> itemmappingArray = new ArrayList<>();
            String[][] resNew = CustomVolleyRequest.returnResponse(batchJson, Constants.GetSelectCouponCollectionItemJson, Constants.JSON_ARRAY_ITEM_DETAIL);
            for (String[] res : resNew) {
                ItemMappingArrayList model = new ItemMappingArrayList();
                //model.setCph_ID(cph_id);
                model.setCpm_ID(Couponid);   //couponid
                model.setItm_id(res[0]);    //itmid
                itemmappingArray.add(model);
            }
            CouponItemMappingTableAdapter.insertAllCouponMapping(itemmappingArray);
        } catch (Exception e) {
            Log.e("Error", "Batch JSON Processing Exception: " + e.getMessage());
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case Constants.GetConfirmReturnCouponCollectionTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.LoadInDetailTag, null);

                if (progressBar != null && progressBar.isShowing()){
                    progressBar.dismiss();
                }
            }
            break;

//            case Constants.GetConfirmCouponCollectionTag: {
//                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "", null);
//
//                if (progressBar != null && progressBar.isShowing()){
//                    progressBar.dismiss();
//                }
//            }
//            break;


        }
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("Confirm")) {
            insertCouponCall();
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    private void clearData() {
        item_list.clear();
        couponReturnAdapter.notifyDataSetChanged();
    }
    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        try{
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_CODE_COUPON_DETAIL && resultCode == RESULT_OK && data != null) {
            String cphId = data.getStringExtra("CphID");
            String cpmId = data.getStringExtra("CpmID");
            String cpdID = data.getStringExtra("CpdID");
            String index = data.getStringExtra("Index");
            String cpmName = data.getStringExtra("CpmName");
            String sys = data.getStringExtra("Sys");
            String coll = data.getStringExtra("Coll");
            String offloadQty = data.getStringExtra("offLoad");
            String AdjQty = data.getStringExtra("adjQty");


            updateCouponCollectionDetails(cphId, cpmId, cpdID, cpmName, sys, coll,AdjQty,offloadQty,index);
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    private void updateCouponCollectionDetails(String cphId, String cpmId, String cpdID, String cpmName, String sys, String coll,String AdjQty,String offloadQty, String index) {
try     {

//        item_list.get(Integer.parseInt(index)).setQuantity(sys);
        item_list.get(Integer.parseInt(index)).setOffloadqty(offloadQty);
        item_list.get(Integer.parseInt(index)).setAdj_qty(AdjQty);
        int adj = Integer.parseInt(sys)-(Integer.parseInt(AdjQty) + Integer.parseInt(offloadQty));
        item_list.get(Integer.parseInt(index)).setRet_qty(String.valueOf(adj));


        couponReturnAdapter.notifyDataSetChanged();
} catch (Exception ex) {
    ex.printStackTrace();
    StackTraceElement element = ex.getStackTrace()[0];
    String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
    String fullMessage = String.valueOf(ex) + "\n" + location;
    showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
}
    }
}