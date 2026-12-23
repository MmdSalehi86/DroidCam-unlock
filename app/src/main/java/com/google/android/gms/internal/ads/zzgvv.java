package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
final class zzgvv extends zzgyg implements Serializable {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Comparator f41846hKqkFVOX;

    public zzgvv(Comparator comparator) {
        this.f41846hKqkFVOX = comparator;
    }

    @Override // com.google.android.gms.internal.ads.zzgyg, java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return this.f41846hKqkFVOX.compare(obj, obj2);
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzgvv) {
            return this.f41846hKqkFVOX.equals(((zzgvv) obj).f41846hKqkFVOX);
        }
        return false;
    }

    public final int hashCode() {
        return this.f41846hKqkFVOX.hashCode();
    }

    public final String toString() {
        return this.f41846hKqkFVOX.toString();
    }
}
