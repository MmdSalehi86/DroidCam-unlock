package com.google.android.gms.internal.ads;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzgvq extends AbstractSet {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzgvt f41831hKqkFVOX;

    public /* synthetic */ zzgvq(zzgvt zzgvtVar, byte[] bArr) {
        Objects.requireNonNull(zzgvtVar);
        this.f41831hKqkFVOX = zzgvtVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f41831hKqkFVOX.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f41831hKqkFVOX.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        zzgvt zzgvtVar = this.f41831hKqkFVOX;
        Map mapM37494jtfZsNJMlC = zzgvtVar.m37494jtfZsNJMlC();
        return mapM37494jtfZsNJMlC != null ? mapM37494jtfZsNJMlC.keySet().iterator() : new zzgvl(zzgvtVar);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        zzgvt zzgvtVar = this.f41831hKqkFVOX;
        Map mapM37494jtfZsNJMlC = zzgvtVar.m37494jtfZsNJMlC();
        if (mapM37494jtfZsNJMlC != null) {
            return mapM37494jtfZsNJMlC.keySet().remove(obj);
        }
        return zzgvtVar.m37492zyhKq(obj) != zzgvt.f41836EcrQTnpuWeU;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f41831hKqkFVOX.size();
    }
}
