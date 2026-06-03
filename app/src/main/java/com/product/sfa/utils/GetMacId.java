package com.product.sfa.utils;

import java.net.NetworkInterface;
import java.util.Collections;
import java.util.List;

public class GetMacId {

    public static String getMacAddress() {

        String mac = "";

        try {
            // get all the interfaces
            List<NetworkInterface> all = Collections.list(NetworkInterface.getNetworkInterfaces());
            //find network interface wlan0
            for (NetworkInterface networkInterface : all) {
                if (!networkInterface.getName().equalsIgnoreCase("wlan0")) continue;
                //get the hardware address (MAC) of the interface
                byte[] macBytes = networkInterface.getHardwareAddress();
                if (macBytes == null) {
                    mac = "";
                }


                StringBuilder res1 = new StringBuilder();
                if (macBytes != null) {
                    for (byte b : macBytes) {
                        //gets the last byte of b
                        res1.append(Integer.toHexString(b & 0xFF)).append(":");
                    }
                }

                if (res1.length() > 0) {
                    res1.deleteCharAt(res1.length() - 1);
                }

                mac = res1.toString();
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return mac;
    }

    public static String returnCompleteMacId(String macid) {
        String[] tempMacID = macid.split(":");
        StringBuilder finalMacID = new StringBuilder();
        for (String aTempMacID : tempMacID) {
            if (aTempMacID.length() < 2) {
                for (int j = aTempMacID.length(); j < 2; j++) {
                    finalMacID.append("0");
                }
            }
            finalMacID.append(aTempMacID);
            finalMacID.append(":");
        }
        if (finalMacID.toString().endsWith(":")) {
            finalMacID = new StringBuilder(finalMacID.substring(0, finalMacID.length() - 1));
        }
        return finalMacID.toString();
    }

}
