package com.product.sfa;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.product.sfa.utils.sqlite.adapter.master.PrinterTableAdapter;
import com.product.sfa.utils.sqlite.model.PrinterDataModel;

import java.util.ArrayList;

public class PrinterActivity extends AppCompatActivity {

    RelativeLayout rl_Back;
    RecyclerView rvMaterialReq;
    TextView tvActivityTittle;
    View inventView;
    private ArrayList<PrinterDataModel> printer_List = new ArrayList<>();
    private PrinterAdapter printer_Adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        PrinterTableAdapter.init(this);
        setContentView(R.layout.activity_printer);
        cast();
        initValuesToViews();
        lisners();
        initItemsRecyclerView();
        getPrinterData();
    }

    private void cast() {
        inventView = findViewById(R.id.appbar);
        rl_Back = inventView.findViewById(R.id.rl_back);
        tvActivityTittle = inventView.findViewById(R.id.tv_activity_title);
    }

    private void initValuesToViews() {
        tvActivityTittle.setText(R.string.Printer_Details);
    }

    private void lisners() {
        rl_Back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private void getPrinterData() {

        printer_List.clear();
        ArrayList<PrinterDataModel> list = PrinterTableAdapter.GetAllPrinter();
        for (int i = 0; i < list.size(); i++) {
            PrinterDataModel model = new PrinterDataModel();
            model.setPrinterType(list.get(i).getPrinterType());
            model.setPrinterModel(list.get(i).getPrinterModel());
            model.setMacID(list.get(i).getMacID());
            printer_List.add(model);
        }
        printer_Adapter.notifyDataSetChanged();

    }

    private void initItemsRecyclerView() {
        rvMaterialReq = findViewById(R.id.rv_printer_details);
        setCustomerLayoutManager();
        printer_Adapter= new PrinterAdapter( this, printer_List );
        rvMaterialReq.setAdapter( printer_Adapter);
    }
    private void setCustomerLayoutManager() {
        rvMaterialReq.setLayoutManager(
                new LinearLayoutManager(
                        this,
                        LinearLayoutManager.VERTICAL,
                        false
                )
        );
    }

}