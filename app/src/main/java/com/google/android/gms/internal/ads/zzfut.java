package com.google.android.gms.internal.ads;

import java.util.Objects;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes2.dex */
final class zzfut extends TimerTask {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ zzfuw f40058VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ Timer f40059EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzfuv f40060hKqkFVOX;

    public zzfut(zzfuw zzfuwVar, zzfuv zzfuvVar, Timer timer) {
        this.f40060hKqkFVOX = zzfuvVar;
        this.f40059EcrQTnpuWeUz = timer;
        Objects.requireNonNull(zzfuwVar);
        this.f40058VOXoBRSAa = zzfuwVar;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        this.f40058VOXoBRSAa.m36335oBRSAaY();
        this.f40060hKqkFVOX.mo32792AaYbLdH(true);
        this.f40059EcrQTnpuWeUz.cancel();
    }
}
