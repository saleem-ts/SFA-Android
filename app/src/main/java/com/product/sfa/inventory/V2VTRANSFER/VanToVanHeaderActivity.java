package com.product.sfa.inventory.V2VTRANSFER;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.TransInRotProductsPHP;
import static com.product.sfa.utils.volley.Constants.TransInRotProductsRequestKeys;
import static com.product.sfa.utils.volley.Constants.TransInRotProductsTag;
import static com.product.sfa.utils.volley.Constants.TransferOutStatusFlagTag;
import static com.product.sfa.utils.volley.Constants.TransferOutTransferDetailNwTag;
import static com.product.sfa.utils.volley.Constants.TransferOutTransferDetailTag;
import static com.product.sfa.utils.volley.Constants.transferInHeaderTag;
import static com.product.sfa.utils.volley.Constants.transferInHeader_outTag;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.google.zxing.client.android.Intents;
import com.google.zxing.integration.android.IntentIntegrator;
import com.google.zxing.integration.android.IntentResult;
import com.product.sfa.R;
import com.product.sfa.inventory.V2VTRANSFER.TransferOut.TransferOutDetailActivity;
import com.product.sfa.inventory.VanToVanTransfer.TransferIn.TRINBatch.TRINBatchArrayList;
import com.product.sfa.inventory.VanToVanTransfer.TransferIn.VanTransferDataModel;
import com.product.sfa.inventory.VanToVanTransfer.TransferOut.TempTrOutBatchTableAdapter;
import com.product.sfa.inventory.VanToVanTransfer.TransferOut.TrOutBatchTableAdapter;
import com.product.sfa.inventory.VanToVanTransfer.TransferOut.TransferOutActivity;
import com.product.sfa.inventory.VanToVanTransfer.TransferOut.TransferOutDataModel;
import com.product.sfa.inventory.VanToVanTransfer.TransferOut.TransferOutHeadrFragment;
import com.product.sfa.inventory.VanToVanTransfer.batch.TROUTBatchArrayList;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandising.helper.CaptureActivityPortrait;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TransferInHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TransferInRouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TransferOutDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TransferOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

import javax.annotation.Nullable;

public class VanToVanHeaderActivity extends AppCompact implements CustomVolleyRequest.OnCustomVolleyRequestCallBack,
        CustomAlertDialog.OnAlertButtonClickListeners  {
    CardView relAddNew,cv_tr_In;
    View inventView;
    RelativeLayout rl1,rlReason;
    TextView tvTitle;
    SwipeRefreshLayout transOutSwipeRefresh;
    String transferID = "";
    String transferStatus = "";
    private RecyclerView rvItems;
    private TransferOutHeaderAdapter transferOutHeaderAdapter;
    private ArrayList<VanTransferDataModel> TransferInList = new ArrayList<>();
    private ArrayList<VanTransferDataModel> finalList = new ArrayList<>();
    private ArrayList<VanTransferDataModel> t_out = new ArrayList<>();
    private ArrayList<VanTransferDataModel> t_in = new ArrayList<>();
    private ArrayList<TransferOutDataModel> item_list = new ArrayList<>();
    private ArrayList<TransferOutDataModel> item_list_new = new ArrayList<>();
    TextView tvNoData,tvTransferCount,tvTransferOutCount,tvTransfertInCount;
    ProgressBar progressBar;
    private final int BARCODE_SCAN_REQUEST_CODE = 101;

    String pkeyVantovan = "0";
    String pKeyInVanToVan = "0";
    private LogFile logFile;
    String SelectedOne = "";
    int pkey;
    String headID;
    RelativeLayout rl_trout,rl_trin;
    ImageView tr_out,troarrow,tr_in_arrow,tr_in;
    TextView  tvTitleOut,tvTitleSub,tvTitleIn,tvTitleSub1;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
//        try
//        {
        TransferOutHeaderTableAdapter.init(this);
        TransferOutDetailTableAdapter.init(this);
        TempTrOutBatchTableAdapter.init(this);
        TrOutBatchTableAdapter.init(this);
        StockTableAdapter.init(this);
        StockBatchTableAdapter.init(this);
        RouteDetailsTableAdapter.init(this);
        TransferInRouteItemsTableAdapter.init(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_van_to_van_header);
        StockBatchTableAdapter.deleteQtyZero();
        StockBatchTableAdapter.deleteZeroBatchQtyWithCount();
        cast();
        initCustomerRecyclerView();
        listeners();
//        LoginSharedPref.setVanToVanApproval("Y");
//        }
//        catch (Exception e){
//            String fullMessage = String.valueOf(e) ;
//            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
//        }

    }


    @Override
    public void onResume() {
        try{
            super.onResume();


            getTransferOutHeaderData();
            if ((Integer.parseInt(pkeyVantovan)) > 0) {
                relAddNew.setAlpha(0.5f);
                relAddNew.setEnabled(false);

            } else {
                relAddNew.setAlpha(1.0f);
                relAddNew.setEnabled(true);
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
        try{
            inventView = findViewById(R.id.abl_customer_selection);
            rl1 = inventView.findViewById(R.id.rl_title);
            tvTitle = inventView.findViewById(R.id.tv_activity_title);
            relAddNew = findViewById(R.id.tr_out);
            cv_tr_In = findViewById(R.id.tr_in);
            transOutSwipeRefresh = findViewById(R.id.sr_refresh_layout);

            tvNoData = findViewById(R.id.tv_nodata_vanstock_gs);
            tvTransferCount = findViewById(R.id.tvTransferCount);
            tvTransfertInCount = findViewById(R.id.tvTransferInCount);
            tvTransferOutCount = findViewById(R.id.tvTransferOutCount);
            progressBar = new ProgressBar(this);


            tr_out = findViewById(R.id.toutBg);
            troarrow = findViewById(R.id.tout);
            tr_in_arrow = findViewById(R.id.tin);
            tr_in = findViewById(R.id.tinBg);
            rl_trout = findViewById(R.id.rl_trout);
            rl_trin = findViewById(R.id.rltr_in);
            tvTitleOut = findViewById(R.id.tvTitle);
            tvTitleSub = findViewById(R.id.tvTitlesub);
            tvTitleIn = findViewById(R.id.tvTitle_in);
            tvTitleSub1 = findViewById(R.id.tvTitle_insub);






            new DismissKeyboard(this, findViewById(R.id.vanHeader));

            tvTitle.setText(R.string.Van_To_Van_Transfer);

        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

        }
    }


    private void initCustomerRecyclerView() {
        try{
            rvItems = findViewById(R.id.rv_items_transfer_fragment);
            setCustomerLayoutManager();
            transferOutHeaderAdapter = new TransferOutHeaderAdapter(this,  finalList);
            rvItems.setAdapter(transferOutHeaderAdapter);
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

    private void listeners() {
        try{
            rl1.setOnClickListener(view -> {
                finish();
            });
            tvTransferCount.setOnClickListener(view -> {
                selectTab(tvTransferCount);
                finalList.clear();

                finalList.addAll(t_out);
                finalList.addAll(t_in);
                transferOutHeaderAdapter.notifyDataSetChanged();
            });
            tvTransfertInCount.setOnClickListener(view -> {
                selectTab(tvTransfertInCount);
                finalList.clear();
                finalList.addAll(t_in);
                transferOutHeaderAdapter.notifyDataSetChanged();
            });

            tvTransferOutCount.setOnClickListener(view -> {
                selectTab(tvTransferOutCount);
                finalList.clear();
                finalList.addAll(t_out);
                transferOutHeaderAdapter.notifyDataSetChanged();
            });

            relAddNew.setOnClickListener(v -> {
                new Thread(() -> {
                    runOnUiThread(() -> {

                        TempTrOutBatchTableAdapter.delete();
                        ArrayList<BatchArrayList> vanStock_list = StockBatchTableAdapter.getAllBatchData();

                        // Insert batch data
                        TempTrOutBatchTableAdapter.insertAllBatchDataUpdated(vanStock_list);

                        // Check network
                        CheckNetworkStatus status = new CheckNetworkStatus(this);

                        if (status.isConnected() != null) {
                            callTransferInHeaderPhp();
                        } else {
                            SelectedOne ="OUT";
                            openScanner();
                        }

                    });
                }).start();
            });


            transOutSwipeRefresh.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
                @Override
                public void onRefresh() {
//                transOutSwipeRefresh.setEnabled(false);
                    getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);


                    if (!(transferStatus.equals("RM"))) {
                        getTransferOutStatusPhpCall();
//                        callTransferInHeaderInPhp("dataFetching");
                    } else {
                        if (transOutSwipeRefresh.isRefreshing()) {
                            transOutSwipeRefresh.setRefreshing(false);
                            //transOutSwipeRefresh.setEnabled(true);
                        }
                        getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                    }

                    callTransferInHeaderInPhp("dataFetching");
                }
            });

            cv_tr_In.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    SelectedOne="IN";
                    callTransferInHeaderInPhp("qrCode");
//                TransferInQrCodeDialogFragment dialogFragment = new TransferInQrCodeDialogFragment();
//                dialogFragment.show(getActivity().getSupportFragmentManager(), "qrcode");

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


    private void callTransferInHeaderPhp() {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + Constants.transferInHeaderPHP)
                        .setTag(transferInHeader_outTag)
                        .setListener(this)
                        .setKeys(Constants.transferInHeaderKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(),getString(R.string.datakey)})
                        .setLogfile(true)
                        .start();
            } else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok),"", "",null);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

        }
    }
    private void callTransferInHeaderInPhp(String type) {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                if (type.equals("qrCode")) {
                    progressBar.setCancelable(false);
                    progressBar.show();
                }
                TransferInList.clear();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URL + Constants.transferInHeaderPHP)
                        .setTag(transferInHeaderTag)
                        .setListener(this)
                        .setKeys(Constants.transferInHeaderKeys)
                        .setValues(new String[]{LoginSharedPref.getRouteId(), getString(R.string.datakey)})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .setSupplementary(type)
                        .start();
//        }
            }
            else {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok),"", "",null);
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


    private void selectTab(TextView selected) {

        // Reset all
        tvTransferCount.setBackgroundResource(R.drawable.bg_badge_light);
        tvTransferOutCount.setBackgroundResource(R.drawable.bg_badge_light);
        tvTransfertInCount.setBackgroundResource(R.drawable.bg_badge_light);

        tvTransferCount.setTextColor(Color.parseColor("#333333"));
        tvTransferOutCount.setTextColor(Color.parseColor("#333333"));
        tvTransfertInCount.setTextColor(Color.parseColor("#333333"));

        // Apply selected
        selected.setBackgroundResource(R.drawable.bg_badge_selected);
        selected.setTextColor(Color.WHITE);
    }

    private void updateCardColors() {
        try {
            boolean allRm = true;
            if (t_in.isEmpty()) {
                allRm = true;
            } else {
                for (VanTransferDataModel model : t_in) {
                    if (model.getStatus() != null && !model.getStatus().equals("RM")) {
                        allRm = false;
                        break;
                    }
                }
            }

            View relAddNewChild = relAddNew.getChildAt(0);
            View cvTrInChild = cv_tr_In.getChildAt(0);
            
            if (relAddNewChild != null && cvTrInChild != null) {
                if (allRm) {
                    rl_trout.setBackgroundResource(R.drawable.bg_transfer_out);
                    rl_trin.setBackgroundResource(R.drawable.bg_transfer_in);

                    tr_out.setColorFilter(Color.parseColor("#4F7BFF"), android.graphics.PorterDuff.Mode.SRC_IN);
                    troarrow.setColorFilter(Color.parseColor("#4F7BFF"), android.graphics.PorterDuff.Mode.SRC_IN);
                    tr_in_arrow.setColorFilter(Color.parseColor("#616161"), android.graphics.PorterDuff.Mode.SRC_IN);
                    tr_in.setColorFilter(Color.parseColor("#616161"), android.graphics.PorterDuff.Mode.SRC_IN);

                    tvTitleOut.setTextColor(Color.WHITE);
                    tvTitleSub.setTextColor(Color.parseColor("#E6FFFFFF"));
                    tvTitleIn.setTextColor(Color.BLACK);
                    tvTitleSub1.setTextColor(Color.BLACK);

                } else {
                    rl_trout.setBackgroundResource(R.drawable.bg_transfer_in);
                    rl_trin.setBackgroundResource(R.drawable.bg_transfer_out);

                    tr_out.setColorFilter(Color.parseColor("#616161"), android.graphics.PorterDuff.Mode.SRC_IN);
                    troarrow.setColorFilter(Color.parseColor("#616161"), android.graphics.PorterDuff.Mode.SRC_IN);
                    tr_in_arrow.setColorFilter(Color.parseColor("#4F7BFF"), android.graphics.PorterDuff.Mode.SRC_IN);
                    tr_in.setColorFilter(Color.parseColor("#4F7BFF"), android.graphics.PorterDuff.Mode.SRC_IN);

                    tvTitleOut.setTextColor(Color.BLACK);
                    tvTitleSub.setTextColor(Color.BLACK);
                    tvTitleIn.setTextColor(Color.WHITE);
                    tvTitleSub1.setTextColor(Color.parseColor("#E6FFFFFF"));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void getTransferOutHeaderData() throws ParseException {
        //  String[] strArry = TransferOutHeaderTableAdapter.getSingleTransactionId();
//        if (!transOutSwipeRefresh.isRefreshing()) {
//            transOutSwipeRefresh.setRefreshing(true);
//        }
        TransferInList.clear();
        t_out.clear();
        ArrayList<VanTransferDataModel> list = new ArrayList<>();
        list.addAll(TransferOutHeaderTableAdapter.getAllTransferOutHeaderData());
        for (int i = 0; i < list.size(); i++) {
            VanTransferDataModel model = new VanTransferDataModel();
            model.setTransferCode(list.get(i).getTransferCode());
            model.setRouteId(list.get(i).getRouteId());

            String inputDate = list.get(i).getDate(); // "12 Apr 2024 14:35 PM"

            // Input format
            java.text.SimpleDateFormat inputFormat =
                    new java.text.SimpleDateFormat("dd MMM yyyy HH:mm a", java.util.Locale.ENGLISH);

            // Output format
            java.text.SimpleDateFormat outputFormat =
                    new java.text.SimpleDateFormat("dd-MMM-yyyy | HH:mm", java.util.Locale.ENGLISH);

            java.util.Date date = inputFormat.parse(inputDate);

            String formattedDate = outputFormat.format(date);
            model.setDate(formattedDate);
            model.setTime(list.get(i).getTime());
            model.setStatus(list.get(i).getStatus());
            model.setRouteName(RouteDetailsTableAdapter.getSingleRouteName(list.get(i).getRouteId()));
            model.setRoute(RouteDetailsTableAdapter.getSingleRouteCode(list.get(i).getRouteId()));
            model.setInOrOut("OUT");

            if (list.get(i).getStatus().equals("RM") || list.get(i).getStatus().equals("RR") || list.get(i).getStatus().equals("SC") || list.get(i).getStatus().equals("SJ")) {
                TransferInList.add(model);

            } else {
                transferID = list.get(i).getTransferCode();
                transferStatus = list.get(i).getStatus();
                TransferInList.add(0, model);

            }


        }


        getTransferOutStatusPhpCall2();


    }

    private void refreshData(){


        t_out.addAll(TransferInList);
        finalList.clear();
        finalList.addAll(t_out);
        finalList.addAll(t_in);

        tvTransferCount.setText(getString(R.string.all_with_count, finalList.size()));
        tvTransferOutCount.setText(getString(R.string.tout_with_count, t_out.size()));
        tvTransfertInCount.setText(getString(R.string.tin_with_count, t_in.size()));

        transferOutHeaderAdapter.notifyDataSetChanged();



        if (TransferInList.size() == 0) {
            tvNoData.setVisibility(View.VISIBLE);
        } else {
            tvNoData.setVisibility(View.GONE);
        }
        pkeyVantovan = TransferOutHeaderTableAdapter.getSingleCheckStatus();

        if ((Integer.parseInt(pkeyVantovan)) > 0) {
            relAddNew.setAlpha(0.5f);
            relAddNew.setEnabled(false);
        } else {
            relAddNew.setAlpha(1.0f);
            relAddNew.setEnabled(true);
        }
        updateCardColors();
        callTransferInHeaderInPhp("dataFetching");
    }

    private void getTransferOutStatusPhpCall() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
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
            if (transOutSwipeRefresh.isRefreshing()) {
                transOutSwipeRefresh.setRefreshing(false);
                //transOutSwipeRefresh.setEnabled(true);
            }
            getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.Try_Again), getResources().getString(R.string.Discard), "", null);
        }
    }
    private void getTransferOutStatusPhpCall2() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + Constants.TransferOutStatusFlagPHP)
                    .setKeys(Constants.TransferOutStatusFlagRequestKeys)
                    .setValues(new String[]{transferID, getString(R.string.datakey)})
                    .setTag("statusTag")
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {
            if (transOutSwipeRefresh.isRefreshing()) {
                transOutSwipeRefresh.setRefreshing(false);
                //transOutSwipeRefresh.setEnabled(true);
             }
            getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
            refreshData();

            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.Try_Again), getResources().getString(R.string.Discard), "", null);
        }
    }

    private void callTransferOutDetailPhp() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + Constants.TransferOutTransferDetailNwPHP)
                    .setTag(TransferOutTransferDetailNwTag)
                    .setListener(this)
                    .setKeys(Constants.TransferOutTransferDetailNwRequestKeys)
                    .setValues(new String[]{transferID, getString(R.string.datakey)})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        } else {
            if (transOutSwipeRefresh.isRefreshing()) {
                transOutSwipeRefresh.setRefreshing(false);
                //transOutSwipeRefresh.setEnabled(true);
            }
            getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.Try_Again), getResources().getString(R.string.Discard), "", null);
        }

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try
        {
            switch (String.valueOf(tag)) {
                case TransferOutStatusFlagTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (transOutSwipeRefresh.isRefreshing()) {
                            transOutSwipeRefresh.setRefreshing(false);
                            //transOutSwipeRefresh.setEnabled(true);
                            getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                        }

                    } else {
                        try {
                            String res[][] = CustomVolleyRequest.returnResponse(response, Constants.TransferOutStatusFlagJson, Constants.JSON_ARRAY_RESULT);

                            if (res[0][0].equals(transferStatus)) {
                                if (transOutSwipeRefresh.isRefreshing()) {
                                    transOutSwipeRefresh.setRefreshing(false);
                                    //transOutSwipeRefresh.setEnabled(true);
                                }
                                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                            } else {
                                TransferInList.get(0).setStatus(res[0][0]);
                                TransferOutHeaderTableAdapter.updateTranOutStatus(res[0][0], transferID);
                                if (res[0][0].equals("RM")) {

                                    String pKey = TransferOutHeaderTableAdapter.getSingleId(transferID);
                                    item_list_new.clear();
                                    ArrayList<TransferOutDataModel> list = new ArrayList<>();
                                    list = TransferOutDetailTableAdapter.getAllTransferOutDetailsReconfirmData(pKey);
                                    for (int i = 0; i < list.size(); i++) {
                                        TransferOutDataModel model = new TransferOutDataModel();
                                        model.setItemCode(RouteItemsTableAdapter.getSingleItemCode(list.get(i).getItmId()));
                                        model.setItmId(list.get(i).getItmId());
                                        model.setCatId(list.get(i).getCatId());
                                        model.setSubCatId(list.get(i).getSubCatId());
                                        model.setTrnOutHUomQty(list.get(i).getTrnOutHUomQty());
                                        model.setTrnOutHUom(list.get(i).getTrnOutHUom());
                                        model.setTrnOutLUomQty(list.get(i).getTrnOutLUomQty());
                                        model.setTrnOutLUom(list.get(i).getTrnOutLUom());
                                        model.setConfirmHQty(list.get(i).getConfirmHQty());
                                        model.setConfirmLQty(list.get(i).getConfirmLQty());
                                        model.setConfirmLUOM(list.get(i).getConfirmLUOM());
                                        model.setConfirmHUOM(list.get(i).getConfirmHUOM());
                                        model.setWeighingItem(list.get(i).getWeighingItem());
                                        model.setIndex(String.valueOf(i));
                                        item_list_new.add(model);

                                    }

                                    for (int i = 0; i < item_list_new.size(); i++) {
                                        if (!item_list_new.get(i).getConfirmHQty().equals("0") || !item_list_new.get(i).getConfirmLQty().equals("0")) {
                                            Double tranOutqty = (Double.parseDouble(item_list_new.get(i).getConfirmHQty()) *
                                                    Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list_new.get(i).getItmId(), item_list_new.get(i).getConfirmHUOM()))) +
                                                    (Double.parseDouble(item_list_new.get(i).getConfirmLQty()) *
                                                            Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list_new.get(i).getItmId(), item_list_new.get(i).getConfirmLUOM())));
                                            StockTableAdapter.updateStockQty(Integer.parseInt(item_list_new.get(i).getItmId()), tranOutqty);
                                            ArrayList<TROUTBatchArrayList> model1 = TrOutBatchTableAdapter.getAllBatchDataTrout(item_list_new.get(i).getItmId(), transferID);
                                            for (int k = 0; k < model1.size(); k++) {
                                                StockBatchTableAdapter.update_Total_qtySub(model1.get(k).getItemId(), model1.get(k).getBatch_Code(), model1.get(k).getLiQty());
                                            }
                                        }
                                    }
                                    StockBatchTableAdapter.deleteZeroBatchQtyWithCount();
                                    //RouteTableAdapter.UpdateVatToVanSequence();
                                }
                                if (res[0][0].equals("RR") || res[0][0].equals("RM")) {
                                    transferID = "";
                                    transferStatus = "";
                                    relAddNew.setAlpha(1.0f);
                                    relAddNew.setEnabled(true);
                                    if (transOutSwipeRefresh.isRefreshing()) {
                                        transOutSwipeRefresh.setRefreshing(false);
                                        //transOutSwipeRefresh.setEnabled(true);
                                    }
                                    getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                                } else {
                                    transferStatus = res[0][0];
                                    callTransferOutDetailPhp();
                                }
                                transferOutHeaderAdapter.notifyItemChanged(0);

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

                }
                break;
                case "statusTag": {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (transOutSwipeRefresh.isRefreshing()) {
                            transOutSwipeRefresh.setRefreshing(false);
                            //transOutSwipeRefresh.setEnabled(true);
                        }
                        getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                        refreshData();


                    } else {
                        try {
                            String res[][] = CustomVolleyRequest.returnResponse(response, Constants.TransferOutStatusFlagJson, Constants.JSON_ARRAY_RESULT);

                            if (res[0][0].equals(transferStatus)) {
                                if (transOutSwipeRefresh.isRefreshing()) {
                                    transOutSwipeRefresh.setRefreshing(false);
                                    //transOutSwipeRefresh.setEnabled(true);
                                }
                                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                                refreshData();
                            } else {
                                TransferInList.get(0).setStatus(res[0][0]);
                                TransferOutHeaderTableAdapter.updateTranOutStatus(res[0][0], transferID);
                                if (res[0][0].equals("RM")) {

                                    String pKey = TransferOutHeaderTableAdapter.getSingleId(transferID);
                                    item_list_new.clear();
                                    ArrayList<TransferOutDataModel> list = new ArrayList<>();
                                    list = TransferOutDetailTableAdapter.getAllTransferOutDetailsReconfirmData(pKey);
                                    for (int i = 0; i < list.size(); i++) {
                                        TransferOutDataModel model = new TransferOutDataModel();
                                        model.setItemCode(RouteItemsTableAdapter.getSingleItemCode(list.get(i).getItmId()));
                                        model.setItmId(list.get(i).getItmId());
                                        model.setCatId(list.get(i).getCatId());
                                        model.setSubCatId(list.get(i).getSubCatId());
                                        model.setTrnOutHUomQty(list.get(i).getTrnOutHUomQty());
                                        model.setTrnOutHUom(list.get(i).getTrnOutHUom());
                                        model.setTrnOutLUomQty(list.get(i).getTrnOutLUomQty());
                                        model.setTrnOutLUom(list.get(i).getTrnOutLUom());
                                        model.setConfirmHQty(list.get(i).getConfirmHQty());
                                        model.setConfirmLQty(list.get(i).getConfirmLQty());
                                        model.setConfirmLUOM(list.get(i).getConfirmLUOM());
                                        model.setConfirmHUOM(list.get(i).getConfirmHUOM());
                                        model.setWeighingItem(list.get(i).getWeighingItem());
                                        model.setIndex(String.valueOf(i));
                                        item_list_new.add(model);

                                    }

                                    for (int i = 0; i < item_list_new.size(); i++) {
                                        if (item_list_new.get(i).getWeighingItem().equals("Y")){
                                            if (Double.parseDouble(item_list_new.get(i).getConfirmHQty())!=0 || Double.parseDouble(item_list_new.get(i).getConfirmLQty())!=0) {
                                                double tranOutqty = (Double.parseDouble(item_list_new.get(i).getConfirmHQty()) *
                                                        Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list_new.get(i).getItmId(), item_list_new.get(i).getConfirmHUOM()))) +
                                                        (Double.parseDouble(item_list_new.get(i).getConfirmLQty()) *
                                                                Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list_new.get(i).getItmId(), item_list_new.get(i).getConfirmLUOM())));
                                                StockTableAdapter.updateStockQty(Integer.parseInt(item_list_new.get(i).getItmId()), tranOutqty);
                                                ArrayList<TROUTBatchArrayList> model1 = TrOutBatchTableAdapter.getAllBatchDataTrout(item_list_new.get(i).getItmId(), transferID);
                                                for (int k = 0; k < model1.size(); k++) {
                                                    StockBatchTableAdapter.update_Total_qtySub(model1.get(k).getItemId(), model1.get(k).getBatch_Code(), model1.get(k).getLiQty());
                                                }

                                            }
                                        }
                                        else{
                                            if (!item_list_new.get(i).getConfirmHQty().equals("0") || !item_list_new.get(i).getConfirmLQty().equals("0")) {
                                                int tranOutqty = (Integer.parseInt(item_list_new.get(i).getConfirmHQty()) *
                                                        Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list_new.get(i).getItmId(), item_list_new.get(i).getConfirmHUOM()))) +
                                                        (Integer.parseInt(item_list_new.get(i).getConfirmLQty()) *
                                                                Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(item_list_new.get(i).getItmId(), item_list_new.get(i).getConfirmLUOM())));
                                                StockTableAdapter.updateStockQty(Integer.parseInt(item_list_new.get(i).getItmId()), tranOutqty);
                                                ArrayList<TROUTBatchArrayList> model1 = TrOutBatchTableAdapter.getAllBatchDataTrout(item_list_new.get(i).getItmId(), transferID);
                                                for (int k = 0; k < model1.size(); k++) {
                                                    StockBatchTableAdapter.update_Total_qtySub(model1.get(k).getItemId(), model1.get(k).getBatch_Code(), model1.get(k).getLiQty());
                                                }

                                            }
                                        }
                                    }
                                    StockBatchTableAdapter.deleteZeroBatchQtyWithCount();
                                    //RouteTableAdapter.UpdateVatToVanSequence();
                                }
                                if (res[0][0].equals("RR") || res[0][0].equals("RM")) {
                                    transferID = "";
                                    transferStatus = "";
                                    relAddNew.setAlpha(1.0f);
                                    relAddNew.setEnabled(true);
                                    if (transOutSwipeRefresh.isRefreshing()) {
                                        transOutSwipeRefresh.setRefreshing(false);
                                        //transOutSwipeRefresh.setEnabled(true);
                                    }
                                    getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                                } else {
                                    transferStatus = res[0][0];
                                    callTransferOutDetailPhp();
                                }
                                refreshData();
                                //  transferOutHeaderAdapter.notifyItemChanged(0);

                            }
                        }catch (Exception e) {
                            e.printStackTrace();
                            if (logFile != null) {
                                logFile.generateHeadLineLog("van van current ststus php" + Constants.TransferOutStatusFlagPHP);
                                logFile.generateKeyValueLog("response", response);
                                logFile.generateKeyValueLog("exception", e.toString());
                            }

                        }

                    }

                }
                break;
                case TransferOutTransferDetailNwTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (transOutSwipeRefresh.isRefreshing()) {
                            transOutSwipeRefresh.setRefreshing(false);
                            //transOutSwipeRefresh.setEnabled(true);
                        }
                        getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);

                    } else {
//                    try {
                        String res[][] = CustomVolleyRequest.returnResponse(response, Constants.TransferOutTransferDetailNwJson, Constants.JSON_ARRAY_RESULT);

                        if (transOutSwipeRefresh.isRefreshing()) {
                            transOutSwipeRefresh.setRefreshing(false);
                            //transOutSwipeRefresh.setEnabled(true);
                        }
                        getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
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
                            //   TrOutBatchTableAdapter.deleteBatchDataByLIHIDAndItemID(transferID,re[0]);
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

                        }
//                    }catch (Exception e) {
//                        e.printStackTrace();
//                        if (logFile != null) {
//                            logFile.generateHeadLineLog("van to van detail " + Constants.TransferOutTransferDetailNwPHP);
//                            logFile.generateKeyValueLog("response", response);
//                            logFile.generateKeyValueLog("exception", e.toString());
//                        }
//
//                    }


                    }

                }
                break;
                case transferInHeader_outTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar.isShowing()){
                            progressBar.dismiss();
                        }
                        SelectedOne ="OUT";
                        openScanner();
                        relAddNew.setAlpha(1f);
                        relAddNew.setEnabled(true);
                    } else {
                        try {
                            String res[][] = CustomVolleyRequest.returnResponse(response, Constants.transferInHeaderJson, Constants.JSON_ARRAY_RESULT);
                            if (res.length > 0) {

                                for (int i = 0; i < res.length; i++) {
                                    if (res[i][2].equals("IN") || res[i][2].equals("RC") || res[i][2].equals("SR")) {
                                        pKeyInVanToVan = "1";
                                    }
                                }
                                if (pKeyInVanToVan.equals("0")) {
                                    relAddNew.setAlpha(1f);
                                    relAddNew.setEnabled(true);
                                    SelectedOne ="OUT";
                                    openScanner();

                                } else {
                                    progressBar.dismiss();
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_an_transfer_in_request),
                                            getResources().getString(R.string.ok), "", "", null);
                                }

                            } else {
                                relAddNew.setAlpha(1f);
                                relAddNew.setEnabled(true);
                                openScanner();


                            }
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }
                        }catch (Exception e) {
                            e.printStackTrace();
                            if (logFile != null) {
                                logFile.generateHeadLineLog("van to van transfer in php :  " + Constants.transferInHeaderPHP);
                                logFile.generateKeyValueLog("response", response);
                                logFile.generateKeyValueLog("exception", e.toString());
                            }

                        }
                    }


                }
                break;
                case transferInHeaderTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {

                        if(supplementary.equals("qrCode")){
                            if (progressBar.isShowing()) {
                                progressBar.dismiss();
                            }
                            TransferInQrCodeDialogFragment dialogFragment = new TransferInQrCodeDialogFragment();
                            dialogFragment.show(getSupportFragmentManager(), "qrcode");
                        }

                    } else {
                        try {
                            String res[][] = CustomVolleyRequest.returnResponse(response, Constants.transferInHeaderJson, Constants.JSON_ARRAY_RESULT);
                            if (res.length > 0) {
                                if (supplementary.equals("qrCode")) {
                                    if (progressBar.isShowing()) {
                                        progressBar.dismiss();
                                    }
                                    for (int i = 0; i < res.length; i++) {
                                        if (res[i][2].equals("IN") || res[i][2].equals("RC") || res[i][2].equals("SR")) {
                                            pKeyInVanToVan = "1";
                                        }
                                    }
                                    if (pKeyInVanToVan.equals("0")) {
                                        TransferInQrCodeDialogFragment dialogFragment = new TransferInQrCodeDialogFragment();
                                        dialogFragment.show(getSupportFragmentManager(), "qrcode");

                                    } else {
                                        progressBar.dismiss();
                                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_an_transfer_in_request),
                                                getResources().getString(R.string.ok), "", "", null);
                                    }
                                } else {
                                    TransferInList.clear();
                                    t_in.clear();
                                    TransferInHeaderTableAdapter.delete();
                                    for (int i = 0; i < res.length; i++) {
                                        VanTransferDataModel model = new VanTransferDataModel();

                                        model.setTransferCode(res[i][0]);
                                        try {
                                            String inputDate = res[i][1];

                                            // 🔧 Fix invalid format: remove PM/AM if hour > 12
                                            inputDate = inputDate.replace(" AM", "").replace(" PM", "");

                                            // Replace " - " with space
                                            inputDate = inputDate.replace(" - ", " ");

                                            // Correct input format
                                            SimpleDateFormat inputFormat =
                                                    new SimpleDateFormat("dd MMM yyyy HH:mm", Locale.ENGLISH);

                                            SimpleDateFormat outputFormat =
                                                    new SimpleDateFormat("dd-MMM-yyyy | HH:mm", Locale.ENGLISH);

                                            Date date = inputFormat.parse(inputDate);

                                            String formattedDate = outputFormat.format(date);

                                            model.setDate(formattedDate);

                                        } catch (Exception e) {
                                            e.printStackTrace();
                                            model.setDate(res[i][1]); // fallback (VERY IMPORTANT)
                                        }


                                        // model.setTime(time[i]);
                                        model.setStatus(res[i][2]);
                                        model.setRoute(res[i][3]);
                                        model.setRouteName(res[i][4]);
                                        model.setHeaderID(res[i][5]);
                                        model.setInOrOut("IN");
                                        TransferInList.add(model);
                                        if (!res[i][2].equals("RM"))// || !res[i][2].equals("SC") || !res[i][2].equals("SR")|| !res[i][2].equals("RR"))
                                        {
                                            headID = res[i][0];
                                            transferStatus = res[i][2];

                                        }
                                        pkey = TransferInHeaderTableAdapter.insertAllTransferInHeaderData(model);
                                    }

                                    t_in.addAll(TransferInList);
                                    finalList.clear();
                                    finalList.addAll(t_out);
                                    finalList.addAll(t_in);
                                    tvTransferCount.setText(getString(R.string.all_with_count, finalList.size()));
                                    tvTransferOutCount.setText(getString(R.string.tout_with_count, t_out.size()));
                                    tvTransfertInCount.setText(getString(R.string.tin_with_count, t_in.size()));

                                    transferOutHeaderAdapter.notifyDataSetChanged();
                                    updateCardColors();
//                        tvSize.setText(res.length);
                                    //  tvSize.setText(String.valueOf(TransferInList.size()));
                                    if (transOutSwipeRefresh.isRefreshing()) {
                                        transOutSwipeRefresh.setRefreshing(false);
                                    }
                                    getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                                }
                            } else {
                                if (supplementary.equals("qrCode")) {
                                    if (progressBar.isShowing()) {
                                        progressBar.dismiss();
                                    }
                                    TransferInQrCodeDialogFragment dialogFragment = new TransferInQrCodeDialogFragment();
                                    dialogFragment.show(getSupportFragmentManager(), "qrcode");

                                }
                            }
                        }catch (Exception e) {
                            e.printStackTrace();
                            if (logFile != null) {
                                logFile.generateHeadLineLog("Van to van - transfer in header php :" + Constants.transferInHeaderPHP);
                                logFile.generateKeyValueLog("response", response);
                                logFile.generateKeyValueLog("exception", e.toString());
                            }

                        }
                    }


                    break;

                }

                case TransInRotProductsTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
                        if (progressBar.isShowing()){
                            progressBar.dismiss();
                        }
                        if (supplementary != null) {
                            Intent intent = new Intent(VanToVanHeaderActivity.this, TransferOutDetailActivity.class);
                            intent.putExtra("page", "addNew");
                            intent.putExtra("transferID","");
                            intent.putExtra("transDate", "");
                            intent.putExtra("transStatus","");
                            intent.putExtra("routeName","");
                            intent.putExtra("route_id", String.valueOf(supplementary));
                            startActivity(intent);
                        }

                    }
                    else {
                        try {
                            JSONObject jsonObject = new JSONObject(response);
                            JSONArray resultArray = jsonObject.getJSONArray("result");
                            TransferInRouteItemsTableAdapter.insertData(String.valueOf(resultArray));
                            if (progressBar.isShowing()){
                                progressBar.dismiss();
                            }
                            if (supplementary != null) {
                                Intent intent = new Intent(VanToVanHeaderActivity.this, TransferOutDetailActivity.class);
                                intent.putExtra("page", "addNew");
                                intent.putExtra("transferID","");
                                intent.putExtra("transDate", "");
                                intent.putExtra("transStatus","");
                                intent.putExtra("routeName","");
                                intent.putExtra("route_id", String.valueOf(supplementary));
                                startActivity(intent);
                            }

                        } catch (JSONException e) {
                            e.printStackTrace();
                            if (logFile != null) {
                                logFile.generateHeadLineLog("transfer in route products php :" + Constants.TransInRotProductsPHP);
                                logFile.generateKeyValueLog("response", response);
                                logFile.generateKeyValueLog("exception", e.toString());
                            }

                        }
                    }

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
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {

            case "statusTag": {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "", "");
                if (transOutSwipeRefresh.isRefreshing()) {
                    transOutSwipeRefresh.setRefreshing(false);
                    //transOutSwipeRefresh.setEnabled(true);
                }
                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                refreshData();
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.TransferOutStatusFlagPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
            }
            break;
            case TransferOutStatusFlagTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "", "");
                if (transOutSwipeRefresh.isRefreshing()) {
                    transOutSwipeRefresh.setRefreshing(false);
                    //transOutSwipeRefresh.setEnabled(true);
                }
                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.TransferOutStatusFlagPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
            }
            break;

            case TransferOutTransferDetailTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), " ", "");
                if (transOutSwipeRefresh.isRefreshing()) {
                    transOutSwipeRefresh.setRefreshing(false);
                    //transOutSwipeRefresh.setEnabled(true);
                }
                getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.TransferOutTransferDetailPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }
            }
            break;
            case transferInHeader_outTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "trasnferInCount", null);
                if (progressBar != null && progressBar.isShowing()) {
                    progressBar.setCancelable(true);
                    progressBar.dismiss();
                }
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.transferInHeaderPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }

            }
            break;
            case transferInHeaderTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "trasnferInCount", null);
                if (progressBar != null && progressBar.isShowing()) {
                    progressBar.setCancelable(true);
                    progressBar.dismiss();
                }
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.transferInHeaderPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }

            }
            break;
            case TransInRotProductsTag: {
                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "trasnferInCount", null);
                if (progressBar != null && progressBar.isShowing()) {
                    progressBar.setCancelable(true);
                    progressBar.dismiss();
                }
                if(logFile != null){
                    logFile.generateHeadLineLog( Constants.TransInRotProductsPHP);
                    logFile.generateKeyValueLog("Response", errorMessage);
                }

            }
            break;

        }
    }

    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {
        super.onPointerCaptureChanged(hasCapture);
    }



    private void TransferInRouteItems(String routeId) {
        String datakey = getString(R.string.datakey);
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + TransInRotProductsPHP)
                    .setKeys(TransInRotProductsRequestKeys)
                    .setValues(new String[]{routeId, datakey})
                    .setListener(this)
                    .setTag(TransInRotProductsTag)
                    .setSupplementary(routeId)
                    .setLogfile(true)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", "", null);
        }
    }

    //barcode
    public void openScanner() {
        IntentIntegrator integrator = new IntentIntegrator(VanToVanHeaderActivity.this);
        integrator.setDesiredBarcodeFormats(IntentIntegrator.QR_CODE);
        integrator.setPrompt(getResources().getString(R.string.scanning_code));
        integrator.setOrientationLocked(false);
        integrator.setRequestCode(BARCODE_SCAN_REQUEST_CODE);
        integrator.setCaptureActivity(CaptureActivityPortrait.class);
        integrator.initiateScan();
    }


    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        IntentResult result = IntentIntegrator.parseActivityResult(requestCode, resultCode, data);
        if (requestCode == BARCODE_SCAN_REQUEST_CODE) {
            if (resultCode == RESULT_OK) {
                if (data != null) {
                    String CodeResult = data.getStringExtra(Intents.Scan.RESULT);
                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.US);
                    String currentDateAndTime = sdf.format(new Date());
                    if (CodeResult.length() != 0) {
                        JSONObject jsonObject = null;
                        try {
                            jsonObject = new JSONObject(CodeResult);
                            boolean isValidQrCode = barcodeTimeValidation(jsonObject.optString("generatedDate"), currentDateAndTime);
                            if (isValidQrCode) {
                                if(jsonObject.optString("companyCode").equals(LoginSharedPref.getRotCompanyCode()))
                                {
                                    TransferInRouteItems(jsonObject.optString("routeId"));
                                }
                                else {
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.the_transaction_could_not_proceed_due_to_a_mismatch_in_company_code),
                                            getResources().getString(R.string.ok), "", "", null);
                                }



                            } else {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.qr_code_is_expired_please_generate_new_one),
                                        getResources().getString(R.string.ok), "", "", null);
                            }

                        } catch (JSONException e) {
                            e.printStackTrace();
                        }


                    }
                }
            }
        }

    }

    public boolean barcodeTimeValidation(String startDate, String EndDate) {

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");

        boolean strDate = true;
        try {
            Date d1 = sdf.parse(startDate);
            Date d2 = sdf.parse(EndDate);
            long difference_In_Time = d2.getTime() - d1.getTime();
            long difference_In_Seconds = (difference_In_Time / 1000) % 60;
            long difference_In_Minutes = (difference_In_Time / (1000 * 60)) % 60;
            long difference_In_Hours = (difference_In_Time / (1000 * 60 * 60)) % 24;
            long difference_In_Years = (difference_In_Time / (1000l * 60 * 60 * 24 * 365));
            long difference_In_Days = (difference_In_Time / (1000 * 60 * 60 * 24)) % 365;

            if (difference_In_Days == 0) {
                if (difference_In_Hours == 0) {
                    if (difference_In_Minutes <= 5) {
                        strDate = true;
                    } else {
                        strDate = false;
                    }
                } else {
                    strDate = false;
                }
            } else {
                strDate = false;
            }

//            strDate = difference_In_Hours + ":" + difference_In_Minutes ;
        } catch (ParseException e) {
            e.printStackTrace();
        }

        return strDate;
    }


}