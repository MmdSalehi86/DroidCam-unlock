package com.google.android.gms.internal.ads;

import java.util.Comparator;
import java.util.Objects;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: loaded from: classes2.dex */
class zzgux extends zzgus implements SortedSet {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ zzgvc f41802VOXoBRSAa;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgux(zzgvc zzgvcVar, SortedMap sortedMap) {
        super(zzgvcVar, sortedMap);
        Objects.requireNonNull(zzgvcVar);
        this.f41802VOXoBRSAa = zzgvcVar;
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return mo37434ixm().comparator();
    }

    @Override // java.util.SortedSet
    public final Object first() {
        return mo37434ixm().firstKey();
    }

    public SortedSet headSet(Object obj) {
        return new zzgux(this.f41802VOXoBRSAa, mo37434ixm().headMap(obj));
    }

    @Override // java.util.SortedSet
    public final Object last() {
        return mo37434ixm().lastKey();
    }

    public SortedSet subSet(Object obj, Object obj2) {
        return new zzgux(this.f41802VOXoBRSAa, mo37434ixm().subMap(obj, obj2));
    }

    public SortedSet tailSet(Object obj) {
        return new zzgux(this.f41802VOXoBRSAa, mo37434ixm().tailMap(obj));
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public SortedMap mo37434ixm() {
        return (SortedMap) this.f41909hKqkFVOX;
    }
}
