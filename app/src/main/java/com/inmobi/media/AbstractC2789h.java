package com.inmobi.media;

import android.os.SystemClock;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.core.JI.hMPwF;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: renamed from: com.inmobi.media.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2789h extends Ej implements InterfaceC2946n1, InterfaceC3033qa, InterfaceC2763g {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2789h(InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM) {
        super(interfaceC2206gwGPDjtfZsNJM);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2206gwGPDjtfZsNJM, "coroutineScope");
    }

    public final void a(byte[] bArr) {
        (bArr != null ? Integer.valueOf(bArr.length) : "null").toString();
        Bj bj = ((Nc) this).c;
        AbstractC2769g5 abstractC2769g5 = bj instanceof AbstractC2769g5 ? (AbstractC2769g5) bj : null;
        if (abstractC2769g5 != null) {
            abstractC2769g5.a(bArr);
        }
    }

    public final void c() {
        Bj bj = ((Nc) this).c;
        AbstractC2769g5 abstractC2769g5 = bj instanceof AbstractC2769g5 ? (AbstractC2769g5) bj : null;
        if (abstractC2769g5 == null) {
            Xb.a((byte) 1, "InMobi", "An ad load is already in progress. Please wait for the load to complete before requesting for another ad");
            return;
        }
        C3239y9 c3239y9 = abstractC2769g5.e;
        if (c3239y9 != null) {
            c3239y9.a("AUM-CreatedState", "fetch called");
        }
        C2661c0 c2661c0 = abstractC2769g5.f;
        c2661c0.getClass();
        c2661c0.a = SystemClock.elapsedRealtime();
        C2919m0 c2919m0 = abstractC2769g5.g;
        AbstractC1972bLdHgwGPDjt.m24308RSAaYb(c2919m0.a, null, null, new C2738f0(c2919m0, null), 3, null);
        if (abstractC2769g5.b()) {
            C3239y9 c3239y10 = abstractC2769g5.e;
            if (c3239y10 != null) {
                c3239y10.b("AUM-CreatedState", "Missing Dependencies");
                return;
            }
            return;
        }
        C2998p1 c2998p1 = abstractC2769g5.h;
        Nc nc = abstractC2769g5.j;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2998p1, "adManagerComponent");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(nc, hMPwF.xdfBhlsThkB);
        C2982ob c2982ob = new C2982ob(c2998p1, nc);
        C2777gd c2777gd = (C2777gd) abstractC2769g5;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2982ob, "adUnitTimeout");
        C3239y9 c3239y11 = c2777gd.e;
        if (c3239y11 != null) {
            c3239y11.a("AUM-NativeCreatedState", "transitionToFetchingState");
        }
        c2777gd.m.a(new C2984od(c2777gd.k, c2982ob, c2777gd.m, c2777gd.l), c2777gd);
    }

    @Override // com.inmobi.media.InterfaceC3033qa
    public final void e() {
        Bj bj = ((Nc) this).c;
        InterfaceC3033qa interfaceC3033qa = bj instanceof InterfaceC3033qa ? (InterfaceC3033qa) bj : null;
        if (interfaceC3033qa != null) {
            interfaceC3033qa.e();
        }
    }

    public final void g() {
        Bj bj = ((Nc) this).c;
        Mi mi = bj instanceof Mi ? (Mi) bj : null;
        if (mi != null) {
            InterfaceC3213x9 interfaceC3213x9L = mi.l();
            if (interfaceC3213x9L != null) {
                ((C3239y9) interfaceC3213x9L).a("AUM-RenderedState", "onAdImpression");
            }
            X4.a(mi.k(), new Ki(mi, null));
        }
    }

    @Override // com.inmobi.media.InterfaceC2763g
    public final void j() {
        Bj bj = ((Nc) this).c;
        InterfaceC2763g interfaceC2763g = bj instanceof InterfaceC2763g ? (InterfaceC2763g) bj : null;
        if (interfaceC2763g != null) {
            interfaceC2763g.j();
        }
    }

    public final void a(InMobiAdRequestStatus inMobiAdRequestStatus, short s) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiAdRequestStatus, "status");
        Objects.toString(inMobiAdRequestStatus);
        Bj bj = ((Nc) this).c;
        AbstractC3189wb abstractC3189wb = bj instanceof AbstractC3189wb ? (AbstractC3189wb) bj : null;
        if (abstractC3189wb != null) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiAdRequestStatus, "status");
            InterfaceC3213x9 interfaceC3213x9L = abstractC3189wb.l();
            if (interfaceC3213x9L != null) {
                ((C3239y9) interfaceC3213x9L).b("AUM-LoadingState", "onLoadFailure");
            }
            abstractC3189wb.a(inMobiAdRequestStatus, s);
        }
    }

    public final void a(Map map) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "params");
        Objects.toString(map);
        Bj bj = ((Nc) this).c;
        Mi mi = bj instanceof Mi ? (Mi) bj : null;
        if (mi != null) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(map, "params");
            InterfaceC3213x9 interfaceC3213x9L = mi.l();
            if (interfaceC3213x9L != null) {
                ((C3239y9) interfaceC3213x9L).a("AUM-RenderedState", "onAdClicked");
            }
            X4.a(mi.k(), new Ji(mi, map, null));
        }
    }
}
