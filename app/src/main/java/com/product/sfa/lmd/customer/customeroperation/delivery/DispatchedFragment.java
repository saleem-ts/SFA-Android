package com.product.sfa.lmd.customer.customeroperation.delivery;

import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.lmd.Inventory.loadin.loadinDetail.DeliveryDetailTableAdapter;
import com.product.sfa.lmd.Inventory.loadin.loadinDetail.DeliveryHeaderTableAdapter;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.DeliveryHeaderDataModel;

import java.util.ArrayList;

public class DispatchedFragment extends Fragment {
    private RecyclerView rvItems;
    View view;
    ImageView ivUnChecked;
    TextView tvNoDataPreInvoiced,tvNoDataDispatched;
    private Spinner locationSpinner;
    SpinnerAdapter locationAdapter;
    public ProgressBar progressBar;
    private ArrayList<SpinnerDataModel> locationList;
  //  private ArrayList<DispatchedHeaderDataModel> item_list = new ArrayList<>();
    CustomerDataModel cusData;
    //private DispatchedHeaderAdapter dispatchedHeaderAdapter;
    String customerid,transactionId;
    Context mContext;
    String[] delNumber = {"M123134","M46577"};
    String[] date={"22 feb 2021","23 feb 2021"};
    String[] lpoNumber={"12445","9752978"};
    String[] checked = {"N","N"};
    String Checked  = "N";
    RadioButton rBtnDept1,rBtnDept2,rBtnAll;
    String dept1 = "";
    String dept2 = "";
    private PreInvoicedOrdersAdapter preInvoicedOrdersAdapter;
    private DispatchedOrdersAdapter dispatchedOrdersAdapter;
    private ArrayList<DeliveryHeaderArrayList> preinvoicedList = new ArrayList<>();
    private ArrayList<DeliveryHeaderArrayList> dispatchedList = new ArrayList<>();
    private ArrayList<DeliveryHeaderDataModel> item_list = new ArrayList<>();
    private ArrayList<DeliveryHeaderDataModel> item_list_preOrder = new ArrayList<>();
    TextView tvActivityTitle,tvPreInvoicedOrderCount,tvDispatchedOrderCount,tvDeliveredOrderCount;
    EditText etSearch;
    ImageView ivClear;
    private LogFile logFile;
    LanguageManager languageManager;
    RecyclerView rvPreInvoiced, rvDispatched;





    @Override
    public View onCreateView(LayoutInflater inflater,ViewGroup container,Bundle savedInstanceState) {
        try {
            customerid = getArguments().getString("customer_id");
            transactionId = getArguments().getString("transactionId");
            CustomerTableAdapter.init(mContext);
            DeliveryHeaderTableAdapter.init(mContext);
            DeliveryDetailTableAdapter.init(mContext);
            view = inflater.inflate(R.layout.fragment_dispatched, container, false);

            cast();
            initCustomerRecyclerView();

            listeners();
        }
        catch(Exception ex) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(ex), getResources().getString(R.string.ok), "", "");
        }

        return view;
    }

    private void cast() {
        try {
            tvPreInvoicedOrderCount = view.findViewById(R.id.tv_preinvoiced_order_count);
            tvDispatchedOrderCount = view.findViewById(R.id.tv_dispatched_orders_count);
            tvDeliveredOrderCount = view.findViewById(R.id.tv_delivered_orders_count);
            etSearch = view.findViewById(R.id.tv_search);
            ivClear = view.findViewById(R.id.iv_clear);
            tvNoDataPreInvoiced = view.findViewById(R.id.tv_nodata_preinvoiced_orders);
            tvNoDataDispatched = view.findViewById(R.id.tv_no_data_dispatched_orders);

            progressBar = new ProgressBar(mContext);
            logFile = new LogFile(mContext);
            languageManager = new LanguageManager(mContext);
        }
        catch(Exception ex) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(ex), getResources().getString(R.string.ok), "", "");
        }
    }

    @Override
    public void onResume() {
        super.onResume();
        try {
            getPreInvoicedData();
            getDispatchedData();
        }
        catch(Exception ex) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(ex), getResources().getString(R.string.ok), "", "");
        }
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

    private void getPreInvoicedData() {
        try {
            preinvoicedList.clear();
            item_list_preOrder = DeliveryHeaderTableAdapter.getAllDispatchedDataForPreOrder(customerid);
            for (int i = 0; i < item_list_preOrder.size(); i++) {
                DeliveryHeaderArrayList model = new DeliveryHeaderArrayList();
                model.setDate(item_list_preOrder.get(i).getDate());
                model.setOrderNo(item_list_preOrder.get(i).getOrder_id());
                model.setDispatch_id(item_list_preOrder.get(i).getDsp_dispatch_id());
                model.setDspId(item_list_preOrder.get(i).getDsp_id());
                model.setTime(item_list_preOrder.get(i).getTime());
                model.setInvNo(item_list_preOrder.get(i).getInvoiceNo());
                model.setDspOrdId(item_list_preOrder.get(i).getDsp_ord_id());
                model.setSalId(item_list_preOrder.get(i).getSalesId());
                model.setNd_status(item_list_preOrder.get(i).getNd_status());
                model.setDelivery_status(item_list_preOrder.get(i).getDeliveryStatus());
                model.setPaymentType(item_list_preOrder.get(i).getPaymentType());
                model.setInvoiceStatus("pre_invoice");
                preinvoicedList.add(model); //saving data into arraylist

            }
            tvPreInvoicedOrderCount.setText(String.valueOf(preinvoicedList.size()));
            if (preinvoicedList.size() == 0) {
                tvNoDataPreInvoiced.setVisibility(View.VISIBLE);
            }

            preInvoicedOrdersAdapter.notifyDataSetChanged(); //notify to the adapater
        }
        catch(Exception ex) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(ex), getResources().getString(R.string.ok), "", "");
        }
    }
    private void getDispatchedData() {
        try {
            dispatchedList.clear();
            item_list = DeliveryHeaderTableAdapter.getAllDispatchedData(customerid);
            for (int i = 0; i < item_list.size(); i++) {
                DeliveryHeaderArrayList model = new DeliveryHeaderArrayList();
                model.setDate(item_list.get(i).getDate());
                model.setOrderNo(item_list.get(i).getOrder_id());
                model.setDispatch_id(item_list.get(i).getDsp_dispatch_id());
                model.setDspId(item_list.get(i).getDsp_id());
                model.setTime(item_list.get(i).getTime());
                model.setDspOrdId(item_list.get(i).getDsp_ord_id());
                model.setSalId(item_list.get(i).getSalesId());
                model.setNd_status(item_list.get(i).getNd_status());
                model.setDelivery_status(item_list.get(i).getDeliveryStatus());
                model.setPaymentType(item_list.get(i).getPaymentType());
                model.setInvoiceStatus("post_invoice");
                dispatchedList.add(model); //saving data into arraylist
            }
            tvDispatchedOrderCount.setText(String.valueOf(dispatchedList.size()));
            if (dispatchedList.size() == 0) {
                tvNoDataDispatched.setVisibility(View.VISIBLE);
            }
            dispatchedOrdersAdapter.notifyDataSetChanged(); //notify to the adapater
        }
        catch(Exception ex) {
            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(ex), getResources().getString(R.string.ok), "", "");
        }
    }

    private void showAlertDialog (String title, String description, String postiveBtn, String negtiveBtn, String tag){

        new CustomAlertDialog.Builder()
                .with(mContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners) mContext)
                .isCancelable(false)
                .show();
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
                    preInvoicedOrdersAdapter.updateList(filter(editable.toString().trim(),preinvoicedList));
                    dispatchedOrdersAdapter.updateList(filter(editable.toString().trim(),dispatchedList));
                } else {
                    ivClear.setVisibility(View.INVISIBLE);
                    preInvoicedOrdersAdapter.updateList(preinvoicedList);
                    dispatchedOrdersAdapter.updateList(dispatchedList);
                }
            }
        });
        ivClear.setOnClickListener(view -> {
            etSearch.setText("");
            tvPreInvoicedOrderCount.setText(String.valueOf(preinvoicedList.size()));
            tvDispatchedOrderCount.setText(String.valueOf(dispatchedList.size()));

        });
    }
    public ArrayList<DeliveryHeaderArrayList> filter(String searchKey,ArrayList<DeliveryHeaderArrayList> originalList) {
        ArrayList<DeliveryHeaderArrayList> list = new ArrayList<>();
        for (int i = 0; i < originalList.size(); i++) {
            DeliveryHeaderArrayList model = originalList.get(i);
            if (model.getOrderNo().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        if (originalList.equals(preinvoicedList)){
            tvPreInvoicedOrderCount.setText(String.valueOf(list.size()));
        }
        else if(originalList.equals(dispatchedList)){
            tvDispatchedOrderCount.setText(String.valueOf(list.size()));
        }
        else{
            tvDeliveredOrderCount.setText(String.valueOf(list.size()));
        }

        return list;
    }
    private void initCustomerRecyclerView() {

        rvPreInvoiced = view.findViewById(R.id.rv_preinvoiced_orders);
        rvPreInvoiced.setLayoutManager(new LinearLayoutManager(mContext, LinearLayoutManager.VERTICAL, false));
        preInvoicedOrdersAdapter = new PreInvoicedOrdersAdapter(mContext, preinvoicedList,customerid,transactionId);
        rvPreInvoiced.setAdapter(preInvoicedOrdersAdapter);

        rvDispatched = view.findViewById(R.id.rv_dispatched_orders);
        rvDispatched.setLayoutManager(new LinearLayoutManager(mContext, LinearLayoutManager.VERTICAL, false));
        dispatchedOrdersAdapter = new DispatchedOrdersAdapter(mContext, dispatchedList,customerid,transactionId);
        rvDispatched.setAdapter(dispatchedOrdersAdapter);
    }

    private void setCustomerLayoutManager() {
        rvItems.setLayoutManager(
                new LinearLayoutManager(
                        getContext(),
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }
}