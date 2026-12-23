package com.vungle.ads.internal.load;

import com.dev47apps.obsdroidcam.N;
import com.vungle.ads.VungleAdSize;
import com.vungle.ads.VungleCSBData;
import com.vungle.ads.internal.model.i3;
import com.vungle.ads.internal.model.p0;
import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public final class b implements Serializable {
    public final i3 a;
    public final p0 b;
    public final VungleAdSize c;
    public final VungleCSBData d;

    public b(i3 i3Var, p0 p0Var, VungleAdSize vungleAdSize, VungleCSBData vungleCSBData) {
        N.m18278jtfZsNJMlC(i3Var, "placement");
        this.a = i3Var;
        this.b = p0Var;
        this.c = vungleAdSize;
        this.d = vungleCSBData;
    }

    public final p0 a() {
        return this.b;
    }

    public final VungleCSBData b() {
        return this.d;
    }

    public final i3 c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && N.m18265EcrQTnpuWeUzy(b.class, obj.getClass())) {
            b bVar = (b) obj;
            if (!N.m18265EcrQTnpuWeUzy(this.a.b(), bVar.a.b()) || !N.m18265EcrQTnpuWeUzy(this.c, bVar.c)) {
                return false;
            }
            p0 p0Var = this.b;
            if (p0Var != null) {
                if (!N.m18265EcrQTnpuWeUzy(p0Var, bVar.b)) {
                    return false;
                }
            } else if (bVar.b != null) {
                return false;
            }
            VungleCSBData vungleCSBData = this.d;
            VungleCSBData vungleCSBData2 = bVar.d;
            if (vungleCSBData != null) {
                return N.m18265EcrQTnpuWeUzy(vungleCSBData, vungleCSBData2);
            }
            if (vungleCSBData2 == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.a.a.hashCode() * 31;
        VungleAdSize vungleAdSize = this.c;
        int iHashCode2 = (iHashCode + (vungleAdSize != null ? vungleAdSize.hashCode() : 0)) * 31;
        p0 p0Var = this.b;
        int iHashCode3 = (iHashCode2 + (p0Var != null ? p0Var.hashCode() : 0)) * 31;
        VungleCSBData vungleCSBData = this.d;
        return iHashCode3 + (vungleCSBData != null ? vungleCSBData.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("AdRequest{placementId='");
        sbA.append(this.a.a);
        sbA.append("', adMarkup=");
        sbA.append(this.b);
        sbA.append(", requestAdSize=");
        sbA.append(this.c);
        sbA.append(", csbData=");
        sbA.append(this.d);
        sbA.append('}');
        return sbA.toString();
    }
}
