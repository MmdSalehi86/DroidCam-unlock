package com.google.android.gms.internal.ads;

import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
final class zzhnb implements Iterator {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Iterator f42606EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Iterator f42607hKqkFVOX;

    public /* synthetic */ zzhnb(Iterator it, Iterator it2, byte[] bArr) {
        this.f42607hKqkFVOX = it;
        this.f42606EcrQTnpuWeUz = it2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f42607hKqkFVOX.hasNext() || this.f42606EcrQTnpuWeUz.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Iterator it = this.f42607hKqkFVOX;
        return it.hasNext() ? it.next() : this.f42606EcrQTnpuWeUz.next();
    }
}
