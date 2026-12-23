package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.K1;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zzihm implements Iterator, K1 {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ Iterator f43626EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ Iterator f43627hKqkFVOX;

    public zzihm(Iterator it) {
        this.f43626EcrQTnpuWeUz = it;
        this.f43627hKqkFVOX = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f43627hKqkFVOX.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return new zziho((Map.Entry) this.f43626EcrQTnpuWeUz.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
