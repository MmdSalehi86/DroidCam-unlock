package com.inmobi.media;

import android.view.View;
import com.inmobi.media.ads.nativeAd.InMobiNativeViewData;
import com.inmobi.media.ads.nativeAd.MediaView;

/* JADX INFO: renamed from: com.inmobi.media.jh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2858jh {
    public final InMobiNativeViewData a;
    public final MediaView b;
    public final View c;

    public C2858jh(InMobiNativeViewData inMobiNativeViewData, MediaView mediaView, View view) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiNativeViewData, "pubView");
        this.a = inMobiNativeViewData;
        this.b = mediaView;
        this.c = view;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2858jh)) {
            return false;
        }
        C2858jh c2858jh = (C2858jh) obj;
        return com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.a, c2858jh.a) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.b, c2858jh.b) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.c, c2858jh.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        MediaView mediaView = this.b;
        int iHashCode2 = (iHashCode + (mediaView == null ? 0 : mediaView.hashCode())) * 31;
        View view = this.c;
        return iHashCode2 + (view != null ? view.hashCode() : 0);
    }

    public final String toString() {
        return "PublisherNativeViewData(pubView=" + this.a + ", mediaView=" + this.b + ", adChoice=" + this.c + ")";
    }
}
