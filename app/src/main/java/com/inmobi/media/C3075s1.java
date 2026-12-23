package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC2183aYbLdHgw;
import com.inmobi.media.ads.network.common.model.AdSet;
import java.util.LinkedList;

/* JADX INFO: renamed from: com.inmobi.media.s1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3075s1 {
    public final AbstractC2920m1 a;
    public final Gk b;
    public long c;
    public long d;
    public long e;
    public long f;
    public long g;
    public long h;
    public long i;
    public final C3049r1 j;

    public C3075s1(AbstractC2920m1 abstractC2920m1) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(abstractC2920m1, "adUnit");
        this.a = abstractC2920m1;
        this.b = new Gk();
        this.j = new C3049r1(this);
    }

    public final String a() {
        LinkedList<com.inmobi.media.ads.network.common.model.Ad> ads;
        com.inmobi.media.ads.network.common.model.Ad ad;
        String telemetryMetadataBlob;
        AdSet adSetS = this.a.s();
        return (adSetS == null || (ads = adSetS.getAds()) == null || (ad = (com.inmobi.media.ads.network.common.model.Ad) AbstractC2183aYbLdHgw.m25150OXoBRS(ads)) == null || (telemetryMetadataBlob = ad.getTelemetryMetadataBlob()) == null) ? "" : telemetryMetadataBlob;
    }
}
