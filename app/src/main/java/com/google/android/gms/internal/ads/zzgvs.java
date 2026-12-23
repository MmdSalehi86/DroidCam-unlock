package com.google.android.gms.internal.ads;

import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzgvs extends AbstractCollection {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzgvt f41835hKqkFVOX;

    public /* synthetic */ zzgvs(zzgvt zzgvtVar, byte[] bArr) {
        Objects.requireNonNull(zzgvtVar);
        this.f41835hKqkFVOX = zzgvtVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f41835hKqkFVOX.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        zzgvt zzgvtVar = this.f41835hKqkFVOX;
        Map mapM37494jtfZsNJMlC = zzgvtVar.m37494jtfZsNJMlC();
        return mapM37494jtfZsNJMlC != null ? mapM37494jtfZsNJMlC.values().iterator() : new zzgvn(zzgvtVar);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f41835hKqkFVOX.size();
    }
}
