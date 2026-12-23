package com.inmobi.media;

import android.content.Context;
import com.google.android.gms.ads.mediation.customevent.BrR.MQgzfL;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class Qg {
    public final Qa a;

    public Qg(Context context, String str) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "sharePrefFile");
        ConcurrentHashMap concurrentHashMap = Qa.b;
        this.a = Pa.a(context, str);
    }

    public final String a(String str) {
        String str2 = MQgzfL.drxuiUKBpY;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, str2);
        Qa qa = this.a;
        qa.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, str2);
        return qa.a.getString(str, null);
    }
}
