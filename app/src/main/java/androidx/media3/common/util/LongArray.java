package androidx.media3.common.util;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class LongArray {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public long[] f8182EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public int f8183zyhKqkFVOX;

    public LongArray() {
        this(32);
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public long m8175EcrQTnpuWeUzy(int i) {
        if (i >= 0 && i < this.f8183zyhKqkFVOX) {
            return this.f8182EcrQTnpuWeUzy[i];
        }
        throw new IndexOutOfBoundsException("Invalid index " + i + ", size is " + this.f8183zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int m8176ixm() {
        return this.f8183zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m8177zyhKqkFVOX(long j) {
        int i = this.f8183zyhKqkFVOX;
        long[] jArr = this.f8182EcrQTnpuWeUzy;
        if (i == jArr.length) {
            this.f8182EcrQTnpuWeUzy = Arrays.copyOf(jArr, i * 2);
        }
        long[] jArr2 = this.f8182EcrQTnpuWeUzy;
        int i2 = this.f8183zyhKqkFVOX;
        this.f8183zyhKqkFVOX = i2 + 1;
        jArr2[i2] = j;
    }

    public LongArray(int i) {
        this.f8182EcrQTnpuWeUzy = new long[i];
    }
}
