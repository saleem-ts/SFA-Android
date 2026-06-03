package com.product.sfa.lmd.customer.customeroperation.delivery.summary;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.DeliveryMenuListener;
import com.product.sfa.lmd.customer.customeroperation.delivery.DeliveredOrdersAdapter;
import com.product.sfa.lmd.customer.customeroperation.delivery.DeliveryHeaderArrayList;
import com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail.NewDeliveryHeaderTableAdapter;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.LanguageManager;

import java.util.ArrayList;

public class DeliveredFragment extends Fragment implements DeliveryMenuListener, CustomAlertDialog.OnAlertButtonClickListeners {
    private RecyclerView rvDelievered;;
    View view;
    public ProgressBar progressBar;
    String customerid,transactionId;
    Context mContext;
    private ArrayList<DeliveryHeaderArrayList> item_list_delivered = new ArrayList<>();
    private ArrayList<DeliveryHeaderArrayList> deliveredList = new ArrayList<>();
    private DeliveredOrdersAdapter deliveredOrdersAdapter;
    TextView tvNoDataDelivered,tvPreInvoicedOrderCount,tvDispatchedOrderCount,tvDeliveredOrderCount;
    EditText etSearch;
    ImageView ivClear;
    private LogFile logFile;
    LanguageManager languageManager;





    @Override
    public View onCreateView(LayoutInflater inflater,ViewGroup container,Bundle savedInstanceState) {

        customerid = getArguments().getString("customer_id");
        transactionId = getArguments().getString("transactionId");
        NewDeliveryHeaderTableAdapter.init(mContext);
        view = inflater.inflate(R.layout.fragment_dispatched_new, container, false);
        cast();
        initCustomerRecyclerView();

        listeners();

        return view;
    }

    private void cast() {
        tvPreInvoicedOrderCount=view.findViewById(R.id.tv_preinvoiced_order_count);
        tvDispatchedOrderCount=view.findViewById(R.id.tv_dispatched_orders_count);
        tvDeliveredOrderCount=view.findViewById(R.id.tv_delivered_orders_count);
        etSearch = view.findViewById(R.id.et_search);
        ivClear = view.findViewById(R.id.iv_clear);
        tvNoDataDelivered = view.findViewById(R.id.tv_nodata_delivered_orders);

        progressBar = new ProgressBar(mContext);
        logFile = new LogFile(mContext);
        languageManager=new LanguageManager(mContext);
    }

    @Override
    public void onResume() {
        super.onResume();
        getDispatchedData();
    }


    @Override
    public void onAttach(Context mContext) {

        super.onAttach(mContext);
        this.mContext = mContext;
    }


    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {

        }
    }

    private void getDispatchedData() {
        deliveredList.clear();
        item_list_delivered = NewDeliveryHeaderTableAdapter.getAllDeliveryHeaderDataNew(customerid, transactionId);

        for(int i=0;i< item_list_delivered.size();i++)
        {
            DeliveryHeaderArrayList model = new DeliveryHeaderArrayList();
            DateTimeModel model2 = new DateTimeModel();
            model2.setValue(item_list_delivered.get(i).getDate());
            //  model2.setFromFormat(DateTimeModel.DD_MMM_YYYY_3);
            model2.setFromFormat(DateTimeModel.YYYYMMDD_HH_MM_SS);
            model2.setToFormat(DateTimeModel.DD_MMM_YYYY_HH_MM);
            String date = DateTimeUtils.parseTwoDateFormats(model2);
            model.setDate(date);
            model.setOrderNo(item_list_delivered.get(i).getOrderNo());
            model.setDispatch_id(item_list_delivered.get(i).getDspId());
            model.setDelNoteInvoiceType(item_list_delivered.get(i).getDelNoteInvoiceType());
            model.setPaymentType(item_list_delivered.get(i).getPaymentType());


            if(item_list_delivered.get(i).getInvoiceStatus().equals("pre_invoice")){
                model.setOrderType("Pre-Invoiced");
                model.setInvoiceId("Inv ID : "+item_list_delivered.get(i).getInvoiceId());
            }
            else {
                model.setOrderType("Dispatched");
                model.setInvoiceId("Disp ID : "+item_list_delivered.get(i).getDlnId());
            }

            //  model.setTime(time[i]);
            model.setStatus(item_list_delivered.get(i).getStatus());
            model.setCusId(item_list_delivered.get(i).getCusId());
            deliveredList.add(model); //saving data into arraylist
        }
        if(deliveredList.size()==0){
            tvNoDataDelivered.setVisibility(View.VISIBLE);
        }

        deliveredOrdersAdapter.notifyDataSetChanged();
    }


    private void listeners() {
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
                    deliveredOrdersAdapter.updateList(filter(editable.toString().trim(),deliveredList));
                } else {
                    ivClear.setVisibility(View.INVISIBLE);
                    deliveredOrdersAdapter.updateList(deliveredList);
                }



            }


        });
        ivClear.setOnClickListener(view -> {
            etSearch.setText("");
            tvDeliveredOrderCount.setText(String.valueOf(deliveredList.size()));

        });
    }
    private void initCustomerRecyclerView() {

        rvDelievered = view.findViewById(R.id.rv_delivered_orders);
        rvDelievered.setLayoutManager(new LinearLayoutManager(mContext, LinearLayoutManager.VERTICAL, false));
        deliveredOrdersAdapter = new DeliveredOrdersAdapter(mContext, deliveredList);
        rvDelievered.setAdapter(deliveredOrdersAdapter);
    }
    public ArrayList<DeliveryHeaderArrayList> filter(String searchKey,ArrayList<DeliveryHeaderArrayList> originalList) {
        ArrayList<DeliveryHeaderArrayList> list = new ArrayList<>();
        for (int i = 0; i < originalList.size(); i++) {
            DeliveryHeaderArrayList model = originalList.get(i);
            if (model.getOrderNo().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
            tvDeliveredOrderCount.setText(String.valueOf(list.size()));
        return list;
    }

    @Override
    public void deleteDelivery(int pos, String dspId) {
//        NewDeliveryHeaderTableAdapter.updateVoidFlag(dspId, "1");
//        DeliveryHeaderTableAdapter.updateIsUpdate(dspId, "N");
//        InvoiceHeaderLMDDeliveryTableAdapter.updateVoidFlag(dspId, "Y");
//        showAlertDialog("", "Invoice voided successfully...", getString(R.string.ok), "", "invsuccess");
    }

    @Override
    public void voidMenu(int Pos, String apNo) {

    }

    @Override
    public void invoicegenerateTD(int pos, String delNo) {

    }

    @Override
    public void alertmsg() {

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("invsuccess")) {

        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(mContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }

}