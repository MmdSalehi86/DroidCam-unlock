package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.mediation.UN.KLiisXuGtUW;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhup {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public zzhus f42791zyhKqkFVOX = null;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public zzhuq f42788EcrQTnpuWeUzy = null;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public zzhur f42790ixm = null;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public zzhut f42789RSAaYb = zzhut.f42807oBRSAaY;

    private zzhup() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzhup m38934EcrQTnpuWeUzy(zzhuq zzhuqVar) {
        this.f42788EcrQTnpuWeUzy = zzhuqVar;
        return this;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzhup m38935RSAaYb(zzhut zzhutVar) {
        this.f42789RSAaYb = zzhutVar;
        return this;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzhup m38936ixm(zzhur zzhurVar) {
        this.f42790ixm = zzhurVar;
        return this;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzhup m38937zyhKqkFVOX(zzhus zzhusVar) {
        this.f42791zyhKqkFVOX = zzhusVar;
        return this;
    }

    public /* synthetic */ zzhup(byte[] bArr) {
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzhuu m38938oBRSAaY() throws GeneralSecurityException {
        zzhus zzhusVar = this.f42791zyhKqkFVOX;
        if (zzhusVar == null) {
            throw new GeneralSecurityException("signature encoding is not set");
        }
        zzhuq zzhuqVar = this.f42788EcrQTnpuWeUzy;
        if (zzhuqVar == null) {
            throw new GeneralSecurityException("EC curve type is not set");
        }
        zzhur zzhurVar = this.f42790ixm;
        if (zzhurVar == null) {
            throw new GeneralSecurityException("hash type is not set");
        }
        zzhut zzhutVar = this.f42789RSAaYb;
        if (zzhutVar == null) {
            throw new GeneralSecurityException("variant is not set");
        }
        if (zzhuqVar == zzhuq.f42793ixm && zzhurVar != zzhur.f42797EcrQTnpuWeUzy) {
            throw new GeneralSecurityException("NIST_P256 requires SHA256");
        }
        if (zzhuqVar == zzhuq.f42792RSAaYb && zzhurVar != zzhur.f42799ixm && zzhurVar != zzhur.f42798RSAaYb) {
            throw new GeneralSecurityException("NIST_P384 requires SHA384 or SHA512");
        }
        if (zzhuqVar != zzhuq.f42794oBRSAaY || zzhurVar == zzhur.f42798RSAaYb) {
            return new zzhuu(zzhusVar, zzhuqVar, zzhurVar, zzhutVar, null);
        }
        throw new GeneralSecurityException(KLiisXuGtUW.VRcVxVbv);
    }
}
