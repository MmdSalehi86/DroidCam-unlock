package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes2.dex */
final class zzean extends zzear {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f36873EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final long f36874zyhKqkFVOX;

    public /* synthetic */ zzean(long j, int i, byte[] bArr) {
        this.f36874zyhKqkFVOX = j;
        this.f36873EcrQTnpuWeUzy = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzear) {
            zzear zzearVar = (zzear) obj;
            if (this.f36874zyhKqkFVOX == zzearVar.mo34493zyhKqkFVOX() && this.f36873EcrQTnpuWeUzy == zzearVar.mo34492EcrQTnpuWeUzy()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.f36874zyhKqkFVOX;
        return ((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.f36873EcrQTnpuWeUzy;
    }

    public final String toString() {
        long j = this.f36874zyhKqkFVOX;
        int length = String.valueOf(j).length();
        int i = this.f36873EcrQTnpuWeUzy;
        StringBuilder sb = new StringBuilder(length + 34 + String.valueOf(i).length() + 1);
        sb.append("OnDeviceStorageKey{id=");
        sb.append(j);
        sb.append(", eventType=");
        sb.append(i);
        sb.append("}");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzear
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int mo34492EcrQTnpuWeUzy() {
        return this.f36873EcrQTnpuWeUzy;
    }

    @Override // com.google.android.gms.internal.ads.zzear
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final long mo34493zyhKqkFVOX() {
        return this.f36874zyhKqkFVOX;
    }
}
