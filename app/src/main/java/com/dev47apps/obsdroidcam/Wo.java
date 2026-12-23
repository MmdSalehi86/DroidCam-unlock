package com.dev47apps.obsdroidcam;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Wo {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final int m19290EcrQTnpuWeUzy(long j, long j2) {
        return N.m18274puWeUzyhK(j ^ Long.MIN_VALUE, j2 ^ Long.MIN_VALUE);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final String m19291ixm(long j, int i) {
        if (j >= 0) {
            String string = Long.toString(j, AbstractC2380oBRS.m25701zyhKqkFVOX(i));
            N.m18281oBRSAaY(string, "toString(...)");
            return string;
        }
        long j2 = i;
        long j3 = ((j >>> 1) / j2) << 1;
        long j4 = j - (j3 * j2);
        if (j4 >= j2) {
            j4 -= j2;
            j3++;
        }
        StringBuilder sb = new StringBuilder();
        String string2 = Long.toString(j3, AbstractC2380oBRS.m25701zyhKqkFVOX(i));
        N.m18281oBRSAaY(string2, "toString(...)");
        sb.append(string2);
        String string3 = Long.toString(j4, AbstractC2380oBRS.m25701zyhKqkFVOX(i));
        N.m18281oBRSAaY(string3, "toString(...)");
        sb.append(string3);
        return sb.toString();
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final int m19292zyhKqkFVOX(int i, int i2) {
        return N.m18279qkFVOXoBRSAaY(i ^ BRSAaYbLdHgw.MUTABLE_FLAG_MASK, i2 ^ BRSAaYbLdHgw.MUTABLE_FLAG_MASK);
    }
}
