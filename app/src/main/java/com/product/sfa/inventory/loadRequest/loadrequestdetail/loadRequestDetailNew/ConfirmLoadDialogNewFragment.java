package com.product.sfa.inventory.loadRequest.loadrequestdetail.loadRequestDetailNew;

import static com.product.sfa.utils.MyApplication.screenTextSize;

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
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.product.sfa.R;
import com.product.sfa.inventory.loadRequest.loadrequestdetail.LoadRequestListener;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.product.sfa.utils.multilanguage.LanguageManager;

import java.util.Calendar;
import java.util.Locale;

public class ConfirmLoadDialogNewFragment extends DialogFragmentChild implements CustomAlertDialog.OnAlertButtonClickListeners,DatePickerDialog.OnDateSetListener
        {
       //     GoogleApiClient.ConnectionCallbacks,
        //    GoogleApiClient.OnConnectionFailedListener
    Button btnConfirm;
    View view;
    ImageView ivCalendar;
    TextView tv_confirm,btnCancel,tvCancel;
    EditText tvSelectDate;
    EditText etComments;


    String isPage,remarks,List;
    private FusedLocationProviderClient client;
    LanguageManager languageManager;
    LoadRequestListener listener;
    @Override
    public void onAttach( Context context) {
        super.onAttach(context);
        listener = (LoadRequestListener) context;
        languageManager = new LanguageManager(context);
    }
            @Override
            public void onStart() {
                super.onStart();

                Dialog dialog = getDialog();
                if (dialog != null) {
                    dialog.setCanceledOnTouchOutside(false);
                    setCancelable(false);
                    Window window = dialog.getWindow();
                    if (window != null) {

                        window.setLayout(
                                ViewGroup.LayoutParams.MATCH_PARENT,
                                ViewGroup.LayoutParams.WRAP_CONTENT
                        );

                        window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));

                        // 👇 bottom position
                        window.setGravity(Gravity.BOTTOM);

                        // 👇 slide animation
                        window.setWindowAnimations(R.style.BottomDialogAnimation);

                        // 👇 DULL EFFECT (Dimming)
                        android.view.WindowManager.LayoutParams params = window.getAttributes();
                        params.dimAmount = 0.7f;
                        params.flags |= android.view.WindowManager.LayoutParams.FLAG_DIM_BEHIND;
                        window.setAttributes(params);
                    }
                }
            }
    @Override
    public void onDestroy() {
        listener = null;
        client = null;
        super.onDestroy();

    }

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
//      try{
        view = inflater.inflate(R.layout.dialog_fragment_confirm_new, container, false);
        new DismissKeyboard(getActivity(), view.findViewById(R.id.rel_confm_parent));
        Bundle bundle = getArguments();
        isPage = bundle.getString("isPage","");

        tvCancel = view.findViewById(R.id.tv_cancel);
        btnCancel = view.findViewById(R.id.btn_cancel_confirm_fragment);
        btnConfirm = view.findViewById(R.id.btn_confirm_confirm_fragment);
        tv_confirm = view.findViewById(R.id.tv_confirm);
        etComments = view.findViewById(R.id.et_comments);
        tvSelectDate = view.findViewById(R.id.tv_date_picker);
        ivCalendar = view.findViewById(R.id.iv_calender);
        if (isPage.equals("edit")) {
            remarks = bundle.getString("remarks", "");
            Log.d("rem",remarks);
            etComments.setText(remarks);
        }
        btnConfirm.setOnClickListener(view ->{
            if(tvSelectDate.getText().toString().equals("")){
                tvSelectDate.setError(getResources().getString(R.string.date_is_mandatory));
                tvSelectDate.clearFocus();
            }

            else{

                listener.SaveData(etComments.getText().toString(), isPage, tvSelectDate.getText().toString());
                dismiss();
            }



        });
        btnCancel.setOnClickListener(view -> dismiss());
        tvCancel.setOnClickListener(view -> dismiss());
        ivCalendar.setOnClickListener(v -> {
            showDatePickerDialog();
        });
        tvSelectDate.setOnClickListener(v -> {
            showDatePickerDialog();
        });
        fontSizeAssign(screenTextSize);
//      } catch (Exception ex) {
//          ex.printStackTrace();
//           }
        return view;
    }
    private void fontSizeAssign(float i) {
        tv_confirm.setTextSize(i + 1);
        etComments.setTextSize(i + 2);
    }

            private void showDatePickerDialog(){

                changeLanguage("en");
                // Get today's calendar instance
                Calendar calendar = Calendar.getInstance();

                // Calculate the maximum selectable date (3 days from today)
                Calendar maxCalendar = Calendar.getInstance();
                maxCalendar.add(Calendar.DAY_OF_MONTH, 2); // 2 because today is also counted

                DatePickerDialog datePickerDialog = new DatePickerDialog(
                        getContext(),
                        this,
                        Calendar.getInstance().get(Calendar.YEAR),
                      Calendar.getInstance().get(Calendar.MONTH),
                        Calendar.getInstance().get(Calendar.DAY_OF_MONTH)



                );
                datePickerDialog.getDatePicker().setMinDate(System.currentTimeMillis());

                // Set the minimum selectable date to today
                datePickerDialog.getDatePicker().setMinDate(calendar.getTimeInMillis());
                // Set the maximum selectable date to 3 days from today
                datePickerDialog.getDatePicker().setMaxDate(maxCalendar.getTimeInMillis());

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

            }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

}
