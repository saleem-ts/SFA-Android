package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;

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

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.BatchArrayListInvoice;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.returndetail.DelNoteAdapter;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerDataModel;

import com.product.sfa.utils.sqlite.adapter.ReturnBatchDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempRestrictedReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RestrictedReturnBatchDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReturnItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.model.ReturnItemsDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import javax.annotation.Nullable;

public class DelNoteFragment extends DialogFragmentChild implements CustomAlertDialogOld.OnAlertButtonClickListeners{

    View view;
    private ArrayList<ReturnItemsDataModel> item_list = new ArrayList<>();
    private DelNoteAdapter del_note_adapter;
    private RecyclerView rvSelectItem;
    EditText etSearch;
    ImageView ivSearch, ivClear,ivRemove;
    String customer_id,itemId,isPage,spec,batchCode,weighingItem;
    Context mContext;
    LanguageManager languageManager;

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

    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        ReturnItemsTableAdapter.init(mContext);
        CustomerItemsTableAdapter.init(mContext);
        RouteItemsTableAdapter.init(mContext);
        ReturnBatchDataTableAdapter.init(mContext);
        TempRestrictedReturnBatchTableAdapter.init(mContext);
        ItemsUOMTableAdapter.init(mContext);
        RestrictedReturnBatchDataTableAdapter.init(mContext);

        try {
            view = inflater.inflate(R.layout.fragment_del_note, container, false);
            itemId = getArguments().getString("itemId");
            customer_id = getArguments().getString("customer_id");
            isPage = getArguments().getString("isPage");
            spec = getArguments().getString("spec");
            batchCode = getArguments().getString("batchCode");
            weighingItem = getArguments().getString("weighingItem");
            etSearch = view.findViewById(R.id.et_search_select_item_fragment);
            ivClear = view.findViewById(R.id.iv_clear_select_item_fragment);
            rvSelectItem = view.findViewById(R.id.rv_select_item_fragment);
            ivRemove = view.findViewById(R.id.iv_remove_select_item_fragment);
            listeners();
            initCustomerRecyclerView();
            getcustomerdata();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }
        return view;
    }

//    private void getcustomerdata() {
//        item_list.clear();
//        String id = "0";
//        ArrayList<SpinnerDataModel> list = ReturnItemsTableAdapter.getDeliveryNumber(customer_id,itemId);
//        for(int i = 0; i < list.size(); i++){
//            ReturnItemsDataModel model = new ReturnItemsDataModel();
//            model.setDld_itm_ID(list.get(i).getId());
//            model.setItm_Name(list.get(i).getName());
//             model.setInv_date(list.get(i).getInv_date());
//         //   model.setArabicName(list.get(i).getArabic_name());
//            item_list.add(model);
//
//        }
//        del_note_adapter.notifyDataSetChanged();
//
//    }
    private void getcustomerdata() {
        try {
            item_list.clear();
            String id = "0";
            if (spec.equals("Y")) {
                ArrayList<BatchArrayListInvoice> list = RestrictedReturnBatchDataTableAdapter.getAllBatchDataDelNumber(itemId, spec, customer_id, batchCode);
                for (int i = 0; i < list.size(); i++) {
                    ReturnItemsDataModel model = new ReturnItemsDataModel();
                    model.setDld_itm_ID(list.get(i).getSlbSalId());
                    model.setItm_Name(list.get(i).getInvoiceNumber());
                    model.setInv_date(list.get(i).getInvDate());
                    model.setBatch_Date(list.get(i).getBatch_Date());
//                model.setReqBatchQty(list.get(i).getDelQty());
                    if (weighingItem.equals("N")) {
                        int tempReqQty = Integer.parseInt(TempRestrictedReturnBatchTableAdapter.getReqQty(list.get(i).getInvoiceNumber(), itemId, list.get(i).getSalId(), list.get(i).getBatch_Code()));
                        int tempBatchQty = Integer.parseInt(TempRestrictedReturnBatchTableAdapter.getRetQty(list.get(i).getInvoiceNumber(), itemId, list.get(i).getSalId(), list.get(i).getBatch_Code()));
                        int reqQty = Integer.parseInt(ReturnBatchDataTableAdapter.getRetReqQty(list.get(i).getInvoiceNumber(), itemId, list.get(i).getSalId(), list.get(i).getBatch_Code(), "N"));
                        int batchQty = Integer.parseInt(ReturnBatchDataTableAdapter.getRetBatchQty(list.get(i).getInvoiceNumber(), itemId, list.get(i).getSalId(), list.get(i).getBatch_Code(), "N"));
                        if (tempReqQty > 0) {
                            int diffReqQty = tempReqQty - tempBatchQty;
                            model.setReqBatchQty(String.valueOf(diffReqQty));
                        } else if (reqQty > 0) {
                            int diffReqQty = reqQty - batchQty;
                            model.setReqBatchQty(String.valueOf(diffReqQty));
                        } else {
                            model.setReqBatchQty(list.get(i).getDelQty());
                        }
                    } else {
                        double tempReqQty = Double.parseDouble(TempRestrictedReturnBatchTableAdapter.getReqQty(list.get(i).getInvoiceNumber(), itemId, list.get(i).getSalId(), list.get(i).getBatch_Code()));
                        double tempBatchQty = Double.parseDouble(TempRestrictedReturnBatchTableAdapter.getRetQty(list.get(i).getInvoiceNumber(), itemId, list.get(i).getSalId(), list.get(i).getBatch_Code()));
                        double reqQty = Double.parseDouble(ReturnBatchDataTableAdapter.getRetReqQty(list.get(i).getInvoiceNumber(), itemId, list.get(i).getSalId(), list.get(i).getBatch_Code(), "N"));
                        double batchQty = Double.parseDouble(ReturnBatchDataTableAdapter.getRetBatchQty(list.get(i).getInvoiceNumber(), itemId, list.get(i).getSalId(), list.get(i).getBatch_Code(), "N"));
                        if (tempReqQty > 0) {
                            double diffReqQty = tempReqQty - tempBatchQty;
                            model.setReqBatchQty(String.valueOf(diffReqQty));
                        } else if (reqQty > 0) {
                            double diffReqQty = reqQty - batchQty;
                            model.setReqBatchQty(String.valueOf(diffReqQty));
                        } else {
                            model.setReqBatchQty(list.get(i).getDelQty());
                        }
                    }
                    model.setBatchUomId(list.get(i).getBatch_Uom());
                    model.setSal_ID(list.get(i).getSalId());
                    model.setSlbSalId(list.get(i).getSlbSalId());
                    model.setBatch_Uom(ItemsUOMTableAdapter.getSingleUomName(list.get(i).getBatch_Uom()));
                    //   model.setArabicName(list.get(i).getArabic_name());
                    item_list.add(model);

                }
                del_note_adapter.notifyDataSetChanged();
            } else {
                ArrayList<SpinnerDataModel> list = ReturnItemsTableAdapter.getDeliveryNumber(customer_id, itemId);
                for (int i = 0; i < list.size(); i++) {
                    ReturnItemsDataModel model = new ReturnItemsDataModel();
                    model.setDld_itm_ID(list.get(i).getId());
                    model.setItm_Name(list.get(i).getName());
                    model.setInv_date(list.get(i).getInv_date());
                    //   model.setArabicName(list.get(i).getArabic_name());
                    item_list.add(model);

                }
                del_note_adapter.notifyDataSetChanged();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }

}

    private void initCustomerRecyclerView() {
        try {
            setCustomerLayoutManager();
            del_note_adapter = new DelNoteAdapter(mContext, item_list, this, isPage, spec, batchCode, weighingItem);
            rvSelectItem.setAdapter(del_note_adapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }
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
        try {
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
            ivRemove.setOnClickListener(v -> {
                dismiss();
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }

    }


    public ArrayList<ReturnItemsDataModel> filter(String searchKey) {
        ArrayList<ReturnItemsDataModel> list = new ArrayList<>();
        for (int i = 0; i < item_list.size(); i++) {
            ReturnItemsDataModel model = item_list.get(i);
            if (model.getItm_Name().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialogOld.Builder()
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

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}