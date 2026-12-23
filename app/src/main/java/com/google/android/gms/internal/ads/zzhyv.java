package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.security.interfaces.RSAPrivateCrtKey;
import java.security.spec.RSAPrivateCrtKeySpec;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhyv implements zzhej {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final byte[] f43118zyhKqkFVOX = new byte[0];

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final byte[] f43117EcrQTnpuWeUzy = {0};

    public zzhyv(RSAPrivateCrtKey rSAPrivateCrtKey, zzhww zzhwwVar, zzhww zzhwwVar2, int i, byte[] bArr, byte[] bArr2, Provider provider) throws GeneralSecurityException {
        if (!zzhkr.m38156zyhKqkFVOX(2)) {
            throw new GeneralSecurityException("Cannot use RSA PSS in FIPS-mode, as BoringCrypto module is not available.");
        }
        zziax.m39176ixm(rSAPrivateCrtKey.getModulus().bitLength());
        zziax.m39175RSAaYb(rSAPrivateCrtKey.getPublicExponent());
        zzhyw.m39115ixm(zzhwwVar);
        zzhyw.m39114RSAaYb(zzhwwVar, zzhwwVar2, i);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static zzhej m39112EcrQTnpuWeUzy(zzhxa zzhxaVar) throws NoSuchAlgorithmException, NoSuchProviderException {
        Provider providerM39113EcrQTnpuWeUzy = zzhyw.m39113EcrQTnpuWeUzy();
        if (providerM39113EcrQTnpuWeUzy == null) {
            throw new NoSuchProviderException("RSA SSA PSS using Conscrypt is not supported.");
        }
        KeyFactory keyFactory = KeyFactory.getInstance("RSA", providerM39113EcrQTnpuWeUzy);
        zzhwy zzhwyVarM39045oBRSAaY = zzhxaVar.m39045oBRSAaY();
        return new zzhyv((RSAPrivateCrtKey) keyFactory.generatePrivate(new RSAPrivateCrtKeySpec(zzhxaVar.m39043jtfZsNJMlC().m39052oBRSAaY(), zzhwyVarM39045oBRSAaY.m39025RSAaYb(), zzhxaVar.m39040lCixm().m39185EcrQTnpuWeUzy(zzhdo.m37865zyhKqkFVOX()), zzhxaVar.m39044qkFVOXoBRSAaY().m39185EcrQTnpuWeUzy(zzhdo.m37865zyhKqkFVOX()), zzhxaVar.m39041puWeUzyhK().m39185EcrQTnpuWeUzy(zzhdo.m37865zyhKqkFVOX()), zzhxaVar.m39039fZsNJMl().m39185EcrQTnpuWeUzy(zzhdo.m37865zyhKqkFVOX()), zzhxaVar.m39042YbLdHgwGPDjtfZsN().m39185EcrQTnpuWeUzy(zzhdo.m37865zyhKqkFVOX()), zzhxaVar.m39038DjtfZs().m39185EcrQTnpuWeUzy(zzhdo.m37865zyhKqkFVOX()))), zzhwyVarM39045oBRSAaY.m39028jtfZsNJMlC(), zzhwyVarM39045oBRSAaY.m39029qkFVOXoBRSAaY(), zzhwyVarM39045oBRSAaY.m39027puWeUzyhK(), zzhxaVar.m39043jtfZsNJMlC().mo38958ixm().m39183ixm(), zzhwyVarM39045oBRSAaY.m39030oBRSAaY().equals(zzhwx.f42975RSAaYb) ? f43117EcrQTnpuWeUzy : f43118zyhKqkFVOX, providerM39113EcrQTnpuWeUzy);
    }

    @Override // com.google.android.gms.internal.ads.zzhej
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final byte[] mo37921zyhKqkFVOX(byte[] bArr) {
        throw null;
    }
}
