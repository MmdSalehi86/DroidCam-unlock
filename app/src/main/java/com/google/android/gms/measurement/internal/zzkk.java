package com.google.android.gms.measurement.internal;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
final class zzkk implements Runnable {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ String f48431VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final /* synthetic */ boolean f48432RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ String f48433EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final /* synthetic */ zzli f48434LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ AtomicReference f48435hKqkFVOX;

    public zzkk(zzli zzliVar, AtomicReference atomicReference, String str, String str2, String str3, boolean z) {
        this.f48435hKqkFVOX = atomicReference;
        this.f48433EcrQTnpuWeUz = str2;
        this.f48431VOXoBRSAa = str3;
        this.f48432RSAaY = z;
        Objects.requireNonNull(zzliVar);
        this.f48434LdHgwGPDjtfZsNJM = zzliVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f48434LdHgwGPDjtfZsNJM.f48345zyhKqkFVOX.m45137XoBRSAaYbLdHgw().m45320Cixm(this.f48435hKqkFVOX, null, this.f48433EcrQTnpuWeUz, this.f48431VOXoBRSAa, this.f48432RSAaY);
    }
}
