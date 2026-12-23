package com.google.android.gms.internal.play_billing;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzfr implements Iterator {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Iterator f47164hKqkFVOX;

    public zzfr(Iterator it) {
        this.f47164hKqkFVOX = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f47164hKqkFVOX.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Map.Entry entry = (Map.Entry) this.f47164hKqkFVOX.next();
        return entry.getValue() instanceof zzft ? new zzfq(entry, null) : entry;
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f47164hKqkFVOX.remove();
    }
}
