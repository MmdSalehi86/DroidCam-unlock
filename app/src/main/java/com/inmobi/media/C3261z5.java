package com.inmobi.media;

import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.InterfaceC0912m0;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.inmobi.media.C3261z5;

/* JADX INFO: renamed from: com.inmobi.media.z5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3261z5 implements Bj {
    public Sc a;
    public AbstractC3101t1 b;
    public E8 c;

    public C3261z5(E8 e8) {
        this.a = null;
        this.b = null;
        this.c = e8;
    }

    @Override // com.inmobi.media.Bj
    public final void a() {
        InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJMA;
        InterfaceC0912m0 interfaceC0912m0M24308RSAaYb;
        InterfaceC3213x9 interfaceC3213x9C;
        E8 e8 = this.c;
        if (e8 != null && (interfaceC3213x9C = e8.c()) != null) {
            ((C3239y9) interfaceC3213x9C).a("AUM-DestroyedState", "Initialize Called");
        }
        E8 e9 = this.c;
        if (e9 == null || (interfaceC2206gwGPDjtfZsNJMA = e9.a()) == null || (interfaceC0912m0M24308RSAaYb = AbstractC1972bLdHgwGPDjt.m24308RSAaYb(interfaceC2206gwGPDjtfZsNJMA, null, null, new C3235y5(this, null), 3, null)) == null) {
            return;
        }
        interfaceC0912m0M24308RSAaYb.mo20341vIEcrQTnpuWeU(new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.eE
            @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
            public final Object invoke(Object obj) {
                return C3261z5.a(this.f18909hKqkFVOX, (Throwable) obj);
            }
        });
    }

    @Override // com.inmobi.media.Bj
    public final void c() {
    }

    public static final com.dev47apps.obsdroidcam.Ho a(C3261z5 c3261z5, Throwable th) {
        InterfaceC3213x9 interfaceC3213x9C;
        E8 e8 = c3261z5.c;
        if (e8 != null && (interfaceC3213x9C = e8.c()) != null) {
            ((C3239y9) interfaceC3213x9C).a();
        }
        E8 e9 = c3261z5.c;
        N3.a(e9 != null ? e9.a() : null);
        c3261z5.b = null;
        c3261z5.c = null;
        c3261z5.a = null;
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public C3261z5(Sc sc, AbstractC3101t1 abstractC3101t1, E8 e8) {
        this.a = sc;
        this.b = abstractC3101t1;
        this.c = e8;
    }
}
