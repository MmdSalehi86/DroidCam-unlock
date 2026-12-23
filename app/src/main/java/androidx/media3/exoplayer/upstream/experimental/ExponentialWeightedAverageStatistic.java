package androidx.media3.exoplayer.upstream.experimental;

/* JADX INFO: loaded from: classes.dex */
public class ExponentialWeightedAverageStatistic implements BandwidthStatistic {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public long f11241EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final double f11242zyhKqkFVOX;

    public ExponentialWeightedAverageStatistic() {
        this(0.9999d);
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.BandwidthStatistic
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public long mo11622EcrQTnpuWeUzy() {
        return this.f11241EcrQTnpuWeUzy;
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.BandwidthStatistic
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo11623zyhKqkFVOX(long j, long j2) {
        long j3 = (8000000 * j) / j2;
        if (this.f11241EcrQTnpuWeUzy == Long.MIN_VALUE) {
            this.f11241EcrQTnpuWeUzy = j3;
        } else {
            double dPow = Math.pow(this.f11242zyhKqkFVOX, Math.sqrt(j));
            this.f11241EcrQTnpuWeUzy = (long) ((this.f11241EcrQTnpuWeUzy * dPow) + ((1.0d - dPow) * j3));
        }
    }

    public ExponentialWeightedAverageStatistic(double d) {
        this.f11242zyhKqkFVOX = d;
        this.f11241EcrQTnpuWeUzy = Long.MIN_VALUE;
    }
}
