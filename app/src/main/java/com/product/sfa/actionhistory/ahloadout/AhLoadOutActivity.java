package com.product.sfa.actionhistory.ahloadout;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.actionhistory.ahloadout.ahBottleReturnLO.AHBottleReturnLOActivity;
import com.product.sfa.actionhistory.ahloadout.ahbadstock.AhBadStkHeaderActivity;
import com.product.sfa.actionhistory.ahloadout.ahgoodstock.AhGoodStkHeaderActivity;
import com.product.sfa.actionhistory.loadtransfer.REturnEmptyBottle.LoadTransferAHEmptyBottleHeaderActivity;
import com.product.sfa.actionhistory.loadtransfer.badheader.AhLoadTransferBadHeaderActivity;
import com.product.sfa.actionhistory.loadtransfer.gdheader.AhLoadTransferGdHeaderActivity;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.LoadOutBadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoaoutCouponHeaderTable;
import com.product.sfa.utils.sqlite.model.LoadOutBadHeaderDataModel;
import com.product.sfa.utils.sqlite.model.LoadOutHeaderDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;

public class AhLoadOutActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack{

    RelativeLayout cvGoodStock,cvBadStock,cvEmptybottle;
    TextView tvActivityTitle;
    ImageView ivBack;
    RelativeLayout rlTitle,rlBack;
    View albView;
    String isPage;
    int flag;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            LoadOutHeaderTableAdapter.init(this);
            LoadOutBadHeaderTableAdapter.init(this);
            LoaoutCouponHeaderTable.init(this);
            setContentView(R.layout.activity_load_out);
            getIntentValues();
            cast();
            getBottleReturnLO();
            initValuesToViews();
            listeners();
            if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }
    private void getIntentValues() {
        if (getIntent().hasExtra("isPage")) {
            isPage = getIntent().getStringExtra("isPage");
        }else{
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
    }

    @Override
    protected void onRestoreInstanceState( Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        isPage = savedInstanceState.getString("isPage");

    }

    @Override
    public void onSaveInstanceState( Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("isPage", isPage);
    }

    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        cvGoodStock = findViewById(R.id.cv_good_stock_load_out);
        cvBadStock = findViewById(R.id.cv_bad_stock_load_out);
        cvEmptybottle = findViewById(R.id.cv_empty_bottle_return);
        rlTitle = albView.findViewById(R.id.rl_title);
        rlBack = albView.findViewById(R.id.rl_back);
    }

    private void initValuesToViews() {
       if(isPage.equals("ahInventoryLoadOut")){
           tvActivityTitle.setText(getResources().getString(R.string.AH_Load_Out));
       }else if(isPage.equals("ahInventoryTransfer")){
           tvActivityTitle.setText(getResources().getString(R.string.AH_Load_Transfer));
       }

    }
    private void listeners(){
        try{
            rlBack.setOnClickListener(view -> {
                finish();
            });

            if(isPage.equals("ahInventoryTransfer")) {

                ArrayList<LoadOutHeaderDataModel> loadTransferbottleList = new ArrayList<>();
                loadTransferbottleList.addAll(LoaoutCouponHeaderTable.getAllLoadTransferGoodHeaderData());
                if (loadTransferbottleList.size() == 0) {
                    cvEmptybottle.setEnabled(false);
                    cvEmptybottle.setAlpha(0.5f);
                } else {
                    cvEmptybottle.setEnabled(true);
                    cvEmptybottle.setAlpha(1f);
                }

                cvEmptybottle.setOnClickListener(view -> {
                    Intent intent = new Intent(AhLoadOutActivity.this, LoadTransferAHEmptyBottleHeaderActivity.class);
                    startActivity(intent);
                });
            }
           if(isPage.equals("ahInventoryLoadOut")) {
               ArrayList<LoadOutHeaderDataModel> loadOutGood = new ArrayList<>();
               loadOutGood.addAll(LoadOutHeaderTableAdapter.getAllLoadOutHeaderData());
               if(loadOutGood.size() == 0){
                   cvGoodStock.setEnabled(false);
                   cvGoodStock.setAlpha(0.5f);
               }else {
                   cvGoodStock.setEnabled(true);
                   cvGoodStock.setAlpha(1f);
               }

               cvGoodStock.setOnClickListener(view -> {
                   Intent intent = new Intent(AhLoadOutActivity.this, AhGoodStkHeaderActivity.class);
                   startActivity(intent);
               });
           }else if(isPage.equals("ahInventoryTransfer")){

               ArrayList<LoadOutHeaderDataModel> loadTransferGList = new ArrayList<>();
               loadTransferGList.addAll(LoadOutHeaderTableAdapter.getAllLoadTransferGoodHeaderData());
               if(loadTransferGList.size() == 0){
                   cvGoodStock.setEnabled(false);
                   cvGoodStock.setAlpha(0.5f);
               }else {
                   cvGoodStock.setEnabled(true);
                   cvGoodStock.setAlpha(1f);
               }
               cvGoodStock.setOnClickListener(view -> {
                   Intent intent = new Intent(AhLoadOutActivity.this, AhLoadTransferGdHeaderActivity.class);
                   startActivity(intent);
               });
           }

            if(isPage.equals("ahInventoryLoadOut")) {

                ArrayList<LoadOutBadHeaderDataModel> loadOutBad = new ArrayList<>();
                loadOutBad.addAll(LoadOutBadHeaderTableAdapter.getAllLoadOutBadHeaderData());
                if(loadOutBad.size() == 0){
                    cvBadStock.setEnabled(false);
                    cvBadStock.setAlpha(0.5f);
                }else {
                    cvBadStock.setEnabled(true);
                    cvBadStock.setAlpha(1f);
                }
                cvBadStock.setOnClickListener(view -> {
                    Intent intent = new Intent(AhLoadOutActivity.this, AhBadStkHeaderActivity.class);
                    startActivity(intent);
                });
            }
            else if(isPage.equals("ahInventoryTransfer")){

                ArrayList<LoadOutBadHeaderDataModel> loadTransferBList = new ArrayList<>();
                loadTransferBList.addAll(LoadOutBadHeaderTableAdapter.getAllLoadTransferBadHeaderData());
                if(loadTransferBList.size() == 0){
                    cvBadStock.setEnabled(false);
                    cvBadStock.setAlpha(0.5f);
                }else {
                    cvBadStock.setEnabled(true);
                    cvBadStock.setAlpha(1f);
                }

                cvBadStock.setOnClickListener(view -> {
                    Intent intent = new Intent(AhLoadOutActivity.this, AhLoadTransferBadHeaderActivity.class);
                    startActivity(intent);
                });
            }
                cvEmptybottle.setOnClickListener(view -> {
                    Intent intent = new Intent(AhLoadOutActivity.this, AHBottleReturnLOActivity.class);
                    startActivity(intent);
                });
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }
    private void getBottleReturnLO() {
        try{
            cvEmptybottle.setEnabled(false);
            cvEmptybottle.setAlpha(0.5f);
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + Constants.AHSelCouponLOEmptyBottlesPhp)
                        .setTag(Constants.AHSelCouponLOEmptyBottlesTag)
                        .setListener(this)
                        .setKeys(Constants.AHSelCouponLOEmptyBottlesKeys)
                        .setValues(new String[]{StartEndDayProcessSharedPref.getUdpId(), LoginSharedPref.getRotCompanyCode()})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (String.valueOf(tag).equals(Constants.AHSelCouponLOEmptyBottlesTag)) {

            if (response.contains("NoDataRes")) {
               flag=1;
                cvEmptybottle.setEnabled(false);
                cvEmptybottle.setAlpha(0.5f);


            } else {
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.AHSelCouponLOEmptyBottlesJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    cvEmptybottle.setEnabled(true);
                    cvEmptybottle.setAlpha(1f);
                }


            }
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (String.valueOf(tag).equals(Constants.AHSelCouponLOEmptyBottlesTag)) {
//            cvEmptybottle.setEnabled(false);
//            cvEmptybottle.setAlpha(0.5f);
        }
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners) this)
                .isCancelable(false)
                .show();
    }
}