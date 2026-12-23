package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhfh {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public zzhfo f42191zyhKqkFVOX = null;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public zzibb f42189EcrQTnpuWeUzy = null;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public Integer f42190ixm = null;

    private zzhfh() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzhfh m37961EcrQTnpuWeUzy(zzibb zzibbVar) {
        this.f42189EcrQTnpuWeUzy = zzibbVar;
        return this;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzhfi m37962RSAaYb() throws GeneralSecurityException {
        zzibb zzibbVar;
        zziaz zziazVarM38274EcrQTnpuWeUzy;
        zzhfo zzhfoVar = this.f42191zyhKqkFVOX;
        if (zzhfoVar == null || (zzibbVar = this.f42189EcrQTnpuWeUzy) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
        if (zzhfoVar.m37976ixm() != zzibbVar.m39188RSAaYb()) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        if (zzhfoVar.mo37920zyhKqkFVOX() && this.f42190ixm == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (!this.f42191zyhKqkFVOX.mo37920zyhKqkFVOX() && this.f42190ixm != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (this.f42191zyhKqkFVOX.m37977oBRSAaY() == zzhfn.f42206RSAaYb) {
            zziazVarM38274EcrQTnpuWeUzy = zzhms.f42592zyhKqkFVOX;
        } else if (this.f42191zyhKqkFVOX.m37977oBRSAaY() == zzhfn.f42207ixm) {
            zziazVarM38274EcrQTnpuWeUzy = zzhms.m38275zyhKqkFVOX(this.f42190ixm.intValue());
        } else {
            if (this.f42191zyhKqkFVOX.m37977oBRSAaY() != zzhfn.f42205EcrQTnpuWeUzy) {
                throw new IllegalStateException("Unknown AesEaxParameters.Variant: ".concat(String.valueOf(this.f42191zyhKqkFVOX.m37977oBRSAaY())));
            }
            zziazVarM38274EcrQTnpuWeUzy = zzhms.m38274EcrQTnpuWeUzy(this.f42190ixm.intValue());
        }
        return new zzhfi(this.f42191zyhKqkFVOX, this.f42189EcrQTnpuWeUzy, zziazVarM38274EcrQTnpuWeUzy, this.f42190ixm, null);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzhfh m37963ixm(Integer num) {
        this.f42190ixm = num;
        return this;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzhfh m37964zyhKqkFVOX(zzhfo zzhfoVar) {
        this.f42191zyhKqkFVOX = zzhfoVar;
        return this;
    }

    public /* synthetic */ zzhfh(byte[] bArr) {
    }
}
