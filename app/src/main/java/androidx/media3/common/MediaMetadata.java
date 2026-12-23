package androidx.media3.common;

import android.net.Uri;
import android.os.Bundle;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Util;
import com.dev47apps.obsdroidcam.AbstractC0254Ka;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class MediaMetadata {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final CharSequence f7531EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final Integer f7532DjtfZs;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final CharSequence f7533lCixm;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final CharSequence f7534RSAaYb;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final Rating f7535fZsNJMl;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final Integer f7536EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final Rating f7537lCixm;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final Integer f7538EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final CharSequence f7539VOXoBRSAa;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final CharSequence f7540RSAaY;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final CharSequence f7541zyhKqkFVO;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final Integer f7542lCixm;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final CharSequence f7543ZsNJMlCixm;

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final Integer f7544sNJMlCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final Integer f7545DjtfZsNJMl;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final Integer f7546RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final Uri f7547qkFVOXoB;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final Bundle f7548Cixm;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final Integer f7549ixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final CharSequence f7550ixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final CharSequence f7551EcrQTnpuWeUz;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final Long f7552puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final CharSequence f7553zyhKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final byte[] f7554YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final Integer f7555LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final Integer f7556zyhKq;

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final Integer f7557AaYbLdHgwGPDjtfZ;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final CharSequence f7558jtfZsNJMlC;

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final Integer f7559xm;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final CharSequence f7560qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final Boolean f7561OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final Boolean f7562zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final CharSequence f7563oBRSAaY;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final Integer f7564jtfZsNJMlC;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final Integer f7565hKqkFVOX;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public static final MediaMetadata f7508XoBRSAaYbLdHgw = new Builder().m7618Cixm();

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public static final String f7510eUzyhK = Util.m8424oBRSAaYbLdHgwGPD(0);

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public static final String f7513OXoBRSAa = Util.m8424oBRSAaYbLdHgwGPD(1);

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public static final String f7520YbLdHgw = Util.m8424oBRSAaYbLdHgwGPD(2);

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public static final String f7504OXoBRS = Util.m8424oBRSAaYbLdHgwGPD(3);

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public static final String f7502xb13f1487 = Util.m8424oBRSAaYbLdHgwGPD(4);

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public static final String f7525VOXoBRSAaYb = Util.m8424oBRSAaYbLdHgwGPD(5);

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public static final String f7516sNJMlCixm = Util.m8424oBRSAaYbLdHgwGPD(6);

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public static final String f7506zyhKq = Util.m8424oBRSAaYbLdHgwGPD(8);

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public static final String f7514YbLdHgwGPDjtfZsN = Util.m8424oBRSAaYbLdHgwGPD(9);

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public static final String f7526Cixm = Util.m8424oBRSAaYbLdHgwGPD(10);

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public static final String f7512x6428a58a = Util.m8424oBRSAaYbLdHgwGPD(11);

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public static final String f7523ixm = Util.m8424oBRSAaYbLdHgwGPD(12);

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public static final String f7527Cixm = Util.m8424oBRSAaYbLdHgwGPD(13);

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public static final String f7507LdHgwGPDjtfZ = Util.m8424oBRSAaYbLdHgwGPD(14);

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public static final String f7528tfZsNJMlCixm = Util.m8424oBRSAaYbLdHgwGPD(15);

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public static final String f7518YbLdHgwG = Util.m8424oBRSAaYbLdHgwGPD(16);

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public static final String f7496vIEcrQTnpuWeU = Util.m8424oBRSAaYbLdHgwGPD(17);

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public static final String f7500 = Util.m8424oBRSAaYbLdHgwGPD(18);

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public static final String f7515Cixm = Util.m8424oBRSAaYbLdHgwGPD(19);

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public static final String f7522MlCixm = Util.m8424oBRSAaYbLdHgwGPD(20);

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public static final String f7511SAaYbLdH = Util.m8424oBRSAaYbLdHgwGPD(21);

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public static final String f7521zyhK = Util.m8424oBRSAaYbLdHgwGPD(22);

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public static final String f7503Cixm = Util.m8424oBRSAaYbLdHgwGPD(23);

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public static final String f7497RSAaYbLdHg = Util.m8424oBRSAaYbLdHgwGPD(24);

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public static final String f7509kFVOXoBRSAaY = Util.m8424oBRSAaYbLdHgwGPD(25);

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public static final String f7524JMlC = Util.m8424oBRSAaYbLdHgwGPD(26);

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public static final String f7499EcrQTnpuW = Util.m8424oBRSAaYbLdHgwGPD(27);

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public static final String f7498hKqkFVOXoB = Util.m8424oBRSAaYbLdHgwGPD(28);

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public static final String f7530jtfZsNJMl = Util.m8424oBRSAaYbLdHgwGPD(29);

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public static final String f7501x30d4d93a = Util.m8424oBRSAaYbLdHgwGPD(30);

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public static final String f7505AaYbLdH = Util.m8424oBRSAaYbLdHgwGPD(31);

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public static final String f7529oBRSAaYb = Util.m8424oBRSAaYbLdHgwGPD(32);

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public static final String f7517xm = Util.m8424oBRSAaYbLdHgwGPD(33);

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public static final String f7519qkFVOXoB = Util.m8424oBRSAaYbLdHgwGPD(1000);

    public static final class Builder {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public CharSequence f7566EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public Integer f7567DjtfZs;

        /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
        public CharSequence f7568lCixm;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public CharSequence f7569RSAaYb;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public Rating f7570fZsNJMl;

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public Integer f7571EcrQTnpuWeU;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public Rating f7572lCixm;

        /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
        public Bundle f7573EcrQTnpuWeU;

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public CharSequence f7574VOXoBRSAa;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public Integer f7575RSAaY;

        /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
        public CharSequence f7576zyhKqkFVO;

        /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
        public Integer f7577lCixm;

        /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
        public Integer f7578ZsNJMlCixm;

        /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
        public Integer f7579sNJMlCixm;

        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
        public Integer f7580DjtfZsNJMl;

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public Integer f7581RSAaYbLdHgwGP;

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public Uri f7582qkFVOXoB;

        /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
        public Integer f7583ixm;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public CharSequence f7584ixm;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public CharSequence f7585EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public Long f7586puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public CharSequence f7587zyhKqkFVOX;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public byte[] f7588YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public Integer f7589LdHgwGPDjtfZsNJM;

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public Integer f7590zyhKq;

        /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
        public Integer f7591AaYbLdHgwGPDjtfZ;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public CharSequence f7592jtfZsNJMlC;

        /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
        public Integer f7593xm;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public CharSequence f7594qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public Boolean f7595OXoBRSAaYbL;

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public Boolean f7596zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public CharSequence f7597oBRSAaY;

        /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
        public CharSequence f7598jtfZsNJMlC;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public CharSequence f7599hKqkFVOX;

        /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
        public Builder m7596vIEcrQTnpuWeU(Integer num) {
            this.f7571EcrQTnpuWeU = num;
            return this;
        }

        /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
        public Builder m7597RSAaYbLdHg(Integer num) {
            this.f7583ixm = num;
            return this;
        }

        /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
        public Builder m7598hKqkFVOXoB(Integer num) {
            this.f7593xm = num;
            return this;
        }

        /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
        public Builder m7599fZsNJMlCixm(Rating rating) {
            this.f7572lCixm = rating;
            return this;
        }

        /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
        public Builder m7600EcrQTnpuW(Integer num) {
            this.f7579sNJMlCixm = num;
            return this;
        }

        /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
        public Builder m7601(CharSequence charSequence) {
            this.f7598jtfZsNJMlC = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
        public Builder m7602x30d4d93a(CharSequence charSequence) {
            this.f7592jtfZsNJMlC = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
        public Builder m7603xb13f1487(CharSequence charSequence) {
            this.f7584ixm = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
        public Builder m7604Cixm(Integer num) {
            this.f7577lCixm = num;
            return this;
        }

        /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
        public Builder m7605OXoBRS(CharSequence charSequence) {
            this.f7569RSAaYb = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
        public Builder m7606AaYbLdH(CharSequence charSequence) {
            this.f7587zyhKqkFVOX = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
        public Builder m7607zyhKq(Uri uri) {
            this.f7582qkFVOXoB = uri;
            return this;
        }

        /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
        public Builder m7608LdHgwGPDjtfZ(CharSequence charSequence) {
            this.f7597oBRSAaY = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
        public Builder m7609XoBRSAaYbLdHgw(byte[] bArr, int i) {
            if (this.f7588YbLdHgwGPDjtfZsN != null && !Util.m8380ixm(Integer.valueOf(i), 3) && Util.m8380ixm(this.f7567DjtfZs, 3)) {
                return this;
            }
            this.f7588YbLdHgwGPDjtfZsN = (byte[]) bArr.clone();
            this.f7567DjtfZs = Integer.valueOf(i);
            return this;
        }

        /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
        public Builder m7610kFVOXoBRSAaY(Integer num) {
            this.f7580DjtfZsNJMl = num;
            return this;
        }

        /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
        public Builder m7611eUzyhK(MediaMetadata mediaMetadata) {
            if (mediaMetadata != null) {
                CharSequence charSequence = mediaMetadata.f7553zyhKqkFVOX;
                if (charSequence != null) {
                    m7606AaYbLdH(charSequence);
                }
                CharSequence charSequence2 = mediaMetadata.f7531EcrQTnpuWeUzy;
                if (charSequence2 != null) {
                    m7628VOXoBRSAaYb(charSequence2);
                }
                CharSequence charSequence3 = mediaMetadata.f7550ixm;
                if (charSequence3 != null) {
                    m7603xb13f1487(charSequence3);
                }
                CharSequence charSequence4 = mediaMetadata.f7534RSAaYb;
                if (charSequence4 != null) {
                    m7605OXoBRS(charSequence4);
                }
                CharSequence charSequence5 = mediaMetadata.f7563oBRSAaY;
                if (charSequence5 != null) {
                    m7608LdHgwGPDjtfZ(charSequence5);
                }
                CharSequence charSequence6 = mediaMetadata.f7558jtfZsNJMlC;
                if (charSequence6 != null) {
                    m7602x30d4d93a(charSequence6);
                }
                CharSequence charSequence7 = mediaMetadata.f7560qkFVOXoBRSAaY;
                if (charSequence7 != null) {
                    m7626ixm(charSequence7);
                }
                Long l = mediaMetadata.f7552puWeUzyhK;
                if (l != null) {
                    m7631tfZsNJMlCixm(l);
                }
                Rating rating = mediaMetadata.f7537lCixm;
                if (rating != null) {
                    m7599fZsNJMlCixm(rating);
                }
                Rating rating2 = mediaMetadata.f7535fZsNJMl;
                if (rating2 != null) {
                    m7623zyhK(rating2);
                }
                Uri uri = mediaMetadata.f7547qkFVOXoB;
                if (uri != null || mediaMetadata.f7554YbLdHgwGPDjtfZsN != null) {
                    m7607zyhKq(uri);
                    m7617sNJMlCixm(mediaMetadata.f7554YbLdHgwGPDjtfZsN, mediaMetadata.f7532DjtfZs);
                }
                Integer num = mediaMetadata.f7556zyhKq;
                if (num != null) {
                    m7621qkFVOXoB(num);
                }
                Integer num2 = mediaMetadata.f7546RSAaYbLdHgwGP;
                if (num2 != null) {
                    m7619xm(num2);
                }
                Integer num3 = mediaMetadata.f7536EcrQTnpuWeU;
                if (num3 != null) {
                    m7596vIEcrQTnpuWeU(num3);
                }
                Boolean bool = mediaMetadata.f7562zyhKqkFVOX;
                if (bool != null) {
                    m7616Cixm(bool);
                }
                Boolean bool2 = mediaMetadata.f7561OXoBRSAaYbL;
                if (bool2 != null) {
                    m7625MlCixm(bool2);
                }
                Integer num4 = mediaMetadata.f7545DjtfZsNJMl;
                if (num4 != null) {
                    m7610kFVOXoBRSAaY(num4);
                }
                Integer num5 = mediaMetadata.f7549ixm;
                if (num5 != null) {
                    m7610kFVOXoBRSAaY(num5);
                }
                Integer num6 = mediaMetadata.f7542lCixm;
                if (num6 != null) {
                    m7597RSAaYbLdHg(num6);
                }
                Integer num7 = mediaMetadata.f7559xm;
                if (num7 != null) {
                    m7604Cixm(num7);
                }
                Integer num8 = mediaMetadata.f7544sNJMlCixm;
                if (num8 != null) {
                    m7598hKqkFVOXoB(num8);
                }
                Integer num9 = mediaMetadata.f7557AaYbLdHgwGPDjtfZ;
                if (num9 != null) {
                    m7600EcrQTnpuW(num9);
                }
                Integer num10 = mediaMetadata.f7565hKqkFVOX;
                if (num10 != null) {
                    m7627JMlC(num10);
                }
                CharSequence charSequence8 = mediaMetadata.f7551EcrQTnpuWeUz;
                if (charSequence8 != null) {
                    m7624sNJMlC(charSequence8);
                }
                CharSequence charSequence9 = mediaMetadata.f7539VOXoBRSAa;
                if (charSequence9 != null) {
                    m7629Cixm(charSequence9);
                }
                CharSequence charSequence10 = mediaMetadata.f7540RSAaY;
                if (charSequence10 != null) {
                    m7613x6428a58a(charSequence10);
                }
                Integer num11 = mediaMetadata.f7555LdHgwGPDjtfZsNJM;
                if (num11 != null) {
                    m7630Cixm(num11);
                }
                Integer num12 = mediaMetadata.f7564jtfZsNJMlC;
                if (num12 != null) {
                    m7632oBRSAaYb(num12);
                }
                CharSequence charSequence11 = mediaMetadata.f7541zyhKqkFVO;
                if (charSequence11 != null) {
                    m7601(charSequence11);
                }
                CharSequence charSequence12 = mediaMetadata.f7533lCixm;
                if (charSequence12 != null) {
                    m7615YbLdHgwGPDjtfZsN(charSequence12);
                }
                CharSequence charSequence13 = mediaMetadata.f7543ZsNJMlCixm;
                if (charSequence13 != null) {
                    m7633jtfZsNJMl(charSequence13);
                }
                Integer num13 = mediaMetadata.f7538EcrQTnpuWeU;
                if (num13 != null) {
                    m7612SAaYbLdH(num13);
                }
                Bundle bundle = mediaMetadata.f7548Cixm;
                if (bundle != null) {
                    m7620YbLdHgwG(bundle);
                }
            }
            return this;
        }

        /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
        public Builder m7612SAaYbLdH(Integer num) {
            this.f7578ZsNJMlCixm = num;
            return this;
        }

        /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
        public Builder m7613x6428a58a(CharSequence charSequence) {
            this.f7574VOXoBRSAa = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
        public Builder m7614OXoBRSAa(Metadata metadata) {
            for (int i = 0; i < metadata.m7637jtfZsNJMlC(); i++) {
                metadata.m7638oBRSAaY(i).mo7643VOXoBRSAa(this);
            }
            return this;
        }

        /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
        public Builder m7615YbLdHgwGPDjtfZsN(CharSequence charSequence) {
            this.f7576zyhKqkFVO = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
        public Builder m7616Cixm(Boolean bool) {
            this.f7596zyhKqkFVOX = bool;
            return this;
        }

        /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
        public Builder m7617sNJMlCixm(byte[] bArr, Integer num) {
            this.f7588YbLdHgwGPDjtfZsN = bArr == null ? null : (byte[]) bArr.clone();
            this.f7567DjtfZs = num;
            return this;
        }

        /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
        public MediaMetadata m7618Cixm() {
            return new MediaMetadata(this);
        }

        /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
        public Builder m7619xm(Integer num) {
            this.f7581RSAaYbLdHgwGP = num;
            return this;
        }

        /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
        public Builder m7620YbLdHgwG(Bundle bundle) {
            this.f7573EcrQTnpuWeU = bundle;
            return this;
        }

        /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
        public Builder m7621qkFVOXoB(Integer num) {
            this.f7590zyhKq = num;
            return this;
        }

        /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
        public Builder m7622YbLdHgw(List list) {
            for (int i = 0; i < list.size(); i++) {
                Metadata metadata = (Metadata) list.get(i);
                for (int i2 = 0; i2 < metadata.m7637jtfZsNJMlC(); i2++) {
                    metadata.m7638oBRSAaY(i2).mo7643VOXoBRSAa(this);
                }
            }
            return this;
        }

        /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
        public Builder m7623zyhK(Rating rating) {
            this.f7570fZsNJMl = rating;
            return this;
        }

        /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
        public Builder m7624sNJMlC(CharSequence charSequence) {
            this.f7599hKqkFVOX = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
        public Builder m7625MlCixm(Boolean bool) {
            this.f7595OXoBRSAaYbL = bool;
            return this;
        }

        /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
        public Builder m7626ixm(CharSequence charSequence) {
            this.f7594qkFVOXoBRSAaY = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
        public Builder m7627JMlC(Integer num) {
            this.f7591AaYbLdHgwGPDjtfZ = num;
            return this;
        }

        /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
        public Builder m7628VOXoBRSAaYb(CharSequence charSequence) {
            this.f7566EcrQTnpuWeUzy = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
        public Builder m7629Cixm(CharSequence charSequence) {
            this.f7585EcrQTnpuWeUz = charSequence;
            return this;
        }

        /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
        public Builder m7630Cixm(Integer num) {
            this.f7575RSAaY = num;
            return this;
        }

        /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
        public Builder m7631tfZsNJMlCixm(Long l) {
            Assertions.m8063zyhKqkFVOX(l == null || l.longValue() >= 0);
            this.f7586puWeUzyhK = l;
            return this;
        }

        /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
        public Builder m7632oBRSAaYb(Integer num) {
            this.f7589LdHgwGPDjtfZsNJM = num;
            return this;
        }

        /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
        public Builder m7633jtfZsNJMl(CharSequence charSequence) {
            this.f7568lCixm = charSequence;
            return this;
        }

        public Builder() {
        }

        public Builder(MediaMetadata mediaMetadata) {
            this.f7587zyhKqkFVOX = mediaMetadata.f7553zyhKqkFVOX;
            this.f7566EcrQTnpuWeUzy = mediaMetadata.f7531EcrQTnpuWeUzy;
            this.f7584ixm = mediaMetadata.f7550ixm;
            this.f7569RSAaYb = mediaMetadata.f7534RSAaYb;
            this.f7597oBRSAaY = mediaMetadata.f7563oBRSAaY;
            this.f7592jtfZsNJMlC = mediaMetadata.f7558jtfZsNJMlC;
            this.f7594qkFVOXoBRSAaY = mediaMetadata.f7560qkFVOXoBRSAaY;
            this.f7586puWeUzyhK = mediaMetadata.f7552puWeUzyhK;
            this.f7572lCixm = mediaMetadata.f7537lCixm;
            this.f7570fZsNJMl = mediaMetadata.f7535fZsNJMl;
            this.f7588YbLdHgwGPDjtfZsN = mediaMetadata.f7554YbLdHgwGPDjtfZsN;
            this.f7567DjtfZs = mediaMetadata.f7532DjtfZs;
            this.f7582qkFVOXoB = mediaMetadata.f7547qkFVOXoB;
            this.f7590zyhKq = mediaMetadata.f7556zyhKq;
            this.f7581RSAaYbLdHgwGP = mediaMetadata.f7546RSAaYbLdHgwGP;
            this.f7571EcrQTnpuWeU = mediaMetadata.f7536EcrQTnpuWeU;
            this.f7596zyhKqkFVOX = mediaMetadata.f7562zyhKqkFVOX;
            this.f7595OXoBRSAaYbL = mediaMetadata.f7561OXoBRSAaYbL;
            this.f7580DjtfZsNJMl = mediaMetadata.f7549ixm;
            this.f7583ixm = mediaMetadata.f7542lCixm;
            this.f7577lCixm = mediaMetadata.f7559xm;
            this.f7593xm = mediaMetadata.f7544sNJMlCixm;
            this.f7579sNJMlCixm = mediaMetadata.f7557AaYbLdHgwGPDjtfZ;
            this.f7591AaYbLdHgwGPDjtfZ = mediaMetadata.f7565hKqkFVOX;
            this.f7599hKqkFVOX = mediaMetadata.f7551EcrQTnpuWeUz;
            this.f7585EcrQTnpuWeUz = mediaMetadata.f7539VOXoBRSAa;
            this.f7574VOXoBRSAa = mediaMetadata.f7540RSAaY;
            this.f7575RSAaY = mediaMetadata.f7555LdHgwGPDjtfZsNJM;
            this.f7589LdHgwGPDjtfZsNJM = mediaMetadata.f7564jtfZsNJMlC;
            this.f7598jtfZsNJMlC = mediaMetadata.f7541zyhKqkFVO;
            this.f7576zyhKqkFVO = mediaMetadata.f7533lCixm;
            this.f7568lCixm = mediaMetadata.f7543ZsNJMlCixm;
            this.f7578ZsNJMlCixm = mediaMetadata.f7538EcrQTnpuWeU;
            this.f7573EcrQTnpuWeU = mediaMetadata.f7548Cixm;
        }
    }

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Deprecated
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface FolderType {
    }

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface MediaType {
    }

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface PictureType {
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public static int m7559EcrQTnpuWeUzy(int i) {
        switch (i) {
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
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
                return 1;
            case 20:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            default:
                return 0;
            case 21:
                return 2;
            case 22:
                return 3;
            case 23:
                return 4;
            case 24:
                return 5;
            case 25:
                return 6;
        }
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public static int m7560ixm(int i) {
        switch (i) {
            case 1:
                return 0;
            case 2:
                return 21;
            case 3:
                return 22;
            case 4:
                return 23;
            case 5:
                return 24;
            case 6:
                return 25;
            default:
                return 20;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && MediaMetadata.class == obj.getClass()) {
            MediaMetadata mediaMetadata = (MediaMetadata) obj;
            if (Util.m8380ixm(this.f7553zyhKqkFVOX, mediaMetadata.f7553zyhKqkFVOX) && Util.m8380ixm(this.f7531EcrQTnpuWeUzy, mediaMetadata.f7531EcrQTnpuWeUzy) && Util.m8380ixm(this.f7550ixm, mediaMetadata.f7550ixm) && Util.m8380ixm(this.f7534RSAaYb, mediaMetadata.f7534RSAaYb) && Util.m8380ixm(this.f7563oBRSAaY, mediaMetadata.f7563oBRSAaY) && Util.m8380ixm(this.f7558jtfZsNJMlC, mediaMetadata.f7558jtfZsNJMlC) && Util.m8380ixm(this.f7560qkFVOXoBRSAaY, mediaMetadata.f7560qkFVOXoBRSAaY) && Util.m8380ixm(this.f7552puWeUzyhK, mediaMetadata.f7552puWeUzyhK) && Util.m8380ixm(this.f7537lCixm, mediaMetadata.f7537lCixm) && Util.m8380ixm(this.f7535fZsNJMl, mediaMetadata.f7535fZsNJMl) && Arrays.equals(this.f7554YbLdHgwGPDjtfZsN, mediaMetadata.f7554YbLdHgwGPDjtfZsN) && Util.m8380ixm(this.f7532DjtfZs, mediaMetadata.f7532DjtfZs) && Util.m8380ixm(this.f7547qkFVOXoB, mediaMetadata.f7547qkFVOXoB) && Util.m8380ixm(this.f7556zyhKq, mediaMetadata.f7556zyhKq) && Util.m8380ixm(this.f7546RSAaYbLdHgwGP, mediaMetadata.f7546RSAaYbLdHgwGP) && Util.m8380ixm(this.f7536EcrQTnpuWeU, mediaMetadata.f7536EcrQTnpuWeU) && Util.m8380ixm(this.f7562zyhKqkFVOX, mediaMetadata.f7562zyhKqkFVOX) && Util.m8380ixm(this.f7561OXoBRSAaYbL, mediaMetadata.f7561OXoBRSAaYbL) && Util.m8380ixm(this.f7549ixm, mediaMetadata.f7549ixm) && Util.m8380ixm(this.f7542lCixm, mediaMetadata.f7542lCixm) && Util.m8380ixm(this.f7559xm, mediaMetadata.f7559xm) && Util.m8380ixm(this.f7544sNJMlCixm, mediaMetadata.f7544sNJMlCixm) && Util.m8380ixm(this.f7557AaYbLdHgwGPDjtfZ, mediaMetadata.f7557AaYbLdHgwGPDjtfZ) && Util.m8380ixm(this.f7565hKqkFVOX, mediaMetadata.f7565hKqkFVOX) && Util.m8380ixm(this.f7551EcrQTnpuWeUz, mediaMetadata.f7551EcrQTnpuWeUz) && Util.m8380ixm(this.f7539VOXoBRSAa, mediaMetadata.f7539VOXoBRSAa) && Util.m8380ixm(this.f7540RSAaY, mediaMetadata.f7540RSAaY) && Util.m8380ixm(this.f7555LdHgwGPDjtfZsNJM, mediaMetadata.f7555LdHgwGPDjtfZsNJM) && Util.m8380ixm(this.f7564jtfZsNJMlC, mediaMetadata.f7564jtfZsNJMlC) && Util.m8380ixm(this.f7541zyhKqkFVO, mediaMetadata.f7541zyhKqkFVO) && Util.m8380ixm(this.f7533lCixm, mediaMetadata.f7533lCixm) && Util.m8380ixm(this.f7543ZsNJMlCixm, mediaMetadata.f7543ZsNJMlCixm) && Util.m8380ixm(this.f7538EcrQTnpuWeU, mediaMetadata.f7538EcrQTnpuWeU)) {
                if ((this.f7548Cixm == null) == (mediaMetadata.f7548Cixm == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        return AbstractC0254Ka.m17896EcrQTnpuWeUzy(this.f7553zyhKqkFVOX, this.f7531EcrQTnpuWeUzy, this.f7550ixm, this.f7534RSAaYb, this.f7563oBRSAaY, this.f7558jtfZsNJMlC, this.f7560qkFVOXoBRSAaY, this.f7552puWeUzyhK, this.f7537lCixm, this.f7535fZsNJMl, Integer.valueOf(Arrays.hashCode(this.f7554YbLdHgwGPDjtfZsN)), this.f7532DjtfZs, this.f7547qkFVOXoB, this.f7556zyhKq, this.f7546RSAaYbLdHgwGP, this.f7536EcrQTnpuWeU, this.f7562zyhKqkFVOX, this.f7561OXoBRSAaYbL, this.f7549ixm, this.f7542lCixm, this.f7559xm, this.f7544sNJMlCixm, this.f7557AaYbLdHgwGPDjtfZ, this.f7565hKqkFVOX, this.f7551EcrQTnpuWeUz, this.f7539VOXoBRSAa, this.f7540RSAaY, this.f7555LdHgwGPDjtfZsNJM, this.f7564jtfZsNJMlC, this.f7541zyhKqkFVO, this.f7533lCixm, this.f7543ZsNJMlCixm, this.f7538EcrQTnpuWeU, Boolean.valueOf(this.f7548Cixm == null));
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public Builder m7561zyhKqkFVOX() {
        return new Builder();
    }

    public MediaMetadata(Builder builder) {
        Boolean boolValueOf = builder.f7596zyhKqkFVOX;
        Integer numValueOf = builder.f7571EcrQTnpuWeU;
        Integer numValueOf2 = builder.f7578ZsNJMlCixm;
        if (boolValueOf != null) {
            if (!boolValueOf.booleanValue()) {
                numValueOf = -1;
            } else if (numValueOf == null || numValueOf.intValue() == -1) {
                numValueOf = Integer.valueOf(numValueOf2 != null ? m7559EcrQTnpuWeUzy(numValueOf2.intValue()) : 0);
            }
        } else if (numValueOf != null) {
            boolean z = numValueOf.intValue() != -1;
            boolValueOf = Boolean.valueOf(z);
            if (z && numValueOf2 == null) {
                numValueOf2 = Integer.valueOf(m7560ixm(numValueOf.intValue()));
            }
        }
        this.f7553zyhKqkFVOX = builder.f7587zyhKqkFVOX;
        this.f7531EcrQTnpuWeUzy = builder.f7566EcrQTnpuWeUzy;
        this.f7550ixm = builder.f7584ixm;
        this.f7534RSAaYb = builder.f7569RSAaYb;
        this.f7563oBRSAaY = builder.f7597oBRSAaY;
        this.f7558jtfZsNJMlC = builder.f7592jtfZsNJMlC;
        this.f7560qkFVOXoBRSAaY = builder.f7594qkFVOXoBRSAaY;
        this.f7552puWeUzyhK = builder.f7586puWeUzyhK;
        this.f7537lCixm = builder.f7572lCixm;
        this.f7535fZsNJMl = builder.f7570fZsNJMl;
        this.f7554YbLdHgwGPDjtfZsN = builder.f7588YbLdHgwGPDjtfZsN;
        this.f7532DjtfZs = builder.f7567DjtfZs;
        this.f7547qkFVOXoB = builder.f7582qkFVOXoB;
        this.f7556zyhKq = builder.f7590zyhKq;
        this.f7546RSAaYbLdHgwGP = builder.f7581RSAaYbLdHgwGP;
        this.f7536EcrQTnpuWeU = numValueOf;
        this.f7562zyhKqkFVOX = boolValueOf;
        this.f7561OXoBRSAaYbL = builder.f7595OXoBRSAaYbL;
        this.f7545DjtfZsNJMl = builder.f7580DjtfZsNJMl;
        this.f7549ixm = builder.f7580DjtfZsNJMl;
        this.f7542lCixm = builder.f7583ixm;
        this.f7559xm = builder.f7577lCixm;
        this.f7544sNJMlCixm = builder.f7593xm;
        this.f7557AaYbLdHgwGPDjtfZ = builder.f7579sNJMlCixm;
        this.f7565hKqkFVOX = builder.f7591AaYbLdHgwGPDjtfZ;
        this.f7551EcrQTnpuWeUz = builder.f7599hKqkFVOX;
        this.f7539VOXoBRSAa = builder.f7585EcrQTnpuWeUz;
        this.f7540RSAaY = builder.f7574VOXoBRSAa;
        this.f7555LdHgwGPDjtfZsNJM = builder.f7575RSAaY;
        this.f7564jtfZsNJMlC = builder.f7589LdHgwGPDjtfZsNJM;
        this.f7541zyhKqkFVO = builder.f7598jtfZsNJMlC;
        this.f7533lCixm = builder.f7576zyhKqkFVO;
        this.f7543ZsNJMlCixm = builder.f7568lCixm;
        this.f7538EcrQTnpuWeU = numValueOf2;
        this.f7548Cixm = builder.f7573EcrQTnpuWeU;
    }
}
