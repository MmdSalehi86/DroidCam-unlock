package com.vungle.ads.internal.bidding;

import com.dev47apps.obsdroidcam.N;
import com.iab.omid.library.vungle.internal.l;

/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public final String a;
    public final String b;

    public b(String str, String str2) {
        N.m18278jtfZsNJMlC(str, "bidToken");
        N.m18278jtfZsNJMlC(str2, "errorMessage");
        this.a = str;
        this.b = str2;
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return N.m18265EcrQTnpuWeUzy(this.a, bVar.a) && N.m18265EcrQTnpuWeUzy(this.b, bVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sbA = l.a("BiddingTokenInfo(bidToken=");
        sbA.append(this.a);
        sbA.append(", errorMessage=");
        sbA.append(this.b);
        sbA.append(')');
        return sbA.toString();
    }
}
