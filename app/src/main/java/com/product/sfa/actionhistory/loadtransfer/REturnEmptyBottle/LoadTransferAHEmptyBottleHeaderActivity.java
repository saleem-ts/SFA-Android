package com.product.sfa.actionhistory.loadtransfer.REturnEmptyBottle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.adapter.LoadOutCouponDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoaoutCouponHeaderTable;
import com.product.sfa.utils.sqlite.model.LoadOutHeaderDataModel;

import java.util.ArrayList;

public class LoadTransferAHEmptyBottleHeaderActivity extends AppCompatActivity {
    private ArrayList<LoadOutHeaderDataModel> loadList = new ArrayList<>();
    private RecyclerView rvLoadRequest;
    ImageView ivBack,ivSearch, ivClear;
    TextView tvActivityTitle,tvNoData;
    EditText etSearch;
    RelativeLayout rl_title,relAddNew,rlBack;
    View albView;
    private LoadTransferEmptyBotleReturnAHAdapter loadTransferEmptyBottleAddnewAdapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            LoadOutHeaderTableAdapter.init(this);
            LoaoutCouponHeaderTable.init(this);
            LoadOutCouponDetailTableAdapter.init(this);
            setContentView(R.layout.activity_load_transfer_ahempty_bottle_header);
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
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }


    private void cast() {
        albView = findViewById(R.id.abl_title);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        rl_title = albView.findViewById(R.id.rl_title);
        new DismissKeyboard(this, findViewById(R.id.rl_load_tranfer_header));
    }

    private void getCustomerData() {
        try{
            loadList.clear();
            ArrayList<LoadOutHeaderDataModel> list = new ArrayList<>();
            list.addAll(LoaoutCouponHeaderTable.getAllLoadTransferGoodHeaderData());
            for (int i = 0; i < list.size(); i++) {
                LoadOutHeaderDataModel model = new LoadOutHeaderDataModel();
                model.setHeaderId(list.get(i).getHeaderId());
                model.setId(list.get(i).getId());
                model.setDate(list.get(i).getDate());
                model.setTime(list.get(i).getTime());
                loadList.add(model);
            }
            loadTransferEmptyBottleAddnewAdapter.notifyDataSetChanged();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }


    }

    private void initValuesToViews() {
        tvActivityTitle.setText(String.format(getResources().getString(R.string.load_transfer_empty_bottles)));
    }

    private void initCustomerRecyclerView() {
        rvLoadRequest = findViewById(R.id.rv_new_load_tranfer_header);
        setCustomerLayoutManager();
        loadTransferEmptyBottleAddnewAdapter = new LoadTransferEmptyBotleReturnAHAdapter(this, loadList);
        rvLoadRequest.setAdapter(loadTransferEmptyBottleAddnewAdapter);
    }
    private void setCustomerLayoutManager() {
        rvLoadRequest.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    private void listeners() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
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
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners) this)
                .isCancelable(true)
                .show();
    }
}