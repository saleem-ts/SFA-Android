package com.product.sfa.merchandising.schedulereturnrequest.CompletedRequests.ScheduleReturnRequestWOInvoiceDetail;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.DatePickerDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.InputType;
import android.text.Spanned;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.BatchArrayListInvoice;
import com.product.sfa.inventory.loadin.loadindetails.DecimalDigitsInputFilter;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.ReturnRequestSingleInvoiceBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempReturnRequestBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

public class AddBatchActivity extends AppCompatActivity implements DatePickerDialog.OnDateSetListener,CustomAlertDialog.OnAlertButtonClickListeners,totalupdate{
    TextView tvActivityTitle,tvNoData,tvItemCode,tvItemName,tvSelectDate,tvTotalAMount;
    TextView tvHigherDelQty,tvLDelUomVal,tvHDelUom,tvLDelUom;
    EditText etBatchName,etCSQty;
    RecyclerView rvBatchList;
    Button btnDone,btnAddItem;
    RelativeLayout rl_title, rlBack;
    View albView;
    ImageView ivBack,ivCsMinus,ivCsPlus;
    CardView cvExpDate,cvReason;
    String ItemName,itemCode,itemId,Index,WeighingItem;
    String HigherUOMname =" ",HigherUOMnameId="";
    String LowerUOMname =" ",LowerUOMnameId =" ";
    int higheruomqty;
    int hloweruomqty;
    double higheruomqtydecimal;
    double hloweruomqtydecimal;
    private AddBatchAdapter addBatchAdapter;
    private ArrayList<BatchArrayListInvoice> batchArrayList = new ArrayList<>();
    private ArrayList<BatchArrayListInvoice> batchArrayListSave = new ArrayList<>();
    private ArrayList<SpinnerDataModel>  reasonList;
    ProgressBar progressBar;
    LanguageManager languageManager;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            TempReturnRequestBatchTableAdapter.init(this);
            ReturnRequestSingleInvoiceBatchTableAdapter.init(this);
            ItemsUOMTableAdapter.init(this);
            setContentView(R.layout.activity_add_batch);
            getIntentValues();
            cast();
            initValuesToViews();
            listeners();
            initCustomerRecyclerView();
            getData();
            if ("Y".equals(WeighingItem))
                updateTotalDecimal();
            else
                updateTotal();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }

    }

    private void getIntentValues() {
        if (getIntent().hasExtra("ItemName")) {
            ItemName = getIntent().getStringExtra("ItemName");
            itemCode = getIntent().getStringExtra("ItemCode");
            itemId = getIntent().getStringExtra("ItemId");
            Index = (getIntent().getStringExtra("Index"));
            WeighingItem = (getIntent().getStringExtra("WeighingItem"));

        } else {
            throw new RuntimeException("No ItemName has been send via intent");
        }

    }
    private void initValuesToViews() {
        try {
            tvActivityTitle.setText(getResources().getString(R.string.enter_batch_manually));
            tvItemCode.setText(itemCode);
            tvItemName.setText(ItemName);
            if (WeighingItem.equals("Y")) {
                etCSQty.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
                etCSQty.setFilters(new InputFilter[]{
                        new DecimalDigitsInputFilter(true, Integer.parseInt(StartEndDayProcessSharedPref.getweighing_decimalcount()))
                });
            } else {
                etCSQty.setInputType(InputType.TYPE_CLASS_NUMBER);
            }
            // This filter allows only letters and numbers (no spaces or special characters)
            InputFilter alphaNumericFilter = new InputFilter() {
                @Override
                public CharSequence filter(CharSequence source, int start, int end,
                                           Spanned dest, int dstart, int dend) {
                    for (int i = start; i < end; i++) {
                        char c = source.charAt(i);
                        if (!Character.isLetterOrDigit(c)) {
                            return ""; // Reject the character
                        }
                    }
                    return null; // Accept the input
                }
            };

            etBatchName.setFilters(new InputFilter[]{alphaNumericFilter});
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void listeners() {
        try {
            rlBack.setOnClickListener(view -> {
                finish();
            });

            cvExpDate.setOnClickListener(v -> {
                showDatePickerDialog();
            });
            tvSelectDate.setOnClickListener(v -> {
                showDatePickerDialog();
            });
            ivCsMinus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    String qtyStr = etCSQty.getText().toString().trim();
                    boolean isWeighing = "Y".equalsIgnoreCase(WeighingItem);

                    if (qtyStr.length() > 0) {
                        if (isWeighing) {
                            // 🔹 Decimal handling
                            double val = 0.0;
                            try {
                                val = Double.parseDouble(qtyStr);
                            } catch (NumberFormatException e) {
                                val = 0.0;
                            }
                            val = Math.max(0, val - 1); // prevent negative
                            etCSQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", val));
                        } else {
                            // 🔹 Integer handling
                            int val = 0;
                            try {
                                val = Integer.parseInt(qtyStr);
                            } catch (NumberFormatException e) {
                                val = 0;
                            }
                            val = Math.max(0, val - 1); // prevent negative
                            etCSQty.setText(String.valueOf(val));
                        }
                    } else {
                        etCSQty.setText("0");
                    }
                    etCSQty.setSelection(etCSQty.getText().length());
                }
            });

            ivCsPlus.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    String qtyStr = etCSQty.getText().toString().trim();
                    boolean isWeighing = "Y".equalsIgnoreCase(WeighingItem);

                    if (qtyStr.length() > 0) {
                        if (isWeighing) {
                            // 🔹 Decimal handling
                            double val = 0.0;
                            try {
                                val = Double.parseDouble(qtyStr);
                            } catch (NumberFormatException e) {
                                val = 0.0;
                            }
                            val = val + 1;
                            etCSQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", val));
                        } else {
                            // 🔹 Integer handling
                            int val = 0;
                            try {
                                val = Integer.parseInt(qtyStr);
                            } catch (NumberFormatException e) {
                                val = 0;
                            }
                            val = val + 1;
                            etCSQty.setText(String.valueOf(val));
                        }
                    } else {
                        etCSQty.setText("0");
                    }
                    etCSQty.setSelection(etCSQty.getText().length());
                }
            });

//        ivCsMinus.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                {
//
//                    if (etCSQty.getText().length() > 0) {
//
//                            int val = Integer.parseInt(etCSQty.getText().toString());
//                            val = val - 1;
//                        etCSQty.setText(String.valueOf(val));
//                        etCSQty.setSelection(etCSQty.getText().length());
//
//                    } else {
//                        etCSQty.setText("0");
//                    }
//                }
//            }
//        });
//        ivCsPlus.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View view) {
//                {
//
//                    if (etCSQty.getText().length() > 0) {
//                        int val = Integer.parseInt(etCSQty.getText().toString());
//                        val = val + 1;
//                        etCSQty.setText(String.valueOf(val));
//                        etCSQty.setSelection(etCSQty.getText().length());
//                    } else {
//                        etCSQty.setText("0");
//
//                    }
//
//                }
//            }
//        });
//        etCSQty.addTextChangedListener(new TextWatcher() {
//            @Override
//            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
//
//            @Override
//            public void onTextChanged(CharSequence s, int start, int before, int count) {}
//
//            @Override
//            public void afterTextChanged(Editable s) {
//                String input = s.toString();
//                if (input.startsWith("0") && input.length() > 1) {
//                    etCSQty.setText(input.replaceFirst("^0+", ""));
//                    etCSQty.setSelection(etCSQty.getText().length());
//                }
//            }
//        });

            etCSQty.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence s, int start, int count, int after) {
                }

                @Override
                public void onTextChanged(CharSequence s, int start, int before, int count) {
                }

                @Override
                public void afterTextChanged(Editable s) {
                    String input = s.toString();

                    // ✅ Remove leading zeros
                    if (input.startsWith("0") && input.length() > 1 && !input.startsWith("0.")) {
                        etCSQty.setText(input.replaceFirst("^0+", ""));
                        etCSQty.setSelection(etCSQty.getText().length());
                        return;
                    }

                    // ✅ Check if item is weighing
                    boolean isWeighingItem = "Y".equalsIgnoreCase(WeighingItem);

                    if (isWeighingItem) {
                        // 🔹 Allow decimals but restrict to max 2 decimal places
                        if (input.contains(".")) {
                            int index = input.indexOf(".");
                            if (input.length() - index - 1 > 4) {
                                etCSQty.setText(input.substring(0, index + 5));
                                etCSQty.setSelection(etCSQty.getText().length());
                            }
                        }
                    } else {
                        // 🔹 Not weighing item → restrict to integers only
                        if (input.contains(".")) {
                            etCSQty.setText(input.substring(0, input.indexOf("."))); // cut decimals
                            etCSQty.setSelection(etCSQty.getText().length());
                        }
                    }
                }
            });

            btnAddItem.setOnClickListener(view -> {

                String adjQtyText = etCSQty.getText().toString().trim();

                if (tvSelectDate.getText().toString().equals("")) {
                    showAlertDialog(getResources().getString(R.string.alert), getString(R.string.please_select_expiry_date), getResources().getString(R.string.ok), "", "", "");
                } else if (adjQtyText.isEmpty() || Double.parseDouble(adjQtyText.trim()) == 0) {
                    showAlertDialog(
                            getResources().getString(R.string.alert),
                            getString(R.string.Returnquantity_must_be_greater_than_zero),
                            getResources().getString(R.string.ok),
                            "", "", ""
                    );
                } else {
                    String batchNo;
                    batchNo = TempReturnRequestBatchTableAdapter.IsSerialNumberExits(itemId, etBatchName.getText().toString());
                    if (batchNo.equals("")) {
                        saveData();

                    } else {
                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.This_batch_is_already_added), getResources().getString(R.string.ok), "", "", "");

                    }
                }
            });
            btnDone.setOnClickListener(v -> {
                if (!progressBar.isShowing()) {
                    progressBar.setCancelable(false);
                    progressBar.show();
                }
                btnDone.setEnabled(false);
                new Thread(() -> {
                    try {
                        Save();

                        runOnUiThread(() -> {

                            Intent intent = new Intent();
                            if ("Y".equals(WeighingItem)) {
                                intent.putExtra("HuomVal", String.valueOf(higheruomqtydecimal));
                                intent.putExtra("LuomVal", String.valueOf(hloweruomqtydecimal));
                            } else {
                                intent.putExtra("HuomVal", String.valueOf(higheruomqty));
                                intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
                            }
                            intent.putExtra("Luom", LowerUOMnameId);
                            intent.putExtra("Huom", HigherUOMnameId);
                            intent.putExtra("Index", String.valueOf(Index));
                            intent.putExtra("PrdId", itemId);
                            intent.putExtra("HUomName", HigherUOMname);
                            intent.putExtra("LUomName", LowerUOMname);

                            setResult(RESULT_OK, intent);
                            finish();
                        });

                    } catch (Exception e) {

                        runOnUiThread(() -> showAlertDialog(
                                getResources().getString(R.string.alert),
                                e.getMessage(),
                                getResources().getString(R.string.ok),
                                "", "", ""
                        ));
                    }
                }).start();

            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
//        btnDone.setOnClickListener(v -> {
//            // Create and show progress bar
//            com.product.sfa.utils.ProgressBar progressBar = new com.product.sfa.utils.ProgressBar(this);
//            progressBar.show();
//
//            // Run Save() and finish activity after short delay (to simulate loading)
//            new Handler(Looper.getMainLooper()).postDelayed(() -> {
//                Save();
//
//                Intent intent = new Intent();
//                intent.putExtra("Huom", HigherUOMnameId);
//
//                if ("Y".equals(WeighingItem))
//                    intent.putExtra("HuomVal", String.valueOf(higheruomqtydecimal));
//                else
//                    intent.putExtra("HuomVal", String.valueOf(higheruomqty));
//
//                intent.putExtra("Luom", LowerUOMnameId);
//
//                if ("Y".equals(WeighingItem))
//                    intent.putExtra("LuomVal", String.valueOf(hloweruomqtydecimal));
//                else
//                    intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
//
//                intent.putExtra("Index", String.valueOf(Index));
//                intent.putExtra("PrdId", itemId);
//                intent.putExtra("HUomName", HigherUOMname);
//                intent.putExtra("LUomName", LowerUOMname);
//                progressBar.dismiss(); // hide before finishing
//
//                setResult(RESULT_OK, intent);
//                finish();
//
//            }, 1); // optional 1.5 second delay just to show the progress circle
//        });
    }
    private void initCustomerRecyclerView() {
        try {
            rvBatchList.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
            addBatchAdapter = new AddBatchAdapter(this, batchArrayList);
            rvBatchList.setAdapter(addBatchAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void cast() {
        try {
            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            rl_title = albView.findViewById(R.id.rl_title);
            tvNoData = findViewById(R.id.tv_nodata_invoice_details);
            rvBatchList = findViewById(R.id.rv_items_invoice_details);
            tvItemCode = findViewById(R.id.tv_item_code);
            tvItemName = findViewById(R.id.tv_item_name);
            tvSelectDate = findViewById(R.id.tv_date_picker);
            etBatchName = findViewById(R.id.et_batch_details);
            btnDone = findViewById(R.id.btn_done_loadin_batch);
            cvExpDate = findViewById(R.id.cv_spinner1);
            cvReason = findViewById(R.id.cv_spinner3);
            ivCsMinus = findViewById(R.id.iv_minus_case_return_activity);
            ivCsPlus = findViewById(R.id.iv_plus_case_return_activity);
            etCSQty = findViewById(R.id.et_cs_rtnqty_value_return);
            tvTotalAMount = findViewById(R.id.tv_total_return);
            btnAddItem = findViewById(R.id.btn_add_item_return);
            tvHigherDelQty = findViewById(R.id.tv_total_load_qty_Uom_count);
            tvHDelUom = findViewById(R.id.tv_total_load_qty_Uom);
            tvLDelUom = findViewById(R.id.tv_total_load_qty_Uom1);
            tvLDelUomVal = findViewById(R.id.tv_total_load_qty_Uom_count1);
            reasonList = new ArrayList<>();
            progressBar = new ProgressBar(this);
            languageManager = new LanguageManager(this);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void showDatePickerDialog(){
        try {

            changeLanguage("en");

            DatePickerDialog datePickerDialog = new DatePickerDialog(
                    this,
                    this,
                    Calendar.getInstance().get(Calendar.YEAR),
                    Calendar.getInstance().get(Calendar.MONTH),
                    Calendar.getInstance().get(Calendar.DAY_OF_MONTH)


            );
//        datePickerDialog.getDatePicker().setMinDate(System.currentTimeMillis());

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
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private void changeLanguage(String langCode) {
        try {
            Locale locale = new Locale(langCode);
            Locale.setDefault(locale);
            Resources resources = this.getResources();
            Configuration configuration = resources.getConfiguration();
            configuration.locale = locale;
            configuration.setLayoutDirection(locale);
            resources.updateConfiguration(configuration, resources.getDisplayMetrics());
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
        try {
            if (languageManager.getLang().equals("ar")) {
                changeLanguage("ar");
            }

            String date = +dayOfMonth + "-" + (month + 1) + "-" + year;
            tvSelectDate.setText(date);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    private void showAlertDialog(String title, String description, String positiveBtn, String negativeBtn, String tag, Object supplementaryValues) {
        new CustomAlertDialog.Builder()
                .with(this)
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

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    private void saveData() {
        try {
            String batchNumber = "";
            if (etBatchName.getText().toString().equals("")) {
                batchNumber = "BT" + DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM_SS);
            } else {
                batchNumber = etBatchName.getText().toString();
            }
            BatchArrayListInvoice list = new BatchArrayListInvoice();
            DateTimeModel model2 = new DateTimeModel();
            model2.setValue(tvSelectDate.getText().toString());
            model2.setFromFormat(DateTimeModel.DD_M_YYYY);
            model2.setToFormat(DateTimeModel.DDMMMYYYY);
            String date = DateTimeUtils.parseTwoDateFormats(model2);
            list.setBatch_Date(date);
            list.setBatchQty(etCSQty.getText().toString());
            list.setItemId(itemId);
            list.setBatch_Code(batchNumber);
            batchArrayList.add(list);

            TempReturnRequestBatchTableAdapter.insertOpenAllBatchData(list);
            //   ReturnRequestSingleInvoiceBatchTableAdapter.insertWOReturnAllBatchDatas(list);
            addBatchAdapter.notifyDataSetChanged();
            etBatchName.setText("");
            tvSelectDate.setText("");
            etCSQty.setText("");
            if ("Y".equals(WeighingItem))
                updateTotalDecimal();
            else
                updateTotal();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    public void updateTotal() {
        try {
            int total = 0;

            for (int i = 0; i < batchArrayList.size(); i++) {
                total += Double.parseDouble(batchArrayList.get(i).getBatchQty());
            }

            int higherQty = 0;
            int lowerQty = 0;

            List<SpinnerDataModelUOM> uoms = RouteItemsSelUOMTableAdapter.getAllUomsForItem(itemId);
            SpinnerDataModelUOM higherUom = null;
            SpinnerDataModelUOM lowerUom = null;

            for (SpinnerDataModelUOM uom : uoms) {
                int upcValue = Integer.parseInt(uom.getUpc());

                if (higherUom == null || upcValue > Integer.parseInt(higherUom.getUpc())) {
                    higherUom = uom;
                }
                if (lowerUom == null || upcValue < Integer.parseInt(lowerUom.getUpc())) {
                    lowerUom = uom;
                }
            }
            int upcValueH = Integer.parseInt(higherUom.getUpc());
            if (higherUom != null && upcValueH != 0) {
                higherQty = total / upcValueH;
                lowerQty = total % upcValueH;
            } else {
                lowerQty = total;
            }

            higheruomqty = higherQty;
            hloweruomqty = lowerQty;
            HigherUOMnameId = higherUom != null ? higherUom.getId() : "";
            HigherUOMname = ItemsUOMTableAdapter.getSingleUomName(HigherUOMnameId);
            LowerUOMnameId = lowerUom != null ? lowerUom.getId() : "";
            LowerUOMname = ItemsUOMTableAdapter.getSingleUomName(LowerUOMnameId);

            if (higherQty == 0) {
                tvHDelUom.setVisibility(View.GONE);
                tvHigherDelQty.setVisibility(View.GONE);
            } else {
                tvHDelUom.setVisibility(View.VISIBLE);
                tvHigherDelQty.setVisibility(View.VISIBLE);
                tvHDelUom.setText(HigherUOMname + " : ");
                tvHigherDelQty.setText(String.valueOf(higherQty));
            }

            if (lowerQty == 0) {
                tvLDelUom.setVisibility(View.GONE);
                tvLDelUomVal.setVisibility(View.GONE);
            } else {
                tvLDelUom.setVisibility(View.VISIBLE);
                tvLDelUomVal.setVisibility(View.VISIBLE);
                tvLDelUom.setText(LowerUOMname + " : ");
                tvLDelUomVal.setText(String.valueOf(lowerQty));
            }

        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    public void updateTotalDecimal() {
        try {
            double total = 0;

            for (int i = 0; i < batchArrayList.size(); i++) {
                total += Double.parseDouble(batchArrayList.get(i).getBatchQty());
            }

            double higherQty = 0;
            double lowerQty = 0;

            List<SpinnerDataModelUOM> uoms = RouteItemsSelUOMTableAdapter.getAllUomsForItem(itemId);
            SpinnerDataModelUOM higherUom = null;
            SpinnerDataModelUOM lowerUom = null;

            for (SpinnerDataModelUOM uom : uoms) {
                int upcValue = Integer.parseInt(uom.getUpc());

                if (higherUom == null || upcValue > Integer.parseInt(higherUom.getUpc())) {
                    higherUom = uom;
                }
                if (lowerUom == null || upcValue < Integer.parseInt(lowerUom.getUpc())) {
                    lowerUom = uom;
                }
            }
            int upcValueH = Integer.parseInt(higherUom.getUpc());
            if (higherUom != null && upcValueH != 0) {
                higherQty = total / upcValueH;
                lowerQty = 0;
            } else {
                lowerQty = total;
            }

            higheruomqtydecimal = higherQty;
            hloweruomqtydecimal = lowerQty;
            HigherUOMnameId = higherUom != null ? higherUom.getId() : "";
            HigherUOMname = ItemsUOMTableAdapter.getSingleUomName(HigherUOMnameId);
            LowerUOMnameId = lowerUom != null ? lowerUom.getId() : "";
            LowerUOMname = ItemsUOMTableAdapter.getSingleUomName(LowerUOMnameId);

            if (higherQty == 0) {
                tvHDelUom.setVisibility(View.GONE);
                tvHigherDelQty.setVisibility(View.GONE);
            } else {
                tvHDelUom.setVisibility(View.VISIBLE);
                tvHigherDelQty.setVisibility(View.VISIBLE);
                tvHDelUom.setText(HigherUOMname + " : ");
                tvHigherDelQty.setText(String.valueOf(higherQty));
            }

            if (lowerQty == 0) {
                tvLDelUom.setVisibility(View.GONE);
                tvLDelUomVal.setVisibility(View.GONE);
            } else {
                tvLDelUom.setVisibility(View.VISIBLE);
                tvLDelUomVal.setVisibility(View.VISIBLE);
                tvLDelUom.setText(LowerUOMname + " : ");
                tvLDelUomVal.setText(String.valueOf(lowerQty));
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    public void Save() {
        try {
            batchArrayListSave.addAll(TempReturnRequestBatchTableAdapter.getNewCollectionDetails());
            ReturnRequestSingleInvoiceBatchTableAdapter.insertWOReturnAllBatchDatas(batchArrayListSave);
            TempReturnRequestBatchTableAdapter.deleteTempTable();

        } catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }
    public void getData() {
        try {
            batchArrayList.addAll(ReturnRequestSingleInvoiceBatchTableAdapter.getAllBatch(itemId,"Y"));
            addBatchAdapter.notifyDataSetChanged();
            TempReturnRequestBatchTableAdapter.insertOpenAllBatchData(batchArrayList);
        }catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    @Override
    public void updatetotal() {
        if("Y".equals(WeighingItem))
            updateTotalDecimal();
        else
            updateTotal();
    }
}