package com.inmobi.media;

import com.google.android.gms.ads.mediation.customevent.BrR.MQgzfL;

/* JADX INFO: renamed from: com.inmobi.media.ij, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2834ij {
    public final int a;
    public final int b;
    public final int c;

    public C2834ij(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.c = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2834ij)) {
            return false;
        }
        C2834ij c2834ij = (C2834ij) obj;
        return this.a == c2834ij.a && this.b == c2834ij.b && this.c == c2834ij.c;
    }

    public final int hashCode() {
        return this.c + Ai.a(this.b, this.a * 31, 31);
    }

    public final String toString() {
        return "SemVer(major=" + this.a + MQgzfL.tEhCXczhNtG + this.b + ", patch=" + this.c + ")";
    }
}
