package com.product.sfa.merchandising.coolertracking;

import android.annotation.TargetApi;
import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.content.Context;

import android.content.DialogInterface;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.icu.text.SimpleDateFormat;
import android.os.Build;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;

import android.widget.RelativeLayout;
import android.widget.TextView;


import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;

import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerCoolerSurveyDataModel;
import com.toptoche.searchablespinnerlibrary.SearchableSpinner;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;

import java.util.Date;
import java.util.List;
import java.util.Locale;

import static java.util.Calendar.DAY_OF_MONTH;
import static java.util.Calendar.MONTH;
import static java.util.Calendar.YEAR;
import static java.util.Calendar.getInstance;

public class AssetUpdateAdapter extends RecyclerView.Adapter<AssetUpdateAdapter.CoolerViewHolder> implements CustomAlertDialog.OnAlertButtonClickListeners{

    List<CustomerCoolerSurveyDataModel> list;
    private Context context;
    Boolean runOneTime = false;
    Boolean isTextEdit = false;
    String fromPage;
    LanguageManager languageManager;


    public AssetUpdateAdapter(List<CustomerCoolerSurveyDataModel> list, Context context,String fromPage) {
        this.list = list;
        this.context = context;
        this.fromPage = fromPage;
        languageManager = new LanguageManager(context);

    }

    @Override
    public AssetUpdateAdapter.CoolerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.dynamic_survey, parent, false);
        return new CoolerViewHolder(view,new CustomTextWatcher());
    }

    @Override
    public void onBindViewHolder(AssetUpdateAdapter.@NonNull CoolerViewHolder holder, int position) {

        CustomerCoolerSurveyDataModel model = list.get(position);
        try {

            switch (model.getQType()) {
                case "TB": {
                    holder.relTb.setVisibility(View.VISIBLE);
                    if (languageManager.getLang().equals("en")) {
                        holder.tvTb.setText(model.getQuestion());
                    } else {
                        holder.tvTb.setText(model.getQuestionArabic());
                    }
                    if (model.getComments().equals("Y")) {
                        holder.cvTbRemark.setVisibility(View.VISIBLE);
                    } else {
                        holder.cvTbRemark.setVisibility(View.GONE);
                    }
                    if (model.getIsMandatory().equals("Y")) {
                        holder.tvTbMand.setVisibility(View.VISIBLE);
                    } else {
                        holder.tvTbMand.setVisibility(View.GONE);
                    }

                    holder.etTb.setText(model.getStrText());
                    holder.etTbRemark.setText(model.getStrComment());

                    holder.etTb.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                        @Override
                        public void onFocusChange(View view, boolean b) {
                            isTextEdit = b;
                            if (b) {
                                holder.textWatcher.updatePosition(position, "text");
                                holder.etTb.addTextChangedListener(holder.textWatcher);
                                runOneTime = true;

                            } else {
                                holder.etTb.removeTextChangedListener(holder.textWatcher);
                                runOneTime = false;

                            }

                        }

                    });

                    holder.etTbRemark.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                        @Override
                        public void onFocusChange(View view, boolean b) {
                            isTextEdit = b;
                            if (b) {
                                holder.textWatcher.updatePosition(position, "comment");
                                holder.etTbRemark.addTextChangedListener(holder.textWatcher);
                                runOneTime = true;

                            } else {
                                holder.etTbRemark.removeTextChangedListener(holder.textWatcher);
                                runOneTime = false;

                            }

                        }

                    });
                    if (fromPage.equals("ah") || fromPage.equals("ahHome")) {
                        holder.tvTbMand.setVisibility(View.GONE);
                        holder.etTb.setFocusable(false);
                        holder.etTbRemark.setFocusable(false);
                        if (model.getStrComment() == null) {
                            holder.cvTbRemark.setVisibility(View.GONE);
                        }
                    }
                }
                break;

                case "NTB": {
                    holder.relNtb.setVisibility(View.VISIBLE);
                    if (languageManager.getLang().equals("en")) {
                        holder.tvNtb.setText(model.getQuestion());
                    } else {
                        holder.tvNtb.setText(model.getQuestionArabic());
                    }
                    if (model.getComments().equals("Y")) {
                        holder.cvNtbRemark.setVisibility(View.VISIBLE);
                    } else {
                        holder.cvNtbRemark.setVisibility(View.GONE);
                    }
                    if (model.getIsMandatory().equals("Y")) {
                        holder.tvNtbMand.setVisibility(View.VISIBLE);
                    } else {
                        holder.tvNtbMand.setVisibility(View.GONE);
                    }
                    holder.etNtb.setText(model.getStrText());
                    holder.etNtbRemark.setText(model.getStrComment());

                    holder.etNtb.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                        @Override
                        public void onFocusChange(View view, boolean b) {
                            isTextEdit = b;
                            if (b) {
                                holder.textWatcher.updatePosition(position, "text");
                                holder.etNtb.addTextChangedListener(holder.textWatcher);
                                runOneTime = true;

                            } else {
                                holder.etNtb.removeTextChangedListener(holder.textWatcher);
                                runOneTime = false;

                            }

                        }

                    });

                    holder.etNtbRemark.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                        @Override
                        public void onFocusChange(View view, boolean b) {
                            isTextEdit = b;
                            if (b) {
                                holder.textWatcher.updatePosition(position, "comment");
                                holder.etNtbRemark.addTextChangedListener(holder.textWatcher);
                                runOneTime = true;

                            } else {
                                holder.etNtbRemark.removeTextChangedListener(holder.textWatcher);
                                runOneTime = false;

                            }

                        }

                    });

                    if (fromPage.equals("ah") || fromPage.equals("ahHome")) {
                        holder.tvNtbMand.setVisibility(View.GONE);
                        holder.etNtb.setFocusable(false);
                        holder.etNtbRemark.setFocusable(false);
                        if (model.getStrComment() == null) {
                            holder.cvNtbRemark.setVisibility(View.GONE);
                        }
                    }
                }
                break;

                case "D": {
                    holder.relDate.setVisibility(View.VISIBLE);
                    if (languageManager.getLang().equals("en")) {
                        holder.tvDate.setText(model.getQuestion());
                    } else {
                        holder.tvDate.setText(model.getQuestionArabic());
                    }
                    if (model.getComments().equals("Y")) {
                        holder.cvDateRemark.setVisibility(View.VISIBLE);
                    } else {
                        holder.cvDateRemark.setVisibility(View.GONE);
                    }
                    if (model.getIsMandatory().equals("Y")) {
                        holder.tvDateMand.setVisibility(View.VISIBLE);
                    } else {
                        holder.tvDateMand.setVisibility(View.GONE);
                    }
                    String parsedDate1 = "";
                    if (model.getStrText() != null) {
                        DateTimeModel model1 = new DateTimeModel();
                        model1.setValue(model.getStrText());
                        model1.setFromFormat(DateTimeModel.YYYYMMDD);
                        model1.setToFormat(DateTimeModel.DD_MMM_YYYY_2);
                        parsedDate1 = DateTimeUtils.parseTwoDateFormats(model1);
                    }
                    holder.tvSelectedDate.setText(parsedDate1);
                    holder.etDate.setText(model.getStrComment());

                    holder.cvDate.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View v) {
                            if (fromPage.equals("customerOperation")) {
                                holder.showDatePicker(holder.tvSelectedDate, context, list, position, model.getStrText(), languageManager);
                            }

                        }
                    });
                    holder.etDate.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                        @Override
                        public void onFocusChange(View view, boolean b) {
                            isTextEdit = b;
                            if (b) {
                                holder.textWatcher.updatePosition(position, "comment");
                                holder.etDate.addTextChangedListener(holder.textWatcher);
                                runOneTime = true;

                            } else {
                                holder.etDate.removeTextChangedListener(holder.textWatcher);
                                runOneTime = false;

                            }

                        }

                    });

                    if (fromPage.equals("ah") || fromPage.equals("ahHome")) {
                        holder.tvDateMand.setVisibility(View.GONE);
                        holder.etDate.setFocusable(false);
                        if (model.getStrComment() == null) {
                            holder.etDate.setVisibility(View.GONE);
                        }
                    }
                }
                break;

                case "MTB": {
                    holder.relMtb.setVisibility(View.VISIBLE);
                    if (languageManager.getLang().equals("en")) {
                        holder.tvMtb.setText(model.getQuestion());
                    } else {
                        holder.tvMtb.setText(model.getQuestionArabic());
                    }
                    if (model.getComments().equals("Y")) {
                        holder.cvMtbRemark.setVisibility(View.VISIBLE);
                    } else {
                        holder.cvMtbRemark.setVisibility(View.GONE);
                    }
                    if (model.getIsMandatory().equals("Y")) {
                        holder.tvMtbMand.setVisibility(View.VISIBLE);
                    } else {
                        holder.tvMtbMand.setVisibility(View.GONE);
                    }
                    holder.etMtb.setText(model.getStrText());
                    holder.etMtbRemark.setText(model.getStrComment());

                    holder.etMtb.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                        @Override
                        public void onFocusChange(View view, boolean b) {
                            isTextEdit = b;
                            if (b) {
                                holder.textWatcher.updatePosition(position, "text");
                                holder.etMtb.addTextChangedListener(holder.textWatcher);
                                runOneTime = true;

                            } else {
                                holder.etMtb.removeTextChangedListener(holder.textWatcher);
                                runOneTime = false;

                            }

                        }

                    });

                    holder.etMtbRemark.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                        @Override
                        public void onFocusChange(View view, boolean b) {
                            isTextEdit = b;
                            if (b) {
                                holder.textWatcher.updatePosition(position, "comment");
                                holder.etMtbRemark.addTextChangedListener(holder.textWatcher);
                                runOneTime = true;

                            } else {
                                holder.etMtbRemark.removeTextChangedListener(holder.textWatcher);
                                runOneTime = false;

                            }

                        }

                    });

                    if (fromPage.equals("ah") || fromPage.equals("ahHome")) {
                        holder.tvMtbMand.setVisibility(View.GONE);
                        holder.etMtb.setFocusable(false);
                        holder.etMtbRemark.setFocusable(false);
                        if (model.getStrComment() == null) {
                            holder.cvMtbRemark.setVisibility(View.GONE);
                        }
                    }
                }
                break;

                case "CB": {
                    holder.relCb.setVisibility(View.VISIBLE);
                    if (languageManager.getLang().equals("en")) {
                        holder.tvCb.setText(model.getQuestion());
                    } else {
                        holder.tvCb.setText(model.getQuestionArabic());
                    }
                    if (model.getComments().equals("Y")) {
                        holder.cvCbRemark.setVisibility(View.VISIBLE);
                    } else {
                        holder.cvCbRemark.setVisibility(View.GONE);
                    }
                    if (model.getIsMandatory().equals("Y")) {
                        holder.tvCbMand.setVisibility(View.VISIBLE);
                    } else {
                        holder.tvCbMand.setVisibility(View.GONE);
                    }
                    holder.etCbRemark.setText(model.getStrComment());
                    LinearLayoutManager layoutManager = new LinearLayoutManager(context, LinearLayoutManager.VERTICAL, false);
                    holder.rvCb.setLayoutManager(layoutManager);
                    CheckBoxAdapter checkBoxAdapter = new CheckBoxAdapter(context, model.getCheckBoxArrayLists(), fromPage);
                    holder.rvCb.setAdapter(checkBoxAdapter);
                    holder.etCbRemark.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                        @Override
                        public void onFocusChange(View view, boolean b) {
                            isTextEdit = b;
                            if (b) {
                                holder.textWatcher.updatePosition(position, "comment");
                                holder.etCbRemark.addTextChangedListener(holder.textWatcher);
                                runOneTime = true;

                            } else {
                                holder.etCbRemark.removeTextChangedListener(holder.textWatcher);
                                runOneTime = false;

                            }

                        }

                    });

                    if (fromPage.equals("ah") || fromPage.equals("ahHome")) {
                        holder.tvCbMand.setVisibility(View.GONE);
                        holder.etCbRemark.setFocusable(false);
                        if (model.getStrComment() == null) {
                            holder.cvCbRemark.setVisibility(View.GONE);
                        }
                    }


                }
                break;

                case "RB": {
                    holder.relRb.setVisibility(View.VISIBLE);
                    if (languageManager.getLang().equals("en")) {
                        holder.tvRb.setText(model.getQuestion());
                    } else {
                        holder.tvRb.setText(model.getQuestionArabic());
                    }
                    if (model.getComments().equals("Y")) {
                        holder.cvRbRemark.setVisibility(View.VISIBLE);
                    } else {
                        holder.cvRbRemark.setVisibility(View.GONE);
                    }
                    if (model.getIsMandatory().equals("Y")) {
                        holder.tvRbMand.setVisibility(View.VISIBLE);
                    } else {
                        holder.tvRbMand.setVisibility(View.GONE);
                    }
                    holder.etRbRemark.setText(model.getStrComment());
                    LinearLayoutManager layoutManager = new LinearLayoutManager(context, LinearLayoutManager.VERTICAL, false);
                    holder.rvRb.setLayoutManager(layoutManager);
                    RadioButtonAdapter radioButtonAdapter = new RadioButtonAdapter(context, model.getRadioButtonArrayLists(), fromPage);
                    holder.rvRb.setAdapter(radioButtonAdapter);

                    holder.etRbRemark.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                        @Override
                        public void onFocusChange(View view, boolean b) {
                            isTextEdit = b;
                            if (b) {
                                holder.textWatcher.updatePosition(position, "comment");
                                holder.etRbRemark.addTextChangedListener(holder.textWatcher);
                                runOneTime = true;

                            } else {
                                holder.etRbRemark.removeTextChangedListener(holder.textWatcher);
                                runOneTime = false;

                            }

                        }

                    });

                    if (fromPage.equals("ah") || fromPage.equals("ahHome")) {
                        holder.tvRbMand.setVisibility(View.GONE);
                        holder.etRbRemark.setFocusable(false);
                        if (model.getStrComment() == null) {
                            holder.cvRbRemark.setVisibility(View.GONE);
                        }
                    }
                }
                break;

                case "I": {
                    holder.relImg.setVisibility(View.VISIBLE);
                    if (languageManager.getLang().equals("en")) {
                        holder.tvImg.setText(model.getQuestion());
                    } else {
                        holder.tvImg.setText(model.getQuestionArabic());
                    }
                    if (model.getComments().equals("Y")) {
                        holder.cvImgRemark.setVisibility(View.VISIBLE);
                    } else {
                        holder.cvImgRemark.setVisibility(View.GONE);
                    }
                    if (model.getIsMandatory().equals("Y")) {
                        holder.tvImgMand.setVisibility(View.VISIBLE);
                    } else {
                        holder.tvImgMand.setVisibility(View.GONE);
                    }
                    holder.etImgRemark.setText(model.getStrComment());
                    holder.rvImg.setLayoutManager(new GridLayoutManager(context, 3));
                    CaptureImageAdaptor captureImageAdaptor = new CaptureImageAdaptor(model.getCaptureImageArrayLists(), context, position, fromPage);
                    holder.rvImg.setAdapter(captureImageAdaptor);
                    holder.etImgRemark.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                        @Override
                        public void onFocusChange(View view, boolean b) {
                            isTextEdit = b;
                            if (b) {
                                holder.textWatcher.updatePosition(position, "comment");
                                holder.etImgRemark.addTextChangedListener(holder.textWatcher);
                                runOneTime = true;

                            } else {
                                holder.etImgRemark.removeTextChangedListener(holder.textWatcher);
                                runOneTime = false;

                            }

                        }

                    });

                    if (fromPage.equals("ah") || fromPage.equals("ahHome")) {
                        holder.tvImgMand.setVisibility(View.GONE);
                        holder.etImgRemark.setFocusable(false);
                        if (model.getStrComment() == null) {
                            holder.cvImgRemark.setVisibility(View.GONE);
                        }
                    }
                }
                break;

                case "DD": {
                    holder.relDd.setVisibility(View.VISIBLE);
                    holder.spDd.setTitle(context.getResources().getString(R.string.Select_item));
                    holder.spDd.setPositiveButton(context.getResources().getString(R.string.cancel));

                    if (languageManager.getLang().equals("en")) {
                        holder.tvDd.setText(model.getQuestion());
                    } else {
                        holder.tvDd.setText(model.getQuestionArabic());
                    }
                    if (model.getComments().equals("Y")) {
                        holder.cvDdRemark.setVisibility(View.VISIBLE);
                    } else {
                        holder.cvDdRemark.setVisibility(View.GONE);
                    }
                    if (model.getIsMandatory().equals("Y")) {
                        holder.tvDdMand.setVisibility(View.VISIBLE);
                    } else {
                        holder.tvDdMand.setVisibility(View.GONE);
                    }
                    holder.etDdRemark.setText(model.getStrComment());
                    int spinnerpos = 0;
                    ArrayList<String> nameList = new ArrayList<>();
                    for (int i = 0; i < model.getSpinnerArrayLists().size(); i++) {
                        if (model.getSpinnerArrayLists().get(i).getSelected()) {
                            spinnerpos = i;
                        }
                        nameList.add(model.getSpinnerArrayLists().get(i).getName());
                    }
                    holder.spDd.setAdapter(new ArrayAdapter<>(context, android.R.layout.simple_spinner_dropdown_item, nameList));
                    holder.spDd.setSelection(spinnerpos);
                    holder.spDd.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                        @Override
                        public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                            String selectedItem = parent.getItemAtPosition(position).toString();
                            for (int i = 0; i < model.getSpinnerArrayLists().size(); i++) {
                                if (model.getSpinnerArrayLists().get(i).getName().equals(selectedItem)) {
                                    model.getSpinnerArrayLists().get(i).setSelected(true);
                                } else {
                                    model.getSpinnerArrayLists().get(i).setSelected(false);
                                }

                            }
                        }

                        @Override
                        public void onNothingSelected(AdapterView<?> parent) {

                        }
                    });
                    holder.etDdRemark.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                        @Override
                        public void onFocusChange(View view, boolean b) {
                            isTextEdit = b;
                            if (b) {
                                holder.textWatcher.updatePosition(position, "comment");
                                holder.etDdRemark.addTextChangedListener(holder.textWatcher);
                                runOneTime = true;

                            } else {
                                holder.etDdRemark.removeTextChangedListener(holder.textWatcher);
                                runOneTime = false;

                            }

                        }

                    });
                    if (fromPage.equals("ah") || fromPage.equals("ahHome")) {
                        holder.tvDdMand.setVisibility(View.GONE);
                        holder.tvDdAh.setVisibility(View.VISIBLE);
                        holder.spDd.setVisibility(View.GONE);
                        holder.tvDdAh.setText(nameList.get(spinnerpos));
                        holder.etDdRemark.setFocusable(false);
                        if (model.getStrComment() == null) {
                            holder.cvDdRemark.setVisibility(View.GONE);
                        }
                    }
                }
                break;
                default:
                    break;

            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(context.getResources().getString(R.string.alert), fullMessage, context.getResources().getString(R.string.ok), "", "");
        }


    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    public static class CoolerViewHolder extends RecyclerView.ViewHolder {

        public CustomTextWatcher textWatcher;

        RelativeLayout relTb;
        EditText etTb, etTbRemark;
        TextView tvTb;
        CardView cvTbRemark;

        RelativeLayout relNtb;
        EditText etNtb, etNtbRemark;
        TextView tvNtb;
        CardView cvNtbRemark;

        RelativeLayout relDate;
        TextView tvDate, tvSelectedDate;
        CardView cvDate, cvDateRemark;
        EditText etDate;

        RelativeLayout relMtb;
        EditText etMtb, etMtbRemark;
        TextView tvMtb;
        CardView cvMtbRemark;

        RelativeLayout relCb;
        TextView tvCb;
        RecyclerView rvCb;
        CardView cvCbRemark;
        EditText etCbRemark;

        RelativeLayout relRb;
        TextView tvRb;
        RecyclerView rvRb;
        CardView cvRbRemark;
        EditText etRbRemark;

        RelativeLayout relImg;
        TextView tvImg;
        RecyclerView rvImg;
        CardView cvImgRemark;
        EditText etImgRemark;

        RelativeLayout relDd;
        EditText etDdRemark;
        SearchableSpinner spDd;
        TextView tvDd,tvDdAh;
        CardView cvDdRemark;

        TextView tvDdMand,tvImgMand,tvRbMand,tvCbMand,tvMtbMand,tvDateMand,tvNtbMand,tvTbMand;


        public CoolerViewHolder(@NonNull View itemView,CustomTextWatcher textWatcher) {
            super(itemView);

            relTb = itemView.findViewById(R.id.rel_tb);
            etTb = itemView.findViewById(R.id.et_tb);
            cvTbRemark = itemView.findViewById(R.id.cv_tb_remark);
            etTbRemark = itemView.findViewById(R.id.et_tb_remark);
            tvTb = itemView.findViewById(R.id.tv_tb);
            tvTbMand = itemView.findViewById(R.id.tv_tbMand);

            relNtb = itemView.findViewById(R.id.rel_ntb);
            etNtb = itemView.findViewById(R.id.et_ntb);
            cvNtbRemark = itemView.findViewById(R.id.cv_ntb_remark);
            etNtbRemark = itemView.findViewById(R.id.et_ntb_remark);
            tvNtb = itemView.findViewById(R.id.tv_ntb);
            tvNtbMand = itemView.findViewById(R.id.tv_ntbMand);

            relDate = itemView.findViewById(R.id.rel_date);
            tvDate = itemView.findViewById(R.id.tv_date);
            tvDateMand = itemView.findViewById(R.id.tv_dateMand);
            cvDate = itemView.findViewById(R.id.cv_date);
            tvSelectedDate = itemView.findViewById(R.id.tv_date_surevey);
            cvDateRemark = itemView.findViewById(R.id.cv_date_remark);
            etDate = itemView.findViewById(R.id.et_date_remark);

            relMtb = itemView.findViewById(R.id.rel_mtb);
            etMtb = itemView.findViewById(R.id.et_mtb);
            cvMtbRemark = itemView.findViewById(R.id.cv_mtb_remark);
            etMtbRemark = itemView.findViewById(R.id.et_mtb_remark);
            tvMtb = itemView.findViewById(R.id.tv_mtb);
            tvMtbMand = itemView.findViewById(R.id.tv_mtbMand);


            relCb = itemView.findViewById(R.id.rel_cb);
            tvCb = itemView.findViewById(R.id.tv_cb);
            tvCbMand = itemView.findViewById(R.id.tv_cbMand);
            rvCb = itemView.findViewById(R.id.rv_cb);
            cvCbRemark = itemView.findViewById(R.id.cv_cb_remark);
            etCbRemark = itemView.findViewById(R.id.et_cb_remark);

            relRb = itemView.findViewById(R.id.rel_rb);
            tvRb = itemView.findViewById(R.id.tv_rb);
            tvRbMand = itemView.findViewById(R.id.tv_rbMand);
            rvRb = itemView.findViewById(R.id.rv_rb);
            cvRbRemark = itemView.findViewById(R.id.cv_rb_remark);
            etRbRemark = itemView.findViewById(R.id.et_rb_remark);

            relImg = itemView.findViewById(R.id.rel_img);
            tvImg = itemView.findViewById(R.id.tv_img);
            tvImgMand = itemView.findViewById(R.id.tv_imgMand);
            rvImg = itemView.findViewById(R.id.rv_img);
            cvImgRemark = itemView.findViewById(R.id.cv_img_remark);
            etImgRemark = itemView.findViewById(R.id.et_img_remark);

            relDd = itemView.findViewById(R.id.rel_dd);
            tvDd = itemView.findViewById(R.id.tv_dd);
            tvDdAh = itemView.findViewById(R.id.tv_dd_ah);
            tvDdMand = itemView.findViewById(R.id.tv_ddMand);
            spDd = itemView.findViewById(R.id.sp_dd);
            cvDdRemark = itemView.findViewById(R.id.cv_dd_remark);
            etDdRemark = itemView.findViewById(R.id.et_dd_remark);


            this.textWatcher = textWatcher;

        }
        private void changeLanguage(String langCode,Context context) {
            Locale locale = new Locale(langCode);
            Locale.setDefault(locale);
            Resources resources = context.getResources();
            Configuration configuration = resources.getConfiguration();
            configuration.locale = locale;
            configuration.setLayoutDirection(locale);
            resources.updateConfiguration(configuration, resources.getDisplayMetrics());
        }

        @TargetApi(Build.VERSION_CODES.N)
        private void showDatePicker(final TextView textView, Context context, List<CustomerCoolerSurveyDataModel> list, int position, String answer, LanguageManager languageManager) {
            changeLanguage("en",context);

            Calendar c = getInstance();
           if(answer != null) {
               SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DateTimeModel.DD_MMM_YYYY_2);
               try {
                   Date date = simpleDateFormat.parse(answer);
                   c.setTime(date);
               } catch (ParseException e) {
                   e.printStackTrace();
               }
           }

               final int mYear = c.get(YEAR);
               final int mMonth = c.get(MONTH);
               final int mDay = c.get(DAY_OF_MONTH);

            DatePickerDialog dialog = new DatePickerDialog(context,
                    AlertDialog.THEME_HOLO_LIGHT,
                    (view, year, monthOfYear, dayOfMonth) -> {
                        if (languageManager.getLang().equals("ar")) {
                            changeLanguage("ar",context);
                        }
                        String dateTime = String.format(Locale.US, "%d-%02d-%02d",
                                year, (monthOfYear + 1), dayOfMonth);
                        DateTimeModel model = new DateTimeModel();
                        model.setValue(dateTime);
                        model.setFromFormat(DateTimeModel.YYYY_MM_DD);
                        model.setToFormat(DateTimeModel.DD_MMM_YYYY_2);
                        String parsedDate = DateTimeUtils.parseTwoDateFormats(model);
                        textView.setText(parsedDate);

                        DateTimeModel model1 = new DateTimeModel();
                        model1.setValue(dateTime);
                        model1.setFromFormat(DateTimeModel.YYYY_MM_DD);
                        model1.setToFormat(DateTimeModel.YYYYMMDD);
                        String parsedDate1 = DateTimeUtils.parseTwoDateFormats(model1);
                        list.get(position).setStrText(parsedDate1);
                    }, mYear, mMonth, mDay);

            dialog.setOnCancelListener(new DialogInterface.OnCancelListener() {
                @Override
                public void onCancel(DialogInterface dialogInterface) {
                    if (languageManager.getLang().equals("ar")) {
                        changeLanguage("ar",context);
                    }
                }
            });
            dialog.show();
        }

    }

    public class CustomTextWatcher implements TextWatcher {

        private int position;
        private String Flag;


        public void updatePosition(int position,String flag) {
            this.position = position;
            this.Flag=flag;
        }

        @Override
        public void afterTextChanged(Editable s) {
            try {
                if (Flag.equals("text")) {
                    list.get(position).setStrText(s.toString());
                } else {
                    list.get(position).setStrComment(s.toString());
                }
            }
            catch (Exception ex) {
                StackTraceElement element = ex.getStackTrace()[0];
                String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
                String fullMessage = String.valueOf(ex) + "\n" + location;
                showAlertDialog(context.getResources().getString(R.string.alert), fullMessage, context.getResources().getString(R.string.ok), "", "");
            }
        }

        @Override
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        @Override
        public void onTextChanged(CharSequence s, int start, int before, int count) {
        }


    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(context)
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