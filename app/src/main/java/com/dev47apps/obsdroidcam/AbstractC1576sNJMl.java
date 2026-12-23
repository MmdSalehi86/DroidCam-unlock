package com.dev47apps.obsdroidcam;

import java.math.RoundingMode;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ዣèᲯÙいsᑹN㞃JẈÀ㯆ðⴁMᦚéᐣú㱗lḱþ㠡ùᱤòᑢÿ, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1576sNJMl {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final double f20737zyhKqkFVOX = Math.log(2.0d);

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final double[] f20736EcrQTnpuWeUzy = {1.0d, 2.0922789888E13d, 2.631308369336935E35d, 1.2413915592536073E61d, 1.2688693218588417E89d, 7.156945704626381E118d, 9.916779348709496E149d, 1.974506857221074E182d, 3.856204823625804E215d, 5.5502938327393044E249d, 4.7147236359920616E284d};

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ዣèᲯÙいsᑹN㞃JẈÀ㯆ðⴁMᦚéᐣú㱗lḱþ㠡ùᱤòᑢÿ$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static /* synthetic */ class zyhKqkFVOX {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static final /* synthetic */ int[] f20738zyhKqkFVOX;

        static {
            int[] iArr = new int[RoundingMode.values().length];
            f20738zyhKqkFVOX = iArr;
            try {
                iArr[RoundingMode.UNNECESSARY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20738zyhKqkFVOX[RoundingMode.FLOOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20738zyhKqkFVOX[RoundingMode.CEILING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f20738zyhKqkFVOX[RoundingMode.DOWN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f20738zyhKqkFVOX[RoundingMode.UP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f20738zyhKqkFVOX[RoundingMode.HALF_EVEN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f20738zyhKqkFVOX[RoundingMode.HALF_UP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f20738zyhKqkFVOX[RoundingMode.HALF_DOWN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static double m22456EcrQTnpuWeUzy(double d, RoundingMode roundingMode) {
        if (!AbstractC1654puWeUzyh.m22782EcrQTnpuWeUzy(d)) {
            throw new ArithmeticException("input is infinite or NaN");
        }
        switch (zyhKqkFVOX.f20738zyhKqkFVOX[roundingMode.ordinal()]) {
            case 1:
                AbstractC1367w5.m21710oBRSAaY(m22458zyhKqkFVOX(d));
                return d;
            case 2:
                return (d >= 0.0d || m22458zyhKqkFVOX(d)) ? d : ((long) d) - 1;
            case 3:
                return (d <= 0.0d || m22458zyhKqkFVOX(d)) ? d : ((long) d) + 1;
            case 4:
                return d;
            case 5:
                if (m22458zyhKqkFVOX(d)) {
                    return d;
                }
                return ((long) d) + ((long) (d > 0.0d ? 1 : -1));
            case 6:
                return Math.rint(d);
            case 7:
                double dRint = Math.rint(d);
                return Math.abs(d - dRint) == 0.5d ? d + Math.copySign(0.5d, d) : dRint;
            case 8:
                double dRint2 = Math.rint(d);
                return Math.abs(d - dRint2) == 0.5d ? d : dRint2;
            default:
                throw new AssertionError();
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static long m22457ixm(double d, RoundingMode roundingMode) {
        double dM22456EcrQTnpuWeUzy = m22456EcrQTnpuWeUzy(d, roundingMode);
        AbstractC1367w5.m21709zyhKqkFVOX(((-9.223372036854776E18d) - dM22456EcrQTnpuWeUzy < 1.0d) & (dM22456EcrQTnpuWeUzy < 9.223372036854776E18d), d, roundingMode);
        return (long) dM22456EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static boolean m22458zyhKqkFVOX(double d) {
        if (AbstractC1654puWeUzyh.m22782EcrQTnpuWeUzy(d)) {
            return d == 0.0d || 52 - Long.numberOfTrailingZeros(AbstractC1654puWeUzyh.m22783zyhKqkFVOX(d)) <= Math.getExponent(d);
        }
        return false;
    }
}
