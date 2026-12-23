package com.inmobi.media;

import androidx.appcompat.graphics.drawable.bSRh.WjRk;
import androidx.emoji2.fD.IlwauBJaofeFM;
import com.applovin.shadow.okio.internal.Buffer;
import com.dev47apps.obsdroidcam.AbstractC1606lCixm;
import com.dev47apps.obsdroidcam.AbstractC1659xb2d4d68a;
import com.inmobi.ads.WatermarkData;
import com.inmobi.media.ads.network.common.model.AdQualityControl;
import com.vungle.ads.internal.util.fsu.Rmgpdv;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* JADX INFO: renamed from: com.inmobi.media.o0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2971o0 {
    public final String a;
    public final boolean b;
    public final long c;
    public final boolean d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final AbstractC2920m1 i;
    public final String j;
    public final LinkedHashMap k;
    public final Boolean l;
    public final WatermarkData m;
    public final AdQualityControl n;
    public final byte o;
    public final LinkedHashSet p;
    public final String q;
    public final String r;
    public final Bi s;
    public final C3239y9 t;

    public C2971o0(String str, boolean z, long j, boolean z2, String str2, String str3, String str4, String str5, AbstractC2920m1 abstractC2920m1, String str6, LinkedHashMap linkedHashMap, Boolean bool, WatermarkData watermarkData, AdQualityControl adQualityControl, byte b, LinkedHashSet linkedHashSet, String str7, String str8, Bi bi, C3239y9 c3239y9) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str8, "landingScheme");
        this.a = str;
        this.b = z;
        this.c = j;
        this.d = z2;
        this.e = str2;
        this.f = str3;
        this.g = str4;
        this.h = str5;
        this.i = abstractC2920m1;
        this.j = str6;
        this.k = linkedHashMap;
        this.l = bool;
        this.m = watermarkData;
        this.n = adQualityControl;
        this.o = b;
        this.p = linkedHashSet;
        this.q = str7;
        this.r = str8;
        this.s = bi;
        this.t = c3239y9;
    }

    public static C2971o0 a(C2971o0 c2971o0, Bi bi, int i) {
        String str = c2971o0.a;
        boolean z = c2971o0.b;
        long j = c2971o0.c;
        boolean z2 = c2971o0.d;
        String str2 = c2971o0.e;
        String str3 = c2971o0.f;
        String str4 = c2971o0.g;
        String str5 = c2971o0.h;
        String str6 = c2971o0.j;
        LinkedHashMap linkedHashMap = c2971o0.k;
        Boolean bool = c2971o0.l;
        WatermarkData watermarkData = (i & Buffer.SEGMENTING_THRESHOLD) != 0 ? c2971o0.m : null;
        AdQualityControl adQualityControl = c2971o0.n;
        byte b = c2971o0.o;
        LinkedHashSet linkedHashSet = c2971o0.p;
        String str7 = c2971o0.q;
        String str8 = c2971o0.r;
        Bi bi2 = (i & 524288) != 0 ? c2971o0.s : bi;
        C3239y9 c3239y9 = c2971o0.t;
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str8, "landingScheme");
        return new C2971o0(str, z, j, z2, str2, str3, str4, str5, null, str6, linkedHashMap, bool, watermarkData, adQualityControl, b, linkedHashSet, str7, str8, bi2, c3239y9);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2971o0)) {
            return false;
        }
        C2971o0 c2971o0 = (C2971o0) obj;
        return com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.a, c2971o0.a) && this.b == c2971o0.b && this.c == c2971o0.c && this.d == c2971o0.d && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.e, c2971o0.e) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.f, c2971o0.f) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.g, c2971o0.g) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.h, c2971o0.h) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.i, c2971o0.i) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.j, c2971o0.j) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.k, c2971o0.k) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.l, c2971o0.l) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.m, c2971o0.m) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.n, c2971o0.n) && this.o == c2971o0.o && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.p, c2971o0.p) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.q, c2971o0.q) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.r, c2971o0.r) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.s, c2971o0.s) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.t, c2971o0.t);
    }

    public final int hashCode() {
        String str = this.a;
        int iM22674zyhKqkFVOX = (AbstractC1606lCixm.m22674zyhKqkFVOX(this.d) + ((AbstractC1659xb2d4d68a.m22785zyhKqkFVOX(this.c) + ((AbstractC1606lCixm.m22674zyhKqkFVOX(this.b) + ((str == null ? 0 : str.hashCode()) * 31)) * 31)) * 31)) * 31;
        String str2 = this.e;
        int iHashCode = (iM22674zyhKqkFVOX + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f;
        int iHashCode2 = (this.g.hashCode() + ((iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31)) * 31;
        String str4 = this.h;
        int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
        AbstractC2920m1 abstractC2920m1 = this.i;
        int iHashCode4 = (iHashCode3 + (abstractC2920m1 == null ? 0 : abstractC2920m1.hashCode())) * 31;
        String str5 = this.j;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        LinkedHashMap linkedHashMap = this.k;
        int iHashCode6 = (this.l.hashCode() + ((iHashCode5 + (linkedHashMap == null ? 0 : linkedHashMap.hashCode())) * 31)) * 31;
        WatermarkData watermarkData = this.m;
        int iHashCode7 = (iHashCode6 + (watermarkData == null ? 0 : watermarkData.hashCode())) * 31;
        AdQualityControl adQualityControl = this.n;
        int iHashCode8 = (this.p.hashCode() + ((this.o + ((iHashCode7 + (adQualityControl == null ? 0 : adQualityControl.hashCode())) * 31)) * 31)) * 31;
        String str6 = this.q;
        int iHashCode9 = (this.r.hashCode() + ((AbstractC1606lCixm.m22674zyhKqkFVOX(false) + ((iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31)) * 31)) * 31;
        Bi bi = this.s;
        int iHashCode10 = (iHashCode9 + (bi == null ? 0 : bi.hashCode())) * 31;
        C3239y9 c3239y9 = this.t;
        return AbstractC1659xb2d4d68a.m22785zyhKqkFVOX(-1L) + ((iHashCode10 + (c3239y9 != null ? c3239y9.hashCode() : 0)) * 31);
    }

    public final String toString() {
        String str = this.a;
        boolean z = this.b;
        long j = this.c;
        boolean z2 = this.d;
        String str2 = this.e;
        String str3 = this.f;
        String str4 = this.g;
        String str5 = this.h;
        AbstractC2920m1 abstractC2920m1 = this.i;
        String str6 = this.j;
        LinkedHashMap linkedHashMap = this.k;
        Boolean bool = this.l;
        WatermarkData watermarkData = this.m;
        AdQualityControl adQualityControl = this.n;
        byte b = this.o;
        return "AdMetaData(adType=" + str + ", isImmersiveMode=" + z + IlwauBJaofeFM.yXGZErK + j + ", allowAutoRedirection=" + z2 + ", creativeId=" + str2 + WjRk.HnxGIpTiU + str3 + ", markupTypeAdUnit=" + str4 + ", adSize=" + str5 + Rmgpdv.CVNmk + abstractC2920m1 + ", contentURL=" + str6 + ", telemetryManagerMap=" + linkedHashMap + ", isHardwareAccelerationDisabled=" + bool + ", watermarkData=" + watermarkData + ", adQualityControl=" + adQualityControl + ", placementType=" + ((int) b) + ", viewabilityTrackers=" + this.p + ", impressionId=" + this.q + ", isInAppBrowser=false, landingScheme=" + this.r + ", renderViewMetaData=" + this.s + ", logger=" + this.t + ", viewTouchTimestamp=-1)";
    }
}
