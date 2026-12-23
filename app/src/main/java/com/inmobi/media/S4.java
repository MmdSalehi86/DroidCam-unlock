package com.inmobi.media;

import android.content.Context;
import com.dev47apps.obsdroidcam.AbstractC1274u2;
import com.dev47apps.obsdroidcam.AbstractC1779gwGPDjtfZ;
import com.dev47apps.obsdroidcam.AbstractC2183aYbLdHgw;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.inmobi.media.core.config.models.AdConfig;
import com.inmobi.media.core.config.models.SignalsConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes3.dex */
public final class S4 {
    public static final S4 a;
    public static final InterfaceC1049p2 b;
    public static LinkedList c;
    public static LinkedList d;
    public static byte[] e;
    public static String f;

    static {
        S4 s4 = new S4();
        a = s4;
        b = AbstractC1274u2.m21561zyhKqkFVOX(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.Zf
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return com.inmobi.media.S4.b();
            }
        });
        LinkedList linkedList = new LinkedList();
        c = linkedList;
        Object objClone = linkedList.clone();
        com.dev47apps.obsdroidcam.N.m18267RSAaYb(objClone, "null cannot be cast to non-null type java.util.LinkedList<com.inmobi.signals.contextualdata.EncryptedContextualData>");
        d = (LinkedList) objClone;
        P4 p4 = new P4();
        M4 m4 = new M4();
        C3027q4 c3027q4 = AbstractC2768g4.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(SignalsConfig.class, "clazz");
        C3027q4 c3027q5 = AbstractC2768g4.a;
        e = AbstractC2744f6.a(((SignalsConfig) c3027q5.a(SignalsConfig.class)).getKA());
        List<String> skipFields = c().getContextualData().getSkipFields();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(T4.j);
        arrayList.removeAll(skipFields);
        f = AbstractC2183aYbLdHgw.m25161x6428a58a(arrayList, ",", null, null, 0, null, null, 62, null);
        Context context = AbstractC2757fj.a;
        if (context != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("S4", "TAG");
            ConcurrentHashMap concurrentHashMap = Qa.b;
            Qa qaA = Pa.a(context, "c_data_store");
            Context context2 = AbstractC2757fj.a;
            int i = 1;
            if (context2 != null) {
                Qa qaA2 = Pa.a(context2, "c_data_store");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("akv", "key");
                i = qaA2.a.getInt("akv", 1);
            }
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(SignalsConfig.class, "clazz");
            if (((SignalsConfig) c3027q5.a(SignalsConfig.class)).getVAK() != i) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("S4", "TAG");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(SignalsConfig.class, "clazz");
                qaA.a("akv", ((SignalsConfig) c3027q5.a(SignalsConfig.class)).getVAK(), false);
                s4.f();
            }
        }
        AbstractC2768g4.a("ads", m4);
        AbstractC2768g4.a("signals", p4);
    }

    public static final K4 b() {
        return new K4(AbstractC3083s9.b());
    }

    public static AdConfig c() {
        C3027q4 c3027q4 = AbstractC2768g4.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(AdConfig.class, "clazz");
        return (AdConfig) AbstractC2768g4.a.a(AdConfig.class);
    }

    public static String d() {
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("S4", "TAG");
        if (f.length() == 0) {
            return "";
        }
        JSONArray jSONArray = new JSONArray();
        long jCurrentTimeMillis = System.currentTimeMillis() - (((long) c().getContextualData().getExpiryTime()) * 1000);
        LinkedList linkedList = d;
        ArrayList arrayList = new ArrayList();
        for (Object obj : linkedList) {
            if (((C2718e6) obj).b >= jCurrentTimeMillis) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj2 = arrayList.get(i);
            i++;
            jSONArray.put(com.dev47apps.obsdroidcam.Pk.m18515XoBRSAaYbLdH(((C2718e6) obj2).a).toString());
        }
        String string = jSONArray.toString();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string, "toString(...)");
        return string;
    }

    public static boolean e() {
        boolean z;
        AdConfig.ContextualDataConfig contextualData;
        Context context = AbstractC2757fj.a;
        if (context != null) {
            ConcurrentHashMap concurrentHashMap = Qa.b;
            Qa qaA = Pa.a(context, "c_data_store");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("isEnabled", "key");
            z = qaA.a.getBoolean("isEnabled", true);
        } else {
            z = true;
        }
        if (!z) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("S4", "TAG");
            return false;
        }
        AdConfig adConfigC = c();
        boolean z2 = ((adConfigC == null || (contextualData = adConfigC.getContextualData()) == null) ? 1 : contextualData.getMaxAdRecords()) > 0;
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("S4", "TAG");
        return z2;
    }

    public final void a(boolean z) {
        Context context = AbstractC2757fj.a;
        if (context != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("S4", "TAG");
            if (z != e()) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("S4", "TAG");
                ConcurrentHashMap concurrentHashMap = Qa.b;
                Qa.a(Pa.a(context, "c_data_store"), "isEnabled", z);
                if (z) {
                    return;
                }
                f();
            }
        }
    }

    public final void f() {
        synchronized (this) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("S4", "TAG");
            AbstractC1779gwGPDjtfZ.m23452EcrQTnpuWeUzy(null, new O4(null), 1, null);
            LinkedList linkedList = new LinkedList();
            c = linkedList;
            Object objClone = linkedList.clone();
            com.dev47apps.obsdroidcam.N.m18267RSAaYb(objClone, "null cannot be cast to non-null type java.util.LinkedList<com.inmobi.signals.contextualdata.EncryptedContextualData>");
            d = (LinkedList) objClone;
            com.dev47apps.obsdroidcam.Ho ho = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
    }

    public static final void a() {
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("S4", "TAG");
        long jCurrentTimeMillis = System.currentTimeMillis() - (((long) c().getContextualData().getExpiryTime()) * 1000);
        a(jCurrentTimeMillis, c().getContextualData().getMaxAdRecords());
        Object objClone = c.clone();
        com.dev47apps.obsdroidcam.N.m18267RSAaYb(objClone, "null cannot be cast to non-null type java.util.LinkedList<com.inmobi.signals.contextualdata.EncryptedContextualData>");
        d = (LinkedList) objClone;
        AbstractC1779gwGPDjtfZ.m23452EcrQTnpuWeUzy(null, new R4(jCurrentTimeMillis, null), 1, null);
    }

    public static void a(long j, int i) {
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("S4", "TAG");
        for (int size = c.size(); size > i; size--) {
            c.remove();
        }
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("S4", "TAG");
        Iterator it = c.iterator();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(next, "next(...)");
            if (((C2718e6) next).b >= j) {
                return;
            } else {
                it.remove();
            }
        }
    }
}
