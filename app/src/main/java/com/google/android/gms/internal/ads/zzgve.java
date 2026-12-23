package com.google.android.gms.internal.ads;

import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzgve extends AbstractCollection {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzgvf f41815hKqkFVOX;

    public zzgve(zzgvf zzgvfVar) {
        Objects.requireNonNull(zzgvfVar);
        this.f41815hKqkFVOX = zzgvfVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f41815hKqkFVOX.mo37449RSAaYb();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f41815hKqkFVOX.mo37464puWeUzyhK(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return this.f41815hKqkFVOX.mo37461oBRSAaY();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f41815hKqkFVOX.mo37459qkFVOXoBRSAaY();
    }
}
