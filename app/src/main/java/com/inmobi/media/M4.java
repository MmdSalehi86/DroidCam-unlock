package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC2183aYbLdHgw;
import com.inmobi.media.core.config.models.Config;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class M4 implements A4 {
    @Override // com.inmobi.media.A4
    public final void a(Config config) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(config, "config");
        synchronized (this) {
            try {
                S4 s4 = S4.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("S4", "access$getTAG$p(...)");
                S4 s5 = S4.a;
                String str = S4.f;
                List<String> skipFields = S4.c().getContextualData().getSkipFields();
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(T4.j);
                arrayList.removeAll(skipFields);
                String strM25161x6428a58a = AbstractC2183aYbLdHgw.m25161x6428a58a(arrayList, ",", null, null, 0, null, null, 62, null);
                S4.f = strM25161x6428a58a;
                if (!com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(strM25161x6428a58a, str)) {
                    s5.f();
                }
                S4.a();
                com.dev47apps.obsdroidcam.Ho ho = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
