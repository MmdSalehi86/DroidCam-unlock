package com.inmobi.media;

import android.content.Context;
import android.view.View;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import com.inmobi.media.core.config.models.AdConfig;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class N9 extends AbstractC2762fo {
    public final C2788go d;
    public final C3237y7 e;
    public final InterfaceC3213x9 f;
    public final String g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N9(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi, C2788go c2788go, C3237y7 c3237y7, InterfaceC3213x9 interfaceC3213x9) {
        super(gestureDetectorOnGestureListenerC3222xi);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "container");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c2788go, "mViewableAd");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3237y7, "htmlAdTracker");
        this.d = c2788go;
        this.e = c3237y7;
        this.f = interfaceC3213x9;
        this.g = N9.class.getSimpleName();
    }

    @Override // com.inmobi.media.AbstractC2762fo
    public final void a(Map map) {
        InterfaceC3213x9 interfaceC3213x9 = this.f;
        if (interfaceC3213x9 != null) {
            String str = this.g;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "startTrackingForImpression with " + (map != null ? Integer.valueOf(map.size()) : null) + " friendly views");
        }
        View viewB = this.d.b();
        if (viewB != null) {
            InterfaceC3213x9 interfaceC3213x10 = this.f;
            if (interfaceC3213x10 != null) {
                String str2 = this.g;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
                ((C3239y9) interfaceC3213x10).a(str2, "start tracking");
            }
            AdConfig.ViewabilityConfig viewability = this.c.getViewability();
            GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = this.a;
            com.dev47apps.obsdroidcam.N.m18267RSAaYb(gestureDetectorOnGestureListenerC3222xi, "null cannot be cast to non-null type com.inmobi.ads.containers.RenderView");
            gestureDetectorOnGestureListenerC3222xi.setFriendlyViews(map);
            C3237y7 c3237y7 = this.e;
            c3237y7.getClass();
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(viewB, "view");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(viewB, "token");
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(viewability, "viewabilityConfig");
            InterfaceC3213x9 interfaceC3213x11 = c3237y7.f;
            if (interfaceC3213x11 != null) {
                ((C3239y9) interfaceC3213x11).c("HtmlAdTracker", "startTrackingForImpression");
            }
            if (c3237y7.a == 0) {
                InterfaceC3213x9 interfaceC3213x12 = c3237y7.f;
                if (interfaceC3213x12 != null) {
                    ((C3239y9) interfaceC3213x12).b("HtmlAdTracker", "impression type is loaded. return");
                }
            } else if (com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(c3237y7.b, "video") || com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(c3237y7.b, "audio")) {
                InterfaceC3213x9 interfaceC3213x13 = c3237y7.f;
                if (interfaceC3213x13 != null) {
                    ((C3239y9) interfaceC3213x13).b("HtmlAdTracker", "creative type is video and audio. return");
                }
            } else {
                R8 r8A = c3237y7.a(c3237y7.a, viewability);
                InterfaceC3213x9 interfaceC3213x14 = c3237y7.f;
                if (interfaceC3213x14 != null) {
                    ((C3239y9) interfaceC3213x14).c("HtmlAdTracker", "impression tracker add view");
                }
                int i = c3237y7.d;
                int i2 = c3237y7.c;
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(viewB, "view");
                com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(viewB, "token");
                P8 p8 = (P8) r8A.a.get(viewB);
                if (!com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(p8 != null ? p8.a : null, viewB)) {
                    com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(viewB, "view");
                    r8A.a.remove(viewB);
                    r8A.b.remove(viewB);
                    r8A.c.a(viewB);
                    r8A.a.put(viewB, new P8(viewB, i, i2));
                    C2643b8 c2643b8 = r8A.c;
                    c2643b8.getClass();
                    com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(viewB, "view");
                    c2643b8.a(viewB, viewB, viewB, i);
                }
            }
            this.e.a(viewB, viewB, gestureDetectorOnGestureListenerC3222xi.getVISIBILITY_CHANGE_LISTENER(), viewability, false);
            this.d.getClass();
        }
    }

    @Override // com.inmobi.media.AbstractC2762fo
    public final View b() {
        return this.d.b();
    }

    @Override // com.inmobi.media.AbstractC2762fo
    public final View c() {
        return this.d.c();
    }

    @Override // com.inmobi.media.AbstractC2762fo
    public final void d() {
        InterfaceC3213x9 interfaceC3213x9 = this.f;
        if (interfaceC3213x9 != null) {
            String str = this.g;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "stopTrackingForImpression");
        }
        View viewB = this.d.b();
        if (viewB != null) {
            this.e.a(viewB);
            this.d.getClass();
        }
    }

    @Override // com.inmobi.media.AbstractC2762fo
    public final void a(View view, FriendlyObstructionPurpose friendlyObstructionPurpose) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(view, "childView");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(friendlyObstructionPurpose, "obstructionCode");
        if (view instanceof Fi) {
            InterfaceC3213x9 interfaceC3213x9 = this.f;
            if (interfaceC3213x9 != null) {
                String str = this.g;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
                ((C3239y9) interfaceC3213x9).a(str, "Ignoring RenderViewSibling as friendly view");
                return;
            }
            return;
        }
        InterfaceC3213x9 interfaceC3213x10 = this.f;
        if (interfaceC3213x10 != null) {
            String str2 = this.g;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
            ((C3239y9) interfaceC3213x10).a(str2, "Adding friendly view: " + view.getClass().getSimpleName() + " with obstruction code: " + friendlyObstructionPurpose);
        }
        this.d.a(view, friendlyObstructionPurpose);
    }

    @Override // com.inmobi.media.AbstractC2762fo
    public final void a(View view) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(view, "childView");
        if (view instanceof Fi) {
            return;
        }
        this.d.a(view);
    }

    @Override // com.inmobi.media.AbstractC2762fo
    public final void a(Context context, byte b) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        InterfaceC3213x9 interfaceC3213x9 = this.f;
        if (interfaceC3213x9 != null) {
            String str = this.g;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "onActivityStateChanged - state - " + ((int) b));
        }
        try {
            if (b == 0) {
                this.e.a();
            } else if (b == 1) {
                C3237y7 c3237y7 = this.e;
                InterfaceC3213x9 interfaceC3213x10 = c3237y7.f;
                if (interfaceC3213x10 != null) {
                    ((C3239y9) interfaceC3213x10).c("HtmlAdTracker", "onActivityStopped");
                }
                R8 r8 = c3237y7.g;
                if (r8 != null) {
                    com.dev47apps.obsdroidcam.N.m18281oBRSAaY(r8.d, "TAG");
                    r8.c.a();
                    r8.e.removeCallbacksAndMessages(null);
                    r8.b.clear();
                }
                C2643b8 c2643b8 = c3237y7.h;
                if (c2643b8 != null) {
                    c2643b8.e();
                }
            } else if (b == 2) {
                C3237y7 c3237y8 = this.e;
                InterfaceC3213x9 interfaceC3213x11 = c3237y8.f;
                if (interfaceC3213x11 != null) {
                    ((C3239y9) interfaceC3213x11).c("HtmlAdTracker", "onActivityDestroyed");
                }
                R8 r9 = c3237y8.g;
                if (r9 != null) {
                    r9.a.clear();
                    r9.b.clear();
                    r9.c.a();
                    r9.e.removeMessages(0);
                    r9.c.b();
                }
                c3237y8.g = null;
                C2643b8 c2643b9 = c3237y8.h;
                if (c2643b9 != null) {
                    c2643b9.b();
                }
                c3237y8.h = null;
            } else {
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(this.g, "TAG");
            }
            this.d.getClass();
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        } catch (Exception e) {
            InterfaceC3213x9 interfaceC3213x12 = this.f;
            if (interfaceC3213x12 != null) {
                String str2 = this.g;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "TAG");
                ((C3239y9) interfaceC3213x12).b(str2, "Exception in onActivityStateChanged with message : " + e.getMessage());
            }
            InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
            AbstractC2619aa.a(new Q2(e));
        } finally {
            this.d.getClass();
            com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        }
    }

    @Override // com.inmobi.media.AbstractC2762fo
    public final void a() {
        InterfaceC3213x9 interfaceC3213x9 = this.f;
        if (interfaceC3213x9 != null) {
            String str = this.g;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "TAG");
            ((C3239y9) interfaceC3213x9).a(str, "destroy");
        }
        View viewB = this.d.b();
        if (viewB != null) {
            this.e.a(viewB);
            this.e.b(viewB);
        }
        WeakReference weakReference = this.b;
        if (weakReference != null) {
            weakReference.clear();
        }
        WeakReference weakReference2 = this.d.b;
        if (weakReference2 != null) {
            weakReference2.clear();
        }
    }
}
