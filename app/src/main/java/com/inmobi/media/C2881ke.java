package com.inmobi.media;

import android.R;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC0628fl;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.C2350wGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ;
import com.dev47apps.obsdroidcam.vIEcrQTn;

/* JADX INFO: renamed from: com.inmobi.media.ke, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2881ke extends AbstractC0628fl implements InterfaceC1999vIEcrQ {
    public final /* synthetic */ C2985oe a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2881ke(C2985oe c2985oe, vIEcrQTn viecrqtn) {
        super(2, viecrqtn);
        this.a = c2985oe;
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final vIEcrQTn create(Object obj, vIEcrQTn viecrqtn) {
        return new C2881ke(this.a, viecrqtn);
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC1999vIEcrQ
    public final Object invoke(Object obj, Object obj2) {
        return new C2881ke(this.a, (vIEcrQTn) obj2).invokeSuspend(com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX);
    }

    @Override // com.dev47apps.obsdroidcam.AbstractC1624fZsNJMlCixm
    public final Object invokeSuspend(Object obj) throws Throwable {
        com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        C2985oe c2985oe = this.a;
        c2985oe.getClass();
        c2985oe.a.addView(c2985oe.g, new RelativeLayout.LayoutParams(-1, -1));
        C2985oe c2985oe2 = this.a;
        boolean z = c2985oe2.d.d.a;
        c2985oe2.i = z;
        if (z) {
            c2985oe2.a(c2985oe2.j, c2985oe2.k);
        } else {
            c2985oe2.a(c2985oe2.k, c2985oe2.j);
        }
        An an = this.a.l;
        if (an.c.a) {
            float fB = R5.b();
            ProgressBar progressBar = new ProgressBar(an.b.getContext(), null, R.attr.progressBarStyleHorizontal);
            an.e = progressBar;
            L6.a(progressBar, an.c, fB);
            an.b.addView(an.e);
            AbstractC1972bLdHgwGPDjt.m24308RSAaYb(an.a, C2350wGPDjtfZsNJMl.m25590ixm(), null, new C3253yn(an.d, null, an), 2, null);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }
}
