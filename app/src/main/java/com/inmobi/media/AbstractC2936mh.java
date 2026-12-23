package com.inmobi.media;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import com.android.billingclient.api.BillingClient;
import com.dev47apps.obsdroidcam.AbstractC1274u2;
import com.dev47apps.obsdroidcam.AbstractC2183aYbLdHgw;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.inmobi.media.AbstractC2936mh;
import com.inmobi.media.C2962nh;
import com.inmobi.media.core.config.models.SignalsConfig;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.mh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2936mh {
    public static String a;
    public static Ah b;
    public static int c;
    public static final InterfaceC1049p2 d = AbstractC1274u2.m21561zyhKqkFVOX(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.Mz
        @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
        public final Object invoke() {
            return Boolean.valueOf(AbstractC2936mh.c());
        }
    });

    public static void a() {
        Qa qaA;
        Context context = AbstractC2757fj.a;
        String string = null;
        if (context != null) {
            ConcurrentHashMap concurrentHashMap = Qa.b;
            qaA = Pa.a(context, "purchase_store");
        } else {
            qaA = null;
        }
        if (qaA != null) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("purchase_pref", "key");
            string = qaA.a.getString("purchase_pref", null);
        }
        if (string != null) {
            a = string;
        }
    }

    public static void b() {
        try {
            Context context = AbstractC2757fj.a;
            if (context == null) {
                return;
            }
            C3027q4 c3027q4 = AbstractC2768g4.a;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(SignalsConfig.class, "clazz");
            if (((SignalsConfig) AbstractC2768g4.a.a(SignalsConfig.class)).getPurchases().getInapp()) {
                a();
                if (a(context)) {
                    c = 1;
                    Ah ah = new Ah();
                    b = ah;
                    ah.a(context, new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.Lz
                        @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
                        public final Object invoke(Object obj) {
                            return AbstractC2936mh.a((C2962nh) obj);
                        }
                    });
                }
            }
        } catch (Exception e) {
            InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
            AbstractC2619aa.a(new Q2(e));
            e.getMessage();
        }
    }

    public static final boolean c() {
        return true;
    }

    public static final com.dev47apps.obsdroidcam.Ho a(C2962nh c2962nh) throws JSONException {
        Qa qaA;
        c = 2;
        if (c2962nh == null) {
            Ah ah = b;
            if (ah != null) {
                ah.a = null;
                BillingClient billingClient = ah.b;
                if (billingClient != null) {
                    billingClient.mo16141ixm();
                }
            }
            b = null;
            return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        c2962nh.toString();
        JSONObject jSONObject = new JSONObject();
        int i = c2962nh.a;
        if (i > 0) {
            jSONObject.put("p", i);
        }
        int i2 = c2962nh.b;
        if (i2 > 0) {
            jSONObject.put("s", i2);
        }
        String string = jSONObject.length() == 0 ? null : jSONObject.toString();
        if (string != null) {
            a = string;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(string, "nipMapJSON");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(string, "nipMapJSON");
            Context context = AbstractC2757fj.a;
            if (context != null) {
                ConcurrentHashMap concurrentHashMap = Qa.b;
                qaA = Pa.a(context, "purchase_store");
            } else {
                qaA = null;
            }
            if (qaA != null) {
                ConcurrentHashMap concurrentHashMap2 = Qa.b;
                qaA.a("purchase_pref", string, false);
            }
        }
        Ah ah2 = b;
        if (ah2 != null) {
            ah2.a = null;
            BillingClient billingClient2 = ah2.b;
            if (billingClient2 != null) {
                billingClient2.mo16141ixm();
            }
        }
        b = null;
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public static boolean b(Context context) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(applicationInfo, "getApplicationInfo(...)");
            Bundle bundle = applicationInfo.metaData;
            String string = bundle != null ? bundle.getString("com.google.android.play.billingclient.version") : null;
            C3027q4 c3027q4 = AbstractC2768g4.a;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(SignalsConfig.class, "clazz");
            boolean zM25144lCixm = AbstractC2183aYbLdHgw.m25144lCixm(((SignalsConfig) AbstractC2768g4.a.a(SignalsConfig.class)).getPurchases().getVersionList(), string);
            if (!zM25144lCixm) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (string == null) {
                    string = "";
                }
                linkedHashMap.put("trigger", string);
                C3172vk c3172vk = C3172vk.a;
                C3172vk.b("BillingClientNotCompatible", linkedHashMap, EnumC3276zk.SDK);
            }
            return zM25144lCixm;
        } catch (Exception e) {
            InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
            AbstractC2619aa.a(new Q2(e));
            e.getMessage();
            return false;
        }
    }

    public static boolean a(Context context) {
        short s;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        F5.a.getClass();
        if (!F5.x()) {
            return false;
        }
        if (!((Boolean) d.getValue()).booleanValue()) {
            AbstractC3091sh.a(new C3014ph((short) 2230));
            return false;
        }
        if (!b(context)) {
            return false;
        }
        int i = c;
        if (i != 1 && i != 2) {
            return true;
        }
        if (i != 1) {
            s = i != 2 ? (short) 0 : (short) 2232;
        } else {
            s = 2231;
        }
        AbstractC3091sh.a(new C3014ph(s));
        return false;
    }
}
