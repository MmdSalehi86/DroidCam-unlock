package com.inmobi.media;

import android.view.View;
import com.dev47apps.obsdroidcam.AbstractC0235Hf;
import com.dev47apps.obsdroidcam.AbstractC1274u2;
import com.dev47apps.obsdroidcam.AbstractC1771ixm;
import com.dev47apps.obsdroidcam.AbstractC1972bLdHgwGPDjt;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.dev47apps.obsdroidcam.InterfaceC2206gwGPDjtfZsNJM;
import com.dev47apps.obsdroidcam.InterfaceC2437x288c8471;
import com.dev47apps.obsdroidcam.gwGPDjtfZ;
import com.dev47apps.obsdroidcam.vIEcrQTn;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.media.ads.nativeAd.MediaView;
import com.inmobi.media.ads.network.inmobiJson.model.Image;
import com.inmobi.media.ads.network.inmobiJson.model.JsonAssetObject;
import com.inmobi.media.ads.network.inmobiJson.model.NativeMedia;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class Qd extends AbstractC3229y implements Bj, InterfaceC2737f {
    public final Rc b;
    public final Wc c;
    public final AbstractC2739f1 d;
    public final InterfaceC2206gwGPDjtfZsNJM e;
    public final C3177w f;
    public final InterfaceC1049p2 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Qd(Rc rc, Wc wc) {
        NativeMedia media;
        super(rc.a);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(rc, "nativeAdUnitComponent");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(wc, "stateMachine");
        this.b = rc;
        this.c = wc;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(rc, "<this>");
        JsonAssetObject assetsObject = rc.b.getAssetsObject();
        InterfaceC2206gwGPDjtfZsNJM interfaceC2206gwGPDjtfZsNJM = rc.a.a.e;
        this.d = com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy((assetsObject == null || (media = assetsObject.getMedia()) == null) ? null : media.getType(), "video") ? new Oe(interfaceC2206gwGPDjtfZsNJM, rc.a.a.c) : new Pc(interfaceC2206gwGPDjtfZsNJM, rc.a.a.c);
        this.e = X4.a(k());
        C3203x c3203x = rc.a;
        JsonAssetObject assetsObject2 = rc.b.getAssetsObject();
        Image adChoice = assetsObject2 != null ? assetsObject2.getAdChoice() : null;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3203x, "adComponent");
        this.f = new C3177w(c3203x.a.b, adChoice, c3203x.b.a.b.getNative().getAdChoiceConfig(), c3203x.a.c);
        this.g = AbstractC1274u2.m21561zyhKqkFVOX(new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.ee
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return com.inmobi.media.Qd.a(this.f18911hKqkFVOX);
            }
        });
    }

    public static final Aj a(final Qd qd) {
        return new Aj(new Zc(qd.a.a.d, null, null, 30), new gwGPDjtfZ() { // from class: com.dev47apps.obsdroidcam.fe
            @Override // com.dev47apps.obsdroidcam.gwGPDjtfZ
            public final Object invoke() {
                return com.inmobi.media.Qd.b(this.f19003hKqkFVOX);
            }
        });
    }

    public static final List b(Qd qd) {
        return H4.a("load_called", qd.b.a.b.g);
    }

    @Override // com.inmobi.media.Bj
    public final void c() {
        N3.a(this.e);
    }

    @Override // com.inmobi.media.Bj
    public final void a() {
        InterfaceC3213x9 interfaceC3213x9L = l();
        if (interfaceC3213x9L != null) {
            ((C3239y9) interfaceC3213x9L).a("NativeLoadingState", "Initialize Called - starting inflation process");
        }
        AbstractC1972bLdHgwGPDjt.m24308RSAaYb(this.e, null, null, new Ed(this, null), 3, null);
    }

    @Override // com.inmobi.media.InterfaceC2737f
    public final Object a(vIEcrQTn viecrqtn) throws Throwable {
        InterfaceC3213x9 interfaceC3213x9L = l();
        if (interfaceC3213x9L != null) {
            ((C3239y9) interfaceC3213x9L).a("NativeLoadingState", "onDestroy");
        }
        Object objA = this.c.a(new C2829id(), this, (AbstractC1771ixm) viecrqtn);
        return objA == com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC() ? objA : com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(InterfaceC2437x288c8471 interfaceC2437x288c8471, AbstractC1771ixm abstractC1771ixm) throws Throwable {
        Od od;
        if (abstractC1771ixm instanceof Od) {
            od = (Od) abstractC1771ixm;
            int i = od.c;
            if ((i & BRSAaYbLdHgw.MUTABLE_FLAG_MASK) != 0) {
                od.c = i - BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            } else {
                od = new Od(this, abstractC1771ixm);
            }
        } else {
            od = new Od(this, abstractC1771ixm);
        }
        Object objMo22120RSAaY = od.a;
        Object objM18390jtfZsNJMlC = com.dev47apps.obsdroidcam.P.m18390jtfZsNJMlC();
        int i2 = od.c;
        try {
            if (i2 == 0) {
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(objMo22120RSAaY);
                od.c = 1;
                objMo22120RSAaY = interfaceC2437x288c8471.mo22120RSAaY(od);
                if (objMo22120RSAaY == objM18390jtfZsNJMlC) {
                    return objM18390jtfZsNJMlC;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC0235Hf.m17632EcrQTnpuWeUzy(objMo22120RSAaY);
            }
            View view = (View) objMo22120RSAaY;
            InterfaceC3213x9 interfaceC3213x9L = l();
            if (interfaceC3213x9L != null) {
                ((C3239y9) interfaceC3213x9L).a("NativeLoadingState", "waitForAdChoiceView - ad choice view inflated successfully");
            }
            return view;
        } catch (Exception e) {
            C3239y9 c3239y9 = this.b.a.a.c;
            if (c3239y9 == null) {
                return null;
            }
            c3239y9.b("NativeLoadingState", "AdChoiceView inflation failed: " + e);
            return null;
        }
    }

    public final void a(MediaView mediaView, View view, C2622ad c2622ad) {
        InterfaceC3213x9 interfaceC3213x9L = l();
        if (interfaceC3213x9L != null) {
            ((C3239y9) interfaceC3213x9L).a("NativeLoadingState", "onInflateSuccess - transitioning to loaded state (mediaView: " + (mediaView != null) + ", adChoice: " + (view != null) + ")");
        }
        this.c.a(new Dd(mediaView, view, this.d, c2622ad, this.b, this.c), this);
    }

    public final void a(short s) {
        InterfaceC3213x9 interfaceC3213x9L = l();
        if (interfaceC3213x9L != null) {
            ((C3239y9) interfaceC3213x9L).a("NativeLoadingState", "transitionToFailedState - errorCode: " + ((int) s));
        }
        this.c.a(new C2880kd(s, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), this.b, this.c), this);
    }
}
