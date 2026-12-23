package com.google.android.gms.internal.ads;

import android.app.Activity;

/* JADX INFO: loaded from: classes2.dex */
final class zzejx extends zzekt {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final com.google.android.gms.ads.internal.overlay.zzm f37472EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final String f37473RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String f37474ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Activity f37475zyhKqkFVOX;

    public /* synthetic */ zzejx(Activity activity, com.google.android.gms.ads.internal.overlay.zzm zzmVar, String str, String str2, byte[] bArr) {
        this.f37475zyhKqkFVOX = activity;
        this.f37472EcrQTnpuWeUzy = zzmVar;
        this.f37474ixm = str;
        this.f37473RSAaYb = str2;
    }

    public final boolean equals(Object obj) {
        com.google.android.gms.ads.internal.overlay.zzm zzmVar;
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzekt) {
            zzekt zzektVar = (zzekt) obj;
            if (this.f37475zyhKqkFVOX.equals(zzektVar.mo34864zyhKqkFVOX()) && ((zzmVar = this.f37472EcrQTnpuWeUzy) != null ? zzmVar.equals(zzektVar.mo34861EcrQTnpuWeUzy()) : zzektVar.mo34861EcrQTnpuWeUzy() == null) && ((str = this.f37474ixm) != null ? str.equals(zzektVar.mo34863ixm()) : zzektVar.mo34863ixm() == null) && ((str2 = this.f37473RSAaYb) != null ? str2.equals(zzektVar.mo34862RSAaYb()) : zzektVar.mo34862RSAaYb() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f37475zyhKqkFVOX.hashCode() ^ 1000003;
        com.google.android.gms.ads.internal.overlay.zzm zzmVar = this.f37472EcrQTnpuWeUzy;
        int iHashCode2 = ((iHashCode * 1000003) ^ (zzmVar == null ? 0 : zzmVar.hashCode())) * 1000003;
        String str = this.f37474ixm;
        int iHashCode3 = (iHashCode2 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f37473RSAaYb;
        return iHashCode3 ^ (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        String string = this.f37475zyhKqkFVOX.toString();
        int length = string.length();
        String strValueOf = String.valueOf(this.f37472EcrQTnpuWeUzy);
        int length2 = strValueOf.length();
        String str = this.f37474ixm;
        int length3 = String.valueOf(str).length();
        String str2 = this.f37473RSAaYb;
        StringBuilder sb = new StringBuilder(length + 40 + length2 + 13 + length3 + 6 + String.valueOf(str2).length() + 1);
        sb.append("OfflineUtilsParams{activity=");
        sb.append(string);
        sb.append(", adOverlay=");
        sb.append(strValueOf);
        sb.append(", gwsQueryId=");
        sb.append(str);
        sb.append(", uri=");
        sb.append(str2);
        sb.append("}");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzekt
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final com.google.android.gms.ads.internal.overlay.zzm mo34861EcrQTnpuWeUzy() {
        return this.f37472EcrQTnpuWeUzy;
    }

    @Override // com.google.android.gms.internal.ads.zzekt
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final String mo34862RSAaYb() {
        return this.f37473RSAaYb;
    }

    @Override // com.google.android.gms.internal.ads.zzekt
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final String mo34863ixm() {
        return this.f37474ixm;
    }

    @Override // com.google.android.gms.internal.ads.zzekt
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final Activity mo34864zyhKqkFVOX() {
        return this.f37475zyhKqkFVOX;
    }
}
