package com.google.android.gms.internal.appset;

import com.google.android.gms.common.util.DefaultClock;

/* JADX INFO: loaded from: classes2.dex */
final class zzj implements Runnable {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzl f45333hKqkFVOX;

    public /* synthetic */ zzj(zzl zzlVar, zzi zziVar) {
        this.f45333hKqkFVOX = zzlVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long jM41416zyhKqkFVOX = this.f45333hKqkFVOX.m41416zyhKqkFVOX();
        if (jM41416zyhKqkFVOX == -1 || DefaultClock.m28746ixm().mo28736zyhKqkFVOX() <= jM41416zyhKqkFVOX) {
            return;
        }
        zzl.m41414oBRSAaY(this.f45333hKqkFVOX.f45338zyhKqkFVOX);
    }
}
