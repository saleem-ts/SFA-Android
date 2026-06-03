package com.product.sfa.lmd.action_history.AHLoadIn.serial;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;

import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;

import com.product.sfa.lmd.action_history.AHLoadIn.AHLoadInBatchTableAdapter;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class AHLoadInSerialActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners{
    RelativeLayout rl_Back;
    RecyclerView rvSerialBatch;
    TextView tvActivityTittle, tvItemCode, tvItemName, tvCategory, tvPcCount, tvType,tvUom,tvLUom,tvItemDesc,tvHUomName,tvHUomQty,tvLowerUomName,tvLuomQty;;
    View inventView;
    Button btn_Done;
    public ProgressBar progressBar;
    //pagination
    LinearLayoutManager layoutManager;
    String progressFlag = "0";
    String stopFunctionCall = "0";
    int i = 1;
    String  ItemName, ItemCode, location, type, itemId,dspId,status,lineNumber,ItemDesc,ItemNameArabic,weighing;
    private ArrayList<BatchArrayList> serial_batch_List = new ArrayList<>();
    private AHLoadInSerialAdapter serial_batch_Adapter;
    String sysHigherQty,sysLowerQty,sysHigherUom,sysLowerUom,frompage,transType;

    String Index;
    LinearLayout liPromotionType;
    int totalQty = 0,totalQtyLower=0;
    LanguageManager languageManager;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ahload_in_serial);
        AHLoadInBatchTableAdapter.init(this);
        RouteItemsSelUOMTableAdapter.init(this);
        getIntentValues();
        cast();
        initValuesToViews();
        lisners();
        initItemsRecyclerView();
        rvSerialBatch.scrollToPosition(0);
        getRequestHeaderDataPagination(1,"normal");
    }
    private void getIntentValues() {
        if (getIntent().hasExtra("ItemCode")) {
            ItemCode = getIntent().getStringExtra("ItemCode");
            ItemName = getIntent().getStringExtra("ItemName");
            location = getIntent().getStringExtra("location");
            type = getIntent().getStringExtra("type");
            itemId = getIntent().getStringExtra("itemId");
            Index = (getIntent().getStringExtra("Index"));
            sysHigherQty = (getIntent().getStringExtra("sysHigherQty"));
            sysLowerQty = (getIntent().getStringExtra("sysLowerQty"));
            sysLowerUom = (getIntent().getStringExtra("sysLowerUom"));
            sysHigherUom = (getIntent().getStringExtra("sysHigherUom"));
            dspId = (getIntent().getStringExtra("dspId"));
            status = (getIntent().getStringExtra("status"));
            lineNumber = (getIntent().getStringExtra("lineNumber"));
            ItemDesc = (getIntent().getStringExtra("ItemDesc"));
            frompage = (getIntent().getStringExtra("frompage"));
            transType = (getIntent().getStringExtra("transType"));
            ItemNameArabic = (getIntent().getStringExtra("ItemNameArabic"));
            weighing = (getIntent().getStringExtra("weighing"));


        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }
    }
    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        ItemCode = savedInstanceState.getString("ItemCode");
        ItemName = savedInstanceState.getString("ItemName");
        location = savedInstanceState.getString("location");
        type = savedInstanceState.getString("type");
        itemId = savedInstanceState.getString("itemId");
        Index = savedInstanceState.getString("Index");
        sysHigherQty = savedInstanceState.getString("sysHigherQty");
        sysLowerQty = savedInstanceState.getString("sysLowerQty");
        sysLowerUom = savedInstanceState.getString("sysLowerUom");
        sysHigherUom = savedInstanceState.getString("sysHigherUom");
        dspId = savedInstanceState.getString("dspId");
        status = savedInstanceState.getString("status");
        lineNumber = savedInstanceState.getString("lineNumber");
        ItemDesc = savedInstanceState.getString("ItemDesc");
        transType = savedInstanceState.getString("transType");
        ItemNameArabic = savedInstanceState.getString("ItemNameArabic");
        weighing = savedInstanceState.getString("weighing");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("ItemCode", ItemCode);
        outState.putString("ItemName", ItemName);
        outState.putString("location", location);
        outState.putString("type", type);
        outState.putString("itemId", itemId);
        outState.putString("Index", Index);
        outState.putString("sysHigherQty", sysHigherQty);
        outState.putString("sysLowerUom", sysLowerUom);
        outState.putString("sysHigherUom", sysHigherUom);
        outState.putString("dspId", dspId);
        outState.putString("status", status);
        outState.putString("lineNumber", lineNumber);
        outState.putString("ItemDesc", ItemDesc);
        outState.putString("transType", transType);
        outState.putString("ItemNameArabic", ItemNameArabic);
        outState.putString("weighing", weighing);
    }
    @Override
    protected void onResume() {
        super.onResume();

    }
    private void initItemsRecyclerView() {

        layoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
        rvSerialBatch.setLayoutManager(layoutManager);
        serial_batch_Adapter = new AHLoadInSerialAdapter( this, serial_batch_List);
        rvSerialBatch.setAdapter(serial_batch_Adapter);
    }
    private void getRequestHeaderDataPagination(int count,String type) {
        try {

        if (type.equals("normal")) {
            serial_batch_List.clear();
        }
        ArrayList<BatchArrayList> model = AHLoadInBatchTableAdapter.getAHBatchDataPagination(itemId, dspId,"S",transType,count);

        for (int i = 0; i < model.size(); i++) {
            BatchArrayList data = new BatchArrayList();
            data.setBatch_Code(model.get(i).getBatch_Code());
            data.setBatch_Date(model.get(i).getBatch_Date());
            data.setChecked(model.get(i).getChecked());

            data.setDspSerialId(model.get(i).getDspSerialId());
            serial_batch_List.add(data); //saving data into arraylist
        }
        serial_batch_Adapter.notifyDataSetChanged();
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), "OK", "", "","");
        }
    }
    private void cast() {
        try {
        inventView = findViewById(R.id.abl_customer_selection);
        rl_Back = inventView.findViewById(R.id.rl_back);
        tvActivityTittle = inventView.findViewById(R.id.tv_activity_title);
        tvItemCode = findViewById(R.id.tv_item_code_loadin_details_batch);
        tvItemName = findViewById(R.id.tv_item_name_load_in_details_adapter);
        tvItemDesc = findViewById(R.id.tv_item_desc_load_in_details_adapter);
        tvCategory = findViewById(R.id.tv_trans_type_load_in_details_adapter);
        btn_Done = findViewById(R.id.btn_done_loadin_batch);
        tvPcCount = findViewById(R.id.tv_total_load_qty_Uom_count);
        tvUom = findViewById(R.id.tv_total_load_qty_Uom);
        tvLUom = findViewById(R.id.tv_total_load_H_uom_count_serial_delivery_details);
        tvType = findViewById(R.id.tv_type);
        tvHUomName = findViewById(R.id.tv_higher_uom_name_batch);
        tvLowerUomName = findViewById(R.id.tv_lower_uom_name_batch);
        tvHUomQty = findViewById(R.id.tv_higher_uom_qty_name_batch);
        tvLuomQty = findViewById(R.id.tv_lower_uom_qty_name_batch);
        liPromotionType = findViewById(R.id.li_promotion_type);
        rvSerialBatch = findViewById(R.id.rv_items);
        progressBar = new ProgressBar(this);
        languageManager = new LanguageManager(this);

        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.alert), "", "","");
        }

    }
    private void initValuesToViews() {
        try {
            if(frompage.equals("ah")) {
                tvActivityTittle.setText(getResources().getString(R.string.AH_Load_In_Item_Detail));
            }
            else if(frompage.equals("kpi")){
                tvActivityTittle.setText(getResources().getString(R.string.KPI_Load_In_Item_Detail));

            }
        tvItemCode.setText(ItemCode);
            if(languageManager.getLang().equals("en"))
                tvItemName.setText(ItemName);
            else
                tvItemName.setText(ItemNameArabic);

        String uomId = RouteItemsTableAdapter.getBaseUom(itemId);
        totalQty = Integer.parseInt(sysHigherQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysHigherUom));
        tvHUomName.setText("");
        tvHUomQty.setText("");
        tvLowerUomName.setText("");
        tvLuomQty.setText("");

        if (Integer.parseInt(sysHigherQty) > 0) {

            tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(sysHigherUom) + " - " + sysHigherQty);

            if (sysHigherUom.equals(uomId)) {

                tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(sysHigherUom) + " - " + sysHigherQty);
            } else {

                tvHUomName.setText(ItemsUOMTableAdapter.getSingleUomName(sysHigherUom) + " - " + sysHigherQty);
                tvHUomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(sysHigherUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysHigherUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + sysHigherQty + " " + ItemsUOMTableAdapter.getSingleUomName(sysHigherUom) + " = " + String.valueOf(totalQty) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");


            }
        }
        else
        {
            tvHUomName.setText("");
            tvHUomQty.setText("");
        }

        totalQtyLower = Integer.parseInt(sysLowerQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysLowerUom));

        if (Integer.parseInt(sysLowerQty) > 0) {

            tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(sysLowerUom) + " - " + sysLowerQty);

            if (sysHigherUom.equals(uomId)) {

                tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(sysLowerUom) + " - " + sysLowerQty);
            } else {

                tvLowerUomName.setText(ItemsUOMTableAdapter.getSingleUomName(sysLowerUom) + " - " + sysLowerQty);
                tvLuomQty.setText(" (" + " 1 " + ItemsUOMTableAdapter.getSingleUomName(sysLowerUom) + " = " + RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemId, sysLowerUom) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + "  ,  " + sysLowerQty + " " + ItemsUOMTableAdapter.getSingleUomName(sysLowerUom) + " = " + String.valueOf(totalQtyLower) + " " + ItemsUOMTableAdapter.getSingleUomName(uomId) + " )");


            }
        }
        else
        {
            tvLowerUomName.setText("");
            tvLuomQty.setText("");
        }
        }
        catch (Exception e){
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e), getResources().getString(R.string.ok), "", "","");
        }
    }
    private void lisners() {
        rl_Back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        btn_Done.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();

            }

        });
        rvSerialBatch.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                super.onScrolled(recyclerView, dx, dy);
                // Check if the last item is visible
                int lastVisibleItemPosition = layoutManager.findLastCompletelyVisibleItemPosition();
                int itemCount = layoutManager.getItemCount();
                if (lastVisibleItemPosition == itemCount - 1) {
                    // End of list is reached
                    // Perform the desired action here
                    if (stopFunctionCall.equals("0")) {
                        progressFlag = "1";
                        i++;

                        getRequestHeaderDataPagination( i, "scroll");

                    }
                }


            }

            public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
                super.onScrollStateChanged(recyclerView, newState);
                switch (newState) {
                    case RecyclerView.SCROLL_STATE_IDLE:
                        //The RecyclerView is not scrolling
                        btn_Done.setAlpha(1.0f);
                        btn_Done.setEnabled(true);

                        break;
                    case RecyclerView.SCROLL_STATE_DRAGGING:
                        //Scrolling now
                        btn_Done.setAlpha(0.5f);
                        btn_Done.setEnabled(false);

                        break;
                    case RecyclerView.SCROLL_STATE_SETTLING:
                        //Scroll Settling
                        btn_Done.setAlpha(0.5f);
                        btn_Done.setEnabled(false);

                        break;
                }
            }
        });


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
}