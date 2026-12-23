package com.vungle.ads.internal.util;

import android.util.Log;
import com.dev47apps.obsdroidcam.N;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.inmobi.ads.listeners.MDga.pMSxj;

/* JADX INFO: loaded from: classes3.dex */
public abstract class t {
    public static void a(String str) {
        N.m18278jtfZsNJMlC("VungleWebClient", "tag");
        N.m18278jtfZsNJMlC(str, "message");
        if (u.a) {
            N.m18278jtfZsNJMlC(str, "<this>");
            Log.i("VungleWebClient", u.b.m19756ixm(str, "xxx.xxx.xxx.xxx"));
        }
    }

    public static void b(String str, String str2) {
        N.m18278jtfZsNJMlC(str, "tag");
        N.m18278jtfZsNJMlC(str2, "message");
        if (u.a) {
            N.m18278jtfZsNJMlC(str2, "<this>");
            Log.e(str, u.b.m19756ixm(str2, "xxx.xxx.xxx.xxx"));
        }
    }

    public static void c(String str, String str2) {
        N.m18278jtfZsNJMlC(str, "tag");
        N.m18278jtfZsNJMlC(str2, "message");
        if (u.a) {
            N.m18278jtfZsNJMlC(str2, pMSxj.LtLTCgsaOF);
            Log.w(str, u.b.m19756ixm(str2, "xxx.xxx.xxx.xxx"));
        }
    }

    public static int a(String str, String str2) {
        N.m18278jtfZsNJMlC(str, "tag");
        N.m18278jtfZsNJMlC(str2, "message");
        if (!u.a) {
            return -1;
        }
        N.m18278jtfZsNJMlC(str2, "<this>");
        return Log.d(str, u.b.m19756ixm(str2, "xxx.xxx.xxx.xxx"));
    }

    public static void a(String str, String str2, Throwable th) {
        N.m18278jtfZsNJMlC(str, "tag");
        N.m18278jtfZsNJMlC(str2, "message");
        N.m18278jtfZsNJMlC(th, "throwable");
        if (u.a) {
            StringBuilder sb = new StringBuilder();
            N.m18278jtfZsNJMlC(str2, "<this>");
            sb.append(u.b.m19756ixm(str2, "xxx.xxx.xxx.xxx"));
            sb.append("; error: ");
            sb.append(th.getLocalizedMessage());
            Log.e(str, sb.toString());
        }
    }

    public static void a(String str, gwGPDjtfZ gwgpdjtfz) {
        N.m18278jtfZsNJMlC(str, "tag");
        N.m18278jtfZsNJMlC(gwgpdjtfz, "message");
        if (u.a) {
            String str2 = (String) gwgpdjtfz.invoke();
            N.m18278jtfZsNJMlC(str2, "<this>");
            Log.w(str, u.b.m19756ixm(str2, "xxx.xxx.xxx.xxx"));
        }
    }
}
