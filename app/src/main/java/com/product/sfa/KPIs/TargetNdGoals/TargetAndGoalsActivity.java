package com.product.sfa.KPIs.TargetNdGoals;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.github.mikephil.charting.formatter.ValueFormatter;
import com.product.sfa.R;
import com.product.sfa.TargetGoalsArrayList;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.SelectTargetPackageSummaryMTDDetailsKeys;
import static com.product.sfa.utils.volley.Constants.SelectTargetPackageSummaryMTDDetailsPHP;
import static com.product.sfa.utils.volley.Constants.SelectTargetPackageSummaryMTDDetailsTag;
import static com.product.sfa.utils.volley.Constants.SelectTargetSummaryMTDDetailsKeys;
import static com.product.sfa.utils.volley.Constants.SelectTargetSummaryMTDDetailsPHP;
import static com.product.sfa.utils.volley.Constants.SelectTargetSummaryMTDDetailsTag;
import static com.product.sfa.utils.volley.Constants.SelectTargetSummaryMTDHeaderKeys;
import static com.product.sfa.utils.volley.Constants.SelectTargetSummaryMTDHeaderPHP;
import static com.product.sfa.utils.volley.Constants.SelectTargetSummaryMTDTag;

public class TargetAndGoalsActivity extends AppCompatActivity  implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack  {

    TextView tv_activity_title,tv_month,tvTotal,tvWrking,Achieved,gap,Monthly_Gap,targetAmnt,targetAmnt1, AchvdQty, MTDGapQty,MonthlyGapQty,targetQty;
    RelativeLayout rl_title,rlBack;
    ProgressBar progressBar;
    private PieChart pie_load_report,pie_load_report1;
    String achievedAmt,gapAmt,mnthGapAmt,achievedAmt1,gapAmt1,mnthGapAmt1,mnthGapAmt2;
    private ArrayList<TargetGoalsArrayList> targetGoalsArrayLists = new ArrayList<>();
    private RecyclerView rvItems;
    private TargetAndGoalsAdapter targetAndGoalsAdapter;
    LanguageManager languageManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.target_and_goals);
        cast();
        initPageTitle();
        getItemData();
        initCustomerRecyclerView();
        listener();
    }
    private void listener() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
    }

    private void cast() {
        View abl_title_layout = findViewById(R.id.abl_title_layout);
        tv_activity_title = abl_title_layout.findViewById(R.id.tv_activity_title);
        rl_title = abl_title_layout.findViewById(R.id.rl_title);
        rlBack = abl_title_layout.findViewById(R.id.rl_back);
        tv_month=findViewById(R.id.tv_month);
        tvTotal=findViewById(R.id.tvTotal);
        tvWrking=findViewById(R.id.tvWrkingTot);

        Achieved=findViewById(R.id.Achieved);
        AchvdQty=findViewById(R.id.Achieved1);

        gap=findViewById(R.id.gap);
        MTDGapQty=findViewById(R.id.gap1);

        Monthly_Gap=findViewById(R.id.Monthly_Gap);
        MonthlyGapQty=findViewById(R.id.Monthly_Gap1);

        targetAmnt=findViewById(R.id.tv_total_load_title_1);
        targetQty=findViewById(R.id.tv_total2);
        targetAmnt1=findViewById(R.id.tv_load_li_completed_value);

        pie_load_report = findViewById(R.id.pie_load_report);
        pie_load_report1 = findViewById(R.id.pie_load_report1);
        progressBar = new ProgressBar(this);
        languageManager = new LanguageManager(this);
    }

    private void initPageTitle() {
        tv_activity_title.setText(R.string.Targets_nd_Goals);
    }

    private void getItemData() {
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + SelectTargetSummaryMTDHeaderPHP)
                    .setTag(SelectTargetSummaryMTDTag)
                    .setListener(this)
                    .setKeys(SelectTargetSummaryMTDHeaderKeys)
                    .setValues(new String[]{LoginSharedPref.getRouteId()})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
//            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
//                    getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "", null);
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }

    }
    private void getItemDataChart() {
        String date= DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD);
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + SelectTargetSummaryMTDDetailsPHP)
                    .setTag(SelectTargetSummaryMTDDetailsTag)
                    .setListener(this)
                    .setKeys(SelectTargetSummaryMTDDetailsKeys)
                    .setValues(new String[]{date,LoginSharedPref.getRouteId()})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
//            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
//                    getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "", null);
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }

    }
    private void getItemDataPackage(){
        String date= DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.YYYYMMDD);
        CheckNetworkStatus status = new CheckNetworkStatus(this);
        if (status.isConnected() != null) {
            progressBar.setCancelable(false);
            progressBar.show();
            new CustomVolleyRequest.Builder()
                    .with(this)
                    .setUrl(URLNEW + SelectTargetPackageSummaryMTDDetailsPHP)
                    .setTag(SelectTargetPackageSummaryMTDDetailsTag)
                    .setListener(this)
                    .setKeys(SelectTargetPackageSummaryMTDDetailsKeys)
                    .setValues(new String[]{date,LoginSharedPref.getRouteId()})
                    .setSupplementary(null)
                    .setLogfile(true)
                    .start();

        } else {
//            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
//                    getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "", null);
            Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

        }


    }

    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setListener(this)
                .setPositiveButtonText(positiveBtn)
                .setNegativeButtonText(negativeBtn)
                .setSupplementValues(supplementaryValues)
                .setTag(tag)
                .isCancelable(false)
                .show();
    }


    /**
     * @param entries,   values of each x axis labels,
     *                   Y axis labels will be displayed depending on the max values in the entries,
     *                   Entries should integer values
     * @param pieChart,  the respective barchart
     * @param chartName, Name of chart
     */
    private void drawPieChart(ArrayList<PieEntry> entries,
                              PieChart pieChart, String chartName, int[] colorArray) {


        PieDataSet pieDataSet = new PieDataSet(entries, chartName);

        PieData data = new PieData(pieDataSet);
        pieChart.setData(data); // set the data and list of labels into chart
        // bardatasetsetStackLabels(labels);
        pieChart.getDescription().setText("");  // set the description
        pieDataSet.setColors(colorArray);
        pieChart.getLegend().setEnabled(false);
        data.setValueTextColor(Color.BLACK);
        data.setValueTextSize(10f);

//        Legend legend = barChart.getLegend();
//        legend.setOrientation(Legend.LegendOrientation.HORIZONTAL);
        // PieData pieData = new PieData(pieDataSet);
//        data.setValueFormatter(new MyValueFormatter());
        data.setValueFormatter(new IntegerValueFormatter());
        data.setValueFormatter(new CustomPercentageFormatter());

        pieChart.setData(data);
        pieChart.getDescription().setEnabled(false);

    }
    private void setPieChartReport() {

        ArrayList<PieEntry> entries = new ArrayList<>(); // for total visit pie chart
        //     try {
        if (Float.parseFloat(achievedAmt) > 0 && Float.parseFloat(gapAmt) > 0 &&
                Float.parseFloat(mnthGapAmt) > 0 ) {
            entries.add(new PieEntry(Float.parseFloat(achievedAmt), ""));
            entries.add(new PieEntry(Float.parseFloat(gapAmt), ""));
            entries.add(new PieEntry(Float.parseFloat(mnthGapAmt), ""));
            drawPieChart(entries, pie_load_report, "",
                    getResources().getIntArray(R.array.load_colors1));
        }
        else if (Float.parseFloat(achievedAmt) <= 0 && Float.parseFloat(gapAmt) > 0 && Float.parseFloat(mnthGapAmt) > 0 ) {

            entries.add(new PieEntry(Float.parseFloat(gapAmt), ""));
            entries.add(new PieEntry(Float.parseFloat(mnthGapAmt), ""));
            drawPieChart(entries, pie_load_report, "",
                    getResources().getIntArray(R.array.load_colors2));
        }
        else if (Float.parseFloat(achievedAmt) <= 0 && Float.parseFloat(gapAmt) <= 0 && Float.parseFloat(mnthGapAmt) > 0 ) {


            entries.add(new PieEntry(Float.parseFloat(mnthGapAmt), ""));
            drawPieChart(entries, pie_load_report, "",
                    getResources().getIntArray(R.array.load_colors2));
        }
        else if (Float.parseFloat(gapAmt) <= 0 && Float.parseFloat(achievedAmt) > 0 && Float.parseFloat(mnthGapAmt) > 0 ) {

            entries.add(new PieEntry(Float.parseFloat(achievedAmt), ""));
            entries.add(new PieEntry(Float.parseFloat(mnthGapAmt), ""));
            drawPieChart(entries, pie_load_report, "",
                    getResources().getIntArray(R.array.load_colors4));
        }
        else if (Float.parseFloat(mnthGapAmt) <= 0 && Float.parseFloat(gapAmt) <= 0 && Float.parseFloat(achievedAmt) > 0 ) {


            entries.add(new PieEntry(Float.parseFloat(achievedAmt), ""));
            drawPieChart(entries, pie_load_report, "",
                    getResources().getIntArray(R.array.load_colors5));
        }
        else if (Float.parseFloat(mnthGapAmt) <= 0 && Float.parseFloat(achievedAmt) > 0 && Float.parseFloat(gapAmt) > 0 ) {

            entries.add(new PieEntry(Float.parseFloat(achievedAmt), ""));
            entries.add(new PieEntry(Float.parseFloat(gapAmt), ""));
            drawPieChart(entries, pie_load_report, "",
                    getResources().getIntArray(R.array.load_colors6));
        }
        else if (Float.parseFloat(mnthGapAmt) <= 0 && Float.parseFloat(achievedAmt) <= 0 && Float.parseFloat(gapAmt) > 0 ) {


            entries.add(new PieEntry(Float.parseFloat(gapAmt), ""));
            drawPieChart(entries, pie_load_report, "",
                    getResources().getIntArray(R.array.load_colors7));
        }
        pie_load_report.invalidate();

//        }catch (Exception e){
//            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e),
//                    getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "", null);
//
//        }

    }
    private void setPieChartReport2() {

        ArrayList<PieEntry> entries = new ArrayList<>(); // for total visit pie chart

        //     try {
        if (Float.parseFloat(achievedAmt1) > 0 && Float.parseFloat(gapAmt1) > 0 &&
                Float.parseFloat(mnthGapAmt2) > 0 ) {

            entries.add(new PieEntry(Float.parseFloat(String.format(Locale.US, "%.2f", Float.parseFloat(achievedAmt1))), ""));
            entries.add(new PieEntry(Float.parseFloat(String.format(Locale.US, "%.2f", Float.parseFloat(gapAmt1))), ""));
            entries.add(new PieEntry(Float.parseFloat(String.format(Locale.US, "%.2f", Float.parseFloat(mnthGapAmt2))), ""));
            drawPieChart(entries, pie_load_report1, "",
                    getResources().getIntArray(R.array.load_colors1));
        }
        else if (Float.parseFloat(achievedAmt1) <= 0 && Float.parseFloat(gapAmt1) > 0 && Float.parseFloat(mnthGapAmt2) > 0 ) {

//            entries.add(new PieEntry(Float.parseFloat(gapAmt1), ""));
//            entries.add(new PieEntry(Float.parseFloat(mnthGapAmt2), ""));
            entries.add(new PieEntry(Float.parseFloat(String.format(Locale.US, "%.2f", Float.parseFloat(gapAmt1))), ""));
            entries.add(new PieEntry(Float.parseFloat(String.format(Locale.US, "%.2f", Float.parseFloat(mnthGapAmt2))), ""));


            drawPieChart(entries, pie_load_report1, "",
                    getResources().getIntArray(R.array.load_colors2));
        }
        else if (Float.parseFloat(achievedAmt1) <= 0 && Float.parseFloat(gapAmt1) <= 0 && Float.parseFloat(mnthGapAmt2) > 0 ) {


//            entries.add(new PieEntry(Float.parseFloat(mnthGapAmt2), ""));
            entries.add(new PieEntry(Float.parseFloat(String.format(Locale.US, "%.2f", Float.parseFloat(mnthGapAmt2))), ""));

            drawPieChart(entries, pie_load_report1, "",
                    getResources().getIntArray(R.array.load_colors2));
        }
        else if (Float.parseFloat(gapAmt1) <= 0 && Float.parseFloat(achievedAmt1) > 0 && Float.parseFloat(mnthGapAmt2) > 0 ) {

//            entries.add(new PieEntry(Float.parseFloat(achievedAmt1), ""));
//            entries.add(new PieEntry(Float.parseFloat(mnthGapAmt2), ""));
            entries.add(new PieEntry(Float.parseFloat(String.format(Locale.US, "%.2f", Float.parseFloat(achievedAmt1))), ""));
            entries.add(new PieEntry(Float.parseFloat(String.format(Locale.US, "%.2f", Float.parseFloat(mnthGapAmt2))), ""));
            drawPieChart(entries, pie_load_report1, "",
                    getResources().getIntArray(R.array.load_colors4));
        }
        else if (Float.parseFloat(mnthGapAmt2) <= 0 && Float.parseFloat(gapAmt1) <= 0 && Float.parseFloat(achievedAmt1) > 0 ) {


//            entries.add(new PieEntry(Float.parseFloat(achievedAmt1), ""));
            entries.add(new PieEntry(Float.parseFloat(String.format(Locale.US, "%.2f", Float.parseFloat(achievedAmt1))), ""));
            drawPieChart(entries, pie_load_report1, "",
                    getResources().getIntArray(R.array.load_colors5));
        }
        else if (Float.parseFloat(mnthGapAmt2) <= 0 && Float.parseFloat(achievedAmt1) > 0 && Float.parseFloat(gapAmt1) > 0 ) {

//            entries.add(new PieEntry(Float.parseFloat(achievedAmt1), ""));
//            entries.add(new PieEntry(Float.parseFloat(gapAmt1), ""));
            entries.add(new PieEntry(Float.parseFloat(String.format(Locale.US, "%.2f", Float.parseFloat(achievedAmt1))), ""));
            entries.add(new PieEntry(Float.parseFloat(String.format(Locale.US, "%.2f", Float.parseFloat(gapAmt1))), ""));
            drawPieChart(entries, pie_load_report1, "",
                    getResources().getIntArray(R.array.load_colors6));
        }
        else if (Float.parseFloat(mnthGapAmt2) <= 0 && Float.parseFloat(achievedAmt1) <= 0 && Float.parseFloat(gapAmt1) > 0 ) {


//            entries.add(new PieEntry(Float.parseFloat(gapAmt1), ""));
            entries.add(new PieEntry(Float.parseFloat(String.format(Locale.US, "%.2f", Float.parseFloat(gapAmt1))), ""));
            drawPieChart(entries, pie_load_report1, "",
                    getResources().getIntArray(R.array.load_colors7));
        }

        pie_load_report1.invalidate();

//        }catch (Exception e){
//            showAlertDialog(getResources().getString(R.string.alert), String.valueOf(e),
//                    getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), "", null);
//
//        }

    }
    private void initCustomerRecyclerView () {
        rvItems = findViewById(R.id.rv_package);
        setCustomerLayoutManager();
        targetAndGoalsAdapter = new TargetAndGoalsAdapter( this, targetGoalsArrayLists);
        rvItems.setAdapter(targetAndGoalsAdapter);
    }

    private void setCustomerLayoutManager () {
        rvItems.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }
    private void clearData(){
        targetGoalsArrayLists.clear();
        targetAndGoalsAdapter.notifyDataSetChanged();
    }




    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {

        switch (String.valueOf(tag)) {
            case SelectTargetSummaryMTDTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    getItemDataChart();
                    //  tvNodata.setVisibility(View.VISIBLE);

                    //customerAdapter.notifyDataSetChanged();

                } else {

                    //tvNodata.setVisibility(View.GONE);
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.SelectTargetSummaryMTDHeaderJSON,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {

                        tv_month.setText(res[i][0]);
                        tvTotal.setText(res[i][1]);
                        tvWrking.setText(res[i][2]);

                    }

                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    getItemDataChart();
                }
            }
            break;
            case SelectTargetSummaryMTDDetailsTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    getItemDataPackage();
                    //  tvNodata.setVisibility(View.VISIBLE);

                    //customerAdapter.notifyDataSetChanged();

                } else {

                    //tvNodata.setVisibility(View.GONE);
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.SelectTargetSummaryMTDDetailsJSON,
                            Constants.JSON_ARRAY_RESULT);
                    for (int i = 0; i < res.length; i++) {

//                        targetAmnt.setText(res[i][0]);
                        targetAmnt.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(res[i][0])) + " ");
                        targetAmnt1.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(res[i][0])));
                        Achieved.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(res[i][1])));
                        gap.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(res[i][2])));
                        Monthly_Gap.setText(String.format(Locale.US,"%,."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(res[i][3])));
                        MTDGapQty.setText(res[i][5]);
                        MonthlyGapQty.setText(res[i][6]);
                        targetQty.setText(res[i][7]);

                        if(res[i][7].equals("0")){
                            AchvdQty.setText("0");
                        }else {
                            AchvdQty.setText(res[i][4]);
                        }

                        if (res[i][8].equals("")) {
                            achievedAmt = "0";
                        }
                        else {
                            achievedAmt = res[i][8].replaceAll(",", "");
                            achievedAmt = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",
                                    Double.parseDouble(res[i][8].replaceAll(",", "")));
                        }

                        if (res[i][12].equals(""))
                            gapAmt="0";
                        else {
                            gapAmt = res[i][12].replaceAll(",", "");
                            gapAmt = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",
                                    Double.parseDouble(res[i][12].replaceAll(",", "")));
                        }

                        if (res[i][9].equals("")) {
                            mnthGapAmt="0";
                        }
                        else {
                            mnthGapAmt = res[i][9].replaceAll(",", "");
                            mnthGapAmt = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",
                                    Double.parseDouble(res[i][9].replaceAll(",", "")));
                        }
                        setPieChartReport();

                        if(res[i][7].equals("0")){
                            achievedAmt1 = "0";
                        }else {
                            if (res[i][10].equals(""))
                                achievedAmt1 = "0";
                            else
                                achievedAmt1 = res[i][10].replaceAll(",", "");
                            achievedAmt1 = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",
                                    Double.parseDouble(res[i][10].replaceAll(",", "")));
                        }


                        if (res[i][13].equals(""))
                            gapAmt1="0";
                        else {
                            gapAmt1 = res[i][13].replaceAll(",", "");
                            gapAmt1 = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",
                                    Double.parseDouble(res[i][13].replaceAll(",", "")));

                        }
                        if (res[i][11].equals("")) {
                            mnthGapAmt2 = "0";
                        }
                        else {
                            mnthGapAmt2 = res[i][11].replaceAll(",", "");
                            mnthGapAmt2 = String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f",
                                    Double.parseDouble(res[i][11].replaceAll(",", "")));

                        }
                        setPieChartReport2();

                    }


                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                    getItemDataPackage();
                }
            }
            break;
            case SelectTargetPackageSummaryMTDDetailsTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    clearData();
                    //  tvNodata.setVisibility(View.VISIBLE);

                    //customerAdapter.notifyDataSetChanged();

                } else {

                    //tvNodata.setVisibility(View.GONE);
                    String[][] res = CustomVolleyRequest.returnResponse(response, Constants.SelectTargetPackageSummaryMTDDetailsJSON,
                            Constants.JSON_ARRAY_RESULT);
                    clearData();
                    for (int i = 0; i < res.length; i++) {
                        TargetGoalsArrayList model = new TargetGoalsArrayList();
                        model.setPackageName(res[i][0]);
                        model.setTrgtQty(res[i][9]);
                        model.setTrgtAmount(res[i][10]);
                        model.setAcheivedQty(res[i][4]);
                        model.setAcheivedAmt(res[i][11]);
                        model.setNumOfItems(res[i][15]);
                        model.setAcheivedAmtPercent(res[i][12]);
                        model.setAcheivedQtyPercent(res[i][5]);
                        model.setRemainingAmt(res[i][13]);
                        model.setRemainigAmtPercent(res[i][14]);
                        model.setRemainingQty(res[i][7]);
                        model.setRemainingQtyPercent(res[i][8]);
                        model.setGapAmt(res[i][2]);
                        model.setGapQty(res[i][6]);
                        model.setTphID(res[i][16]);
                        model.setMTDGapAmntper(res[i][17]);
                        model.setMTDGapQtyper(res[i][18]);
                        targetGoalsArrayLists.add(model);
//
//                        "packageNo",0
//                                "package",
//                                "MTDGapAmnt",2
//                                "MonthlyGapAmnt",
//                                "AchvdQty",4
//                                "AchvdQtyper",
//                                "MTDGapQty",6
//                                "MonthlyGapQty",
//                                "MonthlyGapQtyper",8
//                                "targetQty",
//                                "targetAmnt",10
//                                "AchvdAmnt",
//                                "AchvdAmntper",12
//                                "MonthlygapAmnt",
//                                "MonthlygapAmntper"14
                    }
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    targetAndGoalsAdapter.notifyDataSetChanged();
                }
            }
            break;
        }

    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }
}
class CustomPercentageFormatter extends ValueFormatter {

    @Override
    public String getFormattedValue(float value) {
        Locale usLocale = Locale.US;
//        return String.format("%.0f%%", value);
        double decimalCount = value % 1;
        if (decimalCount > 0) {
            String formatString = "%." + decimalCount + "f%%";
            return String.format(usLocale,formatString, value);
        } else {
            return String.format(usLocale,"%.0f%%", value);
        }

    }

}

