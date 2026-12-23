package com.google.android.gms.ads.internal.util.client;

/* JADX INFO: loaded from: classes2.dex */
final class zzm extends zzw {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f24370EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean f24371ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f24372zyhKqkFVOX;

    public zzm(int i, int i2, boolean z) {
        this.f24372zyhKqkFVOX = i;
        this.f24370EcrQTnpuWeUzy = i2;
        this.f24371ixm = z;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzw) {
            zzw zzwVar = (zzw) obj;
            if (this.f24372zyhKqkFVOX == zzwVar.mo27046zyhKqkFVOX() && this.f24370EcrQTnpuWeUzy == zzwVar.mo27044EcrQTnpuWeUzy() && this.f24371ixm == zzwVar.mo27045ixm()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (true != this.f24371ixm ? 1237 : 1231) ^ ((((this.f24372zyhKqkFVOX ^ 1000003) * 1000003) ^ this.f24370EcrQTnpuWeUzy) * 1000003);
    }

    public final String toString() {
        int i = this.f24372zyhKqkFVOX;
        int length = String.valueOf(i).length();
        int i2 = this.f24370EcrQTnpuWeUzy;
        int length2 = String.valueOf(i2).length();
        boolean z = this.f24371ixm;
        StringBuilder sb = new StringBuilder(length + 59 + length2 + 26 + String.valueOf(z).length() + 1);
        sb.append("OfflineAdConfig{impressionPrerequisite=");
        sb.append(i);
        sb.append(", clickPrerequisite=");
        sb.append(i2);
        sb.append(", notificationFlowEnabled=");
        sb.append(z);
        sb.append("}");
        return sb.toString();
    }

    @Override // com.google.android.gms.ads.internal.util.client.zzw
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int mo27044EcrQTnpuWeUzy() {
        return this.f24370EcrQTnpuWeUzy;
    }

    @Override // com.google.android.gms.ads.internal.util.client.zzw
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean mo27045ixm() {
        return this.f24371ixm;
    }

    @Override // com.google.android.gms.ads.internal.util.client.zzw
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int mo27046zyhKqkFVOX() {
        return this.f24372zyhKqkFVOX;
    }
}
