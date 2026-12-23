package com.google.android.gms.internal.ads;

import com.applovin.shadow.okhttp3.internal.platform.UByu.heJnkK;
import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhjz implements zzhdi {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f42465EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzhqd f42466ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final byte[] f42467zyhKqkFVOX;

    public zzhjz(byte[] bArr, zziaz zziazVar, int i) {
        this.f42466ixm = zziam.m39160EcrQTnpuWeUzy(zzhqb.m38403ixm(zzhqc.m38405EcrQTnpuWeUzy(bArr.length), zzibb.m39187zyhKqkFVOX(bArr, zzhdo.m37865zyhKqkFVOX())));
        this.f42467zyhKqkFVOX = zziazVar.m39183ixm();
        this.f42465EcrQTnpuWeUzy = i;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static zzhdi m38136EcrQTnpuWeUzy(zzhhw zzhhwVar) {
        zzhhwVar.m38056jtfZsNJMlC();
        zzhhwVar.m38056jtfZsNJMlC();
        return new zzhjz(zzhhwVar.m38057oBRSAaY().m39189ixm(zzhdo.m37865zyhKqkFVOX()), zzhhwVar.mo37930ixm(), zzhhwVar.m38056jtfZsNJMlC().m38061RSAaYb());
    }

    @Override // com.google.android.gms.internal.ads.zzhdi
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final byte[] mo37857zyhKqkFVOX(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null) {
            throw new NullPointerException("ciphertext is null");
        }
        byte[] bArr3 = this.f42467zyhKqkFVOX;
        int i = this.f42465EcrQTnpuWeUzy;
        int length = bArr.length;
        int length2 = bArr3.length;
        int i2 = i + length2;
        if (length < i2 + 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        if (!zzhnz.m38338oBRSAaY(bArr3, bArr)) {
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, length2, i2);
        byte[] bArr4 = {0, 1, 88, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        byte[] bArr5 = {0, 2, 88, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        int length3 = bArrCopyOfRange.length;
        if (length3 > 12 || length3 < 8) {
            throw new GeneralSecurityException(heJnkK.pkd);
        }
        System.arraycopy(bArrCopyOfRange, 0, bArr4, 4, length3);
        System.arraycopy(bArrCopyOfRange, 0, bArr5, 4, length3);
        zzhqd zzhqdVar = this.f42466ixm;
        byte[] bArr6 = new byte[32];
        System.arraycopy(zzhqdVar.mo38407zyhKqkFVOX(bArr4, 16), 0, bArr6, 0, 16);
        System.arraycopy(zzhqdVar.mo38407zyhKqkFVOX(bArr5, 16), 0, bArr6, 16, 16);
        if (!zzhkr.m38156zyhKqkFVOX(2)) {
            throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
        }
        SecretKey secretKeyM38087EcrQTnpuWeUzy = zzhiu.m38087EcrQTnpuWeUzy(bArr6);
        int i3 = i2 + 12;
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, i2, i3);
        if (bArrCopyOfRange2.length != 12) {
            throw new GeneralSecurityException("iv is wrong size");
        }
        if (length < i2 + 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        AlgorithmParameterSpec algorithmParameterSpecM38088ixm = zzhiu.m38088ixm(bArrCopyOfRange2, 0, 12);
        Cipher cipherM38089zyhKqkFVOX = zzhiu.m38089zyhKqkFVOX();
        cipherM38089zyhKqkFVOX.init(2, secretKeyM38087EcrQTnpuWeUzy, algorithmParameterSpecM38088ixm);
        if (bArr2 != null && bArr2.length != 0) {
            cipherM38089zyhKqkFVOX.updateAAD(bArr2);
        }
        return cipherM38089zyhKqkFVOX.doFinal(bArr, i3, length - i3);
    }
}
