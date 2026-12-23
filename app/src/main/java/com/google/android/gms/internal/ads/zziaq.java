package com.google.android.gms.internal.ads;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.interfaces.RSAPublicKey;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
final class zziaq implements zzhek {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zziai f43216EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final byte[] f43217RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final byte[] f43218ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final RSAPublicKey f43219zyhKqkFVOX;

    public /* synthetic */ zziaq(RSAPublicKey rSAPublicKey, zziai zziaiVar, byte[] bArr, byte[] bArr2, byte[] bArr3) throws GeneralSecurityException {
        if (zzhks.m38158zyhKqkFVOX()) {
            throw new GeneralSecurityException("Conscrypt is not available, and we cannot use Java Implementation of RSA-PKCS1.5 in FIPS-mode.");
        }
        zziax.m39174EcrQTnpuWeUzy(zziaiVar);
        zziax.m39176ixm(rSAPublicKey.getModulus().bitLength());
        zziax.m39175RSAaYb(rSAPublicKey.getPublicExponent());
        this.f43219zyhKqkFVOX = rSAPublicKey;
        this.f43216EcrQTnpuWeUzy = zziaiVar;
        this.f43218ixm = bArr;
        this.f43217RSAaYb = bArr2;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    private final void m39167EcrQTnpuWeUzy(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArrM39159zyhKqkFVOX;
        int i;
        RSAPublicKey rSAPublicKey = this.f43219zyhKqkFVOX;
        BigInteger publicExponent = rSAPublicKey.getPublicExponent();
        BigInteger modulus = rSAPublicKey.getModulus();
        int iBitLength = (modulus.bitLength() + 7) / 8;
        if (iBitLength != bArr.length) {
            throw new GeneralSecurityException("invalid signature's length");
        }
        BigInteger bigInteger = new BigInteger(1, bArr);
        if (bigInteger.compareTo(modulus) >= 0) {
            throw new GeneralSecurityException("signature out of range");
        }
        byte[] bArrM38160EcrQTnpuWeUzy = zzhku.m38160EcrQTnpuWeUzy(bigInteger.modPow(publicExponent, modulus), iBitLength);
        zziai zziaiVar = this.f43216EcrQTnpuWeUzy;
        zziax.m39174EcrQTnpuWeUzy(zziaiVar);
        MessageDigest messageDigest = (MessageDigest) zzhzz.f43175oBRSAaY.m39144EcrQTnpuWeUzy(zziaw.m39172EcrQTnpuWeUzy(zziaiVar));
        messageDigest.update(bArr2);
        byte[] bArr3 = this.f43217RSAaYb;
        if (bArr3.length != 0) {
            messageDigest.update(bArr3);
        }
        byte[] bArrDigest = messageDigest.digest();
        int iOrdinal = zziaiVar.ordinal();
        int i2 = 2;
        if (iOrdinal == 2) {
            bArrM39159zyhKqkFVOX = zziaj.m39159zyhKqkFVOX("3031300d060960864801650304020105000420");
        } else if (iOrdinal == 3) {
            bArrM39159zyhKqkFVOX = zziaj.m39159zyhKqkFVOX("3041300d060960864801650304020205000430");
        } else {
            if (iOrdinal != 4) {
                throw new GeneralSecurityException("Unsupported hash ".concat(zziaiVar.toString()));
            }
            bArrM39159zyhKqkFVOX = zziaj.m39159zyhKqkFVOX("3051300d060960864801650304020305000440");
        }
        int length = bArrM39159zyhKqkFVOX.length + bArrDigest.length;
        if (iBitLength < length + 11) {
            throw new GeneralSecurityException("intended encoded message length too short");
        }
        byte[] bArr4 = new byte[iBitLength];
        bArr4[0] = 0;
        bArr4[1] = 1;
        int i3 = 0;
        while (true) {
            i = i2 + 1;
            if (i3 >= (iBitLength - length) - 3) {
                break;
            }
            bArr4[i2] = -1;
            i3++;
            i2 = i;
        }
        bArr4[i2] = 0;
        int length2 = bArrM39159zyhKqkFVOX.length;
        System.arraycopy(bArrM39159zyhKqkFVOX, 0, bArr4, i, length2);
        System.arraycopy(bArrDigest, 0, bArr4, i + length2, bArrDigest.length);
        if (!MessageDigest.isEqual(bArrM38160EcrQTnpuWeUzy, bArr4)) {
            throw new GeneralSecurityException("invalid signature");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhek
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo37922zyhKqkFVOX(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.f43218ixm;
        int length = bArr3.length;
        if (length == 0) {
            m39167EcrQTnpuWeUzy(bArr, bArr2);
        } else {
            if (!zzhnz.m38338oBRSAaY(bArr3, bArr)) {
                throw new GeneralSecurityException("Invalid signature (output prefix mismatch)");
            }
            m39167EcrQTnpuWeUzy(Arrays.copyOfRange(bArr, length, bArr.length), bArr2);
        }
    }
}
