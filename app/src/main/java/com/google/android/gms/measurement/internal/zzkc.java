package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzkc implements Runnable {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ Object f48410VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final /* synthetic */ long f48411RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ String f48412EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final /* synthetic */ zzli f48413LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ String f48414hKqkFVOX;

    public zzkc(zzli zzliVar, String str, String str2, Object obj, long j) {
        this.f48414hKqkFVOX = str;
        this.f48412EcrQTnpuWeUz = str2;
        this.f48410VOXoBRSAa = obj;
        this.f48411RSAaY = j;
        Objects.requireNonNull(zzliVar);
        this.f48413LdHgwGPDjtfZsNJM = zzliVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f48413LdHgwGPDjtfZsNJM.m45234RSAaY(this.f48414hKqkFVOX, this.f48412EcrQTnpuWeUz, this.f48410VOXoBRSAa, this.f48411RSAaY);
    }
}
