package com.product.sfa.merchandisingothers.survey;

import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.VideoView;

import androidx.fragment.app.DialogFragment;

import com.product.sfa.R;

import org.checkerframework.checker.nullness.qual.NonNull;

import javax.annotation.Nullable;



public class ShowVideoDialogFragment extends DialogFragment {

    ImageView ivClose;
    VideoView vvVideo;
    View view;
    String videoPath;  // Store the video path

    public ShowVideoDialogFragment() {
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString("videoPath", videoPath);  // Save video path
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle bundle = getArguments();
        if (bundle != null) {
            videoPath = bundle.getString("videoPath");  // Get video path from arguments
        }
    }

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.dialog_fragment_show_video, container, false);
        ivClose = view.findViewById(R.id.iv_close);
        vvVideo = view.findViewById(R.id.vv_video);

        // Check if we have a valid video path
        if (videoPath != null && !videoPath.isEmpty()) {
            Uri videoUri = Uri.parse(videoPath);  // Create URI from the video path
            vvVideo.setVideoURI(videoUri);         // Set the video URI to VideoView
            vvVideo.start();                       // Start playing the video
        }

        // Close button click listener
        ivClose.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dismiss();  // Close the dialog
            }
        });

        return view;
    }
}


//}