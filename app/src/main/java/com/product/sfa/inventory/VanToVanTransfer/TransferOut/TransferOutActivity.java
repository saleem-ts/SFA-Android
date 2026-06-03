package com.product.sfa.inventory.VanToVanTransfer.TransferOut;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.BroadcastReceiver;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.FilterActivity;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.ApprovalStatusList;
import com.product.sfa.inventory.VanToVanTransfer.TransferIn.TRINBatch.TRINBatchArrayList;
import com.product.sfa.inventory.VanToVanTransfer.TransferIn.VanTransferDataModel;
import com.product.sfa.inventory.VanToVanTransfer.TransferOut.Serial.TransferOutSerialActivity;
import com.product.sfa.inventory.VanToVanTransfer.batch.TransferOutBatchActivity;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadtransfer.ItemApprovalStatusTableAdapter;
import com.product.sfa.inventory.loadtransfer.details.ApprovalActivity;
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
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.FilterDataModel;
import com.product.sfa.utils.sqlite.adapter.FilterTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempTransferOutDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TransferOutDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TransferOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.model.CategoryDataModel;
import com.product.sfa.utils.sqlite.model.StockDataModel;
import com.product.sfa.utils.sqlite.model.SubCategoryDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetLodTransReqApprovalHeaderStatusPHP;
import static com.product.sfa.utils.volley.Constants.GetLodTransReqApprovalHeaderStatusTag;
import static com.product.sfa.utils.volley.Constants.GetLodtransRequestApprovalStatusPHP;
import static com.product.sfa.utils.volley.Constants.GetLodtransRequestApprovalStatusTag;
import static com.product.sfa.utils.volley.Constants.GetVanToVanApprovalDetailStatusPHP;
import static com.product.sfa.utils.volley.Constants.GetVanToVanApprovalDetailStatusTag;
import static com.product.sfa.utils.volley.Constants.GetVanToVanApprovalHeaderStatusPHP;
import static com.product.sfa.utils.volley.Constants.GetVanToVanApprovalHeaderStatusTag;
import static com.product.sfa.utils.volley.Constants.InsTransferOutTag;
import static com.product.sfa.utils.volley.Constants.TransferOutStatusFlagTag;
import static com.product.sfa.utils.volley.Constants.TransferOutTransferDetailNwTag;
import static com.product.sfa.utils.volley.Constants.TransferOutTransferDetailTag;

public class TransferOutActivity extends AppCompact implements TransferOutListener, CustomVolleyRequest.OnCustomVolleyRequestCallBack,
        CustomAlertDialog.OnAlertButtonClickListeners {

    public ProgressBar progressBar;
    RecyclerView rvItems;
    View inventView;
    TextView tvAppBarTitle, tvSelectRoute, tvRouteName, tvNoData,tv_status,tvDate,tvRoute,tvTransferCode,tvTORouteName;
    TransferOutAdapter transferOutAdapters;
    EditText etSearch;
    ImageView ivFilter, ivClear;
    Button btnConfirm, btnCancel,btnApproval,btnProceed;
    RelativeLayout rl_Back,rl_button,rl_refresh,rl_Status;
    CardView cvSelectRoute, cvRoute;
    LanguageManager languageManager;
    BroadcastReceiver broadcast_reciever;
    String route_name = "", route_id = "0", transferIdG = "", createdDate = "";
    String page, transferID, transDate, transStatus, routeName,transId,route;
    private ArrayList<TransferOutDataModel> item_list = new ArrayList<>();
    private ArrayList<TransferOutDataModel> itemListc = new ArrayList<>();
    private ArrayList<StockDataModel> StockList = new ArrayList<>();
    private LogFile logFile;
    Handler handler = new Handler();

    private Spinner categorySpinner, subCatSpinner;
    SpinnerAdapter categoryAdapter, subCatAdapter;
    private ArrayList<SpinnerDataModel> categoryList;
    private ArrayList<SpinnerDataModel> subCatList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            super.onCreate(savedInstanceState);
            StockTableAdapter.init(this);
            TempTransferOutDetailTableAdapter.init(this);
            TransferOutHeaderTableAdapter.init(this);
            TransferOutDetailTableAdapter.init(this);
            ItemApprovalStatusTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            RouteDetailsTableAdapter.init(this);
            FilterTableAdapter.init(this);
            RouteTableAdapter.init(this);
            RouteItemsTableAdapter.init((this));
            CategoryTableAdapter.init(this);
            SubCategoryTableAdapter.init(this);
            setContentView(R.layout.activity_transfer_out);
            getIntentValues();
            cast();
            Log.d("getVanToVanApproval", LoginSharedPref.getVanToVanApproval());
            initValuestoviews();
            initItemsRecylerView();
            getItemData();
            lisners();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

        }
    }

    @Override
    public void onPause() {
        super.onPause();
      //  this.unregisterReceiver(broadcast_reciever);
        //this.unregisterReceiver(broadcast_reciever_retpromo);

    }

    @Override
    public void onResume() {
        try{
        super.onResume();
        progressBar.setCancelable(false);
        progressBar.show();
        handler.postDelayed(new Runnable() {
            @Override
            public void run() {
                filteredData();
            }
        }, 1);
     //   this.registerReceiver(broadcast_reciever, new IntentFilter("transferOut"));
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

        }
    }
    public void onBackPressed()
    {
        FilterTableAdapter.clearAllFiltersForPage("TrOutIn");
         {
            finish();
        }
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("page")) {
            page = getIntent().getStringExtra("page");
            transferID = getIntent().getStringExtra("transferID");
            transDate = getIntent().getStringExtra("transDate");
            transStatus = getIntent().getStringExtra("transStatus");
            routeName = getIntent().getStringExtra("routeName");
            route = getIntent().getStringExtra("route");
            route_id = getIntent().getStringExtra("route_id");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_ID_has_been_send_via_intent));
        }

    }

    private void getItemData() {
        try{
        if (page.equals("addNew")) {
            getAddNewData();
        } else if (page.equals("headerPage")) {
            getTranoutInitiatedItems();
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

        }
    }


    private void cast() {
        inventView = findViewById(R.id.abl_customer_selection);
        tvAppBarTitle = inventView.findViewById(R.id.tv_activity_title);
        rl_Back = inventView.findViewById(R.id.rl_back);
        tvSelectRoute = findViewById(R.id.sp_select_item_return);
        tvRouteName = findViewById(R.id.tv_route);
        tvTORouteName = findViewById(R.id.tv_routename);
        tvNoData = findViewById(R.id.tv_nodata_transfer_out_activity);
        etSearch = findViewById(R.id.et_search_transfer_out_activity);
        ivFilter = findViewById(R.id.iv_filter_Transfer_out_Activity);
        btnConfirm = findViewById(R.id.btn_confirm_transfer_out_activity);
        cvSelectRoute = findViewById(R.id.cv_spinner_transfer_out_activity);
        ivClear = findViewById(R.id.iv_clear_transfer_out_activity);
        cvRoute = findViewById(R.id.cv_spinner2);
        btnCancel = findViewById(R.id.btn_cancel_transfer_out_activity);
        rl_button = findViewById(R.id.rl_button_transfer_out_activity);
        rl_Status = findViewById(R.id.rl_total);
        btnProceed = findViewById(R.id.btn_proceed_return_detail);
        rl_refresh = findViewById(R.id.rl_refresh);
        tv_status = findViewById(R.id.tv_pending_approval);
        tvDate = findViewById(R.id.tv_date);
        tvTransferCode = findViewById(R.id.tv_code);
        languageManager = new LanguageManager(this);

        btnApproval = findViewById(R.id.btn_Send_load_transfer);
        progressBar = new ProgressBar(this);
        new DismissKeyboard(this, findViewById(R.id.rl_transfer_out_activity));
        categorySpinner = findViewById(R.id.sp_categories);
        subCatSpinner = findViewById(R.id.sp_sub_categories);
        if (logFile == null)
            logFile = new LogFile(this);
    }


    private void initValuestoviews() {
        try{
        tvAppBarTitle.setText(getResources().getString(R.string.Trasfer_Out));
        if (page.equals("addNew")) {

            if (LoginSharedPref.getVanToVanApproval().equals("Y")){
                btnApproval.setVisibility(View.VISIBLE);
                btnConfirm.setVisibility(View.GONE);
            }
            else{
                btnApproval.setVisibility(View.GONE);
            btnConfirm.setVisibility(View.VISIBLE);
            }
            btnCancel.setVisibility(View.INVISIBLE);
            routeName = RouteDetailsTableAdapter.getSingleRouteCode(route_id);
            tvRouteName.setText(routeName);
            cvSelectRoute.setVisibility(View.VISIBLE);
            cvRoute.setVisibility(View.INVISIBLE);
            tvTORouteName.setText(routeName);
        } else if (page.equals("headerPage")) {
            btnConfirm.setVisibility(View.INVISIBLE);
            if (transStatus.equals("IN")) {
                btnCancel.setVisibility(View.VISIBLE);
            }
            tvRouteName.setText(routeName);
            cvSelectRoute.setVisibility(View.INVISIBLE);
            cvRoute.setVisibility(View.VISIBLE);
            tvTransferCode.setVisibility(View.VISIBLE);
            tvDate.setVisibility(View.VISIBLE);
            tvTransferCode.setText(transferID);
            tvDate.setText(transDate);
           tvRouteName.setText(getResources().getString(R.string.To_Route)+" : " +route+ " ( " +  routeName +" ) " );


        }
        cvSelectRoute.setEnabled(false);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

        }
    }

    private void initItemsRecylerView() {
        try{
        rvItems = findViewById(R.id.rv_items_transfer_out_activity);
        setCustomerLayoutManager();
        transferOutAdapters = new TransferOutAdapter(this, item_list,transStatus);
        rvItems.setAdapter(transferOutAdapters);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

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

    private void getTranoutInitiatedItems() {
        try{
        String pKey = TransferOutHeaderTableAdapter.getSingleId(transferID);
        item_list.clear();
        ArrayList<TransferOutDataModel> list = new ArrayList<>();
        list = TransferOutDetailTableAdapter.getAllTransferOutDetails(pKey);
        for (int i = 0; i < list.size(); i++) {
            TransferOutDataModel model = new TransferOutDataModel();
            if (languageManager.getLang().equals("en")) {
                model.setItemName(RouteItemsTableAdapter.getSingleItemName(list.get(i).getItmId()));
            } else {
                model.setItemName(RouteItemsTableAdapter.getSingleArabicItemName(list.get(i).getItmId()));
            }
            model.setItemCode(RouteItemsTableAdapter.getSingleItemCode(list.get(i).getItmId()));
            model.setItmId(list.get(i).getItmId());
            model.setCatId(list.get(i).getCatId());
            model.setSubCatId(list.get(i).getSubCatId());
            model.setCurrStkHUomQty(list.get(i).getCurrStkHUomQty());
            model.setCurrStkHUom(list.get(i).getCurrStkHUom());
            model.setCurrStkLUomQty(list.get(i).getCurrStkLUomQty());
            model.setCurrStkLUom(list.get(i).getCurrStkLUom());
            model.setTrnOutHUomQty(list.get(i).getTrnOutHUomQty());
            model.setTrnOutHUom(list.get(i).getTrnOutHUom());
            model.setTrnOutLUomQty(list.get(i).getTrnOutLUomQty());
            model.setTrnOutLUom(list.get(i).getTrnOutLUom());
            model.setBalHUomQty(list.get(i).getBalHUomQty());
            model.setBalHUom(list.get(i).getBalHUom());
            model.setBalLUomQty(list.get(i).getBalLUomQty());
            model.setBalLUom(list.get(i).getBalLUom());
            model.setWeighingItem(list.get(i).getWeighingItem());
            model.setIsItemAvailable("N");
            model.setIndex(String.valueOf(i));
            model.setIndex(String.valueOf(i));
            model.setSpec(RouteItemsTableAdapter.getSpec(list.get(i).getItmId()));
            if (list.get(i).getTrnOutHUomQty().equals("0") &&  list.get(i).getTrnOutLUomQty().equals("0")){}
            else
                item_list.add(model);

        }
        transferOutAdapters.notifyDataSetChanged();
        setCategorySpinner();

        if (item_list.size() == 0) {
            tvNoData.setVisibility(View.VISIBLE);
        } else {
            tvNoData.setVisibility(View.GONE);
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

        }
    }


    private void getAddNewData() {
        try{
        item_list.clear();
        StockList.clear();
        int stockqty =0;
        double stockqtyDb =0;
        StockList = StockTableAdapter.getItemsForTransferOut();
        for (int i = 0; i < StockList.size(); i++) {
            TransferOutDataModel model = new TransferOutDataModel();
            if (languageManager.getLang().equals("en")) {
                model.setItemName(StockList.get(i).getItemName());
            } else {
                model.setItemName(StockList.get(i).getArabicItemName());
            }
            model.setItemNameArabic(StockList.get(i).getArabicItemName());
            model.setItemCode(StockList.get(i).getItemCode());
            model.setItmId(StockList.get(i).getItem_id());
            model.setCatId(StockList.get(i).getCatID());
            model.setSubCatId(StockList.get(i).getSubCatID());
            model.setIsItemAvailable("N");
            model.setWeighingItem(StockList.get(i).getWeighingItem());


            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(StockList.get(i).getItem_id()));

            if(StockList.get(i).getWeighingItem().equals("Y"))
            {
                stockqtyDb = Double.parseDouble(StockList.get(i).getQuantity());
                String[] returnArrayH = getQtyDistributionDb(uomList, StockList.get(i).getQuantity());
                double higheruomqty = Double.parseDouble(returnArrayH[1]);
                model.setCurrStkHUomQty(String.valueOf(higheruomqty));
                model.setCurrStkHUom(returnArrayH[0]);
                model.setBalHUom(returnArrayH[0]);
                model.setBalHUomQty(String.valueOf(higheruomqty));

                String[] returnArrayL = getLQtyDistributionDb(uomList, returnArrayH[2]);
                double hloweruomqty = Double.parseDouble(returnArrayL[1]);
                model.setCurrStkLUomQty(String.valueOf(hloweruomqty));
                model.setCurrStkLUom(returnArrayL[0]);
                model.setBalLUomQty(String.valueOf(hloweruomqty));
                model.setBalLUom(returnArrayL[0]);
                model.setTotalpcs("(" + String.valueOf(stockqtyDb) + " " + RouteItemsSelUOMTableAdapter.getMinUom(StockList.get(i).getItem_id()) + ")");
            }
            else{
                stockqty = Integer.parseInt(StockList.get(i).getQuantity());
                String[] returnArrayH = getQtyDistribution(uomList, StockList.get(i).getQuantity());
                int higheruomqty = Integer.parseInt(returnArrayH[1]);
                model.setCurrStkHUomQty(String.valueOf(higheruomqty));
                model.setCurrStkHUom(returnArrayH[0]);
                model.setBalHUom(returnArrayH[0]);
                model.setBalHUomQty(String.valueOf(higheruomqty));

                String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
                int hloweruomqty = Integer.parseInt(returnArrayL[1]);
                model.setCurrStkLUomQty(String.valueOf(hloweruomqty));
                model.setCurrStkLUom(returnArrayL[0]);
                model.setBalLUomQty(String.valueOf(hloweruomqty));
                model.setBalLUom(returnArrayL[0]);
                model.setTotalpcs("(" + String.valueOf(stockqty) + " " + RouteItemsSelUOMTableAdapter.getMinUom(StockList.get(i).getItem_id()) + ")");
            }

            model.setTrnOutHUomQty("0");
            model.setTrnOutHUom("0");
            model.setTrnOutLUomQty("0");
            model.setTrnOutLUom("0");
            model.setIndex(String.valueOf(i));
            model.setSpec(StockList.get(i).getSpec());
            item_list.add(model);
        }
        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }
        transferOutAdapters.notifyDataSetChanged();
        setCategorySpinner();

        if (item_list.size() == 0) {
            tvNoData.setVisibility(View.VISIBLE);
        } else {
            tvNoData.setVisibility(View.GONE);
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

        }
    }

    private String[] getQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0", "0"};
        if (Integer.parseInt(totalQty) != 0) {
            int total = Integer.parseInt(totalQty);
            for (int i = 0; i < uomList.size(); i++) {
                if (total / Integer.parseInt(uomList.get(i).getUpc()) != 0) {
                    returnArray[0] = uomList.get(i).getUomID();
                    returnArray[3] = uomList.get(i).getUomName();
                    returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
                    returnArray[2] = String.valueOf(total % Integer.parseInt(uomList.get(i).getUpc()));
                    break;
                } else {
                    if (total == 0) {

                    }
                }
            }
        }

        return returnArray;
    }

    private String[] getLQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0", "0"};
        if (Integer.parseInt(totalQty) != 0) {
            int total = Integer.parseInt(totalQty);
            for (int i = 0; i < uomList.size(); i++) {
                if (total % Integer.parseInt(uomList.get(i).getUpc()) == 0) {
                    returnArray[0] = uomList.get(i).getUomID();
                    returnArray[3] = uomList.get(i).getUomName();
                    returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
                    returnArray[2] = String.valueOf(total % Integer.parseInt(uomList.get(i).getUpc()));
                    break;
                } else {
                    if (total == 0) {

                    }
                }
            }
        }

        return returnArray;
    }



    private String[] getQtyDistributionDb(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0", "0"};
        if (Double.parseDouble(totalQty) != 0) {
            double total = Double.parseDouble(totalQty);
            for (int i = 0; i < uomList.size(); i++) {
                if (total / Double.parseDouble(uomList.get(i).getUpc()) != 0) {
                    returnArray[0] = uomList.get(i).getUomID();
                    returnArray[3] = uomList.get(i).getUomName();
                    returnArray[1] = String.valueOf(total / Double.parseDouble(uomList.get(i).getUpc()));
                    returnArray[2] = String.valueOf(total % Double.parseDouble(uomList.get(i).getUpc()));
                    break;
                } else {
                    if (total == 0) {

                    }
                }
            }
        }

        return returnArray;
    }

    private String[] getLQtyDistributionDb(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0", "0"};
        if (Double.parseDouble(totalQty) != 0) {
            double total = Double.parseDouble(totalQty);
            for (int i = 0; i < uomList.size(); i++) {
                if (total % Double.parseDouble(uomList.get(i).getUpc()) == 0) {
                    returnArray[0] = uomList.get(i).getUomID();
                    returnArray[3] = uomList.get(i).getUomName();
                    returnArray[1] = String.valueOf(total / Double.parseDouble(uomList.get(i).getUpc()));
                    returnArray[2] = String.valueOf(total % Double.parseDouble(uomList.get(i).getUpc()));
                    break;
                } else {
                    if (total == 0) {

                    }
                }
            }
        }

        return returnArray;
    }

    private void lisners() {
        try{
        rl_Back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                finish();
            }
        });
//        cvSelectRoute.setOnClickListener(view -> {
//
//            SelectRouteFragment itemFragment = new SelectRouteFragment();
//            itemFragment.setCancelable(true);
//            Bundle bundle = new Bundle();
//            bundle.putString("isPage", "transferOut");
//            itemFragment.setArguments(bundle);
//            itemFragment.show(getSupportFragmentManager(), "itemFragment");
//
//
//        });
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
                transferOutAdapters.updateList(filter(editable.toString().toLowerCase()));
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

        btnApproval.setOnClickListener(view -> {
            if (!route_id.equals("0")) {
                int chkbal = 0;
                for (int i = 0; i < item_list.size(); i++) {
                    if (!item_list.get(i).getTrnOutHUomQty().equals("0") || !item_list.get(i).getTrnOutLUomQty().equals("0")) {
                        chkbal = 1;
                        break;
                    }

                }
                if (chkbal == 1) {

                    CheckNetworkStatus status = new CheckNetworkStatus(this);
                    if (status.isConnected() != null) {
                        progressBar.setCancelable(false);
                        progressBar.show();
                        showAlertDialog("", getResources().getString(R.string.Do_you_want_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "Confirm_Approval", null);
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                    } else {

                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                                getResources().getString(R.string.Try_Again), getResources().getString(R.string.Discard), "", null);
                    }
                } else {

                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_item_selected),
                            getResources().getString(R.string.ok), null, null, null);

                }

            } else {
                showAlertDialog("", getResources().getString(R.string.Please_select_a_route), getResources().getString(R.string.ok), "", "", null);
            }

        });
        btnConfirm.setOnClickListener(view -> {
            if (!route_id.equals("0")) {
                int chkbal = 0;
                for (int i = 0; i < item_list.size(); i++) {
                    if (!item_list.get(i).getTrnOutHUomQty().equals("0") || !item_list.get(i).getTrnOutLUomQty().equals("0")) {
                        chkbal = 1;
                        break;
                    }

                }
                if (chkbal == 1) {

                    CheckNetworkStatus status = new CheckNetworkStatus(this);
                    if (status.isConnected() != null) {
                        progressBar.setCancelable(false);
                        progressBar.show();
                        showAlertDialog("", getResources().getString(R.string.Do_you_want_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "Confirm", null);
//                        if (progressBar.isShowing()) {
//                            progressBar.dismiss();
//                        }
                    } else {

                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                                getResources().getString(R.string.Try_Again), getResources().getString(R.string.Discard), "", null);
                    }
                } else {

                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_item_selected),
                            getResources().getString(R.string.ok), null, null, null);

                }

            } else {
                showAlertDialog("", getResources().getString(R.string.Please_select_a_route), getResources().getString(R.string.ok), "", "", null);
            }

        });
        btnCancel.setOnClickListener(view -> {
            showAlertDialog("", getResources().getString(R.string.Do_you_want_to_cancel_this_transaction), getResources().getString(R.string.yes), getResources().getString(R.string.no), "Cancel", null);

        });

        rl_refresh.setOnClickListener(view -> {

            //tv_status.setText("Approved");
          //  getApprovalItemLevelStatus();

            getApprovalStatus();
        });
        btnProceed.setOnClickListener(view -> {

            RouteTableAdapter.UpdateVatToVanSequence();
            saveToDB();
            finish();

    });


//        broadcast_reciever = new BroadcastReceiver() {
//            @Override
//            public void onReceive(Context arg0, Intent intent) {
//                String action = intent.getAction();
//                if (action.equals("transferOut")) {
//                    if (!route_id.equals(intent.getStringExtra("route_id"))) {
//                        route_id = intent.getStringExtra("route_id");
//                        route_name = intent.getStringExtra("route_name");
//                        tvSelectRoute.setText(route_name);
//
//                    }
//                }
//
//            }
//        };

        ivFilter.setOnClickListener(v -> {
            //dl_filter.openDrawer(GravityCompat.END);
            Intent intent = new Intent(this, FilterActivity.class);
            intent.putExtra("fromPage", "TrOutIn");
            intent.putExtra("customer_id", "0");
            intent.putExtra("transaction_id", "0");
            startActivity(intent);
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
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

        }

    }

    private void getApprovalStatus() {
        try{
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
                    .setUrl(URLNEW + GetVanToVanApprovalHeaderStatusPHP)
                    .setTag(GetVanToVanApprovalHeaderStatusTag)
                    .setKeys(Constants.GetVanToVanApprovalHeaderStatusRequestKeys)
                    .setValues(new String[]{transId, LoginSharedPref.getUsrId()})
                    .setListener(this)
                    .setLogfile(true)
                    //.setSupplementary(i)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", Constants.UserListTag,"");
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

        }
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

        categoryAdapter = new SpinnerAdapter(TransferOutActivity.this, categoryList);
        categorySpinner.setAdapter(categoryAdapter);

    }

    private void setsubCatSpinner() {
        try{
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
                data.setName(subCateList.get(i).getSubArabicName());
            }
            subCatList.add(data);
        }

        subCatAdapter = new SpinnerAdapter(TransferOutActivity.this, subCatList);
        subCatSpinner.setAdapter(subCatAdapter);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

        }
    }

    private void spinnerFilter(String catId, String subCatId) {
        ArrayList<TransferOutDataModel> list = new ArrayList<>();
        for (int i = 0; i < item_list.size(); i++) {
            TransferOutDataModel model = item_list.get(i);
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
        transferOutAdapters.updateList(list);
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
        try{

        if (FilterTableAdapter.getAllFiltersForPage("TrOutIn", getString(R.string.flt_type_cat)).size() > 0 ||
                FilterTableAdapter.getAllFiltersForPage("TrOutIn", getString(R.string.flt_type_subcat)).size() > 0) {
            ArrayList<TransferOutDataModel> list = new ArrayList<>();
            for (int i = 0; i < item_list.size(); i++) {
                TransferOutDataModel model = item_list.get(i);
                if (isCategoryExists(model.getCatId()) && isSubCategoryExists(model.getSubCatId())) {
                    list.add(model);
                }
            }
            transferOutAdapters.updateList(list);
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if (list.size() == 0) {
                tvNoData.setVisibility(View.VISIBLE);
            } else {
                tvNoData.setVisibility(View.GONE);
            }
          //  ivDot.setVisibility(View.VISIBLE);
        }
        else {
            transferOutAdapters.updateList(item_list);
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if(item_list.size() == 0){
                tvNoData.setVisibility(View.VISIBLE);
            }else{
                tvNoData.setVisibility(View.GONE);
            }
          //  ivDot.setVisibility(View.INVISIBLE);

        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

        }

    }

    private Boolean isCategoryExists(String catID) {

        ArrayList<FilterDataModel> filterCatData = FilterTableAdapter.getAllFiltersForPage("TrOutIn", getString(R.string.flt_type_cat));
        for (int i = 0; i < filterCatData.size(); i++) {
            if (filterCatData.get(i).getFltID().equals(catID)) {
                return true;
            }
        }
        return false;
    }

    private Boolean isSubCategoryExists(String subCatID) {
        ArrayList<FilterDataModel> filterSubCatData = FilterTableAdapter.getAllFiltersForPage("TrOutIn", getString(R.string.flt_type_subcat));
        for (int i = 0; i < filterSubCatData.size(); i++) {
            if (filterSubCatData.get(i).getFltID().equals(subCatID)) {
                return true;
            }
        }
        return false;
    }

    public ArrayList<TransferOutDataModel> filter(String searchKey) {
        ArrayList<TransferOutDataModel> list = new ArrayList<>();
        for (int i = 0; i < item_list.size(); i++) {
            TransferOutDataModel model = item_list.get(i);
            if (model.getItemName().toLowerCase().contains(searchKey) || model.getItemCode().toLowerCase().contains(searchKey)) {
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

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try{
        if (String.valueOf(tag).equals("Confirm")) {
            insertTransferOutPhpCall();
        }if (String.valueOf(tag).equals("Confirm_Approval")) {
            insertTransferOutPhpCallApproval();
        } else if (String.valueOf(tag).equals("Cancel")) {
            getTransferOutStatusPhpCall();
        } else if (String.valueOf(tag).equals("recipientConfirm")) {
            finish();
        } else if (String.valueOf(tag).equals("recipientReject")) {
            finish();
        }else if (String.valueOf(tag).equals("back")) {
            FilterTableAdapter.clearAllFiltersForPage("TrOutIn");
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

    public void insertTransferOutPhpCall() {
//        if (!progressBar.isShowing()) {
//                progressBar.setCancelable(false);
//                progressBar.show();
//            }
//        String vanToVanseq= RouteTableAdapter.GetNextVanToVanSequence();
////        transferIdG = "TRN_"+ LoginSharedPref.getRouteCode()+"_"+vanToVanseq;
////        transId=transferIdG;
//        //transferIdG = "TRN -" + DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS);
//        createdDate = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_HH_MM_A_24);
//
//        new CustomVolleyRequest.Builder()
//                .with(this)
//                .setUrl(URL + Constants.InsTransferOutPHP)
//                .setTag(InsTransferOutTag)
//                .setKeys(Constants.InsTransferOutRequestKeys)
//                .setValues(new String[]{"", LoginSharedPref.getRouteId(), route_id, getTransferOutJson(), StartEndDayProcessSharedPref.getUdpId(), createdDate, getString(R.string.datakey),"N",getTransferOutBatchJson(),LoginSharedPref.getUsrId(),LoginSharedPref.getRotCompanyCode()})
//                .setListener(this)
//                .setLogfile(true)
//                .setFullResponsePrint(true)
//                .start();


        //  public void insertTransferOutPhpCallApproval() {
        // Show progress immediately
        new Handler(Looper.getMainLooper()).post(() -> {
            if (!progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
                btnConfirm.setVisibility(View.GONE);
                btnApproval.setVisibility(View.GONE);
            }
        });

        new Thread(() -> {
            String vanToVanseq = RouteTableAdapter.GetNextVanToVanSequence();
            createdDate = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_HH_MM_A_24);

            try {
                CustomVolleyRequest request = new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + Constants.InsTransferOutPHP)
                        .setTag(InsTransferOutTag)
                        .setKeys(Constants.InsTransferOutRequestKeys)
                        .setValues(new String[]{
                                "", LoginSharedPref.getRouteId(), route_id, getTransferOutJson(),
                                StartEndDayProcessSharedPref.getUdpId(), createdDate,
                                getString(R.string.datakey), "N", getTransferOutBatchJson(),
                                LoginSharedPref.getUsrId(), LoginSharedPref.getRotCompanyCode()
                        })
                        .setListener(this)
                        .setLogfile(true)
                        .setFullResponsePrint(true)
                        .start();

            } catch (Exception e) {
                Loggable.d(InsTransferOutTag, "Insert exception: " + e.getMessage());
            } finally {
                // Hide progress bar after completion
                new Handler(Looper.getMainLooper()).post(() -> {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                });
            }
        }).start();



    }
    public void insertTransferOutPhpCallApproval() {
//        new Handler(Looper.getMainLooper()).post(() -> {
//                if (!progressBar.isShowing()) {
//                    progressBar.setCancelable(false);
//                    progressBar.show();
//                }
//            });
//        String vanToVanseq= RouteTableAdapter.GetNextVanToVanSequence();
////        transferIdG = "TRN_"+ LoginSharedPref.getRouteCode()+"_"+vanToVanseq;
////        transId=transferIdG;
//        //transferIdG = "TRN -" + DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS);
//        createdDate = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_HH_MM_A_24);
//
//        new CustomVolleyRequest.Builder()
//                .with(this)
//                .setUrl(URL + Constants.InsTransferOutPHP)
//                .setTag(Constants.InsTransferOutTag)
//                .setKeys(Constants.InsTransferOutRequestKeys)
//                .setValues(new String[]{"", LoginSharedPref.getRouteId(), route_id, getTransferOutJson(), StartEndDayProcessSharedPref.getUdpId(), createdDate, getString(R.string.datakey),"Y",getTransferOutBatchJson(),LoginSharedPref.getUsrId(),LoginSharedPref.getRotCompanyCode()})
//                .setListener(this)
//                .setLogfile(true)
//                .setFullResponsePrint(true)
//                .start();
//
try{

      //  public void insertTransferOutPhpCallApproval() {
            // Show progress immediately
            new Handler(Looper.getMainLooper()).post(() -> {
                if (!progressBar.isShowing()) {
                    progressBar.setCancelable(false);
                    progressBar.show();
                    btnConfirm.setVisibility(View.GONE);
                    btnApproval.setVisibility(View.GONE);
                }
            });

            new Thread(() -> {
                String vanToVanseq = RouteTableAdapter.GetNextVanToVanSequence();
                createdDate = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_HH_MM_A_24);

                try {
                    CustomVolleyRequest request = new CustomVolleyRequest.Builder()
                            .with(this)
                            .setUrl(URL + Constants.InsTransferOutPHP)
                            .setTag(InsTransferOutTag)
                            .setKeys(Constants.InsTransferOutRequestKeys)
                            .setValues(new String[]{
                                    "", LoginSharedPref.getRouteId(), route_id, getTransferOutJson(),
                                    StartEndDayProcessSharedPref.getUdpId(), createdDate,
                                    getString(R.string.datakey), "Y", getTransferOutBatchJson(),
                                    LoginSharedPref.getUsrId(), LoginSharedPref.getRotCompanyCode()
                            })
                            .setListener(this)
                            .setLogfile(true)
                            .setFullResponsePrint(true)
                            .start();

                } catch (Exception e) {
                    Loggable.d(InsTransferOutTag, "Insert exception: " + e.getMessage());
                } finally {
                    // Hide progress bar after completion
                    new Handler(Looper.getMainLooper()).post(() -> {
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                    });
                }
            }).start();

} catch (Exception ex) {
    ex.printStackTrace();
    StackTraceElement element = ex.getStackTrace()[0];
    String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
    String fullMessage = String.valueOf(ex) + "\n" + location;
    showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

}


    }

    private String getTransferOutJson() {

        ArrayList<TransferOutDataModel> list = new ArrayList<>();
        for (int i = 0; i < item_list.size(); i++) {
            TransferOutDataModel model = item_list.get(i);
            if (!model.getTrnOutHUomQty().equals("0") || !model.getTrnOutLUomQty().equals("0")) {
                list.add(model);
            }
        }

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < list.size(); i++) {
            obj = new JSONObject();
            try {
               // if (!list.get(i).getTrnOutHUomQty().equals("0") || !list.get(i).getTrnOutLUomQty().equals("0")) {
                    obj.put("prd_ID", list.get(i).getItmId());
                    obj.put("HUOM", list.get(i).getTrnOutHUom());
                    obj.put("HQty", list.get(i).getTrnOutHUomQty());
                    obj.put("LUOM", list.get(i).getTrnOutLUom());
                    obj.put("LQty", list.get(i).getTrnOutLUomQty());
                //}

            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        Loggable.d("TransferOutItemsJson: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);

    }
    private String getTransferOutBatchJson() {

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();

        ArrayList<BatchArrayList> vanStock_list = new ArrayList<>();
        vanStock_list = TempTrOutBatchTableAdapter.getAllBatchData();

        for (int i = 0; i < vanStock_list.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("prd_ID", vanStock_list.get(i).getItemId());
                obj.put("vvb_Number", vanStock_list.get(i).getBatch_Code());
                obj.put("vvb_ExpiryDate", vanStock_list.get(i).getBatch_Date());
                obj.put("vvb_BaseUOM", RouteItemsTableAdapter.getBaseUom(vanStock_list.get(i).getItemId()));

                obj.put("vvb_OrderedQty", vanStock_list.get(i).getLiQty());
                obj.put("dsp_serial_id", vanStock_list.get(i).getDspSerialId());
            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        Loggable.d("LoadInBatchJson: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);
    }

    public void cancelTransferOutPhpCall() {

        if (logFile != null) {
            logFile.generateHeadLineLog(Constants.TransferOutCancelTag);
        }
        createdDate = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_HH_MM_A_24);

        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URL + Constants.TransferOutCancelPHP)
                .setTag(Constants.TransferOutCancelTag)
                .setKeys(Constants.TransferOutCancelRequestKeys)
                .setValues(new String[]{transferID, "SC", StartEndDayProcessSharedPref.getUdpId(),createdDate,getString(R.string.datakey)})
                .setListener(this)
                .setLogfile(true)
                .start();

    }

    private void getTransferOutStatusPhpCall() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.TransferOutStatusFlagPHP)
                    .setKeys(Constants.TransferOutStatusFlagRequestKeys)
                    .setValues(new String[]{transferID, getString(R.string.datakey)})
                    .setTag(TransferOutStatusFlagTag)
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.Try_Again), getResources().getString(R.string.Discard), "", null);
        }
    }

    private void callTransferOutDetailPhp() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.TransferOutTransferDetailNwPHP)
                    .setTag(TransferOutTransferDetailNwTag)
                    .setListener(this)
                    .setKeys(Constants.TransferOutTransferDetailNwRequestKeys)
                    .setValues(new String[]{transferID, getString(R.string.datakey)})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        } else {

            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.Try_Again), getResources().getString(R.string.Discard), "", null);
        }

    }

    public void saveToDB() {
        VanTransferDataModel model = new VanTransferDataModel();
        model.setTransferCode(transferIdG);
        model.setDate(createdDate);
        model.setRouteId(route_id);
        model.setStatus("IN");

        int pkey = TransferOutHeaderTableAdapter.insertAllTransferOutHeaderData(model);
        if (pkey > 0) {
//            ArrayList<TransferOutDataModel> Dmodel = new ArrayList<>();
//            for (int i = 0; i < item_list.size(); i++) {
//                TransferOutDataModel list = new TransferOutDataModel();
//                list.setTrnOut_header_id(String.valueOf(pkey));
//                list.setTransferCode(transferIdG);
//                list.setCurrStkHUomQty(item_list.get(i).getCurrStkHUomQty());
//                list.setCurrStkLUomQty(item_list.get(i).getCurrStkLUomQty());
//                list.setCurrStkHUom(item_list.get(i).getCurrStkHUom());
//                list.setCurrStkLUom(item_list.get(i).getCurrStkLUom());
//                list.setTrnOutHUomQty(item_list.get(i).getTrnOutHUomQty());
//                list.setTrnOutLUomQty(item_list.get(i).getTrnOutLUomQty());
//                list.setTrnOutHUom(item_list.get(i).getTrnOutHUom());
//                list.setTrnOutLUom(item_list.get(i).getTrnOutLUom());
//                list.setBalHUomQty(item_list.get(i).getBalHUomQty());
//                list.setBalLUomQty(item_list.get(i).getBalLUomQty());
//                list.setBalHUom(item_list.get(i).getBalHUom());
//                list.setBalLUom(item_list.get(i).getBalLUom());
//                list.setItmId(item_list.get(i).getItmId());
//                list.setCatId(item_list.get(i).getCatId());
//                list.setSubCatId(item_list.get(i).getSubCatId());
//                list.setConfirmHQty("0");
//                list.setConfirmLQty("0");
//                list.setAdjHQty("0");
//                list.setAdjLQty("0");
//
//                Dmodel.add(list);
//            }

            TransferOutDetailTableAdapter.insertAllTransferOutDetailsDataNew(item_list,transferIdG,pkey);
            ArrayList<BatchArrayList> vanStock_list = new ArrayList<>();
            vanStock_list = TempTrOutBatchTableAdapter.getAllBatchData();
            int m=TrOutBatchTableAdapter.insertAllDataNew(vanStock_list,transferIdG);
            if (m>0){
                finish();
                if (progressBar.isShowing()) {

                progressBar.dismiss();

            }
            }
//            for (m = 0; m < vanStock_list.size(); m++) {
//                int Y =TrOutBatchTableAdapter.insertAllBatchData(transferIdG,vanStock_list.get(m).getItemId(),vanStock_list.get(m).getBatch_Code(),vanStock_list.get(m).getBatch_Date(),vanStock_list.get(m).getBatch_Uom(),vanStock_list.get(m).getSysQty(),vanStock_list.get(m).getAdjQty(),vanStock_list.get(m).getLiQty());
//            }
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
                    .setUrl(URLNEW + GetVanToVanApprovalDetailStatusPHP)
                    .setTag(GetVanToVanApprovalDetailStatusTag)
                    .setKeys(Constants.GetVanToVanApprovalDetailStatusRequestKeys)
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

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {

     try{
         switch (String.valueOf(tag)) {
             case InsTransferOutTag: {
                 if (response.contains(Constants.JSON_NO_DATA)) {
                     if (progressBar.isShowing()&& !isFinishing()) {
                         progressBar.dismiss();
                         if (LoginSharedPref.getVanToVanApproval().equals("Y")){
                             btnApproval.setVisibility(View.VISIBLE);
                             btnConfirm.setVisibility(View.GONE);
                         }
                         else{
                             btnApproval.setVisibility(View.GONE);
                             btnConfirm.setVisibility(View.VISIBLE);
                         }
                     }

                     showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                             getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.InsLoadTransferGoodTag, null);
                 } else {
                     try {

                         String res[][] = CustomVolleyRequest.returnResponse(response, Constants.InsTransferOutJson, Constants.JSON_ARRAY_RESULT);
                         if (res.length > 0) {
                             if (res[0][1].contains("Success")) {
                                 transferIdG=res[0][3];
                                 TempTransferOutDetailTableAdapter.deleteStockItemsData();
                                 if (LoginSharedPref.getVanToVanApproval().equals("Y")) {


                                     rl_button.setVisibility(View.GONE);
                                     // rl_Status.setVisibility(View.VISIBLE);
                                     ItemApprovalStatusTableAdapter.deleteApprovalTable();
//                                    ArrayList<TransferOutDataModel> Dmodel = new ArrayList<>();
//                                    for (int i = 0; i < item_list.size(); i++) {
//                                        TransferOutDataModel list = new TransferOutDataModel();
//
//                                        list.setTransferCode(res[0][3]);
//                                        list.setCurrStkHUomQty(item_list.get(i).getCurrStkHUomQty());
//                                        list.setCurrStkLUomQty(item_list.get(i).getCurrStkLUomQty());
//                                        list.setCurrStkHUom(item_list.get(i).getCurrStkHUom());
//                                        list.setCurrStkLUom(item_list.get(i).getCurrStkLUom());
//                                        list.setTrnOutHUomQty(item_list.get(i).getTrnOutHUomQty());
//                                        list.setTrnOutLUomQty(item_list.get(i).getTrnOutLUomQty());
//                                        list.setTrnOutHUom(item_list.get(i).getTrnOutHUom());
//                                        list.setTrnOutLUom(item_list.get(i).getTrnOutLUom());
//                                        list.setBalHUomQty(item_list.get(i).getBalHUomQty());
//                                        list.setBalLUomQty(item_list.get(i).getBalLUomQty());
//                                        list.setBalHUom(item_list.get(i).getBalHUom());
//                                        list.setBalLUom(item_list.get(i).getBalLUom());
//                                        list.setItmId(item_list.get(i).getItmId());
//                                        list.setCatId(item_list.get(i).getCatId());
//                                        list.setSubCatId(item_list.get(i).getSubCatId());
//                                        list.setConfirmHQty("0");
//                                        list.setConfirmLQty("0");
//                                        list.setAdjHQty("0");
//                                        list.setAdjLQty("0");
//                                        Dmodel.add(list);
//                                    }

                                     //int x = TempTransferOutDetailTableAdapter.insertAllTransferOutDetailsData(Dmodel);

                                     new Handler().post(() -> {
                                         int x = TempTransferOutDetailTableAdapter.insertAllTransferOutDetailsDataNew(item_list,res[0][3]);
//                                    ArrayList<BatchArrayList> vanStock_list = new ArrayList<>();
//                                    vanStock_list = TempTrOutBatchTableAdapter.getAllBatchData();
                                         //   TempTrOutBatchTableAdapter.deleteQtyZero();
//                                    int m=0;
//                                    for (m = 0; m < vanStock_list.size(); m++) {
//                                        int Y =TrOutBatchTableAdapter.insertAllBatchData(transferIdG,vanStock_list.get(m).getItemId(),vanStock_list.get(m).getBatch_Code(),vanStock_list.get(m).getBatch_Date(),vanStock_list.get(m).getBatch_Uom(),vanStock_list.get(m).getSysQty(),vanStock_list.get(m).getAdjQty(),vanStock_list.get(m).getLiQty());
//                                    }
                                         if (x>0 ) {
                                             Intent intent = new Intent(this, VanToVanApprovalActivity.class);

                                             intent.putExtra("TransID", res[0][3]);
                                             intent.putExtra("transId", res[0][3]);
                                             intent.putExtra("route_id", route_id);
                                             intent.putExtra("type", "Good");
                                             startActivity(intent);

                                             finish();
                                             if (progressBar.isShowing()){
                                                 progressBar.dismiss();
                                             }
                                         }

                                     });

                                 } else {
                                     RouteTableAdapter.UpdateVatToVanSequence();
                                     saveToDB();
                                     //finish();
                                 }

                             } else {

                                 if (logFile != null) {
                                     logFile.generateHeadLineLog(InsTransferOutTag);
                                     logFile.generateKeyValueLog("Response", res[0][2]);
                                 }
                                 showAlertDialog(res[0][1], res[0][2], getResources().getString(R.string.ok), "", "", null);
                             }
                         }
                     }catch (Exception e) {
                         e.printStackTrace();
                         if (logFile != null) {
                             logFile.generateHeadLineLog("Van to van insertion php : " + Constants.InsTransferOutPHP);
                             logFile.generateKeyValueLog("response", response);
                             logFile.generateKeyValueLog("exception", e.toString());
                         }

                     }
                 }
                 break;
             }
         /*   case InsTransferOutTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    runOnUiThread(() -> {
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                        showAlertDialog(getResources().getString(R.string.Failed),
                                getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                                getResources().getString(R.string.try_again),
                                getResources().getString(R.string.Discard),
                                Constants.InsLoadTransferGoodTag, null);
                    });

                } else {
                    try {
                        runOnUiThread(() -> {
                            if (progressBar.isShowing() && !isFinishing()) {
                                progressBar.dismiss();
                            }
                        });

                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.InsTransferOutJson, Constants.JSON_ARRAY_RESULT);

                        if (res.length > 0 && res[0][1].contains("Success")) {
                            transferIdG = res[0][3];
                            TempTransferOutDetailTableAdapter.deleteStockItemsData();

                            if (LoginSharedPref.getVanToVanApproval().equals("Y")) {
                                rl_button.setVisibility(View.GONE);
                                ItemApprovalStatusTableAdapter.deleteApprovalTable();

                                // Run heavy database insertions in a separate thread
                                new Thread(() -> {
                                    int x = TempTransferOutDetailTableAdapter.insertAllTransferOutDetailsDataNew(item_list, res[0][3]);

                                    runOnUiThread(() -> {
                                        if (x > 0) {
                                            Intent intent = new Intent(this, VanToVanApprovalActivity.class);
                                            intent.putExtra("TransID", res[0][3]);
                                            intent.putExtra("transId", res[0][3]);
                                            intent.putExtra("route_id", route_id);
                                            intent.putExtra("type", "Good");

                                            startActivity(intent);

                                            finish();
                                            new Handler().postDelayed(() -> {
                                                if (progressBar.isShowing()) {
                                                    progressBar.dismiss();
                                                }
                                            }, 500);
                                        }
                                    });
                                }).start();

                            } else {
                                RouteTableAdapter.UpdateVatToVanSequence();
                                saveToDB();
                            }

                        } else {
                            if (logFile != null) {
                                logFile.generateHeadLineLog(InsTransferOutTag);
                                logFile.generateKeyValueLog("Response", res[0][2]);
                            }
                            runOnUiThread(() -> showAlertDialog(res[0][1], res[0][2], getResources().getString(R.string.ok), "", "", null));
                        }

                    } catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("Van to van insertion php : " + Constants.InsTransferOutPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }
                    }
                }
                break;
            }*/

             case TransferOutStatusFlagTag: {
                 if (response.contains(Constants.JSON_NO_DATA)) {
                     if (progressBar.isShowing()&& !isFinishing()) {
                         progressBar.dismiss();
                     }

                 } else {
                     try {
                         String res[][] = CustomVolleyRequest.returnResponse(response, Constants.TransferOutStatusFlagJson, Constants.JSON_ARRAY_RESULT);

                         if (res[0][0].equals(transStatus)) {
                             if (progressBar.isShowing() && !isFinishing()) {
                                 progressBar.dismiss();
                             }
                             cancelTransferOutPhpCall();
                         } else {
                             if (res[0][0].equals("RC")) {
                                 TransferOutHeaderTableAdapter.updateTranOutStatus(res[0][0], transferID);
                                 callTransferOutDetailPhp();
                             } else if (res[0][0].equals("RR")) {
                                 showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.This_transaction_is_rejected_by_the_recipient), getResources().getString(R.string.ok), "", "recipientReject", null);
                             }
                         }
                     }catch (Exception e) {
                         e.printStackTrace();
                         if (logFile != null) {
                             logFile.generateHeadLineLog("vantovan current status php : " + Constants.TransferOutStatusFlagPHP);
                             logFile.generateKeyValueLog("response", response);
                             logFile.generateKeyValueLog("exception", e.toString());
                         }

                     }
                 }
                 break;

             }
             case Constants.TransferOutCancelTag: {
                 if (response.contains(Constants.JSON_NO_DATA)) {
                     if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
                         progressBar.dismiss();
                     }
                     showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                             getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.TransferOutCancelTag, null);
                 } else {
                     try {
                         if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                             progressBar.dismiss();
                         }
                         String res[][] = CustomVolleyRequest.returnResponse(response, Constants.TransferOutCancelJson, Constants.JSON_ARRAY_RESULT);
                         if (res.length > 0) {
                             if (res[0][1].contains("Success")) {
                                 Toast.makeText(this, getResources().getString(R.string.Transfer_out_has_been_canceled_successfully), Toast.LENGTH_SHORT).show();
                                 TransferOutHeaderTableAdapter.updateTranOutStatus("SC", transferID);

                                 finish();
                             } else {
                                 showAlertDialog(res[0][1], res[0][2], getResources().getString(R.string.ok), "", "", null);
                             }
                         }
                     }catch (Exception e) {
                         e.printStackTrace();
                         if (logFile != null) {
                             logFile.generateHeadLineLog("van to van status updation php : " + Constants.TransferOutCancelPHP);
                             logFile.generateKeyValueLog("response", response);
                             logFile.generateKeyValueLog("exception", e.toString());
                         }

                     }
                 }
                 break;
             }
//            case TransferOutTransferDetailTag: {
//                if (response.contains(Constants.JSON_NO_DATA)) {
//                    if (progressBar.isShowing()&& !isFinishing()) {
//                        progressBar.dismiss();
//                    }
//                } else {
//                    try {
//                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.TransferOutTransferDetailJson, Constants.JSON_ARRAY_RESULT);
//                        if (progressBar.isShowing() && !isFinishing()) {
//                            progressBar.dismiss();
//                        }
////                    int prd = Integer.parseInt(res[0][0]);
////                    int confirmHQty = Integer.parseInt(res[0][6]);
////                    int confirmLQty = Integer.parseInt(res[0][8]);
////                    int adjHQty = Integer.parseInt(res[0][9]);
////                    int adjLQty = Integer.parseInt(res[0][10]);
////                    TransferOutDetailTableAdapter.updateConfirmHQty(prd, confirmHQty);
////                    TransferOutDetailTableAdapter.updateConfirmLQty(prd, confirmLQty);
////                    TransferOutDetailTableAdapter.updateAdjHQty(prd, adjHQty);
////                    TransferOutDetailTableAdapter.updateAdjLQty(prd, adjLQty);
//                        for (int i = 0; i < res.length; i++) {
//                            TransferOutDataModel model = new TransferOutDataModel();
//                            model.setItmId(res[i][0]);
//                            if (res[i][6].equals("")) {
//                                model.setConfirmHQty("0");
//                            } else {
//                                model.setConfirmHQty(res[i][6]);
//                            }
//                            if (res[i][8].equals("")) {
//                                model.setConfirmLQty("0");
//                            } else {
//                                model.setConfirmLQty(res[i][8]);
//                            }
//
//                            if (res[i][9].equals("")) {
//                                model.setAdjHQty("0");
//                            } else {
//                                model.setAdjHQty(res[i][9]);
//                            }
//                            if (res[i][10].equals("")) {
//                                model.setAdjLQty("0");
//                            } else {
//                                model.setAdjLQty(res[i][10]);
//                            }
//                            itemListc.add(model);
//                        }
//                        TransferOutDetailTableAdapter.updateTranOutReconfirmQuantities(itemListc);
//                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.This_transaction_is_confirmed_by_the_recipient), getResources().getString(R.string.ok), "", "recipientConfirm", null);
//                    }catch (Exception e) {
//                        e.printStackTrace();
//                        if (logFile != null) {
//                            logFile.generateHeadLineLog("van to van transfer detail php : " + Constants.TransferOutTransferDetailPHP);
//                            logFile.generateKeyValueLog("response", response);
//                            logFile.generateKeyValueLog("exception", e.toString());
//                        }
//
//                    }
//                }
//                break;
//
//            }
             case TransferOutTransferDetailNwTag: {
                 if (response.contains(Constants.JSON_NO_DATA)) {
                     if (progressBar.isShowing()&& !isFinishing()) {
                         progressBar.dismiss();
                     }

                 } else {
                     try {
                         String res[][] = CustomVolleyRequest.returnResponse(response, Constants.TransferOutTransferDetailNwJson, Constants.JSON_ARRAY_RESULT);
                         TrOutBatchTableAdapter.deleteBatchDataByLIHIDAndItemID(transferID,"");


                         ArrayList<TRINBatchArrayList> batchArray = new ArrayList<>();
                         for (int i = 0; i < res.length; i++) {
                             TransferOutDataModel model = new TransferOutDataModel();
                             model.setItmId(res[i][0]);
                             model.setWeighingItem(res[i][14]);
                             if (res[i][6] == null || res[i][6].equals("")) {
                                 model.setConfirmHQty("0");
                                 model.setConfirmHUOM("-");
                             } else {
                                 model.setConfirmHQty(res[i][6]);
                                 model.setConfirmHUOM(res[i][5]);
                             }
                             if (res[i][8] == null || res[i][8].equals("")) {
                                 model.setConfirmLQty("0");
                                 model.setConfirmLUOM("-");
                             } else {
                                 model.setConfirmLQty(res[i][8]);
                                 model.setConfirmLUOM(res[i][7]);
                             }

                             if (res[i][9] == null || res[i][9].equals("")) {
                                 model.setAdjHQty("0");
                                 model.setAdjHUOM("-");
                             } else {
                                 model.setAdjHQty(res[i][9]);
                                 model.setAdjHUOM(res[i][12]);
                             }
                             if (res[i][10] == null || res[i][10].equals("")) {
                                 model.setAdjLQty("0");
                                 model.setAdjLUOM("0");
                             } else {
                                 model.setAdjLQty(res[i][10]);
                                 model.setAdjLUOM(res[i][13]);
                             }
                             item_list.add(model);

                         }
                         TransferOutDetailTableAdapter.updateTranOutReconfirmQuantities(item_list);

                         for (String[] re : res) {
                             //      TrOutBatchTableAdapter.deleteBatchDataByLIHIDAndItemID(transferID,re[0]);
                             String batchJson = "{\"VanToVanBatch\":" + re[11] + "}";
                             String[][] resNew = CustomVolleyRequest.returnResponse(batchJson, Constants.vanToVanTransferCompletedDetailBatchNwJson,
                                     Constants.JSON_ARRAY_BATCH_DETAIL_VAN);
//                        if (resNew.length > 0){
                             for (int k = 0; k < resNew.length; k++) {
                                 TRINBatchArrayList list1 = new TRINBatchArrayList();
                                 list1.setDln_id(transferID);
                                 list1.setItemId(re[0]);
                                 list1.setBatchId(resNew[k][7]);
                                 list1.setBatchNumber(resNew[k][0]);
                                 list1.setBatch_Date(resNew[k][1]);
                                 list1.setBatch_Uom(resNew[k][2]);

                                 list1.setSysQty(resNew[k][3]);

                                 if (resNew[k][4].equals(""))
                                     list1.setAdjQty("0");
                                 else
                                     list1.setAdjQty(resNew[k][4]);

                                 if (resNew[k][5].equals("") || resNew[k][5].equals("0"))
                                     list1.setLiQty(resNew[k][3]);
                                 else
                                     list1.setLiQty(resNew[k][5]);
                                 TrOutBatchTableAdapter.update_BatchdataRC(resNew[k][6], resNew[k][0], resNew[k][4], resNew[k][5], transferID, resNew[k][3],resNew[k][1],resNew[k][2]);


                                 batchArray.add(list1);


                             }
                             if (progressBar.isShowing()&& !isFinishing()) {
                                 progressBar.dismiss();
                             }
                         }
                     }catch (Exception e) {
                         e.printStackTrace();
                         if (logFile != null) {
                             logFile.generateHeadLineLog("van to van detail " + Constants.TransferOutTransferDetailNwPHP);
                             logFile.generateKeyValueLog("response", response);
                             logFile.generateKeyValueLog("exception", e.toString());
                         }

                     }


                 }

             }
             break;
             case  GetVanToVanApprovalHeaderStatusTag: {
                 if (response.contains(Constants.JSON_NO_DATA)) {
                     if (progressBar.isShowing()&& !isFinishing()) {
                         progressBar.dismiss();
                     }
                 } else {

                     try {
                         String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetVanToVanApprovalHeaderStatusJson, Constants.JSON_ARRAY_RESULT);
                         if (res.length > 0) {
//                    if(res[0][0].equals("P")){
//                        tv_status.setText("Pending");
//                    }
//                    else {
                             if (res[0][0].equals("A")) {
                                 btnProceed.setVisibility(View.INVISIBLE);
                                 tv_status.setText(getResources().getString(R.string.action_taken));

                                 getApprovalItemLevelStatus();
                                 rl_refresh.setVisibility(View.GONE);
                             } else {
                                 tv_status.setText(getResources().getString(R.string.pending));
                                 btnProceed.setVisibility(View.INVISIBLE);

                             }
//                    }


                         }
                         if (progressBar.isShowing() && !isFinishing()) {
                             progressBar.dismiss();
                         }
                     }catch (Exception e) {
                         e.printStackTrace();
                         if (logFile != null) {
                             logFile.generateHeadLineLog("vantovan transfer approval header status php : " + Constants.GetVanToVanApprovalHeaderStatusPHP);
                             logFile.generateKeyValueLog("response", response);
                             logFile.generateKeyValueLog("exception", e.toString());
                         }

                     }

                 }
                 break;
             }
             case  GetVanToVanApprovalDetailStatusTag : {
                 if (response.contains(Constants.JSON_NO_DATA)) {
                     progressBar.dismiss();
                     //getConfirmData();
                 } else {
                     try {
                         String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetVanToVanApprovalDetailStatusJson, Constants.JSON_ARRAY_RESULT);
                         if (res.length > 0) {

                             ArrayList<ApprovalStatusList> approvalList = new ArrayList<>();
                             for (int i = 0; i < res.length; i++) {
                                 ApprovalStatusList model = new ApprovalStatusList();
                                 model.setStatus(res[i][0]);
                                 model.setlQty(res[i][2]);
                                 model.sethQty(res[i][1]);
                                 model.setItemId(res[i][3]);
                                 //  model.setInvoiceNo(res[i][3]);

                                 approvalList.add(model);

                             }
                             ItemApprovalStatusTableAdapter.insertAllApprovalDataVantovan(approvalList);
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
                     }catch (Exception e) {
                         e.printStackTrace();
                         if (logFile != null) {
                             logFile.generateHeadLineLog("vantovan approval detail status php : " + Constants.GetVanToVanApprovalDetailStatusPHP);
                             logFile.generateKeyValueLog("response", response);
                             logFile.generateKeyValueLog("exception", e.toString());
                         }

                     }


                 }break;
             }

             default:
                 break;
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
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
       try{
        switch (String.valueOf(tag)) {
            case InsTransferOutTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "", null);
                if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
                    progressBar.dismiss();
                }
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.InsTransferOutPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
            }
            break;

            case Constants.TransferOutStatusFlagTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "", null);
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.TransferOutStatusFlagPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
                    progressBar.dismiss();
                }
            }
            break;
            
            case Constants.TransferOutCancelTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "", null);
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.TransferOutCancelPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
                    progressBar.dismiss();
                }
            }
            break;

            case Constants.TransferOutTransferDetailTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "", null);
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.TransferOutTransferDetailPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                if (progressBar != null && progressBar.isShowing()&& !isFinishing()) {
                    progressBar.dismiss();
                }
            }
            break;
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
    public void OpenPopup(int pos, int index) {
        if (page.equals("addNew")) {
            if (!item_list.get(index).getSpec().equals("Y") && !item_list.get(index).getSpec().equals("S")) {
                TransferOutFragment dialog = new TransferOutFragment();
                Bundle bundle = new Bundle();
                bundle.putString("ItemCode", item_list.get(index).getItemCode());
                bundle.putString("ItemID", item_list.get(index).getItmId());
                bundle.putString("ItemName", item_list.get(index).getItemName());
                bundle.putString("currHQty", item_list.get(index).getCurrStkHUomQty());
                bundle.putString("currLQty", item_list.get(index).getCurrStkLUomQty());
                bundle.putString("currHUom", item_list.get(index).getCurrStkHUom());
                bundle.putString("currLUom", item_list.get(index).getCurrStkLUom());
                if (item_list.get(index).getWeighingItem().equals("Y")){
                bundle.putString("trnOutHQty", String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",(Double.parseDouble(item_list.get(index).getTrnOutHUomQty()))));
                bundle.putString("trnOutLQty", String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getweighing_decimalcount()+"f",(Double.parseDouble(item_list.get(index).getTrnOutLUomQty()))));
                }
                else{
                bundle.putString("trnOutHQty", item_list.get(index).getTrnOutHUomQty());
                bundle.putString("trnOutLQty", item_list.get(index).getTrnOutLUomQty());}
                bundle.putString("trnOutHUom", item_list.get(index).getTrnOutHUom());
                bundle.putString("trnOutLUom", item_list.get(index).getTrnOutLUom());
                bundle.putString("balHQty", item_list.get(index).getBalHUomQty());
                bundle.putString("balLQty", item_list.get(index).getBalLUomQty());
                bundle.putString("balHUom", item_list.get(index).getBalHUom());
                bundle.putString("balLUom", item_list.get(index).getBalLUom());
                bundle.putString("index", String.valueOf(index));
                bundle.putString("pos", String.valueOf(pos));
                bundle.putString("WeighingItem", item_list.get(index).getWeighingItem());
                dialog.setArguments(bundle);
                dialog.show(getSupportFragmentManager(), "AddItemDetail");
            }
            else if (item_list.get(index).getSpec().equals("Y")){
                Intent intent = new Intent(this, TransferOutBatchActivity.class);
                intent.putExtra("page", "addNew");

                intent.putExtra("ItemCode", item_list.get(index).getItemCode());
                intent.putExtra("ItemID", item_list.get(index).getItmId());
                intent.putExtra("ItemName", item_list.get(index).getItemName());
                intent.putExtra("currHQty", item_list.get(index).getCurrStkHUomQty());
                intent.putExtra("currLQty", item_list.get(index).getCurrStkLUomQty());
                intent.putExtra("currHUom", item_list.get(index).getCurrStkHUom());
                intent.putExtra("currLUom", item_list.get(index).getCurrStkLUom());
                intent.putExtra("trnOutHQty", item_list.get(index).getTrnOutHUomQty());
                intent.putExtra("trnOutLQty", item_list.get(index).getTrnOutLUomQty());
                intent.putExtra("trnOutHUom", item_list.get(index).getTrnOutHUom());
                intent.putExtra("trnOutLUom", item_list.get(index).getTrnOutLUom());
                intent.putExtra("balHQty", item_list.get(index).getBalHUomQty());
                intent.putExtra("balLQty", item_list.get(index).getBalLUomQty());
                intent.putExtra("balHUom", item_list.get(index).getBalHUom());
                intent.putExtra("balLUom", item_list.get(index).getBalLUom());
                intent.putExtra("index", String.valueOf(index));
                intent.putExtra("WeighingItem", item_list.get(index).getWeighingItem());
                intent.putExtra("transferID","");
                intent.putExtra("transDate", "");
                intent.putExtra("transStatus","");
                intent.putExtra("routeName","");
              //  startActivity(intent);

                startActivityForResult(intent,1);
            }
            else if (item_list.get(index).getSpec().equals("S")){
                Intent intent = new Intent(this, TransferOutSerialActivity.class);
                intent.putExtra("page", "addNew");

                intent.putExtra("ItemCode", item_list.get(index).getItemCode());
                intent.putExtra("ItemID", item_list.get(index).getItmId());
                intent.putExtra("ItemName", item_list.get(index).getItemName());
                intent.putExtra("currHQty", item_list.get(index).getCurrStkHUomQty());
                intent.putExtra("currLQty", item_list.get(index).getCurrStkLUomQty());
                intent.putExtra("currHUom", item_list.get(index).getCurrStkHUom());
                intent.putExtra("currLUom", item_list.get(index).getCurrStkLUom());
                intent.putExtra("trnOutHQty", item_list.get(index).getTrnOutHUomQty());
                intent.putExtra("trnOutLQty", item_list.get(index).getTrnOutLUomQty());
                intent.putExtra("trnOutHUom", item_list.get(index).getTrnOutHUom());
                intent.putExtra("trnOutLUom", item_list.get(index).getTrnOutLUom());
                intent.putExtra("balHQty", item_list.get(index).getBalHUomQty());
                intent.putExtra("balLQty", item_list.get(index).getBalLUomQty());
                intent.putExtra("balHUom", item_list.get(index).getBalHUom());
                intent.putExtra("balLUom", item_list.get(index).getBalLUom());
                intent.putExtra("index", String.valueOf(index));
                intent.putExtra("WeighingItem", item_list.get(index).getWeighingItem());
                intent.putExtra("transferID","");
                intent.putExtra("transDate", "");
                intent.putExtra("transStatus","");
                intent.putExtra("routeName","");
              //  startActivity(intent);

                startActivityForResult(intent,1);
            }
        } else {
            if (item_list.get(index).getSpec().equals("Y")){
                Intent intent = new Intent(this, TransferOutBatchActivity.class);
            intent.putExtra("page", "addNew");

            intent.putExtra("ItemCode", item_list.get(index).getItemCode());
            intent.putExtra("ItemID", item_list.get(index).getItmId());
            intent.putExtra("ItemName", item_list.get(index).getItemName());
            intent.putExtra("currHQty", item_list.get(index).getTrnOutHUomQty());
            intent.putExtra("currLQty", item_list.get(index).getTrnOutLUomQty());
            intent.putExtra("currHUom", item_list.get(index).getTrnOutHUom());
            intent.putExtra("currLUom", item_list.get(index).getTrnOutLUom());
            intent.putExtra("trnOutHQty", item_list.get(index).getTrnOutHUomQty());
            intent.putExtra("trnOutLQty", item_list.get(index).getTrnOutLUomQty());
            intent.putExtra("trnOutHUom", item_list.get(index).getTrnOutHUom());
            intent.putExtra("trnOutLUom", item_list.get(index).getTrnOutLUom());
            intent.putExtra("balHQty", item_list.get(index).getBalHUomQty());
            intent.putExtra("balLQty", item_list.get(index).getBalLUomQty());
            intent.putExtra("balHUom", item_list.get(index).getBalHUom());
            intent.putExtra("balLUom", item_list.get(index).getBalLUom());
                intent.putExtra("WeighingItem", item_list.get(index).getWeighingItem());
            intent.putExtra("index", String.valueOf(index));
            intent.putExtra("transferID", transferID);
            intent.putExtra("transDate", "");
            intent.putExtra("transStatus", transStatus);
            intent.putExtra("routeName", "");
            //  startActivity(intent);

            startActivityForResult(intent, 1);
        }else if (item_list.get(index).getSpec().equals("S")){
                Intent intent = new Intent(this, TransferOutSerialActivity.class);
            intent.putExtra("page", "addNew");

            intent.putExtra("ItemCode", item_list.get(index).getItemCode());
            intent.putExtra("ItemID", item_list.get(index).getItmId());
            intent.putExtra("ItemName", item_list.get(index).getItemName());
//            intent.putExtra("currHQty", item_list.get(index).getCurrStkHUomQty());
//            intent.putExtra("currLQty", item_list.get(index).getCurrStkLUomQty());
//            intent.putExtra("currHUom", item_list.get(index).getCurrStkHUom());
//            intent.putExtra("currLUom", item_list.get(index).getCurrStkLUom());
                intent.putExtra("currHQty", item_list.get(index).getTrnOutHUomQty());
                intent.putExtra("currLQty", item_list.get(index).getTrnOutLUomQty());
                intent.putExtra("currHUom", item_list.get(index).getTrnOutHUom());
                intent.putExtra("currLUom", item_list.get(index).getTrnOutLUom());
            intent.putExtra("trnOutHQty", item_list.get(index).getTrnOutHUomQty());
            intent.putExtra("trnOutLQty", item_list.get(index).getTrnOutLUomQty());
            intent.putExtra("trnOutHUom", item_list.get(index).getTrnOutHUom());
            intent.putExtra("trnOutLUom", item_list.get(index).getTrnOutLUom());
            intent.putExtra("balHQty", item_list.get(index).getBalHUomQty());
            intent.putExtra("balLQty", item_list.get(index).getBalLUomQty());
            intent.putExtra("balHUom", item_list.get(index).getBalHUom());
            intent.putExtra("balLUom", item_list.get(index).getBalLUom());
                intent.putExtra("WeighingItem", item_list.get(index).getWeighingItem());
            intent.putExtra("index", String.valueOf(index));
            intent.putExtra("transferID", transferID);
            intent.putExtra("transDate", "");
            intent.putExtra("transStatus", transStatus);
            intent.putExtra("routeName", "");
            //  startActivity(intent);

            startActivityForResult(intent, 1);
        }
        }

    }

    @Override
    public void confirm(String tranHUom, String tranLUom, String tranLHQty, String tranLQty, String balHUom, String balLUom, String balHQty, String balLQty, int pos, int index, String extra) {
        item_list.get(index).setTrnOutHUom(tranHUom);
        item_list.get(index).setTrnOutLUom(tranLUom);
        item_list.get(index).setTrnOutHUomQty(tranLHQty);
        item_list.get(index).setTrnOutLUomQty(tranLQty);
        item_list.get(index).setBalHUom(balHUom);
        item_list.get(index).setBalLUom(balLUom);
        item_list.get(index).setBalHUomQty(balHQty);
        item_list.get(index).setBalLUomQty(balLQty);

        transferOutAdapters.notifyItemChanged(pos);
        setCategorySpinner();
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
                confirm(Huom,Luom,HuomVal,LuomVal,AdjHuom,AdjLuom,AdjHuomVal,AdjLuomVal,Integer.parseInt(Index),Integer.parseInt(Index),"");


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
    }