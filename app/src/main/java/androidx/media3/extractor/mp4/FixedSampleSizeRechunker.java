package androidx.media3.extractor.mp4;

import androidx.media3.common.util.Util;
import com.applovin.shadow.okio.Segment;

/* JADX INFO: loaded from: classes.dex */
final class FixedSampleSizeRechunker {

    public static final class Results {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final int[] f12419EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final long[] f12420RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final int f12421ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final long[] f12422zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final long f12423jtfZsNJMlC;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final int[] f12424oBRSAaY;

        public Results(long[] jArr, int[] iArr, int i, long[] jArr2, int[] iArr2, long j) {
            this.f12422zyhKqkFVOX = jArr;
            this.f12419EcrQTnpuWeUzy = iArr;
            this.f12421ixm = i;
            this.f12420RSAaYb = jArr2;
            this.f12424oBRSAaY = iArr2;
            this.f12423jtfZsNJMlC = j;
        }
    }

    private FixedSampleSizeRechunker() {
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static Results m12594zyhKqkFVOX(int i, long[] jArr, int[] iArr, long j) {
        int i2 = Segment.SIZE / i;
        int iM8393YbLdHgwGPDjtfZsN = 0;
        for (int i3 : iArr) {
            iM8393YbLdHgwGPDjtfZsN += Util.m8393YbLdHgwGPDjtfZsN(i3, i2);
        }
        long[] jArr2 = new long[iM8393YbLdHgwGPDjtfZsN];
        int[] iArr2 = new int[iM8393YbLdHgwGPDjtfZsN];
        long[] jArr3 = new long[iM8393YbLdHgwGPDjtfZsN];
        int[] iArr3 = new int[iM8393YbLdHgwGPDjtfZsN];
        int i4 = 0;
        int i5 = 0;
        int iMax = 0;
        for (int i6 = 0; i6 < iArr.length; i6++) {
            int i7 = iArr[i6];
            long j2 = jArr[i6];
            while (i7 > 0) {
                int iMin = Math.min(i2, i7);
                jArr2[i5] = j2;
                int i8 = i * iMin;
                iArr2[i5] = i8;
                iMax = Math.max(iMax, i8);
                jArr3[i5] = ((long) i4) * j;
                iArr3[i5] = 1;
                j2 += (long) iArr2[i5];
                i4 += iMin;
                i7 -= iMin;
                i5++;
            }
        }
        return new Results(jArr2, iArr2, iMax, jArr3, iArr3, j * ((long) i4));
    }
}
