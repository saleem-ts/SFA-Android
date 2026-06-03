package com.product.sfa.merchandisingothers.brochure;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.core.content.FileProvider;
import androidx.recyclerview.widget.RecyclerView;

import com.product.sfa.KPIs.RequiresApi;
import com.product.sfa.R;

import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.CustomerTableAdapter;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.BrochureDataModel;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.io.File;
import java.util.ArrayList;

public class BrochureAdapter extends RecyclerView.Adapter<BrochureAdapter.ViewHolderCustomer> {

    private static final String TAG = "RecyclerViewAdapter";
    private static int VIEW_TYPE;

    public static int getViewType() {
        return VIEW_TYPE;
    }

    public static void setViewType(int viewType) {
        VIEW_TYPE = viewType;
    }

    private Context cContext;
    private ArrayList<BrochureDataModel> Brochure_list;
    String customer_id;
    LanguageManager languageManager;
    public BrochureAdapter(Context cContext, ArrayList<BrochureDataModel> Brochure_list, String customer_id) {
        this.cContext = cContext;
        this.Brochure_list = Brochure_list;
        this.customer_id = customer_id;
        languageManager = new LanguageManager(cContext);

    }


    @Override
    public BrochureAdapter.ViewHolderCustomer onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view;
        CustomerTableAdapter.init(cContext);
        view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_brochure, parent, false);
        return new ViewHolderCustomer(view);

    }

    @Override
    public long getItemId(int position) {
        return super.getItemId(position);
    }

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void onBindViewHolder(BrochureAdapter.@NonNull ViewHolderCustomer holder, int position) {

        final BrochureDataModel model = Brochure_list.get(position);
        if (languageManager.getLang().equals("en")) {
            holder.tvBrochure.setText(model.getBro_name());
        }
        else if(languageManager.getLang().equals("ar")) {
            holder.tvBrochure.setText(model.getBro_name_arabic());
        }

        holder.relParent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (URLUtil.isValidUrl(model.getBro_path())) {
                    try{
                        Intent intent = new Intent(Intent.ACTION_VIEW,Uri.parse(model.getBro_path()));
                        intent.setPackage("com.google.android.apps.docs");
                        cContext.startActivity(intent);
                    }catch (Exception e){
                        Toast.makeText(cContext, cContext.getResources().getString(R.string.Invalid_file_format), Toast.LENGTH_SHORT).show();
                    }

                } else {
                    Toast.makeText(cContext, cContext.getResources().getString(R.string.Invalid_file_format), Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

    @Override
    public int getItemViewType(int position) {
        return getViewType();
    }

    @Override
    public int getItemCount() {
        return Brochure_list.size();
    }

    public static class ViewHolderCustomer extends RecyclerView.ViewHolder {

        RelativeLayout relParent;
        TextView tvBrochure;

        public ViewHolderCustomer(@NonNull View itemView) {
            super(itemView);
            tvBrochure = itemView.findViewById(R.id.tv_Brochure_title);
            relParent = itemView.findViewById(R.id.rl_Brochure_adapter);

        }
    }

    public void updateList(ArrayList<BrochureDataModel> list) {
        Brochure_list = list;
        notifyDataSetChanged();

    }

    public void viewPDF() {
        File pdfFile = new File(Environment.getExternalStorageDirectory().toString() + "/Merchandiser" + "/PDF/" + CustomerTableAdapter.getCustomerNameFromID(customer_id) + ".pdf");  // -> filename = maven.pdf
        Uri path = Uri.fromFile(pdfFile);
        Intent pdfIntent = new Intent(Intent.ACTION_VIEW);
        //  pdfIntent.setDataAndType(path, "application/pdf");
        pdfIntent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
        Uri apkURI = FileProvider.getUriForFile(
                cContext,
                cContext.getApplicationContext()
                        .getPackageName() + ".provider", pdfFile);
        pdfIntent.setDataAndType(apkURI, "application/pdf");
        pdfIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
        try {
            cContext.startActivity(pdfIntent);
        } catch (ActivityNotFoundException e) {
            Toast.makeText(cContext, cContext.getResources().getString(R.string.No_Application_available_to_view_PDF), Toast.LENGTH_SHORT).show();
        }
    }

}
