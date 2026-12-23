package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.spec.AlgorithmParameterSpec;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhzh implements zzhdi {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final byte[] f43140EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final SecretKey f43141zyhKqkFVOX;

    public zzhzh(byte[] bArr, zziaz zziazVar) throws GeneralSecurityException {
        if (!zzhkr.m38156zyhKqkFVOX(2)) {
            throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
        }
        this.f43141zyhKqkFVOX = zzhiu.m38087EcrQTnpuWeUzy(bArr);
        this.f43140EcrQTnpuWeUzy = zziazVar.m39183ixm();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static zzhdi m39124EcrQTnpuWeUzy(zzhfq zzhfqVar) {
        zzhfqVar.m37983jtfZsNJMlC();
        zzhfqVar.m37983jtfZsNJMlC();
        return new zzhzh(zzhfqVar.m37984oBRSAaY().m39189ixm(zzhdo.m37865zyhKqkFVOX()), zzhfqVar.mo37930ixm());
    }

    @Override // com.google.android.gms.internal.ads.zzhdi
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final byte[] mo37857zyhKqkFVOX(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        if (bArr == null) {
            throw new NullPointerException("ciphertext is null");
        }
        byte[] bArr3 = this.f43140EcrQTnpuWeUzy;
        int length = bArr.length;
        int length2 = bArr3.length;
        if (length < length2 + 28) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        if (!zzhnz.m38338oBRSAaY(bArr3, bArr)) {
            throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
        }
        AlgorithmParameterSpec algorithmParameterSpecM38088ixm = zzhiu.m38088ixm(bArr, length2, 12);
        SecretKey secretKey = this.f43141zyhKqkFVOX;
        Cipher cipherM38089zyhKqkFVOX = zzhiu.m38089zyhKqkFVOX();
        cipherM38089zyhKqkFVOX.init(2, secretKey, algorithmParameterSpecM38088ixm);
        if (bArr2 != null && bArr2.length != 0) {
            cipherM38089zyhKqkFVOX.updateAAD(bArr2);
        }
        return cipherM38089zyhKqkFVOX.doFinal(bArr, length2 + 12, (length - length2) - 12);
    }
}
