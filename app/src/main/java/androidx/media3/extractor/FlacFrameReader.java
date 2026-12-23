package androidx.media3.extractor;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import com.inmobi.media.core.config.models.AdConfig;

/* JADX INFO: loaded from: classes.dex */
public final class FlacFrameReader {

    public static final class SampleNumberHolder {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public long f11817zyhKqkFVOX;
    }

    private FlacFrameReader() {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static boolean m12132EcrQTnpuWeUzy(ParsableByteArray parsableByteArray, int i) {
        return parsableByteArray.m8236EcrQTnpuWeU() == Util.m8428hKqkFVOX(parsableByteArray.m8269oBRSAaY(), i, parsableByteArray.m8264jtfZsNJMlC() - 1, 0);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static boolean m12133RSAaYb(ParsableByteArray parsableByteArray, FlacStreamMetadata flacStreamMetadata, int i, SampleNumberHolder sampleNumberHolder) {
        int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC();
        long jM8239XoBRSAaYbLdHgw = parsableByteArray.m8239XoBRSAaYbLdHgw();
        long j = jM8239XoBRSAaYbLdHgw >>> 16;
        if (j != i) {
            return false;
        }
        return m12140qkFVOXoBRSAaY((int) (15 & (jM8239XoBRSAaYbLdHgw >> 4)), flacStreamMetadata) && m12139jtfZsNJMlC((int) ((jM8239XoBRSAaYbLdHgw >> 1) & 7), flacStreamMetadata) && !(((jM8239XoBRSAaYbLdHgw & 1) > 1L ? 1 : ((jM8239XoBRSAaYbLdHgw & 1) == 1L ? 0 : -1)) == 0) && m12136ixm(parsableByteArray, flacStreamMetadata, ((j & 1) > 1L ? 1 : ((j & 1) == 1L ? 0 : -1)) == 0, sampleNumberHolder) && m12138zyhKqkFVOX(parsableByteArray, flacStreamMetadata, (int) ((jM8239XoBRSAaYbLdHgw >> 12) & 15)) && m12141oBRSAaY(parsableByteArray, flacStreamMetadata, (int) ((jM8239XoBRSAaYbLdHgw >> 8) & 15)) && m12132EcrQTnpuWeUzy(parsableByteArray, iM8264jtfZsNJMlC);
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public static int m12134fZsNJMl(ParsableByteArray parsableByteArray, int i) {
        switch (i) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i - 2);
            case 6:
                return parsableByteArray.m8236EcrQTnpuWeU() + 1;
            case 7:
                return parsableByteArray.m8233OXoBRS() + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i - 8);
            default:
                return -1;
        }
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public static long m12135lCixm(ExtractorInput extractorInput, FlacStreamMetadata flacStreamMetadata) throws ParserException {
        extractorInput.mo12082fZsNJMl();
        extractorInput.mo12094qkFVOXoBRSAaY(1);
        byte[] bArr = new byte[1];
        extractorInput.mo12092zyhKq(bArr, 0, 1);
        boolean z = (bArr[0] & 1) == 1;
        extractorInput.mo12094qkFVOXoBRSAaY(2);
        int i = z ? 7 : 6;
        ParsableByteArray parsableByteArray = new ParsableByteArray(i);
        parsableByteArray.m8271Cixm(ExtractorUtil.m12129ixm(extractorInput, parsableByteArray.m8269oBRSAaY(), 0, i));
        extractorInput.mo12082fZsNJMl();
        SampleNumberHolder sampleNumberHolder = new SampleNumberHolder();
        if (m12136ixm(parsableByteArray, flacStreamMetadata, z, sampleNumberHolder)) {
            return sampleNumberHolder.f11817zyhKqkFVOX;
        }
        throw ParserException.m7662zyhKqkFVOX(null, null);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static boolean m12136ixm(ParsableByteArray parsableByteArray, FlacStreamMetadata flacStreamMetadata, boolean z, SampleNumberHolder sampleNumberHolder) {
        try {
            long jM8231xb13f1487 = parsableByteArray.m8231xb13f1487();
            if (!z) {
                jM8231xb13f1487 *= (long) flacStreamMetadata.f11821EcrQTnpuWeUzy;
            }
            sampleNumberHolder.f11817zyhKqkFVOX = jM8231xb13f1487;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public static boolean m12137puWeUzyhK(ExtractorInput extractorInput, FlacStreamMetadata flacStreamMetadata, int i, SampleNumberHolder sampleNumberHolder) {
        long jMo12093jtfZsNJMlC = extractorInput.mo12093jtfZsNJMlC();
        byte[] bArr = new byte[2];
        extractorInput.mo12092zyhKq(bArr, 0, 2);
        if ((((bArr[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (bArr[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) != i) {
            extractorInput.mo12082fZsNJMl();
            extractorInput.mo12094qkFVOXoBRSAaY((int) (jMo12093jtfZsNJMlC - extractorInput.getPosition()));
            return false;
        }
        ParsableByteArray parsableByteArray = new ParsableByteArray(16);
        System.arraycopy(bArr, 0, parsableByteArray.m8269oBRSAaY(), 0, 2);
        parsableByteArray.m8271Cixm(ExtractorUtil.m12129ixm(extractorInput, parsableByteArray.m8269oBRSAaY(), 2, 14));
        extractorInput.mo12082fZsNJMl();
        extractorInput.mo12094qkFVOXoBRSAaY((int) (jMo12093jtfZsNJMlC - extractorInput.getPosition()));
        return m12133RSAaYb(parsableByteArray, flacStreamMetadata, i, sampleNumberHolder);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static boolean m12138zyhKqkFVOX(ParsableByteArray parsableByteArray, FlacStreamMetadata flacStreamMetadata, int i) {
        int iM12134fZsNJMl = m12134fZsNJMl(parsableByteArray, i);
        return iM12134fZsNJMl != -1 && iM12134fZsNJMl <= flacStreamMetadata.f11821EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public static boolean m12139jtfZsNJMlC(int i, FlacStreamMetadata flacStreamMetadata) {
        return i == 0 || i == flacStreamMetadata.f11825lCixm;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public static boolean m12140qkFVOXoBRSAaY(int i, FlacStreamMetadata flacStreamMetadata) {
        if (i <= 7) {
            return i == flacStreamMetadata.f11831qkFVOXoBRSAaY - 1;
        }
        return i <= 10 && flacStreamMetadata.f11831qkFVOXoBRSAaY == 2;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static boolean m12141oBRSAaY(ParsableByteArray parsableByteArray, FlacStreamMetadata flacStreamMetadata, int i) {
        int i2 = flacStreamMetadata.f11832oBRSAaY;
        if (i == 0) {
            return true;
        }
        if (i <= 11) {
            return i == flacStreamMetadata.f11830jtfZsNJMlC;
        }
        if (i == 12) {
            return parsableByteArray.m8236EcrQTnpuWeU() * 1000 == i2;
        }
        if (i <= 14) {
            int iM8233OXoBRS = parsableByteArray.m8233OXoBRS();
            if (i == 14) {
                iM8233OXoBRS *= 10;
            }
            if (iM8233OXoBRS == i2) {
                return true;
            }
        }
        return false;
    }
}
