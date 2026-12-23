package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.ECParameterSpec;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhzt {
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static ECParameterSpec m39138EcrQTnpuWeUzy(zzhzr zzhzrVar) throws NoSuchAlgorithmException {
        int iOrdinal = zzhzrVar.ordinal();
        if (iOrdinal == 0) {
            return zzhlg.f42534zyhKqkFVOX;
        }
        if (iOrdinal == 1) {
            return zzhlg.f42531EcrQTnpuWeUzy;
        }
        if (iOrdinal == 2) {
            return zzhlg.f42533ixm;
        }
        throw new NoSuchAlgorithmException("curve not implemented:".concat(zzhzrVar.toString()));
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static byte[] m39139ixm(byte[] bArr) {
        int length;
        int i = 0;
        while (true) {
            length = bArr.length;
            if (i >= length || bArr[i] != 0) {
                break;
            }
            i++;
        }
        if (i == length) {
            i = length - 1;
        }
        int i2 = (bArr[i] & 128) == 128 ? 1 : 0;
        int i3 = length - i;
        byte[] bArr2 = new byte[i3 + i2];
        System.arraycopy(bArr, i, bArr2, i2, i3);
        return bArr2;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static byte[] m39140zyhKqkFVOX(byte[] bArr) throws GeneralSecurityException {
        byte[] bArr2;
        int i;
        int length = bArr.length;
        if ((length & 1) != 0 || length == 0 || length > 132) {
            throw new GeneralSecurityException("Invalid IEEE_P1363 encoding");
        }
        int i2 = length >> 1;
        byte[] bArrM39139ixm = m39139ixm(Arrays.copyOf(bArr, i2));
        byte[] bArrM39139ixm2 = m39139ixm(Arrays.copyOfRange(bArr, i2, length));
        int length2 = bArrM39139ixm.length;
        int length3 = bArrM39139ixm2.length;
        int i3 = length2 + 4 + length3;
        if (i3 >= 128) {
            bArr2 = new byte[i3 + 3];
            bArr2[0] = 48;
            bArr2[1] = -127;
            bArr2[2] = (byte) i3;
            i = 3;
        } else {
            bArr2 = new byte[i3 + 2];
            bArr2[0] = 48;
            bArr2[1] = (byte) i3;
            i = 2;
        }
        int i4 = i + 1;
        bArr2[i] = 2;
        int i5 = i + 2;
        bArr2[i4] = (byte) length2;
        System.arraycopy(bArrM39139ixm, 0, bArr2, i5, length2);
        int i6 = i5 + length2;
        bArr2[i6] = 2;
        bArr2[i6 + 1] = (byte) length3;
        System.arraycopy(bArrM39139ixm2, 0, bArr2, i6 + 2, length3);
        return bArr2;
    }
}
