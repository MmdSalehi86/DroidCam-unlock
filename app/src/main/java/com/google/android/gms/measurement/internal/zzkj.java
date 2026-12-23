package com.google.android.gms.measurement.internal;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
final class zzkj implements Runnable {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ String f48427VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final /* synthetic */ zzli f48428RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ String f48429EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ AtomicReference f48430hKqkFVOX;

    public zzkj(zzli zzliVar, AtomicReference atomicReference, String str, String str2, String str3) {
        this.f48430hKqkFVOX = atomicReference;
        this.f48429EcrQTnpuWeUz = str2;
        this.f48427VOXoBRSAa = str3;
        Objects.requireNonNull(zzliVar);
        this.f48428RSAaY = zzliVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f48428RSAaY.f48345zyhKqkFVOX.m45137XoBRSAaYbLdHgw().m45332SAaYbLdH(this.f48430hKqkFVOX, null, this.f48429EcrQTnpuWeUz, this.f48427VOXoBRSAa);
    }
}
