package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
public final class zzgea {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static byte[] m36905EcrQTnpuWeUzy(String str, boolean z) {
        byte[] bArrM37668lCixm = m36906ixm(z).m37668lCixm(str);
        if (bArrM37668lCixm.length != 0 || str.length() <= 0) {
            return bArrM37668lCixm;
        }
        throw new IllegalArgumentException("Unable to decode ".concat(str));
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static zzgzh m36906ixm(boolean z) {
        return z ? zzgzh.m37667YbLdHgwGPDjtfZsN().mo37662jtfZsNJMlC() : zzgzh.m37666fZsNJMl();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static String m36907zyhKqkFVOX(byte[] bArr, boolean z) {
        return m36906ixm(z).m37669puWeUzyhK(bArr, 0, bArr.length);
    }
}
