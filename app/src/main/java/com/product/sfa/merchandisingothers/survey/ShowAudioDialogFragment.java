package com.product.sfa.merchandisingothers.survey;

import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.fragment.app.DialogFragment;
import android.widget.Toast;
import java.io.IOException;

import com.product.sfa.R;

import org.checkerframework.checker.nullness.qual.NonNull;

import javax.annotation.Nullable;

public class ShowAudioDialogFragment extends DialogFragment {

    private Button btnPlayPause;
    private ImageView ivClose;
    private TextView tvAudioFileName;
    private MediaPlayer mediaPlayer;
    private String audioPath;
    private boolean isPlaying = false;
    private android.widget.ProgressBar audioProgressBar;
    public ShowAudioDialogFragment() {}

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            audioPath = getArguments().getString("videoPath");
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.dialog_fragment_show_audio, container, false);

        btnPlayPause = view.findViewById(R.id.playAudioButtonInDialog);
        ivClose = view.findViewById(R.id.iv_close);
        audioProgressBar = view.findViewById(R.id.audioProgressBar);
//        tvAudioFileName = view.findViewById(R.id.tv_audio_file_name);

    //    tvAudioFileName.setText("Audio File");

        //btnPlayPause.setOnClickListener(v -> playAudio());
        btnPlayPause.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                playAudio();
            }
        });
        ivClose.setOnClickListener(v -> {
            stopAndRelease();
            dismiss();
        });

        return view;
    }

    private void playAudio() {
        if (audioPath != null && !audioPath.isEmpty()) {
            try {
                if (mediaPlayer == null) {
                    mediaPlayer = new MediaPlayer();
                } else {
                    mediaPlayer.reset();
                }

                mediaPlayer.setDataSource(audioPath);
                mediaPlayer.prepare();
                mediaPlayer.start();
                audioProgressBar.setVisibility(View.VISIBLE);
                // Set the ProgressBar max to the duration of the audio
                audioProgressBar.setMax(mediaPlayer.getDuration());

                // Create a handler to update the ProgressBar
                final Handler progressHandler = new Handler();
                Runnable updateProgressRunnable = new Runnable() {
                    @Override
                    public void run() {
                        if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                            audioProgressBar.setProgress(mediaPlayer.getCurrentPosition());
                            progressHandler.postDelayed(this, 100);
                        }
                    }
                };

                progressHandler.post(updateProgressRunnable);

                Toast.makeText(getContext(), "Playing audio", Toast.LENGTH_SHORT).show();

                // Handle completion of audio playback
                mediaPlayer.setOnCompletionListener(mp -> {
                    progressHandler.removeCallbacks(updateProgressRunnable);
                    audioProgressBar.setProgress(0); // Reset progress bar after playback
                    Toast.makeText(getContext(), "Playback finished", Toast.LENGTH_SHORT).show();
                });

            } catch (IOException e) {
                e.printStackTrace();
                Log.d("hai",e.toString());
                Toast.makeText(getContext(), "Playback failed: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(getContext(), "No audio file found", Toast.LENGTH_SHORT).show();
        }
    }



    private void stopAndRelease() {
        if (mediaPlayer != null) {
            if (mediaPlayer.isPlaying()) {
                mediaPlayer.stop();
            }
            mediaPlayer.release();
            mediaPlayer = null;
            isPlaying = false;
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        stopAndRelease();
    }
}
