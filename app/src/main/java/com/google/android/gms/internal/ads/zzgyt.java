package com.google.android.gms.internal.ads;

import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes2.dex */
final class zzgyt extends zzgys implements SortedSet {
    public zzgyt(SortedSet sortedSet, zzgtk zzgtkVar) {
        super(sortedSet, zzgtkVar);
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return ((SortedSet) this.f41822hKqkFVOX).comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        Iterator it = this.f41822hKqkFVOX.iterator();
        it.getClass();
        zzgtk zzgtkVar = this.f41821EcrQTnpuWeUz;
        zzgtkVar.getClass();
        while (it.hasNext()) {
            Object next = it.next();
            if (zzgtkVar.mo28890RSAaYb(next)) {
                return next;
            }
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.SortedSet
    public final SortedSet headSet(Object obj) {
        return new zzgyt(((SortedSet) this.f41822hKqkFVOX).headSet(obj), this.f41821EcrQTnpuWeUz);
    }

    @Override // java.util.SortedSet
    public final Object last() {
        SortedSet sortedSetHeadSet = (SortedSet) this.f41822hKqkFVOX;
        while (true) {
            zzgtk zzgtkVar = this.f41821EcrQTnpuWeUz;
            Object objLast = sortedSetHeadSet.last();
            if (zzgtkVar.mo28890RSAaYb(objLast)) {
                return objLast;
            }
            sortedSetHeadSet = sortedSetHeadSet.headSet(objLast);
        }
    }

    @Override // java.util.SortedSet
    public final SortedSet subSet(Object obj, Object obj2) {
        return new zzgyt(((SortedSet) this.f41822hKqkFVOX).subSet(obj, obj2), this.f41821EcrQTnpuWeUz);
    }

    @Override // java.util.SortedSet
    public final SortedSet tailSet(Object obj) {
        return new zzgyt(((SortedSet) this.f41822hKqkFVOX).tailSet(obj), this.f41821EcrQTnpuWeUz);
    }
}
