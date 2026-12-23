package com.google.android.gms.internal.ads;

import java.math.RoundingMode;

/* JADX INFO: loaded from: classes2.dex */
public final class zztt implements zztj {
    public zztt(zzts zztsVar) {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final int m40982EcrQTnpuWeUzy(int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = 250000;
        if (i3 == 0) {
            int iM40984zyhKqkFVOX = m40984zyhKqkFVOX(250000, i5, i4);
            int iM40984zyhKqkFVOX2 = m40984zyhKqkFVOX(750000, i5, i4);
            String str = zzfl.f39469zyhKqkFVOX;
            return Math.max(iM40984zyhKqkFVOX, Math.min(i * 4, iM40984zyhKqkFVOX2));
        }
        if (i3 == 1) {
            return zzhah.m37723zyhKqkFVOX((((long) m40983ixm(i2)) * 50000000) / 1000000);
        }
        if (i2 == 5) {
            i7 = 500000;
        } else if (i2 == 8) {
            i7 = 1000000;
            i2 = 8;
        }
        return zzhah.m37723zyhKqkFVOX((((long) i7) * ((long) (i6 != -1 ? zzgzz.m37687EcrQTnpuWeUzy(i6, 8, RoundingMode.CEILING) : m40983ixm(i2)))) / 1000000);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static int m40983ixm(int i) {
        int iM29417jtfZsNJMlC = zzagc.m29417jtfZsNJMlC(i);
        zzgtj.m37382lCixm(iM29417jtfZsNJMlC != -2147483647);
        return iM29417jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static int m40984zyhKqkFVOX(int i, int i2, int i3) {
        return zzhah.m37723zyhKqkFVOX(((((long) i) * ((long) i2)) * ((long) i3)) / 1000000);
    }
}
