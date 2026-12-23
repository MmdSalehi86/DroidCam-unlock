package com.vungle.ads.internal.model;

import com.dev47apps.obsdroidcam.N;

/* JADX INFO: loaded from: classes3.dex */
public final class c3 {
    public final String a;
    public final boolean b;
    public final boolean c;

    public c3(String str, boolean z, boolean z2) {
        N.m18278jtfZsNJMlC(str, "description");
        this.a = str;
        this.b = z;
        this.c = z2;
    }

    public final boolean a() {
        return this.b;
    }

    public final boolean b() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c3)) {
            return false;
        }
        c3 c3Var = (c3) obj;
        return N.m18265EcrQTnpuWeUzy(this.a, c3Var.a) && this.b == c3Var.b && this.c == c3Var.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        boolean z = this.b;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int i = (iHashCode + r1) * 31;
        boolean z2 = this.c;
        return i + (z2 ? 1 : z2);
    }

    public final String toString() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("ErrorInfo(description=");
        sbA.append(this.a);
        sbA.append(", errorIsTerminal=");
        sbA.append(this.b);
        sbA.append(", isRetryCode=");
        sbA.append(this.c);
        sbA.append(')');
        return sbA.toString();
    }

    public /* synthetic */ c3(String str, boolean z, boolean z2, int i) {
        this(str, (i & 2) != 0 ? false : z, (i & 4) != 0 ? false : z2);
    }
}
