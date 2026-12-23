package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzwu implements zzze {

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public long f45032EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final zzgwm f45033hKqkFVOX;

    public zzwu(List list, List list2) {
        zzgzb zzgzbVar = zzgwm.f41865EcrQTnpuWeUz;
        zzgwj zzgwjVar = new zzgwj();
        zzgtj.m37387zyhKqkFVOX(list.size() == list2.size());
        for (int i = 0; i < list.size(); i++) {
            zzgwjVar.m37550qkFVOXoBRSAaY(new zzwt((zzze) list.get(i), (List) list2.get(i)));
        }
        this.f45033hKqkFVOX = zzgwjVar.m37547fZsNJMl();
        this.f45032EcrQTnpuWeUz = -9223372036854775807L;
    }

    @Override // com.google.android.gms.internal.ads.zzze
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public final long mo41207lCixm() {
        int i = 0;
        long jMin = Long.MAX_VALUE;
        while (true) {
            zzgwm zzgwmVar = this.f45033hKqkFVOX;
            if (i >= zzgwmVar.size()) {
                break;
            }
            long jMo41207lCixm = ((zzwt) zzgwmVar.get(i)).mo41207lCixm();
            if (jMo41207lCixm != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jMo41207lCixm);
            }
            i++;
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // com.google.android.gms.internal.ads.zzze
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final void mo41211ixm(long j) {
        int i = 0;
        while (true) {
            zzgwm zzgwmVar = this.f45033hKqkFVOX;
            if (i >= zzgwmVar.size()) {
                return;
            }
            ((zzwt) zzgwmVar.get(i)).mo41211ixm(j);
            i++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzze
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final boolean mo41212zyhKqkFVOX(zzma zzmaVar) {
        boolean zMo41212zyhKqkFVOX;
        boolean z = false;
        do {
            long jMo41207lCixm = mo41207lCixm();
            if (jMo41207lCixm == Long.MIN_VALUE) {
                break;
            }
            int i = 0;
            zMo41212zyhKqkFVOX = false;
            while (true) {
                zzgwm zzgwmVar = this.f45033hKqkFVOX;
                if (i >= zzgwmVar.size()) {
                    break;
                }
                long jMo41207lCixm2 = ((zzwt) zzgwmVar.get(i)).mo41207lCixm();
                boolean z2 = jMo41207lCixm2 != Long.MIN_VALUE && jMo41207lCixm2 <= zzmaVar.f44080zyhKqkFVOX;
                if (jMo41207lCixm2 == jMo41207lCixm || z2) {
                    zMo41212zyhKqkFVOX |= ((zzwt) zzgwmVar.get(i)).mo41212zyhKqkFVOX(zzmaVar);
                }
                i++;
            }
            z |= zMo41212zyhKqkFVOX;
        } while (zMo41212zyhKqkFVOX);
        return z;
    }

    @Override // com.google.android.gms.internal.ads.zzze
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public final long mo41213YbLdHgwGPDjtfZsN() {
        int i = 0;
        long jMin = Long.MAX_VALUE;
        long jMin2 = Long.MAX_VALUE;
        while (true) {
            zzgwm zzgwmVar = this.f45033hKqkFVOX;
            if (i >= zzgwmVar.size()) {
                break;
            }
            zzwt zzwtVar = (zzwt) zzgwmVar.get(i);
            long jMo41213YbLdHgwGPDjtfZsN = zzwtVar.mo41213YbLdHgwGPDjtfZsN();
            if ((zzwtVar.m41228EcrQTnpuWeUzy().contains(1) || zzwtVar.m41228EcrQTnpuWeUzy().contains(2) || zzwtVar.m41228EcrQTnpuWeUzy().contains(4)) && jMo41213YbLdHgwGPDjtfZsN != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jMo41213YbLdHgwGPDjtfZsN);
            }
            if (jMo41213YbLdHgwGPDjtfZsN != Long.MIN_VALUE) {
                jMin2 = Math.min(jMin2, jMo41213YbLdHgwGPDjtfZsN);
            }
            i++;
        }
        if (jMin != Long.MAX_VALUE) {
            this.f45032EcrQTnpuWeUz = jMin;
            return jMin;
        }
        if (jMin2 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        long j = this.f45032EcrQTnpuWeUz;
        return j != -9223372036854775807L ? j : jMin2;
    }

    @Override // com.google.android.gms.internal.ads.zzze
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public final boolean mo41214zyhKq() {
        int i = 0;
        while (true) {
            zzgwm zzgwmVar = this.f45033hKqkFVOX;
            if (i >= zzgwmVar.size()) {
                return false;
            }
            if (((zzwt) zzgwmVar.get(i)).mo41214zyhKq()) {
                return true;
            }
            i++;
        }
    }
}
