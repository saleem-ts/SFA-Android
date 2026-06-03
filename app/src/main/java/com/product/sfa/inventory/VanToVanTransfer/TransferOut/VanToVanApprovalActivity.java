package com.product.sfa.inventory.VanToVanTransfer.TransferOut;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.ApprovalStatusList;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.ApprovalListener;
import com.product.sfa.inventory.VanToVanTransfer.TransferIn.VanTransferDataModel;
import com.product.sfa.inventory.VanToVanTransfer.TransferOut.Serial.TransferOutApprovalSerialActivity;
import com.product.sfa.inventory.VanToVanTransfer.TransferOut.Serial.TransferOutSerialActivity;
import com.product.sfa.inventory.VanToVanTransfer.batch.TransferOutApprovalBatchActivity;
import com.product.sfa.inventory.VanToVanTransfer.batch.TransferOutBatchActivity;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadtransfer.ItemApprovalStatusTableAdapter;
import com.product.sfa.inventory.loadtransfer.LoadTransferListener;
import com.product.sfa.inventory.loadtransfer.details.LoadTransferAdapter;
import com.product.sfa.inventory.loadtransfer.details.TempLoadTransferTableAdapter;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.CheckNetworkStatus;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.TempTransferOutDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TransferOutDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TransferOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteTableAdapter;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

import static com.product.sfa.utils.MyApplication.URL;
import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.GetVanToVanApprovalDetailStatusPHP;
import static com.product.sfa.utils.volley.Constants.GetVanToVanApprovalDetailStatusTag;
import static com.product.sfa.utils.volley.Constants.GetVanToVanApprovalHeaderStatusPHP;
import static com.product.sfa.utils.volley.Constants.GetVanToVanApprovalHeaderStatusTag;
import static com.product.sfa.utils.volley.Constants.TransferOutStatusFlagTag;
import static com.product.sfa.utils.volley.Constants.TransferOutTransferDetailTag;

public class VanToVanApprovalActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners, CustomVolleyRequest.OnCustomVolleyRequestCallBack,TransferOutListener {

    private RecyclerView rvItems;

    private ArrayList<TransferOutDataModel> item_list = new ArrayList<>();

    ImageView ivBack;
    String AllReject="N";
    TextView tv_status,tvActivityTitle,tvSubTotal,tvVat,tvTotalAmount,tvSubTotalAmt,tvVatAmt,tvInvoiceNo,tvRetNo,tvDate,tvTime;
    Button btnProceed,iconimg;
    String PageNameNew,headerStatus,transferIdG,transferIdG1;

    String createdDate,cusId,transactionId,payment_type,route_id,PageName,Subtotal,Vat,Total,transId,retType,type;

    RelativeLayout rl_title,rlBack,rl_refresh;
    View albView;
    ProgressBar progressBar;
    LanguageManager languageManager;
    private VanToVanApprovalAdapter vanToVanApprovalAdapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        super.onCreate(savedInstanceState);
        TransferOutDetailTableAdapter.init(this);
        TempTrOutBatchTableAdapter.init(this);
        TempTransferOutDetailTableAdapter.init(this);
        TransferOutHeaderTableAdapter.init(this);
        ItemApprovalStatusTableAdapter.init(this);
        RouteItemsTableAdapter.init(this);
        RouteItemsSelUOMTableAdapter.init(this);
        RouteTableAdapter.init(this);
        setContentView(R.layout.activity_van_to_van_approval);
        getIntentValues();
        cast();
        if (progressBar.isShowing()) {
            progressBar.dismiss();
        }
        initValuesToViews();
        initCustomerRecyclerView();
        TempTrOutBatchTableAdapter.deleteQtyZero();
       // TempTrOutBatchTableAdapter.updateApprAdjQtyWithBatchQty();
        btnProceed.setVisibility(View.INVISIBLE);
        getConfirmData();
        listeners();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");

        }
    }

    private void getConfirmData() {
        try{
        item_list.clear();
        ArrayList<TransferOutDataModel> list = new ArrayList<>();
        list = TempTransferOutDetailTableAdapter.getAllTransferOutDetails(transId);
        for (int i = 0; i < list.size(); i++) {
            TransferOutDataModel model = new TransferOutDataModel();
            if (languageManager.getLang().equals("en")) {
                model.setItemName(RouteItemsTableAdapter.getSingleItemName(list.get(i).getItmId()));
            } else {
                model.setItemName(RouteItemsTableAdapter.getSingleArabicItemName(list.get(i).getItmId()));
            }
            model.setItemCode(RouteItemsTableAdapter.getSingleItemCode(list.get(i).getItmId()));
            model.setItmId(list.get(i).getItmId());
            model.setCatId(list.get(i).getCatId());
            model.setSubCatId(list.get(i).getSubCatId());
            model.setCurrStkHUomQty(list.get(i).getCurrStkHUomQty());
            model.setCurrStkHUom(list.get(i).getCurrStkHUom());
            model.setCurrStkLUomQty(list.get(i).getCurrStkLUomQty());
            model.setCurrStkLUom(list.get(i).getCurrStkLUom());
            model.setTrnOutHUomQty(list.get(i).getTrnOutHUomQty());
            model.setTrnOutHUom(list.get(i).getTrnOutHUom());
            model.setTrnOutLUomQty(list.get(i).getTrnOutLUomQty());
            model.setTrnOutLUom(list.get(i).getTrnOutLUom());
            model.setTrnOutAHUomQty("0");
            model.setTrnOutAHUom("0");
            model.setTrnOutALUomQty("0");
            model.setTrnOutALUom("0");
            model.setBalHUomQty(list.get(i).getBalHUomQty());
            model.setBalHUom(list.get(i).getBalHUom());
            model.setBalLUomQty(list.get(i).getBalLUomQty());
            model.setBalLUom(list.get(i).getBalLUom());
            model.setIsItemAvailable("N");
            model.setIndex(String.valueOf(i));
            model.setApproval_status("");
            model.setApprovalQtyAchieved("Y");
            model.setWeighingItem(list.get(i).getWeighingItem());
            model.setSpec(RouteItemsTableAdapter.getSpecValue(list.get(i).getItmId()));
            if (ItemApprovalStatusTableAdapter.IsItemExistsInDbSales(list.get(i).getItmId())>0) {
                String priceChangeStatus = ItemApprovalStatusTableAdapter.getApprovalStatus(list.get(i).getItmId());
                if (priceChangeStatus.equals("0") || priceChangeStatus.equals("")) {
                    model.setApproval_status("");
                } else {
                    model.setApproval_status(priceChangeStatus);
                    if (priceChangeStatus.equals("R")) {
                        model.setTrnOutAHUomQty("0");
                        model.setTrnOutAHUom("0");
                        model.setTrnOutALUomQty("0");
                        model.setTrnOutALUom("0");

                        model.setBalHUomQty(list.get(i).getCurrStkHUomQty());
                        model.setBalHUom(list.get(i).getCurrStkHUom());
                        model.setBalLUomQty(list.get(i).getCurrStkLUomQty());
                        model.setBalLUom(list.get(i).getCurrStkLUom());
                        model.setApprovalQtyAchieved("Y");
                        TempTrOutBatchTableAdapter.deleteItem(list.get(i).getItmId());
                    }
                    else{
                        String HQty = ItemApprovalStatusTableAdapter.getApprovedHQty(list.get(i).getItmId());
                        String LQty = ItemApprovalStatusTableAdapter.getApprovedLQty(list.get(i).getItmId());
                        if (HQty.equals(""))
                            HQty="0";
                        if (LQty.equals(""))
                            LQty="0";
                        if (list.get(i).getWeighingItem().equals("Y")) {
                            double AdjTotal = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpcForTr_Out(list.get(i).getItmId(), list.get(i).getTrnOutHUom()))
                                    * Double.parseDouble(HQty) +
                                    Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpcForTr_Out(list.get(i).getItmId(), list.get(i).getTrnOutLUom())) *
                                            Double.parseDouble(LQty);
                            double CurrStock = Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpcForTr_Out(list.get(i).getItmId(), list.get(i).getCurrStkHUom()))
                                    * Double.parseDouble(list.get(i).getCurrStkHUomQty()) +
                                    Double.parseDouble(RouteItemsSelUOMTableAdapter.getUomPrdUpcForTr_Out(list.get(i).getItmId(), list.get(i).getCurrStkLUom())) *
                                            Double.parseDouble(list.get(i).getCurrStkLUomQty());
                            double balTotal = CurrStock - AdjTotal;
                            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(list.get(i).getItmId()));

                            String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(balTotal),list.get(i).getWeighingItem());
                            double higheruomqty = Double.parseDouble(returnArrayH[1]);
                            model.setBalHUomQty(String.valueOf(higheruomqty));
                            model.setBalHUom(returnArrayH[0]);

                            String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2],list.get(i).getWeighingItem());
                            double hloweruomqty = Integer.parseInt(returnArrayL[1]);
                            model.setBalLUomQty(String.valueOf(hloweruomqty));
                            model.setBalLUom(returnArrayL[0]);
                        }
                        else{
                            int AdjTotal = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpcForTr_Out(list.get(i).getItmId(), list.get(i).getTrnOutHUom()))
                                    * Integer.parseInt(HQty) +
                                    Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpcForTr_Out(list.get(i).getItmId(), list.get(i).getTrnOutLUom())) *
                                            Integer.parseInt(LQty);
                            int CurrStock = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpcForTr_Out(list.get(i).getItmId(), list.get(i).getCurrStkHUom()))
                                    * Integer.parseInt(list.get(i).getCurrStkHUomQty()) +
                                    Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpcForTr_Out(list.get(i).getItmId(), list.get(i).getCurrStkLUom())) *
                                            Integer.parseInt(list.get(i).getCurrStkLUomQty());
                            int balTotal = CurrStock - AdjTotal;
                            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(list.get(i).getItmId()));

                            String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(balTotal),list.get(i).getWeighingItem());
                            int higheruomqty = Integer.parseInt(returnArrayH[1]);
                            model.setBalHUomQty(String.valueOf(higheruomqty));
                            model.setBalHUom(returnArrayH[0]);

                            String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2],list.get(i).getWeighingItem());
                            int hloweruomqty = Integer.parseInt(returnArrayL[1]);
                            model.setBalLUomQty(String.valueOf(hloweruomqty));
                            model.setBalLUom(returnArrayL[0]);
                        }
                        model.setTrnOutAHUomQty(String.valueOf(HQty));

                        model.setTrnOutAHUom(list.get(i).getTrnOutAHUom());
                        model.setTrnOutALUom(list.get(i).getTrnOutALUom());
                        model.setTrnOutALUomQty(String.valueOf(LQty));
                        if (list.get(i).getTrnOutHUomQty().equals(String.valueOf(HQty)) && list.get(i).getTrnOutLUomQty().equals(String.valueOf(LQty)) ){
                            model.setApprovalQtyAchieved("Y");
                        }  else{
                            model.setApprovalQtyAchieved("N");
                        }                  }
                }
            }


            item_list.add(model);

        }
        vanToVanApprovalAdapter.notifyDataSetChanged();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");

        }

    }


    private String[] getQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty,String WeighingItem) {
        String[] returnArray = {"0", "0", "0", "0"};
        if (WeighingItem.equals("Y")) {
            if (Double.parseDouble(totalQty) != 0) {
                double total = Double.parseDouble(totalQty);
                for (int i = 0; i < uomList.size(); i++) {
                    if (total / Double.parseDouble(uomList.get(i).getUpc()) != 0) {
                        returnArray[0] = uomList.get(i).getUomID();
                        returnArray[3] = uomList.get(i).getUomName();
                        returnArray[1] = String.valueOf(total / Double.parseDouble(uomList.get(i).getUpc()));
                        returnArray[2] = String.valueOf(total % Double.parseDouble(uomList.get(i).getUpc()));
                        break;
                    } else {
                        if (total == 0) {

                        }
                    }
                }
            }
        }
        else{
            if (Integer.parseInt(totalQty) != 0) {
                int total = Integer.parseInt(totalQty);
                for (int i = 0; i < uomList.size(); i++) {
                    if (total / Integer.parseInt(uomList.get(i).getUpc()) != 0) {
                        returnArray[0] = uomList.get(i).getUomID();
                        returnArray[3] = uomList.get(i).getUomName();
                        returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
                        returnArray[2] = String.valueOf(total % Integer.parseInt(uomList.get(i).getUpc()));
                        break;
                    } else {
                        if (total == 0) {

                        }
                    }
                }
            }
        }

        return returnArray;
    }

    private String[] getLQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty,String WeighingItem) {
        String[] returnArray = {"0", "0", "0", "0"};
      if (WeighingItem.equals("Y")){
          if (Double.parseDouble(totalQty) != 0) {
              double total = Double.parseDouble(totalQty);
              for (int i = 0; i < uomList.size(); i++) {
                  if (total % Integer.parseInt(uomList.get(i).getUpc()) == 0) {
                      returnArray[0] = uomList.get(i).getUomID();
                      returnArray[3] = uomList.get(i).getUomName();
                      returnArray[1] = String.valueOf(total / Double.parseDouble(uomList.get(i).getUpc()));
                      returnArray[2] = String.valueOf(total % Double.parseDouble(uomList.get(i).getUpc()));
                      break;
                  } else {
                      if (total == 0) {

                      }
                  }
              }
          }
      }
        else{
          if (Integer.parseInt(totalQty) != 0) {
              int total = Integer.parseInt(totalQty);
              for (int i = 0; i < uomList.size(); i++) {
                  if (total % Integer.parseInt(uomList.get(i).getUpc()) == 0) {
                      returnArray[0] = uomList.get(i).getUomID();
                      returnArray[3] = uomList.get(i).getUomName();
                      returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
                      returnArray[2] = String.valueOf(total % Integer.parseInt(uomList.get(i).getUpc()));
                      break;
                  } else {
                      if (total == 0) {

                      }
                  }
              }
          }
      }
        return returnArray;
    }

    private void listeners(){
        try{
        rlBack.setOnClickListener(view -> {
            //Toast.makeText(this, getResources().getString(R.string.Successfully_added), Toast.LENGTH_SHORT).show();
            // intent = new Intent(ReturnNewActivity.this, NewSalesJobActivity.class);
            // TempLoadTransferTableAdapter.deleteStockItemsData();

            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.do_u_want_to_cancel_this_transfer), getResources().getString(R.string.yes), getResources().getString(R.string.no), "back");
        });

        rl_refresh.setOnClickListener(view -> {

            //tv_status.setText("Approved");
            getApprovalStatus();
        });
        btnProceed.setOnClickListener(view -> {
            if (AllReject.equals("R")){
                cancelTransferOutPhpCall();
            }
            else
            {
            if (!route_id.equals("0")) {
                int appStatus = 0;
                String name="";
//                for (int i = 0; i < item_list.size(); i++) {
//                    if (item_list.get(i).getApprovalQtyAchieved().equals("N")) {
//                        appStatus = 1;
//                        name=item_list.get(i).getItemCode();
//                        break;
//                    }
//
//                }
//                if (appStatus == 1){
//                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.approved_qty_for) + name +getResources().getString(R.string.is_not_achieved),
//                            getResources().getString(R.string.ok), null, "");
//                }
//                else
                {
                    int chkbal = 0;
                for (int i = 0; i < item_list.size(); i++) {
                    if (!item_list.get(i).getTrnOutHUomQty().equals("0") || !item_list.get(i).getTrnOutLUomQty().equals("0")) {
                        chkbal = 1;
                        break;
                    }

                }
                if (chkbal == 1) {

                    CheckNetworkStatus status = new CheckNetworkStatus(this);
                    if (status.isConnected() != null) {
                        progressBar.setCancelable(false);
                        progressBar.show();
                        showAlertDialog("", getResources().getString(R.string.Do_you_want_to_continue), getResources().getString(R.string.yes), getResources().getString(R.string.no), "Confirm");
                        if (progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                    } else {

                        showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                                getResources().getString(R.string.Try_Again), getResources().getString(R.string.Discard), "");
                    }
                } else {

                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_item_selected),
                            getResources().getString(R.string.ok), null, "");

                }
            }

            } else {
                showAlertDialog("", getResources().getString(R.string.Please_select_a_route), getResources().getString(R.string.ok), "", "");
            }
            }
        });
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");

        }

    }
    private void getApprovalStatus() {
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
//            if (!progressBar.isShowing()) {
//                progressBar.setCancelable(false);
//                progressBar.show();
//            }
            progressBar.setCancelable(false);
            if (!progressBar.isShowing()) {
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(getApplicationContext())
                    .setUrl(URLNEW + GetVanToVanApprovalHeaderStatusPHP)
                    .setTag(GetVanToVanApprovalHeaderStatusTag)
                    .setKeys(Constants.GetVanToVanApprovalHeaderStatusRequestKeys)
                    .setValues(new String[]{transId, LoginSharedPref.getUsrId()})
                    .setListener(this)
                    .setLogfile(true)
                    //.setSupplementary(i)
                    .start();
        } else {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
                    getResources().getString(R.string.ok), "", Constants.UserListTag);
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

    private void getIntentValues() {
        if (getIntent().hasExtra("transId")) {
//
            route_id = getIntent().getStringExtra("route_id");
            type = getIntent().getStringExtra("type");
//
            transId = getIntent().getStringExtra("transId");
        } else {
            throw new RuntimeException(getResources().getString(R.string.alert));
        }

    }

    @Override
    protected void onRestoreInstanceState(Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        cusId = savedInstanceState.getString("customer_id");
        transactionId = savedInstanceState.getString("transaction_id");
        payment_type = savedInstanceState.getString("payment_type");
        route_id = savedInstanceState.getString("route_id");
        type = savedInstanceState.getString("type");
        PageName = savedInstanceState.getString("PageName");
        Subtotal = savedInstanceState.getString("Subtotal");
        Vat = savedInstanceState.getString("Vat");
        Total = savedInstanceState.getString("Total");
        transId = savedInstanceState.getString("transId");
        retType = savedInstanceState.getString("retType");


    }

    @Override
    public void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", cusId);
        outState.putString("transaction_id", transactionId);
        outState.putString("payment_type", payment_type);
        outState.putString("route_id", route_id);
        outState.putString("type", type);

        outState.putString("PageName", PageName);
        outState.putString("Subtotal", Subtotal);
        outState.putString("Vat", Vat);
        outState.putString("Total", Total);
        outState.putString("transId", transId);
        outState.putString("retType", retType);

    }

    private void initCustomerRecyclerView() {
        try{

        rvItems = findViewById(R.id.rv_items_return_detail);
        setCustomerLayoutManager();
        vanToVanApprovalAdapter = new VanToVanApprovalAdapter(this, item_list);
        rvItems.setAdapter(vanToVanApprovalAdapter);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");

        }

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
    private void initValuesToViews() {



        tvActivityTitle.setText(getResources().getString(R.string.van_to_van_approval));



    }
    private void cast() {

        albView = findViewById(R.id.abl_customer_selection);
        ivBack = albView.findViewById(R.id.iv_back);
        rlBack = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        tvSubTotalAmt = findViewById(R.id.tv_sub_total_val_return_detail);
        tvVatAmt = findViewById(R.id.tv_vat_val_return_detail);
        tvTotalAmount = findViewById(R.id.tv_total_val_return_detail);
        btnProceed = findViewById(R.id.btn_proceed_return_detail);
        rl_title = albView.findViewById(R.id.rl_title);
        rl_refresh = findViewById(R.id.rl_refresh);
        tv_status = findViewById(R.id.tv_pending_approval);
        tvInvoiceNo = findViewById(R.id.tv_delno_return);
        languageManager = new LanguageManager(this);

//        iconimg = findViewById(R.id.btn_customer_icon_profile);
//        tvRetNo=findViewById(R.id.tv_request_code_previous_return_home_adapter);
//        tvRetType=findViewById(R.id.tv_category_previous_return_home_adapter);
//        tvDate=findViewById(R.id.tv_date_previous_return_home_adapter);
//        tvTime=findViewById(R.id.tv_time_previous_return_home_adapter);
        // rtnTypeSpinner = findViewById(R.id.sp_select_type_Previous_return_detail);
//        returnList = new ArrayList<>();


        //ivSearch = findViewById(R.id.iv_search_rework_detail_return);
        //etSearch = findViewById(R.id.et_search_rework_detail_return);
        //ivClear = findViewById(R.id.iv_clear_rework_detail_return);
        //itemSpinner = findViewById(R.id.sp_completed_items__rework_detail_return);
        //tvRemark = findViewById(R.id.tv_remarks_rework_details);
        progressBar = new ProgressBar(this);
        new DismissKeyboard(this, findViewById(R.id.rl_return_detail));

    }



    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
        try{
        if (String.valueOf(tag).equals("Confirm")) {
            updateApprovalTransferOutPhpCall();
            //insertTransferOutPhpCall();
        }else if (String.valueOf(tag).equals("back")) {
            AllReject="R";
            cancelTransferOutPhpCall();
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");

        }
    }

    public void cancelTransferOutPhpCall() {

//        if (logFile != null) {
//            logFile.generateHeadLineLog(Constants.TransferOutCancelTag);
//        }
        headerStatus ="SC";
        createdDate = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_HH_MM_A_24);

        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URL + Constants.TransferOutCancelPHP)
                .setTag(Constants.TransferOutCancelTag)
                .setKeys(Constants.TransferOutCancelRequestKeys)
                .setValues(new String[]{transId, "SC", StartEndDayProcessSharedPref.getUdpId(),createdDate,getString(R.string.datakey)})
                .setListener(this)
                .setLogfile(true)
                .start();

    }
    public void updateApprovalTransferOutPhpCall() {

        if (!progressBar.isShowing()) {
                progressBar.setCancelable(false);
                progressBar.show();
            }
//        if (logFile != null) {
//            logFile.generateHeadLineLog(Constants.TransferOutCancelTag);
//        }
            headerStatus="IN";
        createdDate = DateTimeUtils.getCurrentDateTimeFromFormat(DateTimeModel.DD_MMM_YYYY_HH_MM_A_24);

        new CustomVolleyRequest.Builder()
                .with(this)
                .setUrl(URL + Constants.TransferOutCancelPHP)
                .setTag(Constants.TransferOutCancelTag)
                .setKeys(Constants.TransferOutCancelRequestKeys)
                .setValues(new String[]{transId, "IN", StartEndDayProcessSharedPref.getUdpId(),createdDate,getString(R.string.datakey)})
                .setListener(this)
                .setLogfile(true)
                .start();

    }


    private String getTransferOutBatchJsonNw() {

        JSONObject obj;
        JSONArray jsonArray = new JSONArray();

        ArrayList<BatchArrayList> vanStock_list = new ArrayList<>();
        ArrayList<BatchArrayList> vanStock_list1 = new ArrayList<>();
        vanStock_list = TempTrOutBatchTableAdapter.getAllBatchData();
        for (int i = 0; i < vanStock_list.size(); i++) {
            if (!vanStock_list.get(i).getLiQty().equals("0"))
                vanStock_list1.add(vanStock_list.get(i));

        }
        for (int i = 0; i < vanStock_list1.size(); i++) {
            obj = new JSONObject();
            try {
                obj.put("prd_ID", vanStock_list1.get(i).getItemId());
                obj.put("vvb_Number", vanStock_list1.get(i).getBatch_Code());
                obj.put("vvb_ExpiryDate", vanStock_list1.get(i).getBatch_Date());
                obj.put("vvb_BaseUOM", RouteItemsTableAdapter.getBaseUom(vanStock_list1.get(i).getItemId()));
                obj.put("vvb_OrderedQty", vanStock_list.get(i).getLiQty());
            } catch (JSONException e) {
                e.printStackTrace();
            }
            jsonArray.put(obj);
        }
        Loggable.d("LoadInBatchJson: ", String.valueOf(jsonArray));
        return String.valueOf(jsonArray);
    }

    public void saveToDB() {
        VanTransferDataModel model = new VanTransferDataModel();
        model.setTransferCode(transId);
        model.setDate(createdDate);
        model.setRouteId(route_id);
        model.setStatus("IN");

        int pkey = TransferOutHeaderTableAdapter.insertAllTransferOutHeaderData(model);
        if (pkey > 0) {
//            ArrayList<TransferOutDataModel> Dmodel = new ArrayList<>();
//            for (int i = 0; i < item_list.size(); i++) {
//                //if (!item_list.get(i).getTrnOutALUomQty().equals("0") && !item_list.get(i).getTrnOutAHUomQty().equals("0"))
//                {
//                    TransferOutDataModel list = new TransferOutDataModel();
//                    list.setTrnOut_header_id(String.valueOf(pkey));
//                    list.setTransferCode(transId);
//                    list.setCurrStkHUomQty(item_list.get(i).getCurrStkHUomQty());
//                    list.setCurrStkLUomQty(item_list.get(i).getCurrStkLUomQty());
//                    list.setCurrStkHUom(item_list.get(i).getCurrStkHUom());
//                    list.setCurrStkLUom(item_list.get(i).getCurrStkLUom());
//                    list.setTrnOutHUomQty(item_list.get(i).getTrnOutAHUomQty());
//                    list.setTrnOutLUomQty(item_list.get(i).getTrnOutALUomQty());
//                    list.setTrnOutHUom(item_list.get(i).getTrnOutHUom());
//                    list.setTrnOutLUom(item_list.get(i).getTrnOutLUom());
//                    list.setBalHUomQty(item_list.get(i).getBalHUomQty());
//                    list.setBalLUomQty(item_list.get(i).getBalLUomQty());
//                    list.setBalHUom(item_list.get(i).getBalHUom());
//                    list.setBalLUom(item_list.get(i).getBalLUom());
//                    list.setItmId(item_list.get(i).getItmId());
//                    list.setCatId(item_list.get(i).getCatId());
//                    list.setSubCatId(item_list.get(i).getSubCatId());
//                    list.setConfirmHQty("0");
//                    list.setConfirmLQty("0");
//                    list.setAdjHQty("0");
//                    list.setAdjLQty("0");
//
//                    Dmodel.add(list);
//                }
//            }

          //  TransferOutDetailTableAdapter.insertAllTransferOutDetailsData(Dmodel);
            TransferOutDetailTableAdapter.insertAllTransferOutDetailsDataNewApproval(item_list,transId,pkey);
//            ArrayList<BatchArrayList> vanStock_list = new ArrayList<>();
//            vanStock_list = TempTrOutBatchTableAdapter.getAllBatchData();
//            int m=0;
//            for (m = 0; m < vanStock_list.size(); m++) {
//                int Y =TrOutBatchTableAdapter.insertAllBatchData(transferIdG,vanStock_list.get(m).getItemId(),vanStock_list.get(m).getBatch_Code(),vanStock_list.get(m).getBatch_Date(),vanStock_list.get(m).getBatch_Uom(),vanStock_list.get(m).getSysQty(),vanStock_list.get(m).getAdjQty(),vanStock_list.get(m).getLiQty());
//            }
            ArrayList<BatchArrayList> vanStock_list = new ArrayList<>();
            vanStock_list = TempTrOutBatchTableAdapter.getAllBatchData();
            int m=TrOutBatchTableAdapter.insertAllDataNew(vanStock_list,transId);
            if (m>0){
                if (progressBar != null && progressBar.isShowing()) {
                    progressBar.dismiss();
                }
           finish();
            }
//            for (m = 0; m < vanStock_list.size(); m++) {
//                int Y =TrOutBatchTableAdapter.insertAllBatchData(transId,vanStock_list.get(m).getItemId(),vanStock_list.get(m).getBatch_Code(),vanStock_list.get(m).getBatch_Date(),vanStock_list.get(m).getBatch_Uom(),vanStock_list.get(m).getSysQty(),vanStock_list.get(m).getAdjQty(),vanStock_list.get(m).getLiQty());
//            }
        }

     //   if (headerStatus.equals("IN")){

          //  Toast.makeText(this, getResources().getString(R.string.Transfer_out_has_been_initiated_successfully), Toast.LENGTH_SHORT).show();
    //}


    }

    private void getApprovalItemLevelStatus() {
        try{
        CheckNetworkStatus status = new CheckNetworkStatus(getApplicationContext());
        if (status.isConnected() != null) {
//            if (!progressBar.isShowing()) {
//                progressBar.setCancelable(false);
//                progressBar.show();
//            }
            progressBar.setCancelable(false);
            if (!progressBar.isShowing()) {
                progressBar.show();
            }
            new CustomVolleyRequest.Builder()
                    .with(getApplicationContext())
                    .setUrl(URLNEW + GetVanToVanApprovalDetailStatusPHP)
                    .setTag(GetVanToVanApprovalDetailStatusTag)
                    .setKeys(Constants.GetVanToVanApprovalDetailStatusRequestKeys)
                    .setValues(new String[]{transId,LoginSharedPref.getUsrId()})
                    .setListener(this)
                    .setLogfile(true)
                    //.setSupplementary(i)
                    .start();
        } else {
            //showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.No_internet_connection),
            //        getResources().getString(R.string.ok), "", Constants.UserListTag);
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");

        }
    }



    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onVolleySuccessEventListener(String response, String[] keys, String[] values, Object tag, Object supplementary, String url) {
      try{
        switch (String.valueOf(tag)) {



            case  GetVanToVanApprovalHeaderStatusTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                } else {


                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetVanToVanApprovalHeaderStatusJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
//                    if(res[0][0].equals("P")){
//                        tv_status.setText("Pending");
//                    }
//                    else {
                        if (res[0][0].equals("AT")||res[0][0].equals("R")) {
                            btnProceed.setVisibility(View.INVISIBLE);
                            if (res[0][0].equals("R")){
                                AllReject="R";
                            tv_status.setText(getResources().getString(R.string.rejected));}
                            else
                            tv_status.setText(getResources().getString(R.string.action_taken));

                            getApprovalItemLevelStatus();
                            rl_refresh.setVisibility(View.GONE);
                        } else {
                            tv_status.setText(getResources().getString(R.string.Pending));
                            btnProceed.setVisibility(View.INVISIBLE);

                        }
//                    }


                    }
                    if (progressBar.isShowing()) {
                        progressBar.dismiss();
                    }

                }
                break;
            }
            case  GetVanToVanApprovalDetailStatusTag : {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    progressBar.dismiss();
                    getConfirmData();
                } else {

                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.GetVanToVanApprovalDetailStatusJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {

                        ArrayList<ApprovalStatusList> approvalList = new ArrayList<>();
                        for (int i = 0; i < res.length; i++) {
                            ApprovalStatusList model = new ApprovalStatusList();
                            model.setStatus(res[i][0]);
                            model.setlQty(res[i][2]);
                            model.sethQty(res[i][1]);
                            model.setItemId(res[i][3]);
                            //  model.setInvoiceNo(res[i][3]);

                            approvalList.add(model);

                        }
                        ItemApprovalStatusTableAdapter.insertAllApprovalDataVantovan(approvalList);
                        RouteTableAdapter.UpdateTransferSequence();
                        progressBar.dismiss();
                        getConfirmData();
                        btnProceed.setText(getString(R.string.Proceed));
                        btnProceed.setVisibility(View.VISIBLE);

                    } else {

                        if (progressBar != null && progressBar.isShowing()) {
                            progressBar.dismiss();
                        }
                    }


                }break;
            }
            case Constants.TransferOutCancelTag: {
                if (response.contains(Constants.JSON_NO_DATA)) {
                    if (progressBar != null && progressBar.isShowing()) {
                        progressBar.dismiss();
                    }
                    showAlertDialog(getResources().getString(R.string.Failed), getResources().getString(R.string.Sorry_we_were_not_able_to_process_your_request_Please_try_again_later),
                            getResources().getString(R.string.try_again), getResources().getString(R.string.Discard), Constants.TransferOutCancelTag);
                } else {

                    String res[][] = CustomVolleyRequest.returnResponse(response, Constants.TransferOutCancelJson, Constants.JSON_ARRAY_RESULT);
                    if (res.length > 0) {
                        if (res[0][1].contains("Success")) {
                            if(AllReject.equals("R"))
                            {
                                VanTransferDataModel model = new VanTransferDataModel();
                                model.setTransferCode(transId);
                                model.setDate(createdDate);
                                model.setRouteId(route_id);
                                model.setStatus("IN");

                                int pkey = TransferOutHeaderTableAdapter.insertAllTransferOutHeaderData(model);
                                if (progressBar != null && progressBar.isShowing()) {
                                    progressBar.dismiss();
                                }
                                finish();
                            }
                            else {
                                saveToDB();
                            }

                            // TransferOutHeaderTableAdapter.updateTranOutStatus("SC", transferID);
                            //finish();
                        } else {
                            showAlertDialog(res[0][1], res[0][2], getResources().getString(R.string.ok), "", "");
                        }
                    }
                    break;
                }
            }



            default:
                break;
        }
      } catch (Exception ex) {
          ex.printStackTrace();
          StackTraceElement element = ex.getStackTrace()[0];
          String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
          String fullMessage = String.valueOf(ex) + "\n" + location;
          showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");

      }
    }

    @Override
    public void onVolleyErrorEventListener(String errorMessage, String[] keys, String[] values, Object tag, Object supplementary, String url) {

    }

    @Override
    public void OpenPopup(int pos, int index) {

        try{
        if(!(item_list.get(index).getApproval_status().equals("R"))) {
            if (item_list.get(index).getSpec().equals("Y")) {
                Intent intent = new Intent(this, TransferOutApprovalBatchActivity.class);
                intent.putExtra("ItemCode", item_list.get(index).getItemCode());
                intent.putExtra("ItemID", item_list.get(index).getItmId());
                intent.putExtra("ItemName", item_list.get(index).getItemName());
                intent.putExtra("currHQty", item_list.get(index).getCurrStkHUomQty());
                intent.putExtra("currLQty", item_list.get(index).getCurrStkLUomQty());
                intent.putExtra("currHUom", item_list.get(index).getCurrStkHUom());
                intent.putExtra("currLUom", item_list.get(index).getCurrStkLUom());
                intent.putExtra("trnOutHQty", item_list.get(index).getTrnOutHUomQty());
                intent.putExtra("trnOutLQty", item_list.get(index).getTrnOutLUomQty());
                intent.putExtra("trnOutHUom", item_list.get(index).getTrnOutHUom());
                intent.putExtra("trnOutLUom", item_list.get(index).getTrnOutLUom());

                intent.putExtra("trnOutAHQty", item_list.get(index).getTrnOutAHUomQty());
                intent.putExtra("trnOutALQty", item_list.get(index).getTrnOutALUomQty());
                intent.putExtra("trnOutAHUom", item_list.get(index).getTrnOutAHUom());
                intent.putExtra("trnOutALUom", item_list.get(index).getTrnOutALUom());

                intent.putExtra("balHQty", item_list.get(index).getBalHUomQty());
                intent.putExtra("balLQty", item_list.get(index).getBalLUomQty());
                intent.putExtra("balHUom", item_list.get(index).getBalHUom());
                intent.putExtra("balLUom", item_list.get(index).getBalLUom());
                intent.putExtra("index", String.valueOf(index));
                intent.putExtra("transferID", transId);
                intent.putExtra("transDate", "");
                intent.putExtra("transStatus", "IN");
                intent.putExtra("routeName", "");
                intent.putExtra("WeighingItem", item_list.get(index).getWeighingItem());
                intent.putExtra("ApprovalQtyAchieved", item_list.get(index).getApprovalQtyAchieved());
                //  startActivity(intent);

                startActivityForResult(intent, 1);
            } else if (item_list.get(index).getSpec().equals("S")) {
                Intent intent = new Intent(this, TransferOutApprovalSerialActivity.class);
                intent.putExtra("page", "addNew");

                intent.putExtra("ItemCode", item_list.get(index).getItemCode());
                intent.putExtra("ItemID", item_list.get(index).getItmId());
                intent.putExtra("ItemName", item_list.get(index).getItemName());
                intent.putExtra("currHQty", item_list.get(index).getCurrStkHUomQty());
                intent.putExtra("currLQty", item_list.get(index).getCurrStkLUomQty());
                intent.putExtra("currHUom", item_list.get(index).getCurrStkHUom());
                intent.putExtra("currLUom", item_list.get(index).getCurrStkLUom());
                intent.putExtra("trnOutHQty", item_list.get(index).getTrnOutHUomQty());
                intent.putExtra("trnOutLQty", item_list.get(index).getTrnOutLUomQty());
                intent.putExtra("trnOutHUom", item_list.get(index).getTrnOutHUom());
                intent.putExtra("trnOutLUom", item_list.get(index).getTrnOutLUom());


                intent.putExtra("trnOutAHQty", item_list.get(index).getTrnOutAHUomQty());
                intent.putExtra("trnOutALQty", item_list.get(index).getTrnOutALUomQty());
                intent.putExtra("trnOutAHUom", item_list.get(index).getTrnOutAHUom());
                intent.putExtra("trnOutALUom", item_list.get(index).getTrnOutALUom());

                intent.putExtra("balHQty", item_list.get(index).getBalHUomQty());
                intent.putExtra("balLQty", item_list.get(index).getBalLUomQty());
                intent.putExtra("balHUom", item_list.get(index).getBalHUom());
                intent.putExtra("balLUom", item_list.get(index).getBalLUom());
                intent.putExtra("index", String.valueOf(index));
                intent.putExtra("transferID", transId);
                intent.putExtra("transDate", "");
                intent.putExtra("transStatus", item_list.get(index).getApproval_status());
                intent.putExtra("routeName", "");
                intent.putExtra("ApprovalQtyAchieved", item_list.get(index).getApprovalQtyAchieved());
                //  startActivity(intent);

                startActivityForResult(intent, 1);
            }
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");

        }
    }

    @Override
    public void confirm(String tranHUom, String tranLUom, String tranLHQty, String tranLQty, String balHUom, String balLUom, String balHQty, String balLQty, int pos, int index, String excess) {

    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        try{
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 1) {
            if (resultCode == RESULT_OK) {
                String ApprovalQtyAchieved = data.getStringExtra("ApprovalQtyAchieved");
                String Index = data.getStringExtra("Index");
                item_list.get(Integer.parseInt(Index)).setApprovalQtyAchieved(ApprovalQtyAchieved);

                vanToVanApprovalAdapter.notifyItemChanged(Integer.parseInt(Index));

//
//                Intent intent = new Intent();
//                intent.putExtra("Huom", HigherUOMnameId);
//                intent.putExtra("HuomVal", String.valueOf(higheruomqty));
//                intent.putExtra("Luom", LowerUOMnameId);
//                intent.putExtra("LuomVal", String.valueOf(hloweruomqty));
//                intent.putExtra("AdjHuom", AdjHigherUOMnameId);
//                intent.putExtra("AdjHuomVal", String.valueOf(Adjhigheruomqty));
//                intent.putExtra("AdjLuom", AdjLowerUOMnameId);
//                intent.putExtra("AdjLuomVal", String.valueOf(Adjhloweruomqty));
//                intent.putExtra("Index", String.valueOf(Index));
//
//                Log.d("tempTable", tempTable);
            }
        }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");

        }
    }

}
