package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhoa {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public zzhoi f42646zyhKqkFVOX = null;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public zzibb f42644EcrQTnpuWeUzy = null;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public Integer f42645ixm = null;

    private zzhoa() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzhoa m38339EcrQTnpuWeUzy(zzibb zzibbVar) {
        this.f42644EcrQTnpuWeUzy = zzibbVar;
        return this;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzhob m38340RSAaYb() throws GeneralSecurityException {
        zzibb zzibbVar;
        zziaz zziazVarM38275zyhKqkFVOX;
        zzhoi zzhoiVar = this.f42646zyhKqkFVOX;
        if (zzhoiVar == null || (zzibbVar = this.f42644EcrQTnpuWeUzy) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
        if (zzhoiVar.m38358ixm() != zzibbVar.m39188RSAaYb()) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        if (zzhoiVar.mo37920zyhKqkFVOX() && this.f42645ixm == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (!this.f42646zyhKqkFVOX.mo37920zyhKqkFVOX() && this.f42645ixm != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (this.f42646zyhKqkFVOX.m38359jtfZsNJMlC() == zzhoh.f42664oBRSAaY) {
            zziazVarM38275zyhKqkFVOX = zzhms.f42592zyhKqkFVOX;
        } else if (this.f42646zyhKqkFVOX.m38359jtfZsNJMlC() == zzhoh.f42662RSAaYb || this.f42646zyhKqkFVOX.m38359jtfZsNJMlC() == zzhoh.f42663ixm) {
            zziazVarM38275zyhKqkFVOX = zzhms.m38275zyhKqkFVOX(this.f42645ixm.intValue());
        } else {
            if (this.f42646zyhKqkFVOX.m38359jtfZsNJMlC() != zzhoh.f42661EcrQTnpuWeUzy) {
                throw new IllegalStateException("Unknown AesCmacParametersParameters.Variant: ".concat(String.valueOf(this.f42646zyhKqkFVOX.m38359jtfZsNJMlC())));
            }
            zziazVarM38275zyhKqkFVOX = zzhms.m38274EcrQTnpuWeUzy(this.f42645ixm.intValue());
        }
        return new zzhob(this.f42646zyhKqkFVOX, this.f42644EcrQTnpuWeUzy, zziazVarM38275zyhKqkFVOX, this.f42645ixm, null);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzhoa m38341ixm(Integer num) {
        this.f42645ixm = num;
        return this;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzhoa m38342zyhKqkFVOX(zzhoi zzhoiVar) {
        this.f42646zyhKqkFVOX = zzhoiVar;
        return this;
    }

    public /* synthetic */ zzhoa(byte[] bArr) {
    }
}
