package com.product.sfa.KPIs.activecoupons;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.customercoupon.CustomerCouponHomeAdapter;
import com.product.sfa.inventory.coupons.couponCollection.CouponCollectionDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.BookCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteDetailsTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.ConstantsNew;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import javax.annotation.Nullable;

import static com.product.sfa.utils.volley.ConstantsNew.SelActiveCouponsKeys;
import static com.product.sfa.utils.volley.ConstantsNew.SelActiveCouponsPHP;
import static com.product.sfa.utils.volley.ConstantsNew.SelActiveCouponsTag;

public class AvailableCouponFragmentkpi extends Fragment
        implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners {
    RelativeLayout relAddNew;
    View view;
    TextView tvTransferOutCount, tvNoData;
    Context mContext;
    ProgressBar progressBar;
    SwipeRefreshLayout transOutSwipeRefresh;
    String transferID = "",customerId,page;
    String transferStatus = "";
    private RecyclerView rvItems;
    private AvailablecouponfragmentAdapter transferOutHeaderAdapter;
    private ArrayList<CouponCollectionDataModel> coupon_list = new ArrayList<>();
    ArrayList<CouponCollectionDataModel> coupon_listtable = new ArrayList<>();
    LanguageManager languageManager;

    private LogFile logFile;
    LinearLayout liDivider;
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
        if (getArguments() != null) {
            customerId = getArguments().getString("customerId", "");
            page = getArguments().getString("page", "");
        }
        view = inflater.inflate(R.layout.fragmentready_available_coupon, container, false);
        cast();
        initCustomerRecyclerView();
        listeners();
        availablecouponkpi();


        return view;
    }



    private void availablecouponkpi() {
        CheckNetworkStatus status = new CheckNetworkStatus(mContext);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(mContext)
                    .setUrl(MyApplication.URLNEW + SelActiveCouponsPHP)
                    .setTag(SelActiveCouponsTag)
                    .setListener(this)
                    .setKeys(SelActiveCouponsKeys)
                    .setValues(new String[]{
                            customerId,LoginSharedPref.getRouteId()
                    })
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        }
        else {
            Toast.makeText(getContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }


    @Override
    public void onResume() {
        super.onResume();
//        AssetReadyTodeliver();

    }

    @TargetApi(Build.VERSION_CODES.N)
    private void listeners() {





    }

    private void cast() {
//        tvTransferOutCount = view.findViewById(R.id.tv_size);
//        transOutSwipeRefresh = view.findViewById(R.id.sr_refresh_layout);
//        liDivider = view.findViewById(R.id.lin_divider_add);
        tvNoData = view.findViewById(R.id.tv_nodata_vanstock_gs);
        languageManager = new LanguageManager(mContext);

        progressBar = new ProgressBar(mContext);

        new DismissKeyboard(getActivity(), view.findViewById(R.id.rl_tran_out_layout));
    }

    private void initCustomerRecyclerView() {
        rvItems = view.findViewById(R.id.rv_activecoupon_dynamic);
        setCustomerLayoutManager();
        transferOutHeaderAdapter = new AvailablecouponfragmentAdapter(mContext, coupon_list,customerId);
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
            case SelActiveCouponsTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
//                    tvNoData.setVisibility(View.VISIBLE);

                } else {
                    String[][] res = CustomVolleyRequest.returnResponse(response, ConstantsNew.SelActiveCouponsJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {
                        CouponCollectionDataModel model = new CouponCollectionDataModel();
                        model.setCpm_Code(res[i][0]);
                        model.setCpm_Name(res[i][1]);
                        model.setQty(res[i][2]);
                        model.setLeaf_count(res[i][3]);
                        model.setStatus("kpi");

                    }
//                    tv_customer_count.setText(String.valueOf(customer_list.size()));
                    transferOutHeaderAdapter.notifyDataSetChanged();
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

    }







}