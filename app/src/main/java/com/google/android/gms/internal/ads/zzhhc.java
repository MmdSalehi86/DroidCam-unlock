package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhhc extends zzhet {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zziaz f42316EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Integer f42317ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final zzhhg f42318zyhKqkFVOX;

    public zzhhc(zzhhg zzhhgVar, zziaz zziazVar, Integer num) {
        this.f42318zyhKqkFVOX = zzhhgVar;
        this.f42316EcrQTnpuWeUzy = zziazVar;
        this.f42317ixm = num;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static zzhhc m38036RSAaYb(zzhhg zzhhgVar, Integer num) throws GeneralSecurityException {
        zziaz zziazVarM38274EcrQTnpuWeUzy;
        if (zzhhgVar.m38045ixm() == zzhhf.f42331ixm) {
            if (num != null) {
                throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
            }
            zziazVarM38274EcrQTnpuWeUzy = zzhms.f42592zyhKqkFVOX;
        } else {
            if (zzhhgVar.m38045ixm() != zzhhf.f42330EcrQTnpuWeUzy) {
                throw new GeneralSecurityException("Unknown Variant: ".concat(String.valueOf(zzhhgVar.m38045ixm())));
            }
            if (num == null) {
                throw new GeneralSecurityException("For given Variant TINK the value of idRequirement must be non-null");
            }
            zziazVarM38274EcrQTnpuWeUzy = zzhms.m38274EcrQTnpuWeUzy(num.intValue());
        }
        return new zzhhc(zzhhgVar, zziazVarM38274EcrQTnpuWeUzy, num);
    }

    @Override // com.google.android.gms.internal.ads.zzhdq
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final Integer mo37868EcrQTnpuWeUzy() {
        return this.f42317ixm;
    }

    @Override // com.google.android.gms.internal.ads.zzhet
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final zziaz mo37930ixm() {
        return this.f42316EcrQTnpuWeUzy;
    }

    @Override // com.google.android.gms.internal.ads.zzhet, com.google.android.gms.internal.ads.zzhdq
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final /* synthetic */ zzheh mo37869zyhKqkFVOX() {
        return this.f42318zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final zzhhg m38037oBRSAaY() {
        return this.f42318zyhKqkFVOX;
    }
}
