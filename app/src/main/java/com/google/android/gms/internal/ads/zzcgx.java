package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzcgx implements Runnable {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zzchb f31596EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ boolean f31597hKqkFVOX;

    public zzcgx(zzchb zzchbVar, boolean z) {
        this.f31597hKqkFVOX = z;
        Objects.requireNonNull(zzchbVar);
        this.f31596EcrQTnpuWeUz = zzchbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f31596EcrQTnpuWeUz.m32400DjtfZsNJMl("windowVisibilityChanged", new String[]{"isVisible", String.valueOf(this.f31597hKqkFVOX)});
    }
}
