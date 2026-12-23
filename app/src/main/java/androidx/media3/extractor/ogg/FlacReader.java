package androidx.media3.extractor.ogg;

import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.FlacFrameReader;
import androidx.media3.extractor.FlacMetadataReader;
import androidx.media3.extractor.FlacSeekTableSeekMap;
import androidx.media3.extractor.FlacStreamMetadata;
import androidx.media3.extractor.SeekMap;
import com.inmobi.media.core.config.models.AdConfig;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class FlacReader extends StreamReader {

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public FlacOggSeeker f12586RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public FlacStreamMetadata f12587zyhKq;

    public static final class FlacOggSeeker implements OggSeeker {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public FlacStreamMetadata.SeekTable f12588EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public FlacStreamMetadata f12591zyhKqkFVOX;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public long f12590ixm = -1;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public long f12589RSAaYb = -1;

        public FlacOggSeeker(FlacStreamMetadata flacStreamMetadata, FlacStreamMetadata.SeekTable seekTable) {
            this.f12591zyhKqkFVOX = flacStreamMetadata;
            this.f12588EcrQTnpuWeUzy = seekTable;
        }

        @Override // androidx.media3.extractor.ogg.OggSeeker
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public SeekMap mo12717EcrQTnpuWeUzy() {
            Assertions.m8065qkFVOXoBRSAaY(this.f12590ixm != -1);
            return new FlacSeekTableSeekMap(this.f12591zyhKqkFVOX, this.f12590ixm);
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public void m12730RSAaYb(long j) {
            this.f12590ixm = j;
        }

        @Override // androidx.media3.extractor.ogg.OggSeeker
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public void mo12720ixm(long j) {
            long[] jArr = this.f12588EcrQTnpuWeUzy.f11834zyhKqkFVOX;
            this.f12589RSAaYb = jArr[Util.m8388puWeUzyhK(jArr, j, true, true)];
        }

        @Override // androidx.media3.extractor.ogg.OggSeeker
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public long mo12722zyhKqkFVOX(ExtractorInput extractorInput) {
            long j = this.f12589RSAaYb;
            if (j < 0) {
                return -1L;
            }
            long j2 = -(j + 2);
            this.f12589RSAaYb = -1L;
            return j2;
        }
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static boolean m12724EcrQTnpuWeU(ParsableByteArray parsableByteArray) {
        return parsableByteArray.m8258zyhKqkFVOX() >= 5 && parsableByteArray.m8236EcrQTnpuWeU() == 127 && parsableByteArray.m8239XoBRSAaYbLdHgw() == 1179402563;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static boolean m12725RSAaYbLdHgwGP(byte[] bArr) {
        return bArr[0] == -1;
    }

    @Override // androidx.media3.extractor.ogg.StreamReader
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public void mo12726DjtfZs(boolean z) {
        super.mo12726DjtfZs(z);
        if (z) {
            this.f12587zyhKq = null;
            this.f12586RSAaYbLdHgwGP = null;
        }
    }

    @Override // androidx.media3.extractor.ogg.StreamReader
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public boolean mo12727puWeUzyhK(ParsableByteArray parsableByteArray, long j, StreamReader.SetupData setupData) {
        byte[] bArrM8269oBRSAaY = parsableByteArray.m8269oBRSAaY();
        FlacStreamMetadata flacStreamMetadata = this.f12587zyhKq;
        if (flacStreamMetadata == null) {
            FlacStreamMetadata flacStreamMetadata2 = new FlacStreamMetadata(bArrM8269oBRSAaY, 17);
            this.f12587zyhKq = flacStreamMetadata2;
            setupData.f12629zyhKqkFVOX = flacStreamMetadata2.m12162qkFVOXoBRSAaY(Arrays.copyOfRange(bArrM8269oBRSAaY, 9, parsableByteArray.m8266qkFVOXoBRSAaY()), null);
            return true;
        }
        if ((bArrM8269oBRSAaY[0] & 127) == 3) {
            FlacStreamMetadata.SeekTable seekTableM12149jtfZsNJMlC = FlacMetadataReader.m12149jtfZsNJMlC(parsableByteArray);
            FlacStreamMetadata flacStreamMetadataM12155EcrQTnpuWeUzy = flacStreamMetadata.m12155EcrQTnpuWeUzy(seekTableM12149jtfZsNJMlC);
            this.f12587zyhKq = flacStreamMetadataM12155EcrQTnpuWeUzy;
            this.f12586RSAaYbLdHgwGP = new FlacOggSeeker(flacStreamMetadataM12155EcrQTnpuWeUzy, seekTableM12149jtfZsNJMlC);
            return true;
        }
        if (!m12725RSAaYbLdHgwGP(bArrM8269oBRSAaY)) {
            return true;
        }
        FlacOggSeeker flacOggSeeker = this.f12586RSAaYbLdHgwGP;
        if (flacOggSeeker != null) {
            flacOggSeeker.m12730RSAaYb(j);
            setupData.f12628EcrQTnpuWeUzy = this.f12586RSAaYbLdHgwGP;
        }
        Assertions.m8066oBRSAaY(setupData.f12629zyhKqkFVOX);
        return false;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final int m12728zyhKq(ParsableByteArray parsableByteArray) {
        int i = (parsableByteArray.m8269oBRSAaY()[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) >> 4;
        if (i == 6 || i == 7) {
            parsableByteArray.m8261ixm(4);
            parsableByteArray.m8231xb13f1487();
        }
        int iM12134fZsNJMl = FlacFrameReader.m12134fZsNJMl(parsableByteArray, i);
        parsableByteArray.m8246x6428a58a(0);
        return iM12134fZsNJMl;
    }

    @Override // androidx.media3.extractor.ogg.StreamReader
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public long mo12729jtfZsNJMlC(ParsableByteArray parsableByteArray) {
        if (m12725RSAaYbLdHgwGP(parsableByteArray.m8269oBRSAaY())) {
            return m12728zyhKq(parsableByteArray);
        }
        return -1L;
    }
}
