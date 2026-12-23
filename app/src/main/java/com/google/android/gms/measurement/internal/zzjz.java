package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzjz implements Runnable {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zzli f48393EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ long f48394hKqkFVOX;

    public zzjz(zzli zzliVar, long j) {
        this.f48394hKqkFVOX = j;
        Objects.requireNonNull(zzliVar);
        this.f48393EcrQTnpuWeUz = zzliVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzib zzibVar = this.f48393EcrQTnpuWeUz.f48345zyhKqkFVOX;
        zzhd zzhdVar = zzibVar.m45154AaYbLdHgwGPDjtfZ().f48152DjtfZs;
        long j = this.f48394hKqkFVOX;
        zzhdVar.m45035EcrQTnpuWeUzy(j);
        zzibVar.mo45150zyhKqkFVOX().m44927xm().m44908EcrQTnpuWeUzy("Session timeout duration set", Long.valueOf(j));
    }
}
