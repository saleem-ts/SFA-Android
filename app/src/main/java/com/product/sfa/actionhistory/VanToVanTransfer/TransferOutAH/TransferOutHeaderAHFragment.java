package com.product.sfa.actionhistory.VanToVanTransfer.TransferOutAH;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.inventory.VanToVanTransfer.TransferIn.VanTransferDataModel;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;

import com.product.sfa.utils.sqlite.adapter.TransferOutDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TransferOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteDetailsTableAdapter;
import java.util.ArrayList;

public class TransferOutHeaderAHFragment extends Fragment{
    RelativeLayout relAddNew;
    View view;
    TextView tvTransferOutCount, tvNoData;
    Context mContext;
    ProgressBar progressBar;
    SwipeRefreshLayout transOutSwipeRefresh;
    String transferID = "";
    String transferStatus = "";
    private RecyclerView rvItems;
    private ArrayList<VanTransferDataModel> TransferInList = new ArrayList<>();
    private TransferOutHeaderAHAdapter transferOutHeaderAdapter;
    private LogFile logFile;
    LinearLayout liDivider;
    String pkeyVantovan = "0";
    LinearLayout lin_divider_add;
    Animation fadeInAnimation;


    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        RouteDetailsTableAdapter.init(context);

    }


    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        TransferOutHeaderTableAdapter.init(mContext);
        TransferOutDetailTableAdapter.init(mContext);
        RouteDetailsTableAdapter.init(mContext);
        view = inflater.inflate(R.layout.fragment_transfer_out_header, container, false);

        cast();
        initCustomerRecyclerView();
        listeners();

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        getTransferOutHeaderData();
        relAddNew.setVisibility(View.GONE);
        lin_divider_add.setVisibility(View.GONE);

    }

    private void listeners() {
    }

    private void cast() {
        relAddNew = view.findViewById(R.id.rl_add_activity);
        tvTransferOutCount = view.findViewById(R.id.tv_size);
        transOutSwipeRefresh = view.findViewById(R.id.sr_refresh_layout);
        liDivider = view.findViewById(R.id.lin_divider_add);
        tvNoData = view.findViewById(R.id.tv_nodata_vanstock_gs);
        lin_divider_add = view.findViewById(R.id.lin_divider_add);
        progressBar = new ProgressBar(mContext);
        fadeInAnimation = AnimationUtils.loadAnimation(mContext, R.anim.dim_and_restore);


        new DismissKeyboard(getActivity(), view.findViewById(R.id.rl_tran_out_layout));
    }

    private void initCustomerRecyclerView() {
        rvItems = view.findViewById(R.id.rv_items_transfer_fragment);
        setCustomerLayoutManager();
        transferOutHeaderAdapter = new TransferOutHeaderAHAdapter(mContext, TransferInList);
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

    private void getTransferOutHeaderData() {
        TransferInList.clear();
        ArrayList<VanTransferDataModel> list = new ArrayList<>();
        list.addAll(TransferOutHeaderTableAdapter.getAllTransferOutAHHeaderData());
        for (int i = 0; i < list.size(); i++) {
            VanTransferDataModel model = new VanTransferDataModel();
            model.setTransferCode(list.get(i).getTransferCode());
            model.setRouteId(list.get(i).getRouteId());
            model.setDate(list.get(i).getDate());
            model.setTime(list.get(i).getTime());
            model.setStatus(list.get(i).getStatus());
            model.setRouteName(RouteDetailsTableAdapter.getSingleRouteName(list.get(i).getRouteId()));
            model.setRoute(RouteDetailsTableAdapter.getSingleRouteCode(list.get(i).getRouteId()));
            TransferInList.add(model);
        }
        tvTransferOutCount.setText(String.valueOf(list.size()));
        transferOutHeaderAdapter.notifyDataSetChanged();
    }

}