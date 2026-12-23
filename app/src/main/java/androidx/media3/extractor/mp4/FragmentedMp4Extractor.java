package androidx.media3.extractor.mp4;

import android.net.Uri;
import android.util.Pair;
import android.util.SparseArray;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.TimestampAdjuster;
import androidx.media3.common.util.Util;
import androidx.media3.container.NalUnitUtil;
import androidx.media3.extractor.Ac4Util;
import androidx.media3.extractor.CeaUtil;
import androidx.media3.extractor.ChunkIndex;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.GaplessInfoHolder;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.SniffFailure;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.metadata.emsg.EventMessage;
import androidx.media3.extractor.metadata.emsg.EventMessageEncoder;
import androidx.media3.extractor.mp4.FragmentedMp4Extractor;
import androidx.media3.extractor.mp4.Track;
import androidx.media3.extractor.text.SubtitleParser;
import androidx.media3.extractor.text.SubtitleTranscodingExtractorOutput;
import com.applovin.shadow.okio.Segment;
import com.dev47apps.obsdroidcam.AbstractC1598ixm;
import com.dev47apps.obsdroidcam.InterfaceC1631oBRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;
import com.inmobi.media.core.config.models.AdConfig;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class FragmentedMp4Extractor implements Extractor {

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public static final ExtractorsFactory f12425eUzyhK = new ExtractorsFactory() { // from class: com.dev47apps.obsdroidcam.㫌e㹭UᔜÈ㐍ÉኮÚ〻zᕐûボyⵠÅᒫÃⶸÄ㫶ïまÝጯhᅟôጱKᐑÏᏐÂ㩤q㢔ÍႪk㟗FÅV㭜çᦶO
        @Override // androidx.media3.extractor.ExtractorsFactory
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public final Extractor[] mo12102EcrQTnpuWeUzy() {
            return FragmentedMp4Extractor.m12597RSAaYb();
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

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public static final byte[] f12426OXoBRSAa = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public static final Format f12427YbLdHgw = new Format.Builder().m7450AaYbLdH("application/x-emsg").m7454eUzyhK();

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f12428EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final EventMessageEncoder f12429DjtfZs;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public boolean f12430lCixm;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final List f12431RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final ParsableByteArray f12432fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final TrackOutput f12433EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final byte[] f12434lCixm;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public TrackOutput[] f12435EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public long f12436VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public TrackBundle f12437RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public boolean f12438XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public int f12439zyhKqkFVO;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public int f12440lCixm;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public ExtractorOutput f12441ZsNJMlCixm;

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public long f12442sNJMlCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public int f12443DjtfZsNJMl;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final ArrayDeque f12444RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final ParsableByteArray f12445qkFVOXoB;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public TrackOutput[] f12446Cixm;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public long f12447ixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final Track f12448ixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public long f12449EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final ParsableByteArray f12450puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final SubtitleParser.Factory f12451zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final TimestampAdjuster f12452YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public int f12453LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final ArrayDeque f12454zyhKq;

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public int f12455AaYbLdHgwGPDjtfZ;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final ParsableByteArray f12456jtfZsNJMlC;

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public ParsableByteArray f12457xm;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final ParsableByteArray f12458qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public int f12459OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public TnpuWeUzyhK f12460zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final SparseArray f12461oBRSAaY;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public int f12462jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public long f12463hKqkFVOX;

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    public static final class MetadataSampleInfo {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final boolean f12464EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final int f12465ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final long f12466zyhKqkFVOX;

        public MetadataSampleInfo(long j, boolean z, int i) {
            this.f12466zyhKqkFVOX = j;
            this.f12464EcrQTnpuWeUzy = z;
            this.f12465ixm = i;
        }
    }

    public static final class TrackBundle {

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public boolean f12468DjtfZs;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public TrackSampleTable f12469RSAaYb;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public int f12471lCixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public int f12473puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final TrackOutput f12474zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public int f12476jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public int f12477qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public DefaultSampleValues f12478oBRSAaY;

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final TrackFragment f12467EcrQTnpuWeUzy = new TrackFragment();

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final ParsableByteArray f12472ixm = new ParsableByteArray();

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public final ParsableByteArray f12470fZsNJMl = new ParsableByteArray(1);

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public final ParsableByteArray f12475YbLdHgwGPDjtfZsN = new ParsableByteArray();

        public TrackBundle(TrackOutput trackOutput, TrackSampleTable trackSampleTable, DefaultSampleValues defaultSampleValues) {
            this.f12474zyhKqkFVOX = trackOutput;
            this.f12469RSAaYb = trackSampleTable;
            this.f12478oBRSAaY = defaultSampleValues;
            m12637fZsNJMl(trackSampleTable, defaultSampleValues);
        }

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public void m12635DjtfZs(long j) {
            int i = this.f12476jtfZsNJMlC;
            while (true) {
                TrackFragment trackFragment = this.f12467EcrQTnpuWeUzy;
                if (i >= trackFragment.f12558jtfZsNJMlC || trackFragment.m12706ixm(i) > j) {
                    return;
                }
                if (this.f12467EcrQTnpuWeUzy.f12556YbLdHgwGPDjtfZsN[i]) {
                    this.f12471lCixm = i;
                }
                i++;
            }
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public long m12636RSAaYb() {
            return !this.f12468DjtfZs ? this.f12469RSAaYb.f12565ixm[this.f12476jtfZsNJMlC] : this.f12467EcrQTnpuWeUzy.f12559qkFVOXoBRSAaY[this.f12473puWeUzyhK];
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public void m12637fZsNJMl(TrackSampleTable trackSampleTable, DefaultSampleValues defaultSampleValues) {
            this.f12469RSAaYb = trackSampleTable;
            this.f12478oBRSAaY = defaultSampleValues;
            this.f12474zyhKqkFVOX.mo11108oBRSAaY(trackSampleTable.f12567zyhKqkFVOX.f12537jtfZsNJMlC);
            m12642YbLdHgwGPDjtfZsN();
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public int m12638lCixm(int i, int i2) {
            ParsableByteArray parsableByteArray;
            TrackEncryptionBox trackEncryptionBoxM12645qkFVOXoBRSAaY = m12645qkFVOXoBRSAaY();
            if (trackEncryptionBoxM12645qkFVOXoBRSAaY == null) {
                return 0;
            }
            int length = trackEncryptionBoxM12645qkFVOXoBRSAaY.f12541RSAaYb;
            if (length != 0) {
                parsableByteArray = this.f12467EcrQTnpuWeUzy.f12551RSAaYbLdHgwGP;
            } else {
                byte[] bArr = (byte[]) Util.m8338lCixm(trackEncryptionBoxM12645qkFVOXoBRSAaY.f12544oBRSAaY);
                this.f12475YbLdHgwGPDjtfZsN.m8248YbLdHgwGPDjtfZsN(bArr, bArr.length);
                ParsableByteArray parsableByteArray2 = this.f12475YbLdHgwGPDjtfZsN;
                length = bArr.length;
                parsableByteArray = parsableByteArray2;
            }
            boolean zM12709qkFVOXoBRSAaY = this.f12467EcrQTnpuWeUzy.m12709qkFVOXoBRSAaY(this.f12476jtfZsNJMlC);
            boolean z = zM12709qkFVOXoBRSAaY || i2 != 0;
            this.f12470fZsNJMl.m8269oBRSAaY()[0] = (byte) ((z ? 128 : 0) | length);
            this.f12470fZsNJMl.m8246x6428a58a(0);
            this.f12474zyhKqkFVOX.mo11100zyhKqkFVOX(this.f12470fZsNJMl, 1, 1);
            this.f12474zyhKqkFVOX.mo11100zyhKqkFVOX(parsableByteArray, length, 1);
            if (!z) {
                return length + 1;
            }
            if (!zM12709qkFVOXoBRSAaY) {
                this.f12472ixm.m8251sNJMlCixm(8);
                byte[] bArrM8269oBRSAaY = this.f12472ixm.m8269oBRSAaY();
                bArrM8269oBRSAaY[0] = 0;
                bArrM8269oBRSAaY[1] = 1;
                bArrM8269oBRSAaY[2] = (byte) ((i2 >> 8) & 255);
                bArrM8269oBRSAaY[3] = (byte) (i2 & 255);
                bArrM8269oBRSAaY[4] = (byte) ((i >> 24) & 255);
                bArrM8269oBRSAaY[5] = (byte) ((i >> 16) & 255);
                bArrM8269oBRSAaY[6] = (byte) ((i >> 8) & 255);
                bArrM8269oBRSAaY[7] = (byte) (i & 255);
                this.f12474zyhKqkFVOX.mo11100zyhKqkFVOX(this.f12472ixm, 8, 1);
                return length + 9;
            }
            ParsableByteArray parsableByteArray3 = this.f12467EcrQTnpuWeUzy.f12551RSAaYbLdHgwGP;
            int iM8233OXoBRS = parsableByteArray3.m8233OXoBRS();
            parsableByteArray3.m8261ixm(-2);
            int i3 = (iM8233OXoBRS * 6) + 2;
            if (i2 != 0) {
                this.f12472ixm.m8251sNJMlCixm(i3);
                byte[] bArrM8269oBRSAaY2 = this.f12472ixm.m8269oBRSAaY();
                parsableByteArray3.m8227DjtfZs(bArrM8269oBRSAaY2, 0, i3);
                int i4 = (((bArrM8269oBRSAaY2[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (bArrM8269oBRSAaY2[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) + i2;
                bArrM8269oBRSAaY2[2] = (byte) ((i4 >> 8) & 255);
                bArrM8269oBRSAaY2[3] = (byte) (i4 & 255);
                parsableByteArray3 = this.f12472ixm;
            }
            this.f12474zyhKqkFVOX.mo11100zyhKqkFVOX(parsableByteArray3, i3, 1);
            return length + 1 + i3;
        }

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public void m12639qkFVOXoB() {
            TrackEncryptionBox trackEncryptionBoxM12645qkFVOXoBRSAaY = m12645qkFVOXoBRSAaY();
            if (trackEncryptionBoxM12645qkFVOXoBRSAaY == null) {
                return;
            }
            ParsableByteArray parsableByteArray = this.f12467EcrQTnpuWeUzy.f12551RSAaYbLdHgwGP;
            int i = trackEncryptionBoxM12645qkFVOXoBRSAaY.f12541RSAaYb;
            if (i != 0) {
                parsableByteArray.m8261ixm(i);
            }
            if (this.f12467EcrQTnpuWeUzy.m12709qkFVOXoBRSAaY(this.f12476jtfZsNJMlC)) {
                parsableByteArray.m8261ixm(parsableByteArray.m8233OXoBRS() * 6);
            }
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int m12640ixm() {
            int i;
            if (this.f12468DjtfZs) {
                i = this.f12467EcrQTnpuWeUzy.f12556YbLdHgwGPDjtfZsN[this.f12476jtfZsNJMlC] ? 1 : 0;
            } else {
                i = this.f12469RSAaYb.f12569qkFVOXoBRSAaY[this.f12476jtfZsNJMlC];
            }
            return m12645qkFVOXoBRSAaY() != null ? i | 1073741824 : i;
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public boolean m12641puWeUzyhK() {
            this.f12476jtfZsNJMlC++;
            if (!this.f12468DjtfZs) {
                return false;
            }
            int i = this.f12477qkFVOXoBRSAaY + 1;
            this.f12477qkFVOXoBRSAaY = i;
            int[] iArr = this.f12467EcrQTnpuWeUzy.f12554puWeUzyhK;
            int i2 = this.f12473puWeUzyhK;
            if (i != iArr[i2]) {
                return true;
            }
            this.f12473puWeUzyhK = i2 + 1;
            this.f12477qkFVOXoBRSAaY = 0;
            return false;
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public void m12642YbLdHgwGPDjtfZsN() {
            this.f12467EcrQTnpuWeUzy.m12708jtfZsNJMlC();
            this.f12476jtfZsNJMlC = 0;
            this.f12473puWeUzyhK = 0;
            this.f12477qkFVOXoBRSAaY = 0;
            this.f12471lCixm = 0;
            this.f12468DjtfZs = false;
        }

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public void m12643zyhKq(DrmInitData drmInitData) {
            TrackEncryptionBox trackEncryptionBoxM12702zyhKqkFVOX = this.f12469RSAaYb.f12567zyhKqkFVOX.m12702zyhKqkFVOX(((DefaultSampleValues) Util.m8338lCixm(this.f12467EcrQTnpuWeUzy.f12555zyhKqkFVOX)).f12418zyhKqkFVOX);
            this.f12474zyhKqkFVOX.mo11108oBRSAaY(this.f12469RSAaYb.f12567zyhKqkFVOX.f12537jtfZsNJMlC.m7402zyhKqkFVOX().m7456x6428a58a(drmInitData.m7375ixm(trackEncryptionBoxM12702zyhKqkFVOX != null ? trackEncryptionBoxM12702zyhKqkFVOX.f12540EcrQTnpuWeUzy : null)).m7454eUzyhK());
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public int m12644jtfZsNJMlC() {
            return !this.f12468DjtfZs ? this.f12469RSAaYb.f12564RSAaYb[this.f12476jtfZsNJMlC] : this.f12467EcrQTnpuWeUzy.f12550lCixm[this.f12476jtfZsNJMlC];
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public TrackEncryptionBox m12645qkFVOXoBRSAaY() {
            if (!this.f12468DjtfZs) {
                return null;
            }
            int i = ((DefaultSampleValues) Util.m8338lCixm(this.f12467EcrQTnpuWeUzy.f12555zyhKqkFVOX)).f12418zyhKqkFVOX;
            TrackEncryptionBox trackEncryptionBoxM12702zyhKqkFVOX = this.f12467EcrQTnpuWeUzy.f12557zyhKq;
            if (trackEncryptionBoxM12702zyhKqkFVOX == null) {
                trackEncryptionBoxM12702zyhKqkFVOX = this.f12469RSAaYb.f12567zyhKqkFVOX.m12702zyhKqkFVOX(i);
            }
            if (trackEncryptionBoxM12702zyhKqkFVOX == null || !trackEncryptionBoxM12702zyhKqkFVOX.f12543zyhKqkFVOX) {
                return null;
            }
            return trackEncryptionBoxM12702zyhKqkFVOX;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public long m12646oBRSAaY() {
            return !this.f12468DjtfZs ? this.f12469RSAaYb.f12568jtfZsNJMlC[this.f12476jtfZsNJMlC] : this.f12467EcrQTnpuWeUzy.m12706ixm(this.f12476jtfZsNJMlC);
        }
    }

    @Deprecated
    public FragmentedMp4Extractor() {
        this(SubtitleParser.Factory.f12666zyhKqkFVOX, 32, null, null, TnpuWeUzyhK.m22168AaYbLdHgwGPDjtfZ(), null);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public static DrmInitData m12595DjtfZs(List list) {
        int size = list.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            Atom.LeafAtom leafAtom = (Atom.LeafAtom) list.get(i);
            if (leafAtom.f12378zyhKqkFVOX == 1886614376) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArrM8269oBRSAaY = leafAtom.f12382EcrQTnpuWeUzy.m8269oBRSAaY();
                UUID uuidM12686jtfZsNJMlC = PsshAtomUtil.m12686jtfZsNJMlC(bArrM8269oBRSAaY);
                if (uuidM12686jtfZsNJMlC == null) {
                    Log.m8166puWeUzyhK("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new DrmInitData.SchemeData(uuidM12686jtfZsNJMlC, "video/mp4", bArrM8269oBRSAaY));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new DrmInitData(arrayList);
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public static long m12596lCixm(ParsableByteArray parsableByteArray) {
        parsableByteArray.m8246x6428a58a(8);
        return Atom.m12545ixm(parsableByteArray.m8268zyhKqkFVOX()) == 1 ? parsableByteArray.m8256YbLdHgw() : parsableByteArray.m8239XoBRSAaYbLdHgw();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static /* synthetic */ Extractor[] m12597RSAaYb() {
        return new Extractor[]{new FragmentedMp4Extractor(SubtitleParser.Factory.f12666zyhKqkFVOX, 32)};
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public static boolean m12598EcrQTnpuWeU(Track track) {
        long[] jArr;
        long[] jArr2 = track.f12534puWeUzyhK;
        if (jArr2 != null && jArr2.length == 1 && (jArr = track.f12532lCixm) != null) {
            long j = jArr2[0];
            if (j == 0 || Util.m8361XoBRSAaYbLdH(j + jArr[0], 1000000L, track.f12530RSAaYb) >= track.f12539oBRSAaY) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    private boolean m12599OXoBRS(ExtractorInput extractorInput) throws ParserException {
        if (this.f12440lCixm == 0) {
            if (!extractorInput.mo12088ixm(this.f12445qkFVOXoB.m8269oBRSAaY(), 0, 8, true)) {
                return false;
            }
            this.f12440lCixm = 8;
            this.f12445qkFVOXoB.m8246x6428a58a(0);
            this.f12447ixm = this.f12445qkFVOXoB.m8239XoBRSAaYbLdHgw();
            this.f12443DjtfZsNJMl = this.f12445qkFVOXoB.m8268zyhKqkFVOX();
        }
        long j = this.f12447ixm;
        if (j == 1) {
            extractorInput.readFully(this.f12445qkFVOXoB.m8269oBRSAaY(), 8, 8);
            this.f12440lCixm += 8;
            this.f12447ixm = this.f12445qkFVOXoB.m8256YbLdHgw();
        } else if (j == 0) {
            long length = extractorInput.getLength();
            if (length == -1 && !this.f12454zyhKq.isEmpty()) {
                length = ((Atom.ContainerAtom) this.f12454zyhKq.peek()).f12379EcrQTnpuWeUzy;
            }
            if (length != -1) {
                this.f12447ixm = (length - extractorInput.getPosition()) + ((long) this.f12440lCixm);
            }
        }
        if (this.f12447ixm < this.f12440lCixm) {
            throw ParserException.m7661ixm("Atom size less than header length (unsupported).");
        }
        long position = extractorInput.getPosition() - ((long) this.f12440lCixm);
        int i = this.f12443DjtfZsNJMl;
        if ((i == 1836019558 || i == 1835295092) && !this.f12438XoBRSAaYbLdHgw) {
            this.f12441ZsNJMlCixm.mo9269lCixm(new SeekMap.Unseekable(this.f12449EcrQTnpuWeUz, position));
            this.f12438XoBRSAaYbLdHgw = true;
        }
        if (this.f12443DjtfZsNJMl == 1836019558) {
            int size = this.f12461oBRSAaY.size();
            for (int i2 = 0; i2 < size; i2++) {
                TrackFragment trackFragment = ((TrackBundle) this.f12461oBRSAaY.valueAt(i2)).f12467EcrQTnpuWeUzy;
                trackFragment.f12545EcrQTnpuWeUzy = position;
                trackFragment.f12547RSAaYb = position;
                trackFragment.f12553ixm = position;
            }
        }
        int i3 = this.f12443DjtfZsNJMl;
        if (i3 == 1835295092) {
            this.f12437RSAaY = null;
            this.f12442sNJMlCixm = position + this.f12447ixm;
            this.f12459OXoBRSAaYbL = 2;
            return true;
        }
        if (m12600zyhKq(i3)) {
            long position2 = (extractorInput.getPosition() + this.f12447ixm) - 8;
            this.f12454zyhKq.push(new Atom.ContainerAtom(this.f12443DjtfZsNJMl, position2));
            if (this.f12447ixm == this.f12440lCixm) {
                m12613YbLdHgw(position2);
            } else {
                m12616jtfZsNJMlC();
            }
        } else if (m12609YbLdHgwGPDjtfZsN(this.f12443DjtfZsNJMl)) {
            if (this.f12440lCixm != 8) {
                throw ParserException.m7661ixm("Leaf atom defines extended atom size (unsupported).");
            }
            if (this.f12447ixm > 2147483647L) {
                throw ParserException.m7661ixm("Leaf atom with length > 2147483647 (unsupported).");
            }
            ParsableByteArray parsableByteArray = new ParsableByteArray((int) this.f12447ixm);
            System.arraycopy(this.f12445qkFVOXoB.m8269oBRSAaY(), 0, parsableByteArray.m8269oBRSAaY(), 0, 8);
            this.f12457xm = parsableByteArray;
            this.f12459OXoBRSAaYbL = 1;
        } else {
            if (this.f12447ixm > 2147483647L) {
                throw ParserException.m7661ixm("Skipping atom with length > 2147483647 (unsupported).");
            }
            this.f12457xm = null;
            this.f12459OXoBRSAaYbL = 1;
        }
        return true;
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    private static boolean m12600zyhKq(int i) {
        return i == 1836019574 || i == 1953653099 || i == 1835297121 || i == 1835626086 || i == 1937007212 || i == 1836019558 || i == 1953653094 || i == 1836475768 || i == 1701082227;
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public static void m12601EcrQTnpuWeU(Atom.ContainerAtom containerAtom, SparseArray sparseArray, boolean z, int i, byte[] bArr) throws ParserException {
        TrackBundle trackBundleM12607ZsNJMlCixm = m12607ZsNJMlCixm(((Atom.LeafAtom) Assertions.m8066oBRSAaY(containerAtom.m12549qkFVOXoBRSAaY(1952868452))).f12382EcrQTnpuWeUzy, sparseArray, z);
        if (trackBundleM12607ZsNJMlCixm == null) {
            return;
        }
        TrackFragment trackFragment = trackBundleM12607ZsNJMlCixm.f12467EcrQTnpuWeUzy;
        long j = trackFragment.f12561zyhKqkFVOX;
        boolean z2 = trackFragment.f12560OXoBRSAaYbL;
        trackBundleM12607ZsNJMlCixm.m12642YbLdHgwGPDjtfZsN();
        trackBundleM12607ZsNJMlCixm.f12468DjtfZs = true;
        Atom.LeafAtom leafAtomM12549qkFVOXoBRSAaY = containerAtom.m12549qkFVOXoBRSAaY(1952867444);
        if (leafAtomM12549qkFVOXoBRSAaY == null || (i & 2) != 0) {
            trackFragment.f12561zyhKqkFVOX = j;
            trackFragment.f12560OXoBRSAaYbL = z2;
        } else {
            trackFragment.f12561zyhKqkFVOX = m12596lCixm(leafAtomM12549qkFVOXoBRSAaY.f12382EcrQTnpuWeUzy);
            trackFragment.f12560OXoBRSAaYbL = true;
        }
        m12606eUzyhK(containerAtom, trackBundleM12607ZsNJMlCixm, i);
        TrackEncryptionBox trackEncryptionBoxM12702zyhKqkFVOX = trackBundleM12607ZsNJMlCixm.f12469RSAaYb.f12567zyhKqkFVOX.m12702zyhKqkFVOX(((DefaultSampleValues) Assertions.m8066oBRSAaY(trackFragment.f12555zyhKqkFVOX)).f12418zyhKqkFVOX);
        Atom.LeafAtom leafAtomM12549qkFVOXoBRSAaY2 = containerAtom.m12549qkFVOXoBRSAaY(1935763834);
        if (leafAtomM12549qkFVOXoBRSAaY2 != null) {
            m12602VOXoBRSAa((TrackEncryptionBox) Assertions.m8066oBRSAaY(trackEncryptionBoxM12702zyhKqkFVOX), leafAtomM12549qkFVOXoBRSAaY2.f12382EcrQTnpuWeUzy, trackFragment);
        }
        Atom.LeafAtom leafAtomM12549qkFVOXoBRSAaY3 = containerAtom.m12549qkFVOXoBRSAaY(1935763823);
        if (leafAtomM12549qkFVOXoBRSAaY3 != null) {
            m12612EcrQTnpuWeUz(leafAtomM12549qkFVOXoBRSAaY3.f12382EcrQTnpuWeUzy, trackFragment);
        }
        Atom.LeafAtom leafAtomM12549qkFVOXoBRSAaY4 = containerAtom.m12549qkFVOXoBRSAaY(1936027235);
        if (leafAtomM12549qkFVOXoBRSAaY4 != null) {
            m12618jtfZsNJMlC(leafAtomM12549qkFVOXoBRSAaY4.f12382EcrQTnpuWeUzy, trackFragment);
        }
        m12603RSAaY(containerAtom, trackEncryptionBoxM12702zyhKqkFVOX != null ? trackEncryptionBoxM12702zyhKqkFVOX.f12540EcrQTnpuWeUzy : null, trackFragment);
        int size = containerAtom.f12381ixm.size();
        for (int i2 = 0; i2 < size; i2++) {
            Atom.LeafAtom leafAtom = (Atom.LeafAtom) containerAtom.f12381ixm.get(i2);
            if (leafAtom.f12378zyhKqkFVOX == 1970628964) {
                m12608OXoBRSAa(leafAtom.f12382EcrQTnpuWeUzy, trackFragment, bArr);
            }
        }
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static void m12602VOXoBRSAa(TrackEncryptionBox trackEncryptionBox, ParsableByteArray parsableByteArray, TrackFragment trackFragment) throws ParserException {
        int i;
        int i2 = trackEncryptionBox.f12541RSAaYb;
        parsableByteArray.m8246x6428a58a(8);
        if ((Atom.m12544EcrQTnpuWeUzy(parsableByteArray.m8268zyhKqkFVOX()) & 1) == 1) {
            parsableByteArray.m8261ixm(8);
        }
        int iM8236EcrQTnpuWeU = parsableByteArray.m8236EcrQTnpuWeU();
        int iM8247OXoBRSAa = parsableByteArray.m8247OXoBRSAa();
        if (iM8247OXoBRSAa > trackFragment.f12558jtfZsNJMlC) {
            throw ParserException.m7662zyhKqkFVOX("Saiz sample count " + iM8247OXoBRSAa + " is greater than fragment sample count" + trackFragment.f12558jtfZsNJMlC, null);
        }
        if (iM8236EcrQTnpuWeU == 0) {
            boolean[] zArr = trackFragment.f12552qkFVOXoB;
            i = 0;
            for (int i3 = 0; i3 < iM8247OXoBRSAa; i3++) {
                int iM8236EcrQTnpuWeU2 = parsableByteArray.m8236EcrQTnpuWeU();
                i += iM8236EcrQTnpuWeU2;
                zArr[i3] = iM8236EcrQTnpuWeU2 > i2;
            }
        } else {
            i = iM8236EcrQTnpuWeU * iM8247OXoBRSAa;
            Arrays.fill(trackFragment.f12552qkFVOXoB, 0, iM8247OXoBRSAa, iM8236EcrQTnpuWeU > i2);
        }
        Arrays.fill(trackFragment.f12552qkFVOXoB, iM8247OXoBRSAa, trackFragment.f12558jtfZsNJMlC, false);
        if (i > 0) {
            trackFragment.m12705RSAaYb(i);
        }
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static void m12603RSAaY(Atom.ContainerAtom containerAtom, String str, TrackFragment trackFragment) throws ParserException {
        byte[] bArr = null;
        ParsableByteArray parsableByteArray = null;
        ParsableByteArray parsableByteArray2 = null;
        for (int i = 0; i < containerAtom.f12381ixm.size(); i++) {
            Atom.LeafAtom leafAtom = (Atom.LeafAtom) containerAtom.f12381ixm.get(i);
            ParsableByteArray parsableByteArray3 = leafAtom.f12382EcrQTnpuWeUzy;
            int i2 = leafAtom.f12378zyhKqkFVOX;
            if (i2 == 1935828848) {
                parsableByteArray3.m8246x6428a58a(12);
                if (parsableByteArray3.m8268zyhKqkFVOX() == 1936025959) {
                    parsableByteArray = parsableByteArray3;
                }
            } else if (i2 == 1936158820) {
                parsableByteArray3.m8246x6428a58a(12);
                if (parsableByteArray3.m8268zyhKqkFVOX() == 1936025959) {
                    parsableByteArray2 = parsableByteArray3;
                }
            }
        }
        if (parsableByteArray == null || parsableByteArray2 == null) {
            return;
        }
        parsableByteArray.m8246x6428a58a(8);
        int iM12545ixm = Atom.m12545ixm(parsableByteArray.m8268zyhKqkFVOX());
        parsableByteArray.m8261ixm(4);
        if (iM12545ixm == 1) {
            parsableByteArray.m8261ixm(4);
        }
        if (parsableByteArray.m8268zyhKqkFVOX() != 1) {
            throw ParserException.m7661ixm("Entry count in sbgp != 1 (unsupported).");
        }
        parsableByteArray2.m8246x6428a58a(8);
        int iM12545ixm2 = Atom.m12545ixm(parsableByteArray2.m8268zyhKqkFVOX());
        parsableByteArray2.m8261ixm(4);
        if (iM12545ixm2 == 1) {
            if (parsableByteArray2.m8239XoBRSAaYbLdHgw() == 0) {
                throw ParserException.m7661ixm("Variable length description in sgpd found (unsupported)");
            }
        } else if (iM12545ixm2 >= 2) {
            parsableByteArray2.m8261ixm(4);
        }
        if (parsableByteArray2.m8239XoBRSAaYbLdHgw() != 1) {
            throw ParserException.m7661ixm("Entry count in sgpd != 1 (unsupported).");
        }
        parsableByteArray2.m8261ixm(1);
        int iM8236EcrQTnpuWeU = parsableByteArray2.m8236EcrQTnpuWeU();
        int i3 = (iM8236EcrQTnpuWeU & 240) >> 4;
        int i4 = iM8236EcrQTnpuWeU & 15;
        boolean z = parsableByteArray2.m8236EcrQTnpuWeU() == 1;
        if (z) {
            int iM8236EcrQTnpuWeU2 = parsableByteArray2.m8236EcrQTnpuWeU();
            byte[] bArr2 = new byte[16];
            parsableByteArray2.m8227DjtfZs(bArr2, 0, 16);
            if (iM8236EcrQTnpuWeU2 == 0) {
                int iM8236EcrQTnpuWeU3 = parsableByteArray2.m8236EcrQTnpuWeU();
                bArr = new byte[iM8236EcrQTnpuWeU3];
                parsableByteArray2.m8227DjtfZs(bArr, 0, iM8236EcrQTnpuWeU3);
            }
            trackFragment.f12546DjtfZs = true;
            trackFragment.f12557zyhKq = new TrackEncryptionBox(z, str, iM8236EcrQTnpuWeU2, bArr2, i3, i4, bArr);
        }
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public static int m12604XoBRSAaYbLdHgw(TrackBundle trackBundle, int i, int i2, ParsableByteArray parsableByteArray, int i3) throws ParserException {
        int iM8268zyhKqkFVOX;
        parsableByteArray.m8246x6428a58a(8);
        int iM12544EcrQTnpuWeUzy = Atom.m12544EcrQTnpuWeUzy(parsableByteArray.m8268zyhKqkFVOX());
        Track track = trackBundle.f12469RSAaYb.f12567zyhKqkFVOX;
        TrackFragment trackFragment = trackBundle.f12467EcrQTnpuWeUzy;
        DefaultSampleValues defaultSampleValues = (DefaultSampleValues) Util.m8338lCixm(trackFragment.f12555zyhKqkFVOX);
        trackFragment.f12554puWeUzyhK[i] = parsableByteArray.m8247OXoBRSAa();
        long[] jArr = trackFragment.f12559qkFVOXoBRSAaY;
        long j = trackFragment.f12553ixm;
        jArr[i] = j;
        if ((iM12544EcrQTnpuWeUzy & 1) != 0) {
            jArr[i] = j + ((long) parsableByteArray.m8268zyhKqkFVOX());
        }
        boolean z = (iM12544EcrQTnpuWeUzy & 4) != 0;
        int iM8268zyhKqkFVOX2 = defaultSampleValues.f12416RSAaYb;
        if (z) {
            iM8268zyhKqkFVOX2 = parsableByteArray.m8268zyhKqkFVOX();
        }
        boolean z2 = (iM12544EcrQTnpuWeUzy & 256) != 0;
        boolean z3 = (iM12544EcrQTnpuWeUzy & 512) != 0;
        boolean z4 = (iM12544EcrQTnpuWeUzy & Segment.SHARE_MINIMUM) != 0;
        boolean z5 = (iM12544EcrQTnpuWeUzy & 2048) != 0;
        long j2 = m12598EcrQTnpuWeU(track) ? ((long[]) Util.m8338lCixm(track.f12532lCixm))[0] : 0L;
        int[] iArr = trackFragment.f12550lCixm;
        long[] jArr2 = trackFragment.f12548fZsNJMl;
        boolean[] zArr = trackFragment.f12556YbLdHgwGPDjtfZsN;
        boolean z6 = z5;
        boolean z7 = track.f12529EcrQTnpuWeUzy == 2 && (i2 & 1) != 0;
        int i4 = i3 + trackFragment.f12554puWeUzyhK[i];
        boolean z8 = z;
        long j3 = track.f12533ixm;
        long j4 = trackFragment.f12561zyhKqkFVOX;
        int i5 = i3;
        while (i5 < i4) {
            int iM12617oBRSAaY = m12617oBRSAaY(z2 ? parsableByteArray.m8268zyhKqkFVOX() : defaultSampleValues.f12415EcrQTnpuWeUzy);
            int iM12617oBRSAaY2 = m12617oBRSAaY(z3 ? parsableByteArray.m8268zyhKqkFVOX() : defaultSampleValues.f12417ixm);
            if (z4) {
                iM8268zyhKqkFVOX = parsableByteArray.m8268zyhKqkFVOX();
            } else {
                iM8268zyhKqkFVOX = (i5 == 0 && z8) ? iM8268zyhKqkFVOX2 : defaultSampleValues.f12416RSAaYb;
            }
            int i6 = i5;
            long jM8361XoBRSAaYbLdH = Util.m8361XoBRSAaYbLdH((((long) (z6 ? parsableByteArray.m8268zyhKqkFVOX() : 0)) + j4) - j2, 1000000L, j3);
            jArr2[i6] = jM8361XoBRSAaYbLdH;
            if (!trackFragment.f12560OXoBRSAaYbL) {
                jArr2[i6] = jM8361XoBRSAaYbLdH + trackBundle.f12469RSAaYb.f12566puWeUzyhK;
            }
            iArr[i6] = iM12617oBRSAaY2;
            zArr[i6] = ((iM8268zyhKqkFVOX >> 16) & 1) == 0 && (!z7 || i6 == 0);
            j4 += (long) iM12617oBRSAaY;
            i5 = i6 + 1;
            i4 = i4;
            z7 = z7;
        }
        int i7 = i4;
        trackFragment.f12561zyhKqkFVOX = j4;
        return i7;
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static Pair m12605zyhKqkFVO(ParsableByteArray parsableByteArray, long j) throws ParserException {
        long jM8256YbLdHgw;
        long jM8256YbLdHgw2;
        parsableByteArray.m8246x6428a58a(8);
        int iM12545ixm = Atom.m12545ixm(parsableByteArray.m8268zyhKqkFVOX());
        parsableByteArray.m8261ixm(4);
        long jM8239XoBRSAaYbLdHgw = parsableByteArray.m8239XoBRSAaYbLdHgw();
        if (iM12545ixm == 0) {
            jM8256YbLdHgw = parsableByteArray.m8239XoBRSAaYbLdHgw();
            jM8256YbLdHgw2 = parsableByteArray.m8239XoBRSAaYbLdHgw();
        } else {
            jM8256YbLdHgw = parsableByteArray.m8256YbLdHgw();
            jM8256YbLdHgw2 = parsableByteArray.m8256YbLdHgw();
        }
        long j2 = j + jM8256YbLdHgw2;
        long jM8361XoBRSAaYbLdH = Util.m8361XoBRSAaYbLdH(jM8256YbLdHgw, 1000000L, jM8239XoBRSAaYbLdHgw);
        parsableByteArray.m8261ixm(2);
        int iM8233OXoBRS = parsableByteArray.m8233OXoBRS();
        int[] iArr = new int[iM8233OXoBRS];
        long[] jArr = new long[iM8233OXoBRS];
        long[] jArr2 = new long[iM8233OXoBRS];
        long[] jArr3 = new long[iM8233OXoBRS];
        long j3 = j2;
        long jM8361XoBRSAaYbLdH2 = jM8361XoBRSAaYbLdH;
        int i = 0;
        while (i < iM8233OXoBRS) {
            int iM8268zyhKqkFVOX = parsableByteArray.m8268zyhKqkFVOX();
            if ((Integer.MIN_VALUE & iM8268zyhKqkFVOX) != 0) {
                throw ParserException.m7662zyhKqkFVOX("Unhandled indirect reference", null);
            }
            long jM8239XoBRSAaYbLdHgw2 = parsableByteArray.m8239XoBRSAaYbLdHgw();
            iArr[i] = iM8268zyhKqkFVOX & Integer.MAX_VALUE;
            jArr[i] = j3;
            jArr3[i] = jM8361XoBRSAaYbLdH2;
            jM8256YbLdHgw += jM8239XoBRSAaYbLdHgw2;
            long[] jArr4 = jArr3;
            jM8361XoBRSAaYbLdH2 = Util.m8361XoBRSAaYbLdH(jM8256YbLdHgw, 1000000L, jM8239XoBRSAaYbLdHgw);
            jArr2[i] = jM8361XoBRSAaYbLdH2 - jArr4[i];
            parsableByteArray.m8261ixm(4);
            j3 += (long) iArr[i];
            i++;
            jArr3 = jArr4;
        }
        return Pair.create(Long.valueOf(jM8361XoBRSAaYbLdH), new ChunkIndex(iArr, jArr, jArr2, jArr3));
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public static void m12606eUzyhK(Atom.ContainerAtom containerAtom, TrackBundle trackBundle, int i) throws ParserException {
        List list = containerAtom.f12381ixm;
        int size = list.size();
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            Atom.LeafAtom leafAtom = (Atom.LeafAtom) list.get(i4);
            if (leafAtom.f12378zyhKqkFVOX == 1953658222) {
                ParsableByteArray parsableByteArray = leafAtom.f12382EcrQTnpuWeUzy;
                parsableByteArray.m8246x6428a58a(12);
                int iM8247OXoBRSAa = parsableByteArray.m8247OXoBRSAa();
                if (iM8247OXoBRSAa > 0) {
                    i3 += iM8247OXoBRSAa;
                    i2++;
                }
            }
        }
        trackBundle.f12473puWeUzyhK = 0;
        trackBundle.f12477qkFVOXoBRSAaY = 0;
        trackBundle.f12476jtfZsNJMlC = 0;
        trackBundle.f12467EcrQTnpuWeUzy.m12710oBRSAaY(i2, i3);
        int i5 = 0;
        int iM12604XoBRSAaYbLdHgw = 0;
        for (int i6 = 0; i6 < size; i6++) {
            Atom.LeafAtom leafAtom2 = (Atom.LeafAtom) list.get(i6);
            if (leafAtom2.f12378zyhKqkFVOX == 1953658222) {
                iM12604XoBRSAaYbLdHgw = m12604XoBRSAaYbLdHgw(trackBundle, i5, i, leafAtom2.f12382EcrQTnpuWeUzy, iM12604XoBRSAaYbLdHgw);
                i5++;
            }
        }
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public static TrackBundle m12607ZsNJMlCixm(ParsableByteArray parsableByteArray, SparseArray sparseArray, boolean z) {
        parsableByteArray.m8246x6428a58a(8);
        int iM12544EcrQTnpuWeUzy = Atom.m12544EcrQTnpuWeUzy(parsableByteArray.m8268zyhKqkFVOX());
        TrackBundle trackBundle = (TrackBundle) (z ? sparseArray.valueAt(0) : sparseArray.get(parsableByteArray.m8268zyhKqkFVOX()));
        if (trackBundle == null) {
            return null;
        }
        if ((iM12544EcrQTnpuWeUzy & 1) != 0) {
            long jM8256YbLdHgw = parsableByteArray.m8256YbLdHgw();
            TrackFragment trackFragment = trackBundle.f12467EcrQTnpuWeUzy;
            trackFragment.f12553ixm = jM8256YbLdHgw;
            trackFragment.f12547RSAaYb = jM8256YbLdHgw;
        }
        DefaultSampleValues defaultSampleValues = trackBundle.f12478oBRSAaY;
        trackBundle.f12467EcrQTnpuWeUzy.f12555zyhKqkFVOX = new DefaultSampleValues((iM12544EcrQTnpuWeUzy & 2) != 0 ? parsableByteArray.m8268zyhKqkFVOX() - 1 : defaultSampleValues.f12418zyhKqkFVOX, (iM12544EcrQTnpuWeUzy & 8) != 0 ? parsableByteArray.m8268zyhKqkFVOX() : defaultSampleValues.f12415EcrQTnpuWeUzy, (iM12544EcrQTnpuWeUzy & 16) != 0 ? parsableByteArray.m8268zyhKqkFVOX() : defaultSampleValues.f12417ixm, (iM12544EcrQTnpuWeUzy & 32) != 0 ? parsableByteArray.m8268zyhKqkFVOX() : defaultSampleValues.f12416RSAaYb);
        return trackBundle;
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public static void m12608OXoBRSAa(ParsableByteArray parsableByteArray, TrackFragment trackFragment, byte[] bArr) throws ParserException {
        parsableByteArray.m8246x6428a58a(8);
        parsableByteArray.m8227DjtfZs(bArr, 0, 16);
        if (Arrays.equals(bArr, f12426OXoBRSAa)) {
            m12614LdHgwGPDjtfZsNJM(parsableByteArray, 16, trackFragment);
        }
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    private static boolean m12609YbLdHgwGPDjtfZsN(int i) {
        return i == 1751411826 || i == 1835296868 || i == 1836476516 || i == 1936286840 || i == 1937011556 || i == 1937011827 || i == 1668576371 || i == 1937011555 || i == 1937011578 || i == 1937013298 || i == 1937007471 || i == 1668232756 || i == 1937011571 || i == 1952867444 || i == 1952868452 || i == 1953196132 || i == 1953654136 || i == 1953658222 || i == 1886614376 || i == 1935763834 || i == 1935763823 || i == 1936027235 || i == 1970628964 || i == 1935828848 || i == 1936158820 || i == 1701606260 || i == 1835362404 || i == 1701671783;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public static TrackBundle m12610qkFVOXoB(SparseArray sparseArray) {
        int size = sparseArray.size();
        TrackBundle trackBundle = null;
        long j = Long.MAX_VALUE;
        for (int i = 0; i < size; i++) {
            TrackBundle trackBundle2 = (TrackBundle) sparseArray.valueAt(i);
            if ((trackBundle2.f12468DjtfZs || trackBundle2.f12476jtfZsNJMlC != trackBundle2.f12469RSAaYb.f12563EcrQTnpuWeUzy) && (!trackBundle2.f12468DjtfZs || trackBundle2.f12473puWeUzyhK != trackBundle2.f12467EcrQTnpuWeUzy.f12562oBRSAaY)) {
                long jM12636RSAaYb = trackBundle2.m12636RSAaYb();
                if (jM12636RSAaYb < j) {
                    trackBundle = trackBundle2;
                    j = jM12636RSAaYb;
                }
            }
        }
        return trackBundle;
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public static Pair m12611Cixm(ParsableByteArray parsableByteArray) {
        parsableByteArray.m8246x6428a58a(12);
        return Pair.create(Integer.valueOf(parsableByteArray.m8268zyhKqkFVOX()), new DefaultSampleValues(parsableByteArray.m8268zyhKqkFVOX() - 1, parsableByteArray.m8268zyhKqkFVOX(), parsableByteArray.m8268zyhKqkFVOX(), parsableByteArray.m8268zyhKqkFVOX()));
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static void m12612EcrQTnpuWeUz(ParsableByteArray parsableByteArray, TrackFragment trackFragment) throws ParserException {
        parsableByteArray.m8246x6428a58a(8);
        int iM8268zyhKqkFVOX = parsableByteArray.m8268zyhKqkFVOX();
        if ((Atom.m12544EcrQTnpuWeUzy(iM8268zyhKqkFVOX) & 1) == 1) {
            parsableByteArray.m8261ixm(8);
        }
        int iM8247OXoBRSAa = parsableByteArray.m8247OXoBRSAa();
        if (iM8247OXoBRSAa == 1) {
            trackFragment.f12547RSAaYb += Atom.m12545ixm(iM8268zyhKqkFVOX) == 0 ? parsableByteArray.m8239XoBRSAaYbLdHgw() : parsableByteArray.m8256YbLdHgw();
        } else {
            throw ParserException.m7662zyhKqkFVOX("Unexpected saio entry count: " + iM8247OXoBRSAa, null);
        }
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    private void m12613YbLdHgw(long j) throws ParserException {
        while (!this.f12454zyhKq.isEmpty() && ((Atom.ContainerAtom) this.f12454zyhKq.peek()).f12379EcrQTnpuWeUzy == j) {
            m12630OXoBRSAaYbL((Atom.ContainerAtom) this.f12454zyhKq.pop());
        }
        m12616jtfZsNJMlC();
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static void m12614LdHgwGPDjtfZsNJM(ParsableByteArray parsableByteArray, int i, TrackFragment trackFragment) throws ParserException {
        parsableByteArray.m8246x6428a58a(i + 8);
        int iM12544EcrQTnpuWeUzy = Atom.m12544EcrQTnpuWeUzy(parsableByteArray.m8268zyhKqkFVOX());
        if ((iM12544EcrQTnpuWeUzy & 1) != 0) {
            throw ParserException.m7661ixm("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z = (iM12544EcrQTnpuWeUzy & 2) != 0;
        int iM8247OXoBRSAa = parsableByteArray.m8247OXoBRSAa();
        if (iM8247OXoBRSAa == 0) {
            Arrays.fill(trackFragment.f12552qkFVOXoB, 0, trackFragment.f12558jtfZsNJMlC, false);
            return;
        }
        if (iM8247OXoBRSAa == trackFragment.f12558jtfZsNJMlC) {
            Arrays.fill(trackFragment.f12552qkFVOXoB, 0, iM8247OXoBRSAa, z);
            trackFragment.m12705RSAaYb(parsableByteArray.m8258zyhKqkFVOX());
            trackFragment.m12707zyhKqkFVOX(parsableByteArray);
        } else {
            throw ParserException.m7662zyhKqkFVOX("Senc sample count " + iM8247OXoBRSAa + " is different from fragment sample count" + trackFragment.f12558jtfZsNJMlC, null);
        }
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public static long m12615AaYbLdHgwGPDjtfZ(ParsableByteArray parsableByteArray) {
        parsableByteArray.m8246x6428a58a(8);
        return Atom.m12545ixm(parsableByteArray.m8268zyhKqkFVOX()) == 0 ? parsableByteArray.m8239XoBRSAaYbLdHgw() : parsableByteArray.m8256YbLdHgw();
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    private void m12616jtfZsNJMlC() {
        this.f12459OXoBRSAaYbL = 0;
        this.f12440lCixm = 0;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public static int m12617oBRSAaY(int i) throws ParserException {
        if (i >= 0) {
            return i;
        }
        throw ParserException.m7662zyhKqkFVOX("Unexpected negative value: " + i, null);
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static void m12618jtfZsNJMlC(ParsableByteArray parsableByteArray, TrackFragment trackFragment) throws ParserException {
        m12614LdHgwGPDjtfZsNJM(parsableByteArray, 0, trackFragment);
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public static void m12619hKqkFVOX(Atom.ContainerAtom containerAtom, SparseArray sparseArray, boolean z, int i, byte[] bArr) throws ParserException {
        int size = containerAtom.f12380RSAaYb.size();
        for (int i2 = 0; i2 < size; i2++) {
            Atom.ContainerAtom containerAtom2 = (Atom.ContainerAtom) containerAtom.f12380RSAaYb.get(i2);
            if (containerAtom2.f12378zyhKqkFVOX == 1953653094) {
                m12601EcrQTnpuWeU(containerAtom2, sparseArray, z, i, bArr);
            }
        }
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public /* synthetic */ Extractor mo10891EcrQTnpuWeUzy() {
        return AbstractC1598ixm.m22653EcrQTnpuWeUzy(this);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public int mo10892fZsNJMl(ExtractorInput extractorInput, PositionHolder positionHolder) throws ParserException {
        while (true) {
            int i = this.f12459OXoBRSAaYbL;
            if (i != 0) {
                if (i == 1) {
                    m12620xb13f1487(extractorInput);
                } else if (i == 2) {
                    m12632VOXoBRSAaYb(extractorInput);
                } else if (m12625sNJMlCixm(extractorInput)) {
                    return 0;
                }
            } else if (!m12599OXoBRS(extractorInput)) {
                return -1;
            }
        }
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final void m12620xb13f1487(ExtractorInput extractorInput) throws ParserException {
        int i = ((int) this.f12447ixm) - this.f12440lCixm;
        ParsableByteArray parsableByteArray = this.f12457xm;
        if (parsableByteArray != null) {
            extractorInput.readFully(parsableByteArray.m8269oBRSAaY(), 8, i);
            m12626ixm(new Atom.LeafAtom(this.f12443DjtfZsNJMl, parsableByteArray), extractorInput.getPosition());
        } else {
            extractorInput.mo12091YbLdHgwGPDjtfZsN(i);
        }
        m12613YbLdHgw(extractorInput.getPosition());
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final void m12621lCixm(Atom.ContainerAtom containerAtom) throws ParserException {
        m12619hKqkFVOX(containerAtom, this.f12461oBRSAaY, this.f12448ixm != null, this.f12428EcrQTnpuWeUzy, this.f12434lCixm);
        DrmInitData drmInitDataM12595DjtfZs = m12595DjtfZs(containerAtom.f12381ixm);
        if (drmInitDataM12595DjtfZs != null) {
            int size = this.f12461oBRSAaY.size();
            for (int i = 0; i < size; i++) {
                ((TrackBundle) this.f12461oBRSAaY.valueAt(i)).m12643zyhKq(drmInitDataM12595DjtfZs);
            }
        }
        if (this.f12463hKqkFVOX != -9223372036854775807L) {
            int size2 = this.f12461oBRSAaY.size();
            for (int i2 = 0; i2 < size2; i2++) {
                ((TrackBundle) this.f12461oBRSAaY.valueAt(i2)).m12635DjtfZs(this.f12463hKqkFVOX);
            }
            this.f12463hKqkFVOX = -9223372036854775807L;
        }
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final void m12622sNJMlCixm(long j) {
        while (!this.f12444RSAaYbLdHgwGP.isEmpty()) {
            MetadataSampleInfo metadataSampleInfo = (MetadataSampleInfo) this.f12444RSAaYbLdHgwGP.removeFirst();
            this.f12455AaYbLdHgwGPDjtfZ -= metadataSampleInfo.f12465ixm;
            long jM8306zyhKqkFVOX = metadataSampleInfo.f12466zyhKqkFVOX;
            if (metadataSampleInfo.f12464EcrQTnpuWeUzy) {
                jM8306zyhKqkFVOX += j;
            }
            TimestampAdjuster timestampAdjuster = this.f12452YbLdHgwGPDjtfZsN;
            if (timestampAdjuster != null) {
                jM8306zyhKqkFVOX = timestampAdjuster.m8306zyhKqkFVOX(jM8306zyhKqkFVOX);
            }
            long j2 = jM8306zyhKqkFVOX;
            for (TrackOutput trackOutput : this.f12435EcrQTnpuWeU) {
                trackOutput.mo9274jtfZsNJMlC(j2, 1, metadataSampleInfo.f12465ixm, this.f12455AaYbLdHgwGPDjtfZ, null);
            }
        }
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final void m12623DjtfZsNJMl(ParsableByteArray parsableByteArray) {
        String str;
        String str2;
        long jM8361XoBRSAaYbLdH;
        long jM8361XoBRSAaYbLdH2;
        long jM8239XoBRSAaYbLdHgw;
        long jM8306zyhKqkFVOX;
        if (this.f12435EcrQTnpuWeU.length == 0) {
            return;
        }
        parsableByteArray.m8246x6428a58a(8);
        int iM12545ixm = Atom.m12545ixm(parsableByteArray.m8268zyhKqkFVOX());
        if (iM12545ixm == 0) {
            str = (String) Assertions.m8066oBRSAaY(parsableByteArray.m8238RSAaY());
            str2 = (String) Assertions.m8066oBRSAaY(parsableByteArray.m8238RSAaY());
            long jM8239XoBRSAaYbLdHgw2 = parsableByteArray.m8239XoBRSAaYbLdHgw();
            jM8361XoBRSAaYbLdH = Util.m8361XoBRSAaYbLdH(parsableByteArray.m8239XoBRSAaYbLdHgw(), 1000000L, jM8239XoBRSAaYbLdHgw2);
            long j = this.f12436VOXoBRSAa;
            long j2 = j != -9223372036854775807L ? j + jM8361XoBRSAaYbLdH : -9223372036854775807L;
            jM8361XoBRSAaYbLdH2 = Util.m8361XoBRSAaYbLdH(parsableByteArray.m8239XoBRSAaYbLdHgw(), 1000L, jM8239XoBRSAaYbLdHgw2);
            jM8239XoBRSAaYbLdHgw = parsableByteArray.m8239XoBRSAaYbLdHgw();
            jM8306zyhKqkFVOX = j2;
        } else {
            if (iM12545ixm != 1) {
                Log.m8166puWeUzyhK("FragmentedMp4Extractor", "Skipping unsupported emsg version: " + iM12545ixm);
                return;
            }
            long jM8239XoBRSAaYbLdHgw3 = parsableByteArray.m8239XoBRSAaYbLdHgw();
            jM8306zyhKqkFVOX = Util.m8361XoBRSAaYbLdH(parsableByteArray.m8256YbLdHgw(), 1000000L, jM8239XoBRSAaYbLdHgw3);
            long jM8361XoBRSAaYbLdH3 = Util.m8361XoBRSAaYbLdH(parsableByteArray.m8239XoBRSAaYbLdHgw(), 1000L, jM8239XoBRSAaYbLdHgw3);
            long jM8239XoBRSAaYbLdHgw4 = parsableByteArray.m8239XoBRSAaYbLdHgw();
            str = (String) Assertions.m8066oBRSAaY(parsableByteArray.m8238RSAaY());
            str2 = (String) Assertions.m8066oBRSAaY(parsableByteArray.m8238RSAaY());
            jM8361XoBRSAaYbLdH2 = jM8361XoBRSAaYbLdH3;
            jM8239XoBRSAaYbLdHgw = jM8239XoBRSAaYbLdHgw4;
            jM8361XoBRSAaYbLdH = -9223372036854775807L;
        }
        String str3 = str;
        String str4 = str2;
        byte[] bArr = new byte[parsableByteArray.m8258zyhKqkFVOX()];
        parsableByteArray.m8227DjtfZs(bArr, 0, parsableByteArray.m8258zyhKqkFVOX());
        ParsableByteArray parsableByteArray2 = new ParsableByteArray(this.f12429DjtfZs.m12338zyhKqkFVOX(new EventMessage(str3, str4, jM8361XoBRSAaYbLdH2, jM8239XoBRSAaYbLdHgw, bArr)));
        int iM8258zyhKqkFVOX = parsableByteArray2.m8258zyhKqkFVOX();
        for (TrackOutput trackOutput : this.f12435EcrQTnpuWeU) {
            parsableByteArray2.m8246x6428a58a(0);
            trackOutput.mo11070RSAaYb(parsableByteArray2, iM8258zyhKqkFVOX);
        }
        if (jM8306zyhKqkFVOX == -9223372036854775807L) {
            this.f12444RSAaYbLdHgwGP.addLast(new MetadataSampleInfo(jM8361XoBRSAaYbLdH, true, iM8258zyhKqkFVOX));
            this.f12455AaYbLdHgwGPDjtfZ += iM8258zyhKqkFVOX;
            return;
        }
        if (!this.f12444RSAaYbLdHgwGP.isEmpty()) {
            this.f12444RSAaYbLdHgwGP.addLast(new MetadataSampleInfo(jM8306zyhKqkFVOX, false, iM8258zyhKqkFVOX));
            this.f12455AaYbLdHgwGPDjtfZ += iM8258zyhKqkFVOX;
            return;
        }
        TimestampAdjuster timestampAdjuster = this.f12452YbLdHgwGPDjtfZsN;
        if (timestampAdjuster != null && !timestampAdjuster.m8308qkFVOXoBRSAaY()) {
            this.f12444RSAaYbLdHgwGP.addLast(new MetadataSampleInfo(jM8306zyhKqkFVOX, false, iM8258zyhKqkFVOX));
            this.f12455AaYbLdHgwGPDjtfZ += iM8258zyhKqkFVOX;
            return;
        }
        TimestampAdjuster timestampAdjuster2 = this.f12452YbLdHgwGPDjtfZsN;
        if (timestampAdjuster2 != null) {
            jM8306zyhKqkFVOX = timestampAdjuster2.m8306zyhKqkFVOX(jM8306zyhKqkFVOX);
        }
        long j3 = jM8306zyhKqkFVOX;
        for (TrackOutput trackOutput2 : this.f12435EcrQTnpuWeU) {
            trackOutput2.mo9274jtfZsNJMlC(j3, 1, iM8258zyhKqkFVOX, 0, null);
        }
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m12624RSAaYbLdHgwGP() {
        int i;
        TrackOutput[] trackOutputArr = new TrackOutput[2];
        this.f12435EcrQTnpuWeU = trackOutputArr;
        TrackOutput trackOutput = this.f12433EcrQTnpuWeU;
        int i2 = 0;
        if (trackOutput != null) {
            trackOutputArr[0] = trackOutput;
            i = 1;
        } else {
            i = 0;
        }
        int i3 = 100;
        if ((this.f12428EcrQTnpuWeUzy & 4) != 0) {
            trackOutputArr[i] = this.f12441ZsNJMlCixm.mo9268RSAaYb(100, 5);
            i3 = 101;
            i++;
        }
        TrackOutput[] trackOutputArr2 = (TrackOutput[]) Util.m8329lCixm(this.f12435EcrQTnpuWeU, i);
        this.f12435EcrQTnpuWeU = trackOutputArr2;
        for (TrackOutput trackOutput2 : trackOutputArr2) {
            trackOutput2.mo11108oBRSAaY(f12427YbLdHgw);
        }
        this.f12446Cixm = new TrackOutput[this.f12431RSAaYb.size()];
        while (i2 < this.f12446Cixm.length) {
            TrackOutput trackOutputMo9268RSAaYb = this.f12441ZsNJMlCixm.mo9268RSAaYb(i3, 3);
            trackOutputMo9268RSAaYb.mo11108oBRSAaY((Format) this.f12431RSAaYb.get(i2));
            this.f12446Cixm[i2] = trackOutputMo9268RSAaYb;
            i2++;
            i3++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final boolean m12625sNJMlCixm(ExtractorInput extractorInput) throws ParserException {
        boolean z;
        int iMo11067EcrQTnpuWeUzy;
        TrackBundle trackBundleM12610qkFVOXoB = this.f12437RSAaY;
        Throwable th = null;
        if (trackBundleM12610qkFVOXoB == null) {
            trackBundleM12610qkFVOXoB = m12610qkFVOXoB(this.f12461oBRSAaY);
            if (trackBundleM12610qkFVOXoB == null) {
                int position = (int) (this.f12442sNJMlCixm - extractorInput.getPosition());
                if (position < 0) {
                    throw ParserException.m7662zyhKqkFVOX("Offset to end of mdat was negative.", null);
                }
                extractorInput.mo12091YbLdHgwGPDjtfZsN(position);
                m12616jtfZsNJMlC();
                return false;
            }
            int iM12636RSAaYb = (int) (trackBundleM12610qkFVOXoB.m12636RSAaYb() - extractorInput.getPosition());
            if (iM12636RSAaYb < 0) {
                Log.m8166puWeUzyhK("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                iM12636RSAaYb = 0;
            }
            extractorInput.mo12091YbLdHgwGPDjtfZsN(iM12636RSAaYb);
            this.f12437RSAaY = trackBundleM12610qkFVOXoB;
        }
        int i = 4;
        int i2 = 1;
        if (this.f12459OXoBRSAaYbL == 3) {
            int iM12644jtfZsNJMlC = trackBundleM12610qkFVOXoB.m12644jtfZsNJMlC();
            this.f12453LdHgwGPDjtfZsNJM = iM12644jtfZsNJMlC;
            if (trackBundleM12610qkFVOXoB.f12476jtfZsNJMlC < trackBundleM12610qkFVOXoB.f12471lCixm) {
                extractorInput.mo12091YbLdHgwGPDjtfZsN(iM12644jtfZsNJMlC);
                trackBundleM12610qkFVOXoB.m12639qkFVOXoB();
                if (!trackBundleM12610qkFVOXoB.m12641puWeUzyhK()) {
                    this.f12437RSAaY = null;
                }
                this.f12459OXoBRSAaYbL = 3;
                return true;
            }
            if (trackBundleM12610qkFVOXoB.f12469RSAaYb.f12567zyhKqkFVOX.f12538qkFVOXoBRSAaY == 1) {
                this.f12453LdHgwGPDjtfZsNJM = iM12644jtfZsNJMlC - 8;
                extractorInput.mo12091YbLdHgwGPDjtfZsN(8);
            }
            if ("audio/ac4".equals(trackBundleM12610qkFVOXoB.f12469RSAaYb.f12567zyhKqkFVOX.f12537jtfZsNJMlC.f7273zyhKq)) {
                this.f12462jtfZsNJMlC = trackBundleM12610qkFVOXoB.m12638lCixm(this.f12453LdHgwGPDjtfZsNJM, 7);
                Ac4Util.m12029zyhKqkFVOX(this.f12453LdHgwGPDjtfZsNJM, this.f12432fZsNJMl);
                trackBundleM12610qkFVOXoB.f12474zyhKqkFVOX.mo11070RSAaYb(this.f12432fZsNJMl, 7);
                this.f12462jtfZsNJMlC += 7;
            } else {
                this.f12462jtfZsNJMlC = trackBundleM12610qkFVOXoB.m12638lCixm(this.f12453LdHgwGPDjtfZsNJM, 0);
            }
            this.f12453LdHgwGPDjtfZsNJM += this.f12462jtfZsNJMlC;
            this.f12459OXoBRSAaYbL = 4;
            this.f12439zyhKqkFVO = 0;
        }
        Track track = trackBundleM12610qkFVOXoB.f12469RSAaYb.f12567zyhKqkFVOX;
        TrackOutput trackOutput = trackBundleM12610qkFVOXoB.f12474zyhKqkFVOX;
        long jM12646oBRSAaY = trackBundleM12610qkFVOXoB.m12646oBRSAaY();
        TimestampAdjuster timestampAdjuster = this.f12452YbLdHgwGPDjtfZsN;
        if (timestampAdjuster != null) {
            jM12646oBRSAaY = timestampAdjuster.m8306zyhKqkFVOX(jM12646oBRSAaY);
        }
        if (track.f12531fZsNJMl == 0) {
            z = 1;
            while (true) {
                int i3 = this.f12462jtfZsNJMlC;
                int i4 = this.f12453LdHgwGPDjtfZsNJM;
                if (i3 >= i4) {
                    break;
                }
                this.f12462jtfZsNJMlC += trackOutput.mo11067EcrQTnpuWeUzy(extractorInput, i4 - i3, false);
            }
        } else {
            byte[] bArrM8269oBRSAaY = this.f12458qkFVOXoBRSAaY.m8269oBRSAaY();
            bArrM8269oBRSAaY[0] = 0;
            bArrM8269oBRSAaY[1] = 0;
            bArrM8269oBRSAaY[2] = 0;
            int i5 = track.f12531fZsNJMl;
            int i6 = i5 + 1;
            int i7 = 4 - i5;
            while (this.f12462jtfZsNJMlC < this.f12453LdHgwGPDjtfZsNJM) {
                int i8 = this.f12439zyhKqkFVO;
                if (i8 == 0) {
                    extractorInput.readFully(bArrM8269oBRSAaY, i7, i6);
                    this.f12458qkFVOXoBRSAaY.m8246x6428a58a(0);
                    int iM8268zyhKqkFVOX = this.f12458qkFVOXoBRSAaY.m8268zyhKqkFVOX();
                    if (iM8268zyhKqkFVOX < i2) {
                        throw ParserException.m7662zyhKqkFVOX("Invalid NAL length", th);
                    }
                    this.f12439zyhKqkFVO = iM8268zyhKqkFVOX - 1;
                    this.f12456jtfZsNJMlC.m8246x6428a58a(0);
                    trackOutput.mo11070RSAaYb(this.f12456jtfZsNJMlC, i);
                    trackOutput.mo11070RSAaYb(this.f12458qkFVOXoBRSAaY, i2);
                    this.f12430lCixm = (this.f12446Cixm.length <= 0 || !NalUnitUtil.m8458qkFVOXoBRSAaY(track.f12537jtfZsNJMlC.f7273zyhKq, bArrM8269oBRSAaY[i])) ? 0 : i2;
                    this.f12462jtfZsNJMlC += 5;
                    this.f12453LdHgwGPDjtfZsNJM += i7;
                } else {
                    if (this.f12430lCixm) {
                        this.f12450puWeUzyhK.m8251sNJMlCixm(i8);
                        extractorInput.readFully(this.f12450puWeUzyhK.m8269oBRSAaY(), 0, this.f12439zyhKqkFVO);
                        trackOutput.mo11070RSAaYb(this.f12450puWeUzyhK, this.f12439zyhKqkFVO);
                        iMo11067EcrQTnpuWeUzy = this.f12439zyhKqkFVO;
                        int iM8459OXoBRSAaYbL = NalUnitUtil.m8459OXoBRSAaYbL(this.f12450puWeUzyhK.m8269oBRSAaY(), this.f12450puWeUzyhK.m8266qkFVOXoBRSAaY());
                        this.f12450puWeUzyhK.m8246x6428a58a("video/hevc".equals(track.f12537jtfZsNJMlC.f7273zyhKq) ? 1 : 0);
                        this.f12450puWeUzyhK.m8271Cixm(iM8459OXoBRSAaYbL);
                        CeaUtil.m12076zyhKqkFVOX(jM12646oBRSAaY, this.f12450puWeUzyhK, this.f12446Cixm);
                    } else {
                        iMo11067EcrQTnpuWeUzy = trackOutput.mo11067EcrQTnpuWeUzy(extractorInput, i8, false);
                    }
                    this.f12462jtfZsNJMlC += iMo11067EcrQTnpuWeUzy;
                    this.f12439zyhKqkFVO -= iMo11067EcrQTnpuWeUzy;
                    i2 = i2;
                    th = null;
                    i = 4;
                }
            }
            z = i2;
        }
        int iM12640ixm = trackBundleM12610qkFVOXoB.m12640ixm();
        TrackEncryptionBox trackEncryptionBoxM12645qkFVOXoBRSAaY = trackBundleM12610qkFVOXoB.m12645qkFVOXoBRSAaY();
        trackOutput.mo9274jtfZsNJMlC(jM12646oBRSAaY, iM12640ixm, this.f12453LdHgwGPDjtfZsNJM, 0, trackEncryptionBoxM12645qkFVOXoBRSAaY != null ? trackEncryptionBoxM12645qkFVOXoBRSAaY.f12542ixm : null);
        m12622sNJMlCixm(jM12646oBRSAaY);
        if (!trackBundleM12610qkFVOXoB.m12641puWeUzyhK()) {
            this.f12437RSAaY = null;
        }
        this.f12459OXoBRSAaYbL = 3;
        return z;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final void m12626ixm(Atom.LeafAtom leafAtom, long j) throws ParserException {
        if (!this.f12454zyhKq.isEmpty()) {
            ((Atom.ContainerAtom) this.f12454zyhKq.peek()).m12550oBRSAaY(leafAtom);
            return;
        }
        int i = leafAtom.f12378zyhKqkFVOX;
        if (i != 1936286840) {
            if (i == 1701671783) {
                m12623DjtfZsNJMl(leafAtom.f12382EcrQTnpuWeUzy);
            }
        } else {
            Pair pairM12605zyhKqkFVO = m12605zyhKqkFVO(leafAtom.f12382EcrQTnpuWeUzy, j);
            this.f12436VOXoBRSAa = ((Long) pairM12605zyhKqkFVO.first).longValue();
            this.f12441ZsNJMlCixm.mo9269lCixm((SeekMap) pairM12605zyhKqkFVO.second);
            this.f12438XoBRSAaYbLdHgw = true;
        }
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo10894ixm() {
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public void mo10895puWeUzyhK(ExtractorOutput extractorOutput) {
        this.f12441ZsNJMlCixm = (this.f12428EcrQTnpuWeUzy & 32) == 0 ? new SubtitleTranscodingExtractorOutput(extractorOutput, this.f12451zyhKqkFVOX) : extractorOutput;
        m12616jtfZsNJMlC();
        m12624RSAaYbLdHgwGP();
        Track track = this.f12448ixm;
        if (track != null) {
            this.f12461oBRSAaY.put(0, new TrackBundle(extractorOutput.mo9268RSAaYb(0, track.f12529EcrQTnpuWeUzy), new TrackSampleTable(this.f12448ixm, new long[0], new int[0], 0, new long[0], new int[0], 0L), new DefaultSampleValues(0, 0, 0, 0)));
            this.f12441ZsNJMlCixm.mo9270RSAaYbLdHgwGP();
        }
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo10896zyhKqkFVOX(long j, long j2) {
        int size = this.f12461oBRSAaY.size();
        for (int i = 0; i < size; i++) {
            ((TrackBundle) this.f12461oBRSAaY.valueAt(i)).m12642YbLdHgwGPDjtfZsN();
        }
        this.f12444RSAaYbLdHgwGP.clear();
        this.f12455AaYbLdHgwGPDjtfZ = 0;
        this.f12463hKqkFVOX = j2;
        this.f12454zyhKq.clear();
        m12616jtfZsNJMlC();
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final DefaultSampleValues m12627YbLdHgwGPDjtfZsN(SparseArray sparseArray, int i) {
        return sparseArray.size() == 1 ? (DefaultSampleValues) sparseArray.valueAt(0) : (DefaultSampleValues) Assertions.m8066oBRSAaY((DefaultSampleValues) sparseArray.get(i));
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public TnpuWeUzyhK mo10893lCixm() {
        return this.f12460zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final void m12629xm(Atom.ContainerAtom containerAtom) {
        int i = 0;
        Assertions.m8062puWeUzyhK(this.f12448ixm == null, "Unexpected moov box.");
        DrmInitData drmInitDataM12595DjtfZs = m12595DjtfZs(containerAtom.f12381ixm);
        Atom.ContainerAtom containerAtom2 = (Atom.ContainerAtom) Assertions.m8066oBRSAaY(containerAtom.m12548jtfZsNJMlC(1836475768));
        SparseArray sparseArray = new SparseArray();
        int size = containerAtom2.f12381ixm.size();
        long jM12615AaYbLdHgwGPDjtfZ = -9223372036854775807L;
        for (int i2 = 0; i2 < size; i2++) {
            Atom.LeafAtom leafAtom = (Atom.LeafAtom) containerAtom2.f12381ixm.get(i2);
            int i3 = leafAtom.f12378zyhKqkFVOX;
            if (i3 == 1953654136) {
                Pair pairM12611Cixm = m12611Cixm(leafAtom.f12382EcrQTnpuWeUzy);
                sparseArray.put(((Integer) pairM12611Cixm.first).intValue(), (DefaultSampleValues) pairM12611Cixm.second);
            } else if (i3 == 1835362404) {
                jM12615AaYbLdHgwGPDjtfZ = m12615AaYbLdHgwGPDjtfZ(leafAtom.f12382EcrQTnpuWeUzy);
            }
        }
        List listM12559RSAaY = AtomParsers.m12559RSAaY(containerAtom, new GaplessInfoHolder(), jM12615AaYbLdHgwGPDjtfZ, drmInitDataM12595DjtfZs, (this.f12428EcrQTnpuWeUzy & 16) != 0, false, new InterfaceC1631oBRSAaYbLdHgw() { // from class: com.dev47apps.obsdroidcam.ሩÐ㘂bṚÓ㜁L㠦dおHⰀìᵽg㒍wኪá㚏G㶾PᗪD㓭jᄢÇᮿt㒝âᡔÛ㭄fᲷÁዀàቮZ㿜èቖÙ㐫s㠂N㗟J㯺ÀᦦðᢞMⰕé㭊ú
            @Override // com.dev47apps.obsdroidcam.InterfaceC1631oBRSAaYbLdHgw
            public final Object apply(Object obj) {
                return this.f20649hKqkFVOX.m12631zyhKqkFVOX((Track) obj);
            }
        });
        int size2 = listM12559RSAaY.size();
        if (this.f12461oBRSAaY.size() != 0) {
            Assertions.m8065qkFVOXoBRSAaY(this.f12461oBRSAaY.size() == size2);
            while (i < size2) {
                TrackSampleTable trackSampleTable = (TrackSampleTable) listM12559RSAaY.get(i);
                Track track = trackSampleTable.f12567zyhKqkFVOX;
                ((TrackBundle) this.f12461oBRSAaY.get(track.f12535zyhKqkFVOX)).m12637fZsNJMl(trackSampleTable, m12627YbLdHgwGPDjtfZsN(sparseArray, track.f12535zyhKqkFVOX));
                i++;
            }
            return;
        }
        while (i < size2) {
            TrackSampleTable trackSampleTable2 = (TrackSampleTable) listM12559RSAaY.get(i);
            Track track2 = trackSampleTable2.f12567zyhKqkFVOX;
            this.f12461oBRSAaY.put(track2.f12535zyhKqkFVOX, new TrackBundle(this.f12441ZsNJMlCixm.mo9268RSAaYb(i, track2.f12529EcrQTnpuWeUzy), trackSampleTable2, m12627YbLdHgwGPDjtfZsN(sparseArray, track2.f12535zyhKqkFVOX)));
            this.f12449EcrQTnpuWeUz = Math.max(this.f12449EcrQTnpuWeUz, track2.f12539oBRSAaY);
            i++;
        }
        this.f12441ZsNJMlCixm.mo9270RSAaYbLdHgwGP();
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public boolean mo10897qkFVOXoBRSAaY(ExtractorInput extractorInput) {
        SniffFailure sniffFailureM12698EcrQTnpuWeUzy = Sniffer.m12698EcrQTnpuWeUzy(extractorInput);
        this.f12460zyhKqkFVOX = sniffFailureM12698EcrQTnpuWeUzy != null ? TnpuWeUzyhK.m22172hKqkFVOX(sniffFailureM12698EcrQTnpuWeUzy) : TnpuWeUzyhK.m22168AaYbLdHgwGPDjtfZ();
        return sniffFailureM12698EcrQTnpuWeUzy == null;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final void m12630OXoBRSAaYbL(Atom.ContainerAtom containerAtom) throws ParserException {
        int i = containerAtom.f12378zyhKqkFVOX;
        if (i == 1836019574) {
            m12629xm(containerAtom);
        } else if (i == 1836019558) {
            m12621lCixm(containerAtom);
        } else {
            if (this.f12454zyhKq.isEmpty()) {
                return;
            }
            ((Atom.ContainerAtom) this.f12454zyhKq.peek()).m12547RSAaYb(containerAtom);
        }
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public Track m12631zyhKqkFVOX(Track track) {
        return track;
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final void m12632VOXoBRSAaYb(ExtractorInput extractorInput) throws ParserException {
        int size = this.f12461oBRSAaY.size();
        long j = Long.MAX_VALUE;
        TrackBundle trackBundle = null;
        for (int i = 0; i < size; i++) {
            TrackFragment trackFragment = ((TrackBundle) this.f12461oBRSAaY.valueAt(i)).f12467EcrQTnpuWeUzy;
            if (trackFragment.f12549EcrQTnpuWeU) {
                long j2 = trackFragment.f12547RSAaYb;
                if (j2 < j) {
                    trackBundle = (TrackBundle) this.f12461oBRSAaY.valueAt(i);
                    j = j2;
                }
            }
        }
        if (trackBundle == null) {
            this.f12459OXoBRSAaYbL = 3;
            return;
        }
        int position = (int) (j - extractorInput.getPosition());
        if (position < 0) {
            throw ParserException.m7662zyhKqkFVOX("Offset to encryption data was negative.", null);
        }
        extractorInput.mo12091YbLdHgwGPDjtfZsN(position);
        trackBundle.f12467EcrQTnpuWeUzy.m12704EcrQTnpuWeUzy(extractorInput);
    }

    public FragmentedMp4Extractor(SubtitleParser.Factory factory, int i) {
        this(factory, i, null, null, TnpuWeUzyhK.m22168AaYbLdHgwGPDjtfZ(), null);
    }

    public FragmentedMp4Extractor(SubtitleParser.Factory factory, int i, TimestampAdjuster timestampAdjuster, Track track, List list, TrackOutput trackOutput) {
        this.f12451zyhKqkFVOX = factory;
        this.f12428EcrQTnpuWeUzy = i;
        this.f12452YbLdHgwGPDjtfZsN = timestampAdjuster;
        this.f12448ixm = track;
        this.f12431RSAaYb = Collections.unmodifiableList(list);
        this.f12433EcrQTnpuWeU = trackOutput;
        this.f12429DjtfZs = new EventMessageEncoder();
        this.f12445qkFVOXoB = new ParsableByteArray(16);
        this.f12456jtfZsNJMlC = new ParsableByteArray(NalUnitUtil.f8259zyhKqkFVOX);
        this.f12458qkFVOXoBRSAaY = new ParsableByteArray(5);
        this.f12450puWeUzyhK = new ParsableByteArray();
        byte[] bArr = new byte[16];
        this.f12434lCixm = bArr;
        this.f12432fZsNJMl = new ParsableByteArray(bArr);
        this.f12454zyhKq = new ArrayDeque();
        this.f12444RSAaYbLdHgwGP = new ArrayDeque();
        this.f12461oBRSAaY = new SparseArray();
        this.f12460zyhKqkFVOX = TnpuWeUzyhK.m22168AaYbLdHgwGPDjtfZ();
        this.f12449EcrQTnpuWeUz = -9223372036854775807L;
        this.f12463hKqkFVOX = -9223372036854775807L;
        this.f12436VOXoBRSAa = -9223372036854775807L;
        this.f12441ZsNJMlCixm = ExtractorOutput.f11815ixm;
        this.f12435EcrQTnpuWeU = new TrackOutput[0];
        this.f12446Cixm = new TrackOutput[0];
    }
}
