package com.product.sfa.actionhistory.VanToVanTransfer.TransferInAH;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.inventory.VanToVanTransfer.TransferIn.VanTransferDataModel;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.DatabaseHelper;
import com.product.sfa.utils.sqlite.adapter.TransferInHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteDetailsTableAdapter;

import java.util.ArrayList;

public class TransferInAHFragment extends Fragment implements  CustomAlertDialog.OnAlertButtonClickListeners {

    TextView tvSize;
    private RecyclerView rvItems;
    private ArrayList<VanTransferDataModel> TransferInList = new ArrayList<>();
    View view;
    public ProgressBar progressBar;
    CardView cvScan;
    TransferInHeaderAHAdapter TransferInHeaderAHAdapter;
    Context mContext;
    int pkey;
    String headID, transferStatus;
    SwipeRefreshLayout transferInSwipeRefresh;
    DatabaseHelper dbHandler;



    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        TransferInHeaderTableAdapter.init(mContext);
        view = inflater.inflate(R.layout.fragment_transfer_in, container, false);
        RouteDetailsTableAdapter.init(mContext);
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

        ArrayList<VanTransferDataModel> list = new ArrayList<>();
        list.addAll(TransferInHeaderTableAdapter.getAllTransferInAHHeaderData());
        TransferInList.clear();
        for(int i=0;i< list.size();i++)
        {
            VanTransferDataModel model = new VanTransferDataModel();
            model.setTransferCode(list.get(i).getTransferCode());
            model.setDate(list.get(i).getDate());
            // model.setTime(time[i]);
            model.setStatus(list.get(i).getStatus());
            model.setRoute(list.get(i).getRouteId());
            model.setRouteName(list.get(i).getRouteName());
            model.setHeaderID(list.get(i).getHeaderID());
            TransferInList.add(model);
        }
        tvSize.setText(String.valueOf(list.size()));
        TransferInHeaderAHAdapter.notifyDataSetChanged();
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
        TransferInHeaderAHAdapter = new TransferInHeaderAHAdapter(mContext, TransferInList);
        //TransferInHeaderAdapter = new TransferInHeaderAdapter(mContext, transferOut_list,this);
        rvItems.setAdapter(TransferInHeaderAHAdapter);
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


}