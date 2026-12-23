package com.google.android.gms.internal.ads;

import java.io.Closeable;

/* JADX INFO: loaded from: classes2.dex */
public final class zzaun extends zzimf implements Closeable {
    static {
        zzimm.m40041EcrQTnpuWeUzy(zzaun.class);
    }

    public zzaun(zzimg zzimgVar, zzaum zzaumVar) {
        m40038lCixm(zzimgVar, zzimgVar.mo32550EcrQTnpuWeUzy(), zzaumVar);
    }

    @Override // com.google.android.gms.internal.ads.zzimf, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // com.google.android.gms.internal.ads.zzimf
    public final String toString() {
        String string = this.f43680EcrQTnpuWeUz.toString();
        StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 7);
        sb.append("model(");
        sb.append(string);
        sb.append(")");
        return sb.toString();
    }
}
