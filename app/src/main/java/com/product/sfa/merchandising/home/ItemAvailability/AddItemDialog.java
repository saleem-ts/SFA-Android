package com.product.sfa.merchandising.home.ItemAvailability;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.Log;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.Models.AddItemDetailDataModel;
import com.product.sfa.R;
import com.product.sfa.adapters.AddItemDetailAdapter;
import com.product.sfa.merchandising.ItemPricing.ItemPricingListener;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.customtoast.CustomToast;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerDataModel;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.ItemPricingTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.BrandTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CategoryTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.ProductUomTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SubCategoryTableAdapter;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ItemPricingModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import javax.annotation.Nullable;

public class AddItemDialog extends DialogFragmentChild implements CustomAlertDialog.OnAlertButtonClickListeners{

    RelativeLayout rl_add_item_dialog_parent;
    TextView tvItemName, tvItemCode, tvCategory, tvSubcategory,tvBrandName;
    RecyclerView rvAddItemDetail;
    TextView btnCancel, btnSubmit;
    ImageView ivAddNewItemDetail;
    LinearLayout linAddNewLayout;
    ArrayList<AddItemDetailDataModel> list;
    ArrayList<ItemPricingModel> listItem;
    ArrayList<String> uomIDForItem;
    ArrayList<SpinnerDataModel> spinnerData;
    View view;
    String itemName, itemCategory, itemCode, itemSubCategory, itemSellPrice, itemID, cusID,itemUomID,
            brandID, transID,brandName;
    AddItemDetailAdapter adapter;
    Context mContext;
    BroadcastReceiver broadcast_reciever;

    ItemPricingListener listener;

    LanguageManager languageManager;


    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        listener = (ItemPricingListener) context;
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


    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.dialog_add_item, container, false);
        Bundle bundle = getArguments();


        itemName = bundle.getString("itemName");
        brandName = bundle.getString("brandName");
        itemID = bundle.getString("itemID");
        itemCategory = bundle.getString("itemCategory");
        itemSubCategory = bundle.getString("itemSubCategory");
        itemSellPrice = bundle.getString("itemSellPrice");
        itemCode = bundle.getString("itemCode");
        brandID = bundle.getString("brandID");
        cusID = bundle.getString("cusID");
        transID = bundle.getString("transID");
//        Loggable.d("name", itemName);
//        Loggable.d("cat", itemCategory);
//        Loggable.d("code", itemCode);
//        Loggable.d("subcat", itemSubCategory);

        // itemUomID = bundle.getString("itemUomID");
        CustomerItemsTableAdapter.init(mContext.getApplicationContext());
        ProductUomTableAdapter.init(mContext.getApplicationContext());
        ItemPricingTableAdapter.init(mContext.getApplicationContext());
        CategoryTableAdapter.init(mContext.getApplicationContext());
        SubCategoryTableAdapter.init(mContext.getApplicationContext());
        BrandTableAdapter.init(mContext.getApplicationContext());
        ItemsUOMTableAdapter.init(mContext.getApplicationContext());
        RouteItemsSelUOMTableAdapter.init(mContext.getApplicationContext());

        initView(view);
        return view;
    }

    @Override
    public void onResume() {
        super.onResume();
    }
    //    @Override
//    public void onCreate(Bundle savedInstanceState) {
//        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_ADJUST_RESIZE);
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.dialog_add_item);
//        initView();
//        setupUI(rl_add_item_dialog_parent);
//    }

    @Override
    public void onDestroy() {
        listener = null;
        super.onDestroy();
    }

    private void initView(View view) {
        cast(view);
        listener();
        loadDataIfAlreadyAdded();
        loadDataToViews();
        initRecyclerView();
    }

    private void cast(View view) {

        rl_add_item_dialog_parent = view.findViewById(R.id.rl_add_item_dialog_parent_fragment);
        tvItemCode = view.findViewById(R.id.tv_item_code_value_item_pricing_adapter_fragment);
        // tvCategory = view.findViewById(R.id.tv_item_category);
        tvBrandName = view.findViewById(R.id.tv_item_brand_item_pricing);
        // tvSubcategory = view.findViewById(R.id.tv_item_sub_category);
        tvItemName = view.findViewById(R.id.tv_item_name_item_pricing_adapter_fragment);
        rvAddItemDetail = view.findViewById(R.id.rv_item_detail_item_pricing_fragment);
        btnSubmit = view.findViewById(R.id.btn_add_item_submit_item_pricing_fragment);
        btnCancel = view.findViewById(R.id.btn_add_item_cancel_item_pricing_fragements);
        ivAddNewItemDetail = view.findViewById(R.id.iv_add_new_item_detail_item_pricing_fragment);
        linAddNewLayout = view.findViewById(R.id.ll_add_new_detail_layout_fragment);
        list = new ArrayList<>();
        listItem = new ArrayList<>();
        uomIDForItem = new ArrayList<>();
        spinnerData = new ArrayList<>();

    }

    private void listener() {

        btnCancel.setOnClickListener(v -> {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.do_u_want_to_exit),  getResources().getString(R.string.yes),  getResources().getString(R.string.no), "back");
//            LocalBroadcastManager.getInstance(mContext)
//                    .unregisterReceiver(broadcast_reciever);
//            dismiss();
        });
        // checkIfPriceFilled() &&

        btnSubmit.setOnClickListener(v -> {
            if (checkIfDuplicateUomPresent()) {
                Toast.makeText(mContext, getResources().getString(R.string.Pls_remove_duplicate_data), Toast.LENGTH_SHORT).show();
            }
            else {
                InsertAddedItemDetailsToDB();

            }
        });

        linAddNewLayout.setOnClickListener(v -> {
//            if (list.size() >0) {
            if (isDataChangeInAddNew()) {
                if (checkIfDuplicateUomPresent()) {
                    Toast.makeText(mContext, getResources().getString(R.string.Pls_remove_duplicate_data), Toast.LENGTH_SHORT).show();
                }
                else {
                    loadUomData();
                    adapter.notifyItemChanged(list.size());
                }
            }
//                loadUomData();
//                adapter.notifyItemChanged(list.size());
//            }

        });
        broadcast_reciever = new BroadcastReceiver() {
            @Override
            public void onReceive(Context arg0, Intent intent) {
                String action = intent.getAction();
                if (action.equals("uomRemove")) {
                    String pos1 = intent.getExtras().getString("pos");
                    // if (Integer.parseInt(pos1) > 0) {
                    if (list.size() > 1) {
                        if (list.get(Integer.parseInt(pos1)).getId() > 0) {
                            ItemPricingTableAdapter.removeItemPricingWithID(String.valueOf(list.get(Integer.parseInt(pos1)).getId()));
                        }
                        adapter.removeItem(Integer.parseInt(pos1));

                    }
                }
            }
        };
        LocalBroadcastManager.getInstance(mContext)
                .registerReceiver(broadcast_reciever, new IntentFilter("uomRemove"));
    }
    public Boolean isDataChangeInAddNew() {
        for (int i = 0; i < list.size(); i++) {
            if (((list.get(i).getRetailPrice().equals("")))) {
                Toast.makeText(mContext, getResources().getString(R.string.Enter_price), Toast.LENGTH_SHORT).show();
            }
            else {
                return true;
            }

        }
        return false;
    }
    private void loadDataIfAlreadyAdded() {

        ArrayList<ItemPricingModel> itemData = ItemPricingTableAdapter.getAllCustomerProducts(cusID, transID, itemID);
        if (itemData.size() > 0) {
//            uomIDForItem.clear();
            uomIDForItem = CustomerItemsTableAdapter.getProductUomIDs(cusID, itemID);
            for (int i = 0; i < itemData.size(); i++) {
                AddItemDetailDataModel data = new AddItemDetailDataModel();
                data.setId(itemData.get(i).getId());
                data.setRetailPrice(itemData.get(i).getRetailPrice());
                data.setSellingPrice(itemData.get(i).getSellPrice());
                Log.d("uom",itemData.get(i).getUom_ID());
                Log.d("uomid",ItemsUOMTableAdapter.getUomNameFromID(itemData.get(i).getUom_ID()));
                data.setSelectedUOMID(itemData.get(i).getUom_ID());
                data.setSelectedHigherUom(itemData.get(i).getUom_ID());
                data.setSelectedUOM(ItemsUOMTableAdapter.getUomNameFromID(itemData.get(i).getUom_ID()));
                data.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(itemID));
//                data.setSelectedHigherUom("0");
//                data.setSelectedLowerUom("0");
//                data.setLowerUpc("0");
//                data.setHigherUpc("0");
                data.setInDB(true);
//                data.setSelectedUOM(ProductUomTableAdapter.getUomNameFromID(itemData.get(i).getUom_ID()));
                list.add(data);
            }
        }
    }

    private void loadDataToViews() {
//        Loggable.d(itemName);
//        Loggable.d(itemCategory);
//        Loggable.d(itemCode);
//        Loggable.d(itemSubCategory);

        tvItemName.setText(itemName);
//        tvSubcategory.setText(itemSubCategory);
        tvBrandName.setText(brandName);
        tvItemCode.setText(itemCode);
    }

    private void loadUomData() {
        uomIDForItem.clear();
//        uomIDForItem = CustomerItemsTableAdapter.getProductUomIDs(cusID, itemID);
//
//
//        // if (list.size() ==0) {
//        if (uomIDForItem.size() > 0) {
        AddItemDetailDataModel data = new AddItemDetailDataModel();
        data.setRetailPrice("");
        data.setSellingPrice(itemSellPrice);
//            data.setSelectedUOM(ItemsUOMTableAdapter.getUomNameFromID(uomIDForItem.get(0)));
//            data.setSelectedUOMID(uomIDForItem.get(0));
        data.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(itemID));
        data.setSelectedHigherUom("0");
        data.setSelectedLowerUom("0");
        data.setLowerUpc("0");
        data.setHigherUpc("0");
        list.add(data);
//        }
//        }
//        for (int i = 0; i < uomIDForItem.size(); i++) {
//            for(int j = 0; j < list.size(); j++){
//                if(list.get(j).getSelectedUOMID().equals(uomIDForItem.get(i))){
//                    uomIDForItem.remove(i);
//                }
//            }
//        }
//        if (list.size() >= uomIDForItem.size()) {
//            linAddNewLayout.setVisibility(View.INVISIBLE);
//        } else {
//            linAddNewLayout.setVisibility(View.VISIBLE);
//        }
    }

    private void initRecyclerView() {
        ArrayList<ItemPricingModel> itemData = ItemPricingTableAdapter.getAllCustomerProducts(cusID, transID, itemID);
        if(!(itemData.size() > 0)) {
            loadUomData();
        }
        LinearLayoutManager layoutManager = new LinearLayoutManager(mContext.getApplicationContext(),
                LinearLayoutManager.VERTICAL, false);
        rvAddItemDetail.setLayoutManager(layoutManager);
        adapter = new AddItemDetailAdapter(getActivity().getApplicationContext(), list, uomIDForItem);
        rvAddItemDetail.setAdapter(adapter);




    }

    private boolean checkIfPriceFilled() {
        boolean flag = false;
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getRetailPrice().length() == 0) {
                new CustomToast.Builder()
                        .with(mContext.getApplicationContext())
                        .setDescription("Price not entered")
                        .setDuration(Toast.LENGTH_SHORT)
                        .setGravity(Gravity.CENTER)
                        .show();
                flag = false;
                break;
            } else {
                flag = true;
            }
        }
        return flag;
    }

    private boolean checkIfDuplicateUomPresent() {
//
        for (int i = 0; i < list.size() - 1; i++) {
            if (list.get(list.size() - 1).getSelectedHigherUom().equals(list.get(i).getSelectedHigherUom())) {
                return true;
            }
        }
        return false;
    }

//

    @SuppressLint("ClickableViewAccessibility")
    public void setupUI(View view) {

        //Set up touch listener for non-text box views to hide keyboard.
        if (!(view instanceof EditText)) {

            view.setOnTouchListener((v, event) -> {
                // hideSoftKeyboard(v);
                return false;
            });
        }

        //If a layout container, iterate over children and seed recursion.
        if (view instanceof ViewGroup) {

            for (int i = 0; i < ((ViewGroup) view).getChildCount(); i++) {

                View innerView = ((ViewGroup) view).getChildAt(i);

                setupUI(innerView);
            }
        }
    }

    private void InsertAddedItemDetailsToDB() {
        if (list.size() > 0) {

            for (int i = 0; i < list.size(); i++) {

                ItemPricingModel data = new ItemPricingModel();
                ItemPricingTableAdapter.deleteRowAlreadyExits(cusID,transID,itemID,list.get(i).getSelectedUOMID());
                data.setUom_ID(list.get(i).getSelectedUOMID());
                if(list.get(i).getRetailPrice().equals("")){
                    data.setRetailPrice("0");
                }
                else {
                    data.setRetailPrice(list.get(i).getRetailPrice());
                }
                data.setSellPrice(list.get(i).getSellingPrice());
                data.setBrandID(brandID);
                // if (languageManager.getLang().equals("en")){
//                data.setSct_ID(SubCategoryTableAdapter.getSubCatIDFromName(itemSubCategory));
//                data.setCat_ID(CategoryTableAdapter.getCatIDFromName(itemCategory));
                data.setSct_ID(itemSubCategory);
                data.setCat_ID(itemCategory);

//                Log.d("sub",SubCategoryTableAdapter.getSubCatIDFromName(itemSubCategory));
//                Log.d("cat",CategoryTableAdapter.getCatIDFromName(itemCategory));
                /*}
                else{
                data.setSct_ID(SubCategoryTableAdapter.getSubCatIDFromArabicName(itemSubCategory));
                data.setCat_ID(CategoryTableAdapter.getCatIDFromArabicName(itemCategory));}*/
                data.setCusID(cusID);
                data.setPrd_Name(itemName);
                data.setPrd_ID(itemID);
                data.setTransaction_ID(transID);
                data.setPrd_code(itemCode);
                listItem.add(data);
            }
            ItemPricingTableAdapter.insertItemPricing(listItem,transID);

            LocalBroadcastManager.getInstance(mContext)
                    .unregisterReceiver(broadcast_reciever);
            listener.reloadData();

            dismiss();
        } else {
            new CustomToast.Builder()
                    .with(mContext.getApplicationContext())
                    .setDescription(getResources().getString(R.string.Please_add_data))
                    .setDuration(Toast.LENGTH_SHORT)
                    .setGravity(Gravity.CENTER)
                    .show();
        }
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(getContext())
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
        if (String.valueOf(tag).equals("back")) {
            LocalBroadcastManager.getInstance(mContext)
                    .unregisterReceiver(broadcast_reciever);
            dismiss();
        }
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}

