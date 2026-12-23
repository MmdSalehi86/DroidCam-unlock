package com.google.android.gms.internal.ads;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
final class zzgyp extends zzgyg implements Serializable {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final zzgyg f41942hKqkFVOX;

    public zzgyp(zzgyg zzgygVar) {
        this.f41942hKqkFVOX = zzgygVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgyg, java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.f41942hKqkFVOX.compare(obj2, obj);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzgyp) {
            return this.f41942hKqkFVOX.equals(((zzgyp) obj).f41942hKqkFVOX);
        }
        return false;
    }

    public final int hashCode() {
        return -this.f41942hKqkFVOX.hashCode();
    }

    public final String toString() {
        return this.f41942hKqkFVOX.toString().concat(".reverse()");
    }
}
