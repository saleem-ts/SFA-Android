package com.product.sfa.actionhistory.invreconfirmation;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.inventory.inventoryreconfirmation.invreconfirmdetail.InvReconfirmDataModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.InvReconfirmationHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PrinterTableAdapter;

import java.util.ArrayList;

public class InvReconfirmationHeaderAhActivity extends AppCompatActivity {
    private ArrayList<InvReconfirmDataModel> customer_list = new ArrayList<>();
    private InvReconfirmationAhHeaderAdapter ahLoadTransferGdHeaderAdapter;
    private RecyclerView rvCustomer;

    ImageView ivBack, ivSearch, ivClear;
    TextView tvActivityTitle, tvNoData;
    EditText etSearch;
    public ProgressBar progressBar;
    RelativeLayout rl_title,rlBack;
    View albView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            InvReconfirmationHeaderTableAdapter.init(this);
            PrinterTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_inv_reconfirmation_header_ah);
            cast();
            initValuesToViews();
            initCustomerRecyclerView();
            getCustomerData();
            listeners();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void getCustomerData() {
        try{
            customer_list.clear();
            ArrayList<InvReconfirmDataModel> invoiceList = new ArrayList<>();
            invoiceList.addAll(InvReconfirmationHeaderTableAdapter.getAllHeaderData());
            for (int i = 0; i < invoiceList.size(); i++) {
                InvReconfirmDataModel model = new InvReconfirmDataModel();
                model.setTransferCode(invoiceList.get(i).getTransferCode());
                model.setDate(invoiceList.get(i).getDate());
                model.setTime(invoiceList.get(i).getTime());
                model.setHeaderId(invoiceList.get(i).getHeaderId());
                customer_list.add(model);
            }
            ahLoadTransferGdHeaderAdapter.notifyDataSetChanged();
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
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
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
        progressBar = new ProgressBar(this);
        new DismissKeyboard(this, findViewById(R.id.rl_loadin_home_history));
    }


    private void initValuesToViews() {
        tvActivityTitle.setText(R.string.AH_Inv_Reconfirmation);
    }

    private void initCustomerRecyclerView() {
        rvCustomer = findViewById(R.id.rv_customers_loadin_home_history);
        setCustomerLayoutManager();
        ahLoadTransferGdHeaderAdapter = new InvReconfirmationAhHeaderAdapter(this, customer_list);
        rvCustomer.setAdapter(ahLoadTransferGdHeaderAdapter);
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
        ahLoadTransferGdHeaderAdapter.notifyDataSetChanged();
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
                        ahLoadTransferGdHeaderAdapter.updateList(filter(editable.toString().toLowerCase()));
                    } else {
                        ahLoadTransferGdHeaderAdapter.updateList(customer_list);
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
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    public ArrayList<InvReconfirmDataModel> filter(String searchKey) {
        ArrayList<InvReconfirmDataModel> list = new ArrayList<>();
        for (int i = 0; i < customer_list.size(); i++) {
            InvReconfirmDataModel model = customer_list.get(i);
            if (model.getTransferCode().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setTag(tag)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners) this)
                .isCancelable(true)
                .show();
    }

}