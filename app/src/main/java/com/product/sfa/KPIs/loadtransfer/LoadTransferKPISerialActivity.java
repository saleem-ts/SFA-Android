package com.product.sfa.KPIs.loadtransfer;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.inventory.loadtransfer.batch.LoadTransferBatchDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.LoadTransferDetailKpiTag;

public class LoadTransferKPISerialActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners{
    View inventView;
    RelativeLayout rl1,rlReason;
    ImageView ivReason;
    TextView tvTitle,tvNodata,tvTotal,tvHUomName,tvHUomQty,tvLowerUomName,tvLuomQty;
    private ArrayList<LoadTransferBatchDataModel> batch_list = new ArrayList<>();
    private LoadTransferKPISerialAdapter loadTransferDetailBatchAdapter;
    Button btDone;
    TextView tvItemCode,tvItemName,tvHUom,tvLUom,tvLUomVal,tvItemDesc;
    String itemid,itemcode,itemname,ltd_lth_ID;
    ProgressBar progressBar;
    private RecyclerView rvItems;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_load_transfer_kpiserial);
        getIntentvalue();
        cast();
        initvaluestoview();
        batchrecyclerview();
        getItemdata();
        listeners();
    }
    private void listeners() {
        rl1.setOnClickListener(view -> {
            finish();
        });
    }

    private void getItemdata() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.LoadTransferDetailKpiPHP)
                    .setKeys(Constants.LoadTransferDetailKpiRequestKeys)
                    .setValues(new String[]{ltd_lth_ID, LoginSharedPref.getRouteId()})
                    .setTag(LoadTransferDetailKpiTag)
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", "");
        }

    }

    private void batchrecyclerview() {
        rvItems = findViewById(R.id.rv_items);
        setCustomerLayoutManager();
        loadTransferDetailBatchAdapter = new LoadTransferKPISerialAdapter(this, batch_list);
        rvItems.setAdapter(loadTransferDetailBatchAdapter);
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

    private void initvaluestoview() {
        tvItemCode.setText(itemcode);
        tvItemName.setText(itemname);
        tvTitle.setText(getResources().getString(R.string.load_transfer_item_detail));

    }

    private void cast() {
        inventView = findViewById(R.id.abl_customer_selection);
        rl1 = inventView.findViewById(R.id.rl_title);
        tvTitle = inventView.findViewById(R.id.tv_activity_title);
        tvNodata = findViewById(R.id.tv_nodata_cc_prd_list);
        tvTotal = findViewById(R.id.tv_total_load_qty_Uom_count);
        tvHUom = findViewById(R.id.tv_total_load_qty_Uom);
        tvLUom = findViewById(R.id.tv_total_load_qty_Uom1);
        tvLUomVal = findViewById(R.id.tv_total_load_qty_Uom_count1);
        tvItemCode = findViewById(R.id.tv_item_code_loadin_details_batch);
        tvItemName = findViewById(R.id.tv_item_name_load_in_details_adapter);
        tvItemDesc = findViewById(R.id.tv_item_desc_load_in_details_adapter);
        tvHUomName = findViewById(R.id.tv_higher_uom_name_batch);
        tvLowerUomName = findViewById(R.id.tv_lower_uom_name_batch);
        tvHUomQty = findViewById(R.id.tv_higher_uom_qty_name_batch);
        tvLuomQty = findViewById(R.id.tv_lower_uom_qty_name_batch);
        progressBar=new ProgressBar(this);

    }

    private void getIntentvalue() {
        if (getIntent().hasExtra("ltd_lth_ID")) {
            ltd_lth_ID = getIntent().getStringExtra("ltd_lth_ID");
            itemid = getIntent().getStringExtra("ItemId");
            itemcode = getIntent().getStringExtra("ItemCode");
            itemname = getIntent().getStringExtra("ItemName");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_ID_has_been_send_via_intent));
        }
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (String.valueOf(tag).equals(LoadTransferDetailKpiTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }
                tvNodata.setVisibility(View.VISIBLE);
            } else {
                tvNodata.setVisibility(View.GONE);

                try {
                    JSONObject jsonObj = new JSONObject(response);
                    JSONArray resultArray = jsonObj.getJSONArray("result");

                    batch_list.clear();

                    for (int i = 0; i < resultArray.length(); i++) {
                        JSONObject productObj = resultArray.getJSONObject(i);

                        // This is the correct key to compare itemid with
                        String ltd_prd_ID = productObj.getString("ltd_prd_ID");

                        if (ltd_prd_ID.equals(itemid)) {
                            JSONArray batchSerialArray = productObj.getJSONArray("BatchSerial");

                            for (int j = 0; j < batchSerialArray.length(); j++) {
                                JSONObject batchObj = batchSerialArray.getJSONObject(j);

                                LoadTransferBatchDataModel model = new LoadTransferBatchDataModel();

                                model.setBatch_no(batchObj.getString("ltb_BatchNum"));           // Batch number
                                model.setBatchqty(batchObj.getString("ltb_BatchQty"));            // Batch quantity
                                model.setBatch_date(batchObj.getString("CreatedDate"));           // Created date
                                model.setBatch_uom(productObj.getString("ltd_OffloadHUOM"));      // Unit of measure

                                batch_list.add(model);
                            }

                            break; // Found the product, no need to continue
                        }
                    }

                    loadTransferDetailBatchAdapter.notifyDataSetChanged();

                } catch (JSONException e) {
                    e.printStackTrace();
                    tvNodata.setVisibility(View.VISIBLE);
                    batch_list.clear();
                    loadTransferDetailBatchAdapter.notifyDataSetChanged();
                }
            }
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }
}