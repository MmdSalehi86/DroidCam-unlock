package com.google.android.gms.internal.ads;

import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes2.dex */
final class zzejv extends zzejy {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f37465EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Drawable f37466ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String f37467zyhKqkFVOX;

    public zzejv(String str, String str2, Drawable drawable) {
        this.f37467zyhKqkFVOX = str;
        if (str2 == null) {
            throw new NullPointerException("Null imageUrl");
        }
        this.f37465EcrQTnpuWeUzy = str2;
        this.f37466ixm = drawable;
    }

    public final boolean equals(Object obj) {
        Drawable drawable;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzejy) {
            zzejy zzejyVar = (zzejy) obj;
            String str = this.f37467zyhKqkFVOX;
            if (str != null ? str.equals(zzejyVar.mo34855zyhKqkFVOX()) : zzejyVar.mo34855zyhKqkFVOX() == null) {
                if (this.f37465EcrQTnpuWeUzy.equals(zzejyVar.mo34853EcrQTnpuWeUzy()) && ((drawable = this.f37466ixm) != null ? drawable.equals(zzejyVar.mo34854ixm()) : zzejyVar.mo34854ixm() == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f37467zyhKqkFVOX;
        int iHashCode = (((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003) ^ this.f37465EcrQTnpuWeUzy.hashCode();
        Drawable drawable = this.f37466ixm;
        return (iHashCode * 1000003) ^ (drawable != null ? drawable.hashCode() : 0);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.f37466ixm);
        String str = this.f37467zyhKqkFVOX;
        int length = String.valueOf(str).length();
        int length2 = strValueOf.length();
        String str2 = this.f37465EcrQTnpuWeUzy;
        StringBuilder sb = new StringBuilder(length + 42 + str2.length() + 7 + length2 + 1);
        sb.append("OfflineAdAssets{advertiserName=");
        sb.append(str);
        sb.append(", imageUrl=");
        sb.append(str2);
        sb.append(", icon=");
        sb.append(strValueOf);
        sb.append("}");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzejy
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String mo34853EcrQTnpuWeUzy() {
        return this.f37465EcrQTnpuWeUzy;
    }

    @Override // com.google.android.gms.internal.ads.zzejy
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Drawable mo34854ixm() {
        return this.f37466ixm;
    }

    @Override // com.google.android.gms.internal.ads.zzejy
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final String mo34855zyhKqkFVOX() {
        return this.f37467zyhKqkFVOX;
    }
}
