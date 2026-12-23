package com.google.android.gms.measurement.internal;

import android.content.ComponentName;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzmy implements Runnable {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zzne f48640EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ ComponentName f48641hKqkFVOX;

    public zzmy(zzne zzneVar, ComponentName componentName) {
        this.f48641hKqkFVOX = componentName;
        Objects.requireNonNull(zzneVar);
        this.f48640EcrQTnpuWeUz = zzneVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f48640EcrQTnpuWeUz.f48651VOXoBRSAa.m45331eUzyhK(this.f48641hKqkFVOX);
    }
}
