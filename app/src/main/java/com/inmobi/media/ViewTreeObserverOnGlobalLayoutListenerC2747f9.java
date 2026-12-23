package com.inmobi.media;

import android.view.ViewTreeObserver;
import com.inmobi.ads.InMobiBanner;

/* JADX INFO: renamed from: com.inmobi.media.f9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC2747f9 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ InMobiBanner a;

    public ViewTreeObserverOnGlobalLayoutListenerC2747f9(InMobiBanner inMobiBanner) {
        this.a = inMobiBanner;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        C3239y9 c3239y9;
        try {
            if (!this.a.c()) {
                InMobiBanner inMobiBanner = this.a;
                InMobiBanner.access$captureStandardBannerSize(inMobiBanner, N3.b(inMobiBanner.getMeasuredWidth() / R5.b()), N3.b(this.a.getMeasuredHeight() / R5.b()));
            }
            if (this.a.c()) {
                this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
            }
        } catch (Exception e) {
            C2818i2 mAdManager = this.a.getMAdManager();
            if (mAdManager == null || (c3239y9 = mAdManager.f) == null) {
                return;
            }
            String strAccess$getTAG$cp = InMobiBanner.access$getTAG$cp();
            com.dev47apps.obsdroidcam.N.m18281oBRSAaY(strAccess$getTAG$cp, "access$getTAG$cp(...)");
            c3239y9.a(strAccess$getTAG$cp, "InMobiBanner$1.onGlobalLayout() handler threw unexpected error: ", e);
        }
    }
}
