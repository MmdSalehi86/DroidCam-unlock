package com.dev47apps.obsdroidcam;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import androidx.core.math.MathUtils;
import androidx.core.text.TextDirectionHeuristicsCompat;
import androidx.core.util.Preconditions;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ΏÏ㓇ÂគqᣃÍỨkⲒF㿥V㚘çベOႱÕ㸷Ø㴿XᬮÞ㼏öᓖÒᚾäỦo㻀Bᴢí㱠ü㔶Î㓣Ôᵈý㛞RㄶSにA㿹Ñ, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1921qkFVOXoBRSA {

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public float f21892EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public float f21893vIEcrQTnpuWeU;

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public float f21894RSAaYbLdHg;

    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters */
    public boolean f21895yhKqkFVOXoB;

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public float f21897hKqkFVOXoB;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public C1704puWeUz f21899lCixm;

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public float f21900EcrQTnpuW;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public float f21901RSAaYb;

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public ColorStateList f21902;

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public CharSequence f21903x30d4d93a;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final RectF f21904fZsNJMl;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public float f21905xb13f1487;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public ColorStateList f21906EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public float f21907Cixm;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public float f21908OXoBRS;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public Rect f21909lCixm;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public int f21911zyhKq;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public CharSequence f21912EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public Typeface f21913VOXoBRSAa;

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public TimeInterpolator f21914LdHgwGPDjtfZ;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public Typeface f21915RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public boolean f21916XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public C1704puWeUz f21917zyhKqkFVO;

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public float f21918kFVOXoBRSAaY;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public float f21919lCixm;

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public float f21921SAaYbLdH;

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public float f21923sNJMlCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public float f21924DjtfZsNJMl;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public final TextPaint f21925x6428a58a;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public float f21926OXoBRSAa;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public int[] f21927YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public ColorStateList f21928RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public float f21929Cixm;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public int f21932sNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public CharSequence f21933Cixm;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public float f21935ixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean f21936ixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public Typeface f21937EcrQTnpuWeUz;

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public float f21938YbLdHgwG;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public float f21940YbLdHgw;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final Rect f21941puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final View f21942zyhKqkFVOX;

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public ColorStateList f21943zyhK;

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public InterfaceC0940mk f21945sNJMlC;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public Typeface f21946LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public float f21947MlCixm;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public final TextPaint f21948ixm;

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public Typeface f21950AaYbLdHgwGPDjtfZ;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f21951jtfZsNJMlC;

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public float f21952xm;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final Rect f21953qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public float f21954OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public StaticLayout f21955JMlC;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public int f21956zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public float f21957oBRSAaY;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public float f21958VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public boolean f21959Cixm;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public Typeface f21960jtfZsNJMlC;

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public TimeInterpolator f21961Cixm;

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public float f21962tfZsNJMlCixm;

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public float f21965jtfZsNJMl;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public Typeface f21966hKqkFVOX;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public int f21944YbLdHgwGPDjtfZsN = 16;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public int f21896DjtfZs = 16;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public float f21930qkFVOXoB = 15.0f;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public float f21949zyhKq = 15.0f;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public TextUtils.TruncateAt f21922ZsNJMlCixm = TextUtils.TruncateAt.END;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public boolean f21920eUzyhK = true;

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public int f21910AaYbLdH = 1;

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public int f21964oBRSAaYb = 1;

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public float f21934xm = 0.0f;

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public float f21939qkFVOXoB = 1.0f;

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public int f21898fZsNJMlCixm = C0895lk.f19470RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public int f21931HgwGPDjtf = -1;

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public int f21963oBRSAaYbLdHgwGPD = -1;

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.ΏÏ㓇ÂគqᣃÍỨkⲒF㿥V㚘çベOႱÕ㸷Ø㴿XᬮÞ㼏öᓖÒᚾäỦo㻀Bᴢí㱠ü㔶Î㓣Ôᵈý㛞RㄶSにA㿹Ñ$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public class zyhKqkFVOX implements C1704puWeUz.zyhKqkFVOX {
        public zyhKqkFVOX() {
        }

        @Override // com.dev47apps.obsdroidcam.C1704puWeUz.zyhKqkFVOX
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo23087zyhKqkFVOX(Typeface typeface) {
            C1921qkFVOXoBRSA.this.m24165tfZsNJMlCixm(typeface);
        }
    }

    public C1921qkFVOXoBRSA(View view) {
        this.f21942zyhKqkFVOX = view;
        TextPaint textPaint = new TextPaint(Sdk.SDKError.Reason.EMPTY_TPAT_ERROR_VALUE);
        this.f21925x6428a58a = textPaint;
        this.f21948ixm = new TextPaint(textPaint);
        this.f21941puWeUzyhK = new Rect();
        this.f21953qkFVOXoBRSAaY = new Rect();
        this.f21904fZsNJMl = new RectF();
        this.f21957oBRSAaY = m24161oBRSAaY();
        m24133OXoBRSAa(view.getContext().getResources().getConfiguration());
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public static float m24098eUzyhK(float f, float f2, float f3, TimeInterpolator timeInterpolator) {
        if (timeInterpolator != null) {
            f3 = timeInterpolator.getInterpolation(f3);
        }
        return AbstractC2237xd714511d.m25379zyhKqkFVOX(f, f2, f3);
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public static boolean m24099ZsNJMlCixm(float f, float f2) {
        return Math.abs(f - f2) < 1.0E-5f;
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public static int m24100zyhKqkFVOX(int i, int i2, float f) {
        float f2 = 1.0f - f;
        return Color.argb(Math.round((Color.alpha(i) * f2) + (Color.alpha(i2) * f)), Math.round((Color.red(i) * f2) + (Color.red(i2) * f)), Math.round((Color.green(i) * f2) + (Color.green(i2) * f)), Math.round((Color.blue(i) * f2) + (Color.blue(i2) * f)));
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public static boolean m24101VOXoBRSAaYb(Rect rect, int i, int i2, int i3, int i4) {
        return rect.left == i && rect.top == i2 && rect.right == i3 && rect.bottom == i4;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public final void m24102EcrQTnpuWeUzy(boolean z) {
        float fM24146YbLdHgw;
        m24118lCixm(1.0f, z);
        if (this.f21933Cixm != null && this.f21955JMlC != null) {
            this.f21903x30d4d93a = m24145qkFVOXoB() ? TextUtils.ellipsize(this.f21933Cixm, this.f21925x6428a58a, this.f21955JMlC.getWidth(), this.f21922ZsNJMlCixm) : this.f21933Cixm;
        }
        CharSequence charSequence = this.f21903x30d4d93a;
        if (charSequence != null) {
            this.f21900EcrQTnpuW = m24146YbLdHgw(this.f21925x6428a58a, charSequence);
        } else {
            this.f21900EcrQTnpuW = 0.0f;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(this.f21896DjtfZs, this.f21916XoBRSAaYbLdHgw ? 1 : 0);
        Rect rect = this.f21909lCixm;
        if (rect == null) {
            rect = this.f21941puWeUzyhK;
        }
        int i = absoluteGravity & 112;
        if (i == 48) {
            this.f21924DjtfZsNJMl = rect.top;
        } else if (i != 80) {
            this.f21924DjtfZsNJMl = rect.centerY() - ((this.f21925x6428a58a.descent() - this.f21925x6428a58a.ascent()) / 2.0f);
        } else {
            this.f21924DjtfZsNJMl = rect.bottom + this.f21925x6428a58a.ascent();
        }
        int i2 = absoluteGravity & 8388615;
        if (i2 == 1) {
            this.f21919lCixm = rect.centerX() - (this.f21900EcrQTnpuW / 2.0f);
        } else if (i2 != 5) {
            this.f21919lCixm = rect.left;
        } else {
            this.f21919lCixm = rect.right - this.f21900EcrQTnpuW;
        }
        if (this.f21900EcrQTnpuW <= this.f21941puWeUzyhK.width()) {
            float f = this.f21919lCixm;
            float fMax = f + Math.max(0.0f, this.f21941puWeUzyhK.left - f);
            this.f21919lCixm = fMax;
            this.f21919lCixm = fMax + Math.min(0.0f, this.f21941puWeUzyhK.right - (this.f21900EcrQTnpuW + fMax));
        }
        if (m24137qkFVOXoB() <= this.f21941puWeUzyhK.height()) {
            float f2 = this.f21924DjtfZsNJMl;
            float fMax2 = f2 + Math.max(0.0f, this.f21941puWeUzyhK.top - f2);
            this.f21924DjtfZsNJMl = fMax2;
            this.f21924DjtfZsNJMl = fMax2 + Math.min(0.0f, this.f21941puWeUzyhK.bottom - (m24160zyhKqkFVOX() + fMax2));
        }
        m24118lCixm(0.0f, z);
        StaticLayout staticLayout = this.f21955JMlC;
        float height = staticLayout != null ? staticLayout.getHeight() : 0.0f;
        StaticLayout staticLayout2 = this.f21955JMlC;
        if (staticLayout2 == null || this.f21910AaYbLdH <= 1) {
            CharSequence charSequence2 = this.f21933Cixm;
            fM24146YbLdHgw = charSequence2 != null ? m24146YbLdHgw(this.f21925x6428a58a, charSequence2) : 0.0f;
        } else {
            fM24146YbLdHgw = staticLayout2.getWidth();
        }
        StaticLayout staticLayout3 = this.f21955JMlC;
        this.f21956zyhKqkFVOX = staticLayout3 != null ? staticLayout3.getLineCount() : 0;
        int absoluteGravity2 = Gravity.getAbsoluteGravity(this.f21944YbLdHgwGPDjtfZsN, this.f21916XoBRSAaYbLdHgw ? 1 : 0);
        int i3 = absoluteGravity2 & 112;
        if (i3 == 48) {
            this.f21954OXoBRSAaYbL = this.f21953qkFVOXoBRSAaY.top;
        } else if (i3 != 80) {
            this.f21954OXoBRSAaYbL = this.f21953qkFVOXoBRSAaY.centerY() - (height / 2.0f);
        } else {
            this.f21954OXoBRSAaYbL = (this.f21953qkFVOXoBRSAaY.bottom - height) + (this.f21895yhKqkFVOXoB ? this.f21925x6428a58a.descent() : 0.0f);
        }
        int i4 = absoluteGravity2 & 8388615;
        if (i4 == 1) {
            this.f21935ixm = this.f21953qkFVOXoBRSAaY.centerX() - (fM24146YbLdHgw / 2.0f);
        } else if (i4 != 5) {
            this.f21935ixm = this.f21953qkFVOXoBRSAaY.left;
        } else {
            this.f21935ixm = this.f21953qkFVOXoBRSAaY.right - fM24146YbLdHgw;
        }
        m24109EcrQTnpuW(this.f21892EcrQTnpuWeUzy);
    }

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public void m24103vIEcrQTnpuWeU(int i, int i2, int i3, int i4) {
        m24111(i, i2, i3, i4, true);
    }

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public void m24104RSAaYbLdHg(float f) {
        if (this.f21930qkFVOXoB != f) {
            this.f21930qkFVOXoB = f;
            m24117OXoBRS();
        }
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final void m24105DjtfZs(Canvas canvas, float f, float f2) {
        int alpha = this.f21925x6428a58a.getAlpha();
        canvas.translate(f, f2);
        if (!this.f21936ixm) {
            this.f21925x6428a58a.setAlpha((int) (this.f21965jtfZsNJMl * alpha));
            if (Build.VERSION.SDK_INT >= 31) {
                TextPaint textPaint = this.f21925x6428a58a;
                textPaint.setShadowLayer(this.f21908OXoBRS, this.f21905xb13f1487, this.f21958VOXoBRSAaYb, AbstractC0827k5.m20610zyhKqkFVOX(this.f21932sNJMlCixm, textPaint.getAlpha()));
            }
            this.f21955JMlC.draw(canvas);
        }
        if (!this.f21936ixm) {
            this.f21925x6428a58a.setAlpha((int) (this.f21897hKqkFVOXoB * alpha));
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            TextPaint textPaint2 = this.f21925x6428a58a;
            textPaint2.setShadowLayer(this.f21908OXoBRS, this.f21905xb13f1487, this.f21958VOXoBRSAaYb, AbstractC0827k5.m20610zyhKqkFVOX(this.f21932sNJMlCixm, textPaint2.getAlpha()));
        }
        int lineBaseline = this.f21955JMlC.getLineBaseline(0);
        CharSequence charSequence = this.f21903x30d4d93a;
        float f3 = lineBaseline;
        canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f3, this.f21925x6428a58a);
        if (i >= 31) {
            this.f21925x6428a58a.setShadowLayer(this.f21908OXoBRS, this.f21905xb13f1487, this.f21958VOXoBRSAaYb, this.f21932sNJMlCixm);
        }
        if (this.f21936ixm) {
            return;
        }
        String strTrim = this.f21903x30d4d93a.toString().trim();
        if (strTrim.endsWith("…")) {
            strTrim = strTrim.substring(0, strTrim.length() - 1);
        }
        String str = strTrim;
        this.f21925x6428a58a.setAlpha(alpha);
        canvas.drawText(str, 0, Math.min(this.f21955JMlC.getLineEnd(0), str.length()), 0.0f, f3, (Paint) this.f21925x6428a58a);
    }

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public void m24106hKqkFVOXoB(TimeInterpolator timeInterpolator) {
        this.f21961Cixm = timeInterpolator;
        m24117OXoBRS();
    }

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public void m24107fZsNJMlCixm(int i) {
        m24163jtfZsNJMlC(this.f21948ixm);
        float f = i;
        this.f21931HgwGPDjtf = m24113fZsNJMl(this.f21964oBRSAaYb, this.f21948ixm, this.f21912EcrQTnpuWeU, f * (this.f21949zyhKq / this.f21930qkFVOXoB), this.f21916XoBRSAaYbLdHgw).getHeight();
        m24126zyhKqkFVO(this.f21948ixm);
        this.f21963oBRSAaYbLdHgwGPD = m24113fZsNJMl(this.f21910AaYbLdH, this.f21948ixm, this.f21912EcrQTnpuWeU, f, this.f21916XoBRSAaYbLdHgw).getHeight();
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final void m24108lCixm(float f) {
        if (this.f21936ixm) {
            this.f21904fZsNJMl.set(f < this.f21957oBRSAaY ? this.f21953qkFVOXoBRSAaY : this.f21941puWeUzyhK);
            return;
        }
        this.f21904fZsNJMl.left = m24098eUzyhK(this.f21953qkFVOXoBRSAaY.left, this.f21941puWeUzyhK.left, f, this.f21961Cixm);
        this.f21904fZsNJMl.top = m24098eUzyhK(this.f21954OXoBRSAaYbL, this.f21924DjtfZsNJMl, f, this.f21961Cixm);
        this.f21904fZsNJMl.right = m24098eUzyhK(this.f21953qkFVOXoBRSAaY.right, this.f21941puWeUzyhK.right, f, this.f21961Cixm);
        this.f21904fZsNJMl.bottom = m24098eUzyhK(this.f21953qkFVOXoBRSAaY.bottom, this.f21941puWeUzyhK.bottom, f, this.f21961Cixm);
    }

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public final void m24109EcrQTnpuW(float f) {
        m24147puWeUzyhK(f);
        this.f21942zyhKqkFVOX.postInvalidateOnAnimation();
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final float m24110RSAaYb(float f) {
        float f2 = this.f21957oBRSAaY;
        return f <= f2 ? AbstractC2237xd714511d.m25377EcrQTnpuWeUzy(1.0f, 0.0f, this.f21901RSAaYb, f2, f) : AbstractC2237xd714511d.m25377EcrQTnpuWeUzy(0.0f, 1.0f, f2, 1.0f, f);
    }

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public void m24111(int i, int i2, int i3, int i4, boolean z) {
        if (m24101VOXoBRSAaYb(this.f21953qkFVOXoBRSAaY, i, i2, i3, i4) && z == this.f21895yhKqkFVOXoB) {
            return;
        }
        this.f21953qkFVOXoBRSAaY.set(i, i2, i3, i4);
        this.f21959Cixm = true;
        this.f21895yhKqkFVOXoB = z;
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public void m24112x30d4d93a(CharSequence charSequence) {
        if (charSequence == null || !TextUtils.equals(this.f21912EcrQTnpuWeU, charSequence)) {
            this.f21912EcrQTnpuWeU = charSequence;
            this.f21933Cixm = null;
            m24117OXoBRS();
        }
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final StaticLayout m24113fZsNJMl(int i, TextPaint textPaint, CharSequence charSequence, float f, boolean z) {
        return (StaticLayout) Preconditions.m4747puWeUzyhK(C0895lk.m20704EcrQTnpuWeUzy(charSequence, textPaint, (int) f).m20705RSAaYb(this.f21922ZsNJMlCixm).m20712qkFVOXoBRSAaY(z).m20708ixm(i == 1 ? Layout.Alignment.ALIGN_NORMAL : m24150LdHgwGPDjtfZsNJM()).m20711jtfZsNJMlC(false).m20707lCixm(i).m20709puWeUzyhK(this.f21934xm, this.f21939qkFVOXoB).m20713oBRSAaY(this.f21898fZsNJMlCixm).m20706fZsNJMl(this.f21945sNJMlC).m20710zyhKqkFVOX());
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public void m24114xb13f1487(boolean z) {
        if ((this.f21942zyhKqkFVOX.getHeight() <= 0 || this.f21942zyhKqkFVOX.getWidth() <= 0) && !z) {
            return;
        }
        m24102EcrQTnpuWeUzy(z);
        m24142ixm();
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public ColorStateList m24115EcrQTnpuWeU() {
        return this.f21906EcrQTnpuWeU;
    }

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public void m24116Cixm(int i) {
        if (this.f21944YbLdHgwGPDjtfZsN != i) {
            this.f21944YbLdHgwGPDjtfZsN = i;
            m24117OXoBRS();
        }
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public void m24117OXoBRS() {
        m24114xb13f1487(false);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m24118lCixm(float f, boolean z) {
        Typeface typeface;
        float f2;
        float f3;
        if (this.f21912EcrQTnpuWeU == null) {
            return;
        }
        float fWidth = this.f21941puWeUzyhK.width();
        float fWidth2 = this.f21953qkFVOXoBRSAaY.width();
        if (m24099ZsNJMlCixm(f, 1.0f)) {
            f2 = m24145qkFVOXoB() ? this.f21949zyhKq : this.f21930qkFVOXoB;
            f3 = m24145qkFVOXoB() ? this.f21907Cixm : this.f21894RSAaYbLdHg;
            this.f21926OXoBRSAa = m24145qkFVOXoB() ? 1.0f : m24098eUzyhK(this.f21930qkFVOXoB, this.f21949zyhKq, f, this.f21914LdHgwGPDjtfZ) / this.f21930qkFVOXoB;
            if (!m24145qkFVOXoB()) {
                fWidth = fWidth2;
            }
            typeface = this.f21950AaYbLdHgwGPDjtfZ;
            fWidth2 = fWidth;
        } else {
            float f4 = this.f21930qkFVOXoB;
            float f5 = this.f21894RSAaYbLdHg;
            typeface = this.f21913VOXoBRSAa;
            if (m24099ZsNJMlCixm(f, 0.0f)) {
                this.f21926OXoBRSAa = 1.0f;
            } else {
                this.f21926OXoBRSAa = m24098eUzyhK(this.f21930qkFVOXoB, this.f21949zyhKq, f, this.f21914LdHgwGPDjtfZ) / this.f21930qkFVOXoB;
            }
            float f6 = this.f21949zyhKq / this.f21930qkFVOXoB;
            float f7 = fWidth2 * f6;
            if (!z && !this.f21936ixm && f7 > fWidth && m24145qkFVOXoB()) {
                fWidth2 = Math.min(fWidth / f6, fWidth2);
            }
            f2 = f4;
            f3 = f5;
        }
        int i = f < 0.5f ? this.f21910AaYbLdH : this.f21964oBRSAaYb;
        boolean z2 = false;
        if (fWidth2 > 0.0f) {
            boolean z3 = this.f21940YbLdHgw != f2;
            boolean z4 = this.f21918kFVOXoBRSAaY != f3;
            boolean z5 = this.f21960jtfZsNJMlC != typeface;
            StaticLayout staticLayout = this.f21955JMlC;
            boolean z6 = z3 || z4 || (staticLayout != null && (fWidth2 > ((float) staticLayout.getWidth()) ? 1 : (fWidth2 == ((float) staticLayout.getWidth()) ? 0 : -1)) != 0) || z5 || (this.f21911zyhKq != i) || this.f21959Cixm;
            this.f21940YbLdHgw = f2;
            this.f21918kFVOXoBRSAaY = f3;
            this.f21960jtfZsNJMlC = typeface;
            this.f21959Cixm = false;
            this.f21911zyhKq = i;
            this.f21925x6428a58a.setLinearText(this.f21926OXoBRSAa != 1.0f);
            z2 = z6;
        }
        if (this.f21933Cixm == null || z2) {
            this.f21925x6428a58a.setTextSize(this.f21940YbLdHgw);
            this.f21925x6428a58a.setTypeface(this.f21960jtfZsNJMlC);
            this.f21925x6428a58a.setLetterSpacing(this.f21918kFVOXoBRSAaY);
            this.f21916XoBRSAaYbLdHgw = m24155jtfZsNJMlC(this.f21912EcrQTnpuWeU);
            StaticLayout staticLayoutM24113fZsNJMl = m24113fZsNJMl(m24140xm() ? i : 1, this.f21925x6428a58a, this.f21912EcrQTnpuWeU, fWidth2 * (m24145qkFVOXoB() ? 1.0f : this.f21926OXoBRSAa), this.f21916XoBRSAaYbLdHgw);
            this.f21955JMlC = staticLayoutM24113fZsNJMl;
            this.f21933Cixm = staticLayoutM24113fZsNJMl.getText();
        }
    }

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public void m24119AaYbLdH(TimeInterpolator timeInterpolator) {
        this.f21914LdHgwGPDjtfZ = timeInterpolator;
        m24117OXoBRS();
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public void m24120zyhKq(int i, int i2, int i3, int i4) {
        if (m24101VOXoBRSAaYb(this.f21941puWeUzyhK, i, i2, i3, i4)) {
            return;
        }
        this.f21941puWeUzyhK.set(i, i2, i3, i4);
        this.f21959Cixm = true;
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final boolean m24121EcrQTnpuWeU() {
        return this.f21942zyhKqkFVOX.getLayoutDirection() == 1;
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public float m24122VOXoBRSAa() {
        m24126zyhKqkFVO(this.f21948ixm);
        return -this.f21948ixm.ascent();
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public void m24123LdHgwGPDjtfZ(int i) {
        if (this.f21896DjtfZs != i) {
            this.f21896DjtfZs = i;
            m24117OXoBRS();
        }
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public float m24124RSAaY() {
        return this.f21892EcrQTnpuWeUzy;
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final boolean m24125XoBRSAaYbLdHgw(CharSequence charSequence, boolean z) {
        return (z ? TextDirectionHeuristicsCompat.f5225RSAaYb : TextDirectionHeuristicsCompat.f5226ixm).isRtl(charSequence, 0, charSequence.length());
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final void m24126zyhKqkFVO(TextPaint textPaint) {
        textPaint.setTextSize(this.f21930qkFVOXoB);
        textPaint.setTypeface(this.f21913VOXoBRSAa);
        textPaint.setLetterSpacing(this.f21894RSAaYbLdHg);
    }

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public final boolean m24127kFVOXoBRSAaY(Typeface typeface) {
        C1704puWeUz c1704puWeUz = this.f21917zyhKqkFVO;
        if (c1704puWeUz != null) {
            c1704puWeUz.m23086ixm();
        }
        if (this.f21946LdHgwGPDjtfZsNJM == typeface) {
            return false;
        }
        this.f21946LdHgwGPDjtfZsNJM = typeface;
        Typeface typefaceM17262EcrQTnpuWeUzy = Dn.m17262EcrQTnpuWeUzy(this.f21942zyhKqkFVOX.getContext().getResources().getConfiguration(), typeface);
        this.f21915RSAaY = typefaceM17262EcrQTnpuWeUzy;
        if (typefaceM17262EcrQTnpuWeUzy == null) {
            typefaceM17262EcrQTnpuWeUzy = this.f21946LdHgwGPDjtfZsNJM;
        }
        this.f21913VOXoBRSAa = typefaceM17262EcrQTnpuWeUzy;
        return true;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final int m24128lCixm(ColorStateList colorStateList) {
        if (colorStateList == null) {
            return 0;
        }
        int[] iArr = this.f21927YbLdHgwGPDjtfZsN;
        return iArr != null ? colorStateList.getColorForState(iArr, 0) : colorStateList.getDefaultColor();
    }

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public void m24129SAaYbLdH(int i) {
        if (i != this.f21910AaYbLdH) {
            this.f21910AaYbLdH = i;
            m24117OXoBRS();
        }
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public int m24130sNJMlCixm() {
        return this.f21956zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final float m24131DjtfZsNJMl(RectF rectF, int i, int i2) {
        if (i2 == 17 || (i2 & 7) == 1) {
            return (i / 2.0f) + (this.f21900EcrQTnpuW / 2.0f);
        }
        if ((i2 & 8388613) == 8388613 || (i2 & 5) == 5) {
            return this.f21916XoBRSAaYbLdHgw ? rectF.left + this.f21900EcrQTnpuW : this.f21941puWeUzyhK.right;
        }
        return this.f21916XoBRSAaYbLdHgw ? this.f21941puWeUzyhK.right : rectF.left + this.f21900EcrQTnpuW;
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public void m24132x6428a58a(int i) {
        Pl pl = new Pl(this.f21942zyhKqkFVOX.getContext(), i);
        if (pl.m18555fZsNJMl() != null) {
            this.f21906EcrQTnpuWeU = pl.m18555fZsNJMl();
        }
        if (pl.m18560YbLdHgwGPDjtfZsN() != 0.0f) {
            this.f21949zyhKq = pl.m18560YbLdHgwGPDjtfZsN();
        }
        ColorStateList colorStateList = pl.f17538ixm;
        if (colorStateList != null) {
            this.f21902 = colorStateList;
        }
        this.f21938YbLdHgwG = pl.f17534lCixm;
        this.f21893vIEcrQTnpuWeU = pl.f17532fZsNJMl;
        this.f21962tfZsNJMlCixm = pl.f17541YbLdHgwGPDjtfZsN;
        this.f21907Cixm = pl.f17537qkFVOXoB;
        C1704puWeUz c1704puWeUz = this.f21899lCixm;
        if (c1704puWeUz != null) {
            c1704puWeUz.m23086ixm();
        }
        this.f21899lCixm = new C1704puWeUz(new zyhKqkFVOX(), pl.m18566oBRSAaY());
        pl.m18559puWeUzyhK(this.f21942zyhKqkFVOX.getContext(), this.f21899lCixm);
        m24117OXoBRS();
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public void m24133OXoBRSAa(Configuration configuration) {
        if (Build.VERSION.SDK_INT >= 31) {
            Typeface typeface = this.f21937EcrQTnpuWeUz;
            if (typeface != null) {
                this.f21966hKqkFVOX = Dn.m17262EcrQTnpuWeUzy(configuration, typeface);
            }
            Typeface typeface2 = this.f21946LdHgwGPDjtfZsNJM;
            if (typeface2 != null) {
                this.f21915RSAaY = Dn.m17262EcrQTnpuWeUzy(configuration, typeface2);
            }
            Typeface typeface3 = this.f21966hKqkFVOX;
            if (typeface3 == null) {
                typeface3 = this.f21937EcrQTnpuWeUz;
            }
            this.f21950AaYbLdHgwGPDjtfZ = typeface3;
            Typeface typeface4 = this.f21915RSAaY;
            if (typeface4 == null) {
                typeface4 = this.f21946LdHgwGPDjtfZsNJM;
            }
            this.f21913VOXoBRSAa = typeface4;
            m24114xb13f1487(true);
        }
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public void m24134YbLdHgwGPDjtfZsN(Rect rect) {
        m24120zyhKq(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public void m24135RSAaYbLdHgwGP(RectF rectF, int i, int i2) {
        this.f21916XoBRSAaYbLdHgw = m24155jtfZsNJMlC(this.f21912EcrQTnpuWeU);
        rectF.left = Math.max(m24158OXoBRSAaYbL(i, i2), this.f21941puWeUzyhK.left);
        rectF.top = this.f21941puWeUzyhK.top;
        rectF.right = Math.min(m24131DjtfZsNJMl(rectF, i, i2), this.f21941puWeUzyhK.right);
        rectF.bottom = this.f21941puWeUzyhK.top + m24160zyhKqkFVOX();
        if (this.f21955JMlC == null || m24145qkFVOXoB()) {
            return;
        }
        StaticLayout staticLayout = this.f21955JMlC;
        float lineWidth = staticLayout.getLineWidth(staticLayout.getLineCount() - 1) * (this.f21949zyhKq / this.f21930qkFVOXoB);
        if (this.f21916XoBRSAaYbLdHgw) {
            rectF.left = rectF.right - lineWidth;
        } else {
            rectF.right = rectF.left + lineWidth;
        }
    }

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public void m24136Cixm(Rect rect) {
        m24103vIEcrQTnpuWeU(rect.left, rect.top, rect.right, rect.bottom);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public float m24137qkFVOXoB() {
        m24163jtfZsNJMlC(this.f21948ixm);
        return (-this.f21948ixm.ascent()) + this.f21948ixm.descent();
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public void m24138sNJMlCixm(ColorStateList colorStateList) {
        if (this.f21906EcrQTnpuWeU == colorStateList && this.f21928RSAaYbLdHgwGP == colorStateList) {
            return;
        }
        this.f21906EcrQTnpuWeU = colorStateList;
        this.f21928RSAaYbLdHgwGP = colorStateList;
        m24117OXoBRS();
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final boolean m24139Cixm() {
        ColorStateList colorStateList = this.f21906EcrQTnpuWeU;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f21928RSAaYbLdHgwGP;
        return colorStateList2 != null && colorStateList2.isStateful();
    }

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public final boolean m24140xm() {
        if (this.f21910AaYbLdH > 1 || this.f21964oBRSAaYb > 1) {
            return !this.f21916XoBRSAaYbLdHgw || this.f21936ixm;
        }
        return false;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public int m24141ixm() {
        return m24128lCixm(this.f21906EcrQTnpuWeU);
    }

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public final void m24142ixm() {
        m24157qkFVOXoBRSAaY(this.f21892EcrQTnpuWeUzy);
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public float m24143EcrQTnpuWeUz() {
        int i = this.f21963oBRSAaYbLdHgwGPD;
        return i != -1 ? i : m24122VOXoBRSAa();
    }

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public final boolean m24144YbLdHgwG(Typeface typeface) {
        C1704puWeUz c1704puWeUz = this.f21899lCixm;
        if (c1704puWeUz != null) {
            c1704puWeUz.m23086ixm();
        }
        if (this.f21937EcrQTnpuWeUz == typeface) {
            return false;
        }
        this.f21937EcrQTnpuWeUz = typeface;
        Typeface typefaceM17262EcrQTnpuWeUzy = Dn.m17262EcrQTnpuWeUzy(this.f21942zyhKqkFVOX.getContext().getResources().getConfiguration(), typeface);
        this.f21966hKqkFVOX = typefaceM17262EcrQTnpuWeUzy;
        if (typefaceM17262EcrQTnpuWeUzy == null) {
            typefaceM17262EcrQTnpuWeUzy = this.f21937EcrQTnpuWeUz;
        }
        this.f21950AaYbLdHgwGPDjtfZ = typefaceM17262EcrQTnpuWeUzy;
        return true;
    }

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public final boolean m24145qkFVOXoB() {
        return this.f21964oBRSAaYb == 1;
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final float m24146YbLdHgw(TextPaint textPaint, CharSequence charSequence) {
        return textPaint.measureText(charSequence, 0, charSequence.length());
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final void m24147puWeUzyhK(float f) {
        m24118lCixm(f, false);
    }

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public final void m24148zyhK(float f) {
        this.f21965jtfZsNJMl = f;
        this.f21942zyhKqkFVOX.postInvalidateOnAnimation();
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public void m24149YbLdHgwGPDjtfZsN(Canvas canvas) {
        int iSave = canvas.save();
        if (this.f21933Cixm == null || this.f21904fZsNJMl.width() <= 0.0f || this.f21904fZsNJMl.height() <= 0.0f) {
            return;
        }
        this.f21925x6428a58a.setTextSize(this.f21940YbLdHgw);
        float f = this.f21952xm;
        float f2 = this.f21923sNJMlCixm;
        float f3 = this.f21926OXoBRSAa;
        if (f3 != 1.0f && !this.f21936ixm) {
            canvas.scale(f3, f3, f, f2);
        }
        if (m24140xm() && m24145qkFVOXoB() && (!this.f21936ixm || this.f21892EcrQTnpuWeUzy > this.f21957oBRSAaY)) {
            m24105DjtfZs(canvas, this.f21952xm - this.f21955JMlC.getLineStart(0), f2);
        } else {
            canvas.translate(f, f2);
            this.f21955JMlC.draw(canvas);
        }
        canvas.restoreToCount(iSave);
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final Layout.Alignment m24150LdHgwGPDjtfZsNJM() {
        int absoluteGravity = Gravity.getAbsoluteGravity(this.f21944YbLdHgwGPDjtfZsN, this.f21916XoBRSAaYbLdHgw ? 1 : 0) & 7;
        if (absoluteGravity == 1) {
            return Layout.Alignment.ALIGN_CENTER;
        }
        if (absoluteGravity != 5) {
            return this.f21916XoBRSAaYbLdHgw ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        }
        return this.f21916XoBRSAaYbLdHgw ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE;
    }

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public void m24151MlCixm(float f) {
        if (this.f21894RSAaYbLdHg != f) {
            this.f21894RSAaYbLdHg = f;
            m24117OXoBRS();
        }
    }

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public final void m24152ixm(float f) {
        this.f21897hKqkFVOXoB = f;
        this.f21942zyhKqkFVOX.postInvalidateOnAnimation();
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public float m24153zyhKq() {
        m24163jtfZsNJMlC(this.f21948ixm);
        return -this.f21948ixm.ascent();
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public int m24154AaYbLdHgwGPDjtfZ() {
        return this.f21910AaYbLdH;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final boolean m24155jtfZsNJMlC(CharSequence charSequence) {
        boolean zM24121EcrQTnpuWeU = m24121EcrQTnpuWeU();
        return this.f21920eUzyhK ? m24125XoBRSAaYbLdHgw(charSequence, zM24121EcrQTnpuWeU) : zM24121EcrQTnpuWeU;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final int m24156xm() {
        return m24128lCixm(this.f21928RSAaYbLdHgwGP);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m24157qkFVOXoBRSAaY(float f) {
        float f2;
        m24108lCixm(f);
        if (!this.f21936ixm) {
            this.f21952xm = m24098eUzyhK(this.f21935ixm, this.f21919lCixm, f, this.f21961Cixm);
            this.f21923sNJMlCixm = m24098eUzyhK(this.f21954OXoBRSAaYbL, this.f21924DjtfZsNJMl, f, this.f21961Cixm);
            m24109EcrQTnpuW(f);
            f2 = f;
        } else if (f < this.f21957oBRSAaY) {
            this.f21952xm = this.f21935ixm;
            this.f21923sNJMlCixm = this.f21954OXoBRSAaYbL;
            m24109EcrQTnpuW(0.0f);
            f2 = 0.0f;
        } else {
            this.f21952xm = this.f21919lCixm;
            this.f21923sNJMlCixm = this.f21924DjtfZsNJMl - Math.max(0, this.f21951jtfZsNJMlC);
            m24109EcrQTnpuW(1.0f);
            f2 = 1.0f;
        }
        TimeInterpolator timeInterpolator = AbstractC2237xd714511d.f22985EcrQTnpuWeUzy;
        m24152ixm(1.0f - m24098eUzyhK(0.0f, 1.0f, 1.0f - f, timeInterpolator));
        m24148zyhK(m24098eUzyhK(1.0f, 0.0f, f, timeInterpolator));
        if (this.f21906EcrQTnpuWeU != this.f21928RSAaYbLdHgwGP) {
            this.f21925x6428a58a.setColor(m24100zyhKqkFVOX(m24156xm(), m24141ixm(), f2));
        } else {
            this.f21925x6428a58a.setColor(m24141ixm());
        }
        float f3 = this.f21907Cixm;
        float f4 = this.f21894RSAaYbLdHg;
        if (f3 != f4) {
            this.f21925x6428a58a.setLetterSpacing(m24098eUzyhK(f4, f3, f, timeInterpolator));
        } else {
            this.f21925x6428a58a.setLetterSpacing(f3);
        }
        this.f21908OXoBRS = m24098eUzyhK(this.f21929Cixm, this.f21962tfZsNJMlCixm, f, null);
        this.f21905xb13f1487 = m24098eUzyhK(this.f21947MlCixm, this.f21938YbLdHgwG, f, null);
        this.f21958VOXoBRSAaYb = m24098eUzyhK(this.f21921SAaYbLdH, this.f21893vIEcrQTnpuWeU, f, null);
        int iM24100zyhKqkFVOX = m24100zyhKqkFVOX(m24128lCixm(this.f21943zyhK), m24128lCixm(this.f21902), f);
        this.f21932sNJMlCixm = iM24100zyhKqkFVOX;
        this.f21925x6428a58a.setShadowLayer(this.f21908OXoBRS, this.f21905xb13f1487, this.f21958VOXoBRSAaYb, iM24100zyhKqkFVOX);
        if (this.f21936ixm) {
            this.f21925x6428a58a.setAlpha((int) (m24110RSAaYb(f) * this.f21925x6428a58a.getAlpha()));
            if (Build.VERSION.SDK_INT >= 31) {
                TextPaint textPaint = this.f21925x6428a58a;
                textPaint.setShadowLayer(this.f21908OXoBRS, this.f21905xb13f1487, this.f21958VOXoBRSAaYb, AbstractC0827k5.m20610zyhKqkFVOX(this.f21932sNJMlCixm, textPaint.getAlpha()));
            }
        }
        this.f21942zyhKqkFVOX.postInvalidateOnAnimation();
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final float m24158OXoBRSAaYbL(int i, int i2) {
        if (i2 == 17 || (i2 & 7) == 1) {
            return (i / 2.0f) - (this.f21900EcrQTnpuW / 2.0f);
        }
        if ((i2 & 8388613) == 8388613 || (i2 & 5) == 5) {
            return this.f21916XoBRSAaYbLdHgw ? this.f21941puWeUzyhK.left : this.f21941puWeUzyhK.right - this.f21900EcrQTnpuW;
        }
        return this.f21916XoBRSAaYbLdHgw ? this.f21941puWeUzyhK.right - this.f21900EcrQTnpuW : this.f21941puWeUzyhK.left;
    }

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public void m24159JMlC(float f) {
        float fM4521zyhKqkFVOX = MathUtils.m4521zyhKqkFVOX(f, 0.0f, 1.0f);
        if (fM4521zyhKqkFVOX != this.f21892EcrQTnpuWeUzy) {
            this.f21892EcrQTnpuWeUzy = fM4521zyhKqkFVOX;
            m24142ixm();
        }
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public float m24160zyhKqkFVOX() {
        int i = this.f21931HgwGPDjtf;
        return i != -1 ? i : m24153zyhKq();
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public final float m24161oBRSAaY() {
        float f = this.f21901RSAaYb;
        return f + ((1.0f - f) * 0.5f);
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public void m24162Cixm(int i) {
        if (i != this.f21964oBRSAaYb) {
            this.f21964oBRSAaYb = i;
            m24117OXoBRS();
        }
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final void m24163jtfZsNJMlC(TextPaint textPaint) {
        textPaint.setTextSize(this.f21949zyhKq);
        textPaint.setTypeface(this.f21950AaYbLdHgwGPDjtfZ);
        textPaint.setLetterSpacing(this.f21907Cixm);
    }

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public void m24164Cixm(ColorStateList colorStateList) {
        if (this.f21906EcrQTnpuWeU != colorStateList) {
            this.f21906EcrQTnpuWeU = colorStateList;
            m24117OXoBRS();
        }
    }

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public void m24165tfZsNJMlCixm(Typeface typeface) {
        if (m24144YbLdHgwG(typeface)) {
            m24117OXoBRS();
        }
    }

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public void m24166oBRSAaYb(Typeface typeface) {
        boolean zM24144YbLdHgwG = m24144YbLdHgwG(typeface);
        boolean zM24127kFVOXoBRSAaY = m24127kFVOXoBRSAaY(typeface);
        if (zM24144YbLdHgwG || zM24127kFVOXoBRSAaY) {
            m24117OXoBRS();
        }
    }

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public final boolean m24167jtfZsNJMl(int[] iArr) {
        this.f21927YbLdHgwGPDjtfZsN = iArr;
        if (!m24139Cixm()) {
            return false;
        }
        m24117OXoBRS();
        return true;
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public float m24168hKqkFVOX() {
        m24126zyhKqkFVO(this.f21948ixm);
        return (-this.f21948ixm.ascent()) + this.f21948ixm.descent();
    }
}
