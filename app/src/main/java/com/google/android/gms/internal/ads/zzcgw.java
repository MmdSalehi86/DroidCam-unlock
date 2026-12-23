package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzcgw implements Runnable {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzchb f31595hKqkFVOX;

    public zzcgw(zzchb zzchbVar) {
        Objects.requireNonNull(zzchbVar);
        this.f31595hKqkFVOX = zzchbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f31595hKqkFVOX.m32400DjtfZsNJMl("surfaceDestroyed", new String[0]);
    }
}
