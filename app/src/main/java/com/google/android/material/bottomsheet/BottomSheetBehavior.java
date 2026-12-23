package com.google.android.material.bottomsheet;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.RoundedCorner;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.graphics.Insets;
import androidx.core.math.MathUtils;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.accessibility.AccessibilityViewCommand;
import androidx.customview.view.AbsSavedState;
import androidx.customview.widget.ViewDragHelper;
import com.dev47apps.obsdroidcam.AbstractC0844ke;
import com.dev47apps.obsdroidcam.AbstractC0934me;
import com.dev47apps.obsdroidcam.AbstractC0962n5;
import com.dev47apps.obsdroidcam.AbstractC1159re;
import com.dev47apps.obsdroidcam.AbstractC1249te;
import com.dev47apps.obsdroidcam.AbstractC1294ue;
import com.dev47apps.obsdroidcam.AbstractC1531zq;
import com.dev47apps.obsdroidcam.AbstractC2092ixm;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.dev47apps.obsdroidcam.C0381a5;
import com.dev47apps.obsdroidcam.C0956n;
import com.dev47apps.obsdroidcam.C1007o5;
import com.dev47apps.obsdroidcam.C1028oi;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class BottomSheetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public static final int f49044hKqkFVOXoB = AbstractC1249te.Widget_Design_BottomSheet_Modal;

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public boolean f49045EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public WeakReference f49046vIEcrQTnpuWeU;

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public boolean f49047RSAaYbLdHg;

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public int f49048DjtfZs;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public int f49049lCixm;

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public final ViewDragHelper.Callback f49050EcrQTnpuW;

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public float f49051RSAaYb;

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public WeakReference f49052;

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public C1007o5 f49053fZsNJMl;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public int f49054xb13f1487;

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public boolean f49055EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public int f49056Cixm;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public boolean f49057OXoBRS;

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public int f49058lCixm;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public boolean f49059zyhKq;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public int f49060EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public boolean f49061VOXoBRSAa;

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public int f49062LdHgwGPDjtfZ;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final qkFVOXoBRSAaY f49063RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public boolean f49064XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public int f49065zyhKqkFVO;

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public Map f49066kFVOXoBRSAaY;

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public boolean f49067lCixm;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public boolean f49068eUzyhK;

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public C0381a5 f49069SAaYbLdH;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public float f49070ZsNJMlCixm;

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public int f49071sNJMlCixm;

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public boolean f49072DjtfZsNJMl;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public float f49073x6428a58a;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public boolean f49074OXoBRSAa;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public int f49075YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public boolean f49076RSAaYbLdHgwGP;

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public final ArrayList f49077Cixm;

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public int f49078qkFVOXoB;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public ViewDragHelper f49079sNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public float f49080Cixm;

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public boolean f49081ixm;

    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean f49082ixm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public C1028oi f49083EcrQTnpuWeUz;

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public WeakReference f49084YbLdHgwG;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public boolean f49085YbLdHgw;

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public int f49086puWeUzyhK;

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public int f49087zyhKqkFVOX;

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public int f49088zyhK;

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public ColorStateList f49089YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public ValueAnimator f49090LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public VelocityTracker f49091MlCixm;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public int f49092ixm;

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public int f49093zyhKq;

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public int f49094AaYbLdHgwGPDjtfZ;

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public int f49095jtfZsNJMlC;

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public boolean f49096xm;

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public boolean f49097qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public boolean f49098OXoBRSAaYbL;

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public final SparseIntArray f49099JMlC;

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public boolean f49100zyhKqkFVOX;

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public int f49101oBRSAaY;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public int f49102VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public boolean f49103Cixm;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public int f49104jtfZsNJMlC;

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public int f49105Cixm;

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public WeakReference f49106tfZsNJMlCixm;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public boolean f49107hKqkFVOX;

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: invalid class name */
    public class EcrQTnpuWeUzy implements ValueAnimator.AnimatorUpdateListener {
        public EcrQTnpuWeUzy() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            if (BottomSheetBehavior.this.f49053fZsNJMl != null) {
                BottomSheetBehavior.this.f49053fZsNJMl.m20986MlCixm(fFloatValue);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: invalid class name */
    public class RSAaYb extends ViewDragHelper.Callback {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public long f49110zyhKqkFVOX;

        public RSAaYb() {
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public int mo5815EcrQTnpuWeUzy(View view, int i, int i2) {
            return MathUtils.m4519EcrQTnpuWeUzy(i, BottomSheetBehavior.this.m45844jtfZsNJMl(), mo5827oBRSAaY(view));
        }

        /* JADX WARN: Code duplicated, block: B:39:0x00ad  */
        /* JADX WARN: Code duplicated, block: B:6:0x0010  */
        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
        public void mo5816DjtfZs(View view, float f, float f2) {
            int i = 6;
            if (f2 >= 0.0f) {
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.f49064XoBRSAaYbLdHgw && bottomSheetBehavior.m45831(view, f2)) {
                    if ((Math.abs(f) < Math.abs(f2) && f2 > BottomSheetBehavior.this.f49101oBRSAaY) || m45846zyhKq(view)) {
                        i = 5;
                    } else if (BottomSheetBehavior.this.f49045EcrQTnpuWeUzy || Math.abs(view.getTop() - BottomSheetBehavior.this.m45844jtfZsNJMl()) < Math.abs(view.getTop() - BottomSheetBehavior.this.f49049lCixm)) {
                        i = 3;
                    }
                } else if (f2 == 0.0f || Math.abs(f) > Math.abs(f2)) {
                    int top = view.getTop();
                    if (!BottomSheetBehavior.this.f49045EcrQTnpuWeUzy) {
                        BottomSheetBehavior bottomSheetBehavior2 = BottomSheetBehavior.this;
                        int i2 = bottomSheetBehavior2.f49049lCixm;
                        if (top < i2) {
                            if (top < Math.abs(top - bottomSheetBehavior2.f49060EcrQTnpuWeU)) {
                                i = 3;
                            } else if (BottomSheetBehavior.this.m45787GPDjtfZsNJMl()) {
                                i = 4;
                            }
                        } else if (Math.abs(top - i2) >= Math.abs(top - BottomSheetBehavior.this.f49060EcrQTnpuWeU) || BottomSheetBehavior.this.m45787GPDjtfZsNJMl()) {
                            i = 4;
                        }
                    } else if (Math.abs(top - BottomSheetBehavior.this.f49065zyhKqkFVO) < Math.abs(top - BottomSheetBehavior.this.f49060EcrQTnpuWeU)) {
                        i = 3;
                    } else {
                        i = 4;
                    }
                } else if (BottomSheetBehavior.this.f49045EcrQTnpuWeUzy) {
                    i = 4;
                } else {
                    int top2 = view.getTop();
                    if (Math.abs(top2 - BottomSheetBehavior.this.f49049lCixm) >= Math.abs(top2 - BottomSheetBehavior.this.f49060EcrQTnpuWeU) || BottomSheetBehavior.this.m45787GPDjtfZsNJMl()) {
                        i = 4;
                    }
                }
            } else if (BottomSheetBehavior.this.f49045EcrQTnpuWeUzy) {
                i = 3;
            } else {
                int top3 = view.getTop();
                long jUptimeMillis = SystemClock.uptimeMillis() - this.f49110zyhKqkFVOX;
                if (BottomSheetBehavior.this.m45787GPDjtfZsNJMl()) {
                    BottomSheetBehavior bottomSheetBehavior3 = BottomSheetBehavior.this;
                    if (!bottomSheetBehavior3.m45820qkFVOXoBRSAaY(jUptimeMillis, (top3 * 100.0f) / bottomSheetBehavior3.f49062LdHgwGPDjtfZ)) {
                        i = 4;
                    }
                } else if (top3 <= BottomSheetBehavior.this.f49049lCixm) {
                }
                i = 3;
            }
            BottomSheetBehavior bottomSheetBehavior4 = BottomSheetBehavior.this;
            bottomSheetBehavior4.m45808NJMlC(view, i, bottomSheetBehavior4.m45792sNJMl());
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
        public void mo5818fZsNJMl(int i) {
            if (i == 1 && BottomSheetBehavior.this.f49074OXoBRSAa) {
                BottomSheetBehavior.this.m45826npuWeUzy(1);
            }
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
        public boolean mo5820qkFVOXoB(View view, int i) {
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            int i2 = bottomSheetBehavior.f49054xb13f1487;
            if (i2 == 1 || bottomSheetBehavior.f49047RSAaYbLdHg) {
                return false;
            }
            if (i2 == 3 && bottomSheetBehavior.f49088zyhK == i) {
                WeakReference weakReference = bottomSheetBehavior.f49052;
                View view2 = weakReference != null ? (View) weakReference.get() : null;
                if (view2 != null && view2.canScrollVertically(-1)) {
                    return false;
                }
            }
            this.f49110zyhKqkFVOX = SystemClock.uptimeMillis();
            WeakReference weakReference2 = BottomSheetBehavior.this.f49106tfZsNJMlCixm;
            return weakReference2 != null && weakReference2.get() == view;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public int mo5823zyhKqkFVOX(View view, int i, int i2) {
            return view.getLeft();
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
        public void mo5824YbLdHgwGPDjtfZsN(View view, int i, int i2, int i3, int i4) {
            BottomSheetBehavior.this.m45835JMlC(i2);
        }

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public final boolean m45846zyhKq(View view) {
            int top = view.getTop();
            BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
            return top > (bottomSheetBehavior.f49062LdHgwGPDjtfZ + bottomSheetBehavior.m45844jtfZsNJMl()) / 2;
        }

        @Override // androidx.customview.widget.ViewDragHelper.Callback
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public int mo5827oBRSAaY(View view) {
            return BottomSheetBehavior.this.m45811SAaYbLdH() ? BottomSheetBehavior.this.f49062LdHgwGPDjtfZ : BottomSheetBehavior.this.f49060EcrQTnpuWeU;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: invalid class name */
    public class ixm implements AbstractC1531zq.ixm {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final /* synthetic */ boolean f49112zyhKqkFVOX;

        public ixm(boolean z) {
            this.f49112zyhKqkFVOX = z;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x0080  */
        /* JADX WARN: Code duplicated, block: B:33:0x00a3  */
        @Override // com.dev47apps.obsdroidcam.AbstractC1531zq.ixm
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public WindowInsetsCompat mo22054zyhKqkFVOX(View view, WindowInsetsCompat windowInsetsCompat, AbstractC1531zq.RSAaYb rSAaYb) {
            boolean z;
            Insets insetsM5241jtfZsNJMlC = windowInsetsCompat.m5241jtfZsNJMlC(WindowInsetsCompat.Type.m5288jtfZsNJMlC());
            Insets insetsM5241jtfZsNJMlC2 = windowInsetsCompat.m5241jtfZsNJMlC(WindowInsetsCompat.Type.m5285RSAaYb());
            BottomSheetBehavior.this.f49094AaYbLdHgwGPDjtfZ = insetsM5241jtfZsNJMlC.f4907EcrQTnpuWeUzy;
            boolean zM22048puWeUzyhK = AbstractC1531zq.m22048puWeUzyhK(view);
            int paddingBottom = view.getPaddingBottom();
            int paddingLeft = view.getPaddingLeft();
            int paddingRight = view.getPaddingRight();
            if (BottomSheetBehavior.this.f49055EcrQTnpuWeU) {
                BottomSheetBehavior.this.f49071sNJMlCixm = windowInsetsCompat.m5231lCixm();
                paddingBottom = rSAaYb.f20434RSAaYb + BottomSheetBehavior.this.f49071sNJMlCixm;
            }
            if (BottomSheetBehavior.this.f49100zyhKqkFVOX) {
                paddingLeft = (zM22048puWeUzyhK ? rSAaYb.f20435ixm : rSAaYb.f20436zyhKqkFVOX) + insetsM5241jtfZsNJMlC.f4910zyhKqkFVOX;
            }
            if (BottomSheetBehavior.this.f49098OXoBRSAaYbL) {
                paddingRight = (zM22048puWeUzyhK ? rSAaYb.f20436zyhKqkFVOX : rSAaYb.f20435ixm) + insetsM5241jtfZsNJMlC.f4909ixm;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            boolean z2 = true;
            if (BottomSheetBehavior.this.f49081ixm) {
                int i = marginLayoutParams.leftMargin;
                int i2 = insetsM5241jtfZsNJMlC.f4910zyhKqkFVOX;
                if (i != i2) {
                    marginLayoutParams.leftMargin = i2;
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            if (BottomSheetBehavior.this.f49067lCixm) {
                int i3 = marginLayoutParams.rightMargin;
                int i4 = insetsM5241jtfZsNJMlC.f4909ixm;
                if (i3 != i4) {
                    marginLayoutParams.rightMargin = i4;
                    z = true;
                }
            }
            if (BottomSheetBehavior.this.f49096xm) {
                int i5 = marginLayoutParams.topMargin;
                int i6 = insetsM5241jtfZsNJMlC.f4907EcrQTnpuWeUzy;
                if (i5 != i6) {
                    marginLayoutParams.topMargin = i6;
                } else {
                    z2 = z;
                }
            } else {
                z2 = z;
            }
            if (z2) {
                view.setLayoutParams(marginLayoutParams);
            }
            view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
            if (this.f49112zyhKqkFVOX) {
                BottomSheetBehavior.this.f49093zyhKq = insetsM5241jtfZsNJMlC2.f4908RSAaYb;
            }
            if (!BottomSheetBehavior.this.f49055EcrQTnpuWeU && !this.f49112zyhKqkFVOX) {
                return windowInsetsCompat;
            }
            BottomSheetBehavior.this.m45794lCixm(false);
            return windowInsetsCompat;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
    public class zyhKqkFVOX implements Runnable {

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public final /* synthetic */ int f49114EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final /* synthetic */ View f49115hKqkFVOX;

        public zyhKqkFVOX(View view, int i) {
            this.f49115hKqkFVOX = view;
            this.f49114EcrQTnpuWeUz = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            BottomSheetBehavior.this.m45808NJMlC(this.f49115hKqkFVOX, this.f49114EcrQTnpuWeUz, false);
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: invalid class name */
    public class oBRSAaY implements AccessibilityViewCommand {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final /* synthetic */ int f49127zyhKqkFVOX;

        public oBRSAaY(int i) {
            this.f49127zyhKqkFVOX = i;
        }

        @Override // androidx.core.view.accessibility.AccessibilityViewCommand
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public boolean mo5454zyhKqkFVOX(View view, AccessibilityViewCommand.CommandArguments commandArguments) {
            BottomSheetBehavior.this.m45812TnpuWeUzyhK(this.f49127zyhKqkFVOX);
            return true;
        }
    }

    public BottomSheetBehavior() {
        this.f49087zyhKqkFVOX = 0;
        this.f49045EcrQTnpuWeUzy = true;
        this.f49082ixm = false;
        this.f49048DjtfZs = -1;
        this.f49078qkFVOXoB = -1;
        this.f49063RSAaY = new qkFVOXoBRSAaY(this, null);
        this.f49070ZsNJMlCixm = 0.5f;
        this.f49080Cixm = -1.0f;
        this.f49074OXoBRSAa = true;
        this.f49085YbLdHgw = true;
        this.f49054xb13f1487 = 4;
        this.f49102VOXoBRSAaYb = 4;
        this.f49073x6428a58a = 0.1f;
        this.f49077Cixm = new ArrayList();
        this.f49056Cixm = -1;
        this.f49099JMlC = new SparseIntArray();
        this.f49050EcrQTnpuW = new RSAaYb();
    }

    /* JADX INFO: renamed from: တá㩭GᇹPᓶD㫵j㚝Ç㦭t㶵âỏÛ㛬fㆫÁ㸫àᰀZᨾè㶩ÙᒮsᕢN㧽JᗄÀ㺣ðᒑM㨧éᡧú㪡l㧿þ, reason: contains not printable characters */
    public boolean m45787GPDjtfZsNJMl() {
        return false;
    }

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public final void m45788vIEcrQTnpuWeU() {
        this.f49049lCixm = (int) (this.f49062LdHgwGPDjtfZ * (1.0f - this.f49070ZsNJMlCixm));
    }

    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ, reason: contains not printable characters */
    public final void m45789yhKqkFVOX(View view, AccessibilityNodeInfoCompat.AccessibilityActionCompat accessibilityActionCompat, int i) {
        ViewCompat.m4958SAaYbLdH(view, accessibilityActionCompat, null, m45801Cixm(i));
    }

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public final void m45790RSAaYbLdHg(Context context) {
        if (this.f49083EcrQTnpuWeUz == null) {
            return;
        }
        C1007o5 c1007o5 = new C1007o5(this.f49083EcrQTnpuWeUz);
        this.f49053fZsNJMl = c1007o5;
        c1007o5.m20955zyhKq(context);
        ColorStateList colorStateList = this.f49089YbLdHgwGPDjtfZsN;
        if (colorStateList != null) {
            this.f49053fZsNJMl.m20973Cixm(colorStateList);
            return;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
        this.f49053fZsNJMl.setTint(typedValue.data);
    }

    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters */
    public final boolean m45791yhKqkFVOXoB(CoordinatorLayout coordinatorLayout, int i, int i2) {
        WeakReference weakReference = this.f49046vIEcrQTnpuWeU;
        View view = weakReference != null ? (View) weakReference.get() : null;
        return view != null && coordinatorLayout.m3433EcrQTnpuWeUz(view, i, i2);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
    public boolean mo3449DjtfZs(CoordinatorLayout coordinatorLayout, View view, int i) {
        if (coordinatorLayout.getFitsSystemWindows() && !view.getFitsSystemWindows()) {
            view.setFitsSystemWindows(true);
        }
        if (this.f49106tfZsNJMlCixm == null) {
            this.f49086puWeUzyhK = coordinatorLayout.getResources().getDimensionPixelSize(AbstractC0934me.design_bottom_sheet_peek_height_min);
            m45814XoBRSAaYbLdH(view);
            ViewCompat.m4993Cixm(view, new C0956n(view));
            this.f49106tfZsNJMlCixm = new WeakReference(view);
            this.f49069SAaYbLdH = new C0381a5(view);
            C1007o5 c1007o5 = this.f49053fZsNJMl;
            if (c1007o5 != null) {
                view.setBackground(c1007o5);
                C1007o5 c1007o6 = this.f49053fZsNJMl;
                float elevation = this.f49080Cixm;
                if (elevation == -1.0f) {
                    elevation = view.getElevation();
                }
                c1007o6.m20947(elevation);
            } else {
                ColorStateList colorStateList = this.f49089YbLdHgwGPDjtfZsN;
                if (colorStateList != null) {
                    ViewCompat.m4933hKqkFVOXoB(view, colorStateList);
                }
            }
            m45833sNJMlCixm();
            if (view.getImportantForAccessibility() == 0) {
                view.setImportantForAccessibility(1);
            }
        }
        if (this.f49079sNJMlCixm == null) {
            this.f49079sNJMlCixm = ViewDragHelper.m5773RSAaYbLdHgwGP(coordinatorLayout, this.f49050EcrQTnpuW);
        }
        int top = view.getTop();
        coordinatorLayout.m3426ZsNJMlCixm(view, i);
        this.f49105Cixm = coordinatorLayout.getWidth();
        this.f49062LdHgwGPDjtfZ = coordinatorLayout.getHeight();
        int height = view.getHeight();
        this.f49092ixm = height;
        int iMin = this.f49062LdHgwGPDjtfZ;
        int i2 = iMin - height;
        int i3 = this.f49094AaYbLdHgwGPDjtfZ;
        if (i2 < i3) {
            if (this.f49072DjtfZsNJMl) {
                int i4 = this.f49078qkFVOXoB;
                if (i4 != -1) {
                    iMin = Math.min(iMin, i4);
                }
                this.f49092ixm = iMin;
            } else {
                int iMin2 = iMin - i3;
                int i5 = this.f49078qkFVOXoB;
                if (i5 != -1) {
                    iMin2 = Math.min(iMin2, i5);
                }
                this.f49092ixm = iMin2;
            }
        }
        this.f49065zyhKqkFVO = Math.max(0, this.f49062LdHgwGPDjtfZ - this.f49092ixm);
        m45788vIEcrQTnpuWeU();
        m45839tfZsNJMlCixm();
        int i6 = this.f49054xb13f1487;
        if (i6 == 3) {
            ViewCompat.m4998Cixm(view, m45844jtfZsNJMl());
        } else if (i6 == 6) {
            ViewCompat.m4998Cixm(view, this.f49049lCixm);
        } else if (this.f49064XoBRSAaYbLdHgw && i6 == 5) {
            ViewCompat.m4998Cixm(view, this.f49062LdHgwGPDjtfZ);
        } else if (i6 == 4) {
            ViewCompat.m4998Cixm(view, this.f49060EcrQTnpuWeU);
        } else if (i6 == 1 || i6 == 2) {
            ViewCompat.m4998Cixm(view, top - view.getTop());
        }
        m45834sNJMlCi(this.f49054xb13f1487, false);
        this.f49052 = new WeakReference(m45796EcrQTnpuW(view));
        if (this.f49077Cixm.size() <= 0) {
            return true;
        }
        AbstractC2092ixm.m24710zyhKqkFVOX(this.f49077Cixm.get(0));
        throw null;
    }

    /* JADX INFO: renamed from: ᆅèㇼÙ㦯sᦃNὉJ㢂À㗊ðቃM㸎éᘐúᇃlキþⅰù, reason: contains not printable characters */
    public boolean m45792sNJMl() {
        return true;
    }

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public final int m45793hKqkFVOXoB(int i, int i2, int i3, int i4) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i, i2, i4);
        if (i3 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i3), 1073741824);
        }
        if (size != 0) {
            i3 = Math.min(size, i3);
        }
        return View.MeasureSpec.makeMeasureSpec(i3, BRSAaYbLdHgw.MUTABLE_FLAG_MASK);
    }

    /* JADX INFO: renamed from: ዘúቋl㰮þₜùᐋòốÿ㤈C㧝µẺñ㐩åᯥiᏯx㚊m㓉ËᶆëᲰ㹨ᴜᯝ㸑㹚㦿ṙⷑᑠ㐇㳿たᔏⳭᅹ, reason: contains not printable characters */
    public final void m45794lCixm(boolean z) {
        View view;
        if (this.f49106tfZsNJMlCixm != null) {
            m45839tfZsNJMlCixm();
            if (this.f49054xb13f1487 != 4 || (view = (View) this.f49106tfZsNJMlCixm.get()) == null) {
                return;
            }
            if (z) {
                m45812TnpuWeUzyhK(4);
            } else {
                view.requestLayout();
            }
        }
    }

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public boolean m45795fZsNJMlCixm() {
        return this.f49064XoBRSAaYbLdHgw;
    }

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public View m45796EcrQTnpuW(View view) {
        if (view.getVisibility() != 0) {
            return null;
        }
        if (view.isNestedScrollingEnabled()) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewM45796EcrQTnpuW = m45796EcrQTnpuW(viewGroup.getChildAt(i));
                if (viewM45796EcrQTnpuW != null) {
                    return viewM45796EcrQTnpuW;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public final float m45797() {
        WeakReference weakReference;
        WindowInsets rootWindowInsets;
        if (this.f49053fZsNJMl == null || (weakReference = this.f49106tfZsNJMlCixm) == null || weakReference.get() == null || Build.VERSION.SDK_INT < 31) {
            return 0.0f;
        }
        View view = (View) this.f49106tfZsNJMlCixm.get();
        if (!m45843oBRSAaYb() || (rootWindowInsets = view.getRootWindowInsets()) == null) {
            return 0.0f;
        }
        return Math.max(m45821YbLdHgwG(this.f49053fZsNJMl.m20964eUzyhK(), rootWindowInsets.getRoundedCorner(0)), m45821YbLdHgwG(this.f49053fZsNJMl.m20970OXoBRSAa(), rootWindowInsets.getRoundedCorner(1)));
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public final int m45798x30d4d93a(int i) {
        if (i == 3) {
            return m45844jtfZsNJMl();
        }
        if (i == 4) {
            return this.f49060EcrQTnpuWeU;
        }
        if (i == 5) {
            return this.f49062LdHgwGPDjtfZ;
        }
        if (i == 6) {
            return this.f49049lCixm;
        }
        throw new IllegalArgumentException("Invalid state to get top offset: " + i);
    }

    /* JADX INFO: renamed from: ᒕlጋþ㵾ùቦòᗅÿㆼCᗫµⵯñᾰåゾiᖋxㄥm㸛Ë㕮ëᮝ㫲ᲈ㨂ᏽ㒌, reason: contains not printable characters */
    public final void m45799lCixm(int i, boolean z) {
        if (i == -1) {
            if (this.f49097qkFVOXoBRSAaY) {
                return;
            } else {
                this.f49097qkFVOXoBRSAaY = true;
            }
        } else {
            if (!this.f49097qkFVOXoBRSAaY && this.f49095jtfZsNJMlC == i) {
                return;
            }
            this.f49097qkFVOXoBRSAaY = false;
            this.f49095jtfZsNJMlC = Math.max(0, i);
        }
        m45794lCixm(z);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
    public void mo3451fZsNJMl() {
        super.mo3451fZsNJMl();
        this.f49106tfZsNJMlCixm = null;
        this.f49079sNJMlCixm = null;
        this.f49069SAaYbLdH = null;
    }

    /* JADX INFO: renamed from: ᖊÓ㝰L㓻d㥻HᱞìᵢgᥥwᎽáᢵGⴹPằDㄘjᢌÇ, reason: contains not printable characters */
    public final void m45800LdHgwGPDj(jtfZsNJMlC jtfzsnjmlc) {
        int i = this.f49087zyhKqkFVOX;
        if (i == 0) {
            return;
        }
        if (i == -1 || (i & 1) == 1) {
            this.f49095jtfZsNJMlC = jtfzsnjmlc.f49117RSAaY;
        }
        if (i == -1 || (i & 2) == 2) {
            this.f49045EcrQTnpuWeUzy = jtfzsnjmlc.f49119LdHgwGPDjtfZsNJM;
        }
        if (i == -1 || (i & 4) == 4) {
            this.f49064XoBRSAaYbLdHgw = jtfzsnjmlc.f49120jtfZsNJMlC;
        }
        if (i == -1 || (i & 8) == 8) {
            this.f49068eUzyhK = jtfzsnjmlc.f49118zyhKqkFVO;
        }
    }

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public final AccessibilityViewCommand m45801Cixm(int i) {
        return new oBRSAaY(i);
    }

    /* JADX INFO: renamed from: ᙇÍᪧk㸺FḡVᆁç㸾OⱮÕ㥦ØᴡX㳭ÞᨷöဉÒ㢫äᮼoᆓBᚇíឞü㝈ÎኄÔ, reason: contains not printable characters */
    public void m45802kFVOXoB(boolean z) {
        this.f49068eUzyhK = z;
    }

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public final float m45803AaYbLdH() {
        VelocityTracker velocityTracker = this.f49091MlCixm;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(1000, this.f49051RSAaYb);
        return this.f49091MlCixm.getYVelocity(this.f49088zyhK);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã */
    public boolean mo3454VOXoBRSAa(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i, int i2) {
        this.f49075YbLdHgwGPDjtfZsN = 0;
        this.f49103Cixm = false;
        return (i & 2) != 0;
    }

    /* JADX INFO: renamed from: ᛦâ㿾Û㼤fᶵÁ㯞àᘎZᗛèἢÙヤs㛌N㩴J㠫Àṫð㟓M㛡éᚡúίlᎁþ㷝ùဩòḂÿ㶟C㕵µゎñ㘻åᕗiῙx, reason: contains not printable characters */
    public void m45804fZsNJMlCix(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("offset must be greater than or equal to 0");
        }
        this.f49104jtfZsNJMlC = i;
        m45834sNJMlCi(this.f49054xb13f1487, true);
    }

    /* JADX INFO: renamed from: ᜡJ㷋À㹲ðᆕMᛸé㹛ú㾓l㗕þᦸùቫò㖪ÿ㗽Cᅽµ, reason: contains not printable characters */
    public void m45805JMlC(int i) {
        this.f49078qkFVOXoB = i;
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public final int m45806LdHgwGPDjtfZ(View view, int i, int i2) {
        return ViewCompat.m4973ixm(view, view.getResources().getString(i), m45801Cixm(i2));
    }

    /* JADX INFO: renamed from: ᠵÌ㯅p㿌u㴊W㠌õᓉeᗚUᕛÈᴠÉ㟎Ú㬚z㔿ûᇒyᏑÅឰÃᨧÄᨀï㑹Ýᤙh, reason: contains not printable characters */
    public void m45807puWeUzyh(boolean z) {
        this.f49085YbLdHgw = z;
    }

    /* JADX INFO: renamed from: ᣠNᗌJ㝯Àងð㮸MṨé㥚ú㠖lᔳþፕùᇏòᇇÿ㚄C, reason: contains not printable characters */
    public final void m45808NJMlC(View view, int i, boolean z) {
        int iM45798x30d4d93a = m45798x30d4d93a(i);
        ViewDragHelper viewDragHelper = this.f49079sNJMlCixm;
        if (viewDragHelper == null || (!z ? viewDragHelper.m5780xb13f1487(view, view.getLeft(), iM45798x30d4d93a) : viewDragHelper.m5800YbLdHgw(view.getLeft(), iM45798x30d4d93a))) {
            m45826npuWeUzy(i);
            return;
        }
        m45826npuWeUzy(2);
        m45834sNJMlCi(i, true);
        this.f49063RSAaY.m45852ixm(i);
    }

    /* JADX INFO: renamed from: ᣵtㄨâ㡄Û㼞f㡟Á㹈à㥤ZァèᅛÙ㵉sᒝNᵩJ㺫À, reason: contains not printable characters */
    public void m45809tfZsNJ(int i) {
        m45799lCixm(i, false);
    }

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public final void m45810kFVOXoBRSAaY() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(m45797(), 1.0f);
        this.f49090LdHgwGPDjtfZsNJM = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(500L);
        this.f49090LdHgwGPDjtfZsNJM.addUpdateListener(new EcrQTnpuWeUzy());
    }

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public final boolean m45811SAaYbLdH() {
        return m45795fZsNJMlCixm() && m45828sNJMlC();
    }

    /* JADX INFO: renamed from: ᵋøᢴT㲚nሕÌኧp㫢u㧲W㔔õ㬝e㰋UⱙÈ㫇ÉᕃÚℌz㸰û㻺yぴÅᾌÃⰭÄᭋï㵩ÝⱎhↇôᴚK, reason: contains not printable characters */
    public void m45812TnpuWeUzyhK(int i) {
        if (i == 1 || i == 2) {
            StringBuilder sb = new StringBuilder();
            sb.append("STATE_");
            sb.append(i == 1 ? "DRAGGING" : "SETTLING");
            sb.append(" should not be set externally.");
            throw new IllegalArgumentException(sb.toString());
        }
        if (!this.f49064XoBRSAaYbLdHgw && i == 5) {
            Log.w("BottomSheetBehavior", "Cannot set state: " + i);
            return;
        }
        int i2 = (i == 6 && this.f49045EcrQTnpuWeUzy && m45798x30d4d93a(i) <= this.f49065zyhKqkFVO) ? 3 : i;
        WeakReference weakReference = this.f49106tfZsNJMlCixm;
        if (weakReference == null || weakReference.get() == null) {
            m45826npuWeUzy(i);
        } else {
            View view = (View) this.f49106tfZsNJMlCixm.get();
            m45832HgwGPDjtfZsNJMl(view, new zyhKqkFVOX(view, i2));
        }
    }

    /* JADX INFO: renamed from: ḅhታô㓺K㖶Ï㜬Â㞆qΊÍ㥷kⲂFㆿVᮖç㭷O㙲Õ㩑Ø, reason: contains not printable characters */
    public void m45813hKqkFVO(boolean z) {
        if (this.f49045EcrQTnpuWeUzy == z) {
            return;
        }
        this.f49045EcrQTnpuWeUzy = z;
        if (this.f49106tfZsNJMlCixm != null) {
            m45839tfZsNJMlCixm();
        }
        m45826npuWeUzy((this.f49045EcrQTnpuWeUzy && this.f49054xb13f1487 == 6) ? 3 : this.f49054xb13f1487);
        m45834sNJMlCi(this.f49054xb13f1487, true);
        m45833sNJMlCixm();
    }

    /* JADX INFO: renamed from: ḙØ㴮X㣙Þኦö㔢Ò㭲äᅕoᑬBᘼíድü㮽ÎዑÔⴟý㯴RᴛS㘬AㄽÑ㬆aⴧêᯎã㪃æ㑂YᄵÐㄟbፘÓ㪜L㜚dⰗH, reason: contains not printable characters */
    public final void m45814XoBRSAaYbLdH(View view) {
        boolean z = (Build.VERSION.SDK_INT < 29 || m45822qkFVOXoB() || this.f49097qkFVOXoBRSAaY) ? false : true;
        if (this.f49055EcrQTnpuWeU || this.f49100zyhKqkFVOX || this.f49098OXoBRSAaYbL || this.f49081ixm || this.f49067lCixm || this.f49096xm || z) {
            AbstractC1531zq.m22042EcrQTnpuWeUzy(view, new ixm(z));
        }
    }

    /* JADX INFO: renamed from: ṢÉឥÚᖈz㷄ûዔyᥝÅ㐅Ã㾹Äⴻï㰈Ýრhᐅô㬘KᥧÏẕÂ㶣qኒÍ, reason: contains not printable characters */
    public void m45815zyhKq(boolean z) {
        if (this.f49064XoBRSAaYbLdHgw != z) {
            this.f49064XoBRSAaYbLdHgw = z;
            if (!z && this.f49054xb13f1487 == 5) {
                m45812TnpuWeUzyhK(4);
            }
            m45833sNJMlCixm();
        }
    }

    /* JADX INFO: renamed from: ῳíῠüᆈÎⷜÔ㩕ýᝐRṏSឦA㿁Ñ㲖a㕖êᦊã〩æ㱵Y㳑Ð㢴bᇂÓᔾLᕨd㾴H㲩ì㨐g㳴wẃáეG㧓PᵆD㷮j㬧Ç㞲t㱦â, reason: contains not printable characters */
    public final boolean m45816RSAaYbLdHgwGPDjt() {
        if (this.f49079sNJMlCixm != null) {
            return this.f49074OXoBRSAa || this.f49054xb13f1487 == 1;
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
    public boolean mo3459RSAaYbLdHgwGP(CoordinatorLayout coordinatorLayout, View view, View view2, float f, float f2) {
        WeakReference weakReference;
        return m45842oBRSAaYbLdHgwGPD() && (weakReference = this.f49052) != null && view2 == weakReference.get() && (!(this.f49054xb13f1487 == 3 || this.f49057OXoBRS) || super.mo3459RSAaYbLdHgwGP(coordinatorLayout, view, view2, f, f2));
    }

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public final int m45817Cixm() {
        int i;
        if (this.f49097qkFVOXoBRSAaY) {
            return Math.min(Math.max(this.f49086puWeUzyhK, this.f49062LdHgwGPDjtfZ - ((this.f49105Cixm * 9) / 16)), this.f49092ixm) + this.f49071sNJMlCixm;
        }
        return (this.f49076RSAaYbLdHgwGP || this.f49055EcrQTnpuWeU || (i = this.f49093zyhKq) <= 0) ? this.f49095jtfZsNJMlC + this.f49071sNJMlCixm : Math.max(this.f49095jtfZsNJMlC, i + this.f49058lCixm);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
    public boolean mo3460qkFVOXoB(CoordinatorLayout coordinatorLayout, View view, int i, int i2, int i3, int i4) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(m45793hKqkFVOXoB(i, coordinatorLayout.getPaddingLeft() + coordinatorLayout.getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i2, this.f49048DjtfZs, marginLayoutParams.width), m45793hKqkFVOXoB(i3, coordinatorLayout.getPaddingTop() + coordinatorLayout.getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i4, this.f49078qkFVOXoB, marginLayoutParams.height));
        return true;
    }

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public final boolean m45818HgwGPDjtf(View view) {
        ViewParent parent = view.getParent();
        return parent != null && parent.isLayoutRequested() && view.isAttachedToWindow();
    }

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public final boolean m45819xm() {
        if (this.f49054xb13f1487 == 3) {
            return this.f49107hKqkFVOX || m45843oBRSAaYb();
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾 */
    public void mo3461ixm(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int i3, int i4, int i5, int[] iArr) {
    }

    /* JADX INFO: renamed from: ⱯÂᑀqኑÍ㢸k㬮FᒱVㄈçሾO㫖Õ㵲Ø㕍XᱎÞ㟾öᑱÒ㳢äᵨo㰡B㦪íᠳü㫐Î㑴ÔᶟýℱR㬔SᱹA㴰Ñኃa㸬êォã㙕æ㒇YቼÐ, reason: contains not printable characters */
    public boolean m45820qkFVOXoBRSAaY(long j, float f) {
        return false;
    }

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public final float m45821YbLdHgwG(float f, RoundedCorner roundedCorner) {
        if (roundedCorner != null) {
            float radius = roundedCorner.getRadius();
            if (radius > 0.0f && f > 0.0f) {
                return radius / f;
            }
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public boolean m45822qkFVOXoB() {
        return this.f49076RSAaYbLdHgwGP;
    }

    /* JADX INFO: renamed from: ヹÆ㪦ªᾲºᄠEᤎcṹrⴲî㢟QㆈøⰰT㥧nᮗÌ〴p㮱uᔖWḙõ㴮e㣙UኦÈ㔢É㭲ÚᅕzᑬûᘼyድÅ㮽ÃዑÄⴟï㯴Ýᴛh㘬ôㄽK, reason: contains not printable characters */
    public void m45823EcrQTnpuWeUzyhK(boolean z) {
        this.f49076RSAaYbLdHgwGP = z;
    }

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public final void m45824zyhK(View view, int i) {
        if (view == null) {
            return;
        }
        ViewCompat.m4966Cixm(view, 524288);
        ViewCompat.m4966Cixm(view, 262144);
        ViewCompat.m4966Cixm(view, 1048576);
        int i2 = this.f49099JMlC.get(i, -1);
        if (i2 != -1) {
            ViewCompat.m4966Cixm(view, i2);
            this.f49099JMlC.delete(i);
        }
    }

    /* JADX INFO: renamed from: 㕠ºửE㜛c㞬rᵹî㗧QヷøᮚT㚴nᎭÌ㥟pῲuῢW㨖õ㚙e㮋U㫾È㛠ÉᅤÚㄷz㶮û㷐y㠩Å㨇Ã㩷Ä, reason: contains not printable characters */
    public void m45825EcrQTnpuWeUzy(int i) {
        this.f49101oBRSAaY = i;
    }

    /* JADX INFO: renamed from: 㖏nㅋÌᆺpᮓu㦵WᗴõᚤeᐤU㜵ÈᥕÉᤕÚᖒz㰩ûᵅy㸤ÅᓱÃ, reason: contains not printable characters */
    public void m45826npuWeUzy(int i) {
        if (this.f49054xb13f1487 == i) {
            return;
        }
        this.f49054xb13f1487 = i;
        if (i == 4 || i == 3 || i == 6 || (this.f49064XoBRSAaYbLdHgw && i == 5)) {
            this.f49102VOXoBRSAaYb = i;
        }
        WeakReference weakReference = this.f49106tfZsNJMlCixm;
        if (weakReference == null || ((View) weakReference.get()) == null) {
            return;
        }
        if (i == 3) {
            m45841OXoBRSAaYbLdHg(true);
        } else if (i == 6 || i == 5 || i == 4) {
            m45841OXoBRSAaYbLdHg(false);
        }
        m45834sNJMlCi(i, true);
        if (this.f49077Cixm.size() <= 0) {
            m45833sNJMlCixm();
        } else {
            AbstractC2092ixm.m24710zyhKqkFVOX(this.f49077Cixm.get(0));
            throw null;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
    public boolean mo3466YbLdHgwGPDjtfZsN(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        int i;
        ViewDragHelper viewDragHelper;
        if (!view.isShown() || !this.f49074OXoBRSAa) {
            this.f49059zyhKq = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            m45838bLdHgwGPDjtfZs();
        }
        if (this.f49091MlCixm == null) {
            this.f49091MlCixm = VelocityTracker.obtain();
        }
        this.f49091MlCixm.addMovement(motionEvent);
        if (actionMasked == 0) {
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            this.f49056Cixm = y;
            if (this.f49054xb13f1487 != 2 && m45836Cixm(coordinatorLayout, x, y)) {
                this.f49088zyhK = motionEvent.getPointerId(motionEvent.getActionIndex());
                if (!m45791yhKqkFVOXoB(coordinatorLayout, x, this.f49056Cixm)) {
                    this.f49047RSAaYbLdHg = true;
                }
            }
            this.f49059zyhKq = this.f49088zyhK == -1 && !coordinatorLayout.m3433EcrQTnpuWeUz(view, x, this.f49056Cixm);
        } else if (actionMasked == 1 || actionMasked == 3) {
            this.f49047RSAaYbLdHg = false;
            this.f49088zyhK = -1;
            if (this.f49059zyhKq) {
                this.f49059zyhKq = false;
                return false;
            }
        }
        if (!this.f49059zyhKq && (viewDragHelper = this.f49079sNJMlCixm) != null && viewDragHelper.m5782OXoBRS(motionEvent)) {
            return true;
        }
        WeakReference weakReference = this.f49052;
        View view2 = weakReference != null ? (View) weakReference.get() : null;
        return (actionMasked != 2 || view2 == null || this.f49059zyhKq || this.f49054xb13f1487 == 1 || coordinatorLayout.m3433EcrQTnpuWeUz(view2, (int) motionEvent.getX(), (int) motionEvent.getY()) || this.f49079sNJMlCixm == null || (i = this.f49056Cixm) == -1 || Math.abs(((float) i) - motionEvent.getY()) <= ((float) this.f49079sNJMlCixm.m5799EcrQTnpuWeUz())) ? false : true;
    }

    /* JADX INFO: renamed from: 㗿ÏᯚÂᇞq㻢ÍὶkᱨF㩍V㞎çⱼO㴀Õ㗾ØᦏXᅀÞⵓöㅸÒ㬟äₙoቘBḸíᅉüከÎⴽÔ㣕ý㠠R㵆SሁAᖣÑᲱaᥢêᚗã㡋æⷓY, reason: contains not printable characters */
    public void m45827qkFVOXoBRSAaY(int i) {
        this.f49048DjtfZs = i;
    }

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public boolean m45828sNJMlC() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0092  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a9  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé */
    public void mo3467LdHgwGPDjtfZsNJM(CoordinatorLayout coordinatorLayout, View view, View view2, int i) {
        WeakReference weakReference;
        int i2 = 3;
        if (view.getTop() == m45844jtfZsNJMl()) {
            m45826npuWeUzy(3);
            return;
        }
        if (!m45842oBRSAaYbLdHgwGPD() || ((weakReference = this.f49052) != null && view2 == weakReference.get() && this.f49103Cixm)) {
            if (this.f49075YbLdHgwGPDjtfZsN > 0) {
                if (!this.f49045EcrQTnpuWeUzy && view.getTop() > this.f49049lCixm) {
                    i2 = 6;
                }
            } else if (this.f49064XoBRSAaYbLdHgw && m45831(view, m45803AaYbLdH())) {
                i2 = 5;
            } else if (this.f49075YbLdHgwGPDjtfZsN == 0) {
                int top = view.getTop();
                if (!this.f49045EcrQTnpuWeUzy) {
                    int i3 = this.f49049lCixm;
                    if (top < i3) {
                        if (top >= Math.abs(top - this.f49060EcrQTnpuWeU)) {
                            if (m45787GPDjtfZsNJMl()) {
                                i2 = 4;
                            } else {
                                i2 = 6;
                            }
                        }
                    } else if (Math.abs(top - i3) < Math.abs(top - this.f49060EcrQTnpuWeU)) {
                        i2 = 6;
                    } else {
                        i2 = 4;
                    }
                } else if (Math.abs(top - this.f49065zyhKqkFVO) >= Math.abs(top - this.f49060EcrQTnpuWeU)) {
                    i2 = 4;
                }
            } else {
                if (!this.f49045EcrQTnpuWeUzy) {
                    int top2 = view.getTop();
                    if (Math.abs(top2 - this.f49049lCixm) < Math.abs(top2 - this.f49060EcrQTnpuWeU)) {
                        i2 = 6;
                    }
                }
                i2 = 4;
            }
            m45808NJMlC(view, i2, false);
            this.f49103Cixm = false;
        }
    }

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public final float m45829MlCixm(int i) {
        float f;
        float fM45844jtfZsNJMl;
        int i2 = this.f49060EcrQTnpuWeU;
        if (i > i2 || i2 == m45844jtfZsNJMl()) {
            int i3 = this.f49060EcrQTnpuWeU;
            f = i3 - i;
            fM45844jtfZsNJMl = this.f49062LdHgwGPDjtfZ - i3;
        } else {
            int i4 = this.f49060EcrQTnpuWeU;
            f = i4 - i;
            fM45844jtfZsNJMl = i4 - m45844jtfZsNJMl();
        }
        return f / fM45844jtfZsNJMl;
    }

    /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ, reason: contains not printable characters */
    public void m45830Cixm(boolean z) {
        this.f49074OXoBRSAa = z;
    }

    /* JADX INFO: renamed from: 㢺ëᑧ㻪ጛểᴰⳤ㘺㿖ᮛᇯㆯ㣚ᑁⅲᩆ, reason: contains not printable characters */
    public boolean m45831(View view, float f) {
        if (this.f49068eUzyhK) {
            return true;
        }
        if (m45828sNJMlC() && view.getTop() >= this.f49060EcrQTnpuWeU) {
            return Math.abs((((float) view.getTop()) + (f * this.f49073x6428a58a)) - ((float) this.f49060EcrQTnpuWeU)) / ((float) m45817Cixm()) > 0.5f;
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è */
    public void mo3469AaYbLdHgwGPDjtfZ(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
        jtfZsNJMlC jtfzsnjmlc = (jtfZsNJMlC) parcelable;
        super.mo3469AaYbLdHgwGPDjtfZ(coordinatorLayout, view, jtfzsnjmlc.m5711zyhKqkFVOX());
        m45800LdHgwGPDj(jtfzsnjmlc);
        int i = jtfzsnjmlc.f49116VOXoBRSAa;
        if (i == 1 || i == 2) {
            this.f49054xb13f1487 = 4;
            this.f49102VOXoBRSAaYb = 4;
        } else {
            this.f49054xb13f1487 = i;
            this.f49102VOXoBRSAaYb = i;
        }
    }

    /* JADX INFO: renamed from: 㤲H㖉ì㜮gᳳwᥰáネGኔPፄDჂj㵸Çᖽt㟷âᔟÛⲠfᑲÁᅙà㹠Zみè㾎Ùᄃs㡪N㕄J㚖ÀけðⅤMᙵé㗯ú㫻l㡰þてùᖱòⳮÿ, reason: contains not printable characters */
    public final void m45832HgwGPDjtfZsNJMl(View view, Runnable runnable) {
        if (m45818HgwGPDjtf(view)) {
            view.post(runnable);
        } else {
            runnable.run();
        }
    }

    /* JADX INFO: renamed from: 㥁èỺÙⰂsⱊN㴾J㹆À㕾ð㖵M㾍é㗬úⱗlᖌþㄩù㲊òⱑÿ㐳Cᒶµ㸣ñ㨜å㽢i㧂xụm㴆Ëᓌë㗉㡷Ჸ㓟㣰㾷, reason: contains not printable characters */
    public final void m45833sNJMlCixm() {
        WeakReference weakReference = this.f49106tfZsNJMlCixm;
        if (weakReference != null) {
            m45837DjtfZsNJ((View) weakReference.get(), 0);
        }
        WeakReference weakReference2 = this.f49084YbLdHgwG;
        if (weakReference2 != null) {
            m45837DjtfZsNJ((View) weakReference2.get(), 1);
        }
    }

    /* JADX INFO: renamed from: 㧮èㅎÙㄖsミNᐹJᏇÀㄎðắM㢜é㛄úაl㞼þ㮔ù㺜ò㘴ÿ㖅C㧚µ㹏ñ㶿å㘓i, reason: contains not printable characters */
    public final void m45834sNJMlCi(int i, boolean z) {
        boolean zM45819xm;
        ValueAnimator valueAnimator;
        if (i == 2 || this.f49061VOXoBRSAa == (zM45819xm = m45819xm()) || this.f49053fZsNJMl == null) {
            return;
        }
        this.f49061VOXoBRSAa = zM45819xm;
        if (!z || (valueAnimator = this.f49090LdHgwGPDjtfZsNJM) == null) {
            ValueAnimator valueAnimator2 = this.f49090LdHgwGPDjtfZsNJM;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.f49090LdHgwGPDjtfZsNJM.cancel();
            }
            this.f49053fZsNJMl.m20986MlCixm(this.f49061VOXoBRSAa ? m45797() : 1.0f);
            return;
        }
        if (valueAnimator.isRunning()) {
            this.f49090LdHgwGPDjtfZsNJM.reverse();
        } else {
            this.f49090LdHgwGPDjtfZsNJM.setFloatValues(this.f49053fZsNJMl.m20985LdHgwGPDjtfZsNJM(), zM45819xm ? m45797() : 1.0f);
            this.f49090LdHgwGPDjtfZsNJM.start();
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
    public void mo3472qkFVOXoBRSAaY(CoordinatorLayout.LayoutParams layoutParams) {
        super.mo3472qkFVOXoBRSAaY(layoutParams);
        this.f49106tfZsNJMlCixm = null;
        this.f49079sNJMlCixm = null;
        this.f49069SAaYbLdH = null;
    }

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public void m45835JMlC(int i) {
        if (((View) this.f49106tfZsNJMlCixm.get()) == null || this.f49077Cixm.isEmpty()) {
            return;
        }
        m45829MlCixm(i);
        if (this.f49077Cixm.size() <= 0) {
            return;
        }
        AbstractC2092ixm.m24710zyhKqkFVOX(this.f49077Cixm.get(0));
        throw null;
    }

    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ, reason: contains not printable characters */
    public final boolean m45836Cixm(CoordinatorLayout coordinatorLayout, int i, int i2) {
        WeakReference weakReference = this.f49052;
        View view = weakReference != null ? (View) weakReference.get() : null;
        return view != null && coordinatorLayout.m3433EcrQTnpuWeUz(view, i, i2);
    }

    /* JADX INFO: renamed from: 㰋Dⱙj㫇Çᕃtℌâ㸰Û㻺fぴÁᾌàⰭZᭋè㵩ÙⱎsↇNᴚJ㲦Àᨉð, reason: contains not printable characters */
    public final void m45837DjtfZsNJ(View view, int i) {
        if (view == null) {
            return;
        }
        m45824zyhK(view, i);
        if (!this.f49045EcrQTnpuWeUzy && this.f49054xb13f1487 != 6) {
            this.f49099JMlC.put(i, m45806LdHgwGPDjtfZ(view, AbstractC1159re.bottomsheet_action_expand_halfway, 6));
        }
        if (this.f49064XoBRSAaYbLdHgw && m45828sNJMlC() && this.f49054xb13f1487 != 5) {
            m45789yhKqkFVOX(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.f5563hKqkFVOX, 5);
        }
        int i2 = this.f49054xb13f1487;
        if (i2 == 3) {
            m45789yhKqkFVOX(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.f5553AaYbLdHgwGPDjtfZ, this.f49045EcrQTnpuWeUzy ? 4 : 6);
            return;
        }
        if (i2 == 4) {
            m45789yhKqkFVOX(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.f5536sNJMlCixm, this.f49045EcrQTnpuWeUzy ? 3 : 6);
        } else {
            if (i2 != 6) {
                return;
            }
            m45789yhKqkFVOX(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.f5553AaYbLdHgwGPDjtfZ, 4);
            m45789yhKqkFVOX(view, AccessibilityNodeInfoCompat.AccessibilityActionCompat.f5536sNJMlCixm, 3);
        }
    }

    /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s, reason: contains not printable characters */
    public final void m45838bLdHgwGPDjtfZs() {
        this.f49088zyhK = -1;
        this.f49056Cixm = -1;
        VelocityTracker velocityTracker = this.f49091MlCixm;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f49091MlCixm = null;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
    public void mo3474zyhKqkFVOX(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int[] iArr, int i3) {
        if (i3 == 1) {
            return;
        }
        WeakReference weakReference = this.f49052;
        View view3 = weakReference != null ? (View) weakReference.get() : null;
        if (!m45842oBRSAaYbLdHgwGPD() || view2 == view3) {
            int top = view.getTop();
            int i4 = top - i2;
            if (i2 > 0) {
                if (!this.f49103Cixm && !this.f49085YbLdHgw && view2 == view3 && view2.canScrollVertically(1)) {
                    this.f49057OXoBRS = true;
                    return;
                }
                if (i4 < m45844jtfZsNJMl()) {
                    int iM45844jtfZsNJMl = top - m45844jtfZsNJMl();
                    iArr[1] = iM45844jtfZsNJMl;
                    ViewCompat.m4998Cixm(view, -iM45844jtfZsNJMl);
                    m45826npuWeUzy(3);
                } else {
                    if (!this.f49074OXoBRSAa) {
                        return;
                    }
                    iArr[1] = i2;
                    ViewCompat.m4998Cixm(view, -i2);
                    m45826npuWeUzy(1);
                }
            } else if (i2 < 0) {
                boolean zCanScrollVertically = view2.canScrollVertically(-1);
                if (!this.f49103Cixm && !this.f49085YbLdHgw && view2 == view3 && zCanScrollVertically) {
                    this.f49057OXoBRS = true;
                    return;
                }
                if (!zCanScrollVertically) {
                    if (i4 > this.f49060EcrQTnpuWeU && !m45811SAaYbLdH()) {
                        int i5 = top - this.f49060EcrQTnpuWeU;
                        iArr[1] = i5;
                        ViewCompat.m4998Cixm(view, -i5);
                        m45826npuWeUzy(4);
                    } else {
                        if (!this.f49074OXoBRSAa) {
                            return;
                        }
                        iArr[1] = i2;
                        ViewCompat.m4998Cixm(view, -i2);
                        m45826npuWeUzy(1);
                    }
                }
            }
            m45835JMlC(view.getTop());
            this.f49075YbLdHgwGPDjtfZsN = i2;
            this.f49103Cixm = true;
            this.f49057OXoBRS = false;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ */
    public boolean mo3476jtfZsNJMlC(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.f49054xb13f1487 == 1 && actionMasked == 0) {
            return true;
        }
        if (m45816RSAaYbLdHgwGPDjt()) {
            this.f49079sNJMlCixm.m5777lCixm(motionEvent);
        }
        if (actionMasked == 0) {
            m45838bLdHgwGPDjtfZs();
        }
        if (this.f49091MlCixm == null) {
            this.f49091MlCixm = VelocityTracker.obtain();
        }
        this.f49091MlCixm.addMovement(motionEvent);
        if (m45816RSAaYbLdHgwGPDjt() && actionMasked == 2 && !this.f49059zyhKq && Math.abs(this.f49056Cixm - motionEvent.getY()) > this.f49079sNJMlCixm.m5799EcrQTnpuWeUz()) {
            this.f49079sNJMlCixm.m5775EcrQTnpuWeUzy(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.f49059zyhKq;
    }

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public final void m45839tfZsNJMlCixm() {
        int iM45817Cixm = m45817Cixm();
        if (this.f49045EcrQTnpuWeUzy) {
            this.f49060EcrQTnpuWeU = Math.max(this.f49062LdHgwGPDjtfZ - iM45817Cixm, this.f49065zyhKqkFVO);
        } else {
            this.f49060EcrQTnpuWeU = this.f49062LdHgwGPDjtfZ - iM45817Cixm;
        }
    }

    /* JADX INFO: renamed from: 㸣Û㨜f㽢Á㧂àụZ㴆èᓌÙ㗉s㡷NᲸJ㓟À㣰ð㾷Mㅛé㦄ú㑊l㼰þᴼù, reason: contains not printable characters */
    public void m45840fZsNJMl(int i) {
        this.f49087zyhKqkFVOX = i;
    }

    /* JADX INFO: renamed from: 㺥O㟿ÕዥØㄣX㠬ÞⱉöⵜÒᯄäἊo㸙Bᣇíㇳü㤙ÎᶪÔᰅý㘛RᙦS㞠AᡢÑᚪaᜫêበã㪁æ㻿Y㿏ÐᏕb㻽ÓṛL㵇d㰳Hᄧì㚰g, reason: contains not printable characters */
    public final void m45841OXoBRSAaYbLdHg(boolean z) {
        Map map;
        WeakReference weakReference = this.f49106tfZsNJMlCixm;
        if (weakReference == null) {
            return;
        }
        ViewParent parent = ((View) weakReference.get()).getParent();
        if (parent instanceof CoordinatorLayout) {
            CoordinatorLayout coordinatorLayout = (CoordinatorLayout) parent;
            int childCount = coordinatorLayout.getChildCount();
            if (z) {
                if (this.f49066kFVOXoBRSAaY != null) {
                    return;
                } else {
                    this.f49066kFVOXoBRSAaY = new HashMap(childCount);
                }
            }
            for (int i = 0; i < childCount; i++) {
                View childAt = coordinatorLayout.getChildAt(i);
                if (childAt != this.f49106tfZsNJMlCixm.get()) {
                    if (z) {
                        this.f49066kFVOXoBRSAaY.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                        if (this.f49082ixm) {
                            childAt.setImportantForAccessibility(4);
                        }
                    } else if (this.f49082ixm && (map = this.f49066kFVOXoBRSAaY) != null && map.containsKey(childAt)) {
                        childAt.setImportantForAccessibility(((Integer) this.f49066kFVOXoBRSAaY.get(childAt)).intValue());
                    }
                }
            }
            if (!z) {
                this.f49066kFVOXoBRSAaY = null;
            } else if (this.f49082ixm) {
                ((View) this.f49106tfZsNJMlCixm.get()).sendAccessibilityEvent(8);
            }
        }
    }

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public boolean m45842oBRSAaYbLdHgwGPD() {
        return true;
    }

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public final boolean m45843oBRSAaYb() {
        WeakReference weakReference = this.f49106tfZsNJMlCixm;
        if (weakReference != null && weakReference.get() != null) {
            int[] iArr = new int[2];
            ((View) this.f49106tfZsNJMlCixm.get()).getLocationOnScreen(iArr);
            if (iArr[1] == 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public int m45844jtfZsNJMl() {
        if (this.f49045EcrQTnpuWeUzy) {
            return this.f49065zyhKqkFVO;
        }
        return Math.max(this.f49104jtfZsNJMlC, this.f49072DjtfZsNJMl ? 0 : this.f49094AaYbLdHgwGPDjtfZ);
    }

    /* JADX INFO: renamed from: 㼸ÐᴝbⱴÓᒽLㄲd㷁H㺳ìⱛgᰢwぷáᶽGᢦP㨴DⲆj㩸Ç㽬tᅥâ㐤Ûᒗf㥃ÁჾàᚸZⅆèᬈÙᦼs㩵N㫁J㕏À㟺ð㾢M㙙éⰿúჺlᙚþ, reason: contains not printable characters */
    public void m45845x9b5a29ab(float f) {
        if (f <= 0.0f || f >= 1.0f) {
            throw new IllegalArgumentException("ratio must be a float value between 0 and 1");
        }
        this.f49070ZsNJMlCixm = f;
        if (this.f49106tfZsNJMlCixm != null) {
            m45788vIEcrQTnpuWeU();
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ */
    public Parcelable mo3477hKqkFVOX(CoordinatorLayout coordinatorLayout, View view) {
        return new jtfZsNJMlC(super.mo3477hKqkFVOX(coordinatorLayout, view), this);
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: invalid class name */
    public class qkFVOXoBRSAaY {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public boolean f49121EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final Runnable f49123ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int f49124zyhKqkFVOX;

        /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
        public class zyhKqkFVOX implements Runnable {
            public zyhKqkFVOX() {
            }

            @Override // java.lang.Runnable
            public void run() {
                qkFVOXoBRSAaY.this.f49121EcrQTnpuWeUzy = false;
                ViewDragHelper viewDragHelper = BottomSheetBehavior.this.f49079sNJMlCixm;
                if (viewDragHelper != null && viewDragHelper.m5795qkFVOXoB(true)) {
                    qkFVOXoBRSAaY qkfvoxobrsaay = qkFVOXoBRSAaY.this;
                    qkfvoxobrsaay.m45852ixm(qkfvoxobrsaay.f49124zyhKqkFVOX);
                    return;
                }
                qkFVOXoBRSAaY qkfvoxobrsaay2 = qkFVOXoBRSAaY.this;
                BottomSheetBehavior bottomSheetBehavior = BottomSheetBehavior.this;
                if (bottomSheetBehavior.f49054xb13f1487 == 2) {
                    bottomSheetBehavior.m45826npuWeUzy(qkfvoxobrsaay2.f49124zyhKqkFVOX);
                }
            }
        }

        public qkFVOXoBRSAaY() {
            this.f49123ixm = new zyhKqkFVOX();
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void m45852ixm(int i) {
            WeakReference weakReference = BottomSheetBehavior.this.f49106tfZsNJMlCixm;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            this.f49124zyhKqkFVOX = i;
            if (this.f49121EcrQTnpuWeUzy) {
                return;
            }
            ((View) BottomSheetBehavior.this.f49106tfZsNJMlCixm.get()).postOnAnimation(this.f49123ixm);
            this.f49121EcrQTnpuWeUzy = true;
        }

        public /* synthetic */ qkFVOXoBRSAaY(BottomSheetBehavior bottomSheetBehavior, zyhKqkFVOX zyhkqkfvox) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: invalid class name */
    public static class jtfZsNJMlC extends AbsSavedState {
        public static final Parcelable.Creator<jtfZsNJMlC> CREATOR = new zyhKqkFVOX();

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public final int f49116VOXoBRSAa;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public int f49117RSAaY;

        /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
        public boolean f49118zyhKqkFVO;

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public boolean f49119LdHgwGPDjtfZsNJM;

        /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
        public boolean f49120jtfZsNJMlC;

        /* JADX INFO: renamed from: com.google.android.material.bottomsheet.BottomSheetBehavior$㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ$㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: invalid class name */
        public class zyhKqkFVOX implements Parcelable.ClassLoaderCreator {
            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public jtfZsNJMlC createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new jtfZsNJMlC(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public jtfZsNJMlC[] newArray(int i) {
                return new jtfZsNJMlC[i];
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public jtfZsNJMlC createFromParcel(Parcel parcel) {
                return new jtfZsNJMlC(parcel, (ClassLoader) null);
            }
        }

        public jtfZsNJMlC(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f49116VOXoBRSAa = parcel.readInt();
            this.f49117RSAaY = parcel.readInt();
            this.f49119LdHgwGPDjtfZsNJM = parcel.readInt() == 1;
            this.f49120jtfZsNJMlC = parcel.readInt() == 1;
            this.f49118zyhKqkFVO = parcel.readInt() == 1;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f49116VOXoBRSAa);
            parcel.writeInt(this.f49117RSAaY);
            parcel.writeInt(this.f49119LdHgwGPDjtfZsNJM ? 1 : 0);
            parcel.writeInt(this.f49120jtfZsNJMlC ? 1 : 0);
            parcel.writeInt(this.f49118zyhKqkFVO ? 1 : 0);
        }

        public jtfZsNJMlC(Parcelable parcelable, BottomSheetBehavior bottomSheetBehavior) {
            super(parcelable);
            this.f49116VOXoBRSAa = bottomSheetBehavior.f49054xb13f1487;
            this.f49117RSAaY = bottomSheetBehavior.f49095jtfZsNJMlC;
            this.f49119LdHgwGPDjtfZsNJM = bottomSheetBehavior.f49045EcrQTnpuWeUzy;
            this.f49120jtfZsNJMlC = bottomSheetBehavior.f49064XoBRSAaYbLdHgw;
            this.f49118zyhKqkFVO = bottomSheetBehavior.f49068eUzyhK;
        }
    }

    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i;
        super(context, attributeSet);
        this.f49087zyhKqkFVOX = 0;
        this.f49045EcrQTnpuWeUzy = true;
        this.f49082ixm = false;
        this.f49048DjtfZs = -1;
        this.f49078qkFVOXoB = -1;
        this.f49063RSAaY = new qkFVOXoBRSAaY(this, null);
        this.f49070ZsNJMlCixm = 0.5f;
        this.f49080Cixm = -1.0f;
        this.f49074OXoBRSAa = true;
        this.f49085YbLdHgw = true;
        this.f49054xb13f1487 = 4;
        this.f49102VOXoBRSAaYb = 4;
        this.f49073x6428a58a = 0.1f;
        this.f49077Cixm = new ArrayList();
        this.f49056Cixm = -1;
        this.f49099JMlC = new SparseIntArray();
        this.f49050EcrQTnpuW = new RSAaYb();
        this.f49058lCixm = context.getResources().getDimensionPixelSize(AbstractC0934me.mtrl_min_touch_target_size);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC1294ue.BottomSheetBehavior_Layout);
        int i2 = AbstractC1294ue.BottomSheetBehavior_Layout_backgroundTint;
        if (typedArrayObtainStyledAttributes.hasValue(i2)) {
            this.f49089YbLdHgwGPDjtfZsN = AbstractC0962n5.m20824zyhKqkFVOX(context, typedArrayObtainStyledAttributes, i2);
        }
        if (typedArrayObtainStyledAttributes.hasValue(AbstractC1294ue.BottomSheetBehavior_Layout_shapeAppearance)) {
            this.f49083EcrQTnpuWeUz = C1028oi.m21035oBRSAaY(context, attributeSet, AbstractC0844ke.bottomSheetStyle, f49044hKqkFVOXoB).m21078qkFVOXoB();
        }
        m45790RSAaYbLdHg(context);
        m45810kFVOXoBRSAaY();
        this.f49080Cixm = typedArrayObtainStyledAttributes.getDimension(AbstractC1294ue.BottomSheetBehavior_Layout_android_elevation, -1.0f);
        int i3 = AbstractC1294ue.BottomSheetBehavior_Layout_android_maxWidth;
        if (typedArrayObtainStyledAttributes.hasValue(i3)) {
            m45827qkFVOXoBRSAaY(typedArrayObtainStyledAttributes.getDimensionPixelSize(i3, -1));
        }
        int i4 = AbstractC1294ue.BottomSheetBehavior_Layout_android_maxHeight;
        if (typedArrayObtainStyledAttributes.hasValue(i4)) {
            m45805JMlC(typedArrayObtainStyledAttributes.getDimensionPixelSize(i4, -1));
        }
        int i5 = AbstractC1294ue.BottomSheetBehavior_Layout_behavior_peekHeight;
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(i5);
        if (typedValuePeekValue != null && (i = typedValuePeekValue.data) == -1) {
            m45809tfZsNJ(i);
        } else {
            m45809tfZsNJ(typedArrayObtainStyledAttributes.getDimensionPixelSize(i5, -1));
        }
        m45815zyhKq(typedArrayObtainStyledAttributes.getBoolean(AbstractC1294ue.BottomSheetBehavior_Layout_behavior_hideable, false));
        m45823EcrQTnpuWeUzyhK(typedArrayObtainStyledAttributes.getBoolean(AbstractC1294ue.BottomSheetBehavior_Layout_gestureInsetBottomIgnored, false));
        m45813hKqkFVO(typedArrayObtainStyledAttributes.getBoolean(AbstractC1294ue.BottomSheetBehavior_Layout_behavior_fitToContents, true));
        m45802kFVOXoB(typedArrayObtainStyledAttributes.getBoolean(AbstractC1294ue.BottomSheetBehavior_Layout_behavior_skipCollapsed, false));
        m45830Cixm(typedArrayObtainStyledAttributes.getBoolean(AbstractC1294ue.BottomSheetBehavior_Layout_behavior_draggable, true));
        m45807puWeUzyh(typedArrayObtainStyledAttributes.getBoolean(AbstractC1294ue.BottomSheetBehavior_Layout_behavior_draggableOnNestedScroll, true));
        m45840fZsNJMl(typedArrayObtainStyledAttributes.getInt(AbstractC1294ue.BottomSheetBehavior_Layout_behavior_saveFlags, 0));
        m45845x9b5a29ab(typedArrayObtainStyledAttributes.getFloat(AbstractC1294ue.BottomSheetBehavior_Layout_behavior_halfExpandedRatio, 0.5f));
        int i6 = AbstractC1294ue.BottomSheetBehavior_Layout_behavior_expandedOffset;
        TypedValue typedValuePeekValue2 = typedArrayObtainStyledAttributes.peekValue(i6);
        if (typedValuePeekValue2 != null && typedValuePeekValue2.type == 16) {
            m45804fZsNJMlCix(typedValuePeekValue2.data);
        } else {
            m45804fZsNJMlCix(typedArrayObtainStyledAttributes.getDimensionPixelOffset(i6, 0));
        }
        m45825EcrQTnpuWeUzy(typedArrayObtainStyledAttributes.getInt(AbstractC1294ue.BottomSheetBehavior_Layout_behavior_significantVelocityThreshold, Sdk.SDKError.Reason.BANNER_VIEW_INVALID_SIZE_VALUE));
        this.f49055EcrQTnpuWeU = typedArrayObtainStyledAttributes.getBoolean(AbstractC1294ue.BottomSheetBehavior_Layout_paddingBottomSystemWindowInsets, false);
        this.f49100zyhKqkFVOX = typedArrayObtainStyledAttributes.getBoolean(AbstractC1294ue.BottomSheetBehavior_Layout_paddingLeftSystemWindowInsets, false);
        this.f49098OXoBRSAaYbL = typedArrayObtainStyledAttributes.getBoolean(AbstractC1294ue.BottomSheetBehavior_Layout_paddingRightSystemWindowInsets, false);
        this.f49072DjtfZsNJMl = typedArrayObtainStyledAttributes.getBoolean(AbstractC1294ue.BottomSheetBehavior_Layout_paddingTopSystemWindowInsets, true);
        this.f49081ixm = typedArrayObtainStyledAttributes.getBoolean(AbstractC1294ue.BottomSheetBehavior_Layout_marginLeftSystemWindowInsets, false);
        this.f49067lCixm = typedArrayObtainStyledAttributes.getBoolean(AbstractC1294ue.BottomSheetBehavior_Layout_marginRightSystemWindowInsets, false);
        this.f49096xm = typedArrayObtainStyledAttributes.getBoolean(AbstractC1294ue.BottomSheetBehavior_Layout_marginTopSystemWindowInsets, false);
        this.f49107hKqkFVOX = typedArrayObtainStyledAttributes.getBoolean(AbstractC1294ue.BottomSheetBehavior_Layout_shouldRemoveExpandedCorners, true);
        typedArrayObtainStyledAttributes.recycle();
        this.f49051RSAaYb = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
