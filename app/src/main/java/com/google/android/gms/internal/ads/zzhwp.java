package com.google.android.gms.internal.ads;

import java.math.BigInteger;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhwp {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public zzhwm f42948zyhKqkFVOX = null;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public BigInteger f42946EcrQTnpuWeUzy = null;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public Integer f42947ixm = null;

    private zzhwp() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzhwp m39009EcrQTnpuWeUzy(BigInteger bigInteger) {
        this.f42946EcrQTnpuWeUzy = bigInteger;
        return this;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzhwq m39010RSAaYb() throws GeneralSecurityException {
        zziaz zziazVarM38275zyhKqkFVOX;
        if (this.f42948zyhKqkFVOX == null) {
            throw new GeneralSecurityException("Cannot build without parameters");
        }
        BigInteger bigInteger = this.f42946EcrQTnpuWeUzy;
        if (bigInteger == null) {
            throw new GeneralSecurityException("Cannot build without modulus");
        }
        int iBitLength = bigInteger.bitLength();
        int iM38991ixm = this.f42948zyhKqkFVOX.m38991ixm();
        if (iBitLength != iM38991ixm) {
            StringBuilder sb = new StringBuilder(String.valueOf(iBitLength).length() + 56 + String.valueOf(iM38991ixm).length());
            sb.append("Got modulus size ");
            sb.append(iBitLength);
            sb.append(", but parameters requires modulus size ");
            sb.append(iM38991ixm);
            throw new GeneralSecurityException(sb.toString());
        }
        if (this.f42948zyhKqkFVOX.mo37920zyhKqkFVOX() && this.f42947ixm == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (!this.f42948zyhKqkFVOX.mo37920zyhKqkFVOX() && this.f42947ixm != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (this.f42948zyhKqkFVOX.m38993oBRSAaY() == zzhwl.f42925oBRSAaY) {
            zziazVarM38275zyhKqkFVOX = zzhms.f42592zyhKqkFVOX;
        } else if (this.f42948zyhKqkFVOX.m38993oBRSAaY() == zzhwl.f42923RSAaYb || this.f42948zyhKqkFVOX.m38993oBRSAaY() == zzhwl.f42924ixm) {
            zziazVarM38275zyhKqkFVOX = zzhms.m38275zyhKqkFVOX(this.f42947ixm.intValue());
        } else {
            if (this.f42948zyhKqkFVOX.m38993oBRSAaY() != zzhwl.f42922EcrQTnpuWeUzy) {
                throw new IllegalStateException("Unknown RsaSsaPkcs1Parameters.Variant: ".concat(String.valueOf(this.f42948zyhKqkFVOX.m38993oBRSAaY())));
            }
            zziazVarM38275zyhKqkFVOX = zzhms.m38274EcrQTnpuWeUzy(this.f42947ixm.intValue());
        }
        return new zzhwq(this.f42948zyhKqkFVOX, this.f42946EcrQTnpuWeUzy, zziazVarM38275zyhKqkFVOX, this.f42947ixm, null);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzhwp m39011ixm(Integer num) {
        this.f42947ixm = num;
        return this;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzhwp m39012zyhKqkFVOX(zzhwm zzhwmVar) {
        this.f42948zyhKqkFVOX = zzhwmVar;
        return this;
    }

    public /* synthetic */ zzhwp(byte[] bArr) {
    }
}
