package com.product.sfa.customer.customeroperation.customercoupon;

//import androidx.annotation.NonNull;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.coupons.couponCollection.SerialArrayList;
import com.product.sfa.inventory.coupons.couponCollection.SerialLeafArrayList;
import com.product.sfa.inventory.coupons.couponCollection.SerialNumberListener;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.BookLeafDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookLeafTempCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.BookTempCustomerDetailsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.CouponVanStockTableAdapter;
import com.squareup.picasso.Picasso;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class CouponIssuingDetailActivity extends AppCompact implements SerialNumberListener {
    ImageView ivBack, ivSearch, ivClear,ivImage;
    RelativeLayout rlTitle, rlReason,rlBack;
    TextView tvIssuedqty,tvAmount,tvItemName,tvPrice,tvqty, tvActivityTitle, tvNoData;
    View albView;
    int LeafCount = 0;
    EditText etSearch;
    Button btnDone;
    String Checked  = "N";
    ImageView iv_un_checked;
    private ArrayList<SerialArrayList> coupon_list = new ArrayList<>();
    private ArrayList<CustomerCouponDatamodel> item_list = new ArrayList<>();
    private ArrayList<SerialLeafArrayList> StockList = new ArrayList<>();
    private com.product.sfa.customer.customeroperation.customercoupon.CouponIssuingDetailAdapter couponIssuingDetailAdapter;
    private RecyclerView rvItems;
    Animation fadeInAnimation;
    private String index,cpmId,cpmName, qty,price,customer_id,CpmImage;
    LanguageManager languageManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            CouponVanStockTableAdapter.init(this);
            BookLeafDetailsTableAdapter.init(this);
            BookTempCustomerDetailsTableAdapter.init(this);
            BookLeafTempCustomerDetailsTableAdapter.init(this);
            setContentView(R.layout.activity_coupon_isuuing_detail);
            cast();
            getIntentValues();
            initValuesToViews();
            initIssuingRecyclerView();
            listener();
            setInitData();
            //tvPrice.setText(price);
            tvPrice.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(price)));

            tvqty.setText(qty);
            checkedCount();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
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
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners)this)
                .isCancelable(false)
                .show();
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("CpmID")) {
            cpmId = getIntent().getStringExtra("CpmID");
            index = getIntent().getStringExtra("Index");
            cpmName = getIntent().getStringExtra("CpmName");
            CpmImage = getIntent().getStringExtra("CpmImage");
            qty = getIntent().getStringExtra("Qty");
            price = getIntent().getStringExtra("Price");
            customer_id = getIntent().getStringExtra("customer_id");


        } else {
            throw new RuntimeException(getResources().getString(R.string.No_Coupon_intent));
        }
    }
    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        cpmId = savedInstanceState.getString("CpmID");
        index = getIntent().getStringExtra("Index");
        cpmName = getIntent().getStringExtra("CpmName");
        CpmImage = getIntent().getStringExtra("CpmImage");
        qty = getIntent().getStringExtra("Qty");
        price = getIntent().getStringExtra("Price");
        customer_id = getIntent().getStringExtra("customer_id");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);

        outState.putString("CpmID", cpmId);
        outState.putString("Index", index);
        outState.putString("CpmName", cpmName);
        outState.putString("CpmImage", CpmImage);
        outState.putString("Qty", qty);
        outState.putString("Price", price);
        outState.putString("customer_id", customer_id);

    }

    @Override
    protected void onResume() {
        super.onResume();

    }
    @Override
    public void onBackPressed() {
        try {
            BookTempCustomerDetailsTableAdapter.updateBookCheckedStatusBycpmid(cpmId, "N");
            BookLeafTempCustomerDetailsTableAdapter.updateBookCheckedStatusBycpmid(cpmId, "N");
            finish();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }


    private void setInitData() {
        try {
            ArrayList<SerialArrayList> coupon_listtable = new ArrayList<>();
            boolean allChecked = true;
            //coupon_listtable.addAll(CouponVanStockTableAdapter.getAllVanStockDetailsNameByIdnew(cpmId));
            coupon_listtable.addAll(CouponVanStockTableAdapter.getAllVanStockDetailsNameByIdnewcust(cpmId));
            for (int i = 0; i < coupon_listtable.size(); i++) {
                SerialArrayList model = new SerialArrayList();
                model.setCpb_BookNumber(coupon_listtable.get(i).getCpb_BookNumber());
                model.setQty(coupon_listtable.get(i).getQty());
                model.setIsChecked(coupon_listtable.get(i).getIsChecked());
                model.setCpb_ID(coupon_listtable.get(i).getCpb_ID());
                //model.setIsChecked("N");
                if (languageManager.getLang().equals("en")) {
                    model.setCpm_Name(coupon_listtable.get(i).getCpm_Name());
                } else {
                    model.setCpm_Name(coupon_listtable.get(i).getCpm_ArName());
                }
                StockList.clear();
                StockList.addAll(BookLeafDetailsTableAdapter.getAllBookLeafDetailsDataByID(coupon_listtable.get(i).getCpb_ID()));
                LeafCount = StockList.size();
                model.setLeafCount(String.valueOf(LeafCount));
                coupon_list.add(model);

                if (!"Y".equals(coupon_listtable.get(i).getIsChecked())) {
                    allChecked = false;
                }
            }

//        if (allChecked) {
//            iv_un_checked.setImageDrawable(getDrawable(R.drawable.checked));
//        } else {
//            iv_un_checked.setImageDrawable(getDrawable(R.drawable.unchecked));
//        }

            couponIssuingDetailAdapter.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }


    }

    private void checkedCount() {
        try {
            //Double amt=0.0;
            ArrayList<SerialArrayList> list = new ArrayList<>();
            for (int i = 0; i < coupon_list.size(); i++) {
                SerialArrayList model1 = coupon_list.get(i);
                if (model1.getIsChecked().equals("Y")) {
                    list.add(model1);
                }
            }

            int Count = (list.size());
            tvIssuedqty.setText(String.valueOf(Count));
            double amt=Double.parseDouble(price)*Double.parseDouble(tvIssuedqty.getText().toString());
            tvAmount.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(price)*Double.parseDouble(tvIssuedqty.getText().toString())) + " ");
           // tvAmount.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(tvPrice.getText().toString())*Double.parseDouble(tvIssuedqty.getText().toString())) + " ");

            if (Count == coupon_list.size()) {
                Checked = "Y";
                iv_un_checked.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.checked, null));

            } else {
                Checked = "N";
                iv_un_checked.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unchecked, null));
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }


    private void listener() {
        try {
            rlBack.setOnClickListener(view -> {
                BookTempCustomerDetailsTableAdapter.updateBookCheckedStatusBycpmid(cpmId, "N");
                BookLeafTempCustomerDetailsTableAdapter.updateBookCheckedStatusBycpmid(cpmId, "N");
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
                        couponIssuingDetailAdapter.updateList(filterSearch(editable.toString().toLowerCase()));
                    } else {
                        couponIssuingDetailAdapter.updateList(coupon_list);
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
                            for (int i = 0; i < coupon_list.size(); i++) {
                                SerialArrayList model = coupon_list.get(i);
                                model.setIsChecked("Y");
                            }

                            couponIssuingDetailAdapter.notifyDataSetChanged();
                            checkedCount();
                            BookTempCustomerDetailsTableAdapter.updateBookCheckedStatusBycpmid(cpmId, "Y");
                            BookLeafTempCustomerDetailsTableAdapter.updateBookCheckedStatusBycpmid(cpmId, "Y");

//                        updateTotal();
                        } else {

                            Checked = "N";
                            iv_un_checked.setImageDrawable(getDrawable(R.drawable.unselected));
                            ArrayList<SerialArrayList> list = new ArrayList<>();
                            for (int i = 0; i < coupon_list.size(); i++) {
                                SerialArrayList model = coupon_list.get(i);
                                model.setIsChecked("N");
                            }
                            couponIssuingDetailAdapter.notifyDataSetChanged();
                            checkedCount();
                            BookTempCustomerDetailsTableAdapter.updateBookCheckedStatusBycpmid(cpmId, "N");
                            BookLeafTempCustomerDetailsTableAdapter.updateBookCheckedStatusBycpmid(cpmId, "N");
                            // updateTotal();
                        }
                    } catch (Exception e) {
                        //showAlertDialog("Alert", String.valueOf(e), "OK", "", "", "");
                    }
                }
            });

            btnDone.setOnClickListener(view -> {
                Intent resultIntent = new Intent();
                resultIntent.putExtra("customer_id", customer_id);
                resultIntent.putExtra("CpmID", cpmId);
                resultIntent.putExtra("CpmName", cpmName);
                resultIntent.putExtra("Index", index);
                resultIntent.putExtra("Issuedqty", tvIssuedqty.getText().toString());
                resultIntent.putExtra("Amt", tvAmount.getText().toString());
                setResult(RESULT_OK, resultIntent);
                finish();
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    public ArrayList<SerialArrayList> filterSearch(String searchKey) {
        ArrayList<SerialArrayList> list = new ArrayList<>();
        for (int i = 0; i < coupon_list.size(); i++) {
            SerialArrayList model = coupon_list.get(i);
            if (model.getCpb_BookNumber().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }
    private void initIssuingRecyclerView() {
        try {
            rvItems = findViewById(R.id.rv_items);
            setCustomerLayoutManager();
            couponIssuingDetailAdapter = new CouponIssuingDetailAdapter(this, coupon_list, cpmName);
            rvItems.setAdapter(couponIssuingDetailAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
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
        try {
            tvActivityTitle.setText(R.string.coupon_issuing);

            if (!CpmImage.equals("")) {
                Picasso.get().load(CpmImage).into(ivImage);
            } else {
                ivImage.setImageDrawable(getResources().getDrawable(R.drawable.image, null));
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void cast() {
        try {
            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            rlReason = findViewById(R.id.rl_reason_serial);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            iv_un_checked = findViewById(R.id.iv_must_sell);
            tvPrice = findViewById(R.id.tv_price);
            tvqty = findViewById(R.id.tv_qty);
            tvIssuedqty = findViewById(R.id.coll_qty);
            tvAmount = findViewById(R.id.amt);
            ivSearch = albView.findViewById(R.id.iv_search);
            etSearch = findViewById(R.id.tv_search);
            ivClear = findViewById(R.id.iv_clear);
            ivImage = findViewById(R.id.iv_item);
            tvNoData = findViewById(R.id.tv_nodata_loadin_details);
            btnDone = findViewById(R.id.btn_confirm_loadin_details);
            rlTitle = albView.findViewById(R.id.rl_title);
            fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
            languageManager = new LanguageManager(this);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    @Override
    public void SerialDataupdate(int pos, String bookid, String status) {
        try {
            BookTempCustomerDetailsTableAdapter.updateBookCheckedStatus(bookid, status);
            checkedCount();
            BookLeafTempCustomerDetailsTableAdapter.updateBookCheckedStatus(bookid, status);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    public void delete(int pos) {

    }
}