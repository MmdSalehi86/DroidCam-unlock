package com.vungle.ads.internal;

import com.dev47apps.obsdroidcam.N;

/* JADX INFO: loaded from: classes3.dex */
public final class c extends h {
    public c() {
        super("IMPRESSION_LOGGED", 4, 0);
    }

    @Override // com.vungle.ads.internal.h
    public final boolean a(h hVar) {
        N.m18278jtfZsNJMlC(hVar, "adState");
        return hVar == h.f || hVar == h.g || hVar == h.c;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "impressionLogged";
    }
}
