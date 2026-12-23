package com.inmobi.media;

import android.content.Context;
import android.os.Process;
import com.dev47apps.obsdroidcam.AbstractC0399af;
import com.dev47apps.obsdroidcam.AbstractC2104HgwGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.C0217Fd;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.iab.omid.library.inmobi.processor.kw.SnuEYR;
import com.inmobi.media.C2938mj;
import com.inmobi.media.core.config.models.SignalsConfig;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.inmobi.media.mj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2938mj {
    public static String d;
    public static boolean e;
    public static long f;
    public static final Qa i;
    public static final M1 j;
    public static final M1 k;
    public static final /* synthetic */ com.dev47apps.obsdroidcam.R1[] b = {AbstractC0399af.m19664qkFVOXoBRSAaY(new C0217Fd(C2938mj.class, "sessionCnt", "getSessionCnt()I", 0)), AbstractC0399af.m19664qkFVOXoBRSAaY(new C0217Fd(C2938mj.class, "userRetention", "getUserRetention()I", 0))};
    public static final C2938mj a = new C2938mj();
    public static final String c = C2938mj.class.getSimpleName();
    public static final List g = AbstractC2104HgwGPDjtfZsNJMl.m24805RSAaYbLdHgwGP(0, 0, 0, 0);
    public static final AtomicBoolean h = new AtomicBoolean(false);

    static {
        Qa qaA;
        int i2 = -1;
        Context context = AbstractC2757fj.a;
        if (context != null) {
            ConcurrentHashMap concurrentHashMap = Qa.b;
            qaA = Pa.a(context, "session_pref_file");
        } else {
            qaA = null;
        }
        i = qaA;
        int i3 = 12;
        j = new M1(i2, new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.Nz
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return Integer.valueOf(C2938mj.a());
            }
        }, i3);
        k = new M1(i2, new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.Oz
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return Integer.valueOf(C2938mj.b());
            }
        }, i3);
    }

    public static boolean a(int i2) {
        C3027q4 c3027q4 = AbstractC2768g4.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(SignalsConfig.class, "clazz");
        return ((SignalsConfig) AbstractC2768g4.a.a(SignalsConfig.class)).getSession().getSigControlList().contains(Integer.valueOf(i2));
    }

    public static final int b() {
        a.getClass();
        Qa qa = i;
        if (qa == null) {
            return 0;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("u-ret", "key");
        return Math.min((int) ((jCurrentTimeMillis - qa.a.getLong("u-ret", jCurrentTimeMillis)) / 86400000), Integer.MAX_VALUE);
    }

    public static void c() {
        if (h.getAndSet(true)) {
            return;
        }
        if (AbstractC3223xj.a().getSessionEnabled()) {
            String string = UUID.randomUUID().toString();
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(string, SnuEYR.lVulKbyc);
            d = string;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(c, "TAG");
        }
        f = System.currentTimeMillis() - Process.getElapsedCpuTime();
        if (a(5)) {
            Qa qa = i;
            if (qa != null) {
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("cnt", "key");
                qa.a("cnt", Math.min(qa.a.getInt("cnt", 0) + 1, Integer.MAX_VALUE), false);
            }
            j.a();
        }
        if (a(6)) {
            Qa qa2 = i;
            if (qa2 != null) {
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("u-ret", "key");
                if (!qa2.a.contains("u-ret")) {
                    qa2.a("u-ret", System.currentTimeMillis(), false);
                }
            }
            k.a();
        }
    }

    public static final int a() {
        a.getClass();
        Qa qa = i;
        if (qa == null) {
            return 0;
        }
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("cnt", "key");
        return qa.a.getInt("cnt", 0);
    }

    public static void a(String str, Boolean bool) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "adtype");
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(str, "banner") && a(1)) {
            List list = g;
            list.set(0, Integer.valueOf(Math.min(((Number) list.get(0)).intValue() + 1, Integer.MAX_VALUE)));
        }
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(str, "int") && !com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(bool, Boolean.TRUE) && a(2)) {
            List list2 = g;
            list2.set(1, Integer.valueOf(Math.min(((Number) list2.get(1)).intValue() + 1, Integer.MAX_VALUE)));
        }
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(str, "native") && a(4)) {
            List list3 = g;
            list3.set(3, Integer.valueOf(Math.min(((Number) list3.get(3)).intValue() + 1, Integer.MAX_VALUE)));
        }
        if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(bool, Boolean.TRUE) && a(3)) {
            List list4 = g;
            list4.set(2, Integer.valueOf(Math.min(((Number) list4.get(2)).intValue() + 1, Integer.MAX_VALUE)));
        }
    }
}
