package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhfy {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public zzhgg f42242zyhKqkFVOX = null;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public zzibb f42240EcrQTnpuWeUzy = null;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public Integer f42241ixm = null;

    private zzhfy() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzhfy m37994EcrQTnpuWeUzy(zzibb zzibbVar) {
        this.f42240EcrQTnpuWeUzy = zzibbVar;
        return this;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzhfz m37995RSAaYb() throws GeneralSecurityException {
        zzibb zzibbVar;
        zziaz zziazVarM38274EcrQTnpuWeUzy;
        zzhgg zzhggVar = this.f42242zyhKqkFVOX;
        if (zzhggVar == null || (zzibbVar = this.f42240EcrQTnpuWeUzy) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
        if (zzhggVar.m38007ixm() != zzibbVar.m39188RSAaYb()) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        if (zzhggVar.mo37920zyhKqkFVOX() && this.f42241ixm == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (!this.f42242zyhKqkFVOX.mo37920zyhKqkFVOX() && this.f42241ixm != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (this.f42242zyhKqkFVOX.m38006RSAaYb() == zzhgf.f42262RSAaYb) {
            zziazVarM38274EcrQTnpuWeUzy = zzhms.f42592zyhKqkFVOX;
        } else if (this.f42242zyhKqkFVOX.m38006RSAaYb() == zzhgf.f42263ixm) {
            zziazVarM38274EcrQTnpuWeUzy = zzhms.m38275zyhKqkFVOX(this.f42241ixm.intValue());
        } else {
            if (this.f42242zyhKqkFVOX.m38006RSAaYb() != zzhgf.f42261EcrQTnpuWeUzy) {
                throw new IllegalStateException("Unknown AesGcmSivParameters.Variant: ".concat(String.valueOf(this.f42242zyhKqkFVOX.m38006RSAaYb())));
            }
            zziazVarM38274EcrQTnpuWeUzy = zzhms.m38274EcrQTnpuWeUzy(this.f42241ixm.intValue());
        }
        return new zzhfz(this.f42242zyhKqkFVOX, this.f42240EcrQTnpuWeUzy, zziazVarM38274EcrQTnpuWeUzy, this.f42241ixm, null);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzhfy m37996ixm(Integer num) {
        this.f42241ixm = num;
        return this;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzhfy m37997zyhKqkFVOX(zzhgg zzhggVar) {
        this.f42242zyhKqkFVOX = zzhggVar;
        return this;
    }

    public /* synthetic */ zzhfy(byte[] bArr) {
    }
}
