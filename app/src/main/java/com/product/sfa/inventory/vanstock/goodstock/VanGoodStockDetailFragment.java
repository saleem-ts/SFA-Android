package com.product.sfa.inventory.vanstock.goodstock;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.TextView;

import com.product.sfa.R;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.model.ItemsHigherLowerUOMDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;
import java.util.Locale;


public class VanGoodStockDetailFragment extends DialogFragment {
    Context mContext;
    View view;
    String ItemCode,ItemName,ItemID;
    String VanStockQty,VanStkHuom, VanStkLuom, VanStkHuomQty, VanStkLuomQty;
    String LoadinQty;
    String GrQty;
    String SlQty;
    String OffloadQty;

    String Tr_Out_Qty,Tr_In_Qty,InvExcess,InvShort,weighingItem="";


    TextView tvItemCodeVanBadStk, tvItemNameVanBadStk, tvLoadInUom, tvLoadInUomH, tvLoadInUomL, tvLoadInUomHQty,
            tvLoadInUomLQty, tvLoadInTotal, tvGrQtyUom, tvGrUomH, tvGrUomL, tvGrUomHQty, tvGrUomLQty, tvGrTotal,
            tvSaleUom, tvSaleUomH, tvSaleUomL, tvSaleUomHQty, tvSaleUomLQty, tvSaleTotal,
            tvOffloadBadUom, tvOffloadBadUomH, tvOffloadBadUomL, tvOffloadBadUomHQty, tvOffloadBadUomLQty, tvOffloadBadTotal,
            tvVanBadUom,  tvVanBadUomH, tvVanBadUomL, tvVanBadUomHQty, tvVanBadUomLQty, tvVanBadTotal,
            tvTransOutHUom, tvTransOutHUomQty, tvTransOutLUom, tvTransOutLUomQty, tvTransOutTotal,
            tvTransInHUom, tvTransInHUomQty, tvTransInLUom, tvTransInLUomQty, tvTransInTotal,
            tvinv_ExcessHUom, tvinv_ExcessHUomQty, tvinv_ExcessLUom, tvinv_ExcessLUomQty, tvinv_ExcessTotal,
            tvinv_ShrtHUom, tvinv_ShrtHUomQty, tvinv_ShrtLUom, tvinv_ShrtLUomQty, tvinv_ShrtTotal;

    Button btnConfirmBadVanStk;
    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";


    private String mParam1;
    private String mParam2;

    public VanGoodStockDetailFragment() {
        // Required empty public constructor
    }

    public void onDismiss(@NonNull DialogInterface dialog) {

        FragmentManager fragmentManager = getChildFragmentManager();
        FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
        if (fragmentManager.getBackStackEntryCount() > 0)
            fragmentManager.popBackStack();
        fragmentTransaction.commit();
        super.onDismiss(dialog);
    }
    public void onStart() {
        super.onStart();

        Dialog dialog = getDialog();
        if (dialog != null) {
            Window window = dialog.getWindow();
            if (window != null) {
                window.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
                window.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            }
        }
    }
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;

    }


    public static VanGoodStockDetailFragment newInstance(String param1, String param2) {
        VanGoodStockDetailFragment fragment = new VanGoodStockDetailFragment();
        Bundle args = new Bundle();
        args.putString(ARG_PARAM1, param1);
        args.putString(ARG_PARAM2, param2);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            mParam1 = getArguments().getString(ARG_PARAM1);
            mParam2 = getArguments().getString(ARG_PARAM2);
        }
    }



    private String[] getQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0","0"};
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
//                        returnArray[0] = uomList.get(i).getUomID();
//                        returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
//                        returnArray[2] = "0";
                        // break;
                    }
                }
            }
        }

        return returnArray;
    }

    private String[] getLQtyDistribution(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0","0"};
        if (Integer.parseInt(totalQty) != 0) {
            int total = Integer.parseInt(totalQty);
            for (int i = 0; i < uomList.size(); i++) {
                if (total % Integer.parseInt(uomList.get(i).getUpc()) == 0 ) {
                    returnArray[0] = uomList.get(i).getUomID();
                    returnArray[3] = uomList.get(i).getUomName();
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

        return returnArray;
    }
    private String[] getQtyDistributionDb(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0","0"};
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
//                        returnArray[0] = uomList.get(i).getUomID();
//                        returnArray[1] = String.valueOf(total / Integer.parseInt(uomList.get(i).getUpc()));
//                        returnArray[2] = "0";
                        // break;
                    }
                }
            }
        }

        return returnArray;
    }

    private String[] getLQtyDistributionDb(ArrayList<SpinnerDataModelUOM> uomList, String totalQty) {
        String[] returnArray = {"0", "0", "0","0"};
        if (Double.parseDouble(totalQty) != 0) {
            double total = Double.parseDouble(totalQty);
            for (int i = 0; i < uomList.size(); i++) {
                if (total % Double.parseDouble(uomList.get(i).getUpc()) == 0 ) {
                    returnArray[0] = uomList.get(i).getUomID();
                    returnArray[3] = uomList.get(i).getUomName();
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

        return returnArray;
    }


    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        view=inflater.inflate(R.layout.fragment_van_bad_stock_detail, container, false);
        try{
        RouteItemsSelUOMTableAdapter.init(mContext);
        getIntentData();
        cast();
        initValuesToValues();

        btnConfirmBadVanStk.setOnClickListener(v -> {
            dismiss();
        });
        } catch (Exception ex) {
            ex.printStackTrace();

        }
        return view;
    }

    private void initValuesToValues() {
        try{
        tvItemCodeVanBadStk.setText(ItemCode);
        tvItemNameVanBadStk.setText(ItemName);

        if (Double.parseDouble(VanStkHuomQty) == 0) {
            tvVanBadUomH.setText("-");
        } else {
            tvVanBadUomH.setText(VanStkHuom);
        }
        if (Double.parseDouble(VanStkLuomQty) == 0) {
            tvVanBadUomL.setText("-");
        } else {
            tvVanBadUomL.setText(VanStkLuom);
        }



        if (weighingItem.equals("Y")) {


            tvVanBadUomHQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(VanStkHuomQty)));


            tvVanBadUomLQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(VanStkLuomQty)));


            String VanStkQtyOnly = VanStockQty.replaceAll("[^0-9.]", "");
            //tvVanBadTotal.setText(VanStockQty);
//            tvVanBadTotal.setText("("+String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(VanStkQtyOnly)) + " " + RouteItemsSelUOMTableAdapter.getMinUom(ItemID) + ")");
            tvVanBadTotal.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(VanStkQtyOnly)) + " " + RouteItemsSelUOMTableAdapter.getMinUom(ItemID));
            double TotLoadinQty = Double.parseDouble(LoadinQty);
            ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
            uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(ItemID));
            String[] returnArrayH = getQtyDistributionDb(uomList, String.valueOf(TotLoadinQty));
            double Loadinhigheruomqty = Double.parseDouble(returnArrayH[1]);
            String LoadinHigherUOMname = returnArrayH[3];

            String[] returnArrayL = getLQtyDistributionDb(uomList, returnArrayH[2]);
            double Loadinhloweruomqty = Double.parseDouble(returnArrayL[1]);
            String LoadinLowerUOMname = returnArrayL[3];


            if (Loadinhigheruomqty == 0) {
                tvLoadInUomH.setText("-");
            } else {
                tvLoadInUomH.setText(LoadinHigherUOMname);
            }
            if (Loadinhloweruomqty == 0) {
                tvLoadInUomL.setText("-");
            } else {
                tvLoadInUomL.setText(LoadinLowerUOMname);
            }
            tvLoadInUomHQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Loadinhigheruomqty));
            tvLoadInUomLQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Loadinhloweruomqty));

            tvLoadInTotal.setText( String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(LoadinQty)) + " " + RouteItemsSelUOMTableAdapter.getMinUom(ItemID));
//            tvLoadInTotal.setText("(" + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(LoadinQty)) + " " + RouteItemsSelUOMTableAdapter.getMinUom(ItemID) + ")");

            double TotGrQty = Double.parseDouble(GrQty);
            double TotTrInQty = Double.parseDouble(Tr_In_Qty);
            double TotTrOutQty = Double.parseDouble(Tr_Out_Qty);
            double TotInvExcess = Double.parseDouble(InvExcess);
            double TotInvShort = Double.parseDouble(InvShort);
            if (TotInvShort < 0)
                TotInvShort = -1 * TotInvShort;

            ArrayList<SpinnerDataModelUOM> uomList1 = new ArrayList<>();
            uomList1.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(ItemID));
            String[] returnArrayH1 = getQtyDistributionDb(uomList1, String.valueOf(TotGrQty));
            double Grhigheruomqty = Double.parseDouble(returnArrayH1[1]);
            String GrHigherUOMname = returnArrayH1[3];

            String[] returnArrayL1 = getLQtyDistributionDb(uomList1, returnArrayH1[2]);
            double Grhloweruomqty = Double.parseDouble(returnArrayL1[1]);
            String GrLowerUOMname = returnArrayL1[3];

            ArrayList<SpinnerDataModelUOM> uomListTrIn = new ArrayList<>();
            uomListTrIn.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(ItemID));
            String[] TrInH = getQtyDistributionDb(uomListTrIn, String.valueOf(TotTrInQty));
            double TrInHUomQty = Double.parseDouble(TrInH[1]);
            String TrInHUOMName = TrInH[3];

            String[] TrInL = getLQtyDistributionDb(uomListTrIn, TrInH[2]);
            double TrInLUomqty = Double.parseDouble(TrInL[1]);
            String TrInLUOMName = TrInL[3];

            ArrayList<SpinnerDataModelUOM> uomListTrOut = new ArrayList<>();
            uomListTrOut.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(ItemID));
            String[] TrOutH = getQtyDistributionDb(uomListTrOut, String.valueOf(TotTrOutQty));
            double TrOutHUomQty = Double.parseDouble(TrOutH[1]);
            String TrOutHUOMName = TrOutH[3];

            String[] TrOutL = getLQtyDistributionDb(uomListTrOut, TrOutH[2]);
            double TrOutLUomqty = Double.parseDouble(TrOutL[1]);
            String TrOutLUOMName = TrOutL[3];


            ArrayList<SpinnerDataModelUOM> uomListInvEx = new ArrayList<>();
            uomListInvEx.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(ItemID));
            String[] InvExH = getQtyDistributionDb(uomListTrOut, String.valueOf(TotInvExcess));
            double InvExcessQtyH = Double.parseDouble(InvExH[1]);
            String InvExcessHUOMName = InvExH[3];

            String[] InvExL = getLQtyDistributionDb(uomListInvEx, InvExH[2]);
            double InvExcessQtyL = Double.parseDouble(InvExL[1]);
            String InvExcessLUOMName = InvExL[3];

            if (InvExcessQtyH == 0) {
                tvinv_ExcessHUom.setText("-");
            } else {
                tvinv_ExcessHUom.setText(InvExcessHUOMName);
            }
            if (InvExcessQtyL == 0) {
                tvinv_ExcessLUom.setText("-");
            } else {
                tvinv_ExcessLUom.setText(InvExcessLUOMName);
            }
            tvinv_ExcessHUomQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", InvExcessQtyH));

            tvinv_ExcessLUomQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", InvExcessQtyL));

            tvinv_ExcessTotal.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", TotInvExcess) + " " + RouteItemsSelUOMTableAdapter.getMinUom(ItemID));
//            tvinv_ExcessTotal.setText("(" + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", TotInvExcess) + " " + RouteItemsSelUOMTableAdapter.getMinUom(ItemID) + ")");

            ArrayList<SpinnerDataModelUOM> uomListInvShL = new ArrayList<>();
            uomListInvShL.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(ItemID));
            String[] InvShH = getQtyDistributionDb(uomListTrOut, String.valueOf(TotInvShort));
            double InvShrtQtyL = Double.parseDouble(InvShH[1]);
            String InvShrtHUOMName = InvShH[3];

            String[] InvShL = getLQtyDistributionDb(uomListInvEx, InvShH[2]);
            double InvShortL = Double.parseDouble(InvShL[1]);
            String InvShortLUOMName = InvShL[3];

            if (InvShrtQtyL == 0) {
                tvinv_ShrtHUom.setText("-");
            } else {
                tvinv_ShrtHUom.setText(InvShrtHUOMName);
            }
            if (InvShortL == 0) {
                tvinv_ShrtLUom.setText("-");
            } else {
                tvinv_ShrtLUom.setText(InvShortLUOMName);
            }


            tvinv_ShrtHUomQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", InvShrtQtyL));

            tvinv_ShrtLUomQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", InvShortL));

            tvinv_ShrtTotal.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", TotInvShort) + " " + RouteItemsSelUOMTableAdapter.getMinUom(ItemID));
//            tvinv_ShrtTotal.setText("(" + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", TotInvShort) + " " + RouteItemsSelUOMTableAdapter.getMinUom(ItemID) + ")");


            if (Grhigheruomqty == 0) {
                tvGrUomH.setText("-");
            } else {
                tvGrUomH.setText(GrHigherUOMname);
            }
            if (Grhloweruomqty == 0) {
                tvGrUomL.setText("-");
            } else {
                tvGrUomL.setText(GrLowerUOMname);
            }

            tvGrUomHQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Grhigheruomqty));
            tvGrUomLQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Grhloweruomqty));

            tvGrTotal.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(GrQty)) + " " + RouteItemsSelUOMTableAdapter.getMinUom(ItemID));
//            tvGrTotal.setText("(" + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(GrQty)) + " " + RouteItemsSelUOMTableAdapter.getMinUom(ItemID) + ")");



            if (TrInHUomQty == 0) {
                tvTransInHUom.setText("-");
            } else {
                tvTransInHUom.setText(TrInHUOMName);
            }
            if (TrInLUomqty == 0) {
                tvTransInLUom.setText("-");
            } else {
                tvTransInLUom.setText(TrInLUOMName);
            }

            tvTransInHUomQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", TrInHUomQty));

            tvTransInLUomQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", TrInLUomqty));

            tvTransInTotal.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(Tr_In_Qty)) + " " + RouteItemsSelUOMTableAdapter.getMinUom(ItemID));
//            tvTransInTotal.setText("(" + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(Tr_In_Qty)) + " " + RouteItemsSelUOMTableAdapter.getMinUom(ItemID) + ")");

            if (TrOutHUomQty == 0) {
                tvTransOutHUom.setText("-");
            } else {
                tvTransOutHUom.setText(TrOutHUOMName);
            }
            if (TrOutLUomqty == 0) {
                tvTransOutLUom.setText("-");
            } else {
                tvTransOutLUom.setText(TrOutLUOMName);
            }

            tvTransOutHUomQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", TrOutHUomQty));

            tvTransOutLUomQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", TrOutLUomqty));

            tvTransOutTotal.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(Tr_Out_Qty)) + " " + RouteItemsSelUOMTableAdapter.getMinUom(ItemID));
//            tvTransOutTotal.setText("(" + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(Tr_Out_Qty)) + " " + RouteItemsSelUOMTableAdapter.getMinUom(ItemID) + ")");


            double TotSlQty = Double.parseDouble(SlQty);

            ArrayList<SpinnerDataModelUOM> uomList2 = new ArrayList<>();
            uomList2.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(ItemID));
            String[] returnArrayH2 = getQtyDistributionDb(uomList2, String.valueOf(TotSlQty));
            double Slhigheruomqty = Double.parseDouble(returnArrayH2[1]);
            String SlHigherUOMname = returnArrayH2[3];

            String[] returnArrayL2 = getLQtyDistributionDb(uomList2, returnArrayH2[2]);
            double Slhloweruomqty = Double.parseDouble(returnArrayL2[1]);
            String SlLowerUOMname = returnArrayL2[3];


            if (Slhigheruomqty == 0) {
                tvSaleUomH.setText("-");
            } else {
                tvSaleUomH.setText(SlHigherUOMname);
            }
            if (Slhloweruomqty == 0) {
                tvSaleUomL.setText("-");
            } else {
                tvSaleUomL.setText(SlLowerUOMname);
            }
            tvSaleUomHQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Slhigheruomqty));

            tvSaleUomLQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Slhloweruomqty));

            tvSaleTotal.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(SlQty)) + " " + RouteItemsSelUOMTableAdapter.getMinUom(ItemID));
//            tvSaleTotal.setText("(" + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(SlQty)) + " " + RouteItemsSelUOMTableAdapter.getMinUom(ItemID) + ")");


            double TotOffloadQty = Double.parseDouble(OffloadQty);


            ArrayList<SpinnerDataModelUOM> uomList3 = new ArrayList<>();
            uomList3.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(ItemID));
            String[] returnArrayH3 = getQtyDistributionDb(uomList3, String.valueOf(TotOffloadQty));
            double Offloadhigheruomqty = Double.parseDouble(returnArrayH3[1]);
            String OffloadHigherUOMname = returnArrayH3[3];

            String[] returnArrayL3 = getLQtyDistributionDb(uomList3, returnArrayH3[2]);
            double Offloadhloweruomqty = Double.parseDouble(returnArrayL3[1]);
            String OffloadLowerUOMname = returnArrayL3[3];


            if (Offloadhigheruomqty == 0) {
                tvOffloadBadUomH.setText("-");
            } else {
                tvOffloadBadUomH.setText(OffloadHigherUOMname);
            }
            if (Offloadhloweruomqty == 0) {
                tvOffloadBadUomL.setText("-");
            } else {
                tvOffloadBadUomL.setText(OffloadLowerUOMname);
            }
            tvOffloadBadUomHQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Offloadhigheruomqty));

            tvOffloadBadUomLQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Offloadhloweruomqty));

            tvOffloadBadTotal.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(OffloadQty)) + " " + RouteItemsSelUOMTableAdapter.getMinUom(ItemID));
//            tvOffloadBadTotal.setText("(" + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(OffloadQty)) + " " + RouteItemsSelUOMTableAdapter.getMinUom(ItemID) + ")");
        }
        else {
            tvVanBadUomHQty.setText(VanStkHuomQty);
            tvVanBadUomLQty.setText(VanStkLuomQty);
//            tvVanBadTotal.setText(VanStockQty);
            tvVanBadTotal.setText(VanStockQty.replace("(", "").replace(")", ""));

        int TotLoadinQty = Integer.parseInt(LoadinQty);
        ArrayList<SpinnerDataModelUOM> uomList = new ArrayList<>();
        uomList.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(ItemID));
        String[] returnArrayH = getQtyDistribution(uomList, String.valueOf(TotLoadinQty));
        int Loadinhigheruomqty = Integer.parseInt(returnArrayH[1]);
        String LoadinHigherUOMname = returnArrayH[3];

        String[] returnArrayL = getLQtyDistribution(uomList, returnArrayH[2]);
        int Loadinhloweruomqty = Integer.parseInt(returnArrayL[1]);
        String LoadinLowerUOMname = returnArrayL[3];


        if (Loadinhigheruomqty == 0) {
            tvLoadInUomH.setText("-");
        } else {
            tvLoadInUomH.setText(LoadinHigherUOMname);
        }
        if (Loadinhloweruomqty == 0) {
            tvLoadInUomL.setText("-");
        } else {
            tvLoadInUomL.setText(LoadinLowerUOMname);
        }
        tvLoadInUomHQty.setText(String.valueOf(Loadinhigheruomqty));
        tvLoadInUomLQty.setText(String.valueOf(Loadinhloweruomqty));
        tvLoadInTotal.setText(String.valueOf(LoadinQty) + " " + RouteItemsSelUOMTableAdapter.getMinUom(ItemID));
//        tvLoadInTotal.setText("(" + String.valueOf(LoadinQty) + " " + RouteItemsSelUOMTableAdapter.getMinUom(ItemID) + ")");

        int TotGrQty = Integer.parseInt(GrQty);
        int TotTrInQty = Integer.parseInt(Tr_In_Qty);
        int TotTrOutQty = Integer.parseInt(Tr_Out_Qty);
        int TotInvExcess = Integer.parseInt(InvExcess);
        int TotInvShort = Integer.parseInt(InvShort);
        if (TotInvShort < 0)
            TotInvShort = -1 * TotInvShort;

        ArrayList<SpinnerDataModelUOM> uomList1 = new ArrayList<>();
        uomList1.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(ItemID));
        String[] returnArrayH1 = getQtyDistribution(uomList1, String.valueOf(TotGrQty));
        int Grhigheruomqty = Integer.parseInt(returnArrayH1[1]);
        String GrHigherUOMname = returnArrayH1[3];

        String[] returnArrayL1 = getLQtyDistribution(uomList1, returnArrayH1[2]);
        int Grhloweruomqty = Integer.parseInt(returnArrayL1[1]);
        String GrLowerUOMname = returnArrayL1[3];

        ArrayList<SpinnerDataModelUOM> uomListTrIn = new ArrayList<>();
        uomListTrIn.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(ItemID));
        String[] TrInH = getQtyDistribution(uomListTrIn, String.valueOf(TotTrInQty));
        int TrInHUomQty = Integer.parseInt(TrInH[1]);
        String TrInHUOMName = TrInH[3];

        String[] TrInL = getLQtyDistribution(uomListTrIn, TrInH[2]);
        int TrInLUomqty = Integer.parseInt(TrInL[1]);
        String TrInLUOMName = TrInL[3];

        ArrayList<SpinnerDataModelUOM> uomListTrOut = new ArrayList<>();
        uomListTrOut.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(ItemID));
        String[] TrOutH = getQtyDistribution(uomListTrOut, String.valueOf(TotTrOutQty));
        int TrOutHUomQty = Integer.parseInt(TrOutH[1]);
        String TrOutHUOMName = TrOutH[3];

        String[] TrOutL = getLQtyDistribution(uomListTrOut, TrOutH[2]);
        int TrOutLUomqty = Integer.parseInt(TrOutL[1]);
        String TrOutLUOMName = TrOutL[3];


        ArrayList<SpinnerDataModelUOM> uomListInvEx = new ArrayList<>();
        uomListInvEx.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(ItemID));
        String[] InvExH = getQtyDistribution(uomListTrOut, String.valueOf(TotInvExcess));
        int InvExcessQtyH = Integer.parseInt(InvExH[1]);
        String InvExcessHUOMName = InvExH[3];

        String[] InvExL = getLQtyDistribution(uomListInvEx, InvExH[2]);
        int InvExcessQtyL = Integer.parseInt(InvExL[1]);
        String InvExcessLUOMName = InvExL[3];

        if (InvExcessQtyH == 0) {
            tvinv_ExcessHUom.setText("-");
        } else {
            tvinv_ExcessHUom.setText(InvExcessHUOMName);
        }
        if (InvExcessQtyL == 0) {
            tvinv_ExcessLUom.setText("-");
        } else {
            tvinv_ExcessLUom.setText(InvExcessLUOMName);
        }
        tvinv_ExcessHUomQty.setText(String.valueOf(InvExcessQtyH));
        tvinv_ExcessLUomQty.setText(String.valueOf(InvExcessQtyL));
        tvinv_ExcessTotal.setText(String.valueOf(TotInvExcess) + " " + RouteItemsSelUOMTableAdapter.getMinUom(ItemID));
//        tvinv_ExcessTotal.setText("(" + String.valueOf(TotInvExcess) + " " + RouteItemsSelUOMTableAdapter.getMinUom(ItemID) + ")");

        ArrayList<SpinnerDataModelUOM> uomListInvShL = new ArrayList<>();
        uomListInvShL.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(ItemID));
        String[] InvShH = getQtyDistribution(uomListTrOut, String.valueOf(TotInvShort));
        int InvShrtQtyL = Integer.parseInt(InvShH[1]);
        String InvShrtHUOMName = InvShH[3];

        String[] InvShL = getLQtyDistribution(uomListInvEx, InvShH[2]);
        int InvShortL = Integer.parseInt(InvShL[1]);
        String InvShortLUOMName = InvShL[3];

        if (InvShrtQtyL == 0) {
            tvinv_ShrtHUom.setText("-");
        } else {
            tvinv_ShrtHUom.setText(InvShrtHUOMName);
        }
        if (InvShortL == 0) {
            tvinv_ShrtLUom.setText("-");
        } else {
            tvinv_ShrtLUom.setText(InvShortLUOMName);
        }

        tvinv_ShrtHUomQty.setText(String.valueOf(InvShrtQtyL));
        tvinv_ShrtLUomQty.setText(String.valueOf(InvShortL));
        tvinv_ShrtTotal.setText(String.valueOf(TotInvShort) + " " + RouteItemsSelUOMTableAdapter.getMinUom(ItemID));
//        tvinv_ShrtTotal.setText("(" + String.valueOf(TotInvShort) + " " + RouteItemsSelUOMTableAdapter.getMinUom(ItemID) + ")");


        if (Grhigheruomqty == 0) {
            tvGrUomH.setText("-");
        } else {
            tvGrUomH.setText(GrHigherUOMname);
        }
        if (Grhloweruomqty == 0) {
            tvGrUomL.setText("-");
        } else {
            tvGrUomL.setText(GrLowerUOMname);
        }

        tvGrUomHQty.setText(String.valueOf(Grhigheruomqty));
        tvGrUomLQty.setText(String.valueOf(Grhloweruomqty));
        tvGrTotal.setText(String.valueOf(GrQty) + " " + RouteItemsSelUOMTableAdapter.getMinUom(ItemID));
//        tvGrTotal.setText("(" + String.valueOf(GrQty) + " " + RouteItemsSelUOMTableAdapter.getMinUom(ItemID) + ")");


        if (TrInHUomQty == 0) {
            tvTransInHUom.setText("-");
        } else {
            tvTransInHUom.setText(TrInHUOMName);
        }
        if (TrInLUomqty == 0) {
            tvTransInLUom.setText("-");
        } else {
            tvTransInLUom.setText(TrInLUOMName);
        }
        tvTransInHUomQty.setText(String.valueOf(TrInHUomQty));
        tvTransInLUomQty.setText(String.valueOf(TrInLUomqty));
        tvTransInTotal.setText(String.valueOf(Tr_In_Qty) + " " + RouteItemsSelUOMTableAdapter.getMinUom(ItemID));
//        tvTransInTotal.setText("(" + String.valueOf(Tr_In_Qty) + " " + RouteItemsSelUOMTableAdapter.getMinUom(ItemID) + ")");

        if (TrOutHUomQty == 0) {
            tvTransOutHUom.setText("-");
        } else {
            tvTransOutHUom.setText(TrOutHUOMName);
        }
        if (TrOutLUomqty == 0) {
            tvTransOutLUom.setText("-");
        } else {
            tvTransOutLUom.setText(TrOutLUOMName);
        }
        tvTransOutHUomQty.setText(String.valueOf(TrOutHUomQty));
        tvTransOutLUomQty.setText(String.valueOf(TrOutLUomqty));
        tvTransOutTotal.setText(String.valueOf(Tr_Out_Qty) + " " + RouteItemsSelUOMTableAdapter.getMinUom(ItemID));
//        tvTransOutTotal.setText("(" + String.valueOf(Tr_Out_Qty) + " " + RouteItemsSelUOMTableAdapter.getMinUom(ItemID) + ")");


        int TotSlQty = Integer.parseInt(SlQty);

        ArrayList<SpinnerDataModelUOM> uomList2 = new ArrayList<>();
        uomList2.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(ItemID));
        String[] returnArrayH2 = getQtyDistribution(uomList2, String.valueOf(TotSlQty));
        int Slhigheruomqty = Integer.parseInt(returnArrayH2[1]);
        String SlHigherUOMname = returnArrayH2[3];

        String[] returnArrayL2 = getLQtyDistribution(uomList2, returnArrayH2[2]);
        int Slhloweruomqty = Integer.parseInt(returnArrayL2[1]);
        String SlLowerUOMname = returnArrayL2[3];


        if (Slhigheruomqty == 0) {
            tvSaleUomH.setText("-");
        } else {
            tvSaleUomH.setText(SlHigherUOMname);
        }
        if (Slhloweruomqty == 0) {
            tvSaleUomL.setText("-");
        } else {
            tvSaleUomL.setText(SlLowerUOMname);
        }
        tvSaleUomHQty.setText(String.valueOf(Slhigheruomqty));
        tvSaleUomLQty.setText(String.valueOf(Slhloweruomqty));
        tvSaleTotal.setText(String.valueOf(SlQty) + " " + RouteItemsSelUOMTableAdapter.getMinUom(ItemID));
//        tvSaleTotal.setText("(" + String.valueOf(SlQty) + " " + RouteItemsSelUOMTableAdapter.getMinUom(ItemID) + ")");


        int TotOffloadQty = Integer.parseInt(OffloadQty);


        ArrayList<SpinnerDataModelUOM> uomList3 = new ArrayList<>();
        uomList3.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(ItemID));
        String[] returnArrayH3 = getQtyDistribution(uomList3, String.valueOf(TotOffloadQty));
        int Offloadhigheruomqty = Integer.parseInt(returnArrayH3[1]);
        String OffloadHigherUOMname = returnArrayH3[3];

        String[] returnArrayL3 = getLQtyDistribution(uomList3, returnArrayH3[2]);
        int Offloadhloweruomqty = Integer.parseInt(returnArrayL3[1]);
        String OffloadLowerUOMname = returnArrayL3[3];


        if (Offloadhigheruomqty == 0) {
            tvOffloadBadUomH.setText("-");
        } else {
            tvOffloadBadUomH.setText(OffloadHigherUOMname);
        }
        if (Offloadhloweruomqty == 0) {
            tvOffloadBadUomL.setText("-");
        } else {
            tvOffloadBadUomL.setText(OffloadLowerUOMname);
        }
        tvOffloadBadUomHQty.setText(String.valueOf(Offloadhigheruomqty));
        tvOffloadBadUomLQty.setText(String.valueOf(Offloadhloweruomqty));
        tvOffloadBadTotal.setText(String.valueOf(OffloadQty) + " " + RouteItemsSelUOMTableAdapter.getMinUom(ItemID));
//        tvOffloadBadTotal.setText("(" + String.valueOf(OffloadQty) + " " + RouteItemsSelUOMTableAdapter.getMinUom(ItemID) + ")");
    }
        } catch (Exception ex) {
            ex.printStackTrace();

        }
    }

    private void getIntentData() {
        ItemID=getArguments().getString("ItemID");
        GrQty = getArguments().getString("GrQty");
        SlQty = getArguments().getString("SlQty");
        ItemCode = getArguments().getString("ItemCode");
        ItemName = getArguments().getString("ItemName");
        VanStockQty = getArguments().getString("VanStockQty");
        VanStkHuom = getArguments().getString("VanStkHuom");
        VanStkLuom = getArguments().getString("VanStkLuom");
        VanStkHuomQty = getArguments().getString("VanStkHuomQty");
        VanStkLuomQty = getArguments().getString("VanStkLuomQty");
        LoadinQty = getArguments().getString("LoadinQty");
        Tr_In_Qty = getArguments().getString("Tr_In_Qty");
        Tr_Out_Qty = getArguments().getString("Tr_Out_Qty");
        InvExcess = getArguments().getString("InvExcess");
        InvShort = getArguments().getString("InvShort");
        SlQty = getArguments().getString("SlQty");
        GrQty = getArguments().getString("GrQty");
        OffloadQty = getArguments().getString("OffloadQty");
        weighingItem = getArguments().getString("weighingItem");

    }
    private void cast() {


        tvItemCodeVanBadStk = view.findViewById(R.id.tv_item_code_van_stk_bad_stk_fragment);
        tvItemNameVanBadStk = view.findViewById(R.id.tv_item_name_van_stk_bad_stk_fragment);
        tvLoadInUom = view.findViewById(R.id.tv_load_in_van_stk_bad_stk_fragment);
        tvLoadInUomH = view.findViewById(R.id.tv_higher_load_in_van_stk_bad_stk_fragment);
        tvLoadInUomL = view.findViewById(R.id.tv_lower_load_in_van_stk_bad_stk_fragment);
        tvLoadInUomHQty = view.findViewById(R.id.tv_higher_load_in_qty_van_stk_bad_stk_fragment);
        tvLoadInUomLQty = view.findViewById(R.id.tv_lower_load_in_qty_van_stk_bad_stk_fragment);
        tvLoadInTotal = view.findViewById(R.id.tv_load_in_total_qty_van_stk_bad_stk_fragment);
        tvGrQtyUom = view.findViewById(R.id.tv_gr_van_bad_stk_fragment);
        tvGrUomH = view.findViewById(R.id.tv_higher_gr_van_bad_stk_fragment);
        tvGrUomL = view.findViewById(R.id.tv_lower_gr_van_bad_stk_fragment);
        tvGrUomHQty = view.findViewById(R.id.tv_higher_gr_qty_van_bad_stk_fragment);
        tvGrUomLQty = view.findViewById(R.id.tv_lower_gr_qty_van_bad_stk_fragment);
        tvGrTotal = view.findViewById(R.id.tv_total_gr_qty_van_bad_stk_fragment);
        tvSaleUom = view.findViewById(R.id.tv_sales_van_stk_bad_fragment);
        tvSaleUomH = view.findViewById(R.id.tv_higher_sales_van_stk_bad_fragment);
        tvSaleUomL = view.findViewById(R.id.tv_lower_sales_van_stk_bad_fragment);
        tvSaleUomHQty = view.findViewById(R.id.tv_higher_sales_qty_van_stk_bad_fragment);
        tvSaleUomLQty = view.findViewById(R.id.tv_lower_sales_qty_van_stk_bad_fragment);
        tvSaleTotal = view.findViewById(R.id.tv_total_sales_qty_van_stk_bad_fragment);
        tvOffloadBadUom = view.findViewById(R.id.tv_offload_van_stk_bad_fragment);
        tvOffloadBadUomH = view.findViewById(R.id.tv_higher_offload_van_stk_bad_fragment);
        tvOffloadBadUomL = view.findViewById(R.id.tv_lower_offload_van_stk_bad_fragment);
        tvOffloadBadUomHQty = view.findViewById(R.id.tv_higher_offload_qty_van_stk_bad_fragment);
        tvOffloadBadUomLQty = view.findViewById(R.id.tv_lower_offload_qty_van_stk_bad_fragment);
        tvOffloadBadTotal = view.findViewById(R.id.tv_total_offload_qty_van_stk_bad_fragment);
        tvVanBadUom = view.findViewById(R.id.tv_van_stk_bad_fragment);
        tvVanBadUomH = view.findViewById(R.id.tv_higher_van_stk_bad_fragment);
        tvVanBadUomL = view.findViewById(R.id.tv_lower_van_stk_bad_fragment);
        tvVanBadUomHQty = view.findViewById(R.id.tv_higher_qty_van_stk_bad_fragment);
        tvVanBadUomLQty = view.findViewById(R.id.tv_lower_qty_van_stk_bad_fragment);
        tvVanBadTotal = view.findViewById(R.id.tv_total_qty_van_stk_bad_fragment);
        tvTransOutHUom = view.findViewById(R.id.tv_higher_trasfer_out_van_stk_bad_fragment);
        tvTransOutHUomQty = view.findViewById(R.id.tv_higher_Transfer_out_qty_van_stk_bad_fragment);
        tvTransOutLUom = view.findViewById(R.id.tv_lower_Trasfer_out_van_stk_bad_fragment);
        tvTransOutLUomQty = view.findViewById(R.id.tv_lower_Transfer_out_qty_van_stk_bad_fragment);
        tvTransOutTotal = view.findViewById(R.id.tv_total_Transfer_out_qty_van_stk_bad_fragment);
        tvTransInHUom = view.findViewById(R.id.tv_higher_transin_van_stk_bad_fragment);
        tvTransInHUomQty = view.findViewById(R.id.tv_higher_transin_qty_van_stk_bad_fragment);
        tvTransInLUom= view.findViewById(R.id.tv_lower_transin_van_stk_bad_fragment);
        tvTransInLUomQty= view.findViewById(R.id.tv_lower_transin_qty_van_stk_bad_fragment);
        tvTransInTotal= view.findViewById(R.id.tv_total_transin_qty_van_stk_bad_fragment);


        tvinv_ExcessHUom = view.findViewById(R.id.tv_higher_inv_Excess_bad_fragment);
        tvinv_ExcessHUomQty = view.findViewById(R.id.tv_higher_qty_inv_Excess_bad_fragment);
        tvinv_ExcessLUom= view.findViewById(R.id.tv_lower_inv_Excess_bad_fragment);
        tvinv_ExcessLUomQty= view.findViewById(R.id.tv_lower_qty_inv_Excess_fragment);
        tvinv_ExcessTotal= view.findViewById(R.id.tv_total_qty_inv_Excess_bad_fragment);

        tvinv_ShrtHUom = view.findViewById(R.id.tv_higher_inv_Shrt_bad_fragment);
        tvinv_ShrtHUomQty = view.findViewById(R.id.tv_higher_qty_inv_Shrt_bad_fragment);
        tvinv_ShrtLUom= view.findViewById(R.id.tv_lower_inv_Shrt_bad_fragment);
        tvinv_ShrtLUomQty= view.findViewById(R.id.tv_lower_qty_inv_Shrt_fragment);
        tvinv_ShrtTotal= view.findViewById(R.id.tv_total_qty_inv_Shrt_bad_fragment);

        btnConfirmBadVanStk = view.findViewById(R.id.btn_confirm_van_stk_bad_fragment);
/*

 */
    }
}