package com.google.android.gms.internal.ads;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
class zzgvj extends AbstractCollection {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final zzgtk f41821EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Collection f41822hKqkFVOX;

    public zzgvj(Collection collection, zzgtk zzgtkVar) {
        this.f41822hKqkFVOX = collection;
        this.f41821EcrQTnpuWeUz = zzgtkVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        zzgtj.m37387zyhKqkFVOX(this.f41821EcrQTnpuWeUz.mo28890RSAaYb(obj));
        return this.f41822hKqkFVOX.add(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean addAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            zzgtj.m37387zyhKqkFVOX(this.f41821EcrQTnpuWeUz.mo28890RSAaYb(it.next()));
        }
        return this.f41822hKqkFVOX.addAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        zzgxa.m37610zyhKqkFVOX(this.f41822hKqkFVOX, this.f41821EcrQTnpuWeUz);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        if (zzgvk.m37468zyhKqkFVOX(this.f41822hKqkFVOX, obj)) {
            return this.f41821EcrQTnpuWeUz.mo28890RSAaYb(obj);
        }
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean isEmpty() {
        zzgtk zzgtkVar = this.f41821EcrQTnpuWeUz;
        Iterator it = this.f41822hKqkFVOX.iterator();
        zzgtj.m37388YbLdHgwGPDjtfZsN(zzgtkVar, "predicate");
        int i = 0;
        while (it.hasNext()) {
            if (zzgtkVar.mo28890RSAaYb(it.next())) {
                return i == -1;
            }
            i++;
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        Iterator it = this.f41822hKqkFVOX.iterator();
        it.getClass();
        zzgtk zzgtkVar = this.f41821EcrQTnpuWeUz;
        zzgtkVar.getClass();
        return new zzgxb(it, zzgtkVar);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean remove(Object obj) {
        return contains(obj) && this.f41822hKqkFVOX.remove(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean removeAll(Collection collection) {
        Iterator it = this.f41822hKqkFVOX.iterator();
        boolean z = false;
        while (it.hasNext()) {
            Object next = it.next();
            if (this.f41821EcrQTnpuWeUz.mo28890RSAaYb(next) && collection.contains(next)) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean retainAll(Collection collection) {
        Iterator it = this.f41822hKqkFVOX.iterator();
        boolean z = false;
        while (it.hasNext()) {
            Object next = it.next();
            if (this.f41821EcrQTnpuWeUz.mo28890RSAaYb(next) && !collection.contains(next)) {
                it.remove();
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        Iterator it = this.f41822hKqkFVOX.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (this.f41821EcrQTnpuWeUz.mo28890RSAaYb(it.next())) {
                i++;
            }
        }
        return i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray() {
        return zzgxm.m37616zyhKqkFVOX(iterator()).toArray();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return zzgxm.m37616zyhKqkFVOX(iterator()).toArray(objArr);
    }
}
