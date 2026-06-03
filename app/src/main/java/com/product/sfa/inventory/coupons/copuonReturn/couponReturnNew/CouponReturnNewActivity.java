package com.product.sfa.inventory.coupons.copuonReturn.couponReturnNew;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetConfirmReturnCouponCollectionKeys;
import static com.product.sfa.utils.volley.Constants.GetConfirmReturnCouponCollectionTag;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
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

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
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

public class CouponReturnNewActivity extends AppCompact implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{
    ImageView ivBack;
    RelativeLayout rlTitle, rlBack,rlClear;
    TextView tvActivityTitle, tvNoData,tv_booklets_in_Hand;
    View albView;
    Button btnConfirm;
    EditText etSearch;
    public ProgressBar progressBar;
    private static final int REQUEST_CODE_COUPON_DETAIL = 1;
    private CouponReturnNewAdapter couponReturnAdapter;
    private RecyclerView rvItems;
    LanguageManager languageManager;
    Animation fadeInAnimation;
    private ArrayList<StockDataModel>item_list=new ArrayList<>();
    private ArrayList<StockDataModel>StockList=new ArrayList<>();
    private ArrayList<CouponCollectionDataModel> coupon_list = new ArrayList<>();

    private String cphId;
    int bookletsInHand=0;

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
        setContentView(R.layout.activity_coupon_return_new);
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
        super.onBackPressed();
        finish();
    }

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
            list.setCpm_Code(StockList.get(i).getCpm_Code());
            if(languageManager.getLang().equals("en"))
                list.setItemName(StockList.get(i).getItemName());
            else
                list.setItemName(StockList.get(i).getItemNameAR());
            list.setItemImg(StockList.get(i).getItemImg());
//            list.setItemImg(RouteItemsTableAdapter.getSingleArabicItemName(StockList.get(i).getItem_id()));
            bookletsInHand = bookletsInHand + Integer.parseInt(StockList.get(i).getQuantity());
            item_list.add(list);
        }
        tv_booklets_in_Hand.setText(String.valueOf(bookletsInHand));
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
            finish();
        });
        btnConfirm.setOnClickListener(view -> {


                showAlertDialog("", getResources().getString(R.string.Do_you_want_to_complete_coupon_return), getResources().getString(R.string.yes), getResources().getString(R.string.no), "Confirm", null);

        });
            etSearch.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                }

                @Override
                public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                    if (etSearch.getText().length() > 0) {
                        rlClear.setVisibility(View.VISIBLE);
                    } else {
                        rlClear.setVisibility(View.INVISIBLE);
                    }
                }

                @Override
                public void afterTextChanged(Editable editable) {
                    couponReturnAdapter.updateList(filter(editable.toString().toLowerCase()));
                    if (etSearch.getText().length() > 0) {
                        rlClear.setVisibility(View.VISIBLE);
                    } else {
                        rlClear.setVisibility(View.INVISIBLE);
                    }
                }

            });
            rlClear.setOnClickListener(view -> {
                etSearch.setText("");
            });
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    public ArrayList<StockDataModel> filter(String searchKey) {
        ArrayList<StockDataModel> list = new ArrayList<>();
        for (int i = 0; i < item_list.size(); i++) {
            StockDataModel model = item_list.get(i);
            if (model.getCpm_Code().toLowerCase().contains(searchKey) || model.getItemName().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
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
        couponReturnAdapter = new CouponReturnNewAdapter(this, item_list,cphId);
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
        tvNoData = findViewById(R.id.tv_nodata_coupon_home);
        btnConfirm = findViewById(R.id.btn_proceed_coupon_return);
        rlTitle = albView.findViewById(R.id.rl_title);
            etSearch = findViewById(R.id.et_search_coupon_return);
            rlClear = findViewById(R.id.rl_clear);
            tv_booklets_in_Hand = findViewById(R.id.tv_booklets_in_Hand);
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
                                coupon_list.clear();
                                coupon_list = CouponVanStockTempTableAdapter.getAllVanStockSerial();
                                for (int k = 0; k < coupon_list.size(); k++) {
                                    BookDetailsTableAdapter.updateBookCheckedStatusUpdate(coupon_list.get(k).getCpb_ID(), coupon_list.get(k).getIs_checked(),coupon_list.get(k).getAdjChecked(),coupon_list.get(k).getOffloadChecked());
                                }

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