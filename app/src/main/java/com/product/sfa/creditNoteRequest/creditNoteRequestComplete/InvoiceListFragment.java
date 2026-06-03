package com.product.sfa.creditNoteRequest.creditNoteRequestComplete;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.product.sfa.utils.multilanguage.LanguageManager;

import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.util.ArrayList;

import static com.product.sfa.utils.volley.Constants.GetCustomerInvoicePHP;
import static com.product.sfa.utils.volley.Constants.GetCustomerInvoiceRequestKeys;
import static com.product.sfa.utils.volley.Constants.GetCustomerInvoiceTag;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link InvoiceListFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class InvoiceListFragment extends DialogFragmentChild implements  CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack{

    View view;
    private RecyclerView rvSelectItem;
    EditText etSearch;
    ImageView ivSearch, ivClear,ivRemove;
    String customer_id,product_id, oty_id,isPage, type;
    Context mContext;
    LanguageManager languageManager;
    ProgressBar progressBar;

    private ArrayList<InvoiceListDatamodel> item_list = new ArrayList<>();
    private InvoiceListFragmentAdapter select_item_adapter;


    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public InvoiceListFragment() {
        // Required empty public constructor
    }

    /**
     * Use this factory method to create a new instance of
     * this fragment using the provided parameters.
     *
     * @param param1 Parameter 1.
     * @param param2 Parameter 2.
     * @return A new instance of fragment InvoiceListFragment.
     */
    // TODO: Rename and change types and number of parameters
    public static InvoiceListFragment newInstance(String param1, String param2) {
        InvoiceListFragment fragment = new InvoiceListFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }
    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        languageManager = new LanguageManager(mContext);
    }
    public void onStart() {
        super.onStart();

        Dialog dialog = getDialog();
        dialog.setCancelable(true);
        dialog.setCanceledOnTouchOutside(true);
        if (dialog != null) {
            Window window = dialog.getWindow();
            if (window != null) {
                window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            }
        }
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_invoice_list, container, false);
//        oty_id = getArguments().getString("oty_id");
        customer_id = getArguments().getString("customer_id");
        product_id = getArguments().getString("product_id");

        etSearch = view.findViewById(R.id.et_search_select_item_fragment);
        ivClear = view.findViewById(R.id.iv_clear_select_item_fragment);
        rvSelectItem = view.findViewById(R.id.rv_select_item_fragment);
        ivRemove = view.findViewById(R.id.iv_remove_select_item_fragment);
        progressBar = new ProgressBar(mContext);

        initCustomerRecyclerView();
        getInvoiceNoData();
        listeners();

        return view;

    }

    private void initCustomerRecyclerView() {
        setCustomerLayoutManager();
        select_item_adapter = new InvoiceListFragmentAdapter(mContext, item_list,this,isPage);
        rvSelectItem.setAdapter(select_item_adapter);
    }


    private void setCustomerLayoutManager() {
        rvSelectItem.setLayoutManager(
                new LinearLayoutManager(
                        getContext(),
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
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
                    select_item_adapter.updateList(filter(editable.toString().toLowerCase()));
                } else {
                    ivClear.setVisibility(View.INVISIBLE);
                    select_item_adapter.updateList(item_list);
                }
            }

        });
        ivClear.setOnClickListener(view -> {
            etSearch.setText("");
        });
        ivRemove.setOnClickListener(v -> {
            Intent intent = new Intent("ItemDismiss");
            mContext.sendBroadcast(intent);
            dismiss();
        });
    }
    public ArrayList<InvoiceListDatamodel> filter(String searchKey) {
        ArrayList<InvoiceListDatamodel> list = new ArrayList<>();
        for (int i = 0; i < item_list.size(); i++) {
            InvoiceListDatamodel model = item_list.get(i);
            if (model.getInvNo().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }
    private void getInvoiceNoData() {
        CheckNetworkStatus status = new CheckNetworkStatus(mContext);
        if (status.isConnected() != null) {

            new CustomVolleyRequest.Builder()
                    .with(mContext)
                    .setUrl(MyApplication.URLNEW + GetCustomerInvoicePHP)
                    .setTag(GetCustomerInvoiceTag)
                    .setListener(this)
                    .setKeys(GetCustomerInvoiceRequestKeys)
                    .setValues(new String[]{customer_id,product_id})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
            Toast.makeText(mContext, getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }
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
            case GetCustomerInvoiceTag: {

//                spInvoiceList.clear();
//                SpinnerDataModel dataModel = new SpinnerDataModel();
//                dataModel.setId("0");
//                dataModel.setName("Select Invoice");
//                spInvoiceList.add(dataModel);
                if (response.contains(Constants.JSON_NO_DATA)) {
//                    spInvoiceList.clear();
//                    SpinnerDataModelUOM dataModel = new SpinnerDataModelUOM();
//                    dataModel.setId("0");
//                    dataModel.setName("Select Invoice");
//                    spInvoiceList.add(dataModel);
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                } else {

                    //tvNodata.setVisibility(View.GONE);
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetCustomerInvoiceJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {
                        InvoiceListDatamodel model = new InvoiceListDatamodel();
                        model.setInvId(res[i][0]);
                        model.setInvNo(res[i][1]);
                        item_list.add(model);
                    }

//                    spAdapter = new SpinnerAdapter(CreditNoteNewRequestActivity.this, spInvoiceList);
                    select_item_adapter.notifyDataSetChanged();
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                }
            }
            break;
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (tag ==GetCustomerInvoiceTag ) {
            progressBar.dismiss();
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetCustomerInvoiceTag);
        }
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(mContext)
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