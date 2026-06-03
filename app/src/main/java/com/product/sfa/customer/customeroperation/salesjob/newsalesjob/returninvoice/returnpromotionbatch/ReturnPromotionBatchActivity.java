package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.returnpromotionbatch;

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

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.ReturnListener;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.ReturnPromoDetailDataModel;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.ReturnPromotionAdapter;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.ReturnPromotionDataModel;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice.ReturnPromotionListener;
import com.product.sfa.customer.customeroperation.salesjob.newsalesjob.salesinvoice.SalesDetailDataModel;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.TempReturnDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TemporarySalesRequestTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SalesPromoAssignItemsTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.ItemsHigherLowerUOMDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class ReturnPromotionBatchActivity extends AppCompact implements ReturnPromotionListener, CustomAlertDialogOld.OnAlertButtonClickListeners {

    private ArrayList<ReturnPromotionDataModel> itemList = new ArrayList<>();
    private ArrayList<ReturnPromotionDataModel> itemListSPA = new ArrayList<>();
    private ArrayList<ReturnPromoDetailDataModel> ReturnPromoItemArray = new ArrayList<>();
    private RecyclerView rvItems;
    ReturnListener listener;
    ImageView ivBack;
    RelativeLayout rlTitle,rlBack;
    TextView tvActivityTitle, tvNoData,tvInvoiceNumber,tvTotalBuyBack,tvCase,tvPiece,tvTotalBuyBackTotalQty;
    Button btnProceed;
    CustomerDataModel cusData;
    View albView;
    private ReturnPromotionBatchAdapter returnPromotionAdapter;
    String PageName = "";
    String customer_id, transaction_id,sal_id,prm_id,inv_no,rsnid,rsn,newEQty,item_id;
    String[] itemName = {"Item A","Item B","Item C","Item D","Item E"};
    String[] case_sales_qty = {"0","0","0","0","0"};
    String[] piece_sales_qty = {"50","40","10","10","0"};
    String[] case_qual_qty = {"0","0","0","0","0"};
    String[] piece_qual_qty = {"50","40","10","0","0"};
    String[] case_assign_qty = {"0","0","0","0","0"};
    String[] piece_assign_qty = {"4","0","0","0","10"};
    String[] case_bb_qty = {"0","0","0","0","0"};
    String[] piece_bb_qty = {"4","0","0","0","0"};
    LanguageManager languageManager;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            RouteItemsTableAdapter.init(this);
            SalesPromoAssignItemsTableAdapter.init(this);
            TempReturnDetailTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            CustomerTableAdapter.init(this);

            setContentView(R.layout.activity_return_promotion_batch);
            new DismissKeyboard(this, findViewById(R.id.rl_return_promotion));
            cast();
            getIntentValues();
            initValuesToViews();
            initCustomerRecyclerView();
            cusData = CustomerTableAdapter.getSingleCustomerType(customer_id);
            getItemData();
            listener();

            if (StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
                CrashReporter.initialize(this, CrashUtil.getDefaultPath());
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }


    private boolean Validate()
    {

        int tot = 0;
        int Eligibletot = 0;
        int upc = 0;

        int TotalEligibletot = 0;
        try{
            for (int i = 0; i < itemList.size(); i++) {

                upc = Integer.parseInt(RouteItemsTableAdapter.getPrdUpc(itemList.get(i).getSal_itm_id()));
                int csQty = Integer.parseInt(itemList.get(i).getCase_bb_qty());
                int pcQty = Integer.parseInt(itemList.get(i).getPiece_bb_qty());
                int csQtyupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemList.get(i).getSal_itm_id(), itemList.get(i).getSelectedHigherUom()));
                int pcQtyupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemList.get(i).getSal_itm_id(), itemList.get(i).getSelectedLowerUom()));
                tot = (csQty * csQtyupc) + (pcQty * pcQtyupc);

                //int EcsQty = Integer.parseInt(itemList.get(i).getCase_assign_qty());
                //int EpcQty = Integer.parseInt(itemList.get(i).getPiece_assign_qty());
                Eligibletot = Integer.parseInt(itemList.get(i).getTotal_sales_qty());

                if (Eligibletot < tot) {
                    return false;
                }
                TotalEligibletot = TotalEligibletot + tot;

            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
        if(Integer.parseInt(tvTotalBuyBackTotalQty.getText().toString().trim())!=TotalEligibletot)
        {
            return  false;
        }
        return true;


    }



    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("customer_id", customer_id);
        outState.putString("transaction_id", transaction_id);
        outState.putString("PageName", PageName);
        outState.putString("sal_id", sal_id);
        outState.putString("prm_id", prm_id);
        outState.putString("item_id", item_id);
        outState.putString("inv_no", inv_no);
        outState.putString("rsnid", rsnid);
        outState.putString("rsn", rsn);
        outState.putString("newEQty", newEQty);

    }

    private void getIntentValues() {
        if (getIntent().hasExtra("customer_id")) {
            customer_id = getIntent().getStringExtra("customer_id");
            transaction_id = getIntent().getStringExtra("transaction_id");
            PageName = getIntent().getStringExtra("PageName");
            sal_id = getIntent().getStringExtra("sal_id");
            prm_id = getIntent().getStringExtra("prm_id");
            item_id = getIntent().getStringExtra("item_id");
            inv_no = getIntent().getStringExtra("inv_no");
            rsnid = getIntent().getStringExtra("rsnid");
            rsn = getIntent().getStringExtra("rsn");
            newEQty = getIntent().getStringExtra("newEQty");

        } else {
            throw new RuntimeException("No Page Name has been send via intent");
        }

    }

    private String[] getQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0","0","0"};
        try {
            if (Integer.parseInt(totalQty) != 0) {
                int total = Integer.parseInt(totalQty);
                for (int i = 0; i < uomList.size(); i++) {
                    if (total / Integer.parseInt(uomList.get(i).getUpc()) != 0) {
                        returnArray[0] = uomList.get(i).getUomID();
                        returnArray[3] = uomList.get(i).getUomName();
                        returnArray[4] = uomList.get(i).getUpc();
                        returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
                        returnArray[2] = String.valueOf(total % Integer.parseInt(uomList.get(i).getUpc()));
                        break;
                    } else {
                        if (total == 0) {
//                        returnArray[0] = uomList.get(i).getUomID();
//                        returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
//                        returnArray[2] = "0";
                            // break;
                        }
                    }
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

        return returnArray;
    }

    private String[] getLQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0","0","0"};
        try {
            if (Integer.parseInt(totalQty) != 0) {
                int total = Integer.parseInt(totalQty);
                for (int i = 0; i < uomList.size(); i++) {
                    if (total % Integer.parseInt(uomList.get(i).getUpc()) == 0) {
                        returnArray[0] = uomList.get(i).getUomID();
                        returnArray[3] = uomList.get(i).getUomName();
                        returnArray[4] = uomList.get(i).getUpc();
                        returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
                        returnArray[2] = String.valueOf(total % Integer.parseInt(uomList.get(i).getUpc()));
                        break;
                    } else {
                        if (total == 0) {
//                        returnArray[0] = uomList.get(i).getUomID();
//                        returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
//                        returnArray[2] = "0";
                            // break;
                        }
                    }
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
        return returnArray;
    }




    private void getItemData() {
        try {

            tvInvoiceNumber.setText(inv_no);
            itemList.clear();
            itemListSPA.clear();
            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
            itemListSPA.addAll(SalesPromoAssignItemsTableAdapter.GetAllDataNew(sal_id, prm_id, customer_id));
            ArrayList<ItemsHigherLowerUOMDataModel> Vanhigheruomlist = new ArrayList<>();
            ArrayList<ItemsHigherLowerUOMDataModel> Vanloweruomlist = new ArrayList<>();
            int higheruom = 1;
            int loweruom = 1;
            for (int i = 0; i < itemListSPA.size(); i++) {
                ReturnPromotionDataModel model = new ReturnPromotionDataModel();
                if (languageManager.getLang().equals("en"))
                    model.setItemName(itemListSPA.get(i).getItemName());
                else
                    model.setItemName(itemListSPA.get(i).getItemName_ar());

                model.setSal_id(itemListSPA.get(i).getSal_id());
                model.setSal_itm_id(itemListSPA.get(i).getSal_itm_id());
                model.setSpec(itemListSPA.get(i).getSpec());
                model.setItmcode(RouteItemsTableAdapter.getSingleItemCode(itemListSPA.get(i).getSal_itm_id()));

//            Vanhigheruomlist = RouteItemsSelUOMTableAdapter.getHigherUom(item_id, Integer.parseInt(newEQty));
//            String VanHigherUOMname = Vanhigheruomlist.get(0).getUomName();
//            //higheruom = Integer.parseInt(Vanhigheruomlist.get(0).getUpc());
//            int higheruomqty = Integer.parseInt(Vanhigheruomlist.get(0).getReminder());
//            Vanloweruomlist = RouteItemsSelUOMTableAdapter.getLowerUom(item_id, Integer.parseInt(newEQty)-Integer.parseInt(Vanhigheruomlist.get(0).getUsedtotqty()));
//            String VanLowerUOMname = Vanloweruomlist.get(0).getUomName();
//            //loweruom = Integer.parseInt(Vanloweruomlist.get(0).getUpc());
//            int hloweruomqty = Integer.parseInt(Vanloweruomlist.get(0).getUsedtotqty());


                uomList.clear();
                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(item_id));

                String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(Integer.parseInt(newEQty)));
                int higheruomqty = Integer.parseInt(returnArrayH[1]);
                String VanHigherUOMname = returnArrayH[3];
                String VanHigherUOMId = returnArrayH[0];
                higheruom = Integer.parseInt(returnArrayH[4]);

                String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
                int hloweruomqty = Integer.parseInt(returnArrayL[1]);
                String VanLowerUOMname = returnArrayL[3];
                String VanLowerUOMId = returnArrayL[0];
                loweruom = Integer.parseInt(returnArrayL[4]);


                model.setCase_assign_uomId(String.valueOf(VanHigherUOMId));
                model.setCase_assign_uom(String.valueOf(VanHigherUOMname));
                model.setPiece_assign_uomId(String.valueOf(VanLowerUOMId));
                model.setPiece_assign_uom(String.valueOf(VanLowerUOMname));
                model.setTotal_sales_qty(String.valueOf(newEQty));
                model.setCase_sales_qty(String.valueOf(higheruomqty));
                model.setPiece_sales_qty(String.valueOf(hloweruomqty));
                model.setCase_bb_qty("0");
                model.setPiece_bb_qty("0");
                model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(itemListSPA.get(i).getSal_itm_id()));
                model.setSelectedHigherUom("0");
                model.setSelectedLowerUom("0");
                model.setSelectedHigherUomName("");
                model.setSelectedLowerUomName("");
                //list.setCasePrice("0.00");
                //list.setPiecePrice("0.00");
                model.setLowerUpc("0");
                model.setHigherUpc("0");
                model.setIndex(i);


                // upc=1;//Integer.parseInt(RouteItemsTableAdapter.getPrdUpc(itemListSPA.get(i).getSal_itm_id()));
                itemList.add(model);

            }
            returnPromotionAdapter.notifyDataSetChanged();
            //int csqty=(Integer.parseInt(newEQty.toString())/upc);
            //int pcqty=(Integer.parseInt(newEQty.toString())%upc);
            //tvTotalBuyBack.setText(String.valueOf(csqty)+"/"+String.valueOf(pcqty));
            //tvTotalBuyBack.setText(" Case:  "+String.valueOf(csqty)+"   Piece:  "+String.valueOf(pcqty));


//        Vanhigheruomlist = RouteItemsSelUOMTableAdapter.getHigherUom(item_id, Integer.parseInt(newEQty));
//        String VanHigherUOMname = Vanhigheruomlist.get(0).getUomName();
//        //higheruom = Integer.parseInt(Vanhigheruomlist.get(0).getUpc());
//        int higheruomqty = Integer.parseInt(Vanhigheruomlist.get(0).getReminder());
//        Vanloweruomlist = RouteItemsSelUOMTableAdapter.getLowerUom(item_id, Integer.parseInt(newEQty)-Integer.parseInt(Vanhigheruomlist.get(0).getUsedtotqty()));
//        String VanLowerUOMname = Vanloweruomlist.get(0).getUomName();
//        //loweruom = Integer.parseInt(Vanloweruomlist.get(0).getUpc());
//        int hloweruomqty = Integer.parseInt(Vanloweruomlist.get(0).getUsedtotqty());
//        //int cqty =0;
//        //int pqty =0;

            uomList.clear();
            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(item_id));

            String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(Integer.parseInt(newEQty)));
            int higheruomqty = Integer.parseInt(returnArrayH[1]);
            String VanHigherUOMname = returnArrayH[3];
            higheruom = Integer.parseInt(returnArrayH[4]);

            String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
            int hloweruomqty = Integer.parseInt(returnArrayL[1]);
            String VanLowerUOMname = returnArrayL[3];
            loweruom = Integer.parseInt(returnArrayL[4]);

            tvTotalBuyBackTotalQty.setText(newEQty.toString());
            tvTotalBuyBack.setText(" " + VanHigherUOMname + " :  " + String.valueOf(higheruomqty) + "   " + VanLowerUOMname + " :  " + String.valueOf(hloweruomqty));
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }


    }

    private void cast() {
        try {
            albView = findViewById(R.id.abl_customer_selection);
            ivBack = albView.findViewById(R.id.iv_back);
            rlBack = albView.findViewById(R.id.rl_back);
            tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
            rlTitle = albView.findViewById(R.id.rl_title);
            tvNoData = findViewById(R.id.tv_nodata);
            tvInvoiceNumber = findViewById(R.id.tv_invoice_number_return_promotion);
            tvTotalBuyBack = findViewById(R.id.tv_total_buy_back_return_promotion);
            tvTotalBuyBackTotalQty = findViewById(R.id.tv_total_buy_back_tot_return_promotion);
            tvCase = findViewById(R.id.tv_case);
            tvPiece = findViewById(R.id.tv_piece);
            btnProceed = findViewById(R.id.btn_proceed_return_promotion);
            languageManager = new LanguageManager(this);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }


    }

    private void initValuesToViews() {
        try {

            tvActivityTitle.setText(R.string.buy_back_free);
            ivBack.setAlpha(0.5f);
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
            rvItems = findViewById(R.id.rv_items_return_promotion);
            rvItems.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
            returnPromotionAdapter = new ReturnPromotionBatchAdapter(this, itemList, rsnid, PageName, prm_id, inv_no, newEQty);
            rvItems.setAdapter(returnPromotionAdapter);
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }


    private void clearData() {
        itemList.clear();
        returnPromotionAdapter.notifyDataSetChanged();
    }

    @Override
    public void onBackPressed() {
        try {
            if (cusData.getRcs_enforce_buy_back_free().equals("Y")) {
                showAlertDialog("Alert", "Please enter qty", "OK", "", "alert");
            } else {
                finish();
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }

    }


    private void listener() {
        try {

            rlBack.setOnClickListener(view -> {

                if (cusData.getRcs_enforce_buy_back_free().equals("Y")) {
                    showAlertDialog("Alert", "Please enter qty", "OK", "", "alert");
                } else {
                    finish();
                }

            });

            btnProceed.setOnClickListener(view -> {
                if (Validate()) {
                    TempReturnDetailTableAdapter.deletetrxndetail();
                    String s1 = "";
                    for (int i = 0; i < itemList.size(); i++) {

                        if (Integer.parseInt(itemList.get(i).getCase_bb_qty()) != 0 || Integer.parseInt(itemList.get(i).getPiece_bb_qty()) != 0) {
                            ReturnPromoDetailDataModel datamodel = new ReturnPromoDetailDataModel();
                            datamodel.setCld_itm_id(itemList.get(i).getSal_itm_id());
                            datamodel.setCld_itm_name(RouteItemsTableAdapter.getSingleItemName(itemList.get(i).getSal_itm_id()));
                            datamodel.setInv_no(inv_no);
                            datamodel.setRsn(rsn);
                            datamodel.setRsn_id(rsnid);
                            datamodel.setPrm_id(prm_id);
                            datamodel.setSal_id(itemList.get(i).getSal_id());
                            datamodel.setSpa_prm_id(prm_id);
                            //datamodel.setSpa_prd_id(prm_id);
                            datamodel.setPrn_trn_id(itemList.get(i).getSal_id() + "0" + prm_id);
                            s1 = itemList.get(i).getSal_id() + "0" + prm_id;
                            datamodel.setUpc(RouteItemsTableAdapter.getPrdUpc(itemList.get(i).getSal_itm_id()));
                            datamodel.setH_uom_id(itemList.get(i).getSelectedHigherUom());
                            if (itemList.get(i).getSelectedLowerUom().equals("")) {
                                datamodel.setL_uom_id("0");
                            } else
                                datamodel.setL_uom_id(itemList.get(i).getSelectedLowerUom());
                            datamodel.setRcaseqty(itemList.get(i).getCase_bb_qty());
                            datamodel.setRpieceqty(itemList.get(i).getPiece_bb_qty());
                            datamodel.setSpec(itemList.get(i).getSpec());
                            datamodel.setEcaseqty("0");
                            datamodel.setEpieceqty("0");
                            datamodel.setRqty("0");
                            datamodel.setType("BBF" + PageName);

                            ReturnPromoItemArray.add(datamodel);
                        }
                    }
                    TempReturnDetailTableAdapter.insertAllDetails(ReturnPromoItemArray);


                    Intent intent = new Intent("ret");
                    intent.putExtra("inv_no", inv_no);
                    intent.putExtra("inv_no", inv_no);
                    intent.putExtra("prn_trn_id", s1);
                    intent.putExtra("rsnid", rsnid);
                    intent.putExtra("rsn", rsn);
                    intent.setPackage(getPackageName());
                    this.sendBroadcast(intent);
                    finish();
                } else {
                    showAlertDialog("Alert", "Qty Assigned incorrectly", "OK", "", "alert");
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

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        try {
            if (requestCode == 1) {
                if (resultCode == RESULT_OK) {
                    // try {

                    String Huom, HuomVal, Luom, LuomVal, PrdId;
                    String Index;
                    String newQty, hUomName, lUomName;
                    Huom = data.getStringExtra("Huom");
                    HuomVal = data.getStringExtra("HuomVal");
                    Luom = data.getStringExtra("Luom");
                    LuomVal = data.getStringExtra("LuomVal");
                    Index = data.getStringExtra("Index");
                    newQty = data.getStringExtra("newQty");
                    hUomName = data.getStringExtra("HuomName");
                    lUomName = data.getStringExtra("LuomName");
                    PrdId = data.getStringExtra("PrdId");
                    //  reasonId = data.getStringExtra("reasonId");
                    confirmData(PrdId, Huom, Luom, HuomVal, LuomVal, newQty, hUomName, lUomName, Integer.parseInt(Index), Integer.parseInt(Index));
//                }
//                catch (Exception e){
//                    showAlertDialog("Alert", String.valueOf(e), "OK", "", "");
//                }
                    //   confirmData(adjh, String adjLUom, String adjHQty, String adjLQty, String LoadInHUom, String LoadInLUom, String LoadInHQty, String LoadInLQty, int pos, int index) {
                    //  confirmData(Huom,Luom,HuomVal,LuomVal,AdjHuom,AdjLuom,AdjHuomVal,AdjLuomVal,Integer.parseInt(Index),Integer.parseInt(Index));
                }
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
    }
    private void confirmData(String PrdId,String LoadInHUom, String LoadInLUom, String LoadInHQty, String LoadInLQty,String newQty,String hUomName,String lUomName, int pos, int index) {
        try {
//            tvInvoiceNumber.setText(inv_no);
//            itemList.clear();
//            itemListSPA.clear();
            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
//            itemListSPA.addAll(SalesPromoAssignItemsTableAdapter.GetAllDataNew(sal_id,prm_id,customer_id));
//            ArrayList<ItemsHigherLowerUOMDataModel> Vanhigheruomlist = new ArrayList<>();
//            ArrayList<ItemsHigherLowerUOMDataModel> Vanloweruomlist = new ArrayList<>();
            int higheruom=1;
            int loweruom=1;
//            for (int i = 0; i < itemListSPA.size(); i++) {
//                ReturnPromotionDataModel model = new ReturnPromotionDataModel();
//                model.setItemName(itemList.get(pos).getItemName());
//                model.setSal_id(itemList.get(pos).getSal_id());
//                model.setSal_itm_id(PrdId);
//                model.setSpec(itemList.get(pos).getSpec());
//                model.setItmcode(RouteItemsTableAdapter.getSingleItemCode(PrdId));




//                uomList.clear();
//                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(PrdId));
//
//                String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(Integer.parseInt(newQty)));
//                int higheruomqty=Integer.parseInt(returnArrayH[1]);
//                String VanHigherUOMname=returnArrayH[3];
//                String VanHigherUOMId=returnArrayH[0];
//                higheruom=Integer.parseInt(returnArrayH[4]);
//
//                String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
//                int hloweruomqty=Integer.parseInt(returnArrayL[1]);
//                String VanLowerUOMname=returnArrayL[3];
//                String VanLowerUOMId=returnArrayL[0];
//                loweruom=Integer.parseInt(returnArrayL[4]);


//                model.setCase_assign_uomId(String.valueOf(VanHigherUOMId));
//                model.setCase_assign_uom(String.valueOf(VanHigherUOMname));
//                model.setPiece_assign_uomId(String.valueOf(VanLowerUOMId));
//                model.setPiece_assign_uom(String.valueOf(VanLowerUOMname));
//                model.setTotal_sales_qty(String.valueOf(newQty));
//                model.setCase_sales_qty(String.valueOf(higheruomqty));
//                model.setPiece_sales_qty(String.valueOf(hloweruomqty));
//                model.setCase_bb_qty(LoadInHQty);
//                model.setPiece_bb_qty(LoadInLQty);
//                model.setUomList(RouteItemsSelUOMTableAdapter.getUomForSinglePrdwithoutpc(PrdId));
//                model.setSelectedHigherUomName(hUomName);
//                model.setSelectedLowerUomName(lUomName);
//                model.setSelectedHigherUom(LoadInHUom);
//                model.setSelectedLowerUom(LoadInLUom);
//                //list.setCasePrice("0.00");
//                //list.setPiecePrice("0.00");
//                model.setLowerUpc("0");
//                model.setHigherUpc("0");
//                model.setIndex(pos);
//
//
//                // upc=1;//Integer.parseInt(RouteItemsTableAdapter.getPrdUpc(itemListSPA.get(i).getSal_itm_id()));
//                itemList.add(model);
//
////            }
//            returnPromotionAdapter.notifyDataSetChanged();

            uomList.clear();
            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(PrdId));

            String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(Integer.parseInt(newQty)));
            int higheruomqty=Integer.parseInt(returnArrayH[1]);
            String VanHigherUOMname=returnArrayH[3];
            String VanHigherUOMId=returnArrayH[0];
            higheruom=Integer.parseInt(returnArrayH[4]);

            String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
            int hloweruomqty=Integer.parseInt(returnArrayL[1]);
            String VanLowerUOMname=returnArrayL[3];
            String VanLowerUOMId=returnArrayL[0];
            loweruom=Integer.parseInt(returnArrayL[4]);



            itemList.get(index).setCase_assign_uomId(VanHigherUOMId);
            itemList.get(index).setCase_assign_uom(VanHigherUOMname);
            itemList.get(index).setPiece_assign_uomId(VanLowerUOMId);
            itemList.get(index).setPiece_assign_uom(VanLowerUOMname);
            itemList.get(index).setCase_sales_qty(String.valueOf(higheruomqty));
            itemList.get(index).setPiece_sales_qty(String.valueOf(hloweruomqty));
            itemList.get(index).setCase_bb_qty(LoadInHQty);
            itemList.get(index).setPiece_bb_qty(LoadInLQty);
            itemList.get(index).setSelectedHigherUomName(hUomName);
            itemList.get(index).setSelectedLowerUomName(lUomName);
            itemList.get(index).setSelectedHigherUom(LoadInHUom);
            itemList.get(index).setSelectedLowerUom(LoadInLUom);
            itemList.get(index).setTotal_sales_qty(newQty);

            returnPromotionAdapter.notifyDataSetChanged();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
        // finalQtyChcking();
    }

    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialogOld.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(false)
                .show();
    }

    @Override
    public void PlusPressed(int pos) {

    }

    @Override
    public void SaveData(String Comment, String isPage, String date) {

    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}