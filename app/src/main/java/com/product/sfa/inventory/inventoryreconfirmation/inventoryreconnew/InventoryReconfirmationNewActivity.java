package com.product.sfa.inventory.inventoryreconfirmation.inventoryreconnew;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.inventory.inventoryreconfirmation.InventoryReconfirmationHeaderActivity;
import com.product.sfa.inventory.inventoryreconfirmation.batch.InvReconfirmBatchTableAdapter;
import com.product.sfa.inventory.inventoryreconfirmation.batch.InvReconfirmTempBatchTableAdapter;
import com.product.sfa.inventory.inventoryreconfirmation.invreconfirmdetail.InvReconfirmDataModel;
import com.product.sfa.inventory.inventoryreconfirmation.invreconfirmdetail.InvReconfirmationDetailActivity;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.loadtransfer.LoadTransferReturnemptybottle.EmptyBottleHeaderActivity;
import com.product.sfa.inventory.loadtransfer.details.LoadTransferActivity;
import com.product.sfa.inventory.loadtransfer.details.LoadTransferBadDetailActivity;
import com.product.sfa.inventory.loadtransfer.loadtransferHeaderNew.LoadTransDetailNewAdapter;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.InvReconfirmationHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.InvReconfirmationNewItemAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutBadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoaoutCouponHeaderTable;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.model.LoadOutHeaderDataModel;
import com.product.sfa.utils.sqlite.model.StockDataModel;

import java.util.ArrayList;

public class InventoryReconfirmationNewActivity extends AppCompatActivity implements CustomAlertDialog.OnAlertButtonClickListeners {
    private ArrayList<InvReconfirmDataModel> loadList = new ArrayList<>();


    ImageView ivBack;
    TextView tvActivityTitle;
    View albView;
    RecyclerView rv_transfer_list;
    LinearLayout ll_add;
    RelativeLayout rl_back,rl_menu_layout,rl_add_new_transfer;
    String ispage;
    private InventoryReconfirmHeaderNewAdapter inventoryReconfirmHeaderNewAdapter;
    Animation fadeInAnimation;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        super.onCreate(savedInstanceState);
            InvReconfirmationHeaderTableAdapter.init(this);
            InvReconfirmationNewItemAdapter.init(this);
            InvReconfirmBatchTableAdapter.init(this);
            StockTableAdapter.init(this);
            StockBatchTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            InvReconfirmTempBatchTableAdapter.init(this);
        setContentView(R.layout.activity_inventory_reconf_headeractivity_new);
//        getIntentvalues();
        cast();
        initValuestoView();
        Listener();
        initTransferRecyclerView();


        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }



    private void getIntentvalues() {
        if (getIntent().hasExtra("ispage")) {
            ispage = getIntent().getStringExtra("ispage");

        } else {
            throw new RuntimeException("No PRINT has been send via intent");
        }
    }

    private void initTransferRecyclerView() {
        rv_transfer_list = findViewById(R.id.rv_transfer_list);
        setCustomerLayoutManager();
        inventoryReconfirmHeaderNewAdapter = new InventoryReconfirmHeaderNewAdapter(this, loadList);
        rv_transfer_list.setAdapter(inventoryReconfirmHeaderNewAdapter);
    }
    private void setCustomerLayoutManager() {
        rv_transfer_list.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

    private void Listener() {
        rl_back.setOnClickListener(view -> {
            finish();
        });
        rl_add_new_transfer.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                rl_add_new_transfer.startAnimation(fadeInAnimation);
                InvReconfirmationNewItemAdapter.deleteStockItemsData();
                InvReconfirmTempBatchTableAdapter.deleteTempTable();
                insert();
                Intent intent = new Intent(InventoryReconfirmationNewActivity.this, InvReconfirmationDetailNewActivity.class);
                intent.putExtra("page", "addNew");
                startActivity(intent);
            }
        });
    }

    private void initValuestoView() {
        tvActivityTitle.setText(getResources().getString(R.string.inv_reconfirmation));
        rl_menu_layout.setVisibility(albView.GONE);
    }

    @Override
    public void onBackPressed() {
        finish();
    }


    @Override
    protected void onResume() {
        super.onResume();
        StockBatchTableAdapter.deleteQtyZero();
        getCustomerData();

    }
    private void getCustomerData() {
        try {
            loadList.clear();
            ArrayList<InvReconfirmDataModel> list = new ArrayList<>();
            list.addAll(InvReconfirmationHeaderTableAdapter.getAllHeaderData());
            for (int i = 0; i < list.size(); i++) {
                InvReconfirmDataModel model = new InvReconfirmDataModel();
                model.setTransferCode(list.get(i).getTransferCode());
                model.setDate(list.get(i).getDate());
                model.setTime(list.get(i).getTime());
                model.setHeaderId(list.get(i).getHeaderId());
                loadList.add(model);
            }
            inventoryReconfirmHeaderNewAdapter.notifyDataSetChanged();
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }


    }

    private void cast() {
        try{
        albView = findViewById(R.id.abl_title);
        rl_back = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        rl_menu_layout = albView.findViewById(R.id.rl_menu_layout);
        ll_add = findViewById(R.id.ll_add);
        rl_add_new_transfer = findViewById(R.id.rl_add_new_transfer);
            fadeInAnimation = AnimationUtils.loadAnimation(this, R.anim.dim_and_restore);


        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }



    private void insert() {
        try {
            String prd_ID = "", catId = "", SubCatId = "", Excess = "", newlyAdded = "", CurrStkHUomQty = "", CurrStkHUom = "", CurrStkLUomQty = "", CurrStkLUom = "", Spec = "";
            String weighingItem="";
            ArrayList<StockDataModel> StockList = new ArrayList<>();
            StockList.clear();
            StockList = StockTableAdapter.getItemsForInvReconfirmation();
            for (int i = 0; i < StockList.size(); i++) {
                prd_ID = (StockList.get(i).getItem_id());
                catId = (StockList.get(i).getCatID());
                SubCatId = (StockList.get(i).getSubCatID());
                Excess = (StockList.get(i).getExcessOrShortage());
                newlyAdded = (StockList.get(i).getNewlyAdded());
                Spec = (StockList.get(i).getSpec());
                weighingItem = RouteItemsTableAdapter.getWeighingItem(prd_ID);

//                int stockqty = Integer.parseInt(StockList.get(i).getQuantity());

                ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(StockList.get(i).getItem_id()));

                if(weighingItem.equals("Y")) {
                    String[] returnArrayH = getQtyDistributionDb(uomList, StockList.get(i).getQuantity());
                    double higheruomqty = Double.parseDouble(returnArrayH[1]);
                    CurrStkHUomQty = (String.valueOf(higheruomqty));
                    CurrStkHUom = (returnArrayH[0]);

                    String[] returnArrayL = getLQtyDistributionDb(uomList, returnArrayH[2]);
                    double hloweruomqty = Double.parseDouble(returnArrayL[1]);
                    CurrStkLUomQty = (String.valueOf(hloweruomqty));
                    CurrStkLUom = (returnArrayL[0]);
                }
                else{
                    String[] returnArrayH = getQtyDistribution(uomList, StockList.get(i).getQuantity());
                    int higheruomqty = Integer.parseInt(returnArrayH[1]);
                    CurrStkHUomQty = (String.valueOf(higheruomqty));
                    CurrStkHUom = (returnArrayH[0]);

                    String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
                    int hloweruomqty = Integer.parseInt(returnArrayL[1]);
                    CurrStkLUomQty = (String.valueOf(hloweruomqty));
                    CurrStkLUom = (returnArrayL[0]);
                }

                InvReconfirmationNewItemAdapter.insertAllDetailsData(prd_ID, catId, SubCatId, Excess, newlyAdded, CurrStkHUomQty, CurrStkHUom, CurrStkLUomQty, CurrStkLUom, Spec,weighingItem);
            }
            ArrayList<BatchArrayList> list = StockBatchTableAdapter.getDetailData();
            InvReconfirmBatchTableAdapter.insertAllDetailsData(list);
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");
        }
    }

    private String[] getQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {

        String[] returnArray = {"0", "0", "0", "0"};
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
        return returnArray;
    }
    private String[] getQtyDistributionDb(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0", "0"};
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
        return returnArray;
    }

    private String[] getLQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0", "0"};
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

        return returnArray;
    }
    private String[] getLQtyDistributionDb(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0", "0"};
        if (Double.parseDouble(totalQty) != 0) {
            double total = Double.parseDouble(totalQty);
            for (int i = 0; i < uomList.size(); i++) {
                if (total % Double.parseDouble(uomList.get(i).getUpc()) == 0) {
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

        return returnArray;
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
}
