package com.google.android.gms.internal.ads;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
class zzgus extends zzgxq {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zzgvc f41797EcrQTnpuWeUz;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzgus(zzgvc zzgvcVar, Map map) {
        super(map);
        Objects.requireNonNull(zzgvcVar);
        this.f41797EcrQTnpuWeUz = zzgvcVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgxq, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        zzgxf.m37611EcrQTnpuWeUzy(iterator());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        return this.f41909hKqkFVOX.keySet().containsAll(collection);
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        return this == obj || this.f41909hKqkFVOX.keySet().equals(obj);
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f41909hKqkFVOX.keySet().hashCode();
    }

    @Override // com.google.android.gms.internal.ads.zzgxq, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new zzgur(this, this.f41909hKqkFVOX.entrySet().iterator());
    }

    @Override // com.google.android.gms.internal.ads.zzgxq, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        Collection collection = (Collection) this.f41909hKqkFVOX.remove(obj);
        if (collection == null) {
            return false;
        }
        int size = collection.size();
        collection.clear();
        zzgvc zzgvcVar = this.f41797EcrQTnpuWeUz;
        zzgvcVar.m37451lCixm(zzgvcVar.m37454ixm() - size);
        return size > 0;
    }
}
