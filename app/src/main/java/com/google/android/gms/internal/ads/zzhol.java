package com.google.android.gms.internal.ads;

import com.applovin.mediation.ZD.FVRkcAUBdBL;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhol {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public zzhov f42672zyhKqkFVOX = null;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public zzibb f42670EcrQTnpuWeUzy = null;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public Integer f42671ixm = null;

    private zzhol() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzhol m38362EcrQTnpuWeUzy(zzibb zzibbVar) {
        this.f42670EcrQTnpuWeUzy = zzibbVar;
        return this;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzhol m38364ixm(Integer num) {
        this.f42671ixm = num;
        return this;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzhol m38365zyhKqkFVOX(zzhov zzhovVar) {
        this.f42672zyhKqkFVOX = zzhovVar;
        return this;
    }

    public /* synthetic */ zzhol(byte[] bArr) {
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzhom m38363RSAaYb() throws GeneralSecurityException {
        zzibb zzibbVar;
        zziaz zziazVarM38275zyhKqkFVOX;
        zzhov zzhovVar = this.f42672zyhKqkFVOX;
        if (zzhovVar == null || (zzibbVar = this.f42670EcrQTnpuWeUzy) == null) {
            throw new GeneralSecurityException("Cannot build without parameters and/or key material");
        }
        if (zzhovVar.m38377ixm() != zzibbVar.m39188RSAaYb()) {
            throw new GeneralSecurityException("Key size mismatch");
        }
        if (zzhovVar.mo37920zyhKqkFVOX() && this.f42671ixm == null) {
            throw new GeneralSecurityException(FVRkcAUBdBL.SUKRCNbwKsfpFU);
        }
        if (!this.f42672zyhKqkFVOX.mo37920zyhKqkFVOX() && this.f42671ixm != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (this.f42672zyhKqkFVOX.m38378jtfZsNJMlC() == zzhou.f42700oBRSAaY) {
            zziazVarM38275zyhKqkFVOX = zzhms.f42592zyhKqkFVOX;
        } else if (this.f42672zyhKqkFVOX.m38378jtfZsNJMlC() == zzhou.f42698RSAaYb || this.f42672zyhKqkFVOX.m38378jtfZsNJMlC() == zzhou.f42699ixm) {
            zziazVarM38275zyhKqkFVOX = zzhms.m38275zyhKqkFVOX(this.f42671ixm.intValue());
        } else {
            if (this.f42672zyhKqkFVOX.m38378jtfZsNJMlC() != zzhou.f42697EcrQTnpuWeUzy) {
                throw new IllegalStateException("Unknown HmacParameters.Variant: ".concat(String.valueOf(this.f42672zyhKqkFVOX.m38378jtfZsNJMlC())));
            }
            zziazVarM38275zyhKqkFVOX = zzhms.m38274EcrQTnpuWeUzy(this.f42671ixm.intValue());
        }
        return new zzhom(this.f42672zyhKqkFVOX, this.f42670EcrQTnpuWeUzy, zziazVarM38275zyhKqkFVOX, this.f42671ixm, null);
    }
}
