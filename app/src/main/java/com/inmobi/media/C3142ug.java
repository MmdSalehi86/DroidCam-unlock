package com.inmobi.media;

import androidx.coordinatorlayout.vvWU.tyUi;
import com.applovin.sdk.AppLovinMediationProvider;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.AbstractC2104HgwGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.vungle.ads.internal.util.fsu.Rmgpdv;
import java.lang.ref.WeakReference;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.ug, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3142ug implements InterfaceC3168vg {
    public final InterfaceC3064rg a;
    public final Hi b;
    public final String c;
    public final AtomicBoolean d;

    public C3142ug(InterfaceC3064rg interfaceC3064rg, Hi hi) {
        this.a = interfaceC3064rg;
        this.b = hi;
        String string = UUID.randomUUID().toString();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string, "toString(...)");
        this.c = string;
        this.d = new AtomicBoolean(false);
        N8 n8 = C2883kg.b;
        if (n8 != null) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(string, "id");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(this, "listener");
            n8.b.put(string, new WeakReference(this));
            Iterator it = n8.b.entrySet().iterator();
            while (it.hasNext()) {
                Object next = it.next();
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(next, "next(...)");
                if (((WeakReference) ((Map.Entry) next).getValue()).get() == null) {
                    it.remove();
                }
            }
        }
        C3209x5 c3209x5 = C2883kg.c;
        if (c3209x5 != null) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(string, "id");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(this, "listener");
            c3209x5.b.put(string, new WeakReference(this));
            Iterator it2 = c3209x5.b.entrySet().iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(next2, "next(...)");
                if (((WeakReference) ((Map.Entry) next2).getValue()).get() == null) {
                    it2.remove();
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(String str, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        C3116tg c3116tg;
        Iterator it;
        if (abstractC1771ixm instanceof C3116tg) {
            c3116tg = (C3116tg) abstractC1771ixm;
            int i = c3116tg.d;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c3116tg.d = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c3116tg = new C3116tg(this, abstractC1771ixm);
            }
        } else {
            c3116tg = new C3116tg(this, abstractC1771ixm);
        }
        Object obj = c3116tg.b;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = c3116tg.d;
        try {
            if (i2 == 0) {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
                it = a(str).iterator();
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = c3116tg.a;
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            }
            while (it.hasNext()) {
                C2806hg c2806hg = (C2806hg) it.next();
                b(c2806hg.e);
                c3116tg.a = it;
                c3116tg.d = 1;
                if (a(c2806hg, c3116tg) == objM18390jtfZsNJMlC) {
                    return objM18390jtfZsNJMlC;
                }
            }
        } catch (NoClassDefFoundError e) {
            a(this, (short) 2245);
            e.getMessage();
            InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
            AbstractC2619aa.a(new Q2(e));
        } catch (JSONException e2) {
            a(this, (short) 2243);
            InterfaceC3064rg interfaceC3064rg = this.a;
            if (interfaceC3064rg != null) {
                EnumC2796h6[] enumC2796h6Arr = EnumC2796h6.a;
                ((C3118ti) interfaceC3064rg).a("", -104, "Ping JSON is invalid", System.currentTimeMillis(), 0);
            }
            e2.getMessage();
        } catch (Exception e3) {
            a(this, (short) 2244);
            e3.getMessage();
            InterfaceC1049p2 interfaceC1049p3 = AbstractC2619aa.a;
            AbstractC3109t9.a(e3);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public final void b(String str) {
        Hi hi = this.b;
        if (hi != null) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "priority");
            Map mapA = hi.a();
            mapA.put("trigger", str);
            AbstractC3272zg.a("PingStarted", mapA);
        }
    }

    public static Object a(C2806hg c2806hg, C3116tg c3116tg) throws Throwable {
        Objects.toString(c2806hg);
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(c2806hg.e, "high")) {
            N8 n8 = C2883kg.b;
            if (n8 != null) {
                Object objB = n8.b(c2806hg, c3116tg);
                if (objB != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                    objB = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                }
                return objB == com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC() ? objB : com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
        } else {
            C3209x5 c3209x5 = C2883kg.c;
            if (c3209x5 != null) {
                Object objA = c3209x5.a(c2806hg, c3116tg);
                if (objA != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                    objA = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                }
                return objA == com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC() ? objA : com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List a(String str) {
        JSONArray jSONArray = new JSONArray(str);
        if (jSONArray.length() == 0) {
            a(this, (short) 2253);
            InterfaceC3064rg interfaceC3064rg = this.a;
            if (interfaceC3064rg != null) {
                EnumC2796h6[] enumC2796h6Arr = EnumC2796h6.a;
                ((C3118ti) interfaceC3064rg).a("", -105, "Ping array is empty", System.currentTimeMillis(), 0);
            }
            return AbstractC2104HgwGPDjtfZsNJMl.m24801fZsNJMl();
        }
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
            Object c2806hg = null;
            if (jSONObjectOptJSONObject == null) {
                a(this, (short) 2254);
            } else {
                String strOptString = jSONObjectOptJSONObject.optString("id");
                if (strOptString != null && !com.dev47apps.obsdroidcam.Pk.m18528zyhK(strOptString)) {
                    String strOptString2 = jSONObjectOptJSONObject.optString("url");
                    if (a(strOptString, strOptString2)) {
                        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("headers");
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        if (jSONObjectOptJSONObject2 != null) {
                            Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                linkedHashMap.put(next, jSONObjectOptJSONObject2.optString(next, ""));
                            }
                        }
                        boolean zOptBoolean = jSONObjectOptJSONObject.optBoolean("allowRedirects", true);
                        String strOptString3 = jSONObjectOptJSONObject.optString("priority", "normal");
                        boolean zOptBoolean2 = jSONObjectOptJSONObject.optBoolean("ackRequired", false);
                        com.dev47apps.obsdroidcam.N.m18273ixm(strOptString2);
                        String str2 = strOptString3 == null ? "normal" : strOptString3;
                        String str3 = this.c;
                        Hi hi = this.b;
                        c2806hg = new C2806hg(strOptString2, strOptString, linkedHashMap, zOptBoolean, str2, zOptBoolean2, 0, str3, System.currentTimeMillis(), null, hi != null ? hi.a : null);
                    }
                } else {
                    com.dev47apps.obsdroidcam.N.m18273ixm(strOptString);
                    a(this, (short) 2255);
                    InterfaceC3064rg interfaceC3064rg2 = this.a;
                    if (interfaceC3064rg2 != null) {
                        EnumC2796h6[] enumC2796h6Arr2 = EnumC2796h6.a;
                        ((C3118ti) interfaceC3064rg2).a(strOptString, -101, "Ping ID is missing", System.currentTimeMillis(), 0);
                    }
                }
            }
            if (c2806hg != null) {
                arrayList.add(c2806hg);
            }
        }
        return arrayList;
    }

    public final boolean a(String str, String str2) {
        String host;
        if (str2 != null && !com.dev47apps.obsdroidcam.Pk.m18528zyhK(str2)) {
            try {
                URI uri = new URI(str2);
                if ((com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(uri.getScheme(), "http") || com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(uri.getScheme(), "https")) && (host = uri.getHost()) != null && !com.dev47apps.obsdroidcam.Pk.m18528zyhK(host)) {
                    return true;
                }
            } catch (Exception unused) {
            }
            a(this, (short) 2256);
            InterfaceC3064rg interfaceC3064rg = this.a;
            if (interfaceC3064rg != null) {
                EnumC2796h6[] enumC2796h6Arr = EnumC2796h6.a;
                ((C3118ti) interfaceC3064rg).a(str, -102, "Ping url is invalid", System.currentTimeMillis(), 0);
            }
            return false;
        }
        a(this, (short) 2252);
        InterfaceC3064rg interfaceC3064rg2 = this.a;
        if (interfaceC3064rg2 != null) {
            EnumC2796h6[] enumC2796h6Arr2 = EnumC2796h6.a;
            ((C3118ti) interfaceC3064rg2).a(str, -103, "Ping URL is missing", System.currentTimeMillis(), 0);
        }
        return false;
    }

    public final void a(C2806hg c2806hg, int i, long j) {
        InterfaceC3064rg interfaceC3064rg;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2806hg, "ping");
        if (this.d.get()) {
            return;
        }
        String str = c2806hg.a;
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("high", c2806hg.e) && c2806hg.f && (interfaceC3064rg = this.a) != null) {
            ((C3118ti) interfaceC3064rg).a(c2806hg.b, i, null, j, c2806hg.g);
        }
        String str2 = c2806hg.e;
        long jCurrentTimeMillis = System.currentTimeMillis() - c2806hg.i;
        Hi hi = this.b;
        if (hi != null) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "priority");
            Map mapA = hi.a();
            mapA.put(Rmgpdv.Dmm, str2);
            mapA.put("latency", Long.valueOf(jCurrentTimeMillis));
            AbstractC3272zg.a("PingSuccess", mapA);
        }
    }

    public final void a(C2806hg c2806hg, int i, String str, int i2, long j) {
        InterfaceC3064rg interfaceC3064rg;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2806hg, "ping");
        if (this.d.get()) {
            return;
        }
        String str2 = c2806hg.a;
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("high", c2806hg.e) && c2806hg.f && c2806hg.g < 1 && (interfaceC3064rg = this.a) != null) {
            ((C3118ti) interfaceC3064rg).a(c2806hg.b, i, str, j, c2806hg.g);
        }
        String str3 = c2806hg.e;
        Hi hi = this.b;
        if (hi != null) {
            if (str3 == null) {
                str3 = AppLovinMediationProvider.UNKNOWN;
            }
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str3, "priority");
            Map mapA = hi.a();
            mapA.put("errorCode", (short) 2247);
            mapA.put("trigger", str3);
            mapA.put("retryCount", String.valueOf(i2));
            AbstractC3272zg.a("PingFailed", mapA);
        }
    }

    public static void a(C3142ug c3142ug, short s) {
        Hi hi = c3142ug.b;
        if (hi != null) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(AppLovinMediationProvider.UNKNOWN, "priority");
            Map mapA = hi.a();
            mapA.put("errorCode", Short.valueOf(s));
            mapA.put("trigger", AppLovinMediationProvider.UNKNOWN);
            mapA.put(tyUi.DyL, String.valueOf(0));
            AbstractC3272zg.a("PingFailed", mapA);
        }
    }
}
