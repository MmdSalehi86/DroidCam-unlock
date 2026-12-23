package androidx.media3.extractor.avi;

import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.NoOpExtractorOutput;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.text.SubtitleParser;
import androidx.media3.extractor.text.SubtitleTranscodingExtractorOutput;
import com.dev47apps.obsdroidcam.AbstractC1598ixm;
import com.dev47apps.obsdroidcam.Oo;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class AviExtractor implements Extractor {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final ChunkHeaderHolder f11941EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public int f11942DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final SubtitleParser.Factory f11943RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public long f11944fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public boolean f11945EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public ChunkReader[] f11946lCixm;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public int f11947RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public long f11948qkFVOXoB;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final boolean f11949ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public long f11950puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final ParsableByteArray f11951zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public ChunkReader f11952YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public long f11953zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public ExtractorOutput f11954jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public AviMainHeaderChunk f11955qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f11956oBRSAaY;

    public class AviSeekMap implements SeekMap {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final long f11958zyhKqkFVOX;

        public AviSeekMap(long j) {
            this.f11958zyhKqkFVOX = j;
        }

        @Override // androidx.media3.extractor.SeekMap
        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
        public long mo11026qkFVOXoB() {
            return this.f11958zyhKqkFVOX;
        }

        @Override // androidx.media3.extractor.SeekMap
        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
        public SeekMap.SeekPoints mo11321YbLdHgwGPDjtfZsN(long j) {
            SeekMap.SeekPoints seekPointsM12255lCixm = AviExtractor.this.f11946lCixm[0].m12255lCixm(j);
            for (int i = 1; i < AviExtractor.this.f11946lCixm.length; i++) {
                SeekMap.SeekPoints seekPointsM12255lCixm2 = AviExtractor.this.f11946lCixm[i].m12255lCixm(j);
                if (seekPointsM12255lCixm2.f11873zyhKqkFVOX.f11877EcrQTnpuWeUzy < seekPointsM12255lCixm.f11873zyhKqkFVOX.f11877EcrQTnpuWeUzy) {
                    seekPointsM12255lCixm = seekPointsM12255lCixm2;
                }
            }
            return seekPointsM12255lCixm;
        }

        @Override // androidx.media3.extractor.SeekMap
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public boolean mo11322oBRSAaY() {
            return true;
        }
    }

    public static class ChunkHeaderHolder {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f11959EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int f11960ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int f11961zyhKqkFVOX;

        private ChunkHeaderHolder() {
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void m12244EcrQTnpuWeUzy(ParsableByteArray parsableByteArray) throws ParserException {
            m12245zyhKqkFVOX(parsableByteArray);
            if (this.f11961zyhKqkFVOX == 1414744396) {
                this.f11960ixm = parsableByteArray.m8241lCixm();
                return;
            }
            throw ParserException.m7662zyhKqkFVOX("LIST expected, found: " + this.f11961zyhKqkFVOX, null);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m12245zyhKqkFVOX(ParsableByteArray parsableByteArray) {
            this.f11961zyhKqkFVOX = parsableByteArray.m8241lCixm();
            this.f11959EcrQTnpuWeUzy = parsableByteArray.m8241lCixm();
            this.f11960ixm = 0;
        }
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    @Deprecated
    public AviExtractor() {
        this(1, SubtitleParser.Factory.f12666zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static void m12236oBRSAaY(ExtractorInput extractorInput) {
        if ((extractorInput.getPosition() & 1) == 1) {
            extractorInput.mo12091YbLdHgwGPDjtfZsN(1);
        }
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public /* synthetic */ Extractor mo10891EcrQTnpuWeUzy() {
        return AbstractC1598ixm.m22653EcrQTnpuWeUzy(this);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m12237DjtfZs(ParsableByteArray parsableByteArray) {
        long jM12240qkFVOXoB = m12240qkFVOXoB(parsableByteArray);
        while (parsableByteArray.m8258zyhKqkFVOX() >= 16) {
            int iM8241lCixm = parsableByteArray.m8241lCixm();
            int iM8241lCixm2 = parsableByteArray.m8241lCixm();
            long jM8241lCixm = ((long) parsableByteArray.m8241lCixm()) + jM12240qkFVOXoB;
            parsableByteArray.m8241lCixm();
            ChunkReader chunkReaderM12243jtfZsNJMlC = m12243jtfZsNJMlC(iM8241lCixm);
            if (chunkReaderM12243jtfZsNJMlC != null) {
                if ((iM8241lCixm2 & 16) == 16) {
                    chunkReaderM12243jtfZsNJMlC.m12252EcrQTnpuWeUzy(jM8241lCixm);
                }
                chunkReaderM12243jtfZsNJMlC.m12261YbLdHgwGPDjtfZsN();
            }
        }
        for (ChunkReader chunkReader : this.f11946lCixm) {
            chunkReader.m12258ixm();
        }
        this.f11945EcrQTnpuWeU = true;
        this.f11954jtfZsNJMlC.mo9269lCixm(new AviSeekMap(this.f11950puWeUzyhK));
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public int mo10892fZsNJMl(ExtractorInput extractorInput, PositionHolder positionHolder) throws ParserException {
        if (m12238EcrQTnpuWeU(extractorInput, positionHolder)) {
            return 1;
        }
        switch (this.f11956oBRSAaY) {
            case 0:
                if (!mo10897qkFVOXoBRSAaY(extractorInput)) {
                    throw ParserException.m7662zyhKqkFVOX("AVI Header List not found", null);
                }
                extractorInput.mo12091YbLdHgwGPDjtfZsN(12);
                this.f11956oBRSAaY = 1;
                return 0;
            case 1:
                extractorInput.readFully(this.f11951zyhKqkFVOX.m8269oBRSAaY(), 0, 12);
                this.f11951zyhKqkFVOX.m8246x6428a58a(0);
                this.f11941EcrQTnpuWeUzy.m12244EcrQTnpuWeUzy(this.f11951zyhKqkFVOX);
                ChunkHeaderHolder chunkHeaderHolder = this.f11941EcrQTnpuWeUzy;
                if (chunkHeaderHolder.f11960ixm == 1819436136) {
                    this.f11942DjtfZs = chunkHeaderHolder.f11959EcrQTnpuWeUzy;
                    this.f11956oBRSAaY = 2;
                    return 0;
                }
                throw ParserException.m7662zyhKqkFVOX("hdrl expected, found: " + this.f11941EcrQTnpuWeUzy.f11960ixm, null);
            case 2:
                int i = this.f11942DjtfZs - 4;
                ParsableByteArray parsableByteArray = new ParsableByteArray(i);
                extractorInput.readFully(parsableByteArray.m8269oBRSAaY(), 0, i);
                m12241YbLdHgwGPDjtfZsN(parsableByteArray);
                this.f11956oBRSAaY = 3;
                return 0;
            case 3:
                if (this.f11948qkFVOXoB != -1) {
                    long position = extractorInput.getPosition();
                    long j = this.f11948qkFVOXoB;
                    if (position != j) {
                        this.f11944fZsNJMl = j;
                        return 0;
                    }
                }
                extractorInput.mo12092zyhKq(this.f11951zyhKqkFVOX.m8269oBRSAaY(), 0, 12);
                extractorInput.mo12082fZsNJMl();
                this.f11951zyhKqkFVOX.m8246x6428a58a(0);
                this.f11941EcrQTnpuWeUzy.m12245zyhKqkFVOX(this.f11951zyhKqkFVOX);
                int iM8241lCixm = this.f11951zyhKqkFVOX.m8241lCixm();
                int i2 = this.f11941EcrQTnpuWeUzy.f11961zyhKqkFVOX;
                if (i2 == 1179011410) {
                    extractorInput.mo12091YbLdHgwGPDjtfZsN(12);
                    return 0;
                }
                if (i2 != 1414744396 || iM8241lCixm != 1769369453) {
                    this.f11944fZsNJMl = extractorInput.getPosition() + ((long) this.f11941EcrQTnpuWeUzy.f11959EcrQTnpuWeUzy) + 8;
                    return 0;
                }
                long position2 = extractorInput.getPosition();
                this.f11948qkFVOXoB = position2;
                this.f11953zyhKq = position2 + ((long) this.f11941EcrQTnpuWeUzy.f11959EcrQTnpuWeUzy) + 8;
                if (!this.f11945EcrQTnpuWeU) {
                    if (((AviMainHeaderChunk) Assertions.m8066oBRSAaY(this.f11955qkFVOXoBRSAaY)).m12247zyhKqkFVOX()) {
                        this.f11956oBRSAaY = 4;
                        this.f11944fZsNJMl = this.f11953zyhKq;
                        return 0;
                    }
                    this.f11954jtfZsNJMlC.mo9269lCixm(new SeekMap.Unseekable(this.f11950puWeUzyhK));
                    this.f11945EcrQTnpuWeU = true;
                }
                this.f11944fZsNJMl = extractorInput.getPosition() + 12;
                this.f11956oBRSAaY = 6;
                return 0;
            case 4:
                extractorInput.readFully(this.f11951zyhKqkFVOX.m8269oBRSAaY(), 0, 8);
                this.f11951zyhKqkFVOX.m8246x6428a58a(0);
                int iM8241lCixm2 = this.f11951zyhKqkFVOX.m8241lCixm();
                int iM8241lCixm3 = this.f11951zyhKqkFVOX.m8241lCixm();
                if (iM8241lCixm2 == 829973609) {
                    this.f11956oBRSAaY = 5;
                    this.f11947RSAaYbLdHgwGP = iM8241lCixm3;
                } else {
                    this.f11944fZsNJMl = extractorInput.getPosition() + ((long) iM8241lCixm3);
                }
                return 0;
            case 5:
                ParsableByteArray parsableByteArray2 = new ParsableByteArray(this.f11947RSAaYbLdHgwGP);
                extractorInput.readFully(parsableByteArray2.m8269oBRSAaY(), 0, this.f11947RSAaYbLdHgwGP);
                m12237DjtfZs(parsableByteArray2);
                this.f11956oBRSAaY = 6;
                this.f11944fZsNJMl = this.f11948qkFVOXoB;
                return 0;
            case 6:
                return m12239RSAaYbLdHgwGP(extractorInput);
            default:
                throw new AssertionError();
        }
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final boolean m12238EcrQTnpuWeU(ExtractorInput extractorInput, PositionHolder positionHolder) {
        boolean z;
        if (this.f11944fZsNJMl != -1) {
            long position = extractorInput.getPosition();
            long j = this.f11944fZsNJMl;
            if (j < position || j > 262144 + position) {
                positionHolder.f11871zyhKqkFVOX = j;
                z = true;
            } else {
                extractorInput.mo12091YbLdHgwGPDjtfZsN((int) (j - position));
                z = false;
            }
        } else {
            z = false;
        }
        this.f11944fZsNJMl = -1L;
        return z;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public /* synthetic */ List mo10893lCixm() {
        return AbstractC1598ixm.m22654zyhKqkFVOX(this);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final int m12239RSAaYbLdHgwGP(ExtractorInput extractorInput) {
        if (extractorInput.getPosition() >= this.f11953zyhKq) {
            return -1;
        }
        ChunkReader chunkReader = this.f11952YbLdHgwGPDjtfZsN;
        if (chunkReader == null) {
            m12236oBRSAaY(extractorInput);
            extractorInput.mo12092zyhKq(this.f11951zyhKqkFVOX.m8269oBRSAaY(), 0, 12);
            this.f11951zyhKqkFVOX.m8246x6428a58a(0);
            int iM8241lCixm = this.f11951zyhKqkFVOX.m8241lCixm();
            if (iM8241lCixm == 1414744396) {
                this.f11951zyhKqkFVOX.m8246x6428a58a(8);
                extractorInput.mo12091YbLdHgwGPDjtfZsN(this.f11951zyhKqkFVOX.m8241lCixm() != 1769369453 ? 8 : 12);
                extractorInput.mo12082fZsNJMl();
                return 0;
            }
            int iM8241lCixm2 = this.f11951zyhKqkFVOX.m8241lCixm();
            if (iM8241lCixm == 1263424842) {
                this.f11944fZsNJMl = extractorInput.getPosition() + ((long) iM8241lCixm2) + 8;
                return 0;
            }
            extractorInput.mo12091YbLdHgwGPDjtfZsN(8);
            extractorInput.mo12082fZsNJMl();
            ChunkReader chunkReaderM12243jtfZsNJMlC = m12243jtfZsNJMlC(iM8241lCixm);
            if (chunkReaderM12243jtfZsNJMlC == null) {
                this.f11944fZsNJMl = extractorInput.getPosition() + ((long) iM8241lCixm2);
                return 0;
            }
            chunkReaderM12243jtfZsNJMlC.m12262zyhKq(iM8241lCixm2);
            this.f11952YbLdHgwGPDjtfZsN = chunkReaderM12243jtfZsNJMlC;
        } else if (chunkReader.m12257qkFVOXoB(extractorInput)) {
            this.f11952YbLdHgwGPDjtfZsN = null;
        }
        return 0;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final long m12240qkFVOXoB(ParsableByteArray parsableByteArray) {
        if (parsableByteArray.m8258zyhKqkFVOX() < 16) {
            return 0L;
        }
        int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC();
        parsableByteArray.m8261ixm(8);
        long jM8241lCixm = parsableByteArray.m8241lCixm();
        long j = this.f11948qkFVOXoB;
        long j2 = jM8241lCixm <= j ? 8 + j : 0L;
        parsableByteArray.m8246x6428a58a(iM8264jtfZsNJMlC);
        return j2;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo10894ixm() {
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public void mo10895puWeUzyhK(ExtractorOutput extractorOutput) {
        this.f11956oBRSAaY = 0;
        if (this.f11949ixm) {
            extractorOutput = new SubtitleTranscodingExtractorOutput(extractorOutput, this.f11943RSAaYb);
        }
        this.f11954jtfZsNJMlC = extractorOutput;
        this.f11944fZsNJMl = -1L;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo10896zyhKqkFVOX(long j, long j2) {
        this.f11944fZsNJMl = -1L;
        this.f11952YbLdHgwGPDjtfZsN = null;
        for (ChunkReader chunkReader : this.f11946lCixm) {
            chunkReader.m12256RSAaYbLdHgwGP(j);
        }
        if (j != 0) {
            this.f11956oBRSAaY = 6;
        } else if (this.f11946lCixm.length == 0) {
            this.f11956oBRSAaY = 0;
        } else {
            this.f11956oBRSAaY = 3;
        }
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m12241YbLdHgwGPDjtfZsN(ParsableByteArray parsableByteArray) throws ParserException {
        ListChunk listChunkM12266ixm = ListChunk.m12266ixm(1819436136, parsableByteArray);
        if (listChunkM12266ixm.getType() != 1819436136) {
            throw ParserException.m7662zyhKqkFVOX("Unexpected header list type " + listChunkM12266ixm.getType(), null);
        }
        AviMainHeaderChunk aviMainHeaderChunk = (AviMainHeaderChunk) listChunkM12266ixm.m12268EcrQTnpuWeUzy(AviMainHeaderChunk.class);
        if (aviMainHeaderChunk == null) {
            throw ParserException.m7662zyhKqkFVOX("AviHeader not found", null);
        }
        this.f11955qkFVOXoBRSAaY = aviMainHeaderChunk;
        this.f11950puWeUzyhK = ((long) aviMainHeaderChunk.f11964ixm) * ((long) aviMainHeaderChunk.f11965zyhKqkFVOX);
        ArrayList arrayList = new ArrayList();
        Oo it = listChunkM12266ixm.f11985zyhKqkFVOX.iterator();
        int i = 0;
        while (it.hasNext()) {
            AviChunk aviChunk = (AviChunk) it.next();
            if (aviChunk.getType() == 1819440243) {
                int i2 = i + 1;
                ChunkReader chunkReaderM12242zyhKq = m12242zyhKq((ListChunk) aviChunk, i);
                if (chunkReaderM12242zyhKq != null) {
                    arrayList.add(chunkReaderM12242zyhKq);
                }
                i = i2;
            }
        }
        this.f11946lCixm = (ChunkReader[]) arrayList.toArray(new ChunkReader[0]);
        this.f11954jtfZsNJMlC.mo9270RSAaYbLdHgwGP();
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final ChunkReader m12242zyhKq(ListChunk listChunk, int i) {
        AviStreamHeaderChunk aviStreamHeaderChunk = (AviStreamHeaderChunk) listChunk.m12268EcrQTnpuWeUzy(AviStreamHeaderChunk.class);
        StreamFormatChunk streamFormatChunk = (StreamFormatChunk) listChunk.m12268EcrQTnpuWeUzy(StreamFormatChunk.class);
        if (aviStreamHeaderChunk == null) {
            Log.m8166puWeUzyhK("AviExtractor", "Missing Stream Header");
            return null;
        }
        if (streamFormatChunk == null) {
            Log.m8166puWeUzyhK("AviExtractor", "Missing Stream Format");
            return null;
        }
        long jM12250zyhKqkFVOX = aviStreamHeaderChunk.m12250zyhKqkFVOX();
        Format format = streamFormatChunk.f11986zyhKqkFVOX;
        Format.Builder builderM7402zyhKqkFVOX = format.m7402zyhKqkFVOX();
        builderM7402zyhKqkFVOX.m7463YbLdHgwG(i);
        int i2 = aviStreamHeaderChunk.f11970jtfZsNJMlC;
        if (i2 != 0) {
            builderM7402zyhKqkFVOX.m7466zyhK(i2);
        }
        StreamNameChunk streamNameChunk = (StreamNameChunk) listChunk.m12268EcrQTnpuWeUzy(StreamNameChunk.class);
        if (streamNameChunk != null) {
            builderM7402zyhKqkFVOX.m7459Cixm(streamNameChunk.f11987zyhKqkFVOX);
        }
        int iM7652puWeUzyhK = MimeTypes.m7652puWeUzyhK(format.f7273zyhKq);
        if (iM7652puWeUzyhK != 1 && iM7652puWeUzyhK != 2) {
            return null;
        }
        TrackOutput trackOutputMo9268RSAaYb = this.f11954jtfZsNJMlC.mo9268RSAaYb(i, iM7652puWeUzyhK);
        trackOutputMo9268RSAaYb.mo11108oBRSAaY(builderM7402zyhKqkFVOX.m7454eUzyhK());
        ChunkReader chunkReader = new ChunkReader(i, iM7652puWeUzyhK, jM12250zyhKqkFVOX, aviStreamHeaderChunk.f11971oBRSAaY, trackOutputMo9268RSAaYb);
        this.f11950puWeUzyhK = jM12250zyhKqkFVOX;
        return chunkReader;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final ChunkReader m12243jtfZsNJMlC(int i) {
        for (ChunkReader chunkReader : this.f11946lCixm) {
            if (chunkReader.m12254fZsNJMl(i)) {
                return chunkReader;
            }
        }
        return null;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public boolean mo10897qkFVOXoBRSAaY(ExtractorInput extractorInput) {
        extractorInput.mo12092zyhKq(this.f11951zyhKqkFVOX.m8269oBRSAaY(), 0, 12);
        this.f11951zyhKqkFVOX.m8246x6428a58a(0);
        if (this.f11951zyhKqkFVOX.m8241lCixm() != 1179011410) {
            return false;
        }
        this.f11951zyhKqkFVOX.m8261ixm(4);
        return this.f11951zyhKqkFVOX.m8241lCixm() == 541677121;
    }

    public AviExtractor(int i, SubtitleParser.Factory factory) {
        this.f11943RSAaYb = factory;
        this.f11949ixm = (i & 1) == 0;
        this.f11951zyhKqkFVOX = new ParsableByteArray(12);
        this.f11941EcrQTnpuWeUzy = new ChunkHeaderHolder();
        this.f11954jtfZsNJMlC = new NoOpExtractorOutput();
        this.f11946lCixm = new ChunkReader[0];
        this.f11948qkFVOXoB = -1L;
        this.f11953zyhKq = -1L;
        this.f11942DjtfZs = -1;
        this.f11950puWeUzyhK = -9223372036854775807L;
    }
}
