package androidx.work;

import android.app.Notification;

/* JADX INFO: loaded from: classes.dex */
public final class ForegroundInfo {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f15634EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Notification f15635ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f15636zyhKqkFVOX;

    public ForegroundInfo(int i, Notification notification, int i2) {
        this.f15636zyhKqkFVOX = i;
        this.f15635ixm = notification;
        this.f15634EcrQTnpuWeUzy = i2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ForegroundInfo.class != obj.getClass()) {
            return false;
        }
        ForegroundInfo foregroundInfo = (ForegroundInfo) obj;
        if (this.f15636zyhKqkFVOX == foregroundInfo.f15636zyhKqkFVOX && this.f15634EcrQTnpuWeUzy == foregroundInfo.f15634EcrQTnpuWeUzy) {
            return this.f15635ixm.equals(foregroundInfo.f15635ixm);
        }
        return false;
    }

    public int hashCode() {
        return (((this.f15636zyhKqkFVOX * 31) + this.f15634EcrQTnpuWeUzy) * 31) + this.f15635ixm.hashCode();
    }

    public String toString() {
        return "ForegroundInfo{mNotificationId=" + this.f15636zyhKqkFVOX + ", mForegroundServiceType=" + this.f15634EcrQTnpuWeUzy + ", mNotification=" + this.f15635ixm + '}';
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public Notification m15661EcrQTnpuWeUzy() {
        return this.f15635ixm;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int m15662ixm() {
        return this.f15636zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public int m15663zyhKqkFVOX() {
        return this.f15634EcrQTnpuWeUzy;
    }
}
