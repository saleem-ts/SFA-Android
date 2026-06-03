package com.product.sfa.merchandising.DisputeRequest.DisputeRequestForm.DisputeRequestFormDetail;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.login.LoginSharedPref;

import com.product.sfa.merchandising.DisputeRequest.SelectedCount;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Arrays;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.OutstandingInvoicePHP;
import static com.product.sfa.utils.volley.Constants.OutstandingInvoiceTag;

public class DisputeRequestFormDetailActivity extends AppCompact implements CustomVolleyRequest.OnCustomVolleyRequestCallBack,
        CustomAlertDialog.OnAlertButtonClickListeners, SelectedCount {
    View ablView;
    TextView tvTitle, tvRange, tvSelectedInvoiceCount, tvNodata;
    ImageView ivMenu, ivClear, ivCheckBox;
    EditText etSearch;
    int selectedCount=0;
    CardView cvSearch;
    RelativeLayout rlBack,rlCheck;
    Button btnDone;
    RecyclerView rvDetail;
    String Checked = "N";
    String pid_pih_ID ="nodata";
    String[] id={};
    String cusID;
  ProgressBar progressBar;

    private ArrayList<DisputeRequestFormDetailModel> itemList = new ArrayList<>();
    private DisputeRequestFormDetailAdapter disputeRequestFormDetailAdapter;

    String[] itemName = {"IV02154", "IV45872", "IC1545", "IG12543"};
    String[] itemCode = {"IC35826", "IC35827", "IC35828", "IC35829"};
    String[] itemLabel = {"Invoice", "Other", "Invoice", "Other"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            setContentView(R.layout.activity_dispute_request_form_detail);
            cast();
            initValuesToViews();
            getIntentValues();
            initItemsRecyclerView();
            getItemData();
            listners();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void getIntentValues() {
        if (getIntent().hasExtra("pid_pih_ID")) {
            pid_pih_ID = getIntent().getStringExtra("pid_pih_ID");
            cusID = getIntent().getStringExtra("cusID");
            String x =pid_pih_ID;
            if (pid_pih_ID.equals("nodata")){}else
                id = pid_pih_ID.split(",");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_ID_has_been_send_via_intent));
        }
    }
    private void initValuesToViews() {
        tvTitle.setText(getResources().getString(R.string.Select_Invoices));

    }

    private void cast() {
        try {
            ablView = findViewById(R.id.abl_title);
            ivMenu = ablView.findViewById(R.id.iv_menu);
            tvTitle = ablView.findViewById(R.id.tv_activity_title);
            rlBack = ablView.findViewById(R.id.rl_back);
            etSearch = findViewById(R.id.et_search);
            ivCheckBox = findViewById(R.id.iv_selectAll);
            rlCheck = findViewById(R.id.rl_check);
            ivClear = findViewById(R.id.iv_clear);
            cvSearch = findViewById(R.id.cv_search);
            btnDone = findViewById(R.id.btn_confirm);
            tvSelectedInvoiceCount = findViewById(R.id.tv_total_invoice_count);

            progressBar = new ProgressBar(this);
            tvNodata = findViewById(R.id.tv_no_data);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }


    private void initItemsRecyclerView() {
        try {
            rvDetail = findViewById(R.id.rv_details);
            setCustomerLayoutManager();
            disputeRequestFormDetailAdapter = new DisputeRequestFormDetailAdapter(this, itemList);
            rvDetail.setAdapter(disputeRequestFormDetailAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }


    private void setCustomerLayoutManager() {
        rvDetail.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    private void getItemData() {

//        try {
            CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
            if (status.isConnected() != null) {
//                progressBar.setCancelable(false);
//                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(URLNEW + OutstandingInvoicePHP)
                        .setKeys(Constants.OutstandingInvoiceKeys)
                        .setValues(new String[]{cusID,String.valueOf(LoginSharedPref.getUsrId())})
                        .setTag(OutstandingInvoiceTag)
                        .setListener(this)
                        .setLogfile(true)
                        .start();
            } else {
                showAlertDialog("", getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                        getResources().getString(R.string.ok), "", "");
            }
//        }catch (Exception e){}
//            progressBar.dismiss();
        }

    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setListener(this)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .isCancelable(false)
                .show();
    }
    private String getApprovalItemsJson() throws JSONException {
        JSONObject obj;
        ArrayList<DisputeRequestFormDetailModel> list1 = new ArrayList<>();
        for (int i = 0; i < itemList.size(); i++) {
            DisputeRequestFormDetailModel model = itemList.get(i);
            if (model.getChecklist().equals(Boolean.TRUE)) {
                list1.add(model);
            }
        }
        JSONArray jsonArray1 = new JSONArray();
        for (int i = 0; i < list1.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("oidID", list1.get(i).getOid_ID());
                obj.put("Balance", list1.get(i).getInvoiceBalance());

            }catch (Exception ex) {
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
            }
            jsonArray1.put(obj);
        }

        return String.valueOf(jsonArray1);

    }
    private void listners() {
        try {

            rlBack.setOnClickListener(view -> {
                finish();


            });
            btnDone.setOnClickListener(view -> {
//            Intent intent = new Intent(DisputeRequestFormDetailActivity.this, DisputeRequestCompletedActivity.class);
//            startActivity(intent);

                ArrayList<DisputeRequestFormDetailModel> list1 = new ArrayList<>();
                for (int i = 0; i < itemList.size(); i++) {
                    DisputeRequestFormDetailModel model = itemList.get(i);
                    if (model.getChecklist().equals(Boolean.TRUE)) {
                        list1.add(model);
                    }

                }
                String pih_ID = "";
                for (int i = 0; i < list1.size(); i++) {
                    DisputeRequestFormDetailModel model2 = list1.get(i);
                    pih_ID = pih_ID + model2.getOid_ID();

                    if (i != list1.size() - 1) {
                        pih_ID = pih_ID + ",";
                    }

                }
                {
                    Intent intent = new Intent();
                    intent.putExtra("InvCount", String.valueOf(list1.size()));
                    intent.putExtra("InvId", pih_ID);
                    try {
                        intent.putExtra("JsonObject", getApprovalItemsJson());
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    setResult(RESULT_OK, intent);
                    finish();
                }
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
                        disputeRequestFormDetailAdapter.updateList(filter(editable.toString().trim()));
                    } else {
                        ivClear.setVisibility(View.INVISIBLE);
                        disputeRequestFormDetailAdapter.updateList(itemList);
                    }
                }

            });
            ivClear.setOnClickListener(view -> {
                etSearch.setText("");
                tvSelectedInvoiceCount.setText(String.valueOf(itemList.size()));
            });

            rlCheck.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    if (Checked.equals("N")) {
                        Checked = "Y";
                        ivCheckBox.setImageDrawable(getResources().getDrawable(R.drawable.checked));
                        for (int i = 0; i < itemList.size(); i++) {
                            itemList.get(i).setChecklist(Boolean.TRUE);
                        }
                    } else {
                        Checked = "N";
                        ivCheckBox.setImageDrawable(getResources().getDrawable(R.drawable.unchecked));
                        for (int i = 0; i < itemList.size(); i++) {
                            itemList.get(i).setChecklist(Boolean.FALSE);
                        }

                    }
                    SelectionChanged();
                    disputeRequestFormDetailAdapter.notifyDataSetChanged();

                }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    public ArrayList<DisputeRequestFormDetailModel> filter(String searchKey) {
        ArrayList<DisputeRequestFormDetailModel> list = new ArrayList<>();
        for (int i = 0; i < itemList.size(); i++) {
            DisputeRequestFormDetailModel model = itemList.get(i);
            if (model.getTvInvoiceNumber().toLowerCase().contains(searchKey)  ) {
                list.add(model);
            }
        }
        return list;
    }

    @Override
    public void SelectionChanged() {
        try {
            ArrayList<DisputeRequestFormDetailModel> list1 = new ArrayList<>();
            for (int i = 0; i < itemList.size(); i++) {
                DisputeRequestFormDetailModel model = itemList.get(i);
                if (model.getChecklist().equals(Boolean.TRUE)) {
                    list1.add(model);
                }
            }
            int main = itemList.size();
            int sub = list1.size();
            if (main == sub) {
                ivCheckBox.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.checked, null));
//            SelectedOrder =1;
            } else {
                ivCheckBox.setImageDrawable(getApplication().getResources().getDrawable(R.drawable.unchecked, null));
//            SelectedOrder =0;
            }
            tvSelectedInvoiceCount.setText(String.valueOf(list1.size()) + " " + getResources().getString(R.string.invoice_selected));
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

    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
            switch (String.valueOf(tag)) {
                case OutstandingInvoiceTag: {
                    if (response.contains(Constants.JSON_NO_DATA)) {
//                        if (progressBar.isShowing()) {
//                            progressBar.dismiss();
//                        }
                        itemList.clear();
                        tvNodata.setVisibility(View.VISIBLE);
                        disputeRequestFormDetailAdapter.notifyDataSetChanged();
                    } else {

                        tvNodata.setVisibility(View.GONE);

                        String[][] res = CustomVolleyRequest.returnResponse(response, Constants.OutstandingInvoiceJson, Constants.JSON_ARRAY_RESULT);

                        itemList.clear();

                        for (int i = 0; i < res.length; i++) {

                            DisputeRequestFormDetailModel model = new DisputeRequestFormDetailModel();
                            String Cus_ID = (res[i][0]);
                            model.setOid_ID(res[i][0]);
                            model.setCus_ID(res[i][1]);
                            model.setInv_ID(res[i][2]);
                            model.setInvoiceNumber(res[i][3]);
                            model.setInvoicedDate(res[i][4]);
                            model.setInvoiceAmount(res[i][5]);
                            model.setInvoiceBalance(res[i][6]);
                            model.setChecklist(Boolean.FALSE);

                            if (Arrays.asList(id).contains(Cus_ID)) {
                                model.setChecklist(Boolean.TRUE);
                            } else {
                                model.setChecklist(Boolean.FALSE);
                            }


                            itemList.add(model);
                        }
                        disputeRequestFormDetailAdapter.notifyDataSetChanged();
//                        tvRangeCount.setText(String.valueOf(itemList.size()));
//                        progressBar.dismiss();
                    }
                }
                break;

            }
        }catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }
}
