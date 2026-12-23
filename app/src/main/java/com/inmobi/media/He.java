package com.inmobi.media;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.AbstractC1865OXoBRSA;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.C2350wGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.inmobi.media.ads.network.common.model.MetaInfo;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class He extends AbstractC3229y implements Bj, InterfaceC2656bl, InterfaceC2737f {
    public final Ie b;
    public final Wc c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public He(Ie ie, Wc wc) {
        super(ie.g.a);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(ie, "provider");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(wc, "stateMachine");
        this.b = ie;
        this.c = wc;
    }

    @Override // com.inmobi.media.Bj
    public final void a() {
        InterfaceC3213x9 interfaceC3213x9L = l();
        if (interfaceC3213x9L != null) {
            ((C3239y9) interfaceC3213x9L).a("NativeRenderedState", "Initialize Called");
        }
        Bj bj = this.b.g.c.c;
        I i = bj instanceof I ? (I) bj : null;
        if (i != null) {
            i.g();
        }
        Ie ie = this.b;
        Ni ni = ie.b;
        if (!ni.a) {
            ni.a = true;
            AbstractC2739f1 abstractC2739f1 = ie.e;
            if (abstractC2739f1.c == null) {
                InterfaceC3213x9 interfaceC3213x9 = abstractC2739f1.b;
                if (interfaceC3213x9 != null) {
                    ((C3239y9) interfaceC3213x9).a(AbstractC2739f1.f, "Failed to startAdSession. adSession is null");
                }
            } else {
                InterfaceC3213x9 interfaceC3213x10 = abstractC2739f1.b;
                if (interfaceC3213x10 != null) {
                    ((C3239y9) interfaceC3213x10).a(AbstractC2739f1.f, "startAdSession");
                }
                X4.a(abstractC2739f1.a, new C2662c1(abstractC2739f1, null));
            }
            Ie ie2 = this.b;
            AbstractC2739f1 abstractC2739f2 = ie2.e;
            ViewGroup parentView = ie2.c.a.getParentView();
            abstractC2739f2.getClass();
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(parentView, "adView");
            if (abstractC2739f2.c == null) {
                InterfaceC3213x9 interfaceC3213x11 = abstractC2739f2.b;
                if (interfaceC3213x11 != null) {
                    ((C3239y9) interfaceC3213x11).a(AbstractC2739f1.f, "Failed to registerAdView. adSession is null");
                }
            } else {
                InterfaceC3213x9 interfaceC3213x12 = abstractC2739f2.b;
                if (interfaceC3213x12 != null) {
                    ((C3239y9) interfaceC3213x12).a(AbstractC2739f1.f, "registerAdView");
                }
                X4.a(abstractC2739f2.a, new Z0(abstractC2739f2, parentView, null));
            }
            G g = this.a.b;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(g, "<this>");
            MetaInfo metaInfo = g.d;
            if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(metaInfo != null ? metaInfo.getCreativeType() : null, "video")) {
                this.b.e.a(true);
            } else {
                this.b.e.a();
            }
        }
        InterfaceC3213x9 interfaceC3213x9L2 = l();
        if (interfaceC3213x9L2 != null) {
            ((C3239y9) interfaceC3213x9L2).a("NativeRenderedState", "listenMediaEvents - setting up media event listener");
        }
        AbstractC1972bLdHgwGPDjt.m24308RSAaYb(this.b.h, null, null, new C3114te(((C3242yc) this.b.g.g.getValue()).e, null, this), 3, null);
        X4.a(this.b.h, new C3037qe(this, null));
        Ie ie3 = this.b;
        if (ie3.b.b) {
            InterfaceC3213x9 interfaceC3213x9L3 = l();
            if (interfaceC3213x9L3 != null) {
                ((C3239y9) interfaceC3213x9L3).a("NativeRenderedState", "Track Views Attached to Telemetry - Already triggered, skipping");
            }
        } else {
            AbstractC1972bLdHgwGPDjt.m24308RSAaYb(ie3.h, null, null, new Fe(this, null), 3, null);
        }
        if (this.b.b.c) {
            InterfaceC3213x9 interfaceC3213x9L4 = l();
            if (interfaceC3213x9L4 != null) {
                ((C3239y9) interfaceC3213x9L4).a("NativeRenderedState", "Impression Tracking - Already triggered, skipping");
            }
        } else {
            G g2 = this.a.b;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(g2, "<this>");
            if (g2.m.a == 0) {
                InterfaceC3213x9 interfaceC3213x9L5 = l();
                if (interfaceC3213x9L5 != null) {
                    ((C3239y9) interfaceC3213x9L5).a("NativeRenderedState", "Impression Event Occurred - Load (immediate fire)");
                }
                m();
            } else {
                AbstractC1972bLdHgwGPDjt.m24308RSAaYb(this.b.h, null, null, new Be(this, null), 3, null);
            }
        }
        if (!this.b.b.d) {
            if (H4.a(this.a.b, "mrc50").isEmpty()) {
                InterfaceC3213x9 interfaceC3213x9L6 = l();
                if (interfaceC3213x9L6 != null) {
                    ((C3239y9) interfaceC3213x9L6).a("NativeRenderedState", "MRC50 Trackers unavailable");
                }
            } else {
                Map mapA = Hk.a(((Qc) this.b.g.f.getValue()).a);
                C3172vk c3172vk = C3172vk.a;
                C3172vk.b("MRCViewable50Started", mapA, EnumC3276zk.SDK);
                AbstractC1972bLdHgwGPDjt.m24308RSAaYb(this.b.h, null, null, new De(this, null), 3, null);
            }
        }
        C3242yc c3242yc = (C3242yc) this.b.g.g.getValue();
        com.dev47apps.obsdroidcam.T8 t8 = ((Xo) this.b.l.getValue()).b;
        c3242yc.getClass();
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(t8, "windowFlow");
        C3239y9 c3239y9 = c3242yc.a;
        if (c3239y9 != null) {
            c3239y9.a("MediaViewManager", "attachWindowLifecycleObserver called");
        }
        AbstractC2973o2 abstractC2973o2 = c3242yc.b;
        if (abstractC2973o2 != null) {
            abstractC2973o2.a(t8);
        }
    }

    @Override // com.inmobi.media.Bj
    public final void c() {
        InterfaceC3213x9 interfaceC3213x9L = l();
        if (interfaceC3213x9L != null) {
            ((C3239y9) interfaceC3213x9L).a("NativeRenderedState", "Finalize Called");
        }
        X4.a(this.b.k(), new C3062re(this, null));
        N3.a(this.b.h);
        ((Sd) this.b.k.getValue()).a.a();
        ((C3087sd) this.b.j.getValue()).a();
        P6.a(((Xo) this.b.l.getValue()).a);
    }

    @Override // com.inmobi.media.InterfaceC2656bl
    public final void d() {
        InterfaceC3213x9 interfaceC3213x9L = l();
        if (interfaceC3213x9L != null) {
            ((C3239y9) interfaceC3213x9L).a("NativeRenderedState", "unTrackViews");
        }
        C3242yc c3242yc = (C3242yc) this.b.g.g.getValue();
        C3239y9 c3239y9 = c3242yc.a;
        if (c3239y9 != null) {
            c3239y9.a("MediaViewManager", "detachObserversAndPause called");
        }
        AbstractC2973o2 abstractC2973o2 = c3242yc.b;
        if (abstractC2973o2 != null) {
            abstractC2973o2.b();
        }
        Ie ie = this.b;
        C2858jh c2858jh = ie.c;
        this.c.a(new Me(c2858jh.c, c2858jh.b, ie.b, ie.e, ie.d, ie.f, ie.g, this.c), this);
    }

    public final void m() {
        InterfaceC3213x9 interfaceC3213x9L = l();
        if (interfaceC3213x9L != null) {
            ((C3239y9) interfaceC3213x9L).a("NativeRenderedState", "fireNativeImpression - Starting impression fire");
        }
        Ie ie = this.b;
        ie.b.c = true;
        Map mapA = Hk.a(((Qc) ie.g.f.getValue()).a);
        C3172vk c3172vk = C3172vk.a;
        C3172vk.b("AdImpressionSuccessful", mapA, EnumC3276zk.SDK);
        this.b.g.c.g();
        this.b.f.b.f.a(C2805hf.a);
        AbstractC2739f1 abstractC2739f1 = this.b.e;
        if (abstractC2739f1.e == null) {
            InterfaceC3213x9 interfaceC3213x9 = abstractC2739f1.b;
            if (interfaceC3213x9 != null) {
                ((C3239y9) interfaceC3213x9).a(AbstractC2739f1.f, "Failed to registerImpression: AdEvent is null");
                return;
            }
            return;
        }
        InterfaceC3213x9 interfaceC3213x10 = abstractC2739f1.b;
        if (interfaceC3213x10 != null) {
            ((C3239y9) interfaceC3213x10).a(AbstractC2739f1.f, "registerImpression");
        }
        X4.a(abstractC2739f1.a, new C2610a1(abstractC2739f1, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0122, code lost:
    
        if (r9.a(r2, r8, r0) == r1) goto L57;
     */
    @Override // com.inmobi.media.InterfaceC2737f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(vIEcrQTn viecrqtn) throws Throwable {
        C3166ve c3166ve;
        if (viecrqtn instanceof C3166ve) {
            c3166ve = (C3166ve) viecrqtn;
            int i = c3166ve.c;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                c3166ve.c = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                c3166ve = new C3166ve(this, (AbstractC1771ixm) viecrqtn);
            }
        } else {
            c3166ve = new C3166ve(this, (AbstractC1771ixm) viecrqtn);
        }
        Object obj = c3166ve.a;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = c3166ve.c;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(obj);
            InterfaceC3213x9 interfaceC3213x9L = l();
            if (interfaceC3213x9L != null) {
                ((C3239y9) interfaceC3213x9L).a("NativeRenderedState", "onDestroy");
            }
            AbstractC2739f1 abstractC2739f1 = this.b.e;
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
            C2910lh c2910lh = (C2910lh) this.b.o.getValue();
            C2858jh c2858jh = this.b.c;
            c2910lh.getClass();
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2858jh, "pubView");
            c2858jh.a.getParentView().setOnClickListener(null);
            View titleView = c2858jh.a.getTitleView();
            if (titleView != null) {
                titleView.setOnClickListener(null);
            }
            View descriptionView = c2858jh.a.getDescriptionView();
            if (descriptionView != null) {
                descriptionView.setOnClickListener(null);
            }
            ImageView iconView = c2858jh.a.getIconView();
            if (iconView != null) {
                iconView.setOnClickListener(null);
            }
            View ctaView = c2858jh.a.getCtaView();
            if (ctaView != null) {
                ctaView.setOnClickListener(null);
            }
            View advertiserView = c2858jh.a.getAdvertiserView();
            if (advertiserView != null) {
                advertiserView.setOnClickListener(null);
            }
            View ratingView = c2858jh.a.getRatingView();
            if (ratingView != null) {
                ratingView.setOnClickListener(null);
            }
            View view = c2858jh.c;
            if (view != null) {
                view.setOnClickListener(null);
            }
            C3242yc c3242yc = (C3242yc) this.b.g.g.getValue();
            c3166ve.c = 1;
            c3242yc.getClass();
            Object objM23873qkFVOXoBRSAaY = AbstractC1865OXoBRSA.m23873qkFVOXoBRSAaY(C2350wGPDjtfZsNJMl.m25590ixm(), new C3190wc(c3242yc, null), c3166ve);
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
        this.b.d.b();
        Wc wc = this.c;
        C2829id c2829id = new C2829id();
        c3166ve.c = 2;
    }
}
