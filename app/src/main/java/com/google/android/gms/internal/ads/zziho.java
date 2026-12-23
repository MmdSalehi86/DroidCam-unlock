package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.K1;
import com.dev47apps.obsdroidcam.N;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class zziho implements Map.Entry, K1 {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ Map.Entry f43629hKqkFVOX;

    public zziho(Map.Entry entry) {
        N.m18278jtfZsNJMlC(entry, "delegate");
        this.f43629hKqkFVOX = entry;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f43629hKqkFVOX.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.f43629hKqkFVOX.getValue();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
