package com.product.sfa.customer.customeroperation.collection.collectiondetail;

import android.app.DatePickerDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.promotion.PromotionListListener;
import com.product.sfa.promotion.promotionreview.PromotionReviewListener;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.google.android.gms.location.FusedLocationProviderClient;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.Calendar;
import java.util.Locale;

import javax.annotation.Nullable;

import static com.product.sfa.utils.MyApplication.screenTextSize;

public class ConfirmDialogFragment extends DialogFragmentChild implements CustomAlertDialogOld.OnAlertButtonClickListeners,DatePickerDialog.OnDateSetListener
{
    //     GoogleApiClient.ConnectionCallbacks,
    //    GoogleApiClient.OnConnectionFailedListener
    Button btnCancel, btnConfirm;
    View view;
    ImageView ivCalendar;
    TextView tv_confirm,tvSelectDate;
    EditText etComments;

    //  Context mContext;
    PromotionReviewListener listener;
    PromotionListListener Listlistener;
    CollectionDetailsListener orderlistener;
    String isPage,remarks,List,pKey;
    private FusedLocationProviderClient client;
    LanguageManager languageManager;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        //  this.mContext = context;
        if (String.valueOf(context).contains("PromotionReviewActivity")) {
            listener = (PromotionReviewListener) context;
        }
        else if(String.valueOf(context).contains("PromotionListActivity")) {

            Listlistener = (PromotionListListener) context;
        }
        else if(String.valueOf(context).contains("CollectionDetailActivity")) {
            orderlistener = (CollectionDetailsListener) context;
        }
        languageManager = new LanguageManager(context);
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

        if (String.valueOf(getContext()).contains("PromotionReviewActivity")) {
            listener = null;
        }
        else if(String.valueOf(getContext()).contains("PromotionListActivity")) {

            Listlistener = null;
        }
        else if(String.valueOf(getContext()).contains("CollectionDetailActivity")) {
            orderlistener = null;
        }

        //     mContext = null;
        client = null;
        super.onDestroy();

    }

    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        //    LocationTableAdapter.init(mContext);
        view = inflater.inflate(R.layout.dialog_fragment_confirm, container, false);
        try {
            new DismissKeyboard(getActivity(), view.findViewById(R.id.rel_confm_parent));
            Bundle bundle = getArguments();
            isPage = bundle.getString("isPage", "");
            pKey = bundle.getString("pKey");
            List = bundle.getString("List", "0");

            btnCancel = view.findViewById(R.id.btn_cancel_confirm_fragment);
            btnConfirm = view.findViewById(R.id.btn_confirm_confirm_fragment);
            tv_confirm = view.findViewById(R.id.tv_confirm);
            etComments = view.findViewById(R.id.et_comments);
            tvSelectDate = view.findViewById(R.id.tv_date_picker);
            ivCalendar = view.findViewById(R.id.iv_calender);
            if (isPage.equals("edit")) {
                remarks = bundle.getString("remarks", "");
                Log.d("rem", remarks);
                etComments.setText(remarks);
            }
            btnConfirm.setOnClickListener(view -> {
                //      checkLocationPermission();
                if (tvSelectDate.getText().toString().equals("")) {
                    tvSelectDate.setError(getResources().getString(R.string.date_is_mandatory));
                    tvSelectDate.clearFocus();
                } else {
                    if (String.valueOf(getContext()).contains("PromotionReviewActivity")) {
                        listener.SaveData(etComments.getText().toString(), isPage, tvSelectDate.getText().toString(), pKey);
                    } else if (String.valueOf(getContext()).contains("PromotionListActivity")) {

                        Listlistener.SaveData(etComments.getText().toString(), isPage, tvSelectDate.getText().toString(), pKey);
                    } else if (String.valueOf(getContext()).contains("CollectionDetailActivity")) {
                        orderlistener.SaveData(etComments.getText().toString(), isPage, tvSelectDate.getText().toString(), pKey);
                    }
//                if (List.equals("0")) {
//                    listener.SaveData(etComments.getText().toString(), isPage, tvSelectDate.getText().toString());
//                }
//                else
//                {
//                    Listlistener.SaveData(etComments.getText().toString(), isPage, tvSelectDate.getText().toString());
//                }
                    dismiss();
                }


            });
            btnCancel.setOnClickListener(view -> dismiss());
            ivCalendar.setOnClickListener(v -> {
                showDatePickerDialog();
            });
            tvSelectDate.setOnClickListener(v -> {
                showDatePickerDialog();
            });
            fontSizeAssign(screenTextSize);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "");
        }
        return view;
    }
    private void fontSizeAssign(float i) {
        tv_confirm.setTextSize(i + 1);
        etComments.setTextSize(i + 2);
    }
    private void showAlertDialog (String title, String description, String postiveBtn, String negtiveBtn, String tag){

        new CustomAlertDialogOld.Builder()
                .with(getContext())
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener((CustomAlertDialogOld.OnAlertButtonClickListeners) getContext())
                .isCancelable(false)
                .show();
    }

    private void showDatePickerDialog(){

        changeLanguage("en");

        DatePickerDialog datePickerDialog = new DatePickerDialog(
                getContext(),
                this,
                Calendar.getInstance().get(Calendar.YEAR),
                Calendar.getInstance().get(Calendar.MONTH),
                Calendar.getInstance().get(Calendar.DAY_OF_MONTH)



        );
        datePickerDialog.getDatePicker().setMinDate(System.currentTimeMillis());

        datePickerDialog.setOnCancelListener(new DialogInterface.OnCancelListener() {
            @Override
            public void onCancel(DialogInterface dialog) {
                if (languageManager.getLang().equals("ar")) {
                    changeLanguage("ar");
                }
            }
        });
        datePickerDialog.setCancelable(false);
        datePickerDialog.show();
    }

    private void changeLanguage(String langCode) {
        Locale locale = new Locale(langCode);
        Locale.setDefault(locale);
        Resources resources = this.getResources();
        Configuration configuration = resources.getConfiguration();
        configuration.locale = locale;
        configuration.setLayoutDirection(locale);
        resources.updateConfiguration(configuration, resources.getDisplayMetrics());
    }


    @Override
    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {

        if (languageManager.getLang().equals("ar")) {
            changeLanguage("ar");
        }

        String date = + dayOfMonth + "/" + (month+1) + "/" + year;
        tvSelectDate.setText(date);
//                DateTimeModel model3 = new DateTimeModel();
//                model3.setValue(date);
//                model3.setFromFormat(DateTimeModel.DDMMYYYY);
//                model3.setToFormat(DateTimeModel.DDMMMYYYY);
//                dateDel = DateTimeUtils.parseTwoDateFormats(model3);
//                flag=1;
//                deliveryHistoryAdapter.upDateList(filter(dateDel,spinner));
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }


}
