package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1393wn;
import com.dev47apps.obsdroidcam.C0239Ib;
import com.google.ads.mediation.AbstractAdViewAdapter;
import com.inmobi.media.core.config.models.SignalsConfig;

/* JADX INFO: renamed from: com.inmobi.media.uf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3141uf extends AbstractC3025q2 {
    public final C3089sf b;
    public final C3239y9 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3141uf(SignalsConfig.NovatiqConfig novatiqConfig, C3089sf c3089sf, C3239y9 c3239y9) {
        super(novatiqConfig.getBeaconUrl());
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(novatiqConfig, "mConfig");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3089sf, "data");
        this.b = c3089sf;
        this.c = c3239y9;
    }

    public final Xe a() {
        C3239y9 c3239y9 = this.c;
        if (c3239y9 != null) {
            C3089sf c3089sf = this.b;
            c3239y9.a("Novatiq", "preparing Novatiq request with data - hyperId - " + c3089sf.a + " - sspHost - " + c3089sf.b + " - pubId - inmobi");
        }
        String str = this.a;
        C0239Ib c0239IbM21734zyhKqkFVOX = AbstractC1393wn.m21734zyhKqkFVOX("sptoken", this.b.a);
        this.b.getClass();
        C0239Ib c0239IbM21734zyhKqkFVOX2 = AbstractC1393wn.m21734zyhKqkFVOX("sspid", "i6i");
        C0239Ib c0239IbM21734zyhKqkFVOX3 = AbstractC1393wn.m21734zyhKqkFVOX("ssphost", this.b.b);
        this.b.getClass();
        return new Xe(str, null, null, com.dev47apps.obsdroidcam.V4.m19181puWeUzyhK(c0239IbM21734zyhKqkFVOX, c0239IbM21734zyhKqkFVOX2, c0239IbM21734zyhKqkFVOX3, AbstractC1393wn.m21734zyhKqkFVOX(AbstractAdViewAdapter.AD_UNIT_ID_PARAMETER, "inmobi")), null, false, 54);
    }
}
