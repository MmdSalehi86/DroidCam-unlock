package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzgqw extends zzgry {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f41637EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f41638zyhKqkFVOX;

    public /* synthetic */ zzgqw(String str, String str2, byte[] bArr) {
        this.f41638zyhKqkFVOX = str;
        this.f41637EcrQTnpuWeUzy = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzgry) {
            zzgry zzgryVar = (zzgry) obj;
            String str = this.f41638zyhKqkFVOX;
            if (str != null ? str.equals(zzgryVar.mo37304zyhKqkFVOX()) : zzgryVar.mo37304zyhKqkFVOX() == null) {
                String str2 = this.f41637EcrQTnpuWeUzy;
                if (str2 != null ? str2.equals(zzgryVar.mo37303EcrQTnpuWeUzy()) : zzgryVar.mo37303EcrQTnpuWeUzy() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f41638zyhKqkFVOX;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.f41637EcrQTnpuWeUzy;
        return ((iHashCode ^ 1000003) * 1000003) ^ (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        String str = this.f41638zyhKqkFVOX;
        int length = String.valueOf(str).length();
        String str2 = this.f41637EcrQTnpuWeUzy;
        StringBuilder sb = new StringBuilder(length + 49 + String.valueOf(str2).length() + 1);
        sb.append("OverlayDisplayUpdateRequest{sessionToken=");
        sb.append(str);
        sb.append(", appId=");
        sb.append(str2);
        sb.append("}");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzgry
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String mo37303EcrQTnpuWeUzy() {
        return this.f41637EcrQTnpuWeUzy;
    }

    @Override // com.google.android.gms.internal.ads.zzgry
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String mo37304zyhKqkFVOX() {
        return this.f41638zyhKqkFVOX;
    }
}
