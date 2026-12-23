package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzatc implements Runnable {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ zzate f28344VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ long f28345EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ String f28346hKqkFVOX;

    public zzatc(zzate zzateVar, String str, long j) {
        this.f28346hKqkFVOX = str;
        this.f28345EcrQTnpuWeUz = j;
        Objects.requireNonNull(zzateVar);
        this.f28344VOXoBRSAa = zzateVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzate zzateVar = this.f28344VOXoBRSAa;
        zzateVar.m30150jtfZsNJMlC().m30161zyhKqkFVOX(this.f28346hKqkFVOX, this.f28345EcrQTnpuWeUz);
        zzateVar.m30150jtfZsNJMlC().m30160EcrQTnpuWeUzy(zzateVar.toString());
    }
}
