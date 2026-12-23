package androidx.media3.extractor.text.cea;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.text.Subtitle;
import androidx.media3.extractor.text.SubtitleInputBuffer;
import androidx.media3.extractor.text.SubtitleOutputBuffer;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.vungle.ads.internal.protos.Sdk;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class Cea608Decoder extends CeaDecoder {

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final long f12693DjtfZs;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final int f12694fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public List f12695EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final int f12696lCixm;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public byte f12697lCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public boolean f12699DjtfZsNJMl;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public List f12700RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public boolean f12702ixm;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final int f12704YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public boolean f12706AaYbLdHgwGPDjtfZ;

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public byte f12707xm;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public int f12708OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public int f12709zyhKqkFVOX;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public long f12710hKqkFVOX;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public static final int[] f12690EcrQTnpuWeUz = {11, 1, 3, 12, 14, 5, 7, 9};

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public static final int[] f12686VOXoBRSAa = {0, 4, 8, 12, 16, 20, 24, 28};

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static final int[] f12687RSAaY = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static final int[] f12691LdHgwGPDjtfZsNJM = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, Sdk.SDKError.Reason.AD_LOAD_FAIL_PLACEMENT_ID_MISMATCH_VALUE, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, 250, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 231, 247, Sdk.SDKError.Reason.INVALID_JSON_BID_PAYLOAD_VALUE, 241, 9632};

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static final int[] f12692jtfZsNJMlC = {174, 176, 189, 191, 8482, 162, 163, 9834, Sdk.SDKError.Reason.AD_LOAD_FAIL_EMPTY_BID_PAYLOAD_VALUE, 32, 232, Sdk.SDKError.Reason.PRIVACY_ICON_FALLBACK_ERROR_VALUE, 234, 238, 244, 251};

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static final int[] f12688zyhKqkFVO = {193, 201, 211, Sdk.SDKError.Reason.MRAID_JS_DOES_NOT_EXIST_VALUE, Sdk.SDKError.Reason.AD_RESPONSE_RETRY_AFTER_VALUE, 252, 8216, 161, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, 192, 194, 199, 200, Sdk.SDKError.Reason.AD_CONSUMED_VALUE, Sdk.SDKError.Reason.AD_IS_LOADING_VALUE, 235, Sdk.SDKError.Reason.AD_ALREADY_FAILED_VALUE, Sdk.SDKError.Reason.PLACEMENT_AD_TYPE_MISMATCH_VALUE, 239, Sdk.SDKError.Reason.PLACEMENT_SLEEP_VALUE, Sdk.SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE, 249, Sdk.SDKError.Reason.MRAID_JS_COPY_FAILED_VALUE, 171, 187};

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public static final int[] f12685lCixm = {195, Sdk.SDKError.Reason.INVALID_CSB_DATA_VALUE, Sdk.SDKError.Reason.AD_IS_PLAYING_VALUE, 204, 236, Sdk.SDKError.Reason.AD_NOT_LOADED_VALUE, 242, Sdk.SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE, 245, 123, 125, 92, 94, 95, 124, 126, 196, 228, Sdk.SDKError.Reason.INVALID_GZIP_BID_PAYLOAD_VALUE, 246, Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE, 165, 164, 9474, 197, 229, Sdk.SDKError.Reason.AD_RESPONSE_INVALID_TEMPLATE_TYPE_VALUE, 248, 9484, 9488, 9492, 9496};

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public static final boolean[] f12689ZsNJMlCixm = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final ParsableByteArray f12703puWeUzyhK = new ParsableByteArray();

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final ArrayList f12701qkFVOXoB = new ArrayList();

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public CueBuilder f12705zyhKq = new CueBuilder(0, 4);

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public int f12698sNJMlCixm = 0;

    public static final class CueBuilder {

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f12712RSAaYb;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public int f12714puWeUzyhK;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public int f12716jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public int f12717qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f12718oBRSAaY;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final List f12715zyhKqkFVOX = new ArrayList();

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final List f12711EcrQTnpuWeUzy = new ArrayList();

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final StringBuilder f12713ixm = new StringBuilder();

        public static class CueStyle {

            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public final boolean f12719EcrQTnpuWeUzy;

            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
            public int f12720ixm;

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public final int f12721zyhKqkFVOX;

            public CueStyle(int i, boolean z, int i2) {
                this.f12721zyhKqkFVOX = i;
                this.f12719EcrQTnpuWeUzy = z;
                this.f12720ixm = i2;
            }
        }

        public CueBuilder(int i, int i2) {
            m12845fZsNJMl(i);
            this.f12714puWeUzyhK = i2;
        }

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public static void m12839RSAaYbLdHgwGP(SpannableStringBuilder spannableStringBuilder, int i, int i2) {
            spannableStringBuilder.setSpan(new StyleSpan(2), i, i2, 33);
        }

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public static void m12842zyhKq(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3) {
            if (i3 == -1) {
                return;
            }
            spannableStringBuilder.setSpan(new ForegroundColorSpan(i3), i, i2, 33);
        }

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public static void m12843zyhKqkFVOX(SpannableStringBuilder spannableStringBuilder, int i, int i2) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i, i2, 33);
        }

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public void m12844DjtfZs(int i) {
            this.f12717qkFVOXoBRSAaY = i;
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public void m12845fZsNJMl(int i) {
            this.f12717qkFVOXoBRSAaY = i;
            this.f12715zyhKqkFVOX.clear();
            this.f12711EcrQTnpuWeUzy.clear();
            this.f12713ixm.setLength(0);
            this.f12712RSAaYb = 15;
            this.f12718oBRSAaY = 0;
            this.f12716jtfZsNJMlC = 0;
        }

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public void m12846EcrQTnpuWeU(int i, boolean z) {
            this.f12715zyhKqkFVOX.add(new CueStyle(i, z, this.f12713ixm.length()));
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public boolean m12847lCixm() {
            return this.f12715zyhKqkFVOX.isEmpty() && this.f12711EcrQTnpuWeUzy.isEmpty() && this.f12713ixm.length() == 0;
        }

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public void m12848qkFVOXoB(int i) {
            this.f12714puWeUzyhK = i;
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final SpannableString m12849puWeUzyhK() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f12713ixm);
            int length = spannableStringBuilder.length();
            int i = -1;
            int i2 = -1;
            int i3 = -1;
            int i4 = -1;
            int i5 = 0;
            int i6 = 0;
            boolean z = false;
            while (i5 < this.f12715zyhKqkFVOX.size()) {
                CueStyle cueStyle = (CueStyle) this.f12715zyhKqkFVOX.get(i5);
                boolean z2 = cueStyle.f12719EcrQTnpuWeUzy;
                int i7 = cueStyle.f12721zyhKqkFVOX;
                if (i7 != 8) {
                    boolean z3 = i7 == 7;
                    if (i7 != 7) {
                        i4 = Cea608Decoder.f12687RSAaY[i7];
                    }
                    z = z3;
                }
                int i8 = cueStyle.f12720ixm;
                i5++;
                if (i8 != (i5 < this.f12715zyhKqkFVOX.size() ? ((CueStyle) this.f12715zyhKqkFVOX.get(i5)).f12720ixm : length)) {
                    if (i != -1 && !z2) {
                        m12843zyhKqkFVOX(spannableStringBuilder, i, i8);
                        i = -1;
                    } else if (i == -1 && z2) {
                        i = i8;
                    }
                    if (i2 != -1 && !z) {
                        m12839RSAaYbLdHgwGP(spannableStringBuilder, i2, i8);
                        i2 = -1;
                    } else if (i2 == -1 && z) {
                        i2 = i8;
                    }
                    if (i4 != i3) {
                        m12842zyhKq(spannableStringBuilder, i6, i8, i3);
                        i3 = i4;
                        i6 = i8;
                    }
                }
            }
            if (i != -1 && i != length) {
                m12843zyhKqkFVOX(spannableStringBuilder, i, length);
            }
            if (i2 != -1 && i2 != length) {
                m12839RSAaYbLdHgwGP(spannableStringBuilder, i2, length);
            }
            if (i6 != length) {
                m12842zyhKq(spannableStringBuilder, i6, length, i3);
            }
            return new SpannableString(spannableStringBuilder);
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public void m12850YbLdHgwGPDjtfZsN() {
            this.f12711EcrQTnpuWeUzy.add(m12849puWeUzyhK());
            this.f12713ixm.setLength(0);
            this.f12715zyhKqkFVOX.clear();
            int iMin = Math.min(this.f12714puWeUzyhK, this.f12712RSAaYb);
            while (this.f12711EcrQTnpuWeUzy.size() >= iMin) {
                this.f12711EcrQTnpuWeUzy.remove(0);
            }
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public void m12851jtfZsNJMlC() {
            int length = this.f12713ixm.length();
            if (length > 0) {
                this.f12713ixm.delete(length - 1, length);
                for (int size = this.f12715zyhKqkFVOX.size() - 1; size >= 0; size--) {
                    CueStyle cueStyle = (CueStyle) this.f12715zyhKqkFVOX.get(size);
                    int i = cueStyle.f12720ixm;
                    if (i != length) {
                        return;
                    }
                    cueStyle.f12720ixm = i - 1;
                }
            }
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public Cue m12852qkFVOXoBRSAaY(int i) {
            float f;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i2 = 0; i2 < this.f12711EcrQTnpuWeUzy.size(); i2++) {
                spannableStringBuilder.append((CharSequence) this.f12711EcrQTnpuWeUzy.get(i2));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) m12849puWeUzyhK());
            if (spannableStringBuilder.length() == 0) {
                return null;
            }
            int i3 = this.f12718oBRSAaY + this.f12716jtfZsNJMlC;
            int length = (32 - i3) - spannableStringBuilder.length();
            int i4 = i3 - length;
            if (i == Integer.MIN_VALUE) {
                i = (this.f12717qkFVOXoBRSAaY != 2 || (Math.abs(i4) >= 3 && length >= 0)) ? (this.f12717qkFVOXoBRSAaY != 2 || i4 <= 0) ? 0 : 2 : 1;
            }
            if (i != 1) {
                if (i == 2) {
                    i3 = 32 - length;
                }
                f = ((i3 / 32.0f) * 0.8f) + 0.1f;
            } else {
                f = 0.5f;
            }
            int i5 = this.f12712RSAaYb;
            if (i5 > 7) {
                i5 -= 17;
            } else if (this.f12717qkFVOXoBRSAaY == 1) {
                i5 -= this.f12714puWeUzyhK - 1;
            }
            return new Cue.Builder().m8035RSAaYbLdHgwGP(spannableStringBuilder).m8032EcrQTnpuWeU(Layout.Alignment.ALIGN_NORMAL).m8038puWeUzyhK(i5, 1).m8040YbLdHgwGPDjtfZsN(f).m8029DjtfZs(i).m8039zyhKqkFVOX();
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public void m12853oBRSAaY(char c) {
            if (this.f12713ixm.length() < 32) {
                this.f12713ixm.append(c);
            }
        }
    }

    public Cea608Decoder(String str, int i, long j) {
        if (j != -9223372036854775807L) {
            Assertions.m8063zyhKqkFVOX(j >= 16000);
            this.f12693DjtfZs = j * 1000;
        } else {
            this.f12693DjtfZs = -9223372036854775807L;
        }
        this.f12696lCixm = "application/x-mp4-cea-608".equals(str) ? 2 : 3;
        if (i == 1) {
            this.f12704YbLdHgwGPDjtfZsN = 0;
            this.f12694fZsNJMl = 0;
        } else if (i == 2) {
            this.f12704YbLdHgwGPDjtfZsN = 1;
            this.f12694fZsNJMl = 0;
        } else if (i == 3) {
            this.f12704YbLdHgwGPDjtfZsN = 0;
            this.f12694fZsNJMl = 1;
        } else if (i != 4) {
            Log.m8166puWeUzyhK("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
            this.f12704YbLdHgwGPDjtfZsN = 0;
            this.f12694fZsNJMl = 0;
        } else {
            this.f12704YbLdHgwGPDjtfZsN = 1;
            this.f12694fZsNJMl = 1;
        }
        m12836VOXoBRSAaYb(0);
        m12821xb13f1487();
        this.f12706AaYbLdHgwGPDjtfZ = true;
        this.f12710hKqkFVOX = -9223372036854775807L;
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public static boolean m12803lCixm(byte b, byte b2) {
        return (b & 246) == 20 && (b2 & 240) == 32;
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public static boolean m12804EcrQTnpuWeU(byte b) {
        return (b & 240) == 16;
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public static boolean m12805XoBRSAaYbLdHgw(byte b) {
        return (b & 246) == 20;
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static boolean m12806zyhKqkFVO(byte b, byte b2) {
        return (b & 247) == 17 && (b2 & 240) == 32;
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public static boolean m12807eUzyhK(byte b, byte b2) {
        return (b & 247) == 17 && (b2 & 240) == 48;
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public static boolean m12808ZsNJMlCixm(byte b, byte b2) {
        return (b & 240) == 16 && (b2 & 192) == 64;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public static char m12809sNJMlCixm(byte b) {
        return (char) f12685lCixm[b & 31];
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static char m12810DjtfZsNJMl(byte b) {
        return (char) f12691LdHgwGPDjtfZsNJM[(b & 127) - 32];
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public static boolean m12811OXoBRSAa(byte b, byte b2) {
        return (b & 247) == 23 && b2 >= 33 && b2 <= 35;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public static int m12812ixm(byte b) {
        return (b >> 3) & 1;
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public static boolean m12813YbLdHgw(byte b) {
        return 1 <= b && b <= 15;
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static boolean m12814LdHgwGPDjtfZsNJM(byte b) {
        return (b & 224) == 0;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public static char m12815AaYbLdHgwGPDjtfZ(byte b, byte b2) {
        return (b & 1) == 0 ? m12816xm(b2) : m12809sNJMlCixm(b2);
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static char m12816xm(byte b) {
        return (char) f12688zyhKqkFVO[b & 31];
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static boolean m12818jtfZsNJMlC(byte b, byte b2) {
        return (b & 246) == 18 && (b2 & 224) == 32;
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public static char m12819hKqkFVOX(byte b) {
        return (char) f12692jtfZsNJMlC[b & 15];
    }

    @Override // androidx.media3.extractor.text.cea.CeaDecoder, androidx.media3.decoder.Decoder
    public void flush() {
        super.flush();
        this.f12700RSAaYbLdHgwGP = null;
        this.f12695EcrQTnpuWeU = null;
        m12836VOXoBRSAaYb(0);
        m12830sNJMlCixm(4);
        m12821xb13f1487();
        this.f12699DjtfZsNJMl = false;
        this.f12702ixm = false;
        this.f12697lCixm = (byte) 0;
        this.f12707xm = (byte) 0;
        this.f12698sNJMlCixm = 0;
        this.f12706AaYbLdHgwGPDjtfZ = true;
        this.f12710hKqkFVOX = -9223372036854775807L;
    }

    @Override // androidx.media3.decoder.Decoder
    public String getName() {
        return "Cea608Decoder";
    }

    @Override // androidx.media3.extractor.text.cea.CeaDecoder, androidx.media3.extractor.text.SubtitleDecoder
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public /* bridge */ /* synthetic */ void mo12777RSAaYb(long j) {
        super.mo12777RSAaYb(j);
    }

    @Override // androidx.media3.extractor.text.cea.CeaDecoder
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public /* bridge */ /* synthetic */ SubtitleInputBuffer mo8792oBRSAaY() {
        return super.mo8792oBRSAaY();
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final void m12821xb13f1487() {
        this.f12705zyhKq.m12845fZsNJMl(this.f12709zyhKqkFVOX);
        this.f12701qkFVOXoB.clear();
        this.f12701qkFVOXoB.add(this.f12705zyhKq);
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final void m12822OXoBRS(byte b, byte b2) {
        if (m12813YbLdHgw(b)) {
            this.f12706AaYbLdHgwGPDjtfZ = false;
            return;
        }
        if (m12805XoBRSAaYbLdHgw(b)) {
            if (b2 != 32 && b2 != 47) {
                switch (b2) {
                    case 37:
                    case 38:
                    case 39:
                        break;
                    default:
                        switch (b2) {
                            case 42:
                            case 43:
                                this.f12706AaYbLdHgwGPDjtfZ = false;
                                break;
                        }
                        return;
                }
            }
            this.f12706AaYbLdHgwGPDjtfZ = true;
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0063  */
    @Override // androidx.media3.extractor.text.cea.CeaDecoder
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public void mo12823lCixm(SubtitleInputBuffer subtitleInputBuffer) {
        boolean z;
        ByteBuffer byteBuffer = (ByteBuffer) Assertions.m8066oBRSAaY(subtitleInputBuffer.f8649RSAaY);
        this.f12703puWeUzyhK.m8248YbLdHgwGPDjtfZsN(byteBuffer.array(), byteBuffer.limit());
        boolean z2 = false;
        while (true) {
            int iM8258zyhKqkFVOX = this.f12703puWeUzyhK.m8258zyhKqkFVOX();
            int i = this.f12696lCixm;
            if (iM8258zyhKqkFVOX < i) {
                break;
            }
            int iM8236EcrQTnpuWeU = i == 2 ? -4 : this.f12703puWeUzyhK.m8236EcrQTnpuWeU();
            int iM8236EcrQTnpuWeU2 = this.f12703puWeUzyhK.m8236EcrQTnpuWeU();
            int iM8236EcrQTnpuWeU3 = this.f12703puWeUzyhK.m8236EcrQTnpuWeU();
            if ((iM8236EcrQTnpuWeU & 2) == 0 && (iM8236EcrQTnpuWeU & 1) == this.f12694fZsNJMl) {
                byte b = (byte) (iM8236EcrQTnpuWeU2 & 127);
                byte b2 = (byte) (iM8236EcrQTnpuWeU3 & 127);
                if (b != 0 || b2 != 0) {
                    boolean z3 = this.f12699DjtfZsNJMl;
                    if ((iM8236EcrQTnpuWeU & 4) == 4) {
                        boolean[] zArr = f12689ZsNJMlCixm;
                        if (zArr[iM8236EcrQTnpuWeU2] && zArr[iM8236EcrQTnpuWeU3]) {
                            z = true;
                        } else {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                    this.f12699DjtfZsNJMl = z;
                    if (!m12831Cixm(z, b, b2)) {
                        if (this.f12699DjtfZsNJMl) {
                            m12822OXoBRS(b, b2);
                            if (this.f12706AaYbLdHgwGPDjtfZ && m12828YbLdHgwGPDjtfZsN(b)) {
                                if (!m12814LdHgwGPDjtfZsNJM(b)) {
                                    this.f12705zyhKq.m12853oBRSAaY(m12810DjtfZsNJMl(b));
                                    if ((b2 & 224) != 0) {
                                        this.f12705zyhKq.m12853oBRSAaY(m12810DjtfZsNJMl(b2));
                                    }
                                } else if (m12807eUzyhK(b, b2)) {
                                    this.f12705zyhKq.m12853oBRSAaY(m12819hKqkFVOX(b2));
                                } else if (m12818jtfZsNJMlC(b, b2)) {
                                    this.f12705zyhKq.m12851jtfZsNJMlC();
                                    this.f12705zyhKq.m12853oBRSAaY(m12815AaYbLdHgwGPDjtfZ(b, b2));
                                } else if (m12806zyhKqkFVO(b, b2)) {
                                    m12832EcrQTnpuWeUz(b2);
                                } else if (m12808ZsNJMlCixm(b, b2)) {
                                    m12826RSAaY(b, b2);
                                } else if (m12811OXoBRSAa(b, b2)) {
                                    this.f12705zyhKq.f12716jtfZsNJMlC = b2 - 32;
                                } else if (m12803lCixm(b, b2)) {
                                    m12825VOXoBRSAa(b2);
                                }
                                z2 = true;
                            }
                        } else if (z3) {
                            m12821xb13f1487();
                            z2 = true;
                        }
                    }
                }
            }
        }
        if (z2) {
            int i2 = this.f12709zyhKqkFVOX;
            if (i2 == 1 || i2 == 3) {
                this.f12700RSAaYbLdHgwGP = m12827lCixm();
                this.f12710hKqkFVOX = m12892qkFVOXoB();
            }
        }
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public final boolean m12824zyhKq() {
        return (this.f12693DjtfZs == -9223372036854775807L || this.f12710hKqkFVOX == -9223372036854775807L || m12892qkFVOXoB() - this.f12710hKqkFVOX < this.f12693DjtfZs) ? false : true;
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final void m12825VOXoBRSAa(byte b) {
        if (b == 32) {
            m12836VOXoBRSAaYb(2);
            return;
        }
        if (b == 41) {
            m12836VOXoBRSAaYb(3);
            return;
        }
        switch (b) {
            case 37:
                m12836VOXoBRSAaYb(1);
                m12830sNJMlCixm(2);
                break;
            case 38:
                m12836VOXoBRSAaYb(1);
                m12830sNJMlCixm(3);
                break;
            case 39:
                m12836VOXoBRSAaYb(1);
                m12830sNJMlCixm(4);
                break;
            default:
                int i = this.f12709zyhKqkFVOX;
                if (i != 0) {
                    if (b != 33) {
                        switch (b) {
                            case 44:
                                this.f12700RSAaYbLdHgwGP = Collections.EMPTY_LIST;
                                if (i == 1 || i == 3) {
                                    m12821xb13f1487();
                                }
                                break;
                            case 45:
                                if (i == 1 && !this.f12705zyhKq.m12847lCixm()) {
                                    this.f12705zyhKq.m12850YbLdHgwGPDjtfZsN();
                                    break;
                                }
                                break;
                            case 46:
                                m12821xb13f1487();
                                break;
                            case 47:
                                this.f12700RSAaYbLdHgwGP = m12827lCixm();
                                m12821xb13f1487();
                                break;
                        }
                    } else {
                        this.f12705zyhKq.m12851jtfZsNJMlC();
                        break;
                    }
                }
                break;
        }
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final void m12826RSAaY(byte b, byte b2) {
        int i = f12690EcrQTnpuWeUz[b & 7];
        if ((b2 & 32) != 0) {
            i++;
        }
        if (i != this.f12705zyhKq.f12712RSAaYb) {
            if (this.f12709zyhKqkFVOX != 1 && !this.f12705zyhKq.m12847lCixm()) {
                CueBuilder cueBuilder = new CueBuilder(this.f12709zyhKqkFVOX, this.f12708OXoBRSAaYbL);
                this.f12705zyhKq = cueBuilder;
                this.f12701qkFVOXoB.add(cueBuilder);
            }
            this.f12705zyhKq.f12712RSAaYb = i;
        }
        boolean z = (b2 & 16) == 16;
        boolean z2 = (b2 & 1) == 1;
        int i2 = (b2 >> 1) & 7;
        this.f12705zyhKq.m12846EcrQTnpuWeU(z ? 8 : i2, z2);
        if (z) {
            this.f12705zyhKq.f12718oBRSAaY = f12686VOXoBRSAa[i2];
        }
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final List m12827lCixm() {
        int size = this.f12701qkFVOXoB.size();
        ArrayList arrayList = new ArrayList(size);
        int iMin = 2;
        for (int i = 0; i < size; i++) {
            Cue cueM12852qkFVOXoBRSAaY = ((CueBuilder) this.f12701qkFVOXoB.get(i)).m12852qkFVOXoBRSAaY(BRSAaYbLdHgw.MUTABLE_FLAG_MASK);
            arrayList.add(cueM12852qkFVOXoBRSAaY);
            if (cueM12852qkFVOXoBRSAaY != null) {
                iMin = Math.min(iMin, cueM12852qkFVOXoBRSAaY.f8073lCixm);
            }
        }
        ArrayList arrayList2 = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            Cue cue = (Cue) arrayList.get(i2);
            if (cue != null) {
                if (cue.f8073lCixm != iMin) {
                    cue = (Cue) Assertions.m8066oBRSAaY(((CueBuilder) this.f12701qkFVOXoB.get(i2)).m12852qkFVOXoBRSAaY(iMin));
                }
                arrayList2.add(cue);
            }
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public final boolean m12828YbLdHgwGPDjtfZsN(byte b) {
        if (m12814LdHgwGPDjtfZsNJM(b)) {
            this.f12698sNJMlCixm = m12812ixm(b);
        }
        return this.f12698sNJMlCixm == this.f12704YbLdHgwGPDjtfZsN;
    }

    @Override // androidx.media3.extractor.text.cea.CeaDecoder
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public /* bridge */ /* synthetic */ void mo8791qkFVOXoBRSAaY(SubtitleInputBuffer subtitleInputBuffer) {
        super.mo8791qkFVOXoBRSAaY(subtitleInputBuffer);
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final void m12830sNJMlCixm(int i) {
        this.f12708OXoBRSAaYbL = i;
        this.f12705zyhKq.m12848qkFVOXoB(i);
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final boolean m12831Cixm(boolean z, byte b, byte b2) {
        if (!z || !m12804EcrQTnpuWeU(b)) {
            this.f12702ixm = false;
        } else {
            if (this.f12702ixm && this.f12697lCixm == b && this.f12707xm == b2) {
                this.f12702ixm = false;
                return true;
            }
            this.f12702ixm = true;
            this.f12697lCixm = b;
            this.f12707xm = b2;
        }
        return false;
    }

    @Override // androidx.media3.extractor.text.cea.CeaDecoder, androidx.media3.decoder.Decoder
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public void mo8789ixm() {
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final void m12832EcrQTnpuWeUz(byte b) {
        this.f12705zyhKq.m12853oBRSAaY(' ');
        this.f12705zyhKq.m12846EcrQTnpuWeU((b >> 1) & 7, (b & 1) == 1);
    }

    @Override // androidx.media3.extractor.text.cea.CeaDecoder
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public Subtitle mo12833puWeUzyhK() {
        List list = this.f12700RSAaYbLdHgwGP;
        this.f12695EcrQTnpuWeU = list;
        return new CeaSubtitle((List) Assertions.m8066oBRSAaY(list));
    }

    @Override // androidx.media3.extractor.text.cea.CeaDecoder, androidx.media3.decoder.Decoder
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public SubtitleOutputBuffer mo8790zyhKqkFVOX() {
        SubtitleOutputBuffer subtitleOutputBufferM12890DjtfZs;
        SubtitleOutputBuffer subtitleOutputBufferMo8790zyhKqkFVOX = super.mo8790zyhKqkFVOX();
        if (subtitleOutputBufferMo8790zyhKqkFVOX != null) {
            return subtitleOutputBufferMo8790zyhKqkFVOX;
        }
        if (!m12824zyhKq() || (subtitleOutputBufferM12890DjtfZs = m12890DjtfZs()) == null) {
            return null;
        }
        this.f12700RSAaYbLdHgwGP = Collections.EMPTY_LIST;
        this.f12710hKqkFVOX = -9223372036854775807L;
        subtitleOutputBufferM12890DjtfZs.m12791xm(m12892qkFVOXoB(), mo12833puWeUzyhK(), Long.MAX_VALUE);
        return subtitleOutputBufferM12890DjtfZs;
    }

    @Override // androidx.media3.extractor.text.cea.CeaDecoder
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public boolean mo12835zyhKq() {
        return this.f12700RSAaYbLdHgwGP != this.f12695EcrQTnpuWeU;
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final void m12836VOXoBRSAaYb(int i) {
        int i2 = this.f12709zyhKqkFVOX;
        if (i2 == i) {
            return;
        }
        this.f12709zyhKqkFVOX = i;
        if (i == 3) {
            for (int i3 = 0; i3 < this.f12701qkFVOXoB.size(); i3++) {
                ((CueBuilder) this.f12701qkFVOXoB.get(i3)).m12844DjtfZs(i);
            }
            return;
        }
        m12821xb13f1487();
        if (i2 == 3 || i == 1 || i == 0) {
            this.f12700RSAaYbLdHgwGP = Collections.EMPTY_LIST;
        }
    }
}
