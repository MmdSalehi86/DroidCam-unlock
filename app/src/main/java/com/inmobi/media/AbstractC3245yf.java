package com.inmobi.media;

import android.content.Context;
import com.iab.omid.library.inmobi.Omid;

/* JADX INFO: renamed from: com.inmobi.media.yf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3245yf {
    public static final /* synthetic */ int a = 0;

    static {
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(AbstractC3245yf.class.getSimpleName(), "getSimpleName(...)");
    }

    public static boolean a(Context context) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "applicationContext");
        try {
            if (!Omid.isActive()) {
                Omid.activate(context);
            }
            return Omid.isActive();
        } catch (Throwable th) {
            th.getStackTrace();
            return false;
        }
    }
}
