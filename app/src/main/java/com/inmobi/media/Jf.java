package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.webkit.WebView;
import androidx.work.impl.utils.futures.TGgc.DkmxfR;
import com.iab.omid.library.inmobi.Omid;
import com.iab.omid.library.inmobi.adsession.AdSession;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class Jf extends AbstractC2736eo {
    public static final /* synthetic */ int g = 0;
    public final AbstractC2762fo d;
    public InterfaceC2765g1 e;
    public final InterfaceC3213x9 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Jf(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, AbstractC2762fo abstractC2762fo, InterfaceC2765g1 interfaceC2765g1, InterfaceC3213x9 interfaceC3213x9) {
        super(gestureDetectorOnGestureListenerC3222xi);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "adContainer");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(abstractC2762fo, "mViewableAd");
        this.d = abstractC2762fo;
        this.e = interfaceC2765g1;
        this.f = interfaceC3213x9;
    }

    @Override // com.inmobi.media.AbstractC2762fo
    public final void a(View view, FriendlyObstructionPurpose friendlyObstructionPurpose) {
        AdSession adSession;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(view, "childView");
        String str = DkmxfR.jqfieavCttVgBbQ;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(friendlyObstructionPurpose, str);
        InterfaceC3213x9 interfaceC3213x9 = this.f;
        if (interfaceC3213x9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("Jf", "TAG");
            ((C3239y9) interfaceC3213x9).a("Jf", "addFriendlyView with obstruction code: " + friendlyObstructionPurpose);
        }
        InterfaceC2765g1 interfaceC2765g1 = this.e;
        if (interfaceC2765g1 != null) {
            C3219xf c3219xf = (C3219xf) interfaceC2765g1;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(view, "childView");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(friendlyObstructionPurpose, str);
            if (C3219xf.a(c3219xf.e) && (adSession = c3219xf.f) != null) {
                adSession.addFriendlyObstruction(view, friendlyObstructionPurpose, null);
            }
        }
        this.d.a(view, friendlyObstructionPurpose);
    }

    @Override // com.inmobi.media.AbstractC2762fo
    public final View b() {
        return this.d.b();
    }

    @Override // com.inmobi.media.AbstractC2762fo
    public final View c() {
        InterfaceC3213x9 interfaceC3213x9 = this.f;
        if (interfaceC3213x9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("Jf", "TAG");
            ((C3239y9) interfaceC3213x9).c("Jf", "inflateView called");
        }
        return this.d.c();
    }

    @Override // com.inmobi.media.AbstractC2762fo
    public final void d() {
        try {
            InterfaceC3213x9 interfaceC3213x9 = this.f;
            if (interfaceC3213x9 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("Jf", "TAG");
                ((C3239y9) interfaceC3213x9).a("Jf", "stopTrackingForImpression");
            }
            InterfaceC2765g1 interfaceC2765g1 = this.e;
            if (interfaceC2765g1 != null) {
                C3219xf c3219xf = (C3219xf) interfaceC2765g1;
                AdSession adSession = c3219xf.f;
                if (adSession != null) {
                    adSession.finish();
                }
                c3219xf.f = null;
                c3219xf.e = (byte) 3;
                c3219xf.c = null;
            }
        } catch (Exception e) {
            InterfaceC3213x9 interfaceC3213x10 = this.f;
            if (interfaceC3213x10 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("Jf", "TAG");
                ((C3239y9) interfaceC3213x10).b("Jf", "Exception in stopTrackingForImpression with message : " + e.getMessage());
            }
        } finally {
            this.d.d();
        }
    }

    @Override // com.inmobi.media.AbstractC2762fo
    public final void a(View view) {
        AdSession adSession;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(view, "childView");
        InterfaceC2765g1 interfaceC2765g1 = this.e;
        if (interfaceC2765g1 != null) {
            C3219xf c3219xf = (C3219xf) interfaceC2765g1;
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(view, "childView");
            if (C3219xf.a(c3219xf.e) && (adSession = c3219xf.f) != null) {
                adSession.removeFriendlyObstruction(view);
            }
        }
        this.d.a(view);
    }

    @Override // com.inmobi.media.AbstractC2762fo
    public final void a(Map map) {
        InterfaceC3213x9 interfaceC3213x9 = this.f;
        if (interfaceC3213x9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("Jf", "TAG");
            ((C3239y9) interfaceC3213x9).a("Jf", "startTrackingForImpression");
        }
        try {
            if (this.c.getViewability().getOmidConfig().isOmidEnabled()) {
                Rf.a.getClass();
                if (Omid.isActive()) {
                    View viewB = this.d.b();
                    WebView webView = viewB instanceof WebView ? (WebView) viewB : null;
                    if (webView != null) {
                        InterfaceC3213x9 interfaceC3213x10 = this.f;
                        if (interfaceC3213x10 != null) {
                            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("Jf", "TAG");
                            ((C3239y9) interfaceC3213x10).a("Jf", "creating OMSDK session");
                        }
                        InterfaceC2765g1 interfaceC2765g1 = this.e;
                        if (interfaceC2765g1 != null) {
                            ((C3219xf) interfaceC2765g1).a(webView, map);
                        }
                    }
                }
            }
        } catch (Exception e) {
            InterfaceC3213x9 interfaceC3213x11 = this.f;
            if (interfaceC3213x11 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("Jf", "TAG");
                ((C3239y9) interfaceC3213x11).b("Jf", "Exception in startTrackingForImpression with message : " + e.getMessage());
            }
        } finally {
            this.d.a(map);
        }
    }

    @Override // com.inmobi.media.AbstractC2762fo
    public final void a(Context context, byte b) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        this.d.a(context, b);
    }

    @Override // com.inmobi.media.AbstractC2762fo
    public final void a() {
        InterfaceC3213x9 interfaceC3213x9 = this.f;
        if (interfaceC3213x9 != null) {
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY("Jf", "TAG");
            ((C3239y9) interfaceC3213x9).c("Jf", "destroy");
        }
        WeakReference weakReference = this.b;
        if (weakReference != null) {
            weakReference.clear();
        }
        try {
            this.e = null;
        } catch (Exception e) {
            InterfaceC3213x9 interfaceC3213x10 = this.f;
            if (interfaceC3213x10 != null) {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY("Jf", "TAG");
                ((C3239y9) interfaceC3213x10).a("Jf", "Exception in destroy with message", e);
            }
        } finally {
            this.d.a();
        }
    }
}
