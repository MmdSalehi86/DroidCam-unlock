package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzgts implements Iterable {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zzgty f41732EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ CharSequence f41733hKqkFVOX;

    public zzgts(zzgty zzgtyVar, CharSequence charSequence) {
        this.f41733hKqkFVOX = charSequence;
        Objects.requireNonNull(zzgtyVar);
        this.f41732EcrQTnpuWeUz = zzgtyVar;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f41732EcrQTnpuWeUz.m37402jtfZsNJMlC(this.f41733hKqkFVOX);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append('[');
        zzgtd.m37367EcrQTnpuWeUzy(sb, this, ", ");
        sb.append(']');
        return sb.toString();
    }
}
