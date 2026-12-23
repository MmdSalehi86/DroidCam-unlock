package com.dev47apps.obsdroidcam;

import com.inmobi.media.core.config.models.AdConfig;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ὍqᣬÍჇk㼗FᘁVㄫçᯤOမÕᾭØ㿦XቬÞ㼂öṮÒ㫉ä㹢o㒹Bቿíⅷü㞣ÎᛢÔᛥýℷR, reason: invalid class name */
/* JADX INFO: loaded from: classes2.dex */
public abstract class qkFVOXoBR {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static boolean m24036EcrQTnpuWeUzy(char[] cArr, char c) {
        for (char c2 : cArr) {
            if (c2 == c) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static char m24037ixm(byte b, byte b2) {
        return (char) ((b << 8) | (b2 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static char m24038zyhKqkFVOX(long j) {
        char c = (char) j;
        AbstractC0342Vc.m19222qkFVOXoBRSAaY(((long) c) == j, "Out of range: %s", j);
        return c;
    }
}
