package androidx.media3.extractor.mkv;

import androidx.media3.extractor.ExtractorInput;
import com.inmobi.media.core.config.models.AdConfig;

/* JADX INFO: loaded from: classes.dex */
final class VarintReader {

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static final long[] f12324RSAaYb = {128, 64, 32, 16, 8, 4, 2, 1};

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int f12325EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public int f12326ixm;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final byte[] f12327zyhKqkFVOX = new byte[8];

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static int m12509ixm(int i) {
        int i2 = 0;
        while (true) {
            long[] jArr = f12324RSAaYb;
            if (i2 >= jArr.length) {
                return -1;
            }
            if ((jArr[i2] & ((long) i)) != 0) {
                return i2 + 1;
            }
            i2++;
        }
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static long m12510zyhKqkFVOX(byte[] bArr, int i, boolean z) {
        long j = ((long) bArr[0]) & 255;
        if (z) {
            j &= ~f12324RSAaYb[i - 1];
        }
        for (int i2 = 1; i2 < i; i2++) {
            j = (j << 8) | (((long) bArr[i2]) & 255);
        }
        return j;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public int m12511EcrQTnpuWeUzy() {
        return this.f12326ixm;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public long m12512RSAaYb(ExtractorInput extractorInput, boolean z, boolean z2, int i) {
        if (this.f12325EcrQTnpuWeUzy == 0) {
            if (!extractorInput.mo12088ixm(this.f12327zyhKqkFVOX, 0, 1, z)) {
                return -1L;
            }
            int iM12509ixm = m12509ixm(this.f12327zyhKqkFVOX[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
            this.f12326ixm = iM12509ixm;
            if (iM12509ixm == -1) {
                throw new IllegalStateException("No valid varint length mask found");
            }
            this.f12325EcrQTnpuWeUzy = 1;
        }
        int i2 = this.f12326ixm;
        if (i2 > i) {
            this.f12325EcrQTnpuWeUzy = 0;
            return -2L;
        }
        if (i2 != 1) {
            extractorInput.readFully(this.f12327zyhKqkFVOX, 1, i2 - 1);
        }
        this.f12325EcrQTnpuWeUzy = 0;
        return m12510zyhKqkFVOX(this.f12327zyhKqkFVOX, this.f12326ixm, z2);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void m12513oBRSAaY() {
        this.f12325EcrQTnpuWeUzy = 0;
        this.f12326ixm = 0;
    }
}
