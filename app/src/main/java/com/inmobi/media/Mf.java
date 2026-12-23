package com.inmobi.media;

import android.content.Context;
import android.view.View;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.AbstractC1865OXoBRSA;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.C2350wGPDjtfZsNJMl;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import com.inmobi.ads.core.JI.hMPwF;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class Mf extends AbstractC2736eo {
    public final AbstractC2762fo d;
    public Oe e;
    public final C3264z8 f;
    public final InterfaceC3213x9 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Mf(Context context, GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, AbstractC2762fo abstractC2762fo, InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM, Oe oe, C3264z8 c3264z8, InterfaceC3213x9 interfaceC3213x9) {
        super(gestureDetectorOnGestureListenerC3222xi);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "adContainer");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(abstractC2762fo, "mViewableAd");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(interfaceC2206gwGPDjtfZsNJM, "hybridScope");
        this.d = abstractC2762fo;
        this.e = oe;
        this.f = c3264z8;
        this.g = interfaceC3213x9;
        InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJMA = X4.a(interfaceC2206gwGPDjtfZsNJM);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        if (interfaceC3213x9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("Mf", "TAG");
            ((C3239y9) interfaceC3213x9).b("Mf", "initializeOMSDK called");
        }
        int i = AbstractC3245yf.a;
        Context applicationContext = context.getApplicationContext();
        com.dev47apps.obsdroidcam.N.m18281oBRSAaY(applicationContext, "getApplicationContext(...)");
        AbstractC3245yf.a(applicationContext);
        AbstractC1972bLdHgwGPDjt.m24308RSAaYb(interfaceC2206gwGPDjtfZsNJMA, null, null, new Lf(this, null), 3, null);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0073  */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object a(Mf mf, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        Kf kf;
        InterfaceC3213x9 interfaceC3213x9;
        mf.getClass();
        if (abstractC1771ixm instanceof Kf) {
            kf = (Kf) abstractC1771ixm;
            int i = kf.c;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                kf.c = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                kf = new Kf(mf, abstractC1771ixm);
            }
        } else {
            kf = new Kf(mf, abstractC1771ixm);
        }
        Object objM23873qkFVOXoBRSAaY = kf.a;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = kf.c;
        com.dev47apps.obsdroidcam.Ho ho = null;
        if (i2 == 0) {
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objM23873qkFVOXoBRSAaY);
            Df df = Df.a;
            kf.c = 1;
            Context context = AbstractC2757fj.a;
            objM23873qkFVOXoBRSAaY = context == null ? "" : AbstractC1865OXoBRSA.m23873qkFVOXoBRSAaY(C2350wGPDjtfZsNJMl.m25589EcrQTnpuWeUzy(), new Bf(context, null), kf);
            if (objM23873qkFVOXoBRSAaY == objM18390jtfZsNJMlC) {
                return objM18390jtfZsNJMlC;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC0235Hf.m17632EcrQTnpuWeUzy(objM23873qkFVOXoBRSAaY);
        }
        String str = (String) objM23873qkFVOXoBRSAaY;
        C3264z8 c3264z8 = mf.f;
        if (c3264z8 == null) {
            interfaceC3213x9 = mf.g;
            if (interfaceC3213x9 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("Mf", "TAG");
                ((C3239y9) interfaceC3213x9).a("Mf", "OmidInfo is null, cannot track ad");
                com.dev47apps.obsdroidcam.Ho ho2 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
        } else {
            Oe oe = mf.e;
            if (oe != null) {
                oe.a(str, c3264z8.a, c3264z8.b, c3264z8.d, c3264z8.c, c3264z8.e);
                ho = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
            }
            if (ho == null) {
                interfaceC3213x9 = mf.g;
                if (interfaceC3213x9 != null) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY("Mf", "TAG");
                    ((C3239y9) interfaceC3213x9).a("Mf", "OmidInfo is null, cannot track ad");
                    com.dev47apps.obsdroidcam.Ho ho3 = com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
                }
            }
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    @Override // com.inmobi.media.AbstractC2762fo
    public final View b() {
        return this.d.b();
    }

    @Override // com.inmobi.media.AbstractC2762fo
    public final View c() {
        InterfaceC3213x9 interfaceC3213x9 = this.g;
        if (interfaceC3213x9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("Mf", "TAG");
            ((C3239y9) interfaceC3213x9).c("Mf", "inflateView called");
        }
        return this.d.c();
    }

    @Override // com.inmobi.media.AbstractC2762fo
    public final void d() {
        InterfaceC3213x9 interfaceC3213x9 = this.g;
        if (interfaceC3213x9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("Mf", "TAG");
            ((C3239y9) interfaceC3213x9).a("Mf", "stopTrackingForImpression");
        }
        this.d.d();
    }

    @Override // com.inmobi.media.AbstractC2762fo
    public final void a(View view, FriendlyObstructionPurpose friendlyObstructionPurpose) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(view, "childView");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(friendlyObstructionPurpose, "obstructionCode");
        Oe oe = this.e;
        if (oe != null) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(view, "childView");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(friendlyObstructionPurpose, "friendlyObstruction");
            if (oe.c == null) {
                InterfaceC3213x9 interfaceC3213x9 = oe.b;
                if (interfaceC3213x9 != null) {
                    ((C3239y9) interfaceC3213x9).a(AbstractC2739f1.f, "Failed to addObstruction: adSession is null");
                    return;
                }
                return;
            }
            InterfaceC3213x9 interfaceC3213x10 = oe.b;
            if (interfaceC3213x10 != null) {
                ((C3239y9) interfaceC3213x10).a(AbstractC2739f1.f, "addObstruction");
            }
            X4.a(oe.a, new Y0(oe, view, friendlyObstructionPurpose, null));
        }
    }

    @Override // com.inmobi.media.AbstractC2762fo
    public final void a(View view) {
        String str = hMPwF.gITECzJdpdh;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(view, str);
        Oe oe = this.e;
        if (oe != null) {
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(view, str);
            if (oe.c == null) {
                return;
            }
            X4.a(oe.a, new C2636b1(oe, view, null));
        }
    }

    @Override // com.inmobi.media.AbstractC2762fo
    public final void a(Map map) {
        InterfaceC3213x9 interfaceC3213x9 = this.g;
        if (interfaceC3213x9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("Mf", "TAG");
            ((C3239y9) interfaceC3213x9).a("Mf", "startTrackingForImpression");
        }
        this.d.a(map);
    }

    @Override // com.inmobi.media.AbstractC2762fo
    public final void a(Context context, byte b) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        this.d.a(context, b);
    }

    @Override // com.inmobi.media.AbstractC2762fo
    public final void a() {
        InterfaceC3213x9 interfaceC3213x9 = this.g;
        if (interfaceC3213x9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("Mf", "TAG");
            ((C3239y9) interfaceC3213x9).c("Mf", "destroy");
        }
        WeakReference weakReference = this.b;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.e = null;
        this.d.a();
    }
}
