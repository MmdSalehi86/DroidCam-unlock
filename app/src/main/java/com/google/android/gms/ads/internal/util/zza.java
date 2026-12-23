package com.google.android.gms.ads.internal.util;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zza implements Runnable {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzb f24387hKqkFVOX;

    public zza(zzb zzbVar) {
        Objects.requireNonNull(zzbVar);
        this.f24387hKqkFVOX = zzbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzb zzbVar = this.f24387hKqkFVOX;
        zzbVar.m27125ixm(Thread.currentThread());
        zzbVar.mo26929zyhKqkFVOX();
    }
}
