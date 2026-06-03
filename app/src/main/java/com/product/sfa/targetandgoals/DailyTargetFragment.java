package com.product.sfa.targetandgoals;

import android.content.Context;
import android.os.Bundle;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.TargetAndGoalsAdapter;
import com.product.sfa.TargetGoalsArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import javax.annotation.Nullable;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.volley.Constants.DailyPackageSummaryHeadPHP;
import static com.product.sfa.utils.volley.Constants.DailyPackageSummaryHeadRequestKeys;
import static com.product.sfa.utils.volley.Constants.DailyPackageSummaryHeadTag;
import static com.product.sfa.utils.volley.Constants.DailyPackageSummaryPHP;
import static com.product.sfa.utils.volley.Constants.DailyPackageSummaryRequestKeys;
import static com.product.sfa.utils.volley.Constants.DailyPackageSummaryTag;

public class DailyTargetFragment extends Fragment implements CustomAlertDialog.OnAlertButtonClickListeners,
        CustomVolleyRequest.OnCustomVolleyRequestCallBack {


    private ArrayList<TargetGoalsArrayList> targetGoalsArrayLists = new ArrayList<>();
    private RecyclerView rvItems;
    ImageView ivBack;
    TextView tvActivityTitle, tvNoData;
    TextView tvTargetAmount,tvAchievedAmount,tvAchievedAmountPerc,tvRemainingAmount,tvRemainingAmountPerc,tvTargetAmountQty,tvAchievedAmountQty,tvAchievedAmountQtyPerc,tvRemainingAmountQty,tvRemainingAmountQtyPerc;
    ProgressBar progressBar;
    RelativeLayout rl_title;
    View albView;
    View view;
    private TargetAndGoalsAdapter targetAndGoalsAdapter;
    private LogFile logFile;

    Context mContext;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
    }


    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        view = inflater.inflate(R.layout.fragment_daily_target, container, false);

        cast();
        initCustomerRecyclerView();
        getTargetdataSummary();

        listeners();
        return view;
    }

    private void getTargetdataSummary() {
        CheckNetworkStatus status = new CheckNetworkStatus(getContext());
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(getContext())
                    .setUrl(URL + DailyPackageSummaryHeadPHP)
                    .setListener(this)
                    .setKeys(DailyPackageSummaryHeadRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(), getString(R.string.datakey)})
                    .setTag(DailyPackageSummaryHeadTag)
                    .setLogfile(true)
                    .start();
        } else {
            Toast.makeText(getContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }


    private void getTargetdata() {
        CheckNetworkStatus status = new CheckNetworkStatus(getContext());
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(getContext())
                    .setUrl(URL + DailyPackageSummaryPHP)
                    .setListener(this)
                    .setKeys(DailyPackageSummaryRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(), getString(R.string.datakey)})
                    .setTag(DailyPackageSummaryTag)
                    .setLogfile(true)
                    .start();
        } else {
            Toast.makeText(getContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }


    private void cast() {
        tvNoData = view.findViewById(R.id.tv_nodata_daily_target);
        tvTargetAmount=view.findViewById(R.id.tv_Overall_target_amount_target_goals);
        tvAchievedAmount=view.findViewById(R.id.tv_acheived_amount_target_goals);
        tvAchievedAmountPerc=view.findViewById(R.id.tv_acheived_amt_percent_target_goals);
        tvRemainingAmount=view.findViewById(R.id.tv_remaining_amount_target_goals);
        tvRemainingAmountPerc=view.findViewById(R.id.tv_remaining_amt_percent_target_goals);

        tvTargetAmountQty=view.findViewById(R.id.tv_target_amount_target_goals);
        tvAchievedAmountQty=view.findViewById(R.id.tv_acheived_amount_count_target_goals);
        tvAchievedAmountQtyPerc=view.findViewById(R.id.tv_acheived_qty_percent_target_goals);
        tvRemainingAmountQty=view.findViewById(R.id.tv_remaining_amount_qty_target_goals);
        tvRemainingAmountQtyPerc=view.findViewById(R.id.tv_remaining_qty_percentage_target_goals);

        progressBar = new ProgressBar(getContext());
        new DismissKeyboard(getActivity(), view.findViewById(R.id.rl_daily_target_fragment));


    }


    private void initCustomerRecyclerView() {
        rvItems = view.findViewById(R.id.rv_daily_target);
        setCustomerLayoutManager();
        targetAndGoalsAdapter = new TargetAndGoalsAdapter(getContext(), targetGoalsArrayLists);
        rvItems.setAdapter(targetAndGoalsAdapter);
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

    private void clearData() {
        targetGoalsArrayLists.clear();
        targetAndGoalsAdapter.notifyDataSetChanged();
    }

    private void listeners() {
//        rl_title.setOnClickListener(view -> {
//            finish();
//        });
    }

    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag, Object supplementaryValues) {

        new CustomAlertDialog.Builder()
                .with(getContext())
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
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
        if (String.valueOf(tag).equals(Constants.DailyPackageSummaryTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if (logFile != null) {
                    logFile.generateHeadLineLog(DailyPackageSummaryPHP);
                    logFile.generateKeyValueLog("Response", response);
                }
               // tvNoData.setVisibility(View.VISIBLE);
            } else {
              // tvNoData.setVisibility(View.GONE);
                try {
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.DailyPackageSummaryJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        clearData();
                        for (int i = 0; i < res.length; i++) {
                            TargetGoalsArrayList model = new TargetGoalsArrayList();
                            model.setPackageName(res[i][0]);
                            model.setTrgtQty(res[i][1]);
                            model.setTrgtAmount(res[i][2]);
                            model.setAcheivedQty(res[i][3]);
                            model.setAcheivedAmt(res[i][4]);
                            model.setNumOfItems(res[i][5]);
                            model.setAcheivedAmtPercent(res[i][6]);
                            model.setAcheivedQtyPercent(res[i][7]);
                            model.setRemainingAmt(res[i][9]);
                            model.setRemainingQty(res[i][8]);
                            model.setRemainigAmtPercent(res[i][10]);
                            model.setRemainingQtyPercent(res[i][11]);
                            model.setTphID(res[i][12]);
                            targetGoalsArrayLists.add(model);
                        }
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        targetAndGoalsAdapter.notifyDataSetChanged();

                    } else {

                    }
                }catch (Exception e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.DailyPackageSummaryPHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());
                    }

                }
            }
        }

        if (String.valueOf(tag).equals(DailyPackageSummaryHeadTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if (logFile != null) {
                    logFile.generateHeadLineLog(DailyPackageSummaryHeadPHP);
                    logFile.generateKeyValueLog("Response", response);
                }
                //tvNoData.setVisibility(View.VISIBLE);
            } else {
                //tvNoData.setVisibility(View.GONE);
                try {
                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.DailyPackageSummaryHeadJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        clearData();
                        for (int i = 0; i < res.length; i++) {

                            tvTargetAmount.setText(res[i][1]);
                            tvAchievedAmount.setText(res[i][3]);
                            tvAchievedAmountPerc.setText(res[i][4] + "%");
                            tvRemainingAmount.setText(res[i][7]);
                            tvRemainingAmountPerc.setText(res[i][8] + "%");

                            tvTargetAmountQty.setText(res[i][0]);
                            tvAchievedAmountQty.setText(res[i][2]);
                            tvAchievedAmountQtyPerc.setText(res[i][5] + "%");
                            tvRemainingAmountQty.setText(res[i][6]);
                            tvRemainingAmountQtyPerc.setText(res[i][9] + "%");

                        }
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                        getTargetdata();

                    } else {
                        if (logFile != null) {
                            logFile.generateHeadLineLog(DailyPackageSummaryHeadPHP);
                            logFile.generateKeyValueLog("Response", response);

                        }
                    }
                }catch (Exception e) {
                    e.printStackTrace();
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.DailyPackageSummaryHeadPHP);
                        logFile.generateKeyValueLog("response", response);
                        logFile.generateKeyValueLog("exception", e.toString());
                    }

                }
            }
        }

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (String.valueOf(tag).equals(DailyPackageSummaryTag)) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if (logFile != null) {
                logFile.generateHeadLineLog(DailyPackageSummaryPHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "", null);
        }
        if (String.valueOf(tag).equals(DailyPackageSummaryHeadTag)) {
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if (logFile != null) {
                logFile.generateHeadLineLog(DailyPackageSummaryHeadPHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "", null);
        }
    }
}