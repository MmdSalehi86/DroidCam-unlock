package com.google.android.gms.internal.ads;

import android.os.Process;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzcna extends Thread {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zzcnb f32185EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ Runnable f32186hKqkFVOX;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcna(zzcnb zzcnbVar, Runnable runnable, String str, Runnable runnable2) {
        super(runnable, str);
        this.f32186hKqkFVOX = runnable2;
        Objects.requireNonNull(zzcnbVar);
        this.f32185EcrQTnpuWeUz = zzcnbVar;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        Process.setThreadPriority(this.f32185EcrQTnpuWeUz.m32842zyhKqkFVOX());
        this.f32186hKqkFVOX.run();
    }
}
