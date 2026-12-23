package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzir implements Runnable {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ zzjc f48303VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ String f48304EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzbg f48305hKqkFVOX;

    public zzir(zzjc zzjcVar, zzbg zzbgVar, String str) {
        this.f48305hKqkFVOX = zzbgVar;
        this.f48304EcrQTnpuWeUz = str;
        Objects.requireNonNull(zzjcVar);
        this.f48303VOXoBRSAa = zzjcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzjc zzjcVar = this.f48303VOXoBRSAa;
        zzjcVar.m45170zyhKqkFV().m45522jtfZsNJMlC();
        zzjcVar.m45170zyhKqkFV().m45464lCixm(this.f48305hKqkFVOX, this.f48304EcrQTnpuWeUz);
    }
}
