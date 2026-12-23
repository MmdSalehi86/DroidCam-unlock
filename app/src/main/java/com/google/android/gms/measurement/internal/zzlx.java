package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzlx implements Runnable {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zzma f48548EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ long f48549hKqkFVOX;

    public zzlx(zzma zzmaVar, long j) {
        this.f48549hKqkFVOX = j;
        Objects.requireNonNull(zzmaVar);
        this.f48548EcrQTnpuWeUz = zzmaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzma zzmaVar = this.f48548EcrQTnpuWeUz;
        zzmaVar.f48345zyhKqkFVOX.m45148YbLdHgw().m44830YbLdHgwGPDjtfZsN(this.f48549hKqkFVOX);
        zzmaVar.f48567oBRSAaY = null;
    }
}
