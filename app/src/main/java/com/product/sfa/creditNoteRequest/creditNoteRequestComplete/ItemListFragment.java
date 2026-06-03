package com.product.sfa.creditNoteRequest.creditNoteRequestComplete;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import static com.product.sfa.utils.volley.Constants.GetInvoicewiseItemsPHP;
import static com.product.sfa.utils.volley.Constants.GetInvoicewiseItemsRequestKeys;
import static com.product.sfa.utils.volley.Constants.GetInvoicewiseItemsTag;

/**
 * A simple {@link Fragment} subclass.
 * Use the {@link ItemListFragment#newInstance} factory method to
 * create an instance of this fragment.
 */
public class ItemListFragment extends DialogFragmentChild implements  CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack{

    View view;
    private RecyclerView rvSelectItem;
    EditText etSearch;
    ImageView ivSearch, ivClear,ivRemove;
    String customer_id, oty_id,isPage,invId, type;
    Context mContext;
    LanguageManager languageManager;
    ProgressBar progressBar;

    private ArrayList<ItemListDatamodel> item_list = new ArrayList<>();
    private ItemListFragmentAdapter select_item_adapter;


    // TODO: Rename parameter arguments, choose names that match
    // the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";

    // TODO: Rename and change types of parameters
    private String mParam1;
    private String mParam2;

    public ItemListFragment() {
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
    public static ItemListFragment newInstance(String param1, String param2) {
        ItemListFragment fragment = new ItemListFragment();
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
        view = inflater.inflate(R.layout.fragment_item_list, container, false);
//        oty_id = getArguments().getString("oty_id");
        invId = getArguments().getString("sel_inv_id");
        customer_id = getArguments().getString("customer_id");

        etSearch = view.findViewById(R.id.et_search_select_item_fragment);
        ivClear = view.findViewById(R.id.iv_clear_select_item_fragment);
        rvSelectItem = view.findViewById(R.id.rv_select_item_fragment);
        ivRemove = view.findViewById(R.id.iv_remove_select_item_fragment);
        progressBar = new ProgressBar(mContext);

        initCustomerRecyclerView();
        getInvoiceWiseItems();
        listeners();

        return view;

    }

    private void getInvoiceWiseItems() {

            CheckNetworkStatus status = new CheckNetworkStatus(mContext);
            if (status.isConnected() != null) {

                new CustomVolleyRequest.Builder()
                        .with(mContext)
                        .setUrl(MyApplication.URLNEW + GetInvoicewiseItemsPHP)
                        .setTag(GetInvoicewiseItemsTag)
                        .setListener(this)
                        .setKeys(GetInvoicewiseItemsRequestKeys)
                        .setValues(new String[]{customer_id})
                        .setSupplementary(null)
                        .setLogfile(true)
                        .start();

            } else {
                Toast.makeText(mContext, getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
            }

    }

    private void initCustomerRecyclerView() {
        setCustomerLayoutManager();
        select_item_adapter = new ItemListFragmentAdapter(mContext, item_list,this,isPage);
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
    public ArrayList<ItemListDatamodel> filter(String searchKey) {
        ArrayList<ItemListDatamodel> list = new ArrayList<>();
        for (int i = 0; i < item_list.size(); i++) {
            ItemListDatamodel model = item_list.get(i);
            if (model.getPrdName().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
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
            case GetInvoicewiseItemsTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    showAlertDialog(getResources().getString(R.string.alert),getResources().getString(R.string.items_not_available), "", getResources().getString(R.string.ok), getResources().getString(R.string.Discard), GetInvoicewiseItemsTag);
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    dismiss();


                } else {
                    item_list.clear();
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.GetInvoicewiseItemsJson,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {
                        ItemListDatamodel model = new ItemListDatamodel();
                        model.setPrdId(res[i][0]);
                        model.setPrdCode(res[i][1]);
                        model.setWeighingitem(res[i][4]);
                        if(languageManager.getLang().equals("en"))
                            model.setPrdName(res[i][2]);
                        else
                            model.setPrdName(res[i][3]);
                        item_list.add(model);
                    }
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
        if (tag ==GetInvoicewiseItemsTag ) {
            progressBar.dismiss();
            showAlertDialog("",getResources().getString(R.string.alert), errorMessage, getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), GetInvoicewiseItemsTag);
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