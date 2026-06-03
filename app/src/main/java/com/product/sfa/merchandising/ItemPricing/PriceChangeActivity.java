package com.product.sfa.merchandising.ItemPricing;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;

import android.content.Intent;
import android.os.Bundle;

import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.promotion.PromotionListDataModel;
import com.product.sfa.promotion.PromotionListItemActivity;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;

import com.product.sfa.utils.sqlite.adapter.PriceChangeTempOrderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TemporaryOrderRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.PromotionTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.squareup.picasso.Picasso;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class PriceChangeActivity extends AppCompact implements CustomAlertDialog.OnAlertButtonClickListeners{
    TextView tvItemCode, tvItemName,tvTitle,tvPriceDesc,tvNoPriceChangeTxt;
    RelativeLayout rlBack,rlUomDetails;
    RelativeLayout rlButton;
    View albView;
    Button btnUpdate,btnCancel;
    CardView btnPromoDetail;
    RecyclerView rvItems;
    private ArrayList<PromotionListDataModel> pomotionList = new ArrayList<>();
    ImageView ivImage;
    String itemId,itemCode,itemName,itemImage,cusID,
            paymentType,hLimit,lLimit,isApproved,caseQty,pieceQty,higherUom,lowerUom,catID,sub_catID,etSearch;
    int confirmFlag=0;
    String cusData,fromPage;
    CustomerDataModel cusDataModel;
    Animation fadeInAnimation;
    ArrayList<SpinnerDataModelUOM> list = new ArrayList<>();
    ArrayList<PriceChangeDataModel> priceList = new ArrayList<>();

    PriceChangeAdapter priceChangeAdapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try {
            PriceChangeTempOrderTableAdapter.init(this);
            CustomerTableAdapter.init(this);
            PromotionTableAdapter.init(this);
            RouteItemsTableAdapter.init(this);
            TemporaryOrderRequestTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_price_change);
            getIntentValues();
            cast();
            initValuesToValues();
            initCustomerRecyclerView();
            getItemData();
            listeners();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }



    private void initValuesToValues() {
        try {
            tvItemCode.setText(itemCode);
            tvItemName.setText(itemName);
            tvTitle.setText(getResources().getString(R.string.item_detail));
            hLimit = RouteItemsTableAdapter.getPrdHigherPercent(itemId);
            lLimit = RouteItemsTableAdapter.getPrdLowerPercent(itemId);
            //if(hLimit.equals("0") && lLimit.equals("0")){
            cusData = CustomerTableAdapter.getIsPriceChange(cusID);
            if (cusData.equals("Y")) {
                if (isApproved.equals("0") || isApproved.equals("R") || isApproved.equals("")) {
                    if (Double.parseDouble(hLimit) > 0 || Double.parseDouble(lLimit) > 0) {
                        if (Double.parseDouble(caseQty) > 0 || Double.parseDouble(pieceQty) > 0) {
                            tvPriceDesc.setVisibility(View.VISIBLE);
                            rlUomDetails.setVisibility(View.VISIBLE);
                            rlButton.setVisibility(View.VISIBLE);
                            tvNoPriceChangeTxt.setVisibility(View.GONE);
                        } else {
                            if (PriceChangeTempOrderTableAdapter.IsPriceChange() > 0) {
                                tvPriceDesc.setVisibility(View.VISIBLE);
                                rlUomDetails.setVisibility(View.VISIBLE);
                                rlButton.setVisibility(View.VISIBLE);
                                tvNoPriceChangeTxt.setVisibility(View.GONE);
                            } else {
                                tvNoPriceChangeTxt.setVisibility(View.VISIBLE);
                                tvPriceDesc.setVisibility(View.GONE);
                                rlUomDetails.setVisibility(View.GONE);
                                rlButton.setVisibility(View.GONE);
                            }
                        }

                    } else {
                        tvPriceDesc.setVisibility(View.GONE);
                        rlUomDetails.setVisibility(View.GONE);
                        rlButton.setVisibility(View.GONE);
                        tvNoPriceChangeTxt.setVisibility(View.GONE);
                    }
                } else {
                    tvPriceDesc.setVisibility(View.VISIBLE);
                    rlUomDetails.setVisibility(View.VISIBLE);
                    rlButton.setVisibility(View.GONE);
                    tvNoPriceChangeTxt.setVisibility(View.GONE);
                }
            } else {
                tvPriceDesc.setVisibility(View.GONE);
                rlUomDetails.setVisibility(View.GONE);
                rlButton.setVisibility(View.GONE);
                tvNoPriceChangeTxt.setVisibility(View.GONE);
            }
            if (fromPage.equals("order")) {
                ivImage.setVisibility(View.VISIBLE);
                CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
                if (status.isConnected() != null) {
                    if (!itemImage.equals("")) {
                        Picasso.get().load(itemImage).into(ivImage);
                    } else {
                        ivImage.setImageDrawable(getResources().getDrawable(R.drawable.image, null));

                    }
                } else {
                    Toast.makeText(getApplicationContext(), getResources().getString(R.string.No_internet_connection), Toast.LENGTH_SHORT).show();

                }
            } else {
                ivImage.setVisibility(View.GONE);
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }


    }


    private void getIntentValues() {
        if (getIntent().hasExtra("itemId")) {
            itemId = getIntent().getStringExtra("itemId");
            itemCode = getIntent().getStringExtra("itemCode");
            itemName = getIntent().getStringExtra("itemName");
            cusID = getIntent().getStringExtra("cusId");
            paymentType = getIntent().getStringExtra("payType");
            itemImage = getIntent().getStringExtra("item_image");
            fromPage = getIntent().getStringExtra("fromPage");
            isApproved = getIntent().getStringExtra("isApproved");
            caseQty = getIntent().getStringExtra("caseQty");
            pieceQty = getIntent().getStringExtra("pieceQty");
            higherUom = getIntent().getStringExtra("higherUom");
            lowerUom = getIntent().getStringExtra("lowerUom");
            catID = getIntent().getStringExtra("catID");
            sub_catID = getIntent().getStringExtra("sub_catID");
            etSearch = getIntent().getStringExtra("etSearch");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_ID_has_been_send_via_intent));
        }

    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        itemId = savedInstanceState.getString("itemId");
        itemCode = savedInstanceState.getString("itemCode");
        itemName = savedInstanceState.getString("itemName");
        cusID = savedInstanceState.getString("cusId");
        paymentType = savedInstanceState.getString("payType");
        itemImage = savedInstanceState.getString("item_image");
        fromPage = savedInstanceState.getString("fromPage");
        isApproved = savedInstanceState.getString("isApproved");
        caseQty = savedInstanceState.getString("caseQty");
        pieceQty = savedInstanceState.getString("pieceQty");
        higherUom = savedInstanceState.getString("higherUom");
        lowerUom = savedInstanceState.getString("lowerUom");
        catID = savedInstanceState.getString("catID");
        sub_catID = savedInstanceState.getString("sub_catID");
        etSearch = savedInstanceState.getString("etSearch");

    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("itemId", itemId);
        outState.putString("itemCode", itemCode);
        outState.putString("itemName", itemName);
        outState.putString("cusId", cusID);
        outState.putString("payType", paymentType);
        outState.putString("item_image", itemImage);
        outState.putString("fromPage",fromPage);
        outState.putString("isApproved",isApproved);
        outState.putString("caseQty",caseQty);
        outState.putString("pieceQty",pieceQty);
        outState.putString("higherUom",higherUom);
        outState.putString("lowerUom",lowerUom);
        outState.putString("catID",catID);
        outState.putString("sub_catID",sub_catID);
        outState.putString("etSearch",etSearch);
    }

    private void cast() {
        try {
            albView = findViewById(R.id.abl_title);
            rlBack = albView.findViewById(R.id.rl_back);
            tvTitle = albView.findViewById(R.id.tv_activity_title);
            tvItemCode = findViewById(R.id.tv_item_code);
            tvItemName = findViewById(R.id.tv_item_name);
            rvItems = findViewById(R.id.rv_uom_items);
            ivImage = findViewById(R.id.iv_item);

            btnUpdate = findViewById(R.id.btn_confirm);
            btnCancel = findViewById(R.id.btn_cancel);
            btnPromoDetail = findViewById(R.id.cv_promo_details);

            tvPriceDesc = findViewById(R.id.tv_item_price_update_desc);
            rlUomDetails = findViewById(R.id.rl_uom);
            rlButton = findViewById(R.id.rl_button);

            tvNoPriceChangeTxt = findViewById(R.id.tv_no_price_change);
            fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }
    private void initCustomerRecyclerView() {
        try {
            SimpleItemAnimator itemAnimator = (SimpleItemAnimator) rvItems.getItemAnimator();
            itemAnimator.setSupportsChangeAnimations(false);
            LinearLayoutManager layoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
            rvItems.setLayoutManager(layoutManager);
            priceChangeAdapter = new PriceChangeAdapter(this, priceList, caseQty, pieceQty, higherUom, lowerUom);
            rvItems.setAdapter(priceChangeAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }
    private void getItemData() {
//        list.clear();
//        if(PriceChangeTempOrderTableAdapter.IsItemExistsInDb(itemId) > 0){
//            list =  PriceChangeTempOrderTableAdapter.getPriceChangeData(itemId);
//            for(int i=0;i<list.size();i++){
//                PriceChangeDataModel model = new PriceChangeDataModel();
//                model.setUomName(list.get(i).getUomName());
//                model.setStdPrice(RouteItemsSelUOMTableAdapter.getUomPrice(itemId,list.get(i).getUomID()));
//                model.setSpclPrice(list.get(i).getSpclPrice());
//                model.setUomId(list.get(i).getUomID());
//                model.setUomUpc(list.get(i).getUpc());
//                model.setReturnPrice(list.get(i).getReturnPrice());
//                Double csHigherPercent = Double.parseDouble(list.get(i).getSpclPrice())+((Double.parseDouble(list.get(i).getSpclPrice())*Double.parseDouble(hLimit))/100.00);
//                Double csLowerPercent = Double.parseDouble(list.get(i).getSpclPrice())-((Double.parseDouble(list.get(i).getSpclPrice())*Double.parseDouble(lLimit))/100.00);
//                model.setPriceRange((String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", csLowerPercent) +"-"+String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", csHigherPercent)));
//                model.sethPercentRange(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",csHigherPercent));
//                model.setlPercentRange(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",csLowerPercent));
//                model.setUpdatePrice(list.get(i).getPrice());
//                priceList.add(model);
//            }
//        }
//        else {
//            list = RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpcPAYTYPE(itemId, cusID, paymentType);
//            for (int i = 0; i < list.size(); i++) {
//                PriceChangeDataModel model = new PriceChangeDataModel();
//                model.setUomName(list.get(i).getUomName());
//                model.setStdPrice(RouteItemsSelUOMTableAdapter.getUomPrice(itemId, list.get(i).getUomID()));
//                model.setSpclPrice(list.get(i).getPrice());
//                model.setUomId(list.get(i).getUomID());
//                model.setUomUpc(list.get(i).getUpc());
//                model.setReturnPrice(list.get(i).getReturnPrice());
//                Double csHigherPercent = Double.parseDouble(list.get(i).getPrice()) + ((Double.parseDouble(list.get(i).getPrice()) * Double.parseDouble(hLimit)) / 100.00);
//                Double csLowerPercent = Double.parseDouble(list.get(i).getPrice()) - ((Double.parseDouble(list.get(i).getPrice()) * Double.parseDouble(lLimit)) / 100.00);
//                model.setPriceRange((String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", csLowerPercent) + "-" + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", csHigherPercent)));
//                model.sethPercentRange(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",csHigherPercent));
//                model.setlPercentRange(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f",csLowerPercent));
//                model.setUpdatePrice(list.get(i).getPrice());
//                priceList.add(model);
//            }
//        }

        try {
            list.clear();
            if (PriceChangeTempOrderTableAdapter.IsItemExistsInDb(itemId) > 0) {
                list = PriceChangeTempOrderTableAdapter.getPriceChangeData(itemId);
                for (int i = 0; i < list.size(); i++) {
//                if((Double.parseDouble(caseQty)>0 && higherUom.equals(list.get(i).getUomID()) || (Double.parseDouble(pieceQty)>0 && lowerUom.equals(list.get(i).getUomID())))) {
                    PriceChangeDataModel model = new PriceChangeDataModel();
                    model.setUomName(list.get(i).getUomName());
                    model.setStdPrice(RouteItemsSelUOMTableAdapter.getUomPrice(itemId, list.get(i).getUomID()));
                    model.setSpclPrice(list.get(i).getSpclPrice());
                    model.setUomId(list.get(i).getUomID());
                    model.setUomUpc(list.get(i).getUpc());
                    model.setReturnPrice(list.get(i).getReturnPrice());
                    Double csHigherPercent = Double.parseDouble(list.get(i).getSpclPrice()) + ((Double.parseDouble(list.get(i).getSpclPrice()) * Double.parseDouble(hLimit)) / 100.00);
                    Double csLowerPercent = Double.parseDouble(list.get(i).getSpclPrice()) - ((Double.parseDouble(list.get(i).getSpclPrice()) * Double.parseDouble(lLimit)) / 100.00);
                    model.setPriceRange((String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", csLowerPercent) + "-" + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", csHigherPercent)));
                    model.sethPercentRange(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", csHigherPercent));
                    model.setlPercentRange(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", csLowerPercent));
                    model.setUpdatePrice(list.get(i).getPrice());
                    priceList.add(model);
                    //}
                }
            } else {
                list = RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpcPAYTYPE(itemId, cusID, paymentType);
                for (int i = 0; i < list.size(); i++) {
                    // if((Double.parseDouble(caseQty)>0 && higherUom.equals(list.get(i).getUomID()) || (Double.parseDouble(pieceQty)>0 && lowerUom.equals(list.get(i).getUomID())))) {
                    PriceChangeDataModel model = new PriceChangeDataModel();
                    model.setUomName(list.get(i).getUomName());
                    model.setStdPrice(RouteItemsSelUOMTableAdapter.getUomPrice(itemId, list.get(i).getUomID()));
                    model.setSpclPrice(list.get(i).getPrice());
                    model.setUomId(list.get(i).getUomID());
                    model.setUomUpc(list.get(i).getUpc());
                    model.setReturnPrice(list.get(i).getReturnPrice());
                    Double csHigherPercent = Double.parseDouble(list.get(i).getPrice()) + ((Double.parseDouble(list.get(i).getPrice()) * Double.parseDouble(hLimit)) / 100.00);
                    Double csLowerPercent = Double.parseDouble(list.get(i).getPrice()) - ((Double.parseDouble(list.get(i).getPrice()) * Double.parseDouble(lLimit)) / 100.00);
                    model.setPriceRange((String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", csLowerPercent) + "-" + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", csHigherPercent)));
                    model.sethPercentRange(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", csHigherPercent));
                    model.setlPercentRange(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", csLowerPercent));
                    model.setUpdatePrice(list.get(i).getPrice());
                    priceList.add(model);
                    //}
                }
            }


            priceChangeAdapter.notifyDataSetChanged();

            tvPriceDesc.setText(getResources().getString(R.string.price_update_range) + " " + getResources().getString(R.string.min) + " - " + lLimit + "%" + getResources().getString(R.string.max) + " - " + hLimit + "%");
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
       // getPriceRange();

    }




    private void listeners() {
        try {
            rlBack.setOnClickListener(v -> {
                finish();
            });
            btnCancel.setOnClickListener(v -> {
                finish();
            });
            btnUpdate.setOnClickListener(v -> {
                int flag = 0;
                for (int i = 0; i < priceList.size(); i++) {
                    // if(Double.parseDouble(priceList.get(i).getUpdatePrice()) >0){
                    if (!priceList.get(i).getUpdatePrice().equals("")) {
                        flag = 1;
                    }
                }
                if ((flag == 0)) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.You_have_not_added_a_single_price), getResources().getString(R.string.ok), "", "");
                } else if (checkUpdatedData()) {
                    showAlertDialog("", getResources().getString(R.string.enter_price_within_limit), getResources().getString(R.string.ok), "", "");
                } else {
                    showAlertDialog("", getResources().getString(R.string.Do_you_wish_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "confirm");
                }

            });
            btnPromoDetail.setOnClickListener(v -> {
                btnPromoDetail.startAnimation(fadeInAnimation);
                pomotionList.clear();
                pomotionList.addAll(PromotionTableAdapter.GetAllPromotionsWithqualificationitemexist(cusID, itemId));
                if (pomotionList.size() > 0) {
                    Intent intent = new Intent(this, PromotionListItemActivity.class);
                    intent.putExtra("customer_id", cusID);
                    intent.putExtra("prd_code", itemCode);
                    intent.putExtra("prd_id", itemId);
                    intent.putExtra("promotion_count", String.valueOf(pomotionList.size()));
                    this.startActivity(intent);
                } else {
                    showAlertDialog("", getResources().getString(R.string.No_promotion_for_this_item), getResources().getString(R.string.ok), "", "");
                }
            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }


    }

    private boolean checkUpdatedData() {
        for(int i=0;i<priceList.size();i++) {
            //if(!(priceList.get(i).getUpdatePrice().equals("0.00"))){
            String updatePrice;
            if(priceList.get(i).getUpdatePrice().equals("")){
                updatePrice = "0";
            }
            else {
                updatePrice = priceList.get(i).getUpdatePrice();
            }
            if ((Double.parseDouble(updatePrice) >= Double.parseDouble(priceList.get(i).getlPercentRange())) &&
                    (Double.parseDouble(updatePrice) <= Double.parseDouble(priceList.get(i).gethPercentRange()))) {
                confirmFlag = 1;
            } else {
                confirmFlag = 0;
                break;
            //}
        }

        }

        if(confirmFlag == 0){
            return true;
        }
        else {
            return false;
        }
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

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try {
            if (String.valueOf(tag).equals("confirm")) {
                saveData();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    private void saveData() {
//        ArrayList<PriceChangeDataModel> model = new ArrayList<>();
//        for (int i = 0; i < priceList.size(); i++) {
//                PriceChangeDataModel data = new PriceChangeDataModel();
//                data.setItemId(itemId);
//                data.setUomId(priceList.get(i).getUomId());
//                data.setUomName(priceList.get(i).getUomName());
//                data.setSpclPrice(priceList.get(i).getSpclPrice());
////                if(priceList.get(i).getUpdatePrice().equals("0.00")){
////                    data.setUpdatePrice(priceList.get(i).getSpclPrice());
////                }
////                else {
//                    data.setUpdatePrice(String.format(Locale.US,"%."+ StartEndDayProcessSharedPref.getDecimalcount()+"f", Double.parseDouble(priceList.get(i).getUpdatePrice())));
////                }
//                data.setUomUpc(priceList.get(i).getUomUpc());
//                data.setReturnPrice(priceList.get(i).getReturnPrice());
//                data.setIsChanged("N");
//                model.add(data);
//        }

        try {

            ArrayList<PriceChangeDataModel> model = new ArrayList<>();
            for (int i = 0; i < priceList.size(); i++) {
                PriceChangeDataModel data = new PriceChangeDataModel();
                data.setItemId(itemId);
                data.setUomId(priceList.get(i).getUomId());
                data.setUomName(priceList.get(i).getUomName());
                data.setSpclPrice(priceList.get(i).getSpclPrice());
//                if(priceList.get(i).getUpdatePrice().equals("0.00")){
//                    data.setUpdatePrice(priceList.get(i).getSpclPrice());
//                }
//                else {
                data.setUpdatePrice(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(priceList.get(i).getUpdatePrice())));
//                }
                data.setUomUpc(priceList.get(i).getUomUpc());
                data.setReturnPrice(priceList.get(i).getReturnPrice());
                cusDataModel = CustomerTableAdapter.getSingleCustomerType(cusID);
                if (cusDataModel.getRcs_enable_price_change().equals("Y")) {
                    data.setIsApproved("N");
                } else {
                    data.setIsApproved("Y");
                }
                if (Double.parseDouble(priceList.get(i).getSpclPrice()) == Double.parseDouble(priceList.get(i).getUpdatePrice())) {
                    data.setIsChanged("N");
                } else {
                    int itemExist = TemporaryOrderRequestTableAdapter.IsItemExistsInDb(itemId);
                    if (itemExist > 0) {
                        if (higherUom.equals(priceList.get(i).getUomId())) {
                            TemporaryOrderRequestTableAdapter.updateHigherPrice(itemId, priceList.get(i).getUomId(), String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(priceList.get(i).getUpdatePrice())));
                        } else if (lowerUom.equals(priceList.get(i).getUomId())) {
                            TemporaryOrderRequestTableAdapter.updateLowerPrice(itemId, priceList.get(i).getUomId(), String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(priceList.get(i).getUpdatePrice())));
                        }
                    }
                    data.setIsChanged("Y");
                }
                model.add(data);
            }

            PriceChangeTempOrderTableAdapter.insertPriceChange(model);
            finish();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

}