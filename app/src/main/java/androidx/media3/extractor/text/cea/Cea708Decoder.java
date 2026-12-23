package androidx.media3.extractor.text.cea;

import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.media3.common.text.Cue;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.CodecSpecificDataUtil;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.extractor.text.Subtitle;
import androidx.media3.extractor.text.SubtitleInputBuffer;
import androidx.media3.extractor.text.SubtitleOutputBuffer;
import com.applovin.shadow.okio.Utf8;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class Cea708Decoder extends CeaDecoder {

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final int f12722DjtfZs;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public List f12724EcrQTnpuWeU;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public List f12726RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final CueInfoBuilder[] f12727qkFVOXoB;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final boolean f12729YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public CueInfoBuilder f12730zyhKq;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public int f12731OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public DtvCcPacket f12732zyhKqkFVOX;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final ParsableByteArray f12728puWeUzyhK = new ParsableByteArray();

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final ParsableBitArray f12725lCixm = new ParsableBitArray();

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public int f12723fZsNJMl = -1;

    public static final class Cea708CueInfo {

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public static final Comparator f12733ixm = new Comparator() { // from class: androidx.media3.extractor.text.cea.㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Integer.compare(((Cea708Decoder.Cea708CueInfo) obj2).f12734EcrQTnpuWeUzy, ((Cea708Decoder.Cea708CueInfo) obj).f12734EcrQTnpuWeUzy);
            }
        };

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final int f12734EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Cue f12735zyhKqkFVOX;

        public Cea708CueInfo(CharSequence charSequence, Layout.Alignment alignment, float f, int i, int i2, float f2, int i3, float f3, boolean z, int i4, int i5) {
            Cue.Builder builderM8041zyhKq = new Cue.Builder().m8035RSAaYbLdHgwGP(charSequence).m8032EcrQTnpuWeU(alignment).m8038puWeUzyhK(f, i).m8033lCixm(i2).m8040YbLdHgwGPDjtfZsN(f2).m8029DjtfZs(i3).m8041zyhKq(f3);
            if (z) {
                builderM8041zyhKq.m8034DjtfZsNJMl(i4);
            }
            this.f12735zyhKqkFVOX = builderM8041zyhKq.m8039zyhKqkFVOX();
            this.f12734EcrQTnpuWeUzy = i5;
        }
    }

    public static final class CueInfoBuilder {

        /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
        public static final int[] f12736lCixm;

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public static final int[] f12737VOXoBRSAa;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public static final boolean[] f12738RSAaY;

        /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
        public static final int[] f12739zyhKqkFVO;

        /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
        public static final int f12740sNJMlCixm;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public static final int[] f12741EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public static final int[] f12742LdHgwGPDjtfZsNJM;

        /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
        public static final int f12743AaYbLdHgwGPDjtfZ;

        /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
        public static final int f12744xm = m12873puWeUzyhK(2, 2, 2, 0);

        /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
        public static final int[] f12745jtfZsNJMlC;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public static final int[] f12746hKqkFVOX;

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public int f12748DjtfZs;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public boolean f12749RSAaYb;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public int f12750fZsNJMl;

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public int f12751EcrQTnpuWeU;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public int f12752lCixm;

        /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
        public int f12753lCixm;

        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
        public int f12754DjtfZsNJMl;

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public int f12755RSAaYbLdHgwGP;

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public int f12756qkFVOXoB;

        /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
        public int f12757ixm;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public boolean f12758ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public int f12759puWeUzyhK;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public int f12761YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public int f12762zyhKq;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public boolean f12763jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public int f12764qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public int f12765OXoBRSAaYbL;

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public int f12766zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f12767oBRSAaY;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final List f12760zyhKqkFVOX = new ArrayList();

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final SpannableStringBuilder f12747EcrQTnpuWeUzy = new SpannableStringBuilder();

        static {
            int iM12873puWeUzyhK = m12873puWeUzyhK(0, 0, 0, 0);
            f12740sNJMlCixm = iM12873puWeUzyhK;
            int iM12873puWeUzyhK2 = m12873puWeUzyhK(0, 0, 0, 3);
            f12743AaYbLdHgwGPDjtfZ = iM12873puWeUzyhK2;
            f12746hKqkFVOX = new int[]{0, 0, 0, 0, 0, 2, 0};
            f12741EcrQTnpuWeUz = new int[]{0, 0, 0, 0, 0, 0, 2};
            f12737VOXoBRSAa = new int[]{3, 3, 3, 3, 3, 3, 1};
            f12738RSAaY = new boolean[]{false, false, false, true, true, true, false};
            f12742LdHgwGPDjtfZsNJM = new int[]{iM12873puWeUzyhK, iM12873puWeUzyhK2, iM12873puWeUzyhK, iM12873puWeUzyhK, iM12873puWeUzyhK2, iM12873puWeUzyhK, iM12873puWeUzyhK};
            f12745jtfZsNJMlC = new int[]{0, 1, 2, 3, 4, 3, 4};
            f12739zyhKqkFVO = new int[]{0, 0, 0, 0, 0, 3, 3};
            f12736lCixm = new int[]{iM12873puWeUzyhK, iM12873puWeUzyhK, iM12873puWeUzyhK, iM12873puWeUzyhK, iM12873puWeUzyhK, iM12873puWeUzyhK2, iM12873puWeUzyhK2};
        }

        public CueInfoBuilder() {
            m12876DjtfZs();
        }

        /* JADX WARN: Code duplicated, block: B:9:0x001b  */
        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public static int m12873puWeUzyhK(int i, int i2, int i3, int i4) {
            int i5;
            Assertions.m8061ixm(i, 0, 4);
            Assertions.m8061ixm(i2, 0, 4);
            Assertions.m8061ixm(i3, 0, 4);
            Assertions.m8061ixm(i4, 0, 4);
            if (i4 == 0 || i4 == 1) {
                i5 = 255;
            } else if (i4 == 2) {
                i5 = 127;
            } else if (i4 != 3) {
                i5 = 255;
            } else {
                i5 = 0;
            }
            return Color.argb(i5, i > 1 ? 255 : 0, i2 > 1 ? 255 : 0, i3 > 1 ? 255 : 0);
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public static int m12874qkFVOXoBRSAaY(int i, int i2, int i3) {
            return m12873puWeUzyhK(i, i2, i3, 0);
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void m12875EcrQTnpuWeUzy() {
            int length = this.f12747EcrQTnpuWeUzy.length();
            if (length > 0) {
                this.f12747EcrQTnpuWeUzy.delete(length - 1, length);
            }
        }

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public void m12876DjtfZs() {
            m12889oBRSAaY();
            this.f12758ixm = false;
            this.f12749RSAaYb = false;
            this.f12767oBRSAaY = 4;
            this.f12763jtfZsNJMlC = false;
            this.f12764qkFVOXoBRSAaY = 0;
            this.f12759puWeUzyhK = 0;
            this.f12752lCixm = 0;
            this.f12750fZsNJMl = 15;
            this.f12761YbLdHgwGPDjtfZsN = 0;
            this.f12748DjtfZs = 0;
            this.f12756qkFVOXoB = 0;
            int i = f12740sNJMlCixm;
            this.f12762zyhKq = i;
            this.f12765OXoBRSAaYbL = f12744xm;
            this.f12757ixm = i;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public SpannableString m12877RSAaYb() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.f12747EcrQTnpuWeUzy);
            int length = spannableStringBuilder.length();
            if (length > 0) {
                if (this.f12755RSAaYbLdHgwGP != -1) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), this.f12755RSAaYbLdHgwGP, length, 33);
                }
                if (this.f12751EcrQTnpuWeU != -1) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), this.f12751EcrQTnpuWeU, length, 33);
                }
                if (this.f12766zyhKqkFVOX != -1) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(this.f12765OXoBRSAaYbL), this.f12766zyhKqkFVOX, length, 33);
                }
                if (this.f12754DjtfZsNJMl != -1) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(this.f12757ixm), this.f12754DjtfZsNJMl, length, 33);
                }
            }
            return new SpannableString(spannableStringBuilder);
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public boolean m12878fZsNJMl() {
            if (m12880lCixm()) {
                return this.f12760zyhKqkFVOX.isEmpty() && this.f12747EcrQTnpuWeUzy.length() == 0;
            }
            return true;
        }

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public void m12879EcrQTnpuWeU(boolean z) {
            this.f12749RSAaYb = z;
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public boolean m12880lCixm() {
            return this.f12758ixm;
        }

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public void m12881RSAaYbLdHgwGP(int i, int i2) {
            if (this.f12753lCixm != i) {
                m12884zyhKqkFVOX('\n');
            }
            this.f12753lCixm = i;
        }

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public void m12882qkFVOXoB(int i, int i2, int i3, boolean z, boolean z2, int i4, int i5) {
            if (this.f12755RSAaYbLdHgwGP != -1) {
                if (!z) {
                    this.f12747EcrQTnpuWeUzy.setSpan(new StyleSpan(2), this.f12755RSAaYbLdHgwGP, this.f12747EcrQTnpuWeUzy.length(), 33);
                    this.f12755RSAaYbLdHgwGP = -1;
                }
            } else if (z) {
                this.f12755RSAaYbLdHgwGP = this.f12747EcrQTnpuWeUzy.length();
            }
            if (this.f12751EcrQTnpuWeU == -1) {
                if (z2) {
                    this.f12751EcrQTnpuWeU = this.f12747EcrQTnpuWeUzy.length();
                }
            } else {
                if (z2) {
                    return;
                }
                this.f12747EcrQTnpuWeUzy.setSpan(new UnderlineSpan(), this.f12751EcrQTnpuWeU, this.f12747EcrQTnpuWeUzy.length(), 33);
                this.f12751EcrQTnpuWeU = -1;
            }
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public Cea708CueInfo m12883ixm() {
            Layout.Alignment alignment;
            float f;
            float f2;
            if (m12878fZsNJMl()) {
                return null;
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i = 0; i < this.f12760zyhKqkFVOX.size(); i++) {
                spannableStringBuilder.append((CharSequence) this.f12760zyhKqkFVOX.get(i));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) m12877RSAaYb());
            int i2 = this.f12761YbLdHgwGPDjtfZsN;
            int i3 = 2;
            if (i2 == 0) {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else if (i2 == 1) {
                alignment = Layout.Alignment.ALIGN_OPPOSITE;
            } else if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalArgumentException("Unexpected justification value: " + this.f12761YbLdHgwGPDjtfZsN);
                }
                alignment = Layout.Alignment.ALIGN_NORMAL;
            } else {
                alignment = Layout.Alignment.ALIGN_CENTER;
            }
            if (this.f12763jtfZsNJMlC) {
                f = this.f12759puWeUzyhK / 99.0f;
                f2 = this.f12764qkFVOXoBRSAaY / 99.0f;
            } else {
                f = this.f12759puWeUzyhK / 209.0f;
                f2 = this.f12764qkFVOXoBRSAaY / 74.0f;
            }
            float f3 = (f * 0.9f) + 0.05f;
            float f4 = (f2 * 0.9f) + 0.05f;
            int i4 = this.f12752lCixm;
            int i5 = i4 / 3 == 0 ? 0 : i4 / 3 == 1 ? 1 : 2;
            if (i4 % 3 == 0) {
                i3 = 0;
            } else if (i4 % 3 == 1) {
                i3 = 1;
            }
            return new Cea708CueInfo(spannableStringBuilder, alignment, f4, 0, i5, f3, i3, -3.4028235E38f, this.f12762zyhKq != f12740sNJMlCixm, this.f12762zyhKq, this.f12767oBRSAaY);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m12884zyhKqkFVOX(char c) {
            if (c != '\n') {
                this.f12747EcrQTnpuWeUzy.append(c);
                return;
            }
            this.f12760zyhKqkFVOX.add(m12877RSAaYb());
            this.f12747EcrQTnpuWeUzy.clear();
            if (this.f12755RSAaYbLdHgwGP != -1) {
                this.f12755RSAaYbLdHgwGP = 0;
            }
            if (this.f12751EcrQTnpuWeU != -1) {
                this.f12751EcrQTnpuWeU = 0;
            }
            if (this.f12766zyhKqkFVOX != -1) {
                this.f12766zyhKqkFVOX = 0;
            }
            if (this.f12754DjtfZsNJMl != -1) {
                this.f12754DjtfZsNJMl = 0;
            }
            while (true) {
                if (this.f12760zyhKqkFVOX.size() < this.f12750fZsNJMl && this.f12760zyhKqkFVOX.size() < 15) {
                    this.f12753lCixm = this.f12760zyhKqkFVOX.size();
                    return;
                }
                this.f12760zyhKqkFVOX.remove(0);
            }
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public boolean m12885YbLdHgwGPDjtfZsN() {
            return this.f12749RSAaYb;
        }

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public void m12886zyhKq(int i, int i2, int i3) {
            if (this.f12766zyhKqkFVOX != -1 && this.f12765OXoBRSAaYbL != i) {
                this.f12747EcrQTnpuWeUzy.setSpan(new ForegroundColorSpan(this.f12765OXoBRSAaYbL), this.f12766zyhKqkFVOX, this.f12747EcrQTnpuWeUzy.length(), 33);
            }
            if (i != f12744xm) {
                this.f12766zyhKqkFVOX = this.f12747EcrQTnpuWeUzy.length();
                this.f12765OXoBRSAaYbL = i;
            }
            if (this.f12754DjtfZsNJMl != -1 && this.f12757ixm != i2) {
                this.f12747EcrQTnpuWeUzy.setSpan(new BackgroundColorSpan(this.f12757ixm), this.f12754DjtfZsNJMl, this.f12747EcrQTnpuWeUzy.length(), 33);
            }
            if (i2 != f12740sNJMlCixm) {
                this.f12754DjtfZsNJMl = this.f12747EcrQTnpuWeUzy.length();
                this.f12757ixm = i2;
            }
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public void m12887jtfZsNJMlC(boolean z, int i, boolean z2, int i2, int i3, int i4, int i5, int i6, int i7) {
            this.f12758ixm = true;
            this.f12749RSAaYb = z;
            this.f12767oBRSAaY = i;
            this.f12763jtfZsNJMlC = z2;
            this.f12764qkFVOXoBRSAaY = i2;
            this.f12759puWeUzyhK = i3;
            this.f12752lCixm = i5;
            int i8 = i4 + 1;
            if (this.f12750fZsNJMl != i8) {
                this.f12750fZsNJMl = i8;
                while (true) {
                    if (this.f12760zyhKqkFVOX.size() < this.f12750fZsNJMl && this.f12760zyhKqkFVOX.size() < 15) {
                        break;
                    } else {
                        this.f12760zyhKqkFVOX.remove(0);
                    }
                }
            }
            if (i6 != 0 && this.f12748DjtfZs != i6) {
                this.f12748DjtfZs = i6;
                int i9 = i6 - 1;
                m12888zyhKqkFVOX(f12742LdHgwGPDjtfZsNJM[i9], f12743AaYbLdHgwGPDjtfZ, f12738RSAaY[i9], 0, f12741EcrQTnpuWeUz[i9], f12737VOXoBRSAa[i9], f12746hKqkFVOX[i9]);
            }
            if (i7 == 0 || this.f12756qkFVOXoB == i7) {
                return;
            }
            this.f12756qkFVOXoB = i7;
            int i10 = i7 - 1;
            m12882qkFVOXoB(0, 1, 1, false, false, f12739zyhKqkFVO[i10], f12745jtfZsNJMlC[i10]);
            m12886zyhKq(f12744xm, f12736lCixm[i10], f12740sNJMlCixm);
        }

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public void m12888zyhKqkFVOX(int i, int i2, boolean z, int i3, int i4, int i5, int i6) {
            this.f12762zyhKq = i;
            this.f12761YbLdHgwGPDjtfZsN = i6;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public void m12889oBRSAaY() {
            this.f12760zyhKqkFVOX.clear();
            this.f12747EcrQTnpuWeUzy.clear();
            this.f12755RSAaYbLdHgwGP = -1;
            this.f12751EcrQTnpuWeU = -1;
            this.f12766zyhKqkFVOX = -1;
            this.f12754DjtfZsNJMl = -1;
            this.f12753lCixm = 0;
        }
    }

    public static final class DtvCcPacket {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final int f12768EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f12769RSAaYb = 0;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final byte[] f12770ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f12771zyhKqkFVOX;

        public DtvCcPacket(int i, int i2) {
            this.f12771zyhKqkFVOX = i;
            this.f12768EcrQTnpuWeUzy = i2;
            this.f12770ixm = new byte[(i2 * 2) - 1];
        }
    }

    public Cea708Decoder(int i, List list) {
        this.f12722DjtfZs = i == -1 ? 1 : i;
        this.f12729YbLdHgwGPDjtfZsN = list != null && CodecSpecificDataUtil.m8084jtfZsNJMlC(list);
        this.f12727qkFVOXoB = new CueInfoBuilder[8];
        for (int i2 = 0; i2 < 8; i2++) {
            this.f12727qkFVOXoB[i2] = new CueInfoBuilder();
        }
        this.f12730zyhKq = this.f12727qkFVOXoB[0];
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    private void m12854EcrQTnpuWeU() {
        for (int i = 0; i < 8; i++) {
            this.f12727qkFVOXoB[i].m12876DjtfZs();
        }
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    private List m12855DjtfZsNJMl() {
        Cea708CueInfo cea708CueInfoM12883ixm;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 8; i++) {
            if (!this.f12727qkFVOXoB[i].m12878fZsNJMl() && this.f12727qkFVOXoB[i].m12885YbLdHgwGPDjtfZsN() && (cea708CueInfoM12883ixm = this.f12727qkFVOXoB[i].m12883ixm()) != null) {
                arrayList.add(cea708CueInfoM12883ixm);
            }
        }
        Collections.sort(arrayList, Cea708CueInfo.f12733ixm);
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            arrayList2.add(((Cea708CueInfo) arrayList.get(i2)).f12735zyhKqkFVOX);
        }
        return Collections.unmodifiableList(arrayList2);
    }

    @Override // androidx.media3.extractor.text.cea.CeaDecoder, androidx.media3.decoder.Decoder
    public void flush() {
        super.flush();
        this.f12726RSAaYbLdHgwGP = null;
        this.f12724EcrQTnpuWeU = null;
        this.f12731OXoBRSAaYbL = 0;
        this.f12730zyhKq = this.f12727qkFVOXoB[0];
        m12854EcrQTnpuWeU();
        this.f12732zyhKqkFVOX = null;
    }

    @Override // androidx.media3.decoder.Decoder
    public String getName() {
        return "Cea708Decoder";
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final void m12856lCixm() {
        int iM12873puWeUzyhK = CueInfoBuilder.m12873puWeUzyhK(this.f12725lCixm.m8217puWeUzyhK(2), this.f12725lCixm.m8217puWeUzyhK(2), this.f12725lCixm.m8217puWeUzyhK(2), this.f12725lCixm.m8217puWeUzyhK(2));
        int iM8217puWeUzyhK = this.f12725lCixm.m8217puWeUzyhK(2);
        int iM12874qkFVOXoBRSAaY = CueInfoBuilder.m12874qkFVOXoBRSAaY(this.f12725lCixm.m8217puWeUzyhK(2), this.f12725lCixm.m8217puWeUzyhK(2), this.f12725lCixm.m8217puWeUzyhK(2));
        if (this.f12725lCixm.m8222qkFVOXoBRSAaY()) {
            iM8217puWeUzyhK |= 4;
        }
        boolean zM8222qkFVOXoBRSAaY = this.f12725lCixm.m8222qkFVOXoBRSAaY();
        int iM8217puWeUzyhK2 = this.f12725lCixm.m8217puWeUzyhK(2);
        int iM8217puWeUzyhK3 = this.f12725lCixm.m8217puWeUzyhK(2);
        int iM8217puWeUzyhK4 = this.f12725lCixm.m8217puWeUzyhK(2);
        this.f12725lCixm.m8223OXoBRSAaYbL(8);
        this.f12730zyhKq.m12888zyhKqkFVOX(iM12873puWeUzyhK, iM12874qkFVOXoBRSAaY, zM8222qkFVOXoBRSAaY, iM8217puWeUzyhK, iM8217puWeUzyhK2, iM8217puWeUzyhK3, iM8217puWeUzyhK4);
    }

    @Override // androidx.media3.extractor.text.cea.CeaDecoder, androidx.media3.extractor.text.SubtitleDecoder
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
    public /* bridge */ /* synthetic */ void mo12777RSAaYb(long j) {
        super.mo12777RSAaYb(j);
    }

    @Override // androidx.media3.extractor.text.cea.CeaDecoder
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public /* bridge */ /* synthetic */ SubtitleInputBuffer mo8792oBRSAaY() {
        return super.mo8792oBRSAaY();
    }

    @Override // androidx.media3.extractor.text.cea.CeaDecoder
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public void mo12823lCixm(SubtitleInputBuffer subtitleInputBuffer) {
        ByteBuffer byteBuffer = (ByteBuffer) Assertions.m8066oBRSAaY(subtitleInputBuffer.f8649RSAaY);
        this.f12728puWeUzyhK.m8248YbLdHgwGPDjtfZsN(byteBuffer.array(), byteBuffer.limit());
        while (this.f12728puWeUzyhK.m8258zyhKqkFVOX() >= 3) {
            int iM8236EcrQTnpuWeU = this.f12728puWeUzyhK.m8236EcrQTnpuWeU();
            int i = iM8236EcrQTnpuWeU & 3;
            boolean z = (iM8236EcrQTnpuWeU & 4) == 4;
            byte bM8236EcrQTnpuWeU = (byte) this.f12728puWeUzyhK.m8236EcrQTnpuWeU();
            byte bM8236EcrQTnpuWeU2 = (byte) this.f12728puWeUzyhK.m8236EcrQTnpuWeU();
            if (i == 2 || i == 3) {
                if (z) {
                    if (i == 3) {
                        m12868OXoBRSAaYbL();
                        int i2 = (bM8236EcrQTnpuWeU & 192) >> 6;
                        int i3 = this.f12723fZsNJMl;
                        if (i3 != -1 && i2 != (i3 + 1) % 4) {
                            m12854EcrQTnpuWeU();
                            Log.m8166puWeUzyhK("Cea708Decoder", "Sequence number discontinuity. previous=" + this.f12723fZsNJMl + " current=" + i2);
                        }
                        this.f12723fZsNJMl = i2;
                        int i4 = bM8236EcrQTnpuWeU & Utf8.REPLACEMENT_BYTE;
                        if (i4 == 0) {
                            i4 = 64;
                        }
                        DtvCcPacket dtvCcPacket = new DtvCcPacket(i2, i4);
                        this.f12732zyhKqkFVOX = dtvCcPacket;
                        byte[] bArr = dtvCcPacket.f12770ixm;
                        int i5 = dtvCcPacket.f12769RSAaYb;
                        dtvCcPacket.f12769RSAaYb = i5 + 1;
                        bArr[i5] = bM8236EcrQTnpuWeU2;
                    } else {
                        Assertions.m8063zyhKqkFVOX(i == 2);
                        DtvCcPacket dtvCcPacket2 = this.f12732zyhKqkFVOX;
                        if (dtvCcPacket2 == null) {
                            Log.m8165ixm("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = dtvCcPacket2.f12770ixm;
                            int i6 = dtvCcPacket2.f12769RSAaYb;
                            int i7 = i6 + 1;
                            dtvCcPacket2.f12769RSAaYb = i7;
                            bArr2[i6] = bM8236EcrQTnpuWeU;
                            dtvCcPacket2.f12769RSAaYb = i6 + 2;
                            bArr2[i7] = bM8236EcrQTnpuWeU2;
                        }
                    }
                    DtvCcPacket dtvCcPacket3 = this.f12732zyhKqkFVOX;
                    if (dtvCcPacket3.f12769RSAaYb == (dtvCcPacket3.f12768EcrQTnpuWeUzy * 2) - 1) {
                        m12868OXoBRSAaYbL();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final void m12857VOXoBRSAa(int i) {
        if (i == 32) {
            this.f12730zyhKq.m12884zyhKqkFVOX(' ');
            return;
        }
        if (i == 33) {
            this.f12730zyhKq.m12884zyhKqkFVOX((char) 160);
            return;
        }
        if (i == 37) {
            this.f12730zyhKq.m12884zyhKqkFVOX((char) 8230);
            return;
        }
        if (i == 42) {
            this.f12730zyhKq.m12884zyhKqkFVOX((char) 352);
            return;
        }
        if (i == 44) {
            this.f12730zyhKq.m12884zyhKqkFVOX((char) 338);
            return;
        }
        if (i == 63) {
            this.f12730zyhKq.m12884zyhKqkFVOX((char) 376);
            return;
        }
        if (i == 57) {
            this.f12730zyhKq.m12884zyhKqkFVOX((char) 8482);
            return;
        }
        if (i == 58) {
            this.f12730zyhKq.m12884zyhKqkFVOX((char) 353);
            return;
        }
        if (i == 60) {
            this.f12730zyhKq.m12884zyhKqkFVOX((char) 339);
            return;
        }
        if (i == 61) {
            this.f12730zyhKq.m12884zyhKqkFVOX((char) 8480);
            return;
        }
        switch (i) {
            case 48:
                this.f12730zyhKq.m12884zyhKqkFVOX((char) 9608);
                break;
            case 49:
                this.f12730zyhKq.m12884zyhKqkFVOX((char) 8216);
                break;
            case 50:
                this.f12730zyhKq.m12884zyhKqkFVOX((char) 8217);
                break;
            case 51:
                this.f12730zyhKq.m12884zyhKqkFVOX((char) 8220);
                break;
            case 52:
                this.f12730zyhKq.m12884zyhKqkFVOX((char) 8221);
                break;
            case 53:
                this.f12730zyhKq.m12884zyhKqkFVOX((char) 8226);
                break;
            default:
                switch (i) {
                    case 118:
                        this.f12730zyhKq.m12884zyhKqkFVOX((char) 8539);
                        break;
                    case 119:
                        this.f12730zyhKq.m12884zyhKqkFVOX((char) 8540);
                        break;
                    case 120:
                        this.f12730zyhKq.m12884zyhKqkFVOX((char) 8541);
                        break;
                    case 121:
                        this.f12730zyhKq.m12884zyhKqkFVOX((char) 8542);
                        break;
                    case 122:
                        this.f12730zyhKq.m12884zyhKqkFVOX((char) 9474);
                        break;
                    case 123:
                        this.f12730zyhKq.m12884zyhKqkFVOX((char) 9488);
                        break;
                    case 124:
                        this.f12730zyhKq.m12884zyhKqkFVOX((char) 9492);
                        break;
                    case 125:
                        this.f12730zyhKq.m12884zyhKqkFVOX((char) 9472);
                        break;
                    case 126:
                        this.f12730zyhKq.m12884zyhKqkFVOX((char) 9496);
                        break;
                    case 127:
                        this.f12730zyhKq.m12884zyhKqkFVOX((char) 9484);
                        break;
                    default:
                        Log.m8166puWeUzyhK("Cea708Decoder", "Invalid G2 character: " + i);
                        break;
                }
                break;
        }
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final void m12858RSAaY(int i) {
        if (i == 160) {
            this.f12730zyhKq.m12884zyhKqkFVOX((char) 13252);
            return;
        }
        Log.m8166puWeUzyhK("Cea708Decoder", "Invalid G3 character: " + i);
        this.f12730zyhKq.m12884zyhKqkFVOX('_');
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final void m12859zyhKqkFVO() {
        this.f12725lCixm.m8223OXoBRSAaYbL(4);
        int iM8217puWeUzyhK = this.f12725lCixm.m8217puWeUzyhK(4);
        this.f12725lCixm.m8223OXoBRSAaYbL(2);
        this.f12730zyhKq.m12881RSAaYbLdHgwGP(iM8217puWeUzyhK, this.f12725lCixm.m8217puWeUzyhK(6));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final void m12860lCixm(int i) {
        int i2 = 1;
        switch (i) {
            case 128:
            case EMPTY_TPAT_ERROR_VALUE:
            case MRAID_DOWNLOAD_JS_ERROR_VALUE:
            case MRAID_JS_WRITE_FAILED_VALUE:
            case OMSDK_DOWNLOAD_JS_ERROR_VALUE:
            case OMSDK_JS_WRITE_FAILED_VALUE:
            case STORE_REGION_CODE_ERROR_VALUE:
            case INVALID_CONFIG_RESPONSE_VALUE:
                int i3 = i - 128;
                if (this.f12731OXoBRSAaYbL != i3) {
                    this.f12731OXoBRSAaYbL = i3;
                    this.f12730zyhKq = this.f12727qkFVOXoB[i3];
                }
                break;
            case PRIVACY_URL_ERROR_VALUE:
                while (i2 <= 8) {
                    if (this.f12725lCixm.m8222qkFVOXoBRSAaY()) {
                        this.f12727qkFVOXoB[8 - i2].m12889oBRSAaY();
                    }
                    i2++;
                }
                break;
            case TPAT_RETRY_FAILED_VALUE:
                for (int i4 = 1; i4 <= 8; i4++) {
                    if (this.f12725lCixm.m8222qkFVOXoBRSAaY()) {
                        this.f12727qkFVOXoB[8 - i4].m12879EcrQTnpuWeU(true);
                    }
                }
                break;
            case CONFIG_REFRESH_FAILED_VALUE:
                while (i2 <= 8) {
                    if (this.f12725lCixm.m8222qkFVOXoBRSAaY()) {
                        this.f12727qkFVOXoB[8 - i2].m12879EcrQTnpuWeU(false);
                    }
                    i2++;
                }
                break;
            case 139:
                for (int i5 = 1; i5 <= 8; i5++) {
                    if (this.f12725lCixm.m8222qkFVOXoBRSAaY()) {
                        CueInfoBuilder cueInfoBuilder = this.f12727qkFVOXoB[8 - i5];
                        cueInfoBuilder.m12879EcrQTnpuWeU(!cueInfoBuilder.m12885YbLdHgwGPDjtfZsN());
                    }
                }
                break;
            case 140:
                while (i2 <= 8) {
                    if (this.f12725lCixm.m8222qkFVOXoBRSAaY()) {
                        this.f12727qkFVOXoB[8 - i2].m12876DjtfZs();
                    }
                    i2++;
                }
                break;
            case 141:
                this.f12725lCixm.m8223OXoBRSAaYbL(8);
                break;
            case 142:
                break;
            case 143:
                m12854EcrQTnpuWeU();
                break;
            case 144:
                if (this.f12730zyhKq.m12880lCixm()) {
                    m12865LdHgwGPDjtfZsNJM();
                } else {
                    this.f12725lCixm.m8223OXoBRSAaYbL(16);
                }
                break;
            case 145:
                if (this.f12730zyhKq.m12880lCixm()) {
                    m12869jtfZsNJMlC();
                } else {
                    this.f12725lCixm.m8223OXoBRSAaYbL(24);
                }
                break;
            case 146:
                if (this.f12730zyhKq.m12880lCixm()) {
                    m12859zyhKqkFVO();
                } else {
                    this.f12725lCixm.m8223OXoBRSAaYbL(16);
                }
                break;
            case 147:
            case 148:
            case 149:
            case 150:
            default:
                Log.m8166puWeUzyhK("Cea708Decoder", "Invalid C1 command: " + i);
                break;
            case 151:
                if (this.f12730zyhKq.m12880lCixm()) {
                    m12856lCixm();
                } else {
                    this.f12725lCixm.m8223OXoBRSAaYbL(32);
                }
                break;
            case ModuleDescriptor.MODULE_VERSION /* 152 */:
            case 153:
            case 154:
            case 155:
            case 156:
            case 157:
            case 158:
            case 159:
                int i6 = i - 152;
                m12866AaYbLdHgwGPDjtfZ(i6);
                if (this.f12731OXoBRSAaYbL != i6) {
                    this.f12731OXoBRSAaYbL = i6;
                    this.f12730zyhKq = this.f12727qkFVOXoB[i6];
                }
                break;
        }
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final void m12861ZsNJMlCixm() {
        DtvCcPacket dtvCcPacket = this.f12732zyhKqkFVOX;
        if (dtvCcPacket.f12769RSAaYb != (dtvCcPacket.f12768EcrQTnpuWeUzy * 2) - 1) {
            Log.m8162EcrQTnpuWeUzy("Cea708Decoder", "DtvCcPacket ended prematurely; size is " + ((this.f12732zyhKqkFVOX.f12768EcrQTnpuWeUzy * 2) - 1) + ", but current index is " + this.f12732zyhKqkFVOX.f12769RSAaYb + " (sequence number " + this.f12732zyhKqkFVOX.f12771zyhKqkFVOX + ");");
        }
        ParsableBitArray parsableBitArray = this.f12725lCixm;
        DtvCcPacket dtvCcPacket2 = this.f12732zyhKqkFVOX;
        parsableBitArray.m8214RSAaYbLdHgwGP(dtvCcPacket2.f12770ixm, dtvCcPacket2.f12769RSAaYb);
        boolean z = false;
        while (this.f12725lCixm.m8207EcrQTnpuWeUzy() > 0) {
            int iM8217puWeUzyhK = this.f12725lCixm.m8217puWeUzyhK(3);
            int iM8217puWeUzyhK2 = this.f12725lCixm.m8217puWeUzyhK(5);
            if (iM8217puWeUzyhK == 7) {
                this.f12725lCixm.m8223OXoBRSAaYbL(2);
                iM8217puWeUzyhK = this.f12725lCixm.m8217puWeUzyhK(6);
                if (iM8217puWeUzyhK < 7) {
                    Log.m8166puWeUzyhK("Cea708Decoder", "Invalid extended service number: " + iM8217puWeUzyhK);
                }
            }
            if (iM8217puWeUzyhK2 == 0) {
                if (iM8217puWeUzyhK == 0) {
                    break;
                }
                Log.m8166puWeUzyhK("Cea708Decoder", "serviceNumber is non-zero (" + iM8217puWeUzyhK + ") when blockSize is 0");
                break;
            }
            if (iM8217puWeUzyhK != this.f12722DjtfZs) {
                this.f12725lCixm.m8213DjtfZsNJMl(iM8217puWeUzyhK2);
            } else {
                int iM8225oBRSAaY = this.f12725lCixm.m8225oBRSAaY() + (iM8217puWeUzyhK2 * 8);
                while (this.f12725lCixm.m8225oBRSAaY() < iM8225oBRSAaY) {
                    int iM8217puWeUzyhK3 = this.f12725lCixm.m8217puWeUzyhK(8);
                    if (iM8217puWeUzyhK3 == 16) {
                        int iM8217puWeUzyhK4 = this.f12725lCixm.m8217puWeUzyhK(8);
                        if (iM8217puWeUzyhK4 <= 31) {
                            m12867xm(iM8217puWeUzyhK4);
                        } else {
                            if (iM8217puWeUzyhK4 <= 127) {
                                m12857VOXoBRSAa(iM8217puWeUzyhK4);
                            } else if (iM8217puWeUzyhK4 <= 159) {
                                m12862sNJMlCixm(iM8217puWeUzyhK4);
                            } else if (iM8217puWeUzyhK4 <= 255) {
                                m12858RSAaY(iM8217puWeUzyhK4);
                            } else {
                                Log.m8166puWeUzyhK("Cea708Decoder", "Invalid extended command: " + iM8217puWeUzyhK4);
                            }
                            z = true;
                        }
                    } else if (iM8217puWeUzyhK3 <= 31) {
                        m12863ixm(iM8217puWeUzyhK3);
                    } else {
                        if (iM8217puWeUzyhK3 <= 127) {
                            m12870hKqkFVOX(iM8217puWeUzyhK3);
                        } else if (iM8217puWeUzyhK3 <= 159) {
                            m12860lCixm(iM8217puWeUzyhK3);
                        } else if (iM8217puWeUzyhK3 <= 255) {
                            m12864EcrQTnpuWeUz(iM8217puWeUzyhK3);
                        } else {
                            Log.m8166puWeUzyhK("Cea708Decoder", "Invalid base command: " + iM8217puWeUzyhK3);
                        }
                        z = true;
                    }
                }
            }
        }
        if (z) {
            this.f12726RSAaYbLdHgwGP = m12855DjtfZsNJMl();
        }
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final void m12862sNJMlCixm(int i) {
        if (i <= 135) {
            this.f12725lCixm.m8223OXoBRSAaYbL(32);
            return;
        }
        if (i <= 143) {
            this.f12725lCixm.m8223OXoBRSAaYbL(40);
        } else if (i <= 159) {
            this.f12725lCixm.m8223OXoBRSAaYbL(2);
            this.f12725lCixm.m8223OXoBRSAaYbL(this.f12725lCixm.m8217puWeUzyhK(6) * 8);
        }
    }

    @Override // androidx.media3.extractor.text.cea.CeaDecoder
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public /* bridge */ /* synthetic */ void mo8791qkFVOXoBRSAaY(SubtitleInputBuffer subtitleInputBuffer) {
        super.mo8791qkFVOXoBRSAaY(subtitleInputBuffer);
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final void m12863ixm(int i) {
        if (i != 0) {
            if (i == 3) {
                this.f12726RSAaYbLdHgwGP = m12855DjtfZsNJMl();
                return;
            }
            if (i == 8) {
                this.f12730zyhKq.m12875EcrQTnpuWeUzy();
                return;
            }
            switch (i) {
                case 12:
                    m12854EcrQTnpuWeU();
                    break;
                case 13:
                    this.f12730zyhKq.m12884zyhKqkFVOX('\n');
                    break;
                case 14:
                    break;
                default:
                    if (i >= 17 && i <= 23) {
                        Log.m8166puWeUzyhK("Cea708Decoder", "Currently unsupported COMMAND_EXT1 Command: " + i);
                        this.f12725lCixm.m8223OXoBRSAaYbL(8);
                    } else if (i >= 24 && i <= 31) {
                        Log.m8166puWeUzyhK("Cea708Decoder", "Currently unsupported COMMAND_P16 Command: " + i);
                        this.f12725lCixm.m8223OXoBRSAaYbL(16);
                    } else {
                        Log.m8166puWeUzyhK("Cea708Decoder", "Invalid C0 command: " + i);
                    }
                    break;
            }
        }
    }

    @Override // androidx.media3.extractor.text.cea.CeaDecoder, androidx.media3.decoder.Decoder
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public /* bridge */ /* synthetic */ void mo8789ixm() {
        super.mo8789ixm();
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final void m12864EcrQTnpuWeUz(int i) {
        this.f12730zyhKq.m12884zyhKqkFVOX((char) (i & 255));
    }

    @Override // androidx.media3.extractor.text.cea.CeaDecoder
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public Subtitle mo12833puWeUzyhK() {
        List list = this.f12726RSAaYbLdHgwGP;
        this.f12724EcrQTnpuWeU = list;
        return new CeaSubtitle((List) Assertions.m8066oBRSAaY(list));
    }

    @Override // androidx.media3.extractor.text.cea.CeaDecoder
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public /* bridge */ /* synthetic */ SubtitleOutputBuffer mo8790zyhKqkFVOX() {
        return super.mo8790zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final void m12865LdHgwGPDjtfZsNJM() {
        this.f12730zyhKq.m12882qkFVOXoB(this.f12725lCixm.m8217puWeUzyhK(4), this.f12725lCixm.m8217puWeUzyhK(2), this.f12725lCixm.m8217puWeUzyhK(2), this.f12725lCixm.m8222qkFVOXoBRSAaY(), this.f12725lCixm.m8222qkFVOXoBRSAaY(), this.f12725lCixm.m8217puWeUzyhK(3), this.f12725lCixm.m8217puWeUzyhK(3));
    }

    @Override // androidx.media3.extractor.text.cea.CeaDecoder
    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
    public boolean mo12835zyhKq() {
        return this.f12726RSAaYbLdHgwGP != this.f12724EcrQTnpuWeU;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final void m12866AaYbLdHgwGPDjtfZ(int i) {
        CueInfoBuilder cueInfoBuilder = this.f12727qkFVOXoB[i];
        this.f12725lCixm.m8223OXoBRSAaYbL(2);
        boolean zM8222qkFVOXoBRSAaY = this.f12725lCixm.m8222qkFVOXoBRSAaY();
        this.f12725lCixm.m8223OXoBRSAaYbL(2);
        int iM8217puWeUzyhK = this.f12725lCixm.m8217puWeUzyhK(3);
        boolean zM8222qkFVOXoBRSAaY2 = this.f12725lCixm.m8222qkFVOXoBRSAaY();
        int iM8217puWeUzyhK2 = this.f12725lCixm.m8217puWeUzyhK(7);
        int iM8217puWeUzyhK3 = this.f12725lCixm.m8217puWeUzyhK(8);
        int iM8217puWeUzyhK4 = this.f12725lCixm.m8217puWeUzyhK(4);
        int iM8217puWeUzyhK5 = this.f12725lCixm.m8217puWeUzyhK(4);
        this.f12725lCixm.m8223OXoBRSAaYbL(2);
        this.f12725lCixm.m8223OXoBRSAaYbL(6);
        this.f12725lCixm.m8223OXoBRSAaYbL(2);
        cueInfoBuilder.m12887jtfZsNJMlC(zM8222qkFVOXoBRSAaY, iM8217puWeUzyhK, zM8222qkFVOXoBRSAaY2, iM8217puWeUzyhK2, iM8217puWeUzyhK3, iM8217puWeUzyhK5, iM8217puWeUzyhK4, this.f12725lCixm.m8217puWeUzyhK(3), this.f12725lCixm.m8217puWeUzyhK(3));
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final void m12867xm(int i) {
        if (i <= 7) {
            return;
        }
        if (i <= 15) {
            this.f12725lCixm.m8223OXoBRSAaYbL(8);
        } else if (i <= 23) {
            this.f12725lCixm.m8223OXoBRSAaYbL(16);
        } else if (i <= 31) {
            this.f12725lCixm.m8223OXoBRSAaYbL(24);
        }
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final void m12868OXoBRSAaYbL() {
        if (this.f12732zyhKqkFVOX == null) {
            return;
        }
        m12861ZsNJMlCixm();
        this.f12732zyhKqkFVOX = null;
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final void m12869jtfZsNJMlC() {
        int iM12873puWeUzyhK = CueInfoBuilder.m12873puWeUzyhK(this.f12725lCixm.m8217puWeUzyhK(2), this.f12725lCixm.m8217puWeUzyhK(2), this.f12725lCixm.m8217puWeUzyhK(2), this.f12725lCixm.m8217puWeUzyhK(2));
        int iM12873puWeUzyhK2 = CueInfoBuilder.m12873puWeUzyhK(this.f12725lCixm.m8217puWeUzyhK(2), this.f12725lCixm.m8217puWeUzyhK(2), this.f12725lCixm.m8217puWeUzyhK(2), this.f12725lCixm.m8217puWeUzyhK(2));
        this.f12725lCixm.m8223OXoBRSAaYbL(2);
        this.f12730zyhKq.m12886zyhKq(iM12873puWeUzyhK, iM12873puWeUzyhK2, CueInfoBuilder.m12874qkFVOXoBRSAaY(this.f12725lCixm.m8217puWeUzyhK(2), this.f12725lCixm.m8217puWeUzyhK(2), this.f12725lCixm.m8217puWeUzyhK(2)));
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final void m12870hKqkFVOX(int i) {
        if (i == 127) {
            this.f12730zyhKq.m12884zyhKqkFVOX((char) 9835);
        } else {
            this.f12730zyhKq.m12884zyhKqkFVOX((char) (i & 255));
        }
    }
}
