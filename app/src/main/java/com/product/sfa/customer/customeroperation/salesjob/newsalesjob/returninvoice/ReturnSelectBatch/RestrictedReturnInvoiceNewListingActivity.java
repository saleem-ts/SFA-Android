package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.ReturnSelectBatch;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.master.ReturnItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.model.ReturnItemsDataModel;

import java.util.ArrayList;

public class RestrictedReturnInvoiceNewListingActivity extends AppCompatActivity implements ResReturnAddInvoiceListener,CustomAlertDialogOld.OnAlertButtonClickListeners {
    private ArrayList<ReturnItemsDataModel> item_list = new ArrayList<>();
    private RestrictedReturnInvoiceListingAdapter del_note_adapter;
    private RecyclerView rvSelectItem;
    EditText etSearch;
    ImageView ivBack, ivClear;
    String customer_id,itemId,isPage,ItemName;
    RelativeLayout rlBack;
    View albView;
    TextView tvActivityTitle,tvItemCode,tvItemName;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_restricted_return_invoice_listing);
        try {
            ReturnItemsTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            getIntentItem();
            cast();
            initValuesToView();
            initCustomerRecyclerView();
            getInvoiceData();
            listeners();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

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


    private void getIntentItem() {

        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            itemId = getIntent().getStringExtra("ItemId");
            isPage = getIntent().getStringExtra("isPage");
            ItemName = getIntent().getStringExtra("ItemName");

        }
        else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent)
            );
        }
    }

        private void initCustomerRecyclerView() {
        try {
            rvSelectItem = findViewById(R.id.rv_select_item_fragment);
            setCustomerLayoutManager();
            del_note_adapter = new RestrictedReturnInvoiceListingAdapter(this, item_list);
            rvSelectItem.setAdapter(del_note_adapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
        }
    private void setCustomerLayoutManager() {
        rvSelectItem.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }


    private void cast(){
        try {
            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            etSearch = findViewById(R.id.et_search_invoice_summary);
            ivClear = findViewById(R.id.iv_clear_invoice_summary);
            tvItemCode = findViewById(R.id.tv_item_code_loadin_details_batch);
            tvItemName = findViewById(R.id.tv_item_name_load_in_details_adapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void initValuesToView() {
        try {
            tvActivityTitle.setText(getResources().getString(R.string.select_invoice));
            tvItemCode.setText(RouteItemsTableAdapter.getSingleItemCode(itemId));
            tvItemName.setText(ItemName);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void listeners() {
        try {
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
                        del_note_adapter.updateList(filter(editable.toString().toLowerCase()));
                    } else {
                        ivClear.setVisibility(View.INVISIBLE);
                        del_note_adapter.updateList(item_list);
                    }
                }

            });
            ivClear.setOnClickListener(view -> {
                etSearch.setText("");
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }


    }
    public ArrayList<ReturnItemsDataModel> filter(String searchKey) {
        ArrayList<ReturnItemsDataModel> list = new ArrayList<>();
        for (int i = 0; i < item_list.size(); i++) {
            ReturnItemsDataModel model = item_list.get(i);
            if (model.getInvoiceNumber().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }

    private void getInvoiceData() {
        try {
            item_list.clear();

            ArrayList<SpinnerDataModel> list = ReturnItemsTableAdapter.getInvoiceNumber(customer_id, itemId);
            for (int i = 0; i < list.size(); i++) {
                ReturnItemsDataModel model = new ReturnItemsDataModel();
                model.setDld_itm_ID(list.get(i).getId());
                model.setInvoiceNumber(list.get(i).getName());
                model.setInv_date(list.get(i).getInv_date());
                //   model.setArabicName(list.get(i).getArabic_name());
                item_list.add(model);

            }
            del_note_adapter.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    @Override
    public void SelectItem(int pos, String invNumber, String InvId) {
        try {
            if (isPage.equals("del_note")) {
                Intent intent = new Intent("del_note");
                intent.putExtra("del_note_name", invNumber);
                intent.putExtra("del_id", InvId);
                intent.setPackage(getPackageName());
                this.sendBroadcast(intent);
                finish();
            }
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