package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhex {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public zzhfg f42153zyhKqkFVOX = null;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public zzibb f42150EcrQTnpuWeUzy = null;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public zzibb f42152ixm = null;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public Integer f42151RSAaYb = null;

    private zzhex() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzhex m37936EcrQTnpuWeUzy(zzibb zzibbVar) {
        this.f42150EcrQTnpuWeUzy = zzibbVar;
        return this;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzhex m37937RSAaYb(Integer num) {
        this.f42151RSAaYb = num;
        return this;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzhex m37938ixm(zzibb zzibbVar) {
        this.f42152ixm = zzibbVar;
        return this;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzhex m37939zyhKqkFVOX(zzhfg zzhfgVar) {
        this.f42153zyhKqkFVOX = zzhfgVar;
        return this;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzhey m37940oBRSAaY() throws GeneralSecurityException {
        zziaz zziazVarM38274EcrQTnpuWeUzy;
        zzhfg zzhfgVar = this.f42153zyhKqkFVOX;
        if (zzhfgVar == null) {
            throw new GeneralSecurityException("Cannot build without parameters");
        }
        zzibb zzibbVar = this.f42150EcrQTnpuWeUzy;
        if (zzibbVar == null || this.f42152ixm == null) {
            throw new GeneralSecurityException("Cannot build without key material");
        }
        if (zzhfgVar.m37956ixm() != zzibbVar.m39188RSAaYb()) {
            throw new GeneralSecurityException("AES key size mismatch");
        }
        if (zzhfgVar.m37955RSAaYb() != this.f42152ixm.m39188RSAaYb()) {
            throw new GeneralSecurityException("HMAC key size mismatch");
        }
        if (this.f42153zyhKqkFVOX.mo37920zyhKqkFVOX() && this.f42151RSAaYb == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (!this.f42153zyhKqkFVOX.mo37920zyhKqkFVOX() && this.f42151RSAaYb != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (this.f42153zyhKqkFVOX.m37959qkFVOXoBRSAaY() == zzhff.f42180RSAaYb) {
            zziazVarM38274EcrQTnpuWeUzy = zzhms.f42592zyhKqkFVOX;
        } else if (this.f42153zyhKqkFVOX.m37959qkFVOXoBRSAaY() == zzhff.f42181ixm) {
            zziazVarM38274EcrQTnpuWeUzy = zzhms.m38275zyhKqkFVOX(this.f42151RSAaYb.intValue());
        } else {
            if (this.f42153zyhKqkFVOX.m37959qkFVOXoBRSAaY() != zzhff.f42179EcrQTnpuWeUzy) {
                throw new IllegalStateException("Unknown AesCtrHmacAeadParameters.Variant: ".concat(String.valueOf(this.f42153zyhKqkFVOX.m37959qkFVOXoBRSAaY())));
            }
            zziazVarM38274EcrQTnpuWeUzy = zzhms.m38274EcrQTnpuWeUzy(this.f42151RSAaYb.intValue());
        }
        return new zzhey(this.f42153zyhKqkFVOX, this.f42150EcrQTnpuWeUzy, this.f42152ixm, zziazVarM38274EcrQTnpuWeUzy, this.f42151RSAaYb, null);
    }

    public /* synthetic */ zzhex(byte[] bArr) {
    }
}
