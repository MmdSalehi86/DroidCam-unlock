package com.inmobi.media;

import android.view.View;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.AbstractC1865OXoBRSA;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.C2350wGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.inmobi.media.ads.nativeAd.InMobiNativeViewData;
import com.inmobi.media.ads.nativeAd.MediaView;

/* JADX INFO: loaded from: classes3.dex */
public final class Me implements Bj, Ih, InterfaceC2737f {
    public final View a;
    public final MediaView b;
    public final Ni c;
    public final AbstractC2739f1 d;
    public final L4 e;
    public final C2622ad f;
    public final Rc g;
    public final Wc h;

    public Me(View view, MediaView mediaView, Ni ni, AbstractC2739f1 abstractC2739f1, L4 l4, C2622ad c2622ad, Rc rc, Wc wc) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(ni, "renderedStateCache");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(abstractC2739f1, "adSessionManager");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(l4, "contextualDataHandler");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2622ad, "nativeBeaconProcessor");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(rc, "nativeAdUnitComponent");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(wc, "stateMachine");
        this.a = view;
        this.b = mediaView;
        this.c = ni;
        this.d = abstractC2739f1;
        this.e = l4;
        this.f = c2622ad;
        this.g = rc;
        this.h = wc;
    }

    @Override // com.inmobi.media.Bj
    public final void a() {
        Xh xh;
        C3239y9 c3239y9 = this.g.a.a.c;
        if (c3239y9 == null || (xh = c3239y9.a) == null) {
            return;
        }
        xh.a();
    }

    @Override // com.inmobi.media.Bj
    public final void c() {
    }

    @Override // com.inmobi.media.Ih
    public final void a(InMobiNativeViewData inMobiNativeViewData) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiNativeViewData, "nativeViewData");
        this.h.a(new He(new Ie(this.c, new C2858jh(inMobiNativeViewData, this.b, this.a), this.e, this.d, this.f, this.g), this.h), this);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a4, code lost:
    
        if (r9.a(r2, r8, r0) == r1) goto L33;
     */
    @Override // com.inmobi.media.InterfaceC2737f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(vIEcrQTn viecrqtn) throws Throwable {
        Ke ke;
        if (viecrqtn instanceof Ke) {
            ke = (Ke) viecrqtn;
            int i = ke.c;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                ke.c = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                ke = new Ke(this, (AbstractC1771ixm) viecrqtn);
            }
        } else {
            ke = new Ke(this, (AbstractC1771ixm) viecrqtn);
        }
        Object obj = ke.a;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = ke.c;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            AbstractC2739f1 abstractC2739f1 = this.d;
            if (abstractC2739f1.c == null) {
                InterfaceC3213x9 interfaceC3213x9 = abstractC2739f1.b;
                if (interfaceC3213x9 != null) {
                    ((C3239y9) interfaceC3213x9).a(AbstractC2739f1.f, "Failed to stopAdSession. adSession is null");
                }
            } else {
                InterfaceC3213x9 interfaceC3213x10 = abstractC2739f1.b;
                if (interfaceC3213x10 != null) {
                    ((C3239y9) interfaceC3213x10).a(AbstractC2739f1.f, "stopAdSession");
                }
                X4.a(abstractC2739f1.a, new C2688d1(abstractC2739f1, null));
            }
            C3242yc c3242yc = (C3242yc) this.g.g.getValue();
            ke.c = 1;
            c3242yc.getClass();
            Object objM23873qkFVOXoBRSAaY = AbstractC1865OXoBRSA.m23873qkFVOXoBRSAaY(C2350wGPDjtfZsNJMl.m25590ixm(), new C3190wc(c3242yc, null), ke);
            if (objM23873qkFVOXoBRSAaY != com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC()) {
                objM23873qkFVOXoBRSAaY = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
            if (objM23873qkFVOXoBRSAaY != objM18390jtfZsNJMlC) {
            }
            return objM18390jtfZsNJMlC;
        }
        if (i2 == 1) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
        this.e.b();
        Wc wc = this.h;
        C2829id c2829id = new C2829id();
        ke.c = 2;
    }
}
