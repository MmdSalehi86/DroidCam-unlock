package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC2104HgwGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.AbstractC2183aYbLdHgw;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.inmobi.media.core.config.models.AdConfig;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class Yc {
    public final C2674cd a;
    public final Aj b;
    public final AbstractC2869k2 c;
    public final Aj d;
    public final Aj e;
    public final Aj f;
    public final Aj g;

    public Yc(Zc zc, C2674cd c2674cd) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(zc, "nativeBeaconMacroData");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2674cd, "trackerData");
        this.a = c2674cd;
        this.b = new Aj(zc, new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.qs
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return com.inmobi.media.Yc.c(this.f19920hKqkFVOX);
            }
        });
        C3027q4 c3027q4 = AbstractC2768g4.a;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(AdConfig.class, "clazz");
        this.c = ((AdConfig) AbstractC2768g4.a.a(AdConfig.class)).getNative().getInteraction().getClickDedupingEnabled() ? new C2767g3(zc) : new Lc(zc, new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.rs
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return com.inmobi.media.Yc.a();
            }
        });
        this.d = new Aj(zc, new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.ss
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return com.inmobi.media.Yc.e(this.f20017hKqkFVOX);
            }
        });
        this.e = new Aj(zc, new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.ts
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return com.inmobi.media.Yc.b(this.f20085hKqkFVOX);
            }
        });
        this.f = new Aj(zc, new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.us
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return com.inmobi.media.Yc.a(this.f20129hKqkFVOX);
            }
        });
        this.g = new Aj(zc, new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.vs
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return com.inmobi.media.Yc.d(this.f20195hKqkFVOX);
            }
        });
    }

    public static final List a() {
        return AbstractC2104HgwGPDjtfZsNJMl.m24801fZsNJMl();
    }

    public static final List b(Yc yc) {
        return H4.a("impression_shown", yc.a.a.a);
    }

    public static final List c(Yc yc) {
        return H4.a("loaded", yc.a.a.a);
    }

    public static final List d(Yc yc) {
        return H4.a("mrc50", yc.a.a.a);
    }

    public static final List e(Yc yc) {
        return H4.a("start_tracking", yc.a.a.a);
    }

    public static final List a(Yc yc) {
        return AbstractC2183aYbLdHgw.m25176tfZsNJMlCixm(H4.a("impression", yc.a.a.a), AbstractC2837im.a("Impression", yc.a.b));
    }
}
