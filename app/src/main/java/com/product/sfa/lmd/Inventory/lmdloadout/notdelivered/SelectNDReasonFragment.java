package com.product.sfa.lmd.Inventory.lmdloadout.notdelivered;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;

import androidx.fragment.app.DialogFragment;

import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.lmd.Inventory.loadin.loadinDetail.DeliveryHeaderTableAdapter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.InsLoadCareeForwaredTag;

public class SelectNDReasonFragment extends DialogFragment implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack{

    ImageView ivClose, ivItem;
    View view;
    TextView tvItemCode, tvItemName, tvItemUom, tvItemPrice;
    Context mContext;
    String  selectedreason,itemCode,pos,empId;
    private ArrayList<SpinnerDataModel> schList;
    SpinnerAdapter schAdapter;
    ArrayList<SpinnerDataModel> sectionList;
    private Spinner reasonSpinner;
    Button cancel , btnconfirm;
    // DetailsFragmentListener listener;
    ProgressBar progressBar;
    String dspID;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        //listener = (DetailsFragmentListener) context;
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

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        DeliveryHeaderTableAdapter.init(getContext());
        view = inflater.inflate(R.layout.fragment_select_n_d_reason, container, false);
        Bundle bundle = getArguments();
        if (bundle != null) {
            // image = bundle.getString("image")
            dspID = bundle.getString("dspID");
            pos = bundle.getString("pos");
            empId = bundle.getString("empId");
        }
        cast(view);
        initView();
        listeners();
        return view;
    }

    private void initView() {
//            if(!image.equals("")) {
//                Picasso.get().load(image).into(ivItem);
//            }
//        Picasso.get()
//                .load(image)
//                .placeholder(R.drawable.loading_img) // Your dummy image...
//                .into(ivItem, new com.squareup.picasso.Callback() {
//                    @Override
//                    public void onSuccess() {
//                        // Image is loaded successfully...
//                    }
//
//                    @Override
//                    public void onError(Exception e) {
//                        //   ivItem.setImageResource(R.drawable.calendar2);
//                    }
//
//                });


// Get the current date
        Calendar calendar = Calendar.getInstance();

// Add one day to the current date
        calendar.add(Calendar.DAY_OF_YEAR, 1);
        Date tomorrow = calendar.getTime();

// Add two days to the current date
        calendar.add(Calendar.DAY_OF_YEAR, 1);
        Date dayAfterTomorrow = calendar.getTime();

// Format the dates as strings
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        String tomorrowString = dateFormat.format(tomorrow);
        String dayAfterTomorrowString = dateFormat.format(dayAfterTomorrow);

// Create an array with the date values
        String[] dateValues = {tomorrowString, dayAfterTomorrowString};

        for (int i = 0; i < dateValues.length; i++) {
            SpinnerDataModel model = new SpinnerDataModel();
            model.setName(dateValues[i]);
            model.setId(String.valueOf(i));
            sectionList.add(model);
        }
        schAdapter = new SpinnerAdapter(mContext, sectionList);
        reasonSpinner.setAdapter(schAdapter);

    }
    private String getSelectedEmpId() {
        Integer pos = reasonSpinner.getSelectedItemPosition();
        return sectionList.get(pos).getName();
    }
    private void cast(View view) {
        reasonSpinner = view.findViewById(R.id.sp_schedule);
        progressBar = new ProgressBar(mContext);
        //  ivClose = view.findViewById(R.id.iv_close);
        cancel = view.findViewById(R.id.btn_cancel);
        btnconfirm = view.findViewById(R.id.btn_confirm);
        sectionList = new ArrayList<SpinnerDataModel>();
        // tvItemPrice= view.findViewById(R.id.tv_item_price);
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

    private void listeners() {
//        ivClose.setOnClickListener(v -> {
//            dismiss();
//        });

        btnconfirm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                InsertDetailData();



//                showAlertDialog("", "Do you want to carry forward", getString(R.string.yes), getString(R.string.no), "Confirm", null);
            }
        });
        cancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                //    listener.confirm(schList.get(reasonSpinner.getSelectedItemPosition()).getId(),Integer.parseInt(pos));
                dismiss();
            }
        });
    }
    private void InsertDetailData() {
        CheckNetworkStatus status = new CheckNetworkStatus(mContext);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(mContext)
                    .setUrl(URLNEW + Constants.InsLoadCareeForwaredPHP)
                    .setTag(InsLoadCareeForwaredTag)
                    .setListener(this)
                    .setKeys(Constants.InsLoadCareeForwaredRequestKeys)
                    .setValues(new String[]{getSelectedEmpId(), dspID, LoginSharedPref.getUsrId(),empId})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();
        }
        else {
            Toast.makeText(mContext, getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();
        }

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("Confirm")) {
            CheckNetworkStatus status = new CheckNetworkStatus(mContext);
            if (status.isConnected() != null) {
                progressBar.setCancelable(false);
                progressBar.show();

            } else {

                InsertDetailData();
            }
        } else {

            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "Constants.InsLoNotDeliveredTag", null);

        }
    }




    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if(String.valueOf(tag).equals(InsLoadCareeForwaredTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }

                showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                        getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.InsLoadCareeForwaredPHP, null);
            } else {
                if (progressBar.isShowing()) {
                    progressBar.dismiss();
                }
                String res[][] = CustomVolleyRequest.returnResponse(response, Constants.InsLoLoadCareeForwaredJson, Constants.JSON_ARRAY_RESULT);
                if (res.length > 0) {
                    if (res[0][1].contains("Success")) {
                        DeliveryHeaderTableAdapter.updateIsLoadOutStatus(dspID,"Y");
                        DeliveryHeaderTableAdapter.updateDeliveryStatus(dspID, "LoCF");
                        Toast.makeText(mContext,getResources().getString(R.string.carryfwd_success), Toast.LENGTH_SHORT).show();
                        getActivity().finish();
                    } else {


                        showAlertDialog(res[0][1], res[0][2], getResources().getString(R.string.ok), "", "", null);
                    }
                }
            }
        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }
}