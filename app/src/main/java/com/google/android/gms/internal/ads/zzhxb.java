package com.google.android.gms.internal.ads;

import java.math.BigInteger;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhxb {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public zzhwy f43003zyhKqkFVOX = null;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public BigInteger f43001EcrQTnpuWeUzy = null;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public Integer f43002ixm = null;

    private zzhxb() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzhxb m39046EcrQTnpuWeUzy(BigInteger bigInteger) {
        this.f43001EcrQTnpuWeUzy = bigInteger;
        return this;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzhxc m39047RSAaYb() throws GeneralSecurityException {
        zziaz zziazVarM38275zyhKqkFVOX;
        if (this.f43003zyhKqkFVOX == null) {
            throw new GeneralSecurityException("Cannot build without parameters");
        }
        BigInteger bigInteger = this.f43001EcrQTnpuWeUzy;
        if (bigInteger == null) {
            throw new GeneralSecurityException("Cannot build without modulus");
        }
        int iBitLength = bigInteger.bitLength();
        int iM39026ixm = this.f43003zyhKqkFVOX.m39026ixm();
        if (iBitLength != iM39026ixm) {
            StringBuilder sb = new StringBuilder(String.valueOf(iBitLength).length() + 56 + String.valueOf(iM39026ixm).length());
            sb.append("Got modulus size ");
            sb.append(iBitLength);
            sb.append(", but parameters requires modulus size ");
            sb.append(iM39026ixm);
            throw new GeneralSecurityException(sb.toString());
        }
        if (this.f43003zyhKqkFVOX.mo37920zyhKqkFVOX() && this.f43002ixm == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (!this.f43003zyhKqkFVOX.mo37920zyhKqkFVOX() && this.f43002ixm != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (this.f43003zyhKqkFVOX.m39030oBRSAaY() == zzhwx.f42977oBRSAaY) {
            zziazVarM38275zyhKqkFVOX = zzhms.f42592zyhKqkFVOX;
        } else if (this.f43003zyhKqkFVOX.m39030oBRSAaY() == zzhwx.f42975RSAaYb || this.f43003zyhKqkFVOX.m39030oBRSAaY() == zzhwx.f42976ixm) {
            zziazVarM38275zyhKqkFVOX = zzhms.m38275zyhKqkFVOX(this.f43002ixm.intValue());
        } else {
            if (this.f43003zyhKqkFVOX.m39030oBRSAaY() != zzhwx.f42974EcrQTnpuWeUzy) {
                throw new IllegalStateException("Unknown RsaSsaPssParameters.Variant: ".concat(String.valueOf(this.f43003zyhKqkFVOX.m39030oBRSAaY())));
            }
            zziazVarM38275zyhKqkFVOX = zzhms.m38274EcrQTnpuWeUzy(this.f43002ixm.intValue());
        }
        return new zzhxc(this.f43003zyhKqkFVOX, this.f43001EcrQTnpuWeUzy, zziazVarM38275zyhKqkFVOX, this.f43002ixm, null);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzhxb m39048ixm(Integer num) {
        this.f43002ixm = num;
        return this;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzhxb m39049zyhKqkFVOX(zzhwy zzhwyVar) {
        this.f43003zyhKqkFVOX = zzhwyVar;
        return this;
    }

    public /* synthetic */ zzhxb(byte[] bArr) {
    }
}
