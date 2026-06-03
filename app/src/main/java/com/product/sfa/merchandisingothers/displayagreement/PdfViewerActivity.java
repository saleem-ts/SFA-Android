package com.product.sfa.merchandisingothers.displayagreement;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

//import com.github.barteksc.pdfviewer.PDFView;
import com.product.sfa.R;
import com.product.sfa.utils.multilanguage.AppCompact;

public class PdfViewerActivity extends AppCompact {

    ImageView ivBack;
    TextView tvAppBarTitle;
    View appBarview;
    String url = "";
  //  PDFView pdfView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pdf_viewerr);

        appBarview = findViewById(R.id.ab_pdfViewer);
        tvAppBarTitle = appBarview.findViewById(R.id.tv_activity_title);
        ivBack = appBarview.findViewById(R.id.iv_back);
    //    pdfView = findViewById(R.id.pdfView);
        tvAppBarTitle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        ivBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
        tvAppBarTitle.setText(getResources().getText(R.string.PDF));

        if (getIntent().hasExtra("url")) {
            url = getIntent().getStringExtra("url");
        } else {
            throw new RuntimeException(getResources().getString(R.string.No_customerID_has_been_send_via_intent));
        }
        if (!url.equals("")) {
      //      pdfView.fromUri(Uri.parse(url));
        }

    }
}