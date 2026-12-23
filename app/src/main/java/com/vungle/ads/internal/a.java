package com.vungle.ads.internal;

import com.dev47apps.obsdroidcam.N;

/* JADX INFO: loaded from: classes3.dex */
public final class a extends h {
    public a() {
        super("ERROR", 6, 0);
    }

    @Override // com.vungle.ads.internal.h
    public final boolean a(h hVar) {
        N.m18278jtfZsNJMlC(hVar, "adState");
        return hVar == h.f;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "failed";
    }
}
