package com.product.sfa.inventory.loadtransfer.loadtransferHeaderNew;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.inventory.Asset.AssetInventoryActivity;
import com.product.sfa.inventory.Asset.AssetLoadOut.AssetLoadoutActivity;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.sqlite.adapter.ARCollectionCustomerDetailsTableNew;
import com.product.sfa.utils.sqlite.adapter.LoadOutBadHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoadOutHeaderTableAdapter;
import com.product.sfa.utils.sqlite.adapter.LoaoutCouponHeaderTable;
import com.product.sfa.utils.sqlite.model.LoadOutBadHeaderDataModel;

import java.util.ArrayList;
 //Load transfer Actions page
public class LoadTransferHeaderActivityNew extends AppCompatActivity {
    private ArrayList<LoadOutBadHeaderDataModel> loadList = new ArrayList<>();
    ImageView ivBack;
    TextView tvActivityTitle,tv_good_stock_count,tv_bad_stock_count,tv_empty_bottle_count;
    View albView;
    LinearLayout ll_good_stock,ll_bad_stock,ll_empty_bottles;
    RelativeLayout rl_back,rl_menu_layout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        try{
        super.onCreate(savedInstanceState);
        LoadOutBadHeaderTableAdapter.init(this);
        LoadOutHeaderTableAdapter.init(this);
        LoaoutCouponHeaderTable.init(this);
        setContentView(R.layout.activity_load_transfer_header_new);
        cast();
        initValuestoView();
        Listener();
         getTransCount();



            if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void getTransCount() {
        int totalLTgood = LoadOutHeaderTableAdapter.getGoodTransferCount();
        tv_good_stock_count.setText(String.valueOf(totalLTgood));

         int totalLTbad = LoadOutBadHeaderTableAdapter.getBadTransferCount();
        tv_bad_stock_count.setText(String.valueOf(totalLTbad));
        int totalemptycount = LoaoutCouponHeaderTable.getGoodTransferCount();
        tv_empty_bottle_count.setText(String.valueOf(totalemptycount));
    }

    private void Listener() {
        rl_back.setOnClickListener(view -> {
            finish();
        });
        ll_good_stock.setOnClickListener(v -> {
            Log.d("CLICK_TEST", "GOOD STOCK CLICKED");

//            cvLoadOut.startAnimation(fadeInAnimation);
            Intent intent = new Intent(LoadTransferHeaderActivityNew.this, LoadTransferDetailNewActivity.class);
            intent.putExtra("ispage", "Good");
            startActivity(intent);

        });
        ll_bad_stock.setOnClickListener(v -> {
//            cvLoadOut.startAnimation(fadeInAnimation);
            Intent intent = new Intent(LoadTransferHeaderActivityNew.this, LoadTransferDetailNewActivity.class);
                intent.putExtra("ispage", "Bad");
            startActivity(intent);

        });
        ll_empty_bottles.setOnClickListener(v -> {
//            cvLoadOut.startAnimation(fadeInAnimation);
            Intent intent = new Intent(LoadTransferHeaderActivityNew.this, LoadTransferDetailNewActivity.class);
                intent.putExtra("ispage", "bottle");
            startActivity(intent);

        });
    }

    private void initValuestoView()
    {
    tvActivityTitle.setText(getResources().getString(R.string.load_transfer));

    rl_menu_layout.setVisibility(albView.GONE);
    }

    @Override
    public void onBackPressed() {
        finish();
    }


    @Override
    protected void onResume() {
//        getCustomerData();
        super.onResume();
        getTransCount();

    }

    private void cast() {
        try{
        albView = findViewById(R.id.abl_customer_selection);
        rl_back = albView.findViewById(R.id.rl_back);
        tvActivityTitle = albView.findViewById(R.id.tv_activity_title);
        rl_menu_layout = albView.findViewById(R.id.rl_menu_layout);
        ll_good_stock = findViewById(R.id.ll_good_stock);
        ll_bad_stock = findViewById(R.id.ll_bad_stock);
        ll_empty_bottles = findViewById(R.id.ll_empty_bottles);
        tv_bad_stock_count = findViewById(R.id.tv_bad_stock_count);
        tv_good_stock_count = findViewById(R.id.tv_good_stock_count);
        tv_empty_bottle_count = findViewById(R.id.tv_empty_bottle_count);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

//    private void getCustomerData() {
//        loadList.clear();
//        ArrayList<LoadOutBadHeaderDataModel> list = new ArrayList<>();
//        list.addAll(LoadOutBadHeaderTableAdapter.getAllLoadTransferBadHeaderData());
//        for (int i = 0; i < list.size(); i++) {
//            LoadOutBadHeaderDataModel model = new LoadOutBadHeaderDataModel();
//            model.setId(list.get(i).getId());
//            model.setHeaderId(list.get(i).getHeaderId());
//            model.setDate(list.get(i).getDate());
//            model.setTime(list.get(i).getTime());
//            loadList.add(model);
//        }
//        loadTransferBadHeaderAdapter.notifyDataSetChanged();
//    }




}
