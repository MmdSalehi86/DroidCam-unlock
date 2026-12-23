package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC0450bl;
import com.dev47apps.obsdroidcam.AbstractC1272u0;
import com.dev47apps.obsdroidcam.AbstractC2145VOXoBRSAa;
import com.dev47apps.obsdroidcam.C2350wGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.InterfaceC0912m0;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;

/* JADX INFO: renamed from: com.inmobi.media.pj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3016pj {
    public final long a;
    public final InterfaceC3213x9 b;
    public final InterfaceC1907DjtfZs c;
    public final InterfaceC2206gwGPDjtfZsNJM d;
    public long e;
    public boolean f;
    public EnumC2964nj g;
    public boolean h;
    public InterfaceC0912m0 i;

    public C3016pj(long j, InterfaceC3213x9 interfaceC3213x9, InterfaceC1907DjtfZs interfaceC1907DjtfZs) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC1907DjtfZs, "onLoadingCompleted");
        this.a = j;
        this.b = interfaceC3213x9;
        this.c = interfaceC1907DjtfZs;
        this.d = AbstractC2145VOXoBRSAa.m25059zyhKqkFVOX(AbstractC0450bl.m19722EcrQTnpuWeUzy(null, 1, null).plus(C2350wGPDjtfZsNJMl.m25590ixm().mo21949qkFVOXoB()));
        this.g = EnumC2964nj.IDLE;
    }

    public final void a() {
        try {
            InterfaceC0912m0 interfaceC0912m0 = this.i;
            if (interfaceC0912m0 != null) {
                AbstractC1272u0.m21557qkFVOXoBRSAaY(interfaceC0912m0);
            }
            InterfaceC0912m0 interfaceC0912m1 = this.i;
            if (interfaceC0912m1 != null) {
                InterfaceC0912m0.zyhKqkFVOX.m20746zyhKqkFVOX(interfaceC0912m1, null, 1, null);
            }
        } catch (Exception unused) {
            InterfaceC3213x9 interfaceC3213x9 = this.b;
            if (interfaceC3213x9 != null) {
                ((C3239y9) interfaceC3213x9).b("SessionTracker", "No pending commit completion job to cancel.");
            }
        }
        this.i = null;
    }

    public final void a(String str, String str2) {
        boolean z = this.f;
        if (z) {
            return;
        }
        long j = this.a;
        if (j <= 0) {
            return;
        }
        if (!z && j > 0) {
            this.f = true;
            this.g = EnumC2964nj.DONE;
            a();
        }
        InterfaceC3213x9 interfaceC3213x9 = this.b;
        if (interfaceC3213x9 != null) {
            ((C3239y9) interfaceC3213x9).a("SessionTracker", "onLoadingCompleted sessionId=" + this.e + " reason=" + str + " url=" + str2);
        }
        this.c.invoke(str);
    }
}
