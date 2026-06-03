package com.product.sfa.inventory.coupons.couponCollection;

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
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.inventory.EmployeeCodeFragment;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;

import com.product.sfa.utils.sqlite.adapter.BookDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookLeafDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookLeafLoadinDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookLoadinDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CouponCollectionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CouponCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CouponItemMappingTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CouponMasterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CouponVanStockTableAdapter;

import com.product.sfa.utils.sqlite.model.CouponCollectionDetailModel;
import com.product.sfa.utils.sqlite.model.CouponCollectionHeaderModel;
import com.product.sfa.utils.sqlite.model.StockDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Arrays;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetConfirmCouponCollectionKeys;
import static com.product.sfa.utils.volley.Constants.GetConfirmCouponCollectionTag;
import static com.product.sfa.utils.volley.Constants.GetSelectConfirmCouponCollectionPHP;
import static com.product.sfa.utils.volley.Constants.GetSelectCouponCollectionDetailKeys;
import static com.product.sfa.utils.volley.Constants.GetSelectCouponCollectionDetailPHP;
import static com.product.sfa.utils.volley.Constants.GetSelectCouponCollectionDetailTag;

public class CouponCollectionDetailActivity extends AppCompact implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{
    ImageView ivBack;
    RelativeLayout rlTitle, rlBack;
    TextView tvCphNumber, tvActivityTitle, tvDate, tvTime, tvNoData;
    View albView;
    Button btnConfirm;
    public ProgressBar progressBar;
    private static final int REQUEST_CODE_COUPON_DETAIL = 1;
    private ArrayList<CouponCollectionDataModel> item_list = new ArrayList<>();
    private CouponCollectionDetailsAdapter couponCollectionDetailsAdapter;
    private RecyclerView rvItems;
    private String cphId, cphNumber, date, time,status,empID;
    Animation fadeInAnimation;
    LanguageManager languageManager;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        super.onCreate(savedInstanceState);
        BookDetailsTableAdapter.init(this);
        BookLeafDetailsTableAdapter.init(this);
        BookLoadinDetailsTableAdapter.init(this);
        BookLeafLoadinDetailsTableAdapter.init(this);
        CouponCollectionHeaderTableAdapter.init(this);
        CouponVanStockTableAdapter.init(this);
        CouponCollectionDetailTableAdapter.init(this);
        CouponMasterTableAdapter.init(this);
        CouponItemMappingTableAdapter.init(this);
        //BookHeaderTableAdapter.init(this);
        setContentView(R.layout.activity_coupon_collection_detail);
        cast();
        getIntentValues();
        initValuesToViews();
        initCouponDetailRecyclerView();
        listener();
        clearData();
        getDetailData();
//        if(status.equals("P") || status.equals("D"))
//        {
//            btnConfirm.setText(R.string.approve);
//            btnConfirm.setVisibility(View.VISIBLE);
//        }
//        else
//        {
//            btnConfirm.setVisibility(View.INVISIBLE);
//        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("CphID")) {
            cphId = getIntent().getStringExtra("CphID");
            cphNumber = getIntent().getStringExtra("CphNumber");
            date = getIntent().getStringExtra("Date");
            time = getIntent().getStringExtra("Time");
            status = getIntent().getStringExtra("Status");
            empID = getIntent().getStringExtra("empID");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_ID_has_been_send_via_intent));
        }
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        cphId = savedInstanceState.getString("CphID");
        cphNumber = savedInstanceState.getString("CphNumber");
        date = savedInstanceState.getString("Date");
        time = getIntent().getStringExtra("Time");
        status = getIntent().getStringExtra("Status");
        empID = getIntent().getStringExtra("empID");
       }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("CphID", cphId);
        outState.putString("CphNumber", cphNumber);
        outState.putString("Date", date);
        outState.putString("Time", time);
        outState.putString("Status", status);
        outState.putString("empID", empID);

    }

    @Override
    protected void onResume() {
        super.onResume();

//        setInitData();
    }

    @Override
    public void onBackPressed() {
        finish();
    }

    private void getDetailData() {
        try{
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + GetSelectCouponCollectionDetailPHP)
                    .setListener(this)
                    .setKeys(GetSelectCouponCollectionDetailKeys)
                    .setValues(new String[]{cphId})
                    .setTag(GetSelectCouponCollectionDetailTag)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    //    private void setInitData() {
//        String[] name = {"Book of 50", "Book of 20","Book of 10"};
//        String[] id = {"1", "2","3"};
//        String[] sys = {"10","2","1"};
//        String[] adj = {"2","0","1"};
//        String[] coll = {"8","2","0"};
//
//        item_list.clear();
//        for (int i = 0; i < id.length; i++) {
//            LoadInDetailsArrayList list = new LoadInDetailsArrayList();
//            list.setItemName(name[i]);
//            list.setSys_L_Qty(sys[i]);
//            list.setId(id[i]);
//            list.setCsAdjQty(adj[i]);
//            list.setPcAdjQty(coll[i]);
//            item_list.add(list);
//        }
//        couponCollectionDetailsAdapter.notifyDataSetChanged();
//    }
    private void cast() {
        try{
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        tvCphNumber = findViewById(R.id.tv_transaction_id);
        tvTime = findViewById(R.id.tv_time);
        tvDate = findViewById(R.id.tv_date);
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
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }
    private void initValuesToViews() {
        try{
        tvActivityTitle.setText(R.string.coupon_collection_detail);

        tvCphNumber.setText(cphNumber);
        tvTime.setText(time);
        tvDate.setText(date);

        if(status.equals("P"))
        {
            btnConfirm.setText(R.string.confirm);
            btnConfirm.setVisibility(View.VISIBLE);
        }else if(status.equals("AR")){
            btnConfirm.setText(R.string.approve);
            btnConfirm.setVisibility(View.VISIBLE);
        }
        else
        {
            btnConfirm.setVisibility(View.INVISIBLE);
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }
    private void listener() {
        try{
        rlBack.setOnClickListener(view -> {
                showAlertDialog("", getResources().getString(R.string.Do_you_want_to_exit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "Exit", null);

        });
        btnConfirm.setOnClickListener(view -> {
//            Intent intent = new Intent(CouponCollectionDetailActivity.this, CouponCollectionActivity.class);
//            startActivity(intent);
//            finish();
            if (!isData()) {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_atleast_one_coupon), getResources().getString(R.string.ok), "", "");
            }
            else {

                    showAlertDialog("", getResources().getString(R.string.Do_you_want_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "Confirm", null);
                }

        });
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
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
    private void initCouponDetailRecyclerView() {
        rvItems = findViewById(R.id.rv_items_loadin_details);
        setCustomerLayoutManager();
        couponCollectionDetailsAdapter = new CouponCollectionDetailsAdapter(this, item_list,cphId);
        rvItems.setAdapter(couponCollectionDetailsAdapter);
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


    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try{
        if (String.valueOf(tag).equals("Confirm")) {
            if (status.equals("AR")) {
                Bundle bundle = new Bundle();
                bundle.putString("pageType", Variables.COUPON);
                bundle.putString("NeedDownload", "");
                EmployeeCodeFragment employeeDialog = new EmployeeCodeFragment();
                employeeDialog.setArguments(bundle);
                //employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
                employeeDialog.show(getSupportFragmentManager(), "EmployeeFailAlert");
            } else {
                CheckNetworkStatus status = new CheckNetworkStatus(this);
                if (status.isConnected() != null) {
                    if (!(isFinishing()) && !progressBar.isShowing()) {
                        progressBar.setCancelable(false);
                        progressBar.show();
                    }
                    insertCouponCall();
                }else {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                            getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "", null);
                }

            }
        }
        else if (String.valueOf(tag).equals("Exit")) {
            finish();
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    public Boolean isData() {
        for (int i = 0; i < item_list.size(); i++) {
            if (!(item_list.get(i).getCpd_FinalHigherQty().equals("0"))) {
                return true;
            }
        }
        return false;
    }

    private String getStatus() {
        // if qty is adjusted status should be 'AR', if no qty is altered status should be 'C'
        String flag = "C";
        for (int i = 0; i < item_list.size(); i++) {
            if ((((Integer.parseInt(item_list.get(i).getCpd_AdjHigherQty())) > 0 && !status.equals("AR")))) {
                flag = "AR";
            }
        }
        return flag;
    }

    public void insertCouponCall() {

//        if(logFile != null){
//            logFile.generateHeadLineLog(Constants.GetConfirmCouponCollectionTag);
//        }

        try {


            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.GetSelectConfirmCouponCollectionPHP)
                    .setTag(Constants.GetConfirmCouponCollectionTag)
                    .setKeys(GetConfirmCouponCollectionKeys)
                    .setValues(new String[]{cphId, getCouponItemsJson(), getCouponItemsSerialJson(), LoginSharedPref.getUsrId(),empID,getStatus(),LoginSharedPref.getRotCompanyCode()})
                    .setListener(this)
                    .setLogfile(true)
                    .setFullResponsePrint(true)
                    .setExcludePrinting("")
                    .start();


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

                obj.put("cpd_ID", item_list.get(i).getCpd_ID());
                obj.put("cpd_HigherQty", item_list.get(i).getCpd_HigherQty());
                obj.put("cpd_AdjHigherQty", item_list.get(i).getCpd_AdjHigherQty());
                obj.put("cpd_FinalHigherQty", item_list.get(i).getCpd_FinalHigherQty());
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

            ArrayList<SerialArrayList> dataSerial = BookLoadinDetailsTableAdapter.getAllBookDetailsDataByHeaderID(cphId);


            JSONObject obj;
            jsonArray = new JSONArray();
            for (int i = 0; i < dataSerial.size(); i++) {
                obj = new JSONObject();
                try {
                    obj.put("cpb_ID", dataSerial.get(i).getCpb_ID());  //bookid
                    obj.put("cpd_ID", dataSerial.get(i).getCpb_Cpd_ID()); //detail id
                    obj.put("IsChecked", dataSerial.get(i).getIsChecked()); //detail id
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

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    private void clearData() {
        item_list.clear();
        couponCollectionDetailsAdapter.notifyDataSetChanged();
    }

    @Override
//    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
//        switch (String.valueOf(tag)) {
//            case GetSelectCouponCollectionDetailTag: {
//                if (response.contains(Constants.JSON_NO_DATA)) {
//                    if (progressBar.isShowing()) {
//                        progressBar.dismiss();
//                    }
//
//                } else {
//                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetSelectCouponCollectionDetailJson,
//                            Constants.JSON_ARRAY_RESULT);
//
//                    if (res.length > 0) {
//                        try {
//                            clearData();
//                            for (String[] re : res) {
//                                CouponCollectionDataModel model = new CouponCollectionDataModel();
//                                model.setCph_ID(cphId);
//                                model.setCpd_ID(re[0]);
//                                model.setCpd_Cph_ID(re[1]);
//                                model.setCpd_Cpm_ID(re[2]);
//                                model.setCpm_Code(re[3]);
//                                model.setCpm_Name(re[4]);
//                                model.setCpd_HigherQty(re[5]);
//                                model.setCpd_AdjHigherQty(re[6]);
//                                model.setCpd_FinalHigherQty(re[7]);
//                                model.setStatus(re[8]);
//                                item_list.add(model);
//
//                            }
//                            couponCollectionDetailsAdapter.notifyDataSetChanged();
//
//                            String itmid = "";
//                            ArrayList<CouponCollectionDataModel> itemmodel = new ArrayList<>();
//                            for (int j = 0; j < item_list.size(); j++) {
//                                CouponCollectionDataModel listitem = new CouponCollectionDataModel();
//                                listitem.setCph_ID(cphId);
//                                listitem.setCpd_ID(item_list.get(j).getCpd_ID());
//                                listitem.setCpd_Cph_ID(item_list.get(j).getCpd_Cph_ID());
//                                listitem.setCpd_Cpm_ID(item_list.get(j).getCpd_Cpm_ID());
//                                listitem.setCpm_Code(item_list.get(j).getCpm_Code());
//                                listitem.setCpm_Name(item_list.get(j).getCpm_Name());
//                                listitem.setCpd_HigherQty(item_list.get(j).getCpd_HigherQty());
//                                listitem.setCpd_AdjHigherQty(item_list.get(j).getCpd_AdjHigherQty());
//                                listitem.setCpd_FinalHigherQty(item_list.get(j).getCpd_FinalHigherQty());
//                                listitem.setStatus(item_list.get(j).getStatus());
//
//
//                                if (itmid.length() > 0) {
//                                    itmid = itmid + "," + item_list.get(j).getCph_ID();
//                                } else {
//                                    itmid = item_list.get(j).getCph_ID();
//                                }
//
//                                itemmodel.add(listitem);
////                                CouponCollectionDetailTableAdapter.insertAllCouponCollectionDetails(listitem);
//                            }
//
//                            CouponMasterTableAdapter.insertCouponMasterDetails(itemmodel);
//
//                            for (String[] re : res) {
//                                String batchJson = "{\"BookDetail\":" + re[9] + "}";
//                                //if (re[3].equals("S") || re[3].equals("B")) {
//                                    ArrayList<SerialArrayList> serialArray = new ArrayList<>();
//                                    String[][] resNew = CustomVolleyRequest.returnResponse(batchJson, Constants.GetSelectCouponCollectionBookJson,
//                                            Constants.JSON_ARRAY_SERIAL);
//                                    for (int j = 0; j < resNew.length; j++) {
//
//                                        SerialArrayList model1 = new SerialArrayList();
//                                        model1.setCpb_ID(resNew[j][0]);
//                                        model1.setCpb_cph_ID(resNew[j][1]);
//                                        model1.setCpb_cpd_ID(resNew[j][2]);
//                                        model1.setCpb_BookNumber(resNew[j][3]);
//                                        model1.setStatus(resNew[j][4]);
//                                        model1.setIsChecked(resNew[j][5]);
//                                        serialArray.add(model1);
//
//                                    }
//
//                                    BookDetailsTableAdapter.insertAllSerial(serialArray);
//
//                                //}
//                            }
//                        } catch (Exception e) {
//                            //showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//                        }
//                    }
//                    if (progressBar.isShowing()) {
//                        progressBar.dismiss();
//                    }
//
//                }
//            }
//            break;
//            case GetConfirmCouponCollectionTag: {
//                if (response.contains(Constants.JSON_NO_DATA)) {
//                    if (progressBar.isShowing()) {
//                        progressBar.dismiss();
//                    }
//
//                } else {
//                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetConfirmCouponCollectionJson,
//                            Constants.JSON_ARRAY_RESULT);
//
//                    if (res.length > 0) {
//                        try {
//                            if (res[0][1].contains("Success")) {
//                                ArrayList<StockDataModel> Smodel = new ArrayList<>();
//                                for (int i = 0; i < item_list.size(); i++) {
//                                    StockDataModel list = new StockDataModel();
//                                    list.setItem_id(item_list.get(i).getCpd_ID());
//                                    list.setQuantity(item_list.get(i).getCpd_FinalHigherQty());
//                                    Smodel.add(list);
//                                }
//                                CouponVanStockTableAdapter.insertAllCouponVanStock(Smodel);
//                                Toast.makeText(this, getResources().getString(R.string.Coupon_LoadIn_has_been_done_successfully), Toast.LENGTH_SHORT).show();
//                                finish();
//                            }
//
//                        } catch (Exception e) {
//                            //showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//                        }
//                    }
//                    if (progressBar.isShowing()) {
//                        progressBar.dismiss();
//                    }
//
//                }
//            }
//            break;
//        }
//    }
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try{
        switch (String.valueOf(tag)) {
            case GetSelectCouponCollectionDetailTag: {
                Log.d("VolleyResponse", response);
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                } else {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetSelectCouponCollectionDetailJson, Constants.JSON_ARRAY_RESULT);
                    Log.d("ParsedResponse", Arrays.deepToString(res));
                    if (res.length > 0) {
                        try {
                            clearData();
                            ArrayList<CouponCollectionDataModel> item_list1 = new ArrayList<>();
                            for (String[] re : res) {
                                Log.d("LoopCheck", "Processing item: " + Arrays.toString(re));
                                CouponCollectionDataModel model = new CouponCollectionDataModel();
                                model.setCph_ID(cphId);   //headerid
                                model.setCpd_ID(re[0]);   // detail serial id
                                model.setCpd_Cph_ID(re[1]);  //headerid
                                model.setCpd_Cpm_ID(re[2]);  //couponid
                                model.setCpm_Code(re[3]);
                                if(languageManager.getLang().equals("en")) {
                                    model.setCpm_Name(re[4]);
                                }else{
                                    model.setCpm_Name(re[14]);

                                }
                                model.setCpd_HigherQty(re[5]);
                                model.setCpd_AdjHigherQty(re[6]);
                                model.setCpd_FinalHigherQty(re[7]);
                                model.setStatus(re[8]);
                                model.setCpm_Price(re[11]);
                                model.setLeaf_count(re[12]);
                                model.setCpm_Image(re[13]);
                                item_list.add(model);
                                item_list1.add(model);
                                //if(status.equals("P")) {
                                    processBatchJson(re[9], re[2]);
                                //}
                            }
                            couponCollectionDetailsAdapter.notifyDataSetChanged();
                            //if(status.equals("P")) {
                                CouponMasterTableAdapter.insertCouponMasterDetails(item_list1);

                                for (String[] re : res) {
                                    //processBatchLeafJson(re[10], re[2]);
                                    processCouponItemMappingJson(re[10], re[2], cphId);
                                }
                            //}

                        } catch (Exception e) {
                            Log.e("Error", "Exception in processing response: " + e.getMessage());
                        }
                    } else {
                        Log.d("LoopCheck", "No data found in res array");
                    }
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                }
                break;
            }//
            case GetConfirmCouponCollectionTag: {
                Log.d("VolleyResponse", response);
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar != null && progressBar.isShowing()){
                        progressBar.dismiss();
                    }

                    showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                            getResources().getString(R.string.try_again), getResources().getString(R.string.Discard),"", null);
                } else {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetConfirmCouponCollectionJson, Constants.JSON_ARRAY_RESULT);
                    Log.d("ParsedResponse", Arrays.deepToString(res));
                    if (res.length > 0) {
                        try {
                            if (res[0][1].contains("Success")) {
                                if ((status.equals("P") && (!getStatus().equals("AR"))) || status.equals("AR")) {
                                    ArrayList<StockDataModel> Smodel = new ArrayList<>();
                                    for (CouponCollectionDataModel item : item_list) {
                                        StockDataModel list = new StockDataModel();
                                        list.setItem_id(item.getCpd_Cpm_ID());
                                        list.setQuantity(item.getCpd_FinalHigherQty());
                                        Smodel.add(list);
                                    }
                                    CouponVanStockTableAdapter.insertAllCouponVanStock(Smodel);

                                    ArrayList<SerialArrayList> dataSerial = new ArrayList<>();
                                    ArrayList<SerialLeafArrayList> dataSerialLeaf = new ArrayList<>();

                                    dataSerialLeaf = BookLeafLoadinDetailsTableAdapter.getAllBookDetailsDataByHeaderIDWithchecked(cphId);
                                    dataSerial = BookLoadinDetailsTableAdapter.getAllBookDetailsDataByHeaderIDwithchecked(cphId);
                                    BookLeafDetailsTableAdapter.insertAllSerialLeaf(dataSerialLeaf);
                                    BookDetailsTableAdapter.insertAllSerial(dataSerial);

                                    ArrayList<CouponCollectionHeaderModel> headerModelList = new ArrayList<>();
                                    //for (CouponCollectionDataModel item : item_list) {
                                    CouponCollectionHeaderModel headerModel = new CouponCollectionHeaderModel();
                                    headerModel.setCph_ID(cphId);
                                    headerModel.setCph_Number(cphNumber);
                                    headerModel.setCph_rot_ID(LoginSharedPref.getRouteId());
                                    headerModel.setDate(date);
                                    headerModel.setTime(time);
                                    headerModel.setStatus(status);
                                    headerModelList.add(headerModel);
                                    //}
                                    CouponCollectionHeaderTableAdapter.insertAllCouponCollectionHeaderDetails(headerModelList);

                                    ArrayList<CouponCollectionDetailModel> detailModelList = new ArrayList<>();
                                    for (CouponCollectionDataModel item : item_list) {
                                        CouponCollectionDetailModel detailModel = new CouponCollectionDetailModel();
                                        detailModel.setCph_ID(item.getCph_ID());
                                        detailModel.setCpd_ID(item.getCpd_ID());
                                        detailModel.setCpd_Cph_ID(item.getCpd_Cph_ID());
                                        detailModel.setCpd_Cpm_ID(item.getCpd_Cpm_ID());
                                        detailModel.setCpm_Code(item.getCpm_Code());
                                        detailModel.setCpm_Name(item.getCpm_Name());
                                        detailModel.setCpd_HigherQty(item.getCpd_HigherQty());
                                        detailModel.setCpd_AdjHigherQty(item.getCpd_AdjHigherQty());
                                        detailModel.setCpd_FinalHigherQty(item.getCpd_FinalHigherQty());
                                        detailModel.setStatus(item.getStatus());
                                        detailModelList.add(detailModel);
                                    }
                                    CouponCollectionDetailTableAdapter.insertAllCouponCollectionDetails(detailModelList);

                                    Toast.makeText(this, getResources().getString(R.string.Coupon_LoadIn_has_been_done_successfully), Toast.LENGTH_SHORT).show();
                                    finish();
                                }else {
                                    finish();
                                }
                            }
                        } catch (Exception e) {
                            Log.e("Error", "Exception in confirming coupon collection: " + e.getMessage());
                        }
                    }
                    if (progressBar != null && progressBar.isShowing()){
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
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void processBatchJson(String batchJsonString,String couponid) {
        try {
            String batchJson = "{\"BookDetail\":" + batchJsonString + "}";
            Log.d("BatchJson", batchJson);
            ArrayList<SerialArrayList> serialArray = new ArrayList<>();
            ArrayList<SerialArrayList> serialArrayHeader = new ArrayList<>();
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
                //serialArrayHeader.add(model);
                processBatchLeafJson(res[6], couponid);
            }
            BookLoadinDetailsTableAdapter.insertAllSerial(serialArray);
           // BookHeaderTableAdapter.insertAllSerial(serialArrayHeader);
        } catch (Exception e) {
            Log.e("Error", "Batch JSON Processing Exception: " + e.getMessage());
        }
    }

    private void processBatchLeafJson(String batchleafJsonString,String couponid) {

            String batchleafJson = "{\"LeafDetail\":" + batchleafJsonString + "}";
            Log.d("LeafDetail", batchleafJson);
            ArrayList<SerialLeafArrayList> serialLeafArray = new ArrayList<>();
            String[][] resNew1 = CustomVolleyRequest.returnResponse(batchleafJson, Constants.GetSelectCouponCollectionBookLeafJson, Constants.JSON_ARRAY_SERIAL_LEAF);
            for (String[] res1 : resNew1) {
                SerialLeafArrayList model = new SerialLeafArrayList();
                model.setCbl_ID(res1[0]);    //bookid
                model.setCbl_Cph_ID(res1[1]);  //headerid
                model.setCbl_Cpd_ID(res1[2]);  //detail id
                model.setCbl_Cpb_ID(res1[3]);
                model.setCbl_Cpm_ID(couponid);
                model.setCbl_LeafNumber(res1[4]);
                model.setStatus(res1[5]);
                model.setIsCheckedLeaf(res1[6]);
                 serialLeafArray.add(model);
            }
            BookLeafLoadinDetailsTableAdapter.insertAllSerialLeaf(serialLeafArray);
            //BookHeaderTableAdapter.insertAllSerial(serialArrayHeader);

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
                model.setItm_Code(res[1]);
                model.setItm_Name(res[2]);
                model.setItm_Price(res[3]);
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
            case Constants.GetSelectCouponCollectionDetailTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.LoadInDetailTag, null);

                if (progressBar != null && progressBar.isShowing()){
                    progressBar.dismiss();
                }
            }
            break;

            case Constants.GetConfirmCouponCollectionTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "", null);

                if (progressBar != null && progressBar.isShowing()){
                    progressBar.dismiss();
                }
            }
            break;


        }
    }
    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_CODE_COUPON_DETAIL && resultCode == RESULT_OK && data != null) {
            String cphId = data.getStringExtra("CphID");
            String cpmId = data.getStringExtra("CpmID");
            String cpdID = data.getStringExtra("CpdID");
            String index = data.getStringExtra("Index");
            String cpmName = data.getStringExtra("CpmName");
            String sys = data.getStringExtra("Sys");
            String coll = data.getStringExtra("Coll");


            updateCouponCollectionDetails(cphId, cpmId, cpdID, cpmName, sys, coll,index);
        }
    }
    private void updateCouponCollectionDetails(String cphId, String cpmId, String cpdID, String cpmName, String sys, String coll, String index) {
            try{

              item_list.get(Integer.parseInt(index)).setCpd_FinalHigherQty(coll);
              int adj=Integer.parseInt(sys)-Integer.parseInt(coll);
              item_list.get(Integer.parseInt(index)).setCpd_AdjHigherQty(String.valueOf(adj));


        couponCollectionDetailsAdapter.notifyDataSetChanged();
            } catch (Exception ex) {
                ex.printStackTrace();
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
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