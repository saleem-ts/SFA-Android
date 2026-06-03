package com.product.sfa.lmd.action_history.AHDelivery;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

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

import com.product.sfa.R;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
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

public class AHDeliveryDetailActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack{

    private ArrayList<DeliveryDetailsDataModel> delivery_details = new ArrayList<>();
    private AHDeliveryDetailAdapter delivery_ItemsAdapter;

    private RecyclerView rvItems;

    ImageView ivBack, ivSearch, ivClear,ivFilter,ivDot;
    RelativeLayout rl_title;
    EditText etSearch;
    String otyId,pKey,customerId,customerCode,customerName,dspId,dlnId,orderId = "",remark = "",date,time,
            cname,page,pType,pos,voidFlag,uploadStatus,createdDate,delNoteInvType;
    TextView tvActivityTitle,tvOrderType,tvRemark,tvName, tvdeliveryNmb,tvDate,tvPaymentType;
    TextView tvSubTotal,tvVat,tvTotalPrice,tvNoData,tvCusCode,tvTime,tvDelnoteTag,tvInvoiceTag;
    View albView;
    ImageView iv_menu;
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
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ahdelivery_detail);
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
    }

    private void initValuesToViews() {
        iv_menu.setVisibility(View.INVISIBLE);

        tvActivityTitle.setText(getResources().getString(R.string.AH_Delivery_Item_Detail));
        tvPaymentType.setText(pType);
        tvCusCode.setText(customerCode);
        tvName.setText(customerName);
        tvDate.setText(date);
        tvTime.setText(time);
        tvdeliveryNmb.setText(orderId + "  | ");
        if (languageManager.getLang().equals("en")) {
            tvdeliveryNmb.setText(orderId);
        }
        else {
            tvdeliveryNmb.setText( "  | " + orderId );
        }
        if("INV".equals(delNoteInvType)){
            tvInvoiceTag.setVisibility(View.VISIBLE);
            tvDelnoteTag.setVisibility(View.INVISIBLE);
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
        rl_title = albView.findViewById(R.id.rl_back);
        tvCusCode = findViewById(R.id.tv_cus_code_fully_container);
        tvName = findViewById(R.id.tv_customer_name_fully_container);
        tvdeliveryNmb =findViewById(R.id.tv_customer_id_fully_container);
        tvDate = findViewById(R.id.tv_customer_date_fully_container);
        tvTime = findViewById(R.id.tv_customer_time_fully_container);
        tvNoData = findViewById(R.id.tv_nodata_delivery_detail_history);
        tvPaymentType = findViewById(R.id.tv_payment_type_val_history);

        new DismissKeyboard(this, findViewById(R.id.rl_delivery_details_history));
        progressBar = new ProgressBar(this);
        languageManager =new LanguageManager(this);
        categorySpinner = findViewById(R.id.sp_categories);
        subCatSpinner = findViewById(R.id.sp_sub_categories);
        tvDelnoteTag=findViewById(R.id.tv_delnote);
        tvInvoiceTag=findViewById(R.id.tv_invoice_tag);

    }
    private void deliveryDetailListPhp() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            if (!(isFinishing()) && !progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.SelAHDeliveryDetailPHP)
                    .setTag(Constants.SelAHDeliveryDetailTag)
                    .setListener(this)
                    .setKeys(Constants.SelAHDeliveryDetailKeys)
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

    }
    private void getIntentValues() {
        if (getIntent().hasExtra("dsp_ID")) {

            customerId = getIntent().getStringExtra("customer_id");
            customerCode = getIntent().getStringExtra("customer_code");
            customerName = getIntent().getStringExtra("customer_name");
            dspId = getIntent().getStringExtra("dsp_ID");
            orderId = getIntent().getStringExtra("order_id");
            date = getIntent().getStringExtra("date");
            time = getIntent().getStringExtra("time");
            delNoteInvType = getIntent().getStringExtra("delNoteInvType");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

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
        outState.putString("dlnId", dlnId);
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
            } else if (languageManager.getLang().equals("ar")) {
                data.setName(cateList.get(i).getCatArabicName());
            }
            categoryList.add(data);
        }

        categoryAdapter = new SpinnerAdapter(AHDeliveryDetailActivity.this, categoryList);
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
            } else if (languageManager.getLang().equals("ar")) {
                data.setName(subCateList.get(i).getSubcatArabicName());
            }
            subCatList.add(data);
        }

        subCatAdapter = new SpinnerAdapter(AHDeliveryDetailActivity.this, subCatList);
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
        rvItems = findViewById(R.id.rv_items_delivery_details_history);
        setCustomerLayoutManager();
        delivery_ItemsAdapter = new AHDeliveryDetailAdapter(this, delivery_details);
        rvItems.setAdapter(delivery_ItemsAdapter);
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

        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.SelAHDeliveryDetailJson, Constants.JSON_ARRAY_RESULT);
        if (res.length > 0) {
            try {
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
                            (Double.parseDouble((re[14])) * Double.parseDouble((re[31])))) + "");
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

                if (delivery_details.size() == 0) {
                    tvNoData.setVisibility(View.VISIBLE);
                } else {
                    tvNoData.setVisibility(View.GONE);
                }


                for (String[] re : res) {
                    String batchJson = "{\"DispatchBatch\":" + re[27] + "}";
                    if (re[19].equals("S") || re[19].equals("Y")) {
                        ArrayList<BatchArrayList> batchArray = new ArrayList<>();
                        String[][] resNew = CustomVolleyRequest.returnResponse(batchJson, Constants.SelAHDeliveryDetailBatchJson,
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

                    }
                }
            if (progressBar != null && progressBar.isShowing()) {
                progressBar.dismiss();
            }
            }
            catch (Exception e)
            {

                showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
            }


        } else {


            if (progressBar != null && progressBar.isShowing()) {
                progressBar.dismiss();
            }
        }

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case Constants.SelAHDeliveryDetailTag: {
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


    }
    private void clearData() {
        delivery_details.clear();
        delivery_ItemsAdapter.notifyDataSetChanged();
    }

}