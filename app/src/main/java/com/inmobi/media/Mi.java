package com.inmobi.media;

import androidx.emoji2.fD.IlwauBJaofeFM;
import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.media.core.config.models.AdConfig;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Mi extends AbstractC3229y implements Bj, InterfaceC2763g {
    public final Sc b;
    public final C3203x c;
    public final PublisherCallbacks d;
    public final Ej e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Mi(Sc sc, C3203x c3203x, PublisherCallbacks publisherCallbacks, Ej ej) {
        super(c3203x);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(sc, "adUnit");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3203x, "adComponent");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(publisherCallbacks, "publisherCallbacks");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(ej, "stateMachine");
        this.b = sc;
        this.c = c3203x;
        this.d = publisherCallbacks;
        this.e = ej;
    }

    @Override // com.inmobi.media.Bj
    public final void a() {
        InterfaceC3213x9 interfaceC3213x9L = l();
        if (interfaceC3213x9L != null) {
            ((C3239y9) interfaceC3213x9L).a("AUM-RenderedState", "Initialize Called");
        }
    }

    @Override // com.inmobi.media.Bj
    public final void c() {
    }

    @Override // com.inmobi.media.InterfaceC2763g
    public final void j() {
        InterfaceC3213x9 interfaceC3213x9L = l();
        if (interfaceC3213x9L != null) {
            ((C3239y9) interfaceC3213x9L).a("AUM-RenderedState", "onDestroy");
        }
        this.e.a(new C3261z5(this.b, null, this.c), this);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x005c  */
    public final boolean a(G g) {
        boolean z;
        C3027q4 c3027q4 = AbstractC2768g4.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(AdConfig.class, "clazz");
        if (((AdConfig) AbstractC2768g4.a.a(AdConfig.class)).getNative().getInteraction().getBlockCallbackOnExpiry()) {
            C3024q1 c3024q1 = g.a;
            String str = IlwauBJaofeFM.YgJGsgpIpnpcXYE;
            if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(str, str)) {
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(g, "<this>");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(g, "<this>");
                long timeToLive = g.a.b.getCacheConfig(str).getTimeToLive();
                long millis = g.k;
                if (millis == -1) {
                    millis = g.j + TimeUnit.SECONDS.toMillis(timeToLive);
                }
                if (millis - System.currentTimeMillis() < 0) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        InterfaceC3213x9 interfaceC3213x9L = l();
        if (interfaceC3213x9L != null) {
            ((C3239y9) interfaceC3213x9L).b("AUM-RenderedState", "shouldBlockCallback - " + z);
        }
        return z;
    }
}
