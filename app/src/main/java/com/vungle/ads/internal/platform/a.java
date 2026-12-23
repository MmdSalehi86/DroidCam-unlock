package com.vungle.ads.internal.platform;

import android.content.Context;
import android.telephony.TelephonyManager;
import com.dev47apps.obsdroidcam.N;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    public static String a(Context context) {
        N.m18278jtfZsNJMlC(context, "context");
        Object systemService = context.getSystemService("phone");
        N.m18267RSAaYb(systemService, "null cannot be cast to non-null type android.telephony.TelephonyManager");
        return ((TelephonyManager) systemService).getNetworkOperatorName();
    }
}
