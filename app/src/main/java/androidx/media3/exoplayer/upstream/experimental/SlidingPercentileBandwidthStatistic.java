package androidx.media3.exoplayer.upstream.experimental;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import java.util.ArrayDeque;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes.dex */
public class SlidingPercentileBandwidthStatistic implements BandwidthStatistic {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final double f11254EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final TreeSet f11255RSAaYb;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final ArrayDeque f11256ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f11257zyhKqkFVOX;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public long f11258jtfZsNJMlC;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public double f11259oBRSAaY;

    public static class Sample implements Comparable<Sample> {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final double f11260EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final long f11261hKqkFVOX;

        public Sample(long j, double d) {
            this.f11261hKqkFVOX = j;
            this.f11260EcrQTnpuWeUz = d;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int compareTo(Sample sample) {
            return Util.m8399zyhKq(this.f11261hKqkFVOX, sample.f11261hKqkFVOX);
        }
    }

    public SlidingPercentileBandwidthStatistic() {
        this(10, 0.5d);
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.BandwidthStatistic
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public long mo11622EcrQTnpuWeUzy() {
        return this.f11258jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final long m11626ixm() {
        if (this.f11256ixm.isEmpty()) {
            return Long.MIN_VALUE;
        }
        double d = this.f11259oBRSAaY * this.f11254EcrQTnpuWeUzy;
        double d2 = 0.0d;
        long j = 0;
        double d3 = 0.0d;
        for (Sample sample : this.f11255RSAaYb) {
            double d4 = d2 + (sample.f11260EcrQTnpuWeUz / 2.0d);
            if (d4 >= d) {
                return j == 0 ? sample.f11261hKqkFVOX : j + ((long) (((sample.f11261hKqkFVOX - j) * (d - d3)) / (d4 - d3)));
            }
            j = sample.f11261hKqkFVOX;
            d3 = d4;
            d2 = (sample.f11260EcrQTnpuWeUz / 2.0d) + d4;
        }
        return j;
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.BandwidthStatistic
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo11623zyhKqkFVOX(long j, long j2) {
        while (this.f11256ixm.size() >= this.f11257zyhKqkFVOX) {
            Sample sample = (Sample) this.f11256ixm.remove();
            this.f11255RSAaYb.remove(sample);
            this.f11259oBRSAaY -= sample.f11260EcrQTnpuWeUz;
        }
        double dSqrt = Math.sqrt(j);
        Sample sample2 = new Sample((j * 8000000) / j2, dSqrt);
        this.f11256ixm.add(sample2);
        this.f11255RSAaYb.add(sample2);
        this.f11259oBRSAaY += dSqrt;
        this.f11258jtfZsNJMlC = m11626ixm();
    }

    public SlidingPercentileBandwidthStatistic(int i, double d) {
        Assertions.m8063zyhKqkFVOX(d >= 0.0d && d <= 1.0d);
        this.f11257zyhKqkFVOX = i;
        this.f11254EcrQTnpuWeUzy = d;
        this.f11256ixm = new ArrayDeque();
        this.f11255RSAaYb = new TreeSet();
        this.f11258jtfZsNJMlC = Long.MIN_VALUE;
    }
}
