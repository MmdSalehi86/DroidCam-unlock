package com.google.android.gms.internal.ads;

import com.inmobi.media.core.config.models.AdConfig;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhjv {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static long m38131EcrQTnpuWeUzy(byte[] bArr, int i) {
        int i2 = bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int i3 = bArr[i + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int i4 = bArr[i + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        return ((long) (((bArr[i + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | (i3 << 8) | i2 | (i4 << 16))) & 4294967295L;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static void m38132RSAaYb(byte[] bArr, long j, int i) {
        for (int i2 = 0; i2 < 4; i2++) {
            bArr[i + i2] = (byte) (255 & j);
            j >>= 8;
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static long m38133ixm(byte[] bArr, int i, int i2) {
        return (m38131EcrQTnpuWeUzy(bArr, i) >> i2) & 67108863;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static byte[] m38134zyhKqkFVOX(byte[] bArr, byte[] bArr2) {
        long jM38133ixm = m38133ixm(bArr, 0, 0);
        long jM38133ixm2 = m38133ixm(bArr, 3, 2) & 67108611;
        long jM38133ixm3 = m38133ixm(bArr, 6, 4) & 67092735;
        long jM38133ixm4 = m38133ixm(bArr, 9, 6) & 66076671;
        long jM38133ixm5 = m38133ixm(bArr, 12, 8) & 1048575;
        int i = 17;
        byte[] bArr3 = new byte[17];
        long j = 0;
        int i2 = 0;
        long j2 = 0;
        long j3 = 0;
        long j4 = 0;
        long j5 = 0;
        while (true) {
            int length = bArr2.length;
            if (i2 >= length) {
                long j6 = j + (j2 >> 26);
                long j7 = j6 & 67108863;
                long j8 = j3 + (j6 >> 26);
                long j9 = j8 & 67108863;
                long j10 = j4 + (j8 >> 26);
                long j11 = j10 & 67108863;
                long j12 = j5 + ((j10 >> 26) * 5);
                long j13 = j12 & 67108863;
                long j14 = j13 + 5;
                long j15 = (j2 & 67108863) + (j12 >> 26);
                long j16 = j15 + (j14 >> 26);
                long j17 = (j16 >> 26) + j7;
                long j18 = j9 + (j17 >> 26);
                long j19 = (j11 + (j18 >> 26)) - 67108864;
                long j20 = j19 >> 63;
                long j21 = ~j20;
                long j22 = (j15 & j20) | (j16 & 67108863 & j21);
                long j23 = (j7 & j20) | (j17 & 67108863 & j21);
                long j24 = (j9 & j20) | (j18 & 67108863 & j21);
                long j25 = (j11 & j20) | (j19 & j21);
                long jM38131EcrQTnpuWeUzy = (((j20 & j13) | (j14 & 67108863 & j21) | (j22 << 26)) & 4294967295L) + m38131EcrQTnpuWeUzy(bArr, 16);
                long jM38131EcrQTnpuWeUzy2 = (((j22 >> 6) | (j23 << 20)) & 4294967295L) + m38131EcrQTnpuWeUzy(bArr, 20);
                long jM38131EcrQTnpuWeUzy3 = (((j23 >> 12) | (j24 << 14)) & 4294967295L) + m38131EcrQTnpuWeUzy(bArr, 24);
                long jM38131EcrQTnpuWeUzy4 = (((j24 >> 18) | (j25 << 8)) & 4294967295L) + m38131EcrQTnpuWeUzy(bArr, 28);
                byte[] bArr4 = new byte[16];
                m38132RSAaYb(bArr4, jM38131EcrQTnpuWeUzy & 4294967295L, 0);
                long j26 = jM38131EcrQTnpuWeUzy2 + (jM38131EcrQTnpuWeUzy >> 32);
                m38132RSAaYb(bArr4, j26 & 4294967295L, 4);
                long j27 = jM38131EcrQTnpuWeUzy3 + (j26 >> 32);
                m38132RSAaYb(bArr4, j27 & 4294967295L, 8);
                m38132RSAaYb(bArr4, (jM38131EcrQTnpuWeUzy4 + (j27 >> 32)) & 4294967295L, 12);
                return bArr4;
            }
            int iMin = Math.min(16, length - i2);
            System.arraycopy(bArr2, i2, bArr3, 0, iMin);
            bArr3[iMin] = 1;
            if (iMin != 16) {
                Arrays.fill(bArr3, iMin + 1, i, (byte) 0);
            }
            long j28 = jM38133ixm5 * 5;
            long j29 = jM38133ixm4 * 5;
            long j30 = jM38133ixm3 * 5;
            long jM38133ixm6 = j5 + m38133ixm(bArr3, 0, 0);
            long jM38133ixm7 = j2 + m38133ixm(bArr3, 3, 2);
            long jM38133ixm8 = j + m38133ixm(bArr3, 6, 4);
            long jM38133ixm9 = j3 + m38133ixm(bArr3, 9, 6);
            long jM38133ixm10 = j4 + (m38133ixm(bArr3, 12, 8) | ((long) (bArr3[16] << 24)));
            long j31 = jM38133ixm7 * jM38133ixm;
            long j32 = jM38133ixm7 * jM38133ixm2;
            long j33 = jM38133ixm7 * jM38133ixm3;
            long j34 = jM38133ixm9 * jM38133ixm;
            long j35 = jM38133ixm7 * jM38133ixm4;
            long j36 = jM38133ixm10 * jM38133ixm;
            long j37 = (jM38133ixm6 * jM38133ixm) + (jM38133ixm7 * j28) + (jM38133ixm8 * j29) + (jM38133ixm9 * j30) + (jM38133ixm2 * 5 * jM38133ixm10);
            long j38 = (jM38133ixm6 * jM38133ixm2) + j31 + (jM38133ixm8 * j28) + (jM38133ixm9 * j29) + (j30 * jM38133ixm10) + (j37 >> 26);
            long j39 = (jM38133ixm6 * jM38133ixm3) + j32 + (jM38133ixm8 * jM38133ixm) + (jM38133ixm9 * j28) + (j29 * jM38133ixm10) + (j38 >> 26);
            long j40 = (jM38133ixm6 * jM38133ixm4) + j33 + (jM38133ixm8 * jM38133ixm2) + j34 + (jM38133ixm10 * j28) + (j39 >> 26);
            long j41 = (jM38133ixm6 * jM38133ixm5) + j35 + (jM38133ixm8 * jM38133ixm3) + (jM38133ixm9 * jM38133ixm2) + j36 + (j40 >> 26);
            long j42 = (j37 & 67108863) + ((j41 >> 26) * 5);
            j2 = (j38 & 67108863) + (j42 >> 26);
            i2 += 16;
            j = j39 & 67108863;
            j3 = j40 & 67108863;
            j4 = j41 & 67108863;
            i = 17;
            j5 = j42 & 67108863;
        }
    }
}
