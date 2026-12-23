package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.spec.ECPoint;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhux {

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public zzhuu f42819zyhKqkFVOX = null;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public ECPoint f42817EcrQTnpuWeUzy = null;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public Integer f42818ixm = null;

    private zzhux() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzhux m38953EcrQTnpuWeUzy(ECPoint eCPoint) {
        this.f42817EcrQTnpuWeUzy = eCPoint;
        return this;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzhuy m38954RSAaYb() throws GeneralSecurityException {
        zziaz zziazVarM38275zyhKqkFVOX;
        zzhuu zzhuuVar = this.f42819zyhKqkFVOX;
        if (zzhuuVar == null) {
            throw new GeneralSecurityException("Cannot build without parameters");
        }
        ECPoint eCPoint = this.f42817EcrQTnpuWeUzy;
        if (eCPoint == null) {
            throw new GeneralSecurityException("Cannot build without public point");
        }
        zzhlg.m38197zyhKqkFVOX(eCPoint, zzhuuVar.m38941RSAaYb().m38939zyhKqkFVOX().getCurve());
        if (this.f42819zyhKqkFVOX.mo37920zyhKqkFVOX() && this.f42818ixm == null) {
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        }
        if (!this.f42819zyhKqkFVOX.mo37920zyhKqkFVOX() && this.f42818ixm != null) {
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        }
        if (this.f42819zyhKqkFVOX.m38943jtfZsNJMlC() == zzhut.f42807oBRSAaY) {
            zziazVarM38275zyhKqkFVOX = zzhms.f42592zyhKqkFVOX;
        } else if (this.f42819zyhKqkFVOX.m38943jtfZsNJMlC() == zzhut.f42805RSAaYb || this.f42819zyhKqkFVOX.m38943jtfZsNJMlC() == zzhut.f42806ixm) {
            zziazVarM38275zyhKqkFVOX = zzhms.m38275zyhKqkFVOX(this.f42818ixm.intValue());
        } else {
            if (this.f42819zyhKqkFVOX.m38943jtfZsNJMlC() != zzhut.f42804EcrQTnpuWeUzy) {
                throw new IllegalStateException("Unknown EcdsaParameters.Variant: ".concat(this.f42819zyhKqkFVOX.m38943jtfZsNJMlC().toString()));
            }
            zziazVarM38275zyhKqkFVOX = zzhms.m38274EcrQTnpuWeUzy(this.f42818ixm.intValue());
        }
        return new zzhuy(this.f42819zyhKqkFVOX, this.f42817EcrQTnpuWeUzy, zziazVarM38275zyhKqkFVOX, this.f42818ixm, null);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final zzhux m38955ixm(Integer num) {
        this.f42818ixm = num;
        return this;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzhux m38956zyhKqkFVOX(zzhuu zzhuuVar) {
        this.f42819zyhKqkFVOX = zzhuuVar;
        return this;
    }

    public /* synthetic */ zzhux(byte[] bArr) {
    }
}
