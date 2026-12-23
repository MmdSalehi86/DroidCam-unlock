package com.google.android.gms.internal.ads;

import com.dev47apps.obsdroidcam.AE;

/* JADX INFO: loaded from: classes2.dex */
final class zzakw implements zzakt {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f27250EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int f27251RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final long f27252ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final long f27253zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final long f27254jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final long[] f27255qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final long f27256oBRSAaY;

    public zzakw(long j, int i, long j2, int i2, long j3, long[] jArr) {
        this.f27253zyhKqkFVOX = j;
        this.f27250EcrQTnpuWeUzy = i;
        this.f27252ixm = j2;
        this.f27251RSAaYb = i2;
        this.f27256oBRSAaY = j3;
        this.f27255qkFVOXoBRSAaY = jArr;
        this.f27254jtfZsNJMlC = j3 != -1 ? j + j3 : -1L;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static zzakw m29596qkFVOXoBRSAaY(zzakv zzakvVar, long j) {
        long jM29595EcrQTnpuWeUzy = zzakvVar.m29595EcrQTnpuWeUzy();
        if (jM29595EcrQTnpuWeUzy == -9223372036854775807L) {
            return null;
        }
        zzagv zzagvVar = zzakvVar.f27246zyhKqkFVOX;
        return new zzakw(j, zzagvVar.f26769ixm, jM29595EcrQTnpuWeUzy, zzagvVar.f26771jtfZsNJMlC, zzakvVar.f27245ixm, zzakvVar.f27248qkFVOXoBRSAaY);
    }

    @Override // com.google.android.gms.internal.ads.zzahb
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final boolean mo29319EcrQTnpuWeUzy() {
        return this.f27255qkFVOXoBRSAaY != null;
    }

    @Override // com.google.android.gms.internal.ads.zzakt
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public final long mo29578RSAaYb(long j) {
        if (!mo29319EcrQTnpuWeUzy()) {
            return 0L;
        }
        long j2 = j - this.f27253zyhKqkFVOX;
        if (j2 <= this.f27250EcrQTnpuWeUzy) {
            return 0L;
        }
        long[] jArr = this.f27255qkFVOXoBRSAaY;
        jArr.getClass();
        double d = (j2 * 256.0d) / this.f27256oBRSAaY;
        int iM35677OXoBRS = zzfl.m35677OXoBRS(jArr, (long) d, true, true);
        long jM29597lCixm = m29597lCixm(iM35677OXoBRS);
        long j3 = jArr[iM35677OXoBRS];
        int i = iM35677OXoBRS + 1;
        long jM29597lCixm2 = m29597lCixm(i);
        long j4 = iM35677OXoBRS == 99 ? 256L : jArr[i];
        return jM29597lCixm + Math.round((j3 == j4 ? 0.0d : (d - j3) / (j4 - j3)) * (jM29597lCixm2 - jM29597lCixm));
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final long m29597lCixm(int i) {
        return (this.f27252ixm * ((long) i)) / 100;
    }

    @Override // com.google.android.gms.internal.ads.zzahb
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final zzagz mo29322ixm(long j) {
        if (!mo29319EcrQTnpuWeUzy()) {
            zzahc zzahcVar = new zzahc(0L, this.f27253zyhKqkFVOX + ((long) this.f27250EcrQTnpuWeUzy));
            return new zzagz(zzahcVar, zzahcVar);
        }
        long j2 = this.f27252ixm;
        String str = zzfl.f39469zyhKqkFVOX;
        long jMax = Math.max(0L, Math.min(j, j2));
        double d = (jMax * 100.0d) / j2;
        double d2 = 0.0d;
        if (d > 0.0d) {
            if (d >= 100.0d) {
                d2 = 256.0d;
            } else {
                int i = (int) d;
                long[] jArr = this.f27255qkFVOXoBRSAaY;
                jArr.getClass();
                double d3 = jArr[i];
                d2 = d3 + ((d - ((double) i)) * ((i == 99 ? 256.0d : jArr[i + 1]) - d3));
            }
        }
        long j3 = this.f27256oBRSAaY;
        zzahc zzahcVar2 = new zzahc(jMax, this.f27253zyhKqkFVOX + Math.max(this.f27250EcrQTnpuWeUzy, Math.min(Math.round((d2 / 256.0d) * j3), j3 - 1)));
        return new zzagz(zzahcVar2, zzahcVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzahb
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public /* synthetic */ boolean mo29323puWeUzyhK() {
        return AE.m16939zyhKqkFVOX(this);
    }

    @Override // com.google.android.gms.internal.ads.zzahb
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final long mo29324zyhKqkFVOX() {
        return this.f27252ixm;
    }

    @Override // com.google.android.gms.internal.ads.zzakt
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final int mo29580jtfZsNJMlC() {
        return this.f27251RSAaYb;
    }

    @Override // com.google.android.gms.internal.ads.zzakt
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final long mo29581oBRSAaY() {
        return this.f27254jtfZsNJMlC;
    }
}
