package com.product.sfa.customer.customeroperation.inventory.selectitem;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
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

import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.inventory.InventoryProductDataModel;
import com.product.sfa.customer.customeroperation.inventory.InventoryProductsTableAdapter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.InventoryHeaderDataModel;
import com.product.sfa.utils.sqlite.InventoryHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

import javax.annotation.Nullable;

public class AddItemDialogFragment extends DialogFragment {

    RelativeLayout rl_add_item_dialog_parent;
    TextView tvItemName, tvItemCode, tvCategory, tvSubcategory;
    RecyclerView rvAddItemDetail;
    Button btnCancel, btnSubmit;
    ImageView ivAddNewItemDetail;
    LinearLayout linAddNewLayout;
    ArrayList<InventoryProductDataModel> list;
    OutOfStockDBModel model;
    ArrayList<String> uomIDForItem;
    View view;
    String itemName, itemCategory, itemCode, itemSubCategory, itemSellPrice, itemID, cusID,
            brandID, transID,locID,locName;
    AddInventoryItemDetailAdapter adapter;
    Context mContext;
    InventoryProductListListener Listener;
    int index,pos;
    String pKey = "0";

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
        try {
            InventoryProductsTableAdapter.init(mContext);
            InventoryHeaderTableAdapter.init(mContext);
            CustomerTableAdapter.init(mContext);
            view = inflater.inflate(R.layout.fragment_add_item_dialog, container, false);
            Bundle bundle = getArguments();

            model = (OutOfStockDBModel) bundle.getSerializable("model");
            transID = bundle.getString("transID");
            cusID = bundle.getString("cusID");
            locID = bundle.getString("locID");
            locName = bundle.getString("locName");
            index = bundle.getInt("index");
            pos = bundle.getInt("pos");


            initView(view);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }
        return view;
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(mContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners)this)
                .isCancelable(true)
                .show();
    }

    private void initView(View view) {
        try {
            cast(view);
            tvItemName.setText(model.getPrd_Name());
            tvSubcategory.setText(model.getSct_Name());
            tvCategory.setText(model.getCat_Name());
            tvItemCode.setText(model.getPrd_code());
            initRecyclerView();
            getItemData();
            listener();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }

    }

    private void getItemData() {
        try {
            pKey = InventoryHeaderTableAdapter.getSingleId(transID);
            list.clear();
            list.addAll(InventoryProductsTableAdapter.getSingleInventoryProducts(pKey, model.getPrd_ID(), locID, model.cpr_uom_ID));
            if (list.size() == 0) {
                addNewData();
            }
            adapter.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }
    }

    private void cast(View view) {
        try {

            rl_add_item_dialog_parent = view.findViewById(R.id.rl_add_item_dialog_parent);
            tvItemCode = view.findViewById(R.id.tv_item_code_value);
            tvCategory = view.findViewById(R.id.tv_item_category);
            tvSubcategory = view.findViewById(R.id.tv_item_sub_category);
            tvItemName = view.findViewById(R.id.tv_item_name);

            btnSubmit = view.findViewById(R.id.btn_add_item_submit);
            btnCancel = view.findViewById(R.id.btn_add_item_cancel);
            ivAddNewItemDetail = view.findViewById(R.id.iv_add_new_item_detail);
            linAddNewLayout = view.findViewById(R.id.ll_add_new_detail_layout);
            list = new ArrayList<>();
            uomIDForItem = new ArrayList<>();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }

    }

    private void listener() {
        try {

            btnCancel.setOnClickListener(v -> {
                dismiss();
            });

            btnSubmit.setOnClickListener(v -> {
                long pKey = 0;
                if (list.size() > 1) {
                    if (checkDupilicate()) {
                        Toast.makeText(mContext, "There is dupilicate item in list", Toast.LENGTH_SHORT).show();
                    } else {
                        if (isDataChangeInAddNew()) {
                            saveData();
                        } else {
                            Toast.makeText(mContext, "Enter quantity", Toast.LENGTH_SHORT).show();
                        }
//                    InventoryProductsTableAdapter.insertAllCustomerProducts(list);
//                    pKey = InventoryProductsTableAdapter.getInventorysHeaderID(transID);
//                    Log.d("pkey",String.valueOf(pKey));
//                    String orderNumber = CustomerTableAdapter.getSingleCustomerShortName(cusID)
//                            + "-" + DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM) + "-" + pKey;
//                    InventoryProductsTableAdapter.updateInventoryNumber(pKey, orderNumber);

                    }
                } else {
                    if (isDataChangeInAddNew()) {
                        saveData();
                    } else {
                        Toast.makeText(mContext, "Enter quantity", Toast.LENGTH_SHORT).show();
                    }

////                InventoryProductsTableAdapter.insertAllCustomerProducts(list);
//                Listener.submitBtnPressed(pos,index);
                }
            });

            linAddNewLayout.setOnClickListener(v -> {

                if (list.size() > 1) {
                    if (checkDupilicate()) {
                        Toast.makeText(mContext, "There is dupilicate item in list", Toast.LENGTH_SHORT).show();
                    } else {
                        addNewData();
                        //   adapter.notifyDataSetChanged();
                        adapter.notifyItemChanged(list.size() - 1);
                    }
                } else {
                    addNewData();
                    //adapter.notifyDataSetChanged();
                    adapter.notifyItemChanged(list.size() - 1);
                }


            });
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }
    }
    public Boolean isDataChangeInAddNew() {
        for (int i = 0; i < list.size(); i++) {
            if (!((list.get(i).getCase_qty().equals("0")) & (list.get(i).getPieces_qty().equals("0")))) {
                return true;
            }
        }
        return false;
    }
    private void saveData() {
        try {

            long pKey1 = 0;
            InventoryHeaderDataModel chmodel = new InventoryHeaderDataModel();
            chmodel.setTransactionID(transID);
            chmodel.setCusId(cusID);
            chmodel.setUsrId(LoginSharedPref.getUsrId());
            CheckNetworkStatus status = new CheckNetworkStatus(mContext);
            if (status.isConnected() != null) {
                chmodel.setMode(Variables.ONLINE);
            } else {
                chmodel.setMode(Variables.OFFLINE);
            }
//        if (Integer.parseInt(pKey) > 0){
//
//        }

            pKey1 = InventoryHeaderTableAdapter.insertNewInventoryHeader(chmodel);
            String orderNumber = CustomerTableAdapter.getSingleCustomerShortName(cusID)
                    + "-" + DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YY_HH_MM) + "-" + pKey;
            long headerkey = 0;
            headerkey = InventoryHeaderTableAdapter.GetInventoryHeaderID(String.valueOf(pKey1));
            if (headerkey > 0) {
                InventoryHeaderTableAdapter.updateInventoryNumber(headerkey, orderNumber);
//            ArrayList<InventoryProductDataModel> model = new ArrayList<>();
//            for (int i = 0; i < list.size(); i++) {
//                if (!((list.get(i).getCase_qty().equals("0")) & (list.get(i).getPieces_qty().equals("0")))) {
//                    InventoryProductDataModel data = new InventoryProductDataModel();
//                    data.setInv_header_id(String.valueOf(headerkey));
//                    data.setPrd_id(list.get(i).getPrd_id());
//                    data.setPrd_name(list.get(i).getPrd_name());
//                    data.setPrd_code(list.get(i).getPrd_code());
//                    data.setPrd_cat_ID(list.get(i).getPrd_cat_ID());
//                    data.setPrd_cat_name(list.get(i).getPrd_cat_name());
//                    data.setPrd_sct_ID(list.get(i).getPrd_sct_ID());
//                    data.setPrd_sct_name(list.get(i).getPrd_sct_name());
//                    data.setPrd_brd_ID(list.get(i).getPrd_brd_ID());
//                    data.setPrd_brd_name(list.get(i).getPrd_brd_name());
//                    data.setExp_date(list.get(i).getExp_date());
//                    data.setBatch_code(list.get(i).getBatch_code());
//                    data.setPrd_loc_name(locName);
//                    data.setPrd_loc_id(locID);
//                    data.setCase_qty(list.get(i).getCase_qty());
//                    data.setPieces_qty(list.get(i).getPieces_qty());
//                    list.add(data);
//                }
//            }

//            InventoryProductsTableAdapter.insertAllCustomerProducts(list,String.valueOf(headerkey));
                dismiss();
                Listener.submitBtnPressed(pos, index);
//            if(logFile != null) {
//                logFile.generateHeadLineLog("Order Request data");
//                //logFile.generateKeyValueLog("OrderNumber", orderNumber);
//                logFile.generateKeyValueLog("CustomerID", customer_id);
//                logFile.generateKeyValueLog("TransactionID", transaction_id);
////                logFile.generateKeyValueLog("OrderTypeID", otyID);
////                if (isPage.equals("collection")) {
////                    logFile.generateKeyValueLog("ClrID", clrID);
////                } else {
////                    logFile.generateKeyValueLog("ClrID", "0");
////                }
////                logFile.generateKeyValueLog("RoomNumber/Staff", etRoomNo.getText().toString().trim());
//                logFile.generateKeyValueLog("Remark", Comment);
//                logFile.generateKeyValueLog("Subtotal", tvSubTotal.getText().toString().trim());
//                logFile.generateKeyValueLog("Vat", tvVat.getText().toString().trim());
//                logFile.generateKeyValueLog("Total", tvTotalAmount.getText().toString().trim());
//                logFile.generateKeyValueLog("GeoCode", geoData.getLatLong());
//                logFile.generateKeyValueLog("GeoName", geoData.getAddress());
//                logFile.generateKeyValueLog("Date", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MM_YYYY));
//                logFile.generateKeyValueLog("Time", DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.HH_MM_A_1));
//                logFile.generateKeyValueLog("Status", "success");
//
//                String head = "\n\t" + "ItemId" + "   " + "CasePrice" + "   " + "PiecePrice" + "   " + "CaseQty" + "   " + "PieceQty" ;
//                logFile.generateValueLog(head);
//                for (int i = 0; i < sales_details.size(); i++) {
//                    if ((!(sales_details.get(i).getCaseQty().equals("0")) || !(sales_details.get(i).getPieceQty().equals("0")))) {
//                        String value = " " + sales_details.get(i).getCld_itm_id() + "    " +
//                                sales_details.get(i).getCasePrice() + "    " + sales_details.get(i).getPiecePrice() + "    " +
//                                sales_details.get(i).getCaseQty() + "    " + sales_details.get(i).getPieceQty();
//                        logFile.generateValueLog(value);
//                    }
//                }
//            }
//            Toast.makeText(this, "Sales Request added successfully", Toast.LENGTH_SHORT).show();
//            dismiss();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }
    }


    private void initRecyclerView() {
        try {

            rvAddItemDetail = view.findViewById(R.id.rv_item_detail);
            rvAddItemDetail.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.VERTICAL, false));
            adapter = new AddInventoryItemDetailAdapter(getContext(), list);
            rvAddItemDetail.setAdapter(adapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }

    }

    private void addNewData() {
        try {
            InventoryProductDataModel data = new InventoryProductDataModel();
            data.setPrd_id(model.getPrd_ID());
            data.setPrd_name(model.getPrd_Name());
            data.setPrd_code(model.getPrd_code());
            data.setCust_id(cusID);
            data.setPrd_cat_ID(model.getCat_ID());
            data.setPrd_cat_name(model.getCat_Name());
            data.setPrd_sct_ID(model.getSct_ID());
            data.setPrd_sct_name(model.getSct_Name());
            data.setPrd_brd_ID(model.getBrd_ID());
            data.setPrd_brd_name(model.getBrd_Name());
            data.setExp_date("");
            data.setBatch_code("");
            data.setPrd_loc_name(locName);
            data.setPrd_loc_id(locID);
            data.setCase_qty("0");
            data.setPieces_qty("0");
            list.add(data);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(mContext.getResources().getString(R.string.alert), fullMessage, mContext.getResources().getString(R.string.ok), "", "");
        }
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
}
