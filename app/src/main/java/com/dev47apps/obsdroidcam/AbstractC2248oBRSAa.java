package com.dev47apps.obsdroidcam;

import java.io.File;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.㠮öⴝÒᩔä㔃o㝟B㭉íឨüᩈÎフÔ㽧ýべRᎪSⲬA㖤ÑὝaᾍêⴣã, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2248oBRSAa {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final boolean m25386EcrQTnpuWeUzy(File file) {
        N.m18278jtfZsNJMlC(file, "<this>");
        String path = file.getPath();
        N.m18281oBRSAaY(path, "getPath(...)");
        return m25387zyhKqkFVOX(path) > 0;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final int m25387zyhKqkFVOX(String str) {
        int iM18519Cixm;
        char c = File.separatorChar;
        int iM18519Cixm2 = Pk.m18519Cixm(str, c, 0, false, 4, null);
        if (iM18519Cixm2 == 0) {
            if (str.length() <= 1 || str.charAt(1) != c || (iM18519Cixm = Pk.m18519Cixm(str, c, 2, false, 4, null)) < 0) {
                return 1;
            }
            int iM18519Cixm3 = Pk.m18519Cixm(str, c, iM18519Cixm + 1, false, 4, null);
            return iM18519Cixm3 >= 0 ? iM18519Cixm3 + 1 : str.length();
        }
        if (iM18519Cixm2 > 0 && str.charAt(iM18519Cixm2 - 1) == ':') {
            return iM18519Cixm2 + 1;
        }
        if (iM18519Cixm2 == -1 && Pk.m18517x6428a58a(str, ':', false, 2, null)) {
            return str.length();
        }
        return 0;
    }
}
