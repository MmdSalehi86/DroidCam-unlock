package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzgun extends zzgxp {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzgup f41784hKqkFVOX;

    public zzgun(zzgup zzgupVar) {
        Objects.requireNonNull(zzgupVar);
        this.f41784hKqkFVOX = zzgupVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgxp, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return zzgvk.m37468zyhKqkFVOX(this.f41784hKqkFVOX.f41788RSAaY.entrySet(), obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new zzguo(this.f41784hKqkFVOX);
    }

    @Override // com.google.android.gms.internal.ads.zzgxp, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        if (!contains(obj)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        Objects.requireNonNull(entry);
        zzgup zzgupVar = this.f41784hKqkFVOX;
        zzgupVar.f41789LdHgwGPDjtfZsNJM.m37450EcrQTnpuWeU(entry.getKey());
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzgxp
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Map mo37425ixm() {
        return this.f41784hKqkFVOX;
    }
}
