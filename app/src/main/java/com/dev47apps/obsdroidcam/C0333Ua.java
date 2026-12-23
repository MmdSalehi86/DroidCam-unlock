package com.dev47apps.obsdroidcam;

import com.applovin.shadow.okhttp3.internal.ws.RealWebSocket;
import java.net.Proxy;
import java.net.ProxySelector;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Ua, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public class C0333Ua implements InterfaceC2377fZsNJMl.zyhKqkFVOX, Cloneable {

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public final long f17885vIEcrQTnpuWeU;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final boolean f17886lCixm;

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public final C0345Vf f17887;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final SSLSocketFactory f17888xb13f1487;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final SocketFactory f17889OXoBRS;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public final List f17890zyhKq;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final InterfaceC1608Cixm f17891EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final List f17892VOXoBRSAa;

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public final int f17893LdHgwGPDjtfZ;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final List f17894RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final InterfaceC2505RSAaYbLdHgwGPDjt f17895XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final kFVOXo f17896zyhKqkFVO;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final Proxy f17897eUzyhK;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final boolean f17898ZsNJMlCixm;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public final AbstractC2099XoBRSAaYbLdHgw f17899x6428a58a;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final ProxySelector f17900OXoBRSAa;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public final HostnameVerifier f17901YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final List f17902sNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final C1869x8c2bc7ca f17903Cixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final C2386RSAaYbLdH f17904EcrQTnpuWeUz;

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public final int f17905YbLdHgwG;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final kFVOXo f17906YbLdHgw;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final AbstractC1855LdHgwGPDjtfZsNJMl.ixm f17907LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public final int f17908ixm;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final X509TrustManager f17909VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public final C2217QTnpuWeUzyhK f17910Cixm;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final boolean f17911jtfZsNJMlC;

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public final int f17912Cixm;

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public final int f17913tfZsNJMlCixm;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final HgwGPDjtfZsN f17914hKqkFVOX;

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public static final EcrQTnpuWeUzy f17883Cixm = new EcrQTnpuWeUzy(null);

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public static final List f17884MlCixm = Jp.m17818sNJMlCixm(EnumC0350Wd.HTTP_2, EnumC0350Wd.HTTP_1_1);

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public static final List f17882SAaYbLdH = Jp.m17818sNJMlCixm(C1992oBRSAa.f22150lCixm, C1992oBRSAa.f22152YbLdHgwGPDjtfZsN);

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Ua$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public static final class EcrQTnpuWeUzy {
        public /* synthetic */ EcrQTnpuWeUzy(AbstractC2384x95afd76d abstractC2384x95afd76d) {
            this();
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final List m18986EcrQTnpuWeUzy() {
            return C0333Ua.f17884MlCixm;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final List m18987zyhKqkFVOX() {
            return C0333Ua.f17882SAaYbLdH;
        }

        public EcrQTnpuWeUzy() {
        }
    }

    /* JADX INFO: renamed from: com.dev47apps.obsdroidcam.Ua$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public static final class zyhKqkFVOX {

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public InterfaceC2505RSAaYbLdHgwGPDjt f17916DjtfZs;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public InterfaceC1608Cixm f17918fZsNJMl;

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public SocketFactory f17919EcrQTnpuWeU;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public boolean f17920lCixm;

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public int f17921VOXoBRSAa;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public int f17922RSAaY;

        /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
        public HostnameVerifier f17923lCixm;

        /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
        public AbstractC2099XoBRSAaYbLdHgw f17924sNJMlCixm;

        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
        public List f17925DjtfZsNJMl;

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public kFVOXo f17926RSAaYbLdHgwGP;

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public Proxy f17927qkFVOXoB;

        /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
        public List f17928ixm;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public int f17930EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public boolean f17931puWeUzyhK;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public C1869x8c2bc7ca f17933YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public long f17934LdHgwGPDjtfZsNJM;

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public ProxySelector f17935zyhKq;

        /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
        public int f17936AaYbLdHgwGPDjtfZ;

        /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
        public C2217QTnpuWeUzyhK f17938xm;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public kFVOXo f17939qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public X509TrustManager f17940OXoBRSAaYbL;

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public SSLSocketFactory f17941zyhKqkFVOX;

        /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
        public C0345Vf f17943jtfZsNJMlC;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public int f17944hKqkFVOX;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public HgwGPDjtfZsN f17932zyhKqkFVOX = new HgwGPDjtfZsN();

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public C2386RSAaYbLdH f17915EcrQTnpuWeUzy = new C2386RSAaYbLdH();

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final List f17929ixm = new ArrayList();

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final List f17917RSAaYb = new ArrayList();

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public AbstractC1855LdHgwGPDjtfZsNJMl.ixm f17942oBRSAaY = Jp.m17841qkFVOXoBRSAaY(AbstractC1855LdHgwGPDjtfZsNJMl.f21695EcrQTnpuWeUzy);

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public boolean f17937jtfZsNJMlC = true;

        public zyhKqkFVOX() {
            kFVOXo kfvoxo = kFVOXo.f20946EcrQTnpuWeUzy;
            this.f17939qkFVOXoBRSAaY = kfvoxo;
            this.f17931puWeUzyhK = true;
            this.f17920lCixm = true;
            this.f17918fZsNJMl = InterfaceC1608Cixm.f20838EcrQTnpuWeUzy;
            this.f17916DjtfZs = InterfaceC2505RSAaYbLdHgwGPDjt.f23484EcrQTnpuWeUzy;
            this.f17926RSAaYbLdHgwGP = kfvoxo;
            SocketFactory socketFactory = SocketFactory.getDefault();
            N.m18281oBRSAaY(socketFactory, "getDefault()");
            this.f17919EcrQTnpuWeU = socketFactory;
            EcrQTnpuWeUzy ecrQTnpuWeUzy = C0333Ua.f17883Cixm;
            this.f17925DjtfZsNJMl = ecrQTnpuWeUzy.m18987zyhKqkFVOX();
            this.f17928ixm = ecrQTnpuWeUzy.m18986EcrQTnpuWeUzy();
            this.f17923lCixm = C0318Sa.f17708zyhKqkFVOX;
            this.f17938xm = C2217QTnpuWeUzyhK.f22937RSAaYb;
            this.f17944hKqkFVOX = 10000;
            this.f17930EcrQTnpuWeUz = 10000;
            this.f17921VOXoBRSAa = 10000;
            this.f17934LdHgwGPDjtfZsNJM = RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final zyhKqkFVOX m18988EcrQTnpuWeUzy(I i) {
            N.m18278jtfZsNJMlC(i, "interceptor");
            m19018EcrQTnpuWeUz().add(i);
            return this;
        }

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public final AbstractC2099XoBRSAaYbLdHgw m18989DjtfZs() {
            return this.f17924sNJMlCixm;
        }

        /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
        public final int m18990lCixm() {
            return this.f17930EcrQTnpuWeUz;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final zyhKqkFVOX m18991RSAaYb(C1869x8c2bc7ca c1869x8c2bc7ca) {
            m19014sNJMlCixm(c1869x8c2bc7ca);
            return this;
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public final C1869x8c2bc7ca m18992fZsNJMl() {
            return this.f17933YbLdHgwGPDjtfZsN;
        }

        /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
        public final zyhKqkFVOX m18993xb13f1487(long j, TimeUnit timeUnit) {
            N.m18278jtfZsNJMlC(timeUnit, "unit");
            m19000LdHgwGPDjtfZ(Jp.m17834YbLdHgwGPDjtfZsN("timeout", j, timeUnit));
            return this;
        }

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public final List m18994EcrQTnpuWeU() {
            return this.f17925DjtfZsNJMl;
        }

        /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
        public final zyhKqkFVOX m18995OXoBRS(ProxySelector proxySelector) {
            N.m18278jtfZsNJMlC(proxySelector, "proxySelector");
            if (!N.m18265EcrQTnpuWeUzy(proxySelector, m19003zyhKqkFVO())) {
                m19019YbLdHgwG(null);
            }
            m19037Cixm(proxySelector);
            return this;
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final kFVOXo m18996lCixm() {
            return this.f17939qkFVOXoBRSAaY;
        }

        /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
        public final void m18997zyhKq(int i) {
            this.f17944hKqkFVOX = i;
        }

        /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
        public final C0345Vf m18998EcrQTnpuWeU() {
            return this.f17943jtfZsNJMlC;
        }

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public final int m18999VOXoBRSAa() {
            return this.f17922RSAaY;
        }

        /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
        public final void m19000LdHgwGPDjtfZ(int i) {
            this.f17930EcrQTnpuWeUz = i;
        }

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public final List m19001RSAaY() {
            return this.f17928ixm;
        }

        /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
        public final SSLSocketFactory m19002XoBRSAaYbLdHgw() {
            return this.f17941zyhKqkFVOX;
        }

        /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
        public final ProxySelector m19003zyhKqkFVO() {
            return this.f17935zyhKq;
        }

        /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
        public final boolean m19004lCixm() {
            return this.f17931puWeUzyhK;
        }

        /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
        public final int m19005eUzyhK() {
            return this.f17921VOXoBRSAa;
        }

        /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
        public final boolean m19006ZsNJMlCixm() {
            return this.f17937jtfZsNJMlC;
        }

        /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
        public final HostnameVerifier m19007sNJMlCixm() {
            return this.f17923lCixm;
        }

        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
        public final InterfaceC2505RSAaYbLdHgwGPDjt m19008DjtfZsNJMl() {
            return this.f17916DjtfZs;
        }

        /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
        public final void m19009x6428a58a(boolean z) {
            this.f17920lCixm = z;
        }

        /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
        public final X509TrustManager m19010OXoBRSAa() {
            return this.f17940OXoBRSAaYbL;
        }

        /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
        public final void m19011YbLdHgwGPDjtfZsN(HgwGPDjtfZsN hgwGPDjtfZsN) {
            N.m18278jtfZsNJMlC(hgwGPDjtfZsN, "<set-?>");
            this.f17932zyhKqkFVOX = hgwGPDjtfZsN;
        }

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public final C2386RSAaYbLdH m19012RSAaYbLdHgwGP() {
            return this.f17915EcrQTnpuWeUzy;
        }

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public final C2217QTnpuWeUzyhK m19013qkFVOXoB() {
            return this.f17938xm;
        }

        /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
        public final void m19014sNJMlCixm(C1869x8c2bc7ca c1869x8c2bc7ca) {
            this.f17933YbLdHgwGPDjtfZsN = c1869x8c2bc7ca;
        }

        /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
        public final SocketFactory m19015Cixm() {
            return this.f17919EcrQTnpuWeU;
        }

        /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
        public final AbstractC1855LdHgwGPDjtfZsNJMl.ixm m19016ixm() {
            return this.f17942oBRSAaY;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final C0333Ua m19017ixm() {
            return new C0333Ua(this);
        }

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final List m19018EcrQTnpuWeUz() {
            return this.f17917RSAaYb;
        }

        /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
        public final void m19019YbLdHgwG(C0345Vf c0345Vf) {
            this.f17943jtfZsNJMlC = c0345Vf;
        }

        /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
        public final zyhKqkFVOX m19020YbLdHgw(List list) {
            N.m18278jtfZsNJMlC(list, "protocols");
            List listM25178jtfZsNJMl = AbstractC2183aYbLdHgw.m25178jtfZsNJMl(list);
            EnumC0350Wd enumC0350Wd = EnumC0350Wd.H2_PRIOR_KNOWLEDGE;
            if (!listM25178jtfZsNJMl.contains(enumC0350Wd) && !listM25178jtfZsNJMl.contains(EnumC0350Wd.HTTP_1_1)) {
                throw new IllegalArgumentException(N.m18266DjtfZs("protocols must contain h2_prior_knowledge or http/1.1: ", listM25178jtfZsNJMl).toString());
            }
            if (listM25178jtfZsNJMl.contains(enumC0350Wd) && listM25178jtfZsNJMl.size() > 1) {
                throw new IllegalArgumentException(N.m18266DjtfZs("protocols containing h2_prior_knowledge cannot use other protocols: ", listM25178jtfZsNJMl).toString());
            }
            if (listM25178jtfZsNJMl.contains(EnumC0350Wd.HTTP_1_0)) {
                throw new IllegalArgumentException(N.m18266DjtfZs("protocols must not contain http/1.0: ", listM25178jtfZsNJMl).toString());
            }
            if (listM25178jtfZsNJMl.contains(null)) {
                throw new IllegalArgumentException("protocols must not contain null");
            }
            listM25178jtfZsNJMl.remove(EnumC0350Wd.SPDY_3);
            if (!N.m18265EcrQTnpuWeUzy(listM25178jtfZsNJMl, m19001RSAaY())) {
                m19019YbLdHgwG(null);
            }
            List listUnmodifiableList = Collections.unmodifiableList(listM25178jtfZsNJMl);
            N.m18281oBRSAaY(listUnmodifiableList, "unmodifiableList(protocolsCopy)");
            m19025ixm(listUnmodifiableList);
            return this;
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final zyhKqkFVOX m19021puWeUzyhK(boolean z) {
            m19009x6428a58a(z);
            return this;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final zyhKqkFVOX m19022zyhKqkFVOX(I i) {
            N.m18278jtfZsNJMlC(i, "interceptor");
            m19027AaYbLdHgwGPDjtfZ().add(i);
            return this;
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public final int m19023YbLdHgwGPDjtfZsN() {
            return this.f17936AaYbLdHgwGPDjtfZ;
        }

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public final Proxy m19024LdHgwGPDjtfZsNJM() {
            return this.f17927qkFVOXoB;
        }

        /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
        public final void m19025ixm(List list) {
            N.m18278jtfZsNJMlC(list, "<set-?>");
            this.f17928ixm = list;
        }

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public final int m19026zyhKq() {
            return this.f17944hKqkFVOX;
        }

        /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
        public final List m19027AaYbLdHgwGPDjtfZ() {
            return this.f17929ixm;
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public final zyhKqkFVOX m19028jtfZsNJMlC(HgwGPDjtfZsN hgwGPDjtfZsN) {
            N.m18278jtfZsNJMlC(hgwGPDjtfZsN, "dispatcher");
            m19011YbLdHgwGPDjtfZsN(hgwGPDjtfZsN);
            return this;
        }

        /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
        public final boolean m19029xm() {
            return this.f17920lCixm;
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final zyhKqkFVOX m19030qkFVOXoBRSAaY(boolean z) {
            m19035Cixm(z);
            return this;
        }

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public final HgwGPDjtfZsN m19031OXoBRSAaYbL() {
            return this.f17932zyhKqkFVOX;
        }

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public final InterfaceC1608Cixm m19032zyhKqkFVOX() {
            return this.f17918fZsNJMl;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public final zyhKqkFVOX m19033oBRSAaY(long j, TimeUnit timeUnit) {
            N.m18278jtfZsNJMlC(timeUnit, "unit");
            m18997zyhKq(Jp.m17834YbLdHgwGPDjtfZsN("timeout", j, timeUnit));
            return this;
        }

        /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
        public final zyhKqkFVOX m19034VOXoBRSAaYb(boolean z) {
            m19038tfZsNJMlCixm(z);
            return this;
        }

        /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
        public final void m19035Cixm(boolean z) {
            this.f17931puWeUzyhK = z;
        }

        /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
        public final kFVOXo m19036jtfZsNJMlC() {
            return this.f17926RSAaYbLdHgwGP;
        }

        /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
        public final void m19037Cixm(ProxySelector proxySelector) {
            this.f17935zyhKq = proxySelector;
        }

        /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
        public final void m19038tfZsNJMlCixm(boolean z) {
            this.f17937jtfZsNJMlC = z;
        }

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final long m19039hKqkFVOX() {
            return this.f17934LdHgwGPDjtfZsNJM;
        }
    }

    public C0333Ua(zyhKqkFVOX zyhkqkfvox) throws NoSuchAlgorithmException, KeyStoreException {
        ProxySelector proxySelectorM19003zyhKqkFVO;
        N.m18278jtfZsNJMlC(zyhkqkfvox, "builder");
        this.f17914hKqkFVOX = zyhkqkfvox.m19031OXoBRSAaYbL();
        this.f17904EcrQTnpuWeUz = zyhkqkfvox.m19012RSAaYbLdHgwGP();
        this.f17892VOXoBRSAa = Jp.m17846Cixm(zyhkqkfvox.m19027AaYbLdHgwGPDjtfZ());
        this.f17894RSAaY = Jp.m17846Cixm(zyhkqkfvox.m19018EcrQTnpuWeUz());
        this.f17907LdHgwGPDjtfZsNJM = zyhkqkfvox.m19016ixm();
        this.f17911jtfZsNJMlC = zyhkqkfvox.m19006ZsNJMlCixm();
        this.f17896zyhKqkFVO = zyhkqkfvox.m18996lCixm();
        this.f17886lCixm = zyhkqkfvox.m19004lCixm();
        this.f17898ZsNJMlCixm = zyhkqkfvox.m19029xm();
        this.f17891EcrQTnpuWeU = zyhkqkfvox.m19032zyhKqkFVOX();
        this.f17903Cixm = zyhkqkfvox.m18992fZsNJMl();
        this.f17895XoBRSAaYbLdHgw = zyhkqkfvox.m19008DjtfZsNJMl();
        this.f17897eUzyhK = zyhkqkfvox.m19024LdHgwGPDjtfZsNJM();
        if (zyhkqkfvox.m19024LdHgwGPDjtfZsNJM() != null) {
            proxySelectorM19003zyhKqkFVO = C0174Aa.f16490zyhKqkFVOX;
        } else {
            proxySelectorM19003zyhKqkFVO = zyhkqkfvox.m19003zyhKqkFVO();
            proxySelectorM19003zyhKqkFVO = proxySelectorM19003zyhKqkFVO == null ? ProxySelector.getDefault() : proxySelectorM19003zyhKqkFVO;
            if (proxySelectorM19003zyhKqkFVO == null) {
                proxySelectorM19003zyhKqkFVO = C0174Aa.f16490zyhKqkFVOX;
            }
        }
        this.f17900OXoBRSAa = proxySelectorM19003zyhKqkFVO;
        this.f17906YbLdHgw = zyhkqkfvox.m19036jtfZsNJMlC();
        this.f17889OXoBRS = zyhkqkfvox.m19015Cixm();
        List listM18994EcrQTnpuWeU = zyhkqkfvox.m18994EcrQTnpuWeU();
        this.f17902sNJMlCixm = listM18994EcrQTnpuWeU;
        this.f17890zyhKq = zyhkqkfvox.m19001RSAaY();
        this.f17901YbLdHgwGPDjtfZsN = zyhkqkfvox.m19007sNJMlCixm();
        this.f17908ixm = zyhkqkfvox.m19023YbLdHgwGPDjtfZsN();
        this.f17912Cixm = zyhkqkfvox.m19026zyhKq();
        this.f17893LdHgwGPDjtfZ = zyhkqkfvox.m18990lCixm();
        this.f17913tfZsNJMlCixm = zyhkqkfvox.m19005eUzyhK();
        this.f17905YbLdHgwG = zyhkqkfvox.m18999VOXoBRSAa();
        this.f17885vIEcrQTnpuWeU = zyhkqkfvox.m19039hKqkFVOX();
        C0345Vf c0345VfM18998EcrQTnpuWeU = zyhkqkfvox.m18998EcrQTnpuWeU();
        this.f17887 = c0345VfM18998EcrQTnpuWeU == null ? new C0345Vf() : c0345VfM18998EcrQTnpuWeU;
        if (AbstractC0361Ya.m19411zyhKqkFVOX(listM18994EcrQTnpuWeU) && listM18994EcrQTnpuWeU.isEmpty()) {
            this.f17888xb13f1487 = null;
            this.f17899x6428a58a = null;
            this.f17909VOXoBRSAaYb = null;
            this.f17910Cixm = C2217QTnpuWeUzyhK.f22937RSAaYb;
        } else {
            Iterator it = listM18994EcrQTnpuWeU.iterator();
            while (it.hasNext()) {
                if (((C1992oBRSAa) it.next()).m24416jtfZsNJMlC()) {
                    if (zyhkqkfvox.m19002XoBRSAaYbLdHgw() != null) {
                        this.f17888xb13f1487 = zyhkqkfvox.m19002XoBRSAaYbLdHgw();
                        AbstractC2099XoBRSAaYbLdHgw abstractC2099XoBRSAaYbLdHgwM18989DjtfZs = zyhkqkfvox.m18989DjtfZs();
                        N.m18273ixm(abstractC2099XoBRSAaYbLdHgwM18989DjtfZs);
                        this.f17899x6428a58a = abstractC2099XoBRSAaYbLdHgwM18989DjtfZs;
                        X509TrustManager x509TrustManagerM19010OXoBRSAa = zyhkqkfvox.m19010OXoBRSAa();
                        N.m18273ixm(x509TrustManagerM19010OXoBRSAa);
                        this.f17909VOXoBRSAaYb = x509TrustManagerM19010OXoBRSAa;
                        C2217QTnpuWeUzyhK c2217QTnpuWeUzyhKM19013qkFVOXoB = zyhkqkfvox.m19013qkFVOXoB();
                        N.m18273ixm(abstractC2099XoBRSAaYbLdHgwM18989DjtfZs);
                        this.f17910Cixm = c2217QTnpuWeUzyhKM19013qkFVOXoB.m25336oBRSAaY(abstractC2099XoBRSAaYbLdHgwM18989DjtfZs);
                    } else {
                        C0932mc.zyhKqkFVOX zyhkqkfvox2 = C0932mc.f19537zyhKqkFVOX;
                        X509TrustManager x509TrustManagerMo19743EcrQTnpuWeU = zyhkqkfvox2.m20782qkFVOXoBRSAaY().mo19743EcrQTnpuWeU();
                        this.f17909VOXoBRSAaYb = x509TrustManagerMo19743EcrQTnpuWeU;
                        C0932mc c0932mcM20782qkFVOXoBRSAaY = zyhkqkfvox2.m20782qkFVOXoBRSAaY();
                        N.m18273ixm(x509TrustManagerMo19743EcrQTnpuWeU);
                        this.f17888xb13f1487 = c0932mcM20782qkFVOXoBRSAaY.mo20767RSAaYbLdHgwGP(x509TrustManagerMo19743EcrQTnpuWeU);
                        AbstractC2099XoBRSAaYbLdHgw.zyhKqkFVOX zyhkqkfvox3 = AbstractC2099XoBRSAaYbLdHgw.f22503zyhKqkFVOX;
                        N.m18273ixm(x509TrustManagerMo19743EcrQTnpuWeU);
                        AbstractC2099XoBRSAaYbLdHgw abstractC2099XoBRSAaYbLdHgwM24724zyhKqkFVOX = zyhkqkfvox3.m24724zyhKqkFVOX(x509TrustManagerMo19743EcrQTnpuWeU);
                        this.f17899x6428a58a = abstractC2099XoBRSAaYbLdHgwM24724zyhKqkFVOX;
                        C2217QTnpuWeUzyhK c2217QTnpuWeUzyhKM19013qkFVOXoB2 = zyhkqkfvox.m19013qkFVOXoB();
                        N.m18273ixm(abstractC2099XoBRSAaYbLdHgwM24724zyhKqkFVOX);
                        this.f17910Cixm = c2217QTnpuWeUzyhKM19013qkFVOXoB2.m25336oBRSAaY(abstractC2099XoBRSAaYbLdHgwM24724zyhKqkFVOX);
                    }
                }
            }
            this.f17888xb13f1487 = null;
            this.f17899x6428a58a = null;
            this.f17909VOXoBRSAaYb = null;
            this.f17910Cixm = C2217QTnpuWeUzyhK.f22937RSAaYb;
        }
        m18964XoBRSAaYbLdHgw();
    }

    public Object clone() {
        return super.clone();
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public final C2386RSAaYbLdH m18957DjtfZs() {
        return this.f17904EcrQTnpuWeUz;
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final boolean m18958lCixm() {
        return this.f17911jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final kFVOXo m18959RSAaYb() {
        return this.f17896zyhKqkFVO;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final InterfaceC2505RSAaYbLdHgwGPDjt m18960EcrQTnpuWeU() {
        return this.f17895XoBRSAaYbLdHgw;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final int m18961lCixm() {
        return this.f17912Cixm;
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final SocketFactory m18962EcrQTnpuWeU() {
        return this.f17889OXoBRS;
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final Proxy m18963VOXoBRSAa() {
        return this.f17897eUzyhK;
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final void m18964XoBRSAaYbLdHgw() {
        if (this.f17892VOXoBRSAa.contains(null)) {
            throw new IllegalStateException(N.m18266DjtfZs("Null interceptor: ", m18980xm()).toString());
        }
        if (this.f17894RSAaY.contains(null)) {
            throw new IllegalStateException(N.m18266DjtfZs("Null network interceptor: ", m18968sNJMlCixm()).toString());
        }
        List list = this.f17902sNJMlCixm;
        if (!AbstractC0361Ya.m19411zyhKqkFVOX(list) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((C1992oBRSAa) it.next()).m24416jtfZsNJMlC()) {
                    if (this.f17888xb13f1487 == null) {
                        throw new IllegalStateException("sslSocketFactory == null");
                    }
                    if (this.f17899x6428a58a == null) {
                        throw new IllegalStateException("certificateChainCleaner == null");
                    }
                    if (this.f17909VOXoBRSAaYb == null) {
                        throw new IllegalStateException("x509TrustManager == null");
                    }
                    return;
                }
            }
        }
        if (this.f17888xb13f1487 != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (this.f17899x6428a58a != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (this.f17909VOXoBRSAaYb != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (!N.m18265EcrQTnpuWeUzy(this.f17910Cixm, C2217QTnpuWeUzyhK.f22937RSAaYb)) {
            throw new IllegalStateException("Check failed.");
        }
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final int m18965zyhKqkFVO() {
        return this.f17893LdHgwGPDjtfZ;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public final HostnameVerifier m18966lCixm() {
        return this.f17901YbLdHgwGPDjtfZsN;
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final int m18967eUzyhK() {
        return this.f17913tfZsNJMlCixm;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final List m18968sNJMlCixm() {
        return this.f17894RSAaY;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final boolean m18969DjtfZsNJMl() {
        return this.f17898ZsNJMlCixm;
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final HgwGPDjtfZsN m18970RSAaYbLdHgwGP() {
        return this.f17914hKqkFVOX;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final List m18971qkFVOXoB() {
        return this.f17902sNJMlCixm;
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final SSLSocketFactory m18972Cixm() {
        SSLSocketFactory sSLSocketFactory = this.f17888xb13f1487;
        if (sSLSocketFactory != null) {
            return sSLSocketFactory;
        }
        throw new IllegalStateException("CLEARTEXT-only client");
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final C0345Vf m18973ixm() {
        return this.f17887;
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final C2217QTnpuWeUzyhK m18974puWeUzyhK() {
        return this.f17910Cixm;
    }

    @Override // com.dev47apps.obsdroidcam.InterfaceC2377fZsNJMl.zyhKqkFVOX
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public InterfaceC2377fZsNJMl mo18975zyhKqkFVOX(C1250tf c1250tf) {
        N.m18278jtfZsNJMlC(c1250tf, "request");
        return new C0298Pe(this, c1250tf, false);
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final kFVOXo m18976LdHgwGPDjtfZsNJM() {
        return this.f17906YbLdHgw;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final InterfaceC1608Cixm m18977zyhKq() {
        return this.f17891EcrQTnpuWeU;
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final int m18978AaYbLdHgwGPDjtfZ() {
        return this.f17905YbLdHgwG;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final C1869x8c2bc7ca m18979jtfZsNJMlC() {
        return this.f17903Cixm;
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final List m18980xm() {
        return this.f17892VOXoBRSAa;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final int m18981qkFVOXoBRSAaY() {
        return this.f17908ixm;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final boolean m18982OXoBRSAaYbL() {
        return this.f17886lCixm;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final AbstractC1855LdHgwGPDjtfZsNJMl.ixm m18983zyhKqkFVOX() {
        return this.f17907LdHgwGPDjtfZsNJM;
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final ProxySelector m18984jtfZsNJMlC() {
        return this.f17900OXoBRSAa;
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final List m18985hKqkFVOX() {
        return this.f17890zyhKq;
    }
}
