package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzgqq extends zzgqy {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f41613EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f41614zyhKqkFVOX;

    public /* synthetic */ zzgqq(String str, String str2, byte[] bArr) {
        this.f41614zyhKqkFVOX = str;
        this.f41613EcrQTnpuWeUzy = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzgqy) {
            zzgqy zzgqyVar = (zzgqy) obj;
            String str = this.f41614zyhKqkFVOX;
            if (str != null ? str.equals(zzgqyVar.mo37272zyhKqkFVOX()) : zzgqyVar.mo37272zyhKqkFVOX() == null) {
                String str2 = this.f41613EcrQTnpuWeUzy;
                if (str2 != null ? str2.equals(zzgqyVar.mo37271EcrQTnpuWeUzy()) : zzgqyVar.mo37271EcrQTnpuWeUzy() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f41614zyhKqkFVOX;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.f41613EcrQTnpuWeUzy;
        return ((iHashCode ^ 1000003) * 1000003) ^ (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        String str = this.f41614zyhKqkFVOX;
        int length = String.valueOf(str).length();
        String str2 = this.f41613EcrQTnpuWeUzy;
        StringBuilder sb = new StringBuilder(length + 50 + String.valueOf(str2).length() + 1);
        sb.append("OverlayDisplayDismissRequest{sessionToken=");
        sb.append(str);
        sb.append(", appId=");
        sb.append(str2);
        sb.append("}");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzgqy
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String mo37271EcrQTnpuWeUzy() {
        return this.f41613EcrQTnpuWeUzy;
    }

    @Override // com.google.android.gms.internal.ads.zzgqy
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String mo37272zyhKqkFVOX() {
        return this.f41614zyhKqkFVOX;
    }
}
