package com.google.android.gms.internal.ads;

import java.util.Comparator;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbgb implements Comparator {
    public zzbgb(zzbgc zzbgcVar) {
        Objects.requireNonNull(zzbgcVar);
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        zzbfr zzbfrVar = (zzbfr) obj;
        zzbfr zzbfrVar2 = (zzbfr) obj2;
        if (zzbfrVar.m30996EcrQTnpuWeUzy() < zzbfrVar2.m30996EcrQTnpuWeUzy()) {
            return -1;
        }
        if (zzbfrVar.m30996EcrQTnpuWeUzy() > zzbfrVar2.m30996EcrQTnpuWeUzy()) {
            return 1;
        }
        if (zzbfrVar.m30999zyhKqkFVOX() < zzbfrVar2.m30999zyhKqkFVOX()) {
            return -1;
        }
        if (zzbfrVar.m30999zyhKqkFVOX() > zzbfrVar2.m30999zyhKqkFVOX()) {
            return 1;
        }
        float fM30997RSAaYb = (zzbfrVar.m30997RSAaYb() - zzbfrVar.m30996EcrQTnpuWeUzy()) * (zzbfrVar.m30998ixm() - zzbfrVar.m30999zyhKqkFVOX());
        float fM30997RSAaYb2 = (zzbfrVar2.m30997RSAaYb() - zzbfrVar2.m30996EcrQTnpuWeUzy()) * (zzbfrVar2.m30998ixm() - zzbfrVar2.m30999zyhKqkFVOX());
        if (fM30997RSAaYb > fM30997RSAaYb2) {
            return -1;
        }
        return fM30997RSAaYb < fM30997RSAaYb2 ? 1 : 0;
    }
}
