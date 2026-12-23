package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class zzhgw extends zzheu {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final zzhgv f42301EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f42302zyhKqkFVOX;

    public zzhgw(String str, zzhgv zzhgvVar) {
        this.f42302zyhKqkFVOX = str;
        this.f42301EcrQTnpuWeUzy = zzhgvVar;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static zzhgw m38018EcrQTnpuWeUzy(String str, zzhgv zzhgvVar) {
        return new zzhgw(str, zzhgvVar);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzhgw)) {
            return false;
        }
        zzhgw zzhgwVar = (zzhgw) obj;
        return zzhgwVar.f42302zyhKqkFVOX.equals(this.f42302zyhKqkFVOX) && zzhgwVar.f42301EcrQTnpuWeUzy.equals(this.f42301EcrQTnpuWeUzy);
    }

    public final int hashCode() {
        return Objects.hash(zzhgw.class, this.f42302zyhKqkFVOX, this.f42301EcrQTnpuWeUzy);
    }

    public final String toString() {
        String string = this.f42301EcrQTnpuWeUzy.toString();
        String str = this.f42302zyhKqkFVOX;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 45 + string.length() + 1);
        sb.append("LegacyKmsAead Parameters (keyUri: ");
        sb.append(str);
        sb.append(", variant: ");
        sb.append(string);
        sb.append(")");
        return sb.toString();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final zzhgv m38019RSAaYb() {
        return this.f42301EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String m38020ixm() {
        return this.f42302zyhKqkFVOX;
    }

    @Override // com.google.android.gms.internal.ads.zzheh
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public final boolean mo37920zyhKqkFVOX() {
        return this.f42301EcrQTnpuWeUzy != zzhgv.f42299ixm;
    }
}
