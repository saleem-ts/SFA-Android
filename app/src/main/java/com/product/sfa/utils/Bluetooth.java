package com.product.sfa.utils;

import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.content.Intent;
import android.widget.Toast;

public class Bluetooth extends Activity {

BluetoothAdapter bluetoothAdapter;
Context mContext;

    public Bluetooth(Context mContext) {
        this.mContext = mContext;
    }

    private void bluetoothSetting(){
        bluetoothAdapter = BluetoothAdapter.getDefaultAdapter();
        if(bluetoothAdapter == null){
            Toast.makeText(mContext,"This device does not support Bluetooth",Toast.LENGTH_SHORT).show();
        }else{

            if(!bluetoothAdapter.isEnabled()){
                Intent bluetoothIntent = new Intent(BluetoothAdapter.ACTION_REQUEST_ENABLE);
                startActivityForResult(bluetoothIntent,101);
            }else{
                //call print fn
            }

        }
    }


    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if(resultCode == RESULT_OK){
            //call print fn
        }
    }
}
