package com.product.sfa.notification;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.HomeActivity;
import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.MultipleInvoiceActivity;
import com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.ReturnRequestHeaderActivity;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.volley.Constants.InsNotificationPHP;
import static com.product.sfa.utils.volley.Constants.InsNotificationRequestKeys;
import static com.product.sfa.utils.volley.Constants.InsNotificationTag;
import static com.product.sfa.utils.volley.Constants.NotificationPHP;
import static com.product.sfa.utils.volley.Constants.NotificationRequestKeys;
import static com.product.sfa.utils.volley.Constants.NotificationTag;
import static com.product.sfa.utils.volley.Constants.ReadNotificationPHP;
import static com.product.sfa.utils.volley.Constants.ReadNotificationRequestKeys;
import static com.product.sfa.utils.volley.Constants.ReadNotificationTag;

public class NotificationActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners,
        CustomVolleyRequest.OnCustomVolleyRequestCallBack, NotificationListener {

    private ArrayList<NotificationArrayList> notificationArrayLists = new ArrayList<>();
    private RecyclerView rvItems;
    ImageView ivBack;
    TextView tvActivityTitle,tvNoData;
    ProgressBar progressBar;
    RelativeLayout rl_title,rlBack;
    View albView;
    private NotificationAdapter notificationAdapter;
    private LogFile logFile;
    LanguageManager languageManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_notification);
        try {
            cast();
            initCustomerRecyclerView();
            getNotificationdata();
            initValuesToViews();
            listeners();
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e),getResources().getString(R.string.ok),  "","","");
        }

    }

    @Override
    public void onBackPressed() {

//        Intent intent = new Intent(NotificationActivity.this, HomeActivity.class);
//        startActivity(intent);
        finish();
    }

    private void getNotificationdata(){

        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + NotificationPHP)
                    .setListener(this)
                    .setKeys(NotificationRequestKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId(),getString(R.string.datakey)})
                    .setTag(NotificationTag)
                    .setLogfile(true)
                    .start();
        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
    }


    private void cast() {

            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            tvNoData = findViewById(R.id.tv_nodata_notification);
            rl_title = albView.findViewById(R.id.rl_title);
            new DismissKeyboard(this, findViewById(R.id.rl_notification));
            progressBar = new ProgressBar(this);
            languageManager = new LanguageManager(this);

    }

    private void initValuesToViews() {
            tvActivityTitle.setText(getResources().getString(R.string.notification));
    }


    private void initCustomerRecyclerView () {
        rvItems = findViewById(R.id.rv_notification);
        setCustomerLayoutManager();
        notificationAdapter = new NotificationAdapter( this, notificationArrayLists);
        rvItems.setAdapter(notificationAdapter);
    }


    private void setCustomerLayoutManager () {
        rvItems.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    private void clearData(){
        notificationArrayLists.clear();
        notificationAdapter.notifyDataSetChanged();
    }
    private void listeners(){
        rlBack.setOnClickListener(view -> {
//            Intent intent = new Intent(NotificationActivity.this, HomeActivity.class);
//            startActivity(intent);
            finish();

        });
    }
    @Override
    public void clickListener(int pos,String text) {

        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + InsNotificationPHP)
                    .setListener(this)
                    .setKeys(InsNotificationRequestKeys)
                    .setValues(new String[]{text,LoginSharedPref.getUsrId(),
                            notificationArrayLists.get(pos).getRnt_id(),getString(R.string.datakey)})
                    .setTag(InsNotificationTag)
                    .setSupplementary(new String[]{String.valueOf(pos),text})
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }
    }

    @Override
    public void expand(int pos) {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URL + ReadNotificationPHP)
                    .setListener(this)
                    .setKeys(ReadNotificationRequestKeys)
                    .setValues(new String[]{notificationArrayLists.get(pos).getRnt_id(),getString(R.string.datakey)})
                    .setTag(ReadNotificationTag)
                    .setSupplementary(pos)
                    .setLogfile(true)
                    .start();
        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }

    }

    private void showAlertDialog (String title, String description, String postiveBtn, String negtiveBtn, String tag,Object supplementaryValues){

        new CustomAlertDialog.Builder()
                .with(this)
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
        if (String.valueOf(tag).equals(Constants.NotificationTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if (logFile != null) {
                    logFile.generateHeadLineLog(Constants.NotificationPHP);
                    logFile.generateKeyValueLog("Response", response);
                }
                tvNoData.setVisibility(View.VISIBLE);
            } else {
//                tvNoData.setVisibility(View.GONE);
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.NotificationJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    clearData();
                    for (int i = 0; i < res.length; i++) {
                        NotificationArrayList model = new NotificationArrayList();
                        model.setRnt_id(res[i][0]);
                        if(languageManager.getLang().equals("en")) {
                            model.setMsgHeader(res[i][1]);
                            model.setMsgDescription(res[i][2]);
                        }else if(languageManager.getLang().equals("ar")){
                            model.setMsgHeader(res[i][10]);
                            model.setMsgDescription(res[i][11]);
                        }
                        model.setRnt_ReadFlag(res[i][3]);
                        model.setRplyMessage(res[i][5]);
                        model.setRnt_ReplyUserID(res[i][6]);
//                        model.setTime(res[i][7]);
                        model.setDate(res[i][8]);
                        model.setFlag("N");
                        notificationArrayLists.add(model);
                    }
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    notificationAdapter.notifyDataSetChanged();
                } else {
                    if (logFile != null) {
                        logFile.generateHeadLineLog(Constants.NotificationPHP);
                        logFile.generateKeyValueLog("Response", response);

                    }
                }
            }
        }
        else if (String.valueOf(tag).equals(Constants.ReadNotificationTag)) {
            int pos = (int) supplementary;
            if (response.contains(Constants.JSON_NO_DATA)) {
                if(logFile != null){
                    logFile.generateHeadLineLog(Constants.ReadNotificationTag);
                    logFile.generateKeyValueLog("Response", response);
                }

            } else {

                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.ReadNotificationJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    if (res[0][0].contains("Success")) {
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.ReadNotificationTag);
                            logFile.generateKeyValueLog("Response", res[0][0]);
                        }
                        notificationArrayLists.get(pos).setRnt_ReadFlag("Y");
                        notificationArrayLists.get(pos).setFlag("Y");
                        notificationAdapter.notifyItemChanged(pos);
                    } else {

                        if(logFile != null){
                            logFile.generateHeadLineLog(Constants.ReadNotificationTag);
                            logFile.generateKeyValueLog("Response",  res[0][2]);
                        }
                    }
                }
            }
        }
        else if (String.valueOf(tag).equals(Constants.InsNotificationTag)) {
            String[] sup =  (String[]) supplementary;
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                if (logFile != null) {
                    logFile.generateHeadLineLog(Constants.InsNotificationTag);
                    logFile.generateKeyValueLog("Response", response);
                }
                showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                        getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.InsNotificationTag, null);
            } else {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.InsNotificationJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    if (res[0][0].contains("Success")) {
                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.InsNotificationTag);
                            logFile.generateKeyValueLog("Response", res[0][0]);
                        }

                        notificationArrayLists.get(Integer.parseInt(sup[0])).setRplyMessage(sup[1]);
                        notificationArrayLists.get(Integer.parseInt(sup[0])).setRnt_ReplyUserID(LoginSharedPref.getUsrId());
                        notificationAdapter.notifyItemChanged(Integer.parseInt(sup[0]));

                    } else {

                        if (logFile != null) {
                            logFile.generateHeadLineLog(Constants.InsNotificationTag);
                            logFile.generateKeyValueLog("Response", res[0][2]);
                        }
                        showAlertDialog(res[0][0], res[0][2], getResources().getString(R.string.ok), "", "", null);
                    }
                }
            }
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (String.valueOf(tag).equals(NotificationTag)){
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.NotificationPHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "", null);
        }
        else if (String.valueOf(tag).equals(ReadNotificationTag)){
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.ReadNotificationPHP);
                logFile.generateKeyValueLog("Response", errorMessage);

            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "", null);
        }
        else if (String.valueOf(tag).equals(InsNotificationTag)){
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
            if(logFile != null){
                logFile.generateHeadLineLog( Constants.InsNotificationPHP);
                logFile.generateKeyValueLog("Response", errorMessage);
            }
            showAlertDialog(getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.ok), "", "", null);
        }
    }
}