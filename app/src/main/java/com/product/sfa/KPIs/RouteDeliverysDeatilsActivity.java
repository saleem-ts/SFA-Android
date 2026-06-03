package com.product.sfa.KPIs;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;

import com.product.sfa.utils.sqlite.adapter.master.RecentOrderDeliveryDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.model.ItemsHigherLowerUOMDataModel;
import com.product.sfa.utils.sqlite.model.RecentSalesHomeModel;
import com.product.sfa.utils.sqlite.model.SalesHeaderDataModel;

import java.util.ArrayList;

public class RouteDeliverysDeatilsActivity extends AppCompact {

    private ArrayList<SalesHeaderDataModel> item_list = new ArrayList<>();
    RecyclerView rvItems;
    View inventView;
    RelativeLayout rlBack,rlClear;
    ImageView ivBack, ivFilter;
    EditText etSearch;
    TextView tvAppBarTitle, tvCusCode, tvCusName, tvTime, tvDate, tvDelType,tvord_qty,tvdel_qty;
    RouteDeliverysDetailsAdapter RouteAdapter;
    String tranNo,salId,paymentmode,custcode,custname,salesdate,salestime,orddelstatus,CusNameArabic;
    String[] ItemName = {"Evion","Divella Pasta"};
    private ArrayList<RecentSalesHomeModel> recent_list = new ArrayList<>();
    private ArrayList<SalesDetailDataModel> sales_details = new ArrayList<>();
    LanguageManager languageManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        RecentOrderDeliveryDetailTableAdapter.init(this);
        RouteItemsSelUOMTableAdapter.init(this);
        RouteItemsTableAdapter.init(this);
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_route_deliverys_deatils);
        getIntentValues();
        cast();
        initValuesToViews();
        initItemsRecylerView();
        lisners();
        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
        tvCusCode.setText(custcode);
        if (languageManager.getLang().equals("en")){
        tvCusName.setText(custname);}
        else{
            tvCusName.setText(CusNameArabic);
        }
        tvDate.setText(salesdate);
       // tvTime.setText(salestime);
        tvTime.setText(tranNo);
        if(orddelstatus.equals("OP"))
        {
            tvDelType.setText(getResources().getString(R.string.not_Delivered));
            tvdel_qty.setVisibility(View.GONE);

        }
        if(orddelstatus.equals("PD"))
        {
            tvDelType.setText(getResources().getString(R.string.partially_Delivered));
            tvdel_qty.setVisibility(View.VISIBLE);

        }
        if(orddelstatus.equals("FD"))
        {
            tvDelType.setText(getResources().getString(R.string.Delivered));
            tvdel_qty.setVisibility(View.VISIBLE);


        }
        if(orddelstatus.equals("ND"))
        {
            tvDelType.setText(getResources().getString(R.string.not_Delivered));
            tvdel_qty.setVisibility(View.GONE);
        }


        if(orddelstatus.equals("OP") || orddelstatus.equals("NP")) {
            getItemData();
        }
        else
        {
            getItemDataOrdervsDelivery();
        }
    }

    private void initValuesToViews() {
        tvAppBarTitle.setText(getResources().getString(R.string.Route_Delivery_Details));
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("salId")) {
            salId = getIntent().getStringExtra("salId");
            tranNo = getIntent().getStringExtra("tranNo");
            paymentmode = getIntent().getStringExtra("paymentmode");
            custcode = getIntent().getStringExtra("custcode");
            custname = getIntent().getStringExtra("custname");
            salesdate = getIntent().getStringExtra("salesdate");
            salestime = getIntent().getStringExtra("salestime");
            orddelstatus = getIntent().getStringExtra("orddelstatus");
            CusNameArabic = getIntent().getStringExtra("CusNameArabic");

        } else {
            throw new RuntimeException("No customerID has been send via intent");
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        salId  = savedInstanceState.getString("salId");
        tranNo  = savedInstanceState.getString("tranNo");
        paymentmode  = savedInstanceState.getString("paymentmode");
        custcode  = savedInstanceState.getString("custcode");
        custname  = savedInstanceState.getString("custname");
        salesdate  = savedInstanceState.getString("salesdate");
        salestime  = savedInstanceState.getString("salestime");
        orddelstatus  = savedInstanceState.getString("orddelstatus");
        CusNameArabic  = savedInstanceState.getString("CusNameArabic");


    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("salId",  salId );
        outState.putString("tranNo",  tranNo );
        outState.putString("paymentmode",  paymentmode );
        outState.putString("custcode",  custcode );
        outState.putString("custname",  custname );
        outState.putString("salesdate",  salesdate );
        outState.putString("salestime",  salestime );
        outState.putString("orddelstatus",  orddelstatus );
        outState.putString("CusNameArabic",  CusNameArabic );
    }
    private void lisners() {
        rlBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                if (etSearch.getText().length() > 0) {
                    rlClear.setVisibility(View.VISIBLE);
                } else {
                    rlClear.setVisibility(View.INVISIBLE);
                }
            }

            @Override
            public void afterTextChanged(Editable editable) {
                if (etSearch.getText().length() > 0) {
                    rlClear.setVisibility(View.VISIBLE);
                    RouteAdapter.updateList(filterSearch(editable.toString().trim()));
                } else {
                    rlClear.setVisibility(View.INVISIBLE);
                    RouteAdapter.updateList(sales_details);
                }
            }

        });
        rlClear.setOnClickListener(view -> {
            etSearch.setText("");
        });
    }


//    private ArrayList<SalesDetailDataModel> filter() {
//        ArrayList<SalesDetailDataModel> filerList = new ArrayList<>();
//        {
//        }
//
//        return filerList;
//    }
    public ArrayList<SalesDetailDataModel> filterSearch(String searchKey) {
        ArrayList<SalesDetailDataModel> list = new ArrayList<>();
        for (int i = 0; i < sales_details.size(); i++) {
            SalesDetailDataModel model = sales_details.get(i);
            if (model.getItm_code().toLowerCase().contains(searchKey) || model.getItm_name().toLowerCase().contains(searchKey)) {
                list.add(model);
            }
        }
        return list;
    }

    private void cast() {
        inventView =findViewById(R.id.rl_route_delivery_details);
        tvAppBarTitle=inventView.findViewById(R.id.tv_activity_title);
        rlBack=inventView.findViewById(R.id.rl_back);
        rlClear=inventView.findViewById(R.id.rel_clear_search_Cus_item_list);

        tvCusCode=inventView.findViewById(R.id.tv_cus_code_route_delivery);
        tvCusName=inventView.findViewById(R.id.tv_cus_name_route_delivery);
        tvDelType=inventView.findViewById(R.id.tv_delivery_type_route_delivery);
        tvDate=inventView.findViewById(R.id.tv_delivery_date_route_delivery);
        tvTime=inventView.findViewById(R.id.tv_delivery_route_delivery);
        tvord_qty=inventView.findViewById(R.id.ord_qty);
        tvdel_qty=inventView.findViewById(R.id.del_qty);
        etSearch=inventView.findViewById(R.id.et_route_deliverys);
        ivFilter=inventView.findViewById(R.id.iv_filter_route_deliverys);
        languageManager= new LanguageManager(this);

    }

    private void getItemData() {

        sales_details.clear();
        recent_list.clear();
        recent_list = RecentOrderDeliveryDetailTableAdapter.getRecentSalesItemsAllitem(salId);

        ArrayList<ItemsHigherLowerUOMDataModel> higheruomlist = new ArrayList<>();
        ArrayList<ItemsHigherLowerUOMDataModel> loweruomlist = new ArrayList<>();
        int higheruom = 1;
        int loweruom = 1;
        for (int i = 0; i < recent_list.size(); i++) {
            SalesDetailDataModel model = new SalesDetailDataModel();
            if (languageManager.getLang().equals("en")){
            model.setItm_name(RouteItemsTableAdapter.getSingleItemName(recent_list.get(i).getCld_itm_id()));}
            else{
            model.setItm_name(RouteItemsTableAdapter.getSingleArabicItemName(recent_list.get(i).getCld_itm_id()));}
            model.setItm_code(recent_list.get(i).getItm_code());
            model.setCaseQty(recent_list.get(i).getCaseQty());
            model.setPieceQty(recent_list.get(i).getPieceQty());
            model.setTrans_type(recent_list.get(i).getTransType());
            model.setOrddelstatus(recent_list.get(i).getOrdDelstatus());
            //model.setCasePrice(RouteItemsSelUOMTableAdapter.getUomPrice(recent_list.get(i).getCld_itm_id(), recent_list.get(i).getH_uom_id()));
            //model.setPiecePrice(RouteItemsSelUOMTableAdapter.getUomPrice(recent_list.get(i).getCld_itm_id(), recent_list.get(i).getL_uom_id()));
            //model.setUpc(recent_list.get(i).getUpc());
            //String enabled = recent_list.get(i).getIsVat();
            //if (enabled.equals("")) {
            //    model.setIsVatEnabled("Y");
            //} else {
            //    model.setIsVatEnabled(enabled);
            //}

            model.setCld_itm_id(recent_list.get(i).getCld_itm_id());

            //model.setSortOrder(Integer.parseInt("0"));
            model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpcForOrderDelivery(salId, recent_list.get(i).getCld_itm_id(), recent_list.get(i).getH_uom_id(), recent_list.get(i).getL_uom_id(), paymentmode, recent_list.get(i).getSalCusId()));
            model.setSelectedHigherUom(recent_list.get(i).getH_uom_id());
            model.setSelectedLowerUom(recent_list.get(i).getL_uom_id());
            model.setHuomname(RouteItemsSelUOMTableAdapter.getUomName(recent_list.get(i).getCld_itm_id(), recent_list.get(i).getH_uom_id()));
            model.setLuomname(RouteItemsSelUOMTableAdapter.getUomName(recent_list.get(i).getCld_itm_id(), recent_list.get(i).getL_uom_id()));
            //model.setVatPercent(recent_list.get(i).getVatPercent());
            //model.setDiscount_od(recent_list.get(i).getDiscount_od());
            //model.setSubtotal_od(recent_list.get(i).getSubtotal_od());
            //model.setVatamount_od(recent_list.get(i).getVatamount_od());

            model.setSoldHuomqty(recent_list.get(i).getSold_h_uom_qty());
            model.setSoldLuomqty(recent_list.get(i).getSold_l_uom_qty());
            model.setSoldHuomid(recent_list.get(i).getSold_h_uom_id());
            model.setSoldLuomid(recent_list.get(i).getSold_l_uom_id());
            model.setSoldHuomname(RouteItemsSelUOMTableAdapter.getUomName(recent_list.get(i).getCld_itm_id(), recent_list.get(i).getSold_h_uom_id()));
            model.setSoldLuomname(RouteItemsSelUOMTableAdapter.getUomName(recent_list.get(i).getCld_itm_id(), recent_list.get(i).getSold_l_uom_id()));


            model.setSaleHuomqty(recent_list.get(i).getSale_h_uom_qty());
            model.setSaleLuomqty(recent_list.get(i).getSale_l_uom_qty());
            model.setSaleHuomid(recent_list.get(i).getSale_h_uom_id());
            model.setSaleLuomid(recent_list.get(i).getSale_l_uom_id());
            model.setSaleHuomname(RouteItemsSelUOMTableAdapter.getUomName(recent_list.get(i).getCld_itm_id(), recent_list.get(i).getSale_h_uom_id()));
            model.setSaleLuomname(RouteItemsSelUOMTableAdapter.getUomName(recent_list.get(i).getCld_itm_id(), recent_list.get(i).getSale_l_uom_id()));


            sales_details.add(model);
        }

        RouteAdapter.notifyDataSetChanged(); //notify to the adapater
    }



    private void getItemDataOrdervsDelivery() {

        sales_details.clear();
        recent_list.clear();
        recent_list = RecentOrderDeliveryDetailTableAdapter.getRecentSalesItemsAllitemWithOrdvsDel(salId,orddelstatus);

        ArrayList<ItemsHigherLowerUOMDataModel> higheruomlist = new ArrayList<>();
        ArrayList<ItemsHigherLowerUOMDataModel> loweruomlist = new ArrayList<>();
        int higheruom = 1;
        int loweruom = 1;
        for (int i = 0; i < recent_list.size(); i++) {
            SalesDetailDataModel model = new SalesDetailDataModel();
            if (languageManager.getLang().equals("en")){
            model.setItm_name(RouteItemsTableAdapter.getSingleItemName(recent_list.get(i).getCld_itm_id()));}
            else{
                model.setItm_name(RouteItemsTableAdapter.getSingleArabicItemName(recent_list.get(i).getCld_itm_id()));}
            model.setItm_code(recent_list.get(i).getItm_code());
            model.setCaseQty(recent_list.get(i).getCaseQty());
            model.setPieceQty(recent_list.get(i).getPieceQty());

            model.setDelcaseQty(recent_list.get(i).getDelcaseQty());
            model.setDelpieceQty(recent_list.get(i).getDelpieceQty());

            model.setTrans_type(recent_list.get(i).getTransType());
            model.setOrddelstatus(recent_list.get(i).getOrdDelstatus());
            //model.setCasePrice(RouteItemsSelUOMTableAdapter.getUomPrice(recent_list.get(i).getCld_itm_id(), recent_list.get(i).getH_uom_id()));
            //model.setPiecePrice(RouteItemsSelUOMTableAdapter.getUomPrice(recent_list.get(i).getCld_itm_id(), recent_list.get(i).getL_uom_id()));
            //model.setUpc(recent_list.get(i).getUpc());
            //String enabled = recent_list.get(i).getIsVat();
            //if (enabled.equals("")) {
            //    model.setIsVatEnabled("Y");
            //} else {
            //    model.setIsVatEnabled(enabled);
            //}

            model.setCld_itm_id(recent_list.get(i).getCld_itm_id());

            //model.setSortOrder(Integer.parseInt("0"));
            //model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpcForOrderDelivery(salId, recent_list.get(i).getCld_itm_id(), recent_list.get(i).getH_uom_id(), recent_list.get(i).getL_uom_id(), paymentmode, recent_list.get(i).getSalCusId()));
            model.setSelectedHigherUom(recent_list.get(i).getH_uom_id());
            model.setSelectedLowerUom(recent_list.get(i).getL_uom_id());
            model.setHuomname(RouteItemsSelUOMTableAdapter.getUomName(recent_list.get(i).getCld_itm_id(), recent_list.get(i).getH_uom_id()));
            model.setLuomname(RouteItemsSelUOMTableAdapter.getUomName(recent_list.get(i).getCld_itm_id(), recent_list.get(i).getL_uom_id()));
            model.setDelHuomname(RouteItemsSelUOMTableAdapter.getUomName(recent_list.get(i).getCld_itm_id(), recent_list.get(i).getDelh_uom_id()));
            model.setDelLuomname(RouteItemsSelUOMTableAdapter.getUomName(recent_list.get(i).getCld_itm_id(), recent_list.get(i).getDell_uom_id()));


            model.setSoldHuomqty(recent_list.get(i).getSold_h_uom_qty());
            model.setSoldLuomqty(recent_list.get(i).getSold_l_uom_qty());
            model.setSoldHuomid(recent_list.get(i).getSold_h_uom_id());
            model.setSoldLuomid(recent_list.get(i).getSold_l_uom_id());
            model.setSoldHuomname(RouteItemsSelUOMTableAdapter.getUomName(recent_list.get(i).getCld_itm_id(), recent_list.get(i).getSold_h_uom_id()));
            model.setSoldLuomname(RouteItemsSelUOMTableAdapter.getUomName(recent_list.get(i).getCld_itm_id(), recent_list.get(i).getSold_l_uom_id()));


            model.setSaleHuomqty(recent_list.get(i).getSale_h_uom_qty());
            model.setSaleLuomqty(recent_list.get(i).getSale_l_uom_qty());
            model.setSaleHuomid(recent_list.get(i).getSale_h_uom_id());
            model.setSaleLuomid(recent_list.get(i).getSale_l_uom_id());
            model.setSaleHuomname(RouteItemsSelUOMTableAdapter.getUomName(recent_list.get(i).getCld_itm_id(), recent_list.get(i).getSale_h_uom_id()));
            model.setSaleLuomname(RouteItemsSelUOMTableAdapter.getUomName(recent_list.get(i).getCld_itm_id(), recent_list.get(i).getSale_l_uom_id()));


            //model.setVatPercent(recent_list.get(i).getVatPercent());
            //model.setDiscount_od(recent_list.get(i).getDiscount_od());
            //model.setSubtotal_od(recent_list.get(i).getSubtotal_od());
            //model.setVatamount_od(recent_list.get(i).getVatamount_od());
            sales_details.add(model);
        }

        RouteAdapter.notifyDataSetChanged(); //notify to the adapater
    }

    private void initItemsRecylerView() {
        rvItems= findViewById(R.id.rv_route_delivery_details);
        setCustomerLayoutManager();
        RouteAdapter= new RouteDeliverysDetailsAdapter( this,  sales_details);
        rvItems.setAdapter(RouteAdapter);
    }

    private void setCustomerLayoutManager() {
        rvItems.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

}