package com.google.android.gms.internal.ads;

import android.media.MediaPlayer;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzcgi implements Runnable {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ zzcgr f31559EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ MediaPlayer f31560hKqkFVOX;

    public zzcgi(zzcgr zzcgrVar, MediaPlayer mediaPlayer) {
        this.f31560hKqkFVOX = mediaPlayer;
        Objects.requireNonNull(zzcgrVar);
        this.f31559EcrQTnpuWeUz = zzcgrVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzcgr zzcgrVar = this.f31559EcrQTnpuWeUz;
        zzcgrVar.m32347EcrQTnpuWeU(this.f31560hKqkFVOX);
        if (zzcgrVar.m32348XoBRSAaYbLdHgw() != null) {
            zzcgrVar.m32348XoBRSAaYbLdHgw().mo32367EcrQTnpuWeUzy();
        }
    }
}
