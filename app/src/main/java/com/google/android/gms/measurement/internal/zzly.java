package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzly implements Runnable {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ zzma f48550VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ long f48551EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzlt f48552hKqkFVOX;

    public zzly(zzma zzmaVar, zzlt zzltVar, long j) {
        this.f48552hKqkFVOX = zzltVar;
        this.f48551EcrQTnpuWeUz = j;
        Objects.requireNonNull(zzmaVar);
        this.f48550VOXoBRSAa = zzmaVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzma zzmaVar = this.f48550VOXoBRSAa;
        zzmaVar.m45300LdHgwGPDjtfZsNJM(this.f48552hKqkFVOX, false, this.f48551EcrQTnpuWeUz);
        zzmaVar.f48567oBRSAaY = null;
        zzmaVar.f48345zyhKqkFVOX.m45137XoBRSAaYbLdHgw().m45330lCixm(null);
    }
}
