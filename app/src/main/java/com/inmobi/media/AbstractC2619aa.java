package com.inmobi.media;

import android.content.Context;
import androidx.media3.exoplayer.source.usT.xcsxTCsNzokgj;
import com.dev47apps.obsdroidcam.AbstractC1274u2;
import com.dev47apps.obsdroidcam.AbstractC2104HgwGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.inmobi.media.AbstractC2619aa;
import com.inmobi.media.core.config.models.CrashConfig;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.aa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2619aa {
    public static final InterfaceC1049p2 a = AbstractC1274u2.m21561zyhKqkFVOX(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.st
        @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
        public final Object invoke() {
            return AbstractC2619aa.b();
        }
    });
    public static final Z9 b;
    public static final C5 c;
    public static final Xa d;

    public static CrashConfig a() {
        C3027q4 c3027q4 = AbstractC2768g4.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(CrashConfig.class, "clazz");
        return (CrashConfig) AbstractC2768g4.a.a(CrashConfig.class);
    }

    public static final Y9 b() {
        return new Y9(AbstractC3083s9.b());
    }

    public static void c() {
        Qa qaA;
        if (a().getCrashConfig().getReportSessionInfo() && (qaA = AbstractC2697da.a()) != null) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("s-cnt", "key");
            qaA.a("s-cnt", qaA.a.getInt("s-cnt", 0) + 1, false);
        }
        C5 c5 = c;
        if (c5 != null) {
            Iterator it = c5.c.iterator();
            while (it.hasNext()) {
                ((B5) it.next()).a();
            }
        }
        Xa xa = d;
        xa.getClass();
        Hl.a(new Ua(xa, null));
        ((Kc) AbstractC2757fj.e.getValue()).a(new int[]{2, 1, ModuleDescriptor.MODULE_VERSION, 150, 151}, xa.d);
        C3027q4 c3027q4 = AbstractC2768g4.a;
        AbstractC2768g4.a("crashReporting", b);
    }

    static {
        long jCurrentTimeMillis = System.currentTimeMillis();
        b = new Z9();
        d = new Xa(a());
        Context context = AbstractC2757fj.a;
        if (context != null) {
            c = new C5(context, a(), (Kc) AbstractC2757fj.e.getValue());
        }
        boolean reportSessionInfo = a().getCrashConfig().getReportSessionInfo();
        String str = xcsxTCsNzokgj.FimOI;
        if (reportSessionInfo) {
            C2692d5 c2692d5 = C2692d5.d;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2692d5, str);
            Qa qaA = AbstractC2697da.a();
            if (qaA != null) {
                qaA.a(c2692d5.a, jCurrentTimeMillis, true);
            }
            Qa qaA2 = AbstractC2697da.a();
            if (qaA2 != null) {
                ConcurrentHashMap concurrentHashMap = Qa.b;
                qaA2.a("s-cnt", 0, false);
            }
        }
        if (AbstractC3167vf.a.getCrashConfig().getReportOOMInfo()) {
            for (AbstractC2743f5 abstractC2743f5 : AbstractC2104HgwGPDjtfZsNJMl.m24806qkFVOXoB(C2717e5.d, C2666c5.d)) {
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(abstractC2743f5, str);
                Qa qaA3 = AbstractC2697da.a();
                if (qaA3 != null) {
                    qaA3.a(abstractC2743f5.a, jCurrentTimeMillis, true);
                }
            }
        }
    }

    public static void a(Q2 q2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(q2, "event");
        Xa xa = d;
        xa.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(q2, "incident");
        if (xa.a.getCatchConfig().getEnabled() && xa.c.b.a()) {
            Hl.a(new Ta(xa, q2, null));
        }
    }

    public static void a(JSONObject jSONObject, boolean z, long j) throws JSONException {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jSONObject, "payload");
        if (a().getCrashConfig().getReportSessionInfo() && z) {
            C2692d5 c2692d5 = C2692d5.d;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2692d5, "crashType");
            Qa qaA = AbstractC2697da.a();
            long j2 = 0;
            if (qaA != null) {
                String str = c2692d5.a;
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "key");
                long j3 = qaA.a.getLong(str, 0L);
                String str2 = c2692d5.b;
                if (j3 == 0) {
                    qaA.a(str2, j, true);
                } else {
                    qaA.a(str2, j - j3, true);
                }
            }
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2692d5, "crashType");
            Qa qaA2 = AbstractC2697da.a();
            if (qaA2 != null) {
                String str3 = c2692d5.b;
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str3, "key");
                j2 = qaA2.a.getLong(str3, 0L);
            }
            jSONObject.put("crashFreeSessionLength", j2);
            Qa qaA3 = AbstractC2697da.a();
            int i = 0;
            if (qaA3 != null) {
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("s-cnt", "key");
                i = qaA3.a.getInt("s-cnt", 0);
            }
            jSONObject.put("crashFreeSessionCount", i);
        }
    }
}
