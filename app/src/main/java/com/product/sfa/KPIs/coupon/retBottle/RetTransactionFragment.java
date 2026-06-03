package com.product.sfa.KPIs.coupon.retBottle;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.adapter.TransferInHeaderTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.ConstantsNew;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import javax.annotation.Nullable;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.ConstantsNew.BottleOverViewTag;
import static com.product.sfa.utils.volley.ConstantsNew.SelCouponReturnEmptyBottleHeaderTag;

public class RetTransactionFragment extends Fragment implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners {

    TextView tvSize;
    private RecyclerView rvItems;
    private ArrayList<ReturnBottleDataModel> TransferInList = new ArrayList<>();
    View view;
    public ProgressBar progressBar;

    RetTransactionAdapter TransferInHeaderAdapter;
    Context mContext;
    int pkey;
    String headID, transferStatus;
    SwipeRefreshLayout transferInSwipeRefresh;
   // ImageView ivGenerateQR;
    CardView ivGenerateQR;
    DatabaseHelper dbHandler;
    String pKeyInVanToVan = "0";
    private LogFile logFile;



    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        view = inflater.inflate(R.layout.ret_fragment, container, false);
        try{
        cast();
        initCustomerRecyclerView();

        listeners();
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
        callTransferInHeaderPhp();
    }


    @Override
    public void onAttach(@NonNull Context mContext) {

        super.onAttach(mContext);
        TransferInHeaderTableAdapter.init(mContext);

        this.mContext = mContext;
    }


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {

        }

    }




//    private void callHeaderDataPhp(){
//       // CheckNetworkStatus status = new CheckNetworkStatus(mContext);
//      //  if (status.isConnected() != null) {
//          /  {
//                progressBar.setCancelable(false);
//                progressBar.show();
//            }
//
//            callTransferInHeaderPhp();
//       // } else
//            {
//            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
//                    getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.UserListTag, null);
//        }
//    }


    private void callTransferInHeaderPhp() {
        try{
        CheckNetworkStatus status = new CheckNetworkStatus(mContext);
        if (status.isConnected() != null) {

            TransferInList.clear();
            new CustomVolleyRequest.Builder()
                    .with(mContext)
                    .setUrl(URLNEW + ConstantsNew.SelCouponReturnEmptyBottleHeaderPHP)
                    .setTag(SelCouponReturnEmptyBottleHeaderTag)
                    .setListener(this)
                    .setKeys(ConstantsNew.BottleOverViewKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId()})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
//        }
        }
        else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok),"", "",null);
        } } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


    }

    private void listeners() {
        transferInSwipeRefresh.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                callTransferInHeaderPhp();
            }
        });

    }




    private void cast() {
        dbHandler = new DatabaseHelper(mContext);
        rvItems = view.findViewById(R.id.rv_items_transfer_fragment);
        tvSize = view.findViewById(R.id.size);
        transferInSwipeRefresh = view.findViewById(R.id.sr_refresh_layout);
        ivGenerateQR = view.findViewById(R.id.rl_barcode);
        progressBar = new ProgressBar(mContext);
    }

    private void initCustomerRecyclerView() {
       try{
        setCustomerLayoutManager();
        TransferInHeaderAdapter = new RetTransactionAdapter(mContext, TransferInList, this);
        //TransferInHeaderAdapter = new TransferInHeaderAdapter(mContext, transferOut_list,this);
        rvItems.setAdapter(TransferInHeaderAdapter);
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
      try{
        switch (String.valueOf(tag)) {
            case SelCouponReturnEmptyBottleHeaderTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {


                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                    TransferInList.clear();
                    TransferInHeaderAdapter.notifyDataSetChanged();

                } else {
                    try {
                        String res[][] = CustomVolleyRequest.returnResponse(response, ConstantsNew.SelCouponReturnEmptyBottleHeaderJson, Constants.JSON_ARRAY_RESULT);
                        if (res.length > 0) {

                            TransferInList.clear();
                            for (int i = 0; i < res.length; i++) {
                                ReturnBottleDataModel model = new ReturnBottleDataModel();

                                model.setUdpID(res[i][0]);
                                model.setCusCode(res[i][1]);
                                // model.setTime(time[i]);
                                model.setCusName(res[i][2]);
                                model.setInvoiceID(res[i][3]);
                                model.setCre_ID(res[i][4]);
                                TransferInList.add(model);
                            }
                            TransferInHeaderAdapter.notifyDataSetChanged();
//                        tvSize.setText(res.length);
                            tvSize.setText(String.valueOf(TransferInList.size()));
                            if (transferInSwipeRefresh.isRefreshing()) {
                                transferInSwipeRefresh.setRefreshing(false);
                            }
                        }

                    }
                    catch (Exception e) {
                        e.printStackTrace();
                        if (logFile != null) {
                            logFile.generateHeadLineLog("coupon OverView" + ConstantsNew.BottleOverViewTag);
                            logFile.generateKeyValueLog("response", response);
                            logFile.generateKeyValueLog("exception", e.toString());
                        }

                    }
                }


                break;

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

     /*   switch (String.valueOf(tag)) {
            case selRouteTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                } else {
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.selRouteJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        for (int i = 0; i < res.length; i++) {
                            TransferOutDataModel model = new TransferOutDataModel();
                            model.setRot_ID(res[i][0]);
                            model.setRot_Code(res[i][1]);
                            model.setRot_Name(res[i][2]);
                            transferOut_list.add(model);
                        }
                        TransferInHeaderAdapter.notifyDataSetChanged();
                    }
                }
                break;

            }
        }*/


    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == ConstantsNew.BottleOverViewTag) {
            if (progressBar != null && progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( ConstantsNew.BottleOverViewPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), ConstantsNew.BottleOverViewTag);
        }
    }



}