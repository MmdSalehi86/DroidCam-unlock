package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzcgm implements Runnable {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ zzcgr f31566VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ int f31567EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ int f31568hKqkFVOX;

    public zzcgm(zzcgr zzcgrVar, int i, int i2) {
        this.f31568hKqkFVOX = i;
        this.f31567EcrQTnpuWeUz = i2;
        Objects.requireNonNull(zzcgrVar);
        this.f31566VOXoBRSAa = zzcgrVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzcgr zzcgrVar = this.f31566VOXoBRSAa;
        if (zzcgrVar.m32348XoBRSAaYbLdHgw() != null) {
            zzcgrVar.m32348XoBRSAaYbLdHgw().mo32372puWeUzyhK(this.f31568hKqkFVOX, this.f31567EcrQTnpuWeUz);
        }
    }
}
