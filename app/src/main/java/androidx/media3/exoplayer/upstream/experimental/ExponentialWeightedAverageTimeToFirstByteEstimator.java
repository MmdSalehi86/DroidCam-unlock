package androidx.media3.exoplayer.upstream.experimental;

import androidx.media3.common.util.Clock;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSpec;
import androidx.media3.exoplayer.upstream.TimeToFirstByteEstimator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ExponentialWeightedAverageTimeToFirstByteEstimator implements TimeToFirstByteEstimator {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final double f11243EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public long f11244RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Clock f11245ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final LinkedHashMap f11246zyhKqkFVOX;

    public static class FixedSizeLinkedHashMap<K, V> extends LinkedHashMap<K, V> {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final int f11247hKqkFVOX;

        public FixedSizeLinkedHashMap(int i) {
            this.f11247hKqkFVOX = i;
        }

        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry entry) {
            return size() > this.f11247hKqkFVOX;
        }
    }

    public ExponentialWeightedAverageTimeToFirstByteEstimator() {
        this(0.85d, Clock.f8126zyhKqkFVOX);
    }

    @Override // androidx.media3.exoplayer.upstream.TimeToFirstByteEstimator
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo11614EcrQTnpuWeUzy(DataSpec dataSpec) {
        this.f11246zyhKqkFVOX.remove(dataSpec);
        this.f11246zyhKqkFVOX.put(dataSpec, Long.valueOf(Util.m8364zyhKq(this.f11245ixm.mo8075EcrQTnpuWeUzy())));
    }

    @Override // androidx.media3.exoplayer.upstream.TimeToFirstByteEstimator
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo11615zyhKqkFVOX(DataSpec dataSpec) {
        Long l = (Long) this.f11246zyhKqkFVOX.remove(dataSpec);
        if (l == null) {
            return;
        }
        long jM8364zyhKq = Util.m8364zyhKq(this.f11245ixm.mo8075EcrQTnpuWeUzy()) - l.longValue();
        long j = this.f11244RSAaYb;
        if (j == -9223372036854775807L) {
            this.f11244RSAaYb = jM8364zyhKq;
        } else {
            double d = this.f11243EcrQTnpuWeUzy;
            this.f11244RSAaYb = (long) ((j * d) + ((1.0d - d) * jM8364zyhKq));
        }
    }

    public ExponentialWeightedAverageTimeToFirstByteEstimator(double d, Clock clock) {
        this.f11243EcrQTnpuWeUzy = d;
        this.f11245ixm = clock;
        this.f11246zyhKqkFVOX = new FixedSizeLinkedHashMap(10);
        this.f11244RSAaYb = -9223372036854775807L;
    }
}
