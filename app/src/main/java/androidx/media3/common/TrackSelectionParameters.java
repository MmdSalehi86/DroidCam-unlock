package androidx.media3.common;

import android.content.Context;
import android.graphics.Point;
import android.os.Looper;
import android.view.accessibility.CaptioningManager;
import androidx.media3.common.util.Util;
import com.dev47apps.obsdroidcam.AbstractC1801Cixm;
import com.dev47apps.obsdroidcam.AbstractC1985TnpuWeUzyhK;
import com.dev47apps.obsdroidcam.TnpuWeUzyhK;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class TrackSelectionParameters {

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public static final String f7848vIEcrQTnpuWeU;

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public static final String f7849RSAaYbLdHg;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public static final String f7850lCixm;

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public static final String f7851;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public static final String f7852xb13f1487;

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public static final String f7853Cixm;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public static final String f7854OXoBRS;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public static final String f7855zyhKq;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public static final String f7856EcrQTnpuWeU;

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public static final String f7857LdHgwGPDjtfZ;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public static final String f7858XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public static final String f7859zyhKqkFVO;

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public static final String f7860kFVOXoBRSAaY;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public static final String f7861eUzyhK;

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public static final String f7862SAaYbLdH;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public static final String f7863ZsNJMlCixm;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public static final String f7864x6428a58a;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public static final String f7865OXoBRSAa;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public static final String f7866YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public static final String f7867Cixm;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public static final String f7868sNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public static final String f7869Cixm;

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public static final String f7870YbLdHgwG;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public static final String f7871YbLdHgw;

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public static final String f7872zyhK;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public static final TrackSelectionParameters f7873LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public static final String f7874MlCixm;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public static final String f7875ixm;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public static final String f7876VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public static final String f7877Cixm;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public static final TrackSelectionParameters f7878jtfZsNJMlC;

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public static final String f7879Cixm;

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public static final String f7880tfZsNJMlCixm;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final int f7881EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final TnpuWeUzyhK f7882DjtfZs;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final int f7883RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final int f7884fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final int f7885EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final int f7886lCixm;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final AbstractC1985TnpuWeUzyhK f7887VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final AbstractC1801Cixm f7888RSAaY;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final int f7889lCixm;

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final boolean f7890sNJMlCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final AudioOffloadPreferences f7891DjtfZsNJMl;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final int f7892RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final int f7893qkFVOXoB;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final TnpuWeUzyhK f7894ixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final int f7895ixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final boolean f7896EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final int f7897puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final int f7898zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final boolean f7899YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final TnpuWeUzyhK f7900zyhKq;

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final boolean f7901AaYbLdHgwGPDjtfZ;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final int f7902jtfZsNJMlC;

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final int f7903xm;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final int f7904qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final TnpuWeUzyhK f7905OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final int f7906zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final int f7907oBRSAaY;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final boolean f7908hKqkFVOX;

    public static final class AudioOffloadPreferences {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final boolean f7913EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final boolean f7914ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int f7915zyhKqkFVOX;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public static final AudioOffloadPreferences f7909RSAaYb = new Builder().m7887RSAaYb();

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public static final String f7912oBRSAaY = Util.m8424oBRSAaYbLdHgwGPD(1);

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public static final String f7910jtfZsNJMlC = Util.m8424oBRSAaYbLdHgwGPD(2);

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public static final String f7911qkFVOXoBRSAaY = Util.m8424oBRSAaYbLdHgwGPD(3);

        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface AudioOffloadMode {
        }

        public static final class Builder {

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public int f7918zyhKqkFVOX = 0;

            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public boolean f7916EcrQTnpuWeUzy = false;

            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
            public boolean f7917ixm = false;

            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
            public AudioOffloadPreferences m7887RSAaYb() {
                return new AudioOffloadPreferences(this);
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && AudioOffloadPreferences.class == obj.getClass()) {
                AudioOffloadPreferences audioOffloadPreferences = (AudioOffloadPreferences) obj;
                if (this.f7915zyhKqkFVOX == audioOffloadPreferences.f7915zyhKqkFVOX && this.f7913EcrQTnpuWeUzy == audioOffloadPreferences.f7913EcrQTnpuWeUzy && this.f7914ixm == audioOffloadPreferences.f7914ixm) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return ((((this.f7915zyhKqkFVOX + 31) * 31) + (this.f7913EcrQTnpuWeUzy ? 1 : 0)) * 31) + (this.f7914ixm ? 1 : 0);
        }

        public AudioOffloadPreferences(Builder builder) {
            this.f7915zyhKqkFVOX = builder.f7918zyhKqkFVOX;
            this.f7913EcrQTnpuWeUzy = builder.f7916EcrQTnpuWeUzy;
            this.f7914ixm = builder.f7917ixm;
        }
    }

    static {
        TrackSelectionParameters trackSelectionParametersMo7921LdHgwGPDjtfZsNJM = new Builder().mo7921LdHgwGPDjtfZsNJM();
        f7873LdHgwGPDjtfZsNJM = trackSelectionParametersMo7921LdHgwGPDjtfZsNJM;
        f7878jtfZsNJMlC = trackSelectionParametersMo7921LdHgwGPDjtfZsNJM;
        f7859zyhKqkFVO = Util.m8424oBRSAaYbLdHgwGPD(1);
        f7850lCixm = Util.m8424oBRSAaYbLdHgwGPD(2);
        f7863ZsNJMlCixm = Util.m8424oBRSAaYbLdHgwGPD(3);
        f7856EcrQTnpuWeU = Util.m8424oBRSAaYbLdHgwGPD(4);
        f7869Cixm = Util.m8424oBRSAaYbLdHgwGPD(5);
        f7858XoBRSAaYbLdHgw = Util.m8424oBRSAaYbLdHgwGPD(6);
        f7861eUzyhK = Util.m8424oBRSAaYbLdHgwGPD(7);
        f7865OXoBRSAa = Util.m8424oBRSAaYbLdHgwGPD(8);
        f7871YbLdHgw = Util.m8424oBRSAaYbLdHgwGPD(9);
        f7854OXoBRS = Util.m8424oBRSAaYbLdHgwGPD(10);
        f7852xb13f1487 = Util.m8424oBRSAaYbLdHgwGPD(11);
        f7876VOXoBRSAaYb = Util.m8424oBRSAaYbLdHgwGPD(12);
        f7868sNJMlCixm = Util.m8424oBRSAaYbLdHgwGPD(13);
        f7855zyhKq = Util.m8424oBRSAaYbLdHgwGPD(14);
        f7866YbLdHgwGPDjtfZsN = Util.m8424oBRSAaYbLdHgwGPD(15);
        f7877Cixm = Util.m8424oBRSAaYbLdHgwGPD(16);
        f7864x6428a58a = Util.m8424oBRSAaYbLdHgwGPD(17);
        f7875ixm = Util.m8424oBRSAaYbLdHgwGPD(18);
        f7879Cixm = Util.m8424oBRSAaYbLdHgwGPD(19);
        f7857LdHgwGPDjtfZ = Util.m8424oBRSAaYbLdHgwGPD(20);
        f7880tfZsNJMlCixm = Util.m8424oBRSAaYbLdHgwGPD(21);
        f7870YbLdHgwG = Util.m8424oBRSAaYbLdHgwGPD(22);
        f7848vIEcrQTnpuWeU = Util.m8424oBRSAaYbLdHgwGPD(23);
        f7851 = Util.m8424oBRSAaYbLdHgwGPD(24);
        f7867Cixm = Util.m8424oBRSAaYbLdHgwGPD(25);
        f7874MlCixm = Util.m8424oBRSAaYbLdHgwGPD(26);
        f7862SAaYbLdH = Util.m8424oBRSAaYbLdHgwGPD(27);
        f7872zyhK = Util.m8424oBRSAaYbLdHgwGPD(28);
        f7853Cixm = Util.m8424oBRSAaYbLdHgwGPD(29);
        f7849RSAaYbLdHg = Util.m8424oBRSAaYbLdHgwGPD(30);
        f7860kFVOXoBRSAaY = Util.m8424oBRSAaYbLdHgwGPD(31);
    }

    public TrackSelectionParameters(Builder builder) {
        this.f7898zyhKqkFVOX = builder.f7936zyhKqkFVOX;
        this.f7881EcrQTnpuWeUzy = builder.f7919EcrQTnpuWeUzy;
        this.f7895ixm = builder.f7933ixm;
        this.f7883RSAaYb = builder.f7921RSAaYb;
        this.f7907oBRSAaY = builder.f7945oBRSAaY;
        this.f7902jtfZsNJMlC = builder.f7940jtfZsNJMlC;
        this.f7904qkFVOXoBRSAaY = builder.f7942qkFVOXoBRSAaY;
        this.f7897puWeUzyhK = builder.f7935puWeUzyhK;
        this.f7886lCixm = builder.f7924lCixm;
        this.f7884fZsNJMl = builder.f7922fZsNJMl;
        this.f7899YbLdHgwGPDjtfZsN = builder.f7937YbLdHgwGPDjtfZsN;
        this.f7882DjtfZs = builder.f7920DjtfZs;
        this.f7893qkFVOXoB = builder.f7931qkFVOXoB;
        this.f7900zyhKq = builder.f7938zyhKq;
        this.f7892RSAaYbLdHgwGP = builder.f7930RSAaYbLdHgwGP;
        this.f7885EcrQTnpuWeU = builder.f7923EcrQTnpuWeU;
        this.f7906zyhKqkFVOX = builder.f7944zyhKqkFVOX;
        this.f7905OXoBRSAaYbL = builder.f7943OXoBRSAaYbL;
        this.f7891DjtfZsNJMl = builder.f7929DjtfZsNJMl;
        this.f7894ixm = builder.f7932ixm;
        this.f7889lCixm = builder.f7927lCixm;
        this.f7903xm = builder.f7941xm;
        this.f7890sNJMlCixm = builder.f7928sNJMlCixm;
        this.f7901AaYbLdHgwGPDjtfZ = builder.f7939AaYbLdHgwGPDjtfZ;
        this.f7908hKqkFVOX = builder.f7946hKqkFVOX;
        this.f7896EcrQTnpuWeUz = builder.f7934EcrQTnpuWeUz;
        this.f7887VOXoBRSAa = AbstractC1985TnpuWeUzyhK.m24369ixm(builder.f7925VOXoBRSAa);
        this.f7888RSAaY = AbstractC1801Cixm.m23598OXoBRSAaYbL(builder.f7926RSAaY);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            TrackSelectionParameters trackSelectionParameters = (TrackSelectionParameters) obj;
            if (this.f7898zyhKqkFVOX == trackSelectionParameters.f7898zyhKqkFVOX && this.f7881EcrQTnpuWeUzy == trackSelectionParameters.f7881EcrQTnpuWeUzy && this.f7895ixm == trackSelectionParameters.f7895ixm && this.f7883RSAaYb == trackSelectionParameters.f7883RSAaYb && this.f7907oBRSAaY == trackSelectionParameters.f7907oBRSAaY && this.f7902jtfZsNJMlC == trackSelectionParameters.f7902jtfZsNJMlC && this.f7904qkFVOXoBRSAaY == trackSelectionParameters.f7904qkFVOXoBRSAaY && this.f7897puWeUzyhK == trackSelectionParameters.f7897puWeUzyhK && this.f7899YbLdHgwGPDjtfZsN == trackSelectionParameters.f7899YbLdHgwGPDjtfZsN && this.f7886lCixm == trackSelectionParameters.f7886lCixm && this.f7884fZsNJMl == trackSelectionParameters.f7884fZsNJMl && this.f7882DjtfZs.equals(trackSelectionParameters.f7882DjtfZs) && this.f7893qkFVOXoB == trackSelectionParameters.f7893qkFVOXoB && this.f7900zyhKq.equals(trackSelectionParameters.f7900zyhKq) && this.f7892RSAaYbLdHgwGP == trackSelectionParameters.f7892RSAaYbLdHgwGP && this.f7885EcrQTnpuWeU == trackSelectionParameters.f7885EcrQTnpuWeU && this.f7906zyhKqkFVOX == trackSelectionParameters.f7906zyhKqkFVOX && this.f7905OXoBRSAaYbL.equals(trackSelectionParameters.f7905OXoBRSAaYbL) && this.f7891DjtfZsNJMl.equals(trackSelectionParameters.f7891DjtfZsNJMl) && this.f7894ixm.equals(trackSelectionParameters.f7894ixm) && this.f7889lCixm == trackSelectionParameters.f7889lCixm && this.f7903xm == trackSelectionParameters.f7903xm && this.f7890sNJMlCixm == trackSelectionParameters.f7890sNJMlCixm && this.f7901AaYbLdHgwGPDjtfZ == trackSelectionParameters.f7901AaYbLdHgwGPDjtfZ && this.f7908hKqkFVOX == trackSelectionParameters.f7908hKqkFVOX && this.f7896EcrQTnpuWeUz == trackSelectionParameters.f7896EcrQTnpuWeUz && this.f7887VOXoBRSAa.equals(trackSelectionParameters.f7887VOXoBRSAa) && this.f7888RSAaY.equals(trackSelectionParameters.f7888RSAaY)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((((((((((((((((((((((((((((((((((((((((((((((((((this.f7898zyhKqkFVOX + 31) * 31) + this.f7881EcrQTnpuWeUzy) * 31) + this.f7895ixm) * 31) + this.f7883RSAaYb) * 31) + this.f7907oBRSAaY) * 31) + this.f7902jtfZsNJMlC) * 31) + this.f7904qkFVOXoBRSAaY) * 31) + this.f7897puWeUzyhK) * 31) + (this.f7899YbLdHgwGPDjtfZsN ? 1 : 0)) * 31) + this.f7886lCixm) * 31) + this.f7884fZsNJMl) * 31) + this.f7882DjtfZs.hashCode()) * 31) + this.f7893qkFVOXoB) * 31) + this.f7900zyhKq.hashCode()) * 31) + this.f7892RSAaYbLdHgwGP) * 31) + this.f7885EcrQTnpuWeU) * 31) + this.f7906zyhKqkFVOX) * 31) + this.f7905OXoBRSAaYbL.hashCode()) * 31) + this.f7891DjtfZsNJMl.hashCode()) * 31) + this.f7894ixm.hashCode()) * 31) + this.f7889lCixm) * 31) + this.f7903xm) * 31) + (this.f7890sNJMlCixm ? 1 : 0)) * 31) + (this.f7901AaYbLdHgwGPDjtfZ ? 1 : 0)) * 31) + (this.f7908hKqkFVOX ? 1 : 0)) * 31) + (this.f7896EcrQTnpuWeUz ? 1 : 0)) * 31) + this.f7887VOXoBRSAa.hashCode()) * 31) + this.f7888RSAaY.hashCode();
    }

    public static class Builder {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f7919EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public TnpuWeUzyhK f7920DjtfZs;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f7921RSAaYb;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public int f7922fZsNJMl;

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public int f7923EcrQTnpuWeU;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public int f7924lCixm;

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public HashMap f7925VOXoBRSAa;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public HashSet f7926RSAaY;

        /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
        public int f7927lCixm;

        /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
        public boolean f7928sNJMlCixm;

        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
        public AudioOffloadPreferences f7929DjtfZsNJMl;

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public int f7930RSAaYbLdHgwGP;

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public int f7931qkFVOXoB;

        /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
        public TnpuWeUzyhK f7932ixm;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int f7933ixm;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public boolean f7934EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public int f7935puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int f7936zyhKqkFVOX;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public boolean f7937YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public TnpuWeUzyhK f7938zyhKq;

        /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
        public boolean f7939AaYbLdHgwGPDjtfZ;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public int f7940jtfZsNJMlC;

        /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
        public int f7941xm;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public int f7942qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public TnpuWeUzyhK f7943OXoBRSAaYbL;

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public int f7944zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f7945oBRSAaY;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public boolean f7946hKqkFVOX;

        @Deprecated
        public Builder() {
            this.f7936zyhKqkFVOX = Integer.MAX_VALUE;
            this.f7919EcrQTnpuWeUzy = Integer.MAX_VALUE;
            this.f7933ixm = Integer.MAX_VALUE;
            this.f7921RSAaYb = Integer.MAX_VALUE;
            this.f7924lCixm = Integer.MAX_VALUE;
            this.f7922fZsNJMl = Integer.MAX_VALUE;
            this.f7937YbLdHgwGPDjtfZsN = true;
            this.f7920DjtfZs = TnpuWeUzyhK.m22168AaYbLdHgwGPDjtfZ();
            this.f7931qkFVOXoB = 0;
            this.f7938zyhKq = TnpuWeUzyhK.m22168AaYbLdHgwGPDjtfZ();
            this.f7930RSAaYbLdHgwGP = 0;
            this.f7923EcrQTnpuWeU = Integer.MAX_VALUE;
            this.f7944zyhKqkFVOX = Integer.MAX_VALUE;
            this.f7943OXoBRSAaYbL = TnpuWeUzyhK.m22168AaYbLdHgwGPDjtfZ();
            this.f7929DjtfZsNJMl = AudioOffloadPreferences.f7909RSAaYb;
            this.f7932ixm = TnpuWeUzyhK.m22168AaYbLdHgwGPDjtfZ();
            this.f7927lCixm = 0;
            this.f7941xm = 0;
            this.f7928sNJMlCixm = false;
            this.f7939AaYbLdHgwGPDjtfZ = false;
            this.f7946hKqkFVOX = false;
            this.f7934EcrQTnpuWeUz = false;
            this.f7925VOXoBRSAa = new HashMap();
            this.f7926RSAaY = new HashSet();
        }

        /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
        public Builder m7916lCixm(boolean z) {
            this.f7934EcrQTnpuWeUz = z;
            return this;
        }

        /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
        public Builder mo7917EcrQTnpuWeU(int i, int i2, boolean z) {
            this.f7924lCixm = i;
            this.f7922fZsNJMl = i2;
            this.f7937YbLdHgwGPDjtfZsN = z;
            return this;
        }

        /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
        public Builder m7918zyhKqkFVO(TrackSelectionParameters trackSelectionParameters) {
            m7922jtfZsNJMlC(trackSelectionParameters);
            return this;
        }

        /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
        public Builder mo7919ZsNJMlCixm(Context context) {
            CaptioningManager captioningManager;
            if ((Util.f8239zyhKqkFVOX >= 23 || Looper.myLooper() != null) && (captioningManager = (CaptioningManager) context.getSystemService("captioning")) != null && captioningManager.isEnabled()) {
                this.f7927lCixm = 1088;
                Locale locale = captioningManager.getLocale();
                if (locale != null) {
                    this.f7932ixm = TnpuWeUzyhK.m22172hKqkFVOX(Util.m8384YbLdHgwG(locale));
                }
            }
            return this;
        }

        /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
        public Builder mo7920Cixm(Context context, boolean z) {
            Point pointM8369YbLdHgwGPDjtfZsN = Util.m8369YbLdHgwGPDjtfZsN(context);
            return mo7917EcrQTnpuWeU(pointM8369YbLdHgwGPDjtfZsN.x, pointM8369YbLdHgwGPDjtfZsN.y, z);
        }

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public TrackSelectionParameters mo7921LdHgwGPDjtfZsNJM() {
            return new TrackSelectionParameters(this);
        }

        /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
        public final void m7922jtfZsNJMlC(TrackSelectionParameters trackSelectionParameters) {
            this.f7936zyhKqkFVOX = trackSelectionParameters.f7898zyhKqkFVOX;
            this.f7919EcrQTnpuWeUzy = trackSelectionParameters.f7881EcrQTnpuWeUzy;
            this.f7933ixm = trackSelectionParameters.f7895ixm;
            this.f7921RSAaYb = trackSelectionParameters.f7883RSAaYb;
            this.f7945oBRSAaY = trackSelectionParameters.f7907oBRSAaY;
            this.f7940jtfZsNJMlC = trackSelectionParameters.f7902jtfZsNJMlC;
            this.f7942qkFVOXoBRSAaY = trackSelectionParameters.f7904qkFVOXoBRSAaY;
            this.f7935puWeUzyhK = trackSelectionParameters.f7897puWeUzyhK;
            this.f7924lCixm = trackSelectionParameters.f7886lCixm;
            this.f7922fZsNJMl = trackSelectionParameters.f7884fZsNJMl;
            this.f7937YbLdHgwGPDjtfZsN = trackSelectionParameters.f7899YbLdHgwGPDjtfZsN;
            this.f7920DjtfZs = trackSelectionParameters.f7882DjtfZs;
            this.f7931qkFVOXoB = trackSelectionParameters.f7893qkFVOXoB;
            this.f7938zyhKq = trackSelectionParameters.f7900zyhKq;
            this.f7930RSAaYbLdHgwGP = trackSelectionParameters.f7892RSAaYbLdHgwGP;
            this.f7923EcrQTnpuWeU = trackSelectionParameters.f7885EcrQTnpuWeU;
            this.f7944zyhKqkFVOX = trackSelectionParameters.f7906zyhKqkFVOX;
            this.f7943OXoBRSAaYbL = trackSelectionParameters.f7905OXoBRSAaYbL;
            this.f7929DjtfZsNJMl = trackSelectionParameters.f7891DjtfZsNJMl;
            this.f7932ixm = trackSelectionParameters.f7894ixm;
            this.f7927lCixm = trackSelectionParameters.f7889lCixm;
            this.f7941xm = trackSelectionParameters.f7903xm;
            this.f7928sNJMlCixm = trackSelectionParameters.f7890sNJMlCixm;
            this.f7939AaYbLdHgwGPDjtfZ = trackSelectionParameters.f7901AaYbLdHgwGPDjtfZ;
            this.f7946hKqkFVOX = trackSelectionParameters.f7908hKqkFVOX;
            this.f7934EcrQTnpuWeUz = trackSelectionParameters.f7896EcrQTnpuWeUz;
            this.f7926RSAaY = new HashSet(trackSelectionParameters.f7888RSAaY);
            this.f7925VOXoBRSAa = new HashMap(trackSelectionParameters.f7887VOXoBRSAa);
        }

        public Builder(Context context) {
            this();
            mo7919ZsNJMlCixm(context);
            mo7920Cixm(context, true);
        }

        public Builder(TrackSelectionParameters trackSelectionParameters) {
            m7922jtfZsNJMlC(trackSelectionParameters);
        }
    }
}
