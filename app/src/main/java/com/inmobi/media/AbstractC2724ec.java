package com.inmobi.media;

import android.content.Context;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.C0227Gf;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import java.io.File;
import java.util.concurrent.Semaphore;

/* JADX INFO: renamed from: com.inmobi.media.ec, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2724ec {
    public static void a(InterfaceC1907DjtfZs interfaceC1907DjtfZs) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC1907DjtfZs, "runnable");
        AbstractC1972bLdHgwGPDjt.m24308RSAaYb(L9.c, null, null, new C2621ac(interfaceC1907DjtfZs, null), 3, null);
    }

    public static Object a(gwGPDjtfZ gwgpdjtfz) {
        Semaphore semaphore;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gwgpdjtfz, "run");
        try {
            C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
            try {
                try {
                    semaphore = AbstractC2750fc.b;
                    semaphore.acquire();
                    gwgpdjtfz.invoke();
                } catch (Exception e) {
                    InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
                    AbstractC2619aa.a(new Q2(e));
                    semaphore = AbstractC2750fc.b;
                }
                semaphore.release();
                return C0227Gf.m17575EcrQTnpuWeUzy(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
            } catch (Throwable th) {
                AbstractC2750fc.b.release();
                throw th;
            }
        } catch (Throwable th2) {
            C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
            return C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th2));
        }
    }

    public static String a(Context context, long j) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        File file = new File(context.getFilesDir() + "/logging");
        if (!file.exists()) {
            file.mkdirs();
        }
        return context.getFilesDir() + "/logging/" + j + ".txt";
    }

    public static String a(Context context) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        return context.getFilesDir() + "/logging";
    }
}
