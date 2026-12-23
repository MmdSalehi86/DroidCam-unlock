package com.inmobi.media;

import androidx.constraintlayout.core.WsgW.JmghxPSwNM;
import com.dev47apps.obsdroidcam.AbstractC1606lCixm;
import com.dev47apps.obsdroidcam.AbstractC1659xb2d4d68a;
import com.inmobi.ads.core.JI.hMPwF;
import java.util.Map;

/* JADX INFO: renamed from: com.inmobi.media.n0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2945n0 {
    public final String a;
    public final Map b;
    public final long c;
    public final String d;
    public final String e;
    public final Map f;
    public final String g;
    public final boolean h;

    public C2945n0(String str, Map map, long j, String str2, String str3, Map map2, String str4, boolean z) {
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str, "clientRequestId");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("im", "integrationTypeString");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC(str2, "monetizationContext");
        com.dev47apps.obsdroidcam.N.m18278jtfZsNJMlC("unifiedSdkJson", "adFormat");
        this.a = str;
        this.b = map;
        this.c = j;
        this.d = str2;
        this.e = str3;
        this.f = map2;
        this.g = str4;
        this.h = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2945n0)) {
            return false;
        }
        C2945n0 c2945n0 = (C2945n0) obj;
        return com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.a, c2945n0.a) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("im", "im") && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.b, c2945n0.b) && this.c == c2945n0.c && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.d, c2945n0.d) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.e, c2945n0.e) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy("unifiedSdkJson", "unifiedSdkJson") && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.f, c2945n0.f) && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(this.g, c2945n0.g) && this.h == c2945n0.h && com.dev47apps.obsdroidcam.N.m18265EcrQTnpuWeUzy(null, null);
    }

    public final int hashCode() {
        int iHashCode = ((this.a.hashCode() * 31) + 3364) * 31;
        Map map = this.b;
        int iHashCode2 = (this.d.hashCode() + ((AbstractC1659xb2d4d68a.m22785zyhKqkFVOX(this.c) + ((iHashCode + (map == null ? 0 : map.hashCode())) * 31)) * 31)) * 31;
        String str = this.e;
        int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + 1309392464) * 31;
        Map map2 = this.f;
        int iHashCode4 = (iHashCode3 + (map2 == null ? 0 : map2.hashCode())) * 31;
        String str2 = this.g;
        return (AbstractC1606lCixm.m22674zyhKqkFVOX(this.h) + ((iHashCode4 + (str2 != null ? str2.hashCode() : 0)) * 31)) * 31;
    }

    public final String toString() {
        return hMPwF.IdjNHmz + this.a + ", integrationTypeString=im, extras=" + this.b + ", imPlacementId=" + this.c + ", monetizationContext=" + this.d + ", adType=" + this.e + ", adFormat=" + JmghxPSwNM.GyeQSBxOOv + ", adSpecificRequestParams=" + this.f + ", keywords=" + this.g + ", isApplicationMutedByPub=" + this.h + ", extraInfo=" + ((Object) null) + ")";
    }
}
