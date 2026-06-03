package com.product.sfa.merchandisingothers.SpecialPrice;

import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.startexitprocess.ManualStartReasonFragment.ReasonModel;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandising.ItemPricing.PriceChangeDataModel;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerAdapter;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.master.ReasonTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.SpecialPricerRequestTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Locale;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.KPIFSPdIncentivePHP;
import static com.product.sfa.utils.volley.Constants.KPISPIncentiveRequestKeys;
import static com.product.sfa.utils.volley.Constants.KPISPIncentiveTag;
import static com.product.sfa.utils.volley.Constants.KPISPRequestJson;
import static com.product.sfa.utils.volley.Constants.lastThirtyHeaderAPJson;

public class SpecialPriceItemActivity extends AppCompatActivity implements SpecialPriceListner,CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack{


    RecyclerView rvItems ;
    SpecialPriceChangeAdapter priceChangeAdapter;
    SpecialPriceIncetiveAdapter specialPriceIncetiveAdapter;
    Spinner spReason;
    SpinnerAdapter spReasonAdapter;
    Button btnProceed;

    RelativeLayout rladdnew,rlBack,rlclear;
    RecyclerView header;
    View albView;

    LinearLayout li_Auto_allocate,ll_refresh;
    ImageView ivCheck;
    String allocate="";
    ProgressBar progressBar;



    ImageView ivBack;
    TextView tvActivityTitle,tv_no_data,tvSubCatName,tvCatName,tvPrd_Code,tvItm_name,tvClear,tv_Level,tv_MinVal,tv_calculatedIncentive,tv_MaxVal;

    private ArrayList<SpinnerDataModel> spReasonList;
    String reasonId="0",uomName,SubCatName,CatName,customer_id,Prd_id,Prd_Code,Itm_name,payment_mode,transaction_id;
    ArrayList<SpinnerDataModelUOM> list = new ArrayList<>();

    ArrayList<PriceChangeDataModel> priceList = new ArrayList<>();
    ArrayList<PriceChangeDataModel> priceList1 = new ArrayList<>();
    EditText etComments,etLpoNumber;

    private ArrayList<IncentiveArrayList> insList = new ArrayList<>();
    private ArrayList<IncentiveArrayList> insList1 = new ArrayList<>();
    LanguageManager languageManager;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        SpecialPricerRequestTableAdapter.init(this);
        RouteItemsSelUOMTableAdapter.init(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_special_price_item);
        cast();
        getIntentValues();
        allocate=SpecialPricerRequestTableAdapter.getItemStatus(Prd_id);
        initValuesToViews();
        initCustomerRecyclerView();

        listener();
        reasonId = SpecialPricerRequestTableAdapter.getReasonId(Prd_id);
        etComments.setText(SpecialPricerRequestTableAdapter.getRemark(Prd_id));
        setSpinnerReason();
        getItemData();


    }

    @Override
    public void onResume() {
        super.onResume();
        getItemData();
      //  upload();
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {

            customer_id = getIntent().getStringExtra("customer_id");
            SubCatName = getIntent().getStringExtra("SubCatName");
            CatName = getIntent().getStringExtra("CatName");
            Prd_id= getIntent().getStringExtra("Prd_id");
            Prd_Code= getIntent().getStringExtra("Prd_Code");
            Itm_name= getIntent().getStringExtra("Itm_name");
            payment_mode= getIntent().getStringExtra("payment_mode");
            transaction_id= getIntent().getStringExtra("transaction_id");

        } else {
            throw new RuntimeException("No customerId has been send via intent");
        }
    }

    private void cast() {

        albView = findViewById(R.id.abl_title);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);

        tvSubCatName = findViewById(R.id.tv_item_sub_category);
        ivCheck = findViewById(R.id.iv_cash_checked_cus_list);
        li_Auto_allocate = findViewById(R.id.li_Auto_allocate);
        tvCatName = findViewById(R.id.tv_item_category);
        tvPrd_Code = findViewById(R.id.tv_item_code);
        tv_no_data = findViewById(R.id.tv_no_data);
        tvItm_name = findViewById(R.id.tv_item_name);
        rvItems = findViewById(R.id.rv_uom_items);
        header = findViewById(R.id.header);
        etComments = findViewById(R.id.et_remark);
        etLpoNumber = findViewById(R.id.et_lpoNumber);
        tvClear = findViewById(R.id.tv_bal_van_qty);
        tv_Level = findViewById(R.id.tv_Level);
        tv_MinVal = findViewById(R.id.tv_MinVal);
        tv_MaxVal = findViewById(R.id.tv_MaxVal);
        tv_calculatedIncentive = findViewById(R.id.tv_calculatedIncentive);
        spReason = findViewById(R.id.sp_reason);
        header = findViewById(R.id.header);
        ll_refresh = findViewById(R.id.ll_refresh);
        btnProceed = findViewById(R.id.btn_proceed_collection_detail);
        progressBar = new ProgressBar(this);

        spReasonList = new ArrayList<>();
        languageManager=new LanguageManager(this);
    }

    private void initValuesToViews() {
        tvActivityTitle.setText(String.format((String) getText(R.string.spcl_price_request)));
        tvPrd_Code.setText(Prd_Code);
        tvItm_name.setText(Itm_name);
        tvCatName.setText(CatName);
        tvSubCatName.setText(SubCatName);
        if (payment_mode.equals(getResources().getString(R.string.hard_cash))) {
            payment_mode="HC";
        } else if (payment_mode.equals(getResources().getString(R.string.online_payment))) {
            payment_mode="OP";
        }
        else if (payment_mode.equals(getResources().getString(R.string.Credit))) {
            payment_mode="CR";
        }
        else if (payment_mode.equals(getResources().getString(R.string.POS))) {
            payment_mode="POS";
        }
if (allocate.equals("Y"))
    ivCheck.setImageResource(R.drawable.checked);
         else
             ivCheck.setImageResource(R.drawable.unchecked);
    }

    private void initCustomerRecyclerView() {
//        SimpleItemAnimator itemAnimator = (SimpleItemAnimator) rvItems.getItemAnimator();
//        itemAnimator.setSupportsChangeAnimations(false);
        LinearLayoutManager layoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
        LinearLayoutManager layoutManager1 = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
        rvItems.setLayoutManager(layoutManager);
        priceChangeAdapter = new SpecialPriceChangeAdapter(this, priceList,allocate);
        rvItems.setAdapter(priceChangeAdapter);
        header.setLayoutManager(layoutManager1);
        specialPriceIncetiveAdapter = new SpecialPriceIncetiveAdapter(this, insList,allocate);
        header.setAdapter(specialPriceIncetiveAdapter);
    }

    private void setSpinnerReason() {
        try{
        spReasonList.clear();
        ArrayList<ReasonModel> location = ReasonTableAdapter.getAllReason("PU");
        SpinnerDataModel dataModel = new SpinnerDataModel();
        dataModel.setId("0");
        dataModel.setName(getResources().getString(R.string.select_reasons));
        spReasonList.add(dataModel);
        for (int i = 0; i < location.size(); i++) {
            SpinnerDataModel data = new SpinnerDataModel();
            data.setId(location.get(i).getId());
            if(languageManager.getLang().equals("en"))
            data.setName(location.get(i).getReason());
            else
                data.setName(location.get(i).getArabicReason());

            spReasonList.add(data);
        }
        spReasonAdapter = new SpinnerAdapter(this,spReasonList);
        spReason.setAdapter(spReasonAdapter);
        if (!(reasonId.equals("0"))) {
            spReason.setSelection(getIndex(spReason, reasonId));
        }
        }
        catch (Exception e){
            showAlertDialog("Alert", String.valueOf(e), "OK", "","");
        }
    }
    private void upload() {
        progressBar.setCancelable(false);
        progressBar.show();
        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URLNEW + KPIFSPdIncentivePHP)
                .setTag(KPISPIncentiveTag)
                .setListener(this)
                .setKeys(KPISPIncentiveRequestKeys)
                .setValues(new String[]{ LoginSharedPref.getRouteId(),Prd_id,spJson()
                        //"63","434","175","170"
                })
                .setSupplementary(null)
                .setLogfile(true)
                .start();
    }


    private String spJson() {
        priceList1.clear();
        for (int i = 0; i < priceList.size(); i++) {
            if (!priceList.get(i).getUpdatePrice().equals("0") && !priceList.get(i).getUpdatePrice().equals("")){
                priceList1.add(priceList.get(i));
            }
        }
        JSONObject obj;
        JSONArray jsonArray = new JSONArray();
        for (int i = 0; i < priceList1.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("stdPrice", priceList1.get(i).getStdPrice());
                obj.put("splprice", priceList1.get(i).getUpdatePrice());
                obj.put("uom", priceList1.get(i).getUomId());
            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        Loggable.d("spJson: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);

    }


    private int getIndex(Spinner spinner, String myString){
        for (int i=0;i<spinner.getCount();i++){
            //if (spinner.getItemAtPosition(i).toString().equalsIgnoreCase(myString)){
            if(spReasonList.get(i).getId().equals(myString)){
                return i;
            }
        }
        return 0;
    }

    private void getItemData() {
        list.clear();
        priceList.clear();

            {
            list = RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpcSpReq(Prd_id, customer_id, payment_mode);
            for (int i = 0; i < list.size(); i++) {
                // if((Double.parseDouble(caseQty)>0 && higherUom.equals(list.get(i).getUomID()) || (Double.parseDouble(pieceQty)>0 && lowerUom.equals(list.get(i).getUomID())))) {
                PriceChangeDataModel model = new PriceChangeDataModel();
                model.setUomName(list.get(i).getUomName());
                model.setStdPrice(RouteItemsSelUOMTableAdapter.getUomPrice(Prd_id, list.get(i).getUomID()));
                model.setSpclPrice(list.get(i).getPrice());
                model.setUomId(list.get(i).getUomID());
                model.setUomUpc(list.get(i).getUpc());
                model.setReturnPrice(list.get(i).getReturnPrice());
                Double csHigherPercent = Double.parseDouble(list.get(i).getPrice()) + ((Double.parseDouble(list.get(i).getPrice()) * Double.parseDouble("10")) / 100.00);
                Double csLowerPercent = Double.parseDouble(list.get(i).getPrice()) - ((Double.parseDouble(list.get(i).getPrice()) * Double.parseDouble("5")) / 100.00);
                model.setPriceRange((String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", csLowerPercent) + "-" + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", csHigherPercent)));
                model.sethPercentRange(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", csHigherPercent));
                model.setlPercentRange(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", csLowerPercent));
                model.setUpdatePrice(list.get(i).getUpdatePrice());
                priceList.add(model);
                //}
            }
        }
        priceChangeAdapter.notifyDataSetChanged();

     //   tvPriceDesc.setText("Price Update Range  : Min - "+lLimit+"% Max - "+hLimit+"%");
        // getPriceRange();

    }
    private void getClear() {
        list.clear();
        priceList.clear();

            {
            list = RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpcSpReq(Prd_id, customer_id, payment_mode);
            for (int i = 0; i < list.size(); i++) {
                // if((Double.parseDouble(caseQty)>0 && higherUom.equals(list.get(i).getUomID()) || (Double.parseDouble(pieceQty)>0 && lowerUom.equals(list.get(i).getUomID())))) {
                PriceChangeDataModel model = new PriceChangeDataModel();
                model.setUomName(list.get(i).getUomName());
                model.setStdPrice(RouteItemsSelUOMTableAdapter.getUomPrice(Prd_id, list.get(i).getUomID()));
                model.setSpclPrice(list.get(i).getPrice());
                model.setUomId(list.get(i).getUomID());
                model.setUomUpc(list.get(i).getUpc());
                model.setReturnPrice(list.get(i).getReturnPrice());
                Double csHigherPercent = Double.parseDouble(list.get(i).getPrice()) + ((Double.parseDouble(list.get(i).getPrice()) * Double.parseDouble("10")) / 100.00);
                Double csLowerPercent = Double.parseDouble(list.get(i).getPrice()) - ((Double.parseDouble(list.get(i).getPrice()) * Double.parseDouble("5")) / 100.00);
                model.setPriceRange((String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", csLowerPercent) + "-" + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", csHigherPercent)));
                model.sethPercentRange(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", csHigherPercent));
                model.setlPercentRange(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", csLowerPercent));
                model.setUpdatePrice("0");
                priceList.add(model);
                //}
            }
        }
        priceChangeAdapter.notifyDataSetChanged();

     //   tvPriceDesc.setText("Price Update Range  : Min - "+lLimit+"% Max - "+hLimit+"%");
        // getPriceRange();

    }

    private void listener(){
        rlBack.setOnClickListener(view -> {
            finish();
        });
        tvClear.setOnClickListener(view -> {

            getClear();
            insList.clear();
            specialPriceIncetiveAdapter.notifyDataSetChanged();
            tv_no_data.setVisibility(View.VISIBLE);
        });

        li_Auto_allocate.setOnClickListener(new View.OnClickListener() {
            @RequiresApi(api = Build.VERSION_CODES.O)
            @Override
            public void onClick(View v) {
                Log.d("test","Clicked");
                if(allocate.equals("Y")) {
                    allocate = "N";
                    ivCheck.setImageResource(R.drawable.unselected);

                }else{
                    allocate = "Y";
                    ivCheck.setImageResource(R.drawable.checked);

                }
                priceChangeAdapter.updateAllocateValue(allocate);
            }
        });
        ll_refresh.setOnClickListener(new View.OnClickListener() {
            @RequiresApi(api = Build.VERSION_CODES.O)
            @Override
            public void onClick(View v) {
                insList.clear();
                upload();

            }
        });

    btnProceed.setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            boolean hasUpdatedPrice = false;
            for (PriceChangeDataModel item : priceList) {  // Replace 'Item' with your actual model class
                if (item.getUpdatePrice() != null && !item.getUpdatePrice().isEmpty()) {
                    if (Float.parseFloat(item.getUpdatePrice())>0) {
                        hasUpdatedPrice = true;
                        break; // Exit loop early since we found a value}
                    }
                }
            }
            if (!hasUpdatedPrice)
                showAlertDialog("", getResources().getString(R.string.You_have_not_added_a_single_Item), getResources().getString(R.string.Ok), "", "");
            else if (reasonId.equals("0"))
                showAlertDialog("", getResources().getString(R.string.Please_select_reason), getResources().getString(R.string.Ok), "", "");
//            else if (isEmpty(etComments.getText().toString().trim()))
//                showAlertDialog("", getResources().getString(R.string.Please_add_Remark), getResources().getString(R.string.Ok), "", "");
            else
            showAlertDialog("", getResources().getString(R.string.Do_you_wish_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "proceed");
            }




    });
        spReason.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {

                reasonId=spReasonList.get(position).getId();

            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }
        });

    }


    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }
    private void saveData() {
      //  PriceChangeTempTableAdapter.insertPriceChange(model);
        SpecialPricerRequestTableAdapter.deleteByPrdID(Prd_id);
        SpecialPricerRequestTableAdapter.insertPriceChange(priceList,reasonId,etComments.getText().toString(),Prd_id,customer_id,transaction_id,allocate);
        finish();
    }
    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        if (String.valueOf(tag).equals("proceed")) {
            saveData();


        }


    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onPointerCaptureChanged(boolean hasCapture) {

    }

    @Override
    public void priceChange(String val, int pos, int Valpos) {
        if (val.isEmpty()) return;

        double singlePrice = Double.parseDouble(val) / Double.parseDouble(priceList.get(Valpos).getUomUpc());

        for (int i = 0; i < priceList.size(); i++) {
            double newPrice = singlePrice * Double.parseDouble(priceList.get(i).getUomUpc());
            String formattedPrice = String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", newPrice);

// Remove trailing zeros **only if the number is whole**
            if (formattedPrice.contains(".")) {
                formattedPrice = formattedPrice.replaceAll("\\.?0+$", "");
            }

            if (i != Valpos) { // Update only other affected items
                priceList.get(i).setUpdatePrice(String.valueOf(formattedPrice));

                int finalI = i;
                new Handler(Looper.getMainLooper()).post(() -> priceChangeAdapter.notifyItemChanged(finalI));
            }
            else
                priceList.get(i).setUpdatePrice(val);
        }

//        // Update the current item (ensure smooth updates)
//        new Handler(Looper.getMainLooper()).post(() -> priceChangeAdapter.notifyItemChanged(Valpos));
    }

    @Override
    public void callIncentive() {

    }


    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (String.valueOf(tag).equals(KPISPIncentiveTag)) {
            if (response.contains(Constants.JSON_NO_DATA)) {
                insList.clear();
                specialPriceIncetiveAdapter.notifyDataSetChanged();
                tv_no_data.setVisibility(View.VISIBLE);
                if (progressBar.isShowing())
                    progressBar.dismiss();

            } else {
                if (progressBar.isShowing())
                    progressBar.dismiss();
                String[][] res = CustomVolleyRequest.returnResponse(response, KPISPRequestJson
                        ,
                        Constants.JSON_ARRAY_RESULT);
                insList.clear();
                for (int i = 0; i < res.length; i++)
                {

                    // RotCode,RotName,CusCode,CusName,StartDate,EndDate,Name,PrdName,PrdCode,ComName,ComCode;
                    IncentiveArrayList model = new IncentiveArrayList();

                    model.setPrd_id(Prd_id);
                    model.setUom(uomName);
                    model.setLevel(res[i][0]);
                    model.setMinPercent(res[i][1] );
                    model.setMaxPercent(res[i][2] );
                    model.setIncentive(res[i][3] );
                    model.setPricePercentDiff(res[i][3] );
                    insList.add(model);


                };
                tv_no_data.setVisibility(View.GONE);
                specialPriceIncetiveAdapter.notifyDataSetChanged();

                //                    model.setComName(res[i][9]);
//                    model.setComCode(res[i][10]);




            }

        }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {
        if (String.valueOf(tag).equals(KPISPIncentiveTag)) {
            if (progressBar.isShowing())
                progressBar.dismiss();
        }
    }



}