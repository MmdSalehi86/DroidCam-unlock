package com.inmobi.media;

import android.content.Context;
import com.dev47apps.obsdroidcam.AbstractC2183aYbLdHgw;
import com.inmobi.media.core.config.models.RootConfig;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class F8 {
    public static String a;

    static {
        String simpleName = F8.class.getSimpleName();
        a(G9.a());
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(simpleName, "TAG");
        G9.a();
    }

    public static String a() {
        boolean zBooleanValue;
        Boolean bool = AbstractC2884kh.b;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            Context context = AbstractC2757fj.a;
            if (context != null) {
                ConcurrentHashMap concurrentHashMap = Qa.b;
                Qa qaA = Pa.a(context, "user_info_store");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("user_age_restricted", "key");
                AbstractC2884kh.b = Boolean.valueOf(qaA.a.getBoolean("user_age_restricted", false));
            }
            Boolean bool2 = AbstractC2884kh.b;
            zBooleanValue = bool2 != null ? bool2.booleanValue() : false;
        }
        if (zBooleanValue) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("F8", "TAG");
            return null;
        }
        C3027q4 c3027q4 = AbstractC2768g4.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(RootConfig.class, "clazz");
        C3027q4 c3027q5 = AbstractC2768g4.a;
        if (AbstractC2183aYbLdHgw.m25144lCixm(((RootConfig) c3027q5.a(RootConfig.class)).getIPAddrTPSupport(), AbstractC2783gj.b)) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("F8", "TAG");
            return a;
        }
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("F8", "TAG");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(RootConfig.class, "clazz");
        Objects.toString(((RootConfig) c3027q5.a(RootConfig.class)).getIPAddrTPSupport());
        return null;
    }

    public static void a(String str) {
        boolean zBooleanValue;
        Boolean bool = AbstractC2884kh.b;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            Context context = AbstractC2757fj.a;
            if (context != null) {
                ConcurrentHashMap concurrentHashMap = Qa.b;
                Qa qaA = Pa.a(context, "user_info_store");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("user_age_restricted", "key");
                AbstractC2884kh.b = Boolean.valueOf(qaA.a.getBoolean("user_age_restricted", false));
            }
            Boolean bool2 = AbstractC2884kh.b;
            zBooleanValue = bool2 != null ? bool2.booleanValue() : false;
        }
        if (!zBooleanValue) {
            a = str;
            G9.a(str);
        } else {
            a = null;
            G9.a(null);
        }
    }
}
