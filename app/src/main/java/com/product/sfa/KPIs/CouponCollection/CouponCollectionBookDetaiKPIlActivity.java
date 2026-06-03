package com.product.sfa.KPIs.CouponCollection;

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
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.coupons.couponCollection.CouponCollectionDataModel;
import com.product.sfa.inventory.coupons.couponCollection.SerialLeafArrayList;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.SelCouponCollectionDetailDataKeys;
import static com.product.sfa.utils.volley.Constants.SelCouponCollectionDetailDataPHP;
import static com.product.sfa.utils.volley.Constants.SelCouponCollectionDetailDataTag;


public class CouponCollectionBookDetaiKPIlActivity extends AppCompatActivity implements CustomVolleyRequest.OnCustomVolleyRequestCallBack, CustomAlertDialog.OnAlertButtonClickListeners {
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
    private ArrayList<CouponCollectionDataModel> item_list = new ArrayList<>();
    private ArrayList<SerialLeafArrayList> StockList = new ArrayList<>();
    private CouponCollectionBookDetailKPIAdapter couponCollectionBookDetailsAdapter;
    private RecyclerView rvItems;
    private String cphId, transid,cpmId,qty,sysqty;
    Animation fadeInAnimation;
    LanguageManager languageManager;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_coupon_collection_kpi_book_detail);
        cast();
        getIntentValues();
        initValuesToViews();
        initCouponBookDetailRecyclerView();
        listener();
        getDetailData();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

        }

//        if(status.equals("P") || status.equals("AR"))
//        {
//            rlReason.setEnabled(true);
//        }
//        else
//        {
//            rlReason.setEnabled(false);
//        }
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("cpmid")) {
            transid = getIntent().getStringExtra("transid");
            cpmId = getIntent().getStringExtra("cpmid");
            qty = getIntent().getStringExtra("qty");
            sysqty = getIntent().getStringExtra("sysqty");
        } else {
            throw new RuntimeException("No Coupon has been send via intent");
        }
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        cphId = savedInstanceState.getString("transid");
        cpmId = savedInstanceState.getString("cpmid");


    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("CphID", cphId);
        outState.putString("CpmID", cpmId);
    }


    @Override
    protected void onResume() {
        super.onResume();
//        checkedCount();

//        if(status.equals("P") || status.equals("AR"))
//        {
//            btnDone.setVisibility(View.VISIBLE);
//        }
//        else
//        {
//            btnDone.setVisibility(View.INVISIBLE);
//        }
    }

    private void getDetailData() {
        try{
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + SelCouponCollectionDetailDataPHP)
                    .setListener(this)
                    .setKeys(SelCouponCollectionDetailDataKeys)
                    .setValues(new String[]{cpmId,transid})
                    .setTag(SelCouponCollectionDetailDataTag)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            if (progressBar.isShowing()) {
                progressBar.dismiss();
            }
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage,getResources().getString(R.string.ok), "", "", "");
        }
    }


    private void checkedCount() {
        try {
            ArrayList<CouponCollectionDataModel> list = new ArrayList<>();
            for (int i = 0; i < item_list.size(); i++) {
                CouponCollectionDataModel model1 = item_list.get(i);
                if (model1.getIs_checked().equals("Y")) {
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

    }
    public ArrayList<CouponCollectionDataModel> filterSearch(String searchKey) {
        ArrayList<CouponCollectionDataModel> list = new ArrayList<>();
        for (int i = 0; i < item_list.size(); i++) {
            CouponCollectionDataModel model = item_list.get(i);
            if (model.getCpb_BookNumber().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }
    private void initCouponBookDetailRecyclerView() {
        try{
        rvItems = findViewById(R.id.rv_items_loadin_details);
        setCustomerLayoutManager();
        couponCollectionBookDetailsAdapter = new CouponCollectionBookDetailKPIAdapter(this, item_list,transid,cpmId);
        rvItems.setAdapter(couponCollectionBookDetailsAdapter);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage,getResources().getString(R.string.ok), "", "", "");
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
        try{
        tvActivityTitle.setText(R.string.coupon_collection_detail);
        tvColl.setText(qty);
        if(sysqty.equals(qty))
        {
            iv_un_checked.setImageDrawable(getDrawable(R.drawable.selected));
        }else {

            iv_un_checked.setImageDrawable(getDrawable(R.drawable.unselected));
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage,getResources().getString(R.string.ok), "", "", "");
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
        tvNoData = findViewById(R.id.tv_nodata_loadin_details);
        tvColl = findViewById(R.id.coll_qty);
        iv_un_checked = findViewById(R.id.iv_must_sell);
        btnDone = findViewById(R.id.btn_confirm_loadin_details);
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
            showAlertDialog(getResources().getString(R.string.alert), fullMessage,getResources().getString(R.string.ok), "", "", "");
        }
    }






    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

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
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
      try {
        switch (String.valueOf(tag)) {
            case SelCouponCollectionDetailDataTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    tvNoData.setVisibility(View.VISIBLE);
//                    tvtotal_count.setText("0");

                } else {
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.SelCouponCollectionDetailDataJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {
                        CouponCollectionDataModel model = new CouponCollectionDataModel();
                        model.setCpb_BookNumber(res[i][0]);
                        model.setLeaf_count(res[i][1]);
                        model.setIs_checked(res[i][2]);


                        item_list.add(model);

                    }
                    couponCollectionBookDetailsAdapter.notifyDataSetChanged();


                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                }
            }
            break;

        }
      } catch (Exception ex) {
          ex.printStackTrace();
          StackTraceElement element = ex.getStackTrace()[0];
          String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
          String fullMessage = String.valueOf(ex) + "\n" + location;
          showAlertDialog(getResources().getString(R.string.alert), fullMessage,getResources().getString(R.string.ok), "", "", "");
      }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }
}