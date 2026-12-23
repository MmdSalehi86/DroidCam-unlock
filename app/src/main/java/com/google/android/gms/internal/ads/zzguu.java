package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes2.dex */
final class zzguu extends zzgux implements NavigableSet {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final /* synthetic */ zzgvc f41799RSAaY;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzguu(zzgvc zzgvcVar, NavigableMap navigableMap) {
        super(zzgvcVar, navigableMap);
        Objects.requireNonNull(zzgvcVar);
        this.f41799RSAaY = zzgvcVar;
    }

    @Override // java.util.NavigableSet
    public final Object ceiling(Object obj) {
        return ((NavigableMap) ((SortedMap) this.f41909hKqkFVOX)).ceilingKey(obj);
    }

    @Override // java.util.NavigableSet
    public final Iterator descendingIterator() {
        return descendingSet().iterator();
    }

    @Override // java.util.NavigableSet
    public final NavigableSet descendingSet() {
        return new zzguu(this.f41799RSAaY, ((NavigableMap) ((SortedMap) this.f41909hKqkFVOX)).descendingMap());
    }

    @Override // java.util.NavigableSet
    public final Object floor(Object obj) {
        return ((NavigableMap) ((SortedMap) this.f41909hKqkFVOX)).floorKey(obj);
    }

    @Override // com.google.android.gms.internal.ads.zzgux, java.util.SortedSet, java.util.NavigableSet
    public final /* synthetic */ SortedSet headSet(Object obj) {
        return headSet(obj, false);
    }

    @Override // java.util.NavigableSet
    public final Object higher(Object obj) {
        return ((NavigableMap) ((SortedMap) this.f41909hKqkFVOX)).higherKey(obj);
    }

    @Override // java.util.NavigableSet
    public final Object lower(Object obj) {
        return ((NavigableMap) ((SortedMap) this.f41909hKqkFVOX)).lowerKey(obj);
    }

    @Override // java.util.NavigableSet
    public final Object pollFirst() {
        return zzgxf.m37612zyhKqkFVOX(iterator());
    }

    @Override // java.util.NavigableSet
    public final Object pollLast() {
        return zzgxf.m37612zyhKqkFVOX(descendingIterator());
    }

    @Override // com.google.android.gms.internal.ads.zzgux, java.util.SortedSet, java.util.NavigableSet
    public final /* bridge */ /* synthetic */ SortedSet subSet(Object obj, Object obj2) {
        return subSet(obj, true, obj2, false);
    }

    @Override // com.google.android.gms.internal.ads.zzgux, java.util.SortedSet, java.util.NavigableSet
    public final /* synthetic */ SortedSet tailSet(Object obj) {
        return tailSet(obj, true);
    }

    @Override // com.google.android.gms.internal.ads.zzgux
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final /* synthetic */ SortedMap mo37434ixm() {
        return (NavigableMap) ((SortedMap) this.f41909hKqkFVOX);
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z) {
        return new zzguu(this.f41799RSAaY, ((NavigableMap) ((SortedMap) this.f41909hKqkFVOX)).headMap(obj, z));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet subSet(Object obj, boolean z, Object obj2, boolean z2) {
        return new zzguu(this.f41799RSAaY, ((NavigableMap) ((SortedMap) this.f41909hKqkFVOX)).subMap(obj, z, obj2, z2));
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z) {
        return new zzguu(this.f41799RSAaY, ((NavigableMap) ((SortedMap) this.f41909hKqkFVOX)).tailMap(obj, z));
    }
}
