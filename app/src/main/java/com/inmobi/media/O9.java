package com.inmobi.media;

import android.content.Context;
import android.view.View;
import com.dev47apps.obsdroidcam.InterfaceC1049p2;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class O9 extends AbstractC2762fo {
    public final Fi d;
    public final C3237y7 e;
    public final C3239y9 f;
    public final String g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O9(Fi fi, Fi fi2, C3237y7 c3237y7, C3239y9 c3239y9) {
        super(fi);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(fi, "container");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(fi2, "renderView");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(c3237y7, "htmlAdTracker");
        this.d = fi2;
        this.e = c3237y7;
        this.f = c3239y9;
        this.g = O9.class.getSimpleName();
    }

    @Override // com.inmobi.media.AbstractC2762fo
    public final void a(Map map) {
        View viewB;
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            String str = this.g;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "tag");
            c3239y9.a(str, "startTrackingForImpression with " + (map != null ? Integer.valueOf(map.size()) : null) + " friendly views");
        }
        this.d.setFriendlyViews(map);
        C3239y9 c3239y10 = this.f;
        if (c3239y10 != null) {
            String str2 = this.g;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "tag");
            c3239y10.a(str2, "startTrackingVisibility");
        }
        GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi = this.a;
        Fi fi = gestureDetectorOnGestureListenerC3222xi instanceof Fi ? (Fi) gestureDetectorOnGestureListenerC3222xi : null;
        if (fi == null) {
            return;
        }
        C3237y7 c3237y7 = this.e;
        View viewB2 = b();
        if (viewB2 == null || (viewB = b()) == null) {
            return;
        }
        c3237y7.a(viewB2, viewB, fi.getVISIBILITY_CHANGE_LISTENER(), this.c.getViewability(), true);
    }

    @Override // com.inmobi.media.AbstractC2762fo
    public final View c() {
        this.b = new WeakReference(this.d);
        return this.d;
    }

    @Override // com.inmobi.media.AbstractC2762fo
    public final void d() {
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            String str = this.g;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "tag");
            c3239y9.a(str, "stopTrackingForImpression");
        }
        C3239y9 c3239y10 = this.f;
        if (c3239y10 != null) {
            String str2 = this.g;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "tag");
            c3239y10.a(str2, "stopTrackingForVisibility");
        }
        C3237y7 c3237y7 = this.e;
        View viewB = b();
        if (viewB == null) {
            return;
        }
        c3237y7.b(viewB);
    }

    @Override // com.inmobi.media.AbstractC2762fo
    public final void a(View view, FriendlyObstructionPurpose friendlyObstructionPurpose) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(view, "childView");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(friendlyObstructionPurpose, "obstructionCode");
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            String str = this.g;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "tag");
            c3239y9.a(str, "addFriendlyView - childView: " + view + ", obstructionCode: " + friendlyObstructionPurpose);
        }
        Map<View, FriendlyObstructionPurpose> friendlyViews = this.d.getFriendlyViews();
        if (friendlyViews != null) {
            friendlyViews.put(view, friendlyObstructionPurpose);
        }
        U exposureTracker = this.d.getExposureTracker();
        if (exposureTracker != null) {
            exposureTracker.a(view);
        }
    }

    @Override // com.inmobi.media.AbstractC2762fo
    public final void a(View view) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(view, "childView");
        Map<View, FriendlyObstructionPurpose> friendlyViews = this.d.getFriendlyViews();
        if (friendlyViews != null) {
            friendlyViews.remove(view);
        }
        U exposureTracker = this.d.getExposureTracker();
        if (exposureTracker != null) {
            exposureTracker.b(view);
        }
    }

    @Override // com.inmobi.media.AbstractC2762fo
    public final void a(Context context, byte b) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            String str = this.g;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "tag");
            c3239y9.a(str, "onActivityStateChanged - state - " + ((int) b));
        }
        try {
            if (b == 0) {
                this.e.a();
                return;
            }
            if (b == 1) {
                C3237y7 c3237y7 = this.e;
                InterfaceC3213x9 interfaceC3213x9 = c3237y7.f;
                if (interfaceC3213x9 != null) {
                    ((C3239y9) interfaceC3213x9).c("HtmlAdTracker", "onActivityStopped");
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
                    return;
                }
                return;
            }
            if (b == 2) {
                C3237y7 c3237y8 = this.e;
                InterfaceC3213x9 interfaceC3213x10 = c3237y8.f;
                if (interfaceC3213x10 != null) {
                    ((C3239y9) interfaceC3213x10).c("HtmlAdTracker", "onActivityDestroyed");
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
                return;
            }
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(this.g, "tag");
        } catch (Exception e) {
            C3239y9 c3239y10 = this.f;
            if (c3239y10 != null) {
                String str2 = this.g;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "tag");
                c3239y10.b(str2, "Exception in onActivityStateChanged with message : " + e.getMessage());
            }
            InterfaceC1049p2 interfaceC1049p2 = AbstractC2619aa.a;
            AbstractC3109t9.a(e);
        }
    }

    @Override // com.inmobi.media.AbstractC2762fo
    public final void a() {
        C3239y9 c3239y9 = this.f;
        if (c3239y9 != null) {
            String str = this.g;
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str, "tag");
            c3239y9.a(str, "destroy");
        }
        if (b() != null) {
            C3239y9 c3239y10 = this.f;
            if (c3239y10 != null) {
                String str2 = this.g;
                com.dev47apps.obsdroidcam.N.m18281oBRSAaY(str2, "tag");
                c3239y10.a(str2, "stopTrackingForVisibility");
            }
            C3237y7 c3237y7 = this.e;
            View viewB = b();
            if (viewB != null) {
                c3237y7.b(viewB);
            }
        }
        WeakReference weakReference = this.b;
        if (weakReference != null) {
            weakReference.clear();
        }
    }
}
