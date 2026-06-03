package com.product.sfa.merchandisingothers.outofstock;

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

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.sqlite.adapter.mechandising.OuOfStockItemPricingHeaderTableAdapter;

import java.util.ArrayList;

public class OutOfStockItemsListActivity extends AppCompact {

    View inventView;
    RelativeLayout rl1,relClear,rlBack;
    ImageView ivBack;
    TextView tvTitle,tvCount;
    EditText etSearch;
    private ArrayList<OutOfStockItemsListDataModel> item_list = new ArrayList<>();
    RecyclerView rvItems;
    String[] Product_Code = {"ITCBJ3453", "ITCBJ3456"};
    String[] Brand = {"Woodpecker", "Woodpecker"};
    String[] Company_Name = {"Licensed Soft Ball", "Handcrafted Wooden Computer"};
    String[] Product_Category = {"Furniture", "Furniture"};
    String[] Product_Sub_Category = {"Chair", "Chai"};
    private OutOfStockItemsListAdapter ActAdapter;
    private ArrayList<OutOfStockItemsListDataModel> OutofStockList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        OuOfStockItemPricingHeaderTableAdapter.init(this);
        setContentView(R.layout.activity_out_of_stock_items_list);
        initItemsRecylerView();
        cast();
        getItemData();
        initValuesToViews();
        listner();
        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
    }

    @Override
    public void onBackPressed() {
        finish();
    }

    private void cast() {
        rl1 = findViewById(R.id.rl_title);
        rlBack = findViewById(R.id.rl_back);
        tvTitle = findViewById(R.id.tv_activity_title);
        etSearch = findViewById(R.id.et_search_OutOfStockItemListActivity);
        relClear = findViewById(R.id.rel_clear);
        ivBack = findViewById(R.id.iv_back);
        tvCount = findViewById(R.id.tv_no_OutOfStockItemListActivity);
    }

    private void initValuesToViews() {
        tvTitle.setText(getResources().getString(R.string.Out_Of_Stock_Item));
    }

    private void listner() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
//        tvTitle.setOnClickListener(view -> {
//            finish();
//        });
//
//        ivBack.setOnClickListener(view -> {
//            finish();
//        });
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void afterTextChanged(Editable editable) {

                ActAdapter.updateList(filter(editable.toString().toLowerCase()));
                if (editable.length() == 0) {
                    relClear.setVisibility(View.INVISIBLE);
                } else {
                    relClear.setVisibility(View.VISIBLE);
                }


            }
        });
        relClear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                etSearch.setText("");
                relClear.setVisibility(View.INVISIBLE);
            }
        });
    }


    private void getItemData() {

        String count=String.valueOf(OuOfStockItemPricingHeaderTableAdapter.getOutOfStockItemCount());
        tvCount.setText(count);
        item_list.clear();
        item_list.addAll(OuOfStockItemPricingHeaderTableAdapter.getOutOfStockItem());
//        for (int l = 0; l < OutofStockList.size(); l++) {
//            OutOfStockItemsListArrayList model = new OutOfStockItemsListArrayList();
//            model.setPCode(OutofStockList.get(l).getPCode());
//            //model.setItem_Brand(OutofStockList.get(l).getBrand());
//            model.setCompany_Name(OutofStockList.get(l).getCompany_Name());
//            //model.setPCategory(OutofStockList.get(l).getCategory());
//            //model.setPSubCategory(OutofStockList.get(l).getSubcategory());
//            item_list.add(model);
//
//        }
        ActAdapter.notifyDataSetChanged();
    }

    private void initItemsRecylerView() {
        rvItems = findViewById(R.id.rv_out_of_stock_item_list);
        setCustomerLayoutManager();
        ActAdapter = new OutOfStockItemsListAdapter(this, item_list);
        rvItems.setAdapter(ActAdapter);
    }

    private void setCustomerLayoutManager() {
        rvItems.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );

    }

    public ArrayList<OutOfStockItemsListDataModel> filter(String searchKey) {
        ArrayList<OutOfStockItemsListDataModel> list = new ArrayList<>();
        for (int i = 0; i < item_list.size(); i++) {
            OutOfStockItemsListDataModel model = item_list.get(i);
            if (model.getCompany_Name().toLowerCase().contains(searchKey) || model.getPCode().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }
}