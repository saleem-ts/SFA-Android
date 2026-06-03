package com.product.sfa.inventory.V2VTRANSFER.TransferIn;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.TransferOutStatusFlagTag;
import static com.product.sfa.utils.volley.Constants.transferInDetailNwTag;
import static com.product.sfa.utils.volley.Constants.vanToVanTransferCompletedDetailTag;

import android.annotation.TargetApi;
import android.content.Intent;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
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
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;

import com.product.sfa.FilterActivity;
import com.product.sfa.R;
import com.product.sfa.inventory.V2VTRANSFER.TransferIn.Serial.TransferInSerialActivity;
import com.product.sfa.inventory.V2VTRANSFER.TransferIn.TRINBatch.TransferInBatchActivity;
import com.product.sfa.inventory.V2VTRANSFER.TransferIn.VanToVanDetailFragmentNew;
import com.product.sfa.inventory.VanToVanTransfer.TransferIn.TRINBatch.BatchListner;
import com.product.sfa.inventory.VanToVanTransfer.TransferIn.TRINBatch.TRINBatchArrayList;
import com.product.sfa.inventory.VanToVanTransfer.TransferIn.TempTrIntBatchTableAdapter;
import com.product.sfa.inventory.VanToVanTransfer.TransferIn.TransferInItemFragment;
import com.product.sfa.inventory.VanToVanTransfer.TransferIn.TransferInListener;
import com.product.sfa.inventory.VanToVanTransfer.TransferIn.VanTransferDataModel;
import com.product.sfa.inventory.VanToVanTransfer.VanToVanListener;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.FilterDataModel;
import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TransferInDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TransferInHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.SubCategoryDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

public class TransferInDetailActivity extends AppCompact implements VanToVanListener, TransferInListener,CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners, BatchListner {
    TextView tvAppBarTitle, tvRoute,tvNoData,tvDate,tvCode;

    String filter = "N";
    EditText etSearch;
    ImageView ivClear,ivFilter,ivDot,ivArrow;
    View inventView,headerWidget,footerWidget;
    RecyclerView rvItems;
    RelativeLayout rl_Back,rl_footer1,rl_footer2,rlFilter,rlFilterDetail;
    LinearLayout ll_cancel,liFilter;
    TransferInDetailAdapter transferInDetailAdapters;
    Button btnCnfrm, btnRjct, btnCmplte;
    //private ArrayList<VanTransferDataModel> TransferInDetailList = new ArrayList<>();
    private ArrayList<VanTransferDataModel> TrInDetailLIst = new ArrayList<>();
    private ArrayList<TRINBatchArrayList> batchArray = new ArrayList<>();
    private LogFile logFile;
    String TransferCode,route,Status,createdDate = "",date,routeName;
    ProgressBar progressBar;
    RelativeLayout rlButton;
    int pkey;
    Handler handler = new Handler();

    LanguageManager languageManager;
    private Spinner categorySpinner, subCatSpinner;
    SpinnerAdapter categoryAdapter, subCatAdapter;
    private ArrayList<SpinnerDataModel> categoryList;
    private ArrayList<SpinnerDataModel> subCatList;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
//        try
        {
        super.onCreate(savedInstanceState);
        RouteItemsTableAdapter.init(this);
        TempTrIntBatchTableAdapter.init(this);
        ItemsUOMTableAdapter.init(this);
        StockTableAdapter.init(this);
        TransferInDetailTableAdapter.init(this);
        FilterTableAdapter.init(this);
        CategoryTableAdapter.init(this);
        SubCategoryTableAdapter.init(this);
        TransferInHeaderTableAdapter.init(this);
        setContentView(R.layout.activity_transfer_in_detail_new);
        getIntentValues();
        cast();
        initValuesToViews();
        listners();
        initItemsRecyclerView();
        callTransferInDetailPhp();
//        callTransferInStatusPhp();
        }
//        catch (Exception ex) {
//            ex.printStackTrace();
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//
//        }

    }



    public void onBackPressed() {
        try{
        FilterTableAdapter.clearAllFiltersForPage("TrInDetail");
        finish();
        new CustomAlertDialog.Builder()
                .with(TransferInDetailActivity.this)
                .setTitle("")
                .setDescription(getString(R.string.do_u_want_to_exit))
                .setPositiveButtonText(getString(R.string.yes))
                .setNegativeButtonText(getString(R.string.no))
                .isCancelable(true)
                .setListener(TransferInDetailActivity.this)
                .setTag("back")
                .show();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

        }

    }


    private void getIntentValues() {

        TransferCode = getIntent().getStringExtra("TransferCode");
        route = getIntent().getStringExtra("route");
        Status = getIntent().getStringExtra("Status");
        date = getIntent().getStringExtra("date");
        routeName = getIntent().getStringExtra("routeName");

    }
    private void cast() {

//        inventView =findViewById(R.id.abl_customer_selection);
//        tvAppBarTitle=inventView.findViewById(R.id.tv_activity_title);
//        rl_Back=inventView.findViewById(R.id.rl_back);
        rvItems=findViewById(R.id.rv_items_transfer_in_detail_activity);


        btnCnfrm = findViewById(R.id.btn_confirm_transfer_out_activity);
        btnRjct = findViewById(R.id.btn_rejct_transfer_out_activity);

        rlButton = findViewById(R.id.rl_button_transfer_out_activity);
        tvNoData = findViewById(R.id.tv_nodata_loadin_details);
        ivFilter = findViewById(R.id.iv_filter_load_in_details);
        progressBar = new ProgressBar(this);
        languageManager = new LanguageManager(this);
        categorySpinner = findViewById(R.id.sp_categories);
        subCatSpinner = findViewById(R.id.sp_sub_categories);


        inventView = findViewById(R.id.abl_customer_selection);

        rl_Back = inventView.findViewById(R.id.rl_back);
        tvAppBarTitle = inventView.findViewById(R.id.tv_activity_title);
        headerWidget = findViewById(R.id.loadin_header);
        tvRoute = findViewById(R.id.tv_Route);
        tvDate = findViewById(R.id.tv_date);
        tvCode = findViewById(R.id.tv_code);
        ivArrow = findViewById(R.id.image2);

        etSearch = findViewById(R.id.et_search_loadin_details);
        ivClear = findViewById(R.id.iv_clear_loadin_details);
        ivDot = findViewById(R.id.iv_greendot_load_in_details);
        rlFilter = findViewById(R.id.rl_filter);
        rlFilterDetail = findViewById(R.id.rl_filtering_section);

        ll_cancel = findViewById(R.id.ll_cancel);
        liFilter = findViewById(R.id.ll_dropdown);

        RelativeLayout footerWidget = findViewById(R.id.footerLayout);

        btnCnfrm = footerWidget.findViewById(R.id.btn_confirm_transfer_out_activity);
        btnRjct = footerWidget.findViewById(R.id.btn_rejct_transfer_out_activity);
        btnCmplte = footerWidget.findViewById(R.id.btn_complete_transfer_out_activity);
        rl_footer1 = footerWidget.findViewById(R.id.rltrout);
        btnCmplte.setVisibility(View.GONE);

        if (logFile == null)
            logFile = new LogFile(this);
        new DismissKeyboard(this, findViewById(R.id.rl_transfer_in_detail_activity));


    }

    private void initValuesToViews() {
        tvAppBarTitle.setText(getResources().getString(R.string.Trasfer_In));
        tvRoute.setText(routeName);
        tvDate.setText(date);
        tvCode.setText(TransferCode);
        ivArrow.setColorFilter(Color.parseColor("#EF2D2D")); // Green tint
        ivArrow.setImageResource(R.drawable.tr_in_arrow);
        if(Status.equals("RC")){
            // callTransferInRCDetailPhp();
            rlButton.setVisibility(View.GONE);

        }

    }


    @Override
    public void onResume() {
        super.onResume();

    }

    private void getItemDetailData() {
//        try
        {
        TrInDetailLIst.clear();
        ArrayList<VanTransferDataModel> list = new ArrayList<>();
        list.addAll(TransferInDetailTableAdapter.getAllTransferInDetailData(TransferCode));
        for(int i=0;i< list.size();i++)
        {

            VanTransferDataModel model = new VanTransferDataModel();
            model.setItemCode(list.get(i).getItemCode());
            model.setItemID(RouteItemsTableAdapter.getSingleItemCode(list.get(i).getItemCode()));
            if (languageManager.getLang().equals("en")) {
                model.setItemName(RouteItemsTableAdapter.getSingleItemName(list.get(i).getItemCode()));
            }else {
                model.setItemName(RouteItemsTableAdapter.getSingleArabicItemName(list.get(i).getItemCode()));
            }
            model.setCatId(RouteItemsTableAdapter.getCatIdByPrdId(list.get(i).getItemCode()));
            model.setSubCatId(RouteItemsTableAdapter.getSubCatIdByPrdId(list.get(i).getItemCode()));
            model.setHUOM(list.get(i).getHUOM());
            model.setHUOMName(ItemsUOMTableAdapter.getSingleUomName(list.get(i).getHUOM()));

            model.setLUOM(list.get(i).getLUOM());
            model.setLUOMName(ItemsUOMTableAdapter.getSingleUomName(list.get(i).getLUOM()));

            model.setAdjHUOM(list.get(i).getHUOM());
            model.setAdjLUOM(list.get(i).getLUOM());
            model.setConfirmHUOM(list.get(i).getHUOM());
            model.setConfirmLUOM(list.get(i).getLUOM());
            model.setWeighingItem(list.get(i).getWeighingItem());
            if (list.get(i).getHQty().equals("")){
                if (list.get(i).getWeighingItem().equals("Y")) {
                    model.setHQty(String.format(Locale.US,"%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble("0")));
                } else {
                    model.setHQty("0");
                }
            }
            else{
                if (list.get(i).getWeighingItem().equals("Y")) {
                    model.setHQty(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(list.get(i).getHQty())));
                    model.setAdjQty(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(list.get(i).getHQty())));
                }else{
                    model.setHQty(list.get(i).getHQty());
                    model.setAdjQty(list.get(i).getHQty());
                }
            }

            if (list.get(i).getLQty().equals("")){
                if (list.get(i).getWeighingItem().equals("Y")) {
                    model.setLQty(String.format(Locale.US,"%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble("0")));
                    model.setAdjLQty(String.format(Locale.US,"%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble("0")));
                } else {
                    model.setLQty("0");
                    model.setAdjLQty("0");
                }
            }
            else{
                if (list.get(i).getWeighingItem().equals("Y")) {
                    model.setLQty(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(list.get(i).getLQty())));
                    model.setAdjLQty(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(list.get(i).getLQty())));
                }else{
                    model.setLQty(list.get(i).getLQty());
                    model.setAdjLQty(list.get(i).getLQty());
                }
            }

            if (list.get(i).getAdjQty().equals("")){
                if (list.get(i).getWeighingItem().equals("Y")) {
                    // For weighing items, keep it empty or set a default like "0.000"
                    model.setAdjQty(String.format(Locale.US,"%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble("0")));
                } else {
                    model.setAdjQty("0");
                }
            }
            else{
                if (list.get(i).getWeighingItem().equals("Y"))
                    model.setAdjQty(String.format(Locale.US,"%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(list.get(i).getAdjQty())));
                else
                    model.setAdjQty(list.get(i).getAdjQty());
            }



            if (list.get(i).getLAdjQty().equals("")){
                if (list.get(i).getWeighingItem().equals("Y")) {
                    model.setLAdjQty(String.format(Locale.US,"%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble("0")));
                } else {
                    model.setLAdjQty("0");
                }
            }
            else{
                if (list.get(i).getWeighingItem().equals("Y"))
                    model.setLAdjQty(String.format(Locale.US,"%,." + StartEndDayProcessSharedPref.getweighing_decimalcount() + "f", Double.parseDouble(list.get(i).getLAdjQty())));
                else
                    model.setLAdjQty(list.get(i).getLAdjQty());
            }
            model.setCsQty("0");
            model.setPcQty("0");
            model.setIndex(i);

            TrInDetailLIst.add(model);
        }
        transferInDetailAdapters.notifyDataSetChanged();
        setCategorySpinner();
        }
//        catch (Exception ex) {
//            ex.printStackTrace();
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//
//        }
    }

    private void listners() {
//        try
        {
        rl_Back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                FilterTableAdapter.clearAllFiltersForPage("TrInDetail");
                finish();
            }
        });
        btnCnfrm.setOnClickListener(view -> {
            btnCnfrm.setEnabled(false);

            int chkbal = 0;
            for (int i = 0; i < TrInDetailLIst.size(); i++) {
                if (!TrInDetailLIst.get(i).getLAdjQty().equals("0") || !TrInDetailLIst.get(i).getAdjQty().equals("0")) {
                    chkbal = 1;
                    break;
                }

            }
            if (chkbal == 1) {

                CheckNetworkStatus status = new CheckNetworkStatus(this);
                if (status.isConnected() != null) {
//                    progressBar.setCancelable(false);
//                    progressBar.show();
                    btnCnfrm.setEnabled(true);
                    showAlertDialog("", getResources().getString(R.string.Do_you_want_to_confirm), getResources().getString(R.string.yes), getResources().getString(R.string.no), "Confirm", null);
//                    if (progressBar.isShowing()) {
//                        progressBar.dismiss();
//                    }


                } else {
                    btnCnfrm.setEnabled(true);
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                            getResources().getString(R.string.Try_Again), getResources().getString(R.string.Discard), "", null);
                }
            } else {
                btnCnfrm.setEnabled(true);
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_item_selected),
                        getResources().getString(R.string.ok), null, "", null);
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
            }

        });
        btnRjct.setOnClickListener(view -> {

            showAlertDialog("", getResources().getString(R.string.Do_you_want_to_Reject), getResources().getString(R.string.yes), getResources().getString(R.string.no), "Reject", null);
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
                transferInDetailAdapters.updateList(filter(editable.toString().toLowerCase()));
                if (etSearch.getText().length() > 0) {
                    ivClear.setVisibility(View.VISIBLE);
                } else {
                    ivClear.setVisibility(View.INVISIBLE);
                }
            }

        });
        ivClear.setOnClickListener(view -> {
            etSearch.setText("");
        });

            ivFilter.setOnClickListener(v -> {
                if(filter.equals("N")) {
                    filter = "Y";
                    liFilter.setVisibility(View.VISIBLE);
                    rlFilterDetail.setVisibility(View.VISIBLE);
                    ll_cancel.setVisibility(View.GONE);
                }else {
                    filter = "N";
                    liFilter.setVisibility(View.GONE);
                    ll_cancel.setVisibility(View.GONE);
                    rlFilterDetail.setVisibility(View.GONE);

                }

            });
            rlFilter.setOnClickListener(view -> {
                if (rlFilterDetail.getVisibility() == View.VISIBLE) {
                    rlFilterDetail.setVisibility(View.GONE);
                } else {
                    rlFilterDetail.setVisibility(View.VISIBLE);
                }
            });
            ll_cancel.setOnClickListener(view -> {
                spinnerFilter("0", "0");
                categoryList.clear();
                setCategorySpinner();
                filter = "N";
                rlFilterDetail.setVisibility(View.GONE);
            });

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
        }
//        catch (Exception ex) {
//            ex.printStackTrace();
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//
//        }

    }

    private void setCategorySpinner() {
//        try
        {
        categoryList = new ArrayList<>();
        ArrayList<CategoryDataModel> cateList = CategoryTableAdapter.getAllCategoryItems();
        SpinnerDataModel dataModel = new SpinnerDataModel();
        dataModel.setId("0");
        dataModel.setName(getResources().getString(R.string.Category));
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

        categoryAdapter = new SpinnerAdapter(TransferInDetailActivity.this, categoryList);
        categorySpinner.setAdapter(categoryAdapter);
        }
//        catch (Exception ex) {
//            ex.printStackTrace();
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//
//        }

    }

    private void setsubCatSpinner() {
        subCatList = new ArrayList<>();
        ArrayList<SubCategoryDataModel> subCateList = SubCategoryTableAdapter.getAllSubCatWithCatID(categoryList.get(categorySpinner.getSelectedItemPosition()).getId());
        SpinnerDataModel dataModel = new SpinnerDataModel();
        dataModel.setId("0");
        dataModel.setName(getResources().getString(R.string.SubCategory));
        subCatList.add(dataModel);
        for (int i = 0; i < subCateList.size(); i++) {
            SpinnerDataModel data = new SpinnerDataModel();
            data.setId(subCateList.get(i).getId());
            if (languageManager.getLang().equals("en")) {
                data.setName(subCateList.get(i).getName());
            } else if (languageManager.getLang().equals("ar")) {
                data.setName(subCateList.get(i).getSubArabicName());
            }
            subCatList.add(data);
        }

        subCatAdapter = new SpinnerAdapter(TransferInDetailActivity.this, subCatList);
        subCatSpinner.setAdapter(subCatAdapter);
    }

    private void spinnerFilter(String catId, String subCatId) {
        ArrayList<VanTransferDataModel> list = new ArrayList<>();
        for (int i = 0; i < TrInDetailLIst.size(); i++) {
            VanTransferDataModel model = TrInDetailLIst.get(i);
            if (catId.equals("0") && (subCatId.equals("") || subCatId.equals("0"))) {
                list.add(model);
            }else if(!(catId.equals("0")) && (subCatId.equals("") || subCatId.equals("0"))){
                if (catId.equals(model.getCatId())) {
                    list.add(model);
                }
            } else if (!(catId.equals("") && (subCatId.equals("") || subCatId.equals("0")))) {
                if (catId.equals(model.getCatId()) && subCatId.equals(model.getSubCatId())) {
                    list.add(model);
                }
            }
        }
        transferInDetailAdapters.updateList(list);
        if(Integer.parseInt(catId) > 0) {
            ivDot.setVisibility(View.VISIBLE);
            ll_cancel.setVisibility(View.VISIBLE);
        }
        else {
            ivDot.setVisibility(View.GONE);
            ll_cancel.setVisibility(View.GONE);
        }
        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }
        if (list.size() == 0) {
            tvNoData.setVisibility(View.VISIBLE);
        } else {
            tvNoData.setVisibility(View.GONE);
        }
    }


    private void filteredData() {

        if (FilterTableAdapter.getAllFiltersForPage("TrInDetail", getString(R.string.flt_type_cat)).size() > 0 ||
                FilterTableAdapter.getAllFiltersForPage("TrInDetail", getString(R.string.flt_type_subcat)).size() > 0) {
            ArrayList<VanTransferDataModel> list = new ArrayList<>();
            for (int i = 0; i < TrInDetailLIst.size(); i++) {
                VanTransferDataModel model = TrInDetailLIst.get(i);
                if (isCategoryExists(model.getCatId()) && isSubCategoryExists(model.getSubCatId())) {
                    list.add(model);
                }
            }
            transferInDetailAdapters.updateList(list);
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if (list.size() == 0) {
               // tvNoData.setVisibility(View.VISIBLE);
            } else {
                tvNoData.setVisibility(View.GONE);
            }
            //  ivDot.setVisibility(View.VISIBLE);
        }
        else {
            transferInDetailAdapters.updateList(TrInDetailLIst);
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if(TrInDetailLIst.size() == 0){
                tvNoData.setVisibility(View.VISIBLE);
            }else{
                tvNoData.setVisibility(View.GONE);
            }
            //  ivDot.setVisibility(View.INVISIBLE);

        }

    }

    private Boolean isCategoryExists(String catID) {

        ArrayList<FilterDataModel> filterCatData = FilterTableAdapter.getAllFiltersForPage("TrInDetail", getString(R.string.flt_type_cat));
        for (int i = 0; i < filterCatData.size(); i++) {
            if (filterCatData.get(i).getFltID().equals(catID)) {
                return true;
            }
        }
        return false;
    }

    private Boolean isSubCategoryExists(String subCatID) {
        ArrayList<FilterDataModel> filterSubCatData = FilterTableAdapter.getAllFiltersForPage("TrInDetail", getString(R.string.flt_type_subcat));
        for (int i = 0; i < filterSubCatData.size(); i++) {
            if (filterSubCatData.get(i).getFltID().equals(subCatID)) {
                return true;
            }
        }
        return false;
    }



    public ArrayList<VanTransferDataModel> filter(String searchKey) {
        ArrayList<VanTransferDataModel> list = new ArrayList<>();
        for (int i = 0; i < TrInDetailLIst.size(); i++) {
            VanTransferDataModel model = TrInDetailLIst.get(i);
            if (model.getItemName().toLowerCase().contains(searchKey) || model.getItemID().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }


    private void initItemsRecyclerView() {
//        try
        {

        rvItems= findViewById(R.id.rv_items_transfer_in_detail_activity);
        SimpleItemAnimator itemAnimator = (SimpleItemAnimator) rvItems.getItemAnimator();
        itemAnimator.setSupportsChangeAnimations(false);
        setCustomerLayoutManager();
        transferInDetailAdapters= new TransferInDetailAdapter( this, TrInDetailLIst,Status,TransferCode);
        // transferInDetailAdapters= new TransferInDetailAdapter( this, TrInDetailLIst);
        rvItems.setAdapter( transferInDetailAdapters);
        }
//        catch (Exception ex) {
//            ex.printStackTrace();
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//
//        }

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



    private void callTransferInDetailPhp() {
        try{
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.transferInDetailNwPHP)
                    .setTag(transferInDetailNwTag)
                    .setListener(this)
                    .setKeys(Constants.transferInDetailNwKeys)
                    .setValues(new String[]{TransferCode})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        }else {
            showAlertDialog(getResources().getString(R.string.alert),getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok),"","",null);
        }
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

    public void insertTransferInPhpCall() {
      try{
        if (logFile != null) {
            logFile.generateHeadLineLog(Constants.InsTransferInTag);
        }
        createdDate = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_HH_MM_A_24);

        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URL + Constants.InsTransferInPHP)
                .setTag(Constants.InsTransferInTag)
                .setKeys(Constants.InsTransferInRequestKeys)
                .setValues(new String[]{TransferCode,getTransferOutJson(),createdDate,getString(R.string.datakey),getTransferInBatchJson()})
                .setListener(this)
                .setLogfile(true)
                .start();

        TransferInHeaderTableAdapter.updateUploadStatusTransferIn(TransferCode,"RC");
//        finish();
      } catch (Exception ex) {
          ex.printStackTrace();
          StackTraceElement element = ex.getStackTrace()[0];
          String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
          String fullMessage = String.valueOf(ex) + "\n" + location;
          showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

      }
    }

    public void rejectTransferInPhpCall() {
        try{

        if (logFile != null) {
            logFile.generateHeadLineLog(Constants.TransferInRejectTag);
        }
        createdDate = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_HH_MM_A_24);
        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URL + Constants.TransferInRejectPHP)
                .setTag(Constants.TransferInRejectTag)
                .setKeys(Constants.TransferInRejectRequestKeys)
                .setValues(new String[]{TransferCode,"RR", StartEndDayProcessSharedPref.getUdpId(),createdDate,getString(R.string.datakey)})
                .setListener(this)
                .setLogfile(true)
                .start();
        TransferInHeaderTableAdapter.updateUploadStatusTransferIn(TransferCode,"RR");
        finish();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

        }
    }

    private String getTransferOutJson() {

        ArrayList<VanTransferDataModel> list = new ArrayList<>();
        for (int i = 0; i < TrInDetailLIst.size(); i++) {
            VanTransferDataModel model = TrInDetailLIst.get(i);
            if (!model.getAdjQty().equals("0") || !model.getLAdjQty().equals("0"))
            {
                list.add(model);
            }
        }

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < list.size(); i++) {
            obj = new JSONObject();
            try {
                if (!list.get(i).getAdjQty().equals("0") || !list.get(i).getLAdjQty().equals("0")) {

//                    obj.put("ConfirmHUOM", list.get(i).getConfirmHUOM());
//                    obj.put("ConfirmHQty", (Integer.parseInt(list.get(i).getHQty())-Integer.parseInt(list.get(i).getAdjQty())));
//                    obj.put("ConfirmLUOM", list.get(i).getConfirmLUOM());
//                    obj.put("ConfirmLQty",(Integer.parseInt(list.get(i).getLQty())-Integer.parseInt(list.get(i).getLAdjQty())));
                    obj.put("ConfirmHUOM", list.get(i).getConfirmHUOM());
                    obj.put("ConfirmHQty", list.get(i).getAdjQty());
                    obj.put("ConfirmLUOM", list.get(i).getConfirmLUOM());
                    obj.put("ConfirmLQty", list.get(i).getLAdjQty());
                    obj.put("Prdid", list.get(i).getItemCode());
//                    obj.put("AdjHQty", list.get(i).getCsQty());
//                    obj.put("AdjLQty", list.get(i).getPcQty());
//                    obj.put("AdjHUOM", list.get(i).getAdjHUOM());
//                    obj.put("AdjLUOM", list.get(i).getAdjLUOM());
                    obj.put("AdjHQty", list.get(i).getCsQty());
                    obj.put("AdjLQty", list.get(i).getPcQty());
                    obj.put("AdjHUOM", list.get(i).getAdjHUOM());
                    obj.put("AdjLUOM", list.get(i).getAdjLUOM());

                }

            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        Loggable.d("TransferInItemsJson: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);

    }
    private String getTransferInBatchJson() {
        ArrayList<BatchArrayList> vanStock_list = new ArrayList<>();
        vanStock_list = TempTrIntBatchTableAdapter.getAllBatchData();


        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < vanStock_list.size(); i++) {
            obj = new JSONObject();
            try {
                if (!vanStock_list.get(i).getLiQty().equals("0") ) {

                    obj.put("vvb_ID", vanStock_list.get(i).getBatch_Code());
                    obj.put("vvb_AdjustedQty", vanStock_list.get(i).getAdjQty());
                    obj.put("vvb_LoadInQty", vanStock_list.get(i).getLiQty());
                    obj.put("vvb_prd_ID", vanStock_list.get(i).getItemId());
                    obj.put("dsp_serial_id", vanStock_list.get(i).getDspSerialId());

                }

            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        Loggable.d("TransferInItemsJson: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);

    }

    private void getTransferOutStatusPhpCall() {
        try{
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.TransferOutStatusFlagPHP)
                    .setKeys(Constants.TransferOutStatusFlagRequestKeys)
                    .setValues(new String[]{TransferCode, getString(R.string.datakey)})
                    .setTag(TransferOutStatusFlagTag)
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.Try_Again), getResources().getString(R.string.Discard), "", null);
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

        }
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try{
        if (String.valueOf(tag).equals("Confirm")) {

            FilterTableAdapter.clearAllFiltersForPage("TrInDetail");
            getTransferOutStatusPhpCall();
            // insertTransferInPhpCall();
        } else if (String.valueOf(tag).equals("success")) {
            finish();
        }  else if (String.valueOf(tag).equals("back")) {
            finish();
        }else if(String.valueOf(tag).equals("Yes")){
            finish();
        }else if(String.valueOf(tag).equals("Reject")){
            FilterTableAdapter.clearAllFiltersForPage("TrInDetail");
            rejectTransferInPhpCall();
        }else if (String.valueOf(tag).equals("senderCancel")) {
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



    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @TargetApi(Build.VERSION_CODES.N)
    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {

        try{
        switch (String.valueOf(tag)) {
            case transferInDetailNwTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }
                    if (logFile != null) {
                        logFile.generateHeadLineLog(transferInDetailNwTag);
                        logFile.generateKeyValueLog("Response", response);
                    }
                    tvNoData.setVisibility(View.VISIBLE);
                } else {
                    tvNoData.setVisibility(View.GONE);
                    try {
                        // Fetch response
                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.transferInDetailNwJson, Constants.JSON_ARRAY_RESULT);

                        if (res.length > 0) {
                            TrInDetailLIst.clear();

                            // **Optimized HashMaps for Quick Lookup**
                            HashMap<String, String> itemCodeMap = RouteItemsTableAdapter.getAllItemCodes();
                            HashMap<String, String> itemNameMap = RouteItemsTableAdapter.getAllItemNames(languageManager.getLang());
                            HashMap<String, String> categoryMap = RouteItemsTableAdapter.getAllCategories();
                            HashMap<String, String> subCategoryMap = RouteItemsTableAdapter.getAllSubCategories();
                            HashMap<String, String> uomMap = ItemsUOMTableAdapter.getAllUOMNames();

                            List<VanTransferDataModel> tempList = new ArrayList<>();

                            for (String[] row : res) {
                                VanTransferDataModel model = new VanTransferDataModel();
                                model.setItemCode(row[2]);
                                model.setItemID(itemCodeMap.getOrDefault(row[2], ""));
                                model.setItemName(itemNameMap.getOrDefault(row[2], ""));
                                model.setCatId(categoryMap.getOrDefault(row[2], ""));
                                model.setSubCatId(subCategoryMap.getOrDefault(row[2], ""));
                                model.setHUOM(row[3]);
                                model.setHUOMName(uomMap.getOrDefault(row[3], ""));
                                model.setHQty(row[5].isEmpty() ? "0" : row[5]);
                                model.setAdjQty(model.getHQty());
                                model.setLUOM(row[4]);
                                model.setLUOMName(uomMap.getOrDefault(row[4], ""));
                                model.setLQty(row[6].isEmpty() ? "0" : row[6]);
                                model.setLAdjQty(model.getLQty());
                                model.setWeighingItem(row[8]);
                                model.setIndex(tempList.size());

                                tempList.add(model);
                            }

                            // **Batch Insert for Speed Optimization**
                            TransferInDetailTableAdapter.insertAllTransferInDetailData(tempList, TransferCode);
                            TrInDetailLIst.addAll(tempList);

                            // **Optimized Batch Processing**
                            List<TRINBatchArrayList> batchList = new ArrayList<>();
                            for (String[] row : res) {
                                if (!row[7].isEmpty()) {
                                    String batchJson = "{\"BatchDetail\":" + row[7] + "}";
                                    String[][] resNew = CustomVolleyRequest.returnResponse(batchJson, Constants.transferInDetailBatchNwJson, Constants.JSON_ARRAY_BATCH_DETAIL);

                                    for (String[] batchRow : resNew) {
                                        TRINBatchArrayList batch = new TRINBatchArrayList();
                                        batch.setDln_id(TransferCode);
                                        batch.setItemId(row[2]);
                                        batch.setBatchId(batchRow[0]);
                                        batch.setBatchNumber(batchRow[3]);
                                        batch.setBatch_Date(batchRow[4]);
                                        batch.setBatch_Uom(batchRow[5]);

                                        batch.setSysQty(batchRow[6].isEmpty() ? "0" : batchRow[6]);
                                        batch.setAdjQty(batchRow[7].isEmpty() ? "0" : batchRow[7]);
                                        batch.setLiQty(batchRow[8].isEmpty() || batchRow[8].equals("0") ? batchRow[6] : batchRow[8]);
                                        batch.setChecked("Y");
                                        batch.setDspSerialId(batchRow[9]);
                                        batchList.add(batch);
                                    }
                                }
                            }

                            if (!batchList.isEmpty()) {
                                TempTrIntBatchTableAdapter.insertAllBatchData((ArrayList<TRINBatchArrayList>) batchList);
                            }

                            getItemDetailData();

                            if (progressBar.isShowing() && !isFinishing()) {
                                progressBar.dismiss();
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("transfer in detail php : " + Constants.transferInDetailNwPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }
                    }
                }
                break;
            }

            case Constants.InsTransferInTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.InsTransferInTag);
                        logFile.generateKeyValueLog("Response", response);
                    }
                    showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                            getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.InsTransferInTag, null);
                } else {
                    try {
//                        if (progressBar.isShowing()) {
//                            progressBar.dismiss();
//                        }
                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.InsTransferInJson, Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {
                            if (res[0][1].contains("Success")) {
                                for (int i = 0; i < TrInDetailLIst.size(); i++) {
                                    if (TrInDetailLIst.get(i).getWeighingItem().equals("Y")){
                                        if (Double.parseDouble(TrInDetailLIst.get(i).getAdjQty()) > 0) {
                                            TransferInDetailTableAdapter.updateCHQTY(TransferCode, TrInDetailLIst.get(i).getItemCode(), TrInDetailLIst.get(i).getAdjQty());
                                        }
                                        if (Double.parseDouble(TrInDetailLIst.get(i).getLAdjQty()) > 0) {
                                            TransferInDetailTableAdapter.updateCLQTY(TransferCode, TrInDetailLIst.get(i).getItemCode(), TrInDetailLIst.get(i).getLAdjQty());
                                        }
                                    }
                                    else{
                                        if (Integer.parseInt(TrInDetailLIst.get(i).getAdjQty()) > 0) {
                                            TransferInDetailTableAdapter.updateCHQTY(TransferCode, TrInDetailLIst.get(i).getItemCode(), TrInDetailLIst.get(i).getAdjQty());
                                        }
                                        if (Integer.parseInt(TrInDetailLIst.get(i).getLAdjQty()) > 0) {
                                            TransferInDetailTableAdapter.updateCLQTY(TransferCode, TrInDetailLIst.get(i).getItemCode(), TrInDetailLIst.get(i).getLAdjQty());
                                        }
                                    }
                                }
                                if (logFile != null) {
                                    logFile.generateHeadLineLog(Constants.InsTransferInTag);
                                    logFile.generateKeyValueLog("Response", res[0][1]);
                                }
                            } else {
                                if (logFile != null) {
                                    logFile.generateHeadLineLog(Constants.InsTransferInTag);
                                    logFile.generateKeyValueLog("Response", res[0][2]);
                                }
                                showAlertDialog(res[0][1], res[0][2], getResources().getString(R.string.ok), "", "", null);
                            }

                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }
                            finish();
                        }
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("transfer in confirmation php : " + Constants.InsTransferInPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
                break;
            }
            case Constants.TransferInRejectTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar != null && progressBar.isShowing() && !isFinishing()){
                        progressBar.dismiss();
                    }
                    showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                            getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.TransferInRejectTag, null);
                } else {
                    try {
                        if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
                            progressBar.dismiss();
                        }
                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.TransferInRejectJson, Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {
                            if (res[0][1].contains("Success")) {
                                Toast.makeText(this, getResources().getString(R.string.Transfer_iN_has_been_rejected_successfully), Toast.LENGTH_SHORT).show();
                                finish();
                            } else {
                                showAlertDialog(res[0][1], res[0][2], getResources().getString(R.string.ok), "", "", null);
                            }
                        }
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("van to van status updation php : " + Constants.TransferInRejectPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
                break;
            }
            case TransferOutStatusFlagTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }

                } else {
                    try {
                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.TransferOutStatusFlagJson, Constants.JSON_ARRAY_RESULT);

                        if (res[0][0].equals(Status)) {
                            insertTransferInPhpCall();

//                            if (progressBar.isShowing() && !isFinishing()) {
//                                progressBar.dismiss();
//                            }
                            /*
                        insertTransferInPhpCall();*/
                        } else {
                            if (res[0][0].equals("SC")) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.This_transaction_is_canceled_by_the_Sender), getResources().getString(R.string.ok), "", "senderCancel", null);
                            } else if (res[0][0].equals("RR")) {

                            }
                            if (progressBar.isShowing() && !isFinishing()) {
                                progressBar.dismiss();
                            }
                        }
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("van to van transfer current status php : " + Constants.TransferOutStatusFlagPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
                break;

            }
            case vanToVanTransferCompletedDetailTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }

                } else {
                    try {
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.vanToVanTransferCompletedDetailJson, Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {
                            TrInDetailLIst.clear();
                            for (int i = 0; i < res.length; i++) {
                                VanTransferDataModel model = new VanTransferDataModel();
                                model.setItemCode(res[i][0]);
                                model.setItemID(RouteItemsTableAdapter.getSingleItemCode(res[i][0]));
                                if (languageManager.getLang().equals("en")) {
                                    model.setItemName(RouteItemsTableAdapter.getSingleItemName(res[i][0]));
                                } else {
                                    model.setItemName(RouteItemsTableAdapter.getSingleArabicItemName(res[i][0]));
                                }
                                model.setHUOM(res[i][1]);
                                model.setHUOMName(ItemsUOMTableAdapter.getSingleUomName(res[i][1]));
                                model.setHQty(res[i][2]);
                                model.setLUOM(res[i][3]);
                                model.setLUOMName(ItemsUOMTableAdapter.getSingleUomName(res[i][3]));
                                model.setLQty(res[i][4]);
                                if (res[i][6].equals(""))
                                model.setCsQty("0");
                                else
                                    model.setCsQty(res[i][6]);
                                if (res[i][8].equals(""))
                                    model.setPcQty("0");
                                else
                                model.setPcQty(res[i][8]);
                                if (res[i][9].equals(""))
                                    model.setAdjQty("0");
                                else
                                    model.setAdjQty(res[i][9]);
                                if (res[i][9].equals(""))
                                    model.setLAdjQty("0");
                                else
                                    model.setLAdjQty(res[i][10]);
                                model.setIndex(i);
                                //model.setTransferCode(headID);  "ItemID" ,0
                                //
                                TrInDetailLIst.add(model);
//                            pkey = TransferInDetailTableAdapter.insertAllTransferInDetailData(model);
                            }
                            transferInDetailAdapters.notifyDataSetChanged();
                            setCategorySpinner();
                        }
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("van to van transfer completed detail php : " + Constants.vanToVanTransferCompletedDetailPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
                break;
            }

        } } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

        }

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

        if (tag == Constants.transferInDetailNwTag) {
            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                progressBar.dismiss();
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.transferInDetailNwTag);
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.transferInDetailNwPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
        }
        else if (tag == Constants.InsTransferInTag) {
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.InsTransferInPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                progressBar.dismiss();
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.InsTransferInTag);
        }
        else if (tag == Constants.TransferInRejectTag) {
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.TransferInRejectPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                progressBar.dismiss();
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.TransferInRejectTag);
        }
        else if (tag == Constants.TransferOutStatusFlagTag) {
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.TransferOutStatusFlagPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                progressBar.dismiss();
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.TransferOutStatusFlagTag);
        }
        else if (tag == Constants.vanToVanTransferCompletedDetailTag) {
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.vanToVanTransferCompletedDetailPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                progressBar.dismiss();
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.vanToVanTransferCompletedDetailTag);
        }

    }

    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {

    }

    @Override
    public void PlusHPressed(int pos, int index, String value) {
        try{
        TrInDetailLIst.get(index).setAdjQty(value);
        transferInDetailAdapters.notifyItemChanged(pos);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

        }
    }

    @Override
    public void PlusLPressed(int pos, int index, String value) {
        try{
        TrInDetailLIst.get(index).setLAdjQty(value);
        transferInDetailAdapters.notifyItemChanged(pos);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

        }
    }


    @Override
    public void MinusHPressed(int pos, int index, String value) {
        try{
        TrInDetailLIst.get(index).setAdjQty(value);
        transferInDetailAdapters.notifyItemChanged(pos);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

        }
    }

    @Override
    public void MinusLPressed(int pos, int index, String value) {

        try{
        TrInDetailLIst.get(index).setLAdjQty(value);
        transferInDetailAdapters.notifyItemChanged(pos);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

        }
    }


    @Override
    public void SaveData(String Comment, String isPage, String date) {

    }

    @Override
    public void onBatchClick(int index) {
        try{
        if (RouteItemsTableAdapter.getSpec(TrInDetailLIst.get(index).getItemCode()).equals("Y")) {
            Intent intent = new Intent(this, TransferInBatchActivity.class);
            intent.putExtra("page", "addNew");

            intent.putExtra("ItemCode", TrInDetailLIst.get(index).getItemCode());
            intent.putExtra("ItemID", TrInDetailLIst.get(index).getItemCode());
            intent.putExtra("ItemName", TrInDetailLIst.get(index).getItemName());
            intent.putExtra("currHQty", TrInDetailLIst.get(index).getHQty());
            intent.putExtra("currLQty", TrInDetailLIst.get(index).getLQty());
            intent.putExtra("currHUom", TrInDetailLIst.get(index).getHUOM());
            intent.putExtra("currLUom", TrInDetailLIst.get(index).getLUOM());
            intent.putExtra("WeighingItem", TrInDetailLIst.get(index).getWeighingItem());
            intent.putExtra("confirmHqty","");
            intent.putExtra("confirmLQty","");
            intent.putExtra("confirmHUom", "");
            intent.putExtra("confirmLUom","");
            intent.putExtra("frompage", "");
            intent.putExtra("index", String.valueOf(index));
            intent.putExtra("transferID", TransferCode);
            intent.putExtra("transDate", "");
            intent.putExtra("transStatus", "");
            intent.putExtra("routeName", "");
            //  startActivity(intent);

            startActivityForResult(intent, 1);
        }
        if (RouteItemsTableAdapter.getSpec(TrInDetailLIst.get(index).getItemCode()).equals("S")) {
            Intent intent = new Intent(this, TransferInSerialActivity.class);
            intent.putExtra("page", "addNew");

            intent.putExtra("ItemCode", TrInDetailLIst.get(index).getItemCode());
            intent.putExtra("ItemID", TrInDetailLIst.get(index).getItemCode());
            intent.putExtra("ItemName", TrInDetailLIst.get(index).getItemName());
            intent.putExtra("currHQty", TrInDetailLIst.get(index).getHQty());
            intent.putExtra("currLQty", TrInDetailLIst.get(index).getLQty());
            intent.putExtra("currHUom", TrInDetailLIst.get(index).getHUOM());
            intent.putExtra("currLUom", TrInDetailLIst.get(index).getLUOM());
            intent.putExtra("confirmHqty", "");
            intent.putExtra("confirmLQty", "");
            intent.putExtra("confirmHUom","");
            intent.putExtra("confirmLUom","");
            intent.putExtra("frompage","");
            intent.putExtra("index", String.valueOf(index));
            intent.putExtra("transferID", TransferCode);
            intent.putExtra("transDate", "");
            intent.putExtra("transStatus", "");
            intent.putExtra("routeName", "");
            //  startActivity(intent);

            startActivityForResult(intent, 1);
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

        }
    }

    @Override
    public void updateTotalDecimal() {

    }


    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
          try{
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 1) {
            if (resultCode == RESULT_OK) {
                String Huom = data.getStringExtra("Huom");
                String HuomVal = data.getStringExtra("HuomVal");
                String Luom = data.getStringExtra("Luom");
                String LuomVal = data.getStringExtra("LuomVal");
                String AdjHuom = data.getStringExtra("AdjHuom");
                String AdjHuomVal = data.getStringExtra("AdjHuomVal");
                String AdjLuom = data.getStringExtra("AdjLuom");
                String AdjLuomVal = data.getStringExtra("AdjLuomVal");
                String Index = data.getStringExtra("Index");
                confirm(Huom,HuomVal,Luom,LuomVal,AdjHuom,AdjHuomVal,AdjLuom,AdjLuomVal,Integer.parseInt(Index),Integer.parseInt(Index));


//
//                Intent intent = new Intent();
//                intent.putExtra("Huom", HigherUOMnameId);
//                intent.putExtra("HuomVal", String.valueOf(higheruomqty));
//                intent.putExtra("Luom", LowerUOMnameId);
//                intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
//                intent.putExtra("AdjHuom", AdjHigherUOMnameId);
//                intent.putExtra("AdjHuomVal", String.valueOf(Adjhigheruomqty));
//                intent.putExtra("AdjLuom", AdjLowerUOMnameId);
//                intent.putExtra("AdjLuomVal", String.valueOf(Adjhloweruomqty));
//                intent.putExtra("Index", String.valueOf(Index));
//
//                Log.d("tempTable", tempTable);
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


    public void confirm(String tranHuom, String tranLHQty,String tranLuom, String tranLQty, String balHUOM, String balHQty,String balLUOM ,String balLQty, int pos, int index) {

        TrInDetailLIst.get(index).setAdjHUOM(balHUOM);
        TrInDetailLIst.get(index).setAdjQty(tranLHQty);
        TrInDetailLIst.get(index).setLAdjQty(tranLQty);
        TrInDetailLIst.get(index).setAdjHUOM(balHUOM);
        TrInDetailLIst.get(index).setCsQty(balHQty);
        TrInDetailLIst.get(index).setConfirmHUOM(tranHuom);
        TrInDetailLIst.get(index).setPcQty(balLQty);
        TrInDetailLIst.get(index).setConfirmLUOM(tranLuom);

        transferInDetailAdapters.notifyItemChanged(pos);
        setCategorySpinner();
    }

    @Override
    public void OpenPopup(int pos, int index) {
        try{
        if (Status.equals("IN")) {
            if (!RouteItemsTableAdapter.getSpec(TrInDetailLIst.get(index).getItemCode()).equals("Y")) {
//                TransferInItemFragment dialog = new TransferInItemFragment();
//                Bundle bundle = new Bundle();
//                bundle.putString("ItemCode", TrInDetailLIst.get(index).getItemID());
//                bundle.putString("ItemID", TrInDetailLIst.get(index).getItemCode());
//                bundle.putString("ItemName", TrInDetailLIst.get(index).getItemName());
//                bundle.putString("currHQty", TrInDetailLIst.get(index).getHQty());
//                bundle.putString("currLQty", TrInDetailLIst.get(index).getLQty());
//                bundle.putString("currHUom", TrInDetailLIst.get(index).getHUOM());
//                bundle.putString("currLUom", TrInDetailLIst.get(index).getLUOM());
//                bundle.putString("trnOutHQty", TrInDetailLIst.get(index).getAdjQty());
//                bundle.putString("trnOutLQty", TrInDetailLIst.get(index).getLAdjQty());
//                bundle.putString("trnOutHUom", TrInDetailLIst.get(index).getConfirmHUOM());
//                bundle.putString("trnOutLUom", TrInDetailLIst.get(index).getConfirmLUOM());
//                bundle.putString("balHQty", TrInDetailLIst.get(index).getCsQty());
//                bundle.putString("balLQty", TrInDetailLIst.get(index).getPcQty());
//                bundle.putString("balHUom", TrInDetailLIst.get(index).getAdjHUOM());
//                bundle.putString("balLUom", TrInDetailLIst.get(index).getAdjLUOM());
//                bundle.putString("WeighingItem", TrInDetailLIst.get(index).getWeighingItem());
//                bundle.putString("index", String.valueOf(index));
//                bundle.putString("pos", String.valueOf(pos));
//                dialog.setArguments(bundle);
//                dialog.show(getSupportFragmentManager(), "AddItemDetail");



                FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
                Fragment prev = getSupportFragmentManager().findFragmentByTag("loadIn");
                if (prev != null) {
                    ft.remove(prev);
                }
                ft.addToBackStack(null);
                VanToVanDetailFragmentNew dialogFragment = new VanToVanDetailFragmentNew();
                Bundle bundle = new Bundle();


                bundle.putString("itemId", TrInDetailLIst.get(index).getItemCode());
                bundle.putString("itemCode", TrInDetailLIst.get(index).getItemID());
                bundle.putString("itemName", TrInDetailLIst.get(index).getItemName());
                bundle.putString("curntUomH",  ItemsUOMTableAdapter.getUomIDFromName(TrInDetailLIst.get(index).getHUOMName()));
                bundle.putString("curntUomL", ItemsUOMTableAdapter.getUomIDFromName(TrInDetailLIst.get(index).getLUOMName()));
                bundle.putString("curntUomHQty", TrInDetailLIst.get(index).getHQty());
                bundle.putString("curntUomLQty", TrInDetailLIst.get(index).getLQty());
                double total = Double.parseDouble(TrInDetailLIst.get(index).getHQty()) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUpc( TrInDetailLIst.get(index).getItemCode(),ItemsUOMTableAdapter.getUomIDFromName(TrInDetailLIst.get(index).getHUOMName()))) +
                        Double.parseDouble(TrInDetailLIst.get(index).getLQty()) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUpc( TrInDetailLIst.get(index).getItemCode(),ItemsUOMTableAdapter.getUomIDFromName(TrInDetailLIst.get(index).getLUOMName())) );

                if (TrInDetailLIst.get(index).getWeighingItem().equals("Y"))
                    bundle.putString("currentTotal", String.valueOf( total));
                else
                    bundle.putString("currentTotal", String.valueOf((int)  total));
                bundle.putString("offloadUomH",ItemsUOMTableAdapter.getUomNameFromID( TrInDetailLIst.get(index).getConfirmHUOM()));
                bundle.putString("offloadUomL", ItemsUOMTableAdapter.getUomNameFromID( TrInDetailLIst.get(index).getConfirmLUOM()));
                bundle.putString("offloadHQty", TrInDetailLIst.get(index).getAdjQty());
                bundle.putString("offloadLQty", TrInDetailLIst.get(index).getAdjLQty());
                bundle.putString("ExpVanStkUomH", ItemsUOMTableAdapter.getUomNameFromID(TrInDetailLIst.get(index).getAdjHUOM()));
                bundle.putString("ExpVanStkUomL",  ItemsUOMTableAdapter.getUomNameFromID(TrInDetailLIst.get(index).getAdjLUOM()));
                bundle.putString("ExpVanStkHQty", TrInDetailLIst.get(index).getCsQty());
                bundle.putString("ExpVanStkLQty", TrInDetailLIst.get(index).getCsQty());
                bundle.putString("isWeighing", TrInDetailLIst.get(index).getWeighingItem());
                bundle.putString("index", String.valueOf(index));
                bundle.putString("pos", String.valueOf(pos));
//
                bundle.putString("weighing_item", TrInDetailLIst.get(index).getWeighingItem());

                dialogFragment.setArguments(bundle);
                dialogFragment.show(getSupportFragmentManager(), "loadIn");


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

    @Override
    public void confirms(String tranHUom, String tranLUom, String tranLHQty, String tranLQty, String balHUom, String balLUom, String balHQty, String balLQty, int pos, int index, String extra) {
        TrInDetailLIst.get(index).setAdjHUOM(balHUom);
        TrInDetailLIst.get(index).setAdjQty(tranLHQty);
        TrInDetailLIst.get(index).setLAdjQty(tranLQty);
        TrInDetailLIst.get(index).setAdjLUOM(balLUom);
        TrInDetailLIst.get(index).setCsQty(balHQty);
        TrInDetailLIst.get(index).setConfirmHUOM(tranHUom);
        TrInDetailLIst.get(index).setPcQty(balLQty);
        TrInDetailLIst.get(index).setConfirmLUOM(tranLUom);

        transferInDetailAdapters.notifyItemChanged(pos);
        setCategorySpinner();
    }

}
