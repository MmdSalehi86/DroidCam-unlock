package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhfp {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public zzhfx f42215zyhKqkFVOX = null;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public zzibb f42213EcrQTnpuWeUzy = null;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public Integer f42214ixm = null;

    private zzhfp() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzhfp m37978EcrQTnpuWeUzy(zzibb zzibbVar) {
        this.f42213EcrQTnpuWeUzy = zzibbVar;
        return this;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzhfq m37979RSAaYb() throws GeneralSecurityException {
        zzibb zzibbVar;
        zziaz zziazVarM38274EcrQTnpuWeUzy;
        zzhfx zzhfxVar = this.f42215zyhKqkFVOX;
        if (zzhfxVar == null || (zzibbVar = this.f42213EcrQTnpuWeUzy) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
        if (zzhfxVar.m37993ixm() != zzibbVar.m39188RSAaYb()) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        if (zzhfxVar.mo37920zyhKqkFVOX() && this.f42214ixm == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (!this.f42215zyhKqkFVOX.mo37920zyhKqkFVOX() && this.f42214ixm != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (this.f42215zyhKqkFVOX.m37992RSAaYb() == zzhfw.f42233RSAaYb) {
            zziazVarM38274EcrQTnpuWeUzy = zzhms.f42592zyhKqkFVOX;
        } else if (this.f42215zyhKqkFVOX.m37992RSAaYb() == zzhfw.f42234ixm) {
            zziazVarM38274EcrQTnpuWeUzy = zzhms.m38275zyhKqkFVOX(this.f42214ixm.intValue());
        } else {
            if (this.f42215zyhKqkFVOX.m37992RSAaYb() != zzhfw.f42232EcrQTnpuWeUzy) {
                throw new IllegalStateException("Unknown AesGcmParameters.Variant: ".concat(String.valueOf(this.f42215zyhKqkFVOX.m37992RSAaYb())));
            }
            zziazVarM38274EcrQTnpuWeUzy = zzhms.m38274EcrQTnpuWeUzy(this.f42214ixm.intValue());
        }
        return new zzhfq(this.f42215zyhKqkFVOX, this.f42213EcrQTnpuWeUzy, zziazVarM38274EcrQTnpuWeUzy, this.f42214ixm, null);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzhfp m37980ixm(Integer num) {
        this.f42214ixm = num;
        return this;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzhfp m37981zyhKqkFVOX(zzhfx zzhfxVar) {
        this.f42215zyhKqkFVOX = zzhfxVar;
        return this;
    }

    public /* synthetic */ zzhfp(byte[] bArr) {
    }
}
