package androidx.media3.extractor.ts;

import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.BinarySearchSeeker;
import androidx.media3.extractor.ExtractorInput;
import com.inmobi.media.core.config.models.AdConfig;

/* JADX INFO: loaded from: classes.dex */
final class PsBinarySearchSeeker extends BinarySearchSeeker {

    public static final class PsScrSeeker implements BinarySearchSeeker.TimestampSeeker {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final ParsableByteArray f13339EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final TimestampAdjuster f13340zyhKqkFVOX;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static void m13273RSAaYb(ParsableByteArray parsableByteArray) {
            int iM13272YbLdHgwGPDjtfZsN;
            int iM8266qkFVOXoBRSAaY = parsableByteArray.m8266qkFVOXoBRSAaY();
            if (parsableByteArray.m8258zyhKqkFVOX() < 10) {
                parsableByteArray.m8246x6428a58a(iM8266qkFVOXoBRSAaY);
                return;
            }
            parsableByteArray.m8261ixm(9);
            int iM8236EcrQTnpuWeU = parsableByteArray.m8236EcrQTnpuWeU() & 7;
            if (parsableByteArray.m8258zyhKqkFVOX() < iM8236EcrQTnpuWeU) {
                parsableByteArray.m8246x6428a58a(iM8266qkFVOXoBRSAaY);
                return;
            }
            parsableByteArray.m8261ixm(iM8236EcrQTnpuWeU);
            if (parsableByteArray.m8258zyhKqkFVOX() < 4) {
                parsableByteArray.m8246x6428a58a(iM8266qkFVOXoBRSAaY);
                return;
            }
            if (PsBinarySearchSeeker.m13272YbLdHgwGPDjtfZsN(parsableByteArray.m8269oBRSAaY(), parsableByteArray.m8264jtfZsNJMlC()) == 443) {
                parsableByteArray.m8261ixm(4);
                int iM8233OXoBRS = parsableByteArray.m8233OXoBRS();
                if (parsableByteArray.m8258zyhKqkFVOX() < iM8233OXoBRS) {
                    parsableByteArray.m8246x6428a58a(iM8266qkFVOXoBRSAaY);
                    return;
                }
                parsableByteArray.m8261ixm(iM8233OXoBRS);
            }
            while (parsableByteArray.m8258zyhKqkFVOX() >= 4 && (iM13272YbLdHgwGPDjtfZsN = PsBinarySearchSeeker.m13272YbLdHgwGPDjtfZsN(parsableByteArray.m8269oBRSAaY(), parsableByteArray.m8264jtfZsNJMlC())) != 442 && iM13272YbLdHgwGPDjtfZsN != 441 && (iM13272YbLdHgwGPDjtfZsN >>> 8) == 1) {
                parsableByteArray.m8261ixm(4);
                if (parsableByteArray.m8258zyhKqkFVOX() < 2) {
                    parsableByteArray.m8246x6428a58a(iM8266qkFVOXoBRSAaY);
                    return;
                }
                parsableByteArray.m8246x6428a58a(Math.min(parsableByteArray.m8266qkFVOXoBRSAaY(), parsableByteArray.m8264jtfZsNJMlC() + parsableByteArray.m8233OXoBRS()));
            }
        }

        @Override // androidx.media3.extractor.BinarySearchSeeker.TimestampSeeker
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo12072EcrQTnpuWeUzy() {
            this.f13339EcrQTnpuWeUzy.m8235zyhKq(Util.f8242jtfZsNJMlC);
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final BinarySearchSeeker.TimestampSearchResult m13274ixm(ParsableByteArray parsableByteArray, long j, long j2) {
            int iM8264jtfZsNJMlC = -1;
            int iM8264jtfZsNJMlC2 = -1;
            long j3 = -9223372036854775807L;
            while (parsableByteArray.m8258zyhKqkFVOX() >= 4) {
                if (PsBinarySearchSeeker.m13272YbLdHgwGPDjtfZsN(parsableByteArray.m8269oBRSAaY(), parsableByteArray.m8264jtfZsNJMlC()) != 442) {
                    parsableByteArray.m8261ixm(1);
                } else {
                    parsableByteArray.m8261ixm(4);
                    long jM13275DjtfZs = PsDurationReader.m13275DjtfZs(parsableByteArray);
                    if (jM13275DjtfZs != -9223372036854775807L) {
                        long jM8302EcrQTnpuWeUzy = this.f13340zyhKqkFVOX.m8302EcrQTnpuWeUzy(jM13275DjtfZs);
                        if (jM8302EcrQTnpuWeUzy > j) {
                            return j3 == -9223372036854775807L ? BinarySearchSeeker.TimestampSearchResult.m12067RSAaYb(jM8302EcrQTnpuWeUzy, j2) : BinarySearchSeeker.TimestampSearchResult.m12071oBRSAaY(j2 + ((long) iM8264jtfZsNJMlC2));
                        }
                        if (100000 + jM8302EcrQTnpuWeUzy > j) {
                            return BinarySearchSeeker.TimestampSearchResult.m12071oBRSAaY(j2 + ((long) parsableByteArray.m8264jtfZsNJMlC()));
                        }
                        iM8264jtfZsNJMlC2 = parsableByteArray.m8264jtfZsNJMlC();
                        j3 = jM8302EcrQTnpuWeUzy;
                    }
                    m13273RSAaYb(parsableByteArray);
                    iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC();
                }
            }
            return j3 != -9223372036854775807L ? BinarySearchSeeker.TimestampSearchResult.m12070jtfZsNJMlC(j3, j2 + ((long) iM8264jtfZsNJMlC)) : BinarySearchSeeker.TimestampSearchResult.f11749RSAaYb;
        }

        @Override // androidx.media3.extractor.BinarySearchSeeker.TimestampSeeker
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public BinarySearchSeeker.TimestampSearchResult mo12073zyhKqkFVOX(ExtractorInput extractorInput, long j) {
            long position = extractorInput.getPosition();
            int iMin = (int) Math.min(20000L, extractorInput.getLength() - position);
            this.f13339EcrQTnpuWeUzy.m8251sNJMlCixm(iMin);
            extractorInput.mo12092zyhKq(this.f13339EcrQTnpuWeUzy.m8269oBRSAaY(), 0, iMin);
            return m13274ixm(this.f13339EcrQTnpuWeUzy, j, position);
        }

        public PsScrSeeker(TimestampAdjuster timestampAdjuster) {
            this.f13340zyhKqkFVOX = timestampAdjuster;
            this.f13339EcrQTnpuWeUzy = new ParsableByteArray();
        }
    }

    public PsBinarySearchSeeker(TimestampAdjuster timestampAdjuster, long j, long j2) {
        super(new BinarySearchSeeker.DefaultSeekTimestampConverter(), new PsScrSeeker(timestampAdjuster), j, 0L, j + 1, 0L, j2, 188L, 1000);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public static int m13272YbLdHgwGPDjtfZsN(byte[] bArr, int i) {
        return (bArr[i + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((bArr[i] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 24) | ((bArr[i + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((bArr[i + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
    }
}
