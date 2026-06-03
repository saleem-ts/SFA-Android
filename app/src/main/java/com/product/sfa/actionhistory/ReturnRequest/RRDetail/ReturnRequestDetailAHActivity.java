package com.product.sfa.actionhistory.ReturnRequest.RRDetail;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;

import com.product.sfa.merchandising.schedulereturnrequest.ReasonImageFragment;
import com.product.sfa.merchandising.schedulereturnrequest.ReturnRequestImageListener;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;

import static com.product.sfa.utils.volley.Constants.GetReturnRequestDetailPHP;
import static com.product.sfa.utils.volley.Constants.GetReturnRequestDetailTag;


public class ReturnRequestDetailAHActivity extends AppCompatActivity  implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack , ReturnRequestImageListener{
    View albView;
    ImageView ivBack,ivMenu,ivSignature,ivAttachment;
    RelativeLayout rlBack,rlAttachment,rl_signature;
    LinearLayout lin_layout;
    RecyclerView rvReturnReqList;
    TextView tvActivityTitle,tvNoData,tvInvoiceNo,tvDate,tvType,tvSubTotal,tvVat,tvTotal,tvCusCode,tvCusName,tvTime,tvRemarks;
    private ReturnRequestDetailahAdapter returnRequestDetailahAdapter;
    private ArrayList<RRDetailDataModel> retRqList = new ArrayList<>();
    private String RequestID,Date,ReturnType,InvoiceNumber,CusCode,CusName,SubTotal,Vat,Total,Signature,Attachment,Remark,Time,InvoiceType,ReturnBatchSetting,InvoiceID;
    LanguageManager languageManager;
    ProgressBar progressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
            super.onCreate(savedInstanceState);
            ItemsUOMTableAdapter.init(this);
            AHReturnRequestBatchSerialTableAdapter.init(this);
            setContentView(R.layout.activity_return_request_detail_ahactivity);
            cast();
            getIntentValue();
            initValuesToViews();
            initRecyclerView();
            Listener();
            getItemData();
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void getIntentValue() {
        if (getIntent().hasExtra("RequestID")) {
            RequestID = getIntent().getStringExtra("RequestID");
            Date = getIntent().getStringExtra("Date");
            ReturnType = getIntent().getStringExtra("ReturnType");
            InvoiceNumber = getIntent().getStringExtra("RequestNumber");
            CusCode = getIntent().getStringExtra("CusCode");
            CusName = getIntent().getStringExtra("CusName");
            SubTotal = getIntent().getStringExtra("SubTotal");
            Vat = getIntent().getStringExtra("Vat");
            Total = getIntent().getStringExtra("Total");
            Signature = getIntent().getStringExtra("Signature");
            Attachment = getIntent().getStringExtra("Attachment");
            Remark = getIntent().getStringExtra("Remark");
            Time = getIntent().getStringExtra("Time");
            InvoiceType = getIntent().getStringExtra("InvoiceType");
            InvoiceID = getIntent().getStringExtra("InvoiceID");
            ReturnBatchSetting = getIntent().getStringExtra("ReturnBatchSetting");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent)
            );
        }
    }

    private void getItemData() {
        try{
            CheckNetworkStatus status = new CheckNetworkStatus(this);
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();
                new CustomVolleyRequest.Builder()
                        .with(this)
                        .setUrl(MyApplication.URLNEW + GetReturnRequestDetailPHP)
                        .setTag(GetReturnRequestDetailTag)
                        .setListener(this)
                        .setKeys(Constants.GetReturnRequestDetailKeys)
                        .setValues(new String[]{RequestID})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();

            } else {
                Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            }
        }catch(Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void Listener() {
        rlBack.setOnClickListener(view -> {
            finish();
        });

    }

    private void initRecyclerView() {
        rvReturnReqList=findViewById(R.id.rv_return_requests);
        setCustomerLayoutManager();
        returnRequestDetailahAdapter = new ReturnRequestDetailahAdapter(this, retRqList,InvoiceType,RequestID,CusCode,ReturnBatchSetting,InvoiceID);
        rvReturnReqList.setAdapter(returnRequestDetailahAdapter);
    }
    private void setCustomerLayoutManager() {
        rvReturnReqList.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    private void initValuesToViews() {
        tvActivityTitle.setText(R.string.return_request_detail);
        tvInvoiceNo.setText(InvoiceNumber);
        tvDate.setText(Date);
        if (ReturnType.equals("Good Return")) {
            tvType.setText(ReturnType);
            tvType.setTextColor(Color.GREEN);
        } else {
            tvType.setText(ReturnType);
            tvType.setTextColor(Color.RED);
        }
        tvTime.setText(Time);
        tvCusCode.setText(CusCode);
        tvCusName.setText(CusName);
        tvVat.setText(Vat);
        tvSubTotal.setText(SubTotal);
        tvTotal.setText(Total);
        if (Remark.equals(""))
            lin_layout.setVisibility(View.GONE);
        else
            tvRemarks.setText(Remark);
        if (Signature.equals(""))
            rl_signature.setVisibility(View.GONE);
        else
            Picasso.get().load(Signature).into(ivSignature);

//        Picasso.get().load(Attachment).into(ivAttachment);

    }

    private void cast()
    {
        albView = findViewById(R.id.abl_schedule_return_request_w_invoice);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        ivMenu = albView.findViewById(R.id.iv_menu);
        tvNoData=findViewById(R.id.tv_nodata_return_retuest);
        tvInvoiceNo=findViewById(R.id.tv_customer_id_fully_container);
        tvDate=findViewById(R.id.tv_customer_date_fully_container);
        tvType=findViewById(R.id.tv_Active_loadin_history_adapter);
        tvTime=findViewById(R.id.tv_customer_time_fully_container);
        tvCusCode=findViewById(R.id.tv_cus_code_fully_container);
        tvCusName=findViewById(R.id.tv_customer_name_fully_container);
        tvTotal=findViewById(R.id.tv_total);
        tvVat=findViewById(R.id.tv_mode_value_vat_amount);
        tvSubTotal=findViewById(R.id.tv_sub_total);
//        rlAttachment=findViewById(R.id.rl_view_file);
        ivAttachment=findViewById(R.id.iv_imageAttachment);
        ivSignature=findViewById(R.id.iv_imageGallery);
        tvRemarks=findViewById(R.id.tv_remarks_ar_collection_details_history);
        rl_signature=findViewById(R.id.rl_signature);
        lin_layout=findViewById(R.id.lin_layout);
        //  tvInvoiceNo=findViewById(R.id.tv_invoive_number);
        languageManager = new LanguageManager(this);
        progressBar = new ProgressBar(this);


    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        switch (String.valueOf(tag)) {
            case GetReturnRequestDetailTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                } else {
                    retRqList.clear();
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetReturnRequestDetailJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {
                        RRDetailDataModel model = new RRDetailDataModel();
                        model.setHUOM(ItemsUOMTableAdapter.getUomNameFromID(res[i][1]));
                        model.setPrd_ID(res[i][0]);
                        model.setHQty(res[i][2]);
                        model.setLUOM(ItemsUOMTableAdapter.getUomNameFromID(res[i][3]));
                        model.setLQty(res[i][4]);
                        if (languageManager.getLang().equals("en")) {
                            model.setPrd_Name(res[i][5]);
                        }else
                        {
                            model.setPrd_Name(res[i][14]);

                        }
                        model.setPrd_code(res[i][6]);
                        model.setPrd_Image(res[i][16]);
                        model.setInv_ID(res[i][18]);
                        model.setInvoiceNumber(res[i][17]);
                        model.setReason(res[i][22]);
                        model.setImage(res[i][23]);
                        model.setSpec(res[i][20]);
                        retRqList.add(model);
                    }
                    for (String[] re : res) {
                        String batchJson = "{\"BatchSerial\":" + re[21] + "}";
                        if (re[20].equals("Y") || re[20].equals("S")) {
                            ArrayList<BatchArrayList> batchArray = new ArrayList<>();
                            String[][] resNew = CustomVolleyRequest.returnResponse(batchJson, Constants.GetReturnRequestDetailBatchJson,
                                    Constants.JSON_PRD_SCHEDULE_RTN_DETAIL);
                            for (int j = 0; j < resNew.length; j++) {
                                BatchArrayList model1 = new BatchArrayList();
                                model1.setBatch_Code(resNew[j][0]);
                                model1.setBatch_Date(resNew[j][1]);
                                model1.setBatch_Uom(resNew[j][2]);
                                model1.setBatchQty(resNew[j][3]);
                                model1.setSalId(resNew[j][4]);
                                model1.setItemId(resNew[j][5]);
                                model1.setReqId(RequestID);
                                batchArray.add(model1);
                            }
                            AHReturnRequestBatchSerialTableAdapter.insertReturnAllBatchDatas(batchArray);
                        }
                    }
                    returnRequestDetailahAdapter.notifyDataSetChanged();
                    // progressBar.dismiss();
                }
            }
            break;

        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }

    @Override
    public void confirm1(byte[] byteArray, String reasonId) {

    }

    @Override
    public void confirms(byte[] byteArray, String reasonId, String Pos) {

    }

    @Override
    public void callPopup(int pos) {


        ReasonImageFragment returnRequestFragment = new ReasonImageFragment();
        Bundle bundle = new Bundle();
        bundle.putString("itemcode", retRqList.get(pos).getPrd_ID());
        bundle.putString("itemname", retRqList.get(pos).getPrd_Name());
        bundle.putString("pos", String.valueOf(pos));
        bundle.putString("Reason", retRqList.get(pos).getReason());

        bundle.putString("itemImg", retRqList.get(pos).getImage());
        returnRequestFragment.setArguments(bundle);
        returnRequestFragment.show(getSupportFragmentManager(), "ImageFragment");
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

}