package com.inmobi.media;

import android.view.View;
import com.dev47apps.obsdroidcam.AbstractC1606lCixm;
import com.inmobi.media.ads.nativeAd.InMobiNativeImage;
import com.inmobi.media.ads.nativeAd.MediaView;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.inmobi.media.pe, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3011pe {
    public final String a;
    public final String b;
    public final InMobiNativeImage c;
    public final String d;
    public final JSONObject e;
    public final String f;
    public final Float g;
    public final boolean h;
    public final MediaView i;
    public final View j;

    public C3011pe(String str, String str2, InMobiNativeImage inMobiNativeImage, String str3, JSONObject jSONObject, String str4, Float f, boolean z, MediaView mediaView, View view) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(inMobiNativeImage, "iconImage");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(jSONObject, "extras");
        this.a = str;
        this.b = str2;
        this.c = inMobiNativeImage;
        this.d = str3;
        this.e = jSONObject;
        this.f = str4;
        this.g = f;
        this.h = z;
        this.i = mediaView;
        this.j = view;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3011pe)) {
            return false;
        }
        C3011pe c3011pe = (C3011pe) obj;
        return com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.a, c3011pe.a) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.b, c3011pe.b) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.c, c3011pe.c) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.d, c3011pe.d) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.e, c3011pe.e) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.f, c3011pe.f) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.g, c3011pe.g) && this.h == c3011pe.h && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.i, c3011pe.i) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.j, c3011pe.j);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (this.c.hashCode() + ((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
        String str3 = this.d;
        int iHashCode3 = (this.e.hashCode() + ((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31)) * 31;
        String str4 = this.f;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Float f = this.g;
        int iM22674zyhKqkFVOX = (AbstractC1606lCixm.m22674zyhKqkFVOX(this.h) + ((iHashCode4 + (f == null ? 0 : f.hashCode())) * 31)) * 31;
        MediaView mediaView = this.i;
        int iHashCode5 = (iM22674zyhKqkFVOX + (mediaView == null ? 0 : mediaView.hashCode())) * 31;
        View view = this.j;
        return iHashCode5 + (view != null ? view.hashCode() : 0);
    }

    public final String toString() {
        return "NativePubData(title=" + this.a + ", description=" + this.b + ", iconImage=" + this.c + ", ctaText=" + this.d + ", extras=" + this.e + ", sponsored=" + this.f + ", adRating=" + this.g + ", isVideo=" + this.h + ", mediaView=" + this.i + ", adChoiceIcon=" + this.j + ")";
    }
}
