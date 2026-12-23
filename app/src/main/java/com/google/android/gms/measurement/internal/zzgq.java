package com.google.android.gms.measurement.internal;

import android.util.Log;
import com.applovin.shadow.okio.Segment;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzgq implements Runnable {

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final /* synthetic */ Object f48039VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final /* synthetic */ Object f48040RSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final /* synthetic */ String f48041EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final /* synthetic */ Object f48042LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final /* synthetic */ zzgt f48043jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final /* synthetic */ int f48044hKqkFVOX;

    public zzgq(zzgt zzgtVar, int i, String str, Object obj, Object obj2, Object obj3) {
        this.f48044hKqkFVOX = i;
        this.f48041EcrQTnpuWeUz = str;
        this.f48039VOXoBRSAa = obj;
        this.f48040RSAaY = obj2;
        this.f48042LdHgwGPDjtfZsNJM = obj3;
        Objects.requireNonNull(zzgtVar);
        this.f48043jtfZsNJMlC = zzgtVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzgt zzgtVar = this.f48043jtfZsNJMlC;
        zzhg zzhgVarM45154AaYbLdHgwGPDjtfZ = zzgtVar.f48345zyhKqkFVOX.m45154AaYbLdHgwGPDjtfZ();
        if (!zzhgVarM45154AaYbLdHgwGPDjtfZ.m45178YbLdHgwGPDjtfZsN()) {
            Log.println(6, zzgtVar.m44926EcrQTnpuWeUz(), "Persisted config not initialized. Not logging error/warn");
            return;
        }
        if (zzgtVar.m44930jtfZsNJMlC() == 0) {
            zzib zzibVar = zzgtVar.f48345zyhKqkFVOX;
            if (zzibVar.m45141sNJMlCixm().m44675RSAaY()) {
                zzibVar.mo45146ixm();
                zzgtVar.m44919zyhKqkFVO('C');
            } else {
                zzibVar.mo45146ixm();
                zzgtVar.m44919zyhKqkFVO('c');
            }
        }
        if (zzgtVar.m44917lCixm() < 0) {
            zzgtVar.f48345zyhKqkFVOX.m45141sNJMlCixm().m44674VOXoBRSAa();
            zzgtVar.m44921ZsNJMlCixm(130000L);
        }
        int i = this.f48044hKqkFVOX;
        char cM44930jtfZsNJMlC = zzgtVar.m44930jtfZsNJMlC();
        long jM44917lCixm = zzgtVar.m44917lCixm();
        String str = this.f48041EcrQTnpuWeUz;
        Object obj = this.f48039VOXoBRSAa;
        Object obj2 = this.f48040RSAaY;
        Object obj3 = this.f48042LdHgwGPDjtfZsNJM;
        char cCharAt = "01VDIWEA?".charAt(i);
        String strM44913VOXoBRSAa = zzgt.m44913VOXoBRSAa(true, str, obj, obj2, obj3);
        int length = String.valueOf(cCharAt).length();
        StringBuilder sb = new StringBuilder(length + 1 + String.valueOf(cM44930jtfZsNJMlC).length() + String.valueOf(jM44917lCixm).length() + 1 + strM44913VOXoBRSAa.length());
        sb.append("2");
        sb.append(cCharAt);
        sb.append(cM44930jtfZsNJMlC);
        sb.append(jM44917lCixm);
        sb.append(":");
        sb.append(strM44913VOXoBRSAa);
        String string = sb.toString();
        if (string.length() > 1024) {
            string = str.substring(0, Segment.SHARE_MINIMUM);
        }
        zzhe zzheVar = zzhgVarM45154AaYbLdHgwGPDjtfZ.f48174oBRSAaY;
        if (zzheVar != null) {
            zzheVar.m45040zyhKqkFVOX(string, 1L);
        }
    }
}
