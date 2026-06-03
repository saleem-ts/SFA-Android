package com.product.sfa.KPIs.Tasks.TasksDetail;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;

import com.balsikandar.crashreporter.CrashReporter;
import com.balsikandar.crashreporter.utils.CrashUtil;
import com.product.sfa.R;
import com.product.sfa.startdayenddayprocess.StartEndDayProcessSharedPref;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.AppCompact;
import com.product.sfa.utils.multilanguage.LanguageManager;
import com.product.sfa.utils.sqlite.adapter.master.BrandTableAdapter;
import com.product.sfa.utils.sqlite.adapter.master.merchandising.CustomerTasksTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CompletedTaskTableAdapter;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.Target;

public class KPITaskDetailActivity extends AppCompact implements  CustomAlertDialog.OnAlertButtonClickListeners{

    private ImageView ivBack;
    private TextView tvActivityTitle;
    Boolean isEdit;
    TextView tvName,tvTaskNumber,tvCreateDate,tvDueDate,tvDescription,tvRemarks,tvRefImage,tvAttachedImg;
    ImageView iv_planogram, iv_current_img;
    private Target mTarget;
    Bitmap imageBitmap, planogramBitmap;
    String captureTime,fromPage,cus_name,created_date,due_date,cst_id,cst_cus_id,Cst_brd_ID,Cst_Name,Cst_Status,Cst_brd_Name,Cst_Desc,Cst_ReferenceImage,Image,Remarks;
    CardView cvSubmit;
    EditText etRemark;
    LanguageManager languageManager;
    RelativeLayout rlBack;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        CustomerTasksTableAdapter.init(this);
        CompletedTaskTableAdapter.init(this);
        BrandTableAdapter.init(this);
        setContentView(R.layout.activity_kpi_task_detail);

        getIntentValues();
        cast();
        initValueToView();
        action();

        if(StartEndDayProcessSharedPref.getCrashReport().equals("Y")) {
            CrashReporter.initialize(this, CrashUtil.getDefaultPath());
        }
    }
    @Override
    public void onBackPressed() {
            finish();
    }

    private void getIntentValues() {
        if (getIntent().hasExtra("cst_cus_id")) {
            fromPage = getIntent().getStringExtra("fromPage");
            cus_name = getIntent().getStringExtra("cus_name");
            created_date = getIntent().getStringExtra("created_date");
            due_date = getIntent().getStringExtra("due_date");
            cst_id = getIntent().getStringExtra("cst_id");
            cst_cus_id = getIntent().getStringExtra("cst_cus_id");
            Cst_brd_ID = getIntent().getStringExtra("Cst_brd_ID");
            Cst_Name = getIntent().getStringExtra("Cst_Name");
            Cst_Status = getIntent().getStringExtra("Cst_Status");
            Cst_brd_Name = getIntent().getStringExtra("Cst_brd_Name");
            Cst_Desc = getIntent().getStringExtra("Cst_Desc");
            Cst_ReferenceImage = getIntent().getStringExtra("Cst_ReferenceImage");
            Image = getIntent().getStringExtra("Image");
            Remarks = getIntent().getStringExtra("Remarks");

        } else {
            throw new RuntimeException("No intentFlag and customerID has been send via intent");
        }
    }

    @Override
    protected void onRestoreInstanceState(@NonNull Bundle savedInstanceState) {
        super.onRestoreInstanceState(savedInstanceState);
        fromPage = savedInstanceState.getString("fromPage");
        cus_name = savedInstanceState.getString("cus_name");
        created_date = savedInstanceState.getString("created_date");
        due_date = savedInstanceState.getString("due_date");
        cst_id = savedInstanceState.getString("cst_id");
        cst_cus_id = savedInstanceState.getString("cst_cus_id");
        Cst_brd_ID = savedInstanceState.getString("Cst_brd_ID");
        Cst_Name = savedInstanceState.getString("Cst_Name");
        Cst_Status = savedInstanceState.getString("Cst_Status");
        Cst_brd_Name = savedInstanceState.getString("Cst_brd_Name");
        Cst_Desc = savedInstanceState.getString("Cst_Desc");
        Cst_ReferenceImage = savedInstanceState.getString("Cst_ReferenceImage");
        Image = savedInstanceState.getString("Image");
        Remarks = savedInstanceState.getString("Remarks");
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("fromPage", fromPage);
        outState.putString("cus_name", cus_name);
        outState.putString("created_date", created_date);
        outState.putString("due_date", due_date);
        outState.putString("cst_id", cst_id);
        outState.putString("cst_cus_id", cst_cus_id);
        outState.putString("Cst_brd_ID", Cst_brd_ID);
        outState.putString("Cst_Name", Cst_Name);
        outState.putString("Cst_Status", Cst_Status);
        outState.putString("Cst_brd_Name", Cst_brd_Name);
        outState.putString("Cst_Desc", Cst_Desc);
        outState.putString("Cst_ReferenceImage", Cst_ReferenceImage);
        outState.putString("Image", Image);
        outState.putString("Remarks", Remarks);


    }

    private void cast() {
        View ablView = findViewById(R.id.abl_task_details);
        ivBack = ablView.findViewById(R.id.iv_back);
        rlBack = ablView.findViewById(R.id.rl_back);
        tvActivityTitle = ablView.findViewById(R.id.tv_activity_title);
        tvName = findViewById(R.id.tv_task_detail_name_adapter);
        tvTaskNumber = findViewById(R.id.tv_task_detail_task_number_adapter);
        tvCreateDate = findViewById(R.id.tv_task_detail_created_date_adapter);
        tvDueDate = findViewById(R.id.tv_task_detail_due_date_adapter);
        tvDescription = findViewById(R.id.tv_description_task_detail);
        iv_planogram = findViewById(R.id.iv_image_reference);
        iv_current_img = findViewById(R.id.iv_image_attach);
        cvSubmit = findViewById(R.id.cv_btn_submit_td);
        etRemark = findViewById(R.id.et_remark_td);
        tvRemarks = findViewById(R.id.tv_remarks_task_detail);
        tvRefImage = findViewById(R.id.tv_reference);
        tvAttachedImg = findViewById(R.id.tv_attach_img);
        languageManager = new LanguageManager(this);

    }

    private void initValueToView() {

            tvActivityTitle.setText("Task Detail");
//            etRemark.setFocusable(false);
            tvName.setText(cus_name);

//        if (languageManager.getLang().equals("en")) {
//            tvName.setText(BrandTableAdapter.getBrandNameFromID(Cst_brd_ID));
//        } else {
//            tvName.setText(BrandTableAdapter.getBrandNameArabicFromID(Cst_brd_ID));
//        }


        tvTaskNumber.setText(Cst_Name);
        tvDescription.setText(Cst_Desc);
        tvCreateDate.setText(created_date);
        tvDueDate.setText(due_date);
        tvRemarks.setText(Remarks);

        if(Image.equals("")) {
            iv_current_img.setVisibility(View.GONE);
            tvAttachedImg.setVisibility(View.GONE);
        }
        else{
            mTarget = new Target() {
                @Override
                public void onBitmapLoaded(Bitmap bitmap, Picasso.LoadedFrom from) {
                    planogramBitmap = bitmap;
                    iv_current_img.setImageBitmap(bitmap);
                }

                @Override
                public void onBitmapFailed(Exception e, Drawable errorDrawable) {

                }

                @Override
                public void onPrepareLoad(Drawable placeHolderDrawable) {

                }
            };
            Picasso.get().load(Image).into(mTarget);

        }

        if(Cst_ReferenceImage.equals("")) {
            iv_planogram.setVisibility(View.GONE);
            tvRefImage.setVisibility(View.GONE);

        }
        else {
            mTarget = new Target() {
                @Override
                public void onBitmapLoaded(Bitmap bitmap, Picasso.LoadedFrom from) {
                    planogramBitmap = bitmap;
                    iv_planogram.setImageBitmap(bitmap);
                }

                @Override
                public void onBitmapFailed(Exception e, Drawable errorDrawable) {

                }

                @Override
                public void onPrepareLoad(Drawable placeHolderDrawable) {

                }
            };
            Picasso.get().load(Cst_ReferenceImage).into(mTarget);
        }



    }


    private void action() {
        rlBack.setOnClickListener(view -> {
            finish();
        });


//        iv_planogram.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                if(planogramBitmap != null) {
//                    ShowImageDialogFragment showImageDialogFragment = new ShowImageDialogFragment();
//                    Bundle bundle = new Bundle();
//                    ByteArrayOutputStream stream = new ByteArrayOutputStream();
//                    planogramBitmap.compress(Bitmap.CompressFormat.JPEG, 100, stream);
//                    byte[] byteArray = stream.toByteArray();
//                    bundle.putByteArray("image", byteArray);
//                    showImageDialogFragment.setArguments(bundle);
//                    showImageDialogFragment.show(getSupportFragmentManager(), "showImage");
//                }
//            }
//        });


//        iv_current_img.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                ShowImageDialogFragment showImageDialogFragment = new ShowImageDialogFragment();
//                Bundle bundle = new Bundle();
//                ByteArrayOutputStream stream = new ByteArrayOutputStream();
//                Image.compress(Bitmap.CompressFormat.JPEG, 100, stream);
//                byte[] byteArray = stream.toByteArray();
//                bundle.putByteArray("image", byteArray);
//                showImageDialogFragment.setArguments(bundle);
//                showImageDialogFragment.show(getSupportFragmentManager(), "showImage");
//            }
//        });


    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(this)
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener(this)
                .isCancelable(true)
                .show();
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
//        if (String.valueOf(tag).equals("back")) {
//            finish();
//        }


    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {

    }

}