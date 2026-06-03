package com.product.sfa.actionhistory.loadtransfer.REturnEmptyBottle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.inventory.loadtransfer.LoadTransferGdFragment;
import com.product.sfa.inventory.loadtransfer.LoadTransferReturnemptybottle.EmptyBottleHeaderAdapter;
import com.product.sfa.inventory.loadtransfer.LoadTransferReturnemptybottle.EmptyBottleReturnDataModel;
import com.product.sfa.inventory.vanstock.goodstock.VanGoodStockArrayList;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.LoadOutCouponDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoaoutCouponHeaderTable;
import com.product.sfa.utils.sqlite.adapter.ReturnEmptyBottleLoadTransfer;
import com.product.sfa.utils.sqlite.adapter.ReturnEmptyBottleStockTableAdapter;

import java.util.ArrayList;

public class LoadTransferAHEmptyReturnActivity extends AppCompatActivity {
    ImageView ivBack, ivSearch, ivClear;
    ImageView ivDot, ivFilter;
    Button btnConfirm,btnApproval;
    RelativeLayout rlTitle,rlBack;
    EditText etSearch;
    String isPage, Id;
    TextView tvTitle, tvNoData;
    View albView, albView2;
    CardView cv_spinner1,cv_spinner2,cv_search_load_transfer;
    private LogFile logFile;
    String comment1;
    Bitmap SignImageBitmap;
    private LoadTransferAHEmptyBottleAdapter emptyBottleHeaderAdapter;
    public ProgressBar progressBar;
    Handler handler = new Handler();
    LanguageManager languageManager;
    LoadTransferGdFragment loadTransferGdFragment;
    private ArrayList<EmptyBottleReturnDataModel> ret_list = new ArrayList<>();
    private ArrayList<VanGoodStockArrayList> van_list = new ArrayList<>();
    private Spinner categorySpinner, subCatSpinner;
    SpinnerAdapter categoryAdapter, subCatAdapter;
    private ArrayList<SpinnerDataModel> categoryList;
    private ArrayList<SpinnerDataModel> subCatList;
    RecyclerView rvItems;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            ReturnEmptyBottleStockTableAdapter.init(this);
            ReturnEmptyBottleLoadTransfer.init(this);
            LoaoutCouponHeaderTable.init(this);
            LoadOutCouponDetailTableAdapter.init(this);
            setContentView(R.layout.activity_load_transfer_ahempty_return);
            getIntentValues();
            cast();
            initValuesToViews();
            initItemsRecylerView();
            getItemData();
            listner();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    private void getItemData() {
        try{
            ArrayList<EmptyBottleReturnDataModel> model = LoadOutCouponDetailTableAdapter.getConfirmData(Id);
            for (int i = 0; i < model.size(); i++) {
                EmptyBottleReturnDataModel data = new EmptyBottleReturnDataModel();
                data.setItemCode(model.get(i).getItemCode());
                data.setReturn_qty(model.get(i).getReturn_qty());
                data.setReturn_qty_du(model.get(i).getReturn_qty_du());
                data.setItemname(model.get(i).getItemname());
                data.setBal_Qty(model.get(i).getBal_Qty());
                data.setSys_qty(model.get(i).getSys_qty());

                ret_list.add(data);
            }
            emptyBottleHeaderAdapter.notifyDataSetChanged();  // Notify adapter of data change
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    private void listner() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
    }
    private void initValuesToViews() {
        tvTitle.setText(getResources().getString(R.string.load_transfer_empty_bottles));

    }

    private void cast() {
        albView = findViewById(R.id.abl_customer_selection);
        albView2 = findViewById(R.id.rl_transaction_details);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvTitle = albView.findViewById(R.id.tv_activity_title);
        ivSearch = findViewById(R.id.iv_search_load_transfer);
        etSearch = findViewById(R.id.et_search_load_transfer);
        ivClear = findViewById(R.id.iv_clear_load_transfer);
        btnConfirm = findViewById(R.id.btn_confirm_load_transfer);
        btnApproval = findViewById(R.id.btn_Send_load_transfer);
        ivDot = findViewById(R.id.iv_greendot_load_transfer);
        tvNoData = findViewById(R.id.tv_nodata_load_transfer);
        ivFilter = findViewById(R.id.iv_filter_load_transfer);
        categorySpinner = findViewById(R.id.sp_categories);
        subCatSpinner = findViewById(R.id.sp_sub_categories);
        cv_spinner1 = findViewById(R.id.cv_spinner1);
        cv_spinner2 = findViewById(R.id.cv_spinner2);
        cv_search_load_transfer = findViewById(R.id.cv_search_load_transfer);
        rlTitle = albView.findViewById(R.id.rl_title);
        progressBar = new ProgressBar(this);
        languageManager = new LanguageManager(this);


        new DismissKeyboard(this, findViewById(R.id.dl_load_transfer));


    }

    private void getIntentValues() {
        if (getIntent().hasExtra("isPage")) {
            isPage = getIntent().getStringExtra("isPage");
            Id = getIntent().getStringExtra("Id");
//
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_ID_has_been_send_via_intent));
        }
    }
    private void initItemsRecylerView() {
        rvItems = findViewById(R.id.rv_items_load_transfer);
        setCustomerLayoutManager();
        emptyBottleHeaderAdapter = new LoadTransferAHEmptyBottleAdapter(this, ret_list,isPage);
        rvItems.setAdapter(emptyBottleHeaderAdapter);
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