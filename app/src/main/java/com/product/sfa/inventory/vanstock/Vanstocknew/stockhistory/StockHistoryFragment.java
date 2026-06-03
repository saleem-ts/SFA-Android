package com.product.sfa.inventory.vanstock.Vanstocknew.stockhistory;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.vanstock.Vanstocknew.batch.BatchDetailsFragment;
import com.product.sfa.inventory.vanstock.goodstock.VanGoodStockArrayList;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;
import com.product.sfa.utils.multilanguage.FragmentChild;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.spinner.SpinnerDataModelUOM;
import com.product.sfa.utils.sqlite.adapter.BadStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.model.BadStockDataModel;
import com.product.sfa.utils.sqlite.model.ItemsHigherLowerUOMDataModel;
import com.product.sfa.utils.sqlite.model.StockDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;

import java.util.ArrayList;
import java.util.Locale;

public class StockHistoryFragment extends FragmentChild implements CustomAlertDialog.OnAlertButtonClickListeners {
    Context mContext;
    View view;
    private ArrayList<StockDataModel> StockList = new ArrayList<>();
    private RecyclerView rvItems;
    private ArrayList<BadStockDataModel> BadStockList = new ArrayList<>();
    private String itemId,weighingItem;

    private String Type,Spec,Totalpiece;


    public ProgressBar progressBar;
    Handler handler = new Handler();
    LanguageManager languageManager;

    private double totalLoadIn = 0;
    private double totalGoodReturn = 0;
    private double totalSales = 0;
    private double totalOffload = 0;
    private double totalTrIn = 0;
    private double totalTrOut = 0;
    private double totalExcess = 0;
    private double totalShort = 0;
    Button btnConfirmBadVanStk;
    private TextView tvLoadInValue,tvLoadOutValue,tvLoadTransfer,tvVantoVanTransOut,tvVanToVanTransIn;
    private TextView tvInvReconExcessValue,tvInvReconShortageValue,tvGoodReturnValue,tvSalesValue;


    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
    }




    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        view = inflater.inflate(R.layout.activity_item_stock_movement, container, false);
        //  new DismissKeyboard(getActivity(), view.findViewById(R.id.rel_emp_code_parent_layout));
        try{
            RouteItemsSelUOMTableAdapter.init(mContext);
            initViews(view);
            if (getArguments() != null) {
                itemId = getArguments().getString("itemid");
                Totalpiece = getArguments().getString("totalpieces");
                weighingItem = getArguments().getString("weighingItem");
                Type = getArguments().getString("type");
                Spec = getArguments().getString("Spec");
            }
                getcustomerdata();

            updateStockSummaryUI();


        } catch (Exception ex) {
            ex.printStackTrace();

        }
        return view;
    }








    public static StockHistoryFragment newInstance(String itemId,String totalPieces,  String weighingItem,String type, String Spec) {
        StockHistoryFragment fragment = new StockHistoryFragment();
        Bundle args = new Bundle();
        args.putString("itemid", itemId);
        args.putString("totalpieces", totalPieces);
        args.putString("weighingItem", weighingItem);
        args.putString("type", type);
        args.putString("Spec", Spec);
        fragment.setArguments(args);
        return fragment;
    }
    private void initViews(View view) {

        tvLoadInValue = view.findViewById(R.id.tvLoadInValue);
        tvVanToVanTransIn = view.findViewById(R.id.tvVanToVanTransInValue);
        tvInvReconExcessValue = view.findViewById(R.id.tvInvReconExcessValue);
        tvGoodReturnValue = view.findViewById(R.id.tvGoodReturnValue);
        tvInvReconShortageValue = view.findViewById(R.id.tvInvReconShortageValue);
        tvLoadTransfer = view.findViewById(R.id.tvLoadtransferValue);
        tvVantoVanTransOut = view.findViewById(R.id.tvVantovantransferoutValue);
        tvSalesValue = view.findViewById(R.id.tvSalesValue);

    }

    private void getBadcustomerdata() {

        try {

            // RESET TOTALS (important)
            totalLoadIn = 0;
            totalGoodReturn = 0;
            totalSales = 0;
            totalOffload = 0;
            totalTrIn = 0;
            totalTrOut = 0;
            totalExcess = 0;
            totalShort = 0;
            BadStockList.clear();
            BadStockList = BadStockTableAdapter.getAllItems();

            for (int i = 0; i < BadStockList.size(); i++) {

                // ✅ CHECK SELECTED ITEM
                if (BadStockList.get(i).getItem_id().equals(itemId)) {

                    // ✅ GET VALUES ONLY FOR SELECTED ITEM
                    totalLoadIn = parseSafe(BadStockList.get(i).getQuantity());
//                    totalGoodReturn = parseSafe(BadStockList.get(i).getGrqty());
//                    totalSales = parseSafe(BadStockList.get(i).getSlqty());
//                    totalOffload = parseSafe(BadStockList.get(i).getOffloadqty());
//                    totalTrIn = parseSafe(BadStockList.get(i).getTr_in_qty());
//                    totalTrOut = parseSafe(BadStockList.get(i).getTr_out_qty());
//                    totalExcess = parseSafe(BadStockList.get(i).getInvExcess());
//                    totalShort = parseSafe(BadStockList.get(i).getInvShort());

                    // ✅ SET VALUES TO TEXTVIEWS
                    setDashIfZero(tvLoadInValue, totalLoadIn);
                    setDashIfZero(tvGoodReturnValue, totalGoodReturn);
                    setDashIfZero(tvSalesValue, totalSales);
                    setDashIfZero(tvLoadTransfer, totalOffload);
                    setDashIfZero(tvVanToVanTransIn, totalTrIn);
                    setDashIfZero(tvVantoVanTransOut, totalTrOut);
                    setDashIfZero(tvInvReconExcessValue, totalExcess);
                    setDashIfZero(tvInvReconShortageValue, totalShort);

                    break; // ✅ STOP LOOP AFTER MATCH
                }
            }

            if (progressBar != null && progressBar.isShowing()) {
                progressBar.dismiss();
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
    private void getcustomerdata() {

        try {

            // RESET TOTALS (important)
            totalLoadIn = 0;
            totalGoodReturn = 0;
            totalSales = 0;
            totalOffload = 0;
            totalTrIn = 0;
            totalTrOut = 0;
            totalExcess = 0;
            totalShort = 0;

            StockList.clear();
            StockList = StockTableAdapter.getAllItems();

            for (int i = 0; i < StockList.size(); i++) {

                // ✅ CHECK SELECTED ITEM
                if (StockList.get(i).getItem_id().equals(itemId)) {

                    // ✅ GET VALUES ONLY FOR SELECTED ITEM
                    totalLoadIn = parseSafe(StockList.get(i).getLoadinqty());
                    totalGoodReturn = parseSafe(StockList.get(i).getGrqty());
                    totalSales = parseSafe(StockList.get(i).getSlqty());
                    totalOffload = parseSafe(StockList.get(i).getOffloadqty());
                    totalTrIn = parseSafe(StockList.get(i).getTr_in_qty());
                    totalTrOut = parseSafe(StockList.get(i).getTr_out_qty());
                    totalExcess = parseSafe(StockList.get(i).getInvExcess());
                    totalShort = parseSafe(StockList.get(i).getInvShort());

                    // ✅ SET VALUES TO TEXTVIEWS
                    setDashIfZero(tvLoadInValue, totalLoadIn);
                    setDashIfZero(tvGoodReturnValue, totalGoodReturn);
                    setDashIfZero(tvSalesValue, totalSales);
                    setDashIfZero(tvLoadTransfer, totalOffload);
                    setDashIfZero(tvVanToVanTransIn, totalTrIn);
                    setDashIfZero(tvVantoVanTransOut, totalTrOut);
                    setDashIfZero(tvInvReconExcessValue, totalExcess);
                    setDashIfZero(tvInvReconShortageValue, totalShort);

                    break; // ✅ STOP LOOP AFTER MATCH
                }
            }

            if (progressBar != null && progressBar.isShowing()) {
                progressBar.dismiss();
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void updateStockSummaryUI() {

        setDashIfZero(tvLoadInValue, totalLoadIn);
        setDashIfZero(tvGoodReturnValue, totalGoodReturn);
        setDashIfZero(tvSalesValue, totalSales);
        setDashIfZero(tvLoadTransfer, totalOffload);
        setDashIfZero(tvVanToVanTransIn, totalTrIn);
        setDashIfZero(tvVantoVanTransOut, totalTrOut);
        setDashIfZero(tvInvReconExcessValue, totalExcess);
        setDashIfZero(tvInvReconShortageValue, totalShort);

    }
    private double parseSafe(String value) {
        try {
            if (value == null || value.trim().isEmpty())
                return 0;
            return Double.parseDouble(value);
        } catch (Exception e) {
            return 0;
        }
    }
    private void setDashIfZero(TextView textView, double value) {

        if (value == 0) {
            textView.setText("-");
        } else {
            textView.setText(String.valueOf(value));
        }
    }
    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}
