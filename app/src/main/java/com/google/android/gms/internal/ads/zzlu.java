package com.google.android.gms.internal.ads;

import android.content.Context;
import android.media.MediaFormat;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Trace;
import android.util.Pair;
import com.iab.omid.library.inmobi.processor.kw.xBrkh;
import com.vungle.ads.internal.protos.Sdk;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzlu implements Handler.Callback, zzxh, zzabg, zzmq, zzjh, zzmu, zzcc, zzadr {

    /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ, reason: contains not printable characters */
    public static final long f44007Cixm = zzfl.m35696sNJMlCixm(10000);

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public boolean f44008vIEcrQTnpuWeU;

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public boolean f44012hKqkFVOXoB;

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public long f44013fZsNJMlCixm;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final zzdz f44014lCixm;

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public boolean f44016;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final zzls f44018xb13f1487;

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public boolean f44020Cixm;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final zzdo f44021OXoBRS;

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public boolean f44022AaYbLdH;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public final long f44023zyhKq;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final Looper f44024EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final boolean[] f44025VOXoBRSAa;

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public final boolean f44026LdHgwGPDjtfZ;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final zzabh f44027RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final zzbd f44028XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final zzabq f44029zyhKqkFVO;

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public boolean f44030kFVOXoBRSAaY;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final long f44031eUzyhK;

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public zzms f44032SAaYbLdH;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final zzmt f44033ZsNJMlCixm;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public final zzdz f44034x6428a58a;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public final zzji f44035OXoBRSAa;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public final zzqf f44036YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public zzlt f44037Cixm;

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public boolean f44038HgwGPDjtf;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final zzmr f44039sNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final zzbe f44040Cixm;

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public zzlt f44041xm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final zznc[] f44042EcrQTnpuWeUz;

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public long f44044qkFVOXoB;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final ArrayList f44045YbLdHgw;

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public zzlr f44046zyhK;

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public int f44047sNJMlC;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final zzabi f44048LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public int f44049MlCixm;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public final boolean f44050ixm;

    /* JADX INFO: renamed from: 㤲H㖉ì㜮gᳳwᥰáネGኔPፄDჂj㵸Çᖽt㟷âᔟÛⲠfᑲÁᅙà㹠Zみè㾎Ùᄃs㡪N㕄J㚖ÀけðⅤMᙵé㗯ú㫻l㡰þてùᖱòⳮÿ, reason: contains not printable characters */
    public final zzjd f44051HgwGPDjtfZsNJMl;

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public boolean f44052JMlC;

    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ, reason: contains not printable characters */
    public zzju f44053Cixm;

    /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s, reason: contains not printable characters */
    public boolean f44054bLdHgwGPDjtfZs;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final zzmf f44055VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public final zznm f44056Cixm;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final zzly f44057jtfZsNJMlC;

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public final zzcd f44058Cixm;

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public zzni f44059tfZsNJMlCixm;

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public zzjk f44060oBRSAaYbLdHgwGPD;

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public int f44061oBRSAaYb;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final zzne[] f44063hKqkFVOX;

    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ, reason: contains not printable characters */
    public long f44009yhKqkFVOX = -9223372036854775807L;

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public int f44062jtfZsNJMl = 0;

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public boolean f44017x30d4d93a = false;

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public boolean f44010RSAaYbLdHg = false;

    /* JADX INFO: renamed from: ᖊÓ㝰L㓻d㥻HᱞìᵢgᥥwᎽáᢵGⴹPằDㄘjᢌÇ, reason: contains not printable characters */
    public float f44019LdHgwGPDj = 1.0f;

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public zznh f44043YbLdHgwG = zznh.f44226lCixm;

    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters */
    public long f44011yhKqkFVOXoB = -9223372036854775807L;

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public long f44015EcrQTnpuW = -9223372036854775807L;

    public zzlu(Context context, zzna[] zznaVarArr, zzna[] zznaVarArr2, zzabh zzabhVar, zzabi zzabiVar, zzly zzlyVar, zzabq zzabqVar, int i, boolean z, zznm zznmVar, zzni zzniVar, zzjd zzjdVar, long j, boolean z2, boolean z3, Looper looper, zzdo zzdoVar, zzls zzlsVar, zzqf zzqfVar, zzmt zzmtVar, zzju zzjuVar, final zzadr zzadrVar, boolean z4) {
        this.f44018xb13f1487 = zzlsVar;
        this.f44027RSAaY = zzabhVar;
        this.f44048LdHgwGPDjtfZsNJM = zzabiVar;
        this.f44057jtfZsNJMlC = zzlyVar;
        this.f44029zyhKqkFVO = zzabqVar;
        this.f44059tfZsNJMlCixm = zzniVar;
        this.f44051HgwGPDjtfZsNJMl = zzjdVar;
        this.f44023zyhKq = j;
        this.f44021OXoBRS = zzdoVar;
        this.f44036YbLdHgwGPDjtfZsN = zzqfVar;
        this.f44053Cixm = zzjuVar;
        this.f44056Cixm = zznmVar;
        this.f44026LdHgwGPDjtfZ = z4;
        this.f44031eUzyhK = zzlyVar.mo32601EcrQTnpuWeUzy(zzqfVar);
        zzlyVar.mo32614qkFVOXoBRSAaY(zzqfVar);
        zzbf zzbfVar = zzbf.f29203zyhKqkFVOX;
        zzms zzmsVarM40445zyhKqkFVOX = zzms.m40445zyhKqkFVOX(zzabiVar);
        this.f44032SAaYbLdH = zzmsVarM40445zyhKqkFVOX;
        this.f44046zyhK = new zzlr(zzmsVarM40445zyhKqkFVOX);
        int length = zznaVarArr.length;
        this.f44042EcrQTnpuWeUz = new zznc[2];
        this.f44025VOXoBRSAa = new boolean[2];
        zznb zznbVarMo28943oBRSAaY = zzabhVar.mo28943oBRSAaY();
        this.f44063hKqkFVOX = new zzne[2];
        boolean z5 = false;
        for (int i2 = 0; i2 < 2; i2++) {
            zznaVarArr[i2].mo40107VOXoBRSAa(i2, zzqfVar, zzdoVar);
            this.f44042EcrQTnpuWeUz[i2] = zznaVarArr[i2].mo40099EcrQTnpuWeUzy();
            this.f44042EcrQTnpuWeUz[i2].mo40131OXoBRSAaYbL(zznbVarMo28943oBRSAaY);
            zzna zznaVar = zznaVarArr2[i2];
            if (zznaVar != null) {
                zznaVar.mo40107VOXoBRSAa(i2, zzqfVar, zzdoVar);
                z5 = true;
            }
            this.f44063hKqkFVOX[i2] = new zzne(zznaVarArr[i2], zznaVarArr2[i2], i2);
        }
        this.f44050ixm = z5;
        this.f44035OXoBRSAa = new zzji(this, zzdoVar);
        this.f44045YbLdHgw = new ArrayList();
        this.f44040Cixm = new zzbe();
        this.f44028XoBRSAaYbLdHgw = new zzbd();
        zzabhVar.m28961puWeUzyhK(this, zzabqVar);
        this.f44038HgwGPDjtf = true;
        zzdz zzdzVarMo33867ixm = zzdoVar.mo33867ixm(looper, null);
        this.f44034x6428a58a = zzdzVarMo33867ixm;
        this.f44055VOXoBRSAaYb = new zzmf(zznmVar, zzdzVarMo33867ixm, new zzln(this), zzjuVar);
        this.f44039sNJMlCixm = new zzmr(this, zznmVar, zzdzVarMo33867ixm, zzqfVar);
        zzmt zzmtVar2 = new zzmt(null);
        this.f44033ZsNJMlCixm = zzmtVar2;
        Looper looperM40455zyhKqkFVOX = zzmtVar2.m40455zyhKqkFVOX();
        this.f44024EcrQTnpuWeU = looperM40455zyhKqkFVOX;
        zzdz zzdzVarMo33867ixm2 = zzdoVar.mo33867ixm(looperM40455zyhKqkFVOX, this);
        this.f44014lCixm = zzdzVarMo33867ixm2;
        this.f44058Cixm = new zzcd(context, looperM40455zyhKqkFVOX, this);
        zzdzVarMo33867ixm2.mo34410YbLdHgwGPDjtfZsN(35, new zzadr() { // from class: com.google.android.gms.internal.ads.zzlj
            @Override // com.google.android.gms.internal.ads.zzadr
            /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
            public final /* synthetic */ void mo29040oBRSAaY(long j2, long j3, zzv zzvVar, MediaFormat mediaFormat) {
                this.f43985hKqkFVOX.mo29040oBRSAaY(j2, j3, zzvVar, mediaFormat);
            }
        }).mo34369zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    private final void m40260fZsNJMl() {
        this.f44046zyhK.m40256EcrQTnpuWeUzy(this.f44032SAaYbLdH);
        if (this.f44046zyhK.m40257RSAaYb()) {
            this.f44018xb13f1487.mo40206zyhKqkFVOX(this.f44046zyhK);
            this.f44046zyhK = new zzlr(this.f44032SAaYbLdH);
        }
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public static final void m40261xb13f1487(zzmw zzmwVar) {
        zzmwVar.m40460puWeUzyhK();
        try {
            zzmwVar.m40461zyhKqkFVOX().mo29116EcrQTnpuWeU(zzmwVar.m40459ixm(), zzmwVar.m40464oBRSAaY());
        } finally {
            zzmwVar.m40458lCixm(true);
        }
    }

    /* JADX INFO: renamed from: ᖊÓ㝰L㓻d㥻HᱞìᵢgᥥwᎽáᢵGⴹPằDㄘjᢌÇ, reason: contains not printable characters */
    public static int m40262LdHgwGPDj(zzbe zzbeVar, zzbd zzbdVar, int i, boolean z, Object obj, zzbf zzbfVar, zzbf zzbfVar2) {
        zzbf zzbfVar3 = zzbfVar;
        Object obj2 = zzbfVar3.mo30788EcrQTnpuWeUzy(zzbfVar3.mo30948RSAaYbLdHgwGP(obj, zzbdVar).f29110ixm, zzbeVar, 0L).f29154zyhKqkFVOX;
        for (int i2 = 0; i2 < zzbfVar2.mo30791zyhKqkFVOX(); i2++) {
            if (zzbfVar2.mo30788EcrQTnpuWeUzy(i2, zzbeVar, 0L).f29154zyhKqkFVOX.equals(obj2)) {
                return i2;
            }
        }
        int iMo30793oBRSAaY = zzbfVar3.mo30793oBRSAaY(obj);
        int iMo30790ixm = zzbfVar3.mo30790ixm();
        int iMo30793oBRSAaY2 = -1;
        int i3 = 0;
        while (i3 < iMo30790ixm && iMo30793oBRSAaY2 == -1) {
            zzbf zzbfVar4 = zzbfVar3;
            int iM30945DjtfZs = zzbfVar4.m30945DjtfZs(iMo30793oBRSAaY, zzbdVar, zzbeVar, i, z);
            if (iM30945DjtfZs == -1) {
                iMo30793oBRSAaY2 = -1;
                break;
            }
            iMo30793oBRSAaY2 = zzbfVar2.mo30793oBRSAaY(zzbfVar4.mo30792jtfZsNJMlC(iM30945DjtfZs));
            i3++;
            zzbfVar3 = zzbfVar4;
            iMo30793oBRSAaY = iM30945DjtfZs;
        }
        if (iMo30793oBRSAaY2 == -1) {
            return -1;
        }
        return zzbfVar2.mo30789RSAaYb(iMo30793oBRSAaY2, zzbdVar, false).f29110ixm;
    }

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    private final void m40263Cixm() throws zzjk {
        m40273RSAaYbLdHg(new boolean[2], this.f44055VOXoBRSAaYb.m40384VOXoBRSAa().m40361ixm());
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public static Pair m40264OXoBRS(zzbf zzbfVar, zzlt zzltVar, boolean z, int i, boolean z2, zzbe zzbeVar, zzbd zzbdVar) {
        zzbf zzbfVar2 = zzltVar.f44006zyhKqkFVOX;
        if (zzbfVar.m30953qkFVOXoBRSAaY()) {
            return null;
        }
        boolean zM30953qkFVOXoBRSAaY = zzbfVar2.m30953qkFVOXoBRSAaY();
        zzbf zzbfVar3 = zzbfVar2;
        if (true == zM30953qkFVOXoBRSAaY) {
            zzbfVar3 = zzbfVar;
        }
        try {
            Pair pairM30949qkFVOXoB = zzbfVar3.m30949qkFVOXoB(zzbeVar, zzbdVar, zzltVar.f44004EcrQTnpuWeUzy, zzltVar.f44005ixm);
            zzbf zzbfVar4 = zzbfVar3;
            if (zzbfVar.equals(zzbfVar4)) {
                return pairM30949qkFVOXoB;
            }
            if (zzbfVar.mo30793oBRSAaY(pairM30949qkFVOXoB.first) != -1) {
                return (zzbfVar4.mo30948RSAaYbLdHgwGP(pairM30949qkFVOXoB.first, zzbdVar).f29112jtfZsNJMlC && zzbfVar4.mo30788EcrQTnpuWeUzy(zzbdVar.f29110ixm, zzbeVar, 0L).f29151qkFVOXoB == zzbfVar4.mo30793oBRSAaY(pairM30949qkFVOXoB.first)) ? zzbfVar.m30949qkFVOXoB(zzbeVar, zzbdVar, zzbfVar.mo30948RSAaYbLdHgwGP(pairM30949qkFVOXoB.first, zzbdVar).f29110ixm, zzltVar.f44005ixm) : pairM30949qkFVOXoB;
            }
            int iM40262LdHgwGPDj = m40262LdHgwGPDj(zzbeVar, zzbdVar, i, z2, pairM30949qkFVOXoB.first, zzbfVar4, zzbfVar);
            if (iM40262LdHgwGPDj != -1) {
                return zzbfVar.m30949qkFVOXoB(zzbeVar, zzbdVar, iM40262LdHgwGPDj, -9223372036854775807L);
            }
            return null;
        } catch (IndexOutOfBoundsException unused) {
        }
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    private final void m40265zyhKqkFVO() {
        int i = 0;
        while (true) {
            zzne[] zzneVarArr = this.f44063hKqkFVOX;
            if (i >= 2) {
                return;
            }
            zzneVarArr[i].m40501YbLdHgwG(this.f44008vIEcrQTnpuWeU ? this.f44043YbLdHgwG : null);
            i++;
        }
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public static boolean m40266OXoBRSAa(zzms zzmsVar, zzbd zzbdVar) {
        zzxk zzxkVar = zzmsVar.f44175EcrQTnpuWeUzy;
        zzbf zzbfVar = zzmsVar.f44187zyhKqkFVOX;
        return zzbfVar.m30953qkFVOXoBRSAaY() || zzbfVar.mo30948RSAaYbLdHgwGP(zzxkVar.f45073zyhKqkFVOX, zzbdVar).f29112jtfZsNJMlC;
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    private final void m40267sNJMlCixm() {
        int i = 0;
        while (true) {
            zzne[] zzneVarArr = this.f44063hKqkFVOX;
            if (i >= 2) {
                this.f44009yhKqkFVOX = -9223372036854775807L;
                return;
            }
            int iM40517jtfZsNJMlC = zzneVarArr[i].m40517jtfZsNJMlC();
            zzneVarArr[i].m40504zyhKqkFVOX(this.f44035OXoBRSAa);
            m40299sNJMlCixm(i, false);
            this.f44061oBRSAaYb -= iM40517jtfZsNJMlC;
            i++;
        }
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    private final void m40268zyhKq() {
        zzms zzmsVar = this.f44032SAaYbLdH;
        m40303RSAaYbLdHgwGP(zzmsVar.f44176DjtfZs, zzmsVar.f44189zyhKq, zzmsVar.f44183qkFVOXoB);
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public static final boolean m40269VOXoBRSAaYb(zzmc zzmcVar) {
        if (zzmcVar != null) {
            try {
                if (zzmcVar.f44096oBRSAaY) {
                    zzzc[] zzzcVarArr = zzmcVar.f44089ixm;
                    for (int i = 0; i < 2; i++) {
                        zzzc zzzcVar = zzzcVarArr[i];
                        if (zzzcVar != null) {
                            zzzcVar.zzc();
                        }
                    }
                } else {
                    zzmcVar.f44091zyhKqkFVOX.zzc();
                }
                if (zzmcVar.m40368qkFVOXoBRSAaY() != Long.MIN_VALUE) {
                    return true;
                }
            } catch (IOException unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 㼸ÐᴝbⱴÓᒽLㄲd㷁H㺳ìⱛgᰢwぷáᶽGᢦP㨴DⲆj㩸Ç㽬tᅥâ㐤Ûᒗf㥃ÁჾàᚸZⅆèᬈÙᦼs㩵N㫁J㕏À㟺ð㾢M㙙éⰿúჺlᙚþ, reason: contains not printable characters */
    public static final /* synthetic */ void m40270x9b5a29ab(zzmw zzmwVar) {
        try {
            m40261xb13f1487(zzmwVar);
        } catch (zzjk e) {
            zzeg.m34740jtfZsNJMlC("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e);
            throw new RuntimeException(e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:261:0x0563 A[Catch: RuntimeException -> 0x0022, IOException -> 0x0025, zzwk -> 0x0028, zzhq -> 0x002b, zzat -> 0x002e, zzuf -> 0x0031, zzjk -> 0x0034, TryCatch #7 {zzat -> 0x002e, zzhq -> 0x002b, zzjk -> 0x0034, zzuf -> 0x0031, zzwk -> 0x0028, IOException -> 0x0025, RuntimeException -> 0x0022, blocks: (B:3:0x000b, B:4:0x0012, B:6:0x0016, B:22:0x0037, B:24:0x003d, B:25:0x0043, B:27:0x004d, B:29:0x0053, B:31:0x0057, B:33:0x005f, B:34:0x0064, B:36:0x0068, B:37:0x0072, B:39:0x007f, B:40:0x0086, B:41:0x008c, B:43:0x0095, B:44:0x009d, B:45:0x00a4, B:46:0x00b3, B:47:0x00c0, B:51:0x00d1, B:52:0x00d9, B:54:0x00e8, B:55:0x00f0, B:60:0x00ff, B:58:0x00f8, B:61:0x0104, B:65:0x0120, B:66:0x0138, B:67:0x0149, B:68:0x0161, B:69:0x0166, B:70:0x016b, B:74:0x0172, B:76:0x017b, B:78:0x0187, B:79:0x018f, B:80:0x019a, B:81:0x01ae, B:82:0x01c6, B:83:0x01dc, B:85:0x01eb, B:86:0x01ef, B:87:0x0200, B:89:0x020f, B:90:0x022b, B:91:0x023e, B:92:0x0247, B:94:0x0259, B:95:0x0265, B:96:0x0275, B:98:0x0281, B:101:0x028c, B:102:0x0293, B:103:0x029e, B:107:0x02a5, B:109:0x02ad, B:111:0x02b1, B:113:0x02b6, B:115:0x02c0, B:116:0x02c5, B:120:0x02cc, B:122:0x02dc, B:126:0x02e6, B:123:0x02e0, B:125:0x02e3, B:127:0x02eb, B:129:0x02fd, B:133:0x0307, B:130:0x0301, B:132:0x0304, B:134:0x030c, B:135:0x0311, B:137:0x031d, B:138:0x0327, B:140:0x032d, B:148:0x0348, B:155:0x0397, B:185:0x03dc, B:188:0x03e4, B:189:0x03e5, B:191:0x03ed, B:193:0x040a, B:194:0x040e, B:202:0x0442, B:204:0x0450, B:205:0x045d, B:206:0x045e, B:207:0x0465, B:208:0x046f, B:209:0x0483, B:210:0x048e, B:212:0x049d, B:213:0x04a0, B:219:0x04ad, B:220:0x04b0, B:222:0x04b8, B:223:0x04bd, B:225:0x04c9, B:226:0x04e5, B:228:0x04e9, B:230:0x04f1, B:245:0x051b, B:231:0x04f5, B:233:0x04fe, B:237:0x0507, B:243:0x0517, B:247:0x0528, B:249:0x0533, B:253:0x053b, B:255:0x0543, B:257:0x0547, B:258:0x0552, B:260:0x0558, B:313:0x0676, B:316:0x067d, B:318:0x0681, B:320:0x0689, B:321:0x068c, B:322:0x068f, B:324:0x0695, B:326:0x069e, B:328:0x06a8, B:330:0x06ae, B:332:0x06b4, B:339:0x06d6, B:341:0x06dc, B:345:0x06e6, B:355:0x06fe, B:352:0x06f7, B:354:0x06fb, B:333:0x06bb, B:336:0x06c9, B:337:0x06d1, B:338:0x06d2, B:261:0x0563, B:263:0x0569, B:265:0x056d, B:292:0x0618, B:294:0x0624, B:295:0x0631, B:297:0x0638, B:299:0x063c, B:303:0x0645, B:305:0x0654, B:307:0x065a, B:309:0x0664, B:310:0x0669, B:311:0x066e, B:312:0x0673, B:268:0x057f, B:270:0x0583, B:272:0x0595, B:274:0x05a0, B:276:0x05aa, B:280:0x05b3, B:282:0x05bd, B:288:0x05c8, B:246:0x0521, B:357:0x0704, B:361:0x070b), top: B:438:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:263:0x0569 A[Catch: RuntimeException -> 0x0022, IOException -> 0x0025, zzwk -> 0x0028, zzhq -> 0x002b, zzat -> 0x002e, zzuf -> 0x0031, zzjk -> 0x0034, TryCatch #7 {zzat -> 0x002e, zzhq -> 0x002b, zzjk -> 0x0034, zzuf -> 0x0031, zzwk -> 0x0028, IOException -> 0x0025, RuntimeException -> 0x0022, blocks: (B:3:0x000b, B:4:0x0012, B:6:0x0016, B:22:0x0037, B:24:0x003d, B:25:0x0043, B:27:0x004d, B:29:0x0053, B:31:0x0057, B:33:0x005f, B:34:0x0064, B:36:0x0068, B:37:0x0072, B:39:0x007f, B:40:0x0086, B:41:0x008c, B:43:0x0095, B:44:0x009d, B:45:0x00a4, B:46:0x00b3, B:47:0x00c0, B:51:0x00d1, B:52:0x00d9, B:54:0x00e8, B:55:0x00f0, B:60:0x00ff, B:58:0x00f8, B:61:0x0104, B:65:0x0120, B:66:0x0138, B:67:0x0149, B:68:0x0161, B:69:0x0166, B:70:0x016b, B:74:0x0172, B:76:0x017b, B:78:0x0187, B:79:0x018f, B:80:0x019a, B:81:0x01ae, B:82:0x01c6, B:83:0x01dc, B:85:0x01eb, B:86:0x01ef, B:87:0x0200, B:89:0x020f, B:90:0x022b, B:91:0x023e, B:92:0x0247, B:94:0x0259, B:95:0x0265, B:96:0x0275, B:98:0x0281, B:101:0x028c, B:102:0x0293, B:103:0x029e, B:107:0x02a5, B:109:0x02ad, B:111:0x02b1, B:113:0x02b6, B:115:0x02c0, B:116:0x02c5, B:120:0x02cc, B:122:0x02dc, B:126:0x02e6, B:123:0x02e0, B:125:0x02e3, B:127:0x02eb, B:129:0x02fd, B:133:0x0307, B:130:0x0301, B:132:0x0304, B:134:0x030c, B:135:0x0311, B:137:0x031d, B:138:0x0327, B:140:0x032d, B:148:0x0348, B:155:0x0397, B:185:0x03dc, B:188:0x03e4, B:189:0x03e5, B:191:0x03ed, B:193:0x040a, B:194:0x040e, B:202:0x0442, B:204:0x0450, B:205:0x045d, B:206:0x045e, B:207:0x0465, B:208:0x046f, B:209:0x0483, B:210:0x048e, B:212:0x049d, B:213:0x04a0, B:219:0x04ad, B:220:0x04b0, B:222:0x04b8, B:223:0x04bd, B:225:0x04c9, B:226:0x04e5, B:228:0x04e9, B:230:0x04f1, B:245:0x051b, B:231:0x04f5, B:233:0x04fe, B:237:0x0507, B:243:0x0517, B:247:0x0528, B:249:0x0533, B:253:0x053b, B:255:0x0543, B:257:0x0547, B:258:0x0552, B:260:0x0558, B:313:0x0676, B:316:0x067d, B:318:0x0681, B:320:0x0689, B:321:0x068c, B:322:0x068f, B:324:0x0695, B:326:0x069e, B:328:0x06a8, B:330:0x06ae, B:332:0x06b4, B:339:0x06d6, B:341:0x06dc, B:345:0x06e6, B:355:0x06fe, B:352:0x06f7, B:354:0x06fb, B:333:0x06bb, B:336:0x06c9, B:337:0x06d1, B:338:0x06d2, B:261:0x0563, B:263:0x0569, B:265:0x056d, B:292:0x0618, B:294:0x0624, B:295:0x0631, B:297:0x0638, B:299:0x063c, B:303:0x0645, B:305:0x0654, B:307:0x065a, B:309:0x0664, B:310:0x0669, B:311:0x066e, B:312:0x0673, B:268:0x057f, B:270:0x0583, B:272:0x0595, B:274:0x05a0, B:276:0x05aa, B:280:0x05b3, B:282:0x05bd, B:288:0x05c8, B:246:0x0521, B:357:0x0704, B:361:0x070b), top: B:438:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:265:0x056d A[Catch: RuntimeException -> 0x0022, IOException -> 0x0025, zzwk -> 0x0028, zzhq -> 0x002b, zzat -> 0x002e, zzuf -> 0x0031, zzjk -> 0x0034, TryCatch #7 {zzat -> 0x002e, zzhq -> 0x002b, zzjk -> 0x0034, zzuf -> 0x0031, zzwk -> 0x0028, IOException -> 0x0025, RuntimeException -> 0x0022, blocks: (B:3:0x000b, B:4:0x0012, B:6:0x0016, B:22:0x0037, B:24:0x003d, B:25:0x0043, B:27:0x004d, B:29:0x0053, B:31:0x0057, B:33:0x005f, B:34:0x0064, B:36:0x0068, B:37:0x0072, B:39:0x007f, B:40:0x0086, B:41:0x008c, B:43:0x0095, B:44:0x009d, B:45:0x00a4, B:46:0x00b3, B:47:0x00c0, B:51:0x00d1, B:52:0x00d9, B:54:0x00e8, B:55:0x00f0, B:60:0x00ff, B:58:0x00f8, B:61:0x0104, B:65:0x0120, B:66:0x0138, B:67:0x0149, B:68:0x0161, B:69:0x0166, B:70:0x016b, B:74:0x0172, B:76:0x017b, B:78:0x0187, B:79:0x018f, B:80:0x019a, B:81:0x01ae, B:82:0x01c6, B:83:0x01dc, B:85:0x01eb, B:86:0x01ef, B:87:0x0200, B:89:0x020f, B:90:0x022b, B:91:0x023e, B:92:0x0247, B:94:0x0259, B:95:0x0265, B:96:0x0275, B:98:0x0281, B:101:0x028c, B:102:0x0293, B:103:0x029e, B:107:0x02a5, B:109:0x02ad, B:111:0x02b1, B:113:0x02b6, B:115:0x02c0, B:116:0x02c5, B:120:0x02cc, B:122:0x02dc, B:126:0x02e6, B:123:0x02e0, B:125:0x02e3, B:127:0x02eb, B:129:0x02fd, B:133:0x0307, B:130:0x0301, B:132:0x0304, B:134:0x030c, B:135:0x0311, B:137:0x031d, B:138:0x0327, B:140:0x032d, B:148:0x0348, B:155:0x0397, B:185:0x03dc, B:188:0x03e4, B:189:0x03e5, B:191:0x03ed, B:193:0x040a, B:194:0x040e, B:202:0x0442, B:204:0x0450, B:205:0x045d, B:206:0x045e, B:207:0x0465, B:208:0x046f, B:209:0x0483, B:210:0x048e, B:212:0x049d, B:213:0x04a0, B:219:0x04ad, B:220:0x04b0, B:222:0x04b8, B:223:0x04bd, B:225:0x04c9, B:226:0x04e5, B:228:0x04e9, B:230:0x04f1, B:245:0x051b, B:231:0x04f5, B:233:0x04fe, B:237:0x0507, B:243:0x0517, B:247:0x0528, B:249:0x0533, B:253:0x053b, B:255:0x0543, B:257:0x0547, B:258:0x0552, B:260:0x0558, B:313:0x0676, B:316:0x067d, B:318:0x0681, B:320:0x0689, B:321:0x068c, B:322:0x068f, B:324:0x0695, B:326:0x069e, B:328:0x06a8, B:330:0x06ae, B:332:0x06b4, B:339:0x06d6, B:341:0x06dc, B:345:0x06e6, B:355:0x06fe, B:352:0x06f7, B:354:0x06fb, B:333:0x06bb, B:336:0x06c9, B:337:0x06d1, B:338:0x06d2, B:261:0x0563, B:263:0x0569, B:265:0x056d, B:292:0x0618, B:294:0x0624, B:295:0x0631, B:297:0x0638, B:299:0x063c, B:303:0x0645, B:305:0x0654, B:307:0x065a, B:309:0x0664, B:310:0x0669, B:311:0x066e, B:312:0x0673, B:268:0x057f, B:270:0x0583, B:272:0x0595, B:274:0x05a0, B:276:0x05aa, B:280:0x05b3, B:282:0x05bd, B:288:0x05c8, B:246:0x0521, B:357:0x0704, B:361:0x070b), top: B:438:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:266:0x0577 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:267:0x0579  */
    /* JADX WARN: Code duplicated, block: B:268:0x057f A[Catch: RuntimeException -> 0x0022, IOException -> 0x0025, zzwk -> 0x0028, zzhq -> 0x002b, zzat -> 0x002e, zzuf -> 0x0031, zzjk -> 0x0034, TryCatch #7 {zzat -> 0x002e, zzhq -> 0x002b, zzjk -> 0x0034, zzuf -> 0x0031, zzwk -> 0x0028, IOException -> 0x0025, RuntimeException -> 0x0022, blocks: (B:3:0x000b, B:4:0x0012, B:6:0x0016, B:22:0x0037, B:24:0x003d, B:25:0x0043, B:27:0x004d, B:29:0x0053, B:31:0x0057, B:33:0x005f, B:34:0x0064, B:36:0x0068, B:37:0x0072, B:39:0x007f, B:40:0x0086, B:41:0x008c, B:43:0x0095, B:44:0x009d, B:45:0x00a4, B:46:0x00b3, B:47:0x00c0, B:51:0x00d1, B:52:0x00d9, B:54:0x00e8, B:55:0x00f0, B:60:0x00ff, B:58:0x00f8, B:61:0x0104, B:65:0x0120, B:66:0x0138, B:67:0x0149, B:68:0x0161, B:69:0x0166, B:70:0x016b, B:74:0x0172, B:76:0x017b, B:78:0x0187, B:79:0x018f, B:80:0x019a, B:81:0x01ae, B:82:0x01c6, B:83:0x01dc, B:85:0x01eb, B:86:0x01ef, B:87:0x0200, B:89:0x020f, B:90:0x022b, B:91:0x023e, B:92:0x0247, B:94:0x0259, B:95:0x0265, B:96:0x0275, B:98:0x0281, B:101:0x028c, B:102:0x0293, B:103:0x029e, B:107:0x02a5, B:109:0x02ad, B:111:0x02b1, B:113:0x02b6, B:115:0x02c0, B:116:0x02c5, B:120:0x02cc, B:122:0x02dc, B:126:0x02e6, B:123:0x02e0, B:125:0x02e3, B:127:0x02eb, B:129:0x02fd, B:133:0x0307, B:130:0x0301, B:132:0x0304, B:134:0x030c, B:135:0x0311, B:137:0x031d, B:138:0x0327, B:140:0x032d, B:148:0x0348, B:155:0x0397, B:185:0x03dc, B:188:0x03e4, B:189:0x03e5, B:191:0x03ed, B:193:0x040a, B:194:0x040e, B:202:0x0442, B:204:0x0450, B:205:0x045d, B:206:0x045e, B:207:0x0465, B:208:0x046f, B:209:0x0483, B:210:0x048e, B:212:0x049d, B:213:0x04a0, B:219:0x04ad, B:220:0x04b0, B:222:0x04b8, B:223:0x04bd, B:225:0x04c9, B:226:0x04e5, B:228:0x04e9, B:230:0x04f1, B:245:0x051b, B:231:0x04f5, B:233:0x04fe, B:237:0x0507, B:243:0x0517, B:247:0x0528, B:249:0x0533, B:253:0x053b, B:255:0x0543, B:257:0x0547, B:258:0x0552, B:260:0x0558, B:313:0x0676, B:316:0x067d, B:318:0x0681, B:320:0x0689, B:321:0x068c, B:322:0x068f, B:324:0x0695, B:326:0x069e, B:328:0x06a8, B:330:0x06ae, B:332:0x06b4, B:339:0x06d6, B:341:0x06dc, B:345:0x06e6, B:355:0x06fe, B:352:0x06f7, B:354:0x06fb, B:333:0x06bb, B:336:0x06c9, B:337:0x06d1, B:338:0x06d2, B:261:0x0563, B:263:0x0569, B:265:0x056d, B:292:0x0618, B:294:0x0624, B:295:0x0631, B:297:0x0638, B:299:0x063c, B:303:0x0645, B:305:0x0654, B:307:0x065a, B:309:0x0664, B:310:0x0669, B:311:0x066e, B:312:0x0673, B:268:0x057f, B:270:0x0583, B:272:0x0595, B:274:0x05a0, B:276:0x05aa, B:280:0x05b3, B:282:0x05bd, B:288:0x05c8, B:246:0x0521, B:357:0x0704, B:361:0x070b), top: B:438:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:270:0x0583 A[Catch: RuntimeException -> 0x0022, IOException -> 0x0025, zzwk -> 0x0028, zzhq -> 0x002b, zzat -> 0x002e, zzuf -> 0x0031, zzjk -> 0x0034, TryCatch #7 {zzat -> 0x002e, zzhq -> 0x002b, zzjk -> 0x0034, zzuf -> 0x0031, zzwk -> 0x0028, IOException -> 0x0025, RuntimeException -> 0x0022, blocks: (B:3:0x000b, B:4:0x0012, B:6:0x0016, B:22:0x0037, B:24:0x003d, B:25:0x0043, B:27:0x004d, B:29:0x0053, B:31:0x0057, B:33:0x005f, B:34:0x0064, B:36:0x0068, B:37:0x0072, B:39:0x007f, B:40:0x0086, B:41:0x008c, B:43:0x0095, B:44:0x009d, B:45:0x00a4, B:46:0x00b3, B:47:0x00c0, B:51:0x00d1, B:52:0x00d9, B:54:0x00e8, B:55:0x00f0, B:60:0x00ff, B:58:0x00f8, B:61:0x0104, B:65:0x0120, B:66:0x0138, B:67:0x0149, B:68:0x0161, B:69:0x0166, B:70:0x016b, B:74:0x0172, B:76:0x017b, B:78:0x0187, B:79:0x018f, B:80:0x019a, B:81:0x01ae, B:82:0x01c6, B:83:0x01dc, B:85:0x01eb, B:86:0x01ef, B:87:0x0200, B:89:0x020f, B:90:0x022b, B:91:0x023e, B:92:0x0247, B:94:0x0259, B:95:0x0265, B:96:0x0275, B:98:0x0281, B:101:0x028c, B:102:0x0293, B:103:0x029e, B:107:0x02a5, B:109:0x02ad, B:111:0x02b1, B:113:0x02b6, B:115:0x02c0, B:116:0x02c5, B:120:0x02cc, B:122:0x02dc, B:126:0x02e6, B:123:0x02e0, B:125:0x02e3, B:127:0x02eb, B:129:0x02fd, B:133:0x0307, B:130:0x0301, B:132:0x0304, B:134:0x030c, B:135:0x0311, B:137:0x031d, B:138:0x0327, B:140:0x032d, B:148:0x0348, B:155:0x0397, B:185:0x03dc, B:188:0x03e4, B:189:0x03e5, B:191:0x03ed, B:193:0x040a, B:194:0x040e, B:202:0x0442, B:204:0x0450, B:205:0x045d, B:206:0x045e, B:207:0x0465, B:208:0x046f, B:209:0x0483, B:210:0x048e, B:212:0x049d, B:213:0x04a0, B:219:0x04ad, B:220:0x04b0, B:222:0x04b8, B:223:0x04bd, B:225:0x04c9, B:226:0x04e5, B:228:0x04e9, B:230:0x04f1, B:245:0x051b, B:231:0x04f5, B:233:0x04fe, B:237:0x0507, B:243:0x0517, B:247:0x0528, B:249:0x0533, B:253:0x053b, B:255:0x0543, B:257:0x0547, B:258:0x0552, B:260:0x0558, B:313:0x0676, B:316:0x067d, B:318:0x0681, B:320:0x0689, B:321:0x068c, B:322:0x068f, B:324:0x0695, B:326:0x069e, B:328:0x06a8, B:330:0x06ae, B:332:0x06b4, B:339:0x06d6, B:341:0x06dc, B:345:0x06e6, B:355:0x06fe, B:352:0x06f7, B:354:0x06fb, B:333:0x06bb, B:336:0x06c9, B:337:0x06d1, B:338:0x06d2, B:261:0x0563, B:263:0x0569, B:265:0x056d, B:292:0x0618, B:294:0x0624, B:295:0x0631, B:297:0x0638, B:299:0x063c, B:303:0x0645, B:305:0x0654, B:307:0x065a, B:309:0x0664, B:310:0x0669, B:311:0x066e, B:312:0x0673, B:268:0x057f, B:270:0x0583, B:272:0x0595, B:274:0x05a0, B:276:0x05aa, B:280:0x05b3, B:282:0x05bd, B:288:0x05c8, B:246:0x0521, B:357:0x0704, B:361:0x070b), top: B:438:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:272:0x0595 A[Catch: RuntimeException -> 0x0022, IOException -> 0x0025, zzwk -> 0x0028, zzhq -> 0x002b, zzat -> 0x002e, zzuf -> 0x0031, zzjk -> 0x0034, TryCatch #7 {zzat -> 0x002e, zzhq -> 0x002b, zzjk -> 0x0034, zzuf -> 0x0031, zzwk -> 0x0028, IOException -> 0x0025, RuntimeException -> 0x0022, blocks: (B:3:0x000b, B:4:0x0012, B:6:0x0016, B:22:0x0037, B:24:0x003d, B:25:0x0043, B:27:0x004d, B:29:0x0053, B:31:0x0057, B:33:0x005f, B:34:0x0064, B:36:0x0068, B:37:0x0072, B:39:0x007f, B:40:0x0086, B:41:0x008c, B:43:0x0095, B:44:0x009d, B:45:0x00a4, B:46:0x00b3, B:47:0x00c0, B:51:0x00d1, B:52:0x00d9, B:54:0x00e8, B:55:0x00f0, B:60:0x00ff, B:58:0x00f8, B:61:0x0104, B:65:0x0120, B:66:0x0138, B:67:0x0149, B:68:0x0161, B:69:0x0166, B:70:0x016b, B:74:0x0172, B:76:0x017b, B:78:0x0187, B:79:0x018f, B:80:0x019a, B:81:0x01ae, B:82:0x01c6, B:83:0x01dc, B:85:0x01eb, B:86:0x01ef, B:87:0x0200, B:89:0x020f, B:90:0x022b, B:91:0x023e, B:92:0x0247, B:94:0x0259, B:95:0x0265, B:96:0x0275, B:98:0x0281, B:101:0x028c, B:102:0x0293, B:103:0x029e, B:107:0x02a5, B:109:0x02ad, B:111:0x02b1, B:113:0x02b6, B:115:0x02c0, B:116:0x02c5, B:120:0x02cc, B:122:0x02dc, B:126:0x02e6, B:123:0x02e0, B:125:0x02e3, B:127:0x02eb, B:129:0x02fd, B:133:0x0307, B:130:0x0301, B:132:0x0304, B:134:0x030c, B:135:0x0311, B:137:0x031d, B:138:0x0327, B:140:0x032d, B:148:0x0348, B:155:0x0397, B:185:0x03dc, B:188:0x03e4, B:189:0x03e5, B:191:0x03ed, B:193:0x040a, B:194:0x040e, B:202:0x0442, B:204:0x0450, B:205:0x045d, B:206:0x045e, B:207:0x0465, B:208:0x046f, B:209:0x0483, B:210:0x048e, B:212:0x049d, B:213:0x04a0, B:219:0x04ad, B:220:0x04b0, B:222:0x04b8, B:223:0x04bd, B:225:0x04c9, B:226:0x04e5, B:228:0x04e9, B:230:0x04f1, B:245:0x051b, B:231:0x04f5, B:233:0x04fe, B:237:0x0507, B:243:0x0517, B:247:0x0528, B:249:0x0533, B:253:0x053b, B:255:0x0543, B:257:0x0547, B:258:0x0552, B:260:0x0558, B:313:0x0676, B:316:0x067d, B:318:0x0681, B:320:0x0689, B:321:0x068c, B:322:0x068f, B:324:0x0695, B:326:0x069e, B:328:0x06a8, B:330:0x06ae, B:332:0x06b4, B:339:0x06d6, B:341:0x06dc, B:345:0x06e6, B:355:0x06fe, B:352:0x06f7, B:354:0x06fb, B:333:0x06bb, B:336:0x06c9, B:337:0x06d1, B:338:0x06d2, B:261:0x0563, B:263:0x0569, B:265:0x056d, B:292:0x0618, B:294:0x0624, B:295:0x0631, B:297:0x0638, B:299:0x063c, B:303:0x0645, B:305:0x0654, B:307:0x065a, B:309:0x0664, B:310:0x0669, B:311:0x066e, B:312:0x0673, B:268:0x057f, B:270:0x0583, B:272:0x0595, B:274:0x05a0, B:276:0x05aa, B:280:0x05b3, B:282:0x05bd, B:288:0x05c8, B:246:0x0521, B:357:0x0704, B:361:0x070b), top: B:438:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:273:0x059e  */
    /* JADX WARN: Code duplicated, block: B:279:0x05b2  */
    /* JADX WARN: Code duplicated, block: B:285:0x05c3  */
    /* JADX WARN: Code duplicated, block: B:290:0x0613 A[PHI: r35
  0x0613: PHI (r35v4 long) = (r35v2 long), (r9v2 long) binds: [B:291:0x0615, B:289:0x0611] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:294:0x0624 A[Catch: RuntimeException -> 0x0022, IOException -> 0x0025, zzwk -> 0x0028, zzhq -> 0x002b, zzat -> 0x002e, zzuf -> 0x0031, zzjk -> 0x0034, TryCatch #7 {zzat -> 0x002e, zzhq -> 0x002b, zzjk -> 0x0034, zzuf -> 0x0031, zzwk -> 0x0028, IOException -> 0x0025, RuntimeException -> 0x0022, blocks: (B:3:0x000b, B:4:0x0012, B:6:0x0016, B:22:0x0037, B:24:0x003d, B:25:0x0043, B:27:0x004d, B:29:0x0053, B:31:0x0057, B:33:0x005f, B:34:0x0064, B:36:0x0068, B:37:0x0072, B:39:0x007f, B:40:0x0086, B:41:0x008c, B:43:0x0095, B:44:0x009d, B:45:0x00a4, B:46:0x00b3, B:47:0x00c0, B:51:0x00d1, B:52:0x00d9, B:54:0x00e8, B:55:0x00f0, B:60:0x00ff, B:58:0x00f8, B:61:0x0104, B:65:0x0120, B:66:0x0138, B:67:0x0149, B:68:0x0161, B:69:0x0166, B:70:0x016b, B:74:0x0172, B:76:0x017b, B:78:0x0187, B:79:0x018f, B:80:0x019a, B:81:0x01ae, B:82:0x01c6, B:83:0x01dc, B:85:0x01eb, B:86:0x01ef, B:87:0x0200, B:89:0x020f, B:90:0x022b, B:91:0x023e, B:92:0x0247, B:94:0x0259, B:95:0x0265, B:96:0x0275, B:98:0x0281, B:101:0x028c, B:102:0x0293, B:103:0x029e, B:107:0x02a5, B:109:0x02ad, B:111:0x02b1, B:113:0x02b6, B:115:0x02c0, B:116:0x02c5, B:120:0x02cc, B:122:0x02dc, B:126:0x02e6, B:123:0x02e0, B:125:0x02e3, B:127:0x02eb, B:129:0x02fd, B:133:0x0307, B:130:0x0301, B:132:0x0304, B:134:0x030c, B:135:0x0311, B:137:0x031d, B:138:0x0327, B:140:0x032d, B:148:0x0348, B:155:0x0397, B:185:0x03dc, B:188:0x03e4, B:189:0x03e5, B:191:0x03ed, B:193:0x040a, B:194:0x040e, B:202:0x0442, B:204:0x0450, B:205:0x045d, B:206:0x045e, B:207:0x0465, B:208:0x046f, B:209:0x0483, B:210:0x048e, B:212:0x049d, B:213:0x04a0, B:219:0x04ad, B:220:0x04b0, B:222:0x04b8, B:223:0x04bd, B:225:0x04c9, B:226:0x04e5, B:228:0x04e9, B:230:0x04f1, B:245:0x051b, B:231:0x04f5, B:233:0x04fe, B:237:0x0507, B:243:0x0517, B:247:0x0528, B:249:0x0533, B:253:0x053b, B:255:0x0543, B:257:0x0547, B:258:0x0552, B:260:0x0558, B:313:0x0676, B:316:0x067d, B:318:0x0681, B:320:0x0689, B:321:0x068c, B:322:0x068f, B:324:0x0695, B:326:0x069e, B:328:0x06a8, B:330:0x06ae, B:332:0x06b4, B:339:0x06d6, B:341:0x06dc, B:345:0x06e6, B:355:0x06fe, B:352:0x06f7, B:354:0x06fb, B:333:0x06bb, B:336:0x06c9, B:337:0x06d1, B:338:0x06d2, B:261:0x0563, B:263:0x0569, B:265:0x056d, B:292:0x0618, B:294:0x0624, B:295:0x0631, B:297:0x0638, B:299:0x063c, B:303:0x0645, B:305:0x0654, B:307:0x065a, B:309:0x0664, B:310:0x0669, B:311:0x066e, B:312:0x0673, B:268:0x057f, B:270:0x0583, B:272:0x0595, B:274:0x05a0, B:276:0x05aa, B:280:0x05b3, B:282:0x05bd, B:288:0x05c8, B:246:0x0521, B:357:0x0704, B:361:0x070b), top: B:438:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:295:0x0631 A[Catch: RuntimeException -> 0x0022, IOException -> 0x0025, zzwk -> 0x0028, zzhq -> 0x002b, zzat -> 0x002e, zzuf -> 0x0031, zzjk -> 0x0034, PHI: r35 r37
  0x0631: PHI (r35v1 long) = (r35v0 long), (r9v2 long) binds: [B:267:0x0579, B:289:0x0611] A[DONT_GENERATE, DONT_INLINE]
  0x0631: PHI (r37v1 boolean) = (r37v0 boolean), (r8v4 boolean) binds: [B:267:0x0579, B:289:0x0611] A[DONT_GENERATE, DONT_INLINE], TryCatch #7 {zzat -> 0x002e, zzhq -> 0x002b, zzjk -> 0x0034, zzuf -> 0x0031, zzwk -> 0x0028, IOException -> 0x0025, RuntimeException -> 0x0022, blocks: (B:3:0x000b, B:4:0x0012, B:6:0x0016, B:22:0x0037, B:24:0x003d, B:25:0x0043, B:27:0x004d, B:29:0x0053, B:31:0x0057, B:33:0x005f, B:34:0x0064, B:36:0x0068, B:37:0x0072, B:39:0x007f, B:40:0x0086, B:41:0x008c, B:43:0x0095, B:44:0x009d, B:45:0x00a4, B:46:0x00b3, B:47:0x00c0, B:51:0x00d1, B:52:0x00d9, B:54:0x00e8, B:55:0x00f0, B:60:0x00ff, B:58:0x00f8, B:61:0x0104, B:65:0x0120, B:66:0x0138, B:67:0x0149, B:68:0x0161, B:69:0x0166, B:70:0x016b, B:74:0x0172, B:76:0x017b, B:78:0x0187, B:79:0x018f, B:80:0x019a, B:81:0x01ae, B:82:0x01c6, B:83:0x01dc, B:85:0x01eb, B:86:0x01ef, B:87:0x0200, B:89:0x020f, B:90:0x022b, B:91:0x023e, B:92:0x0247, B:94:0x0259, B:95:0x0265, B:96:0x0275, B:98:0x0281, B:101:0x028c, B:102:0x0293, B:103:0x029e, B:107:0x02a5, B:109:0x02ad, B:111:0x02b1, B:113:0x02b6, B:115:0x02c0, B:116:0x02c5, B:120:0x02cc, B:122:0x02dc, B:126:0x02e6, B:123:0x02e0, B:125:0x02e3, B:127:0x02eb, B:129:0x02fd, B:133:0x0307, B:130:0x0301, B:132:0x0304, B:134:0x030c, B:135:0x0311, B:137:0x031d, B:138:0x0327, B:140:0x032d, B:148:0x0348, B:155:0x0397, B:185:0x03dc, B:188:0x03e4, B:189:0x03e5, B:191:0x03ed, B:193:0x040a, B:194:0x040e, B:202:0x0442, B:204:0x0450, B:205:0x045d, B:206:0x045e, B:207:0x0465, B:208:0x046f, B:209:0x0483, B:210:0x048e, B:212:0x049d, B:213:0x04a0, B:219:0x04ad, B:220:0x04b0, B:222:0x04b8, B:223:0x04bd, B:225:0x04c9, B:226:0x04e5, B:228:0x04e9, B:230:0x04f1, B:245:0x051b, B:231:0x04f5, B:233:0x04fe, B:237:0x0507, B:243:0x0517, B:247:0x0528, B:249:0x0533, B:253:0x053b, B:255:0x0543, B:257:0x0547, B:258:0x0552, B:260:0x0558, B:313:0x0676, B:316:0x067d, B:318:0x0681, B:320:0x0689, B:321:0x068c, B:322:0x068f, B:324:0x0695, B:326:0x069e, B:328:0x06a8, B:330:0x06ae, B:332:0x06b4, B:339:0x06d6, B:341:0x06dc, B:345:0x06e6, B:355:0x06fe, B:352:0x06f7, B:354:0x06fb, B:333:0x06bb, B:336:0x06c9, B:337:0x06d1, B:338:0x06d2, B:261:0x0563, B:263:0x0569, B:265:0x056d, B:292:0x0618, B:294:0x0624, B:295:0x0631, B:297:0x0638, B:299:0x063c, B:303:0x0645, B:305:0x0654, B:307:0x065a, B:309:0x0664, B:310:0x0669, B:311:0x066e, B:312:0x0673, B:268:0x057f, B:270:0x0583, B:272:0x0595, B:274:0x05a0, B:276:0x05aa, B:280:0x05b3, B:282:0x05bd, B:288:0x05c8, B:246:0x0521, B:357:0x0704, B:361:0x070b), top: B:438:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:297:0x0638 A[Catch: RuntimeException -> 0x0022, IOException -> 0x0025, zzwk -> 0x0028, zzhq -> 0x002b, zzat -> 0x002e, zzuf -> 0x0031, zzjk -> 0x0034, TryCatch #7 {zzat -> 0x002e, zzhq -> 0x002b, zzjk -> 0x0034, zzuf -> 0x0031, zzwk -> 0x0028, IOException -> 0x0025, RuntimeException -> 0x0022, blocks: (B:3:0x000b, B:4:0x0012, B:6:0x0016, B:22:0x0037, B:24:0x003d, B:25:0x0043, B:27:0x004d, B:29:0x0053, B:31:0x0057, B:33:0x005f, B:34:0x0064, B:36:0x0068, B:37:0x0072, B:39:0x007f, B:40:0x0086, B:41:0x008c, B:43:0x0095, B:44:0x009d, B:45:0x00a4, B:46:0x00b3, B:47:0x00c0, B:51:0x00d1, B:52:0x00d9, B:54:0x00e8, B:55:0x00f0, B:60:0x00ff, B:58:0x00f8, B:61:0x0104, B:65:0x0120, B:66:0x0138, B:67:0x0149, B:68:0x0161, B:69:0x0166, B:70:0x016b, B:74:0x0172, B:76:0x017b, B:78:0x0187, B:79:0x018f, B:80:0x019a, B:81:0x01ae, B:82:0x01c6, B:83:0x01dc, B:85:0x01eb, B:86:0x01ef, B:87:0x0200, B:89:0x020f, B:90:0x022b, B:91:0x023e, B:92:0x0247, B:94:0x0259, B:95:0x0265, B:96:0x0275, B:98:0x0281, B:101:0x028c, B:102:0x0293, B:103:0x029e, B:107:0x02a5, B:109:0x02ad, B:111:0x02b1, B:113:0x02b6, B:115:0x02c0, B:116:0x02c5, B:120:0x02cc, B:122:0x02dc, B:126:0x02e6, B:123:0x02e0, B:125:0x02e3, B:127:0x02eb, B:129:0x02fd, B:133:0x0307, B:130:0x0301, B:132:0x0304, B:134:0x030c, B:135:0x0311, B:137:0x031d, B:138:0x0327, B:140:0x032d, B:148:0x0348, B:155:0x0397, B:185:0x03dc, B:188:0x03e4, B:189:0x03e5, B:191:0x03ed, B:193:0x040a, B:194:0x040e, B:202:0x0442, B:204:0x0450, B:205:0x045d, B:206:0x045e, B:207:0x0465, B:208:0x046f, B:209:0x0483, B:210:0x048e, B:212:0x049d, B:213:0x04a0, B:219:0x04ad, B:220:0x04b0, B:222:0x04b8, B:223:0x04bd, B:225:0x04c9, B:226:0x04e5, B:228:0x04e9, B:230:0x04f1, B:245:0x051b, B:231:0x04f5, B:233:0x04fe, B:237:0x0507, B:243:0x0517, B:247:0x0528, B:249:0x0533, B:253:0x053b, B:255:0x0543, B:257:0x0547, B:258:0x0552, B:260:0x0558, B:313:0x0676, B:316:0x067d, B:318:0x0681, B:320:0x0689, B:321:0x068c, B:322:0x068f, B:324:0x0695, B:326:0x069e, B:328:0x06a8, B:330:0x06ae, B:332:0x06b4, B:339:0x06d6, B:341:0x06dc, B:345:0x06e6, B:355:0x06fe, B:352:0x06f7, B:354:0x06fb, B:333:0x06bb, B:336:0x06c9, B:337:0x06d1, B:338:0x06d2, B:261:0x0563, B:263:0x0569, B:265:0x056d, B:292:0x0618, B:294:0x0624, B:295:0x0631, B:297:0x0638, B:299:0x063c, B:303:0x0645, B:305:0x0654, B:307:0x065a, B:309:0x0664, B:310:0x0669, B:311:0x066e, B:312:0x0673, B:268:0x057f, B:270:0x0583, B:272:0x0595, B:274:0x05a0, B:276:0x05aa, B:280:0x05b3, B:282:0x05bd, B:288:0x05c8, B:246:0x0521, B:357:0x0704, B:361:0x070b), top: B:438:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:299:0x063c A[Catch: RuntimeException -> 0x0022, IOException -> 0x0025, zzwk -> 0x0028, zzhq -> 0x002b, zzat -> 0x002e, zzuf -> 0x0031, zzjk -> 0x0034, TryCatch #7 {zzat -> 0x002e, zzhq -> 0x002b, zzjk -> 0x0034, zzuf -> 0x0031, zzwk -> 0x0028, IOException -> 0x0025, RuntimeException -> 0x0022, blocks: (B:3:0x000b, B:4:0x0012, B:6:0x0016, B:22:0x0037, B:24:0x003d, B:25:0x0043, B:27:0x004d, B:29:0x0053, B:31:0x0057, B:33:0x005f, B:34:0x0064, B:36:0x0068, B:37:0x0072, B:39:0x007f, B:40:0x0086, B:41:0x008c, B:43:0x0095, B:44:0x009d, B:45:0x00a4, B:46:0x00b3, B:47:0x00c0, B:51:0x00d1, B:52:0x00d9, B:54:0x00e8, B:55:0x00f0, B:60:0x00ff, B:58:0x00f8, B:61:0x0104, B:65:0x0120, B:66:0x0138, B:67:0x0149, B:68:0x0161, B:69:0x0166, B:70:0x016b, B:74:0x0172, B:76:0x017b, B:78:0x0187, B:79:0x018f, B:80:0x019a, B:81:0x01ae, B:82:0x01c6, B:83:0x01dc, B:85:0x01eb, B:86:0x01ef, B:87:0x0200, B:89:0x020f, B:90:0x022b, B:91:0x023e, B:92:0x0247, B:94:0x0259, B:95:0x0265, B:96:0x0275, B:98:0x0281, B:101:0x028c, B:102:0x0293, B:103:0x029e, B:107:0x02a5, B:109:0x02ad, B:111:0x02b1, B:113:0x02b6, B:115:0x02c0, B:116:0x02c5, B:120:0x02cc, B:122:0x02dc, B:126:0x02e6, B:123:0x02e0, B:125:0x02e3, B:127:0x02eb, B:129:0x02fd, B:133:0x0307, B:130:0x0301, B:132:0x0304, B:134:0x030c, B:135:0x0311, B:137:0x031d, B:138:0x0327, B:140:0x032d, B:148:0x0348, B:155:0x0397, B:185:0x03dc, B:188:0x03e4, B:189:0x03e5, B:191:0x03ed, B:193:0x040a, B:194:0x040e, B:202:0x0442, B:204:0x0450, B:205:0x045d, B:206:0x045e, B:207:0x0465, B:208:0x046f, B:209:0x0483, B:210:0x048e, B:212:0x049d, B:213:0x04a0, B:219:0x04ad, B:220:0x04b0, B:222:0x04b8, B:223:0x04bd, B:225:0x04c9, B:226:0x04e5, B:228:0x04e9, B:230:0x04f1, B:245:0x051b, B:231:0x04f5, B:233:0x04fe, B:237:0x0507, B:243:0x0517, B:247:0x0528, B:249:0x0533, B:253:0x053b, B:255:0x0543, B:257:0x0547, B:258:0x0552, B:260:0x0558, B:313:0x0676, B:316:0x067d, B:318:0x0681, B:320:0x0689, B:321:0x068c, B:322:0x068f, B:324:0x0695, B:326:0x069e, B:328:0x06a8, B:330:0x06ae, B:332:0x06b4, B:339:0x06d6, B:341:0x06dc, B:345:0x06e6, B:355:0x06fe, B:352:0x06f7, B:354:0x06fb, B:333:0x06bb, B:336:0x06c9, B:337:0x06d1, B:338:0x06d2, B:261:0x0563, B:263:0x0569, B:265:0x056d, B:292:0x0618, B:294:0x0624, B:295:0x0631, B:297:0x0638, B:299:0x063c, B:303:0x0645, B:305:0x0654, B:307:0x065a, B:309:0x0664, B:310:0x0669, B:311:0x066e, B:312:0x0673, B:268:0x057f, B:270:0x0583, B:272:0x0595, B:274:0x05a0, B:276:0x05aa, B:280:0x05b3, B:282:0x05bd, B:288:0x05c8, B:246:0x0521, B:357:0x0704, B:361:0x070b), top: B:438:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:301:0x0642  */
    /* JADX WARN: Code duplicated, block: B:302:0x0643 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:303:0x0645 A[Catch: RuntimeException -> 0x0022, IOException -> 0x0025, zzwk -> 0x0028, zzhq -> 0x002b, zzat -> 0x002e, zzuf -> 0x0031, zzjk -> 0x0034, TryCatch #7 {zzat -> 0x002e, zzhq -> 0x002b, zzjk -> 0x0034, zzuf -> 0x0031, zzwk -> 0x0028, IOException -> 0x0025, RuntimeException -> 0x0022, blocks: (B:3:0x000b, B:4:0x0012, B:6:0x0016, B:22:0x0037, B:24:0x003d, B:25:0x0043, B:27:0x004d, B:29:0x0053, B:31:0x0057, B:33:0x005f, B:34:0x0064, B:36:0x0068, B:37:0x0072, B:39:0x007f, B:40:0x0086, B:41:0x008c, B:43:0x0095, B:44:0x009d, B:45:0x00a4, B:46:0x00b3, B:47:0x00c0, B:51:0x00d1, B:52:0x00d9, B:54:0x00e8, B:55:0x00f0, B:60:0x00ff, B:58:0x00f8, B:61:0x0104, B:65:0x0120, B:66:0x0138, B:67:0x0149, B:68:0x0161, B:69:0x0166, B:70:0x016b, B:74:0x0172, B:76:0x017b, B:78:0x0187, B:79:0x018f, B:80:0x019a, B:81:0x01ae, B:82:0x01c6, B:83:0x01dc, B:85:0x01eb, B:86:0x01ef, B:87:0x0200, B:89:0x020f, B:90:0x022b, B:91:0x023e, B:92:0x0247, B:94:0x0259, B:95:0x0265, B:96:0x0275, B:98:0x0281, B:101:0x028c, B:102:0x0293, B:103:0x029e, B:107:0x02a5, B:109:0x02ad, B:111:0x02b1, B:113:0x02b6, B:115:0x02c0, B:116:0x02c5, B:120:0x02cc, B:122:0x02dc, B:126:0x02e6, B:123:0x02e0, B:125:0x02e3, B:127:0x02eb, B:129:0x02fd, B:133:0x0307, B:130:0x0301, B:132:0x0304, B:134:0x030c, B:135:0x0311, B:137:0x031d, B:138:0x0327, B:140:0x032d, B:148:0x0348, B:155:0x0397, B:185:0x03dc, B:188:0x03e4, B:189:0x03e5, B:191:0x03ed, B:193:0x040a, B:194:0x040e, B:202:0x0442, B:204:0x0450, B:205:0x045d, B:206:0x045e, B:207:0x0465, B:208:0x046f, B:209:0x0483, B:210:0x048e, B:212:0x049d, B:213:0x04a0, B:219:0x04ad, B:220:0x04b0, B:222:0x04b8, B:223:0x04bd, B:225:0x04c9, B:226:0x04e5, B:228:0x04e9, B:230:0x04f1, B:245:0x051b, B:231:0x04f5, B:233:0x04fe, B:237:0x0507, B:243:0x0517, B:247:0x0528, B:249:0x0533, B:253:0x053b, B:255:0x0543, B:257:0x0547, B:258:0x0552, B:260:0x0558, B:313:0x0676, B:316:0x067d, B:318:0x0681, B:320:0x0689, B:321:0x068c, B:322:0x068f, B:324:0x0695, B:326:0x069e, B:328:0x06a8, B:330:0x06ae, B:332:0x06b4, B:339:0x06d6, B:341:0x06dc, B:345:0x06e6, B:355:0x06fe, B:352:0x06f7, B:354:0x06fb, B:333:0x06bb, B:336:0x06c9, B:337:0x06d1, B:338:0x06d2, B:261:0x0563, B:263:0x0569, B:265:0x056d, B:292:0x0618, B:294:0x0624, B:295:0x0631, B:297:0x0638, B:299:0x063c, B:303:0x0645, B:305:0x0654, B:307:0x065a, B:309:0x0664, B:310:0x0669, B:311:0x066e, B:312:0x0673, B:268:0x057f, B:270:0x0583, B:272:0x0595, B:274:0x05a0, B:276:0x05aa, B:280:0x05b3, B:282:0x05bd, B:288:0x05c8, B:246:0x0521, B:357:0x0704, B:361:0x070b), top: B:438:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:305:0x0654 A[Catch: RuntimeException -> 0x0022, IOException -> 0x0025, zzwk -> 0x0028, zzhq -> 0x002b, zzat -> 0x002e, zzuf -> 0x0031, zzjk -> 0x0034, TryCatch #7 {zzat -> 0x002e, zzhq -> 0x002b, zzjk -> 0x0034, zzuf -> 0x0031, zzwk -> 0x0028, IOException -> 0x0025, RuntimeException -> 0x0022, blocks: (B:3:0x000b, B:4:0x0012, B:6:0x0016, B:22:0x0037, B:24:0x003d, B:25:0x0043, B:27:0x004d, B:29:0x0053, B:31:0x0057, B:33:0x005f, B:34:0x0064, B:36:0x0068, B:37:0x0072, B:39:0x007f, B:40:0x0086, B:41:0x008c, B:43:0x0095, B:44:0x009d, B:45:0x00a4, B:46:0x00b3, B:47:0x00c0, B:51:0x00d1, B:52:0x00d9, B:54:0x00e8, B:55:0x00f0, B:60:0x00ff, B:58:0x00f8, B:61:0x0104, B:65:0x0120, B:66:0x0138, B:67:0x0149, B:68:0x0161, B:69:0x0166, B:70:0x016b, B:74:0x0172, B:76:0x017b, B:78:0x0187, B:79:0x018f, B:80:0x019a, B:81:0x01ae, B:82:0x01c6, B:83:0x01dc, B:85:0x01eb, B:86:0x01ef, B:87:0x0200, B:89:0x020f, B:90:0x022b, B:91:0x023e, B:92:0x0247, B:94:0x0259, B:95:0x0265, B:96:0x0275, B:98:0x0281, B:101:0x028c, B:102:0x0293, B:103:0x029e, B:107:0x02a5, B:109:0x02ad, B:111:0x02b1, B:113:0x02b6, B:115:0x02c0, B:116:0x02c5, B:120:0x02cc, B:122:0x02dc, B:126:0x02e6, B:123:0x02e0, B:125:0x02e3, B:127:0x02eb, B:129:0x02fd, B:133:0x0307, B:130:0x0301, B:132:0x0304, B:134:0x030c, B:135:0x0311, B:137:0x031d, B:138:0x0327, B:140:0x032d, B:148:0x0348, B:155:0x0397, B:185:0x03dc, B:188:0x03e4, B:189:0x03e5, B:191:0x03ed, B:193:0x040a, B:194:0x040e, B:202:0x0442, B:204:0x0450, B:205:0x045d, B:206:0x045e, B:207:0x0465, B:208:0x046f, B:209:0x0483, B:210:0x048e, B:212:0x049d, B:213:0x04a0, B:219:0x04ad, B:220:0x04b0, B:222:0x04b8, B:223:0x04bd, B:225:0x04c9, B:226:0x04e5, B:228:0x04e9, B:230:0x04f1, B:245:0x051b, B:231:0x04f5, B:233:0x04fe, B:237:0x0507, B:243:0x0517, B:247:0x0528, B:249:0x0533, B:253:0x053b, B:255:0x0543, B:257:0x0547, B:258:0x0552, B:260:0x0558, B:313:0x0676, B:316:0x067d, B:318:0x0681, B:320:0x0689, B:321:0x068c, B:322:0x068f, B:324:0x0695, B:326:0x069e, B:328:0x06a8, B:330:0x06ae, B:332:0x06b4, B:339:0x06d6, B:341:0x06dc, B:345:0x06e6, B:355:0x06fe, B:352:0x06f7, B:354:0x06fb, B:333:0x06bb, B:336:0x06c9, B:337:0x06d1, B:338:0x06d2, B:261:0x0563, B:263:0x0569, B:265:0x056d, B:292:0x0618, B:294:0x0624, B:295:0x0631, B:297:0x0638, B:299:0x063c, B:303:0x0645, B:305:0x0654, B:307:0x065a, B:309:0x0664, B:310:0x0669, B:311:0x066e, B:312:0x0673, B:268:0x057f, B:270:0x0583, B:272:0x0595, B:274:0x05a0, B:276:0x05aa, B:280:0x05b3, B:282:0x05bd, B:288:0x05c8, B:246:0x0521, B:357:0x0704, B:361:0x070b), top: B:438:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:307:0x065a A[Catch: RuntimeException -> 0x0022, IOException -> 0x0025, zzwk -> 0x0028, zzhq -> 0x002b, zzat -> 0x002e, zzuf -> 0x0031, zzjk -> 0x0034, TryCatch #7 {zzat -> 0x002e, zzhq -> 0x002b, zzjk -> 0x0034, zzuf -> 0x0031, zzwk -> 0x0028, IOException -> 0x0025, RuntimeException -> 0x0022, blocks: (B:3:0x000b, B:4:0x0012, B:6:0x0016, B:22:0x0037, B:24:0x003d, B:25:0x0043, B:27:0x004d, B:29:0x0053, B:31:0x0057, B:33:0x005f, B:34:0x0064, B:36:0x0068, B:37:0x0072, B:39:0x007f, B:40:0x0086, B:41:0x008c, B:43:0x0095, B:44:0x009d, B:45:0x00a4, B:46:0x00b3, B:47:0x00c0, B:51:0x00d1, B:52:0x00d9, B:54:0x00e8, B:55:0x00f0, B:60:0x00ff, B:58:0x00f8, B:61:0x0104, B:65:0x0120, B:66:0x0138, B:67:0x0149, B:68:0x0161, B:69:0x0166, B:70:0x016b, B:74:0x0172, B:76:0x017b, B:78:0x0187, B:79:0x018f, B:80:0x019a, B:81:0x01ae, B:82:0x01c6, B:83:0x01dc, B:85:0x01eb, B:86:0x01ef, B:87:0x0200, B:89:0x020f, B:90:0x022b, B:91:0x023e, B:92:0x0247, B:94:0x0259, B:95:0x0265, B:96:0x0275, B:98:0x0281, B:101:0x028c, B:102:0x0293, B:103:0x029e, B:107:0x02a5, B:109:0x02ad, B:111:0x02b1, B:113:0x02b6, B:115:0x02c0, B:116:0x02c5, B:120:0x02cc, B:122:0x02dc, B:126:0x02e6, B:123:0x02e0, B:125:0x02e3, B:127:0x02eb, B:129:0x02fd, B:133:0x0307, B:130:0x0301, B:132:0x0304, B:134:0x030c, B:135:0x0311, B:137:0x031d, B:138:0x0327, B:140:0x032d, B:148:0x0348, B:155:0x0397, B:185:0x03dc, B:188:0x03e4, B:189:0x03e5, B:191:0x03ed, B:193:0x040a, B:194:0x040e, B:202:0x0442, B:204:0x0450, B:205:0x045d, B:206:0x045e, B:207:0x0465, B:208:0x046f, B:209:0x0483, B:210:0x048e, B:212:0x049d, B:213:0x04a0, B:219:0x04ad, B:220:0x04b0, B:222:0x04b8, B:223:0x04bd, B:225:0x04c9, B:226:0x04e5, B:228:0x04e9, B:230:0x04f1, B:245:0x051b, B:231:0x04f5, B:233:0x04fe, B:237:0x0507, B:243:0x0517, B:247:0x0528, B:249:0x0533, B:253:0x053b, B:255:0x0543, B:257:0x0547, B:258:0x0552, B:260:0x0558, B:313:0x0676, B:316:0x067d, B:318:0x0681, B:320:0x0689, B:321:0x068c, B:322:0x068f, B:324:0x0695, B:326:0x069e, B:328:0x06a8, B:330:0x06ae, B:332:0x06b4, B:339:0x06d6, B:341:0x06dc, B:345:0x06e6, B:355:0x06fe, B:352:0x06f7, B:354:0x06fb, B:333:0x06bb, B:336:0x06c9, B:337:0x06d1, B:338:0x06d2, B:261:0x0563, B:263:0x0569, B:265:0x056d, B:292:0x0618, B:294:0x0624, B:295:0x0631, B:297:0x0638, B:299:0x063c, B:303:0x0645, B:305:0x0654, B:307:0x065a, B:309:0x0664, B:310:0x0669, B:311:0x066e, B:312:0x0673, B:268:0x057f, B:270:0x0583, B:272:0x0595, B:274:0x05a0, B:276:0x05aa, B:280:0x05b3, B:282:0x05bd, B:288:0x05c8, B:246:0x0521, B:357:0x0704, B:361:0x070b), top: B:438:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:309:0x0664 A[Catch: RuntimeException -> 0x0022, IOException -> 0x0025, zzwk -> 0x0028, zzhq -> 0x002b, zzat -> 0x002e, zzuf -> 0x0031, zzjk -> 0x0034, LOOP:7: B:308:0x0662->B:309:0x0664, LOOP_END, TryCatch #7 {zzat -> 0x002e, zzhq -> 0x002b, zzjk -> 0x0034, zzuf -> 0x0031, zzwk -> 0x0028, IOException -> 0x0025, RuntimeException -> 0x0022, blocks: (B:3:0x000b, B:4:0x0012, B:6:0x0016, B:22:0x0037, B:24:0x003d, B:25:0x0043, B:27:0x004d, B:29:0x0053, B:31:0x0057, B:33:0x005f, B:34:0x0064, B:36:0x0068, B:37:0x0072, B:39:0x007f, B:40:0x0086, B:41:0x008c, B:43:0x0095, B:44:0x009d, B:45:0x00a4, B:46:0x00b3, B:47:0x00c0, B:51:0x00d1, B:52:0x00d9, B:54:0x00e8, B:55:0x00f0, B:60:0x00ff, B:58:0x00f8, B:61:0x0104, B:65:0x0120, B:66:0x0138, B:67:0x0149, B:68:0x0161, B:69:0x0166, B:70:0x016b, B:74:0x0172, B:76:0x017b, B:78:0x0187, B:79:0x018f, B:80:0x019a, B:81:0x01ae, B:82:0x01c6, B:83:0x01dc, B:85:0x01eb, B:86:0x01ef, B:87:0x0200, B:89:0x020f, B:90:0x022b, B:91:0x023e, B:92:0x0247, B:94:0x0259, B:95:0x0265, B:96:0x0275, B:98:0x0281, B:101:0x028c, B:102:0x0293, B:103:0x029e, B:107:0x02a5, B:109:0x02ad, B:111:0x02b1, B:113:0x02b6, B:115:0x02c0, B:116:0x02c5, B:120:0x02cc, B:122:0x02dc, B:126:0x02e6, B:123:0x02e0, B:125:0x02e3, B:127:0x02eb, B:129:0x02fd, B:133:0x0307, B:130:0x0301, B:132:0x0304, B:134:0x030c, B:135:0x0311, B:137:0x031d, B:138:0x0327, B:140:0x032d, B:148:0x0348, B:155:0x0397, B:185:0x03dc, B:188:0x03e4, B:189:0x03e5, B:191:0x03ed, B:193:0x040a, B:194:0x040e, B:202:0x0442, B:204:0x0450, B:205:0x045d, B:206:0x045e, B:207:0x0465, B:208:0x046f, B:209:0x0483, B:210:0x048e, B:212:0x049d, B:213:0x04a0, B:219:0x04ad, B:220:0x04b0, B:222:0x04b8, B:223:0x04bd, B:225:0x04c9, B:226:0x04e5, B:228:0x04e9, B:230:0x04f1, B:245:0x051b, B:231:0x04f5, B:233:0x04fe, B:237:0x0507, B:243:0x0517, B:247:0x0528, B:249:0x0533, B:253:0x053b, B:255:0x0543, B:257:0x0547, B:258:0x0552, B:260:0x0558, B:313:0x0676, B:316:0x067d, B:318:0x0681, B:320:0x0689, B:321:0x068c, B:322:0x068f, B:324:0x0695, B:326:0x069e, B:328:0x06a8, B:330:0x06ae, B:332:0x06b4, B:339:0x06d6, B:341:0x06dc, B:345:0x06e6, B:355:0x06fe, B:352:0x06f7, B:354:0x06fb, B:333:0x06bb, B:336:0x06c9, B:337:0x06d1, B:338:0x06d2, B:261:0x0563, B:263:0x0569, B:265:0x056d, B:292:0x0618, B:294:0x0624, B:295:0x0631, B:297:0x0638, B:299:0x063c, B:303:0x0645, B:305:0x0654, B:307:0x065a, B:309:0x0664, B:310:0x0669, B:311:0x066e, B:312:0x0673, B:268:0x057f, B:270:0x0583, B:272:0x0595, B:274:0x05a0, B:276:0x05aa, B:280:0x05b3, B:282:0x05bd, B:288:0x05c8, B:246:0x0521, B:357:0x0704, B:361:0x070b), top: B:438:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:338:0x06d2 A[Catch: RuntimeException -> 0x0022, IOException -> 0x0025, zzwk -> 0x0028, zzhq -> 0x002b, zzat -> 0x002e, zzuf -> 0x0031, zzjk -> 0x0034, TryCatch #7 {zzat -> 0x002e, zzhq -> 0x002b, zzjk -> 0x0034, zzuf -> 0x0031, zzwk -> 0x0028, IOException -> 0x0025, RuntimeException -> 0x0022, blocks: (B:3:0x000b, B:4:0x0012, B:6:0x0016, B:22:0x0037, B:24:0x003d, B:25:0x0043, B:27:0x004d, B:29:0x0053, B:31:0x0057, B:33:0x005f, B:34:0x0064, B:36:0x0068, B:37:0x0072, B:39:0x007f, B:40:0x0086, B:41:0x008c, B:43:0x0095, B:44:0x009d, B:45:0x00a4, B:46:0x00b3, B:47:0x00c0, B:51:0x00d1, B:52:0x00d9, B:54:0x00e8, B:55:0x00f0, B:60:0x00ff, B:58:0x00f8, B:61:0x0104, B:65:0x0120, B:66:0x0138, B:67:0x0149, B:68:0x0161, B:69:0x0166, B:70:0x016b, B:74:0x0172, B:76:0x017b, B:78:0x0187, B:79:0x018f, B:80:0x019a, B:81:0x01ae, B:82:0x01c6, B:83:0x01dc, B:85:0x01eb, B:86:0x01ef, B:87:0x0200, B:89:0x020f, B:90:0x022b, B:91:0x023e, B:92:0x0247, B:94:0x0259, B:95:0x0265, B:96:0x0275, B:98:0x0281, B:101:0x028c, B:102:0x0293, B:103:0x029e, B:107:0x02a5, B:109:0x02ad, B:111:0x02b1, B:113:0x02b6, B:115:0x02c0, B:116:0x02c5, B:120:0x02cc, B:122:0x02dc, B:126:0x02e6, B:123:0x02e0, B:125:0x02e3, B:127:0x02eb, B:129:0x02fd, B:133:0x0307, B:130:0x0301, B:132:0x0304, B:134:0x030c, B:135:0x0311, B:137:0x031d, B:138:0x0327, B:140:0x032d, B:148:0x0348, B:155:0x0397, B:185:0x03dc, B:188:0x03e4, B:189:0x03e5, B:191:0x03ed, B:193:0x040a, B:194:0x040e, B:202:0x0442, B:204:0x0450, B:205:0x045d, B:206:0x045e, B:207:0x0465, B:208:0x046f, B:209:0x0483, B:210:0x048e, B:212:0x049d, B:213:0x04a0, B:219:0x04ad, B:220:0x04b0, B:222:0x04b8, B:223:0x04bd, B:225:0x04c9, B:226:0x04e5, B:228:0x04e9, B:230:0x04f1, B:245:0x051b, B:231:0x04f5, B:233:0x04fe, B:237:0x0507, B:243:0x0517, B:247:0x0528, B:249:0x0533, B:253:0x053b, B:255:0x0543, B:257:0x0547, B:258:0x0552, B:260:0x0558, B:313:0x0676, B:316:0x067d, B:318:0x0681, B:320:0x0689, B:321:0x068c, B:322:0x068f, B:324:0x0695, B:326:0x069e, B:328:0x06a8, B:330:0x06ae, B:332:0x06b4, B:339:0x06d6, B:341:0x06dc, B:345:0x06e6, B:355:0x06fe, B:352:0x06f7, B:354:0x06fb, B:333:0x06bb, B:336:0x06c9, B:337:0x06d1, B:338:0x06d2, B:261:0x0563, B:263:0x0569, B:265:0x056d, B:292:0x0618, B:294:0x0624, B:295:0x0631, B:297:0x0638, B:299:0x063c, B:303:0x0645, B:305:0x0654, B:307:0x065a, B:309:0x0664, B:310:0x0669, B:311:0x066e, B:312:0x0673, B:268:0x057f, B:270:0x0583, B:272:0x0595, B:274:0x05a0, B:276:0x05aa, B:280:0x05b3, B:282:0x05bd, B:288:0x05c8, B:246:0x0521, B:357:0x0704, B:361:0x070b), top: B:438:0x000b }] */
    /* JADX WARN: Code duplicated, block: B:375:0x074f  */
    /* JADX WARN: Code duplicated, block: B:377:0x0753  */
    /* JADX WARN: Code duplicated, block: B:378:0x0756  */
    /* JADX WARN: Code duplicated, block: B:379:0x0759  */
    /* JADX WARN: Code duplicated, block: B:410:0x07e4  */
    /* JADX WARN: Code duplicated, block: B:412:0x07e8  */
    /* JADX WARN: Code duplicated, block: B:415:0x07f2  */
    /* JADX WARN: Code duplicated, block: B:417:0x07fe A[LOOP:9: B:417:0x07fe->B:419:0x0808, LOOP_START] */
    /* JADX WARN: Code duplicated, block: B:419:0x0808 A[LOOP:9: B:417:0x07fe->B:419:0x0808, LOOP_END] */
    /* JADX WARN: Instruction removed from duplicated block: B:307:0x065a, please report this as an issue */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) throws Throwable {
        zzjk zzjkVar;
        boolean z;
        int i;
        zzmf zzmfVar;
        zzxk zzxkVar;
        zzmc zzmcVarM40384VOXoBRSAa;
        int i2;
        boolean z2;
        boolean z3;
        boolean z4;
        zzms zzmsVar;
        zzmc zzmcVarM40398EcrQTnpuWeUz;
        int i3;
        zzmc zzmcVarM40398EcrQTnpuWeUz2;
        long jM40155oBRSAaY;
        zzmc zzmcVarM40404AaYbLdHgwGPDjtfZ;
        boolean z5;
        boolean z6;
        boolean zMo32613jtfZsNJMlC;
        try {
            zzd zzdVar = null;
            switch (message.what) {
                case 1:
                    boolean z7 = message.arg1 != 0;
                    int i4 = message.arg2;
                    m40305qkFVOXoB(z7, i4 >> 4, true, i4 & 15);
                    z = true;
                    m40260fZsNJMl();
                    return z;
                case 2:
                    z2 = true;
                    boolean z8 = false;
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    this.f44014lCixm.mo34402OXoBRS(2);
                    boolean z9 = this.f44026LdHgwGPDjtfZ;
                    if (!z9) {
                        m40336tfZsNJMlCixm();
                    }
                    int i5 = this.f44032SAaYbLdH.f44194oBRSAaY;
                    if (i5 != 1 && i5 != 4) {
                        if (z9) {
                            m40336tfZsNJMlCixm();
                        }
                        zzmf zzmfVar2 = this.f44055VOXoBRSAaYb;
                        zzmc zzmcVarM40398EcrQTnpuWeUz3 = zzmfVar2.m40398EcrQTnpuWeUz();
                        if (zzmcVarM40398EcrQTnpuWeUz3 != null) {
                            Trace.beginSection("doSomeWork");
                            m40294lCixm();
                            if (zzmcVarM40398EcrQTnpuWeUz3.f44096oBRSAaY) {
                                this.f44013fZsNJMlCixm = zzfl.m35679zyhKq(SystemClock.elapsedRealtime());
                                zzmcVarM40398EcrQTnpuWeUz3.f44091zyhKqkFVOX.mo41206fZsNJMl(this.f44032SAaYbLdH.f44181DjtfZsNJMl - this.f44031eUzyhK, false);
                                z3 = true;
                                z4 = true;
                                int i6 = 0;
                                while (true) {
                                    zzne[] zzneVarArr = this.f44063hKqkFVOX;
                                    if (i6 < 2) {
                                        zzne zzneVar = zzneVarArr[i6];
                                        if (zzneVar.m40517jtfZsNJMlC() == 0) {
                                            m40299sNJMlCixm(i6, z8);
                                        } else {
                                            zzneVar.m40494YbLdHgwGPDjtfZsN(this.f44044qkFVOXoB, this.f44013fZsNJMlCixm);
                                            z3 = z3 && zzneVar.m40477xb13f1487();
                                            boolean zM40516Cixm = zzneVar.m40516Cixm(zzmcVarM40398EcrQTnpuWeUz3);
                                            m40299sNJMlCixm(i6, zM40516Cixm);
                                            boolean z10 = z4 && zM40516Cixm;
                                            if (!zM40516Cixm) {
                                                m40338oBRSAaYb(i6);
                                            }
                                            z4 = z10;
                                        }
                                        i6++;
                                        z8 = false;
                                    }
                                }
                            } else {
                                zzmcVarM40398EcrQTnpuWeUz3.f44091zyhKqkFVOX.zzc();
                                z3 = true;
                                z4 = true;
                            }
                            long j = zzmcVarM40398EcrQTnpuWeUz3.f44095qkFVOXoBRSAaY.f44105jtfZsNJMlC;
                            long j2 = -9223372036854775807L;
                            if (z3 && zzmcVarM40398EcrQTnpuWeUz3.f44096oBRSAaY && (j == -9223372036854775807L || j <= this.f44032SAaYbLdH.f44181DjtfZsNJMl)) {
                                if (this.f44030kFVOXoBRSAaY) {
                                    this.f44030kFVOXoBRSAaY = false;
                                    m40305qkFVOXoB(false, this.f44032SAaYbLdH.f44189zyhKq, false, 5);
                                }
                                if (zzmcVarM40398EcrQTnpuWeUz3.f44095qkFVOXoBRSAaY.f44104YbLdHgwGPDjtfZsN) {
                                    m40283lCixm(4);
                                    m40309ixm();
                                    j2 = -9223372036854775807L;
                                } else {
                                    zzmsVar = this.f44032SAaYbLdH;
                                    if (zzmsVar.f44194oBRSAaY != 2) {
                                        z4 = z4;
                                        j2 = -9223372036854775807L;
                                        if (this.f44032SAaYbLdH.f44194oBRSAaY == 3) {
                                            if (this.f44061oBRSAaYb == 0) {
                                                if (!m40301x6428a58a()) {
                                                    m40313YbLdHgw(m40284AaYbLdH(), false);
                                                    m40283lCixm(2);
                                                    if (this.f44052JMlC) {
                                                        for (zzmcVarM40398EcrQTnpuWeUz = zzmfVar2.m40398EcrQTnpuWeUz(); zzmcVarM40398EcrQTnpuWeUz != null; zzmcVarM40398EcrQTnpuWeUz = zzmcVarM40398EcrQTnpuWeUz.m40353EcrQTnpuWeU()) {
                                                            for (zzaba zzabaVar : zzmcVarM40398EcrQTnpuWeUz.m40369OXoBRSAaYbL().f26287ixm) {
                                                            }
                                                        }
                                                        this.f44051HgwGPDjtfZsNJMl.m40152ixm();
                                                    }
                                                    m40309ixm();
                                                }
                                            } else if (!z4) {
                                                m40313YbLdHgw(m40284AaYbLdH(), false);
                                                m40283lCixm(2);
                                                if (this.f44052JMlC) {
                                                    while (zzmcVarM40398EcrQTnpuWeUz != null) {
                                                        while (i3 < r7) {
                                                        }
                                                    }
                                                    this.f44051HgwGPDjtfZsNJMl.m40152ixm();
                                                }
                                                m40309ixm();
                                            }
                                        }
                                    } else {
                                        if (this.f44061oBRSAaYb == 0) {
                                            zMo32613jtfZsNJMlC = m40301x6428a58a();
                                        } else {
                                            if (z4) {
                                                if (zzmsVar.f44191qkFVOXoBRSAaY) {
                                                    zzmcVarM40398EcrQTnpuWeUz2 = zzmfVar2.m40398EcrQTnpuWeUz();
                                                    if (m40340hKqkFVOX(this.f44032SAaYbLdH.f44187zyhKqkFVOX, zzmcVarM40398EcrQTnpuWeUz2.f44095qkFVOXoBRSAaY.f44103zyhKqkFVOX)) {
                                                        jM40155oBRSAaY = this.f44051HgwGPDjtfZsNJMl.m40155oBRSAaY();
                                                    } else {
                                                        jM40155oBRSAaY = -9223372036854775807L;
                                                    }
                                                    zzmcVarM40404AaYbLdHgwGPDjtfZ = zzmfVar2.m40404AaYbLdHgwGPDjtfZ();
                                                    if (zzmcVarM40404AaYbLdHgwGPDjtfZ.m40351RSAaYb()) {
                                                        z5 = false;
                                                    } else {
                                                        z5 = false;
                                                    }
                                                    if (zzmcVarM40404AaYbLdHgwGPDjtfZ.f44095qkFVOXoBRSAaY.f44103zyhKqkFVOX.m41252EcrQTnpuWeUzy()) {
                                                        z6 = false;
                                                    } else {
                                                        z6 = false;
                                                    }
                                                    if (z5) {
                                                    }
                                                }
                                                j2 = -9223372036854775807L;
                                                m40283lCixm(3);
                                                this.f44060oBRSAaYbLdHgwGPD = null;
                                                if (m40284AaYbLdH()) {
                                                    m40313YbLdHgw(false, false);
                                                    this.f44035OXoBRSAa.m40176zyhKqkFVOX();
                                                    m40300DjtfZsNJMl();
                                                }
                                            } else {
                                                z4 = z4;
                                                j2 = -9223372036854775807L;
                                            }
                                            if (this.f44032SAaYbLdH.f44194oBRSAaY == 3) {
                                                if (this.f44061oBRSAaYb == 0) {
                                                    if (!m40301x6428a58a()) {
                                                        m40313YbLdHgw(m40284AaYbLdH(), false);
                                                        m40283lCixm(2);
                                                        if (this.f44052JMlC) {
                                                            while (zzmcVarM40398EcrQTnpuWeUz != null) {
                                                                while (i3 < r7) {
                                                                }
                                                            }
                                                            this.f44051HgwGPDjtfZsNJMl.m40152ixm();
                                                        }
                                                        m40309ixm();
                                                    }
                                                } else if (!z4) {
                                                    m40313YbLdHgw(m40284AaYbLdH(), false);
                                                    m40283lCixm(2);
                                                    if (this.f44052JMlC) {
                                                        while (zzmcVarM40398EcrQTnpuWeUz != null) {
                                                            while (i3 < r7) {
                                                            }
                                                        }
                                                        this.f44051HgwGPDjtfZsNJMl.m40152ixm();
                                                    }
                                                    m40309ixm();
                                                }
                                            }
                                        }
                                        if (zMo32613jtfZsNJMlC) {
                                            m40283lCixm(3);
                                            this.f44060oBRSAaYbLdHgwGPD = null;
                                            if (m40284AaYbLdH()) {
                                                m40313YbLdHgw(false, false);
                                                this.f44035OXoBRSAa.m40176zyhKqkFVOX();
                                                m40300DjtfZsNJMl();
                                            }
                                        } else if (this.f44032SAaYbLdH.f44194oBRSAaY == 3) {
                                            if (this.f44061oBRSAaYb == 0) {
                                                if (!m40301x6428a58a()) {
                                                    m40313YbLdHgw(m40284AaYbLdH(), false);
                                                    m40283lCixm(2);
                                                    if (this.f44052JMlC) {
                                                        while (zzmcVarM40398EcrQTnpuWeUz != null) {
                                                            while (i3 < r7) {
                                                            }
                                                        }
                                                        this.f44051HgwGPDjtfZsNJMl.m40152ixm();
                                                    }
                                                    m40309ixm();
                                                }
                                            } else if (!z4) {
                                                m40313YbLdHgw(m40284AaYbLdH(), false);
                                                m40283lCixm(2);
                                                if (this.f44052JMlC) {
                                                    while (zzmcVarM40398EcrQTnpuWeUz != null) {
                                                        while (i3 < r7) {
                                                        }
                                                    }
                                                    this.f44051HgwGPDjtfZsNJMl.m40152ixm();
                                                }
                                                m40309ixm();
                                            }
                                        }
                                    }
                                }
                            } else {
                                zzmsVar = this.f44032SAaYbLdH;
                                if (zzmsVar.f44194oBRSAaY != 2) {
                                    z4 = z4;
                                    j2 = -9223372036854775807L;
                                    if (this.f44032SAaYbLdH.f44194oBRSAaY == 3) {
                                        if (this.f44061oBRSAaYb == 0) {
                                            if (!m40301x6428a58a()) {
                                                m40313YbLdHgw(m40284AaYbLdH(), false);
                                                m40283lCixm(2);
                                                if (this.f44052JMlC) {
                                                    while (zzmcVarM40398EcrQTnpuWeUz != null) {
                                                        while (i3 < r7) {
                                                        }
                                                    }
                                                    this.f44051HgwGPDjtfZsNJMl.m40152ixm();
                                                }
                                                m40309ixm();
                                            }
                                        } else if (!z4) {
                                            m40313YbLdHgw(m40284AaYbLdH(), false);
                                            m40283lCixm(2);
                                            if (this.f44052JMlC) {
                                                while (zzmcVarM40398EcrQTnpuWeUz != null) {
                                                    while (i3 < r7) {
                                                    }
                                                }
                                                this.f44051HgwGPDjtfZsNJMl.m40152ixm();
                                            }
                                            m40309ixm();
                                        }
                                    }
                                } else {
                                    if (this.f44061oBRSAaYb == 0) {
                                        zMo32613jtfZsNJMlC = m40301x6428a58a();
                                    } else {
                                        if (z4) {
                                            z4 = z4;
                                            j2 = -9223372036854775807L;
                                        } else {
                                            if (zzmsVar.f44191qkFVOXoBRSAaY) {
                                                zzmcVarM40398EcrQTnpuWeUz2 = zzmfVar2.m40398EcrQTnpuWeUz();
                                                if (m40340hKqkFVOX(this.f44032SAaYbLdH.f44187zyhKqkFVOX, zzmcVarM40398EcrQTnpuWeUz2.f44095qkFVOXoBRSAaY.f44103zyhKqkFVOX)) {
                                                    jM40155oBRSAaY = this.f44051HgwGPDjtfZsNJMl.m40155oBRSAaY();
                                                } else {
                                                    jM40155oBRSAaY = -9223372036854775807L;
                                                }
                                                zzmcVarM40404AaYbLdHgwGPDjtfZ = zzmfVar2.m40404AaYbLdHgwGPDjtfZ();
                                                if (zzmcVarM40404AaYbLdHgwGPDjtfZ.m40351RSAaYb() || !zzmcVarM40404AaYbLdHgwGPDjtfZ.f44095qkFVOXoBRSAaY.f44104YbLdHgwGPDjtfZsN) {
                                                    z5 = false;
                                                } else {
                                                    z5 = true;
                                                }
                                                if (zzmcVarM40404AaYbLdHgwGPDjtfZ.f44095qkFVOXoBRSAaY.f44103zyhKqkFVOX.m41252EcrQTnpuWeUzy() || zzmcVarM40404AaYbLdHgwGPDjtfZ.f44096oBRSAaY) {
                                                    z6 = false;
                                                } else {
                                                    z6 = true;
                                                }
                                                if (z5 && !z6) {
                                                    zMo32613jtfZsNJMlC = this.f44057jtfZsNJMlC.mo32613jtfZsNJMlC(new zzlx(this.f44036YbLdHgwGPDjtfZsN, this.f44032SAaYbLdH.f44187zyhKqkFVOX, zzmcVarM40398EcrQTnpuWeUz2.f44095qkFVOXoBRSAaY.f44103zyhKqkFVOX, this.f44044qkFVOXoB - zzmcVarM40398EcrQTnpuWeUz2.m40363zyhKqkFVOX(), m40275hKqkFVOXoB(zzmcVarM40404AaYbLdHgwGPDjtfZ.m40366jtfZsNJMlC()), this.f44035OXoBRSAa.mo40175puWeUzyhK().f28482zyhKqkFVOX, this.f44032SAaYbLdH.f44176DjtfZs, this.f44052JMlC, jM40155oBRSAaY, this.f44015EcrQTnpuW));
                                                }
                                                m40283lCixm(3);
                                                this.f44060oBRSAaYbLdHgwGPD = null;
                                                if (m40284AaYbLdH()) {
                                                    m40313YbLdHgw(false, false);
                                                    this.f44035OXoBRSAa.m40176zyhKqkFVOX();
                                                    m40300DjtfZsNJMl();
                                                }
                                            }
                                            j2 = -9223372036854775807L;
                                            m40283lCixm(3);
                                            this.f44060oBRSAaYbLdHgwGPD = null;
                                            if (m40284AaYbLdH()) {
                                                m40313YbLdHgw(false, false);
                                                this.f44035OXoBRSAa.m40176zyhKqkFVOX();
                                                m40300DjtfZsNJMl();
                                            }
                                        }
                                        if (this.f44032SAaYbLdH.f44194oBRSAaY == 3) {
                                            if (this.f44061oBRSAaYb == 0) {
                                                if (!m40301x6428a58a()) {
                                                    m40313YbLdHgw(m40284AaYbLdH(), false);
                                                    m40283lCixm(2);
                                                    if (this.f44052JMlC) {
                                                        while (zzmcVarM40398EcrQTnpuWeUz != null) {
                                                            while (i3 < r7) {
                                                            }
                                                        }
                                                        this.f44051HgwGPDjtfZsNJMl.m40152ixm();
                                                    }
                                                    m40309ixm();
                                                }
                                            } else if (!z4) {
                                                m40313YbLdHgw(m40284AaYbLdH(), false);
                                                m40283lCixm(2);
                                                if (this.f44052JMlC) {
                                                    while (zzmcVarM40398EcrQTnpuWeUz != null) {
                                                        while (i3 < r7) {
                                                        }
                                                    }
                                                    this.f44051HgwGPDjtfZsNJMl.m40152ixm();
                                                }
                                                m40309ixm();
                                            }
                                        }
                                    }
                                    if (zMo32613jtfZsNJMlC) {
                                        m40283lCixm(3);
                                        this.f44060oBRSAaYbLdHgwGPD = null;
                                        if (m40284AaYbLdH()) {
                                            m40313YbLdHgw(false, false);
                                            this.f44035OXoBRSAa.m40176zyhKqkFVOX();
                                            m40300DjtfZsNJMl();
                                        }
                                    } else if (this.f44032SAaYbLdH.f44194oBRSAaY == 3) {
                                        if (this.f44061oBRSAaYb == 0) {
                                            if (!m40301x6428a58a()) {
                                                m40313YbLdHgw(m40284AaYbLdH(), false);
                                                m40283lCixm(2);
                                                if (this.f44052JMlC) {
                                                    while (zzmcVarM40398EcrQTnpuWeUz != null) {
                                                        while (i3 < r7) {
                                                        }
                                                    }
                                                    this.f44051HgwGPDjtfZsNJMl.m40152ixm();
                                                }
                                                m40309ixm();
                                            }
                                        } else if (!z4) {
                                            m40313YbLdHgw(m40284AaYbLdH(), false);
                                            m40283lCixm(2);
                                            if (this.f44052JMlC) {
                                                while (zzmcVarM40398EcrQTnpuWeUz != null) {
                                                    while (i3 < r7) {
                                                    }
                                                }
                                                this.f44051HgwGPDjtfZsNJMl.m40152ixm();
                                            }
                                            m40309ixm();
                                        }
                                    }
                                }
                            }
                            if (this.f44032SAaYbLdH.f44194oBRSAaY == 2) {
                                int i7 = 0;
                                while (true) {
                                    zzne[] zzneVarArr2 = this.f44063hKqkFVOX;
                                    if (i7 < 2) {
                                        if (zzneVarArr2[i7].m40515VOXoBRSAaYb(zzmcVarM40398EcrQTnpuWeUz3)) {
                                            m40338oBRSAaYb(i7);
                                        }
                                        i7++;
                                    } else {
                                        zzms zzmsVar2 = this.f44032SAaYbLdH;
                                        if (zzmsVar2.f44191qkFVOXoBRSAaY || zzmsVar2.f44192OXoBRSAaYbL >= 500000 || !m40269VOXoBRSAaYb(zzmfVar2.m40404AaYbLdHgwGPDjtfZ()) || !m40284AaYbLdH()) {
                                            this.f44011yhKqkFVOXoB = j2;
                                        } else if (this.f44011yhKqkFVOXoB == j2) {
                                            this.f44011yhKqkFVOXoB = SystemClock.elapsedRealtime();
                                        } else if (SystemClock.elapsedRealtime() - this.f44011yhKqkFVOXoB >= 4000) {
                                            throw new zzfd(0, Sdk.SDKError.Reason.VUNGLE_OIT_CREATION_ERROR_VALUE);
                                        }
                                    }
                                }
                            } else {
                                this.f44011yhKqkFVOXoB = j2;
                            }
                            boolean z11 = m40284AaYbLdH() && this.f44032SAaYbLdH.f44194oBRSAaY == 3;
                            zzms zzmsVar3 = this.f44032SAaYbLdH;
                            boolean z12 = zzmsVar3.f44179EcrQTnpuWeU;
                            int i8 = zzmsVar3.f44194oBRSAaY;
                            if (i8 != 4 && (z11 || i8 == 2 || (i8 == 3 && this.f44061oBRSAaYb != 0))) {
                                m40310EcrQTnpuWeUz(jUptimeMillis);
                            }
                            Trace.endSection();
                            z = true;
                            m40260fZsNJMl();
                            return z;
                        }
                        m40310EcrQTnpuWeUz(jUptimeMillis);
                    }
                    z = z2;
                    m40260fZsNJMl();
                    return z;
                case 3:
                    z2 = true;
                    m40287VOXoBRSAa((zzlt) message.obj);
                    z = z2;
                    m40260fZsNJMl();
                    return z;
                case 4:
                    z2 = true;
                    m40326xm((zzav) message.obj);
                    m40280(this.f44035OXoBRSAa.mo40175puWeUzyhK(), true);
                    z = z2;
                    m40260fZsNJMl();
                    return z;
                case 5:
                    z2 = true;
                    this.f44059tfZsNJMlCixm = (zzni) message.obj;
                    z = z2;
                    m40260fZsNJMl();
                    return z;
                case 6:
                    z2 = true;
                    m40277lCixm(false, true);
                    z = z2;
                    m40260fZsNJMl();
                    return z;
                case 7:
                    zzds zzdsVar = (zzds) message.obj;
                    try {
                        m40297ZsNJMlCixm(true, false, true, false);
                        int i9 = 0;
                        while (true) {
                            zzne[] zzneVarArr3 = this.f44063hKqkFVOX;
                            if (i9 >= 2) {
                                this.f44057jtfZsNJMlC.mo32605lCixm(this.f44036YbLdHgwGPDjtfZsN);
                                this.f44058Cixm.m32149RSAaYb();
                                this.f44027RSAaY.mo28933EcrQTnpuWeUzy();
                                m40283lCixm(1);
                                return true;
                            }
                            this.f44042EcrQTnpuWeUz[i9].mo40111zyhKqkFVO();
                            zzneVarArr3[i9].m40480lCixm();
                            i9++;
                        }
                    } finally {
                        this.f44014lCixm.mo34408puWeUzyhK(null);
                        this.f44033ZsNJMlCixm.m40454EcrQTnpuWeUzy();
                        zzdsVar.m34174zyhKqkFVOX();
                    }
                    break;
                case 8:
                    try {
                        zzxi zzxiVar = (zzxi) message.obj;
                        zzmf zzmfVar3 = this.f44055VOXoBRSAaYb;
                        if (zzmfVar3.m40409zyhKqkFVOX(zzxiVar)) {
                            zzmc zzmcVarM40404AaYbLdHgwGPDjtfZ2 = zzmfVar3.m40404AaYbLdHgwGPDjtfZ();
                            if (zzmcVarM40404AaYbLdHgwGPDjtfZ2 == null) {
                                throw null;
                            }
                            if (!zzmcVarM40404AaYbLdHgwGPDjtfZ2.f44096oBRSAaY) {
                                float f = this.f44035OXoBRSAa.mo40175puWeUzyhK().f28482zyhKqkFVOX;
                                zzms zzmsVar4 = this.f44032SAaYbLdH;
                                zzmcVarM40404AaYbLdHgwGPDjtfZ2.m40362puWeUzyhK(f, zzmsVar4.f44187zyhKqkFVOX, zzmsVar4.f44176DjtfZs);
                            }
                            m40281x30d4d93a(zzmcVarM40404AaYbLdHgwGPDjtfZ2.f44095qkFVOXoBRSAaY.f44103zyhKqkFVOX, zzmcVarM40404AaYbLdHgwGPDjtfZ2.m40370zyhKqkFVOX(), zzmcVarM40404AaYbLdHgwGPDjtfZ2.m40369OXoBRSAaYbL());
                            if (zzmcVarM40404AaYbLdHgwGPDjtfZ2 == zzmfVar3.m40398EcrQTnpuWeUz()) {
                                m40334jtfZsNJMlC(zzmcVarM40404AaYbLdHgwGPDjtfZ2.f44095qkFVOXoBRSAaY.f44097EcrQTnpuWeUzy, true);
                                m40263Cixm();
                                zzmcVarM40404AaYbLdHgwGPDjtfZ2.f44090puWeUzyhK = true;
                                zzms zzmsVar5 = this.f44032SAaYbLdH;
                                try {
                                    zzxk zzxkVar2 = zzmsVar5.f44175EcrQTnpuWeUzy;
                                    long j3 = zzmcVarM40404AaYbLdHgwGPDjtfZ2.f44095qkFVOXoBRSAaY.f44097EcrQTnpuWeUzy;
                                    z2 = true;
                                    this.f44032SAaYbLdH = m40317zyhK(zzxkVar2, j3, zzmsVar5.f44185ixm, j3, false, 5);
                                } catch (zzat e) {
                                    e = e;
                                    if (e.f28337EcrQTnpuWeUz == 1) {
                                        i2 = 1000;
                                    } else if (true != e.f28338hKqkFVOX) {
                                        i2 = Sdk.SDKMetric.SDKMetricType.BANNER_AUTO_REDIRECT_NOT_OVERRIDE_URL_VALUE;
                                    } else {
                                        i2 = 3001;
                                    }
                                    m40327qkFVOXoBRSAaY(e, i2);
                                    z = true;
                                } catch (zzhq e2) {
                                    e = e2;
                                    m40327qkFVOXoBRSAaY(e, e.f42737hKqkFVOX);
                                    z = true;
                                } catch (zzjk e3) {
                                    e = e3;
                                    if (e.f43834VOXoBRSAa == 1 && (zzmcVarM40384VOXoBRSAa = this.f44055VOXoBRSAaYb.m40384VOXoBRSAa()) != null && e.f43833lCixm == null) {
                                        e = e.m40184RSAaYb(zzmcVarM40384VOXoBRSAa.f44095qkFVOXoBRSAaY.f44103zyhKqkFVOX);
                                    }
                                    if (e.f43834VOXoBRSAa != 1 || (zzxkVar = e.f43833lCixm) == null) {
                                        zzjkVar = this.f44060oBRSAaYbLdHgwGPD;
                                        if (zzjkVar != null) {
                                            zzjkVar.addSuppressed(e);
                                            e = this.f44060oBRSAaYbLdHgwGPD;
                                        }
                                        if (e.f43834VOXoBRSAa == 1) {
                                            zzmfVar = this.f44055VOXoBRSAaYb;
                                            if (zzmfVar.m40398EcrQTnpuWeUz() != zzmfVar.m40384VOXoBRSAa()) {
                                                while (zzmfVar.m40398EcrQTnpuWeUz() != zzmfVar.m40384VOXoBRSAa()) {
                                                    zzmfVar.m40387zyhKqkFVO();
                                                }
                                                zzmc zzmcVarM40398EcrQTnpuWeUz4 = zzmfVar.m40398EcrQTnpuWeUz();
                                                zzmcVarM40398EcrQTnpuWeUz4.getClass();
                                                m40260fZsNJMl();
                                                zzmd zzmdVar = zzmcVarM40398EcrQTnpuWeUz4.f44095qkFVOXoBRSAaY;
                                                zzxk zzxkVar3 = zzmdVar.f44103zyhKqkFVOX;
                                                long j4 = zzmdVar.f44097EcrQTnpuWeUzy;
                                                this.f44032SAaYbLdH = m40317zyhK(zzxkVar3, j4, zzmdVar.f44098RSAaYb, j4, true, 0);
                                            }
                                        }
                                        if (e.f43837ZsNJMlCixm || !(this.f44060oBRSAaYbLdHgwGPD == null || (i = e.f28405hKqkFVOX) == 5004 || i == 5003)) {
                                            zzeg.m34740jtfZsNJMlC("ExoPlayerImplInternal", "Playback error", e);
                                            z = true;
                                            m40277lCixm(true, false);
                                            this.f44032SAaYbLdH = this.f44032SAaYbLdH.m40451jtfZsNJMlC(e);
                                        } else {
                                            zzeg.m34737RSAaYb("ExoPlayerImplInternal", xBrkh.QXogEb, e);
                                            if (this.f44060oBRSAaYbLdHgwGPD == null) {
                                                this.f44060oBRSAaYbLdHgwGPD = e;
                                            }
                                            zzdz zzdzVar = this.f44014lCixm;
                                            zzdzVar.mo34403lCixm(zzdzVar.mo34410YbLdHgwGPDjtfZsN(25, e));
                                            z = true;
                                        }
                                    } else {
                                        int i10 = e.f43838LdHgwGPDjtfZsNJM;
                                        zzmf zzmfVar4 = this.f44055VOXoBRSAaYb;
                                        if (zzmfVar4.m40385RSAaY() != null && zzmfVar4.m40385RSAaY().f44095qkFVOXoBRSAaY.f44103zyhKqkFVOX.equals(zzxkVar) && this.f44063hKqkFVOX[i10].m40497sNJMlCixm(zzmfVar4.m40385RSAaY())) {
                                            this.f44054bLdHgwGPDjtfZs = true;
                                            m40285zyhKq();
                                            zzmc zzmcVarM40385RSAaY = zzmfVar4.m40385RSAaY();
                                            zzmc zzmcVarM40398EcrQTnpuWeUz5 = zzmfVar4.m40398EcrQTnpuWeUz();
                                            if (zzmfVar4.m40398EcrQTnpuWeUz() != zzmcVarM40385RSAaY) {
                                                while (zzmcVarM40398EcrQTnpuWeUz5 != null && zzmcVarM40398EcrQTnpuWeUz5.m40353EcrQTnpuWeU() != zzmcVarM40385RSAaY) {
                                                    zzmcVarM40398EcrQTnpuWeUz5 = zzmcVarM40398EcrQTnpuWeUz5.m40353EcrQTnpuWeU();
                                                }
                                            }
                                            zzmfVar4.m40378lCixm(zzmcVarM40398EcrQTnpuWeUz5);
                                            if (this.f44032SAaYbLdH.f44194oBRSAaY != 4) {
                                                m40321MlCixm();
                                                this.f44014lCixm.mo34407YbLdHgw(2);
                                            }
                                        } else {
                                            zzjkVar = this.f44060oBRSAaYbLdHgwGPD;
                                            if (zzjkVar != null) {
                                                zzjkVar.addSuppressed(e);
                                                e = this.f44060oBRSAaYbLdHgwGPD;
                                            }
                                            if (e.f43834VOXoBRSAa == 1) {
                                                zzmfVar = this.f44055VOXoBRSAaYb;
                                                if (zzmfVar.m40398EcrQTnpuWeUz() != zzmfVar.m40384VOXoBRSAa()) {
                                                    while (zzmfVar.m40398EcrQTnpuWeUz() != zzmfVar.m40384VOXoBRSAa()) {
                                                        zzmfVar.m40387zyhKqkFVO();
                                                    }
                                                    zzmc zzmcVarM40398EcrQTnpuWeUz6 = zzmfVar.m40398EcrQTnpuWeUz();
                                                    zzmcVarM40398EcrQTnpuWeUz6.getClass();
                                                    m40260fZsNJMl();
                                                    zzmd zzmdVar2 = zzmcVarM40398EcrQTnpuWeUz6.f44095qkFVOXoBRSAaY;
                                                    zzxk zzxkVar4 = zzmdVar2.f44103zyhKqkFVOX;
                                                    long j5 = zzmdVar2.f44097EcrQTnpuWeUzy;
                                                    this.f44032SAaYbLdH = m40317zyhK(zzxkVar4, j5, zzmdVar2.f44098RSAaYb, j5, true, 0);
                                                }
                                            }
                                            if (e.f43837ZsNJMlCixm) {
                                            }
                                            zzeg.m34740jtfZsNJMlC("ExoPlayerImplInternal", "Playback error", e);
                                            z = true;
                                            m40277lCixm(true, false);
                                            this.f44032SAaYbLdH = this.f44032SAaYbLdH.m40451jtfZsNJMlC(e);
                                        }
                                        z = true;
                                    }
                                } catch (zzuf e4) {
                                    e = e4;
                                    m40327qkFVOXoBRSAaY(e, e.f44778hKqkFVOX);
                                    z = true;
                                } catch (zzwk e5) {
                                    e = e5;
                                    m40327qkFVOXoBRSAaY(e, 1002);
                                    z = true;
                                } catch (IOException e6) {
                                    e = e6;
                                    m40327qkFVOXoBRSAaY(e, 2000);
                                    z = true;
                                } catch (RuntimeException e7) {
                                    e = e7;
                                    zzjk zzjkVarM40182ixm = zzjk.m40182ixm(e, ((e instanceof IllegalStateException) || (e instanceof IllegalArgumentException)) ? 1004 : 1000);
                                    zzeg.m34740jtfZsNJMlC("ExoPlayerImplInternal", "Playback error", zzjkVarM40182ixm);
                                    m40277lCixm(true, false);
                                    this.f44032SAaYbLdH = this.f44032SAaYbLdH.m40451jtfZsNJMlC(zzjkVarM40182ixm);
                                    z = true;
                                }
                            } else {
                                z2 = true;
                            }
                            m40321MlCixm();
                            if (e.f28337EcrQTnpuWeUz == 1) {
                                i2 = 1000;
                            } else if (true != e.f28338hKqkFVOX) {
                                i2 = Sdk.SDKMetric.SDKMetricType.BANNER_AUTO_REDIRECT_NOT_OVERRIDE_URL_VALUE;
                            } else {
                                i2 = 3001;
                            }
                            m40327qkFVOXoBRSAaY(e, i2);
                            z = true;
                            m40260fZsNJMl();
                            return z;
                        }
                        z2 = true;
                        zzmc zzmcVarM40383EcrQTnpuWeU = zzmfVar3.m40383EcrQTnpuWeU(zzxiVar);
                        if (zzmcVarM40383EcrQTnpuWeU != null) {
                            zzgtj.m37382lCixm(!zzmcVarM40383EcrQTnpuWeU.f44096oBRSAaY);
                            float f2 = this.f44035OXoBRSAa.mo40175puWeUzyhK().f28482zyhKqkFVOX;
                            zzms zzmsVar6 = this.f44032SAaYbLdH;
                            zzmcVarM40383EcrQTnpuWeU.m40362puWeUzyhK(f2, zzmsVar6.f44187zyhKqkFVOX, zzmsVar6.f44176DjtfZs);
                            if (zzmfVar3.m40408OXoBRSAaYbL(zzxiVar)) {
                                m40311YbLdHgwG();
                            }
                        }
                        z = z2;
                    } catch (zzat e8) {
                        e = e8;
                    } catch (zzhq e9) {
                        e = e9;
                    } catch (zzjk e10) {
                        e = e10;
                    } catch (zzuf e11) {
                        e = e11;
                    } catch (zzwk e12) {
                        e = e12;
                    } catch (IOException e13) {
                        e = e13;
                    } catch (RuntimeException e14) {
                        e = e14;
                    }
                    m40260fZsNJMl();
                    return z;
                case 9:
                    zzxi zzxiVar2 = (zzxi) message.obj;
                    zzmf zzmfVar5 = this.f44055VOXoBRSAaYb;
                    if (zzmfVar5.m40409zyhKqkFVOX(zzxiVar2)) {
                        zzmfVar5.m40392DjtfZsNJMl(this.f44044qkFVOXoB);
                        m40321MlCixm();
                    } else if (zzmfVar5.m40408OXoBRSAaYbL(zzxiVar2)) {
                        m40311YbLdHgwG();
                    }
                    z = true;
                    m40260fZsNJMl();
                    return z;
                case 10:
                    m40333Cixm();
                    z = true;
                    m40260fZsNJMl();
                    return z;
                case 11:
                    int i11 = message.arg1;
                    this.f44062jtfZsNJMl = i11;
                    int iM40403zyhKq = this.f44055VOXoBRSAaYb.m40403zyhKq(this.f44032SAaYbLdH.f44187zyhKqkFVOX, i11);
                    if ((iM40403zyhKq & 1) != 0) {
                        m40328OXoBRSAaYbL(true);
                    } else if ((iM40403zyhKq & 2) != 0) {
                        m40285zyhKq();
                    }
                    m40329JMlC(false);
                    z = true;
                    m40260fZsNJMl();
                    return z;
                case 12:
                    boolean z13 = message.arg1 != 0;
                    this.f44017x30d4d93a = z13;
                    int iM40394RSAaYbLdHgwGP = this.f44055VOXoBRSAaYb.m40394RSAaYbLdHgwGP(this.f44032SAaYbLdH.f44187zyhKqkFVOX, z13);
                    if ((iM40394RSAaYbLdHgwGP & 1) != 0) {
                        m40328OXoBRSAaYbL(true);
                    } else if ((iM40394RSAaYbLdHgwGP & 2) != 0) {
                        m40285zyhKq();
                    }
                    m40329JMlC(false);
                    z = true;
                    m40260fZsNJMl();
                    return z;
                case 13:
                    boolean z14 = message.arg1 != 0;
                    zzds zzdsVar2 = (zzds) message.obj;
                    if (this.f44022AaYbLdH != z14) {
                        this.f44022AaYbLdH = z14;
                        if (!z14) {
                            zzne[] zzneVarArr4 = this.f44063hKqkFVOX;
                            for (int i12 = 0; i12 < 2; i12++) {
                                zzneVarArr4[i12].m40511qkFVOXoBRSAaY();
                            }
                        }
                    }
                    if (zzdsVar2 != null) {
                        zzdsVar2.m34174zyhKqkFVOX();
                    }
                    z = true;
                    m40260fZsNJMl();
                    return z;
                case 14:
                    zzmw zzmwVar = (zzmw) message.obj;
                    if (zzmwVar.m40462jtfZsNJMlC() == this.f44024EcrQTnpuWeU) {
                        m40261xb13f1487(zzmwVar);
                        int i13 = this.f44032SAaYbLdH.f44194oBRSAaY;
                        if (i13 == 3 || i13 == 2) {
                            this.f44014lCixm.mo34407YbLdHgw(2);
                        }
                    } else {
                        this.f44014lCixm.mo34410YbLdHgwGPDjtfZsN(15, zzmwVar).mo34369zyhKqkFVOX();
                    }
                    z = true;
                    m40260fZsNJMl();
                    return z;
                case 15:
                    final zzmw zzmwVar2 = (zzmw) message.obj;
                    Looper looperM40462jtfZsNJMlC = zzmwVar2.m40462jtfZsNJMlC();
                    if (looperM40462jtfZsNJMlC.getThread().isAlive()) {
                        this.f44021OXoBRS.mo33867ixm(looperM40462jtfZsNJMlC, null).mo34401fZsNJMl(new Runnable(this) { // from class: com.google.android.gms.internal.ads.zzlm
                            @Override // java.lang.Runnable
                            public final /* synthetic */ void run() {
                                zzlu.m40270x9b5a29ab(zzmwVar2);
                            }
                        });
                    } else {
                        zzeg.m34738ixm("TAG", "Trying to send message on a dead thread.");
                        zzmwVar2.m40458lCixm(false);
                    }
                    z = true;
                    m40260fZsNJMl();
                    return z;
                case 16:
                    m40280((zzav) message.obj, false);
                    z = true;
                    m40260fZsNJMl();
                    return z;
                case 17:
                    zzlo zzloVar = (zzlo) message.obj;
                    this.f44046zyhK.m40259zyhKqkFVOX(1);
                    if (zzloVar.m40252EcrQTnpuWeUzy() != -1) {
                        this.f44041xm = new zzlt(new zzmy(zzloVar.m40255zyhKqkFVOX(), zzloVar.m40253RSAaYb()), zzloVar.m40252EcrQTnpuWeUzy(), zzloVar.m40254ixm());
                    }
                    m40322ixm(this.f44039sNJMlCixm.m40422DjtfZs(zzloVar.m40255zyhKqkFVOX(), zzloVar.m40253RSAaYb()), false);
                    z = true;
                    m40260fZsNJMl();
                    return z;
                case 18:
                    zzlo zzloVar2 = (zzlo) message.obj;
                    int iM40433ixm = message.arg1;
                    this.f44046zyhK.m40259zyhKqkFVOX(1);
                    zzmr zzmrVar = this.f44039sNJMlCixm;
                    if (iM40433ixm == -1) {
                        iM40433ixm = zzmrVar.m40433ixm();
                    }
                    m40322ixm(zzmrVar.m40431qkFVOXoB(iM40433ixm, zzloVar2.m40255zyhKqkFVOX(), zzloVar2.m40253RSAaYb()), false);
                    z = true;
                    m40260fZsNJMl();
                    return z;
                case 19:
                    zzlp zzlpVar = (zzlp) message.obj;
                    this.f44046zyhK.m40259zyhKqkFVOX(1);
                    zzmr zzmrVar2 = this.f44039sNJMlCixm;
                    int i14 = zzlpVar.f43997zyhKqkFVOX;
                    m40322ixm(zzmrVar2.m40430RSAaYbLdHgwGP(0, 0, 0, null), false);
                    z = true;
                    m40260fZsNJMl();
                    return z;
                case 20:
                    int i15 = message.arg1;
                    int i16 = message.arg2;
                    zzzf zzzfVar = (zzzf) message.obj;
                    this.f44046zyhK.m40259zyhKqkFVOX(1);
                    m40322ixm(this.f44039sNJMlCixm.m40437zyhKq(i15, i16, zzzfVar), false);
                    z = true;
                    m40260fZsNJMl();
                    return z;
                case 21:
                    zzzf zzzfVar2 = (zzzf) message.obj;
                    this.f44046zyhK.m40259zyhKqkFVOX(1);
                    m40322ixm(this.f44039sNJMlCixm.m40425EcrQTnpuWeU(zzzfVar2), false);
                    z = true;
                    m40260fZsNJMl();
                    return z;
                case 22:
                    m40322ixm(this.f44039sNJMlCixm.m40434puWeUzyhK(), true);
                    z = true;
                    m40260fZsNJMl();
                    return z;
                case 23:
                    this.f44010RSAaYbLdHg = message.arg1 != 0;
                    m40271vIEcrQTnpuWeU();
                    if (this.f44030kFVOXoBRSAaY) {
                        zzmf zzmfVar6 = this.f44055VOXoBRSAaYb;
                        if (zzmfVar6.m40384VOXoBRSAa() != zzmfVar6.m40398EcrQTnpuWeUz()) {
                            m40328OXoBRSAaYbL(true);
                            m40329JMlC(false);
                        }
                    }
                    z = true;
                    m40260fZsNJMl();
                    return z;
                case 24:
                default:
                    return false;
                case 25:
                    m40302YbLdHgwGPDjtfZsN();
                    z = true;
                    m40260fZsNJMl();
                    return z;
                case 26:
                    m40302YbLdHgwGPDjtfZsN();
                    z = true;
                    m40260fZsNJMl();
                    return z;
                case 27:
                    int i17 = message.arg1;
                    int i18 = message.arg2;
                    List list = (List) message.obj;
                    this.f44046zyhK.m40259zyhKqkFVOX(1);
                    m40322ixm(this.f44039sNJMlCixm.m40435zyhKqkFVOX(i17, i18, list), false);
                    z = true;
                    m40260fZsNJMl();
                    return z;
                case 28:
                    zzju zzjuVar = (zzju) message.obj;
                    this.f44053Cixm = zzjuVar;
                    this.f44055VOXoBRSAaYb.m40381EcrQTnpuWeU(this.f44032SAaYbLdH.f44187zyhKqkFVOX, zzjuVar);
                    z = true;
                    m40260fZsNJMl();
                    return z;
                case 29:
                    this.f44046zyhK.m40259zyhKqkFVOX(1);
                    m40297ZsNJMlCixm(false, false, false, true);
                    this.f44057jtfZsNJMlC.mo32610zyhKqkFVOX(this.f44036YbLdHgwGPDjtfZsN);
                    m40283lCixm(true != this.f44032SAaYbLdH.f44187zyhKqkFVOX.m30953qkFVOXoBRSAaY() ? 2 : 4);
                    m40268zyhKq();
                    this.f44039sNJMlCixm.m40423RSAaYb(this.f44029zyhKqkFVO.mo28979ixm());
                    this.f44014lCixm.mo34407YbLdHgw(2);
                    z = true;
                    m40260fZsNJMl();
                    return z;
                case 30:
                    Pair pair = (Pair) message.obj;
                    Object obj = pair.first;
                    zzds zzdsVar3 = (zzds) pair.second;
                    zzne[] zzneVarArr5 = this.f44063hKqkFVOX;
                    for (int i19 = 0; i19 < 2; i19++) {
                        zzneVarArr5[i19].m40476fZsNJMl(obj);
                    }
                    int i20 = this.f44032SAaYbLdH.f44194oBRSAaY;
                    if (i20 == 3 || i20 == 2) {
                        this.f44014lCixm.mo34407YbLdHgw(2);
                    }
                    if (zzdsVar3 != null) {
                        zzdsVar3.m34174zyhKqkFVOX();
                    }
                    z = true;
                    m40260fZsNJMl();
                    return z;
                case 31:
                    zzd zzdVar2 = (zzd) message.obj;
                    int i21 = message.arg1;
                    this.f44027RSAaY.mo28934RSAaYb(zzdVar2);
                    zzcd zzcdVar = this.f44058Cixm;
                    if (i21 != 0) {
                        zzdVar = zzdVar2;
                    }
                    zzcdVar.m32148EcrQTnpuWeUzy(zzdVar);
                    m40268zyhKq();
                    z = true;
                    m40260fZsNJMl();
                    return z;
                case 32:
                    m40318YbLdHgwGPDjtfZsN(((Float) message.obj).floatValue());
                    z = true;
                    m40260fZsNJMl();
                    return z;
                case 33:
                    int i22 = message.arg1;
                    zzms zzmsVar7 = this.f44032SAaYbLdH;
                    m40332zyhKqkFVOX(zzmsVar7.f44176DjtfZs, i22, zzmsVar7.f44189zyhKq, zzmsVar7.f44183qkFVOXoB);
                    z = true;
                    m40260fZsNJMl();
                    return z;
                case 34:
                    m40318YbLdHgwGPDjtfZsN(this.f44019LdHgwGPDj);
                    z = true;
                    m40260fZsNJMl();
                    return z;
                case 35:
                    zzadr zzadrVar = (zzadr) message.obj;
                    zzne[] zzneVarArr6 = this.f44063hKqkFVOX;
                    for (int i23 = 0; i23 < 2; i23++) {
                        zzneVarArr6[i23].m40505YbLdHgwGPDjtfZsN(zzadrVar);
                    }
                    z = true;
                    m40260fZsNJMl();
                    return z;
                case 36:
                    boolean zBooleanValue = ((Boolean) message.obj).booleanValue();
                    if (!zBooleanValue) {
                        if (this.f44037Cixm != null && this.f44016 && !this.f44014lCixm.mo34398EcrQTnpuWeUzy(37)) {
                            this.f44049MlCixm++;
                        }
                        final int i24 = this.f44049MlCixm;
                        if (i24 > 0) {
                            this.f44034x6428a58a.mo34401fZsNJMl(new Runnable() { // from class: com.google.android.gms.internal.ads.zzll
                                @Override // java.lang.Runnable
                                public final /* synthetic */ void run() {
                                    this.f43990hKqkFVOX.m40290puWeUzyh(i24);
                                }
                            });
                        }
                        this.f44049MlCixm = 0;
                        this.f44016 = false;
                        this.f44014lCixm.mo34402OXoBRS(37);
                        zzlt zzltVar = this.f44037Cixm;
                        if (zzltVar != null) {
                            m40287VOXoBRSAa(zzltVar);
                            this.f44037Cixm = null;
                            this.f44016 = false;
                        }
                    }
                    this.f44008vIEcrQTnpuWeU = zBooleanValue;
                    m40265zyhKqkFVO();
                    z = true;
                    m40260fZsNJMl();
                    return z;
                case 37:
                    this.f44016 = false;
                    zzlt zzltVar2 = this.f44037Cixm;
                    if (zzltVar2 != null) {
                        m40287VOXoBRSAa(zzltVar2);
                        this.f44037Cixm = null;
                    }
                    z = true;
                    m40260fZsNJMl();
                    return z;
                case 38:
                    this.f44043YbLdHgwG = (zznh) message.obj;
                    m40265zyhKqkFVO();
                    z = true;
                    m40260fZsNJMl();
                    return z;
            }
        } catch (zzat e15) {
            e = e15;
        } catch (zzhq e16) {
            e = e16;
        } catch (zzjk e17) {
            e = e17;
        } catch (zzuf e18) {
            e = e18;
        } catch (zzwk e19) {
            e = e19;
        } catch (IOException e20) {
            e = e20;
        } catch (RuntimeException e21) {
            e = e21;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcc
    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
    public final void mo32125EcrQTnpuWeUzy(int i) {
        this.f44014lCixm.mo34400RSAaYb(33, i, 0).mo34369zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public final void m40271vIEcrQTnpuWeU() {
        zzmc zzmcVarM40398EcrQTnpuWeUz = this.f44055VOXoBRSAaYb.m40398EcrQTnpuWeUz();
        boolean z = false;
        if (zzmcVarM40398EcrQTnpuWeUz != null && zzmcVarM40398EcrQTnpuWeUz.f44095qkFVOXoBRSAaY.f44099fZsNJMl && this.f44010RSAaYbLdHg) {
            z = true;
        }
        this.f44030kFVOXoBRSAaY = z;
    }

    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ, reason: contains not printable characters */
    public final boolean m40272yhKqkFVOX() {
        if (this.f44020Cixm || !this.f44024EcrQTnpuWeU.getThread().isAlive()) {
            return true;
        }
        this.f44020Cixm = true;
        zzds zzdsVar = new zzds(this.f44021OXoBRS);
        this.f44014lCixm.mo34410YbLdHgwGPDjtfZsN(7, zzdsVar).mo34369zyhKqkFVOX();
        return zzdsVar.m34176oBRSAaY(this.f44023zyhKq);
    }

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public final void m40273RSAaYbLdHg(boolean[] zArr, long j) throws zzjk {
        zzne[] zzneVarArr;
        long j2;
        zzmc zzmcVarM40384VOXoBRSAa = this.f44055VOXoBRSAaYb.m40384VOXoBRSAa();
        zzabi zzabiVarM40369OXoBRSAaYbL = zzmcVarM40384VOXoBRSAa.m40369OXoBRSAaYbL();
        int i = 0;
        while (true) {
            zzneVarArr = this.f44063hKqkFVOX;
            if (i >= 2) {
                break;
            }
            if (!zzabiVarM40369OXoBRSAaYbL.m28963zyhKqkFVOX(i)) {
                zzneVarArr[i].m40511qkFVOXoBRSAaY();
            }
            i++;
        }
        int i2 = 0;
        while (i2 < 2) {
            if (!zzabiVarM40369OXoBRSAaYbL.m28963zyhKqkFVOX(i2) || zzneVarArr[i2].m40515VOXoBRSAaYb(zzmcVarM40384VOXoBRSAa)) {
                j2 = j;
            } else {
                j2 = j;
                m40293kFVOXoBRSAaY(zzmcVarM40384VOXoBRSAa, i2, zArr[i2], j2);
            }
            i2++;
            j = j2;
        }
    }

    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters */
    public final void m40274yhKqkFVOXoB(float f) {
        this.f44014lCixm.mo34410YbLdHgwGPDjtfZsN(32, Float.valueOf(f)).mo34369zyhKqkFVOX();
    }

    @Override // com.google.android.gms.internal.ads.zzabg
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public final void mo28958DjtfZs() {
        this.f44014lCixm.mo34407YbLdHgw(10);
    }

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public final long m40275hKqkFVOXoB(long j) {
        zzmc zzmcVarM40404AaYbLdHgwGPDjtfZ = this.f44055VOXoBRSAaYb.m40404AaYbLdHgwGPDjtfZ();
        if (zzmcVarM40404AaYbLdHgwGPDjtfZ == null) {
            return 0L;
        }
        return Math.max(0L, j - (this.f44044qkFVOXoB - zzmcVarM40404AaYbLdHgwGPDjtfZ.m40363zyhKqkFVOX()));
    }

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public final void m40276fZsNJMlCixm(zzbf zzbfVar, int i, long j) {
        this.f44014lCixm.mo34410YbLdHgwGPDjtfZsN(3, new zzlt(zzbfVar, i, j)).mo34369zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final void m40277lCixm(boolean z, boolean z2) {
        m40297ZsNJMlCixm(z || !this.f44022AaYbLdH, false, true, false);
        this.f44046zyhK.m40259zyhKqkFVOX(z2 ? 1 : 0);
        this.f44057jtfZsNJMlC.mo32604fZsNJMl(this.f44036YbLdHgwGPDjtfZsN);
        this.f44058Cixm.m32150ixm(this.f44032SAaYbLdH.f44176DjtfZs, 1);
        m40283lCixm(1);
    }

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public final long m40278EcrQTnpuW() {
        return m40275hKqkFVOXoB(this.f44032SAaYbLdH.f44193zyhKqkFVOX);
    }

    @Override // com.google.android.gms.internal.ads.zzxh
    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void mo40279RSAaYb(zzxi zzxiVar) {
        this.f44014lCixm.mo34410YbLdHgwGPDjtfZsN(8, zzxiVar).mo34369zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public final void m40280(zzav zzavVar, boolean z) {
        m40304Cixm(zzavVar, zzavVar.f28482zyhKqkFVOX, true, z);
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public final void m40281x30d4d93a(zzxk zzxkVar, zzzn zzznVar, zzabi zzabiVar) {
        long jM40363zyhKqkFVOX;
        long jM40363zyhKqkFVOX2;
        zzmf zzmfVar = this.f44055VOXoBRSAaYb;
        zzmc zzmcVarM40404AaYbLdHgwGPDjtfZ = zzmfVar.m40404AaYbLdHgwGPDjtfZ();
        zzmcVarM40404AaYbLdHgwGPDjtfZ.getClass();
        if (zzmcVarM40404AaYbLdHgwGPDjtfZ == zzmfVar.m40398EcrQTnpuWeUz()) {
            jM40363zyhKqkFVOX = this.f44044qkFVOXoB;
            jM40363zyhKqkFVOX2 = zzmcVarM40404AaYbLdHgwGPDjtfZ.m40363zyhKqkFVOX();
        } else {
            jM40363zyhKqkFVOX = this.f44044qkFVOXoB - zzmcVarM40404AaYbLdHgwGPDjtfZ.m40363zyhKqkFVOX();
            jM40363zyhKqkFVOX2 = zzmcVarM40404AaYbLdHgwGPDjtfZ.f44095qkFVOXoBRSAaY.f44097EcrQTnpuWeUzy;
        }
        this.f44057jtfZsNJMlC.mo32603RSAaYb(new zzlx(this.f44036YbLdHgwGPDjtfZsN, this.f44032SAaYbLdH.f44187zyhKqkFVOX, zzxkVar, jM40363zyhKqkFVOX - jM40363zyhKqkFVOX2, m40275hKqkFVOXoB(zzmcVarM40404AaYbLdHgwGPDjtfZ.m40366jtfZsNJMlC()), this.f44035OXoBRSAa.mo40175puWeUzyhK().f28482zyhKqkFVOX, this.f44032SAaYbLdH.f44176DjtfZs, this.f44052JMlC, m40340hKqkFVOX(this.f44032SAaYbLdH.f44187zyhKqkFVOX, zzmcVarM40404AaYbLdHgwGPDjtfZ.f44095qkFVOXoBRSAaY.f44103zyhKqkFVOX) ? this.f44051HgwGPDjtfZsNJMl.m40155oBRSAaY() : -9223372036854775807L, this.f44015EcrQTnpuW), zzznVar, zzabiVar.f26287ixm);
    }

    @Override // com.google.android.gms.internal.ads.zzmq
    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final void mo40282EcrQTnpuWeU() {
        zzdz zzdzVar = this.f44014lCixm;
        zzdzVar.mo34402OXoBRS(2);
        zzdzVar.mo34407YbLdHgw(22);
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m40283lCixm(int i) {
        zzms zzmsVar = this.f44032SAaYbLdH;
        if (zzmsVar.f44194oBRSAaY != i) {
            if (i != 2) {
                this.f44011yhKqkFVOXoB = -9223372036854775807L;
            }
            this.f44032SAaYbLdH = zzmsVar.m40453oBRSAaY(i);
        }
    }

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public final boolean m40284AaYbLdH() {
        zzms zzmsVar = this.f44032SAaYbLdH;
        return zzmsVar.f44176DjtfZs && zzmsVar.f44189zyhKq == 0;
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public final void m40285zyhKq() {
        if (this.f44050ixm && m40292XoBRSAaYbLdHgw()) {
            zzne[] zzneVarArr = this.f44063hKqkFVOX;
            for (int i = 0; i < 2; i++) {
                zzne zzneVar = zzneVarArr[i];
                int iM40517jtfZsNJMlC = zzneVar.m40517jtfZsNJMlC();
                zzneVar.m40500ixm(this.f44035OXoBRSAa);
                this.f44061oBRSAaYb -= iM40517jtfZsNJMlC - zzneVar.m40517jtfZsNJMlC();
            }
            this.f44009yhKqkFVOX = -9223372036854775807L;
        }
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final Pair m40286EcrQTnpuWeU(zzbf zzbfVar) {
        long j = 0;
        if (zzbfVar.m30953qkFVOXoBRSAaY()) {
            return Pair.create(zzms.m40444EcrQTnpuWeUzy(), 0L);
        }
        int iMo30951YbLdHgwGPDjtfZsN = zzbfVar.mo30951YbLdHgwGPDjtfZsN(this.f44017x30d4d93a);
        zzbe zzbeVar = this.f44040Cixm;
        zzbd zzbdVar = this.f44028XoBRSAaYbLdHgw;
        Pair pairM30949qkFVOXoB = zzbfVar.m30949qkFVOXoB(zzbeVar, zzbdVar, iMo30951YbLdHgwGPDjtfZsN, -9223372036854775807L);
        zzxk zzxkVarM40393OXoBRSAa = this.f44055VOXoBRSAaYb.m40393OXoBRSAa(zzbfVar, pairM30949qkFVOXoB.first, 0L);
        long jLongValue = ((Long) pairM30949qkFVOXoB.second).longValue();
        if (zzxkVarM40393OXoBRSAa.m41252EcrQTnpuWeUzy()) {
            zzbfVar.mo30948RSAaYbLdHgwGP(zzxkVarM40393OXoBRSAa.f45073zyhKqkFVOX, zzbdVar);
            if (zzxkVarM40393OXoBRSAa.f45072ixm == zzbdVar.m30807RSAaYb(zzxkVarM40393OXoBRSAa.f45070EcrQTnpuWeUzy)) {
                zzbdVar.m30808fZsNJMl();
            }
        } else {
            j = jLongValue;
        }
        return Pair.create(zzxkVarM40393OXoBRSAa, Long.valueOf(j));
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final void m40287VOXoBRSAa(zzlt zzltVar) throws Throwable {
        long jLongValue;
        zzxk zzxkVarM40393OXoBRSAa;
        boolean z;
        boolean z2;
        long j;
        long j2;
        long j3;
        long j4;
        long jMo41218zyhKqkFVOX;
        zzms zzmsVar;
        int i;
        if (this.f44016) {
            if (this.f44037Cixm != null) {
                this.f44049MlCixm++;
                this.f44046zyhK.m40259zyhKqkFVOX(1);
            }
            this.f44037Cixm = zzltVar;
            return;
        }
        this.f44046zyhK.m40259zyhKqkFVOX(1);
        zzbf zzbfVar = this.f44032SAaYbLdH.f44187zyhKqkFVOX;
        int i2 = this.f44062jtfZsNJMl;
        boolean z3 = this.f44017x30d4d93a;
        zzbe zzbeVar = this.f44040Cixm;
        zzbd zzbdVar = this.f44028XoBRSAaYbLdHgw;
        Pair pairM40264OXoBRS = m40264OXoBRS(zzbfVar, zzltVar, true, i2, z3, zzbeVar, zzbdVar);
        long jMax = -9223372036854775807L;
        if (pairM40264OXoBRS == null) {
            Pair pairM40286EcrQTnpuWeU = m40286EcrQTnpuWeU(this.f44032SAaYbLdH.f44187zyhKqkFVOX);
            zzxk zzxkVar = (zzxk) pairM40286EcrQTnpuWeU.first;
            jLongValue = ((Long) pairM40286EcrQTnpuWeU.second).longValue();
            z = !this.f44032SAaYbLdH.f44187zyhKqkFVOX.m30953qkFVOXoBRSAaY();
            zzxkVarM40393OXoBRSAa = zzxkVar;
            jMax = -9223372036854775807L;
        } else {
            Object obj = pairM40264OXoBRS.first;
            jLongValue = ((Long) pairM40264OXoBRS.second).longValue();
            long j5 = zzltVar.f44005ixm;
            if (j5 != -9223372036854775807L) {
                jMax = jLongValue;
            }
            zzxkVarM40393OXoBRSAa = this.f44055VOXoBRSAaYb.m40393OXoBRSAa(this.f44032SAaYbLdH.f44187zyhKqkFVOX, obj, jLongValue);
            if (zzxkVarM40393OXoBRSAa.m41252EcrQTnpuWeUzy()) {
                this.f44032SAaYbLdH.f44187zyhKqkFVOX.mo30948RSAaYbLdHgwGP(zzxkVarM40393OXoBRSAa.f45073zyhKqkFVOX, zzbdVar);
                int i3 = zzxkVarM40393OXoBRSAa.f45070EcrQTnpuWeUzy;
                if (zzbdVar.m30807RSAaYb(i3) == zzxkVarM40393OXoBRSAa.f45072ixm) {
                    zzbdVar.m30808fZsNJMl();
                }
                long j6 = zzbdVar.f29113qkFVOXoBRSAaY.m32039zyhKqkFVOX(i3).f26169zyhKqkFVOX;
                jMax = Math.max(jMax, 0L);
                jLongValue = 0;
            } else if (j5 != -9223372036854775807L) {
                z = false;
            }
            z = true;
        }
        try {
            if (this.f44032SAaYbLdH.f44187zyhKqkFVOX.m30953qkFVOXoBRSAaY()) {
                this.f44041xm = zzltVar;
            } else if (pairM40264OXoBRS == null) {
                if (this.f44032SAaYbLdH.f44194oBRSAaY != 1) {
                    m40283lCixm(4);
                }
                m40297ZsNJMlCixm(false, true, false, true);
            } else {
                if (zzxkVarM40393OXoBRSAa.equals(this.f44032SAaYbLdH.f44175EcrQTnpuWeUzy)) {
                    zzmc zzmcVarM40398EcrQTnpuWeUz = this.f44055VOXoBRSAaYb.m40398EcrQTnpuWeUz();
                    if (zzmcVarM40398EcrQTnpuWeUz == null || !zzmcVarM40398EcrQTnpuWeUz.f44096oBRSAaY || jLongValue == 0) {
                        jMo41218zyhKqkFVOX = jLongValue;
                    } else {
                        zzxi zzxiVar = zzmcVarM40398EcrQTnpuWeUz.f44091zyhKqkFVOX;
                        long j7 = zzbeVar.f29147DjtfZs;
                        if (this.f44008vIEcrQTnpuWeU && j7 != jMax) {
                            Double d = this.f44043YbLdHgwG.f44227EcrQTnpuWeUzy;
                        }
                        jMo41218zyhKqkFVOX = zzxiVar.mo41218zyhKqkFVOX(jLongValue, this.f44059tfZsNJMlCixm);
                    }
                    long j8 = jMo41218zyhKqkFVOX;
                    if (zzfl.m35696sNJMlCixm(jMo41218zyhKqkFVOX) == zzfl.m35696sNJMlCixm(this.f44032SAaYbLdH.f44181DjtfZsNJMl) && ((i = (zzmsVar = this.f44032SAaYbLdH).f44194oBRSAaY) == 2 || i == 3)) {
                        jLongValue = zzmsVar.f44181DjtfZsNJMl;
                    } else {
                        j2 = j8;
                    }
                } else {
                    j2 = jLongValue;
                }
                if (this.f44008vIEcrQTnpuWeU) {
                    zzne[] zzneVarArr = this.f44063hKqkFVOX;
                    for (int i4 = 0; i4 < 2; i4++) {
                        zzne zzneVar = zzneVarArr[i4];
                        if (zzneVar.m40496qkFVOXoB() && zzneVar.m40487zyhKqkFVO() == 2) {
                            this.f44016 = true;
                            break;
                        }
                    }
                }
                long jM40291RSAaY = m40291RSAaY(zzxkVarM40393OXoBRSAa, j2, this.f44032SAaYbLdH.f44194oBRSAaY == 4);
                z2 = (jLongValue != jM40291RSAaY) | z;
                try {
                    zzms zzmsVar2 = this.f44032SAaYbLdH;
                    zzxk zzxkVar2 = zzxkVarM40393OXoBRSAa;
                    try {
                        zzbf zzbfVar2 = zzmsVar2.f44187zyhKqkFVOX;
                        long j9 = jMax;
                        try {
                            m40335Cixm(zzbfVar2, zzxkVar2, zzbfVar2, zzmsVar2.f44175EcrQTnpuWeUzy, j9, true);
                            zzxkVarM40393OXoBRSAa = zzxkVar2;
                            j3 = j9;
                            j4 = jM40291RSAaY;
                            this.f44032SAaYbLdH = m40317zyhK(zzxkVarM40393OXoBRSAa, j4, j3, j4, z2, 2);
                        } catch (Throwable th) {
                            th = th;
                            zzxkVarM40393OXoBRSAa = zzxkVar2;
                            jMax = j9;
                            j = jM40291RSAaY;
                            this.f44032SAaYbLdH = m40317zyhK(zzxkVarM40393OXoBRSAa, j, jMax, j, z2, 2);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        zzxkVarM40393OXoBRSAa = zzxkVar2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
            z2 = z;
            j3 = jMax;
            j4 = jLongValue;
            this.f44032SAaYbLdH = m40317zyhK(zzxkVarM40393OXoBRSAa, j4, j3, j4, z2, 2);
        } catch (Throwable th4) {
            th = th4;
            z2 = z;
            j = jLongValue;
        }
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public final long m40289LdHgwGPDjtfZ(zzmc zzmcVar) {
        if (zzmcVar == null) {
            return 0L;
        }
        long jM40363zyhKqkFVOX = zzmcVar.m40363zyhKqkFVOX();
        if (zzmcVar.f44096oBRSAaY) {
            int i = 0;
            while (true) {
                zzne[] zzneVarArr = this.f44063hKqkFVOX;
                if (i >= 2) {
                    break;
                }
                if (zzneVarArr[i].m40515VOXoBRSAaYb(zzmcVar)) {
                    long jM40474lCixm = zzneVarArr[i].m40474lCixm(zzmcVar);
                    if (jM40474lCixm == Long.MIN_VALUE) {
                        return Long.MIN_VALUE;
                    }
                    jM40363zyhKqkFVOX = Math.max(jM40474lCixm, jM40363zyhKqkFVOX);
                }
                i++;
            }
        }
        return jM40363zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: ᠵÌ㯅p㿌u㴊W㠌õᓉeᗚUᕛÈᴠÉ㟎Ú㬚z㔿ûᇒyᏑÅឰÃᨧÄᨀï㑹Ýᤙh, reason: contains not printable characters */
    public final /* synthetic */ void m40290puWeUzyh(int i) {
        this.f44056Cixm.mo40541Cixm(i);
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final long m40291RSAaY(zzxk zzxkVar, long j, boolean z) {
        zzmf zzmfVar = this.f44055VOXoBRSAaYb;
        return m40320LdHgwGPDjtfZsNJM(zzxkVar, j, zzmfVar.m40398EcrQTnpuWeUz() != zzmfVar.m40384VOXoBRSAa(), z);
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final boolean m40292XoBRSAaYbLdHgw() {
        if (!this.f44050ixm) {
            return false;
        }
        zzne[] zzneVarArr = this.f44063hKqkFVOX;
        for (int i = 0; i < 2; i++) {
            if (zzneVarArr[i].m40506LdHgwGPDjtfZsNJM()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public final void m40293kFVOXoBRSAaY(zzmc zzmcVar, int i, boolean z, long j) throws zzjk {
        zzne zzneVar = this.f44063hKqkFVOX[i];
        if (zzneVar.m40496qkFVOXoB()) {
            return;
        }
        boolean z2 = zzmcVar == this.f44055VOXoBRSAaYb.m40398EcrQTnpuWeUz();
        zzabi zzabiVarM40369OXoBRSAaYbL = zzmcVar.m40369OXoBRSAaYbL();
        zznd zzndVar = zzabiVarM40369OXoBRSAaYbL.f26285EcrQTnpuWeUzy[i];
        zzaba zzabaVar = zzabiVarM40369OXoBRSAaYbL.f26287ixm[i];
        boolean z3 = m40284AaYbLdH() && this.f44032SAaYbLdH.f44194oBRSAaY == 3;
        boolean z4 = !z && z3;
        this.f44061oBRSAaYb++;
        zzneVar.m40484LdHgwGPDjtfZ(zzndVar, zzabaVar, zzmcVar.f44089ixm[i], this.f44044qkFVOXoB, z4, z2, j, zzmcVar.m40363zyhKqkFVOX(), zzmcVar.f44095qkFVOXoBRSAaY.f44103zyhKqkFVOX, this.f44035OXoBRSAa);
        zzneVar.m40519tfZsNJMlCixm(11, new zzli(this), zzmcVar);
        if (z3 && z2) {
            zzneVar.m40507ixm();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:62:0x00a9, code lost:
    
        r13 = null;
     */
    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m40294lCixm() {
        zzlq zzlqVar;
        zzmf zzmfVar = this.f44055VOXoBRSAaYb;
        zzmc zzmcVarM40398EcrQTnpuWeUz = zzmfVar.m40398EcrQTnpuWeUz();
        if (zzmcVarM40398EcrQTnpuWeUz == null) {
            return;
        }
        long jMo41215jtfZsNJMlC = zzmcVarM40398EcrQTnpuWeUz.f44096oBRSAaY ? zzmcVarM40398EcrQTnpuWeUz.f44091zyhKqkFVOX.mo41215jtfZsNJMlC() : -9223372036854775807L;
        if (jMo41215jtfZsNJMlC != -9223372036854775807L) {
            if (!zzmcVarM40398EcrQTnpuWeUz.m40351RSAaYb()) {
                zzmfVar.m40378lCixm(zzmcVarM40398EcrQTnpuWeUz);
                m40329JMlC(false);
                m40321MlCixm();
            }
            m40334jtfZsNJMlC(jMo41215jtfZsNJMlC, true);
            if (jMo41215jtfZsNJMlC != this.f44032SAaYbLdH.f44181DjtfZsNJMl) {
                zzms zzmsVar = this.f44032SAaYbLdH;
                long j = jMo41215jtfZsNJMlC;
                this.f44032SAaYbLdH = m40317zyhK(zzmsVar.f44175EcrQTnpuWeUzy, j, zzmsVar.f44185ixm, j, true, 5);
            }
        } else {
            zzji zzjiVar = this.f44035OXoBRSAa;
            long jM40173lCixm = zzjiVar.m40173lCixm(zzmcVarM40398EcrQTnpuWeUz != zzmfVar.m40384VOXoBRSAa());
            this.f44044qkFVOXoB = jM40173lCixm;
            long jM40363zyhKqkFVOX = jM40173lCixm - zzmcVarM40398EcrQTnpuWeUz.m40363zyhKqkFVOX();
            long j2 = this.f44032SAaYbLdH.f44181DjtfZsNJMl;
            ArrayList arrayList = this.f44045YbLdHgw;
            if (!arrayList.isEmpty() && !this.f44032SAaYbLdH.f44175EcrQTnpuWeUzy.m41252EcrQTnpuWeUzy()) {
                if (this.f44038HgwGPDjtf) {
                    j2--;
                    this.f44038HgwGPDjtf = false;
                }
                zzms zzmsVar2 = this.f44032SAaYbLdH;
                int iMo30793oBRSAaY = zzmsVar2.f44187zyhKqkFVOX.mo30793oBRSAaY(zzmsVar2.f44175EcrQTnpuWeUzy.f45073zyhKqkFVOX);
                int iMin = Math.min(this.f44047sNJMlC, arrayList.size());
                if (iMin > 0) {
                    zzlqVar = (zzlq) arrayList.get(iMin - 1);
                    while (zzlqVar != null && (iMo30793oBRSAaY < 0 || (iMo30793oBRSAaY == 0 && j2 < 0))) {
                        int i = iMin - 1;
                        if (i > 0) {
                            zzlqVar = (zzlq) arrayList.get(iMin - 2);
                            iMin = i;
                        } else {
                            iMin = i;
                            zzlqVar = null;
                        }
                    }
                    if (iMin < arrayList.size()) {
                    }
                    this.f44047sNJMlC = iMin;
                } else {
                    zzlqVar = null;
                }
            }
            if (zzjiVar.mo40178jtfZsNJMlC()) {
                boolean z = !this.f44046zyhK.f44000RSAaYb;
                zzms zzmsVar3 = this.f44032SAaYbLdH;
                this.f44032SAaYbLdH = m40317zyhK(zzmsVar3.f44175EcrQTnpuWeUzy, jM40363zyhKqkFVOX, zzmsVar3.f44185ixm, jM40363zyhKqkFVOX, z, 6);
            } else {
                zzms zzmsVar4 = this.f44032SAaYbLdH;
                zzmsVar4.f44181DjtfZsNJMl = jM40363zyhKqkFVOX;
                zzmsVar4.f44184ixm = SystemClock.elapsedRealtime();
            }
        }
        this.f44032SAaYbLdH.f44193zyhKqkFVOX = zzmfVar.m40404AaYbLdHgwGPDjtfZ().m40366jtfZsNJMlC();
        this.f44032SAaYbLdH.f44192OXoBRSAaYbL = m40278EcrQTnpuW();
        zzms zzmsVar5 = this.f44032SAaYbLdH;
        if (zzmsVar5.f44176DjtfZs && zzmsVar5.f44194oBRSAaY == 3 && m40340hKqkFVOX(zzmsVar5.f44187zyhKqkFVOX, zzmsVar5.f44175EcrQTnpuWeUzy)) {
            zzms zzmsVar6 = this.f44032SAaYbLdH;
            if (zzmsVar6.f44182RSAaYbLdHgwGP.f28482zyhKqkFVOX == 1.0f) {
                float fM40151RSAaYb = this.f44051HgwGPDjtfZsNJMl.m40151RSAaYb(m40324AaYbLdHgwGPDjtfZ(zzmsVar6.f44187zyhKqkFVOX, zzmsVar6.f44175EcrQTnpuWeUzy.f45073zyhKqkFVOX, zzmsVar6.f44181DjtfZsNJMl), this.f44032SAaYbLdH.f44192OXoBRSAaYbL);
                zzji zzjiVar2 = this.f44035OXoBRSAa;
                if (zzjiVar2.mo40175puWeUzyhK().f28482zyhKqkFVOX != fM40151RSAaYb) {
                    m40326xm(new zzav(fM40151RSAaYb, this.f44032SAaYbLdH.f44182RSAaYbLdHgwGP.f28480EcrQTnpuWeUzy));
                    m40304Cixm(this.f44032SAaYbLdH.f44182RSAaYbLdHgwGP, zzjiVar2.mo40175puWeUzyhK().f28482zyhKqkFVOX, false, false);
                }
            }
        }
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final boolean m40288fZsNJMlCix() {
        if (!this.f44008vIEcrQTnpuWeU) {
            return false;
        }
        boolean z = this.f44043YbLdHgwG.f44232jtfZsNJMlC;
        return true;
    }

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public final void m40296SAaYbLdH() {
        zzmc zzmcVarM40404AaYbLdHgwGPDjtfZ = this.f44055VOXoBRSAaYb.m40404AaYbLdHgwGPDjtfZ();
        boolean z = true;
        if (!this.f44012hKqkFVOXoB && (zzmcVarM40404AaYbLdHgwGPDjtfZ == null || !zzmcVarM40404AaYbLdHgwGPDjtfZ.f44091zyhKqkFVOX.mo41214zyhKq())) {
            z = false;
        }
        zzms zzmsVar = this.f44032SAaYbLdH;
        if (z != zzmsVar.f44191qkFVOXoBRSAaY) {
            this.f44032SAaYbLdH = zzmsVar.m40452qkFVOXoBRSAaY(z);
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x009d A[PHI: r2 r7 r9
  0x009d: PHI (r2v2 com.google.android.gms.internal.ads.zzxk) = (r2v1 com.google.android.gms.internal.ads.zzxk), (r2v11 com.google.android.gms.internal.ads.zzxk) binds: [B:28:0x0073, B:30:0x0098] A[DONT_GENERATE, DONT_INLINE]
  0x009d: PHI (r7v3 long) = (r7v2 long), (r7v11 long) binds: [B:28:0x0073, B:30:0x0098] A[DONT_GENERATE, DONT_INLINE]
  0x009d: PHI (r9v2 long) = (r9v1 long), (r9v7 long) binds: [B:28:0x0073, B:30:0x0098] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:42:0x00e1 A[PHI: r3
  0x00e1: PHI (r3v3 com.google.android.gms.internal.ads.zzbf) = 
  (r3v2 com.google.android.gms.internal.ads.zzbf)
  (r3v2 com.google.android.gms.internal.ads.zzbf)
  (r3v12 com.google.android.gms.internal.ads.zzbf)
  (r3v12 com.google.android.gms.internal.ads.zzbf)
 binds: [B:34:0x00aa, B:36:0x00ae, B:38:0x00bf, B:40:0x00d5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final void m40297ZsNJMlCixm(boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5;
        zzxk zzxkVar;
        zzbf zzbfVar;
        this.f44014lCixm.mo34402OXoBRS(2);
        this.f44016 = false;
        if (this.f44037Cixm != null) {
            this.f44046zyhK.m40259zyhKqkFVOX(1);
            this.f44037Cixm = null;
        }
        this.f44060oBRSAaYbLdHgwGPD = null;
        m40313YbLdHgw(false, true);
        this.f44035OXoBRSAa.m40171EcrQTnpuWeUzy();
        this.f44044qkFVOXoB = 1000000000000L;
        try {
            m40267sNJMlCixm();
        } catch (zzjk | RuntimeException e) {
            zzeg.m34740jtfZsNJMlC("ExoPlayerImplInternal", "Disable failed.", e);
        }
        if (z) {
            zzne[] zzneVarArr = this.f44063hKqkFVOX;
            for (int i = 0; i < 2; i++) {
                try {
                    zzneVarArr[i].m40511qkFVOXoBRSAaY();
                } catch (RuntimeException e2) {
                    zzeg.m34740jtfZsNJMlC("ExoPlayerImplInternal", "Reset failed.", e2);
                }
            }
        }
        this.f44061oBRSAaYb = 0;
        zzms zzmsVar = this.f44032SAaYbLdH;
        zzxk zzxkVar2 = zzmsVar.f44175EcrQTnpuWeUzy;
        long jLongValue = zzmsVar.f44181DjtfZsNJMl;
        long j = (this.f44032SAaYbLdH.f44175EcrQTnpuWeUzy.m41252EcrQTnpuWeUzy() || m40266OXoBRSAa(this.f44032SAaYbLdH, this.f44028XoBRSAaYbLdHgw)) ? this.f44032SAaYbLdH.f44185ixm : this.f44032SAaYbLdH.f44181DjtfZsNJMl;
        if (z2) {
            this.f44041xm = null;
            Pair pairM40286EcrQTnpuWeU = m40286EcrQTnpuWeU(this.f44032SAaYbLdH.f44187zyhKqkFVOX);
            zzxkVar2 = (zzxk) pairM40286EcrQTnpuWeU.first;
            jLongValue = ((Long) pairM40286EcrQTnpuWeU.second).longValue();
            j = -9223372036854775807L;
            z5 = zzxkVar2.equals(this.f44032SAaYbLdH.f44175EcrQTnpuWeUzy) ? false : true;
        }
        long j2 = jLongValue;
        long j3 = j;
        zzmf zzmfVar = this.f44055VOXoBRSAaYb;
        zzmfVar.m40395Cixm();
        this.f44012hKqkFVOXoB = false;
        zzbf zzbfVarM40465EcrQTnpuWeUz = this.f44032SAaYbLdH.f44187zyhKqkFVOX;
        if (z3 && (zzbfVarM40465EcrQTnpuWeUz instanceof zzmy)) {
            zzbfVarM40465EcrQTnpuWeUz = ((zzmy) zzbfVarM40465EcrQTnpuWeUz).m40465EcrQTnpuWeUz(this.f44039sNJMlCixm.m40442zyhKqkFVOX());
            if (zzxkVar2.f45070EcrQTnpuWeUzy != -1) {
                Object obj = zzxkVar2.f45073zyhKqkFVOX;
                zzbd zzbdVar = this.f44028XoBRSAaYbLdHgw;
                zzbfVarM40465EcrQTnpuWeUz.mo30948RSAaYbLdHgwGP(obj, zzbdVar);
                zzbe zzbeVar = this.f44040Cixm;
                zzbfVarM40465EcrQTnpuWeUz.mo30788EcrQTnpuWeUzy(zzbdVar.f29110ixm, zzbeVar, 0L);
                if (zzbeVar.m30876EcrQTnpuWeUzy()) {
                    zzbfVar = zzbfVarM40465EcrQTnpuWeUz;
                    zzxkVar = new zzxk(obj, zzxkVar2.f45071RSAaYb);
                } else {
                    zzxkVar = zzxkVar2;
                    zzbfVar = zzbfVarM40465EcrQTnpuWeUz;
                }
            } else {
                zzxkVar = zzxkVar2;
                zzbfVar = zzbfVarM40465EcrQTnpuWeUz;
            }
        } else {
            zzxkVar = zzxkVar2;
            zzbfVar = zzbfVarM40465EcrQTnpuWeUz;
        }
        zzms zzmsVar2 = this.f44032SAaYbLdH;
        int i2 = zzmsVar2.f44194oBRSAaY;
        zzjk zzjkVar = z4 ? null : zzmsVar2.f44190jtfZsNJMlC;
        zzzn zzznVar = z5 ? zzzn.f45287RSAaYb : zzmsVar2.f44186puWeUzyhK;
        zzabi zzabiVar = z5 ? this.f44048LdHgwGPDjtfZsNJM : zzmsVar2.f44180lCixm;
        List listM37552EcrQTnpuWeU = z5 ? zzgwm.m37552EcrQTnpuWeU() : zzmsVar2.f44178fZsNJMl;
        zzms zzmsVar3 = this.f44032SAaYbLdH;
        this.f44032SAaYbLdH = new zzms(zzbfVar, zzxkVar, j3, j2, i2, zzjkVar, false, zzznVar, zzabiVar, listM37552EcrQTnpuWeU, zzxkVar, zzmsVar3.f44176DjtfZs, zzmsVar3.f44183qkFVOXoB, zzmsVar3.f44189zyhKq, zzmsVar3.f44182RSAaYbLdHgwGP, j2, 0L, j2, 0L, false);
        if (z3) {
            zzmfVar.m40391sNJMlCixm();
            this.f44039sNJMlCixm.m40440qkFVOXoBRSAaY();
        }
    }

    /* JADX INFO: renamed from: ḅhታô㓺K㖶Ï㜬Â㞆qΊÍ㥷kⲂFㆿVᮖç㭷O㙲Õ㩑Ø, reason: contains not printable characters */
    public final /* synthetic */ zzdz m40298hKqkFVO() {
        return this.f44014lCixm;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public final void m40299sNJMlCixm(final int i, final boolean z) {
        boolean[] zArr = this.f44025VOXoBRSAa;
        if (zArr[i] != z) {
            zArr[i] = z;
            this.f44034x6428a58a.mo34401fZsNJMl(new Runnable() { // from class: com.google.android.gms.internal.ads.zzlk
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f43988hKqkFVOX.m40323Cixm(i, z);
                }
            });
        }
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final void m40300DjtfZsNJMl() {
        zzmc zzmcVarM40398EcrQTnpuWeUz = this.f44055VOXoBRSAaYb.m40398EcrQTnpuWeUz();
        if (zzmcVarM40398EcrQTnpuWeUz == null) {
            return;
        }
        zzabi zzabiVarM40369OXoBRSAaYbL = zzmcVarM40398EcrQTnpuWeUz.m40369OXoBRSAaYbL();
        int i = 0;
        while (true) {
            zzne[] zzneVarArr = this.f44063hKqkFVOX;
            if (i >= 2) {
                return;
            }
            if (zzabiVarM40369OXoBRSAaYbL.m28963zyhKqkFVOX(i)) {
                zzneVarArr[i].m40507ixm();
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public final boolean m40301x6428a58a() {
        zzmc zzmcVarM40398EcrQTnpuWeUz = this.f44055VOXoBRSAaYb.m40398EcrQTnpuWeUz();
        long j = zzmcVarM40398EcrQTnpuWeUz.f44095qkFVOXoBRSAaY.f44105jtfZsNJMlC;
        if (zzmcVarM40398EcrQTnpuWeUz.f44096oBRSAaY) {
            return j == -9223372036854775807L || this.f44032SAaYbLdH.f44181DjtfZsNJMl < j || !m40284AaYbLdH();
        }
        return false;
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public final void m40302YbLdHgwGPDjtfZsN() throws zzjk {
        m40333Cixm();
        m40328OXoBRSAaYbL(true);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public final void m40303RSAaYbLdHgwGP(boolean z, int i, int i2) {
        m40332zyhKqkFVOX(z, this.f44058Cixm.m32150ixm(z, this.f44032SAaYbLdH.f44194oBRSAaY), i, i2);
    }

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public final void m40304Cixm(zzav zzavVar, float f, boolean z, boolean z2) {
        int i;
        if (z) {
            if (z2) {
                this.f44046zyhK.m40259zyhKqkFVOX(1);
            }
            zzms zzmsVar = this.f44032SAaYbLdH;
            this.f44032SAaYbLdH = new zzms(zzmsVar.f44187zyhKqkFVOX, zzmsVar.f44175EcrQTnpuWeUzy, zzmsVar.f44185ixm, zzmsVar.f44177RSAaYb, zzmsVar.f44194oBRSAaY, zzmsVar.f44190jtfZsNJMlC, zzmsVar.f44191qkFVOXoBRSAaY, zzmsVar.f44186puWeUzyhK, zzmsVar.f44180lCixm, zzmsVar.f44178fZsNJMl, zzmsVar.f44188YbLdHgwGPDjtfZsN, zzmsVar.f44176DjtfZs, zzmsVar.f44183qkFVOXoB, zzmsVar.f44189zyhKq, zzavVar, zzmsVar.f44193zyhKqkFVOX, zzmsVar.f44192OXoBRSAaYbL, zzmsVar.f44181DjtfZsNJMl, zzmsVar.f44184ixm, false);
        }
        float f2 = zzavVar.f28482zyhKqkFVOX;
        zzmc zzmcVarM40398EcrQTnpuWeUz = this.f44055VOXoBRSAaYb.m40398EcrQTnpuWeUz();
        while (true) {
            i = 0;
            if (zzmcVarM40398EcrQTnpuWeUz == null) {
                break;
            }
            zzaba[] zzabaVarArr = zzmcVarM40398EcrQTnpuWeUz.m40369OXoBRSAaYbL().f26287ixm;
            int length = zzabaVarArr.length;
            while (i < length) {
                zzaba zzabaVar = zzabaVarArr[i];
                i++;
            }
            zzmcVarM40398EcrQTnpuWeUz = zzmcVarM40398EcrQTnpuWeUz.m40353EcrQTnpuWeU();
        }
        zzne[] zzneVarArr = this.f44063hKqkFVOX;
        while (i < 2) {
            zzneVarArr[i].m40502YbLdHgw(f, f2);
            i++;
        }
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void m40305qkFVOXoB(boolean z, int i, boolean z2, int i2) {
        this.f44046zyhK.m40259zyhKqkFVOX(z2 ? 1 : 0);
        m40303RSAaYbLdHgwGP(z, i, i2);
    }

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public final void m40306HgwGPDjtf() {
        this.f44014lCixm.mo34404x6428a58a(6).mo34369zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final void m40307Cixm(zzbf zzbfVar, zzbf zzbfVar2) {
        if (zzbfVar.m30953qkFVOXoBRSAaY() && zzbfVar2.m30953qkFVOXoBRSAaY()) {
            return;
        }
        ArrayList arrayList = this.f44045YbLdHgw;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            Object obj = ((zzlq) arrayList.get(size)).f43998hKqkFVOX;
            String str = zzfl.f39469zyhKqkFVOX;
            throw null;
        }
    }

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public final void m40308xm() {
        this.f44014lCixm.mo34404x6428a58a(29).mo34369zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public final void m40309ixm() {
        this.f44035OXoBRSAa.m40171EcrQTnpuWeUzy();
        int i = 0;
        while (true) {
            zzne[] zzneVarArr = this.f44063hKqkFVOX;
            if (i >= 2) {
                return;
            }
            zzneVarArr[i].m40518Cixm();
            i++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzjh
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
    public final void mo40170ixm(zzav zzavVar) {
        this.f44014lCixm.mo34410YbLdHgwGPDjtfZsN(16, zzavVar).mo34369zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final void m40310EcrQTnpuWeUz(long j) {
        long jMin = 1000;
        if (m40288fZsNJMlCix()) {
            jMin = this.f44032SAaYbLdH.f44194oBRSAaY != 3 ? f44007Cixm : 1000L;
            zzne[] zzneVarArr = this.f44063hKqkFVOX;
            for (int i = 0; i < 2; i++) {
                jMin = Math.min(jMin, zzfl.m35696sNJMlCixm(zzneVarArr[i].m40489eUzyhK(this.f44044qkFVOXoB, this.f44013fZsNJMlCixm)));
            }
            if (this.f44032SAaYbLdH.m40447fZsNJMl()) {
                zzmf zzmfVar = this.f44055VOXoBRSAaYb;
                zzmc zzmcVarM40353EcrQTnpuWeU = zzmfVar.m40398EcrQTnpuWeUz() != null ? zzmfVar.m40398EcrQTnpuWeUz().m40353EcrQTnpuWeU() : null;
                if (zzmcVarM40353EcrQTnpuWeU != null) {
                    if (this.f44044qkFVOXoB + (zzfl.m35679zyhKq(jMin) * this.f44032SAaYbLdH.f44182RSAaYbLdHgwGP.f28482zyhKqkFVOX) >= zzmcVarM40353EcrQTnpuWeU.m40361ixm()) {
                        jMin = Math.min(jMin, f44007Cixm);
                    }
                }
            }
        } else if (this.f44032SAaYbLdH.f44194oBRSAaY != 3 || m40284AaYbLdH()) {
            jMin = f44007Cixm;
        }
        this.f44014lCixm.mo34411qkFVOXoBRSAaY(2, j + jMin);
    }

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public final void m40311YbLdHgwG() {
        zzmf zzmfVar = this.f44055VOXoBRSAaYb;
        zzmfVar.m40390ZsNJMlCixm();
        zzmc zzmcVarM40412hKqkFVOX = zzmfVar.m40412hKqkFVOX();
        if (zzmcVarM40412hKqkFVOX != null) {
            if (!zzmcVarM40412hKqkFVOX.f44083RSAaYb || zzmcVarM40412hKqkFVOX.f44096oBRSAaY) {
                zzxi zzxiVar = zzmcVarM40412hKqkFVOX.f44091zyhKqkFVOX;
                if (zzxiVar.mo41214zyhKq()) {
                    return;
                }
                if (this.f44057jtfZsNJMlC.mo32609puWeUzyhK(this.f44036YbLdHgwGPDjtfZsN, this.f44032SAaYbLdH.f44187zyhKqkFVOX, zzmcVarM40412hKqkFVOX.f44095qkFVOXoBRSAaY.f44103zyhKqkFVOX, zzmcVarM40412hKqkFVOX.f44096oBRSAaY ? zzxiVar.mo41213YbLdHgwGPDjtfZsN() : 0L)) {
                    if (!zzmcVarM40412hKqkFVOX.f44083RSAaYb) {
                        zzmcVarM40412hKqkFVOX.m40360ixm(this, zzmcVarM40412hKqkFVOX.f44095qkFVOXoBRSAaY.f44097EcrQTnpuWeUzy);
                        return;
                    }
                    zzlz zzlzVar = new zzlz();
                    zzlzVar.m40344zyhKqkFVOX(this.f44044qkFVOXoB - zzmcVarM40412hKqkFVOX.m40363zyhKqkFVOX());
                    zzlzVar.m40341EcrQTnpuWeUzy(this.f44035OXoBRSAa.mo40175puWeUzyhK().f28482zyhKqkFVOX);
                    zzlzVar.m40343ixm(this.f44015EcrQTnpuW);
                    zzmcVarM40412hKqkFVOX.m40352fZsNJMl(new zzma(zzlzVar, null));
                }
            }
        }
    }

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public final void m40312qkFVOXoB(boolean z, int i, int i2) {
        this.f44014lCixm.mo34400RSAaYb(1, z ? 1 : 0, (i2 << 4) | 1).mo34369zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final void m40313YbLdHgw(boolean z, boolean z2) {
        this.f44052JMlC = z;
        long jElapsedRealtime = -9223372036854775807L;
        if (z && !z2) {
            jElapsedRealtime = SystemClock.elapsedRealtime();
        }
        this.f44015EcrQTnpuW = jElapsedRealtime;
    }

    /* JADX INFO: renamed from: ヹÆ㪦ªᾲºᄠEᤎcṹrⴲî㢟QㆈøⰰT㥧nᮗÌ〴p㮱uᔖWḙõ㴮e㣙UኦÈ㔢É㭲ÚᅕzᑬûᘼyድÅ㮽ÃዑÄⴟï㯴Ýᴛh㘬ôㄽK, reason: contains not printable characters */
    public final void m40314EcrQTnpuWeUzyhK(List list, int i, long j, zzzf zzzfVar) {
        this.f44014lCixm.mo34410YbLdHgwGPDjtfZsN(17, new zzlo(list, zzzfVar, i, j, null)).mo34369zyhKqkFVOX();
    }

    @Override // com.google.android.gms.internal.ads.zzzd
    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final /* bridge */ /* synthetic */ void mo40315puWeUzyhK(zzze zzzeVar) {
        this.f44014lCixm.mo34410YbLdHgwGPDjtfZsN(9, (zzxi) zzzeVar).mo34369zyhKqkFVOX();
    }

    @Override // com.google.android.gms.internal.ads.zzmu
    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public final void mo40316zyhKqkFVOX(zzmw zzmwVar) {
        if (!this.f44020Cixm && this.f44024EcrQTnpuWeU.getThread().isAlive()) {
            this.f44014lCixm.mo34410YbLdHgwGPDjtfZsN(14, zzmwVar).mo34369zyhKqkFVOX();
        } else {
            zzeg.m34738ixm("ExoPlayerImplInternal", "Ignoring messages sent after release.");
            zzmwVar.m40458lCixm(false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0098  */
    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public final zzms m40317zyhK(zzxk zzxkVar, long j, long j2, long j3, boolean z, int i) {
        List list;
        zzabi zzabiVar;
        zzmc zzmcVarM40398EcrQTnpuWeUz;
        int i2 = 0;
        this.f44038HgwGPDjtf = (!this.f44038HgwGPDjtf && j == this.f44032SAaYbLdH.f44181DjtfZsNJMl && zzxkVar.equals(this.f44032SAaYbLdH.f44175EcrQTnpuWeUzy)) ? false : true;
        m40271vIEcrQTnpuWeU();
        zzms zzmsVar = this.f44032SAaYbLdH;
        zzzn zzznVar = zzmsVar.f44186puWeUzyhK;
        zzabi zzabiVar2 = zzmsVar.f44180lCixm;
        List listM37552EcrQTnpuWeU = zzmsVar.f44178fZsNJMl;
        if (this.f44039sNJMlCixm.m40421EcrQTnpuWeUzy()) {
            zzmf zzmfVar = this.f44055VOXoBRSAaYb;
            zzmc zzmcVarM40398EcrQTnpuWeUz2 = zzmfVar.m40398EcrQTnpuWeUz();
            zzzn zzznVarM40370zyhKqkFVOX = zzmcVarM40398EcrQTnpuWeUz2 == null ? zzzn.f45287RSAaYb : zzmcVarM40398EcrQTnpuWeUz2.m40370zyhKqkFVOX();
            zzabi zzabiVarM40369OXoBRSAaYbL = zzmcVarM40398EcrQTnpuWeUz2 == null ? this.f44048LdHgwGPDjtfZsNJM : zzmcVarM40398EcrQTnpuWeUz2.m40369OXoBRSAaYbL();
            zzaba[] zzabaVarArr = zzabiVarM40369OXoBRSAaYbL.f26287ixm;
            zzgwj zzgwjVar = new zzgwj();
            boolean z2 = false;
            for (zzaba zzabaVar : zzabaVarArr) {
                if (zzabaVar != null) {
                    zzap zzapVar = zzabaVar.mo28945EcrQTnpuWeUzy(0).f44833DjtfZs;
                    if (zzapVar == null) {
                        zzgwjVar.m37550qkFVOXoBRSAaY(new zzap(-9223372036854775807L, new zzao[0]));
                    } else {
                        zzgwjVar.m37550qkFVOXoBRSAaY(zzapVar);
                        z2 = true;
                    }
                }
            }
            zzgwm zzgwmVarM37547fZsNJMl = z2 ? zzgwjVar.m37547fZsNJMl() : zzgwm.m37552EcrQTnpuWeU();
            if (zzmcVarM40398EcrQTnpuWeUz2 != null) {
                zzmd zzmdVar = zzmcVarM40398EcrQTnpuWeUz2.f44095qkFVOXoBRSAaY;
                if (zzmdVar.f44098RSAaYb != j2) {
                    zzmcVarM40398EcrQTnpuWeUz2.f44095qkFVOXoBRSAaY = zzmdVar.m40372EcrQTnpuWeUzy(j2);
                }
            }
            if (zzmfVar.m40398EcrQTnpuWeUz() == zzmfVar.m40384VOXoBRSAa() && (zzmcVarM40398EcrQTnpuWeUz = zzmfVar.m40398EcrQTnpuWeUz()) != null) {
                zzabi zzabiVarM40369OXoBRSAaYbL2 = zzmcVarM40398EcrQTnpuWeUz.m40369OXoBRSAaYbL();
                while (true) {
                    zzne[] zzneVarArr = this.f44063hKqkFVOX;
                    if (i2 >= 2) {
                        break;
                    }
                    if (zzabiVarM40369OXoBRSAaYbL2.m28963zyhKqkFVOX(i2)) {
                        if (zzneVarArr[i2].m40487zyhKqkFVO() != 1) {
                            break;
                        }
                        int i3 = zzabiVarM40369OXoBRSAaYbL2.f26285EcrQTnpuWeUzy[i2].f44218zyhKqkFVOX;
                    }
                    i2++;
                }
            }
            list = zzgwmVarM37547fZsNJMl;
            zzznVar = zzznVarM40370zyhKqkFVOX;
            zzabiVar = zzabiVarM40369OXoBRSAaYbL;
        } else {
            if (!zzxkVar.equals(this.f44032SAaYbLdH.f44175EcrQTnpuWeUzy)) {
                zzabiVar2 = this.f44048LdHgwGPDjtfZsNJM;
                zzznVar = zzzn.f45287RSAaYb;
                listM37552EcrQTnpuWeU = zzgwm.m37552EcrQTnpuWeU();
            }
            list = listM37552EcrQTnpuWeU;
            zzabiVar = zzabiVar2;
        }
        if (z) {
            this.f44046zyhK.m40258ixm(i);
        }
        return this.f44032SAaYbLdH.m40449ixm(zzxkVar, j, j2, j3, m40278EcrQTnpuW(), zzznVar, zzabiVar, list);
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m40318YbLdHgwGPDjtfZsN(float f) {
        this.f44019LdHgwGPDj = f;
        float fM32152zyhKqkFVOX = f * this.f44058Cixm.m32152zyhKqkFVOX();
        int i = 0;
        while (true) {
            zzne[] zzneVarArr = this.f44063hKqkFVOX;
            if (i >= 2) {
                return;
            }
            zzneVarArr[i].m40473DjtfZs(fM32152zyhKqkFVOX);
            i++;
        }
    }

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public final void m40319sNJMlC(zznh zznhVar) {
        this.f44014lCixm.mo34410YbLdHgwGPDjtfZsN(38, zznhVar).mo34369zyhKqkFVOX();
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00d0  */
    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final long m40320LdHgwGPDjtfZsNJM(zzxk zzxkVar, long j, boolean z, boolean z2) throws zzjk {
        m40309ixm();
        boolean z3 = true;
        m40313YbLdHgw(false, true);
        if (z2 || this.f44032SAaYbLdH.f44194oBRSAaY == 3) {
            m40283lCixm(2);
        }
        zzmf zzmfVar = this.f44055VOXoBRSAaYb;
        zzmc zzmcVarM40398EcrQTnpuWeUz = zzmfVar.m40398EcrQTnpuWeUz();
        zzmc zzmcVarM40353EcrQTnpuWeU = zzmcVarM40398EcrQTnpuWeUz;
        while (zzmcVarM40353EcrQTnpuWeU != null && !zzxkVar.equals(zzmcVarM40353EcrQTnpuWeU.f44095qkFVOXoBRSAaY.f44103zyhKqkFVOX)) {
            zzmcVarM40353EcrQTnpuWeU = zzmcVarM40353EcrQTnpuWeU.m40353EcrQTnpuWeU();
        }
        if (z || zzmcVarM40398EcrQTnpuWeUz != zzmcVarM40353EcrQTnpuWeU || (zzmcVarM40353EcrQTnpuWeU != null && zzmcVarM40353EcrQTnpuWeU.m40363zyhKqkFVOX() + j < 0)) {
            m40267sNJMlCixm();
            if (zzmcVarM40353EcrQTnpuWeU != null) {
                while (zzmfVar.m40398EcrQTnpuWeUz() != zzmcVarM40353EcrQTnpuWeU) {
                    zzmfVar.m40387zyhKqkFVO();
                }
                zzmfVar.m40378lCixm(zzmcVarM40353EcrQTnpuWeU);
                zzmcVarM40353EcrQTnpuWeU.m40349EcrQTnpuWeUzy(1000000000000L);
                m40263Cixm();
                zzmcVarM40353EcrQTnpuWeU.f44090puWeUzyhK = true;
            }
        }
        m40285zyhKq();
        if (zzmcVarM40353EcrQTnpuWeU != null) {
            zzmfVar.m40378lCixm(zzmcVarM40353EcrQTnpuWeU);
            if (!zzmcVarM40353EcrQTnpuWeU.f44096oBRSAaY) {
                zzmcVarM40353EcrQTnpuWeU.f44095qkFVOXoBRSAaY = zzmcVarM40353EcrQTnpuWeU.f44095qkFVOXoBRSAaY.m40373zyhKqkFVOX(j, -9223372036854775807L);
            } else if (zzmcVarM40353EcrQTnpuWeU.f44094jtfZsNJMlC) {
                if (this.f44008vIEcrQTnpuWeU) {
                    boolean z4 = this.f44043YbLdHgwG.f44230puWeUzyhK;
                    if (this.f44032SAaYbLdH.f44187zyhKqkFVOX.m30953qkFVOXoBRSAaY() || !zzmcVarM40353EcrQTnpuWeU.f44095qkFVOXoBRSAaY.f44103zyhKqkFVOX.equals(this.f44032SAaYbLdH.f44175EcrQTnpuWeUzy)) {
                        zzxi zzxiVar = zzmcVarM40353EcrQTnpuWeU.f44091zyhKqkFVOX;
                        j = zzxiVar.mo41217OXoBRSAaYbL(j);
                        zzxiVar.mo41206fZsNJMl(j - this.f44031eUzyhK, false);
                    } else {
                        long jM40363zyhKqkFVOX = zzmcVarM40353EcrQTnpuWeU.m40363zyhKqkFVOX() + j;
                        zzne[] zzneVarArr = this.f44063hKqkFVOX;
                        boolean zM40510jtfZsNJMlC = true;
                        for (int i = 0; i < 2; i++) {
                            zzne zzneVar = zzneVarArr[i];
                            if (zzneVar.m40496qkFVOXoB()) {
                                zM40510jtfZsNJMlC &= zzneVar.m40510jtfZsNJMlC(zzmcVarM40353EcrQTnpuWeU, jM40363zyhKqkFVOX);
                            }
                        }
                        if (zM40510jtfZsNJMlC) {
                            zzxi zzxiVar2 = zzmcVarM40353EcrQTnpuWeU.f44091zyhKqkFVOX;
                            long j2 = this.f44032SAaYbLdH.f44181DjtfZsNJMl;
                            zzni zzniVar = zzni.f44235RSAaYb;
                            if (zzxiVar2.mo41218zyhKqkFVOX(j2, zzniVar) == zzxiVar2.mo41218zyhKqkFVOX(j, zzniVar)) {
                                z3 = false;
                            } else {
                                zzxi zzxiVar3 = zzmcVarM40353EcrQTnpuWeU.f44091zyhKqkFVOX;
                                j = zzxiVar3.mo41217OXoBRSAaYbL(j);
                                zzxiVar3.mo41206fZsNJMl(j - this.f44031eUzyhK, false);
                            }
                        } else {
                            zzxi zzxiVar4 = zzmcVarM40353EcrQTnpuWeU.f44091zyhKqkFVOX;
                            j = zzxiVar4.mo41217OXoBRSAaYbL(j);
                            zzxiVar4.mo41206fZsNJMl(j - this.f44031eUzyhK, false);
                        }
                    }
                } else {
                    zzxi zzxiVar5 = zzmcVarM40353EcrQTnpuWeU.f44091zyhKqkFVOX;
                    j = zzxiVar5.mo41217OXoBRSAaYbL(j);
                    zzxiVar5.mo41206fZsNJMl(j - this.f44031eUzyhK, false);
                }
            }
            m40334jtfZsNJMlC(j, z3);
            m40321MlCixm();
        } else {
            zzmfVar.m40395Cixm();
            m40334jtfZsNJMlC(j, true);
        }
        m40329JMlC(false);
        this.f44014lCixm.mo34407YbLdHgw(2);
        return j;
    }

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public final void m40321MlCixm() {
        long jM40363zyhKqkFVOX;
        long jM40363zyhKqkFVOX2;
        zzmf zzmfVar = this.f44055VOXoBRSAaYb;
        boolean zMo32615oBRSAaY = false;
        if (m40269VOXoBRSAaYb(zzmfVar.m40404AaYbLdHgwGPDjtfZ())) {
            zzmc zzmcVarM40404AaYbLdHgwGPDjtfZ = zzmfVar.m40404AaYbLdHgwGPDjtfZ();
            long jM40275hKqkFVOXoB = m40275hKqkFVOXoB(zzmcVarM40404AaYbLdHgwGPDjtfZ.m40368qkFVOXoBRSAaY());
            if (zzmcVarM40404AaYbLdHgwGPDjtfZ == zzmfVar.m40398EcrQTnpuWeUz()) {
                jM40363zyhKqkFVOX = this.f44044qkFVOXoB;
                jM40363zyhKqkFVOX2 = zzmcVarM40404AaYbLdHgwGPDjtfZ.m40363zyhKqkFVOX();
            } else {
                jM40363zyhKqkFVOX = this.f44044qkFVOXoB - zzmcVarM40404AaYbLdHgwGPDjtfZ.m40363zyhKqkFVOX();
                jM40363zyhKqkFVOX2 = zzmcVarM40404AaYbLdHgwGPDjtfZ.f44095qkFVOXoBRSAaY.f44097EcrQTnpuWeUzy;
            }
            zzlx zzlxVar = new zzlx(this.f44036YbLdHgwGPDjtfZsN, this.f44032SAaYbLdH.f44187zyhKqkFVOX, zzmcVarM40404AaYbLdHgwGPDjtfZ.f44095qkFVOXoBRSAaY.f44103zyhKqkFVOX, jM40363zyhKqkFVOX - jM40363zyhKqkFVOX2, jM40275hKqkFVOXoB, this.f44035OXoBRSAa.mo40175puWeUzyhK().f28482zyhKqkFVOX, this.f44032SAaYbLdH.f44176DjtfZs, this.f44052JMlC, m40340hKqkFVOX(this.f44032SAaYbLdH.f44187zyhKqkFVOX, zzmcVarM40404AaYbLdHgwGPDjtfZ.f44095qkFVOXoBRSAaY.f44103zyhKqkFVOX) ? this.f44051HgwGPDjtfZsNJMl.m40155oBRSAaY() : -9223372036854775807L, this.f44015EcrQTnpuW);
            zzly zzlyVar = this.f44057jtfZsNJMlC;
            boolean zMo32615oBRSAaY2 = zzlyVar.mo32615oBRSAaY(zzlxVar);
            zzmc zzmcVarM40398EcrQTnpuWeUz = zzmfVar.m40398EcrQTnpuWeUz();
            if (zMo32615oBRSAaY2 || !zzmcVarM40398EcrQTnpuWeUz.f44096oBRSAaY || jM40275hKqkFVOXoB >= 500000 || this.f44031eUzyhK <= 0) {
                zMo32615oBRSAaY = zMo32615oBRSAaY2;
            } else {
                zzmcVarM40398EcrQTnpuWeUz.f44091zyhKqkFVOX.mo41206fZsNJMl(this.f44032SAaYbLdH.f44181DjtfZsNJMl, false);
                zMo32615oBRSAaY = zzlyVar.mo32615oBRSAaY(zzlxVar);
            }
        }
        this.f44012hKqkFVOXoB = zMo32615oBRSAaY;
        if (zMo32615oBRSAaY) {
            zzmc zzmcVarM40404AaYbLdHgwGPDjtfZ2 = zzmfVar.m40404AaYbLdHgwGPDjtfZ();
            zzmcVarM40404AaYbLdHgwGPDjtfZ2.getClass();
            zzlz zzlzVar = new zzlz();
            zzlzVar.m40344zyhKqkFVOX(this.f44044qkFVOXoB - zzmcVarM40404AaYbLdHgwGPDjtfZ2.m40363zyhKqkFVOX());
            zzlzVar.m40341EcrQTnpuWeUzy(this.f44035OXoBRSAa.mo40175puWeUzyhK().f28482zyhKqkFVOX);
            zzlzVar.m40343ixm(this.f44015EcrQTnpuW);
            zzmcVarM40404AaYbLdHgwGPDjtfZ2.m40352fZsNJMl(new zzma(zzlzVar, null));
        }
        m40296SAaYbLdH();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x022e  */
    /* JADX WARN: Code duplicated, block: B:103:0x0237  */
    /* JADX WARN: Code duplicated, block: B:106:0x023e  */
    /* JADX WARN: Code duplicated, block: B:108:0x0244  */
    /* JADX WARN: Code duplicated, block: B:109:0x0247  */
    /* JADX WARN: Code duplicated, block: B:111:0x0256  */
    /* JADX WARN: Code duplicated, block: B:113:0x025c  */
    /* JADX WARN: Code duplicated, block: B:121:0x027d  */
    /* JADX WARN: Code duplicated, block: B:123:0x0283  */
    /* JADX WARN: Code duplicated, block: B:127:0x0294  */
    /* JADX WARN: Code duplicated, block: B:133:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:137:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:138:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:153:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:179:0x0341  */
    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    /* JADX WARN: Code duplicated, block: B:229:0x0427  */
    /* JADX WARN: Code duplicated, block: B:230:0x042a  */
    /* JADX WARN: Code duplicated, block: B:233:0x0434  */
    /* JADX WARN: Code duplicated, block: B:235:0x043c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:236:0x043e  */
    /* JADX WARN: Code duplicated, block: B:238:0x0444  */
    /* JADX WARN: Code duplicated, block: B:242:0x0469  */
    /* JADX WARN: Code duplicated, block: B:87:0x0208  */
    /* JADX WARN: Code duplicated, block: B:90:0x020f  */
    /* JADX WARN: Code duplicated, block: B:92:0x0213  */
    /* JADX WARN: Code duplicated, block: B:95:0x021d  */
    /* JADX WARN: Code duplicated, block: B:97:0x0223  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v10, types: [com.google.android.gms.internal.ads.zzlt] */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5, types: [com.google.android.gms.internal.ads.zzlt] */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v10 */
    /* JADX WARN: Type inference failed for: r16v11 */
    /* JADX WARN: Type inference failed for: r16v12 */
    /* JADX WARN: Type inference failed for: r16v13 */
    /* JADX WARN: Type inference failed for: r16v14 */
    /* JADX WARN: Type inference failed for: r16v15 */
    /* JADX WARN: Type inference failed for: r16v16 */
    /* JADX WARN: Type inference failed for: r16v17 */
    /* JADX WARN: Type inference failed for: r16v18 */
    /* JADX WARN: Type inference failed for: r16v19 */
    /* JADX WARN: Type inference failed for: r16v20 */
    /* JADX WARN: Type inference failed for: r16v21 */
    /* JADX WARN: Type inference failed for: r16v22 */
    /* JADX WARN: Type inference failed for: r16v23 */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r16v8 */
    /* JADX WARN: Type inference failed for: r34v0, types: [com.google.android.gms.internal.ads.zzlu] */
    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public final void m40322ixm(zzbf zzbfVar, boolean z) throws Throwable {
        zzxk zzxkVar;
        int i;
        Object obj;
        long j;
        zzbf zzbfVar2;
        zzbd zzbdVar;
        long j2;
        long j3;
        int i2;
        boolean z2;
        long jMax;
        boolean z3;
        boolean z4;
        int iMo30951YbLdHgwGPDjtfZsN;
        boolean z5;
        zzbf zzbfVar3;
        long jMin;
        long j4;
        boolean zEquals;
        boolean z6;
        zzbd zzbdVarMo30948RSAaYbLdHgwGP;
        ?? r16;
        zza zzaVarM32039zyhKqkFVOX;
        long j5;
        int i3;
        int i4;
        long j6;
        boolean z7;
        int i5;
        Object obj2;
        boolean z8;
        zzxk zzxkVar2;
        int i6;
        ?? r12;
        boolean z9;
        int i7;
        int i8;
        long jLongValue;
        Object obj3;
        int i9;
        boolean z10;
        int iMo30951YbLdHgwGPDjtfZsN2;
        Object obj4;
        boolean z11;
        boolean z12;
        ?? r17;
        ?? r13;
        zzbf zzbfVar4;
        zzxk zzxkVar3;
        Throwable th;
        long j7;
        zzxk zzxkVar4;
        long j8;
        long j9;
        long jM40289LdHgwGPDjtfZ;
        ?? r18;
        ?? r14;
        long j10;
        long j11;
        zzms zzmsVar = this.f44032SAaYbLdH;
        zzlt zzltVar = this.f44041xm;
        zzbd zzbdVar2 = this.f44028XoBRSAaYbLdHgw;
        int i10 = this.f44062jtfZsNJMl;
        boolean z13 = this.f44017x30d4d93a;
        long jM40291RSAaY = 0;
        if (zzbfVar.m30953qkFVOXoBRSAaY()) {
            zzxk zzxkVarM40444EcrQTnpuWeUzy = zzms.m40444EcrQTnpuWeUzy();
            zzxk zzxkVar5 = zzmsVar.f44175EcrQTnpuWeUzy;
            boolean z14 = (zzxkVarM40444EcrQTnpuWeUzy.equals(zzxkVar5) && zzmsVar.f44181DjtfZsNJMl == 0) ? false : true;
            if (z14 && z) {
                zzbf zzbfVar5 = zzmsVar.f44187zyhKqkFVOX;
                if (zzbfVar5.m30953qkFVOXoBRSAaY() || zzbfVar5.mo30948RSAaYbLdHgwGP(zzxkVar5.f45073zyhKqkFVOX, zzbdVar2).f29112jtfZsNJMlC) {
                    z8 = false;
                } else {
                    z8 = true;
                }
            } else {
                z8 = false;
            }
            zzxkVar2 = zzxkVarM40444EcrQTnpuWeUzy;
            r12 = z14;
            i6 = 4;
            j4 = 0;
            z9 = false;
            z3 = true;
            z4 = false;
            j = -9223372036854775807L;
            j3 = -9223372036854775807L;
            zzbfVar3 = zzbfVar;
        } else {
            zzxk zzxkVar6 = zzmsVar.f44175EcrQTnpuWeUzy;
            Object obj5 = zzxkVar6.f45073zyhKqkFVOX;
            boolean zM40266OXoBRSAa = m40266OXoBRSAa(zzmsVar, zzbdVar2);
            long j12 = (zzxkVar6.m41252EcrQTnpuWeUzy() || zM40266OXoBRSAa) ? zzmsVar.f44185ixm : zzmsVar.f44181DjtfZsNJMl;
            zzbe zzbeVar = this.f44040Cixm;
            if (zzltVar != null) {
                zzxkVar = zzxkVar6;
                obj = obj5;
                i = -1;
                j = -9223372036854775807L;
                Pair pairM40264OXoBRS = m40264OXoBRS(zzbfVar, zzltVar, true, i10, z13, zzbeVar, zzbdVar2);
                if (pairM40264OXoBRS == null) {
                    iMo30951YbLdHgwGPDjtfZsN2 = zzbfVar.mo30951YbLdHgwGPDjtfZsN(z13);
                    obj4 = obj;
                    jLongValue = j12;
                    z12 = true;
                    z11 = false;
                    z2 = false;
                } else {
                    if (zzltVar.f44005ixm == -9223372036854775807L) {
                        i9 = zzbfVar.mo30948RSAaYbLdHgwGP(pairM40264OXoBRS.first, zzbdVar2).f29110ixm;
                        obj3 = obj;
                        jLongValue = j12;
                        z10 = false;
                    } else {
                        Object obj6 = pairM40264OXoBRS.first;
                        jLongValue = ((Long) pairM40264OXoBRS.second).longValue();
                        obj3 = obj6;
                        i9 = -1;
                        z10 = true;
                    }
                    z2 = zzmsVar.f44194oBRSAaY == 4;
                    iMo30951YbLdHgwGPDjtfZsN2 = i9;
                    obj4 = obj3;
                    z11 = z10;
                    z12 = false;
                }
                i2 = iMo30951YbLdHgwGPDjtfZsN2;
                j3 = jLongValue;
                zzbdVar = zzbdVar2;
                zzbfVar2 = zzbfVar;
                z3 = z12;
                z4 = z11;
                j2 = j12;
                obj = obj4;
            } else {
                zzxkVar = zzxkVar6;
                zzbeVar = zzbeVar;
                i = -1;
                obj = obj5;
                j = -9223372036854775807L;
                zzbfVar2 = zzbfVar;
                zzbdVar = zzbdVar2;
                zzbf zzbfVar6 = zzmsVar.f44187zyhKqkFVOX;
                if (zzbfVar6.m30953qkFVOXoBRSAaY()) {
                    iMo30951YbLdHgwGPDjtfZsN = zzbfVar2.mo30951YbLdHgwGPDjtfZsN(z13);
                } else if (zzbfVar2.mo30793oBRSAaY(obj) == -1) {
                    int iM40262LdHgwGPDj = m40262LdHgwGPDj(zzbeVar, zzbdVar, i10, z13, obj, zzbfVar6, zzbfVar2);
                    obj = obj;
                    if (iM40262LdHgwGPDj == -1) {
                        iM40262LdHgwGPDj = zzbfVar2.mo30951YbLdHgwGPDjtfZsN(z13);
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    i2 = iM40262LdHgwGPDj;
                    zzbdVar = zzbdVar;
                    obj = obj;
                    j3 = j12;
                    z2 = false;
                    zzbfVar2 = zzbfVar2;
                    z3 = z5;
                    z4 = false;
                    zzbeVar = zzbeVar;
                    j2 = j3;
                } else if (j12 == -9223372036854775807L) {
                    iMo30951YbLdHgwGPDjtfZsN = zzbfVar2.mo30948RSAaYbLdHgwGP(obj, zzbdVar).f29110ixm;
                } else if (zM40266OXoBRSAa) {
                    zzbfVar6.mo30948RSAaYbLdHgwGP(obj, zzbdVar);
                    if (zzbfVar6.mo30788EcrQTnpuWeUzy(zzbdVar.f29110ixm, zzbeVar, 0L).f29151qkFVOXoB == zzbfVar6.mo30793oBRSAaY(obj)) {
                        zzbdVar = zzbdVar;
                        Pair pairM30949qkFVOXoB = zzbfVar2.m30949qkFVOXoB(zzbeVar, zzbdVar, zzbfVar2.mo30948RSAaYbLdHgwGP(obj, zzbdVar).f29110ixm, j12);
                        zzbfVar2 = zzbfVar2;
                        j2 = j12;
                        obj = pairM30949qkFVOXoB.first;
                        jMax = ((Long) pairM30949qkFVOXoB.second).longValue();
                    } else {
                        zzbdVar = zzbdVar;
                        zzbfVar2 = zzbfVar2;
                        j2 = j12;
                        if (zzbfVar2.mo30948RSAaYbLdHgwGP(obj, zzbdVar).f29109RSAaYb != -9223372036854775807L) {
                            long j13 = zzbdVar.f29109RSAaYb - 1;
                            String str = zzfl.f39469zyhKqkFVOX;
                            jMax = Math.max(0L, Math.min(j2, j13));
                        } else {
                            jMax = j2;
                        }
                        obj = obj;
                    }
                    i2 = -1;
                    j3 = jMax;
                    z2 = false;
                    z3 = false;
                    z4 = true;
                } else {
                    j2 = j12;
                    j3 = j2;
                    i2 = -1;
                    z2 = false;
                    z3 = false;
                    z4 = false;
                }
                i2 = iMo30951YbLdHgwGPDjtfZsN;
                j3 = j12;
                z2 = false;
                j2 = j3;
                z3 = false;
                z4 = false;
            }
            if (i2 != i) {
                zzbfVar3 = zzbfVar2;
                Pair pairM30949qkFVOXoB2 = zzbfVar3.m30949qkFVOXoB(zzbeVar, zzbdVar, i2, -9223372036854775807L);
                obj = pairM30949qkFVOXoB2.first;
                jMin = ((Long) pairM30949qkFVOXoB2.second).longValue();
                j3 = j;
            } else {
                zzbfVar3 = zzbfVar2;
                jMin = j3;
            }
            zzxk zzxkVarM40393OXoBRSAa = this.f44055VOXoBRSAaYb.m40393OXoBRSAa(zzbfVar3, obj, jMin);
            int i11 = zzxkVarM40393OXoBRSAa.f45074oBRSAaY;
            if (i11 != i) {
                j4 = 0;
                int i12 = zzxkVar.f45074oBRSAaY;
                boolean z15 = i12 != i && i11 >= i12;
                zEquals = obj.equals(obj);
                if (zEquals || zzxkVar.m41252EcrQTnpuWeUzy() || zzxkVarM40393OXoBRSAa.m41252EcrQTnpuWeUzy() || !z15) {
                    z6 = false;
                } else {
                    z6 = true;
                }
                zzbdVarMo30948RSAaYbLdHgwGP = zzbfVar3.mo30948RSAaYbLdHgwGP(obj, zzbdVar);
                r16 = zM40266OXoBRSAa;
                if (!zM40266OXoBRSAa) {
                    i8 = (j2 > j3 ? 1 : (j2 == j3 ? 0 : -1));
                    r16 = i8;
                    if (i8 == 0) {
                        r16 = i8;
                        if (obj.equals(zzxkVarM40393OXoBRSAa.f45073zyhKqkFVOX)) {
                            if (zzxkVar.m41252EcrQTnpuWeUzy()) {
                                zzbdVarMo30948RSAaYbLdHgwGP.m30813YbLdHgwGPDjtfZsN(zzxkVar.f45070EcrQTnpuWeUzy);
                            }
                            r16 = i8;
                            if (zzxkVarM40393OXoBRSAa.m41252EcrQTnpuWeUzy()) {
                                zzbdVarMo30948RSAaYbLdHgwGP.m30813YbLdHgwGPDjtfZsN(zzxkVarM40393OXoBRSAa.f45070EcrQTnpuWeUzy);
                                r16 = i8;
                            }
                        }
                    }
                }
                if (true == z6) {
                    zzxkVarM40393OXoBRSAa = zzxkVar;
                }
                if (zzxkVarM40393OXoBRSAa.m41252EcrQTnpuWeUzy()) {
                    if (zzxkVarM40393OXoBRSAa.equals(zzxkVar)) {
                        jMin = zzmsVar.f44181DjtfZsNJMl;
                    } else {
                        zzbfVar3.mo30948RSAaYbLdHgwGP(zzxkVarM40393OXoBRSAa.f45073zyhKqkFVOX, zzbdVar);
                        if (zzxkVarM40393OXoBRSAa.f45072ixm == zzbdVar.m30807RSAaYb(zzxkVarM40393OXoBRSAa.f45070EcrQTnpuWeUzy)) {
                            zzbdVar.m30808fZsNJMl();
                        }
                        jMin = j4;
                    }
                } else if (zEquals && zzxkVar.m41252EcrQTnpuWeUzy()) {
                    zzaVarM32039zyhKqkFVOX = zzbfVar3.mo30948RSAaYbLdHgwGP(obj, zzbdVar).f29113qkFVOXoBRSAaY.m32039zyhKqkFVOX(zzxkVar.f45070EcrQTnpuWeUzy);
                    long j14 = zzaVarM32039zyhKqkFVOX.f26166lCixm;
                    j5 = zzmsVar.f44185ixm;
                    if (j5 != j || j5 < j4) {
                        i3 = zzaVarM32039zyhKqkFVOX.f26163EcrQTnpuWeUzy;
                        i4 = zzxkVar.f45072ixm;
                        if (i3 > i4 && zzaVarM32039zyhKqkFVOX.f26172oBRSAaY[i4] == 2) {
                            j6 = zzbfVar3.mo30948RSAaYbLdHgwGP(obj, zzbdVar).f29109RSAaYb;
                            if (j6 != j) {
                                jMin = Math.min(j6 - 1, jMin);
                            }
                            j3 = jMin;
                        }
                    }
                }
                if (zzxkVarM40393OXoBRSAa.equals(zzxkVar) || jMin != zzmsVar.f44181DjtfZsNJMl) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (zzbfVar3.mo30793oBRSAaY(obj) == i) {
                    i5 = 4;
                } else {
                    i5 = 3;
                }
                obj2 = zzxkVarM40393OXoBRSAa.f45073zyhKqkFVOX;
                if (obj2.equals(obj) && (i7 = zzxkVarM40393OXoBRSAa.f45070EcrQTnpuWeUzy) != i && zzbfVar3.mo30948RSAaYbLdHgwGP(obj2, zzbdVar).f29113qkFVOXoBRSAaY.m32039zyhKqkFVOX(i7).f26172oBRSAaY[zzxkVarM40393OXoBRSAa.f45072ixm] != 2) {
                    i5 = 0;
                }
                if (z7 || !z) {
                    z8 = false;
                } else {
                    zzbf zzbfVar7 = zzmsVar.f44187zyhKqkFVOX;
                    if (zzbfVar7.m30953qkFVOXoBRSAaY() || zzbfVar7.mo30948RSAaYbLdHgwGP(obj, zzbdVar).f29112jtfZsNJMlC) {
                        z8 = false;
                    } else {
                        z8 = true;
                    }
                }
                jM40291RSAaY = jMin;
                zzxkVar2 = zzxkVarM40393OXoBRSAa;
                i6 = i5;
                r12 = z7;
                z9 = z2;
            } else {
                j4 = 0;
            }
            zEquals = obj.equals(obj);
            if (zEquals) {
                z6 = false;
            } else {
                z6 = false;
            }
            zzbdVarMo30948RSAaYbLdHgwGP = zzbfVar3.mo30948RSAaYbLdHgwGP(obj, zzbdVar);
            r16 = zM40266OXoBRSAa;
            if (!zM40266OXoBRSAa) {
                i8 = (j2 > j3 ? 1 : (j2 == j3 ? 0 : -1));
                r16 = i8;
                if (i8 == 0) {
                    r16 = i8;
                    if (obj.equals(zzxkVarM40393OXoBRSAa.f45073zyhKqkFVOX)) {
                        if (zzxkVar.m41252EcrQTnpuWeUzy()) {
                            zzbdVarMo30948RSAaYbLdHgwGP.m30813YbLdHgwGPDjtfZsN(zzxkVar.f45070EcrQTnpuWeUzy);
                        }
                        r16 = i8;
                        if (zzxkVarM40393OXoBRSAa.m41252EcrQTnpuWeUzy()) {
                            zzbdVarMo30948RSAaYbLdHgwGP.m30813YbLdHgwGPDjtfZsN(zzxkVarM40393OXoBRSAa.f45070EcrQTnpuWeUzy);
                            r16 = i8;
                        }
                    }
                }
            }
            if (true == z6) {
                zzxkVarM40393OXoBRSAa = zzxkVar;
            }
            if (zzxkVarM40393OXoBRSAa.m41252EcrQTnpuWeUzy()) {
                if (zzxkVarM40393OXoBRSAa.equals(zzxkVar)) {
                    jMin = zzmsVar.f44181DjtfZsNJMl;
                } else {
                    zzbfVar3.mo30948RSAaYbLdHgwGP(zzxkVarM40393OXoBRSAa.f45073zyhKqkFVOX, zzbdVar);
                    if (zzxkVarM40393OXoBRSAa.f45072ixm == zzbdVar.m30807RSAaYb(zzxkVarM40393OXoBRSAa.f45070EcrQTnpuWeUzy)) {
                        zzbdVar.m30808fZsNJMl();
                    }
                    jMin = j4;
                }
            } else if (zEquals) {
                zzaVarM32039zyhKqkFVOX = zzbfVar3.mo30948RSAaYbLdHgwGP(obj, zzbdVar).f29113qkFVOXoBRSAaY.m32039zyhKqkFVOX(zzxkVar.f45070EcrQTnpuWeUzy);
                long j15 = zzaVarM32039zyhKqkFVOX.f26166lCixm;
                j5 = zzmsVar.f44185ixm;
                if (j5 != j) {
                    i3 = zzaVarM32039zyhKqkFVOX.f26163EcrQTnpuWeUzy;
                    i4 = zzxkVar.f45072ixm;
                    if (i3 > i4) {
                        j6 = zzbfVar3.mo30948RSAaYbLdHgwGP(obj, zzbdVar).f29109RSAaYb;
                        if (j6 != j) {
                            jMin = Math.min(j6 - 1, jMin);
                        }
                        j3 = jMin;
                    }
                } else {
                    i3 = zzaVarM32039zyhKqkFVOX.f26163EcrQTnpuWeUzy;
                    i4 = zzxkVar.f45072ixm;
                    if (i3 > i4) {
                        j6 = zzbfVar3.mo30948RSAaYbLdHgwGP(obj, zzbdVar).f29109RSAaYb;
                        if (j6 != j) {
                            jMin = Math.min(j6 - 1, jMin);
                        }
                        j3 = jMin;
                    }
                }
            }
            if (zzxkVarM40393OXoBRSAa.equals(zzxkVar)) {
                z7 = true;
            } else {
                z7 = true;
            }
            if (zzbfVar3.mo30793oBRSAaY(obj) == i) {
                i5 = 4;
            } else {
                i5 = 3;
            }
            obj2 = zzxkVarM40393OXoBRSAa.f45073zyhKqkFVOX;
            if (obj2.equals(obj)) {
                i5 = 0;
            }
            if (z7) {
                z8 = false;
            } else {
                z8 = false;
            }
            jM40291RSAaY = jMin;
            zzxkVar2 = zzxkVarM40393OXoBRSAa;
            i6 = i5;
            r12 = z7;
            z9 = z2;
        }
        z4 = z8;
        if (z3) {
            try {
                if (this.f44032SAaYbLdH.f44194oBRSAaY != 1) {
                    m40283lCixm(4);
                }
                m40297ZsNJMlCixm(false, false, false, true);
            } catch (Throwable th2) {
                th = th2;
                zzxk zzxkVar7 = zzxkVar2;
                zzbfVar4 = zzbfVar3;
                zzxkVar3 = zzxkVar7;
                r13 = 0;
                r17 = r12;
                zzms zzmsVar2 = this.f44032SAaYbLdH;
                zzbf zzbfVar8 = zzmsVar2.f44187zyhKqkFVOX;
                zzxk zzxkVar8 = zzmsVar2.f44175EcrQTnpuWeUzy;
                if (true != z4) {
                    j7 = j;
                } else {
                    j7 = jM40291RSAaY;
                }
                zzxkVar4 = zzxkVar3;
                m40335Cixm(zzbfVar4, zzxkVar4, zzbfVar8, zzxkVar8, j7, false);
                if (r17 == 0 || j3 != this.f44032SAaYbLdH.f44185ixm) {
                    if (z4) {
                        j9 = jM40291RSAaY;
                        j8 = j9;
                    } else {
                        j8 = this.f44032SAaYbLdH.f44177RSAaYb;
                        j9 = jM40291RSAaY;
                    }
                    this.f44032SAaYbLdH = m40317zyhK(zzxkVar4, j9, j3, j8, z4, i6);
                }
                m40271vIEcrQTnpuWeU();
                m40307Cixm(zzbfVar4, this.f44032SAaYbLdH.f44187zyhKqkFVOX);
                this.f44032SAaYbLdH = this.f44032SAaYbLdH.m40446RSAaYb(zzbfVar4);
                if (!zzbfVar4.m30953qkFVOXoBRSAaY()) {
                    this.f44041xm = r13;
                }
                m40329JMlC(false);
                this.f44014lCixm.mo34407YbLdHgw(2);
                throw th;
            }
        }
        zzne[] zzneVarArr = this.f44063hKqkFVOX;
        for (int i13 = 0; i13 < 2; i13++) {
            zzneVarArr[i13].m40479OXoBRS(zzbfVar3);
        }
        try {
            if (r12 == 0) {
                try {
                    zzmf zzmfVar = this.f44055VOXoBRSAaYb;
                    long jM40289LdHgwGPDjtfZ2 = zzmfVar.m40384VOXoBRSAa() == null ? j4 : m40289LdHgwGPDjtfZ(zzmfVar.m40384VOXoBRSAa());
                    if (m40292XoBRSAaYbLdHgw()) {
                        try {
                            if (zzmfVar.m40385RSAaY() == null) {
                                jM40289LdHgwGPDjtfZ = j4;
                            } else {
                                jM40289LdHgwGPDjtfZ = m40289LdHgwGPDjtfZ(zzmfVar.m40385RSAaY());
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            zzxkVar3 = zzxkVar2;
                            zzbfVar4 = zzbfVar;
                            r13 = 0;
                            r17 = r12;
                            zzms zzmsVar3 = this.f44032SAaYbLdH;
                            zzbf zzbfVar9 = zzmsVar3.f44187zyhKqkFVOX;
                            zzxk zzxkVar9 = zzmsVar3.f44175EcrQTnpuWeUzy;
                            if (true != z4) {
                                j7 = j;
                            } else {
                                j7 = jM40291RSAaY;
                            }
                            zzxkVar4 = zzxkVar3;
                            m40335Cixm(zzbfVar4, zzxkVar4, zzbfVar9, zzxkVar9, j7, false);
                            if (r17 == 0) {
                                if (z4) {
                                    j9 = jM40291RSAaY;
                                    j8 = j9;
                                } else {
                                    j8 = this.f44032SAaYbLdH.f44177RSAaYb;
                                    j9 = jM40291RSAaY;
                                }
                                this.f44032SAaYbLdH = m40317zyhK(zzxkVar4, j9, j3, j8, z4, i6);
                            } else {
                                if (z4) {
                                    j9 = jM40291RSAaY;
                                    j8 = j9;
                                } else {
                                    j8 = this.f44032SAaYbLdH.f44177RSAaYb;
                                    j9 = jM40291RSAaY;
                                }
                                this.f44032SAaYbLdH = m40317zyhK(zzxkVar4, j9, j3, j8, z4, i6);
                            }
                            m40271vIEcrQTnpuWeU();
                            m40307Cixm(zzbfVar4, this.f44032SAaYbLdH.f44187zyhKqkFVOX);
                            this.f44032SAaYbLdH = this.f44032SAaYbLdH.m40446RSAaYb(zzbfVar4);
                            if (!zzbfVar4.m30953qkFVOXoBRSAaY()) {
                                this.f44041xm = r13;
                            }
                            m40329JMlC(false);
                            this.f44014lCixm.mo34407YbLdHgw(2);
                            throw th;
                        }
                    } else {
                        jM40289LdHgwGPDjtfZ = j4;
                    }
                    z = z4;
                    r16 = r12;
                    z4 = z4;
                    r12 = 0;
                    try {
                        int iM40386XoBRSAaYbLdHgw = zzmfVar.m40386XoBRSAaYbLdHgw(zzbfVar, this.f44044qkFVOXoB, jM40289LdHgwGPDjtfZ2, jM40289LdHgwGPDjtfZ);
                        zzbfVar3 = zzbfVar;
                        if ((iM40386XoBRSAaYbLdHgw & 1) != 0) {
                            m40328OXoBRSAaYbL(false);
                            r14 = r12;
                            r18 = r16;
                        } else {
                            r14 = r12;
                            r18 = r16;
                            if ((iM40386XoBRSAaYbLdHgw & 2) != 0) {
                                m40285zyhKq();
                                r14 = r12;
                                r18 = r16;
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        zzbfVar3 = zzbfVar;
                        zzxk zzxkVar10 = zzxkVar2;
                        zzbfVar4 = zzbfVar3;
                        zzxkVar3 = zzxkVar10;
                        z4 = z;
                        r13 = r12;
                        r17 = r16;
                        zzms zzmsVar4 = this.f44032SAaYbLdH;
                        zzbf zzbfVar10 = zzmsVar4.f44187zyhKqkFVOX;
                        zzxk zzxkVar11 = zzmsVar4.f44175EcrQTnpuWeUzy;
                        if (true != z4) {
                            j7 = j;
                        } else {
                            j7 = jM40291RSAaY;
                        }
                        zzxkVar4 = zzxkVar3;
                        m40335Cixm(zzbfVar4, zzxkVar4, zzbfVar10, zzxkVar11, j7, false);
                        if (r17 == 0) {
                            if (z4) {
                                j9 = jM40291RSAaY;
                                j8 = j9;
                            } else {
                                j8 = this.f44032SAaYbLdH.f44177RSAaYb;
                                j9 = jM40291RSAaY;
                            }
                            this.f44032SAaYbLdH = m40317zyhK(zzxkVar4, j9, j3, j8, z4, i6);
                        } else {
                            if (z4) {
                                j9 = jM40291RSAaY;
                                j8 = j9;
                            } else {
                                j8 = this.f44032SAaYbLdH.f44177RSAaYb;
                                j9 = jM40291RSAaY;
                            }
                            this.f44032SAaYbLdH = m40317zyhK(zzxkVar4, j9, j3, j8, z4, i6);
                        }
                        m40271vIEcrQTnpuWeU();
                        m40307Cixm(zzbfVar4, this.f44032SAaYbLdH.f44187zyhKqkFVOX);
                        this.f44032SAaYbLdH = this.f44032SAaYbLdH.m40446RSAaYb(zzbfVar4);
                        if (!zzbfVar4.m30953qkFVOXoBRSAaY()) {
                            this.f44041xm = r13;
                        }
                        m40329JMlC(false);
                        this.f44014lCixm.mo34407YbLdHgw(2);
                        throw th;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    zzbfVar3 = zzbfVar;
                    z = z4;
                    r16 = r12;
                    z4 = z4;
                    r12 = 0;
                }
            } else {
                z = z4;
                ?? r19 = r12;
                z4 = z4;
                Object obj7 = null;
                r14 = obj7;
                r18 = r19;
                if (!zzbfVar3.m30953qkFVOXoBRSAaY()) {
                    zzmf zzmfVar2 = this.f44055VOXoBRSAaYb;
                    for (zzmc zzmcVarM40398EcrQTnpuWeUz = zzmfVar2.m40398EcrQTnpuWeUz(); zzmcVarM40398EcrQTnpuWeUz != null; zzmcVarM40398EcrQTnpuWeUz = zzmcVarM40398EcrQTnpuWeUz.m40353EcrQTnpuWeU()) {
                        if (zzmcVarM40398EcrQTnpuWeUz.f44095qkFVOXoBRSAaY.f44103zyhKqkFVOX.equals(zzxkVar2)) {
                            zzmcVarM40398EcrQTnpuWeUz.f44095qkFVOXoBRSAaY = zzmfVar2.m40389eUzyhK(zzbfVar3, zzmcVarM40398EcrQTnpuWeUz.f44095qkFVOXoBRSAaY);
                            zzmcVarM40398EcrQTnpuWeUz.m40357DjtfZsNJMl();
                        }
                    }
                    jM40291RSAaY = m40291RSAaY(zzxkVar2, jM40291RSAaY, z9);
                    r14 = obj7;
                    r18 = r19;
                }
            }
            zzms zzmsVar5 = this.f44032SAaYbLdH;
            zzxk zzxkVar12 = zzxkVar2;
            m40335Cixm(zzbfVar3, zzxkVar12, zzmsVar5.f44187zyhKqkFVOX, zzmsVar5.f44175EcrQTnpuWeUzy, true != z4 ? j : jM40291RSAaY, false);
            zzbf zzbfVar11 = zzbfVar3;
            if (r18 != 0 || j3 != this.f44032SAaYbLdH.f44185ixm) {
                if (z) {
                    j11 = jM40291RSAaY;
                    j10 = j11;
                } else {
                    j10 = this.f44032SAaYbLdH.f44177RSAaYb;
                    j11 = jM40291RSAaY;
                }
                this.f44032SAaYbLdH = m40317zyhK(zzxkVar12, j11, j3, j10, z, i6);
            }
            m40271vIEcrQTnpuWeU();
            m40307Cixm(zzbfVar11, this.f44032SAaYbLdH.f44187zyhKqkFVOX);
            this.f44032SAaYbLdH = this.f44032SAaYbLdH.m40446RSAaYb(zzbfVar11);
            if (!zzbfVar11.m30953qkFVOXoBRSAaY()) {
                this.f44041xm = r14;
            }
            m40329JMlC(false);
            this.f44014lCixm.mo34407YbLdHgw(2);
        } catch (Throwable th6) {
            th = th6;
        }
    }

    /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ, reason: contains not printable characters */
    public final /* synthetic */ void m40323Cixm(int i, boolean z) {
        this.f44056Cixm.mo40531EcrQTnpuWeU(i, this.f44063hKqkFVOX[i].m40487zyhKqkFVO(), z);
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final long m40324AaYbLdHgwGPDjtfZ(zzbf zzbfVar, Object obj, long j) {
        int i = zzbfVar.mo30948RSAaYbLdHgwGP(obj, this.f44028XoBRSAaYbLdHgw).f29110ixm;
        zzbe zzbeVar = this.f44040Cixm;
        zzbfVar.mo30788EcrQTnpuWeUzy(i, zzbeVar, 0L);
        if (zzbeVar.f29159oBRSAaY == -9223372036854775807L || !zzbeVar.m30876EcrQTnpuWeUzy() || !zzbeVar.f29153puWeUzyhK) {
            return -9223372036854775807L;
        }
        long j2 = zzbeVar.f29157jtfZsNJMlC;
        String str = zzfl.f39469zyhKqkFVOX;
        return zzfl.m35679zyhKq((j2 == -9223372036854775807L ? System.currentTimeMillis() : j2 + SystemClock.elapsedRealtime()) - zzbeVar.f29159oBRSAaY) - j;
    }

    /* JADX INFO: renamed from: 㤲H㖉ì㜮gᳳwᥰáネGኔPፄDჂj㵸Çᖽt㟷âᔟÛⲠfᑲÁᅙà㹠Zみè㾎Ùᄃs㡪N㕄J㚖ÀけðⅤMᙵé㗯ú㫻l㡰þてùᖱòⳮÿ, reason: contains not printable characters */
    public final /* synthetic */ zzmc m40325HgwGPDjtfZsNJMl(zzmd zzmdVar, long j) {
        zzabl zzablVarMo32608ixm = this.f44057jtfZsNJMlC.mo32608ixm(this.f44036YbLdHgwGPDjtfZsN);
        long j2 = this.f44053Cixm.f43876zyhKqkFVOX;
        zzabi zzabiVar = this.f44048LdHgwGPDjtfZsNJM;
        zzmr zzmrVar = this.f44039sNJMlCixm;
        return new zzmc(this.f44042EcrQTnpuWeUz, j, this.f44027RSAaY, zzablVarMo32608ixm, zzmrVar, zzmdVar, zzabiVar, -9223372036854775807L);
    }

    @Override // com.google.android.gms.internal.ads.zzcc
    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
    public final void mo32126jtfZsNJMlC(float f) {
        this.f44014lCixm.mo34407YbLdHgw(34);
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final void m40326xm(zzav zzavVar) {
        this.f44014lCixm.mo34402OXoBRS(16);
        this.f44035OXoBRSAa.mo40177YbLdHgwGPDjtfZsN(zzavVar);
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m40327qkFVOXoBRSAaY(IOException iOException, int i) {
        zzmf zzmfVar = this.f44055VOXoBRSAaYb;
        zzjk zzjkVarM40183zyhKqkFVOX = zzjk.m40183zyhKqkFVOX(iOException, i);
        zzmc zzmcVarM40398EcrQTnpuWeUz = zzmfVar.m40398EcrQTnpuWeUz();
        if (zzmcVarM40398EcrQTnpuWeUz != null) {
            zzjkVarM40183zyhKqkFVOX = zzjkVarM40183zyhKqkFVOX.m40184RSAaYb(zzmcVarM40398EcrQTnpuWeUz.f44095qkFVOXoBRSAaY.f44103zyhKqkFVOX);
        }
        zzeg.m34740jtfZsNJMlC("ExoPlayerImplInternal", "Playback error", zzjkVarM40183zyhKqkFVOX);
        m40277lCixm(false, false);
        this.f44032SAaYbLdH = this.f44032SAaYbLdH.m40451jtfZsNJMlC(zzjkVarM40183zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public final void m40328OXoBRSAaYbL(boolean z) throws zzjk {
        zzxk zzxkVar = this.f44055VOXoBRSAaYb.m40398EcrQTnpuWeUz().f44095qkFVOXoBRSAaY.f44103zyhKqkFVOX;
        long jM40320LdHgwGPDjtfZsNJM = m40320LdHgwGPDjtfZsNJM(zzxkVar, this.f44032SAaYbLdH.f44181DjtfZsNJMl, true, false);
        if (jM40320LdHgwGPDjtfZsNJM != this.f44032SAaYbLdH.f44181DjtfZsNJMl) {
            zzms zzmsVar = this.f44032SAaYbLdH;
            this.f44032SAaYbLdH = m40317zyhK(zzxkVar, jM40320LdHgwGPDjtfZsNJM, zzmsVar.f44185ixm, zzmsVar.f44177RSAaYb, z, 5);
        }
    }

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public final void m40329JMlC(boolean z) {
        zzmc zzmcVarM40404AaYbLdHgwGPDjtfZ = this.f44055VOXoBRSAaYb.m40404AaYbLdHgwGPDjtfZ();
        zzxk zzxkVar = zzmcVarM40404AaYbLdHgwGPDjtfZ == null ? this.f44032SAaYbLdH.f44175EcrQTnpuWeUzy : zzmcVarM40404AaYbLdHgwGPDjtfZ.f44095qkFVOXoBRSAaY.f44103zyhKqkFVOX;
        boolean zEquals = this.f44032SAaYbLdH.f44188YbLdHgwGPDjtfZsN.equals(zzxkVar);
        if (!zEquals) {
            this.f44032SAaYbLdH = this.f44032SAaYbLdH.m40450puWeUzyhK(zzxkVar);
        }
        zzms zzmsVar = this.f44032SAaYbLdH;
        zzmsVar.f44193zyhKqkFVOX = zzmcVarM40404AaYbLdHgwGPDjtfZ == null ? zzmsVar.f44181DjtfZsNJMl : zzmcVarM40404AaYbLdHgwGPDjtfZ.m40366jtfZsNJMlC();
        this.f44032SAaYbLdH.f44192OXoBRSAaYbL = m40278EcrQTnpuW();
        if ((!zEquals || z) && zzmcVarM40404AaYbLdHgwGPDjtfZ != null && zzmcVarM40404AaYbLdHgwGPDjtfZ.f44096oBRSAaY) {
            m40281x30d4d93a(zzmcVarM40404AaYbLdHgwGPDjtfZ.f44095qkFVOXoBRSAaY.f44103zyhKqkFVOX, zzmcVarM40404AaYbLdHgwGPDjtfZ.m40370zyhKqkFVOX(), zzmcVarM40404AaYbLdHgwGPDjtfZ.m40369OXoBRSAaYbL());
        }
    }

    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ, reason: contains not printable characters */
    public final boolean m40330Cixm(Object obj, long j) {
        if (this.f44020Cixm || !this.f44024EcrQTnpuWeU.getThread().isAlive()) {
            return true;
        }
        zzds zzdsVar = new zzds(this.f44021OXoBRS);
        this.f44014lCixm.mo34410YbLdHgwGPDjtfZsN(30, new Pair(obj, zzdsVar)).mo34369zyhKqkFVOX();
        if (j != -9223372036854775807L) {
            return zzdsVar.m34176oBRSAaY(j);
        }
        return true;
    }

    /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s, reason: contains not printable characters */
    public final Looper m40331bLdHgwGPDjtfZs() {
        return this.f44024EcrQTnpuWeU;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final void m40332zyhKqkFVOX(boolean z, int i, int i2, int i3) {
        boolean z2;
        if (!z) {
            z2 = false;
        } else if (i != -1) {
            z2 = true;
        } else {
            i = -1;
            z2 = false;
        }
        if (i == -1) {
            i3 = 2;
        } else if (i3 == 2) {
            i3 = 1;
        }
        boolean z3 = this.f44008vIEcrQTnpuWeU;
        if (i == 0) {
            i2 = 1;
        } else if (i2 == 1) {
            i2 = z3 ? 4 : 0;
        }
        zzms zzmsVar = this.f44032SAaYbLdH;
        if (zzmsVar.f44176DjtfZs == z2 && zzmsVar.f44189zyhKq == i2 && zzmsVar.f44183qkFVOXoB == i3) {
            return;
        }
        this.f44032SAaYbLdH = zzmsVar.m40448lCixm(z2, i3, i2);
        m40313YbLdHgw(false, false);
        zzmf zzmfVar = this.f44055VOXoBRSAaYb;
        for (zzmc zzmcVarM40398EcrQTnpuWeUz = zzmfVar.m40398EcrQTnpuWeUz(); zzmcVarM40398EcrQTnpuWeUz != null; zzmcVarM40398EcrQTnpuWeUz = zzmcVarM40398EcrQTnpuWeUz.m40353EcrQTnpuWeU()) {
            for (zzaba zzabaVar : zzmcVarM40398EcrQTnpuWeUz.m40369OXoBRSAaYbL().f26287ixm) {
            }
        }
        if (!m40284AaYbLdH()) {
            m40309ixm();
            m40294lCixm();
            boolean z4 = this.f44032SAaYbLdH.f44179EcrQTnpuWeU;
            zzmfVar.m40392DjtfZsNJMl(this.f44044qkFVOXoB);
            return;
        }
        int i4 = this.f44032SAaYbLdH.f44194oBRSAaY;
        if (i4 == 3) {
            this.f44035OXoBRSAa.m40176zyhKqkFVOX();
            m40300DjtfZsNJMl();
            this.f44014lCixm.mo34407YbLdHgw(2);
        } else if (i4 == 2) {
            this.f44014lCixm.mo34407YbLdHgw(2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzadr
    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
    public final void mo29040oBRSAaY(long j, long j2, zzv zzvVar, MediaFormat mediaFormat) {
        if (this.f44016) {
            this.f44014lCixm.mo34404x6428a58a(37).mo34369zyhKqkFVOX();
        }
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public final void m40333Cixm() throws zzjk {
        zzabi zzabiVarM40364YbLdHgwGPDjtfZsN;
        zzabi zzabiVar;
        boolean z;
        zzlu zzluVar;
        int i;
        zzji zzjiVar = this.f44035OXoBRSAa;
        float f = zzjiVar.mo40175puWeUzyhK().f28482zyhKqkFVOX;
        zzmf zzmfVar = this.f44055VOXoBRSAaYb;
        zzmc zzmcVarM40398EcrQTnpuWeUz = zzmfVar.m40398EcrQTnpuWeUz();
        zzmc zzmcVarM40384VOXoBRSAa = zzmfVar.m40384VOXoBRSAa();
        zzabi zzabiVar2 = null;
        boolean z2 = true;
        loop0: while (true) {
            if (zzmcVarM40398EcrQTnpuWeUz == null || !zzmcVarM40398EcrQTnpuWeUz.f44096oBRSAaY) {
                return;
            }
            zzms zzmsVar = this.f44032SAaYbLdH;
            zzabiVarM40364YbLdHgwGPDjtfZsN = zzmcVarM40398EcrQTnpuWeUz.m40364YbLdHgwGPDjtfZsN(f, zzmsVar.f44187zyhKqkFVOX, zzmsVar.f44176DjtfZs);
            zzabiVar = zzmcVarM40398EcrQTnpuWeUz == zzmfVar.m40398EcrQTnpuWeUz() ? zzabiVarM40364YbLdHgwGPDjtfZsN : zzabiVar2;
            zzabi zzabiVarM40369OXoBRSAaYbL = zzmcVarM40398EcrQTnpuWeUz.m40369OXoBRSAaYbL();
            z = false;
            if (zzabiVarM40369OXoBRSAaYbL == null) {
                break;
            }
            zzaba[] zzabaVarArr = zzabiVarM40364YbLdHgwGPDjtfZsN.f26287ixm;
            if (zzabiVarM40369OXoBRSAaYbL.f26287ixm.length != zzabaVarArr.length) {
                break;
            }
            for (int i2 = 0; i2 < zzabaVarArr.length; i2++) {
                if (!zzabiVarM40364YbLdHgwGPDjtfZsN.m28962EcrQTnpuWeUzy(zzabiVarM40369OXoBRSAaYbL, i2)) {
                    break loop0;
                }
            }
            if (zzmcVarM40398EcrQTnpuWeUz != zzmcVarM40384VOXoBRSAa) {
                z = true;
            }
            z2 &= z;
            zzmcVarM40398EcrQTnpuWeUz = zzmcVarM40398EcrQTnpuWeUz.m40353EcrQTnpuWeU();
            zzabiVar2 = zzabiVar;
        }
        if (z2) {
            zzmc zzmcVarM40398EcrQTnpuWeUz2 = zzmfVar.m40398EcrQTnpuWeUz();
            int iM40378lCixm = zzmfVar.m40378lCixm(zzmcVarM40398EcrQTnpuWeUz2) & 1;
            zzne[] zzneVarArr = this.f44063hKqkFVOX;
            boolean[] zArr = new boolean[2];
            zzabiVar.getClass();
            long jM40359qkFVOXoB = zzmcVarM40398EcrQTnpuWeUz2.m40359qkFVOXoB(zzabiVar, this.f44032SAaYbLdH.f44181DjtfZsNJMl, 1 == iM40378lCixm, zArr);
            zzms zzmsVar2 = this.f44032SAaYbLdH;
            if (zzmsVar2.f44194oBRSAaY != 4 && jM40359qkFVOXoB != zzmsVar2.f44181DjtfZsNJMl) {
                z = true;
            }
            zzms zzmsVar3 = this.f44032SAaYbLdH;
            i = 2;
            zzluVar = this;
            zzluVar.f44032SAaYbLdH = m40317zyhK(zzmsVar3.f44175EcrQTnpuWeUzy, jM40359qkFVOXoB, zzmsVar3.f44185ixm, zzmsVar3.f44177RSAaYb, z, 5);
            if (z) {
                zzluVar.m40334jtfZsNJMlC(jM40359qkFVOXoB, true);
            }
            zzluVar.m40285zyhKq();
            boolean[] zArr2 = new boolean[2];
            for (int i3 = 0; i3 < 2; i3++) {
                int iM40517jtfZsNJMlC = zzneVarArr[i3].m40517jtfZsNJMlC();
                zArr2[i3] = zzneVarArr[i3].m40496qkFVOXoB();
                zzneVarArr[i3].m40475RSAaYb(zzmcVarM40398EcrQTnpuWeUz2.f44089ixm[i3], zzjiVar, zzluVar.f44044qkFVOXoB, zArr[i3]);
                if (iM40517jtfZsNJMlC - zzneVarArr[i3].m40517jtfZsNJMlC() > 0) {
                    zzluVar.m40299sNJMlCixm(i3, false);
                }
                zzluVar.f44061oBRSAaYb -= iM40517jtfZsNJMlC - zzneVarArr[i3].m40517jtfZsNJMlC();
            }
            zzluVar.m40273RSAaYbLdHg(zArr2, zzluVar.f44044qkFVOXoB);
            zzmcVarM40398EcrQTnpuWeUz2.f44090puWeUzyhK = true;
        } else {
            zzluVar = this;
            i = 2;
            zzmfVar.m40378lCixm(zzmcVarM40398EcrQTnpuWeUz);
            if (zzmcVarM40398EcrQTnpuWeUz.f44096oBRSAaY) {
                long jMax = Math.max(zzmcVarM40398EcrQTnpuWeUz.f44095qkFVOXoBRSAaY.f44097EcrQTnpuWeUzy, zzluVar.f44044qkFVOXoB - zzmcVarM40398EcrQTnpuWeUz.m40363zyhKqkFVOX());
                if (zzluVar.f44050ixm && zzluVar.m40292XoBRSAaYbLdHgw() && zzmfVar.m40385RSAaY() == zzmcVarM40398EcrQTnpuWeUz) {
                    zzluVar.m40285zyhKq();
                }
                zzmcVarM40398EcrQTnpuWeUz.m40350DjtfZs(zzabiVarM40364YbLdHgwGPDjtfZsN, jMax, false);
            }
        }
        zzluVar.m40329JMlC(true);
        if (zzluVar.f44032SAaYbLdH.f44194oBRSAaY != 4) {
            zzluVar.m40321MlCixm();
            zzluVar.m40294lCixm();
            zzluVar.f44014lCixm.mo34407YbLdHgw(i);
        }
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final void m40334jtfZsNJMlC(long j, boolean z) {
        zzmc zzmcVarM40398EcrQTnpuWeUz = this.f44055VOXoBRSAaYb.m40398EcrQTnpuWeUz();
        long jM40363zyhKqkFVOX = j + (zzmcVarM40398EcrQTnpuWeUz == null ? 1000000000000L : zzmcVarM40398EcrQTnpuWeUz.m40363zyhKqkFVOX());
        this.f44044qkFVOXoB = jM40363zyhKqkFVOX;
        this.f44035OXoBRSAa.m40174ixm(jM40363zyhKqkFVOX);
        zzne[] zzneVarArr = this.f44063hKqkFVOX;
        for (int i = 0; i < 2; i++) {
            zzneVarArr[i].m40514oBRSAaY(zzmcVarM40398EcrQTnpuWeUz, this.f44044qkFVOXoB, z);
        }
        for (zzmc zzmcVarM40398EcrQTnpuWeUz2 = r0.m40398EcrQTnpuWeUz(); zzmcVarM40398EcrQTnpuWeUz2 != null; zzmcVarM40398EcrQTnpuWeUz2 = zzmcVarM40398EcrQTnpuWeUz2.m40353EcrQTnpuWeU()) {
            for (zzaba zzabaVar : zzmcVarM40398EcrQTnpuWeUz2.m40369OXoBRSAaYbL().f26287ixm) {
            }
        }
    }

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public final void m40335Cixm(zzbf zzbfVar, zzxk zzxkVar, zzbf zzbfVar2, zzxk zzxkVar2, long j, boolean z) {
        if (!m40340hKqkFVOX(zzbfVar, zzxkVar)) {
            zzav zzavVar = zzxkVar.m41252EcrQTnpuWeUzy() ? zzav.f28479RSAaYb : this.f44032SAaYbLdH.f44182RSAaYbLdHgwGP;
            if (this.f44035OXoBRSAa.mo40175puWeUzyhK().equals(zzavVar)) {
                return;
            }
            m40326xm(zzavVar);
            m40304Cixm(this.f44032SAaYbLdH.f44182RSAaYbLdHgwGP, zzavVar.f28482zyhKqkFVOX, false, false);
            return;
        }
        Object obj = zzxkVar.f45073zyhKqkFVOX;
        zzbd zzbdVar = this.f44028XoBRSAaYbLdHgw;
        int i = zzbfVar.mo30948RSAaYbLdHgwGP(obj, zzbdVar).f29110ixm;
        zzbe zzbeVar = this.f44040Cixm;
        zzbfVar.mo30788EcrQTnpuWeUzy(i, zzbeVar, 0L);
        zzjd zzjdVar = this.f44051HgwGPDjtfZsNJMl;
        zzaf zzafVar = zzbeVar.f29150lCixm;
        String str = zzfl.f39469zyhKqkFVOX;
        zzjdVar.m40153zyhKqkFVOX(zzafVar);
        if (j != -9223372036854775807L) {
            zzjdVar.m40150EcrQTnpuWeUzy(m40324AaYbLdHgwGPDjtfZ(zzbfVar, obj, j));
            return;
        }
        if (!Objects.equals(!zzbfVar2.m30953qkFVOXoBRSAaY() ? zzbfVar2.mo30788EcrQTnpuWeUzy(zzbfVar2.mo30948RSAaYbLdHgwGP(zzxkVar2.f45073zyhKqkFVOX, zzbdVar).f29110ixm, zzbeVar, 0L).f29154zyhKqkFVOX : null, zzbeVar.f29154zyhKqkFVOX) || z) {
            zzjdVar.m40150EcrQTnpuWeUzy(-9223372036854775807L);
        }
    }

    /* JADX WARN: Code duplicated, block: B:119:0x0218 A[LOOP:9: B:118:0x0216->B:119:0x0218, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:185:0x0324  */
    /* JADX WARN: Code duplicated, block: B:63:0x0108 A[EDGE_INSN: B:63:0x0108->B:139:0x025d BREAK  A[LOOP:6: B:72:0x0128->B:76:0x0134]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public final void m40336tfZsNJMlCixm() throws zzjk {
        int i;
        int i2;
        boolean z;
        zzmc zzmcVarM40398EcrQTnpuWeUz;
        zzmc zzmcVarM40353EcrQTnpuWeU;
        boolean z2;
        zzne[] zzneVarArr;
        zzmc zzmcVarM40385RSAaY;
        zzmd zzmdVarM40388lCixm;
        if (this.f44032SAaYbLdH.f44187zyhKqkFVOX.m30953qkFVOXoBRSAaY() || !this.f44039sNJMlCixm.m40421EcrQTnpuWeUzy()) {
            return;
        }
        zzmf zzmfVar = this.f44055VOXoBRSAaYb;
        zzmfVar.m40392DjtfZsNJMl(this.f44044qkFVOXoB);
        if (zzmfVar.m40396ixm() && (zzmdVarM40388lCixm = zzmfVar.m40388lCixm(this.f44044qkFVOXoB, this.f44032SAaYbLdH)) != null) {
            zzmc zzmcVarM40406xm = zzmfVar.m40406xm(zzmdVarM40388lCixm);
            if (!zzmcVarM40406xm.f44083RSAaYb) {
                zzmcVarM40406xm.m40360ixm(this, zzmdVarM40388lCixm.f44097EcrQTnpuWeUzy);
            } else if (zzmcVarM40406xm.f44096oBRSAaY) {
                this.f44014lCixm.mo34410YbLdHgwGPDjtfZsN(8, zzmcVarM40406xm.f44091zyhKqkFVOX).mo34369zyhKqkFVOX();
            }
            if (zzmfVar.m40398EcrQTnpuWeUz() == zzmcVarM40406xm) {
                m40334jtfZsNJMlC(zzmdVarM40388lCixm.f44097EcrQTnpuWeUzy, true);
            }
            m40329JMlC(false);
        }
        if (this.f44012hKqkFVOXoB) {
            this.f44012hKqkFVOXoB = m40269VOXoBRSAaYb(zzmfVar.m40404AaYbLdHgwGPDjtfZ());
            m40296SAaYbLdH();
        } else {
            m40321MlCixm();
        }
        if (!this.f44030kFVOXoBRSAaY && this.f44050ixm && !this.f44054bLdHgwGPDjtfZs && !m40292XoBRSAaYbLdHgw() && (zzmcVarM40385RSAaY = zzmfVar.m40385RSAaY()) != null && zzmcVarM40385RSAaY == zzmfVar.m40384VOXoBRSAa() && zzmcVarM40385RSAaY.m40353EcrQTnpuWeU() != null && zzmcVarM40385RSAaY.m40353EcrQTnpuWeU().f44096oBRSAaY && m40339jtfZsNJMl(zzmcVarM40385RSAaY.m40353EcrQTnpuWeU()) <= 10000000) {
            zzmfVar.m40411jtfZsNJMlC();
            zzmc zzmcVarM40385RSAaY2 = zzmfVar.m40385RSAaY();
            if (zzmcVarM40385RSAaY2 != null) {
                zzabi zzabiVarM40369OXoBRSAaYbL = zzmcVarM40385RSAaY2.m40369OXoBRSAaYbL();
                int i3 = 0;
                while (true) {
                    zzne[] zzneVarArr2 = this.f44063hKqkFVOX;
                    if (i3 >= 2) {
                        break;
                    }
                    if (zzabiVarM40369OXoBRSAaYbL.m28963zyhKqkFVOX(i3) && zzneVarArr2[i3].m40483VOXoBRSAa() && !zzneVarArr2[i3].m40506LdHgwGPDjtfZsNJM()) {
                        zzneVarArr2[i3].m40485RSAaY();
                        m40293kFVOXoBRSAaY(zzmcVarM40385RSAaY2, i3, false, zzmcVarM40385RSAaY2.m40361ixm());
                    }
                    i3++;
                }
                if (m40292XoBRSAaYbLdHgw()) {
                    this.f44009yhKqkFVOX = zzmcVarM40385RSAaY2.f44091zyhKqkFVOX.mo41215jtfZsNJMlC();
                    if (!zzmcVarM40385RSAaY2.m40351RSAaYb()) {
                        zzmfVar.m40378lCixm(zzmcVarM40385RSAaY2);
                        m40329JMlC(false);
                        m40321MlCixm();
                    }
                }
            }
        }
        zzmc zzmcVarM40384VOXoBRSAa = zzmfVar.m40384VOXoBRSAa();
        if (zzmcVarM40384VOXoBRSAa == null) {
            i = 1;
            break;
        }
        if (zzmcVarM40384VOXoBRSAa.m40353EcrQTnpuWeU() != null && !this.f44030kFVOXoBRSAaY) {
            zzmc zzmcVarM40384VOXoBRSAa2 = zzmfVar.m40384VOXoBRSAa();
            if (!zzmcVarM40384VOXoBRSAa2.f44096oBRSAaY) {
                i = 1;
                break;
            }
            int i4 = 0;
            while (true) {
                zzne[] zzneVarArr3 = this.f44063hKqkFVOX;
                if (i4 >= 2) {
                    if ((!m40292XoBRSAaYbLdHgw() || zzmfVar.m40385RSAaY() != zzmfVar.m40384VOXoBRSAa()) && ((zzmcVarM40384VOXoBRSAa.m40353EcrQTnpuWeU().f44096oBRSAaY || this.f44044qkFVOXoB >= zzmcVarM40384VOXoBRSAa.m40353EcrQTnpuWeU().m40361ixm()) && (!zzmcVarM40384VOXoBRSAa.m40353EcrQTnpuWeU().f44096oBRSAaY || m40339jtfZsNJMl(zzmcVarM40384VOXoBRSAa.m40353EcrQTnpuWeU()) <= 10000000))) {
                        zzabi zzabiVarM40369OXoBRSAaYbL2 = zzmcVarM40384VOXoBRSAa.m40369OXoBRSAaYbL();
                        zzmc zzmcVarM40402LdHgwGPDjtfZsNJM = zzmfVar.m40402LdHgwGPDjtfZsNJM();
                        zzabi zzabiVarM40369OXoBRSAaYbL3 = zzmcVarM40402LdHgwGPDjtfZsNJM.m40369OXoBRSAaYbL();
                        zzbf zzbfVar = this.f44032SAaYbLdH.f44187zyhKqkFVOX;
                        i = 1;
                        m40335Cixm(zzbfVar, zzmcVarM40402LdHgwGPDjtfZsNJM.f44095qkFVOXoBRSAaY.f44103zyhKqkFVOX, zzbfVar, zzmcVarM40384VOXoBRSAa.f44095qkFVOXoBRSAaY.f44103zyhKqkFVOX, -9223372036854775807L, false);
                        if (zzmcVarM40402LdHgwGPDjtfZsNJM.f44096oBRSAaY && (((z = this.f44050ixm) && this.f44009yhKqkFVOX != -9223372036854775807L) || zzmcVarM40402LdHgwGPDjtfZsNJM.f44091zyhKqkFVOX.mo41215jtfZsNJMlC() != -9223372036854775807L)) {
                            this.f44009yhKqkFVOX = -9223372036854775807L;
                            if (z && !this.f44054bLdHgwGPDjtfZs) {
                                int i5 = 0;
                                while (true) {
                                    if (i5 >= 2) {
                                        for (i2 = 0; i2 < 2; i2++) {
                                            zzneVarArr3[i2].m40498Cixm(zzabiVarM40369OXoBRSAaYbL2, zzabiVarM40369OXoBRSAaYbL3, zzmcVarM40402LdHgwGPDjtfZsNJM.m40361ixm());
                                        }
                                        break;
                                        break;
                                    }
                                    if (zzabiVarM40369OXoBRSAaYbL3.m28963zyhKqkFVOX(i5)) {
                                        zzneVarArr3[i5].m40487zyhKqkFVO();
                                        zzaba[] zzabaVarArr = zzabiVarM40369OXoBRSAaYbL3.f26287ixm;
                                        if (zzas.m30063RSAaYb(zzabaVarArr[i5].zzc().f44838EcrQTnpuWeU, zzabaVarArr[i5].zzc().f44861YbLdHgwGPDjtfZsN) || zzneVarArr3[i5].m40506LdHgwGPDjtfZsNJM()) {
                                        }
                                    }
                                    i5++;
                                }
                            }
                            long jM40361ixm = zzmcVarM40402LdHgwGPDjtfZsNJM.m40361ixm();
                            for (int i6 = 0; i6 < 2; i6++) {
                                zzneVarArr3[i6].m40486XoBRSAaYbLdHgw(jM40361ixm);
                            }
                            if (!zzmcVarM40402LdHgwGPDjtfZsNJM.m40351RSAaYb()) {
                                zzmfVar.m40378lCixm(zzmcVarM40402LdHgwGPDjtfZsNJM);
                                m40329JMlC(false);
                                m40321MlCixm();
                                break;
                            }
                            break;
                        }
                        while (i2 < 2) {
                            zzneVarArr3[i2].m40498Cixm(zzabiVarM40369OXoBRSAaYbL2, zzabiVarM40369OXoBRSAaYbL3, zzmcVarM40402LdHgwGPDjtfZsNJM.m40361ixm());
                        }
                        break;
                    }
                } else if (zzneVarArr3[i4].m40481zyhKq(zzmcVarM40384VOXoBRSAa2)) {
                    i4++;
                }
                i = 1;
                break;
            }
        } else {
            i = 1;
            if (zzmcVarM40384VOXoBRSAa.f44095qkFVOXoBRSAaY.f44104YbLdHgwGPDjtfZsN || this.f44030kFVOXoBRSAaY) {
                zzne[] zzneVarArr4 = this.f44063hKqkFVOX;
                for (int i7 = 0; i7 < 2; i7++) {
                    zzne zzneVar = zzneVarArr4[i7];
                    if (zzneVar.m40515VOXoBRSAaYb(zzmcVarM40384VOXoBRSAa) && zzneVar.m40490ZsNJMlCixm(zzmcVarM40384VOXoBRSAa)) {
                        long j = zzmcVarM40384VOXoBRSAa.f44095qkFVOXoBRSAaY.f44105jtfZsNJMlC;
                        zzneVar.m40482EcrQTnpuWeU(zzmcVarM40384VOXoBRSAa, (j == -9223372036854775807L || j == Long.MIN_VALUE) ? -9223372036854775807L : zzmcVarM40384VOXoBRSAa.m40363zyhKqkFVOX() + j);
                    }
                }
            }
        }
        zzmc zzmcVarM40384VOXoBRSAa3 = zzmfVar.m40384VOXoBRSAa();
        if (zzmcVarM40384VOXoBRSAa3 != null && zzmfVar.m40398EcrQTnpuWeUz() != zzmcVarM40384VOXoBRSAa3 && !zzmcVarM40384VOXoBRSAa3.f44090puWeUzyhK) {
            zzmc zzmcVarM40384VOXoBRSAa4 = zzmfVar.m40384VOXoBRSAa();
            zzabi zzabiVarM40369OXoBRSAaYbL4 = zzmcVarM40384VOXoBRSAa4.m40369OXoBRSAaYbL();
            int i8 = i;
            int i9 = 0;
            while (true) {
                zzneVarArr = this.f44063hKqkFVOX;
                if (i9 >= 2) {
                    break;
                }
                int iM40517jtfZsNJMlC = zzneVarArr[i9].m40517jtfZsNJMlC();
                int iM40503puWeUzyhK = zzneVarArr[i9].m40503puWeUzyhK(zzmcVarM40384VOXoBRSAa4, zzabiVarM40369OXoBRSAaYbL4, this.f44035OXoBRSAa);
                this.f44061oBRSAaYb -= iM40517jtfZsNJMlC - zzneVarArr[i9].m40517jtfZsNJMlC();
                i8 &= iM40503puWeUzyhK & 1;
                i9++;
            }
            if (i8 != 0) {
                for (int i10 = 0; i10 < 2; i10++) {
                    if (zzabiVarM40369OXoBRSAaYbL4.m28963zyhKqkFVOX(i10) && !zzneVarArr[i10].m40515VOXoBRSAaYb(zzmcVarM40384VOXoBRSAa4)) {
                        m40293kFVOXoBRSAaY(zzmcVarM40384VOXoBRSAa4, i10, false, zzmcVarM40384VOXoBRSAa4.m40361ixm());
                    }
                }
                zzmfVar.m40384VOXoBRSAa().f44090puWeUzyhK = i;
            }
        }
        boolean z3 = false;
        while (m40284AaYbLdH() && !this.f44030kFVOXoBRSAaY && (zzmcVarM40398EcrQTnpuWeUz = zzmfVar.m40398EcrQTnpuWeUz()) != null && (zzmcVarM40353EcrQTnpuWeU = zzmcVarM40398EcrQTnpuWeUz.m40353EcrQTnpuWeU()) != null && this.f44044qkFVOXoB >= zzmcVarM40353EcrQTnpuWeU.m40361ixm() && zzmcVarM40353EcrQTnpuWeU.f44090puWeUzyhK) {
            if (z3) {
                m40260fZsNJMl();
            }
            this.f44054bLdHgwGPDjtfZs = false;
            zzmc zzmcVarM40387zyhKqkFVO = zzmfVar.m40387zyhKqkFVO();
            zzmcVarM40387zyhKqkFVO.getClass();
            if (this.f44032SAaYbLdH.f44175EcrQTnpuWeUzy.f45073zyhKqkFVOX.equals(zzmcVarM40387zyhKqkFVO.f44095qkFVOXoBRSAaY.f44103zyhKqkFVOX.f45073zyhKqkFVOX)) {
                zzxk zzxkVar = this.f44032SAaYbLdH.f44175EcrQTnpuWeUzy;
                if (zzxkVar.f45070EcrQTnpuWeUzy == -1) {
                    zzxk zzxkVar2 = zzmcVarM40387zyhKqkFVO.f44095qkFVOXoBRSAaY.f44103zyhKqkFVOX;
                    if (zzxkVar2.f45070EcrQTnpuWeUzy != -1 || zzxkVar.f45074oBRSAaY == zzxkVar2.f45074oBRSAaY) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                } else {
                    z2 = false;
                }
            } else {
                z2 = false;
            }
            zzmd zzmdVar = zzmcVarM40387zyhKqkFVO.f44095qkFVOXoBRSAaY;
            boolean z4 = z2;
            zzxk zzxkVar3 = zzmdVar.f44103zyhKqkFVOX;
            long j2 = zzmdVar.f44097EcrQTnpuWeUzy;
            this.f44032SAaYbLdH = m40317zyhK(zzxkVar3, j2, zzmdVar.f44098RSAaYb, j2, !z4, 0);
            m40271vIEcrQTnpuWeU();
            m40294lCixm();
            if (m40292XoBRSAaYbLdHgw() && zzmcVarM40387zyhKqkFVO == zzmfVar.m40385RSAaY()) {
                zzne[] zzneVarArr5 = this.f44063hKqkFVOX;
                for (int i11 = 0; i11 < 2; i11++) {
                    zzneVarArr5[i11].m40472EcrQTnpuWeUzy();
                }
            }
            if (this.f44032SAaYbLdH.f44194oBRSAaY == 3) {
                m40300DjtfZsNJMl();
            }
            zzabi zzabiVarM40369OXoBRSAaYbL5 = zzmfVar.m40398EcrQTnpuWeUz().m40369OXoBRSAaYbL();
            int i12 = 0;
            while (true) {
                zzne[] zzneVarArr6 = this.f44063hKqkFVOX;
                if (i12 < 2) {
                    if (zzabiVarM40369OXoBRSAaYbL5.m28963zyhKqkFVOX(i12)) {
                        zzneVarArr6[i12].m40493OXoBRSAa();
                    }
                    i12++;
                }
            }
            z3 = true;
        }
        long j3 = this.f44053Cixm.f43876zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public final void m40337oBRSAaYbLdHgwGPD(zzd zzdVar, boolean z) {
        this.f44014lCixm.mo34405qkFVOXoB(31, 0, 0, zzdVar).mo34369zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public final void m40338oBRSAaYb(int i) throws Throwable {
        zzne zzneVar = this.f44063hKqkFVOX[i];
        try {
            zzmc zzmcVarM40398EcrQTnpuWeUz = this.f44055VOXoBRSAaYb.m40398EcrQTnpuWeUz();
            if (zzmcVarM40398EcrQTnpuWeUz == null) {
                throw null;
            }
            zzneVar.m40492x6428a58a(zzmcVarM40398EcrQTnpuWeUz);
        } catch (IOException e) {
            e = e;
            zzneVar.m40487zyhKqkFVO();
            throw e;
        } catch (RuntimeException e2) {
            e = e2;
            zzneVar.m40487zyhKqkFVO();
            throw e;
        }
    }

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public final long m40339jtfZsNJMl(zzmc zzmcVar) {
        zzgtj.m37382lCixm(zzmcVar.f44096oBRSAaY);
        return (long) ((zzmcVar.m40361ixm() - this.f44044qkFVOXoB) / this.f44035OXoBRSAa.mo40175puWeUzyhK().f28482zyhKqkFVOX);
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final boolean m40340hKqkFVOX(zzbf zzbfVar, zzxk zzxkVar) {
        if (!zzxkVar.m41252EcrQTnpuWeUzy() && !zzbfVar.m30953qkFVOXoBRSAaY()) {
            int i = zzbfVar.mo30948RSAaYbLdHgwGP(zzxkVar.f45073zyhKqkFVOX, this.f44028XoBRSAaYbLdHgw).f29110ixm;
            zzbe zzbeVar = this.f44040Cixm;
            zzbfVar.mo30788EcrQTnpuWeUzy(i, zzbeVar, 0L);
            if (zzbeVar.m30876EcrQTnpuWeUzy() && zzbeVar.f29153puWeUzyhK && zzbeVar.f29159oBRSAaY != -9223372036854775807L) {
                return true;
            }
        }
        return false;
    }
}
