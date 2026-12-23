package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class zzimk implements Iterator {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zziml f43686EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public int f43687hKqkFVOX = 0;

    public zzimk(zziml zzimlVar) {
        this.f43686EcrQTnpuWeUz = zzimlVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.f43687hKqkFVOX;
        zziml zzimlVar = this.f43686EcrQTnpuWeUz;
        return i < zzimlVar.f43690hKqkFVOX.size() || zzimlVar.f43689EcrQTnpuWeUz.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.f43687hKqkFVOX;
        zziml zzimlVar = this.f43686EcrQTnpuWeUz;
        List list = zzimlVar.f43690hKqkFVOX;
        if (i >= list.size()) {
            list.add(zzimlVar.f43689EcrQTnpuWeUz.next());
            return next();
        }
        int i2 = this.f43687hKqkFVOX;
        this.f43687hKqkFVOX = i2 + 1;
        return list.get(i2);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
