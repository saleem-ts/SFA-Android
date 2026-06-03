package com.product.sfa.KPIs.activecoupons;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.customerprofile.securityDeposit.SecurityDepositAdapter;
import com.product.sfa.customer.customeroperation.customerprofile.securityDeposit.SecurityDepositArrayList;
import com.product.sfa.inventory.VanToVanTransfer.TransferOut.TempTrOutBatchTableAdapter;
import com.product.sfa.inventory.VanToVanTransfer.TransferOut.TrOutBatchTableAdapter;
import com.product.sfa.inventory.coupons.couponCollection.CouponCollectionDataModel;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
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
import static com.product.sfa.utils.volley.ConstantsNew.CouponSecurityDepositDetailTag;
import static com.product.sfa.utils.volley.ConstantsNew.SelActiveCouponsTag;

public class CurrentRBStockFragmentKPI extends Fragment
        implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners {
    View view;
    TextView tvTransferOutCount, tvNoData;
    Context mContext;
    ProgressBar progressBar;
    SwipeRefreshLayout transOutSwipeRefresh;
    private RecyclerView rvItems;
    private ArrayList<SecurityDepositArrayList> assetlist = new ArrayList<>();
    private SecurityDepositAdapter securityDepositAdapter;
    private LogFile logFile;
    LinearLayout liDivider;
    String customerId,page;
    String[] assetname = {"Jw Marious Marquit Hotel","Jw Marious Marquit Hotel ","Jw Marious Marquit Hotel"};
    String[] assetcode = {"Jw-15000","Jw-15000 ","Jw-15000"};
    String[] cuscode = {"cus-15000","cus-15000 ","cus-15000"};
    String[] aahname = {"name12","name12-15000 ","name1215000"};

    String pkeyVantovan = "0";
    String pKeyInVanToVan = "0";
    private final int BARCODE_SCAN_REQUEST_CODE = 101;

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
        TempTrOutBatchTableAdapter.init(mContext);
        TrOutBatchTableAdapter.init(mContext);
        StockTableAdapter.init(mContext);
        StockBatchTableAdapter.init(mContext);
        RouteDetailsTableAdapter.init(mContext);
        TransferInRouteItemsTableAdapter.init(mContext);
        view = inflater.inflate(R.layout.fragment_current_rb_stock, container, false);
        StockBatchTableAdapter.deleteQtyZero();
        cast();
        getIntentData();
        initCustomerRecyclerView();
        listeners();
        SecurityDepositCall();

        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
        SecurityDepositCall();

    }
    private void getIntentData() {

        Bundle bundle = getArguments();
//        customerId= bundle.getString("customerId", customerId);
        customerId = getArguments().getString("customerId", "");
        page = getArguments().getString("page", "");


    }
    private void SecurityDepositCall() {
        CheckNetworkStatus status = new CheckNetworkStatus(mContext);
        if (status.isConnected() != null) {
            if (!progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }

            new CustomVolleyRequest.Builder()
                    .with(mContext)
                    .setUrl(URLNEW + ConstantsNew.CouponSecurityDepositDetailPHP)
                    .setTag(CouponSecurityDepositDetailTag)
                    .setKeys(ConstantsNew.CouponSecurityDepositDetailKeys)
                    .setValues(new String[]{customerId})
                    .setListener(this)
                    .setLogfile(true)
                    .start();
        } else {

            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok),"", Constants.GetCouponSecurityDetailsTag, null);
        }

    }


    @TargetApi(Build.VERSION_CODES.N)
    private void listeners() {


    }
    private void cast() {
        tvTransferOutCount = view.findViewById(R.id.tv_size);
        transOutSwipeRefresh = view.findViewById(R.id.sr_refresh_layout);
        liDivider = view.findViewById(R.id.lin_divider_add);
        tvNoData = view.findViewById(R.id.tv_nodata_vanstock_gs);
        progressBar = new ProgressBar(mContext);

        new DismissKeyboard(getActivity(), view.findViewById(R.id.rl_tran_out_layout));
    }

    private void initCustomerRecyclerView() {
        rvItems = view.findViewById(R.id.rvItems);
        setCustomerLayoutManager();
        securityDepositAdapter = new SecurityDepositAdapter(mContext, assetlist);
        rvItems.setAdapter(securityDepositAdapter);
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
            case CouponSecurityDepositDetailTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
//                    tvNoData.setVisibility(View.VISIBLE);

                } else {
                    String[][] res = CustomVolleyRequest.returnResponse(response, ConstantsNew.CouponSecurityDepositDetailJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {
                        SecurityDepositArrayList model = new SecurityDepositArrayList();
                        model.setPrdId(res[i][0]);
                        model.setPrdCode(res[i][1]);
                        model.setPrdName(res[i][2]);
                        model.setDepositValue(res[i][3]);
                        model.setQuantity(res[i][4]);
                        model.setLineTotal(res[i][5]);

                    }
//                    tv_customer_count.setText(String.valueOf(customer_list.size()));
                    securityDepositAdapter.notifyDataSetChanged();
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
        switch (String.valueOf(tag)) {

            case Constants.GetCouponSecurityDetailsTag: {
                if (progressBar != null && progressBar.isShowing()){
                    progressBar.dismiss();
                }

                break;
            }
        }
    }
    private void handleResponseLoadInDetail(String response) {
        try {
            String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetCouponSecurityDetailsJson, Constants.JSON_ARRAY_RESULT);
            if (res.length > 0) {
                assetlist.clear();
                int i = 0;
                for (String[] re : res) {
                    SecurityDepositArrayList model = new SecurityDepositArrayList();
                    //model.setPrdId(re[0]);
                    model.setPrdCode(re[2]);
                    model.setPrdName(re[3]);
                    model.setDepositValue(re[4]);
                    model.setQuantity(re[5]);
                    model.setLineTotal(re[6]);
                    assetlist.add(model);


                }
                securityDepositAdapter.notifyDataSetChanged();
                if (progressBar != null && progressBar.isShowing()){
                    progressBar.dismiss();
                }

            }
        }catch (Exception e) {


        }
    }








}