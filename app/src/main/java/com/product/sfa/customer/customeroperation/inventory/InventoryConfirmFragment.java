package com.product.sfa.customer.customeroperation.inventory;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;

import androidx.fragment.app.DialogFragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.merchandisingothers.customerinventory.InventoryProductListListener;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.InventoryHeaderTableAdapter;
import com.google.android.gms.location.FusedLocationProviderClient;

import org.checkerframework.checker.nullness.qual.NonNull;

import javax.annotation.Nullable;

import static com.product.sfa.utils.MyApplication.screenTextSize;

public class InventoryConfirmFragment extends DialogFragment implements CustomAlertDialog.OnAlertButtonClickListeners
{
    //     GoogleApiClient.ConnectionCallbacks,
    //    GoogleApiClient.OnConnectionFailedListener
    Button btnCancel, btnConfirm;
    View view;
    TextView tv_confirm;
    EditText etComments;
   long pkey = 0;
   String headerKey = "0";
      Context mContext;
    InventoryProductListListener listener;
    String isPage,remarks,cusID,transactionId;
    private FusedLocationProviderClient client;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
          this.mContext = context;
        listener = (InventoryProductListListener) context;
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
    public void onDestroy() {
        listener = null;
        //     mContext = null;
        client = null;
        super.onDestroy();

    }

    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        try {
            InventoryHeaderTableAdapter.init(mContext);
            view = inflater.inflate(R.layout.fragment_inventory_confirm, container, false);
            new DismissKeyboard(getActivity(), view.findViewById(R.id.rel_confm_parent));
            Bundle bundle = getArguments();
            cusID = bundle.getString("cusID", "");
            transactionId = bundle.getString("transID", "");

            btnCancel = view.findViewById(R.id.btn_cancel_confirm_fragment);
            btnConfirm = view.findViewById(R.id.btn_confirm_confirm_fragment);
            tv_confirm = view.findViewById(R.id.tv_confirm);
            etComments = view.findViewById(R.id.et_comments);
            btnConfirm.setOnClickListener(view -> {
//            ArrayList<InventoryHeaderDataModel> invoiceData = InventoryHeaderTableAdapter.getSingleId(transactionId);
//            for (int i = 0; i < invoiceData.size(); i++) {
//               pkey = invoiceData.get(i).getId();
//            }
                headerKey = InventoryHeaderTableAdapter.getSingleId(transactionId);
                InventoryHeaderTableAdapter.updateInventoryRemarks(Long.parseLong(headerKey), etComments.getText().toString());
                listener.confirm();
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
        tv_confirm.setTextSize(i + 1);
        etComments.setTextSize(i + 2);
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(mContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners)this)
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
