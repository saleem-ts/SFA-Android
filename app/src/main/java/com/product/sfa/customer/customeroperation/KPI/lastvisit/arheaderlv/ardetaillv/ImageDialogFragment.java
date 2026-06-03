package com.product.sfa.customer.customeroperation.KPI.lastvisit.arheaderlv.ardetaillv;

import android.media.Image;
import android.os.Bundle;
import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import com.product.sfa.R;
import com.product.sfa.utils.customalertdialog.CustomAlertDialog;
import com.product.sfa.utils.sqlite.model.ARCollectionHeaderDataModel;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;
import java.util.Arrays;


public class ImageDialogFragment extends DialogFragment {

    View view;
    RecyclerView rvItems;
    RecyclerView.LayoutManager layoutManager;
    private ImageDialAdapter imgdisplayadapter;
    private ArrayList<ARCollectionHeaderDataModel> image_list = new ArrayList<>();
    Image ivclose;
    String image;

    @Override
    public View onCreateView(LayoutInflater inflater,  ViewGroup container,  Bundle savedInstanceState) {
        try {
            view = inflater.inflate(R.layout.dialog_fragment_show_image_new, container, false);

            if (getArguments() != null) {
                image = getArguments().getString("image");  // Get the image URL
            }

            initRecyclerView();
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getActivity().getResources().getString(R.string.ok), "", "");
        }
        return view;
    }
    private void showAlertDialog(String title, String description, String postiveBtn, String negtiveBtn, String tag) {
        new CustomAlertDialog.Builder()
                .with(getContext())
                .setTitle(title)
                .setDescription(description)
                .setPositiveButtonText(postiveBtn)
                .setNegativeButtonText(negtiveBtn)
                .setTag(tag)
                .setListener((CustomAlertDialog.OnAlertButtonClickListeners)this)
                .isCancelable(true)
                .show();
    }

    private void initRecyclerView() {
        try {
            rvItems = view.findViewById(R.id.rv_item_images);

            layoutManager = new GridLayoutManager(requireContext(), 2);
            rvItems.setLayoutManager(layoutManager);
            imgdisplayadapter = new ImageDialAdapter(requireContext(), image);
            rvItems.setAdapter(imgdisplayadapter); // Pass the actual adapter instance
        }
        catch (Exception ex) {
            StackTraceElement element = ex.getStackTrace()[0];
            String location = "At: " + element.getFileName() + " (Line " + element.getLineNumber() + ")";
            String fullMessage = String.valueOf(ex) + "\n" + location;
            showAlertDialog(getContext().getResources().getString(R.string.alert), fullMessage, getActivity().getResources().getString(R.string.ok), "", "");
        }
    }

}