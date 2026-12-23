package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import android.content.Context;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzna implements Runnable {

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzne f48646hKqkFVOX;

    public zzna(zzne zzneVar) {
        Objects.requireNonNull(zzneVar);
        this.f48646hKqkFVOX = zzneVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zznk zznkVar = this.f48646hKqkFVOX.f48651VOXoBRSAa;
        zzib zzibVar = zznkVar.f48345zyhKqkFVOX;
        Context contextMo45158oBRSAaY = zzibVar.mo45158oBRSAaY();
        zzibVar.mo45146ixm();
        zznkVar.m45331eUzyhK(new ComponentName(contextMo45158oBRSAaY, "com.google.android.gms.measurement.AppMeasurementService"));
    }
}
