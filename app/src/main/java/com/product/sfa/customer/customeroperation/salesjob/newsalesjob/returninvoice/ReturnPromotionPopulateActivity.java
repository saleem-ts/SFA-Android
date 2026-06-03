package com.product.sfa.customer.customeroperation.salesjob.newsalesjob.returninvoice;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.DismissKeyboard;
import com.product.sfa.utils.customalertdialog.CustomAlertDialogOld;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.BuyBackReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.ReturnBatchDataTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempBuyBackReturnBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.TempReturnDetailTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.SalesPromoAssignItemsTableAdapter;
import com.product.sfa.utils.sqlite.model.CustomerDataModel;
import com.product.sfa.utils.sqlite.model.ItemsHigherLowerUOMDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;

public class ReturnPromotionPopulateActivity extends AppCompatActivity  implements ReturnPromotionListener , CustomAlertDialogOld.OnAlertButtonClickListeners {

    private ArrayList<ReturnPromotionDataModel> itemList = new ArrayList<>();
    private ArrayList<ReturnPromotionDataModel> itemListSPA = new ArrayList<>();
    private ArrayList<ReturnPromoDetailDataModel> ReturnPromoItemArray = new ArrayList<>();
    private RecyclerView rvItems;
    ReturnListener listener;
    ImageView ivBack;
    RelativeLayout rlTitle,rlBack;
    TextView tvActivityTitle, tvNoData,tvInvoiceNumber,tvTotalBuyBack,tvCase,tvPiece,tvTotalBuyBackTotalQty,tvTotalBuyBackTotalQty1;
    Button btnProceed;
    CustomerDataModel cusData;
    View albView;
    private ReturnPromotionPopulateAdapter returnPromotionAdapter;
    String PageName = "";
    String customer_id, transaction_id,sal_id,prm_id,inv_no,rsnid,rsn,newEQty,item_id,weighingItem;
    String[] itemName = {"Item A","Item B","Item C","Item D","Item E"};
    String[] case_sales_qty = {"0","0","0","0","0"};
    String[] piece_sales_qty = {"50","40","10","10","0"};
    String[] case_qual_qty = {"0","0","0","0","0"};
    String[] piece_qual_qty = {"50","40","10","0","0"};
    String[] case_assign_qty = {"0","0","0","0","0"};
    String[] piece_assign_qty = {"4","0","0","0","10"};
    String[] case_bb_qty = {"0","0","0","0","0"};
    String[] piece_bb_qty = {"4","0","0","0","0"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        try {
            RouteItemsTableAdapter.init(this);
            SalesPromoAssignItemsTableAdapter.init(this);
            TempReturnDetailTableAdapter.init(this);
            RouteItemsSelUOMTableAdapter.init(this);
            CustomerTableAdapter.init(this);
            BuyBackReturnBatchTableAdapter.init(this);
            ReturnBatchDataTableAdapter.init(this);
            TempBuyBackReturnBatchTableAdapter.init(this);

            setContentView(R.layout.activity_return_promotion_populate);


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


    private boolean Validate() {
        double TotalEligibletot = 0.0;
        try {

            for (int i = 0; i < itemList.size(); i++) {

                String weighingFlag = itemList.get(i).getWeighing_item();
                double tot = 0.0;
                double Eligibletot = 0.0;

                if ("Y".equals(weighingFlag)) {
                    double csQty = Double.parseDouble(itemList.get(i).getCase_bb_qty());
                    double pcQty = Double.parseDouble(itemList.get(i).getPiece_bb_qty());
                    double csQtyupc = Double.parseDouble(RouteItemsSelUOMTableAdapter
                            .getUomPrdUpc(itemList.get(i).getSal_itm_id(), itemList.get(i).getSelectedHigherUom()));
                    double pcQtyupc = Double.parseDouble(RouteItemsSelUOMTableAdapter
                            .getUomPrdUpc(itemList.get(i).getSal_itm_id(), itemList.get(i).getSelectedLowerUom()));

                    tot = (csQty * csQtyupc) + (pcQty * pcQtyupc);
                    Eligibletot = Double.parseDouble(itemList.get(i).getTotal_sales_qty());

                } else {
                    int csQty = Integer.parseInt(itemList.get(i).getCase_bb_qty());
                    int pcQty = Integer.parseInt(itemList.get(i).getPiece_bb_qty());
                    int csQtyupc = Integer.parseInt(RouteItemsSelUOMTableAdapter
                            .getUomPrdUpc(itemList.get(i).getSal_itm_id(), itemList.get(i).getSelectedHigherUom()));
                    int pcQtyupc = Integer.parseInt(RouteItemsSelUOMTableAdapter
                            .getUomPrdUpc(itemList.get(i).getSal_itm_id(), itemList.get(i).getSelectedLowerUom()));

                    tot = (csQty * csQtyupc) + (pcQty * pcQtyupc);
                    //Eligibletot = Integer.parseInt(itemList.get(i).getTotal_sales_qty());
                    Eligibletot = (int) Double.parseDouble(itemList.get(i).getTotal_sales_qty());

                }

                if (Eligibletot < tot) {
                    return false;
                }

                TotalEligibletot += tot;
            }
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
        double totalFromView = Double.parseDouble(newEQty.toString().trim());

        if (Math.abs(totalFromView - TotalEligibletot) > 0.0001) {
            return false;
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
            weighingItem = getIntent().getStringExtra("weighingItem");

        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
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
    private String[] getQtyDistributionDb(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0","0","0"};
        try {
            if (Double.parseDouble(totalQty) != 0) {
                double total = Double.parseDouble(totalQty);
                for (int i = 0; i < uomList.size(); i++) {
                    if (total / Double.parseDouble(uomList.get(i).getUpc()) != 0) {
                        returnArray[0] = uomList.get(i).getUomID();
                        returnArray[3] = uomList.get(i).getUomName();
                        returnArray[4] = uomList.get(i).getUpc();
                        returnArray[1] = String.valueOf(total / Double.parseDouble(uomList.get(i).getUpc()));
                        returnArray[2] = String.valueOf(total % Double.parseDouble(uomList.get(i).getUpc()));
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
    private String[] getLQtyDistributionDb(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0","0","0"};
        try {
            if (Double.parseDouble(totalQty) != 0) {
                double total = Double.parseDouble(totalQty);
                for (int i = 0; i < uomList.size(); i++) {
                    if (total % Double.parseDouble(uomList.get(i).getUpc()) == 0) {
                        returnArray[0] = uomList.get(i).getUomID();
                        returnArray[3] = uomList.get(i).getUomName();
                        returnArray[4] = uomList.get(i).getUpc();
                        returnArray[1] = String.valueOf(total / Double.parseDouble(uomList.get(i).getUpc()));
                        returnArray[2] = String.valueOf(total % Double.parseDouble(uomList.get(i).getUpc()));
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
            itemListSPA.addAll(SalesPromoAssignItemsTableAdapter.GetAllDataNewPopulate(sal_id, customer_id));
            ArrayList<ItemsHigherLowerUOMDataModel> Vanhigheruomlist = new ArrayList<>();
            ArrayList<ItemsHigherLowerUOMDataModel> Vanloweruomlist = new ArrayList<>();
            int higheruom = 1;
            int loweruom = 1;
            for (int i = 0; i < itemListSPA.size(); i++) {
                ReturnPromotionDataModel model = new ReturnPromotionDataModel();
                model.setItemName(itemListSPA.get(i).getItemName());
                model.setSal_id(itemListSPA.get(i).getSal_id());
                model.setSal_itm_id(itemListSPA.get(i).getSal_itm_id());
                model.setSpec(itemListSPA.get(i).getSpec());
                model.setWeighing_item(itemListSPA.get(i).getWeighing_item());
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
                uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(itemListSPA.get(i).getSal_itm_id()));
                if (itemListSPA.get(i).getWeighing_item().equals("Y")) {
                    double totalQty;
                    double BuyBackTot = BuyBackReturnBatchTableAdapter.getTotalRequestedQtyDb(itemListSPA.get(i).getSal_itm_id(), sal_id);

                    double tempReqQty = TempBuyBackReturnBatchTableAdapter.getReqBuyQtyDb(itemListSPA.get(i).getSal_itm_id(), sal_id);
                    double tempBatchQty = TempBuyBackReturnBatchTableAdapter.getBatchBuyQtyDb(itemListSPA.get(i).getSal_itm_id(), sal_id);
                    double reqQty = ReturnBatchDataTableAdapter.getReqBuyQtyDb(itemListSPA.get(i).getSal_itm_id(), sal_id, "N", "N");
                    double batchQty = ReturnBatchDataTableAdapter.getBatchBuyQtyDb(itemListSPA.get(i).getSal_itm_id(), sal_id, "N", "N");
                    if (tempBatchQty > 0) {
                        double diffReqQty = BuyBackTot - tempBatchQty;
                        totalQty = diffReqQty;
                    } else if (batchQty > 0) {
                        double diffReQty = BuyBackTot - batchQty;
                        totalQty = diffReQty;
                    } else {
                        totalQty = BuyBackTot;
                    }

                    String[] returnArrayH;
                    if (itemListSPA.get(i).getSpec().equals("N")) {
                        returnArrayH = getQtyDistributionDb(uomList, String.valueOf(Double.parseDouble(newEQty)));
                    } else {
                        returnArrayH = getQtyDistributionDb(uomList, String.valueOf(totalQty));
                    }
                    double higheruomqty = Double.parseDouble(returnArrayH[1]);
                    String VanHigherUOMname = returnArrayH[3];
                    String VanHigherUOMId = returnArrayH[0];
                    higheruom = Integer.parseInt(returnArrayH[4]);

                    String[] returnArrayL = getLQtyDistributionDb(uomList, returnArrayH[2]);
                    double hloweruomqty = Double.parseDouble(returnArrayL[1]);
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
                    //list.setCasePrice("0.00");
                    //list.setPiecePrice("0.00");
                    model.setLowerUpc("0");
                    model.setHigherUpc("0");
                    model.setIndex(i);
                    model.setWeighing_item(itemListSPA.get(i).getWeighing_item());


                    // upc=1;//Integer.parseInt(RouteItemsTableAdapter.getPrdUpc(itemListSPA.get(i).getSal_itm_id()));
                    itemList.add(model);
                } else {
                    int totalQty;
                    int BuyBackTot = BuyBackReturnBatchTableAdapter.getTotalRequestedQtyPopulate(itemListSPA.get(i).getSal_itm_id(), sal_id);

                    int tempReqQty = TempBuyBackReturnBatchTableAdapter.getReqBuyQty(itemListSPA.get(i).getSal_itm_id(), sal_id);
                    int tempBatchQty = TempBuyBackReturnBatchTableAdapter.getBatchBuyQty(itemListSPA.get(i).getSal_itm_id(), sal_id);
                    int reqQty = ReturnBatchDataTableAdapter.getReqBuyQty(itemListSPA.get(i).getSal_itm_id(), sal_id, "N", "N");
                    int batchQty = ReturnBatchDataTableAdapter.getBatchBuyQty(itemListSPA.get(i).getSal_itm_id(), sal_id, "N", "N");
                    if (tempBatchQty > 0) {
                        int diffReqQty = BuyBackTot - tempBatchQty;
                        totalQty = diffReqQty;
                    } else if (batchQty > 0) {
                        int diffReQty = BuyBackTot - batchQty;
                        totalQty = diffReQty;
                    } else {
                        totalQty = BuyBackTot;
                    }

                    String[] returnArrayH;
                    if (itemListSPA.get(i).getSpec().equals("N")) {
                        int qty = 0;
                        try {
                            qty = (int) Double.parseDouble(newEQty);
                        } catch (NumberFormatException e) {
                            e.printStackTrace();
                            qty = 0; // default value or handle gracefully
                        }
                        returnArrayH = getQtyDistribution(uomList, String.valueOf((qty)));
                    } else {
                        returnArrayH = getQtyDistribution(uomList, String.valueOf(totalQty));
                    }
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
                    //list.setCasePrice("0.00");
                    //list.setPiecePrice("0.00");
                    model.setLowerUpc("0");
                    model.setHigherUpc("0");
                    model.setIndex(i);
                    model.setWeighing_item(itemListSPA.get(i).getWeighing_item());

                    // upc=1;//Integer.parseInt(RouteItemsTableAdapter.getPrdUpc(itemListSPA.get(i).getSal_itm_id()));
                    itemList.add(model);
                }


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

//        uomList.clear();
//        uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(item_id));
//        String weighing = RouteItemsTableAdapter.getWeighingItem(item_id);
//
//        if (weighing.equals("Y")) {
//            String[] returnArrayH = getQtyDistributionDb(uomList, String.valueOf(newEQty));
//            double higheruomqty = Double.parseDouble(returnArrayH[1]);
//            String VanHigherUOMname = returnArrayH[3];
//            higheruom = Integer.parseInt(returnArrayH[4]);
//
//            String[] returnArrayL = getLQtyDistributionDb(uomList, returnArrayH[2]);
//            double hloweruomqty = Double.parseDouble(returnArrayL[1]);
//            String VanLowerUOMname = returnArrayL[3];
//            loweruom = Integer.parseInt(returnArrayL[4]);
////            tvTotalBuyBackTotalQty.setText(newEQty.toString());
//            tvTotalBuyBackTotalQty.setText(String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(newEQty)));
////            tvTotalBuyBack.setText(" " + VanHigherUOMname + " : " + higheruomqty + "   " +
////                    VanLowerUOMname + " : " + hloweruomqty);
//            tvTotalBuyBack.setText(" " + VanHigherUOMname + " : " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", higheruomqty) + "   " +
//                    VanLowerUOMname + " : " + String.format(Locale.US, "%,." + StartEndDayProcessSharedPref.getDecimalcount() + "f", hloweruomqty));
//
//        } else {
//            String qtyStr = String.valueOf((int) Math.floor(Double.parseDouble(newEQty)));
//            String[] returnArrayH = getQtyDistribution(uomList, qtyStr);
//            int higheruomqty = Integer.parseInt(returnArrayH[1]);
//            String VanHigherUOMname = returnArrayH[3];
//            higheruom = Integer.parseInt(returnArrayH[4]);
//
//            String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
//            int hloweruomqty = Integer.parseInt(returnArrayL[1]);
//            String VanLowerUOMname = returnArrayL[3];
//            loweruom = Integer.parseInt(returnArrayL[4]);
////
            tvTotalBuyBackTotalQty.setText(newEQty.toString());
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "");
        }
//            tvTotalBuyBack.setText(" " + VanHigherUOMname + " : " + higheruomqty + "   " +
//                    VanLowerUOMname + " : " + hloweruomqty);
//        }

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

            tvActivityTitle.setText(getResources().getString(R.string.buy_back_free));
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
            returnPromotionAdapter = new ReturnPromotionPopulateAdapter(this, itemList, rsnid, PageName, prm_id, inv_no, newEQty, item_id);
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
        if(cusData.getRcs_enforce_buy_back_free().equals("Y")) {
            showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_enter_quantity), getResources().getString(R.string.ok), "", "alert");
        }
        else
        {
            finish();
        }

    }


    private void listener() {
        try {

            rlBack.setOnClickListener(view -> {

                if (cusData.getRcs_enforce_buy_back_free().equals("Y")) {
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.please_enter_quantity), getResources().getString(R.string.ok), "", "alert");
                } else {
                    finish();
                }

            });

            btnProceed.setOnClickListener(view -> {
                if (Validate()) {
                    TempReturnDetailTableAdapter.deletetrxndetail();
                    String s1 = "";
                    for (int i = 0; i < itemList.size(); i++) {

                        if (Double.parseDouble(itemList.get(i).getCase_bb_qty()) != 0 || Double.parseDouble(itemList.get(i).getPiece_bb_qty()) != 0) {
                            ReturnPromoDetailDataModel datamodel = new ReturnPromoDetailDataModel();
                            datamodel.setCld_itm_id(itemList.get(i).getSal_itm_id());
                            prm_id = SalesPromoAssignItemsTableAdapter.getSinglePrmotion(itemList.get(i).getSal_itm_id(), sal_id);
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
                            datamodel.setL_uom_id(itemList.get(i).getSelectedLowerUom());
                            datamodel.setRcaseqty(itemList.get(i).getCase_bb_qty());
                            datamodel.setRpieceqty(itemList.get(i).getPiece_bb_qty());
                            datamodel.setSpec(itemList.get(i).getSpec());
                            datamodel.setWeighing_item(itemList.get(i).getWeighing_item());
                            datamodel.setTotalQty(itemList.get(i).getTotal_sales_qty());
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
                    showAlertDialog(getResources().getString(R.string.alert), getResources().getString(R.string.Qty_Assigned_incorrectly), getResources().getString(R.string.ok), "", "alert");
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
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        try {
            if (requestCode == 1) {
                if (resultCode == RESULT_OK) {
                    // try {

                    String Huom, HuomVal, Luom, LuomVal, PrdId, weighingItem;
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
                    weighingItem = data.getStringExtra("weighingItem");
                    //  reasonId = data.getStringExtra("reasonId");
                    confirmData(PrdId, Huom, Luom, HuomVal, LuomVal, newQty, hUomName, lUomName, Integer.parseInt(Index), Integer.parseInt(Index), weighingItem);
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
    private void confirmData(String PrdId,String LoadInHUom, String LoadInLUom, String LoadInHQty, String LoadInLQty,String newQty,String hUomName,String lUomName, int pos, int index,String weighingItem) {
        try {

            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
            int higheruom=1;
            int loweruom=1;


            uomList.clear();
            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(PrdId));
            if(itemListSPA.get(index).getWeighing_item().equals("Y")){
                double totalQty;
                double BuyBackTot = BuyBackReturnBatchTableAdapter.getTotalRequestedQtyDb(itemListSPA.get(index).getSal_itm_id(),sal_id);

                double tempReqQty = TempBuyBackReturnBatchTableAdapter.getReqBuyQtyDb(itemListSPA.get(index).getSal_itm_id(), sal_id);
                double tempBatchQty = TempBuyBackReturnBatchTableAdapter.getBatchBuyQtyDb(itemListSPA.get(index).getSal_itm_id(), sal_id);
                double reqQty = ReturnBatchDataTableAdapter.getReqBuyQtyDb(itemListSPA.get(index).getSal_itm_id(), sal_id,"N","N");
                double batchQty = ReturnBatchDataTableAdapter.getBatchBuyQtyDb(itemListSPA.get(index).getSal_itm_id(), sal_id,"N","N");
                if (tempBatchQty > 0) {
                    double diffReqQty = BuyBackTot - tempBatchQty;
                    totalQty =diffReqQty;
                } else if (batchQty > 0) {
                    double diffReQty = BuyBackTot - batchQty;
                    totalQty =diffReQty;
                } else {
                    totalQty = BuyBackTot;
                }


                String[] returnArrayH = getQtyDistributionDb(uomList, String.valueOf(totalQty));
                double higheruomqty=Double.parseDouble(returnArrayH[1]);
                String VanHigherUOMname=returnArrayH[3];
                String VanHigherUOMId=returnArrayH[0];
                higheruom=Integer.parseInt(returnArrayH[4]);

                String[] returnArrayL = getLQtyDistributionDb(uomList, returnArrayH[2]);
                double hloweruomqty=Double.parseDouble(returnArrayL[1]);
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
                itemList.get(index).setWeighing_item(itemListSPA.get(index).getWeighing_item());
                double tot = 0;
                int csQtyupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemList.get(index).getSal_itm_id(), itemList.get(index).getSelectedHigherUom()));
                int pcQtyupc =  Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemList.get(index).getSal_itm_id(), itemList.get(index).getSelectedLowerUom()));
                tot =  (Double.parseDouble(LoadInHQty) * csQtyupc) + (Double.parseDouble(LoadInLQty)* pcQtyupc);
                itemList.get(index).setTotal_sales_qty(String.valueOf(tot));

            }else{
                int totalQty;
                int BuyBackTot = BuyBackReturnBatchTableAdapter.getTotalRequestedQty(itemListSPA.get(index).getSal_itm_id(),sal_id);

                int tempReqQty = TempBuyBackReturnBatchTableAdapter.getReqBuyQty(itemListSPA.get(index).getSal_itm_id(), sal_id);
                int tempBatchQty = TempBuyBackReturnBatchTableAdapter.getBatchBuyQty(itemListSPA.get(index).getSal_itm_id(), sal_id);
                int reqQty = ReturnBatchDataTableAdapter.getReqBuyQty(itemListSPA.get(index).getSal_itm_id(), sal_id,"N","N");
                int batchQty = ReturnBatchDataTableAdapter.getBatchBuyQty(itemListSPA.get(index).getSal_itm_id(), sal_id,"N","N");
                if (tempBatchQty > 0) {
                    int diffReqQty = BuyBackTot - tempBatchQty;
                    totalQty =diffReqQty;
                } else if (batchQty > 0) {
                    int diffReQty = BuyBackTot - batchQty;
                    totalQty =diffReQty;
                } else {
                    totalQty = BuyBackTot;
                }


                String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(totalQty));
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
                itemList.get(index).setWeighing_item(itemListSPA.get(index).getWeighing_item());
                int tot = 0;
                int csQtyupc = Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemList.get(index).getSal_itm_id(), itemList.get(index).getSelectedHigherUom()));
                int pcQtyupc =  Integer.parseInt(RouteItemsSelUOMTableAdapter.getUomPrdUpc(itemList.get(index).getSal_itm_id(), itemList.get(index).getSelectedLowerUom()));
                tot =  (Integer.parseInt(LoadInHQty) * csQtyupc) + (Integer.parseInt(LoadInLQty)* pcQtyupc);
                itemList.get(index).setTotal_sales_qty(String.valueOf(tot));

            }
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
}