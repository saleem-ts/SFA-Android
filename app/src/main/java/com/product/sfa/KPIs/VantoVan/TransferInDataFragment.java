package com.product.sfa.KPIs.VantoVan;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.product.sfa.R;
import com.product.sfa.inventory.VanToVanTransfer.TransferIn.VanTransferDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.adapter.TransferInHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteDetailsTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.volley.Constants.GetvtnTransferInHeader;
import static com.product.sfa.utils.volley.Constants.GetvtnTransferInHeaderKeys;
import static com.product.sfa.utils.volley.Constants.GetvtnTransferInHeaderTag;
import static com.product.sfa.utils.volley.Constants.GetvtnTransferOutHeader;
import static com.product.sfa.utils.volley.Constants.GetvtnTransferOutHeaderKeys;
import static com.product.sfa.utils.volley.Constants.GetvtnTransferOutHeaderTag;

public class TransferInDataFragment  extends Fragment implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack{

    TextView tvSize;
    private RecyclerView rvItems;
    private ArrayList<VanTransferDataModel> TransferInList = new ArrayList<>();
    View view;
    public ProgressBar progressBar;
    CardView cvScan;
    TransferInDataAdapter TransferInAdapter;
    Context mContext;
    int pkey;
    String headID, transferStatus;
    SwipeRefreshLayout transferInSwipeRefresh;
    DatabaseHelper dbHandler;



    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        TransferInHeaderTableAdapter.init(mContext);
        RouteDetailsTableAdapter.init(mContext);
        view = inflater.inflate(R.layout.fragment_transfer_in, container, false);

        cast();
        initCustomerRecyclerView();

        listeners();

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        cvScan.setVisibility(View.GONE);
        getItemData();
    }
    private void getItemData() {
        CheckNetworkStatus status = new CheckNetworkStatus(mContext);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(mContext)
                    .setUrl(MyApplication.URLNEW + GetvtnTransferInHeader)
                    .setTag(GetvtnTransferInHeaderTag)
                    .setListener(this)
                    .setKeys(GetvtnTransferInHeaderKeys)
                    .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(), LoginSharedPref.getUsrId(),LoginSharedPref.getRouteId() })
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(mContext.getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }

//        ArrayList<VanTransferDataModel> list = new ArrayList<>();
//        list.addAll(TransferInHeaderTableAdapter.getAllTransferInAHHeaderData());
//        TransferInList.clear();
//        for(int i=0;i< list.size();i++)
//        {
//            VanTransferDataModel model = new VanTransferDataModel();
//            model.setTransferCode(list.get(i).getTransferCode());
//            model.setDate(list.get(i).getDate());
//            // model.setTime(time[i]);
//            model.setStatus(list.get(i).getStatus());
//            model.setRoute(list.get(i).getRouteId());
//            model.setRouteName(RouteDetailsTableAdapter.getSingleRouteName(list.get(i).getRouteId()));
//            model.setHeaderID(list.get(i).getHeaderID());
//            TransferInList.add(model);
//        }
//        tvSize.setText(String.valueOf(list.size()));
//        TransferInAdapter.notifyDataSetChanged();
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





    private void listeners() {


    }



    private void cast() {
        dbHandler = new DatabaseHelper(mContext);
        rvItems = view.findViewById(R.id.rv_items_transfer_fragment);
        tvSize = view.findViewById(R.id.size);
        transferInSwipeRefresh = view.findViewById(R.id.sr_refresh_layout);
        cvScan = view.findViewById(R.id.rl_barcode);

    }

    private void initCustomerRecyclerView() {

        setCustomerLayoutManager();
        TransferInAdapter = new TransferInDataAdapter(mContext, TransferInList);
        rvItems.setAdapter(TransferInAdapter);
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
            case GetvtnTransferInHeaderTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
//                    if (progressBar.isShowing()) {
//                        progressBar.dismiss();
//                    }
//                    tvNoData.setVisibility(View.VISIBLE);
                    TransferInAdapter.notifyDataSetChanged();

                } else {
//                    tvNoData.setVisibility(View.GONE);
                    TransferInList.clear();
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetvtnTransferInHeaderJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {
                        VanTransferDataModel model = new VanTransferDataModel();
                        model.setId(res[i][0]);
                        model.setHeaderId(res[i][1]);
                        model.setRoute(res[i][2]);
                        model.setRouteName(res[i][3]);
                        model.setStatus(res[i][4]);
                        model.setDate(res[i][5]);
                        model.setTime(res[i][6]);
                        TransferInList.add(model);
                    }
                    TransferInAdapter.notifyDataSetChanged();
                    tvSize.setText(String.valueOf(TransferInList.size()));

//                        progressBar.dismiss();
//                    }
                }
            }
            break;
        }

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == GetvtnTransferInHeaderTag) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetvtnTransferInHeaderTag);
        }
    }
}
