package com.inmobi.media;

import android.content.Context;
import com.dev47apps.obsdroidcam.AbstractC1274u2;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public abstract class G9 {
    public static final InterfaceC1049p2 a = AbstractC1274u2.m21561zyhKqkFVOX(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.ἅSᱸAỻÑ㳰a㲋êᘚã㣗æḥYὸÐ㖦b㗀ÓⶤL㯽dჵHᕕì
        @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
        public final Object invoke() {
            return com.inmobi.media.G9.b();
        }
    });
    public static final String b;

    static {
        String simpleName = G9.class.getSimpleName();
        b = simpleName;
        com.dev47apps.obsdroidcam.N.m18273ixm(simpleName);
    }

    public static String a() {
        Qa qa = (Qa) a.getValue();
        String string = null;
        if (qa != null) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("cip", "key");
            string = qa.a.getString("cip", null);
        }
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(b, "TAG");
        return string;
    }

    public static final Qa b() {
        Context context = AbstractC2757fj.a;
        if (context == null) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = Qa.b;
        return Pa.a(context, "inmobi_store");
    }

    public static void a(String str) {
        Qa qa = (Qa) a.getValue();
        if (qa != null) {
            ConcurrentHashMap concurrentHashMap = Qa.b;
            qa.a("cip", str, false);
            com.dev47apps.obsdroidcam.Ho ho = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        }
        com.dev47apps.obsdroidcam.N.m18273ixm(b);
    }
}
