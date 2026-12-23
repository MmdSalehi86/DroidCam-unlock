package com.dev47apps.obsdroidcam;

import com.google.ads.mediation.inmobi.rtb.dOZm.GbCuehJmsKna;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ᅛÏ㵉ÂᒝqᵩÍ㺫kᢸF㗏Vᗩç㺪OᄈÕᩁØᎴXⱞÞጸö, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C1552qkFVOX implements Collection, K1 {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final boolean f20535EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Object[] f20536hKqkFVOX;

    public C1552qkFVOX(Object[] objArr, boolean z) {
        N.m18278jtfZsNJMlC(objArr, "values");
        this.f20536hKqkFVOX = objArr;
        this.f20535EcrQTnpuWeUz = z;
    }

    @Override // java.util.Collection
    public boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean contains(Object obj) {
        return AbstractC1803YbLdHgwGPDjtf.m23627EcrQTnpuWeUz(this.f20536hKqkFVOX, obj);
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection collection) {
        N.m18278jtfZsNJMlC(collection, "elements");
        if (collection.isEmpty()) {
            return true;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return this.f20536hKqkFVOX.length == 0;
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return AbstractC2298HgwGPDjtfZsNJMl.m25470zyhKqkFVOX(this.f20536hKqkFVOX);
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ int size() {
        return m22158ixm();
    }

    @Override // java.util.Collection
    public Object[] toArray(Object[] objArr) {
        N.m18278jtfZsNJMlC(objArr, "array");
        return AbstractC2510EcrQTnpu.m25933EcrQTnpuWeUzy(this, objArr);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int m22158ixm() {
        return this.f20536hKqkFVOX.length;
    }

    @Override // java.util.Collection
    public boolean add(Object obj) {
        throw new UnsupportedOperationException(GbCuehJmsKna.GZqxGyGOWtBYEVY);
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return AbstractC1959MlCi.m24247EcrQTnpuWeUzy(this.f20536hKqkFVOX, this.f20535EcrQTnpuWeUz);
    }
}
