package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;

import androidx.cardview.widget.CardView;
import androidx.fragment.app.DialogFragment;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.ApprovalListener;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;


public class OrderDeliveryApprovalFragment extends DialogFragment implements  CustomAlertDialogOld.OnAlertButtonClickListeners{

    Button btCancel,btConfirm;
    View view;
    Context mContext;
    RelativeLayout rlHPlus, rlHMinus,rlLPlus,rlLMinus,rlReason,rlWeight;
    TextView tvPrdCode,tvExpDate, tvOrdQty, tvFinLUom, tvSalesMan, tvFinHUom,tvPrdName,tvExcessQty,tvSelectReason,tvWeight,tvPrdDesc;
    EditText etPicHQty,etPicLQty;
    String prdCode, prdName, finHQty, finLQty,ordHUom,ordLUom,ordHQty,ordLQty, HigherUpc,LowerUpc,
            prdId,reasonId,totalPcs,caseQty,pieceQty,weighing_item;
    ApprovalListener listener;
    RelativeLayout liLowerPicLayout;
    int pos;
    Spinner reasonSpinner;
    LanguageManager languageManager;
    SpinnerAdapter reasonAdapter;
    ArrayList<SpinnerDataModel> reasonList;
    CardView cvReason;



    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        this.listener = (ApprovalListener) mContext;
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
        setCancelable(false);
        view = inflater.inflate(R.layout.fragment_return_approval, container, false);
        try {
            RouteTableAdapter.init(mContext);
            ReasonTableAdapter.init(mContext);
            Bundle bundle = getArguments();
            if (bundle != null) {
                prdCode = bundle.getString("prdCode");
                prdName = bundle.getString("prdName");
                pos = bundle.getInt("pos");
                finHQty = bundle.getString("finHQty");
                finLQty = bundle.getString("finLQty");
                ordHUom = bundle.getString("ordHUom");
                ordLUom = bundle.getString("ordLUom");
                ordHQty = bundle.getString("ordHQty");
                ordLQty = bundle.getString("ordLQty");
                prdId = bundle.getString("prdId");
                reasonId = bundle.getString("reasonId");
                HigherUpc = bundle.getString("HigherUpc");
                LowerUpc = bundle.getString("LowerUpc");
                totalPcs = bundle.getString("totalPcs");
                caseQty = bundle.getString("caseQty");
                pieceQty = bundle.getString("pieceQty");
                weighing_item = bundle.getString("weighing_item");
            }
            cast(view);
            selectReason();
            initView();
            listeners();
            if (weighing_item.equals("Y")) {
                if ((Double.parseDouble(ordHQty) != Double.parseDouble(etPicHQty.getText().toString())) || (Double.parseDouble(ordLQty) != Double.parseDouble(etPicLQty.getText().toString()))) {
                    cvReason.setEnabled(true);
                    cvReason.setBackground(getResources().getDrawable(R.drawable.background_true));
                    reasonSpinner.setEnabled(true);
                } else {
                    cvReason.setEnabled(false);
                    cvReason.setBackground(getResources().getDrawable(R.drawable.background_false));
                    reasonSpinner.setEnabled(false);
                    reasonSpinner.setSelection(0);
                }
            }///
            else {
                if ((Integer.parseInt(ordHQty) != Integer.parseInt(etPicHQty.getText().toString())) || (Integer.parseInt(ordLQty) != Integer.parseInt(etPicLQty.getText().toString()))) {
                    cvReason.setEnabled(true);
                    cvReason.setBackground(getResources().getDrawable(R.drawable.background_true));
                    reasonSpinner.setEnabled(true);
                } else {
                    cvReason.setEnabled(false);
                    cvReason.setBackground(getResources().getDrawable(R.drawable.background_false));
                    reasonSpinner.setEnabled(false);
                    reasonSpinner.setSelection(0);
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "","");
        }
        return view;
    }

    private void selectReason() {
        try {
            int spPos = 0;
            reasonList.clear();
            ArrayList<SpinnerDataModel> list = ReasonTableAdapter.getAllReasonNew(languageManager.getLang(), "PD");
            SpinnerDataModel model = new SpinnerDataModel();
            model.setName(getResources().getString(R.string.select_reason));
            model.setId("0");
            reasonList.add(model);
            for (int i = 0; i < list.size(); i++) {
                SpinnerDataModel model1 = new SpinnerDataModel();
                model1.setName(list.get(i).getName());
                model1.setId(list.get(i).getId());
                if (reasonId.equals(list.get(i).getId())) {
                    spPos = i + 1;
                }
                reasonList.add(model1);
            }

            reasonAdapter = new SpinnerAdapter(getContext(), reasonList);
            reasonSpinner.setAdapter(reasonAdapter);
            reasonSpinner.setSelection(spPos);
        }
         catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "","");
        }
    }

    private void cast(View view) {
        try {
            tvPrdCode = view.findViewById(R.id.tv_prd_code);
            tvExpDate = view.findViewById(R.id.tv_exp_date);
            rlHPlus = view.findViewById(R.id.rl_pic_plus_fragment);
            rlHMinus = view.findViewById(R.id.rl_pic_minus);
            tvFinHUom = view.findViewById(R.id.tv_pic_h_UOM);
            tvFinLUom = view.findViewById(R.id.tv_pic_l_uom);
            etPicHQty = view.findViewById(R.id.et_pic_qty_fragment);
            etPicLQty = view.findViewById(R.id.et_pic_lower_qty_fragment);
            btCancel = view.findViewById(R.id.btn_cancel_batch);
            btConfirm = view.findViewById(R.id.btn_confirm_batch);
            tvPrdName = view.findViewById(R.id.tv_prd_name);
            rlLMinus = view.findViewById(R.id.rl_lower_minus);
            rlLPlus = view.findViewById(R.id.rl_lower_plus_fragment);
            liLowerPicLayout = view.findViewById(R.id.li_pic_lower_uom_fragment);
            languageManager = new LanguageManager(mContext);
            tvSelectReason = view.findViewById(R.id.tv_select_reason);

            tvPrdDesc = view.findViewById(R.id.tv_prd_desc);
            tvOrdQty = view.findViewById(R.id.tv_ord_uom_qty);
            rlReason = view.findViewById(R.id.rl_reason);
            cvReason = view.findViewById(R.id.cv_select_reason);
            reasonList = new ArrayList<>();
            reasonSpinner = view.findViewById(R.id.sp_select_non_batch);
        }
         catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "","");
        }


    }


    private void initView() {
        try {
            tvPrdCode.setText(prdCode);
            tvPrdName.setText(prdName);

            if (ordHUom.equals("0") && ordLUom.equals("0")) {
                tvOrdQty.setText("0");
            } else {
                tvOrdQty.setText(ordHUom + " - " + ordHQty + "  " + ordLUom + " - " + ordLQty);
            }
            if (Double.parseDouble(ordLQty) == 0)      {
                liLowerPicLayout.setEnabled(false);
                tvFinLUom.setEnabled(false);
                liLowerPicLayout.setAlpha(0.5f);
                tvFinLUom.setAlpha(0.5f);
                etPicLQty.setEnabled(false);
                etPicLQty.setAlpha(0.5f);
                rlLPlus.setEnabled(false);
                rlLPlus.setAlpha(0.5f);
                rlLMinus.setEnabled(false);
                rlLMinus.setAlpha(0.5f);
            } else {
                liLowerPicLayout.setEnabled(true);
                liLowerPicLayout.setAlpha(1.0f);
                tvFinLUom.setAlpha(1.0f);
                tvFinLUom.setEnabled(true);
                etPicLQty.setEnabled(true);
                etPicLQty.setAlpha(1.0f);
                rlLPlus.setEnabled(true);
                rlLPlus.setAlpha(1.0f);
                rlLMinus.setEnabled(true);
                rlLMinus.setAlpha(1.0f);
            }
            tvFinHUom.setText(ordHUom);
            tvFinLUom.setText(ordLUom);

            if (weighing_item.equals("Y")) {

                double HQty = Double.parseDouble(ordHQty) * Double.parseDouble(HigherUpc);
                double LQty = Double.parseDouble(ordLQty) * Double.parseDouble(LowerUpc);
                double totalAddedQty = HQty + LQty;

                double EnteredHQty = Double.parseDouble(caseQty) * Double.parseDouble(HigherUpc);
                double EnteredLQty = Double.parseDouble(pieceQty) * Double.parseDouble(LowerUpc);
                double EnteredQty = EnteredHQty + EnteredLQty;

                if (Double.parseDouble(totalPcs) < totalAddedQty) {
                    if (EnteredQty > Double.parseDouble(totalPcs)) {
                        etPicHQty.setText("0");
                        etPicLQty.setText("0");
                        cvReason.setEnabled(false);
                        cvReason.setBackground(getResources().getDrawable(R.drawable.background_false));
                        reasonSpinner.setEnabled(false);
                        reasonSpinner.setSelection(0);
                    } else {
                        etPicHQty.setText(caseQty);
                        etPicLQty.setText(pieceQty);
                        cvReason.setEnabled(true);
                        cvReason.setBackground(getResources().getDrawable(R.drawable.background_true));
                        reasonSpinner.setEnabled(true);
                    }

                } else {
                    etPicHQty.setText(caseQty);
                    etPicLQty.setText(pieceQty);
                    if ((Double.parseDouble(ordHQty) != Double.parseDouble(etPicHQty.getText().toString())) || (Double.parseDouble(ordLQty) != Double.parseDouble(etPicLQty.getText().toString()))) {
                        cvReason.setEnabled(true);
                        cvReason.setBackground(getResources().getDrawable(R.drawable.background_true));
                        reasonSpinner.setEnabled(true);
                    } else {
                        cvReason.setEnabled(false);
                        cvReason.setBackground(getResources().getDrawable(R.drawable.background_false));
                        reasonSpinner.setEnabled(false);
                        reasonSpinner.setSelection(0);
                    }
                }
            }////
            else {
                int HQty = Integer.parseInt(ordHQty) * Integer.parseInt(HigherUpc);
                int LQty = Integer.parseInt(ordLQty) * Integer.parseInt(LowerUpc);
                int totalAddedQty = HQty + LQty;

                int EnteredHQty = Integer.parseInt(caseQty) * Integer.parseInt(HigherUpc);
                int EnteredLQty = Integer.parseInt(pieceQty) * Integer.parseInt(LowerUpc);
                int EnteredQty = EnteredHQty + EnteredLQty;

                if (Integer.parseInt(totalPcs) < totalAddedQty) {
                    if (EnteredQty > Integer.parseInt(totalPcs)) {
                        etPicHQty.setText("0");
                        etPicLQty.setText("0");
                        cvReason.setEnabled(false);
                        cvReason.setBackground(getResources().getDrawable(R.drawable.background_false));
                        reasonSpinner.setEnabled(false);
                        reasonSpinner.setSelection(0);
                    } else {
                        etPicHQty.setText(caseQty);
                        etPicLQty.setText(pieceQty);
                        cvReason.setEnabled(true);
                        cvReason.setBackground(getResources().getDrawable(R.drawable.background_true));
                        reasonSpinner.setEnabled(true);
                    }

                } else {
                    etPicHQty.setText(caseQty);
                    etPicLQty.setText(pieceQty);
                    if ((Integer.parseInt(ordHQty) != Integer.parseInt(etPicHQty.getText().toString())) || (Integer.parseInt(ordLQty) != Integer.parseInt(etPicLQty.getText().toString()))) {
                        cvReason.setEnabled(true);
                        cvReason.setBackground(getResources().getDrawable(R.drawable.background_true));
                        reasonSpinner.setEnabled(true);
                    } else {
                        cvReason.setEnabled(false);
                        cvReason.setBackground(getResources().getDrawable(R.drawable.background_false));
                        reasonSpinner.setEnabled(false);
                        reasonSpinner.setSelection(0);
                    }
                }
            }
        }
         catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "","");
        }

    }

//    private void totalOrdQty(){
//        int orderedQty2 = 0;
//        try {
//            orderedQty2 = ((Integer.parseInt(HigherUpc) * Integer.parseInt(etPicHQty.getText().toString())) + (Integer.parseInt(LowerUpc) * Integer.parseInt(etPicLQty.getText().toString())));
//        } catch (Exception ex) {
//        }
//
//        if (orderedQty2 > Integer.parseInt(totalPcs)) {
//            etPicHQty.setText("0");
//            etPicLQty.setText("0");
//        }else {
//        }
//    }
    private double subtractOne(double value) {
        return BigDecimal.valueOf(value)
                .subtract(BigDecimal.ONE)
                .setScale(Integer.parseInt(
                        StartEndDayProcessSharedPref.getweighing_decimalcount()), RoundingMode.HALF_UP) // use your decimal count
                .doubleValue();
    }
    private double safeParseDouble(String value) {
        if (value == null || value.isEmpty() || value.equals(".")) {
            return 0.0;
        }
        if (value.endsWith(".")) {
            value = value + "0"; // "1." → "1.0"
        }
        return Double.parseDouble(value);
    }

    private void listeners() {
        try {
            btCancel.setOnClickListener(v -> {
                dismiss();
            });

            rlHPlus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {
                        if (etPicHQty.getText().length() > 0) {
                            if (weighing_item.equals("Y")) {
//                                double val = Double.parseDouble(etPicHQty.getText().toString());
                                double val = safeParseDouble(etPicHQty.getText().toString());

                                if (etPicLQty.getText().length() > 0) {
//                                    double pieceVal = Double.parseDouble(etPicLQty.getText().toString());
                                    double pieceVal = safeParseDouble(etPicLQty.getText().toString());
                                    double vsPieceVal = Double.parseDouble(totalPcs) - (pieceVal * Double.parseDouble(LowerUpc));
                                    if (((Double.parseDouble(String.valueOf(val + 1)) * Double.parseDouble(HigherUpc)) <= vsPieceVal)) {
                                        val = val + 1;
                                        if (val < Double.parseDouble(ordHQty)) {
                                            etPicHQty.setText(String.valueOf(val));
                                            etPicHQty.setSelection(etPicHQty.getText().length());
                                        } else {
                                            etPicHQty.setText(ordHQty);
                                            etPicHQty.setSelection(etPicHQty.getText().length());
                                        }
                                    } else {
                                        showAlertDialog(mContext.getResources().getString(R.string.alert), mContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                                mContext.getResources().getString(R.string.ok), "", "", "");
                                    }
                                }
                            }///
                            else {
                                int val = Integer.parseInt(etPicHQty.getText().toString());
                                if (etPicLQty.getText().length() > 0) {
                                    int pieceVal = Integer.parseInt(etPicLQty.getText().toString());
                                    int vsPieceVal = Integer.parseInt(totalPcs) - (pieceVal * Integer.parseInt(LowerUpc));
                                    if (((Integer.parseInt(String.valueOf(val + 1)) * Integer.parseInt(HigherUpc)) <= vsPieceVal)) {
                                        val = val + 1;
                                        if (val < Integer.parseInt(ordHQty)) {
                                            etPicHQty.setText(String.valueOf(val));
                                            etPicHQty.setSelection(etPicHQty.getText().length());
                                        } else {
                                            etPicHQty.setText(ordHQty);
                                            etPicHQty.setSelection(etPicHQty.getText().length());
                                        }
                                    } else {
                                        showAlertDialog(mContext.getResources().getString(R.string.alert), mContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                                mContext.getResources().getString(R.string.ok), "", "", "");
                                    }
                                }
                            }

                        } else {
                            etPicHQty.setText("0");

                        }
                    }
                }
            });
            rlLPlus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {
                        if (etPicLQty.getText().length() > 0) {
                            if (weighing_item.equals("Y")) {
//                                double val = Double.parseDouble(etPicLQty.getText().toString());
                                double val = safeParseDouble(etPicLQty.getText().toString());

                                if (etPicHQty.getText().length() > 0) {
//                                    double caseVal = Double.parseDouble(etPicHQty.getText().toString());
                                    double caseVal = safeParseDouble(etPicHQty.getText().toString());

                                    double pieceVsTot = Double.parseDouble(totalPcs) - (caseVal * Double.parseDouble(HigherUpc));
                                    if (((Double.parseDouble(String.valueOf(val + 1)) * Double.parseDouble(LowerUpc)) <= pieceVsTot)) {
                                        val = val + 1;
                                        if (val < Double.parseDouble(ordLQty)) {
                                            etPicLQty.setText(String.valueOf(val));
                                            etPicLQty.setSelection(etPicLQty.getText().length());
                                        } else {
                                            etPicLQty.setText(ordLQty);
                                            etPicLQty.setSelection(etPicLQty.getText().length());
                                        }
                                    } else {
                                        showAlertDialog(mContext.getResources().getString(R.string.alert), mContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                                mContext.getResources().getString(R.string.ok), "", "", "");
                                    }
                                }
                            }///
                            else {
                                int val = Integer.parseInt(etPicLQty.getText().toString());
                                if (etPicHQty.getText().length() > 0) {
                                    int caseVal = Integer.parseInt(etPicHQty.getText().toString());
                                    int pieceVsTot = Integer.parseInt(totalPcs) - (caseVal * Integer.parseInt(HigherUpc));
                                    if (((Integer.parseInt(String.valueOf(val + 1)) * Integer.parseInt(LowerUpc)) <= pieceVsTot)) {
                                        val = val + 1;
                                        if (val < Integer.parseInt(ordLQty)) {
                                            etPicLQty.setText(String.valueOf(val));
                                            etPicLQty.setSelection(etPicLQty.getText().length());
                                        } else {
                                            etPicLQty.setText(ordLQty);
                                            etPicLQty.setSelection(etPicLQty.getText().length());
                                        }
                                    } else {
                                        showAlertDialog(mContext.getResources().getString(R.string.alert), mContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                                mContext.getResources().getString(R.string.ok), "", "", "");
                                    }
                                }
                            }

                        } else {
                            etPicLQty.setText("0");

                        }


                    }
                }
            });
            rlHMinus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {
                        if (etPicHQty.getText().length() > 0) {
                            if (weighing_item.equals("Y")) {
//                                double val = Double.parseDouble(etPicHQty.getText().toString());
                                double val = safeParseDouble(etPicHQty.getText().toString());

//                                if (val > 0) {
////                                    val = val - 1;
//                                    val = subtractOne(val);
//
//                                    etPicHQty.setText(String.valueOf(val));
//                                    etPicHQty.setSelection(etPicHQty.getText().length());
//                                }
                                if (val >=1) {
//                                    val = val - 1;
                                    val = subtractOne(val);

                                    etPicHQty.setText(String.valueOf(val));
                                    etPicHQty.setSelection(etPicHQty.getText().length());
                                }
                                else
                                    val =0 ;
                            }///
                            else {
                                int val = Integer.parseInt(etPicHQty.getText().toString());
//                                if (val > 0) {
//                                    val = val - 1;
//                                    etPicHQty.setText(String.valueOf(val));
//                                    etPicHQty.setSelection(etPicHQty.getText().length());
//                                }
                                if (val >= 1) {
                                    val = val-1;
                                    etPicHQty.setText(String.valueOf(val));
                                    etPicHQty.setSelection(etPicHQty.getText().length());
                                } else {
                                    val = 0;
                                }
                            }


                        } else {
                            etPicHQty.setText("0");
                            etPicHQty.setSelection(etPicHQty.getText().length());

                        }

                    }
                }
            });
            rlLMinus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    {
                        if (etPicLQty.getText().length() > 0) {
                            if (weighing_item.equals("Y")) {
                                if (Double.parseDouble(etPicLQty.getText().toString().trim()) != 0) {
//                                    double val = Double.parseDouble(etPicLQty.getText().toString());
                                    double val = safeParseDouble(etPicLQty.getText().toString());

//                                    val = val - 1;
                                    val = subtractOne(val);
                                    etPicLQty.setText(String.valueOf(val));
                                    etPicLQty.setSelection(etPicLQty.getText().length());

                                }
                            }///
                            else {
                                if (Integer.parseInt(etPicLQty.getText().toString().trim()) != 0) {
                                    int val = Integer.parseInt(etPicLQty.getText().toString());
                                    val = val - 1;
                                    etPicLQty.setText(String.valueOf(val));
                                    etPicLQty.setSelection(etPicLQty.getText().length());

                                }

                            }
                        } else {
                            etPicLQty.setText("0");
                        }


                    }
                }
            });
            etPicHQty.setOnClickListener(new View.OnClickListener() {

                @Override
                public void onClick(View v) {

                    etPicHQty.getText().clear();
                }
            });

            etPicLQty.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    etPicLQty.getText().clear();
                }
            });
            etPicHQty.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {

                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {

                }
                @Override
                public void afterTextChanged(Editable s) {
//                if (etPicHQty.getText().toString().equals("")) {
//                    etPicHQty.setText("0");
//                }else {
//                if (etPicLQty.getText().toString().equals("")) {
//                    etPicLQty.setText("0");
//                }
//                if (etPicHQty.getText().toString().equals("")) {
//                    etPicHQty.setText("0");
//                }


//                int p=Integer.parseInt(etPicHQty.getText().toString());
//                int q=Integer.parseInt(etPicLQty.getText().toString());


                    try {
                        if (weighing_item.equals("Y")) {

                            if ((Double.parseDouble(ordHQty) != Double.parseDouble(etPicHQty.getText().toString())) || (Double.parseDouble(ordLQty) != Double.parseDouble(etPicLQty.getText().toString()))) {
                                cvReason.setEnabled(true);
                                cvReason.setBackground(getResources().getDrawable(R.drawable.background_true));
                                reasonSpinner.setEnabled(true);
                            } else {
                                cvReason.setEnabled(false);
                                cvReason.setBackground(getResources().getDrawable(R.drawable.background_false));
                                reasonSpinner.setEnabled(false);
                                reasonSpinner.setSelection(0);
                            }
                            if (etPicHQty.getText().toString().length() > 0) {
                                if (etPicLQty.getText().toString().length() > 0) {
                                    double pieceVal = Double.parseDouble(etPicLQty.getText().toString().trim());
                                    double caseValVs = Double.parseDouble(totalPcs) - pieceVal * (Double.parseDouble(LowerUpc));
                                    if (((Double.parseDouble(etPicHQty.getText().toString().trim()) * Double.parseDouble(HigherUpc)) <= caseValVs)) {

//                        if (!isNumberValid(etPicHQty.getText().toString())) {
//                            etPicHQty.setText("0");
//                        }else {
                                        if (Double.parseDouble(etPicHQty.getText().toString()) > Double.parseDouble(ordHQty)) {
                                            etPicHQty.setText(String.valueOf(ordHQty));
                                            int pos = etPicHQty.getText().length();
                                            etPicHQty.setSelection(pos);
                                        }
                                    } else {
                                        showAlertDialog(mContext.getResources().getString(R.string.alert), mContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                                mContext.getResources().getString(R.string.ok), "", "", "");
                                        etPicHQty.setText("0");
                                    }
                                }
                            }

                        } else {
                            if (etPicHQty.getText().toString().contains(".")) {

                                etPicHQty.setText("");
                                etPicHQty.addTextChangedListener(this);
                                return;
                            }

                            if ((Integer.parseInt(ordHQty) != Integer.parseInt(etPicHQty.getText().toString())) || (Integer.parseInt(ordLQty) != Integer.parseInt(etPicLQty.getText().toString()))) {
                                cvReason.setEnabled(true);
                                cvReason.setBackground(getResources().getDrawable(R.drawable.background_true));
                                reasonSpinner.setEnabled(true);
                            } else {
                                cvReason.setEnabled(false);
                                cvReason.setBackground(getResources().getDrawable(R.drawable.background_false));
                                reasonSpinner.setEnabled(false);
                                reasonSpinner.setSelection(0);
                            }
                            if (etPicHQty.getText().toString().length() > 0) {
                                if (etPicLQty.getText().toString().length() > 0) {
                                    int pieceVal = Integer.parseInt(etPicLQty.getText().toString().trim());
                                    int caseValVs = Integer.parseInt(totalPcs) - pieceVal * (Integer.parseInt(LowerUpc));
                                    if (((Integer.parseInt(etPicHQty.getText().toString().trim()) * Integer.parseInt(HigherUpc)) <= caseValVs)) {

//                        if (!isNumberValid(etPicHQty.getText().toString())) {
//                            etPicHQty.setText("0");
//                        }else {
                                        if (Integer.parseInt(etPicHQty.getText().toString()) > Integer.parseInt(ordHQty)) {
                                            etPicHQty.setText(String.valueOf(ordHQty));
                                            int pos = etPicHQty.getText().length();
                                            etPicHQty.setSelection(pos);
                                        }
                                    } else {
//                                showAlertDialog(mContext.getResources().getString(R.string.alert), mContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
//                                        mContext.getResources().getString(R.string.ok), "", "", "");
                                        etPicHQty.setText("0");
                                    }
                                }
                            }
                        }
//
                    } catch (Exception ex) {
                        if (etPicLQty.getText().toString().equals("")) {
                            etPicLQty.setText("0");
                        }
                        if (etPicHQty.getText().toString().equals("")) {
                            etPicHQty.setText("0");
                        }
                    }
                }
            });

            etPicLQty.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {

                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {

                }

                @Override
                public void afterTextChanged(Editable s) {

                    try {
                        if (weighing_item.equals("Y")) {
                            if ((Double.parseDouble(ordHQty) != Double.parseDouble(etPicHQty.getText().toString())) || (Double.parseDouble(ordLQty) != Double.parseDouble(etPicLQty.getText().toString()))) {
                                cvReason.setEnabled(true);
                                cvReason.setBackground(getResources().getDrawable(R.drawable.background_true));
                                reasonSpinner.setEnabled(true);
                            } else {
                                cvReason.setEnabled(false);
                                cvReason.setBackground(getResources().getDrawable(R.drawable.background_false));
                                reasonSpinner.setEnabled(false);
                                reasonSpinner.setSelection(0);
                            }

                            if (etPicLQty.getText().toString().length() > 0) {
                                if (etPicHQty.getText().toString().length() > 0) {
                                    double caseVal = Double.parseDouble(etPicHQty.getText().toString().trim());
                                    double VsPieceVal = Double.parseDouble(totalPcs) - (caseVal * Integer.parseInt(HigherUpc));
                                    if (((Double.parseDouble(etPicLQty.getText().toString().trim()) * Double.parseDouble(LowerUpc)) <= VsPieceVal)) {

                                        if (Double.parseDouble(etPicLQty.getText().toString()) > Double.parseDouble(ordLQty)) {
                                            etPicLQty.setText(String.valueOf(ordLQty));
                                            int pos = etPicLQty.getText().length();
                                            etPicLQty.setSelection(pos);
                                        }
                                    } else {
//                                    showAlertDialog(mContext.getResources().getString(R.string.alert), mContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
//                                            mContext.getResources().getString(R.string.ok), "", "", "");
                                        etPicLQty.setText("0");
                                    }

                                }
                            }
                        }//////
                        else {
                            if (etPicLQty.getText().toString().contains(".")) {

                                etPicLQty.setText("");
                                etPicLQty.addTextChangedListener(this);
                                return;
                            }


                            if ((Integer.parseInt(ordHQty) != Integer.parseInt(etPicHQty.getText().toString())) || (Integer.parseInt(ordLQty) != Integer.parseInt(etPicLQty.getText().toString()))) {
                                cvReason.setEnabled(true);
                                cvReason.setBackground(getResources().getDrawable(R.drawable.background_true));
                                reasonSpinner.setEnabled(true);
                            } else {
                                cvReason.setEnabled(false);
                                cvReason.setBackground(getResources().getDrawable(R.drawable.background_false));
                                reasonSpinner.setEnabled(false);
                                reasonSpinner.setSelection(0);
                            }

                            if (etPicLQty.getText().toString().length() > 0) {
                                if (etPicHQty.getText().toString().length() > 0) {
                                    int caseVal = Integer.parseInt(etPicHQty.getText().toString().trim());
                                    int VsPieceVal = Integer.parseInt(totalPcs) - (caseVal * Integer.parseInt(HigherUpc));
                                    if (((Integer.parseInt(etPicLQty.getText().toString().trim()) * Integer.parseInt(LowerUpc)) <= VsPieceVal)) {

                                        if (Integer.parseInt(etPicLQty.getText().toString()) > Integer.parseInt(ordLQty)) {
                                            etPicLQty.setText(String.valueOf(ordLQty));
                                            int pos = etPicLQty.getText().length();
                                            etPicLQty.setSelection(pos);
                                        }
                                    } else {
                                        showAlertDialog(mContext.getResources().getString(R.string.alert), mContext.getResources().getString(R.string.entered_qty_is_greater_than_vanstock),
                                                mContext.getResources().getString(R.string.ok), "", "", "");
                                        etPicLQty.setText("0");
                                    }

                                }
                            }
                        }

                    } catch (Exception ex) {
                        if (etPicLQty.getText().toString().equals("")) {
                            etPicLQty.setText("0");
                        }
                        if (etPicHQty.getText().toString().equals("")) {
                            etPicHQty.setText("0");
                        }
                    }
                }
            });
            btConfirm.setOnClickListener(view -> {

                if (etPicLQty.getText().toString().equals("")) {
                    etPicLQty.setText("0");
                }
                if (etPicHQty.getText().toString().equals("")) {
                    etPicHQty.setText("0");
                }
                if (weighing_item.equals("Y")) {
                    double HQty = Double.parseDouble(ordHQty) * Double.parseDouble(HigherUpc);
                    double LQty = Double.parseDouble(ordLQty) * Double.parseDouble(LowerUpc);
                    double totalAddedQty = HQty + LQty;

                    if (Double.parseDouble(totalPcs) < totalAddedQty) {
                        if ((Double.parseDouble(ordHQty) != Double.parseDouble(etPicHQty.getText().toString())) || (Double.parseDouble(ordLQty) != Double.parseDouble(etPicLQty.getText().toString()))) {
                            if (reasonList.get(reasonSpinner.getSelectedItemPosition()).getId().equals("0")) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_reason), getResources().getString(R.string.ok), "", "", "");
                            } else {
                                listener.confirm(String.valueOf(etPicHQty.getText()), String.valueOf(etPicLQty.getText()), pos, reasonList.get(reasonSpinner.getSelectedItemPosition()).getId());
                                dismiss();
                            }
                        } else {
                            reasonSpinner.setSelection(0);
                            listener.confirm(String.valueOf(etPicHQty.getText()), String.valueOf(etPicLQty.getText()), pos, reasonList.get(reasonSpinner.getSelectedItemPosition()).getId());
                            dismiss();
                        }
                    } else {
                        if ((Double.parseDouble(ordHQty) != Double.parseDouble(etPicHQty.getText().toString())) || (Double.parseDouble(ordLQty) != Double.parseDouble(etPicLQty.getText().toString()))) {
                            if (reasonList.get(reasonSpinner.getSelectedItemPosition()).getId().equals("0")) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_reason), getResources().getString(R.string.ok), "", "", "");
                            } else {
                                listener.confirm(String.valueOf(etPicHQty.getText()), String.valueOf(etPicLQty.getText()), pos, reasonList.get(reasonSpinner.getSelectedItemPosition()).getId());
                                dismiss();
                            }
                        } else {
                            reasonSpinner.setSelection(0);
                            listener.confirm(String.valueOf(etPicHQty.getText()), String.valueOf(etPicLQty.getText()), pos, reasonList.get(reasonSpinner.getSelectedItemPosition()).getId());
                            dismiss();
                        }
                    }
                }///
                else {
                    int HQty = Integer.parseInt(ordHQty) * Integer.parseInt(HigherUpc);
                    int LQty = Integer.parseInt(ordLQty) * Integer.parseInt(LowerUpc);
                    int totalAddedQty = HQty + LQty;

                    if (Integer.parseInt(totalPcs) < totalAddedQty) {
                        if ((Integer.parseInt(ordHQty) != Integer.parseInt(etPicHQty.getText().toString())) || (Integer.parseInt(ordLQty) != Integer.parseInt(etPicLQty.getText().toString()))) {
                            if (reasonList.get(reasonSpinner.getSelectedItemPosition()).getId().equals("0")) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_reason), getResources().getString(R.string.ok), "", "", "");
                            } else {
                                listener.confirm(String.valueOf(etPicHQty.getText()), String.valueOf(etPicLQty.getText()), pos, reasonList.get(reasonSpinner.getSelectedItemPosition()).getId());
                                dismiss();
                            }
                        } else {
                            reasonSpinner.setSelection(0);
                            listener.confirm(String.valueOf(etPicHQty.getText()), String.valueOf(etPicLQty.getText()), pos, reasonList.get(reasonSpinner.getSelectedItemPosition()).getId());
                            dismiss();
                        }
                    } else {
                        if ((Integer.parseInt(ordHQty) != Integer.parseInt(etPicHQty.getText().toString())) || (Integer.parseInt(ordLQty) != Integer.parseInt(etPicLQty.getText().toString()))) {
                            if (reasonList.get(reasonSpinner.getSelectedItemPosition()).getId().equals("0")) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_reason), getResources().getString(R.string.ok), "", "", "");
                            } else {
                                listener.confirm(String.valueOf(etPicHQty.getText()), String.valueOf(etPicLQty.getText()), pos, reasonList.get(reasonSpinner.getSelectedItemPosition()).getId());
                                dismiss();
                            }
                        } else {
                            reasonSpinner.setSelection(0);
                            listener.confirm(String.valueOf(etPicHQty.getText()), String.valueOf(etPicLQty.getText()), pos, reasonList.get(reasonSpinner.getSelectedItemPosition()).getId());
                            dismiss();
                        }
                    }
                }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "","");
        }
    }
    public boolean isNumberValid(String number){

        if(weighing_item.equals("Y")) {
            return number.matches("^(?:-?\\d+(?:\\.\\d*)?)$");
        }
        else{
            return number.matches("^(?:(?:\\-{1})?\\d+(?:\\.{1}\\d+)?)$");
        }
    }

    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialogOld.Builder()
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
        if (String.valueOf(tag).equals("Confirm")) {
            dismiss();
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}