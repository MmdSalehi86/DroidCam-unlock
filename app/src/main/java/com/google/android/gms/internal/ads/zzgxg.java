package com.google.android.gms.internal.ads;

import java.io.Serializable;
import java.util.Comparator;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
final class zzgxg extends zzgyg implements Serializable {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Comparator f41902hKqkFVOX;

    public zzgxg(Comparator comparator) {
        this.f41902hKqkFVOX = comparator;
    }

    @Override // com.google.android.gms.internal.ads.zzgyg, java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        Iterator it = ((Iterable) obj).iterator();
        Iterator it2 = ((Iterable) obj2).iterator();
        while (it.hasNext()) {
            if (!it2.hasNext()) {
                return 1;
            }
            int iCompare = this.f41902hKqkFVOX.compare(it.next(), it2.next());
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return it2.hasNext() ? -1 : 0;
    }

    @Override // java.util.Comparator
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzgxg) {
            return this.f41902hKqkFVOX.equals(((zzgxg) obj).f41902hKqkFVOX);
        }
        return false;
    }

    public final int hashCode() {
        return this.f41902hKqkFVOX.hashCode() ^ 2075626741;
    }

    public final String toString() {
        return this.f41902hKqkFVOX.toString().concat(".lexicographical()");
    }
}
