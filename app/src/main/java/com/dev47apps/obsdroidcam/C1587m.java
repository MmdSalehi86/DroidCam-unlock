package com.dev47apps.obsdroidcam;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Ꮃm㓼Ë㷤ëᙑ㿄㸘ᏪᏒᗝỵ㒟ᘤⴔᛘႁ, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C1587m {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final int f20797RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static int f20798ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final C1587m f20799zyhKqkFVOX = new C1587m();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final C1769NJMlCixm f20796EcrQTnpuWeUzy = new C1769NJMlCixm();

    static {
        Object objM17575EcrQTnpuWeUzy;
        try {
            C0227Gf.zyhKqkFVOX zyhkqkfvox = C0227Gf.f16917EcrQTnpuWeUz;
            String property = System.getProperty("kotlinx.serialization.json.pool.size");
            N.m18281oBRSAaY(property, "getProperty(\"kotlinx.ser…lization.json.pool.size\")");
            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(Lk.m18046zyhKqkFVOX(property));
        } catch (Throwable th) {
            C0227Gf.zyhKqkFVOX zyhkqkfvox2 = C0227Gf.f16917EcrQTnpuWeUz;
            objM17575EcrQTnpuWeUzy = C0227Gf.m17575EcrQTnpuWeUzy(AbstractC0235Hf.m17633zyhKqkFVOX(th));
        }
        if (C0227Gf.m17582qkFVOXoBRSAaY(objM17575EcrQTnpuWeUzy)) {
            objM17575EcrQTnpuWeUzy = null;
        }
        Integer num = (Integer) objM17575EcrQTnpuWeUzy;
        f20797RSAaYb = num != null ? num.intValue() : 1048576;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final char[] m22578EcrQTnpuWeUzy() {
        char[] cArr;
        synchronized (this) {
            cArr = (char[]) f20796EcrQTnpuWeUzy.m23410lCixm();
            if (cArr != null) {
                f20798ixm -= cArr.length;
            } else {
                cArr = null;
            }
        }
        return cArr == null ? new char[128] : cArr;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void m22579zyhKqkFVOX(char[] cArr) {
        N.m18278jtfZsNJMlC(cArr, "array");
        synchronized (this) {
            try {
                int i = f20798ixm;
                if (cArr.length + i < f20797RSAaYb) {
                    f20798ixm = i + cArr.length;
                    f20796EcrQTnpuWeUzy.addLast(cArr);
                }
                Ho ho = Ho.f16996zyhKqkFVOX;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
