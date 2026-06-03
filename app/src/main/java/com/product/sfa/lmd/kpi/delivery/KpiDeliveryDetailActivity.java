package com.product.sfa.lmd.kpi.delivery;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.lmd.action_history.AHDelivery.AHDeliveryBatchTableAdapter;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.DeliveryDetailsDataModel;
import com.product.sfa.utils.sqlite.model.SubCategoryDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URLNEW;

public class KpiDeliveryDetailActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack{

    private ArrayList<DeliveryDetailsDataModel> delivery_details = new ArrayList<>();
    private KpiDeliveryDetailAdapter delivery_ItemsAdapter;

    private RecyclerView rvItems;
    private Spinner orderTypeSpinner, itemSpinner;
    SpinnerAdapter orderTypeAdapter, itemAdapter;
    private ArrayList<SpinnerDataModel> orderTypeList, itemList;

    ImageView ivBack, ivSearch, ivClear,ivFilter,ivDot;
    Button btnAlphabet;
    RelativeLayout rl_title;
    EditText etSearch;
    String otyId,pKey,customerId,customerCode,customerName,dspId,dlnId,orderId = "",remark = "",date,time,cname,page,pType,
            pos,voidFlag,uploadStatus,createdDate,delNoteInvType,paymentType;
    TextView tvActivityTitle,tvOrderType,tvRemark,tvName, tvdeliveryNmb,tvDate,tvDivider1,tvDivider2,tvPaymentType,tvDelnoteTag,tvInvoiceTag;
    TextView tvSubTotal,tvVat,tvTotalPrice,tvNoData,tvVoidStatus,tvDividerVoid,tvCusCode,tvTime;
    View albView;
    ImageView iv_menu;
    RelativeLayout rl_customer_details;
    double vat,totalAmount,subTotal;
    LinearLayout li_preview_image;
    public ProgressBar progressBar;
    LanguageManager languageManager;

    private Spinner categorySpinner, subCatSpinner;
    SpinnerAdapter categoryAdapter, subCatAdapter;
    private ArrayList<SpinnerDataModel> categoryList;
    private ArrayList<SpinnerDataModel> subCatList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_kpi_delivery_detail);
        AHDeliveryBatchTableAdapter.init(this);
        AHDeliveryBatchTableAdapter.deleteTempTable();
        CategoryTableAdapter.init(this);
        SubCategoryTableAdapter.init(this);
        getIntentValues();
        cast();
        initValuesToViews();
        initCustomerRecyclerView();
        deliveryDetailListPhp();
        listener();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


    }

    private void initValuesToViews() {
        iv_menu.setVisibility(View.INVISIBLE);
//        tvDivider1.setVisibility(View.GONE);
//        tvDivider2.setVisibility(View.GONE);
        tvActivityTitle.setText(getResources().getString(R.string.KPI_Delivery_Item_Detail));
//        tvVoidStatus.setVisibility(View.GONE);
//        tvDividerVoid.setVisibility(View.GONE);
        tvPaymentType.setText(pType);
//        if (pType.equals("HC") || pType.equals("CR"))
//            li_preview_image.setVisibility(View.GONE);
        tvCusCode.setText(customerCode);
        tvName.setText(customerName);
        tvDate.setText(date);
        tvTime.setText(time+"  |  "+paymentType);
        tvdeliveryNmb.setText(orderId + "  | ");
        if (languageManager.getLang().equals("en")) {
            tvdeliveryNmb.setText(orderId);
        }
        else {
            tvdeliveryNmb.setText( "  | " + orderId );
        }
        if("INV".equals(delNoteInvType)){
            tvInvoiceTag.setVisibility(View.VISIBLE);
            tvDelnoteTag.setVisibility(View.GONE);
        }else if("DNS".equals(delNoteInvType)){
            tvDelnoteTag.setVisibility(View.VISIBLE);
            tvInvoiceTag.setVisibility(View.INVISIBLE);
        }
        tvRemark.setMaxLines(1);
        tvRemark.setEllipsize(TextUtils.TruncateAt.END);
        if(remark == null){
            tvRemark.setText(getResources().getString(R.string.No_comments));
        }else{
            if(remark.equals("") ){
                tvRemark.setText(getResources().getString(R.string.No_comments));
            }else{
                tvRemark.setText(remark);
            }
        }
    }

    @Override
    public void onBackPressed() {
        finish();
    }
    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        iv_menu = albView.findViewById(R.id.iv_menu);
        iv_menu.setVisibility(View.VISIBLE);
        ivSearch = findViewById(R.id.iv_search_delivery_details_history);
        etSearch = findViewById(R.id.tv_search_delivery_details_history);
        li_preview_image = findViewById(R.id.li_preview_image);
        ivClear = findViewById(R.id.iv_clear_delivery_details_history);
        ivFilter = findViewById(R.id.iv_filter_delivery_detail_history);
        ivDot = findViewById(R.id.iv_greendot_delivery_detail_history);
        tvSubTotal = findViewById(R.id.tv_sub_total_val_delivery_detail_history);
        tvVat = findViewById(R.id.tv_vat_val_delivery_detail_history);
        tvTotalPrice = findViewById(R.id.tv_total_val_delivery_detail_history);
        tvOrderType = findViewById(R.id.tv_order_type_delivery_detail_history);
        tvRemark = findViewById(R.id.tv_remarks_delivery_details_history);
        tvDivider1 = findViewById(R.id.tv_customer_code_sep_fully_container);
        tvDivider2 = findViewById(R.id.tv_divider2_fully_container);
        rl_title = albView.findViewById(R.id.rl_back);
        tvCusCode = findViewById(R.id.tv_cus_code_fully_container);
        tvName = findViewById(R.id.tv_customer_name_fully_container);
        tvdeliveryNmb =findViewById(R.id.tv_customer_id_fully_container);
        tvVoidStatus =findViewById(R.id.tv_void_status_fully_container);
        tvDate = findViewById(R.id.tv_customer_date_fully_container);
        tvTime = findViewById(R.id.tv_customer_time_fully_container);
        tvNoData = findViewById(R.id.tv_nodata_delivery_detail_history);
        tvPaymentType = findViewById(R.id.tv_payment_type_val_history);
        tvDividerVoid = findViewById(R.id.tv_divider3_fully_container);
        tvDelnoteTag=findViewById(R.id.tv_delnote);
        tvInvoiceTag=findViewById(R.id.tv_invoice_tag);

        new DismissKeyboard(this, findViewById(R.id.rl_delivery_details_history));
        progressBar = new ProgressBar(this);
        languageManager =new LanguageManager(this);
        categorySpinner = findViewById(R.id.sp_categories);
        subCatSpinner = findViewById(R.id.sp_sub_categories);

    }
    private void deliveryDetailListPhp() {
        try{
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            if (!(isFinishing()) && !progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.SelKpiDeliveryDetailPHP)
                    .setTag(Constants.SelKpiDeliveryDetailTag)
                    .setListener(this)
                    .setKeys(Constants.SelKpiDeliveryDetailKeys)
                    .setValues(new String[]{dspId})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        } else {
            setCategorySpinner();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", "","");
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }



    }
    private void getIntentValues() {
//        if (getIntent().hasExtra("dlnId")) {
//            otyId = getIntent().getStringExtra("oty_id");
//            pKey = getIntent().getStringExtra("pKey");
            customerId = getIntent().getStringExtra("customer_id");
            customerCode = getIntent().getStringExtra("customer_code");
            customerName = getIntent().getStringExtra("customer_name");
            dspId = getIntent().getStringExtra("dsp_ID");
//            dlnId = getIntent().getStringExtra("dlnId");
            orderId = getIntent().getStringExtra("order_id");
//            remark = getIntent().getStringExtra("remark");
//            subTotal = getIntent().getStringExtra("subTotal");
//            vat = getIntent().getStringExtra("vat");
//            totalAmount = getIntent().getStringExtra("totalAmount");
            date = getIntent().getStringExtra("date");
            time = getIntent().getStringExtra("time");
        delNoteInvType = getIntent().getStringExtra("delNoteInvType");

        paymentType = getIntent().getStringExtra("paymentType");
//            pType = getIntent().getStringExtra("pType");
//            page = getIntent().getStringExtra("page");
//            voidFlag = getIntent().getStringExtra("voidFlag");
//            uploadStatus = getIntent().getStringExtra("uploadStatus");
//            pos = getIntent().getStringExtra("pos");
//            createdDate = getIntent().getStringExtra("createdDate");
//        } else {
//            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
//        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        pKey = savedInstanceState.getString("pKey");
        otyId = savedInstanceState.getString("oty_id");
        customerId = savedInstanceState.getString("customer_id");
        dspId = savedInstanceState.getString("dsp_id");
        dlnId = savedInstanceState.getString("dlnId");
        orderId = savedInstanceState.getString("order_id");
        remark = savedInstanceState.getString("remark");
//        subTotal = savedInstanceState.getString("subTotal");
//        vat = savedInstanceState.getString("vat");
//        totalAmount = savedInstanceState.getString("totalAmount");
        date = savedInstanceState.getString("date");
        time = savedInstanceState.getString("time");
        cname = savedInstanceState.getString("cname");
        voidFlag = savedInstanceState.getString("voidFlag");
        uploadStatus = savedInstanceState.getString("uploadStatus");
        pos = savedInstanceState.getString("pos");
        createdDate = savedInstanceState.getString("createdDate");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("pKey", pKey);
        outState.putString("oty_id", otyId);
        outState.putString("customer_id", customerId);
        outState.putString("dsp_id", dspId);
        outState.putString("order_id", orderId);
        outState.putString("remark", remark);
//        outState.putString("subTotal", subTotal);
//        outState.putString("vat", vat);
        outState.putString("dlnId", dlnId);
//        outState.putString("totalAmount", totalAmount);
        outState.putString("date", date);
        outState.putString("time", time);
        outState.putString("cname", cname);
        outState.putString("voidFlag", voidFlag);
        outState.putString("uploadStatus", uploadStatus);
        outState.putString("pos", pos);
        outState.putString("createdDate", createdDate);
    }
    private void setCategorySpinner() {
        categoryList = new ArrayList<>();
        ArrayList<CategoryDataModel> cateList = CategoryTableAdapter.getAllCategoryItems();
        SpinnerDataModel dataModel = new SpinnerDataModel();
        dataModel.setId("0");
        dataModel.setName(getResources().getString(R.string.all_category));
        categoryList.add(dataModel);
        for (int i = 0; i < cateList.size(); i++) {
            SpinnerDataModel data = new SpinnerDataModel();
            data.setId(cateList.get(i).getId());
            if (languageManager.getLang().equals("en")) {
                data.setName(cateList.get(i).getName());
            } else  {
                data.setName(cateList.get(i).getCatArabicName());
            }
            categoryList.add(data);
        }

        categoryAdapter = new SpinnerAdapter(KpiDeliveryDetailActivity.this, categoryList);
        categorySpinner.setAdapter(categoryAdapter);

    }
    private void setsubCatSpinner() {
        subCatList = new ArrayList<>();
        ArrayList<SubCategoryDataModel> subCateList = SubCategoryTableAdapter.getAllSubCatWithCatID(categoryList.get(categorySpinner.getSelectedItemPosition()).getId());
        SpinnerDataModel dataModel = new SpinnerDataModel();
        dataModel.setId("0");
        dataModel.setName(getResources().getString(R.string.all_Subcategory));
        subCatList.add(dataModel);
        for (int i = 0; i < subCateList.size(); i++) {
            SpinnerDataModel data = new SpinnerDataModel();
            data.setId(subCateList.get(i).getId());
            if (languageManager.getLang().equals("en")) {
                data.setName(subCateList.get(i).getName());
            } else {
                data.setName(subCateList.get(i).getSubArabicName());
            }
            subCatList.add(data);
        }

        subCatAdapter = new SpinnerAdapter(KpiDeliveryDetailActivity.this, subCatList);
        subCatSpinner.setAdapter(subCatAdapter);
    }
    private void spinnerFilter(String catId, String subCatId) {
        ArrayList<DeliveryDetailsDataModel> list = new ArrayList<>();
        for (int i = 0; i < delivery_details.size(); i++) {
            DeliveryDetailsDataModel model = delivery_details.get(i);
            if (catId.equals("0") && (subCatId.equals("") || subCatId.equals("0"))) {
                list.add(model);
            }else if(!(catId.equals("0")) && (subCatId.equals("") || subCatId.equals("0"))){
                if (catId.equals(model.getCat_id())) {
                    list.add(model);
                }
            } else if (!(catId.equals("") && (subCatId.equals("") || subCatId.equals("0")))) {
                if (catId.equals(model.getCat_id()) && subCatId.equals(model.getSub_id())) {
                    list.add(model);
                }
            }
        }
        delivery_ItemsAdapter.updateList(list);
        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }
        if (list.size() == 0) {
            tvNoData.setVisibility(View.VISIBLE);
        } else {
            tvNoData.setVisibility(View.GONE);
        }
    }

    private void initCustomerRecyclerView() {
        try{
        rvItems = findViewById(R.id.rv_items_delivery_details_history);
        setCustomerLayoutManager();
        delivery_ItemsAdapter = new KpiDeliveryDetailAdapter(this, delivery_details);
        rvItems.setAdapter(delivery_ItemsAdapter);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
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

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    private void handleResponseLoadInDetail(String response) {
          try{
        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.SelKpiDeliveryDetailJson, Constants.JSON_ARRAY_RESULT);
        if (res.length > 0) {
//            try {
                clearData();
                int i = 0;
                vat = 0;
                subTotal=0;
                totalAmount=0;
                for (String[] re : res) {
                    DeliveryDetailsDataModel model = new DeliveryDetailsDataModel();
                    model.setItem_id(re[0]);
                    model.setItemCode(re[1]);
                    if(languageManager.getLang().equals("en"))
                        model.setItm_name(re[2]);
                    else
                        model.setItm_name(re[18]);

                    model.setHUOM(re[3]);
                    model.setHQty(re[4]);
                    model.setLUOM(re[5]);
                    model.setLQty(re[6]);
                    model.setAdjHUOM(re[7]);
                    model.setAdjHQty(re[8]);
                    model.setAdjLUOM(re[9]);
                    model.setAdjLQty(re[10]);
                    model.setFinalHUOM(re[11]);
                    model.setFinalHQty(re[12]);
                    model.setFinalLUOM(re[13]);
                    model.setFinalLQty(re[14]);
                    model.setDsd_TotalQty(re[15]);
                    model.setDsd_ID(re[16]);
                    model.setDsd_dsp_ID(re[17]);
                    model.setSpec(re[19]);
                    model.setCat_id(re[20]);
                    model.setSub_id(re[21]);
                    model.setEnableOrderHold(re[22]);
                    model.setEnableReturnHold(re[23]);
                    model.setEnableDeliveryHold(re[24]);
                    model.setVat_percentage(re[25]);
                    model.setPrice(re[26]);
                    model.setPrd_BaseUOM(re[28]);
                    model.setTrans_type(re[29]);
                    model.setHigherPrice(re[30]);
                    model.setLowerPrice(re[31]);
                    model.setDsd_rsn_ID(re[32]);
                    model.setWeighingItem(re[33]);
                    double lineTotal = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", (Double.parseDouble((re[12])) * Double.parseDouble((re[30]))) +
                            (Double.parseDouble((re[14])) * Double.parseDouble((re[31])))));
                    model.setLineTotal(String.valueOf(lineTotal));
                    double vatpercent = Double.parseDouble(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",
                            (Double.parseDouble((re[25])) / 100) * lineTotal));
                    subTotal=subTotal+lineTotal;
                    vat=vat+vatpercent;
                    delivery_details.add(model);
                }
                delivery_ItemsAdapter.notifyDataSetChanged();

                totalAmount=subTotal+vat;
                tvSubTotal.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",subTotal));
                tvVat.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",vat));
                tvTotalPrice.setText(StartEndDayProcessSharedPref.getCurrency() + " " +String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",totalAmount));
//            tvTotalPrice.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", totalAmount + " "));

                if (delivery_details.size() == 0) {
                    tvNoData.setVisibility(View.VISIBLE);
                } else {
                    tvNoData.setVisibility(View.GONE);
                }

//                if (progressBar != null && progressBar.isShowing()) {
//                    progressBar.dismiss();
//                }
                for (String[] re : res) {
                    String batchJson = "{\"DispatchBatch\":" + re[27] + "}";
                    if (re[19].equals("S") || re[19].equals("Y")) {
                        ArrayList<BatchArrayList> batchArray = new ArrayList<>();
                        String[][] resNew = CustomVolleyRequest.returnResponse(batchJson, Constants.SelKpiDeliveryDetailBatchJson,
                                Constants.JSON_ARRAY_DISPATCH_BATCH);
                        for (int j = 0; j < resNew.length; j++) {

                            BatchArrayList model1 = new BatchArrayList();
                            model1.setLih_id(resNew[j][0]);
                            model1.setDspSerialId(resNew[j][1]);
                            model1.setDspDetailId(resNew[j][2]);
                            model1.setBatch_Code(resNew[j][3]);
                            model1.setBatch_Date(resNew[j][4]);
                            model1.setBatch_Uom(resNew[j][5]);
                            model1.setOrderedQty(resNew[j][6]);
                            model1.setAdjQty(resNew[j][7]);
                            model1.setLiQty(resNew[j][8]);
                            model1.setItemId(re[0]);
                            model1.setSpec(re[19]);
                            batchArray.add(model1);
                        }
                        if(re[19].equals("Y")||re[19].equals("S")) {
                            AHDeliveryBatchTableAdapter.insertAllBatchData(batchArray);
                        }
//                        else if(re[19].equals("S")) {
//                            DeliverySerialTableAdapter.insertDeliverySerialData(batchArray);
//                        }

                    }
                }
            if (progressBar != null && progressBar.isShowing()) {
                progressBar.dismiss();
            }
//            }
//            catch (Exception e)
//            {
//
//                showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//            }


        } else {


            if (progressBar != null && progressBar.isShowing()) {
                progressBar.dismiss();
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
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {

        try{
        switch (String.valueOf(tag)) {
            case Constants.SelKpiDeliveryDetailTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar != null && progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    tvNoData.setVisibility(View.VISIBLE);
                    clearData();
                    delivery_ItemsAdapter.notifyDataSetChanged();
                    setCategorySpinner();
                } else {

                    setCategorySpinner();
                    tvNoData.setVisibility(View.GONE);
                    handleResponseLoadInDetail(response);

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

    }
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
                .isCancelable(true)
                .show();
    }
    public ArrayList<DeliveryDetailsDataModel> filter(String searchKey) {
        ArrayList<DeliveryDetailsDataModel> list = new ArrayList<>();
        for (int i = 0; i < delivery_details.size(); i++) {
            DeliveryDetailsDataModel model = delivery_details.get(i);
            if (model.getItm_name().toLowerCase().contains(searchKey)||model.getItemCode().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }
    private void listener() {

        try{
        categorySpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                setsubCatSpinner();

                spinnerFilter(categoryList.get(position).getId(), "");
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });
        subCatSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                spinnerFilter(categoryList.get(categorySpinner.getSelectedItemPosition()).getId(), subCatList.get(position).getId());
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

//        ivFilter.setOnClickListener(v -> {
//            Intent intent = new Intent(AHDeliveryDetailActivity.this, FilterActivity.class);
//            intent.putExtra("fromPage", FilterFlag);
//            intent.putExtra("customer_id", customerId);
//            startActivity(intent);
//        });

        rl_title.setOnClickListener(view -> {
            finish();
        });
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                if (etSearch.getText().length() > 0) {
                    ivClear.setVisibility(View.VISIBLE);
                } else {
                    ivClear.setVisibility(View.INVISIBLE);
                }
            }

            @Override
            public void afterTextChanged(Editable editable) {
                if (etSearch.getText().length() > 0) {
                    ivClear.setVisibility(View.VISIBLE);
                    delivery_ItemsAdapter.updateList(filter(editable.toString().trim()));
                } else {
                    ivClear.setVisibility(View.INVISIBLE);
                    delivery_ItemsAdapter.updateList(delivery_details);
                }
            }

        });
        ivClear.setOnClickListener(view -> {
            etSearch.setText("");
        });
        tvRemark.setOnClickListener(v -> {
            if (tvRemark.getMaxLines() == 1){
                tvRemark.setMaxLines(Integer.MAX_VALUE);
            }
            else {
                tvRemark.setMaxLines(1);
                tvRemark.setEllipsize(TextUtils.TruncateAt.END);
            }

        });

//        li_preview_image.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//
//                String base64 = NewDeliveryHeaderTableAdapter.getSingleImage(Integer.parseInt(pKey));
//                if(base64 != null){
//                    ShowImageDialogInvoiceFragment showImageDialogInvoiceFragment = new ShowImageDialogInvoiceFragment();
//                    Bundle bundle = new Bundle();
//                    bundle.putString("image", base64);
//                    showImageDialogInvoiceFragment.setArguments(bundle);
//                    showImageDialogInvoiceFragment.show(getSupportFragmentManager(), "showImage");
//                }else{
//                    showAlertDialog("", getResources().getString(R.string.Image_not_found),
//                            getResources().getString(R.string.ok), "", "", "");
//                }
//            }
//        });
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


    }
    private void clearData() {
        delivery_details.clear();
        delivery_ItemsAdapter.notifyDataSetChanged();
    }

}