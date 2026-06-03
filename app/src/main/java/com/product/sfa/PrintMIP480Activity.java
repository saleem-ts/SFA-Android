package com.product.sfa;


import androidx.appcompat.app.AppCompatActivity;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;
import android.content.Intent;
import android.os.Bundle;
import android.os.Environment;
import android.widget.Toast;


import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.util.UUID;


public class PrintMIP480Activity extends AppCompatActivity {


    private static final int REQUEST_ENABLE_BT = 1;
    private BluetoothAdapter bluetoothAdapter;
    private BluetoothDevice printerDevice;
    private BluetoothSocket bluetoothSocket;


    byte[] boldOn = {27, 71};
    byte[] boldOff = {27, 72};
    byte[] DoubleHighOn = {0};
    byte[] DoubleHighOff = {0};
    byte[] newLine = {13, 10};
    byte[] formfeed = {12};
    byte[] horizontaltabon = {27, 68,80};
    byte[] horizontaltaboff = {27, 68,0};


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_route_details);
        bluetoothAdapter = BluetoothAdapter.getDefaultAdapter();

        if (bluetoothAdapter == null) {
            Toast.makeText(this, "Device doesn't support Bluetooth", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        if (!bluetoothAdapter.isEnabled()) {
            Intent enableBtIntent = new Intent(BluetoothAdapter.ACTION_REQUEST_ENABLE);
            startActivityForResult(enableBtIntent, REQUEST_ENABLE_BT);
        } else {
            discoverAndConnect();
        }
    }

    private void discoverAndConnect() {
        // Discover devices
        for (BluetoothDevice device : bluetoothAdapter.getBondedDevices()) {
            if (device.getName().contains("MIP480")) { // Replace "MIP480" with your printer's name
                printerDevice = device;
                break;
            }
        }

        if (printerDevice == null) {
            Toast.makeText(this, "Printer not found", Toast.LENGTH_SHORT).show();
            return;
        }

        // Connect to printer
        try {
            UUID uuid = UUID.fromString("00001101-0000-1000-8000-00805F9B34FB"); // Standard SPP UUID
            bluetoothSocket = printerDevice.createRfcommSocketToServiceRecord(uuid);
            bluetoothSocket.connect();
            Toast.makeText(this, "Connected to printer", Toast.LENGTH_SHORT).show();

            // Now you can send data to the printer through bluetoothSocket.getOutputStream()

            // Get output stream from the socket
            OutputStream outputStream = bluetoothSocket.getOutputStream();




                File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS).getPath() + "/SFA/Print/", "Q.pdf");
// Inside your method where you handle rendering
                try {
//                    //File docFile = new File(file);
//                    ParcelFileDescriptor parcelFileDescriptor = ParcelFileDescriptor.open(file, ParcelFileDescriptor.MODE_READ_ONLY);
//                    PdfRenderer pdfRenderer = new PdfRenderer(parcelFileDescriptor);
//
//                    // Render the first page of the PDF as a bitmap
//                    PdfRenderer.Page page = pdfRenderer.openPage(0);
//                    int width = page.getWidth();
//                    int height = page.getHeight();
//                    Bitmap bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
//                    page.render(bitmap, null, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY);
//
//
//
//                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
//                    bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream); // You can change the format and quality as needed
//                    byte[] byteArray = byteArrayOutputStream.toByteArray();
//                    outputStream.write(byteArray);

                    outputStream.write(newLine);
                    outputStream.write(("3124efsdfasdadad").getBytes());
                    outputStream.write(newLine);
                    outputStream.write(("asfasfasf").getBytes());
                    outputStream.write(newLine);
                    outputStream.write(("aadaaDA").getBytes());
                    outputStream.write(newLine);
                    outputStream.write(("gwrhwdafsadFdaD VSDASDASDSA ASFASFASFFSA").getBytes());
                    outputStream.write(newLine);
                    outputStream.write(("ASFAFS KASFASKL KLASFDASDF LKSALKDASLKDA?").getBytes());
                    outputStream.write(newLine);

                    outputStream.flush();
                    // Close the page, the renderer, and the output stream
                    //page.close();
                    //pdfRenderer.close();
                    outputStream.close();


                    // Close the page and the renderer
                   // page.close();
                   // pdfRenderer.close();

                    // Now you can use the bitmap as needed
                } catch (IOException e) {
                    e.printStackTrace();
                }

            } catch (IOException e) {
                e.printStackTrace();
            }


    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        try {
            if (bluetoothSocket != null) {
                bluetoothSocket.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
