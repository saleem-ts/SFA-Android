package com.product.sfa.revertrequests;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.CustomerCreditLimitApprovalFragment;
import com.product.sfa.HomeActivity;
import com.product.sfa.R;
import com.product.sfa.SettingsActivity;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadin.batch.LoadInBatchTableAdapter;
import com.product.sfa.inventory.loadin.loadindetails.LoadInDetailsArrayList;
import com.product.sfa.inventory.loadout.batch.TempLoadOutBatchTableAdapter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.EndDayDialogFragment;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.BadStockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BadStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutBadDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutBadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.PromotionDetailQualificationTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.model.BadStockDataModel;
import com.product.sfa.utils.sqlite.model.LoadDetailsDataModel;
import com.product.sfa.utils.sqlite.model.LoadHeaderDataModel;
import com.product.sfa.utils.sqlite.model.QualificationQtyDataModel;
import com.product.sfa.utils.sqlite.model.StockDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.InsVanStockTag;
import static com.product.sfa.utils.volley.Constants.LoadInListJson;
import static com.product.sfa.utils.volley.Constants.OverrideOnlineApprovalKeys;
import static com.product.sfa.utils.volley.Constants.OverrideOnlineApprovalPHP;
import static com.product.sfa.utils.volley.Constants.OverrideOnlineApprovalTag;
import static com.product.sfa.utils.volley.Constants.RevertDelLodDetailwithBatchTag;
import static com.product.sfa.utils.volley.Constants.RevertLODetailwithBatchJson;
import static com.product.sfa.utils.volley.Constants.RevertLODetailwithBatchTag;
import static com.product.sfa.utils.volley.Constants.RevertLODetailwithItemBatchJson;
import static com.product.sfa.utils.volley.Constants.RevertRequestApprovalKeys;
import static com.product.sfa.utils.volley.Constants.RevertRequestApprovalPHP;
import static com.product.sfa.utils.volley.Constants.RevertRequestApprovalTag;
import static com.product.sfa.utils.volley.Constants.SelLoadOutSettlementStatusNewKeys;
import static com.product.sfa.utils.volley.Constants.SelLoadOutSettlementStatusNewPHP;
import static com.product.sfa.utils.volley.Constants.SelLoadOutSettlementStatusNewTag;

public class RevertRequestActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners,RevertRequestListener{

    View inventView;
    RelativeLayout rl1,rlBack;
    ImageView ivBack;
    TextView tvTitle,tvLoDate,tvApDate,tvStDate;
    Button btnLoadoutRevert,btnAppProcessRevert,btnSettlementRevert;
    CardView cvLoadOut,cvSettlement,cvAppProcess;
    public ProgressBar progressBar;
    private LogFile logFile;
    String pKeyGR = "0";
    String pKeyBR = "0";
    String isSettlement = "N";
    private ArrayList<LoadDetailsDataModel> item_list = new ArrayList<>();
    private ArrayList<StockDataModel> StockList = new ArrayList<>();
    private ArrayList<StockDataModel> vanStock_list = new ArrayList<>();




    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        LoadOutHeaderTableAdapter.init(this);
        LoadOutBadHeaderTableAdapter.init(this);
        LoadOutDetailsTableAdapter.init(this);
        LoadOutBadDetailsTableAdapter.init(this);
        StockTableAdapter.init(this);
        StockBatchTableAdapter.init(this);
        BadStockTableAdapter.init(this);
        BadStockBatchTableAdapter.init(this);
        TempLoadOutBatchTableAdapter.init(this);
        setContentView(R.layout.activity_revert_request);

        cast();
        getSettlmentStatusNew();
        initValuesToViews();
        listener();
    }

    private void cast() {
        inventView = findViewById(R.id.appbar);
        rl1 = inventView.findViewById(R.id.rl_title);
        tvTitle = inventView.findViewById(R.id.tv_activity_title);
        rlBack = inventView.findViewById(R.id.rl_back);
        ivBack = inventView.findViewById(R.id.iv_back);
        btnLoadoutRevert = findViewById(R.id.btn_loadout_revert);
        btnAppProcessRevert = findViewById(R.id.btn_app_process_revert);
        btnSettlementRevert = findViewById(R.id.btn_settlement_process_revert);
        cvLoadOut = findViewById(R.id.cv_loadout);
        cvAppProcess = findViewById(R.id.cv_app_process);
        cvSettlement = findViewById(R.id.cv_settlement);
        tvLoDate = findViewById(R.id.tv_date_Loadout);
        tvApDate = findViewById(R.id.tv_date_app_process);
        tvStDate = findViewById(R.id.tv_date_Settlement);
        progressBar = new ProgressBar(this);
        if (logFile == null)
            logFile = new LogFile(this);
        new DismissKeyboard(this, findViewById(R.id.rl_revert_request));

    }
    private void initValuesToViews() {
        tvTitle.setText(getResources().getString(R.string.rev_requests));
        pKeyGR = LoadOutHeaderTableAdapter.getStatus();
        pKeyBR = LoadOutBadHeaderTableAdapter.getStatus();

        if(StartEndDayProcessSharedPref.getLoRevDate().equals("") && StartEndDayProcessSharedPref.getLoRevTime().equals("")){
            tvLoDate.setVisibility(View.GONE);
        }else {
            tvLoDate.setVisibility(View.VISIBLE);
            tvLoDate.setText(StartEndDayProcessSharedPref.getLoRevDate() + " | " + StartEndDayProcessSharedPref.getLoRevTime());
        }

        if(StartEndDayProcessSharedPref.getApRevDate().equals("") && StartEndDayProcessSharedPref.getApRevTime().equals("")){
            tvApDate.setVisibility(View.GONE);
        }else {
            tvApDate.setVisibility(View.VISIBLE);
            tvApDate.setText(StartEndDayProcessSharedPref.getApRevDate() + " | " + StartEndDayProcessSharedPref.getApRevTime());

        }

        if(StartEndDayProcessSharedPref.getStRevDate().equals("") && StartEndDayProcessSharedPref.getStRevTime().equals("")){
            tvStDate.setVisibility(View.GONE);
        }else {
            tvStDate.setVisibility(View.VISIBLE);
            tvStDate.setText(StartEndDayProcessSharedPref.getStRevDate() + " | " + StartEndDayProcessSharedPref.getStRevTime());
        }

        if (LoginSharedPref.getRouteType().equals("AR") || LoginSharedPref.getRouteType().equals("OA")) {
            cvAppProcess.setVisibility(View.VISIBLE);
            cvLoadOut.setVisibility(View.GONE);
            cvSettlement.setVisibility(View.VISIBLE);
            if (StartEndDayProcessSharedPref.getAppProcessComplete() && isSettlement.equals("Y")) {
                btnSettlementRevert.setEnabled(true);
                btnSettlementRevert.setAlpha(1.f);
                btnAppProcessRevert.setAlpha(0.5f);
                btnAppProcessRevert.setEnabled(false);
            } else if (StartEndDayProcessSharedPref.getAppProcessComplete() && isSettlement.equals("N")) {
                btnSettlementRevert.setAlpha(0.5f);
                btnSettlementRevert.setEnabled(false);
                btnAppProcessRevert.setEnabled(true);
                btnAppProcessRevert.setAlpha(1.f);
            } else if (!StartEndDayProcessSharedPref.getAppProcessComplete() && isSettlement.equals("N")) {
                btnSettlementRevert.setAlpha(0.5f);
                btnSettlementRevert.setEnabled(false);
                btnAppProcessRevert.setAlpha(0.5f);
                btnAppProcessRevert.setEnabled(false);
            }
        } else if (LoginSharedPref.getRouteType().equals("MER") || LoginSharedPref.getRouteType().equals("OR")) {
            cvLoadOut.setVisibility(View.GONE);
            cvAppProcess.setVisibility(View.VISIBLE);
            cvSettlement.setVisibility(View.GONE);
            if (StartEndDayProcessSharedPref.getAppProcessComplete()) {
                btnAppProcessRevert.setAlpha(1.f);
                btnAppProcessRevert.setEnabled(true);
            } else {
                btnAppProcessRevert.setAlpha(0.5f);
                btnAppProcessRevert.setEnabled(false);
            }
        }else {
            cvSettlement.setVisibility(View.VISIBLE);
            cvLoadOut.setVisibility(View.VISIBLE);
            cvAppProcess.setVisibility(View.VISIBLE);
            if ((Integer.parseInt(pKeyGR) > 0 || Integer.parseInt(pKeyBR) > 0) && StartEndDayProcessSharedPref.getAppProcessComplete() && isSettlement.equals("Y")) {
                btnSettlementRevert.setEnabled(true);
                btnSettlementRevert.setAlpha(1.f);
                btnAppProcessRevert.setAlpha(0.5f);
                btnAppProcessRevert.setEnabled(false);
                btnLoadoutRevert.setAlpha(0.5f);
                btnLoadoutRevert.setEnabled(false);
            } else if ((Integer.parseInt(pKeyGR) > 0 || Integer.parseInt(pKeyBR) > 0) && StartEndDayProcessSharedPref.getAppProcessComplete() && isSettlement.equals("N")) {
                btnSettlementRevert.setAlpha(0.5f);
                btnSettlementRevert.setEnabled(false);
                btnAppProcessRevert.setEnabled(true);
                btnAppProcessRevert.setAlpha(1.f);
                btnLoadoutRevert.setAlpha(0.5f);
                btnLoadoutRevert.setEnabled(false);
            } else if ((Integer.parseInt(pKeyGR) > 0 || Integer.parseInt(pKeyBR) > 0) && !StartEndDayProcessSharedPref.getAppProcessComplete() && isSettlement.equals("N")) {
                btnSettlementRevert.setAlpha(0.5f);
                btnSettlementRevert.setEnabled(false);
                btnAppProcessRevert.setAlpha(0.5f);
                btnAppProcessRevert.setEnabled(false);
                btnLoadoutRevert.setEnabled(true);
                btnLoadoutRevert.setAlpha(1.f);
            } else if ((Integer.parseInt(pKeyGR) <= 0 && Integer.parseInt(pKeyBR) <= 0) && !StartEndDayProcessSharedPref.getAppProcessComplete() && isSettlement.equals("N")) {
                btnSettlementRevert.setAlpha(0.5f);
                btnSettlementRevert.setEnabled(false);
                btnAppProcessRevert.setAlpha(0.5f);
                btnAppProcessRevert.setEnabled(false);
                btnLoadoutRevert.setEnabled(false);
                btnLoadoutRevert.setAlpha(0.5f);
            }else if ((Integer.parseInt(pKeyGR) <= 0 && Integer.parseInt(pKeyBR) <= 0) && StartEndDayProcessSharedPref.getAppProcessComplete() && isSettlement.equals("N")) {
                btnSettlementRevert.setAlpha(0.5f);
                btnSettlementRevert.setEnabled(false);
                btnAppProcessRevert.setAlpha(1.f);
                btnAppProcessRevert.setEnabled(true);
                btnLoadoutRevert.setEnabled(false);
                btnLoadoutRevert.setAlpha(0.5f);
            }else if ((Integer.parseInt(pKeyGR) <= 0 && Integer.parseInt(pKeyBR) <= 0) && StartEndDayProcessSharedPref.getAppProcessComplete() && isSettlement.equals("Y")) {
                btnSettlementRevert.setAlpha(1.f);
                btnSettlementRevert.setEnabled(true);
                btnAppProcessRevert.setAlpha(0.5f);
                btnAppProcessRevert.setEnabled(false);
                btnLoadoutRevert.setEnabled(true);
                btnLoadoutRevert.setAlpha(0.5f);
            }
        }

        }

    private void listener() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
        ivBack.setOnClickListener(view -> {
            finish();
        });
        btnLoadoutRevert.setOnClickListener(view -> {
            sendRevertRequestApproval("LD");
        });
        btnAppProcessRevert.setOnClickListener(view -> {
            sendRevertRequestApproval("AP");
        });
        btnSettlementRevert.setOnClickListener(view -> {
            sendRevertRequestApproval("ST");
        });
    }

    private void getSettlmentStatusNew() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + SelLoadOutSettlementStatusNewPHP)
                    .setListener(this)
                    .setKeys(SelLoadOutSettlementStatusNewKeys)
                    .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(), getString(R.string.datakey)})
                    .setTag(SelLoadOutSettlementStatusNewTag)
                    .setLogfile(true)
                    .setFullResponsePrint(false)
                    .start();
        } else {
            isSettlement = "N";
            initValuesToViews();
        }
    }

    private String createJson(String type) {
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        obj = new JSONObject();
        try {
            obj.put("udpID", StartEndDayProcessSharedPref.getUdpId());
            obj.put("rotID", LoginSharedPref.getRouteId());
            obj.put("userID", LoginSharedPref.getUsrId());
            obj.put("CompanyCode", LoginSharedPref.getRotCompanyCode());
            obj.put("Type", type);

        } catch (JSONException e) {
            e.printStackTrace();
        }
        jsonArray.put(obj);


        return String.valueOf(jsonArray);
    }

    private void sendRevertRequestApproval(String revertType) {
        try {
            String jsonValue = createJson(revertType);

            // Check network status
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                if (!progressBar.isShowing()) {
                    progressBar.setCancelable(false);
                    progressBar.show();
                }
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + RevertRequestApprovalPHP)
                        .setTag(RevertRequestApprovalTag)
                        .setKeys(RevertRequestApprovalKeys)
                        .setValues(new String[]{jsonValue})
                        .setListener(this)
                        .setLogfile(true)
                        .setSupplementary(revertType)
                        .start();
            } else {
                // Handle no internet connection
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok), "", "","");
            }


        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }
    }
    public void insertVanStockPhp() {

        if (!progressBar.isShowing()) {
            progressBar.show();
        }
        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URL + Constants.InsVanStockPHP)
                .setTag(InsVanStockTag)
                .setKeys(Constants.InsVanStockRequestKeys)
                .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(), getVanStockItemsJson(), LoginSharedPref.getRouteId(), getString(R.string.datakey),getVanStockBatchJson(),LoginSharedPref.getRotCompanyCode()})
                .setListener(this)
                .setLogfile(true)
                .start();
    }
    private String getVanStockBatchJson() {
        String type;
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        HashSet<String> uniqueBatches = new HashSet<>(); // To store unique batch codes

        for (int i = 0; i < vanStock_list.size(); i++) {
            type = vanStock_list.get(i).getItemType();
            ArrayList<BatchArrayList> vanStockList = StockBatchTableAdapter.getAllItemsGRBR(type);

            for (int j = 0; j < vanStockList.size(); j++) {
                BatchArrayList batch = vanStockList.get(j);
                String uniqueKey = batch.getBatch_Code() + batch.getBatch_Date() + batch.getItemId() + batch.getLiQty();

                // Only add the batch if it hasn't been added before
                if (!uniqueBatches.contains(uniqueKey)) {
                    uniqueBatches.add(uniqueKey);
                    obj = new JSONObject();
                    try {
                        obj.put("vsb_Code", batch.getBatch_Code());
                        obj.put("vsb_Qty", batch.getLiQty());
                        obj.put("vsb_prd_ID", batch.getItemId());
                        obj.put("vsb_Date", batch.getBatch_Date());
                        obj.put("baseUom", batch.getBatch_Uom());
                        obj.put("vsn_Type", batch.getType());
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    jsonArray.put(obj);
                }
            }
        }

        Loggable.d("LoadInBatchJson: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);
    }

    private String getVanStockItemsJson() {

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        vanStock_list= StockTableAdapter.getAllItemsGRBR();
        for (int i = 0; i < vanStock_list.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("vsn_prd_ID", vanStock_list.get(i).getItem_id());
                obj.put("vsn_Qty", vanStock_list.get(i).getQuantity());
                obj.put("vsn_Type", vanStock_list.get(i).getItemType());
            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        Loggable.d("LoadInJson: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);

    }
    private void InsertVanStockBatch() {

        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            if (!progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }

            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.RevertLODetailwithBatchPHP)
                    .setTag(RevertLODetailwithBatchTag)
                    .setListener(this)
                    .setKeys(Constants.RevertLODetailwithBatchKeys)
                    .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),LoginSharedPref.getRouteId(),LoginSharedPref.getUsrId()})
                    .start();
        }

    }

    private String getJson() {

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < item_list.size(); i++) {
            obj = new JSONObject();
            try {

                obj.put("headerID", item_list.get(i).getLoad_id());
                obj.put("Type", item_list.get(i).getType());

            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        Loggable.d("LoadInJson: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);

    }
    private void deleteLoadOutDetailWithBatch() {

        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            if (!progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.RevertDelLodDetailwithBatchPHP)
                    .setTag(RevertDelLodDetailwithBatchTag)
                    .setListener(this)
                    .setKeys(Constants.RevertDelLodDetailwithBatchKeys)
                    .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),LoginSharedPref.getRouteId(),getJson()})
                    .start();
        }

    }
    @Override
    public void loadoutApproval() {
        StockTableAdapter.deleteStockItemsData();
        BadStockTableAdapter.deleteStockItemsData();
        StockBatchTableAdapter.deleteTempTable();
        BadStockBatchTableAdapter.deleteTempTable();
        LoadOutBadHeaderTableAdapter.deleteStockItemsData();
        LoadOutHeaderTableAdapter.deleteStockItemsData();
        LoadOutDetailsTableAdapter.deleteStockItemsData();
        LoadOutBadDetailsTableAdapter.deleteStockItemsData();
        TempLoadOutBatchTableAdapter.delete();

        initValuesToViews();
        StartEndDayProcessSharedPref.setIsSettlementDone(false);
//        InsertVanStockBatch();
    }

    @Override
    public void appProcessApproval() {
        StartEndDayProcessSharedPref.setAppProcessComplete(false);
        if(LoginSharedPref.getRouteType().equals("MER") || LoginSharedPref.getRouteType().equals("OR")){
            StartEndDayProcessSharedPref.setIsSettlementDone(false);
        }
        initValuesToViews();
    }

    @Override
    public void settlementApproval() {
        StartEndDayProcessSharedPref.setIsSettlementDone(false);
        isSettlement = "N";

        initValuesToViews();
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

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == RevertRequestApprovalTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                showAlertDialog(getString(R.string.alert), getString(R.string.Approval_Not_Send_Successfully), getString(R.string.ok), "", "","");
                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }
            }
            else {
                try {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.RevertRequestApprovalJson,
                            Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        if (res[0][1].contains("Success")) {
                            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                                progressBar.dismiss();
                            }

                            if(String.valueOf(supplementary).equals("LD")){
                                SimpleDateFormat dateFormat = new SimpleDateFormat("dd MMM yyyy", Locale.US); // e.g., 16 Jun 2025
                                SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm", Locale.US);       // e.g., 13:16

                                Calendar calendar = Calendar.getInstance(); // Or set to a specific date/time if needed

                                String date = dateFormat.format(calendar.getTime());
                                String time = timeFormat.format(calendar.getTime());

                                StartEndDayProcessSharedPref.setLoRevDate(date);  // stores date like "16 Jun 2025"
                                StartEndDayProcessSharedPref.setLoRevTime(time);
                                tvLoDate.setText(date + " | " + time);
                                initValuesToViews();

                            }else if(String.valueOf(supplementary).equals("AP")){
                                SimpleDateFormat dateFormat = new SimpleDateFormat("dd MMM yyyy", Locale.US); // e.g., 16 Jun 2025
                                SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm", Locale.US);       // e.g., 13:16

                                Calendar calendar = Calendar.getInstance(); // Or set to a specific date/time if needed

                                String date = dateFormat.format(calendar.getTime());
                                String time = timeFormat.format(calendar.getTime());

                                StartEndDayProcessSharedPref.setApRevDate(date);  // stores date like "16 Jun 2025"
                                StartEndDayProcessSharedPref.setApRevTime(time);
                                tvApDate.setText(date + " | " + time);
                                initValuesToViews();

                            }else {
                                SimpleDateFormat dateFormat = new SimpleDateFormat("dd MMM yyyy", Locale.US); // e.g., 16 Jun 2025
                                SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm", Locale.US);       // e.g., 13:16

                                Calendar calendar = Calendar.getInstance(); // Or set to a specific date/time if needed

                                String date = dateFormat.format(calendar.getTime());
                                String time = timeFormat.format(calendar.getTime());

                                StartEndDayProcessSharedPref.setStRevDate(date);  // stores date like "16 Jun 2025"
                                StartEndDayProcessSharedPref.setStRevTime(time);
                                tvStDate.setText(date + " | " + time);
                                initValuesToViews();

                            }
                        SimpleDateFormat dateFormat = new SimpleDateFormat("dd MMM yyyy", Locale.US);
                        Calendar toCalendar = Calendar.getInstance();
                        String date = dateFormat.format(toCalendar.getTime());
                        StartEndDayProcessSharedPref.setStartDate(date);

                        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                        String startDayTime = format.format(new Date());
                        StartEndDayProcessSharedPref.setStartTime(startDayTime);

                            RevertRequestApprovalFragment revertRequestApprovalFragment = new RevertRequestApprovalFragment();
                            Bundle bundle = new Bundle();
                            bundle.putString("headerId", res[0][2]);
                            bundle.putString("revertType", String.valueOf(supplementary));
                            revertRequestApprovalFragment.setArguments(bundle);
                            revertRequestApprovalFragment.show(getSupportFragmentManager(), "revertRequestApprovalFragment");
                            return;


                        } else {
                            showAlertDialog(res[0][1], res[0][2],
                                    "OK", "", "Approval","");
                        }

                    } else {
                        showAlertDialog("Error", "An error occurred while Sending Data to Backend.", "OK", "", "","");
                    }
                }catch (Exception e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.RevertRequestApprovalPHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());
                    }

                }

            }
            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                progressBar.dismiss();
            }
        }else if (tag == RevertLODetailwithBatchTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }
            } else {
                try {
                    String[][] res = CustomVolleyRequest.returnResponse(response, RevertLODetailwithItemBatchJson,
                            Constants.JSON_ARRAY_RESULT);

                    StockTableAdapter.deleteStockItemsData();
                    BadStockTableAdapter.deleteStockItemsData();
                    StockBatchTableAdapter.deleteTempTable();
                    BadStockBatchTableAdapter.deleteTempTable();
                                for (int i = 0; i < res.length; i++) {


                                    LoadDetailsDataModel list = new LoadDetailsDataModel();
                                    list.setLoad_id(res[i][0]);
                                    list.setItem_id(res[i][5]);
                                    list.setType(res[i][30]);
//                                    if (res[i][29].equals("Y") ||res[i][29].equals("S")) {
//                                        String batchJsonNw = "{\"BatchSerial\":" + res[i][31] + "}";
//                                        if (!res[i][31].equals("[]")) {
//                                            ArrayList<BatchArrayList> batchArray = new ArrayList<>();
//                                            String[][] resNew1 = CustomVolleyRequest.returnResponse(batchJsonNw, Constants.RevertLODetailwithBatchJson,
//                                                    Constants.JSON_BATCH_DETAIL);
//                                            for (int j = 0; j < resNew1.length; j++) {
//                                                BatchArrayList model1 = new BatchArrayList();
//                                                model1.setDspSerialId(resNew1[j][0]);
//                                                model1.setDspDetailId(resNew1[j][3]);
//                                                model1.setItemId(res[i][5]);
//                                                model1.setBatch_Code(resNew1[j][1]);
//                                                model1.setBatch_Date(resNew1[j][7]);
////                                                model1.setBatch_Uom(resNew1[j][5]);
//                                                model1.setLiQty(resNew1[j][4]);
//                                                model1.setSpec(res[i][29]);
//                                                batchArray.add(model1);
//                                            }
//                                            if (res[i][29].equals("Y")) {
//                                                StockBatchTableAdapter.insertAllRevertRequestBatchData(batchArray);
//                                            }else {
//
//                                            }
//                                        }
//
//
//                                    }
                                    item_list.add(list);
//                                    LoadDetailsTableAdapter.insertAllLoadItemDetails(Dmodel);
                                }
//
//                                int qty = 0;
//                                ArrayList<StockDataModel> Smodel = new ArrayList<>();
//                                for (int i = 0; i < res.length; i++) {
//                                    StockDataModel list = new StockDataModel();
//                                    list.setItem_id(res[i][5]);
//                                    int higherupc = 0;
//                                    int lowwerupc = 0;
//
//                                    //uomList.clear();
//                                    higherupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(res[i][5], res[i][8]));
//                                    lowwerupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(res[i][5], res[i][9]));
//                                     qty = (Integer.parseInt(res[i][10]) * higherupc)
//                                            + (Integer.parseInt(res[i][11]) * lowwerupc);
////                                    logFile.generateHeadLineLog(" ItemId "+res[i][0] +" Item hqty "+res[i][2] + "higherupc " + higherupc);
////                                    logFile.generateHeadLineLog(" ItemId "+res[i][0] +" Item lqty "+res[i][4] + "lowwerupc " + lowwerupc);
////                                    logFile.generateHeadLineLog(" ItemId "+res[i][0] +" qty : "+qty );
//
//
//                                    list.setQuantity(String.valueOf(qty));
//                                    Smodel.add(list);
//                                }

                    JSONObject jsonObject = new JSONObject(response);
                    JSONArray resultArray = jsonObject.getJSONArray("result");
                    StockTableAdapter.AfterRevertInsertAllGRBR(String.valueOf(resultArray));


                } catch (Exception e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.RevertLODetailwithBatchPHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());
                    }

                }

                LoadOutBadHeaderTableAdapter.deleteStockItemsData();
                LoadOutHeaderTableAdapter.deleteStockItemsData();
                LoadOutDetailsTableAdapter.deleteStockItemsData();
                LoadOutBadDetailsTableAdapter.deleteStockItemsData();
                TempLoadOutBatchTableAdapter.delete();


                deleteLoadOutDetailWithBatch();

//                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
//                    progressBar.dismiss();
//                }
            }
        }else if (tag == RevertDelLodDetailwithBatchTag) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }
            }
            else {
                try {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.RevertDelLodDetailwithBatchJson,
                            Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        if (res[0][1].contains("LoadOut Revert Completed")) {

                            insertVanStockPhp();

                        } else {
                            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                                progressBar.dismiss();
                            }
                        }
                    } else {
                        if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                            progressBar.dismiss();
                        }
                    }
                }catch (Exception e) {
                    e.printStackTrace();

                }

            }
            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                progressBar.dismiss();
            }
        }else if(tag == InsVanStockTag){
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing() && !isFinishing()) {
                    progressBar.dismiss();
                }
                if (logFile != null) {
                    logFile.generateHeadLineLog(InsVanStockTag);
                    logFile.generateKeyValueLog("Response", response);
                }
            } else {
                try {
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.InsVanStockJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        Loggable.d(res[0][1]);
                        if (res[0][1].contains("Success")) {
                            if (logFile != null) {
                                logFile.generateHeadLineLog(InsVanStockTag);
                                logFile.generateKeyValueLog("Response", res[0][1]);
                            }
                            initValuesToViews();
                            StartEndDayProcessSharedPref.setIsSettlementDone(false);

                        } else {

                            if (logFile != null) {
                                logFile.generateHeadLineLog(InsVanStockTag);
                                logFile.generateKeyValueLog("Response", res[0][2]);
                            }
                            showAlertDialog(res[0][1], res[0][2], getResources().getString(R.string.ok), "", "", null);
                        }
                    }
                    if (progressBar.isShowing() && !isFinishing()) {
                        progressBar.dismiss();
                    }
                }catch (Exception e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.InsVanStockPHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());
                    }

                }
            }
        } else if (String.valueOf(tag).equals(SelLoadOutSettlementStatusNewTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                isSettlement = "N";
                initValuesToViews();
            }
            else {
                try {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.SelLoadOutSettlementStatusNewJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {

                        if (res[i][0].equals("N")) {
                            isSettlement = "N";
                        } else {
                            isSettlement = "Y";
                        }

                        initValuesToViews();
                    }
                }catch (Exception e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog("load out settlement status php called : " + SelLoadOutSettlementStatusNewPHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());
                    }

                }
            }
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == Constants.RevertRequestApprovalTag) {
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard),"","");
            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                progressBar.dismiss();
            }
        }else if (tag == Constants.RevertLODetailwithBatchTag) {
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard),"","");
            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                progressBar.dismiss();
            }
        }else if (tag == Constants.RevertDelLodDetailwithBatchTag) {
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard),"","");
            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                progressBar.dismiss();
            }
        }else if (tag == Constants.InsVanStockTag) {
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard),"","");
            if (progressBar != null && progressBar.isShowing() && !isFinishing()) {
                progressBar.dismiss();
            }
        } else if (String.valueOf(tag).equals(SelLoadOutSettlementStatusNewTag)) {
            isSettlement = "N";
            initValuesToViews();
        }
    }
}