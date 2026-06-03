package com.product.sfa.merchandising.home.ItemAvailability;

import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.fragment.app.DialogFragment;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.mechandising.ItemAvilabiltyTableAdapterTemp;
import com.product.sfa.utils.sqlite.adapter.mechandising.ItemPricingTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.BrandTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.ProductUomTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class AddItemAvailabilityFragment extends DialogFragmentChild implements CustomAlertDialog.OnAlertButtonClickListeners  {

    View view;
    Context mContext;
    Button btn_cancel, btn_submit;
    TextView tvItemName, tvItemCode, tvCategory, tvSubcategory,tvSpinnerData;
    String itemName, itemCategory, itemCode, itemSubCategory, itemSellPrice, itemID, cusID,
            brandID, transID, brandName, isAvailable, reasonId, desc,fromPage;
    int pos,index;
    SpinnerAdapter spinnerAdapter;
    Spinner reasonSpinner;
    ArrayList<SpinnerDataModel> reasonSpinnerList;
    String ahPage = "ah";
    RadioButton rb_item_available_yes, rb_item_available_no;
    RadioGroup rg_available_button_group;
    EditText etDesc;
    LanguageManager languageManager;

    Fragmentlistner listener1;
    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        listener1 = (Fragmentlistner) context;
        languageManager = new LanguageManager(mContext);
    }

    public void onStart() {
        super.onStart();

        Dialog dialog = getDialog();
        if (dialog != null) {
            Window window = dialog.getWindow();
            if (window != null) {
                window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.WRAP_CONTENT);
                window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            }
        }
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        try {
            CategoryTableAdapter.init(mContext);
            ReasonTableAdapter.init(mContext);
            view = inflater.inflate(R.layout.fragment_add_item_availability, container, false);

            CustomerItemsTableAdapter.init(mContext.getApplicationContext());
            ItemAvilabiltyTableAdapterTemp.init(mContext.getApplicationContext());
            ProductUomTableAdapter.init(mContext.getApplicationContext());
            ItemPricingTableAdapter.init(mContext.getApplicationContext());
            CategoryTableAdapter.init(mContext.getApplicationContext());
            SubCategoryTableAdapter.init(mContext.getApplicationContext());
            BrandTableAdapter.init(mContext.getApplicationContext());

            Bundle bundle = getArguments();

            pos = bundle.getInt("pos");
            index = bundle.getInt("index");
            brandName = bundle.getString("brandName");
            reasonId = bundle.getString("reasonId");
            desc = bundle.getString("desc");
            isAvailable = bundle.getString("isAvailable");
            itemName = bundle.getString("itemName");
            itemID = bundle.getString("itemID");
            itemCategory = bundle.getString("itemCategory");
            itemSubCategory = bundle.getString("itemSubCategory");
            itemSellPrice = bundle.getString("itemSellPrice");
            itemCode = bundle.getString("itemCode");
            brandID = bundle.getString("brandID");
            cusID = bundle.getString("cusID");
            transID = bundle.getString("transID");
            fromPage = bundle.getString("fromPage");

            initView();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }

        return view;
    }

    private void initView() {
        try {
            cast();
            listeners();
            loadDataToViews();
//        loadSpinner();
            if (fromPage.equals(ahPage) || fromPage.equals("ahHome")) {
                tvSpinnerData.setVisibility(View.VISIBLE);
                tvSpinnerData.setText(ReasonTableAdapter.getSingleReasonName(reasonId));
                reasonSpinner.setVisibility(View.GONE);
            } else {
                tvSpinnerData.setVisibility(View.GONE);
                reasonSpinner.setVisibility(View.VISIBLE);
                loadSpinner();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }
    }

    private void listeners() {
        try {
            btn_cancel.setOnClickListener(v -> {
                dismiss();
            });
            btn_submit.setOnClickListener(v -> {
                if (isAvailable.equals("Y") || isAvailable.equals("N")) {

                    ItemAvilabiltyTableAdapterTemp.UpdateData(itemID, isAvailable, reasonSpinnerList.get(reasonSpinner.getSelectedItemPosition()).getId(), etDesc.getText().toString().trim(), transID, cusID);
                    listener1.callPopup();
                    Intent intent = new Intent("itemAvail");
                    intent.putExtra("pos", String.valueOf(pos));
                    intent.putExtra("index", String.valueOf(index));
                    intent.putExtra("isAvailable", isAvailable);
                    intent.putExtra("desc", etDesc.getText().toString().trim());
                    intent.putExtra("reasonID", reasonSpinnerList.get(reasonSpinner.getSelectedItemPosition()).getId());
                    LocalBroadcastManager.getInstance(mContext).sendBroadcast(intent);
                    dismiss();
                } else {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.kindly_select_the_availability_status), getResources().getString(R.string.ok),
                            "", "", null);
                }
            });

            rg_available_button_group.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
                @Override
                public void onCheckedChanged(RadioGroup group, int checkedId) {
                    if (rb_item_available_yes.isChecked()) {
                        isAvailable = "Y";
                    } else if (rb_item_available_no.isChecked()) {
                        isAvailable = "N";
                    }
                }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }

    }


    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag, String supp) {
        new CustomAlertDialog.Builder()
                .with(mContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setSupplementValues(supp)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }

    private void cast() {
        try {
            btn_cancel = view.findViewById(R.id.btn_avail_cancel);
            btn_submit = view.findViewById(R.id.btn_avail_submit);
            tvItemCode = view.findViewById(R.id.tv_item_code_value);
            tvCategory = view.findViewById(R.id.tv_item_category);
            tvSubcategory = view.findViewById(R.id.tv_item_sub_category);
            tvItemName = view.findViewById(R.id.tv_item_name);
            reasonSpinner = view.findViewById(R.id.sp_reason);
            rb_item_available_yes = view.findViewById(R.id.rb_item_available_yes);
            rb_item_available_no = view.findViewById(R.id.rb_item_available_no);
            rg_available_button_group = view.findViewById(R.id.rg_is_item_available);
            tvSpinnerData = view.findViewById(R.id.tv_spinnerData);
            etDesc = view.findViewById(R.id.et_cc_remarks);


            if (fromPage.equals(ahPage) || fromPage.equals("ahHome")) {
                rg_available_button_group.setEnabled(false);
                rb_item_available_yes.setClickable(false);
                rb_item_available_no.setClickable(false);
                etDesc.setFocusable(false);
                btn_submit.setVisibility(View.GONE);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }
    }

    private void loadDataToViews() {
        try {
            tvItemName.setText(itemName);
            tvSubcategory.setText(itemSubCategory);
            tvCategory.setText(brandName);
            tvItemCode.setText(itemCode);

            if (isAvailable.equals("Y")) {
                rb_item_available_yes.setChecked(true);
            } else if (isAvailable.equals("N")) {
                rb_item_available_no.setChecked(true);
            } else {
                rb_item_available_yes.setChecked(false);
                rb_item_available_no.setChecked(false);
            }
            if ((desc != null && desc.length() != 0)) {
                etDesc.setText(desc);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }
    }

    private void loadSpinner() {
        try {
            int spPos = 0;
            reasonSpinnerList = new ArrayList<>();
            if (fromPage.equals(ahPage) || fromPage.equals("ahHome")) {
                ArrayList<SpinnerDataModel> reason = new ArrayList<>();
                reason.addAll(ReasonTableAdapter.getAllReasonMerch("IA"));
                for (int i = 0; i < reason.size(); i++) {
                    SpinnerDataModel arraylists = new SpinnerDataModel();
                    arraylists.setId(reason.get(i).getId());
                    if (languageManager.getLang().equals("en")) {
                        arraylists.setName(reason.get(i).getName());
                    } else {
                        arraylists.setName(reason.get(i).getArabic_name());
                    }
                    if (reasonId.equals(reason.get(i).getId())) {
                        reasonSpinnerList.add(arraylists);
                    }
                }
            } else {
                SpinnerDataModel arraylists1 = new SpinnerDataModel();
                arraylists1.setId("0");
                arraylists1.setName(getString(R.string.select_reason));
                reasonSpinnerList.add(arraylists1);
                ArrayList<SpinnerDataModel> reason = new ArrayList<>();
                reason.addAll(ReasonTableAdapter.getAllReasonMerch("IA"));
                for (int i = 0; i < reason.size(); i++) {
                    SpinnerDataModel arraylists = new SpinnerDataModel();
                    arraylists.setId(reason.get(i).getId());
                    if (languageManager.getLang().equals("en")) {
                        arraylists.setName(reason.get(i).getName());
                    } else {
                        arraylists.setName(reason.get(i).getArabic_name());
                    }

                    if ((reasonId != null && reasonId.length() != 0)) {
                        if (reasonId.equals(reason.get(i).getId())) {
                            spPos = i + 1;
                        }
                    }
                    reasonSpinnerList.add(arraylists);
                }
            }

            spinnerAdapter = new SpinnerAdapter(mContext, reasonSpinnerList);
            reasonSpinner.setAdapter(spinnerAdapter);

            if ((reasonId != null && reasonId.length() != 0)) {
                if (reasonId.length() != 0) {
                    reasonSpinner.setSelection(spPos);
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}