package com.inmobi.media;

import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Pa {
    public static String a(String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "fileKey");
        return "com.im.keyValueStore." + str;
    }

    public static Qa a(Context context, String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "fileKey");
        String strA = a(str);
        ConcurrentHashMap concurrentHashMap = Qa.b;
        Qa qa = (Qa) concurrentHashMap.get(strA);
        if (qa == null) {
            qa = new Qa(context, strA);
            Qa qa2 = (Qa) concurrentHashMap.putIfAbsent(strA, qa);
            if (qa2 != null) {
                return qa2;
            }
        }
        return qa;
    }
}
