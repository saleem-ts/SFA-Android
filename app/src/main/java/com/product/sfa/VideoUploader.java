package com.product.sfa;

import android.app.Activity;
import android.content.Context;
import android.util.Log;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;

import com.product.sfa.login.LoginSharedPref;
import com.product.sfa.utils.MyApplication;
import com.product.sfa.utils.sqlite.adapter.mechandising.CaptureAudioSurveyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CaptureImageSurveyTableAdapter;
import com.product.sfa.utils.sqlite.adapter.mechandising.CaptureVideoSurveyTableAdapter;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class VideoUploader {

    private static final int CHUNK_SIZE = 1024 * 1024; // 1MB chunk size
    private static final String UPLOAD_URL = MyApplication.URLNEW +"VideoUpload/UploadLargeFileChunk";
    private static final String UPLOAD_Audio_URL = MyApplication.URLNEW +"VideoUpload/PostAudioFile";
    private static final String BOUNDARY = "===" + System.currentTimeMillis() + "===";
    String Type="SFA";
    String company=LoginSharedPref.getRotCompanyCode();
    private static ExecutorService executorService;

    public VideoUploader() {
        executorService = Executors.newSingleThreadExecutor();
    }

    public void uploadVideoInChunks(File videoFile, String fileID, String userId,String srmId, String qId, int Id,String vid_srh_Number,Context context) {
        executorService.submit(() -> {
            try {
                FileInputStream inputStream = new FileInputStream(videoFile);
                byte[] buffer = new byte[CHUNK_SIZE];

                long fileSize = videoFile.length();
                int totalChunks = (int) Math.ceil((double) fileSize / CHUNK_SIZE);
                int chunkIndex = 1;
                int bytesRead;
                String returnId="";

                while ((bytesRead = inputStream.read(buffer)) != -1) {
                    HttpURLConnection connection = (HttpURLConnection) new URL(UPLOAD_URL).openConnection();
                    connection.setDoOutput(true);
                    connection.setRequestMethod("POST");
                    connection.setRequestProperty("Content-Type", "multipart/form-data; boundary=" + BOUNDARY);

                    OutputStream outputStream = connection.getOutputStream();
                    outputStream.write(("--" + BOUNDARY + "\r\n").getBytes());
                    outputStream.write(("Content-Disposition: form-data; name=\"FileID\"\r\n\r\n").getBytes());
                    outputStream.write((fileID + "\r\n").getBytes());
                    Log.d("fileID",fileID);

                    outputStream.write(("--" + BOUNDARY + "\r\n").getBytes());
                    outputStream.write(("Content-Disposition: form-data; name=\"ChunkOrder\"\r\n\r\n").getBytes());
                    outputStream.write((chunkIndex + "\r\n").getBytes());
                    Log.d("chunkIndex", String.valueOf(chunkIndex));

                    outputStream.write(("--" + BOUNDARY + "\r\n").getBytes());
                    outputStream.write(("Content-Disposition: form-data; name=\"TotalChunks\"\r\n\r\n").getBytes());
                    outputStream.write((totalChunks + "\r\n").getBytes());
                    Log.d("totalChunks", String.valueOf(totalChunks));

                    outputStream.write(("--" + BOUNDARY + "\r\n").getBytes());
                    outputStream.write(("Content-Disposition: form-data; name=\"FileName\"\r\n\r\n").getBytes());
                    outputStream.write((videoFile.getName() + "\r\n").getBytes());
                    Log.d("videoFile.getName()", String.valueOf(videoFile.getName()));


                    outputStream.write(("--" + BOUNDARY + "\r\n").getBytes());
                    outputStream.write(("Content-Disposition: form-data; name=\"UserId\"\r\n\r\n").getBytes());
                    outputStream.write((userId + "\r\n").getBytes());
                    Log.d("userId", String.valueOf(userId));

                    outputStream.write(("--" + BOUNDARY + "\r\n").getBytes());
                    outputStream.write(("Content-Disposition: form-data; name=\"Type\"\r\n\r\n").getBytes());
                    outputStream.write((Type + "\r\n").getBytes());
                    Log.d("Type", String.valueOf(Type));

                    outputStream.write(("--" + BOUNDARY + "\r\n").getBytes());
                    outputStream.write(("Content-Disposition: form-data; name=\"CompanyCode\"\r\n\r\n").getBytes());
                    outputStream.write((company + "\r\n").getBytes());
                    Log.d("company", String.valueOf(company));

                    outputStream.write(("--" + BOUNDARY + "\r\n").getBytes());
                    outputStream.write(("Content-Disposition: form-data; name=\"vid_srh_ID\"\r\n\r\n").getBytes());
                    outputStream.write((srmId + "\r\n").getBytes());
                    Log.d("vid_srh_ID", String.valueOf(company));

                    outputStream.write(("--" + BOUNDARY + "\r\n").getBytes());
                    outputStream.write(("Content-Disposition: form-data; name=\"vid_srd_ID\"\r\n\r\n").getBytes());
                    outputStream.write((qId + "\r\n").getBytes());
                    Log.d("vid_srd_ID", String.valueOf(company));

                    outputStream.write(("--" + BOUNDARY + "\r\n").getBytes());
                    outputStream.write(("Content-Disposition: form-data; name=\"vid_srh_Number\"\r\n\r\n").getBytes());
                    outputStream.write((vid_srh_Number + "\r\n").getBytes());
                    Log.d("vid_srd_ID", String.valueOf(company));
//vid_srh_ID, vid_srd_ID
                    outputStream.write(("--" + BOUNDARY + "\r\n").getBytes());
                    outputStream.write(("Content-Disposition: form-data; name=\"FileChunk\"; filename=\"" + videoFile.getName() + "\"\r\n").getBytes());
                    outputStream.write(("Content-Type: application/octet-stream\r\n\r\n").getBytes());
                    outputStream.write(buffer, 0, bytesRead);
                    outputStream.write(("\r\n--" + BOUNDARY + "--\r\n").getBytes());

                    outputStream.flush();
                    outputStream.close();

                    int responseCode = connection.getResponseCode();
                    if (responseCode == HttpURLConnection.HTTP_OK) {
                        // Read the response
                        BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
                        StringBuilder response = new StringBuilder();
                        String line;
                        while ((line = reader.readLine()) != null) {
                            response.append(line);
                        }
                        reader.close();

//                        // Log the response
//                        Log.e("upload", "Chunk " + chunkIndex + " uploaded successfully.");
//                        Log.e("upload", "Response: " + response.toString());
//
//                        // Parse and log the response fields
//                        // Assume the response is in JSON format
//                        JSONObject jsonResponse = new JSONObject(response.toString());
//                        String res = jsonResponse.optString("Res");
//                        String title = jsonResponse.optString("Title");
//                        String descr = jsonResponse.optString("Descr");
//                        String returnId = jsonResponse.optString("ReturnId");
//
//                        while ((line = reader.readLine()) != null) {
//                            response.append(line);
//                        }
//                        reader.close();

// Log the response
                        Log.e("upload", "Chunk " + chunkIndex + " uploaded successfully.");
                        Log.e("upload", "Response: " + response.toString());

// Try to parse the response as JSON
                        String responseString = response.toString();
                        try {

//                            JSONObject jsonResponse = new JSONObject(responseString);
//
//                            // Parse the expected fields from the JSON response
//                            String res = jsonResponse.optString("Res");
//                            String title = jsonResponse.optString("Title");
//                            String descr = jsonResponse.optString("Descr");
//                             returnId = jsonResponse.optString("ReturnId");
                            JSONObject jsonResponse = new JSONObject(response.toString());
                            JSONArray resultArray = jsonResponse.optJSONArray("result"); // Get the result array

                            if (resultArray != null && resultArray.length() > 0) {

                                JSONObject resultObj = resultArray.getJSONObject(0);

                                {
                                    String res = resultObj.optString("Res");
                                    String title = resultObj.optString("Title");
                                    String descr = resultObj.optString("Descr");
                                    returnId = resultObj.optString("ReturnId");

                                    // If "Upload Failed" and "Waiting for more chunks", show alert dialog to retry
                                    if ("Upload Failed".equals(title)) {
                                        if (context instanceof Activity) {
                                            // Ensure this is done on the main thread
                                            ((Activity) context).runOnUiThread(() -> {
                                                AlertDialog.Builder builder = new AlertDialog.Builder(context);
                                                builder.setMessage("Upload failed! Do you want to resend this chunk?")
                                                        .setPositiveButton("Yes", (dialog, id) -> {
                                                            // Resend the current chunk
                                                            uploadVideoInChunks(videoFile, fileID,  userId, srmId ,qId , Id ,vid_srh_Number,context);
                                                            })
                                                        .setNegativeButton("No", (dialog, id) -> {
                                                            // Stop further uploads
                                                            Log.d("upload", "Upload failed, user chose not to resend the chunk.");
                                                        });
                                                builder.create().show();
                                            });
                                        }
                                        break; // Stop further uploads if "Upload Failed"
                                    }



                                    Log.e("upload", "Res: " + res + ", Title: " + title + ", Descr: " + descr + ", ReturnId: " + returnId);
                                }
                            }
                        } catch (org.json.JSONException e) {
                            // If the response is not JSON, log the plain response
                            Log.e("upload", "Response is not JSON. Received: " + responseString);
                        }


                        // If this is the final chunk, update the database
                        if (chunkIndex == totalChunks) {
                            if (returnId != null && !returnId.isEmpty()) {
                                // Update the status in the database
                                CaptureVideoSurveyTableAdapter.updateUploadStatus("Y", returnId, Integer.valueOf(Id));
                                Log.d("upload", "Video upload completed, status updated with returnId: " + returnId);

                                // Show success toast
                                if (context instanceof Activity) {
                                    ((Activity) context).runOnUiThread(() -> {
                                        Toast.makeText(context, "Video upload completed!", Toast.LENGTH_SHORT).show();
                                    });
                                }
                            } else {
                                Log.e("upload", "Error: No returnId received for the final chunk.");
                            }
                        }


//                        Log.e("upload", "Res: " + res + ", Title: " + title + ", Descr: " + descr + ", ReturnId: " + returnId);

                    } else {
                        Log.e("upload", "Failed to upload chunk " + chunkIndex + ", response code: " + responseCode);
                        break;
                    }

                    connection.disconnect();
                    chunkIndex++;
                }

                inputStream.close();
             //   CaptureVideoSurveyTableAdapter.updateUploadStatus("Y", returnId, Integer.valueOf(Id));

                Log.e("upload", "Video upload completed!");

//                // Show Toast after completion
//                if (context instanceof Activity) {
//                    ((Activity) context).runOnUiThread(() -> {
//                        Toast.makeText(context, "Video upload completed!", Toast.LENGTH_SHORT).show();
//                    });
//                }

            } catch (Exception e) {
                e.printStackTrace();
                Log.e("upload", "Error: " + e.getMessage());
            }
        });
    }

    static void uploadAudioFile(String filePath, String userID, String remarks,int Id,String srmId, String qId,String aud_srh_Number,Context context) {
        executorService.submit(() -> {
        HttpURLConnection connection = null;
        DataOutputStream outputStream = null;
        FileInputStream fileInputStream = null;
            BufferedReader reader = null;

        String boundary = "*****"; // Boundary for multipart form data
        String lineEnd = "\r\n";
        String twoHyphens = "--";

        try {
            File audioFile = new File(filePath);
            fileInputStream = new FileInputStream(audioFile);
            String audioCode = audioFile.getName(); // AudioCode is now the audio file name

            URL url = new URL(UPLOAD_Audio_URL);
            connection = (HttpURLConnection) url.openConnection();

            // Allow input/output
            connection.setDoInput(true);
            connection.setDoOutput(true);
            connection.setUseCaches(false);

            // Set request method and headers
            connection.setRequestMethod("POST");
            connection.setRequestProperty("Connection", "Keep-Alive");
            connection.setRequestProperty("Content-Type", "multipart/form-data;boundary=" + boundary);

            outputStream = new DataOutputStream(connection.getOutputStream());

            // Add AudioCode (audio file name)
            outputStream.writeBytes(twoHyphens + boundary + lineEnd);
            outputStream.writeBytes("Content-Disposition: form-data; name=\"AudioCode\"" + lineEnd);
            outputStream.writeBytes(lineEnd);
            outputStream.writeBytes(audioCode + lineEnd);

            // Add UserID field
            outputStream.writeBytes(twoHyphens + boundary + lineEnd);
            outputStream.writeBytes("Content-Disposition: form-data; name=\"UserID\"" + lineEnd);
            outputStream.writeBytes(lineEnd);
            outputStream.writeBytes(userID + lineEnd);

            // Add Remarks field
            outputStream.writeBytes(twoHyphens + boundary + lineEnd);
            outputStream.writeBytes("Content-Disposition: form-data; name=\"Remarks\"" + lineEnd);
            outputStream.writeBytes(lineEnd);
            outputStream.writeBytes(remarks + lineEnd);

            // Add Remarks field
            outputStream.writeBytes(twoHyphens + boundary + lineEnd);
            outputStream.writeBytes("Content-Disposition: form-data; name=\"Type\"" + lineEnd);
            outputStream.writeBytes(lineEnd);
            outputStream.writeBytes("SFA" + lineEnd);

            // Add Remarks field
            outputStream.writeBytes(twoHyphens + boundary + lineEnd);
            outputStream.writeBytes("Content-Disposition: form-data; name=\"CompanyCode\"" + lineEnd);
            outputStream.writeBytes(lineEnd);
            outputStream.writeBytes(LoginSharedPref.getRotCompanyCode() + lineEnd);

            // Add aud_srh_ID field
            outputStream.writeBytes(twoHyphens + boundary + lineEnd);
            outputStream.writeBytes("Content-Disposition: form-data; name=\"aud_srh_ID\"" + lineEnd);
            outputStream.writeBytes(lineEnd);
            outputStream.writeBytes(srmId + lineEnd);

            // Add Remarks field
            outputStream.writeBytes(twoHyphens + boundary + lineEnd);
            outputStream.writeBytes("Content-Disposition: form-data; name=\"aud_srd_ID\"" + lineEnd);
            outputStream.writeBytes(lineEnd);
            outputStream.writeBytes(qId+ lineEnd);

            // Add Remarks field
            outputStream.writeBytes(twoHyphens + boundary + lineEnd);
            outputStream.writeBytes("Content-Disposition: form-data; name=\"aud_srh_Number\"" + lineEnd);
            outputStream.writeBytes(lineEnd);
            outputStream.writeBytes(aud_srh_Number+ lineEnd);

            // Add audio file
            outputStream.writeBytes(twoHyphens + boundary + lineEnd);
            outputStream.writeBytes("Content-Disposition: form-data; name=\"audioFile\";filename=\"" + audioFile.getName() + "\"" + lineEnd);
            outputStream.writeBytes(lineEnd);

            // Write file content
            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = fileInputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
            }

            outputStream.writeBytes(lineEnd);
            outputStream.writeBytes(twoHyphens + boundary + twoHyphens + lineEnd);

            // Get server response
            int serverResponseCode = connection.getResponseCode();
            String serverResponseMessage = connection.getResponseMessage();
            System.out.println("Server response code: " + serverResponseCode);
            System.out.println("Server response message: " + serverResponseMessage);

            if (serverResponseCode == HttpURLConnection.HTTP_OK) {
                reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
                String line;
                StringBuilder response = new StringBuilder();
                while ((line = reader.readLine()) != null) {
                    response.append(line);
                }

                // Parse the response to extract the necessary fields
                String responseBody = response.toString();
                String returnId = parseReturnIdFromResponse(responseBody); // Extract ReturnId from response

                // Now update the local database with the ReturnId
                if (returnId != null && !returnId.isEmpty()) {
                    // Call the update method in the CaptureVideoSurveyTableAdapter
                    CaptureAudioSurveyTableAdapter.updateUploadStatus("Y", returnId, Integer.valueOf(Id));

                    // Show success message
                    if (context instanceof Activity) {
                        ((Activity) context).runOnUiThread(() -> {
                            Toast.makeText(context, "Audio upload completed! ReturnId: " + returnId, Toast.LENGTH_SHORT).show();
                        });
                    }
                } else {
                    // Handle case where ReturnId is missing
                    System.out.println("Failed to upload file: Invalid ReturnId");
                    if (context instanceof Activity) {
                        ((Activity) context).runOnUiThread(() -> {
                            Toast.makeText(context, "Audio upload failed! Invalid ReturnId", Toast.LENGTH_SHORT).show();
                        });
                    }
                }

//                // Handle success response
//                System.out.println("File uploaded successfully: " + serverResponseMessage);
//                if (context instanceof Activity) {
//                    ((Activity) context).runOnUiThread(() -> {
//                        Toast.makeText(context, "Audio upload completed!", Toast.LENGTH_SHORT).show();
//                    });
//                }

            } else {
                // Handle failure response
                System.out.println("Failed to upload file: " + serverResponseMessage);
                if (context instanceof Activity) {
                    ((Activity) context).runOnUiThread(() -> {
                        Toast.makeText(context, "Audio upload Failed!", Toast.LENGTH_SHORT).show();
                    });
                }

            }

        } catch (MalformedURLException e) {
            if (context instanceof Activity) {
                ((Activity) context).runOnUiThread(() -> {
                    Toast.makeText(context, "Audio upload failed!", Toast.LENGTH_SHORT).show();
                });
            }

            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                if (fileInputStream != null) fileInputStream.close();
                if (outputStream != null) outputStream.flush();
                if (outputStream != null) outputStream.close();
            } catch (IOException e) {
                e.printStackTrace();

                Toast.makeText(context, "Audio upload failed!", Toast.LENGTH_SHORT).show();
            }
        }});
    }

    // Method to parse the server's response and extract the ReturnId
    private static String parseReturnIdFromResponse(String response) {
        try {
            System.out.println("Raw server response: " + response);

            // Parse the JSON response
            JSONObject jsonResponse = new JSONObject(response);

            // Access the 'result' array and get the first element
            JSONArray resultArray = jsonResponse.getJSONArray("result");
            JSONObject resultObject = resultArray.getJSONObject(0);  // Get the first object in the array

            // Extract the ReturnId from the result object
            return resultObject.optString("ReturnId", null);
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

}
