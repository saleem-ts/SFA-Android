package com.product.sfa.customer.customeroperation.collection.collectiondetail;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;

import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.sqlite.model.CollectionReqDetailsDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.screenTextSize;

public class CollectionItemsCheckDialogFragment extends DialogFragment {

    Context mContext;
    View view;
    Button btnCancel, btnConfirm;
    RecyclerView rvItems;
    String isPage;
    private ArrayList<CollectionReqDetailsDataModel> collection_list = new ArrayList<>();
    private ArrayList<CollectionReqDetailsDataModel> list = new ArrayList<>();
    private CollectionDetailAdapter collection_adapter;
    TextView tvTotalNumberOfItems, tvTotalQty;

    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
    }

    public static CollectionItemsCheckDialogFragment getInstanceFor(ArrayList<CollectionReqDetailsDataModel> list) {
        CollectionItemsCheckDialogFragment d2Fragment = new CollectionItemsCheckDialogFragment();
        d2Fragment.collection_list = list;
        return d2Fragment;
    }

    public void onStart() {
        super.onStart();

        Dialog dialog = getDialog();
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

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        try {
            view = inflater.inflate(R.layout.dialog_fragement_collection_items_check, container, false);
            new DismissKeyboard(getActivity(), view.findViewById(R.id.rel_confm_parent));
            Bundle bundle = getArguments();
            isPage = bundle.getString("isPage", "");
            btnCancel = view.findViewById(R.id.btn_cancel_confirm_fragment);
            btnConfirm = view.findViewById(R.id.btn_confirm_confirm_fragment);
            tvTotalNumberOfItems = view.findViewById(R.id.tv_total_items_count);
            rvItems = view.findViewById(R.id.rv_items);
            tvTotalQty = view.findViewById(R.id.tv_total_items_qty);
            initRecyclerView();
            btnConfirm.setOnClickListener(view -> {
                ConfirmDialogFragment confirmDialog = new ConfirmDialogFragment();
                Bundle bundle2 = new Bundle();
                bundle2.putString("isPage", isPage);
                confirmDialog.setArguments(bundle2);
                //   confirmDialog.show(getFragmentManager(), "StartDayFailAlert");
                confirmDialog.show(getParentFragmentManager(), "StartDayFailAlert");
                dismiss();
            });
            btnCancel.setOnClickListener(view -> dismiss());
            fontSizeAssign(screenTextSize);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }
        return view;
    }

    private void fontSizeAssign(float i) {
        //  tv_confirm.setTextSize(i + 1);
    }
    private void showAlertDialog (String title, String description, String postiveBtn, String negtiveBtn, String tag){

        new CustomAlertDialogOld.Builder()
                .with(mContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener((CustomAlertDialogOld.OnAlertButtonClickListeners) mContext)
                .isCancelable(false)
                .show();
    }


    private void getQtyItemsFromList() {
        try {
            list.clear();
            for (int i = 0; i < collection_list.size(); i++) {
                if (collection_list.get(i).getQty().length() > 0) {
                    if (Integer.parseInt(collection_list.get(i).getQty()) > 0) {
                        list.add(collection_list.get(i));
                    }
                }
            }
            tvTotalQty.setText(String.format("%s %d", getString(R.string.total_rec_qty), getTotalQty()));
            tvTotalNumberOfItems.setText(String.format("%s %d", getText(R.string.total_number_of_items), list.size()));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }
    }

    private int getTotalQty() {
        int sum = 0;
        for (int i = 0; i < list.size(); i++) {
            int qty = Integer.parseInt(list.get(i).getQty());
            sum = sum + qty;
        }
        return sum;
    }

    private void initRecyclerView() {
        try {
            getQtyItemsFromList();
            rvItems.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.VERTICAL, false));
            collection_adapter = new CollectionDetailAdapter(getContext(), list, "newCollection", "", "", "");
            rvItems.setAdapter(collection_adapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }
    }
}