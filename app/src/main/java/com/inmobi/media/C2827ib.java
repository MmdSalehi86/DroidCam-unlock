package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1606lCixm;
import com.inmobi.media.ads.network.common.model.InlineParams;

/* JADX INFO: renamed from: com.inmobi.media.ib, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2827ib {
    public final boolean a;
    public final String b;
    public final boolean c;
    public final boolean d;
    public final InlineParams e;

    public C2827ib(boolean z, String str, boolean z2, boolean z3, InlineParams inlineParams) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "landingScheme");
        this.a = z;
        this.b = str;
        this.c = z2;
        this.d = z3;
        this.e = inlineParams;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2827ib)) {
            return false;
        }
        C2827ib c2827ib = (C2827ib) obj;
        return this.a == c2827ib.a && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.b, c2827ib.b) && this.c == c2827ib.c && this.d == c2827ib.d && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.e, c2827ib.e);
    }

    public final int hashCode() {
        int iM22674zyhKqkFVOX = (AbstractC1606lCixm.m22674zyhKqkFVOX(this.d) + ((AbstractC1606lCixm.m22674zyhKqkFVOX(this.c) + ((this.b.hashCode() + (AbstractC1606lCixm.m22674zyhKqkFVOX(this.a) * 31)) * 31)) * 31)) * 31;
        InlineParams inlineParams = this.e;
        return iM22674zyhKqkFVOX + (inlineParams == null ? 0 : inlineParams.hashCode());
    }

    public final String toString() {
        return "LandingPageState(isInAppBrowser=" + this.a + ", landingScheme=" + this.b + ", isCCTEnabled=" + this.c + ", isPartialTabsEnabled=" + this.d + ", inlineParams=" + this.e + ")";
    }

    public /* synthetic */ C2827ib(boolean z, String str, boolean z2, int i) {
        this(z, (i & 2) != 0 ? "DEFAULT" : str, z2, false, null);
    }
}
