package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1274u2;
import com.dev47apps.obsdroidcam.AbstractC1393wn;
import com.dev47apps.obsdroidcam.AbstractC1779gwGPDjtfZ;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.AbstractC2145VOXoBRSAa;
import com.dev47apps.obsdroidcam.AbstractC2290oBRSAaYb;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.inmobi.media.AbstractC3158v6;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.v6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3158v6 {
    public static final InterfaceC1049p2 a = AbstractC1274u2.m21561zyhKqkFVOX(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.MC
        @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
        public final Object invoke() {
            return AbstractC3158v6.a();
        }
    });

    public static final InterfaceC2206gwGPDjtfZsNJM a() {
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("v6", "TAG");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("v6", "name");
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new M9("v6", false));
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        return AbstractC2145VOXoBRSAa.m25059zyhKqkFVOX(AbstractC2290oBRSAaYb.m25459EcrQTnpuWeUzy(executorServiceNewSingleThreadExecutor));
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0090  */
    public static void a(C2925m6 c2925m6, String str, int i, int i2, long j, Zk zk, C3106t6 c3106t6, boolean z) {
        long jPow;
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY("v6", "TAG");
        if (AbstractC2753ff.a() != null || !AbstractC2757fj.d.get()) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("v6", "TAG");
            c3106t6.getClass();
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2925m6, "eventPayload");
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(c3106t6.e, "TAG");
            AbstractC1779gwGPDjtfZ.m23452EcrQTnpuWeUzy(null, new C3003p6(c2925m6, false, c3106t6, null), 1, null);
            c3106t6.a(System.currentTimeMillis());
            if (c3106t6.d != null) {
                ArrayList arrayList = c2925m6.a;
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(arrayList, "eventIds");
                Integer num = Ak.c;
                if (num != null && arrayList.contains(Integer.valueOf(num.intValue()))) {
                    Ak.c = null;
                }
            }
            c3106t6.f.set(false);
            return;
        }
        if (str != null) {
            String str2 = c2925m6.b;
            int i3 = i - i2;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "url");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "payload");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "url");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "url");
            HashMap mapM19185qkFVOXoBRSAaY = com.dev47apps.obsdroidcam.V4.m19185qkFVOXoBRSAaY(AbstractC1393wn.m21734zyhKqkFVOX("payload", str2));
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(mapM19185qkFVOXoBRSAaY, "<this>");
            JSONObject jSONObjectB = AbstractC2719e7.b();
            if (jSONObjectB != null) {
                String string = jSONObjectB.toString();
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string, "toString(...)");
                mapM19185qkFVOXoBRSAaY.put("consentObject", string);
            }
            Ze ze = new Ze(str, i3 > 0 ? com.dev47apps.obsdroidcam.U4.m18934ixm(AbstractC1393wn.m21734zyhKqkFVOX("X-im-retry-count", String.valueOf(i3))) : null, null, new C2771g7(mapM19185qkFVOXoBRSAaY, 0), null, 52);
            if (z) {
                if (i2 != i) {
                    jPow = ((long) Math.pow(2.0d, i3)) * j;
                } else {
                    jPow = 0;
                }
            } else if (i2 != i) {
                jPow = j;
            } else {
                jPow = 0;
            }
            AbstractC1972bLdHgwGPDjt.m24308RSAaYb((InterfaceC2206gwGPDjtfZsNJM) a.getValue(), null, null, new C3132u6(jPow, ze, i2, c2925m6, str, i, j, zk, c3106t6, z, null), 3, null);
        }
    }
}
