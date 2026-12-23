package com.google.android.gms.internal.consent_sdk;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzqx implements Iterator {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Iterator f45862hKqkFVOX;

    public zzqx(Iterator it) {
        this.f45862hKqkFVOX = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f45862hKqkFVOX.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Map.Entry entry = (Map.Entry) this.f45862hKqkFVOX.next();
        return entry.getValue() instanceof zzqz ? new zzqw(entry, null) : entry;
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f45862hKqkFVOX.remove();
    }
}
