package com.inmobi.media;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import android.telephony.TelephonyManager;
import androidx.core.content.ContextCompat;

/* JADX INFO: loaded from: classes3.dex */
public abstract class G4 {
    public static final EnumC2702df a() {
        Context context = AbstractC2757fj.a;
        if (context == null) {
            return EnumC2702df.UNAVAILABLE;
        }
        try {
            Object systemService = context.getSystemService("connectivity");
            com.dev47apps.obsdroidcam.N.m18267RSAaYb(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                int type = activeNetworkInfo.getType();
                if (type != 0) {
                    if (type != 1) {
                        return EnumC2702df.SLOW;
                    }
                    Object systemService2 = context.getApplicationContext().getSystemService("wifi");
                    com.dev47apps.obsdroidcam.N.m18267RSAaYb(systemService2, "null cannot be cast to non-null type android.net.wifi.WifiManager");
                    int linkSpeed = ((WifiManager) systemService2).getConnectionInfo().getLinkSpeed();
                    if (linkSpeed >= 10) {
                        return EnumC2702df.FAST;
                    }
                    return linkSpeed >= 2 ? EnumC2702df.MEDIUM : EnumC2702df.SLOW;
                }
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
                if (ContextCompat.m4031zyhKqkFVOX(context, "android.permission.READ_PHONE_STATE") != 0) {
                    return EnumC2702df.UNAVAILABLE;
                }
                Object systemService3 = context.getSystemService("phone");
                com.dev47apps.obsdroidcam.N.m18267RSAaYb(systemService3, "null cannot be cast to non-null type android.telephony.TelephonyManager");
                int networkType = ((TelephonyManager) systemService3).getNetworkType();
                if (networkType == 1 || networkType == 2 || networkType == 4 || networkType == 7 || networkType == 11 || networkType == 16) {
                    return EnumC2702df.SLOW;
                }
                return (networkType == 18 || networkType == 20) ? EnumC2702df.FAST : EnumC2702df.MEDIUM;
            }
            return EnumC2702df.UNAVAILABLE;
        } catch (SecurityException unused) {
            return EnumC2702df.UNAVAILABLE;
        }
    }
}
