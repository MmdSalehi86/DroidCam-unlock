package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzig implements Runnable {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ zzjc f48271VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zzr f48272EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzah f48273hKqkFVOX;

    public zzig(zzjc zzjcVar, zzah zzahVar, zzr zzrVar) {
        this.f48273hKqkFVOX = zzahVar;
        this.f48272EcrQTnpuWeUz = zzrVar;
        Objects.requireNonNull(zzjcVar);
        this.f48271VOXoBRSAa = zzjcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzjc zzjcVar = this.f48271VOXoBRSAa;
        zzjcVar.m45170zyhKqkFV().m45522jtfZsNJMlC();
        zzah zzahVar = this.f48273hKqkFVOX;
        if (zzahVar.f47661VOXoBRSAa.m45587zyhKqkFVOX() == null) {
            zzjcVar.m45170zyhKqkFV().m45450hKqkFVOXoB(zzahVar, this.f48272EcrQTnpuWeUz);
        } else {
            zzjcVar.m45170zyhKqkFV().m45518JMlC(zzahVar, this.f48272EcrQTnpuWeUz);
        }
    }
}
