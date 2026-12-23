package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.KeyFactory;
import java.security.Provider;
import java.security.interfaces.ECPrivateKey;
import java.security.spec.ECPrivateKeySpec;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhxs implements zzhej {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final byte[] f43032zyhKqkFVOX = new byte[0];

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final byte[] f43031EcrQTnpuWeUzy = {0};

    public zzhxs(ECPrivateKey eCPrivateKey, zziai zziaiVar, zzhzs zzhzsVar, byte[] bArr, byte[] bArr2, Provider provider) throws GeneralSecurityException {
        if (!zzhkr.m38156zyhKqkFVOX(2)) {
            throw new GeneralSecurityException("Can not use ECDSA in FIPS-mode, as BoringCrypto is not available.");
        }
        zziaw.m39173zyhKqkFVOX(zziaiVar);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static zzhej m39070EcrQTnpuWeUzy(zzhuw zzhuwVar) {
        Provider providerM38162zyhKqkFVOX = zzhkv.m38162zyhKqkFVOX();
        return new zzhxs((ECPrivateKey) (providerM38162zyhKqkFVOX != null ? KeyFactory.getInstance("EC", providerM38162zyhKqkFVOX) : (KeyFactory) zzhzz.f43174qkFVOXoBRSAaY.m39144EcrQTnpuWeUzy("EC")).generatePrivate(new ECPrivateKeySpec(zzhuwVar.m38951qkFVOXoBRSAaY().m39185EcrQTnpuWeUzy(zzhdo.m37865zyhKqkFVOX()), zzhzt.m39138EcrQTnpuWeUzy((zzhzr) zzhxt.f43036YbLdHgwGPDjtfZsN.m38204EcrQTnpuWeUzy(zzhuwVar.m38952oBRSAaY().m38941RSAaYb())))), (zziai) zzhxt.f43034lCixm.m38204EcrQTnpuWeUzy(zzhuwVar.m38952oBRSAaY().m38944oBRSAaY()), (zzhzs) zzhxt.f43033fZsNJMl.m38204EcrQTnpuWeUzy(zzhuwVar.m38952oBRSAaY().m38942ixm()), zzhuwVar.m38950jtfZsNJMlC().mo38958ixm().m39183ixm(), zzhuwVar.m38952oBRSAaY().m38943jtfZsNJMlC().equals(zzhut.f42805RSAaYb) ? f43031EcrQTnpuWeUzy : f43032zyhKqkFVOX, providerM38162zyhKqkFVOX);
    }

    @Override // com.google.android.gms.internal.ads.zzhej
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final byte[] mo37921zyhKqkFVOX(byte[] bArr) {
        throw null;
    }
}
