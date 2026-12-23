package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzcgk implements Runnable {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ zzcgr f31562VOXoBRSAa;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ String f31563EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ String f31564hKqkFVOX;

    public zzcgk(zzcgr zzcgrVar, String str, String str2) {
        this.f31564hKqkFVOX = str;
        this.f31563EcrQTnpuWeUz = str2;
        Objects.requireNonNull(zzcgrVar);
        this.f31562VOXoBRSAa = zzcgrVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzcgr zzcgrVar = this.f31562VOXoBRSAa;
        if (zzcgrVar.m32348XoBRSAaYbLdHgw() != null) {
            zzcgrVar.m32348XoBRSAaYbLdHgw().mo32368DjtfZs(this.f31564hKqkFVOX, this.f31563EcrQTnpuWeUz);
        }
    }
}
