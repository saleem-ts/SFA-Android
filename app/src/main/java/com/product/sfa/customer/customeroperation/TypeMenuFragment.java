package com.product.sfa.customer.customeroperation;

import android.app.Dialog;
import android.os.Bundle;



import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.volley.CustomVolleyRequest;

public class TypeMenuFragment extends DialogFragmentChild implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack  {
    TextView phyStore,delNotePrice,delNoteWithOutPrice,invoice;
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";
    String cusId, PaymentType;
    View view;
    private String mParam1;
    TextView tvSroreTypeValue,tvDeliveryTypeValue, tvPaymentType;
    private String mParam2;
    CustomerDataModel cusData;



    public void onStart() {
        super.onStart();

        Dialog dialog = getDialog();
        if (dialog != null) {
            Window window = dialog.getWindow();
            if (window != null) {
                // set "origin" to top left corner, so to speak
                window.setGravity(Gravity.TOP | Gravity.START);
                window.setBackgroundDrawableResource(android.R.color.transparent);
            }
        }
    }

    private void cast() {

        tvSroreTypeValue = view.findViewById(R.id.tv_rouedetails_downloading_menu_fragment);
//        tvDeliveryTypeValue = view.findViewById(R.id.tv_DeliveryNoteWithPrice_menu_fragment);
//        tvPaymentType = view.findViewById(R.id.tv_Gc);


    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        try {

            cusId = getArguments().getString("customer_id");
            CustomerTableAdapter.init(getContext());
            view = inflater.inflate(R.layout.fragment_type_menu, container, false);

            cast();
            cusData = CustomerTableAdapter.getInvoiceModeType(cusId);
            PaymentType = cusData.getINVOICE_MODE();

//        if(PaymentType.equals("CR")){
//            PaymentType = "GC";
//        }

            tvSroreTypeValue.setText(PaymentType);

            if (cusData.getINVOICE_MODE().equals("S")) {
                tvSroreTypeValue.setText(getResources().getString(R.string.Single));
            } else if (cusData.getINVOICE_MODE().equals("M")) {
                tvSroreTypeValue.setText(getResources().getString(R.string.Multiple));
            }
//        if(cusData.getCus_DocumentFormat().equals("ODI"))
//        {
//            tvDeliveryTypeValue.setText("One Delivery One Invoice");
//        }
//        else if(cusData.getCus_DocumentFormat().equals("MDI")){
//            tvDeliveryTypeValue.setText("Multiple Delivery One Invoice");
//        }
//        else if(cusData.getCus_DocumentFormat().equals("DWP")){
//            tvDeliveryTypeValue.setText("Delivery With Price");
//        }
//        else if(cusData.getCus_DocumentFormat().equals("DWOP")){
//            tvDeliveryTypeValue.setText("Delivery Without Price");
//        }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }

        return view;
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(getContext())
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners)this)
                .isCancelable(false)
                .show();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }
}