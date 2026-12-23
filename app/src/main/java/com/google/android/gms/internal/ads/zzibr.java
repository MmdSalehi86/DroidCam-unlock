package com.google.android.gms.internal.ads;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzibr extends AbstractSet {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzibw f43253hKqkFVOX;

    public zzibr(zzibw zzibwVar) {
        Objects.requireNonNull(zzibwVar);
        this.f43253hKqkFVOX = zzibwVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f43253hKqkFVOX.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return (obj instanceof Map.Entry) && this.f43253hKqkFVOX.m39216ixm((Map.Entry) obj) != null;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new zzibq(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        zzibw zzibwVar;
        zzibv zzibvVarM39216ixm;
        if (!(obj instanceof Map.Entry) || (zzibvVarM39216ixm = (zzibwVar = this.f43253hKqkFVOX).m39216ixm((Map.Entry) obj)) == null) {
            return false;
        }
        zzibwVar.m39214RSAaYb(zzibvVarM39216ixm, true);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f43253hKqkFVOX.f43271RSAaY;
    }
}
