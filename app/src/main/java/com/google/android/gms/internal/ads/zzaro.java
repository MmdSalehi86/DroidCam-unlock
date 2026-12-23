package com.google.android.gms.internal.ads;

import java.math.RoundingMode;

/* JADX INFO: loaded from: classes2.dex */
final class zzaro implements zzarn {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzahk f28253EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzv f28254RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzarr f28255ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public long f28256puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzagb f28257zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public long f28258jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public int f28259qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int f28260oBRSAaY;

    public zzaro(zzagb zzagbVar, zzahk zzahkVar, zzarr zzarrVar, String str, int i) throws zzat {
        this.f28257zyhKqkFVOX = zzagbVar;
        this.f28253EcrQTnpuWeUzy = zzahkVar;
        this.f28255ixm = zzarrVar;
        int i2 = zzarrVar.f28268EcrQTnpuWeUzy * zzarrVar.f28273oBRSAaY;
        int i3 = zzarrVar.f28269RSAaYb;
        int i4 = i2 / 8;
        if (i3 != i4) {
            StringBuilder sb = new StringBuilder(String.valueOf(i4).length() + 28 + String.valueOf(i3).length());
            sb.append("Expected block size: ");
            sb.append(i4);
            sb.append("; got: ");
            sb.append(i3);
            throw zzat.m30124EcrQTnpuWeUzy(sb.toString(), null);
        }
        int i5 = zzarrVar.f28270ixm * i4;
        int i6 = i5 * 8;
        int iMax = Math.max(i4, i5 / 10);
        this.f28260oBRSAaY = iMax;
        zzt zztVar = new zzt();
        zztVar.m40897oBRSAaYb("audio/wav");
        zztVar.m40864xm(str);
        zztVar.m40829EcrQTnpuW(i6);
        zztVar.m40826hKqkFVOXoB(i6);
        zztVar.m40869qkFVOXoB(iMax);
        zztVar.m40884qkFVOXoBRSAaY(zzarrVar.f28268EcrQTnpuWeUzy);
        zztVar.m40871puWeUzyhK(zzarrVar.f28270ixm);
        zztVar.m40839lCixm(i);
        this.f28254RSAaYb = zztVar.m40858RSAaYbLdHgwGP();
    }

    @Override // com.google.android.gms.internal.ads.zzarn
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final void mo30043EcrQTnpuWeUzy(int i, long j) {
        zzaru zzaruVar = new zzaru(this.f28255ixm, 1, i, j);
        this.f28257zyhKqkFVOX.mo29412puWeUzyhK(zzaruVar);
        zzahk zzahkVar = this.f28253EcrQTnpuWeUzy;
        zzahkVar.mo29390puWeUzyhK(this.f28254RSAaYb);
        zzahkVar.mo29391jtfZsNJMlC(zzaruVar.mo29324zyhKqkFVOX());
    }

    @Override // com.google.android.gms.internal.ads.zzarn
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final boolean mo30045ixm(zzafz zzafzVar, long j) {
        int i;
        int i2;
        long j2 = j;
        while (j2 > 0 && (i = this.f28259qkFVOXoBRSAaY) < (i2 = this.f28260oBRSAaY)) {
            int iMo29392qkFVOXoBRSAaY = this.f28253EcrQTnpuWeUzy.mo29392qkFVOXoBRSAaY(zzafzVar, (int) Math.min(i2 - i, j2), true);
            if (iMo29392qkFVOXoBRSAaY == -1) {
                j2 = 0;
            } else {
                this.f28259qkFVOXoBRSAaY += iMo29392qkFVOXoBRSAaY;
                j2 -= (long) iMo29392qkFVOXoBRSAaY;
            }
        }
        zzarr zzarrVar = this.f28255ixm;
        int i3 = this.f28259qkFVOXoBRSAaY;
        int i4 = zzarrVar.f28269RSAaYb;
        int i5 = i3 / i4;
        if (i5 > 0) {
            long jM35691x6428a58a = this.f28258jtfZsNJMlC + zzfl.m35691x6428a58a(this.f28256puWeUzyhK, 1000000L, zzarrVar.f28270ixm, RoundingMode.DOWN);
            int i6 = i5 * i4;
            int i7 = this.f28259qkFVOXoBRSAaY - i6;
            this.f28253EcrQTnpuWeUzy.mo29393oBRSAaY(jM35691x6428a58a, 1, i6, i7, null);
            this.f28256puWeUzyhK += (long) i5;
            this.f28259qkFVOXoBRSAaY = i7;
        }
        return j2 <= 0;
    }

    @Override // com.google.android.gms.internal.ads.zzarn
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo30046zyhKqkFVOX(long j) {
        this.f28258jtfZsNJMlC = j;
        this.f28259qkFVOXoBRSAaY = 0;
        this.f28256puWeUzyhK = 0L;
    }
}
