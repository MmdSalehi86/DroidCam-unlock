package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzgqu extends zzgrv {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String f41632EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int f41633ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f41634zyhKqkFVOX;

    public /* synthetic */ zzgqu(int i, String str, int i2, byte[] bArr) {
        this.f41634zyhKqkFVOX = i;
        this.f41632EcrQTnpuWeUzy = str;
        this.f41633ixm = i2;
    }

    public final boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzgrv) {
            zzgrv zzgrvVar = (zzgrv) obj;
            if (this.f41634zyhKqkFVOX == zzgrvVar.mo37299zyhKqkFVOX() && ((str = this.f41632EcrQTnpuWeUzy) != null ? str.equals(zzgrvVar.mo37297EcrQTnpuWeUzy()) : zzgrvVar.mo37297EcrQTnpuWeUzy() == null) && this.f41633ixm == zzgrvVar.mo37298ixm()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f41632EcrQTnpuWeUzy;
        return (((str == null ? 0 : str.hashCode()) ^ ((this.f41634zyhKqkFVOX ^ 1000003) * 1000003)) * 1000003) ^ this.f41633ixm;
    }

    public final String toString() {
        int i = this.f41634zyhKqkFVOX;
        int length = String.valueOf(i).length();
        String str = this.f41632EcrQTnpuWeUzy;
        int length2 = String.valueOf(str).length();
        int i2 = this.f41633ixm;
        StringBuilder sb = new StringBuilder(length + 46 + length2 + 9 + String.valueOf(i2).length() + 1);
        sb.append("OverlayDisplayState{statusCode=");
        sb.append(i);
        sb.append(", sessionToken=");
        sb.append(str);
        sb.append(", uiMode=");
        sb.append(i2);
        sb.append("}");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzgrv
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final String mo37297EcrQTnpuWeUzy() {
        return this.f41632EcrQTnpuWeUzy;
    }

    @Override // com.google.android.gms.internal.ads.zzgrv
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int mo37298ixm() {
        return this.f41633ixm;
    }

    @Override // com.google.android.gms.internal.ads.zzgrv
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int mo37299zyhKqkFVOX() {
        return this.f41634zyhKqkFVOX;
    }
}
