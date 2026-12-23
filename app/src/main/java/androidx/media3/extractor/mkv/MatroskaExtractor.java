package androidx.media3.extractor.mkv;

import android.net.Uri;
import android.util.Pair;
import android.util.SparseArray;
import androidx.appcompat.graphics.drawable.bSRh.WjRk;
import androidx.media3.common.C;
import androidx.media3.common.ColorInfo;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.ParserException;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.LongArray;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import androidx.media3.container.NalUnitUtil;
import androidx.media3.extractor.AacUtil;
import androidx.media3.extractor.AvcConfig;
import androidx.media3.extractor.ChunkIndex;
import androidx.media3.extractor.DolbyVisionConfig;
import androidx.media3.extractor.Extractor;
import androidx.media3.extractor.ExtractorInput;
import androidx.media3.extractor.ExtractorOutput;
import androidx.media3.extractor.ExtractorsFactory;
import androidx.media3.extractor.HevcConfig;
import androidx.media3.extractor.PositionHolder;
import androidx.media3.extractor.SeekMap;
import androidx.media3.extractor.TrackOutput;
import androidx.media3.extractor.TrueHdSampleRechunker;
import androidx.media3.extractor.mkv.MatroskaExtractor;
import androidx.media3.extractor.text.SubtitleParser;
import androidx.media3.extractor.text.SubtitleTranscodingExtractorOutput;
import com.applovin.shadow.okio.internal.Buffer;
import com.dev47apps.obsdroidcam.AbstractC1598ixm;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;
import com.iab.omid.library.inmobi.processor.kw.xBrkh;
import com.inmobi.media.core.config.models.AdConfig;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class MatroskaExtractor implements Extractor {

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public static final Map f12207EcrQTnpuW;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final VarintReader f12213EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public int f12214vIEcrQTnpuWeU;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final ParsableByteArray f12215DjtfZs;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public LongArray f12216lCixm;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final boolean f12217RSAaYb;

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public byte f12218;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final ParsableByteArray f12219fZsNJMl;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public int f12220xb13f1487;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final ParsableByteArray f12221EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public int[] f12222OXoBRS;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final ParsableByteArray f12223lCixm;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public int f12224zyhKq;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public boolean f12225EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public boolean f12226VOXoBRSAa;

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public boolean f12227LdHgwGPDjtfZ;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public long f12228RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public long f12229XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public LongArray f12230zyhKqkFVO;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public long f12231lCixm;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public long f12232eUzyhK;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public boolean f12233ZsNJMlCixm;

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public Track f12234sNJMlCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public long f12235DjtfZsNJMl;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public int f12236x6428a58a;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public int f12237OXoBRSAa;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public boolean f12238YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final ParsableByteArray f12239RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public boolean f12240Cixm;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final ParsableByteArray f12241qkFVOXoB;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public int f12242sNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public int f12243Cixm;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public long f12244ixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final SparseArray f12245ixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public long f12246EcrQTnpuWeUz;

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public boolean f12247YbLdHgwG;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public int f12248YbLdHgw;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final ParsableByteArray f12249puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final EbmlReader f12250zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final ParsableByteArray f12251YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public long f12252LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public ExtractorOutput f12253MlCixm;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public int f12254ixm;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final ParsableByteArray f12255zyhKq;

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public boolean f12256AaYbLdHgwGPDjtfZ;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final SubtitleParser.Factory f12257jtfZsNJMlC;

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public long f12258xm;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final ParsableByteArray f12259qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public long f12260OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public ByteBuffer f12261zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final boolean f12262oBRSAaY;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public int f12263VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public long f12264Cixm;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public long f12265jtfZsNJMlC;

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public int f12266Cixm;

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public boolean f12267tfZsNJMlCixm;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public int f12268hKqkFVOX;

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public static final ExtractorsFactory f12210SAaYbLdH = new ExtractorsFactory() { // from class: com.dev47apps.obsdroidcam.y5
        @Override // androidx.media3.extractor.ExtractorsFactory
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public final Extractor[] mo12102EcrQTnpuWeUzy() {
            return MatroskaExtractor.m12459RSAaYb();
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

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public static final byte[] f12211zyhK = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public static final byte[] f12208Cixm = Util.m8377xm("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public static final byte[] f12206RSAaYbLdHg = {68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public static final byte[] f12209kFVOXoBRSAaY = {87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public static final UUID f12212JMlC = new UUID(72057594037932032L, -9223371306706625679L);

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface Flags {
    }

    public final class InnerEbmlProcessor implements EbmlProcessor {
        public InnerEbmlProcessor() {
        }

        @Override // androidx.media3.extractor.mkv.EbmlProcessor
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public int mo12451EcrQTnpuWeUzy(int i) {
            return MatroskaExtractor.this.m12487AaYbLdHgwGPDjtfZ(i);
        }

        @Override // androidx.media3.extractor.mkv.EbmlProcessor
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public void mo12452RSAaYb(int i, String str) throws ParserException {
            MatroskaExtractor.this.m12473XoBRSAaYbLdHgw(i, str);
        }

        @Override // androidx.media3.extractor.mkv.EbmlProcessor
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public boolean mo12453ixm(int i) {
            return MatroskaExtractor.this.m12486LdHgwGPDjtfZsNJM(i);
        }

        @Override // androidx.media3.extractor.mkv.EbmlProcessor
        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
        public void mo12454puWeUzyhK(int i, long j) throws ParserException {
            MatroskaExtractor.this.m12472VOXoBRSAa(i, j);
        }

        @Override // androidx.media3.extractor.mkv.EbmlProcessor
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo12455zyhKqkFVOX(int i) throws ParserException {
            MatroskaExtractor.this.m12488OXoBRSAaYbL(i);
        }

        @Override // androidx.media3.extractor.mkv.EbmlProcessor
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        public void mo12456jtfZsNJMlC(int i, int i2, ExtractorInput extractorInput) throws ParserException {
            MatroskaExtractor.this.m12480RSAaYbLdHgwGP(i, i2, extractorInput);
        }

        @Override // androidx.media3.extractor.mkv.EbmlProcessor
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        public void mo12457qkFVOXoBRSAaY(int i, long j, long j2) throws ParserException {
            MatroskaExtractor.this.m12482Cixm(i, j, j2);
        }

        @Override // androidx.media3.extractor.mkv.EbmlProcessor
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public void mo12458oBRSAaY(int i, double d) {
            MatroskaExtractor.this.m12475lCixm(i, d);
        }
    }

    public static final class Track {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public String f12270EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public DrmInitData f12271DjtfZs;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f12273RSAaYb;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public TrackOutput.CryptoData f12274fZsNJMl;

        /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
        public byte[] f12275xb13f1487;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public byte[] f12278lCixm;

        /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
        public TrueHdSampleRechunker f12291x6428a58a;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int f12299ixm;

        /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
        public int f12301YbLdHgwG;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public boolean f12303puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public String f12304zyhKqkFVOX;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public byte[] f12305YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
        public boolean f12307ixm;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public int f12310jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public int f12312qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f12315oBRSAaY;

        /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
        public TrackOutput f12320tfZsNJMlCixm;

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public int f12295qkFVOXoB = -1;

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public int f12308zyhKq = -1;

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public int f12294RSAaYbLdHgwGP = -1;

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public int f12276EcrQTnpuWeU = -1;

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public int f12314zyhKqkFVOX = -1;

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public int f12313OXoBRSAaYbL = 0;

        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
        public int f12290DjtfZsNJMl = -1;

        /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
        public float f12298ixm = 0.0f;

        /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
        public float f12286lCixm = 0.0f;

        /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
        public float f12311xm = 0.0f;

        /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
        public byte[] f12289sNJMlCixm = null;

        /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
        public int f12309AaYbLdHgwGPDjtfZ = -1;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public boolean f12321hKqkFVOX = false;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public int f12300EcrQTnpuWeUz = -1;

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public int f12281VOXoBRSAa = -1;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public int f12283RSAaY = -1;

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public int f12306LdHgwGPDjtfZsNJM = 1000;

        /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
        public int f12318jtfZsNJMlC = 200;

        /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
        public float f12285zyhKqkFVO = -1.0f;

        /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
        public float f12272lCixm = -1.0f;

        /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
        public float f12288ZsNJMlCixm = -1.0f;

        /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
        public float f12280EcrQTnpuWeU = -1.0f;

        /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
        public float f12297Cixm = -1.0f;

        /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
        public float f12284XoBRSAaYbLdHgw = -1.0f;

        /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
        public float f12287eUzyhK = -1.0f;

        /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
        public float f12292OXoBRSAa = -1.0f;

        /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
        public float f12302YbLdHgw = -1.0f;

        /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
        public float f12277OXoBRS = -1.0f;

        /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
        public int f12316VOXoBRSAaYb = 1;

        /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
        public int f12296sNJMlCixm = -1;

        /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
        public int f12279zyhKq = 8000;

        /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
        public long f12293YbLdHgwGPDjtfZsN = 0;

        /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
        public long f12317Cixm = 0;

        /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
        public boolean f12319Cixm = true;

        /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
        public String f12282LdHgwGPDjtfZ = "eng";

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public static boolean m12493DjtfZs(ParsableByteArray parsableByteArray) throws ParserException {
            try {
                int iM8255EcrQTnpuWeUz = parsableByteArray.m8255EcrQTnpuWeUz();
                if (iM8255EcrQTnpuWeUz == 1) {
                    return true;
                }
                if (iM8255EcrQTnpuWeUz == 65534) {
                    parsableByteArray.m8246x6428a58a(24);
                    if (parsableByteArray.m8237VOXoBRSAa() == MatroskaExtractor.f12212JMlC.getMostSignificantBits() && parsableByteArray.m8237VOXoBRSAa() == MatroskaExtractor.f12212JMlC.getLeastSignificantBits()) {
                        return true;
                    }
                }
                return false;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw ParserException.m7662zyhKqkFVOX("Error parsing MS/ACM codec private", null);
            }
        }

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public static List m12495qkFVOXoB(byte[] bArr) throws ParserException {
            int i;
            int i2;
            try {
                if (bArr[0] != 2) {
                    throw ParserException.m7662zyhKqkFVOX("Error parsing vorbis codec private", null);
                }
                int i3 = 0;
                int i4 = 1;
                while (true) {
                    i = bArr[i4];
                    if ((i & 255) != 255) {
                        break;
                    }
                    i3 += 255;
                    i4++;
                }
                int i5 = i4 + 1;
                int i6 = i3 + (i & 255);
                int i7 = 0;
                while (true) {
                    i2 = bArr[i5];
                    if ((i2 & 255) != 255) {
                        break;
                    }
                    i7 += 255;
                    i5++;
                }
                int i8 = i5 + 1;
                int i9 = i7 + (i2 & 255);
                if (bArr[i8] != 1) {
                    throw ParserException.m7662zyhKqkFVOX("Error parsing vorbis codec private", null);
                }
                byte[] bArr2 = new byte[i6];
                System.arraycopy(bArr, i8, bArr2, 0, i6);
                int i10 = i8 + i6;
                if (bArr[i10] != 3) {
                    throw ParserException.m7662zyhKqkFVOX("Error parsing vorbis codec private", null);
                }
                int i11 = i10 + i9;
                if (bArr[i11] != 5) {
                    throw ParserException.m7662zyhKqkFVOX("Error parsing vorbis codec private", null);
                }
                byte[] bArr3 = new byte[bArr.length - i11];
                System.arraycopy(bArr, i11, bArr3, 0, bArr.length - i11);
                ArrayList arrayList = new ArrayList(2);
                arrayList.add(bArr2);
                arrayList.add(bArr3);
                return arrayList;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw ParserException.m7662zyhKqkFVOX("Error parsing vorbis codec private", null);
            }
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public static Pair m12498YbLdHgwGPDjtfZsN(ParsableByteArray parsableByteArray) throws ParserException {
            try {
                parsableByteArray.m8261ixm(16);
                long jM8263AaYbLdHgwGPDjtfZ = parsableByteArray.m8263AaYbLdHgwGPDjtfZ();
                if (jM8263AaYbLdHgwGPDjtfZ == 1482049860) {
                    return new Pair("video/divx", null);
                }
                if (jM8263AaYbLdHgwGPDjtfZ == 859189832) {
                    return new Pair("video/3gpp", null);
                }
                if (jM8263AaYbLdHgwGPDjtfZ != 826496599) {
                    Log.m8166puWeUzyhK("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                    return new Pair("video/x-unknown", null);
                }
                byte[] bArrM8269oBRSAaY = parsableByteArray.m8269oBRSAaY();
                for (int iM8264jtfZsNJMlC = parsableByteArray.m8264jtfZsNJMlC() + 20; iM8264jtfZsNJMlC < bArrM8269oBRSAaY.length - 4; iM8264jtfZsNJMlC++) {
                    if (bArrM8269oBRSAaY[iM8264jtfZsNJMlC] == 0 && bArrM8269oBRSAaY[iM8264jtfZsNJMlC + 1] == 0 && bArrM8269oBRSAaY[iM8264jtfZsNJMlC + 2] == 1 && bArrM8269oBRSAaY[iM8264jtfZsNJMlC + 3] == 15) {
                        return new Pair("video/wvc1", Collections.singletonList(Arrays.copyOfRange(bArrM8269oBRSAaY, iM8264jtfZsNJMlC, bArrM8269oBRSAaY.length)));
                    }
                }
                throw ParserException.m7662zyhKqkFVOX("Failed to find FourCC VC1 initialization data", null);
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw ParserException.m7662zyhKqkFVOX("Error parsing FourCC private data", null);
            }
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public void m12500fZsNJMl() {
            TrueHdSampleRechunker trueHdSampleRechunker = this.f12291x6428a58a;
            if (trueHdSampleRechunker != null) {
                trueHdSampleRechunker.m12198zyhKqkFVOX(this.f12320tfZsNJMlCixm, this.f12274fZsNJMl);
            }
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:213:0x0435  */
        /* JADX WARN: Code duplicated, block: B:218:0x044e  */
        /* JADX WARN: Code duplicated, block: B:219:0x0450  */
        /* JADX WARN: Code duplicated, block: B:222:0x045d  */
        /* JADX WARN: Code duplicated, block: B:223:0x046f  */
        /* JADX WARN: Code duplicated, block: B:225:0x0475  */
        /* JADX WARN: Code duplicated, block: B:227:0x0479  */
        /* JADX WARN: Code duplicated, block: B:229:0x047e  */
        /* JADX WARN: Code duplicated, block: B:232:0x0486  */
        /* JADX WARN: Code duplicated, block: B:234:0x048b  */
        /* JADX WARN: Code duplicated, block: B:237:0x0490  */
        /* JADX WARN: Code duplicated, block: B:240:0x049e  */
        /* JADX WARN: Code duplicated, block: B:243:0x04a4  */
        /* JADX WARN: Code duplicated, block: B:246:0x04d7  */
        /* JADX WARN: Code duplicated, block: B:251:0x04f7  */
        /* JADX WARN: Code duplicated, block: B:257:0x0510  */
        /* JADX WARN: Code duplicated, block: B:258:0x0512  */
        /* JADX WARN: Code duplicated, block: B:260:0x051c  */
        /* JADX WARN: Code duplicated, block: B:261:0x051f  */
        /* JADX WARN: Code duplicated, block: B:263:0x0529  */
        /* JADX WARN: Code duplicated, block: B:269:0x0541  */
        /* JADX WARN: Code duplicated, block: B:271:0x0568  */
        /* JADX WARN: Code duplicated, block: B:273:0x056e  */
        /* JADX WARN: Code duplicated, block: B:289:0x0599  */
        /* JADX WARN: Code duplicated, block: B:4:0x0015  */
        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public void m12501lCixm(ExtractorOutput extractorOutput, int i) throws ParserException {
            byte b;
            List listSingletonList;
            String str;
            int i2;
            int i3;
            List list;
            String str2;
            String str3;
            int i4;
            Format.Builder builder;
            int i5;
            int iIntValue;
            int i6;
            float f;
            int i7;
            int i8;
            int i9;
            DolbyVisionConfig dolbyVisionConfigM12113zyhKqkFVOX;
            String str4 = this.f12270EcrQTnpuWeUzy;
            str4.getClass();
            switch (str4) {
                case "V_MPEG4/ISO/AP":
                    b = 0;
                    break;
                case "V_MPEG4/ISO/SP":
                    b = 1;
                    break;
                case "A_MS/ACM":
                    b = 2;
                    break;
                case "A_TRUEHD":
                    b = 3;
                    break;
                case "A_VORBIS":
                    b = 4;
                    break;
                case "A_MPEG/L2":
                    b = 5;
                    break;
                case "A_MPEG/L3":
                    b = 6;
                    break;
                case "V_MS/VFW/FOURCC":
                    b = 7;
                    break;
                case "S_DVBSUB":
                    b = 8;
                    break;
                case "V_MPEG4/ISO/ASP":
                    b = 9;
                    break;
                case "V_MPEG4/ISO/AVC":
                    b = 10;
                    break;
                case "S_VOBSUB":
                    b = 11;
                    break;
                case "A_DTS/LOSSLESS":
                    b = 12;
                    break;
                case "A_AAC":
                    b = 13;
                    break;
                case "A_AC3":
                    b = 14;
                    break;
                case "A_DTS":
                    b = 15;
                    break;
                case "V_AV1":
                    b = 16;
                    break;
                case "V_VP8":
                    b = 17;
                    break;
                case "V_VP9":
                    b = 18;
                    break;
                case "S_HDMV/PGS":
                    b = 19;
                    break;
                case "V_THEORA":
                    b = 20;
                    break;
                case "A_DTS/EXPRESS":
                    b = 21;
                    break;
                case "A_PCM/FLOAT/IEEE":
                    b = 22;
                    break;
                case "A_PCM/INT/BIG":
                    b = 23;
                    break;
                case "A_PCM/INT/LIT":
                    b = 24;
                    break;
                case "S_TEXT/ASS":
                    b = 25;
                    break;
                case "V_MPEGH/ISO/HEVC":
                    b = 26;
                    break;
                case "S_TEXT/WEBVTT":
                    b = 27;
                    break;
                case "S_TEXT/UTF8":
                    b = 28;
                    break;
                case "V_MPEG2":
                    b = 29;
                    break;
                case "A_EAC3":
                    b = 30;
                    break;
                case "A_FLAC":
                    b = 31;
                    break;
                case "A_OPUS":
                    b = 32;
                    break;
                default:
                    b = -1;
                    break;
            }
            String str5 = "audio/raw";
            switch (b) {
                case 0:
                case 1:
                case 9:
                    byte[] bArr = this.f12305YbLdHgwGPDjtfZsN;
                    listSingletonList = bArr == null ? null : Collections.singletonList(bArr);
                    str5 = "video/mp4v-es";
                    str = null;
                    i3 = -1;
                    i2 = -1;
                    if (this.f12275xb13f1487 != null && (dolbyVisionConfigM12113zyhKqkFVOX = DolbyVisionConfig.m12113zyhKqkFVOX(new ParsableByteArray(this.f12275xb13f1487))) != null) {
                        str = dolbyVisionConfigM12113zyhKqkFVOX.f11797ixm;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z = this.f12319Cixm;
                    if (this.f12307ixm) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    int i10 = i4 | (z ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.m7654YbLdHgwGPDjtfZsN(str3)) {
                        builder.m7449OXoBRS(this.f12316VOXoBRSAaYb).m7476oBRSAaYb(this.f12279zyhKq).m7453kFVOXoBRSAaY(i2);
                        i5 = 1;
                    } else if (MimeTypes.m7655zyhKq(str3)) {
                        if (this.f12313OXoBRSAaYbL == 0) {
                            i8 = this.f12276EcrQTnpuWeU;
                            iIntValue = -1;
                            if (i8 == -1) {
                                i8 = this.f12295qkFVOXoB;
                            }
                            this.f12276EcrQTnpuWeU = i8;
                            i9 = this.f12314zyhKqkFVOX;
                            if (i9 == -1) {
                                i9 = this.f12308zyhKq;
                            }
                            this.f12314zyhKqkFVOX = i9;
                        } else {
                            iIntValue = -1;
                        }
                        i6 = this.f12276EcrQTnpuWeU;
                        if (i6 != iIntValue || (i7 = this.f12314zyhKqkFVOX) == iIntValue) {
                            f = -1.0f;
                        } else {
                            f = (this.f12308zyhKq * i6) / (this.f12295qkFVOXoB * i7);
                        }
                        ColorInfo colorInfoM7362zyhKqkFVOX = this.f12321hKqkFVOX ? new ColorInfo.Builder().m7360RSAaYb(this.f12300EcrQTnpuWeUz).m7361ixm(this.f12283RSAaY).m7365oBRSAaY(this.f12281VOXoBRSAa).m7363jtfZsNJMlC(m12503puWeUzyhK()).m7364qkFVOXoBRSAaY(this.f12294RSAaYbLdHgwGP).m7359EcrQTnpuWeUzy(this.f12294RSAaYbLdHgwGP).m7362zyhKqkFVOX() : null;
                        if (this.f12304zyhKqkFVOX != null && MatroskaExtractor.f12207EcrQTnpuW.containsKey(this.f12304zyhKqkFVOX)) {
                            iIntValue = ((Integer) MatroskaExtractor.f12207EcrQTnpuW.get(this.f12304zyhKqkFVOX)).intValue();
                        }
                        if (this.f12290DjtfZsNJMl == 0 && Float.compare(this.f12298ixm, 0.0f) == 0 && Float.compare(this.f12286lCixm, 0.0f) == 0) {
                            if (Float.compare(this.f12311xm, 0.0f) == 0) {
                                iIntValue = 0;
                            } else if (Float.compare(this.f12311xm, 90.0f) == 0) {
                                iIntValue = 90;
                            } else if (Float.compare(this.f12311xm, -180.0f) != 0 || Float.compare(this.f12311xm, 180.0f) == 0) {
                                iIntValue = 180;
                            } else if (Float.compare(this.f12311xm, -90.0f) == 0) {
                                iIntValue = 270;
                            }
                        }
                        builder.m7475oBRSAaYbLdHgwGPD(this.f12295qkFVOXoB).m7474tfZsNJMlCixm(this.f12308zyhKq).m7444EcrQTnpuW(f).m7446x30d4d93a(iIntValue).m7442hKqkFVOXoB(this.f12289sNJMlCixm).m7464qkFVOXoB(this.f12309AaYbLdHgwGPDjtfZ).m7471VOXoBRSAaYb(colorInfoM7362zyhKqkFVOX);
                        i5 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3) && !"text/x-ssa".equals(str3) && !"text/vtt".equals(str3) && !"application/vobsub".equals(str3) && !"application/pgs".equals(str3) && !"application/dvbsubs".equals(str3)) {
                            throw ParserException.m7662zyhKqkFVOX("Unexpected MIME type.", null);
                        }
                        i5 = 3;
                    }
                    if (this.f12304zyhKqkFVOX != null && !MatroskaExtractor.f12207EcrQTnpuW.containsKey(this.f12304zyhKqkFVOX)) {
                        builder.m7459Cixm(this.f12304zyhKqkFVOX);
                    }
                    Format formatM7454eUzyhK = builder.m7463YbLdHgwG(i).m7450AaYbLdH(str3).m7466zyhK(i3).m7455SAaYbLdH(this.f12282LdHgwGPDjtfZ).m7462xm(i10).m7445(listSingletonList).m7447xb13f1487(str).m7456x6428a58a(this.f12271DjtfZs).m7454eUzyhK();
                    TrackOutput trackOutputMo9268RSAaYb = extractorOutput.mo9268RSAaYb(this.f12299ixm, i5);
                    this.f12320tfZsNJMlCixm = trackOutputMo9268RSAaYb;
                    trackOutputMo9268RSAaYb.mo11108oBRSAaY(formatM7454eUzyhK);
                    return;
                case 2:
                    if (m12493DjtfZs(new ParsableByteArray(m12506qkFVOXoBRSAaY(this.f12270EcrQTnpuWeUzy)))) {
                        int iM8356SAaYbLdH = Util.m8356SAaYbLdH(this.f12296sNJMlCixm);
                        if (iM8356SAaYbLdH == 0) {
                            Log.m8166puWeUzyhK("MatroskaExtractor", "Unsupported PCM bit depth: " + this.f12296sNJMlCixm + ". Setting mimeType to audio/x-unknown");
                        } else {
                            i2 = iM8356SAaYbLdH;
                            listSingletonList = null;
                            str = null;
                            i3 = -1;
                        }
                        if (this.f12275xb13f1487 != null) {
                            str = dolbyVisionConfigM12113zyhKqkFVOX.f11797ixm;
                            str5 = "video/dolby-vision";
                        }
                        str3 = str5;
                        boolean z2 = this.f12319Cixm;
                        if (this.f12307ixm) {
                            i4 = 2;
                        } else {
                            i4 = 0;
                        }
                        int i11 = i4 | (z2 ? 1 : 0);
                        builder = new Format.Builder();
                        if (MimeTypes.m7654YbLdHgwGPDjtfZsN(str3)) {
                            if (MimeTypes.m7655zyhKq(str3)) {
                                if (this.f12313OXoBRSAaYbL == 0) {
                                    i8 = this.f12276EcrQTnpuWeU;
                                    iIntValue = -1;
                                    if (i8 == -1) {
                                        i8 = this.f12295qkFVOXoB;
                                    }
                                    this.f12276EcrQTnpuWeU = i8;
                                    i9 = this.f12314zyhKqkFVOX;
                                    if (i9 == -1) {
                                        i9 = this.f12308zyhKq;
                                    }
                                    this.f12314zyhKqkFVOX = i9;
                                } else {
                                    iIntValue = -1;
                                }
                                i6 = this.f12276EcrQTnpuWeU;
                                if (i6 != iIntValue) {
                                    f = -1.0f;
                                } else {
                                    f = -1.0f;
                                }
                                if (this.f12321hKqkFVOX) {
                                }
                                if (this.f12304zyhKqkFVOX != null) {
                                    iIntValue = ((Integer) MatroskaExtractor.f12207EcrQTnpuW.get(this.f12304zyhKqkFVOX)).intValue();
                                }
                                if (this.f12290DjtfZsNJMl == 0) {
                                    if (Float.compare(this.f12311xm, 0.0f) == 0) {
                                        iIntValue = 0;
                                    } else if (Float.compare(this.f12311xm, 90.0f) == 0) {
                                        iIntValue = 90;
                                    } else if (Float.compare(this.f12311xm, -180.0f) != 0) {
                                        iIntValue = 180;
                                    } else {
                                        iIntValue = 180;
                                    }
                                }
                                builder.m7475oBRSAaYbLdHgwGPD(this.f12295qkFVOXoB).m7474tfZsNJMlCixm(this.f12308zyhKq).m7444EcrQTnpuW(f).m7446x30d4d93a(iIntValue).m7442hKqkFVOXoB(this.f12289sNJMlCixm).m7464qkFVOXoB(this.f12309AaYbLdHgwGPDjtfZ).m7471VOXoBRSAaYb(colorInfoM7362zyhKqkFVOX);
                                i5 = 2;
                            } else {
                                if ("application/x-subrip".equals(str3)) {
                                }
                                i5 = 3;
                            }
                            break;
                        } else {
                            builder.m7449OXoBRS(this.f12316VOXoBRSAaYb).m7476oBRSAaYb(this.f12279zyhKq).m7453kFVOXoBRSAaY(i2);
                            i5 = 1;
                        }
                        if (this.f12304zyhKqkFVOX != null) {
                            builder.m7459Cixm(this.f12304zyhKqkFVOX);
                        }
                        Format formatM7454eUzyhK2 = builder.m7463YbLdHgwG(i).m7450AaYbLdH(str3).m7466zyhK(i3).m7455SAaYbLdH(this.f12282LdHgwGPDjtfZ).m7462xm(i11).m7445(listSingletonList).m7447xb13f1487(str).m7456x6428a58a(this.f12271DjtfZs).m7454eUzyhK();
                        TrackOutput trackOutputMo9268RSAaYb2 = extractorOutput.mo9268RSAaYb(this.f12299ixm, i5);
                        this.f12320tfZsNJMlCixm = trackOutputMo9268RSAaYb2;
                        trackOutputMo9268RSAaYb2.mo11108oBRSAaY(formatM7454eUzyhK2);
                        return;
                    }
                    Log.m8166puWeUzyhK("MatroskaExtractor", "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown");
                    listSingletonList = null;
                    str = null;
                    str5 = "audio/x-unknown";
                    i3 = -1;
                    i2 = -1;
                    if (this.f12275xb13f1487 != null) {
                        str = dolbyVisionConfigM12113zyhKqkFVOX.f11797ixm;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z3 = this.f12319Cixm;
                    if (this.f12307ixm) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    int i12 = i4 | (z3 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.m7654YbLdHgwGPDjtfZsN(str3)) {
                        if (MimeTypes.m7655zyhKq(str3)) {
                            if (this.f12313OXoBRSAaYbL == 0) {
                                i8 = this.f12276EcrQTnpuWeU;
                                iIntValue = -1;
                                if (i8 == -1) {
                                    i8 = this.f12295qkFVOXoB;
                                }
                                this.f12276EcrQTnpuWeU = i8;
                                i9 = this.f12314zyhKqkFVOX;
                                if (i9 == -1) {
                                    i9 = this.f12308zyhKq;
                                }
                                this.f12314zyhKqkFVOX = i9;
                            } else {
                                iIntValue = -1;
                            }
                            i6 = this.f12276EcrQTnpuWeU;
                            if (i6 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.f12321hKqkFVOX) {
                            }
                            if (this.f12304zyhKqkFVOX != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f12207EcrQTnpuW.get(this.f12304zyhKqkFVOX)).intValue();
                            }
                            if (this.f12290DjtfZsNJMl == 0) {
                                if (Float.compare(this.f12311xm, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f12311xm, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f12311xm, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m7475oBRSAaYbLdHgwGPD(this.f12295qkFVOXoB).m7474tfZsNJMlCixm(this.f12308zyhKq).m7444EcrQTnpuW(f).m7446x30d4d93a(iIntValue).m7442hKqkFVOXoB(this.f12289sNJMlCixm).m7464qkFVOXoB(this.f12309AaYbLdHgwGPDjtfZ).m7471VOXoBRSAaYb(colorInfoM7362zyhKqkFVOX);
                            i5 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i5 = 3;
                        }
                        break;
                    } else {
                        builder.m7449OXoBRS(this.f12316VOXoBRSAaYb).m7476oBRSAaYb(this.f12279zyhKq).m7453kFVOXoBRSAaY(i2);
                        i5 = 1;
                    }
                    if (this.f12304zyhKqkFVOX != null) {
                        builder.m7459Cixm(this.f12304zyhKqkFVOX);
                    }
                    Format formatM7454eUzyhK3 = builder.m7463YbLdHgwG(i).m7450AaYbLdH(str3).m7466zyhK(i3).m7455SAaYbLdH(this.f12282LdHgwGPDjtfZ).m7462xm(i12).m7445(listSingletonList).m7447xb13f1487(str).m7456x6428a58a(this.f12271DjtfZs).m7454eUzyhK();
                    TrackOutput trackOutputMo9268RSAaYb3 = extractorOutput.mo9268RSAaYb(this.f12299ixm, i5);
                    this.f12320tfZsNJMlCixm = trackOutputMo9268RSAaYb3;
                    trackOutputMo9268RSAaYb3.mo11108oBRSAaY(formatM7454eUzyhK3);
                    return;
                case 3:
                    this.f12291x6428a58a = new TrueHdSampleRechunker();
                    str5 = "audio/true-hd";
                    listSingletonList = null;
                    str = null;
                    i3 = -1;
                    i2 = -1;
                    if (this.f12275xb13f1487 != null) {
                        str = dolbyVisionConfigM12113zyhKqkFVOX.f11797ixm;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z4 = this.f12319Cixm;
                    if (this.f12307ixm) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    int i13 = i4 | (z4 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.m7654YbLdHgwGPDjtfZsN(str3)) {
                        if (MimeTypes.m7655zyhKq(str3)) {
                            if (this.f12313OXoBRSAaYbL == 0) {
                                i8 = this.f12276EcrQTnpuWeU;
                                iIntValue = -1;
                                if (i8 == -1) {
                                    i8 = this.f12295qkFVOXoB;
                                }
                                this.f12276EcrQTnpuWeU = i8;
                                i9 = this.f12314zyhKqkFVOX;
                                if (i9 == -1) {
                                    i9 = this.f12308zyhKq;
                                }
                                this.f12314zyhKqkFVOX = i9;
                            } else {
                                iIntValue = -1;
                            }
                            i6 = this.f12276EcrQTnpuWeU;
                            if (i6 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.f12321hKqkFVOX) {
                            }
                            if (this.f12304zyhKqkFVOX != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f12207EcrQTnpuW.get(this.f12304zyhKqkFVOX)).intValue();
                            }
                            if (this.f12290DjtfZsNJMl == 0) {
                                if (Float.compare(this.f12311xm, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f12311xm, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f12311xm, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m7475oBRSAaYbLdHgwGPD(this.f12295qkFVOXoB).m7474tfZsNJMlCixm(this.f12308zyhKq).m7444EcrQTnpuW(f).m7446x30d4d93a(iIntValue).m7442hKqkFVOXoB(this.f12289sNJMlCixm).m7464qkFVOXoB(this.f12309AaYbLdHgwGPDjtfZ).m7471VOXoBRSAaYb(colorInfoM7362zyhKqkFVOX);
                            i5 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i5 = 3;
                        }
                        break;
                    } else {
                        builder.m7449OXoBRS(this.f12316VOXoBRSAaYb).m7476oBRSAaYb(this.f12279zyhKq).m7453kFVOXoBRSAaY(i2);
                        i5 = 1;
                    }
                    if (this.f12304zyhKqkFVOX != null) {
                        builder.m7459Cixm(this.f12304zyhKqkFVOX);
                    }
                    Format formatM7454eUzyhK4 = builder.m7463YbLdHgwG(i).m7450AaYbLdH(str3).m7466zyhK(i3).m7455SAaYbLdH(this.f12282LdHgwGPDjtfZ).m7462xm(i13).m7445(listSingletonList).m7447xb13f1487(str).m7456x6428a58a(this.f12271DjtfZs).m7454eUzyhK();
                    TrackOutput trackOutputMo9268RSAaYb4 = extractorOutput.mo9268RSAaYb(this.f12299ixm, i5);
                    this.f12320tfZsNJMlCixm = trackOutputMo9268RSAaYb4;
                    trackOutputMo9268RSAaYb4.mo11108oBRSAaY(formatM7454eUzyhK4);
                    return;
                case 4:
                    listSingletonList = m12495qkFVOXoB(m12506qkFVOXoBRSAaY(this.f12270EcrQTnpuWeUzy));
                    str5 = "audio/vorbis";
                    i3 = 8192;
                    str = null;
                    i2 = -1;
                    if (this.f12275xb13f1487 != null) {
                        str = dolbyVisionConfigM12113zyhKqkFVOX.f11797ixm;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z5 = this.f12319Cixm;
                    if (this.f12307ixm) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    int i14 = i4 | (z5 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.m7654YbLdHgwGPDjtfZsN(str3)) {
                        if (MimeTypes.m7655zyhKq(str3)) {
                            if (this.f12313OXoBRSAaYbL == 0) {
                                i8 = this.f12276EcrQTnpuWeU;
                                iIntValue = -1;
                                if (i8 == -1) {
                                    i8 = this.f12295qkFVOXoB;
                                }
                                this.f12276EcrQTnpuWeU = i8;
                                i9 = this.f12314zyhKqkFVOX;
                                if (i9 == -1) {
                                    i9 = this.f12308zyhKq;
                                }
                                this.f12314zyhKqkFVOX = i9;
                            } else {
                                iIntValue = -1;
                            }
                            i6 = this.f12276EcrQTnpuWeU;
                            if (i6 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.f12321hKqkFVOX) {
                            }
                            if (this.f12304zyhKqkFVOX != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f12207EcrQTnpuW.get(this.f12304zyhKqkFVOX)).intValue();
                            }
                            if (this.f12290DjtfZsNJMl == 0) {
                                if (Float.compare(this.f12311xm, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f12311xm, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f12311xm, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m7475oBRSAaYbLdHgwGPD(this.f12295qkFVOXoB).m7474tfZsNJMlCixm(this.f12308zyhKq).m7444EcrQTnpuW(f).m7446x30d4d93a(iIntValue).m7442hKqkFVOXoB(this.f12289sNJMlCixm).m7464qkFVOXoB(this.f12309AaYbLdHgwGPDjtfZ).m7471VOXoBRSAaYb(colorInfoM7362zyhKqkFVOX);
                            i5 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i5 = 3;
                        }
                        break;
                    } else {
                        builder.m7449OXoBRS(this.f12316VOXoBRSAaYb).m7476oBRSAaYb(this.f12279zyhKq).m7453kFVOXoBRSAaY(i2);
                        i5 = 1;
                    }
                    if (this.f12304zyhKqkFVOX != null) {
                        builder.m7459Cixm(this.f12304zyhKqkFVOX);
                    }
                    Format formatM7454eUzyhK5 = builder.m7463YbLdHgwG(i).m7450AaYbLdH(str3).m7466zyhK(i3).m7455SAaYbLdH(this.f12282LdHgwGPDjtfZ).m7462xm(i14).m7445(listSingletonList).m7447xb13f1487(str).m7456x6428a58a(this.f12271DjtfZs).m7454eUzyhK();
                    TrackOutput trackOutputMo9268RSAaYb5 = extractorOutput.mo9268RSAaYb(this.f12299ixm, i5);
                    this.f12320tfZsNJMlCixm = trackOutputMo9268RSAaYb5;
                    trackOutputMo9268RSAaYb5.mo11108oBRSAaY(formatM7454eUzyhK5);
                    return;
                case 5:
                    str5 = "audio/mpeg-L2";
                    listSingletonList = null;
                    str = null;
                    i3 = Buffer.SEGMENTING_THRESHOLD;
                    i2 = -1;
                    if (this.f12275xb13f1487 != null) {
                        str = dolbyVisionConfigM12113zyhKqkFVOX.f11797ixm;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z6 = this.f12319Cixm;
                    if (this.f12307ixm) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    int i15 = i4 | (z6 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.m7654YbLdHgwGPDjtfZsN(str3)) {
                        if (MimeTypes.m7655zyhKq(str3)) {
                            if (this.f12313OXoBRSAaYbL == 0) {
                                i8 = this.f12276EcrQTnpuWeU;
                                iIntValue = -1;
                                if (i8 == -1) {
                                    i8 = this.f12295qkFVOXoB;
                                }
                                this.f12276EcrQTnpuWeU = i8;
                                i9 = this.f12314zyhKqkFVOX;
                                if (i9 == -1) {
                                    i9 = this.f12308zyhKq;
                                }
                                this.f12314zyhKqkFVOX = i9;
                            } else {
                                iIntValue = -1;
                            }
                            i6 = this.f12276EcrQTnpuWeU;
                            if (i6 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.f12321hKqkFVOX) {
                            }
                            if (this.f12304zyhKqkFVOX != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f12207EcrQTnpuW.get(this.f12304zyhKqkFVOX)).intValue();
                            }
                            if (this.f12290DjtfZsNJMl == 0) {
                                if (Float.compare(this.f12311xm, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f12311xm, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f12311xm, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m7475oBRSAaYbLdHgwGPD(this.f12295qkFVOXoB).m7474tfZsNJMlCixm(this.f12308zyhKq).m7444EcrQTnpuW(f).m7446x30d4d93a(iIntValue).m7442hKqkFVOXoB(this.f12289sNJMlCixm).m7464qkFVOXoB(this.f12309AaYbLdHgwGPDjtfZ).m7471VOXoBRSAaYb(colorInfoM7362zyhKqkFVOX);
                            i5 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i5 = 3;
                        }
                        break;
                    } else {
                        builder.m7449OXoBRS(this.f12316VOXoBRSAaYb).m7476oBRSAaYb(this.f12279zyhKq).m7453kFVOXoBRSAaY(i2);
                        i5 = 1;
                    }
                    if (this.f12304zyhKqkFVOX != null) {
                        builder.m7459Cixm(this.f12304zyhKqkFVOX);
                    }
                    Format formatM7454eUzyhK6 = builder.m7463YbLdHgwG(i).m7450AaYbLdH(str3).m7466zyhK(i3).m7455SAaYbLdH(this.f12282LdHgwGPDjtfZ).m7462xm(i15).m7445(listSingletonList).m7447xb13f1487(str).m7456x6428a58a(this.f12271DjtfZs).m7454eUzyhK();
                    TrackOutput trackOutputMo9268RSAaYb6 = extractorOutput.mo9268RSAaYb(this.f12299ixm, i5);
                    this.f12320tfZsNJMlCixm = trackOutputMo9268RSAaYb6;
                    trackOutputMo9268RSAaYb6.mo11108oBRSAaY(formatM7454eUzyhK6);
                    return;
                case 6:
                    str5 = "audio/mpeg";
                    listSingletonList = null;
                    str = null;
                    i3 = Buffer.SEGMENTING_THRESHOLD;
                    i2 = -1;
                    if (this.f12275xb13f1487 != null) {
                        str = dolbyVisionConfigM12113zyhKqkFVOX.f11797ixm;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z7 = this.f12319Cixm;
                    if (this.f12307ixm) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    int i16 = i4 | (z7 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.m7654YbLdHgwGPDjtfZsN(str3)) {
                        if (MimeTypes.m7655zyhKq(str3)) {
                            if (this.f12313OXoBRSAaYbL == 0) {
                                i8 = this.f12276EcrQTnpuWeU;
                                iIntValue = -1;
                                if (i8 == -1) {
                                    i8 = this.f12295qkFVOXoB;
                                }
                                this.f12276EcrQTnpuWeU = i8;
                                i9 = this.f12314zyhKqkFVOX;
                                if (i9 == -1) {
                                    i9 = this.f12308zyhKq;
                                }
                                this.f12314zyhKqkFVOX = i9;
                            } else {
                                iIntValue = -1;
                            }
                            i6 = this.f12276EcrQTnpuWeU;
                            if (i6 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.f12321hKqkFVOX) {
                            }
                            if (this.f12304zyhKqkFVOX != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f12207EcrQTnpuW.get(this.f12304zyhKqkFVOX)).intValue();
                            }
                            if (this.f12290DjtfZsNJMl == 0) {
                                if (Float.compare(this.f12311xm, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f12311xm, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f12311xm, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m7475oBRSAaYbLdHgwGPD(this.f12295qkFVOXoB).m7474tfZsNJMlCixm(this.f12308zyhKq).m7444EcrQTnpuW(f).m7446x30d4d93a(iIntValue).m7442hKqkFVOXoB(this.f12289sNJMlCixm).m7464qkFVOXoB(this.f12309AaYbLdHgwGPDjtfZ).m7471VOXoBRSAaYb(colorInfoM7362zyhKqkFVOX);
                            i5 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i5 = 3;
                        }
                        break;
                    } else {
                        builder.m7449OXoBRS(this.f12316VOXoBRSAaYb).m7476oBRSAaYb(this.f12279zyhKq).m7453kFVOXoBRSAaY(i2);
                        i5 = 1;
                    }
                    if (this.f12304zyhKqkFVOX != null) {
                        builder.m7459Cixm(this.f12304zyhKqkFVOX);
                    }
                    Format formatM7454eUzyhK7 = builder.m7463YbLdHgwG(i).m7450AaYbLdH(str3).m7466zyhK(i3).m7455SAaYbLdH(this.f12282LdHgwGPDjtfZ).m7462xm(i16).m7445(listSingletonList).m7447xb13f1487(str).m7456x6428a58a(this.f12271DjtfZs).m7454eUzyhK();
                    TrackOutput trackOutputMo9268RSAaYb7 = extractorOutput.mo9268RSAaYb(this.f12299ixm, i5);
                    this.f12320tfZsNJMlCixm = trackOutputMo9268RSAaYb7;
                    trackOutputMo9268RSAaYb7.mo11108oBRSAaY(formatM7454eUzyhK7);
                    return;
                case 7:
                    Pair pairM12498YbLdHgwGPDjtfZsN = m12498YbLdHgwGPDjtfZsN(new ParsableByteArray(m12506qkFVOXoBRSAaY(this.f12270EcrQTnpuWeUzy)));
                    str5 = (String) pairM12498YbLdHgwGPDjtfZsN.first;
                    listSingletonList = (List) pairM12498YbLdHgwGPDjtfZsN.second;
                    str = null;
                    i3 = -1;
                    i2 = -1;
                    if (this.f12275xb13f1487 != null) {
                        str = dolbyVisionConfigM12113zyhKqkFVOX.f11797ixm;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z8 = this.f12319Cixm;
                    if (this.f12307ixm) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    int i17 = i4 | (z8 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.m7654YbLdHgwGPDjtfZsN(str3)) {
                        if (MimeTypes.m7655zyhKq(str3)) {
                            if (this.f12313OXoBRSAaYbL == 0) {
                                i8 = this.f12276EcrQTnpuWeU;
                                iIntValue = -1;
                                if (i8 == -1) {
                                    i8 = this.f12295qkFVOXoB;
                                }
                                this.f12276EcrQTnpuWeU = i8;
                                i9 = this.f12314zyhKqkFVOX;
                                if (i9 == -1) {
                                    i9 = this.f12308zyhKq;
                                }
                                this.f12314zyhKqkFVOX = i9;
                            } else {
                                iIntValue = -1;
                            }
                            i6 = this.f12276EcrQTnpuWeU;
                            if (i6 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.f12321hKqkFVOX) {
                            }
                            if (this.f12304zyhKqkFVOX != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f12207EcrQTnpuW.get(this.f12304zyhKqkFVOX)).intValue();
                            }
                            if (this.f12290DjtfZsNJMl == 0) {
                                if (Float.compare(this.f12311xm, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f12311xm, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f12311xm, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m7475oBRSAaYbLdHgwGPD(this.f12295qkFVOXoB).m7474tfZsNJMlCixm(this.f12308zyhKq).m7444EcrQTnpuW(f).m7446x30d4d93a(iIntValue).m7442hKqkFVOXoB(this.f12289sNJMlCixm).m7464qkFVOXoB(this.f12309AaYbLdHgwGPDjtfZ).m7471VOXoBRSAaYb(colorInfoM7362zyhKqkFVOX);
                            i5 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i5 = 3;
                        }
                        break;
                    } else {
                        builder.m7449OXoBRS(this.f12316VOXoBRSAaYb).m7476oBRSAaYb(this.f12279zyhKq).m7453kFVOXoBRSAaY(i2);
                        i5 = 1;
                    }
                    if (this.f12304zyhKqkFVOX != null) {
                        builder.m7459Cixm(this.f12304zyhKqkFVOX);
                    }
                    Format formatM7454eUzyhK8 = builder.m7463YbLdHgwG(i).m7450AaYbLdH(str3).m7466zyhK(i3).m7455SAaYbLdH(this.f12282LdHgwGPDjtfZ).m7462xm(i17).m7445(listSingletonList).m7447xb13f1487(str).m7456x6428a58a(this.f12271DjtfZs).m7454eUzyhK();
                    TrackOutput trackOutputMo9268RSAaYb8 = extractorOutput.mo9268RSAaYb(this.f12299ixm, i5);
                    this.f12320tfZsNJMlCixm = trackOutputMo9268RSAaYb8;
                    trackOutputMo9268RSAaYb8.mo11108oBRSAaY(formatM7454eUzyhK8);
                    return;
                case 8:
                    byte[] bArr2 = new byte[4];
                    System.arraycopy(m12506qkFVOXoBRSAaY(this.f12270EcrQTnpuWeUzy), 0, bArr2, 0, 4);
                    listSingletonList = TnpuWeUzyhK.m22172hKqkFVOX(bArr2);
                    str = null;
                    str5 = "application/dvbsubs";
                    i3 = -1;
                    i2 = -1;
                    if (this.f12275xb13f1487 != null) {
                        str = dolbyVisionConfigM12113zyhKqkFVOX.f11797ixm;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z9 = this.f12319Cixm;
                    if (this.f12307ixm) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    int i18 = i4 | (z9 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.m7654YbLdHgwGPDjtfZsN(str3)) {
                        if (MimeTypes.m7655zyhKq(str3)) {
                            if (this.f12313OXoBRSAaYbL == 0) {
                                i8 = this.f12276EcrQTnpuWeU;
                                iIntValue = -1;
                                if (i8 == -1) {
                                    i8 = this.f12295qkFVOXoB;
                                }
                                this.f12276EcrQTnpuWeU = i8;
                                i9 = this.f12314zyhKqkFVOX;
                                if (i9 == -1) {
                                    i9 = this.f12308zyhKq;
                                }
                                this.f12314zyhKqkFVOX = i9;
                            } else {
                                iIntValue = -1;
                            }
                            i6 = this.f12276EcrQTnpuWeU;
                            if (i6 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.f12321hKqkFVOX) {
                            }
                            if (this.f12304zyhKqkFVOX != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f12207EcrQTnpuW.get(this.f12304zyhKqkFVOX)).intValue();
                            }
                            if (this.f12290DjtfZsNJMl == 0) {
                                if (Float.compare(this.f12311xm, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f12311xm, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f12311xm, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m7475oBRSAaYbLdHgwGPD(this.f12295qkFVOXoB).m7474tfZsNJMlCixm(this.f12308zyhKq).m7444EcrQTnpuW(f).m7446x30d4d93a(iIntValue).m7442hKqkFVOXoB(this.f12289sNJMlCixm).m7464qkFVOXoB(this.f12309AaYbLdHgwGPDjtfZ).m7471VOXoBRSAaYb(colorInfoM7362zyhKqkFVOX);
                            i5 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i5 = 3;
                        }
                        break;
                    } else {
                        builder.m7449OXoBRS(this.f12316VOXoBRSAaYb).m7476oBRSAaYb(this.f12279zyhKq).m7453kFVOXoBRSAaY(i2);
                        i5 = 1;
                    }
                    if (this.f12304zyhKqkFVOX != null) {
                        builder.m7459Cixm(this.f12304zyhKqkFVOX);
                    }
                    Format formatM7454eUzyhK9 = builder.m7463YbLdHgwG(i).m7450AaYbLdH(str3).m7466zyhK(i3).m7455SAaYbLdH(this.f12282LdHgwGPDjtfZ).m7462xm(i18).m7445(listSingletonList).m7447xb13f1487(str).m7456x6428a58a(this.f12271DjtfZs).m7454eUzyhK();
                    TrackOutput trackOutputMo9268RSAaYb9 = extractorOutput.mo9268RSAaYb(this.f12299ixm, i5);
                    this.f12320tfZsNJMlCixm = trackOutputMo9268RSAaYb9;
                    trackOutputMo9268RSAaYb9.mo11108oBRSAaY(formatM7454eUzyhK9);
                    return;
                case 10:
                    AvcConfig avcConfigM12032EcrQTnpuWeUzy = AvcConfig.m12032EcrQTnpuWeUzy(new ParsableByteArray(m12506qkFVOXoBRSAaY(this.f12270EcrQTnpuWeUzy)));
                    list = avcConfigM12032EcrQTnpuWeUzy.f11725zyhKqkFVOX;
                    this.f12301YbLdHgwG = avcConfigM12032EcrQTnpuWeUzy.f11718EcrQTnpuWeUzy;
                    str2 = avcConfigM12032EcrQTnpuWeUzy.f11719DjtfZs;
                    str5 = "video/avc";
                    List list2 = list;
                    str = str2;
                    listSingletonList = list2;
                    i3 = -1;
                    i2 = -1;
                    if (this.f12275xb13f1487 != null) {
                        str = dolbyVisionConfigM12113zyhKqkFVOX.f11797ixm;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z10 = this.f12319Cixm;
                    if (this.f12307ixm) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    int i19 = i4 | (z10 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.m7654YbLdHgwGPDjtfZsN(str3)) {
                        if (MimeTypes.m7655zyhKq(str3)) {
                            if (this.f12313OXoBRSAaYbL == 0) {
                                i8 = this.f12276EcrQTnpuWeU;
                                iIntValue = -1;
                                if (i8 == -1) {
                                    i8 = this.f12295qkFVOXoB;
                                }
                                this.f12276EcrQTnpuWeU = i8;
                                i9 = this.f12314zyhKqkFVOX;
                                if (i9 == -1) {
                                    i9 = this.f12308zyhKq;
                                }
                                this.f12314zyhKqkFVOX = i9;
                            } else {
                                iIntValue = -1;
                            }
                            i6 = this.f12276EcrQTnpuWeU;
                            if (i6 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.f12321hKqkFVOX) {
                            }
                            if (this.f12304zyhKqkFVOX != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f12207EcrQTnpuW.get(this.f12304zyhKqkFVOX)).intValue();
                            }
                            if (this.f12290DjtfZsNJMl == 0) {
                                if (Float.compare(this.f12311xm, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f12311xm, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f12311xm, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m7475oBRSAaYbLdHgwGPD(this.f12295qkFVOXoB).m7474tfZsNJMlCixm(this.f12308zyhKq).m7444EcrQTnpuW(f).m7446x30d4d93a(iIntValue).m7442hKqkFVOXoB(this.f12289sNJMlCixm).m7464qkFVOXoB(this.f12309AaYbLdHgwGPDjtfZ).m7471VOXoBRSAaYb(colorInfoM7362zyhKqkFVOX);
                            i5 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i5 = 3;
                        }
                        break;
                    } else {
                        builder.m7449OXoBRS(this.f12316VOXoBRSAaYb).m7476oBRSAaYb(this.f12279zyhKq).m7453kFVOXoBRSAaY(i2);
                        i5 = 1;
                    }
                    if (this.f12304zyhKqkFVOX != null) {
                        builder.m7459Cixm(this.f12304zyhKqkFVOX);
                    }
                    Format formatM7454eUzyhK10 = builder.m7463YbLdHgwG(i).m7450AaYbLdH(str3).m7466zyhK(i3).m7455SAaYbLdH(this.f12282LdHgwGPDjtfZ).m7462xm(i19).m7445(listSingletonList).m7447xb13f1487(str).m7456x6428a58a(this.f12271DjtfZs).m7454eUzyhK();
                    TrackOutput trackOutputMo9268RSAaYb10 = extractorOutput.mo9268RSAaYb(this.f12299ixm, i5);
                    this.f12320tfZsNJMlCixm = trackOutputMo9268RSAaYb10;
                    trackOutputMo9268RSAaYb10.mo11108oBRSAaY(formatM7454eUzyhK10);
                    return;
                case 11:
                    listSingletonList = TnpuWeUzyhK.m22172hKqkFVOX(m12506qkFVOXoBRSAaY(this.f12270EcrQTnpuWeUzy));
                    str = null;
                    str5 = "application/vobsub";
                    i3 = -1;
                    i2 = -1;
                    if (this.f12275xb13f1487 != null) {
                        str = dolbyVisionConfigM12113zyhKqkFVOX.f11797ixm;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z11 = this.f12319Cixm;
                    if (this.f12307ixm) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    int i110 = i4 | (z11 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.m7654YbLdHgwGPDjtfZsN(str3)) {
                        if (MimeTypes.m7655zyhKq(str3)) {
                            if (this.f12313OXoBRSAaYbL == 0) {
                                i8 = this.f12276EcrQTnpuWeU;
                                iIntValue = -1;
                                if (i8 == -1) {
                                    i8 = this.f12295qkFVOXoB;
                                }
                                this.f12276EcrQTnpuWeU = i8;
                                i9 = this.f12314zyhKqkFVOX;
                                if (i9 == -1) {
                                    i9 = this.f12308zyhKq;
                                }
                                this.f12314zyhKqkFVOX = i9;
                            } else {
                                iIntValue = -1;
                            }
                            i6 = this.f12276EcrQTnpuWeU;
                            if (i6 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.f12321hKqkFVOX) {
                            }
                            if (this.f12304zyhKqkFVOX != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f12207EcrQTnpuW.get(this.f12304zyhKqkFVOX)).intValue();
                            }
                            if (this.f12290DjtfZsNJMl == 0) {
                                if (Float.compare(this.f12311xm, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f12311xm, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f12311xm, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m7475oBRSAaYbLdHgwGPD(this.f12295qkFVOXoB).m7474tfZsNJMlCixm(this.f12308zyhKq).m7444EcrQTnpuW(f).m7446x30d4d93a(iIntValue).m7442hKqkFVOXoB(this.f12289sNJMlCixm).m7464qkFVOXoB(this.f12309AaYbLdHgwGPDjtfZ).m7471VOXoBRSAaYb(colorInfoM7362zyhKqkFVOX);
                            i5 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i5 = 3;
                        }
                        break;
                    } else {
                        builder.m7449OXoBRS(this.f12316VOXoBRSAaYb).m7476oBRSAaYb(this.f12279zyhKq).m7453kFVOXoBRSAaY(i2);
                        i5 = 1;
                    }
                    if (this.f12304zyhKqkFVOX != null) {
                        builder.m7459Cixm(this.f12304zyhKqkFVOX);
                    }
                    Format formatM7454eUzyhK11 = builder.m7463YbLdHgwG(i).m7450AaYbLdH(str3).m7466zyhK(i3).m7455SAaYbLdH(this.f12282LdHgwGPDjtfZ).m7462xm(i110).m7445(listSingletonList).m7447xb13f1487(str).m7456x6428a58a(this.f12271DjtfZs).m7454eUzyhK();
                    TrackOutput trackOutputMo9268RSAaYb11 = extractorOutput.mo9268RSAaYb(this.f12299ixm, i5);
                    this.f12320tfZsNJMlCixm = trackOutputMo9268RSAaYb11;
                    trackOutputMo9268RSAaYb11.mo11108oBRSAaY(formatM7454eUzyhK11);
                    return;
                case 12:
                    str5 = "audio/vnd.dts.hd";
                    listSingletonList = null;
                    str = null;
                    i3 = -1;
                    i2 = -1;
                    if (this.f12275xb13f1487 != null) {
                        str = dolbyVisionConfigM12113zyhKqkFVOX.f11797ixm;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z12 = this.f12319Cixm;
                    if (this.f12307ixm) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    int i111 = i4 | (z12 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.m7654YbLdHgwGPDjtfZsN(str3)) {
                        if (MimeTypes.m7655zyhKq(str3)) {
                            if (this.f12313OXoBRSAaYbL == 0) {
                                i8 = this.f12276EcrQTnpuWeU;
                                iIntValue = -1;
                                if (i8 == -1) {
                                    i8 = this.f12295qkFVOXoB;
                                }
                                this.f12276EcrQTnpuWeU = i8;
                                i9 = this.f12314zyhKqkFVOX;
                                if (i9 == -1) {
                                    i9 = this.f12308zyhKq;
                                }
                                this.f12314zyhKqkFVOX = i9;
                            } else {
                                iIntValue = -1;
                            }
                            i6 = this.f12276EcrQTnpuWeU;
                            if (i6 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.f12321hKqkFVOX) {
                            }
                            if (this.f12304zyhKqkFVOX != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f12207EcrQTnpuW.get(this.f12304zyhKqkFVOX)).intValue();
                            }
                            if (this.f12290DjtfZsNJMl == 0) {
                                if (Float.compare(this.f12311xm, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f12311xm, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f12311xm, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m7475oBRSAaYbLdHgwGPD(this.f12295qkFVOXoB).m7474tfZsNJMlCixm(this.f12308zyhKq).m7444EcrQTnpuW(f).m7446x30d4d93a(iIntValue).m7442hKqkFVOXoB(this.f12289sNJMlCixm).m7464qkFVOXoB(this.f12309AaYbLdHgwGPDjtfZ).m7471VOXoBRSAaYb(colorInfoM7362zyhKqkFVOX);
                            i5 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i5 = 3;
                        }
                        break;
                    } else {
                        builder.m7449OXoBRS(this.f12316VOXoBRSAaYb).m7476oBRSAaYb(this.f12279zyhKq).m7453kFVOXoBRSAaY(i2);
                        i5 = 1;
                    }
                    if (this.f12304zyhKqkFVOX != null) {
                        builder.m7459Cixm(this.f12304zyhKqkFVOX);
                    }
                    Format formatM7454eUzyhK12 = builder.m7463YbLdHgwG(i).m7450AaYbLdH(str3).m7466zyhK(i3).m7455SAaYbLdH(this.f12282LdHgwGPDjtfZ).m7462xm(i111).m7445(listSingletonList).m7447xb13f1487(str).m7456x6428a58a(this.f12271DjtfZs).m7454eUzyhK();
                    TrackOutput trackOutputMo9268RSAaYb12 = extractorOutput.mo9268RSAaYb(this.f12299ixm, i5);
                    this.f12320tfZsNJMlCixm = trackOutputMo9268RSAaYb12;
                    trackOutputMo9268RSAaYb12.mo11108oBRSAaY(formatM7454eUzyhK12);
                    return;
                case 13:
                    listSingletonList = Collections.singletonList(m12506qkFVOXoBRSAaY(this.f12270EcrQTnpuWeUzy));
                    AacUtil.Config configM12015oBRSAaY = AacUtil.m12015oBRSAaY(this.f12305YbLdHgwGPDjtfZsN);
                    this.f12279zyhKq = configM12015oBRSAaY.f11698zyhKqkFVOX;
                    this.f12316VOXoBRSAaYb = configM12015oBRSAaY.f11696EcrQTnpuWeUzy;
                    str = configM12015oBRSAaY.f11697ixm;
                    str5 = "audio/mp4a-latm";
                    i3 = -1;
                    i2 = -1;
                    if (this.f12275xb13f1487 != null) {
                        str = dolbyVisionConfigM12113zyhKqkFVOX.f11797ixm;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z13 = this.f12319Cixm;
                    if (this.f12307ixm) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    int i112 = i4 | (z13 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.m7654YbLdHgwGPDjtfZsN(str3)) {
                        if (MimeTypes.m7655zyhKq(str3)) {
                            if (this.f12313OXoBRSAaYbL == 0) {
                                i8 = this.f12276EcrQTnpuWeU;
                                iIntValue = -1;
                                if (i8 == -1) {
                                    i8 = this.f12295qkFVOXoB;
                                }
                                this.f12276EcrQTnpuWeU = i8;
                                i9 = this.f12314zyhKqkFVOX;
                                if (i9 == -1) {
                                    i9 = this.f12308zyhKq;
                                }
                                this.f12314zyhKqkFVOX = i9;
                            } else {
                                iIntValue = -1;
                            }
                            i6 = this.f12276EcrQTnpuWeU;
                            if (i6 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.f12321hKqkFVOX) {
                            }
                            if (this.f12304zyhKqkFVOX != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f12207EcrQTnpuW.get(this.f12304zyhKqkFVOX)).intValue();
                            }
                            if (this.f12290DjtfZsNJMl == 0) {
                                if (Float.compare(this.f12311xm, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f12311xm, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f12311xm, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m7475oBRSAaYbLdHgwGPD(this.f12295qkFVOXoB).m7474tfZsNJMlCixm(this.f12308zyhKq).m7444EcrQTnpuW(f).m7446x30d4d93a(iIntValue).m7442hKqkFVOXoB(this.f12289sNJMlCixm).m7464qkFVOXoB(this.f12309AaYbLdHgwGPDjtfZ).m7471VOXoBRSAaYb(colorInfoM7362zyhKqkFVOX);
                            i5 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i5 = 3;
                        }
                        break;
                    } else {
                        builder.m7449OXoBRS(this.f12316VOXoBRSAaYb).m7476oBRSAaYb(this.f12279zyhKq).m7453kFVOXoBRSAaY(i2);
                        i5 = 1;
                    }
                    if (this.f12304zyhKqkFVOX != null) {
                        builder.m7459Cixm(this.f12304zyhKqkFVOX);
                    }
                    Format formatM7454eUzyhK13 = builder.m7463YbLdHgwG(i).m7450AaYbLdH(str3).m7466zyhK(i3).m7455SAaYbLdH(this.f12282LdHgwGPDjtfZ).m7462xm(i112).m7445(listSingletonList).m7447xb13f1487(str).m7456x6428a58a(this.f12271DjtfZs).m7454eUzyhK();
                    TrackOutput trackOutputMo9268RSAaYb13 = extractorOutput.mo9268RSAaYb(this.f12299ixm, i5);
                    this.f12320tfZsNJMlCixm = trackOutputMo9268RSAaYb13;
                    trackOutputMo9268RSAaYb13.mo11108oBRSAaY(formatM7454eUzyhK13);
                    return;
                case 14:
                    str5 = "audio/ac3";
                    listSingletonList = null;
                    str = null;
                    i3 = -1;
                    i2 = -1;
                    if (this.f12275xb13f1487 != null) {
                        str = dolbyVisionConfigM12113zyhKqkFVOX.f11797ixm;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z14 = this.f12319Cixm;
                    if (this.f12307ixm) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    int i113 = i4 | (z14 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.m7654YbLdHgwGPDjtfZsN(str3)) {
                        if (MimeTypes.m7655zyhKq(str3)) {
                            if (this.f12313OXoBRSAaYbL == 0) {
                                i8 = this.f12276EcrQTnpuWeU;
                                iIntValue = -1;
                                if (i8 == -1) {
                                    i8 = this.f12295qkFVOXoB;
                                }
                                this.f12276EcrQTnpuWeU = i8;
                                i9 = this.f12314zyhKqkFVOX;
                                if (i9 == -1) {
                                    i9 = this.f12308zyhKq;
                                }
                                this.f12314zyhKqkFVOX = i9;
                            } else {
                                iIntValue = -1;
                            }
                            i6 = this.f12276EcrQTnpuWeU;
                            if (i6 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.f12321hKqkFVOX) {
                            }
                            if (this.f12304zyhKqkFVOX != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f12207EcrQTnpuW.get(this.f12304zyhKqkFVOX)).intValue();
                            }
                            if (this.f12290DjtfZsNJMl == 0) {
                                if (Float.compare(this.f12311xm, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f12311xm, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f12311xm, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m7475oBRSAaYbLdHgwGPD(this.f12295qkFVOXoB).m7474tfZsNJMlCixm(this.f12308zyhKq).m7444EcrQTnpuW(f).m7446x30d4d93a(iIntValue).m7442hKqkFVOXoB(this.f12289sNJMlCixm).m7464qkFVOXoB(this.f12309AaYbLdHgwGPDjtfZ).m7471VOXoBRSAaYb(colorInfoM7362zyhKqkFVOX);
                            i5 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i5 = 3;
                        }
                        break;
                    } else {
                        builder.m7449OXoBRS(this.f12316VOXoBRSAaYb).m7476oBRSAaYb(this.f12279zyhKq).m7453kFVOXoBRSAaY(i2);
                        i5 = 1;
                    }
                    if (this.f12304zyhKqkFVOX != null) {
                        builder.m7459Cixm(this.f12304zyhKqkFVOX);
                    }
                    Format formatM7454eUzyhK14 = builder.m7463YbLdHgwG(i).m7450AaYbLdH(str3).m7466zyhK(i3).m7455SAaYbLdH(this.f12282LdHgwGPDjtfZ).m7462xm(i113).m7445(listSingletonList).m7447xb13f1487(str).m7456x6428a58a(this.f12271DjtfZs).m7454eUzyhK();
                    TrackOutput trackOutputMo9268RSAaYb14 = extractorOutput.mo9268RSAaYb(this.f12299ixm, i5);
                    this.f12320tfZsNJMlCixm = trackOutputMo9268RSAaYb14;
                    trackOutputMo9268RSAaYb14.mo11108oBRSAaY(formatM7454eUzyhK14);
                    return;
                case 15:
                case 21:
                    str5 = "audio/vnd.dts";
                    listSingletonList = null;
                    str = null;
                    i3 = -1;
                    i2 = -1;
                    if (this.f12275xb13f1487 != null) {
                        str = dolbyVisionConfigM12113zyhKqkFVOX.f11797ixm;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z15 = this.f12319Cixm;
                    if (this.f12307ixm) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    int i114 = i4 | (z15 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.m7654YbLdHgwGPDjtfZsN(str3)) {
                        if (MimeTypes.m7655zyhKq(str3)) {
                            if (this.f12313OXoBRSAaYbL == 0) {
                                i8 = this.f12276EcrQTnpuWeU;
                                iIntValue = -1;
                                if (i8 == -1) {
                                    i8 = this.f12295qkFVOXoB;
                                }
                                this.f12276EcrQTnpuWeU = i8;
                                i9 = this.f12314zyhKqkFVOX;
                                if (i9 == -1) {
                                    i9 = this.f12308zyhKq;
                                }
                                this.f12314zyhKqkFVOX = i9;
                            } else {
                                iIntValue = -1;
                            }
                            i6 = this.f12276EcrQTnpuWeU;
                            if (i6 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.f12321hKqkFVOX) {
                            }
                            if (this.f12304zyhKqkFVOX != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f12207EcrQTnpuW.get(this.f12304zyhKqkFVOX)).intValue();
                            }
                            if (this.f12290DjtfZsNJMl == 0) {
                                if (Float.compare(this.f12311xm, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f12311xm, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f12311xm, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m7475oBRSAaYbLdHgwGPD(this.f12295qkFVOXoB).m7474tfZsNJMlCixm(this.f12308zyhKq).m7444EcrQTnpuW(f).m7446x30d4d93a(iIntValue).m7442hKqkFVOXoB(this.f12289sNJMlCixm).m7464qkFVOXoB(this.f12309AaYbLdHgwGPDjtfZ).m7471VOXoBRSAaYb(colorInfoM7362zyhKqkFVOX);
                            i5 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i5 = 3;
                        }
                        break;
                    } else {
                        builder.m7449OXoBRS(this.f12316VOXoBRSAaYb).m7476oBRSAaYb(this.f12279zyhKq).m7453kFVOXoBRSAaY(i2);
                        i5 = 1;
                    }
                    if (this.f12304zyhKqkFVOX != null) {
                        builder.m7459Cixm(this.f12304zyhKqkFVOX);
                    }
                    Format formatM7454eUzyhK15 = builder.m7463YbLdHgwG(i).m7450AaYbLdH(str3).m7466zyhK(i3).m7455SAaYbLdH(this.f12282LdHgwGPDjtfZ).m7462xm(i114).m7445(listSingletonList).m7447xb13f1487(str).m7456x6428a58a(this.f12271DjtfZs).m7454eUzyhK();
                    TrackOutput trackOutputMo9268RSAaYb15 = extractorOutput.mo9268RSAaYb(this.f12299ixm, i5);
                    this.f12320tfZsNJMlCixm = trackOutputMo9268RSAaYb15;
                    trackOutputMo9268RSAaYb15.mo11108oBRSAaY(formatM7454eUzyhK15);
                    return;
                case 16:
                    str5 = "video/av01";
                    listSingletonList = null;
                    str = null;
                    i3 = -1;
                    i2 = -1;
                    if (this.f12275xb13f1487 != null) {
                        str = dolbyVisionConfigM12113zyhKqkFVOX.f11797ixm;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z16 = this.f12319Cixm;
                    if (this.f12307ixm) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    int i115 = i4 | (z16 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.m7654YbLdHgwGPDjtfZsN(str3)) {
                        if (MimeTypes.m7655zyhKq(str3)) {
                            if (this.f12313OXoBRSAaYbL == 0) {
                                i8 = this.f12276EcrQTnpuWeU;
                                iIntValue = -1;
                                if (i8 == -1) {
                                    i8 = this.f12295qkFVOXoB;
                                }
                                this.f12276EcrQTnpuWeU = i8;
                                i9 = this.f12314zyhKqkFVOX;
                                if (i9 == -1) {
                                    i9 = this.f12308zyhKq;
                                }
                                this.f12314zyhKqkFVOX = i9;
                            } else {
                                iIntValue = -1;
                            }
                            i6 = this.f12276EcrQTnpuWeU;
                            if (i6 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.f12321hKqkFVOX) {
                            }
                            if (this.f12304zyhKqkFVOX != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f12207EcrQTnpuW.get(this.f12304zyhKqkFVOX)).intValue();
                            }
                            if (this.f12290DjtfZsNJMl == 0) {
                                if (Float.compare(this.f12311xm, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f12311xm, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f12311xm, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m7475oBRSAaYbLdHgwGPD(this.f12295qkFVOXoB).m7474tfZsNJMlCixm(this.f12308zyhKq).m7444EcrQTnpuW(f).m7446x30d4d93a(iIntValue).m7442hKqkFVOXoB(this.f12289sNJMlCixm).m7464qkFVOXoB(this.f12309AaYbLdHgwGPDjtfZ).m7471VOXoBRSAaYb(colorInfoM7362zyhKqkFVOX);
                            i5 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i5 = 3;
                        }
                        break;
                    } else {
                        builder.m7449OXoBRS(this.f12316VOXoBRSAaYb).m7476oBRSAaYb(this.f12279zyhKq).m7453kFVOXoBRSAaY(i2);
                        i5 = 1;
                    }
                    if (this.f12304zyhKqkFVOX != null) {
                        builder.m7459Cixm(this.f12304zyhKqkFVOX);
                    }
                    Format formatM7454eUzyhK16 = builder.m7463YbLdHgwG(i).m7450AaYbLdH(str3).m7466zyhK(i3).m7455SAaYbLdH(this.f12282LdHgwGPDjtfZ).m7462xm(i115).m7445(listSingletonList).m7447xb13f1487(str).m7456x6428a58a(this.f12271DjtfZs).m7454eUzyhK();
                    TrackOutput trackOutputMo9268RSAaYb16 = extractorOutput.mo9268RSAaYb(this.f12299ixm, i5);
                    this.f12320tfZsNJMlCixm = trackOutputMo9268RSAaYb16;
                    trackOutputMo9268RSAaYb16.mo11108oBRSAaY(formatM7454eUzyhK16);
                    return;
                case 17:
                    str5 = "video/x-vnd.on2.vp8";
                    listSingletonList = null;
                    str = null;
                    i3 = -1;
                    i2 = -1;
                    if (this.f12275xb13f1487 != null) {
                        str = dolbyVisionConfigM12113zyhKqkFVOX.f11797ixm;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z17 = this.f12319Cixm;
                    if (this.f12307ixm) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    int i116 = i4 | (z17 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.m7654YbLdHgwGPDjtfZsN(str3)) {
                        if (MimeTypes.m7655zyhKq(str3)) {
                            if (this.f12313OXoBRSAaYbL == 0) {
                                i8 = this.f12276EcrQTnpuWeU;
                                iIntValue = -1;
                                if (i8 == -1) {
                                    i8 = this.f12295qkFVOXoB;
                                }
                                this.f12276EcrQTnpuWeU = i8;
                                i9 = this.f12314zyhKqkFVOX;
                                if (i9 == -1) {
                                    i9 = this.f12308zyhKq;
                                }
                                this.f12314zyhKqkFVOX = i9;
                            } else {
                                iIntValue = -1;
                            }
                            i6 = this.f12276EcrQTnpuWeU;
                            if (i6 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.f12321hKqkFVOX) {
                            }
                            if (this.f12304zyhKqkFVOX != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f12207EcrQTnpuW.get(this.f12304zyhKqkFVOX)).intValue();
                            }
                            if (this.f12290DjtfZsNJMl == 0) {
                                if (Float.compare(this.f12311xm, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f12311xm, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f12311xm, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m7475oBRSAaYbLdHgwGPD(this.f12295qkFVOXoB).m7474tfZsNJMlCixm(this.f12308zyhKq).m7444EcrQTnpuW(f).m7446x30d4d93a(iIntValue).m7442hKqkFVOXoB(this.f12289sNJMlCixm).m7464qkFVOXoB(this.f12309AaYbLdHgwGPDjtfZ).m7471VOXoBRSAaYb(colorInfoM7362zyhKqkFVOX);
                            i5 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i5 = 3;
                        }
                        break;
                    } else {
                        builder.m7449OXoBRS(this.f12316VOXoBRSAaYb).m7476oBRSAaYb(this.f12279zyhKq).m7453kFVOXoBRSAaY(i2);
                        i5 = 1;
                    }
                    if (this.f12304zyhKqkFVOX != null) {
                        builder.m7459Cixm(this.f12304zyhKqkFVOX);
                    }
                    Format formatM7454eUzyhK17 = builder.m7463YbLdHgwG(i).m7450AaYbLdH(str3).m7466zyhK(i3).m7455SAaYbLdH(this.f12282LdHgwGPDjtfZ).m7462xm(i116).m7445(listSingletonList).m7447xb13f1487(str).m7456x6428a58a(this.f12271DjtfZs).m7454eUzyhK();
                    TrackOutput trackOutputMo9268RSAaYb17 = extractorOutput.mo9268RSAaYb(this.f12299ixm, i5);
                    this.f12320tfZsNJMlCixm = trackOutputMo9268RSAaYb17;
                    trackOutputMo9268RSAaYb17.mo11108oBRSAaY(formatM7454eUzyhK17);
                    return;
                case 18:
                    str5 = "video/x-vnd.on2.vp9";
                    listSingletonList = null;
                    str = null;
                    i3 = -1;
                    i2 = -1;
                    if (this.f12275xb13f1487 != null) {
                        str = dolbyVisionConfigM12113zyhKqkFVOX.f11797ixm;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z18 = this.f12319Cixm;
                    if (this.f12307ixm) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    int i117 = i4 | (z18 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.m7654YbLdHgwGPDjtfZsN(str3)) {
                        if (MimeTypes.m7655zyhKq(str3)) {
                            if (this.f12313OXoBRSAaYbL == 0) {
                                i8 = this.f12276EcrQTnpuWeU;
                                iIntValue = -1;
                                if (i8 == -1) {
                                    i8 = this.f12295qkFVOXoB;
                                }
                                this.f12276EcrQTnpuWeU = i8;
                                i9 = this.f12314zyhKqkFVOX;
                                if (i9 == -1) {
                                    i9 = this.f12308zyhKq;
                                }
                                this.f12314zyhKqkFVOX = i9;
                            } else {
                                iIntValue = -1;
                            }
                            i6 = this.f12276EcrQTnpuWeU;
                            if (i6 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.f12321hKqkFVOX) {
                            }
                            if (this.f12304zyhKqkFVOX != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f12207EcrQTnpuW.get(this.f12304zyhKqkFVOX)).intValue();
                            }
                            if (this.f12290DjtfZsNJMl == 0) {
                                if (Float.compare(this.f12311xm, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f12311xm, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f12311xm, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m7475oBRSAaYbLdHgwGPD(this.f12295qkFVOXoB).m7474tfZsNJMlCixm(this.f12308zyhKq).m7444EcrQTnpuW(f).m7446x30d4d93a(iIntValue).m7442hKqkFVOXoB(this.f12289sNJMlCixm).m7464qkFVOXoB(this.f12309AaYbLdHgwGPDjtfZ).m7471VOXoBRSAaYb(colorInfoM7362zyhKqkFVOX);
                            i5 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i5 = 3;
                        }
                        break;
                    } else {
                        builder.m7449OXoBRS(this.f12316VOXoBRSAaYb).m7476oBRSAaYb(this.f12279zyhKq).m7453kFVOXoBRSAaY(i2);
                        i5 = 1;
                    }
                    if (this.f12304zyhKqkFVOX != null) {
                        builder.m7459Cixm(this.f12304zyhKqkFVOX);
                    }
                    Format formatM7454eUzyhK18 = builder.m7463YbLdHgwG(i).m7450AaYbLdH(str3).m7466zyhK(i3).m7455SAaYbLdH(this.f12282LdHgwGPDjtfZ).m7462xm(i117).m7445(listSingletonList).m7447xb13f1487(str).m7456x6428a58a(this.f12271DjtfZs).m7454eUzyhK();
                    TrackOutput trackOutputMo9268RSAaYb18 = extractorOutput.mo9268RSAaYb(this.f12299ixm, i5);
                    this.f12320tfZsNJMlCixm = trackOutputMo9268RSAaYb18;
                    trackOutputMo9268RSAaYb18.mo11108oBRSAaY(formatM7454eUzyhK18);
                    return;
                case 19:
                    listSingletonList = null;
                    str = null;
                    str5 = "application/pgs";
                    i3 = -1;
                    i2 = -1;
                    if (this.f12275xb13f1487 != null) {
                        str = dolbyVisionConfigM12113zyhKqkFVOX.f11797ixm;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z19 = this.f12319Cixm;
                    if (this.f12307ixm) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    int i118 = i4 | (z19 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.m7654YbLdHgwGPDjtfZsN(str3)) {
                        if (MimeTypes.m7655zyhKq(str3)) {
                            if (this.f12313OXoBRSAaYbL == 0) {
                                i8 = this.f12276EcrQTnpuWeU;
                                iIntValue = -1;
                                if (i8 == -1) {
                                    i8 = this.f12295qkFVOXoB;
                                }
                                this.f12276EcrQTnpuWeU = i8;
                                i9 = this.f12314zyhKqkFVOX;
                                if (i9 == -1) {
                                    i9 = this.f12308zyhKq;
                                }
                                this.f12314zyhKqkFVOX = i9;
                            } else {
                                iIntValue = -1;
                            }
                            i6 = this.f12276EcrQTnpuWeU;
                            if (i6 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.f12321hKqkFVOX) {
                            }
                            if (this.f12304zyhKqkFVOX != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f12207EcrQTnpuW.get(this.f12304zyhKqkFVOX)).intValue();
                            }
                            if (this.f12290DjtfZsNJMl == 0) {
                                if (Float.compare(this.f12311xm, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f12311xm, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f12311xm, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m7475oBRSAaYbLdHgwGPD(this.f12295qkFVOXoB).m7474tfZsNJMlCixm(this.f12308zyhKq).m7444EcrQTnpuW(f).m7446x30d4d93a(iIntValue).m7442hKqkFVOXoB(this.f12289sNJMlCixm).m7464qkFVOXoB(this.f12309AaYbLdHgwGPDjtfZ).m7471VOXoBRSAaYb(colorInfoM7362zyhKqkFVOX);
                            i5 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i5 = 3;
                        }
                        break;
                    } else {
                        builder.m7449OXoBRS(this.f12316VOXoBRSAaYb).m7476oBRSAaYb(this.f12279zyhKq).m7453kFVOXoBRSAaY(i2);
                        i5 = 1;
                    }
                    if (this.f12304zyhKqkFVOX != null) {
                        builder.m7459Cixm(this.f12304zyhKqkFVOX);
                    }
                    Format formatM7454eUzyhK19 = builder.m7463YbLdHgwG(i).m7450AaYbLdH(str3).m7466zyhK(i3).m7455SAaYbLdH(this.f12282LdHgwGPDjtfZ).m7462xm(i118).m7445(listSingletonList).m7447xb13f1487(str).m7456x6428a58a(this.f12271DjtfZs).m7454eUzyhK();
                    TrackOutput trackOutputMo9268RSAaYb19 = extractorOutput.mo9268RSAaYb(this.f12299ixm, i5);
                    this.f12320tfZsNJMlCixm = trackOutputMo9268RSAaYb19;
                    trackOutputMo9268RSAaYb19.mo11108oBRSAaY(formatM7454eUzyhK19);
                    return;
                case 20:
                    str5 = "video/x-unknown";
                    listSingletonList = null;
                    str = null;
                    i3 = -1;
                    i2 = -1;
                    if (this.f12275xb13f1487 != null) {
                        str = dolbyVisionConfigM12113zyhKqkFVOX.f11797ixm;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z110 = this.f12319Cixm;
                    if (this.f12307ixm) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    int i119 = i4 | (z110 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.m7654YbLdHgwGPDjtfZsN(str3)) {
                        if (MimeTypes.m7655zyhKq(str3)) {
                            if (this.f12313OXoBRSAaYbL == 0) {
                                i8 = this.f12276EcrQTnpuWeU;
                                iIntValue = -1;
                                if (i8 == -1) {
                                    i8 = this.f12295qkFVOXoB;
                                }
                                this.f12276EcrQTnpuWeU = i8;
                                i9 = this.f12314zyhKqkFVOX;
                                if (i9 == -1) {
                                    i9 = this.f12308zyhKq;
                                }
                                this.f12314zyhKqkFVOX = i9;
                            } else {
                                iIntValue = -1;
                            }
                            i6 = this.f12276EcrQTnpuWeU;
                            if (i6 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.f12321hKqkFVOX) {
                            }
                            if (this.f12304zyhKqkFVOX != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f12207EcrQTnpuW.get(this.f12304zyhKqkFVOX)).intValue();
                            }
                            if (this.f12290DjtfZsNJMl == 0) {
                                if (Float.compare(this.f12311xm, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f12311xm, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f12311xm, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m7475oBRSAaYbLdHgwGPD(this.f12295qkFVOXoB).m7474tfZsNJMlCixm(this.f12308zyhKq).m7444EcrQTnpuW(f).m7446x30d4d93a(iIntValue).m7442hKqkFVOXoB(this.f12289sNJMlCixm).m7464qkFVOXoB(this.f12309AaYbLdHgwGPDjtfZ).m7471VOXoBRSAaYb(colorInfoM7362zyhKqkFVOX);
                            i5 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i5 = 3;
                        }
                        break;
                    } else {
                        builder.m7449OXoBRS(this.f12316VOXoBRSAaYb).m7476oBRSAaYb(this.f12279zyhKq).m7453kFVOXoBRSAaY(i2);
                        i5 = 1;
                    }
                    if (this.f12304zyhKqkFVOX != null) {
                        builder.m7459Cixm(this.f12304zyhKqkFVOX);
                    }
                    Format formatM7454eUzyhK110 = builder.m7463YbLdHgwG(i).m7450AaYbLdH(str3).m7466zyhK(i3).m7455SAaYbLdH(this.f12282LdHgwGPDjtfZ).m7462xm(i119).m7445(listSingletonList).m7447xb13f1487(str).m7456x6428a58a(this.f12271DjtfZs).m7454eUzyhK();
                    TrackOutput trackOutputMo9268RSAaYb110 = extractorOutput.mo9268RSAaYb(this.f12299ixm, i5);
                    this.f12320tfZsNJMlCixm = trackOutputMo9268RSAaYb110;
                    trackOutputMo9268RSAaYb110.mo11108oBRSAaY(formatM7454eUzyhK110);
                    return;
                case 22:
                    if (this.f12296sNJMlCixm == 32) {
                        listSingletonList = null;
                        str = null;
                        i3 = -1;
                        i2 = 4;
                    } else {
                        Log.m8166puWeUzyhK("MatroskaExtractor", "Unsupported floating point PCM bit depth: " + this.f12296sNJMlCixm + ". Setting mimeType to audio/x-unknown");
                        listSingletonList = null;
                        str = null;
                        str5 = "audio/x-unknown";
                        i3 = -1;
                        i2 = -1;
                    }
                    if (this.f12275xb13f1487 != null) {
                        str = dolbyVisionConfigM12113zyhKqkFVOX.f11797ixm;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z111 = this.f12319Cixm;
                    if (this.f12307ixm) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    int i1110 = i4 | (z111 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.m7654YbLdHgwGPDjtfZsN(str3)) {
                        if (MimeTypes.m7655zyhKq(str3)) {
                            if (this.f12313OXoBRSAaYbL == 0) {
                                i8 = this.f12276EcrQTnpuWeU;
                                iIntValue = -1;
                                if (i8 == -1) {
                                    i8 = this.f12295qkFVOXoB;
                                }
                                this.f12276EcrQTnpuWeU = i8;
                                i9 = this.f12314zyhKqkFVOX;
                                if (i9 == -1) {
                                    i9 = this.f12308zyhKq;
                                }
                                this.f12314zyhKqkFVOX = i9;
                            } else {
                                iIntValue = -1;
                            }
                            i6 = this.f12276EcrQTnpuWeU;
                            if (i6 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.f12321hKqkFVOX) {
                            }
                            if (this.f12304zyhKqkFVOX != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f12207EcrQTnpuW.get(this.f12304zyhKqkFVOX)).intValue();
                            }
                            if (this.f12290DjtfZsNJMl == 0) {
                                if (Float.compare(this.f12311xm, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f12311xm, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f12311xm, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m7475oBRSAaYbLdHgwGPD(this.f12295qkFVOXoB).m7474tfZsNJMlCixm(this.f12308zyhKq).m7444EcrQTnpuW(f).m7446x30d4d93a(iIntValue).m7442hKqkFVOXoB(this.f12289sNJMlCixm).m7464qkFVOXoB(this.f12309AaYbLdHgwGPDjtfZ).m7471VOXoBRSAaYb(colorInfoM7362zyhKqkFVOX);
                            i5 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i5 = 3;
                        }
                        break;
                    } else {
                        builder.m7449OXoBRS(this.f12316VOXoBRSAaYb).m7476oBRSAaYb(this.f12279zyhKq).m7453kFVOXoBRSAaY(i2);
                        i5 = 1;
                    }
                    if (this.f12304zyhKqkFVOX != null) {
                        builder.m7459Cixm(this.f12304zyhKqkFVOX);
                    }
                    Format formatM7454eUzyhK111 = builder.m7463YbLdHgwG(i).m7450AaYbLdH(str3).m7466zyhK(i3).m7455SAaYbLdH(this.f12282LdHgwGPDjtfZ).m7462xm(i1110).m7445(listSingletonList).m7447xb13f1487(str).m7456x6428a58a(this.f12271DjtfZs).m7454eUzyhK();
                    TrackOutput trackOutputMo9268RSAaYb111 = extractorOutput.mo9268RSAaYb(this.f12299ixm, i5);
                    this.f12320tfZsNJMlCixm = trackOutputMo9268RSAaYb111;
                    trackOutputMo9268RSAaYb111.mo11108oBRSAaY(formatM7454eUzyhK111);
                    return;
                case 23:
                    int i20 = this.f12296sNJMlCixm;
                    if (i20 == 8) {
                        listSingletonList = null;
                        str = null;
                        i2 = 3;
                    } else {
                        if (i20 == 16) {
                            i2 = 268435456;
                        } else if (i20 == 24) {
                            i2 = 1342177280;
                        } else {
                            if (i20 != 32) {
                                Log.m8166puWeUzyhK("MatroskaExtractor", "Unsupported big endian PCM bit depth: " + this.f12296sNJMlCixm + ". Setting mimeType to audio/x-unknown");
                                listSingletonList = null;
                                str = null;
                                str5 = "audio/x-unknown";
                                i3 = -1;
                                i2 = -1;
                                if (this.f12275xb13f1487 != null) {
                                    str = dolbyVisionConfigM12113zyhKqkFVOX.f11797ixm;
                                    str5 = "video/dolby-vision";
                                }
                                str3 = str5;
                                boolean z112 = this.f12319Cixm;
                                if (this.f12307ixm) {
                                    i4 = 2;
                                } else {
                                    i4 = 0;
                                }
                                int i1111 = i4 | (z112 ? 1 : 0);
                                builder = new Format.Builder();
                                if (MimeTypes.m7654YbLdHgwGPDjtfZsN(str3)) {
                                    if (MimeTypes.m7655zyhKq(str3)) {
                                        if (this.f12313OXoBRSAaYbL == 0) {
                                            i8 = this.f12276EcrQTnpuWeU;
                                            iIntValue = -1;
                                            if (i8 == -1) {
                                                i8 = this.f12295qkFVOXoB;
                                            }
                                            this.f12276EcrQTnpuWeU = i8;
                                            i9 = this.f12314zyhKqkFVOX;
                                            if (i9 == -1) {
                                                i9 = this.f12308zyhKq;
                                            }
                                            this.f12314zyhKqkFVOX = i9;
                                        } else {
                                            iIntValue = -1;
                                        }
                                        i6 = this.f12276EcrQTnpuWeU;
                                        if (i6 != iIntValue) {
                                            f = -1.0f;
                                        } else {
                                            f = -1.0f;
                                        }
                                        if (this.f12321hKqkFVOX) {
                                        }
                                        if (this.f12304zyhKqkFVOX != null) {
                                            iIntValue = ((Integer) MatroskaExtractor.f12207EcrQTnpuW.get(this.f12304zyhKqkFVOX)).intValue();
                                        }
                                        if (this.f12290DjtfZsNJMl == 0) {
                                            if (Float.compare(this.f12311xm, 0.0f) == 0) {
                                                iIntValue = 0;
                                            } else if (Float.compare(this.f12311xm, 90.0f) == 0) {
                                                iIntValue = 90;
                                            } else if (Float.compare(this.f12311xm, -180.0f) != 0) {
                                                iIntValue = 180;
                                            } else {
                                                iIntValue = 180;
                                            }
                                        }
                                        builder.m7475oBRSAaYbLdHgwGPD(this.f12295qkFVOXoB).m7474tfZsNJMlCixm(this.f12308zyhKq).m7444EcrQTnpuW(f).m7446x30d4d93a(iIntValue).m7442hKqkFVOXoB(this.f12289sNJMlCixm).m7464qkFVOXoB(this.f12309AaYbLdHgwGPDjtfZ).m7471VOXoBRSAaYb(colorInfoM7362zyhKqkFVOX);
                                        i5 = 2;
                                    } else {
                                        if ("application/x-subrip".equals(str3)) {
                                        }
                                        i5 = 3;
                                    }
                                    break;
                                } else {
                                    builder.m7449OXoBRS(this.f12316VOXoBRSAaYb).m7476oBRSAaYb(this.f12279zyhKq).m7453kFVOXoBRSAaY(i2);
                                    i5 = 1;
                                }
                                if (this.f12304zyhKqkFVOX != null) {
                                    builder.m7459Cixm(this.f12304zyhKqkFVOX);
                                }
                                Format formatM7454eUzyhK112 = builder.m7463YbLdHgwG(i).m7450AaYbLdH(str3).m7466zyhK(i3).m7455SAaYbLdH(this.f12282LdHgwGPDjtfZ).m7462xm(i1111).m7445(listSingletonList).m7447xb13f1487(str).m7456x6428a58a(this.f12271DjtfZs).m7454eUzyhK();
                                TrackOutput trackOutputMo9268RSAaYb112 = extractorOutput.mo9268RSAaYb(this.f12299ixm, i5);
                                this.f12320tfZsNJMlCixm = trackOutputMo9268RSAaYb112;
                                trackOutputMo9268RSAaYb112.mo11108oBRSAaY(formatM7454eUzyhK112);
                                return;
                            }
                            i2 = 1610612736;
                        }
                        listSingletonList = null;
                        str = null;
                    }
                    i3 = -1;
                    if (this.f12275xb13f1487 != null) {
                        str = dolbyVisionConfigM12113zyhKqkFVOX.f11797ixm;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z113 = this.f12319Cixm;
                    if (this.f12307ixm) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    int i1112 = i4 | (z113 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.m7654YbLdHgwGPDjtfZsN(str3)) {
                        if (MimeTypes.m7655zyhKq(str3)) {
                            if (this.f12313OXoBRSAaYbL == 0) {
                                i8 = this.f12276EcrQTnpuWeU;
                                iIntValue = -1;
                                if (i8 == -1) {
                                    i8 = this.f12295qkFVOXoB;
                                }
                                this.f12276EcrQTnpuWeU = i8;
                                i9 = this.f12314zyhKqkFVOX;
                                if (i9 == -1) {
                                    i9 = this.f12308zyhKq;
                                }
                                this.f12314zyhKqkFVOX = i9;
                            } else {
                                iIntValue = -1;
                            }
                            i6 = this.f12276EcrQTnpuWeU;
                            if (i6 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.f12321hKqkFVOX) {
                            }
                            if (this.f12304zyhKqkFVOX != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f12207EcrQTnpuW.get(this.f12304zyhKqkFVOX)).intValue();
                            }
                            if (this.f12290DjtfZsNJMl == 0) {
                                if (Float.compare(this.f12311xm, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f12311xm, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f12311xm, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m7475oBRSAaYbLdHgwGPD(this.f12295qkFVOXoB).m7474tfZsNJMlCixm(this.f12308zyhKq).m7444EcrQTnpuW(f).m7446x30d4d93a(iIntValue).m7442hKqkFVOXoB(this.f12289sNJMlCixm).m7464qkFVOXoB(this.f12309AaYbLdHgwGPDjtfZ).m7471VOXoBRSAaYb(colorInfoM7362zyhKqkFVOX);
                            i5 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i5 = 3;
                        }
                        break;
                    } else {
                        builder.m7449OXoBRS(this.f12316VOXoBRSAaYb).m7476oBRSAaYb(this.f12279zyhKq).m7453kFVOXoBRSAaY(i2);
                        i5 = 1;
                    }
                    if (this.f12304zyhKqkFVOX != null) {
                        builder.m7459Cixm(this.f12304zyhKqkFVOX);
                    }
                    Format formatM7454eUzyhK113 = builder.m7463YbLdHgwG(i).m7450AaYbLdH(str3).m7466zyhK(i3).m7455SAaYbLdH(this.f12282LdHgwGPDjtfZ).m7462xm(i1112).m7445(listSingletonList).m7447xb13f1487(str).m7456x6428a58a(this.f12271DjtfZs).m7454eUzyhK();
                    TrackOutput trackOutputMo9268RSAaYb113 = extractorOutput.mo9268RSAaYb(this.f12299ixm, i5);
                    this.f12320tfZsNJMlCixm = trackOutputMo9268RSAaYb113;
                    trackOutputMo9268RSAaYb113.mo11108oBRSAaY(formatM7454eUzyhK113);
                    return;
                case 24:
                    int iM8356SAaYbLdH2 = Util.m8356SAaYbLdH(this.f12296sNJMlCixm);
                    if (iM8356SAaYbLdH2 != 0) {
                        i2 = iM8356SAaYbLdH2;
                        listSingletonList = null;
                        str = null;
                        i3 = -1;
                        if (this.f12275xb13f1487 != null) {
                            str = dolbyVisionConfigM12113zyhKqkFVOX.f11797ixm;
                            str5 = "video/dolby-vision";
                        }
                        str3 = str5;
                        boolean z114 = this.f12319Cixm;
                        if (this.f12307ixm) {
                            i4 = 2;
                        } else {
                            i4 = 0;
                        }
                        int i1113 = i4 | (z114 ? 1 : 0);
                        builder = new Format.Builder();
                        if (MimeTypes.m7654YbLdHgwGPDjtfZsN(str3)) {
                            if (MimeTypes.m7655zyhKq(str3)) {
                                if (this.f12313OXoBRSAaYbL == 0) {
                                    i8 = this.f12276EcrQTnpuWeU;
                                    iIntValue = -1;
                                    if (i8 == -1) {
                                        i8 = this.f12295qkFVOXoB;
                                    }
                                    this.f12276EcrQTnpuWeU = i8;
                                    i9 = this.f12314zyhKqkFVOX;
                                    if (i9 == -1) {
                                        i9 = this.f12308zyhKq;
                                    }
                                    this.f12314zyhKqkFVOX = i9;
                                } else {
                                    iIntValue = -1;
                                }
                                i6 = this.f12276EcrQTnpuWeU;
                                if (i6 != iIntValue) {
                                    f = -1.0f;
                                } else {
                                    f = -1.0f;
                                }
                                if (this.f12321hKqkFVOX) {
                                }
                                if (this.f12304zyhKqkFVOX != null) {
                                    iIntValue = ((Integer) MatroskaExtractor.f12207EcrQTnpuW.get(this.f12304zyhKqkFVOX)).intValue();
                                }
                                if (this.f12290DjtfZsNJMl == 0) {
                                    if (Float.compare(this.f12311xm, 0.0f) == 0) {
                                        iIntValue = 0;
                                    } else if (Float.compare(this.f12311xm, 90.0f) == 0) {
                                        iIntValue = 90;
                                    } else if (Float.compare(this.f12311xm, -180.0f) != 0) {
                                        iIntValue = 180;
                                    } else {
                                        iIntValue = 180;
                                    }
                                }
                                builder.m7475oBRSAaYbLdHgwGPD(this.f12295qkFVOXoB).m7474tfZsNJMlCixm(this.f12308zyhKq).m7444EcrQTnpuW(f).m7446x30d4d93a(iIntValue).m7442hKqkFVOXoB(this.f12289sNJMlCixm).m7464qkFVOXoB(this.f12309AaYbLdHgwGPDjtfZ).m7471VOXoBRSAaYb(colorInfoM7362zyhKqkFVOX);
                                i5 = 2;
                            } else {
                                if ("application/x-subrip".equals(str3)) {
                                }
                                i5 = 3;
                            }
                            break;
                        } else {
                            builder.m7449OXoBRS(this.f12316VOXoBRSAaYb).m7476oBRSAaYb(this.f12279zyhKq).m7453kFVOXoBRSAaY(i2);
                            i5 = 1;
                        }
                        if (this.f12304zyhKqkFVOX != null) {
                            builder.m7459Cixm(this.f12304zyhKqkFVOX);
                        }
                        Format formatM7454eUzyhK114 = builder.m7463YbLdHgwG(i).m7450AaYbLdH(str3).m7466zyhK(i3).m7455SAaYbLdH(this.f12282LdHgwGPDjtfZ).m7462xm(i1113).m7445(listSingletonList).m7447xb13f1487(str).m7456x6428a58a(this.f12271DjtfZs).m7454eUzyhK();
                        TrackOutput trackOutputMo9268RSAaYb114 = extractorOutput.mo9268RSAaYb(this.f12299ixm, i5);
                        this.f12320tfZsNJMlCixm = trackOutputMo9268RSAaYb114;
                        trackOutputMo9268RSAaYb114.mo11108oBRSAaY(formatM7454eUzyhK114);
                        return;
                    }
                    Log.m8166puWeUzyhK("MatroskaExtractor", "Unsupported little endian PCM bit depth: " + this.f12296sNJMlCixm + ". Setting mimeType to audio/x-unknown");
                    listSingletonList = null;
                    str = null;
                    str5 = "audio/x-unknown";
                    i3 = -1;
                    i2 = -1;
                    if (this.f12275xb13f1487 != null) {
                        str = dolbyVisionConfigM12113zyhKqkFVOX.f11797ixm;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z115 = this.f12319Cixm;
                    if (this.f12307ixm) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    int i1114 = i4 | (z115 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.m7654YbLdHgwGPDjtfZsN(str3)) {
                        if (MimeTypes.m7655zyhKq(str3)) {
                            if (this.f12313OXoBRSAaYbL == 0) {
                                i8 = this.f12276EcrQTnpuWeU;
                                iIntValue = -1;
                                if (i8 == -1) {
                                    i8 = this.f12295qkFVOXoB;
                                }
                                this.f12276EcrQTnpuWeU = i8;
                                i9 = this.f12314zyhKqkFVOX;
                                if (i9 == -1) {
                                    i9 = this.f12308zyhKq;
                                }
                                this.f12314zyhKqkFVOX = i9;
                            } else {
                                iIntValue = -1;
                            }
                            i6 = this.f12276EcrQTnpuWeU;
                            if (i6 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.f12321hKqkFVOX) {
                            }
                            if (this.f12304zyhKqkFVOX != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f12207EcrQTnpuW.get(this.f12304zyhKqkFVOX)).intValue();
                            }
                            if (this.f12290DjtfZsNJMl == 0) {
                                if (Float.compare(this.f12311xm, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f12311xm, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f12311xm, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m7475oBRSAaYbLdHgwGPD(this.f12295qkFVOXoB).m7474tfZsNJMlCixm(this.f12308zyhKq).m7444EcrQTnpuW(f).m7446x30d4d93a(iIntValue).m7442hKqkFVOXoB(this.f12289sNJMlCixm).m7464qkFVOXoB(this.f12309AaYbLdHgwGPDjtfZ).m7471VOXoBRSAaYb(colorInfoM7362zyhKqkFVOX);
                            i5 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i5 = 3;
                        }
                        break;
                    } else {
                        builder.m7449OXoBRS(this.f12316VOXoBRSAaYb).m7476oBRSAaYb(this.f12279zyhKq).m7453kFVOXoBRSAaY(i2);
                        i5 = 1;
                    }
                    if (this.f12304zyhKqkFVOX != null) {
                        builder.m7459Cixm(this.f12304zyhKqkFVOX);
                    }
                    Format formatM7454eUzyhK115 = builder.m7463YbLdHgwG(i).m7450AaYbLdH(str3).m7466zyhK(i3).m7455SAaYbLdH(this.f12282LdHgwGPDjtfZ).m7462xm(i1114).m7445(listSingletonList).m7447xb13f1487(str).m7456x6428a58a(this.f12271DjtfZs).m7454eUzyhK();
                    TrackOutput trackOutputMo9268RSAaYb115 = extractorOutput.mo9268RSAaYb(this.f12299ixm, i5);
                    this.f12320tfZsNJMlCixm = trackOutputMo9268RSAaYb115;
                    trackOutputMo9268RSAaYb115.mo11108oBRSAaY(formatM7454eUzyhK115);
                    return;
                case 25:
                    listSingletonList = TnpuWeUzyhK.m22161VOXoBRSAa(MatroskaExtractor.f12208Cixm, m12506qkFVOXoBRSAaY(this.f12270EcrQTnpuWeUzy));
                    str5 = "text/x-ssa";
                    str = null;
                    i3 = -1;
                    i2 = -1;
                    if (this.f12275xb13f1487 != null) {
                        str = dolbyVisionConfigM12113zyhKqkFVOX.f11797ixm;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z116 = this.f12319Cixm;
                    if (this.f12307ixm) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    int i1115 = i4 | (z116 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.m7654YbLdHgwGPDjtfZsN(str3)) {
                        if (MimeTypes.m7655zyhKq(str3)) {
                            if (this.f12313OXoBRSAaYbL == 0) {
                                i8 = this.f12276EcrQTnpuWeU;
                                iIntValue = -1;
                                if (i8 == -1) {
                                    i8 = this.f12295qkFVOXoB;
                                }
                                this.f12276EcrQTnpuWeU = i8;
                                i9 = this.f12314zyhKqkFVOX;
                                if (i9 == -1) {
                                    i9 = this.f12308zyhKq;
                                }
                                this.f12314zyhKqkFVOX = i9;
                            } else {
                                iIntValue = -1;
                            }
                            i6 = this.f12276EcrQTnpuWeU;
                            if (i6 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.f12321hKqkFVOX) {
                            }
                            if (this.f12304zyhKqkFVOX != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f12207EcrQTnpuW.get(this.f12304zyhKqkFVOX)).intValue();
                            }
                            if (this.f12290DjtfZsNJMl == 0) {
                                if (Float.compare(this.f12311xm, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f12311xm, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f12311xm, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m7475oBRSAaYbLdHgwGPD(this.f12295qkFVOXoB).m7474tfZsNJMlCixm(this.f12308zyhKq).m7444EcrQTnpuW(f).m7446x30d4d93a(iIntValue).m7442hKqkFVOXoB(this.f12289sNJMlCixm).m7464qkFVOXoB(this.f12309AaYbLdHgwGPDjtfZ).m7471VOXoBRSAaYb(colorInfoM7362zyhKqkFVOX);
                            i5 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i5 = 3;
                        }
                        break;
                    } else {
                        builder.m7449OXoBRS(this.f12316VOXoBRSAaYb).m7476oBRSAaYb(this.f12279zyhKq).m7453kFVOXoBRSAaY(i2);
                        i5 = 1;
                    }
                    if (this.f12304zyhKqkFVOX != null) {
                        builder.m7459Cixm(this.f12304zyhKqkFVOX);
                    }
                    Format formatM7454eUzyhK116 = builder.m7463YbLdHgwG(i).m7450AaYbLdH(str3).m7466zyhK(i3).m7455SAaYbLdH(this.f12282LdHgwGPDjtfZ).m7462xm(i1115).m7445(listSingletonList).m7447xb13f1487(str).m7456x6428a58a(this.f12271DjtfZs).m7454eUzyhK();
                    TrackOutput trackOutputMo9268RSAaYb116 = extractorOutput.mo9268RSAaYb(this.f12299ixm, i5);
                    this.f12320tfZsNJMlCixm = trackOutputMo9268RSAaYb116;
                    trackOutputMo9268RSAaYb116.mo11108oBRSAaY(formatM7454eUzyhK116);
                    return;
                case 26:
                    HevcConfig hevcConfigM12166zyhKqkFVOX = HevcConfig.m12166zyhKqkFVOX(new ParsableByteArray(m12506qkFVOXoBRSAaY(this.f12270EcrQTnpuWeUzy)));
                    list = hevcConfigM12166zyhKqkFVOX.f11847zyhKqkFVOX;
                    this.f12301YbLdHgwG = hevcConfigM12166zyhKqkFVOX.f11840EcrQTnpuWeUzy;
                    str2 = hevcConfigM12166zyhKqkFVOX.f11841DjtfZs;
                    str5 = "video/hevc";
                    List list3 = list;
                    str = str2;
                    listSingletonList = list3;
                    i3 = -1;
                    i2 = -1;
                    if (this.f12275xb13f1487 != null) {
                        str = dolbyVisionConfigM12113zyhKqkFVOX.f11797ixm;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z117 = this.f12319Cixm;
                    if (this.f12307ixm) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    int i1116 = i4 | (z117 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.m7654YbLdHgwGPDjtfZsN(str3)) {
                        if (MimeTypes.m7655zyhKq(str3)) {
                            if (this.f12313OXoBRSAaYbL == 0) {
                                i8 = this.f12276EcrQTnpuWeU;
                                iIntValue = -1;
                                if (i8 == -1) {
                                    i8 = this.f12295qkFVOXoB;
                                }
                                this.f12276EcrQTnpuWeU = i8;
                                i9 = this.f12314zyhKqkFVOX;
                                if (i9 == -1) {
                                    i9 = this.f12308zyhKq;
                                }
                                this.f12314zyhKqkFVOX = i9;
                            } else {
                                iIntValue = -1;
                            }
                            i6 = this.f12276EcrQTnpuWeU;
                            if (i6 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.f12321hKqkFVOX) {
                            }
                            if (this.f12304zyhKqkFVOX != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f12207EcrQTnpuW.get(this.f12304zyhKqkFVOX)).intValue();
                            }
                            if (this.f12290DjtfZsNJMl == 0) {
                                if (Float.compare(this.f12311xm, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f12311xm, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f12311xm, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m7475oBRSAaYbLdHgwGPD(this.f12295qkFVOXoB).m7474tfZsNJMlCixm(this.f12308zyhKq).m7444EcrQTnpuW(f).m7446x30d4d93a(iIntValue).m7442hKqkFVOXoB(this.f12289sNJMlCixm).m7464qkFVOXoB(this.f12309AaYbLdHgwGPDjtfZ).m7471VOXoBRSAaYb(colorInfoM7362zyhKqkFVOX);
                            i5 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i5 = 3;
                        }
                        break;
                    } else {
                        builder.m7449OXoBRS(this.f12316VOXoBRSAaYb).m7476oBRSAaYb(this.f12279zyhKq).m7453kFVOXoBRSAaY(i2);
                        i5 = 1;
                    }
                    if (this.f12304zyhKqkFVOX != null) {
                        builder.m7459Cixm(this.f12304zyhKqkFVOX);
                    }
                    Format formatM7454eUzyhK117 = builder.m7463YbLdHgwG(i).m7450AaYbLdH(str3).m7466zyhK(i3).m7455SAaYbLdH(this.f12282LdHgwGPDjtfZ).m7462xm(i1116).m7445(listSingletonList).m7447xb13f1487(str).m7456x6428a58a(this.f12271DjtfZs).m7454eUzyhK();
                    TrackOutput trackOutputMo9268RSAaYb117 = extractorOutput.mo9268RSAaYb(this.f12299ixm, i5);
                    this.f12320tfZsNJMlCixm = trackOutputMo9268RSAaYb117;
                    trackOutputMo9268RSAaYb117.mo11108oBRSAaY(formatM7454eUzyhK117);
                    return;
                case 27:
                    str5 = "text/vtt";
                    listSingletonList = null;
                    str = null;
                    i3 = -1;
                    i2 = -1;
                    if (this.f12275xb13f1487 != null) {
                        str = dolbyVisionConfigM12113zyhKqkFVOX.f11797ixm;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z118 = this.f12319Cixm;
                    if (this.f12307ixm) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    int i1117 = i4 | (z118 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.m7654YbLdHgwGPDjtfZsN(str3)) {
                        if (MimeTypes.m7655zyhKq(str3)) {
                            if (this.f12313OXoBRSAaYbL == 0) {
                                i8 = this.f12276EcrQTnpuWeU;
                                iIntValue = -1;
                                if (i8 == -1) {
                                    i8 = this.f12295qkFVOXoB;
                                }
                                this.f12276EcrQTnpuWeU = i8;
                                i9 = this.f12314zyhKqkFVOX;
                                if (i9 == -1) {
                                    i9 = this.f12308zyhKq;
                                }
                                this.f12314zyhKqkFVOX = i9;
                            } else {
                                iIntValue = -1;
                            }
                            i6 = this.f12276EcrQTnpuWeU;
                            if (i6 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.f12321hKqkFVOX) {
                            }
                            if (this.f12304zyhKqkFVOX != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f12207EcrQTnpuW.get(this.f12304zyhKqkFVOX)).intValue();
                            }
                            if (this.f12290DjtfZsNJMl == 0) {
                                if (Float.compare(this.f12311xm, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f12311xm, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f12311xm, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m7475oBRSAaYbLdHgwGPD(this.f12295qkFVOXoB).m7474tfZsNJMlCixm(this.f12308zyhKq).m7444EcrQTnpuW(f).m7446x30d4d93a(iIntValue).m7442hKqkFVOXoB(this.f12289sNJMlCixm).m7464qkFVOXoB(this.f12309AaYbLdHgwGPDjtfZ).m7471VOXoBRSAaYb(colorInfoM7362zyhKqkFVOX);
                            i5 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i5 = 3;
                        }
                        break;
                    } else {
                        builder.m7449OXoBRS(this.f12316VOXoBRSAaYb).m7476oBRSAaYb(this.f12279zyhKq).m7453kFVOXoBRSAaY(i2);
                        i5 = 1;
                    }
                    if (this.f12304zyhKqkFVOX != null) {
                        builder.m7459Cixm(this.f12304zyhKqkFVOX);
                    }
                    Format formatM7454eUzyhK118 = builder.m7463YbLdHgwG(i).m7450AaYbLdH(str3).m7466zyhK(i3).m7455SAaYbLdH(this.f12282LdHgwGPDjtfZ).m7462xm(i1117).m7445(listSingletonList).m7447xb13f1487(str).m7456x6428a58a(this.f12271DjtfZs).m7454eUzyhK();
                    TrackOutput trackOutputMo9268RSAaYb118 = extractorOutput.mo9268RSAaYb(this.f12299ixm, i5);
                    this.f12320tfZsNJMlCixm = trackOutputMo9268RSAaYb118;
                    trackOutputMo9268RSAaYb118.mo11108oBRSAaY(formatM7454eUzyhK118);
                    return;
                case 28:
                    str5 = "application/x-subrip";
                    listSingletonList = null;
                    str = null;
                    i3 = -1;
                    i2 = -1;
                    if (this.f12275xb13f1487 != null) {
                        str = dolbyVisionConfigM12113zyhKqkFVOX.f11797ixm;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z119 = this.f12319Cixm;
                    if (this.f12307ixm) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    int i1118 = i4 | (z119 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.m7654YbLdHgwGPDjtfZsN(str3)) {
                        if (MimeTypes.m7655zyhKq(str3)) {
                            if (this.f12313OXoBRSAaYbL == 0) {
                                i8 = this.f12276EcrQTnpuWeU;
                                iIntValue = -1;
                                if (i8 == -1) {
                                    i8 = this.f12295qkFVOXoB;
                                }
                                this.f12276EcrQTnpuWeU = i8;
                                i9 = this.f12314zyhKqkFVOX;
                                if (i9 == -1) {
                                    i9 = this.f12308zyhKq;
                                }
                                this.f12314zyhKqkFVOX = i9;
                            } else {
                                iIntValue = -1;
                            }
                            i6 = this.f12276EcrQTnpuWeU;
                            if (i6 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.f12321hKqkFVOX) {
                            }
                            if (this.f12304zyhKqkFVOX != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f12207EcrQTnpuW.get(this.f12304zyhKqkFVOX)).intValue();
                            }
                            if (this.f12290DjtfZsNJMl == 0) {
                                if (Float.compare(this.f12311xm, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f12311xm, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f12311xm, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m7475oBRSAaYbLdHgwGPD(this.f12295qkFVOXoB).m7474tfZsNJMlCixm(this.f12308zyhKq).m7444EcrQTnpuW(f).m7446x30d4d93a(iIntValue).m7442hKqkFVOXoB(this.f12289sNJMlCixm).m7464qkFVOXoB(this.f12309AaYbLdHgwGPDjtfZ).m7471VOXoBRSAaYb(colorInfoM7362zyhKqkFVOX);
                            i5 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i5 = 3;
                        }
                        break;
                    } else {
                        builder.m7449OXoBRS(this.f12316VOXoBRSAaYb).m7476oBRSAaYb(this.f12279zyhKq).m7453kFVOXoBRSAaY(i2);
                        i5 = 1;
                    }
                    if (this.f12304zyhKqkFVOX != null) {
                        builder.m7459Cixm(this.f12304zyhKqkFVOX);
                    }
                    Format formatM7454eUzyhK119 = builder.m7463YbLdHgwG(i).m7450AaYbLdH(str3).m7466zyhK(i3).m7455SAaYbLdH(this.f12282LdHgwGPDjtfZ).m7462xm(i1118).m7445(listSingletonList).m7447xb13f1487(str).m7456x6428a58a(this.f12271DjtfZs).m7454eUzyhK();
                    TrackOutput trackOutputMo9268RSAaYb119 = extractorOutput.mo9268RSAaYb(this.f12299ixm, i5);
                    this.f12320tfZsNJMlCixm = trackOutputMo9268RSAaYb119;
                    trackOutputMo9268RSAaYb119.mo11108oBRSAaY(formatM7454eUzyhK119);
                    return;
                case 29:
                    str5 = "video/mpeg2";
                    listSingletonList = null;
                    str = null;
                    i3 = -1;
                    i2 = -1;
                    if (this.f12275xb13f1487 != null) {
                        str = dolbyVisionConfigM12113zyhKqkFVOX.f11797ixm;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z1110 = this.f12319Cixm;
                    if (this.f12307ixm) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    int i1119 = i4 | (z1110 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.m7654YbLdHgwGPDjtfZsN(str3)) {
                        if (MimeTypes.m7655zyhKq(str3)) {
                            if (this.f12313OXoBRSAaYbL == 0) {
                                i8 = this.f12276EcrQTnpuWeU;
                                iIntValue = -1;
                                if (i8 == -1) {
                                    i8 = this.f12295qkFVOXoB;
                                }
                                this.f12276EcrQTnpuWeU = i8;
                                i9 = this.f12314zyhKqkFVOX;
                                if (i9 == -1) {
                                    i9 = this.f12308zyhKq;
                                }
                                this.f12314zyhKqkFVOX = i9;
                            } else {
                                iIntValue = -1;
                            }
                            i6 = this.f12276EcrQTnpuWeU;
                            if (i6 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.f12321hKqkFVOX) {
                            }
                            if (this.f12304zyhKqkFVOX != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f12207EcrQTnpuW.get(this.f12304zyhKqkFVOX)).intValue();
                            }
                            if (this.f12290DjtfZsNJMl == 0) {
                                if (Float.compare(this.f12311xm, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f12311xm, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f12311xm, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m7475oBRSAaYbLdHgwGPD(this.f12295qkFVOXoB).m7474tfZsNJMlCixm(this.f12308zyhKq).m7444EcrQTnpuW(f).m7446x30d4d93a(iIntValue).m7442hKqkFVOXoB(this.f12289sNJMlCixm).m7464qkFVOXoB(this.f12309AaYbLdHgwGPDjtfZ).m7471VOXoBRSAaYb(colorInfoM7362zyhKqkFVOX);
                            i5 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i5 = 3;
                        }
                        break;
                    } else {
                        builder.m7449OXoBRS(this.f12316VOXoBRSAaYb).m7476oBRSAaYb(this.f12279zyhKq).m7453kFVOXoBRSAaY(i2);
                        i5 = 1;
                    }
                    if (this.f12304zyhKqkFVOX != null) {
                        builder.m7459Cixm(this.f12304zyhKqkFVOX);
                    }
                    Format formatM7454eUzyhK1110 = builder.m7463YbLdHgwG(i).m7450AaYbLdH(str3).m7466zyhK(i3).m7455SAaYbLdH(this.f12282LdHgwGPDjtfZ).m7462xm(i1119).m7445(listSingletonList).m7447xb13f1487(str).m7456x6428a58a(this.f12271DjtfZs).m7454eUzyhK();
                    TrackOutput trackOutputMo9268RSAaYb1110 = extractorOutput.mo9268RSAaYb(this.f12299ixm, i5);
                    this.f12320tfZsNJMlCixm = trackOutputMo9268RSAaYb1110;
                    trackOutputMo9268RSAaYb1110.mo11108oBRSAaY(formatM7454eUzyhK1110);
                    return;
                case 30:
                    str5 = "audio/eac3";
                    listSingletonList = null;
                    str = null;
                    i3 = -1;
                    i2 = -1;
                    if (this.f12275xb13f1487 != null) {
                        str = dolbyVisionConfigM12113zyhKqkFVOX.f11797ixm;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z1111 = this.f12319Cixm;
                    if (this.f12307ixm) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    int i11110 = i4 | (z1111 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.m7654YbLdHgwGPDjtfZsN(str3)) {
                        if (MimeTypes.m7655zyhKq(str3)) {
                            if (this.f12313OXoBRSAaYbL == 0) {
                                i8 = this.f12276EcrQTnpuWeU;
                                iIntValue = -1;
                                if (i8 == -1) {
                                    i8 = this.f12295qkFVOXoB;
                                }
                                this.f12276EcrQTnpuWeU = i8;
                                i9 = this.f12314zyhKqkFVOX;
                                if (i9 == -1) {
                                    i9 = this.f12308zyhKq;
                                }
                                this.f12314zyhKqkFVOX = i9;
                            } else {
                                iIntValue = -1;
                            }
                            i6 = this.f12276EcrQTnpuWeU;
                            if (i6 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.f12321hKqkFVOX) {
                            }
                            if (this.f12304zyhKqkFVOX != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f12207EcrQTnpuW.get(this.f12304zyhKqkFVOX)).intValue();
                            }
                            if (this.f12290DjtfZsNJMl == 0) {
                                if (Float.compare(this.f12311xm, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f12311xm, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f12311xm, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m7475oBRSAaYbLdHgwGPD(this.f12295qkFVOXoB).m7474tfZsNJMlCixm(this.f12308zyhKq).m7444EcrQTnpuW(f).m7446x30d4d93a(iIntValue).m7442hKqkFVOXoB(this.f12289sNJMlCixm).m7464qkFVOXoB(this.f12309AaYbLdHgwGPDjtfZ).m7471VOXoBRSAaYb(colorInfoM7362zyhKqkFVOX);
                            i5 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i5 = 3;
                        }
                        break;
                    } else {
                        builder.m7449OXoBRS(this.f12316VOXoBRSAaYb).m7476oBRSAaYb(this.f12279zyhKq).m7453kFVOXoBRSAaY(i2);
                        i5 = 1;
                    }
                    if (this.f12304zyhKqkFVOX != null) {
                        builder.m7459Cixm(this.f12304zyhKqkFVOX);
                    }
                    Format formatM7454eUzyhK1111 = builder.m7463YbLdHgwG(i).m7450AaYbLdH(str3).m7466zyhK(i3).m7455SAaYbLdH(this.f12282LdHgwGPDjtfZ).m7462xm(i11110).m7445(listSingletonList).m7447xb13f1487(str).m7456x6428a58a(this.f12271DjtfZs).m7454eUzyhK();
                    TrackOutput trackOutputMo9268RSAaYb1111 = extractorOutput.mo9268RSAaYb(this.f12299ixm, i5);
                    this.f12320tfZsNJMlCixm = trackOutputMo9268RSAaYb1111;
                    trackOutputMo9268RSAaYb1111.mo11108oBRSAaY(formatM7454eUzyhK1111);
                    return;
                case 31:
                    listSingletonList = Collections.singletonList(m12506qkFVOXoBRSAaY(this.f12270EcrQTnpuWeUzy));
                    str5 = "audio/flac";
                    str = null;
                    i3 = -1;
                    i2 = -1;
                    if (this.f12275xb13f1487 != null) {
                        str = dolbyVisionConfigM12113zyhKqkFVOX.f11797ixm;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z1112 = this.f12319Cixm;
                    if (this.f12307ixm) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    int i11111 = i4 | (z1112 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.m7654YbLdHgwGPDjtfZsN(str3)) {
                        if (MimeTypes.m7655zyhKq(str3)) {
                            if (this.f12313OXoBRSAaYbL == 0) {
                                i8 = this.f12276EcrQTnpuWeU;
                                iIntValue = -1;
                                if (i8 == -1) {
                                    i8 = this.f12295qkFVOXoB;
                                }
                                this.f12276EcrQTnpuWeU = i8;
                                i9 = this.f12314zyhKqkFVOX;
                                if (i9 == -1) {
                                    i9 = this.f12308zyhKq;
                                }
                                this.f12314zyhKqkFVOX = i9;
                            } else {
                                iIntValue = -1;
                            }
                            i6 = this.f12276EcrQTnpuWeU;
                            if (i6 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.f12321hKqkFVOX) {
                            }
                            if (this.f12304zyhKqkFVOX != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f12207EcrQTnpuW.get(this.f12304zyhKqkFVOX)).intValue();
                            }
                            if (this.f12290DjtfZsNJMl == 0) {
                                if (Float.compare(this.f12311xm, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f12311xm, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f12311xm, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m7475oBRSAaYbLdHgwGPD(this.f12295qkFVOXoB).m7474tfZsNJMlCixm(this.f12308zyhKq).m7444EcrQTnpuW(f).m7446x30d4d93a(iIntValue).m7442hKqkFVOXoB(this.f12289sNJMlCixm).m7464qkFVOXoB(this.f12309AaYbLdHgwGPDjtfZ).m7471VOXoBRSAaYb(colorInfoM7362zyhKqkFVOX);
                            i5 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i5 = 3;
                        }
                        break;
                    } else {
                        builder.m7449OXoBRS(this.f12316VOXoBRSAaYb).m7476oBRSAaYb(this.f12279zyhKq).m7453kFVOXoBRSAaY(i2);
                        i5 = 1;
                    }
                    if (this.f12304zyhKqkFVOX != null) {
                        builder.m7459Cixm(this.f12304zyhKqkFVOX);
                    }
                    Format formatM7454eUzyhK1112 = builder.m7463YbLdHgwG(i).m7450AaYbLdH(str3).m7466zyhK(i3).m7455SAaYbLdH(this.f12282LdHgwGPDjtfZ).m7462xm(i11111).m7445(listSingletonList).m7447xb13f1487(str).m7456x6428a58a(this.f12271DjtfZs).m7454eUzyhK();
                    TrackOutput trackOutputMo9268RSAaYb1112 = extractorOutput.mo9268RSAaYb(this.f12299ixm, i5);
                    this.f12320tfZsNJMlCixm = trackOutputMo9268RSAaYb1112;
                    trackOutputMo9268RSAaYb1112.mo11108oBRSAaY(formatM7454eUzyhK1112);
                    return;
                case 32:
                    listSingletonList = new ArrayList(3);
                    listSingletonList.add(m12506qkFVOXoBRSAaY(this.f12270EcrQTnpuWeUzy));
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                    ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                    listSingletonList.add(byteBufferAllocate.order(byteOrder).putLong(this.f12293YbLdHgwGPDjtfZsN).array());
                    listSingletonList.add(ByteBuffer.allocate(8).order(byteOrder).putLong(this.f12317Cixm).array());
                    str5 = "audio/opus";
                    i3 = 5760;
                    str = null;
                    i2 = -1;
                    if (this.f12275xb13f1487 != null) {
                        str = dolbyVisionConfigM12113zyhKqkFVOX.f11797ixm;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z1113 = this.f12319Cixm;
                    if (this.f12307ixm) {
                        i4 = 2;
                    } else {
                        i4 = 0;
                    }
                    int i11112 = i4 | (z1113 ? 1 : 0);
                    builder = new Format.Builder();
                    if (MimeTypes.m7654YbLdHgwGPDjtfZsN(str3)) {
                        if (MimeTypes.m7655zyhKq(str3)) {
                            if (this.f12313OXoBRSAaYbL == 0) {
                                i8 = this.f12276EcrQTnpuWeU;
                                iIntValue = -1;
                                if (i8 == -1) {
                                    i8 = this.f12295qkFVOXoB;
                                }
                                this.f12276EcrQTnpuWeU = i8;
                                i9 = this.f12314zyhKqkFVOX;
                                if (i9 == -1) {
                                    i9 = this.f12308zyhKq;
                                }
                                this.f12314zyhKqkFVOX = i9;
                            } else {
                                iIntValue = -1;
                            }
                            i6 = this.f12276EcrQTnpuWeU;
                            if (i6 != iIntValue) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.f12321hKqkFVOX) {
                            }
                            if (this.f12304zyhKqkFVOX != null) {
                                iIntValue = ((Integer) MatroskaExtractor.f12207EcrQTnpuW.get(this.f12304zyhKqkFVOX)).intValue();
                            }
                            if (this.f12290DjtfZsNJMl == 0) {
                                if (Float.compare(this.f12311xm, 0.0f) == 0) {
                                    iIntValue = 0;
                                } else if (Float.compare(this.f12311xm, 90.0f) == 0) {
                                    iIntValue = 90;
                                } else if (Float.compare(this.f12311xm, -180.0f) != 0) {
                                    iIntValue = 180;
                                } else {
                                    iIntValue = 180;
                                }
                            }
                            builder.m7475oBRSAaYbLdHgwGPD(this.f12295qkFVOXoB).m7474tfZsNJMlCixm(this.f12308zyhKq).m7444EcrQTnpuW(f).m7446x30d4d93a(iIntValue).m7442hKqkFVOXoB(this.f12289sNJMlCixm).m7464qkFVOXoB(this.f12309AaYbLdHgwGPDjtfZ).m7471VOXoBRSAaYb(colorInfoM7362zyhKqkFVOX);
                            i5 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i5 = 3;
                        }
                        break;
                    } else {
                        builder.m7449OXoBRS(this.f12316VOXoBRSAaYb).m7476oBRSAaYb(this.f12279zyhKq).m7453kFVOXoBRSAaY(i2);
                        i5 = 1;
                    }
                    if (this.f12304zyhKqkFVOX != null) {
                        builder.m7459Cixm(this.f12304zyhKqkFVOX);
                    }
                    Format formatM7454eUzyhK1113 = builder.m7463YbLdHgwG(i).m7450AaYbLdH(str3).m7466zyhK(i3).m7455SAaYbLdH(this.f12282LdHgwGPDjtfZ).m7462xm(i11112).m7445(listSingletonList).m7447xb13f1487(str).m7456x6428a58a(this.f12271DjtfZs).m7454eUzyhK();
                    TrackOutput trackOutputMo9268RSAaYb1113 = extractorOutput.mo9268RSAaYb(this.f12299ixm, i5);
                    this.f12320tfZsNJMlCixm = trackOutputMo9268RSAaYb1113;
                    trackOutputMo9268RSAaYb1113.mo11108oBRSAaY(formatM7454eUzyhK1113);
                    return;
                default:
                    throw ParserException.m7662zyhKqkFVOX("Unrecognized codec identifier.", null);
            }
        }

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public final boolean m12502RSAaYbLdHgwGP(boolean z) {
            if ("A_OPUS".equals(this.f12270EcrQTnpuWeUzy)) {
                return z;
            }
            return this.f12310jtfZsNJMlC > 0;
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final byte[] m12503puWeUzyhK() {
            if (this.f12285zyhKqkFVO == -1.0f || this.f12272lCixm == -1.0f || this.f12288ZsNJMlCixm == -1.0f || this.f12280EcrQTnpuWeU == -1.0f || this.f12297Cixm == -1.0f || this.f12284XoBRSAaYbLdHgw == -1.0f || this.f12287eUzyhK == -1.0f || this.f12292OXoBRSAa == -1.0f || this.f12302YbLdHgw == -1.0f || this.f12277OXoBRS == -1.0f) {
                return null;
            }
            byte[] bArr = new byte[25];
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
            byteBufferOrder.put((byte) 0);
            byteBufferOrder.putShort((short) ((this.f12285zyhKqkFVO * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f12272lCixm * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f12288ZsNJMlCixm * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f12280EcrQTnpuWeU * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f12297Cixm * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f12284XoBRSAaYbLdHgw * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f12287eUzyhK * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f12292OXoBRSAa * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) (this.f12302YbLdHgw + 0.5f));
            byteBufferOrder.putShort((short) (this.f12277OXoBRS + 0.5f));
            byteBufferOrder.putShort((short) this.f12306LdHgwGPDjtfZsNJM);
            byteBufferOrder.putShort((short) this.f12318jtfZsNJMlC);
            return bArr;
        }

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public void m12504zyhKq() {
            TrueHdSampleRechunker trueHdSampleRechunker = this.f12291x6428a58a;
            if (trueHdSampleRechunker != null) {
                trueHdSampleRechunker.m12195EcrQTnpuWeUzy();
            }
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final void m12505jtfZsNJMlC() {
            Assertions.m8066oBRSAaY(this.f12320tfZsNJMlCixm);
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final byte[] m12506qkFVOXoBRSAaY(String str) throws ParserException {
            byte[] bArr = this.f12305YbLdHgwGPDjtfZsN;
            if (bArr != null) {
                return bArr;
            }
            throw ParserException.m7662zyhKqkFVOX("Missing CodecPrivate for codec " + str, null);
        }
    }

    static {
        HashMap map = new HashMap();
        map.put("htc_video_rotA-000", 0);
        map.put("htc_video_rotA-090", 90);
        map.put("htc_video_rotA-180", 180);
        map.put("htc_video_rotA-270", 270);
        f12207EcrQTnpuW = Collections.unmodifiableMap(map);
    }

    @Deprecated
    public MatroskaExtractor() {
        this(new DefaultEbmlReader(), 2, SubtitleParser.Factory.f12666zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public static /* synthetic */ Extractor[] m12459RSAaYb() {
        return new Extractor[]{new MatroskaExtractor(SubtitleParser.Factory.f12666zyhKqkFVOX, 2)};
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public static void m12460EcrQTnpuWeU(String str, long j, byte[] bArr) {
        byte[] bArrM12466xm;
        int i;
        str.getClass();
        switch (str) {
            case "S_TEXT/ASS":
                bArrM12466xm = m12466xm(j, "%01d:%02d:%02d:%02d", 10000L);
                i = 21;
                break;
            case "S_TEXT/WEBVTT":
                bArrM12466xm = m12466xm(j, "%02d:%02d:%02d.%03d", 1000L);
                i = 25;
                break;
            case "S_TEXT/UTF8":
                bArrM12466xm = m12466xm(j, "%02d:%02d:%02d,%03d", 1000L);
                i = 19;
                break;
            default:
                throw new IllegalArgumentException();
        }
        System.arraycopy(bArrM12466xm, 0, bArr, i, bArrM12466xm.length);
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public static int[] m12462DjtfZsNJMl(int[] iArr, int i) {
        if (iArr == null) {
            return new int[i];
        }
        return iArr.length >= i ? iArr : new int[Math.max(iArr.length * 2, i)];
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    private void m12464zyhKq() {
        Assertions.m8060lCixm(this.f12253MlCixm);
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public static byte[] m12466xm(long j, String str, long j2) {
        Assertions.m8063zyhKqkFVOX(j != -9223372036854775807L);
        int i = (int) (j / 3600000000L);
        long j3 = j - (((long) i) * 3600000000L);
        int i2 = (int) (j3 / 60000000);
        long j4 = j3 - (((long) i2) * 60000000);
        int i3 = (int) (j4 / 1000000);
        return Util.m8377xm(String.format(Locale.US, str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (((long) i3) * 1000000)) / j2))));
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public /* synthetic */ Extractor mo10891EcrQTnpuWeUzy() {
        return AbstractC1598ixm.m22653EcrQTnpuWeUzy(this);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m12468DjtfZs(int i) throws ParserException {
        if (this.f12230zyhKqkFVO == null || this.f12216lCixm == null) {
            throw ParserException.m7662zyhKqkFVOX("Element " + i + " must be in a Cues", null);
        }
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final void m12469lCixm() {
        this.f12236x6428a58a = 0;
        this.f12254ixm = 0;
        this.f12266Cixm = 0;
        this.f12227LdHgwGPDjtfZ = false;
        this.f12267tfZsNJMlCixm = false;
        this.f12247YbLdHgwG = false;
        this.f12214vIEcrQTnpuWeU = 0;
        this.f12218 = (byte) 0;
        this.f12240Cixm = false;
        this.f12215DjtfZs.m8251sNJMlCixm(0);
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public final int mo10892fZsNJMl(ExtractorInput extractorInput, PositionHolder positionHolder) {
        this.f12225EcrQTnpuWeU = false;
        boolean zMo12447zyhKqkFVOX = true;
        while (zMo12447zyhKqkFVOX && !this.f12225EcrQTnpuWeU) {
            zMo12447zyhKqkFVOX = this.f12250zyhKqkFVOX.mo12447zyhKqkFVOX(extractorInput);
            if (zMo12447zyhKqkFVOX && m12490jtfZsNJMlC(positionHolder, extractorInput.getPosition())) {
                return 1;
            }
        }
        if (zMo12447zyhKqkFVOX) {
            return 0;
        }
        for (int i = 0; i < this.f12245ixm.size(); i++) {
            Track track = (Track) this.f12245ixm.valueAt(i);
            track.m12505jtfZsNJMlC();
            track.m12500fZsNJMl();
        }
        return -1;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final SeekMap m12470EcrQTnpuWeU(LongArray longArray, LongArray longArray2) {
        int i;
        if (this.f12235DjtfZsNJMl == -1 || this.f12258xm == -9223372036854775807L || longArray == null || longArray.m8176ixm() == 0 || longArray2 == null || longArray2.m8176ixm() != longArray.m8176ixm()) {
            return new SeekMap.Unseekable(this.f12258xm);
        }
        int iM8176ixm = longArray.m8176ixm();
        int[] iArrCopyOf = new int[iM8176ixm];
        long[] jArrCopyOf = new long[iM8176ixm];
        long[] jArrCopyOf2 = new long[iM8176ixm];
        long[] jArrCopyOf3 = new long[iM8176ixm];
        int i2 = 0;
        for (int i3 = 0; i3 < iM8176ixm; i3++) {
            jArrCopyOf3[i3] = longArray.m8175EcrQTnpuWeUzy(i3);
            jArrCopyOf[i3] = this.f12235DjtfZsNJMl + longArray2.m8175EcrQTnpuWeUzy(i3);
        }
        while (true) {
            i = iM8176ixm - 1;
            if (i2 >= i) {
                break;
            }
            int i4 = i2 + 1;
            iArrCopyOf[i2] = (int) (jArrCopyOf[i4] - jArrCopyOf[i2]);
            jArrCopyOf2[i2] = jArrCopyOf3[i4] - jArrCopyOf3[i2];
            i2 = i4;
        }
        iArrCopyOf[i] = (int) ((this.f12235DjtfZsNJMl + this.f12260OXoBRSAaYbL) - jArrCopyOf[i]);
        long j = this.f12258xm - jArrCopyOf3[i];
        jArrCopyOf2[i] = j;
        if (j <= 0) {
            Log.m8166puWeUzyhK("MatroskaExtractor", "Discarding last cue point with unexpected duration: " + j);
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, i);
            jArrCopyOf = Arrays.copyOf(jArrCopyOf, i);
            jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i);
            jArrCopyOf3 = Arrays.copyOf(jArrCopyOf3, i);
        }
        return new ChunkIndex(iArrCopyOf, jArrCopyOf, jArrCopyOf2, jArrCopyOf3);
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final void m12471OXoBRS(ExtractorInput extractorInput, byte[] bArr, int i, int i2) {
        int iMin = Math.min(i2, this.f12215DjtfZs.m8258zyhKqkFVOX());
        extractorInput.readFully(bArr, i + iMin, i2 - iMin);
        if (iMin > 0) {
            this.f12215DjtfZs.m8227DjtfZs(bArr, i, iMin);
        }
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
    public /* synthetic */ List mo10893lCixm() {
        return AbstractC1598ixm.m22654zyhKqkFVOX(this);
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public void m12472VOXoBRSAa(int i, long j) throws ParserException {
        if (i == 20529) {
            if (j == 0) {
                return;
            }
            throw ParserException.m7662zyhKqkFVOX("ContentEncodingOrder " + j + " not supported", null);
        }
        if (i == 20530) {
            if (j == 1) {
                return;
            }
            throw ParserException.m7662zyhKqkFVOX("ContentEncodingScope " + j + " not supported", null);
        }
        switch (i) {
            case MRAID_JS_WRITE_FAILED_VALUE:
                m12478sNJMlCixm(i).f12273RSAaYb = (int) j;
                return;
            case PRIVACY_URL_ERROR_VALUE:
                m12478sNJMlCixm(i).f12319Cixm = j == 1;
                return;
            case 155:
                this.f12232eUzyhK = m12477ZsNJMlCixm(j);
                return;
            case 159:
                m12478sNJMlCixm(i).f12316VOXoBRSAaYb = (int) j;
                return;
            case 176:
                m12478sNJMlCixm(i).f12295qkFVOXoB = (int) j;
                return;
            case 179:
                m12468DjtfZs(i);
                this.f12230zyhKqkFVO.m8177zyhKqkFVOX(m12477ZsNJMlCixm(j));
                return;
            case 186:
                m12478sNJMlCixm(i).f12308zyhKq = (int) j;
                return;
            case AD_RESPONSE_EMPTY_VALUE:
                m12478sNJMlCixm(i).f12299ixm = (int) j;
                return;
            case 231:
                this.f12265jtfZsNJMlC = m12477ZsNJMlCixm(j);
                return;
            case 238:
                this.f12224zyhKq = (int) j;
                return;
            case 241:
                if (this.f12233ZsNJMlCixm) {
                    return;
                }
                m12468DjtfZs(i);
                this.f12216lCixm.m8177zyhKqkFVOX(j);
                this.f12233ZsNJMlCixm = true;
                return;
            case 251:
                this.f12238YbLdHgwGPDjtfZsN = true;
                return;
            case 16871:
                m12478sNJMlCixm(i).f12312qkFVOXoBRSAaY = (int) j;
                return;
            case 16980:
                if (j == 3) {
                    return;
                }
                throw ParserException.m7662zyhKqkFVOX("ContentCompAlgo " + j + " not supported", null);
            case 17029:
                if (j < 1 || j > 2) {
                    throw ParserException.m7662zyhKqkFVOX("DocTypeReadVersion " + j + " not supported", null);
                }
                return;
            case 17143:
                if (j == 1) {
                    return;
                }
                throw ParserException.m7662zyhKqkFVOX("EBMLReadVersion " + j + " not supported", null);
            case 18401:
                if (j == 5) {
                    return;
                }
                throw ParserException.m7662zyhKqkFVOX("ContentEncAlgo " + j + " not supported", null);
            case 18408:
                if (j == 1) {
                    return;
                }
                throw ParserException.m7662zyhKqkFVOX("AESSettingsCipherMode " + j + " not supported", null);
            case 21420:
                this.f12246EcrQTnpuWeUz = j + this.f12235DjtfZsNJMl;
                return;
            case 21432:
                int i2 = (int) j;
                m12481qkFVOXoB(i);
                if (i2 == 0) {
                    this.f12234sNJMlCixm.f12309AaYbLdHgwGPDjtfZ = 0;
                    return;
                }
                if (i2 == 1) {
                    this.f12234sNJMlCixm.f12309AaYbLdHgwGPDjtfZ = 2;
                    return;
                } else if (i2 == 3) {
                    this.f12234sNJMlCixm.f12309AaYbLdHgwGPDjtfZ = 1;
                    return;
                } else {
                    if (i2 != 15) {
                        return;
                    }
                    this.f12234sNJMlCixm.f12309AaYbLdHgwGPDjtfZ = 3;
                    return;
                }
            case 21680:
                m12478sNJMlCixm(i).f12276EcrQTnpuWeU = (int) j;
                return;
            case 21682:
                m12478sNJMlCixm(i).f12313OXoBRSAaYbL = (int) j;
                return;
            case 21690:
                m12478sNJMlCixm(i).f12314zyhKqkFVOX = (int) j;
                return;
            case 21930:
                m12478sNJMlCixm(i).f12307ixm = j == 1;
                return;
            case 21938:
                m12481qkFVOXoB(i);
                Track track = this.f12234sNJMlCixm;
                track.f12321hKqkFVOX = true;
                track.f12294RSAaYbLdHgwGP = (int) j;
                return;
            case 21998:
                m12478sNJMlCixm(i).f12310jtfZsNJMlC = (int) j;
                return;
            case 22186:
                m12478sNJMlCixm(i).f12293YbLdHgwGPDjtfZsN = j;
                return;
            case 22203:
                m12478sNJMlCixm(i).f12317Cixm = j;
                return;
            case 25188:
                m12478sNJMlCixm(i).f12296sNJMlCixm = (int) j;
                return;
            case 30114:
                this.f12264Cixm = j;
                return;
            case 30321:
                m12481qkFVOXoB(i);
                int i3 = (int) j;
                if (i3 == 0) {
                    this.f12234sNJMlCixm.f12290DjtfZsNJMl = 0;
                    return;
                }
                if (i3 == 1) {
                    this.f12234sNJMlCixm.f12290DjtfZsNJMl = 1;
                    return;
                } else if (i3 == 2) {
                    this.f12234sNJMlCixm.f12290DjtfZsNJMl = 2;
                    return;
                } else {
                    if (i3 != 3) {
                        return;
                    }
                    this.f12234sNJMlCixm.f12290DjtfZsNJMl = 3;
                    return;
                }
            case 2352003:
                m12478sNJMlCixm(i).f12315oBRSAaY = (int) j;
                return;
            case 2807729:
                this.f12244ixm = j;
                return;
            default:
                switch (i) {
                    case 21945:
                        m12481qkFVOXoB(i);
                        int i4 = (int) j;
                        if (i4 == 1) {
                            this.f12234sNJMlCixm.f12283RSAaY = 2;
                            return;
                        } else {
                            if (i4 != 2) {
                                return;
                            }
                            this.f12234sNJMlCixm.f12283RSAaY = 1;
                            return;
                        }
                    case 21946:
                        m12481qkFVOXoB(i);
                        int iM7352YbLdHgwGPDjtfZsN = ColorInfo.m7352YbLdHgwGPDjtfZsN((int) j);
                        if (iM7352YbLdHgwGPDjtfZsN != -1) {
                            this.f12234sNJMlCixm.f12281VOXoBRSAa = iM7352YbLdHgwGPDjtfZsN;
                            return;
                        }
                        return;
                    case 21947:
                        m12481qkFVOXoB(i);
                        this.f12234sNJMlCixm.f12321hKqkFVOX = true;
                        int iM7349fZsNJMl = ColorInfo.m7349fZsNJMl((int) j);
                        if (iM7349fZsNJMl != -1) {
                            this.f12234sNJMlCixm.f12300EcrQTnpuWeUz = iM7349fZsNJMl;
                            return;
                        }
                        return;
                    case 21948:
                        m12478sNJMlCixm(i).f12306LdHgwGPDjtfZsNJM = (int) j;
                        return;
                    case 21949:
                        m12478sNJMlCixm(i).f12318jtfZsNJMlC = (int) j;
                        return;
                    default:
                        return;
                }
        }
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public void m12473XoBRSAaYbLdHgw(int i, String str) throws ParserException {
        if (i == 134) {
            m12478sNJMlCixm(i).f12270EcrQTnpuWeUzy = str;
            return;
        }
        if (i != 17026) {
            if (i == 21358) {
                m12478sNJMlCixm(i).f12304zyhKqkFVOX = str;
                return;
            } else {
                if (i != 2274716) {
                    return;
                }
                m12478sNJMlCixm(i).f12282LdHgwGPDjtfZ = str;
                return;
            }
        }
        if ("webm".equals(str) || "matroska".equals(str)) {
            return;
        }
        throw ParserException.m7662zyhKqkFVOX("DocType " + str + " not supported", null);
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final void m12474zyhKqkFVO(ExtractorInput extractorInput, int i) {
        if (this.f12223lCixm.m8266qkFVOXoBRSAaY() >= i) {
            return;
        }
        if (this.f12223lCixm.m8226EcrQTnpuWeUzy() < i) {
            ParsableByteArray parsableByteArray = this.f12223lCixm;
            parsableByteArray.m8254ixm(Math.max(parsableByteArray.m8226EcrQTnpuWeUzy() * 2, i));
        }
        extractorInput.readFully(this.f12223lCixm.m8269oBRSAaY(), this.f12223lCixm.m8266qkFVOXoBRSAaY(), i - this.f12223lCixm.m8266qkFVOXoBRSAaY());
        this.f12223lCixm.m8271Cixm(i);
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public void m12475lCixm(int i, double d) {
        if (i == 181) {
            m12478sNJMlCixm(i).f12279zyhKq = (int) d;
            return;
        }
        if (i == 17545) {
            this.f12231lCixm = (long) d;
            return;
        }
        switch (i) {
            case 21969:
                m12478sNJMlCixm(i).f12285zyhKqkFVO = (float) d;
                break;
            case 21970:
                m12478sNJMlCixm(i).f12272lCixm = (float) d;
                break;
            case 21971:
                m12478sNJMlCixm(i).f12288ZsNJMlCixm = (float) d;
                break;
            case 21972:
                m12478sNJMlCixm(i).f12280EcrQTnpuWeU = (float) d;
                break;
            case 21973:
                m12478sNJMlCixm(i).f12297Cixm = (float) d;
                break;
            case 21974:
                m12478sNJMlCixm(i).f12284XoBRSAaYbLdHgw = (float) d;
                break;
            case 21975:
                m12478sNJMlCixm(i).f12287eUzyhK = (float) d;
                break;
            case 21976:
                m12478sNJMlCixm(i).f12292OXoBRSAa = (float) d;
                break;
            case 21977:
                m12478sNJMlCixm(i).f12302YbLdHgw = (float) d;
                break;
            case 21978:
                m12478sNJMlCixm(i).f12277OXoBRS = (float) d;
                break;
            default:
                switch (i) {
                    case 30323:
                        m12478sNJMlCixm(i).f12298ixm = (float) d;
                        break;
                    case 30324:
                        m12478sNJMlCixm(i).f12286lCixm = (float) d;
                        break;
                    case 30325:
                        m12478sNJMlCixm(i).f12311xm = (float) d;
                        break;
                }
                break;
        }
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final int m12476eUzyhK(ExtractorInput extractorInput, Track track, int i, boolean z) throws ParserException {
        int i2;
        if ("S_TEXT/UTF8".equals(track.f12270EcrQTnpuWeUzy)) {
            m12479OXoBRSAa(extractorInput, f12211zyhK, i);
            return m12483ixm();
        }
        if ("S_TEXT/ASS".equals(track.f12270EcrQTnpuWeUzy)) {
            m12479OXoBRSAa(extractorInput, f12206RSAaYbLdHg, i);
            return m12483ixm();
        }
        if ("S_TEXT/WEBVTT".equals(track.f12270EcrQTnpuWeUzy)) {
            m12479OXoBRSAa(extractorInput, f12209kFVOXoBRSAaY, i);
            return m12483ixm();
        }
        TrackOutput trackOutput = track.f12320tfZsNJMlCixm;
        if (!this.f12227LdHgwGPDjtfZ) {
            if (track.f12303puWeUzyhK) {
                this.f12242sNJMlCixm &= -1073741825;
                if (!this.f12267tfZsNJMlCixm) {
                    extractorInput.readFully(this.f12223lCixm.m8269oBRSAaY(), 0, 1);
                    this.f12236x6428a58a++;
                    if ((this.f12223lCixm.m8269oBRSAaY()[0] & 128) == 128) {
                        throw ParserException.m7662zyhKqkFVOX("Extension bit is set in signal byte", null);
                    }
                    this.f12218 = this.f12223lCixm.m8269oBRSAaY()[0];
                    this.f12267tfZsNJMlCixm = true;
                }
                byte b = this.f12218;
                if ((b & 1) == 1) {
                    boolean z2 = (b & 2) == 2;
                    this.f12242sNJMlCixm |= 1073741824;
                    if (!this.f12240Cixm) {
                        extractorInput.readFully(this.f12255zyhKq.m8269oBRSAaY(), 0, 8);
                        this.f12236x6428a58a += 8;
                        this.f12240Cixm = true;
                        this.f12223lCixm.m8269oBRSAaY()[0] = (byte) ((z2 ? 128 : 0) | 8);
                        this.f12223lCixm.m8246x6428a58a(0);
                        trackOutput.mo11100zyhKqkFVOX(this.f12223lCixm, 1, 1);
                        this.f12254ixm++;
                        this.f12255zyhKq.m8246x6428a58a(0);
                        trackOutput.mo11100zyhKqkFVOX(this.f12255zyhKq, 8, 1);
                        this.f12254ixm += 8;
                    }
                    if (z2) {
                        if (!this.f12247YbLdHgwG) {
                            extractorInput.readFully(this.f12223lCixm.m8269oBRSAaY(), 0, 1);
                            this.f12236x6428a58a++;
                            this.f12223lCixm.m8246x6428a58a(0);
                            this.f12214vIEcrQTnpuWeU = this.f12223lCixm.m8236EcrQTnpuWeU();
                            this.f12247YbLdHgwG = true;
                        }
                        int i3 = this.f12214vIEcrQTnpuWeU * 4;
                        this.f12223lCixm.m8251sNJMlCixm(i3);
                        extractorInput.readFully(this.f12223lCixm.m8269oBRSAaY(), 0, i3);
                        this.f12236x6428a58a += i3;
                        short s = (short) ((this.f12214vIEcrQTnpuWeU / 2) + 1);
                        int i4 = (s * 6) + 2;
                        ByteBuffer byteBuffer = this.f12261zyhKqkFVOX;
                        if (byteBuffer == null || byteBuffer.capacity() < i4) {
                            this.f12261zyhKqkFVOX = ByteBuffer.allocate(i4);
                        }
                        this.f12261zyhKqkFVOX.position(0);
                        this.f12261zyhKqkFVOX.putShort(s);
                        int i5 = 0;
                        int i6 = 0;
                        while (true) {
                            i2 = this.f12214vIEcrQTnpuWeU;
                            if (i5 >= i2) {
                                break;
                            }
                            int iM8247OXoBRSAa = this.f12223lCixm.m8247OXoBRSAa();
                            if (i5 % 2 == 0) {
                                this.f12261zyhKqkFVOX.putShort((short) (iM8247OXoBRSAa - i6));
                            } else {
                                this.f12261zyhKqkFVOX.putInt(iM8247OXoBRSAa - i6);
                            }
                            i5++;
                            i6 = iM8247OXoBRSAa;
                        }
                        int i7 = (i - this.f12236x6428a58a) - i6;
                        if (i2 % 2 == 1) {
                            this.f12261zyhKqkFVOX.putInt(i7);
                        } else {
                            this.f12261zyhKqkFVOX.putShort((short) i7);
                            this.f12261zyhKqkFVOX.putInt(0);
                        }
                        this.f12239RSAaYbLdHgwGP.m8248YbLdHgwGPDjtfZsN(this.f12261zyhKqkFVOX.array(), i4);
                        trackOutput.mo11100zyhKqkFVOX(this.f12239RSAaYbLdHgwGP, i4, 1);
                        this.f12254ixm += i4;
                    }
                }
            } else {
                byte[] bArr = track.f12278lCixm;
                if (bArr != null) {
                    this.f12215DjtfZs.m8248YbLdHgwGPDjtfZsN(bArr, bArr.length);
                }
            }
            if (track.m12502RSAaYbLdHgwGP(z)) {
                this.f12242sNJMlCixm |= 268435456;
                this.f12221EcrQTnpuWeU.m8251sNJMlCixm(0);
                int iM8266qkFVOXoBRSAaY = (this.f12215DjtfZs.m8266qkFVOXoBRSAaY() + i) - this.f12236x6428a58a;
                this.f12223lCixm.m8251sNJMlCixm(4);
                this.f12223lCixm.m8269oBRSAaY()[0] = (byte) ((iM8266qkFVOXoBRSAaY >> 24) & 255);
                this.f12223lCixm.m8269oBRSAaY()[1] = (byte) ((iM8266qkFVOXoBRSAaY >> 16) & 255);
                this.f12223lCixm.m8269oBRSAaY()[2] = (byte) ((iM8266qkFVOXoBRSAaY >> 8) & 255);
                this.f12223lCixm.m8269oBRSAaY()[3] = (byte) (iM8266qkFVOXoBRSAaY & 255);
                trackOutput.mo11100zyhKqkFVOX(this.f12223lCixm, 4, 2);
                this.f12254ixm += 4;
            }
            this.f12227LdHgwGPDjtfZ = true;
        }
        int iM8266qkFVOXoBRSAaY2 = i + this.f12215DjtfZs.m8266qkFVOXoBRSAaY();
        if (!"V_MPEG4/ISO/AVC".equals(track.f12270EcrQTnpuWeUzy) && !"V_MPEGH/ISO/HEVC".equals(track.f12270EcrQTnpuWeUzy)) {
            if (track.f12291x6428a58a != null) {
                Assertions.m8065qkFVOXoBRSAaY(this.f12215DjtfZs.m8266qkFVOXoBRSAaY() == 0);
                track.f12291x6428a58a.m12196RSAaYb(extractorInput);
            }
            while (true) {
                int i8 = this.f12236x6428a58a;
                if (i8 >= iM8266qkFVOXoBRSAaY2) {
                    break;
                }
                int iM12485YbLdHgw = m12485YbLdHgw(extractorInput, trackOutput, iM8266qkFVOXoBRSAaY2 - i8);
                this.f12236x6428a58a += iM12485YbLdHgw;
                this.f12254ixm += iM12485YbLdHgw;
            }
        } else {
            byte[] bArrM8269oBRSAaY = this.f12249puWeUzyhK.m8269oBRSAaY();
            bArrM8269oBRSAaY[0] = 0;
            bArrM8269oBRSAaY[1] = 0;
            bArrM8269oBRSAaY[2] = 0;
            int i9 = track.f12301YbLdHgwG;
            int i10 = 4 - i9;
            while (this.f12236x6428a58a < iM8266qkFVOXoBRSAaY2) {
                int i11 = this.f12266Cixm;
                if (i11 == 0) {
                    m12471OXoBRS(extractorInput, bArrM8269oBRSAaY, i10, i9);
                    this.f12236x6428a58a += i9;
                    this.f12249puWeUzyhK.m8246x6428a58a(0);
                    this.f12266Cixm = this.f12249puWeUzyhK.m8247OXoBRSAa();
                    this.f12259qkFVOXoBRSAaY.m8246x6428a58a(0);
                    trackOutput.mo11070RSAaYb(this.f12259qkFVOXoBRSAaY, 4);
                    this.f12254ixm += 4;
                } else {
                    int iM12485YbLdHgw2 = m12485YbLdHgw(extractorInput, trackOutput, i11);
                    this.f12236x6428a58a += iM12485YbLdHgw2;
                    this.f12254ixm += iM12485YbLdHgw2;
                    this.f12266Cixm -= iM12485YbLdHgw2;
                }
            }
        }
        if ("A_VORBIS".equals(track.f12270EcrQTnpuWeUzy)) {
            this.f12219fZsNJMl.m8246x6428a58a(0);
            trackOutput.mo11070RSAaYb(this.f12219fZsNJMl, 4);
            this.f12254ixm += 4;
        }
        return m12483ixm();
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final long m12477ZsNJMlCixm(long j) throws ParserException {
        long j2 = this.f12244ixm;
        if (j2 != -9223372036854775807L) {
            return Util.m8361XoBRSAaYbLdH(j, j2, 1000L);
        }
        throw ParserException.m7662zyhKqkFVOX("Can't scale timecode prior to timecodeScale being set.", null);
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public Track m12478sNJMlCixm(int i) throws ParserException {
        m12481qkFVOXoB(i);
        return this.f12234sNJMlCixm;
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final void m12479OXoBRSAa(ExtractorInput extractorInput, byte[] bArr, int i) {
        int length = bArr.length + i;
        if (this.f12241qkFVOXoB.m8226EcrQTnpuWeUzy() < length) {
            this.f12241qkFVOXoB.m8235zyhKq(Arrays.copyOf(bArr, length + i));
        } else {
            System.arraycopy(bArr, 0, this.f12241qkFVOXoB.m8269oBRSAaY(), 0, bArr.length);
        }
        extractorInput.readFully(this.f12241qkFVOXoB.m8269oBRSAaY(), bArr.length, i);
        this.f12241qkFVOXoB.m8246x6428a58a(0);
        this.f12241qkFVOXoB.m8271Cixm(length);
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0291  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public void m12480RSAaYbLdHgwGP(int i, int i2, ExtractorInput extractorInput) throws ParserException {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        long j;
        int i8;
        int i9;
        int i10;
        int i11;
        ExtractorInput extractorInput2 = extractorInput;
        int i12 = 0;
        int i13 = 1;
        if (i != 161 && i != 163) {
            if (i == 165) {
                if (this.f12243Cixm != 2) {
                    return;
                }
                m12484EcrQTnpuWeUz((Track) this.f12245ixm.get(this.f12220xb13f1487), this.f12224zyhKq, extractorInput2, i2);
                return;
            }
            if (i == 16877) {
                m12491hKqkFVOX(m12478sNJMlCixm(i), extractorInput2, i2);
                return;
            }
            if (i == 16981) {
                m12481qkFVOXoB(i);
                byte[] bArr = new byte[i2];
                this.f12234sNJMlCixm.f12278lCixm = bArr;
                extractorInput2.readFully(bArr, 0, i2);
                return;
            }
            if (i == 18402) {
                byte[] bArr2 = new byte[i2];
                extractorInput2.readFully(bArr2, 0, i2);
                m12478sNJMlCixm(i).f12274fZsNJMl = new TrackOutput.CryptoData(1, bArr2, 0, 0);
                return;
            }
            if (i == 21419) {
                Arrays.fill(this.f12251YbLdHgwGPDjtfZsN.m8269oBRSAaY(), (byte) 0);
                extractorInput2.readFully(this.f12251YbLdHgwGPDjtfZsN.m8269oBRSAaY(), 4 - i2, i2);
                this.f12251YbLdHgwGPDjtfZsN.m8246x6428a58a(0);
                this.f12268hKqkFVOX = (int) this.f12251YbLdHgwGPDjtfZsN.m8239XoBRSAaYbLdHgw();
                return;
            }
            if (i == 25506) {
                m12481qkFVOXoB(i);
                byte[] bArr3 = new byte[i2];
                this.f12234sNJMlCixm.f12305YbLdHgwGPDjtfZsN = bArr3;
                extractorInput2.readFully(bArr3, 0, i2);
                return;
            }
            if (i != 30322) {
                throw ParserException.m7662zyhKqkFVOX("Unexpected id: " + i, null);
            }
            m12481qkFVOXoB(i);
            byte[] bArr4 = new byte[i2];
            this.f12234sNJMlCixm.f12289sNJMlCixm = bArr4;
            extractorInput2.readFully(bArr4, 0, i2);
            return;
        }
        int i14 = 8;
        if (this.f12243Cixm == 0) {
            this.f12220xb13f1487 = (int) this.f12213EcrQTnpuWeUzy.m12512RSAaYb(extractorInput2, false, true, 8);
            this.f12263VOXoBRSAaYb = this.f12213EcrQTnpuWeUzy.m12511EcrQTnpuWeUzy();
            this.f12232eUzyhK = -9223372036854775807L;
            this.f12243Cixm = 1;
            this.f12223lCixm.m8251sNJMlCixm(0);
        }
        Track track = (Track) this.f12245ixm.get(this.f12220xb13f1487);
        if (track == null) {
            extractorInput2.mo12091YbLdHgwGPDjtfZsN(i2 - this.f12263VOXoBRSAaYb);
            this.f12243Cixm = 0;
            return;
        }
        track.m12505jtfZsNJMlC();
        if (this.f12243Cixm == 1) {
            m12474zyhKqkFVO(extractorInput2, 3);
            int i15 = (this.f12223lCixm.m8269oBRSAaY()[2] & 6) >> 1;
            if (i15 == 0) {
                this.f12248YbLdHgw = 1;
                int[] iArrM12462DjtfZsNJMl = m12462DjtfZsNJMl(this.f12222OXoBRS, 1);
                this.f12222OXoBRS = iArrM12462DjtfZsNJMl;
                iArrM12462DjtfZsNJMl[0] = (i2 - this.f12263VOXoBRSAaYb) - 3;
            } else {
                m12474zyhKqkFVO(extractorInput2, 4);
                int i16 = (this.f12223lCixm.m8269oBRSAaY()[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) + 1;
                this.f12248YbLdHgw = i16;
                int[] iArrM12462DjtfZsNJMl2 = m12462DjtfZsNJMl(this.f12222OXoBRS, i16);
                this.f12222OXoBRS = iArrM12462DjtfZsNJMl2;
                if (i15 == 2) {
                    int i17 = (i2 - this.f12263VOXoBRSAaYb) - 4;
                    int i18 = this.f12248YbLdHgw;
                    Arrays.fill(iArrM12462DjtfZsNJMl2, 0, i18, i17 / i18);
                } else {
                    if (i15 == 1) {
                        int i19 = 0;
                        int i20 = 0;
                        int i21 = 4;
                        while (true) {
                            i8 = this.f12248YbLdHgw;
                            if (i19 >= i8 - 1) {
                                break;
                            }
                            this.f12222OXoBRS[i19] = 0;
                            while (true) {
                                i9 = i21 + 1;
                                m12474zyhKqkFVO(extractorInput2, i9);
                                int i22 = this.f12223lCixm.m8269oBRSAaY()[i21] & 255;
                                int[] iArr = this.f12222OXoBRS;
                                i10 = iArr[i19] + i22;
                                iArr[i19] = i10;
                                if (i22 != 255) {
                                    break;
                                } else {
                                    i21 = i9;
                                }
                            }
                            i20 += i10;
                            i19++;
                            i21 = i9;
                        }
                        this.f12222OXoBRS[i8 - 1] = ((i2 - this.f12263VOXoBRSAaYb) - i21) - i20;
                    } else {
                        if (i15 != 3) {
                            throw ParserException.m7662zyhKqkFVOX("Unexpected lacing value: " + i15, null);
                        }
                        int i23 = 0;
                        int i24 = 0;
                        int i25 = 4;
                        while (true) {
                            int i26 = this.f12248YbLdHgw;
                            i3 = i13;
                            if (i23 >= i26 - 1) {
                                i4 = i12;
                                this.f12222OXoBRS[i26 - 1] = ((i2 - this.f12263VOXoBRSAaYb) - i25) - i24;
                                break;
                            }
                            this.f12222OXoBRS[i23] = i12;
                            int i27 = i25 + 1;
                            m12474zyhKqkFVO(extractorInput2, i27);
                            if (this.f12223lCixm.m8269oBRSAaY()[i25] == 0) {
                                throw ParserException.m7662zyhKqkFVOX("No valid varint length mask found", null);
                            }
                            int i28 = i12;
                            while (true) {
                                if (i28 >= i14) {
                                    i5 = i12;
                                    i6 = i14;
                                    i7 = i23;
                                    j = 0;
                                    break;
                                }
                                i6 = i14;
                                int i29 = i3 << (7 - i28);
                                i5 = i12;
                                if ((this.f12223lCixm.m8269oBRSAaY()[i25] & i29) != 0) {
                                    i27 += i28;
                                    m12474zyhKqkFVO(extractorInput2, i27);
                                    int i30 = i25 + 1;
                                    j = this.f12223lCixm.m8269oBRSAaY()[i25] & 255 & (~i29);
                                    while (true) {
                                        int i31 = i30;
                                        if (i31 >= i27) {
                                            break;
                                        }
                                        i30 = i31 + 1;
                                        j = (j << i6) | ((long) (this.f12223lCixm.m8269oBRSAaY()[i31] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
                                        i23 = i23;
                                    }
                                    i7 = i23;
                                    if (i7 <= 0) {
                                        break;
                                    }
                                    j -= (1 << ((i28 * 7) + 6)) - 1;
                                    break;
                                }
                                i28++;
                                extractorInput2 = extractorInput;
                                i12 = i5;
                                i14 = i6;
                            }
                            i25 = i27;
                            if (j < -2147483648L || j > 2147483647L) {
                                throw ParserException.m7662zyhKqkFVOX("EBML lacing sample size out of range.", null);
                            }
                            int i32 = (int) j;
                            int[] iArr2 = this.f12222OXoBRS;
                            if (i7 != 0) {
                                i32 += iArr2[i7 - 1];
                            }
                            iArr2[i7] = i32;
                            i24 += i32;
                            i23 = i7 + 1;
                            extractorInput2 = extractorInput;
                            i13 = i3;
                            i12 = i5;
                            i14 = i6;
                        }
                    }
                    this.f12229XoBRSAaYbLdHgw = this.f12265jtfZsNJMlC + m12477ZsNJMlCixm((this.f12223lCixm.m8269oBRSAaY()[i4] << 8) | (this.f12223lCixm.m8269oBRSAaY()[i3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
                    if (track.f12273RSAaYb != 2 || (i == 163 && (this.f12223lCixm.m8269oBRSAaY()[2] & 128) == 128)) {
                        i11 = i3;
                    } else {
                        i11 = i4;
                    }
                    this.f12242sNJMlCixm = i11;
                    this.f12243Cixm = 2;
                    this.f12237OXoBRSAa = i4;
                }
            }
            i4 = 0;
            i3 = 1;
            this.f12229XoBRSAaYbLdHgw = this.f12265jtfZsNJMlC + m12477ZsNJMlCixm((this.f12223lCixm.m8269oBRSAaY()[i4] << 8) | (this.f12223lCixm.m8269oBRSAaY()[i3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
            if (track.f12273RSAaYb != 2) {
                i11 = i3;
            } else {
                i11 = i3;
            }
            this.f12242sNJMlCixm = i11;
            this.f12243Cixm = 2;
            this.f12237OXoBRSAa = i4;
        } else {
            i3 = 1;
        }
        if (i == 163) {
            while (true) {
                int i33 = this.f12237OXoBRSAa;
                if (i33 >= this.f12248YbLdHgw) {
                    this.f12243Cixm = 0;
                    return;
                }
                int iM12476eUzyhK = m12476eUzyhK(extractorInput, track, this.f12222OXoBRS[i33], false);
                Track track2 = track;
                m12489zyhKqkFVOX(track2, this.f12229XoBRSAaYbLdHgw + ((long) ((this.f12237OXoBRSAa * track.f12315oBRSAaY) / 1000)), this.f12242sNJMlCixm, iM12476eUzyhK, 0);
                this.f12237OXoBRSAa++;
                track = track2;
            }
        } else {
            while (true) {
                int i34 = this.f12237OXoBRSAa;
                if (i34 >= this.f12248YbLdHgw) {
                    return;
                }
                int[] iArr3 = this.f12222OXoBRS;
                boolean z = i3;
                iArr3[i34] = m12476eUzyhK(extractorInput, track, iArr3[i34], z);
                this.f12237OXoBRSAa += z ? 1 : 0;
            }
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void m12481qkFVOXoB(int i) throws ParserException {
        if (this.f12234sNJMlCixm != null) {
            return;
        }
        throw ParserException.m7662zyhKqkFVOX("Element " + i + " must be in a TrackEntry", null);
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public void m12482Cixm(int i, long j, long j2) throws ParserException {
        m12464zyhKq();
        if (i == 160) {
            this.f12238YbLdHgwGPDjtfZsN = false;
            this.f12264Cixm = 0L;
            return;
        }
        if (i == 174) {
            this.f12234sNJMlCixm = new Track();
            return;
        }
        if (i == 187) {
            this.f12233ZsNJMlCixm = false;
            return;
        }
        if (i == 19899) {
            this.f12268hKqkFVOX = -1;
            this.f12246EcrQTnpuWeUz = -1L;
            return;
        }
        if (i == 20533) {
            m12478sNJMlCixm(i).f12303puWeUzyhK = true;
            return;
        }
        if (i == 21968) {
            m12478sNJMlCixm(i).f12321hKqkFVOX = true;
            return;
        }
        if (i == 408125543) {
            long j3 = this.f12235DjtfZsNJMl;
            if (j3 != -1 && j3 != j) {
                throw ParserException.m7662zyhKqkFVOX("Multiple Segment elements not supported", null);
            }
            this.f12235DjtfZsNJMl = j;
            this.f12260OXoBRSAaYbL = j2;
            return;
        }
        if (i == 475249515) {
            this.f12230zyhKqkFVO = new LongArray();
            this.f12216lCixm = new LongArray();
        } else if (i == 524531317 && !this.f12256AaYbLdHgwGPDjtfZ) {
            if (this.f12217RSAaYb && this.f12228RSAaY != -1) {
                this.f12226VOXoBRSAa = true;
            } else {
                this.f12253MlCixm.mo9269lCixm(new SeekMap.Unseekable(this.f12258xm));
                this.f12256AaYbLdHgwGPDjtfZ = true;
            }
        }
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final int m12483ixm() {
        int i = this.f12254ixm;
        m12469lCixm();
        return i;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final void mo10894ixm() {
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public void m12484EcrQTnpuWeUz(Track track, int i, ExtractorInput extractorInput, int i2) {
        if (i != 4 || !"V_VP9".equals(track.f12270EcrQTnpuWeUzy)) {
            extractorInput.mo12091YbLdHgwGPDjtfZsN(i2);
        } else {
            this.f12221EcrQTnpuWeU.m8251sNJMlCixm(i2);
            extractorInput.readFully(this.f12221EcrQTnpuWeU.m8269oBRSAaY(), 0, i2);
        }
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final int m12485YbLdHgw(ExtractorInput extractorInput, TrackOutput trackOutput, int i) {
        int iM8258zyhKqkFVOX = this.f12215DjtfZs.m8258zyhKqkFVOX();
        if (iM8258zyhKqkFVOX <= 0) {
            return trackOutput.mo11067EcrQTnpuWeUzy(extractorInput, i, false);
        }
        int iMin = Math.min(i, iM8258zyhKqkFVOX);
        trackOutput.mo11070RSAaYb(this.f12215DjtfZs, iMin);
        return iMin;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public final void mo10895puWeUzyhK(ExtractorOutput extractorOutput) {
        this.f12253MlCixm = extractorOutput;
        if (this.f12262oBRSAaY) {
            extractorOutput = new SubtitleTranscodingExtractorOutput(extractorOutput, this.f12257jtfZsNJMlC);
        }
        this.f12253MlCixm = extractorOutput;
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
    public void mo10896zyhKqkFVOX(long j, long j2) {
        this.f12265jtfZsNJMlC = -9223372036854775807L;
        this.f12243Cixm = 0;
        this.f12250zyhKqkFVOX.reset();
        this.f12213EcrQTnpuWeUzy.m12513oBRSAaY();
        m12469lCixm();
        for (int i = 0; i < this.f12245ixm.size(); i++) {
            ((Track) this.f12245ixm.valueAt(i)).m12504zyhKq();
        }
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public boolean m12486LdHgwGPDjtfZsNJM(int i) {
        return i == 357149030 || i == 524531317 || i == 475249515 || i == 374648427;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public int m12487AaYbLdHgwGPDjtfZ(int i) {
        switch (i) {
            case MRAID_JS_WRITE_FAILED_VALUE:
            case PRIVACY_URL_ERROR_VALUE:
            case 155:
            case 159:
            case 176:
            case 179:
            case 186:
            case AD_RESPONSE_EMPTY_VALUE:
            case 231:
            case 238:
            case 241:
            case 251:
            case 16871:
            case 16980:
            case 17029:
            case 17143:
            case 18401:
            case 18408:
            case 20529:
            case 20530:
            case 21420:
            case 21432:
            case 21680:
            case 21682:
            case 21690:
            case 21930:
            case 21938:
            case 21945:
            case 21946:
            case 21947:
            case 21948:
            case 21949:
            case 21998:
            case 22186:
            case 22203:
            case 25188:
            case 30114:
            case 30321:
            case 2352003:
            case 2807729:
                return 2;
            case STORE_REGION_CODE_ERROR_VALUE:
            case 17026:
            case 21358:
            case 2274716:
                return 3;
            case 160:
            case 166:
            case 174:
            case 183:
            case 187:
            case AD_LOAD_FAIL_EMPTY_BID_PAYLOAD_VALUE:
            case AD_LOAD_FAIL_PLACEMENT_ID_MISMATCH_VALUE:
            case 16868:
            case 18407:
            case 19899:
            case 20532:
            case 20533:
            case 21936:
            case 21968:
            case 25152:
            case 28032:
            case 30113:
            case 30320:
            case 290298740:
            case 357149030:
            case 374648427:
            case 408125543:
            case 440786851:
            case 475249515:
            case 524531317:
                return 1;
            case 161:
            case 163:
            case 165:
            case 16877:
            case 16981:
            case 18402:
            case 21419:
            case 25506:
            case 30322:
                return 4;
            case 181:
            case 17545:
            case 21969:
            case 21970:
            case 21971:
            case 21972:
            case 21973:
            case 21974:
            case 21975:
            case 21976:
            case 21977:
            case 21978:
            case 30323:
            case 30324:
            case 30325:
                return 5;
            default:
                return 0;
        }
    }

    @Override // androidx.media3.extractor.Extractor
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public final boolean mo10897qkFVOXoBRSAaY(ExtractorInput extractorInput) {
        return new Sniffer().m12507EcrQTnpuWeUzy(extractorInput);
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public void m12488OXoBRSAaYbL(int i) throws ParserException {
        m12464zyhKq();
        if (i == 160) {
            if (this.f12243Cixm != 2) {
                return;
            }
            Track track = (Track) this.f12245ixm.get(this.f12220xb13f1487);
            track.m12505jtfZsNJMlC();
            if (this.f12264Cixm > 0 && "A_OPUS".equals(track.f12270EcrQTnpuWeUzy)) {
                this.f12221EcrQTnpuWeU.m8235zyhKq(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(this.f12264Cixm).array());
            }
            int i2 = 0;
            for (int i3 = 0; i3 < this.f12248YbLdHgw; i3++) {
                i2 += this.f12222OXoBRS[i3];
            }
            int i4 = 0;
            while (i4 < this.f12248YbLdHgw) {
                long j = this.f12229XoBRSAaYbLdHgw + ((long) ((track.f12315oBRSAaY * i4) / 1000));
                int i5 = this.f12242sNJMlCixm;
                if (i4 == 0 && !this.f12238YbLdHgwGPDjtfZsN) {
                    i5 |= 1;
                }
                int i6 = this.f12222OXoBRS[i4];
                int i7 = i2 - i6;
                m12489zyhKqkFVOX(track, j, i5, i6, i7);
                i4++;
                i2 = i7;
            }
            this.f12243Cixm = 0;
            return;
        }
        if (i == 174) {
            Track track2 = (Track) Assertions.m8060lCixm(this.f12234sNJMlCixm);
            String str = track2.f12270EcrQTnpuWeUzy;
            if (str == null) {
                throw ParserException.m7662zyhKqkFVOX("CodecId is missing in TrackEntry element", null);
            }
            if (m12461RSAaY(str)) {
                track2.m12501lCixm(this.f12253MlCixm, track2.f12299ixm);
                this.f12245ixm.put(track2.f12299ixm, track2);
            }
            this.f12234sNJMlCixm = null;
            return;
        }
        if (i == 19899) {
            int i8 = this.f12268hKqkFVOX;
            if (i8 != -1) {
                long j2 = this.f12246EcrQTnpuWeUz;
                if (j2 != -1) {
                    if (i8 == 475249515) {
                        this.f12228RSAaY = j2;
                        return;
                    }
                    return;
                }
            }
            throw ParserException.m7662zyhKqkFVOX("Mandatory element SeekID or SeekPosition not found", null);
        }
        if (i == 25152) {
            m12481qkFVOXoB(i);
            Track track3 = this.f12234sNJMlCixm;
            if (track3.f12303puWeUzyhK) {
                if (track3.f12274fZsNJMl == null) {
                    throw ParserException.m7662zyhKqkFVOX("Encrypted Track found but ContentEncKeyID was not found", null);
                }
                track3.f12271DjtfZs = new DrmInitData(new DrmInitData.SchemeData(C.f7162zyhKqkFVOX, "video/webm", this.f12234sNJMlCixm.f12274fZsNJMl.f11888EcrQTnpuWeUzy));
                return;
            }
            return;
        }
        if (i == 28032) {
            m12481qkFVOXoB(i);
            Track track4 = this.f12234sNJMlCixm;
            if (track4.f12303puWeUzyhK && track4.f12278lCixm != null) {
                throw ParserException.m7662zyhKqkFVOX("Combining encryption and compression is not supported", null);
            }
            return;
        }
        if (i == 357149030) {
            if (this.f12244ixm == -9223372036854775807L) {
                this.f12244ixm = 1000000L;
            }
            long j3 = this.f12231lCixm;
            if (j3 != -9223372036854775807L) {
                this.f12258xm = m12477ZsNJMlCixm(j3);
                return;
            }
            return;
        }
        if (i == 374648427) {
            if (this.f12245ixm.size() == 0) {
                throw ParserException.m7662zyhKqkFVOX("No valid tracks were found", null);
            }
            this.f12253MlCixm.mo9270RSAaYbLdHgwGP();
        } else {
            if (i != 475249515) {
                return;
            }
            if (!this.f12256AaYbLdHgwGPDjtfZ) {
                this.f12253MlCixm.mo9269lCixm(m12470EcrQTnpuWeU(this.f12230zyhKqkFVO, this.f12216lCixm));
                this.f12256AaYbLdHgwGPDjtfZ = true;
            }
            this.f12230zyhKqkFVO = null;
            this.f12216lCixm = null;
        }
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final void m12489zyhKqkFVOX(Track track, long j, int i, int i2, int i3) {
        int iM8266qkFVOXoBRSAaY;
        TrueHdSampleRechunker trueHdSampleRechunker = track.f12291x6428a58a;
        if (trueHdSampleRechunker != null) {
            trueHdSampleRechunker.m12197ixm(track.f12320tfZsNJMlCixm, j, i, i2, i3, track.f12274fZsNJMl);
        } else {
            if ("S_TEXT/UTF8".equals(track.f12270EcrQTnpuWeUzy) || "S_TEXT/ASS".equals(track.f12270EcrQTnpuWeUzy) || "S_TEXT/WEBVTT".equals(track.f12270EcrQTnpuWeUzy)) {
                if (this.f12248YbLdHgw > 1) {
                    Log.m8166puWeUzyhK("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else {
                    long j2 = this.f12232eUzyhK;
                    if (j2 == -9223372036854775807L) {
                        Log.m8166puWeUzyhK("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                    } else {
                        m12460EcrQTnpuWeU(track.f12270EcrQTnpuWeUzy, j2, this.f12241qkFVOXoB.m8269oBRSAaY());
                        for (int iM8264jtfZsNJMlC = this.f12241qkFVOXoB.m8264jtfZsNJMlC(); iM8264jtfZsNJMlC < this.f12241qkFVOXoB.m8266qkFVOXoBRSAaY(); iM8264jtfZsNJMlC++) {
                            if (this.f12241qkFVOXoB.m8269oBRSAaY()[iM8264jtfZsNJMlC] == 0) {
                                this.f12241qkFVOXoB.m8271Cixm(iM8264jtfZsNJMlC);
                                break;
                            }
                        }
                        TrackOutput trackOutput = track.f12320tfZsNJMlCixm;
                        ParsableByteArray parsableByteArray = this.f12241qkFVOXoB;
                        trackOutput.mo11070RSAaYb(parsableByteArray, parsableByteArray.m8266qkFVOXoBRSAaY());
                        iM8266qkFVOXoBRSAaY = i2 + this.f12241qkFVOXoB.m8266qkFVOXoBRSAaY();
                    }
                }
                iM8266qkFVOXoBRSAaY = i2;
            } else {
                iM8266qkFVOXoBRSAaY = i2;
            }
            if ((i & 268435456) != 0) {
                if (this.f12248YbLdHgw > 1) {
                    this.f12221EcrQTnpuWeU.m8251sNJMlCixm(0);
                } else {
                    int iM8266qkFVOXoBRSAaY2 = this.f12221EcrQTnpuWeU.m8266qkFVOXoBRSAaY();
                    track.f12320tfZsNJMlCixm.mo11100zyhKqkFVOX(this.f12221EcrQTnpuWeU, iM8266qkFVOXoBRSAaY2, 2);
                    iM8266qkFVOXoBRSAaY += iM8266qkFVOXoBRSAaY2;
                }
            }
            track.f12320tfZsNJMlCixm.mo9274jtfZsNJMlC(j, i, iM8266qkFVOXoBRSAaY, i3, track.f12274fZsNJMl);
        }
        this.f12225EcrQTnpuWeU = true;
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final boolean m12490jtfZsNJMlC(PositionHolder positionHolder, long j) {
        if (this.f12226VOXoBRSAa) {
            this.f12252LdHgwGPDjtfZsNJM = j;
            positionHolder.f11871zyhKqkFVOX = this.f12228RSAaY;
            this.f12226VOXoBRSAa = false;
            return true;
        }
        if (this.f12256AaYbLdHgwGPDjtfZ) {
            long j2 = this.f12252LdHgwGPDjtfZsNJM;
            if (j2 != -1) {
                positionHolder.f11871zyhKqkFVOX = j2;
                this.f12252LdHgwGPDjtfZsNJM = -1L;
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public void m12491hKqkFVOX(Track track, ExtractorInput extractorInput, int i) {
        if (track.f12312qkFVOXoBRSAaY != 1685485123 && track.f12312qkFVOXoBRSAaY != 1685480259) {
            extractorInput.mo12091YbLdHgwGPDjtfZsN(i);
            return;
        }
        byte[] bArr = new byte[i];
        track.f12275xb13f1487 = bArr;
        extractorInput.readFully(bArr, 0, i);
    }

    public MatroskaExtractor(SubtitleParser.Factory factory, int i) {
        this(new DefaultEbmlReader(), i, factory);
    }

    public MatroskaExtractor(EbmlReader ebmlReader, int i, SubtitleParser.Factory factory) {
        this.f12235DjtfZsNJMl = -1L;
        this.f12244ixm = -9223372036854775807L;
        this.f12231lCixm = -9223372036854775807L;
        this.f12258xm = -9223372036854775807L;
        this.f12228RSAaY = -1L;
        this.f12252LdHgwGPDjtfZsNJM = -1L;
        this.f12265jtfZsNJMlC = -9223372036854775807L;
        this.f12250zyhKqkFVOX = ebmlReader;
        ebmlReader.mo12444EcrQTnpuWeUzy(new InnerEbmlProcessor());
        this.f12257jtfZsNJMlC = factory;
        this.f12217RSAaYb = (i & 1) == 0;
        this.f12262oBRSAaY = (i & 2) == 0;
        this.f12213EcrQTnpuWeUzy = new VarintReader();
        this.f12245ixm = new SparseArray();
        this.f12223lCixm = new ParsableByteArray(4);
        this.f12219fZsNJMl = new ParsableByteArray(ByteBuffer.allocate(4).putInt(-1).array());
        this.f12251YbLdHgwGPDjtfZsN = new ParsableByteArray(4);
        this.f12259qkFVOXoBRSAaY = new ParsableByteArray(NalUnitUtil.f8259zyhKqkFVOX);
        this.f12249puWeUzyhK = new ParsableByteArray(4);
        this.f12215DjtfZs = new ParsableByteArray();
        this.f12241qkFVOXoB = new ParsableByteArray();
        this.f12255zyhKq = new ParsableByteArray(8);
        this.f12239RSAaYbLdHgwGP = new ParsableByteArray();
        this.f12221EcrQTnpuWeU = new ParsableByteArray();
        this.f12222OXoBRS = new int[1];
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public static boolean m12461RSAaY(String str) {
        str.getClass();
        byte b = -1;
        switch (str.hashCode()) {
            case -2095576542:
                if (str.equals("V_MPEG4/ISO/AP")) {
                    b = 0;
                }
                break;
            case -2095575984:
                if (str.equals("V_MPEG4/ISO/SP")) {
                    b = 1;
                }
                break;
            case -1985379776:
                if (str.equals("A_MS/ACM")) {
                    b = 2;
                }
                break;
            case -1784763192:
                if (str.equals("A_TRUEHD")) {
                    b = 3;
                }
                break;
            case -1730367663:
                if (str.equals("A_VORBIS")) {
                    b = 4;
                }
                break;
            case -1482641358:
                if (str.equals("A_MPEG/L2")) {
                    b = 5;
                }
                break;
            case -1482641357:
                if (str.equals("A_MPEG/L3")) {
                    b = 6;
                }
                break;
            case -1373388978:
                if (str.equals("V_MS/VFW/FOURCC")) {
                    b = 7;
                }
                break;
            case -933872740:
                if (str.equals("S_DVBSUB")) {
                    b = 8;
                }
                break;
            case -538363189:
                if (str.equals("V_MPEG4/ISO/ASP")) {
                    b = 9;
                }
                break;
            case -538363109:
                if (str.equals("V_MPEG4/ISO/AVC")) {
                    b = 10;
                }
                break;
            case -425012669:
                if (str.equals("S_VOBSUB")) {
                    b = 11;
                }
                break;
            case -356037306:
                if (str.equals("A_DTS/LOSSLESS")) {
                    b = 12;
                }
                break;
            case 62923557:
                if (str.equals("A_AAC")) {
                    b = 13;
                }
                break;
            case 62923603:
                if (str.equals("A_AC3")) {
                    b = 14;
                }
                break;
            case 62927045:
                if (str.equals("A_DTS")) {
                    b = 15;
                }
                break;
            case 82318131:
                if (str.equals("V_AV1")) {
                    b = 16;
                }
                break;
            case 82338133:
                if (str.equals("V_VP8")) {
                    b = 17;
                }
                break;
            case 82338134:
                if (str.equals("V_VP9")) {
                    b = 18;
                }
                break;
            case 99146302:
                if (str.equals("S_HDMV/PGS")) {
                    b = 19;
                }
                break;
            case 444813526:
                if (str.equals("V_THEORA")) {
                    b = 20;
                }
                break;
            case 542569478:
                if (str.equals("A_DTS/EXPRESS")) {
                    b = 21;
                }
                break;
            case 635596514:
                if (str.equals(xBrkh.jjOZWZfRIYImg)) {
                    b = 22;
                }
                break;
            case 725948237:
                if (str.equals("A_PCM/INT/BIG")) {
                    b = 23;
                }
                break;
            case 725957860:
                if (str.equals("A_PCM/INT/LIT")) {
                    b = 24;
                }
                break;
            case 738597099:
                if (str.equals("S_TEXT/ASS")) {
                    b = 25;
                }
                break;
            case 855502857:
                if (str.equals("V_MPEGH/ISO/HEVC")) {
                    b = 26;
                }
                break;
            case 1045209816:
                if (str.equals("S_TEXT/WEBVTT")) {
                    b = 27;
                }
                break;
            case 1422270023:
                if (str.equals("S_TEXT/UTF8")) {
                    b = 28;
                }
                break;
            case 1809237540:
                if (str.equals("V_MPEG2")) {
                    b = 29;
                }
                break;
            case 1950749482:
                if (str.equals(WjRk.NPu)) {
                    b = 30;
                }
                break;
            case 1950789798:
                if (str.equals("A_FLAC")) {
                    b = 31;
                }
                break;
            case 1951062397:
                if (str.equals("A_OPUS")) {
                    b = 32;
                }
                break;
        }
        switch (b) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
                return true;
            default:
                return false;
        }
    }
}
