package com.product.sfa.KPIs.VantoVan;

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
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.product.sfa.R;
import com.product.sfa.actionhistory.VanToVanTransfer.TransferOutAH.TransferOutHeaderAHAdapter;
import com.product.sfa.inventory.VanToVanTransfer.TransferIn.VanTransferDataModel;
import com.product.sfa.inventory.inventoryreconfirmation.invreconfirmdetail.InvReconfirmDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.TransferOutDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TransferOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteDetailsTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import javax.annotation.Nullable;

import static com.product.sfa.utils.volley.Constants.GetInvRecHeader;
import static com.product.sfa.utils.volley.Constants.GetInvRecHeaderRequestKeys;
import static com.product.sfa.utils.volley.Constants.GetInvRecHeaderTag;
import static com.product.sfa.utils.volley.Constants.GetvtnTransferOutHeader;
import static com.product.sfa.utils.volley.Constants.GetvtnTransferOutHeaderKeys;
import static com.product.sfa.utils.volley.Constants.GetvtnTransferOutHeaderTag;

public class TransferOutDataFragment extends Fragment implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack{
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
    private TransferOutDataAdapter transferOutAdapter;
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
        transferOutAdapter = new TransferOutDataAdapter(mContext, TransferInList);
        rvItems.setAdapter(transferOutAdapter);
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
        CheckNetworkStatus status = new CheckNetworkStatus(mContext);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(mContext)
                    .setUrl(MyApplication.URLNEW + GetvtnTransferOutHeader)
                    .setTag(GetvtnTransferOutHeaderTag)
                    .setListener(this)
                    .setKeys(GetvtnTransferOutHeaderKeys)
                    .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(),LoginSharedPref.getUsrId(),LoginSharedPref.getRouteId()})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(mContext.getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
//        TransferInList.clear();
//        ArrayList<VanTransferDataModel> list = new ArrayList<>();
//        list.addAll(TransferOutHeaderTableAdapter.getAllTransferOutAHHeaderData());
//        for (int i = 0; i < list.size(); i++) {
//            VanTransferDataModel model = new VanTransferDataModel();
//            model.setTransferCode(list.get(i).getTransferCode());
//            model.setRouteId(list.get(i).getRouteId());
//            model.setDate(list.get(i).getDate());
//            model.setTime(list.get(i).getTime());
//            model.setStatus(list.get(i).getStatus());
//            model.setRouteName(RouteDetailsTableAdapter.getSingleRouteName(list.get(i).getRouteId()));
//            model.setRoute(RouteDetailsTableAdapter.getSingleRouteCode(list.get(i).getRouteId()));
//            TransferInList.add(model);
//        }
//        tvTransferOutCount.setText(String.valueOf(list.size()));
//        transferOutAdapter.notifyDataSetChanged();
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
            case GetvtnTransferOutHeaderTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    tvNoData.setVisibility(View.VISIBLE);
                    transferOutAdapter.notifyDataSetChanged();

                } else {
                    tvNoData.setVisibility(View.GONE);
                    TransferInList.clear();
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetvtnTransferOutHeaderJson,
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
                    transferOutAdapter.notifyDataSetChanged();
                    tvTransferOutCount.setText(String.valueOf(TransferInList.size()));
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                }
            }
            break;
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag == GetvtnTransferOutHeaderTag) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetvtnTransferOutHeaderTag);
        }
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(mContext)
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
}
