package androidx.viewpager.widget;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import androidx.core.content.ContextCompat;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.customview.view.AbsSavedState;
import com.applovin.shadow.okio.Segment;
import com.applovin.shadow.okio.internal.Buffer;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ViewPager extends ViewGroup {

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public int f15251vIEcrQTnpuWeU;

    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ, reason: contains not printable characters */
    public int f15252yhKqkFVOX;

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public int f15253RSAaYbLdHg;

    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters */
    public PageTransformer f15254yhKqkFVOXoB;

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public boolean f15255hKqkFVOXoB;

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public List f15256fZsNJMlCixm;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public Parcelable f15257lCixm;

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public int f15258EcrQTnpuW;

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public float f15259;

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public EdgeEffect f15260x30d4d93a;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public float f15261xb13f1487;

    /* JADX INFO: renamed from: ᖊÓ㝰L㓻d㥻HᱞìᵢgᥥwᎽáᢵGⴹPằDㄘjᢌÇ, reason: contains not printable characters */
    public final Runnable f15262LdHgwGPDj;

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public VelocityTracker f15263Cixm;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public int f15264OXoBRS;

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public boolean f15265AaYbLdH;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public int f15266zyhKq;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public Scroller f15267EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final ItemInfo f15268VOXoBRSAa;

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public boolean f15269LdHgwGPDjtfZ;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final Rect f15270RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public PagerObserver f15271XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public int f15272zyhKqkFVO;

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public int f15273kFVOXoBRSAaY;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public int f15274eUzyhK;

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public float f15275SAaYbLdH;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public ClassLoader f15276ZsNJMlCixm;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public boolean f15277x6428a58a;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public Drawable f15278OXoBRSAa;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public boolean f15279YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public float f15280Cixm;

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public OnPageChangeListener f15281HgwGPDjtf;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public int f15282sNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public boolean f15283Cixm;

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public boolean f15284xm;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final ArrayList f15285EcrQTnpuWeUz;

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public int f15286YbLdHgwG;

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public int f15287qkFVOXoB;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public int f15288YbLdHgw;

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public int f15289zyhK;

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public OnPageChangeListener f15290sNJMlC;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public PagerAdapter f15291LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public float f15292MlCixm;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public int f15293ixm;

    /* JADX INFO: renamed from: 㤲H㖉ì㜮gᳳwᥰáネGኔPፄDჂj㵸Çᖽt㟷âᔟÛⲠfᑲÁᅙà㹠Zみè㾎Ùᄃs㡪N㕄J㚖ÀけðⅤMᙵé㗯ú㫻l㡰þてùᖱòⳮÿ, reason: contains not printable characters */
    public int f15294HgwGPDjtfZsNJMl;

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public int f15295JMlC;

    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ, reason: contains not printable characters */
    public int f15296Cixm;

    /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s, reason: contains not printable characters */
    public ArrayList f15297bLdHgwGPDjtfZs;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public float f15298VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public boolean f15299Cixm;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public int f15300jtfZsNJMlC;

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public boolean f15301Cixm;

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public int f15302tfZsNJMlCixm;

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public List f15303oBRSAaYbLdHgwGPD;

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public boolean f15304oBRSAaYb;

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public EdgeEffect f15305jtfZsNJMl;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public int f15306hKqkFVOX;

    /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ, reason: contains not printable characters */
    public static final int[] f15250Cixm = {R.attr.layout_gravity};

    /* JADX INFO: renamed from: ᠵÌ㯅p㿌u㴊W㠌õᓉeᗚUᕛÈᴠÉ㟎Ú㬚z㔿ûᇒyᏑÅឰÃᨧÄᨀï㑹Ýᤙh, reason: contains not printable characters */
    public static final Comparator f15248puWeUzyh = new Comparator<ItemInfo>() { // from class: androidx.viewpager.widget.ViewPager.1
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int compare(ItemInfo itemInfo, ItemInfo itemInfo2) {
            return itemInfo.f15310EcrQTnpuWeUzy - itemInfo2.f15310EcrQTnpuWeUzy;
        }
    };

    /* JADX INFO: renamed from: ᛦâ㿾Û㼤fᶵÁ㯞àᘎZᗛèἢÙヤs㛌N㩴J㠫Àṫð㟓M㛡éᚡúίlᎁþ㷝ùဩòḂÿ㶟C㕵µゎñ㘻åᕗiῙx, reason: contains not printable characters */
    public static final Interpolator f15247fZsNJMlCix = new Interpolator() { // from class: androidx.viewpager.widget.ViewPager.2
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };

    /* JADX INFO: renamed from: ḅhታô㓺K㖶Ï㜬Â㞆qΊÍ㥷kⲂFㆿVᮖç㭷O㙲Õ㩑Ø, reason: contains not printable characters */
    public static final ViewPositionComparator f15249hKqkFVO = new ViewPositionComparator();

    /* JADX INFO: renamed from: androidx.viewpager.widget.ViewPager$3, reason: invalid class name */
    public class AnonymousClass3 implements Runnable {

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public final /* synthetic */ ViewPager f15307hKqkFVOX;

        @Override // java.lang.Runnable
        public void run() {
            this.f15307hKqkFVOX.setScrollState(0);
            this.f15307hKqkFVOX.m15395LdHgwGPDjtfZsNJM();
        }
    }

    /* JADX INFO: renamed from: androidx.viewpager.widget.ViewPager$4, reason: invalid class name */
    class AnonymousClass4 implements OnApplyWindowInsetsListener {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final /* synthetic */ ViewPager f15308EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final Rect f15309zyhKqkFVOX;

        @Override // androidx.core.view.OnApplyWindowInsetsListener
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public WindowInsetsCompat mo424zyhKqkFVOX(View view, WindowInsetsCompat windowInsetsCompat) {
            WindowInsetsCompat windowInsetsCompatM4962x6428a58a = ViewCompat.m4962x6428a58a(view, windowInsetsCompat);
            if (windowInsetsCompatM4962x6428a58a.m5234RSAaYbLdHgwGP()) {
                return windowInsetsCompatM4962x6428a58a;
            }
            Rect rect = this.f15309zyhKqkFVOX;
            rect.left = windowInsetsCompatM4962x6428a58a.m5229fZsNJMl();
            rect.top = windowInsetsCompatM4962x6428a58a.m5227DjtfZs();
            rect.right = windowInsetsCompatM4962x6428a58a.m5240YbLdHgwGPDjtfZsN();
            rect.bottom = windowInsetsCompatM4962x6428a58a.m5231lCixm();
            int childCount = this.f15308EcrQTnpuWeUzy.getChildCount();
            for (int i = 0; i < childCount; i++) {
                WindowInsetsCompat windowInsetsCompatM4990qkFVOXoBRSAaY = ViewCompat.m4990qkFVOXoBRSAaY(this.f15308EcrQTnpuWeUzy.getChildAt(i), windowInsetsCompatM4962x6428a58a);
                rect.left = Math.min(windowInsetsCompatM4990qkFVOXoBRSAaY.m5229fZsNJMl(), rect.left);
                rect.top = Math.min(windowInsetsCompatM4990qkFVOXoBRSAaY.m5227DjtfZs(), rect.top);
                rect.right = Math.min(windowInsetsCompatM4990qkFVOXoBRSAaY.m5240YbLdHgwGPDjtfZsN(), rect.right);
                rect.bottom = Math.min(windowInsetsCompatM4990qkFVOXoBRSAaY.m5231lCixm(), rect.bottom);
            }
            return windowInsetsCompatM4962x6428a58a.m5230EcrQTnpuWeU(rect.left, rect.top, rect.right, rect.bottom);
        }
    }

    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    public @interface DecorView {
    }

    public static class ItemInfo {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f15310EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public float f15311RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public boolean f15312ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public Object f15313zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public float f15314oBRSAaY;
    }

    public class MyAccessibilityDelegate extends AccessibilityDelegateCompat {

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final /* synthetic */ ViewPager f15321RSAaYb;

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
        public boolean mo4771fZsNJMl(View view, int i, Bundle bundle) {
            if (super.mo4771fZsNJMl(view, i, bundle)) {
                return true;
            }
            if (i == 4096) {
                if (!this.f15321RSAaYb.canScrollHorizontally(1)) {
                    return false;
                }
                ViewPager viewPager = this.f15321RSAaYb;
                viewPager.setCurrentItem(viewPager.f15300jtfZsNJMlC + 1);
                return true;
            }
            if (i != 8192 || !this.f15321RSAaYb.canScrollHorizontally(-1)) {
                return false;
            }
            ViewPager viewPager2 = this.f15321RSAaYb;
            viewPager2.setCurrentItem(viewPager2.f15300jtfZsNJMlC - 1);
            return true;
        }

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public final boolean m15408zyhKq() {
            PagerAdapter pagerAdapter = this.f15321RSAaYb.f15291LdHgwGPDjtfZsNJM;
            return pagerAdapter != null && pagerAdapter.m15357oBRSAaY() > 1;
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
        public void mo4777jtfZsNJMlC(View view, AccessibilityEvent accessibilityEvent) {
            PagerAdapter pagerAdapter;
            super.mo4777jtfZsNJMlC(view, accessibilityEvent);
            accessibilityEvent.setClassName(ViewPager.class.getName());
            accessibilityEvent.setScrollable(m15408zyhKq());
            if (accessibilityEvent.getEventType() != 4096 || (pagerAdapter = this.f15321RSAaYb.f15291LdHgwGPDjtfZsNJM) == null) {
                return;
            }
            accessibilityEvent.setItemCount(pagerAdapter.m15357oBRSAaY());
            accessibilityEvent.setFromIndex(this.f15321RSAaYb.f15300jtfZsNJMlC);
            accessibilityEvent.setToIndex(this.f15321RSAaYb.f15300jtfZsNJMlC);
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        public void mo4778qkFVOXoBRSAaY(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.mo4778qkFVOXoBRSAaY(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.m5333x30d4d93a(ViewPager.class.getName());
            accessibilityNodeInfoCompat.m5378EcrQTnpuWeUzyhK(m15408zyhKq());
            if (this.f15321RSAaYb.canScrollHorizontally(1)) {
                accessibilityNodeInfoCompat.m5380zyhKqkFVOX(Buffer.SEGMENTING_THRESHOLD);
            }
            if (this.f15321RSAaYb.canScrollHorizontally(-1)) {
                accessibilityNodeInfoCompat.m5380zyhKqkFVOX(Segment.SIZE);
            }
        }
    }

    public interface OnAdapterChangeListener {
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        void mo15361EcrQTnpuWeUzy(ViewPager viewPager, PagerAdapter pagerAdapter, PagerAdapter pagerAdapter2);
    }

    public interface OnPageChangeListener {
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        void mo15362RSAaYb(int i);

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        void mo15363ixm(int i);

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        void mo15364zyhKqkFVOX(int i, float f, int i2);
    }

    public interface PageTransformer {
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        void m15409zyhKqkFVOX(View view, float f);
    }

    public class PagerObserver extends DataSetObserver {
        public PagerObserver() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            ViewPager.this.m15400qkFVOXoBRSAaY();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            ViewPager.this.m15400qkFVOXoBRSAaY();
        }
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: androidx.viewpager.widget.ViewPager.SavedState.1
            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }
        };

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public int f15323VOXoBRSAa;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public Parcelable f15324RSAaY;

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public ClassLoader f15325LdHgwGPDjtfZsNJM;

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.f15323VOXoBRSAa + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.f15323VOXoBRSAa);
            parcel.writeParcelable(this.f15324RSAaY, i);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.f15323VOXoBRSAa = parcel.readInt();
            this.f15324RSAaY = parcel.readParcelable(classLoader);
            this.f15325LdHgwGPDjtfZsNJM = classLoader;
        }
    }

    public static class SimpleOnPageChangeListener implements OnPageChangeListener {
        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        public void mo15362RSAaYb(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public void mo15363ixm(int i) {
        }

        @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo15364zyhKqkFVOX(int i, float f, int i2) {
        }
    }

    public static class ViewPositionComparator implements Comparator<View> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters and merged with bridge method [inline-methods] */
        public int compare(View view, View view2) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            LayoutParams layoutParams2 = (LayoutParams) view2.getLayoutParams();
            boolean z = layoutParams.f15318zyhKqkFVOX;
            if (z != layoutParams2.f15318zyhKqkFVOX) {
                return z ? 1 : -1;
            }
            return layoutParams.f15320oBRSAaY - layoutParams2.f15320oBRSAaY;
        }
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private void setScrollingCacheEnabled(boolean z) {
        if (this.f15299Cixm != z) {
            this.f15299Cixm = z;
        }
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public static boolean m15365lCixm(View view) {
        return view.getClass().getAnnotation(DecorView.class) != null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList arrayList, int i, int i2) {
        ItemInfo itemInfoM15401OXoBRSAaYbL;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() == 0 && (itemInfoM15401OXoBRSAaYbL = m15401OXoBRSAaYbL(childAt)) != null && itemInfoM15401OXoBRSAaYbL.f15310EcrQTnpuWeUzy == this.f15300jtfZsNJMlC) {
                    childAt.addFocusables(arrayList, i, i2);
                }
            }
        }
        if ((descendantFocusability != 262144 || size == arrayList.size()) && isFocusable()) {
            if ((i2 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
                return;
            }
            arrayList.add(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList arrayList) {
        ItemInfo itemInfoM15401OXoBRSAaYbL;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (itemInfoM15401OXoBRSAaYbL = m15401OXoBRSAaYbL(childAt)) != null && itemInfoM15401OXoBRSAaYbL.f15310EcrQTnpuWeUzy == this.f15300jtfZsNJMlC) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        boolean zM15365lCixm = layoutParams2.f15318zyhKqkFVOX | m15365lCixm(view);
        layoutParams2.f15318zyhKqkFVOX = zM15365lCixm;
        if (!this.f15279YbLdHgwGPDjtfZsN) {
            super.addView(view, i, layoutParams);
        } else {
            if (zM15365lCixm) {
                throw new IllegalStateException("Cannot add pager decor view during layout");
            }
            layoutParams2.f15316RSAaYb = true;
            addViewInLayout(view, i, layoutParams);
        }
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        if (this.f15291LdHgwGPDjtfZsNJM == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        if (i < 0) {
            return scrollX > ((int) (((float) clientWidth) * this.f15261xb13f1487));
        }
        return i > 0 && scrollX < ((int) (((float) clientWidth) * this.f15298VOXoBRSAaYb));
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && super.checkLayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void computeScroll() {
        this.f15283Cixm = true;
        if (this.f15267EcrQTnpuWeU.isFinished() || !this.f15267EcrQTnpuWeU.computeScrollOffset()) {
            m15398jtfZsNJMlC(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.f15267EcrQTnpuWeU.getCurrX();
        int currY = this.f15267EcrQTnpuWeU.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (!m15376VOXoBRSAa(currX)) {
                this.f15267EcrQTnpuWeU.abortAnimation();
                scrollTo(0, currY);
            }
        }
        ViewCompat.m4975YbLdHgwG(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent) || m15385RSAaYbLdHgwGP(keyEvent);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        ItemInfo itemInfoM15401OXoBRSAaYbL;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (itemInfoM15401OXoBRSAaYbL = m15401OXoBRSAaYbL(childAt)) != null && itemInfoM15401OXoBRSAaYbL.f15310EcrQTnpuWeUzy == this.f15300jtfZsNJMlC && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        PagerAdapter pagerAdapter;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean zDraw = false;
        if (overScrollMode == 0 || (overScrollMode == 1 && (pagerAdapter = this.f15291LdHgwGPDjtfZsNJM) != null && pagerAdapter.m15357oBRSAaY() > 1)) {
            if (!this.f15305jtfZsNJMl.isFinished()) {
                int iSave = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate((-height) + getPaddingTop(), this.f15261xb13f1487 * width);
                this.f15305jtfZsNJMl.setSize(height, width);
                zDraw = this.f15305jtfZsNJMl.draw(canvas);
                canvas.restoreToCount(iSave);
            }
            if (!this.f15260x30d4d93a.isFinished()) {
                int iSave2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.f15298VOXoBRSAaYb + 1.0f)) * width2);
                this.f15260x30d4d93a.setSize(height2, width2);
                zDraw |= this.f15260x30d4d93a.draw(canvas);
                canvas.restoreToCount(iSave2);
            }
        } else {
            this.f15305jtfZsNJMl.finish();
            this.f15260x30d4d93a.finish();
        }
        if (zDraw) {
            ViewCompat.m4975YbLdHgwG(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f15278OXoBRSAa;
        if (drawable == null || !drawable.isStateful()) {
            return;
        }
        drawable.setState(getDrawableState());
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public PagerAdapter getAdapter() {
        return this.f15291LdHgwGPDjtfZsNJM;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i, int i2) {
        if (this.f15252yhKqkFVOX == 2) {
            i2 = (i - 1) - i2;
        }
        return ((LayoutParams) ((View) this.f15297bLdHgwGPDjtfZs.get(i2)).getLayoutParams()).f15319jtfZsNJMlC;
    }

    public int getCurrentItem() {
        return this.f15300jtfZsNJMlC;
    }

    public int getOffscreenPageLimit() {
        return this.f15293ixm;
    }

    public int getPageMargin() {
        return this.f15274eUzyhK;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f15265AaYbLdH = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.f15262LdHgwGPDj);
        Scroller scroller = this.f15267EcrQTnpuWeU;
        if (scroller != null && !scroller.isFinished()) {
            this.f15267EcrQTnpuWeU.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i;
        float f;
        super.onDraw(canvas);
        if (this.f15274eUzyhK <= 0 || this.f15278OXoBRSAa == null || this.f15285EcrQTnpuWeUz.size() <= 0 || this.f15291LdHgwGPDjtfZsNJM == null) {
            return;
        }
        int scrollX = getScrollX();
        int width = getWidth();
        float f2 = width;
        float f3 = this.f15274eUzyhK / f2;
        int i2 = 0;
        ItemInfo itemInfo = (ItemInfo) this.f15285EcrQTnpuWeUz.get(0);
        float f4 = itemInfo.f15314oBRSAaY;
        int size = this.f15285EcrQTnpuWeUz.size();
        int i3 = itemInfo.f15310EcrQTnpuWeUzy;
        int i4 = ((ItemInfo) this.f15285EcrQTnpuWeUz.get(size - 1)).f15310EcrQTnpuWeUzy;
        while (i3 < i4) {
            while (true) {
                i = itemInfo.f15310EcrQTnpuWeUzy;
                if (i3 <= i || i2 >= size) {
                    break;
                }
                i2++;
                itemInfo = (ItemInfo) this.f15285EcrQTnpuWeUz.get(i2);
            }
            if (i3 == i) {
                float f5 = itemInfo.f15314oBRSAaY;
                float f6 = itemInfo.f15311RSAaYb;
                f = (f5 + f6) * f2;
                f4 = f5 + f6 + f3;
            } else {
                float fM15351puWeUzyhK = this.f15291LdHgwGPDjtfZsNJM.m15351puWeUzyhK(i3);
                f = (f4 + fM15351puWeUzyhK) * f2;
                f4 += fM15351puWeUzyhK + f3;
            }
            if (this.f15274eUzyhK + f > scrollX) {
                this.f15278OXoBRSAa.setBounds(Math.round(f), this.f15288YbLdHgw, Math.round(this.f15274eUzyhK + f), this.f15264OXoBRS);
                this.f15278OXoBRSAa.draw(canvas);
            }
            if (f > scrollX + width) {
                return;
            }
            i3++;
            scrollX = scrollX;
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            m15387Cixm();
            return false;
        }
        if (action != 0) {
            if (this.f15301Cixm) {
                return true;
            }
            if (this.f15269LdHgwGPDjtfZ) {
                return false;
            }
        }
        if (action == 0) {
            float x = motionEvent.getX();
            this.f15292MlCixm = x;
            this.f15259 = x;
            float y = motionEvent.getY();
            this.f15275SAaYbLdH = y;
            this.f15280Cixm = y;
            this.f15289zyhK = motionEvent.getPointerId(0);
            this.f15269LdHgwGPDjtfZ = false;
            this.f15283Cixm = true;
            this.f15267EcrQTnpuWeU.computeScrollOffset();
            if (this.f15294HgwGPDjtfZsNJMl != 2 || Math.abs(this.f15267EcrQTnpuWeU.getFinalX() - this.f15267EcrQTnpuWeU.getCurrX()) <= this.f15258EcrQTnpuW) {
                m15398jtfZsNJMlC(false);
                this.f15301Cixm = false;
            } else {
                this.f15267EcrQTnpuWeU.abortAnimation();
                this.f15277x6428a58a = false;
                m15395LdHgwGPDjtfZsNJM();
                this.f15301Cixm = true;
                m15375EcrQTnpuWeU(true);
                setScrollState(1);
            }
        } else if (action == 2) {
            int i = this.f15289zyhK;
            if (i != -1) {
                int iFindPointerIndex = motionEvent.findPointerIndex(i);
                float x2 = motionEvent.getX(iFindPointerIndex);
                float f = x2 - this.f15259;
                float fAbs = Math.abs(f);
                float y2 = motionEvent.getY(iFindPointerIndex);
                float fAbs2 = Math.abs(y2 - this.f15275SAaYbLdH);
                if (f != 0.0f && !m15399xm(this.f15259, f) && m15403oBRSAaY(this, false, (int) f, (int) x2, (int) y2)) {
                    this.f15259 = x2;
                    this.f15280Cixm = y2;
                    this.f15269LdHgwGPDjtfZ = true;
                    return false;
                }
                int i2 = this.f15251vIEcrQTnpuWeU;
                if (fAbs > i2 && fAbs * 0.5f > fAbs2) {
                    this.f15301Cixm = true;
                    m15375EcrQTnpuWeU(true);
                    setScrollState(1);
                    float f2 = this.f15292MlCixm;
                    float f3 = this.f15251vIEcrQTnpuWeU;
                    this.f15259 = f > 0.0f ? f2 + f3 : f2 - f3;
                    this.f15280Cixm = y2;
                    setScrollingCacheEnabled(true);
                } else if (fAbs2 > i2) {
                    this.f15269LdHgwGPDjtfZ = true;
                }
                if (this.f15301Cixm && m15377RSAaY(x2)) {
                    ViewCompat.m4975YbLdHgwG(this);
                }
            }
        } else if (action == 6) {
            m15397AaYbLdHgwGPDjtfZ(motionEvent);
        }
        if (this.f15263Cixm == null) {
            this.f15263Cixm = VelocityTracker.obtain();
        }
        this.f15263Cixm.addMovement(motionEvent);
        return this.f15301Cixm;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0072  */
    /* JADX WARN: Code duplicated, block: B:24:0x0076  */
    /* JADX WARN: Code duplicated, block: B:26:0x007a  */
    /* JADX WARN: Code duplicated, block: B:27:0x007c  */
    /* JADX WARN: Code duplicated, block: B:29:0x008e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0094  */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        ItemInfo itemInfoM15401OXoBRSAaYbL;
        int iMax;
        int measuredWidth;
        int iMax2;
        int measuredHeight;
        int childCount = getChildCount();
        int i5 = i3 - i;
        int i6 = i4 - i2;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int scrollX = getScrollX();
        int i7 = 0;
        for (int i8 = 0; i8 < childCount; i8++) {
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.f15318zyhKqkFVOX) {
                    int i9 = layoutParams.f15315EcrQTnpuWeUzy;
                    int i10 = i9 & 7;
                    int i11 = i9 & 112;
                    if (i10 != 1) {
                        if (i10 == 3) {
                            measuredWidth = childAt.getMeasuredWidth() + paddingLeft;
                        } else if (i10 != 5) {
                            measuredWidth = paddingLeft;
                        } else {
                            iMax = (i5 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        if (i11 != 16) {
                            if (i11 != 48) {
                                measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                            } else if (i11 != 80) {
                                measuredHeight = paddingTop;
                            } else {
                                iMax2 = (i6 - paddingBottom) - childAt.getMeasuredHeight();
                                paddingBottom += childAt.getMeasuredHeight();
                            }
                            int i12 = paddingLeft + scrollX;
                            childAt.layout(i12, paddingTop, childAt.getMeasuredWidth() + i12, paddingTop + childAt.getMeasuredHeight());
                            i7++;
                            paddingTop = measuredHeight;
                            paddingLeft = measuredWidth;
                        } else {
                            iMax2 = Math.max((i6 - childAt.getMeasuredHeight()) / 2, paddingTop);
                        }
                        int i13 = iMax2;
                        measuredHeight = paddingTop;
                        paddingTop = i13;
                        int i14 = paddingLeft + scrollX;
                        childAt.layout(i14, paddingTop, childAt.getMeasuredWidth() + i14, paddingTop + childAt.getMeasuredHeight());
                        i7++;
                        paddingTop = measuredHeight;
                        paddingLeft = measuredWidth;
                    } else {
                        iMax = Math.max((i5 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i15 = iMax;
                    measuredWidth = paddingLeft;
                    paddingLeft = i15;
                    if (i11 != 16) {
                        if (i11 != 48) {
                            measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                        } else if (i11 != 80) {
                            measuredHeight = paddingTop;
                        } else {
                            iMax2 = (i6 - paddingBottom) - childAt.getMeasuredHeight();
                            paddingBottom += childAt.getMeasuredHeight();
                        }
                        int i16 = paddingLeft + scrollX;
                        childAt.layout(i16, paddingTop, childAt.getMeasuredWidth() + i16, paddingTop + childAt.getMeasuredHeight());
                        i7++;
                        paddingTop = measuredHeight;
                        paddingLeft = measuredWidth;
                    } else {
                        iMax2 = Math.max((i6 - childAt.getMeasuredHeight()) / 2, paddingTop);
                    }
                    int i17 = iMax2;
                    measuredHeight = paddingTop;
                    paddingTop = i17;
                    int i18 = paddingLeft + scrollX;
                    childAt.layout(i18, paddingTop, childAt.getMeasuredWidth() + i18, paddingTop + childAt.getMeasuredHeight());
                    i7++;
                    paddingTop = measuredHeight;
                    paddingLeft = measuredWidth;
                }
            }
        }
        int i19 = (i5 - paddingLeft) - paddingRight;
        for (int i20 = 0; i20 < childCount; i20++) {
            View childAt2 = getChildAt(i20);
            if (childAt2.getVisibility() != 8) {
                LayoutParams layoutParams2 = (LayoutParams) childAt2.getLayoutParams();
                if (!layoutParams2.f15318zyhKqkFVOX && (itemInfoM15401OXoBRSAaYbL = m15401OXoBRSAaYbL(childAt2)) != null) {
                    float f = i19;
                    int i21 = ((int) (itemInfoM15401OXoBRSAaYbL.f15314oBRSAaY * f)) + paddingLeft;
                    if (layoutParams2.f15316RSAaYb) {
                        layoutParams2.f15316RSAaYb = false;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (f * layoutParams2.f15317ixm), 1073741824), View.MeasureSpec.makeMeasureSpec((i6 - paddingTop) - paddingBottom, 1073741824));
                    }
                    childAt2.layout(i21, paddingTop, childAt2.getMeasuredWidth() + i21, childAt2.getMeasuredHeight() + paddingTop);
                }
            }
        }
        this.f15288YbLdHgw = paddingTop;
        this.f15264OXoBRS = i6 - paddingBottom;
        this.f15287qkFVOXoB = i7;
        if (this.f15265AaYbLdH) {
            z2 = false;
            m15378XoBRSAaYbLdHgw(this.f15300jtfZsNJMlC, false, 0, false);
        } else {
            z2 = false;
        }
        this.f15265AaYbLdH = z2;
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        LayoutParams layoutParams;
        LayoutParams layoutParams2;
        int i3;
        setMeasuredDimension(View.getDefaultSize(0, i), View.getDefaultSize(0, i2));
        int measuredWidth = getMeasuredWidth();
        this.f15286YbLdHgwG = Math.min(measuredWidth / 10, this.f15302tfZsNJMlCixm);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i4 = 0;
        while (true) {
            boolean z = true;
            int i5 = 1073741824;
            if (i4 >= childCount) {
                break;
            }
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8 && (layoutParams2 = (LayoutParams) childAt.getLayoutParams()) != null && layoutParams2.f15318zyhKqkFVOX) {
                int i6 = layoutParams2.f15315EcrQTnpuWeUzy;
                int i7 = i6 & 7;
                int i8 = i6 & 112;
                boolean z2 = i8 == 48 || i8 == 80;
                if (i7 != 3 && i7 != 5) {
                    z = false;
                }
                int i9 = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
                if (z2) {
                    i3 = Integer.MIN_VALUE;
                    i9 = 1073741824;
                } else {
                    i3 = z ? 1073741824 : Integer.MIN_VALUE;
                }
                int i10 = ((ViewGroup.LayoutParams) layoutParams2).width;
                if (i10 != -2) {
                    if (i10 == -1) {
                        i10 = paddingLeft;
                    }
                    i9 = 1073741824;
                } else {
                    i10 = paddingLeft;
                }
                int i11 = ((ViewGroup.LayoutParams) layoutParams2).height;
                if (i11 == -2) {
                    i11 = measuredHeight;
                    i5 = i3;
                } else if (i11 == -1) {
                    i11 = measuredHeight;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i10, i9), View.MeasureSpec.makeMeasureSpec(i11, i5));
                if (z2) {
                    measuredHeight -= childAt.getMeasuredHeight();
                } else if (z) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
            i4++;
        }
        this.f15282sNJMlCixm = View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        this.f15266zyhKq = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.f15279YbLdHgwGPDjtfZsN = true;
        m15395LdHgwGPDjtfZsNJM();
        this.f15279YbLdHgwGPDjtfZsN = false;
        int childCount2 = getChildCount();
        for (int i12 = 0; i12 < childCount2; i12++) {
            View childAt2 = getChildAt(i12);
            if (childAt2.getVisibility() != 8 && ((layoutParams = (LayoutParams) childAt2.getLayoutParams()) == null || !layoutParams.f15318zyhKqkFVOX)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * layoutParams.f15317ixm), 1073741824), this.f15266zyhKq);
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        int i3;
        int i4;
        ItemInfo itemInfoM15401OXoBRSAaYbL;
        int childCount = getChildCount();
        if ((i & 2) != 0) {
            i3 = childCount;
            i2 = 0;
            i4 = 1;
        } else {
            i2 = childCount - 1;
            i3 = -1;
            i4 = -1;
        }
        while (i2 != i3) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == 0 && (itemInfoM15401OXoBRSAaYbL = m15401OXoBRSAaYbL(childAt)) != null && itemInfoM15401OXoBRSAaYbL.f15310EcrQTnpuWeUzy == this.f15300jtfZsNJMlC && childAt.requestFocus(i, rect)) {
                return true;
            }
            i2 += i4;
        }
        return false;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.m5711zyhKqkFVOX());
        PagerAdapter pagerAdapter = this.f15291LdHgwGPDjtfZsNJM;
        if (pagerAdapter != null) {
            pagerAdapter.mo6853qkFVOXoB(savedState.f15324RSAaY, savedState.f15325LdHgwGPDjtfZsNJM);
            m15384OXoBRSAa(savedState.f15323VOXoBRSAa, false, true);
        } else {
            this.f15272zyhKqkFVO = savedState.f15323VOXoBRSAa;
            this.f15257lCixm = savedState.f15324RSAaY;
            this.f15276ZsNJMlCixm = savedState.f15325LdHgwGPDjtfZsNJM;
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f15323VOXoBRSAa = this.f15300jtfZsNJMlC;
        PagerAdapter pagerAdapter = this.f15291LdHgwGPDjtfZsNJM;
        if (pagerAdapter != null) {
            savedState.f15324RSAaY = pagerAdapter.mo6855zyhKq();
        }
        return savedState;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            int i5 = this.f15274eUzyhK;
            m15379zyhKqkFVO(i, i3, i5, i5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00dc  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        PagerAdapter pagerAdapter;
        if (this.f15255hKqkFVOXoB) {
            return true;
        }
        boolean zM15387Cixm = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (pagerAdapter = this.f15291LdHgwGPDjtfZsNJM) == null || pagerAdapter.m15357oBRSAaY() == 0) {
            return false;
        }
        if (this.f15263Cixm == null) {
            this.f15263Cixm = VelocityTracker.obtain();
        }
        this.f15263Cixm.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.f15267EcrQTnpuWeU.abortAnimation();
            this.f15277x6428a58a = false;
            m15395LdHgwGPDjtfZsNJM();
            float x = motionEvent.getX();
            this.f15292MlCixm = x;
            this.f15259 = x;
            float y = motionEvent.getY();
            this.f15275SAaYbLdH = y;
            this.f15280Cixm = y;
            this.f15289zyhK = motionEvent.getPointerId(0);
        } else if (action != 1) {
            if (action != 2) {
                if (action != 3) {
                    if (action == 5) {
                        int actionIndex = motionEvent.getActionIndex();
                        this.f15259 = motionEvent.getX(actionIndex);
                        this.f15289zyhK = motionEvent.getPointerId(actionIndex);
                    } else if (action == 6) {
                        m15397AaYbLdHgwGPDjtfZ(motionEvent);
                        this.f15259 = motionEvent.getX(motionEvent.findPointerIndex(this.f15289zyhK));
                    }
                } else if (this.f15301Cixm) {
                    m15378XoBRSAaYbLdHgw(this.f15300jtfZsNJMlC, true, 0, false);
                    zM15387Cixm = m15387Cixm();
                }
            } else if (!this.f15301Cixm) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f15289zyhK);
                if (iFindPointerIndex == -1) {
                    zM15387Cixm = m15387Cixm();
                } else {
                    float x2 = motionEvent.getX(iFindPointerIndex);
                    float fAbs = Math.abs(x2 - this.f15259);
                    float y2 = motionEvent.getY(iFindPointerIndex);
                    float fAbs2 = Math.abs(y2 - this.f15280Cixm);
                    if (fAbs > this.f15251vIEcrQTnpuWeU && fAbs > fAbs2) {
                        this.f15301Cixm = true;
                        m15375EcrQTnpuWeU(true);
                        float f = this.f15292MlCixm;
                        this.f15259 = x2 - f > 0.0f ? f + this.f15251vIEcrQTnpuWeU : f - this.f15251vIEcrQTnpuWeU;
                        this.f15280Cixm = y2;
                        setScrollState(1);
                        setScrollingCacheEnabled(true);
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                    if (this.f15301Cixm) {
                        zM15387Cixm = m15377RSAaY(motionEvent.getX(motionEvent.findPointerIndex(this.f15289zyhK)));
                    }
                }
            } else if (this.f15301Cixm) {
                zM15387Cixm = m15377RSAaY(motionEvent.getX(motionEvent.findPointerIndex(this.f15289zyhK)));
            }
        } else if (this.f15301Cixm) {
            VelocityTracker velocityTracker = this.f15263Cixm;
            velocityTracker.computeCurrentVelocity(1000, this.f15273kFVOXoBRSAaY);
            int xVelocity = (int) velocityTracker.getXVelocity(this.f15289zyhK);
            this.f15277x6428a58a = true;
            int clientWidth = getClientWidth();
            int scrollX = getScrollX();
            ItemInfo itemInfoM15383DjtfZsNJMl = m15383DjtfZsNJMl();
            float f2 = clientWidth;
            m15391YbLdHgw(m15392puWeUzyhK(itemInfoM15383DjtfZsNJMl.f15310EcrQTnpuWeUzy, ((scrollX / f2) - itemInfoM15383DjtfZsNJMl.f15314oBRSAaY) / (itemInfoM15383DjtfZsNJMl.f15311RSAaYb + (this.f15274eUzyhK / f2)), xVelocity, (int) (motionEvent.getX(motionEvent.findPointerIndex(this.f15289zyhK)) - this.f15292MlCixm)), true, true, xVelocity);
            zM15387Cixm = m15387Cixm();
        }
        if (zM15387Cixm) {
            ViewCompat.m4975YbLdHgwG(this);
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.f15279YbLdHgwGPDjtfZsN) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public void setAdapter(PagerAdapter pagerAdapter) {
        PagerAdapter pagerAdapter2 = this.f15291LdHgwGPDjtfZsNJM;
        if (pagerAdapter2 != null) {
            pagerAdapter2.m15356zyhKqkFVOX(null);
            this.f15291LdHgwGPDjtfZsNJM.mo6852DjtfZsNJMl(this);
            for (int i = 0; i < this.f15285EcrQTnpuWeUz.size(); i++) {
                ItemInfo itemInfo = (ItemInfo) this.f15285EcrQTnpuWeUz.get(i);
                this.f15291LdHgwGPDjtfZsNJM.mo6847EcrQTnpuWeUzy(this, itemInfo.f15310EcrQTnpuWeUzy, itemInfo.f15313zyhKqkFVOX);
            }
            this.f15291LdHgwGPDjtfZsNJM.mo6848RSAaYb(this);
            this.f15285EcrQTnpuWeUz.clear();
            m15368lCixm();
            this.f15300jtfZsNJMlC = 0;
            scrollTo(0, 0);
        }
        PagerAdapter pagerAdapter3 = this.f15291LdHgwGPDjtfZsNJM;
        this.f15291LdHgwGPDjtfZsNJM = pagerAdapter;
        this.f15306hKqkFVOX = 0;
        if (pagerAdapter != null) {
            if (this.f15271XoBRSAaYbLdHgw == null) {
                this.f15271XoBRSAaYbLdHgw = new PagerObserver();
            }
            this.f15291LdHgwGPDjtfZsNJM.m15356zyhKqkFVOX(this.f15271XoBRSAaYbLdHgw);
            this.f15277x6428a58a = false;
            boolean z = this.f15265AaYbLdH;
            this.f15265AaYbLdH = true;
            this.f15306hKqkFVOX = this.f15291LdHgwGPDjtfZsNJM.m15357oBRSAaY();
            if (this.f15272zyhKqkFVO >= 0) {
                this.f15291LdHgwGPDjtfZsNJM.mo6853qkFVOXoB(this.f15257lCixm, this.f15276ZsNJMlCixm);
                m15384OXoBRSAa(this.f15272zyhKqkFVO, false, true);
                this.f15272zyhKqkFVO = -1;
                this.f15257lCixm = null;
                this.f15276ZsNJMlCixm = null;
            } else if (z) {
                requestLayout();
            } else {
                m15395LdHgwGPDjtfZsNJM();
            }
        }
        List list = this.f15303oBRSAaYbLdHgwGPD;
        if (list == null || list.isEmpty()) {
            return;
        }
        int size = this.f15303oBRSAaYbLdHgwGPD.size();
        for (int i2 = 0; i2 < size; i2++) {
            ((OnAdapterChangeListener) this.f15303oBRSAaYbLdHgwGPD.get(i2)).mo15361EcrQTnpuWeUzy(this, pagerAdapter3, pagerAdapter);
        }
    }

    public void setCurrentItem(int i) {
        this.f15277x6428a58a = false;
        m15384OXoBRSAa(i, !this.f15265AaYbLdH, false);
    }

    public void setOffscreenPageLimit(int i) {
        if (i < 1) {
            Log.w("ViewPager", "Requested offscreen page limit " + i + " too small; defaulting to 1");
            i = 1;
        }
        if (i != this.f15293ixm) {
            this.f15293ixm = i;
            m15395LdHgwGPDjtfZsNJM();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(OnPageChangeListener onPageChangeListener) {
        this.f15290sNJMlC = onPageChangeListener;
    }

    public void setPageMargin(int i) {
        int i2 = this.f15274eUzyhK;
        this.f15274eUzyhK = i;
        int width = getWidth();
        m15379zyhKqkFVO(width, width, i, i2);
        requestLayout();
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.f15278OXoBRSAa = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public void setScrollState(int i) {
        if (this.f15294HgwGPDjtfZsNJMl == i) {
            return;
        }
        this.f15294HgwGPDjtfZsNJMl = i;
        if (this.f15254yhKqkFVOXoB != null) {
            m15386qkFVOXoB(i != 0);
        }
        m15394YbLdHgwGPDjtfZsN(i);
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f15278OXoBRSAa;
    }

    /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
    public void m15366EcrQTnpuWeUzy(OnAdapterChangeListener onAdapterChangeListener) {
        if (this.f15303oBRSAaYbLdHgwGPD == null) {
            this.f15303oBRSAaYbLdHgwGPD = new ArrayList();
        }
        this.f15303oBRSAaYbLdHgwGPD.add(onAdapterChangeListener);
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public float m15367DjtfZs(float f) {
        return (float) Math.sin((f - 0.5f) * 0.47123894f);
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final void m15368lCixm() {
        int i = 0;
        while (i < getChildCount()) {
            if (!((LayoutParams) getChildAt(i).getLayoutParams()).f15318zyhKqkFVOX) {
                removeViewAt(i);
                i--;
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
    public final void m15369RSAaYb(ItemInfo itemInfo, int i, ItemInfo itemInfo2) {
        int i2;
        int i3;
        ItemInfo itemInfo3;
        ItemInfo itemInfo4;
        int iM15357oBRSAaY = this.f15291LdHgwGPDjtfZsNJM.m15357oBRSAaY();
        int clientWidth = getClientWidth();
        float f = clientWidth > 0 ? this.f15274eUzyhK / clientWidth : 0.0f;
        if (itemInfo2 != null) {
            int i4 = itemInfo2.f15310EcrQTnpuWeUzy;
            int i5 = itemInfo.f15310EcrQTnpuWeUzy;
            if (i4 < i5) {
                float fM15351puWeUzyhK = itemInfo2.f15314oBRSAaY + itemInfo2.f15311RSAaYb + f;
                int i6 = i4 + 1;
                int i7 = 0;
                while (i6 <= itemInfo.f15310EcrQTnpuWeUzy && i7 < this.f15285EcrQTnpuWeUz.size()) {
                    Object obj = this.f15285EcrQTnpuWeUz.get(i7);
                    while (true) {
                        itemInfo4 = (ItemInfo) obj;
                        if (i6 <= itemInfo4.f15310EcrQTnpuWeUzy || i7 >= this.f15285EcrQTnpuWeUz.size() - 1) {
                            break;
                        }
                        i7++;
                        obj = this.f15285EcrQTnpuWeUz.get(i7);
                    }
                    while (i6 < itemInfo4.f15310EcrQTnpuWeUzy) {
                        fM15351puWeUzyhK += this.f15291LdHgwGPDjtfZsNJM.m15351puWeUzyhK(i6) + f;
                        i6++;
                    }
                    itemInfo4.f15314oBRSAaY = fM15351puWeUzyhK;
                    fM15351puWeUzyhK += itemInfo4.f15311RSAaYb + f;
                    i6++;
                }
            } else if (i4 > i5) {
                int size = this.f15285EcrQTnpuWeUz.size() - 1;
                float fM15351puWeUzyhK2 = itemInfo2.f15314oBRSAaY;
                while (true) {
                    i4--;
                    if (i4 < itemInfo.f15310EcrQTnpuWeUzy || size < 0) {
                        break;
                    }
                    Object obj2 = this.f15285EcrQTnpuWeUz.get(size);
                    while (true) {
                        itemInfo3 = (ItemInfo) obj2;
                        if (i4 >= itemInfo3.f15310EcrQTnpuWeUzy || size <= 0) {
                            break;
                        }
                        size--;
                        obj2 = this.f15285EcrQTnpuWeUz.get(size);
                    }
                    while (i4 > itemInfo3.f15310EcrQTnpuWeUzy) {
                        fM15351puWeUzyhK2 -= this.f15291LdHgwGPDjtfZsNJM.m15351puWeUzyhK(i4) + f;
                        i4--;
                    }
                    fM15351puWeUzyhK2 -= itemInfo3.f15311RSAaYb + f;
                    itemInfo3.f15314oBRSAaY = fM15351puWeUzyhK2;
                }
            }
        }
        int size2 = this.f15285EcrQTnpuWeUz.size();
        float fM15351puWeUzyhK3 = itemInfo.f15314oBRSAaY;
        int i8 = itemInfo.f15310EcrQTnpuWeUzy;
        int i9 = i8 - 1;
        this.f15261xb13f1487 = i8 == 0 ? fM15351puWeUzyhK3 : -3.4028235E38f;
        int i10 = iM15357oBRSAaY - 1;
        this.f15298VOXoBRSAaYb = i8 == i10 ? (itemInfo.f15311RSAaYb + fM15351puWeUzyhK3) - 1.0f : Float.MAX_VALUE;
        int i11 = i - 1;
        while (i11 >= 0) {
            ItemInfo itemInfo5 = (ItemInfo) this.f15285EcrQTnpuWeUz.get(i11);
            while (true) {
                i3 = itemInfo5.f15310EcrQTnpuWeUzy;
                if (i9 <= i3) {
                    break;
                }
                fM15351puWeUzyhK3 -= this.f15291LdHgwGPDjtfZsNJM.m15351puWeUzyhK(i9) + f;
                i9--;
            }
            fM15351puWeUzyhK3 -= itemInfo5.f15311RSAaYb + f;
            itemInfo5.f15314oBRSAaY = fM15351puWeUzyhK3;
            if (i3 == 0) {
                this.f15261xb13f1487 = fM15351puWeUzyhK3;
            }
            i11--;
            i9--;
        }
        float fM15351puWeUzyhK4 = itemInfo.f15314oBRSAaY + itemInfo.f15311RSAaYb + f;
        int i12 = itemInfo.f15310EcrQTnpuWeUzy + 1;
        int i13 = i + 1;
        while (i13 < size2) {
            ItemInfo itemInfo6 = (ItemInfo) this.f15285EcrQTnpuWeUz.get(i13);
            while (true) {
                i2 = itemInfo6.f15310EcrQTnpuWeUzy;
                if (i12 >= i2) {
                    break;
                }
                fM15351puWeUzyhK4 += this.f15291LdHgwGPDjtfZsNJM.m15351puWeUzyhK(i12) + f;
                i12++;
            }
            if (i2 == i10) {
                this.f15298VOXoBRSAaYb = (itemInfo6.f15311RSAaYb + fM15351puWeUzyhK4) - 1.0f;
            }
            itemInfo6.f15314oBRSAaY = fM15351puWeUzyhK4;
            fM15351puWeUzyhK4 += itemInfo6.f15311RSAaYb + f;
            i13++;
            i12++;
        }
        this.f15304oBRSAaYb = false;
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public final void m15370fZsNJMl(int i) {
        OnPageChangeListener onPageChangeListener = this.f15290sNJMlC;
        if (onPageChangeListener != null) {
            onPageChangeListener.mo15362RSAaYb(i);
        }
        List list = this.f15256fZsNJMlCixm;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                OnPageChangeListener onPageChangeListener2 = (OnPageChangeListener) this.f15256fZsNJMlCixm.get(i2);
                if (onPageChangeListener2 != null) {
                    onPageChangeListener2.mo15362RSAaYb(i);
                }
            }
        }
        OnPageChangeListener onPageChangeListener3 = this.f15281HgwGPDjtf;
        if (onPageChangeListener3 != null) {
            onPageChangeListener3.mo15362RSAaYb(i);
        }
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public void m15371xb13f1487(int i, int i2, int i3) {
        int scrollX;
        int iAbs;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        Scroller scroller = this.f15267EcrQTnpuWeU;
        if (scroller == null || scroller.isFinished()) {
            scrollX = getScrollX();
        } else {
            scrollX = this.f15283Cixm ? this.f15267EcrQTnpuWeU.getCurrX() : this.f15267EcrQTnpuWeU.getStartX();
            this.f15267EcrQTnpuWeU.abortAnimation();
            setScrollingCacheEnabled(false);
        }
        int i4 = scrollX;
        int scrollY = getScrollY();
        int i5 = i - i4;
        int i6 = i2 - scrollY;
        if (i5 == 0 && i6 == 0) {
            m15398jtfZsNJMlC(false);
            m15395LdHgwGPDjtfZsNJM();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientWidth = getClientWidth();
        int i7 = clientWidth / 2;
        float f = clientWidth;
        float f2 = i7;
        float fM15367DjtfZs = f2 + (m15367DjtfZs(Math.min(1.0f, (Math.abs(i5) * 1.0f) / f)) * f2);
        int iAbs2 = Math.abs(i3);
        if (iAbs2 > 0) {
            iAbs = Math.round(Math.abs(fM15367DjtfZs / iAbs2) * 1000.0f) * 4;
        } else {
            iAbs = (int) (((Math.abs(i5) / ((f * this.f15291LdHgwGPDjtfZsNJM.m15351puWeUzyhK(this.f15300jtfZsNJMlC)) + this.f15274eUzyhK)) + 1.0f) * 100.0f);
        }
        int iMin = Math.min(iAbs, Sdk.SDKError.Reason.NATIVE_ASSET_ERROR_VALUE);
        this.f15283Cixm = false;
        this.f15267EcrQTnpuWeU.startScroll(i4, scrollY, i5, i6, iMin);
        ViewCompat.m4975YbLdHgwG(this);
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public final Rect m15372EcrQTnpuWeU(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left += viewGroup.getLeft();
            rect.right += viewGroup.getRight();
            rect.top += viewGroup.getTop();
            rect.bottom += viewGroup.getBottom();
            parent = viewGroup.getParent();
        }
        return rect;
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public OnPageChangeListener m15373OXoBRS(OnPageChangeListener onPageChangeListener) {
        OnPageChangeListener onPageChangeListener2 = this.f15281HgwGPDjtf;
        this.f15281HgwGPDjtf = onPageChangeListener;
        return onPageChangeListener2;
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public final void m15374lCixm(int i, float f, int i2) {
        OnPageChangeListener onPageChangeListener = this.f15290sNJMlC;
        if (onPageChangeListener != null) {
            onPageChangeListener.mo15364zyhKqkFVOX(i, f, i2);
        }
        List list = this.f15256fZsNJMlCixm;
        if (list != null) {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                OnPageChangeListener onPageChangeListener2 = (OnPageChangeListener) this.f15256fZsNJMlCixm.get(i3);
                if (onPageChangeListener2 != null) {
                    onPageChangeListener2.mo15364zyhKqkFVOX(i, f, i2);
                }
            }
        }
        OnPageChangeListener onPageChangeListener3 = this.f15281HgwGPDjtf;
        if (onPageChangeListener3 != null) {
            onPageChangeListener3.mo15364zyhKqkFVOX(i, f, i2);
        }
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final void m15375EcrQTnpuWeU(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final boolean m15376VOXoBRSAa(int i) {
        if (this.f15285EcrQTnpuWeUz.size() == 0) {
            if (this.f15265AaYbLdH) {
                return false;
            }
            this.f15284xm = false;
            m15382sNJMlCixm(0, 0.0f, 0);
            if (this.f15284xm) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        ItemInfo itemInfoM15383DjtfZsNJMl = m15383DjtfZsNJMl();
        int clientWidth = getClientWidth();
        int i2 = this.f15274eUzyhK;
        int i3 = clientWidth + i2;
        float f = clientWidth;
        int i4 = itemInfoM15383DjtfZsNJMl.f15310EcrQTnpuWeUzy;
        float f2 = ((i / f) - itemInfoM15383DjtfZsNJMl.f15314oBRSAaY) / (itemInfoM15383DjtfZsNJMl.f15311RSAaYb + (i2 / f));
        this.f15284xm = false;
        m15382sNJMlCixm(i4, f2, (int) (i3 * f2));
        if (this.f15284xm) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public final boolean m15377RSAaY(float f) {
        boolean z;
        boolean z2;
        float f2 = this.f15259 - f;
        this.f15259 = f;
        float scrollX = getScrollX() + f2;
        float clientWidth = getClientWidth();
        float f3 = this.f15261xb13f1487 * clientWidth;
        float f4 = this.f15298VOXoBRSAaYb * clientWidth;
        boolean z3 = false;
        ItemInfo itemInfo = (ItemInfo) this.f15285EcrQTnpuWeUz.get(0);
        ArrayList arrayList = this.f15285EcrQTnpuWeUz;
        ItemInfo itemInfo2 = (ItemInfo) arrayList.get(arrayList.size() - 1);
        if (itemInfo.f15310EcrQTnpuWeUzy != 0) {
            f3 = itemInfo.f15314oBRSAaY * clientWidth;
            z = false;
        } else {
            z = true;
        }
        if (itemInfo2.f15310EcrQTnpuWeUzy != this.f15291LdHgwGPDjtfZsNJM.m15357oBRSAaY() - 1) {
            f4 = itemInfo2.f15314oBRSAaY * clientWidth;
            z2 = false;
        } else {
            z2 = true;
        }
        if (scrollX < f3) {
            if (z) {
                this.f15305jtfZsNJMl.onPull(Math.abs(f3 - scrollX) / clientWidth);
                z3 = true;
            }
            scrollX = f3;
        } else if (scrollX > f4) {
            if (z2) {
                this.f15260x30d4d93a.onPull(Math.abs(scrollX - f4) / clientWidth);
                z3 = true;
            }
            scrollX = f4;
        }
        int i = (int) scrollX;
        this.f15259 += scrollX - i;
        scrollTo(i, getScrollY());
        m15376VOXoBRSAa(i);
        return z3;
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public final void m15378XoBRSAaYbLdHgw(int i, boolean z, int i2, boolean z2) {
        ItemInfo itemInfoM15388ixm = m15388ixm(i);
        int clientWidth = itemInfoM15388ixm != null ? (int) (getClientWidth() * Math.max(this.f15261xb13f1487, Math.min(itemInfoM15388ixm.f15314oBRSAaY, this.f15298VOXoBRSAaYb))) : 0;
        if (z) {
            m15371xb13f1487(clientWidth, 0, i2);
            if (z2) {
                m15370fZsNJMl(i);
                return;
            }
            return;
        }
        if (z2) {
            m15370fZsNJMl(i);
        }
        m15398jtfZsNJMlC(false);
        scrollTo(clientWidth, 0);
        m15376VOXoBRSAa(clientWidth);
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final void m15379zyhKqkFVO(int i, int i2, int i3, int i4) {
        if (i2 > 0 && !this.f15285EcrQTnpuWeUz.isEmpty()) {
            if (!this.f15267EcrQTnpuWeU.isFinished()) {
                this.f15267EcrQTnpuWeU.setFinalX(getCurrentItem() * getClientWidth());
                return;
            } else {
                scrollTo((int) ((getScrollX() / (((i2 - getPaddingLeft()) - getPaddingRight()) + i4)) * (((i - getPaddingLeft()) - getPaddingRight()) + i3)), getScrollY());
                return;
            }
        }
        ItemInfo itemInfoM15388ixm = m15388ixm(this.f15300jtfZsNJMlC);
        int iMin = (int) ((itemInfoM15388ixm != null ? Math.min(itemInfoM15388ixm.f15314oBRSAaY, this.f15298VOXoBRSAaYb) : 0.0f) * ((i - getPaddingLeft()) - getPaddingRight()));
        if (iMin != getScrollX()) {
            m15398jtfZsNJMlC(false);
            scrollTo(iMin, getScrollY());
        }
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public void m15380eUzyhK(int i, boolean z) {
        this.f15277x6428a58a = false;
        m15384OXoBRSAa(i, z, false);
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public void m15381ZsNJMlCixm(OnAdapterChangeListener onAdapterChangeListener) {
        List list = this.f15303oBRSAaYbLdHgwGPD;
        if (list != null) {
            list.remove(onAdapterChangeListener);
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0065  */
    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public void m15382sNJMlCixm(int i, float f, int i2) {
        int iMax;
        int width;
        int left;
        if (this.f15287qkFVOXoB > 0) {
            int scrollX = getScrollX();
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            int width2 = getWidth();
            int childCount = getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (layoutParams.f15318zyhKqkFVOX) {
                    int i4 = layoutParams.f15315EcrQTnpuWeUzy & 7;
                    if (i4 != 1) {
                        if (i4 == 3) {
                            width = childAt.getWidth() + paddingLeft;
                        } else if (i4 != 5) {
                            width = paddingLeft;
                        } else {
                            iMax = (width2 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        left = (paddingLeft + scrollX) - childAt.getLeft();
                        if (left != 0) {
                            childAt.offsetLeftAndRight(left);
                        }
                        paddingLeft = width;
                    } else {
                        iMax = Math.max((width2 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i5 = iMax;
                    width = paddingLeft;
                    paddingLeft = i5;
                    left = (paddingLeft + scrollX) - childAt.getLeft();
                    if (left != 0) {
                        childAt.offsetLeftAndRight(left);
                    }
                    paddingLeft = width;
                }
            }
        }
        m15374lCixm(i, f, i2);
        if (this.f15254yhKqkFVOXoB != null) {
            int scrollX2 = getScrollX();
            int childCount2 = getChildCount();
            for (int i6 = 0; i6 < childCount2; i6++) {
                View childAt2 = getChildAt(i6);
                if (!((LayoutParams) childAt2.getLayoutParams()).f15318zyhKqkFVOX) {
                    this.f15254yhKqkFVOXoB.m15409zyhKqkFVOX(childAt2, (childAt2.getLeft() - scrollX2) / getClientWidth());
                }
            }
        }
        this.f15284xm = true;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public final ItemInfo m15383DjtfZsNJMl() {
        int i;
        int clientWidth = getClientWidth();
        float f = 0.0f;
        float scrollX = clientWidth > 0 ? getScrollX() / clientWidth : 0.0f;
        float f2 = clientWidth > 0 ? this.f15274eUzyhK / clientWidth : 0.0f;
        int i2 = 0;
        boolean z = true;
        ItemInfo itemInfo = null;
        int i3 = -1;
        float f3 = 0.0f;
        while (i2 < this.f15285EcrQTnpuWeUz.size()) {
            ItemInfo itemInfo2 = (ItemInfo) this.f15285EcrQTnpuWeUz.get(i2);
            if (!z && itemInfo2.f15310EcrQTnpuWeUzy != (i = i3 + 1)) {
                itemInfo2 = this.f15268VOXoBRSAa;
                itemInfo2.f15314oBRSAaY = f + f3 + f2;
                itemInfo2.f15310EcrQTnpuWeUzy = i;
                itemInfo2.f15311RSAaYb = this.f15291LdHgwGPDjtfZsNJM.m15351puWeUzyhK(i);
                i2--;
            }
            ItemInfo itemInfo3 = itemInfo2;
            f = itemInfo3.f15314oBRSAaY;
            float f4 = itemInfo3.f15311RSAaYb + f + f2;
            if (!z && scrollX < f) {
                break;
            }
            if (scrollX < f4 || i2 == this.f15285EcrQTnpuWeUz.size() - 1) {
                return itemInfo3;
            }
            int i4 = itemInfo3.f15310EcrQTnpuWeUzy;
            float f5 = itemInfo3.f15311RSAaYb;
            i2++;
            i3 = i4;
            f3 = f5;
            itemInfo = itemInfo3;
            z = false;
        }
        return itemInfo;
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public void m15384OXoBRSAa(int i, boolean z, boolean z2) {
        m15391YbLdHgw(i, z, z2, 0);
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public boolean m15385RSAaYbLdHgwGP(KeyEvent keyEvent) {
        if (keyEvent.getAction() != 0) {
            return false;
        }
        int keyCode = keyEvent.getKeyCode();
        if (keyCode == 21) {
            return keyEvent.hasModifiers(2) ? m15406hKqkFVOX() : m15389ixm(17);
        }
        if (keyCode == 22) {
            return keyEvent.hasModifiers(2) ? m15390EcrQTnpuWeUz() : m15389ixm(66);
        }
        if (keyCode != 61) {
            return false;
        }
        if (keyEvent.hasNoModifiers()) {
            return m15389ixm(2);
        }
        if (keyEvent.hasModifiers(1)) {
            return m15389ixm(1);
        }
        return false;
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void m15386qkFVOXoB(boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).setLayerType(z ? this.f15296Cixm : 0, null);
        }
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final boolean m15387Cixm() {
        this.f15289zyhK = -1;
        m15396zyhKq();
        this.f15305jtfZsNJMl.onRelease();
        this.f15260x30d4d93a.onRelease();
        return this.f15305jtfZsNJMl.isFinished() || this.f15260x30d4d93a.isFinished();
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public ItemInfo m15388ixm(int i) {
        for (int i2 = 0; i2 < this.f15285EcrQTnpuWeUz.size(); i2++) {
            ItemInfo itemInfo = (ItemInfo) this.f15285EcrQTnpuWeUz.get(i2);
            if (itemInfo.f15310EcrQTnpuWeUzy == i) {
                return itemInfo;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00bf  */
    /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
    public boolean m15389ixm(int i) {
        boolean zM15406hKqkFVOX;
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
            break;
        }
        if (viewFindFocus != null) {
            ViewParent parent = viewFindFocus.getParent();
            while (true) {
                if (!(parent instanceof ViewGroup)) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(viewFindFocus.getClass().getSimpleName());
                    for (ViewParent parent2 = viewFindFocus.getParent(); parent2 instanceof ViewGroup; parent2 = parent2.getParent()) {
                        sb.append(" => ");
                        sb.append(parent2.getClass().getSimpleName());
                    }
                    Log.e("ViewPager", "arrowScroll tried to find focus based on non-child current focused view " + sb.toString());
                    viewFindFocus = null;
                    break;
                }
                if (parent == this) {
                    break;
                }
                parent = parent.getParent();
            }
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i);
        if (viewFindNextFocus == null || viewFindNextFocus == viewFindFocus) {
            if (i == 17 || i == 1) {
                zM15406hKqkFVOX = m15406hKqkFVOX();
            } else if (i == 66 || i == 2) {
                zM15406hKqkFVOX = m15390EcrQTnpuWeUz();
            } else {
                zM15406hKqkFVOX = false;
            }
        } else if (i == 17) {
            zM15406hKqkFVOX = (viewFindFocus == null || m15372EcrQTnpuWeU(this.f15270RSAaY, viewFindNextFocus).left < m15372EcrQTnpuWeU(this.f15270RSAaY, viewFindFocus).left) ? viewFindNextFocus.requestFocus() : m15406hKqkFVOX();
        } else if (i == 66) {
            zM15406hKqkFVOX = (viewFindFocus == null || m15372EcrQTnpuWeU(this.f15270RSAaY, viewFindNextFocus).left > m15372EcrQTnpuWeU(this.f15270RSAaY, viewFindFocus).left) ? viewFindNextFocus.requestFocus() : m15390EcrQTnpuWeUz();
        } else {
            zM15406hKqkFVOX = false;
        }
        if (zM15406hKqkFVOX) {
            playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i));
        }
        return zM15406hKqkFVOX;
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public boolean m15390EcrQTnpuWeUz() {
        PagerAdapter pagerAdapter = this.f15291LdHgwGPDjtfZsNJM;
        if (pagerAdapter == null || this.f15300jtfZsNJMlC >= pagerAdapter.m15357oBRSAaY() - 1) {
            return false;
        }
        m15380eUzyhK(this.f15300jtfZsNJMlC + 1, true);
        return true;
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public void m15391YbLdHgw(int i, boolean z, boolean z2, int i2) {
        PagerAdapter pagerAdapter = this.f15291LdHgwGPDjtfZsNJM;
        if (pagerAdapter == null || pagerAdapter.m15357oBRSAaY() <= 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (!z2 && this.f15300jtfZsNJMlC == i && this.f15285EcrQTnpuWeUz.size() != 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        if (i < 0) {
            i = 0;
        } else if (i >= this.f15291LdHgwGPDjtfZsNJM.m15357oBRSAaY()) {
            i = this.f15291LdHgwGPDjtfZsNJM.m15357oBRSAaY() - 1;
        }
        int i3 = this.f15293ixm;
        int i4 = this.f15300jtfZsNJMlC;
        if (i > i4 + i3 || i < i4 - i3) {
            for (int i5 = 0; i5 < this.f15285EcrQTnpuWeUz.size(); i5++) {
                ((ItemInfo) this.f15285EcrQTnpuWeUz.get(i5)).f15312ixm = true;
            }
        }
        boolean z3 = this.f15300jtfZsNJMlC != i;
        if (!this.f15265AaYbLdH) {
            m15405jtfZsNJMlC(i);
            m15378XoBRSAaYbLdHgw(i, z, i2, z3);
        } else {
            this.f15300jtfZsNJMlC = i;
            if (z3) {
                m15370fZsNJMl(i);
            }
            requestLayout();
        }
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public final int m15392puWeUzyhK(int i, float f, int i2, int i3) {
        if (Math.abs(i3) <= this.f15295JMlC || Math.abs(i2) <= this.f15253RSAaYbLdHg) {
            i += (int) (f + (i >= this.f15300jtfZsNJMlC ? 0.4f : 0.6f));
        } else if (i2 <= 0) {
            i++;
        }
        if (this.f15285EcrQTnpuWeUz.size() <= 0) {
            return i;
        }
        ItemInfo itemInfo = (ItemInfo) this.f15285EcrQTnpuWeUz.get(0);
        ArrayList arrayList = this.f15285EcrQTnpuWeUz;
        return Math.max(itemInfo.f15310EcrQTnpuWeUzy, Math.min(i, ((ItemInfo) arrayList.get(arrayList.size() - 1)).f15310EcrQTnpuWeUzy));
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public ItemInfo m15393zyhKqkFVOX(int i, int i2) {
        ItemInfo itemInfo = new ItemInfo();
        itemInfo.f15310EcrQTnpuWeUzy = i;
        itemInfo.f15313zyhKqkFVOX = this.f15291LdHgwGPDjtfZsNJM.mo6849fZsNJMl(this, i);
        itemInfo.f15311RSAaYb = this.f15291LdHgwGPDjtfZsNJM.m15351puWeUzyhK(i);
        if (i2 < 0 || i2 >= this.f15285EcrQTnpuWeUz.size()) {
            this.f15285EcrQTnpuWeUz.add(itemInfo);
            return itemInfo;
        }
        this.f15285EcrQTnpuWeUz.add(i2, itemInfo);
        return itemInfo;
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public final void m15394YbLdHgwGPDjtfZsN(int i) {
        OnPageChangeListener onPageChangeListener = this.f15290sNJMlC;
        if (onPageChangeListener != null) {
            onPageChangeListener.mo15363ixm(i);
        }
        List list = this.f15256fZsNJMlCixm;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                OnPageChangeListener onPageChangeListener2 = (OnPageChangeListener) this.f15256fZsNJMlCixm.get(i2);
                if (onPageChangeListener2 != null) {
                    onPageChangeListener2.mo15363ixm(i);
                }
            }
        }
        OnPageChangeListener onPageChangeListener3 = this.f15281HgwGPDjtf;
        if (onPageChangeListener3 != null) {
            onPageChangeListener3.mo15363ixm(i);
        }
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public void m15395LdHgwGPDjtfZsNJM() {
        m15405jtfZsNJMlC(this.f15300jtfZsNJMlC);
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public final void m15396zyhKq() {
        this.f15301Cixm = false;
        this.f15269LdHgwGPDjtfZ = false;
        VelocityTracker velocityTracker = this.f15263Cixm;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.f15263Cixm = null;
        }
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final void m15397AaYbLdHgwGPDjtfZ(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f15289zyhK) {
            int i = actionIndex == 0 ? 1 : 0;
            this.f15259 = motionEvent.getX(i);
            this.f15289zyhK = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.f15263Cixm;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
    public final void m15398jtfZsNJMlC(boolean z) {
        boolean z2 = this.f15294HgwGPDjtfZsNJMl == 2;
        if (z2) {
            setScrollingCacheEnabled(false);
            if (!this.f15267EcrQTnpuWeU.isFinished()) {
                this.f15267EcrQTnpuWeU.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.f15267EcrQTnpuWeU.getCurrX();
                int currY = this.f15267EcrQTnpuWeU.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        m15376VOXoBRSAa(currX);
                    }
                }
            }
        }
        this.f15277x6428a58a = false;
        for (int i = 0; i < this.f15285EcrQTnpuWeUz.size(); i++) {
            ItemInfo itemInfo = (ItemInfo) this.f15285EcrQTnpuWeUz.get(i);
            if (itemInfo.f15312ixm) {
                itemInfo.f15312ixm = false;
                z2 = true;
            }
        }
        if (z2) {
            if (z) {
                ViewCompat.m4928vIEcrQTnpuWeU(this, this.f15262LdHgwGPDj);
            } else {
                this.f15262LdHgwGPDj.run();
            }
        }
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final boolean m15399xm(float f, float f2) {
        if (f >= this.f15286YbLdHgwG || f2 <= 0.0f) {
            return f > ((float) (getWidth() - this.f15286YbLdHgwG)) && f2 < 0.0f;
        }
        return true;
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public void m15400qkFVOXoBRSAaY() {
        int iM15357oBRSAaY = this.f15291LdHgwGPDjtfZsNJM.m15357oBRSAaY();
        this.f15306hKqkFVOX = iM15357oBRSAaY;
        boolean z = this.f15285EcrQTnpuWeUz.size() < (this.f15293ixm * 2) + 1 && this.f15285EcrQTnpuWeUz.size() < iM15357oBRSAaY;
        int iMax = this.f15300jtfZsNJMlC;
        int i = 0;
        boolean z2 = false;
        while (i < this.f15285EcrQTnpuWeUz.size()) {
            ItemInfo itemInfo = (ItemInfo) this.f15285EcrQTnpuWeUz.get(i);
            int iM15353jtfZsNJMlC = this.f15291LdHgwGPDjtfZsNJM.m15353jtfZsNJMlC(itemInfo.f15313zyhKqkFVOX);
            if (iM15353jtfZsNJMlC != -1) {
                if (iM15353jtfZsNJMlC == -2) {
                    this.f15285EcrQTnpuWeUz.remove(i);
                    i--;
                    if (!z2) {
                        this.f15291LdHgwGPDjtfZsNJM.mo6852DjtfZsNJMl(this);
                        z2 = true;
                    }
                    this.f15291LdHgwGPDjtfZsNJM.mo6847EcrQTnpuWeUzy(this, itemInfo.f15310EcrQTnpuWeUzy, itemInfo.f15313zyhKqkFVOX);
                    int i2 = this.f15300jtfZsNJMlC;
                    if (i2 == itemInfo.f15310EcrQTnpuWeUzy) {
                        iMax = Math.max(0, Math.min(i2, iM15357oBRSAaY - 1));
                    }
                } else {
                    int i3 = itemInfo.f15310EcrQTnpuWeUzy;
                    if (i3 != iM15353jtfZsNJMlC) {
                        if (i3 == this.f15300jtfZsNJMlC) {
                            iMax = iM15353jtfZsNJMlC;
                        }
                        itemInfo.f15310EcrQTnpuWeUzy = iM15353jtfZsNJMlC;
                    }
                }
                z = true;
            }
            i++;
        }
        if (z2) {
            this.f15291LdHgwGPDjtfZsNJM.mo6848RSAaYb(this);
        }
        Collections.sort(this.f15285EcrQTnpuWeUz, f15248puWeUzyh);
        if (z) {
            int childCount = getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                LayoutParams layoutParams = (LayoutParams) getChildAt(i4).getLayoutParams();
                if (!layoutParams.f15318zyhKqkFVOX) {
                    layoutParams.f15317ixm = 0.0f;
                }
            }
            m15384OXoBRSAa(iMax, false, true);
            requestLayout();
        }
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public ItemInfo m15401OXoBRSAaYbL(View view) {
        for (int i = 0; i < this.f15285EcrQTnpuWeUz.size(); i++) {
            ItemInfo itemInfo = (ItemInfo) this.f15285EcrQTnpuWeUz.get(i);
            if (this.f15291LdHgwGPDjtfZsNJM.mo6854YbLdHgwGPDjtfZsN(view, itemInfo.f15313zyhKqkFVOX)) {
                return itemInfo;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public ItemInfo m15402zyhKqkFVOX(View view) {
        while (true) {
            Object parent = view.getParent();
            if (parent == this) {
                return m15401OXoBRSAaYbL(view);
            }
            if (parent == null || !(parent instanceof View)) {
                return null;
            }
            view = (View) parent;
        }
    }

    /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
    public boolean m15403oBRSAaY(View view, boolean z, int i, int i2, int i3) {
        int i4;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i5 = i2 + scrollX;
                if (i5 >= childAt.getLeft() && i5 < childAt.getRight() && (i4 = i3 + scrollY) >= childAt.getTop() && i4 < childAt.getBottom() && m15403oBRSAaY(childAt, true, i, i5 - childAt.getLeft(), i4 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z && view.canScrollHorizontally(-i);
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public final void m15404VOXoBRSAaYb() {
        if (this.f15252yhKqkFVOX != 0) {
            ArrayList arrayList = this.f15297bLdHgwGPDjtfZs;
            if (arrayList == null) {
                this.f15297bLdHgwGPDjtfZs = new ArrayList();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                this.f15297bLdHgwGPDjtfZs.add(getChildAt(i));
            }
            Collections.sort(this.f15297bLdHgwGPDjtfZs, f15249hKqkFVO);
        }
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00cc A[PHI: r7 r10 r15
  0x00cc: PHI (r7v6 int) = (r7v5 int), (r7v4 int), (r7v9 int) binds: [B:64:0x00f0, B:61:0x00da, B:53:0x00c1] A[DONT_GENERATE, DONT_INLINE]
  0x00cc: PHI (r10v9 int) = (r10v1 int), (r10v8 int), (r10v12 int) binds: [B:64:0x00f0, B:61:0x00da, B:53:0x00c1] A[DONT_GENERATE, DONT_INLINE]
  0x00cc: PHI (r15v7 float) = (r15v5 float), (r15v6 float), (r15v4 float) binds: [B:64:0x00f0, B:61:0x00da, B:53:0x00c1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public void m15405jtfZsNJMlC(int i) {
        ItemInfo itemInfoM15388ixm;
        String hexString;
        ItemInfo itemInfoM15393zyhKqkFVOX;
        ItemInfo itemInfoM15401OXoBRSAaYbL;
        ItemInfo itemInfo;
        int i2 = this.f15300jtfZsNJMlC;
        if (i2 != i) {
            itemInfoM15388ixm = m15388ixm(i2);
            this.f15300jtfZsNJMlC = i;
        } else {
            itemInfoM15388ixm = null;
        }
        if (this.f15291LdHgwGPDjtfZsNJM == null) {
            m15404VOXoBRSAaYb();
            return;
        }
        if (this.f15277x6428a58a) {
            m15404VOXoBRSAaYb();
            return;
        }
        if (getWindowToken() == null) {
            return;
        }
        this.f15291LdHgwGPDjtfZsNJM.mo6852DjtfZsNJMl(this);
        int i3 = this.f15293ixm;
        int iMax = Math.max(0, this.f15300jtfZsNJMlC - i3);
        int iM15357oBRSAaY = this.f15291LdHgwGPDjtfZsNJM.m15357oBRSAaY();
        int iMin = Math.min(iM15357oBRSAaY - 1, this.f15300jtfZsNJMlC + i3);
        if (iM15357oBRSAaY != this.f15306hKqkFVOX) {
            try {
                hexString = getResources().getResourceName(getId());
            } catch (Resources.NotFoundException unused) {
                hexString = Integer.toHexString(getId());
            }
            throw new IllegalStateException("The application's PagerAdapter changed the adapter's contents without calling PagerAdapter#notifyDataSetChanged! Expected adapter item count: " + this.f15306hKqkFVOX + ", found: " + iM15357oBRSAaY + " Pager id: " + hexString + " Pager class: " + getClass() + " Problematic adapter: " + this.f15291LdHgwGPDjtfZsNJM.getClass());
        }
        int i4 = 0;
        while (true) {
            if (i4 < this.f15285EcrQTnpuWeUz.size()) {
                itemInfoM15393zyhKqkFVOX = (ItemInfo) this.f15285EcrQTnpuWeUz.get(i4);
                int i5 = itemInfoM15393zyhKqkFVOX.f15310EcrQTnpuWeUzy;
                int i6 = this.f15300jtfZsNJMlC;
                if (i5 >= i6) {
                    if (i5 != i6) {
                        break;
                    } else {
                        break;
                    }
                }
                i4++;
            }
            itemInfoM15393zyhKqkFVOX = null;
            break;
        }
        if (itemInfoM15393zyhKqkFVOX == null && iM15357oBRSAaY > 0) {
            itemInfoM15393zyhKqkFVOX = m15393zyhKqkFVOX(this.f15300jtfZsNJMlC, i4);
        }
        if (itemInfoM15393zyhKqkFVOX != null) {
            int i7 = i4 - 1;
            ItemInfo itemInfo2 = i7 >= 0 ? (ItemInfo) this.f15285EcrQTnpuWeUz.get(i7) : null;
            int clientWidth = getClientWidth();
            float paddingLeft = clientWidth <= 0 ? 0.0f : (2.0f - itemInfoM15393zyhKqkFVOX.f15311RSAaYb) + (getPaddingLeft() / clientWidth);
            float f = 0.0f;
            for (int i8 = this.f15300jtfZsNJMlC - 1; i8 >= 0; i8--) {
                if (f < paddingLeft || i8 >= iMax) {
                    if (itemInfo2 == null || i8 != itemInfo2.f15310EcrQTnpuWeUzy) {
                        f += m15393zyhKqkFVOX(i8, i7 + 1).f15311RSAaYb;
                        i4++;
                        if (i7 >= 0) {
                            itemInfo = (ItemInfo) this.f15285EcrQTnpuWeUz.get(i7);
                        } else {
                            itemInfo = null;
                        }
                    } else {
                        f += itemInfo2.f15311RSAaYb;
                        i7--;
                        if (i7 >= 0) {
                            itemInfo = (ItemInfo) this.f15285EcrQTnpuWeUz.get(i7);
                        } else {
                            itemInfo = null;
                        }
                    }
                    itemInfo2 = itemInfo;
                } else {
                    if (itemInfo2 == null) {
                        break;
                    }
                    if (i8 == itemInfo2.f15310EcrQTnpuWeUzy && !itemInfo2.f15312ixm) {
                        this.f15285EcrQTnpuWeUz.remove(i7);
                        this.f15291LdHgwGPDjtfZsNJM.mo6847EcrQTnpuWeUzy(this, i8, itemInfo2.f15313zyhKqkFVOX);
                        i7--;
                        i4--;
                        if (i7 >= 0) {
                            itemInfo = (ItemInfo) this.f15285EcrQTnpuWeUz.get(i7);
                        } else {
                            itemInfo = null;
                        }
                        itemInfo2 = itemInfo;
                    }
                }
            }
            float f2 = itemInfoM15393zyhKqkFVOX.f15311RSAaYb;
            int i9 = i4 + 1;
            if (f2 < 2.0f) {
                ItemInfo itemInfo3 = i9 < this.f15285EcrQTnpuWeUz.size() ? (ItemInfo) this.f15285EcrQTnpuWeUz.get(i9) : null;
                float paddingRight = clientWidth <= 0 ? 0.0f : (getPaddingRight() / clientWidth) + 2.0f;
                int i10 = this.f15300jtfZsNJMlC;
                while (true) {
                    i10++;
                    if (i10 >= iM15357oBRSAaY) {
                        break;
                    }
                    if (f2 >= paddingRight && i10 > iMin) {
                        if (itemInfo3 == null) {
                            break;
                        }
                        if (i10 == itemInfo3.f15310EcrQTnpuWeUzy && !itemInfo3.f15312ixm) {
                            this.f15285EcrQTnpuWeUz.remove(i9);
                            this.f15291LdHgwGPDjtfZsNJM.mo6847EcrQTnpuWeUzy(this, i10, itemInfo3.f15313zyhKqkFVOX);
                            if (i9 < this.f15285EcrQTnpuWeUz.size()) {
                                itemInfo3 = (ItemInfo) this.f15285EcrQTnpuWeUz.get(i9);
                            }
                        }
                    } else if (itemInfo3 == null || i10 != itemInfo3.f15310EcrQTnpuWeUzy) {
                        ItemInfo itemInfoM15393zyhKqkFVOX2 = m15393zyhKqkFVOX(i10, i9);
                        i9++;
                        f2 += itemInfoM15393zyhKqkFVOX2.f15311RSAaYb;
                        itemInfo3 = i9 < this.f15285EcrQTnpuWeUz.size() ? (ItemInfo) this.f15285EcrQTnpuWeUz.get(i9) : null;
                    } else {
                        f2 += itemInfo3.f15311RSAaYb;
                        i9++;
                        if (i9 < this.f15285EcrQTnpuWeUz.size()) {
                            itemInfo3 = (ItemInfo) this.f15285EcrQTnpuWeUz.get(i9);
                        }
                    }
                }
            }
            m15369RSAaYb(itemInfoM15393zyhKqkFVOX, i4, itemInfoM15388ixm);
            this.f15291LdHgwGPDjtfZsNJM.mo6850EcrQTnpuWeU(this, this.f15300jtfZsNJMlC, itemInfoM15393zyhKqkFVOX.f15313zyhKqkFVOX);
        }
        this.f15291LdHgwGPDjtfZsNJM.mo6848RSAaYb(this);
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            layoutParams.f15319jtfZsNJMlC = i11;
            if (!layoutParams.f15318zyhKqkFVOX && layoutParams.f15317ixm == 0.0f && (itemInfoM15401OXoBRSAaYbL = m15401OXoBRSAaYbL(childAt)) != null) {
                layoutParams.f15317ixm = itemInfoM15401OXoBRSAaYbL.f15311RSAaYb;
                layoutParams.f15320oBRSAaY = itemInfoM15401OXoBRSAaYbL.f15310EcrQTnpuWeUzy;
            }
        }
        m15404VOXoBRSAaYb();
        if (hasFocus()) {
            View viewFindFocus = findFocus();
            ItemInfo itemInfoM15402zyhKqkFVOX = viewFindFocus != null ? m15402zyhKqkFVOX(viewFindFocus) : null;
            if (itemInfoM15402zyhKqkFVOX == null || itemInfoM15402zyhKqkFVOX.f15310EcrQTnpuWeUzy != this.f15300jtfZsNJMlC) {
                for (int i12 = 0; i12 < getChildCount(); i12++) {
                    View childAt2 = getChildAt(i12);
                    ItemInfo itemInfoM15401OXoBRSAaYbL2 = m15401OXoBRSAaYbL(childAt2);
                    if (itemInfoM15401OXoBRSAaYbL2 != null && itemInfoM15401OXoBRSAaYbL2.f15310EcrQTnpuWeUzy == this.f15300jtfZsNJMlC && childAt2.requestFocus(2)) {
                        return;
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public boolean m15406hKqkFVOX() {
        int i = this.f15300jtfZsNJMlC;
        if (i <= 0) {
            return false;
        }
        m15380eUzyhK(i - 1, true);
        return true;
    }

    public static class LayoutParams extends ViewGroup.LayoutParams {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f15315EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public boolean f15316RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public float f15317ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public boolean f15318zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public int f15319jtfZsNJMlC;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f15320oBRSAaY;

        public LayoutParams() {
            super(-1, -1);
            this.f15317ixm = 0.0f;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f15317ixm = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ViewPager.f15250Cixm);
            this.f15315EcrQTnpuWeUzy = typedArrayObtainStyledAttributes.getInteger(0, 48);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public void setPageMarginDrawable(int i) {
        setPageMarginDrawable(ContextCompat.m4036oBRSAaY(getContext(), i));
    }
}
