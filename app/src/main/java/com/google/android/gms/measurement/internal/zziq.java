package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zziq implements Runnable {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ zzjc f48300VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zzr f48301EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzbg f48302hKqkFVOX;

    public zziq(zzjc zzjcVar, zzbg zzbgVar, zzr zzrVar) {
        this.f48302hKqkFVOX = zzbgVar;
        this.f48301EcrQTnpuWeUz = zzrVar;
        Objects.requireNonNull(zzjcVar);
        this.f48300VOXoBRSAa = zzjcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzbg zzbgVar = this.f48302hKqkFVOX;
        zzr zzrVar = this.f48301EcrQTnpuWeUz;
        zzjc zzjcVar = this.f48300VOXoBRSAa;
        zzjcVar.m45167Cixm(zzjcVar.m45171DjtfZs(zzbgVar, zzrVar), zzrVar);
    }
}
