package com.product.sfa.inventory.VanToVanTransfer.TransferIn;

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
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import javax.annotation.Nullable;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.volley.Constants.transferInHeaderTag;
import static com.product.sfa.utils.volley.Constants.vanToVanCurrentStatusTag;

public class TransferInFragment extends Fragment implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners {

    TextView tvSize;
    private RecyclerView rvItems;
    private ArrayList<VanTransferDataModel> TransferInList = new ArrayList<>();
    View view;
    public ProgressBar progressBar;

    private TransferInHeaderAdapter TransferInHeaderAdapter;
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

        view = inflater.inflate(R.layout.fragment_transfer_in, container, false);
         try{
        cast();
        initCustomerRecyclerView();

        listeners();
         } catch (Exception ex) {
             ex.printStackTrace();
             StackTraceElement element = ex.getStackTrace()[0];
             String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
             String fullMessage = String.valueOf(ex) + "\n" + location;
             showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

         }

        return view;
    }

    @Override
    public void onResume() {
        try{
        super.onResume();
        callTransferInHeaderPhp("dataFetching");
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

        }
    }


    @Override
    public void onAttach(@NonNull Context mContext) {
        try{

        super.onAttach(mContext);
        TransferInHeaderTableAdapter.init(mContext);

        this.mContext = mContext;
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

        }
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


    private void callTransferInHeaderPhp(String type) {
        try{
        CheckNetworkStatus status = new CheckNetworkStatus(mContext);
        if (status.isConnected() != null) {
            if (type.equals("qrCode")) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
            TransferInList.clear();
            new CustomVolleyRequest.Builder()
                    .with(mContext)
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

    private void listeners() {
        try{
        transferInSwipeRefresh.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            @Override
            public void onRefresh() {
                callTransferInHeaderPhp("dataFetching");
                /*if(!transferStatus.equals("RM")){
                    callTransferInStatusPhp();
                }else{
                    if(transferInSwipeRefresh.isRefreshing()) {
                        transferInSwipeRefresh.setRefreshing(false);
                    }
                }*/


            }
        });
        ivGenerateQR.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                callTransferInHeaderPhp("qrCode");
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


    private void callTransferInStatusPhp() {

        new CustomVolleyRequest.Builder()
                .with(mContext)
                .setUrl(URL + Constants.vanToVanCurrentStatusPHP)
                .setTag(vanToVanCurrentStatusTag)
                .setListener(this)
                .setKeys(Constants.vanToVanCurrentStatusKeys)
                .setValues(new String[]{headID, getString(R.string.datakey)})
                .setSupplementary(null)
                .setLogfile(true)
                .start();
//        }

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
        TransferInHeaderAdapter = new TransferInHeaderAdapter(mContext, TransferInList, this);
        //TransferInHeaderAdapter = new TransferInHeaderAdapter(mContext, transferOut_list,this);
        rvItems.setAdapter(TransferInHeaderAdapter);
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
            case transferInHeaderTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {

                    if(supplementary.equals("qrCode")){
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        TransferInQrCodeDialogFragment dialogFragment = new TransferInQrCodeDialogFragment();
                        dialogFragment.show(getActivity().getSupportFragmentManager(), "qrcode");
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
                                    dialogFragment.show(getActivity().getSupportFragmentManager(), "qrcode");

                                } else {
                                    progressBar.dismiss();
                                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_an_transfer_in_request),
                                            getResources().getString(R.string.ok), "", "", null);
                                }
                            } else {
                                TransferInList.clear();
                                TransferInHeaderTableAdapter.delete();
                                for (int i = 0; i < res.length; i++) {
                                    VanTransferDataModel model = new VanTransferDataModel();

                                    model.setTransferCode(res[i][0]);
                                    model.setDate(res[i][1]);
                                    // model.setTime(time[i]);
                                    model.setStatus(res[i][2]);
                                    model.setRoute(res[i][3]);
                                    model.setRouteName(res[i][4]);
                                    model.setHeaderID(res[i][5]);
                                    TransferInList.add(model);
                                    if (!res[i][2].equals("RM"))// || !res[i][2].equals("SC") || !res[i][2].equals("SR")|| !res[i][2].equals("RR"))
                                    {
                                        headID = res[i][0];
                                        transferStatus = res[i][2];

                                    }
                                    pkey = TransferInHeaderTableAdapter.insertAllTransferInHeaderData(model);
                                }
                                TransferInHeaderAdapter.notifyDataSetChanged();
//                        tvSize.setText(res.length);
                                tvSize.setText(String.valueOf(TransferInList.size()));
                                if (transferInSwipeRefresh.isRefreshing()) {
                                    transferInSwipeRefresh.setRefreshing(false);
                                }
                            }
                        } else {
                            if (supplementary.equals("qrCode")) {
                                if (progressBar.isShowing()) {
                                    progressBar.dismiss();
                                }
                                TransferInQrCodeDialogFragment dialogFragment = new TransferInQrCodeDialogFragment();
                                dialogFragment.show(getActivity().getSupportFragmentManager(), "qrcode");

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
            case vanToVanCurrentStatusTag: {
                try {
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.vanToVanCurrentStatusJson, Constants.JSON_ARRAY_RESULT);
                    if (res[0][0].equals(transferStatus)) {
                        if (transferInSwipeRefresh.isRefreshing()) {
                            transferInSwipeRefresh.setRefreshing(false);
                        }
                    } else {
                        TransferInList.get(0).setStatus(res[0][0]);
                        TransferInHeaderTableAdapter.updateUploadStatusTransferIn(headID, res[0][0]);
                        transferStatus = res[0][0];
                        TransferInHeaderAdapter.notifyItemChanged(0);
                        //call detail php heree...
                    }
                    if (transferInSwipeRefresh.isRefreshing()) {
                        transferInSwipeRefresh.setRefreshing(false);
                    }
                }catch (Exception e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog("Van to van current status php : " + Constants.vanToVanCurrentStatusPHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());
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
        if (tag == Constants.transferInHeaderTag) {
            if (progressBar != null && progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.transferInHeaderPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.transferInHeaderTag);
        }
        else if (tag == Constants.vanToVanCurrentStatusTag) {
            if (transferInSwipeRefresh.isRefreshing()) {
                transferInSwipeRefresh.setRefreshing(false);
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.vanToVanCurrentStatusPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.transferInHeaderTag);
        }
    }



}