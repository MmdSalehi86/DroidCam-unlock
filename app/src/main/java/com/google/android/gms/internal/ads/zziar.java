package com.google.android.gms.internal.ads;

import java.security.KeyFactory;
import java.security.NoSuchProviderException;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAPublicKeySpec;

/* JADX INFO: loaded from: classes2.dex */
public final class zziar implements zzhek {

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final zzhli f43221ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final byte[] f43222zyhKqkFVOX = new byte[0];

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final byte[] f43220EcrQTnpuWeUzy = {0};

    static {
        zzhlh zzhlhVarM38203zyhKqkFVOX = zzhli.m38203zyhKqkFVOX();
        zzhlhVarM38203zyhKqkFVOX.m38202zyhKqkFVOX(zziai.SHA256, zzhwk.f42918EcrQTnpuWeUzy);
        zzhlhVarM38203zyhKqkFVOX.m38202zyhKqkFVOX(zziai.SHA384, zzhwk.f42920ixm);
        zzhlhVarM38203zyhKqkFVOX.m38202zyhKqkFVOX(zziai.SHA512, zzhwk.f42919RSAaYb);
        f43221ixm = zzhlhVarM38203zyhKqkFVOX.m38201EcrQTnpuWeUzy();
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static zzhek m39168EcrQTnpuWeUzy(zzhwq zzhwqVar) {
        try {
            return zzhyn.m39099RSAaYb(zzhwqVar);
        } catch (NoSuchProviderException unused) {
            return new zziaq((RSAPublicKey) ((KeyFactory) zzhzz.f43174qkFVOXoBRSAaY.m39144EcrQTnpuWeUzy("RSA")).generatePublic(new RSAPublicKeySpec(zzhwqVar.m39015oBRSAaY(), zzhwqVar.m39014jtfZsNJMlC().m38990RSAaYb())), (zziai) f43221ixm.m38204EcrQTnpuWeUzy(zzhwqVar.m39014jtfZsNJMlC().m38992jtfZsNJMlC()), zzhwqVar.mo38958ixm().m39183ixm(), zzhwqVar.m39014jtfZsNJMlC().m38993oBRSAaY().equals(zzhwl.f42923RSAaYb) ? f43220EcrQTnpuWeUzy : f43222zyhKqkFVOX, null);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhek
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo37922zyhKqkFVOX(byte[] bArr, byte[] bArr2) {
        throw null;
    }
}
