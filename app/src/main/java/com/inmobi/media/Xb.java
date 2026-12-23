package com.inmobi.media;

import android.util.Log;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Xb {
    public static byte a;

    public static final void a(byte b, String str, String str2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "tag");
        if (str2 == null) {
            return;
        }
        if (b == 1) {
            byte b2 = a;
            if (2 == b2 || 1 == b2 || 3 == b2) {
                Log.e("[InMobi]", str2);
                return;
            }
            return;
        }
        if (b != 2) {
            if (b == 3) {
                a(str, str2);
            }
        } else {
            byte b3 = a;
            if (2 == b3 || 3 == b3) {
                Log.d("[InMobi]", str2);
            }
        }
    }

    public static void a(String str, String str2) {
        if (str2.length() > 4000) {
            String strSubstring = str2.substring(0, Sdk.SDKError.Reason.VUNGLE_OIT_CREATION_ERROR_VALUE);
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(strSubstring, "substring(...)");
            Log.d(str, strSubstring);
            String strSubstring2 = str2.substring(Sdk.SDKError.Reason.VUNGLE_OIT_CREATION_ERROR_VALUE);
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(strSubstring2, "substring(...)");
            a(str, strSubstring2);
            return;
        }
        Log.d(str, str2);
    }
}
