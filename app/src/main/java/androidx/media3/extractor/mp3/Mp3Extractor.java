package androidx.media3.extractor.mp3;

import android.net.Uri;
import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.extractor.DiscardingTrackOutput;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.GaplessInfoHolder;
import androidx.media3.extractor.Id3Peeker;
import androidx.media3.extractor.MpegAudioUtil;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.metadata.id3.Id3Decoder;
import androidx.media3.extractor.metadata.id3.MlltFrame;
import androidx.media3.extractor.metadata.id3.TextInformationFrame;
import androidx.media3.extractor.mp3.Mp3Extractor;
import androidx.media3.extractor.text.SubtitleParser;
import com.applovin.shadow.okio.internal.Buffer;
import com.dev47apps.obsdroidcam.AbstractC1598ixm;
import com.dev47apps.obsdroidcam.Q;
import com.dev47apps.obsdroidcam.T3;
import java.io.EOFException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.math.RoundingMode;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class Mp3Extractor implements Extractor {

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static final ExtractorsFactory f12338lCixm = new ExtractorsFactory() { // from class: com.dev47apps.obsdroidcam.G8
        @Override // androidx.media3.extractor.ExtractorsFactory
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public final Extractor[] mo12102EcrQTnpuWeUzy() {
            return Mp3Extractor.m12522RSAaYb();
        }

        @Override // androidx.media3.extractor.ExtractorsFactory
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public /* synthetic */ Extractor[] mo12104RSAaYb(Uri uri, Map map) {
            return HgwGPDjtfZsNJMlC.m26003zyhKqkFVOX(this, uri, map);
        }

        @Override // androidx.media3.extractor.ExtractorsFactory
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public /* synthetic */ ExtractorsFactory mo12105ixm(boolean z) {
            return HgwGPDjtfZsNJMlC.m26000EcrQTnpuWeUzy(this, z);
        }

        @Override // androidx.media3.extractor.ExtractorsFactory
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public /* synthetic */ ExtractorsFactory mo12107zyhKqkFVOX(SubtitleParser.Factory factory) {
            return HgwGPDjtfZsNJMlC.m26002ixm(this, factory);
        }
    };

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static final Id3Decoder.FramePredicate f12339xm = new Id3Decoder.FramePredicate() { // from class: com.dev47apps.obsdroidcam.H8
        @Override // androidx.media3.extractor.metadata.id3.Id3Decoder.FramePredicate
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public final boolean mo12388zyhKqkFVOX(int i, int i2, int i3, int i4, int i5) {
            return Mp3Extractor.m12529oBRSAaY(i, i2, i3, i4, i5);
        }
    };

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final long f12340EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public Metadata f12341DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final MpegAudioUtil.Header f12342RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public TrackOutput f12343fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public int f12344EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public TrackOutput f12345lCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public boolean f12346DjtfZsNJMl;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public long f12347RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public long f12348qkFVOXoB;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public long f12349ixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final ParsableByteArray f12350ixm;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public ExtractorOutput f12351puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f12352zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public int f12353YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public long f12354zyhKq;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final Id3Peeker f12355jtfZsNJMlC;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final TrackOutput f12356qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public boolean f12357OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public Seeker f12358zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final GaplessInfoHolder f12359oBRSAaY;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    public Mp3Extractor() {
        this(0);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static /* synthetic */ Extractor[] m12522RSAaYb() {
        return new Extractor[]{new Mp3Extractor()};
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static long m12523EcrQTnpuWeU(Metadata metadata) {
        if (metadata == null) {
            return -9223372036854775807L;
        }
        int iM7637jtfZsNJMlC = metadata.m7637jtfZsNJMlC();
        for (int i = 0; i < iM7637jtfZsNJMlC; i++) {
            Metadata.Entry entryM7638oBRSAaY = metadata.m7638oBRSAaY(i);
            if (entryM7638oBRSAaY instanceof TextInformationFrame) {
                TextInformationFrame textInformationFrame = (TextInformationFrame) entryM7638oBRSAaY;
                if (textInformationFrame.f12130hKqkFVOX.equals("TLEN")) {
                    return Util.m8364zyhKq(Long.parseLong((String) textInformationFrame.f12143RSAaY.get(0)));
                }
            }
        }
        return -9223372036854775807L;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    private int m12524sNJMlCixm(ExtractorInput extractorInput) {
        if (this.f12344EcrQTnpuWeU == 0) {
            extractorInput.mo12082fZsNJMl();
            if (m12531lCixm(extractorInput)) {
                return -1;
            }
            this.f12350ixm.m8246x6428a58a(0);
            int iM8268zyhKqkFVOX = this.f12350ixm.m8268zyhKqkFVOX();
            if (!m12527OXoBRSAaYbL(iM8268zyhKqkFVOX, this.f12353YbLdHgwGPDjtfZsN) || MpegAudioUtil.m12171fZsNJMl(iM8268zyhKqkFVOX) == -1) {
                extractorInput.mo12091YbLdHgwGPDjtfZsN(1);
                this.f12353YbLdHgwGPDjtfZsN = 0;
                return 0;
            }
            this.f12342RSAaYb.m12181zyhKqkFVOX(iM8268zyhKqkFVOX);
            if (this.f12348qkFVOXoB == -9223372036854775807L) {
                this.f12348qkFVOXoB = this.f12358zyhKqkFVOX.mo12516jtfZsNJMlC(extractorInput.getPosition());
                if (this.f12340EcrQTnpuWeUzy != -9223372036854775807L) {
                    this.f12348qkFVOXoB += this.f12340EcrQTnpuWeUzy - this.f12358zyhKqkFVOX.mo12516jtfZsNJMlC(0L);
                }
            }
            MpegAudioUtil.Header header = this.f12342RSAaYb;
            this.f12344EcrQTnpuWeU = header.f11866ixm;
            Seeker seeker = this.f12358zyhKqkFVOX;
            if (seeker instanceof IndexSeeker) {
                IndexSeeker indexSeeker = (IndexSeeker) seeker;
                indexSeeker.m12517EcrQTnpuWeUzy(m12530DjtfZs(this.f12354zyhKq + ((long) header.f11869qkFVOXoBRSAaY)), extractorInput.getPosition() + ((long) this.f12342RSAaYb.f11866ixm));
                if (this.f12346DjtfZsNJMl && indexSeeker.m12519zyhKqkFVOX(this.f12349ixm)) {
                    this.f12346DjtfZsNJMl = false;
                    this.f12343fZsNJMl = this.f12345lCixm;
                }
            }
        }
        int iMo11067EcrQTnpuWeUzy = this.f12343fZsNJMl.mo11067EcrQTnpuWeUzy(extractorInput, this.f12344EcrQTnpuWeU, true);
        if (iMo11067EcrQTnpuWeUzy == -1) {
            return -1;
        }
        int i = this.f12344EcrQTnpuWeU - iMo11067EcrQTnpuWeUzy;
        this.f12344EcrQTnpuWeU = i;
        if (i > 0) {
            return 0;
        }
        this.f12343fZsNJMl.mo9274jtfZsNJMlC(m12530DjtfZs(this.f12354zyhKq), 1, this.f12342RSAaYb.f11866ixm, 0, null);
        this.f12354zyhKq += (long) this.f12342RSAaYb.f11869qkFVOXoBRSAaY;
        this.f12344EcrQTnpuWeU = 0;
        return 0;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static MlltSeeker m12525DjtfZsNJMl(Metadata metadata, long j) {
        if (metadata == null) {
            return null;
        }
        int iM7637jtfZsNJMlC = metadata.m7637jtfZsNJMlC();
        for (int i = 0; i < iM7637jtfZsNJMlC; i++) {
            Metadata.Entry entryM7638oBRSAaY = metadata.m7638oBRSAaY(i);
            if (entryM7638oBRSAaY instanceof MlltFrame) {
                return MlltSeeker.m12521zyhKqkFVOX(j, (MlltFrame) entryM7638oBRSAaY, m12523EcrQTnpuWeU(metadata));
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    private void m12526jtfZsNJMlC() {
        Assertions.m8060lCixm(this.f12345lCixm);
        Util.m8338lCixm(this.f12351puWeUzyhK);
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static boolean m12527OXoBRSAaYbL(int i, long j) {
        return ((long) (i & (-128000))) == (j & (-128000));
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static int m12528zyhKqkFVOX(ParsableByteArray parsableByteArray, int i) {
        if (parsableByteArray.m8266qkFVOXoBRSAaY() >= i + 4) {
            parsableByteArray.m8246x6428a58a(i);
            int iM8268zyhKqkFVOX = parsableByteArray.m8268zyhKqkFVOX();
            if (iM8268zyhKqkFVOX == 1483304551 || iM8268zyhKqkFVOX == 1231971951) {
                return iM8268zyhKqkFVOX;
            }
        }
        if (parsableByteArray.m8266qkFVOXoBRSAaY() < 40) {
            return 0;
        }
        parsableByteArray.m8246x6428a58a(36);
        return parsableByteArray.m8268zyhKqkFVOX() == 1447187017 ? 1447187017 : 0;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static /* synthetic */ boolean m12529oBRSAaY(int i, int i2, int i3, int i4, int i5) {
        if (i2 == 67 && i3 == 79 && i4 == 77 && (i5 == 77 || i == 2)) {
            return true;
        }
        if (i2 == 77 && i3 == 76 && i4 == 76) {
            return i5 == 84 || i == 2;
        }
        return false;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public /* synthetic */ Extractor mo10891EcrQTnpuWeUzy() {
        return AbstractC1598ixm.m22653EcrQTnpuWeUzy(this);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final long m12530DjtfZs(long j) {
        return this.f12348qkFVOXoB + ((j * 1000000) / ((long) this.f12342RSAaYb.f11865RSAaYb));
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public int mo10892fZsNJMl(ExtractorInput extractorInput, PositionHolder positionHolder) throws Throwable {
        m12526jtfZsNJMlC();
        int iM12538xm = m12538xm(extractorInput);
        if (iM12538xm == -1 && (this.f12358zyhKqkFVOX instanceof IndexSeeker)) {
            long jM12530DjtfZs = m12530DjtfZs(this.f12354zyhKq);
            if (this.f12358zyhKqkFVOX.mo11026qkFVOXoB() != jM12530DjtfZs) {
                ((IndexSeeker) this.f12358zyhKqkFVOX).m12518ixm(jM12530DjtfZs);
                this.f12351puWeUzyhK.mo9269lCixm(this.f12358zyhKqkFVOX);
            }
        }
        return iM12538xm;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public /* synthetic */ List mo10893lCixm() {
        return AbstractC1598ixm.m22654zyhKqkFVOX(this);
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final boolean m12531lCixm(ExtractorInput extractorInput) {
        Seeker seeker = this.f12358zyhKqkFVOX;
        if (seeker != null) {
            long jMo12515RSAaYb = seeker.mo12515RSAaYb();
            if (jMo12515RSAaYb != -1 && extractorInput.mo12093jtfZsNJMlC() > jMo12515RSAaYb - 4) {
                return true;
            }
        }
        try {
            return !extractorInput.mo12097oBRSAaY(this.f12350ixm.m8269oBRSAaY(), 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final Seeker m12532RSAaYbLdHgwGP(ExtractorInput extractorInput, boolean z) {
        extractorInput.mo12092zyhKq(this.f12350ixm.m8269oBRSAaY(), 0, 4);
        this.f12350ixm.m8246x6428a58a(0);
        this.f12342RSAaYb.m12181zyhKqkFVOX(this.f12350ixm.m8268zyhKqkFVOX());
        return new ConstantBitrateSeeker(extractorInput.getLength(), extractorInput.getPosition(), this.f12342RSAaYb, z);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public void m12533qkFVOXoB() {
        this.f12357OXoBRSAaYbL = true;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final Seeker m12534ixm(ExtractorInput extractorInput) {
        int i;
        int i2;
        ParsableByteArray parsableByteArray = new ParsableByteArray(this.f12342RSAaYb.f11866ixm);
        extractorInput.mo12092zyhKq(parsableByteArray.m8269oBRSAaY(), 0, this.f12342RSAaYb.f11866ixm);
        MpegAudioUtil.Header header = this.f12342RSAaYb;
        int i3 = 21;
        if ((header.f11867zyhKqkFVOX & 1) != 0) {
            if (header.f11870oBRSAaY != 1) {
                i3 = 36;
            }
        } else if (header.f11870oBRSAaY == 1) {
            i3 = 13;
        }
        int iM12528zyhKqkFVOX = m12528zyhKqkFVOX(parsableByteArray, i3);
        if (iM12528zyhKqkFVOX != 1231971951) {
            if (iM12528zyhKqkFVOX == 1447187017) {
                VbriSeeker vbriSeekerM12539zyhKqkFVOX = VbriSeeker.m12539zyhKqkFVOX(extractorInput.getLength(), extractorInput.getPosition(), this.f12342RSAaYb, parsableByteArray);
                extractorInput.mo12091YbLdHgwGPDjtfZsN(this.f12342RSAaYb.f11866ixm);
                return vbriSeekerM12539zyhKqkFVOX;
            }
            if (iM12528zyhKqkFVOX != 1483304551) {
                extractorInput.mo12082fZsNJMl();
                return null;
            }
        }
        XingFrame xingFrameM12540EcrQTnpuWeUzy = XingFrame.m12540EcrQTnpuWeUzy(this.f12342RSAaYb, parsableByteArray);
        if (!this.f12359oBRSAaY.m12165zyhKqkFVOX() && (i = xingFrameM12540EcrQTnpuWeUzy.f12366RSAaYb) != -1 && (i2 = xingFrameM12540EcrQTnpuWeUzy.f12370oBRSAaY) != -1) {
            GaplessInfoHolder gaplessInfoHolder = this.f12359oBRSAaY;
            gaplessInfoHolder.f11839zyhKqkFVOX = i;
            gaplessInfoHolder.f11838EcrQTnpuWeUzy = i2;
        }
        long position = extractorInput.getPosition();
        if (extractorInput.getLength() != -1 && xingFrameM12540EcrQTnpuWeUzy.f12367ixm != -1 && extractorInput.getLength() != xingFrameM12540EcrQTnpuWeUzy.f12367ixm + position) {
            Log.m8168jtfZsNJMlC("Mp3Extractor", "Data size mismatch between stream (" + extractorInput.getLength() + ") and Xing frame (" + (xingFrameM12540EcrQTnpuWeUzy.f12367ixm + position) + "), using Xing value.");
        }
        extractorInput.mo12091YbLdHgwGPDjtfZsN(this.f12342RSAaYb.f11866ixm);
        return iM12528zyhKqkFVOX == 1483304551 ? XingSeeker.m12542zyhKqkFVOX(xingFrameM12540EcrQTnpuWeUzy, position) : m12536zyhKq(position, xingFrameM12540EcrQTnpuWeUzy, extractorInput.getLength());
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo10894ixm() {
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public void mo10895puWeUzyhK(ExtractorOutput extractorOutput) {
        this.f12351puWeUzyhK = extractorOutput;
        TrackOutput trackOutputMo9268RSAaYb = extractorOutput.mo9268RSAaYb(0, 1);
        this.f12345lCixm = trackOutputMo9268RSAaYb;
        this.f12343fZsNJMl = trackOutputMo9268RSAaYb;
        this.f12351puWeUzyhK.mo9270RSAaYbLdHgwGP();
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo10896zyhKqkFVOX(long j, long j2) {
        this.f12353YbLdHgwGPDjtfZsN = 0;
        this.f12348qkFVOXoB = -9223372036854775807L;
        this.f12354zyhKq = 0L;
        this.f12344EcrQTnpuWeU = 0;
        this.f12349ixm = j2;
        Seeker seeker = this.f12358zyhKqkFVOX;
        if (!(seeker instanceof IndexSeeker) || ((IndexSeeker) seeker).m12519zyhKqkFVOX(j2)) {
            return;
        }
        this.f12346DjtfZsNJMl = true;
        this.f12343fZsNJMl = this.f12356qkFVOXoBRSAaY;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final Seeker m12535YbLdHgwGPDjtfZsN(ExtractorInput extractorInput) {
        long jM12523EcrQTnpuWeU;
        long jMo12515RSAaYb;
        Seeker seekerM12534ixm = m12534ixm(extractorInput);
        MlltSeeker mlltSeekerM12525DjtfZsNJMl = m12525DjtfZsNJMl(this.f12341DjtfZs, extractorInput.getPosition());
        if (this.f12357OXoBRSAaYbL) {
            return new Seeker.UnseekableSeeker();
        }
        if ((this.f12352zyhKqkFVOX & 4) != 0) {
            if (mlltSeekerM12525DjtfZsNJMl != null) {
                jM12523EcrQTnpuWeU = mlltSeekerM12525DjtfZsNJMl.mo11026qkFVOXoB();
                jMo12515RSAaYb = mlltSeekerM12525DjtfZsNJMl.mo12515RSAaYb();
            } else if (seekerM12534ixm != null) {
                jM12523EcrQTnpuWeU = seekerM12534ixm.mo11026qkFVOXoB();
                jMo12515RSAaYb = seekerM12534ixm.mo12515RSAaYb();
            } else {
                jM12523EcrQTnpuWeU = m12523EcrQTnpuWeU(this.f12341DjtfZs);
                jMo12515RSAaYb = -1;
            }
            seekerM12534ixm = new IndexSeeker(jM12523EcrQTnpuWeU, extractorInput.getPosition(), jMo12515RSAaYb);
        } else if (mlltSeekerM12525DjtfZsNJMl != null) {
            seekerM12534ixm = mlltSeekerM12525DjtfZsNJMl;
        } else if (seekerM12534ixm == null) {
            seekerM12534ixm = null;
        }
        if (seekerM12534ixm == null || !(seekerM12534ixm.mo11322oBRSAaY() || (this.f12352zyhKqkFVOX & 1) == 0)) {
            return m12532RSAaYbLdHgwGP(extractorInput, (this.f12352zyhKqkFVOX & 2) != 0);
        }
        return seekerM12534ixm;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final Seeker m12536zyhKq(long j, XingFrame xingFrame, long j2) {
        long j3;
        long j4;
        long jM12541zyhKqkFVOX = xingFrame.m12541zyhKqkFVOX();
        if (jM12541zyhKqkFVOX == -9223372036854775807L) {
            return null;
        }
        long j5 = xingFrame.f12367ixm;
        if (j5 != -1) {
            long j6 = j + j5;
            j3 = j5 - ((long) xingFrame.f12368zyhKqkFVOX.f11866ixm);
            j4 = j6;
        } else {
            if (j2 == -1) {
                return null;
            }
            j3 = (j2 - j) - ((long) xingFrame.f12368zyhKqkFVOX.f11866ixm);
            j4 = j2;
        }
        long j7 = j3;
        RoundingMode roundingMode = RoundingMode.HALF_UP;
        return new ConstantBitrateSeeker(j4, j + ((long) xingFrame.f12368zyhKqkFVOX.f11866ixm), Q.m18592RSAaYb(Util.m8370RSAaYbLdHgwGPDjt(j7, 8000000L, jM12541zyhKqkFVOX, roundingMode)), Q.m18592RSAaYb(T3.m18895EcrQTnpuWeUzy(j7, xingFrame.f12365EcrQTnpuWeUzy, roundingMode)), false);
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final boolean m12537AaYbLdHgwGPDjtfZ(ExtractorInput extractorInput, boolean z) throws Throwable {
        int iMo12093jtfZsNJMlC;
        int i;
        int iM12171fZsNJMl;
        int i2 = z ? 32768 : 131072;
        extractorInput.mo12082fZsNJMl();
        if (extractorInput.getPosition() == 0) {
            Metadata metadataM12167zyhKqkFVOX = this.f12355jtfZsNJMlC.m12167zyhKqkFVOX(extractorInput, (this.f12352zyhKqkFVOX & 8) == 0 ? null : f12339xm);
            this.f12341DjtfZs = metadataM12167zyhKqkFVOX;
            if (metadataM12167zyhKqkFVOX != null) {
                this.f12359oBRSAaY.m12164ixm(metadataM12167zyhKqkFVOX);
            }
            iMo12093jtfZsNJMlC = (int) extractorInput.mo12093jtfZsNJMlC();
            if (!z) {
                extractorInput.mo12091YbLdHgwGPDjtfZsN(iMo12093jtfZsNJMlC);
            }
            i = 0;
        } else {
            iMo12093jtfZsNJMlC = 0;
            i = 0;
        }
        int i3 = i;
        int i4 = i3;
        while (true) {
            if (m12531lCixm(extractorInput)) {
                if (i3 > 0) {
                    break;
                }
                throw new EOFException();
            }
            this.f12350ixm.m8246x6428a58a(0);
            int iM8268zyhKqkFVOX = this.f12350ixm.m8268zyhKqkFVOX();
            if ((i == 0 || m12527OXoBRSAaYbL(iM8268zyhKqkFVOX, i)) && (iM12171fZsNJMl = MpegAudioUtil.m12171fZsNJMl(iM8268zyhKqkFVOX)) != -1) {
                i3++;
                if (i3 != 1) {
                    if (i3 == 4) {
                        break;
                    }
                } else {
                    this.f12342RSAaYb.m12181zyhKqkFVOX(iM8268zyhKqkFVOX);
                    i = iM8268zyhKqkFVOX;
                }
                extractorInput.mo12094qkFVOXoBRSAaY(iM12171fZsNJMl - 4);
            } else {
                int i5 = i4 + 1;
                if (i4 == i2) {
                    if (z) {
                        return false;
                    }
                    throw ParserException.m7662zyhKqkFVOX("Searched too many bytes.", null);
                }
                if (z) {
                    extractorInput.mo12082fZsNJMl();
                    extractorInput.mo12094qkFVOXoBRSAaY(iMo12093jtfZsNJMlC + i5);
                } else {
                    extractorInput.mo12091YbLdHgwGPDjtfZsN(1);
                }
                i3 = 0;
                i4 = i5;
                i = 0;
            }
        }
        if (z) {
            extractorInput.mo12091YbLdHgwGPDjtfZsN(iMo12093jtfZsNJMlC + i4);
        } else {
            extractorInput.mo12082fZsNJMl();
        }
        this.f12353YbLdHgwGPDjtfZsN = i;
        return true;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final int m12538xm(ExtractorInput extractorInput) throws Throwable {
        if (this.f12353YbLdHgwGPDjtfZsN == 0) {
            try {
                m12537AaYbLdHgwGPDjtfZ(extractorInput, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        if (this.f12358zyhKqkFVOX == null) {
            Seeker seekerM12535YbLdHgwGPDjtfZsN = m12535YbLdHgwGPDjtfZsN(extractorInput);
            this.f12358zyhKqkFVOX = seekerM12535YbLdHgwGPDjtfZsN;
            this.f12351puWeUzyhK.mo9269lCixm(seekerM12535YbLdHgwGPDjtfZsN);
            Format.Builder builderM7441RSAaYbLdHg = new Format.Builder().m7450AaYbLdH(this.f12342RSAaYb.f11864EcrQTnpuWeUzy).m7466zyhK(Buffer.SEGMENTING_THRESHOLD).m7449OXoBRS(this.f12342RSAaYb.f11870oBRSAaY).m7476oBRSAaYb(this.f12342RSAaYb.f11865RSAaYb).m7469ixm(this.f12359oBRSAaY.f11839zyhKqkFVOX).m7473Cixm(this.f12359oBRSAaY.f11838EcrQTnpuWeUzy).m7441RSAaYbLdHg((this.f12352zyhKqkFVOX & 8) != 0 ? null : this.f12341DjtfZs);
            if (this.f12358zyhKqkFVOX.mo12514DjtfZs() != -2147483647) {
                builderM7441RSAaYbLdHg.m7465YbLdHgw(this.f12358zyhKqkFVOX.mo12514DjtfZs());
            }
            this.f12343fZsNJMl.mo11108oBRSAaY(builderM7441RSAaYbLdHg.m7454eUzyhK());
            this.f12347RSAaYbLdHgwGP = extractorInput.getPosition();
        } else if (this.f12347RSAaYbLdHgwGP != 0) {
            long position = extractorInput.getPosition();
            long j = this.f12347RSAaYbLdHgwGP;
            if (position < j) {
                extractorInput.mo12091YbLdHgwGPDjtfZsN((int) (j - position));
            }
        }
        return m12524sNJMlCixm(extractorInput);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public boolean mo10897qkFVOXoBRSAaY(ExtractorInput extractorInput) {
        return m12537AaYbLdHgwGPDjtfZ(extractorInput, true);
    }

    public Mp3Extractor(int i) {
        this(i, -9223372036854775807L);
    }

    public Mp3Extractor(int i, long j) {
        this.f12352zyhKqkFVOX = (i & 2) != 0 ? i | 1 : i;
        this.f12340EcrQTnpuWeUzy = j;
        this.f12350ixm = new ParsableByteArray(10);
        this.f12342RSAaYb = new MpegAudioUtil.Header();
        this.f12359oBRSAaY = new GaplessInfoHolder();
        this.f12348qkFVOXoB = -9223372036854775807L;
        this.f12355jtfZsNJMlC = new Id3Peeker();
        DiscardingTrackOutput discardingTrackOutput = new DiscardingTrackOutput();
        this.f12356qkFVOXoBRSAaY = discardingTrackOutput;
        this.f12343fZsNJMl = discardingTrackOutput;
    }
}
