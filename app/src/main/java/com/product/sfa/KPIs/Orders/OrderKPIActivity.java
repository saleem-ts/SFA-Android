package com.product.sfa.KPIs.Orders;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.NewCollectionHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.model.CollectionHeaderDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.volley.Constants.GetSalesOrders;
import static com.product.sfa.utils.volley.Constants.GetSalesOrdersRequestKeys;
import static com.product.sfa.utils.volley.Constants.GetSalesOrdersTag;

public class OrderKPIActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack{

    ArrayList<CollectionHeaderDataModel> CollectionHeaderArrayList = new ArrayList<>();
    RecyclerView rvItems;
    View inventView;
    RelativeLayout rlBack;
    TextView tvAppBarTitle, tvTotalOrderValue,tvNoData,tvCount,tvHeading;
    ImageView ivOrder;
    OrderKPIAdapter OrderAdapter;
    String[] CusName = {"Jw Marious Marquit Hotel","Jw Marious Marquit Hotel ","Jw Marious Marquit Hotel","Jw Marious Marquit Hotel","Jw Marious Marquit Hotel"};
    LanguageManager languageManager;
    ProgressBar progressBar;

    String type;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        CustomerTableAdapter.init(this);
        NewCollectionHeaderTableAdapter.init(this);

        setContentView(R.layout.activity_order_kpi);
        getIntentValues();
        cast();
        initValuestoviews();
        lisners();
        initItemsRecylerView();
        getOrderdata();
        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("type")) {
            type = getIntent().getStringExtra("type");
        }
    }

    @Override
    public void onBackPressed() {
        finish();
    }
    private void initValuestoviews() {
        if(type.equals("D")) {
            tvAppBarTitle.setText(R.string.quotations);
            tvHeading.setText(R.string.Total_Quotations);
            ivOrder.setImageDrawable(getResources().getDrawable(R.drawable.quo));
        }else {
            tvAppBarTitle.setText(R.string.sales_orders);
            tvHeading.setText(R.string.Total_Sales_Orders);
            ivOrder.setImageDrawable(getResources().getDrawable(R.drawable.total_orders));

        }
    }

    private void lisners() {
        rlBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private void cast() {
        inventView =findViewById(R.id.rl_Order_kpi_activity_parent);
        tvAppBarTitle=inventView.findViewById(R.id.tv_activity_title);
        rlBack=inventView.findViewById(R.id.rl_back);
        tvCount=inventView.findViewById(R.id.tv_total_count_Order);
        tvNoData=inventView.findViewById(R.id.tv_nodata_Order_collection_kpi);
        tvHeading=inventView.findViewById(R.id.tv_total_label_Order_report);
        ivOrder=inventView.findViewById(R.id.iv_order);
        languageManager = new LanguageManager(this);
        progressBar = new ProgressBar(this);
    }

    private void initItemsRecylerView() {
        rvItems= findViewById(R.id.rv_Order_collection_kpi);
        setCustomerLayoutManager();
        OrderAdapter= new OrderKPIAdapter( this, CollectionHeaderArrayList,type);
        rvItems.setAdapter( OrderAdapter);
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
    private void getOrderdata() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + GetSalesOrders)
                    .setTag(GetSalesOrdersTag)
                    .setListener(this)
                    .setKeys(GetSalesOrdersRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),type,LoginSharedPref.getUsrId(),StartEndDayProcessSharedPref.getUdpId()})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }

//        ArrayList<CollectionHeaderDataModel> collectionArrayList = new ArrayList<>();
//        collectionArrayList.addAll(NewCollectionHeaderTableAdapter.getOrderHeaderData(type));
//        for (int j = 0; j < collectionArrayList.size(); j++) {
//            CollectionHeaderDataModel collectionArray = new CollectionHeaderDataModel();
//            if(languageManager.getLang().equals("en")){
//                collectionArray.setCustomer_name(CustomerTableAdapter.getSingleCustomerName(collectionArrayList.get(j).getCus_id()));}
//            else {
//                collectionArray.setCustomer_name(CustomerTableAdapter.getSingleCustomerNameArabic(collectionArrayList.get(j).getCus_id()));
//            }
//            collectionArray.setCustomer_code(CustomerTableAdapter.getSingleCustomerCode(collectionArrayList.get(j).getCus_id()));
//            collectionArray.setCollection_date(collectionArrayList.get(j).getCollection_date());
//            collectionArray.setCollection_time(collectionArrayList.get(j).getCollection_time());
//            collectionArray.setpKey(collectionArrayList.get(j).getpKey());
//            collectionArray.setCus_id(collectionArrayList.get(j).getCus_id());
//            collectionArray.setOty_id(collectionArrayList.get(j).getOty_id());
//            collectionArray.setClr_id(collectionArrayList.get(j).getClr_id());
//            collectionArray.setClr_collection_number(collectionArrayList.get(j).getClr_collection_number());
//            collectionArray.setTransaction_id(collectionArrayList.get(j).getTransaction_id());
//            collectionArray.setOrd_coll_remarks(collectionArrayList.get(j).getOrd_coll_remarks());
//            collectionArray.setOrd_room_no(collectionArrayList.get(j).getOrd_room_no());
//            collectionArray.setVat(collectionArrayList.get(j).getVat());
//            collectionArray.setSubTotal(collectionArrayList.get(j).getSubTotal());
//            collectionArray.setCreate_date(collectionArrayList.get(j).getCreate_date());
//            collectionArray.setTotalAmount(collectionArrayList.get(j).getTotalAmount());
//            collectionArray.setVoidFlag(collectionArrayList.get(j).getVoidFlag());
//            collectionArray.setUpdate_status(collectionArrayList.get(j).getUpdate_status());
//            CollectionHeaderArrayList.add(collectionArray);
//        }
//        OrderAdapter.notifyDataSetChanged();
//        if (CollectionHeaderArrayList.size() > 0) {
//            tvNoData.setVisibility(View.GONE);
//        } else {
//            tvNoData.setVisibility(View.VISIBLE);
//        }
//
//        tvCount.setText(String.valueOf(CollectionHeaderArrayList.size()));



    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case GetSalesOrdersTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    tvNoData.setVisibility(View.VISIBLE);
                    OrderAdapter.notifyDataSetChanged();

                } else {
                    tvNoData.setVisibility(View.GONE);
                    CollectionHeaderArrayList.clear();
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetSalesOrdersJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {
                        CollectionHeaderDataModel model = new CollectionHeaderDataModel();
                        model.setOrder_id(res[i][0]);
                        model.setCus_id(res[i][1]);
                        model.setCustomer_code(res[i][2]);
                        if(languageManager.getLang().equals("en")) {
                            model.setCustomer_name(res[i][3]);
                        }else{
                            model.setCustomer_name(res[i][4]);

                        }
                        model.setOrderNumber(res[i][5]);
                        model.setCollection_date(res[i][6]);
                        model.setCollection_time(res[i][7]);
                        model.setStatus(res[i][8]);
                        model.setLpoNumber(res[i][9]);
                        model.setTotalAmount(res[i][10]);
                        model.setDiscount(res[i][11]);
                        model.setSubTotal(res[i][12]);
                        model.setVat(res[i][13]);
                        model.setGrandTotal(res[i][14]);
                        model.setVoidFlag(res[i][15]);
                        CollectionHeaderArrayList.add(model);
                    }
                    OrderAdapter.notifyDataSetChanged();
                    tvCount.setText(String.valueOf(CollectionHeaderArrayList.size()));
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                }
            }
            break;
        }

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == GetSalesOrdersTag) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetSalesOrdersTag);
        }
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setListener(this)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .isCancelable(false)
                .show();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}