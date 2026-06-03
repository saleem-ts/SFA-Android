package com.product.sfa.actionhistory.salesjob.salesjobdetail;

import android.Manifest;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.drawable.ColorDrawable;
import android.media.ExifInterface;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.provider.Settings;
import android.util.Base64;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.core.content.FileProvider;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.AuthFailureError;
import com.android.volley.DefaultRetryPolicy;
import com.android.volley.NetworkResponse;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.Volley;
import com.karumi.dexter.Dexter;
import com.karumi.dexter.MultiplePermissionsReport;
import com.karumi.dexter.PermissionToken;
import com.karumi.dexter.listener.PermissionRequest;
import com.karumi.dexter.listener.multi.MultiplePermissionsListener;
import com.product.sfa.Asset.DeliverNewAsset.DeliverNewAssetImageAdapter;
import com.product.sfa.Asset.DeliverNewAsset.DelivernewAssetArraylist;
import com.product.sfa.R;
import com.product.sfa.inventory.Asset.AssetLoadInFragment;
import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.merchandisingothers.customerrequest.CustomerRequestImageListener;
import com.product.sfa.utils.Loggable;
import com.product.sfa.utils.ProgressBar;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.datetime.DateTimeModel;
import com.product.sfa.utils.datetime.DateTimeUtils;
import com.product.sfa.utils.sqlite.adapter.CustomerVisitStatusTableAdapter;
import com.product.sfa.utils.sqlite.adapter.DeliverNewAssetTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.RouteItemsTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.TransactionIDTableAdapter;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.ImageDataModel;
import com.product.sfa.utils.sqlite.model.merchandisingdatamodel.TransactionIdDataModel;
import com.product.sfa.utils.volley.Constants;
import com.product.sfa.utils.volley.CustomVolleyRequest;
import com.product.sfa.utils.volley.VolleyMultipartRequest;

import org.checkerframework.checker.nullness.qual.NonNull;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import javax.annotation.Nullable;

import static com.product.sfa.utils.MyApplication.URLNEW;
import static com.product.sfa.utils.volley.Constants.UpdateAsstRtnDataPhp;


public class ReceiptPreviewFragment extends DialogFragment{
    Context mContext;
    View view;
    ImageView ivCancel;
    RecyclerView rvImageTaken;
    Button btnCancel;
    byte[] img;
    String ItemId;
    RecyclerView.LayoutManager layoutManager;
    ProgressBar progressBar;
    private static  String KEY_IMAGES = "images";
    private ArrayList<String> imageList;
    private ReceiptPreviewAdapter receiptAdapter;

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        RouteItemsTableAdapter.init(mContext);
        DeliverNewAssetTableAdapter.init(mContext);
        Bundle bundle = getArguments();
        if (bundle != null) {

            imageList = getArguments().getStringArrayList(KEY_IMAGES);

        }
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putByteArray("img", img);
        outState.putString("itemId", ItemId);

    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {


        view = inflater.inflate(R.layout.fragment_receipt_preview, container, false);

        cast(view);
        action();
        return view;
    }
    public static ReceiptPreviewFragment newInstance(ArrayList<String> images) {
        ReceiptPreviewFragment fragment = new ReceiptPreviewFragment();
        Bundle bundle = new Bundle();
        bundle.putStringArrayList(KEY_IMAGES, images);
        fragment.setArguments(bundle);
        return fragment;
    }

    private void action() {

        btnCancel.setOnClickListener(v -> {
            dismiss();
        });
        ivCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();
            }
        });

    }

    private void cast(View view) {

        rvImageTaken = view.findViewById(R.id.rv_imageTaken);
        ivCancel = view.findViewById(R.id.iv_close_load_out_fragment);
        btnCancel = view.findViewById(R.id.btn_deliver_delivery_detail_fragment);
        layoutManager = new GridLayoutManager(mContext, 2);
        rvImageTaken.setLayoutManager(layoutManager);
        receiptAdapter = new ReceiptPreviewAdapter(imageList, mContext);
        rvImageTaken.setAdapter(receiptAdapter);
        progressBar= new ProgressBar(mContext);

    }

    public void onAttach(@NonNull Context context) {
        super.onAttach(context);
        this.mContext = context;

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

    @Override
    public void onDismiss(@NonNull DialogInterface dialog) {
        super.onDismiss(dialog);
    }


}