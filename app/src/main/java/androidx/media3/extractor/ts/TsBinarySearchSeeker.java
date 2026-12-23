package androidx.media3.extractor.ts;

import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.BinarySearchSeeker;
import androidx.media3.extractor.ExtractorInput;

/* JADX INFO: loaded from: classes.dex */
final class TsBinarySearchSeeker extends BinarySearchSeeker {

    public static final class TsPcrSeeker implements BinarySearchSeeker.TimestampSeeker {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final ParsableByteArray f13377EcrQTnpuWeUzy = new ParsableByteArray();

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final int f13378RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final int f13379ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final TimestampAdjuster f13380zyhKqkFVOX;

        public TsPcrSeeker(int i, TimestampAdjuster timestampAdjuster, int i2) {
            this.f13379ixm = i;
            this.f13380zyhKqkFVOX = timestampAdjuster;
            this.f13378RSAaYb = i2;
        }

        @Override // androidx.media3.extractor.BinarySearchSeeker.TimestampSeeker
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo12072EcrQTnpuWeUzy() {
            this.f13377EcrQTnpuWeUzy.m8235zyhKq(Util.f8242jtfZsNJMlC);
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final BinarySearchSeeker.TimestampSearchResult m13296ixm(ParsableByteArray parsableByteArray, long j, long j2) {
            int iM13336zyhKqkFVOX;
            int iM13336zyhKqkFVOX2;
            int iM8266qkFVOXoBRSAaY = parsableByteArray.m8266qkFVOXoBRSAaY();
            long j3 = -1;
            long j4 = -1;
            long j5 = -9223372036854775807L;
            while (parsableByteArray.m8258zyhKqkFVOX() >= 188 && (iM13336zyhKqkFVOX2 = (iM13336zyhKqkFVOX = TsUtil.m13336zyhKqkFVOX(parsableByteArray.m8269oBRSAaY(), parsableByteArray.m8264jtfZsNJMlC(), iM8266qkFVOXoBRSAaY)) + 188) <= iM8266qkFVOXoBRSAaY) {
                long jM13335ixm = TsUtil.m13335ixm(parsableByteArray, iM13336zyhKqkFVOX, this.f13379ixm);
                if (jM13335ixm != -9223372036854775807L) {
                    long jM8302EcrQTnpuWeUzy = this.f13380zyhKqkFVOX.m8302EcrQTnpuWeUzy(jM13335ixm);
                    if (jM8302EcrQTnpuWeUzy > j) {
                        return j5 == -9223372036854775807L ? BinarySearchSeeker.TimestampSearchResult.m12067RSAaYb(jM8302EcrQTnpuWeUzy, j2) : BinarySearchSeeker.TimestampSearchResult.m12071oBRSAaY(j2 + j4);
                    }
                    if (100000 + jM8302EcrQTnpuWeUzy > j) {
                        return BinarySearchSeeker.TimestampSearchResult.m12071oBRSAaY(j2 + ((long) iM13336zyhKqkFVOX));
                    }
                    j4 = iM13336zyhKqkFVOX;
                    j5 = jM8302EcrQTnpuWeUzy;
                }
                parsableByteArray.m8246x6428a58a(iM13336zyhKqkFVOX2);
                j3 = iM13336zyhKqkFVOX2;
            }
            return j5 != -9223372036854775807L ? BinarySearchSeeker.TimestampSearchResult.m12070jtfZsNJMlC(j5, j2 + j3) : BinarySearchSeeker.TimestampSearchResult.f11749RSAaYb;
        }

        @Override // androidx.media3.extractor.BinarySearchSeeker.TimestampSeeker
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public BinarySearchSeeker.TimestampSearchResult mo12073zyhKqkFVOX(ExtractorInput extractorInput, long j) {
            long position = extractorInput.getPosition();
            int iMin = (int) Math.min(this.f13378RSAaYb, extractorInput.getLength() - position);
            this.f13377EcrQTnpuWeUzy.m8251sNJMlCixm(iMin);
            extractorInput.mo12092zyhKq(this.f13377EcrQTnpuWeUzy.m8269oBRSAaY(), 0, iMin);
            return m13296ixm(this.f13377EcrQTnpuWeUzy, j, position);
        }
    }

    public TsBinarySearchSeeker(TimestampAdjuster timestampAdjuster, long j, long j2, int i, int i2) {
        super(new BinarySearchSeeker.DefaultSeekTimestampConverter(), new TsPcrSeeker(i, timestampAdjuster, i2), j, 0L, j + 1, 0L, j2, 188L, 940);
    }
}
