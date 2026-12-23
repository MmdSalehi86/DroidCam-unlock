package com.google.android.gms.internal.ads;

import java.security.KeyFactory;
import java.security.NoSuchProviderException;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.RSAPublicKeySpec;

/* JADX INFO: loaded from: classes2.dex */
public final class zziav implements zzhek {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static final byte[] f43231EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static final byte[] f43232ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static final zzhli f43233zyhKqkFVOX;

    static {
        zzhlh zzhlhVarM38203zyhKqkFVOX = zzhli.m38203zyhKqkFVOX();
        zzhlhVarM38203zyhKqkFVOX.m38202zyhKqkFVOX(zziai.SHA256, zzhww.f42970EcrQTnpuWeUzy);
        zzhlhVarM38203zyhKqkFVOX.m38202zyhKqkFVOX(zziai.SHA384, zzhww.f42972ixm);
        zzhlhVarM38203zyhKqkFVOX.m38202zyhKqkFVOX(zziai.SHA512, zzhww.f42971RSAaYb);
        f43233zyhKqkFVOX = zzhlhVarM38203zyhKqkFVOX.m38201EcrQTnpuWeUzy();
        f43231EcrQTnpuWeUzy = new byte[0];
        f43232ixm = new byte[]{0};
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static zzhek m39171EcrQTnpuWeUzy(zzhxc zzhxcVar) {
        try {
            return zzhyw.m39116oBRSAaY(zzhxcVar);
        } catch (NoSuchProviderException unused) {
            RSAPublicKey rSAPublicKey = (RSAPublicKey) ((KeyFactory) zzhzz.f43174qkFVOXoBRSAaY.m39144EcrQTnpuWeUzy("RSA")).generatePublic(new RSAPublicKeySpec(zzhxcVar.m39052oBRSAaY(), zzhxcVar.m39051jtfZsNJMlC().m39025RSAaYb()));
            zzhwy zzhwyVarM39051jtfZsNJMlC = zzhxcVar.m39051jtfZsNJMlC();
            zzhli zzhliVar = f43233zyhKqkFVOX;
            return new zziau(rSAPublicKey, (zziai) zzhliVar.m38204EcrQTnpuWeUzy(zzhwyVarM39051jtfZsNJMlC.m39028jtfZsNJMlC()), (zziai) zzhliVar.m38204EcrQTnpuWeUzy(zzhwyVarM39051jtfZsNJMlC.m39029qkFVOXoBRSAaY()), zzhwyVarM39051jtfZsNJMlC.m39027puWeUzyhK(), zzhxcVar.mo38958ixm().m39183ixm(), zzhxcVar.m39051jtfZsNJMlC().m39030oBRSAaY().equals(zzhwx.f42975RSAaYb) ? f43232ixm : f43231EcrQTnpuWeUzy, null);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhek
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final void mo37922zyhKqkFVOX(byte[] bArr, byte[] bArr2) {
        throw null;
    }
}
