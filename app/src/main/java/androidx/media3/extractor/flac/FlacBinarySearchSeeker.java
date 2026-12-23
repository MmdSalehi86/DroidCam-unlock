package androidx.media3.extractor.flac;

import androidx.media3.extractor.BinarySearchSeeker;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.FlacFrameReader;
import androidx.media3.extractor.FlacStreamMetadata;
import com.dev47apps.obsdroidcam.dHgwGPDjtfZsNJ;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class FlacBinarySearchSeeker extends BinarySearchSeeker {

    public static final class FlacTimestampSeeker implements BinarySearchSeeker.TimestampSeeker {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final int f11991EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final FlacFrameReader.SampleNumberHolder f11992ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final FlacStreamMetadata f11993zyhKqkFVOX;

        @Override // androidx.media3.extractor.BinarySearchSeeker.TimestampSeeker
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public /* synthetic */ void mo12072EcrQTnpuWeUzy() {
            dHgwGPDjtfZsNJ.m22466zyhKqkFVOX(this);
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final long m12276ixm(ExtractorInput extractorInput) {
            while (extractorInput.mo12093jtfZsNJMlC() < extractorInput.getLength() - 6 && !FlacFrameReader.m12137puWeUzyhK(extractorInput, this.f11993zyhKqkFVOX, this.f11991EcrQTnpuWeUzy, this.f11992ixm)) {
                extractorInput.mo12094qkFVOXoBRSAaY(1);
            }
            if (extractorInput.mo12093jtfZsNJMlC() < extractorInput.getLength() - 6) {
                return this.f11992ixm.f11817zyhKqkFVOX;
            }
            extractorInput.mo12094qkFVOXoBRSAaY((int) (extractorInput.getLength() - extractorInput.mo12093jtfZsNJMlC()));
            return this.f11993zyhKqkFVOX.f11824fZsNJMl;
        }

        @Override // androidx.media3.extractor.BinarySearchSeeker.TimestampSeeker
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public BinarySearchSeeker.TimestampSearchResult mo12073zyhKqkFVOX(ExtractorInput extractorInput, long j) {
            long position = extractorInput.getPosition();
            long jM12276ixm = m12276ixm(extractorInput);
            long jMo12093jtfZsNJMlC = extractorInput.mo12093jtfZsNJMlC();
            extractorInput.mo12094qkFVOXoBRSAaY(Math.max(6, this.f11993zyhKqkFVOX.f11826ixm));
            long jM12276ixm2 = m12276ixm(extractorInput);
            long jMo12093jtfZsNJMlC2 = extractorInput.mo12093jtfZsNJMlC();
            if (jM12276ixm > j || jM12276ixm2 <= j) {
                return jM12276ixm2 <= j ? BinarySearchSeeker.TimestampSearchResult.m12070jtfZsNJMlC(jM12276ixm2, jMo12093jtfZsNJMlC2) : BinarySearchSeeker.TimestampSearchResult.m12067RSAaYb(jM12276ixm, position);
            }
            return BinarySearchSeeker.TimestampSearchResult.m12071oBRSAaY(jMo12093jtfZsNJMlC);
        }

        public FlacTimestampSeeker(FlacStreamMetadata flacStreamMetadata, int i) {
            this.f11993zyhKqkFVOX = flacStreamMetadata;
            this.f11991EcrQTnpuWeUzy = i;
            this.f11992ixm = new FlacFrameReader.SampleNumberHolder();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlacBinarySearchSeeker(final FlacStreamMetadata flacStreamMetadata, int i, long j, long j2) {
        super(new BinarySearchSeeker.SeekTimestampConverter() { // from class: com.dev47apps.obsdroidcam.ㄨr㡄î㼞Q㡟ø㹈T㥤nァÌᅛp㵉uᒝWᵩõ㺫eᢸU㗏ÈᗩÉ㺪ÚᄈzᩁûᎴyⱞÅጸÃ㛟ÄṈï㖨Ýハh㸦ô㙯K
            @Override // androidx.media3.extractor.BinarySearchSeeker.SeekTimestampConverter
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public final long mo12049zyhKqkFVOX(long j3) {
                return flacStreamMetadata.m12157lCixm(j3);
            }
        }, new FlacTimestampSeeker(flacStreamMetadata, i), flacStreamMetadata.m12161jtfZsNJMlC(), 0L, flacStreamMetadata.f11824fZsNJMl, j, j2, flacStreamMetadata.m12156RSAaYb(), Math.max(6, flacStreamMetadata.f11826ixm));
        Objects.requireNonNull(flacStreamMetadata);
    }
}
