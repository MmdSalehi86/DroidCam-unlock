package com.inmobi.media;

import com.inmobi.media.ads.nativeAd.InMobiNativeViewData;

/* JADX INFO: loaded from: classes3.dex */
public final class Nc extends AbstractC2789h implements Ih, InterfaceC2656bl, Qo, InterfaceC3070rm {
    public volatile Bj c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Nc(C2998p1 c2998p1, Uc uc) {
        super(c2998p1.e);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2998p1, "adManagerComponent");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(uc, "nativeCallbacks");
        this.c = new C2777gd(c2998p1, uc, this);
    }

    @Override // com.inmobi.media.Ej
    public final Bj a() {
        return this.c;
    }

    @Override // com.inmobi.media.InterfaceC3070rm
    public final void b() {
        Bj bj = this.c;
        InterfaceC3070rm interfaceC3070rm = bj instanceof InterfaceC3070rm ? (InterfaceC3070rm) bj : null;
        if (interfaceC3070rm != null) {
            interfaceC3070rm.b();
        }
    }

    @Override // com.inmobi.media.InterfaceC2656bl
    public final void d() {
        Bj bj = this.c;
        InterfaceC2656bl interfaceC2656bl = bj instanceof InterfaceC2656bl ? (InterfaceC2656bl) bj : null;
        if (interfaceC2656bl != null) {
            interfaceC2656bl.d();
        }
    }

    @Override // com.inmobi.media.InterfaceC3070rm
    public final void f() {
        Bj bj = this.c;
        InterfaceC3070rm interfaceC3070rm = bj instanceof InterfaceC3070rm ? (InterfaceC3070rm) bj : null;
        if (interfaceC3070rm != null) {
            interfaceC3070rm.f();
        }
    }

    @Override // com.inmobi.media.InterfaceC3070rm
    public final void h() {
        Bj bj = this.c;
        InterfaceC3070rm interfaceC3070rm = bj instanceof InterfaceC3070rm ? (InterfaceC3070rm) bj : null;
        if (interfaceC3070rm != null) {
            interfaceC3070rm.h();
        }
    }

    @Override // com.inmobi.media.InterfaceC3070rm
    public final void i() {
        Bj bj = this.c;
        InterfaceC3070rm interfaceC3070rm = bj instanceof InterfaceC3070rm ? (InterfaceC3070rm) bj : null;
        if (interfaceC3070rm != null) {
            interfaceC3070rm.i();
        }
    }

    @Override // com.inmobi.media.Qo
    public final String a(int i, double d) {
        Sc sc;
        String strA;
        Bj bj = this.c;
        if (bj instanceof Pd) {
            sc = ((Pd) bj).j;
        } else if (bj instanceof Cd) {
            sc = ((Cd) bj).h;
        } else if (bj instanceof Ge) {
            sc = ((Ge) bj).f;
        } else {
            sc = bj instanceof Le ? ((Le) bj).a : null;
        }
        return (sc == null || (strA = sc.a(i, d)) == null) ? "Ad not ready for Win/Loss notification. AdUnit must be inflated first." : strA;
    }

    @Override // com.inmobi.media.Qo
    public final String a(double d) {
        Sc sc;
        String strA;
        Bj bj = this.c;
        if (bj instanceof Pd) {
            sc = ((Pd) bj).j;
        } else if (bj instanceof Cd) {
            sc = ((Cd) bj).h;
        } else if (bj instanceof Ge) {
            sc = ((Ge) bj).f;
        } else {
            sc = bj instanceof Le ? ((Le) bj).a : null;
        }
        return (sc == null || (strA = sc.a(d)) == null) ? "Ad not ready for Win/Loss notification. AdUnit must be inflated first." : strA;
    }

    @Override // com.inmobi.media.InterfaceC3070rm
    public final void a(boolean z) {
        Bj bj = this.c;
        InterfaceC3070rm interfaceC3070rm = bj instanceof InterfaceC3070rm ? (InterfaceC3070rm) bj : null;
        if (interfaceC3070rm != null) {
            interfaceC3070rm.a(z);
        }
    }

    @Override // com.inmobi.media.Ih
    public final void a(InMobiNativeViewData inMobiNativeViewData) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiNativeViewData, "inMobiNativeViewData");
        Bj bj = this.c;
        Ih ih = bj instanceof Ih ? (Ih) bj : null;
        if (ih != null) {
            ih.a(inMobiNativeViewData);
        }
    }

    @Override // com.inmobi.media.Ej
    public final void a(Bj bj) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(bj, "<set-?>");
        this.c = bj;
    }
}
