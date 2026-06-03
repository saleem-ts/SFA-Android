package com.product.sfa.merchandisingothers.customerinventory;

import android.app.Dialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;

import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.inventory.InventoryProductDataModel;
import com.product.sfa.customer.customeroperation.inventory.InventoryProductsTableAdapter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.LogFile;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.product.sfa.utils.sqlite.InventoryHeaderDataModel;
import com.product.sfa.utils.sqlite.InventoryHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.InventoryLocationTable;
import com.product.sfa.utils.sqlite.adapter.mechandising.InventoryProductDetailTable;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import javax.annotation.Nullable;

public class CustomerInventoryFragment extends DialogFragmentChild implements CustomAlertDialog.OnAlertButtonClickListeners {

    RelativeLayout rl_add_item_dialog_parent;
    TextView tvItemName, tvItemCode, tvBrandName, tvUom, tvUomQty;
    RecyclerView rvAddItemDetail;
    Button btnCancel, btnSubmit;
    ImageView ivAddNewItemDetail;
    LinearLayout linAddNewLayout;
    ArrayList<InventoryProductDataModel> list;
    InventoryProductArrayList model;
    ArrayList<String> uomIDForItem;
    View view;
    String cusID, transID, brdID, brdName, locId, locName,fromPage;
    AddItemInventoryDetailAdapter adapter;
    Context mContext;
    InventoryProductListListener Listener;
    //    int index,pos;
    String pKey = "0";
    boolean isAdNewBtnDisable = false;
    int index, pos;
    BroadcastReceiver broadcast_reciever;
    private LogFile logFile;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        this.Listener = (InventoryProductListListener) mContext;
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
        InventoryProductsTableAdapter.init(mContext);
        InventoryHeaderTableAdapter.init(mContext);
        InventoryProductDetailTable.init(mContext);
        CustomerTableAdapter.init(mContext);
        InventoryLocationTable.init(mContext);
        view = inflater.inflate(R.layout.fragment_customer_inventory, container, false);
        Bundle bundle = getArguments();

        model = (InventoryProductArrayList) bundle.getSerializable("model");
        transID = bundle.getString("transID");
        cusID = bundle.getString("cusID");
        locId = bundle.getString("locId");
        locName = bundle.getString("locName");
        fromPage = bundle.getString("fromPage");
        index = bundle.getInt("index");
        pos = bundle.getInt("pos");

        initView(view);
        return view;
    }

    private void initView(View view) {
        cast(view);
        tvItemName.setText(model.getPrdName());
        tvBrandName.setText(model.getBrdName());
        tvItemCode.setText(model.getPrdCode());
        tvUom.setText(model.getUomName());
        tvUomQty.setText(model.getCaseQty());
        initRecyclerView();
        getItemData();
        listener();

        if(fromPage.equals("ah")){
            linAddNewLayout.setVisibility(View.INVISIBLE);
            btnCancel.setVisibility(View.INVISIBLE);
            btnSubmit.setVisibility(View.INVISIBLE);
        }

    }

    private void getItemData() {
        pKey = InventoryHeaderTableAdapter.getSingleId(transID);
//        list.addAll(InventoryProductsTableAdapter.getSingleInventoryProducts(pKey, model.getPrdID(), locId, model.getUomID()));
        list.addAll(InventoryProductDetailTable.getSingleInventoryProducts(transID, model.getPrdID(), locId, model.getUomID()));
        if (list.size() == 0) {
            addNewData();
            adapter.notifyDataSetChanged();
        }
    }

    private void cast(View view) {

        rl_add_item_dialog_parent = view.findViewById(R.id.rl_customer_inv_Fragment);
        tvItemCode = view.findViewById(R.id.tv_item_code_Value_customer_inv_fragment);
        tvBrandName = view.findViewById(R.id.tv_brand_Name_customer_inv_fragment);
        tvItemName = view.findViewById(R.id.tv_item_name_customer_inv_fragment);
        btnSubmit = view.findViewById(R.id.btn_add_item_submit_Customer_inv_fragment);
        btnCancel = view.findViewById(R.id.btn_add_item_cancel_Customer_inv_fragment);
        ivAddNewItemDetail = view.findViewById(R.id.iv_add_new_Customer_inv_fragment);
        linAddNewLayout = view.findViewById(R.id.ll_add_new_Customer_inv_fragment);
        tvUom = view.findViewById(R.id.tv_Uom_customer_inv_fragment);
        tvUomQty = view.findViewById(R.id.tv_Uom_qty_sperator_customer_inv_fragment);
        list = new ArrayList<>();
        uomIDForItem = new ArrayList<>();
        if (logFile == null)
            logFile = new LogFile(mContext);

    }

    private void listener() {

        btnCancel.setOnClickListener(v -> {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Do_you_want_to_Exit), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back");
        });

        btnSubmit.setOnClickListener(v -> {
            long pKey = 0;
            if (list.size() > 1) {
                if (checkDupilicate()) {
                    Toast.makeText(mContext, getResources().getString(R.string.There_is_dupilicate_item_in_list), Toast.LENGTH_SHORT).show();
                } else {
                    if (isDataChangeInAddNew()) {
                        saveData();
                    } else {
                        Toast.makeText(mContext, getResources().getString(R.string.Enter_quantity), Toast.LENGTH_SHORT).show();
                    }

                }
            } else {
                if (isDataChangeInAddNew()) {
                    saveData();
                } else {
                    Toast.makeText(mContext, getResources().getString(R.string.Enter_quantity), Toast.LENGTH_SHORT).show();
                }

            }
        });

        linAddNewLayout.setOnClickListener(v -> {

            if (!isAdNewBtnDisable) {
                if (list.size() > 0) {
                    if (checkDupilicate()) {
                        Toast.makeText(mContext, getResources().getString(R.string.There_is_dupilicate_item_in_list), Toast.LENGTH_SHORT).show();
                    } else if (isDataChangeInAddNew()) {
                        if (!checkqty()) {
                            addNewData();
                            adapter.notifyItemChanged(list.size() - 1);
                        } else {
                            Toast.makeText(mContext, getResources().getString(R.string.Maximum_quantity_reached), Toast.LENGTH_SHORT).show();
                        }

                    }
                }
            } else if (isDataChangeInAddNew()) {
                if (!checkqty()) {
                    addNewData();
                    adapter.notifyItemChanged(list.size() - 1);
                } else {
                    Toast.makeText(mContext, getResources().getString(R.string.Maximum_quantity_reached), Toast.LENGTH_SHORT).show();
                }
            }


        });
    }

    public Boolean isDataChangeInAddNew() {
        for (int i = 0; i < list.size(); i++) {
//            if (!((list.get(i).getCase_qty().equals("0")))) {
//                return true;
//            }
//        }
//        return false;
            if (((list.get(i).getCase_qty().equals("0")))) {
                Toast.makeText(mContext, getResources().getString(R.string.Enter_quantity), Toast.LENGTH_SHORT).show();
            }
            else if(list.get(i).getExp_date().equals("")){
                Toast.makeText(mContext, getResources().getString(R.string.Please_Select_ExpDate), Toast.LENGTH_SHORT).show();
            }
            else if (list.get(i).getBatch_code().equals("")){
                Toast.makeText(mContext, getResources().getString(R.string.Please_Select_BatchCode), Toast.LENGTH_SHORT).show();
            }
            else {
                return true;
            }

        }
        return false;
    }

    private boolean checkqty() {
        int totQty = 0;
        for (int i = 0; i < list.size(); i++) {
            totQty = totQty + Integer.parseInt(list.get(i).getCase_qty());
            if (totQty == Integer.parseInt(model.getCaseQty())) {

                return true;
            }
        }
        return false;
    }
//    private void saveData() {
//
////        long pKey1 = 0;
////        InventoryHeaderDataModel chmodel = new InventoryHeaderDataModel();
////        chmodel.setTransactionID(transID);
////        chmodel.setCusId(cusID);
////        chmodel.setUsrId(LoginSharedPref.getUsrId());
////        chmodel.setLocId(locId);
////        CheckNetworkStatus status = new CheckNetworkStatus(mContext);
////        if (status.isConnected() != null) {
////            chmodel.setMode(Variables.ONLINE);
////        } else {
////            chmodel.setMode(Variables.OFFLINE);
////        }
//////        if (Integer.parseInt(pKey) > 0){
//////
//////        }
////
//////        pKey1 = InventoryHeaderTableAdapter.insertNewInventoryHeader(chmodel);
//        String headerkey=InventoryHeaderTableAdapter.getSingleId(transID,locId);
//
//        if (Integer.parseInt(headerkey) > 0) {
//            String orderNumber = CustomerTableAdapter.getSingleCustomerShortName(cusID)
//                    + "-" + transID;
//            InventoryHeaderTableAdapter.updateInventoryNumber(Integer.parseInt(headerkey), orderNumber);
//
//           InventoryProductsTableAdapter.insertAllCustomerProducts(list,String.valueOf(headerkey),model.getUomID(),model.getPrdID());
//            dismiss();
//
//        }
//    }

    private void saveData() {
        String locKey = InventoryLocationTable.getSingleId(transID, locId);
        if (Integer.parseInt(locKey) > 0) {
            InventoryProductDetailTable.insertAllInventoryPrdDetail(list,transID);
            Listener.updateDoneFlag(pos, index);
            dismiss();
        } else {
            long pKey1 = 0;
            InventoryHeaderDataModel chmodel = new InventoryHeaderDataModel();
            chmodel.setTransactionID(transID);
            chmodel.setCusId(cusID);
            chmodel.setUsrId(LoginSharedPref.getUsrId());
            chmodel.setLocId(locId);
            chmodel.setLocName(locName);
            CheckNetworkStatus status = new CheckNetworkStatus(mContext);
            if (status.isConnected() != null) {
                chmodel.setMode(Variables.ONLINE);
            } else {
                chmodel.setMode(Variables.OFFLINE);
            }
            pKey1 = InventoryHeaderTableAdapter.insertNewInventoryHeader(chmodel);
            String headerkey = InventoryHeaderTableAdapter.getSingleId(transID);
            if (Integer.parseInt(headerkey) > 0) {
                InventoryLocationTable.insertAllInventoryLocation(headerkey, chmodel);


                String orderNumber = CustomerTableAdapter.getSingleCustomerShortName(cusID)
                        + "-" + DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM) + "-" + headerkey;

                InventoryHeaderTableAdapter.updateInventoryNumber(Integer.parseInt(headerkey), orderNumber);

//                InventoryProductDetailTable.deleteAllInventoryPrdDetail(list);
                InventoryProductDetailTable.insertAllInventoryPrdDetail(list,transID);

                Listener.updateDoneFlag(pos, index);

                dismiss();


            }
        }
    }


    private void initRecyclerView() {

        rvAddItemDetail = view.findViewById(R.id.rv_item_detail_Customer_inv_fragment);
        rvAddItemDetail.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.VERTICAL, false));
        adapter = new AddItemInventoryDetailAdapter(getContext(), list, fromPage,model.getCaseQty(), new AddItemInventoryDetailAdapter.AddItemInventoryListener() {
            @Override
            public void onDisableAddItem(boolean isDisable) {
                isAdNewBtnDisable = isDisable;
            }
        });
        rvAddItemDetail.setAdapter(adapter);


    }

    private void addNewData() {
        InventoryProductDataModel data = new InventoryProductDataModel();
        data.setPrd_id(model.getPrdID());
        data.setPrd_name(model.getPrdName());
        data.setPrd_code(model.getPrdCode());
        data.setCust_id(cusID);
        data.setPrd_cat_ID(model.getCatID());
        data.setPrd_sct_ID(model.getSctID());
        data.setPrd_brd_ID(model.getBrdID());
        data.setPrd_brd_name(model.getBrdName());
        data.setPrd_loc_id(locId);
        data.setUomId(model.getUomID());
        data.setExp_date("");
        data.setBatch_code("");
        data.setCase_qty("0");
        data.setTransactionId(transID);
        list.add(data);
    }


    private boolean checkDupilicate() {

        for (int i = 0; i < list.size() - 1; i++) {
            if (list.get(list.size() - 1).getExp_date().equals(list.get(i).getExp_date()) &&
                    list.get(list.size() - 1).getBatch_code().equals(list.get(i).getBatch_code())) {
                return true;
            }
        }
        return false;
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
