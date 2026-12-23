package com.vungle.ads.internal;

import com.dev47apps.obsdroidcam.N;

/* JADX INFO: loaded from: classes3.dex */
public final class g extends h {
    public g() {
        super("READY", 2, 0);
    }

    @Override // com.vungle.ads.internal.h
    public final boolean a(h hVar) {
        N.m18278jtfZsNJMlC(hVar, "adState");
        return hVar == h.d || hVar == h.f || hVar == h.g;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "ready";
    }
}
