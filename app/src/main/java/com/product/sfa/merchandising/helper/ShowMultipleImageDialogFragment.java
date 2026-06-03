package com.product.sfa.merchandising.helper;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.multilanguage.DialogFragmentChild;

import java.util.ArrayList;

public class ShowMultipleImageDialogFragment extends DialogFragmentChild implements CustomAlertDialog.OnAlertButtonClickListeners {

    private ViewPager2 vpImages;
    private ImageView ivClose;
    RelativeLayout rlBack;
    private TextView tvTitle, tvPageIndicator;
    private ArrayList<byte[]> imageList;
    private String title = "Images";
    View albView;

    public ShowMultipleImageDialogFragment() {
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle bundle = getArguments();
        if (bundle != null) {
            imageList = (ArrayList<byte[]>) bundle.getSerializable("images");
            if (bundle.containsKey("title")) {
                title = bundle.getString("title");
            }
        }
    }

    @SuppressLint("MissingInflatedId")
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.dialog_fragment_show_multiple_image, container, false);
        vpImages = view.findViewById(R.id.vp_images);
        albView = view.findViewById(R.id.abl_customer_selection);
        rlBack = albView.findViewById(R.id.rl_back);
        tvTitle = albView.findViewById(R.id.tv_activity_title);
        tvPageIndicator = view.findViewById(R.id.tv_page_indicator);

        tvTitle.setText(title);

        if (imageList != null && !imageList.isEmpty()) {
            vpImages.setAdapter(new ShowImageAdapter(imageList));
            updatePageIndicator(0);

            vpImages.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
                @Override
                public void onPageSelected(int position) {
                    super.onPageSelected(position);
                    updatePageIndicator(position);
                }
            });
        } else {
            tvPageIndicator.setVisibility(View.GONE);
        }

        rlBack.setOnClickListener(v -> dismiss());

        return view;
    }

    private void updatePageIndicator(int position) {
        if (imageList != null && !imageList.isEmpty()) {
            String indicator = (position + 1) + " / " + imageList.size();
            tvPageIndicator.setText(indicator);
        }
    }

    @Override
    public void onStart() {
        super.onStart();
        if (getDialog() != null && getDialog().getWindow() != null) {
            getDialog().getWindow().setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
            getDialog().getWindow().setBackgroundDrawableResource(android.R.color.transparent);
        }
    }

    @Override
    public void onAlertPositiveButtonClicked(Object tag, Object supplementaryValues) {
    }

    @Override
    public void onAlertNegativeButtonClicked(Object tag, Object supplementaryValues) {
    }

    private class ShowImageAdapter extends RecyclerView.Adapter<ShowImageAdapter.ViewHolder> {
        private ArrayList<byte[]> list;

        public ShowImageAdapter(ArrayList<byte[]> list) {
            this.list = list;
        }

        @NonNull
        @Override
        public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.adapter_show_multiple_image_item, parent, false);
            return new ViewHolder(view);
        }

        @Override
        public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
            byte[] data = list.get(position);
            if (data != null && data.length > 0) {
                Bitmap bitmap = BitmapFactory.decodeByteArray(data, 0, data.length);
                if (bitmap != null) {
                    holder.ivImage.setImageBitmap(bitmap);
                    holder.ivImage.setVisibility(View.VISIBLE);
                } else {
                    holder.ivImage.setVisibility(View.GONE);
                }
            } else {
                holder.ivImage.setVisibility(View.GONE);
            }
        }

        @Override
        public int getItemCount() {
            return list == null ? 0 : list.size();
        }

        class ViewHolder extends RecyclerView.ViewHolder {
            ImageView ivImage;

            public ViewHolder(@NonNull View itemView) {
                super(itemView);
                ivImage = itemView.findViewById(R.id.iv_image_item);
            }
        }
    }
}
