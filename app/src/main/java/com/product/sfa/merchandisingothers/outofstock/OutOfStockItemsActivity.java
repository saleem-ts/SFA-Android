package com.product.sfa.merchandisingothers.outofstock;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.sqlite.adapter.mechandising.OuOfStockItemPricingHeaderTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class OutOfStockItemsActivity extends AppCompact {
    View inventView;
    RelativeLayout rl1,rlBack;
    ImageView ivBack;
    TextView tvTitle,tvCount;

    String PCode,Item_Brand,Company_Name,PCategory,PSubCategory,Prd_id;
    TextView tvPCode,tvItem_Brand,tvCompany_Name,tvPCategory,tvPSubCategory,tvPrd_id;
    private ArrayList<OutOfStockItemsCustomerListDataModel> item_list = new ArrayList<>();
    RecyclerView rvItems;
    String[] Item_Name = {"Product Name Line 01 Product Name li \nProduct Name Line 02 Product Name li","Small Granite Cheese 500g"};
    String[] Item_Code={"PR72635","PR72635"};
    String[] First_let={"C","D"};
    String[] Date={"13 feb 2022","13 feb 2022"};
    String[] Time={"15:35","15:35"};
    private OutOfStockItemsAdapter ActAdapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        OuOfStockItemPricingHeaderTableAdapter.init(this);
        setContentView(R.layout.activity_out_of_stock_items);
        initItemsRecylerView();
        getIntentValues();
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

    private void getIntentValues() {
        if (getIntent().hasExtra("PCode")) {
            PCode = getIntent().getStringExtra("PCode");
            Item_Brand = getIntent().getStringExtra("Item_Brand");
            Company_Name = getIntent().getStringExtra("Company_Name");
            PCategory = getIntent().getStringExtra("PCategory");
            PSubCategory = getIntent().getStringExtra("PSubCategory");
            Prd_id = getIntent().getStringExtra("Prd_id");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        PCode = savedInstanceState.getString("PCode");
        Item_Brand = savedInstanceState.getString("Item_Brand");
        Company_Name = savedInstanceState.getString("Company_Name");
        PCategory = savedInstanceState.getString("PCategory");
        PSubCategory = savedInstanceState.getString("PSubCategory");
        Prd_id = savedInstanceState.getString("Prd_id");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("PCode", PCode);
        outState.putString("Item_Brand", Item_Brand);
        outState.putString("Company_Name", Company_Name);
        outState.putString("PCategory", PCategory);
        outState.putString("PSubCategory", PSubCategory);
        outState.putString("Prd_id", Prd_id);


    }



    private void cast(){
        //inventView =findViewById(R.id.out_of_stock_items_bar);
        rl1=findViewById(R.id.rl_title);
        tvTitle=findViewById(R.id.tv_activity_title);
        ivBack=findViewById(R.id.iv_back);
        rlBack=findViewById(R.id.rl_back);
        tvPCode=findViewById(R.id.tv_product_code_customer_inventory_adapter);
        tvItem_Brand=findViewById(R.id.tv_product_brand_customer_inventory_adapter);
        tvCompany_Name=findViewById(R.id.tv_prd_decsription_customer_inventory_adapter);
        tvPCategory=findViewById(R.id.tv_prd_category_customer_inventory_adapter);
        tvPSubCategory=findViewById(R.id.tv_prd_subcategory_customer_inventory_adapter);
        tvCount=findViewById(R.id.head_text_num);
    }
    private void initValuesToViews(){
        tvTitle.setText(getResources().getString(R.string.Out_Of_Stock_Item));

    }
    private void listner(){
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



    }



    private void getItemData() {


        tvPCode.setText(PCode);
        tvItem_Brand.setText(Item_Brand);
        tvCompany_Name.setText(Company_Name);
        tvPCategory.setText(PCategory);
        tvPSubCategory.setText(PSubCategory);

        String count=String.valueOf(OuOfStockItemPricingHeaderTableAdapter.getOutOfStockItemCustomerCount(Prd_id));
        tvCount.setText(count);
        item_list.clear();
        item_list.addAll(OuOfStockItemPricingHeaderTableAdapter.getOutOfStockItemCustomer(Prd_id));
        ActAdapter.notifyDataSetChanged(); //notify to the adapater
    }

    private void initItemsRecylerView() {
        rvItems= findViewById(R.id.rv_out_of_stock_items);
        setCustomerLayoutManager();
        ActAdapter= new OutOfStockItemsAdapter( this, item_list);
        rvItems.setAdapter( ActAdapter);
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


}