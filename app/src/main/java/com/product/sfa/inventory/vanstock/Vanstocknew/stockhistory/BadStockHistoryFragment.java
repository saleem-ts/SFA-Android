package com.product.sfa.inventory.vanstock.Vanstocknew.stockhistory;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.FragmentChild;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.BadStockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsSelUOMTableAdapter;
import com.product.sfa.utils.sqlite.model.BadStockDataModel;
import com.product.sfa.utils.sqlite.model.StockDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;
import org.checkerframework.checker.nullness.qual.Nullable;

import java.util.ArrayList;

public class BadStockHistoryFragment  extends FragmentChild implements CustomAlertDialog.OnAlertButtonClickListeners {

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

    private double totalBadReturn = 0;
    private double totalOffload = 0;

    private TextView tvBrValue,tvLtOffLoad;


    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
    }




    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        view = inflater.inflate(R.layout.activity_bad_stock_movement, container, false);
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

                getBadcustomerdata();
            updateStockSummaryUI();


        } catch (Exception ex) {
            ex.printStackTrace();

        }
        return view;
    }








    public static BadStockHistoryFragment newInstance(String itemId,String totalPieces,  String weighingItem,String type, String Spec) {
        BadStockHistoryFragment fragment = new BadStockHistoryFragment();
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

        tvBrValue = view.findViewById(R.id.tvBrValue);
        tvLtOffLoad = view.findViewById(R.id.tvltoffloadvalue);

    }

    private void getBadcustomerdata() {

        try {


            totalOffload = 0;

            BadStockList.clear();
            BadStockList = BadStockTableAdapter.getAllItems();

            for (int i = 0; i < BadStockList.size(); i++) {

                // ✅ CHECK SELECTED ITEM
                if (BadStockList.get(i).getItem_id().equals(itemId)) {

                    // ✅ GET VALUES ONLY FOR SELECTED ITEM
                    totalBadReturn = parseSafe(BadStockList.get(i).getQuantity());
                    totalOffload = parseSafe(BadStockList.get(i).getOffloadqty());


                    // ✅ SET VALUES TO TEXTVIEWS
                    setDashIfZero(tvBrValue, totalBadReturn);
                    setDashIfZero(tvLtOffLoad, totalOffload);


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


        setDashIfZero(tvBrValue, totalBadReturn);
        setDashIfZero(tvLtOffLoad, totalOffload);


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
