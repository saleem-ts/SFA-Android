package com.product.sfa.inventory.vanstock.badstock;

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

public class VanBadStockDetailFragment extends DialogFragment {
    Context mContext;
    View view;
    String ItemCode,ItemName,ItemID;
    String VanStockQty,VanStkHuom, VanStkLuom, VanStkHuomQty, VanStkLuomQty;
    String OffloadQty,OffloadHuom, OffloadLuom, OffloadHuomQty, OffloadLuomQty,weighingItem;

    TextView tvItemName, tvItemCode, tvBrUom, tvBrUomH, tvBrUomL, tvBrUomHQty, tvBrUomLQty,tvBrTotal,
            tvOffloadUom,tvOffloadUomH,  tvOffloadUomL, tvOffloadUomHQty, tvOffloadUomLQty, tvOffloadTotal,
            tvVanStkUom, tvVanStkUomH, tvVanStkUomL, tvVanStkUomHQty, tvVanStkUomLQty, tvVanStkTotal;

    Button btnConfirmVanStk;


    private static final String ARG_PARAM1 = "param1";
    private static final String ARG_PARAM2 = "param2";


    private String mParam1;
    private String mParam2;

    public VanBadStockDetailFragment() {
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

    public static VanBadStockDetailFragment newInstance(String param1, String param2) {
        VanBadStockDetailFragment fragment = new VanBadStockDetailFragment();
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
        view=inflater.inflate(R.layout.fragment_van_good_stock_detail, container, false);

        try{
        RouteItemsSelUOMTableAdapter.init(mContext);
        getIntentData();
        Cast();
        initValuesToValues();
        // Inflate the layout for this fragment

        ArrayList<ItemsHigherLowerUOMDataModel> Offloadhigheruomlist = new ArrayList<>();
        ArrayList<ItemsHigherLowerUOMDataModel> Offloadloweruomlist = new ArrayList<>();
        int Offloadhigheruom=1;
        int Offloadloweruom=1;


        btnConfirmVanStk.setOnClickListener(v -> {
            dismiss();
        });
        } catch (Exception ex) {
            ex.printStackTrace();

        }
        return view;
    }
    private void initValuesToValues() {
        tvItemCode.setText(ItemCode);
        tvItemName.setText(ItemName);

        if (Double.parseDouble(VanStkHuomQty)==0){
            tvBrUomH.setText("-");
        }
        else {
            tvBrUomH.setText(VanStkHuom);
        }
        tvBrUomHQty.setText(VanStkHuomQty);
        if (Double.parseDouble(VanStkLuomQty)==0){
            tvBrUomL.setText("-");
        }
        else {
            tvBrUomL.setText(VanStkLuom);
        }
        tvBrUomLQty.setText(VanStkLuomQty);
//        tvBrTotal.setText(VanStockQty);
        tvBrTotal.setText(VanStockQty.replace("(", "").replace(")", ""));


        if (Double.parseDouble(VanStkHuomQty)==0){
            tvVanStkUomH.setText("-");
        }
        else {
            tvVanStkUomH.setText(VanStkHuom);
        }
        if (Double.parseDouble(VanStkLuomQty)==0){
            tvVanStkUomL.setText("-");
        }
        else {
            tvVanStkUomL.setText(VanStkLuom);
        }

        if (weighingItem.equals("Y")) {


//            tvVanStkUomHQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(VanStkHuomQty)));
//
//
//            tvVanStkUomLQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(VanStkLuomQty)));
//            tvVanStkTotal.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", VanStockQty));
            tvVanStkUomHQty.setText(VanStkHuomQty);
            tvVanStkUomLQty.setText(VanStkLuomQty);
            tvVanStkTotal.setText(VanStockQty.replace("(", "").replace(")", ""));
//            tvVanStkTotal.setText(VanStockQty);
            double TotOffloadQty = Double.parseDouble(OffloadQty);

            ArrayList<SpinnerDataModelUOM> uomList4 = new ArrayList<>();
            uomList4.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(ItemID));
            String[] returnArrayH4 = getQtyDistributionDb(uomList4, String.valueOf(TotOffloadQty));
            double Offloadhigheruomqty = Double.parseDouble(returnArrayH4[1]);
            String OffloadHigherUOMname = returnArrayH4[3];

            String[] returnArrayL4 = getLQtyDistributionDb(uomList4, returnArrayH4[2]);
            double Offloadhloweruomqty = Double.parseDouble(returnArrayL4[1]);
            String OffloadLowerUOMname = returnArrayL4[3];


            if (Offloadhigheruomqty == 0) {
                tvOffloadUomH.setText("-");
            } else {
                tvOffloadUomH.setText(OffloadHigherUOMname);
            }
            if (Offloadhloweruomqty == 0) {
                tvOffloadUomL.setText("-");
            } else {
                tvOffloadUomL.setText(OffloadLowerUOMname);
            }

//            tvOffloadUomHQty.setText(String.valueOf(Offloadhigheruomqty));
            tvOffloadUomHQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Offloadhigheruomqty));
            tvOffloadUomLQty.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Offloadhloweruomqty));
//            tvOffloadUomLQty.setText(String.valueOf(Offloadhloweruomqty));
//            tvOffloadTotal.setText("(" + String.valueOf(OffloadQty) + " " + RouteItemsSelUOMTableAdapter.getMinUom(ItemID) + ")");
            tvOffloadTotal.setText(String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(OffloadQty)) + " " + RouteItemsSelUOMTableAdapter.getMinUom(ItemID));
//            tvOffloadTotal.setText("(" + String.format(Locale.US, "%." + StartEndDayProcessSharedPref.getDecimalcount() + "f", Double.parseDouble(OffloadQty)) + " " + RouteItemsSelUOMTableAdapter.getMinUom(ItemID) + ")");


        }else {


            tvVanStkUomHQty.setText(VanStkHuomQty);
            tvVanStkUomLQty.setText(VanStkLuomQty);
            tvVanStkTotal.setText(VanStockQty.replace("(", "").replace(")", ""));
//            tvVanStkTotal.setText(VanStockQty);


            int TotOffloadQty = Integer.parseInt(OffloadQty);

//        Offloadhigheruomlist = RouteItemsSelUOMTableAdapter.getHigherUom(ItemID ,TotOffloadQty);
//        String OffloadHigherUOMname = Offloadhigheruomlist.get(0).getUomName();
//        Offloadhigheruom = Integer.parseInt(Offloadhigheruomlist.get(0).getUpc());
//        int Offloadhigheruomqty = Integer.parseInt(Offloadhigheruomlist.get(0).getReminder());
//        Offloadloweruomlist = RouteItemsSelUOMTableAdapter.getLowerUom(ItemID, TotOffloadQty-Integer.parseInt(Offloadhigheruomlist.get(0).getUsedtotqty()));
//        String OffloadLowerUOMname = Offloadloweruomlist.get(0).getUomName();
//        Offloadloweruom = Integer.parseInt(Offloadloweruomlist.get(0).getUpc());
//        int Offloadhloweruomqty = Integer.parseInt(Offloadloweruomlist.get(0).getUsedtotqty());

            ArrayList<SpinnerDataModelUOM> uomList4 = new ArrayList<>();
            uomList4.addAll(RouteItemsSelUOMTableAdapter.getUomForSinglePrd(ItemID));
            String[] returnArrayH4 = getQtyDistribution(uomList4, String.valueOf(TotOffloadQty));
            int Offloadhigheruomqty = Integer.parseInt(returnArrayH4[1]);
            String OffloadHigherUOMname = returnArrayH4[3];

            String[] returnArrayL4 = getLQtyDistribution(uomList4, returnArrayH4[2]);
            int Offloadhloweruomqty = Integer.parseInt(returnArrayL4[1]);
            String OffloadLowerUOMname = returnArrayL4[3];


            if (Offloadhigheruomqty == 0) {
                tvOffloadUomH.setText("-");
            } else {
                tvOffloadUomH.setText(OffloadHigherUOMname);
            }
            if (Offloadhloweruomqty == 0) {
                tvOffloadUomL.setText("-");
            } else {
                tvOffloadUomL.setText(OffloadLowerUOMname);
            }

            tvOffloadUomHQty.setText(String.valueOf(Offloadhigheruomqty));
            tvOffloadUomLQty.setText(String.valueOf(Offloadhloweruomqty));
            tvOffloadTotal.setText(String.valueOf(OffloadQty) + " " + RouteItemsSelUOMTableAdapter.getMinUom(ItemID));
//            tvOffloadTotal.setText("(" + String.valueOf(OffloadQty) + " " + RouteItemsSelUOMTableAdapter.getMinUom(ItemID) + ")");
        }

    }

    private void getIntentData() {
        ItemID=getArguments().getString("ItemID");
        ItemCode = getArguments().getString("ItemCode");
        ItemName = getArguments().getString("ItemName");
        VanStockQty = getArguments().getString("VanStockQty");
        VanStkHuom = getArguments().getString("VanStkHuom");
        VanStkLuom = getArguments().getString("VanStkLuom");
        VanStkHuomQty = getArguments().getString("VanStkHuomQty");
        VanStkLuomQty = getArguments().getString("VanStkLuomQty");
        OffloadQty = getArguments().getString("OffloadQty");
        weighingItem = getArguments().getString("weighingItem");

    }

    private void Cast() {

        tvItemCode = view.findViewById(R.id.tv_item_code_van_gd_stk_fragment);
        tvItemName = view.findViewById(R.id.tv_item_name_van_gd_stk_fragment);
        tvBrUom = view.findViewById(R.id.tv_higher_br_van_stk_gd_fragment);
        tvBrUomH = view.findViewById(R.id.tv_higher_br_qty_van_stk_gd_fragment);
        tvBrUomHQty = view.findViewById(R.id.tv_higher_br_qtys_van_stk_gd_fragment);
        tvBrUomL = view.findViewById(R.id.tv_lower_br_van_stk_gd_fragment);
        tvBrUomLQty = view.findViewById(R.id.tv_lower_br_qty_van_stk_gd_fragment);
        tvBrTotal = view.findViewById(R.id.tv_total_qty_van_stk_gd_fragment);
        tvOffloadUom = view.findViewById(R.id.tv_offload_van_stk_gd_fragment);
        tvOffloadUomH = view.findViewById(R.id.tv_higher_offload_van_stk_gd_fragment);
        tvOffloadUomL = view.findViewById(R.id.tv_lower_offload_van_stk_gd_fragment);
        tvOffloadUomHQty = view.findViewById(R.id.tv_higher_offload_qty_van_stk_gd_fragment);
        tvOffloadUomLQty = view.findViewById(R.id.tv_lower_offload_qty_van_stk_gd_fragment);
        tvOffloadTotal = view.findViewById(R.id.tv_offload_total_qty_van_stk_gd_fragment);
        tvVanStkUom = view.findViewById(R.id.tv_van_stk_gd_fragment);
        tvVanStkUomH = view.findViewById(R.id.tv_higher_van_stk_gd_stk_fragment);
        tvVanStkUomL = view.findViewById(R.id.tv_lower_van_stk_gd_stk_fragment);
        tvVanStkUomHQty = view.findViewById(R.id.tv_higher_qty_van_stk_gd_stk_fragment);
        tvVanStkUomLQty = view.findViewById(R.id.tv_lower_van_qty_stk_gd_stk_fragment);
        tvVanStkTotal = view.findViewById(R.id.tv_total_qty_van_stk_gd_stk_fragment);
        btnConfirmVanStk = view.findViewById(R.id.btn_confirm_van_stk_gd_fragment);

    }
}