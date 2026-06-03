package com.product.sfa.inventory.Asset.AssetinVan;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.product.sfa.R;
import com.product.sfa.inventory.VanToVanTransfer.TransferOut.TempTrOutBatchTableAdapter;
import com.product.sfa.inventory.VanToVanTransfer.TransferOut.TrOutBatchTableAdapter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TransferInRouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TransferOutDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TransferOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteDetailsTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.ConstantsNew;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import javax.annotation.Nullable;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetAssetInVanTag;
import static com.product.sfa.utils.volley.Constants.GetAssetReturnDataTag;
import static com.product.sfa.utils.volley.Constants.TransInRotProductsTag;
import static com.product.sfa.utils.volley.Constants.TransferOutStatusFlagTag;
import static com.product.sfa.utils.volley.Constants.TransferOutTransferDetailTag;
import static com.product.sfa.utils.volley.Constants.lastThirtyHeaderAPJson;
import static com.product.sfa.utils.volley.Constants.transferInHeaderTag;
import static com.product.sfa.utils.volley.ConstantsNew.GetAssetReturnedvanDataTag;

public class AssetInvanReturnedFragment extends Fragment
        implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners {
    RelativeLayout relAddNew;
    View view;
    TextView tvTransferOutCount, tvNoData,tvtitle;
    Context mContext;
    ProgressBar progressBar;
    SwipeRefreshLayout transOutSwipeRefresh;
    String transferID = "";
    String transferStatus = "";
    private RecyclerView rvItems;
    private ArrayList<AssetInvanstockDataModel> assetlist = new ArrayList<>();
    private AssetInVanReturnedAdapter transferOutHeaderAdapter;
    private LogFile logFile;
    LinearLayout liDivider;
    String[] assetname = {"Jw Marious Marquit Hotel","Jw Marious Marquit Hotel ","Jw Marious Marquit Hotel"};
    String[] assetcode = {"Jw-15000","Jw-15000 ","Jw-15000"};
    String[] cuscode = {"cus-15000","cus-15000 ","cus-15000"};
    String[] aahname = {"name12","name12-15000 ","name1215000"};

    String pkeyVantovan = "0";
    String pKeyInVanToVan = "0";
    private final int BARCODE_SCAN_REQUEST_CODE = 101;
    LanguageManager languageManager;
    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        RouteDetailsTableAdapter.init(context);

    }


    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
       try{
        TransferOutHeaderTableAdapter.init(mContext);
        TransferOutDetailTableAdapter.init(mContext);
        TempTrOutBatchTableAdapter.init(mContext);
        TrOutBatchTableAdapter.init(mContext);
        StockTableAdapter.init(mContext);
        StockBatchTableAdapter.init(mContext);
        RouteDetailsTableAdapter.init(mContext);
        TransferInRouteItemsTableAdapter.init(mContext);
        view = inflater.inflate(R.layout.fragmentready_to_deliver, container, false);
        StockBatchTableAdapter.deleteQtyZero();
        cast();
        tvtitle.setText(getResources().getString(R.string.returned_assets));
        initCustomerRecyclerView();
        listeners();
        AssetReadyTodeliver();
       } catch (Exception ex) {
           ex.printStackTrace();
           StackTraceElement element = ex.getStackTrace()[0];
           String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
           String fullMessage = String.valueOf(ex) + "\n" + location;
           showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
       }
        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
//        AssetReadyTodeliver();

    }

    @TargetApi(Build.VERSION_CODES.N)
    private void listeners() {



//
//        transOutSwipeRefresh.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
//            @Override
//            public void onRefresh() {
////                transOutSwipeRefresh.setEnabled(false);
//                requireActivity().getWindow().setFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
//
//                if (!(transferStatus.equals("RM"))) {
//                    AssetReadyTodeliver();
//                } else {
//                    if (transOutSwipeRefresh.isRefreshing()) {
//                        transOutSwipeRefresh.setRefreshing(false);
//                        //transOutSwipeRefresh.setEnabled(true);
//                        requireActivity(). getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
//                    }
//                }
//            }
//        });
    }
    private void AssetReadyTodeliver() {
//        assetlist.clear();
//        for(int i=0;i< assetname.length;i++)
//        {
//            AssetInvanstockDataModel model = new AssetInvanstockDataModel();
//
//            model.setAst_Code(assetcode[i]);
//            model.setAst_Name(assetname[i]);
//            model.setCus_Code(cuscode[i]);
//            model.setAah_Name(aahname[i]);
//
//            assetlist.add(model); //saving data into arraylist
//
//        }
//        transferOutHeaderAdapter.notifyDataSetChanged();
//        tvTransferOutCount.setText(String.valueOf(assetlist.size()));
                //notify to the adapater
        try{
        CheckNetworkStatus status = new CheckNetworkStatus(mContext);
        if (status.isConnected() != null) {
//            progressBar.setCancelable(false);
//            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(mContext)
                    .setUrl(URLNEW + ConstantsNew.GetAssetReturnedvanDataPhp)
                    .setTag(GetAssetReturnedvanDataTag)
                    .setListener(this)
                    .setKeys(ConstantsNew.GetAssetReturnedvanDataKeys)
                    .setValues(new String[]{"",LoginSharedPref.getRouteId()})
                    .setLogfile(true)
                    .start();
        } else {
            if (transOutSwipeRefresh.isRefreshing()) {
                transOutSwipeRefresh.setRefreshing(false);
                //transOutSwipeRefresh.setEnabled(true);
                requireActivity(). getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);

            }
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.Try_Again), getResources().getString(R.string.Discard), "", null);
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
        }

    private void cast() {
        try{
        tvTransferOutCount = view.findViewById(R.id.tv_size);
        transOutSwipeRefresh = view.findViewById(R.id.sr_refresh_layout);
        liDivider = view.findViewById(R.id.lin_divider_add);
        tvtitle = view.findViewById(R.id.tv_nodata_vanstock_gs);
        tvNoData = view.findViewById(R.id.text_transfer);
        progressBar = new ProgressBar(mContext);
        languageManager = new LanguageManager(mContext);

        new DismissKeyboard(getActivity(), view.findViewById(R.id.rl_tran_out_layout));
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    private void initCustomerRecyclerView() {
        rvItems = view.findViewById(R.id.rv_items_transfer_fragment);
        setCustomerLayoutManager();
        transferOutHeaderAdapter = new AssetInVanReturnedAdapter(mContext, assetlist);
        rvItems.setAdapter(transferOutHeaderAdapter);
    }

    private void setCustomerLayoutManager() {
        rvItems.setLayoutManager(
                new LinearLayoutManager(
                        getContext(),
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }














    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(mContext)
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

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case GetAssetReturnedvanDataTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
//                    if (progressBar != null && progressBar.isShowing() && isAdded() && getActivity() != null) {
//                        progressBar.dismiss();
//                    }
                    if (transOutSwipeRefresh.isRefreshing()) {
                        transOutSwipeRefresh.setRefreshing(false);
                        //transOutSwipeRefresh.setEnabled(true);
                        requireActivity(). getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
                    }
                    tvTransferOutCount.setText("0");
                    tvNoData.setVisibility(View.VISIBLE);
                } else {
                    try {
                        assetlist.clear();
                        tvNoData.setVisibility(View.GONE);

                        String res[][] = CustomVolleyRequest.returnResponse(response, ConstantsNew.GetAssetReturnedvanDataVanJson, Constants.JSON_ARRAY_RESULT);
                        for (int i = 0; i < res.length; i++) {
                            AssetInvanstockDataModel model1 = new AssetInvanstockDataModel();
                            model1.setAst_Code(res[i][2]);
                            model1.setCus_Code(res[i][4]);
                            model1.setAah_Name(res[i][9]);
                            model1.setCreatedDate(res[i][8]);
                            model1.setAah_SerialNumber(res[i][7]);
                            if(languageManager.getLang().equals("en")) {
                                model1.setAst_Name(res[i][5]);
                                model1.setCusname(res[i][17]);

                            }else
                            {
                                model1.setAst_Name(res[i][21]);
                                model1.setCusname(res[i][20]);
                            }

                            assetlist.add(model1);
                        }

                        transferOutHeaderAdapter.notifyDataSetChanged();
                        tvTransferOutCount.setText(String.valueOf(assetlist.size()));

//                        Log.d("ProgressCheck", "Data parsed, dismissing progress");
//                        if (progressBar != null && progressBar.isShowing() && isAdded() && getActivity() != null) {
//                            progressBar.dismiss();
//                        }

                    } catch (Exception e) {
                        Log.e("ParseError", "Exception in parsing asset response", e);

                        // Always dismiss on exception
//                        if (progressBar != null && progressBar.isShowing() && isAdded() && getActivity() != null) {
//                            progressBar.dismiss();
//                        }
                    }
                }

            }
            break;

        }
    }






    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
//        switch (String.valueOf(tag)) {
//
//            case "statusTag": {
//                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "", "");
//                if (transOutSwipeRefresh.isRefreshing()) {
//                    transOutSwipeRefresh.setRefreshing(false);
//                    //transOutSwipeRefresh.setEnabled(true);
//                    requireActivity(). getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
//                }
//                if(logFile != null){
//                    logFile.generateHeadLineLog( Constants.TransferOutStatusFlagPHP);
//                    logFile.generateKeyValueLog("Response", errorMessage);
//                }
//            }
//            break;
//            case TransferOutStatusFlagTag: {
//                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "", "");
//                if (transOutSwipeRefresh.isRefreshing()) {
//                    transOutSwipeRefresh.setRefreshing(false);
//                    //transOutSwipeRefresh.setEnabled(true);
//                    requireActivity(). getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
//                }
//                if(logFile != null){
//                    logFile.generateHeadLineLog( Constants.TransferOutStatusFlagPHP);
//                    logFile.generateKeyValueLog("Response", errorMessage);
//                }
//            }
//            break;
//
//            case TransferOutTransferDetailTag: {
//                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), " ", "");
//                if (transOutSwipeRefresh.isRefreshing()) {
//                    transOutSwipeRefresh.setRefreshing(false);
//                    //transOutSwipeRefresh.setEnabled(true);
//                    requireActivity(). getWindow().clearFlags(WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE);
//                }
//                if(logFile != null){
//                    logFile.generateHeadLineLog( Constants.TransferOutTransferDetailPHP);
//                    logFile.generateKeyValueLog("Response", errorMessage);
//                }
//            }
//            break;
//            case transferInHeaderTag: {
//                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "trasnferInCount", null);
//                if (progressBar != null && progressBar.isShowing()) {
//                    progressBar.setCancelable(true);
//                    progressBar.dismiss();
//                }
//                if(logFile != null){
//                    logFile.generateHeadLineLog( Constants.transferInHeaderPHP);
//                    logFile.generateKeyValueLog("Response", errorMessage);
//                }
//
//            }
//            break;
//            case TransInRotProductsTag: {
//                showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "trasnferInCount", null);
//                if (progressBar != null && progressBar.isShowing()) {
//                    progressBar.setCancelable(true);
//                    progressBar.dismiss();
//                }
//                if(logFile != null){
//                    logFile.generateHeadLineLog( Constants.TransInRotProductsPHP);
//                    logFile.generateKeyValueLog("Response", errorMessage);
//                }
//
//            }
//            break;
//
//        }
    }








}