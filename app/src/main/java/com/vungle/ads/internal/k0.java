package com.vungle.ads.internal;

import android.content.Context;
import com.dev47apps.obsdroidcam.C0239Ib;
import com.dev47apps.obsdroidcam.N;
import com.vungle.ads.VungleAdSize;
import com.vungle.ads.internal.model.i3;

/* JADX INFO: loaded from: classes3.dex */
public final class k0 extends s {
    public final VungleAdSize q;
    public VungleAdSize r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(Context context, VungleAdSize vungleAdSize) {
        super(context);
        N.m18278jtfZsNJMlC(context, "context");
        N.m18278jtfZsNJMlC(vungleAdSize, "adSize");
        this.q = vungleAdSize;
    }

    public final j0 a(com.vungle.ads.internal.presenter.b bVar) {
        N.m18278jtfZsNJMlC(bVar, "adPlayCallback");
        return new j0(bVar, this);
    }

    @Override // com.vungle.ads.internal.s
    public final VungleAdSize b() {
        return this.q;
    }

    public final VungleAdSize m() {
        return this.r;
    }

    @Override // com.vungle.ads.internal.s
    public final boolean a(i3 i3Var) {
        N.m18278jtfZsNJMlC(i3Var, "placement");
        return i3Var.e() || i3Var.h() || i3Var.f();
    }

    @Override // com.vungle.ads.internal.s
    public final boolean a(VungleAdSize vungleAdSize) {
        if (vungleAdSize != null) {
            return vungleAdSize.isValidSize$vungle_ads_release();
        }
        return false;
    }

    @Override // com.vungle.ads.internal.s
    public final void a(com.vungle.ads.internal.model.h0 h0Var) {
        N.m18278jtfZsNJMlC(h0Var, "advertisement");
        super.a(h0Var);
        com.vungle.ads.internal.util.s sVarE = e();
        Long lA = sVarE != null ? sVarE.a() : null;
        if ((lA != null && lA.longValue() == 3) || (lA != null && lA.longValue() == 4)) {
            l();
        }
        if (this.q.getIsAdaptiveWidth() || this.q.getIsAdaptiveHeight()) {
            C0239Ib c0239IbA = com.vungle.ads.internal.util.a0.a(d());
            int iIntValue = ((Number) c0239IbA.m17687zyhKqkFVOX()).intValue();
            int iIntValue2 = ((Number) c0239IbA.m17684EcrQTnpuWeUzy()).intValue();
            int iD = this.q.getIsAdaptiveWidth() ? h0Var.d() : this.q.getWidth();
            int iA = this.q.getIsAdaptiveHeight() ? h0Var.a() : this.q.getHeight();
            int iMin = Math.min(iIntValue, iD);
            int iMin2 = Math.min(iIntValue2, iA);
            if (this.q.getIsAdaptiveHeight() && this.q.getHeight() > 0) {
                iMin2 = Math.min(this.q.getHeight(), iMin2);
            }
            this.r = new VungleAdSize(iMin, iMin2);
        }
    }
}
