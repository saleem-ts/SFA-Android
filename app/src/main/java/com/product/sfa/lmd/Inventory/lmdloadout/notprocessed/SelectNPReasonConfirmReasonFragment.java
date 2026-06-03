package com.product.sfa.lmd.Inventory.lmdloadout.notprocessed;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;

import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartReasonFragment.ReasonModel;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class SelectNPReasonConfirmReasonFragment extends DialogFragment implements CustomAlertDialog.OnAlertButtonClickListeners {

    SelectNPReasonConfirmReasonFragment.LoadOutSelectReasonNPFragmentListener listener;
    ImageView iv_must_sell, ivItem;
    View view;
    TextView tvItemCode, tvItemName, tvItemUom, tvItemPrice;
    Context mContext;
    String reasonId, itemCode, pos;
    private ArrayList<SpinnerDataModel> schList;
    SpinnerAdapter schAdapter;
    ArrayList<SpinnerDataModel> sectionList;
    private Spinner reasonSpinner;
    Button btnCancel, btnconfirm;
    TextView tvOldReason;
    String sPos;
    int spPos;
    int Unselected_mus_sell=0;
    RelativeLayout ll_must_sell;
    RadioButton rb_must_sell;
    LinearLayout ll_cancel;
    LanguageManager languageManager;


    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        ReasonTableAdapter.init(context);

        listener = (SelectNPReasonConfirmReasonFragment.LoadOutSelectReasonNPFragmentListener) context;
        languageManager = new LanguageManager(mContext);
        //listener = (DetailsFragmentListener) context;
    }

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
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        try{
            // Inflate the layout for this fragment
            view = inflater.inflate(R.layout.fragment_select_n_p_reason_confirm_reason, container, false);
            // return inflater.inflate(R.layout.fragment_load_out_select_reason, container, false);
            Bundle bundle = getArguments();
//        if (bundle != null) {
//            // image = bundle.getString("image")
//            pos = bundle.getString("pos");
//            sPos = bundle.getString("reasonIdNew");
//        }
            cast(view);
            initView();
            listeners();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

        return view;

    }

    private void cast(View view) {
        try{
            reasonSpinner = view.findViewById(R.id.sp_schedule);
            btnCancel = view.findViewById(R.id.btn_cancel);
            btnconfirm = view.findViewById(R.id.btn_confirm);
            iv_must_sell = view.findViewById(R.id.iv_must_sell);
            ll_must_sell = view.findViewById(R.id.ll_must_sell);
            ll_cancel = view.findViewById(R.id.ll_cancel);
            sectionList = new ArrayList<SpinnerDataModel>();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private void initView() {
        try{
            sectionList.clear();
            ArrayList<ReasonModel> location = ReasonTableAdapter.getAllReason("RTN");
            SpinnerDataModel dataModel = new SpinnerDataModel();
            dataModel.setId("0");
            dataModel.setName(getResources().getString(R.string.select_reasons));
            sectionList.add(dataModel);
            for (int i = 0; i < location.size(); i++) {
                SpinnerDataModel data = new SpinnerDataModel();
                data.setId(location.get(i).getId());
                if (languageManager.getLang().equals("en")) {
                    data.setName(location.get(i).getReason());

                } else if (languageManager.getLang().equals("ar")) {
                    data.setName(location.get(i).getArabicReason());

                }


//            if (sPos.equals(location.get(i).getId())) {
//                spPos = i + 1;
//            }
                sectionList.add(data);
            }

            schAdapter = new SpinnerAdapter(mContext, sectionList);
            reasonSpinner.setAdapter(schAdapter);

            //  reasonSpinner.setSelection((spPos));
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    private void listeners() {
        try{
            btnconfirm.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

//
                    if (!iv_must_sell.isSelected()) {

                        showAlertDialog("", getString(R.string.please_select_checkbox_to_apply),
                                " ", getString(R.string.ok), "", null);

                    } else {
                        listener.offload(sectionList.get(reasonSpinner.getSelectedItemPosition()).getId(), "0");

                        dismiss();}


//
                }
            });
            btnCancel.setOnClickListener(v -> {
                dismiss();
            });
            ll_cancel.setOnClickListener(v -> {
                dismiss();
            });
            ll_must_sell.setOnClickListener(view -> {

//                if (Unselected_mus_sell == 0) {
//                    iv_must_sell.setImageDrawable(getResources().getDrawable(R.drawable.checked, null));
//                    Unselected_mus_sell = 1;
//                }
//                else
//                {
//                    iv_must_sell.setImageDrawable(getResources().getDrawable(R.drawable.unchecked, null));
//                    Unselected_mus_sell = 0;
//                }
                iv_must_sell.setSelected(!iv_must_sell.isSelected());

            });
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "", "");
        }

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }


    public interface LoadOutSelectReasonNPFragmentListener {

        void offload(String Reason, String Pos);

    }

    private void showAlertDialog(String title, String description, String val,String postiveBtn, String negtiveBtn, String tag) {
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
}