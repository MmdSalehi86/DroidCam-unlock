package com.google.android.gms.internal.ads;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.spec.ECPoint;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhuv {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public zzhuy f42814zyhKqkFVOX = null;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public zziba f42813EcrQTnpuWeUzy = null;

    private zzhuv() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzhuv m38945EcrQTnpuWeUzy(zziba zzibaVar) {
        this.f42813EcrQTnpuWeUzy = zzibaVar;
        return this;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzhuw m38946ixm() throws GeneralSecurityException {
        zzhuy zzhuyVar = this.f42814zyhKqkFVOX;
        if (zzhuyVar == null) {
            throw new GeneralSecurityException("Cannot build without a ecdsa public key");
        }
        zziba zzibaVar = this.f42813EcrQTnpuWeUzy;
        if (zzibaVar == null) {
            throw new GeneralSecurityException("Cannot build without a private value");
        }
        BigInteger bigIntegerM39185EcrQTnpuWeUzy = zzibaVar.m39185EcrQTnpuWeUzy(zzhdo.m37865zyhKqkFVOX());
        ECPoint eCPointM38960oBRSAaY = zzhuyVar.m38960oBRSAaY();
        zzhuq zzhuqVarM38941RSAaYb = zzhuyVar.m38959jtfZsNJMlC().m38941RSAaYb();
        BigInteger order = zzhuqVarM38941RSAaYb.m38939zyhKqkFVOX().getOrder();
        if (bigIntegerM39185EcrQTnpuWeUzy.signum() <= 0 || bigIntegerM39185EcrQTnpuWeUzy.compareTo(order) >= 0) {
            throw new GeneralSecurityException("Invalid private value");
        }
        if (zzhlg.m38194RSAaYb(bigIntegerM39185EcrQTnpuWeUzy, zzhuqVarM38941RSAaYb.m38939zyhKqkFVOX()).equals(eCPointM38960oBRSAaY)) {
            return new zzhuw(this.f42814zyhKqkFVOX, this.f42813EcrQTnpuWeUzy, null);
        }
        throw new GeneralSecurityException("Invalid private value");
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzhuv m38947zyhKqkFVOX(zzhuy zzhuyVar) {
        this.f42814zyhKqkFVOX = zzhuyVar;
        return this;
    }

    public /* synthetic */ zzhuv(byte[] bArr) {
    }
}
