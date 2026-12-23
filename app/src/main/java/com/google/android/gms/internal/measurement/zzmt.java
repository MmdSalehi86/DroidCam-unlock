package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzmt implements Iterator {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Iterator f46640hKqkFVOX;

    public zzmt(Iterator it) {
        this.f46640hKqkFVOX = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f46640hKqkFVOX.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Map.Entry entry = (Map.Entry) this.f46640hKqkFVOX.next();
        return entry.getValue() instanceof zzmu ? new zzms(entry, null) : entry;
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f46640hKqkFVOX.remove();
    }
}
