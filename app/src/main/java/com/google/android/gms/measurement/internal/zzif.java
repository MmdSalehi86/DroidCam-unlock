package com.google.android.gms.measurement.internal;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzif implements Runnable {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ String f48266VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final /* synthetic */ long f48267RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ String f48268EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final /* synthetic */ zzjc f48269LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ String f48270hKqkFVOX;

    public zzif(zzjc zzjcVar, String str, String str2, String str3, long j) {
        this.f48270hKqkFVOX = str;
        this.f48268EcrQTnpuWeUz = str2;
        this.f48266VOXoBRSAa = str3;
        this.f48267RSAaY = j;
        Objects.requireNonNull(zzjcVar);
        this.f48269LdHgwGPDjtfZsNJM = zzjcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.f48270hKqkFVOX;
        if (str == null) {
            zzjc zzjcVar = this.f48269LdHgwGPDjtfZsNJM;
            zzjcVar.m45170zyhKqkFV().m45451fZsNJMlCixm(this.f48268EcrQTnpuWeUz, null);
        } else {
            zzlt zzltVar = new zzlt(this.f48266VOXoBRSAa, str, this.f48267RSAaY);
            zzjc zzjcVar2 = this.f48269LdHgwGPDjtfZsNJM;
            zzjcVar2.m45170zyhKqkFV().m45451fZsNJMlCixm(this.f48268EcrQTnpuWeUz, zzltVar);
        }
    }
}
