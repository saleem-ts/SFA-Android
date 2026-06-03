package com.product.sfa.merchandisingothers.InStoreInventory;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.InStoreInventoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.InstoreInventoryDetailTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.InsLocItemsKeys;
import static com.product.sfa.utils.volley.Constants.InsLocItemsPHP;
import static com.product.sfa.utils.volley.Constants.InsLocItemsTag;
import static com.product.sfa.utils.volley.Constants.SelectLocItemsKeys;
import static com.product.sfa.utils.volley.Constants.SelectLocItemsPHP;
import static com.product.sfa.utils.volley.Constants.SelectLocItemsTag;

public class LocationItemsActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners  {


    RelativeLayout rlBack;
    RecyclerView rvRequest;
    View albView;
    ImageView ivBack,ivClear;
    EditText et_search;
    CardView cv_spinner1,cv_spinner2;
    TextView tvActivityTitle,tvNoData,tvcount;

    Spinner spUom;
    private ArrayList<SpinnerDataModel> spinnerUomList;
    SpinnerAdapter spinnerUomAdapter;
    TextView tv_Location,tvCount;

    String customer_id,transaction_id,fromPage,LocId,Location;
    private ArrayList<InstoreInventoryDataModel> locItemList = new ArrayList<>();
    private ArrayList<InstoreInventoryDataModel> locItemBatchList = new ArrayList<>();
    private LocationItemAdapter locationItemAdapter;
    ProgressBar progressBar;



    LanguageManager languageManager;

    CustomerDataModel cusData;
    Button btnProceed;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        InstoreInventoryDetailTableAdapter.init(this);
        InStoreInventoryTableAdapter.init(this);
        setContentView(R.layout.activity_main3);
        cast();
        getIntentValues();
        initValuesToViews();
        initCustomerRecyclerView();
        listeners();



    }


    @Override
    public void onResume() {
        super.onResume();

        if (InStoreInventoryTableAdapter.getDistinctPrdIdCount()>0){
            getProductDataFromTable();
        }
        else{
        getProductData();}

    }


    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            fromPage= getIntent().getStringExtra("fromPage");
            LocId= getIntent().getStringExtra("LocId");
            Location= getIntent().getStringExtra("Location");

        } else {
            throw new RuntimeException("No customerId has been send via intent");
        }
    }

    private void getProductData() {
        String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);

        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URLNEW + SelectLocItemsPHP)
                .setTag(SelectLocItemsTag)
                .setListener(this)
                .setKeys(SelectLocItemsKeys)
                .setValues(new String[]{
                        LoginSharedPref.getRouteId(), customer_id,cseID,LocId
                })
                .setSupplementary(null)
                .setLogfile(true)
                .start();
    }
    private void getProductDataFromTable() {
        locItemList.clear();
        locItemList.addAll(InStoreInventoryTableAdapter.getAllProduct());
        locationItemAdapter.notifyDataSetChanged();
        tvCount.setText(String.valueOf(locItemList.size()));
    }


    private void listeners() {
        rlBack.setOnClickListener(view -> {
            finish();
        });

        btnProceed.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ArrayList<InstoreInventoryDataModel> list = new ArrayList<>();
                locItemBatchList.clear();
                locItemBatchList.addAll(InstoreInventoryDetailTableAdapter.getAllProductNew());

                for (int i = 0; i < locItemBatchList.size(); i++) {
                    InstoreInventoryDataModel model = locItemBatchList.get(i);
                    if (!model.getAvailableQty().equals("0") )
                    {
                        list.add(model);
                    }
                }

                if (list.size()>0){
                    insertInstoreInventory();
                }else{
                    showAlertDialog("", getResources().getString(R.string.You_have_not_added_a_single_quantity), getResources().getString(R.string.Ok), "", "");
//
                }


//                if (SpecialPricerRequestTableAdapter.getCount()==0){
//                    showAlertDialog("", getResources().getString(R.string.You_have_not_added_a_single_Item), getResources().getString(R.string.Ok), "", "");
//
//                }else{
//                    Intent intent = new Intent(SpecialPriceItemSelectionActivity.this, SpecialPriceSummaryActivity.class);
//                    intent.putExtra("customer_id", customer_id);
//                    intent.putExtra("transaction_id", transaction_id);
//                    intent.putExtra("fromPage", fromPage);
//                    startActivity(intent);
//                    finish();
//                }

            }
        });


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

    private void initCustomerRecyclerView() {
        rvRequest = findViewById(R.id.rv_items);
        setCustomerLayoutManager();
        locationItemAdapter = new LocationItemAdapter(this, locItemList,Location);
        rvRequest.setAdapter(locationItemAdapter);
    }
    private void setCustomerLayoutManager() {
        rvRequest.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    private void initValuesToViews() {
        tvActivityTitle.setText(String.format((String) getText(R.string.Instore_Inventory_Items)));
        tv_Location.setText(Location);
    }

    private void cast() {
        albView = findViewById(R.id.abl_add_item_pricing);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
//        cv_spinner1 = findViewById(R.id.cv_spinner1);
//        cv_spinner2 = findViewById(R.id.cv_spinner2);


        tv_Location = findViewById(R.id.tv_Location);
        tvCount = findViewById(R.id.tvCount);
        btnProceed = findViewById(R.id.btnProceed);
        progressBar = new ProgressBar(this);


        languageManager = new LanguageManager(this);
    }


    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == Constants.SelectLocItemsTag) {
            locItemList.clear();
            locItemBatchList.clear();
            if (response.contains(Constants.JSON_NO_DATA)) {
                //  showAlertDialog("Alert", "Incorrect username or password", "OK", "", "login");
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                locItemList.clear();

                locationItemAdapter.notifyDataSetChanged();
            } else {
                InStoreInventoryTableAdapter.deleteTempTable();
                InstoreInventoryDetailTableAdapter.deleteTempTable();
                String[][] res = CustomVolleyRequest.returnResponse(response, Constants.SelectLocItemsJson,
                        Constants.JSON_ARRAY_RESULT);
                locItemList.clear();
                for (String[] re : res) {
                    String JobHeaderJson = "{\"BatchDetails\":" + re[4] + "}";

                    String[][] resNew = CustomVolleyRequest.returnResponse(JobHeaderJson, Constants.SelectLocItemsBatchJson,
                            Constants.JSON_BATCH_DETAILS);
                    InstoreInventoryDataModel model = new InstoreInventoryDataModel();
                    model.setPrd_ID(re[0]);
                    model.setPrd_Code(re[1]);
                    model.setPrd_Name(re[2]);
                    model.setBatchCount(re[3]);
                    locItemBatchList.clear();
                    for (int j = 0; j < resNew.length; j++) {
                        InstoreInventoryDataModel model1 = new InstoreInventoryDataModel();
                        model1.setPrd_ID(re[0]);
                        model1.setBatchNumber(resNew[j][0]);
                        model1.setExpiryDate(resNew[j][1]);
                        model1.setSoldQty(resNew[j][2]);
                        model1.setAvailableQty(resNew[j][3]);
                        locItemBatchList.add(model1);
                    }
                    InstoreInventoryDetailTableAdapter.insertBatchDetail(locItemBatchList);

                    locItemList.add(model);



            }
                InStoreInventoryTableAdapter.insertSingleOutOftStockMsg(locItemList);

                getProductDataFromTable();
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
        }
        }
else if(tag ==  InsLocItemsTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }

                showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                        getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.ResovedFeedbackTag);
            } else {

                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.InsLocItemsJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    if (res[0][0].equals("1")) {

                        finish();

                    } else {


                        showAlertDialog(res[0][1], res[0][2], getResources().getString(R.string.ok), "", "");
                    }
                }
//                    if (progressBar.isShowing()) {
//                        progressBar.dismiss();
//                    }
            }
        }

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }
    private void insertInstoreInventory() {
        String cseID = CustomerVisitStatusTableAdapter.getSingleCseId(transaction_id);

        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URLNEW + InsLocItemsPHP)
                .setTag(InsLocItemsTag)
                .setListener(this)
                .setKeys(InsLocItemsKeys)
                .setValues(new String[]{
                        LoginSharedPref.getRouteId(), customer_id,cseID,LoginSharedPref.getRotCompanyCode(),getInstoreJson()
                })
                .setSupplementary(null)
                .setLogfile(true)
                .start();
    }

    private String getInstoreJson() {

        ArrayList<InstoreInventoryDataModel> list = new ArrayList<>();
        locItemBatchList.clear();
        locItemBatchList.addAll(InstoreInventoryDetailTableAdapter.getAllProductNew());

        for (int i = 0; i < locItemBatchList.size(); i++) {
            InstoreInventoryDataModel model = locItemBatchList.get(i);
            if (!model.getAvailableQty().equals("0") )
            {
                list.add(model);
            }
        }

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < list.size(); i++) {
            obj = new JSONObject();
            try {



                if (!list.get(i).getAvailableQty().equals("0") ) {
                    obj.put("ItemId", list.get(i).getPrd_ID());
                    obj.put("BatchNumber", list.get(i).getBatchNumber());
                    obj.put("AvailableQty", list.get(i).getAvailableQty());
                    obj.put("LocName", LocId);
                }

            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        Loggable.d("TransferInItemsJson: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);

    }

}