package com.product.sfa.customer.customeroperation.salesjob;

import android.Manifest;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.drawable.ColorDrawable;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Bundle;

import androidx.core.content.FileProvider;
import androidx.fragment.app.DialogFragment;

import android.os.Environment;
import android.os.Handler;
import android.provider.MediaStore;
import android.provider.Settings;
import android.text.Editable;
import android.text.InputType;
import android.text.TextWatcher;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.karumi.dexter.Dexter;
import com.karumi.dexter.MultiplePermissionsReport;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.multi.MultiplePermissionsListener;
import com.product.sfa.BuildConfig;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartReasonFragment.ReasonModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerAdapterUOM;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import static android.app.Activity.RESULT_OK;


public class NormalReturnFragment extends DialogFragment implements  CustomAlertDialogOld.OnAlertButtonClickListeners{

    Context mContext;
    View view;

    TextView tvHUom,tvLUom,tvPrdCode,tvPrdName,tvLiHUom, tvLiLUom, tvLiHQty, tvLiLQty, tvBalanceTotal,tvBalanceQTYtext,tvExcessQty;
    EditText etAdjHQty, etAdjLQty, etFinHQty, etFinLQty;
    Spinner spAdjHUom, spAdjLUom, spFinHUom, spFinLUom,spReason;
    TextView tvLiTotal,tvAdjTotal,tvFinalTotal,tvReqHQty, tvReqLQty, tvReqHUOM, tvReqLUom;
    RelativeLayout rl_reason,relAdjHigherUomParent, relAdjLowerUomParent,relFinHUomParent,relFinLUomParent;
    RelativeLayout rlAdjHMinus,rlAdjHPlus,rlAdjLPlus,rlAdjLMinus,rlFinHPlus,rlFinHMinus,rlFinLPlus,rlFinLMinus,rlAdjDetail;
    Button btnConfirm;
    int excextotalqty=0;
    ImageView ivAdjHPlus, ivAdjLPlus, ivAdjHMinus, ivAdjLMinus,ivImageReciept;
    ImageView ivLoadInHPlus, ivLoadInLPlus, ivLoadInHMinus, ivLoadInLMinus;
    ImageView ivCancel;
    String req_qty,ret_qty,PageName,reqHUomId,reqLUomId;
    LinearLayout liImageReceipt;

    ReturnListner listener;
    String prd_ID;
    String prd_Name;
    String prd_NameArabic;
    String prd_Code;
    String lid_ID;
    String LiHQty;
    String LiLQty;
    String LiHUomName;
    String LiLUomName;
    String LiHUomUpc;
    String LiLUomUpc;
    String LiHUom;
    String LiLUom;
    String Fresh_L_UOM;
    String lid_LowerQty;
    String Final_H_UOM;
    String Final_H_Qty;
    String Final_L_UOM;
    String Final_L_Qty;
    String Adj_H_UOM;
    String Adj_L_UOM;
    String lid_AdjHigherQty;
    String lid_AdjLowerQty;
    String LI_H_UOM;
    String LI_H_Qty;
    String LI_L_UOM;
    String LI_L_Qty,weighingItem;
    String reasonId;
    byte[] itemImg;

    String AdjHQty,AdjLQty ,AdjHUomName,AdjLUomName ,AdjHUomUpc, AdjLUomUpc,AdjHUom ,AdjLUom;

    String FinHQty, FinLQty, FinHUomName, FinLUomName, FinHUomUpc, FinLUomUpc, FinHUom, FinLUom,invoiceId;
    String pos, index, retLQty, retLUom;
    ReturnDetailsFragmentListener listener1;

    ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
    ArrayList<SpinnerDataModelUOM> spAdjHUomList = new ArrayList<>();
    ArrayList<SpinnerDataModelUOM> spAdjLUomList = new ArrayList<>();
    ArrayList<SpinnerDataModelUOM> spFinHUomList = new ArrayList<>();
    ArrayList<SpinnerDataModelUOM> spFinLUomList = new ArrayList<>();
    ArrayList<SpinnerDataModel> spReasonList = new ArrayList<>();

    Handler handler = new Handler();
    long last_text_edit_time = 0;
    long delay = 1000;
    boolean runOneTime = false;
    LanguageManager languageManager;
    SpinnerAdapterUOM spAdjHUomAdapter;
    SpinnerAdapterUOM spAdjLUomAdapter;
    SpinnerAdapterUOM spFinHUomAdapter;
    SpinnerAdapterUOM spFinLUomAdapter;
    SpinnerAdapter spReasonAdapter;

    boolean adjFlagH = false;
    boolean adjFlagL = false;
    boolean loadInFlagH = false;
    boolean loadInFlagL = false;
    boolean loadInHCalAutoFlag = false;
    boolean loadInLCalAutoFlag = false;
    boolean isEditing = false;
    String editTextFlag = "";
    private ArrayList<ReturnDataModel> return_List = new ArrayList<>();
    RelativeLayout rl_LPlus , rl_LMinus;
    String reqLQty,  reqLUom, inv_id;

    Bitmap chequeImageBitmap;
    private Boolean isImageSet;
    byte[] byteArray;

    public NormalReturnFragment() {

    }

    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        listener = (ReturnListner) context;
        listener1 = (ReturnDetailsFragmentListener) context;
        languageManager = new LanguageManager(mContext);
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
    public void onDismiss(@NonNull DialogInterface dialog) {
        super.onDismiss(dialog);
    }



    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        view = inflater.inflate(R.layout.fragment_normal_return, container, false);
        try {
            RouteItemsSelUOMTableAdapter.init(mContext);
            ReasonTableAdapter.init(mContext);
            getIntentData();
            cast(view);
            initData();
            if (PageName.equals("BR")) {
                if (LoginSharedPref.getRot_ScheduledRtnImg().equals("Y")) {
                    liImageReceipt.setVisibility(View.VISIBLE);
                } else if (LoginSharedPref.getRot_ScheduledRtnImg().equals("N")) {
                    liImageReceipt.setVisibility(View.GONE);
                }
            } else if (PageName.equals("GR")) {

                String value = LoginSharedPref.getGrImage();
//            String[] GrStatus = value.split("\\s*,\\s*");
                if (value.contains("SC")) {
                    liImageReceipt.setVisibility(View.VISIBLE);
                } else {
                    liImageReceipt.setVisibility(View.GONE);
                }
            }


            action();
            setSpinnerReason();
            //setSpinnerAdjHigherUom();
            //setSpinnerAdjLowerUom();
            //setSpinnerFinalHigherUom();
            //setSpinnerFinalLowerUom();
            isImageSet = false;
            if (weighingItem.equals("Y")) {
                etFinHQty.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
                etFinHQty.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
                etFinLQty.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
                etFinLQty.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
            } else {
                etFinHQty.setInputType(InputType.TYPE_CLASS_NUMBER);
                etFinHQty.setInputType(InputType.TYPE_CLASS_NUMBER);
                etFinLQty.setInputType(InputType.TYPE_CLASS_NUMBER);
                etFinLQty.setInputType(InputType.TYPE_CLASS_NUMBER);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");

        }

        return view;
    }


    private void setSpinnerReason() {
        try {

            int spPos = 0;
            spReasonList.clear();
            ArrayList<ReasonModel> location = ReasonTableAdapter.getAllReason("SRR");
            SpinnerDataModel dataModel = new SpinnerDataModel();
            dataModel.setId("0");
            dataModel.setName(getResources().getString(R.string.select_reasons));
            spReasonList.add(dataModel);
            for (int i = 0; i < location.size(); i++) {
                SpinnerDataModel data = new SpinnerDataModel();
                data.setId(location.get(i).getId());
                if (languageManager.getLang().equals("en"))
                    data.setName(location.get(i).getReason());
                else
                    data.setName(location.get(i).getArabicReason());
                data.setName(location.get(i).getReason());
                if (reasonId.equals(location.get(i).getId())) {
                    spPos = i + 1;
                }
                spReasonList.add(data);
            }
            spReasonAdapter = new SpinnerAdapter(getContext(), spReasonList);
            spReason.setAdapter(spReasonAdapter);
            spReason.setSelection(spPos);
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


    public interface NormalReturnFragmentListner {

        void Confirm (String Reason,String Pos);

    }

    private void action() {
        try {
            ivCancel.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    dismiss();
                }
            });


            btnConfirm.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (PageName.equals("GR")) {

                        String value = (LoginSharedPref.getGrImage());
                        String gr = (LoginSharedPref.getGRImage_Mandatory());
                        if (gr.contains("Y") && value.equals("SC")) {
                            if (chequeImageBitmap == null) {
                                showAlertDialog(getResources().getString(R.string.alert), "Image is Mandatory", getResources().getString(R.string.ok), "", "", "");
                            }

                        }

                    } else if (PageName.equals("BR")) {
                        String value1 = (LoginSharedPref.getGrImage());
                        String br = (LoginSharedPref.getBRImage_Mandatory());
                        if (br.contains("Y") && value1.equals("SC")) {
                            if (chequeImageBitmap == null) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.image_is_mandatory), getResources().getString(R.string.ok), "", "", "");
                            }

                        }

                    }
                    if (weighingItem.equals("Y")) {
                        if (isExcessDb()) {
                            if (spReasonList.get(spReason.getSelectedItemPosition()).getId().equals("0")) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_reason), getResources().getString(R.string.ok), "", "", "");
                            } else {
                                String finQty = String.valueOf(etFinHQty.getText());
                                String finLQty = String.valueOf(etFinLQty.getText());
//                      tvReqHQty.setText(finQty);
//                      tvReqLQty.setText(finLQty);
                                if (isImageSet) {
                                    Bitmap imageBitmap = chequeImageBitmap;
                                    ByteArrayOutputStream stream = new ByteArrayOutputStream();
                                    imageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
                                    byteArray = stream.toByteArray();
                                } else {
                                    byteArray = null;
                                }
                                if (byteArray == null) {
                                    if (itemImg != null) {
                                        byteArray = itemImg;
                                    }
                                }
                                listener1.confirm1(prd_ID, finQty, Integer.parseInt(pos), finLQty, byteArray, spReasonList.get(spReason.getSelectedItemPosition()).getId());
                                dismiss();
                            }
                        } else {
                            String finQty = String.valueOf(etFinHQty.getText());
                            String finLQty = String.valueOf(etFinLQty.getText());

                            if (isImageSet) {
                                Bitmap imageBitmap = chequeImageBitmap;
                                ByteArrayOutputStream stream = new ByteArrayOutputStream();
                                imageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
                                byteArray = stream.toByteArray();
                            } else {
                                byteArray = null;
                            }
                            if (byteArray == null) {
                                if (itemImg != null) {
                                    byteArray = itemImg;
                                }
                            }

                            listener1.confirm1(prd_ID, finQty, Integer.parseInt(pos), finLQty, byteArray, spReasonList.get(spReason.getSelectedItemPosition()).getId());
                            dismiss();
                        }
                    }///
                    else {
                        if (isExcess()) {
                            if (spReasonList.get(spReason.getSelectedItemPosition()).getId().equals("0")) {
                                showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_select_reason), getResources().getString(R.string.ok), "", "", "");
                            } else {
                                String finQty = String.valueOf(etFinHQty.getText());
                                String finLQty = String.valueOf(etFinLQty.getText());
//                      tvReqHQty.setText(finQty);
//                      tvReqLQty.setText(finLQty);
                                if (isImageSet) {
                                    Bitmap imageBitmap = chequeImageBitmap;
                                    ByteArrayOutputStream stream = new ByteArrayOutputStream();
                                    imageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
                                    byteArray = stream.toByteArray();
                                } else {
                                    byteArray = null;
                                }
                                if (byteArray == null) {
                                    if (itemImg != null) {
                                        byteArray = itemImg;
                                    }
                                }
                                listener1.confirm1(prd_ID, finQty, Integer.parseInt(pos), finLQty, byteArray, spReasonList.get(spReason.getSelectedItemPosition()).getId());
                                dismiss();
                            }
                        } else {
                            String finQty = String.valueOf(etFinHQty.getText());
                            String finLQty = String.valueOf(etFinLQty.getText());

                            if (isImageSet) {
                                Bitmap imageBitmap = chequeImageBitmap;
                                ByteArrayOutputStream stream = new ByteArrayOutputStream();
                                imageBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
                                byteArray = stream.toByteArray();
                            } else {
                                byteArray = null;
                            }
                            if (byteArray == null) {
                                if (itemImg != null) {
                                    byteArray = itemImg;
                                }
                            }

                            listener1.confirm1(prd_ID, finQty, Integer.parseInt(pos), finLQty, byteArray, spReasonList.get(spReason.getSelectedItemPosition()).getId());
                            dismiss();
                        }

                    }
                }
            });
            ivImageReciept.setOnClickListener(v -> {
                // showPictureDialog(isImageSet)
                AskPermission();
            });

            etFinHQty.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                @Override
                public void onFocusChange(View v, boolean hasFocus) {
                    if (hasFocus) {
                        etFinHQty.getText().clear();
                        isEditing = true;
                        runOneTime = true;
                        editTextFlag = "etLoadInHQty";
                    } else {
                        isEditing = false;
                        editTextFlag = "";
                        if (etFinHQty.getText().length() == 0) {
                            LI_H_Qty = "0";
                            etFinHQty.setText(LI_H_Qty);

                        }
                    }
                }
            });
            etFinHQty.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {

                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                    handler.removeCallbacks(input_finish_checker);
                }

                @Override
                public void afterTextChanged(Editable s) {
                    // if(runOneTime){
                    if (isEditing) {
                        String strText = s.toString().trim();
                        // if(strText.length() > 0){
                        ConfirmBtnToggle(false);
                        handler.postDelayed(input_finish_checker, delay);
                        //   }
                    }


                }

            });

            etFinLQty.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                @Override
                public void onFocusChange(View v, boolean hasFocus) {
                    if (hasFocus) {
                        etFinLQty.getText().clear();
                        isEditing = true;
                        runOneTime = true;
                        editTextFlag = "etLoadInLQty";
                    } else {
                        isEditing = false;
                        editTextFlag = "";
                        if (etFinLQty.getText().length() == 0) {
                            FinLQty = "0";
                            etFinLQty.setText(FinLQty);
                        }
                    }
                }
            });


            etFinLQty.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {

                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                    handler.removeCallbacks(input_finish_checker);
                }

                @Override
                public void afterTextChanged(Editable s) {
                    // if(runOneTime){
                    if (isEditing) {
                        ConfirmBtnToggle(false);
                        String strText = s.toString().trim();
                        // if(strText.length() > 0){
                        handler.postDelayed(input_finish_checker, delay);
                        //   }
                    }

                }
            });

            rlFinHPlus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    rlFinHPlus.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.anim_item));
                    etFinHQty.clearFocus();
                    if (etFinHQty.getText().length() > 0) {
                        if (weighingItem.equals("Y")) {
                            double val = Double.parseDouble(etFinHQty.getText().toString());
                            val = val + 1;


                            if (val > Double.parseDouble(req_qty)) {
                                if (inv_id != null && inv_id.equals("")) {
                                    etFinHQty.setText(String.valueOf(val));
                                } else {
                                    etFinHQty.setText(req_qty);
                                }
                            } else {
                                etFinHQty.setText(String.valueOf(val));
                            }
                            isEditing = false;
                            if (isExcessDb()) {
                                rl_reason.setVisibility(View.VISIBLE);
                            } else {
                                rl_reason.setVisibility(View.GONE);

                            }
                        }////
                        else {
                            int val = Integer.parseInt(etFinHQty.getText().toString());
                            val = val + 1;


                            if (val > Double.parseDouble(req_qty)) {
                                if (inv_id != null && inv_id.equals("")) {
                                    etFinHQty.setText(String.valueOf(val));
                                } else {
                                    etFinHQty.setText(req_qty);
                                }
                            } else {
                                etFinHQty.setText(String.valueOf(val));
                            }
                            isEditing = false;
                            if (isExcess()) {
                                rl_reason.setVisibility(View.VISIBLE);
                            } else {
                                rl_reason.setVisibility(View.GONE);

                            }
                        }


                        //  }
                    } else {
                        etFinHQty.setText(String.valueOf(0));
                    }

                }
            });

            rlFinLPlus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    rlFinLPlus.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.anim_item));
                    etFinLQty.clearFocus();
                    if (etFinLQty.getText().length() > 0) {
                        if (weighingItem.equals("Y")) {
                            double val = Double.parseDouble(etFinLQty.getText().toString());
                            val = val + 1;


                            if (val > Double.parseDouble(reqLQty)) {
                                if (inv_id != null && inv_id.equals("")) {
                                    etFinLQty.setText(String.valueOf(val));
                                } else {
                                    etFinLQty.setText(reqLQty);
                                }
                            } else {
                                etFinLQty.setText(String.valueOf(val));
                            }
                            if (isExcessDb()) {
                                rl_reason.setVisibility(View.VISIBLE);
                            } else {
                                rl_reason.setVisibility(View.GONE);

                            }

                            isEditing = false;
                        }///
                        else {
                            int val = Integer.parseInt(etFinLQty.getText().toString());
                            val = val + 1;


                            if (val > Double.parseDouble(reqLQty)) {
                                if (inv_id != null && inv_id.equals("")) {
                                    etFinLQty.setText(String.valueOf(val));
                                } else {
                                    etFinLQty.setText(reqLQty);
                                }
                            } else {
                                etFinLQty.setText(String.valueOf(val));
                            }
                            if (isExcess()) {
                                rl_reason.setVisibility(View.VISIBLE);
                            } else {
                                rl_reason.setVisibility(View.GONE);

                            }

                            isEditing = false;
                        }


                        //  }
                    } else {
                        etFinLQty.setText(String.valueOf(0));
                    }

                }
            });
            rlFinLMinus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    rlFinLMinus.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.anim_item));
                    etFinLQty.clearFocus();
                    if (etFinLQty.getText().length() > 0) {
                        if (weighingItem.equals("Y")) {
                            double val = Double.parseDouble(etFinLQty.getText().toString());
                            val = val - 1;
                            if (val < 0) {
                                etFinLQty.setText("0");
                            } else {
                                etFinLQty.setText(String.valueOf(val));
                            }
                            isEditing = false;

                            if (isExcessDb()) {
                                rl_reason.setVisibility(View.VISIBLE);
                            } else {
                                rl_reason.setVisibility(View.GONE);

                            }
                        } else {
                            int val = Integer.parseInt(etFinLQty.getText().toString());
                            val = val - 1;
                            if (val < 0) {
                                etFinLQty.setText("0");
                            } else {
                                etFinLQty.setText(String.valueOf(val));
                            }
                            isEditing = false;

                            if (isExcess()) {
                                rl_reason.setVisibility(View.VISIBLE);
                            } else {
                                rl_reason.setVisibility(View.GONE);

                            }
                        }

                    } else {
                        etFinLQty.setText(String.valueOf(0));
                    }

                }
            });

            rlFinHMinus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    rlFinHMinus.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.anim_item));
                    etFinHQty.clearFocus();
                    if (etFinHQty.getText().length() > 0) {
                        if (weighingItem.equals("Y")) {
                            double val = Double.parseDouble(etFinHQty.getText().toString());
                            val = val - 1;
                            if (val < 0) {
                                etFinHQty.setText("0");
                            } else {
                                etFinHQty.setText(String.valueOf(val));
                            }
                            isEditing = false;

                            if (isExcessDb()) {
                                rl_reason.setVisibility(View.VISIBLE);
                            } else {
                                rl_reason.setVisibility(View.GONE);

                            }
                        }///
                        else {
                            int val = Integer.parseInt(etFinHQty.getText().toString());
                            val = val - 1;
                            if (val < 0) {
                                etFinHQty.setText("0");
                            } else {
                                etFinHQty.setText(String.valueOf(val));
                            }
                            isEditing = false;

                            if (isExcess()) {
                                rl_reason.setVisibility(View.VISIBLE);
                            } else {
                                rl_reason.setVisibility(View.GONE);

                            }
                        }


                        //  }
                    } else {
                        etFinLQty.setText(String.valueOf(0));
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
    public Boolean isExcess() {

        int totalReqQty = 0;
        String batchUomUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(prd_ID, reqHUomId);
        String batchUomLUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(prd_ID, reqLUomId);
        totalReqQty = (Integer.parseInt(req_qty)) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(prd_ID,reqHUomId)) +
                Integer.parseInt(reqLQty) * Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(prd_ID, reqLUomId));
        int retHqty = Integer.parseInt(etFinHQty.getText().toString().trim());
        int retLqty = Integer.parseInt(etFinLQty.getText().toString().trim());
        int totalRtnQty = (retHqty) * Integer.parseInt(batchUomUpc)  + (retLqty) * Integer.parseInt(batchUomLUpc);

        if (totalReqQty < totalRtnQty) {
            return true;
        } else {
            return false;
        }

    }
    public Boolean isExcessDb() {

        double totalReqQty = 0.0;
        String batchUomUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(prd_ID, reqHUomId);
        String batchUomLUpc = RouteItemsSelUOMTableAdapter.getUomPrdUpc(prd_ID, reqLUomId);
        totalReqQty = (Double.parseDouble(req_qty)) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(prd_ID,reqHUomId)) +
                Double.parseDouble(reqLQty) * Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpc(prd_ID, reqLUomId));
        double retHqty = Double.parseDouble(etFinHQty.getText().toString().trim());
        double retLqty = Double.parseDouble(etFinLQty.getText().toString().trim());
        double totalRtnQty = (retHqty) * Double.parseDouble(batchUomUpc)  + (retLqty) * Double.parseDouble(batchUomLUpc);

        if (totalReqQty < totalRtnQty) {
            return true;
        } else {
            return false;
        }

    }


    private void initData() {
        try {
            tvPrdCode.setText(prd_Code);
            tvPrdName.setText(prd_Name);
            tvLiLQty.setText(reqLQty);
            tvReqHUOM.setText(FinHUom);
            tvReqLUom.setText(reqLUom);
            tvLiHQty.setText(req_qty);
            etFinHQty.setText(ret_qty);
            etFinLQty.setText(retLQty);

            if (itemImg != null) {
                Bitmap bitmap = BitmapFactory.decodeByteArray(itemImg, 0, itemImg.length);
                ivImageReciept.setImageBitmap(bitmap);
            }

            tvLUom.setText(reqLUom);
            tvHUom.setText(FinHUom);
            if (weighingItem.equals("Y")) {
                double retLQtyValue = Double.parseDouble(reqLQty);
                if (retLQtyValue >= 0) {
                    relFinLUomParent.setAlpha(1.0f);
                } else {
                    relFinLUomParent.setAlpha(0.0f);
                }

                uomList.clear();
                setupSpAdjUom();
                setupSpLoadInUom();
                if (isExcessDb()) {
                    rl_reason.setVisibility(View.VISIBLE);
                } else {
                    rl_reason.setVisibility(View.GONE);

                }
            } else {
                int retLQtyValue = Integer.parseInt(reqLQty);
                if (retLQtyValue >= 0) {
                    relFinLUomParent.setAlpha(1.0f);
                } else {
                    relFinLUomParent.setAlpha(0.0f);
                }

                uomList.clear();
                setupSpAdjUom();
                setupSpLoadInUom();
                if (isExcess()) {
                    rl_reason.setVisibility(View.VISIBLE);
                } else {
                    rl_reason.setVisibility(View.GONE);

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

    private void setupSpAdjUom() {
        try {
            spAdjHUomList.clear();
            spAdjHUomList.addAll(uomList);
            int pos = -1;
            for (int i = 0; i < uomList.size(); i++) {
                if (AdjHUom.equals(uomList.get(i).getUomID())) {
                    pos = i;
                }


            }
            spAdjHUomAdapter = new SpinnerAdapterUOM(mContext, spAdjHUomList);
            spAdjHUom.setAdapter(spAdjHUomAdapter);
            if (pos != -1) {
                spAdjHUom.setSelection(pos);
            }

            spAdjHUom.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                @Override
                public void onFocusChange(View v, boolean hasFocus) {
                    if (hasFocus) {
                        adjFlagH = true;
                        spAdjHUom.performClick();
                    } else {
                        adjFlagH = false;
                    }
                }
            });

            spAdjHUom.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {

                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                    if (!adjFlagH) {
                        etAdjHQty.setText(AdjHQty);
                    } else {
                        if (loadInHCalAutoFlag) {
                            etAdjHQty.setText(AdjHQty);
                            loadInHCalAutoFlag = false;
                        } else {
                            AdjHQty = "0";
                            AdjHUom = "0";
                            etAdjHQty.setText(AdjHQty);
                            AdjLQty = "0";
                            AdjLUom = "0";
                        }
                    }
                    AdjHUom = spAdjHUomList.get(position).getUomID();
                    if (weighingItem.equals("Y")) {
                        calculateAdjTotalDB();
                        calcuateBalanceQtyDB();
                    } else {
                        calculateAdjTotal();
                        calcuateBalanceQty();
                    }


                    //lowerUom
                    int pos = getAdjLUomList();
                    if (spAdjLUomList.size() == 0) {
                        AdjLQty = "0";
                        AdjLUom = "0";
                        etAdjLQty.setText(AdjLQty);
                        disableView(relAdjLowerUomParent);
                    } else {
                        enableView(relAdjLowerUomParent);
                    }
                    spAdjLUomAdapter = new SpinnerAdapterUOM(mContext, spAdjLUomList);
                    spAdjLUom.setAdapter(spAdjLUomAdapter);
                    if (pos != -1) {
                        spAdjLUom.setSelection(pos);
                    }
                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

                }
            });

            spAdjLUom.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                @Override
                public void onFocusChange(View v, boolean hasFocus) {
                    if (hasFocus) {
                        adjFlagL = true;
                        spAdjLUom.performClick();
                    } else {
                        adjFlagL = false;
                    }
                }
            });

            spAdjLUom.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                    if (adjFlagL) {
                        AdjLQty = "0";
                        etAdjLQty.setText(AdjLQty);

                    } else {
                        if (loadInLCalAutoFlag) {
                            etAdjLQty.setText(AdjLQty);
                            loadInLCalAutoFlag = false;
                        } else {
                            etAdjLQty.setText(AdjLQty);
                        }
                    }

                    AdjLUom = spAdjLUomList.get(position).getUomID();
                    if (weighingItem.equals("Y")) {
                        calculateAdjTotalDB();
                        calcuateBalanceQtyDB();
                    } else {
                        calculateAdjTotal();
                        calcuateBalanceQty();
                    }

                }

                @Override
                public void onNothingSelected(AdapterView<?> parent) {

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
    private void setupSpLoadInUom() {
        try {
            spFinHUomList.clear();
            spFinHUomList.addAll(uomList);
            int pos = -1;
            for (int i = 0; i < uomList.size(); i++) {
                if (FinHUom.equals(uomList.get(i).getUomID())) {
                    pos = i;
                }
            }
            spFinHUomAdapter = new SpinnerAdapterUOM(mContext, spFinHUomList);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");

        }
//        spFinHUom.setAdapter(spFinHUomAdapter);
//        if (pos != -1) {
//            spFinHUom.setSelection(pos);
//        }
//
//        spFinHUom.setOnTouchListener(new View.OnTouchListener() {
//            @Override
//            public boolean onTouch(View v, MotionEvent event) {
//                loadInHCalAutoFlag = false;
//                return false;
//            }
//        });
//
//        spFinHUom.setOnFocusChangeListener(new View.OnFocusChangeListener() {
//            @Override
//            public void onFocusChange(View v, boolean hasFocus) {
//                if (hasFocus) {
//                    loadInFlagH = true;
//                    spFinHUom.performClick();
//                } else {
//                    loadInFlagH = false;
//                }
//            }
//        });
//        spFinHUom.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
//            @Override
//            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
//
//                if (!loadInFlagH) {
//                    etFinHQty.setText(FinHQty);
//                } else {
//                    if (loadInHCalAutoFlag) {
//                        loadInHCalAutoFlag = false;
//                    } else {
//                        FinHQty = "0";
//                        FinHUom = "0";
//                        FinLQty = "0";
//                        FinLUom = "0";
//                        etFinHQty.setText(FinHQty);
//
//                    }
//
//                }
//
//                FinHUom = spFinHUomList.get(position).getUomID();
//                if(weighingItem.equals("Y")){
//                    calculateLoadInInputTotalDB();
//                    calcuateBalanceQtyDB();
//                }
//                else {
//                    calculateLoadInInputTotal();
//                    calcuateBalanceQty();
//                }
//
//
//                //lowerUom
//                int pos = getLoadInLUomList();
//                if (spFinLUomList.size() == 0) {
//                    FinLQty = "0";
//                    FinLUom = "0";
//                    etFinLQty.setText(FinLQty);
//                    disableView(relFinLUomParent);
//                } else {
//                    enableView(relFinLUomParent);
//                }
//
//                spFinLUomAdapter = new SpinnerAdapterUOM(mContext, spFinLUomList);
//                spFinLUom.setAdapter(spFinLUomAdapter);
//                if (loadInLCalAutoFlag) {
//                    if(weighingItem.equals("Y")){
//                        calculateLoadInLDataDB();
//                    }
//                    else {
//                        calculateLoadInLData();
//                    }
//                    loadInLCalAutoFlag = false;
//
//                } else {
//                    if (pos != -1) {
//                        spFinLUom.setSelection(pos);
//                    }
//                }
//            }
//
//            @Override
//            public void onNothingSelected(AdapterView<?> parent) {
//
//            }
//        });
//        spFinLUom.setOnFocusChangeListener(new View.OnFocusChangeListener() {
//            @Override
//            public void onFocusChange(View v, boolean hasFocus) {
//                if (hasFocus) {
//                    loadInFlagL = true;
//                    spFinLUom.performClick();
//                } else {
//                    loadInFlagL = false;
//                }
//            }
//        });
//        spFinLUom.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
//            @Override
//            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
//
//                if (loadInFlagL) {
//                    FinLQty = "0";
//                }
//                etFinLQty.setText(FinLQty);
//                FinLUom = spFinLUomList.get(position).getUomID();
//                if(weighingItem.equals("Y")){
//                    calculateLoadInInputTotalDB();
//                    calcuateBalanceQtyDB();
//                }
//                else {
//                    calculateLoadInInputTotal();
//                    calcuateBalanceQty();
//                }
//            }
//
//            @Override
//            public void onNothingSelected(AdapterView<?> parent) {
//
//            }
//        });

    }
    public String getUpc(String UomID) {
        String upc = "0";
        for (int i = 0; i < uomList.size(); i++) {
            if (UomID.equals(uomList.get(i).getUomID())) {
                upc = uomList.get(i).getUpc();
            }
        }
        return upc;
    }

    public int calculateSysTotal() {

        int systotal = 0;
        try {
            systotal = (Integer.parseInt(LiHQty) * Integer.parseInt(getUpc(LiHUom)));
            //+
            //(Integer.parseInt(LiLQty) * Integer.parseInt(getUpc(LiLUom)));

        } catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");

        }
        return systotal;
    }
    public double calculateSysTotalDB() {

        double systotal = 0;
        try {
            systotal = (Double.parseDouble(LiHQty) * Double.parseDouble(getUpc(LiHUom)));
            //+
            //(Double.parseDouble(LiLQty) * Double.parseDouble(getUpc(LiLUom)));

        } catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");

        }
        return systotal;
    }


    public int calcuateBalanceQty() {
        int balTotal = calculateSysTotal() - (calculateLoadInInputTotal() + calculateAdjTotal());

        //   tvBalanceTotal.setText("(" + balTotal + " Pc)");
        tvBalanceTotal.setText("(" + balTotal +  " "+RouteItemsSelUOMTableAdapter.getMinUom(prd_ID)+ ")");

        if(balTotal == 0){
            ConfirmBtnToggle(true);
        }else{
            ConfirmBtnToggle(false);
        }
        return balTotal;
    }
    public double calcuateBalanceQtyDB() {
        double balTotal = calculateSysTotalDB() - (calculateLoadInInputTotalDB() + calculateAdjTotalDB());

        //   tvBalanceTotal.setText("(" + balTotal + " Pc)");
        tvBalanceTotal.setText("(" + balTotal +  " "+RouteItemsSelUOMTableAdapter.getMinUom(prd_ID)+ ")");

        if(balTotal == 0){
            ConfirmBtnToggle(true);
        }else{
            ConfirmBtnToggle(false);
        }
        return balTotal;
    }

    private void ConfirmBtnToggle(boolean flag){
        if(flag){
            btnConfirm.setEnabled(true);
            btnConfirm.setAlpha(1f);
        }else{
            if (inv_id != null && inv_id.equals("")){
                btnConfirm.setEnabled(true);
                btnConfirm.setAlpha(1f);
            }else{
                btnConfirm.setEnabled(false);
                btnConfirm.setAlpha(0.5f);}
        }

    }
    public void calculateLoadInHData() {
        try {
            int loadInCurrentTotal = calculateSysTotal() - calculateAdjTotal();
            for (int i = 0; i < spFinHUomList.size(); i++) {
                if (loadInCurrentTotal / Integer.parseInt(spFinHUomList.get(i).getUpc()) != 0) {
                    FinHQty = String.valueOf(loadInCurrentTotal / Integer.parseInt(spFinHUomList.get(i).getUpc()));
                    FinHUom = spFinHUomList.get(i).getUomID();
                    loadInHCalAutoFlag = true;
                    loadInLCalAutoFlag = true;
                    etFinHQty.setText(FinHQty);
                    spFinHUom.setSelection(i);
                    break;
                } else {
                    if (loadInCurrentTotal == 0) {
                        FinHQty = String.valueOf(loadInCurrentTotal / Integer.parseInt(spFinHUomList.get(i).getUpc()));
                        FinHUom = "0";
                        etFinHQty.setText(FinHQty);
                        spFinHUom.setSelection(0);
                    }
                }
            }
            calculateLoadInLData();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");

        }
    }
    public void calculateLoadInHDataDB() {
        try {
            double loadInCurrentTotal = calculateSysTotalDB() - calculateAdjTotalDB();
            for (int i = 0; i < spFinHUomList.size(); i++) {
                if (loadInCurrentTotal / Double.parseDouble(spFinHUomList.get(i).getUpc()) != 0) {
                    FinHQty = String.valueOf(loadInCurrentTotal / Double.parseDouble(spFinHUomList.get(i).getUpc()));
                    FinHUom = spFinHUomList.get(i).getUomID();
                    loadInHCalAutoFlag = true;
                    loadInLCalAutoFlag = true;
                    etFinHQty.setText(FinHQty);
                    spFinHUom.setSelection(i);
                    break;
                } else {
                    if (loadInCurrentTotal == 0) {
                        FinHQty = String.valueOf(loadInCurrentTotal / Double.parseDouble(spFinHUomList.get(i).getUpc()));
                        FinHUom = "0";
                        etFinHQty.setText(FinHQty);
                        spFinHUom.setSelection(0);
                    }
                }
            }
            calculateLoadInLDataDB();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");

        }
    }


    public int calculateAdjTotal() {
        int AdjTotal = 0;
        try {
            if (spAdjLUomList.size() == 0) {
                AdjTotal = Integer.parseInt(spAdjHUomList.get(spAdjHUom.getSelectedItemPosition()).getUpc())
                        * Integer.parseInt(etAdjHQty.getText().toString().trim());

            } else {
                AdjTotal = Integer.parseInt(spAdjHUomList.get(spAdjHUom.getSelectedItemPosition()).getUpc())
                        * Integer.parseInt(etAdjHQty.getText().toString().trim()) +
                        Integer.parseInt(spAdjLUomList.get(spAdjLUom.getSelectedItemPosition()).getUpc()) *
                                Integer.parseInt(etAdjLQty.getText().toString().trim());

            }

        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");

        }

        // tvAdjTotal.setText("(" + AdjTotal + " Pc)");
        tvAdjTotal.setText("(" + AdjTotal +  " "+RouteItemsSelUOMTableAdapter.getMinUom(prd_ID)+ ")");

        return AdjTotal;


    }
    public double calculateAdjTotalDB() {
        double AdjTotal = 0;
        try {
            if (spAdjLUomList.size() == 0) {
                Log.d("adjqty",etAdjHQty.getText().toString());
                AdjTotal = Double.parseDouble(spAdjHUomList.get(spAdjHUom.getSelectedItemPosition()).getUpc())
                        * Double.parseDouble(etAdjHQty.getText().toString().trim());

            } else {
                AdjTotal = Double.parseDouble(spAdjHUomList.get(spAdjHUom.getSelectedItemPosition()).getUpc())
                        * Double.parseDouble(etAdjHQty.getText().toString().trim()) +
                        Double.parseDouble(spAdjLUomList.get(spAdjLUom.getSelectedItemPosition()).getUpc()) *
                                Double.parseDouble(etAdjLQty.getText().toString().trim());

            }

        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");

        }

        // tvAdjTotal.setText("(" + AdjTotal + " Pc)");
        tvAdjTotal.setText("(" + AdjTotal +  " "+RouteItemsSelUOMTableAdapter.getMinUom(prd_ID)+ ")");

        return AdjTotal;


    }


    public void calculateLoadInLData() {
        try {
            int loadInCurrentTotal = calculateSysTotal() - calculateAdjTotal();
            for (int i = 0; i < spFinLUomList.size(); i++) {

                int loadInBalance = loadInCurrentTotal - ((Integer.parseInt(spFinHUomList.get(spFinHUom.getSelectedItemPosition()).getUpc()) *
                        Integer.parseInt(etFinHQty.getText().toString().trim())));
                if (loadInBalance % Integer.parseInt(spFinLUomList.get(i).getUpc()) == 0) {
                    FinLQty = String.valueOf(loadInBalance / Integer.parseInt(spFinLUomList.get(i).getUpc()));
                    etFinLQty.setText(FinLQty);
                    FinLUom = spFinLUomList.get(i).getUomID();
                    spFinLUom.setSelection(i);
                    break;
                }

            }

            calculateLoadInInputTotal();
            calcuateBalanceQty();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");

        }
    }
    public void calculateLoadInLDataDB() {
        try {
            double loadInCurrentTotal = calculateSysTotal() - calculateAdjTotal();
            for (int i = 0; i < spFinLUomList.size(); i++) {

                double loadInBalance = loadInCurrentTotal - ((Double.parseDouble(spFinHUomList.get(spFinHUom.getSelectedItemPosition()).getUpc()) *
                        Double.parseDouble(etFinHQty.getText().toString().trim())));
                if (loadInBalance % Double.parseDouble(spFinLUomList.get(i).getUpc()) == 0) {
                    FinLQty = String.valueOf(loadInBalance / Double.parseDouble(spFinLUomList.get(i).getUpc()));
                    etFinLQty.setText(FinLQty);
                    FinLUom = spFinLUomList.get(i).getUomID();
                    spFinLUom.setSelection(i);
                    break;
                }

            }

            calculateLoadInInputTotalDB();
            calcuateBalanceQty();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");

        }
    }


    public int calculateLoadInInputTotal() {
        int Total = 0;
        try {
            if (spFinLUomList.size() == 0) {
                Total = Integer.parseInt(spFinHUomList.get(spFinHUom.getSelectedItemPosition()).getUpc())
                        * Integer.parseInt(etFinHQty.getText().toString().trim());

            } else {
                Total = Integer.parseInt(spFinHUomList.get(spFinHUom.getSelectedItemPosition()).getUpc())
                        * Integer.parseInt(etFinHQty.getText().toString().trim()) +
                        Integer.parseInt(spFinLUomList.get(spFinLUom.getSelectedItemPosition()).getUpc()) *
                                Integer.parseInt(etFinLQty.getText().toString().trim());

            }

        } catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");

        }
        //tvFinalTotal.setText("(" + Total + " Pc)");
        tvFinalTotal.setText("(" + Total + " "+RouteItemsSelUOMTableAdapter.getMinUom(prd_ID)+")");
        if(Integer.parseInt(LiHQty) <Total){
            String total = String.valueOf(Total - Integer.parseInt(LiHQty));
            try {
                excextotalqty=Integer.parseInt(total) ;
            }
            catch (Exception ex)
            {
                excextotalqty=1;
            }

            tvExcessQty.setText(R.string.Excess_Qty+ total);
        }
        else {
            tvExcessQty.setText(R.string.Excess_Qty_0);
            excextotalqty=0;
        }
        return Total;
    }
    public double calculateLoadInInputTotalDB() {
        double Total = 0;
        try {
            if (spFinLUomList.size() == 0) {
                Total = Double.parseDouble(spFinHUomList.get(spFinHUom.getSelectedItemPosition()).getUpc())
                        *  Double.parseDouble(etFinHQty.getText().toString().trim());

            } else {
                Total =  Double.parseDouble(spFinHUomList.get(spFinHUom.getSelectedItemPosition()).getUpc())
                        *  Double.parseDouble(etFinHQty.getText().toString().trim()) +
                        Double.parseDouble(spFinLUomList.get(spFinLUom.getSelectedItemPosition()).getUpc()) *
                                Double.parseDouble(etFinLQty.getText().toString().trim());

            }

        } catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getContext().getResources().getString(R.string.ok), "", "","");

        }
        //tvFinalTotal.setText("(" + Total + " Pc)");
        tvFinalTotal.setText("(" + Total + " "+RouteItemsSelUOMTableAdapter.getMinUom(prd_ID)+")");
        if(Double.parseDouble(LiHQty) <Total){
            String total = String.valueOf(Total - Double.parseDouble(LiHQty));
            tvExcessQty.setText(R.string.Excess_Qty+ total);
        }
        else {
            tvExcessQty.setText(R.string.Excess_Qty_0);
        }
        return Total;
    }
/*
    public int calculateLoadInTotal(int adjTotal) {
        int total = 0;

        try {
            int systotal = (Integer.parseInt(lid_HigherQty) * Integer.parseInt(getUpc(Fresh_H_UOM))) +
                    (Integer.parseInt(lid_LowerQty) * Integer.parseInt(getUpc(Fresh_L_UOM)));
            total = systotal - adjTotal;

        } catch (Exception e) {
        }
        tvFinalTotal.setText("(" + total + " Pc)");
        calcuateBalanceQty();

        return total;
    }

 */

    private void disableView(ViewGroup layout) {
        layout.setAlpha(0.7f);
        for (int i = 0; i < layout.getChildCount(); i++) {
            View child = layout.getChildAt(i);
            child.setEnabled(false);
            child.setClickable(false);
            if (child instanceof ViewGroup)
                disableView((ViewGroup) child);
        }
    }

    private void enableView(ViewGroup layout) {
        layout.setAlpha(1f);
        for (int i = 0; i < layout.getChildCount(); i++) {
            View child = layout.getChildAt(i);
            child.setEnabled(true);
            child.setClickable(true);
            if (child instanceof ViewGroup)
                enableView((ViewGroup) child);
        }
    }

    private void clearFocus() {
        etFinHQty.clearFocus();
        etFinLQty.clearFocus();
        etAdjLQty.clearFocus();
        etAdjHQty.clearFocus();
    }


    private void getIntentData() {

        prd_ID = getArguments().getString("prd_ID");
        prd_Name = getArguments().getString("prd_Name");
//        prd_NameArabic = getArguments().getString("prd_NameArabic");
        prd_Code = getArguments().getString("prd_Code");
        LiHQty = getArguments().getString("LiHQty");
        LiLQty = getArguments().getString("LiLQty");
        LiHUomName = getArguments().getString("LiHUomName");
        LiLUomName = getArguments().getString("LiLUomName");
        LiHUomUpc = getArguments().getString("LiHUomUpc");
        LiLUomUpc = getArguments().getString("LiLUomUpc");
        LiHUom = getArguments().getString("LiHUom");
        LiLUom = getArguments().getString("LiLUom");

        AdjHQty = getArguments().getString("AdjHQty");
        AdjLQty = getArguments().getString("AdjLQty");
        AdjHUomName = getArguments().getString("AdjHUomName");
        AdjLUomName = getArguments().getString("AdjLUomName");
        AdjHUomUpc = getArguments().getString("AdjHUomUpc");
        AdjLUomUpc = getArguments().getString("AdjLUomUpc");
        AdjHUom = getArguments().getString("AdjHUom");
        AdjLUom = getArguments().getString("AdjLUom");
        reasonId = getArguments().getString("reasonId");

        FinHQty = getArguments().getString("FinHQty");
        FinLQty = getArguments().getString("FinLQty");
        FinHUomName = getArguments().getString("FinHUomName");
        FinLUomName = getArguments().getString("FinLUomName");
        FinHUomUpc = getArguments().getString("FinHUomUpc");
        FinLUomUpc = getArguments().getString("FinLUomUpc");
        FinHUom = getArguments().getString("uom");
        FinLUom = getArguments().getString("FinLUom");


        index = getArguments().getString("index");
        pos = getArguments().getString("pos");
        weighingItem = getArguments().getString("WeighingItem");
        invoiceId = getArguments().getString("invoiceId");
        pos = getArguments().getString("pos");
        req_qty = getArguments().getString("req_qty");
        ret_qty= getArguments().getString("ret_qty");
        retLQty= getArguments().getString("retLQty");
        retLUom= getArguments().getString("retLUom");
        reqLQty= getArguments().getString("reqLQty");
        retLQty= getArguments().getString("retLQty");
        reqLUom= getArguments().getString("reqLUom");
        itemImg= getArguments().getByteArray("itemImg");
        inv_id= getArguments().getString("invoiceId");
        PageName= getArguments().getString("PageName");
        reqHUomId= getArguments().getString("reqHUomId");
        reqLUomId= getArguments().getString("reqLUomId");
        weighingItem= getArguments().getString("weighingItem");






    }


    private void cast(View view) {
        tvPrdCode = view.findViewById(R.id.tv_itmCode_delivery_detail_fragment);
        tvPrdName = view.findViewById(R.id.tv_item_name_delivery_detail_fragment);
        tvLiHUom = view.findViewById(R.id.tv_li_higher_uom_delivery_detail_fragment);
        tvLiLUom = view.findViewById(R.id.tv_li_lower_uom_delivery_detail_fragment);
        tvLiHQty = view.findViewById(R.id.tv_li_higher_qty_delivery_detail_fragment);
        tvLiLQty = view.findViewById(R.id.tv_li_lower_qty_delivery_detail_fragment);
        tvLiTotal = view.findViewById(R.id.tv_total_li_delivery_detail_fragment);
        spAdjHUom = view.findViewById(R.id.sp_higher_uom_adj_delivery_detail_fragment);
        spAdjLUom = view.findViewById(R.id.sp_adj_lower_delivery_detail_fragment);
        etAdjHQty = view.findViewById(R.id.et_adj_qty_delivery_detail_fragment);
        etAdjLQty = view.findViewById(R.id.et_adj_lower_qty_delivery_detail_fragment);
        // spFinHUom = view.findViewById(R.id.sp_fin_higher_delivery_detail_fragment);
        // spFinLUom = view.findViewById(R.id.sp_fin_lower_delivery_detail_fragment);
        etFinHQty = view.findViewById(R.id.et_fin_higher_qty_delivery_detail_fragment);
        etFinLQty = view.findViewById(R.id.et_fin_lower_delivery_detail_fragment);

        ivAdjHPlus = view.findViewById(R.id.iv_plus_delivery_detail_fragment);
        ivAdjLPlus = view.findViewById(R.id.iv_plus_adj_right_delivery_detail_fragment);
        ivAdjHMinus = view.findViewById(R.id.iv_minus_adj_delivery_detail_fragment);
        ivAdjLMinus = view.findViewById(R.id.iv_minus_lower_adj_delivery_detail_fragment);
        ivLoadInHPlus = view.findViewById(R.id.iv_plus_fin_delivery_detail_fragment);
        ivLoadInLPlus = view.findViewById(R.id.iv_final_plus_lower_delivery_detail_fragment);
        ivLoadInHMinus = view.findViewById(R.id.iv_minus_fin_delivery_detail_fragment);
        ivLoadInLMinus = view.findViewById(R.id.iv_minus_fin_lower_delivery_detail_fragment);

        tvAdjTotal = view.findViewById(R.id.tv_AdjTotal_delivery_detail_fragment);
        tvFinalTotal = view.findViewById(R.id.tv_final_qty_delivery_detail_fragment);
        rlAdjHPlus = view.findViewById(R.id.rl_adj_plus_higher_delivery_detail_fragment);
        rlAdjLPlus = view.findViewById(R.id.rl_adj_plus_lower_delivery_detail_fragment);
        rlAdjHMinus = view.findViewById(R.id.rl_adj_minus_higher_delivery_detail_fragment);
        rlAdjLMinus = view.findViewById(R.id.rl_adj_lower_minus_higher_delivery_detail_fragment);
        rlFinHPlus = view.findViewById(R.id.rl_fin_qty_plus_higher_delivery_detail_fragment);
        rlFinHMinus = view.findViewById(R.id.rl_fin_minus_higher_delivery_detail_fragment);
        rlFinLPlus = view.findViewById(R.id.rl_final_plus_lower_delivery_detail_fragment);
        rlFinLMinus = view.findViewById(R.id.rl_final_minus_lower_delivery_detail_fragment);
        relAdjHigherUomParent = view.findViewById(R.id.rl_parent_adj_higher_delivery_detail_fragment);
        relAdjLowerUomParent = view.findViewById(R.id.rl_parent_adj_lower_delivery_detail_fragment);
        relFinHUomParent = view.findViewById(R.id.rl_parent_final_higher_delivery_detail_fragment);
        relFinLUomParent = view.findViewById(R.id.rl_parent_final_lower_delivery_detail_fragment);
        tvBalanceTotal = view.findViewById(R.id.tv_balance_total_delivery_detail_fragment);
        tvBalanceQTYtext = view.findViewById(R.id.tv_total_bal_qty_delivery_detail_fragment);
        btnConfirm = view.findViewById(R.id.btn_confirm_delivery_detail_fragment);
        tvExcessQty = view.findViewById(R.id.tv_line_total_dispatch_detail);
        ivCancel = view.findViewById(R.id.iv_close_load_out_fragment);
        spReason = view.findViewById(R.id.sp_reason_dispatch);
        rlAdjDetail = view.findViewById(R.id.rl_adj_delivery_detail_fragment);
        tvHUom = view.findViewById(R.id.tv_fin_higher_return_detail_fragment);
        //  tvReqHQty = view.findViewById(R.id.tv_li_higher_qty_delivery_detail_fragment);
        tvReqHUOM = view.findViewById(R.id.tv_li_higher_uom_delivery_detail_fragment);
        //    tvReqLQty = view.findViewById(R.id.tv_li_lower_qty_delivery_detail_fragment);
        tvReqLUom = view.findViewById(R.id.tv_li_lower_uom_delivery_detail_fragment);
        tvLUom = view.findViewById(R.id.tv_fin_lower_return_detail_fragment);
        rl_LPlus = view.findViewById(R.id.rl_final_minus_lower_delivery_detail_fragment);
        rl_LMinus = view.findViewById(R.id.rl_final_plus_lower_delivery_detail_fragment);
        etFinLQty = view.findViewById(R.id.et_fin_lower_delivery_detail_fragment);

        ivImageReciept = view.findViewById(R.id.iv_add_receipt_ar_collection);
        liImageReceipt = view.findViewById(R.id.li_add_receipt);


        rl_reason= view.findViewById(R.id.rl_reason);
    }

    private void setSpinnerAdjHigherUom() {
        String[] sections = {"Case(96)","Outer(48)","Dozen(12)","Piece(1)"};
        for (int i = 0; i <4; i++) {
            SpinnerDataModelUOM model = new SpinnerDataModelUOM();
            model.setName(sections[i]);
            model.setId(String.valueOf(i));
            spAdjHUomList.add(model);
        }
        spAdjHUomAdapter = new SpinnerAdapterUOM(getContext(), spAdjHUomList);
        spAdjHUom.setAdapter(spAdjHUomAdapter);
    }

    private void setSpinnerAdjLowerUom() {
        String[] sections = {"Case(96)","Outer(48)","Dozen(12)","Piece(1)"};
        for (int i = 0; i <4; i++) {
            SpinnerDataModelUOM model = new SpinnerDataModelUOM();
            model.setName(sections[i]);
            model.setId(String.valueOf(i));
            spAdjLUomList.add(model);
        }
        spAdjLUomAdapter = new SpinnerAdapterUOM(getContext(), spAdjLUomList);
        spAdjLUom.setAdapter(spAdjLUomAdapter);
    }

    private void setSpinnerFinalHigherUom() {
        String[] sections = {"Case(96)","Outer(48)","Dozen(12)","Piece(1)"};
        for (int i = 0; i <4; i++) {
            SpinnerDataModelUOM model = new SpinnerDataModelUOM();
            model.setName(sections[i]);
            model.setId(String.valueOf(i));
            spFinHUomList.add(model);
        }
        spFinHUomAdapter = new SpinnerAdapterUOM(getContext(), spFinHUomList);
        spFinHUom.setAdapter(spFinHUomAdapter);
    }


    public int getAdjLUomList() {
        int pos = -1;
        spAdjLUomList.clear();
        int HUpc = (int) (Double.parseDouble(spAdjHUomList.get(spAdjHUom.getSelectedItemPosition()).getUpc()));

        for (int i = 0; i < uomList.size(); i++) {
            if ((int) (Double.parseDouble(uomList.get(i).getUpc())) < HUpc) {
                spAdjLUomList.add(uomList.get(i));
            }
        }
        for (int i = 0; i < spAdjLUomList.size(); i++) {
            if (spAdjLUomList.get(i).getUomID().equals(AdjLUom)) {
                pos = i;
            }
        }
        return pos;
    }

    private boolean qtyValidation() {
        if(weighingItem.equals("Y")){
            double cal = calculateSysTotalDB() - (calculateAdjTotalDB() + calculateLoadInInputTotalDB());
            if (cal == 0) {
                return true;
            } else {
                Toast.makeText(mContext, getString(R.string.Balance_Pc_quantity_must_be_zero), Toast.LENGTH_SHORT).show();

                return false;
            }
        }
        else {
            int cal = calculateSysTotal() - (calculateAdjTotal() + calculateLoadInInputTotal());
            if (cal == 0) {
                return true;
            } else {
                Toast.makeText(mContext, getString(R.string.Balance_Pc_quantity_must_be_zero), Toast.LENGTH_SHORT).show();

                return false;
            }
        }






    }

//    public int getLoadInLUomList() {
//        int pos = -1;
//        spFinLUomList.clear();
//        int HUpc = (int) (Double.parseDouble(spFinHUomList.get(spFinHUom.getSelectedItemPosition()).getUpc()));
//        for (int i = 0; i < uomList.size(); i++) {
//            if ((int) (Double.parseDouble(uomList.get(i).getUpc())) < HUpc) {
//                spFinLUomList.add(uomList.get(i));
//            }
//        }
//        for (int i = 0; i < spFinLUomList.size(); i++) {
//            if (spFinLUomList.get(i).getUomID().equals(FinLUom)) {
//                pos = i;
//            }
//        }
//        return pos;
//    }

    private Runnable input_finish_checker = new Runnable() {
        public void run() {
            if (System.currentTimeMillis() > (last_text_edit_time + delay - 500)) {
                if (editTextFlag != null) {  // Add a null check here
                    switch (editTextFlag) {
                        case "etAdjHQty": {
                            if (weighingItem.equals("Y")) {
                                if (etAdjHQty.getText().length() > 0) {
                                    double lowerTotalQty = 0;
                                    if (spAdjLUomList.size() != 0) {
                                        lowerTotalQty = Double.parseDouble(etAdjLQty.getText().toString().trim()) *
                                                Double.parseDouble(spAdjLUomList.get(spAdjLUom.getSelectedItemPosition()).getUpc());
                                    }

                                    double balanceTotal = calculateSysTotalDB() - lowerTotalQty;
                                    double balanceHTotal = balanceTotal / Double.parseDouble(spAdjHUomList.get(spAdjHUom.getSelectedItemPosition()).getUpc());
                                    if (Double.parseDouble(etAdjHQty.getText().toString().trim()) > balanceHTotal) {
                                        AdjHQty = String.valueOf(balanceHTotal);
                                        etAdjHQty.setText(AdjHQty);
                                    } else {
                                        AdjHQty = etAdjHQty.getText().toString().trim();
                                    }
                                } else {
                                    AdjHQty = "0";
                                    etAdjHQty.setText(AdjHQty);
                                }

                                calculateAdjTotalDB();
                                calculateLoadInHDataDB();
                                etAdjHQty.setSelection(etAdjHQty.getText().length());
                            }
                            else {
                                if (etAdjHQty.getText().length() > 0) {
                                    int lowerTotalQty = 0;
                                    if (spAdjLUomList.size() != 0) {
                                        lowerTotalQty = Integer.parseInt(etAdjLQty.getText().toString().trim()) *
                                                Integer.parseInt(spAdjLUomList.get(spAdjLUom.getSelectedItemPosition()).getUpc());
                                    }

                                    int balanceTotal = calculateSysTotal() - lowerTotalQty;
                                    int balanceHTotal = balanceTotal / Integer.parseInt(spAdjHUomList.get(spAdjHUom.getSelectedItemPosition()).getUpc());
                                    if (Integer.parseInt(etAdjHQty.getText().toString().trim()) > balanceHTotal) {
                                        AdjHQty = String.valueOf(balanceHTotal);
                                        etAdjHQty.setText(AdjHQty);
                                    } else {
                                        AdjHQty = etAdjHQty.getText().toString().trim();
                                    }
                                } else {
                                    AdjHQty = "0";
                                    etAdjHQty.setText(AdjHQty);
                                }

                                calculateAdjTotal();
                                calculateLoadInHData();
                                etAdjHQty.setSelection(etAdjHQty.getText().length());
                            }
                            break;
                        }
                        case "etAdjLQty": {
                            if (weighingItem.equals("Y")) {
                                if (etAdjLQty.getText().length() > 0) {
                                    double higherTotalQty = Double.parseDouble(etAdjHQty.getText().toString().trim()) *
                                            Double.parseDouble(spAdjHUomList.get(spAdjHUom.getSelectedItemPosition()).getUpc());
                                    double balanceTotal = calculateSysTotalDB() - higherTotalQty;
                                    double balanceLTotal = balanceTotal / Double.parseDouble(spAdjLUomList.get(spAdjLUom.getSelectedItemPosition()).getUpc());
                                    if (Double.parseDouble(etAdjLQty.getText().toString().trim()) > balanceLTotal) {
                                        AdjLQty = String.valueOf(balanceLTotal);
                                        etAdjLQty.setText(AdjLQty);
                                    } else {
                                        AdjLQty = etAdjLQty.getText().toString().trim();
                                    }
                                } else {
                                    AdjLQty = "0";
                                    etAdjLQty.setText(AdjLQty);
                                }

                                calculateAdjTotalDB();
                                calculateLoadInHDataDB();
                                etAdjLQty.setSelection(etAdjLQty.getText().length());
                            }
                            else {
                                if (etAdjLQty.getText().length() > 0) {
                                    int higherTotalQty = Integer.parseInt(etAdjHQty.getText().toString().trim()) *
                                            Integer.parseInt(spAdjHUomList.get(spAdjHUom.getSelectedItemPosition()).getUpc());
                                    int balanceTotal = calculateSysTotal() - higherTotalQty;
                                    int balanceLTotal = balanceTotal / Integer.parseInt(spAdjLUomList.get(spAdjLUom.getSelectedItemPosition()).getUpc());
                                    if (Integer.parseInt(etAdjLQty.getText().toString().trim()) > balanceLTotal) {
                                        AdjLQty = String.valueOf(balanceLTotal);
                                        etAdjLQty.setText(AdjLQty);
                                    } else {
                                        AdjLQty = etAdjLQty.getText().toString().trim();
                                    }
                                } else {
                                    AdjLQty = "0";
                                    etAdjLQty.setText(AdjLQty);
                                }

                                calculateAdjTotal();
                                calculateLoadInHData();
                                etAdjLQty.setSelection(etAdjLQty.getText().length());
                            }
                            break;
                        }
                        case "etLoadInHQty": {
                            if(etFinHQty.getText().toString().equals("")){
                                etFinHQty.setText("0");
                            }
                            else {
                                if (weighingItem.equals("Y")) {
                                    double val = Double.parseDouble(etFinHQty.getText().toString());

                                    if (val > Double.parseDouble(req_qty) || val < 0) {
                                        if (inv_id.equals("")) {
                                            etFinHQty.setText(String.valueOf(val));
                                        } else {
                                            etFinHQty.setText(req_qty);
                                        }

                                        if (isExcessDb()) {
                                            rl_reason.setVisibility(View.VISIBLE);
                                        } else {
                                            rl_reason.setVisibility(View.GONE);

                                        }
                                    } else {
                                        etFinHQty.setText(String.valueOf(val));
                                    }
                                }
                                else{
                                    int val = Integer.parseInt(etFinHQty.getText().toString());

                                    if (val > Double.parseDouble(req_qty) || val < 0) {
                                        if (inv_id.equals("")) {
                                            etFinHQty.setText(String.valueOf(val));
                                        } else {
                                            etFinHQty.setText(req_qty);
                                        }

                                        if (isExcess()) {
                                            rl_reason.setVisibility(View.VISIBLE);
                                        } else {
                                            rl_reason.setVisibility(View.GONE);

                                        }
                                    } else {
                                        etFinHQty.setText(String.valueOf(val));
                                    }
                                }
                                ConfirmBtnToggle(true);
                                etFinHQty.setSelection(etFinHQty.getText().length());
                                break;
                            }
                        }
//                        case "etLoadInLQty": {
//                            int val = Integer.parseInt(etFinLQty.getText().toString());
//
//                        if (val> Double.parseDouble(req_qty) || val<0 ) {
//                            if (inv_id.equals("") && inv_id != null){
//                                etFinHQty.setText(String.valueOf(val));
//
//                            }
//                            else {
//                                etFinHQty.setText(req_qty);
//                            }
//                        }
//                        else {
//                            etFinHQty.setText(String.valueOf(val));
//                        }
//                        ConfirmBtnToggle(true);
//                        break;
//                    }
                        case "etLoadInLQty": {
                            if(etFinLQty.getText().toString().equals("")){
                                etFinLQty.setText("0");
                            }else {

                                if (weighingItem.equals("Y")) {

                                    double val = Double.parseDouble(etFinLQty.getText().toString());

                                    if (val > Double.parseDouble(reqLQty) || val < 0) {
                                        if (inv_id.equals("")) {
                                            etFinLQty.setText(String.valueOf(val));
                                        } else {
                                            etFinLQty.setText(reqLQty);
                                        }

                                        if (isExcessDb()) {
                                            rl_reason.setVisibility(View.VISIBLE);
                                        } else {
                                            rl_reason.setVisibility(View.GONE);

                                        }
                                    } else {
                                        etFinLQty.setText(String.valueOf(val));
                                    }
                                }
                                else{
                                    int val = Integer.parseInt(etFinLQty.getText().toString());

                                    if (val > Double.parseDouble(reqLQty) || val < 0) {
                                        if (inv_id.equals("")) {
                                            etFinLQty.setText(String.valueOf(val));
                                        } else {
                                            etFinLQty.setText(reqLQty);
                                        }

                                        if (isExcess()) {
                                            rl_reason.setVisibility(View.VISIBLE);
                                        } else {
                                            rl_reason.setVisibility(View.GONE);

                                        }
                                    } else {
                                        etFinLQty.setText(String.valueOf(val));
                                    }
                                }
                                ConfirmBtnToggle(true);
                                etFinLQty.setSelection(etFinLQty.getText().length());
                                break;
                            }
                        }
                    }
                }
            }
        }
    };



    private void setSpinnerFinalLowerUom() {
        String[] sections = {"Case(96)","Outer(48)","Dozen(12)","Piece(1)"};
        for (int i = 0; i <4; i++) {
            SpinnerDataModelUOM model = new SpinnerDataModelUOM();
            model.setName(sections[i]);
            model.setId(String.valueOf(i));
            spFinLUomList.add(model);
        }
        spFinLUomAdapter = new SpinnerAdapterUOM(getContext(), spFinLUomList);
        spFinLUom.setAdapter(spFinLUomAdapter);
    }
    public interface ReturnDetailsFragmentListener {
        void OpenPopup(int pos);
        void confirm(String prd_ID, String adjHUom, String adjLUom, String adjHQty, String adjLQty, String LoadInHUom, String LoadInLUom, String LoadInHUomName, String LoadInLUomName, String LoadInHQty, String LoadInLQty, int pos, int index, String reasonId);
        void confirm1(String prd_ID,String finQty, int pos, String finLQty,byte[] byteArray,String reasonId);
    }
    private void AskPermission() {
        Dexter.withContext(mContext)
                .withPermissions(Manifest.permission.CAMERA, Manifest.permission.READ_MEDIA_IMAGES)
                .withListener(new MultiplePermissionsListener() {
                    @Override
                    public void onPermissionsChecked(MultiplePermissionsReport report) {
                        if (report.areAllPermissionsGranted()) {
                            showImagePickerOptions();
                        }
                        if (report.isAnyPermissionPermanentlyDenied()) {
                            //  showSettingsDialog();
                            openSettings();
                        }
                    }

                    @Override
                    public void onPermissionRationaleShouldBeShown(List<PermissionRequest> permissions,
                                                                   PermissionToken token) {
                        token.continuePermissionRequest();
                    }
                }).check();
    }
    private void showImagePickerOptions() {
        AlertDialog.Builder builder = new AlertDialog.Builder(mContext);
        builder.setTitle(getResources().getString(R.string.Choose));
        String[] options = {getResources().getString(R.string.Camera),getResources().getString(R.string.Gallery)};
        builder.setItems(options, (dialog, selection) -> {

            switch (selection) {
                case 0:
                    takeCameraImage();
                    break;
                case 1:
                    chooseImageFromGallery();
                    break;
            }
        });
        AlertDialog dialog = builder.create();
        dialog.show();
    }

    private void takeCameraImage() {
        Dexter.withContext(mContext)
                .withPermissions(Manifest.permission.CAMERA, Manifest.permission.READ_MEDIA_IMAGES)
                .withListener(new MultiplePermissionsListener() {
                    @Override
                    public void onPermissionsChecked(MultiplePermissionsReport report) {
                        if (report.areAllPermissionsGranted()) {
                            //  fileName = System.currentTimeMillis() + ".jpg";
//                            Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
//                            //  takePictureIntent.putExtra(MediaStore.EXTRA_OUTPUT, getCacheImagePath(fileName));
//                            if (takePictureIntent.resolveActivity(getPackageManager()) != null) {
//                                startActivityForResult(takePictureIntent, 101);
//                            }
                            dispatchTakePictureIntent();
                        }
                    }

                    @Override
                    public void onPermissionRationaleShouldBeShown(List<PermissionRequest> permissions,
                                                                   PermissionToken token) {
                        token.continuePermissionRequest();
                    }
                }).check();
    }
    private void dispatchTakePictureIntent() {
        Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
        // Ensure that there's a camera activity to handle the intent
        if (takePictureIntent.resolveActivity(mContext.getPackageManager()) != null) {
            // Create the File where the photo should go
            File photoFile = null;
            try {
                photoFile = createImageFile();
            } catch (IOException ex) {
                // Error occurred while creating the File
                Loggable.d("Image Capture exception:", "" + ex);
            }
            // Continue only if the File was successfully created
            if (photoFile != null) {
                Uri photoURI = FileProvider.getUriForFile(mContext,
                        BuildConfig.APPLICATION_ID + ".fileprovider",
                        photoFile);
                takePictureIntent.putExtra(MediaStore.EXTRA_OUTPUT, photoURI);
                startActivityForResult(takePictureIntent, 101);
            }
        }
    }
    String currentPhotoPath = "";
    private File createImageFile() throws IOException {
        // Create an image file name
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        // String imageFileName = "JPEG_" + timeStamp + "_";
        String imageFileName = "JPEG_";
        File storageDir = getActivity().getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        File image = File.createTempFile(
                imageFileName,  /* prefix */
                ".jpg",         /* suffix */
                storageDir      /* directory */
        );

        // Save a file: path for use with ACTION_VIEW intents
        currentPhotoPath = image.getAbsolutePath();
        return image;
    }
    private void openSettings() {
        Intent intent = new Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
        Uri uri = Uri.fromParts("package", mContext.getPackageName(), null);
        intent.setData(uri);
        startActivityForResult(intent, 101);
    }
    private void chooseImageFromGallery() {
        Dexter.withContext(mContext)
                .withPermissions(Manifest.permission.CAMERA, Manifest.permission.READ_MEDIA_IMAGES)
                .withListener(new MultiplePermissionsListener() {
                    @Override
                    public void onPermissionsChecked(MultiplePermissionsReport report) {
                        if (report.areAllPermissionsGranted()) {
                            Intent pickPhoto = new Intent(Intent.ACTION_PICK,
                                    MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
                            startActivityForResult(pickPhoto, 102);
                        }
                    }

                    @Override
                    public void onPermissionRationaleShouldBeShown(List<PermissionRequest> permissions,
                                                                   PermissionToken token) {
                        token.continuePermissionRequest();
                    }
                }).check();

    }
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        switch (requestCode) {
            case 101:
                if (resultCode == RESULT_OK) {
                    File imgFile = new File(currentPhotoPath);
                    if (imgFile.exists()) {
                        Bitmap myBitmap = BitmapFactory.decodeFile(imgFile.getAbsolutePath());
                        myBitmap = getResizedBitmap(myBitmap, 1024);
                        ExifInterface ei = null;
                        try {
                            ei = new ExifInterface(imgFile.getAbsolutePath());
                        } catch (IOException e) {
                            e.printStackTrace();
                        }
                        int orientation = ei.getAttributeInt(ExifInterface.TAG_ORIENTATION,
                                ExifInterface.ORIENTATION_UNDEFINED);

                        Bitmap rotatedBitmap = null;
                        switch(orientation) {

                            case ExifInterface.ORIENTATION_ROTATE_90:
                                rotatedBitmap = rotateImage(myBitmap, 90);
                                break;

                            case ExifInterface.ORIENTATION_ROTATE_180:
                                rotatedBitmap = rotateImage(myBitmap, 180);
                                break;

                            case ExifInterface.ORIENTATION_ROTATE_270:
                                rotatedBitmap = rotateImage(myBitmap, 270);
                                break;

                            case ExifInterface.ORIENTATION_NORMAL:
                            default:
                                rotatedBitmap = myBitmap;
                        }
//                myBitmap = rotateImage(myBitmap, 90);
//                ivChequePic.setImageBitmap(myBitmap);
//                chequeImageBitmap = myBitmap;
                        ivImageReciept.setImageBitmap(rotatedBitmap);
                        ivImageReciept.setVisibility(View.VISIBLE);
//                        ivDelete.setVisibility(View.VISIBLE);
//                        cvReceipt.setVisibility(View.GONE);
                        chequeImageBitmap = rotatedBitmap;
                        isImageSet = true;
                    }
                    Toast.makeText(mContext, getResources().getString(R.string.Image_Added), Toast.LENGTH_SHORT).show();
                } else {
                    setResultCancelled();
                }
                break;
            case 102:
                if (resultCode == RESULT_OK) {
                    if (data != null) {
                        Uri contentURI = data.getData();
                        try {
                            Bitmap bitmap = MediaStore.Images.Media.getBitmap(mContext.getContentResolver(), contentURI);
                            bitmap = getResizedBitmap(bitmap, 1024);
//                    bitmap = rotateImage(bitmap, 90);
                            // String path = saveImage(bitmap);
                            Toast.makeText(mContext, getResources().getString(R.string.Image_Added), Toast.LENGTH_SHORT).show();
                            ivImageReciept.setImageBitmap(bitmap);
                            ivImageReciept.setVisibility(View.VISIBLE);
//                            cvReceipt.setVisibility(View.GONE);
//                            ivDelete.setVisibility(View.VISIBLE);
                            chequeImageBitmap = bitmap;
                            isImageSet = true;

                        } catch (IOException e) {
                            e.printStackTrace();
                            Toast.makeText(mContext, getResources().getString(R.string.Failed_ar), Toast.LENGTH_SHORT).show();
                        }
                    }
                } else {
                    setResultCancelled();
                }
                break;
            default:
                setResultCancelled();
        }
    }
    public Bitmap getResizedBitmap(Bitmap image, int maxSize) {
        int width = image.getWidth();
        int height = image.getHeight();

        float bitmapRatio = (float) width / (float) height;
        if (bitmapRatio > 1) {
            width = maxSize;
            height = (int) (width / bitmapRatio);
        } else {
            height = maxSize;
            width = (int) (height * bitmapRatio);
        }
        return Bitmap.createScaledBitmap(image, width, height, true);
    }
    public static Bitmap rotateImage(Bitmap source, float angle) {
        Matrix matrix = new Matrix();
        matrix.postRotate(angle);
        return Bitmap.createBitmap(source, 0, 0, source.getWidth(), source.getHeight(),
                matrix, true);
    }
    private void setResultCancelled() {
        Intent intent = new Intent();
        getActivity().setResult(Activity.RESULT_CANCELED, intent);
    }

}