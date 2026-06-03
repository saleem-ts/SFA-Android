package com.product.sfa.lmd.customer.customeroperation.delivery.deliverydetail;

import android.Manifest;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.core.app.ActivityCompat;
import androidx.fragment.app.DialogFragment;

import com.product.sfa.R;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;


public class ViewSalesPersonFragment extends DialogFragment implements CustomAlertDialog.OnAlertButtonClickListeners,CustomVolleyRequest.OnCustomVolleyRequestCallBack{

    View view;
    TextView tvName,tvPhone,tvPhoneVal,tvOrderReleaseBy;
    Context mContext;
    String dlnId="";
    Button btnConfirm;
    RelativeLayout rlPhone;
    public ProgressBar progressBar;



    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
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
    // TODO: Rename and change types and number of parameters

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        try{
            // Inflate the layout for this fragment
            view = inflater.inflate(R.layout.fragment_view_sales_person, container, false);
            // return inflater.inflate(R.layout.fragment_load_out_select_reason, container, false);
            Bundle bundle = getArguments();
            if (bundle != null) {
                // image = bundle.getString("image")
                dlnId = bundle.getString("dln_id");
            }
            cast(view);
            getSalesPersonData();
            listeners();
        }
        catch (Exception e) {
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
        }
        return view;

    }

    private void getSalesPersonData() {
//        try {
//            CheckNetworkStatus status = new CheckNetworkStatus(mContext);
//            if (status.isConnected() != null) {
//                if (!progressBar.isShowing()) {
//                    progressBar.setCancelable(false);
//                    progressBar.show();
//                }
//                new CustomVolleyRequest.Builder()
//                        .with(mContext)
//                        .setUrl(UAT_URL + Constants.DeliverySalesPersonPHP)
//                        .setTag(Constants.DeliverySalesPersonTag)
//                        .setKeys(Constants.DeliverySalesPersonKeys)
//                        .setValues(new String[]{dlnId})
//                        .setListener(this)
//                        .setLogfile(true)
//                        .start();
//            } else {
//
//                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
//                        getResources().getString(R.string.ok), "", Constants.UserListTag);
//                dismiss();
//            }
//        }
//        catch (Exception e){
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
//        }
    }

    private void cast(View view) {
        tvName = view.findViewById(R.id.tv_name_val_sales_person);
        tvPhone = view.findViewById(R.id.tv_phone_val_sales_person);
        btnConfirm = view.findViewById(R.id.btn_confirm_sales_person);
        rlPhone = view.findViewById(R.id.rl_phone_sales_person);
        tvOrderReleaseBy = view.findViewById(R.id.tv_order_release_by_value);
        progressBar = new ProgressBar(mContext);
    }

    private void initView() {
    }

    private void listeners() {
        btnConfirm.setOnClickListener(v -> {
            dismiss();
        });
        rlPhone.setOnClickListener(v -> {
            callPhoneNumber();
        });
    }
    public void callPhoneNumber() {
        try {
            if (Build.VERSION.SDK_INT > 22) {
                if (ActivityCompat.checkSelfPermission(mContext, Manifest.permission.CALL_PHONE) != PackageManager.PERMISSION_GRANTED) {
                    ActivityCompat.requestPermissions(getActivity(), new String[]{
                            Manifest.permission.CALL_PHONE}, 101);
                    return;
                }
                if (tvPhone.getText().toString().trim().length() > 0) {
                    Intent callIntent = new Intent(Intent.ACTION_CALL);
                    callIntent.setData(Uri.parse("tel:" + tvPhone.getText().toString()));
                    startActivity(callIntent);
                }
            } else {
                if (tvPhone.getText().toString().trim().length() > 0) {
                    Intent callIntent = new Intent(Intent.ACTION_CALL);
                    callIntent.setData(Uri.parse("tel:" + tvPhone.getText().toString()));
                    startActivity(callIntent);
                }
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {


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

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        try {
//            if (tag == Constants.DeliverySalesPersonTag) {
//                if (response.contains(Constants.JSON_NO_DATA)) {
//                    //showAlertDialog("Alert", "Incorrect username or password", "OK", "", "login");
//                    progressBar.dismiss();
//                } else {
//
//                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.DeliverySalesPersonJson,
//                            Constants.JSON_ARRAY_RESULT);
//                    if (res.length > 0) {
//                        if (!res[0][1].equals("")) {
//                            tvName.setText(":  " + res[0][1]);
//                        }
//                        if (!res[0][2].equals("")) {
//                            tvPhone.setText(":  " + res[0][2]);
//                        }
//                        if (!res[0][3].equals("")) {
//                            tvOrderReleaseBy.setText(":  " +res[0][3]);
//                        }
//
//                    }
//                    progressBar.dismiss();
//
//                }
//            }
        }
        catch (Exception e) {
            showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }
}

