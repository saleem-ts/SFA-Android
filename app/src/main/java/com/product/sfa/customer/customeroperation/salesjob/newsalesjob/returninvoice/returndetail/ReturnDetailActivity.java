package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.returndetail;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.res.ColorStateList;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.ReturnArrayList;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.ColorUtil;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;

import com.product.sfa.utils.sqlite.adapter.NewPreviousReturnDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.SalesTransactionDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReturnItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;

import com.product.sfa.utils.sqlite.model.PreviousReturnDetailsDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class ReturnDetailActivity extends AppCompact implements CustomAlertDialogOld.OnAlertButtonClickListeners{


    private RecyclerView rvItems;
    private Spinner rtnTypeSpinner;
    SpinnerAdapter rtnTypeAdapter;
    private ArrayList<PreviousReturnDetailsDataModel> item_list = new ArrayList<>();
    private ArrayList<SpinnerDataModel> returnList;

    ImageView ivBack;
    TextView tvActivityTitle,tvSubTotal,tvVat,tvTotalAmount,tvSubTotalAmt,tvVatAmt,tvRetType,tvRetNo,tvDate,tvTime;
    Button btnProceed,iconimg;
    String PageNameNew;

    RelativeLayout rl_title,rlBack;
    View albView;
    String type, oty_id, headId, customer_id,comments,retno,datetime;
    String[] itemName = {"Shirt","Shirt","Shirt","Shirt","Shirt","Shirt","Shirt","Shirt"};
    String[] orderType = {"G","B","B","G","G","B","B","G"};
    String[] invoiceNo = {"123456123456","123456123456","123456123456","123456123456","123456123456","123456123456","123456123456","123456123456"};
    String[] reason = {"ECS","EXP","EXP","EXP","EXP","EXP","EXP","EXP"};
    String[] caseQty = {"1","1","1","1","1","1","1","1"};
    String[] pieceQty = {"1","1","1","1","1","1","1","1"};
    String[] amount = {"120.00","120.00","120.00","120.00","120.00","120.00","120.00","120.00"};

    private ReturnDetailAdapter returnDetailAdapter;

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_return_detail);
        try {

            SalesTransactionDetailTableAdapter.init(this);
            NewPreviousReturnDetailTableAdapter.init(this);
            CustomerItemsTableAdapter.init(this);
            ReturnItemsTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            getIntentValues();
            cast();
            initValuesToViews();
            initCustomerRecyclerView();
            getCustomerData();
            listeners();
            rl_title.setOnClickListener(view -> {
                finish();
            });

            if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void fontSizeAssign(float i) {
        tvActivityTitle.setTextSize(i + 2);

    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialogOld.Builder()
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
    public void onBackPressed() {
        finish();
    }



    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    private void getCustomerData() {
        try {
            item_list.clear();
            //tvOrderType.setText(CustomerOrderTypeTableAdapter.getOrderTypeName(customer_id,oty_id));
            NewPreviousReturnDetailTableAdapter.getNewPreviousReturnDetails(headId);
            item_list.addAll(NewPreviousReturnDetailTableAdapter.getNewPreviousReturnDetails(headId));
            float subTotal = 0;
            for (int i = 0; i < item_list.size(); i++) {
                item_list.get(i).setItem_name(RouteItemsTableAdapter.getSingleItemName(item_list.get(i).getItem_id()));
                item_list.get(i).setDln_number(ReturnItemsTableAdapter.getSingleDeliveryNumber(item_list.get(i).getDln_id(), item_list.get(i).getItem_id()));
                subTotal = subTotal + (Integer.parseInt(item_list.get(i).getRcaseqty()) *
                        Float.parseFloat(item_list.get(i).getCaseprice()) + Integer.parseInt(item_list.get(i).getRpieceqty()) *
                        Float.parseFloat(item_list.get(i).getPieceprice()));
            }
            if (type.length() > 0) {
                iconimg.setText(String.valueOf(type.charAt(0)).toUpperCase());
                if (type.toString().trim().equals("GR")) {
                    //holder.customer_alphabet.setBackgroundColor(cContext.getResources().getColor(R.color.green_one));
                    iconimg.setBackgroundTintList(ColorStateList.valueOf(ColorUtil.getColorFromHEXGREENCOLORS(0)));
                } else {
                    iconimg.setBackgroundTintList(ColorStateList.valueOf(ColorUtil.getColorFromHEXREDCOLORS(0)));

                }
            }

            DateTimeModel list = new DateTimeModel();
            list.setValue(datetime);
            list.setToFormat(DateTimeModel.DD_MMM_YYYY_1);
            list.setFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS);
            tvDate.setText(DateTimeUtils.parseTwoDateFormats(list));
            DateTimeModel list2 = new DateTimeModel();
            list2.setValue(datetime);
            list2.setToFormat(DateTimeModel.HH_MM_A_2);
            list2.setFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS);
            tvTime.setText(DateTimeUtils.parseTwoDateFormats(list2));
            tvRetNo.setText(retno);
            if (String.valueOf(type.toString().trim()).equals("GR")) {
                tvRetType.setText(getText(R.string.good_return));
            } else {
                tvRetType.setText(getText(R.string.bad_return));
            }
            tvSubTotalAmt.setText(String.format("%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal) + " ");
            Double vat = ((double) Variables.vat_percentage / 100) * (double) subTotal;
            tvVatAmt.setText(String.format("%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", vat) + " ");
            tvTotalAmount.setText(StartEndDayProcessSharedPref.getCurrency() + " " + String.format("%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", subTotal + vat) + " ");

            returnDetailAdapter.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    private void getIntentValues() {
        if (getIntent().hasExtra("headId")) {
            headId = getIntent().getStringExtra("headId");
            type = getIntent().getStringExtra("type");
            customer_id = getIntent().getStringExtra("customer_id");
            comments = getIntent().getStringExtra("comments");
            retno= getIntent().getStringExtra("RetNo");
            datetime=  getIntent().getStringExtra("DateTime");
        } else {

            throw new RuntimeException("No headId has been send via intent");
        }

    }
    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        headId = savedInstanceState.getString("headId");
        //oty_id = savedInstanceState.getString("oty_id");
        type = savedInstanceState.getString("type");
        customer_id = savedInstanceState.getString("customer_id");
        comments = savedInstanceState.getString("comments");
        retno = savedInstanceState.getString("RetNo");
        datetime = savedInstanceState.getString("DateTime");

    }
    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("headId", headId);
        outState.putString("type", type);
        outState.putString("customer_id", customer_id);
        outState.putString("comments", comments);
        outState.putString("RetNo", retno);
        outState.putString("DateTime", datetime);
    }

    private void cast() {
        try {

            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            tvSubTotalAmt = findViewById(R.id.tv_sub_total_val_return_detail);
            tvVatAmt = findViewById(R.id.tv_vat_val_return_detail);
            tvTotalAmount = findViewById(R.id.tv_total_val_return_detail);
            btnProceed = findViewById(R.id.btn_proceed_return_detail);
            rl_title = albView.findViewById(R.id.rl_title);

//        iconimg = findViewById(R.id.btn_customer_icon_profile);
//        tvRetNo=findViewById(R.id.tv_request_code_previous_return_home_adapter);
//        tvRetType=findViewById(R.id.tv_category_previous_return_home_adapter);
//        tvDate=findViewById(R.id.tv_date_previous_return_home_adapter);
//        tvTime=findViewById(R.id.tv_time_previous_return_home_adapter);
            // rtnTypeSpinner = findViewById(R.id.sp_select_type_Previous_return_detail);
//        returnList = new ArrayList<>();


            //ivSearch = findViewById(R.id.iv_search_rework_detail_return);
            //etSearch = findViewById(R.id.et_search_rework_detail_return);
            //ivClear = findViewById(R.id.iv_clear_rework_detail_return);
            //itemSpinner = findViewById(R.id.sp_completed_items__rework_detail_return);
            //tvRemark = findViewById(R.id.tv_remarks_rework_details);

            new DismissKeyboard(this, findViewById(R.id.rl_return_detail));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    private void getItemdata(){

        for(int i=0;i< itemName.length;i++)
        {
            ReturnArrayList model = new ReturnArrayList();
            model.setItemName(itemName[i]);
            model.setOrderType(orderType[i]);
            model.setInvoiceNo(invoiceNo[i]);
            model.setReason(reason[i]);
            model.setCaseQty(caseQty[i]);
            model.setPieceQty(pieceQty[i]);
            model.setPieceQty(pieceQty[i]);
            model.setAmount(amount[i]);
            //item_List.add(model);
        }

        returnDetailAdapter.notifyDataSetChanged();
    }

    private void initValuesToViews() {
        try {

            if (type.equals("GR")) {
                tvActivityTitle.setText(getResources().getString(R.string.Good_Return));
            } else if (type.equals("BR")) {
                tvActivityTitle.setText(getResources().getString(R.string.Bad_Return));
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    private void initCustomerRecyclerView() {
        try {

            rvItems = findViewById(R.id.rv_items_return_detail);
            setCustomerLayoutManager();
            returnDetailAdapter = new ReturnDetailAdapter(this, item_list);
            rvItems.setAdapter(returnDetailAdapter);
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

    private void clearData() {
        item_list.clear();
        returnDetailAdapter.notifyDataSetChanged();
    }

    private void listeners(){
        try {

            rlBack.setOnClickListener(view -> {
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

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}