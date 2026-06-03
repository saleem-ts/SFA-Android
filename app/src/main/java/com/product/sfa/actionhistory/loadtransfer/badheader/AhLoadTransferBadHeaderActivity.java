package com.product.sfa.actionhistory.loadtransfer.badheader;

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
import com.product.sfa.R;
import com.product.sfa.actionhistory.loadin.LoadInHistoryListener;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.sqlite.adapter.LoadOutBadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PrinterTableAdapter;
import com.product.sfa.utils.sqlite.model.LoadOutBadHeaderDataModel;
import com.product.sfa.utils.sqlite.model.PrinterDataModel;

import java.util.ArrayList;

public class AhLoadTransferBadHeaderActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners, LoadInHistoryListener {

    private ArrayList<LoadOutBadHeaderDataModel> loadList = new ArrayList<>();
    private AhLoadTransferBadHeaderAdapter ahLoadTransferBadHeaderAdapter;
    private RecyclerView rvCustomer;

    ImageView ivBack, ivSearch, ivClear;
    TextView tvActivityTitle, tvNoData;
    EditText etSearch;
    public ProgressBar progressBar;
    RelativeLayout rl_title,rlBack;
    View albView;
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
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void getCustomerData() {
        try{
            loadList.clear();
            ArrayList<LoadOutBadHeaderDataModel> list = new ArrayList<>();
            list.addAll(LoadOutBadHeaderTableAdapter.getAllLoadTransferBadHeaderData());
            for (int i = 0; i < list.size(); i++) {
                LoadOutBadHeaderDataModel model = new LoadOutBadHeaderDataModel();
                model.setId(list.get(i).getId());
                model.setHeaderId(list.get(i).getHeaderId());
                model.setDate(list.get(i).getDate());
                model.setTime(list.get(i).getTime());
                loadList.add(model);
            }
            ahLoadTransferBadHeaderAdapter.notifyDataSetChanged();

            if(loadList.size()>0){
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
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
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
        tvActivityTitle.setText(getResources().getString(R.string.AH_Load_Transfer_Bad_Stock));
    }

    private void initCustomerRecyclerView() {

        //setCustomerLayoutManager();
        rvCustomer.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        ahLoadTransferBadHeaderAdapter = new AhLoadTransferBadHeaderAdapter(this, loadList);
        rvCustomer.setAdapter(ahLoadTransferBadHeaderAdapter);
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
        loadList.clear();
        ahLoadTransferBadHeaderAdapter.notifyDataSetChanged();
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
                        ahLoadTransferBadHeaderAdapter.updateList(filter(editable.toString().toLowerCase()));
                    } else {
                        ahLoadTransferBadHeaderAdapter.updateList(loadList);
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
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    public ArrayList<LoadOutBadHeaderDataModel> filter(String searchKey) {
        ArrayList<LoadOutBadHeaderDataModel> list = new ArrayList<>();
        for (int i = 0; i < loadList.size(); i++) {
            LoadOutBadHeaderDataModel model = loadList.get(i);
            if (model.getId().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }


    @Override
    public void viewPdf(int pos) {
        if(LoginSharedPref.getEnablePrinterInvMode().equals("pdf")) {
            Intent intent = new Intent(AhLoadTransferBadHeaderActivity.this, PdfCreatorActivity.class);
            intent.putExtra("pkey", loadList.get(pos).getId());
            intent.putExtra("custid", "0");
            intent.putExtra("pageFlag", "loadtransferb");
            startActivity(intent);
        }
        else{
            printerlist.clear();
            printerlist.addAll(PrinterTableAdapter.getPrinterDetails("DP"));
            if (printerlist.size() == 1) {
//                if (printerlist.get(0).getPrinterModel().equals("6824")) {
//                    progressBar.setCancelable(false);
//                    progressBar.setTitle("");
//                    progressBar.setDescription("Printing LoadOut Good Stock...");
//                    progressBar.show();
//                    Print print = new Print(AhGoodStkHeaderActivity.this, customer_list.get(pos).getId(), "", AhGoodStkHeaderActivity.activity, "duplicate", printerlist.get(0).getMacID(), "LoadOutReport");
//                    print.printData();
//                }
            }
            else
            {
                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_DP_Added),
                        getResources().getString(R.string.ok), "", "", null);
            }
        }
    }

    @Override
    public void viewPdfLoadin(int pos, String id) {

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
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}