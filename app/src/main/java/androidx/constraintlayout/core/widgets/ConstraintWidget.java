package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.Cache;
import androidx.constraintlayout.core.LinearSystem;
import androidx.constraintlayout.core.Metrics;
import androidx.constraintlayout.core.SolverVariable;
import androidx.constraintlayout.core.state.WidgetFrame;
import androidx.constraintlayout.core.widgets.analyzer.ChainRun;
import androidx.constraintlayout.core.widgets.analyzer.DependencyNode;
import androidx.constraintlayout.core.widgets.analyzer.HorizontalWidgetRun;
import androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun;
import androidx.constraintlayout.core.widgets.analyzer.WidgetRun;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintWidget {

    /* JADX INFO: renamed from: ḙØ㴮X㣙Þኦö㔢Ò㭲äᅕoᑬBᘼíድü㮽ÎዑÔⴟý㯴RᴛS㘬AㄽÑ㬆aⴧêᯎã㪃æ㑂YᄵÐㄟbፘÓ㪜L㜚dⰗH, reason: contains not printable characters */
    public static float f3160XoBRSAaYbLdH = 0.5f;

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public DimensionBehaviour[] f3162vIEcrQTnpuWeU;

    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ, reason: contains not printable characters */
    public int f3163yhKqkFVOX;

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public int f3164RSAaYbLdHg;

    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters */
    public int f3165yhKqkFVOXoB;

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public int f3167hKqkFVOXoB;

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public int f3168fZsNJMlCixm;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public boolean f3169lCixm;

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public int f3170EcrQTnpuW;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public ChainRun f3171RSAaYb;

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public ConstraintWidget f3172;

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public int f3173x30d4d93a;

    /* JADX INFO: renamed from: ᒕlጋþ㵾ùቦòᗅÿㆼCᗫµⵯñᾰåゾiᖋxㄥm㸛Ë㕮ëᮝ㫲ᲈ㨂ᏽ㒌, reason: contains not printable characters */
    public ConstraintWidget[] f3174lCixm;

    /* JADX INFO: renamed from: ᖊÓ㝰L㓻d㥻HᱞìᵢgᥥwᎽáᢵGⴹPằDㄘjᢌÇ, reason: contains not printable characters */
    public boolean f3178LdHgwGPDj;

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public int f3179Cixm;

    /* JADX INFO: renamed from: ᙇÍᪧk㸺FḡVᆁç㸾OⱮÕ㥦ØᴡX㳭ÞᨷöဉÒ㢫äᮼoᆓBᚇíឞü㝈ÎኄÔ, reason: contains not printable characters */
    public ConstraintWidget f3181kFVOXoB;

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public int f3183AaYbLdH;

    /* JADX INFO: renamed from: ᛦâ㿾Û㼤fᶵÁ㯞àᘎZᗛèἢÙヤs㛌N㩴J㠫Àṫð㟓M㛡éᚡúίlᎁþ㷝ùဩòḂÿ㶟C㕵µゎñ㘻åᕗiῙx, reason: contains not printable characters */
    public boolean f3187fZsNJMlCix;

    /* JADX INFO: renamed from: ᜡJ㷋À㹲ðᆕMᛸé㹛ú㾓l㗕þᦸùቫò㖪ÿ㗽Cᅽµ, reason: contains not printable characters */
    public boolean f3188JMlC;

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public ConstraintAnchor[] f3189LdHgwGPDjtfZ;

    /* JADX INFO: renamed from: ᠵÌ㯅p㿌u㴊W㠌õᓉeᗚUᕛÈᴠÉ㟎Ú㬚z㔿ûᇒyᏑÅឰÃᨧÄᨀï㑹Ýᤙh, reason: contains not printable characters */
    public boolean f3190puWeUzyh;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public boolean f3193zyhKqkFVO;

    /* JADX INFO: renamed from: ᣵtㄨâ㡄Û㼞f㡟Á㹈à㥤ZァèᅛÙ㵉sᒝNᵩJ㺫À, reason: contains not printable characters */
    public float[] f3194tfZsNJ;

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public int f3195kFVOXoBRSAaY;

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public float f3198SAaYbLdH;

    /* JADX INFO: renamed from: ᵋøᢴT㲚nሕÌኧp㫢u㧲W㔔õ㬝e㰋UⱙÈ㫇ÉᕃÚℌz㸰û㻺yぴÅᾌÃⰭÄᭋï㵩ÝⱎhↇôᴚK, reason: contains not printable characters */
    public int f3199TnpuWeUzyhK;

    /* JADX INFO: renamed from: ḅhታô㓺K㖶Ï㜬Â㞆qΊÍ㥷kⲂFㆿVᮖç㭷O㙲Õ㩑Ø, reason: contains not printable characters */
    public boolean f3201hKqkFVO;

    /* JADX INFO: renamed from: ṢÉឥÚᖈz㷄ûዔyᥝÅ㐅Ã㾹Äⴻï㰈Ýრhᐅô㬘KᥧÏẕÂ㶣qኒÍ, reason: contains not printable characters */
    public int f3203zyhKq;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public boolean f3206OXoBRSAa;

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public int f3209Cixm;

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public String f3211HgwGPDjtf;

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public float f3214xm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public ChainRun f3216ixm;

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public boolean[] f3218YbLdHgwG;

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public Object f3219qkFVOXoB;

    /* JADX INFO: renamed from: ヹÆ㪦ªᾲºᄠEᤎcṹrⴲî㢟QㆈøⰰT㥧nᮗÌ〴p㮱uᔖWḙõ㴮e㣙UኦÈ㔢É㭲ÚᅕzᑬûᘼyድÅ㮽ÃዑÄⴟï㯴Ýᴛh㘬ôㄽK, reason: contains not printable characters */
    public boolean f3221EcrQTnpuWeUzyhK;

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public int f3224zyhK;

    /* JADX INFO: renamed from: 㕠ºửE㜛c㞬rᵹî㗧QヷøᮚT㚴nᎭÌ㥟pῲuῢW㨖õ㚙e㮋U㫾È㛠ÉᅤÚㄷz㶮û㷐y㠩Å㨇Ã㩷Ä, reason: contains not printable characters */
    public ConstraintWidget f3225EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㖏nㅋÌᆺpᮓu㦵WᗴõᚤeᐤU㜵ÈᥕÉᤕÚᖒz㰩ûᵅy㸤ÅᓱÃ, reason: contains not printable characters */
    public int f3226npuWeUzy;

    /* JADX INFO: renamed from: 㗿ÏᯚÂᇞq㻢ÍὶkᱨF㩍V㞎çⱼO㴀Õ㗾ØᦏXᅀÞⵓöㅸÒ㬟äₙoቘBḸíᅉüከÎⴽÔ㣕ý㠠R㵆SሁAᖣÑᲱaᥢêᚗã㡋æⷓY, reason: contains not printable characters */
    public boolean f3228qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public int f3229sNJMlC;

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public int f3231MlCixm;

    /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ, reason: contains not printable characters */
    public boolean f3234Cixm;

    /* JADX INFO: renamed from: 㤲H㖉ì㜮gᳳwᥰáネGኔPፄDჂj㵸Çᖽt㟷âᔟÛⲠfᑲÁᅙà㹠Zみè㾎Ùᄃs㡪N㕄J㚖ÀけðⅤMᙵé㗯ú㫻l㡰þてùᖱòⳮÿ, reason: contains not printable characters */
    public boolean f3236HgwGPDjtfZsNJMl;

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public int f3241JMlC;

    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ, reason: contains not printable characters */
    public int f3242Cixm;

    /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s, reason: contains not printable characters */
    public int f3243bLdHgwGPDjtfZs;

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public ConstraintAnchor f3249Cixm;

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public ArrayList f3250tfZsNJMlCixm;

    /* JADX INFO: renamed from: 㸣Û㨜f㽢Á㧂àụZ㴆èᓌÙ㗉s㡷NᲸJ㓟À㣰ð㾷Mㅛé㦄ú㑊l㼰þᴼù, reason: contains not printable characters */
    public ConstraintWidget[] f3251fZsNJMl;

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public String f3252oBRSAaYbLdHgwGPD;

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public float f3253oBRSAaYb;

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public int f3254jtfZsNJMl;

    /* JADX INFO: renamed from: 㼸ÐᴝbⱴÓᒽLㄲd㷁H㺳ìⱛgᰢwぷáᶽGᢦP㨴DⲆj㩸Ç㽬tᅥâ㐤Ûᒗf㥃ÁჾàᚸZⅆèᬈÙᦼs㩵N㫁J㕏À㟺ð㾢M㙙éⰿúჺlᙚþ, reason: contains not printable characters */
    public int f3255x9b5a29ab;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public boolean f3223zyhKqkFVOX = false;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public WidgetRun[] f3161EcrQTnpuWeUzy = new WidgetRun[2];

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public HorizontalWidgetRun f3245oBRSAaY = null;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public VerticalWidgetRun f3237jtfZsNJMlC = null;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public boolean[] f3239qkFVOXoBRSAaY = {true, true};

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public boolean f3222puWeUzyhK = false;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public boolean f3182lCixm = true;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public boolean f3175fZsNJMl = false;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public boolean f3227YbLdHgwGPDjtfZsN = true;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public int f3166DjtfZs = -1;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public int f3210qkFVOXoB = -1;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public WidgetFrame f3233zyhKq = new WidgetFrame(this);

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public boolean f3208RSAaYbLdHgwGP = false;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public boolean f3177EcrQTnpuWeU = false;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public boolean f3244zyhKqkFVOX = false;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public boolean f3240OXoBRSAaYbL = false;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public int f3204DjtfZsNJMl = -1;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public int f3215ixm = -1;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public int f3196lCixm = 0;

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public int f3238xm = 0;

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public int f3202sNJMlCixm = 0;

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public int[] f3235AaYbLdHgwGPDjtfZ = new int[2];

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public int f3256hKqkFVOX = 0;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public int f3217EcrQTnpuWeUz = 0;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public float f3186VOXoBRSAa = 1.0f;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public int f3191RSAaY = 0;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public int f3230LdHgwGPDjtfZsNJM = 0;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public float f3248jtfZsNJMlC = 1.0f;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public int f3200ZsNJMlCixm = -1;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public float f3185EcrQTnpuWeU = 1.0f;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public int[] f3213Cixm = {Integer.MAX_VALUE, Integer.MAX_VALUE};

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public float f3192XoBRSAaYbLdHgw = 0.0f;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public boolean f3197eUzyhK = false;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public boolean f3220YbLdHgw = false;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public int f3180OXoBRS = 0;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public int f3176xb13f1487 = 0;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public ConstraintAnchor f3246VOXoBRSAaYb = new ConstraintAnchor(this, ConstraintAnchor.Type.LEFT);

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public ConstraintAnchor f3212sNJMlCixm = new ConstraintAnchor(this, ConstraintAnchor.Type.TOP);

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public ConstraintAnchor f3184zyhKq = new ConstraintAnchor(this, ConstraintAnchor.Type.RIGHT);

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public ConstraintAnchor f3207YbLdHgwGPDjtfZsN = new ConstraintAnchor(this, ConstraintAnchor.Type.BOTTOM);

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public ConstraintAnchor f3247Cixm = new ConstraintAnchor(this, ConstraintAnchor.Type.BASELINE);

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public ConstraintAnchor f3205x6428a58a = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_X);

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public ConstraintAnchor f3232ixm = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_Y);

    /* JADX INFO: renamed from: androidx.constraintlayout.core.widgets.ConstraintWidget$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public static final /* synthetic */ int[] f3257EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static final /* synthetic */ int[] f3258zyhKqkFVOX;

        static {
            int[] iArr = new int[DimensionBehaviour.values().length];
            f3257EcrQTnpuWeUzy = iArr;
            try {
                iArr[DimensionBehaviour.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3257EcrQTnpuWeUzy[DimensionBehaviour.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3257EcrQTnpuWeUzy[DimensionBehaviour.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3257EcrQTnpuWeUzy[DimensionBehaviour.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ConstraintAnchor.Type.values().length];
            f3258zyhKqkFVOX = iArr2;
            try {
                iArr2[ConstraintAnchor.Type.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f3258zyhKqkFVOX[ConstraintAnchor.Type.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f3258zyhKqkFVOX[ConstraintAnchor.Type.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f3258zyhKqkFVOX[ConstraintAnchor.Type.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f3258zyhKqkFVOX[ConstraintAnchor.Type.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f3258zyhKqkFVOX[ConstraintAnchor.Type.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f3258zyhKqkFVOX[ConstraintAnchor.Type.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f3258zyhKqkFVOX[ConstraintAnchor.Type.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f3258zyhKqkFVOX[ConstraintAnchor.Type.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    public enum DimensionBehaviour {
        FIXED,
        WRAP_CONTENT,
        MATCH_CONSTRAINT,
        MATCH_PARENT
    }

    public ConstraintWidget() {
        ConstraintAnchor constraintAnchor = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);
        this.f3249Cixm = constraintAnchor;
        this.f3189LdHgwGPDjtfZ = new ConstraintAnchor[]{this.f3246VOXoBRSAaYb, this.f3184zyhKq, this.f3212sNJMlCixm, this.f3207YbLdHgwGPDjtfZsN, this.f3247Cixm, constraintAnchor};
        this.f3250tfZsNJMlCixm = new ArrayList();
        this.f3218YbLdHgwG = new boolean[2];
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        this.f3162vIEcrQTnpuWeU = new DimensionBehaviour[]{dimensionBehaviour, dimensionBehaviour};
        this.f3172 = null;
        this.f3209Cixm = 0;
        this.f3231MlCixm = 0;
        this.f3198SAaYbLdH = 0.0f;
        this.f3224zyhK = -1;
        this.f3179Cixm = 0;
        this.f3164RSAaYbLdHg = 0;
        this.f3195kFVOXoBRSAaY = 0;
        this.f3241JMlC = 0;
        this.f3170EcrQTnpuW = 0;
        this.f3167hKqkFVOXoB = 0;
        this.f3254jtfZsNJMl = 0;
        float f = f3160XoBRSAaYbLdH;
        this.f3253oBRSAaYb = f;
        this.f3214xm = f;
        this.f3168fZsNJMlCixm = 0;
        this.f3229sNJMlC = 0;
        this.f3211HgwGPDjtf = null;
        this.f3252oBRSAaYbLdHgwGPD = null;
        this.f3221EcrQTnpuWeUzyhK = false;
        this.f3255x9b5a29ab = 0;
        this.f3203zyhKq = 0;
        this.f3194tfZsNJ = new float[]{-1.0f, -1.0f};
        this.f3174lCixm = new ConstraintWidget[]{null, null};
        this.f3251fZsNJMl = new ConstraintWidget[]{null, null};
        this.f3225EcrQTnpuWeUzy = null;
        this.f3181kFVOXoB = null;
        this.f3199TnpuWeUzyhK = -1;
        this.f3226npuWeUzy = -1;
        m2566RSAaYb();
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        String str2 = "";
        if (this.f3252oBRSAaYbLdHgwGPD != null) {
            str = "type: " + this.f3252oBRSAaYbLdHgwGPD + " ";
        } else {
            str = "";
        }
        sb.append(str);
        if (this.f3211HgwGPDjtf != null) {
            str2 = "id: " + this.f3211HgwGPDjtf + " ";
        }
        sb.append(str2);
        sb.append("(");
        sb.append(this.f3179Cixm);
        sb.append(", ");
        sb.append(this.f3164RSAaYbLdHg);
        sb.append(") - (");
        sb.append(this.f3209Cixm);
        sb.append(" x ");
        sb.append(this.f3231MlCixm);
        sb.append(")");
        return sb.toString();
    }

    /* JADX INFO: renamed from: တá㩭GᇹPᓶD㫵j㚝Ç㦭t㶵âỏÛ㛬fㆫÁ㸫àᰀZᨾè㶩ÙᒮsᕢN㧽JᗄÀ㺣ðᒑM㨧éᡧú㪡l㧿þ, reason: contains not printable characters */
    public void m2555GPDjtfZsNJMl(int i, int i2) {
        this.f3179Cixm = i;
        this.f3164RSAaYbLdHg = i2;
    }

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public boolean m2556vIEcrQTnpuWeU() {
        return (this.f3166DjtfZs == -1 && this.f3210qkFVOXoB == -1) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0086 A[PHI: r0
  0x0086: PHI (r0v2 int) = (r0v1 int), (r0v0 int), (r0v0 int), (r0v0 int), (r0v0 int), (r0v0 int) binds: [B:46:0x0086, B:36:0x007f, B:24:0x0051, B:26:0x0057, B:28:0x0063, B:30:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0086 -> B:40:0x0087). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ, reason: contains not printable characters */
    public void m2557yhKqkFVOX(String str) {
        float fAbs;
        int i = 0;
        if (str == null || str.length() == 0) {
            this.f3198SAaYbLdH = 0.0f;
            return;
        }
        int length = str.length();
        int iIndexOf = str.indexOf(44);
        int i2 = 0;
        int i3 = -1;
        if (iIndexOf > 0 && iIndexOf < length - 1) {
            String strSubstring = str.substring(0, iIndexOf);
            if (!strSubstring.equalsIgnoreCase("W")) {
                i2 = strSubstring.equalsIgnoreCase("H") ? 1 : -1;
            }
            i3 = i2;
            i2 = iIndexOf + 1;
        }
        int iIndexOf2 = str.indexOf(58);
        try {
            if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                String strSubstring2 = str.substring(i2);
                if (strSubstring2.length() > 0) {
                    fAbs = Float.parseFloat(strSubstring2);
                } else {
                    fAbs = i;
                }
            } else {
                String strSubstring3 = str.substring(i2, iIndexOf2);
                String strSubstring4 = str.substring(iIndexOf2 + 1);
                if (strSubstring3.length() <= 0 || strSubstring4.length() <= 0) {
                    fAbs = i;
                } else {
                    float f = Float.parseFloat(strSubstring3);
                    float f2 = Float.parseFloat(strSubstring4);
                    if (f <= 0.0f || f2 <= 0.0f) {
                        fAbs = i;
                    } else {
                        fAbs = i3 == 1 ? Math.abs(f2 / f) : Math.abs(f / f2);
                    }
                }
            }
        } catch (NumberFormatException unused) {
        }
        i = (fAbs > i ? 1 : (fAbs == i ? 0 : -1));
        if (i > 0) {
            this.f3198SAaYbLdH = fAbs;
            this.f3224zyhK = i3;
        }
    }

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public boolean m2558RSAaYbLdHg() {
        return this.f3206OXoBRSAa;
    }

    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters */
    public void m2559yhKqkFVOXoB(Object obj) {
        this.f3219qkFVOXoB = obj;
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public void m2560DjtfZs(ConstraintWidget constraintWidget, float f, int i) {
        ConstraintAnchor.Type type = ConstraintAnchor.Type.CENTER;
        m2612Cixm(type, constraintWidget, type, i, 0);
        this.f3192XoBRSAaYbLdHgw = f;
    }

    /* JADX INFO: renamed from: ᆅèㇼÙ㦯sᦃNὉJ㢂À㗊ðቃM㸎éᘐúᇃlキþⅰù, reason: contains not printable characters */
    public void m2561sNJMl(ConstraintWidget constraintWidget) {
        this.f3172 = constraintWidget;
    }

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î */
    public boolean mo2516hKqkFVOXoB() {
        if (this.f3208RSAaYbLdHgwGP) {
            return true;
        }
        return this.f3246VOXoBRSAaYb.m2549zyhKq() && this.f3184zyhKq.m2549zyhKq();
    }

    /* JADX INFO: renamed from: ዘúቋl㰮þₜùᐋòốÿ㤈C㧝µẺñ㐩åᯥiᏯx㚊m㓉ËᶆëᲰ㹨ᴜᯝ㸑㹚㦿ṙⷑᑠ㐇㳿たᔏⳭᅹ, reason: contains not printable characters */
    public void m2562lCixm(float f) {
        this.f3194tfZsNJ[1] = f;
    }

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public void m2563fZsNJMlCixm() {
        ConstraintWidget constraintWidgetM2608OXoBRSAa = m2608OXoBRSAa();
        if (constraintWidgetM2608OXoBRSAa != null && (constraintWidgetM2608OXoBRSAa instanceof ConstraintWidgetContainer) && ((ConstraintWidgetContainer) m2608OXoBRSAa()).m2667x6321fc81()) {
            return;
        }
        int size = this.f3250tfZsNJMlCixm.size();
        for (int i = 0; i < size; i++) {
            ((ConstraintAnchor) this.f3250tfZsNJMlCixm.get(i)).m2553zyhKqkFVOX();
        }
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public int m2564lCixm(int i) {
        if (i == 0) {
            return m2606x6428a58a();
        }
        if (i == 1) {
            return m2662hKqkFVOX();
        }
        return 0;
    }

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public boolean m2565EcrQTnpuW() {
        return this.f3182lCixm && this.f3229sNJMlC != 8;
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m2566RSAaYb() {
        this.f3250tfZsNJMlCixm.add(this.f3246VOXoBRSAaYb);
        this.f3250tfZsNJMlCixm.add(this.f3212sNJMlCixm);
        this.f3250tfZsNJMlCixm.add(this.f3184zyhKq);
        this.f3250tfZsNJMlCixm.add(this.f3207YbLdHgwGPDjtfZsN);
        this.f3250tfZsNJMlCixm.add(this.f3205x6428a58a);
        this.f3250tfZsNJMlCixm.add(this.f3232ixm);
        this.f3250tfZsNJMlCixm.add(this.f3249Cixm);
        this.f3250tfZsNJMlCixm.add(this.f3247Cixm);
    }

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public boolean m2567(int i, int i2) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        if (i == 0) {
            ConstraintAnchor constraintAnchor3 = this.f3246VOXoBRSAaYb.f3146jtfZsNJMlC;
            return constraintAnchor3 != null && constraintAnchor3.m2549zyhKq() && (constraintAnchor2 = this.f3184zyhKq.f3146jtfZsNJMlC) != null && constraintAnchor2.m2549zyhKq() && (this.f3184zyhKq.f3146jtfZsNJMlC.m2554oBRSAaY() - this.f3184zyhKq.m2550jtfZsNJMlC()) - (this.f3246VOXoBRSAaYb.f3146jtfZsNJMlC.m2554oBRSAaY() + this.f3246VOXoBRSAaYb.m2550jtfZsNJMlC()) >= i2;
        }
        ConstraintAnchor constraintAnchor4 = this.f3212sNJMlCixm.f3146jtfZsNJMlC;
        if (constraintAnchor4 != null && constraintAnchor4.m2549zyhKq() && (constraintAnchor = this.f3207YbLdHgwGPDjtfZsN.f3146jtfZsNJMlC) != null && constraintAnchor.m2549zyhKq() && (this.f3207YbLdHgwGPDjtfZsN.f3146jtfZsNJMlC.m2554oBRSAaY() - this.f3207YbLdHgwGPDjtfZsN.m2550jtfZsNJMlC()) - (this.f3212sNJMlCixm.f3146jtfZsNJMlC.m2554oBRSAaY() + this.f3212sNJMlCixm.m2550jtfZsNJMlC()) >= i2) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public boolean m2568x30d4d93a() {
        return this.f3240OXoBRSAaYbL;
    }

    /* JADX INFO: renamed from: ᒕlጋþ㵾ùቦòᗅÿㆼCᗫµⵯñᾰåゾiᖋxㄥm㸛Ë㕮ëᮝ㫲ᲈ㨂ᏽ㒌, reason: contains not printable characters */
    public void m2569lCixm(float f) {
        this.f3194tfZsNJ[0] = f;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public void m2570fZsNJMl(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2, int i) {
        ConstraintAnchor.Type type3;
        ConstraintAnchor.Type type4;
        boolean z;
        ConstraintAnchor.Type type5 = ConstraintAnchor.Type.CENTER;
        if (type == type5) {
            if (type2 != type5) {
                ConstraintAnchor.Type type6 = ConstraintAnchor.Type.LEFT;
                if (type2 == type6 || type2 == ConstraintAnchor.Type.RIGHT) {
                    m2570fZsNJMl(type6, constraintWidget, type2, 0);
                    m2570fZsNJMl(ConstraintAnchor.Type.RIGHT, constraintWidget, type2, 0);
                    mo2572EcrQTnpuWeU(type5).m2547zyhKqkFVOX(constraintWidget.mo2572EcrQTnpuWeU(type2), 0);
                    return;
                }
                ConstraintAnchor.Type type7 = ConstraintAnchor.Type.TOP;
                if (type2 == type7 || type2 == ConstraintAnchor.Type.BOTTOM) {
                    m2570fZsNJMl(type7, constraintWidget, type2, 0);
                    m2570fZsNJMl(ConstraintAnchor.Type.BOTTOM, constraintWidget, type2, 0);
                    mo2572EcrQTnpuWeU(type5).m2547zyhKqkFVOX(constraintWidget.mo2572EcrQTnpuWeU(type2), 0);
                    return;
                }
                return;
            }
            ConstraintAnchor.Type type8 = ConstraintAnchor.Type.LEFT;
            ConstraintAnchor constraintAnchorMo2572EcrQTnpuWeU = mo2572EcrQTnpuWeU(type8);
            ConstraintAnchor.Type type9 = ConstraintAnchor.Type.RIGHT;
            ConstraintAnchor constraintAnchorMo2572EcrQTnpuWeU2 = mo2572EcrQTnpuWeU(type9);
            ConstraintAnchor.Type type10 = ConstraintAnchor.Type.TOP;
            ConstraintAnchor constraintAnchorMo2572EcrQTnpuWeU3 = mo2572EcrQTnpuWeU(type10);
            ConstraintAnchor.Type type11 = ConstraintAnchor.Type.BOTTOM;
            ConstraintAnchor constraintAnchorMo2572EcrQTnpuWeU4 = mo2572EcrQTnpuWeU(type11);
            boolean z2 = true;
            if ((constraintAnchorMo2572EcrQTnpuWeU == null || !constraintAnchorMo2572EcrQTnpuWeU.m2542RSAaYbLdHgwGP()) && (constraintAnchorMo2572EcrQTnpuWeU2 == null || !constraintAnchorMo2572EcrQTnpuWeU2.m2542RSAaYbLdHgwGP())) {
                m2570fZsNJMl(type8, constraintWidget, type8, 0);
                m2570fZsNJMl(type9, constraintWidget, type9, 0);
                z = true;
            } else {
                z = false;
            }
            if ((constraintAnchorMo2572EcrQTnpuWeU3 == null || !constraintAnchorMo2572EcrQTnpuWeU3.m2542RSAaYbLdHgwGP()) && (constraintAnchorMo2572EcrQTnpuWeU4 == null || !constraintAnchorMo2572EcrQTnpuWeU4.m2542RSAaYbLdHgwGP())) {
                m2570fZsNJMl(type10, constraintWidget, type10, 0);
                m2570fZsNJMl(type11, constraintWidget, type11, 0);
            } else {
                z2 = false;
            }
            if (z && z2) {
                mo2572EcrQTnpuWeU(type5).m2547zyhKqkFVOX(constraintWidget.mo2572EcrQTnpuWeU(type5), 0);
                return;
            }
            if (z) {
                ConstraintAnchor.Type type12 = ConstraintAnchor.Type.CENTER_X;
                mo2572EcrQTnpuWeU(type12).m2547zyhKqkFVOX(constraintWidget.mo2572EcrQTnpuWeU(type12), 0);
                return;
            } else {
                if (z2) {
                    ConstraintAnchor.Type type13 = ConstraintAnchor.Type.CENTER_Y;
                    mo2572EcrQTnpuWeU(type13).m2547zyhKqkFVOX(constraintWidget.mo2572EcrQTnpuWeU(type13), 0);
                    return;
                }
                return;
            }
        }
        ConstraintAnchor.Type type14 = ConstraintAnchor.Type.CENTER_X;
        if (type == type14 && (type2 == (type4 = ConstraintAnchor.Type.LEFT) || type2 == ConstraintAnchor.Type.RIGHT)) {
            ConstraintAnchor constraintAnchorMo2572EcrQTnpuWeU5 = mo2572EcrQTnpuWeU(type4);
            ConstraintAnchor constraintAnchorMo2572EcrQTnpuWeU6 = constraintWidget.mo2572EcrQTnpuWeU(type2);
            ConstraintAnchor constraintAnchorMo2572EcrQTnpuWeU7 = mo2572EcrQTnpuWeU(ConstraintAnchor.Type.RIGHT);
            constraintAnchorMo2572EcrQTnpuWeU5.m2547zyhKqkFVOX(constraintAnchorMo2572EcrQTnpuWeU6, 0);
            constraintAnchorMo2572EcrQTnpuWeU7.m2547zyhKqkFVOX(constraintAnchorMo2572EcrQTnpuWeU6, 0);
            mo2572EcrQTnpuWeU(type14).m2547zyhKqkFVOX(constraintAnchorMo2572EcrQTnpuWeU6, 0);
            return;
        }
        ConstraintAnchor.Type type15 = ConstraintAnchor.Type.CENTER_Y;
        if (type == type15 && (type2 == (type3 = ConstraintAnchor.Type.TOP) || type2 == ConstraintAnchor.Type.BOTTOM)) {
            ConstraintAnchor constraintAnchorMo2572EcrQTnpuWeU8 = constraintWidget.mo2572EcrQTnpuWeU(type2);
            mo2572EcrQTnpuWeU(type3).m2547zyhKqkFVOX(constraintAnchorMo2572EcrQTnpuWeU8, 0);
            mo2572EcrQTnpuWeU(ConstraintAnchor.Type.BOTTOM).m2547zyhKqkFVOX(constraintAnchorMo2572EcrQTnpuWeU8, 0);
            mo2572EcrQTnpuWeU(type15).m2547zyhKqkFVOX(constraintAnchorMo2572EcrQTnpuWeU8, 0);
            return;
        }
        if (type == type14 && type2 == type14) {
            ConstraintAnchor.Type type16 = ConstraintAnchor.Type.LEFT;
            mo2572EcrQTnpuWeU(type16).m2547zyhKqkFVOX(constraintWidget.mo2572EcrQTnpuWeU(type16), 0);
            ConstraintAnchor.Type type17 = ConstraintAnchor.Type.RIGHT;
            mo2572EcrQTnpuWeU(type17).m2547zyhKqkFVOX(constraintWidget.mo2572EcrQTnpuWeU(type17), 0);
            mo2572EcrQTnpuWeU(type14).m2547zyhKqkFVOX(constraintWidget.mo2572EcrQTnpuWeU(type2), 0);
            return;
        }
        if (type == type15 && type2 == type15) {
            ConstraintAnchor.Type type18 = ConstraintAnchor.Type.TOP;
            mo2572EcrQTnpuWeU(type18).m2547zyhKqkFVOX(constraintWidget.mo2572EcrQTnpuWeU(type18), 0);
            ConstraintAnchor.Type type19 = ConstraintAnchor.Type.BOTTOM;
            mo2572EcrQTnpuWeU(type19).m2547zyhKqkFVOX(constraintWidget.mo2572EcrQTnpuWeU(type19), 0);
            mo2572EcrQTnpuWeU(type15).m2547zyhKqkFVOX(constraintWidget.mo2572EcrQTnpuWeU(type2), 0);
            return;
        }
        ConstraintAnchor constraintAnchorMo2572EcrQTnpuWeU9 = mo2572EcrQTnpuWeU(type);
        ConstraintAnchor constraintAnchorMo2572EcrQTnpuWeU10 = constraintWidget.mo2572EcrQTnpuWeU(type2);
        if (constraintAnchorMo2572EcrQTnpuWeU9.m2538EcrQTnpuWeU(constraintAnchorMo2572EcrQTnpuWeU10)) {
            ConstraintAnchor.Type type20 = ConstraintAnchor.Type.BASELINE;
            if (type == type20) {
                ConstraintAnchor constraintAnchorMo2572EcrQTnpuWeU11 = mo2572EcrQTnpuWeU(ConstraintAnchor.Type.TOP);
                ConstraintAnchor constraintAnchorMo2572EcrQTnpuWeU12 = mo2572EcrQTnpuWeU(ConstraintAnchor.Type.BOTTOM);
                if (constraintAnchorMo2572EcrQTnpuWeU11 != null) {
                    constraintAnchorMo2572EcrQTnpuWeU11.m2553zyhKqkFVOX();
                }
                if (constraintAnchorMo2572EcrQTnpuWeU12 != null) {
                    constraintAnchorMo2572EcrQTnpuWeU12.m2553zyhKqkFVOX();
                }
            } else if (type == ConstraintAnchor.Type.TOP || type == ConstraintAnchor.Type.BOTTOM) {
                ConstraintAnchor constraintAnchorMo2572EcrQTnpuWeU13 = mo2572EcrQTnpuWeU(type20);
                if (constraintAnchorMo2572EcrQTnpuWeU13 != null) {
                    constraintAnchorMo2572EcrQTnpuWeU13.m2553zyhKqkFVOX();
                }
                ConstraintAnchor constraintAnchorMo2572EcrQTnpuWeU14 = mo2572EcrQTnpuWeU(type5);
                if (constraintAnchorMo2572EcrQTnpuWeU14.m2537fZsNJMl() != constraintAnchorMo2572EcrQTnpuWeU10) {
                    constraintAnchorMo2572EcrQTnpuWeU14.m2553zyhKqkFVOX();
                }
                ConstraintAnchor constraintAnchorM2551qkFVOXoBRSAaY = mo2572EcrQTnpuWeU(type).m2551qkFVOXoBRSAaY();
                ConstraintAnchor constraintAnchorMo2572EcrQTnpuWeU15 = mo2572EcrQTnpuWeU(type15);
                if (constraintAnchorMo2572EcrQTnpuWeU15.m2542RSAaYbLdHgwGP()) {
                    constraintAnchorM2551qkFVOXoBRSAaY.m2553zyhKqkFVOX();
                    constraintAnchorMo2572EcrQTnpuWeU15.m2553zyhKqkFVOX();
                }
            } else if (type == ConstraintAnchor.Type.LEFT || type == ConstraintAnchor.Type.RIGHT) {
                ConstraintAnchor constraintAnchorMo2572EcrQTnpuWeU16 = mo2572EcrQTnpuWeU(type5);
                if (constraintAnchorMo2572EcrQTnpuWeU16.m2537fZsNJMl() != constraintAnchorMo2572EcrQTnpuWeU10) {
                    constraintAnchorMo2572EcrQTnpuWeU16.m2553zyhKqkFVOX();
                }
                ConstraintAnchor constraintAnchorM2551qkFVOXoBRSAaY2 = mo2572EcrQTnpuWeU(type).m2551qkFVOXoBRSAaY();
                ConstraintAnchor constraintAnchorMo2572EcrQTnpuWeU17 = mo2572EcrQTnpuWeU(type14);
                if (constraintAnchorMo2572EcrQTnpuWeU17.m2542RSAaYbLdHgwGP()) {
                    constraintAnchorM2551qkFVOXoBRSAaY2.m2553zyhKqkFVOX();
                    constraintAnchorMo2572EcrQTnpuWeU17.m2553zyhKqkFVOX();
                }
            }
            constraintAnchorMo2572EcrQTnpuWeU9.m2547zyhKqkFVOX(constraintAnchorMo2572EcrQTnpuWeU10, i);
        }
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public WidgetRun m2571xb13f1487(int i) {
        if (i == 0) {
            return this.f3245oBRSAaY;
        }
        if (i == 1) {
            return this.f3237jtfZsNJMlC;
        }
        return null;
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public ConstraintAnchor mo2572EcrQTnpuWeU(ConstraintAnchor.Type type) {
        switch (AnonymousClass1.f3258zyhKqkFVOX[type.ordinal()]) {
            case 1:
                return this.f3246VOXoBRSAaYb;
            case 2:
                return this.f3212sNJMlCixm;
            case 3:
                return this.f3184zyhKq;
            case 4:
                return this.f3207YbLdHgwGPDjtfZsN;
            case 5:
                return this.f3247Cixm;
            case 6:
                return this.f3249Cixm;
            case 7:
                return this.f3205x6428a58a;
            case 8:
                return this.f3232ixm;
            case 9:
                return null;
            default:
                throw new AssertionError(type.name());
        }
    }

    /* JADX INFO: renamed from: ᖊÓ㝰L㓻d㥻HᱞìᵢgᥥwᎽáᢵGⴹPằDㄘjᢌÇ, reason: contains not printable characters */
    public void m2573LdHgwGPDj(int i, int i2) {
        if (this.f3208RSAaYbLdHgwGP) {
            return;
        }
        this.f3246VOXoBRSAaYb.m2544ixm(i);
        this.f3184zyhKq.m2544ixm(i2);
        this.f3179Cixm = i;
        this.f3209Cixm = i2 - i;
        this.f3208RSAaYbLdHgwGP = true;
    }

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public boolean m2574Cixm() {
        ConstraintAnchor constraintAnchor = this.f3246VOXoBRSAaYb;
        ConstraintAnchor constraintAnchor2 = constraintAnchor.f3146jtfZsNJMlC;
        if (constraintAnchor2 != null && constraintAnchor2.f3146jtfZsNJMlC == constraintAnchor) {
            return true;
        }
        ConstraintAnchor constraintAnchor3 = this.f3184zyhKq;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.f3146jtfZsNJMlC;
        return constraintAnchor4 != null && constraintAnchor4.f3146jtfZsNJMlC == constraintAnchor3;
    }

    /* JADX INFO: renamed from: ᘟÞᙄö㼪Ò㢚ä㙘oᢕBᡏí㬙ü㡻ÎᏄÔ㮯ý㕭R㘘SⷃA㺿Ñ㠸a㡈êᒼãṍæ㳺YៜÐ㹊bᘂÓ㾜LᒳdၔHᐒì㒞g㜿wᘉá㽋GᔻP㱻Dヱj, reason: contains not printable characters */
    public void m2575xb6ca75cb(int i) {
        this.f3164RSAaYbLdHg = i;
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public int m2576OXoBRS() {
        return m2634ixm() + this.f3209Cixm;
    }

    /* JADX INFO: renamed from: ᙇÍᪧk㸺FḡVᆁç㸾OⱮÕ㥦ØᴡX㳭ÞᨷöဉÒ㢫äᮼoᆓBᚇíឞü㝈ÎኄÔ, reason: contains not printable characters */
    public void m2577kFVOXoB(boolean z) {
        this.f3220YbLdHgw = z;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x015b  */
    /* JADX WARN: Code duplicated, block: B:108:0x0186  */
    /* JADX WARN: Code duplicated, block: B:111:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:114:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:116:0x01d0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:117:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:118:0x01db  */
    /* JADX WARN: Code duplicated, block: B:119:0x01dd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:122:0x01e5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:123:0x01e7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:132:0x01ff A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:146:0x0230  */
    /* JADX WARN: Code duplicated, block: B:148:0x0235 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:308:0x04a2 A[PHI: r7
  0x04a2: PHI (r7v13 int) = (r7v12 int), (r7v17 int), (r7v17 int), (r7v17 int) binds: [B:301:0x0492, B:303:0x0498, B:304:0x049a, B:306:0x049e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:329:0x04e1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:33:0x008a  */
    /* JADX WARN: Code duplicated, block: B:350:0x0510  */
    /* JADX WARN: Code duplicated, block: B:352:0x0519 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:371:0x0550  */
    /* JADX WARN: Code duplicated, block: B:379:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:382:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x0098  */
    /* JADX WARN: Code duplicated, block: B:41:0x009f  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x00b2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:51:0x00bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:73:0x010a  */
    /* JADX WARN: Code duplicated, block: B:74:0x010c  */
    /* JADX WARN: Code duplicated, block: B:76:0x010f  */
    /* JADX WARN: Code duplicated, block: B:77:0x0111  */
    /* JADX WARN: Code duplicated, block: B:84:0x011c  */
    /* JADX WARN: Code duplicated, block: B:87:0x0126  */
    /* JADX WARN: Code duplicated, block: B:90:0x012b  */
    /* JADX WARN: Code duplicated, block: B:93:0x0134 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:94:0x0136  */
    /* JADX WARN: Code duplicated, block: B:95:0x013a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x013c  */
    /* JADX WARN: Code duplicated, block: B:97:0x0144  */
    /* JADX WARN: Code duplicated, block: B:99:0x0158  */
    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m2578lCixm(LinearSystem linearSystem, boolean z, boolean z2, boolean z3, boolean z4, SolverVariable solverVariable, SolverVariable solverVariable2, DimensionBehaviour dimensionBehaviour, boolean z5, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i, int i2, int i3, int i4, float f, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, int i5, int i6, int i7, int i8, float f2, boolean z11) {
        int i9;
        boolean z12;
        int i10;
        SolverVariable solverVariable3;
        int iMin;
        int i11;
        int i12;
        boolean z13;
        ConstraintAnchor.Type typeM2548YbLdHgwGPDjtfZsN;
        ConstraintAnchor.Type type;
        SolverVariable solverVariableM2343zyhKqkFVOX;
        SolverVariable solverVariableM2343zyhKqkFVOX2;
        int i13;
        char c;
        boolean z14;
        ConstraintAnchor constraintAnchor3;
        int i14;
        int i15;
        int i16;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        SolverVariable solverVariable4;
        ConstraintWidget constraintWidget;
        boolean z19;
        int iMin2;
        int i17;
        boolean z20;
        int i18;
        int i19;
        int i20;
        boolean z21;
        int i21;
        int i22;
        int i23;
        int i24;
        boolean z22;
        ConstraintWidget constraintWidget2;
        int i25;
        ConstraintWidget constraintWidget3;
        linearSystem = linearSystem;
        int i26 = i8;
        SolverVariable solverVariableM2343zyhKqkFVOX3 = linearSystem.m2343zyhKqkFVOX(constraintAnchor);
        SolverVariable solverVariableM2343zyhKqkFVOX4 = linearSystem.m2343zyhKqkFVOX(constraintAnchor2);
        SolverVariable solverVariableM2343zyhKqkFVOX5 = linearSystem.m2343zyhKqkFVOX(constraintAnchor.m2537fZsNJMl());
        SolverVariable solverVariableM2343zyhKqkFVOX6 = linearSystem.m2343zyhKqkFVOX(constraintAnchor2.m2537fZsNJMl());
        if (LinearSystem.m2317sNJMlCixm() != null) {
            LinearSystem.m2317sNJMlCixm().f2502sNJMlCixm++;
        }
        boolean zM2542RSAaYbLdHgwGP = constraintAnchor.m2542RSAaYbLdHgwGP();
        boolean zM2542RSAaYbLdHgwGP2 = constraintAnchor2.m2542RSAaYbLdHgwGP();
        boolean zM2542RSAaYbLdHgwGP3 = this.f3249Cixm.m2542RSAaYbLdHgwGP();
        int i27 = zM2542RSAaYbLdHgwGP2 ? (zM2542RSAaYbLdHgwGP ? 1 : 0) + 1 : zM2542RSAaYbLdHgwGP ? 1 : 0;
        if (zM2542RSAaYbLdHgwGP3) {
            i27++;
        }
        int i28 = z6 ? 3 : i5;
        int i29 = AnonymousClass1.f3257EcrQTnpuWeUzy[dimensionBehaviour.ordinal()];
        if (i29 != 1 && i29 != 2 && i29 != 3 && i29 == 4) {
            i9 = i28;
            z12 = i9 != 4;
            i10 = this.f3166DjtfZs;
            if (i10 == -1 && z) {
                this.f3166DjtfZs = -1;
                z12 = false;
            } else {
                i10 = i2;
            }
            solverVariable3 = solverVariableM2343zyhKqkFVOX6;
            iMin = this.f3210qkFVOXoB;
            if (iMin != -1 || z) {
                iMin = i10;
            } else {
                this.f3210qkFVOXoB = -1;
                z12 = false;
            }
            if (this.f3229sNJMlC == 8) {
                iMin = 0;
                z12 = false;
            }
            if (z11) {
                if (zM2542RSAaYbLdHgwGP && !zM2542RSAaYbLdHgwGP2 && !zM2542RSAaYbLdHgwGP3) {
                    linearSystem.m2339jtfZsNJMlC(solverVariableM2343zyhKqkFVOX3, i);
                } else if (zM2542RSAaYbLdHgwGP && !zM2542RSAaYbLdHgwGP2) {
                    linearSystem.m2344oBRSAaY(solverVariableM2343zyhKqkFVOX3, solverVariableM2343zyhKqkFVOX5, constraintAnchor.m2550jtfZsNJMlC(), 8);
                }
            }
            if (!z12) {
                if (i27 == 2 && !z6 && (i9 == 1 || i9 == 0)) {
                    int iMax = Math.max(i7, iMin);
                    if (i26 > 0) {
                        iMax = Math.min(i26, iMax);
                    }
                    linearSystem.m2344oBRSAaY(solverVariableM2343zyhKqkFVOX4, solverVariableM2343zyhKqkFVOX3, iMax, 8);
                    z13 = false;
                } else {
                    if (i7 == -2) {
                        i11 = iMin;
                    } else {
                        i11 = i7;
                    }
                    if (i26 == -2) {
                        i12 = iMin;
                    } else {
                        i12 = i26;
                    }
                    if (iMin > 0 && i9 != 1) {
                        iMin = 0;
                    }
                    if (i11 > 0) {
                        linearSystem.m2333puWeUzyhK(solverVariableM2343zyhKqkFVOX4, solverVariableM2343zyhKqkFVOX3, i11, 8);
                        iMin = Math.max(iMin, i11);
                    }
                    if (i12 > 0) {
                        if (z2 || i9 != 1) {
                            linearSystem.m2322fZsNJMl(solverVariableM2343zyhKqkFVOX4, solverVariableM2343zyhKqkFVOX3, i12, 8);
                        }
                        iMin = Math.min(iMin, i12);
                    }
                    if (i9 == 1) {
                        if (z2) {
                            linearSystem.m2344oBRSAaY(solverVariableM2343zyhKqkFVOX4, solverVariableM2343zyhKqkFVOX3, iMin, 8);
                        } else if (z8) {
                            linearSystem.m2344oBRSAaY(solverVariableM2343zyhKqkFVOX4, solverVariableM2343zyhKqkFVOX3, iMin, 5);
                            linearSystem.m2322fZsNJMl(solverVariableM2343zyhKqkFVOX4, solverVariableM2343zyhKqkFVOX3, iMin, 8);
                        } else {
                            linearSystem.m2344oBRSAaY(solverVariableM2343zyhKqkFVOX4, solverVariableM2343zyhKqkFVOX3, iMin, 5);
                            linearSystem.m2322fZsNJMl(solverVariableM2343zyhKqkFVOX4, solverVariableM2343zyhKqkFVOX3, iMin, 8);
                        }
                        solverVariableM2343zyhKqkFVOX4 = solverVariableM2343zyhKqkFVOX4;
                        z13 = z12;
                        solverVariable3 = solverVariable3;
                        z4 = z4;
                        i11 = i11;
                        i26 = i12;
                        i27 = i27 == true ? 1 : 0;
                    } else {
                        if (i9 == 2) {
                            typeM2548YbLdHgwGPDjtfZsN = constraintAnchor.m2548YbLdHgwGPDjtfZsN();
                            type = ConstraintAnchor.Type.TOP;
                            if (typeM2548YbLdHgwGPDjtfZsN != type || constraintAnchor.m2548YbLdHgwGPDjtfZsN() == ConstraintAnchor.Type.BOTTOM) {
                                solverVariableM2343zyhKqkFVOX = linearSystem.m2343zyhKqkFVOX(this.f3172.mo2572EcrQTnpuWeU(type));
                                solverVariableM2343zyhKqkFVOX2 = linearSystem.m2343zyhKqkFVOX(this.f3172.mo2572EcrQTnpuWeU(ConstraintAnchor.Type.BOTTOM));
                            } else {
                                solverVariableM2343zyhKqkFVOX = linearSystem.m2343zyhKqkFVOX(this.f3172.mo2572EcrQTnpuWeU(ConstraintAnchor.Type.LEFT));
                                solverVariableM2343zyhKqkFVOX2 = linearSystem.m2343zyhKqkFVOX(this.f3172.mo2572EcrQTnpuWeU(ConstraintAnchor.Type.RIGHT));
                            }
                            SolverVariable solverVariable5 = solverVariableM2343zyhKqkFVOX2;
                            solverVariableM2343zyhKqkFVOX4 = solverVariableM2343zyhKqkFVOX4;
                            linearSystem.m2321RSAaYb(linearSystem.m2342OXoBRSAaYbL().m2305YbLdHgwGPDjtfZsN(solverVariableM2343zyhKqkFVOX4, solverVariableM2343zyhKqkFVOX3, solverVariable5, solverVariableM2343zyhKqkFVOX, f2));
                            if (z2) {
                                z12 = false;
                            }
                            z13 = z12;
                            z4 = z4;
                        } else {
                            solverVariableM2343zyhKqkFVOX4 = solverVariableM2343zyhKqkFVOX4;
                            z13 = z12;
                            z4 = true;
                        }
                        i26 = i12;
                    }
                }
                if (z11) {
                    i13 = 8;
                    c = 2;
                } else {
                    if (z8) {
                        if (zM2542RSAaYbLdHgwGP && !zM2542RSAaYbLdHgwGP2 && !zM2542RSAaYbLdHgwGP3) {
                            i18 = 5;
                            z19 = z2;
                            i25 = i18;
                        } else if (zM2542RSAaYbLdHgwGP || zM2542RSAaYbLdHgwGP2) {
                            if (zM2542RSAaYbLdHgwGP && zM2542RSAaYbLdHgwGP2) {
                                linearSystem.m2344oBRSAaY(solverVariableM2343zyhKqkFVOX4, solverVariable3, -constraintAnchor2.m2550jtfZsNJMlC(), 8);
                                if (z2) {
                                    if (this.f3175fZsNJMl && solverVariableM2343zyhKqkFVOX3.f2543zyhKqkFVO && (constraintWidget2 = this.f3172) != null) {
                                        ConstraintWidgetContainer constraintWidgetContainer = (ConstraintWidgetContainer) constraintWidget2;
                                        if (z) {
                                            constraintWidgetContainer.m2682Cixm(constraintAnchor);
                                        } else {
                                            constraintWidgetContainer.m2684vIEcr(constraintAnchor);
                                        }
                                    } else {
                                        linearSystem.m2333puWeUzyhK(solverVariableM2343zyhKqkFVOX3, solverVariable, 0, 5);
                                        i18 = 5;
                                    }
                                }
                                z19 = z2;
                                i25 = i18;
                            } else {
                                if (!zM2542RSAaYbLdHgwGP && zM2542RSAaYbLdHgwGP2) {
                                    ConstraintWidget constraintWidget4 = constraintAnchor.f3146jtfZsNJMlC.f3141RSAaYb;
                                    ConstraintWidget constraintWidget5 = constraintAnchor2.f3146jtfZsNJMlC.f3141RSAaYb;
                                    ConstraintWidget constraintWidgetM2608OXoBRSAa = m2608OXoBRSAa();
                                    int i30 = 6;
                                    if (!z13) {
                                        i14 = 8;
                                        if (solverVariableM2343zyhKqkFVOX5.f2543zyhKqkFVO && solverVariable3.f2543zyhKqkFVO) {
                                            SolverVariable solverVariable6 = solverVariable3;
                                            linearSystem.m2331ixm(solverVariableM2343zyhKqkFVOX3, solverVariableM2343zyhKqkFVOX5, constraintAnchor.m2550jtfZsNJMlC(), f, solverVariable6, solverVariableM2343zyhKqkFVOX4, constraintAnchor2.m2550jtfZsNJMlC(), 8);
                                            if (z2 && z4) {
                                                int iM2550jtfZsNJMlC = constraintAnchor2.f3146jtfZsNJMlC != null ? constraintAnchor2.m2550jtfZsNJMlC() : 0;
                                                if (solverVariable6 != solverVariable2) {
                                                    linearSystem.m2333puWeUzyhK(solverVariable2, solverVariableM2343zyhKqkFVOX4, iM2550jtfZsNJMlC, 5);
                                                    return;
                                                }
                                                return;
                                            }
                                            return;
                                        }
                                        linearSystem = linearSystem;
                                        solverVariableM2343zyhKqkFVOX3 = solverVariableM2343zyhKqkFVOX3;
                                        solverVariable3 = solverVariable3;
                                        solverVariableM2343zyhKqkFVOX5 = solverVariableM2343zyhKqkFVOX5;
                                        i30 = 6;
                                        i15 = 4;
                                        i16 = 5;
                                        z15 = true;
                                        z16 = true;
                                        z17 = false;
                                    } else if (i9 == 0) {
                                        if (i26 != 0 || i11 != 0) {
                                            i23 = 8;
                                            z17 = false;
                                            i24 = 5;
                                            i15 = 5;
                                            z22 = true;
                                            z16 = true;
                                        } else {
                                            if (solverVariableM2343zyhKqkFVOX5.f2543zyhKqkFVO && solverVariable3.f2543zyhKqkFVO) {
                                                linearSystem.m2344oBRSAaY(solverVariableM2343zyhKqkFVOX3, solverVariableM2343zyhKqkFVOX5, constraintAnchor.m2550jtfZsNJMlC(), 8);
                                                linearSystem.m2344oBRSAaY(solverVariableM2343zyhKqkFVOX4, solverVariable3, -constraintAnchor2.m2550jtfZsNJMlC(), 8);
                                                return;
                                            }
                                            i23 = 8;
                                            z22 = false;
                                            z16 = false;
                                            i24 = 8;
                                            i15 = 8;
                                            z17 = true;
                                        }
                                        if ((constraintWidget4 instanceof Barrier) || (constraintWidget5 instanceof Barrier)) {
                                            i15 = 4;
                                        }
                                        z15 = z22;
                                        i16 = i24;
                                        i14 = i23;
                                        solverVariableM2343zyhKqkFVOX5 = solverVariableM2343zyhKqkFVOX5;
                                        i30 = 6;
                                    } else {
                                        i14 = 8;
                                        if (i9 == 2) {
                                            i15 = ((constraintWidget4 instanceof Barrier) || (constraintWidget5 instanceof Barrier)) ? 4 : 5;
                                            i16 = 5;
                                        } else if (i9 == 1) {
                                            solverVariableM2343zyhKqkFVOX3 = solverVariableM2343zyhKqkFVOX3;
                                            solverVariable3 = solverVariable3;
                                            solverVariableM2343zyhKqkFVOX5 = solverVariableM2343zyhKqkFVOX5;
                                            i30 = 6;
                                            i16 = 8;
                                            i15 = 4;
                                        } else if (i9 == 3) {
                                            if (this.f3200ZsNJMlCixm == -1) {
                                                if (z9) {
                                                    linearSystem = linearSystem;
                                                    solverVariableM2343zyhKqkFVOX3 = solverVariableM2343zyhKqkFVOX3;
                                                    solverVariable3 = solverVariable3;
                                                    solverVariableM2343zyhKqkFVOX5 = solverVariableM2343zyhKqkFVOX5;
                                                    i16 = 8;
                                                    i30 = z2 ? 5 : 4;
                                                } else {
                                                    linearSystem = linearSystem;
                                                    solverVariableM2343zyhKqkFVOX3 = solverVariableM2343zyhKqkFVOX3;
                                                    solverVariable3 = solverVariable3;
                                                    solverVariableM2343zyhKqkFVOX5 = solverVariableM2343zyhKqkFVOX5;
                                                    i30 = 8;
                                                    i16 = 8;
                                                }
                                                i15 = 5;
                                            } else {
                                                if (z6) {
                                                    if (i6 == 2 || i6 == 1) {
                                                        i21 = 5;
                                                        i22 = 4;
                                                    } else {
                                                        i21 = 8;
                                                        i22 = 5;
                                                    }
                                                    i16 = i21;
                                                    i15 = i22;
                                                } else {
                                                    if (i26 > 0) {
                                                        i15 = 5;
                                                    } else if (i26 != 0 || i11 != 0) {
                                                        i15 = 4;
                                                    } else if (z9) {
                                                        i16 = (constraintWidget4 == constraintWidgetM2608OXoBRSAa || constraintWidget5 == constraintWidgetM2608OXoBRSAa) ? 5 : 4;
                                                        i15 = 4;
                                                    } else {
                                                        i15 = 8;
                                                    }
                                                    i16 = 5;
                                                }
                                                z15 = true;
                                                z16 = true;
                                                z17 = true;
                                                linearSystem = linearSystem;
                                            }
                                            z15 = true;
                                            z16 = true;
                                            z17 = true;
                                        } else {
                                            linearSystem = linearSystem;
                                            solverVariableM2343zyhKqkFVOX3 = solverVariableM2343zyhKqkFVOX3;
                                            solverVariable3 = solverVariable3;
                                            solverVariableM2343zyhKqkFVOX5 = solverVariableM2343zyhKqkFVOX5;
                                            i30 = 6;
                                            i15 = 4;
                                            i16 = 5;
                                            z15 = false;
                                            z16 = false;
                                            z17 = false;
                                        }
                                        z15 = true;
                                        z16 = true;
                                        z17 = false;
                                    }
                                    if (z16 && solverVariableM2343zyhKqkFVOX5 == solverVariable3 && constraintWidget4 != constraintWidgetM2608OXoBRSAa) {
                                        z16 = false;
                                        z18 = false;
                                    } else {
                                        z18 = true;
                                    }
                                    if (z15) {
                                        if (z13 || z7 || z9 || solverVariableM2343zyhKqkFVOX5 != solverVariable || solverVariable3 != solverVariable2) {
                                            i20 = i30;
                                            z21 = z2;
                                        } else {
                                            i20 = i14;
                                            i16 = i20;
                                            z21 = false;
                                            z18 = false;
                                        }
                                        solverVariable4 = solverVariable;
                                        z2 = z21;
                                        constraintWidget = constraintWidget5;
                                        SolverVariable solverVariable7 = solverVariableM2343zyhKqkFVOX4;
                                        linearSystem.m2331ixm(solverVariableM2343zyhKqkFVOX3, solverVariableM2343zyhKqkFVOX5, constraintAnchor.m2550jtfZsNJMlC(), f, solverVariable3, solverVariable7, constraintAnchor2.m2550jtfZsNJMlC(), i20);
                                        solverVariable3 = solverVariable3;
                                        solverVariableM2343zyhKqkFVOX4 = solverVariable7;
                                    } else {
                                        solverVariable3 = solverVariable3;
                                        solverVariable4 = solverVariable;
                                        constraintWidget = constraintWidget5;
                                    }
                                    z19 = z2;
                                    if (this.f3229sNJMlC == i14 && !constraintAnchor2.m2543qkFVOXoB()) {
                                        return;
                                    }
                                    if (z16) {
                                        int i31 = (!z19 || solverVariableM2343zyhKqkFVOX5 == solverVariable3 || z13 || !((constraintWidget4 instanceof Barrier) || (constraintWidget instanceof Barrier))) ? i16 : 6;
                                        linearSystem.m2333puWeUzyhK(solverVariableM2343zyhKqkFVOX3, solverVariableM2343zyhKqkFVOX5, constraintAnchor.m2550jtfZsNJMlC(), i31);
                                        linearSystem.m2322fZsNJMl(solverVariableM2343zyhKqkFVOX4, solverVariable3, -constraintAnchor2.m2550jtfZsNJMlC(), i31);
                                        i16 = i31;
                                    }
                                    if (!z19 || !z10 || (constraintWidget4 instanceof Barrier) || (constraintWidget instanceof Barrier) || constraintWidget == constraintWidgetM2608OXoBRSAa) {
                                        iMin2 = i15;
                                        i17 = i16;
                                        z20 = z18;
                                    } else {
                                        iMin2 = 6;
                                        i17 = 6;
                                        z20 = true;
                                    }
                                    if (z20) {
                                        if (z17 && (!z9 || z3)) {
                                            if (constraintWidget4 != constraintWidgetM2608OXoBRSAa && constraintWidget != constraintWidgetM2608OXoBRSAa) {
                                                i30 = iMin2;
                                            }
                                            if ((constraintWidget4 instanceof Guideline) || (constraintWidget instanceof Guideline)) {
                                                i30 = 5;
                                            }
                                            if ((constraintWidget4 instanceof Barrier) || (constraintWidget instanceof Barrier)) {
                                                i30 = 5;
                                            }
                                            iMin2 = Math.max(z9 ? 5 : i30, iMin2);
                                        }
                                        if (z19) {
                                            iMin2 = Math.min(i17, iMin2);
                                            if (z6 && !z9 && (constraintWidget4 == constraintWidgetM2608OXoBRSAa || constraintWidget == constraintWidgetM2608OXoBRSAa)) {
                                                i19 = 4;
                                            } else {
                                                i19 = iMin2;
                                            }
                                        } else {
                                            i19 = iMin2;
                                        }
                                        linearSystem.m2344oBRSAaY(solverVariableM2343zyhKqkFVOX3, solverVariableM2343zyhKqkFVOX5, constraintAnchor.m2550jtfZsNJMlC(), i19);
                                        linearSystem.m2344oBRSAaY(solverVariableM2343zyhKqkFVOX4, solverVariable3, -constraintAnchor2.m2550jtfZsNJMlC(), i19);
                                    }
                                    if (z19) {
                                        int iM2550jtfZsNJMlC2 = solverVariable4 == solverVariableM2343zyhKqkFVOX5 ? constraintAnchor.m2550jtfZsNJMlC() : 0;
                                        if (solverVariableM2343zyhKqkFVOX5 != solverVariable4) {
                                            linearSystem.m2333puWeUzyhK(solverVariableM2343zyhKqkFVOX3, solverVariable4, iM2550jtfZsNJMlC2, 5);
                                        }
                                    }
                                    if (!z19 || !z13 || i3 != 0 || i11 != 0) {
                                        i18 = 5;
                                    } else if (z13 && i9 == 3) {
                                        linearSystem.m2333puWeUzyhK(solverVariableM2343zyhKqkFVOX4, solverVariableM2343zyhKqkFVOX3, 0, i14);
                                        i18 = 5;
                                    } else {
                                        i18 = 5;
                                        linearSystem.m2333puWeUzyhK(solverVariableM2343zyhKqkFVOX4, solverVariableM2343zyhKqkFVOX3, 0, 5);
                                    }
                                }
                                i25 = i18;
                            }
                            i18 = 5;
                            z19 = z2;
                            i25 = i18;
                        } else {
                            z19 = z2;
                            solverVariable3 = solverVariable3;
                            i25 = (z2 && (constraintAnchor.f3146jtfZsNJMlC.f3141RSAaYb instanceof Barrier)) ? 8 : 5;
                        }
                        if (z19 || !z4) {
                            return;
                        }
                        int iM2550jtfZsNJMlC3 = constraintAnchor2.f3146jtfZsNJMlC != null ? constraintAnchor2.m2550jtfZsNJMlC() : 0;
                        if (solverVariable3 != solverVariable2) {
                            if (!this.f3175fZsNJMl || !solverVariableM2343zyhKqkFVOX4.f2543zyhKqkFVO || (constraintWidget3 = this.f3172) == null) {
                                linearSystem.m2333puWeUzyhK(solverVariable2, solverVariableM2343zyhKqkFVOX4, iM2550jtfZsNJMlC3, i25);
                                return;
                            }
                            ConstraintWidgetContainer constraintWidgetContainer2 = (ConstraintWidgetContainer) constraintWidget3;
                            if (z) {
                                constraintWidgetContainer2.m2683fZsNJMlCixm(constraintAnchor2);
                                return;
                            } else {
                                constraintWidgetContainer2.m2694ZsNJMlCi(constraintAnchor2);
                                return;
                            }
                        }
                        return;
                    }
                    c = 2;
                    i13 = 8;
                }
                if (i27 >= c && z2 && z4) {
                    linearSystem.m2333puWeUzyhK(solverVariableM2343zyhKqkFVOX3, solverVariable, 0, i13);
                    boolean z23 = z || this.f3247Cixm.f3146jtfZsNJMlC == null;
                    if (z || (constraintAnchor3 = this.f3247Cixm.f3146jtfZsNJMlC) == null) {
                        z14 = z23;
                    } else {
                        ConstraintWidget constraintWidget6 = constraintAnchor3.f3141RSAaYb;
                        if (constraintWidget6.f3198SAaYbLdH != 0.0f) {
                            DimensionBehaviour[] dimensionBehaviourArr = constraintWidget6.f3162vIEcrQTnpuWeU;
                            DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[0];
                            DimensionBehaviour dimensionBehaviour3 = DimensionBehaviour.MATCH_CONSTRAINT;
                            if (dimensionBehaviour2 == dimensionBehaviour3 && dimensionBehaviourArr[1] == dimensionBehaviour3) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                        } else {
                            z14 = false;
                        }
                    }
                    if (z14) {
                        linearSystem.m2333puWeUzyhK(solverVariable2, solverVariableM2343zyhKqkFVOX4, 0, i13);
                        return;
                    }
                    return;
                }
                return;
            }
            if (z5) {
                linearSystem.m2344oBRSAaY(solverVariableM2343zyhKqkFVOX4, solverVariableM2343zyhKqkFVOX3, 0, 3);
                if (i3 > 0) {
                    linearSystem.m2333puWeUzyhK(solverVariableM2343zyhKqkFVOX4, solverVariableM2343zyhKqkFVOX3, i3, 8);
                }
                if (i4 < Integer.MAX_VALUE) {
                    linearSystem.m2322fZsNJMl(solverVariableM2343zyhKqkFVOX4, solverVariableM2343zyhKqkFVOX3, i4, 8);
                }
            } else {
                linearSystem.m2344oBRSAaY(solverVariableM2343zyhKqkFVOX4, solverVariableM2343zyhKqkFVOX3, iMin, 8);
            }
            z13 = z12;
            i11 = i7;
            if (z11) {
                i13 = 8;
                c = 2;
            } else {
                if (z8) {
                    if (zM2542RSAaYbLdHgwGP) {
                        if (zM2542RSAaYbLdHgwGP) {
                        }
                        if (zM2542RSAaYbLdHgwGP) {
                            if (!zM2542RSAaYbLdHgwGP) {
                            }
                            i18 = 5;
                            z19 = z2;
                        } else {
                            if (!zM2542RSAaYbLdHgwGP) {
                            }
                            i18 = 5;
                            z19 = z2;
                        }
                        i25 = i18;
                    } else {
                        if (zM2542RSAaYbLdHgwGP) {
                        }
                        if (zM2542RSAaYbLdHgwGP) {
                            if (!zM2542RSAaYbLdHgwGP) {
                            }
                            i18 = 5;
                            z19 = z2;
                        } else {
                            if (!zM2542RSAaYbLdHgwGP) {
                            }
                            i18 = 5;
                            z19 = z2;
                        }
                        i25 = i18;
                    }
                    if (z19) {
                        return;
                    } else {
                        return;
                    }
                }
                c = 2;
                i13 = 8;
            }
            if (i27 >= c) {
            }
        }
        i9 = i28;
        i10 = this.f3166DjtfZs;
        if (i10 == -1) {
            i10 = i2;
        } else {
            i10 = i2;
        }
        solverVariable3 = solverVariableM2343zyhKqkFVOX6;
        iMin = this.f3210qkFVOXoB;
        if (iMin != -1) {
            iMin = i10;
        } else {
            iMin = i10;
        }
        if (this.f3229sNJMlC == 8) {
            iMin = 0;
            z12 = false;
        }
        if (z11) {
            if (zM2542RSAaYbLdHgwGP) {
                if (zM2542RSAaYbLdHgwGP) {
                    linearSystem.m2344oBRSAaY(solverVariableM2343zyhKqkFVOX3, solverVariableM2343zyhKqkFVOX5, constraintAnchor.m2550jtfZsNJMlC(), 8);
                }
            } else if (zM2542RSAaYbLdHgwGP) {
                linearSystem.m2344oBRSAaY(solverVariableM2343zyhKqkFVOX3, solverVariableM2343zyhKqkFVOX5, constraintAnchor.m2550jtfZsNJMlC(), 8);
            }
        }
        if (!z12) {
            if (i27 == 2) {
            }
            if (i7 == -2) {
                i11 = iMin;
            } else {
                i11 = i7;
            }
            if (i26 == -2) {
                i12 = iMin;
            } else {
                i12 = i26;
            }
            if (iMin > 0) {
                iMin = 0;
            }
            if (i11 > 0) {
                linearSystem.m2333puWeUzyhK(solverVariableM2343zyhKqkFVOX4, solverVariableM2343zyhKqkFVOX3, i11, 8);
                iMin = Math.max(iMin, i11);
            }
            if (i12 > 0) {
                if (z2) {
                    linearSystem.m2322fZsNJMl(solverVariableM2343zyhKqkFVOX4, solverVariableM2343zyhKqkFVOX3, i12, 8);
                } else {
                    linearSystem.m2322fZsNJMl(solverVariableM2343zyhKqkFVOX4, solverVariableM2343zyhKqkFVOX3, i12, 8);
                }
                iMin = Math.min(iMin, i12);
            }
            if (i9 == 1) {
                if (z2) {
                    linearSystem.m2344oBRSAaY(solverVariableM2343zyhKqkFVOX4, solverVariableM2343zyhKqkFVOX3, iMin, 8);
                } else if (z8) {
                    linearSystem.m2344oBRSAaY(solverVariableM2343zyhKqkFVOX4, solverVariableM2343zyhKqkFVOX3, iMin, 5);
                    linearSystem.m2322fZsNJMl(solverVariableM2343zyhKqkFVOX4, solverVariableM2343zyhKqkFVOX3, iMin, 8);
                } else {
                    linearSystem.m2344oBRSAaY(solverVariableM2343zyhKqkFVOX4, solverVariableM2343zyhKqkFVOX3, iMin, 5);
                    linearSystem.m2322fZsNJMl(solverVariableM2343zyhKqkFVOX4, solverVariableM2343zyhKqkFVOX3, iMin, 8);
                }
                solverVariableM2343zyhKqkFVOX4 = solverVariableM2343zyhKqkFVOX4;
                z13 = z12;
                solverVariable3 = solverVariable3;
                z4 = z4;
                i11 = i11;
                i26 = i12;
                i27 = i27 == true ? 1 : 0;
            } else {
                if (i9 == 2) {
                    typeM2548YbLdHgwGPDjtfZsN = constraintAnchor.m2548YbLdHgwGPDjtfZsN();
                    type = ConstraintAnchor.Type.TOP;
                    if (typeM2548YbLdHgwGPDjtfZsN != type) {
                        solverVariableM2343zyhKqkFVOX = linearSystem.m2343zyhKqkFVOX(this.f3172.mo2572EcrQTnpuWeU(type));
                        solverVariableM2343zyhKqkFVOX2 = linearSystem.m2343zyhKqkFVOX(this.f3172.mo2572EcrQTnpuWeU(ConstraintAnchor.Type.BOTTOM));
                    } else {
                        solverVariableM2343zyhKqkFVOX = linearSystem.m2343zyhKqkFVOX(this.f3172.mo2572EcrQTnpuWeU(type));
                        solverVariableM2343zyhKqkFVOX2 = linearSystem.m2343zyhKqkFVOX(this.f3172.mo2572EcrQTnpuWeU(ConstraintAnchor.Type.BOTTOM));
                    }
                    SolverVariable solverVariable8 = solverVariableM2343zyhKqkFVOX2;
                    solverVariableM2343zyhKqkFVOX4 = solverVariableM2343zyhKqkFVOX4;
                    linearSystem.m2321RSAaYb(linearSystem.m2342OXoBRSAaYbL().m2305YbLdHgwGPDjtfZsN(solverVariableM2343zyhKqkFVOX4, solverVariableM2343zyhKqkFVOX3, solverVariable8, solverVariableM2343zyhKqkFVOX, f2));
                    if (z2) {
                        z12 = false;
                    }
                    z13 = z12;
                    z4 = z4;
                } else {
                    solverVariableM2343zyhKqkFVOX4 = solverVariableM2343zyhKqkFVOX4;
                    z13 = z12;
                    z4 = true;
                }
                i26 = i12;
            }
            if (z11) {
                i13 = 8;
                c = 2;
            } else {
                if (z8) {
                    if (zM2542RSAaYbLdHgwGP) {
                        if (zM2542RSAaYbLdHgwGP) {
                        }
                        if (zM2542RSAaYbLdHgwGP) {
                            if (!zM2542RSAaYbLdHgwGP) {
                            }
                            i18 = 5;
                            z19 = z2;
                        } else {
                            if (!zM2542RSAaYbLdHgwGP) {
                            }
                            i18 = 5;
                            z19 = z2;
                        }
                        i25 = i18;
                    } else {
                        if (zM2542RSAaYbLdHgwGP) {
                        }
                        if (zM2542RSAaYbLdHgwGP) {
                            if (!zM2542RSAaYbLdHgwGP) {
                            }
                            i18 = 5;
                            z19 = z2;
                        } else {
                            if (!zM2542RSAaYbLdHgwGP) {
                            }
                            i18 = 5;
                            z19 = z2;
                        }
                        i25 = i18;
                    }
                    if (z19) {
                        return;
                    } else {
                        return;
                    }
                }
                c = 2;
                i13 = 8;
            }
            if (i27 >= c) {
            }
        }
        if (z5) {
            linearSystem.m2344oBRSAaY(solverVariableM2343zyhKqkFVOX4, solverVariableM2343zyhKqkFVOX3, 0, 3);
            if (i3 > 0) {
                linearSystem.m2333puWeUzyhK(solverVariableM2343zyhKqkFVOX4, solverVariableM2343zyhKqkFVOX3, i3, 8);
            }
            if (i4 < Integer.MAX_VALUE) {
                linearSystem.m2322fZsNJMl(solverVariableM2343zyhKqkFVOX4, solverVariableM2343zyhKqkFVOX3, i4, 8);
            }
        } else {
            linearSystem.m2344oBRSAaY(solverVariableM2343zyhKqkFVOX4, solverVariableM2343zyhKqkFVOX3, iMin, 8);
        }
        z13 = z12;
        i11 = i7;
        if (z11) {
            i13 = 8;
            c = 2;
        } else {
            if (z8) {
                if (zM2542RSAaYbLdHgwGP) {
                    if (zM2542RSAaYbLdHgwGP) {
                    }
                    if (zM2542RSAaYbLdHgwGP) {
                        if (!zM2542RSAaYbLdHgwGP) {
                        }
                        i18 = 5;
                        z19 = z2;
                    } else {
                        if (!zM2542RSAaYbLdHgwGP) {
                        }
                        i18 = 5;
                        z19 = z2;
                    }
                    i25 = i18;
                } else {
                    if (zM2542RSAaYbLdHgwGP) {
                    }
                    if (zM2542RSAaYbLdHgwGP) {
                        if (!zM2542RSAaYbLdHgwGP) {
                        }
                        i18 = 5;
                        z19 = z2;
                    } else {
                        if (!zM2542RSAaYbLdHgwGP) {
                        }
                        i18 = 5;
                        z19 = z2;
                    }
                    i25 = i18;
                }
                if (z19) {
                    return;
                } else {
                    return;
                }
            }
            c = 2;
            i13 = 8;
        }
        if (i27 >= c) {
        }
    }

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public void m2579AaYbLdH() {
        this.f3244zyhKqkFVOX = true;
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public DimensionBehaviour m2580zyhKq() {
        return this.f3162vIEcrQTnpuWeU[1];
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public int m2581EcrQTnpuWeU() {
        return this.f3213Cixm[0];
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public int m2582VOXoBRSAa() {
        return this.f3255x9b5a29ab;
    }

    /* JADX INFO: renamed from: ᛦâ㿾Û㼤fᶵÁ㯞àᘎZᗛèἢÙヤs㛌N㩴J㠫Àṫð㟓M㛡éᚡúίlᎁþ㷝ùဩòḂÿ㶟C㕵µゎñ㘻åᕗiῙx, reason: contains not printable characters */
    public void m2583fZsNJMlCix(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7 = i3 - i;
        int i8 = i4 - i2;
        this.f3179Cixm = i;
        this.f3164RSAaYbLdHg = i2;
        if (this.f3229sNJMlC == 8) {
            this.f3209Cixm = 0;
            this.f3231MlCixm = 0;
            return;
        }
        DimensionBehaviour[] dimensionBehaviourArr = this.f3162vIEcrQTnpuWeU;
        DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
        DimensionBehaviour dimensionBehaviour2 = DimensionBehaviour.FIXED;
        if (dimensionBehaviour == dimensionBehaviour2 && i7 < (i6 = this.f3209Cixm)) {
            i7 = i6;
        }
        if (dimensionBehaviourArr[1] == dimensionBehaviour2 && i8 < (i5 = this.f3231MlCixm)) {
            i8 = i5;
        }
        this.f3209Cixm = i7;
        this.f3231MlCixm = i8;
        int i9 = this.f3183AaYbLdH;
        if (i8 < i9) {
            this.f3231MlCixm = i9;
        }
        int i10 = this.f3173x30d4d93a;
        if (i7 < i10) {
            this.f3209Cixm = i10;
        }
        int i11 = this.f3217EcrQTnpuWeUz;
        if (i11 > 0 && dimensionBehaviour == DimensionBehaviour.MATCH_CONSTRAINT) {
            this.f3209Cixm = Math.min(this.f3209Cixm, i11);
        }
        int i12 = this.f3230LdHgwGPDjtfZsNJM;
        if (i12 > 0 && this.f3162vIEcrQTnpuWeU[1] == DimensionBehaviour.MATCH_CONSTRAINT) {
            this.f3231MlCixm = Math.min(this.f3231MlCixm, i12);
        }
        int i13 = this.f3209Cixm;
        if (i7 != i13) {
            this.f3166DjtfZs = i13;
        }
        int i14 = this.f3231MlCixm;
        if (i8 != i14) {
            this.f3210qkFVOXoB = i14;
        }
    }

    /* JADX INFO: renamed from: ᜡJ㷋À㹲ðᆕMᛸé㹛ú㾓l㗕þᦸùቫò㖪ÿ㗽Cᅽµ, reason: contains not printable characters */
    public void m2584JMlC(int i, int i2) {
        this.f3179Cixm = i;
        int i3 = i2 - i;
        this.f3209Cixm = i3;
        int i4 = this.f3173x30d4d93a;
        if (i3 < i4) {
            this.f3209Cixm = i4;
        }
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public boolean m2585LdHgwGPDjtfZ() {
        return this.f3197eUzyhK;
    }

    /* JADX INFO: renamed from: ᠵÌ㯅p㿌u㴊W㠌õᓉeᗚUᕛÈᴠÉ㟎Ú㬚z㔿ûᇒyᏑÅឰÃᨧÄᨀï㑹Ýᤙh, reason: contains not printable characters */
    public void m2586puWeUzyh(int i, int i2) {
        if (this.f3177EcrQTnpuWeU) {
            return;
        }
        this.f3212sNJMlCixm.m2544ixm(i);
        this.f3207YbLdHgwGPDjtfZsN.m2544ixm(i2);
        this.f3164RSAaYbLdHg = i;
        this.f3231MlCixm = i2 - i;
        if (this.f3197eUzyhK) {
            this.f3247Cixm.m2544ixm(i + this.f3254jtfZsNJMl);
        }
        this.f3177EcrQTnpuWeU = true;
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public DimensionBehaviour m2587RSAaY() {
        return this.f3162vIEcrQTnpuWeU[0];
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public int m2588XoBRSAaYbLdHgw() {
        return this.f3173x30d4d93a;
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public int m2589zyhKqkFVO() {
        return this.f3176xb13f1487;
    }

    /* JADX INFO: renamed from: ᣠNᗌJ㝯Àងð㮸MṨé㥚ú㠖lᔳþፕùᇏòᇇÿ㚄C, reason: contains not printable characters */
    public void m2590NJMlC(float f) {
        this.f3214xm = f;
    }

    /* JADX INFO: renamed from: ᣵtㄨâ㡄Û㼞f㡟Á㹈à㥤ZァèᅛÙ㵉sᒝNᵩJ㺫À, reason: contains not printable characters */
    public void m2591tfZsNJ(int i, int i2, int i3, float f) {
        this.f3238xm = i;
        this.f3256hKqkFVOX = i2;
        if (i3 == Integer.MAX_VALUE) {
            i3 = 0;
        }
        this.f3217EcrQTnpuWeUz = i3;
        this.f3186VOXoBRSAa = f;
        if (f <= 0.0f || f >= 1.0f || i != 0) {
            return;
        }
        this.f3238xm = 2;
    }

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public boolean m2592kFVOXoBRSAaY() {
        ConstraintAnchor constraintAnchor = this.f3212sNJMlCixm;
        ConstraintAnchor constraintAnchor2 = constraintAnchor.f3146jtfZsNJMlC;
        if (constraintAnchor2 != null && constraintAnchor2.f3146jtfZsNJMlC == constraintAnchor) {
            return true;
        }
        ConstraintAnchor constraintAnchor3 = this.f3207YbLdHgwGPDjtfZsN;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.f3146jtfZsNJMlC;
        return constraintAnchor4 != null && constraintAnchor4.f3146jtfZsNJMlC == constraintAnchor3;
    }

    /* JADX INFO: renamed from: ᬇÖ㤊ß㙨v㵧IⲛóᯠÊ㒻ÜげÆᔃª㳛º㛺EἉc㦇rᖴîኲQ㦣ø㶊TᑐnᒞÌ㕉pᭅu㠞W㭂õⅯe㪏UⲲÈ㤴É㲍Ú㨛z, reason: contains not printable characters */
    public void m2593vIEcrQTnpuWeUz(int i) {
        if (i < 0 || i > 3) {
            return;
        }
        this.f3196lCixm = i;
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public String m2594lCixm() {
        return this.f3211HgwGPDjtf;
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public ConstraintWidget m2595eUzyhK(int i) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        if (i != 0) {
            if (i == 1 && (constraintAnchor2 = (constraintAnchor = this.f3207YbLdHgwGPDjtfZsN).f3146jtfZsNJMlC) != null && constraintAnchor2.f3146jtfZsNJMlC == constraintAnchor) {
                return constraintAnchor2.f3141RSAaYb;
            }
            return null;
        }
        ConstraintAnchor constraintAnchor3 = this.f3184zyhKq;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.f3146jtfZsNJMlC;
        if (constraintAnchor4 == null || constraintAnchor4.f3146jtfZsNJMlC != constraintAnchor3) {
            return null;
        }
        return constraintAnchor4.f3141RSAaYb;
    }

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public boolean m2596SAaYbLdH() {
        return this.f3244zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: ᴤnẛÌᄜpᆘuⶨWシõ㛽e㤒U㑓È㮤ÉᯊÚᵗzᇪûṕyῡÅ㖧Ã㲸Ä, reason: contains not printable characters */
    public void mo2597npuWeUzy(boolean z, boolean z2) {
        int i;
        int i2;
        boolean zM2866YbLdHgwGPDjtfZsN = z & this.f3245oBRSAaY.m2866YbLdHgwGPDjtfZsN();
        boolean zM2866YbLdHgwGPDjtfZsN2 = z2 & this.f3237jtfZsNJMlC.m2866YbLdHgwGPDjtfZsN();
        HorizontalWidgetRun horizontalWidgetRun = this.f3245oBRSAaY;
        int i3 = horizontalWidgetRun.f3448puWeUzyhK.f3400qkFVOXoBRSAaY;
        VerticalWidgetRun verticalWidgetRun = this.f3237jtfZsNJMlC;
        int i4 = verticalWidgetRun.f3448puWeUzyhK.f3400qkFVOXoBRSAaY;
        int i5 = horizontalWidgetRun.f3446lCixm.f3400qkFVOXoBRSAaY;
        int i6 = verticalWidgetRun.f3446lCixm.f3400qkFVOXoBRSAaY;
        int i7 = i6 - i4;
        if (i5 - i3 < 0 || i7 < 0 || i3 == Integer.MIN_VALUE || i3 == Integer.MAX_VALUE || i4 == Integer.MIN_VALUE || i4 == Integer.MAX_VALUE || i5 == Integer.MIN_VALUE || i5 == Integer.MAX_VALUE || i6 == Integer.MIN_VALUE || i6 == Integer.MAX_VALUE) {
            i5 = 0;
            i3 = 0;
            i6 = 0;
            i4 = 0;
        }
        int i8 = i5 - i3;
        int i9 = i6 - i4;
        if (zM2866YbLdHgwGPDjtfZsN) {
            this.f3179Cixm = i3;
        }
        if (zM2866YbLdHgwGPDjtfZsN2) {
            this.f3164RSAaYbLdHg = i4;
        }
        if (this.f3229sNJMlC == 8) {
            this.f3209Cixm = 0;
            this.f3231MlCixm = 0;
            return;
        }
        if (zM2866YbLdHgwGPDjtfZsN) {
            if (this.f3162vIEcrQTnpuWeU[0] == DimensionBehaviour.FIXED && i8 < (i2 = this.f3209Cixm)) {
                i8 = i2;
            }
            this.f3209Cixm = i8;
            int i10 = this.f3173x30d4d93a;
            if (i8 < i10) {
                this.f3209Cixm = i10;
            }
        }
        if (zM2866YbLdHgwGPDjtfZsN2) {
            if (this.f3162vIEcrQTnpuWeU[1] == DimensionBehaviour.FIXED && i9 < (i = this.f3231MlCixm)) {
                i9 = i;
            }
            this.f3231MlCixm = i9;
            int i11 = this.f3183AaYbLdH;
            if (i9 < i11) {
                this.f3231MlCixm = i11;
            }
        }
    }

    /* JADX INFO: renamed from: ᵋøᢴT㲚nሕÌኧp㫢u㧲W㔔õ㬝e㰋UⱙÈ㫇ÉᕃÚℌz㸰û㻺yぴÅᾌÃⰭÄᭋï㵩ÝⱎhↇôᴚK, reason: contains not printable characters */
    public void m2598TnpuWeUzyhK(int i, int i2) {
        this.f3180OXoBRS = i;
        this.f3176xb13f1487 = i2;
        m2618qkFVOXoBRSAaY(false);
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public int m2599ZsNJMlCixm() {
        return this.f3213Cixm[1];
    }

    /* JADX INFO: renamed from: ḅhታô㓺K㖶Ï㜬Â㞆qΊÍ㥷kⲂFㆿVᮖç㭷O㙲Õ㩑Ø, reason: contains not printable characters */
    public void m2600hKqkFVO(boolean z) {
        this.f3197eUzyhK = z;
    }

    /* JADX INFO: renamed from: ḙØ㴮X㣙Þኦö㔢Ò㭲äᅕoᑬBᘼíድü㮽ÎዑÔⴟý㯴RᴛS㘬AㄽÑ㬆aⴧêᯎã㪃æ㑂YᄵÐㄟbፘÓ㪜L㜚dⰗH, reason: contains not printable characters */
    public void m2601XoBRSAaYbLdH(int i) {
        this.f3213Cixm[0] = i;
    }

    /* JADX INFO: renamed from: ḜB㤟í㥜üᬲÎᓲÔ㽮ý㻗RᨌSἳA㥆Ñ㘷a㳓êᶇãᒧæ㮮YᲕÐᳺbធÓᡉL㶎dᶐHᡩì㟳gᦡwᠣáチG㸄P㡵D㕨jㆥÇᏡt㱢â㹴Ûᐢf㦖Á, reason: contains not printable characters */
    public void m2602xad4fce11(int i) {
        this.f3229sNJMlC = i;
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public float m2603sNJMlCixm() {
        return this.f3198SAaYbLdH;
    }

    /* JADX INFO: renamed from: ṢÉឥÚᖈz㷄ûዔyᥝÅ㐅Ã㾹Äⴻï㰈Ýრhᐅô㬘KᥧÏẕÂ㶣qኒÍ, reason: contains not printable characters */
    public void m2604zyhKq(int i) {
        this.f3255x9b5a29ab = i;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public int m2605DjtfZsNJMl() {
        return m2655Cixm() + this.f3231MlCixm;
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public int m2606x6428a58a() {
        if (this.f3229sNJMlC == 8) {
            return 0;
        }
        return this.f3209Cixm;
    }

    /* JADX INFO: renamed from: ỏÑ㛬aㆫê㸫ãᰀæᨾY㶩ÐᒮbᕢÓ㧽Lᗄd㺣Hᒑì㨧gᡧw㪡á㧿G㔵PἰD㲭jỔÇᣭt㘍â㝾ÛḞfẸÁអàጿZ㥂èᅲÙ㴵s㳫N㝕J, reason: contains not printable characters */
    public void m2607xb182ba07(int i) {
        this.f3209Cixm = i;
        int i2 = this.f3173x30d4d93a;
        if (i < i2) {
            this.f3209Cixm = i2;
        }
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public ConstraintWidget m2608OXoBRSAa() {
        return this.f3172;
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public int m2609YbLdHgwGPDjtfZsN() {
        int i = this.f3246VOXoBRSAaYb != null ? this.f3212sNJMlCixm.f3147qkFVOXoBRSAaY : 0;
        return this.f3184zyhKq != null ? i + this.f3207YbLdHgwGPDjtfZsN.f3147qkFVOXoBRSAaY : i;
    }

    /* JADX INFO: renamed from: ῳíῠüᆈÎⷜÔ㩕ýᝐRṏSឦA㿁Ñ㲖a㕖êᦊã〩æ㱵Y㳑Ð㢴bᇂÓᔾLᕨd㾴H㲩ì㨐g㳴wẃáეG㧓PᵆD㷮j㬧Ç㞲t㱦â, reason: contains not printable characters */
    public void m2610RSAaYbLdHgwGPDjt(int i) {
        if (i < 0) {
            this.f3183AaYbLdH = 0;
        } else {
            this.f3183AaYbLdH = i;
        }
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public void m2611RSAaYbLdHgwGP() {
        if (this.f3245oBRSAaY == null) {
            this.f3245oBRSAaY = new HorizontalWidgetRun(this);
        }
        if (this.f3237jtfZsNJMlC == null) {
            this.f3237jtfZsNJMlC = new VerticalWidgetRun(this);
        }
    }

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public void m2612Cixm(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2, int i, int i2) {
        mo2572EcrQTnpuWeU(type).m2534EcrQTnpuWeUzy(constraintWidget.mo2572EcrQTnpuWeU(type2), i, i2, true);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public void mo2520qkFVOXoB(ConstraintWidget constraintWidget, HashMap map) {
        this.f3204DjtfZsNJMl = constraintWidget.f3204DjtfZsNJMl;
        this.f3215ixm = constraintWidget.f3215ixm;
        this.f3238xm = constraintWidget.f3238xm;
        this.f3202sNJMlCixm = constraintWidget.f3202sNJMlCixm;
        int[] iArr = this.f3235AaYbLdHgwGPDjtfZ;
        int[] iArr2 = constraintWidget.f3235AaYbLdHgwGPDjtfZ;
        iArr[0] = iArr2[0];
        iArr[1] = iArr2[1];
        this.f3256hKqkFVOX = constraintWidget.f3256hKqkFVOX;
        this.f3217EcrQTnpuWeUz = constraintWidget.f3217EcrQTnpuWeUz;
        this.f3191RSAaY = constraintWidget.f3191RSAaY;
        this.f3230LdHgwGPDjtfZsNJM = constraintWidget.f3230LdHgwGPDjtfZsNJM;
        this.f3248jtfZsNJMlC = constraintWidget.f3248jtfZsNJMlC;
        this.f3193zyhKqkFVO = constraintWidget.f3193zyhKqkFVO;
        this.f3169lCixm = constraintWidget.f3169lCixm;
        this.f3200ZsNJMlCixm = constraintWidget.f3200ZsNJMlCixm;
        this.f3185EcrQTnpuWeU = constraintWidget.f3185EcrQTnpuWeU;
        int[] iArr3 = constraintWidget.f3213Cixm;
        this.f3213Cixm = Arrays.copyOf(iArr3, iArr3.length);
        this.f3192XoBRSAaYbLdHgw = constraintWidget.f3192XoBRSAaYbLdHgw;
        this.f3197eUzyhK = constraintWidget.f3197eUzyhK;
        this.f3206OXoBRSAa = constraintWidget.f3206OXoBRSAa;
        this.f3246VOXoBRSAaYb.m2553zyhKqkFVOX();
        this.f3212sNJMlCixm.m2553zyhKqkFVOX();
        this.f3184zyhKq.m2553zyhKqkFVOX();
        this.f3207YbLdHgwGPDjtfZsN.m2553zyhKqkFVOX();
        this.f3247Cixm.m2553zyhKqkFVOX();
        this.f3205x6428a58a.m2553zyhKqkFVOX();
        this.f3232ixm.m2553zyhKqkFVOX();
        this.f3249Cixm.m2553zyhKqkFVOX();
        this.f3162vIEcrQTnpuWeU = (DimensionBehaviour[]) Arrays.copyOf(this.f3162vIEcrQTnpuWeU, 2);
        this.f3172 = this.f3172 == null ? null : (ConstraintWidget) map.get(constraintWidget.f3172);
        this.f3209Cixm = constraintWidget.f3209Cixm;
        this.f3231MlCixm = constraintWidget.f3231MlCixm;
        this.f3198SAaYbLdH = constraintWidget.f3198SAaYbLdH;
        this.f3224zyhK = constraintWidget.f3224zyhK;
        this.f3179Cixm = constraintWidget.f3179Cixm;
        this.f3164RSAaYbLdHg = constraintWidget.f3164RSAaYbLdHg;
        this.f3195kFVOXoBRSAaY = constraintWidget.f3195kFVOXoBRSAaY;
        this.f3241JMlC = constraintWidget.f3241JMlC;
        this.f3170EcrQTnpuW = constraintWidget.f3170EcrQTnpuW;
        this.f3167hKqkFVOXoB = constraintWidget.f3167hKqkFVOXoB;
        this.f3254jtfZsNJMl = constraintWidget.f3254jtfZsNJMl;
        this.f3173x30d4d93a = constraintWidget.f3173x30d4d93a;
        this.f3183AaYbLdH = constraintWidget.f3183AaYbLdH;
        this.f3253oBRSAaYb = constraintWidget.f3253oBRSAaYb;
        this.f3214xm = constraintWidget.f3214xm;
        this.f3219qkFVOXoB = constraintWidget.f3219qkFVOXoB;
        this.f3168fZsNJMlCixm = constraintWidget.f3168fZsNJMlCixm;
        this.f3229sNJMlC = constraintWidget.f3229sNJMlC;
        this.f3211HgwGPDjtf = constraintWidget.f3211HgwGPDjtf;
        this.f3252oBRSAaYbLdHgwGPD = constraintWidget.f3252oBRSAaYbLdHgwGPD;
        this.f3165yhKqkFVOXoB = constraintWidget.f3165yhKqkFVOXoB;
        this.f3242Cixm = constraintWidget.f3242Cixm;
        this.f3163yhKqkFVOX = constraintWidget.f3163yhKqkFVOX;
        this.f3243bLdHgwGPDjtfZs = constraintWidget.f3243bLdHgwGPDjtfZs;
        this.f3178LdHgwGPDj = constraintWidget.f3178LdHgwGPDj;
        this.f3236HgwGPDjtfZsNJMl = constraintWidget.f3236HgwGPDjtfZsNJMl;
        this.f3234Cixm = constraintWidget.f3234Cixm;
        this.f3190puWeUzyh = constraintWidget.f3190puWeUzyh;
        this.f3187fZsNJMlCix = constraintWidget.f3187fZsNJMlCix;
        this.f3201hKqkFVO = constraintWidget.f3201hKqkFVO;
        this.f3255x9b5a29ab = constraintWidget.f3255x9b5a29ab;
        this.f3203zyhKq = constraintWidget.f3203zyhKq;
        this.f3188JMlC = constraintWidget.f3188JMlC;
        this.f3228qkFVOXoBRSAaY = constraintWidget.f3228qkFVOXoBRSAaY;
        float[] fArr = this.f3194tfZsNJ;
        float[] fArr2 = constraintWidget.f3194tfZsNJ;
        fArr[0] = fArr2[0];
        fArr[1] = fArr2[1];
        ConstraintWidget[] constraintWidgetArr = this.f3174lCixm;
        ConstraintWidget[] constraintWidgetArr2 = constraintWidget.f3174lCixm;
        constraintWidgetArr[0] = constraintWidgetArr2[0];
        constraintWidgetArr[1] = constraintWidgetArr2[1];
        ConstraintWidget[] constraintWidgetArr3 = this.f3251fZsNJMl;
        ConstraintWidget[] constraintWidgetArr4 = constraintWidget.f3251fZsNJMl;
        constraintWidgetArr3[0] = constraintWidgetArr4[0];
        constraintWidgetArr3[1] = constraintWidgetArr4[1];
        ConstraintWidget constraintWidget2 = constraintWidget.f3225EcrQTnpuWeUzy;
        this.f3225EcrQTnpuWeUzy = constraintWidget2 == null ? null : (ConstraintWidget) map.get(constraintWidget2);
        ConstraintWidget constraintWidget3 = constraintWidget.f3181kFVOXoB;
        this.f3181kFVOXoB = constraintWidget3 != null ? (ConstraintWidget) map.get(constraintWidget3) : null;
    }

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public void mo2613HgwGPDjtf(Cache cache) {
        this.f3246VOXoBRSAaYb.m2541DjtfZsNJMl(cache);
        this.f3212sNJMlCixm.m2541DjtfZsNJMl(cache);
        this.f3184zyhKq.m2541DjtfZsNJMl(cache);
        this.f3207YbLdHgwGPDjtfZsN.m2541DjtfZsNJMl(cache);
        this.f3247Cixm.m2541DjtfZsNJMl(cache);
        this.f3249Cixm.m2541DjtfZsNJMl(cache);
        this.f3205x6428a58a.m2541DjtfZsNJMl(cache);
        this.f3232ixm.m2541DjtfZsNJMl(cache);
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public int m2614sNJMlCixm() {
        return this.f3203zyhKq;
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public int m2615Cixm() {
        return this.f3183AaYbLdH;
    }

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public boolean m2616xm() {
        DimensionBehaviour[] dimensionBehaviourArr = this.f3162vIEcrQTnpuWeU;
        DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
        DimensionBehaviour dimensionBehaviour2 = DimensionBehaviour.MATCH_CONSTRAINT;
        return dimensionBehaviour == dimensionBehaviour2 && dimensionBehaviourArr[1] == dimensionBehaviour2;
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public Object m2617ixm() {
        return this.f3219qkFVOXoB;
    }

    /* JADX INFO: renamed from: ⱯÂᑀqኑÍ㢸k㬮FᒱVㄈçሾO㫖Õ㵲Ø㕍XᱎÞ㟾öᑱÒ㳢äᵨo㰡B㦪íᠳü㫐Î㑴ÔᶟýℱR㬔SᱹA㴰Ñኃa㸬êォã㙕æ㒇YቼÐ, reason: contains not printable characters */
    public void m2618qkFVOXoBRSAaY(boolean z) {
        this.f3182lCixm = z;
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public float m2619EcrQTnpuWeUz() {
        return this.f3253oBRSAaYb;
    }

    /* JADX INFO: renamed from: ⳓÝᣝh㪷ôឫKᓍÏ㲈Âအq㱥Íᢻk㔉F㙖V㛕ç㔼O㺮Õ㟊ØᩓXᔁÞ㻨öᆙÒ㑪äᾈo㵥B㒊í, reason: contains not printable characters */
    public void m2620hKqkFVOXoB(int i) {
        this.f3179Cixm = i;
    }

    /* JADX INFO: renamed from: ⴧZᯎè㪃Ù㑂sᄵNㄟJፘÀ㪜ð㜚MⰗé㙢ú㾡lᝥþ㛭ù㦘ò㬸ÿ㮺C㧸µ㛾ñᐓåዩi㥿x㳂m㥐Ë㡞ëᛕ㔣㸢Ṓ㚀ჲ㸁㸥, reason: contains not printable characters */
    public void mo2621ZsNJMlCixm(LinearSystem linearSystem, boolean z) {
        VerticalWidgetRun verticalWidgetRun;
        HorizontalWidgetRun horizontalWidgetRun;
        int iM2338AaYbLdHgwGPDjtfZ = linearSystem.m2338AaYbLdHgwGPDjtfZ(this.f3246VOXoBRSAaYb);
        int iM2338AaYbLdHgwGPDjtfZ2 = linearSystem.m2338AaYbLdHgwGPDjtfZ(this.f3212sNJMlCixm);
        int iM2338AaYbLdHgwGPDjtfZ3 = linearSystem.m2338AaYbLdHgwGPDjtfZ(this.f3184zyhKq);
        int iM2338AaYbLdHgwGPDjtfZ4 = linearSystem.m2338AaYbLdHgwGPDjtfZ(this.f3207YbLdHgwGPDjtfZsN);
        if (z && (horizontalWidgetRun = this.f3245oBRSAaY) != null) {
            DependencyNode dependencyNode = horizontalWidgetRun.f3448puWeUzyhK;
            if (dependencyNode.f3393fZsNJMl) {
                DependencyNode dependencyNode2 = horizontalWidgetRun.f3446lCixm;
                if (dependencyNode2.f3393fZsNJMl) {
                    iM2338AaYbLdHgwGPDjtfZ = dependencyNode.f3400qkFVOXoBRSAaY;
                    iM2338AaYbLdHgwGPDjtfZ3 = dependencyNode2.f3400qkFVOXoBRSAaY;
                }
            }
        }
        if (z && (verticalWidgetRun = this.f3237jtfZsNJMlC) != null) {
            DependencyNode dependencyNode3 = verticalWidgetRun.f3448puWeUzyhK;
            if (dependencyNode3.f3393fZsNJMl) {
                DependencyNode dependencyNode4 = verticalWidgetRun.f3446lCixm;
                if (dependencyNode4.f3393fZsNJMl) {
                    iM2338AaYbLdHgwGPDjtfZ2 = dependencyNode3.f3400qkFVOXoBRSAaY;
                    iM2338AaYbLdHgwGPDjtfZ4 = dependencyNode4.f3400qkFVOXoBRSAaY;
                }
            }
        }
        int i = iM2338AaYbLdHgwGPDjtfZ4 - iM2338AaYbLdHgwGPDjtfZ2;
        if (iM2338AaYbLdHgwGPDjtfZ3 - iM2338AaYbLdHgwGPDjtfZ < 0 || i < 0 || iM2338AaYbLdHgwGPDjtfZ == Integer.MIN_VALUE || iM2338AaYbLdHgwGPDjtfZ == Integer.MAX_VALUE || iM2338AaYbLdHgwGPDjtfZ2 == Integer.MIN_VALUE || iM2338AaYbLdHgwGPDjtfZ2 == Integer.MAX_VALUE || iM2338AaYbLdHgwGPDjtfZ3 == Integer.MIN_VALUE || iM2338AaYbLdHgwGPDjtfZ3 == Integer.MAX_VALUE || iM2338AaYbLdHgwGPDjtfZ4 == Integer.MIN_VALUE || iM2338AaYbLdHgwGPDjtfZ4 == Integer.MAX_VALUE) {
            iM2338AaYbLdHgwGPDjtfZ = 0;
            iM2338AaYbLdHgwGPDjtfZ4 = 0;
            iM2338AaYbLdHgwGPDjtfZ2 = 0;
            iM2338AaYbLdHgwGPDjtfZ3 = 0;
        }
        m2583fZsNJMlCix(iM2338AaYbLdHgwGPDjtfZ, iM2338AaYbLdHgwGPDjtfZ2, iM2338AaYbLdHgwGPDjtfZ3, iM2338AaYbLdHgwGPDjtfZ4);
    }

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public boolean m2622YbLdHgwG() {
        int size = this.f3250tfZsNJMlCixm.size();
        for (int i = 0; i < size; i++) {
            if (((ConstraintAnchor) this.f3250tfZsNJMlCixm.get(i)).m2543qkFVOXoB()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public void mo2623qkFVOXoB() {
        this.f3246VOXoBRSAaYb.m2553zyhKqkFVOX();
        this.f3212sNJMlCixm.m2553zyhKqkFVOX();
        this.f3184zyhKq.m2553zyhKqkFVOX();
        this.f3207YbLdHgwGPDjtfZsN.m2553zyhKqkFVOX();
        this.f3247Cixm.m2553zyhKqkFVOX();
        this.f3205x6428a58a.m2553zyhKqkFVOX();
        this.f3232ixm.m2553zyhKqkFVOX();
        this.f3249Cixm.m2553zyhKqkFVOX();
        this.f3172 = null;
        this.f3192XoBRSAaYbLdHgw = 0.0f;
        this.f3209Cixm = 0;
        this.f3231MlCixm = 0;
        this.f3198SAaYbLdH = 0.0f;
        this.f3224zyhK = -1;
        this.f3179Cixm = 0;
        this.f3164RSAaYbLdHg = 0;
        this.f3170EcrQTnpuW = 0;
        this.f3167hKqkFVOXoB = 0;
        this.f3254jtfZsNJMl = 0;
        this.f3173x30d4d93a = 0;
        this.f3183AaYbLdH = 0;
        float f = f3160XoBRSAaYbLdH;
        this.f3253oBRSAaYb = f;
        this.f3214xm = f;
        DimensionBehaviour[] dimensionBehaviourArr = this.f3162vIEcrQTnpuWeU;
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        dimensionBehaviourArr[0] = dimensionBehaviour;
        dimensionBehaviourArr[1] = dimensionBehaviour;
        this.f3219qkFVOXoB = null;
        this.f3168fZsNJMlCixm = 0;
        this.f3229sNJMlC = 0;
        this.f3252oBRSAaYbLdHgwGPD = null;
        this.f3187fZsNJMlCix = false;
        this.f3201hKqkFVO = false;
        this.f3255x9b5a29ab = 0;
        this.f3203zyhKq = 0;
        this.f3188JMlC = false;
        this.f3228qkFVOXoBRSAaY = false;
        float[] fArr = this.f3194tfZsNJ;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.f3204DjtfZsNJMl = -1;
        this.f3215ixm = -1;
        int[] iArr = this.f3213Cixm;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.f3238xm = 0;
        this.f3202sNJMlCixm = 0;
        this.f3186VOXoBRSAa = 1.0f;
        this.f3248jtfZsNJMlC = 1.0f;
        this.f3217EcrQTnpuWeUz = Integer.MAX_VALUE;
        this.f3230LdHgwGPDjtfZsNJM = Integer.MAX_VALUE;
        this.f3256hKqkFVOX = 0;
        this.f3191RSAaY = 0;
        this.f3222puWeUzyhK = false;
        this.f3200ZsNJMlCixm = -1;
        this.f3185EcrQTnpuWeU = 1.0f;
        this.f3221EcrQTnpuWeUzyhK = false;
        boolean[] zArr = this.f3239qkFVOXoBRSAaY;
        zArr[0] = true;
        zArr[1] = true;
        this.f3220YbLdHgw = false;
        boolean[] zArr2 = this.f3218YbLdHgwG;
        zArr2[0] = false;
        zArr2[1] = false;
        this.f3182lCixm = true;
        int[] iArr2 = this.f3235AaYbLdHgwGPDjtfZ;
        iArr2[0] = 0;
        iArr2[1] = 0;
        this.f3166DjtfZs = -1;
        this.f3210qkFVOXoB = -1;
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public ConstraintWidget m2624YbLdHgw(int i) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        if (i != 0) {
            if (i == 1 && (constraintAnchor2 = (constraintAnchor = this.f3212sNJMlCixm).f3146jtfZsNJMlC) != null && constraintAnchor2.f3146jtfZsNJMlC == constraintAnchor) {
                return constraintAnchor2.f3141RSAaYb;
            }
            return null;
        }
        ConstraintAnchor constraintAnchor3 = this.f3246VOXoBRSAaYb;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.f3146jtfZsNJMlC;
        if (constraintAnchor4 == null || constraintAnchor4.f3146jtfZsNJMlC != constraintAnchor3) {
            return null;
        }
        return constraintAnchor4.f3141RSAaYb;
    }

    /* JADX INFO: renamed from: ヹÆ㪦ªᾲºᄠEᤎcṹrⴲî㢟QㆈøⰰT㥧nᮗÌ〴p㮱uᔖWḙõ㴮e㣙UኦÈ㔢É㭲ÚᅕzᑬûᘼyድÅ㮽ÃዑÄⴟï㯴Ýᴛh㘬ôㄽK, reason: contains not printable characters */
    public void m2625EcrQTnpuWeUzyhK(int i) {
        this.f3231MlCixm = i;
        int i2 = this.f3183AaYbLdH;
        if (i < i2) {
            this.f3231MlCixm = i2;
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
    public boolean mo2522puWeUzyhK() {
        return this.f3229sNJMlC != 8;
    }

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public boolean m2626zyhK(int i) {
        return this.f3218YbLdHgwG[i];
    }

    /* JADX INFO: renamed from: 㕠ºửE㜛c㞬rᵹî㗧QヷøᮚT㚴nᎭÌ㥟pῲuῢW㨖õ㚙e㮋U㫾È㛠ÉᅤÚㄷz㶮û㷐y㠩Å㨇Ã㩷Ä, reason: contains not printable characters */
    public void m2627EcrQTnpuWeUzy(boolean z) {
        this.f3206OXoBRSAa = z;
    }

    /* JADX INFO: renamed from: 㖏nㅋÌᆺpᮓu㦵WᗴõᚤeᐤU㜵ÈᥕÉᤕÚᖒz㰩ûᵅy㸤ÅᓱÃ, reason: contains not printable characters */
    public void m2628npuWeUzy(int i) {
        this.f3213Cixm[1] = i;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public void m2629YbLdHgwGPDjtfZsN(ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i) {
        if (constraintAnchor.m2546puWeUzyhK() == this) {
            m2570fZsNJMl(constraintAnchor.m2548YbLdHgwGPDjtfZsN(), constraintAnchor2.m2546puWeUzyhK(), constraintAnchor2.m2548YbLdHgwGPDjtfZsN(), i);
        }
    }

    /* JADX INFO: renamed from: 㗿ÏᯚÂᇞq㻢ÍὶkᱨF㩍V㞎çⱼO㴀Õ㗾ØᦏXᅀÞⵓöㅸÒ㬟äₙoቘBḸíᅉüከÎⴽÔ㣕ý㠠R㵆SሁAᖣÑᲱaᥢêᚗã㡋æⷓY, reason: contains not printable characters */
    public void m2630qkFVOXoBRSAaY(DimensionBehaviour dimensionBehaviour) {
        this.f3162vIEcrQTnpuWeU[0] = dimensionBehaviour;
    }

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public void m2631sNJMlC() {
        this.f3208RSAaYbLdHgwGP = false;
        this.f3177EcrQTnpuWeU = false;
        this.f3244zyhKqkFVOX = false;
        this.f3240OXoBRSAaYbL = false;
        int size = this.f3250tfZsNJMlCixm.size();
        for (int i = 0; i < size; i++) {
            ((ConstraintAnchor) this.f3250tfZsNJMlCixm.get(i)).m2552OXoBRSAaYbL();
        }
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public int m2632LdHgwGPDjtfZsNJM() {
        ConstraintAnchor constraintAnchor = this.f3246VOXoBRSAaYb;
        int i = constraintAnchor != null ? constraintAnchor.f3147qkFVOXoBRSAaY : 0;
        ConstraintAnchor constraintAnchor2 = this.f3184zyhKq;
        return constraintAnchor2 != null ? i + constraintAnchor2.f3147qkFVOXoBRSAaY : i;
    }

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public final boolean m2633MlCixm(int i) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        int i2 = i * 2;
        ConstraintAnchor[] constraintAnchorArr = this.f3189LdHgwGPDjtfZ;
        ConstraintAnchor constraintAnchor3 = constraintAnchorArr[i2];
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.f3146jtfZsNJMlC;
        return (constraintAnchor4 == null || constraintAnchor4.f3146jtfZsNJMlC == constraintAnchor3 || (constraintAnchor2 = (constraintAnchor = constraintAnchorArr[i2 + 1]).f3146jtfZsNJMlC) == null || constraintAnchor2.f3146jtfZsNJMlC != constraintAnchor) ? false : true;
    }

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public int m2634ixm() {
        ConstraintWidget constraintWidget = this.f3172;
        return (constraintWidget == null || !(constraintWidget instanceof ConstraintWidgetContainer)) ? this.f3179Cixm : ((ConstraintWidgetContainer) constraintWidget).f3286sNJMlCi + this.f3179Cixm;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public void m2635zyhKq(LinearSystem linearSystem) {
        linearSystem.m2343zyhKqkFVOX(this.f3246VOXoBRSAaYb);
        linearSystem.m2343zyhKqkFVOX(this.f3212sNJMlCixm);
        linearSystem.m2343zyhKqkFVOX(this.f3184zyhKq);
        linearSystem.m2343zyhKqkFVOX(this.f3207YbLdHgwGPDjtfZsN);
        if (this.f3254jtfZsNJMl > 0) {
            linearSystem.m2343zyhKqkFVOX(this.f3247Cixm);
        }
    }

    /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ, reason: contains not printable characters */
    public void m2636Cixm(int i) {
        this.f3212sNJMlCixm.m2544ixm(i);
        this.f3164RSAaYbLdHg = i;
    }

    /* JADX INFO: renamed from: 㢺ëᑧ㻪ጛểᴰⳤ㘺㿖ᮛᇯㆯ㣚ᑁⅲᩆ, reason: contains not printable characters */
    public void m2637(int i) {
        if (i < 0) {
            this.f3173x30d4d93a = 0;
        } else {
            this.f3173x30d4d93a = i;
        }
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public int m2638AaYbLdHgwGPDjtfZ() {
        return this.f3224zyhK;
    }

    /* JADX INFO: renamed from: 㤲H㖉ì㜮gᳳwᥰáネGኔPፄDჂj㵸Çᖽt㟷âᔟÛⲠfᑲÁᅙà㹠Zみè㾎Ùᄃs㡪N㕄J㚖ÀけðⅤMᙵé㗯ú㫻l㡰þてùᖱòⳮÿ, reason: contains not printable characters */
    public void m2639HgwGPDjtfZsNJMl(int i) {
        this.f3246VOXoBRSAaYb.m2544ixm(i);
        this.f3179Cixm = i;
    }

    /* JADX INFO: renamed from: 㥁èỺÙⰂsⱊN㴾J㹆À㕾ð㖵M㾍é㗬úⱗlᖌþㄩù㲊òⱑÿ㐳Cᒶµ㸣ñ㨜å㽢i㧂xụm㴆Ëᓌë㗉㡷Ჸ㓟㣰㾷, reason: contains not printable characters */
    public void m2640sNJMlCixm(int i) {
        this.f3203zyhKq = i;
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public boolean m2641jtfZsNJMlC() {
        return (this instanceof VirtualLayout) || (this instanceof Guideline);
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public DimensionBehaviour m2642xm(int i) {
        if (i == 0) {
            return m2587RSAaY();
        }
        if (i == 1) {
            return m2580zyhKq();
        }
        return null;
    }

    /* JADX INFO: renamed from: 㧮èㅎÙㄖsミNᐹJᏇÀㄎðắM㢜é㛄úაl㞼þ㮔ù㺜ò㘴ÿ㖅C㧚µ㹏ñ㶿å㘓i, reason: contains not printable characters */
    public void m2643sNJMlCi(DimensionBehaviour dimensionBehaviour) {
        this.f3162vIEcrQTnpuWeU[1] = dimensionBehaviour;
    }

    /* JADX WARN: Code duplicated, block: B:190:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:192:0x02f5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:194:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:197:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:19:0x004d  */
    /* JADX WARN: Code duplicated, block: B:201:0x0307  */
    /* JADX WARN: Code duplicated, block: B:204:0x0313  */
    /* JADX WARN: Code duplicated, block: B:207:0x031a  */
    /* JADX WARN: Code duplicated, block: B:209:0x031e  */
    /* JADX WARN: Code duplicated, block: B:212:0x0339  */
    /* JADX WARN: Code duplicated, block: B:233:0x03a0  */
    /* JADX WARN: Code duplicated, block: B:248:0x0433  */
    /* JADX WARN: Code duplicated, block: B:265:0x0485  */
    /* JADX WARN: Code duplicated, block: B:268:0x0495  */
    /* JADX WARN: Code duplicated, block: B:269:0x0497  */
    /* JADX WARN: Code duplicated, block: B:271:0x049a  */
    /* JADX WARN: Code duplicated, block: B:293:0x04d2  */
    /* JADX WARN: Code duplicated, block: B:295:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:297:0x04f2  */
    /* JADX WARN: Code duplicated, block: B:299:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:301:0x0503  */
    /* JADX WARN: Code duplicated, block: B:302:0x050b  */
    /* JADX WARN: Code duplicated, block: B:308:0x0572  */
    /* JADX WARN: Code duplicated, block: B:310:0x0579  */
    /* JADX WARN: Code duplicated, block: B:312:0x0580  */
    /* JADX WARN: Code duplicated, block: B:313:0x058f  */
    /* JADX WARN: Code duplicated, block: B:314:0x0592  */
    /* JADX WARN: Code duplicated, block: B:317:0x05aa  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public void mo2525qkFVOXoBRSAaY(LinearSystem linearSystem, boolean z) {
        boolean z2;
        boolean z3;
        ConstraintWidget constraintWidget;
        ConstraintWidget constraintWidget2;
        boolean zM2574Cixm;
        boolean zM2592kFVOXoBRSAaY;
        int i;
        SolverVariable solverVariable;
        int i2;
        int i3;
        int i4;
        boolean z4;
        int i5;
        boolean z5;
        DimensionBehaviour dimensionBehaviour;
        DimensionBehaviour dimensionBehaviour2;
        boolean z6;
        SolverVariable solverVariable2;
        int i6;
        boolean z7;
        boolean z8;
        boolean z9;
        SolverVariable solverVariable3;
        SolverVariable solverVariable4;
        SolverVariable solverVariable5;
        int i7;
        char c;
        int i8;
        int i9;
        int i10;
        LinearSystem linearSystem2;
        ConstraintAnchor constraintAnchor;
        boolean z10;
        VerticalWidgetRun verticalWidgetRun;
        HorizontalWidgetRun horizontalWidgetRun;
        int i11;
        int i12;
        int i13;
        HorizontalWidgetRun horizontalWidgetRun2;
        VerticalWidgetRun verticalWidgetRun2;
        LinearSystem linearSystem3 = linearSystem;
        SolverVariable solverVariableM2343zyhKqkFVOX = linearSystem3.m2343zyhKqkFVOX(this.f3246VOXoBRSAaYb);
        SolverVariable solverVariableM2343zyhKqkFVOX2 = linearSystem3.m2343zyhKqkFVOX(this.f3184zyhKq);
        SolverVariable solverVariableM2343zyhKqkFVOX3 = linearSystem3.m2343zyhKqkFVOX(this.f3212sNJMlCixm);
        SolverVariable solverVariableM2343zyhKqkFVOX4 = linearSystem3.m2343zyhKqkFVOX(this.f3207YbLdHgwGPDjtfZsN);
        SolverVariable solverVariableM2343zyhKqkFVOX5 = linearSystem3.m2343zyhKqkFVOX(this.f3247Cixm);
        ConstraintWidget constraintWidget3 = this.f3172;
        if (constraintWidget3 == null) {
            z2 = false;
            z3 = false;
        } else {
            z3 = constraintWidget3 != null && constraintWidget3.f3162vIEcrQTnpuWeU[0] == DimensionBehaviour.WRAP_CONTENT;
            z2 = constraintWidget3 != null && constraintWidget3.f3162vIEcrQTnpuWeU[1] == DimensionBehaviour.WRAP_CONTENT;
            int i14 = this.f3196lCixm;
            if (i14 == 1) {
                z2 = false;
            } else if (i14 == 2) {
                z3 = false;
            } else if (i14 == 3) {
                z2 = false;
                z3 = false;
            }
        }
        if (this.f3229sNJMlC == 8 && !m2622YbLdHgwG()) {
            boolean[] zArr = this.f3218YbLdHgwG;
            if (!zArr[0] && !zArr[1]) {
                return;
            }
        }
        boolean z11 = this.f3208RSAaYbLdHgwGP;
        if (z11 || this.f3177EcrQTnpuWeU) {
            if (z11) {
                linearSystem3.m2339jtfZsNJMlC(solverVariableM2343zyhKqkFVOX, this.f3179Cixm);
                linearSystem3.m2339jtfZsNJMlC(solverVariableM2343zyhKqkFVOX2, this.f3179Cixm + this.f3209Cixm);
                if (z3 && (constraintWidget2 = this.f3172) != null) {
                    if (this.f3227YbLdHgwGPDjtfZsN) {
                        ConstraintWidgetContainer constraintWidgetContainer = (ConstraintWidgetContainer) constraintWidget2;
                        constraintWidgetContainer.m2682Cixm(this.f3246VOXoBRSAaYb);
                        constraintWidgetContainer.m2683fZsNJMlCixm(this.f3184zyhKq);
                    } else {
                        linearSystem3.m2333puWeUzyhK(linearSystem3.m2343zyhKqkFVOX(constraintWidget2.f3184zyhKq), solverVariableM2343zyhKqkFVOX2, 0, 5);
                    }
                }
            }
            if (this.f3177EcrQTnpuWeU) {
                linearSystem3.m2339jtfZsNJMlC(solverVariableM2343zyhKqkFVOX3, this.f3164RSAaYbLdHg);
                linearSystem3.m2339jtfZsNJMlC(solverVariableM2343zyhKqkFVOX4, this.f3164RSAaYbLdHg + this.f3231MlCixm);
                if (this.f3247Cixm.m2543qkFVOXoB()) {
                    linearSystem3.m2339jtfZsNJMlC(solverVariableM2343zyhKqkFVOX5, this.f3164RSAaYbLdHg + this.f3254jtfZsNJMl);
                }
                if (z2 && (constraintWidget = this.f3172) != null) {
                    if (this.f3227YbLdHgwGPDjtfZsN) {
                        ConstraintWidgetContainer constraintWidgetContainer2 = (ConstraintWidgetContainer) constraintWidget;
                        constraintWidgetContainer2.m2684vIEcr(this.f3212sNJMlCixm);
                        constraintWidgetContainer2.m2694ZsNJMlCi(this.f3207YbLdHgwGPDjtfZsN);
                    } else {
                        linearSystem3.m2333puWeUzyhK(linearSystem3.m2343zyhKqkFVOX(constraintWidget.f3207YbLdHgwGPDjtfZsN), solverVariableM2343zyhKqkFVOX4, 0, 5);
                    }
                }
            }
            if (this.f3208RSAaYbLdHgwGP && this.f3177EcrQTnpuWeU) {
                this.f3208RSAaYbLdHgwGP = false;
                this.f3177EcrQTnpuWeU = false;
                return;
            }
        }
        Metrics metrics = LinearSystem.f2469AaYbLdHgwGPDjtfZ;
        if (metrics != null) {
            metrics.f2508EcrQTnpuWeUz++;
        }
        if (z && (horizontalWidgetRun2 = this.f3245oBRSAaY) != null && (verticalWidgetRun2 = this.f3237jtfZsNJMlC) != null) {
            DependencyNode dependencyNode = horizontalWidgetRun2.f3448puWeUzyhK;
            if (dependencyNode.f3393fZsNJMl && horizontalWidgetRun2.f3446lCixm.f3393fZsNJMl && verticalWidgetRun2.f3448puWeUzyhK.f3393fZsNJMl && verticalWidgetRun2.f3446lCixm.f3393fZsNJMl) {
                if (metrics != null) {
                    metrics.f2518OXoBRSAaYbL++;
                }
                linearSystem3.m2339jtfZsNJMlC(solverVariableM2343zyhKqkFVOX, dependencyNode.f3400qkFVOXoBRSAaY);
                linearSystem3.m2339jtfZsNJMlC(solverVariableM2343zyhKqkFVOX2, this.f3245oBRSAaY.f3446lCixm.f3400qkFVOXoBRSAaY);
                linearSystem3.m2339jtfZsNJMlC(solverVariableM2343zyhKqkFVOX3, this.f3237jtfZsNJMlC.f3448puWeUzyhK.f3400qkFVOXoBRSAaY);
                linearSystem3.m2339jtfZsNJMlC(solverVariableM2343zyhKqkFVOX4, this.f3237jtfZsNJMlC.f3446lCixm.f3400qkFVOXoBRSAaY);
                linearSystem3.m2339jtfZsNJMlC(solverVariableM2343zyhKqkFVOX5, this.f3237jtfZsNJMlC.f3426YbLdHgwGPDjtfZsN.f3400qkFVOXoBRSAaY);
                if (this.f3172 != null) {
                    if (z3 && this.f3239qkFVOXoBRSAaY[0] && !m2574Cixm()) {
                        linearSystem3.m2333puWeUzyhK(linearSystem3.m2343zyhKqkFVOX(this.f3172.f3184zyhKq), solverVariableM2343zyhKqkFVOX2, 0, 8);
                    }
                    if (z2 && this.f3239qkFVOXoBRSAaY[1] && !m2592kFVOXoBRSAaY()) {
                        linearSystem3.m2333puWeUzyhK(linearSystem3.m2343zyhKqkFVOX(this.f3172.f3207YbLdHgwGPDjtfZsN), solverVariableM2343zyhKqkFVOX4, 0, 8);
                    }
                }
                this.f3208RSAaYbLdHgwGP = false;
                this.f3177EcrQTnpuWeU = false;
                return;
            }
        }
        if (metrics != null) {
            metrics.f2503DjtfZsNJMl++;
        }
        if (this.f3172 != null) {
            if (m2633MlCixm(0)) {
                ((ConstraintWidgetContainer) this.f3172).m2676fZsNJMlCixm(this, 0);
                zM2574Cixm = true;
                i13 = 1;
            } else {
                zM2574Cixm = m2574Cixm();
                i13 = 1;
            }
            if (m2633MlCixm(i13)) {
                ((ConstraintWidgetContainer) this.f3172).m2676fZsNJMlCixm(this, i13);
                zM2592kFVOXoBRSAaY = true;
            } else {
                zM2592kFVOXoBRSAaY = m2592kFVOXoBRSAaY();
            }
            if (!zM2574Cixm && z3 && this.f3229sNJMlC != 8 && this.f3246VOXoBRSAaYb.f3146jtfZsNJMlC == null && this.f3184zyhKq.f3146jtfZsNJMlC == null) {
                linearSystem3.m2333puWeUzyhK(linearSystem3.m2343zyhKqkFVOX(this.f3172.f3184zyhKq), solverVariableM2343zyhKqkFVOX2, 0, 1);
            }
            if (!zM2592kFVOXoBRSAaY && z2 && this.f3229sNJMlC != 8 && this.f3212sNJMlCixm.f3146jtfZsNJMlC == null && this.f3207YbLdHgwGPDjtfZsN.f3146jtfZsNJMlC == null && this.f3247Cixm == null) {
                linearSystem3.m2333puWeUzyhK(linearSystem3.m2343zyhKqkFVOX(this.f3172.f3207YbLdHgwGPDjtfZsN), solverVariableM2343zyhKqkFVOX4, 0, 1);
            }
        } else {
            zM2574Cixm = false;
            zM2592kFVOXoBRSAaY = false;
        }
        int i15 = this.f3209Cixm;
        int i16 = this.f3173x30d4d93a;
        if (i15 >= i16) {
            i16 = i15;
        }
        int i17 = this.f3231MlCixm;
        int i18 = this.f3183AaYbLdH;
        if (i17 >= i18) {
            i18 = i17;
        }
        DimensionBehaviour[] dimensionBehaviourArr = this.f3162vIEcrQTnpuWeU;
        DimensionBehaviour dimensionBehaviour3 = dimensionBehaviourArr[0];
        SolverVariable solverVariable6 = solverVariableM2343zyhKqkFVOX4;
        DimensionBehaviour dimensionBehaviour4 = DimensionBehaviour.MATCH_CONSTRAINT;
        boolean z12 = dimensionBehaviour3 != dimensionBehaviour4;
        DimensionBehaviour dimensionBehaviour5 = dimensionBehaviourArr[1];
        boolean z13 = zM2574Cixm;
        boolean z14 = dimensionBehaviour5 != dimensionBehaviour4;
        boolean z15 = zM2592kFVOXoBRSAaY;
        int i19 = this.f3224zyhK;
        this.f3200ZsNJMlCixm = i19;
        int i20 = i18;
        float f = this.f3198SAaYbLdH;
        this.f3185EcrQTnpuWeU = f;
        int i21 = this.f3238xm;
        int i22 = this.f3202sNJMlCixm;
        if (f > 0.0f) {
            i = i16;
            if (this.f3229sNJMlC != 8) {
                i2 = (dimensionBehaviour3 == dimensionBehaviour4 && i21 == 0) ? 3 : i21;
                int i23 = (dimensionBehaviour5 == dimensionBehaviour4 && i22 == 0) ? 3 : i22;
                if (dimensionBehaviour3 == dimensionBehaviour4 && dimensionBehaviour5 == dimensionBehaviour4) {
                    solverVariable = solverVariableM2343zyhKqkFVOX2;
                    i12 = 3;
                    if (i2 == 3 && i23 == 3) {
                        m2652bLdHgwGPDjt(z3, z2, z12, z14);
                    }
                    i20 = i20;
                    z4 = true;
                    i3 = i23;
                    i4 = i;
                    int[] iArr = this.f3235AaYbLdHgwGPDjtfZ;
                    iArr[0] = i2;
                    iArr[1] = i3;
                    this.f3222puWeUzyhK = z4;
                    if (z4) {
                        int i24 = this.f3200ZsNJMlCixm;
                        i5 = -1;
                        boolean z16 = i24 != 0 || i24 == -1;
                        if (z4 || !((i11 = this.f3200ZsNJMlCixm) == 1 || i11 == i5)) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        dimensionBehaviour = this.f3162vIEcrQTnpuWeU[0];
                        dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
                        if (dimensionBehaviour == dimensionBehaviour2 || !(this instanceof ConstraintWidgetContainer)) {
                            z6 = false;
                        } else {
                            z6 = true;
                        }
                        if (z6) {
                            i4 = 0;
                        }
                        boolean z17 = !this.f3249Cixm.m2542RSAaYbLdHgwGP();
                        boolean[] zArr2 = this.f3218YbLdHgwG;
                        boolean z18 = zArr2[0];
                        boolean z19 = zArr2[1];
                        if (this.f3204DjtfZsNJMl != 2 || this.f3208RSAaYbLdHgwGP) {
                            z9 = z3;
                            solverVariable2 = solverVariableM2343zyhKqkFVOX3;
                            z8 = z13;
                            z7 = z15;
                            i6 = i2;
                        } else {
                            if (z && (horizontalWidgetRun = this.f3245oBRSAaY) != null) {
                                DependencyNode dependencyNode2 = horizontalWidgetRun.f3448puWeUzyhK;
                                if (dependencyNode2.f3393fZsNJMl && horizontalWidgetRun.f3446lCixm.f3393fZsNJMl) {
                                    if (z) {
                                        linearSystem3.m2339jtfZsNJMlC(solverVariableM2343zyhKqkFVOX, dependencyNode2.f3400qkFVOXoBRSAaY);
                                        SolverVariable solverVariable7 = solverVariable;
                                        linearSystem3.m2339jtfZsNJMlC(solverVariable7, this.f3245oBRSAaY.f3446lCixm.f3400qkFVOXoBRSAaY);
                                        if (this.f3172 != null && z3 && this.f3239qkFVOXoBRSAaY[0] && !m2574Cixm()) {
                                            linearSystem3.m2333puWeUzyhK(linearSystem3.m2343zyhKqkFVOX(this.f3172.f3184zyhKq), solverVariable7, 0, 8);
                                        }
                                        solverVariable = solverVariable7;
                                    }
                                    z9 = z3;
                                    solverVariable2 = solverVariableM2343zyhKqkFVOX3;
                                    z8 = z13;
                                    z7 = z15;
                                    i6 = i2;
                                }
                            }
                            SolverVariable solverVariable8 = solverVariable;
                            ConstraintWidget constraintWidget4 = this.f3172;
                            SolverVariable solverVariableM2343zyhKqkFVOX6 = constraintWidget4 != null ? linearSystem3.m2343zyhKqkFVOX(constraintWidget4.f3184zyhKq) : null;
                            ConstraintWidget constraintWidget5 = this.f3172;
                            SolverVariable solverVariableM2343zyhKqkFVOX7 = constraintWidget5 != null ? linearSystem3.m2343zyhKqkFVOX(constraintWidget5.f3246VOXoBRSAaYb) : null;
                            boolean z20 = this.f3239qkFVOXoBRSAaY[0];
                            DimensionBehaviour[] dimensionBehaviourArr2 = this.f3162vIEcrQTnpuWeU;
                            DimensionBehaviour dimensionBehaviour6 = dimensionBehaviourArr2[0];
                            ConstraintAnchor constraintAnchor2 = this.f3246VOXoBRSAaYb;
                            i6 = i2;
                            ConstraintAnchor constraintAnchor3 = this.f3184zyhKq;
                            z4 = z4;
                            z9 = z3;
                            int i25 = this.f3179Cixm;
                            boolean z21 = z16;
                            SolverVariable solverVariable9 = solverVariableM2343zyhKqkFVOX7;
                            int i26 = this.f3173x30d4d93a;
                            int i27 = this.f3213Cixm[0];
                            float f2 = this.f3253oBRSAaYb;
                            boolean z22 = dimensionBehaviourArr2[1] == dimensionBehaviour4;
                            solverVariableM2343zyhKqkFVOX = solverVariableM2343zyhKqkFVOX;
                            solverVariable6 = solverVariable6;
                            dimensionBehaviour4 = dimensionBehaviour4;
                            z2 = z2;
                            z8 = z13;
                            z7 = z15;
                            dimensionBehaviour2 = dimensionBehaviour2;
                            solverVariable = solverVariable8;
                            solverVariable2 = solverVariableM2343zyhKqkFVOX3;
                            linearSystem3 = linearSystem;
                            m2578lCixm(linearSystem3, true, z9, z2, z20, solverVariable9, solverVariableM2343zyhKqkFVOX6, dimensionBehaviour6, z6, constraintAnchor2, constraintAnchor3, i25, i4, i26, i27, f2, z21, z22, z8, z7, z18, i6, i3, this.f3256hKqkFVOX, this.f3217EcrQTnpuWeUz, this.f3186VOXoBRSAa, z17);
                        }
                        if (z || (verticalWidgetRun = this.f3237jtfZsNJMlC) == null) {
                            solverVariable3 = solverVariable2;
                            solverVariable4 = solverVariable6;
                            solverVariable5 = r24;
                            i7 = 0;
                            c = 1;
                            i8 = 8;
                            i9 = 1;
                        } else {
                            DependencyNode dependencyNode3 = verticalWidgetRun.f3448puWeUzyhK;
                            if (dependencyNode3.f3393fZsNJMl && verticalWidgetRun.f3446lCixm.f3393fZsNJMl) {
                                int i28 = dependencyNode3.f3400qkFVOXoBRSAaY;
                                solverVariable3 = solverVariable2;
                                linearSystem3.m2339jtfZsNJMlC(solverVariable3, i28);
                                solverVariable4 = solverVariable6;
                                linearSystem3.m2339jtfZsNJMlC(solverVariable4, this.f3237jtfZsNJMlC.f3446lCixm.f3400qkFVOXoBRSAaY);
                                solverVariable5 = solverVariableM2343zyhKqkFVOX5;
                                linearSystem3.m2339jtfZsNJMlC(solverVariable5, this.f3237jtfZsNJMlC.f3426YbLdHgwGPDjtfZsN.f3400qkFVOXoBRSAaY);
                                ConstraintWidget constraintWidget6 = this.f3172;
                                if (constraintWidget6 == null || z7 || !z2) {
                                    i7 = 0;
                                    c = 1;
                                } else {
                                    c = 1;
                                    if (this.f3239qkFVOXoBRSAaY[1]) {
                                        i7 = 0;
                                        i8 = 8;
                                        linearSystem3.m2333puWeUzyhK(linearSystem3.m2343zyhKqkFVOX(constraintWidget6.f3207YbLdHgwGPDjtfZsN), solverVariable4, 0, 8);
                                    } else {
                                        i7 = 0;
                                    }
                                    i9 = i7;
                                }
                                i8 = 8;
                                i9 = i7;
                            } else {
                                solverVariable3 = solverVariable2;
                                solverVariable4 = solverVariable6;
                                solverVariable5 = r24;
                                i7 = 0;
                                c = 1;
                                i8 = 8;
                                i9 = 1;
                            }
                        }
                        if (this.f3215ixm == 2) {
                            i10 = i7;
                        } else {
                            i10 = i9;
                        }
                        if (i10 == 0 && !this.f3177EcrQTnpuWeU) {
                            boolean z23 = (this.f3162vIEcrQTnpuWeU[c] == dimensionBehaviour2 && (this instanceof ConstraintWidgetContainer)) ? c : i7;
                            int i29 = z23 != 0 ? i7 : i20;
                            ConstraintWidget constraintWidget7 = this.f3172;
                            SolverVariable solverVariableM2343zyhKqkFVOX8 = constraintWidget7 != null ? linearSystem3.m2343zyhKqkFVOX(constraintWidget7.f3207YbLdHgwGPDjtfZsN) : null;
                            ConstraintWidget constraintWidget8 = this.f3172;
                            SolverVariable solverVariableM2343zyhKqkFVOX9 = constraintWidget8 != null ? linearSystem3.m2343zyhKqkFVOX(constraintWidget8.f3212sNJMlCixm) : null;
                            if (this.f3254jtfZsNJMl <= 0) {
                                z10 = z17;
                                if (this.f3229sNJMlC == i8) {
                                    constraintAnchor = this.f3247Cixm;
                                    if (constraintAnchor.f3146jtfZsNJMlC != null) {
                                        linearSystem3.m2344oBRSAaY(solverVariable5, solverVariable3, m2649zyhKqkFVOX(), i8);
                                        linearSystem3.m2344oBRSAaY(solverVariable5, linearSystem3.m2343zyhKqkFVOX(this.f3247Cixm.f3146jtfZsNJMlC), this.f3247Cixm.m2550jtfZsNJMlC(), i8);
                                        if (z2) {
                                            linearSystem3.m2333puWeUzyhK(solverVariableM2343zyhKqkFVOX8, linearSystem3.m2343zyhKqkFVOX(this.f3207YbLdHgwGPDjtfZsN), i7, 5);
                                        }
                                        z10 = i7;
                                    } else if (this.f3229sNJMlC == i8) {
                                        linearSystem3.m2344oBRSAaY(solverVariable5, solverVariable3, constraintAnchor.m2550jtfZsNJMlC(), i8);
                                        z10 = z17;
                                    } else {
                                        linearSystem3.m2344oBRSAaY(solverVariable5, solverVariable3, m2649zyhKqkFVOX(), i8);
                                        z10 = z17;
                                    }
                                }
                            } else {
                                constraintAnchor = this.f3247Cixm;
                                if (constraintAnchor.f3146jtfZsNJMlC != null) {
                                    linearSystem3.m2344oBRSAaY(solverVariable5, solverVariable3, m2649zyhKqkFVOX(), i8);
                                    linearSystem3.m2344oBRSAaY(solverVariable5, linearSystem3.m2343zyhKqkFVOX(this.f3247Cixm.f3146jtfZsNJMlC), this.f3247Cixm.m2550jtfZsNJMlC(), i8);
                                    if (z2) {
                                        linearSystem3.m2333puWeUzyhK(solverVariableM2343zyhKqkFVOX8, linearSystem3.m2343zyhKqkFVOX(this.f3207YbLdHgwGPDjtfZsN), i7, 5);
                                    }
                                    z10 = i7;
                                } else if (this.f3229sNJMlC == i8) {
                                    linearSystem3.m2344oBRSAaY(solverVariable5, solverVariable3, constraintAnchor.m2550jtfZsNJMlC(), i8);
                                    z10 = z17;
                                } else {
                                    linearSystem3.m2344oBRSAaY(solverVariable5, solverVariable3, m2649zyhKqkFVOX(), i8);
                                    z10 = z17;
                                }
                            }
                            boolean z24 = this.f3239qkFVOXoBRSAaY[c];
                            DimensionBehaviour[] dimensionBehaviourArr3 = this.f3162vIEcrQTnpuWeU;
                            int i30 = i7;
                            char c2 = c;
                            m2578lCixm(linearSystem, false, z2, z9, z24, solverVariableM2343zyhKqkFVOX9, solverVariableM2343zyhKqkFVOX8, dimensionBehaviourArr3[c], z23, this.f3212sNJMlCixm, this.f3207YbLdHgwGPDjtfZsN, this.f3164RSAaYbLdHg, i29, this.f3183AaYbLdH, this.f3213Cixm[c2], this.f3214xm, z5, dimensionBehaviourArr3[i30] == dimensionBehaviour4 ? c2 : i30, z7, z8, z19, i3, i6, this.f3191RSAaY, this.f3230LdHgwGPDjtfZsNJM, this.f3248jtfZsNJMlC, z10);
                        }
                        if (!z4) {
                            linearSystem2 = linearSystem;
                        } else if (this.f3200ZsNJMlCixm == 1) {
                            linearSystem.m2335YbLdHgwGPDjtfZsN(solverVariable4, solverVariable3, solverVariable, solverVariableM2343zyhKqkFVOX, this.f3185EcrQTnpuWeU, 8);
                            linearSystem2 = linearSystem;
                        } else {
                            linearSystem.m2335YbLdHgwGPDjtfZsN(solverVariable, solverVariableM2343zyhKqkFVOX, solverVariable4, solverVariable3, this.f3185EcrQTnpuWeU, 8);
                            linearSystem2 = linearSystem;
                        }
                        if (this.f3249Cixm.m2542RSAaYbLdHgwGP()) {
                            linearSystem2.m2319EcrQTnpuWeUzy(this, this.f3249Cixm.m2537fZsNJMl().m2546puWeUzyhK(), (float) Math.toRadians(this.f3192XoBRSAaYbLdHgw + 90.0f), this.f3249Cixm.m2550jtfZsNJMlC());
                        }
                        this.f3208RSAaYbLdHgwGP = false;
                        this.f3177EcrQTnpuWeU = false;
                    }
                    i5 = -1;
                    if (z4) {
                        z5 = false;
                    } else {
                        z5 = false;
                    }
                    dimensionBehaviour = this.f3162vIEcrQTnpuWeU[0];
                    dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
                    if (dimensionBehaviour == dimensionBehaviour2) {
                        z6 = false;
                    } else {
                        z6 = false;
                    }
                    if (z6) {
                        i4 = 0;
                    }
                    boolean z110 = !this.f3249Cixm.m2542RSAaYbLdHgwGP();
                    boolean[] zArr3 = this.f3218YbLdHgwG;
                    boolean z111 = zArr3[0];
                    boolean z112 = zArr3[1];
                    if (this.f3204DjtfZsNJMl != 2) {
                        z9 = z3;
                        solverVariable2 = solverVariableM2343zyhKqkFVOX3;
                        z8 = z13;
                        z7 = z15;
                        i6 = i2;
                    } else {
                        z9 = z3;
                        solverVariable2 = solverVariableM2343zyhKqkFVOX3;
                        z8 = z13;
                        z7 = z15;
                        i6 = i2;
                    }
                    if (z) {
                        solverVariable3 = solverVariable2;
                        solverVariable4 = solverVariable6;
                        solverVariable5 = r24;
                        i7 = 0;
                        c = 1;
                        i8 = 8;
                        i9 = 1;
                    } else {
                        solverVariable3 = solverVariable2;
                        solverVariable4 = solverVariable6;
                        solverVariable5 = r24;
                        i7 = 0;
                        c = 1;
                        i8 = 8;
                        i9 = 1;
                    }
                    if (this.f3215ixm == 2) {
                        i10 = i7;
                    } else {
                        i10 = i9;
                    }
                    if (i10 == 0) {
                    }
                    if (!z4) {
                        linearSystem2 = linearSystem;
                    } else if (this.f3200ZsNJMlCixm == 1) {
                        linearSystem.m2335YbLdHgwGPDjtfZsN(solverVariable4, solverVariable3, solverVariable, solverVariableM2343zyhKqkFVOX, this.f3185EcrQTnpuWeU, 8);
                        linearSystem2 = linearSystem;
                    } else {
                        linearSystem.m2335YbLdHgwGPDjtfZsN(solverVariable, solverVariableM2343zyhKqkFVOX, solverVariable4, solverVariable3, this.f3185EcrQTnpuWeU, 8);
                        linearSystem2 = linearSystem;
                    }
                    if (this.f3249Cixm.m2542RSAaYbLdHgwGP()) {
                        linearSystem2.m2319EcrQTnpuWeUzy(this, this.f3249Cixm.m2537fZsNJMl().m2546puWeUzyhK(), (float) Math.toRadians(this.f3192XoBRSAaYbLdHgw + 90.0f), this.f3249Cixm.m2550jtfZsNJMlC());
                    }
                    this.f3208RSAaYbLdHgwGP = false;
                    this.f3177EcrQTnpuWeU = false;
                }
                solverVariable = solverVariableM2343zyhKqkFVOX2;
                i12 = 3;
                if (dimensionBehaviour3 == dimensionBehaviour4 && i2 == i12) {
                    this.f3200ZsNJMlCixm = 0;
                    int i31 = (int) (i17 * f);
                    if (dimensionBehaviour5 != dimensionBehaviour4) {
                        i2 = 4;
                        i3 = i23;
                        i4 = i31;
                    } else {
                        solverVariable6 = solverVariable6;
                        i20 = i20;
                        i3 = i23;
                        i4 = i31;
                        z4 = true;
                    }
                } else {
                    if (dimensionBehaviour5 == dimensionBehaviour4 && i23 == i12) {
                        this.f3200ZsNJMlCixm = 1;
                        if (i19 == -1) {
                            this.f3185EcrQTnpuWeU = 1.0f / f;
                        }
                        i20 = (int) (this.f3185EcrQTnpuWeU * i15);
                        if (dimensionBehaviour3 != dimensionBehaviour4) {
                            solverVariable6 = solverVariable6;
                            i4 = i;
                            z4 = false;
                            i3 = 4;
                        }
                    } else {
                        i20 = i20;
                    }
                    z4 = true;
                    i3 = i23;
                    i4 = i;
                }
                int[] iArr2 = this.f3235AaYbLdHgwGPDjtfZ;
                iArr2[0] = i2;
                iArr2[1] = i3;
                this.f3222puWeUzyhK = z4;
                if (z4) {
                    int i210 = this.f3200ZsNJMlCixm;
                    i5 = -1;
                    if (i210 != 0) {
                    }
                    if (z4) {
                        z5 = false;
                    } else {
                        z5 = false;
                    }
                    dimensionBehaviour = this.f3162vIEcrQTnpuWeU[0];
                    dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
                    if (dimensionBehaviour == dimensionBehaviour2) {
                        z6 = false;
                    } else {
                        z6 = false;
                    }
                    if (z6) {
                        i4 = 0;
                    }
                    boolean z113 = !this.f3249Cixm.m2542RSAaYbLdHgwGP();
                    boolean[] zArr4 = this.f3218YbLdHgwG;
                    boolean z114 = zArr4[0];
                    boolean z115 = zArr4[1];
                    if (this.f3204DjtfZsNJMl != 2) {
                        z9 = z3;
                        solverVariable2 = solverVariableM2343zyhKqkFVOX3;
                        z8 = z13;
                        z7 = z15;
                        i6 = i2;
                    } else {
                        z9 = z3;
                        solverVariable2 = solverVariableM2343zyhKqkFVOX3;
                        z8 = z13;
                        z7 = z15;
                        i6 = i2;
                    }
                    if (z) {
                        solverVariable3 = solverVariable2;
                        solverVariable4 = solverVariable6;
                        solverVariable5 = r24;
                        i7 = 0;
                        c = 1;
                        i8 = 8;
                        i9 = 1;
                    } else {
                        solverVariable3 = solverVariable2;
                        solverVariable4 = solverVariable6;
                        solverVariable5 = r24;
                        i7 = 0;
                        c = 1;
                        i8 = 8;
                        i9 = 1;
                    }
                    if (this.f3215ixm == 2) {
                        i10 = i7;
                    } else {
                        i10 = i9;
                    }
                    if (i10 == 0) {
                    }
                    if (!z4) {
                        linearSystem2 = linearSystem;
                    } else if (this.f3200ZsNJMlCixm == 1) {
                        linearSystem.m2335YbLdHgwGPDjtfZsN(solverVariable4, solverVariable3, solverVariable, solverVariableM2343zyhKqkFVOX, this.f3185EcrQTnpuWeU, 8);
                        linearSystem2 = linearSystem;
                    } else {
                        linearSystem.m2335YbLdHgwGPDjtfZsN(solverVariable, solverVariableM2343zyhKqkFVOX, solverVariable4, solverVariable3, this.f3185EcrQTnpuWeU, 8);
                        linearSystem2 = linearSystem;
                    }
                    if (this.f3249Cixm.m2542RSAaYbLdHgwGP()) {
                        linearSystem2.m2319EcrQTnpuWeUzy(this, this.f3249Cixm.m2537fZsNJMl().m2546puWeUzyhK(), (float) Math.toRadians(this.f3192XoBRSAaYbLdHgw + 90.0f), this.f3249Cixm.m2550jtfZsNJMlC());
                    }
                    this.f3208RSAaYbLdHgwGP = false;
                    this.f3177EcrQTnpuWeU = false;
                }
                i5 = -1;
                if (z4) {
                    z5 = false;
                } else {
                    z5 = false;
                }
                dimensionBehaviour = this.f3162vIEcrQTnpuWeU[0];
                dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
                if (dimensionBehaviour == dimensionBehaviour2) {
                    z6 = false;
                } else {
                    z6 = false;
                }
                if (z6) {
                    i4 = 0;
                }
                boolean z116 = !this.f3249Cixm.m2542RSAaYbLdHgwGP();
                boolean[] zArr5 = this.f3218YbLdHgwG;
                boolean z117 = zArr5[0];
                boolean z118 = zArr5[1];
                if (this.f3204DjtfZsNJMl != 2) {
                    z9 = z3;
                    solverVariable2 = solverVariableM2343zyhKqkFVOX3;
                    z8 = z13;
                    z7 = z15;
                    i6 = i2;
                } else {
                    z9 = z3;
                    solverVariable2 = solverVariableM2343zyhKqkFVOX3;
                    z8 = z13;
                    z7 = z15;
                    i6 = i2;
                }
                if (z) {
                    solverVariable3 = solverVariable2;
                    solverVariable4 = solverVariable6;
                    solverVariable5 = r24;
                    i7 = 0;
                    c = 1;
                    i8 = 8;
                    i9 = 1;
                } else {
                    solverVariable3 = solverVariable2;
                    solverVariable4 = solverVariable6;
                    solverVariable5 = r24;
                    i7 = 0;
                    c = 1;
                    i8 = 8;
                    i9 = 1;
                }
                if (this.f3215ixm == 2) {
                    i10 = i7;
                } else {
                    i10 = i9;
                }
                if (i10 == 0) {
                }
                if (!z4) {
                    linearSystem2 = linearSystem;
                } else if (this.f3200ZsNJMlCixm == 1) {
                    linearSystem.m2335YbLdHgwGPDjtfZsN(solverVariable4, solverVariable3, solverVariable, solverVariableM2343zyhKqkFVOX, this.f3185EcrQTnpuWeU, 8);
                    linearSystem2 = linearSystem;
                } else {
                    linearSystem.m2335YbLdHgwGPDjtfZsN(solverVariable, solverVariableM2343zyhKqkFVOX, solverVariable4, solverVariable3, this.f3185EcrQTnpuWeU, 8);
                    linearSystem2 = linearSystem;
                }
                if (this.f3249Cixm.m2542RSAaYbLdHgwGP()) {
                    linearSystem2.m2319EcrQTnpuWeUzy(this, this.f3249Cixm.m2537fZsNJMl().m2546puWeUzyhK(), (float) Math.toRadians(this.f3192XoBRSAaYbLdHgw + 90.0f), this.f3249Cixm.m2550jtfZsNJMlC());
                }
                this.f3208RSAaYbLdHgwGP = false;
                this.f3177EcrQTnpuWeU = false;
            }
            z4 = false;
            int[] iArr3 = this.f3235AaYbLdHgwGPDjtfZ;
            iArr3[0] = i2;
            iArr3[1] = i3;
            this.f3222puWeUzyhK = z4;
            if (z4) {
                int i211 = this.f3200ZsNJMlCixm;
                i5 = -1;
                if (i211 != 0) {
                }
                if (z4) {
                    z5 = false;
                } else {
                    z5 = false;
                }
                dimensionBehaviour = this.f3162vIEcrQTnpuWeU[0];
                dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
                if (dimensionBehaviour == dimensionBehaviour2) {
                    z6 = false;
                } else {
                    z6 = false;
                }
                if (z6) {
                    i4 = 0;
                }
                boolean z119 = !this.f3249Cixm.m2542RSAaYbLdHgwGP();
                boolean[] zArr6 = this.f3218YbLdHgwG;
                boolean z1110 = zArr6[0];
                boolean z1111 = zArr6[1];
                if (this.f3204DjtfZsNJMl != 2) {
                    z9 = z3;
                    solverVariable2 = solverVariableM2343zyhKqkFVOX3;
                    z8 = z13;
                    z7 = z15;
                    i6 = i2;
                } else {
                    z9 = z3;
                    solverVariable2 = solverVariableM2343zyhKqkFVOX3;
                    z8 = z13;
                    z7 = z15;
                    i6 = i2;
                }
                if (z) {
                    solverVariable3 = solverVariable2;
                    solverVariable4 = solverVariable6;
                    solverVariable5 = r24;
                    i7 = 0;
                    c = 1;
                    i8 = 8;
                    i9 = 1;
                } else {
                    solverVariable3 = solverVariable2;
                    solverVariable4 = solverVariable6;
                    solverVariable5 = r24;
                    i7 = 0;
                    c = 1;
                    i8 = 8;
                    i9 = 1;
                }
                if (this.f3215ixm == 2) {
                    i10 = i7;
                } else {
                    i10 = i9;
                }
                if (i10 == 0) {
                }
                if (!z4) {
                    linearSystem2 = linearSystem;
                } else if (this.f3200ZsNJMlCixm == 1) {
                    linearSystem.m2335YbLdHgwGPDjtfZsN(solverVariable4, solverVariable3, solverVariable, solverVariableM2343zyhKqkFVOX, this.f3185EcrQTnpuWeU, 8);
                    linearSystem2 = linearSystem;
                } else {
                    linearSystem.m2335YbLdHgwGPDjtfZsN(solverVariable, solverVariableM2343zyhKqkFVOX, solverVariable4, solverVariable3, this.f3185EcrQTnpuWeU, 8);
                    linearSystem2 = linearSystem;
                }
                if (this.f3249Cixm.m2542RSAaYbLdHgwGP()) {
                    linearSystem2.m2319EcrQTnpuWeUzy(this, this.f3249Cixm.m2537fZsNJMl().m2546puWeUzyhK(), (float) Math.toRadians(this.f3192XoBRSAaYbLdHgw + 90.0f), this.f3249Cixm.m2550jtfZsNJMlC());
                }
                this.f3208RSAaYbLdHgwGP = false;
                this.f3177EcrQTnpuWeU = false;
            }
            i5 = -1;
            if (z4) {
                z5 = false;
            } else {
                z5 = false;
            }
            dimensionBehaviour = this.f3162vIEcrQTnpuWeU[0];
            dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
            if (dimensionBehaviour == dimensionBehaviour2) {
                z6 = false;
            } else {
                z6 = false;
            }
            if (z6) {
                i4 = 0;
            }
            boolean z1112 = !this.f3249Cixm.m2542RSAaYbLdHgwGP();
            boolean[] zArr7 = this.f3218YbLdHgwG;
            boolean z1113 = zArr7[0];
            boolean z1114 = zArr7[1];
            if (this.f3204DjtfZsNJMl != 2) {
                z9 = z3;
                solverVariable2 = solverVariableM2343zyhKqkFVOX3;
                z8 = z13;
                z7 = z15;
                i6 = i2;
            } else {
                z9 = z3;
                solverVariable2 = solverVariableM2343zyhKqkFVOX3;
                z8 = z13;
                z7 = z15;
                i6 = i2;
            }
            if (z) {
                solverVariable3 = solverVariable2;
                solverVariable4 = solverVariable6;
                solverVariable5 = r24;
                i7 = 0;
                c = 1;
                i8 = 8;
                i9 = 1;
            } else {
                solverVariable3 = solverVariable2;
                solverVariable4 = solverVariable6;
                solverVariable5 = r24;
                i7 = 0;
                c = 1;
                i8 = 8;
                i9 = 1;
            }
            if (this.f3215ixm == 2) {
                i10 = i7;
            } else {
                i10 = i9;
            }
            if (i10 == 0) {
            }
            if (!z4) {
                linearSystem2 = linearSystem;
            } else if (this.f3200ZsNJMlCixm == 1) {
                linearSystem.m2335YbLdHgwGPDjtfZsN(solverVariable4, solverVariable3, solverVariable, solverVariableM2343zyhKqkFVOX, this.f3185EcrQTnpuWeU, 8);
                linearSystem2 = linearSystem;
            } else {
                linearSystem.m2335YbLdHgwGPDjtfZsN(solverVariable, solverVariableM2343zyhKqkFVOX, solverVariable4, solverVariable3, this.f3185EcrQTnpuWeU, 8);
                linearSystem2 = linearSystem;
            }
            if (this.f3249Cixm.m2542RSAaYbLdHgwGP()) {
                linearSystem2.m2319EcrQTnpuWeUzy(this, this.f3249Cixm.m2537fZsNJMl().m2546puWeUzyhK(), (float) Math.toRadians(this.f3192XoBRSAaYbLdHgw + 90.0f), this.f3249Cixm.m2550jtfZsNJMlC());
            }
            this.f3208RSAaYbLdHgwGP = false;
            this.f3177EcrQTnpuWeU = false;
        }
        i = i16;
        solverVariable = solverVariableM2343zyhKqkFVOX2;
        i2 = i21;
        i3 = i22;
        i4 = i;
        z4 = false;
        int[] iArr4 = this.f3235AaYbLdHgwGPDjtfZ;
        iArr4[0] = i2;
        iArr4[1] = i3;
        this.f3222puWeUzyhK = z4;
        if (z4) {
            int i212 = this.f3200ZsNJMlCixm;
            i5 = -1;
            if (i212 != 0) {
            }
            if (z4) {
                z5 = false;
            } else {
                z5 = false;
            }
            dimensionBehaviour = this.f3162vIEcrQTnpuWeU[0];
            dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
            if (dimensionBehaviour == dimensionBehaviour2) {
                z6 = false;
            } else {
                z6 = false;
            }
            if (z6) {
                i4 = 0;
            }
            boolean z1115 = !this.f3249Cixm.m2542RSAaYbLdHgwGP();
            boolean[] zArr8 = this.f3218YbLdHgwG;
            boolean z1116 = zArr8[0];
            boolean z1117 = zArr8[1];
            if (this.f3204DjtfZsNJMl != 2) {
                z9 = z3;
                solverVariable2 = solverVariableM2343zyhKqkFVOX3;
                z8 = z13;
                z7 = z15;
                i6 = i2;
            } else {
                z9 = z3;
                solverVariable2 = solverVariableM2343zyhKqkFVOX3;
                z8 = z13;
                z7 = z15;
                i6 = i2;
            }
            if (z) {
                solverVariable3 = solverVariable2;
                solverVariable4 = solverVariable6;
                solverVariable5 = r24;
                i7 = 0;
                c = 1;
                i8 = 8;
                i9 = 1;
            } else {
                solverVariable3 = solverVariable2;
                solverVariable4 = solverVariable6;
                solverVariable5 = r24;
                i7 = 0;
                c = 1;
                i8 = 8;
                i9 = 1;
            }
            if (this.f3215ixm == 2) {
                i10 = i7;
            } else {
                i10 = i9;
            }
            if (i10 == 0) {
            }
            if (!z4) {
                linearSystem2 = linearSystem;
            } else if (this.f3200ZsNJMlCixm == 1) {
                linearSystem.m2335YbLdHgwGPDjtfZsN(solverVariable4, solverVariable3, solverVariable, solverVariableM2343zyhKqkFVOX, this.f3185EcrQTnpuWeU, 8);
                linearSystem2 = linearSystem;
            } else {
                linearSystem.m2335YbLdHgwGPDjtfZsN(solverVariable, solverVariableM2343zyhKqkFVOX, solverVariable4, solverVariable3, this.f3185EcrQTnpuWeU, 8);
                linearSystem2 = linearSystem;
            }
            if (this.f3249Cixm.m2542RSAaYbLdHgwGP()) {
                linearSystem2.m2319EcrQTnpuWeUzy(this, this.f3249Cixm.m2537fZsNJMl().m2546puWeUzyhK(), (float) Math.toRadians(this.f3192XoBRSAaYbLdHgw + 90.0f), this.f3249Cixm.m2550jtfZsNJMlC());
            }
            this.f3208RSAaYbLdHgwGP = false;
            this.f3177EcrQTnpuWeU = false;
        }
        i5 = -1;
        if (z4) {
            z5 = false;
        } else {
            z5 = false;
        }
        dimensionBehaviour = this.f3162vIEcrQTnpuWeU[0];
        dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
        if (dimensionBehaviour == dimensionBehaviour2) {
            z6 = false;
        } else {
            z6 = false;
        }
        if (z6) {
            i4 = 0;
        }
        boolean z1118 = !this.f3249Cixm.m2542RSAaYbLdHgwGP();
        boolean[] zArr9 = this.f3218YbLdHgwG;
        boolean z1119 = zArr9[0];
        boolean z11110 = zArr9[1];
        if (this.f3204DjtfZsNJMl != 2) {
            z9 = z3;
            solverVariable2 = solverVariableM2343zyhKqkFVOX3;
            z8 = z13;
            z7 = z15;
            i6 = i2;
        } else {
            z9 = z3;
            solverVariable2 = solverVariableM2343zyhKqkFVOX3;
            z8 = z13;
            z7 = z15;
            i6 = i2;
        }
        if (z) {
            solverVariable3 = solverVariable2;
            solverVariable4 = solverVariable6;
            solverVariable5 = r24;
            i7 = 0;
            c = 1;
            i8 = 8;
            i9 = 1;
        } else {
            solverVariable3 = solverVariable2;
            solverVariable4 = solverVariable6;
            solverVariable5 = r24;
            i7 = 0;
            c = 1;
            i8 = 8;
            i9 = 1;
        }
        if (this.f3215ixm == 2) {
            i10 = i7;
        } else {
            i10 = i9;
        }
        if (i10 == 0) {
        }
        if (!z4) {
            linearSystem2 = linearSystem;
        } else if (this.f3200ZsNJMlCixm == 1) {
            linearSystem.m2335YbLdHgwGPDjtfZsN(solverVariable4, solverVariable3, solverVariable, solverVariableM2343zyhKqkFVOX, this.f3185EcrQTnpuWeU, 8);
            linearSystem2 = linearSystem;
        } else {
            linearSystem.m2335YbLdHgwGPDjtfZsN(solverVariable, solverVariableM2343zyhKqkFVOX, solverVariable4, solverVariable3, this.f3185EcrQTnpuWeU, 8);
            linearSystem2 = linearSystem;
        }
        if (this.f3249Cixm.m2542RSAaYbLdHgwGP()) {
            linearSystem2.m2319EcrQTnpuWeUzy(this, this.f3249Cixm.m2537fZsNJMl().m2546puWeUzyhK(), (float) Math.toRadians(this.f3192XoBRSAaYbLdHgw + 90.0f), this.f3249Cixm.m2550jtfZsNJMlC());
        }
        this.f3208RSAaYbLdHgwGP = false;
        this.f3177EcrQTnpuWeU = false;
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public float m2644OXoBRSAaYbL(int i) {
        if (i == 0) {
            return this.f3253oBRSAaYb;
        }
        if (i == 1) {
            return this.f3214xm;
        }
        return -1.0f;
    }

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public boolean m2645JMlC() {
        return this.f3220YbLdHgw;
    }

    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ, reason: contains not printable characters */
    public void m2646Cixm(String str) {
        this.f3211HgwGPDjtf = str;
    }

    /* JADX INFO: renamed from: 㰋Dⱙj㫇Çᕃtℌâ㸰Û㻺fぴÁᾌàⰭZᭋè㵩ÙⱎsↇNᴚJ㲦Àᨉð, reason: contains not printable characters */
    public void m2647DjtfZsNJ(int i, int i2) {
        this.f3164RSAaYbLdHg = i;
        int i3 = i2 - i;
        this.f3231MlCixm = i3;
        int i4 = this.f3183AaYbLdH;
        if (i3 < i4) {
            this.f3231MlCixm = i4;
        }
    }

    /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s, reason: contains not printable characters */
    public void m2648bLdHgwGPDjtfZs(int i) {
        if (this.f3197eUzyhK) {
            int i2 = i - this.f3254jtfZsNJMl;
            int i3 = this.f3231MlCixm + i2;
            this.f3164RSAaYbLdHg = i2;
            this.f3212sNJMlCixm.m2544ixm(i2);
            this.f3207YbLdHgwGPDjtfZsN.m2544ixm(i3);
            this.f3247Cixm.m2544ixm(i);
            this.f3177EcrQTnpuWeU = true;
        }
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public int m2649zyhKqkFVOX() {
        return this.f3254jtfZsNJMl;
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public void m2650oBRSAaY(ConstraintWidgetContainer constraintWidgetContainer, LinearSystem linearSystem, HashSet hashSet, int i, boolean z) {
        if (z) {
            if (!hashSet.contains(this)) {
                return;
            }
            Optimizer.m2768zyhKqkFVOX(constraintWidgetContainer, linearSystem, this);
            hashSet.remove(this);
            mo2525qkFVOXoBRSAaY(linearSystem, constraintWidgetContainer.m2688ZsNJMlCi(64));
        }
        if (i == 0) {
            HashSet hashSetM2536RSAaYb = this.f3246VOXoBRSAaYb.m2536RSAaYb();
            if (hashSetM2536RSAaYb != null) {
                Iterator it = hashSetM2536RSAaYb.iterator();
                while (it.hasNext()) {
                    ((ConstraintAnchor) it.next()).f3141RSAaYb.m2650oBRSAaY(constraintWidgetContainer, linearSystem, hashSet, i, true);
                }
            }
            HashSet hashSetM2536RSAaYb2 = this.f3184zyhKq.m2536RSAaYb();
            if (hashSetM2536RSAaYb2 != null) {
                Iterator it2 = hashSetM2536RSAaYb2.iterator();
                while (it2.hasNext()) {
                    ((ConstraintAnchor) it2.next()).f3141RSAaYb.m2650oBRSAaY(constraintWidgetContainer, linearSystem, hashSet, i, true);
                }
                return;
            }
            return;
        }
        HashSet hashSetM2536RSAaYb3 = this.f3212sNJMlCixm.m2536RSAaYb();
        if (hashSetM2536RSAaYb3 != null) {
            Iterator it3 = hashSetM2536RSAaYb3.iterator();
            while (it3.hasNext()) {
                ((ConstraintAnchor) it3.next()).f3141RSAaYb.m2650oBRSAaY(constraintWidgetContainer, linearSystem, hashSet, i, true);
            }
        }
        HashSet hashSetM2536RSAaYb4 = this.f3207YbLdHgwGPDjtfZsN.m2536RSAaYb();
        if (hashSetM2536RSAaYb4 != null) {
            Iterator it4 = hashSetM2536RSAaYb4.iterator();
            while (it4.hasNext()) {
                ((ConstraintAnchor) it4.next()).f3141RSAaYb.m2650oBRSAaY(constraintWidgetContainer, linearSystem, hashSet, i, true);
            }
        }
        HashSet hashSetM2536RSAaYb5 = this.f3247Cixm.m2536RSAaYb();
        if (hashSetM2536RSAaYb5 != null) {
            Iterator it5 = hashSetM2536RSAaYb5.iterator();
            while (it5.hasNext()) {
                ((ConstraintAnchor) it5.next()).f3141RSAaYb.m2650oBRSAaY(constraintWidgetContainer, linearSystem, hashSet, i, true);
            }
        }
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public float m2651VOXoBRSAaYb() {
        return this.f3214xm;
    }

    /* JADX INFO: renamed from: 㳎Ðፁb㶸ÓḒLሏd㩮Hᣖì㥖gⱺw㵎á㫑GჰP㳲DᣓjቊÇ㓁t㫓â, reason: contains not printable characters */
    public void m2652bLdHgwGPDjt(boolean z, boolean z2, boolean z3, boolean z4) {
        if (this.f3200ZsNJMlCixm == -1) {
            if (z3 && !z4) {
                this.f3200ZsNJMlCixm = 0;
            } else if (!z3 && z4) {
                this.f3200ZsNJMlCixm = 1;
                if (this.f3224zyhK == -1) {
                    this.f3185EcrQTnpuWeU = 1.0f / this.f3185EcrQTnpuWeU;
                }
            }
        }
        if (this.f3200ZsNJMlCixm == 0 && (!this.f3212sNJMlCixm.m2542RSAaYbLdHgwGP() || !this.f3207YbLdHgwGPDjtfZsN.m2542RSAaYbLdHgwGP())) {
            this.f3200ZsNJMlCixm = 1;
        } else if (this.f3200ZsNJMlCixm == 1 && (!this.f3246VOXoBRSAaYb.m2542RSAaYbLdHgwGP() || !this.f3184zyhKq.m2542RSAaYbLdHgwGP())) {
            this.f3200ZsNJMlCixm = 0;
        }
        if (this.f3200ZsNJMlCixm == -1 && (!this.f3212sNJMlCixm.m2542RSAaYbLdHgwGP() || !this.f3207YbLdHgwGPDjtfZsN.m2542RSAaYbLdHgwGP() || !this.f3246VOXoBRSAaYb.m2542RSAaYbLdHgwGP() || !this.f3184zyhKq.m2542RSAaYbLdHgwGP())) {
            if (this.f3212sNJMlCixm.m2542RSAaYbLdHgwGP() && this.f3207YbLdHgwGPDjtfZsN.m2542RSAaYbLdHgwGP()) {
                this.f3200ZsNJMlCixm = 0;
            } else if (this.f3246VOXoBRSAaYb.m2542RSAaYbLdHgwGP() && this.f3184zyhKq.m2542RSAaYbLdHgwGP()) {
                this.f3185EcrQTnpuWeU = 1.0f / this.f3185EcrQTnpuWeU;
                this.f3200ZsNJMlCixm = 1;
            }
        }
        if (this.f3200ZsNJMlCixm == -1) {
            int i = this.f3256hKqkFVOX;
            if (i > 0 && this.f3191RSAaY == 0) {
                this.f3200ZsNJMlCixm = 0;
            } else {
                if (i != 0 || this.f3191RSAaY <= 0) {
                    return;
                }
                this.f3185EcrQTnpuWeU = 1.0f / this.f3185EcrQTnpuWeU;
                this.f3200ZsNJMlCixm = 1;
            }
        }
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public int m2653Cixm() {
        return this.f3229sNJMlC;
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public int m2654jtfZsNJMlC() {
        return this.f3180OXoBRS;
    }

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public int m2655Cixm() {
        ConstraintWidget constraintWidget = this.f3172;
        return (constraintWidget == null || !(constraintWidget instanceof ConstraintWidgetContainer)) ? this.f3164RSAaYbLdHg : ((ConstraintWidgetContainer) constraintWidget).f3292OXoBRSAaYbLdHg + this.f3164RSAaYbLdHg;
    }

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public boolean m2656tfZsNJMlCixm(int i) {
        if (i == 0) {
            return (this.f3246VOXoBRSAaYb.f3146jtfZsNJMlC != null ? 1 : 0) + (this.f3184zyhKq.f3146jtfZsNJMlC != null ? 1 : 0) < 2;
        }
        return ((this.f3212sNJMlCixm.f3146jtfZsNJMlC != null ? 1 : 0) + (this.f3207YbLdHgwGPDjtfZsN.f3146jtfZsNJMlC != null ? 1 : 0)) + (this.f3247Cixm.f3146jtfZsNJMlC != null ? 1 : 0) < 2;
    }

    /* JADX INFO: renamed from: 㸣Û㨜f㽢Á㧂àụZ㴆èᓌÙ㗉s㡷NᲸJ㓟À㣰ð㾷Mㅛé㦄ú㑊l㼰þᴼù, reason: contains not printable characters */
    public void m2657fZsNJMl(int i, boolean z) {
        this.f3218YbLdHgwG[i] = z;
    }

    /* JADX INFO: renamed from: 㺥O㟿ÕዥØㄣX㠬ÞⱉöⵜÒᯄäἊo㸙Bᣇíㇳü㤙ÎᶪÔᰅý㘛RᙦS㞠AᡢÑᚪaᜫêበã㪁æ㻿Y㿏ÐᏕb㻽ÓṛL㵇d㰳Hᄧì㚰g, reason: contains not printable characters */
    public void m2658OXoBRSAaYbLdHg(int i, int i2, int i3, float f) {
        this.f3202sNJMlCixm = i;
        this.f3191RSAaY = i2;
        if (i3 == Integer.MAX_VALUE) {
            i3 = 0;
        }
        this.f3230LdHgwGPDjtfZsNJM = i3;
        this.f3248jtfZsNJMlC = f;
        if (f <= 0.0f || f >= 1.0f || i != 0) {
            return;
        }
        this.f3202sNJMlCixm = 2;
    }

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public void m2659oBRSAaYbLdHgwGPD(int i) {
        this.f3254jtfZsNJMl = i;
        this.f3197eUzyhK = i > 0;
    }

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public void m2660oBRSAaYb() {
        this.f3240OXoBRSAaYbL = true;
    }

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl */
    public boolean mo2528jtfZsNJMl() {
        if (this.f3177EcrQTnpuWeU) {
            return true;
        }
        return this.f3212sNJMlCixm.m2549zyhKq() && this.f3207YbLdHgwGPDjtfZsN.m2549zyhKq();
    }

    /* JADX INFO: renamed from: 㼸ÐᴝbⱴÓᒽLㄲd㷁H㺳ìⱛgᰢwぷáᶽGᢦP㨴DⲆj㩸Ç㽬tᅥâ㐤Ûᒗf㥃ÁჾàᚸZⅆèᬈÙᦼs㩵N㫁J㕏À㟺ð㾢M㙙éⰿúჺlᙚþ, reason: contains not printable characters */
    public void m2661x9b5a29ab(float f) {
        this.f3253oBRSAaYb = f;
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public int m2662hKqkFVOX() {
        if (this.f3229sNJMlC == 8) {
            return 0;
        }
        return this.f3231MlCixm;
    }
}
