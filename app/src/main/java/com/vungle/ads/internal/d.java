package com.vungle.ads.internal;

import com.dev47apps.obsdroidcam.N;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends h {
    public d() {
        super("LOADING", 1, 0);
    }

    @Override // com.vungle.ads.internal.h
    public final boolean a(h hVar) {
        N.m18278jtfZsNJMlC(hVar, "adState");
        return hVar == h.c || hVar == h.g;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "loading";
    }
}
