package com.inmobi.ads;

import com.dev47apps.obsdroidcam.N;
import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.media.AbstractC2663c2;
import com.inmobi.media.C2766g2;
import com.inmobi.media.C2818i2;
import com.inmobi.media.Xb;

/* JADX INFO: loaded from: classes2.dex */
public final class d implements PreloadManager {
    public final C2766g2 a;
    public final /* synthetic */ InMobiBanner b;

    public d(InMobiBanner inMobiBanner) {
        this.b = inMobiBanner;
        this.a = new C2766g2(inMobiBanner);
    }

    @Override // com.inmobi.ads.PreloadManager
    public final void load() {
        try {
            C2818i2 mAdManager = this.b.getMAdManager();
            if (mAdManager != null) {
                mAdManager.o();
            }
        } catch (IllegalStateException e) {
            String strAccess$getTAG$cp = InMobiBanner.access$getTAG$cp();
            N.m18281oBRSAaY(strAccess$getTAG$cp, "access$getTAG$cp(...)");
            Xb.a((byte) 1, strAccess$getTAG$cp, e.getMessage());
            AbstractC2663c2 mPubListener = this.b.getMPubListener();
            if (mPubListener != null) {
                mPubListener.a(this.b, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            }
        }
    }

    @Override // com.inmobi.ads.PreloadManager
    public final void preload() {
        this.b.setEnableAutoRefresh(false);
        this.b.a((PublisherCallbacks) this.a, "Preload", false);
    }
}
