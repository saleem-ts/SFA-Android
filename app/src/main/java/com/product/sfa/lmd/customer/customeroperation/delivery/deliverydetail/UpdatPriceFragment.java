package com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.DialogFragment;

import android.os.Handler;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;


import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartReasonFragment.ReasonModel;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;

public class UpdatPriceFragment extends DialogFragment implements CustomAlertDialog.OnAlertButtonClickListeners {

    Button btCancel,btConfirm,btnClear;
    View view;
    Context mContext;
    RelativeLayout rlPlus,rlMinus;
    TextView tvElgQty,tvUom, tvSalesMan,tvItemDesc;
    EditText etAdjQty;
    String itemCode,itemName,Uom,price,itemId,index,updatedPrice,itemDesc,reasonId;
    TextView tvItemCode,tvItemName;
    EditText etPrice;
    Boolean runOneTimeCase = false;
    Spinner reasonSpinner;
    SpinnerAdapter reasonAdapter;
    ArrayList<SpinnerDataModel> reasonList;
    Handler handler = new Handler();
    PriceUpdateListener listener;


    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        listener = (PriceUpdateListener) context;
    }

    public void onStart() {
        super.onStart();

        Dialog dialog = getDialog();
        if (dialog != null) {
            Window window = dialog.getWindow();
            if (window != null) {
                // set "origin" to top left corner, so to speak
                window.setGravity(Gravity.CENTER | Gravity.CENTER);
                window.setBackgroundDrawableResource(android.R.color.transparent);
            }
        }
    }

    public UpdatPriceFragment() {

    }

    public static UpdatPriceFragment newInstance(String param1, String param2) {
        UpdatPriceFragment fragment = new UpdatPriceFragment();
        Bundle args = new Bundle();
        fragment.setArguments(args);
        return fragment;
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
          view = inflater.inflate(R.layout.fragment_updat_price, container, false);
          Bundle bundle = getArguments();
          if (bundle != null) {

              itemCode = bundle.getString("itemCode");
              itemName = bundle.getString("itemName");
              itemDesc = bundle.getString("itemDesc");
              Uom = bundle.getString("Uom");
              price = bundle.getString("price");
              itemId = bundle.getString("itemId");
              index = bundle.getString("index");
              updatedPrice = bundle.getString("updatedPrice");
              reasonId = bundle.getString("reasonId");
          }
          cast(view);
          setSpinnerReason();
          initView();
          listeners();
      }catch (Exception e) {
              showAlertDialog("Alert", String.valueOf(e), "OK", "","","");
          }
        return view;
    }

    private void cast(View view) {
     try {
         tvItemCode = view.findViewById(R.id.tv_itemCode);
         tvItemName = view.findViewById(R.id.tv_itemName);
         tvItemDesc = view.findViewById(R.id.tv_itemDesc);

         etAdjQty = view.findViewById(R.id.et_minus_adj_fragment);
         rlPlus = view.findViewById(R.id.rl_adj_plus_fragment);
         rlMinus = view.findViewById(R.id.rl_adj_minus);
         tvElgQty = view.findViewById(R.id.tv_currVal);
         tvUom = view.findViewById(R.id.tv_uomval);
         btCancel = view.findViewById(R.id.btn_cancel_batch);
         btConfirm = view.findViewById(R.id.btn_confirm_batch);
         reasonList = new ArrayList<>();
         reasonSpinner = view.findViewById(R.id.sp_location);
         btnClear = view.findViewById(R.id.btn_clear);
     } catch (Exception e) {
             showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
         }

    }

    private void setSpinnerReason() {
        reasonList.clear();
        ArrayList<ReasonModel> location = ReasonTableAdapter.getAllReason("PU");
        SpinnerDataModel dataModel = new SpinnerDataModel();
        dataModel.setId("0");
        dataModel.setName(getResources().getString(R.string.select_reasons));
        int pos=0;
        reasonList.add(dataModel);
        for (int i = 0; i < location.size(); i++) {
            SpinnerDataModel data = new SpinnerDataModel();
            data.setId(location.get(i).getId());
            if (reasonId.equals(location.get(i).getId()))
                pos=i+1;
            data.setName(location.get(i).getReason());
            reasonList.add(data);
        }
        reasonAdapter = new SpinnerAdapter(mContext,reasonList);
        reasonSpinner.setAdapter(reasonAdapter);
        reasonSpinner.setSelection(pos);
    }

    private void initView() {

        tvItemName.setText(itemName);
        tvItemDesc.setText(itemDesc);
        tvItemCode.setText(itemCode);
        tvElgQty.setText(price);

        tvUom.setText(Uom);
        etAdjQty.setText(String.format("%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(updatedPrice)));
        if(Double.parseDouble(updatedPrice) > 0)
            btnClear.setVisibility(View.VISIBLE);
        else
            btnClear.setVisibility(View.GONE);

    }

    private void listeners() {
        try{

        btCancel.setOnClickListener(v -> {
            dismiss();
        });
        btConfirm.setOnClickListener(view -> {
            String Price = etAdjQty.getText().toString().trim();

            if (Price.isEmpty() || Double.parseDouble(Price) <= 0) {
                showAlertDialog(getResources().getString(R.string.alert), "Please enter an amount", getResources().getString(R.string.ok), "", "", "");
                return;
            }

            BigDecimal entered = new BigDecimal(Price).setScale(3, RoundingMode.HALF_UP);
            BigDecimal current = new BigDecimal(price).setScale(3, RoundingMode.HALF_UP);

            if (!entered.equals(current)) {
                if (reasonList.get(reasonSpinner.getSelectedItemPosition()).getId().equals("0")) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_reason), getResources().getString(R.string.ok), "", "", "");
                } else {
                    listener.updatePrice(Price, itemId, reasonList.get(reasonSpinner.getSelectedItemPosition()).getId(), index);
                    dismiss();
                }
            } else {
                showAlertDialog("", "The entered price matches the current price.", getResources().getString(R.string.ok), "", "", "");
                dismiss();
            }
        });

        btnClear.setOnClickListener(view ->{
            showAlertDialog("", getResources().getString(R.string.do_you_want_to_clear_updated_price), getResources().getString(R.string.yes), getResources().getString(R.string.no), "clear","");

        });
        } catch (Exception e) {
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
        }
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(mContext)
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

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("clear")) {
            listener.clearPriceChange(itemId,index);
            dismiss();

        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}
