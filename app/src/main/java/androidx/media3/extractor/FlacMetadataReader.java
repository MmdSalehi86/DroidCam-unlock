package androidx.media3.extractor;

import androidx.media3.common.Metadata;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.metadata.flac.PictureFrame;
import androidx.media3.extractor.metadata.id3.Id3Decoder;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class FlacMetadataReader {

    public static final class FlacStreamMetadataHolder {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public FlacStreamMetadata f11818zyhKqkFVOX;

        public FlacStreamMetadataHolder(FlacStreamMetadata flacStreamMetadata) {
            this.f11818zyhKqkFVOX = flacStreamMetadata;
        }
    }

    private FlacMetadataReader() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static int m12142EcrQTnpuWeUzy(ExtractorInput extractorInput) throws ParserException {
        extractorInput.mo12082fZsNJMl();
        ParsableByteArray parsableByteArray = new ParsableByteArray(2);
        extractorInput.mo12092zyhKq(parsableByteArray.m8269oBRSAaY(), 0, 2);
        int iM8233OXoBRS = parsableByteArray.m8233OXoBRS();
        if ((iM8233OXoBRS >> 2) == 16382) {
            extractorInput.mo12082fZsNJMl();
            return iM8233OXoBRS;
        }
        extractorInput.mo12082fZsNJMl();
        throw ParserException.m7662zyhKqkFVOX("First frame does not start with sync code.", null);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static Metadata m12143RSAaYb(ExtractorInput extractorInput, boolean z) throws Throwable {
        extractorInput.mo12082fZsNJMl();
        long jMo12093jtfZsNJMlC = extractorInput.mo12093jtfZsNJMlC();
        Metadata metadataM12146ixm = m12146ixm(extractorInput, z);
        extractorInput.mo12091YbLdHgwGPDjtfZsN((int) (extractorInput.mo12093jtfZsNJMlC() - jMo12093jtfZsNJMlC));
        return metadataM12146ixm;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static List m12144fZsNJMl(ExtractorInput extractorInput, int i) {
        ParsableByteArray parsableByteArray = new ParsableByteArray(i);
        extractorInput.readFully(parsableByteArray.m8269oBRSAaY(), 0, i);
        parsableByteArray.m8261ixm(4);
        return Arrays.asList(VorbisUtil.m12214YbLdHgwGPDjtfZsN(parsableByteArray, false, false).f11903EcrQTnpuWeUzy);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static void m12145lCixm(ExtractorInput extractorInput) throws ParserException {
        ParsableByteArray parsableByteArray = new ParsableByteArray(4);
        extractorInput.readFully(parsableByteArray.m8269oBRSAaY(), 0, 4);
        if (parsableByteArray.m8239XoBRSAaYbLdHgw() != 1716281667) {
            throw ParserException.m7662zyhKqkFVOX("Failed to read FLAC stream marker.", null);
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static Metadata m12146ixm(ExtractorInput extractorInput, boolean z) throws Throwable {
        Metadata metadataM12167zyhKqkFVOX = new Id3Peeker().m12167zyhKqkFVOX(extractorInput, z ? null : Id3Decoder.f12125EcrQTnpuWeUzy);
        if (metadataM12167zyhKqkFVOX == null || metadataM12167zyhKqkFVOX.m7637jtfZsNJMlC() == 0) {
            return null;
        }
        return metadataM12167zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static FlacStreamMetadata m12147puWeUzyhK(ExtractorInput extractorInput) {
        byte[] bArr = new byte[38];
        extractorInput.readFully(bArr, 0, 38);
        return new FlacStreamMetadata(bArr, 4);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static boolean m12148zyhKqkFVOX(ExtractorInput extractorInput) {
        ParsableByteArray parsableByteArray = new ParsableByteArray(4);
        extractorInput.mo12092zyhKq(parsableByteArray.m8269oBRSAaY(), 0, 4);
        return parsableByteArray.m8239XoBRSAaYbLdHgw() == 1716281667;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static FlacStreamMetadata.SeekTable m12149jtfZsNJMlC(ParsableByteArray parsableByteArray) {
        parsableByteArray.m8261ixm(1);
        int iM8242eUzyhK = parsableByteArray.m8242eUzyhK();
        long jM8264jtfZsNJMlC = ((long) parsableByteArray.m8264jtfZsNJMlC()) + ((long) iM8242eUzyhK);
        int i = iM8242eUzyhK / 18;
        long[] jArrCopyOf = new long[i];
        long[] jArrCopyOf2 = new long[i];
        for (int i2 = 0; i2 < i; i2++) {
            long jM8237VOXoBRSAa = parsableByteArray.m8237VOXoBRSAa();
            if (jM8237VOXoBRSAa == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i2);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i2);
                break;
            }
            jArrCopyOf[i2] = jM8237VOXoBRSAa;
            jArrCopyOf2[i2] = parsableByteArray.m8237VOXoBRSAa();
            parsableByteArray.m8261ixm(2);
        }
        parsableByteArray.m8261ixm((int) (jM8264jtfZsNJMlC - ((long) parsableByteArray.m8264jtfZsNJMlC())));
        return new FlacStreamMetadata.SeekTable(jArrCopyOf, jArrCopyOf2);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static FlacStreamMetadata.SeekTable m12150qkFVOXoBRSAaY(ExtractorInput extractorInput, int i) {
        ParsableByteArray parsableByteArray = new ParsableByteArray(i);
        extractorInput.readFully(parsableByteArray.m8269oBRSAaY(), 0, i);
        return m12149jtfZsNJMlC(parsableByteArray);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static boolean m12151oBRSAaY(ExtractorInput extractorInput, FlacStreamMetadataHolder flacStreamMetadataHolder) {
        extractorInput.mo12082fZsNJMl();
        ParsableBitArray parsableBitArray = new ParsableBitArray(new byte[4]);
        extractorInput.mo12092zyhKq(parsableBitArray.f8199zyhKqkFVOX, 0, 4);
        boolean zM8222qkFVOXoBRSAaY = parsableBitArray.m8222qkFVOXoBRSAaY();
        int iM8217puWeUzyhK = parsableBitArray.m8217puWeUzyhK(7);
        int iM8217puWeUzyhK2 = parsableBitArray.m8217puWeUzyhK(24) + 4;
        if (iM8217puWeUzyhK == 0) {
            flacStreamMetadataHolder.f11818zyhKqkFVOX = m12147puWeUzyhK(extractorInput);
            return zM8222qkFVOXoBRSAaY;
        }
        FlacStreamMetadata flacStreamMetadata = flacStreamMetadataHolder.f11818zyhKqkFVOX;
        if (flacStreamMetadata == null) {
            throw new IllegalArgumentException();
        }
        if (iM8217puWeUzyhK == 3) {
            flacStreamMetadataHolder.f11818zyhKqkFVOX = flacStreamMetadata.m12155EcrQTnpuWeUzy(m12150qkFVOXoBRSAaY(extractorInput, iM8217puWeUzyhK2));
            return zM8222qkFVOXoBRSAaY;
        }
        if (iM8217puWeUzyhK == 4) {
            flacStreamMetadataHolder.f11818zyhKqkFVOX = flacStreamMetadata.m12158ixm(m12144fZsNJMl(extractorInput, iM8217puWeUzyhK2));
            return zM8222qkFVOXoBRSAaY;
        }
        if (iM8217puWeUzyhK != 6) {
            extractorInput.mo12091YbLdHgwGPDjtfZsN(iM8217puWeUzyhK2);
            return zM8222qkFVOXoBRSAaY;
        }
        ParsableByteArray parsableByteArray = new ParsableByteArray(iM8217puWeUzyhK2);
        extractorInput.readFully(parsableByteArray.m8269oBRSAaY(), 0, iM8217puWeUzyhK2);
        parsableByteArray.m8261ixm(4);
        flacStreamMetadataHolder.f11818zyhKqkFVOX = flacStreamMetadata.m12160zyhKqkFVOX(TnpuWeUzyhK.m22172hKqkFVOX(PictureFrame.m12339zyhKqkFVOX(parsableByteArray)));
        return zM8222qkFVOXoBRSAaY;
    }
}
