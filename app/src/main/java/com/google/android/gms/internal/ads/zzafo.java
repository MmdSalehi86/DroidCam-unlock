package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public class zzafo implements zzahb {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final long f26674EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final long f26675RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int f26676ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final long f26677zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final long f26678jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final boolean f26679qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int f26680oBRSAaY;

    public zzafo(long j, long j2, int i, int i2, boolean z, boolean z2) {
        long jM29359lCixm;
        this.f26677zyhKqkFVOX = j;
        this.f26674EcrQTnpuWeUzy = j2;
        this.f26676ixm = i2 == -1 ? 1 : i2;
        this.f26680oBRSAaY = i;
        this.f26679qkFVOXoBRSAaY = z2;
        if (j == -1) {
            this.f26675RSAaYb = -1L;
            jM29359lCixm = -9223372036854775807L;
        } else {
            this.f26675RSAaYb = j - j2;
            jM29359lCixm = m29359lCixm(j, j2, i);
        }
        this.f26678jtfZsNJMlC = jM29359lCixm;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static long m29359lCixm(long j, long j2, int i) {
        return (Math.max(0L, j - j2) * 8000000) / ((long) i);
    }

    @Override // com.google.android.gms.internal.ads.zzahb
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final boolean mo29319EcrQTnpuWeUzy() {
        return this.f26675RSAaYb != -1;
    }

    @Override // com.google.android.gms.internal.ads.zzahb
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final zzagz mo29322ixm(long j) {
        long j2 = this.f26675RSAaYb;
        if (j2 == -1) {
            zzahc zzahcVar = new zzahc(0L, this.f26674EcrQTnpuWeUzy);
            return new zzagz(zzahcVar, zzahcVar);
        }
        long j3 = ((long) this.f26680oBRSAaY) * j;
        long j4 = this.f26676ixm;
        long jMin = ((j3 / 8000000) / j4) * j4;
        if (j2 != -1) {
            jMin = Math.min(jMin, j2 - j4);
        }
        long jMax = this.f26674EcrQTnpuWeUzy + Math.max(jMin, 0L);
        long jM29360qkFVOXoBRSAaY = m29360qkFVOXoBRSAaY(jMax);
        zzahc zzahcVar2 = new zzahc(jM29360qkFVOXoBRSAaY, jMax);
        if (j2 != -1 && jM29360qkFVOXoBRSAaY < j) {
            long j5 = jMax + j4;
            if (j5 < this.f26677zyhKqkFVOX) {
                return new zzagz(zzahcVar2, new zzahc(m29360qkFVOXoBRSAaY(j5), j5));
            }
        }
        return new zzagz(zzahcVar2, zzahcVar2);
    }

    @Override // com.google.android.gms.internal.ads.zzahb
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final boolean mo29323puWeUzyhK() {
        return this.f26679qkFVOXoBRSAaY;
    }

    @Override // com.google.android.gms.internal.ads.zzahb
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final long mo29324zyhKqkFVOX() {
        return this.f26678jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final long m29360qkFVOXoBRSAaY(long j) {
        return m29359lCixm(j, this.f26674EcrQTnpuWeUzy, this.f26680oBRSAaY);
    }
}
