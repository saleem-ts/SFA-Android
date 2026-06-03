package com.product.sfa.actionhistory.ahloadout.ahbadstock;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.PdfCreatorActivity;
import com.product.sfa.Print;
import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.LoadOutBadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PrinterTableAdapter;
import com.product.sfa.utils.sqlite.model.LoadOutBadHeaderDataModel;
import com.product.sfa.utils.sqlite.model.PrinterDataModel;

import java.util.ArrayList;

public class AhBadStkHeaderActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners,AHLoadOutBadStockListener, Print.PrintCallBack {

    private ArrayList<LoadOutBadHeaderDataModel> customer_list = new ArrayList<>();
    //private ArrayList<LoadOutHeaderDataModel> invoiceList = new ArrayList<>();
    private AhBadStkHeaderAdapter ahBadStkHeaderAdapter;
    private RecyclerView rvCustomer;

    ImageView ivBack, ivSearch, ivClear;
    TextView tvActivityTitle, tvNoData;
    EditText etSearch;
    public ProgressBar progressBar;
    RelativeLayout rl_title,rlBack;
    View albView;

    private static AhBadStkHeaderActivity activity;
    private ArrayList<PrinterDataModel> printerlist = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            LoadOutBadHeaderTableAdapter.init(this);
            PrinterTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_load_in_home_action_history);
            cast();
            initValuesToViews();
            initCustomerRecyclerView();
            getCustomerData();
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

    private void getCustomerData() {
        try{
            customer_list.clear();
            ArrayList<LoadOutBadHeaderDataModel> invoiceList = new ArrayList<>();
            invoiceList.addAll(LoadOutBadHeaderTableAdapter.getAllLoadOutBadHeaderData());
                   for (int i = 0; i < invoiceList.size(); i++) {
                    LoadOutBadHeaderDataModel model = new LoadOutBadHeaderDataModel();
                    model.setId(invoiceList.get(i).getId());
                    model.setHeaderId(invoiceList.get(i).getHeaderId());
                    model.setDate(invoiceList.get(i).getDate());
                    model.setTime(invoiceList.get(i).getTime());
                    customer_list.add(model);
                }
            ahBadStkHeaderAdapter.notifyDataSetChanged();

            if(customer_list.size()>0){
                tvNoData.setVisibility(View.GONE);
            }
            else {
                tvNoData.setVisibility(View.VISIBLE);
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }


    }

    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        ivSearch = albView.findViewById(R.id.iv_search_loadin_home_history);
        etSearch = findViewById(R.id.tv_search_loadin_home_history);
        ivClear = findViewById(R.id.iv_clear_loadin_home_history);
        tvNoData = findViewById(R.id.tv_nodata_load_in_home_history);
        rl_title = albView.findViewById(R.id.rl_title);
        rvCustomer = findViewById(R.id.rv_customers_loadin_home_history);
        progressBar = new ProgressBar(this);
        new DismissKeyboard(this, findViewById(R.id.rl_loadin_home_history));
    }


    private void initValuesToViews() {
        tvActivityTitle.setText(getText(R.string.AH_Load_Out_Bad_Stock));
    }

    private void initCustomerRecyclerView() {

        //setCustomerLayoutManager();
        rvCustomer.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        ahBadStkHeaderAdapter = new AhBadStkHeaderAdapter(this, customer_list);
        rvCustomer.setAdapter(ahBadStkHeaderAdapter);
    }


    private void setCustomerLayoutManager() {
        rvCustomer.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    private void clearData() {
        customer_list.clear();
        ahBadStkHeaderAdapter.notifyDataSetChanged();
    }

    private void listeners() {
        try{
            rlBack.setOnClickListener(view -> {
                finish();
            });
            etSearch.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                }

                @Override
                public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                    if (etSearch.getText().length() > 0) {
                        ivClear.setVisibility(View.VISIBLE);
                    } else {
                        ivClear.setVisibility(View.INVISIBLE);
                    }
                }

                @Override
                public void afterTextChanged(Editable editable) {
                    if (etSearch.getText().length() > 0) {
                        ivClear.setVisibility(View.VISIBLE);
                        ahBadStkHeaderAdapter.updateList(filter(editable.toString().toLowerCase()));
                    } else {
                        ahBadStkHeaderAdapter.updateList(customer_list);
                        ivClear.setVisibility(View.INVISIBLE);

                    }
                }

            });
            ivClear.setOnClickListener(view -> {
                etSearch.setText("");
            });
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }
    }

    public ArrayList<LoadOutBadHeaderDataModel> filter(String searchKey) {
        ArrayList<LoadOutBadHeaderDataModel> list = new ArrayList<>();
        for (int i = 0; i < customer_list.size(); i++) {
            LoadOutBadHeaderDataModel model = customer_list.get(i);
            if (model.getId().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }

    @Override
    public void viewPdf(int pos) {
        if(LoginSharedPref.getEnablePrinterInvMode().equals("pdf")) {
        Intent intent = new Intent(AhBadStkHeaderActivity.this, PdfCreatorActivity.class);
        intent.putExtra("pkey",String.valueOf(customer_list.get(pos).getId()));
        intent.putExtra("custid","1");
        intent.putExtra("pageFlag","loadoutb");
        startActivity(intent);
        }
        else {
            printerlist.clear();
            printerlist.addAll(PrinterTableAdapter.getPrinterDetails("DP"));
            if (printerlist.size() == 1) {
                if (printerlist.get(0).getPrinterModel().equals("6824")) {
                    progressBar.setCancelable(false);
                    progressBar.setTitle("");
                    progressBar.setDescription(getResources().getString(R.string.Printing_LoadOut_Bad_Stock));
                    progressBar.show();
                    Print print = new Print(AhBadStkHeaderActivity.this, customer_list.get(pos).getId(), "", AhBadStkHeaderActivity.activity, "duplicate", printerlist.get(0).getMacID(), "LoadOutBadReport");
                    print.printData();
                }
            }
            else
            {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_DP_Added),
                        getResources().getString(R.string.ok), "", "", null);
            }
        }
    }

    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }

    @Override
    public void OnSuccessPrinting(String msg) {
        runOnUiThread(new Runnable() {
            @Override
            public void run() {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }

                showAlertDialog(getResources().getString(R.string.alert),msg, getResources().getString(R.string.ok),
                        "", "","");
            }
        });
    }

    @Override
    public void OnErrorPrinting(String msg) {
        runOnUiThread(new Runnable(){
            @Override
            public void run(){
                if(progressBar.isShowing()){
                    progressBar.dismiss();
                }

                showAlertDialog(getResources().getString(R.string.alert),msg, getResources().getString(R.string.ok),
                        "", "","");
            }
        });
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}