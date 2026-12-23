package com.inmobi.media;

import android.content.Context;
import com.google.android.gms.ads.interstitial.Yoo.NucPvexsjct;
import com.inmobi.media.core.config.models.Config;
import com.inmobi.media.core.config.models.SignalsConfig;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class P4 implements A4 {
    @Override // com.inmobi.media.A4
    public final void a(Config config) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(config, "config");
        synchronized (this) {
            try {
                S4 s4 = S4.a;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("S4", "access$getTAG$p(...)");
                S4 s5 = S4.a;
                C3027q4 c3027q4 = AbstractC2768g4.a;
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(SignalsConfig.class, "clazz");
                C3027q4 c3027q5 = AbstractC2768g4.a;
                S4.e = AbstractC2744f6.a(((SignalsConfig) c3027q5.a(SignalsConfig.class)).getKA());
                Context context = AbstractC2757fj.a;
                if (context != null) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("S4", NucPvexsjct.IHZuGVwoW);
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
                        s5.f();
                    }
                }
                com.dev47apps.obsdroidcam.Ho ho = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
