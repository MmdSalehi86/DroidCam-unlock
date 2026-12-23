package androidx.media3.extractor.mp4;

import android.net.Uri;
import androidx.media3.common.Format;
import androidx.media3.common.Metadata;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.container.NalUnitUtil;
import androidx.media3.extractor.Ac4Util;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.GaplessInfoHolder;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.SeekPoint;
import androidx.media3.extractor.SniffFailure;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.TrueHdSampleRechunker;
import androidx.media3.extractor.metadata.mp4.MotionPhotoMetadata;
import androidx.media3.extractor.mp4.Mp4Extractor;
import androidx.media3.extractor.mp4.Track;
import androidx.media3.extractor.text.SubtitleParser;
import androidx.media3.extractor.text.SubtitleTranscodingExtractorOutput;
import com.dev47apps.obsdroidcam.AbstractC1598ixm;
import com.dev47apps.obsdroidcam.InterfaceC1631oBRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class Mp4Extractor implements Extractor, SeekMap {

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final ExtractorsFactory f12482RSAaY = new ExtractorsFactory() { // from class: com.dev47apps.obsdroidcam.J8
        @Override // androidx.media3.extractor.ExtractorsFactory
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public final Extractor[] mo12102EcrQTnpuWeUzy() {
            return Mp4Extractor.m12664RSAaYbLdHgwGP();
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

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f12483EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public int f12484DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final ParsableByteArray f12485RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public TnpuWeUzyhK f12486fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public int f12487EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final List f12488lCixm;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public MotionPhotoMetadata f12489VOXoBRSAa;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public ExtractorOutput f12490lCixm;

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public long[][] f12491sNJMlCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public int f12492DjtfZsNJMl;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public ParsableByteArray f12493RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public long f12494qkFVOXoB;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public boolean f12495ixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final ParsableByteArray f12496ixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public int f12497EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final SefReader f12498puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final SubtitleParser.Factory f12499zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public int f12500YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public int f12501zyhKq;

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public int f12502AaYbLdHgwGPDjtfZ;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final ParsableByteArray f12503jtfZsNJMlC;

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public Mp4Track[] f12504xm;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final ArrayDeque f12505qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public int f12506OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public int f12507zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final ParsableByteArray f12508oBRSAaY;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public long f12509hKqkFVOX;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    public static final class Mp4Track {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final TrackSampleTable f12510EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final TrueHdSampleRechunker f12511RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final TrackOutput f12512ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Track f12513zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f12514oBRSAaY;

        public Mp4Track(Track track, TrackSampleTable trackSampleTable, TrackOutput trackOutput) {
            this.f12513zyhKqkFVOX = track;
            this.f12510EcrQTnpuWeUzy = trackSampleTable;
            this.f12512ixm = trackOutput;
            this.f12511RSAaYb = "audio/true-hd".equals(track.f12537jtfZsNJMlC.f7273zyhKq) ? new TrueHdSampleRechunker() : null;
        }
    }

    @Deprecated
    public Mp4Extractor() {
        this(SubtitleParser.Factory.f12666zyhKqkFVOX, 16);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static int m12659EcrQTnpuWeU(int i) {
        if (i != 1751476579) {
            return i != 1903435808 ? 0 : 1;
        }
        return 2;
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public static boolean m12660EcrQTnpuWeU(int i) {
        return i == 1836019574 || i == 1953653099 || i == 1835297121 || i == 1835626086 || i == 1937007212 || i == 1701082227 || i == 1835365473;
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static int m12661VOXoBRSAa(ParsableByteArray parsableByteArray) {
        parsableByteArray.m8246x6428a58a(8);
        int iM12659EcrQTnpuWeU = m12659EcrQTnpuWeU(parsableByteArray.m8268zyhKqkFVOX());
        if (iM12659EcrQTnpuWeU != 0) {
            return iM12659EcrQTnpuWeU;
        }
        parsableByteArray.m8261ixm(4);
        while (parsableByteArray.m8258zyhKqkFVOX() > 0) {
            int iM12659EcrQTnpuWeU2 = m12659EcrQTnpuWeU(parsableByteArray.m8268zyhKqkFVOX());
            if (iM12659EcrQTnpuWeU2 != 0) {
                return iM12659EcrQTnpuWeU2;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static int m12662lCixm(TrackSampleTable trackSampleTable, long j) {
        int iM12712zyhKqkFVOX = trackSampleTable.m12712zyhKqkFVOX(j);
        return iM12712zyhKqkFVOX == -1 ? trackSampleTable.m12711EcrQTnpuWeUzy(j) : iM12712zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public static long m12663sNJMlCixm(TrackSampleTable trackSampleTable, long j, long j2) {
        int iM12662lCixm = m12662lCixm(trackSampleTable, j);
        return iM12662lCixm == -1 ? j2 : Math.min(trackSampleTable.f12565ixm[iM12662lCixm], j2);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public static /* synthetic */ Extractor[] m12664RSAaYbLdHgwGP() {
        return new Extractor[]{new Mp4Extractor(SubtitleParser.Factory.f12666zyhKqkFVOX, 16)};
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public static boolean m12665Cixm(int i) {
        return i == 1835296868 || i == 1836476516 || i == 1751411826 || i == 1937011556 || i == 1937011827 || i == 1937011571 || i == 1668576371 || i == 1701606260 || i == 1937011555 || i == 1937011578 || i == 1937013298 || i == 1937007471 || i == 1668232756 || i == 1953196132 || i == 1718909296 || i == 1969517665 || i == 1801812339 || i == 1768715124;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public static /* synthetic */ Track m12666zyhKq(Track track) {
        return track;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public static long[][] m12667zyhKqkFVOX(Mp4Track[] mp4TrackArr) {
        long[][] jArr = new long[mp4TrackArr.length][];
        int[] iArr = new int[mp4TrackArr.length];
        long[] jArr2 = new long[mp4TrackArr.length];
        boolean[] zArr = new boolean[mp4TrackArr.length];
        for (int i = 0; i < mp4TrackArr.length; i++) {
            jArr[i] = new long[mp4TrackArr[i].f12510EcrQTnpuWeUzy.f12563EcrQTnpuWeUzy];
            jArr2[i] = mp4TrackArr[i].f12510EcrQTnpuWeUzy.f12568jtfZsNJMlC[0];
        }
        long j = 0;
        int i2 = 0;
        while (i2 < mp4TrackArr.length) {
            long j2 = Long.MAX_VALUE;
            int i3 = -1;
            for (int i4 = 0; i4 < mp4TrackArr.length; i4++) {
                if (!zArr[i4]) {
                    long j3 = jArr2[i4];
                    if (j3 <= j2) {
                        i3 = i4;
                        j2 = j3;
                    }
                }
            }
            int i5 = iArr[i3];
            long[] jArr3 = jArr[i3];
            jArr3[i5] = j;
            TrackSampleTable trackSampleTable = mp4TrackArr[i3].f12510EcrQTnpuWeUzy;
            j += (long) trackSampleTable.f12564RSAaYb[i5];
            int i6 = i5 + 1;
            iArr[i3] = i6;
            if (i6 < jArr3.length) {
                jArr2[i3] = trackSampleTable.f12568jtfZsNJMlC[i6];
            } else {
                zArr[i3] = true;
                i2++;
            }
        }
        return jArr;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public /* synthetic */ Extractor mo10891EcrQTnpuWeUzy() {
        return AbstractC1598ixm.m22653EcrQTnpuWeUzy(this);
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final int m12668lCixm(ExtractorInput extractorInput, PositionHolder positionHolder) throws ParserException {
        int i;
        long position = extractorInput.getPosition();
        if (this.f12487EcrQTnpuWeU == -1) {
            int iM12678xm = m12678xm(position);
            this.f12487EcrQTnpuWeU = iM12678xm;
            if (iM12678xm == -1) {
                return -1;
            }
        }
        Mp4Track mp4Track = this.f12504xm[this.f12487EcrQTnpuWeU];
        TrackOutput trackOutput = mp4Track.f12512ixm;
        int i2 = mp4Track.f12514oBRSAaY;
        TrackSampleTable trackSampleTable = mp4Track.f12510EcrQTnpuWeUzy;
        long j = trackSampleTable.f12565ixm[i2];
        int i3 = trackSampleTable.f12564RSAaYb[i2];
        TrueHdSampleRechunker trueHdSampleRechunker = mp4Track.f12511RSAaYb;
        long j2 = (j - position) + ((long) this.f12507zyhKqkFVOX);
        if (j2 < 0 || j2 >= 262144) {
            positionHolder.f11871zyhKqkFVOX = j;
            return 1;
        }
        if (mp4Track.f12513zyhKqkFVOX.f12538qkFVOXoBRSAaY == 1) {
            j2 += 8;
            i3 -= 8;
        }
        extractorInput.mo12091YbLdHgwGPDjtfZsN((int) j2);
        Track track = mp4Track.f12513zyhKqkFVOX;
        if (track.f12531fZsNJMl == 0) {
            if ("audio/ac4".equals(track.f12537jtfZsNJMlC.f7273zyhKq)) {
                if (this.f12506OXoBRSAaYbL == 0) {
                    Ac4Util.m12029zyhKqkFVOX(i3, this.f12508oBRSAaY);
                    trackOutput.mo11070RSAaYb(this.f12508oBRSAaY, 7);
                    this.f12506OXoBRSAaYbL += 7;
                }
                i3 += 7;
            } else if (trueHdSampleRechunker != null) {
                trueHdSampleRechunker.m12196RSAaYb(extractorInput);
            }
            while (true) {
                int i4 = this.f12506OXoBRSAaYbL;
                if (i4 >= i3) {
                    break;
                }
                int iMo11067EcrQTnpuWeUzy = trackOutput.mo11067EcrQTnpuWeUzy(extractorInput, i3 - i4, false);
                this.f12507zyhKqkFVOX += iMo11067EcrQTnpuWeUzy;
                this.f12506OXoBRSAaYbL += iMo11067EcrQTnpuWeUzy;
                this.f12492DjtfZsNJMl -= iMo11067EcrQTnpuWeUzy;
            }
        } else {
            byte[] bArrM8269oBRSAaY = this.f12485RSAaYb.m8269oBRSAaY();
            bArrM8269oBRSAaY[0] = 0;
            bArrM8269oBRSAaY[1] = 0;
            bArrM8269oBRSAaY[2] = 0;
            int i5 = mp4Track.f12513zyhKqkFVOX.f12531fZsNJMl;
            int i6 = 4 - i5;
            while (this.f12506OXoBRSAaYbL < i3) {
                int i7 = this.f12492DjtfZsNJMl;
                if (i7 == 0) {
                    extractorInput.readFully(bArrM8269oBRSAaY, i6, i5);
                    this.f12507zyhKqkFVOX += i5;
                    this.f12485RSAaYb.m8246x6428a58a(0);
                    int iM8268zyhKqkFVOX = this.f12485RSAaYb.m8268zyhKqkFVOX();
                    if (iM8268zyhKqkFVOX < 0) {
                        throw ParserException.m7662zyhKqkFVOX("Invalid NAL length", null);
                    }
                    this.f12492DjtfZsNJMl = iM8268zyhKqkFVOX;
                    this.f12496ixm.m8246x6428a58a(0);
                    trackOutput.mo11070RSAaYb(this.f12496ixm, 4);
                    this.f12506OXoBRSAaYbL += 4;
                    i3 += i6;
                } else {
                    int iMo11067EcrQTnpuWeUzy2 = trackOutput.mo11067EcrQTnpuWeUzy(extractorInput, i7, false);
                    this.f12507zyhKqkFVOX += iMo11067EcrQTnpuWeUzy2;
                    this.f12506OXoBRSAaYbL += iMo11067EcrQTnpuWeUzy2;
                    this.f12492DjtfZsNJMl -= iMo11067EcrQTnpuWeUzy2;
                }
            }
        }
        int i8 = i3;
        TrackSampleTable trackSampleTable2 = mp4Track.f12510EcrQTnpuWeUzy;
        long j3 = trackSampleTable2.f12568jtfZsNJMlC[i2];
        int i9 = trackSampleTable2.f12569qkFVOXoBRSAaY[i2];
        if (trueHdSampleRechunker != null) {
            i = 0;
            trueHdSampleRechunker.m12197ixm(trackOutput, j3, i9, i8, 0, null);
            if (i2 + 1 == mp4Track.f12510EcrQTnpuWeUzy.f12563EcrQTnpuWeUzy) {
                trueHdSampleRechunker.m12198zyhKqkFVOX(trackOutput, null);
            }
        } else {
            i = 0;
            trackOutput.mo9274jtfZsNJMlC(j3, i9, i8, 0, null);
        }
        mp4Track.f12514oBRSAaY++;
        this.f12487EcrQTnpuWeU = -1;
        this.f12507zyhKqkFVOX = i;
        this.f12506OXoBRSAaYbL = i;
        this.f12492DjtfZsNJMl = i;
        return i;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public int mo10892fZsNJMl(ExtractorInput extractorInput, PositionHolder positionHolder) {
        while (true) {
            int i = this.f12500YbLdHgwGPDjtfZsN;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        return m12668lCixm(extractorInput, positionHolder);
                    }
                    if (i == 3) {
                        return m12672ZsNJMlCixm(extractorInput, positionHolder);
                    }
                    throw new IllegalStateException();
                }
                if (m12671zyhKqkFVO(extractorInput, positionHolder)) {
                    return 1;
                }
            } else if (!m12680jtfZsNJMlC(extractorInput)) {
                return -1;
            }
        }
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final void m12669RSAaY(Atom.ContainerAtom containerAtom) {
        Metadata metadata;
        int i;
        int i2;
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        boolean z = this.f12497EcrQTnpuWeUz == 1;
        GaplessInfoHolder gaplessInfoHolder = new GaplessInfoHolder();
        Atom.LeafAtom leafAtomM12549qkFVOXoBRSAaY = containerAtom.m12549qkFVOXoBRSAaY(1969517665);
        if (leafAtomM12549qkFVOXoBRSAaY != null) {
            Metadata metadataM12572LdHgwGPDjtfZsNJM = AtomParsers.m12572LdHgwGPDjtfZsNJM(leafAtomM12549qkFVOXoBRSAaY);
            gaplessInfoHolder.m12164ixm(metadataM12572LdHgwGPDjtfZsNJM);
            metadata = metadataM12572LdHgwGPDjtfZsNJM;
        } else {
            metadata = null;
        }
        Atom.ContainerAtom containerAtomM12548jtfZsNJMlC = containerAtom.m12548jtfZsNJMlC(1835365473);
        Metadata metadataM12556EcrQTnpuWeU = containerAtomM12548jtfZsNJMlC != null ? AtomParsers.m12556EcrQTnpuWeU(containerAtomM12548jtfZsNJMlC) : null;
        Metadata metadata2 = new Metadata(AtomParsers.m12578OXoBRSAaYbL(((Atom.LeafAtom) Assertions.m8066oBRSAaY(containerAtom.m12549qkFVOXoBRSAaY(1836476516))).f12382EcrQTnpuWeUzy));
        int i4 = 0;
        int i5 = 0;
        long j = -9223372036854775807L;
        int size = -1;
        for (List listM12559RSAaY = AtomParsers.m12559RSAaY(containerAtom, gaplessInfoHolder, -9223372036854775807L, null, (this.f12483EcrQTnpuWeUzy & 1) != 0, z, new InterfaceC1631oBRSAaYbLdHgw() { // from class: com.dev47apps.obsdroidcam.I8
            @Override // com.dev47apps.obsdroidcam.InterfaceC1631oBRSAaYbLdHgw
            public final Object apply(Object obj) {
                return Mp4Extractor.m12666zyhKq((Track) obj);
            }
        }); i4 < listM12559RSAaY.size(); listM12559RSAaY = listM12559RSAaY) {
            TrackSampleTable trackSampleTable = (TrackSampleTable) listM12559RSAaY.get(i4);
            if (trackSampleTable.f12563EcrQTnpuWeUzy == 0) {
                i = i3;
            } else {
                Track track = trackSampleTable.f12567zyhKqkFVOX;
                long j2 = j;
                long j3 = track.f12539oBRSAaY;
                if (j3 == -9223372036854775807L) {
                    j3 = trackSampleTable.f12566puWeUzyhK;
                }
                int i6 = i3;
                long jMax = Math.max(j2, j3);
                i = i6;
                int i7 = i5 + 1;
                Mp4Track mp4Track = new Mp4Track(track, trackSampleTable, this.f12490lCixm.mo9268RSAaYb(i5, track.f12529EcrQTnpuWeUzy));
                int i8 = "audio/true-hd".equals(track.f12537jtfZsNJMlC.f7273zyhKq) ? trackSampleTable.f12570oBRSAaY * 16 : trackSampleTable.f12570oBRSAaY + 30;
                Format.Builder builderM7402zyhKqkFVOX = track.f12537jtfZsNJMlC.m7402zyhKqkFVOX();
                builderM7402zyhKqkFVOX.m7466zyhK(i8);
                if (track.f12529EcrQTnpuWeUzy == 2) {
                    if ((this.f12483EcrQTnpuWeUzy & 8) != 0) {
                        builderM7402zyhKqkFVOX.m7477jtfZsNJMl(track.f12537jtfZsNJMlC.f7275jtfZsNJMlC | (size == -1 ? 1 : 2));
                    }
                    if (j3 > 0 && (i2 = trackSampleTable.f12563EcrQTnpuWeUzy) > 0) {
                        builderM7402zyhKqkFVOX.m7452LdHgwGPDjtfZ(i2 / (j3 / 1000000.0f));
                    }
                }
                MetadataUtil.m12655YbLdHgwGPDjtfZsN(track.f12529EcrQTnpuWeUzy, gaplessInfoHolder, builderM7402zyhKqkFVOX);
                int i9 = track.f12529EcrQTnpuWeUzy;
                Metadata[] metadataArr = new Metadata[3];
                metadataArr[i] = this.f12488lCixm.isEmpty() ? null : new Metadata(this.f12488lCixm);
                metadataArr[1] = metadata;
                metadataArr[2] = metadata2;
                MetadataUtil.m12648DjtfZs(i9, metadataM12556EcrQTnpuWeU, builderM7402zyhKqkFVOX, metadataArr);
                mp4Track.f12512ixm.mo11108oBRSAaY(builderM7402zyhKqkFVOX.m7454eUzyhK());
                if (track.f12529EcrQTnpuWeUzy == 2 && size == -1) {
                    size = arrayList.size();
                }
                arrayList.add(mp4Track);
                i5 = i7;
                j = jMax;
            }
            i4++;
            i3 = i;
        }
        this.f12502AaYbLdHgwGPDjtfZ = size;
        this.f12509hKqkFVOX = j;
        Mp4Track[] mp4TrackArr = (Mp4Track[]) arrayList.toArray(new Mp4Track[i3]);
        this.f12504xm = mp4TrackArr;
        this.f12491sNJMlCixm = m12667zyhKqkFVOX(mp4TrackArr);
        this.f12490lCixm.mo9270RSAaYbLdHgwGP();
        this.f12490lCixm.mo9269lCixm(this);
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final void m12670XoBRSAaYbLdHgw(Mp4Track mp4Track, long j) {
        TrackSampleTable trackSampleTable = mp4Track.f12510EcrQTnpuWeUzy;
        int iM12712zyhKqkFVOX = trackSampleTable.m12712zyhKqkFVOX(j);
        if (iM12712zyhKqkFVOX == -1) {
            iM12712zyhKqkFVOX = trackSampleTable.m12711EcrQTnpuWeUzy(j);
        }
        mp4Track.f12514oBRSAaY = iM12712zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final boolean m12671zyhKqkFVO(ExtractorInput extractorInput, PositionHolder positionHolder) {
        boolean z;
        long j = this.f12494qkFVOXoB - ((long) this.f12501zyhKq);
        long position = extractorInput.getPosition() + j;
        ParsableByteArray parsableByteArray = this.f12493RSAaYbLdHgwGP;
        if (parsableByteArray == null) {
            if (!this.f12495ixm && this.f12484DjtfZs == 1835295092) {
                this.f12497EcrQTnpuWeUz = 1;
            }
            if (j < 262144) {
                extractorInput.mo12091YbLdHgwGPDjtfZsN((int) j);
            } else {
                positionHolder.f11871zyhKqkFVOX = extractorInput.getPosition() + j;
                z = true;
            }
            m12681hKqkFVOX(position);
            return (z || this.f12500YbLdHgwGPDjtfZsN == 2) ? false : true;
        }
        extractorInput.readFully(parsableByteArray.m8269oBRSAaY(), this.f12501zyhKq, (int) j);
        if (this.f12484DjtfZs == 1718909296) {
            this.f12495ixm = true;
            this.f12497EcrQTnpuWeUz = m12661VOXoBRSAa(parsableByteArray);
        } else if (!this.f12505qkFVOXoBRSAaY.isEmpty()) {
            ((Atom.ContainerAtom) this.f12505qkFVOXoBRSAaY.peek()).m12550oBRSAaY(new Atom.LeafAtom(this.f12484DjtfZs, parsableByteArray));
        }
        z = false;
        m12681hKqkFVOX(position);
        if (z) {
        }
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final int m12672ZsNJMlCixm(ExtractorInput extractorInput, PositionHolder positionHolder) throws ParserException {
        int iM12692ixm = this.f12498puWeUzyhK.m12692ixm(extractorInput, positionHolder, this.f12488lCixm);
        if (iM12692ixm == 1 && positionHolder.f11871zyhKqkFVOX == 0) {
            m12679OXoBRSAaYbL();
        }
        return iM12692ixm;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0062  */
    /* JADX WARN: Code duplicated, block: B:30:0x0068  */
    /* JADX WARN: Code duplicated, block: B:32:0x006c  */
    /* JADX WARN: Code duplicated, block: B:34:0x0078  */
    /* JADX WARN: Code duplicated, block: B:39:0x0089  */
    /* JADX WARN: Code duplicated, block: B:41:0x008f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0080 A[EDGE_INSN: B:43:0x0080->B:37:0x0080 BREAK  A[LOOP:0: B:28:0x0063->B:36:0x007d], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x007d A[SYNTHETIC] */
    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public SeekMap.SeekPoints m12673DjtfZsNJMl(long j, int i) {
        long j2;
        long j3;
        long jM12663sNJMlCixm;
        long j4;
        int i2;
        Mp4Track[] mp4TrackArr;
        TrackSampleTable trackSampleTable;
        int iM12711EcrQTnpuWeUzy;
        Mp4Track[] mp4TrackArr2 = this.f12504xm;
        if (mp4TrackArr2.length == 0) {
            return new SeekMap.SeekPoints(SeekPoint.f11876ixm);
        }
        int i3 = i != -1 ? i : this.f12502AaYbLdHgwGPDjtfZ;
        if (i3 != -1) {
            TrackSampleTable trackSampleTable2 = mp4TrackArr2[i3].f12510EcrQTnpuWeUzy;
            int iM12662lCixm = m12662lCixm(trackSampleTable2, j);
            if (iM12662lCixm == -1) {
                return new SeekMap.SeekPoints(SeekPoint.f11876ixm);
            }
            j3 = trackSampleTable2.f12568jtfZsNJMlC[iM12662lCixm];
            j2 = trackSampleTable2.f12565ixm[iM12662lCixm];
            if (j3 < j && iM12662lCixm < trackSampleTable2.f12563EcrQTnpuWeUzy - 1 && (iM12711EcrQTnpuWeUzy = trackSampleTable2.m12711EcrQTnpuWeUzy(j)) != -1 && iM12711EcrQTnpuWeUzy != iM12662lCixm) {
                j4 = trackSampleTable2.f12568jtfZsNJMlC[iM12711EcrQTnpuWeUzy];
                jM12663sNJMlCixm = trackSampleTable2.f12565ixm[iM12711EcrQTnpuWeUzy];
            }
            if (i == -1) {
                i2 = 0;
                while (true) {
                    mp4TrackArr = this.f12504xm;
                    if (i2 < mp4TrackArr.length) {
                        break;
                    }
                    if (i2 != this.f12502AaYbLdHgwGPDjtfZ) {
                        trackSampleTable = mp4TrackArr[i2].f12510EcrQTnpuWeUzy;
                        long jM12663sNJMlCixm2 = m12663sNJMlCixm(trackSampleTable, j3, j2);
                        if (j4 != -9223372036854775807L) {
                            jM12663sNJMlCixm = m12663sNJMlCixm(trackSampleTable, j4, jM12663sNJMlCixm);
                        }
                        j2 = jM12663sNJMlCixm2;
                    }
                    i2++;
                }
            }
            SeekPoint seekPoint = new SeekPoint(j3, j2);
            return j4 == -9223372036854775807L ? new SeekMap.SeekPoints(seekPoint) : new SeekMap.SeekPoints(seekPoint, new SeekPoint(j4, jM12663sNJMlCixm));
        }
        j2 = Long.MAX_VALUE;
        j3 = j;
        jM12663sNJMlCixm = -1;
        j4 = -9223372036854775807L;
        if (i == -1) {
            i2 = 0;
            while (true) {
                mp4TrackArr = this.f12504xm;
                if (i2 < mp4TrackArr.length) {
                    break;
                    break;
                }
                if (i2 != this.f12502AaYbLdHgwGPDjtfZ) {
                    trackSampleTable = mp4TrackArr[i2].f12510EcrQTnpuWeUzy;
                    long jM12663sNJMlCixm3 = m12663sNJMlCixm(trackSampleTable, j3, j2);
                    if (j4 != -9223372036854775807L) {
                        jM12663sNJMlCixm = m12663sNJMlCixm(trackSampleTable, j4, jM12663sNJMlCixm);
                    }
                    j2 = jM12663sNJMlCixm3;
                }
                i2++;
            }
        }
        SeekPoint seekPoint2 = new SeekPoint(j3, j2);
        if (j4 == -9223372036854775807L) {
        }
    }

    @Override // androidx.media3.extractor.SeekMap
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public long mo11026qkFVOXoB() {
        return this.f12509hKqkFVOX;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public TnpuWeUzyhK mo10893lCixm() {
        return this.f12486fZsNJMl;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo10894ixm() {
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final void m12675EcrQTnpuWeUz() {
        if (this.f12497EcrQTnpuWeUz != 2 || (this.f12483EcrQTnpuWeUzy & 2) == 0) {
            return;
        }
        this.f12490lCixm.mo9268RSAaYb(0, 4).mo11108oBRSAaY(new Format.Builder().m7441RSAaYbLdHg(this.f12489VOXoBRSAa == null ? null : new Metadata(this.f12489VOXoBRSAa)).m7454eUzyhK());
        this.f12490lCixm.mo9270RSAaYbLdHgwGP();
        this.f12490lCixm.mo9269lCixm(new SeekMap.Unseekable(-9223372036854775807L));
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public void mo10895puWeUzyhK(ExtractorOutput extractorOutput) {
        if ((this.f12483EcrQTnpuWeUzy & 16) == 0) {
            extractorOutput = new SubtitleTranscodingExtractorOutput(extractorOutput, this.f12499zyhKqkFVOX);
        }
        this.f12490lCixm = extractorOutput;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo10896zyhKqkFVOX(long j, long j2) {
        this.f12505qkFVOXoBRSAaY.clear();
        this.f12501zyhKq = 0;
        this.f12487EcrQTnpuWeU = -1;
        this.f12507zyhKqkFVOX = 0;
        this.f12506OXoBRSAaYbL = 0;
        this.f12492DjtfZsNJMl = 0;
        if (j == 0) {
            if (this.f12500YbLdHgwGPDjtfZsN != 3) {
                m12679OXoBRSAaYbL();
                return;
            } else {
                this.f12498puWeUzyhK.m12694qkFVOXoBRSAaY();
                this.f12488lCixm.clear();
                return;
            }
        }
        for (Mp4Track mp4Track : this.f12504xm) {
            m12670XoBRSAaYbLdHgw(mp4Track, j2);
            TrueHdSampleRechunker trueHdSampleRechunker = mp4Track.f12511RSAaYb;
            if (trueHdSampleRechunker != null) {
                trueHdSampleRechunker.m12195EcrQTnpuWeUzy();
            }
        }
    }

    @Override // androidx.media3.extractor.SeekMap
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public SeekMap.SeekPoints mo11321YbLdHgwGPDjtfZsN(long j) {
        return m12673DjtfZsNJMl(j, -1);
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final void m12676LdHgwGPDjtfZsNJM(long j) {
        if (this.f12484DjtfZs == 1836086884) {
            int i = this.f12501zyhKq;
            this.f12489VOXoBRSAa = new MotionPhotoMetadata(0L, j, -9223372036854775807L, j + ((long) i), this.f12494qkFVOXoB - ((long) i));
        }
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final void m12677AaYbLdHgwGPDjtfZ(ExtractorInput extractorInput) {
        this.f12508oBRSAaY.m8251sNJMlCixm(8);
        extractorInput.mo12092zyhKq(this.f12508oBRSAaY.m8269oBRSAaY(), 0, 8);
        AtomParsers.m12575jtfZsNJMlC(this.f12508oBRSAaY);
        extractorInput.mo12091YbLdHgwGPDjtfZsN(this.f12508oBRSAaY.m8264jtfZsNJMlC());
        extractorInput.mo12082fZsNJMl();
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final int m12678xm(long j) {
        int i = -1;
        int i2 = -1;
        int i3 = 0;
        long j2 = Long.MAX_VALUE;
        boolean z = true;
        long j3 = Long.MAX_VALUE;
        boolean z2 = true;
        long j4 = Long.MAX_VALUE;
        while (true) {
            Mp4Track[] mp4TrackArr = this.f12504xm;
            if (i3 >= mp4TrackArr.length) {
                break;
            }
            Mp4Track mp4Track = mp4TrackArr[i3];
            int i4 = mp4Track.f12514oBRSAaY;
            TrackSampleTable trackSampleTable = mp4Track.f12510EcrQTnpuWeUzy;
            if (i4 != trackSampleTable.f12563EcrQTnpuWeUzy) {
                long j5 = trackSampleTable.f12565ixm[i4];
                long j6 = ((long[][]) Util.m8338lCixm(this.f12491sNJMlCixm))[i3][i4];
                long j7 = j5 - j;
                boolean z3 = j7 < 0 || j7 >= 262144;
                if ((!z3 && z2) || (z3 == z2 && j7 < j4)) {
                    z2 = z3;
                    j3 = j6;
                    i2 = i3;
                    j4 = j7;
                }
                if (j6 < j2) {
                    z = z3;
                    j2 = j6;
                    i = i3;
                }
            }
            i3++;
        }
        return (j2 == Long.MAX_VALUE || !z || j3 < j2 + 10485760) ? i2 : i;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public boolean mo10897qkFVOXoBRSAaY(ExtractorInput extractorInput) {
        SniffFailure sniffFailureM12699RSAaYb = Sniffer.m12699RSAaYb(extractorInput, (this.f12483EcrQTnpuWeUzy & 2) != 0);
        this.f12486fZsNJMl = sniffFailureM12699RSAaYb != null ? TnpuWeUzyhK.m22172hKqkFVOX(sniffFailureM12699RSAaYb) : TnpuWeUzyhK.m22168AaYbLdHgwGPDjtfZ();
        return sniffFailureM12699RSAaYb == null;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final void m12679OXoBRSAaYbL() {
        this.f12500YbLdHgwGPDjtfZsN = 0;
        this.f12501zyhKq = 0;
    }

    @Override // androidx.media3.extractor.SeekMap
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public boolean mo11322oBRSAaY() {
        return true;
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final boolean m12680jtfZsNJMlC(ExtractorInput extractorInput) throws ParserException {
        Atom.ContainerAtom containerAtom;
        if (this.f12501zyhKq == 0) {
            if (!extractorInput.mo12088ixm(this.f12503jtfZsNJMlC.m8269oBRSAaY(), 0, 8, true)) {
                m12675EcrQTnpuWeUz();
                return false;
            }
            this.f12501zyhKq = 8;
            this.f12503jtfZsNJMlC.m8246x6428a58a(0);
            this.f12494qkFVOXoB = this.f12503jtfZsNJMlC.m8239XoBRSAaYbLdHgw();
            this.f12484DjtfZs = this.f12503jtfZsNJMlC.m8268zyhKqkFVOX();
        }
        long j = this.f12494qkFVOXoB;
        if (j == 1) {
            extractorInput.readFully(this.f12503jtfZsNJMlC.m8269oBRSAaY(), 8, 8);
            this.f12501zyhKq += 8;
            this.f12494qkFVOXoB = this.f12503jtfZsNJMlC.m8256YbLdHgw();
        } else if (j == 0) {
            long length = extractorInput.getLength();
            if (length == -1 && (containerAtom = (Atom.ContainerAtom) this.f12505qkFVOXoBRSAaY.peek()) != null) {
                length = containerAtom.f12379EcrQTnpuWeUzy;
            }
            if (length != -1) {
                this.f12494qkFVOXoB = (length - extractorInput.getPosition()) + ((long) this.f12501zyhKq);
            }
        }
        if (this.f12494qkFVOXoB < this.f12501zyhKq) {
            throw ParserException.m7661ixm("Atom size less than header length (unsupported).");
        }
        if (m12660EcrQTnpuWeU(this.f12484DjtfZs)) {
            long position = extractorInput.getPosition();
            long j2 = this.f12494qkFVOXoB;
            int i = this.f12501zyhKq;
            long j3 = (position + j2) - ((long) i);
            if (j2 != i && this.f12484DjtfZs == 1835365473) {
                m12677AaYbLdHgwGPDjtfZ(extractorInput);
            }
            this.f12505qkFVOXoBRSAaY.push(new Atom.ContainerAtom(this.f12484DjtfZs, j3));
            if (this.f12494qkFVOXoB == this.f12501zyhKq) {
                m12681hKqkFVOX(j3);
            } else {
                m12679OXoBRSAaYbL();
            }
        } else if (m12665Cixm(this.f12484DjtfZs)) {
            Assertions.m8065qkFVOXoBRSAaY(this.f12501zyhKq == 8);
            Assertions.m8065qkFVOXoBRSAaY(this.f12494qkFVOXoB <= 2147483647L);
            ParsableByteArray parsableByteArray = new ParsableByteArray((int) this.f12494qkFVOXoB);
            System.arraycopy(this.f12503jtfZsNJMlC.m8269oBRSAaY(), 0, parsableByteArray.m8269oBRSAaY(), 0, 8);
            this.f12493RSAaYbLdHgwGP = parsableByteArray;
            this.f12500YbLdHgwGPDjtfZsN = 1;
        } else {
            m12676LdHgwGPDjtfZsNJM(extractorInput.getPosition() - ((long) this.f12501zyhKq));
            this.f12493RSAaYbLdHgwGP = null;
            this.f12500YbLdHgwGPDjtfZsN = 1;
        }
        return true;
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final void m12681hKqkFVOX(long j) {
        while (!this.f12505qkFVOXoBRSAaY.isEmpty() && ((Atom.ContainerAtom) this.f12505qkFVOXoBRSAaY.peek()).f12379EcrQTnpuWeUzy == j) {
            Atom.ContainerAtom containerAtom = (Atom.ContainerAtom) this.f12505qkFVOXoBRSAaY.pop();
            if (containerAtom.f12378zyhKqkFVOX == 1836019574) {
                m12669RSAaY(containerAtom);
                this.f12505qkFVOXoBRSAaY.clear();
                this.f12500YbLdHgwGPDjtfZsN = 2;
            } else if (!this.f12505qkFVOXoBRSAaY.isEmpty()) {
                ((Atom.ContainerAtom) this.f12505qkFVOXoBRSAaY.peek()).m12547RSAaYb(containerAtom);
            }
        }
        if (this.f12500YbLdHgwGPDjtfZsN != 2) {
            m12679OXoBRSAaYbL();
        }
    }

    public Mp4Extractor(SubtitleParser.Factory factory, int i) {
        this.f12499zyhKqkFVOX = factory;
        this.f12483EcrQTnpuWeUzy = i;
        this.f12486fZsNJMl = TnpuWeUzyhK.m22168AaYbLdHgwGPDjtfZ();
        this.f12500YbLdHgwGPDjtfZsN = (i & 4) != 0 ? 3 : 0;
        this.f12498puWeUzyhK = new SefReader();
        this.f12488lCixm = new ArrayList();
        this.f12503jtfZsNJMlC = new ParsableByteArray(16);
        this.f12505qkFVOXoBRSAaY = new ArrayDeque();
        this.f12496ixm = new ParsableByteArray(NalUnitUtil.f8259zyhKqkFVOX);
        this.f12485RSAaYb = new ParsableByteArray(4);
        this.f12508oBRSAaY = new ParsableByteArray();
        this.f12487EcrQTnpuWeU = -1;
        this.f12490lCixm = ExtractorOutput.f11815ixm;
        this.f12504xm = new Mp4Track[0];
    }
}
