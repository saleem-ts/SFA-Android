package com.product.sfa.utils.fontsettings;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.Variables;
import com.product.sfa.utils.multilanguage.LanguageManager;

public class FontActivity extends AppCompatActivity implements FontFragmentListener {

    ImageView ivExpandMedium, ivExpandLarge, ivBack;
    TextView tvItemCode, tvFontItemcode, tvItemDescription, tvFontDescription,
            tvTitle,tvPriceQty, tvItemFooter;
    View inventView;
    RelativeLayout rl1, rlBack, rlMedium, rlLarge,rlPriceQty, rl_ItemFooter;
    LanguageManager languageManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_font);
        Cast();
        listners();

        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        initValuesToViews();
    }

    private void listners() {
        rlBack.setOnClickListener(view -> {
            finish();
        });
        rlMedium.setOnClickListener(view -> {
            FontFragment menuDialog = new FontFragment();
            Bundle bundle = new Bundle();
            bundle.putString("fontVariant","itemCode");
            menuDialog.setArguments(bundle);
            menuDialog.show(getSupportFragmentManager(), "FontFragment");

        });
        rlLarge.setOnClickListener(view -> {
            FontFragment menuDialog = new FontFragment();
            Bundle bundle = new Bundle();
            bundle.putString("fontVariant","itemName");
            menuDialog.setArguments(bundle);
            menuDialog.show(getSupportFragmentManager(), "FontFragment");

        });
        rlPriceQty.setOnClickListener(view -> {
            FontFragment menuDialog = new FontFragment();
            Bundle bundle = new Bundle();
            bundle.putString("fontVariant","priceQty");
            menuDialog.setArguments(bundle);
            menuDialog.show(getSupportFragmentManager(), "FontFragment");

        });
        rl_ItemFooter.setOnClickListener(view -> {
            FontFragment menuDialog = new FontFragment();
            Bundle bundle = new Bundle();
            bundle.putString("fontVariant","itemFooter");
            menuDialog.setArguments(bundle);
            menuDialog.show(getSupportFragmentManager(), "FontFragment");

        });
    }

    private void initValuesToViews() {
        tvTitle.setText(getResources().getString(R.string.Font_Size));
        if(languageManager.getLang().equals("en")) {
            tvFontItemcode.setText(Variables.getFont()[FontSharedPref.getItemCodeFont()]);
            tvFontDescription.setText(Variables.getFont()[FontSharedPref.getItemNameFont()]);
            tvPriceQty.setText(Variables.getFont()[FontSharedPref.getPriceQtyFont()]);
            tvItemFooter.setText(Variables.getFont()[FontSharedPref.getItemFooterFont()]);
        }else {
            tvFontItemcode.setText(Variables.getFontArabic()[FontSharedPref.getItemCodeFont()]);
            tvFontDescription.setText(Variables.getFontArabic()[FontSharedPref.getItemNameFont()]);
            tvPriceQty.setText(Variables.getFontArabic()[FontSharedPref.getPriceQtyFont()]);
            tvItemFooter.setText(Variables.getFontArabic()[FontSharedPref.getItemFooterFont()]);
        }
    }

    private void Cast() {
        inventView = findViewById(R.id.appbar);
        rl1 = inventView.findViewById(R.id.rl_title);
        tvTitle = inventView.findViewById(R.id.tv_activity_title);
        rlBack = inventView.findViewById(R.id.rl_back);
        ivBack = inventView.findViewById(R.id.iv_back);
        ivExpandMedium = findViewById(R.id.iv_arrow_font_activity);
        ivExpandLarge = findViewById(R.id.iv_arrow_large);
        tvItemCode = findViewById(R.id.tv_item_code_font_activity);
        tvFontItemcode =findViewById(R.id.tv_font_type_font_activity);
        tvItemDescription =findViewById(R.id.tv_item_description_font_activity);
        tvFontDescription =findViewById(R.id.tv_item_description_font_type_font_activity);
        tvPriceQty =findViewById(R.id.tv_qty_amnt_description_font_type_font_activity);
        tvItemFooter =findViewById(R.id.tv_Item_Footer_font_type_font_activity);
        rlMedium =findViewById(R.id.rl_font_types_medium);
        rlLarge =findViewById(R.id.rl_font_type_large_parent);
        rlPriceQty =findViewById(R.id.rl_font_qty_large_parent);
        rl_ItemFooter =findViewById(R.id.rl_Item_Footer_large_parent);
        languageManager = new LanguageManager(this);
    }

    @Override
    public void onClick() {
        initValuesToViews();
    }


}
interface FontFragmentListener{

    void onClick();

}