package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zznn implements Runnable {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ Runnable f48685EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzpf f48686hKqkFVOX;

    public zznn(zzns zznsVar, zzpf zzpfVar, Runnable runnable) {
        this.f48686hKqkFVOX = zzpfVar;
        this.f48685EcrQTnpuWeUz = runnable;
        Objects.requireNonNull(zznsVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzpf zzpfVar = this.f48686hKqkFVOX;
        zzpfVar.m45522jtfZsNJMlC();
        zzpfVar.m45509LdHgwGPDjtfZsNJM(this.f48685EcrQTnpuWeUz);
        zzpfVar.m45517OXoBRSAaYbL();
    }
}
