package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zza implements Runnable {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ zzd f47638VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ long f47639EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ String f47640hKqkFVOX;

    public zza(zzd zzdVar, String str, long j) {
        this.f47640hKqkFVOX = str;
        this.f47639EcrQTnpuWeUz = j;
        Objects.requireNonNull(zzdVar);
        this.f47638VOXoBRSAa = zzdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f47638VOXoBRSAa.m44824DjtfZs(this.f47640hKqkFVOX, this.f47639EcrQTnpuWeUz);
    }
}
