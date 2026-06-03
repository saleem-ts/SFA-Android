package com.product.sfa.lmd.Inventory.lmdloadout.notprocessed;

import static com.product.sfa.utils.MyApplication.URLNEW;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Base64;
import android.view.Gravity;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.inventory.loadin.loadindetails.LoadInHomeIntentParcelable;
import com.product.sfa.inventory.loadout.batch.BatchArrayList;
import com.product.sfa.lmd.Inventory.lmdloadout.SelectReasonFragment;
import com.product.sfa.lmd.Inventory.lmdloadout.SignatureDialogFragmentNew;
import com.product.sfa.lmd.Inventory.lmdloadout.badreturn.LoadInDetailsDataModel;
import com.product.sfa.lmd.Inventory.lmdloadout.badreturn.LoadInHeaderDataModel;
import com.product.sfa.lmd.Inventory.lmdloadout.badreturn.badReturnNew.LOBadReturnNoBatchFragment;
import com.product.sfa.lmd.Inventory.lmdloadout.notdelivered.LoadInItemsArrayList;
import com.product.sfa.lmd.Inventory.loadin.LoadInDetailsLMDListener;
import com.product.sfa.lmd.Inventory.loadin.loadinDetail.DeliveryHeaderTableAdapter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customtoast.CustomToast;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.ItemDataModel;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.FilterDataModel;
import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutDetailsTableLMDAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutHeaderTableLMDAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadoutSerialTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.SubCategoryDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Locale;

public class NotProcessedDetailNewActivity extends AppCompact implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners,
        NotProcessedDetailNewAdapter.NotProcessedDetailListener,SelectNPReasonConfirmReasonFragment.LoadOutSelectReasonNPFragmentListener, LoadInDetailsLMDListener, LoadOutReasonNPListener, ReasonPopUp,LoadOutNPItemReasonFragment.LoadOutSelectReasonNPFragmentListener, SignatureDialogFragmentNew.SignatureCallBackListener{
    private ArrayList<LoadInItemsArrayList> item_list = new ArrayList<>();
    private RecyclerView rvItems;
    private Spinner categorySpinnerr, itemSpinner;
    SpinnerAdapter categoryAdapterr, itemAdapter;
    private ArrayList<SpinnerDataModel> categoryListt, itemList1;
    ImageView ivBack, ivSearch, ivClear, ivFilter, ivDot;
    Button btnAlphabet;
    RelativeLayout rl_title,rlBack,rlFilter;
    EditText etSearch;

    LinearLayout liCancel,liFilter;
    private LogFile logFile;
    TextView tvActivityTitle, tvId, tvName, tvPhone, tvDate, tvDivider, tvNoData,tvCusCode;
    View albView;
    public ProgressBar progressBar;
    private String dspID, customerName, customerId, Cus_Code, Dsp_ord_ID, date, orderId, dispatchRefNo, shortCusName, empID, status,time,ord_ID;
    String dsp_DeliveryType,driverID, loadOutType,reasonId;
    private NotProcessedDetailNewAdapter not_processed_adapter;
    private static String FilterFlag = "notProcessed";
    LanguageManager languageManager;
    Button btnConfirm,btnCarryFrwd;
    LOBadReturnNoBatchFragment dialogFragment;
    private Spinner categorySpinner, subCatSpinner;
    SpinnerAdapter categoryAdapter, subCatAdapter;
    private ArrayList<SpinnerDataModel> categoryList;
    private ArrayList<SpinnerDataModel> subCatList;
    String comment1,Cus_Arname;
    Bitmap SignImageBitmap;
    ArrayList<BatchArrayList> batchArray = new ArrayList<>();
    String filter = "N";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            FilterTableAdapter.init(this);
            LoadOutHeaderTableLMDAdapter.init(this);
            LoadOutDetailsTableLMDAdapter.init(this);
            CategoryTableAdapter.init(this);
            SubCategoryTableAdapter.init(this);
            LoadOutBatchTableAdapter.init(this);
            DeliveryHeaderTableAdapter.init(this);
            LoadoutSerialTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_not_processed_detail_new);
            cast();
            getIntentValues();
            initValuesToViews();
            initCustomerRecyclerView();
            listener();
            if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
            loadInNewDetailPhpCall();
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

//m        filteredData();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        FilterTableAdapter.clearAllFiltersForPage(FilterFlag);
    }

    private void cast() {
        try {
            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            ivSearch = findViewById(R.id.iv_search_not_processed_detail);
            ivFilter = findViewById(R.id.iv_filter_not_processed_detail);
            ivDot = findViewById(R.id.iv_greendot_not_processed_detail);
            etSearch = findViewById(R.id.tv_search_not_processed_detail);
            ivClear = findViewById(R.id.iv_clear_not_processed_detail);
            tvId = findViewById(R.id.tv_header_id);
            tvName = findViewById(R.id.tv_customer_name);
            //  tvPhone = findViewById(R.id.tv_customer_date);
            tvCusCode = findViewById(R.id.tv_customer_code_not_delivered);
            tvDivider = findViewById(R.id.tv_divider);
            tvDate = findViewById(R.id.tv_date_not_delivered);
            tvNoData = findViewById(R.id.tv_nodata_not_processed_detail);
            languageManager = new LanguageManager(this);
            categorySpinnerr = findViewById(R.id.sp_categories_not_processed_detail);
            btnConfirm = findViewById(R.id.btn_confirm_not_processed_detail);
            btnCarryFrwd = findViewById(R.id.btn_carryForward_not_processed_detail);
            categorySpinner = findViewById(R.id.sp_categories);
            subCatSpinner = findViewById(R.id.sp_sub_categories);
            liFilter = findViewById(R.id.ll_dropdown);
            rlFilter = findViewById(R.id.rl_filtering_section);
            liCancel = findViewById(R.id.ll_cancel);
            categoryListt = new ArrayList<>();
            itemList1 = new ArrayList<>();
            progressBar = new ProgressBar(this);
            if (logFile == null)
                logFile = new LogFile(this);
            new DismissKeyboard(this, findViewById(R.id.rl_not_processed_detail));
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), "OK", "", "","");
        }


    }
    private void loadInNewDetailPhpCall() {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                if (!(isFinishing()) && !progressBar.isShowing()) {
                    progressBar.setCancelable(false);
                    progressBar.show();
                }
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.LoadOutDetailNewPHP)
                        .setTag(Constants.LoadOutDetailNewTag)
                        .setKeys(Constants.LoadOutDetailNewRequestKeys)
                        .setValues(new String[]{dspID})
                        .setListener(this)
                        .setLogfile(true)
                        .start();
            }
            else {
                setCategorySpinner();
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok), "", Constants.LoadOutDetailNewTag, null);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void initValuesToViews() {

        tvActivityTitle.setText(getString(R.string.LOnot_processed));
    }

    // @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void getIntentValues() {
        try
        {

            //Intent intent = getIntent();
            //notProcessedParcelValues = intent.getParcelableExtra("data");
            dspID = getIntent().getStringExtra("dspID");;
            customerId = getIntent().getStringExtra("customerId");;
            Cus_Code = getIntent().getStringExtra("Cus_Code");;
            customerName = getIntent().getStringExtra("customerName");;
            date = getIntent().getStringExtra("date");;
            orderId = getIntent().getStringExtra("orderId");;
            dispatchRefNo = getIntent().getStringExtra("dispatchRefNo");;
            shortCusName = getIntent().getStringExtra("shortCusName");;
            Dsp_ord_ID = getIntent().getStringExtra("Dsp_ord_ID");;
            empID = getIntent().getStringExtra("empID");;
            status = getIntent().getStringExtra("dspID");;
            dsp_DeliveryType = getIntent().getStringExtra("dsp_DeliveryType");;
            driverID = getIntent().getStringExtra("dspID");;
            loadOutType = getIntent().getStringExtra("loadOutType");;
            ord_ID = getIntent().getStringExtra("orderId");;
            time = getIntent().getStringExtra("date");;
            Cus_Arname = getIntent().getStringExtra("Arcusname");;

//        if (loadOutType.equals("V")) {
//            driverID = getIntent().getStringExtra("driverID");
//        } else {
//            driverID = "0";
//        }
            // DeliveyType = notProcessedParcelValues.getDeliveyType();
            DateTimeModel dateModel = new DateTimeModel();
            dateModel.setValue(date);
            dateModel.setFromFormat(DateTimeModel.DD_MMM_yy_HH_MM);
            dateModel.setToFormat(DateTimeModel.DDMMMYYYY);
            DateTimeModel timeModel = new DateTimeModel();
            timeModel.setValue(date);
            timeModel.setFromFormat(DateTimeModel.DD_MMM_yy_HH_MM);
            timeModel.setToFormat(DateTimeModel.HH_MM2);
            //tvDate.setText(DateTimeUtils.parseTwoDateFormats(dateModel) + " - " + DateTimeUtils.parseTwoDateFormats(timeModel) );
            if(languageManager.getLang().equals("en"))
                tvName.setText(String.format(Locale.US, "%s", customerName));
            else
                tvName.setText(String.format(Locale.US, "%s", Cus_Arname));
            tvCusCode.setText(Cus_Code);

            //  btnAlphabet.setText(String.valueOf(customerName.charAt(0)).toUpperCase());
            // btnAlphabet.setBackgroundTintList(ColorStateList.valueOf(ColorUtil.getColorFromHEXCOLORS(0)));
            tvId.setText(dispatchRefNo);
            //  tvPhone.setText(DeliveyType);
            tvDate.setText(date);
        }
        catch (Exception e){
            showAlertDialog(getString(R.string.alert), String.valueOf(e), getString(R.string.ok), "", "","");
        }
    }



    private void initCustomerRecyclerView() {
        try{
            rvItems = findViewById(R.id.rv_items_not_processed_detail);
            setCustomerLayoutManager();
            not_processed_adapter = new NotProcessedDetailNewAdapter(this, item_list);
            rvItems.setAdapter(not_processed_adapter);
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

    private void clearData() {
        item_list.clear();
        not_processed_adapter.notifyDataSetChanged();
    }

    private void listener() {
        try{

            rlBack.setOnClickListener(view -> {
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
                    not_processed_adapter.updateList(filter(editable.toString().toLowerCase()));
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
            btnConfirm.setOnClickListener(view -> {
                try {
                    if (loadOutType.equals("Y")) {
                        if (isReasonAdded()) {
                            showAlertDialog("", getString(R.string.Do_you_want_to_update_this_as_not_processed), getString(R.string.yes), getString(R.string.no), "Confirm", null);
                        } else {
                            FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
                            Fragment prev = getSupportFragmentManager().findFragmentByTag("loadOut");
                            if (prev != null) {
                                ft.remove(prev);
                            }
                            ft.addToBackStack(null);
                            SelectNPReasonConfirmReasonFragment reasonDialogFragment = new SelectNPReasonConfirmReasonFragment();
                            Bundle bundle = new Bundle();
//                        bundle.putString("pos", String.valueOf(pos));
//                        bundle.putString("reasonIdNew", item_list.get(pos).getUserReasonNew());
                            reasonDialogFragment.setArguments(bundle);
                            reasonDialogFragment.show(getSupportFragmentManager(), "showImage");


                            //   showAlertDialog("", getString(R.string.select_reason_for_not_processed), getString(R.string.ok), "", "", null);
                        }

                    } else {
                        showAlertDialog("", getString(R.string.This_Delivery_is_already_transferred_to_Helper), getString(R.string.ok), "", "", null);
                    }
                }
                catch (Exception e){
                    showAlertDialog(getString(R.string.alert), String.valueOf(e), getString(R.string.ok), "", "","");
                }

            });

            btnCarryFrwd.setOnClickListener(view -> {
                try {
                    if (loadOutType.equals("Y")) {
                        LoadOutNPCarryForwardFragment reasonDialogFragment = new LoadOutNPCarryForwardFragment();
                        Bundle bundle = new Bundle();
                        bundle.putString("dspID", dspID);
                        bundle.putString("empId", empID);
                        bundle.putString("dispatchRefNo", dispatchRefNo);
                        bundle.putString("pos", String.valueOf(1));
                        reasonDialogFragment.setArguments(bundle);
                        reasonDialogFragment.show(getSupportFragmentManager(), "showImage");
                    } else {
                        showAlertDialog("", getString(R.string.This_Delivery_is_already_transferred_to_Helper), getString(R.string.ok), "", "", null);
                    }
                }
                catch (Exception e){
                    showAlertDialog( getString(R.string.alert), String.valueOf(e), getString(R.string.ok), "", "","");
                }
            });
            ivFilter.setOnClickListener(v -> {

                if(filter.equals("N")) {
                    filter = "Y";
                    liFilter.setVisibility(View.VISIBLE);
                    rlFilter.setVisibility(View.VISIBLE);
                }else {
                    filter = "N";
                    liFilter.setVisibility(View.GONE);
                    rlFilter.setVisibility(View.GONE);

                }

            });
            liCancel.setOnClickListener(view -> {
                spinnerFilter("0", "0");
                categoryList.clear();
                setCategorySpinner();
                filter = "N";
                rlFilter.setVisibility(View.GONE);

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
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }
    public Boolean isReasonAdded() {
        int flag=0;
        for(int i=0;i<item_list.size();i++){
            if(item_list.get(i).getUserReasonNew().equals("")){
                flag = 0;
                break;
            }
            else {
                flag = 1;
            }
        }
        if(flag == 1) {
            return true;
        }
        else {
            return false;
        }
    }
    private void setCategorySpinner() {
        categoryList = new ArrayList<>();
        ArrayList<CategoryDataModel> cateList = CategoryTableAdapter.getAllCategoryItems();
        SpinnerDataModel dataModel = new SpinnerDataModel();
        dataModel.setId("0");
        dataModel.setName(getResources().getString(R.string.categoryy));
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

        categoryAdapter = new SpinnerAdapter(NotProcessedDetailNewActivity.this, categoryList);
        categorySpinner.setAdapter(categoryAdapter);

    }

    private void setsubCatSpinner() {
        subCatList = new ArrayList<>();
        ArrayList<SubCategoryDataModel> subCateList = SubCategoryTableAdapter.getAllSubCatWithCatID(categoryList.get(categorySpinner.getSelectedItemPosition()).getId());
        SpinnerDataModel dataModel = new SpinnerDataModel();
        dataModel.setId("0");
        dataModel.setName(getResources().getString(R.string.Subcategoryy));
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

        subCatAdapter = new SpinnerAdapter(NotProcessedDetailNewActivity.this, subCatList);
        subCatSpinner.setAdapter(subCatAdapter);
    }
//    private void spinnerFilter(String catId, String subCatId) {
//        ArrayList<LoadInItemsArrayList> list = new ArrayList<>();
//        for (int i = 0; i < item_list.size(); i++) {
//            LoadInItemsArrayList model = item_list.get(i);
//            if (catId.equals("0") && (subCatId.equals("") || subCatId.equals("0"))) {
//                list.add(model);
//            }else if(!(catId.equals("0")) && (subCatId.equals("") || subCatId.equals("0"))){
//                if (catId.equals(model.getCatId())) {
//                    list.add(model);
//                }
//            } else if (!(catId.equals("") && (subCatId.equals("") || subCatId.equals("0")))) {
//                if (catId.equals(model.getCatId()) && subCatId.equals(model.getSubCatId())) {
//                    list.add(model);
//                }
//            }
//        }
//        not_processed_adapter.updateList(list);
//        if (progressBar.isShowing()) {
//            progressBar.dismiss();
//        }
//        if (list.size() == 0) {
//            tvNoData.setVisibility(View.VISIBLE);
//        } else {
//            tvNoData.setVisibility(View.GONE);
//        }
//    }

    private void spinnerFilter(String catId, String subCatId) {
        ArrayList<LoadInItemsArrayList> list = new ArrayList<>();
        for (int i = 0; i < item_list.size(); i++) {
            LoadInItemsArrayList model = item_list.get(i);
            if (catId.equals("0") && (subCatId.equals("") || subCatId.equals("0"))) {
                list.add(model);
            }
            else if(!(catId.equals("0")) && (subCatId.equals("") || subCatId.equals("0"))){
                if (catId.equals(model.getPrd_cat_id())) {
                    list.add(model);
                }
            } else if (!(catId.equals("") && (subCatId.equals("") || subCatId.equals("0")))) {
                if (catId.equals(model.getPrd_cat_id()) && subCatId.equals(model.getPrd_sub_ID())) {
                    list.add(model);
                }
            }
        }
        not_processed_adapter.updateList(list);

        if(Integer.parseInt(catId) > 0) {
            ivDot.setVisibility(View.VISIBLE);
            liCancel.setVisibility(View.VISIBLE);
        }
        else {
            ivDot.setVisibility(View.GONE);
            liCancel.setVisibility(View.GONE);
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

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1) {
            if(resultCode == RESULT_OK) {

                String Huom,HuomVal,Luom,LuomVal,AdjHuom,AdjHuomVal,AdjLuom,AdjLuomVal;
                String Index;
                Huom = data.getStringExtra("Huom");
                HuomVal = data.getStringExtra("HuomVal");
                Luom = data.getStringExtra("Luom");
                LuomVal = data.getStringExtra("LuomVal");
                AdjHuom = data.getStringExtra("AdjHuom");
                AdjHuomVal = data.getStringExtra("AdjHuomVal");
                AdjLuom = data.getStringExtra("AdjLuom");
                AdjLuomVal = data.getStringExtra("AdjLuomVal");
                Index = data.getStringExtra("Index");
                reasonId = data.getStringExtra("reasonId");
                confirmDataNew(AdjHuom, AdjLuom, AdjHuomVal, AdjLuomVal, Huom, Luom, HuomVal, LuomVal, Integer.parseInt(Index), Integer.parseInt(Index),reasonId);

                //   confirmData(adjh, String adjLUom, String adjHQty, String adjLQty, String LoadInHUom, String LoadInLUom, String LoadInHQty, String LoadInLQty, int pos, int index) {
                //  confirmData(Huom,Luom,HuomVal,LuomVal,AdjHuom,AdjLuom,AdjHuomVal,AdjLuomVal,Integer.parseInt(Index),Integer.parseInt(Index));
            }
        }
    }
    private void confirmDataNew(String adjHUom, String adjLUom, String adjHQty, String adjLQty, String LoadInHUom, String LoadInLUom, String LoadInHQty, String LoadInLQty, int pos, int index,String reasonId) {

        try {
            item_list.get(index).setDsd_AdjustedCaseUom(adjHUom);
            item_list.get(index).setDsd_AdjustedPieceUom(adjLUom);
            item_list.get(index).setCsadj_qty(adjHQty);
            item_list.get(index).setPcadj_qty(adjLQty);
            item_list.get(index).setDsd_FinalCaseUom(LoadInHUom);
            item_list.get(index).setDsd_FinalPieceUom(LoadInLUom);
            item_list.get(index).setCsfin_qty(LoadInHQty);
            item_list.get(index).setPcfin_qty(LoadInLQty);
            item_list.get(index).setReasonId(reasonId);
            not_processed_adapter.notifyItemChanged(pos);
            if (Double.parseDouble(adjHQty) > 0 || Double.parseDouble(adjLQty) > 0) {
                btnCarryFrwd.setEnabled(false);
                btnCarryFrwd.setAlpha(0.5f);
            } else {
                btnCarryFrwd.setEnabled(true);
                btnCarryFrwd.setAlpha(1.0f);
            }
            //finalQtyChcking();
        }
        catch (Exception e){
            showAlertDialog(getString(R.string.alert), String.valueOf(e), getString(R.string.ok), "", "","");
        }
    }
    private void confirmData(String adjHUom, String adjLUom, String adjHQty, String adjLQty, String LoadInHUom, String LoadInLUom, String LoadInHQty, String LoadInLQty, int pos, int index,String reasonId) {

        try {
//            item_list.get(index).setDsd_AdjustedCaseUom(adjHUom);
//            item_list.get(index).setDsd_AdjustedPieceUom(adjLUom);
//            item_list.get(index).setCsadj_qty(adjHQty);
//            item_list.get(index).setPcadj_qty(adjLQty);
//            item_list.get(index).setDsd_FinalCaseUom(LoadInHUom);
//            item_list.get(index).setDsd_FinalPieceUom(LoadInLUom);
//            item_list.get(index).setCsfin_qty(LoadInHQty);
//            item_list.get(index).setPcfin_qty(LoadInLQty);

            item_list.get(index).setDsd_AdjustedCaseUom(LoadInHUom);
            item_list.get(index).setDsd_AdjustedPieceUom(LoadInLUom);
            item_list.get(index).setCsadj_qty(LoadInHQty);
            item_list.get(index).setPcadj_qty(LoadInLQty);
            item_list.get(index).setDsd_FinalCaseUom(adjHUom);
            item_list.get(index).setDsd_FinalPieceUom(adjLUom);
            item_list.get(index).setCsfin_qty(adjHQty);
            item_list.get(index).setPcfin_qty(adjLQty);
            item_list.get(index).setReasonId(reasonId);
            not_processed_adapter.notifyItemChanged(pos);
            if (Double.parseDouble(LoadInHQty) > 0 || Double.parseDouble(LoadInLQty) > 0) {
                btnCarryFrwd.setEnabled(false);
                btnCarryFrwd.setAlpha(0.5f);
            } else {
                btnCarryFrwd.setEnabled(true);
                btnCarryFrwd.setAlpha(1.0f);
            }
            //finalQtyChcking();
        }
        catch (Exception e){
            showAlertDialog(getString(R.string.alert), String.valueOf(e), getString(R.string.ok), "", "","");
        }
    }

    private boolean finalQtyChcking() {
        for (int i = 0; i < item_list.size(); i++) {
            if (Double.parseDouble(item_list.get(i).getCsfin_qty()) > 0 ||
                    Double.parseDouble(item_list.get(i).getPcfin_qty()) > 0) {
                btnConfirm.setEnabled(true);
                btnConfirm.setAlpha(1f);
                return true;
            }
        }
        btnConfirm.setEnabled(false);
        btnConfirm.setAlpha(0.5f);
        return false;
    }


    //m    private void notProcessedDetailPhpCall(String query) {
//        new CustomVolleyRequest.Builder()
//                .with(this)
//                .setUrl(URL + Constants.LoNotProcessedDetailPHP)
//                .setTag(Constants.LoNotProcessedDetailTag)
//                .setKeys(Constants.LoNotProcessedDetailRequestKeys)
//                .setValues(new String[]{dspID,query, getString(R.string.datakey)})
//                .setListener(this)
//                .setLogfile(true)
//                .start();
//m    }
    private void notProcessedDetailPhpCall() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            if (!(isFinishing()) && !progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(MyApplication.URLNEW + Constants.LoadOutDetailNewPHP)
                    .setTag(Constants.LoadOutDetailNewTag)
                    .setKeys(Constants.LoadOutDetailNewRequestKeys)
                    .setValues(new String[]{dspID, LoginSharedPref.getUsrId()})
                    .setListener(this)
                    .setLogfile(true)
                    .start();

        }else {
            setCategorySpinner();
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", Constants.UserListTag, null);
        }
    }



    private void insNotProcesedDetailPhpCall() {

    }

    private String getBatchInfoJson() {
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();

        ArrayList<BatchArrayList> list = LoadOutBatchTableAdapter.getAllBatchDataForUpload(dspID);
        ArrayList<BatchArrayList> dataSerial = LoadoutSerialTableAdapter.getAllSerialDataForLoadin(dspID);
        list.addAll(dataSerial);
//        ArrayList<BatchArrayList> list = new ArrayList<>();
//        for (int i = 0; i < batchArray.size(); i++) {
//            BatchArrayList model = batchArray.get(i);
//            if (!model.getItemId().equals("")) {
//                list.add(model);
//            }
//        }
        // prdID, lbs_Number, lbs_ExpiryDate, lbs_OrderedQty, lbs_BaseUOM, lbs_AdjustedQty, lbs_LoadInQty]



        for (int i = 0; i < list.size(); i++) {
            obj = new JSONObject();
            try {
                DateTimeModel model2 = new DateTimeModel();
                model2.setValue(list.get(i).getBatch_Date());
                model2.setFromFormat(DateTimeModel.DD_MM_YYYY);
                model2.setToFormat(DateTimeModel.YYYYMMDD);
                String date = DateTimeUtils.parseTwoDateFormats(model2);
                if (!list.get(i).getItemId().equals("")) {
                    obj.put("prdID", list.get(i).getItemId());
                    obj.put("lbs_Number", list.get(i).getBatch_Code());
                    obj.put("lbs_ExpiryDate", date);
                    obj.put("lbs_OrderedQty", list.get(i).getSysQty());
                    obj.put("lbs_BaseUOM", "2");
                    obj.put("lbs_AdjustedQty", list.get(i).getAdjQty());
                    obj.put("lbs_LoadInQty", list.get(i).getLiQty());
                    // obj.put("LineNumber", list.get(i).getLineNumber());

                }

            } catch (JSONException e) {
                e.printStackTrace();
            }

            Loggable.d("LoadInJson2: ", String.valueOf(jsonArray));
            jsonArray.put(obj);
        }

        return String.valueOf(jsonArray);

    }

    private String getNotProcessedItemsJson() {

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < item_list.size(); i++) {
            obj = new JSONObject();
            try {
                String reasonIdInsert = "";
                if(Double.parseDouble(item_list.get(i).getCsadj_qty())> 0){
                    reasonIdInsert = item_list.get(i).getReasonId();
                }
                else {
                    reasonIdInsert = "0";
                }
//                lod_prd_ID, lod_HigherUOM, lod_LowerUOM, lod_HigherQty, lod_LowerQty,
//                        lod_FinalHigherQty, lod_FinalLowerQty, lod_AdjHigherQty,lod_AdjLowerQty,
//                        lod_AdjHigherQty,lod_AdjLowerQty,
//                        lod_FinalHigherUOM,lod_FinalLowerUOM,
//                        lod_AdjHigherUOM,lod_AdjLowerUOM,lod_ExcessTotalQty,lod_rsn_ID,lod_LoadOutReason


                obj.put("lod_prd_ID", item_list.get(i).getItemId());
                obj.put("lod_HigherUOM", item_list.get(i).getDsd_CaseUom());
                obj.put("lod_LowerUOM", item_list.get(i).getDsd_PieceUom() );
                obj.put("lod_HigherQty", item_list.get(i).getDsd_CaseQty());
                obj.put("lod_LowerQty", item_list.get(i).getDsd_PieceQty());
                obj.put("lod_FinalHigherQty", item_list.get(i).getCsfin_qty());
                obj.put("lod_FinalLowerQty", item_list.get(i).getPcfin_qty());
                obj.put("lod_AdjHigherQty", item_list.get(i).getCsadj_qty());
                obj.put("lod_AdjLowerQty", item_list.get(i).getPcadj_qty());
                obj.put("lod_FinalHigherUOM", item_list.get(i).getDsd_FinalCaseUom());
                obj.put("lod_FinalLowerUOM", item_list.get(i).getDsd_FinalPieceUom());
                obj.put("lod_AdjHigherUOM", item_list.get(i).getDsd_AdjustedCaseUom());
                obj.put("lod_AdjLowerUOM", item_list.get(i).getDsd_AdjustedPieceUom());
                obj.put("lod_ExcessTotalQty","0");
                obj.put("lod_rsn_ID", reasonIdInsert);
                obj.put("lod_LoadOutReason", item_list.get(i).getUserReasonNew());

            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        Loggable.d("LoadInJson: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        //  if (String.valueOf(tag).equals(Constants.LoNotProcessedDetailTag)) {
//            CheckNetworkStatus status = new CheckNetworkStatus(this);
//            if (status.isConnected() != null) {
//                progressBar.show();
//m            filteredData();
//            } else {
//                showAlertDialog("Alert", "No internet connection",
//                        "Try again", "Discard", Constants.LoNotProcessedDetailTag, null);
//            }
        //    }
        if (String.valueOf(tag).equals("Nodata")) {
            finish();
        }
        if (String.valueOf(tag).equals("Confirm")) {
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                if (LoginSharedPref.getEnableLoadoutSign().equals("N")) {
                    SignatureDialogFragmentNew confirmDialog = new SignatureDialogFragmentNew();
                    confirmDialog.show(getSupportFragmentManager(), "NP");
                } else {
                    progressBar.setCancelable(false);
                    progressBar.show();
                    getSignatureData("", null);
                }
            } else {

                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "Constants.InsLoNotDeliveredTag", null);

            }
        }
//        if (String.valueOf(tag).equals("Confirm")) {
//            SignatureDialogFragment confirmDialog = new SignatureDialogFragment();
//            confirmDialog.show(getSupportFragmentManager(), "NP");
//        }
    }



    private void handleResponseLoadInDetail(String response) {
        try {
            String[][] res = CustomVolleyRequest.returnResponse(response, Constants.LoadOutDetailNewJson, Constants.JSON_ARRAY_RESULT);
            if (res.length > 0) {
                //    try
                {
                    clearData();
                    // int pkeyMapheader = CusMapHeaderTableAdapter.insertCusMapHeaderFromLoadin(customerId);
                    int i = 0;
                    for (String[] re : res) {
                        LoadInItemsArrayList model = new LoadInItemsArrayList();
                        LoadInItemsArrayList model1 = new LoadInItemsArrayList();
                        model.setItemId(re[1]);
                        if (languageManager.getLang().equals("en")) {
                            model.setItem_name(re[2]);
                            model.setItemDesc(re[5]);
                        } else {
                            model.setItem_name(re[11]);
                            model.setItemDesc(re[15]);
                        }
                        model.setItemCode(re[3]);
                        model.setSpec(re[4]);
                        model.setDsd_CaseUom((re[18].length() == 0) ? "0" : re[26]);
                        model.setDsd_PieceUom((re[19].length() == 0) ? "0" : re[27]);
                        model.setDsd_CaseQty((re[20].length() == 0) ? "0" : re[28]);
                        model.setDsd_PieceQty((re[21].length() == 0) ? "0" : re[29]);
                        model.setDsd_AdjustedCaseUom((re[22].length() == 0) ? "0" : re[22]);
                        model.setDsd_AdjustedPieceUom((re[23].length() == 0) ? "0" : re[23]);
                        model.setCsadj_qty((re[24].length() == 0) ? "0" : "0");
                        model.setPcadj_qty((re[25].length() == 0) ? "0" : "0");
                        model.setDsd_FinalCaseUom((re[26].length() == 0) ? "0" : re[26]);
                        model.setDsd_FinalPieceUom((re[27].length() == 0) ? "0" : re[27]);
                        model.setCsfin_qty((re[28].length() == 0) ? "0" : re[28]);
                        model.setPcfin_qty((re[29].length() == 0) ? "0" : re[29]);
                        model.setDsd_TransType((re[30].length() == 0) ? "0" : re[30]);
                        model.setStatus(status);
                        model.setDspId(dspID);
                        model.setWeighingItem(re[39]);

//                        model.setWeighingItem((re[22].length() == 0) ? "N" : re[22]);
//                        model.setLineNumber((re[23].length() == 0) ? "N" : re[23]);

                        model.setPrd_Desc((re[5].length() == 0) ? "N" : re[5]);
                        model.setPrd_LongDesc((re[6].length() == 0) ? "N" : re[6]);
                        model.setPrd_cat_id((re[8].length() == 0) ? "N" : re[8]);
                        model.setPrd_sub_ID((re[9].length() == 0) ? "N" : re[9]);
                        model.setPrd_brd_ID((re[10].length() == 0) ? "N" : re[10]);


                        model.setPrd_EnableOrderHold((re[12].length() == 0) ? "N" : re[12]);
                        model.setPrd_EnableReturnHold((re[13].length() == 0) ? "N" : re[13]);
                        model.setPrd_EnableDeliveryHold((re[14].length() == 0) ? "N" : re[14]);
                        model.setPrd_NameArabic((re[11].length() == 0) ? "N" : re[11]);
                        model.setPrd_DescArabic((re[15].length() == 0) ? "N" : re[15]);


                        model.setPrd_Image((re[16].length() == 0) ? "N" : re[16]);
                        model.setPrd_SortOrder((re[36].length() == 0) ? "N" : re[36]);
//                        model.setBrd_Code((re[37].length() == 0) ? "N" : re[37]);
//                        model.setBrd_Name((re[38].length() == 0) ? "N" : re[38]);
                        model.setPrd_BaseUOM((re[17].length() == 0) ? "N" : re[17]);

                        model.setVat_percentage((re[31].length() == 0) ? "N" : re[31]);
                        model.setIndex(String.valueOf(i));
                        model.setUserReasonNew("");
                        model.setReasonId("");
                        //     int pkeyMapDetail = CusMapDetailTableAdapter.insertCusMapDetailFromLoadin(re[0], re[40]);
                        i++;
                        item_list.add(model);
                    }


                    not_processed_adapter.notifyDataSetChanged();
//        loadInItemsAdapter.updateList(item_list);
//        SpinnerDataModel dataModel = new SpinnerDataModel();
//        dataModel.setId("0");
//        dataModel.setName(getResources().getString(R.string.all_location));
//        spinnerUomList.add(dataModel);
//        for (int i = 0; i < location_list.size(); i++) {
//            SpinnerDataModel data = new SpinnerDataModel();
//            data.setId(location_list.get(i).getLocationId());
//            data.setName(location_list.get(i).getLocationName());
//            spinnerUomList.add(data);
//        }
//
//        spinnerUomAdapter = new SpinnerAdapter(LoadInDetailsActivity.this, spinnerUomList);
//        spLocations.setAdapter(spinnerUomAdapter);
                    ///


                    if (item_list.size() == 0) {
                        tvNoData.setVisibility(View.VISIBLE);
                    } else {
                        tvNoData.setVisibility(View.GONE);
                    }


                    String itmid = "";
                    ArrayList<ItemDataModel> itemmodel = new ArrayList<>();
                    for (int j = 0; j < item_list.size(); j++) {
                        ItemDataModel listitem = new ItemDataModel();
                        listitem.setPrd_ID(item_list.get(j).getItemId());
                        listitem.setPrd_Name(item_list.get(j).getItem_name());
                        listitem.setPrd_code(item_list.get(j).getItemCode());
                        listitem.setPrd_Desc(item_list.get(j).getItemDesc());
                        listitem.setPrd_long_Desc(item_list.get(j).getPrd_LongDesc());
                        listitem.setPrd_cat_id(item_list.get(j).getPrd_cat_id());
                        listitem.setPrd_sct_id(item_list.get(j).getPrd_sub_ID());
                        listitem.setPrd_brd_id(item_list.get(j).getPrd_brd_ID());
                        listitem.setEnableOrderHold(item_list.get(j).getPrd_EnableOrderHold());
                        listitem.setEnableReturnHold(item_list.get(j).getPrd_EnableReturnHold());
                        listitem.setEnableDeliveryHold(item_list.get(j).getPrd_EnableDeliveryHold());
                        listitem.setPrdNameArabic(item_list.get(j).getPrd_NameArabic());
                        listitem.setItm_DescArabic(item_list.get(j).getPrd_DescArabic());
                        listitem.setItmImage(item_list.get(j).getPrd_Image());
                        listitem.setBaseUom(item_list.get(j).getPrd_BaseUOM());
                        int sortOrderInteger = (int) (Double.parseDouble(item_list.get(j).getVat_percentage()));
                        listitem.setSortOrder(sortOrderInteger);
                        listitem.setVat_percentage(item_list.get(j).getVat_percentage());
                        //listitem.setbrdcode(item_list.get(j).setBrd_Code());
                        //listitem.setbrdname(item_list.get(j).setBrd_Name());
                        //listitem.setEnableDeliveryHold(item_list.get(j).setPrd_BaseUOM());
                        if (itmid.length() > 0) {
                            itmid = itmid + "," + item_list.get(j).getItemId();
                        } else {
                            itmid = item_list.get(j).getItemId();
                        }
                        itemmodel.add(listitem);

                    }
                    if (progressBar != null && progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    for (String[] re : res) {
                        String batchJson = "{\"BatchSerial\":" + re[34] + "}";
                        if (re[4].equals("S") || re[4].equals("Y")) {

                            String[][] resNew = CustomVolleyRequest.returnResponse(batchJson, Constants.SelLoadOutBatchJson,
                                    Constants.JSON_ARRAY_BATCH);
                            batchArray.clear();
                            for (int j = 0; j < resNew.length; j++) {
                                BatchArrayList model1 = new BatchArrayList();
                                if(resNew[j][7].equals("0") && re[4].equals("S")) {
                                    model1.setDspSerialId(resNew[j][0]);
                                    model1.setDspDetailId(resNew[j][1]);
                                    model1.setItemId(resNew[j][9]);
                                    model1.setBatch_Code(resNew[j][3]);
                                    model1.setBatch_Date(resNew[j][4]);
                                    model1.setBatch_Uom(resNew[j][5]);
                                    model1.setSysQty(resNew[j][6]);
                                    model1.setAdjQty(resNew[j][7]);
                                    model1.setLiQty(resNew[j][8]);
                                    model1.setTransType(re[30]);
                                    model1.setDspId(dspID);
                                    batchArray.add(model1);
                                }
                                if(re[4].equals("Y")){
                                    model1.setDspSerialId(resNew[j][0]);
                                    model1.setDspDetailId(resNew[j][1]);
                                    model1.setItemId(resNew[j][9]);
                                    model1.setBatch_Code(resNew[j][3]);
                                    model1.setBatch_Date(resNew[j][4]);
                                    model1.setBatch_Uom(resNew[j][5]);
                                    model1.setSysQty(resNew[j][8]);
                                    model1.setAdjQty("0");
                                    model1.setLiQty(resNew[j][8]);
                                    model1.setTransType(re[30]);
                                    model1.setDspId(dspID);
                                    batchArray.add(model1);
                                }

                            }
                            if (re[4].equals("Y")) {
                                LoadOutBatchTableAdapter.insertAllBatchData(batchArray, "NP",re[1],dspID,re[30]);
                            } else if (re[4].equals("S")) {
                                LoadoutSerialTableAdapter.insertAllSerialData(batchArray, "NP",re[1],dspID,re[30]);
                            }
                        }
                    }

//        try {
//            JSONObject jsonObject = new JSONObject(response);
//            JSONArray resultArray = jsonObject.getJSONArray("result");
//            LoadInDetailTempTableAdapter.insertData(String.valueOf(resultArray));
//        } catch (JSONException e) {
//            e.printStackTrace();
//        }

                }
//                catch (Exception ex) {
//                    showAlertDialog("Error occurred", ex.toString(), getString(R.string.ok), "", "", null);
//
//                }


            } else {

                if (logFile != null) {
                    logFile.generateHeadLineLog(Constants.LoadOutDetailNewTag);
                    logFile.generateKeyValueLog("Response", response);

                }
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
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try{
            switch (String.valueOf(tag)) {
                case Constants.LoadOutDetailNewTag: {

                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar != null && progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.LoadOutDetailNewTag);
                            logFile.generateKeyValueLog("Response", response);

                        }
                        //    dummyData();
                        tvNoData.setVisibility(View.VISIBLE);
                        clearData();
                        not_processed_adapter.notifyDataSetChanged();
                        setCategorySpinner();
                    } else {
                        setCategorySpinner();
                        tvNoData.setVisibility(View.GONE);
//                    if (progressBar != null && progressBar.isShowing()) {
//                        progressBar.dismiss();
//                    }
                        handleResponseLoadInDetail(response);


                    }
                }
                break;

                case Constants.InsLoNotProcessedTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.InsLoNotProcessedPHP);
                            logFile.generateKeyValueLog("Response", response);

                        }
                        showAlertDialog(getString(R.string.Failed), getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                                getString(R.string.Try_again), getString(R.string.Discard), Constants.InsLoNotProcessedTag, null);
                    } else {
                        try {


//                    if (progressBar.isShowing()) {
//                        progressBar.dismiss();
//                    }
                            String[][] res = CustomVolleyRequest.returnResponse(response, Constants.InsLoNotProcessedJson, Constants.JSON_ARRAY_RESULT);
                            if (res.length > 0) {
                                Loggable.d(res[0][1]);
                                if (res[0][1].contains("Success")) {

                                    LoadInHeaderDataModel model = new LoadInHeaderDataModel();
                                    model.setDelId(dispatchRefNo);
                                    model.setDate(date);
//                            model.setTime(time);
                                    model.setCusId(customerId);
                                    if (LoginSharedPref.getEnableLoadoutSign().equals("N")) {
                                        ByteArrayOutputStream stream = new ByteArrayOutputStream();
                                        SignImageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
                                        byte[] byteArray2 = stream.toByteArray();
                                        SignImageBitmap = null;
                                        String encoded2 = Base64.encodeToString(byteArray2, Base64.DEFAULT);
                                        model.setSignature(encoded2);
                                        model.setComment(comment1);

                                    } else {
                                        model.setSignature(null);
                                        model.setComment("");
                                    }
                                    int pkey = LoadOutHeaderTableLMDAdapter.insertAllLoadOutHeaderDetails(model, "NP", customerId);
                                    if (pkey > 0) {
                                        ArrayList<LoadInDetailsDataModel> Dmodel = new ArrayList<>();
                                        for (int i = 0; i < item_list.size(); i++) {
                                            LoadInDetailsDataModel list = new LoadInDetailsDataModel();
                                            list.setLoadOut_header_id(String.valueOf(pkey));
                                            list.setDel_hi_qty(item_list.get(i).getDsd_CaseQty());
                                            list.setDel_lo_qty(item_list.get(i).getDsd_PieceQty());
                                            list.setDel_hi_uom(item_list.get(i).getDsd_CaseUom());
                                            list.setDel_lo_uom(item_list.get(i).getDsd_PieceUom());
                                            list.setAdj_hi_qty(item_list.get(i).getCsadj_qty());
                                            list.setAdj_lo_qty(item_list.get(i).getPcadj_qty());
                                            list.setAdj_hi_uom(item_list.get(i).getDsd_AdjustedCaseUom());
                                            list.setAdj_lo_uom(item_list.get(i).getDsd_AdjustedPieceUom());
                                            list.setLoadOut_hi_qty(item_list.get(i).getCsfin_qty());
                                            list.setLoadOut_lo_qty(item_list.get(i).getPcfin_qty());
                                            list.setLoadOut_hi_uom(item_list.get(i).getDsd_FinalCaseUom());
                                            list.setLoadOut_lo_uom(item_list.get(i).getDsd_FinalPieceUom());
                                            list.setItemId(item_list.get(i).getItemId());
                                            list.setCatId(item_list.get(i).getCatId());
                                            list.setSubCatId(item_list.get(i).getSubCatId());
                                            list.setExcessQty(item_list.get(i).getExcessQty());
                                            Dmodel.add(list);
                                        }

                                        LoadOutDetailsTableLMDAdapter.insertAllLoadOutItemDetails(Dmodel);
                                    }
//                            DeliveryHeaderTableAdapter.deleteSingleDspId(dspID);
                                    DeliveryHeaderTableAdapter.updateIsLoadOutStatus(dspID, "Y");
                                    DeliveryHeaderTableAdapter.updateDeliveryStatus(dspID, "LoNP");

                                    customToastCall(getString(R.string.Not_processed_updated), false, 0);
                                    finish();
                                } else {
                                    if (logFile != null) {
                                        logFile.generateHeadLineLog(Constants.InsLoNotProcessedPHP);
                                        logFile.generateKeyValueLog("Response", res[0][2]);

                                    }
                                    showAlertDialog(res[0][1], res[0][2], getString(R.string.ok), "", "", null);
                                }
                            }
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }
                        }
                        catch (Exception e){
                            showAlertDialog(getString(R.string.alert), String.valueOf(e), getString(R.string.ok), "", "","");
                        }
                    }
                }
                break;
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
            case Constants.LoadOutDetailNewTag:
                if (logFile != null) {
                    logFile.generateHeadLineLog(Constants.LoadOutDetailNewTag);
                    logFile.generateKeyValueLog("Response", errorMessage);

                }
                showAlertDialog(getString(R.string.alert), errorMessage, getString(R.string.Try_again), getString(R.string.Discard), Constants.LoadOutDetailNewTag, null);
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                break;

            case Constants.InsLoNotProcessedTag:
                if (logFile != null) {
                    logFile.generateHeadLineLog(Constants.InsLoNotProcessedPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);

                }
                showAlertDialog(getString(R.string.alert), errorMessage, getString(R.string.Try_again), getString(R.string.Discard), Constants.InsLoNotProcessedTag, null);
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
        }
    }

    public ArrayList<LoadInItemsArrayList> filter(String searchKey) {
        ArrayList<LoadInItemsArrayList> list = new ArrayList<>();
        for (int i = 0; i < item_list.size(); i++) {
            LoadInItemsArrayList model = item_list.get(i);
            if (model.getItemCode().toLowerCase().contains(searchKey) ||model.getItem_name().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }

    private void customToastCall(String msg, Boolean isError, int time) {
        new CustomToast.Builder()
                .with(this)
                .isError(isError)
                .setDescription(msg)
                .setGravity(Gravity.CENTER)
                .setDuration(time)
                .show();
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




    private String getCategoryQuery() {
        String query = "";
        ArrayList<FilterDataModel> filterCatData = FilterTableAdapter
                .getAllFiltersForPage(FilterFlag, getString(R.string.flt_type_cat));
        for (int i = 0; i < filterCatData.size(); i++) {
            //if (filterByCategoryArrayLists.get(i).getSelect()) {
            if (query.length() == 0) {
                query = String.format(Locale.US,"%s%s", query, filterCatData.get(i).getFltID());
            } else {
                query = query + "," + filterCatData.get(i).getFltID();
            }
            //  }
        }

        if (query.length() == 0) {
            return "";
        } else {
            return "itm_cat_ID in (" + query + ")";
        }

    }

    private String getSubCategoryQuery() {
        String query = "";
        ArrayList<FilterDataModel> filterSubCatData = FilterTableAdapter
                .getAllFiltersForPage(FilterFlag, getString(R.string.flt_type_subcat));
        for (int i = 0; i < filterSubCatData.size(); i++) {
            //  if (filterBySubCategoryArrayLists.get(i).getSelect()) {
            if (query.length() == 0) {
                query = String.format(Locale.US,"%s%s", query, filterSubCatData.get(i).getFltID());
            } else {
                query = query + "," + filterSubCatData.get(i).getFltID();
            }
            //   }
        }

        if (query.length() == 0) {
            return "";
        } else {
            return "itm_cat_ID in (" + query + ")";
        }

    }

//    @Override
//    public void Confirm(String s1HUom, String s1LUom, String s1HQty, String s1LQty, String s2HUom, String s2LUom, String s2HQty, String s2LQty, String excessQty, int pos, int index, String reasonId) {
    ////        item_list.get(index).setDsd_AdjustedCaseUom(s1HUom);
    ////        item_list.get(index).setDsd_AdjustedPieceUom(s1LUom);
    ////        item_list.get(index).setCsadj_qty(s1HQty);
    ////        item_list.get(index).setPcadj_qty(s1LQty);
    ////        item_list.get(index).setDsd_FinalCaseUom(s2HUom);
    ////        item_list.get(index).setDsd_FinalPieceUom(s2LUom);
    ////        item_list.get(index).setCsfin_qty(s2HQty);
    ////        item_list.get(index).setPcfin_qty(s2LQty);
    ////        item_list.get(index).setExcessQty(excessQty);
    ////
    ////        not_processed_adapter.notifyItemChanged(pos);
//        confirmData(s1HUom, s1LUom, s1HQty, s1LQty, s2HUom, s2LUom, s2HQty, s2LQty,  pos, index,reasonId);
//
//    }
//

    @Override
    public void PlusPressed(int pos, int index, String val, String flag) {

    }

    @Override
    public void MinusPressed(int pos, int index, String val, String flag) {

    }

    @Override
    public void OpenPopup(int pos, int index) {
        try {
//            FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
//            Fragment prev = getSupportFragmentManager().findFragmentByTag("loadOut");
//            if (prev != null) {
//                ft.remove(prev);
//            }
//            ft.addToBackStack(null);
//            dialogFragment = new LoadInDetailLMDFragment();
//            Bundle bundle = new Bundle();
//
//            bundle.putString("itemId", item_list.get(index).getItemId());
//            bundle.putString("itemCode", item_list.get(index).getItemCode());
//            bundle.putString("itemName", item_list.get(index).getItem_name());
//            bundle.putString("sysStkTotal", "");
//
//
//            bundle.putString("sysStkHUom", item_list.get(index).getDsd_CaseUom());
//            bundle.putString("sysStkHQty", item_list.get(index).getDsd_CaseQty());
//            bundle.putString("sysStkLUom", item_list.get(index).getDsd_PieceUom());
//            bundle.putString("sysStkLQty", item_list.get(index).getDsd_PieceQty());
//
//            bundle.putString("s1HUom", item_list.get(index).getDsd_AdjustedCaseUom());
//            bundle.putString("s1LUom", item_list.get(index).getDsd_AdjustedPieceUom());
//            bundle.putString("s1HQty", item_list.get(index).getCsadj_qty());
//            bundle.putString("s1LQty", item_list.get(index).getPcadj_qty());
//
//            bundle.putString("s2HUom", item_list.get(index).getDsd_FinalCaseUom());
//            bundle.putString("s2LUom", item_list.get(index).getDsd_FinalPieceUom());
//            bundle.putString("s2HQty", item_list.get(index).getCsfin_qty());
//            bundle.putString("s2LQty", item_list.get(index).getPcfin_qty());
//
//
//
//            bundle.putString("index", String.valueOf(index));
//            bundle.putString("pos", String.valueOf(pos));
//            bundle.putString("weighing_item", "N");
//            bundle.putString("page", "NP");
//            bundle.putString("excessQty", item_list.get(index).getExcessQty());
//            bundle.putString("isExcessQty", "N");
//
//            bundle.putString("reasonId", item_list.get(index).getReasonId());
//
//            dialogFragment.setArguments(bundle);
//            dialogFragment.show(getSupportFragmentManager(), "loadOut");
//
            ////////////////////////////////////
            FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
            Fragment prev = getSupportFragmentManager().findFragmentByTag("loadIn");
            if (prev != null) {
                ft.remove(prev);
            }
            ft.addToBackStack(null);
            dialogFragment = new LOBadReturnNoBatchFragment();
            Bundle bundle = new Bundle();
            bundle.putString("lid_prd_ID", item_list.get(index).getItemId());
            bundle.putString("prd_Name", item_list.get(index).getItem_name());
            bundle.putString("prd_NameArabic", item_list.get(index).getPrd_NameArabic());
            bundle.putString("prd_Code", item_list.get(index).getItemCode());
            bundle.putString("lid_ID", "");

            bundle.putString("EndStock_H_UOM", "");
            bundle.putString("lod_EndStock_H_Qty", "");
            bundle.putString("EndStock_L_UOM", "");
            bundle.putString("lod_EndStock_L_Qty", "");

            bundle.putString("Fresh_H_UOM", "");
            bundle.putString("lid_HigherQty", "");
            bundle.putString("Fresh_L_UOM", "");
            bundle.putString("lid_LowerQty", "");
            bundle.putString("Final_H_UOM", item_list.get(index).getDsd_CaseUom());
            bundle.putString("Final_H_Qty", item_list.get(index).getDsd_CaseQty());
            bundle.putString("Final_L_UOM", item_list.get(index).getDsd_PieceUom());
            bundle.putString("Final_L_Qty", item_list.get(index).getDsd_PieceQty());

            bundle.putString("Adj_H_UOM",  item_list.get(index).getDsd_FinalCaseUom());
            bundle.putString("Adj_L_UOM", item_list.get(index).getDsd_FinalPieceUom());
            bundle.putString("lid_AdjHigherQty", item_list.get(index).getCsfin_qty());
            bundle.putString("lid_AdjLowerQty", item_list.get(index).getPcfin_qty());
            bundle.putString("LI_H_UOM", item_list.get(index).getDsd_AdjustedCaseUom());
            bundle.putString("LI_H_Qty", item_list.get(index).getCsadj_qty());
            bundle.putString("LI_L_UOM", item_list.get(index).getDsd_AdjustedPieceUom());
            bundle.putString("LI_L_Qty", item_list.get(index).getPcadj_qty());
            bundle.putString("reasonId", item_list.get(index).getReasonId());
            bundle.putString("index", String.valueOf(index));
            bundle.putString("pos", String.valueOf(pos));
            bundle.putString("page", "NP");
            bundle.putString("weighingItem", item_list.get(index).getWeighingItem());

            dialogFragment.setArguments(bundle);
            dialogFragment.show(getSupportFragmentManager(), "loadIn");
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
////////////////////////
        /*
        bundle.putString("itemId", item_list.get(index).getItemId());
        bundle.putString("itemCode", item_list.get(index).getItemCode());
        bundle.putString("itemName", item_list.get(index).getItem_name());
        bundle.putString("sysStkTotal", "");
        bundle.putString("sysStkHUom", item_list.get(index).getDsd_CaseUom());
        bundle.putString("sysStkHQty", item_list.get(index).getDsd_CaseQty());
        bundle.putString("sysStkLUom", item_list.get(index).getDsd_PieceUom());
        bundle.putString("sysStkLQty", item_list.get(index).getDsd_PieceQty());

        bundle.putString("s1HUom", item_list.get(index).getDsd_AdjustedCaseUom());
        bundle.putString("s1LUom", item_list.get(index).getDsd_AdjustedPieceUom());
        bundle.putString("s1HQty", item_list.get(index).getCsadj_qty());
        bundle.putString("s1LQty", item_list.get(index).getPcadj_qty());

        bundle.putString("s2HUom", item_list.get(index).getDsd_FinalCaseUom());
        bundle.putString("s2LUom", item_list.get(index).getDsd_FinalPieceUom());
        bundle.putString("s2HQty", item_list.get(index).getCsfin_qty());
        bundle.putString("s2LQty", item_list.get(index).getPcfin_qty());

        bundle.putString("index", String.valueOf(index));
        bundle.putString("pos", String.valueOf(pos));
        bundle.putString("page", "ND");
        bundle.putString("excessQty", item_list.get(index).getExcessQty());
        bundle.putString("isExcessQty", LoginSharedPref.getRotLoadOutExcess());

         */
    }

    @Override
    public void confirm(String adjHUom, String adjLUom, String adjHQty, String adjLQty, String LoadInHUom, String LoadInLUom, String LoadInHQty, String LoadInLQty, String ReasonId, int pos, int index) {
        confirmData(adjHUom, adjLUom, adjHQty, adjLQty, LoadInHUom, LoadInLUom, LoadInHQty, LoadInLQty,  pos, index,ReasonId);

    }

    @Override
    public void getSignatureData(String comment, Bitmap img) {
        if(logFile != null){
            logFile.generateHeadLineLog(Constants.InsLoNotProcessedTag);
        }
        String sign = "", commnt = "";
        if (LoginSharedPref.getEnableLoadoutSign().equals("N")) {
            ByteArrayOutputStream stream = new ByteArrayOutputStream();
            img.compress(Bitmap.CompressFormat.JPEG, 100, stream);
            byte[] byteArray2 = stream.toByteArray();
//        img = null;
            String encoded2 = Base64.encodeToString(byteArray2, Base64.DEFAULT);
            sign = encoded2;
            commnt = comment;
            SignImageBitmap = img;
            comment1 = comment;
        }else {
            sign = "";
            commnt = "";
        }

        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.InsLoNotProcessedPHP)
                    .setTag(Constants.InsLoNotProcessedTag)
                    .setKeys(Constants.InsLoNotProcessedRequestKeys)
                    .setValues(new String[]{dspID, LoginSharedPref.getUsrId(), StartEndDayProcessSharedPref.getUdpId(), "P",
                            "0", getNotProcessedItemsJson(),commnt,sign,
                            ord_ID, getBatchInfoJson(),customerId, LoginSharedPref.getRotCompanyCode(),customerId})


                    .setListener(this)
                    .setLogfile(true)
                    .setExcludePrinting("loh_Signature")
                    .start();
        } else {
            showAlertDialog(getString(R.string.alert), getString(R.string.No_internet_connection),
                    getString(R.string.Try_again), getString(R.string.Discard), "Confirm", null);
        }
    }
    public void reasonPopup(int pos,String code) {
        LoadOutNPCarryForwardFragment reasonDialogFragment = new LoadOutNPCarryForwardFragment();
        Bundle bundle = new Bundle();
        bundle.putString("itemCode", "5");
        bundle.putString("pos", String.valueOf(pos));
        reasonDialogFragment.setArguments(bundle);
        reasonDialogFragment.show(getSupportFragmentManager(), "showImage");
    }

    @Override
    public void SerialData(int pos) {
        FragmentTransaction ft = getSupportFragmentManager().beginTransaction();
        Fragment prev = getSupportFragmentManager().findFragmentByTag("loadOut");
        if (prev != null) {
            ft.remove(prev);
        }
        ft.addToBackStack(null);
        LoadOutNPItemReasonFragment reasonDialogFragment = new LoadOutNPItemReasonFragment();
        Bundle bundle = new Bundle();
        bundle.putString("pos", String.valueOf(pos));
        bundle.putString("reasonIdNew", item_list.get(pos).getUserReasonNew());
        reasonDialogFragment.setArguments(bundle);
        reasonDialogFragment.show(getSupportFragmentManager(), "showImage");
    }

    @Override
    public void delete(int pos) {

    }

    @Override
    public void Confirm(String Reason, String Pos) {

        if(Reason.equals("0")){
            item_list.get(Integer.parseInt(Pos)).setUserReasonNew("");
        }
        else {
            item_list.get(Integer.parseInt(Pos)).setUserReasonNew(Reason);
        }
        not_processed_adapter.notifyDataSetChanged();
    }

    @Override
    public void offload(String Reason, String Pos) {
        int i=0;
        for( i=0;i<item_list.size();i++){
            item_list.get(i).setUserReasonNew(Reason);

        }
        if(i==item_list.size()) {
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                if (LoginSharedPref.getEnableLoadoutSign().equals("N")) {
                    SignatureDialogFragmentNew confirmDialog = new SignatureDialogFragmentNew();
                    confirmDialog.show(getSupportFragmentManager(), "NP");
                } else {
                    progressBar.setCancelable(false);
                    progressBar.show();
                    getSignatureData("", null);
                }
            } else {

                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "Constants.InsLoNotDeliveredTag", null);

            }
        }
    }
}