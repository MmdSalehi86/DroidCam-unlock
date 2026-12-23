package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzgw implements Runnable {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final Throwable f48066VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final byte[] f48067RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final int f48068EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final String f48069LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final Map f48070jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final zzgv f48071hKqkFVOX;

    public /* synthetic */ zzgw(String str, zzgv zzgvVar, int i, Throwable th, byte[] bArr, Map map, byte[] bArr2) {
        Preconditions.m28484qkFVOXoB(zzgvVar);
        this.f48071hKqkFVOX = zzgvVar;
        this.f48068EcrQTnpuWeUz = i;
        this.f48066VOXoBRSAa = th;
        this.f48067RSAaY = bArr;
        this.f48069LdHgwGPDjtfZsNJM = str;
        this.f48070jtfZsNJMlC = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f48071hKqkFVOX.mo44934zyhKqkFVOX(this.f48069LdHgwGPDjtfZsNJM, this.f48068EcrQTnpuWeUz, this.f48066VOXoBRSAa, this.f48067RSAaY, this.f48070jtfZsNJMlC);
    }
}
