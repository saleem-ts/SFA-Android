package com.product.sfa.inventory.coupons.couponCollection;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Log;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;

import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;

import com.product.sfa.utils.sqlite.adapter.BookDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookLeafDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookLeafLoadinDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookLoadinDetailsTableAdapter;
import com.squareup.picasso.Picasso;


import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;



public class CouponCollectionBookDetailActivity extends AppCompact implements SerialNumberListener ,CustomAlertDialog.OnAlertButtonClickListeners {
    ImageView ivBack, ivSearch, ivClear;
    RelativeLayout rlTitle, rlReason,rlBack;
    TextView tvItemName, tvActivityTitle, tvQty, tvColl, tvNoData;
    EditText etSearch;
    ImageView ivImage;
    View albView;
    Button btnDone;
    public ProgressBar progressBar;
    String Checked  = "Y";
    ImageView iv_un_checked;
    int LeafCount;
    private ArrayList<SerialArrayList> item_list = new ArrayList<>();
    private ArrayList<SerialLeafArrayList> StockList = new ArrayList<>();
    private CouponCollectionBookDetailAdapter couponCollectionBookDetailsAdapter;
    private RecyclerView rvItems;
    private String cphId, status,index,cpdID,cpmId, cpmName,system_qty,collecetion,CpmImage;
    Animation fadeInAnimation;
    LanguageManager languageManager;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        super.onCreate(savedInstanceState);
        BookDetailsTableAdapter.init(this);
        BookLeafDetailsTableAdapter.init(this);
        BookLoadinDetailsTableAdapter.init(this);
        BookLeafLoadinDetailsTableAdapter.init(this);
        setContentView(R.layout.activity_coupon_collection_book_detail);
        cast();
        getIntentValues();
        initValuesToViews();
        initCouponBookDetailRecyclerView();
        listener();
        if(status.equals("P") || status.equals("AR"))
        {
            rlReason.setEnabled(true);
        }
        else
        {
            rlReason.setEnabled(false);
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("CpmID")) {
            cphId = getIntent().getStringExtra("CphID");
            cpmId = getIntent().getStringExtra("CpmID");
            cpdID = getIntent().getStringExtra("CpdID");
            index = getIntent().getStringExtra("Index");
            cpmName = getIntent().getStringExtra("CpmName");
            CpmImage = getIntent().getStringExtra("CpmImage");
            system_qty = getIntent().getStringExtra("Sys");
            collecetion = getIntent().getStringExtra("Coll");
            status = getIntent().getStringExtra("Status");

        } else {
            throw new RuntimeException("No Coupon has been send via intent");
        }
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        cphId = savedInstanceState.getString("CphID");
        cpmId = savedInstanceState.getString("CpmID");
        cpdID = savedInstanceState.getString("CpdID");
        index = getIntent().getStringExtra("Index");
        cpmName = getIntent().getStringExtra("CpmName");
        CpmImage = getIntent().getStringExtra("CpmImage");
        system_qty = getIntent().getStringExtra("Sys");
        collecetion = getIntent().getStringExtra("Coll");
        status = getIntent().getStringExtra("Status");


    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("CphID", cphId);
        outState.putString("CpmID", cpmId);
        outState.putString("CpdID", cpdID);
        outState.putString("Index", index);
        outState.putString("CpmName", cpmName);
        outState.putString("CpmImage", CpmImage);
        outState.putString("Sys", system_qty);
        outState.putString("Coll", collecetion);
        outState.putString("Status", status);
    }


    @Override
    protected void onResume() {
        super.onResume();
        getDetailData();
        checkedCount();

        if(status.equals("P") || status.equals("AR"))
        {
            btnDone.setVisibility(View.VISIBLE);
        }
        else
        {
            btnDone.setVisibility(View.INVISIBLE);
        }
    }

    private void getDetailData() {
        try{
        item_list.clear();
        ArrayList<SerialArrayList> itemList = new ArrayList<>();

        boolean allChecked = true;
        itemList.addAll(BookLoadinDetailsTableAdapter.getAllBookDetailsDataByID(cpdID));
        for (int i = 0; i < itemList.size(); i++) {
            SerialArrayList model = new SerialArrayList();
            model.setCpb_BookNumber(itemList.get(i).getCpb_BookNumber());
            model.setStatus(itemList.get(i).getStatus());
            model.setIsChecked(itemList.get(i).getIsChecked());
            model.setCpb_ID(itemList.get(i).getCpb_ID());
            StockList.clear();
            StockList.addAll(BookLeafLoadinDetailsTableAdapter.getAllBookLeafDetailsDataByID(itemList.get(i).getCpb_ID()));
            LeafCount = StockList.size();
            model.setLeafCount(String.valueOf(LeafCount));
            model.setHeaderstatus(status);
            item_list.add(model);

            if (!"Y".equals(itemList.get(i).getIsChecked())) {
                allChecked = false;
            }
        }

        if (allChecked) {
            iv_un_checked.setImageDrawable(getDrawable(R.drawable.checked));
        } else {
            iv_un_checked.setImageDrawable(getDrawable(R.drawable.unchecked));
        }

        couponCollectionBookDetailsAdapter.notifyDataSetChanged();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }


    private void checkedCount() {
        try {
            ArrayList<SerialArrayList> list = new ArrayList<>();
            for (int i = 0; i < item_list.size(); i++) {
                SerialArrayList model1 = item_list.get(i);
                if (model1.getIsChecked().equals("Y")) {
                    list.add(model1);
                }
            }

            int Count = (list.size());
            tvColl.setText(String.valueOf(Count));
            if (Count == item_list.size()) {
                Checked = "Y";
                iv_un_checked.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.checked, null));

            } else {
                Checked = "N";
                iv_un_checked.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unchecked, null));
            }
        }
        catch (Exception e){
            //showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }



    }


    @Override
    public void onBackPressed() {
//        if(status.equals("P")) {
//            for (int i = 0; i < item_list.size(); i++) {
//                SerialArrayList model = item_list.get(i);
//                model.setIsChecked("Y");
//            }
//
//            couponCollectionBookDetailsAdapter.notifyDataSetChanged();
//            checkedCount();
//            BookLoadinDetailsTableAdapter.updateBookCheckedStatusByDetailid(cpdID, "Y");
//        }
        finish();
    }

    private void listener() {
        try{
        rlBack.setOnClickListener(view -> {

//            if(status.equals("P")) {
//                for (int i = 0; i < item_list.size(); i++) {
//                    SerialArrayList model = item_list.get(i);
//                    model.setIsChecked("Y");
//                }
//
//                couponCollectionBookDetailsAdapter.notifyDataSetChanged();
//                checkedCount();
//                BookLoadinDetailsTableAdapter.updateBookCheckedStatusByDetailid(cpdID, "Y");
//            }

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
                    couponCollectionBookDetailsAdapter.updateList(filterSearch(editable.toString().toLowerCase()));
                } else {
                    couponCollectionBookDetailsAdapter.updateList(item_list);
                    ivClear.setVisibility(View.INVISIBLE);

                }
            }

        });
        ivClear.setOnClickListener(view -> {
            etSearch.setText("");
        });
        rlReason.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                try {
                    if (Checked.equals("N")) {
                        Checked = "Y";
                        iv_un_checked.setImageDrawable(getDrawable(R.drawable.checked));
                        //ArrayList<SerialArrayList> item_list = new ArrayList<>();
                        for (int i = 0; i < item_list.size(); i++) {
                            SerialArrayList model = item_list.get(i);
                            model.setIsChecked("Y");
                        }

                        couponCollectionBookDetailsAdapter.notifyDataSetChanged();
                        checkedCount();
//                        BookLoadinDetailsTableAdapter.updateBookCheckedStatusByDetailid(cpdID,"Y");
//                        BookLeafLoadinDetailsTableAdapter.updateBookCheckedStatusByDetailid(cpdID,"Y");
//                        updateTotal();
                    } else {

                        Checked = "N";
                        iv_un_checked.setImageDrawable(getDrawable(R.drawable.unselected));
                        ArrayList<SerialArrayList> list = new ArrayList<>();
                        for (int i = 0; i < item_list.size(); i++) {
                            SerialArrayList model = item_list.get(i);
                            model.setIsChecked("N");
                        }
                        couponCollectionBookDetailsAdapter.notifyDataSetChanged();
                        checkedCount();
//                        BookLoadinDetailsTableAdapter.updateBookCheckedStatusByDetailid(cpdID,"N");
//                        BookLeafLoadinDetailsTableAdapter.updateBookCheckedStatusByDetailid(cpdID,"N");
                       // updateTotal();
                    }
                } catch (Exception e) {
                    //showAlertDialog("Alert", String.valueOf(e), "OK", "", "", "");
                }
            }
        });
//        btnDone.setOnClickListener(view -> {
//            Intent intent = new Intent(CouponCollectionBookDetailActivity.this, CouponCollectionDetailActivity.class);
//            startActivity(intent);
//            finish();
//        });
        btnDone.setOnClickListener(view -> {
            for (SerialArrayList model : item_list) {
                BookLoadinDetailsTableAdapter.updateBookCheckedStatus(model.getCpb_ID(), model.getIsChecked());
                BookLeafLoadinDetailsTableAdapter.updateBookCheckedStatus(model.getCpb_ID(), model.getIsChecked());
            }

            Intent resultIntent = new Intent();
            resultIntent.putExtra("CphID", cphId);
            resultIntent.putExtra("CpmID", cpmId);
            resultIntent.putExtra("CpdID", cpdID);
            resultIntent.putExtra("CpmName", cpmName);
            resultIntent.putExtra("Index", index);
            resultIntent.putExtra("Sys", tvQty.getText().toString());
            resultIntent.putExtra("Coll", tvColl.getText().toString());
            setResult(RESULT_OK, resultIntent);
            finish();
        });
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    public ArrayList<SerialArrayList> filterSearch(String searchKey) {
        ArrayList<SerialArrayList> list = new ArrayList<>();
        for (int i = 0; i < item_list.size(); i++) {
            SerialArrayList model = item_list.get(i);
            if (model.getCpb_BookNumber().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }
    private void initCouponBookDetailRecyclerView() {
        rvItems = findViewById(R.id.rv_items_loadin_details);
        setCustomerLayoutManager();
        couponCollectionBookDetailsAdapter = new CouponCollectionBookDetailAdapter(this, item_list,cpmName,CpmImage);
        rvItems.setAdapter(couponCollectionBookDetailsAdapter);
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

    private void initValuesToViews() {
        try{
        tvActivityTitle.setText(R.string.coupon_collection_detail);
        tvQty.setText(system_qty);
        tvColl.setText(collecetion);
        if(!CpmImage.equals("")) {
            Picasso.get().load(CpmImage).into(ivImage);
        }else {
            ivImage.setImageDrawable(getResources().getDrawable(R.drawable.image,null) );

        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    private void cast() {
        try{
        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        ivSearch = albView.findViewById(R.id.iv_search);
        etSearch = findViewById(R.id.tv_search);
        ivClear = findViewById(R.id.iv_clear);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        tvQty = findViewById(R.id.tv_qty);
        tvNoData = findViewById(R.id.tv_nodata_loadin_details);
        tvColl = findViewById(R.id.coll_qty);
        iv_un_checked = findViewById(R.id.iv_must_sell);
        btnDone = findViewById(R.id.btn_confirm_loadin_details);
        ivImage = findViewById(R.id.iv_item);
        rlTitle = albView.findViewById(R.id.rl_title);
        rlReason = findViewById(R.id.rl_reason_serial);
        fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
        progressBar = new ProgressBar(this);
        languageManager = new LanguageManager(this);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }




    @Override
    public void SerialDataupdate(int pos, String bookid,String status) {
        item_list.get(pos).setIsChecked(status);
        couponCollectionBookDetailsAdapter.notifyDataSetChanged();
//        BookLoadinDetailsTableAdapter.updateBookCheckedStatus(bookid,status);
        checkedCount();
//        BookLeafLoadinDetailsTableAdapter.updateBookCheckedStatus(bookid,status);
    }

    @Override
    public void delete(int pos) {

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