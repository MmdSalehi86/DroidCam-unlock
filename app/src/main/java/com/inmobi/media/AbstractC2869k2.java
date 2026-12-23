package com.inmobi.media;

import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import java.util.Objects;

/* JADX INFO: renamed from: com.inmobi.media.k2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2869k2 implements G2 {
    public final gwGPDjtfZ a;

    public AbstractC2869k2(gwGPDjtfZ gwgpdjtfz) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gwgpdjtfz, "predicate");
        this.a = gwgpdjtfz;
    }

    public final void a(H2 h2) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(h2, "beaconExtras");
        if (((Boolean) this.a.invoke()).booleanValue()) {
            Objects.toString(h2);
            b(h2);
        }
    }

    public abstract void b(H2 h2);
}
