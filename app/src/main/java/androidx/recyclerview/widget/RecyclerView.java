package androidx.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Observable;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.core.os.TraceCompat;
import androidx.core.util.Preconditions;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.NestedScrollingChild2;
import androidx.core.view.NestedScrollingChild3;
import androidx.core.view.NestedScrollingChildHelper;
import androidx.core.view.ScrollingView;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewConfigurationCompat;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.widget.EdgeEffectCompat;
import androidx.customview.view.AbsSavedState;
import androidx.emoji2.fD.IlwauBJaofeFM;
import androidx.media3.extractor.flv.ME.GTuSOo;
import com.applovin.shadow.okio.Segment;
import com.applovin.shadow.okio.internal.Buffer;
import com.dev47apps.obsdroidcam.BRSAaYbLdHgw;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements ScrollingView, NestedScrollingChild2, NestedScrollingChild3 {

    /* JADX INFO: renamed from: ḜB㤟í㥜üᬲÎᓲÔ㽮ý㻗RᨌSἳA㥆Ñ㘷a㳓êᶇãᒧæ㮮YᲕÐᳺbធÓᡉL㶎dᶐHᡩì㟳gᦡwᠣáチG㸄P㡵D㕨jㆥÇᏡt㱢â㹴Ûᐢf㦖Á, reason: contains not printable characters */
    public static final Class[] f14227xad4fce11;

    /* JADX INFO: renamed from: ỏÑ㛬aㆫê㸫ãᰀæᨾY㶩ÐᒮbᕢÓ㧽Lᗄd㺣Hᒑì㨧gᡧw㪡á㧿G㔵PἰD㲭jỔÇᣭt㘍â㝾ÛḞfẸÁអàጿZ㥂èᅲÙ㴵s㳫N㝕J, reason: contains not printable characters */
    public static final Interpolator f14228xb182ba07;

    /* JADX INFO: renamed from: တá㩭GᇹPᓶD㫵j㚝Ç㦭t㶵âỏÛ㛬fㆫÁ㸫àᰀZᨾè㶩ÙᒮsᕢN㧽JᗄÀ㺣ðᒑM㨧éᡧú㪡l㧿þ, reason: contains not printable characters */
    public final ViewInfoStore.ProcessCallback f14233GPDjtfZsNJMl;

    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public final AccessibilityManager f14234vIEcrQTnpuWeU;

    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ, reason: contains not printable characters */
    public float f14235yhKqkFVOX;

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public EdgeEffect f14236RSAaYbLdHg;

    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters */
    public final int f14237yhKqkFVOXoB;

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public ItemAnimator f14238hKqkFVOXoB;

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public int f14239fZsNJMlCixm;

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public final Runnable f14240lCixm;

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public EdgeEffect f14241EcrQTnpuW;

    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public List f14242;

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public int f14243x30d4d93a;

    /* JADX INFO: renamed from: ᒕlጋþ㵾ùቦòᗅÿㆼCᗫµⵯñᾰåゾiᖋxㄥm㸛Ë㕮ëᮝ㫲ᲈ㨂ᏽ㒌, reason: contains not printable characters */
    public final int[] f14244lCixm;

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public final ArrayList f14245xb13f1487;

    /* JADX INFO: renamed from: ᖊÓ㝰L㓻d㥻HᱞìᵢgᥥwᎽáᢵGⴹPằDㄘjᢌÇ, reason: contains not printable characters */
    public final ViewFlinger f14246LdHgwGPDj;

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public EdgeEffectFactory f14247Cixm;

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public final ArrayList f14248OXoBRS;

    /* JADX INFO: renamed from: ᙇÍᪧk㸺FḡVᆁç㸾OⱮÕ㥦ØᴡX㳭ÞᨷöဉÒ㢫äᮼoᆓBᚇíឞü㝈ÎኄÔ, reason: contains not printable characters */
    public final int[] f14249kFVOXoB;

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public VelocityTracker f14250AaYbLdH;

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public boolean f14251zyhKq;

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public final Rect f14252EcrQTnpuWeU;

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public SavedState f14253VOXoBRSAa;

    /* JADX INFO: renamed from: ᛦâ㿾Û㼤fᶵÁ㯞àᘎZᗛèἢÙヤs㛌N㩴J㠫Àṫð㟓M㛡éᚡúίlᎁþ㷝ùဩòḂÿ㶟C㕵µゎñ㘻åᕗiῙx, reason: contains not printable characters */
    public OnScrollListener f14254fZsNJMlCix;

    /* JADX INFO: renamed from: ᜡJ㷋À㹲ðᆕMᛸé㹛ú㾓l㗕þᦸùቫò㖪ÿ㗽Cᅽµ, reason: contains not printable characters */
    public boolean f14255JMlC;

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public boolean f14256LdHgwGPDjtfZ;

    /* JADX INFO: renamed from: ᠵÌ㯅p㿌u㴊W㠌õᓉeᗚUᕛÈᴠÉ㟎Ú㬚z㔿ûᇒyᏑÅឰÃᨧÄᨀï㑹Ýᤙh, reason: contains not printable characters */
    public final State f14257puWeUzyh;

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public AdapterHelper f14258RSAaY;

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public Adapter f14259XoBRSAaYbLdHgw;

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public boolean f14260zyhKqkFVO;

    /* JADX INFO: renamed from: ᣵtㄨâ㡄Û㼞f㡟Á㹈à㥤ZァèᅛÙ㵉sᒝNᵩJ㺫À, reason: contains not printable characters */
    public ChildDrawingOrderCallback f14261tfZsNJ;

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public EdgeEffect f14262kFVOXoBRSAaY;

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public LayoutManager f14263eUzyhK;

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public int f14264SAaYbLdH;

    /* JADX INFO: renamed from: ᵋøᢴT㲚nሕÌኧp㫢u㧲W㔔õ㬝e㰋UⱙÈ㫇ÉᕃÚℌz㸰û㻺yぴÅᾌÃⰭÄᭋï㵩ÝⱎhↇôᴚK, reason: contains not printable characters */
    public final int[] f14265TnpuWeUzyhK;

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final Rect f14266ZsNJMlCixm;

    /* JADX INFO: renamed from: ḅhታô㓺K㖶Ï㜬Â㞆qΊÍ㥷kⲂFㆿVᮖç㭷O㙲Õ㩑Ø, reason: contains not printable characters */
    public List f14267hKqkFVO;

    /* JADX INFO: renamed from: ḙØ㴮X㣙Þኦö㔢Ò㭲äᅕoᑬBᘼíድü㮽ÎዑÔⴟý㯴RᴛS㘬AㄽÑ㬆aⴧêᯎã㪃æ㑂YᄵÐㄟbፘÓ㪜L㜚dⰗH, reason: contains not printable characters */
    public Runnable f14268XoBRSAaYbLdH;

    /* JADX INFO: renamed from: ṢÉឥÚᖈz㷄ûዔyᥝÅ㐅Ã㾹Äⴻï㰈Ýრhᐅô㬘KᥧÏẕÂ㶣qኒÍ, reason: contains not printable characters */
    public ItemAnimator.ItemAnimatorListener f14269zyhKq;

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public int f14270x6428a58a;

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public RecyclerListener f14271OXoBRSAa;

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public boolean f14272YbLdHgwGPDjtfZsN;

    /* JADX INFO: renamed from: ῳíῠüᆈÎⷜÔ㩕ýᝐRṏSឦA㿁Ñ㲖a㕖êᦊã〩æ㱵Y㳑Ð㢴bᇂÓᔾLᕨd㾴H㲩ì㨐g㳴wẃáეG㧓PᵆD㷮j㬧Ç㞲t㱦â, reason: contains not printable characters */
    public int f14273RSAaYbLdHgwGPDjt;

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public boolean f14274Cixm;

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public OnFlingListener f14275HgwGPDjtf;

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public boolean f14276sNJMlCixm;

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public final RectF f14277Cixm;

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public int f14278xm;

    /* JADX INFO: renamed from: ⱯÂᑀqኑÍ㢸k㬮FᒱVㄈçሾO㫖Õ㵲Ø㕍XᱎÞ㟾öᑱÒ㳢äᵨo㰡B㦪íᠳü㫐Î㑴ÔᶟýℱR㬔SᱹA㴰Ñኃa㸬êォã㙕æ㒇YቼÐ, reason: contains not printable characters */
    public boolean f14279qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public final Recycler f14280EcrQTnpuWeUz;

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public boolean f14281YbLdHgwG;

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public int f14282qkFVOXoB;

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public final List f14283YbLdHgw;

    /* JADX INFO: renamed from: ヹÆ㪦ªᾲºᄠEᤎcṹrⴲî㢟QㆈøⰰT㥧nᮗÌ〴p㮱uᔖWḙõ㴮e㣙UኦÈ㔢É㭲ÚᅕzᑬûᘼyድÅ㮽ÃዑÄⴟï㯴Ýᴛh㘬ôㄽK, reason: contains not printable characters */
    public boolean f14284EcrQTnpuWeUzyhK;

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public int f14285zyhK;

    /* JADX INFO: renamed from: 㕠ºửE㜛c㞬rᵹî㗧QヷøᮚT㚴nᎭÌ㥟pῲuῢW㨖õ㚙e㮋U㫾È㛠ÉᅤÚㄷz㶮û㷐y㠩Å㨇Ã㩷Ä, reason: contains not printable characters */
    public final int[] f14286EcrQTnpuWeUzy;

    /* JADX INFO: renamed from: 㖏nㅋÌᆺpᮓu㦵WᗴõᚤeᐤU㜵ÈᥕÉᤕÚᖒz㰩ûᵅy㸤ÅᓱÃ, reason: contains not printable characters */
    public final List f14287npuWeUzy;

    /* JADX INFO: renamed from: 㗿ÏᯚÂᇞq㻢ÍὶkᱨF㩍V㞎çⱼO㴀Õ㗾ØᦏXᅀÞⵓöㅸÒ㬟äₙoቘBḸíᅉüከÎⴽÔ㣕ý㠠R㵆SሁAᖣÑᲱaᥢêᚗã㡋æⷓY, reason: contains not printable characters */
    public RecyclerViewAccessibilityDelegate f14288qkFVOXoBRSAaY;

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public int f14289sNJMlC;

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public ChildHelper f14290LdHgwGPDjtfZsNJM;

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public boolean f14291MlCixm;

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public boolean f14292ixm;

    /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ, reason: contains not printable characters */
    public GapWorker.LayoutPrefetchRegistryImpl f14293Cixm;

    /* JADX INFO: renamed from: 㢺ëᑧ㻪ጛểᴰⳤ㘺㿖ᮛᇯㆯ㣚ᑁⅲᩆ, reason: contains not printable characters */
    public int f14294;

    /* JADX INFO: renamed from: 㤲H㖉ì㜮gᳳwᥰáネGኔPፄDჂj㵸Çᖽt㟷âᔟÛⲠfᑲÁᅙà㹠Zみè㾎Ùᄃs㡪N㕄J㚖ÀけðⅤMᙵé㗯ú㫻l㡰þてùᖱòⳮÿ, reason: contains not printable characters */
    public GapWorker f14295HgwGPDjtfZsNJMl;

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public EdgeEffect f14296JMlC;

    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ, reason: contains not printable characters */
    public float f14297Cixm;

    /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s, reason: contains not printable characters */
    public boolean f14298bLdHgwGPDjtfZs;

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public OnItemTouchListener f14299VOXoBRSAaYb;

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public boolean f14300Cixm;

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final ViewInfoStore f14301jtfZsNJMlC;

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public boolean f14302Cixm;

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public int f14303tfZsNJMlCixm;

    /* JADX INFO: renamed from: 㸣Û㨜f㽢Á㧂àụZ㴆èᓌÙ㗉s㡷NᲸJ㓟À㣰ð㾷Mㅛé㦄ú㑊l㼰þᴼù, reason: contains not printable characters */
    public NestedScrollingChildHelper f14304fZsNJMl;

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public final int f14305oBRSAaYbLdHgwGPD;

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public int f14306oBRSAaYb;

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public int f14307jtfZsNJMl;

    /* JADX INFO: renamed from: 㼸ÐᴝbⱴÓᒽLㄲd㷁H㺳ìⱛgᰢwぷáᶽGᢦP㨴DⲆj㩸Ç㽬tᅥâ㐤Ûᒗf㥃ÁჾàᚸZⅆèᬈÙᦼs㩵N㫁J㕏À㟺ð㾢M㙙éⰿúჺlᙚþ, reason: contains not printable characters */
    public boolean f14308x9b5a29ab;

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public final RecyclerViewDataObserver f14309hKqkFVOX;

    /* JADX INFO: renamed from: ᆅèㇼÙ㦯sᦃNὉJ㢂À㗊ðቃM㸎éᘐúᇃlキþⅰù, reason: contains not printable characters */
    public static final int[] f14224sNJMl = {R.attr.nestedScrollingEnabled};

    /* JADX INFO: renamed from: ᣠNᗌJ㝯Àងð㮸MṨé㥚ú㠖lᔳþፕùᇏòᇇÿ㚄C, reason: contains not printable characters */
    public static final boolean f14226NJMlC = false;

    /* JADX INFO: renamed from: 㥁èỺÙⰂsⱊN㴾J㹆À㕾ð㖵M㾍é㗬úⱗlᖌþㄩù㲊òⱑÿ㐳Cᒶµ㸣ñ㨜å㽢i㧂xụm㴆Ëᓌë㗉㡷Ჸ㓟㣰㾷, reason: contains not printable characters */
    public static final boolean f14229sNJMlCixm = true;

    /* JADX INFO: renamed from: 㰋Dⱙj㫇Çᕃtℌâ㸰Û㻺fぴÁᾌàⰭZᭋè㵩ÙⱎsↇNᴚJ㲦Àᨉð, reason: contains not printable characters */
    public static final boolean f14231DjtfZsNJ = true;

    /* JADX INFO: renamed from: 㧮èㅎÙㄖsミNᐹJᏇÀㄎðắM㢜é㛄úაl㞼þ㮔ù㺜ò㘴ÿ㖅C㧚µ㹏ñ㶿å㘓i, reason: contains not printable characters */
    public static final boolean f14230sNJMlCi = true;

    /* JADX INFO: renamed from: 㺥O㟿ÕዥØㄣX㠬ÞⱉöⵜÒᯄäἊo㸙Bᣇíㇳü㤙ÎᶪÔᰅý㘛RᙦS㞠AᡢÑᚪaᜫêበã㪁æ㻿Y㿏ÐᏕb㻽ÓṛL㵇d㰳Hᄧì㚰g, reason: contains not printable characters */
    public static final boolean f14232OXoBRSAaYbLdHg = false;

    /* JADX INFO: renamed from: ዘúቋl㰮þₜùᐋòốÿ㤈C㧝µẺñ㐩åᯥiᏯx㚊m㓉ËᶆëᲰ㹨ᴜᯝ㸑㹚㦿ṙⷑᑠ㐇㳿たᔏⳭᅹ, reason: contains not printable characters */
    public static final boolean f14225lCixm = false;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$7, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass7 {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public static final /* synthetic */ int[] f14315zyhKqkFVOX;

        static {
            int[] iArr = new int[Adapter.StateRestorationPolicy.values().length];
            f14315zyhKqkFVOX = iArr;
            try {
                iArr[Adapter.StateRestorationPolicy.PREVENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14315zyhKqkFVOX[Adapter.StateRestorationPolicy.f14318EcrQTnpuWeUz.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static abstract class Adapter<VH extends ViewHolder> {
        private final AdapterDataObservable mObservable = new AdapterDataObservable();
        private boolean mHasStableIds = false;
        private StateRestorationPolicy mStateRestorationPolicy = StateRestorationPolicy.ALLOW;

        public enum StateRestorationPolicy {
            ALLOW,
            f14318EcrQTnpuWeUz,
            PREVENT
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void bindViewHolder(VH vh, int i) {
            boolean z = vh.mBindingAdapter == null;
            if (z) {
                vh.mPosition = i;
                if (hasStableIds()) {
                    vh.mItemId = getItemId(i);
                }
                vh.setFlags(1, 519);
                TraceCompat.m4590zyhKqkFVOX("RV OnBindView");
            }
            vh.mBindingAdapter = this;
            onBindViewHolder(vh, i, vh.getUnmodifiedPayloads());
            if (z) {
                vh.clearPayload();
                ViewGroup.LayoutParams layoutParams = vh.itemView.getLayoutParams();
                if (layoutParams instanceof LayoutParams) {
                    ((LayoutParams) layoutParams).f14357ixm = true;
                }
                TraceCompat.m4589EcrQTnpuWeUzy();
            }
        }

        public boolean canRestoreState() {
            int i = AnonymousClass7.f14315zyhKqkFVOX[this.mStateRestorationPolicy.ordinal()];
            return i != 1 && (i != 2 || getItemCount() > 0);
        }

        public final VH createViewHolder(ViewGroup viewGroup, int i) {
            try {
                TraceCompat.m4590zyhKqkFVOX("RV CreateView");
                VH vh = (VH) onCreateViewHolder(viewGroup, i);
                if (vh.itemView.getParent() != null) {
                    throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                }
                vh.mItemViewType = i;
                TraceCompat.m4589EcrQTnpuWeUzy();
                return vh;
            } catch (Throwable th) {
                TraceCompat.m4589EcrQTnpuWeUzy();
                throw th;
            }
        }

        public int findRelativeAdapterPositionIn(Adapter<? extends ViewHolder> adapter, ViewHolder viewHolder, int i) {
            if (adapter == this) {
                return i;
            }
            return -1;
        }

        public abstract int getItemCount();

        public long getItemId(int i) {
            return -1L;
        }

        public int getItemViewType(int i) {
            return 0;
        }

        public final StateRestorationPolicy getStateRestorationPolicy() {
            return this.mStateRestorationPolicy;
        }

        public final boolean hasObservers() {
            return this.mObservable.m14356zyhKqkFVOX();
        }

        public final boolean hasStableIds() {
            return this.mHasStableIds;
        }

        public final void notifyDataSetChanged() {
            this.mObservable.m14352EcrQTnpuWeUzy();
        }

        public final void notifyItemChanged(int i) {
            this.mObservable.m14353RSAaYb(i, 1);
        }

        public final void notifyItemInserted(int i) {
            this.mObservable.m14357jtfZsNJMlC(i, 1);
        }

        public final void notifyItemMoved(int i, int i2) {
            this.mObservable.m14354ixm(i, i2);
        }

        public final void notifyItemRangeChanged(int i, int i2) {
            this.mObservable.m14353RSAaYb(i, i2);
        }

        public final void notifyItemRangeInserted(int i, int i2) {
            this.mObservable.m14357jtfZsNJMlC(i, i2);
        }

        public final void notifyItemRangeRemoved(int i, int i2) {
            this.mObservable.m14358qkFVOXoBRSAaY(i, i2);
        }

        public final void notifyItemRemoved(int i) {
            this.mObservable.m14358qkFVOXoBRSAaY(i, 1);
        }

        public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        }

        public abstract void onBindViewHolder(ViewHolder viewHolder, int i);

        public void onBindViewHolder(VH vh, int i, List<Object> list) {
            onBindViewHolder(vh, i);
        }

        public abstract ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i);

        public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        }

        public boolean onFailedToRecycleView(ViewHolder viewHolder) {
            return false;
        }

        public void onViewAttachedToWindow(ViewHolder viewHolder) {
        }

        public void onViewDetachedFromWindow(ViewHolder viewHolder) {
        }

        public void onViewRecycled(ViewHolder viewHolder) {
        }

        public void registerAdapterDataObserver(AdapterDataObserver adapterDataObserver) {
            this.mObservable.registerObserver(adapterDataObserver);
        }

        public void setHasStableIds(boolean z) {
            if (hasObservers()) {
                throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
            }
            this.mHasStableIds = z;
        }

        public void setStateRestorationPolicy(StateRestorationPolicy stateRestorationPolicy) {
            this.mStateRestorationPolicy = stateRestorationPolicy;
            this.mObservable.m14355puWeUzyhK();
        }

        public void unregisterAdapterDataObserver(AdapterDataObserver adapterDataObserver) {
            this.mObservable.unregisterObserver(adapterDataObserver);
        }

        public final void notifyItemChanged(int i, Object obj) {
            this.mObservable.m14359oBRSAaY(i, 1, obj);
        }

        public final void notifyItemRangeChanged(int i, int i2, Object obj) {
            this.mObservable.m14359oBRSAaY(i, i2, obj);
        }
    }

    public static class AdapterDataObservable extends Observable<AdapterDataObserver> {
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void m14352EcrQTnpuWeUzy() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AdapterDataObserver) ((Observable) this).mObservers.get(size)).onChanged();
            }
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public void m14353RSAaYb(int i, int i2) {
            m14359oBRSAaY(i, i2, null);
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void m14354ixm(int i, int i2) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AdapterDataObserver) ((Observable) this).mObservers.get(size)).onItemRangeMoved(i, i2, 1);
            }
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public void m14355puWeUzyhK() {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AdapterDataObserver) ((Observable) this).mObservers.get(size)).onStateRestorationPolicyChanged();
            }
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public boolean m14356zyhKqkFVOX() {
            return !((Observable) this).mObservers.isEmpty();
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public void m14357jtfZsNJMlC(int i, int i2) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AdapterDataObserver) ((Observable) this).mObservers.get(size)).onItemRangeInserted(i, i2);
            }
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public void m14358qkFVOXoBRSAaY(int i, int i2) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AdapterDataObserver) ((Observable) this).mObservers.get(size)).onItemRangeRemoved(i, i2);
            }
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public void m14359oBRSAaY(int i, int i2, Object obj) {
            for (int size = ((Observable) this).mObservers.size() - 1; size >= 0; size--) {
                ((AdapterDataObserver) ((Observable) this).mObservers.get(size)).onItemRangeChanged(i, i2, obj);
            }
        }
    }

    public static abstract class AdapterDataObserver {
        public void onChanged() {
        }

        public void onItemRangeChanged(int i, int i2) {
        }

        public void onItemRangeInserted(int i, int i2) {
        }

        public void onItemRangeMoved(int i, int i2, int i3) {
        }

        public void onItemRangeRemoved(int i, int i2) {
        }

        public void onStateRestorationPolicyChanged() {
        }

        public void onItemRangeChanged(int i, int i2, Object obj) {
            onItemRangeChanged(i, i2);
        }
    }

    public interface ChildDrawingOrderCallback {
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        int mo14022zyhKqkFVOX(int i, int i2);
    }

    public static class EdgeEffectFactory {

        @Retention(RetentionPolicy.SOURCE)
        public @interface EdgeDirection {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public EdgeEffect m14360zyhKqkFVOX(RecyclerView recyclerView, int i) {
            return new EdgeEffect(recyclerView.getContext());
        }
    }

    public static abstract class ItemAnimator {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public ItemAnimatorListener f14323zyhKqkFVOX = null;

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public ArrayList f14320EcrQTnpuWeUzy = new ArrayList();

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public long f14322ixm = 120;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public long f14321RSAaYb = 120;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public long f14325oBRSAaY = 250;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public long f14324jtfZsNJMlC = 250;

        @Retention(RetentionPolicy.SOURCE)
        public @interface AdapterChanges {
        }

        public interface ItemAnimatorFinishedListener {
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            void m14379zyhKqkFVOX();
        }

        public interface ItemAnimatorListener {
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            void mo14380zyhKqkFVOX(ViewHolder viewHolder);
        }

        public static class ItemHolderInfo {

            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public int f14326EcrQTnpuWeUzy;

            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
            public int f14327RSAaYb;

            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
            public int f14328ixm;

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public int f14329zyhKqkFVOX;

            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public ItemHolderInfo m14381EcrQTnpuWeUzy(ViewHolder viewHolder, int i) {
                View view = viewHolder.itemView;
                this.f14329zyhKqkFVOX = view.getLeft();
                this.f14326EcrQTnpuWeUzy = view.getTop();
                this.f14328ixm = view.getRight();
                this.f14327RSAaYb = view.getBottom();
                return this;
            }

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public ItemHolderInfo m14382zyhKqkFVOX(ViewHolder viewHolder) {
                return m14381EcrQTnpuWeUzy(viewHolder, 0);
            }
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public static int m14361oBRSAaY(ViewHolder viewHolder) {
            int i = viewHolder.mFlags;
            int i2 = i & 14;
            if (viewHolder.isInvalid()) {
                return 4;
            }
            if ((i & 4) == 0) {
                int oldPosition = viewHolder.getOldPosition();
                int absoluteAdapterPosition = viewHolder.getAbsoluteAdapterPosition();
                if (oldPosition != -1 && absoluteAdapterPosition != -1 && oldPosition != absoluteAdapterPosition) {
                    return i2 | 2048;
                }
            }
            return i2;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public abstract boolean mo14362EcrQTnpuWeUzy(ViewHolder viewHolder, ViewHolder viewHolder2, ItemHolderInfo itemHolderInfo, ItemHolderInfo itemHolderInfo2);

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public long m14363DjtfZs() {
            return this.f14322ixm;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public abstract boolean mo14364RSAaYb(ViewHolder viewHolder, ItemHolderInfo itemHolderInfo, ItemHolderInfo itemHolderInfo2);

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
        public abstract void mo13853fZsNJMl(ViewHolder viewHolder);

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ */
        public abstract boolean mo13854EcrQTnpuWeU();

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public final void m14365lCixm() {
            int size = this.f14320EcrQTnpuWeUzy.size();
            for (int i = 0; i < size; i++) {
                ((ItemAnimatorFinishedListener) this.f14320EcrQTnpuWeUzy.get(i)).m14379zyhKqkFVOX();
            }
            this.f14320EcrQTnpuWeUzy.clear();
        }

        /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
        public ItemHolderInfo m14366lCixm(State state, ViewHolder viewHolder, int i, List list) {
            return m14377OXoBRSAaYbL().m14382zyhKqkFVOX(viewHolder);
        }

        /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
        public void m14367sNJMlCixm(ItemAnimatorListener itemAnimatorListener) {
            this.f14323zyhKqkFVOX = itemAnimatorListener;
        }

        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
        public void m14368DjtfZsNJMl(ViewHolder viewHolder) {
        }

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public long m14369RSAaYbLdHgwGP() {
            return this.f14321RSAaYb;
        }

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public long m14370qkFVOXoB() {
            return this.f14324jtfZsNJMlC;
        }

        /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
        public ItemHolderInfo m14371ixm(State state, ViewHolder viewHolder) {
            return m14377OXoBRSAaYbL().m14382zyhKqkFVOX(viewHolder);
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public abstract boolean mo14372ixm(ViewHolder viewHolder, ItemHolderInfo itemHolderInfo, ItemHolderInfo itemHolderInfo2);

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public final void m14373puWeUzyhK(ViewHolder viewHolder) {
            m14368DjtfZsNJMl(viewHolder);
            ItemAnimatorListener itemAnimatorListener = this.f14323zyhKqkFVOX;
            if (itemAnimatorListener != null) {
                itemAnimatorListener.mo14380zyhKqkFVOX(viewHolder);
            }
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public abstract boolean mo14374zyhKqkFVOX(ViewHolder viewHolder, ItemHolderInfo itemHolderInfo, ItemHolderInfo itemHolderInfo2);

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
        public abstract void mo13862YbLdHgwGPDjtfZsN();

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public long m14375zyhKq() {
            return this.f14325oBRSAaY;
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public boolean mo14376jtfZsNJMlC(ViewHolder viewHolder) {
            return true;
        }

        /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖 */
        public abstract void mo13865xm();

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        public boolean mo13866qkFVOXoBRSAaY(ViewHolder viewHolder, List list) {
            return mo14376jtfZsNJMlC(viewHolder);
        }

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public ItemHolderInfo m14377OXoBRSAaYbL() {
            return new ItemHolderInfo();
        }

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public final boolean m14378zyhKqkFVOX(ItemAnimatorFinishedListener itemAnimatorFinishedListener) {
            boolean zMo13854EcrQTnpuWeU = mo13854EcrQTnpuWeU();
            if (itemAnimatorFinishedListener != null) {
                if (!zMo13854EcrQTnpuWeU) {
                    itemAnimatorFinishedListener.m14379zyhKqkFVOX();
                    return zMo13854EcrQTnpuWeU;
                }
                this.f14320EcrQTnpuWeUzy.add(itemAnimatorFinishedListener);
            }
            return zMo13854EcrQTnpuWeU;
        }
    }

    public class ItemAnimatorRestoreListener implements ItemAnimator.ItemAnimatorListener {
        public ItemAnimatorRestoreListener() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator.ItemAnimatorListener
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo14380zyhKqkFVOX(ViewHolder viewHolder) {
            viewHolder.setIsRecyclable(true);
            if (viewHolder.mShadowedHolder != null && viewHolder.mShadowingHolder == null) {
                viewHolder.mShadowedHolder = null;
            }
            viewHolder.mShadowingHolder = null;
            if (viewHolder.shouldBeKeptAsChild() || RecyclerView.this.m14233sNJMl(viewHolder.itemView) || !viewHolder.isTmpDetached()) {
                return;
            }
            RecyclerView.this.removeDetachedView(viewHolder.itemView, false);
        }
    }

    public static abstract class ItemDecoration {
        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public void m14383fZsNJMl(Canvas canvas, RecyclerView recyclerView) {
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
        public void mo13898lCixm(Canvas canvas, RecyclerView recyclerView, State state) {
            m14384puWeUzyhK(canvas, recyclerView);
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public void m14384puWeUzyhK(Canvas canvas, RecyclerView recyclerView) {
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
        public void mo13915YbLdHgwGPDjtfZsN(Canvas canvas, RecyclerView recyclerView, State state) {
            m14383fZsNJMl(canvas, recyclerView);
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public void m14385jtfZsNJMlC(Rect rect, int i, RecyclerView recyclerView) {
            rect.set(0, 0, 0, 0);
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
        public void mo13900qkFVOXoBRSAaY(Rect rect, View view, RecyclerView recyclerView, State state) {
            m14385jtfZsNJMlC(rect, ((LayoutParams) view.getLayoutParams()).m14496zyhKqkFVOX(), recyclerView);
        }
    }

    public static abstract class LayoutManager {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public RecyclerView f14331EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public boolean f14332DjtfZs;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final ViewBoundsCheck.Callback f14333RSAaYb;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public boolean f14334fZsNJMl;

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public int f14335EcrQTnpuWeU;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public boolean f14336lCixm;

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public int f14337RSAaYbLdHgwGP;

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public int f14338qkFVOXoB;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final ViewBoundsCheck.Callback f14339ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public boolean f14340puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public ChildHelper f14341zyhKqkFVOX;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public boolean f14342YbLdHgwGPDjtfZsN;

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public boolean f14343zyhKq;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public ViewBoundsCheck f14344jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public SmoothScroller f14345qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public int f14346OXoBRSAaYbL;

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public int f14347zyhKqkFVOX;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public ViewBoundsCheck f14348oBRSAaY;

        public interface LayoutPrefetchRegistry {
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            void mo13940zyhKqkFVOX(int i, int i2);
        }

        public static class Properties {

            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public int f14351EcrQTnpuWeUzy;

            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
            public boolean f14352RSAaYb;

            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
            public boolean f14353ixm;

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public int f14354zyhKqkFVOX;
        }

        public LayoutManager() {
            ViewBoundsCheck.Callback callback = new ViewBoundsCheck.Callback() { // from class: androidx.recyclerview.widget.RecyclerView.LayoutManager.1
                @Override // androidx.recyclerview.widget.ViewBoundsCheck.Callback
                /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
                public int mo14488EcrQTnpuWeUzy(View view) {
                    return LayoutManager.this.m14476Cixm(view) - ((ViewGroup.MarginLayoutParams) ((LayoutParams) view.getLayoutParams())).leftMargin;
                }

                @Override // androidx.recyclerview.widget.ViewBoundsCheck.Callback
                /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
                public int mo14489RSAaYb() {
                    return LayoutManager.this.m14457sNJMlC() - LayoutManager.this.m14400EcrQTnpuW();
                }

                @Override // androidx.recyclerview.widget.ViewBoundsCheck.Callback
                /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
                public int mo14490ixm() {
                    return LayoutManager.this.m14469JMlC();
                }

                @Override // androidx.recyclerview.widget.ViewBoundsCheck.Callback
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
                public View mo14491zyhKqkFVOX(int i) {
                    return LayoutManager.this.m14405xb13f1487(i);
                }

                @Override // androidx.recyclerview.widget.ViewBoundsCheck.Callback
                /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
                public int mo14492oBRSAaY(View view) {
                    return LayoutManager.this.m14448YbLdHgwG(view) + ((ViewGroup.MarginLayoutParams) ((LayoutParams) view.getLayoutParams())).rightMargin;
                }
            };
            this.f14339ixm = callback;
            ViewBoundsCheck.Callback callback2 = new ViewBoundsCheck.Callback() { // from class: androidx.recyclerview.widget.RecyclerView.LayoutManager.2
                @Override // androidx.recyclerview.widget.ViewBoundsCheck.Callback
                /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
                public int mo14488EcrQTnpuWeUzy(View view) {
                    return LayoutManager.this.m14390vIEcrQTnpuWeU(view) - ((ViewGroup.MarginLayoutParams) ((LayoutParams) view.getLayoutParams())).topMargin;
                }

                @Override // androidx.recyclerview.widget.ViewBoundsCheck.Callback
                /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
                public int mo14489RSAaYb() {
                    return LayoutManager.this.m14442Cixm() - LayoutManager.this.m14425kFVOXoBRSAaY();
                }

                @Override // androidx.recyclerview.widget.ViewBoundsCheck.Callback
                /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
                public int mo14490ixm() {
                    return LayoutManager.this.m14397hKqkFVOXoB();
                }

                @Override // androidx.recyclerview.widget.ViewBoundsCheck.Callback
                /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
                public View mo14491zyhKqkFVOX(int i) {
                    return LayoutManager.this.m14405xb13f1487(i);
                }

                @Override // androidx.recyclerview.widget.ViewBoundsCheck.Callback
                /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
                public int mo14492oBRSAaY(View view) {
                    return LayoutManager.this.m14437x6428a58a(view) + ((ViewGroup.MarginLayoutParams) ((LayoutParams) view.getLayoutParams())).bottomMargin;
                }
            };
            this.f14333RSAaYb = callback2;
            this.f14348oBRSAaY = new ViewBoundsCheck(callback);
            this.f14344jtfZsNJMlC = new ViewBoundsCheck(callback2);
            this.f14340puWeUzyhK = false;
            this.f14336lCixm = false;
            this.f14334fZsNJMl = false;
            this.f14342YbLdHgwGPDjtfZsN = true;
            this.f14332DjtfZs = true;
        }

        /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
        public static Properties m14386x30d4d93a(Context context, AttributeSet attributeSet, int i, int i2) {
            Properties properties = new Properties();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, androidx.recyclerview.R.styleable.RecyclerView, i, i2);
            properties.f14354zyhKqkFVOX = typedArrayObtainStyledAttributes.getInt(androidx.recyclerview.R.styleable.RecyclerView_android_orientation, 1);
            properties.f14351EcrQTnpuWeUzy = typedArrayObtainStyledAttributes.getInt(androidx.recyclerview.R.styleable.RecyclerView_spanCount, 1);
            properties.f14353ixm = typedArrayObtainStyledAttributes.getBoolean(androidx.recyclerview.R.styleable.RecyclerView_reverseLayout, false);
            properties.f14352RSAaYb = typedArrayObtainStyledAttributes.getBoolean(androidx.recyclerview.R.styleable.RecyclerView_stackFromEnd, false);
            typedArrayObtainStyledAttributes.recycle();
            return properties;
        }

        /* JADX WARN: Code duplicated, block: B:10:0x001a  */
        /* JADX WARN: Code duplicated, block: B:14:0x0022  */
        /* JADX WARN: Code duplicated, block: B:5:0x0010  */
        /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
        public static int m14387sNJMlCixm(int i, int i2, int i3, int i4, boolean z) {
            int iMax = Math.max(0, i - i3);
            if (z) {
                if (i4 >= 0) {
                    i2 = 1073741824;
                } else if (i4 != -1 || (i2 != Integer.MIN_VALUE && (i2 == 0 || i2 != 1073741824))) {
                    i2 = 0;
                    i4 = 0;
                } else {
                    i4 = iMax;
                }
            } else if (i4 >= 0) {
                i2 = 1073741824;
            } else if (i4 == -1) {
                i4 = iMax;
            } else if (i4 != -2) {
                i2 = 0;
                i4 = 0;
            } else if (i2 == Integer.MIN_VALUE || i2 == 1073741824) {
                i4 = iMax;
                i2 = Integer.MIN_VALUE;
            } else {
                i4 = iMax;
                i2 = 0;
            }
            return View.MeasureSpec.makeMeasureSpec(i4, i2);
        }

        /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
        public static int m14388ixm(int i, int i2, int i3) {
            int mode = View.MeasureSpec.getMode(i);
            int size = View.MeasureSpec.getSize(i);
            if (mode != Integer.MIN_VALUE) {
                return mode != 1073741824 ? Math.max(i2, i3) : size;
            }
            return Math.min(size, Math.max(i2, i3));
        }

        /* JADX INFO: renamed from: 㤲H㖉ì㜮gᳳwᥰáネGኔPፄDჂj㵸Çᖽt㟷âᔟÛⲠfᑲÁᅙà㹠Zみè㾎Ùᄃs㡪N㕄J㚖ÀけðⅤMᙵé㗯ú㫻l㡰þてùᖱòⳮÿ, reason: contains not printable characters */
        public static boolean m14389HgwGPDjtfZsNJMl(int i, int i2, int i3) {
            int mode = View.MeasureSpec.getMode(i2);
            int size = View.MeasureSpec.getSize(i2);
            if (i3 > 0 && i != i3) {
                return false;
            }
            if (mode == Integer.MIN_VALUE) {
                return size >= i;
            }
            if (mode != 0) {
                return mode == 1073741824 && size == i;
            }
            return true;
        }

        /* JADX INFO: renamed from: တá㩭GᇹPᓶD㫵j㚝Ç㦭t㶵âỏÛ㛬fㆫÁ㸫àᰀZᨾè㶩ÙᒮsᕢN㧽JᗄÀ㺣ðᒑM㨧éᡧú㪡l㧿þ */
        public void mo13944GPDjtfZsNJMl(RecyclerView recyclerView, int i, int i2) {
        }

        /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
        public int m14390vIEcrQTnpuWeU(View view) {
            return view.getTop() - m14449qkFVOXoB(view);
        }

        /* JADX INFO: renamed from: ႧGጫPℶDᱢj㞭Çᜉtᢾâ㠙Û㺠fᬤÁឋàἸZ㩾èራÙⶱs㭘N */
        public boolean mo13946GPDjtfZsN() {
            return false;
        }

        /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ, reason: contains not printable characters */
        public final boolean m14391yhKqkFVOX(RecyclerView recyclerView, int i, int i2) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild == null) {
                return false;
            }
            int iM14469JMlC = m14469JMlC();
            int iM14397hKqkFVOXoB = m14397hKqkFVOXoB();
            int iM14457sNJMlC = m14457sNJMlC() - m14400EcrQTnpuW();
            int iM14442Cixm = m14442Cixm() - m14425kFVOXoBRSAaY();
            Rect rect = this.f14331EcrQTnpuWeUzy.f14266ZsNJMlCixm;
            mo14463ixm(focusedChild, rect);
            return rect.left - i < iM14457sNJMlC && rect.right - i > iM14469JMlC && rect.top - i2 < iM14442Cixm && rect.bottom - i2 > iM14397hKqkFVOXoB;
        }

        /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
        public int m14392RSAaYbLdHg() {
            return ViewCompat.m4952RSAaY(this.f14331EcrQTnpuWeUzy);
        }

        /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters */
        public boolean m14393yhKqkFVOXoB() {
            return this.f14336lCixm;
        }

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public final void m14394DjtfZs(View view, int i, boolean z) {
            ViewHolder viewHolderM14220Cixm = RecyclerView.m14220Cixm(view);
            if (z || viewHolderM14220Cixm.isRemoved()) {
                this.f14331EcrQTnpuWeUzy.f14301jtfZsNJMlC.m14742EcrQTnpuWeUzy(viewHolderM14220Cixm);
            } else {
                this.f14331EcrQTnpuWeUzy.f14301jtfZsNJMlC.m14746EcrQTnpuWeU(viewHolderM14220Cixm);
            }
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            if (viewHolderM14220Cixm.wasReturnedFromScrap() || viewHolderM14220Cixm.isScrap()) {
                if (viewHolderM14220Cixm.isScrap()) {
                    viewHolderM14220Cixm.unScrap();
                } else {
                    viewHolderM14220Cixm.clearReturnedFromScrapFlag();
                }
                this.f14341zyhKqkFVOX.m13797ixm(view, i, view.getLayoutParams(), false);
            } else if (view.getParent() == this.f14331EcrQTnpuWeUzy) {
                int iM13795qkFVOXoB = this.f14341zyhKqkFVOX.m13795qkFVOXoB(view);
                if (i == -1) {
                    i = this.f14341zyhKqkFVOX.m13803qkFVOXoBRSAaY();
                }
                if (iM13795qkFVOXoB == -1) {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.f14331EcrQTnpuWeUzy.indexOfChild(view) + this.f14331EcrQTnpuWeUzy.m14331VOXoBRSAaYb());
                }
                if (iM13795qkFVOXoB != i) {
                    this.f14331EcrQTnpuWeUzy.f14263eUzyhK.m14451EcrQTnpuWeUzyhK(iM13795qkFVOXoB, i);
                }
            } else {
                this.f14341zyhKqkFVOX.m13799zyhKqkFVOX(view, i, false);
                layoutParams.f14357ixm = true;
                SmoothScroller smoothScroller = this.f14345qkFVOXoBRSAaY;
                if (smoothScroller != null && smoothScroller.m14562puWeUzyhK()) {
                    this.f14345qkFVOXoBRSAaY.m14564YbLdHgwGPDjtfZsN(view);
                }
            }
            if (layoutParams.f14356RSAaYb) {
                viewHolderM14220Cixm.itemView.invalidate();
                layoutParams.f14356RSAaYb = false;
            }
        }

        /* JADX INFO: renamed from: ᆅèㇼÙ㦯sᦃNὉJ㢂À㗊ðቃM㸎éᘐúᇃlキþⅰù */
        public void mo13949sNJMl(RecyclerView recyclerView) {
        }

        /* JADX INFO: renamed from: ርÔゅýᣌR㦉S㜧AពÑᭇa㢊ê㴅ãẝæⵛYᗵÐ㴺b㔇Ó䀀Lᆍd㦠Hᵕì㠑g, reason: contains not printable characters */
        public boolean mo14395RSAaYbLdHg(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
            int[] iArrM14414zyhKq = m14414zyhKq(view, rect);
            int i = iArrM14414zyhKq[0];
            int i2 = iArrM14414zyhKq[1];
            if ((z2 && !m14391yhKqkFVOX(recyclerView, i, i2)) || (i == 0 && i2 == 0)) {
                return false;
            }
            if (z) {
                recyclerView.scrollBy(i, i2);
            } else {
                recyclerView.m14345ixm(i, i2);
            }
            return true;
        }

        /* JADX INFO: renamed from: ብG㾾P㓸D㔊jᢟÇ㢏t㲤âᵶÛ㴉f㾗ÁᅠàᕄZᣤè㥶Ùᣒs㷓NᛗJᕖÀ㰦ð, reason: contains not printable characters */
        public void m14396GPDjtfZsNJ(View view, Recycler recycler) {
            m14460Cixm(view);
            recycler.m14520RSAaY(view);
        }

        /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
        public int m14397hKqkFVOXoB() {
            RecyclerView recyclerView = this.f14331EcrQTnpuWeUzy;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        /* JADX INFO: renamed from: ዘúቋl㰮þₜùᐋòốÿ㤈C㧝µẺñ㐩åᯥiᏯx㚊m㓉ËᶆëᲰ㹨ᴜᯝ㸑㹚㦿ṙⷑᑠ㐇㳿たᔏⳭᅹ */
        public void mo13951lCixm(State state) {
        }

        /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
        public void m14398fZsNJMlCixm(View view, boolean z, Rect rect) {
            Matrix matrix;
            if (z) {
                Rect rect2 = ((LayoutParams) view.getLayoutParams()).f14355EcrQTnpuWeUzy;
                rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            } else {
                rect.set(0, 0, view.getWidth(), view.getHeight());
            }
            if (this.f14331EcrQTnpuWeUzy != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
                RectF rectF = this.f14331EcrQTnpuWeUzy.f14277Cixm;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
        public void m14399lCixm(RecyclerView recyclerView) {
            this.f14336lCixm = true;
            mo14424tfZsNJ(recyclerView);
        }

        /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
        public int m14400EcrQTnpuW() {
            RecyclerView recyclerView = this.f14331EcrQTnpuWeUzy;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
        public View m14401() {
            View focusedChild;
            RecyclerView recyclerView = this.f14331EcrQTnpuWeUzy;
            if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.f14341zyhKqkFVOX.m13801zyhKq(focusedChild)) {
                return null;
            }
            return focusedChild;
        }

        /* JADX INFO: renamed from: ᒕlጋþ㵾ùቦòᗅÿㆼCᗫµⵯñᾰåゾiᖋxㄥm㸛Ë㕮ëᮝ㫲ᲈ㨂ᏽ㒌, reason: contains not printable characters */
        public void m14402lCixm(RecyclerView recyclerView) {
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public void m14403fZsNJMl(View view) {
            m14455YbLdHgwGPDjtfZsN(view, -1);
        }

        /* JADX INFO: renamed from: ᓎh㐹ô㡧KỉÏ㒿Â㻟q㱣Í㼛k㐗FዏV㓥çᢲOᄔÕ㚳Ø㧑X㪯Þᓁö㥮Òᇚä㙾oⵔBᖤí㙬üᕪÎ㤦ÔᑝýᯘRቍSⰝAᆭÑスaᒘêῧãℏæ, reason: contains not printable characters */
        public void m14404x6321fc81(int i, int i2) {
            this.f14331EcrQTnpuWeUzy.setMeasuredDimension(i, i2);
        }

        /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
        public View m14405xb13f1487(int i) {
            ChildHelper childHelper = this.f14341zyhKqkFVOX;
            if (childHelper != null) {
                return childHelper.m13802jtfZsNJMlC(i);
            }
            return null;
        }

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public void m14406EcrQTnpuWeU(View view, Rect rect) {
            RecyclerView recyclerView = this.f14331EcrQTnpuWeUzy;
            if (recyclerView == null) {
                rect.set(0, 0, 0, 0);
            } else {
                rect.set(recyclerView.m14236hKqkFVOXoB(view));
            }
        }

        /* JADX INFO: renamed from: ᖊÓ㝰L㓻d㥻HᱞìᵢgᥥwᎽáᢵGⴹPằDㄘjᢌÇ, reason: contains not printable characters */
        public boolean m14407LdHgwGPDj(Recycler recycler, State state) {
            return false;
        }

        /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
        public int m14408Cixm() {
            return ViewCompat.m4950VOXoBRSAa(this.f14331EcrQTnpuWeUzy);
        }

        /* JADX INFO: renamed from: ᘟÞᙄö㼪Ò㢚ä㙘oᢕBᡏí㬙ü㡻ÎᏄÔ㮯ý㕭R㘘SⷃA㺿Ñ㠸a㡈êᒼãṍæ㳺YៜÐ㹊bᘂÓ㾜LᒳdၔHᐒì㒞g㜿wᘉá㽋GᔻP㱻Dヱj */
        public Parcelable mo14082xb6ca75cb() {
            return null;
        }

        /* JADX INFO: renamed from: ᘣR㪪S㿽AᗗÑᶣa㿟êᆰãၕæᎉY㹺ÐὈbιÓ㕴L㾲dᕮH㳜ìᵓg㻆w㜴á㽵GᕯPⵎD㓦jႭÇ㴘t㲏â㵗ÛᘇfኌÁᚮàဓZᆎèሴÙ㩢s, reason: contains not printable characters */
        public void m14409xa7fb02d5(Recycler recycler) {
            for (int iM14473VOXoBRSAaYb = m14473VOXoBRSAaYb() - 1; iM14473VOXoBRSAaYb >= 0; iM14473VOXoBRSAaYb--) {
                if (!RecyclerView.m14220Cixm(m14405xb13f1487(iM14473VOXoBRSAaYb)).shouldIgnore()) {
                    m14480hKqkFVOX(iM14473VOXoBRSAaYb, recycler);
                }
            }
        }

        /* JADX INFO: renamed from: ᘩó㶤ÊḛÜኴÆᬱªጰº㚗Eᮺcㄭr㷞îᜡQ㷋ø㹲TᆕnᛸÌ㹛p㾓u㗕Wᦸõቫe㖪U㗽ÈᅽÉⳇÚၜzᰙû㭥y, reason: contains not printable characters */
        public void m14410EcrQTnpuWeUzy(RecyclerView recyclerView) {
            m14430Cixm(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
        }

        /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
        public int m14411OXoBRS(View view) {
            return ((LayoutParams) view.getLayoutParams()).f14355EcrQTnpuWeUzy.bottom;
        }

        /* JADX INFO: renamed from: ᙇÍᪧk㸺FḡVᆁç㸾OⱮÕ㥦ØᴡX㳭ÞᨷöဉÒ㢫äᮼoᆓBᚇíឞü㝈ÎኄÔ */
        public void mo14083kFVOXoB(AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f14331EcrQTnpuWeUzy;
            m14429TnpuWeUzyhK(recyclerView.f14280EcrQTnpuWeUz, recyclerView.f14257puWeUzyh, accessibilityEvent);
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public void m14412lCixm(View view, int i) {
            m14394DjtfZs(view, i, true);
        }

        /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
        public int m14413AaYbLdH(View view) {
            return ((LayoutParams) view.getLayoutParams()).f14355EcrQTnpuWeUzy.right;
        }

        /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
        public final int[] m14414zyhKq(View view, Rect rect) {
            int iM14469JMlC = m14469JMlC();
            int iM14397hKqkFVOXoB = m14397hKqkFVOXoB();
            int iM14457sNJMlC = m14457sNJMlC() - m14400EcrQTnpuW();
            int iM14442Cixm = m14442Cixm() - m14425kFVOXoBRSAaY();
            int left = (view.getLeft() + rect.left) - view.getScrollX();
            int top = (view.getTop() + rect.top) - view.getScrollY();
            int iWidth = rect.width() + left;
            int iHeight = rect.height() + top;
            int i = left - iM14469JMlC;
            int iMin = Math.min(0, i);
            int i2 = top - iM14397hKqkFVOXoB;
            int iMin2 = Math.min(0, i2);
            int i3 = iWidth - iM14457sNJMlC;
            int iMax = Math.max(0, i3);
            int iMax2 = Math.max(0, iHeight - iM14442Cixm);
            if (m14427SAaYbLdH() != 1) {
                if (iMin == 0) {
                    iMin = Math.min(i, iMax);
                }
                iMax = iMin;
            } else if (iMax == 0) {
                iMax = Math.max(iMin, i3);
            }
            if (iMin2 == 0) {
                iMin2 = Math.min(i2, iMax2);
            }
            return new int[]{iMax, iMin2};
        }

        /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
        public View m14415EcrQTnpuWeU(View view) {
            View viewM14283YbLdHgwGPDjtfZsN;
            RecyclerView recyclerView = this.f14331EcrQTnpuWeUzy;
            if (recyclerView == null || (viewM14283YbLdHgwGPDjtfZsN = recyclerView.m14283YbLdHgwGPDjtfZsN(view)) == null || this.f14341zyhKqkFVOX.m13801zyhKq(viewM14283YbLdHgwGPDjtfZsN)) {
                return null;
            }
            return viewM14283YbLdHgwGPDjtfZsN;
        }

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã */
        public int mo13955VOXoBRSAa(State state) {
            return 0;
        }

        /* JADX INFO: renamed from: ᛦâ㿾Û㼤fᶵÁ㯞àᘎZᗛèἢÙヤs㛌N㩴J㠫Àṫð㟓M㛡éᚡúίlᎁþ㷝ùဩòḂÿ㶟C㕵µゎñ㘻åᕗiῙx, reason: contains not printable characters */
        public void m14416fZsNJMlCix(View view, int i, int i2, int i3, int i4) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            Rect rect = layoutParams.f14355EcrQTnpuWeUzy;
            view.layout(i + rect.left + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, i2 + rect.top + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, (i3 - rect.right) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, (i4 - rect.bottom) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
        }

        /* JADX INFO: renamed from: ᜈgḜw㤟á㥜GᬲPᓲD㽮j㻗Çᨌtἳâ㥆Û㘷f㳓ÁᶇàᒧZ㮮èᲕÙᳺsធNᡉJ㶎À, reason: contains not printable characters */
        public final void m14417gwGPDjtfZsNJ(Recycler recycler, int i, View view) {
            ViewHolder viewHolderM14220Cixm = RecyclerView.m14220Cixm(view);
            if (viewHolderM14220Cixm.shouldIgnore()) {
                return;
            }
            if (viewHolderM14220Cixm.isInvalid() && !viewHolderM14220Cixm.isRemoved() && !this.f14331EcrQTnpuWeUzy.f14259XoBRSAaYbLdHgw.hasStableIds()) {
                m14440sNJMlCixm(i);
                recycler.m14539LdHgwGPDjtfZsNJM(viewHolderM14220Cixm);
            } else {
                m14475jtfZsNJMlC(i);
                recycler.m14548jtfZsNJMlC(view);
                this.f14331EcrQTnpuWeUzy.f14301jtfZsNJMlC.m14753YbLdHgwGPDjtfZsN(viewHolderM14220Cixm);
            }
        }

        /* JADX INFO: renamed from: ᜡJ㷋À㹲ðᆕMᛸé㹛ú㾓l㗕þᦸùቫò㖪ÿ㗽Cᅽµ, reason: contains not printable characters */
        public void mo14418JMlC(Adapter adapter, Adapter adapter2) {
        }

        /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
        public int m14419LdHgwGPDjtfZ(View view) {
            Rect rect = ((LayoutParams) view.getLayoutParams()).f14355EcrQTnpuWeUzy;
            return view.getMeasuredHeight() + rect.top + rect.bottom;
        }

        /* JADX INFO: renamed from: ᠵÌ㯅p㿌u㴊W㠌õᓉeᗚUᕛÈᴠÉ㟎Ú㬚z㔿ûᇒyᏑÅឰÃᨧÄᨀï㑹Ýᤙh, reason: contains not printable characters */
        public boolean m14420puWeUzyh(View view, boolean z, boolean z2) {
            boolean z3 = this.f14348oBRSAaY.m14735EcrQTnpuWeUzy(view, 24579) && this.f14344jtfZsNJMlC.m14735EcrQTnpuWeUzy(view, 24579);
            return z ? z3 : !z3;
        }

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ */
        public int mo13958RSAaY(State state) {
            return 0;
        }

        /* JADX INFO: renamed from: ᡭx㯣mቻËỿëᖶẄዧ㠄ₔᓜ㰺Ṁ㶰㶓㡇ᠴ㣮㧣㔽㣂㙤ⵧⵁ㱆ᑔᝋᴁᨃᦫ㼠ᄋ㤡, reason: contains not printable characters */
        public void m14421xm() {
            SmoothScroller smoothScroller = this.f14345qkFVOXoBRSAaY;
            if (smoothScroller != null) {
                smoothScroller.m14567OXoBRSAaYbL();
            }
        }

        /* JADX INFO: renamed from: ᡭã㯣æቻYỿÐᖶbẄÓዧL㠄dₔHᓜì㰺gṀw㶰á㶓G㡇PᠴD㣮j㧣Ç㔽t㣂â㙤ÛⵧfⵁÁ, reason: contains not printable characters */
        public boolean m14422YbLdHgwGPDjtf(View view, int i, int i2, LayoutParams layoutParams) {
            return (this.f14342YbLdHgwGPDjtfZsN && m14389HgwGPDjtfZsNJMl(view.getMeasuredWidth(), i, ((ViewGroup.MarginLayoutParams) layoutParams).width) && m14389HgwGPDjtfZsNJMl(view.getMeasuredHeight(), i2, ((ViewGroup.MarginLayoutParams) layoutParams).height)) ? false : true;
        }

        /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw */
        public abstract LayoutParams mo13959XoBRSAaYbLdHgw();

        /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
        public final void m14423zyhKqkFVO(int i, View view) {
            this.f14341zyhKqkFVOX.m13789RSAaYb(i);
        }

        /* JADX INFO: renamed from: ᣠNᗌJ㝯Àងð㮸MṨé㥚ú㠖lᔳþፕùᇏòᇇÿ㚄C */
        public void mo13960NJMlC(RecyclerView recyclerView, int i, int i2, int i3) {
        }

        /* JADX INFO: renamed from: ᣵtㄨâ㡄Û㼞f㡟Á㹈à㥤ZァèᅛÙ㵉sᒝNᵩJ㺫À, reason: contains not printable characters */
        public void mo14424tfZsNJ(RecyclerView recyclerView) {
        }

        /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
        public int m14425kFVOXoBRSAaY() {
            RecyclerView recyclerView = this.f14331EcrQTnpuWeUzy;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }

        /* JADX INFO: renamed from: ᬇÖ㤊ß㙨v㵧IⲛóᯠÊ㒻ÜげÆᔃª㳛º㛺EἉc㦇rᖴîኲQ㦣ø㶊TᑐnᒞÌ㕉pᭅu㠞W㭂õⅯe㪏UⲲÈ㤴É㲍Ú㨛z, reason: contains not printable characters */
        public boolean m14426vIEcrQTnpuWeUz(RecyclerView recyclerView, State state, View view, View view2) {
            return m14438xb182ba07(recyclerView, view, view2);
        }

        /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿 */
        public void mo14086lCixm(int i, int i2, State state, LayoutPrefetchRegistry layoutPrefetchRegistry) {
        }

        /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â */
        public LayoutParams mo13963eUzyhK(Context context, AttributeSet attributeSet) {
            return new LayoutParams(context, attributeSet);
        }

        /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
        public int m14427SAaYbLdH() {
            return ViewCompat.m4974EcrQTnpuWeUz(this.f14331EcrQTnpuWeUzy);
        }

        /* JADX INFO: renamed from: ᴤnẛÌᄜpᆘuⶨWシõ㛽e㤒U㑓È㮤ÉᯊÚᵗzᇪûṕyῡÅ㖧Ã㲸Ä, reason: contains not printable characters */
        public void m14428npuWeUzy(SmoothScroller smoothScroller) {
            if (this.f14345qkFVOXoBRSAaY == smoothScroller) {
                this.f14345qkFVOXoBRSAaY = null;
            }
        }

        /* JADX INFO: renamed from: ᵋøᢴT㲚nሕÌኧp㫢u㧲W㔔õ㬝e㰋UⱙÈ㫇ÉᕃÚℌz㸰û㻺yぴÅᾌÃⰭÄᭋï㵩ÝⱎhↇôᴚK, reason: contains not printable characters */
        public void m14429TnpuWeUzyhK(Recycler recycler, State state, AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f14331EcrQTnpuWeUzy;
            if (recyclerView == null || accessibilityEvent == null) {
                return;
            }
            boolean z = true;
            if (!recyclerView.canScrollVertically(1) && !this.f14331EcrQTnpuWeUzy.canScrollVertically(-1) && !this.f14331EcrQTnpuWeUzy.canScrollHorizontally(-1) && !this.f14331EcrQTnpuWeUzy.canScrollHorizontally(1)) {
                z = false;
            }
            accessibilityEvent.setScrollable(z);
            Adapter adapter = this.f14331EcrQTnpuWeUzy.f14259XoBRSAaYbLdHgw;
            if (adapter != null) {
                accessibilityEvent.setItemCount(adapter.getItemCount());
            }
        }

        /* JADX INFO: renamed from: ᵥþᲮù㬽òⰟÿᗧC㜗µẆñនåḤiὲxḶmḝË㟖ë, reason: contains not printable characters */
        public void m14430Cixm(int i, int i2) {
            this.f14347zyhKqkFVOX = View.MeasureSpec.getSize(i);
            int mode = View.MeasureSpec.getMode(i);
            this.f14337RSAaYbLdHgwGP = mode;
            if (mode == 0 && !RecyclerView.f14229sNJMlCixm) {
                this.f14347zyhKqkFVOX = 0;
            }
            this.f14346OXoBRSAaYbL = View.MeasureSpec.getSize(i2);
            int mode2 = View.MeasureSpec.getMode(i2);
            this.f14335EcrQTnpuWeU = mode2;
            if (mode2 != 0 || RecyclerView.f14229sNJMlCixm) {
                return;
            }
            this.f14346OXoBRSAaYbL = 0;
        }

        /* JADX INFO: renamed from: ᵶf㴉Á㾗àᅠZᕄèᣤÙ㥶sᣒN㷓JᛗÀᕖð㰦M㬤éᴓú㓤lᬬþჽùៗòᑶÿᘵC㝹µᬌñᛌåぇi㞇x㮫m㾒Ë, reason: contains not printable characters */
        public void m14431fZsNJMlCixm(Recycler recycler) {
            int iM14515fZsNJMl = recycler.m14515fZsNJMl();
            for (int i = iM14515fZsNJMl - 1; i >= 0; i--) {
                View viewM14540zyhKq = recycler.m14540zyhKq(i);
                ViewHolder viewHolderM14220Cixm = RecyclerView.m14220Cixm(viewM14540zyhKq);
                if (!viewHolderM14220Cixm.shouldIgnore()) {
                    viewHolderM14220Cixm.setIsRecyclable(false);
                    if (viewHolderM14220Cixm.isTmpDetached()) {
                        this.f14331EcrQTnpuWeUzy.removeDetachedView(viewM14540zyhKq, false);
                    }
                    ItemAnimator itemAnimator = this.f14331EcrQTnpuWeUzy.f14238hKqkFVOXoB;
                    if (itemAnimator != null) {
                        itemAnimator.mo13853fZsNJMl(viewHolderM14220Cixm);
                    }
                    viewHolderM14220Cixm.setIsRecyclable(true);
                    recycler.m14549hKqkFVOX(viewM14540zyhKq);
                }
            }
            recycler.m14547oBRSAaY();
            if (iM14515fZsNJMl > 0) {
                this.f14331EcrQTnpuWeUzy.invalidate();
            }
        }

        /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
        public void m14432ZsNJMlCixm(RecyclerView recyclerView, Recycler recycler) {
            this.f14336lCixm = false;
            mo14123fZsNJMl(recyclerView, recycler);
        }

        /* JADX INFO: renamed from: ḅhታô㓺K㖶Ï㜬Â㞆qΊÍ㥷kⲂFㆿVᮖç㭷O㙲Õ㩑Ø, reason: contains not printable characters */
        public void mo14433hKqkFVO(View view, int i, int i2) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            Rect rectM14236hKqkFVOXoB = this.f14331EcrQTnpuWeUzy.m14236hKqkFVOXoB(view);
            int i3 = i + rectM14236hKqkFVOXoB.left + rectM14236hKqkFVOXoB.right;
            int i4 = i2 + rectM14236hKqkFVOXoB.top + rectM14236hKqkFVOXoB.bottom;
            int iM14387sNJMlCixm = m14387sNJMlCixm(m14457sNJMlC(), m14443HgwGPDjtf(), m14469JMlC() + m14400EcrQTnpuW() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin + i3, ((ViewGroup.MarginLayoutParams) layoutParams).width, mo14118zyhKqkFVOX());
            int iM14387sNJMlCixm2 = m14387sNJMlCixm(m14442Cixm(), m14462MlCixm(), m14397hKqkFVOXoB() + m14425kFVOXoBRSAaY() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin + i4, ((ViewGroup.MarginLayoutParams) layoutParams).height, mo14115OXoBRSAaYbL());
            if (m14478oBRSAaYbLdHgw(view, iM14387sNJMlCixm, iM14387sNJMlCixm2, layoutParams)) {
                view.measure(iM14387sNJMlCixm, iM14387sNJMlCixm2);
            }
        }

        /* JADX INFO: renamed from: ḙØ㴮X㣙Þኦö㔢Ò㭲äᅕoᑬBᘼíድü㮽ÎዑÔⴟý㯴RᴛS㘬AㄽÑ㬆aⴧêᯎã㪃æ㑂YᄵÐㄟbፘÓ㪜L㜚dⰗH, reason: contains not printable characters */
        public void mo14434XoBRSAaYbLdH(Recycler recycler, State state, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            if (this.f14331EcrQTnpuWeUzy.canScrollVertically(-1) || this.f14331EcrQTnpuWeUzy.canScrollHorizontally(-1)) {
                accessibilityNodeInfoCompat.m5380zyhKqkFVOX(Segment.SIZE);
                accessibilityNodeInfoCompat.m5378EcrQTnpuWeUzyhK(true);
            }
            if (this.f14331EcrQTnpuWeUzy.canScrollVertically(1) || this.f14331EcrQTnpuWeUzy.canScrollHorizontally(1)) {
                accessibilityNodeInfoCompat.m5380zyhKqkFVOX(Buffer.SEGMENTING_THRESHOLD);
                accessibilityNodeInfoCompat.m5378EcrQTnpuWeUzyhK(true);
            }
            accessibilityNodeInfoCompat.m5408oBRSAaYb(AccessibilityNodeInfoCompat.CollectionInfoCompat.m5442zyhKqkFVOX(mo13983oBRSAaYb(recycler, state), mo13979Cixm(recycler, state), m14407LdHgwGPDj(recycler, state), m14445xm(recycler, state)));
        }

        /* JADX INFO: renamed from: ḜB㤟í㥜üᬲÎᓲÔ㽮ý㻗RᨌSἳA㥆Ñ㘷a㳓êᶇãᒧæ㮮YᲕÐᳺbធÓᡉL㶎dᶐHᡩì㟳gᦡwᠣáチG㸄P㡵D㕨jㆥÇᏡt㱢â㹴Ûᐢf㦖Á, reason: contains not printable characters */
        public void m14435xad4fce11(Recycler recycler, State state, int i, int i2) {
            this.f14331EcrQTnpuWeUzy.m14277sNJMlCixm(i, i2);
        }

        /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ */
        public int mo14090sNJMlCixm(State state) {
            return 0;
        }

        /* JADX INFO: renamed from: ṢÉឥÚᖈz㷄ûዔyᥝÅ㐅Ã㾹Äⴻï㰈Ýრhᐅô㬘KᥧÏẕÂ㶣qኒÍ, reason: contains not printable characters */
        public void mo14436zyhKq(int i) {
            RecyclerView recyclerView = this.f14331EcrQTnpuWeUzy;
            if (recyclerView != null) {
                recyclerView.m14317Cixm(i);
            }
        }

        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ */
        public boolean mo13965DjtfZsNJMl(LayoutParams layoutParams) {
            return layoutParams != null;
        }

        /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
        public int m14437x6428a58a(View view) {
            return view.getBottom() + m14411OXoBRS(view);
        }

        /* JADX INFO: renamed from: ỏÑ㛬aㆫê㸫ãᰀæᨾY㶩ÐᒮbᕢÓ㧽Lᗄd㺣Hᒑì㨧gᡧw㪡á㧿G㔵PἰD㲭jỔÇᣭt㘍â㝾ÛḞfẸÁអàጿZ㥂èᅲÙ㴵s㳫N㝕J, reason: contains not printable characters */
        public boolean m14438xb182ba07(RecyclerView recyclerView, View view, View view2) {
            return m14465Cixm() || recyclerView.m14340oBRSAaYbLdHgwGPD();
        }

        /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã */
        public LayoutParams mo13967OXoBRSAa(ViewGroup.LayoutParams layoutParams) {
            if (layoutParams instanceof LayoutParams) {
                return new LayoutParams((LayoutParams) layoutParams);
            }
            return layoutParams instanceof ViewGroup.MarginLayoutParams ? new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams) : new LayoutParams(layoutParams);
        }

        /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
        public boolean m14439YbLdHgwGPDjtfZsN() {
            RecyclerView recyclerView = this.f14331EcrQTnpuWeUzy;
            return recyclerView != null && recyclerView.f14260zyhKqkFVO;
        }

        /* JADX INFO: renamed from: ἧè㰷Ù㶦sኩN㥭J㨈À㖮ðᒲM㚂é㓑úጩlᓠþሬùᣗòᆊÿᗞC㪱µⱯñᑀåኑi㢸x㬮m, reason: contains not printable characters */
        public void m14440sNJMlCixm(int i) {
            if (m14405xb13f1487(i) != null) {
                this.f14341zyhKqkFVOX.m13805zyhKqkFVOX(i);
            }
        }

        /* JADX INFO: renamed from: ᾧó㯌ÊᙺÜᕣÆ㲌ªጼºṠEⲐcᜈrḜî㤟Q㥜øᬲTᓲn㽮Ì㻗pᨌuἳW㥆õ㘷e㳓U */
        public boolean mo14092EcrQTnpuWeU() {
            return false;
        }

        /* JADX INFO: renamed from: ῳíῠüᆈÎⷜÔ㩕ýᝐRṏSឦA㿁Ñ㲖a㕖êᦊã〩æ㱵Y㳑Ð㢴bᇂÓᔾLᕨd㾴H㲩ì㨐g㳴wẃáეG㧓PᵆD㷮j㬧Ç㞲t㱦â */
        public void mo13969RSAaYbLdHgwGPDjt(Recycler recycler, State state, View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        }

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public void m14441RSAaYbLdHgwGP(View view, int i, LayoutParams layoutParams) {
            ViewHolder viewHolderM14220Cixm = RecyclerView.m14220Cixm(view);
            if (viewHolderM14220Cixm.isRemoved()) {
                this.f14331EcrQTnpuWeUzy.f14301jtfZsNJMlC.m14742EcrQTnpuWeUzy(viewHolderM14220Cixm);
            } else {
                this.f14331EcrQTnpuWeUzy.f14301jtfZsNJMlC.m14746EcrQTnpuWeU(viewHolderM14220Cixm);
            }
            this.f14341zyhKqkFVOX.m13797ixm(view, i, layoutParams, viewHolderM14220Cixm.isRemoved());
        }

        /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
        public int m14442Cixm() {
            return this.f14346OXoBRSAaYbL;
        }

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
        public void mo14093qkFVOXoB(String str) {
            RecyclerView recyclerView = this.f14331EcrQTnpuWeUzy;
            if (recyclerView != null) {
                recyclerView.m14286RSAaYbLdHgwGP(str);
            }
        }

        /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
        public int m14443HgwGPDjtf() {
            return this.f14337RSAaYbLdHgwGP;
        }

        /* JADX INFO: renamed from: ⰣM㥹é㑻úᑗl㣿þᐍù㮹òᦲÿᗉCᄄµ㖄ñ㨠å㭪iᒅxⲫmጁËᰟë㼟㼽〱ᝪ㖍ⶃᴦᧁ㦲ᇴ, reason: contains not printable characters */
        public boolean m14444MlCixm(RecyclerView recyclerView, View view, Rect rect, boolean z) {
            return mo14395RSAaYbLdHg(recyclerView, view, rect, z, false);
        }

        /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽 */
        public View mo14094Cixm(int i) {
            int iM14473VOXoBRSAaYb = m14473VOXoBRSAaYb();
            for (int i2 = 0; i2 < iM14473VOXoBRSAaYb; i2++) {
                View viewM14405xb13f1487 = m14405xb13f1487(i2);
                ViewHolder viewHolderM14220Cixm = RecyclerView.m14220Cixm(viewM14405xb13f1487);
                if (viewHolderM14220Cixm != null && viewHolderM14220Cixm.getLayoutPosition() == i && !viewHolderM14220Cixm.shouldIgnore() && (this.f14331EcrQTnpuWeUzy.f14257puWeUzyh.m14581oBRSAaY() || !viewHolderM14220Cixm.isRemoved())) {
                    return viewM14405xb13f1487;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
        public int m14445xm(Recycler recycler, State state) {
            return 0;
        }

        /* JADX INFO: renamed from: ⱯÂᑀqኑÍ㢸k㬮FᒱVㄈçሾO㫖Õ㵲Ø㕍XᱎÞ㟾öᑱÒ㳢äᵨo㰡B㦪íᠳü㫐Î㑴ÔᶟýℱR㬔SᱹA㴰Ñኃa㸬êォã㙕æ㒇YቼÐ, reason: contains not printable characters */
        public void m14446qkFVOXoBRSAaY(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            ViewHolder viewHolderM14220Cixm = RecyclerView.m14220Cixm(view);
            if (viewHolderM14220Cixm == null || viewHolderM14220Cixm.isRemoved() || this.f14341zyhKqkFVOX.m13801zyhKq(viewHolderM14220Cixm.itemView)) {
                return;
            }
            RecyclerView recyclerView = this.f14331EcrQTnpuWeUzy;
            mo13969RSAaYbLdHgwGPDjt(recyclerView.f14280EcrQTnpuWeUz, recyclerView.f14257puWeUzyh, view, accessibilityNodeInfoCompat);
        }

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz */
        public int mo14096EcrQTnpuWeUz(State state) {
            return 0;
        }

        /* JADX INFO: renamed from: ⳓÝᣝh㪷ôឫKᓍÏ㲈Âအq㱥Íᢻk㔉F㙖V㛕ç㔼O㺮Õ㟊ØᩓXᔁÞ㻨öᆙÒ㑪äᾈo㵥B㒊í */
        public void mo14098hKqkFVOXoB(Parcelable parcelable) {
        }

        /* JADX INFO: renamed from: ⴧZᯎè㪃Ù㑂sᄵNㄟJፘÀ㪜ð㜚MⰗé㙢ú㾡lᝥþ㛭ù㦘ò㬸ÿ㮺C㧸µ㛾ñᐓåዩi㥿x㳂m㥐Ë㡞ëᛕ㔣㸢Ṓ㚀ჲ㸁㸥, reason: contains not printable characters */
        public boolean m14447ZsNJMlCixm(int i, Bundle bundle) {
            RecyclerView recyclerView = this.f14331EcrQTnpuWeUzy;
            return mo14481VOXoBRSAa(recyclerView.f14280EcrQTnpuWeUz, recyclerView.f14257puWeUzyh, i, bundle);
        }

        /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
        public int m14448YbLdHgwG(View view) {
            return view.getRight() + m14413AaYbLdH(view);
        }

        /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
        public int m14449qkFVOXoB(View view) {
            return ((LayoutParams) view.getLayoutParams()).f14355EcrQTnpuWeUzy.top;
        }

        /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
        public int m14450YbLdHgw() {
            return -1;
        }

        /* JADX INFO: renamed from: ヹÆ㪦ªᾲºᄠEᤎcṹrⴲî㢟QㆈøⰰT㥧nᮗÌ〴p㮱uᔖWḙõ㴮e㣙UኦÈ㔢É㭲ÚᅕzᑬûᘼyድÅ㮽ÃዑÄⴟï㯴Ýᴛh㘬ôㄽK, reason: contains not printable characters */
        public void m14451EcrQTnpuWeUzyhK(int i, int i2) {
            View viewM14405xb13f1487 = m14405xb13f1487(i);
            if (viewM14405xb13f1487 != null) {
                m14475jtfZsNJMlC(i);
                m14464zyhKq(viewM14405xb13f1487, i2);
            } else {
                throw new IllegalArgumentException("Cannot move a child from non-existing index:" + i + this.f14331EcrQTnpuWeUzy.toString());
            }
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public void m14452puWeUzyhK(View view) {
            m14412lCixm(view, -1);
        }

        /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
        public int m14453zyhK(View view) {
            return ((LayoutParams) view.getLayoutParams()).f14355EcrQTnpuWeUzy.left;
        }

        /* JADX INFO: renamed from: 㕠ºửE㜛c㞬rᵹî㗧QヷøᮚT㚴nᎭÌ㥟pῲuῢW㨖õ㚙e㮋U㫾È㛠ÉᅤÚㄷz㶮û㷐y㠩Å㨇Ã㩷Ä */
        public View mo13970EcrQTnpuWeUzy(View view, int i, Recycler recycler, State state) {
            return null;
        }

        /* JADX INFO: renamed from: 㖏nㅋÌᆺpᮓu㦵WᗴõᚤeᐤU㜵ÈᥕÉᤕÚᖒz㰩ûᵅy㸤ÅᓱÃ, reason: contains not printable characters */
        public void m14454npuWeUzy(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            RecyclerView recyclerView = this.f14331EcrQTnpuWeUzy;
            mo14434XoBRSAaYbLdH(recyclerView.f14280EcrQTnpuWeUz, recyclerView.f14257puWeUzyh, accessibilityNodeInfoCompat);
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public void m14455YbLdHgwGPDjtfZsN(View view, int i) {
            m14394DjtfZs(view, i, false);
        }

        /* JADX INFO: renamed from: 㗿ÏᯚÂᇞq㻢ÍὶkᱨF㩍V㞎çⱼO㴀Õ㗾ØᦏXᅀÞⵓöㅸÒ㬟äₙoቘBḸíᅉüከÎⴽÔ㣕ý㠠R㵆SሁAᖣÑᲱaᥢêᚗã㡋æⷓY, reason: contains not printable characters */
        public boolean m14456qkFVOXoBRSAaY(RecyclerView recyclerView, ArrayList arrayList, int i, int i2) {
            return false;
        }

        /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
        public int m14457sNJMlC() {
            return this.f14347zyhKqkFVOX;
        }

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public void m14458LdHgwGPDjtfZsNJM(Recycler recycler) {
            for (int iM14473VOXoBRSAaYb = m14473VOXoBRSAaYb() - 1; iM14473VOXoBRSAaYb >= 0; iM14473VOXoBRSAaYb--) {
                m14417gwGPDjtfZsNJ(recycler, iM14473VOXoBRSAaYb, m14405xb13f1487(iM14473VOXoBRSAaYb));
            }
        }

        /* JADX INFO: renamed from: 㛼b㫳ÓᰣL㐊d㗴Hᎏìᗥg㙷wỪáⰣG㥹P㑻D, reason: contains not printable characters */
        public void m14459bLdHgwGPD(int i, int i2) {
            int iM14473VOXoBRSAaYb = m14473VOXoBRSAaYb();
            if (iM14473VOXoBRSAaYb == 0) {
                this.f14331EcrQTnpuWeUzy.m14277sNJMlCixm(i, i2);
                return;
            }
            int i3 = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
            int i4 = Integer.MAX_VALUE;
            int i5 = Integer.MIN_VALUE;
            int i6 = Integer.MAX_VALUE;
            for (int i7 = 0; i7 < iM14473VOXoBRSAaYb; i7++) {
                View viewM14405xb13f1487 = m14405xb13f1487(i7);
                Rect rect = this.f14331EcrQTnpuWeUzy.f14266ZsNJMlCixm;
                mo14463ixm(viewM14405xb13f1487, rect);
                int i8 = rect.left;
                if (i8 < i6) {
                    i6 = i8;
                }
                int i9 = rect.right;
                if (i9 > i3) {
                    i3 = i9;
                }
                int i10 = rect.top;
                if (i10 < i4) {
                    i4 = i10;
                }
                int i11 = rect.bottom;
                if (i11 > i5) {
                    i5 = i11;
                }
            }
            this.f14331EcrQTnpuWeUzy.f14266ZsNJMlCixm.set(i6, i4, i3, i5);
            mo13981bLdHgwGPDj(this.f14331EcrQTnpuWeUzy.f14266ZsNJMlCixm, i, i2);
        }

        /* JADX INFO: renamed from: 㞨ò㐯ÿ㢣Cㅲµ㿵ñ㓛åᄗiᅿxሒmᑆË㫔ë㻄ᅓ㫝ᾓᚚ㤠㷗ᘝⵙᑌᘻ, reason: contains not printable characters */
        public void m14460Cixm(View view) {
            this.f14341zyhKqkFVOX.m13791EcrQTnpuWeU(view);
        }

        /* JADX INFO: renamed from: 㞴Û㐂fⳋÁᲑà㴤Z㐻è㪂ÙㅠsᄮNぼJⱅÀᛏðጷMảéႎú㧺lⲧþᔞù㦈ò㗘ÿ㚦CᏊµ㬄ñừå㦃iᠱxᾑmᾦËᯐëᢐሃ㹙㓫㬓, reason: contains not printable characters */
        public boolean m14461fZsNJMlCixm(Runnable runnable) {
            RecyclerView recyclerView = this.f14331EcrQTnpuWeUzy;
            if (recyclerView != null) {
                return recyclerView.removeCallbacks(runnable);
            }
            return false;
        }

        /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
        public int m14462MlCixm() {
            return this.f14335EcrQTnpuWeU;
        }

        /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
        public void mo14463ixm(View view, Rect rect) {
            RecyclerView.m14221kFVOXoBRSAaY(view, rect);
        }

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public void m14464zyhKq(View view, int i) {
            m14441RSAaYbLdHgwGP(view, i, (LayoutParams) view.getLayoutParams());
        }

        /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ, reason: contains not printable characters */
        public boolean m14465Cixm() {
            SmoothScroller smoothScroller = this.f14345qkFVOXoBRSAaY;
            return smoothScroller != null && smoothScroller.m14562puWeUzyhK();
        }

        /* JADX INFO: renamed from: 㢛ß㩽vⲕI㯷ó㭅Ê㥙ÜḮÆᖀªᆬºㅒEᎷc㾂rⰉî, reason: contains not printable characters */
        public void m14466vIEcr() {
            this.f14340puWeUzyhK = true;
        }

        /* JADX INFO: renamed from: 㢺ëᑧ㻪ጛểᴰⳤ㘺㿖ᮛᇯㆯ㣚ᑁⅲᩆ, reason: contains not printable characters */
        public View m14467(View view, int i) {
            return null;
        }

        /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è */
        public int mo13971AaYbLdHgwGPDjtfZ(State state) {
            return 0;
        }

        /* JADX INFO: renamed from: 㥁èỺÙⰂsⱊN㴾J㹆À㕾ð㖵M㾍é㗬úⱗlᖌþㄩù㲊òⱑÿ㐳Cᒶµ㸣ñ㨜å㽢i㧂xụm㴆Ëᓌë㗉㡷Ჸ㓟㣰㾷 */
        public void mo13972sNJMlCixm(RecyclerView recyclerView, int i, int i2) {
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public int m14468jtfZsNJMlC() {
            RecyclerView recyclerView = this.f14331EcrQTnpuWeUzy;
            Adapter adapter = recyclerView != null ? recyclerView.getAdapter() : null;
            if (adapter != null) {
                return adapter.getItemCount();
            }
            return 0;
        }

        /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖 */
        public void mo14113xm(int i, LayoutPrefetchRegistry layoutPrefetchRegistry) {
        }

        /* JADX INFO: renamed from: 㧮èㅎÙㄖsミNᐹJᏇÀㄎðắM㢜é㛄úაl㞼þ㮔ù㺜ò㘴ÿ㖅C㧚µ㹏ñ㶿å㘓i */
        public void mo13973sNJMlCi(RecyclerView recyclerView, int i, int i2, Object obj) {
            m14471DjtfZsNJ(recyclerView, i, i2);
        }

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L */
        public boolean mo14115OXoBRSAaYbL() {
            return false;
        }

        /* JADX INFO: renamed from: 㬕þ㤬ùᜐòⅣÿ㜹C㿕µ㝣ñᒠå㺚iჴxᴂmḅËታë㓺㖶㜬㞆Ί㥷 */
        public int mo13976Cixm(int i, Recycler recycler, State state) {
            return 0;
        }

        /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
        public int m14469JMlC() {
            RecyclerView recyclerView = this.f14331EcrQTnpuWeUzy;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        /* JADX INFO: renamed from: 㮁ä㖒o㲽B㒳íᇆü㨞Î㠅Ôၒý㤎R㜒SᐲAⶡÑⅾa㑉ê㒋ãᅺæဃYᝤÐ㒲b㓩ÓᥭL㐱dᔧHẜìᇊg㰟w㮡áჁGⷘPℬD㩒jᕩÇ, reason: contains not printable characters */
        public boolean m14470oBRSAaYbLdHgwGPDj(Recycler recycler, State state, View view, int i, Bundle bundle) {
            return false;
        }

        /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ */
        public boolean mo14116Cixm() {
            return this.f14334fZsNJMl;
        }

        /* JADX INFO: renamed from: 㰋Dⱙj㫇Çᕃtℌâ㸰Û㻺fぴÁᾌàⰭZᭋè㵩ÙⱎsↇNᴚJ㲦Àᨉð, reason: contains not printable characters */
        public void m14471DjtfZsNJ(RecyclerView recyclerView, int i, int i2) {
        }

        /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s, reason: contains not printable characters */
        public final boolean m14472bLdHgwGPDjtfZs() {
            return this.f14332DjtfZs;
        }

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ */
        public boolean mo14118zyhKqkFVOX() {
            return false;
        }

        /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
        public int m14473VOXoBRSAaYb() {
            ChildHelper childHelper = this.f14341zyhKqkFVOX;
            if (childHelper != null) {
                return childHelper.m13803qkFVOXoBRSAaY();
            }
            return 0;
        }

        /* JADX INFO: renamed from: 㳎Ðፁb㶸ÓḒLሏd㩮Hᣖì㥖gⱺw㵎á㫑GჰP㳲DᣓjቊÇ㓁t㫓â, reason: contains not printable characters */
        public void mo14474bLdHgwGPDjt(int i) {
        }

        /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ */
        public int mo13979Cixm(Recycler recycler, State state) {
            return -1;
        }

        /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
        public void m14475jtfZsNJMlC(int i) {
            m14423zyhKqkFVO(i, m14405xb13f1487(i));
        }

        /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
        public int m14476Cixm(View view) {
            return view.getLeft() - m14453zyhK(view);
        }

        /* JADX INFO: renamed from: 㵐b㡘ÓᑣL㪕dㆺHㄝìḧg㹟w㰎áሜG㒬P㰧DᓻjẹÇ */
        public void mo13981bLdHgwGPDj(Rect rect, int i, int i2) {
            m14404x6321fc81(m14388ixm(i, rect.width() + m14469JMlC() + m14400EcrQTnpuW(), m14392RSAaYbLdHg()), m14388ixm(i2, rect.height() + m14397hKqkFVOXoB() + m14425kFVOXoBRSAaY(), m14408Cixm()));
        }

        /* JADX INFO: renamed from: 㶲à㫥Z㩔èᓰÙᐔsብN㾾J㓸À㔊ðᢟM㢏é㲤úᵶl㴉þ㾗ùᅠòᕄÿᣤC㥶µᣒñ㷓åᛗi, reason: contains not printable characters */
        public void m14477ZsNJMlCi(SmoothScroller smoothScroller) {
            SmoothScroller smoothScroller2 = this.f14345qkFVOXoBRSAaY;
            if (smoothScroller2 != null && smoothScroller != smoothScroller2 && smoothScroller2.m14562puWeUzyhK()) {
                this.f14345qkFVOXoBRSAaY.m14567OXoBRSAaYbL();
            }
            this.f14345qkFVOXoBRSAaY = smoothScroller;
            smoothScroller.m14568zyhKqkFVOX(this.f14331EcrQTnpuWeUzy, this);
        }

        /* JADX INFO: renamed from: 㶷ÞሞöᢽÒḬäየo㠼B㖈íἾüᘊÎጮÔⲖý㞙RᾄS㧶A㫅ÑⱠa㗑ê㹩ãㄚæ㹳YユÐᲝb㶀Ó㪨L㑭d㔌H㦩ìᜢgᯔw㽇á, reason: contains not printable characters */
        public boolean m14478oBRSAaYbLdHgw(View view, int i, int i2, LayoutParams layoutParams) {
            return (!view.isLayoutRequested() && this.f14342YbLdHgwGPDjtfZsN && m14389HgwGPDjtfZsNJMl(view.getWidth(), i, ((ViewGroup.MarginLayoutParams) layoutParams).width) && m14389HgwGPDjtfZsNJMl(view.getHeight(), i2, ((ViewGroup.MarginLayoutParams) layoutParams).height)) ? false : true;
        }

        /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
        public int m14479tfZsNJMlCixm(View view) {
            Rect rect = ((LayoutParams) view.getLayoutParams()).f14355EcrQTnpuWeUzy;
            return view.getMeasuredWidth() + rect.left + rect.right;
        }

        /* JADX INFO: renamed from: 㷇h㤳ôㄪKⴆÏ㪣Âᄐq㒨ÍṎk㳊F㺍V㸐ç㫎O㷆Õ㵱ØឤX, reason: contains not printable characters */
        public void m14480hKqkFVOX(int i, Recycler recycler) {
            View viewM14405xb13f1487 = m14405xb13f1487(i);
            m14440sNJMlCixm(i);
            recycler.m14520RSAaY(viewM14405xb13f1487);
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0044 A[PHI: r8
  0x0044: PHI (r8v8 int) = (r8v4 int), (r8v12 int) binds: [B:24:0x0063, B:15:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX INFO: renamed from: 㷊Vᗨç㝧O㻋ÕᮟØ㻫XᬧÞḪöḽÒᴇäㇱoᾢB㧫í㴁üᢗÎ㥌Ô㛛ý㚯RᗭSⰮAᡌÑⵀaၐê㬻ãⶼæ, reason: contains not printable characters */
        public boolean mo14481VOXoBRSAa(Recycler recycler, State state, int i, Bundle bundle) {
            int iM14442Cixm;
            int iM14457sNJMlC;
            int i2;
            int i3;
            RecyclerView recyclerView = this.f14331EcrQTnpuWeUzy;
            if (recyclerView == null) {
                return false;
            }
            if (i == 4096) {
                iM14442Cixm = recyclerView.canScrollVertically(1) ? (m14442Cixm() - m14397hKqkFVOXoB()) - m14425kFVOXoBRSAaY() : 0;
                if (this.f14331EcrQTnpuWeUzy.canScrollHorizontally(1)) {
                    iM14457sNJMlC = (m14457sNJMlC() - m14469JMlC()) - m14400EcrQTnpuW();
                    i2 = iM14442Cixm;
                    i3 = iM14457sNJMlC;
                } else {
                    i2 = iM14442Cixm;
                    i3 = 0;
                }
            } else if (i != 8192) {
                i3 = 0;
                i2 = 0;
            } else {
                iM14442Cixm = recyclerView.canScrollVertically(-1) ? -((m14442Cixm() - m14397hKqkFVOXoB()) - m14425kFVOXoBRSAaY()) : 0;
                if (this.f14331EcrQTnpuWeUzy.canScrollHorizontally(-1)) {
                    iM14457sNJMlC = -((m14457sNJMlC() - m14469JMlC()) - m14400EcrQTnpuW());
                    i2 = iM14442Cixm;
                    i3 = iM14457sNJMlC;
                } else {
                    i2 = iM14442Cixm;
                    i3 = 0;
                }
            }
            if (i2 == 0 && i3 == 0) {
                return false;
            }
            this.f14331EcrQTnpuWeUzy.m14272fZsNJMlCixm(i3, i2, null, BRSAaYbLdHgw.MUTABLE_FLAG_MASK, true);
            return true;
        }

        /* JADX INFO: renamed from: 㷝ÝဩhḂô㶟K㕵ÏゎÂ㘻qᕗÍῙkᅄFᯟVゖçⅭO㭔ÕᡘØᇜXⲀÞᢉöṻÒᏃäㆲo, reason: contains not printable characters */
        public void m14482hKqkFVOXo(RecyclerView recyclerView) {
            if (recyclerView == null) {
                this.f14331EcrQTnpuWeUzy = null;
                this.f14341zyhKqkFVOX = null;
                this.f14347zyhKqkFVOX = 0;
                this.f14346OXoBRSAaYbL = 0;
            } else {
                this.f14331EcrQTnpuWeUzy = recyclerView;
                this.f14341zyhKqkFVOX = recyclerView.f14290LdHgwGPDjtfZsNJM;
                this.f14347zyhKqkFVOX = recyclerView.getWidth();
                this.f14346OXoBRSAaYbL = recyclerView.getHeight();
            }
            this.f14337RSAaYbLdHgwGP = 1073741824;
            this.f14335EcrQTnpuWeU = 1073741824;
        }

        /* JADX INFO: renamed from: 㸣Û㨜f㽢Á㧂àụZ㴆èᓌÙ㗉s㡷NᲸJ㓟À㣰ð㾷Mㅛé㦄ú㑊l㼰þᴼù */
        public void mo14123fZsNJMl(RecyclerView recyclerView, Recycler recycler) {
            m14402lCixm(recyclerView);
        }

        /* JADX INFO: renamed from: 㸪hᶃô㗼KẇÏ㰨Âᡎq㐰Íᒊk㷌FᲺVᶺçἄO㹗Õ㚟ØㆻXᘅÞ */
        public void mo14124hKqkFVOX(RecyclerView recyclerView, State state, int i) {
            Log.e("RecyclerView", "You must override smoothScrollToPosition to support smooth scrolling");
        }

        /* JADX INFO: renamed from: 㹧ÂⱂqᠹÍᙂkℭFỎV㗇çᮏO㱔Õ㞝Ø㤛XᄇÞẉöⰓÒᙳäᱯoヾB㚱í㸋üㅺÎ㻵ÔᛮýᲵR㬼S */
        public void mo14125qkFVOXoBRS(int i) {
        }

        /* JADX INFO: renamed from: 㺥O㟿ÕዥØㄣX㠬ÞⱉöⵜÒᯄäἊo㸙Bᣇíㇳü㤙ÎᶪÔᰅý㘛RᙦS㞠AᡢÑᚪaᜫêበã㪁æ㻿Y㿏ÐᏕb㻽ÓṛL㵇d㰳Hᄧì㚰g */
        public void mo13982OXoBRSAaYbLdHg(Recycler recycler, State state) {
            Log.e("RecyclerView", "You must override onLayoutChildren(Recycler recycler, State state) ");
        }

        /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
        public boolean m14483oBRSAaYbLdHgwGPD() {
            int iM14473VOXoBRSAaYb = m14473VOXoBRSAaYb();
            for (int i = 0; i < iM14473VOXoBRSAaYb; i++) {
                ViewGroup.LayoutParams layoutParams = m14405xb13f1487(i).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb */
        public int mo13983oBRSAaYb(Recycler recycler, State state) {
            return -1;
        }

        /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
        public int m14484jtfZsNJMl(View view) {
            return ((LayoutParams) view.getLayoutParams()).m14496zyhKqkFVOX();
        }

        /* JADX INFO: renamed from: 㼸ÐᴝbⱴÓᒽLㄲd㷁H㺳ìⱛgᰢwぷáᶽGᢦP㨴DⲆj㩸Ç㽬tᅥâ㐤Ûᒗf㥃ÁჾàᚸZⅆèᬈÙᦼs㩵N㫁J㕏À㟺ð㾢M㙙éⰿúჺlᙚþ, reason: contains not printable characters */
        public void mo14485x9b5a29ab(int i) {
            RecyclerView recyclerView = this.f14331EcrQTnpuWeUzy;
            if (recyclerView != null) {
                recyclerView.m14320HgwGPDjtfZsNJMl(i);
            }
        }

        /* JADX INFO: renamed from: 㼾gᙡw㥉á㧨GጺPዤD㚕j㴇Ç㿡tṪâᄳÛᛶf㦶ÁᖸàṩZ㙺è㧰Ù */
        public int mo13987gwGPDjtfZ(int i, Recycler recycler, State state) {
            return 0;
        }

        /* JADX INFO: renamed from: 㾞ZᄸèⲥÙ㓰sⶳNმJ㗍À㕛ðᔀM㰂é㧩ú㽠lᠡþዋùⳟòᔇÿⱣCᤏµᰕñᵖå㻥i, reason: contains not printable characters */
        public void m14486ZsNJMlCi() {
            RecyclerView recyclerView = this.f14331EcrQTnpuWeUzy;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }

        /* JADX INFO: renamed from: 㾫ñ㷧åⵘiᅏxṿmⴉË㙀ë㞸ፉ㛹㤮ᶛሂᡑᏼ㣠㗪ⲟ㠭ᑩ㝂㓚, reason: contains not printable characters */
        public boolean m14487ixm(View view, int i, Bundle bundle) {
            RecyclerView recyclerView = this.f14331EcrQTnpuWeUzy;
            return m14470oBRSAaYbLdHgwGPDj(recyclerView.f14280EcrQTnpuWeUz, recyclerView.f14257puWeUzyh, view, i, bundle);
        }

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ */
        public int mo13988hKqkFVOX(State state) {
            return 0;
        }
    }

    public interface OnChildAttachStateChangeListener {
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        void mo14000EcrQTnpuWeUzy(View view);

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
        void mo14003RSAaYb(View view);
    }

    public static abstract class OnFlingListener {
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public abstract boolean mo14497zyhKqkFVOX(int i, int i2);
    }

    public interface OnItemTouchListener {
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        boolean mo13912ixm(RecyclerView recyclerView, MotionEvent motionEvent);

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        void mo13914zyhKqkFVOX(RecyclerView recyclerView, MotionEvent motionEvent);

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        void mo13922oBRSAaY(boolean z);
    }

    public static abstract class OnScrollListener {
        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
        public void mo13925EcrQTnpuWeUzy(RecyclerView recyclerView, int i, int i2) {
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void mo14498zyhKqkFVOX(RecyclerView recyclerView, int i) {
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface Orientation {
    }

    public static class RecycledViewPool {

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public SparseArray f14360zyhKqkFVOX = new SparseArray();

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int f14359EcrQTnpuWeUzy = 0;

        public static class ScrapData {

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public final ArrayList f14364zyhKqkFVOX = new ArrayList();

            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public int f14361EcrQTnpuWeUzy = 5;

            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
            public long f14363ixm = 0;

            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
            public long f14362RSAaYb = 0;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void m14499EcrQTnpuWeUzy() {
            for (int i = 0; i < this.f14360zyhKqkFVOX.size(); i++) {
                ((ScrapData) this.f14360zyhKqkFVOX.valueAt(i)).f14364zyhKqkFVOX.clear();
            }
        }

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public boolean m14500DjtfZs(int i, long j, long j2) {
            long j3 = m14509qkFVOXoBRSAaY(i).f14363ixm;
            return j3 == 0 || j + j3 < j2;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public void m14501RSAaYb(int i, long j) {
            ScrapData scrapDataM14509qkFVOXoBRSAaY = m14509qkFVOXoBRSAaY(i);
            scrapDataM14509qkFVOXoBRSAaY.f14362RSAaYb = m14502fZsNJMl(scrapDataM14509qkFVOXoBRSAaY.f14362RSAaYb, j);
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public long m14502fZsNJMl(long j, long j2) {
            return j == 0 ? j2 : ((j / 4) * 3) + (j2 / 4);
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public void m14503lCixm(ViewHolder viewHolder) {
            int itemViewType = viewHolder.getItemViewType();
            ArrayList arrayList = m14509qkFVOXoBRSAaY(itemViewType).f14364zyhKqkFVOX;
            if (((ScrapData) this.f14360zyhKqkFVOX.get(itemViewType)).f14361EcrQTnpuWeUzy <= arrayList.size()) {
                return;
            }
            viewHolder.resetInternal();
            arrayList.add(viewHolder);
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void m14504ixm() {
            this.f14359EcrQTnpuWeUzy--;
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public void m14505puWeUzyhK(Adapter adapter, Adapter adapter2, boolean z) {
            if (adapter != null) {
                m14504ixm();
            }
            if (!z && this.f14359EcrQTnpuWeUzy == 0) {
                m14499EcrQTnpuWeUzy();
            }
            if (adapter2 != null) {
                m14506zyhKqkFVOX();
            }
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m14506zyhKqkFVOX() {
            this.f14359EcrQTnpuWeUzy++;
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public boolean m14507YbLdHgwGPDjtfZsN(int i, long j, long j2) {
            long j3 = m14509qkFVOXoBRSAaY(i).f14362RSAaYb;
            return j3 == 0 || j + j3 < j2;
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public ViewHolder m14508jtfZsNJMlC(int i) {
            ScrapData scrapData = (ScrapData) this.f14360zyhKqkFVOX.get(i);
            if (scrapData == null || scrapData.f14364zyhKqkFVOX.isEmpty()) {
                return null;
            }
            ArrayList arrayList = scrapData.f14364zyhKqkFVOX;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (!((ViewHolder) arrayList.get(size)).isAttachedToTransitionOverlay()) {
                    return (ViewHolder) arrayList.remove(size);
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final ScrapData m14509qkFVOXoBRSAaY(int i) {
            ScrapData scrapData = (ScrapData) this.f14360zyhKqkFVOX.get(i);
            if (scrapData != null) {
                return scrapData;
            }
            ScrapData scrapData2 = new ScrapData();
            this.f14360zyhKqkFVOX.put(i, scrapData2);
            return scrapData2;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public void m14510oBRSAaY(int i, long j) {
            ScrapData scrapDataM14509qkFVOXoBRSAaY = m14509qkFVOXoBRSAaY(i);
            scrapDataM14509qkFVOXoBRSAaY.f14363ixm = m14502fZsNJMl(scrapDataM14509qkFVOXoBRSAaY.f14363ixm, j);
        }
    }

    public final class Recycler {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public ArrayList f14365EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public final List f14366RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final ArrayList f14368ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public ViewCacheExtension f14369puWeUzyhK;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final ArrayList f14370zyhKqkFVOX;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public int f14371jtfZsNJMlC;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public RecycledViewPool f14372qkFVOXoBRSAaY;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f14373oBRSAaY;

        public Recycler() {
            ArrayList arrayList = new ArrayList();
            this.f14370zyhKqkFVOX = arrayList;
            this.f14365EcrQTnpuWeUzy = null;
            this.f14368ixm = new ArrayList();
            this.f14366RSAaYb = Collections.unmodifiableList(arrayList);
            this.f14373oBRSAaY = 2;
            this.f14371jtfZsNJMlC = 2;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final void m14511EcrQTnpuWeUzy(ViewHolder viewHolder) {
            if (RecyclerView.this.m14289HgwGPDjtf()) {
                View view = viewHolder.itemView;
                if (ViewCompat.m4987AaYbLdHgwGPDjtfZ(view) == 0) {
                    ViewCompat.m4947AaYbLdH(view, 1);
                }
                RecyclerViewAccessibilityDelegate recyclerViewAccessibilityDelegate = RecyclerView.this.f14288qkFVOXoBRSAaY;
                if (recyclerViewAccessibilityDelegate == null) {
                    return;
                }
                AccessibilityDelegateCompat accessibilityDelegateCompatM14591zyhKq = recyclerViewAccessibilityDelegate.m14591zyhKq();
                if (accessibilityDelegateCompatM14591zyhKq instanceof RecyclerViewAccessibilityDelegate.ItemDelegate) {
                    ((RecyclerViewAccessibilityDelegate.ItemDelegate) accessibilityDelegateCompatM14591zyhKq).m14592RSAaYbLdHgwGP(view);
                }
                ViewCompat.m4955kFVOXoBRSAaY(view, accessibilityDelegateCompatM14591zyhKq);
            }
        }

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public ViewHolder m14512DjtfZs(long j, int i, boolean z) {
            for (int size = this.f14370zyhKqkFVOX.size() - 1; size >= 0; size--) {
                ViewHolder viewHolder = (ViewHolder) this.f14370zyhKqkFVOX.get(size);
                if (viewHolder.getItemId() == j && !viewHolder.wasReturnedFromScrap()) {
                    if (i == viewHolder.getItemViewType()) {
                        viewHolder.addFlags(32);
                        if (viewHolder.isRemoved() && !RecyclerView.this.f14257puWeUzyh.m14581oBRSAaY()) {
                            viewHolder.setFlags(2, 14);
                        }
                        return viewHolder;
                    }
                    if (!z) {
                        this.f14370zyhKqkFVOX.remove(size);
                        RecyclerView.this.removeDetachedView(viewHolder.itemView, false);
                        m14549hKqkFVOX(viewHolder.itemView);
                    }
                }
            }
            int size2 = this.f14368ixm.size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    return null;
                }
                ViewHolder viewHolder2 = (ViewHolder) this.f14368ixm.get(size2);
                if (viewHolder2.getItemId() == j && !viewHolder2.isAttachedToTransitionOverlay()) {
                    if (i == viewHolder2.getItemViewType()) {
                        if (!z) {
                            this.f14368ixm.remove(size2);
                        }
                        return viewHolder2;
                    }
                    if (!z) {
                        m14519VOXoBRSAa(size2);
                        return null;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
        public void m14513lCixm(ViewCacheExtension viewCacheExtension) {
            this.f14369puWeUzyhK = viewCacheExtension;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public void m14514RSAaYb() {
            int size = this.f14368ixm.size();
            for (int i = 0; i < size; i++) {
                ((ViewHolder) this.f14368ixm.get(i)).clearOldPosition();
            }
            int size2 = this.f14370zyhKqkFVOX.size();
            for (int i2 = 0; i2 < size2; i2++) {
                ((ViewHolder) this.f14370zyhKqkFVOX.get(i2)).clearOldPosition();
            }
            ArrayList arrayList = this.f14365EcrQTnpuWeUzy;
            if (arrayList != null) {
                int size3 = arrayList.size();
                for (int i3 = 0; i3 < size3; i3++) {
                    ((ViewHolder) this.f14365EcrQTnpuWeUzy.get(i3)).clearOldPosition();
                }
            }
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public int m14515fZsNJMl() {
            return this.f14370zyhKqkFVOX.size();
        }

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public View m14516EcrQTnpuWeU(int i, boolean z) {
            return m14531Cixm(i, z, Long.MAX_VALUE).itemView;
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public RecycledViewPool m14517lCixm() {
            if (this.f14372qkFVOXoBRSAaY == null) {
                this.f14372qkFVOXoBRSAaY = new RecycledViewPool();
            }
            return this.f14372qkFVOXoBRSAaY;
        }

        /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
        public final boolean m14518EcrQTnpuWeU(ViewHolder viewHolder, int i, int i2, long j) {
            viewHolder.mBindingAdapter = null;
            viewHolder.mOwnerRecyclerView = RecyclerView.this;
            int itemViewType = viewHolder.getItemViewType();
            long nanoTime = RecyclerView.this.getNanoTime();
            if (j != Long.MAX_VALUE && !this.f14372qkFVOXoBRSAaY.m14507YbLdHgwGPDjtfZsN(itemViewType, nanoTime, j)) {
                return false;
            }
            RecyclerView.this.f14259XoBRSAaYbLdHgw.bindViewHolder(viewHolder, i);
            this.f14372qkFVOXoBRSAaY.m14501RSAaYb(viewHolder.getItemViewType(), RecyclerView.this.getNanoTime() - nanoTime);
            m14511EcrQTnpuWeUzy(viewHolder);
            if (!RecyclerView.this.f14257puWeUzyh.m14581oBRSAaY()) {
                return true;
            }
            viewHolder.mPreLayoutPosition = i2;
            return true;
        }

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public void m14519VOXoBRSAa(int i) {
            m14537zyhKqkFVOX((ViewHolder) this.f14368ixm.get(i), true);
            this.f14368ixm.remove(i);
        }

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public void m14520RSAaY(View view) {
            ViewHolder viewHolderM14220Cixm = RecyclerView.m14220Cixm(view);
            if (viewHolderM14220Cixm.isTmpDetached()) {
                RecyclerView.this.removeDetachedView(view, false);
            }
            if (viewHolderM14220Cixm.isScrap()) {
                viewHolderM14220Cixm.unScrap();
            } else if (viewHolderM14220Cixm.wasReturnedFromScrap()) {
                viewHolderM14220Cixm.clearReturnedFromScrapFlag();
            }
            m14539LdHgwGPDjtfZsNJM(viewHolderM14220Cixm);
            if (RecyclerView.this.f14238hKqkFVOXoB == null || viewHolderM14220Cixm.isRecyclable()) {
                return;
            }
            RecyclerView.this.f14238hKqkFVOXoB.mo13853fZsNJMl(viewHolderM14220Cixm);
        }

        /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
        public void m14521XoBRSAaYbLdHgw(ViewHolder viewHolder) {
            if (viewHolder.mInChangeScrap) {
                this.f14365EcrQTnpuWeUzy.remove(viewHolder);
            } else {
                this.f14370zyhKqkFVOX.remove(viewHolder);
            }
            viewHolder.mScrapContainer = null;
            viewHolder.mInChangeScrap = false;
            viewHolder.clearReturnedFromScrapFlag();
        }

        /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
        public void m14522zyhKqkFVO(RecycledViewPool recycledViewPool) {
            RecycledViewPool recycledViewPool2 = this.f14372qkFVOXoBRSAaY;
            if (recycledViewPool2 != null) {
                recycledViewPool2.m14504ixm();
            }
            this.f14372qkFVOXoBRSAaY = recycledViewPool;
            if (recycledViewPool == null || RecyclerView.this.getAdapter() == null) {
                return;
            }
            this.f14372qkFVOXoBRSAaY.m14506zyhKqkFVOX();
        }

        /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
        public void m14523lCixm(int i, int i2) {
            int size = this.f14368ixm.size();
            for (int i3 = 0; i3 < size; i3++) {
                ViewHolder viewHolder = (ViewHolder) this.f14368ixm.get(i3);
                if (viewHolder != null && viewHolder.mPosition >= i) {
                    viewHolder.offsetPosition(i2, false);
                }
            }
        }

        /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
        public void m14524eUzyhK() {
            LayoutManager layoutManager = RecyclerView.this.f14263eUzyhK;
            this.f14371jtfZsNJMlC = this.f14373oBRSAaY + (layoutManager != null ? layoutManager.f14338qkFVOXoB : 0);
            for (int size = this.f14368ixm.size() - 1; size >= 0 && this.f14368ixm.size() > this.f14371jtfZsNJMlC; size--) {
                m14519VOXoBRSAa(size);
            }
        }

        /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
        public void m14525ZsNJMlCixm(int i) {
            this.f14373oBRSAaY = i;
            m14524eUzyhK();
        }

        /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
        public void m14526sNJMlCixm(int i, int i2, boolean z) {
            int i3 = i + i2;
            for (int size = this.f14368ixm.size() - 1; size >= 0; size--) {
                ViewHolder viewHolder = (ViewHolder) this.f14368ixm.get(size);
                if (viewHolder != null) {
                    int i4 = viewHolder.mPosition;
                    if (i4 >= i3) {
                        viewHolder.offsetPosition(-i2, z);
                    } else if (i4 >= i) {
                        viewHolder.addFlags(8);
                        m14519VOXoBRSAa(size);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
        public void m14527DjtfZsNJMl() {
            int size = this.f14368ixm.size();
            for (int i = 0; i < size; i++) {
                LayoutParams layoutParams = (LayoutParams) ((ViewHolder) this.f14368ixm.get(i)).itemView.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.f14357ixm = true;
                }
            }
        }

        /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
        public boolean m14528OXoBRSAa(ViewHolder viewHolder) {
            if (viewHolder.isRemoved()) {
                return RecyclerView.this.f14257puWeUzyh.m14581oBRSAaY();
            }
            int i = viewHolder.mPosition;
            if (i >= 0 && i < RecyclerView.this.f14259XoBRSAaYbLdHgw.getItemCount()) {
                if (RecyclerView.this.f14257puWeUzyh.m14581oBRSAaY() || RecyclerView.this.f14259XoBRSAaYbLdHgw.getItemViewType(viewHolder.mPosition) == viewHolder.getItemViewType()) {
                    return !RecyclerView.this.f14259XoBRSAaYbLdHgw.hasStableIds() || viewHolder.getItemId() == RecyclerView.this.f14259XoBRSAaYbLdHgw.getItemId(viewHolder.mPosition);
                }
                return false;
            }
            throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + viewHolder + RecyclerView.this.m14331VOXoBRSAaYb());
        }

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public View m14529RSAaYbLdHgwGP(int i) {
            return m14516EcrQTnpuWeU(i, false);
        }

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public ViewHolder m14530qkFVOXoB(int i, boolean z) {
            View viewM13806oBRSAaY;
            int size = this.f14370zyhKqkFVOX.size();
            for (int i2 = 0; i2 < size; i2++) {
                ViewHolder viewHolder = (ViewHolder) this.f14370zyhKqkFVOX.get(i2);
                if (!viewHolder.wasReturnedFromScrap() && viewHolder.getLayoutPosition() == i && !viewHolder.isInvalid() && (RecyclerView.this.f14257puWeUzyh.f14400puWeUzyhK || !viewHolder.isRemoved())) {
                    viewHolder.addFlags(32);
                    return viewHolder;
                }
            }
            if (z || (viewM13806oBRSAaY = RecyclerView.this.f14290LdHgwGPDjtfZsNJM.m13806oBRSAaY(i)) == null) {
                int size2 = this.f14368ixm.size();
                for (int i3 = 0; i3 < size2; i3++) {
                    ViewHolder viewHolder2 = (ViewHolder) this.f14368ixm.get(i3);
                    if (!viewHolder2.isInvalid() && viewHolder2.getLayoutPosition() == i && !viewHolder2.isAttachedToTransitionOverlay()) {
                        if (!z) {
                            this.f14368ixm.remove(i3);
                        }
                        return viewHolder2;
                    }
                }
                return null;
            }
            ViewHolder viewHolderM14220Cixm = RecyclerView.m14220Cixm(viewM13806oBRSAaY);
            RecyclerView.this.f14290LdHgwGPDjtfZsNJM.m13793DjtfZsNJMl(viewM13806oBRSAaY);
            int iM13795qkFVOXoB = RecyclerView.this.f14290LdHgwGPDjtfZsNJM.m13795qkFVOXoB(viewM13806oBRSAaY);
            if (iM13795qkFVOXoB != -1) {
                RecyclerView.this.f14290LdHgwGPDjtfZsNJM.m13789RSAaYb(iM13795qkFVOXoB);
                m14548jtfZsNJMlC(viewM13806oBRSAaY);
                viewHolderM14220Cixm.addFlags(8224);
                return viewHolderM14220Cixm;
            }
            throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + viewHolderM14220Cixm + RecyclerView.this.m14331VOXoBRSAaYb());
        }

        /* JADX WARN: Code duplicated, block: B:101:0x020c  */
        /* JADX WARN: Code duplicated, block: B:102:0x021a  */
        /* JADX WARN: Code duplicated, block: B:105:0x0220 A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:107:0x0223  */
        /* JADX WARN: Code duplicated, block: B:18:0x0037 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:19:0x0039  */
        /* JADX WARN: Code duplicated, block: B:21:0x0043  */
        /* JADX WARN: Code duplicated, block: B:22:0x004e  */
        /* JADX WARN: Code duplicated, block: B:24:0x0054  */
        /* JADX WARN: Code duplicated, block: B:27:0x005c  */
        /* JADX WARN: Code duplicated, block: B:29:0x005f  */
        /* JADX WARN: Code duplicated, block: B:81:0x019f  */
        /* JADX WARN: Code duplicated, block: B:87:0x01cb  */
        /* JADX WARN: Code duplicated, block: B:89:0x01d1  */
        /* JADX WARN: Code duplicated, block: B:98:0x01f6  */
        /* JADX WARN: Code duplicated, block: B:99:0x0204  */
        /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
        public ViewHolder m14531Cixm(int i, boolean z, long j) {
            ViewHolder viewHolderCreateViewHolder;
            boolean z2;
            ViewHolder viewHolder;
            boolean z3;
            boolean zM14518EcrQTnpuWeU;
            ViewGroup.LayoutParams layoutParams;
            LayoutParams layoutParams2;
            int iM13722qkFVOXoB;
            RecyclerView recyclerViewM14226Cixm;
            ViewCacheExtension viewCacheExtension;
            View viewM14582zyhKqkFVOX;
            if (i < 0 || i >= RecyclerView.this.f14257puWeUzyh.m14575EcrQTnpuWeUzy()) {
                throw new IndexOutOfBoundsException("Invalid item position " + i + "(" + i + "). Item count:" + RecyclerView.this.f14257puWeUzyh.m14575EcrQTnpuWeUzy() + RecyclerView.this.m14331VOXoBRSAaYb());
            }
            if (RecyclerView.this.f14257puWeUzyh.m14581oBRSAaY()) {
                viewHolderCreateViewHolder = m14536puWeUzyhK(i);
                if (viewHolderCreateViewHolder != null) {
                    z2 = true;
                }
                if (viewHolderCreateViewHolder == null && (viewHolderCreateViewHolder = m14530qkFVOXoB(i, z)) != null) {
                    if (m14528OXoBRSAa(viewHolderCreateViewHolder)) {
                        z2 = true;
                    } else {
                        if (!z) {
                            viewHolderCreateViewHolder.addFlags(4);
                            if (viewHolderCreateViewHolder.isScrap()) {
                                RecyclerView.this.removeDetachedView(viewHolderCreateViewHolder.itemView, false);
                                viewHolderCreateViewHolder.unScrap();
                            } else if (viewHolderCreateViewHolder.wasReturnedFromScrap()) {
                                viewHolderCreateViewHolder.clearReturnedFromScrapFlag();
                            }
                            m14539LdHgwGPDjtfZsNJM(viewHolderCreateViewHolder);
                        }
                        viewHolderCreateViewHolder = null;
                    }
                }
                if (viewHolderCreateViewHolder == null) {
                    iM13722qkFVOXoB = RecyclerView.this.f14258RSAaY.m13722qkFVOXoB(i);
                    if (iM13722qkFVOXoB >= 0 || iM13722qkFVOXoB >= RecyclerView.this.f14259XoBRSAaYbLdHgw.getItemCount()) {
                        throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i + "(offset:" + iM13722qkFVOXoB + ").state:" + RecyclerView.this.f14257puWeUzyh.m14575EcrQTnpuWeUzy() + RecyclerView.this.m14331VOXoBRSAaYb());
                    }
                    int itemViewType = RecyclerView.this.f14259XoBRSAaYbLdHgw.getItemViewType(iM13722qkFVOXoB);
                    if (RecyclerView.this.f14259XoBRSAaYbLdHgw.hasStableIds() && (viewHolderCreateViewHolder = m14512DjtfZs(RecyclerView.this.f14259XoBRSAaYbLdHgw.getItemId(iM13722qkFVOXoB), itemViewType, z)) != null) {
                        viewHolderCreateViewHolder.mPosition = iM13722qkFVOXoB;
                        z2 = true;
                    }
                    if (viewHolderCreateViewHolder == null && (viewCacheExtension = this.f14369puWeUzyhK) != null && (viewM14582zyhKqkFVOX = viewCacheExtension.m14582zyhKqkFVOX(this, i, itemViewType)) != null) {
                        viewHolderCreateViewHolder = RecyclerView.this.m14305zyhK(viewM14582zyhKqkFVOX);
                        if (viewHolderCreateViewHolder == null) {
                            throw new IllegalArgumentException("getViewForPositionAndType returned a view which does not have a ViewHolder" + RecyclerView.this.m14331VOXoBRSAaYb());
                        }
                        if (viewHolderCreateViewHolder.shouldIgnore()) {
                            throw new IllegalArgumentException("getViewForPositionAndType returned a view that is ignored. You must call stopIgnoring before returning this view." + RecyclerView.this.m14331VOXoBRSAaYb());
                        }
                    }
                    if (viewHolderCreateViewHolder == null) {
                        ViewHolder viewHolderM14508jtfZsNJMlC = m14517lCixm().m14508jtfZsNJMlC(itemViewType);
                        if (viewHolderM14508jtfZsNJMlC != null) {
                            viewHolderM14508jtfZsNJMlC.resetInternal();
                            if (RecyclerView.f14226NJMlC) {
                                m14545OXoBRSAaYbL(viewHolderM14508jtfZsNJMlC);
                            }
                        }
                        viewHolderCreateViewHolder = viewHolderM14508jtfZsNJMlC;
                    }
                    if (viewHolderCreateViewHolder == null) {
                        long nanoTime = RecyclerView.this.getNanoTime();
                        if (j != Long.MAX_VALUE && !this.f14372qkFVOXoBRSAaY.m14500DjtfZs(itemViewType, nanoTime, j)) {
                            return null;
                        }
                        RecyclerView recyclerView = RecyclerView.this;
                        viewHolderCreateViewHolder = recyclerView.f14259XoBRSAaYbLdHgw.createViewHolder(recyclerView, itemViewType);
                        if (RecyclerView.f14230sNJMlCi && (recyclerViewM14226Cixm = RecyclerView.m14226Cixm(viewHolderCreateViewHolder.itemView)) != null) {
                            viewHolderCreateViewHolder.mNestedRecyclerView = new WeakReference<>(recyclerViewM14226Cixm);
                        }
                        this.f14372qkFVOXoBRSAaY.m14510oBRSAaY(itemViewType, RecyclerView.this.getNanoTime() - nanoTime);
                    }
                }
                viewHolder = viewHolderCreateViewHolder;
                z3 = z2;
                if (z3 && !RecyclerView.this.f14257puWeUzyh.m14581oBRSAaY() && viewHolder.hasAnyOfTheFlags(Segment.SIZE)) {
                    viewHolder.setFlags(0, Segment.SIZE);
                    if (RecyclerView.this.f14257puWeUzyh.f14402YbLdHgwGPDjtfZsN) {
                        int iM14361oBRSAaY = ItemAnimator.m14361oBRSAaY(viewHolder) | Buffer.SEGMENTING_THRESHOLD;
                        RecyclerView recyclerView2 = RecyclerView.this;
                        RecyclerView.this.m14295qkFVOXoBRSAaY(viewHolder, recyclerView2.f14238hKqkFVOXoB.m14366lCixm(recyclerView2.f14257puWeUzyh, viewHolder, iM14361oBRSAaY, viewHolder.getUnmodifiedPayloads()));
                    }
                }
                if (RecyclerView.this.f14257puWeUzyh.m14581oBRSAaY() || !viewHolder.isBound()) {
                    if (viewHolder.isBound() || viewHolder.needsUpdate() || viewHolder.isInvalid()) {
                        zM14518EcrQTnpuWeU = m14518EcrQTnpuWeU(viewHolder, RecyclerView.this.f14258RSAaY.m13722qkFVOXoB(i), i, j);
                    }
                    layoutParams = viewHolder.itemView.getLayoutParams();
                    if (layoutParams == null) {
                        layoutParams2 = (LayoutParams) RecyclerView.this.generateDefaultLayoutParams();
                        viewHolder.itemView.setLayoutParams(layoutParams2);
                    } else if (RecyclerView.this.checkLayoutParams(layoutParams)) {
                        layoutParams2 = (LayoutParams) layoutParams;
                    } else {
                        layoutParams2 = (LayoutParams) RecyclerView.this.generateLayoutParams(layoutParams);
                        viewHolder.itemView.setLayoutParams(layoutParams2);
                    }
                    layoutParams2.f14358zyhKqkFVOX = viewHolder;
                    layoutParams2.f14356RSAaYb = !z3 && zM14518EcrQTnpuWeU;
                    return viewHolder;
                }
                viewHolder.mPreLayoutPosition = i;
                zM14518EcrQTnpuWeU = false;
                layoutParams = viewHolder.itemView.getLayoutParams();
                if (layoutParams == null) {
                    layoutParams2 = (LayoutParams) RecyclerView.this.generateDefaultLayoutParams();
                    viewHolder.itemView.setLayoutParams(layoutParams2);
                } else if (RecyclerView.this.checkLayoutParams(layoutParams)) {
                    layoutParams2 = (LayoutParams) RecyclerView.this.generateLayoutParams(layoutParams);
                    viewHolder.itemView.setLayoutParams(layoutParams2);
                } else {
                    layoutParams2 = (LayoutParams) layoutParams;
                }
                layoutParams2.f14358zyhKqkFVOX = viewHolder;
                layoutParams2.f14356RSAaYb = !z3 && zM14518EcrQTnpuWeU;
                return viewHolder;
            }
            viewHolderCreateViewHolder = null;
            z2 = false;
            if (viewHolderCreateViewHolder == null) {
                if (m14528OXoBRSAa(viewHolderCreateViewHolder)) {
                    if (!z) {
                        viewHolderCreateViewHolder.addFlags(4);
                        if (viewHolderCreateViewHolder.isScrap()) {
                            RecyclerView.this.removeDetachedView(viewHolderCreateViewHolder.itemView, false);
                            viewHolderCreateViewHolder.unScrap();
                        } else if (viewHolderCreateViewHolder.wasReturnedFromScrap()) {
                            viewHolderCreateViewHolder.clearReturnedFromScrapFlag();
                        }
                        m14539LdHgwGPDjtfZsNJM(viewHolderCreateViewHolder);
                    }
                    viewHolderCreateViewHolder = null;
                } else {
                    z2 = true;
                }
            }
            if (viewHolderCreateViewHolder == null) {
                iM13722qkFVOXoB = RecyclerView.this.f14258RSAaY.m13722qkFVOXoB(i);
                if (iM13722qkFVOXoB >= 0) {
                }
                throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i + "(offset:" + iM13722qkFVOXoB + ").state:" + RecyclerView.this.f14257puWeUzyh.m14575EcrQTnpuWeUzy() + RecyclerView.this.m14331VOXoBRSAaYb());
            }
            viewHolder = viewHolderCreateViewHolder;
            z3 = z2;
            if (z3) {
                viewHolder.setFlags(0, Segment.SIZE);
                if (RecyclerView.this.f14257puWeUzyh.f14402YbLdHgwGPDjtfZsN) {
                    int iM14361oBRSAaY2 = ItemAnimator.m14361oBRSAaY(viewHolder) | Buffer.SEGMENTING_THRESHOLD;
                    RecyclerView recyclerView3 = RecyclerView.this;
                    RecyclerView.this.m14295qkFVOXoBRSAaY(viewHolder, recyclerView3.f14238hKqkFVOXoB.m14366lCixm(recyclerView3.f14257puWeUzyh, viewHolder, iM14361oBRSAaY2, viewHolder.getUnmodifiedPayloads()));
                }
            }
            if (RecyclerView.this.f14257puWeUzyh.m14581oBRSAaY()) {
                if (viewHolder.isBound()) {
                }
                zM14518EcrQTnpuWeU = m14518EcrQTnpuWeU(viewHolder, RecyclerView.this.f14258RSAaY.m13722qkFVOXoB(i), i, j);
            } else {
                if (viewHolder.isBound()) {
                }
                zM14518EcrQTnpuWeU = m14518EcrQTnpuWeU(viewHolder, RecyclerView.this.f14258RSAaY.m13722qkFVOXoB(i), i, j);
            }
            layoutParams = viewHolder.itemView.getLayoutParams();
            if (layoutParams == null) {
                layoutParams2 = (LayoutParams) RecyclerView.this.generateDefaultLayoutParams();
                viewHolder.itemView.setLayoutParams(layoutParams2);
            } else if (RecyclerView.this.checkLayoutParams(layoutParams)) {
                layoutParams2 = (LayoutParams) RecyclerView.this.generateLayoutParams(layoutParams);
                viewHolder.itemView.setLayoutParams(layoutParams2);
            } else {
                layoutParams2 = (LayoutParams) layoutParams;
            }
            layoutParams2.f14358zyhKqkFVOX = viewHolder;
            layoutParams2.f14356RSAaYb = !z3 && zM14518EcrQTnpuWeU;
            return viewHolder;
        }

        /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
        public void m14532ixm() {
            int size = this.f14368ixm.size();
            for (int i = 0; i < size; i++) {
                ViewHolder viewHolder = (ViewHolder) this.f14368ixm.get(i);
                if (viewHolder != null) {
                    viewHolder.addFlags(6);
                    viewHolder.addChangePayload(null);
                }
            }
            Adapter adapter = RecyclerView.this.f14259XoBRSAaYbLdHgw;
            if (adapter == null || !adapter.hasStableIds()) {
                m14534EcrQTnpuWeUz();
            }
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public void m14533ixm() {
            this.f14370zyhKqkFVOX.clear();
            m14534EcrQTnpuWeUz();
        }

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public void m14534EcrQTnpuWeUz() {
            for (int size = this.f14368ixm.size() - 1; size >= 0; size--) {
                m14519VOXoBRSAa(size);
            }
            this.f14368ixm.clear();
            if (RecyclerView.f14230sNJMlCi) {
                RecyclerView.this.f14293Cixm.m13937EcrQTnpuWeUzy();
            }
        }

        /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
        public void m14535YbLdHgw(int i, int i2) {
            int i3;
            int i4 = i2 + i;
            for (int size = this.f14368ixm.size() - 1; size >= 0; size--) {
                ViewHolder viewHolder = (ViewHolder) this.f14368ixm.get(size);
                if (viewHolder != null && (i3 = viewHolder.mPosition) >= i && i3 < i4) {
                    viewHolder.addFlags(2);
                    m14519VOXoBRSAa(size);
                }
            }
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public ViewHolder m14536puWeUzyhK(int i) {
            int size;
            int iM13722qkFVOXoB;
            ArrayList arrayList = this.f14365EcrQTnpuWeUzy;
            if (arrayList != null && (size = arrayList.size()) != 0) {
                for (int i2 = 0; i2 < size; i2++) {
                    ViewHolder viewHolder = (ViewHolder) this.f14365EcrQTnpuWeUzy.get(i2);
                    if (!viewHolder.wasReturnedFromScrap() && viewHolder.getLayoutPosition() == i) {
                        viewHolder.addFlags(32);
                        return viewHolder;
                    }
                }
                if (RecyclerView.this.f14259XoBRSAaYbLdHgw.hasStableIds() && (iM13722qkFVOXoB = RecyclerView.this.f14258RSAaY.m13722qkFVOXoB(i)) > 0 && iM13722qkFVOXoB < RecyclerView.this.f14259XoBRSAaYbLdHgw.getItemCount()) {
                    long itemId = RecyclerView.this.f14259XoBRSAaYbLdHgw.getItemId(iM13722qkFVOXoB);
                    for (int i3 = 0; i3 < size; i3++) {
                        ViewHolder viewHolder2 = (ViewHolder) this.f14365EcrQTnpuWeUzy.get(i3);
                        if (!viewHolder2.wasReturnedFromScrap() && viewHolder2.getItemId() == itemId) {
                            viewHolder2.addFlags(32);
                            return viewHolder2;
                        }
                    }
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m14537zyhKqkFVOX(ViewHolder viewHolder, boolean z) {
            RecyclerView.m14224OXoBRSAaYbL(viewHolder);
            View view = viewHolder.itemView;
            RecyclerViewAccessibilityDelegate recyclerViewAccessibilityDelegate = RecyclerView.this.f14288qkFVOXoBRSAaY;
            if (recyclerViewAccessibilityDelegate != null) {
                AccessibilityDelegateCompat accessibilityDelegateCompatM14591zyhKq = recyclerViewAccessibilityDelegate.m14591zyhKq();
                ViewCompat.m4955kFVOXoBRSAaY(view, accessibilityDelegateCompatM14591zyhKq instanceof RecyclerViewAccessibilityDelegate.ItemDelegate ? ((RecyclerViewAccessibilityDelegate.ItemDelegate) accessibilityDelegateCompatM14591zyhKq).m14593zyhKq(view) : null);
            }
            if (z) {
                m14544qkFVOXoBRSAaY(viewHolder);
            }
            viewHolder.mBindingAdapter = null;
            viewHolder.mOwnerRecyclerView = null;
            m14517lCixm().m14503lCixm(viewHolder);
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public List m14538YbLdHgwGPDjtfZsN() {
            return this.f14366RSAaYb;
        }

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public void m14539LdHgwGPDjtfZsNJM(ViewHolder viewHolder) {
            boolean z;
            boolean z2 = false;
            boolean z3 = true;
            if (viewHolder.isScrap() || viewHolder.itemView.getParent() != null) {
                StringBuilder sb = new StringBuilder();
                sb.append("Scrapped or attached views may not be recycled. isScrap:");
                sb.append(viewHolder.isScrap());
                sb.append(" isAttached:");
                sb.append(viewHolder.itemView.getParent() != null);
                sb.append(RecyclerView.this.m14331VOXoBRSAaYb());
                throw new IllegalArgumentException(sb.toString());
            }
            if (viewHolder.isTmpDetached()) {
                throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + viewHolder + RecyclerView.this.m14331VOXoBRSAaYb());
            }
            if (viewHolder.shouldIgnore()) {
                throw new IllegalArgumentException("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle." + RecyclerView.this.m14331VOXoBRSAaYb());
            }
            boolean zDoesTransientStatePreventRecycling = viewHolder.doesTransientStatePreventRecycling();
            Adapter adapter = RecyclerView.this.f14259XoBRSAaYbLdHgw;
            if ((adapter != null && zDoesTransientStatePreventRecycling && adapter.onFailedToRecycleView(viewHolder)) || viewHolder.isRecyclable()) {
                if (this.f14371jtfZsNJMlC <= 0 || viewHolder.hasAnyOfTheFlags(526)) {
                    z = false;
                } else {
                    int size = this.f14368ixm.size();
                    if (size >= this.f14371jtfZsNJMlC && size > 0) {
                        m14519VOXoBRSAa(0);
                        size--;
                    }
                    if (RecyclerView.f14230sNJMlCi && size > 0 && !RecyclerView.this.f14293Cixm.m13938RSAaYb(viewHolder.mPosition)) {
                        int i = size - 1;
                        while (i >= 0) {
                            if (!RecyclerView.this.f14293Cixm.m13938RSAaYb(((ViewHolder) this.f14368ixm.get(i)).mPosition)) {
                                break;
                            } else {
                                i--;
                            }
                        }
                        size = i + 1;
                    }
                    this.f14368ixm.add(size, viewHolder);
                    z = true;
                }
                if (z) {
                    z3 = false;
                } else {
                    m14537zyhKqkFVOX(viewHolder, true);
                }
                z2 = z;
            } else {
                z3 = false;
            }
            RecyclerView.this.f14301jtfZsNJMlC.m14757zyhKqkFVOX(viewHolder);
            if (z2 || z3 || !zDoesTransientStatePreventRecycling) {
                return;
            }
            viewHolder.mBindingAdapter = null;
            viewHolder.mOwnerRecyclerView = null;
        }

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public View m14540zyhKq(int i) {
            return ((ViewHolder) this.f14370zyhKqkFVOX.get(i)).itemView;
        }

        /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
        public void m14541AaYbLdHgwGPDjtfZ(Adapter adapter, Adapter adapter2, boolean z) {
            m14533ixm();
            m14517lCixm().m14505puWeUzyhK(adapter, adapter2, z);
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public int m14542jtfZsNJMlC(int i) {
            if (i >= 0 && i < RecyclerView.this.f14257puWeUzyh.m14575EcrQTnpuWeUzy()) {
                return !RecyclerView.this.f14257puWeUzyh.m14581oBRSAaY() ? i : RecyclerView.this.f14258RSAaY.m13722qkFVOXoB(i);
            }
            throw new IndexOutOfBoundsException("invalid position " + i + ". State item count is " + RecyclerView.this.f14257puWeUzyh.m14575EcrQTnpuWeUzy() + RecyclerView.this.m14331VOXoBRSAaYb());
        }

        /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
        public void m14543xm(int i, int i2) {
            int i3;
            int i4;
            int i5;
            int i6;
            if (i < i2) {
                i3 = -1;
                i5 = i;
                i4 = i2;
            } else {
                i3 = 1;
                i4 = i;
                i5 = i2;
            }
            int size = this.f14368ixm.size();
            for (int i7 = 0; i7 < size; i7++) {
                ViewHolder viewHolder = (ViewHolder) this.f14368ixm.get(i7);
                if (viewHolder != null && (i6 = viewHolder.mPosition) >= i5 && i6 <= i4) {
                    if (i6 == i) {
                        viewHolder.offsetPosition(i2 - i, false);
                    } else {
                        viewHolder.offsetPosition(i3, false);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public void m14544qkFVOXoBRSAaY(ViewHolder viewHolder) {
            RecyclerListener recyclerListener = RecyclerView.this.f14271OXoBRSAa;
            if (recyclerListener != null) {
                recyclerListener.m14550zyhKqkFVOX(viewHolder);
            }
            int size = RecyclerView.this.f14283YbLdHgw.size();
            for (int i = 0; i < size; i++) {
                ((RecyclerListener) RecyclerView.this.f14283YbLdHgw.get(i)).m14550zyhKqkFVOX(viewHolder);
            }
            Adapter adapter = RecyclerView.this.f14259XoBRSAaYbLdHgw;
            if (adapter != null) {
                adapter.onViewRecycled(viewHolder);
            }
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f14257puWeUzyh != null) {
                recyclerView.f14301jtfZsNJMlC.m14757zyhKqkFVOX(viewHolder);
            }
        }

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public final void m14545OXoBRSAaYbL(ViewHolder viewHolder) {
            View view = viewHolder.itemView;
            if (view instanceof ViewGroup) {
                m14546zyhKqkFVOX((ViewGroup) view, false);
            }
        }

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public final void m14546zyhKqkFVOX(ViewGroup viewGroup, boolean z) {
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt instanceof ViewGroup) {
                    m14546zyhKqkFVOX((ViewGroup) childAt, true);
                }
            }
            if (z) {
                if (viewGroup.getVisibility() == 4) {
                    viewGroup.setVisibility(0);
                    viewGroup.setVisibility(4);
                } else {
                    int visibility = viewGroup.getVisibility();
                    viewGroup.setVisibility(4);
                    viewGroup.setVisibility(visibility);
                }
            }
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public void m14547oBRSAaY() {
            this.f14370zyhKqkFVOX.clear();
            ArrayList arrayList = this.f14365EcrQTnpuWeUzy;
            if (arrayList != null) {
                arrayList.clear();
            }
        }

        /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
        public void m14548jtfZsNJMlC(View view) {
            ViewHolder viewHolderM14220Cixm = RecyclerView.m14220Cixm(view);
            if (!viewHolderM14220Cixm.hasAnyOfTheFlags(12) && viewHolderM14220Cixm.isUpdated() && !RecyclerView.this.m14246EcrQTnpuWeU(viewHolderM14220Cixm)) {
                if (this.f14365EcrQTnpuWeUzy == null) {
                    this.f14365EcrQTnpuWeUzy = new ArrayList();
                }
                viewHolderM14220Cixm.setScrapContainer(this, true);
                this.f14365EcrQTnpuWeUzy.add(viewHolderM14220Cixm);
                return;
            }
            if (!viewHolderM14220Cixm.isInvalid() || viewHolderM14220Cixm.isRemoved() || RecyclerView.this.f14259XoBRSAaYbLdHgw.hasStableIds()) {
                viewHolderM14220Cixm.setScrapContainer(this, false);
                this.f14370zyhKqkFVOX.add(viewHolderM14220Cixm);
            } else {
                throw new IllegalArgumentException("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool." + RecyclerView.this.m14331VOXoBRSAaYb());
            }
        }

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public void m14549hKqkFVOX(View view) {
            ViewHolder viewHolderM14220Cixm = RecyclerView.m14220Cixm(view);
            viewHolderM14220Cixm.mScrapContainer = null;
            viewHolderM14220Cixm.mInChangeScrap = false;
            viewHolderM14220Cixm.clearReturnedFromScrapFlag();
            m14539LdHgwGPDjtfZsNJM(viewHolderM14220Cixm);
        }
    }

    public interface RecyclerListener {
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        void m14550zyhKqkFVOX(ViewHolder viewHolder);
    }

    public class RecyclerViewDataObserver extends AdapterDataObserver {
        public RecyclerViewDataObserver() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onChanged() {
            RecyclerView.this.m14286RSAaYbLdHgwGP(null);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f14257puWeUzyh.f14405qkFVOXoBRSAaY = true;
            recyclerView.m14307npuWeUzy(true);
            if (RecyclerView.this.f14258RSAaY.m13716EcrQTnpuWeU()) {
                return;
            }
            RecyclerView.this.requestLayout();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeChanged(int i, int i2, Object obj) {
            RecyclerView.this.m14286RSAaYbLdHgwGP(null);
            if (RecyclerView.this.f14258RSAaY.m13734OXoBRSAaYbL(i, i2, obj)) {
                m14551zyhKqkFVOX();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeInserted(int i, int i2) {
            RecyclerView.this.m14286RSAaYbLdHgwGP(null);
            if (RecyclerView.this.f14258RSAaY.m13720DjtfZsNJMl(i, i2)) {
                m14551zyhKqkFVOX();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeMoved(int i, int i2, int i3) {
            RecyclerView.this.m14286RSAaYbLdHgwGP(null);
            if (RecyclerView.this.f14258RSAaY.m13723ixm(i, i2, i3)) {
                m14551zyhKqkFVOX();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onItemRangeRemoved(int i, int i2) {
            RecyclerView.this.m14286RSAaYbLdHgwGP(null);
            if (RecyclerView.this.f14258RSAaY.m13718lCixm(i, i2)) {
                m14551zyhKqkFVOX();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
        public void onStateRestorationPolicyChanged() {
            Adapter adapter;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f14253VOXoBRSAa == null || (adapter = recyclerView.f14259XoBRSAaYbLdHgw) == null || !adapter.canRestoreState()) {
                return;
            }
            RecyclerView.this.requestLayout();
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m14551zyhKqkFVOX() {
            if (RecyclerView.f14231DjtfZsNJ) {
                RecyclerView recyclerView = RecyclerView.this;
                if (recyclerView.f14251zyhKq && recyclerView.f14276sNJMlCixm) {
                    ViewCompat.m4928vIEcrQTnpuWeU(recyclerView, recyclerView.f14240lCixm);
                    return;
                }
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            recyclerView2.f14281YbLdHgwG = true;
            recyclerView2.requestLayout();
        }
    }

    public static class SimpleOnItemTouchListener implements OnItemTouchListener {
        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
        public boolean mo13912ixm(RecyclerView recyclerView, MotionEvent motionEvent) {
            return false;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
        public void mo13914zyhKqkFVOX(RecyclerView recyclerView, MotionEvent motionEvent) {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
        public void mo13922oBRSAaY(boolean z) {
        }
    }

    public static abstract class SmoothScroller {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public RecyclerView f14376EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public boolean f14377RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public LayoutManager f14378ixm;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public boolean f14379puWeUzyhK;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public View f14381jtfZsNJMlC;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public boolean f14383oBRSAaY;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int f14380zyhKqkFVOX = -1;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public final Action f14382qkFVOXoBRSAaY = new Action(0, 0);

        public static class Action {

            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public int f14384EcrQTnpuWeUzy;

            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
            public int f14385RSAaYb;

            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
            public int f14386ixm;

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public int f14387zyhKqkFVOX;

            /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
            public boolean f14388jtfZsNJMlC;

            /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
            public int f14389qkFVOXoBRSAaY;

            /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
            public Interpolator f14390oBRSAaY;

            public Action(int i, int i2) {
                this(i, i2, BRSAaYbLdHgw.MUTABLE_FLAG_MASK, null);
            }

            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public void m14570EcrQTnpuWeUzy(int i) {
                this.f14385RSAaYb = i;
            }

            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
            public void m14571RSAaYb(int i, int i2, int i3, Interpolator interpolator) {
                this.f14387zyhKqkFVOX = i;
                this.f14384EcrQTnpuWeUzy = i2;
                this.f14386ixm = i3;
                this.f14390oBRSAaY = interpolator;
                this.f14388jtfZsNJMlC = true;
            }

            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
            public void m14572ixm(RecyclerView recyclerView) {
                int i = this.f14385RSAaYb;
                if (i >= 0) {
                    this.f14385RSAaYb = -1;
                    recyclerView.m14327Cixm(i);
                    this.f14388jtfZsNJMlC = false;
                } else {
                    if (!this.f14388jtfZsNJMlC) {
                        this.f14389qkFVOXoBRSAaY = 0;
                        return;
                    }
                    m14574oBRSAaY();
                    recyclerView.f14246LdHgwGPDj.m14588oBRSAaY(this.f14387zyhKqkFVOX, this.f14384EcrQTnpuWeUzy, this.f14386ixm, this.f14390oBRSAaY);
                    int i2 = this.f14389qkFVOXoBRSAaY + 1;
                    this.f14389qkFVOXoBRSAaY = i2;
                    if (i2 > 10) {
                        Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
                    }
                    this.f14388jtfZsNJMlC = false;
                }
            }

            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public boolean m14573zyhKqkFVOX() {
                return this.f14385RSAaYb >= 0;
            }

            /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
            public final void m14574oBRSAaY() {
                if (this.f14390oBRSAaY != null && this.f14386ixm < 1) {
                    throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
                }
                if (this.f14386ixm < 1) {
                    throw new IllegalStateException("Scroll duration must be a positive number");
                }
            }

            public Action(int i, int i2, int i3, Interpolator interpolator) {
                this.f14385RSAaYb = -1;
                this.f14388jtfZsNJMlC = false;
                this.f14389qkFVOXoBRSAaY = 0;
                this.f14387zyhKqkFVOX = i;
                this.f14384EcrQTnpuWeUzy = i2;
                this.f14386ixm = i3;
                this.f14390oBRSAaY = interpolator;
            }
        }

        public interface ScrollVectorProvider {
            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
            PointF mo14095ixm(int i);
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public View m14556EcrQTnpuWeUzy(int i) {
            return this.f14376EcrQTnpuWeUzy.f14263eUzyhK.mo14094Cixm(i);
        }

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs */
        public abstract void mo14144DjtfZs(int i, int i2, State state, Action action);

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int m14557RSAaYb(View view) {
            return this.f14376EcrQTnpuWeUzy.m14269SAaYbLdH(view);
        }

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public void m14558fZsNJMl(int i, int i2) {
            PointF pointFMo14563zyhKqkFVOX;
            RecyclerView recyclerView = this.f14376EcrQTnpuWeUzy;
            if (this.f14380zyhKqkFVOX == -1 || recyclerView == null) {
                m14567OXoBRSAaYbL();
            }
            if (this.f14377RSAaYb && this.f14381jtfZsNJMlC == null && this.f14378ixm != null && (pointFMo14563zyhKqkFVOX = mo14563zyhKqkFVOX(this.f14380zyhKqkFVOX)) != null) {
                float f = pointFMo14563zyhKqkFVOX.x;
                if (f != 0.0f || pointFMo14563zyhKqkFVOX.y != 0.0f) {
                    recyclerView.m14248xb6ca75cb((int) Math.signum(f), (int) Math.signum(pointFMo14563zyhKqkFVOX.y), null);
                }
            }
            this.f14377RSAaYb = false;
            View view = this.f14381jtfZsNJMlC;
            if (view != null) {
                if (m14557RSAaYb(view) == this.f14380zyhKqkFVOX) {
                    mo14150RSAaYbLdHgwGP(this.f14381jtfZsNJMlC, recyclerView.f14257puWeUzyh, this.f14382qkFVOXoBRSAaY);
                    this.f14382qkFVOXoBRSAaY.m14572ixm(recyclerView);
                    m14567OXoBRSAaYbL();
                } else {
                    Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                    this.f14381jtfZsNJMlC = null;
                }
            }
            if (this.f14383oBRSAaY) {
                mo14144DjtfZs(i, i2, recyclerView.f14257puWeUzyh, this.f14382qkFVOXoBRSAaY);
                boolean zM14573zyhKqkFVOX = this.f14382qkFVOXoBRSAaY.m14573zyhKqkFVOX();
                this.f14382qkFVOXoBRSAaY.m14572ixm(recyclerView);
                if (zM14573zyhKqkFVOX && this.f14383oBRSAaY) {
                    this.f14377RSAaYb = true;
                    recyclerView.f14246LdHgwGPDj.m14584RSAaYb();
                }
            }
        }

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public void m14559EcrQTnpuWeU(int i) {
            this.f14380zyhKqkFVOX = i;
        }

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public void m14560lCixm(PointF pointF) {
            float f = pointF.x;
            float f2 = pointF.y;
            float fSqrt = (float) Math.sqrt((f * f) + (f2 * f2));
            pointF.x /= fSqrt;
            pointF.y /= fSqrt;
        }

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP */
        public abstract void mo14150RSAaYbLdHgwGP(View view, State state, Action action);

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í */
        public abstract void mo14151qkFVOXoB();

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int m14561ixm() {
            return this.f14376EcrQTnpuWeUzy.f14263eUzyhK.m14473VOXoBRSAaYb();
        }

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public boolean m14562puWeUzyhK() {
            return this.f14383oBRSAaY;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public PointF mo14563zyhKqkFVOX(int i) {
            Object objM14569oBRSAaY = m14569oBRSAaY();
            if (objM14569oBRSAaY instanceof ScrollVectorProvider) {
                return ((ScrollVectorProvider) objM14569oBRSAaY).mo14095ixm(i);
            }
            Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + ScrollVectorProvider.class.getCanonicalName());
            return null;
        }

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public void m14564YbLdHgwGPDjtfZsN(View view) {
            if (m14557RSAaYb(view) == m14565jtfZsNJMlC()) {
                this.f14381jtfZsNJMlC = view;
            }
        }

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q */
        public abstract void mo14155zyhKq();

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public int m14565jtfZsNJMlC() {
            return this.f14380zyhKqkFVOX;
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public boolean m14566qkFVOXoBRSAaY() {
            return this.f14377RSAaYb;
        }

        /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
        public final void m14567OXoBRSAaYbL() {
            if (this.f14383oBRSAaY) {
                this.f14383oBRSAaY = false;
                mo14155zyhKq();
                this.f14376EcrQTnpuWeUzy.f14257puWeUzyh.f14401zyhKqkFVOX = -1;
                this.f14381jtfZsNJMlC = null;
                this.f14380zyhKqkFVOX = -1;
                this.f14377RSAaYb = false;
                this.f14378ixm.m14428npuWeUzy(this);
                this.f14378ixm = null;
                this.f14376EcrQTnpuWeUzy = null;
            }
        }

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public void m14568zyhKqkFVOX(RecyclerView recyclerView, LayoutManager layoutManager) {
            recyclerView.f14246LdHgwGPDj.m14587jtfZsNJMlC();
            if (this.f14379puWeUzyhK) {
                Log.w("RecyclerView", "An instance of " + getClass().getSimpleName() + " was started more than once. Each instance of" + getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
            }
            this.f14376EcrQTnpuWeUzy = recyclerView;
            this.f14378ixm = layoutManager;
            int i = this.f14380zyhKqkFVOX;
            if (i == -1) {
                throw new IllegalArgumentException("Invalid target position");
            }
            recyclerView.f14257puWeUzyh.f14401zyhKqkFVOX = i;
            this.f14383oBRSAaY = true;
            this.f14377RSAaYb = true;
            this.f14381jtfZsNJMlC = m14556EcrQTnpuWeUzy(m14565jtfZsNJMlC());
            mo14151qkFVOXoB();
            this.f14376EcrQTnpuWeUzy.f14246LdHgwGPDj.m14584RSAaYb();
            this.f14379puWeUzyhK = true;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public LayoutManager m14569oBRSAaY() {
            return this.f14378ixm;
        }
    }

    public static class State {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public SparseArray f14391EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
        public int f14395EcrQTnpuWeU;

        /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
        public int f14397RSAaYbLdHgwGP;

        /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
        public int f14398qkFVOXoB;

        /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
        public long f14403zyhKq;

        /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
        public int f14406zyhKqkFVOX;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int f14401zyhKqkFVOX = -1;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int f14399ixm = 0;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public int f14393RSAaYb = 0;

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public int f14407oBRSAaY = 1;

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public int f14404jtfZsNJMlC = 0;

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public boolean f14405qkFVOXoBRSAaY = false;

        /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
        public boolean f14400puWeUzyhK = false;

        /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
        public boolean f14396lCixm = false;

        /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
        public boolean f14394fZsNJMl = false;

        /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
        public boolean f14402YbLdHgwGPDjtfZsN = false;

        /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
        public boolean f14392DjtfZs = false;

        public String toString() {
            return "State{mTargetPosition=" + this.f14401zyhKqkFVOX + ", mData=" + this.f14391EcrQTnpuWeUzy + ", mItemCount=" + this.f14404jtfZsNJMlC + ", mIsMeasuring=" + this.f14394fZsNJMl + ", mPreviousLayoutItemCount=" + this.f14399ixm + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.f14393RSAaYb + ", mStructureChanged=" + this.f14405qkFVOXoBRSAaY + ", mInPreLayout=" + this.f14400puWeUzyhK + ", mRunSimpleAnimations=" + this.f14402YbLdHgwGPDjtfZsN + ", mRunPredictiveAnimations=" + this.f14392DjtfZs + '}';
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public int m14575EcrQTnpuWeUzy() {
            return this.f14400puWeUzyhK ? this.f14399ixm - this.f14393RSAaYb : this.f14404jtfZsNJMlC;
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public boolean m14576RSAaYb() {
            return this.f14401zyhKqkFVOX != -1;
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public int m14577ixm() {
            return this.f14401zyhKqkFVOX;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public void m14578zyhKqkFVOX(int i) {
            if ((this.f14407oBRSAaY & i) != 0) {
                return;
            }
            throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i) + " but it is " + Integer.toBinaryString(this.f14407oBRSAaY));
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public void m14579jtfZsNJMlC(Adapter adapter) {
            this.f14407oBRSAaY = 1;
            this.f14404jtfZsNJMlC = adapter.getItemCount();
            this.f14400puWeUzyhK = false;
            this.f14396lCixm = false;
            this.f14394fZsNJMl = false;
        }

        /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
        public boolean m14580qkFVOXoBRSAaY() {
            return this.f14392DjtfZs;
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public boolean m14581oBRSAaY() {
            return this.f14400puWeUzyhK;
        }
    }

    public static abstract class ViewCacheExtension {
        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public abstract View m14582zyhKqkFVOX(Recycler recycler, int i, int i2);
    }

    public class ViewFlinger implements Runnable {

        /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
        public OverScroller f14408VOXoBRSAa;

        /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
        public Interpolator f14409RSAaY;

        /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
        public int f14411EcrQTnpuWeUz;

        /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
        public boolean f14412LdHgwGPDjtfZsNJM;

        /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
        public boolean f14413jtfZsNJMlC;

        /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
        public int f14414hKqkFVOX;

        public ViewFlinger() {
            Interpolator interpolator = RecyclerView.f14228xb182ba07;
            this.f14409RSAaY = interpolator;
            this.f14412LdHgwGPDjtfZsNJM = false;
            this.f14413jtfZsNJMlC = false;
            this.f14408VOXoBRSAa = new OverScroller(RecyclerView.this.getContext(), interpolator);
        }

        @Override // java.lang.Runnable
        public void run() {
            int i;
            int i2;
            int i3;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f14263eUzyhK == null) {
                m14587jtfZsNJMlC();
                return;
            }
            this.f14413jtfZsNJMlC = false;
            this.f14412LdHgwGPDjtfZsNJM = true;
            recyclerView.m14267lCixm();
            OverScroller overScroller = this.f14408VOXoBRSAa;
            if (overScroller.computeScrollOffset()) {
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                int i4 = currX - this.f14414hKqkFVOX;
                int i5 = currY - this.f14411EcrQTnpuWeUz;
                this.f14414hKqkFVOX = currX;
                this.f14411EcrQTnpuWeUz = currY;
                RecyclerView recyclerView2 = RecyclerView.this;
                int[] iArr = recyclerView2.f14265TnpuWeUzyhK;
                iArr[0] = 0;
                iArr[1] = 0;
                if (recyclerView2.m14239lCixm(i4, i5, iArr, null, 1)) {
                    int[] iArr2 = RecyclerView.this.f14265TnpuWeUzyhK;
                    i4 -= iArr2[0];
                    i5 -= iArr2[1];
                }
                if (RecyclerView.this.getOverScrollMode() != 2) {
                    RecyclerView.this.m14294ixm(i4, i5);
                }
                RecyclerView recyclerView3 = RecyclerView.this;
                if (recyclerView3.f14259XoBRSAaYbLdHgw != null) {
                    int[] iArr3 = recyclerView3.f14265TnpuWeUzyhK;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    recyclerView3.m14248xb6ca75cb(i4, i5, iArr3);
                    RecyclerView recyclerView4 = RecyclerView.this;
                    int[] iArr4 = recyclerView4.f14265TnpuWeUzyhK;
                    int i6 = iArr4[0];
                    int i7 = iArr4[1];
                    i4 -= i6;
                    i5 -= i7;
                    SmoothScroller smoothScroller = recyclerView4.f14263eUzyhK.f14345qkFVOXoBRSAaY;
                    if (smoothScroller != null && !smoothScroller.m14566qkFVOXoBRSAaY() && smoothScroller.m14562puWeUzyhK()) {
                        int iM14575EcrQTnpuWeUzy = RecyclerView.this.f14257puWeUzyh.m14575EcrQTnpuWeUzy();
                        if (iM14575EcrQTnpuWeUzy == 0) {
                            smoothScroller.m14567OXoBRSAaYbL();
                        } else if (smoothScroller.m14565jtfZsNJMlC() >= iM14575EcrQTnpuWeUzy) {
                            smoothScroller.m14559EcrQTnpuWeU(iM14575EcrQTnpuWeUzy - 1);
                            smoothScroller.m14558fZsNJMl(i6, i7);
                        } else {
                            smoothScroller.m14558fZsNJMl(i6, i7);
                        }
                    }
                    i2 = i7;
                    i = i6;
                } else {
                    i = 0;
                    i2 = 0;
                }
                int i8 = i4;
                int i9 = i5;
                if (!RecyclerView.this.f14248OXoBRS.isEmpty()) {
                    RecyclerView.this.invalidate();
                }
                RecyclerView recyclerView5 = RecyclerView.this;
                int[] iArr5 = recyclerView5.f14265TnpuWeUzyhK;
                iArr5[0] = 0;
                iArr5[1] = 0;
                recyclerView5.m14273ZsNJMlCixm(i, i2, i8, i9, null, 1, iArr5);
                RecyclerView recyclerView6 = RecyclerView.this;
                int[] iArr6 = recyclerView6.f14265TnpuWeUzyhK;
                int i10 = i8 - iArr6[0];
                int i11 = i9 - iArr6[1];
                if (i != 0 || i2 != 0) {
                    recyclerView6.m14292Cixm(i, i2);
                }
                if (!RecyclerView.this.awakenScrollBars()) {
                    RecyclerView.this.invalidate();
                }
                boolean z = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i10 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i11 != 0));
                SmoothScroller smoothScroller2 = RecyclerView.this.f14263eUzyhK.f14345qkFVOXoBRSAaY;
                if ((smoothScroller2 == null || !smoothScroller2.m14566qkFVOXoBRSAaY()) && z) {
                    if (RecyclerView.this.getOverScrollMode() != 2) {
                        int currVelocity = (int) overScroller.getCurrVelocity();
                        if (i10 < 0) {
                            i3 = -currVelocity;
                        } else {
                            i3 = i10 > 0 ? currVelocity : 0;
                        }
                        if (i11 < 0) {
                            currVelocity = -currVelocity;
                        } else if (i11 <= 0) {
                            currVelocity = 0;
                        }
                        RecyclerView.this.m14304zyhKqkFVOX(i3, currVelocity);
                    }
                    if (RecyclerView.f14230sNJMlCi) {
                        RecyclerView.this.f14293Cixm.m13937EcrQTnpuWeUzy();
                    }
                } else {
                    m14584RSAaYb();
                    RecyclerView recyclerView7 = RecyclerView.this;
                    GapWorker gapWorker = recyclerView7.f14295HgwGPDjtfZsNJMl;
                    if (gapWorker != null) {
                        gapWorker.m13934jtfZsNJMlC(recyclerView7, i, i2);
                    }
                }
            }
            SmoothScroller smoothScroller3 = RecyclerView.this.f14263eUzyhK.f14345qkFVOXoBRSAaY;
            if (smoothScroller3 != null && smoothScroller3.m14566qkFVOXoBRSAaY()) {
                smoothScroller3.m14558fZsNJMl(0, 0);
            }
            this.f14412LdHgwGPDjtfZsNJM = false;
            if (this.f14413jtfZsNJMlC) {
                m14585ixm();
            } else {
                RecyclerView.this.setScrollState(0);
                RecyclerView.this.m14284sNJMlCixm(1);
            }
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void m14583EcrQTnpuWeUzy(int i, int i2) {
            RecyclerView.this.setScrollState(2);
            this.f14411EcrQTnpuWeUz = 0;
            this.f14414hKqkFVOX = 0;
            Interpolator interpolator = this.f14409RSAaY;
            Interpolator interpolator2 = RecyclerView.f14228xb182ba07;
            if (interpolator != interpolator2) {
                this.f14409RSAaY = interpolator2;
                this.f14408VOXoBRSAa = new OverScroller(RecyclerView.this.getContext(), interpolator2);
            }
            this.f14408VOXoBRSAa.fling(0, 0, i, i2, BRSAaYbLdHgw.MUTABLE_FLAG_MASK, Integer.MAX_VALUE, BRSAaYbLdHgw.MUTABLE_FLAG_MASK, Integer.MAX_VALUE);
            m14584RSAaYb();
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public void m14584RSAaYb() {
            if (this.f14412LdHgwGPDjtfZsNJM) {
                this.f14413jtfZsNJMlC = true;
            } else {
                m14585ixm();
            }
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public final void m14585ixm() {
            RecyclerView.this.removeCallbacks(this);
            ViewCompat.m4928vIEcrQTnpuWeU(RecyclerView.this, this);
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final int m14586zyhKqkFVOX(int i, int i2) {
            int iAbs = Math.abs(i);
            int iAbs2 = Math.abs(i2);
            boolean z = iAbs > iAbs2;
            RecyclerView recyclerView = RecyclerView.this;
            int width = z ? recyclerView.getWidth() : recyclerView.getHeight();
            if (!z) {
                iAbs = iAbs2;
            }
            return Math.min((int) (((iAbs / width) + 1.0f) * 300.0f), 2000);
        }

        /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ, reason: contains not printable characters */
        public void m14587jtfZsNJMlC() {
            RecyclerView.this.removeCallbacks(this);
            this.f14408VOXoBRSAa.abortAnimation();
        }

        /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY, reason: contains not printable characters */
        public void m14588oBRSAaY(int i, int i2, int i3, Interpolator interpolator) {
            if (i3 == Integer.MIN_VALUE) {
                i3 = m14586zyhKqkFVOX(i, i2);
            }
            int i4 = i3;
            if (interpolator == null) {
                interpolator = RecyclerView.f14228xb182ba07;
            }
            if (this.f14409RSAaY != interpolator) {
                this.f14409RSAaY = interpolator;
                this.f14408VOXoBRSAa = new OverScroller(RecyclerView.this.getContext(), interpolator);
            }
            this.f14411EcrQTnpuWeUz = 0;
            this.f14414hKqkFVOX = 0;
            RecyclerView.this.setScrollState(2);
            this.f14408VOXoBRSAa.startScroll(0, 0, i, i2, i4);
            m14584RSAaYb();
        }
    }

    public static abstract class ViewHolder {
        static final int FLAG_ADAPTER_FULLUPDATE = 1024;
        static final int FLAG_ADAPTER_POSITION_UNKNOWN = 512;
        static final int FLAG_APPEARED_IN_PRE_LAYOUT = 4096;
        static final int FLAG_BOUNCED_FROM_HIDDEN_LIST = 8192;
        static final int FLAG_BOUND = 1;
        static final int FLAG_IGNORE = 128;
        static final int FLAG_INVALID = 4;
        static final int FLAG_MOVED = 2048;
        static final int FLAG_NOT_RECYCLABLE = 16;
        static final int FLAG_REMOVED = 8;
        static final int FLAG_RETURNED_FROM_SCRAP = 32;
        static final int FLAG_TMP_DETACHED = 256;
        static final int FLAG_UPDATE = 2;
        private static final List<Object> FULLUPDATE_PAYLOADS = Collections.EMPTY_LIST;
        static final int PENDING_ACCESSIBILITY_STATE_NOT_SET = -1;
        public final View itemView;
        Adapter<? extends ViewHolder> mBindingAdapter;
        int mFlags;
        WeakReference<RecyclerView> mNestedRecyclerView;
        RecyclerView mOwnerRecyclerView;
        int mPosition = -1;
        int mOldPosition = -1;
        long mItemId = -1;
        int mItemViewType = -1;
        int mPreLayoutPosition = -1;
        ViewHolder mShadowedHolder = null;
        ViewHolder mShadowingHolder = null;
        List<Object> mPayloads = null;
        List<Object> mUnmodifiedPayloads = null;
        private int mIsRecyclableCount = 0;
        Recycler mScrapContainer = null;
        boolean mInChangeScrap = false;
        private int mWasImportantForAccessibilityBeforeHidden = 0;
        int mPendingAccessibilityState = -1;

        public ViewHolder(View view) {
            if (view == null) {
                throw new IllegalArgumentException("itemView may not be null");
            }
            this.itemView = view;
        }

        public void addChangePayload(Object obj) {
            if (obj == null) {
                addFlags(1024);
            } else if ((1024 & this.mFlags) == 0) {
                m14589zyhKqkFVOX();
                this.mPayloads.add(obj);
            }
        }

        public void addFlags(int i) {
            this.mFlags = i | this.mFlags;
        }

        public void clearOldPosition() {
            this.mOldPosition = -1;
            this.mPreLayoutPosition = -1;
        }

        public void clearPayload() {
            List<Object> list = this.mPayloads;
            if (list != null) {
                list.clear();
            }
            this.mFlags &= -1025;
        }

        public void clearReturnedFromScrapFlag() {
            this.mFlags &= -33;
        }

        public void clearTmpDetachFlag() {
            this.mFlags &= -257;
        }

        public boolean doesTransientStatePreventRecycling() {
            return (this.mFlags & 16) == 0 && ViewCompat.m4977YbLdHgw(this.itemView);
        }

        public void flagRemovedAndOffsetPosition(int i, int i2, boolean z) {
            addFlags(8);
            offsetPosition(i2, z);
            this.mPosition = i;
        }

        public final int getAbsoluteAdapterPosition() {
            RecyclerView recyclerView = this.mOwnerRecyclerView;
            if (recyclerView == null) {
                return -1;
            }
            return recyclerView.m14287Cixm(this);
        }

        @Deprecated
        public final int getAdapterPosition() {
            return getBindingAdapterPosition();
        }

        public final Adapter<? extends ViewHolder> getBindingAdapter() {
            return this.mBindingAdapter;
        }

        public final int getBindingAdapterPosition() {
            RecyclerView recyclerView;
            Adapter adapter;
            int iM14287Cixm;
            if (this.mBindingAdapter == null || (recyclerView = this.mOwnerRecyclerView) == null || (adapter = recyclerView.getAdapter()) == null || (iM14287Cixm = this.mOwnerRecyclerView.m14287Cixm(this)) == -1) {
                return -1;
            }
            return adapter.findRelativeAdapterPositionIn(this.mBindingAdapter, this, iM14287Cixm);
        }

        public final long getItemId() {
            return this.mItemId;
        }

        public final int getItemViewType() {
            return this.mItemViewType;
        }

        public final int getLayoutPosition() {
            int i = this.mPreLayoutPosition;
            return i == -1 ? this.mPosition : i;
        }

        public final int getOldPosition() {
            return this.mOldPosition;
        }

        @Deprecated
        public final int getPosition() {
            int i = this.mPreLayoutPosition;
            return i == -1 ? this.mPosition : i;
        }

        public List<Object> getUnmodifiedPayloads() {
            if ((this.mFlags & 1024) != 0) {
                return FULLUPDATE_PAYLOADS;
            }
            List<Object> list = this.mPayloads;
            return (list == null || list.size() == 0) ? FULLUPDATE_PAYLOADS : this.mUnmodifiedPayloads;
        }

        public boolean hasAnyOfTheFlags(int i) {
            return (i & this.mFlags) != 0;
        }

        public boolean isAdapterPositionUnknown() {
            return (this.mFlags & FLAG_ADAPTER_POSITION_UNKNOWN) != 0 || isInvalid();
        }

        public boolean isAttachedToTransitionOverlay() {
            return (this.itemView.getParent() == null || this.itemView.getParent() == this.mOwnerRecyclerView) ? false : true;
        }

        public boolean isBound() {
            return (this.mFlags & 1) != 0;
        }

        public boolean isInvalid() {
            return (this.mFlags & 4) != 0;
        }

        public final boolean isRecyclable() {
            return (this.mFlags & 16) == 0 && !ViewCompat.m4977YbLdHgw(this.itemView);
        }

        public boolean isRemoved() {
            return (this.mFlags & 8) != 0;
        }

        public boolean isScrap() {
            return this.mScrapContainer != null;
        }

        public boolean isTmpDetached() {
            return (this.mFlags & FLAG_TMP_DETACHED) != 0;
        }

        public boolean isUpdated() {
            return (this.mFlags & 2) != 0;
        }

        public boolean needsUpdate() {
            return (this.mFlags & 2) != 0;
        }

        public void offsetPosition(int i, boolean z) {
            if (this.mOldPosition == -1) {
                this.mOldPosition = this.mPosition;
            }
            if (this.mPreLayoutPosition == -1) {
                this.mPreLayoutPosition = this.mPosition;
            }
            if (z) {
                this.mPreLayoutPosition += i;
            }
            this.mPosition += i;
            if (this.itemView.getLayoutParams() != null) {
                ((LayoutParams) this.itemView.getLayoutParams()).f14357ixm = true;
            }
        }

        public void onEnteredHiddenState(RecyclerView recyclerView) {
            int i = this.mPendingAccessibilityState;
            if (i != -1) {
                this.mWasImportantForAccessibilityBeforeHidden = i;
            } else {
                this.mWasImportantForAccessibilityBeforeHidden = ViewCompat.m4987AaYbLdHgwGPDjtfZ(this.itemView);
            }
            recyclerView.m14298ZsNJMlCixm(this, 4);
        }

        public void onLeftHiddenState(RecyclerView recyclerView) {
            recyclerView.m14298ZsNJMlCixm(this, this.mWasImportantForAccessibilityBeforeHidden);
            this.mWasImportantForAccessibilityBeforeHidden = 0;
        }

        public void resetInternal() {
            this.mFlags = 0;
            this.mPosition = -1;
            this.mOldPosition = -1;
            this.mItemId = -1L;
            this.mPreLayoutPosition = -1;
            this.mIsRecyclableCount = 0;
            this.mShadowedHolder = null;
            this.mShadowingHolder = null;
            clearPayload();
            this.mWasImportantForAccessibilityBeforeHidden = 0;
            this.mPendingAccessibilityState = -1;
            RecyclerView.m14224OXoBRSAaYbL(this);
        }

        public void saveOldPosition() {
            if (this.mOldPosition == -1) {
                this.mOldPosition = this.mPosition;
            }
        }

        public void setFlags(int i, int i2) {
            this.mFlags = (i & i2) | (this.mFlags & (~i2));
        }

        public final void setIsRecyclable(boolean z) {
            int i = this.mIsRecyclableCount;
            int i2 = z ? i - 1 : i + 1;
            this.mIsRecyclableCount = i2;
            if (i2 < 0) {
                this.mIsRecyclableCount = 0;
                Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
                return;
            }
            if (!z && i2 == 1) {
                this.mFlags |= 16;
            } else if (z && i2 == 0) {
                this.mFlags &= -17;
            }
        }

        public void setScrapContainer(Recycler recycler, boolean z) {
            this.mScrapContainer = recycler;
            this.mInChangeScrap = z;
        }

        public boolean shouldBeKeptAsChild() {
            return (this.mFlags & 16) != 0;
        }

        public boolean shouldIgnore() {
            return (this.mFlags & 128) != 0;
        }

        public void stopIgnoring() {
            this.mFlags &= -129;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder((getClass().isAnonymousClass() ? "ViewHolder" : getClass().getSimpleName()) + "{" + Integer.toHexString(hashCode()) + " position=" + this.mPosition + " id=" + this.mItemId + ", oldPos=" + this.mOldPosition + ", pLpos:" + this.mPreLayoutPosition);
            if (isScrap()) {
                sb.append(" scrap ");
                sb.append(this.mInChangeScrap ? "[changeScrap]" : "[attachedScrap]");
            }
            if (isInvalid()) {
                sb.append(" invalid");
            }
            if (!isBound()) {
                sb.append(" unbound");
            }
            if (needsUpdate()) {
                sb.append(" update");
            }
            if (isRemoved()) {
                sb.append(" removed");
            }
            if (shouldIgnore()) {
                sb.append(" ignored");
            }
            if (isTmpDetached()) {
                sb.append(" tmpDetached");
            }
            if (!isRecyclable()) {
                sb.append(" not recyclable(" + this.mIsRecyclableCount + ")");
            }
            if (isAdapterPositionUnknown()) {
                sb.append(" undefined adapter position");
            }
            if (this.itemView.getParent() == null) {
                sb.append(" no parent");
            }
            sb.append("}");
            return sb.toString();
        }

        public void unScrap() {
            this.mScrapContainer.m14521XoBRSAaYbLdHgw(this);
        }

        public boolean wasReturnedFromScrap() {
            return (this.mFlags & 32) != 0;
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public final void m14589zyhKqkFVOX() {
            if (this.mPayloads == null) {
                ArrayList arrayList = new ArrayList();
                this.mPayloads = arrayList;
                this.mUnmodifiedPayloads = Collections.unmodifiableList(arrayList);
            }
        }
    }

    static {
        Class cls = Integer.TYPE;
        f14227xad4fce11 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        f14228xb182ba07 = new Interpolator() { // from class: androidx.recyclerview.widget.RecyclerView.3
            @Override // android.animation.TimeInterpolator
            public float getInterpolation(float f) {
                float f2 = f - 1.0f;
                return (f2 * f2 * f2 * f2 * f2) + 1.0f;
            }
        };
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, androidx.recyclerview.R.attr.recyclerViewStyle);
    }

    private NestedScrollingChildHelper getScrollingChildHelper() {
        if (this.f14304fZsNJMl == null) {
            this.f14304fZsNJMl = new NestedScrollingChildHelper(this);
        }
        return this.f14304fZsNJMl;
    }

    /* JADX INFO: renamed from: ᗰC㑍µ㗿ñᯚåᇞi㻢xὶmᱨË㩍ë㞎ⱼ㴀㗾ᦏᅀⵓㅸ㬟ₙቘḸᅉከⴽ㣕㠠㵆ሁᖣ, reason: contains not printable characters */
    public static ViewHolder m14220Cixm(View view) {
        if (view == null) {
            return null;
        }
        return ((LayoutParams) view.getLayoutParams()).f14358zyhKqkFVOX;
    }

    /* JADX INFO: renamed from: ᥑÍ㿎k㴓FᑓVὡçⵒOᖠÕᮔØᤋX㦾Þⴅö㢯Ò㳬äₗoᎳB㓼í㷤üᙑÎ㿄Ô㸘ýᏪRᏒSᗝAỵÑ㒟aᘤêⴔãᛘæႁY, reason: contains not printable characters */
    public static void m14221kFVOXoBRSAaY(View view, Rect rect) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        Rect rect2 = layoutParams.f14355EcrQTnpuWeUzy;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
    }

    /* JADX INFO: renamed from: 㫰O㰻ÕᏘØᬏX㺎Þ㺋öᢶÒᶙä㙔oゆB㩞íቝüὊÎ㺨Ô㮑ýጊR㨭SᦈA㼙Ñḓa㸚ê㗗ã㴩æᇋY㣑Ðᠵb㯅Ó㿌L, reason: contains not printable characters */
    public static void m14224OXoBRSAaYbL(ViewHolder viewHolder) {
        WeakReference<RecyclerView> weakReference = viewHolder.mNestedRecyclerView;
        if (weakReference != null) {
            RecyclerView recyclerView = weakReference.get();
            while (recyclerView != null) {
                if (recyclerView == viewHolder.itemView) {
                    return;
                }
                Object parent = recyclerView.getParent();
                recyclerView = parent instanceof View ? (View) parent : null;
            }
            viewHolder.mNestedRecyclerView = null;
        }
    }

    /* JADX INFO: renamed from: 㵄ò㴏ÿ㦺C㻬µ㘜ñᰋå㨣iヮx㠷mზË㙈ëᶀ㩋ᘮᥓᾁᡤẗ㟞㔫ヅᜀ㭯㑰ᥜ, reason: contains not printable characters */
    public static RecyclerView m14226Cixm(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            RecyclerView recyclerViewM14226Cixm = m14226Cixm(viewGroup.getChildAt(i));
            if (recyclerViewM14226Cixm != null) {
                return recyclerViewM14226Cixm;
            }
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList arrayList, int i, int i2) {
        LayoutManager layoutManager = this.f14263eUzyhK;
        if (layoutManager == null || !layoutManager.m14456qkFVOXoBRSAaY(this, arrayList, i, i2)) {
            super.addFocusables(arrayList, i, i2);
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof LayoutParams) && this.f14263eUzyhK.mo13965DjtfZsNJMl((LayoutParams) layoutParams);
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        LayoutManager layoutManager = this.f14263eUzyhK;
        if (layoutManager != null && layoutManager.mo14118zyhKqkFVOX()) {
            return this.f14263eUzyhK.mo14090sNJMlCixm(this.f14257puWeUzyh);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        LayoutManager layoutManager = this.f14263eUzyhK;
        if (layoutManager != null && layoutManager.mo14118zyhKqkFVOX()) {
            return this.f14263eUzyhK.mo13971AaYbLdHgwGPDjtfZ(this.f14257puWeUzyh);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        LayoutManager layoutManager = this.f14263eUzyhK;
        if (layoutManager != null && layoutManager.mo14118zyhKqkFVOX()) {
            return this.f14263eUzyhK.mo13988hKqkFVOX(this.f14257puWeUzyh);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        LayoutManager layoutManager = this.f14263eUzyhK;
        if (layoutManager != null && layoutManager.mo14115OXoBRSAaYbL()) {
            return this.f14263eUzyhK.mo14096EcrQTnpuWeUz(this.f14257puWeUzyh);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        LayoutManager layoutManager = this.f14263eUzyhK;
        if (layoutManager != null && layoutManager.mo14115OXoBRSAaYbL()) {
            return this.f14263eUzyhK.mo13955VOXoBRSAa(this.f14257puWeUzyh);
        }
        return 0;
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        LayoutManager layoutManager = this.f14263eUzyhK;
        if (layoutManager != null && layoutManager.mo14115OXoBRSAaYbL()) {
            return this.f14263eUzyhK.mo13958RSAaY(this.f14257puWeUzyh);
        }
        return 0;
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f, float f2, boolean z) {
        return getScrollingChildHelper().m4888zyhKqkFVOX(f, f2, z);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f, float f2) {
        return getScrollingChildHelper().m4878EcrQTnpuWeUzy(f, f2);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i, int i2, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().m4886ixm(i, i2, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i, int i2, int i3, int i4, int[] iArr) {
        return getScrollingChildHelper().m4891jtfZsNJMlC(i, i2, i3, i4, iArr);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchSaveInstanceState(SparseArray sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z;
        super.draw(canvas);
        int size = this.f14248OXoBRS.size();
        boolean z2 = false;
        for (int i = 0; i < size; i++) {
            ((ItemDecoration) this.f14248OXoBRS.get(i)).mo13915YbLdHgwGPDjtfZsN(canvas, this, this.f14257puWeUzyh);
        }
        EdgeEffect edgeEffect = this.f14236RSAaYbLdHg;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom = this.f14260zyhKqkFVO ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.f14236RSAaYbLdHg;
            z = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.f14262kFVOXoBRSAaY;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.f14260zyhKqkFVO) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.f14262kFVOXoBRSAaY;
            z |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.f14296JMlC;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.f14260zyhKqkFVO ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(paddingTop, -width);
            EdgeEffect edgeEffect6 = this.f14296JMlC;
            z |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.f14241EcrQTnpuW;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f14260zyhKqkFVO) {
                canvas.translate((-getWidth()) + getPaddingRight(), (-getHeight()) + getPaddingBottom());
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.f14241EcrQTnpuW;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z2 = true;
            }
            z |= z2;
            canvas.restoreToCount(iSave4);
        }
        if ((z || this.f14238hKqkFVOXoB == null || this.f14248OXoBRS.size() <= 0 || !this.f14238hKqkFVOXoB.mo13854EcrQTnpuWeU()) ? z : true) {
            ViewCompat.m4975YbLdHgwG(this);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i) {
        View viewMo13970EcrQTnpuWeUzy;
        boolean z;
        View viewM14467 = this.f14263eUzyhK.m14467(view, i);
        if (viewM14467 != null) {
            return viewM14467;
        }
        boolean z2 = (this.f14259XoBRSAaYbLdHgw == null || this.f14263eUzyhK == null || m14340oBRSAaYbLdHgwGPD() || this.f14302Cixm) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        if (z2 && (i == 2 || i == 1)) {
            if (this.f14263eUzyhK.mo14115OXoBRSAaYbL()) {
                int i2 = i == 2 ? Sdk.SDKError.Reason.MRAID_DOWNLOAD_JS_ERROR_VALUE : 33;
                z = focusFinder.findNextFocus(this, view, i2) == null;
                if (f14232OXoBRSAaYbLdHg) {
                    i = i2;
                }
            } else {
                z = false;
            }
            if (!z && this.f14263eUzyhK.mo14118zyhKqkFVOX()) {
                int i3 = (this.f14263eUzyhK.m14427SAaYbLdH() == 1) ^ (i == 2) ? 66 : 17;
                boolean z3 = focusFinder.findNextFocus(this, view, i3) == null;
                if (f14232OXoBRSAaYbLdHg) {
                    i = i3;
                }
                z = z3;
            }
            if (z) {
                m14267lCixm();
                if (m14283YbLdHgwGPDjtfZsN(view) == null) {
                    return null;
                }
                m14336hKqkFVOX();
                this.f14263eUzyhK.mo13970EcrQTnpuWeUzy(view, i, this.f14280EcrQTnpuWeUz, this.f14257puWeUzyh);
                m14312Cixm(false);
            }
            viewMo13970EcrQTnpuWeUzy = focusFinder.findNextFocus(this, view, i);
        } else {
            View viewFindNextFocus = focusFinder.findNextFocus(this, view, i);
            if (viewFindNextFocus == null && z2) {
                m14267lCixm();
                if (m14283YbLdHgwGPDjtfZsN(view) == null) {
                    return null;
                }
                m14336hKqkFVOX();
                viewMo13970EcrQTnpuWeUzy = this.f14263eUzyhK.mo13970EcrQTnpuWeUzy(view, i, this.f14280EcrQTnpuWeUz, this.f14257puWeUzyh);
                m14312Cixm(false);
            } else {
                viewMo13970EcrQTnpuWeUzy = viewFindNextFocus;
            }
        }
        if (viewMo13970EcrQTnpuWeUzy == null || viewMo13970EcrQTnpuWeUzy.hasFocusable()) {
            return m14231yhKqkFVOXoB(view, viewMo13970EcrQTnpuWeUzy, i) ? viewMo13970EcrQTnpuWeUzy : super.focusSearch(view, i);
        }
        if (getFocusedChild() == null) {
            return super.focusSearch(view, i);
        }
        m14339OXoBRSAaYbLdHg(viewMo13970EcrQTnpuWeUzy, null);
        return view;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        LayoutManager layoutManager = this.f14263eUzyhK;
        if (layoutManager != null) {
            return layoutManager.mo13959XoBRSAaYbLdHgw();
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + m14331VOXoBRSAaYb());
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        LayoutManager layoutManager = this.f14263eUzyhK;
        if (layoutManager != null) {
            return layoutManager.mo13963eUzyhK(getContext(), attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + m14331VOXoBRSAaYb());
    }

    public Adapter getAdapter() {
        return this.f14259XoBRSAaYbLdHgw;
    }

    @Override // android.view.View
    public int getBaseline() {
        LayoutManager layoutManager = this.f14263eUzyhK;
        return layoutManager != null ? layoutManager.m14450YbLdHgw() : super.getBaseline();
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i, int i2) {
        ChildDrawingOrderCallback childDrawingOrderCallback = this.f14261tfZsNJ;
        return childDrawingOrderCallback == null ? super.getChildDrawingOrder(i, i2) : childDrawingOrderCallback.mo14022zyhKqkFVOX(i, i2);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.f14260zyhKqkFVO;
    }

    public RecyclerViewAccessibilityDelegate getCompatAccessibilityDelegate() {
        return this.f14288qkFVOXoBRSAaY;
    }

    public EdgeEffectFactory getEdgeEffectFactory() {
        return this.f14247Cixm;
    }

    public ItemAnimator getItemAnimator() {
        return this.f14238hKqkFVOXoB;
    }

    public int getItemDecorationCount() {
        return this.f14248OXoBRS.size();
    }

    public LayoutManager getLayoutManager() {
        return this.f14263eUzyhK;
    }

    public int getMaxFlingVelocity() {
        return this.f14237yhKqkFVOXoB;
    }

    public int getMinFlingVelocity() {
        return this.f14305oBRSAaYbLdHgwGPD;
    }

    public long getNanoTime() {
        if (f14230sNJMlCi) {
            return System.nanoTime();
        }
        return 0L;
    }

    public OnFlingListener getOnFlingListener() {
        return this.f14275HgwGPDjtf;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.f14298bLdHgwGPDjtfZs;
    }

    public RecycledViewPool getRecycledViewPool() {
        return this.f14280EcrQTnpuWeUz.m14517lCixm();
    }

    public int getScrollState() {
        return this.f14307jtfZsNJMl;
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().m4881fZsNJMl();
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.f14276sNJMlCixm;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.f14302Cixm;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().m4879DjtfZs();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004e  */
    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        float refreshRate;
        super.onAttachedToWindow();
        this.f14264SAaYbLdH = 0;
        this.f14276sNJMlCixm = true;
        this.f14300Cixm = this.f14300Cixm && !isLayoutRequested();
        LayoutManager layoutManager = this.f14263eUzyhK;
        if (layoutManager != null) {
            layoutManager.m14399lCixm(this);
        }
        this.f14255JMlC = false;
        if (f14230sNJMlCi) {
            ThreadLocal threadLocal = GapWorker.f14037LdHgwGPDjtfZsNJM;
            GapWorker gapWorker = (GapWorker) threadLocal.get();
            this.f14295HgwGPDjtfZsNJMl = gapWorker;
            if (gapWorker == null) {
                this.f14295HgwGPDjtfZsNJMl = new GapWorker();
                Display displayM4972ixm = ViewCompat.m4972ixm(this);
                if (isInEditMode() || displayM4972ixm == null) {
                    refreshRate = 60.0f;
                } else {
                    refreshRate = displayM4972ixm.getRefreshRate();
                    if (refreshRate < 30.0f) {
                        refreshRate = 60.0f;
                    }
                }
                GapWorker gapWorker2 = this.f14295HgwGPDjtfZsNJMl;
                gapWorker2.f14039VOXoBRSAa = (long) (1.0E9f / refreshRate);
                threadLocal.set(gapWorker2);
            }
            this.f14295HgwGPDjtfZsNJMl.m13933zyhKqkFVOX(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        GapWorker gapWorker;
        super.onDetachedFromWindow();
        ItemAnimator itemAnimator = this.f14238hKqkFVOXoB;
        if (itemAnimator != null) {
            itemAnimator.mo13862YbLdHgwGPDjtfZsN();
        }
        m14291MlCixm();
        this.f14276sNJMlCixm = false;
        LayoutManager layoutManager = this.f14263eUzyhK;
        if (layoutManager != null) {
            layoutManager.m14432ZsNJMlCixm(this, this.f14280EcrQTnpuWeUz);
        }
        this.f14287npuWeUzy.clear();
        removeCallbacks(this.f14268XoBRSAaYbLdH);
        this.f14301jtfZsNJMlC.m14745fZsNJMl();
        if (!f14230sNJMlCi || (gapWorker = this.f14295HgwGPDjtfZsNJMl) == null) {
            return;
        }
        gapWorker.m13929fZsNJMl(this);
        this.f14295HgwGPDjtfZsNJMl = null;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int size = this.f14248OXoBRS.size();
        for (int i = 0; i < size; i++) {
            ((ItemDecoration) this.f14248OXoBRS.get(i)).mo13898lCixm(canvas, this, this.f14257puWeUzyh);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0062  */
    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f;
        float axisValue;
        if (this.f14263eUzyhK != null && !this.f14302Cixm && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                f = this.f14263eUzyhK.mo14115OXoBRSAaYbL() ? -motionEvent.getAxisValue(9) : 0.0f;
                axisValue = this.f14263eUzyhK.mo14118zyhKqkFVOX() ? motionEvent.getAxisValue(10) : 0.0f;
            } else if ((motionEvent.getSource() & 4194304) != 0) {
                float axisValue2 = motionEvent.getAxisValue(26);
                if (this.f14263eUzyhK.mo14115OXoBRSAaYbL()) {
                    f = -axisValue2;
                } else if (this.f14263eUzyhK.mo14118zyhKqkFVOX()) {
                    axisValue = axisValue2;
                    f = 0.0f;
                } else {
                    f = 0.0f;
                    axisValue = 0.0f;
                }
            } else {
                f = 0.0f;
                axisValue = 0.0f;
            }
            if (f != 0.0f || axisValue != 0.0f) {
                m14247LdHgwGPDj((int) (axisValue * this.f14297Cixm), (int) (f * this.f14235yhKqkFVOX), motionEvent, 1);
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (this.f14302Cixm) {
            return false;
        }
        this.f14299VOXoBRSAaYb = null;
        if (m14280x6428a58a(motionEvent)) {
            m14330zyhKqkFVOX();
            return true;
        }
        LayoutManager layoutManager = this.f14263eUzyhK;
        if (layoutManager == null) {
            return false;
        }
        boolean zMo14118zyhKqkFVOX = layoutManager.mo14118zyhKqkFVOX();
        boolean zMo14115OXoBRSAaYbL = this.f14263eUzyhK.mo14115OXoBRSAaYbL();
        if (this.f14250AaYbLdH == null) {
            this.f14250AaYbLdH = VelocityTracker.obtain();
        }
        this.f14250AaYbLdH.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.f14256LdHgwGPDjtfZ) {
                this.f14256LdHgwGPDjtfZ = false;
            }
            this.f14243x30d4d93a = motionEvent.getPointerId(0);
            int x = (int) (motionEvent.getX() + 0.5f);
            this.f14282qkFVOXoB = x;
            this.f14306oBRSAaYb = x;
            int y = (int) (motionEvent.getY() + 0.5f);
            this.f14239fZsNJMlCixm = y;
            this.f14278xm = y;
            if (this.f14307jtfZsNJMl == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
                m14284sNJMlCixm(1);
            }
            int[] iArr = this.f14249kFVOXoB;
            iArr[1] = 0;
            iArr[0] = 0;
            int i = zMo14118zyhKqkFVOX;
            if (zMo14115OXoBRSAaYbL) {
                i = (zMo14118zyhKqkFVOX ? 1 : 0) | 2;
            }
            m14313fZsNJMlCixm(i, 0);
        } else if (actionMasked == 1) {
            this.f14250AaYbLdH.clear();
            m14284sNJMlCixm(0);
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f14243x30d4d93a);
            if (iFindPointerIndex < 0) {
                Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f14243x30d4d93a + " not found. Did any MotionEvents get skipped?");
                return false;
            }
            int x2 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
            int y2 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
            if (this.f14307jtfZsNJMl != 1) {
                int i2 = x2 - this.f14306oBRSAaYb;
                int i3 = y2 - this.f14278xm;
                if (!zMo14118zyhKqkFVOX || Math.abs(i2) <= this.f14289sNJMlC) {
                    z = false;
                } else {
                    this.f14282qkFVOXoB = x2;
                    z = true;
                }
                if (zMo14115OXoBRSAaYbL && Math.abs(i3) > this.f14289sNJMlC) {
                    this.f14239fZsNJMlCixm = y2;
                    z = true;
                }
                if (z) {
                    setScrollState(1);
                }
            }
        } else if (actionMasked == 3) {
            m14330zyhKqkFVOX();
        } else if (actionMasked == 5) {
            this.f14243x30d4d93a = motionEvent.getPointerId(actionIndex);
            int x3 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.f14282qkFVOXoB = x3;
            this.f14306oBRSAaYb = x3;
            int y3 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.f14239fZsNJMlCixm = y3;
            this.f14278xm = y3;
        } else if (actionMasked == 6) {
            m14265tfZsNJ(motionEvent);
        }
        return this.f14307jtfZsNJMl == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        TraceCompat.m4590zyhKqkFVOX("RV OnLayout");
        m14261RSAaY();
        TraceCompat.m4589EcrQTnpuWeUzy();
        this.f14300Cixm = true;
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        LayoutManager layoutManager = this.f14263eUzyhK;
        if (layoutManager == null) {
            m14277sNJMlCixm(i, i2);
            return;
        }
        boolean z = false;
        if (layoutManager.mo14116Cixm()) {
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            this.f14263eUzyhK.m14435xad4fce11(this.f14280EcrQTnpuWeUz, this.f14257puWeUzyh, i, i2);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z = true;
            }
            this.f14279qkFVOXoBRSAaY = z;
            if (z || this.f14259XoBRSAaYbLdHgw == null) {
                return;
            }
            if (this.f14257puWeUzyh.f14407oBRSAaY == 1) {
                m14311LdHgwGPDjtfZsNJM();
            }
            this.f14263eUzyhK.m14430Cixm(i, i2);
            this.f14257puWeUzyh.f14394fZsNJMl = true;
            m14334jtfZsNJMlC();
            this.f14263eUzyhK.m14459bLdHgwGPD(i, i2);
            if (this.f14263eUzyhK.mo14092EcrQTnpuWeU()) {
                this.f14263eUzyhK.m14430Cixm(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                this.f14257puWeUzyh.f14394fZsNJMl = true;
                m14334jtfZsNJMlC();
                this.f14263eUzyhK.m14459bLdHgwGPD(i, i2);
            }
            this.f14273RSAaYbLdHgwGPDjt = getMeasuredWidth();
            this.f14294 = getMeasuredHeight();
            return;
        }
        if (this.f14251zyhKq) {
            this.f14263eUzyhK.m14435xad4fce11(this.f14280EcrQTnpuWeUz, this.f14257puWeUzyh, i, i2);
            return;
        }
        if (this.f14281YbLdHgwG) {
            m14336hKqkFVOX();
            m14278zyhKq();
            m14271TnpuWeUzyhK();
            m14258JMlC();
            State state = this.f14257puWeUzyh;
            if (state.f14392DjtfZs) {
                state.f14400puWeUzyhK = true;
            } else {
                this.f14258RSAaY.m13715fZsNJMl();
                this.f14257puWeUzyh.f14400puWeUzyhK = false;
            }
            this.f14281YbLdHgwG = false;
            m14312Cixm(false);
        } else if (this.f14257puWeUzyh.f14392DjtfZs) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        Adapter adapter = this.f14259XoBRSAaYbLdHgw;
        if (adapter != null) {
            this.f14257puWeUzyh.f14404jtfZsNJMlC = adapter.getItemCount();
        } else {
            this.f14257puWeUzyh.f14404jtfZsNJMlC = 0;
        }
        m14336hKqkFVOX();
        this.f14263eUzyhK.m14435xad4fce11(this.f14280EcrQTnpuWeUz, this.f14257puWeUzyh, i, i2);
        m14312Cixm(false);
        this.f14257puWeUzyh.f14400puWeUzyhK = false;
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i, Rect rect) {
        if (m14340oBRSAaYbLdHgwGPD()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i, rect);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        this.f14253VOXoBRSAa = savedState;
        super.onRestoreInstanceState(savedState.m5711zyhKqkFVOX());
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        SavedState savedState2 = this.f14253VOXoBRSAa;
        if (savedState2 != null) {
            savedState.m14552EcrQTnpuWeUzy(savedState2);
            return savedState;
        }
        LayoutManager layoutManager = this.f14263eUzyhK;
        if (layoutManager != null) {
            savedState.f14375VOXoBRSAa = layoutManager.mo14082xb6ca75cb();
            return savedState;
        }
        savedState.f14375VOXoBRSAa = null;
        return savedState;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i == i3 && i2 == i4) {
            return;
        }
        m14310sNJMlC();
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00df A[PHI: r1
  0x00df: PHI (r1v45 int) = (r1v26 int), (r1v49 int) binds: [B:41:0x00c8, B:45:0x00db] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (this.f14302Cixm || this.f14256LdHgwGPDjtfZ) {
            return false;
        }
        if (m14268eUzyhK(motionEvent)) {
            m14330zyhKqkFVOX();
            return true;
        }
        LayoutManager layoutManager = this.f14263eUzyhK;
        if (layoutManager == null) {
            return false;
        }
        boolean zMo14118zyhKqkFVOX = layoutManager.mo14118zyhKqkFVOX();
        boolean zMo14115OXoBRSAaYbL = this.f14263eUzyhK.mo14115OXoBRSAaYbL();
        if (this.f14250AaYbLdH == null) {
            this.f14250AaYbLdH = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            int[] iArr = this.f14249kFVOXoB;
            iArr[1] = 0;
            iArr[0] = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        int[] iArr2 = this.f14249kFVOXoB;
        motionEventObtain.offsetLocation(iArr2[0], iArr2[1]);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                this.f14250AaYbLdH.addMovement(motionEventObtain);
                this.f14250AaYbLdH.computeCurrentVelocity(1000, this.f14237yhKqkFVOXoB);
                float f = zMo14118zyhKqkFVOX ? -this.f14250AaYbLdH.getXVelocity(this.f14243x30d4d93a) : 0.0f;
                float f2 = zMo14115OXoBRSAaYbL ? -this.f14250AaYbLdH.getYVelocity(this.f14243x30d4d93a) : 0.0f;
                if ((f == 0.0f && f2 == 0.0f) || !m14241((int) f, (int) f2)) {
                    setScrollState(0);
                }
                m14276xad4fce11();
            } else if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f14243x30d4d93a);
                if (iFindPointerIndex < 0) {
                    Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f14243x30d4d93a + " not found. Did any MotionEvents get skipped?");
                    return false;
                }
                int x = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                int y = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                int iMax = this.f14282qkFVOXoB - x;
                int iMax2 = this.f14239fZsNJMlCixm - y;
                if (this.f14307jtfZsNJMl != 1) {
                    if (zMo14118zyhKqkFVOX) {
                        iMax = iMax > 0 ? Math.max(0, iMax - this.f14289sNJMlC) : Math.min(0, iMax + this.f14289sNJMlC);
                        if (iMax != 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                    if (zMo14115OXoBRSAaYbL) {
                        iMax2 = iMax2 > 0 ? Math.max(0, iMax2 - this.f14289sNJMlC) : Math.min(0, iMax2 + this.f14289sNJMlC);
                        if (iMax2 != 0) {
                            z = true;
                        }
                    }
                    if (z) {
                        setScrollState(1);
                    }
                }
                int i = iMax;
                int i2 = iMax2;
                if (this.f14307jtfZsNJMl == 1) {
                    int[] iArr3 = this.f14265TnpuWeUzyhK;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    if (m14239lCixm(zMo14118zyhKqkFVOX ? i : 0, zMo14115OXoBRSAaYbL ? i2 : 0, iArr3, this.f14286EcrQTnpuWeUzy, 0)) {
                        int[] iArr4 = this.f14265TnpuWeUzyhK;
                        i -= iArr4[0];
                        i2 -= iArr4[1];
                        int[] iArr5 = this.f14249kFVOXoB;
                        int i3 = iArr5[0];
                        int[] iArr6 = this.f14286EcrQTnpuWeUzy;
                        iArr5[0] = i3 + iArr6[0];
                        iArr5[1] = iArr5[1] + iArr6[1];
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    int[] iArr7 = this.f14286EcrQTnpuWeUzy;
                    this.f14282qkFVOXoB = x - iArr7[0];
                    this.f14239fZsNJMlCixm = y - iArr7[1];
                    if (m14297hKqkFVOXoB(zMo14118zyhKqkFVOX ? i : 0, zMo14115OXoBRSAaYbL ? i2 : 0, motionEvent, 0)) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    GapWorker gapWorker = this.f14295HgwGPDjtfZsNJMl;
                    if (gapWorker != null && (i != 0 || i2 != 0)) {
                        gapWorker.m13934jtfZsNJMlC(this, i, i2);
                    }
                }
            } else if (actionMasked == 3) {
                m14330zyhKqkFVOX();
            } else if (actionMasked == 5) {
                this.f14243x30d4d93a = motionEvent.getPointerId(actionIndex);
                int x2 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                this.f14282qkFVOXoB = x2;
                this.f14306oBRSAaYb = x2;
                int y2 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                this.f14239fZsNJMlCixm = y2;
                this.f14278xm = y2;
            } else if (actionMasked == 6) {
                m14265tfZsNJ(motionEvent);
            }
            motionEventObtain.recycle();
            return true;
        }
        this.f14243x30d4d93a = motionEvent.getPointerId(0);
        int x3 = (int) (motionEvent.getX() + 0.5f);
        this.f14282qkFVOXoB = x3;
        this.f14306oBRSAaYb = x3;
        int y3 = (int) (motionEvent.getY() + 0.5f);
        this.f14239fZsNJMlCixm = y3;
        this.f14278xm = y3;
        int i4 = zMo14118zyhKqkFVOX;
        if (zMo14115OXoBRSAaYbL) {
            i4 = (zMo14118zyhKqkFVOX ? 1 : 0) | 2;
        }
        m14313fZsNJMlCixm(i4, 0);
        this.f14250AaYbLdH.addMovement(motionEventObtain);
        motionEventObtain.recycle();
        return true;
    }

    @Override // android.view.ViewGroup
    public void removeDetachedView(View view, boolean z) {
        ViewHolder viewHolderM14220Cixm = m14220Cixm(view);
        if (viewHolderM14220Cixm != null) {
            if (viewHolderM14220Cixm.isTmpDetached()) {
                viewHolderM14220Cixm.clearTmpDetachFlag();
            } else if (!viewHolderM14220Cixm.shouldIgnore()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + viewHolderM14220Cixm + m14331VOXoBRSAaYb());
            }
        }
        view.clearAnimation();
        m14296EcrQTnpuWeUz(view);
        super.removeDetachedView(view, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!this.f14263eUzyhK.m14426vIEcrQTnpuWeUz(this, this.f14257puWeUzyh, view, view2) && view2 != null) {
            m14339OXoBRSAaYbLdHg(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        return this.f14263eUzyhK.m14444MlCixm(this, view, rect, z);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        int size = this.f14245xb13f1487.size();
        for (int i = 0; i < size; i++) {
            ((OnItemTouchListener) this.f14245xb13f1487.get(i)).mo13922oBRSAaY(z);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f14270x6428a58a != 0 || this.f14302Cixm) {
            this.f14292ixm = true;
        } else {
            super.requestLayout();
        }
    }

    @Override // android.view.View
    public void scrollBy(int i, int i2) {
        LayoutManager layoutManager = this.f14263eUzyhK;
        if (layoutManager == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f14302Cixm) {
            return;
        }
        boolean zMo14118zyhKqkFVOX = layoutManager.mo14118zyhKqkFVOX();
        boolean zMo14115OXoBRSAaYbL = this.f14263eUzyhK.mo14115OXoBRSAaYbL();
        if (zMo14118zyhKqkFVOX || zMo14115OXoBRSAaYbL) {
            if (!zMo14118zyhKqkFVOX) {
                i = 0;
            }
            if (!zMo14115OXoBRSAaYbL) {
                i2 = 0;
            }
            m14297hKqkFVOXoB(i, i2, null, 0);
        }
    }

    @Override // android.view.View
    public void scrollTo(int i, int i2) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (m14337VOXoBRSAa(accessibilityEvent)) {
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    public void setAccessibilityDelegateCompat(RecyclerViewAccessibilityDelegate recyclerViewAccessibilityDelegate) {
        this.f14288qkFVOXoBRSAaY = recyclerViewAccessibilityDelegate;
        ViewCompat.m4955kFVOXoBRSAaY(this, recyclerViewAccessibilityDelegate);
    }

    public void setAdapter(Adapter adapter) {
        setLayoutFrozen(false);
        m14270npuWeUzy(adapter, false, true);
        m14307npuWeUzy(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(ChildDrawingOrderCallback childDrawingOrderCallback) {
        if (childDrawingOrderCallback == this.f14261tfZsNJ) {
            return;
        }
        this.f14261tfZsNJ = childDrawingOrderCallback;
        setChildrenDrawingOrderEnabled(childDrawingOrderCallback != null);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z) {
        if (z != this.f14260zyhKqkFVO) {
            m14310sNJMlC();
        }
        this.f14260zyhKqkFVO = z;
        super.setClipToPadding(z);
        if (this.f14300Cixm) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(EdgeEffectFactory edgeEffectFactory) {
        Preconditions.m4747puWeUzyhK(edgeEffectFactory);
        this.f14247Cixm = edgeEffectFactory;
        m14310sNJMlC();
    }

    public void setHasFixedSize(boolean z) {
        this.f14251zyhKq = z;
    }

    public void setItemAnimator(ItemAnimator itemAnimator) {
        ItemAnimator itemAnimator2 = this.f14238hKqkFVOXoB;
        if (itemAnimator2 != null) {
            itemAnimator2.mo13862YbLdHgwGPDjtfZsN();
            this.f14238hKqkFVOXoB.m14367sNJMlCixm(null);
        }
        this.f14238hKqkFVOXoB = itemAnimator;
        if (itemAnimator != null) {
            itemAnimator.m14367sNJMlCixm(this.f14269zyhKq);
        }
    }

    public void setItemViewCacheSize(int i) {
        this.f14280EcrQTnpuWeUz.m14525ZsNJMlCixm(i);
    }

    @Deprecated
    public void setLayoutFrozen(boolean z) {
        suppressLayout(z);
    }

    public void setLayoutManager(LayoutManager layoutManager) {
        if (layoutManager == this.f14263eUzyhK) {
            return;
        }
        m14291MlCixm();
        if (this.f14263eUzyhK != null) {
            ItemAnimator itemAnimator = this.f14238hKqkFVOXoB;
            if (itemAnimator != null) {
                itemAnimator.mo13862YbLdHgwGPDjtfZsN();
            }
            this.f14263eUzyhK.m14409xa7fb02d5(this.f14280EcrQTnpuWeUz);
            this.f14263eUzyhK.m14431fZsNJMlCixm(this.f14280EcrQTnpuWeUz);
            this.f14280EcrQTnpuWeUz.m14533ixm();
            if (this.f14276sNJMlCixm) {
                this.f14263eUzyhK.m14432ZsNJMlCixm(this, this.f14280EcrQTnpuWeUz);
            }
            this.f14263eUzyhK.m14482hKqkFVOXo(null);
            this.f14263eUzyhK = null;
        } else {
            this.f14280EcrQTnpuWeUz.m14533ixm();
        }
        this.f14290LdHgwGPDjtfZsNJM.m13794RSAaYbLdHgwGP();
        this.f14263eUzyhK = layoutManager;
        if (layoutManager != null) {
            if (layoutManager.f14331EcrQTnpuWeUzy != null) {
                throw new IllegalArgumentException("LayoutManager " + layoutManager + " is already attached to a RecyclerView:" + layoutManager.f14331EcrQTnpuWeUzy.m14331VOXoBRSAaYb());
            }
            layoutManager.m14482hKqkFVOXo(this);
            if (this.f14276sNJMlCixm) {
                this.f14263eUzyhK.m14399lCixm(this);
            }
        }
        this.f14280EcrQTnpuWeUz.m14524eUzyhK();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition != null) {
            throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
        super.setLayoutTransition(null);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        getScrollingChildHelper().m4885qkFVOXoB(z);
    }

    public void setOnFlingListener(OnFlingListener onFlingListener) {
        this.f14275HgwGPDjtf = onFlingListener;
    }

    @Deprecated
    public void setOnScrollListener(OnScrollListener onScrollListener) {
        this.f14254fZsNJMlCix = onScrollListener;
    }

    public void setPreserveFocusAfterLayout(boolean z) {
        this.f14298bLdHgwGPDjtfZs = z;
    }

    public void setRecycledViewPool(RecycledViewPool recycledViewPool) {
        this.f14280EcrQTnpuWeUz.m14522zyhKqkFVO(recycledViewPool);
    }

    @Deprecated
    public void setRecyclerListener(RecyclerListener recyclerListener) {
        this.f14271OXoBRSAa = recyclerListener;
    }

    public void setScrollState(int i) {
        if (i == this.f14307jtfZsNJMl) {
            return;
        }
        this.f14307jtfZsNJMl = i;
        if (i != 2) {
            m14234RSAaYbLdHg();
        }
        m14255EcrQTnpuWeU(i);
    }

    public void setScrollingTouchSlop(int i) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i != 0) {
            if (i == 1) {
                this.f14289sNJMlC = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i + "; using default value");
        }
        this.f14289sNJMlC = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(ViewCacheExtension viewCacheExtension) {
        this.f14280EcrQTnpuWeUz.m14513lCixm(viewCacheExtension);
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i) {
        return getScrollingChildHelper().m4884RSAaYbLdHgwGP(i);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        getScrollingChildHelper().m4894zyhKqkFVOX();
    }

    /* JADX INFO: renamed from: တá㩭GᇹPᓶD㫵j㚝Ç㦭t㶵âỏÛ㛬fㆫÁ㸫àᰀZᨾè㶩ÙᒮsᕢN㧽JᗄÀ㺣ðᒑM㨧éᡧú㪡l㧿þ, reason: contains not printable characters */
    public void m14227GPDjtfZsNJMl() {
        ItemAnimator itemAnimator = this.f14238hKqkFVOXoB;
        if (itemAnimator != null) {
            itemAnimator.mo13862YbLdHgwGPDjtfZsN();
        }
        LayoutManager layoutManager = this.f14263eUzyhK;
        if (layoutManager != null) {
            layoutManager.m14409xa7fb02d5(this.f14280EcrQTnpuWeUz);
            this.f14263eUzyhK.m14431fZsNJMlCixm(this.f14280EcrQTnpuWeUz);
        }
        this.f14280EcrQTnpuWeUz.m14533ixm();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002a  */
    /* JADX WARN: Code duplicated, block: B:17:0x0034  */
    /* JADX WARN: Code duplicated, block: B:22:0x0036 A[SYNTHETIC] */
    /* JADX INFO: renamed from: ၡv㱴IὢóᱦÊ㮆Ü㨰Æᴖª㥁ºỺEⰂcⱊr㴾î㹆Q㕾ø㖵T㾍n㗬ÌⱗpᖌuㄩW㲊õⱑe㐳UᒶÈ㸣É㨜Ú, reason: contains not printable characters */
    public ViewHolder m14228vIEcrQTnpuWeU(int i, boolean z) {
        int iM13790fZsNJMl = this.f14290LdHgwGPDjtfZsNJM.m13790fZsNJMl();
        ViewHolder viewHolder = null;
        for (int i2 = 0; i2 < iM13790fZsNJMl; i2++) {
            ViewHolder viewHolderM14220Cixm = m14220Cixm(this.f14290LdHgwGPDjtfZsNJM.m13792lCixm(i2));
            if (viewHolderM14220Cixm != null && !viewHolderM14220Cixm.isRemoved()) {
                if (z) {
                    if (viewHolderM14220Cixm.mPosition != i) {
                        continue;
                    } else {
                        if (this.f14290LdHgwGPDjtfZsNJM.m13801zyhKq(viewHolderM14220Cixm.itemView)) {
                            return viewHolderM14220Cixm;
                        }
                        viewHolder = viewHolderM14220Cixm;
                    }
                } else if (viewHolderM14220Cixm.getLayoutPosition() != i) {
                    continue;
                } else {
                    if (this.f14290LdHgwGPDjtfZsNJM.m13801zyhKq(viewHolderM14220Cixm.itemView)) {
                        return viewHolderM14220Cixm;
                    }
                    viewHolder = viewHolderM14220Cixm;
                }
            }
        }
        return viewHolder;
    }

    /* JADX INFO: renamed from: Ⴧy㼗ÅᘁÃㄫÄᯤïမÝᾭh㿦ôቬK㼂ÏṮÂ㫉q㹢Í㒹kቿFⅷV㞣çᛢOᛥÕℷØ㬯XᲟÞ, reason: contains not printable characters */
    public void m14229yhKqkFVOX() {
        int iM13790fZsNJMl = this.f14290LdHgwGPDjtfZsNJM.m13790fZsNJMl();
        for (int i = 0; i < iM13790fZsNJMl; i++) {
            ((LayoutParams) this.f14290LdHgwGPDjtfZsNJM.m13792lCixm(i).getLayoutParams()).f14357ixm = true;
        }
        this.f14280EcrQTnpuWeUz.m14527DjtfZsNJMl();
    }

    /* JADX INFO: renamed from: ᄀíẓü㗩ÎᴵÔᎼýⲱRᇰS㖓AᦤÑᚶa㾳êᯀã㤷æ㞉YᨸÐᙣb㩀Ó㾠LᗇdᇕHბìὥg, reason: contains not printable characters */
    public void m14230RSAaYbLdHg(View view, Rect rect) {
        m14221kFVOXoBRSAaY(view, rect);
    }

    /* JADX INFO: renamed from: ᄳûᛶy㦶ÅᖸÃṩÄ㙺ï㧰Ýᵁh㚐ô㬬K㨹Ï㨋Âᦻq㣁Í㩇kᙿFᐝVᶔç㿩OᶰÕ㧥Ø㦎XⱝÞⴋö㞩Òᒇäↆo㓝Bᢃíᕞü, reason: contains not printable characters */
    public final boolean m14231yhKqkFVOXoB(View view, View view2, int i) {
        int i2;
        if (view2 == null || view2 == this || view2 == view || m14283YbLdHgwGPDjtfZsN(view2) == null) {
            return false;
        }
        if (view == null || m14283YbLdHgwGPDjtfZsN(view) == null) {
            return true;
        }
        this.f14266ZsNJMlCixm.set(0, 0, view.getWidth(), view.getHeight());
        this.f14252EcrQTnpuWeU.set(0, 0, view2.getWidth(), view2.getHeight());
        offsetDescendantRectToMyCoords(view, this.f14266ZsNJMlCixm);
        offsetDescendantRectToMyCoords(view2, this.f14252EcrQTnpuWeU);
        byte b = -1;
        int i3 = this.f14263eUzyhK.m14427SAaYbLdH() == 1 ? -1 : 1;
        Rect rect = this.f14266ZsNJMlCixm;
        int i4 = rect.left;
        Rect rect2 = this.f14252EcrQTnpuWeU;
        int i5 = rect2.left;
        if ((i4 < i5 || rect.right <= i5) && rect.right < rect2.right) {
            i2 = 1;
        } else {
            int i6 = rect.right;
            int i7 = rect2.right;
            i2 = ((i6 > i7 || i4 >= i7) && i4 > i5) ? -1 : 0;
        }
        int i8 = rect.top;
        int i9 = rect2.top;
        if ((i8 < i9 || rect.bottom <= i9) && rect.bottom < rect2.bottom) {
            b = 1;
        } else {
            int i10 = rect.bottom;
            int i11 = rect2.bottom;
            if ((i10 <= i11 && i8 < i11) || i8 <= i9) {
                b = 0;
            }
        }
        if (i == 1) {
            return b < 0 || (b == 0 && i2 * i3 < 0);
        }
        if (i == 2) {
            return b > 0 || (b == 0 && i2 * i3 > 0);
        }
        if (i == 17) {
            return i2 < 0;
        }
        if (i == 33) {
            return b < 0;
        }
        if (i == 66) {
            return i2 > 0;
        }
        if (i == 130) {
            return b > 0;
        }
        throw new IllegalArgumentException("Invalid direction: " + i + m14331VOXoBRSAaYb());
    }

    /* JADX INFO: renamed from: ᅯDᰊjᘄÇ㢦t㺷âኍÛồfㇻÁ㗺àᵸZᦇèⲷÙᵫs, reason: contains not printable characters */
    public void m14232DjtfZs(ViewHolder viewHolder, ItemAnimator.ItemHolderInfo itemHolderInfo, ItemAnimator.ItemHolderInfo itemHolderInfo2) {
        viewHolder.setIsRecyclable(false);
        if (this.f14238hKqkFVOXoB.mo14374zyhKqkFVOX(viewHolder, itemHolderInfo, itemHolderInfo2)) {
            m14306EcrQTnpuWeUzy();
        }
    }

    /* JADX INFO: renamed from: ᆅèㇼÙ㦯sᦃNὉJ㢂À㗊ðቃM㸎éᘐúᇃlキþⅰù, reason: contains not printable characters */
    public boolean m14233sNJMl(View view) {
        m14336hKqkFVOX();
        boolean zM13804OXoBRSAaYbL = this.f14290LdHgwGPDjtfZsNJM.m13804OXoBRSAaYbL(view);
        if (zM13804OXoBRSAaYbL) {
            ViewHolder viewHolderM14220Cixm = m14220Cixm(view);
            this.f14280EcrQTnpuWeUz.m14521XoBRSAaYbLdHgw(viewHolderM14220Cixm);
            this.f14280EcrQTnpuWeUz.m14539LdHgwGPDjtfZsNJM(viewHolderM14220Cixm);
        }
        m14312Cixm(!zM13804OXoBRSAaYbL);
        return zM13804OXoBRSAaYbL;
    }

    /* JADX INFO: renamed from: ርÔゅýᣌR㦉S㜧AពÑᭇa㢊ê㴅ãẝæⵛYᗵÐ㴺b㔇Ó䀀Lᆍd㦠Hᵕì㠑g, reason: contains not printable characters */
    public final void m14234RSAaYbLdHg() {
        this.f14246LdHgwGPDj.m14587jtfZsNJMlC();
        LayoutManager layoutManager = this.f14263eUzyhK;
        if (layoutManager != null) {
            layoutManager.m14421xm();
        }
    }

    /* JADX INFO: renamed from: ብG㾾P㓸D㔊jᢟÇ㢏t㲤âᵶÛ㴉f㾗ÁᅠàᕄZᣤè㥶Ùᣒs㷓NᛗJᕖÀ㰦ð, reason: contains not printable characters */
    public void m14235GPDjtfZsNJ(int i) {
        if (this.f14302Cixm) {
            return;
        }
        LayoutManager layoutManager = this.f14263eUzyhK;
        if (layoutManager == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            layoutManager.mo14124hKqkFVOX(this, this.f14257puWeUzyh, i);
        }
    }

    /* JADX INFO: renamed from: ኗÃᏀÄ㛮ï㚪Ýᮅh㸳ô㗂K㱳ÏᢘÂናq㬅Í㡍kᣄFᡰV㦬çᘶO㮷ÕẞØᛷX㯼ÞᵿöㆄÒⶰä㳚oፒB㭙íᅮü㪢Î, reason: contains not printable characters */
    public Rect m14236hKqkFVOXoB(View view) {
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (!layoutParams.f14357ixm) {
            return layoutParams.f14355EcrQTnpuWeUzy;
        }
        if (this.f14257puWeUzyh.m14581oBRSAaY() && (layoutParams.m14493EcrQTnpuWeUzy() || layoutParams.m14494RSAaYb())) {
            return layoutParams.f14355EcrQTnpuWeUzy;
        }
        Rect rect = layoutParams.f14355EcrQTnpuWeUzy;
        rect.set(0, 0, 0, 0);
        int size = this.f14248OXoBRS.size();
        for (int i = 0; i < size; i++) {
            this.f14266ZsNJMlCixm.set(0, 0, 0, 0);
            ((ItemDecoration) this.f14248OXoBRS.get(i)).mo13900qkFVOXoBRSAaY(this.f14266ZsNJMlCixm, view, this, this.f14257puWeUzyh);
            int i2 = rect.left;
            Rect rect2 = this.f14266ZsNJMlCixm;
            rect.left = i2 + rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        layoutParams.f14357ixm = false;
        return rect;
    }

    /* JADX INFO: renamed from: ዘúቋl㰮þₜùᐋòốÿ㤈C㧝µẺñ㐩åᯥiᏯx㚊m㓉ËᶆëᲰ㹨ᴜᯝ㸑㹚㦿ṙⷑᑠ㐇㳿たᔏⳭᅹ, reason: contains not printable characters */
    public final void m14237lCixm() {
        State state = this.f14257puWeUzyh;
        state.f14403zyhKq = -1L;
        state.f14398qkFVOXoB = -1;
        state.f14397RSAaYbLdHgwGP = -1;
    }

    /* JADX INFO: renamed from: ጊf㨭Áᦈà㼙Zḓè㸚Ù㗗s㴩NᇋJ㣑Àᠵð㯅M㿌é㴊ú㠌lᓉþᗚùᕛòᴠÿ㟎C㬚µ㔿ñᇒåᏑiឰxᨧmᨀË㑹ëᤙ, reason: contains not printable characters */
    public void m14238fZsNJMlCixm(StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2) {
        if (stateListDrawable != null && drawable != null && stateListDrawable2 != null && drawable2 != null) {
            Resources resources = getContext().getResources();
            new FastScroller(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(androidx.recyclerview.R.dimen.fastscroll_default_thickness), resources.getDimensionPixelSize(androidx.recyclerview.R.dimen.fastscroll_minimum_range), resources.getDimensionPixelOffset(androidx.recyclerview.R.dimen.fastscroll_margin));
        } else {
            throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + m14331VOXoBRSAaYb());
        }
    }

    /* JADX INFO: renamed from: ጨl㪾þⱽù㙻òፎÿ㝴C㩂µᬢñ㵝å㳼iᴬxㅉmჄË㯻ëᕍℂᇺㄛᕰ㸩ለ㝶㭨ᯉ㪻ህ㒔ᧈ, reason: contains not printable characters */
    public boolean m14239lCixm(int i, int i2, int[] iArr, int[] iArr2, int i3) {
        return getScrollingChildHelper().m4880RSAaYb(i, i2, iArr, iArr2, i3);
    }

    /* JADX INFO: renamed from: ፓÊ㔑Ü㞈ÆችªタºᡥE㨲cリr㻠îᓤQႥø㬜TᘸnኳÌ㻯pᇷu㽜Wᡵõ, reason: contains not printable characters */
    public final String m14240EcrQTnpuW(Context context, String str) {
        if (str.charAt(0) == '.') {
            return context.getPackageName() + str;
        }
        if (str.contains(".")) {
            return str;
        }
        return RecyclerView.class.getPackage().getName() + '.' + str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX INFO: renamed from: ᐂë㒩ᇶⴷ㬊㲯㖼ᙼᡙᑸᘒㄤⳚ㘙㽌㲪, reason: contains not printable characters */
    public boolean m14241(int i, int i2) {
        LayoutManager layoutManager = this.f14263eUzyhK;
        if (layoutManager == null) {
            Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return false;
        }
        if (this.f14302Cixm) {
            return false;
        }
        int iMo14118zyhKqkFVOX = layoutManager.mo14118zyhKqkFVOX();
        boolean zMo14115OXoBRSAaYbL = this.f14263eUzyhK.mo14115OXoBRSAaYbL();
        if (iMo14118zyhKqkFVOX == 0 || Math.abs(i) < this.f14305oBRSAaYbLdHgwGPD) {
            i = 0;
        }
        if (!zMo14115OXoBRSAaYbL || Math.abs(i2) < this.f14305oBRSAaYbLdHgwGPD) {
            i2 = 0;
        }
        if (i == 0 && i2 == 0) {
            return false;
        }
        float f = i;
        float f2 = i2;
        if (!dispatchNestedPreFling(f, f2)) {
            boolean z = iMo14118zyhKqkFVOX != 0 || zMo14115OXoBRSAaYbL;
            dispatchNestedFling(f, f2, z);
            OnFlingListener onFlingListener = this.f14275HgwGPDjtf;
            if (onFlingListener != null && onFlingListener.mo14497zyhKqkFVOX(i, i2)) {
                return true;
            }
            if (z) {
                if (zMo14115OXoBRSAaYbL) {
                    iMo14118zyhKqkFVOX = (iMo14118zyhKqkFVOX == true ? 1 : 0) | 2;
                }
                m14313fZsNJMlCixm(iMo14118zyhKqkFVOX, 1);
                int i3 = this.f14237yhKqkFVOXoB;
                int iMax = Math.max(-i3, Math.min(i, i3));
                int i4 = this.f14237yhKqkFVOXoB;
                this.f14246LdHgwGPDj.m14583EcrQTnpuWeUzy(iMax, Math.max(-i4, Math.min(i2, i4)));
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ᑭÅᄑÃᗢÄᘽïₖÝⲇh㔗ô㧯K㯋Ï㩣Âᥞq㜠Í㣒kᇑF㖌V㼐çᔑOᣑÕᆚØᰉXỖÞ㓠ö㫤ÒỹäẋoᠬBጚíᐁüᗤÎ㠯Ôᝏý㐐RዷS, reason: contains not printable characters */
    public boolean m14242x30d4d93a() {
        return !this.f14300Cixm || this.f14274Cixm || this.f14258RSAaY.m13716EcrQTnpuWeU();
    }

    /* JADX INFO: renamed from: ᒕlጋþ㵾ùቦòᗅÿㆼCᗫµⵯñᾰåゾiᖋxㄥm㸛Ë㕮ëᮝ㫲ᲈ㨂ᏽ㒌, reason: contains not printable characters */
    public void m14243lCixm(int i) {
    }

    /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò, reason: contains not printable characters */
    public void m14244fZsNJMl(OnItemTouchListener onItemTouchListener) {
        this.f14245xb13f1487.add(onItemTouchListener);
    }

    /* JADX INFO: renamed from: ᓺÇ㝍tṞâហÛᠨf㢻Á㹒àᚲZ㰐è㷘ÙℝsィN㷯JဍÀㇸð㚃M㯾é㜱úᛅl㩉þ㻐ùᤁò㹮ÿ㟬Cឌµ㝺ñᗍåᯌiᯢx㬈m㾦Ë㷜ëኾᰘ, reason: contains not printable characters */
    public void m14245xb13f1487() {
        if (this.f14262kFVOXoBRSAaY != null) {
            return;
        }
        EdgeEffect edgeEffectM14360zyhKqkFVOX = this.f14247Cixm.m14360zyhKqkFVOX(this, 1);
        this.f14262kFVOXoBRSAaY = edgeEffectM14360zyhKqkFVOX;
        if (this.f14260zyhKqkFVO) {
            edgeEffectM14360zyhKqkFVOX.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffectM14360zyhKqkFVOX.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    /* JADX INFO: renamed from: ᔚª㸜º㜜EⰎcᯙrᐉî㼑Q㲅øᾞTᬰnᇵÌΩpᒾu㹵Wⲗõᡚe㣷UႨÈ, reason: contains not printable characters */
    public boolean m14246EcrQTnpuWeU(ViewHolder viewHolder) {
        ItemAnimator itemAnimator = this.f14238hKqkFVOXoB;
        return itemAnimator == null || itemAnimator.mo13866qkFVOXoBRSAaY(viewHolder, viewHolder.getUnmodifiedPayloads());
    }

    /* JADX INFO: renamed from: ᖊÓ㝰L㓻d㥻HᱞìᵢgᥥwᎽáᢵGⴹPằDㄘjᢌÇ, reason: contains not printable characters */
    public final void m14247LdHgwGPDj(int i, int i2, MotionEvent motionEvent, int i3) {
        LayoutManager layoutManager = this.f14263eUzyhK;
        if (layoutManager == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f14302Cixm) {
            return;
        }
        int[] iArr = this.f14265TnpuWeUzyhK;
        iArr[0] = 0;
        iArr[1] = 0;
        boolean zMo14118zyhKqkFVOX = layoutManager.mo14118zyhKqkFVOX();
        boolean zMo14115OXoBRSAaYbL = this.f14263eUzyhK.mo14115OXoBRSAaYbL();
        m14313fZsNJMlCixm(zMo14115OXoBRSAaYbL ? (zMo14118zyhKqkFVOX ? 1 : 0) | 2 : zMo14118zyhKqkFVOX ? 1 : 0, i3);
        if (m14239lCixm(zMo14118zyhKqkFVOX ? i : 0, zMo14115OXoBRSAaYbL ? i2 : 0, this.f14265TnpuWeUzyhK, this.f14286EcrQTnpuWeUzy, i3)) {
            int[] iArr2 = this.f14265TnpuWeUzyhK;
            i -= iArr2[0];
            i2 -= iArr2[1];
        }
        m14297hKqkFVOXoB(zMo14118zyhKqkFVOX ? i : 0, zMo14115OXoBRSAaYbL ? i2 : 0, motionEvent, i3);
        GapWorker gapWorker = this.f14295HgwGPDjtfZsNJMl;
        if (gapWorker != null && (i != 0 || i2 != 0)) {
            gapWorker.m13934jtfZsNJMlC(this, i, i2);
        }
        m14284sNJMlCixm(i3);
    }

    /* JADX INFO: renamed from: ᘟÞᙄö㼪Ò㢚ä㙘oᢕBᡏí㬙ü㡻ÎᏄÔ㮯ý㕭R㘘SⷃA㺿Ñ㠸a㡈êᒼãṍæ㳺YៜÐ㹊bᘂÓ㾜LᒳdၔHᐒì㒞g㜿wᘉá㽋GᔻP㱻Dヱj, reason: contains not printable characters */
    public void m14248xb6ca75cb(int i, int i2, int[] iArr) {
        m14336hKqkFVOX();
        m14278zyhKq();
        TraceCompat.m4590zyhKqkFVOX("RV Scroll");
        m14290sNJMlCixm(this.f14257puWeUzyh);
        int iMo13976Cixm = i != 0 ? this.f14263eUzyhK.mo13976Cixm(i, this.f14280EcrQTnpuWeUz, this.f14257puWeUzyh) : 0;
        int iMo13987gwGPDjtfZ = i2 != 0 ? this.f14263eUzyhK.mo13987gwGPDjtfZ(i2, this.f14280EcrQTnpuWeUz, this.f14257puWeUzyh) : 0;
        TraceCompat.m4589EcrQTnpuWeUzy();
        m14323sNJMlCi();
        m14258JMlC();
        m14312Cixm(false);
        if (iArr != null) {
            iArr[0] = iMo13976Cixm;
            iArr[1] = iMo13987gwGPDjtfZ;
        }
    }

    /* JADX INFO: renamed from: ᘣR㪪S㿽AᗗÑᶣa㿟êᆰãၕæᎉY㹺ÐὈbιÓ㕴L㾲dᕮH㳜ìᵓg㻆w㜴á㽵GᕯPⵎD㓦jႭÇ㴘t㲏â㵗ÛᘇfኌÁᚮàဓZᆎèሴÙ㩢s, reason: contains not printable characters */
    public void m14249xa7fb02d5(int i, int i2, Interpolator interpolator, int i3) {
        m14272fZsNJMlCixm(i, i2, interpolator, i3, false);
    }

    /* JADX INFO: renamed from: ᙅçᯞO㟹ÕᬯØᬚX㰰ÞᘙöწÒᅚäᨁoⱈB㪿íᎇü㡳ÎᘞÔ〇ýひRᣉS, reason: contains not printable characters */
    public void m14250OXoBRS() {
        if (this.f14296JMlC != null) {
            return;
        }
        EdgeEffect edgeEffectM14360zyhKqkFVOX = this.f14247Cixm.m14360zyhKqkFVOX(this, 2);
        this.f14296JMlC = edgeEffectM14360zyhKqkFVOX;
        if (this.f14260zyhKqkFVO) {
            edgeEffectM14360zyhKqkFVOX.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffectM14360zyhKqkFVOX.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    /* JADX INFO: renamed from: ᙇÍᪧk㸺FḡVᆁç㸾OⱮÕ㥦ØᴡX㳭ÞᨷöဉÒ㢫äᮼoᆓBᚇíឞü㝈ÎኄÔ, reason: contains not printable characters */
    public final boolean m14251kFVOXoB() {
        return this.f14238hKqkFVOXoB != null && this.f14263eUzyhK.mo13946GPDjtfZsN();
    }

    /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
    public void m14252lCixm(ItemDecoration itemDecoration, int i) {
        LayoutManager layoutManager = this.f14263eUzyhK;
        if (layoutManager != null) {
            layoutManager.mo14093qkFVOXoB("Cannot add item decoration during a scroll  or layout");
        }
        if (this.f14248OXoBRS.isEmpty()) {
            setWillNotDraw(false);
        }
        if (i < 0) {
            this.f14248OXoBRS.add(itemDecoration);
        } else {
            this.f14248OXoBRS.add(i, itemDecoration);
        }
        m14229yhKqkFVOX();
        requestLayout();
    }

    /* JADX INFO: renamed from: ᚆAῥÑ㕰aသê㣣ãᚊæ㧆YႰÐᯃb㢄Ó㑬Lㆴd㐈H, reason: contains not printable characters */
    public final boolean m14253AaYbLdH() {
        int iM13803qkFVOXoBRSAaY = this.f14290LdHgwGPDjtfZsNJM.m13803qkFVOXoBRSAaY();
        for (int i = 0; i < iM13803qkFVOXoBRSAaY; i++) {
            ViewHolder viewHolderM14220Cixm = m14220Cixm(this.f14290LdHgwGPDjtfZsNJM.m13802jtfZsNJMlC(i));
            if (viewHolderM14220Cixm != null && !viewHolderM14220Cixm.shouldIgnore() && viewHolderM14220Cixm.isUpdated()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ᚇÈឞÉ㝈Úኄzᶝûᘷy㿝ÅᨇÃⵦÄᡆïဌÝㅨh㺴ô㑼KᙌÏᇤÂ㿰q, reason: contains not printable characters */
    public View m14254zyhKq(float f, float f2) {
        for (int iM13803qkFVOXoBRSAaY = this.f14290LdHgwGPDjtfZsNJM.m13803qkFVOXoBRSAaY() - 1; iM13803qkFVOXoBRSAaY >= 0; iM13803qkFVOXoBRSAaY--) {
            View viewM13802jtfZsNJMlC = this.f14290LdHgwGPDjtfZsNJM.m13802jtfZsNJMlC(iM13803qkFVOXoBRSAaY);
            float translationX = viewM13802jtfZsNJMlC.getTranslationX();
            float translationY = viewM13802jtfZsNJMlC.getTranslationY();
            if (f >= viewM13802jtfZsNJMlC.getLeft() + translationX && f <= viewM13802jtfZsNJMlC.getRight() + translationX && f2 >= viewM13802jtfZsNJMlC.getTop() + translationY && f2 <= viewM13802jtfZsNJMlC.getBottom() + translationY) {
                return viewM13802jtfZsNJMlC;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: ᚨºṁE㠓cᑄrṓîᦔQ㲫øᝀT㮚n㴜ÌᚰpᶢuᩒWᄘõセe㞪UᅳÈ, reason: contains not printable characters */
    public void m14255EcrQTnpuWeU(int i) {
        LayoutManager layoutManager = this.f14263eUzyhK;
        if (layoutManager != null) {
            layoutManager.mo14474bLdHgwGPDjt(i);
        }
        m14243lCixm(i);
        OnScrollListener onScrollListener = this.f14254fZsNJMlCix;
        if (onScrollListener != null) {
            onScrollListener.mo14498zyhKqkFVOX(this, i);
        }
        List list = this.f14267hKqkFVO;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((OnScrollListener) this.f14267hKqkFVO.get(size)).mo14498zyhKqkFVOX(this, i);
            }
        }
    }

    /* JADX INFO: renamed from: ᚱVΌçᙢO㡃Õ㚧Ø㧷XᠺÞ㕲öᡓÒᙏäᡈo㰉BℿíἋüⳒÎ㥨ÔᙓýᗀR㐜S㻹A㙥Ñᘺa㣀ê㒆ã, reason: contains not printable characters */
    public final void m14256VOXoBRSAa() {
        int i = this.f14303tfZsNJMlCixm;
        this.f14303tfZsNJMlCixm = 0;
        if (i == 0 || !m14289HgwGPDjtf()) {
            return;
        }
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
        accessibilityEventObtain.setEventType(2048);
        AccessibilityEventCompat.m5311EcrQTnpuWeUzy(accessibilityEventObtain, i);
        sendAccessibilityEventUnchecked(accessibilityEventObtain);
    }

    /* JADX INFO: renamed from: ᛦâ㿾Û㼤fᶵÁ㯞àᘎZᗛèἢÙヤs㛌N㩴J㠫Àṫð㟓M㛡éᚡúίlᎁþ㷝ùဩòḂÿ㶟C㕵µゎñ㘻åᕗiῙx, reason: contains not printable characters */
    public void m14257fZsNJMlCix(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int iM13790fZsNJMl = this.f14290LdHgwGPDjtfZsNJM.m13790fZsNJMl();
        if (i < i2) {
            i5 = -1;
            i4 = i;
            i3 = i2;
        } else {
            i3 = i;
            i4 = i2;
            i5 = 1;
        }
        for (int i7 = 0; i7 < iM13790fZsNJMl; i7++) {
            ViewHolder viewHolderM14220Cixm = m14220Cixm(this.f14290LdHgwGPDjtfZsNJM.m13792lCixm(i7));
            if (viewHolderM14220Cixm != null && (i6 = viewHolderM14220Cixm.mPosition) >= i4 && i6 <= i3) {
                if (i6 == i) {
                    viewHolderM14220Cixm.offsetPosition(i2 - i, false);
                } else {
                    viewHolderM14220Cixm.offsetPosition(i5, false);
                }
                this.f14257puWeUzyh.f14405qkFVOXoBRSAaY = true;
            }
        }
        this.f14280EcrQTnpuWeUz.m14543xm(i, i2);
        requestLayout();
    }

    /* JADX INFO: renamed from: ᜡJ㷋À㹲ðᆕMᛸé㹛ú㾓l㗕þᦸùቫò㖪ÿ㗽Cᅽµ, reason: contains not printable characters */
    public void m14258JMlC() {
        m14309qkFVOXoBRSAaY(true);
    }

    /* JADX INFO: renamed from: ឲLẔdᙁHἇì㠛gⅺw㒸áḔGḁP㴙DⅠj㒤Ç㱞tᩊâ㑕Û㛇f㑛Áᅦà㸹Zツè〵Ù, reason: contains not printable characters */
    public final View m14259LdHgwGPDjtfZ() {
        ViewHolder viewHolderM14335tfZsNJMlCixm;
        State state = this.f14257puWeUzyh;
        int i = state.f14398qkFVOXoB;
        if (i == -1) {
            i = 0;
        }
        int iM14575EcrQTnpuWeUzy = state.m14575EcrQTnpuWeUzy();
        for (int i2 = i; i2 < iM14575EcrQTnpuWeUzy; i2++) {
            ViewHolder viewHolderM14335tfZsNJMlCixm2 = m14335tfZsNJMlCixm(i2);
            if (viewHolderM14335tfZsNJMlCixm2 == null) {
                break;
            }
            if (viewHolderM14335tfZsNJMlCixm2.itemView.hasFocusable()) {
                return viewHolderM14335tfZsNJMlCixm2.itemView;
            }
        }
        int iMin = Math.min(iM14575EcrQTnpuWeUzy, i);
        do {
            iMin--;
            if (iMin < 0 || (viewHolderM14335tfZsNJMlCixm = m14335tfZsNJMlCixm(iMin)) == null) {
                return null;
            }
        } while (!viewHolderM14335tfZsNJMlCixm.itemView.hasFocusable());
        return viewHolderM14335tfZsNJMlCixm.itemView;
    }

    /* JADX INFO: renamed from: ᠵÌ㯅p㿌u㴊W㠌õᓉeᗚUᕛÈᴠÉ㟎Ú㬚z㔿ûᇒyᏑÅឰÃᨧÄᨀï㑹Ýᤙh, reason: contains not printable characters */
    public void m14260puWeUzyh(int i, int i2) {
        int iM13790fZsNJMl = this.f14290LdHgwGPDjtfZsNJM.m13790fZsNJMl();
        for (int i3 = 0; i3 < iM13790fZsNJMl; i3++) {
            ViewHolder viewHolderM14220Cixm = m14220Cixm(this.f14290LdHgwGPDjtfZsNJM.m13792lCixm(i3));
            if (viewHolderM14220Cixm != null && !viewHolderM14220Cixm.shouldIgnore() && viewHolderM14220Cixm.mPosition >= i) {
                viewHolderM14220Cixm.offsetPosition(i2, false);
                this.f14257puWeUzyh.f14405qkFVOXoBRSAaY = true;
            }
        }
        this.f14280EcrQTnpuWeUz.m14523lCixm(i, i2);
        requestLayout();
    }

    /* JADX INFO: renamed from: ᡟí㴡ü㾣ÎᒁÔ㠀ýᚽR㭖S㐷A㥼Ñᢖa㟽êⶪã㿶æ㑆YዂÐ, reason: contains not printable characters */
    public void m14261RSAaY() {
        if (this.f14259XoBRSAaYbLdHgw == null) {
            Log.w("RecyclerView", "No adapter attached; skipping layout");
            return;
        }
        if (this.f14263eUzyhK == null) {
            Log.e("RecyclerView", "No layout manager attached; skipping layout");
            return;
        }
        this.f14257puWeUzyh.f14394fZsNJMl = false;
        boolean z = this.f14279qkFVOXoBRSAaY && !(this.f14273RSAaYbLdHgwGPDjt == getWidth() && this.f14294 == getHeight());
        this.f14273RSAaYbLdHgwGPDjt = 0;
        this.f14294 = 0;
        this.f14279qkFVOXoBRSAaY = false;
        if (this.f14257puWeUzyh.f14407oBRSAaY == 1) {
            m14311LdHgwGPDjtfZsNJM();
            this.f14263eUzyhK.m14410EcrQTnpuWeUzy(this);
            m14334jtfZsNJMlC();
        } else if (this.f14258RSAaY.m13735zyhKqkFVOX() || z || this.f14263eUzyhK.m14457sNJMlC() != getWidth() || this.f14263eUzyhK.m14442Cixm() != getHeight()) {
            this.f14263eUzyhK.m14410EcrQTnpuWeUzy(this);
            m14334jtfZsNJMlC();
        } else {
            this.f14263eUzyhK.m14410EcrQTnpuWeUzy(this);
        }
        m14263zyhKqkFVO();
    }

    /* JADX INFO: renamed from: ᢍÕブØᑻXᝣÞⰩöᦑÒⰋäᓴoᨠB㚡í㵐ü㡘ÎᑣÔ㪕ýㆺRㄝSḧA㹟Ñ㰎aሜê㒬ã㰧æᓻYẹÐᚹbᔄÓ㲗Lㄓd㧮Hㅎìㄖgミw, reason: contains not printable characters */
    public void m14262XoBRSAaYbLdHgw() {
        int i;
        for (int size = this.f14287npuWeUzy.size() - 1; size >= 0; size--) {
            ViewHolder viewHolder = (ViewHolder) this.f14287npuWeUzy.get(size);
            if (viewHolder.itemView.getParent() == this && !viewHolder.shouldIgnore() && (i = viewHolder.mPendingAccessibilityState) != -1) {
                ViewCompat.m4947AaYbLdH(viewHolder.itemView, i);
                viewHolder.mPendingAccessibilityState = -1;
            }
        }
        this.f14287npuWeUzy.clear();
    }

    /* JADX INFO: renamed from: ᣘÈᖐÉᇓÚ㝔zᐄûᆡyⷙÅᓅÃ㢡Ä㕠ïửÝ㜛h㞬ôᵹK㗧ÏヷÂᮚq㚴ÍᎭk㥟FῲVῢç㨖O㚙Õ, reason: contains not printable characters */
    public final void m14263zyhKqkFVO() {
        RecyclerView recyclerView;
        this.f14257puWeUzyh.m14578zyhKqkFVOX(4);
        m14336hKqkFVOX();
        m14278zyhKq();
        State state = this.f14257puWeUzyh;
        state.f14407oBRSAaY = 1;
        if (state.f14402YbLdHgwGPDjtfZsN) {
            for (int iM13803qkFVOXoBRSAaY = this.f14290LdHgwGPDjtfZsNJM.m13803qkFVOXoBRSAaY() - 1; iM13803qkFVOXoBRSAaY >= 0; iM13803qkFVOXoBRSAaY--) {
                ViewHolder viewHolderM14220Cixm = m14220Cixm(this.f14290LdHgwGPDjtfZsNJM.m13802jtfZsNJMlC(iM13803qkFVOXoBRSAaY));
                if (!viewHolderM14220Cixm.shouldIgnore()) {
                    long jM14314MlCixm = m14314MlCixm(viewHolderM14220Cixm);
                    ItemAnimator.ItemHolderInfo itemHolderInfoM14371ixm = this.f14238hKqkFVOXoB.m14371ixm(this.f14257puWeUzyh, viewHolderM14220Cixm);
                    ViewHolder viewHolderM14756qkFVOXoBRSAaY = this.f14301jtfZsNJMlC.m14756qkFVOXoBRSAaY(jM14314MlCixm);
                    if (viewHolderM14756qkFVOXoBRSAaY == null || viewHolderM14756qkFVOXoBRSAaY.shouldIgnore()) {
                        this.f14301jtfZsNJMlC.m14744RSAaYb(viewHolderM14220Cixm, itemHolderInfoM14371ixm);
                    } else {
                        boolean zM14751puWeUzyhK = this.f14301jtfZsNJMlC.m14751puWeUzyhK(viewHolderM14756qkFVOXoBRSAaY);
                        boolean zM14751puWeUzyhK2 = this.f14301jtfZsNJMlC.m14751puWeUzyhK(viewHolderM14220Cixm);
                        if (zM14751puWeUzyhK && viewHolderM14756qkFVOXoBRSAaY == viewHolderM14220Cixm) {
                            this.f14301jtfZsNJMlC.m14744RSAaYb(viewHolderM14220Cixm, itemHolderInfoM14371ixm);
                        } else {
                            ItemAnimator.ItemHolderInfo itemHolderInfoM14754zyhKq = this.f14301jtfZsNJMlC.m14754zyhKq(viewHolderM14756qkFVOXoBRSAaY);
                            this.f14301jtfZsNJMlC.m14744RSAaYb(viewHolderM14220Cixm, itemHolderInfoM14371ixm);
                            ItemAnimator.ItemHolderInfo itemHolderInfoM14749qkFVOXoB = this.f14301jtfZsNJMlC.m14749qkFVOXoB(viewHolderM14220Cixm);
                            if (itemHolderInfoM14754zyhKq == null) {
                                m14342jtfZsNJMl(jM14314MlCixm, viewHolderM14220Cixm, viewHolderM14756qkFVOXoBRSAaY);
                            } else {
                                m14288qkFVOXoB(viewHolderM14756qkFVOXoBRSAaY, viewHolderM14220Cixm, itemHolderInfoM14754zyhKq, itemHolderInfoM14749qkFVOXoB, zM14751puWeUzyhK, zM14751puWeUzyhK2);
                            }
                        }
                    }
                }
            }
            recyclerView = this;
            recyclerView.f14301jtfZsNJMlC.m14748RSAaYbLdHgwGP(recyclerView.f14233GPDjtfZsNJMl);
        } else {
            recyclerView = this;
        }
        recyclerView.f14263eUzyhK.m14431fZsNJMlCixm(recyclerView.f14280EcrQTnpuWeUz);
        State state2 = recyclerView.f14257puWeUzyh;
        state2.f14399ixm = state2.f14404jtfZsNJMlC;
        recyclerView.f14274Cixm = false;
        recyclerView.f14291MlCixm = false;
        state2.f14402YbLdHgwGPDjtfZsN = false;
        state2.f14392DjtfZs = false;
        recyclerView.f14263eUzyhK.f14340puWeUzyhK = false;
        ArrayList arrayList = recyclerView.f14280EcrQTnpuWeUz.f14365EcrQTnpuWeUzy;
        if (arrayList != null) {
            arrayList.clear();
        }
        LayoutManager layoutManager = recyclerView.f14263eUzyhK;
        if (layoutManager.f14343zyhKq) {
            layoutManager.f14338qkFVOXoB = 0;
            layoutManager.f14343zyhKq = false;
            recyclerView.f14280EcrQTnpuWeUz.m14524eUzyhK();
        }
        recyclerView.f14263eUzyhK.mo13951lCixm(recyclerView.f14257puWeUzyh);
        m14258JMlC();
        m14312Cixm(false);
        recyclerView.f14301jtfZsNJMlC.m14755jtfZsNJMlC();
        int[] iArr = recyclerView.f14244lCixm;
        if (m14319AaYbLdHgwGPDjtfZ(iArr[0], iArr[1])) {
            m14292Cixm(0, 0);
        }
        m14285RSAaYbLdHgwGPDjt();
        m14237lCixm();
    }

    /* JADX INFO: renamed from: ᣠNᗌJ㝯Àងð㮸MṨé㥚ú㠖lᔳþፕùᇏòᇇÿ㚄C, reason: contains not printable characters */
    public void m14264NJMlC(ItemDecoration itemDecoration) {
        LayoutManager layoutManager = this.f14263eUzyhK;
        if (layoutManager != null) {
            layoutManager.mo14093qkFVOXoB("Cannot remove item decoration during a scroll  or layout");
        }
        this.f14248OXoBRS.remove(itemDecoration);
        if (this.f14248OXoBRS.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        m14229yhKqkFVOX();
        requestLayout();
    }

    /* JADX INFO: renamed from: ᣵtㄨâ㡄Û㼞f㡟Á㹈à㥤ZァèᅛÙ㵉sᒝNᵩJ㺫À, reason: contains not printable characters */
    public final void m14265tfZsNJ(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f14243x30d4d93a) {
            int i = actionIndex == 0 ? 1 : 0;
            this.f14243x30d4d93a = motionEvent.getPointerId(i);
            int x = (int) (motionEvent.getX(i) + 0.5f);
            this.f14282qkFVOXoB = x;
            this.f14306oBRSAaYb = x;
            int y = (int) (motionEvent.getY(i) + 0.5f);
            this.f14239fZsNJMlCixm = y;
            this.f14278xm = y;
        }
    }

    /* JADX INFO: renamed from: ᬇÖ㤊ß㙨v㵧IⲛóᯠÊ㒻ÜげÆᔃª㳛º㛺EἉc㦇rᖴîኲQ㦣ø㶊TᑐnᒞÌ㕉pᭅu㠞W㭂õⅯe㪏UⲲÈ㤴É㲍Ú㨛z, reason: contains not printable characters */
    public void m14266vIEcrQTnpuWeUz() {
        int iM13790fZsNJMl = this.f14290LdHgwGPDjtfZsNJM.m13790fZsNJMl();
        for (int i = 0; i < iM13790fZsNJMl; i++) {
            ViewHolder viewHolderM14220Cixm = m14220Cixm(this.f14290LdHgwGPDjtfZsNJM.m13792lCixm(i));
            if (!viewHolderM14220Cixm.shouldIgnore()) {
                viewHolderM14220Cixm.saveOldPosition();
            }
        }
    }

    /* JADX INFO: renamed from: ᬛl㦥þ㜘ùỄò㔪ÿᡜC㟅µኜñᗐåᰄiῪx㖆m㜨Ëដë㷰ᗋ㣛ῌ㸮ℽ㸯ḑᎊịᛖ㙱㗁ᜬ㩿, reason: contains not printable characters */
    public void m14267lCixm() {
        if (!this.f14300Cixm || this.f14274Cixm) {
            TraceCompat.m4590zyhKqkFVOX("RV FullInvalidate");
            m14261RSAaY();
            TraceCompat.m4589EcrQTnpuWeUzy();
            return;
        }
        if (this.f14258RSAaY.m13716EcrQTnpuWeU()) {
            if (!this.f14258RSAaY.m13721RSAaYbLdHgwGP(4) || this.f14258RSAaY.m13721RSAaYbLdHgwGP(11)) {
                if (this.f14258RSAaY.m13716EcrQTnpuWeU()) {
                    TraceCompat.m4590zyhKqkFVOX("RV FullInvalidate");
                    m14261RSAaY();
                    TraceCompat.m4589EcrQTnpuWeUzy();
                    return;
                }
                return;
            }
            TraceCompat.m4590zyhKqkFVOX("RV PartialInvalidate");
            m14336hKqkFVOX();
            m14278zyhKq();
            this.f14258RSAaY.m13719sNJMlCixm();
            if (!this.f14292ixm) {
                if (m14253AaYbLdH()) {
                    m14261RSAaY();
                } else {
                    this.f14258RSAaY.m13717lCixm();
                }
            }
            m14312Cixm(true);
            m14258JMlC();
            TraceCompat.m4589EcrQTnpuWeUzy();
        }
    }

    /* JADX INFO: renamed from: ᯐeᢐUሃÈ㹙É㓫Ú㬓z㲨ûᆟyộÅ㝌Ã㲆ÄᆻïᵍÝⳀhṴôḐK㵔Ï㹻Â, reason: contains not printable characters */
    public final boolean m14268eUzyhK(MotionEvent motionEvent) {
        OnItemTouchListener onItemTouchListener = this.f14299VOXoBRSAaYb;
        if (onItemTouchListener == null) {
            if (motionEvent.getAction() == 0) {
                return false;
            }
            return m14280x6428a58a(motionEvent);
        }
        onItemTouchListener.mo13914zyhKqkFVOX(this, motionEvent);
        int action = motionEvent.getAction();
        if (action == 3 || action == 1) {
            this.f14299VOXoBRSAaYb = null;
        }
        return true;
    }

    /* JADX INFO: renamed from: ᲐS㣆A㡔Ñ㺯aᓏê㙊ãᗔæ㰢Y㔂Ð㐣b㨳Ó㗭LᱶdⳐHქì, reason: contains not printable characters */
    public int m14269SAaYbLdH(View view) {
        ViewHolder viewHolderM14220Cixm = m14220Cixm(view);
        if (viewHolderM14220Cixm != null) {
            return viewHolderM14220Cixm.getLayoutPosition();
        }
        return -1;
    }

    /* JADX INFO: renamed from: ᴤnẛÌᄜpᆘuⶨWシõ㛽e㤒U㑓È㮤ÉᯊÚᵗzᇪûṕyῡÅ㖧Ã㲸Ä, reason: contains not printable characters */
    public final void m14270npuWeUzy(Adapter adapter, boolean z, boolean z2) {
        Adapter adapter2 = this.f14259XoBRSAaYbLdHgw;
        if (adapter2 != null) {
            adapter2.unregisterAdapterDataObserver(this.f14309hKqkFVOX);
            this.f14259XoBRSAaYbLdHgw.onDetachedFromRecyclerView(this);
        }
        if (!z || z2) {
            m14227GPDjtfZsNJMl();
        }
        this.f14258RSAaY.m13737hKqkFVOX();
        Adapter adapter3 = this.f14259XoBRSAaYbLdHgw;
        this.f14259XoBRSAaYbLdHgw = adapter;
        if (adapter != null) {
            adapter.registerAdapterDataObserver(this.f14309hKqkFVOX);
            adapter.onAttachedToRecyclerView(this);
        }
        LayoutManager layoutManager = this.f14263eUzyhK;
        if (layoutManager != null) {
            layoutManager.mo14418JMlC(adapter3, this.f14259XoBRSAaYbLdHgw);
        }
        this.f14280EcrQTnpuWeUz.m14541AaYbLdHgwGPDjtfZ(adapter3, this.f14259XoBRSAaYbLdHgw, z);
        this.f14257puWeUzyh.f14405qkFVOXoBRSAaY = true;
    }

    /* JADX INFO: renamed from: ᵋøᢴT㲚nሕÌኧp㫢u㧲W㔔õ㬝e㰋UⱙÈ㫇ÉᕃÚℌz㸰û㻺yぴÅᾌÃⰭÄᭋï㵩ÝⱎhↇôᴚK, reason: contains not printable characters */
    public final void m14271TnpuWeUzyhK() {
        boolean z;
        if (this.f14274Cixm) {
            this.f14258RSAaY.m13737hKqkFVOX();
            if (this.f14291MlCixm) {
                this.f14263eUzyhK.mo13949sNJMl(this);
            }
        }
        if (m14251kFVOXoB()) {
            this.f14258RSAaY.m13719sNJMlCixm();
        } else {
            this.f14258RSAaY.m13715fZsNJMl();
        }
        boolean z2 = this.f14284EcrQTnpuWeUzyhK || this.f14308x9b5a29ab;
        this.f14257puWeUzyh.f14402YbLdHgwGPDjtfZsN = this.f14300Cixm && this.f14238hKqkFVOXoB != null && ((z = this.f14274Cixm) || z2 || this.f14263eUzyhK.f14340puWeUzyhK) && (!z || this.f14259XoBRSAaYbLdHgw.hasStableIds());
        State state = this.f14257puWeUzyh;
        state.f14392DjtfZs = state.f14402YbLdHgwGPDjtfZsN && z2 && !this.f14274Cixm && m14251kFVOXoB();
    }

    /* JADX INFO: renamed from: ᵶf㴉Á㾗àᅠZᕄèᣤÙ㥶sᣒN㷓JᛗÀᕖð㰦M㬤éᴓú㓤lᬬþჽùៗòᑶÿᘵC㝹µᬌñᛌåぇi㞇x㮫m㾒Ë, reason: contains not printable characters */
    public void m14272fZsNJMlCixm(int i, int i2, Interpolator interpolator, int i3, boolean z) {
        LayoutManager layoutManager = this.f14263eUzyhK;
        if (layoutManager == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f14302Cixm) {
            return;
        }
        if (!layoutManager.mo14118zyhKqkFVOX()) {
            i = 0;
        }
        if (!this.f14263eUzyhK.mo14115OXoBRSAaYbL()) {
            i2 = 0;
        }
        if (i == 0 && i2 == 0) {
            return;
        }
        if (i3 != Integer.MIN_VALUE && i3 <= 0) {
            scrollBy(i, i2);
            return;
        }
        if (z) {
            int i4 = i != 0 ? 1 : 0;
            if (i2 != 0) {
                i4 |= 2;
            }
            m14313fZsNJMlCixm(i4, 1);
        }
        this.f14246LdHgwGPDj.m14588oBRSAaY(i, i2, i3, interpolator);
    }

    /* JADX INFO: renamed from: ᶃà㗼Zẇè㰨Ùᡎs㐰NᒊJ㷌ÀᲺðᶺMἄé㹗ú㚟lㆻþᘅùᘍòᶄÿ㳷Cᶚµ㻖ñ㡖åᳫiᇢx㪊mㆤË㕒ë㧖㫨ቤẁ, reason: contains not printable characters */
    public final void m14273ZsNJMlCixm(int i, int i2, int i3, int i4, int[] iArr, int i5, int[] iArr2) {
        getScrollingChildHelper().m4895oBRSAaY(i, i2, i3, i4, iArr, i5, iArr2);
    }

    /* JADX INFO: renamed from: ḅhታô㓺K㖶Ï㜬Â㞆qΊÍ㥷kⲂFㆿVᮖç㭷O㙲Õ㩑Ø, reason: contains not printable characters */
    public void m14274hKqkFVO(int i, int i2, boolean z) {
        int i3 = i + i2;
        int iM13790fZsNJMl = this.f14290LdHgwGPDjtfZsNJM.m13790fZsNJMl();
        for (int i4 = 0; i4 < iM13790fZsNJMl; i4++) {
            ViewHolder viewHolderM14220Cixm = m14220Cixm(this.f14290LdHgwGPDjtfZsNJM.m13792lCixm(i4));
            if (viewHolderM14220Cixm != null && !viewHolderM14220Cixm.shouldIgnore()) {
                int i5 = viewHolderM14220Cixm.mPosition;
                if (i5 >= i3) {
                    viewHolderM14220Cixm.offsetPosition(-i2, z);
                    this.f14257puWeUzyh.f14405qkFVOXoBRSAaY = true;
                } else if (i5 >= i) {
                    viewHolderM14220Cixm.flagRemovedAndOffsetPosition(i - 1, -i2, z);
                    this.f14257puWeUzyh.f14405qkFVOXoBRSAaY = true;
                }
            }
        }
        this.f14280EcrQTnpuWeUz.m14526sNJMlCixm(i, i2, z);
        requestLayout();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0040  */
    /* JADX WARN: Code duplicated, block: B:13:0x0056  */
    /* JADX WARN: Code duplicated, block: B:15:0x005a  */
    /* JADX WARN: Code duplicated, block: B:16:0x0071  */
    /* JADX INFO: renamed from: ḙØ㴮X㣙Þኦö㔢Ò㭲äᅕoᑬBᘼíድü㮽ÎዑÔⴟý㯴RᴛS㘬AㄽÑ㬆aⴧêᯎã㪃æ㑂YᄵÐㄟbፘÓ㪜L㜚dⰗH, reason: contains not printable characters */
    public final void m14275XoBRSAaYbLdH(float f, float f2, float f3, float f4) {
        boolean z;
        boolean z2 = true;
        if (f2 >= 0.0f) {
            if (f2 > 0.0f) {
                m14250OXoBRS();
                EdgeEffectCompat.m5582ixm(this.f14296JMlC, f2 / getWidth(), f3 / getHeight());
            } else {
                z = false;
            }
            if (f4 < 0.0f) {
                m14245xb13f1487();
                EdgeEffectCompat.m5582ixm(this.f14262kFVOXoBRSAaY, (-f4) / getHeight(), f / getWidth());
            } else if (f4 > 0.0f) {
                m14282OXoBRSAa();
                EdgeEffectCompat.m5582ixm(this.f14241EcrQTnpuW, f4 / getHeight(), 1.0f - (f / getWidth()));
            } else {
                z2 = z;
            }
            if (z2 && f2 == 0.0f && f4 == 0.0f) {
                return;
            }
            ViewCompat.m4975YbLdHgwG(this);
        }
        m14301YbLdHgw();
        EdgeEffectCompat.m5582ixm(this.f14236RSAaYbLdHg, (-f2) / getWidth(), 1.0f - (f3 / getHeight()));
        z = true;
        if (f4 < 0.0f) {
            m14245xb13f1487();
            EdgeEffectCompat.m5582ixm(this.f14262kFVOXoBRSAaY, (-f4) / getHeight(), f / getWidth());
        } else if (f4 > 0.0f) {
            m14282OXoBRSAa();
            EdgeEffectCompat.m5582ixm(this.f14241EcrQTnpuW, f4 / getHeight(), 1.0f - (f / getWidth()));
        } else {
            z2 = z;
        }
        if (z2) {
        }
        ViewCompat.m4975YbLdHgwG(this);
    }

    /* JADX INFO: renamed from: ḜB㤟í㥜üᬲÎᓲÔ㽮ý㻗RᨌSἳA㥆Ñ㘷a㳓êᶇãᒧæ㮮YᲕÐᳺbធÓᡉL㶎dᶐHᡩì㟳gᦡwᠣáチG㸄P㡵D㕨jㆥÇᏡt㱢â㹴Ûᐢf㦖Á, reason: contains not printable characters */
    public final void m14276xad4fce11() {
        VelocityTracker velocityTracker = this.f14250AaYbLdH;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        m14284sNJMlCixm(0);
        m14318();
    }

    /* JADX INFO: renamed from: Ṏè㳊Ù㺍s㸐N㫎J㷆À㵱ðឤM㿊é㑠úⰃlᓣþ㮌ù㡗ò㕜ÿᕔC㑨µ㼘ñ㕥åᨂi㚾x㞌m㽖Ë㚬ë㻭㾤ነᬫᓄᨊ, reason: contains not printable characters */
    public void m14277sNJMlCixm(int i, int i2) {
        setMeasuredDimension(LayoutManager.m14388ixm(i, getPaddingLeft() + getPaddingRight(), ViewCompat.m4952RSAaY(this)), LayoutManager.m14388ixm(i2, getPaddingTop() + getPaddingBottom(), ViewCompat.m4950VOXoBRSAa(this)));
    }

    /* JADX INFO: renamed from: ṢÉឥÚᖈz㷄ûዔyᥝÅ㐅Ã㾹Äⴻï㰈Ýრhᐅô㬘KᥧÏẕÂ㶣qኒÍ, reason: contains not printable characters */
    public void m14278zyhKq() {
        this.f14264SAaYbLdH++;
    }

    /* JADX INFO: renamed from: ṲDᯛjㆃÇ㧟tᑭâᄑÛᗢfᘽÁₖàⲇZ㔗è㧯Ù㯋s㩣NᥞJ㜠À㣒ðᇑM㖌é㼐úᔑlᣑþ, reason: contains not printable characters */
    public void m14279DjtfZsNJMl() {
        int iM13790fZsNJMl = this.f14290LdHgwGPDjtfZsNJM.m13790fZsNJMl();
        for (int i = 0; i < iM13790fZsNJMl; i++) {
            ViewHolder viewHolderM14220Cixm = m14220Cixm(this.f14290LdHgwGPDjtfZsNJM.m13792lCixm(i));
            if (!viewHolderM14220Cixm.shouldIgnore()) {
                viewHolderM14220Cixm.clearOldPosition();
            }
        }
        this.f14280EcrQTnpuWeUz.m14514RSAaYb();
    }

    /* JADX INFO: renamed from: ẸrអîጿQ㥂øᅲT㴵n㳫Ì㝕pᱷu㩏WሖõᕓeሹUᢇÈ㣈ÉឍÚᔝz㜄ûᎄy㻦ÅⶻÃỶÄ㵈ï㬋Ý㫪h㛓ôᾸKገÏႬÂᖥq㑚Í㣖k㽈F㯫V, reason: contains not printable characters */
    public final boolean m14280x6428a58a(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int size = this.f14245xb13f1487.size();
        for (int i = 0; i < size; i++) {
            OnItemTouchListener onItemTouchListener = (OnItemTouchListener) this.f14245xb13f1487.get(i);
            if (onItemTouchListener.mo13912ixm(this, motionEvent) && action != 3) {
                this.f14299VOXoBRSAaYb = onItemTouchListener;
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: ỏÑ㛬aㆫê㸫ãᰀæᨾY㶩ÐᒮbᕢÓ㧽Lᗄd㺣Hᒑì㨧gᡧw㪡á㧿G㔵PἰD㲭jỔÇᣭt㘍â㝾ÛḞfẸÁអàጿZ㥂èᅲÙ㴵s㳫N㝕J, reason: contains not printable characters */
    public final void m14281xb182ba07() {
        int absoluteAdapterPosition;
        View focusedChild = (this.f14298bLdHgwGPDjtfZs && hasFocus() && this.f14259XoBRSAaYbLdHgw != null) ? getFocusedChild() : null;
        ViewHolder viewHolderM14333Cixm = focusedChild != null ? m14333Cixm(focusedChild) : null;
        if (viewHolderM14333Cixm == null) {
            m14237lCixm();
            return;
        }
        this.f14257puWeUzyh.f14403zyhKq = this.f14259XoBRSAaYbLdHgw.hasStableIds() ? viewHolderM14333Cixm.getItemId() : -1L;
        State state = this.f14257puWeUzyh;
        if (this.f14274Cixm) {
            absoluteAdapterPosition = -1;
        } else {
            absoluteAdapterPosition = viewHolderM14333Cixm.isRemoved() ? viewHolderM14333Cixm.mOldPosition : viewHolderM14333Cixm.getAbsoluteAdapterPosition();
        }
        state.f14398qkFVOXoB = absoluteAdapterPosition;
        this.f14257puWeUzyh.f14397RSAaYbLdHgwGP = m14325JMlC(viewHolderM14333Cixm.itemView);
    }

    /* JADX INFO: renamed from: ụO㴆ÕᓌØ㗉X㡷ÞᲸö㓟Ò㣰ä㾷oㅛB㦄í㑊ü㼰ÎᴼÔᓀýၷR㣨SᖛA㗹Ñὣa㕼êẚã, reason: contains not printable characters */
    public void m14282OXoBRSAa() {
        if (this.f14241EcrQTnpuW != null) {
            return;
        }
        EdgeEffect edgeEffectM14360zyhKqkFVOX = this.f14247Cixm.m14360zyhKqkFVOX(this, 3);
        this.f14241EcrQTnpuW = edgeEffectM14360zyhKqkFVOX;
        if (this.f14260zyhKqkFVO) {
            edgeEffectM14360zyhKqkFVOX.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffectM14360zyhKqkFVOX.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    /* JADX INFO: renamed from: ἣêᵉãᰠæὍYᣬÐჇb㼗ÓᘁLㄫdᯤHမìᾭg㿦wቬá㼂GṮP㫉D㹢j㒹Çቿtⅷâ㞣ÛᛢfᛥÁℷà㬯ZᲟè㢮Ù㥠s㧦N, reason: contains not printable characters */
    public View m14283YbLdHgwGPDjtfZsN(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    /* JADX INFO: renamed from: ἧè㰷Ù㶦sኩN㥭J㨈À㖮ðᒲM㚂é㓑úጩlᓠþሬùᣗòᆊÿᗞC㪱µⱯñᑀåኑi㢸x㬮m, reason: contains not printable characters */
    public void m14284sNJMlCixm(int i) {
        getScrollingChildHelper().m4893OXoBRSAaYbL(i);
    }

    /* JADX INFO: renamed from: ῳíῠüᆈÎⷜÔ㩕ýᝐRṏSឦA㿁Ñ㲖a㕖êᦊã〩æ㱵Y㳑Ð㢴bᇂÓᔾLᕨd㾴H㲩ì㨐g㳴wẃáეG㧓PᵆD㷮j㬧Ç㞲t㱦â, reason: contains not printable characters */
    public final void m14285RSAaYbLdHgwGPDjt() {
        View viewFindViewById;
        if (!this.f14298bLdHgwGPDjtfZs || this.f14259XoBRSAaYbLdHgw == null || !hasFocus() || getDescendantFocusability() == 393216) {
            return;
        }
        if (getDescendantFocusability() == 131072 && isFocused()) {
            return;
        }
        if (!isFocused()) {
            View focusedChild = getFocusedChild();
            if (!f14225lCixm || (focusedChild.getParent() != null && focusedChild.hasFocus())) {
                if (!this.f14290LdHgwGPDjtfZsNJM.m13801zyhKq(focusedChild)) {
                    return;
                }
            } else if (this.f14290LdHgwGPDjtfZsNJM.m13803qkFVOXoBRSAaY() == 0) {
                requestFocus();
                return;
            }
        }
        View viewM14259LdHgwGPDjtfZ = null;
        ViewHolder viewHolderM14299YbLdHgwG = (this.f14257puWeUzyh.f14403zyhKq == -1 || !this.f14259XoBRSAaYbLdHgw.hasStableIds()) ? null : m14299YbLdHgwG(this.f14257puWeUzyh.f14403zyhKq);
        if (viewHolderM14299YbLdHgwG != null && !this.f14290LdHgwGPDjtfZsNJM.m13801zyhKq(viewHolderM14299YbLdHgwG.itemView) && viewHolderM14299YbLdHgwG.itemView.hasFocusable()) {
            viewM14259LdHgwGPDjtfZ = viewHolderM14299YbLdHgwG.itemView;
        } else if (this.f14290LdHgwGPDjtfZsNJM.m13803qkFVOXoBRSAaY() > 0) {
            viewM14259LdHgwGPDjtfZ = m14259LdHgwGPDjtfZ();
        }
        if (viewM14259LdHgwGPDjtfZ != null) {
            int i = this.f14257puWeUzyh.f14397RSAaYbLdHgwGP;
            if (i != -1 && (viewFindViewById = viewM14259LdHgwGPDjtfZ.findViewById(i)) != null && viewFindViewById.isFocusable()) {
                viewM14259LdHgwGPDjtfZ = viewFindViewById;
            }
            viewM14259LdHgwGPDjtfZ.requestFocus();
        }
    }

    /* JADX INFO: renamed from: ₙÔቘýḸRᅉSከAⴽÑ㣕a㠠ê㵆ãሁæᖣYᲱÐᥢbᚗÓ㡋Lⷓd㥫H㕬ì㻻g㺗wくáᇮGとP, reason: contains not printable characters */
    public void m14286RSAaYbLdHgwGP(String str) {
        if (m14340oBRSAaYbLdHgwGPD()) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + m14331VOXoBRSAaYb());
        }
        if (this.f14285zyhK > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException("" + m14331VOXoBRSAaYb()));
        }
    }

    /* JADX INFO: renamed from: ℸù㜷ò㢗ÿ㫱CἩµ㒏ñᲫåဨiẫx㪺mᡪË㡶ëዒ㭩㫀㻾Ꮈឝ㗸ဠᳩ㴬㶗ⷍᑺἴᠾ, reason: contains not printable characters */
    public int m14287Cixm(ViewHolder viewHolder) {
        if (viewHolder.hasAnyOfTheFlags(524) || !viewHolder.isBound()) {
            return -1;
        }
        return this.f14258RSAaY.m13736oBRSAaY(viewHolder.mPosition);
    }

    /* JADX INFO: renamed from: ⅲÂᩆqᦹÍᤍkᴆF㐃Vიç㥅OᛲÕ㰭Ø㫫X㷹Þⵡö㓴ÒᶮäṄoⶶB㯮í, reason: contains not printable characters */
    public final void m14288qkFVOXoB(ViewHolder viewHolder, ViewHolder viewHolder2, ItemAnimator.ItemHolderInfo itemHolderInfo, ItemAnimator.ItemHolderInfo itemHolderInfo2, boolean z, boolean z2) {
        viewHolder.setIsRecyclable(false);
        if (z) {
            m14324qkFVOXoBRSAaY(viewHolder);
        }
        if (viewHolder != viewHolder2) {
            if (z2) {
                m14324qkFVOXoBRSAaY(viewHolder2);
            }
            viewHolder.mShadowedHolder = viewHolder2;
            m14324qkFVOXoBRSAaY(viewHolder);
            this.f14280EcrQTnpuWeUz.m14521XoBRSAaYbLdHgw(viewHolder);
            viewHolder2.setIsRecyclable(false);
            viewHolder2.mShadowingHolder = viewHolder;
        }
        if (this.f14238hKqkFVOXoB.mo14362EcrQTnpuWeUzy(viewHolder, viewHolder2, itemHolderInfo, itemHolderInfo2)) {
            m14306EcrQTnpuWeUzy();
        }
    }

    /* JADX INFO: renamed from: ⰎHᯙìᐉg㼑w㲅áᾞGᬰPᇵDΩjᒾÇ㹵tⲗâᡚÛ㣷f, reason: contains not printable characters */
    public boolean m14289HgwGPDjtf() {
        AccessibilityManager accessibilityManager = this.f14234vIEcrQTnpuWeU;
        return accessibilityManager != null && accessibilityManager.isEnabled();
    }

    /* JADX INFO: renamed from: ⰓsᙳNᱯJヾÀ㚱ð㸋Mㅺé㻵úᛮlᲵþ㬼ùᕵò㣬ÿጇCስµᇉñ㢈åだi㤪x㿠mỜËṝëᛣ㣟㱹Ṻ, reason: contains not printable characters */
    public final void m14290sNJMlCixm(State state) {
        if (getScrollState() != 2) {
            state.f14395EcrQTnpuWeU = 0;
            state.f14406zyhKqkFVOX = 0;
        } else {
            OverScroller overScroller = this.f14246LdHgwGPDj.f14408VOXoBRSAa;
            state.f14395EcrQTnpuWeU = overScroller.getFinalX() - overScroller.getCurrX();
            state.f14406zyhKqkFVOX = overScroller.getFinalY() - overScroller.getCurrY();
        }
    }

    /* JADX INFO: renamed from: ⰣM㥹é㑻úᑗl㣿þᐍù㮹òᦲÿᗉCᄄµ㖄ñ㨠å㭪iᒅxⲫmጁËᰟë㼟㼽〱ᝪ㖍ⶃᴦᧁ㦲ᇴ, reason: contains not printable characters */
    public void m14291MlCixm() {
        setScrollState(0);
        m14234RSAaYbLdHg();
    }

    /* JADX INFO: renamed from: Ⱘùㄐò㭺ÿㅇC㘆µ㢠ñᬙå㘨i㲞xᅇmᶗËᏢë㘦Ⴞᾅㅚ㦨㻷㡝ዖ㔖ᚠၾ㺟㔴㵣㘧ㄴ㸖ⷕჱ㨽, reason: contains not printable characters */
    public void m14292Cixm(int i, int i2) {
        this.f14285zyhK++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i, scrollY - i2);
        m14338fZsNJMl(i, i2);
        OnScrollListener onScrollListener = this.f14254fZsNJMlCix;
        if (onScrollListener != null) {
            onScrollListener.mo13925EcrQTnpuWeUzy(this, i, i2);
        }
        List list = this.f14267hKqkFVO;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((OnScrollListener) this.f14267hKqkFVO.get(size)).mo13925EcrQTnpuWeUzy(this, i, i2);
            }
        }
        this.f14285zyhK--;
    }

    /* JADX INFO: renamed from: ⱘx㯎m㮟Ë㠊ë㠢ㅻ㟡Ꮎᮃ㡙㚷㟉ᦍㆢ, reason: contains not printable characters */
    public final void m14293xm() {
        if (ViewCompat.m5005hKqkFVOX(this) == 0) {
            ViewCompat.m4971xm(this, 8);
        }
    }

    /* JADX INFO: renamed from: Ɽµᅢñᭆåⴵiᝨxጹm㡬Ë㑏ëᾺㆳᴘ㪀ᮻᆥᾫ㓹㑢㒀㷾, reason: contains not printable characters */
    public void m14294ixm(int i, int i2) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.f14236RSAaYbLdHg;
        if (edgeEffect == null || edgeEffect.isFinished() || i <= 0) {
            zIsFinished = false;
        } else {
            this.f14236RSAaYbLdHg.onRelease();
            zIsFinished = this.f14236RSAaYbLdHg.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f14296JMlC;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i < 0) {
            this.f14296JMlC.onRelease();
            zIsFinished |= this.f14296JMlC.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f14262kFVOXoBRSAaY;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i2 > 0) {
            this.f14262kFVOXoBRSAaY.onRelease();
            zIsFinished |= this.f14262kFVOXoBRSAaY.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f14241EcrQTnpuW;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i2 < 0) {
            this.f14241EcrQTnpuW.onRelease();
            zIsFinished |= this.f14241EcrQTnpuW.isFinished();
        }
        if (zIsFinished) {
            ViewCompat.m4975YbLdHgwG(this);
        }
    }

    /* JADX INFO: renamed from: ⱯÂᑀqኑÍ㢸k㬮FᒱVㄈçሾO㫖Õ㵲Ø㕍XᱎÞ㟾öᑱÒ㳢äᵨo㰡B㦪íᠳü㫐Î㑴ÔᶟýℱR㬔SᱹA㴰Ñኃa㸬êォã㙕æ㒇YቼÐ, reason: contains not printable characters */
    public void m14295qkFVOXoBRSAaY(ViewHolder viewHolder, ItemAnimator.ItemHolderInfo itemHolderInfo) {
        viewHolder.setFlags(0, Segment.SIZE);
        if (this.f14257puWeUzyh.f14396lCixm && viewHolder.isUpdated() && !viewHolder.isRemoved() && !viewHolder.shouldIgnore()) {
            this.f14301jtfZsNJMlC.m14750ixm(m14314MlCixm(viewHolder), viewHolder);
        }
        this.f14301jtfZsNJMlC.m14758oBRSAaY(viewHolder, itemHolderInfo);
    }

    /* JADX INFO: renamed from: ⲕº㯷E㭅c㥙rḮîᖀQᆬøㅒTᎷn㾂ÌⰉp㩯u㸴WᴽõⶎeჍUᗲÈᇸÉⲳÚភz, reason: contains not printable characters */
    public void m14296EcrQTnpuWeUz(View view) {
        ViewHolder viewHolderM14220Cixm = m14220Cixm(view);
        m14343x9b5a29ab(view);
        Adapter adapter = this.f14259XoBRSAaYbLdHgw;
        if (adapter != null && viewHolderM14220Cixm != null) {
            adapter.onViewDetachedFromWindow(viewHolderM14220Cixm);
        }
        List list = this.f14242;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((OnChildAttachStateChangeListener) this.f14242.get(size)).mo14000EcrQTnpuWeUzy(view);
            }
        }
    }

    /* JADX INFO: renamed from: ⳓÝᣝh㪷ôឫKᓍÏ㲈Âအq㱥Íᢻk㔉F㙖V㛕ç㔼O㺮Õ㟊ØᩓXᔁÞ㻨öᆙÒ㑪äᾈo㵥B㒊í, reason: contains not printable characters */
    public boolean m14297hKqkFVOXoB(int i, int i2, MotionEvent motionEvent, int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        m14267lCixm();
        if (this.f14259XoBRSAaYbLdHgw != null) {
            int[] iArr = this.f14265TnpuWeUzyhK;
            iArr[0] = 0;
            iArr[1] = 0;
            m14248xb6ca75cb(i, i2, iArr);
            int[] iArr2 = this.f14265TnpuWeUzyhK;
            int i8 = iArr2[0];
            int i9 = iArr2[1];
            i6 = i - i8;
            i7 = i2 - i9;
            i5 = i9;
            i4 = i8;
        } else {
            i4 = 0;
            i5 = 0;
            i6 = 0;
            i7 = 0;
        }
        if (!this.f14248OXoBRS.isEmpty()) {
            invalidate();
        }
        int[] iArr3 = this.f14265TnpuWeUzyhK;
        iArr3[0] = 0;
        iArr3[1] = 0;
        m14273ZsNJMlCixm(i4, i5, i6, i7, this.f14286EcrQTnpuWeUzy, i3, iArr3);
        int[] iArr4 = this.f14265TnpuWeUzyhK;
        int i10 = iArr4[0];
        int i11 = i6 - i10;
        int i12 = iArr4[1];
        int i13 = i7 - i12;
        boolean z = (i10 == 0 && i12 == 0) ? false : true;
        int i14 = this.f14282qkFVOXoB;
        int[] iArr5 = this.f14286EcrQTnpuWeUzy;
        int i15 = iArr5[0];
        this.f14282qkFVOXoB = i14 - i15;
        int i16 = this.f14239fZsNJMlCixm;
        int i17 = iArr5[1];
        this.f14239fZsNJMlCixm = i16 - i17;
        int[] iArr6 = this.f14249kFVOXoB;
        iArr6[0] = iArr6[0] + i15;
        iArr6[1] = iArr6[1] + i17;
        if (getOverScrollMode() != 2) {
            if (motionEvent != null && !MotionEventCompat.m4877zyhKqkFVOX(motionEvent, 8194)) {
                m14275XoBRSAaYbLdH(motionEvent.getX(), i11, motionEvent.getY(), i13);
            }
            m14294ixm(i, i2);
        }
        if (i4 != 0 || i5 != 0) {
            m14292Cixm(i4, i5);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z && i4 == 0 && i5 == 0) ? false : true;
    }

    /* JADX INFO: renamed from: ⴧZᯎè㪃Ù㑂sᄵNㄟJፘÀ㪜ð㜚MⰗé㙢ú㾡lᝥþ㛭ù㦘ò㬸ÿ㮺C㧸µ㛾ñᐓåዩi㥿x㳂m㥐Ë㡞ëᛕ㔣㸢Ṓ㚀ჲ㸁㸥, reason: contains not printable characters */
    public boolean m14298ZsNJMlCixm(ViewHolder viewHolder, int i) {
        if (!m14340oBRSAaYbLdHgwGPD()) {
            ViewCompat.m4947AaYbLdH(viewHolder.itemView, i);
            return true;
        }
        viewHolder.mPendingAccessibilityState = i;
        this.f14287npuWeUzy.add(viewHolder);
        return false;
    }

    /* JADX INFO: renamed from: ⵯãᾰæゾYᖋÐㄥb㸛Ó㕮Lᮝd㫲Hᲈì㨂gᏽw㒌áዳG, reason: contains not printable characters */
    public ViewHolder m14299YbLdHgwG(long j) {
        Adapter adapter = this.f14259XoBRSAaYbLdHgw;
        ViewHolder viewHolder = null;
        if (adapter != null && adapter.hasStableIds()) {
            int iM13790fZsNJMl = this.f14290LdHgwGPDjtfZsNJM.m13790fZsNJMl();
            for (int i = 0; i < iM13790fZsNJMl; i++) {
                ViewHolder viewHolderM14220Cixm = m14220Cixm(this.f14290LdHgwGPDjtfZsNJM.m13792lCixm(i));
                if (viewHolderM14220Cixm != null && !viewHolderM14220Cixm.isRemoved() && viewHolderM14220Cixm.getItemId() == j) {
                    if (!this.f14290LdHgwGPDjtfZsNJM.m13801zyhKq(viewHolderM14220Cixm.itemView)) {
                        return viewHolderM14220Cixm;
                    }
                    viewHolder = viewHolderM14220Cixm;
                }
            }
        }
        return viewHolder;
    }

    /* JADX INFO: renamed from: ふÂᶂqᖪÍ㼆k㽩F㯲Vⴠç㷠OᡂÕ㞒ØᗯXᶳÞ㑒ö㭿Ò㜼ä㿻oᨴB〳íጢüợÎ, reason: contains not printable characters */
    public final void m14300qkFVOXoB() {
        this.f14290LdHgwGPDjtfZsNJM = new ChildHelper(new ChildHelper.Callback() { // from class: androidx.recyclerview.widget.RecyclerView.5
            @Override // androidx.recyclerview.widget.ChildHelper.Callback
            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
            public void mo13815EcrQTnpuWeUzy(View view) {
                ViewHolder viewHolderM14220Cixm = RecyclerView.m14220Cixm(view);
                if (viewHolderM14220Cixm != null) {
                    viewHolderM14220Cixm.onEnteredHiddenState(RecyclerView.this);
                }
            }

            @Override // androidx.recyclerview.widget.ChildHelper.Callback
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public void mo13816RSAaYb() {
                int iMo13819ixm = mo13819ixm();
                for (int i = 0; i < iMo13819ixm; i++) {
                    View viewMo13821zyhKqkFVOX = mo13821zyhKqkFVOX(i);
                    RecyclerView.this.m14296EcrQTnpuWeUz(viewMo13821zyhKqkFVOX);
                    viewMo13821zyhKqkFVOX.clearAnimation();
                }
                RecyclerView.this.removeAllViews();
            }

            @Override // androidx.recyclerview.widget.ChildHelper.Callback
            /* JADX INFO: renamed from: ᒼfṍÁ㳺àៜZ㹊èᘂÙ㾜sᒳNၔJᐒÀ㒞ð㜿Mᘉé㽋úᔻl㱻þヱùエò */
            public void mo13817fZsNJMl(int i) {
                View childAt = RecyclerView.this.getChildAt(i);
                if (childAt != null) {
                    RecyclerView.this.m14296EcrQTnpuWeUz(childAt);
                    childAt.clearAnimation();
                }
                RecyclerView.this.removeViewAt(i);
            }

            @Override // androidx.recyclerview.widget.ChildHelper.Callback
            /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎 */
            public void mo13818lCixm(View view, int i) {
                RecyclerView.this.addView(view, i);
                RecyclerView.this.m14346hKqkFVOX(view);
            }

            @Override // androidx.recyclerview.widget.ChildHelper.Callback
            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
            public int mo13819ixm() {
                return RecyclerView.this.getChildCount();
            }

            @Override // androidx.recyclerview.widget.ChildHelper.Callback
            /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
            public void mo13820puWeUzyhK(View view) {
                ViewHolder viewHolderM14220Cixm = RecyclerView.m14220Cixm(view);
                if (viewHolderM14220Cixm != null) {
                    viewHolderM14220Cixm.onLeftHiddenState(RecyclerView.this);
                }
            }

            @Override // androidx.recyclerview.widget.ChildHelper.Callback
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public View mo13821zyhKqkFVOX(int i) {
                return RecyclerView.this.getChildAt(i);
            }

            @Override // androidx.recyclerview.widget.ChildHelper.Callback
            /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N */
            public void mo13822YbLdHgwGPDjtfZsN(View view, int i, ViewGroup.LayoutParams layoutParams) {
                ViewHolder viewHolderM14220Cixm = RecyclerView.m14220Cixm(view);
                if (viewHolderM14220Cixm != null) {
                    if (!viewHolderM14220Cixm.isTmpDetached() && !viewHolderM14220Cixm.shouldIgnore()) {
                        throw new IllegalArgumentException("Called attach on a child which is not detached: " + viewHolderM14220Cixm + RecyclerView.this.m14331VOXoBRSAaYb());
                    }
                    viewHolderM14220Cixm.clearTmpDetachFlag();
                }
                RecyclerView.this.attachViewToParent(view, i, layoutParams);
            }

            @Override // androidx.recyclerview.widget.ChildHelper.Callback
            /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
            public ViewHolder mo13823jtfZsNJMlC(View view) {
                return RecyclerView.m14220Cixm(view);
            }

            @Override // androidx.recyclerview.widget.ChildHelper.Callback
            /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
            public void mo13824qkFVOXoBRSAaY(int i) {
                ViewHolder viewHolderM14220Cixm;
                View viewMo13821zyhKqkFVOX = mo13821zyhKqkFVOX(i);
                if (viewMo13821zyhKqkFVOX != null && (viewHolderM14220Cixm = RecyclerView.m14220Cixm(viewMo13821zyhKqkFVOX)) != null) {
                    if (viewHolderM14220Cixm.isTmpDetached() && !viewHolderM14220Cixm.shouldIgnore()) {
                        throw new IllegalArgumentException("called detach on an already detached child " + viewHolderM14220Cixm + RecyclerView.this.m14331VOXoBRSAaYb());
                    }
                    viewHolderM14220Cixm.addFlags(256);
                }
                RecyclerView.this.detachViewFromParent(i);
            }

            @Override // androidx.recyclerview.widget.ChildHelper.Callback
            /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
            public int mo13825oBRSAaY(View view) {
                return RecyclerView.this.indexOfChild(view);
            }
        });
    }

    /* JADX INFO: renamed from: プãᙔæᩌY㻑Ð㹂b㹤ÓᣆL㝫d㝃H㭏ìℒg㚉wⴛá, reason: contains not printable characters */
    public void m14301YbLdHgw() {
        if (this.f14236RSAaYbLdHg != null) {
            return;
        }
        EdgeEffect edgeEffectM14360zyhKqkFVOX = this.f14247Cixm.m14360zyhKqkFVOX(this, 0);
        this.f14236RSAaYbLdHg = edgeEffectM14360zyhKqkFVOX;
        if (this.f14260zyhKqkFVO) {
            edgeEffectM14360zyhKqkFVOX.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffectM14360zyhKqkFVOX.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    /* JADX INFO: renamed from: ヹÆ㪦ªᾲºᄠEᤎcṹrⴲî㢟QㆈøⰰT㥧nᮗÌ〴p㮱uᔖWḙõ㴮e㣙UኦÈ㔢É㭲ÚᅕzᑬûᘼyድÅ㮽ÃዑÄⴟï㯴Ýᴛh㘬ôㄽK, reason: contains not printable characters */
    public void m14302EcrQTnpuWeUzyhK(View view) {
    }

    /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K, reason: contains not printable characters */
    public void m14303puWeUzyhK(ItemDecoration itemDecoration) {
        m14252lCixm(itemDecoration, -1);
    }

    /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
    public void m14304zyhKqkFVOX(int i, int i2) {
        if (i < 0) {
            m14301YbLdHgw();
            if (this.f14236RSAaYbLdHg.isFinished()) {
                this.f14236RSAaYbLdHg.onAbsorb(-i);
            }
        } else if (i > 0) {
            m14250OXoBRS();
            if (this.f14296JMlC.isFinished()) {
                this.f14296JMlC.onAbsorb(i);
            }
        }
        if (i2 < 0) {
            m14245xb13f1487();
            if (this.f14262kFVOXoBRSAaY.isFinished()) {
                this.f14262kFVOXoBRSAaY.onAbsorb(-i2);
            }
        } else if (i2 > 0) {
            m14282OXoBRSAa();
            if (this.f14241EcrQTnpuW.isFinished()) {
                this.f14241EcrQTnpuW.onAbsorb(i2);
            }
        }
        if (i == 0 && i2 == 0) {
            return;
        }
        ViewCompat.m4975YbLdHgwG(this);
    }

    /* JADX INFO: renamed from: 㓸Ú㔊zᢟû㢏y㲤ÅᵶÃ㴉Ä㾗ïᅠÝᕄhᣤô㥶KᣒÏ㷓Â, reason: contains not printable characters */
    public ViewHolder m14305zyhK(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return m14220Cixm(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    /* JADX INFO: renamed from: 㕠ºửE㜛c㞬rᵹî㗧QヷøᮚT㚴nᎭÌ㥟pῲuῢW㨖õ㚙e㮋U㫾È㛠ÉᅤÚㄷz㶮û㷐y㠩Å㨇Ã㩷Ä, reason: contains not printable characters */
    public void m14306EcrQTnpuWeUzy() {
        if (this.f14255JMlC || !this.f14276sNJMlCixm) {
            return;
        }
        ViewCompat.m4928vIEcrQTnpuWeU(this, this.f14268XoBRSAaYbLdH);
        this.f14255JMlC = true;
    }

    /* JADX INFO: renamed from: 㖏nㅋÌᆺpᮓu㦵WᗴõᚤeᐤU㜵ÈᥕÉᤕÚᖒz㰩ûᵅy㸤ÅᓱÃ, reason: contains not printable characters */
    public void m14307npuWeUzy(boolean z) {
        this.f14291MlCixm = z | this.f14291MlCixm;
        this.f14274Cixm = true;
        m14329bLdHgwGPDjtfZs();
    }

    /* JADX INFO: renamed from: 㗲YῗÐᦙb㡤Ó㒗L㑇d㕝Hⱡìᦁg㜈wᅔáᱮG㧞P㠪DὧjᶞÇᡃtᘋâᓨÛ㛿fᗆÁ㫼à㾟Zトè㡎ÙṖs㫆N, reason: contains not printable characters */
    public void m14308YbLdHgwGPDjtfZsN(OnScrollListener onScrollListener) {
        if (this.f14267hKqkFVO == null) {
            this.f14267hKqkFVO = new ArrayList();
        }
        this.f14267hKqkFVO.add(onScrollListener);
    }

    /* JADX INFO: renamed from: 㗿ÏᯚÂᇞq㻢ÍὶkᱨF㩍V㞎çⱼO㴀Õ㗾ØᦏXᅀÞⵓöㅸÒ㬟äₙoቘBḸíᅉüከÎⴽÔ㣕ý㠠R㵆SሁAᖣÑᲱaᥢêᚗã㡋æⷓY, reason: contains not printable characters */
    public void m14309qkFVOXoBRSAaY(boolean z) {
        int i = this.f14264SAaYbLdH - 1;
        this.f14264SAaYbLdH = i;
        if (i < 1) {
            this.f14264SAaYbLdH = 0;
            if (z) {
                m14256VOXoBRSAa();
                m14262XoBRSAaYbLdHgw();
            }
        }
    }

    /* JADX INFO: renamed from: 㘎s㜥N㙇JↈÀᴅð㕞MᘈéᙪúⰠlⰻþⴾùᲘòᓡÿ㦻C, reason: contains not printable characters */
    public void m14310sNJMlC() {
        this.f14241EcrQTnpuW = null;
        this.f14262kFVOXoBRSAaY = null;
        this.f14296JMlC = null;
        this.f14236RSAaYbLdHg = null;
    }

    /* JADX INFO: renamed from: 㚵ÓὗLቱd㰀Hⶓì㸿g㖗wㄮáㅩGᓯPᒃD㻧jᛁÇᡲtቴâᢿÛ㭸fⲹÁᜄàᏖZᎬèᔋÙ㳁sᗘNỢJᣊÀ㿛ð㜉Mኋé, reason: contains not printable characters */
    public final void m14311LdHgwGPDjtfZsNJM() {
        this.f14257puWeUzyh.m14578zyhKqkFVOX(1);
        m14290sNJMlCixm(this.f14257puWeUzyh);
        this.f14257puWeUzyh.f14394fZsNJMl = false;
        m14336hKqkFVOX();
        this.f14301jtfZsNJMlC.m14755jtfZsNJMlC();
        m14278zyhKq();
        m14271TnpuWeUzyhK();
        m14281xb182ba07();
        State state = this.f14257puWeUzyh;
        state.f14396lCixm = state.f14402YbLdHgwGPDjtfZsN && this.f14308x9b5a29ab;
        this.f14308x9b5a29ab = false;
        this.f14284EcrQTnpuWeUzyhK = false;
        state.f14400puWeUzyhK = state.f14392DjtfZs;
        state.f14404jtfZsNJMlC = this.f14259XoBRSAaYbLdHgw.getItemCount();
        m14315ixm(this.f14244lCixm);
        if (this.f14257puWeUzyh.f14402YbLdHgwGPDjtfZsN) {
            int iM13803qkFVOXoBRSAaY = this.f14290LdHgwGPDjtfZsNJM.m13803qkFVOXoBRSAaY();
            for (int i = 0; i < iM13803qkFVOXoBRSAaY; i++) {
                ViewHolder viewHolderM14220Cixm = m14220Cixm(this.f14290LdHgwGPDjtfZsNJM.m13802jtfZsNJMlC(i));
                if (!viewHolderM14220Cixm.shouldIgnore() && (!viewHolderM14220Cixm.isInvalid() || this.f14259XoBRSAaYbLdHgw.hasStableIds())) {
                    this.f14301jtfZsNJMlC.m14758oBRSAaY(viewHolderM14220Cixm, this.f14238hKqkFVOXoB.m14366lCixm(this.f14257puWeUzyh, viewHolderM14220Cixm, ItemAnimator.m14361oBRSAaY(viewHolderM14220Cixm), viewHolderM14220Cixm.getUnmodifiedPayloads()));
                    if (this.f14257puWeUzyh.f14396lCixm && viewHolderM14220Cixm.isUpdated() && !viewHolderM14220Cixm.isRemoved() && !viewHolderM14220Cixm.shouldIgnore() && !viewHolderM14220Cixm.isInvalid()) {
                        this.f14301jtfZsNJMlC.m14750ixm(m14314MlCixm(viewHolderM14220Cixm), viewHolderM14220Cixm);
                    }
                }
            }
        }
        if (this.f14257puWeUzyh.f14392DjtfZs) {
            m14266vIEcrQTnpuWeUz();
            State state2 = this.f14257puWeUzyh;
            boolean z = state2.f14405qkFVOXoBRSAaY;
            state2.f14405qkFVOXoBRSAaY = false;
            this.f14263eUzyhK.mo13982OXoBRSAaYbLdHg(this.f14280EcrQTnpuWeUz, state2);
            this.f14257puWeUzyh.f14405qkFVOXoBRSAaY = z;
            for (int i2 = 0; i2 < this.f14290LdHgwGPDjtfZsNJM.m13803qkFVOXoBRSAaY(); i2++) {
                ViewHolder viewHolderM14220Cixm2 = m14220Cixm(this.f14290LdHgwGPDjtfZsNJM.m13802jtfZsNJMlC(i2));
                if (!viewHolderM14220Cixm2.shouldIgnore() && !this.f14301jtfZsNJMlC.m14747lCixm(viewHolderM14220Cixm2)) {
                    int iM14361oBRSAaY = ItemAnimator.m14361oBRSAaY(viewHolderM14220Cixm2);
                    boolean zHasAnyOfTheFlags = viewHolderM14220Cixm2.hasAnyOfTheFlags(Segment.SIZE);
                    if (!zHasAnyOfTheFlags) {
                        iM14361oBRSAaY |= Buffer.SEGMENTING_THRESHOLD;
                    }
                    ItemAnimator.ItemHolderInfo itemHolderInfoM14366lCixm = this.f14238hKqkFVOXoB.m14366lCixm(this.f14257puWeUzyh, viewHolderM14220Cixm2, iM14361oBRSAaY, viewHolderM14220Cixm2.getUnmodifiedPayloads());
                    if (zHasAnyOfTheFlags) {
                        m14295qkFVOXoBRSAaY(viewHolderM14220Cixm2, itemHolderInfoM14366lCixm);
                    } else {
                        this.f14301jtfZsNJMlC.m14752zyhKqkFVOX(viewHolderM14220Cixm2, itemHolderInfoM14366lCixm);
                    }
                }
            }
            m14279DjtfZsNJMl();
        } else {
            m14279DjtfZsNJMl();
        }
        m14258JMlC();
        m14312Cixm(false);
        this.f14257puWeUzyh.f14407oBRSAaY = 2;
    }

    /* JADX INFO: renamed from: 㞨ò㐯ÿ㢣Cㅲµ㿵ñ㓛åᄗiᅿxሒmᑆË㫔ë㻄ᅓ㫝ᾓᚚ㤠㷗ᘝⵙᑌᘻ, reason: contains not printable characters */
    public void m14312Cixm(boolean z) {
        if (this.f14270x6428a58a < 1) {
            this.f14270x6428a58a = 1;
        }
        if (!z && !this.f14302Cixm) {
            this.f14292ixm = false;
        }
        if (this.f14270x6428a58a == 1) {
            if (z && this.f14292ixm && !this.f14302Cixm && this.f14263eUzyhK != null && this.f14259XoBRSAaYbLdHgw != null) {
                m14261RSAaY();
            }
            if (!this.f14302Cixm) {
                this.f14292ixm = false;
            }
        }
        this.f14270x6428a58a--;
    }

    /* JADX INFO: renamed from: 㞴Û㐂fⳋÁᲑà㴤Z㐻è㪂ÙㅠsᄮNぼJⱅÀᛏðጷMảéႎú㧺lⲧþᔞù㦈ò㗘ÿ㚦CᏊµ㬄ñừå㦃iᠱxᾑmᾦËᯐëᢐሃ㹙㓫㬓, reason: contains not printable characters */
    public boolean m14313fZsNJMlCixm(int i, int i2) {
        return getScrollingChildHelper().m4882EcrQTnpuWeU(i, i2);
    }

    /* JADX INFO: renamed from: 㞸ðፉM㛹é㤮úᶛlሂþᡑùᏼò㣠ÿ㗪Cⲟµ㠭ñᑩå㝂i㓚xㄵm㮶Ëᢙëᜎ㥔Ⱳᜱ㒱㣩㛴ዉᅒ㞂㬐㶶ㄸ㼺㙚ᚴ㛋, reason: contains not printable characters */
    public long m14314MlCixm(ViewHolder viewHolder) {
        return this.f14259XoBRSAaYbLdHgw.hasStableIds() ? viewHolder.getItemId() : viewHolder.mPosition;
    }

    /* JADX INFO: renamed from: 㟳åᦡiᠣxチm㸄Ë㡵ë㕨ㆥᏡ㱢㹴ᐢ㦖㤅, reason: contains not printable characters */
    public final void m14315ixm(int[] iArr) {
        int iM13803qkFVOXoBRSAaY = this.f14290LdHgwGPDjtfZsNJM.m13803qkFVOXoBRSAaY();
        if (iM13803qkFVOXoBRSAaY == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i = Integer.MAX_VALUE;
        int i2 = BRSAaYbLdHgw.MUTABLE_FLAG_MASK;
        for (int i3 = 0; i3 < iM13803qkFVOXoBRSAaY; i3++) {
            ViewHolder viewHolderM14220Cixm = m14220Cixm(this.f14290LdHgwGPDjtfZsNJM.m13802jtfZsNJMlC(i3));
            if (!viewHolderM14220Cixm.shouldIgnore()) {
                int layoutPosition = viewHolderM14220Cixm.getLayoutPosition();
                if (layoutPosition < i) {
                    i = layoutPosition;
                }
                if (layoutPosition > i2) {
                    i2 = layoutPosition;
                }
            }
        }
        iArr[0] = i;
        iArr[1] = i2;
    }

    /* JADX INFO: renamed from: 㠲ÈẦÉ㶫ÚᮊzṲûᯛyㆃÅ㧟ÃᑭÄᄑïᗢÝᘽhₖôⲇK㔗Ï㧯Â㯋q, reason: contains not printable characters */
    public void m14316zyhKq(ViewHolder viewHolder, ItemAnimator.ItemHolderInfo itemHolderInfo, ItemAnimator.ItemHolderInfo itemHolderInfo2) {
        m14324qkFVOXoBRSAaY(viewHolder);
        viewHolder.setIsRecyclable(false);
        if (this.f14238hKqkFVOXoB.mo14372ixm(viewHolder, itemHolderInfo, itemHolderInfo2)) {
            m14306EcrQTnpuWeUzy();
        }
    }

    /* JADX INFO: renamed from: 㢕þḆù㸍òㅦÿ㵠CᎣµ㬵ñደå㘄i㰘xᴺmἬË㻚ë㑣ዦᎦ㪗ⰳ㮠ᄶᣍᾊ㡜ᬟჟ, reason: contains not printable characters */
    public void m14317Cixm(int i) {
        int iM13803qkFVOXoBRSAaY = this.f14290LdHgwGPDjtfZsNJM.m13803qkFVOXoBRSAaY();
        for (int i2 = 0; i2 < iM13803qkFVOXoBRSAaY; i2++) {
            this.f14290LdHgwGPDjtfZsNJM.m13802jtfZsNJMlC(i2).offsetTopAndBottom(i);
        }
    }

    /* JADX INFO: renamed from: 㢺ëᑧ㻪ጛểᴰⳤ㘺㿖ᮛᇯㆯ㣚ᑁⅲᩆ, reason: contains not printable characters */
    public final void m14318() {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.f14236RSAaYbLdHg;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.f14236RSAaYbLdHg.isFinished();
        } else {
            zIsFinished = false;
        }
        EdgeEffect edgeEffect2 = this.f14262kFVOXoBRSAaY;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.f14262kFVOXoBRSAaY.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f14296JMlC;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.f14296JMlC.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f14241EcrQTnpuW;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.f14241EcrQTnpuW.isFinished();
        }
        if (zIsFinished) {
            ViewCompat.m4975YbLdHgwG(this);
        }
    }

    /* JADX INFO: renamed from: 㣩A㛴Ñዉaᅒê㞂ã㬐æ㶶YㄸÐ㼺b㙚ÓᚴL㛋dἷHစì㦁g㤂w㕟á㽛GᕴP㘰D㼔jጏÇ㼴t㕐â㖯Û㧢fⳏÁ㛶à㴫Z㠹è, reason: contains not printable characters */
    public final boolean m14319AaYbLdHgwGPDjtfZ(int i, int i2) {
        m14315ixm(this.f14244lCixm);
        int[] iArr = this.f14244lCixm;
        return (iArr[0] == i && iArr[1] == i2) ? false : true;
    }

    /* JADX INFO: renamed from: 㤲H㖉ì㜮gᳳwᥰáネGኔPፄDჂj㵸Çᖽt㟷âᔟÛⲠfᑲÁᅙà㹠Zみè㾎Ùᄃs㡪N㕄J㚖ÀけðⅤMᙵé㗯ú㫻l㡰þてùᖱòⳮÿ, reason: contains not printable characters */
    public void m14320HgwGPDjtfZsNJMl(int i) {
        int iM13803qkFVOXoBRSAaY = this.f14290LdHgwGPDjtfZsNJM.m13803qkFVOXoBRSAaY();
        for (int i2 = 0; i2 < iM13803qkFVOXoBRSAaY; i2++) {
            this.f14290LdHgwGPDjtfZsNJM.m13802jtfZsNJMlC(i2).offsetLeftAndRight(i);
        }
    }

    /* JADX INFO: renamed from: 㥁èỺÙⰂsⱊN㴾J㹆À㕾ð㖵M㾍é㗬úⱗlᖌþㄩù㲊òⱑÿ㐳Cᒶµ㸣ñ㨜å㽢i㧂xụm㴆Ëᓌë㗉㡷Ჸ㓟㣰㾷, reason: contains not printable characters */
    public void m14321sNJMlCixm(OnItemTouchListener onItemTouchListener) {
        this.f14245xb13f1487.remove(onItemTouchListener);
        if (this.f14299VOXoBRSAaYb == onItemTouchListener) {
            this.f14299VOXoBRSAaYb = null;
        }
    }

    /* JADX INFO: renamed from: 㧩x㽠mᠡËዋëⳟᔇⱣᤏᰕᵖ㻥ἐᄾ㞖, reason: contains not printable characters */
    public final void m14322xm(Context context, String str, AttributeSet attributeSet, int i, int i2) {
        Object[] objArr;
        Constructor constructor;
        if (str != null) {
            String strTrim = str.trim();
            if (strTrim.isEmpty()) {
                return;
            }
            String strM14240EcrQTnpuW = m14240EcrQTnpuW(context, strTrim);
            try {
                Class<? extends U> clsAsSubclass = Class.forName(strM14240EcrQTnpuW, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(LayoutManager.class);
                try {
                    constructor = clsAsSubclass.getConstructor(f14227xad4fce11);
                    objArr = new Object[]{context, attributeSet, Integer.valueOf(i), Integer.valueOf(i2)};
                } catch (NoSuchMethodException e) {
                    objArr = null;
                    try {
                        constructor = clsAsSubclass.getConstructor(null);
                    } catch (NoSuchMethodException e2) {
                        e2.initCause(e);
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + strM14240EcrQTnpuW, e2);
                    }
                }
                constructor.setAccessible(true);
                setLayoutManager((LayoutManager) constructor.newInstance(objArr));
            } catch (ClassCastException e3) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + strM14240EcrQTnpuW, e3);
            } catch (ClassNotFoundException e4) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + strM14240EcrQTnpuW, e4);
            } catch (IllegalAccessException e5) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + strM14240EcrQTnpuW, e5);
            } catch (InstantiationException e6) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + strM14240EcrQTnpuW, e6);
            } catch (InvocationTargetException e7) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + strM14240EcrQTnpuW, e7);
            }
        }
    }

    /* JADX INFO: renamed from: 㧮èㅎÙㄖsミNᐹJᏇÀㄎðắM㢜é㛄úაl㞼þ㮔ù㺜ò㘴ÿ㖅C㧚µ㹏ñ㶿å㘓i, reason: contains not printable characters */
    public void m14323sNJMlCi() {
        ViewHolder viewHolder;
        int iM13803qkFVOXoBRSAaY = this.f14290LdHgwGPDjtfZsNJM.m13803qkFVOXoBRSAaY();
        for (int i = 0; i < iM13803qkFVOXoBRSAaY; i++) {
            View viewM13802jtfZsNJMlC = this.f14290LdHgwGPDjtfZsNJM.m13802jtfZsNJMlC(i);
            ViewHolder viewHolderM14305zyhK = m14305zyhK(viewM13802jtfZsNJMlC);
            if (viewHolderM14305zyhK != null && (viewHolder = viewHolderM14305zyhK.mShadowingHolder) != null) {
                View view = viewHolder.itemView;
                int left = viewM13802jtfZsNJMlC.getLeft();
                int top = viewM13802jtfZsNJMlC.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
    }

    /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY, reason: contains not printable characters */
    public final void m14324qkFVOXoBRSAaY(ViewHolder viewHolder) {
        View view = viewHolder.itemView;
        boolean z = view.getParent() == this;
        this.f14280EcrQTnpuWeUz.m14521XoBRSAaYbLdHgw(m14305zyhK(view));
        if (viewHolder.isTmpDetached()) {
            this.f14290LdHgwGPDjtfZsNJM.m13797ixm(view, -1, view.getLayoutParams(), true);
        } else if (z) {
            this.f14290LdHgwGPDjtfZsNJM.m13800YbLdHgwGPDjtfZsN(view);
        } else {
            this.f14290LdHgwGPDjtfZsNJM.m13787EcrQTnpuWeUzy(view, true);
        }
    }

    /* JADX INFO: renamed from: 㬾JሷÀ㸂ð㳽Mፊé㧼úᳵlᅈþ㹓ùⴴò㤽ÿổC, reason: contains not printable characters */
    public final int m14325JMlC(View view) {
        int id = view.getId();
        while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
            view = ((ViewGroup) view).getFocusedChild();
            if (view.getId() != -1) {
                id = view.getId();
            }
        }
        return id;
    }

    /* JADX INFO: renamed from: 㮁ä㖒o㲽B㒳íᇆü㨞Î㠅Ôၒý㤎R㜒SᐲAⶡÑⅾa㑉ê㒋ãᅺæဃYᝤÐ㒲b㓩ÓᥭL㐱dᔧHẜìᇊg㰟w㮡áჁGⷘPℬD㩒jᕩÇ, reason: contains not printable characters */
    public void m14326oBRSAaYbLdHgwGPDj(int i, int i2, Interpolator interpolator) {
        m14249xa7fb02d5(i, i2, interpolator, BRSAaYbLdHgw.MUTABLE_FLAG_MASK);
    }

    /* JADX INFO: renamed from: 㮼CⰢµ㛯ñጥåⲃi㸏xⱖmᵳËḰëጓᒯ㲂ᇍᖖᓪ㛥ᰎṰ㽾㐕㦋ላヘᾧ㯌ᙺᕣ, reason: contains not printable characters */
    public void m14327Cixm(int i) {
        if (this.f14263eUzyhK == null) {
            return;
        }
        setScrollState(2);
        this.f14263eUzyhK.mo14125qkFVOXoBRS(i);
        awakenScrollBars();
    }

    /* JADX INFO: renamed from: 㰋Dⱙj㫇Çᕃtℌâ㸰Û㻺fぴÁᾌàⰭZᭋè㵩ÙⱎsↇNᴚJ㲦Àᨉð, reason: contains not printable characters */
    public void m14328DjtfZsNJ(OnScrollListener onScrollListener) {
        List list = this.f14267hKqkFVO;
        if (list != null) {
            list.remove(onScrollListener);
        }
    }

    /* JADX INFO: renamed from: 㰦Ð㬤bᴓÓ㓤LᬬdჽHៗìᑶgᘵw㝹áᬌGᛌPぇD㞇j㮫Ç㾒tᶋâ㢲Û㔺f㳯ÁᓊàᙞZ㾋èⱋÙ㿷s, reason: contains not printable characters */
    public void m14329bLdHgwGPDjtfZs() {
        int iM13790fZsNJMl = this.f14290LdHgwGPDjtfZsNJM.m13790fZsNJMl();
        for (int i = 0; i < iM13790fZsNJMl; i++) {
            ViewHolder viewHolderM14220Cixm = m14220Cixm(this.f14290LdHgwGPDjtfZsNJM.m13792lCixm(i));
            if (viewHolderM14220Cixm != null && !viewHolderM14220Cixm.shouldIgnore()) {
                viewHolderM14220Cixm.addFlags(6);
            }
        }
        m14229yhKqkFVOX();
        this.f14280EcrQTnpuWeUz.m14532ixm();
    }

    /* JADX INFO: renamed from: 㱜ÈᙜÉၼÚᄝzᵱû㿢yᶲÅ㳆Ã㾕Ä㝭ïᠯÝክhặôဤKᑋÏᓹÂềq㢼ÍㅗkⶠFṉV㖘çびOἵÕ㧋Ø㟒XᅍÞ, reason: contains not printable characters */
    public final void m14330zyhKqkFVOX() {
        m14276xad4fce11();
        setScrollState(0);
    }

    /* JADX INFO: renamed from: 㲉Vェç㘵O㚑ÕዹØᜍX㯛ÞがöᅖÒ㞰äゲoㆶBᳬí㖷ü㵴ÎᐞÔ㝐ýჷRⷁSᙶA㡺Ñᖩaὄê㠵ãᐜæ㔸YᎧÐ㿇b㦒Ó, reason: contains not printable characters */
    public String m14331VOXoBRSAaYb() {
        return " " + super.toString() + ", adapter:" + this.f14259XoBRSAaYbLdHgw + ", layout:" + this.f14263eUzyhK + ", context:" + getContext();
    }

    /* JADX INFO: renamed from: 㳎Ðፁb㶸ÓḒLሏd㩮Hᣖì㥖gⱺw㵎á㫑GჰP㳲DᣓjቊÇ㓁t㫓â, reason: contains not printable characters */
    public void m14332bLdHgwGPDjt(int i) {
        if (this.f14302Cixm) {
            return;
        }
        m14291MlCixm();
        LayoutManager layoutManager = this.f14263eUzyhK;
        if (layoutManager == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            layoutManager.mo14125qkFVOXoBRS(i);
            awakenScrollBars();
        }
    }

    /* JADX INFO: renamed from: 㳚ÿፒC㭙µᅮñ㪢å㜀i㲐xᨋmぐË㤃ë㧉ဂ, reason: contains not printable characters */
    public ViewHolder m14333Cixm(View view) {
        View viewM14283YbLdHgwGPDjtfZsN = m14283YbLdHgwGPDjtfZsN(view);
        if (viewM14283YbLdHgwGPDjtfZsN == null) {
            return null;
        }
        return m14305zyhK(viewM14283YbLdHgwGPDjtfZsN);
    }

    /* JADX INFO: renamed from: 㴊j㠌ÇᓉtᗚâᕛÛᴠf㟎Á㬚à㔿ZᇒèᏑÙឰsᨧNᨀJ㑹ÀᤙðᓽMᘪéხúᧇl㯠þᢰù㖑òちÿአC㣫µᮯñ, reason: contains not printable characters */
    public final void m14334jtfZsNJMlC() {
        m14336hKqkFVOX();
        m14278zyhKq();
        this.f14257puWeUzyh.m14578zyhKqkFVOX(6);
        this.f14258RSAaY.m13715fZsNJMl();
        this.f14257puWeUzyh.f14404jtfZsNJMlC = this.f14259XoBRSAaYbLdHgw.getItemCount();
        this.f14257puWeUzyh.f14393RSAaYb = 0;
        if (this.f14253VOXoBRSAa != null && this.f14259XoBRSAaYbLdHgw.canRestoreState()) {
            Parcelable parcelable = this.f14253VOXoBRSAa.f14375VOXoBRSAa;
            if (parcelable != null) {
                this.f14263eUzyhK.mo14098hKqkFVOXoB(parcelable);
            }
            this.f14253VOXoBRSAa = null;
        }
        State state = this.f14257puWeUzyh;
        state.f14400puWeUzyhK = false;
        this.f14263eUzyhK.mo13982OXoBRSAaYbLdHg(this.f14280EcrQTnpuWeUz, state);
        State state2 = this.f14257puWeUzyh;
        state2.f14405qkFVOXoBRSAaY = false;
        state2.f14402YbLdHgwGPDjtfZsN = state2.f14402YbLdHgwGPDjtfZsN && this.f14238hKqkFVOXoB != null;
        state2.f14407oBRSAaY = 4;
        m14258JMlC();
        m14312Cixm(false);
    }

    /* JADX INFO: renamed from: 㷅t㬫âⲞÛⴌfⱘÁ㯎à㮟Z㠊è㠢Ùㅻs㟡NᎾJᮃÀ㡙ð㚷M㟉éᦍúㆢlṬþ㯈ùጤòㄌÿ㾔Cᄣµ㽦ñ㲮å㙹iᙆxỮm㔒Ë㺑ë㻰, reason: contains not printable characters */
    public ViewHolder m14335tfZsNJMlCixm(int i) {
        ViewHolder viewHolder = null;
        if (this.f14274Cixm) {
            return null;
        }
        int iM13790fZsNJMl = this.f14290LdHgwGPDjtfZsNJM.m13790fZsNJMl();
        for (int i2 = 0; i2 < iM13790fZsNJMl; i2++) {
            ViewHolder viewHolderM14220Cixm = m14220Cixm(this.f14290LdHgwGPDjtfZsNJM.m13792lCixm(i2));
            if (viewHolderM14220Cixm != null && !viewHolderM14220Cixm.isRemoved() && m14287Cixm(viewHolderM14220Cixm) == i) {
                if (!this.f14290LdHgwGPDjtfZsNJM.m13801zyhKq(viewHolderM14220Cixm.itemView)) {
                    return viewHolderM14220Cixm;
                }
                viewHolder = viewHolderM14220Cixm;
            }
        }
        return viewHolder;
    }

    /* JADX INFO: renamed from: 㷇h㤳ôㄪKⴆÏ㪣Âᄐq㒨ÍṎk㳊F㺍V㸐ç㫎O㷆Õ㵱ØឤX, reason: contains not printable characters */
    public void m14336hKqkFVOX() {
        int i = this.f14270x6428a58a + 1;
        this.f14270x6428a58a = i;
        if (i != 1 || this.f14302Cixm) {
            return;
        }
        this.f14292ixm = false;
    }

    /* JADX INFO: renamed from: 㷊Vᗨç㝧O㻋ÕᮟØ㻫XᬧÞḪöḽÒᴇäㇱoᾢB㧫í㴁üᢗÎ㥌Ô㛛ý㚯RᗭSⰮAᡌÑⵀaၐê㬻ãⶼæ, reason: contains not printable characters */
    public boolean m14337VOXoBRSAa(AccessibilityEvent accessibilityEvent) {
        if (!m14340oBRSAaYbLdHgwGPD()) {
            return false;
        }
        int iM5312zyhKqkFVOX = accessibilityEvent != null ? AccessibilityEventCompat.m5312zyhKqkFVOX(accessibilityEvent) : 0;
        this.f14303tfZsNJMlCixm |= iM5312zyhKqkFVOX != 0 ? iM5312zyhKqkFVOX : 0;
        return true;
    }

    /* JADX INFO: renamed from: 㸣Û㨜f㽢Á㧂àụZ㴆èᓌÙ㗉s㡷NᲸJ㓟À㣰ð㾷Mㅛé㦄ú㑊l㼰þᴼù, reason: contains not printable characters */
    public void m14338fZsNJMl(int i, int i2) {
    }

    /* JADX INFO: renamed from: 㺥O㟿ÕዥØㄣX㠬ÞⱉöⵜÒᯄäἊo㸙Bᣇíㇳü㤙ÎᶪÔᰅý㘛RᙦS㞠AᡢÑᚪaᜫêበã㪁æ㻿Y㿏ÐᏕb㻽ÓṛL㵇d㰳Hᄧì㚰g, reason: contains not printable characters */
    public final void m14339OXoBRSAaYbLdHg(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        this.f14266ZsNJMlCixm.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof LayoutParams) {
            LayoutParams layoutParams2 = (LayoutParams) layoutParams;
            if (!layoutParams2.f14357ixm) {
                Rect rect = layoutParams2.f14355EcrQTnpuWeUzy;
                Rect rect2 = this.f14266ZsNJMlCixm;
                rect2.left -= rect.left;
                rect2.right += rect.right;
                rect2.top -= rect.top;
                rect2.bottom += rect.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, this.f14266ZsNJMlCixm);
            offsetRectIntoDescendantCoords(view, this.f14266ZsNJMlCixm);
        }
        this.f14263eUzyhK.mo14395RSAaYbLdHg(this, view, this.f14266ZsNJMlCixm, !this.f14300Cixm, view2 == null);
    }

    /* JADX INFO: renamed from: 㺨ä㮑oጊB㨭íᦈü㼙ÎḓÔ㸚ý㗗R㴩SᇋA㣑Ñᠵa㯅ê㿌ã㴊æ㠌YᓉÐᗚbᕛÓᴠL㟎d㬚H㔿ìᇒgᏑwឰáᨧGᨀP㑹D, reason: contains not printable characters */
    public boolean m14340oBRSAaYbLdHgwGPD() {
        return this.f14264SAaYbLdH > 0;
    }

    /* JADX INFO: renamed from: 㺴o㑼Bᙌíᇤü㿰Î㕗ÔὌýᖨRᨓSニAᾕÑ㓷aᙬêᙽã㣦æ㚋YỼÐᲬb, reason: contains not printable characters */
    public void m14341oBRSAaYb() {
        this.f14258RSAaY = new AdapterHelper(new AdapterHelper.Callback() { // from class: androidx.recyclerview.widget.RecyclerView.6
            @Override // androidx.recyclerview.widget.AdapterHelper.Callback
            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý */
            public void mo13738EcrQTnpuWeUzy(AdapterHelper.UpdateOp updateOp) {
                m14351lCixm(updateOp);
            }

            @Override // androidx.recyclerview.widget.AdapterHelper.Callback
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó */
            public void mo13739RSAaYb(AdapterHelper.UpdateOp updateOp) {
                m14351lCixm(updateOp);
            }

            /* JADX INFO: renamed from: ᙩé㳶úṊlㆰþᴷùむòⲭÿ㗛C㰾µᲆñ㝵åἓiἚx㽝mᣢË㭓ë㮃ᑛ㝷㛜㲎, reason: contains not printable characters */
            public void m14351lCixm(AdapterHelper.UpdateOp updateOp) {
                int i = updateOp.f13847zyhKqkFVOX;
                if (i == 1) {
                    RecyclerView recyclerView = RecyclerView.this;
                    recyclerView.f14263eUzyhK.mo13944GPDjtfZsNJMl(recyclerView, updateOp.f13844EcrQTnpuWeUzy, updateOp.f13845RSAaYb);
                    return;
                }
                if (i == 2) {
                    RecyclerView recyclerView2 = RecyclerView.this;
                    recyclerView2.f14263eUzyhK.mo13972sNJMlCixm(recyclerView2, updateOp.f13844EcrQTnpuWeUzy, updateOp.f13845RSAaYb);
                } else if (i == 4) {
                    RecyclerView recyclerView3 = RecyclerView.this;
                    recyclerView3.f14263eUzyhK.mo13973sNJMlCi(recyclerView3, updateOp.f13844EcrQTnpuWeUzy, updateOp.f13845RSAaYb, updateOp.f13846ixm);
                } else {
                    if (i != 8) {
                        return;
                    }
                    RecyclerView recyclerView4 = RecyclerView.this;
                    recyclerView4.f14263eUzyhK.mo13960NJMlC(recyclerView4, updateOp.f13844EcrQTnpuWeUzy, updateOp.f13845RSAaYb, 1);
                }
            }

            @Override // androidx.recyclerview.widget.AdapterHelper.Callback
            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛 */
            public void mo13740ixm(int i, int i2, Object obj) {
                RecyclerView.this.m14344ZsNJMlCi(i, i2, obj);
                RecyclerView.this.f14308x9b5a29ab = true;
            }

            @Override // androidx.recyclerview.widget.AdapterHelper.Callback
            /* JADX INFO: renamed from: 㐶ÌᐛpぉuፆWἡõⷋe㻇UᐥÈᙈÉᐨÚ㰑z㘐ûኬyᚉÅὕÃ㞨Ä㐯ï㢣Ýㅲh㿵ô㓛K */
            public void mo13741puWeUzyhK(int i, int i2) {
                RecyclerView.this.m14274hKqkFVO(i, i2, true);
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.f14284EcrQTnpuWeUzyhK = true;
                recyclerView.f14257puWeUzyh.f14393RSAaYb += i2;
            }

            @Override // androidx.recyclerview.widget.AdapterHelper.Callback
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò */
            public void mo13742zyhKqkFVOX(int i, int i2) {
                RecyclerView.this.m14257fZsNJMlCix(i, i2);
                RecyclerView.this.f14284EcrQTnpuWeUzyhK = true;
            }

            @Override // androidx.recyclerview.widget.AdapterHelper.Callback
            /* JADX INFO: renamed from: 㥢j㫭Ç㡾t㩟âⰥÛὬf㰆ÁᰝàᄨZ㝀è㘽ÙᏁs㹼N㒯J㓯ÀᙴðᙅMᯞé㟹úᬯlᬚþ㰰ùᘙòწÿᅚCᨁµ */
            public void mo13743jtfZsNJMlC(int i, int i2) {
                RecyclerView.this.m14274hKqkFVO(i, i2, false);
                RecyclerView.this.f14284EcrQTnpuWeUzyhK = true;
            }

            @Override // androidx.recyclerview.widget.AdapterHelper.Callback
            /* JADX INFO: renamed from: 㪒Ï㲼Âᜯq㱌Íᒛk㻘F㭕V㚓ç㾝O㗙Õ㒄ØㅑXኞÞᬎö㩧Ò㛸ä㵳oṂBẼíぱü㶹ÎᚫÔṆý㵅R㟣S㛁AỰÑᧉa㵹êⰆãⶕæᦝY */
            public void mo13744qkFVOXoBRSAaY(int i, int i2) {
                RecyclerView.this.m14260puWeUzyh(i, i2);
                RecyclerView.this.f14284EcrQTnpuWeUzyhK = true;
            }

            @Override // androidx.recyclerview.widget.AdapterHelper.Callback
            /* JADX INFO: renamed from: 㱪o㷡BᧃíᏦüᨖÎ㿘Ô㖺ý㪝RゃSᐙAℋÑ㚣aⶹê㷉ãḹæⱟY */
            public ViewHolder mo13745oBRSAaY(int i) {
                ViewHolder viewHolderM14228vIEcrQTnpuWeU = RecyclerView.this.m14228vIEcrQTnpuWeU(i, true);
                if (viewHolderM14228vIEcrQTnpuWeU == null || RecyclerView.this.f14290LdHgwGPDjtfZsNJM.m13801zyhKq(viewHolderM14228vIEcrQTnpuWeU.itemView)) {
                    return null;
                }
                return viewHolderM14228vIEcrQTnpuWeU;
            }
        });
    }

    /* JADX INFO: renamed from: 㼙jḓÇ㸚t㗗â㴩Ûᇋf㣑Áᠵà㯅Z㿌è㴊Ù㠌sᓉNᗚJᕛÀᴠð㟎M㬚é㔿úᇒl, reason: contains not printable characters */
    public final void m14342jtfZsNJMl(long j, ViewHolder viewHolder, ViewHolder viewHolder2) {
        int iM13803qkFVOXoBRSAaY = this.f14290LdHgwGPDjtfZsNJM.m13803qkFVOXoBRSAaY();
        for (int i = 0; i < iM13803qkFVOXoBRSAaY; i++) {
            ViewHolder viewHolderM14220Cixm = m14220Cixm(this.f14290LdHgwGPDjtfZsNJM.m13802jtfZsNJMlC(i));
            if (viewHolderM14220Cixm != viewHolder && m14314MlCixm(viewHolderM14220Cixm) == j) {
                Adapter adapter = this.f14259XoBRSAaYbLdHgw;
                if (adapter == null || !adapter.hasStableIds()) {
                    throw new IllegalStateException("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:" + viewHolderM14220Cixm + " \n View Holder 2:" + viewHolder + m14331VOXoBRSAaYb());
                }
                throw new IllegalStateException("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:" + viewHolderM14220Cixm + " \n View Holder 2:" + viewHolder + m14331VOXoBRSAaYb());
            }
        }
        Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + viewHolder2 + " cannot be found but it is necessary for " + viewHolder + m14331VOXoBRSAaYb());
    }

    /* JADX INFO: renamed from: 㼸ÐᴝbⱴÓᒽLㄲd㷁H㺳ìⱛgᰢwぷáᶽGᢦP㨴DⲆj㩸Ç㽬tᅥâ㐤Ûᒗf㥃ÁჾàᚸZⅆèᬈÙᦼs㩵N㫁J㕏À㟺ð㾢M㙙éⰿúჺlᙚþ, reason: contains not printable characters */
    public void m14343x9b5a29ab(View view) {
    }

    /* JADX INFO: renamed from: 㾞ZᄸèⲥÙ㓰sⶳNმJ㗍À㕛ðᔀM㰂é㧩ú㽠lᠡþዋùⳟòᔇÿⱣCᤏµᰕñᵖå㻥i, reason: contains not printable characters */
    public void m14344ZsNJMlCi(int i, int i2, Object obj) {
        int i3;
        int iM13790fZsNJMl = this.f14290LdHgwGPDjtfZsNJM.m13790fZsNJMl();
        int i4 = i + i2;
        for (int i5 = 0; i5 < iM13790fZsNJMl; i5++) {
            View viewM13792lCixm = this.f14290LdHgwGPDjtfZsNJM.m13792lCixm(i5);
            ViewHolder viewHolderM14220Cixm = m14220Cixm(viewM13792lCixm);
            if (viewHolderM14220Cixm != null && !viewHolderM14220Cixm.shouldIgnore() && (i3 = viewHolderM14220Cixm.mPosition) >= i && i3 < i4) {
                viewHolderM14220Cixm.addFlags(2);
                viewHolderM14220Cixm.addChangePayload(obj);
                ((LayoutParams) viewM13792lCixm.getLayoutParams()).f14357ixm = true;
            }
        }
        this.f14280EcrQTnpuWeUz.m14535YbLdHgw(i, i2);
    }

    /* JADX INFO: renamed from: 㾫ñ㷧åⵘiᅏxṿmⴉË㙀ë㞸ፉ㛹㤮ᶛሂᡑᏼ㣠㗪ⲟ㠭ᑩ㝂㓚, reason: contains not printable characters */
    public void m14345ixm(int i, int i2) {
        m14326oBRSAaYbLdHgwGPDj(i, i2, null);
    }

    /* JADX INFO: renamed from: 㿮ÃᗻÄἅïᱸÝỻh㳰ô㲋KᘚÏ㣗ÂḥqὸÍ㖦k㗀FⶤV㯽çჵOᕕÕᆞØ㳅XↀÞ, reason: contains not printable characters */
    public void m14346hKqkFVOX(View view) {
        ViewHolder viewHolderM14220Cixm = m14220Cixm(view);
        m14302EcrQTnpuWeUzyhK(view);
        Adapter adapter = this.f14259XoBRSAaYbLdHgw;
        if (adapter != null && viewHolderM14220Cixm != null) {
            adapter.onViewAttachedToWindow(viewHolderM14220Cixm);
        }
        List list = this.f14242;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((OnChildAttachStateChangeListener) this.f14242.get(size)).mo14003RSAaYb(view);
            }
        }
    }

    public RecyclerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f14309hKqkFVOX = new RecyclerViewDataObserver();
        this.f14280EcrQTnpuWeUz = new Recycler();
        this.f14301jtfZsNJMlC = new ViewInfoStore();
        this.f14240lCixm = new Runnable() { // from class: androidx.recyclerview.widget.RecyclerView.1
            @Override // java.lang.Runnable
            public void run() {
                RecyclerView recyclerView = RecyclerView.this;
                if (!recyclerView.f14300Cixm || recyclerView.isLayoutRequested()) {
                    return;
                }
                RecyclerView recyclerView2 = RecyclerView.this;
                if (!recyclerView2.f14276sNJMlCixm) {
                    recyclerView2.requestLayout();
                } else if (recyclerView2.f14302Cixm) {
                    recyclerView2.f14292ixm = true;
                } else {
                    recyclerView2.m14267lCixm();
                }
            }
        };
        this.f14266ZsNJMlCixm = new Rect();
        this.f14252EcrQTnpuWeU = new Rect();
        this.f14277Cixm = new RectF();
        this.f14283YbLdHgw = new ArrayList();
        this.f14248OXoBRS = new ArrayList();
        this.f14245xb13f1487 = new ArrayList();
        this.f14270x6428a58a = 0;
        this.f14274Cixm = false;
        this.f14291MlCixm = false;
        this.f14264SAaYbLdH = 0;
        this.f14285zyhK = 0;
        this.f14247Cixm = new EdgeEffectFactory();
        this.f14238hKqkFVOXoB = new DefaultItemAnimator();
        this.f14307jtfZsNJMl = 0;
        this.f14243x30d4d93a = -1;
        this.f14297Cixm = Float.MIN_VALUE;
        this.f14235yhKqkFVOX = Float.MIN_VALUE;
        this.f14298bLdHgwGPDjtfZs = true;
        this.f14246LdHgwGPDj = new ViewFlinger();
        this.f14293Cixm = f14230sNJMlCi ? new GapWorker.LayoutPrefetchRegistryImpl() : null;
        this.f14257puWeUzyh = new State();
        this.f14284EcrQTnpuWeUzyhK = false;
        this.f14308x9b5a29ab = false;
        this.f14269zyhKq = new ItemAnimatorRestoreListener();
        this.f14255JMlC = false;
        this.f14244lCixm = new int[2];
        this.f14286EcrQTnpuWeUzy = new int[2];
        this.f14249kFVOXoB = new int[2];
        this.f14265TnpuWeUzyhK = new int[2];
        this.f14287npuWeUzy = new ArrayList();
        this.f14268XoBRSAaYbLdH = new Runnable() { // from class: androidx.recyclerview.widget.RecyclerView.2
            @Override // java.lang.Runnable
            public void run() {
                ItemAnimator itemAnimator = RecyclerView.this.f14238hKqkFVOXoB;
                if (itemAnimator != null) {
                    itemAnimator.mo13865xm();
                }
                RecyclerView.this.f14255JMlC = false;
            }
        };
        this.f14273RSAaYbLdHgwGPDjt = 0;
        this.f14294 = 0;
        this.f14233GPDjtfZsNJMl = new ViewInfoStore.ProcessCallback() { // from class: androidx.recyclerview.widget.RecyclerView.4
            @Override // androidx.recyclerview.widget.ViewInfoStore.ProcessCallback
            /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
            public void mo14347EcrQTnpuWeUzy(ViewHolder viewHolder, ItemAnimator.ItemHolderInfo itemHolderInfo, ItemAnimator.ItemHolderInfo itemHolderInfo2) {
                RecyclerView.this.m14232DjtfZs(viewHolder, itemHolderInfo, itemHolderInfo2);
            }

            @Override // androidx.recyclerview.widget.ViewInfoStore.ProcessCallback
            /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
            public void mo14348RSAaYb(ViewHolder viewHolder, ItemAnimator.ItemHolderInfo itemHolderInfo, ItemAnimator.ItemHolderInfo itemHolderInfo2) {
                viewHolder.setIsRecyclable(false);
                RecyclerView recyclerView = RecyclerView.this;
                if (recyclerView.f14274Cixm) {
                    if (recyclerView.f14238hKqkFVOXoB.mo14362EcrQTnpuWeUzy(viewHolder, viewHolder, itemHolderInfo, itemHolderInfo2)) {
                        RecyclerView.this.m14306EcrQTnpuWeUzy();
                    }
                } else if (recyclerView.f14238hKqkFVOXoB.mo14364RSAaYb(viewHolder, itemHolderInfo, itemHolderInfo2)) {
                    RecyclerView.this.m14306EcrQTnpuWeUzy();
                }
            }

            @Override // androidx.recyclerview.widget.ViewInfoStore.ProcessCallback
            /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
            public void mo14349ixm(ViewHolder viewHolder, ItemAnimator.ItemHolderInfo itemHolderInfo, ItemAnimator.ItemHolderInfo itemHolderInfo2) {
                RecyclerView.this.f14280EcrQTnpuWeUz.m14521XoBRSAaYbLdHgw(viewHolder);
                RecyclerView.this.m14316zyhKq(viewHolder, itemHolderInfo, itemHolderInfo2);
            }

            @Override // androidx.recyclerview.widget.ViewInfoStore.ProcessCallback
            /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
            public void mo14350zyhKqkFVOX(ViewHolder viewHolder) {
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.f14263eUzyhK.m14396GPDjtfZsNJ(viewHolder.itemView, recyclerView.f14280EcrQTnpuWeUz);
            }
        };
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f14289sNJMlC = viewConfiguration.getScaledTouchSlop();
        this.f14297Cixm = ViewConfigurationCompat.m5126jtfZsNJMlC(viewConfiguration, context);
        this.f14235yhKqkFVOX = ViewConfigurationCompat.m5120fZsNJMl(viewConfiguration, context);
        this.f14305oBRSAaYbLdHgwGPD = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f14237yhKqkFVOXoB = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.f14238hKqkFVOXoB.m14367sNJMlCixm(this.f14269zyhKq);
        m14341oBRSAaYb();
        m14300qkFVOXoB();
        m14293xm();
        if (ViewCompat.m4987AaYbLdHgwGPDjtfZ(this) == 0) {
            ViewCompat.m4947AaYbLdH(this, 1);
        }
        this.f14234vIEcrQTnpuWeU = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new RecyclerViewAccessibilityDelegate(this));
        int[] iArr = androidx.recyclerview.R.styleable.RecyclerView;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i, 0);
        ViewCompat.m4944Cixm(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, i, 0);
        String string = typedArrayObtainStyledAttributes.getString(androidx.recyclerview.R.styleable.RecyclerView_layoutManager);
        if (typedArrayObtainStyledAttributes.getInt(androidx.recyclerview.R.styleable.RecyclerView_android_descendantFocusability, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.f14260zyhKqkFVO = typedArrayObtainStyledAttributes.getBoolean(androidx.recyclerview.R.styleable.RecyclerView_android_clipToPadding, true);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(androidx.recyclerview.R.styleable.RecyclerView_fastScrollEnabled, false);
        this.f14272YbLdHgwGPDjtfZsN = z;
        if (z) {
            m14238fZsNJMlCixm((StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(androidx.recyclerview.R.styleable.RecyclerView_fastScrollVerticalThumbDrawable), typedArrayObtainStyledAttributes.getDrawable(androidx.recyclerview.R.styleable.RecyclerView_fastScrollVerticalTrackDrawable), (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(androidx.recyclerview.R.styleable.RecyclerView_fastScrollHorizontalThumbDrawable), typedArrayObtainStyledAttributes.getDrawable(androidx.recyclerview.R.styleable.RecyclerView_fastScrollHorizontalTrackDrawable));
        }
        typedArrayObtainStyledAttributes.recycle();
        m14322xm(context, string, attributeSet, i, 0);
        int[] iArr2 = f14224sNJMl;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i, 0);
        ViewCompat.m4944Cixm(this, context, iArr2, attributeSet, typedArrayObtainStyledAttributes2, i, 0);
        boolean z2 = typedArrayObtainStyledAttributes2.getBoolean(0, true);
        typedArrayObtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return GTuSOo.peVNIowg;
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z) {
        if (z != this.f14302Cixm) {
            m14286RSAaYbLdHgwGP(IlwauBJaofeFM.AYjlLHEHPws);
            if (z) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
                this.f14302Cixm = true;
                this.f14256LdHgwGPDjtfZ = true;
                m14291MlCixm();
                return;
            }
            this.f14302Cixm = false;
            if (this.f14292ixm && this.f14263eUzyhK != null && this.f14259XoBRSAaYbLdHgw != null) {
                requestLayout();
            }
            this.f14292ixm = false;
        }
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: androidx.recyclerview.widget.RecyclerView.SavedState.1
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
        public Parcelable f14375VOXoBRSAa;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f14375VOXoBRSAa = parcel.readParcelable(classLoader == null ? LayoutManager.class.getClassLoader() : classLoader);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeParcelable(this.f14375VOXoBRSAa, 0);
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public void m14552EcrQTnpuWeUzy(SavedState savedState) {
            this.f14375VOXoBRSAa = savedState.f14375VOXoBRSAa;
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public final Rect f14355EcrQTnpuWeUzy;

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public boolean f14356RSAaYb;

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public boolean f14357ixm;

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public ViewHolder f14358zyhKqkFVOX;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f14355EcrQTnpuWeUzy = new Rect();
            this.f14357ixm = true;
            this.f14356RSAaYb = false;
        }

        /* JADX INFO: renamed from: ဢóᰆÊ㷀ÜⶔÆ㩅ªᬍºዡEዊcᚙrᑒî㳌QዿøⰇTὮnᐪÌ㡫pᐷu㛤W㼃õⅦe㨤UᶴÈ㖿ÉἱÚὟz㪸ûⅱyⱪÅクÃ㯯Äẵï㐬Ý, reason: contains not printable characters */
        public boolean m14493EcrQTnpuWeUzy() {
            return this.f14358zyhKqkFVOX.isUpdated();
        }

        /* JADX INFO: renamed from: Ꮚý㬄RừS㦃AᠱÑᾑaᾦêᯐãᢐæሃY㹙Ð㓫b㬓Ó, reason: contains not printable characters */
        public boolean m14494RSAaYb() {
            return this.f14358zyhKqkFVOX.isInvalid();
        }

        /* JADX INFO: renamed from: Ɒå㨟iᶬxⰶm㨙Ëᥡëዽፑᔷ㐪㲵ⱇႸ㫟ᴍရឲẔᙁἇ㠛, reason: contains not printable characters */
        public boolean m14495ixm() {
            return this.f14358zyhKqkFVOX.isRemoved();
        }

        /* JADX INFO: renamed from: 㓕È㬷É㪄Ú㬴z㘃û㥑y㗦Å㩓Ã㒐ÄᣱïⶌÝᆴh㧾ôⶦKㅍÏᆆÂ㼁qンÍ㐒k㧧FሿV㬖çἝOᕥÕ㗅ØᆢXἪÞ㺥ö㟿Ò, reason: contains not printable characters */
        public int m14496zyhKqkFVOX() {
            return this.f14358zyhKqkFVOX.getLayoutPosition();
        }

        public LayoutParams(int i, int i2) {
            super(i, i2);
            this.f14355EcrQTnpuWeUzy = new Rect();
            this.f14357ixm = true;
            this.f14356RSAaYb = false;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f14355EcrQTnpuWeUzy = new Rect();
            this.f14357ixm = true;
            this.f14356RSAaYb = false;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f14355EcrQTnpuWeUzy = new Rect();
            this.f14357ixm = true;
            this.f14356RSAaYb = false;
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.LayoutParams) layoutParams);
            this.f14355EcrQTnpuWeUzy = new Rect();
            this.f14357ixm = true;
            this.f14356RSAaYb = false;
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        LayoutManager layoutManager = this.f14263eUzyhK;
        if (layoutManager != null) {
            return layoutManager.mo13967OXoBRSAa(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + m14331VOXoBRSAaYb());
    }
}
