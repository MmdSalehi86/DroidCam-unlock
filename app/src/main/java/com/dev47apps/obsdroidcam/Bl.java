package com.dev47apps.obsdroidcam;

/* JADX INFO: loaded from: classes3.dex */
public abstract /* synthetic */ class Bl {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final long m17136EcrQTnpuWeUzy(String str, long j, long j2, long j3) {
        String strM22027RSAaYb = AbstractC1526zl.m22027RSAaYb(str);
        if (strM22027RSAaYb == null) {
            return j;
        }
        Long lM18043DjtfZsNJMl = Lk.m18043DjtfZsNJMl(strM22027RSAaYb);
        if (lM18043DjtfZsNJMl == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + strM22027RSAaYb + '\'').toString());
        }
        long jLongValue = lM18043DjtfZsNJMl.longValue();
        if (j2 <= jLongValue && jLongValue <= j3) {
            return jLongValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j2 + ".." + j3 + ", but is '" + jLongValue + '\'').toString());
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final boolean m17137RSAaYb(String str, boolean z) {
        String strM22027RSAaYb = AbstractC1526zl.m22027RSAaYb(str);
        return strM22027RSAaYb != null ? Boolean.parseBoolean(strM22027RSAaYb) : z;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final String m17138ixm(String str, String str2) {
        String strM22027RSAaYb = AbstractC1526zl.m22027RSAaYb(str);
        return strM22027RSAaYb == null ? str2 : strM22027RSAaYb;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final int m17139zyhKqkFVOX(String str, int i, int i2, int i3) {
        return (int) AbstractC1526zl.m22028ixm(str, i, i2, i3);
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static /* synthetic */ long m17140jtfZsNJMlC(String str, long j, long j2, long j3, int i, Object obj) {
        if ((i & 4) != 0) {
            j2 = 1;
        }
        long j4 = j2;
        if ((i & 8) != 0) {
            j3 = Long.MAX_VALUE;
        }
        return AbstractC1526zl.m22028ixm(str, j, j4, j3);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static /* synthetic */ int m17141oBRSAaY(String str, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i2 = 1;
        }
        if ((i4 & 8) != 0) {
            i3 = Integer.MAX_VALUE;
        }
        return AbstractC1526zl.m22026EcrQTnpuWeUzy(str, i, i2, i3);
    }
}
