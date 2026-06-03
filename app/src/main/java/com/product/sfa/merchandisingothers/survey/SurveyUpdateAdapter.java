package com.product.sfa.merchandisingothers.survey;

import android.annotation.TargetApi;
import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.content.Context;
import android.os.Build;
import android.text.Editable;
import android.text.Html;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;


import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.merchandising.coolertracking.CaptureAudioAdaptor;
import com.product.sfa.merchandising.coolertracking.CaptureImageAdaptor;
import com.product.sfa.merchandising.coolertracking.CaptureVideoAdaptor;
import com.product.sfa.merchandising.coolertracking.CheckBoxAdapter;
import com.product.sfa.merchandising.coolertracking.RadioButtonAdapter;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.model.CollectionReqDetailsDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerSurveyDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.CustomerSurveyDetailsDataModel;
import com.toptoche.searchablespinnerlibrary.SearchableSpinner;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.io.Serializable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import static java.util.Calendar.DAY_OF_MONTH;
import static java.util.Calendar.MONTH;
import static java.util.Calendar.YEAR;
import static java.util.Calendar.getInstance;

public class SurveyUpdateAdapter extends RecyclerView.Adapter<SurveyUpdateAdapter.SurveyViewHolder> implements Serializable {

    List<CustomerSurveyDataModel> item_list;
    List<CustomerSurveyDetailsDataModel> listDetailsData;
    private Context context;
    private String aeFlag="";
    Boolean runOneTime = false;
    Boolean isTextEdit = false;
    String fromPage;
    LanguageManager languageManager;
    public SurveyUpdateAdapter(List<CustomerSurveyDataModel> list,String aeFlag,List<CustomerSurveyDetailsDataModel> listDetailsData, Context context, String fromPage) {
        this.item_list = list;
        this.listDetailsData = listDetailsData;
        this.context = context;
        this.aeFlag=aeFlag;
        this.fromPage = fromPage;
        languageManager = new LanguageManager(context);

    }

    @Override
    public SurveyUpdateAdapter.SurveyViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.dynamic_survey, parent, false);
        return new SurveyViewHolder(view,new CustomTextWatcher());
    }

    @TargetApi(Build.VERSION_CODES.N)
    @RequiresApi(api = Build.VERSION_CODES.N)
    @Override
    public void onBindViewHolder(SurveyUpdateAdapter.@NonNull SurveyViewHolder holder, int position) {


        CustomerSurveyDataModel model = item_list.get(position);
        holder.relImg.setVisibility(View.GONE);
        holder.relRb.setVisibility(View.GONE);
        holder.relCb.setVisibility(View.GONE);
        holder.relMtb.setVisibility(View.GONE);
        holder.relDate.setVisibility(View.GONE);
        holder.relAudio.setVisibility(View.GONE);
        holder.relVideo.setVisibility(View.GONE);
        //CustomerSurveyDetailsDataModel modeldata = listDetailsData.get(position);
        switch (model.getTypeID()) {

            case "TB": {
                holder.relTb.setVisibility(View.VISIBLE);
                if(languageManager.getLang().equals("en")){
                    //holder.tvTb.setText(model.getQuestion());
                    String text="";
                    if (model.getMandQuestion().equals("Y")) {
                         text = "<font color=#4D4D4D>" + model.getQuestion() + "</font> <font color=#c90a0a>*</font>";
                    }
                    else
                    {
                        text = "<font color=#4D4D4D>" + model.getQuestion() + "</font>";
                    }

                    holder.tvTb.setText(Html.fromHtml(text,Html.FROM_HTML_MODE_LEGACY));
                }
                else{
                    //holder.tvTb.setText(model.getQuestion_Arabic());
                    String text="";
                    if (model.getMandQuestion().equals("Y")) {
                        text = "<font color=#4D4D4D>" + model.getQuestion_Arabic() + "</font> <font color=#c90a0a>*</font>";
                    }
                    else
                    {
                        text = "<font color=#4D4D4D>" + model.getQuestion_Arabic() + "</font>";
                    }
                    holder.tvTb.setText(Html.fromHtml(text,Html.FROM_HTML_MODE_LEGACY));
                }
                if (model.getComments().equals("Y")) {
                    holder.cvTbRemark.setVisibility(View.VISIBLE);
                    holder.ll_tb_comments.setVisibility(View.VISIBLE);
                    holder.tv_tb_com.setText(model.getCmdQstn());
                } else {
                    holder.cvTbRemark.setVisibility(View.GONE);
                    holder.ll_tb_comments.setVisibility(View.GONE);
                }
                if (model.getMandQuestion().equals("Y")) {
                    holder.tvTbMand.setVisibility(View.VISIBLE);
                } else {
                    holder.tvTbMand.setVisibility(View.GONE);
                }

                holder.etTb.setText(model.getStrText());
                holder.etTbRemark.setText(model.getStrComment());


                /*
                if(!holder.etTb.isFocused()){
                    holder.etTb.removeTextChangedListener(holder.textWatcher);
                }
                holder.etTb.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        //holder.etTb.getText().clear();
                    }
                });
                */
                holder.etTb.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                    @Override
                    public void onFocusChange(View view, boolean b) {
                        isTextEdit = b;
                        if (b){
                            holder.textWatcher.updatePosition(position,"text");
                            holder.etTb.addTextChangedListener(holder.textWatcher);
                            runOneTime = true;

                        }else {
                            holder.etTb.removeTextChangedListener(holder.textWatcher);
                            runOneTime = false;

                        }

                    }

                });

                holder.etTbRemark.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                    @Override
                    public void onFocusChange(View view, boolean b) {
                        isTextEdit = b;
                        if (b){
                            holder.textWatcher.updatePosition(position,"comment");
                            holder.etTbRemark.addTextChangedListener(holder.textWatcher);
                            runOneTime = true;

                        }else {
                            holder.etTbRemark.removeTextChangedListener(holder.textWatcher);
                            runOneTime = false;

                        }

                    }

                });
                if(fromPage.equals("ah") || fromPage.equals("ahHome") || fromPage.equals("surveyKpi") || fromPage.equals("kpi")){
                    holder.tvTbMand.setVisibility(View.GONE);
                    holder.etTb.setFocusable(false);
                    holder.etTbRemark.setFocusable(false);
                    if(model.getStrComment() == null){
                        holder.cvTbRemark.setVisibility(View.GONE);
                        holder.ll_tb_comments.setVisibility(View.GONE);
                    }
                }

            }
            break;

            case "NTB": {
                holder.relNtb.setVisibility(View.VISIBLE);
                if(languageManager.getLang().equals("en")){

                    //holder.tvNtb.setText(model.getQuestion());
                    String text="";
                    if (model.getMandQuestion().equals("Y")) {
                        text = "<font color=#4D4D4D>" + model.getQuestion() + "</font> <font color=#c90a0a>*</font>";
                    }
                    else
                    {
                        text = "<font color=#4D4D4D>" + model.getQuestion() + "</font>";
                    }
                    holder.tvNtb.setText(Html.fromHtml(text,Html.FROM_HTML_MODE_LEGACY));
                }

                else
                {
                    //holder.tvNtb.setText(model.getQuestion_Arabic());
                    String text="";
                    if (model.getMandQuestion().equals("Y")) {
                        text = "<font color=#4D4D4D>" + model.getQuestion_Arabic() + "</font> <font color=#c90a0a>*</font>";
                    }
                    else
                    {
                        text = "<font color=#4D4D4D>" + model.getQuestion_Arabic() + "</font>";
                    }
                    holder.tvNtb.setText(Html.fromHtml(text,Html.FROM_HTML_MODE_LEGACY));
                }
                if (model.getComments().equals("Y")) {
                    holder.cvNtbRemark.setVisibility(View.VISIBLE);
                    holder.ll_ntb_comments.setVisibility(View.VISIBLE);
                    holder.tv_ntb_com.setText(model.getCmdQstn());
                } else {
                    holder.cvNtbRemark.setVisibility(View.GONE);
                    holder.ll_ntb_comments.setVisibility(View.GONE);
                }
                if (model.getMandQuestion().equals("Y")) {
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
                        if (b){
                            holder.textWatcher.updatePosition(position,"text");
                            holder.etNtb.addTextChangedListener(holder.textWatcher);
                            runOneTime = true;

                        }else {
                            holder.etNtb.removeTextChangedListener(holder.textWatcher);
                            runOneTime = false;

                        }

                    }

                });

                holder.etNtbRemark.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                    @Override
                    public void onFocusChange(View view, boolean b) {
                        isTextEdit = b;
                        if (b){
                            holder.textWatcher.updatePosition(position,"comment");
                            holder.etNtbRemark.addTextChangedListener(holder.textWatcher);
                            runOneTime = true;

                        }else {
                            holder.etNtbRemark.removeTextChangedListener(holder.textWatcher);
                            runOneTime = false;

                        }

                    }

                });

                if(fromPage.equals("ah") || fromPage.equals("ahHome") || fromPage.equals("surveyKpi") || fromPage.equals("kpi")){
                    holder.tvNtbMand.setVisibility(View.GONE);
                    holder.etNtb.setFocusable(false);
                    holder.etNtbRemark.setFocusable(false);
                    if(model.getStrComment() == null ){
                        holder.cvNtbRemark.setVisibility(View.GONE);
                        holder.ll_ntb_comments.setVisibility(View.GONE);
                    }
                }
            }
            break;

            case "D": {
                holder.relDate.setVisibility(View.VISIBLE);
                if(languageManager.getLang().equals("en")){
                    //holder.tvDate.setText(model.getQuestion());
                    String text="";
                    if (model.getMandQuestion().equals("Y")) {
                        text = "<font color=#4D4D4D>" + model.getQuestion() + "</font> <font color=#c90a0a>*</font>";
                    }
                    else
                    {
                        text = "<font color=#4D4D4D>" + model.getQuestion() + "</font>";
                    }
                    holder.tvDate.setText(Html.fromHtml(text,Html.FROM_HTML_MODE_LEGACY));
                }
                else{
                    //holder.tvDate.setText(model.getQuestion_Arabic());
                    String text="";
                    if (model.getMandQuestion().equals("Y")) {
                        text = "<font color=#4D4D4D>" + model.getQuestion_Arabic() + "</font> <font color=#c90a0a>*</font>";
                    }
                    else
                    {
                        text = "<font color=#4D4D4D>" + model.getQuestion_Arabic() + "</font>";
                    }
                    holder.tvDate.setText(Html.fromHtml(text,Html.FROM_HTML_MODE_LEGACY));
                }
                if (model.getComments().equals("Y")) {
                    holder.cvDateRemark.setVisibility(View.VISIBLE);
                    holder.ll_date_comments.setVisibility(View.VISIBLE);
                    holder.tv_date_comm.setText(model.getCmdQstn());
                } else {
                    holder.cvDateRemark.setVisibility(View.GONE);
                    holder.ll_date_comments.setVisibility(View.GONE);
                }
                if (model.getMandQuestion().equals("Y")) {
                    holder.tvDateMand.setVisibility(View.VISIBLE);
                } else {
                    holder.tvDateMand.setVisibility(View.GONE);
                }
                String parsedDate1 = "";
                if(model.getStrText() != null) {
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
                        if(fromPage.equals("customerOperation")) {
                            holder.showDatePicker(holder.tvSelectedDate, context, item_list, position, model.getStrText());
                        }
                    }
                });


                holder.etDate.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                    @Override
                    public void onFocusChange(View view, boolean b) {
                        isTextEdit = b;
                        if (b){
                            holder.textWatcher.updatePosition(position,"comment");
                            holder.etDate.addTextChangedListener(holder.textWatcher);
                            runOneTime = true;

                        }else {
                            holder.etDate.removeTextChangedListener(holder.textWatcher);
                            runOneTime = false;

                        }

                    }

                });

                if(fromPage.equals("ah") || fromPage.equals("ahHome") || fromPage.equals("surveyKpi") || fromPage.equals("kpi")){
                    holder.tvDateMand.setVisibility(View.GONE);
                    holder.etDate.setFocusable(false);
                    if(model.getStrComment() == null){
                        holder.etDate.setVisibility(View.GONE);
                        holder.ll_date_comments.setVisibility(View.GONE);
                    }
                }
            }
            break;

            case "MTB": {
                holder.relMtb.setVisibility(View.VISIBLE);
                if(languageManager.getLang().equals("en")){
                    //holder.tvMtb.setText(model.getQuestion());
                    String text="";
                    if (model.getMandQuestion().equals("Y")) {
                        text = "<font color=#4D4D4D>" + model.getQuestion() + "</font> <font color=#c90a0a>*</font>";
                    }
                    else
                    {
                        text = "<font color=#4D4D4D>" + model.getQuestion() + "</font>";
                    }
                    holder.tvMtb.setText(Html.fromHtml(text,Html.FROM_HTML_MODE_LEGACY));
                }
                else{
                    //holder.tvMtb.setText(model.getQuestion_Arabic());
                    String text="";
                    if (model.getMandQuestion().equals("Y")) {
                        text = "<font color=#4D4D4D>" + model.getQuestion_Arabic() + "</font> <font color=#c90a0a>*</font>";
                    }
                    else
                    {
                        text = "<font color=#4D4D4D>" + model.getQuestion_Arabic() + "</font>";
                    }
                    holder.tvMtb.setText(Html.fromHtml(text,Html.FROM_HTML_MODE_LEGACY));
                }
                if (model.getComments().equals("Y")) {
                    holder.cvMtbRemark.setVisibility(View.VISIBLE);
                    holder.ll_mtb_comments.setVisibility(View.VISIBLE);
                } else {
                    holder.cvMtbRemark.setVisibility(View.GONE);
                    holder.ll_mtb_comments.setVisibility(View.GONE);
                }
                if (model.getMandQuestion().equals("Y")) {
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
                        if (b){
                            holder.textWatcher.updatePosition(position,"text");
                            holder.etMtb.addTextChangedListener(holder.textWatcher);
                            runOneTime = true;

                        }else {
                            holder.etMtb.removeTextChangedListener(holder.textWatcher);
                            runOneTime = false;

                        }

                    }

                });

                holder.etMtbRemark.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                    @Override
                    public void onFocusChange(View view, boolean b) {
                        isTextEdit = b;
                        if (b){
                            holder.textWatcher.updatePosition(position,"comment");
                            holder.etMtbRemark.addTextChangedListener(holder.textWatcher);
                            runOneTime = true;

                        }else {
                            holder.etMtbRemark.removeTextChangedListener(holder.textWatcher);
                            runOneTime = false;

                        }

                    }

                });
                if(fromPage.equals("ah") || fromPage.equals("ahHome") || fromPage.equals("surveyKpi") || fromPage.equals("kpi")){
                    holder.tvMtbMand.setVisibility(View.GONE);
                    holder.etMtb.setFocusable(false);
                    holder.etMtbRemark.setFocusable(false);
                    if(model.getStrComment() == null){
                        holder.cvMtbRemark.setVisibility(View.GONE);
                        holder.ll_mtb_comments.setVisibility(View.GONE);
                    }
                }
            }
            break;

            case "CB": {
                holder.relCb.setVisibility(View.VISIBLE);
                if(languageManager.getLang().equals("en")){
                    //holder.tvCb.setText(model.getQuestion());
                    String text="";
                    if (model.getMandQuestion().equals("Y")) {
                        text = "<font color=#4D4D4D>" + model.getQuestion() + "</font> <font color=#c90a0a>*</font>";
                    }
                    else
                    {
                        text = "<font color=#4D4D4D>" + model.getQuestion() + "</font>";
                    }
                    holder.tvCb.setText(Html.fromHtml(text,Html.FROM_HTML_MODE_LEGACY));
                }
                else{
                    //holder.tvCb.setText(model.getQuestion_Arabic());
                    String text="";
                    if (model.getMandQuestion().equals("Y")) {
                        text = "<font color=#4D4D4D>" + model.getQuestion_Arabic() + "</font> <font color=#c90a0a>*</font>";
                    }
                    else
                    {
                        text = "<font color=#4D4D4D>" + model.getQuestion_Arabic() + "</font>";
                    }
                    holder.tvCb.setText(Html.fromHtml(text,Html.FROM_HTML_MODE_LEGACY));
                }
                if (model.getComments().equals("Y")) {
                    holder.cvCbRemark.setVisibility(View.VISIBLE);
                    holder.ll_cb_comments.setVisibility(View.VISIBLE);
                    holder.tv_cb_com.setText(model.getCmdQstn());
                } else {
                    holder.cvCbRemark.setVisibility(View.GONE);
                    holder.ll_cb_comments.setVisibility(View.GONE);
                }
                if (model.getMandQuestion().equals("Y")) {
                    holder.tvCbMand.setVisibility(View.VISIBLE);
                } else {
                    holder.tvCbMand.setVisibility(View.GONE);
                }
                holder.etCbRemark.setText(model.getStrComment());
//                LinearLayoutManager layoutManager = new LinearLayoutManager(context, LinearLayoutManager.VERTICAL, false);
                GridLayoutManager layoutManager=new GridLayoutManager(context,2);
                holder.rvCb.setLayoutManager(layoutManager);
                CheckBoxAdapter checkBoxAdapter = new CheckBoxAdapter(context, model.getCheckBoxArrayLists(),fromPage);
                holder.rvCb.setAdapter(checkBoxAdapter);

                holder.etCbRemark.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                    @Override
                    public void onFocusChange(View view, boolean b) {
                        isTextEdit = b;
                        if (b){
                            holder.textWatcher.updatePosition(position,"comment");
                            holder.etCbRemark.addTextChangedListener(holder.textWatcher);
                            runOneTime = true;

                        }else {
                            holder.etCbRemark.removeTextChangedListener(holder.textWatcher);
                            runOneTime = false;

                        }

                    }

                });

                if(fromPage.equals("ah") || fromPage.equals("ahHome") || fromPage.equals("surveyKpi") || fromPage.equals("kpi")){
                    holder.tvCbMand.setVisibility(View.GONE);
                    holder.etCbRemark.setFocusable(false);
                    if(model.getStrComment() == null){
                        holder.cvCbRemark.setVisibility(View.GONE);
                        holder.ll_cb_comments.setVisibility(View.GONE);
                    }
                }

            }
            break;

            case "RB": {
                holder.relRb.setVisibility(View.VISIBLE);
                if(languageManager.getLang().equals("en")){
                    //holder.tvRb.setText(model.getQuestion());
                    String text="";
                    if (model.getMandQuestion().equals("Y")) {
                        text = "<font color=#4D4D4D>" + model.getQuestion() + "</font> <font color=#c90a0a>*</font>";
                    }
                    else
                    {
                        text = "<font color=#4D4D4D>" + model.getQuestion() + "</font>";
                    }
                    holder.tvRb.setText(Html.fromHtml(text,Html.FROM_HTML_MODE_LEGACY));
                    }
                else{
                    //holder.tvRb.setText(model.getQuestion_Arabic());
                    String text="";
                    if (model.getMandQuestion().equals("Y")) {
                        text = "<font color=#4D4D4D>" + model.getQuestion_Arabic() + "</font> <font color=#c90a0a>*</font>";
                    }
                    else
                    {
                        text = "<font color=#4D4D4D>" + model.getQuestion_Arabic() + "</font>";
                    }
                    holder.tvRb.setText(Html.fromHtml(text,Html.FROM_HTML_MODE_LEGACY));
                }
                if (model.getComments().equals("Y")) {
                    holder.cvRbRemark.setVisibility(View.VISIBLE);
                    holder.ll_rb_comments.setVisibility(View.VISIBLE);
                    holder.tv_rb_com.setText(model.getCmdQstn());
                } else {
                    holder.cvRbRemark.setVisibility(View.GONE);
                    holder.ll_rb_comments.setVisibility(View.GONE);
                }
                if (model.getMandQuestion().equals("Y")) {
                    holder.tvRbMand.setVisibility(View.VISIBLE);
                } else {
                    holder.tvRbMand.setVisibility(View.GONE);
                }
                holder.etRbRemark.setText(model.getStrComment());
//                LinearLayoutManager layoutManager = new LinearLayoutManager(context, LinearLayoutManager.VERTICAL, false);
               GridLayoutManager layoutManager=new GridLayoutManager(context,2);
                holder.rvRb.setLayoutManager(layoutManager);
                RadioButtonAdapter radioButtonAdapter = new RadioButtonAdapter(context, model.getRadioButtonArrayLists(),fromPage);
                holder.rvRb.setAdapter(radioButtonAdapter);

                holder.etRbRemark.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                    @Override
                    public void onFocusChange(View view, boolean b) {
                        isTextEdit = b;
                        if (b){
                            holder.textWatcher.updatePosition(position,"comment");
                            holder.etRbRemark.addTextChangedListener(holder.textWatcher);
                            runOneTime = true;

                        }else {
                            holder.etRbRemark.removeTextChangedListener(holder.textWatcher);
                            runOneTime = false;

                        }

                    }

                });

                if(fromPage.equals("ah") || fromPage.equals("ahHome") || fromPage.equals("surveyKpi") || fromPage.equals("kpi")){
                    holder.tvRbMand.setVisibility(View.GONE);
                    holder.etRbRemark.setFocusable(false);
                    if(model.getStrComment() == null){
                        holder.cvRbRemark.setVisibility(View.GONE);
                        holder.ll_rb_comments.setVisibility(View.GONE);
                    }
                }

            }
            break;

            case "I": {
                holder.relImg.setVisibility(View.VISIBLE);
                if(languageManager.getLang().equals("en")){
                    //holder.tvImg.setText(model.getQuestion());
                    String text="";
                    if (model.getMandQuestion().equals("Y")) {
                        text = "<font color=#4D4D4D>" + model.getQuestion() + "</font> <font color=#c90a0a>*</font>";
                    }
                    else
                    {
                        text = "<font color=#4D4D4D>" + model.getQuestion() + "</font>";
                    }
                    holder.tvImg.setText(Html.fromHtml(text,Html.FROM_HTML_MODE_LEGACY));
                }
                else{
                    //holder.tvImg.setText(model.getQuestion_Arabic());
                    String text="";
                    if (model.getMandQuestion().equals("Y")) {
                        text = "<font color=#4D4D4D>" + model.getQuestion_Arabic() + "</font> <font color=#c90a0a>*</font>";
                    }
                    else
                    {
                        text = "<font color=#4D4D4D>" + model.getQuestion_Arabic() + "</font>";
                    }
                    holder.tvImg.setText(Html.fromHtml(text,Html.FROM_HTML_MODE_LEGACY));
                }
                if (model.getComments().equals("Y")) {
                    holder.cvImgRemark.setVisibility(View.VISIBLE);
                    holder.ll_img_comments.setVisibility(View.VISIBLE);
                    holder.tv_img_com.setText(model.getCmdQstn());
                } else {
                    holder.cvImgRemark.setVisibility(View.GONE);
                    holder.ll_img_comments.setVisibility(View.GONE);
                }
                if (model.getMandQuestion().equals("Y")) {
                    holder.tvImgMand.setVisibility(View.VISIBLE);
                } else {
                    holder.tvImgMand.setVisibility(View.GONE);
                }
                holder.etImgRemark.setText(model.getStrComment());
                if (holder.rvImg.getAdapter() == null) {
                    holder.rvImg.setLayoutManager(new GridLayoutManager(context, 3));
                    holder.rvImg.setAdapter(new CaptureImageAdaptor(model.getCaptureImageArrayLists(), context, position, fromPage));
                } else {
                    // Optionally notify dataset if needed
                    holder.rvImg.getAdapter().notifyDataSetChanged();
                }
//                holder.rvImg.setLayoutManager(new GridLayoutManager(context, 3));
//                CaptureImageAdaptor captureImageAdaptor = new CaptureImageAdaptor(model.getCaptureImageArrayLists(),context,position,fromPage);
//                holder.rvImg.setAdapter(captureImageAdaptor);

                holder.etImgRemark.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                    @Override
                    public void onFocusChange(View view, boolean b) {
                        isTextEdit = b;
                        if (b){
                            holder.textWatcher.updatePosition(position,"comment");
                            holder.etImgRemark.addTextChangedListener(holder.textWatcher);
                            runOneTime = true;

                        }else {
                            holder.etImgRemark.removeTextChangedListener(holder.textWatcher);
                            runOneTime = false;

                        }

                    }

                });

                if(fromPage.equals("ah") || fromPage.equals("ahHome") || fromPage.equals("surveyKpi") || fromPage.equals("kpi")) {
                    holder.tvImgMand.setVisibility(View.GONE);
                    holder.etImgRemark.setFocusable(false);
                    if(model.getStrComment() == null){
                        holder.cvImgRemark.setVisibility(View.GONE);
                        holder.ll_img_comments.setVisibility(View.GONE);
                    }
                }

            }
            break;
            case "V": {
                holder.relVideo.setVisibility(View.VISIBLE);
                if(languageManager.getLang().equals("en")){
                    //holder.tvImg.setText(model.getQuestion());
                    String text="";
                    if (model.getMandQuestion().equals("Y")) {
                        text = "<font color=#4D4D4D>" + model.getQuestion() + "</font> <font color=#c90a0a>*</font>";
                    }
                    else
                    {
                        text = "<font color=#4D4D4D>" + model.getQuestion() + "</font>";
                    }
                    holder.tvVideo.setText(Html.fromHtml(text,Html.FROM_HTML_MODE_LEGACY));
                }
                else{
                    //holder.tvImg.setText(model.getQuestion_Arabic());
                    String text="";
                    if (model.getMandQuestion().equals("Y")) {
                        text = "<font color=#4D4D4D>" + model.getQuestion_Arabic() + "</font> <font color=#c90a0a>*</font>";
                    }
                    else
                    {
                        text = "<font color=#4D4D4D>" + model.getQuestion_Arabic() + "</font>";
                    }
                    holder.tvVideo.setText(Html.fromHtml(text,Html.FROM_HTML_MODE_LEGACY));
                }
                if (model.getComments().equals("Y")) {
                    holder.cvVideoRemark.setVisibility(View.VISIBLE);
                    holder.ll_Video_comments.setVisibility(View.VISIBLE);
                    holder.tv_Video_com.setText(model.getCmdQstn());
                } else {
                    holder.cvVideoRemark.setVisibility(View.GONE);
                    holder.ll_Video_comments.setVisibility(View.GONE);
                }
                if (model.getMandQuestion().equals("Y")) {
                    holder.tvVideoMand.setVisibility(View.VISIBLE);
                } else {
                    holder.tvVideoMand.setVisibility(View.GONE);
                }
                holder.etVideoRemark.setText(model.getStrComment());
                if (holder.rvVideo.getAdapter() == null) {
                    holder.rvVideo.setLayoutManager(new GridLayoutManager(context, 3));
                    holder.rvVideo.setAdapter(new CaptureVideoAdaptor(model.getCaptureVideoArrayLists(), context, position, fromPage));
                } else {
                    // Optionally notify dataset if needed
                    holder.rvVideo.getAdapter().notifyDataSetChanged();
                }
//                holder.rvVideo.setLayoutManager(new GridLayoutManager(context, 3));
//                CaptureVideoAdaptor captureVideoAdaptor = new CaptureVideoAdaptor(model.getCaptureVideoArrayLists(),context,position,fromPage);
//                holder.rvVideo.setAdapter(captureVideoAdaptor);

                holder.etVideoRemark.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                    @Override
                    public void onFocusChange(View view, boolean b) {
                        isTextEdit = b;
                        if (b){
                            holder.textWatcher.updatePosition(position,"comment");
                            holder.etVideoRemark.addTextChangedListener(holder.textWatcher);
                            runOneTime = true;

                        }else {
                            holder.etVideoRemark.removeTextChangedListener(holder.textWatcher);
                            runOneTime = false;

                        }

                    }

                });

                if(fromPage.equals("ah") || fromPage.equals("ahHome") || fromPage.equals("surveyKpi") || fromPage.equals("kpi")) {
                    holder.tvVideoMand.setVisibility(View.GONE);
                    holder.etVideoRemark.setFocusable(false);
                    if(model.getStrComment() == null){
                        holder.cvVideoRemark.setVisibility(View.GONE);
                        holder.ll_Video_comments.setVisibility(View.GONE);
                    }
                }

            }
            break;

            case "A": {
                holder.relAudio.setVisibility(View.VISIBLE);
                if(languageManager.getLang().equals("en")){
                    //holder.tvImg.setText(model.getQuestion());
                    String text="";
                    if (model.getMandQuestion().equals("Y")) {
                        text = "<font color=#4D4D4D>" + model.getQuestion() + "</font> <font color=#c90a0a>*</font>";
                    }
                    else
                    {
                        text = "<font color=#4D4D4D>" + model.getQuestion() + "</font>";
                    }
                    holder.tvAudio.setText(Html.fromHtml(text,Html.FROM_HTML_MODE_LEGACY));
                }
                else{
                    //holder.tvImg.setText(model.getQuestion_Arabic());
                    String text="";
                    if (model.getMandQuestion().equals("Y")) {
                        text = "<font color=#4D4D4D>" + model.getQuestion_Arabic() + "</font> <font color=#c90a0a>*</font>";
                    }
                    else
                    {
                        text = "<font color=#4D4D4D>" + model.getQuestion_Arabic() + "</font>";
                    }
                    holder.tvAudio.setText(Html.fromHtml(text,Html.FROM_HTML_MODE_LEGACY));
                }
                if (model.getComments().equals("Y")) {
                    holder.cvAudioRemark.setVisibility(View.VISIBLE);
                    holder.ll_Audio_comments.setVisibility(View.VISIBLE);
                    holder.tv_Audio_com.setText(model.getCmdQstn());
                } else {
                    holder.cvAudioRemark.setVisibility(View.GONE);
                    holder.ll_Audio_comments.setVisibility(View.GONE);
                }
                if (model.getMandQuestion().equals("Y")) {
                    holder.tvAudioMand.setVisibility(View.VISIBLE);
                } else {
                    holder.tvAudioMand.setVisibility(View.GONE);
                }
                holder.etAudioRemark.setText(model.getStrComment());
                if (holder.rvAudio.getAdapter() == null) {
                    holder.rvAudio.setLayoutManager(new GridLayoutManager(context, 3));
                    holder.rvAudio.setAdapter(new CaptureAudioAdaptor(model.getCaptureAudioArrayLists(), context, position, fromPage));
                } else {
                    // Optionally notify dataset if needed
                    holder.rvAudio.getAdapter().notifyDataSetChanged();
                }
//                holder.rvAudio.setLayoutManager(new GridLayoutManager(context, 3));
//                CaptureAudioAdaptor captureAudioAdaptor = new CaptureAudioAdaptor(model.getCaptureAudioArrayLists(),context,position,fromPage);
//                holder.rvAudio.setAdapter(captureAudioAdaptor);

                holder.etAudioRemark.setOnFocusChangeListener(new View.OnFocusChangeListener() {
                    @Override
                    public void onFocusChange(View view, boolean b) {
                        isTextEdit = b;
                        if (b){
                            holder.textWatcher.updatePosition(position,"comment");
                            holder.etAudioRemark.addTextChangedListener(holder.textWatcher);
                            runOneTime = true;

                        }else {
                            holder.etAudioRemark.removeTextChangedListener(holder.textWatcher);
                            runOneTime = false;

                        }

                    }

                });

                if(fromPage.equals("ah") || fromPage.equals("ahHome") || fromPage.equals("surveyKpi") || fromPage.equals("kpi")) {
                    holder.tvAudioMand.setVisibility(View.GONE);
                    holder.etAudioRemark.setFocusable(false);
                    if(model.getStrComment() == null){
                        holder.cvAudioRemark.setVisibility(View.GONE);
                        holder.ll_Audio_comments.setVisibility(View.GONE);
                    }
                }

            }
            break;
            case "DD":
                try {
                    {
                        holder.spDd.setTitle(context.getResources().getString(R.string.search_item));
                        holder.spDd.setPositiveButton(context.getResources().getString(R.string.cancel));
                        holder.relDd.setVisibility(View.VISIBLE);
                        if (languageManager.getLang().equals("en")) {
                            //holder.tvDd.setText(model.getQuestion());
                            String text = "";
                            if (model.getMandQuestion().equals("Y")) {
                                text = "<font color=#4D4D4D>" + model.getQuestion() + "</font> <font color=#c90a0a>*</font>";
                            } else {
                                text = "<font color=#4D4D4D>" + model.getQuestion() + "</font>";
                            }
                            holder.tvDd.setText(Html.fromHtml(text, Html.FROM_HTML_MODE_LEGACY));
                        } else {
                            //holder.tvDd.setText(model.getQuestion_Arabic());
                            String text = "";
                            if (model.getMandQuestion().equals("Y")) {
                                text = "<font color=#4D4D4D>" + model.getQuestion_Arabic() + "</font> <font color=#c90a0a>*</font>";
                            } else {
                                text = "<font color=#4D4D4D>" + model.getQuestion_Arabic() + "</font>";
                            }
                            holder.tvDd.setText(Html.fromHtml(text, Html.FROM_HTML_MODE_LEGACY));
                        }
                        if (model.getComments().equals("Y")) {
                            holder.cvDdRemark.setVisibility(View.VISIBLE);
                            holder.ll_dd_comments.setVisibility(View.VISIBLE);
                            holder.tv_dd_com.setText(model.getCmdQstn());
                        } else {
                            holder.cvDdRemark.setVisibility(View.GONE);
                            holder.ll_dd_comments.setVisibility(View.GONE);
                        }
                        if (model.getMandQuestion().equals("Y")) {
                            holder.tvDdMand.setVisibility(View.VISIBLE);
                        } else {
                            holder.tvDdMand.setVisibility(View.GONE);
                        }
                        holder.etDdRemark.setText(model.getStrComment());
                        ArrayList<String> nameList = new ArrayList<>();
                        int spinnerpos = 0;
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

                        if (fromPage.equals("ah") || fromPage.equals("ahHome") || fromPage.equals("surveyKpi") || fromPage.equals("kpi")) {
                            holder.tvDdMand.setVisibility(View.GONE);
                            holder.tvDdAh.setVisibility(View.VISIBLE);
                            holder.spDd.setVisibility(View.GONE);
                            holder.tvDdAh.setText(nameList.get(spinnerpos));
                            holder.etDdRemark.setFocusable(false);
                            if (model.getStrComment() == null) {
                                holder.cvDdRemark.setVisibility(View.GONE);
                                holder.ll_dd_comments.setVisibility(View.GONE);
                            }
                        }

                    }
                }
                catch (Exception ex)
                {

                }
            break;
            default:
                break;

        }

    }




    @Override
    public int getItemCount() {
        return item_list.size();
    }

    public static class SurveyViewHolder extends RecyclerView.ViewHolder {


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

        RelativeLayout relVideo;
        TextView tvVideo;
        RecyclerView rvVideo;
        CardView cvVideoRemark;
        EditText etVideoRemark;

        RelativeLayout relAudio;
        TextView tvAudio;
        RecyclerView rvAudio;
        CardView cvAudioRemark;
        EditText etAudioRemark;

        RelativeLayout relDd;
        EditText etDdRemark;

        LinearLayout ll_ntb_comments,ll_dd_comments,ll_tb_comments,ll_img_comments,ll_Video_comments,ll_Audio_comments,ll_rb_comments,ll_cb_comments,ll_mtb_comments,ll_date_comments;
        TextView tv_dd_com,tv_img_com,tv_Video_com,tv_Audio_com,tv_rb_com,tv_cb_com,tv_mtb_com,tv_date_comm,tv_ntb_com,tv_tb_com;

        private transient  SearchableSpinner spDd;
        TextView tvDd,tvDdAh;
        CardView cvDdRemark;

        TextView tvDdMand,tvImgMand,tvVideoMand,tvAudioMand,tvRbMand,tvCbMand,tvMtbMand,tvDateMand,tvNtbMand,tvTbMand;

        public SurveyViewHolder(@NonNull View itemView,CustomTextWatcher textWatcher) {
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

            relVideo = itemView.findViewById(R.id.rel_Video);
            tvVideo = itemView.findViewById(R.id.tv_Video);
            tvVideoMand = itemView.findViewById(R.id.tv_VideoMand);
            rvVideo = itemView.findViewById(R.id.rv_Video);
            cvVideoRemark = itemView.findViewById(R.id.cv_Video_remark);
            etVideoRemark = itemView.findViewById(R.id.et_Video_remark);

            relAudio = itemView.findViewById(R.id.rel_Audio);
            tvAudio = itemView.findViewById(R.id.tv_Audio);
            tvAudioMand = itemView.findViewById(R.id.tv_AudioMand);
            rvAudio = itemView.findViewById(R.id.rv_Audio);
            cvAudioRemark = itemView.findViewById(R.id.cv_Audio_remark);
            etAudioRemark = itemView.findViewById(R.id.et_Audio_remark);

            relDd = itemView.findViewById(R.id.rel_dd);
            tvDd = itemView.findViewById(R.id.tv_dd);
            tvDdMand = itemView.findViewById(R.id.tv_ddMand);
            spDd = itemView.findViewById(R.id.sp_dd);
            cvDdRemark = itemView.findViewById(R.id.cv_dd_remark);
            etDdRemark = itemView.findViewById(R.id.et_dd_remark);
            tvDdAh = itemView.findViewById(R.id.tv_dd_ah);
//            spDd.setTitle("Select Item");
//            spDd.setPositiveButton("Cancel");
            this.textWatcher = textWatcher;

            tv_dd_com=itemView.findViewById(R.id.tv_dd_com);
            tv_img_com=itemView.findViewById(R.id.tv_img_com);
            tv_Video_com=itemView.findViewById(R.id.tv_Video_com);
            tv_Audio_com=itemView.findViewById(R.id.tv_Audio_com);
            tv_rb_com=itemView.findViewById(R.id.tv_rb_com);
            tv_cb_com=itemView.findViewById(R.id.tv_cb_com);
            tv_mtb_com=itemView.findViewById(R.id.tv_mtb_com);
            tv_date_comm=itemView.findViewById(R.id.tv_date_comm);
            tv_ntb_com=itemView.findViewById(R.id.tv_ntb_com);
            tv_tb_com=itemView.findViewById(R.id.tv_tb_com);

            ll_ntb_comments=itemView.findViewById(R.id.ll_ntb_comments);
            ll_dd_comments=itemView.findViewById(R.id.ll_dd_comments);
            ll_tb_comments=itemView.findViewById(R.id.ll_tb_comments);
            ll_img_comments=itemView.findViewById(R.id.ll_img_comments);
            ll_Video_comments=itemView.findViewById(R.id.ll_Video_comments);
            ll_Audio_comments=itemView.findViewById(R.id.ll_Audio_comments);
            ll_rb_comments=itemView.findViewById(R.id.ll_rb_comments);
            ll_cb_comments=itemView.findViewById(R.id.ll_cb_comments);
            ll_mtb_comments=itemView.findViewById(R.id.ll_mtb_comments);
            ll_date_comments=itemView.findViewById(R.id.ll_date_comments);

        }




        private void showDatePicker(final TextView textView, Context context, List<CustomerSurveyDataModel> list, int position, String datestr)  {
            Calendar c = getInstance();
            final int mYear; //c.get(YEAR);
            final int mMonth; //c.get(MONTH);
            final int mDay;//c.get(DAY_OF_MONTH);


            if(datestr!=null) {
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(DateTimeModel.DD_MMM_YYYY_2);
                try {
                    Date date = simpleDateFormat.parse(datestr);
                    c.setTime(date);
                } catch (ParseException e) {
                    e.printStackTrace();
                }
            }


            //DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MMM-yyyy", Locale.getDefault(Locale.Category.FORMAT));
            //LocalDate InvDate = LocalDate.parse(datestr, formatter);
            //mYear = InvDate.getYear();
            //mMonth = InvDate.getMonthValue()-1;
            //mDay = InvDate.getDayOfMonth();


            mYear = c.get(YEAR);
            mMonth = c.get(MONTH);
            mDay = c.get(DAY_OF_MONTH);


            DatePickerDialog dialog = new DatePickerDialog(context,
                    AlertDialog.THEME_HOLO_LIGHT,
                    (view, year, monthOfYear, dayOfMonth) -> {
                        String dateTime = String.format(Locale.ENGLISH, "%d-%02d-%02d",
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

            dialog.show();
        }

    }
    public void updateList(ArrayList<CustomerSurveyDataModel> list) {
        item_list = list;
        notifyDataSetChanged();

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
            if(Flag.equals("text")) {
                item_list.get(position).setStrText(s.toString());
            }
            else
            {
                item_list.get(position).setStrComment(s.toString());
            }
        }

        @Override
        public void beforeTextChanged(CharSequence s, int start, int count, int after) {
        }

        @Override
        public void onTextChanged(CharSequence s, int start, int before, int count) {
        }


    }
}