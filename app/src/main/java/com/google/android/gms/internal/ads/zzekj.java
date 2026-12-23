package com.google.android.gms.internal.ads;

import android.app.AlertDialog;
import java.util.Objects;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes2.dex */
final class zzekj extends TimerTask {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ com.google.android.gms.ads.internal.overlay.zzm f37496VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ Timer f37497EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ AlertDialog f37498hKqkFVOX;

    public zzekj(zzekr zzekrVar, AlertDialog alertDialog, Timer timer, com.google.android.gms.ads.internal.overlay.zzm zzmVar) {
        this.f37498hKqkFVOX = alertDialog;
        this.f37497EcrQTnpuWeUz = timer;
        this.f37496VOXoBRSAa = zzmVar;
        Objects.requireNonNull(zzekrVar);
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        this.f37498hKqkFVOX.dismiss();
        this.f37497EcrQTnpuWeUz.cancel();
        com.google.android.gms.ads.internal.overlay.zzm zzmVar = this.f37496VOXoBRSAa;
        if (zzmVar != null) {
            zzmVar.m26931EcrQTnpuWeUzy();
        }
    }
}
