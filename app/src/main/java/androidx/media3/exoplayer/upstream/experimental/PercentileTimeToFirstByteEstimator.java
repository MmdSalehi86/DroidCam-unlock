package androidx.media3.exoplayer.upstream.experimental;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.Util;
import androidx.media3.datasource.DataSpec;
import androidx.media3.exoplayer.upstream.SlidingPercentile;
import androidx.media3.exoplayer.upstream.TimeToFirstByteEstimator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class PercentileTimeToFirstByteEstimator implements TimeToFirstByteEstimator {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final SlidingPercentile f11248EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final Clock f11249RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final float f11250ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final LinkedHashMap f11251zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean f11252oBRSAaY;

    public static class FixedSizeLinkedHashMap<K, V> extends LinkedHashMap<K, V> {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final int f11253hKqkFVOX;

        public FixedSizeLinkedHashMap(int i) {
            this.f11253hKqkFVOX = i;
        }

        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry entry) {
            return size() > this.f11253hKqkFVOX;
        }
    }

    public PercentileTimeToFirstByteEstimator() {
        this(10, 0.5f);
    }

    @Override // androidx.media3.exoplayer.upstream.TimeToFirstByteEstimator
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public void mo11614EcrQTnpuWeUzy(DataSpec dataSpec) {
        this.f11251zyhKqkFVOX.remove(dataSpec);
        this.f11251zyhKqkFVOX.put(dataSpec, Long.valueOf(Util.m8364zyhKq(this.f11249RSAaYb.mo8075EcrQTnpuWeUzy())));
    }

    @Override // androidx.media3.exoplayer.upstream.TimeToFirstByteEstimator
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo11615zyhKqkFVOX(DataSpec dataSpec) {
        Long l = (Long) this.f11251zyhKqkFVOX.remove(dataSpec);
        if (l == null) {
            return;
        }
        this.f11248EcrQTnpuWeUzy.m11610ixm(1, Util.m8364zyhKq(this.f11249RSAaYb.mo8075EcrQTnpuWeUzy()) - l.longValue());
        this.f11252oBRSAaY = false;
    }

    public PercentileTimeToFirstByteEstimator(int i, float f) {
        this(i, f, Clock.f8126zyhKqkFVOX);
    }

    public PercentileTimeToFirstByteEstimator(int i, float f, Clock clock) {
        Assertions.m8063zyhKqkFVOX(i > 0 && f > 0.0f && f <= 1.0f);
        this.f11250ixm = f;
        this.f11249RSAaYb = clock;
        this.f11251zyhKqkFVOX = new FixedSizeLinkedHashMap(10);
        this.f11248EcrQTnpuWeUzy = new SlidingPercentile(i);
        this.f11252oBRSAaY = true;
    }
}
