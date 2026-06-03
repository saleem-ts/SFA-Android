package com.product.sfa.merchandising.coolertracking;

public interface CaptureImageListener {
    void captureImage(int parentPos,int childPos);
    void showImage(int parentPos,int childPos);
    void showVideo(int parentPos,int childPos);
    void showAudio(int parentPos,int childPos);

    void deleteImage(int parentPos,int childPos);
    void deleteVideo(int parentPos,int childPos);
    void deleteAudio(int parentPos,int childPos);

    void captureVideo(int parentPos, int position);
    void captureAudio(int parentPos, int position);
}
