package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzku implements Runnable {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ boolean f48455VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final /* synthetic */ zzli f48456RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ long f48457EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ zzjk f48458hKqkFVOX;

    public zzku(zzli zzliVar, zzjk zzjkVar, long j, boolean z) {
        this.f48458hKqkFVOX = zzjkVar;
        this.f48457EcrQTnpuWeUz = j;
        this.f48455VOXoBRSAa = z;
        Objects.requireNonNull(zzliVar);
        this.f48456RSAaY = zzliVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzli zzliVar = this.f48456RSAaY;
        zzjk zzjkVar = this.f48458hKqkFVOX;
        zzliVar.m45247RSAaYbLdHgwGP(zzjkVar);
        zzliVar.m45271Cixm(zzjkVar, this.f48457EcrQTnpuWeUz, false, this.f48455VOXoBRSAa);
    }
}
