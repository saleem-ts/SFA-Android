package com.product.sfa.inventory.loadout.returnemptybottle;

import static com.product.sfa.utils.MyApplication.URLNEW;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.loadtransfer.LoadTransferReturnemptybottle.EmptyBottleReturnDataModel;
import com.product.sfa.inventory.vanstock.goodstock.VanGoodStockArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.adapter.ReturnEmptyBottleLoadTransfer;
import com.product.sfa.utils.sqlite.adapter.ReturnEmptyBottleStockTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class EmptyBottleReturnNewActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack,
        CustomAlertDialog.OnAlertButtonClickListeners{
    View inventView;
    RelativeLayout rl1;
    ImageView ivmenu,ivcalender,ivClear;
    TextView tvTitle,tvNodata;
    EditText etSearch;
    private ArrayList<EmptyBottleReturnDataModel> ret_list = new ArrayList<>();
    private EmptyBottleReturnNewAdapter emptyBotlleReturnAdapter;
    Button btDone;
    RelativeLayout rlFilter,rlFilterDetail,rl_clear;
    LinearLayout ll_cancel;

    TextView tvItemCode,tvItemName,tvType,tvLocation,tvHUom,tvLUom,tvLUomVal,tvItemDesc,tvNoData;
    RecyclerView rvItems;
    ProgressBar progressBar;
    private LogFile logFile;
    String TransID;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
//        try{
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lo_empty_bottle_return_new);
        ReturnEmptyBottleStockTableAdapter.init(this);
        ReturnEmptyBottleLoadTransfer.init(this);
        getIntentValues();
        cast();
        initValuesToViews();
        initItemsRecylerView();
        getItemData();
        updateTotal();
        listner();
//        } catch (Exception ex) {
//            ex.printStackTrace();
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//        }
    }

    private void listner() {
        rl1.setOnClickListener(view -> {
            finish();
        });
        btDone.setOnClickListener(view -> {
            showAlertDialog("", getResources().getString(R.string.Do_you_want_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "Confirm", null);
        });
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                if (etSearch.getText().length() > 0) {
                    rl_clear.setVisibility(View.VISIBLE);
                } else {
                    rl_clear.setVisibility(View.INVISIBLE);
                }
            }

            @Override
            public void afterTextChanged(Editable editable) {
                emptyBotlleReturnAdapter.updateList(filter(editable.toString().toLowerCase()));
                if (etSearch.getText().length() > 0) {
                    rl_clear.setVisibility(View.VISIBLE);
                } else {
                    rl_clear.setVisibility(View.INVISIBLE);
                }
            }

        });
        rl_clear.setOnClickListener(view -> {
            etSearch.setText("");
        });
//        rlFilter.setOnClickListener(view -> {
//            if (rlFilterDetail.getVisibility() == View.VISIBLE) {
//                rlFilterDetail.setVisibility(View.GONE);
//            } else {
//                rlFilterDetail.setVisibility(View.VISIBLE);
//            }
//        });
//        ll_cancel.setOnClickListener(view -> {
//            rlFilterDetail.setVisibility(View.GONE);
//        });



    }
    public ArrayList<EmptyBottleReturnDataModel> filter(String searchKey) {
        ArrayList<EmptyBottleReturnDataModel> list = new ArrayList<>();
        for (int i = 0; i < ret_list.size(); i++) {
            EmptyBottleReturnDataModel model = ret_list.get(i);
            if (model.getItemname().toLowerCase().contains(searchKey) || model.getItemID().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }
    private void updateTotal() {
    }

    private void getItemData() {
        ArrayList<EmptyBottleReturnDataModel> model = ReturnEmptyBottleStockTableAdapter.getAllRetDataLoad();
        for (int i = 0; i < model.size(); i++) {
            EmptyBottleReturnDataModel data = new EmptyBottleReturnDataModel();
            data.setItemCode(model.get(i).getItemCode());
            data.setItemID(model.get(i).getItemID());
            data.setReturn_qty(model.get(i).getReturn_qty());
            data.setReturn_qty_du(model.get(i).getReturn_qty_du());
            data.setItemname(model.get(i).getItemname());

            ret_list.add(data);
        }
        emptyBotlleReturnAdapter.notifyDataSetChanged();  // Notify adapter of data change

    }

    private void initItemsRecylerView() {
        rvItems = findViewById(R.id.rv_items_load_request_details);
        setCustomerLayoutManager();
        emptyBotlleReturnAdapter = new EmptyBottleReturnNewAdapter(this, ret_list);
        rvItems.setAdapter(emptyBotlleReturnAdapter);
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

    private void initValuesToViews() {
        tvTitle.setText(getResources().getString(R.string.load_out_empty_bottles));
        ivcalender.setVisibility(View.GONE);
        ivmenu.setVisibility(View.GONE);
        rlFilterDetail.setVisibility(View.GONE);


    }

    private void cast() {

//        try{
        progressBar = new ProgressBar(this);
        inventView = findViewById(R.id.abl_customer_selection);
        rl1 = inventView.findViewById(R.id.rl_back);
        tvTitle = inventView.findViewById(R.id.tv_activity_title);
        btDone = findViewById(R.id.btn_proceed_return_detail);
            ivmenu = inventView.findViewById(R.id.iv_menu);
            ivcalender = inventView.findViewById(R.id.iv_calender);
            etSearch = findViewById(R.id.et_search_lo_empty_bottle);
            ivClear = findViewById(R.id.iv_clear_lo_empty_bottle);
        rl_clear = findViewById(R.id.rl_clear);
            tvNoData = findViewById(R.id.tv_nodata_lo_empty_bottle);
            rlFilter = findViewById(R.id.rl_filter);
            rlFilterDetail = findViewById(R.id.rl_filtering_section);
            ll_cancel = findViewById(R.id.ll_cancel);

            if (logFile == null)
            logFile = new LogFile(this);
//        } catch (Exception ex) {
//            ex.printStackTrace();
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//        }
    }

    private void getIntentValues() {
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
//        try{
        if (String.valueOf(tag).equals("Confirm")) {
            //    if (StartEndDayProcessSharedPref.getRot_EnableInvReconfApproval().equals("Y"))
            insertEmptybottleReturnLt();

            SharedPreferences preferences = getSharedPreferences("AppPrefs", MODE_PRIVATE);
            SharedPreferences.Editor editor = preferences.edit();
            editor.putBoolean("isConfirmed", true);
            editor.apply();
            for (int i = 0; i < ret_list.size(); i++) {

                ReturnEmptyBottleLoadTransfer.insertAllDetailsDataLoadOut(ret_list);
            }

        }
//        } catch (Exception ex) {
//            ex.printStackTrace();
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//        }
    }

    private void insertEmptybottleReturnLt() {
//        try{
        TransID = "LOC-" + DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS);
        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URLNEW+ Constants.InsLoadoutEmptyBottlesPHP)
                .setTag(Constants.InsLoadoutEmptyBottlesTAG)
                .setKeys(Constants.InsLoadoutEmptyBottlesKey)
                .setValues(new String[]{LoginSharedPref.getRouteId(),LoginSharedPref.getUsrId(), StartEndDayProcessSharedPref.getUdpId(),ReturnItemJson(),LoginSharedPref.getRotCompanyCode(),TransID})
                .setListener(this)
                .setLogfile(true)
                .setFullResponsePrint(true)
                .start();
//        } catch (Exception ex) {
//            ex.printStackTrace();
//            StackTraceElement element = ex.getStackTrace()[0];
//            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
//            String fullMessage = String.valueOf(ex) + "\n" + location;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//        }
    }

    private String ReturnItemJson() {
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i <ret_list.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("itmID", ret_list.get(i).getItemCode());
                obj.put("Qty", ret_list.get(i).getReturn_qty_du());
                obj.put("OffloadQty", ret_list.get(i).getReturn_qty());
                obj.put("AdjQty", ret_list.get(i).getBal_Qty());


            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        Loggable.d("TransferOutItemsJson: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {

       try{
        switch (String.valueOf(tag)) {
            case Constants.InsLoadoutEmptyBottlesTAG: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }


                    showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                            getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.InsLoadoutEmptyBottlesTAG, null);
                } else {
                    try {
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.InsLoadoutEmptyBottlesJSON, Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {


                            if (res[0][0].equals("1")) {
                                finish();
                            }
                            //   finish();

                            else {

                                showAlertDialog(res[0][1], res[0][2], getResources().getString(R.string.ok), "", "", null);
                            }
                        }
                    }catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.InsLoadoutEmptyBottlesPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
                break;
            }
        }  } catch (Exception ex) {
           ex.printStackTrace();
           StackTraceElement element = ex.getStackTrace()[0];
           String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
           String fullMessage = String.valueOf(ex) + "\n" + location;
           showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
       }

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case Constants.InsLoadoutEmptyBottlesTAG: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "", null);
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.InsLoadoutEmptyBottlesPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }
            }
            break;
        }

    }
}