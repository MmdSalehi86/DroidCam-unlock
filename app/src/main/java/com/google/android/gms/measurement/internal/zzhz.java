package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzhz implements Runnable {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zzib f48224EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzjr f48225hKqkFVOX;

    public zzhz(zzib zzibVar, zzjr zzjrVar) {
        this.f48225hKqkFVOX = zzjrVar;
        Objects.requireNonNull(zzibVar);
        this.f48224EcrQTnpuWeUz = zzibVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzib zzibVar = this.f48224EcrQTnpuWeUz;
        zzjr zzjrVar = this.f48225hKqkFVOX;
        zzibVar.m45131EcrQTnpuWeU(zzjrVar);
        zzibVar.m45156xm(zzjrVar.f48378RSAaYb);
    }
}
