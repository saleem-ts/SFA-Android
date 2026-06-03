package com.product.sfa.inventory.vanstock.Vanstocknew.batch;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.R;
import com.product.sfa.inventory.loadin.batch.BatchArrayList;
import com.product.sfa.inventory.vanstock.Vanstocknew.goodstock.NewVanGoodStockAdapter;
import com.product.sfa.inventory.vanstock.batch.VanStockBatchAdapter;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.FragmentChild;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.BadStockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.StockBatchTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.ItemsUOMTableAdapter;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.util.ArrayList;

public class BatchDetailsFragment extends FragmentChild implements CustomAlertDialog.OnAlertButtonClickListeners {
    private RecyclerView recyclerView;
    private String itemId,weighingItem;

    private String Type,Spec,Totalpiece;
    View view;
    public ProgressBar progressBar;
    Handler handler = new Handler();
    LanguageManager languageManager;
    private NewBatchDetailsFragmentlistAdapter vanBatchStockAdapter;
    private NewSerialDetailsFragmentlistAdapter vanSerialStockAdapter;
    private ArrayList<BatchArrayList> batch_list = new ArrayList<>();
    Context mContext;

    @Override
    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;
        languageManager = new LanguageManager(context);
    }



    public static BatchDetailsFragment newInstance(String itemId,String totalPieces,  String weighingItem,String type, String Spec) {
        BatchDetailsFragment fragment = new BatchDetailsFragment();
        Bundle args = new Bundle();
        args.putString("itemid", itemId);
        args.putString("totalpieces", totalPieces);
        args.putString("weighingItem", weighingItem);
        args.putString("type", type);
        args.putString("Spec", Spec);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_batch_details, container, false);

        recyclerView = view.findViewById(R.id.recycler_batch_details);


        if (getArguments() != null) {
            itemId = getArguments().getString("itemid");
            Totalpiece = getArguments().getString("totalpieces");
            weighingItem = getArguments().getString("weighingItem");
            Type = getArguments().getString("type");
            Spec = getArguments().getString("Spec");
        }
        initItemsRecylerView ();
        if(Type.equals("GoodStock")) {
            getItemData();
        } else if (Type.equals("BadStock")) {
            getBadItemData();
        }

        return view;

    }

    private void getBadItemData() {
        try {

            ArrayList<BatchArrayList> model = BadStockBatchTableAdapter.getAllBatchDataLoad(itemId);
            for (int i = 0; i < model.size(); i++) {
                BatchArrayList data = new BatchArrayList();
                data.setBatchNumber(model.get(i).getBatchNumber());
                data.setBatch_Date(model.get(i).getBatch_Date());
                data.setBatch_Uom(model.get(i).getBatch_Uom());
                data.setItemId(model.get(i).getItemId());
                data.setBatchQty(model.get(i).getBatchQty());
                data.setBatchuomname(ItemsUOMTableAdapter.getSingleUomName(data.getBatch_Uom()));

                batch_list.add(data); //saving data into arraylist

            }
//            loadInBatchAdapter.notifyDataSetChanged(); //notify to the adapater
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

        }

    }
    private void getItemData() {
        try {

            ArrayList<BatchArrayList> model = StockBatchTableAdapter.getAllBatchDataLoad(itemId);
            for (int i = 0; i < model.size(); i++) {
                BatchArrayList data = new BatchArrayList();
                data.setBatchNumber(model.get(i).getBatchNumber());
                data.setBatch_Date(model.get(i).getBatch_Date());
                data.setBatch_Uom(model.get(i).getBatch_Uom());
                data.setItemId(model.get(i).getItemId());
                data.setBatchuomname(ItemsUOMTableAdapter.getSingleUomName(data.getBatch_Uom()));
                data.setBatchQty(model.get(i).getBatchQty());

                batch_list.add(data); //saving data into arraylist

            }
//            loadInBatchAdapter.notifyDataSetChanged(); //notify to the adapater
//        }
//        catch (Exception e){
//            showAlertDialog("Alert", String.valueOf(e), "OK", "", "","");
//        }

        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

        }
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag, String supp) {
        new CustomAlertDialog.Builder()
                .with(mContext)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setSupplementValues(supp)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }
    private void initItemsRecylerView() {
        try {
            setCustomerLayoutManager();
            if(Spec.equals("Y")) {
                vanBatchStockAdapter = new NewBatchDetailsFragmentlistAdapter(mContext, batch_list, weighingItem);
                recyclerView.setAdapter(vanBatchStockAdapter);
            }else if(Spec.equals("S")){
                vanSerialStockAdapter = new NewSerialDetailsFragmentlistAdapter(mContext, batch_list, weighingItem);
                recyclerView.setAdapter(vanSerialStockAdapter);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getResources().getString(R.string.alert), fullMessage, getResources().getString(R.string.ok), "", "","");

        }

    }

    private void setCustomerLayoutManager() {
        recyclerView.setLayoutManager(
                new LinearLayoutManager(
                        getContext(),
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }


    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {

    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }
}
