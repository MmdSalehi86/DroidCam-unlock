package com.inmobi.media;

import android.content.Context;
import android.view.View;
import com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.vungle.adsession.media.VT.UnvuQm;
import com.inmobi.media.C2788go;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: renamed from: com.inmobi.media.go, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2788go extends AbstractC2762fo {
    public final GestureDetectorOnGestureListenerC3222xi d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2788go(GestureDetectorOnGestureListenerC3222xi gestureDetectorOnGestureListenerC3222xi) {
        super(gestureDetectorOnGestureListenerC3222xi);
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(gestureDetectorOnGestureListenerC3222xi, "mRenderView");
        this.d = gestureDetectorOnGestureListenerC3222xi;
    }

    @Override // com.inmobi.media.AbstractC2762fo
    public final void a(Map map) {
    }

    public final void b(final View view) {
        this.d.getWebViewFactory().b(new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.Bw
            @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
            public final Object invoke(Object obj) {
                return C2788go.a(view, (com.inmobi.media.Fi) obj);
            }
        });
    }

    @Override // com.inmobi.media.AbstractC2762fo
    public final View c() {
        this.b = new WeakReference(this.d);
        return this.d;
    }

    @Override // com.inmobi.media.AbstractC2762fo
    public final void d() {
    }

    public static final com.dev47apps.obsdroidcam.Ho b(View view, Fi fi) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(fi, "it");
        fi.getViewableAd().a(view);
        U exposureTracker = fi.getExposureTracker();
        if (exposureTracker != null) {
            exposureTracker.b(view);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    @Override // com.inmobi.media.AbstractC2762fo
    public final void a(Context context, byte b) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(context, "context");
    }

    public static final com.dev47apps.obsdroidcam.Ho a(View view, Fi fi) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(fi, "it");
        fi.getViewableAd().a(view, FriendlyObstructionPurpose.OTHER);
        U exposureTracker = fi.getExposureTracker();
        if (exposureTracker != null) {
            exposureTracker.a(view);
        }
        return com.dev47apps.obsdroidcam.Ho.f16996zyhKqkFVOX;
    }

    public final void c(final View view) {
        this.d.getWebViewFactory().b(new InterfaceC1907DjtfZs() { // from class: com.dev47apps.obsdroidcam.Cw
            @Override // com.dev47apps.obsdroidcam.InterfaceC1907DjtfZs
            public final Object invoke(Object obj) {
                return C2788go.b(view, (com.inmobi.media.Fi) obj);
            }
        });
    }

    @Override // com.inmobi.media.AbstractC2762fo
    public final void a(View view, FriendlyObstructionPurpose friendlyObstructionPurpose) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(view, "childView");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(friendlyObstructionPurpose, UnvuQm.ctQvwIJpD);
        Map<View, FriendlyObstructionPurpose> friendlyViews = this.d.getFriendlyViews();
        if (friendlyViews != null) {
            friendlyViews.put(view, friendlyObstructionPurpose);
        }
        U exposureTracker = this.d.getExposureTracker();
        if (exposureTracker != null) {
            exposureTracker.a(view);
        }
        b(view);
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
        c(view);
    }
}
