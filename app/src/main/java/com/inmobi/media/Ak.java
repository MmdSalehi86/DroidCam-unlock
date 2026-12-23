package com.inmobi.media;

import android.content.Context;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Ak {
    public static final Qa a;
    public static int b;
    public static Integer c;

    static {
        Qa qaA;
        Context context = AbstractC2757fj.a;
        if (context != null) {
            ConcurrentHashMap concurrentHashMap = Qa.b;
            qaA = Pa.a(context, "imtelemetrydboverflow");
        } else {
            qaA = null;
        }
        a = qaA;
        b = -1;
    }

    public static int a() {
        if (b == -1) {
            Qa qa = a;
            int i = 0;
            if (qa != null) {
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("count", "key");
                i = qa.a.getInt("count", 0);
            }
            b = i;
        }
        return b;
    }
}
