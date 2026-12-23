package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.K1;
import com.dev47apps.obsdroidcam.N;
import java.util.Iterator;

/* JADX INFO: loaded from: classes2.dex */
public final class zzihl implements Iterator, K1 {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ Iterator f43625hKqkFVOX;

    public zzihl(Iterator it) {
        N.m18278jtfZsNJMlC(it, "delegate");
        this.f43625hKqkFVOX = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f43625hKqkFVOX.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return this.f43625hKqkFVOX.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
