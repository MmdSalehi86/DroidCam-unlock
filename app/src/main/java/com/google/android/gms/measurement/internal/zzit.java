package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzit implements Runnable {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ zzjc f48309VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zzr f48310EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzpk f48311hKqkFVOX;

    public zzit(zzjc zzjcVar, zzpk zzpkVar, zzr zzrVar) {
        this.f48311hKqkFVOX = zzpkVar;
        this.f48310EcrQTnpuWeUz = zzrVar;
        Objects.requireNonNull(zzjcVar);
        this.f48309VOXoBRSAa = zzjcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzjc zzjcVar = this.f48309VOXoBRSAa;
        zzjcVar.m45170zyhKqkFV().m45522jtfZsNJMlC();
        zzpk zzpkVar = this.f48311hKqkFVOX;
        if (zzpkVar.m45587zyhKqkFVOX() != null) {
            zzjcVar.m45170zyhKqkFV().m45454(zzpkVar, this.f48310EcrQTnpuWeUz);
        } else {
            zzr zzrVar = this.f48310EcrQTnpuWeUz;
            zzjcVar.m45170zyhKqkFV().m45490Cixm(zzpkVar.f48839EcrQTnpuWeUz, zzrVar);
        }
    }
}
