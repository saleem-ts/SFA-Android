package com.product.sfa.inventory.loadtransfer.LoadTransferReturnemptybottle;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.ReturnEmptyBottleLoadTransfer;
import com.product.sfa.utils.sqlite.adapter.ReturnEmptyBottleStockTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.net.URL;
import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.InsLoadTransferEmptyBottlesTAG;

public class EmptyBottleReturnActivityLT extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack,
        CustomAlertDialog.OnAlertButtonClickListeners{
    View inventView;
    RelativeLayout rl1;
    ImageView ivReason;
    TextView tvTitle,tvNodata;
    private ArrayList<EmptyBottleReturnDataModel> ret_list = new ArrayList<>();
    private EmptyBotlleReturnAdapterLT emptyBotlleReturnAdapterLT;
    private EmptyBotlleReturnAdapterLTHeader emptyBotlleReturnAdapterLTHeader;
    Button btDone;
   RecyclerView rvItems;
    TextView tvItemCode,tvItemName,tvType,tvLocation,tvHUom,tvLUom,tvLUomVal,tvItemDesc;
    String ItemName ,itemID,Index;
    String[] ItemCode={"PR72635","PR72635"};
    ProgressBar progressBar;
    private LogFile logFile;

    String isPage,Id;
    String bal_qty,sys_qty,ret_qty;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_empty_bottle_return);
        ReturnEmptyBottleStockTableAdapter.init(this);
        ReturnEmptyBottleLoadTransfer.init(this);
//        ReturnEmptyBottleStockTableAdapter.insertManualData();
        getIntentValues();
        cast();
        initValuesToViews();
        initItemsRecylerView();
        getConfirmData();
//        updateTotal();
        listner();
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }




    private void listner() {
        try{
        rl1.setOnClickListener(view -> {
            finish();
        });
        btDone.setOnClickListener(view -> {
            for (int i = 0; i < ret_list.size(); i++) {

                ReturnEmptyBottleLoadTransfer.update_Total_qty(itemID ,ret_list.get(i).getReturn_qty(),ret_list.get(i).getBal_Qty());
            }
            updateTotal();
            Intent intent = new Intent();
            intent.putExtra("pcval",sys_qty);
            intent.putExtra("bal_qty", bal_qty);
            intent.putExtra("ret_qty", ret_qty);
            intent.putExtra("index", Index);
            setResult(Activity.RESULT_OK, intent);
            finish();



        });

        } catch (Exception ex) {
            ex.printStackTrace();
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

    private void updateTotal() {
        try{
        for (int i = 0; i < ret_list.size(); i++) {
            bal_qty = ret_list.get(i).getBal_Qty();
            sys_qty = ret_list.get(i).getReturn_qty_du();
            ret_qty = ret_list.get(i).getReturn_qty();
//            expvanH = expvanH + Integer.parseInt(ExpVanStkHQty);
//            expvanL = expvanL + Integer.parseInt(ExpVanStkLQty);
//            curreh = curreh + Integer.parseInt(curntUomHQty);
//            currel = currel + Integer.parseInt(curntUomLQty);
        } } catch (Exception ex) {
                ex.printStackTrace();
            }

    }





    private void getConfirmData() {
        try{
        ArrayList<EmptyBottleReturnDataModel> model = ReturnEmptyBottleLoadTransfer.getAllRetData(itemID);
        for (int i = 0; i < model.size(); i++) {
            EmptyBottleReturnDataModel data = new EmptyBottleReturnDataModel();
            data.setItemCode(model.get(i).getItemCode());
            data.setItemID(model.get(i).getItemID());
            data.setReturn_qty(model.get(i).getReturn_qty());
            data.setReturn_qty_du(model.get(i).getReturn_qty_du());
            data.setItemname(model.get(i).getItemname());
            data.setBal_Qty(model.get(i).getBal_Qty());
            data.setSys_qty(model.get(i).getSys_qty());

            ret_list.add(data);
        }
        emptyBotlleReturnAdapterLT.notifyDataSetChanged();  // Notify adapter of data change
        } catch (Exception ex) {
            ex.printStackTrace();
        }

    }



    private void initItemsRecylerView() {
        rvItems = findViewById(R.id.rv_items_inv_reconfirmation);
        setCustomerLayoutManager();
        emptyBotlleReturnAdapterLT = new EmptyBotlleReturnAdapterLT(this, ret_list);
        rvItems.setAdapter(emptyBotlleReturnAdapterLT);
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
        tvTitle.setText(getResources().getString(R.string.load_transfer_empty_bottles));

    }

    private void cast() {
        try{
        progressBar = new ProgressBar(this);
        inventView = findViewById(R.id.abl_customer_selection);
        rl1 = inventView.findViewById(R.id.rl_back);
        tvTitle = inventView.findViewById(R.id.tv_activity_title);
        tvNodata = findViewById(R.id.tv_nodata_inv_reconfirmation);
        btDone = findViewById(R.id.btn_proceed_return_detail);

        if (logFile == null)
            logFile = new LogFile(this);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void getIntentValues() {
        try{
        if (getIntent().hasExtra("itemId")) {
            itemID = getIntent().getStringExtra("itemId");
            ItemName = getIntent().getStringExtra("itemname");
            Index = getIntent().getStringExtra("index");

        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("Confirm")) {
            //    if (StartEndDayProcessSharedPref.getRot_EnableInvReconfApproval().equals("Y"))
            insertEmptybottleReturnLt();
            for (int i = 0; i < ret_list.size(); i++) {

                ReturnEmptyBottleStockTableAdapter.update_Total_qty(ret_list.get(i).getItemCode(), ret_list.get(i).getReturn_qty(),ret_list.get(i).getBal_Qty());

            }

        }

    }

    private void insertEmptybottleReturnLt() {
        new CustomVolleyRequest.Builder()
                .with(this)

                .setUrl(URLNEW+Constants.InsLoadTransferEmptyBottlesPHP)
                .setTag(Constants.InsLoadTransferEmptyBottlesTAG)
                .setKeys(Constants.InsLoadTransferEmptyBottlesKey)
                .setValues(new String[]{LoginSharedPref.getRouteId(),LoginSharedPref.getUsrId(),StartEndDayProcessSharedPref.getUdpId(),ReturnItemJson(),LoginSharedPref.getRotCompanyCode()})
                .setListener(this)
                .setLogfile(true)
                .setFullResponsePrint(true)
                .start();
    }

    private String ReturnItemJson() {

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i <ret_list.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("itmID", ret_list.get(i).getItemCode());
                obj.put("Qty", ret_list.get(i).getBal_Qty());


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
        switch (String.valueOf(tag)) {
            case Constants.InsLoadTransferEmptyBottlesTAG: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()&& !isFinishing()) {
                        progressBar.dismiss();
                    }
                    showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                            getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.InsLoadTransferEmptyBottlesTAG, null);
                } else {
                    try {
                        if (progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.InsLoadTransferEmptyBottlesJSON, Constants.JSON_ARRAY_RESULT);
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
                            logFile.generateHeadLineLog("Load transfer empty bottle insertion php : " + Constants.InsLoadTransferEmptyBottlesPHP);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }
                break;
            }
        }

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if(tag == InsLoadTransferEmptyBottlesTAG) {
            if (progressBar.isShowing()&& !isFinishing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.InsLoadTransferEmptyBottlesPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
        }
    }
}